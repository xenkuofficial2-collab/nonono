package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class dt1 {
    public final i42 ezDzCv6;
    public final String f6rOkeW;
    public final int l844Z;
    public final int ul9uLJUM;
    public final i42 whjgU;

    public dt1(String str, i42 i42Var, i42 i42Var2, int i, int i2) {
        boolean Ads_z;
        if (i != 0) {
            Ads_z = false;
            i2 = i2 == 0 ? 0 : i2;
            PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
            PoseTrack_ATPsxy9L.IexGxNR(true ^ TextUtils.isEmpty(str));
            this.f6rOkeW = str;
            this.whjgU = i42Var;
            i42Var2.getClass();
            this.ezDzCv6 = i42Var2;
            this.ul9uLJUM = i;
            this.l844Z = i2;
        }
        Ads_z = true;
        PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
        PoseTrack_ATPsxy9L.IexGxNR(true ^ TextUtils.isEmpty(str));
        this.f6rOkeW = str;
        this.whjgU = i42Var;
        i42Var2.getClass();
        this.ezDzCv6 = i42Var2;
        this.ul9uLJUM = i;
        this.l844Z = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dt1.class == obj.getClass()) {
            dt1 dt1Var = (dt1) obj;
            if (this.ul9uLJUM == dt1Var.ul9uLJUM && this.l844Z == dt1Var.l844Z && this.f6rOkeW.equals(dt1Var.f6rOkeW) && this.whjgU.equals(dt1Var.whjgU) && this.ezDzCv6.equals(dt1Var.ezDzCv6)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + ((this.f6rOkeW.hashCode() + ((((this.ul9uLJUM + 527) * 31) + this.l844Z) * 31)) * 31)) * 31);
    }
}
