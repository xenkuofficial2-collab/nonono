package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class Sq4uPI {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Luminance", "Alpha", "Red", "Green", "Blue", "Inverted Luminance");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Directional", "Point");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8("Layer Colour", "Material Colour", "Shading Only (grey)");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("bump_map");
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("heightSource", "Height Source", w1oFEcp8, 0, "Height", 8), new uPO8W("heightScale", "Height", 1.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Height", null, 0, false, null, false, null, null, 32576), new uPO8W("smoothness", "Smoothness", 3.0f, TimelineKeyframeEngine.ezDzCv6, 60.0f, 10.0f, null, "Height", null, 1, false, null, false, null, null, 32064), new uPO8W("invert", "Invert", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Height", null, 0, false, null, false, null, null, 32544), Graphics_eUIIUBuip.rj2oTU("lightType", "Light Type", w1oFEcp82, 0, "Light", 8), new uPO8W("lightAngle", "Light Angle", 135.0f, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, "lightType", MediaCodec_L8WylxF6.O6GpiiET(0), 8032), new uPO8W("lightElevation", "Light Elevation", 45.0f, 1.0f, 90.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("lightX", "Light X", 0.25f, -1.0f, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, "lightType", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("lightY", "Light Y", 0.25f, -1.0f, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, "lightType", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("lightColorR", "Light R", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("lightColorG", "Light G", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("lightColorB", "Light B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("intensity", "Intensity", 0.9f, TimelineKeyframeEngine.ezDzCv6, 3.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("ambient", "Ambient", 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("specular", "Specular", 0.3f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("shininess", "Shininess", 24.0f, 1.0f, 256.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), Graphics_eUIIUBuip.rj2oTU("colorMode", "Color", w1oFEcp83, 0, "Look", 8), new uPO8W("materialR", "Material R", 0.75f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("materialG", "Material G", 0.75f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("materialB", "Material B", 0.78f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Light Color", "lightColorR", "lightColorG", "lightColorB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Material Color", "materialR", "materialG", "materialB", null, TimelineKeyframeEngine.ezDzCv6, null, "colorMode", MediaCodec_L8WylxF6.O6GpiiET(1), 240));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new X9vc8t("Light Position", "lightX", "lightY", null));
        Float valueOf = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar = new DataModel_yluye("colorMode", valueOf);
        Float valueOf2 = Float.valueOf(1.5f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("heightScale", valueOf2);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("smoothness", valueOf);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("lightElevation", Float.valueOf(40.0f));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("ambient", Float.valueOf(0.45f));
        DataModel_yluye yluyeVar6 = new DataModel_yluye("intensity", Float.valueOf(0.8f));
        Float valueOf3 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("emboss_relief", "Emboss Relief", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, new DataModel_yluye("specular", valueOf3)));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("colorMode", Float.valueOf(1.0f));
        DataModel_yluye yluyeVar8 = new DataModel_yluye("materialR", Float.valueOf(0.72f));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("materialG", Float.valueOf(0.74f));
        DataModel_yluye yluyeVar10 = new DataModel_yluye("materialB", Float.valueOf(0.78f));
        DataModel_yluye yluyeVar11 = new DataModel_yluye("heightScale", valueOf);
        DataModel_yluye yluyeVar12 = new DataModel_yluye("smoothness", Float.valueOf(4.0f));
        Float valueOf4 = Float.valueOf(1.2f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("metal_plate", "Metal Plate", P70L5.VIhQS3(yluyeVar7, yluyeVar8, yluyeVar9, yluyeVar10, yluyeVar11, yluyeVar12, new DataModel_yluye("specular", valueOf4), new DataModel_yluye("shininess", Float.valueOf(64.0f)), new DataModel_yluye("ambient", Float.valueOf(0.25f))));
        Float valueOf5 = Float.valueOf(0.6f);
        DataModel_yluye yluyeVar13 = new DataModel_yluye("heightScale", valueOf5);
        DataModel_yluye yluyeVar14 = new DataModel_yluye("smoothness", valueOf3);
        Float valueOf6 = Float.valueOf(0.55f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("paper_texture", "Paper Texture", P70L5.VIhQS3(yluyeVar13, yluyeVar14, new DataModel_yluye("ambient", valueOf6), new DataModel_yluye("intensity", valueOf6), new DataModel_yluye("specular", Float.valueOf(0.05f)), new DataModel_yluye("lightElevation", Float.valueOf(55.0f))));
        DataModel_yluye yluyeVar15 = new DataModel_yluye("heightScale", Float.valueOf(3.0f));
        Float valueOf7 = Float.valueOf(8.0f);
        List w1oFEcp86 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, new uhcXuDzt0("stone", "Stone", P70L5.VIhQS3(yluyeVar15, new DataModel_yluye("smoothness", valueOf7), new DataModel_yluye("ambient", Float.valueOf(0.3f)), new DataModel_yluye("specular", Float.valueOf(0.15f)), new DataModel_yluye("shininess", valueOf7))), new uhcXuDzt0("side_light", "Side Light", P70L5.VIhQS3(new DataModel_yluye("lightAngle", Float.valueOf(180.0f)), new DataModel_yluye("lightElevation", Float.valueOf(15.0f)), new DataModel_yluye("heightScale", valueOf2), new DataModel_yluye("intensity", valueOf4), new DataModel_yluye("ambient", Float.valueOf(0.2f)), new DataModel_yluye("specular", Float.valueOf(0.4f)))));
        f6rOkeW = new ObpsH("bump_map", "Bump Map", "Stilisasi", w1oFEcp84, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("heightScale", Float.valueOf(2.5f)), new DataModel_yluye("smoothness", valueOf), new DataModel_yluye("specular", valueOf5)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, w1oFEcp85, null, LjzdkTaiR, null, null, null, null, w1oFEcp86, null, null, 0, f6rOkeW2, null, null, 125556512);
    }
}
