package com.yuyin.live.utils;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

import com.luck.picture.lib.entity.LocalMedia;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.Set;

public final class HnAnimatedImageUtils {
    private static final long MAX_CONTAINER_HEADER_SCAN_BYTES = 1024L * 1024L;

    private HnAnimatedImageUtils() {
    }

    public static boolean isAnimatedImage(Context context, LocalMedia media) {
        return !TextUtils.isEmpty(findAnimatedImagePath(context, media));
    }

    public static String findAnimatedImagePath(Context context, LocalMedia media) {
        if (context == null || media == null) {
            return "";
        }

        Set<String> imagePaths = new LinkedHashSet<>();
        addImagePath(imagePaths, media.getRealPath());
        addImagePath(imagePaths, media.getOriginalPath());
        addImagePath(imagePaths, media.getPath());
        addImagePath(imagePaths, media.getSandboxPath());
        addImagePath(imagePaths, media.getCutPath());
        addImagePath(imagePaths, media.getAvailablePath());
        addImagePath(imagePaths, media.getCompressPath());
        for (String path : imagePaths) {
            if (isAnimatedImage(context, path)) {
                if (path.startsWith("file://")) {
                    String filePath = Uri.parse(path).getPath();
                    return TextUtils.isEmpty(filePath) ? path : filePath;
                }
                return path;
            }
        }
        return "";
    }

    public static boolean isAnimatedImage(Context context, String path) {
        if (context == null || TextUtils.isEmpty(path)) {
            return false;
        }
        return isGifImageFile(context, path)
                || isApngImageFile(context, path)
                || isAnimatedWebpImageFile(context, path)
                || isMngImageFile(context, path)
                || isAnimatedIsoBmffImageFile(context, path)
                || isAnimatedImageByPlatform(context, path);
    }

    private static void addImagePath(Set<String> imagePaths, String path) {
        if (!TextUtils.isEmpty(path)) {
            imagePaths.add(path);
        }
    }

    private static boolean isGifImageFile(Context context, String path) {
        byte[] header = new byte[6];
        try (InputStream inputStream = openImageInputStream(context, path)) {
            return inputStream != null
                    && readHeader(inputStream, header) == header.length
                    && isGifSignature(header);
        } catch (IOException e) {
            return false;
        }
    }

    private static boolean isGifSignature(byte[] header) {
        return header[0] == 'G'
                && header[1] == 'I'
                && header[2] == 'F'
                && header[3] == '8'
                && (header[4] == '7' || header[4] == '9')
                && header[5] == 'a';
    }

