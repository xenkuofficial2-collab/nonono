package defpackage;

/* loaded from: classes.dex */
public final class YWZ9qI extends Dr4CJZP {
    public float f6rOkeW;

    public YWZ9qI(float f) {
        this.f6rOkeW = f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof YWZ9qI) && ((YWZ9qI) obj).f6rOkeW == this.f6rOkeW;
    }

    @Override // defpackage.Dr4CJZP
    public final Dr4CJZP ezDzCv6() {
        return new YWZ9qI(TimelineKeyframeEngine.ezDzCv6);
    }

    @Override // defpackage.Dr4CJZP
    public final float f6rOkeW(int i) {
        return i == 0 ? this.f6rOkeW : TimelineKeyframeEngine.ezDzCv6;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6rOkeW);
    }

    @Override // defpackage.Dr4CJZP
    public final void l844Z(float f, int i) {
        if (i == 0) {
            this.f6rOkeW = f;
        }
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f6rOkeW;
    }

    @Override // defpackage.Dr4CJZP
    public final void ul9uLJUM() {
        this.f6rOkeW = TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.Dr4CJZP
    public final int whjgU() {
        return 1;
    }
}
