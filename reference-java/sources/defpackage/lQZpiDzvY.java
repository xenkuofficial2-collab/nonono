package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class lQZpiDzvY {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Add", "Screen", "Normal (over)", "Bolt Only");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Layer Box", "Layer Alpha", "Whole Frame");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8("Boil", "Re-strike");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("lightning");
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(new uPO8W("startX", "Start X", 0.4f, -1.0f, 2.0f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("startY", "Start Y", 0.02f, -1.0f, 2.0f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("endX", "End X", 0.6f, -1.0f, 2.0f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("endY", "End Y", 0.98f, -1.0f, 2.0f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("segments", "Segments", 6.0f, 1.0f, 24.0f, TimelineKeyframeEngine.ezDzCv6, null, "Bolt", null, 0, true, null, false, null, null, 31584), new uPO8W("detail", "Detail", 5.0f, 1.0f, 7.0f, 10.0f, null, "Bolt", null, 1, false, null, false, null, null, 32064), new uPO8W("jaggedness", "Jaggedness", 0.14f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("roughness", "Roughness", 0.55f, 0.2f, 0.9f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("pinch", "End Pinch", 0.12f, 0.02f, 0.5f, 100.0f, null, "Bolt", null, 0, false, null, false, null, null, 32576), new uPO8W("seed", "Random Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, null, "Animation", null, 0, false, null, false, null, null, 32608), new uPO8W("evolution", "Evolution", TimelineKeyframeEngine.ezDzCv6, -1000.0f, 1000.0f, 100.0f, null, "Animation", null, 2, false, null, false, null, null, 32064), new uPO8W("autoSpeed", "Auto Speed", 2.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, 100.0f, null, "Animation", null, 2, false, null, false, null, null, 32064), Graphics_eUIIUBuip.qLct9R1Ik(0, "motion", "Motion", "Animation", w1oFEcp83), new uPO8W("strikeFade", "Strike Fade", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Animation", null, 0, false, null, false, "motion", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("flicker", "Flicker", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Animation", null, 0, false, null, false, null, null, 32576), new uPO8W("branches", "Branches", 3.0f, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, null, "Branches", null, 0, false, null, false, null, null, 32608), new uPO8W("branchLength", "Branch Length", 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Branches", null, 0, false, null, false, null, null, 32576), new uPO8W("branchAngle", "Branch Angle", 35.0f, TimelineKeyframeEngine.ezDzCv6, 90.0f, TimelineKeyframeEngine.ezDzCv6, null, "Branches", null, 0, false, null, false, null, null, 32608), new uPO8W("branchDecay", "Branch Decay", 0.7f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Branches", null, 0, false, null, false, null, null, 32576), new uPO8W("branchThickness", "Branch Thickness", 0.6f, 0.05f, 1.0f, 100.0f, null, "Branches", null, 0, false, null, false, null, null, 32576), new uPO8W("branchIntensity", "Branch Brightness", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Branches", null, 0, false, null, false, null, null, 32576), new uPO8W("coreWidth", "Core Width", 0.004f, 5.0E-4f, 0.05f, 10000.0f, null, "Look", null, 1, false, null, false, null, null, 32064), new uPO8W("taper", "Taper", 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("coreR", "Core R", 0.95f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("coreG", "Core G", 0.97f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("coreB", "Core B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("glowR", "Glow R", 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("glowG", "Glow G", 0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("glowB", "Glow B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("haloRadius", "Halo Radius", 0.006f, 0.001f, 0.05f, 10000.0f, null, "Look", null, 1, false, null, false, null, null, 32064), new uPO8W("haloIntensity", "Halo Intensity", 1.5f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("glowRadius", "Glow Radius", 0.05f, 0.02f, 0.3f, 1000.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("glowIntensity", "Glow Intensity", 0.6f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(0, "composite", "Composite", "Composite", w1oFEcp8), Graphics_eUIIUBuip.qLct9R1Ik(0, "clip", "Clip To", "Composite", w1oFEcp82), new uPO8W("opacity", "Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Composite", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Composite", null, 1, false, null, false, null, null, 32064));
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Core Color", "coreR", "coreG", "coreB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Glow Color", "glowR", "glowG", "glowB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        List w1oFEcp86 = oq9Xze3p.w1oFEcp8(new X9vc8t("Start", "startX", "startY", null), new X9vc8t("End", "endX", "endY", null));
        Float valueOf = Float.valueOf(1.0f);
        DataModel_yluye yluyeVar = new DataModel_yluye("motion", valueOf);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("autoSpeed", Float.valueOf(3.0f));
        Float valueOf2 = Float.valueOf(0.7f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("strikeFade", valueOf2);
        Float valueOf3 = Float.valueOf(0.3f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("flicker", valueOf3);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("jaggedness", Float.valueOf(0.16f));
        Float valueOf4 = Float.valueOf(5.0f);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("branches", valueOf4);
        Float valueOf5 = Float.valueOf(0.4f);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("branchLength", valueOf5);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("coreR", Float.valueOf(0.95f));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("coreG", Float.valueOf(0.97f));
        DataModel_yluye yluyeVar10 = new DataModel_yluye("coreB", valueOf);
        DataModel_yluye yluyeVar11 = new DataModel_yluye("glowR", valueOf5);
        Float valueOf6 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar12 = new DataModel_yluye("glowG", valueOf6);
        DataModel_yluye yluyeVar13 = new DataModel_yluye("glowB", valueOf);
        DataModel_yluye yluyeVar14 = new DataModel_yluye("haloIntensity", Float.valueOf(1.6f));
        Float valueOf7 = Float.valueOf(0.08f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("storm", "Storm", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, yluyeVar7, yluyeVar8, yluyeVar9, yluyeVar10, yluyeVar11, yluyeVar12, yluyeVar13, yluyeVar14, new DataModel_yluye("glowRadius", valueOf7), new DataModel_yluye("glowIntensity", Float.valueOf(0.9f))));
        Float valueOf8 = Float.valueOf(4.0f);
        DataModel_yluye yluyeVar15 = new DataModel_yluye("autoSpeed", valueOf8);
        DataModel_yluye yluyeVar16 = new DataModel_yluye("flicker", valueOf5);
        DataModel_yluye yluyeVar17 = new DataModel_yluye("segments", valueOf8);
        Float valueOf9 = Float.valueOf(0.22f);
        DataModel_yluye yluyeVar18 = new DataModel_yluye("jaggedness", valueOf9);
        Float valueOf10 = Float.valueOf(0.65f);
        DataModel_yluye yluyeVar19 = new DataModel_yluye("roughness", valueOf10);
        Float valueOf11 = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar20 = new DataModel_yluye("branches", valueOf11);
        DataModel_yluye yluyeVar21 = new DataModel_yluye("coreR", valueOf);
        DataModel_yluye yluyeVar22 = new DataModel_yluye("coreG", Float.valueOf(0.92f));
        DataModel_yluye yluyeVar23 = new DataModel_yluye("coreB", valueOf);
        Float valueOf12 = Float.valueOf(0.75f);
        DataModel_yluye yluyeVar24 = new DataModel_yluye("glowR", valueOf12);
        DataModel_yluye yluyeVar25 = new DataModel_yluye("glowG", valueOf3);
        DataModel_yluye yluyeVar26 = new DataModel_yluye("glowB", valueOf);
        DataModel_yluye yluyeVar27 = new DataModel_yluye("haloRadius", Float.valueOf(0.008f));
        DataModel_yluye yluyeVar28 = new DataModel_yluye("haloIntensity", valueOf11);
        Float valueOf13 = Float.valueOf(0.06f);
        DataModel_yluye yluyeVar29 = new DataModel_yluye("glowRadius", valueOf13);
        Float valueOf14 = Float.valueOf(0.8f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("purple_plasma", "Purple Plasma", P70L5.VIhQS3(yluyeVar15, yluyeVar16, yluyeVar17, yluyeVar18, yluyeVar19, yluyeVar20, yluyeVar21, yluyeVar22, yluyeVar23, yluyeVar24, yluyeVar25, yluyeVar26, yluyeVar27, yluyeVar28, yluyeVar29, new DataModel_yluye("glowIntensity", valueOf14)));
        DataModel_yluye yluyeVar30 = new DataModel_yluye("autoSpeed", Float.valueOf(6.0f));
        Float valueOf15 = Float.valueOf(8.0f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("red_energy", "Red Energy", P70L5.VIhQS3(yluyeVar30, new DataModel_yluye("segments", valueOf15), new DataModel_yluye("jaggedness", Float.valueOf(0.1f)), new DataModel_yluye("branches", valueOf), new DataModel_yluye("coreWidth", Float.valueOf(0.006f)), new DataModel_yluye("taper", Float.valueOf(0.1f)), new DataModel_yluye("coreR", valueOf), new DataModel_yluye("coreG", Float.valueOf(0.85f)), new DataModel_yluye("coreB", valueOf12), new DataModel_yluye("glowR", valueOf), new DataModel_yluye("glowG", valueOf9), new DataModel_yluye("glowB", valueOf7), new DataModel_yluye("haloIntensity", Float.valueOf(2.2f)), new DataModel_yluye("glowRadius", Float.valueOf(0.05f)), new DataModel_yluye("glowIntensity", valueOf)));
        DataModel_yluye yluyeVar31 = new DataModel_yluye("autoSpeed", Float.valueOf(12.0f));
        DataModel_yluye yluyeVar32 = new DataModel_yluye("flicker", valueOf6);
        DataModel_yluye yluyeVar33 = new DataModel_yluye("segments", Float.valueOf(12.0f));
        DataModel_yluye yluyeVar34 = new DataModel_yluye("detail", Float.valueOf(7.0f));
        DataModel_yluye yluyeVar35 = new DataModel_yluye("jaggedness", valueOf13);
        DataModel_yluye yluyeVar36 = new DataModel_yluye("roughness", valueOf12);
        Float valueOf16 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        uhcXuDzt0 uhcxudzt04 = new uhcXuDzt0("thin_static", "Thin Static", P70L5.VIhQS3(yluyeVar31, yluyeVar32, yluyeVar33, yluyeVar34, yluyeVar35, yluyeVar36, new DataModel_yluye("branches", valueOf16), new DataModel_yluye("coreWidth", Float.valueOf(0.0012f)), new DataModel_yluye("haloRadius", Float.valueOf(0.003f)), new DataModel_yluye("haloIntensity", valueOf14), new DataModel_yluye("glowRadius", Float.valueOf(0.03f)), new DataModel_yluye("glowIntensity", Float.valueOf(0.25f))));
        DataModel_yluye yluyeVar37 = new DataModel_yluye("motion", valueOf);
        DataModel_yluye yluyeVar38 = new DataModel_yluye("autoSpeed", Float.valueOf(1.5f));
        DataModel_yluye yluyeVar39 = new DataModel_yluye("strikeFade", valueOf14);
        DataModel_yluye yluyeVar40 = new DataModel_yluye("jaggedness", Float.valueOf(0.15f));
        DataModel_yluye yluyeVar41 = new DataModel_yluye("branches", valueOf15);
        Float valueOf17 = Float.valueOf(0.5f);
        List w1oFEcp87 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, uhcxudzt04, new uhcXuDzt0("branching_strike", "Branching Strike", P70L5.VIhQS3(yluyeVar37, yluyeVar38, yluyeVar39, yluyeVar40, yluyeVar41, new DataModel_yluye("branchLength", valueOf17), new DataModel_yluye("branchAngle", Float.valueOf(45.0f)), new DataModel_yluye("branchDecay", valueOf17), new DataModel_yluye("branchThickness", valueOf17), new DataModel_yluye("glowRadius", Float.valueOf(0.07f)), new DataModel_yluye("glowIntensity", valueOf14))), new uhcXuDzt0("tesla", "Tesla", P70L5.VIhQS3(new DataModel_yluye("startX", Float.valueOf(0.35f)), new DataModel_yluye("startY", valueOf17), new DataModel_yluye("endX", valueOf10), new DataModel_yluye("endY", valueOf17), new DataModel_yluye("autoSpeed", valueOf15), new DataModel_yluye("flicker", valueOf17), new DataModel_yluye("segments", valueOf4), new DataModel_yluye("jaggedness", Float.valueOf(0.25f)), new DataModel_yluye("branches", valueOf15), new DataModel_yluye("branchLength", valueOf6), new DataModel_yluye("branchAngle", Float.valueOf(75.0f)), new DataModel_yluye("branchDecay", valueOf14), new DataModel_yluye("branchThickness", Float.valueOf(0.45f)), new DataModel_yluye("coreWidth", Float.valueOf(0.003f)), new DataModel_yluye("glowR", Float.valueOf(0.55f)), new DataModel_yluye("glowG", valueOf2), new DataModel_yluye("glowB", valueOf))));
        f6rOkeW = new ObpsH("lightning", "Lightning", "Generator", w1oFEcp84, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("startX", valueOf3), new DataModel_yluye("startY", valueOf16), new DataModel_yluye("endX", valueOf2), new DataModel_yluye("endY", valueOf), new DataModel_yluye("branches", valueOf8), new DataModel_yluye("coreWidth", Float.valueOf(0.01f)), new DataModel_yluye("haloRadius", Float.valueOf(0.012f)), new DataModel_yluye("haloIntensity", valueOf), new DataModel_yluye("glowRadius", Float.valueOf(0.07f)), new DataModel_yluye("glowIntensity", valueOf17), new DataModel_yluye("autoSpeed", valueOf16), new DataModel_yluye("flicker", valueOf16)), bS5Un.FULL, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new qvLrDS(3), 12), w1oFEcp85, null, w1oFEcp86, null, null, null, null, w1oFEcp87, null, null, 0, f6rOkeW2, null, null, 125555488);
    }
}
