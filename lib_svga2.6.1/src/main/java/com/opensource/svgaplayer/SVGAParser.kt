package com.opensource.svgaplayer

import android.content.Context
import android.net.http.HttpResponseCache
import android.os.Handler
import android.os.Looper
import com.opensource.svgaplayer.proto.MovieEntity
import com.opensource.svgaplayer.utils.log.LogUtils
import org.json.JSONObject
import java.io.*
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.CancellationException
import java.util.concurrent.Executors
import java.util.concurrent.PriorityBlockingQueue
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference
import java.util.zip.Inflater
import java.util.zip.ZipInputStream

/**
 */
private var fileLock: Int = 0
private var isUnzipping = false

class SVGAParser(context: Context?) {
    private var mContext = context?.applicationContext
    private val maxInputBytes = 30 * 1024 * 1024
    private val maxInflatedBytes = 30 * 1024 * 1024
    private val minAvailableMemoryBytes = 100L * 1024L * 1024L

    init {
        SVGACache.onCreate(context)
    }

    @Volatile
    private var mFrameWidth: Int = 180

    @Volatile
    private var mFrameHeight: Int = 320

    interface ParseCompletion {
        fun onComplete(videoItem: SVGAVideoEntity)
        fun onError()
    }

    interface PlayCallback {
        fun onPlay(file: List<File>)
    }

    open class FileDownloader {

        var noCache = false

        open fun resume(
            url: URL,
            complete: (inputStream: InputStream) -> Unit,
            failure: (e: Exception) -> Unit,
            taskType: Int = TASK_TYPE_DEFAULT,
            priority: Int = PRIORITY_VISIBLE
        ): () -> Unit {
            val terminal = AtomicBoolean(false)
            val connection = AtomicReference<HttpURLConnection?>()
            val queuedTask = AtomicReference<CancelableExecution?>()
            val cancelBlock = {
                if (terminal.compareAndSet(false, true)) {
                    queuedTask.get()?.cancel()
                    connection.getAndSet(null)?.disconnect()
                    failure(CancellationException("svga download canceled"))
                }
            }
            queuedTask.set(downloadExecutor(taskType).execute(priority, {
                try {
                    LogUtils.info(TAG, "================ svga file download start ================")
                    if (HttpResponseCache.getInstalled() == null && !noCache) {
                        LogUtils.error(
                            TAG,
                            "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache"
                        )
                        LogUtils.error(
                            TAG,
                            "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache "
                        )
                    }
                    val httpConnection = url.openConnection() as? HttpURLConnection
                        ?: throw IOException("unsupported svga connection: $url")
                    httpConnection.let {
                        connection.set(it)
                        it.connectTimeout = 15 * 1000
                        it.readTimeout = 20 * 1000
                        it.requestMethod = "GET"
                        it.setRequestProperty("Connection", "close")
                        it.connect()
                        it.inputStream.use { inputStream ->
                            ByteArrayOutputStream().use { outputStream ->
                                val buffer = ByteArray(4096)
                                var count: Int
                                while (true) {
                                    if (terminal.get()) {
                                        LogUtils.warn(
                                            TAG,
                                            "================ svga file download canceled ================"
                                        )
                                        break
                                    }
                                    count = inputStream.read(buffer, 0, 4096)
                                    if (count == -1) {
                                        break
                                    }
                                    if (outputStream.size() + count > 12 * 1024 * 1024) {
                                        LogUtils.error(TAG, "svga download file too large, cancel parse.")
                                        if (terminal.compareAndSet(false, true)) {
                                            failure(Exception("svga download file too large"))
                                        }
                                        return@execute
                                    }
                                    outputStream.write(buffer, 0, count)
                                }
                                if (terminal.get()) {
                                    LogUtils.warn(
                                        TAG,
                                        "================ svga file download canceled ================"
                                    )
                                    return@execute
                                }
                                if (!terminal.compareAndSet(false, true)) return@execute
                                ByteArrayInputStream(outputStream.toByteArray()).use {
                                    LogUtils.info(
                                        TAG,
                                        "================ svga file download complete ================"
                                    )
                                    complete(it)
                                }
                            }
                        }
                    }
                } catch (e: Throwable) {
                    if (!terminal.compareAndSet(false, true)) return@execute
                    LogUtils.error(TAG, "================ svga file download fail ================")
                    LogUtils.error(TAG, "error: ${e.message}")
                    e.printStackTrace()
                    failure(if (e is Exception) e else Exception(e))
                } finally {
                    connection.getAndSet(null)?.disconnect()
                }
            }, {
                if (terminal.compareAndSet(false, true)) {
                    failure(RejectedExecutionException("svga download queue full"))
                }
            }))
            return cancelBlock
        }
    }

