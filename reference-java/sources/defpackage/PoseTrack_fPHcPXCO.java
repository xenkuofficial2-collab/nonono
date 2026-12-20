package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public class PoseTrack_fPHcPXCO extends J0NmOQ implements Neb3bh, zTKH9M, hObgKq {
    public static final /* synthetic */ AtomicReferenceFieldUpdater K9OlLG;
    public static final /* synthetic */ long VqSO4Lt;
    public static final /* synthetic */ long qLct9R1Ik;
    public final Skjdi ETXmI;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final URTwCe9Pt yzolvGg;
    public static final /* synthetic */ AtomicIntegerFieldUpdater LyrUgTu = AtomicIntegerFieldUpdater.newUpdater(PoseTrack_fPHcPXCO.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater wZgCypW = AtomicReferenceFieldUpdater.newUpdater(PoseTrack_fPHcPXCO.class, Object.class, "_state$volatile");

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        qLct9R1Ik = unsafe.objectFieldOffset(PoseTrack_fPHcPXCO.class.getDeclaredField("_state$volatile"));
        K9OlLG = AtomicReferenceFieldUpdater.newUpdater(PoseTrack_fPHcPXCO.class, Object.class, "_parentHandle$volatile");
        VqSO4Lt = unsafe.objectFieldOffset(PoseTrack_fPHcPXCO.class.getDeclaredField("_parentHandle$volatile"));
    }

    public PoseTrack_fPHcPXCO(int i, Skjdi skjdi) {
        super(i);
        this.ETXmI = skjdi;
        this.yzolvGg = skjdi.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = SO6lzhfSU.f6rOkeW;
    }

    public static void kYyJL6z(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object rDKpR1(xOWCxum xowcxum, Object obj, int i, GDlMcAC gDlMcAC) {
        if (obj instanceof XVygzJb0X) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (gDlMcAC != null || (xowcxum instanceof d2cnsKyAA)) {
            return new ossd5gK(obj, xowcxum instanceof d2cnsKyAA ? (d2cnsKyAA) xowcxum : null, gDlMcAC, (Throwable) null, 16);
        }
        return obj;
    }

    public final void AAWjF6fH(GDlMcAC gDlMcAC, Throwable th, Object obj) {
        URTwCe9Pt uRTwCe9Pt = this.yzolvGg;
        try {
            gDlMcAC.whjgU(th, obj, uRTwCe9Pt);
        } catch (Throwable th2) {
            Timeline_vOY1MgJ.efpUr(uRTwCe9Pt, new FVZOGnye(0, "Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void ADIKda(d2cnsKyAA d2cnskyaa, Throwable th) {
        try {
            d2cnskyaa.f6rOkeW(th);
        } catch (Throwable th2) {
            Timeline_vOY1MgJ.efpUr(this.yzolvGg, new FVZOGnye(0, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void ETXmI() {
        rdD7DNZX7 wZgCypW2 = wZgCypW();
        if (wZgCypW2 == null) {
            return;
        }
        wZgCypW2.f6rOkeW();
        K9OlLG.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, VqSO4Lt, cIgPAVRt.ADIKda);
    }

    @Override // defpackage.J0NmOQ
    public final Object HFMOOd6dn() {
        return qLct9R1Ik();
    }

    public final void JDp16(FNuV1kd fNuV1kd) {
        Skjdi skjdi = this.ETXmI;
        LpWftIoY lpWftIoY = skjdi instanceof LpWftIoY ? (LpWftIoY) skjdi : null;
        wDcZsq(RHta768t.f6rOkeW, (lpWftIoY != null ? lpWftIoY.ETXmI : null) == fNuV1kd ? 4 : this.QVd7WzeM, null);
    }

    @Override // defpackage.Neb3bh
    public final boolean K9OlLG(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        do {
            atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (!(objectVolatile instanceof xOWCxum)) {
                return false;
            }
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, new IV7CAx(this, th, (objectVolatile instanceof d2cnsKyAA) || (objectVolatile instanceof LVYjUYW))));
        xOWCxum xowcxum = (xOWCxum) objectVolatile;
        if (xowcxum instanceof d2cnsKyAA) {
            ADIKda((d2cnsKyAA) objectVolatile, th);
        } else if (xowcxum instanceof LVYjUYW) {
            QVd7WzeM((LVYjUYW) objectVolatile, th);
        }
        if (!LjzdkTaiR()) {
            ETXmI();
        }
        yzolvGg(this.QVd7WzeM);
        return true;
    }

    public final boolean LjzdkTaiR() {
        return this.QVd7WzeM == 2 && ((LpWftIoY) this.ETXmI).ETXmI();
    }

    public Throwable LyrUgTu(GrnGlHY1B grnGlHY1B) {
        return grnGlHY1B.ADIKda();
    }

    public final void O6GpiiET(dLG4I dlg4i) {
        v1apS(new PoseTrack_hLKjRV1Af(1, dlg4i));
    }

    public final void QVd7WzeM(LVYjUYW lVYjUYW, Throwable th) {
        URTwCe9Pt uRTwCe9Pt = this.yzolvGg;
        int i = LyrUgTu.get(this) & 536870911;
        if (i == 536870911) {
            Analytics_xd5R7wH.UgSSdblux("The index for Segment.onCancellation(..) Net_is broken");
            return;
        }
        try {
            lVYjUYW.QVd7WzeM(i, uRTwCe9Pt);
        } catch (Throwable th2) {
            Timeline_vOY1MgJ.efpUr(uRTwCe9Pt, new FVZOGnye(0, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final Object VqSO4Lt() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        lbPc7RGt0 lbpc7rgt0;
        boolean LjzdkTaiR = LjzdkTaiR();
        do {
            atomicIntegerFieldUpdater = LyrUgTu;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("Already suspended");
                    return null;
                }
                if (LjzdkTaiR) {
                    nccOKIk2y();
                }
                Object qLct9R1Ik2 = qLct9R1Ik();
                if (qLct9R1Ik2 instanceof XVygzJb0X) {
                    throw ((XVygzJb0X) qLct9R1Ik2).f6rOkeW;
                }
                int i3 = this.QVd7WzeM;
                if ((i3 != 1 && i3 != 2) || (lbpc7rgt0 = (lbPc7RGt0) this.yzolvGg.O6GpiiET(Graphics_k91.VqSO4Lt)) == null || lbpc7rgt0.whjgU()) {
                    return l844Z(qLct9R1Ik2);
                }
                CancellationException ADIKda = lbpc7rgt0.ADIKda();
                whjgU(ADIKda);
                throw ADIKda;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (wZgCypW() == null) {
            rGxYDgGQl();
        }
        if (LjzdkTaiR) {
            nccOKIk2y();
        }
        return cHVQD.ADIKda;
    }

    public final void YjE2wtb2(Object obj, GDlMcAC gDlMcAC) {
        wDcZsq(obj, this.QVd7WzeM, gDlMcAC);
    }

    @Override // defpackage.Neb3bh
    public final void efpUr(Object obj) {
        yzolvGg(this.QVd7WzeM);
    }

    @Override // defpackage.J0NmOQ
    public final Skjdi ezDzCv6() {
        return this.ETXmI;
    }

    @Override // defpackage.hObgKq
    public final void f6rOkeW(LVYjUYW lVYjUYW, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = LyrUgTu;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                Analytics_xd5R7wH.UgSSdblux("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        v1apS(lVYjUYW);
    }

    @Override // defpackage.zTKH9M
    public final zTKH9M getCallerFrame() {
        Skjdi skjdi = this.ETXmI;
        if (skjdi instanceof zTKH9M) {
            return (zTKH9M) skjdi;
        }
        return null;
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return this.yzolvGg;
    }

    @Override // defpackage.J0NmOQ
    public final Object l844Z(Object obj) {
        return obj instanceof ossd5gK ? ((ossd5gK) obj).f6rOkeW : obj;
    }

    public final ba1 lfEweIeJ(Object obj, GDlMcAC gDlMcAC) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        ba1 ba1Var = EffectDef_q6Jrxn.f6rOkeW;
        do {
            atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (!(objectVolatile instanceof xOWCxum)) {
                return null;
            }
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, rDKpR1((xOWCxum) objectVolatile, obj, this.QVd7WzeM, gDlMcAC)));
        if (!LjzdkTaiR()) {
            ETXmI();
        }
        return ba1Var;
    }

    public final void nccOKIk2y() {
        Throwable LyrUgTu2;
        Skjdi skjdi = this.ETXmI;
        LpWftIoY lpWftIoY = skjdi instanceof LpWftIoY ? (LpWftIoY) skjdi : null;
        if (lpWftIoY == null || (LyrUgTu2 = lpWftIoY.LyrUgTu(this)) == null) {
            return;
        }
        ETXmI();
        K9OlLG(LyrUgTu2);
    }

    @Override // defpackage.Neb3bh
    public final ba1 pCMOplmOO(Object obj, GDlMcAC gDlMcAC) {
        return lfEweIeJ(obj, gDlMcAC);
    }

    public final Object qLct9R1Ik() {
        wZgCypW.getClass();
        return eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
    }

    public final rdD7DNZX7 rGxYDgGQl() {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) this.yzolvGg.O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 == null) {
            return null;
        }
        rdD7DNZX7 Je7HgT = EffectDef_gFtJR2g0.Je7HgT(lbpc7rgt0, true, new JHk8tbuKP(this));
        v9PYFr2V.u7AVZt5(K9OlLG, this, null, Je7HgT);
        return Je7HgT;
    }

    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        Throwable f6rOkeW = DataModel_YFwOZ.f6rOkeW(obj);
        if (f6rOkeW != null) {
            obj = new XVygzJb0X(f6rOkeW, false);
        }
        wDcZsq(obj, this.QVd7WzeM, null);
    }

    public final void rj2oTU() {
        rdD7DNZX7 rGxYDgGQl = rGxYDgGQl();
        if (rGxYDgGQl == null || (qLct9R1Ik() instanceof xOWCxum)) {
            return;
        }
        rGxYDgGQl.f6rOkeW();
        K9OlLG.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, VqSO4Lt, cIgPAVRt.ADIKda);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(u7AVZt5());
        sb.append('(');
        sb.append(EffectDef_AzTh91e.nRQYckxJL(this.ETXmI));
        sb.append("){");
        Object qLct9R1Ik2 = qLct9R1Ik();
        sb.append(qLct9R1Ik2 instanceof xOWCxum ? "Active" : qLct9R1Ik2 instanceof IV7CAx ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(EffectDef_AzTh91e.JDp16(this));
        return sb.toString();
    }

    public String u7AVZt5() {
        return "CancellableContinuation";
    }

    @Override // defpackage.J0NmOQ
    public final Throwable ul9uLJUM(Object obj) {
        Throwable ul9uLJUM = super.ul9uLJUM(obj);
        if (ul9uLJUM != null) {
            return ul9uLJUM;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x009a, code lost:
    
        kYyJL6z(r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009d, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v1apS(xOWCxum xowcxum) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (objectVolatile instanceof SO6lzhfSU) {
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, xowcxum)) {
                    return;
                }
            } else {
                if ((objectVolatile instanceof d2cnsKyAA) || (objectVolatile instanceof LVYjUYW)) {
                    break;
                }
                if (objectVolatile instanceof XVygzJb0X) {
                    XVygzJb0X xVygzJb0X = (XVygzJb0X) objectVolatile;
                    if (!XVygzJb0X.whjgU.compareAndSet(xVygzJb0X, 0, 1)) {
                        kYyJL6z(xowcxum, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof IV7CAx) {
                        Throwable th = xVygzJb0X.f6rOkeW;
                        if (xowcxum instanceof d2cnsKyAA) {
                            ADIKda((d2cnsKyAA) xowcxum, th);
                            return;
                        } else {
                            xowcxum.getClass();
                            QVd7WzeM((LVYjUYW) xowcxum, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof ossd5gK) {
                    ossd5gK ossd5gk = (ossd5gK) objectVolatile;
                    if (ossd5gk.whjgU != null) {
                        kYyJL6z(xowcxum, objectVolatile);
                        throw null;
                    }
                    if (xowcxum instanceof LVYjUYW) {
                        return;
                    }
                    xowcxum.getClass();
                    d2cnsKyAA d2cnskyaa = (d2cnsKyAA) xowcxum;
                    Throwable th2 = ossd5gk.l844Z;
                    if (th2 != null) {
                        ADIKda(d2cnskyaa, th2);
                        return;
                    } else if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, ossd5gK.f6rOkeW(ossd5gk, d2cnskyaa, null, 29))) {
                        return;
                    }
                } else {
                    if (xowcxum instanceof LVYjUYW) {
                        return;
                    }
                    xowcxum.getClass();
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, new ossd5gK(objectVolatile, (d2cnsKyAA) xowcxum, (GDlMcAC) null, (Throwable) null, 28))) {
                        return;
                    }
                }
            }
        }
    }

    public final void wDcZsq(Object obj, int i, GDlMcAC gDlMcAC) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        do {
            atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (!(objectVolatile instanceof xOWCxum)) {
                if (objectVolatile instanceof IV7CAx) {
                    IV7CAx iV7CAx = (IV7CAx) objectVolatile;
                    if (IV7CAx.ezDzCv6.compareAndSet(iV7CAx, 0, 1)) {
                        if (gDlMcAC != null) {
                            AAWjF6fH(gDlMcAC, iV7CAx.f6rOkeW, obj);
                            return;
                        }
                        return;
                    }
                }
                Analytics_hLre3N.QVd7WzeM(obj, "Already resumed, but proposed with update ");
                return;
            }
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, rDKpR1((xOWCxum) objectVolatile, obj, i, gDlMcAC)));
        if (!LjzdkTaiR()) {
            ETXmI();
        }
        yzolvGg(i);
    }

    public final boolean wG8XtF() {
        wZgCypW.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        long j = qLct9R1Ik;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof ossd5gK) && ((ossd5gK) objectVolatile).ul9uLJUM != null) {
            ETXmI();
            return false;
        }
        LyrUgTu.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, SO6lzhfSU.f6rOkeW);
        return true;
    }

    public final rdD7DNZX7 wZgCypW() {
        K9OlLG.getClass();
        return (rdD7DNZX7) eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt);
    }

    @Override // defpackage.J0NmOQ
    public final void whjgU(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (objectVolatile instanceof xOWCxum) {
                Analytics_xd5R7wH.UgSSdblux("Not completed");
                return;
            }
            if (objectVolatile instanceof XVygzJb0X) {
                return;
            }
            if (objectVolatile instanceof ossd5gK) {
                ossd5gK ossd5gk = (ossd5gK) objectVolatile;
                if (ossd5gk.l844Z != null) {
                    Analytics_xd5R7wH.UgSSdblux("Must be called at most once");
                    return;
                }
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, ossd5gK.f6rOkeW(ossd5gk, null, cancellationException, 15))) {
                    d2cnsKyAA d2cnskyaa = ossd5gk.whjgU;
                    if (d2cnskyaa != null) {
                        ADIKda(d2cnskyaa, cancellationException);
                    }
                    GDlMcAC gDlMcAC = ossd5gk.ezDzCv6;
                    if (gDlMcAC != null) {
                        AAWjF6fH(gDlMcAC, cancellationException, ossd5gk.f6rOkeW);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, new ossd5gK(objectVolatile, (d2cnsKyAA) null, (GDlMcAC) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    public final void yzolvGg(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = LyrUgTu;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("Already resumed");
                    return;
                }
                boolean Ads_z = i == 4;
                Skjdi skjdi = this.ETXmI;
                if (!Ads_z && (skjdi instanceof LpWftIoY)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.QVd7WzeM;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        LpWftIoY lpWftIoY = (LpWftIoY) skjdi;
                        FNuV1kd fNuV1kd = lpWftIoY.ETXmI;
                        URTwCe9Pt context = lpWftIoY.yzolvGg.getContext();
                        if (fNuV1kd.nccOKIk2y(context)) {
                            fNuV1kd.kYyJL6z(context, this);
                            return;
                        }
                        w72Vm f6rOkeW = ffyVhVy.f6rOkeW();
                        if (f6rOkeW.QVd7WzeM >= 4294967296L) {
                            f6rOkeW.YjE2wtb2(this);
                            return;
                        }
                        f6rOkeW.wDcZsq(true);
                        try {
                            EffectDef_kg2B870dM.rDKpR1(this, skjdi, true);
                            do {
                            } while (f6rOkeW.rDKpR1());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                EffectDef_kg2B870dM.rDKpR1(this, skjdi, Ads_z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }
}
