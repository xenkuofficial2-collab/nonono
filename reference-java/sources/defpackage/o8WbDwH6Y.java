package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class o8WbDwH6Y {
    public static final List ezDzCv6;
    public static final List f6rOkeW;
    public static final ObpsH ul9uLJUM;
    public static final float[] whjgU;

    static {
        Set set;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Luminance", "Red", "Green", "Blue", "Alpha", "Hue", "Saturation", "Lightness");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("2", "3", "4", "5");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(0, 9176325, 15882496, 16767258, 16777215);
        f6rOkeW = w1oFEcp83;
        Float valueOf = Float.valueOf(1.0f);
        whjgU = new float[]{TimelineKeyframeEngine.ezDzCv6, 0.25f, 0.5f, 0.75f, 1.0f};
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        uhcXuDzt0 f6rOkeW2 = f6rOkeW("heat", "Heat", w1oFEcp83, lQieKsISC);
        uhcXuDzt0 f6rOkeW3 = f6rOkeW("thermal", "Thermal", oq9Xze3p.w1oFEcp8(852057, 36095, 1762867, 16767232, 16718336), lQieKsISC);
        uhcXuDzt0 f6rOkeW4 = f6rOkeW("ice", "Ice", oq9Xze3p.w1oFEcp8(1306, 868505, 7589106, 15925247), lQieKsISC);
        uhcXuDzt0 f6rOkeW5 = f6rOkeW("sunset", "Sunset", oq9Xze3p.w1oFEcp8(2491725, 12524147, 16744486, 16770713), lQieKsISC);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(1704000, 16718489, 1766143);
        Map singletonMap = Collections.singletonMap("interpolation", valueOf);
        singletonMap.getClass();
        uhcXuDzt0 f6rOkeW6 = f6rOkeW("neon", "Neon", w1oFEcp84, singletonMap);
        uhcXuDzt0 f6rOkeW7 = f6rOkeW("ocean", "Ocean", oq9Xze3p.w1oFEcp8(3354, 19827, 1746611, 14284774), lQieKsISC);
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(0, 16777215);
        Map singletonMap2 = Collections.singletonMap("interpolation", valueOf);
        singletonMap2.getClass();
        ezDzCv6 = oq9Xze3p.w1oFEcp8(f6rOkeW2, f6rOkeW3, f6rOkeW4, f6rOkeW5, f6rOkeW6, f6rOkeW7, f6rOkeW("grayscale", "Grayscale", w1oFEcp85, singletonMap2));
        List w1oFEcp86 = oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("source", "Source", w1oFEcp8, 0, null, 16), Graphics_eUIIUBuip.rj2oTU("stops", "Stops", w1oFEcp82, 3, null, 16));
        yLL1s yll1s = new yLL1s(1, 5, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            boolean Ads_z = vga4y9fVar.QVd7WzeM;
            set = u3kuG.ADIKda;
            if (!Ads_z) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            String str = nextInt <= 2 ? null : "stops";
            if (nextInt > 2) {
                set = whjgU(nextInt);
            }
            Set set2 = set;
            List<DataModel_yluye> w1oFEcp87 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("R", 16), new DataModel_yluye("G", 8), new DataModel_yluye("B", 0));
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp87, 10));
            for (DataModel_yluye yluyeVar : w1oFEcp87) {
                String str2 = (String) yluyeVar.ADIKda;
                int intValue = ((Number) yluyeVar.AAWjF6fH).intValue();
                arrayList2.add(new uPO8W(lwH0w.ADIKda(nextInt, "color", str2), "Color " + nextInt + " " + str2, ((((Number) f6rOkeW.get(nextInt - 1)).intValue() >> intValue) & 255) / 255.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, null, null, 0, false, null, false, str, set2, 8128));
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(Timeline_xc1.LjzdkTaiR(new uPO8W("autoSpacing", "Auto Spacing", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, null, null, 0, false, null, false, null, null, 32672)), BVWVeKmIb.UwABhz(arrayList, w1oFEcp86));
        yLL1s yll1s2 = new yLL1s(1, 5, 1);
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
        Iterator it2 = yll1s2.iterator();
        while (true) {
            vga4y9f vga4y9fVar2 = (vga4y9f) it2;
            if (!vga4y9fVar2.QVd7WzeM) {
                break;
            }
            int nextInt2 = vga4y9fVar2.nextInt();
            arrayList3.add(new uPO8W(lwH0w.pCMOplmOO(nextInt2, "position"), lwH0w.pCMOplmOO(nextInt2, "Position "), whjgU[nextInt2 - 1], TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, "autoSpacing", false, nextInt2 <= 2 ? null : "stops", nextInt2 <= 2 ? set : whjgU(nextInt2), 6080));
        }
        ArrayList UwABhz2 = BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("interpolation", "Interpolation", oq9Xze3p.w1oFEcp8("Smooth", "Linear", "Constant"), 0, null, 16), new uPO8W("posterize", "Posterize", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 32.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, true, null, false, null, null, 31712), new uPO8W("cycle", "Cycle", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704), new uPO8W("repeat", "Repeat", 1.0f, 1.0f, 10.0f, 10.0f, null, null, null, 1, false, null, false, null, null, 32192), Graphics_eUIIUBuip.rj2oTU("wrap", "Wrap", oq9Xze3p.w1oFEcp8("Mirror", "Repeat", "Clamp"), 0, null, 16), new uPO8W("reverse", "Reverse", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, null, null, 0, false, null, false, null, null, 32672), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192)), BVWVeKmIb.UwABhz(arrayList3, UwABhz));
        yLL1s yll1s3 = new yLL1s(1, 5, 1);
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(yll1s3, 10));
        Iterator it3 = yll1s3.iterator();
        while (true) {
            vga4y9f vga4y9fVar3 = (vga4y9f) it3;
            if (!vga4y9fVar3.QVd7WzeM) {
                break;
            }
            int nextInt3 = vga4y9fVar3.nextInt();
            arrayList4.add(new ka4UsLT1M(lwH0w.pCMOplmOO(nextInt3, "Color "), lwH0w.ADIKda(nextInt3, "color", "R"), lwH0w.ADIKda(nextInt3, "color", "G"), lwH0w.ADIKda(nextInt3, "color", "B"), null, TimelineKeyframeEngine.ezDzCv6, null, nextInt3 <= 2 ? null : "stops", nextInt3 <= 2 ? set : whjgU(nextInt3), 240));
        }
        List<uhcXuDzt0> list = ezDzCv6;
        for (uhcXuDzt0 uhcxudzt0 : list) {
            if (uhcxudzt0.f6rOkeW.equals("thermal")) {
                ul9uLJUM = new ObpsH("palette_map", "Palette Map", "Warna", UwABhz2, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, uhcxudzt0.ezDzCv6, bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, arrayList4, null, null, null, null, null, null, list, null, null, 0, yEC81i.f6rOkeW("palette_map"), null, null, 125564704);
                return;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
    }

    public static uhcXuDzt0 f6rOkeW(String str, String str2, List list, Map map) {
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        int i = 0;
        cg2ol92z7.put("stops", Float.valueOf(EffectDef_p54LN8d.Nz1TwXGk(list.size() - 2, 0, 3)));
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            int intValue = ((Number) obj).intValue();
            cg2ol92z7.put(lwH0w.ADIKda(i2, "color", "R"), Float.valueOf(((intValue >> 16) & 255) / 255.0f));
            cg2ol92z7.put(lwH0w.QVd7WzeM("G", i2, new StringBuilder("color")), Float.valueOf(((intValue >> 8) & 255) / 255.0f));
            cg2ol92z7.put(lwH0w.QVd7WzeM("B", i2, new StringBuilder("color")), Float.valueOf((intValue & 255) / 255.0f));
            i = i2;
        }
        cg2ol92z7.putAll(map);
        return new uhcXuDzt0(str, str2, cg2ol92z7.whjgU());
    }

    public static Set whjgU(int i) {
        int i2 = i - 2;
        if (i2 < 0) {
            i2 = 0;
        }
        return BVWVeKmIb.veVFw0SX(new yLL1s(i2, 3, 1));
    }
}
