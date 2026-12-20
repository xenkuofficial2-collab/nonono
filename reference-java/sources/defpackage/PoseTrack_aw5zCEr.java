package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_aw5zCEr {
    public final PoseTrack_p9iBoa4Xc ezDzCv6;
    public final iE1Yf3yp f6rOkeW;
    public final Set l844Z;
    public final String ul9uLJUM;
    public final Integer whjgU;

    public PoseTrack_aw5zCEr(iE1Yf3yp ie1yf3yp, Integer num, PoseTrack_p9iBoa4Xc p9iboa4xc, String str, Set set) {
        p9iboa4xc.getClass();
        this.f6rOkeW = ie1yf3yp;
        this.whjgU = num;
        this.ezDzCv6 = p9iboa4xc;
        this.ul9uLJUM = str;
        this.l844Z = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_aw5zCEr)) {
            return false;
        }
        PoseTrack_aw5zCEr aw5zcer = (PoseTrack_aw5zCEr) obj;
        return this.f6rOkeW.equals(aw5zcer.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, aw5zcer.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, aw5zcer.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, aw5zcer.ul9uLJUM) && this.l844Z.equals(aw5zcer.l844Z);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        Integer num = this.whjgU;
        int hashCode2 = (this.ezDzCv6.hashCode() + ((hashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str = this.ul9uLJUM;
        return this.l844Z.hashCode() + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Key(source=" + this.f6rOkeW + ", clip=" + this.whjgU + ", pose=" + this.ezDzCv6 + ", rig=" + this.ul9uLJUM + ", edited=" + this.l844Z + ")";
    }
}
