package defpackage;

/* loaded from: classes2.dex */
public final class fQUmA {
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final long whjgU;

    public fQUmA(int i, long j, String str) {
        this.f6rOkeW = str;
        this.whjgU = j;
        this.ezDzCv6 = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fQUmA)) {
            return false;
        }
        fQUmA fquma = (fQUmA) obj;
        String str = fquma.f6rOkeW;
        String str2 = this.f6rOkeW;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.whjgU != fquma.whjgU) {
            return false;
        }
        int i = fquma.ezDzCv6;
        int i2 = this.ezDzCv6;
        return i2 == 0 ? i == 0 : v9PYFr2V.f6rOkeW(i2, i);
    }

    public final int hashCode() {
        String str = this.f6rOkeW;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.whjgU;
        int i = (((hashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        int i2 = this.ezDzCv6;
        return i ^ (i2 != 0 ? v9PYFr2V.YjE2wtb2(i2) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f6rOkeW);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.whjgU);
        sb.append(", responseCode=");
        int i = this.ezDzCv6;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
