package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;

/* loaded from: classes.dex */
public final class Graphics_k9dQ8 {
    public final float ezDzCv6;
    public final boolean f6rOkeW;
    public final long l844Z;
    public final LfEb3 ul9uLJUM;
    public final float whjgU;

    public Graphics_k9dQ8(Bitmap bitmap, boolean Ads_z) {
        long floatToRawIntBits;
        this.f6rOkeW = Ads_z;
        float width = bitmap.getWidth();
        this.whjgU = width;
        float height = bitmap.getHeight();
        this.ezDzCv6 = height;
        this.ul9uLJUM = new LfEb3(new BitmapShader(EffectDef_wMIEmhTEE.M2b6zB(new Graphics_d1CbL(bitmap)), EffectDef_yk.VIhQS3(0), EffectDef_yk.VIhQS3(0)), 0);
        if (Ads_z) {
            floatToRawIntBits = 0;
        } else {
            floatToRawIntBits = (Float.floatToRawIntBits(r7) & 4294967295L) | (Float.floatToRawIntBits(Math.min(width, height) * 0.1f) << 32);
        }
        this.l844Z = floatToRawIntBits;
    }
}
