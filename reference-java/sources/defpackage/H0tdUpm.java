package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class H0tdUpm extends AbstractList implements n6fEPxr, RandomAccess {
    public final GMoDUTlM ADIKda;

    public H0tdUpm(GMoDUTlM gMoDUTlM) {
        this.ADIKda = gMoDUTlM;
    }

    @Override // defpackage.n6fEPxr
    public final n6fEPxr AAWjF6fH() {
        return this;
    }

    @Override // defpackage.n6fEPxr
    public final void ADIKda(OHcOk oHcOk) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.n6fEPxr
    public final Object QVd7WzeM(int i) {
        return this.ADIKda.AAWjF6fH.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.ADIKda.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        JbLRxUy jbLRxUy = new JbLRxUy();
        jbLRxUy.ADIKda = this.ADIKda.iterator();
        return jbLRxUy;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        N51sg n51sg = new N51sg();
        n51sg.ADIKda = this.ADIKda.listIterator(i);
        return n51sg;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ADIKda.AAWjF6fH.size();
    }

    @Override // defpackage.n6fEPxr
    public final List ul9uLJUM() {
        return Collections.unmodifiableList(this.ADIKda.AAWjF6fH);
    }
}
