package defpackage;

/* loaded from: classes.dex */
public final class rZ08VwV84 {
    public final PoseTrack_gUo9vfan f6rOkeW;
    public final Float whjgU;

    public rZ08VwV84(PoseTrack_gUo9vfan guo9vfan, Float f) {
        guo9vfan.getClass();
        this.f6rOkeW = guo9vfan;
        this.whjgU = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rZ08VwV84)) {
            return false;
        }
        rZ08VwV84 rz08vwv84 = (rZ08VwV84) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, rz08vwv84.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, rz08vwv84.whjgU);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        Float f = this.whjgU;
        return hashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        return "RigHeadRequest(asset=" + this.f6rOkeW + ", seconds=" + this.whjgU + ")";
    }
}
