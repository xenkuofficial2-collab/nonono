package defpackage;

/* loaded from: classes.dex */
public interface Pis48 {
    public static final oCFP8JDZL f6rOkeW = oCFP8JDZL.f6rOkeW;

    default float f6rOkeW(float f, float f2, float f3) {
        f6rOkeW.getClass();
        float f4 = f2 + f;
        if ((f >= TimelineKeyframeEngine.ezDzCv6 && f4 <= f3) || (f < TimelineKeyframeEngine.ezDzCv6 && f4 > f3)) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float f5 = f4 - f3;
        return Math.abs(f) < Math.abs(f5) ? f : f5;
    }
}
