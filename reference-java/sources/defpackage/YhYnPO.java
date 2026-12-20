package defpackage;

/* loaded from: classes.dex */
public final class YhYnPO extends oCnYhsj {
    public final /* synthetic */ int ul9uLJUM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ YhYnPO(int i, int i2, long j, String str) {
        super(i, j, str);
        this.ul9uLJUM = i2;
    }

    @Override // defpackage.oCnYhsj
    public final long UgSSdblux(float f, float f2, float f3, float f4, oCnYhsj ocnyhsj) {
        switch (this.ul9uLJUM) {
            case 0:
                float[] fArr = EffectDef_r20.HFMOOd6dn;
                float f5 = f / fArr[0];
                float f6 = f2 / fArr[1];
                float UI_f7 = f3 / fArr[2];
                float cbrt = f5 > 0.008856452f ? (float) Math.cbrt(f5) : (f5 * 7.787037f) + 0.13793103f;
                float cbrt2 = f6 > 0.008856452f ? (float) Math.cbrt(f6) : (f6 * 7.787037f) + 0.13793103f;
                float cbrt3 = UI_f7 > 0.008856452f ? (float) Math.cbrt(UI_f7) : (UI_f7 * 7.787037f) + 0.13793103f;
                float f8 = (116.0f * cbrt2) - 16.0f;
                float Ads_f9 = (cbrt - cbrt2) * 500.0f;
                float f10 = (cbrt2 - cbrt3) * 200.0f;
                if (f8 < TimelineKeyframeEngine.ezDzCv6) {
                    f8 = 0.0f;
                }
                if (f8 > 100.0f) {
                    f8 = 100.0f;
                }
                if (Ads_f9 < -128.0f) {
                    Ads_f9 = -128.0f;
                }
                if (Ads_f9 > 128.0f) {
                    Ads_f9 = 128.0f;
                }
                if (f10 < -128.0f) {
                    f10 = -128.0f;
                }
                return Timeline_an1.f6rOkeW(f8, Ads_f9, f10 <= 128.0f ? f10 : 128.0f, f4, ocnyhsj);
            default:
                if (f < -2.0f) {
                    f = -2.0f;
                }
                if (f > 2.0f) {
                    f = 2.0f;
                }
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                return Timeline_an1.f6rOkeW(f, f2, f3 <= 2.0f ? f3 : 2.0f, f4, ocnyhsj);
        }
    }

    @Override // defpackage.oCnYhsj
    public final float f6rOkeW(int i) {
        switch (this.ul9uLJUM) {
            case 0:
                return i == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // defpackage.oCnYhsj
    public final float l844Z(float f, float f2, float f3) {
        switch (this.ul9uLJUM) {
            case 0:
                if (f < TimelineKeyframeEngine.ezDzCv6) {
                    f = 0.0f;
                }
                if (f > 100.0f) {
                    f = 100.0f;
                }
                if (f3 < -128.0f) {
                    f3 = -128.0f;
                }
                if (f3 > 128.0f) {
                    f3 = 128.0f;
                }
                float f4 = ((f + 16.0f) / 116.0f) - (f3 * 0.005f);
                return (f4 > 0.20689656f ? f4 * f4 * f4 : 0.12841855f * (f4 - 0.13793103f)) * EffectDef_r20.HFMOOd6dn[2];
            default:
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                if (f3 > 2.0f) {
                    return 2.0f;
                }
                return f3;
        }
    }

    @Override // defpackage.oCnYhsj
    public final long ul9uLJUM(float f, float f2, float f3) {
        long floatToRawIntBits;
        long j;
        switch (this.ul9uLJUM) {
            case 0:
                if (f < TimelineKeyframeEngine.ezDzCv6) {
                    f = 0.0f;
                }
                if (f > 100.0f) {
                    f = 100.0f;
                }
                if (f2 < -128.0f) {
                    f2 = -128.0f;
                }
                if (f2 > 128.0f) {
                    f2 = 128.0f;
                }
                float f4 = (f + 16.0f) / 116.0f;
                float f5 = (f2 * 0.002f) + f4;
                float f6 = f5 > 0.20689656f ? f5 * f5 * f5 : (f5 - 0.13793103f) * 0.12841855f;
                float UI_f7 = f4 > 0.20689656f ? f4 * f4 * f4 : (f4 - 0.13793103f) * 0.12841855f;
                float[] fArr = EffectDef_r20.HFMOOd6dn;
                float f8 = f6 * fArr[0];
                float Ads_f9 = UI_f7 * fArr[1];
                long floatToRawIntBits2 = Float.floatToRawIntBits(f8);
                floatToRawIntBits = Float.floatToRawIntBits(Ads_f9);
                j = floatToRawIntBits2 << 32;
                break;
            default:
                if (f < -2.0f) {
                    f = -2.0f;
                }
                if (f > 2.0f) {
                    f = 2.0f;
                }
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                float f10 = f2 <= 2.0f ? f2 : 2.0f;
                long floatToRawIntBits3 = Float.floatToRawIntBits(f);
                floatToRawIntBits = Float.floatToRawIntBits(f10);
                j = floatToRawIntBits3 << 32;
                break;
        }
        return j | (floatToRawIntBits & 4294967295L);
    }

    @Override // defpackage.oCnYhsj
    public final float whjgU(int i) {
        switch (this.ul9uLJUM) {
            case 0:
                if (i == 0) {
                    return TimelineKeyframeEngine.ezDzCv6;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }
}
