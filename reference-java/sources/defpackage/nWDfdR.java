package defpackage;

/* loaded from: classes.dex */
public final class nWDfdR {
    public final long ezDzCv6;
    public final float f6rOkeW;
    public final yLL1s ul9uLJUM;
    public final long whjgU;

    public nWDfdR(float f, float f2, long j, long j2, float f3, float f4) {
        yLL1s yll1s;
        this.f6rOkeW = f;
        this.whjgU = j;
        this.ezDzCv6 = j2;
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6 || j <= 0 || f4 <= f3 || f4 <= TimelineKeyframeEngine.ezDzCv6 || f3 >= f) {
            yll1s = yLL1s.ETXmI;
        } else {
            yll1s = EffectDef_p54LN8d.rinpGNjq6((int) Math.floor((f3 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f3) / f2), (int) Math.ceil((f4 <= f ? f4 : f) / f2));
        }
        this.ul9uLJUM = yll1s;
    }
}
