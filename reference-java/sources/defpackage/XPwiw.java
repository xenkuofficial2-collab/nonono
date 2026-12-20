package defpackage;

/* loaded from: classes.dex */
public final class XPwiw {
    public final boolean ezDzCv6;
    public final boolean f6rOkeW;
    public final boolean ul9uLJUM;
    public final boolean whjgU;

    public XPwiw(boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4) {
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
        this.ezDzCv6 = z3;
        this.ul9uLJUM = Ads_z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPwiw)) {
            return false;
        }
        XPwiw xPwiw = (XPwiw) obj;
        return this.f6rOkeW == xPwiw.f6rOkeW && this.whjgU == xPwiw.whjgU && this.ezDzCv6 == xPwiw.ezDzCv6 && this.ul9uLJUM == xPwiw.ul9uLJUM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean Ads_z = this.f6rOkeW;
        int i = Ads_z;
        if (Ads_z != 0) {
            i = 1;
        }
        int i2 = i * 31;
        boolean z2 = this.whjgU;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.ezDzCv6;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean Ads_z4 = this.ul9uLJUM;
        return i6 + (Ads_z4 ? 1 : Ads_z4 ? 1 : 0);
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.f6rOkeW + ", isValidated=" + this.whjgU + ", isMetered=" + this.ezDzCv6 + ", isNotRoaming=" + this.ul9uLJUM + ')';
    }
}
