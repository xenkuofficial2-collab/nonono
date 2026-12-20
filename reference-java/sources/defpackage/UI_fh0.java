package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.FrameLayout;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class UI_fh0 extends Ads_yh {
    public final UI_vl0 AAWjF6fH;
    public final Context ADIKda;
    public final hh0 ETXmI;
    public final da0 K9OlLG;
    public final ln0 LyrUgTu;
    public final String QVd7WzeM;
    public UI_yx VqSO4Lt;
    public final vQk05GH wZgCypW;
    public c12 yzolvGg;

    public UI_fh0(Context context, c12 c12Var, String str, UI_vl0 vl0Var, hh0 hh0Var, vQk05GH vqk05gh, da0 da0Var) {
        this.ADIKda = context;
        this.AAWjF6fH = vl0Var;
        this.yzolvGg = c12Var;
        this.QVd7WzeM = str;
        this.ETXmI = hh0Var;
        this.LyrUgTu = vl0Var.QVd7WzeM;
        this.wZgCypW = vqk05gh;
        this.K9OlLG = da0Var;
        vl0Var.pCMOplmOO.ojng3(this, vl0Var.whjgU);
    }

    @Override // defpackage.mi
    public final void ADIKda() {
    }

    @Override // defpackage.mi
    public final synchronized x90 EdgpIq() {
        GLRender_Nah0nt.wZgCypW("getVideoController must be called from the main thread.");
        UI_yx yxVar = this.VqSO4Lt;
        x90 x90Var = null;
        if (yxVar == null) {
            return null;
        }
        try {
            x90Var = yxVar.K9OlLG.f6rOkeW();
        } catch (on0 unused) {
        }
        return x90Var;
    }

    @Override // defpackage.mi
    public final void H1QG77gck() {
        GLRender_Nah0nt.wZgCypW("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final synchronized String HyZdy() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.mi
    public final void IeSHm(String str) {
    }

    @Override // defpackage.mi
    public final void IexGxNR() {
    }

    @Override // defpackage.mi
    public final void IlzY9q(boolean Ads_z) {
    }

    @Override // defpackage.mi
    public final void JN3AEsbZ(k52 k52Var) {
    }

    @Override // defpackage.mi
    public final synchronized void JiFoXN1(c12 c12Var) {
        UI_zs zsVar;
        GLRender_Nah0nt.wZgCypW("setAdSize must be called on the main UI thread.");
        this.LyrUgTu.whjgU = c12Var;
        this.yzolvGg = c12Var;
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar != null) {
            FrameLayout frameLayout = this.AAWjF6fH.UgSSdblux;
            if (frameLayout != null && (zsVar = yxVar.LyrUgTu) != null) {
                zsVar.OOSfM96gc(C9ZOf8Kr8.f6rOkeW(c12Var));
                frameLayout.setMinimumHeight(c12Var.QVd7WzeM);
                frameLayout.setMinimumWidth(c12Var.LyrUgTu);
                yxVar.O6GpiiET = c12Var;
            }
        }
    }

    @Override // defpackage.mi
    public final synchronized String LjzdkTaiR() {
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar == null) {
            return null;
        }
        return yxVar.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final synchronized String LyrUgTu() {
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar == null) {
            return null;
        }
        return yxVar.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final synchronized long M2b6zB() {
        q00 q00Var;
        UI_yx yxVar = this.VqSO4Lt;
        return (yxVar == null || (q00Var = yxVar.AAWjF6fH) == null) ? this.LyrUgTu.O6GpiiET.get() : q00Var.f6rOkeW.get();
    }

    @Override // defpackage.mi
    public final synchronized boolean NrZbcH(sw1 sw1Var) {
        c12 c12Var = this.yzolvGg;
        synchronized (this) {
            ln0 ln0Var = this.LyrUgTu;
            ln0Var.whjgU = c12Var;
            ln0Var.VqSO4Lt = this.yzolvGg.v1apS;
        }
        return kwUGX(sw1Var);
        return kwUGX(sw1Var);
    }

    @Override // defpackage.mi
    public final m9 Nz1TwXGk() {
        return this.ETXmI.wZgCypW();
    }

    @Override // defpackage.mi
    public final synchronized boolean O6GpiiET() {
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar != null) {
            if (yxVar.whjgU.tbvUv) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mi
    public final synchronized void Oniv55y(Ads_su suVar) {
        GLRender_Nah0nt.wZgCypW("setCorrelationIdProvider must be called on the main UI thread");
        this.LyrUgTu.kYyJL6z = suVar;
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
        if (RWmEqU2p()) {
            GLRender_Nah0nt.wZgCypW("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!f50Var.ezDzCv6()) {
                this.K9OlLG.whjgU();
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(3);
        }
        this.ETXmI.QVd7WzeM.set(f50Var);
    }

    @Override // defpackage.mi
    public final synchronized void QVd7WzeM() {
        GLRender_Nah0nt.wZgCypW("recordManualImpression must be called on the main UI thread.");
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar != null) {
            d40 d40Var = yxVar.qLct9R1Ik;
            synchronized (d40Var) {
                d40Var.jjkMY231E(un.rGxYDgGQl);
            }
        }
    }

    public final boolean RWmEqU2p() {
        boolean Ads_z;
        if (((Boolean) yd.UgSSdblux.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                Ads_z = true;
                return this.wZgCypW.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue() || !Ads_z;
            }
        }
        Ads_z = false;
        if (this.wZgCypW.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue()) {
        }
    }

    @Override // defpackage.mi
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.mi
    public final synchronized void VlVBNV4cW(dd ddVar) {
        GLRender_Nah0nt.wZgCypW("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.AAWjF6fH.HFMOOd6dn = ddVar;
    }

    @Override // defpackage.mi
    public final void VqSO4Lt() {
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
        if (RWmEqU2p()) {
            GLRender_Nah0nt.wZgCypW("setAdListener must be called on the main UI thread.");
        }
        this.ETXmI.ADIKda.set(m9Var);
    }

    @Override // defpackage.mi
    public final void eqTAAq9U7() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[DONT_GENERATE] */
    @Override // defpackage.mi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void ezDzCv6() {
        UI_yx yxVar;
        try {
            if (((Boolean) yd.pCMOplmOO.udFZ2CUi()).booleanValue()) {
                qc qcVar = PoseTrack_tc.IALHzKX;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    if (this.wZgCypW.QVd7WzeM < ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.poCzwR)).intValue()) {
                    }
                    yxVar = this.VqSO4Lt;
                    if (yxVar == null) {
                        u10 u10Var = yxVar.ezDzCv6;
                        u10Var.getClass();
                        u10Var.jjkMY231E(new js0(null));
                        return;
                    }
                    return;
                }
            }
            GLRender_Nah0nt.wZgCypW("resume must be called on the main UI thread.");
            yxVar = this.VqSO4Lt;
            if (yxVar == null) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        if (RWmEqU2p()) {
            GLRender_Nah0nt.wZgCypW("getAdFrame must be called on the main UI thread.");
        }
        return new Pb4JcqXq(this.AAWjF6fH.UgSSdblux);
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
        if (RWmEqU2p()) {
            GLRender_Nah0nt.wZgCypW("setAppEventListener must be called on the main UI thread.");
        }
        this.ETXmI.rj2oTU(nsVar);
    }

    @Override // defpackage.mi
    public final synchronized boolean jFnKp() {
        return this.AAWjF6fH.whjgU();
    }

    public final synchronized boolean kwUGX(sw1 sw1Var) {
        try {
            if (RWmEqU2p()) {
                GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            Context context = this.ADIKda;
            if (!UI_d22.pCMOplmOO(context) || sw1Var.efpUr != null) {
                BitmapEffectRenderer_Merged.A05T2PMh(context, sw1Var.LyrUgTu);
                return this.AAWjF6fH.f6rOkeW(sw1Var, this.QVd7WzeM, null, new yc0(3, this));
            }
            int i = s90.whjgU;
            s90.ul9uLJUM("Failed to load the ad because app ID Net_is missing.");
            hh0 hh0Var = this.ETXmI;
            if (hh0Var != null) {
                hh0Var.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(4, null, null));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final synchronized void m4bYvCvjS(mr0 mr0Var) {
        try {
            if (RWmEqU2p()) {
                GLRender_Nah0nt.wZgCypW("setVideoOptions must be called on the main UI thread.");
            }
            this.LyrUgTu.ul9uLJUM = mr0Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
        if (RWmEqU2p()) {
            GLRender_Nah0nt.wZgCypW("setAdListener must be called on the main UI thread.");
        }
        jh0 jh0Var = this.AAWjF6fH.l844Z;
        synchronized (jh0Var) {
            jh0Var.ADIKda = q7Var;
        }
    }

    @Override // defpackage.mi
    public final synchronized l80 nccOKIk2y() {
        UI_yx yxVar;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZsjSaqg)).booleanValue() && (yxVar = this.VqSO4Lt) != null) {
            return yxVar.UgSSdblux;
        }
        return null;
    }

    @Override // defpackage.mi
    public final void oths3(PXDHu pXDHu) {
    }

    @Override // defpackage.mi
    public final Bundle pCMOplmOO() {
        GLRender_Nah0nt.wZgCypW("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // defpackage.mi
    public final void pKfbhz1(v9 v9Var) {
    }

    @Override // defpackage.mi
    public final void qLct9R1Ik() {
    }

    @Override // defpackage.mi
    public final synchronized void qoO48dx(boolean Ads_z) {
        try {
            if (RWmEqU2p()) {
                GLRender_Nah0nt.wZgCypW("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.LyrUgTu.l844Z = Ads_z;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final synchronized void rhcemTaC(long j) {
        q00 q00Var;
        this.LyrUgTu.O6GpiiET.set(j);
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar == null || (q00Var = yxVar.AAWjF6fH) == null) {
            return;
        }
        q00Var.f6rOkeW(j);
    }

    @Override // defpackage.mi
    public final ns u7AVZt5() {
        ns nsVar;
        hh0 hh0Var = this.ETXmI;
        synchronized (hh0Var) {
            nsVar = (ns) hh0Var.AAWjF6fH.get();
        }
        return nsVar;
    }

    @Override // defpackage.mi
    public final void v3ytl(yv yvVar) {
    }

    @Override // defpackage.mi
    public final void veVFw0SX(Ads_xn xnVar) {
    }

    @Override // defpackage.mi
    public final void vw9q9qHLp(sw1 sw1Var, yc ycVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    @Override // defpackage.mi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void wG8XtF() {
        UI_yx yxVar;
        try {
            if (((Boolean) yd.l844Z.udFZ2CUi()).booleanValue()) {
                qc qcVar = PoseTrack_tc.ShT7yzZT5;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    if (this.wZgCypW.QVd7WzeM < ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.poCzwR)).intValue()) {
                    }
                    yxVar = this.VqSO4Lt;
                    if (yxVar == null) {
                        u10 u10Var = yxVar.ezDzCv6;
                        u10Var.getClass();
                        u10Var.jjkMY231E(new xPgZWIjS(null, 4));
                        return;
                    }
                    return;
                }
            }
            GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
            yxVar = this.VqSO4Lt;
            if (yxVar == null) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[DONT_GENERATE] */
    @Override // defpackage.mi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void whjgU() {
        UI_yx yxVar;
        try {
            if (((Boolean) yd.HFMOOd6dn.udFZ2CUi()).booleanValue()) {
                qc qcVar = PoseTrack_tc.ZlL054B;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    if (this.wZgCypW.QVd7WzeM < ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.poCzwR)).intValue()) {
                    }
                    yxVar = this.VqSO4Lt;
                    if (yxVar == null) {
                        u10 u10Var = yxVar.ezDzCv6;
                        u10Var.getClass();
                        u10Var.jjkMY231E(new t10(null));
                        return;
                    }
                    return;
                }
            }
            GLRender_Nah0nt.wZgCypW("pause must be called on the main UI thread.");
            yxVar = this.VqSO4Lt;
            if (yxVar == null) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final synchronized c12 yzolvGg() {
        GLRender_Nah0nt.wZgCypW("getAdSize must be called on the main UI thread.");
        UI_yx yxVar = this.VqSO4Lt;
        if (yxVar != null) {
            return EffectDef_b7ZaW2Sr.yzolvGg(this.ADIKda, Collections.singletonList(yxVar.ezDzCv6()));
        }
        return this.LyrUgTu.whjgU;
    }
}
