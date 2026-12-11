package com.hn.library.glide;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

//https://mp.weixin.qq.com/s?__biz=MzI1NjEwMTM4OA==&mid=2651232105&idx=1&sn=fcc4fa956f329f839f2a04793e7dd3b9&mpshare=1&scene=21&srcid=0719Nyt7J8hsr4iYwOjVPXQE#wechat_redirect
public class GlideUtil {

    private static final float HORIZONTAL_FIXED_RATIO = 0.35f;

    public static byte[] createNinePic(int width,int height){
        // 左右各保留约 35%，中间约 30% 用于横向拉伸。
        int[] xRegions = createHorizontalStretchRegion(width);
        int[] yRegions = new int[]{height / 2, height / 2 + 1};
        int NO_COLOR = 0x00000001;
        int colorSize = 9;
        int bufferSize = xRegions.length * 4 + yRegions.length * 4 + colorSize * 4 + 32;
        ByteBuffer byteBuffer = ByteBuffer.allocate(bufferSize).order(ByteOrder.nativeOrder());
// 第一个byte，要不等于0
        byteBuffer.put((byte) 1);
//mDivX length
        byteBuffer.put((byte) 2);
//mDivY length
        byteBuffer.put((byte) 2);
//mColors length
        byteBuffer.put((byte) colorSize);
//skip
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);

//padding 先设为0
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
//skip
        byteBuffer.putInt(0);
// mDivX
        byteBuffer.putInt(xRegions[0]);
        byteBuffer.putInt(xRegions[1]);
// mDivY
        byteBuffer.putInt(yRegions[0]);
        byteBuffer.putInt(yRegions[1]);
// mColors
        for (int i = 0; i < colorSize; i++) {
            byteBuffer.putInt(NO_COLOR);
        }
        return byteBuffer.array();
    }

    private static int[] createHorizontalStretchRegion(int width) {
        int maxFixedWidth = Math.max(0, (width - 1) / 2);
        int fixedWidth = Math.min(Math.round(width * HORIZONTAL_FIXED_RATIO), maxFixedWidth);
        return new int[]{fixedWidth, width - fixedWidth};
    }

    public static byte[] createEnterNinePic(int width,int height){
        int[] xRegions = new int[]{width / 2, width / 2 + 1};
        int[] yRegions = new int[]{height / 2, height / 2 + 1};
        int NO_COLOR = 0x00000001;
        int colorSize = 9;
        int bufferSize = xRegions.length * 4 + yRegions.length * 4 + colorSize * 4 + 32;
        ByteBuffer byteBuffer = ByteBuffer.allocate(bufferSize).order(ByteOrder.nativeOrder());
// 第一个byte，要不等于0
        byteBuffer.put((byte) 1);
//mDivX length
        byteBuffer.put((byte) 2);
//mDivY length
        byteBuffer.put((byte) 2);
//mColors length
        byteBuffer.put((byte) colorSize);
//skip
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);

//padding 先设为0
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
//skip
        byteBuffer.putInt(0);
// mDivX
        byteBuffer.putInt(xRegions[0]);
        byteBuffer.putInt(xRegions[1]);
// mDivY
        byteBuffer.putInt(yRegions[0]);
        byteBuffer.putInt(yRegions[1]);
// mColors
        for (int i = 0; i < colorSize; i++) {
            byteBuffer.putInt(NO_COLOR);
        }
        return byteBuffer.array();
    }
}
