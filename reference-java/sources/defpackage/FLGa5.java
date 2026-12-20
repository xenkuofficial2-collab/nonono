package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class FLGa5 {
    public static final long AAWjF6fH;
    public static final long ADIKda;
    public static final long ETXmI;
    public static final long HFMOOd6dn;
    public static final /* synthetic */ int LyrUgTu = 0;
    public static final long QVd7WzeM;
    public static final long UgSSdblux;
    public static final long l844Z;
    public static final long pCMOplmOO;
    public static final long yzolvGg;
    public final long f6rOkeW;
    public static final long whjgU = Timeline_an1.ezDzCv6(4278190080L);
    public static final long ezDzCv6 = Timeline_an1.ezDzCv6(4282664004L);
    public static final long ul9uLJUM = Timeline_an1.ezDzCv6(4287137928L);

    static {
        Timeline_an1.ezDzCv6(4291611852L);
        l844Z = Timeline_an1.ezDzCv6(4294967295L);
        UgSSdblux = Timeline_an1.ezDzCv6(4294901760L);
        HFMOOd6dn = Timeline_an1.ezDzCv6(4278255360L);
        pCMOplmOO = Timeline_an1.ezDzCv6(4278190335L);
        ADIKda = Timeline_an1.ezDzCv6(4294967040L);
        AAWjF6fH = Timeline_an1.ezDzCv6(4278255615L);
        QVd7WzeM = Timeline_an1.ezDzCv6(4294902015L);
        ETXmI = Timeline_an1.whjgU(0);
        float[] fArr = JUCKfGo.f6rOkeW;
        yzolvGg = Timeline_an1.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, JUCKfGo.O6GpiiET);
    }

    public /* synthetic */ FLGa5(long j) {
        this.f6rOkeW = j;
    }

    public static String AAWjF6fH(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(ADIKda(j));
        sb.append(", ");
        sb.append(pCMOplmOO(j));
        sb.append(", ");
        sb.append(UgSSdblux(j));
        sb.append(", ");
        sb.append(l844Z(j));
        sb.append(", ");
        return lwH0w.K9OlLG(sb, HFMOOd6dn(j).f6rOkeW, ')');
    }

    public static final float ADIKda(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) EffectDef_sZJ9jWcP.LjzdkTaiR((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.DOT;
            }
            int Ads_i8 = i;
            i2 = i7;
            i3 = Ads_i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - F9UUDm.f6rOkeW;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final oCnYhsj HFMOOd6dn(long j) {
        float[] fArr = JUCKfGo.f6rOkeW;
        return JUCKfGo.u7AVZt5[(int) (j & 63)];
    }

    public static final float UgSSdblux(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) EffectDef_sZJ9jWcP.LjzdkTaiR((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.DOT;
            }
            int Ads_i8 = i;
            i2 = i7;
            i3 = Ads_i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - F9UUDm.f6rOkeW;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static long ezDzCv6(long j, float f) {
        return Timeline_an1.f6rOkeW(ADIKda(j), pCMOplmOO(j), UgSSdblux(j), f, HFMOOd6dn(j));
    }

    public static final /* synthetic */ FLGa5 f6rOkeW(long j) {
        return new FLGa5(j);
    }

    public static final float l844Z(long j) {
        float LjzdkTaiR;
        float f;
        if ((63 & j) == 0) {
            LjzdkTaiR = (float) EffectDef_sZJ9jWcP.LjzdkTaiR((j >>> 56) & 255);
            f = 255.0f;
        } else {
            LjzdkTaiR = (float) EffectDef_sZJ9jWcP.LjzdkTaiR((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return LjzdkTaiR / f;
    }

    public static final float pCMOplmOO(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) EffectDef_sZJ9jWcP.LjzdkTaiR((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.DOT;
            }
            int Ads_i8 = i;
            i2 = i7;
            i3 = Ads_i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - F9UUDm.f6rOkeW;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final boolean ul9uLJUM(long j, long j2) {
        return j == j2;
    }

    public static final long whjgU(long j, oCnYhsj ocnyhsj) {
        HjC7Qbc8R hjC7Qbc8R;
        oCnYhsj HFMOOd6dn2 = HFMOOd6dn(j);
        int i = HFMOOd6dn2.ezDzCv6;
        int i2 = ocnyhsj.ezDzCv6;
        if ((i | i2) < 0) {
            hjC7Qbc8R = EffectDef_P7QN3tBz.VqSO4Lt(HFMOOd6dn2, ocnyhsj);
        } else {
            Gd97N gd97N = mS290GOm.f6rOkeW;
            int i3 = i | (i2 << 6);
            Object whjgU2 = gd97N.whjgU(i3);
            if (whjgU2 == null) {
                whjgU2 = EffectDef_P7QN3tBz.VqSO4Lt(HFMOOd6dn2, ocnyhsj);
                gd97N.pCMOplmOO(i3, whjgU2);
            }
            hjC7Qbc8R = (HjC7Qbc8R) whjgU2;
        }
        return hjC7Qbc8R.f6rOkeW(j);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof FLGa5) {
            return this.f6rOkeW == ((FLGa5) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return AAWjF6fH(this.f6rOkeW);
    }
}
