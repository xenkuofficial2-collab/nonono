package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class PUcpUr {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Layer Centre", "Custom Point");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Flat", "Spherical (fish-eye bulge)", "Edge Refraction (glass rim)");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("magnify_background");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new uPO8W("magnification", "Magnification", 2.0f, 0.25f, 8.0f, 100.0f, null, "Lens", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(0, "lensShape", "Lens Shape", "Lens", w1oFEcp82), Graphics_eUIIUBuip.qLct9R1Ik(0, "centerMode", "Center", "Lens", w1oFEcp8), new uPO8W("centerX", "Center X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Lens", null, 0, false, null, false, "centerMode", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("centerY", "Center Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Lens", null, 0, false, null, false, "centerMode", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("rimWidth", "Rim Width", 0.02f, 0.002f, 0.1f, 1000.0f, null, "Edge", null, 0, false, null, false, null, null, 32576), new uPO8W("rimRefraction", "Rim Refraction", 0.5f, -1.0f, 1.0f, 100.0f, null, "Edge", null, 0, false, null, false, "lensShape", MediaCodec_L8WylxF6.O6GpiiET(2), 8000), new uPO8W("edgeSoftness", "Edge Softness", 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Edge", null, 0, false, null, false, null, null, 32576), new uPO8W("chromatic", "Chromatic", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("layerOpacity", "Layer Opacity", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new X9vc8t("Center", "centerX", "centerY", null));
        Float valueOf = Float.valueOf(2.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("magnifier", "Magnifier", P70L5.VIhQS3(new DataModel_yluye("magnification", valueOf), new DataModel_yluye("edgeSoftness", Float.valueOf(0.25f))));
        Float valueOf2 = Float.valueOf(1.0f);
        DataModel_yluye yluyeVar = new DataModel_yluye("lensShape", valueOf2);
        Float valueOf3 = Float.valueOf(2.5f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("fish_eye_bubble", "Fish-Eye Bubble", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("magnification", valueOf3), new DataModel_yluye("chromatic", Float.valueOf(0.3f))));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("lensShape", valueOf);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("magnification", Float.valueOf(1.15f));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("rimWidth", Float.valueOf(0.04f));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("rimRefraction", Float.valueOf(0.8f));
        Float valueOf4 = Float.valueOf(0.4f);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("glass_rim", "Glass Rim", P70L5.VIhQS3(yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, new DataModel_yluye("chromatic", valueOf4), new DataModel_yluye("layerOpacity", Float.valueOf(0.15f)))), new uhcXuDzt0("shrink_ray", "Shrink Ray", P70L5.VIhQS3(new DataModel_yluye("magnification", Float.valueOf(0.5f)), new DataModel_yluye("edgeSoftness", valueOf4))));
        f6rOkeW = new ObpsH("magnify_background", "Magnify Background", "Distorsi", w1oFEcp83, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("lensShape", valueOf2), new DataModel_yluye("magnification", valueOf3)), null, TimelineKeyframeEngine.ezDzCv6, null, null, null, LjzdkTaiR, null, null, null, null, w1oFEcp84, null, null, 0, f6rOkeW2, null, null, 125558176);
    }
}
