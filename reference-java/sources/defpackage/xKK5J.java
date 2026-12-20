package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class xKK5J implements Set, ruJt8t {
    public final /* synthetic */ int AAWjF6fH;
    public final jAL4kp1Rj ADIKda;

    public xKK5J(jAL4kp1Rj jal4kp1rj, int i) {
        this.AAWjF6fH = i;
        this.ADIKda = jal4kp1rj;
    }

    private final boolean l844Z(Collection collection) {
        XlxuYhds9 xlxuYhds9;
        int i;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(collection);
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        boolean Ads_z = false;
        do {
            synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                IaSPIrI iaSPIrI = jal4kp1rj.ADIKda;
                iaSPIrI.getClass();
                IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                xlxuYhds9 = iaSPIrI2.ezDzCv6;
                i = iaSPIrI2.ul9uLJUM;
            }
            xlxuYhds9.getClass();
            dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
            Iterator it = jal4kp1rj.AAWjF6fH.iterator();
            while (((U10BZj5mp) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((U10BZj5mp) it).next();
                if (!veVFw0SX.contains(entry.getKey())) {
                    UgSSdblux.remove(entry.getKey());
                    Ads_z = true;
                }
            }
            XlxuYhds9 whjgU = UgSSdblux.whjgU();
            if (EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                break;
            }
            IaSPIrI iaSPIrI3 = jal4kp1rj.ADIKda;
            iaSPIrI3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                f6rOkeW = jAL4kp1Rj.f6rOkeW(jal4kp1rj, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, jal4kp1rj, QVd7WzeM), i, whjgU);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, jal4kp1rj);
        } while (!f6rOkeW);
        return Ads_z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.AAWjF6fH) {
            case 0:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
            case 1:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
            default:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.AAWjF6fH) {
            case 0:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
            case 1:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
            default:
                EffectDef_q6Jrxn.rDKpR1();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.ADIKda.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.AAWjF6fH;
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof ySPXLQfd) && !(obj instanceof Tstc3kS))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return EffectDef_kpF3wsvz.efpUr(jal4kp1rj.get(entry.getKey()), entry.getValue());
            case 1:
                return jal4kp1rj.containsKey(obj);
            default:
                return jal4kp1rj.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.AAWjF6fH;
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        switch (i) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            break;
                        }
                    }
                }
                break;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!jal4kp1rj.containsKey(it2.next())) {
                            break;
                        }
                    }
                }
                break;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!jal4kp1rj.containsValue(it3.next())) {
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.ADIKda.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.AAWjF6fH;
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        switch (i) {
            case 0:
                return new U10BZj5mp(jal4kp1rj, ((IjP03kicu) jal4kp1rj.whjgU().ezDzCv6.f6rOkeW()).iterator(), 0);
            case 1:
                return new U10BZj5mp(jal4kp1rj, ((IjP03kicu) jal4kp1rj.whjgU().ezDzCv6.f6rOkeW()).iterator(), 1);
            default:
                return new U10BZj5mp(jal4kp1rj, ((IjP03kicu) jal4kp1rj.whjgU().ezDzCv6.f6rOkeW()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        int i = this.AAWjF6fH;
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    if ((!(obj instanceof ySPXLQfd) || (obj instanceof Tstc3kS)) && jal4kp1rj.remove(((Map.Entry) obj).getKey()) != null) {
                        break;
                    }
                }
                break;
            case 1:
                if (jal4kp1rj.remove(obj) != null) {
                    break;
                }
                break;
            default:
                Iterator it = jal4kp1rj.AAWjF6fH.iterator();
                while (true) {
                    if (((U10BZj5mp) it).hasNext()) {
                        obj2 = ((U10BZj5mp) it).next();
                        if (EffectDef_kpF3wsvz.efpUr(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry != null) {
                    jal4kp1rj.remove(entry.getKey());
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        XlxuYhds9 xlxuYhds9;
        int i;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        boolean Ads_z = false;
        switch (this.AAWjF6fH) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.ADIKda.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                    break;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.ADIKda.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                    break;
                }
                break;
            default:
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(collection);
                jAL4kp1Rj jal4kp1rj = this.ADIKda;
                do {
                    synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                        IaSPIrI iaSPIrI = jal4kp1rj.ADIKda;
                        iaSPIrI.getClass();
                        IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                        xlxuYhds9 = iaSPIrI2.ezDzCv6;
                        i = iaSPIrI2.ul9uLJUM;
                    }
                    xlxuYhds9.getClass();
                    dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
                    Iterator it3 = jal4kp1rj.AAWjF6fH.iterator();
                    while (((U10BZj5mp) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((U10BZj5mp) it3).next();
                        if (veVFw0SX.contains(entry.getValue())) {
                            UgSSdblux.remove(entry.getKey());
                            Ads_z = true;
                        }
                    }
                    XlxuYhds9 whjgU = UgSSdblux.whjgU();
                    if (!EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                        IaSPIrI iaSPIrI3 = jal4kp1rj.ADIKda;
                        iaSPIrI3.getClass();
                        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                            QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                            f6rOkeW = jAL4kp1Rj.f6rOkeW(jal4kp1rj, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, jal4kp1rj, QVd7WzeM), i, whjgU);
                        }
                        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, jal4kp1rj);
                    }
                    return Ads_z;
                } while (!f6rOkeW);
                return Ads_z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        XlxuYhds9 xlxuYhds9;
        int i;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        XlxuYhds9 xlxuYhds92;
        int i2;
        pXEiAqk QVd7WzeM2;
        boolean f6rOkeW2;
        boolean Ads_z = false;
        switch (this.AAWjF6fH) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(collection2, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                jAL4kp1Rj jal4kp1rj = this.ADIKda;
                do {
                    synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                        IaSPIrI iaSPIrI = jal4kp1rj.ADIKda;
                        iaSPIrI.getClass();
                        IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                        xlxuYhds9 = iaSPIrI2.ezDzCv6;
                        i = iaSPIrI2.ul9uLJUM;
                    }
                    xlxuYhds9.getClass();
                    dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
                    Iterator it = jal4kp1rj.AAWjF6fH.iterator();
                    while (((U10BZj5mp) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((U10BZj5mp) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !EffectDef_kpF3wsvz.efpUr(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            UgSSdblux.remove(entry2.getKey());
                            Ads_z = true;
                        }
                    }
                    XlxuYhds9 whjgU = UgSSdblux.whjgU();
                    if (!EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                        IaSPIrI iaSPIrI3 = jal4kp1rj.ADIKda;
                        iaSPIrI3.getClass();
                        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                            QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                            f6rOkeW = jAL4kp1Rj.f6rOkeW(jal4kp1rj, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, jal4kp1rj, QVd7WzeM), i, whjgU);
                        }
                        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, jal4kp1rj);
                    }
                    return Ads_z;
                } while (!f6rOkeW);
                return Ads_z;
            case 1:
                return l844Z(collection);
            default:
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(collection);
                jAL4kp1Rj jal4kp1rj2 = this.ADIKda;
                do {
                    synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                        IaSPIrI iaSPIrI4 = jal4kp1rj2.ADIKda;
                        iaSPIrI4.getClass();
                        IaSPIrI iaSPIrI5 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI4);
                        xlxuYhds92 = iaSPIrI5.ezDzCv6;
                        i2 = iaSPIrI5.ul9uLJUM;
                    }
                    xlxuYhds92.getClass();
                    dfMed UgSSdblux2 = xlxuYhds92.UgSSdblux();
                    Iterator it2 = jal4kp1rj2.AAWjF6fH.iterator();
                    while (((U10BZj5mp) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((U10BZj5mp) it2).next();
                        if (!veVFw0SX.contains(entry3.getValue())) {
                            UgSSdblux2.remove(entry3.getKey());
                            Ads_z = true;
                        }
                    }
                    XlxuYhds9 whjgU2 = UgSSdblux2.whjgU();
                    if (!EffectDef_kpF3wsvz.efpUr(whjgU2, xlxuYhds92)) {
                        IaSPIrI iaSPIrI6 = jal4kp1rj2.ADIKda;
                        iaSPIrI6.getClass();
                        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                            QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                            f6rOkeW2 = jAL4kp1Rj.f6rOkeW(jal4kp1rj2, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI6, jal4kp1rj2, QVd7WzeM2), i2, whjgU2);
                        }
                        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM2, jal4kp1rj2);
                    }
                    return Ads_z;
                } while (!f6rOkeW2);
                return Ads_z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.ADIKda.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return EffectDef_ZbzY8.jFnKp(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return EffectDef_ZbzY8.HyZdy(this, objArr);
    }
}
