package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class EzFBPg6OV implements MetAxW {
    public final boolean ezDzCv6;
    public final long f6rOkeW;
    public final j52 ul9uLJUM;
    public final long whjgU;

    public EzFBPg6OV(long j, long j2, boolean Ads_z, j52 j52Var) {
        boolean z2 = true;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        }
        PoseTrack_ATPsxy9L.IexGxNR(z2);
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = j52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EzFBPg6OV.class == obj.getClass()) {
            EzFBPg6OV ezFBPg6OV = (EzFBPg6OV) obj;
            if (this.f6rOkeW == ezFBPg6OV.f6rOkeW && this.whjgU == ezFBPg6OV.whjgU && this.ezDzCv6 == ezFBPg6OV.ezDzCv6 && Objects.equals(this.ul9uLJUM, ezFBPg6OV.ul9uLJUM)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.whjgU) + ((Long.hashCode(this.f6rOkeW) + 527) * 31);
        j52 j52Var = this.ul9uLJUM;
        return x81uH1X.u7AVZt5(hashCode * 31, this.ezDzCv6 ? 1 : 0, 31, j52Var != null ? j52Var.hashCode() : 0);
    }

    public final String toString() {
        String sb;
        long j = this.f6rOkeW;
        Object valueOf = j == -9223372036854775807L ? "UNSET" : Long.valueOf(j);
        long j2 = this.whjgU;
        String obj = valueOf.toString();
        if (j2 == -9223372036854775807L) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 12);
            sb2.append(", endTimeMs=");
            sb2.append(j2);
            sb = sb2.toString();
        }
        j52 j52Var = this.ul9uLJUM;
        String concat = j52Var == null ? "" : ", title=".concat(j52Var.toString());
        String str = true == this.ezDzCv6 ? ", hidden" : "";
        StringBuilder sb3 = new StringBuilder(str.length() + sb.length() + obj.length() + 21 + concat.length());
        x81uH1X.O6GpiiET(sb3, "Chapter: startTimeMs=", obj, sb, str);
        sb3.append(concat);
        return sb3.toString();
    }
}
