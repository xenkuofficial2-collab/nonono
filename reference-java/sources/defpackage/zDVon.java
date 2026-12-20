package defpackage;

/* loaded from: classes.dex */
public final class zDVon {
    public final oOwmwT f6rOkeW;
    public final boolean whjgU;

    public zDVon(oOwmwT oowmwt, boolean Ads_z) {
        this.f6rOkeW = oowmwt;
        this.whjgU = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zDVon) {
            zDVon zdvon = (zDVon) obj;
            if (zdvon.f6rOkeW.equals(this.f6rOkeW) && zdvon.whjgU == this.whjgU) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.whjgU).hashCode() ^ ((this.f6rOkeW.hashCode() ^ 1000003) * 1000003);
    }
}
