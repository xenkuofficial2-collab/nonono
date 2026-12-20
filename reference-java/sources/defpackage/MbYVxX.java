package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class MbYVxX {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Alpha (edges)", "Luminance (relief)");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Overlay", "Screen", "Color", "Multiply", "Replace");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("iridescence");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new uPO8W("thickness", "Thickness", 380.0f, TimelineKeyframeEngine.ezDzCv6, 1500.0f, TimelineKeyframeEngine.ezDzCv6, null, "Film", null, 0, false, null, false, null, null, 32608), new uPO8W("thicknessFromLuma", "Thickness From Luma", 0.5f, -1.0f, 1.0f, 100.0f, null, "Film", null, 0, false, null, false, null, null, 32576), new uPO8W("thicknessFromNormal", "Thickness From Normal", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Film", null, 0, false, null, false, null, null, 32576), new uPO8W("noise", "Noise", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Film", null, 0, false, null, false, null, null, 32576), new uPO8W("noiseScale", "Noise Scale", 3.0f, 0.5f, 30.0f, 10.0f, null, "Film", null, 1, false, null, false, null, null, 32064), new uPO8W("evolution", "Evolution", TimelineKeyframeEngine.ezDzCv6, -100.0f, 100.0f, 100.0f, null, "Film", null, 2, false, null, false, null, null, 32064), new uPO8W("filmIndex", "Film Index", 1.33f, 1.0f, 2.5f, 100.0f, null, "Film", null, 2, false, null, false, null, null, 32064), Graphics_eUIIUBuip.qLct9R1Ik(1, "normalSource", "Normal From", "Surface", w1oFEcp8), new uPO8W("normalRadius", "Normal Radius", 0.008f, TimelineKeyframeEngine.ezDzCv6, 0.05f, 1000.0f, null, "Surface", null, 1, false, null, false, null, null, 32064), new uPO8W("viewAngle", "View Angle", 25.0f, -89.0f, 89.0f, TimelineKeyframeEngine.ezDzCv6, null, "View", null, 0, false, null, false, null, null, 32608), new uPO8W("hueShift", "Hue Shift", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "View", null, 0, false, null, false, null, null, 32608), new uPO8W("bands", "Bands", 1.0f, TimelineKeyframeEngine.ezDzCv6, 8.0f, 100.0f, null, "View", null, 0, false, null, false, null, null, 32576), new uPO8W("intensity", "Intensity", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("saturation", "Saturation", 1.2f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("preserveLuminance", "Preserve Luminance", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Look", null, 0, false, null, false, null, null, 32544), Graphics_eUIIUBuip.rj2oTU("composite", "Composite", w1oFEcp82, 0, "Look", 8), new uPO8W("maskByLuma", "Mask By Luma", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Look", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Look", null, 1, false, null, false, null, null, 32064));
        DataModel_yluye yluyeVar = new DataModel_yluye("thickness", Float.valueOf(320.0f));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("thicknessFromLuma", Float.valueOf(0.2f));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("thicknessFromNormal", Float.valueOf(0.7f));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("noise", Float.valueOf(0.55f));
        Float valueOf = Float.valueOf(1.5f);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("noiseScale", valueOf);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("bands", Float.valueOf(1.6f));
        Float valueOf2 = Float.valueOf(1.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("soap_bubble", "Soap Bubble", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, new DataModel_yluye("composite", valueOf2), new DataModel_yluye("intensity", Float.valueOf(0.75f)), new DataModel_yluye("saturation", Float.valueOf(1.3f))));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("thickness", Float.valueOf(480.0f));
        DataModel_yluye yluyeVar8 = new DataModel_yluye("thicknessFromLuma", Float.valueOf(0.3f));
        Float valueOf3 = Float.valueOf(0.9f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("oil_slick", "Oil Slick", P70L5.VIhQS3(yluyeVar7, yluyeVar8, new DataModel_yluye("noise", valueOf3), new DataModel_yluye("noiseScale", Float.valueOf(4.0f)), new DataModel_yluye("bands", Float.valueOf(2.5f)), new DataModel_yluye("saturation", valueOf), new DataModel_yluye("intensity", valueOf3)));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("thickness", Float.valueOf(650.0f));
        DataModel_yluye yluyeVar10 = new DataModel_yluye("thicknessFromNormal", valueOf2);
        Float valueOf4 = Float.valueOf(0.6f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("holo_foil", "Holo Foil", P70L5.VIhQS3(yluyeVar9, yluyeVar10, new DataModel_yluye("thicknessFromLuma", valueOf4), new DataModel_yluye("bands", Float.valueOf(3.0f)), new DataModel_yluye("viewAngle", Float.valueOf(40.0f)), new DataModel_yluye("saturation", Float.valueOf(1.7f)), new DataModel_yluye("intensity", valueOf2), new DataModel_yluye("noise", Float.valueOf(0.1f)), new DataModel_yluye("noiseScale", Float.valueOf(8.0f))));
        uhcXuDzt0 uhcxudzt04 = new uhcXuDzt0("pearl", "Pearl", P70L5.VIhQS3(new DataModel_yluye("thickness", Float.valueOf(260.0f)), new DataModel_yluye("bands", valueOf4), new DataModel_yluye("thicknessFromNormal", Float.valueOf(0.5f)), new DataModel_yluye("saturation", Float.valueOf(0.45f)), new DataModel_yluye("composite", valueOf2), new DataModel_yluye("intensity", valueOf4), new DataModel_yluye("preserveLuminance", valueOf2)));
        DataModel_yluye yluyeVar11 = new DataModel_yluye("thickness", Float.valueOf(540.0f));
        Float valueOf5 = Float.valueOf(0.8f);
        DataModel_yluye yluyeVar12 = new DataModel_yluye("thicknessFromLuma", valueOf5);
        DataModel_yluye yluyeVar13 = new DataModel_yluye("bands", Float.valueOf(1.2f));
        Float valueOf6 = Float.valueOf(2.0f);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, uhcxudzt04, new uhcXuDzt0("beetle_shell", "Beetle Shell", P70L5.VIhQS3(yluyeVar11, yluyeVar12, yluyeVar13, new DataModel_yluye("composite", valueOf6), new DataModel_yluye("saturation", valueOf), new DataModel_yluye("hueShift", Float.valueOf(30.0f)), new DataModel_yluye("maskByLuma", Float.valueOf(0.4f)), new DataModel_yluye("intensity", valueOf3))));
        f6rOkeW = new ObpsH("iridescence", "Iridescence", "Warna", w1oFEcp83, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("intensity", valueOf2), new DataModel_yluye("saturation", valueOf), new DataModel_yluye("thicknessFromLuma", valueOf5), new DataModel_yluye("bands", valueOf6)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp84, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
