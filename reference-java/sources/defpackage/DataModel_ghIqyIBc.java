package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class DataModel_ghIqyIBc implements Serializable {
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public final Object QVd7WzeM;

    public DataModel_ghIqyIBc(Object obj, Object obj2, Object obj3) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataModel_ghIqyIBc)) {
            return false;
        }
        DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) obj;
        return EffectDef_kpF3wsvz.efpUr(this.ADIKda, ghiqyibc.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, ghiqyibc.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, ghiqyibc.QVd7WzeM);
    }

    public final Object ezDzCv6() {
        return this.QVd7WzeM;
    }

    public final Object f6rOkeW() {
        return this.ADIKda;
    }

    public final int hashCode() {
        Object obj = this.ADIKda;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.AAWjF6fH;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.QVd7WzeM;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.ADIKda + ", " + this.AAWjF6fH + ", " + this.QVd7WzeM + ')';
    }

    public final Object ul9uLJUM() {
        return this.AAWjF6fH;
    }

    public final Object whjgU() {
        return this.AAWjF6fH;
    }
}
