package defpackage;

/* loaded from: classes2.dex */
public final class PoseTrack_p9iBoa4Xc {
    public final Integer f6rOkeW;
    public final float whjgU;

    public PoseTrack_p9iBoa4Xc(Integer num, float f) {
        this.f6rOkeW = num;
        this.whjgU = f;
        if (num != null && num.intValue() < 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (Math.abs(f) > Float.MAX_VALUE || f < TimelineKeyframeEngine.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (num != null || f == TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_p9iBoa4Xc)) {
            return false;
        }
        PoseTrack_p9iBoa4Xc p9iboa4xc = (PoseTrack_p9iBoa4Xc) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, p9iboa4xc.f6rOkeW) && Float.compare(this.whjgU, p9iboa4xc.whjgU) == 0;
    }

    public final int hashCode() {
        Integer num = this.f6rOkeW;
        return Float.hashCode(this.whjgU) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "ModelBakePose(animationIndex=" + this.f6rOkeW + ", timeSeconds=" + this.whjgU + ")";
    }

    public /* synthetic */ PoseTrack_p9iBoa4Xc() {
        this(null, TimelineKeyframeEngine.ezDzCv6);
    }
}
