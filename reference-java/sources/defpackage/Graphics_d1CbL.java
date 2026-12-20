package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class Graphics_d1CbL {
    public final Bitmap f6rOkeW;

    public Graphics_d1CbL(Bitmap bitmap) {
        this.f6rOkeW = bitmap;
    }

    public final int f6rOkeW() {
        Bitmap.Config config = this.f6rOkeW.getConfig();
        config.getClass();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }

    public final void whjgU(int i, int i2, int i3, int[] iArr) {
        Bitmap M2b6zB = EffectDef_wMIEmhTEE.M2b6zB(this);
        boolean Ads_z = false;
        if (M2b6zB.getConfig() == Bitmap.Config.HARDWARE) {
            M2b6zB = M2b6zB.copy(Bitmap.Config.ARGB_8888, false);
            Ads_z = true;
        }
        Bitmap bitmap = M2b6zB;
        bitmap.getPixels(iArr, 0, i3, 0, 0, i, i2);
        if (Ads_z) {
            bitmap.recycle();
        }
    }
}
