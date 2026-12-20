package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class bt extends ip {
    public final transient fu ETXmI;
    public final transient qt yzolvGg;

    public bt(fu fuVar, qt qtVar) {
        this.ETXmI = fuVar;
        this.yzolvGg = qtVar;
    }

    @Override // defpackage.ip, defpackage.DataModel_dk
    public final km ETXmI() {
        return this.yzolvGg;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.ETXmI.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.yzolvGg.listIterator(0);
    }

    @Override // defpackage.DataModel_dk
    public final int l844Z(Object[] objArr) {
        return this.yzolvGg.l844Z(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.ETXmI.LyrUgTu;
    }
}
