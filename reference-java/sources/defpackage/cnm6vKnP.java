package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class cnm6vKnP {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Red", "Green", "Blue", "Alpha", "Hue", "HSL Saturation", "Lightness", "HSV Saturation", "Value", "Luminance", "Full", "Off");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("RGB", "HSL", "HSV");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("channel_remap");
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("outputSpace", "Output Space", w1oFEcp82, 0, null, 16);
        uPO8W rj2oTU2 = Graphics_eUIIUBuip.rj2oTU("source1", "Output 1 (R / H)", w1oFEcp8, 0, null, 16);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(rj2oTU, rj2oTU2, new uPO8W("invert1", "Invert Output 1", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, null, null, 0, false, null, false, null, null, 32672), Graphics_eUIIUBuip.rj2oTU("source2", "Output 2 (G / S)", w1oFEcp8, 1, null, 16), new uPO8W("invert2", "Invert Output 2", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, null, null, 0, false, null, false, null, null, 32672), Graphics_eUIIUBuip.rj2oTU("source3", "Output 3 (B / L / V)", w1oFEcp8, 2, null, 16), new uPO8W("invert3", "Invert Output 3", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, null, null, 0, false, null, false, null, null, 32672), Graphics_eUIIUBuip.rj2oTU("sourceAlpha", "Output Alpha", w1oFEcp8, 3, null, 16), new uPO8W("invertAlpha", "Invert Alpha", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, null, null, 0, false, null, false, null, null, 32672), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192));
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        DataModel_yluye yluyeVar = new DataModel_yluye("outputSpace", valueOf);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("source1", valueOf);
        Float valueOf2 = Float.valueOf(1.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("source2", valueOf2);
        Float valueOf3 = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("source3", valueOf3);
        Float valueOf4 = Float.valueOf(3.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("rgb_identity", "RGB Identity", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("sourceAlpha", valueOf4)));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("outputSpace", valueOf2);
        Float valueOf5 = Float.valueOf(4.0f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("hsl_identity", "HSL Identity", P70L5.VIhQS3(yluyeVar5, new DataModel_yluye("source1", valueOf5), new DataModel_yluye("source2", Float.valueOf(5.0f)), new DataModel_yluye("source3", Float.valueOf(6.0f)), new DataModel_yluye("sourceAlpha", valueOf4)));
        DataModel_yluye yluyeVar6 = new DataModel_yluye("outputSpace", valueOf3);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("source1", valueOf5);
        Float valueOf6 = Float.valueOf(7.0f);
        DataModel_yluye yluyeVar8 = new DataModel_yluye("source2", valueOf6);
        Float valueOf7 = Float.valueOf(8.0f);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("hsv_identity", "HSV Identity", P70L5.VIhQS3(yluyeVar6, yluyeVar7, yluyeVar8, new DataModel_yluye("source3", valueOf7), new DataModel_yluye("sourceAlpha", valueOf4))), new uhcXuDzt0("swap_red_blue", "Swap Red/Blue", P70L5.VIhQS3(new DataModel_yluye("source1", valueOf3), new DataModel_yluye("source3", valueOf))), new uhcXuDzt0("luminance_to_alpha", "Luminance to Alpha", v9PYFr2V.rj2oTU("sourceAlpha", 9.0f)), new uhcXuDzt0("grayscale_from_green", "Grayscale from Green", P70L5.VIhQS3(new DataModel_yluye("source1", valueOf2), new DataModel_yluye("source2", valueOf2), new DataModel_yluye("source3", valueOf2))));
        f6rOkeW = new ObpsH("channel_remap", "Channel Remap", "Warna", w1oFEcp83, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("outputSpace", valueOf3), new DataModel_yluye("source1", valueOf5), new DataModel_yluye("invert1", valueOf2), new DataModel_yluye("source2", valueOf6), new DataModel_yluye("source3", valueOf7)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp84, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