    var fileDownloader = FileDownloader()

    companion object {
        private const val TAG = "SVGAParser"

        private val threadNum = AtomicInteger(0)
        private var mShareParser = SVGAParser(null)

        const val TASK_TYPE_DEFAULT = 0
        const val TASK_TYPE_AVATAR = 1
        const val TASK_TYPE_GIFT = 2
        const val PRIORITY_CURRENT_USER = 0
        const val PRIORITY_HOST = 1
        const val PRIORITY_ON_SEAT = 2
        const val PRIORITY_FIRST_SCREEN = 3
        const val PRIORITY_VISIBLE = 4
        const val PRIORITY_PRELOAD = 5

        private var avatarDownloadExecutor = PriorityTaskExecutor("SVGA-Avatar-Download", 2, 16)
        private var giftDownloadExecutor = PriorityTaskExecutor("SVGA-Gift-Download", 1, 8)
        private var defaultDownloadExecutor = PriorityTaskExecutor("SVGA-Download", 2, 16)
        private var decodeTaskExecutor = PriorityTaskExecutor("SVGA-Decode", 1, 24)

        @Deprecated("Use configureTaskExecutors")
        internal var threadPoolExecutor = Executors.newCachedThreadPool { r ->
            Thread(r, "SVGAParser-Compat-${threadNum.getAndIncrement()}")
        }

        fun setThreadPoolExecutor(executor: ThreadPoolExecutor) {
            threadPoolExecutor = executor
        }

        fun configureTaskExecutors(
            avatarDownloadThreads: Int,
            avatarQueueCapacity: Int,
            giftDownloadThreads: Int,
            giftQueueCapacity: Int,
            decodeThreads: Int,
            decodeQueueCapacity: Int
        ) {
            avatarDownloadExecutor.shutdown()
            giftDownloadExecutor.shutdown()
            defaultDownloadExecutor.shutdown()
            decodeTaskExecutor.shutdown()
            avatarDownloadExecutor = PriorityTaskExecutor(
                "SVGA-Avatar-Download", avatarDownloadThreads, avatarQueueCapacity)
            giftDownloadExecutor = PriorityTaskExecutor(
                "SVGA-Gift-Download", giftDownloadThreads, giftQueueCapacity)
            defaultDownloadExecutor = PriorityTaskExecutor(
                "SVGA-Download", avatarDownloadThreads, avatarQueueCapacity)
            decodeTaskExecutor = PriorityTaskExecutor(
                "SVGA-Decode", decodeThreads, decodeQueueCapacity)
        }

        private fun downloadExecutor(taskType: Int): PriorityTaskExecutor = when (taskType) {
            TASK_TYPE_AVATAR -> avatarDownloadExecutor
            TASK_TYPE_GIFT -> giftDownloadExecutor
            else -> defaultDownloadExecutor
        }

        private fun executeDecode(priority: Int, action: () -> Unit, rejected: () -> Unit) =
            decodeTaskExecutor.execute(priority, action, rejected)

        fun executorStats(): String = "avatarDownload=${avatarDownloadExecutor.stats()}, " +
                "giftDownload=${giftDownloadExecutor.stats()}, " +
                "defaultDownload=${defaultDownloadExecutor.stats()}, " +
                "decode=${decodeTaskExecutor.stats()}"

        fun shareParser(): SVGAParser {
            return mShareParser
        }
    }

    fun init(context: Context) {
        mContext = context.applicationContext
        SVGACache.onCreate(mContext)
    }

    fun setFrameSize(frameWidth: Int, frameHeight: Int) {
        mFrameWidth = frameWidth
        mFrameHeight = frameHeight
    }

