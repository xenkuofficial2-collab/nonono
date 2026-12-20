package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ov extends ip {
    public final transient Object ETXmI;

    public ov(Object obj) {
        this.ETXmI = obj;
    }

    @Override // defpackage.ip, defpackage.DataModel_dk
    public final km ETXmI() {
        Object[] objArr = {this.ETXmI};
        for (int i = 0; i < 1; i++) {
            rk rkVar = km.AAWjF6fH;
            if (objArr[i] == null) {
                Analytics_hLre3N.HFMOOd6dn(lwH0w.pCMOplmOO(i, "at index "));
                return null;
            }
        }
        return km.K9OlLG(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.ETXmI.equals(obj);
    }

    @Override // defpackage.ip, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.ETXmI.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new nq(this.ETXmI);
    }

    @Override // defpackage.DataModel_dk
    public final int l844Z(Object[] objArr) {
        objArr[0] = this.ETXmI;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return H6OWkXZ5h.VqSO4Lt("[", this.ETXmI.toString(), "]");
    }
}
