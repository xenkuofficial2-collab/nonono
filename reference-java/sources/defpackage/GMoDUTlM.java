package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class GMoDUTlM extends bJD8g implements n6fEPxr, RandomAccess {
    public final List AAWjF6fH;

    static {
        new GMoDUTlM();
    }

    public GMoDUTlM() {
        super(false);
        this.AAWjF6fH = Collections.EMPTY_LIST;
    }

    @Override // defpackage.n6fEPxr
    public final n6fEPxr AAWjF6fH() {
        return this.ADIKda ? new H0tdUpm(this) : this;
    }

    @Override // defpackage.n6fEPxr
    public final void ADIKda(OHcOk oHcOk) {
        l844Z();
        this.AAWjF6fH.add(oHcOk);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ySi0j
    public final ySi0j HFMOOd6dn(int i) {
        List list = this.AAWjF6fH;
        if (i < list.size()) {
            Analytics_hLre3N.whjgU();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new GMoDUTlM(arrayList);
    }

    @Override // defpackage.n6fEPxr
    public final Object QVd7WzeM(int i) {
        return this.AAWjF6fH.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        l844Z();
        this.AAWjF6fH.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        l844Z();
        if (collection instanceof n6fEPxr) {
            collection = ((n6fEPxr) collection).ul9uLJUM();
        }
        boolean addAll = this.AAWjF6fH.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l844Z();
        this.AAWjF6fH.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.AAWjF6fH;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof OHcOk) {
            OHcOk oHcOk = (OHcOk) obj;
            String rGxYDgGQl = oHcOk.rGxYDgGQl();
            if (oHcOk.wZgCypW()) {
                list.set(i, rGxYDgGQl);
            }
            return rGxYDgGQl;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, piv5era.f6rOkeW);
        if (eGC1Ws.f6rOkeW.wZgCypW(bArr, 0, bArr.length)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        l844Z();
        Object remove = this.AAWjF6fH.remove(i);
        ((AbstractList) this).modCount++;
        return remove instanceof String ? (String) remove : remove instanceof OHcOk ? ((OHcOk) remove).rGxYDgGQl() : new String((byte[]) remove, piv5era.f6rOkeW);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        l844Z();
        Object obj2 = this.AAWjF6fH.set(i, (String) obj);
        return obj2 instanceof String ? (String) obj2 : obj2 instanceof OHcOk ? ((OHcOk) obj2).rGxYDgGQl() : new String((byte[]) obj2, piv5era.f6rOkeW);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.AAWjF6fH.size();
    }

    @Override // defpackage.n6fEPxr
    public final List ul9uLJUM() {
        return Collections.unmodifiableList(this.AAWjF6fH);
    }

    public GMoDUTlM(ArrayList arrayList) {
        super(true);
        this.AAWjF6fH = arrayList;
    }

    public GMoDUTlM(int i) {
        this(new ArrayList(i));
    }

    @Override // defpackage.bJD8g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.AAWjF6fH.size(), collection);
    }
}
