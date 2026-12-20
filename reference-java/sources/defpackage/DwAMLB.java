package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class DwAMLB {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("liquid_glass");
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new uPO8W("flowScale", "Flow Scale", 0.15f, 0.02f, 1.0f, 100.0f, null, "Flow", null, 0, false, null, false, null, null, 32576), new uPO8W("flowStrength", "Flow Strength", 0.6f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Flow", null, 0, false, null, false, null, null, 32576), new uPO8W("evolution", "Evolution", TimelineKeyframeEngine.ezDzCv6, -1000.0f, 1000.0f, 100.0f, null, "Flow", null, 2, false, null, false, null, null, 32064), new uPO8W("autoSpeed", "Auto Speed", 0.4f, -10.0f, 10.0f, 100.0f, null, "Flow", null, 2, false, null, false, null, null, 32064), new uPO8W("viscosity", "Viscosity", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Flow", null, 0, false, null, false, null, null, 32576), new uPO8W("seed", "Random Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, null, "Flow", null, 0, false, null, false, null, null, 32608), new uPO8W("edgeWobble", "Edge Wobble", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Flow", null, 0, false, null, false, null, null, 32576), new uPO8W("edgeBevel", "Edge Bevel", 0.03f, 0.002f, 0.1f, 1000.0f, null, "Glass", null, 0, false, null, false, null, null, 32576), new uPO8W("refraction", "Refraction", 0.8f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Glass", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Glass", null, 0, false, null, false, null, null, 32576), new uPO8W("specular", "Specular", 0.8f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Glass", null, 0, false, null, false, null, null, 32576), new uPO8W("lightAngle", "Light Angle", 315.0f, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, "Glass", null, 0, false, null, false, null, null, 32608), new uPO8W("tintR", "Tint R", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintG", "Tint G", 0.95f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintB", "Tint B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintAmount", "Tint Amount", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Tint Color", "tintR", "tintG", "tintB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        DataModel_yluye yluyeVar = new DataModel_yluye("flowScale", Float.valueOf(0.25f));
        Float valueOf = Float.valueOf(0.3f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("flowStrength", valueOf);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("autoSpeed", valueOf);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("viscosity", Float.valueOf(0.7f));
        Float valueOf2 = Float.valueOf(0.15f);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("edgeWobble", valueOf2);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("edgeBevel", Float.valueOf(0.05f));
        Float valueOf3 = Float.valueOf(1.2f);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("refraction", valueOf3);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("specular", valueOf3);
        DataModel_yluye yluyeVar9 = new DataModel_yluye("tintR", Float.valueOf(0.85f));
        DataModel_yluye yluyeVar10 = new DataModel_yluye("tintG", Float.valueOf(0.95f));
        Float valueOf4 = Float.valueOf(1.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("water_drop", "Water Drop", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, yluyeVar7, yluyeVar8, yluyeVar9, yluyeVar10, new DataModel_yluye("tintB", valueOf4), new DataModel_yluye("tintAmount", valueOf2)));
        Float valueOf5 = Float.valueOf(0.2f);
        DataModel_yluye yluyeVar11 = new DataModel_yluye("flowScale", valueOf5);
        DataModel_yluye yluyeVar12 = new DataModel_yluye("flowStrength", valueOf3);
        Float valueOf6 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar13 = new DataModel_yluye("autoSpeed", valueOf6);
        Float valueOf7 = Float.valueOf(0.8f);
        DataModel_yluye yluyeVar14 = new DataModel_yluye("viscosity", valueOf7);
        Float valueOf8 = Float.valueOf(0.5f);
        DataModel_yluye yluyeVar15 = new DataModel_yluye("edgeWobble", valueOf8);
        DataModel_yluye yluyeVar16 = new DataModel_yluye("refraction", valueOf4);
        DataModel_yluye yluyeVar17 = new DataModel_yluye("chromatic", valueOf);
        Float valueOf9 = Float.valueOf(1.5f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("molten_glass", "Molten Glass", P70L5.VIhQS3(yluyeVar11, yluyeVar12, yluyeVar13, yluyeVar14, yluyeVar15, yluyeVar16, yluyeVar17, new DataModel_yluye("specular", valueOf9), new DataModel_yluye("tintR", valueOf4), new DataModel_yluye("tintG", Float.valueOf(0.55f)), new DataModel_yluye("tintB", valueOf5), new DataModel_yluye("tintAmount", valueOf6)));
        DataModel_yluye yluyeVar18 = new DataModel_yluye("flowScale", Float.valueOf(0.35f));
        DataModel_yluye yluyeVar19 = new DataModel_yluye("flowStrength", valueOf7);
        DataModel_yluye yluyeVar20 = new DataModel_yluye("autoSpeed", valueOf3);
        Float valueOf10 = Float.valueOf(0.9f);
        DataModel_yluye yluyeVar21 = new DataModel_yluye("viscosity", valueOf10);
        DataModel_yluye yluyeVar22 = new DataModel_yluye("edgeWobble", valueOf7);
        Float valueOf11 = Float.valueOf(0.06f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("jelly", "Jelly", P70L5.VIhQS3(yluyeVar18, yluyeVar19, yluyeVar20, yluyeVar21, yluyeVar22, new DataModel_yluye("edgeBevel", valueOf11), new DataModel_yluye("refraction", valueOf10), new DataModel_yluye("specular", valueOf4), new DataModel_yluye("tintR", valueOf10), new DataModel_yluye("tintG", valueOf), new DataModel_yluye("tintB", valueOf6), new DataModel_yluye("tintAmount", valueOf8)));
        DataModel_yluye yluyeVar23 = new DataModel_yluye("flowScale", valueOf11);
        DataModel_yluye yluyeVar24 = new DataModel_yluye("flowStrength", valueOf9);
        DataModel_yluye yluyeVar25 = new DataModel_yluye("autoSpeed", Float.valueOf(2.0f));
        DataModel_yluye yluyeVar26 = new DataModel_yluye("viscosity", valueOf5);
        Float valueOf12 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, new uhcXuDzt0("heat_lens", "Heat Lens", P70L5.VIhQS3(yluyeVar23, yluyeVar24, yluyeVar25, yluyeVar26, new DataModel_yluye("edgeWobble", valueOf12), new DataModel_yluye("edgeBevel", Float.valueOf(0.01f)), new DataModel_yluye("refraction", valueOf6), new DataModel_yluye("chromatic", valueOf12), new DataModel_yluye("specular", valueOf12), new DataModel_yluye("tintAmount", valueOf12))));
        f6rOkeW = new ObpsH("liquid_glass", "Liquid Glass", "Stilisasi", w1oFEcp8, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("autoSpeed", valueOf12), new DataModel_yluye("refraction", valueOf3)), null, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new qvLrDS(4), 12), LjzdkTaiR, null, null, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125563296);
    }
}
