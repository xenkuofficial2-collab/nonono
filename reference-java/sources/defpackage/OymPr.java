package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class OymPr extends aPndiDPVp implements Da39ps, Serializable {
    public final Enum[] ADIKda;

    public OymPr(Enum[] enumArr) {
        enumArr.getClass();
        this.ADIKda = enumArr;
    }

    @Override // defpackage.q9MYrp, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) vgE25n5N.K54fJgGL(r3.ordinal(), this.ADIKda)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.ADIKda;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", length));
        return null;
    }

    @Override // defpackage.aPndiDPVp, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) vgE25n5N.K54fJgGL(ordinal, this.ADIKda)) == r3) {
            return ordinal;
        }
        return -1;
    }

    @Override // defpackage.q9MYrp
    public final int l844Z() {
        return this.ADIKda.length;
    }

    @Override // defpackage.aPndiDPVp, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) vgE25n5N.K54fJgGL(ordinal, this.ADIKda)) == r3) {
            return ordinal;
        }
        return -1;
    }
}
