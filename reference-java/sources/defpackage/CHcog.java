package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class CHcog extends BR5hKZl9 {
    public final boolean f6rOkeW;
    public final List whjgU;

    public CHcog(List list, boolean Ads_z) {
        list.getClass();
        this.f6rOkeW = Ads_z;
        this.whjgU = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CHcog)) {
            return false;
        }
        CHcog cHcog = (CHcog) obj;
        return this.f6rOkeW == cHcog.f6rOkeW && EffectDef_kpF3wsvz.efpUr(this.whjgU, cHcog.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (Boolean.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        return "Adjustment(affectsAllBelow=" + this.f6rOkeW + ", targetLayerIds=" + this.whjgU + ")";
    }

    public /* synthetic */ CHcog(int i) {
        this(iSrlW8ZYG.ADIKda, true);
    }
}
