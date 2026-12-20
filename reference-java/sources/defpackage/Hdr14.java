package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class Hdr14 {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("shadow_highlight");
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new uPO8W("shadowAmount", "Amount", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Shadows", null, 0, false, null, false, null, null, 32576), new uPO8W("shadowTonalWidth", "Tonal Width", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Shadows", null, 0, false, null, false, null, null, 32576), new uPO8W("highlightAmount", "Amount", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Highlights", null, 0, false, null, false, null, null, 32576), new uPO8W("highlightTonalWidth", "Tonal Width", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Highlights", null, 0, false, null, false, null, null, 32576), new uPO8W("radius", "Radius", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Adjustments", null, 0, false, null, false, null, null, 32576), new uPO8W("midtoneContrast", "Midtone Contrast", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Adjustments", null, 0, false, null, false, null, null, 32576), new uPO8W("colorCorrection", "Color Correction", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Adjustments", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("showMask", "Show Mask", oq9Xze3p.w1oFEcp8("Off", "Shadow Mask", "Highlight Mask"), 0, "Output", 8), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Output", null, 1, false, null, false, null, null, 32064));
        Float valueOf = Float.valueOf(0.5f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("open_shadows", "Open Shadows", P70L5.VIhQS3(new DataModel_yluye("shadowAmount", valueOf), new DataModel_yluye("shadowTonalWidth", Float.valueOf(0.55f))));
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("recover_highlights", "Recover Highlights", P70L5.VIhQS3(new DataModel_yluye("highlightAmount", valueOf), new DataModel_yluye("highlightTonalWidth", valueOf)));
        DataModel_yluye yluyeVar = new DataModel_yluye("shadowAmount", Float.valueOf(0.45f));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("highlightAmount", Float.valueOf(0.4f));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("radius", Float.valueOf(0.35f));
        Float valueOf2 = Float.valueOf(0.2f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("balanced", "Balanced", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, new DataModel_yluye("midtoneContrast", valueOf2), new DataModel_yluye("colorCorrection", Float.valueOf(0.15f))));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("shadowAmount", Float.valueOf(0.7f));
        Float valueOf3 = Float.valueOf(0.65f);
        uhcXuDzt0 uhcxudzt04 = new uhcXuDzt0("backlit", "Backlit Subject", P70L5.VIhQS3(yluyeVar4, new DataModel_yluye("shadowTonalWidth", valueOf3), new DataModel_yluye("radius", valueOf), new DataModel_yluye("colorCorrection", valueOf2)));
        Float valueOf4 = Float.valueOf(0.3f);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, uhcxudzt04, new uhcXuDzt0("soft_matte", "Soft Matte", P70L5.VIhQS3(new DataModel_yluye("shadowAmount", valueOf4), new DataModel_yluye("highlightAmount", valueOf4), new DataModel_yluye("midtoneContrast", Float.valueOf(-0.25f)), new DataModel_yluye("colorCorrection", Float.valueOf(-0.2f)))));
        f6rOkeW = new ObpsH("shadow_highlight", "Highlights & Shadows", "Warna", w1oFEcp8, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("shadowAmount", valueOf3), new DataModel_yluye("highlightAmount", valueOf), new DataModel_yluye("radius", valueOf4)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
