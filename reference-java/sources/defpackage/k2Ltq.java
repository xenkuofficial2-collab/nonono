package defpackage;

/* loaded from: classes.dex */
public final class k2Ltq {
    public final float f6rOkeW;
    public final float whjgU;

    public k2Ltq(float f, float f2) {
        this.f6rOkeW = f;
        this.whjgU = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2Ltq)) {
            return false;
        }
        k2Ltq k2ltq = (k2Ltq) obj;
        return Float.compare(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) == 0 && Float.compare(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) == 0 && Float.compare(this.f6rOkeW, k2ltq.f6rOkeW) == 0 && Float.compare(this.whjgU, k2ltq.whjgU) == 0;
    }

    public final float f6rOkeW() {
        return this.whjgU - TimelineKeyframeEngine.ezDzCv6;
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU) + lwH0w.whjgU(this.f6rOkeW, lwH0w.whjgU(TimelineKeyframeEngine.ezDzCv6, Float.hashCode(TimelineKeyframeEngine.ezDzCv6) * 31, 31), 31);
    }

    public final String toString() {
        return "LayerBounds(left=0.0, top=0.0, right=" + this.f6rOkeW + ", bottom=" + this.whjgU + ")";
    }

    public final float whjgU() {
        return this.f6rOkeW - TimelineKeyframeEngine.ezDzCv6;
    }
}
