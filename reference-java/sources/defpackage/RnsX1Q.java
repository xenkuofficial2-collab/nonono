package defpackage;

/* loaded from: classes.dex */
public final class RnsX1Q implements LFbKM {
    public final /* synthetic */ R7rNW f6rOkeW;

    public RnsX1Q(R7rNW r7rNW) {
        this.f6rOkeW = r7rNW;
    }

    @Override // defpackage.LFbKM
    public final float f6rOkeW(float f) {
        if (Float.isNaN(f)) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        R7rNW r7rNW = this.f6rOkeW;
        float floatValue = ((Number) r7rNW.f6rOkeW.invoke(Float.valueOf(f))).floatValue();
        r7rNW.l844Z.setValue(Boolean.valueOf(floatValue > TimelineKeyframeEngine.ezDzCv6));
        r7rNW.UgSSdblux.setValue(Boolean.valueOf(floatValue < TimelineKeyframeEngine.ezDzCv6));
        return floatValue;
    }
}
