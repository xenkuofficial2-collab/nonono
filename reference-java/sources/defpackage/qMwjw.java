package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class qMwjw {
    public static final ObpsH f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("reorient_sphere_360");
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new uPO8W("yaw", "Yaw", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Rotation", null, 0, false, null, true, null, null, 28512), new uPO8W("pitch", "Pitch", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Rotation", null, 0, false, null, false, null, null, 32608), new uPO8W("roll", "Roll", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Rotation", null, 0, false, null, false, null, null, 32608), new uPO8W("seamBlend", "Seam Blend", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 20.0f, 10.0f, null, "Seam", null, 1, false, null, false, null, null, 32064), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Seam", null, 1, false, null, false, null, null, 32064));
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new uhcXuDzt0("turn_half", "Turn Around", v9PYFr2V.rj2oTU("yaw", 180.0f)), new uhcXuDzt0("level_tilt", "Level a 10° Tilt", v9PYFr2V.rj2oTU("roll", 10.0f)), new uhcXuDzt0("melt_seam", "Melt the Seam", v9PYFr2V.rj2oTU("seamBlend", 3.0f)));
        f6rOkeW = new ObpsH("reorient_sphere_360", "360 Reorient Sphere", "Distorsi", w1oFEcp8, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.0625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), null, P70L5.VIhQS3(new DataModel_yluye("pitch", Float.valueOf(35.0f)), new DataModel_yluye("roll", Float.valueOf(20.0f))), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, w1oFEcp82, null, null, 0, f6rOkeW2, null, null, 125566752);
    }
}
