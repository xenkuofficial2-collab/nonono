package defpackage;

/* loaded from: classes.dex */
public final class PoseTrack_Wceabcfl {
    public final Timeline_CIEeezFy f6rOkeW;
    public final Timeline_CIEeezFy whjgU;

    public PoseTrack_Wceabcfl(Timeline_CIEeezFy cIEeezFy, Timeline_CIEeezFy cIEeezFy2) {
        cIEeezFy2.getClass();
        this.f6rOkeW = cIEeezFy;
        this.whjgU = cIEeezFy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_Wceabcfl)) {
            return false;
        }
        PoseTrack_Wceabcfl wceabcfl = (PoseTrack_Wceabcfl) obj;
        return this.f6rOkeW.equals(wceabcfl.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, wceabcfl.whjgU);
    }

    public final boolean f6rOkeW() {
        return !this.f6rOkeW.equals(this.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "ModelPoseChange(before=" + this.f6rOkeW + ", after=" + this.whjgU + ")";
    }
}
