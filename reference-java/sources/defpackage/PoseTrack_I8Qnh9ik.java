package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class PoseTrack_I8Qnh9ik {
    public final Map ADIKda;
    public final Map HFMOOd6dn;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final List pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    public PoseTrack_I8Qnh9ik(float f, float f2, float f3, float f4, float f5, float f6, Map map, List list, Map map2) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = map;
        this.pCMOplmOO = list;
        this.ADIKda = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_I8Qnh9ik)) {
            return false;
        }
        PoseTrack_I8Qnh9ik i8Qnh9ik = (PoseTrack_I8Qnh9ik) obj;
        return Float.compare(this.f6rOkeW, i8Qnh9ik.f6rOkeW) == 0 && Float.compare(this.whjgU, i8Qnh9ik.whjgU) == 0 && Float.compare(this.ezDzCv6, i8Qnh9ik.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, i8Qnh9ik.ul9uLJUM) == 0 && Float.compare(this.l844Z, i8Qnh9ik.l844Z) == 0 && Float.compare(this.UgSSdblux, i8Qnh9ik.UgSSdblux) == 0 && this.HFMOOd6dn.equals(i8Qnh9ik.HFMOOd6dn) && this.pCMOplmOO.equals(i8Qnh9ik.pCMOplmOO) && this.ADIKda.equals(i8Qnh9ik.ADIKda);
    }

    public final int hashCode() {
        return this.ADIKda.hashCode() + x81uH1X.l844Z(cJndfciT.LyrUgTu(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31), 31), this.pCMOplmOO, 31);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "RigPose(positionX=", ", positionY=", ", rotation=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.ezDzCv6, ", scaleX=", this.ul9uLJUM, ", scaleY=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.l844Z, ", opacity=", this.UgSSdblux, ", pins=");
        LjzdkTaiR.append(this.HFMOOd6dn);
        LjzdkTaiR.append(", warp=");
        LjzdkTaiR.append(this.pCMOplmOO);
        LjzdkTaiR.append(", fx=");
        LjzdkTaiR.append(this.ADIKda);
        LjzdkTaiR.append(")");
        return LjzdkTaiR.toString();
    }
}
