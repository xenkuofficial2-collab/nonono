package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class aKEBVPmU implements List, esKr5Aps {
    public final int AAWjF6fH;
    public final DataModel_ku1nCC8J ADIKda;
    public int ETXmI;
    public int QVd7WzeM;

    public aKEBVPmU(DataModel_ku1nCC8J ku1ncc8j, int i, int i2) {
        this.ADIKda = ku1ncc8j;
        this.AAWjF6fH = i;
        this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        this.ETXmI = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        l844Z();
        int i = this.AAWjF6fH + this.ETXmI;
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        ku1ncc8j.add(i, obj);
        this.ETXmI++;
        this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        l844Z();
        int i2 = i + this.AAWjF6fH;
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        boolean addAll = ku1ncc8j.addAll(i2, collection);
        if (addAll) {
            this.ETXmI = collection.size() + this.ETXmI;
            this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        }
        return addAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.ETXmI > 0) {
            l844Z();
            int i = this.ETXmI;
            int i2 = this.AAWjF6fH;
            DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
            ku1ncc8j.ETXmI(i2, i + i2);
            this.ETXmI = 0;
            this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l844Z();
        ModelVideoImportPipeline.u7AVZt5(i, this.ETXmI);
        return this.ADIKda.get(this.AAWjF6fH + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int nextInt;
        l844Z();
        int i = this.ETXmI;
        int i2 = this.AAWjF6fH;
        Iterator it = EffectDef_p54LN8d.rinpGNjq6(i2, i + i2).iterator();
        do {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return -1;
            }
            nextInt = vga4y9fVar.nextInt();
        } while (!EffectDef_kpF3wsvz.efpUr(obj, this.ADIKda.get(nextInt)));
        return nextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.ETXmI == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l844Z() {
        if (ModelVideoImportPipeline.UhKhm3qDn(this.ADIKda) == this.QVd7WzeM) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        l844Z();
        int i = this.ETXmI;
        int i2 = this.AAWjF6fH;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (EffectDef_kpF3wsvz.efpUr(obj, this.ADIKda.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        l844Z();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = i - 1;
        return new rjm8YnxOG(xfipftt, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        l844Z();
        int i2 = this.AAWjF6fH + i;
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        Object remove = ku1ncc8j.remove(i2);
        this.ETXmI--;
        this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        return remove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean Ads_z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || Ads_z) {
                    Ads_z = true;
                }
            }
            return Ads_z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        l844Z();
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        int i2 = this.AAWjF6fH;
        int i3 = this.ETXmI + i2;
        int size = ku1ncc8j.size();
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = ku1ncc8j.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            eO5ub549 yzolvGg = doXrBk.yzolvGg();
            yzolvGg.subList(i2, i3).retainAll(collection);
            DoXrBk pCMOplmOO = yzolvGg.pCMOplmOO();
            if (EffectDef_kpF3wsvz.efpUr(pCMOplmOO, doXrBk)) {
                break;
            }
            KkJzWQO kkJzWQO3 = ku1ncc8j.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, ku1ncc8j, QVd7WzeM), i, pCMOplmOO, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, ku1ncc8j);
        } while (!nccOKIk2y);
        int size2 = size - ku1ncc8j.size();
        if (size2 > 0) {
            this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(this.ADIKda);
            this.ETXmI -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        ModelVideoImportPipeline.u7AVZt5(i, this.ETXmI);
        l844Z();
        int i2 = i + this.AAWjF6fH;
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        Object obj2 = ku1ncc8j.set(i2, obj);
        this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.ETXmI;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.ETXmI) {
            brlA9J.f6rOkeW("fromIndex or toIndex are out Ads_of bounds");
        }
        l844Z();
        int i3 = this.AAWjF6fH;
        return new aKEBVPmU(this.ADIKda, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return EffectDef_ZbzY8.jFnKp(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return EffectDef_ZbzY8.HyZdy(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        l844Z();
        int i2 = this.AAWjF6fH + i;
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        ku1ncc8j.add(i2, obj);
        this.ETXmI++;
        this.QVd7WzeM = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.ETXmI, collection);
    }
}
