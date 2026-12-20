package defpackage;

/* loaded from: classes2.dex */
public final class Analytics_tpxJK {
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String whjgU;

    public Analytics_tpxJK(String str, String str2, String str3) {
        if (str == null) {
            Analytics_hLre3N.HFMOOd6dn("Null crashlyticsInstallId");
            throw null;
        }
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Analytics_tpxJK) {
            Analytics_tpxJK tpxjk = (Analytics_tpxJK) obj;
            if (this.f6rOkeW.equals(tpxjk.f6rOkeW)) {
                String str = tpxjk.whjgU;
                String str2 = this.whjgU;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = tpxjk.ezDzCv6;
                    String str4 = this.ezDzCv6;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f6rOkeW.hashCode() ^ 1000003) * 1000003;
        String str = this.whjgU;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.ezDzCv6;
        return hashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb.append(this.f6rOkeW);
        sb.append(", firebaseInstallationId=");
        sb.append(this.whjgU);
        sb.append(", firebaseAuthenticationToken=");
        return H6OWkXZ5h.rGxYDgGQl(this.ezDzCv6, "}", sb);
    }
}
