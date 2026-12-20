package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class EMXZV {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Alpha Bevel", "Luminance Relief", "Both");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("glass");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.qLct9R1Ik(0, "normalSource", "Normal Source", "Surface", w1oFEcp8), new uPO8W("bevelWidth", "Bevel Width", 0.03f, 0.002f, 0.1f, 1000.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("bevelSmoothness", "Bevel Smoothness", 0.6f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("reliefStrength", "Relief Strength", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("refraction", "Refraction", 0.8f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Refraction", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Refraction", null, 0, false, null, false, null, null, 32576), new uPO8W("frost", "Frost", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Refraction", null, 0, false, null, false, null, null, 32576), new uPO8W("lightAngle", "Light Angle", 315.0f, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("lightElevation", "Light Elevation", 45.0f, TimelineKeyframeEngine.ezDzCv6, 90.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("specular", "Specular", 0.8f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("shininess", "Shininess", 40.0f, 1.0f, 256.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("fresnel", "Fresnel Rim", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("tintR", "Tint R", 0.85f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintG", "Tint G", 0.95f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintB", "Tint B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("tintAmount", "Tint Amount", 0.15f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("layerOpacity", "Layer Opacity", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Tint Color", "tintR", "tintG", "tintB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        Float valueOf = Float.valueOf(0.8f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("clear_glass", "Clear Glass", P70L5.VIhQS3(new DataModel_yluye("refraction", valueOf), new DataModel_yluye("chromatic", Float.valueOf(0.15f)), new DataModel_yluye("specular", valueOf), new DataModel_yluye("fresnel", Float.valueOf(0.35f)), new DataModel_yluye("tintAmount", Float.valueOf(TimelineKeyframeEngine.ezDzCv6))));
        Float valueOf2 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar = new DataModel_yluye("frost", valueOf2);
        Float valueOf3 = Float.valueOf(0.5f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("refraction", valueOf3);
        Float valueOf4 = Float.valueOf(0.4f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("specular", valueOf4);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("tintR", Float.valueOf(0.95f));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("tintG", Float.valueOf(0.97f));
        Float valueOf5 = Float.valueOf(1.0f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("frosted", "Frosted", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, new DataModel_yluye("tintB", valueOf5), new DataModel_yluye("tintAmount", Float.valueOf(0.2f))));
        DataModel_yluye yluyeVar6 = new DataModel_yluye("normalSource", Float.valueOf(2.0f));
        Float valueOf6 = Float.valueOf(1.5f);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("reliefStrength", valueOf6);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("bevelWidth", Float.valueOf(0.02f));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("bevelSmoothness", valueOf5);
        Float valueOf7 = Float.valueOf(1.2f);
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("crystal_logo", "Crystal Logo", P70L5.VIhQS3(yluyeVar6, yluyeVar7, yluyeVar8, yluyeVar9, new DataModel_yluye("refraction", valueOf7), new DataModel_yluye("chromatic", valueOf2), new DataModel_yluye("specular", valueOf6), new DataModel_yluye("shininess", Float.valueOf(80.0f)), new DataModel_yluye("fresnel", valueOf2))), new uhcXuDzt0("tinted_bottle", "Tinted Bottle", P70L5.VIhQS3(new DataModel_yluye("bevelWidth", Float.valueOf(0.05f)), new DataModel_yluye("refraction", valueOf5), new DataModel_yluye("specular", valueOf5), new DataModel_yluye("fresnel", valueOf3), new DataModel_yluye("tintR", Float.valueOf(0.3f)), new DataModel_yluye("tintG", Float.valueOf(0.75f)), new DataModel_yluye("tintB", valueOf4), new DataModel_yluye("tintAmount", Float.valueOf(0.7f)))));
        f6rOkeW = new ObpsH("glass", "Glass", "Stilisasi", w1oFEcp82, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 2, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), null, P70L5.VIhQS3(new DataModel_yluye("refraction", valueOf7), new DataModel_yluye("specular", valueOf7)), null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, null, null, null, null, null, w1oFEcp83, null, null, 0, f6rOkeW2, null, null, 125564320);
    }
}
