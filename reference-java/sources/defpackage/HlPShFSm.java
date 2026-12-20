package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class HlPShFSm extends R22RVSsJi {
    public final transient Object LyrUgTu;

    public HlPShFSm(Object obj) {
        super(0);
        this.LyrUgTu = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.LyrUgTu.equals(obj);
    }

    @Override // defpackage.R22RVSsJi, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.LyrUgTu.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new Vvxl1(this.LyrUgTu);
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final int l844Z(Object[] objArr) {
        objArr[0] = this.LyrUgTu;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return H6OWkXZ5h.VqSO4Lt("[", this.LyrUgTu.toString(), "]");
    }
}
