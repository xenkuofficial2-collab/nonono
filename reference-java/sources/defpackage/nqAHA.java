package defpackage;

import java.Ads_io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class nqAHA extends N5T89 implements RandomAccess, Serializable {
    public final int AAWjF6fH;
    public Object[] ADIKda;
    public final nqAHA ETXmI;
    public int QVd7WzeM;
    public final keVpa yzolvGg;

    public nqAHA(Object[] objArr, int i, int i2, nqAHA nqaha, keVpa kevpa) {
        int i3;
        objArr.getClass();
        kevpa.getClass();
        this.ADIKda = objArr;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = nqaha;
        this.yzolvGg = kevpa;
        i3 = ((AbstractList) kevpa).modCount;
        ((AbstractList) this).modCount = i3;
    }

    public final void ETXmI(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        keVpa kevpa = this.yzolvGg;
        nqAHA nqaha = this.ETXmI;
        if (nqaha != null) {
            nqaha.ETXmI(i, collection, i2);
        } else {
            keVpa kevpa2 = keVpa.ETXmI;
            kevpa.ETXmI(i, collection, i2);
        }
        this.ADIKda = kevpa.ADIKda;
        this.QVd7WzeM += i2;
    }

    public final Object K9OlLG(int i) {
        Object K9OlLG;
        ((AbstractList) this).modCount++;
        nqAHA nqaha = this.ETXmI;
        if (nqaha != null) {
            K9OlLG = nqaha.K9OlLG(i);
        } else {
            keVpa kevpa = keVpa.ETXmI;
            K9OlLG = this.yzolvGg.K9OlLG(i);
        }
        this.QVd7WzeM--;
        return K9OlLG;
    }

    public final void LyrUgTu() {
        int i;
        i = ((AbstractList) this.yzolvGg).modCount;
        if (i == ((AbstractList) this).modCount) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    @Override // defpackage.N5T89
    public final Object UgSSdblux(int i) {
        wZgCypW();
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i >= 0 && i < i2) {
            return K9OlLG(this.AAWjF6fH + i);
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        return null;
    }

    public final void VqSO4Lt(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        nqAHA nqaha = this.ETXmI;
        if (nqaha != null) {
            nqaha.VqSO4Lt(i, i2);
        } else {
            keVpa kevpa = keVpa.ETXmI;
            this.yzolvGg.VqSO4Lt(i, i2);
        }
        this.QVd7WzeM -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        wZgCypW();
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        } else {
            yzolvGg(this.AAWjF6fH + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        wZgCypW();
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
            return false;
        }
        int size = collection.size();
        ETXmI(this.AAWjF6fH + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        wZgCypW();
        LyrUgTu();
        VqSO4Lt(this.AAWjF6fH, this.QVd7WzeM);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        LyrUgTu();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.ADIKda;
            int i = this.QVd7WzeM;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (EffectDef_kpF3wsvz.efpUr(objArr[this.AAWjF6fH + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i >= 0 && i < i2) {
            return this.ADIKda[this.AAWjF6fH + i];
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        LyrUgTu();
        Object[] objArr = this.ADIKda;
        int i = this.QVd7WzeM;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.AAWjF6fH + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        LyrUgTu();
        for (int i = 0; i < this.QVd7WzeM; i++) {
            if (EffectDef_kpF3wsvz.efpUr(this.ADIKda[this.AAWjF6fH + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        LyrUgTu();
        return this.QVd7WzeM == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.N5T89
    public final int l844Z() {
        LyrUgTu();
        return this.QVd7WzeM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        LyrUgTu();
        for (int i = this.QVd7WzeM - 1; i >= 0; i--) {
            if (EffectDef_kpF3wsvz.efpUr(this.ADIKda[this.AAWjF6fH + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i >= 0 && i <= i2) {
            return new l3YuaMdA6(this, i);
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        return null;
    }

    public final int qLct9R1Ik(int i, int i2, Collection collection, boolean Ads_z) {
        int qLct9R1Ik;
        nqAHA nqaha = this.ETXmI;
        if (nqaha != null) {
            qLct9R1Ik = nqaha.qLct9R1Ik(i, i2, collection, Ads_z);
        } else {
            keVpa kevpa = keVpa.ETXmI;
            qLct9R1Ik = this.yzolvGg.qLct9R1Ik(i, i2, collection, Ads_z);
        }
        if (qLct9R1Ik > 0) {
            ((AbstractList) this).modCount++;
        }
        this.QVd7WzeM -= qLct9R1Ik;
        return qLct9R1Ik;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        wZgCypW();
        LyrUgTu();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            UgSSdblux(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        wZgCypW();
        LyrUgTu();
        return qLct9R1Ik(this.AAWjF6fH, this.QVd7WzeM, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        wZgCypW();
        LyrUgTu();
        return qLct9R1Ik(this.AAWjF6fH, this.QVd7WzeM, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        wZgCypW();
        LyrUgTu();
        int i2 = this.QVd7WzeM;
        if (i < 0 || i >= i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
            return null;
        }
        Object[] objArr = this.ADIKda;
        int i3 = this.AAWjF6fH;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        EffectDef_Vc02bE4.pCMOplmOO(i, i2, this.QVd7WzeM);
        return new nqAHA(this.ADIKda, this.AAWjF6fH + i, i2 - i, this, this.yzolvGg);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        LyrUgTu();
        int length = objArr.length;
        int i = this.QVd7WzeM;
        Object[] objArr2 = this.ADIKda;
        int i2 = this.AAWjF6fH;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        vgE25n5N.ABtCvv(0, i2, i + i2, objArr2, objArr);
        int i3 = this.QVd7WzeM;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        LyrUgTu();
        return EffectDef_wMIEmhTEE.rinpGNjq6(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this);
    }

    public final void wZgCypW() {
        if (this.yzolvGg.QVd7WzeM) {
            Analytics_xd5R7wH.whjgU();
        }
    }

    public final void yzolvGg(int i, Object obj) {
        ((AbstractList) this).modCount++;
        keVpa kevpa = this.yzolvGg;
        nqAHA nqaha = this.ETXmI;
        if (nqaha != null) {
            nqaha.yzolvGg(i, obj);
        } else {
            keVpa kevpa2 = keVpa.ETXmI;
            kevpa.yzolvGg(i, obj);
        }
        this.ADIKda = kevpa.ADIKda;
        this.QVd7WzeM++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        wZgCypW();
        LyrUgTu();
        yzolvGg(this.AAWjF6fH + this.QVd7WzeM, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        LyrUgTu();
        Object[] objArr = this.ADIKda;
        int i = this.QVd7WzeM;
        int i2 = this.AAWjF6fH;
        return vgE25n5N.tGbU5au(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        wZgCypW();
        LyrUgTu();
        int size = collection.size();
        ETXmI(this.AAWjF6fH + this.QVd7WzeM, collection, size);
        return size > 0;
    }
}
