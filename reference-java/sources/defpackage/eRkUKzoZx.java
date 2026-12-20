package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class eRkUKzoZx {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("All", "Shadows", "Midtones", "Highlights");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("color_temperature");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new uPO8W("temperature", "Temperature", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704), new uPO8W("tint", "Tint", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704), Graphics_eUIIUBuip.rj2oTU("tonalRange", "Tonal Range", w1oFEcp8, 0, null, 16), new uPO8W("rangeSoftness", "Range Softness", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, "tonalRange", MediaCodec_L8WylxF6.v1apS(1, 2, 3), 8128), new uPO8W("preserveLuminance", "Preserve Luminance", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, null, null, 0, false, null, false, null, null, 32672), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192));
        Float valueOf = Float.valueOf(0.6f);
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new uhcXuDzt0("warm_sunset", "Warm Sunset", P70L5.VIhQS3(new DataModel_yluye("temperature", valueOf), new DataModel_yluye("tint", Float.valueOf(0.12f)))), new uhcXuDzt0("golden_hour", "Golden Hour", P70L5.VIhQS3(new DataModel_yluye("temperature", Float.valueOf(0.38f)), new DataModel_yluye("tint", Float.valueOf(-0.06f)))), new uhcXuDzt0("cool_night", "Cool Night", P70L5.VIhQS3(new DataModel_yluye("temperature", Float.valueOf(-0.5f)), new DataModel_yluye("tint", Float.valueOf(0.1f)))), new uhcXuDzt0("fix_tungsten", "Fix Tungsten", v9PYFr2V.rj2oTU("temperature", -0.645f)), new uhcXuDzt0("fix_shade", "Fix Shade", v9PYFr2V.rj2oTU("temperature", 0.18f)), new uhcXuDzt0("teal_shadows", "Teal Shadows", P70L5.VIhQS3(new DataModel_yluye("temperature", Float.valueOf(-0.45f)), new DataModel_yluye("tint", Float.valueOf(-0.2f)), new DataModel_yluye("tonalRange", Float.valueOf(1.0f)), new DataModel_yluye("rangeSoftness", valueOf))));
        f6rOkeW = new ObpsH("color_temperature", "Color Temperature", "Warna", w1oFEcp82, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("temperature", valueOf), new DataModel_yluye("tint", Float.valueOf(0.08f))), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp83, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
