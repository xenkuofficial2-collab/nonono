package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class l2o9aG {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("radius", "softness", "distance", "blur", "spread", "feather", "length", "size");

    public static awtYwvbE AAWjF6fH(float[] fArr, float f, float f2, NAQmzX nAQmzX, float f3, float f4) {
        fArr.getClass();
        nAQmzX.getClass();
        if (fArr.length < 22) {
            return null;
        }
        float l844Z = nAQmzX.l844Z(f3);
        float UgSSdblux = nAQmzX.UgSSdblux(f4);
        float f5 = (fArr[9] * UgSSdblux) + (fArr[6] * l844Z) + fArr[12];
        if (f5 <= 1.0E-6f) {
            return null;
        }
        float f6 = ((((fArr[7] * UgSSdblux) + (fArr[4] * l844Z)) + fArr[10]) / f5) * f;
        float UI_f7 = ((((fArr[8] * UgSSdblux) + (fArr[5] * l844Z)) + fArr[11]) / f5) * f2;
        if (Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
            return null;
        }
        return new awtYwvbE(f6, UI_f7);
    }

    public static awtYwvbE ADIKda(float[] fArr, float f, float f2, NAQmzX nAQmzX, float f3, float f4) {
        fArr.getClass();
        nAQmzX.getClass();
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6 || fArr.length < 22) {
            return null;
        }
        float f5 = f3 / f;
        float f6 = f4 / f2;
        float UI_f7 = (fArr[18] * f6) + (fArr[15] * f5) + fArr[21];
        if (UI_f7 <= 1.0E-6f) {
            return null;
        }
        float f6rOkeW2 = nAQmzX.f6rOkeW((((fArr[16] * f6) + (fArr[13] * f5)) + fArr[19]) / UI_f7);
        float whjgU = nAQmzX.whjgU((((fArr[17] * f6) + (fArr[14] * f5)) + fArr[20]) / UI_f7);
        if (Math.abs(f6rOkeW2) > Float.MAX_VALUE || Math.abs(whjgU) > Float.MAX_VALUE) {
            return null;
        }
        return new awtYwvbE(f6rOkeW2, whjgU);
    }

    public static l9Yak HFMOOd6dn(List list, int i) {
        Object obj;
        ArrayList LyrUgTu = EffectShapeDefinitions.LyrUgTu(list);
        int size = LyrUgTu.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = LyrUgTu.get(i2);
            i2++;
            if (((l9Yak) obj).f6rOkeW == i) {
                break;
            }
        }
        return (l9Yak) obj;
    }

    public static long UgSSdblux(int i, long j) {
        double d = j * 1000.0d;
        if (i < 1) {
            i = 1;
        }
        return ModelVideoImportPipeline.RJNeFuOXC(d / i);
    }

    public static boolean ezDzCv6(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.HFMOOd6dn(xke4AdRM.f6rOkeW)) {
                return true;
            }
        }
        return false;
    }

    public static List f6rOkeW(List list) {
        int i;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                i = -1;
                break;
            }
            Xke4AdRM xke4AdRM = (Xke4AdRM) listIterator.previous();
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.HFMOOd6dn(xke4AdRM.f6rOkeW)) {
                i = listIterator.nextIndex();
                break;
            }
        }
        return i < 0 ? list : list.subList(i + 1, list.size());
    }

    public static float l844Z(float f, int i, int i2, float f2, float f3, float f4, float f5) {
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float max = f * Math.max(i, i2);
        float min = Math.min((Math.abs(f4) > Float.MAX_VALUE || f2 <= TimelineKeyframeEngine.ezDzCv6) ? 1.0f : f4 / f2, (Math.abs(f5) > Float.MAX_VALUE || f3 <= TimelineKeyframeEngine.ezDzCv6) ? 1.0f : f5 / f3);
        Float valueOf = Float.valueOf(min);
        if (Math.abs(min) > Float.MAX_VALUE || min <= 1.0E-4f) {
            valueOf = null;
        }
        return max / (valueOf != null ? valueOf.floatValue() : 1.0f);
    }

    public static float pCMOplmOO(List list) {
        list.getClass();
        Iterator it = list.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            String str = xke4AdRM.f6rOkeW;
            Map map = xke4AdRM.whjgU;
            if (!JmgJQgjg.HFMOOd6dn(str)) {
                str.getClass();
                if ((!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis")) {
                    if (str.equals("twitch")) {
                        List list2 = rU4Rk7QB.f6rOkeW;
                        if (!rU4Rk7QB.f6rOkeW(map)) {
                        }
                    }
                }
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str);
                if (whjgU == null) {
                    f += 0.02f;
                } else if (!whjgU.whjgU()) {
                    float f2 = 0.0f;
                    for (uPO8W upo8w : whjgU.ul9uLJUM) {
                        wecL2D87 wecl2d87 = upo8w.HFMOOd6dn;
                        String str2 = upo8w.f6rOkeW;
                        if (wecl2d87 == wecL2D87.SCALAR && upo8w.l844Z <= 1.0f && upo8w.ul9uLJUM >= TimelineKeyframeEngine.ezDzCv6) {
                            String lowerCase = str2.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            List list3 = f6rOkeW;
                            if (list3 == null || !list3.isEmpty()) {
                                Iterator it2 = list3.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    if (FrFCZD.UhKhm3qDn(lowerCase, (String) it2.next(), false)) {
                                        Float f3 = (Float) map.get(str2);
                                        f2 += Math.abs(f3 != null ? f3.floatValue() : upo8w.ezDzCv6);
                                    }
                                }
                            }
                        }
                    }
                    f += Math.max(f2, 0.02f);
                }
            }
        }
        return EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 0.5f);
    }

    public static boolean ul9uLJUM(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.pCMOplmOO(xke4AdRM.f6rOkeW)) {
                return true;
            }
        }
        return false;
    }

    public static float[] whjgU(awtYwvbE awtywvbe, awtYwvbE awtywvbe2, awtYwvbE awtywvbe3, float f, float f2) {
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        float f3 = awtywvbe2.f6rOkeW;
        float f4 = awtywvbe.f6rOkeW;
        float f5 = awtywvbe2.whjgU;
        float f6 = awtywvbe.whjgU;
        float[] fArr = {(f3 - f4) / f, (f5 - f6) / f, (awtywvbe3.f6rOkeW - f4) / f2, (awtywvbe3.whjgU - f6) / f2, f4, f6};
        for (int i = 0; i < 6; i++) {
            if (Math.abs(fArr[i]) > Float.MAX_VALUE) {
                return null;
            }
        }
        return fArr;
    }
}
