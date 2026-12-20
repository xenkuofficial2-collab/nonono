package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public abstract class km extends DataModel_dk implements List, RandomAccess {
    public static final rk AAWjF6fH = new rk(mr.yzolvGg, 0);

    public static mr K9OlLG(int i, Object[] objArr) {
        return i == 0 ? mr.yzolvGg : new mr(objArr, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static km VqSO4Lt(List list) {
        if (list instanceof DataModel_dk) {
            km ETXmI = ((DataModel_dk) list).ETXmI();
            if (!ETXmI.yzolvGg()) {
                return ETXmI;
            }
            Object[] array = ETXmI.toArray(DataModel_dk.ADIKda);
            return K9OlLG(array.length, array);
        }
        Object[] array2 = list.toArray();
        int length = array2.length;
        for (int i = 0; i < length; i++) {
            if (array2[i] == null) {
                Analytics_hLre3N.HFMOOd6dn(lwH0w.pCMOplmOO(i, "at index "));
                return null;
            }
        }
        return K9OlLG(length, array2);
    }

    @Override // defpackage.DataModel_dk
    public final km ETXmI() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (Objects.equals(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                rk listIterator = listIterator(0);
                Iterator it = list.iterator();
                while (true) {
                    if (listIterator.hasNext()) {
                        if (!it.hasNext() || !Objects.equals(listIterator.next(), it.next())) {
                            break;
                        }
                    } else if (!it.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + get(i2).hashCode();
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.DataModel_dk
    public int l844Z(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: qLct9R1Ik, reason: merged with bridge method [inline-methods] */
    public final rk listIterator(int i) {
        PoseTrack_qaKvrPKX.j8bBm6Bc(i, size());
        return isEmpty() ? AAWjF6fH : new rk(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: wZgCypW */
    public km subList(int i, int i2) {
        PoseTrack_qaKvrPKX.jFnKp(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? mr.yzolvGg : new hl(this, i, i3);
    }
}
