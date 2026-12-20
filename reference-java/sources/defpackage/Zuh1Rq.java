package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class Zuh1Rq {
    public static final Set f6rOkeW = MediaCodec_L8WylxF6.v1apS("bend", "curl", "bender", "page_turn", "squeeze", "offset", "camera_shake");

    public static float HFMOOd6dn(float f) {
        if (Float.isNaN(f) || f <= TimelineKeyframeEngine.ezDzCv6) {
            return Float.POSITIVE_INFINITY;
        }
        return f == Float.POSITIVE_INFINITY ? f : (float) Math.pow(2.0d, Math.ceil(ModelVideoImportPipeline.vm8bbaTX(f) * 2.0d) / 2.0d);
    }

    public static int[] UgSSdblux(float f, float f2, float f3, float f4, int i) {
        if (f < 1.0f || f2 < 1.0f) {
            return null;
        }
        float min = Math.min(4000000.0f, i * 4.0f);
        float HFMOOd6dn = HFMOOd6dn(f3 / f);
        float HFMOOd6dn2 = HFMOOd6dn(f4 / f2);
        if (Math.abs(HFMOOd6dn) > Float.MAX_VALUE || Math.abs(HFMOOd6dn2) > Float.MAX_VALUE) {
            HFMOOd6dn = Math.min(4096.0f / f, Math.min(4096.0f / f2, (float) Math.sqrt(min / (f * f2))));
            HFMOOd6dn2 = HFMOOd6dn;
        }
        float f5 = f * HFMOOd6dn;
        float f6 = f2 * HFMOOd6dn2;
        float min2 = f5 > 4096.0f ? Math.min(1.0f, 4096.0f / f5) : 1.0f;
        if (f6 > 4096.0f) {
            min2 = Math.min(min2, 4096.0f / f6);
        }
        if (f6 * min2 * f5 * min2 > min) {
            min2 *= (float) Math.sqrt(min / r7);
        }
        return new int[]{EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f5 * min2), 1, 4096), EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f6 * min2), 1, 4096)};
    }

    public static float[] ezDzCv6(int i, int i2, float[] fArr) {
        fArr.getClass();
        float[] ul9uLJUM = ul9uLJUM(fArr, i, i2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float[] ul9uLJUM2 = ul9uLJUM(fArr, i, i2, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        float[] ul9uLJUM3 = ul9uLJUM(fArr, i, i2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float[] ul9uLJUM4 = ul9uLJUM(fArr, i, i2, 1.0f, 1.0f);
        if (ul9uLJUM == null || ul9uLJUM2 == null || ul9uLJUM3 == null || ul9uLJUM4 == null) {
            return new float[]{Float.NaN, Float.NaN};
        }
        float max = Math.max(l844Z(ul9uLJUM, ul9uLJUM2), l844Z(ul9uLJUM3, ul9uLJUM4));
        float max2 = Math.max(l844Z(ul9uLJUM, ul9uLJUM3), l844Z(ul9uLJUM2, ul9uLJUM4));
        if (Math.abs(max) > Float.MAX_VALUE || Math.abs(max) <= TimelineKeyframeEngine.ezDzCv6) {
            max = Float.NaN;
        }
        if (Math.abs(max2) > Float.MAX_VALUE || Math.abs(max2) <= TimelineKeyframeEngine.ezDzCv6) {
            max2 = Float.NaN;
        }
        return new float[]{max, max2};
    }

    public static boolean f6rOkeW(int i, ArrayList arrayList) {
        vga4y9f vga4y9fVar;
        String str = (String) BVWVeKmIb.rhcemTaC(arrayList, i);
        if (str != null) {
            if (str.equals("repeater")) {
                if (i == 0) {
                    return true;
                }
            } else if (str.equals("motion_tile")) {
                Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i);
                if ((rinpGNjq6 instanceof Collection) && ((Collection) rinpGNjq6).isEmpty()) {
                    return true;
                }
                Iterator it = rinpGNjq6.iterator();
                do {
                    vga4y9fVar = (vga4y9f) it;
                    if (!vga4y9fVar.QVd7WzeM) {
                        return true;
                    }
                } while (!EffectDef_kpF3wsvz.efpUr(arrayList.get(vga4y9fVar.nextInt()), "repeater"));
            } else if ((!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis") || f6rOkeW.contains(str)) {
                for (int i2 = 0; i2 < i; i2++) {
                    String str2 = (String) arrayList.get(i2);
                    str2.getClass();
                    if ((!str2.equals("camera_shake") && Timeline_an1.jFnKp(str2)) || str2.equals("stretch_axis")) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final float l844Z(float[] fArr, float[] fArr2) {
        return (float) Math.hypot(fArr2[0] - fArr[0], fArr2[1] - fArr[1]);
    }

    public static final float[] ul9uLJUM(float[] fArr, int i, int i2, float f, float f2) {
        float f3 = (fArr[16] * f2) + (fArr[13] * f) + fArr[19];
        float f4 = (fArr[17] * f2) + (fArr[14] * f) + fArr[20];
        float f5 = (fArr[18] * f2) + (fArr[15] * f) + fArr[21];
        if (f5 <= 1.0E-6f) {
            return null;
        }
        return new float[]{(f3 / f5) * i, (f4 / f5) * i2};
    }

    public static boolean whjgU(List list, int i, boolean Ads_z) {
        boolean z2;
        Xke4AdRM xke4AdRM = (Xke4AdRM) BVWVeKmIb.rhcemTaC(list, i);
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(xke4AdRM != null ? xke4AdRM.f6rOkeW : null, "motion_tile");
        List<Xke4AdRM> tDwmhV29 = BVWVeKmIb.tDwmhV29(list, i);
        if (!tDwmhV29.isEmpty()) {
            for (Xke4AdRM xke4AdRM2 : tDwmhV29) {
                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM2.f6rOkeW, "twitch")) {
                    List list2 = rU4Rk7QB.f6rOkeW;
                    if (rU4Rk7QB.f6rOkeW(xke4AdRM2.whjgU)) {
                        break;
                    }
                }
            }
        }
        Xke4AdRM xke4AdRM3 = (Xke4AdRM) BVWVeKmIb.rhcemTaC(list, i);
        if (EffectDef_kpF3wsvz.efpUr(xke4AdRM3 != null ? xke4AdRM3.f6rOkeW : null, "camera_shake") && !tDwmhV29.isEmpty()) {
            for (Xke4AdRM xke4AdRM4 : tDwmhV29) {
                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM4.f6rOkeW, "transform")) {
                    Float f = (Float) xke4AdRM4.whjgU.get("sampling");
                    if ((f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) >= 0.5f) {
                        break;
                    }
                }
            }
        }
        if (!tDwmhV29.isEmpty()) {
            for (Xke4AdRM xke4AdRM5 : tDwmhV29) {
                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM5.f6rOkeW, "twitch")) {
                    int i2 = jwkh1hh6.f6rOkeW;
                    if (jwkh1hh6.ezDzCv6(xke4AdRM5.whjgU)) {
                        z2 = true;
                        break;
                    }
                }
            }
        }
        z2 = false;
        if (efpUr || !z2) {
            if (!Ads_z) {
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Xke4AdRM) it.next()).f6rOkeW);
                }
                if (f6rOkeW(i, arrayList)) {
                }
            }
            return true;
        }
        return false;
    }
}
