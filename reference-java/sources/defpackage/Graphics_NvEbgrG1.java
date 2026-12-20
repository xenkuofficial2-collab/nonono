package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class Graphics_NvEbgrG1 {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("image/png", "image/jpeg", "image/webp", "image/bmp", "image/x-ms-bmp");

    public static final lSDO98 f6rOkeW(int i, byte[] bArr) {
        bArr.getClass();
        if (1 > i || i >= 2049) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
        long length = bArr.length;
        rqxaqq.getClass();
        rQxAQQ.f6rOkeW(length, 67108864L, "image bytes");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i2 = options.outWidth;
        ODAl9zR2E oDAl9zR2E = ODAl9zR2E.K9OlLG;
        if (i2 <= 0 || options.outHeight <= 0 || !f6rOkeW.contains(options.outMimeType)) {
            throw new ryLm9ErVE(oDAl9zR2E, null, null, 6);
        }
        rQxAQQ.f6rOkeW(options.outWidth * options.outHeight, 64000000L, "image pixels");
        int i3 = 1;
        while (((Math.max(options.outWidth, options.outHeight) + i3) - 1) / i3 > i) {
            i3 *= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i3;
        options2.inScaled = false;
        options2.inPremultiplied = false;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options2.inPreferredConfig = config;
        options2.inPreferredColorSpace = options.outColorSpace;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
        if (decodeByteArray == null) {
            throw new ryLm9ErVE(oDAl9zR2E, null, null, 6);
        }
        try {
            if (decodeByteArray.getConfig() == config && !decodeByteArray.isPremultiplied() && decodeByteArray.getWidth() <= i && decodeByteArray.getHeight() <= i) {
                if ((decodeByteArray.getRowBytes() * decodeByteArray.getHeight()) + decodeByteArray.getAllocationByteCount() <= 33554432) {
                    byte[] bArr2 = new byte[decodeByteArray.getRowBytes() * decodeByteArray.getHeight()];
                    decodeByteArray.copyPixelsToBuffer(ByteBuffer.wrap(bArr2));
                    int width = decodeByteArray.getWidth();
                    int height = decodeByteArray.getHeight();
                    int rowBytes = decodeByteArray.getRowBytes();
                    decodeByteArray.recycle();
                    int i4 = width * 4;
                    if (rowBytes == i4) {
                        return new lSDO98(bArr2, width, height);
                    }
                    byte[] bArr3 = new byte[width * height * 4];
                    for (int i5 = 0; i5 < height; i5++) {
                        int i6 = i5 * rowBytes;
                        vgE25n5N.UhKhm3qDn(i5 * width * 4, i6, i6 + i4, bArr2, bArr3);
                    }
                    lSDO98 lsdo98 = new lSDO98(bArr3, width, height);
                    if (!decodeByteArray.isRecycled()) {
                        decodeByteArray.recycle();
                    }
                    return lsdo98;
                }
            }
            throw new ryLm9ErVE(oDAl9zR2E, null, null, 6);
        } finally {
            if (!decodeByteArray.isRecycled()) {
                decodeByteArray.recycle();
            }
        }
    }
}
