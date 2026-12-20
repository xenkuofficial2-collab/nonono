package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class FibivntCh {
    public final List f6rOkeW;
    public final List whjgU;

    public FibivntCh(List list, List list2) {
        this.f6rOkeW = list;
        this.whjgU = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    public static FibivntCh f6rOkeW(FibivntCh fibivntCh, ArrayList arrayList, List list, int i) {
        ArrayList arrayList2 = arrayList;
        if ((i & 1) != 0) {
            arrayList2 = fibivntCh.f6rOkeW;
        }
        if ((i & 2) != 0) {
            list = fibivntCh.whjgU;
        }
        fibivntCh.getClass();
        arrayList2.getClass();
        list.getClass();
        return new FibivntCh(arrayList2, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FibivntCh)) {
            return false;
        }
        FibivntCh fibivntCh = (FibivntCh) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, fibivntCh.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, fibivntCh.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "LayerKeyforms(sets=" + this.f6rOkeW + ", shows=" + this.whjgU + ")";
    }

    public final boolean whjgU() {
        return this.f6rOkeW.isEmpty() && this.whjgU.isEmpty();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ FibivntCh() {
        this(r0, r0);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
    }
}
