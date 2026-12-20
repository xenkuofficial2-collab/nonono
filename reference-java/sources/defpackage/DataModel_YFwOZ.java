package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class DataModel_YFwOZ implements Serializable {
    public final Object ADIKda;

    public /* synthetic */ DataModel_YFwOZ(Object obj) {
        this.ADIKda = obj;
    }

    public static final Throwable f6rOkeW(Object obj) {
        if (obj instanceof DataModel_QTFpCLH) {
            return ((DataModel_QTFpCLH) obj).ADIKda;
        }
        return null;
    }

    public static final boolean whjgU(Object obj) {
        return obj instanceof DataModel_QTFpCLH;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DataModel_YFwOZ) {
            return EffectDef_kpF3wsvz.efpUr(this.ADIKda, ((DataModel_YFwOZ) obj).ADIKda);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.ADIKda;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.ADIKda;
        if (obj instanceof DataModel_QTFpCLH) {
            return ((DataModel_QTFpCLH) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
