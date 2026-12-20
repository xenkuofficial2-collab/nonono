package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public class ezU3TdT {
    public static final /* synthetic */ long HFMOOd6dn;
    public static final /* synthetic */ AtomicIntegerFieldUpdater UgSSdblux;
    public static final /* synthetic */ AtomicLongFieldUpdater ezDzCv6;
    public static final /* synthetic */ AtomicLongFieldUpdater l844Z;
    public static final /* synthetic */ long pCMOplmOO;
    public static final /* synthetic */ AtomicReferenceFieldUpdater ul9uLJUM;
    public static final /* synthetic */ AtomicReferenceFieldUpdater whjgU = AtomicReferenceFieldUpdater.newUpdater(ezU3TdT.class, Object.class, "head$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    public final PoseTrack_YaAnWTbN f6rOkeW;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        HFMOOd6dn = unsafe.objectFieldOffset(ezU3TdT.class.getDeclaredField("head$volatile"));
        ezDzCv6 = AtomicLongFieldUpdater.newUpdater(ezU3TdT.class, "deqIdx$volatile");
        ul9uLJUM = AtomicReferenceFieldUpdater.newUpdater(ezU3TdT.class, Object.class, "tail$volatile");
        pCMOplmOO = unsafe.objectFieldOffset(ezU3TdT.class.getDeclaredField("tail$volatile"));
        l844Z = AtomicLongFieldUpdater.newUpdater(ezU3TdT.class, "enqIdx$volatile");
        UgSSdblux = AtomicIntegerFieldUpdater.newUpdater(ezU3TdT.class, "_availablePermits$volatile");
    }

    public ezU3TdT() {
        VWDnM6 vWDnM6 = new VWDnM6(0L, null, 2);
        this.head$volatile = vWDnM6;
        this.tail$volatile = vWDnM6;
        this._availablePermits$volatile = 1;
        this.f6rOkeW = new PoseTrack_YaAnWTbN(10, this);
    }

    public final boolean ezDzCv6() {
        Object QVd7WzeM;
        long j;
        VWDnM6 vWDnM6;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = whjgU;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        long j2 = HFMOOd6dn;
        VWDnM6 vWDnM62 = (VWDnM6) unsafe.getObjectVolatile(this, j2);
        long andIncrement = ezDzCv6.getAndIncrement(this);
        long j3 = andIncrement / wKp5Lc.UgSSdblux;
        SU79X6 su79x6 = SU79X6.VqSO4Lt;
        loop0: while (true) {
            QVd7WzeM = EffectDef_kg2B870dM.QVd7WzeM(vWDnM62, j3, su79x6);
            if (EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM)) {
                break;
            }
            LVYjUYW wZgCypW = EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM);
            while (true) {
                LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, j2);
                j = j2;
                vWDnM6 = vWDnM62;
                if (lVYjUYW.l844Z >= wZgCypW.l844Z) {
                    break loop0;
                }
                if (!wZgCypW.yzolvGg()) {
                    break;
                }
                if (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, wZgCypW)) {
                    if (wZgCypW.ADIKda()) {
                        wZgCypW.pCMOplmOO();
                    }
                    vWDnM62 = vWDnM6;
                    j2 = j;
                } else if (lVYjUYW.ADIKda()) {
                    lVYjUYW.pCMOplmOO();
                }
            }
            vWDnM62 = vWDnM6;
            j2 = j;
        }
        VWDnM6 vWDnM63 = (VWDnM6) EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM);
        AtomicReferenceArray atomicReferenceArray = vWDnM63.HFMOOd6dn;
        vWDnM63.whjgU();
        if (vWDnM63.l844Z <= j3) {
            int i = (int) (andIncrement % wKp5Lc.UgSSdblux);
            Object andSet = atomicReferenceArray.getAndSet(i, wKp5Lc.whjgU);
            if (andSet == null) {
                int i2 = wKp5Lc.f6rOkeW;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (atomicReferenceArray.get(i) == wKp5Lc.ezDzCv6) {
                        return true;
                    }
                }
                return !x81uH1X.v1apS(atomicReferenceArray, i, wKp5Lc.whjgU, wKp5Lc.ul9uLJUM);
            }
            if (andSet != wKp5Lc.l844Z) {
                if (!(andSet instanceof Neb3bh)) {
                    Analytics_hLre3N.QVd7WzeM(andSet, "unexpected: ");
                    return false;
                }
                Neb3bh neb3bh = (Neb3bh) andSet;
                ba1 pCMOplmOO2 = neb3bh.pCMOplmOO(RHta768t.f6rOkeW, this.f6rOkeW);
                if (pCMOplmOO2 != null) {
                    neb3bh.efpUr(pCMOplmOO2);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f6rOkeW(FI1P6x fI1P6x) {
        Object QVd7WzeM;
        long j;
        VWDnM6 vWDnM6;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ul9uLJUM;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        long j2 = pCMOplmOO;
        VWDnM6 vWDnM62 = (VWDnM6) unsafe.getObjectVolatile(this, j2);
        long andIncrement = l844Z.getAndIncrement(this);
        vVscVhAx vvscvhax = vVscVhAx.VqSO4Lt;
        long j3 = andIncrement / wKp5Lc.UgSSdblux;
        loop0: while (true) {
            QVd7WzeM = EffectDef_kg2B870dM.QVd7WzeM(vWDnM62, j3, vvscvhax);
            if (!EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM)) {
                LVYjUYW wZgCypW = EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM);
                while (true) {
                    LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, j2);
                    j = j2;
                    vWDnM6 = vWDnM62;
                    if (lVYjUYW.l844Z >= wZgCypW.l844Z) {
                        break loop0;
                    }
                    if (!wZgCypW.yzolvGg()) {
                        break;
                    }
                    if (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, wZgCypW)) {
                        if (wZgCypW.ADIKda()) {
                            wZgCypW.pCMOplmOO();
                        }
                        vWDnM62 = vWDnM6;
                        j2 = j;
                    } else if (lVYjUYW.ADIKda()) {
                        lVYjUYW.pCMOplmOO();
                    }
                }
            } else {
                break;
            }
            vWDnM62 = vWDnM6;
            j2 = j;
        }
        VWDnM6 vWDnM63 = (VWDnM6) EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM);
        AtomicReferenceArray atomicReferenceArray = vWDnM63.HFMOOd6dn;
        int i = (int) (andIncrement % wKp5Lc.UgSSdblux);
        if (x81uH1X.v1apS(atomicReferenceArray, i, null, fI1P6x)) {
            fI1P6x.f6rOkeW(vWDnM63, i);
            return true;
        }
        boolean v1apS = x81uH1X.v1apS(atomicReferenceArray, i, wKp5Lc.whjgU, wKp5Lc.ezDzCv6);
        int i2 = 0;
        if (!v1apS) {
            return false;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = IIKfq5vsI.ADIKda;
        IIKfq5vsI iIKfq5vsI = fI1P6x.AAWjF6fH;
        atomicReferenceFieldUpdater2.set(iIKfq5vsI, null);
        PoseTrack_fPHcPXCO fphcpxco = fI1P6x.ADIKda;
        fphcpxco.wDcZsq(RHta768t.f6rOkeW, fphcpxco.QVd7WzeM, new PoseTrack_YaAnWTbN(i2, new knpFlr2(iIKfq5vsI, 24, fI1P6x)));
        return true;
    }

    public final void whjgU() {
        int i;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = UgSSdblux;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                MLInfer_w0AmcI.UgSSdblux("The number Ads_of released permits cannot be greater than 1");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!ezDzCv6());
    }
}
