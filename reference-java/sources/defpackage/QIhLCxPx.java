package defpackage;

/* loaded from: classes.dex */
public final class QIhLCxPx extends Dr4CJZP {
    public float ezDzCv6;
    public float f6rOkeW;
    public float whjgU;

    public QIhLCxPx(float f, float f2, float f3) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof QIhLCxPx)) {
            return false;
        }
        QIhLCxPx qIhLCxPx = (QIhLCxPx) obj;
        return qIhLCxPx.f6rOkeW == this.f6rOkeW && qIhLCxPx.whjgU == this.whjgU && qIhLCxPx.ezDzCv6 == this.ezDzCv6;
    }

    @Override // defpackage.Dr4CJZP
    public final Dr4CJZP ezDzCv6() {
        return new QIhLCxPx(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    }

    @Override // defpackage.Dr4CJZP
    public final float f6rOkeW(int i) {
        return i != 0 ? i != 1 ? i != 2 ? TimelineKeyframeEngine.ezDzCv6 : this.ezDzCv6 : this.whjgU : this.f6rOkeW;
    }

    public final int hashCode() {
        return Float.hashCode(this.ezDzCv6) + lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31);
    }

    @Override // defpackage.Dr4CJZP
    public final void l844Z(float f, int i) {
        if (i == 0) {
            this.f6rOkeW = f;
        } else if (i == 1) {
            this.whjgU = f;
        } else {
            if (i != 2) {
                return;
            }
            this.ezDzCv6 = f;
        }
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f6rOkeW + ", v2 = " + this.whjgU + ", v3 = " + this.ezDzCv6;
    }

    @Override // defpackage.Dr4CJZP
    public final void ul9uLJUM() {
        this.f6rOkeW = TimelineKeyframeEngine.ezDzCv6;
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
        this.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.Dr4CJZP
    public final int whjgU() {
        return 3;
    }
}
