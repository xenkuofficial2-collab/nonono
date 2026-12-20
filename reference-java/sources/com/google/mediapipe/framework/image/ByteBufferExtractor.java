package com.google.mediapipe.framework.image;

import android.graphics.Bitmap;
import defpackage.hLre3N;
import defpackage.lwH0w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ByteBufferExtractor {

    public static abstract class Result {
        public static Result create(ByteBuffer byteBuffer, int i) {
            return new AutoValue_ByteBufferExtractor_Result(byteBuffer, i);
        }

        public abstract ByteBuffer buffer();

        public abstract int format();
    }

    private ByteBufferExtractor() {
    }

    private static int adviseImageFormat(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return 1;
        }
        throw new IllegalArgumentException("Extracting ByteBuffer from a MPImage created by a Bitmap in config " + bitmap.getConfig() + " is not supported");
    }

    private static ByteBuffer convertByteBuffer(ByteBuffer byteBuffer, int i, int i2) {
        if (i == 2 && i2 == 1) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect((byteBuffer.capacity() / 3) * 4);
            byte[] bArr = new byte[allocateDirect.capacity()];
            byteBuffer.get(bArr, 0, byteBuffer.capacity());
            byteBuffer.rewind();
            int capacity = byteBuffer.capacity();
            int capacity2 = allocateDirect.capacity();
            while (capacity != capacity2) {
                bArr[capacity2 - 1] = -1;
                bArr[capacity2 - 2] = bArr[capacity - 1];
                bArr[capacity2 - 3] = bArr[capacity - 2];
                capacity2 -= 4;
                capacity -= 3;
                bArr[capacity2] = bArr[capacity];
            }
            allocateDirect.put(bArr, 0, allocateDirect.capacity());
            allocateDirect.rewind();
            return allocateDirect;
        }
        if (i != 1 || i2 != 2) {
            Locale locale = Locale.ENGLISH;
            hLre3N.wZgCypW(lwH0w.yzolvGg("Convert bytebuffer image format from ", " to ", i, " is not supported", i2));
            return null;
        }
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect((byteBuffer.capacity() / 4) * 3);
        int capacity3 = byteBuffer.capacity();
        byte[] bArr2 = new byte[capacity3];
        byteBuffer.get(bArr2, 0, byteBuffer.capacity());
        byteBuffer.rewind();
        int i3 = 0;
        for (int i4 = 0; i4 < capacity3; i4 += 4) {
            bArr2[i3] = bArr2[i4];
            int i5 = i3 + 2;
            bArr2[i3 + 1] = bArr2[i4 + 1];
            i3 += 3;
            bArr2[i5] = bArr2[i4 + 2];
        }
        allocateDirect2.put(bArr2, 0, allocateDirect2.capacity());
        allocateDirect2.rewind();
        return allocateDirect2;
    }

    public static ByteBuffer extract(MPImage mPImage, int i) {
        MPImageContainer container = mPImage.getContainer(MPImageProperties.builder().setStorageType(2).setImageFormat(i).build());
        if (container != null) {
            return ((ByteBufferImageContainer) container).getByteBuffer().asReadOnlyBuffer().order(ByteOrder.nativeOrder());
        }
        MPImageContainer container2 = mPImage.getContainer(2);
        if (container2 != null) {
            ByteBufferImageContainer byteBufferImageContainer = (ByteBufferImageContainer) container2;
            return convertByteBuffer(byteBufferImageContainer.getByteBuffer(), byteBufferImageContainer.getImageFormat(), i).asReadOnlyBuffer().order(ByteOrder.nativeOrder());
        }
        MPImageContainer container3 = mPImage.getContainer(1);
        if (container3 == null) {
            hLre3N.wZgCypW("Extracting ByteBuffer from a MPImage created by objects other than Bitmap or Bytebuffer is not supported");
            return null;
        }
        ByteBuffer asReadOnlyBuffer = extractByteBufferFromBitmap(((BitmapImageContainer) container3).getBitmap(), i).asReadOnlyBuffer();
        mPImage.addContainer(new ByteBufferImageContainer(asReadOnlyBuffer, i));
        return asReadOnlyBuffer;
    }

    private static ByteBuffer extractByteBufferFromBitmap(Bitmap bitmap, int i) {
        if (bitmap.isPremultiplied()) {
            hLre3N.wZgCypW("Extracting ByteBuffer from a MPImage created by a premultiplied Bitmap is not supported");
            return null;
        }
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            if (i == 1) {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bitmap.getByteCount());
                bitmap.copyPixelsToBuffer(allocateDirect);
                allocateDirect.rewind();
                return allocateDirect;
            }
            if (i == 2) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i2 = width * height;
                int[] iArr = new int[i2];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(i2 * 3);
                allocateDirect2.order(ByteOrder.nativeOrder());
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = iArr[i3];
                    allocateDirect2.put((byte) ((i4 >> 16) & 255));
                    allocateDirect2.put((byte) ((i4 >> 8) & 255));
                    allocateDirect2.put((byte) (i4 & 255));
                }
                allocateDirect2.rewind();
                return allocateDirect2;
            }
        }
        hLre3N.pCMOplmOO("Extracting ByteBuffer from a MPImage created by Bitmap and convert from %s to format %d is not supported", new Object[]{bitmap.getConfig(), Integer.valueOf(i)});
        return null;
    }

    public static Result extractInRecommendedFormat(MPImage mPImage) {
        MPImageContainer container = mPImage.getContainer(1);
        if (container != null) {
            Bitmap bitmap = ((BitmapImageContainer) container).getBitmap();
            int adviseImageFormat = adviseImageFormat(bitmap);
            Result create = Result.create(extractByteBufferFromBitmap(bitmap, adviseImageFormat).asReadOnlyBuffer(), adviseImageFormat);
            mPImage.addContainer(new ByteBufferImageContainer(create.buffer(), create.format()));
            return create;
        }
        MPImageContainer container2 = mPImage.getContainer(2);
        if (container2 != null) {
            ByteBufferImageContainer byteBufferImageContainer = (ByteBufferImageContainer) container2;
            return Result.create(byteBufferImageContainer.getByteBuffer().asReadOnlyBuffer(), byteBufferImageContainer.getImageFormat());
        }
        hLre3N.wZgCypW("Extract ByteBuffer from a MPImage created by objects other than Bitmap or Bytebuffer is not supported");
        return null;
    }

    public static ByteBuffer extract(MPImage mPImage) {
        MPImageContainer container = mPImage.getContainer();
        if (container.getImageProperties().getStorageType() == 2) {
            return ((ByteBufferImageContainer) container).getByteBuffer().asReadOnlyBuffer().order(ByteOrder.nativeOrder());
        }
        hLre3N.wZgCypW("Extract ByteBuffer from a MPImage created by objects other than Bytebuffer is not supported");
        return null;
    }
}
