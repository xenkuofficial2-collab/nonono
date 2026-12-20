package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public class GrnGlHY1B implements lbPc7RGt0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater AAWjF6fH;
    public static final /* synthetic */ AtomicReferenceFieldUpdater ADIKda = AtomicReferenceFieldUpdater.newUpdater(GrnGlHY1B.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long ETXmI;
    public static final /* synthetic */ long QVd7WzeM;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        ETXmI = unsafe.objectFieldOffset(GrnGlHY1B.class.getDeclaredField("_state$volatile"));
        AAWjF6fH = AtomicReferenceFieldUpdater.newUpdater(GrnGlHY1B.class, Object.class, "_parentHandle$volatile");
        QVd7WzeM = unsafe.objectFieldOffset(GrnGlHY1B.class.getDeclaredField("_parentHandle$volatile"));
    }

    public GrnGlHY1B(boolean Ads_z) {
        this._state$volatile = Ads_z ? EffectDef_ts0.AAWjF6fH : EffectDef_ts0.ADIKda;
    }

    public static pC8bUDjS6 A05T2PMh(qJUVbflLJ qjuvbfllj) {
        while (qjuvbfllj.LyrUgTu()) {
            qjuvbfllj = qjuvbfllj.yzolvGg();
        }
        while (true) {
            qjuvbfllj = qjuvbfllj.ETXmI();
            if (!qjuvbfllj.LyrUgTu()) {
                if (qjuvbfllj instanceof pC8bUDjS6) {
                    return (pC8bUDjS6) qjuvbfllj;
                }
                if (qjuvbfllj instanceof dsxMWvDur) {
                    return null;
                }
            }
        }
    }

    public static String rinpGNjq6(Object obj) {
        if (!(obj instanceof NbLzCqi)) {
            return obj instanceof Xty5I ? ((Xty5I) obj).whjgU() ? "Active" : "New" : obj instanceof XVygzJb0X ? "Cancelled" : "Completed";
        }
        NbLzCqi nbLzCqi = (NbLzCqi) obj;
        return nbLzCqi.UgSSdblux() ? "Cancelling" : NbLzCqi.AAWjF6fH.get(nbLzCqi) != 0 ? "Completing" : "Active";
    }

    @Override // defpackage.URTwCe9Pt
    public final Object AAWjF6fH(HZG6iE9 hZG6iE9, Object obj) {
        return hZG6iE9.invoke(obj, this);
    }

    public String ABtCvv() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.lbPc7RGt0
    public final CancellationException ADIKda() {
        CancellationException cancellationException;
        Object DeqBrqJkz = DeqBrqJkz();
        if (DeqBrqJkz instanceof NbLzCqi) {
            Throwable l844Z = ((NbLzCqi) DeqBrqJkz).l844Z();
            if (l844Z == null) {
                Analytics_hLre3N.QVd7WzeM(this, "Job Net_is still new or active: ");
                return null;
            }
            String concat = getClass().getSimpleName().concat(" Net_is cancelling");
            cancellationException = l844Z instanceof CancellationException ? (CancellationException) l844Z : null;
            return cancellationException == null ? new xCzZZnJ(concat, l844Z, this) : cancellationException;
        }
        if (DeqBrqJkz instanceof Xty5I) {
            Analytics_hLre3N.QVd7WzeM(this, "Job Net_is still new or active: ");
            return null;
        }
        if (!(DeqBrqJkz instanceof XVygzJb0X)) {
            return new xCzZZnJ(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((XVygzJb0X) DeqBrqJkz).f6rOkeW;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new xCzZZnJ(wDcZsq(), th, this) : cancellationException;
    }

    public boolean BeCsUfuE() {
        return this instanceof HCQru4;
    }

    public final int CaRhJh1(Object obj) {
        boolean Ads_z = obj instanceof uho1HVB;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ADIKda;
        if (Ads_z) {
            if (((uho1HVB) obj).ADIKda) {
                return 0;
            }
            if (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, obj, EffectDef_ts0.AAWjF6fH)) {
                return -1;
            }
            nRQYckxJL();
            return 1;
        }
        if (!(obj instanceof TeF9l)) {
            return 0;
        }
        if (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, obj, ((TeF9l) obj).ADIKda)) {
            return -1;
        }
        nRQYckxJL();
        return 1;
    }

    public final Object DeqBrqJkz() {
        ADIKda.getClass();
        return eRfEIjhl.f6rOkeW.getObjectVolatile(this, ETXmI);
    }

    @Override // defpackage.lbPc7RGt0
    public final rdD7DNZX7 ETXmI(dLG4I dlg4i) {
        return NypfFTf(true, new CpRXRF(dlg4i));
    }

    public final Object EdgpIq(Object obj) {
        Object oi1me3gJ;
        do {
            oi1me3gJ = oi1me3gJ(DeqBrqJkz(), obj);
            if (oi1me3gJ == EffectDef_ts0.ul9uLJUM) {
                String str = "Job " + this + " Net_is already complete or completing, but Net_is being completed with " + obj;
                XVygzJb0X xVygzJb0X = obj instanceof XVygzJb0X ? (XVygzJb0X) obj : null;
                throw new IllegalStateException(str, xVygzJb0X != null ? xVygzJb0X.f6rOkeW : null);
            }
        } while (oi1me3gJ == EffectDef_ts0.UgSSdblux);
        return oi1me3gJ;
    }

    public final hp6ASe59j HyZdy() {
        AAWjF6fH.getClass();
        return (hp6ASe59j) eRfEIjhl.f6rOkeW.getObjectVolatile(this, QVd7WzeM);
    }

    public boolean IexGxNR() {
        return true;
    }

    public boolean JDp16(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return nccOKIk2y(th) && IexGxNR();
    }

    public void Je7HgT(Object obj) {
    }

    @Override // defpackage.lbPc7RGt0
    public final rdD7DNZX7 LjzdkTaiR(boolean Ads_z, boolean z2, SLua6ZE sLua6ZE) {
        return NypfFTf(z2, Ads_z ? new cen0Czhf(sLua6ZE) : new CpRXRF(sLua6ZE));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [TeF9l] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rdD7DNZX7 NypfFTf(boolean Ads_z, Dt3zE4z dt3zE4z) {
        cIgPAVRt cigpavrt;
        boolean l844Z;
        dt3zE4z.wZgCypW = this;
        while (true) {
            Object DeqBrqJkz = DeqBrqJkz();
            if (DeqBrqJkz instanceof uho1HVB) {
                uho1HVB uho1hvb = (uho1HVB) DeqBrqJkz;
                boolean z2 = uho1hvb.ADIKda;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ADIKda;
                if (!z2) {
                    dsxMWvDur dsxmwvdur = new dsxMWvDur();
                    if (!z2) {
                        dsxmwvdur = new TeF9l(dsxmwvdur);
                    }
                    v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, uho1hvb, dsxmwvdur);
                } else if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, DeqBrqJkz, dt3zE4z)) {
                    break;
                }
            } else {
                boolean z3 = DeqBrqJkz instanceof Xty5I;
                cigpavrt = cIgPAVRt.ADIKda;
                if (z3) {
                    Xty5I xty5I = (Xty5I) DeqBrqJkz;
                    dsxMWvDur ul9uLJUM = xty5I.ul9uLJUM();
                    if (ul9uLJUM == null) {
                        vm8bbaTX((Dt3zE4z) DeqBrqJkz);
                    } else {
                        if (dt3zE4z.VqSO4Lt()) {
                            NbLzCqi nbLzCqi = xty5I instanceof NbLzCqi ? (NbLzCqi) xty5I : null;
                            Throwable l844Z2 = nbLzCqi != null ? nbLzCqi.l844Z() : null;
                            if (l844Z2 == null) {
                                l844Z = ul9uLJUM.l844Z(dt3zE4z, 5);
                            } else if (Ads_z) {
                                dt3zE4z.qLct9R1Ik(l844Z2);
                                return cigpavrt;
                            }
                        } else {
                            l844Z = ul9uLJUM.l844Z(dt3zE4z, 1);
                        }
                        if (l844Z) {
                            break;
                        }
                    }
                } else if (Ads_z) {
                    Object DeqBrqJkz2 = DeqBrqJkz();
                    XVygzJb0X xVygzJb0X = DeqBrqJkz2 instanceof XVygzJb0X ? (XVygzJb0X) DeqBrqJkz2 : null;
                    dt3zE4z.qLct9R1Ik(xVygzJb0X != null ? xVygzJb0X.f6rOkeW : null);
                }
            }
        }
        return cigpavrt;
    }

    public final Throwable Nz1TwXGk(NbLzCqi nbLzCqi, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (nbLzCqi.UgSSdblux()) {
                return new xCzZZnJ(wDcZsq(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof m8mOYn) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof m8mOYn)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // defpackage.URTwCe9Pt
    public final qXZ6b O6GpiiET(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.LjzdkTaiR(this, uv2hve);
    }

    public final void QsFrG(hp6ASe59j hp6ase59j) {
        AAWjF6fH.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, QVd7WzeM, hp6ase59j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [TeF9l] */
    @Override // defpackage.lbPc7RGt0
    public final hp6ASe59j UgSSdblux(GrnGlHY1B grnGlHY1B) {
        pC8bUDjS6 pc8budjs6 = new pC8bUDjS6(grnGlHY1B);
        pc8budjs6.wZgCypW = this;
        while (true) {
            Object DeqBrqJkz = DeqBrqJkz();
            if (DeqBrqJkz instanceof uho1HVB) {
                uho1HVB uho1hvb = (uho1HVB) DeqBrqJkz;
                boolean Ads_z = uho1hvb.ADIKda;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ADIKda;
                if (!Ads_z) {
                    dsxMWvDur dsxmwvdur = new dsxMWvDur();
                    if (!Ads_z) {
                        dsxmwvdur = new TeF9l(dsxmwvdur);
                    }
                    v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, uho1hvb, dsxmwvdur);
                } else if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, DeqBrqJkz, pc8budjs6)) {
                    break;
                }
            } else {
                boolean z2 = DeqBrqJkz instanceof Xty5I;
                cIgPAVRt cigpavrt = cIgPAVRt.ADIKda;
                if (!z2) {
                    Object DeqBrqJkz2 = DeqBrqJkz();
                    XVygzJb0X xVygzJb0X = DeqBrqJkz2 instanceof XVygzJb0X ? (XVygzJb0X) DeqBrqJkz2 : null;
                    pc8budjs6.qLct9R1Ik(xVygzJb0X != null ? xVygzJb0X.f6rOkeW : null);
                    return cigpavrt;
                }
                dsxMWvDur ul9uLJUM = ((Xty5I) DeqBrqJkz).ul9uLJUM();
                if (ul9uLJUM == null) {
                    vm8bbaTX((Dt3zE4z) DeqBrqJkz);
                } else if (!ul9uLJUM.l844Z(pc8budjs6, 7)) {
                    boolean l844Z = ul9uLJUM.l844Z(pc8budjs6, 3);
                    Object DeqBrqJkz3 = DeqBrqJkz();
                    if (DeqBrqJkz3 instanceof NbLzCqi) {
                        r3 = ((NbLzCqi) DeqBrqJkz3).l844Z();
                    } else {
                        XVygzJb0X xVygzJb0X2 = DeqBrqJkz3 instanceof XVygzJb0X ? (XVygzJb0X) DeqBrqJkz3 : null;
                        if (xVygzJb0X2 != null) {
                            r3 = xVygzJb0X2.f6rOkeW;
                        }
                    }
                    pc8budjs6.qLct9R1Ik(r3);
                    if (l844Z) {
                        break;
                    }
                    return cigpavrt;
                }
            }
        }
        return pc8budjs6;
    }

    public final boolean UhKhm3qDn(Object obj) {
        Object oi1me3gJ;
        do {
            oi1me3gJ = oi1me3gJ(DeqBrqJkz(), obj);
            if (oi1me3gJ == EffectDef_ts0.ul9uLJUM) {
                return false;
            }
            if (oi1me3gJ == EffectDef_ts0.l844Z) {
                return true;
            }
        } while (oi1me3gJ == EffectDef_ts0.UgSSdblux);
        kYyJL6z(oi1me3gJ);
        return true;
    }

    public final void VIhQS3(dsxMWvDur dsxmwvdur, Throwable th) {
        dsxmwvdur.l844Z(new YIxa2Vss(4), 4);
        Object QVd7WzeM2 = dsxmwvdur.QVd7WzeM();
        QVd7WzeM2.getClass();
        FVZOGnye fVZOGnye = null;
        for (qJUVbflLJ qjuvbfllj = (qJUVbflLJ) QVd7WzeM2; !qjuvbfllj.equals(dsxmwvdur); qjuvbfllj = qjuvbfllj.ETXmI()) {
            if ((qjuvbfllj instanceof Dt3zE4z) && ((Dt3zE4z) qjuvbfllj).VqSO4Lt()) {
                try {
                    ((Dt3zE4z) qjuvbfllj).qLct9R1Ik(th);
                } catch (Throwable th2) {
                    if (fVZOGnye != null) {
                        AudioDecodeAAC_Merged.yzolvGg(fVZOGnye, th2);
                    } else {
                        fVZOGnye = new FVZOGnye(0, "Exception in completion handler " + qjuvbfllj + " for " + this, th2);
                    }
                }
            }
        }
        if (fVZOGnye != null) {
            vnhhF08tq(fVZOGnye);
        }
        YjE2wtb2(th);
    }

    public final boolean YjE2wtb2(Throwable th) {
        if (w1oFEcp8()) {
            return true;
        }
        boolean Ads_z = th instanceof CancellationException;
        hp6ASe59j HyZdy = HyZdy();
        return (HyZdy == null || HyZdy == cIgPAVRt.ADIKda) ? Ads_z : HyZdy.ezDzCv6(th) || Ads_z;
    }

    @Override // defpackage.lbPc7RGt0
    public void f6rOkeW(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new xCzZZnJ(wDcZsq(), null, this);
        }
        wG8XtF(cancellationException);
    }

    @Override // defpackage.qXZ6b
    public final uv2HvE getKey() {
        return Graphics_k91.VqSO4Lt;
    }

    @Override // defpackage.lbPc7RGt0
    public final boolean isCancelled() {
        Object DeqBrqJkz = DeqBrqJkz();
        if (DeqBrqJkz instanceof XVygzJb0X) {
            return true;
        }
        return (DeqBrqJkz instanceof NbLzCqi) && ((NbLzCqi) DeqBrqJkz).UgSSdblux();
    }

    public final Object j8bBm6Bc(NbLzCqi nbLzCqi, Object obj) {
        Throwable Nz1TwXGk;
        XVygzJb0X xVygzJb0X = obj instanceof XVygzJb0X ? (XVygzJb0X) obj : null;
        Throwable th = xVygzJb0X != null ? xVygzJb0X.f6rOkeW : null;
        synchronized (nbLzCqi) {
            nbLzCqi.UgSSdblux();
            ArrayList HFMOOd6dn = nbLzCqi.HFMOOd6dn(th);
            Nz1TwXGk = Nz1TwXGk(nbLzCqi, HFMOOd6dn);
            if (Nz1TwXGk != null && HFMOOd6dn.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(HFMOOd6dn.size()));
                int size = HFMOOd6dn.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = HFMOOd6dn.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != Nz1TwXGk && th2 != Nz1TwXGk && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AudioDecodeAAC_Merged.yzolvGg(Nz1TwXGk, th2);
                    }
                }
            }
        }
        if (Nz1TwXGk != null && Nz1TwXGk != th) {
            obj = new XVygzJb0X(Nz1TwXGk, false);
        }
        if (Nz1TwXGk != null && (YjE2wtb2(Nz1TwXGk) || nxY6Wnl(Nz1TwXGk))) {
            obj.getClass();
            XVygzJb0X.whjgU.compareAndSet((XVygzJb0X) obj, 0, 1);
        }
        Je7HgT(obj);
        v9PYFr2V.u7AVZt5(ADIKda, this, nbLzCqi, obj instanceof Xty5I ? new DR0mxsHQd((Xty5I) obj) : obj);
        rDKpR1(nbLzCqi, obj);
        return obj;
    }

    public final dsxMWvDur jFnKp(Xty5I xty5I) {
        dsxMWvDur ul9uLJUM = xty5I.ul9uLJUM();
        if (ul9uLJUM != null) {
            return ul9uLJUM;
        }
        if (xty5I instanceof uho1HVB) {
            return new dsxMWvDur();
        }
        if (xty5I instanceof Dt3zE4z) {
            vm8bbaTX((Dt3zE4z) xty5I);
            return null;
        }
        Analytics_hLre3N.QVd7WzeM(xty5I, "State should have list: ");
        return null;
    }

    public void kYyJL6z(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable lfEweIeJ(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        GrnGlHY1B grnGlHY1B = (GrnGlHY1B) obj;
        Object DeqBrqJkz = grnGlHY1B.DeqBrqJkz();
        if (DeqBrqJkz instanceof NbLzCqi) {
            cancellationException = ((NbLzCqi) DeqBrqJkz).l844Z();
        } else if (DeqBrqJkz instanceof XVygzJb0X) {
            cancellationException = ((XVygzJb0X) DeqBrqJkz).f6rOkeW;
        } else {
            if (DeqBrqJkz instanceof Xty5I) {
                Analytics_hLre3N.QVd7WzeM(DeqBrqJkz, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new xCzZZnJ("Parent job Net_is ".concat(rinpGNjq6(DeqBrqJkz)), cancellationException, grnGlHY1B) : cancellationException2;
    }

    public void nRQYckxJL() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r0 == defpackage.EffectDef_ts0.l844Z) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nccOKIk2y(Object obj) {
        ba1 ba1Var;
        Object obj2 = EffectDef_ts0.ul9uLJUM;
        if (BeCsUfuE()) {
            do {
                Object DeqBrqJkz = DeqBrqJkz();
                if (DeqBrqJkz instanceof Xty5I) {
                    if (DeqBrqJkz instanceof NbLzCqi) {
                        if (NbLzCqi.AAWjF6fH.get((NbLzCqi) DeqBrqJkz) != 0) {
                        }
                    }
                    obj2 = oi1me3gJ(DeqBrqJkz, new XVygzJb0X(lfEweIeJ(obj), false));
                }
                obj2 = EffectDef_ts0.ul9uLJUM;
                break;
            } while (obj2 == EffectDef_ts0.UgSSdblux);
        }
        if (obj2 == EffectDef_ts0.ul9uLJUM) {
            Throwable th = null;
            while (true) {
                Object DeqBrqJkz2 = DeqBrqJkz();
                if (!(DeqBrqJkz2 instanceof NbLzCqi)) {
                    if (!(DeqBrqJkz2 instanceof Xty5I)) {
                        ba1Var = EffectDef_ts0.HFMOOd6dn;
                        break;
                    }
                    if (th == null) {
                        th = lfEweIeJ(obj);
                    }
                    Xty5I xty5I = (Xty5I) DeqBrqJkz2;
                    if (xty5I.whjgU()) {
                        dsxMWvDur jFnKp = jFnKp(xty5I);
                        if (jFnKp != null) {
                            if (v9PYFr2V.u7AVZt5(ADIKda, this, xty5I, new NbLzCqi(jFnKp, th))) {
                                VIhQS3(jFnKp, th);
                                ba1Var = EffectDef_ts0.ul9uLJUM;
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        Object oi1me3gJ = oi1me3gJ(DeqBrqJkz2, new XVygzJb0X(th, false));
                        if (oi1me3gJ == EffectDef_ts0.ul9uLJUM) {
                            Analytics_hLre3N.QVd7WzeM(DeqBrqJkz2, "Cannot happen in ");
                            return false;
                        }
                        if (oi1me3gJ != EffectDef_ts0.UgSSdblux) {
                            obj2 = oi1me3gJ;
                            break;
                        }
                    }
                } else {
                    synchronized (DeqBrqJkz2) {
                        if (((NbLzCqi) DeqBrqJkz2).ezDzCv6() == EffectDef_ts0.pCMOplmOO) {
                            ba1Var = EffectDef_ts0.HFMOOd6dn;
                        } else {
                            boolean UgSSdblux = ((NbLzCqi) DeqBrqJkz2).UgSSdblux();
                            if (th == null) {
                                th = lfEweIeJ(obj);
                            }
                            ((NbLzCqi) DeqBrqJkz2).f6rOkeW(th);
                            Throwable l844Z = UgSSdblux ? null : ((NbLzCqi) DeqBrqJkz2).l844Z();
                            if (l844Z != null) {
                                VIhQS3(((NbLzCqi) DeqBrqJkz2).ADIKda, l844Z);
                            }
                            ba1Var = EffectDef_ts0.ul9uLJUM;
                        }
                    }
                }
            }
            obj2 = ba1Var;
        }
        if (obj2 != EffectDef_ts0.ul9uLJUM && obj2 != EffectDef_ts0.l844Z) {
            if (obj2 == EffectDef_ts0.HFMOOd6dn) {
                return false;
            }
            kYyJL6z(obj2);
            return true;
        }
        return true;
    }

    public boolean nxY6Wnl(Throwable th) {
        return false;
    }

    public final Object oi1me3gJ(Object obj, Object obj2) {
        if (!(obj instanceof Xty5I)) {
            return EffectDef_ts0.ul9uLJUM;
        }
        if (((obj instanceof uho1HVB) || (obj instanceof Dt3zE4z)) && !(obj instanceof pC8bUDjS6) && !(obj2 instanceof XVygzJb0X)) {
            Xty5I xty5I = (Xty5I) obj;
            if (!v9PYFr2V.u7AVZt5(ADIKda, this, xty5I, obj2 instanceof Xty5I ? new DR0mxsHQd((Xty5I) obj2) : obj2)) {
                return EffectDef_ts0.UgSSdblux;
            }
            Je7HgT(obj2);
            rDKpR1(xty5I, obj2);
            return obj2;
        }
        Xty5I xty5I2 = (Xty5I) obj;
        dsxMWvDur jFnKp = jFnKp(xty5I2);
        if (jFnKp == null) {
            return EffectDef_ts0.UgSSdblux;
        }
        NbLzCqi nbLzCqi = xty5I2 instanceof NbLzCqi ? (NbLzCqi) xty5I2 : null;
        if (nbLzCqi == null) {
            nbLzCqi = new NbLzCqi(jFnKp, null);
        }
        synchronized (nbLzCqi) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = NbLzCqi.AAWjF6fH;
            if (atomicIntegerFieldUpdater.get(nbLzCqi) != 0) {
                return EffectDef_ts0.ul9uLJUM;
            }
            atomicIntegerFieldUpdater.set(nbLzCqi, 1);
            if (nbLzCqi != xty5I2 && !v9PYFr2V.u7AVZt5(ADIKda, this, xty5I2, nbLzCqi)) {
                return EffectDef_ts0.UgSSdblux;
            }
            boolean UgSSdblux = nbLzCqi.UgSSdblux();
            XVygzJb0X xVygzJb0X = obj2 instanceof XVygzJb0X ? (XVygzJb0X) obj2 : null;
            if (xVygzJb0X != null) {
                nbLzCqi.f6rOkeW(xVygzJb0X.f6rOkeW);
            }
            Throwable l844Z = UgSSdblux ? null : nbLzCqi.l844Z();
            if (l844Z != null) {
                VIhQS3(jFnKp, l844Z);
            }
            pC8bUDjS6 A05T2PMh = A05T2PMh(jFnKp);
            if (A05T2PMh != null && tGbU5au(nbLzCqi, A05T2PMh, obj2)) {
                return EffectDef_ts0.l844Z;
            }
            jFnKp.l844Z(new YIxa2Vss(2), 2);
            pC8bUDjS6 A05T2PMh2 = A05T2PMh(jFnKp);
            return (A05T2PMh2 == null || !tGbU5au(nbLzCqi, A05T2PMh2, obj2)) ? j8bBm6Bc(nbLzCqi, obj2) : EffectDef_ts0.l844Z;
        }
    }

    public final void rDKpR1(Xty5I xty5I, Object obj) {
        hp6ASe59j HyZdy = HyZdy();
        if (HyZdy != null) {
            HyZdy.f6rOkeW();
            QsFrG(cIgPAVRt.ADIKda);
        }
        FVZOGnye fVZOGnye = null;
        XVygzJb0X xVygzJb0X = obj instanceof XVygzJb0X ? (XVygzJb0X) obj : null;
        Throwable th = xVygzJb0X != null ? xVygzJb0X.f6rOkeW : null;
        if (xty5I instanceof Dt3zE4z) {
            try {
                ((Dt3zE4z) xty5I).qLct9R1Ik(th);
                return;
            } catch (Throwable th2) {
                vnhhF08tq(new FVZOGnye(0, "Exception in completion handler " + xty5I + " for " + this, th2));
                return;
            }
        }
        dsxMWvDur ul9uLJUM = xty5I.ul9uLJUM();
        if (ul9uLJUM != null) {
            ul9uLJUM.l844Z(new YIxa2Vss(1), 1);
            Object QVd7WzeM2 = ul9uLJUM.QVd7WzeM();
            QVd7WzeM2.getClass();
            for (qJUVbflLJ qjuvbfllj = (qJUVbflLJ) QVd7WzeM2; !qjuvbfllj.equals(ul9uLJUM); qjuvbfllj = qjuvbfllj.ETXmI()) {
                if (qjuvbfllj instanceof Dt3zE4z) {
                    try {
                        ((Dt3zE4z) qjuvbfllj).qLct9R1Ik(th);
                    } catch (Throwable th3) {
                        if (fVZOGnye != null) {
                            AudioDecodeAAC_Merged.yzolvGg(fVZOGnye, th3);
                        } else {
                            fVZOGnye = new FVZOGnye(0, "Exception in completion handler " + qjuvbfllj + " for " + this, th3);
                        }
                    }
                }
            }
            if (fVZOGnye != null) {
                vnhhF08tq(fVZOGnye);
            }
        }
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt rGxYDgGQl(URTwCe9Pt uRTwCe9Pt) {
        return EffectDef_P7QN3tBz.IexGxNR(this, uRTwCe9Pt);
    }

    @Override // defpackage.lbPc7RGt0
    public final boolean start() {
        int CaRhJh1;
        do {
            CaRhJh1 = CaRhJh1(DeqBrqJkz());
            if (CaRhJh1 == 0) {
                return false;
            }
        } while (CaRhJh1 != 1);
        return true;
    }

    public final boolean tGbU5au(NbLzCqi nbLzCqi, pC8bUDjS6 pc8budjs6, Object obj) {
        while (EffectDef_gFtJR2g0.Je7HgT(pc8budjs6.K9OlLG, false, new NlhAHLr(this, nbLzCqi, pc8budjs6, obj)) == cIgPAVRt.ADIKda) {
            pc8budjs6 = A05T2PMh(pc8budjs6);
            if (pc8budjs6 == null) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ABtCvv() + '{' + rinpGNjq6(DeqBrqJkz()) + '}');
        sb.append('@');
        sb.append(EffectDef_AzTh91e.JDp16(this));
        return sb.toString();
    }

    public void u7AVZt5(Object obj) {
        kYyJL6z(obj);
    }

    public final void udFZ2CUi(lbPc7RGt0 lbpc7rgt0) {
        cIgPAVRt cigpavrt = cIgPAVRt.ADIKda;
        if (lbpc7rgt0 == null) {
            QsFrG(cigpavrt);
            return;
        }
        lbpc7rgt0.start();
        hp6ASe59j UgSSdblux = lbpc7rgt0.UgSSdblux(this);
        QsFrG(UgSSdblux);
        if (DeqBrqJkz() instanceof Xty5I) {
            return;
        }
        UgSSdblux.f6rOkeW();
        QsFrG(cigpavrt);
    }

    @Override // defpackage.lbPc7RGt0
    public final Object v1apS(ZoQjxgQI zoQjxgQI) {
        Object DeqBrqJkz;
        RHta768t rHta768t;
        do {
            DeqBrqJkz = DeqBrqJkz();
            boolean Ads_z = DeqBrqJkz instanceof Xty5I;
            rHta768t = RHta768t.f6rOkeW;
            if (!Ads_z) {
                EffectDef_gFtJR2g0.DeqBrqJkz(zoQjxgQI.getContext());
                return rHta768t;
            }
        } while (CaRhJh1(DeqBrqJkz) < 0);
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(zoQjxgQI));
        fphcpxco.rj2oTU();
        fphcpxco.v1apS(new PoseTrack_hLKjRV1Af(2, EffectDef_gFtJR2g0.Je7HgT(this, true, new GnNkxcHY(fphcpxco))));
        Object VqSO4Lt = fphcpxco.VqSO4Lt();
        cHVQD chvqd = cHVQD.ADIKda;
        if (VqSO4Lt != chvqd) {
            VqSO4Lt = rHta768t;
        }
        return VqSO4Lt == chvqd ? VqSO4Lt : rHta768t;
    }

    public final void vm8bbaTX(Dt3zE4z dt3zE4z) {
        dt3zE4z.HFMOOd6dn(new dsxMWvDur());
        v9PYFr2V.u7AVZt5(ADIKda, this, dt3zE4z, dt3zE4z.ETXmI());
    }

    public void vnhhF08tq(FVZOGnye fVZOGnye) {
        throw fVZOGnye;
    }

    public boolean w1oFEcp8() {
        return this instanceof F7DaH;
    }

    public String wDcZsq() {
        return "Job was cancelled";
    }

    public void wG8XtF(CancellationException cancellationException) {
        nccOKIk2y(cancellationException);
    }

    @Override // defpackage.lbPc7RGt0
    public boolean whjgU() {
        Object DeqBrqJkz = DeqBrqJkz();
        return (DeqBrqJkz instanceof Xty5I) && ((Xty5I) DeqBrqJkz).whjgU();
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt yzolvGg(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.wDcZsq(this, uv2hve);
    }
}
