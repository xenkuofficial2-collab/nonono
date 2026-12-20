package defpackage;

/* loaded from: classes.dex */
public final class km9F04xb extends oCnYhsj {
    public static final float[] HFMOOd6dn;
    public static final float[] UgSSdblux;
    public static final float[] l844Z;
    public static final float[] ul9uLJUM;

    static {
        float[] JDp16 = EffectDef_P7QN3tBz.JDp16(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, EffectDef_P7QN3tBz.LyrUgTu((float[]) UI_UCRH6ME.yzolvGg.AAWjF6fH, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        ul9uLJUM = JDp16;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        l844Z = fArr;
        UgSSdblux = EffectDef_P7QN3tBz.wG8XtF(JDp16);
        HFMOOd6dn = EffectDef_P7QN3tBz.wG8XtF(fArr);
    }

    @Override // defpackage.oCnYhsj
    public final long UgSSdblux(float f, float f2, float f3, float f4, oCnYhsj ocnyhsj) {
        float[] fArr = ul9uLJUM;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float UI_f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        float rGxYDgGQl = AudioDecodeAAC_Merged.rGxYDgGQl(f5);
        float rGxYDgGQl2 = AudioDecodeAAC_Merged.rGxYDgGQl(f6);
        float rGxYDgGQl3 = AudioDecodeAAC_Merged.rGxYDgGQl(UI_f7);
        float[] fArr2 = l844Z;
        return Timeline_an1.f6rOkeW((fArr2[6] * rGxYDgGQl3) + (fArr2[3] * rGxYDgGQl2) + (fArr2[0] * rGxYDgGQl), (fArr2[7] * rGxYDgGQl3) + (fArr2[4] * rGxYDgGQl2) + (fArr2[1] * rGxYDgGQl), (fArr2[8] * rGxYDgGQl3) + (fArr2[5] * rGxYDgGQl2) + (fArr2[2] * rGxYDgGQl), f4, ocnyhsj);
    }

    @Override // defpackage.oCnYhsj
    public final float f6rOkeW(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    @Override // defpackage.oCnYhsj
    public final float l844Z(float f, float f2, float f3) {
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = HFMOOd6dn;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float UI_f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float Ads_f9 = f6 * f6 * f6;
        float f10 = UI_f7 * UI_f7 * UI_f7;
        float[] fArr2 = UgSSdblux;
        return (fArr2[8] * f10) + (fArr2[5] * Ads_f9) + (fArr2[2] * f8);
    }

    @Override // defpackage.oCnYhsj
    public final long ul9uLJUM(float f, float f2, float f3) {
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = HFMOOd6dn;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float UI_f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float Ads_f9 = f6 * f6 * f6;
        float f10 = UI_f7 * UI_f7 * UI_f7;
        float[] fArr2 = UgSSdblux;
        return (Float.floatToRawIntBits((fArr2[6] * f10) + ((fArr2[3] * Ads_f9) + (fArr2[0] * f8))) << 32) | (4294967295L & Float.floatToRawIntBits((fArr2[7] * f10) + (fArr2[4] * Ads_f9) + (fArr2[1] * f8)));
    }

    @Override // defpackage.oCnYhsj
    public final float whjgU(int i) {
        if (i == 0) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return -0.5f;
    }
}
