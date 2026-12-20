package defpackage;

import android.os.IBinder;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class pz {
    public final HashMap ezDzCv6;
    public final String f6rOkeW;
    public final IBinder ul9uLJUM;
    public final String whjgU;

    public pz(String str, String str2, HashMap hashMap, IBinder iBinder) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = hashMap;
        this.ul9uLJUM = iBinder;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pz)) {
            return false;
        }
        pz pzVar = (pz) obj;
        if (!this.f6rOkeW.equals(pzVar.f6rOkeW) || !this.whjgU.equals(pzVar.whjgU) || !this.ezDzCv6.equals(pzVar.ezDzCv6)) {
            return false;
        }
        IBinder iBinder = pzVar.ul9uLJUM;
        IBinder iBinder2 = this.ul9uLJUM;
        return iBinder2 == null ? iBinder == null : iBinder2.equals(iBinder);
    }

    public final int hashCode() {
        int hashCode = ((((this.f6rOkeW.hashCode() ^ 1000003) * 1000003) ^ this.whjgU.hashCode()) * 1000003) ^ this.ezDzCv6.hashCode();
        IBinder iBinder = this.ul9uLJUM;
        return (iBinder == null ? 0 : iBinder.hashCode()) ^ (hashCode * 1000003);
    }

    public final String toString() {
        String obj = this.ezDzCv6.toString();
        String valueOf = String.valueOf(this.ul9uLJUM);
        StringBuilder sb = new StringBuilder("HsdpPrewarmRequest{targetAppPackageName=");
        sb.append(this.f6rOkeW);
        sb.append(", referrer=");
        x81uH1X.O6GpiiET(sb, this.whjgU, ", extraQueryParams=", obj, ", windowToken=");
        return H6OWkXZ5h.rGxYDgGQl(valueOf, "}", sb);
    }
}
