package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class r7Q0Mb7N1 {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("channel_mixer");
        uPO8W upo8w = new uPO8W("redRed", "Red from Red", 1.0f, -2.0f, 2.0f, 100.0f, null, "Red Output", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w2 = new uPO8W("redGreen", "Red from Green", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Red Output", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w3 = new uPO8W("redBlue", "Red from Blue", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Red Output", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w4 = new uPO8W("redConst", "Red Constant", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Red Output", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w5 = new uPO8W("greenRed", "Green from Red", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Green Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w6 = new uPO8W("greenGreen", "Green from Green", 1.0f, -2.0f, 2.0f, 100.0f, null, "Green Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w7 = new uPO8W("greenBlue", "Green from Blue", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Green Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w8 = new uPO8W("greenConst", "Green Constant", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Green Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w9 = new uPO8W("blueRed", "Blue from Red", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Blue Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w10 = new uPO8W("blueGreen", "Blue from Green", TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.0f, 100.0f, null, "Blue Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w11 = new uPO8W("blueBlue", "Blue from Blue", 1.0f, -2.0f, 2.0f, 100.0f, null, "Blue Output", null, 0, false, "monochrome", false, null, null, 30528);
        uPO8W upo8w12 = new uPO8W("blueConst", "Blue Constant", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Blue Output", null, 0, false, "monochrome", false, null, null, 30528);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, upo8w2, upo8w3, upo8w4, upo8w5, upo8w6, upo8w7, upo8w8, upo8w9, upo8w10, upo8w11, upo8w12, new uPO8W("monochrome", "Monochrome", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Options", null, 0, false, null, false, null, null, 32544), new uPO8W("preserveLuminosity", "Preserve Luminosity", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Options", null, 0, false, null, false, null, null, 32544), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Options", null, 1, false, null, false, null, null, 32064));
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("reset", "Reset", LQieKsISC.ADIKda);
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        DataModel_yluye yluyeVar = new DataModel_yluye("redRed", valueOf);
        Float valueOf2 = Float.valueOf(1.0f);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(uhcxudzt0, new uhcXuDzt0("swap_red_blue", "Swap Red/Blue", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("redBlue", valueOf2), new DataModel_yluye("blueRed", valueOf2), new DataModel_yluye("blueBlue", valueOf))), new uhcXuDzt0("sepia", "Sepia", P70L5.VIhQS3(new DataModel_yluye("redRed", Float.valueOf(0.393f)), new DataModel_yluye("redGreen", Float.valueOf(0.769f)), new DataModel_yluye("redBlue", Float.valueOf(0.189f)), new DataModel_yluye("greenRed", Float.valueOf(0.349f)), new DataModel_yluye("greenGreen", Float.valueOf(0.686f)), new DataModel_yluye("greenBlue", Float.valueOf(0.168f)), new DataModel_yluye("blueRed", Float.valueOf(0.272f)), new DataModel_yluye("blueGreen", Float.valueOf(0.534f)), new DataModel_yluye("blueBlue", Float.valueOf(0.131f)))), new uhcXuDzt0("mono_luma", "Mono (Luma)", P70L5.VIhQS3(new DataModel_yluye("monochrome", valueOf2), new DataModel_yluye("redRed", Float.valueOf(0.2126f)), new DataModel_yluye("redGreen", Float.valueOf(0.7152f)), new DataModel_yluye("redBlue", Float.valueOf(0.0722f)))), new uhcXuDzt0("infrared_mono", "Infrared Mono", P70L5.VIhQS3(new DataModel_yluye("monochrome", valueOf2), new DataModel_yluye("redRed", Float.valueOf(-0.7f)), new DataModel_yluye("redGreen", Float.valueOf(2.0f)), new DataModel_yluye("redBlue", Float.valueOf(-0.3f)))), new uhcXuDzt0("warm", "Warm", P70L5.VIhQS3(new DataModel_yluye("redRed", Float.valueOf(1.1f)), new DataModel_yluye("greenGreen", Float.valueOf(1.02f)), new DataModel_yluye("blueBlue", Float.valueOf(0.86f)), new DataModel_yluye("preserveLuminosity", valueOf2))));
        f6rOkeW = new ObpsH("channel_mixer", "Channel Mixer", "Warna", w1oFEcp8, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("redRed", valueOf), new DataModel_yluye("redBlue", valueOf2), new DataModel_yluye("blueRed", valueOf2), new DataModel_yluye("blueBlue", valueOf)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
