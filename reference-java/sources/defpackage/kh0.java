package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class kh0 extends Ads_yh {
    public final Context AAWjF6fH;
    public final c12 ADIKda;
    public final String ETXmI;
    public final UI_c6 K9OlLG;
    public final hh0 LyrUgTu;
    public final mm0 QVd7WzeM;
    public final da0 VqSO4Lt;
    public l40 qLct9R1Ik;
    public boolean rj2oTU;
    public final pm0 wZgCypW;
    public final vQk05GH yzolvGg;

    public kh0(Context context, c12 c12Var, String str, mm0 mm0Var, hh0 hh0Var, pm0 pm0Var, vQk05GH vqk05gh, UI_c6 c6Var, da0 da0Var) {
        this.ADIKda = c12Var;
        this.ETXmI = str;
        this.AAWjF6fH = context;
        this.QVd7WzeM = mm0Var;
        this.LyrUgTu = hh0Var;
        this.wZgCypW = pm0Var;
        this.yzolvGg = vqk05gh;
        qc qcVar = PoseTrack_tc.NUNRJ;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.rj2oTU = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Rp8Yo)).booleanValue();
        } else {
            this.rj2oTU = true;
        }
        this.K9OlLG = c6Var;
        this.VqSO4Lt = da0Var;
    }

    @Override // defpackage.mi
    public final synchronized void ADIKda() {
        GLRender_Nah0nt.wZgCypW("showInterstitial must be called on the main UI thread.");
        if (this.qLct9R1Ik == null) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Interstitial can not be shown before loaded.");
            this.LyrUgTu.ul9uLJUM(PoseTrack_qaKvrPKX.BeCsUfuE(9, null, null));
        } else {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LhNpRwR)).booleanValue()) {
                this.K9OlLG.whjgU.l844Z(new Throwable().getStackTrace());
            }
            this.qLct9R1Ik.ezDzCv6(null, this.rj2oTU);
        }
    }

    @Override // defpackage.mi
    public final x90 EdgpIq() {
        return null;
    }

    @Override // defpackage.mi
    public final void H1QG77gck() {
        GLRender_Nah0nt.wZgCypW("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final synchronized String HyZdy() {
        return this.ETXmI;
    }

    @Override // defpackage.mi
    public final void IeSHm(String str) {
    }

    @Override // defpackage.mi
    public final void IexGxNR() {
    }

    @Override // defpackage.mi
    public final synchronized void IlzY9q(boolean Ads_z) {
        GLRender_Nah0nt.wZgCypW("setImmersiveMode must be called on the main UI thread.");
        this.rj2oTU = Ads_z;
    }

    @Override // defpackage.mi
    public final void JN3AEsbZ(k52 k52Var) {
    }

    @Override // defpackage.mi
    public final void JiFoXN1(c12 c12Var) {
    }

    @Override // defpackage.mi
    public final synchronized String LjzdkTaiR() {
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var == null) {
            return null;
        }
        return l40Var.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final synchronized String LyrUgTu() {
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var == null) {
            return null;
        }
        return l40Var.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final synchronized long M2b6zB() {
        q00 q00Var;
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var == null || (q00Var = l40Var.AAWjF6fH) == null) {
            return 0L;
        }
        return q00Var.f6rOkeW.get();
    }

    @Override // defpackage.mi
    public final synchronized boolean NrZbcH(sw1 sw1Var) {
        boolean Ads_z;
        try {
            if (!sw1Var.whjgU()) {
                if (((Boolean) yd.ADIKda.udFZ2CUi()).booleanValue()) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                        Ads_z = true;
                        if (this.yzolvGg.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue() || !Ads_z) {
                            GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
                        }
                    }
                }
                Ads_z = false;
                if (this.yzolvGg.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue()) {
                }
                GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            Context context = this.AAWjF6fH;
            if (UI_d22.pCMOplmOO(context) && sw1Var.efpUr == null) {
                int i = s90.whjgU;
                s90.ul9uLJUM("Failed to load the ad because app ID Net_is missing.");
                hh0 hh0Var = this.LyrUgTu;
                if (hh0Var != null) {
                    hh0Var.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(4, null, null));
                }
            } else if (!kwUGX()) {
                BitmapEffectRenderer_Merged.A05T2PMh(context, sw1Var.LyrUgTu);
                this.qLct9R1Ik = null;
                return this.QVd7WzeM.f6rOkeW(sw1Var, this.ETXmI, new km0(this.ADIKda), new zk(8, this));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final m9 Nz1TwXGk() {
        return this.LyrUgTu.wZgCypW();
    }

    @Override // defpackage.mi
    public final synchronized boolean O6GpiiET() {
        return false;
    }

    @Override // defpackage.mi
    public final void Oniv55y(Ads_su suVar) {
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
        GLRender_Nah0nt.wZgCypW("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!f50Var.ezDzCv6()) {
                this.VqSO4Lt.whjgU();
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(3);
        }
        this.LyrUgTu.QVd7WzeM.set(f50Var);
    }

    @Override // defpackage.mi
    public final void QVd7WzeM() {
    }

    @Override // defpackage.mi
    public final synchronized boolean UgSSdblux() {
        GLRender_Nah0nt.wZgCypW("isLoaded must be called on the main UI thread.");
        return kwUGX();
    }

    @Override // defpackage.mi
    public final synchronized void VlVBNV4cW(dd ddVar) {
        GLRender_Nah0nt.wZgCypW("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.QVd7WzeM.UgSSdblux = ddVar;
    }

    @Override // defpackage.mi
    public final void VqSO4Lt() {
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
        GLRender_Nah0nt.wZgCypW("setAdListener must be called on the main UI thread.");
        this.LyrUgTu.ADIKda.set(m9Var);
    }

    @Override // defpackage.mi
    public final void eqTAAq9U7() {
    }

    @Override // defpackage.mi
    public final synchronized void ezDzCv6() {
        GLRender_Nah0nt.wZgCypW("resume must be called on the main UI thread.");
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var != null) {
            u10 u10Var = l40Var.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new js0(null));
        }
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        return null;
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
        GLRender_Nah0nt.wZgCypW("setAppEventListener must be called on the main UI thread.");
        this.LyrUgTu.rj2oTU(nsVar);
    }

    @Override // defpackage.mi
    public final synchronized boolean jFnKp() {
        return this.QVd7WzeM.whjgU();
    }

    public final synchronized boolean kwUGX() {
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var != null) {
            if (!l40Var.K9OlLG.AAWjF6fH.get()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mi
    public final void m4bYvCvjS(mr0 mr0Var) {
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
    }

    @Override // defpackage.mi
    public final synchronized l80 nccOKIk2y() {
        l40 l40Var;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZsjSaqg)).booleanValue() && (l40Var = this.qLct9R1Ik) != null) {
            return l40Var.UgSSdblux;
        }
        return null;
    }

    @Override // defpackage.mi
    public final synchronized void oths3(PXDHu pXDHu) {
        if (this.qLct9R1Ik == null) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Interstitial can not be shown before loaded.");
            this.LyrUgTu.ul9uLJUM(PoseTrack_qaKvrPKX.BeCsUfuE(9, null, null));
        } else {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LhNpRwR)).booleanValue()) {
                this.K9OlLG.whjgU.l844Z(new Throwable().getStackTrace());
            }
            this.qLct9R1Ik.ezDzCv6((Activity) Pb4JcqXq.VyNX2(pXDHu), this.rj2oTU);
        }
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
    public final void qoO48dx(boolean Ads_z) {
    }

    @Override // defpackage.mi
    public final synchronized void rhcemTaC(long j) {
        q00 q00Var;
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var == null || (q00Var = l40Var.AAWjF6fH) == null) {
            return;
        }
        q00Var.f6rOkeW(j);
    }

    @Override // defpackage.mi
    public final ns u7AVZt5() {
        ns nsVar;
        hh0 hh0Var = this.LyrUgTu;
        synchronized (hh0Var) {
            nsVar = (ns) hh0Var.AAWjF6fH.get();
        }
        return nsVar;
    }

    @Override // defpackage.mi
    public final void v3ytl(yv yvVar) {
        this.LyrUgTu.yzolvGg.set(yvVar);
    }

    @Override // defpackage.mi
    public final void veVFw0SX(Ads_xn xnVar) {
        this.wZgCypW.yzolvGg.set(xnVar);
    }

    @Override // defpackage.mi
    public final void vw9q9qHLp(sw1 sw1Var, yc ycVar) {
        this.LyrUgTu.ETXmI.set(ycVar);
        NrZbcH(sw1Var);
    }

    @Override // defpackage.mi
    public final synchronized void wG8XtF() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var != null) {
            u10 u10Var = l40Var.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new xPgZWIjS(null, 4));
        }
    }

    @Override // defpackage.mi
    public final synchronized void whjgU() {
        GLRender_Nah0nt.wZgCypW("pause must be called on the main UI thread.");
        l40 l40Var = this.qLct9R1Ik;
        if (l40Var != null) {
            u10 u10Var = l40Var.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new t10(null));
        }
    }

    @Override // defpackage.mi
    public final c12 yzolvGg() {
        return null;
    }
}
