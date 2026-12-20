package defpackage;

/* loaded from: classes.dex */
public final class lWC9Aq {
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final boolean ul9uLJUM;
    public final float whjgU;

    public lWC9Aq(float f, float f2, float f3, float f4, boolean Ads_z) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = Ads_z;
        this.l844Z = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lWC9Aq)) {
            return false;
        }
        lWC9Aq lwc9aq = (lWC9Aq) obj;
        return Float.compare(this.f6rOkeW, lwc9aq.f6rOkeW) == 0 && Float.compare(this.whjgU, lwc9aq.whjgU) == 0 && Float.compare(this.ezDzCv6, lwc9aq.ezDzCv6) == 0 && this.ul9uLJUM == lwc9aq.ul9uLJUM && Float.compare(this.l844Z, lwc9aq.l844Z) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.l844Z) + cJndfciT.yzolvGg(lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31, this.ul9uLJUM);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "Event(value=", ", signed=", ", random=");
        LjzdkTaiR.append(this.ezDzCv6);
        LjzdkTaiR.append(", on=");
        LjzdkTaiR.append(this.ul9uLJUM);
        LjzdkTaiR.append(", envelope=");
        return H6OWkXZ5h.v1apS(LjzdkTaiR, this.l844Z, ")");
    }

    public /* synthetic */ lWC9Aq() {
        this(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false);
    }
}
