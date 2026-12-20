package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class jAL4kp1Rj implements SyU8I, Map, NmmK3C {
    public final xKK5J AAWjF6fH;
    public IaSPIrI ADIKda;
    public final xKK5J ETXmI;
    public final xKK5J QVd7WzeM;

    public jAL4kp1Rj() {
        XlxuYhds9 xlxuYhds9 = XlxuYhds9.yzolvGg;
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        IaSPIrI iaSPIrI = new IaSPIrI(QVd7WzeM.HFMOOd6dn(), xlxuYhds9);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            iaSPIrI.whjgU = new IaSPIrI(1L, xlxuYhds9);
        }
        this.ADIKda = iaSPIrI;
        this.AAWjF6fH = new xKK5J(this, 0);
        this.QVd7WzeM = new xKK5J(this, 1);
        this.ETXmI = new xKK5J(this, 2);
    }

    public static final boolean f6rOkeW(jAL4kp1Rj jal4kp1rj, IaSPIrI iaSPIrI, int i, XlxuYhds9 xlxuYhds9) {
        boolean Ads_z;
        synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
            int i2 = iaSPIrI.ul9uLJUM;
            if (i2 == i) {
                iaSPIrI.ezDzCv6 = xlxuYhds9;
                Ads_z = true;
                iaSPIrI.ul9uLJUM = i2 + 1;
            } else {
                Ads_z = false;
            }
        }
        return Ads_z;
    }

    @Override // java.util.Map
    public final void clear() {
        pXEiAqk QVd7WzeM;
        IaSPIrI iaSPIrI = this.ADIKda;
        iaSPIrI.getClass();
        IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
        XlxuYhds9 xlxuYhds9 = XlxuYhds9.yzolvGg;
        if (xlxuYhds9 != iaSPIrI2.ezDzCv6) {
            IaSPIrI iaSPIrI3 = this.ADIKda;
            iaSPIrI3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                IaSPIrI iaSPIrI4 = (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, this, QVd7WzeM);
                synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                    iaSPIrI4.ezDzCv6 = xlxuYhds9;
                    iaSPIrI4.ul9uLJUM++;
                }
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return whjgU().ezDzCv6.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return whjgU().ezDzCv6.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.AAWjF6fH;
    }

    public final XlxuYhds9 ezDzCv6() {
        return whjgU().ezDzCv6;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return whjgU().ezDzCv6.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return whjgU().ezDzCv6.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.ADIKda;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.ADIKda = (IaSPIrI) imoO6;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        XlxuYhds9 xlxuYhds9;
        int i;
        Object put;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        do {
            synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                IaSPIrI iaSPIrI = this.ADIKda;
                iaSPIrI.getClass();
                IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                xlxuYhds9 = iaSPIrI2.ezDzCv6;
                i = iaSPIrI2.ul9uLJUM;
            }
            xlxuYhds9.getClass();
            dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
            put = UgSSdblux.put(obj, obj2);
            XlxuYhds9 whjgU = UgSSdblux.whjgU();
            if (EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                break;
            }
            IaSPIrI iaSPIrI3 = this.ADIKda;
            iaSPIrI3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                f6rOkeW = f6rOkeW(this, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, this, QVd7WzeM), i, whjgU);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!f6rOkeW);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        XlxuYhds9 xlxuYhds9;
        int i;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        do {
            synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                IaSPIrI iaSPIrI = this.ADIKda;
                iaSPIrI.getClass();
                IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                xlxuYhds9 = iaSPIrI2.ezDzCv6;
                i = iaSPIrI2.ul9uLJUM;
            }
            xlxuYhds9.getClass();
            dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
            UgSSdblux.putAll(map);
            XlxuYhds9 whjgU = UgSSdblux.whjgU();
            if (EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                return;
            }
            IaSPIrI iaSPIrI3 = this.ADIKda;
            iaSPIrI3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                f6rOkeW = f6rOkeW(this, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, this, QVd7WzeM), i, whjgU);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!f6rOkeW);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        XlxuYhds9 xlxuYhds9;
        int i;
        V remove;
        pXEiAqk QVd7WzeM;
        boolean f6rOkeW;
        do {
            synchronized (EffectDef_q6Jrxn.ul9uLJUM) {
                IaSPIrI iaSPIrI = this.ADIKda;
                iaSPIrI.getClass();
                IaSPIrI iaSPIrI2 = (IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI);
                xlxuYhds9 = iaSPIrI2.ezDzCv6;
                i = iaSPIrI2.ul9uLJUM;
            }
            xlxuYhds9.getClass();
            dfMed UgSSdblux = xlxuYhds9.UgSSdblux();
            remove = UgSSdblux.remove(obj);
            XlxuYhds9 whjgU = UgSSdblux.whjgU();
            if (EffectDef_kpF3wsvz.efpUr(whjgU, xlxuYhds9)) {
                break;
            }
            IaSPIrI iaSPIrI3 = this.ADIKda;
            iaSPIrI3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                f6rOkeW = f6rOkeW(this, (IaSPIrI) PoseTrack_ZdhyOTyW9.LjzdkTaiR(iaSPIrI3, this, QVd7WzeM), i, whjgU);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        } while (!f6rOkeW);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        return whjgU().ezDzCv6.ezDzCv6();
    }

    public final String toString() {
        IaSPIrI iaSPIrI = this.ADIKda;
        iaSPIrI.getClass();
        return "SnapshotStateMap(value=" + ((IaSPIrI) PoseTrack_ZdhyOTyW9.ADIKda(iaSPIrI)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.ETXmI;
    }

    public final IaSPIrI whjgU() {
        IaSPIrI iaSPIrI = this.ADIKda;
        iaSPIrI.getClass();
        return (IaSPIrI) PoseTrack_ZdhyOTyW9.rGxYDgGQl(iaSPIrI, this);
    }
}
