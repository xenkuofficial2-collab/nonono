package defpackage;

/* loaded from: classes2.dex */
public final class c4z6B6DGJ {
    public final int f6rOkeW;
    public final long whjgU;

    public c4z6B6DGJ(int i, long j) {
        if (i == 0) {
            Analytics_hLre3N.HFMOOd6dn("Null status");
            throw null;
        }
        this.f6rOkeW = i;
        this.whjgU = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c4z6B6DGJ)) {
            return false;
        }
        c4z6B6DGJ c4z6b6dgj = (c4z6B6DGJ) obj;
        return v9PYFr2V.f6rOkeW(this.f6rOkeW, c4z6b6dgj.f6rOkeW) && this.whjgU == c4z6b6dgj.whjgU;
    }

    public final int hashCode() {
        int YjE2wtb2 = (v9PYFr2V.YjE2wtb2(this.f6rOkeW) ^ 1000003) * 1000003;
        long j = this.whjgU;
        return ((int) ((j >>> 32) ^ j)) ^ YjE2wtb2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.f6rOkeW;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return x81uH1X.ADIKda(this.whjgU, "}", sb);
    }
}
