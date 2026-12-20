package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class cC5lh {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Round", "Square", "Hexagon", "Triangle");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Black", "Transparent", "Far Light");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("tunnel");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new uPO8W("centerX", "Center X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Tunnel", null, 0, false, null, false, null, null, 32576), new uPO8W("centerY", "Center Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Tunnel", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(0, "shape", "Shape", "Tunnel", w1oFEcp8), new uPO8W("radius", "Mouth Size", 0.3f, 0.02f, 2.0f, 100.0f, null, "Tunnel", null, 0, false, null, false, null, null, 32576), new uPO8W("depthScale", "Depth Scale", 1.0f, 0.1f, 10.0f, 100.0f, null, "Tunnel", null, 0, false, null, false, null, null, 32576), new uPO8W("segments", "Segments", 6.0f, 1.0f, 24.0f, TimelineKeyframeEngine.ezDzCv6, null, "Tunnel", null, 0, true, null, false, null, null, 31584), new uPO8W("twist", "Twist", TimelineKeyframeEngine.ezDzCv6, -4.0f, 4.0f, 100.0f, null, "Tunnel", null, 0, false, null, false, null, null, 32576), new uPO8W("travel", "Travel", TimelineKeyframeEngine.ezDzCv6, -1000.0f, 1000.0f, 100.0f, null, "Motion", null, 2, false, null, false, null, null, 32064), new uPO8W("autoSpeed", "Auto Speed", 0.5f, -20.0f, 20.0f, 100.0f, null, "Motion", null, 2, false, null, false, null, null, 32064), new uPO8W("rotation", "Rotation", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Motion", null, 0, false, null, true, null, null, 28512), new uPO8W("fog", "Fog", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("fogR", "Fog R", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("fogG", "Fog G", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("fogB", "Fog B", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(0, "centerHole", "Center Hole", "Look", w1oFEcp82), new uPO8W("holeSize", "Hole Size", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("mirrorTiles", "Mirror Tiles", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Look", null, 0, false, null, false, null, null, 32544), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Fog Color", "fogR", "fogG", "fogB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new X9vc8t("Center", "centerX", "centerY", null));
        DataModel_yluye yluyeVar = new DataModel_yluye("segments", Float.valueOf(8.0f));
        Float valueOf = Float.valueOf(1.5f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("depthScale", valueOf);
        Float valueOf2 = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("autoSpeed", valueOf2);
        Float valueOf3 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("fog", valueOf3);
        Float valueOf4 = Float.valueOf(0.1f);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("fogR", valueOf4);
        Float valueOf5 = Float.valueOf(0.3f);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("fogG", valueOf5);
        Float valueOf6 = Float.valueOf(1.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("warp_tunnel", "Warp Tunnel", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, new DataModel_yluye("fogB", valueOf6), new DataModel_yluye("centerHole", valueOf2), new DataModel_yluye("holeSize", Float.valueOf(0.12f))));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("shape", valueOf6);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("segments", Float.valueOf(4.0f));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("autoSpeed", Float.valueOf(0.8f));
        Float valueOf7 = Float.valueOf(0.5f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("square_corridor", "Square Corridor", P70L5.VIhQS3(yluyeVar7, yluyeVar8, yluyeVar9, new DataModel_yluye("fog", valueOf7), new DataModel_yluye("holeSize", Float.valueOf(0.08f))));
        Float valueOf8 = Float.valueOf(6.0f);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("spiral_vortex", "Spiral Vortex", P70L5.VIhQS3(new DataModel_yluye("segments", valueOf8), new DataModel_yluye("twist", valueOf7), new DataModel_yluye("autoSpeed", valueOf), new DataModel_yluye("mirrorTiles", valueOf6), new DataModel_yluye("fog", valueOf5), new DataModel_yluye("fogR", Float.valueOf(0.35f)), new DataModel_yluye("fogG", Float.valueOf(0.05f)), new DataModel_yluye("fogB", valueOf7), new DataModel_yluye("centerHole", valueOf2))), new uhcXuDzt0("hex_hive", "Hex Hive", P70L5.VIhQS3(new DataModel_yluye("shape", valueOf2), new DataModel_yluye("segments", valueOf8), new DataModel_yluye("depthScale", Float.valueOf(1.2f)), new DataModel_yluye("autoSpeed", valueOf6), new DataModel_yluye("fog", valueOf7), new DataModel_yluye("fogR", valueOf6), new DataModel_yluye("fogG", valueOf3), new DataModel_yluye("fogB", valueOf4), new DataModel_yluye("mirrorTiles", valueOf6))));
        f6rOkeW = new ObpsH("tunnel", "Tunnel", "Distorsi", w1oFEcp83, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.0625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), null, P70L5.VIhQS3(new DataModel_yluye("autoSpeed", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("segments", valueOf8), new DataModel_yluye("mirrorTiles", valueOf6), new DataModel_yluye("radius", Float.valueOf(0.4f))), null, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new jIrlR(19), 8), LjzdkTaiR, null, LjzdkTaiR2, null, null, null, null, w1oFEcp84, null, null, 0, f6rOkeW2, null, null, 125555616);
    }
}
