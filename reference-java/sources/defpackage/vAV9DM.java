package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class vAV9DM {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("spin_streaks");
        uPO8W upo8w = new uPO8W("threshold", "Threshold", 0.82f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w2 = new uPO8W("softness", "Softness", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Source", null, 0, false, null, false, null, null, 32576);
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("source", "Source", wgKxCHFj.ul9uLJUM, 0, "Source", 8);
        uPO8W upo8w3 = new uPO8W("centerX", "Center X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w4 = new uPO8W("centerY", "Center Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        uPO8W qLct9R1Ik = Graphics_eUIIUBuip.qLct9R1Ik(2, "direction", "Direction", "Streak", wgKxCHFj.HFMOOd6dn);
        uPO8W upo8w5 = new uPO8W("angle", "Angle", 30.0f, TimelineKeyframeEngine.ezDzCv6, 180.0f, 10.0f, null, "Streak", null, 1, false, null, false, null, null, 32064);
        uPO8W upo8w6 = new uPO8W("falloff", "Falloff", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Streak", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w7 = new uPO8W("intensity", "Intensity", 1.6f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w8 = new uPO8W("tintR", "Tint R", 0.75f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w9 = new uPO8W("tintG", "Tint G", 0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w10 = new uPO8W("tintB", "Tint B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, upo8w2, rj2oTU, upo8w3, upo8w4, qLct9R1Ik, upo8w5, upo8w6, upo8w7, upo8w8, upo8w9, upo8w10, new uPO8W("tintEnabled", "Tint", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Look", null, 0, false, null, false, null, null, 32544), new uPO8W("tintAmount", "Tint Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("composite", "Composite", wgKxCHFj.l844Z, 0, "Output", 8), new uPO8W("streaksOnly", "Streaks Only", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Output", null, 0, false, null, false, null, null, 32544), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Output", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Streak Tint", "tintR", "tintG", "tintB", "tintEnabled", TimelineKeyframeEngine.ezDzCv6, null, null, null, 992));
        List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new X9vc8t("Center", "centerX", "centerY", null));
        DataModel_yluye yluyeVar = new DataModel_yluye("direction", Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("angle", Float.valueOf(70.0f));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("falloff", Float.valueOf(0.3f));
        Float valueOf = Float.valueOf(3.5f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("intensity", valueOf);
        Float valueOf2 = Float.valueOf(0.5f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("vortex", "Vortex", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("threshold", valueOf2)));
        Float valueOf3 = Float.valueOf(45.0f);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("angle", valueOf3);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("falloff", valueOf2);
        Float valueOf4 = Float.valueOf(3.0f);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("intensity", valueOf4);
        Float valueOf5 = Float.valueOf(1.0f);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, new uhcXuDzt0("swirl", "Swirl", P70L5.VIhQS3(yluyeVar5, yluyeVar6, yluyeVar7, new DataModel_yluye("tintEnabled", valueOf5))), new uhcXuDzt0("halo_ring", "Halo Ring", P70L5.VIhQS3(new DataModel_yluye("angle", Float.valueOf(160.0f)), new DataModel_yluye("falloff", Float.valueOf(0.15f)), new DataModel_yluye("intensity", valueOf4), new DataModel_yluye("threshold", Float.valueOf(0.62f)))), new uhcXuDzt0("time_warp", "Time Warp", P70L5.VIhQS3(new DataModel_yluye("direction", valueOf5), new DataModel_yluye("angle", Float.valueOf(90.0f)), new DataModel_yluye("falloff", Float.valueOf(0.35f)), new DataModel_yluye("intensity", valueOf4), new DataModel_yluye("chromatic", Float.valueOf(0.7f)))));
        f6rOkeW = new ObpsH("spin_streaks", "Spin Streaks", "Stilisasi", w1oFEcp8, wgKxCHFj.f6rOkeW(), null, P70L5.VIhQS3(new DataModel_yluye("threshold", valueOf2), new DataModel_yluye("angle", valueOf3), new DataModel_yluye("intensity", valueOf)), null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, LjzdkTaiR2, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125556640);
    }
}
