package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public abstract class h41 extends DataModel_b41 implements List, RandomAccess {
    public static final d41 AAWjF6fH = new d41(l51.yzolvGg, 0);

    public static l51 LjzdkTaiR(int i, Object[] objArr) {
        return i == 0 ? l51.yzolvGg : new l51(objArr, i);
    }

    public static h41 O6GpiiET(Collection collection) {
        if (!(collection instanceof DataModel_b41)) {
            Object[] array = collection.toArray();
            int length = array.length;
            PoseTrack_Ws70Ncn.YjE2wtb2(length, array);
            return LjzdkTaiR(length, array);
        }
        h41 yzolvGg = ((DataModel_b41) collection).yzolvGg();
        if (!yzolvGg.LyrUgTu()) {
            return yzolvGg;
        }
        Object[] array2 = yzolvGg.toArray(DataModel_b41.ADIKda);
        return LjzdkTaiR(array2.length, array2);
    }

    public static l51 VqSO4Lt(Object obj) {
        Object[] objArr = {obj};
        PoseTrack_Ws70Ncn.YjE2wtb2(1, objArr);
        return LjzdkTaiR(1, objArr);
    }

    public static l51 qLct9R1Ik(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        PoseTrack_Ws70Ncn.YjE2wtb2(2, objArr);
        return LjzdkTaiR(2, objArr);
    }

    public static l51 rGxYDgGQl(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i = length + 12;
        Object[] objArr2 = new Object[i];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        PoseTrack_Ws70Ncn.YjE2wtb2(i, objArr2);
        return LjzdkTaiR(i, objArr2);
    }

    public static l51 rj2oTU(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        PoseTrack_Ws70Ncn.YjE2wtb2(5, objArr);
        return LjzdkTaiR(5, objArr);
    }

    public static l51 v1apS(Object[] objArr) {
        if (objArr.length == 0) {
            return l51.yzolvGg;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        PoseTrack_Ws70Ncn.YjE2wtb2(length, objArr2);
        return LjzdkTaiR(length, objArr2);
    }

    @Override // java.util.List
    /* renamed from: K9OlLG, reason: merged with bridge method [inline-methods] */
    public h41 subList(int i, int i2) {
        PoseTrack_ATPsxy9L.JYycKj(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? l51.yzolvGg : new g41(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.DataModel_b41, java.util.AbstractCollection, java.util.Collection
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
                d41 listIterator = listIterator(0);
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

    @Override // java.util.List
    /* renamed from: kYyJL6z, reason: merged with bridge method [inline-methods] */
    public final d41 listIterator(int i) {
        PoseTrack_ATPsxy9L.OR3ZV9Ue(i, size());
        return isEmpty() ? AAWjF6fH : new d41(this, i);
    }

    @Override // defpackage.DataModel_b41
    public final YVf3er l844Z() {
        return listIterator(0);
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
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.DataModel_b41
    public int wZgCypW(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.DataModel_b41
    public final h41 yzolvGg() {
        return this;
    }
}