    private static boolean isApngImageFile(Context context, String path) {
        byte[] signature = new byte[8];
        try (InputStream inputStream = openImageInputStream(context, path)) {
            if (inputStream == null || readHeader(inputStream, signature) != signature.length
                    || !isPngSignature(signature)) {
                return false;
            }

            byte[] chunkHeader = new byte[8];
            while (readHeader(inputStream, chunkHeader) == chunkHeader.length) {
                long length = readUnsignedIntBigEndian(chunkHeader, 0);

                if (isChunkType(chunkHeader, 4, 'a', 'c', 'T', 'L')) {
                    if (length != 8) {
                        return false;
                    }
                    byte[] frameCount = new byte[4];
                    return readHeader(inputStream, frameCount) == frameCount.length
                            && readUnsignedIntBigEndian(frameCount, 0) > 1;
                }
                if (isChunkType(chunkHeader, 4, 'I', 'D', 'A', 'T')) {
                    return false;
                }

                if (!skipFully(inputStream, length + 4L)) {
                    return false;
                }

                if (isChunkType(chunkHeader, 4, 'I', 'E', 'N', 'D')) {
                    return false;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static boolean isAnimatedWebpImageFile(Context context, String path) {
        byte[] header = new byte[12];
        try (InputStream inputStream = openImageInputStream(context, path)) {
            if (inputStream == null || readHeader(inputStream, header) != header.length
                    || !isWebpHeader(header)) {
                return false;
            }

            byte[] chunkHeader = new byte[8];
            while (readHeader(inputStream, chunkHeader) == chunkHeader.length) {
                long chunkSize = ((long) chunkHeader[4] & 0xff)
                        | (((long) chunkHeader[5] & 0xff) << 8)
                        | (((long) chunkHeader[6] & 0xff) << 16)
                        | (((long) chunkHeader[7] & 0xff) << 24);
                long padding = (chunkSize & 1) == 1 ? 1 : 0;

                if (isChunkType(chunkHeader, 0, 'A', 'N', 'I', 'M')
                        || isChunkType(chunkHeader, 0, 'A', 'N', 'M', 'F')) {
                    return true;
                }

                if (isChunkType(chunkHeader, 0, 'V', 'P', '8', 'X')) {
                    if (chunkSize <= 0) {
                        if (!skipFully(inputStream, padding)) {
                            return false;
                        }
                        continue;
                    }
                    int flags = inputStream.read();
                    if (flags < 0) {
                        return false;
                    }
                    if ((flags & 0x02) != 0) {
                        return true;
                    }
                    if (!skipFully(inputStream, chunkSize - 1 + padding)) {
                        return false;
                    }
                    continue;
                }

                if (!skipFully(inputStream, chunkSize + padding)) {
                    return false;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static boolean isMngImageFile(Context context, String path) {
        byte[] signature = new byte[8];
        try (InputStream inputStream = openImageInputStream(context, path)) {
            return inputStream != null
                    && readHeader(inputStream, signature) == signature.length
                    && signature[0] == (byte) 0x8a
                    && signature[1] == 'M'
                    && signature[2] == 'N'
                    && signature[3] == 'G'
                    && signature[4] == 0x0d
                    && signature[5] == 0x0a
                    && signature[6] == 0x1a
                    && signature[7] == 0x0a;
        } catch (IOException e) {
            return false;
        }
    }

    private static boolean isAnimatedIsoBmffImageFile(Context context, String path) {
        try (InputStream inputStream = openImageInputStream(context, path)) {
            if (inputStream == null) {
                return false;
            }
            long scannedBytes = 0;
            byte[] boxHeader = new byte[8];
            while (scannedBytes < MAX_CONTAINER_HEADER_SCAN_BYTES
                    && readHeader(inputStream, boxHeader) == boxHeader.length) {
                long boxSize = readUnsignedIntBigEndian(boxHeader, 0);
                long boxHeaderSize = 8;
                if (boxSize == 1) {
                    byte[] extendedSize = new byte[8];
                    if (readHeader(inputStream, extendedSize) != extendedSize.length) {
                        return false;
                    }
                    boxSize = readPositiveLongBigEndian(extendedSize);
                    boxHeaderSize = 16;
                }
                if (boxSize < boxHeaderSize) {
                    return false;
                }

                long payloadSize = boxSize - boxHeaderSize;
                if (isChunkType(boxHeader, 4, 'f', 't', 'y', 'p')) {
                    return containsAnimatedImageSequenceBrand(inputStream, payloadSize);
                }
                if (!skipFully(inputStream, payloadSize)) {
                    return false;
                }
                scannedBytes += boxSize;
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static boolean containsAnimatedImageSequenceBrand(InputStream inputStream,
                                                               long payloadSize)
            throws IOException {
        if (payloadSize < 8 || payloadSize > MAX_CONTAINER_HEADER_SCAN_BYTES) {
            return false;
        }
        byte[] fileTypeHeader = new byte[8];
        if (readHeader(inputStream, fileTypeHeader) != fileTypeHeader.length) {
            return false;
        }
        if (isAnimatedImageSequenceBrand(fileTypeHeader, 0)) {
            return true;
        }

        long remainingBytes = payloadSize - fileTypeHeader.length;
        byte[] compatibleBrand = new byte[4];
        while (remainingBytes >= compatibleBrand.length) {
            if (readHeader(inputStream, compatibleBrand) != compatibleBrand.length) {
                return false;
            }
            if (isAnimatedImageSequenceBrand(compatibleBrand, 0)) {
                return true;
            }
            remainingBytes -= compatibleBrand.length;
        }
        return false;
    }

    private static boolean isAnimatedImageSequenceBrand(byte[] brand, int offset) {
        return isChunkType(brand, offset, 'a', 'v', 'i', 's')
                || isChunkType(brand, offset, 'a', 'v', 'i', 'o')
                || isChunkType(brand, offset, 'm', 's', 'f', '1')
                || isChunkType(brand, offset, 'h', 'e', 'v', 'c')
                || isChunkType(brand, offset, 'h', 'e', 'v', 'x');
    }

    private static boolean isAnimatedImageByPlatform(Context context, String path) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) {
            return false;
        }
        final boolean[] animated = {false};
        try {
            ImageDecoder.Source source;
            if (path.startsWith("content://") || path.startsWith("file://")) {
                source = ImageDecoder.createSource(context.getContentResolver(), Uri.parse(path));
            } else {
                source = ImageDecoder.createSource(new File(path));
            }
            ImageDecoder.decodeDrawable(source, (decoder, info, imageSource) -> {
                animated[0] = info.isAnimated();
                int maxSize = Math.max(info.getSize().getWidth(), info.getSize().getHeight());
                if (maxSize > 64) {
                    decoder.setTargetSampleSize(Math.max(1, maxSize / 64));
                }
            });
        } catch (IOException | RuntimeException ignored) {
            return false;
        }
        return animated[0];
    }

    private static boolean isPngSignature(byte[] signature) {
        return signature[0] == (byte) 0x89
                && signature[1] == 0x50
                && signature[2] == 0x4e
                && signature[3] == 0x47
                && signature[4] == 0x0d
                && signature[5] == 0x0a
                && signature[6] == 0x1a
                && signature[7] == 0x0a;
    }

    private static boolean isWebpHeader(byte[] header) {
        return header[0] == 'R'
                && header[1] == 'I'
                && header[2] == 'F'
                && header[3] == 'F'
                && header[8] == 'W'
                && header[9] == 'E'
                && header[10] == 'B'
                && header[11] == 'P';
    }

    private static boolean isChunkType(byte[] data, int offset, char first, char second,
                                       char third, char fourth) {
        return data.length >= offset + 4
                && data[offset] == first
                && data[offset + 1] == second
                && data[offset + 2] == third
                && data[offset + 3] == fourth;
    }

    private static long readUnsignedIntBigEndian(byte[] data, int offset) {
        return ((long) data[offset] & 0xff) << 24
                | ((long) data[offset + 1] & 0xff) << 16
                | ((long) data[offset + 2] & 0xff) << 8
                | ((long) data[offset + 3] & 0xff);
    }

    private static long readPositiveLongBigEndian(byte[] data) {
        if ((data[0] & 0x80) != 0) {
            return -1;
        }
        long value = 0;
        for (byte datum : data) {
            value = (value << 8) | ((long) datum & 0xff);
        }
        return value;
    }

    private static boolean skipFully(InputStream inputStream, long byteCount) throws IOException {
        long remaining = byteCount;
        while (remaining > 0) {
            long skipped = inputStream.skip(remaining);
            if (skipped <= 0) {
                if (inputStream.read() == -1) {
                    return false;
                }
                skipped = 1;
            }
            remaining -= skipped;
        }
        return true;
    }

    private static InputStream openImageInputStream(Context context, String path)
            throws IOException {
        if (path.startsWith("content://") || path.startsWith("file://")) {
            return context.getContentResolver().openInputStream(Uri.parse(path));
        }
        return new FileInputStream(path);
    }

    private static int readHeader(InputStream inputStream, byte[] header) throws IOException {
        int offset = 0;
        while (offset < header.length) {
            int read = inputStream.read(header, offset, header.length - offset);
            if (read < 0) {
                break;
            }
            offset += read;
        }
        return offset;
    }
}
