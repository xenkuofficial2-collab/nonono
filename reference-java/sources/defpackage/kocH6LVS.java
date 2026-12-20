package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class kocH6LVS {
    public static final ObpsH f6rOkeW;

    /* JADX WARN: Removed duplicated region for block: B:13:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0532  */
    static {
        Integer num;
        int valueOf;
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("linear_streaks");
        uPO8W upo8w = new uPO8W("threshold", "Threshold", 0.82f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w2 = new uPO8W("softness", "Softness", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("source", "Source", wgKxCHFj.ul9uLJUM, 0, "Source", 8);
        uPO8W upo8w3 = new uPO8W("angle", "Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Streak", null, 0, false, null, true, null, null, 28512);
        uPO8W upo8w4 = new uPO8W("length", "Length", 0.45f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, upo8w2, rj2oTU, upo8w3, upo8w4, new uPO8W("twoSided", "Two-Sided", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Streak", null, 0, false, null, false, null, null, 32544), new uPO8W("falloff", "Falloff", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("count", "Count", wgKxCHFj.f6rOkeW, 0, "Streak", 8), new uPO8W("intensity", "Intensity", 1.5f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintR", "Tint R", 0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintG", "Tint G", 0.75f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintB", "Tint B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintEnabled", "Tint", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Look", null, 0, false, null, false, null, null, 32544), new uPO8W("tintAmount", "Tint Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("composite", "Composite", wgKxCHFj.l844Z, 0, "Output", 8), new uPO8W("streaksOnly", "Streaks Only", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Output", null, 0, false, null, false, null, null, 32544), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Output", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Streak Tint", "tintR", "tintG", "tintB", "tintEnabled", TimelineKeyframeEngine.ezDzCv6, null, null, null, 992));
        Float valueOf2 = Float.valueOf(0.75f);
        DataModel_yluye yluyeVar = new DataModel_yluye("length", valueOf2);
        Float valueOf3 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("falloff", valueOf3);
        Float valueOf4 = Float.valueOf(3.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("intensity", valueOf4);
        Float valueOf5 = Float.valueOf(1.0f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("tintEnabled", valueOf5);
        Float valueOf6 = Float.valueOf(0.35f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("anamorphic_blue", "Anamorphic Blue", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("tintR", valueOf6), new DataModel_yluye("tintG", valueOf3), new DataModel_yluye("tintB", valueOf5), new DataModel_yluye("chromatic", Float.valueOf(0.2f))));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("length", valueOf3);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("falloff", Float.valueOf(0.55f));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("intensity", valueOf4);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("tintEnabled", valueOf5);
        DataModel_yluye yluyeVar9 = new DataModel_yluye("tintR", valueOf5);
        DataModel_yluye yluyeVar10 = new DataModel_yluye("tintG", Float.valueOf(0.72f));
        Float valueOf7 = Float.valueOf(0.3f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("anamorphic_gold", "Anamorphic Gold", P70L5.VIhQS3(yluyeVar5, yluyeVar6, yluyeVar7, yluyeVar8, yluyeVar9, yluyeVar10, new DataModel_yluye("tintB", valueOf7)));
        DataModel_yluye yluyeVar11 = new DataModel_yluye("count", valueOf5);
        DataModel_yluye yluyeVar12 = new DataModel_yluye("angle", Float.valueOf(45.0f));
        DataModel_yluye yluyeVar13 = new DataModel_yluye("length", valueOf7);
        Float valueOf8 = Float.valueOf(0.7f);
        DataModel_yluye yluyeVar14 = new DataModel_yluye("falloff", valueOf8);
        DataModel_yluye yluyeVar15 = new DataModel_yluye("intensity", Float.valueOf(5.0f));
        Float valueOf9 = Float.valueOf(0.8f);
        DataModel_yluye yluyeVar16 = new DataModel_yluye("threshold", valueOf9);
        Float valueOf10 = Float.valueOf(0.15f);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("cross_star", "Cross Star", P70L5.VIhQS3(yluyeVar11, yluyeVar12, yluyeVar13, yluyeVar14, yluyeVar15, yluyeVar16, new DataModel_yluye("softness", valueOf10))), new uhcXuDzt0("star_6", "6-Point Star", P70L5.VIhQS3(new DataModel_yluye("count", Float.valueOf(2.0f)), new DataModel_yluye("angle", Float.valueOf(90.0f)), new DataModel_yluye("length", Float.valueOf(0.28f)), new DataModel_yluye("falloff", valueOf8), new DataModel_yluye("intensity", Float.valueOf(6.0f)), new DataModel_yluye("threshold", valueOf9), new DataModel_yluye("softness", valueOf10))), new uhcXuDzt0("star_8", "8-Point Star", P70L5.VIhQS3(new DataModel_yluye("count", valueOf4), new DataModel_yluye("length", valueOf7), new DataModel_yluye("falloff", valueOf2), new DataModel_yluye("intensity", Float.valueOf(7.0f)), new DataModel_yluye("chromatic", valueOf7), new DataModel_yluye("threshold", Float.valueOf(0.82f)), new DataModel_yluye("softness", valueOf10))), new uhcXuDzt0("sparkle", "Sparkle", P70L5.VIhQS3(new DataModel_yluye("count", Float.valueOf(4.0f)), new DataModel_yluye("angle", Float.valueOf(15.0f)), new DataModel_yluye("length", Float.valueOf(0.12f)), new DataModel_yluye("falloff", valueOf9), new DataModel_yluye("intensity", Float.valueOf(9.0f)), new DataModel_yluye("threshold", Float.valueOf(0.85f)), new DataModel_yluye("softness", Float.valueOf(0.1f)))), new uhcXuDzt0("comet", "Comet Trail", P70L5.VIhQS3(new DataModel_yluye("twoSided", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("angle", Float.valueOf(200.0f)), new DataModel_yluye("length", valueOf3), new DataModel_yluye("falloff", valueOf6), new DataModel_yluye("intensity", valueOf4))));
        Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye("threshold", valueOf8), new DataModel_yluye("length", valueOf3), new DataModel_yluye("intensity", Float.valueOf(3.5f)));
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508));
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                f6rOkeW = new ObpsH("linear_streaks", "Linear Streaks", "Stilisasi", w1oFEcp8, BVWVeKmIb.Iae6nVod2(BVWVeKmIb.UwABhz(arrayList, w1oFEcp83), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, VIhQS3, null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, null, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125564832);
                return;
            }
            int nextInt = vga4y9fVar.nextInt();
            yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, 4);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
            Iterator it2 = rinpGNjq62.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                if (vga4y9fVar2.QVd7WzeM) {
                    int nextInt2 = vga4y9fVar2.nextInt();
                    if (nextInt > 0 && nextInt2 == 0) {
                        valueOf = 1;
                    } else if (nextInt <= 0 || nextInt2 != 3) {
                        num = null;
                        arrayList2.add(new Rq51cP("", 0.25f, num, nextInt <= 0 ? "count" : null, ((Number) wgKxCHFj.ezDzCv6.get(nextInt)).floatValue(), false, null, false, 480));
                    } else {
                        valueOf = Integer.valueOf(((nextInt - 1) * 4) + 5);
                    }
                    num = valueOf;
                    arrayList2.add(new Rq51cP("", 0.25f, num, nextInt <= 0 ? "count" : null, ((Number) wgKxCHFj.ezDzCv6.get(nextInt)).floatValue(), false, null, false, 480));
                }
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
        }
    }
}
