package defpackage;

/* loaded from: classes.dex */
public final class Ads_BbVaFAT7z {
    public final boolean f6rOkeW;

    public Ads_BbVaFAT7z(boolean Ads_z) {
        this.f6rOkeW = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Ads_BbVaFAT7z) && this.f6rOkeW == ((Ads_BbVaFAT7z) obj).f6rOkeW;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6rOkeW) + 1169068184;
    }

    public final String toString() {
        return "GetTopicsRequest: adsSdkName=com.google.android.gms.ads, shouldRecordObservation=" + this.f6rOkeW;
    }
}
