package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class hQ1Woe {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Perspective", "Fish-Eye (equidistant)", "Little Planet (stereographic down)", "Tunnel (stereographic Ads_up)");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Layer", "Frame");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("viewer_360");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(new uPO8W("pan", "Pan", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Camera", null, 0, false, null, true, null, null, 28512), new uPO8W("tilt", "Tilt", TimelineKeyframeEngine.ezDzCv6, -90.0f, 90.0f, TimelineKeyframeEngine.ezDzCv6, null, "Camera", null, 0, false, null, false, null, null, 32608), new uPO8W("roll", "Roll", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Camera", null, 0, false, null, false, null, null, 32608), new uPO8W("fov", "Field Ads_of View", 90.0f, 10.0f, 170.0f, TimelineKeyframeEngine.ezDzCv6, null, "Camera", null, 0, false, null, false, null, null, 32608), Graphics_eUIIUBuip.qLct9R1Ik(0, "projection", "Projection", "View", w1oFEcp8), Graphics_eUIIUBuip.qLct9R1Ik(0, "aspectFrom", "View Area", "View", w1oFEcp82), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "View", null, 1, false, null, false, null, null, 32064));
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("look_around", "Look Around", P70L5.VIhQS3(new DataModel_yluye("fov", Float.valueOf(90.0f)), new DataModel_yluye("tilt", Float.valueOf(5.0f))));
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("wide_angle", "Wide Angle", P70L5.VIhQS3(new DataModel_yluye("projection", Float.valueOf(1.0f)), new DataModel_yluye("fov", Float.valueOf(160.0f))));
        Float valueOf = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar = new DataModel_yluye("projection", valueOf);
        Float valueOf2 = Float.valueOf(150.0f);
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, new uhcXuDzt0("little_planet", "Little Planet", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("fov", valueOf2))), new uhcXuDzt0("tunnel_view", "Tunnel View", P70L5.VIhQS3(new DataModel_yluye("projection", Float.valueOf(3.0f)), new DataModel_yluye("fov", valueOf2))));
        f6rOkeW = new ObpsH("viewer_360", "360 Viewer", "Distorsi", w1oFEcp83, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.0625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), null, P70L5.VIhQS3(new DataModel_yluye("projection", valueOf), new DataModel_yluye("fov", valueOf2)), null, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new JXCpp(12), 8), null, null, null, null, null, null, null, w1oFEcp84, null, null, 0, f6rOkeW2, null, null, 125565856);
    }
}
