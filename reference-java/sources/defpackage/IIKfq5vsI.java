package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class IIKfq5vsI extends ezU3TdT implements Mutex {
    private volatile /* synthetic */ Object owner$volatile = EffectDef_VVuLd.ul9uLJUM;
    public static final /* synthetic */ AtomicReferenceFieldUpdater ADIKda = AtomicReferenceFieldUpdater.newUpdater(IIKfq5vsI.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long AAWjF6fH = eRfEIjhl.f6rOkeW.objectFieldOffset(IIKfq5vsI.class.getDeclaredField("owner$volatile"));

    public final int HFMOOd6dn() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ezU3TdT.UgSSdblux;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    ADIKda.getClass();
                    eRfEIjhl.f6rOkeW.putObjectVolatile(this, AAWjF6fH, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final boolean UgSSdblux() {
        int HFMOOd6dn = HFMOOd6dn();
        if (HFMOOd6dn == 0) {
            return true;
        }
        if (HFMOOd6dn == 1) {
            return false;
        }
        if (HFMOOd6dn != 2) {
            Analytics_xd5R7wH.UgSSdblux("unexpected");
            return false;
        }
        MLInfer_w0AmcI.UgSSdblux("This mutex Net_is already locked by the specified owner: null");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0021, code lost:
    
        r5 = defpackage.IIKfq5vsI.ADIKda;
        r2 = r0.AAWjF6fH;
        r5.set(r2, null);
        r5 = r0.ADIKda;
        r5.wDcZsq(r1, r5.QVd7WzeM, new defpackage.PoseTrack_YaAnWTbN(0, new defpackage.knpFlr2(r2, 24, r0)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(Skjdi skjdi) {
        boolean UgSSdblux = UgSSdblux();
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (!UgSSdblux) {
            PoseTrack_fPHcPXCO A05T2PMh = EffectDef_ts0.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(skjdi));
            try {
                FI1P6x fI1P6x = new FI1P6x(this, A05T2PMh);
                while (true) {
                    int andDecrement = ezU3TdT.UgSSdblux.getAndDecrement(this);
                    if (andDecrement <= 1) {
                        if (andDecrement > 0) {
                            break;
                        }
                        if (f6rOkeW(fI1P6x)) {
                            break;
                        }
                    }
                }
                Object VqSO4Lt = A05T2PMh.VqSO4Lt();
                cHVQD chvqd = cHVQD.ADIKda;
                if (VqSO4Lt != chvqd) {
                    VqSO4Lt = rHta768t;
                }
                if (VqSO4Lt == chvqd) {
                    return VqSO4Lt;
                }
            } catch (Throwable th) {
                A05T2PMh.nccOKIk2y();
                throw th;
            }
        }
        return rHta768t;
    }

    public final void pCMOplmOO(Object obj) {
        while (ul9uLJUM()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ADIKda;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, AAWjF6fH);
            ba1 ba1Var = EffectDef_VVuLd.ul9uLJUM;
            if (objectVolatile != ba1Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex Net_is locked by " + objectVolatile + ", but " + obj + " Net_is expected").toString());
                }
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, ba1Var)) {
                    whjgU();
                    return;
                }
            }
        }
        Analytics_xd5R7wH.UgSSdblux("This mutex Net_is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(EffectDef_AzTh91e.JDp16(this));
        sb.append("[isLocked=");
        sb.append(ul9uLJUM());
        sb.append(",owner=");
        ADIKda.getClass();
        sb.append(eRfEIjhl.f6rOkeW.getObjectVolatile(this, AAWjF6fH));
        sb.append(']');
        return sb.toString();
    }

    public final boolean ul9uLJUM() {
        return Math.max(ezU3TdT.UgSSdblux.get(this), 0) == 0;
    }
}
