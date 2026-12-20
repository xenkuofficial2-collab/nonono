package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class DataModel_ku1nCC8J implements Parcelable, SyU8I, List, RandomAccess, esKr5Aps {
    public static final Parcelable.Creator<DataModel_ku1nCC8J> CREATOR = new DataModel_JgjKTSK(0);
    public KkJzWQO ADIKda;

    public DataModel_ku1nCC8J(DoXrBk doXrBk) {
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        KkJzWQO kkJzWQO = new KkJzWQO(QVd7WzeM.HFMOOd6dn(), doXrBk);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            kkJzWQO.whjgU = new KkJzWQO(1L, doXrBk);
        }
        this.ADIKda = kkJzWQO;
    }

    public final void ETXmI(int i, int i2) {
        int i3;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i3 = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            eO5ub549 yzolvGg = doXrBk.yzolvGg();
            yzolvGg.subList(i, i2).clear();
            DoXrBk pCMOplmOO = yzolvGg.pCMOplmOO();
            if (EffectDef_kpF3wsvz.efpUr(pCMOplmOO, doXrBk)) {
                return;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i3, pCMOplmOO, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk pCMOplmOO = doXrBk.pCMOplmOO(obj);
            if (pCMOplmOO.equals(doXrBk)) {
                return false;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i, pCMOplmOO, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk ETXmI = doXrBk.ETXmI(collection);
            if (EffectDef_kpF3wsvz.efpUr(ETXmI, doXrBk)) {
                return false;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i, ETXmI, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        pXEiAqk QVd7WzeM;
        KkJzWQO kkJzWQO = this.ADIKda;
        kkJzWQO.getClass();
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
            KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO, this, QVd7WzeM);
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                kkJzWQO2.ezDzCv6 = E7FbU.AAWjF6fH;
                kkJzWQO2.ul9uLJUM++;
                kkJzWQO2.l844Z++;
            }
        }
        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.ADIKda;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new l3YuaMdA6(this, 0);
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.whjgU = this.ADIKda;
        this.ADIKda = (KkJzWQO) imoO6;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            int indexOf = doXrBk.indexOf(obj);
            DoXrBk wZgCypW = indexOf != -1 ? doXrBk.wZgCypW(indexOf) : doXrBk;
            if (wZgCypW.equals(doXrBk)) {
                return false;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i, wZgCypW, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk LyrUgTu = doXrBk.LyrUgTu(new nRb3BcSa(0, collection));
            if (EffectDef_kpF3wsvz.efpUr(LyrUgTu, doXrBk)) {
                return false;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i, LyrUgTu, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return ModelVideoImportPipeline.QsFrG(this, new nRb3BcSa(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        Object obj2 = get(i);
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i2 = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk K9OlLG = doXrBk.K9OlLG(i, obj);
            if (K9OlLG.equals(doXrBk)) {
                break;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i2, K9OlLG, false);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6.l844Z();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            brlA9J.f6rOkeW("fromIndex or toIndex are out Ads_of bounds");
        }
        return new aKEBVPmU(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return EffectDef_ZbzY8.jFnKp(this);
    }

    public final String toString() {
        KkJzWQO kkJzWQO = this.ADIKda;
        kkJzWQO.getClass();
        return "SnapshotStateList(value=" + ((KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        DoXrBk doXrBk = ModelVideoImportPipeline.w1oFEcp8(this).ezDzCv6;
        int l844Z = doXrBk.l844Z();
        parcel.writeInt(l844Z);
        for (int i2 = 0; i2 < l844Z; i2++) {
            parcel.writeValue(doXrBk.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return EffectDef_ZbzY8.HyZdy(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new l3YuaMdA6(this, i);
    }

    public DataModel_ku1nCC8J() {
        this(E7FbU.AAWjF6fH);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i2 = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk UgSSdblux = doXrBk.UgSSdblux(i, obj);
            if (UgSSdblux.equals(doXrBk)) {
                return;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i2, UgSSdblux, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return ModelVideoImportPipeline.QsFrG(this, new SQn3bu(i, collection));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        DoXrBk doXrBk;
        pXEiAqk QVd7WzeM;
        boolean nccOKIk2y;
        Object obj = get(i);
        do {
            synchronized (ModelVideoImportPipeline.AAWjF6fH) {
                KkJzWQO kkJzWQO = this.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i2 = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            DoXrBk wZgCypW = doXrBk.wZgCypW(i);
            if (wZgCypW.equals(doXrBk)) {
                break;
            }
            KkJzWQO kkJzWQO3 = this.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = ModelVideoImportPipeline.nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, this, QVd7WzeM), i2, wZgCypW, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!nccOKIk2y);
        return obj;
    }
}
