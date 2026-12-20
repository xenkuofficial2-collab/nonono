package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class DataModel_yluye implements Serializable {
    public final Object AAWjF6fH;
    public final Object ADIKda;

    public DataModel_yluye(Object obj, Object obj2) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataModel_yluye)) {
            return false;
        }
        DataModel_yluye yluyeVar = (DataModel_yluye) obj;
        return EffectDef_kpF3wsvz.efpUr(this.ADIKda, yluyeVar.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, yluyeVar.AAWjF6fH);
    }

    public final Object ezDzCv6() {
        return this.ADIKda;
    }

    public final Object f6rOkeW() {
        return this.ADIKda;
    }

    public final int hashCode() {
        Object obj = this.ADIKda;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.AAWjF6fH;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.ADIKda + ", " + this.AAWjF6fH + ')';
    }

    public final Object ul9uLJUM() {
        return this.AAWjF6fH;
    }

    public final Object whjgU() {
        return this.AAWjF6fH;
    }
}
