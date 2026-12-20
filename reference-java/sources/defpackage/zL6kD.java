package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zL6kD {
    public static final Set ezDzCv6;
    public static final zL6kD f6rOkeW = new zL6kD();
    public static final float[] l844Z;
    public static final List ul9uLJUM;
    public static final List whjgU;

    static {
        List<String> w1oFEcp8 = oq9Xze3p.w1oFEcp8("master", "red", "green", "blue");
        whjgU = w1oFEcp8;
        ArrayList arrayList = new ArrayList();
        for (String str : w1oFEcp8) {
            kD6XDyk.rinpGNjq6(whjgU(str, str).f6rOkeW(), arrayList);
        }
        ezDzCv6 = BVWVeKmIb.veVFw0SX(arrayList);
        ul9uLJUM = oq9Xze3p.w1oFEcp8("Low", "Mid", "High");
        l844Z = new float[]{0.25f, 0.5f, 0.75f};
    }

    public static String HFMOOd6dn(int i, String str) {
        str.getClass();
        return str + "P" + i + "Y";
    }

    public static String UgSSdblux(int i, String str) {
        str.getClass();
        return str + "P" + i + "X";
    }

    public static String ezDzCv6(int i, String str) {
        str.getClass();
        if (i == 0 || i == 1) {
            return null;
        }
        return x81uH1X.QVd7WzeM(str, "P", i, "On");
    }

    public static YQP01l5q f6rOkeW(int i) {
        return i != 0 ? i != 1 ? new YQP01l5q(0.5f, 0.5f) : new YQP01l5q(1.0f, 1.0f) : new YQP01l5q(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    }

    public static TOx3m l844Z(String str, Map map) {
        map.getClass();
        int i = 0;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 10);
        ArrayList arrayList = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            boolean Ads_z = vga4y9fVar.QVd7WzeM;
            float f = TimelineKeyframeEngine.ezDzCv6;
            if (!Ads_z) {
                break;
            }
            Object next = vga4y9fVar.next();
            String ezDzCv62 = ezDzCv6(((Number) next).intValue(), str);
            if (ezDzCv62 != null) {
                Float f2 = (Float) map.get(ezDzCv62);
                if (f2 != null) {
                    f = f2.floatValue();
                }
                if (f >= 0.5f) {
                }
            }
            arrayList.add(next);
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int intValue = ((Number) obj).intValue();
            YQP01l5q f6rOkeW2 = f6rOkeW(intValue);
            Float f3 = (Float) map.get(UgSSdblux(intValue, str));
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f3 != null ? f3.floatValue() : f6rOkeW2.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            Float f4 = (Float) map.get(HFMOOd6dn(intValue, str));
            arrayList2.add(new YQP01l5q(j8bBm6Bc, EffectDef_p54LN8d.j8bBm6Bc(f4 != null ? f4.floatValue() : f6rOkeW2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f)));
        }
        return new TOx3m(BVWVeKmIb.pKfbhz1(arrayList2, new Z7Ehm3(17)));
    }

    public static ArrayList ul9uLJUM(String str, String str2) {
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 10);
        ArrayList arrayList = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            int nextInt = vga4y9fVar.nextInt();
            String pCMOplmOO = nextInt != 0 ? nextInt != 1 ? lwH0w.pCMOplmOO(nextInt - 1, "Point ") : "White" : "Black";
            YQP01l5q f6rOkeW2 = f6rOkeW(nextInt);
            uPO8W upo8w = new uPO8W(UgSSdblux(nextInt, str), pCMOplmOO.concat(" In"), f6rOkeW2.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, str2, null, 0, false, null, false, null, null, 32576);
            uPO8W upo8w2 = new uPO8W(HFMOOd6dn(nextInt, str), pCMOplmOO.concat(" Out"), f6rOkeW2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, str2, null, 0, false, null, false, null, null, 32576);
            String ezDzCv62 = ezDzCv6(nextInt, str);
            kD6XDyk.rinpGNjq6(vgE25n5N.krCyMP(new uPO8W[]{upo8w, upo8w2, ezDzCv62 != null ? new uPO8W(ezDzCv62, pCMOplmOO.concat(" On"), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, str2, null, 0, false, null, false, null, null, 32544) : null}), arrayList);
        }
    }

    public static sXAlE8 whjgU(String str, String str2) {
        str.getClass();
        str2.getClass();
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 10);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return new sXAlE8(str2, arrayList);
            }
            int nextInt = vga4y9fVar.nextInt();
            arrayList.add(new QcOOs86gz(UgSSdblux(nextInt, str), HFMOOd6dn(nextInt, str), ezDzCv6(nextInt, str)));
        }
    }
}
