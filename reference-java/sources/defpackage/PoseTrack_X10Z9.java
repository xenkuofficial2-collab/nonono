package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import androidx.compose.material3.internal.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_X10Z9 extends ml5g8EE implements dLG4I {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_X10Z9(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(1, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                return new PoseTrack_X10Z9((WorkMgr_xPpWBp) this.QVd7WzeM, (GDlMcAC) obj, skjdi, 0);
            case 1:
                return new PoseTrack_X10Z9((UI_gBDjz6Grt) this.QVd7WzeM, (HwvrvC6) obj, skjdi, 1);
            case 2:
                return new PoseTrack_X10Z9((NI5BUy) this.QVd7WzeM, (F6UisvMh) obj, skjdi, 2);
            default:
                return new PoseTrack_X10Z9((gJtZui6) obj, skjdi);
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = (Skjdi) obj;
        switch (i) {
        }
        return ((PoseTrack_X10Z9) create(skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        ActionMode actionMode;
        UI_INEnK iNEnK;
        Throwable th;
        D7zN8 d7zN8;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj2 = this.ETXmI;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 != 0) {
                    if (i2 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                WorkMgr_xPpWBp xppwbp = (WorkMgr_xPpWBp) this.QVd7WzeM;
                ywBIk ywbik = new ywBIk(xppwbp, 3);
                WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4((GDlMcAC) obj2, xppwbp, skjdi, 3);
                this.AAWjF6fH = 1;
                return MediaCodec_X5PRUel.f6rOkeW(ywbik, akL4EL2G4, this) == chvqd ? chvqd : rHta768t;
            case 1:
                UI_gBDjz6Grt gbdjz6grt = (UI_gBDjz6Grt) this.QVd7WzeM;
                PoseTrack_wEPXO wepxo = gbdjz6grt.l844Z;
                View view = gbdjz6grt.f6rOkeW;
                int i3 = this.AAWjF6fH;
                try {
                    if (i3 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        dCNUUu dcnuuu = new dCNUUu();
                        HwvrvC6 hwvrvC6 = (HwvrvC6) obj2;
                        int i4 = 0;
                        UI_INEnK iNEnK2 = new UI_INEnK(dcnuuu, new bnN0lI0vq(gbdjz6grt, hwvrvC6, 0), new bnN0lI0vq(gbdjz6grt, hwvrvC6, 1), view);
                        dLG4I dlg4i = gbdjz6grt.whjgU;
                        if (dlg4i != null && (iNEnK = (UI_INEnK) dlg4i.invoke(iNEnK2)) != null) {
                            iNEnK2 = iNEnK;
                        }
                        Looper myLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (myLooper != (handler != null ? handler.getLooper() : null)) {
                            eqYVbwT eqyvbwt = gbdjz6grt.ADIKda;
                            if (eqyvbwt == null) {
                                eqyvbwt = new eqYVbwT(i4, gbdjz6grt, iNEnK2, dcnuuu);
                                gbdjz6grt.ADIKda = eqyvbwt;
                            }
                            view.post(eqyvbwt);
                        } else {
                            ActionMode startActionMode = view.startActionMode(new UI_XM2aQ(iNEnK2), 1);
                            if (startActionMode == null) {
                                return rHta768t;
                            }
                            gbdjz6grt.pCMOplmOO = startActionMode;
                        }
                        this.AAWjF6fH = 1;
                        aUIWPV auiwpv = dcnuuu.f6rOkeW;
                        auiwpv.getClass();
                        Object lfEweIeJ = aUIWPV.lfEweIeJ(auiwpv, this);
                        if (lfEweIeJ != chvqd) {
                            lfEweIeJ = rHta768t;
                        }
                        if (lfEweIeJ == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i3 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                    eqYVbwT eqyvbwt2 = gbdjz6grt.ADIKda;
                    if (eqyvbwt2 != null) {
                        view.removeCallbacks(eqyvbwt2);
                    }
                    gbdjz6grt.pCMOplmOO = null;
                    return rHta768t;
                } finally {
                    wepxo.f6rOkeW();
                    actionMode = gbdjz6grt.pCMOplmOO;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                    eqYVbwT eqyvbwt3 = gbdjz6grt.ADIKda;
                    if (eqyvbwt3 != null) {
                        view.removeCallbacks(eqyvbwt3);
                    }
                    gbdjz6grt.pCMOplmOO = null;
                }
            case 2:
                F6UisvMh f6UisvMh = (F6UisvMh) obj2;
                DataModel_V5wTnZ v5wTnZ = ((NI5BUy) this.QVd7WzeM).ezDzCv6;
                int i5 = this.AAWjF6fH;
                try {
                    if (i5 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        v5wTnZ.setValue(f6UisvMh);
                        this.AAWjF6fH = 1;
                        aUIWPV auiwpv2 = f6UisvMh.whjgU;
                        auiwpv2.getClass();
                        Object lfEweIeJ2 = aUIWPV.lfEweIeJ(auiwpv2, this);
                        if (lfEweIeJ2 != chvqd) {
                            lfEweIeJ2 = rHta768t;
                        }
                        if (lfEweIeJ2 == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i5 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    return rHta768t;
                } finally {
                    v5wTnZ.setValue(null);
                }
            default:
                gJtZui6 gjtzui6 = (gJtZui6) obj2;
                int i6 = this.AAWjF6fH;
                try {
                } catch (Throwable th2) {
                    mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
                    this.QVd7WzeM = th2;
                    this.AAWjF6fH = 2;
                    Object whjgU = HFMOOd6dn.whjgU(this);
                    if (whjgU == chvqd) {
                        return chvqd;
                    }
                    obj = whjgU;
                    th = th2;
                }
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    obj = gJtZui6.UgSSdblux(gjtzui6, true, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = (Throwable) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        d7zN8 = new a0bKh(((Number) obj).intValue(), th);
                        return new DataModel_yluye(d7zN8, Boolean.TRUE);
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                d7zN8 = (D7zN8) obj;
                return new DataModel_yluye(d7zN8, Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_X10Z9(gJtZui6 gjtzui6, Skjdi skjdi) {
        super(1, skjdi);
        this.ADIKda = 3;
        this.ETXmI = gjtzui6;
    }
}
