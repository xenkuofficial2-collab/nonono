package defpackage;

/* loaded from: classes.dex */
public final class nHIu5uD extends Dr4CJZP {
    public float f6rOkeW;
    public float whjgU;

    public nHIu5uD(float f, float f2) {
        this.f6rOkeW = f;
        this.whjgU = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nHIu5uD)) {
            return false;
        }
        nHIu5uD nhiu5ud = (nHIu5uD) obj;
        return nhiu5ud.f6rOkeW == this.f6rOkeW && nhiu5ud.whjgU == this.whjgU;
    }

    @Override // defpackage.Dr4CJZP
    public final Dr4CJZP ezDzCv6() {
        return new nHIu5uD(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    }

    @Override // defpackage.Dr4CJZP
    public final float f6rOkeW(int i) {
        return i != 0 ? i != 1 ? TimelineKeyframeEngine.ezDzCv6 : this.whjgU : this.f6rOkeW;
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU) + (Float.hashCode(this.f6rOkeW) * 31);
    }

    @Override // defpackage.Dr4CJZP
    public final void l844Z(float f, int i) {
        if (i == 0) {
            this.f6rOkeW = f;
        } else {
            if (i != 1) {
                return;
            }
            this.whjgU = f;
        }
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f6rOkeW + ", v2 = " + this.whjgU;
    }

    @Override // defpackage.Dr4CJZP
    public final void ul9uLJUM() {
        this.f6rOkeW = TimelineKeyframeEngine.ezDzCv6;
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.Dr4CJZP
    public final int whjgU() {
        return 2;
    }
}
