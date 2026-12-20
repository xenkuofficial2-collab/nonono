package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class r8ClU2 {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("zoom_streaks");
        uPO8W upo8w = new uPO8W("threshold", "Threshold", 0.6f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w2 = new uPO8W("softness", "Softness", 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("source", "Source", wgKxCHFj.ul9uLJUM, 0, "Source", 8);
        uPO8W upo8w3 = new uPO8W("centerX", "Center X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w4 = new uPO8W("centerY", "Center Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        uPO8W rj2oTU2 = Graphics_eUIIUBuip.rj2oTU("direction", "Direction", wgKxCHFj.UgSSdblux, 0, "Streak", 8);
        uPO8W upo8w5 = new uPO8W("length", "Length", 0.4f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, upo8w2, rj2oTU, upo8w3, upo8w4, rj2oTU2, upo8w5, new uPO8W("scaleWithDistance", "Grow With Distance", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Streak", null, 0, false, null, false, null, null, 32544), new uPO8W("falloff", "Falloff", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576), new uPO8W("intensity", "Intensity", 4.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintR", "Tint R", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintG", "Tint G", 0.85f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintB", "Tint B", 0.6f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintEnabled", "Tint", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Look", null, 0, false, null, false, null, null, 32544), new uPO8W("tintAmount", "Tint Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("composite", "Composite", wgKxCHFj.l844Z, 0, "Output", 8), new uPO8W("streaksOnly", "Streaks Only", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Output", null, 0, false, null, false, null, null, 32544), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Output", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Streak Tint", "tintR", "tintG", "tintB", "tintEnabled", TimelineKeyframeEngine.ezDzCv6, null, null, null, 992));
        List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new X9vc8t("Center", "centerX", "centerY", null));
        DataModel_yluye yluyeVar = new DataModel_yluye("length", Float.valueOf(1.2f));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("falloff", Float.valueOf(0.25f));
        Float valueOf = Float.valueOf(5.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("intensity", valueOf);
        Float valueOf2 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("chromatic", valueOf2);
        Float valueOf3 = Float.valueOf(0.5f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("warp_speed", "Warp Speed", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("threshold", valueOf3)));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("length", valueOf3);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("scaleWithDistance", Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("falloff", valueOf3);
        Float valueOf4 = Float.valueOf(4.0f);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("intensity", valueOf4);
        Float valueOf5 = Float.valueOf(1.0f);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, new uhcXuDzt0("light_burst", "Light Burst", P70L5.VIhQS3(yluyeVar5, yluyeVar6, yluyeVar7, yluyeVar8, new DataModel_yluye("tintEnabled", valueOf5))), new uhcXuDzt0("implode", "Implode", P70L5.VIhQS3(new DataModel_yluye("direction", valueOf5), new DataModel_yluye("length", valueOf2), new DataModel_yluye("falloff", Float.valueOf(0.4f)), new DataModel_yluye("intensity", valueOf))), new uhcXuDzt0("radiant", "Radiant", P70L5.VIhQS3(new DataModel_yluye("direction", Float.valueOf(2.0f)), new DataModel_yluye("length", Float.valueOf(0.35f)), new DataModel_yluye("falloff", valueOf2), new DataModel_yluye("intensity", valueOf4))), new uhcXuDzt0("prism_rush", "Prism Rush", P70L5.VIhQS3(new DataModel_yluye("length", Float.valueOf(0.8f)), new DataModel_yluye("falloff", Float.valueOf(0.3f)), new DataModel_yluye("intensity", valueOf), new DataModel_yluye("chromatic", valueOf5))));
        f6rOkeW = new ObpsH("zoom_streaks", "Zoom Streaks", "Stilisasi", w1oFEcp8, wgKxCHFj.f6rOkeW(), null, P70L5.VIhQS3(new DataModel_yluye("threshold", valueOf3), new DataModel_yluye("length", Float.valueOf(0.7f)), new DataModel_yluye("intensity", Float.valueOf(6.0f))), null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, LjzdkTaiR2, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125556640);
    }
}