    fun decodeFromAssets(
        name: String,
        callback: ParseCompletion?,
        playCallback: PlayCallback? = null
    ) {
        if (mContext == null) {
            LogUtils.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。")
            return
        }
        LogUtils.info(TAG, "================ decode $name from assets ================")
        executeDecode(PRIORITY_VISIBLE, {
            try {
                mContext?.assets?.open(name)?.let {
                    this.decodeFromInputStream(
                        it,
                        SVGACache.buildCacheKey("file:///assets/$name"),
                        callback,
                        true,
                        playCallback,
                        alias = name
                    )
                }
            } catch (e: Throwable) {
                this.invokeErrorCallback(e, callback, name)
            }
        }, { invokeErrorCallback(RejectedExecutionException("svga decode queue full"), callback, name) })

    }

    @JvmOverloads
    fun decodeFromURL(
        url: URL,
        callback: ParseCompletion?,
        playCallback: PlayCallback? = null,
        taskType: Int = TASK_TYPE_DEFAULT,
        priority: Int = PRIORITY_VISIBLE
    ): (() -> Unit)? {
        if (mContext == null) {
            LogUtils.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。")
            return null
        }
        val urlPath = url.toString()
        LogUtils.info(TAG, "================ decode from url: $urlPath ================")
        val cacheKey = SVGACache.buildCacheKey(url);
        return if (SVGACache.isCached(cacheKey)) {
            LogUtils.info(TAG, "this url cached")
            if (SVGACache.isDefaultCache()) {
                val decodeTask = executeDecode(priority, {
                    this.decodeFromCacheKey(cacheKey, callback, alias = urlPath)
                }, { invokeErrorCallback(RejectedExecutionException("svga decode queue full"), callback, urlPath) })
                return { decodeTask.cancel() }
            } else {
                return this.decodeFromSVGAFileCacheKey(cacheKey, callback, playCallback,
                    alias = urlPath, priority = priority)
            }
        } else {
            LogUtils.info(TAG, "no cached, prepare to download")
            val canceled = AtomicBoolean(false)
            val cancelActions = CopyOnWriteArrayList<() -> Unit>()
            val downloadCancel = fileDownloader.resume(url, {
                if (canceled.get()) return@resume
                val decodeCancel = this.decodeFromInputStream(
                    it,
                    cacheKey,
                    callback,
                    false,
                    playCallback,
                    alias = urlPath,
                    taskType = taskType,
                    priority = priority
                )
                if (decodeCancel != null) {
                    cancelActions.add(decodeCancel)
                    if (canceled.get()) decodeCancel()
                }
            }, {
                LogUtils.error(
                    TAG,
                    "================ svga file: $url download fail ================"
                )
                this.invokeErrorCallback(it, callback, alias = urlPath)
            }, taskType, priority)
            cancelActions.add(downloadCancel)
            if (canceled.get()) downloadCancel()
            return {
                if (canceled.compareAndSet(false, true)) {
                    cancelActions.forEach { cancel -> cancel() }
                    cancelActions.clear()
                }
            }
        }
    }

    /**
     * 读取解析本地缓存的 svga 文件.
     */
    fun decodeFromSVGAFileCacheKey(
        cacheKey: String,
        callback: ParseCompletion?,
        playCallback: PlayCallback?,
        alias: String? = null,
        priority: Int = PRIORITY_VISIBLE
    ): (() -> Unit) {
        val decodeTask = executeDecode(priority, {
            try {
                LogUtils.info(
                    TAG,
                    "================ decode $alias from svga cachel file to entity ================"
                )
                FileInputStream(SVGACache.buildSvgaFile(cacheKey)).use { inputStream ->
                    readAsBytes(inputStream)?.let { bytes ->
                        if (isZipFile(bytes)) {
                            this.decodeFromCacheKey(cacheKey, callback, alias)
                        } else {
                            LogUtils.info(TAG, "inflate start")
                            inflate(bytes)?.let {
                                LogUtils.info(TAG, "inflate complete")
                                val videoItem = SVGAVideoEntity(
                                    MovieEntity.ADAPTER.decode(it),
                                    File(cacheKey),
                                    mFrameWidth,
                                    mFrameHeight
                                )
                                LogUtils.info(TAG, "SVGAVideoEntity prepare start")
                                videoItem.prepare({
                                    LogUtils.info(TAG, "SVGAVideoEntity prepare success")
                                    this.invokeCompleteCallback(videoItem, callback, alias)
                                }, playCallback)

                            } ?: this.invokeErrorCallback(
                                Exception("inflate(bytes) cause exception"),
                                callback,
                                alias
                            )
                        }
                    } ?: this.invokeErrorCallback(
                        Exception("readAsBytes(inputStream) cause exception"),
                        callback,
                        alias
                    )
                }
            } catch (e: Throwable) {
                this.invokeErrorCallback(e, callback, alias)
            } finally {
                LogUtils.info(
                    TAG,
                    "================ decode $alias from svga cachel file to entity end ================"
                )
            }
        }, { invokeErrorCallback(RejectedExecutionException("svga decode queue full"), callback, alias) })
        return { decodeTask.cancel() }
    }

