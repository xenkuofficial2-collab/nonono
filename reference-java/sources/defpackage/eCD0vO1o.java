package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class eCD0vO1o {
    public final List f6rOkeW;
    public final List whjgU;

    public eCD0vO1o(List list, List list2) {
        this.f6rOkeW = list;
        this.whjgU = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public static eCD0vO1o f6rOkeW(eCD0vO1o ecd0vo1o, ArrayList arrayList, ArrayList arrayList2, int i) {
        ArrayList arrayList3 = arrayList;
        if ((i & 1) != 0) {
            arrayList3 = ecd0vo1o.f6rOkeW;
        }
        ArrayList arrayList4 = arrayList2;
        if ((i & 2) != 0) {
            arrayList4 = ecd0vo1o.whjgU;
        }
        ecd0vo1o.getClass();
        arrayList3.getClass();
        arrayList4.getClass();
        return new eCD0vO1o(arrayList3, arrayList4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eCD0vO1o)) {
            return false;
        }
        eCD0vO1o ecd0vo1o = (eCD0vO1o) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ecd0vo1o.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, ecd0vo1o.whjgU);
    }

    public final fGWhN ezDzCv6(String str) {
        Object obj;
        str.getClass();
        Iterator it = this.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((fGWhN) obj).f6rOkeW, str)) {
                break;
            }
        }
        return (fGWhN) obj;
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "LayerRig(params=" + this.f6rOkeW + ", pads=" + this.whjgU + ")";
    }

    public final List whjgU() {
        return this.f6rOkeW;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ eCD0vO1o() {
        this(r0, r0);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
    }
}
