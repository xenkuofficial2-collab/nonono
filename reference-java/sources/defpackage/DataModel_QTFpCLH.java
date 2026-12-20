package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class DataModel_QTFpCLH implements Serializable {
    public final Throwable ADIKda;

    public DataModel_QTFpCLH(Throwable th) {
        th.getClass();
        this.ADIKda = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DataModel_QTFpCLH) {
            return EffectDef_kpF3wsvz.efpUr(this.ADIKda, ((DataModel_QTFpCLH) obj).ADIKda);
        }
        return false;
    }

    public final int hashCode() {
        return this.ADIKda.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.ADIKda + ')';
    }
}
