package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class A212o {
    public static final float[] f6rOkeW;

    static {
        float f;
        float nccOKIk2y;
        float f2;
        float f3;
        float f4;
        float f5;
        float nccOKIk2y2;
        float f6;
        float UI_f7;
        float f8;
        float[] fArr = new float[Token.ASSIGN_SUB];
        f6rOkeW = fArr;
        float[] fArr2 = new float[Token.ASSIGN_SUB];
        float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
        int i = 0;
        float f10 = 0.0f;
        while (true) {
            float f11 = 1.0f;
            if (i >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f12 = i / 100.0f;
            float f13 = 1.0f;
            while (true) {
                f = 2.0f;
                nccOKIk2y = v9PYFr2V.nccOKIk2y(f13, Ads_f9, 2.0f, Ads_f9);
                f2 = f11 - nccOKIk2y;
                f3 = nccOKIk2y * 3.0f * f2;
                f4 = nccOKIk2y * nccOKIk2y * nccOKIk2y;
                float efpUr = v9PYFr2V.efpUr(nccOKIk2y, 0.35000002f, f2 * 0.175f, f3) + f4;
                f5 = f11;
                if (Math.abs(efpUr - f12) < 1.0E-5d) {
                    break;
                }
                if (efpUr > f12) {
                    f13 = nccOKIk2y;
                } else {
                    Ads_f9 = nccOKIk2y;
                }
                f11 = f5;
            }
            float f14 = 0.5f;
            fArr[i] = (((f2 * 0.5f) + nccOKIk2y) * f3) + f4;
            float f15 = f5;
            while (true) {
                nccOKIk2y2 = v9PYFr2V.nccOKIk2y(f15, f10, f, f10);
                f6 = f5 - nccOKIk2y2;
                UI_f7 = nccOKIk2y2 * 3.0f * f6;
                f8 = nccOKIk2y2 * nccOKIk2y2 * nccOKIk2y2;
                float efpUr2 = v9PYFr2V.efpUr(f6, f14, nccOKIk2y2, UI_f7) + f8;
                if (Math.abs(efpUr2 - f12) >= 1.0E-5d) {
                    if (efpUr2 > f12) {
                        f15 = nccOKIk2y2;
                    } else {
                        f10 = nccOKIk2y2;
                    }
                    f14 = 0.5f;
                    f = 2.0f;
                }
            }
            fArr2[i] = (((nccOKIk2y2 * 0.35000002f) + (f6 * 0.175f)) * UI_f7) + f8;
            i++;
        }
    }

    public static EBLOU6f4 f6rOkeW(float f) {
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        float f3 = 1.0f;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        int i = (int) (100.0f * j8bBm6Bc);
        if (i < 100) {
            float f4 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = f6rOkeW;
            float f5 = fArr[i];
            float f6 = (fArr[i2] - f5) / ((i2 / 100.0f) - f4);
            float whjgU = v9PYFr2V.whjgU(j8bBm6Bc, f4, f6, f5);
            f2 = f6;
            f3 = whjgU;
        }
        return new EBLOU6f4(f3, f2);
    }
}
