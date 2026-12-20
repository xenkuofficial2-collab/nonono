package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;

/* loaded from: classes.dex */
public final class Graphics_kjxMy4j {
    public final LfEb3 ezDzCv6;
    public final float f6rOkeW;
    public final float whjgU;

    public Graphics_kjxMy4j(Bitmap bitmap) {
        this.f6rOkeW = bitmap.getWidth();
        this.whjgU = bitmap.getHeight();
        this.ezDzCv6 = new LfEb3(new BitmapShader(EffectDef_wMIEmhTEE.M2b6zB(new Graphics_d1CbL(bitmap)), EffectDef_yk.VIhQS3(2), EffectDef_yk.VIhQS3(2)), 0);
    }
}