    @JvmOverloads
    fun decodeFromInputStream(
        inputStream: InputStream,
        cacheKey: String,
        callback: ParseCompletion?,
        closeInputStream: Boolean = false,
        playCallback: PlayCallback? = null,
        alias: String? = null,
        taskType: Int = TASK_TYPE_DEFAULT,
        priority: Int = PRIORITY_VISIBLE
    ): (() -> Unit)? {
        if (mContext == null) {
            LogUtils.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。")
            return null
        }
        LogUtils.info(TAG, "================ decode $alias from input stream ================")
        val decodeTask = executeDecode(priority, {
            try {
                readAsBytes(inputStream)?.let { bytes ->
                    if (isZipFile(bytes)) {
                        LogUtils.info(TAG, "decode from zip file")
                        if (!SVGACache.buildCacheDir(cacheKey).exists() || isUnzipping) {
                            synchronized(fileLock) {
                                if (!SVGACache.buildCacheDir(cacheKey).exists()) {
                                    isUnzipping = true
                                    LogUtils.info(TAG, "no cached, prepare to unzip")
                                    ByteArrayInputStream(bytes).use {
                                        unzip(it, cacheKey)
                                        isUnzipping = false
                                        LogUtils.info(TAG, "unzip success")
                                    }
                                }
                            }
                        }
                        this.decodeFromCacheKey(cacheKey, callback, alias)
                    } else {
                        if (!SVGACache.isDefaultCache()) {
                            // 如果 SVGACache 设置类型为 FILE
                            SVGACache.buildSvgaFile(cacheKey).let { cacheFile ->
                                try {
                                    cacheFile.takeIf { !it.exists() }?.createNewFile()
                                    FileOutputStream(cacheFile).use { it.write(bytes) }
                                } catch (e: Throwable) {
                                    LogUtils.error(TAG, "create cache file fail.", e)
                                    cacheFile.delete()
                                }
                            }
                        }
                        LogUtils.info(TAG, "inflate start")
                        inflate(bytes)?.let {
                            LogUtils.info(TAG, "inflate complete")
                            val videoItem = SVGAVideoEntity(
                                MovieEntity.ADAPTER.decode(it),
                                File(cacheKey),
                                mFrameWidth,
                                mFrameHeight
                            )
                            LogUtils.info(TAG, "SVGAVideoEntity prepare start")
                            videoItem.prepare({
                                LogUtils.info(TAG, "SVGAVideoEntity prepare success")
                                this.invokeCompleteCallback(videoItem, callback, alias)
                            }, playCallback)

                        } ?: this.invokeErrorCallback(
                            Exception("inflate(bytes) cause exception"),
                            callback,
                            alias
                        )
                    }
                } ?: this.invokeErrorCallback(
                    Exception("readAsBytes(inputStream) cause exception"),
                    callback,
                    alias
                )
            } catch (e: Throwable) {
                this.invokeErrorCallback(e, callback, alias)
            } finally {
                if (closeInputStream) {
                    inputStream.close()
                }
                LogUtils.info(
                    TAG,
                    "================ decode $alias from input stream end ================"
                )
            }
        }, { invokeErrorCallback(RejectedExecutionException("svga decode queue full"), callback, alias) })
        return { decodeTask.cancel() }
    }

    /**
     * @deprecated from 2.4.0
     */
    @Deprecated(
        "This method has been deprecated from 2.4.0.",
        ReplaceWith("this.decodeFromAssets(assetsName, callback)")
    )
    fun parse(assetsName: String, callback: ParseCompletion?) {
        this.decodeFromAssets(assetsName, callback, null)
    }

