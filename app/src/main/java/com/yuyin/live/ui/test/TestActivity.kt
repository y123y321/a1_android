package com.yuyin.live.ui.test

import android.app.Activity
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseActivity
import com.hn.library.utils.HnUiUtils
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.*
import com.yuyin.live.track.HnUncaughtExceptionHandler
import java.io.File
import java.io.Serializable
import java.util.*

/**
 * @Author: weijun
 * @Date: 2021/12/15 17:43
 * @Description:
 */
class TestActivity : BaseActivity() {

    private val btn by viewId<Button>(this, R.id.btn)
    private val rv by viewId<RecyclerView>(this, R.id.rv)

    override fun getContentViewId(): Int = R.layout.activity_test

    private val mArrays by lazy(LazyThreadSafetyMode.NONE) { IntArray(1024/* * 1024 * 1024*/) }
    private var mPos = 0
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        TestCrashAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemClickListener }
                TestCrashDialog.getInstance(data[position]).show(supportFragmentManager)
            }
        }
    }

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "崩溃记录"
        setShowBack(true)

        initRv()
        initData()

        btn.onClick {
            with(mAdapter) {
                if (data.isNotEmpty()) {
                    data.forEach { model -> takeIf { model.crash_url.isNotEmpty() && File(model.crash_url).exists() }?.run { File(model.crash_url).delete() } }
                    mAdapter.setList(arrayListOf())
                }
            }
        }
    }

    private fun initData() {
        val path = HnUiUtils.getContext()?.getExternalFilesDir(null).toString() + "/" + HnUncaughtExceptionHandler.FOLDER_NAME
        val list = GetFilesUtil.getInstance().getSonNode(path)
        if(list != null && GetFilesUtil.getInstance().defaultOrder()!= null){
            Collections.sort(list, GetFilesUtil.getInstance().defaultOrder())
        }
        list?.forEachIndexed { index, map ->
            val path = map[GetFilesUtil.FILE_INFO_PATH] as File
            val name = map[GetFilesUtil.FILE_INFO_NAME] as String
            mAdapter.addData(TestCrashModel(index, path.absolutePath, name, "文件大小：" + GetFilesUtil.getInstance().getFileSize(map[GetFilesUtil.FILE_INFO_PATH].toString())))
        }
    }

    private fun initRv() {
        rv.apply {
            layoutManager = LinearLayoutManager(this@TestActivity)
            adapter = mAdapter
        }
    }

    override fun getInitData() {

    }

    companion object {

        fun actionStart(activity: Activity) {
            activity.startActivity<TestActivity>()
        }
    }
}

class TestCrashAdapter : BaseQuickAdapter<TestCrashModel, BaseViewHolder>(R.layout.adapter_test_crash) {
    override fun convert(holder: BaseViewHolder, item: TestCrashModel) {
        holder.apply {
            item.apply {
                setText(R.id.tv,
                        StringBuilder()
                                .append("id：").append(crash_id).append("\n")
                                .append("url：").append(crash_url).append("\n")
                                .append("name：").append(crash_name).append("\n")
                                .append(crash_size)
                )
            }
        }
    }
}

data class TestCrashModel(
        val crash_id: Int,
        val crash_url: String,
        val crash_name: String,
        val crash_size: String,
) : Serializable

class TestCrashDialog : BaseDialogFragment {

    constructor() : super()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val model by lazy(LazyThreadSafetyMode.NONE) { arguments?.getSerializable(PARAM_MODEL) as? TestCrashModel }
    override fun initView(rootView: View?) {
        if (model == null) {
            dismissAllowingStateLoss()
            return
        }
        rootView?.apply {
            val iv = findViewById<ImageView>(R.id.iv)
            val tv = findViewById<TextView>(R.id.tv)
            model?.let {
                if (it.crash_name.endsWith(".png")) {
                    tv.visible(false)
                    iv.apply {
                        visible(true)
                        if (it.crash_url.isNotEmpty()) {
                            val bitmap: Bitmap? = BitmapFactory.decodeFile(it.crash_url)
                            if (bitmap == null) {
                                "暂时无法查看".toast()
                                dismissAllowingStateLoss()
                            } else {
                                setImageBitmap(bitmap)
                            }
                        }
                    }
                } else {
                    iv.visible(false)
                    tv.apply {
                        visible(true)
                        movementMethod = ScrollingMovementMethod.getInstance()
                        text = GetFilesUtil.getInstance().readTxtFile(it.crash_url)
                    }
                }
            }

        }
    }

    companion object {
        private const val PARAM_MODEL = "PARAM_MODEL"
        fun getInstance(model: TestCrashModel): TestCrashDialog =
                TestCrashDialog(
                        DialogBuilder()
                                .setResId(R.layout.dialog_test_crash)
                ).apply {
                    arguments = Bundle().apply { putSerializable(PARAM_MODEL, model) }
                }
    }
}