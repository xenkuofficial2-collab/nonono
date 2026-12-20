package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class TIe1hOChq {
    public final List f6rOkeW;
    public final boolean whjgU;

    public TIe1hOChq(List list) {
        this.f6rOkeW = list;
        this.whjgU = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    public static TIe1hOChq f6rOkeW(TIe1hOChq tIe1hOChq, ArrayList arrayList, boolean Ads_z, int i) {
        ArrayList arrayList2 = arrayList;
        if ((i & 1) != 0) {
            arrayList2 = tIe1hOChq.f6rOkeW;
        }
        if ((i & 2) != 0) {
            Ads_z = tIe1hOChq.whjgU;
        }
        tIe1hOChq.getClass();
        arrayList2.getClass();
        return new TIe1hOChq(arrayList2, Ads_z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TIe1hOChq)) {
            return false;
        }
        TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, tIe1hOChq.f6rOkeW) && this.whjgU == tIe1hOChq.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "PathContour(vertices=" + this.f6rOkeW + ", closed=" + this.whjgU + ")";
    }

    public final int whjgU() {
        List list = this.f6rOkeW;
        if (list.size() < 2) {
            return 0;
        }
        return this.whjgU ? list.size() : list.size() - 1;
    }

    public TIe1hOChq(List list, boolean Ads_z) {
        this.f6rOkeW = list;
        this.whjgU = Ads_z;
    }
}
