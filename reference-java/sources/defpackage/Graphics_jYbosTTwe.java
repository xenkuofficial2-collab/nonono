package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class Graphics_jYbosTTwe {
    public static final ZiYF2Xle f6rOkeW = new ZiYF2Xle(0.75f, 64, 0, true);
    public static final ypHWXh whjgU;

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new sQ0XsBTfx(5));
        newSingleThreadExecutor.getClass();
        whjgU = new ypHWXh(newSingleThreadExecutor);
    }

    public static Bitmap ezDzCv6(String str, Bitmap bitmap, Rect rect) {
        DataModel_yluye nRQYckxJL;
        if (!EffectDef_vg0.QsFrG(str).f6rOkeW() || (nRQYckxJL = EffectDef_vg0.nRQYckxJL(str)) == null) {
            return null;
        }
        int intValue = ((Number) nRQYckxJL.ADIKda).intValue();
        int intValue2 = ((Number) nRQYckxJL.AAWjF6fH).intValue();
        if (intValue <= bitmap.getWidth()) {
            return null;
        }
        float width = intValue / bitmap.getWidth();
        float height = intValue2 / bitmap.getHeight();
        Rect rect2 = new Rect(EffectDef_p54LN8d.Nz1TwXGk((int) ((rect.left - 1) * width), 0, intValue - 1), EffectDef_p54LN8d.Nz1TwXGk((int) ((rect.top - 1) * height), 0, intValue2 - 1), EffectDef_p54LN8d.Nz1TwXGk((int) ((rect.right + 1) * width), 1, intValue), EffectDef_p54LN8d.Nz1TwXGk((int) ((rect.bottom + 1) * height), 1, intValue2));
        if (rect2.width() <= 0 || rect2.height() <= 0) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = EffectDef_vg0.tGbU5au(Math.max(rect2.width(), rect2.height()), 96);
        BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(str, false);
        if (newInstance == null) {
            return null;
        }
        try {
            return newInstance.decodeRegion(rect2, options);
        } finally {
            newInstance.recycle();
        }
    }

    public static Rect f6rOkeW(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        if (!bitmap.hasAlpha()) {
            return new Rect(0, 0, width, height);
        }
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = width;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = i5 * width;
            int i7 = -1;
            int Ads_i8 = -1;
            for (int UI_i9 = 0; UI_i9 < width; UI_i9++) {
                if ((iArr[i6 + UI_i9] >>> 24) > 16) {
                    if (i7 < 0) {
                        i7 = UI_i9;
                    }
                    Ads_i8 = UI_i9;
                }
            }
            if (i7 >= 0) {
                if (i < 0) {
                    i = i5;
                }
                if (i7 < i4) {
                    i4 = i7;
                }
                i3 = i5;
                if (Ads_i8 > i2) {
                    i2 = Ads_i8;
                }
            }
        }
        if (i < 0) {
            return null;
        }
        return new Rect(i4, i, i2 + 1, i3 + 1);
    }

    public static Bitmap whjgU(Bitmap bitmap, Rect rect) {
        int max = (int) (Math.max(rect.width(), rect.height()) * 0.06f);
        if (max < 1) {
            max = 1;
        }
        int i = rect.left - max;
        if (i < 0) {
            i = 0;
        }
        int i2 = rect.top - max;
        int i3 = i2 >= 0 ? i2 : 0;
        int i4 = rect.right + max;
        int width = bitmap.getWidth();
        if (i4 > width) {
            i4 = width;
        }
        int i5 = rect.bottom + max;
        int height = bitmap.getHeight();
        if (i5 > height) {
            i5 = height;
        }
        int i6 = i4 - i;
        if (i6 < 1) {
            i6 = 1;
        }
        int i7 = i5 - i3;
        if (i7 < 1) {
            i7 = 1;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i3, i6, i7);
        createBitmap.getClass();
        if (createBitmap != bitmap) {
            bitmap.recycle();
        }
        float f = i7;
        float f2 = i6;
        float min = Math.min(1.0f, Math.min(96.0f / f, 192.0f / f2));
        if (min >= 1.0f) {
            return createBitmap;
        }
        int Ads_i8 = (int) (f2 * min);
        if (Ads_i8 < 1) {
            Ads_i8 = 1;
        }
        int UI_i9 = (int) (f * min);
        if (UI_i9 < 1) {
            UI_i9 = 1;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, Ads_i8, UI_i9, true);
        createScaledBitmap.getClass();
        if (createScaledBitmap != createBitmap) {
            createBitmap.recycle();
        }
        return createScaledBitmap;
    }
}
