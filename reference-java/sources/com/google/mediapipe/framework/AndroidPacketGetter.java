package com.google.mediapipe.framework;

import android.graphics.Bitmap;
import defpackage.gFtJR2g0;
import defpackage.lwH0w;
import defpackage.w0AmcI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class AndroidPacketGetter {
    private AndroidPacketGetter() {
    }

    public static void copyGray8ToBitmap(Packet packet, Bitmap bitmap) {
        gFtJR2g0.wG8XtF("Input bitmap should be mutable.", bitmap.isMutable());
        gFtJR2g0.wG8XtF("Input bitmap should be of type ALPHA_8.", bitmap.getConfig() == Bitmap.Config.ALPHA_8);
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        gFtJR2g0.wG8XtF("Input bitmap size mismatch.", bitmap.getByteCount() == imageWidth * imageHeight);
        copyGray8ToBitmap(packet, bitmap, imageWidth, imageHeight);
    }

    public static void copyRgbToBitmap(Packet packet, Bitmap bitmap) {
        gFtJR2g0.wG8XtF("Input bitmap should be mutable.", bitmap.isMutable());
        gFtJR2g0.wG8XtF("Input bitmap should be of type ARGB_8888.", bitmap.getConfig() == Bitmap.Config.ARGB_8888);
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        gFtJR2g0.wG8XtF("Input bitmap size mismatch.", bitmap.getByteCount() == (imageWidth * imageHeight) * 4);
        copyRgbToBitmap(packet, bitmap, imageWidth, imageHeight);
    }

    public static void copyRgbaToBitmap(Packet packet, Bitmap bitmap) {
        gFtJR2g0.wG8XtF("Input bitmap should be mutable.", bitmap.isMutable());
        gFtJR2g0.wG8XtF("Input bitmap should be of type ARGB_8888.", bitmap.getConfig() == Bitmap.Config.ARGB_8888);
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        gFtJR2g0.wG8XtF("Input bitmap size mismatch.", bitmap.getByteCount() == (imageWidth * imageHeight) * 4);
        copyRgbaToBitmap(packet, bitmap, imageWidth, imageHeight);
    }

    public static Bitmap getBitmap(Packet packet) {
        int imageNumChannels = PacketGetter.getImageNumChannels(packet);
        if (imageNumChannels == 1) {
            return getBitmapFromGray8(packet);
        }
        if (imageNumChannels == 3) {
            return getBitmapFromRgb(packet);
        }
        if (imageNumChannels == 4) {
            return getBitmapFromRgba(packet);
        }
        w0AmcI.qLct9R1Ik(lwH0w.pCMOplmOO(imageNumChannels, "Unsupported number of channels: "));
        return null;
    }

    public static Bitmap getBitmapFromGray8(Packet packet) {
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        Bitmap createBitmap = Bitmap.createBitmap(imageWidth, imageHeight, Bitmap.Config.ALPHA_8);
        copyGray8ToBitmap(packet, createBitmap, imageWidth, imageHeight);
        return createBitmap;
    }

    public static Bitmap getBitmapFromRgb(Packet packet) {
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        Bitmap createBitmap = Bitmap.createBitmap(imageWidth, imageHeight, Bitmap.Config.ARGB_8888);
        copyRgbToBitmap(packet, createBitmap, imageWidth, imageHeight);
        return createBitmap;
    }

    public static Bitmap getBitmapFromRgba(Packet packet) {
        int imageWidth = PacketGetter.getImageWidth(packet);
        int imageHeight = PacketGetter.getImageHeight(packet);
        Bitmap createBitmap = Bitmap.createBitmap(imageWidth, imageHeight, Bitmap.Config.ARGB_8888);
        copyRgbaToBitmap(packet, createBitmap, imageWidth, imageHeight);
        return createBitmap;
    }

    private static void copyGray8ToBitmap(Packet packet, Bitmap bitmap, int i, int i2) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i2);
        gFtJR2g0.YjE2wtb2(String.format(Locale.getDefault(), "Got error from getImageData, returning null Bitmap. Image width %d, height %d", Integer.valueOf(i), Integer.valueOf(i2)), PacketGetter.getImageData(packet, allocateDirect));
        bitmap.copyPixelsFromBuffer(allocateDirect);
    }

    private static void copyRgbToBitmap(Packet packet, Bitmap bitmap, int i, int i2) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
        PacketGetter.getRgbaFromRgb(packet, allocateDirect);
        bitmap.copyPixelsFromBuffer(allocateDirect);
    }

    private static void copyRgbaToBitmap(Packet packet, Bitmap bitmap, int i, int i2) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        gFtJR2g0.YjE2wtb2(String.format(Locale.getDefault(), "Got error from getImageData, returning null Bitmap. Image width %d, height %d", Integer.valueOf(i), Integer.valueOf(i2)), PacketGetter.getImageData(packet, allocateDirect));
        bitmap.copyPixelsFromBuffer(allocateDirect);
    }
}