    /**
     * @deprecated from 2.4.0
     */
    @Deprecated(
        "This method has been deprecated from 2.4.0.",
        ReplaceWith("this.decodeFromURL(url, callback)")
    )
    fun parse(url: URL, callback: ParseCompletion?) {
        this.decodeFromURL(url, callback, null)
    }

    /**
     * @deprecated from 2.4.0
     */
    @Deprecated(
        "This method has been deprecated from 2.4.0.",
        ReplaceWith("this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)")
    )
    fun parse(
        inputStream: InputStream,
        cacheKey: String,
        callback: ParseCompletion?,
        closeInputStream: Boolean = false
    ) {
        this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream, null)
    }

    private fun invokeCompleteCallback(
        videoItem: SVGAVideoEntity,
        callback: ParseCompletion?,
        alias: String?
    ) {
        Handler(Looper.getMainLooper()).post {
            LogUtils.info(TAG, "================ $alias parser complete ================")
            callback?.onComplete(videoItem)
        }
    }

    private fun invokeErrorCallback(
        e: Throwable,
        callback: ParseCompletion?,
        alias: String?
    ) {
        e.printStackTrace()
        LogUtils.error(TAG, "================ $alias parser error ================")
        LogUtils.error(TAG, "$alias parse error", e)
        Handler(Looper.getMainLooper()).post {
            callback?.onError()
        }
    }

    private fun decodeFromCacheKey(
        cacheKey: String,
        callback: ParseCompletion?,
        alias: String?
    ) {
        LogUtils.info(TAG, "================ decode $alias from cache ================")
        LogUtils.debug(TAG, "decodeFromCacheKey called with cacheKey : $cacheKey")
        if (mContext == null) {
            LogUtils.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。")
            return
        }
        try {
            val cacheDir = SVGACache.buildCacheDir(cacheKey)
            File(cacheDir, "movie.binary").takeIf { it.isFile }?.let { binaryFile ->
                try {
                    LogUtils.info(TAG, "binary change to entity")
                    FileInputStream(binaryFile).use {
                        LogUtils.info(TAG, "binary change to entity success")
                        this.invokeCompleteCallback(
                            SVGAVideoEntity(
                                MovieEntity.ADAPTER.decode(it),
                                cacheDir,
                                mFrameWidth,
                                mFrameHeight
                            ),
                            callback,
                            alias
                        )
                    }

                } catch (e: Exception) {
                    LogUtils.error(TAG, "binary change to entity fail", e)
                    cacheDir.delete()
                    binaryFile.delete()
                    throw e
                }
            }
            File(cacheDir, "movie.spec").takeIf { it.isFile }?.let { jsonFile ->
                try {
                    LogUtils.info(TAG, "spec change to entity")
                    FileInputStream(jsonFile).use { fileInputStream ->
                        ByteArrayOutputStream().use { byteArrayOutputStream ->
                            val buffer = ByteArray(2048)
                            while (true) {
                                val size = fileInputStream.read(buffer, 0, buffer.size)
                                if (size == -1) {
                                    break
                                }
                                byteArrayOutputStream.write(buffer, 0, size)
                            }
                            byteArrayOutputStream.toString().let {
                                JSONObject(it).let {
                                    LogUtils.info(TAG, "spec change to entity success")
                                    this.invokeCompleteCallback(
                                        SVGAVideoEntity(
                                            it,
                                            cacheDir,
                                            mFrameWidth,
                                            mFrameHeight
                                        ),
                                        callback,
                                        alias
                                    )
                                }
                            }
                        }
                    }
                } catch (e: Throwable) {
                    LogUtils.error(TAG, "$alias movie.spec change to entity fail", e)
                    cacheDir.delete()
                    jsonFile.delete()
                    throw e
                }
            }
        } catch (e: Throwable) {
            this.invokeErrorCallback(e, callback, alias)
        }
    }

    private fun readAsBytes(inputStream: InputStream): ByteArray? {
        try {
            ByteArrayOutputStream().use { byteArrayOutputStream ->
                val byteArray = ByteArray(2048)
                while (true) {
                    val count = inputStream.read(byteArray, 0, 2048)
                    if (count <= 0) {
                        break
                    } else {
                        if (byteArrayOutputStream.size() + count > maxInputBytes) {
                            LogUtils.error(TAG, "svga input too large, skip parse.")
                            return null
                        }
                        if (!hasEnoughMemory(count.toLong())) {
                            LogUtils.error(TAG, "svga input read memory low, skip parse.")
                            return null
                        }
                        byteArrayOutputStream.write(byteArray, 0, count)
                    }
                }
                return byteArrayOutputStream.toByteArray()
            }
        } catch (e: Throwable) {
            LogUtils.error(TAG, "readAsBytes fail", e)
            return null
        }
    }

    private fun inflate(byteArray: ByteArray): ByteArray? {
        if (!hasEnoughMemory(minAvailableMemoryBytes)) {
            LogUtils.error(TAG, "svga inflate memory low, skip parse.")
            return null
        }
        val inflater = Inflater()
        inflater.setInput(byteArray, 0, byteArray.size)
        val inflatedBytes = ByteArray(2048)
        var totalInflated = 0
        try {
            ByteArrayOutputStream().use { inflatedOutputStream ->
                while (true) {
                    val count = inflater.inflate(inflatedBytes, 0, 2048)
                    if (count <= 0) {
                        break
                    } else {
                        totalInflated += count
                        if (totalInflated > maxInflatedBytes) {
                            LogUtils.error(TAG, "svga inflated data too large, skip parse.")
                            return null
                        }
                        if (!hasEnoughMemory(count.toLong())) {
                            LogUtils.error(TAG, "svga inflate memory low, skip parse.")
                            return null
                        }
                        inflatedOutputStream.write(inflatedBytes, 0, count)
                    }
                }
                return inflatedOutputStream.toByteArray()
            }
        } catch (e: Throwable) {
            LogUtils.error(TAG, "inflate fail", e)
            return null
        } finally {
            inflater.end()
        }

    }

    private fun hasEnoughMemory(requiredBytes: Long): Boolean {
        val runtime = Runtime.getRuntime()
        val usedMemory = runtime.totalMemory() - runtime.freeMemory()
        val availableMemory = runtime.maxMemory() - usedMemory
        return availableMemory > requiredBytes && availableMemory > minAvailableMemoryBytes
    }

    // 是否是 zip 文件
    private fun isZipFile(bytes: ByteArray): Boolean {
        return bytes.size > 4 && bytes[0].toInt() == 80 && bytes[1].toInt() == 75 && bytes[2].toInt() == 3 && bytes[3].toInt() == 4
    }

    // 解压
    private fun unzip(inputStream: InputStream, cacheKey: String) {
        LogUtils.info(TAG, "================ unzip prepare ================")
        val cacheDir = SVGACache.buildCacheDir(cacheKey)
        cacheDir.mkdirs()
        try {
            BufferedInputStream(inputStream).use {
                ZipInputStream(it).use { zipInputStream ->
                    while (true) {
                        val zipItem = zipInputStream.nextEntry ?: break
                        if (zipItem.name.contains("../")) {
                            // 解压路径存在路径穿越问题，直接过滤
                            continue
                        }
                        if (zipItem.name.contains("/")) {
                            continue
                        }
                        val file = File(cacheDir, zipItem.name)
                        ensureUnzipSafety(file, cacheDir.absolutePath)
                        FileOutputStream(file).use { fileOutputStream ->
                            val buff = ByteArray(2048)
                            while (true) {
                                val readBytes = zipInputStream.read(buff)
                                if (readBytes <= 0) {
                                    break
                                }
                                fileOutputStream.write(buff, 0, readBytes)
                            }
                        }
                        LogUtils.error(TAG, "================ unzip complete ================")
                        zipInputStream.closeEntry()
                    }
                }
            }
        } catch (e: Throwable) {
            LogUtils.error(TAG, "================ unzip error ================")
            LogUtils.error(TAG, "error", e)
            SVGACache.clearDir(cacheDir.absolutePath)
            cacheDir.delete()
            throw e
        }
    }

    // 检查 zip 路径穿透
    private fun ensureUnzipSafety(outputFile: File, dstDirPath: String) {
        val dstDirCanonicalPath = File(dstDirPath).canonicalPath
        val outputFileCanonicalPath = outputFile.canonicalPath
        if (!outputFileCanonicalPath.startsWith(dstDirCanonicalPath)) {
            throw IOException("Found Zip Path Traversal Vulnerability with $dstDirCanonicalPath")
        }
    }
}
