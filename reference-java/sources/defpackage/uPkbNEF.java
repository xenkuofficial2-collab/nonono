package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class uPkbNEF extends BR5hKZl9 {
    public final PoseTrack_gUo9vfan f6rOkeW;
    public final List whjgU;

    public uPkbNEF(PoseTrack_gUo9vfan guo9vfan) {
        this.f6rOkeW = guo9vfan;
        this.whjgU = iSrlW8ZYG.ADIKda;
    }

    public static uPkbNEF f6rOkeW(uPkbNEF upkbnef, PoseTrack_gUo9vfan guo9vfan, List list, int i) {
        if ((i & 1) != 0) {
            guo9vfan = upkbnef.f6rOkeW;
        }
        if ((i & 2) != 0) {
            list = upkbnef.whjgU;
        }
        upkbnef.getClass();
        guo9vfan.getClass();
        list.getClass();
        return new uPkbNEF(guo9vfan, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uPkbNEF)) {
            return false;
        }
        uPkbNEF upkbnef = (uPkbNEF) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, upkbnef.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, upkbnef.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "Model3D(asset=" + this.f6rOkeW + ", textAnimators=" + this.whjgU + ")";
    }

    public final PoseTrack_gUo9vfan whjgU() {
        return this.f6rOkeW;
    }

    public uPkbNEF(PoseTrack_gUo9vfan guo9vfan, List list) {
        this.f6rOkeW = guo9vfan;
        this.whjgU = list;
    }
}
