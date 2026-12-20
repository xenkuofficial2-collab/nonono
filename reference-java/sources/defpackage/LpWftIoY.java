package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class LpWftIoY extends J0NmOQ implements zTKH9M, Skjdi {
    public static final /* synthetic */ AtomicReferenceFieldUpdater K9OlLG = AtomicReferenceFieldUpdater.newUpdater(LpWftIoY.class, Object.class, "_reusableCancellableContinuation$volatile");
    public static final /* synthetic */ long VqSO4Lt = eRfEIjhl.f6rOkeW.objectFieldOffset(LpWftIoY.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    public final FNuV1kd ETXmI;
    public Object LyrUgTu;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final Object wZgCypW;
    public final ZoQjxgQI yzolvGg;

    public LpWftIoY(FNuV1kd fNuV1kd, ZoQjxgQI zoQjxgQI) {
        super(-1);
        this.ETXmI = fNuV1kd;
        this.yzolvGg = zoQjxgQI;
        this.LyrUgTu = EffectDef_ahYTF0COw.whjgU;
        this.wZgCypW = EffectDef_dw.rinpGNjq6(zoQjxgQI.getContext());
    }

    public final PoseTrack_fPHcPXCO AAWjF6fH() {
        ba1 ba1Var = EffectDef_ahYTF0COw.ezDzCv6;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K9OlLG;
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = eRfEIjhl.f6rOkeW;
            long j = VqSO4Lt;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, ba1Var);
                return null;
            }
            if (objectVolatile instanceof PoseTrack_fPHcPXCO) {
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, ba1Var)) {
                    return (PoseTrack_fPHcPXCO) objectVolatile;
                }
            } else if (objectVolatile != ba1Var && !(objectVolatile instanceof Throwable)) {
                Analytics_hLre3N.QVd7WzeM(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
    }

    public final void ADIKda() {
        do {
            K9OlLG.getClass();
        } while (eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt) == EffectDef_ahYTF0COw.ezDzCv6);
    }

    public final boolean ETXmI() {
        K9OlLG.getClass();
        return eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt) != null;
    }

    @Override // defpackage.J0NmOQ
    public final Object HFMOOd6dn() {
        Object obj = this.LyrUgTu;
        this.LyrUgTu = EffectDef_ahYTF0COw.whjgU;
        return obj;
    }

    public final Throwable LyrUgTu(PoseTrack_fPHcPXCO fphcpxco) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ba1 ba1Var;
        do {
            atomicReferenceFieldUpdater = K9OlLG;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt);
            ba1Var = EffectDef_ahYTF0COw.ezDzCv6;
            if (objectVolatile != ba1Var) {
                if (!(objectVolatile instanceof Throwable)) {
                    Analytics_hLre3N.QVd7WzeM(objectVolatile, "Inconsistent state ");
                    return null;
                }
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, null)) {
                    return (Throwable) objectVolatile;
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, ba1Var, fphcpxco));
        return null;
    }

    public final PoseTrack_fPHcPXCO QVd7WzeM() {
        K9OlLG.getClass();
        Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt);
        if (objectVolatile instanceof PoseTrack_fPHcPXCO) {
            return (PoseTrack_fPHcPXCO) objectVolatile;
        }
        return null;
    }

    @Override // defpackage.J0NmOQ
    public final Skjdi ezDzCv6() {
        return this;
    }

    @Override // defpackage.zTKH9M
    public final zTKH9M getCallerFrame() {
        return this.yzolvGg;
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return this.yzolvGg.getContext();
    }

    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        Throwable f6rOkeW = DataModel_YFwOZ.f6rOkeW(obj);
        Object xVygzJb0X = f6rOkeW == null ? obj : new XVygzJb0X(f6rOkeW, false);
        ZoQjxgQI zoQjxgQI = this.yzolvGg;
        URTwCe9Pt context = zoQjxgQI.getContext();
        FNuV1kd fNuV1kd = this.ETXmI;
        if (fNuV1kd.nccOKIk2y(context)) {
            this.LyrUgTu = xVygzJb0X;
            this.QVd7WzeM = 0;
            fNuV1kd.kYyJL6z(zoQjxgQI.getContext(), this);
            return;
        }
        w72Vm f6rOkeW2 = ffyVhVy.f6rOkeW();
        if (f6rOkeW2.QVd7WzeM >= 4294967296L) {
            this.LyrUgTu = xVygzJb0X;
            this.QVd7WzeM = 0;
            f6rOkeW2.YjE2wtb2(this);
            return;
        }
        f6rOkeW2.wDcZsq(true);
        try {
            URTwCe9Pt context2 = zoQjxgQI.getContext();
            Object tGbU5au = EffectDef_dw.tGbU5au(context2, this.wZgCypW);
            try {
                zoQjxgQI.resumeWith(obj);
                while (f6rOkeW2.rDKpR1()) {
                }
            } finally {
                EffectDef_dw.nRQYckxJL(context2, tGbU5au);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.ETXmI + ", " + EffectDef_AzTh91e.nRQYckxJL(this.yzolvGg) + ']';
    }

    public final boolean yzolvGg(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K9OlLG;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, VqSO4Lt);
            ba1 ba1Var = EffectDef_ahYTF0COw.ezDzCv6;
            if (EffectDef_kpF3wsvz.efpUr(objectVolatile, ba1Var)) {
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, ba1Var, th)) {
                    return true;
                }
            } else {
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, null)) {
                    return false;
                }
            }
        }
    }
}
