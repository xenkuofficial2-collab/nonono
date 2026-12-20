package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class aGfEy52Y {
    public final Uri f6rOkeW;
    public final boolean whjgU;

    public aGfEy52Y(boolean Ads_z, Uri uri) {
        this.f6rOkeW = uri;
        this.whjgU = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!aGfEy52Y.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        aGfEy52Y agfey52y = (aGfEy52Y) obj;
        return this.f6rOkeW.equals(agfey52y.f6rOkeW) && this.whjgU == agfey52y.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }
}
