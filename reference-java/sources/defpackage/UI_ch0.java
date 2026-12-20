package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class UI_ch0 extends Ads_yh {
    public final m9 AAWjF6fH;
    public final Context ADIKda;
    public final UI_yx ETXmI;
    public final da0 LyrUgTu;
    public final mn0 QVd7WzeM;
    public final FrameLayout yzolvGg;

    public UI_ch0(Context context, m9 m9Var, mn0 mn0Var, UI_yx yxVar, da0 da0Var) {
        this.ADIKda = context;
        this.AAWjF6fH = m9Var;
        this.QVd7WzeM = mn0Var;
        this.ETXmI = yxVar;
        this.LyrUgTu = da0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        View view = yxVar.yzolvGg;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(yzolvGg().QVd7WzeM);
        frameLayout.setMinimumWidth(yzolvGg().LyrUgTu);
        this.yzolvGg = frameLayout;
    }

    @Override // defpackage.mi
    public final void ADIKda() {
    }

    @Override // defpackage.mi
    public final x90 EdgpIq() {
        UI_yx yxVar = this.ETXmI;
        yxVar.getClass();
        try {
            return yxVar.K9OlLG.f6rOkeW();
        } catch (on0 unused) {
            return null;
        }
    }

    @Override // defpackage.mi
    public final void H1QG77gck() {
        int i = s90.whjgU;
        s90.UgSSdblux("setAdMetadataListener Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final String HyZdy() {
        return this.QVd7WzeM.HFMOOd6dn;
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
    public final void JiFoXN1(c12 c12Var) {
        FrameLayout frameLayout;
        UI_zs zsVar;
        GLRender_Nah0nt.wZgCypW("setAdSize must be called on the main UI thread.");
        UI_yx yxVar = this.ETXmI;
        if (yxVar == null || (frameLayout = this.yzolvGg) == null || (zsVar = yxVar.LyrUgTu) == null) {
            return;
        }
        zsVar.OOSfM96gc(C9ZOf8Kr8.f6rOkeW(c12Var));
        frameLayout.setMinimumHeight(c12Var.QVd7WzeM);
        frameLayout.setMinimumWidth(c12Var.LyrUgTu);
        yxVar.O6GpiiET = c12Var;
    }

    @Override // defpackage.mi
    public final String LjzdkTaiR() {
        return this.ETXmI.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final String LyrUgTu() {
        return this.ETXmI.UgSSdblux.ADIKda;
    }

    @Override // defpackage.mi
    public final long M2b6zB() {
        q00 q00Var;
        UI_yx yxVar = this.ETXmI;
        if (yxVar == null || (q00Var = yxVar.AAWjF6fH) == null) {
            return 0L;
        }
        return q00Var.f6rOkeW.get();
    }

    @Override // defpackage.mi
    public final boolean NrZbcH(sw1 sw1Var) {
        int i = s90.whjgU;
        s90.UgSSdblux("loadAd Net_is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // defpackage.mi
    public final m9 Nz1TwXGk() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.mi
    public final boolean O6GpiiET() {
        UI_yx yxVar = this.ETXmI;
        return yxVar != null && yxVar.whjgU.tbvUv;
    }

    @Override // defpackage.mi
    public final void Oniv55y(Ads_su suVar) {
        int i = s90.whjgU;
        s90.UgSSdblux("setCorrelationIdProvider Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTnTW)).booleanValue()) {
            int i = s90.whjgU;
            s90.UgSSdblux("setOnPaidEventListener Net_is not supported in Ad Manager AdView returned by AdLoader.");
            return;
        }
        hh0 hh0Var = this.QVd7WzeM.ezDzCv6;
        if (hh0Var != null) {
            try {
                if (!f50Var.ezDzCv6()) {
                    this.LyrUgTu.whjgU();
                }
            } catch (RemoteException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(3);
            }
            hh0Var.QVd7WzeM.set(f50Var);
        }
    }

    @Override // defpackage.mi
    public final void QVd7WzeM() {
        d40 d40Var = this.ETXmI.qLct9R1Ik;
        synchronized (d40Var) {
            d40Var.jjkMY231E(un.rGxYDgGQl);
        }
    }

    @Override // defpackage.mi
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.mi
    public final void VlVBNV4cW(dd ddVar) {
        int i = s90.whjgU;
        s90.UgSSdblux("setOnCustomRenderedAdLoadedListener Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final void VqSO4Lt() {
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
        int i = s90.whjgU;
        s90.UgSSdblux("setAdListener Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final void eqTAAq9U7() {
    }

    @Override // defpackage.mi
    public final void ezDzCv6() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        u10 u10Var = this.ETXmI.ezDzCv6;
        u10Var.getClass();
        u10Var.jjkMY231E(new js0(null));
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        return new Pb4JcqXq(this.yzolvGg);
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
        hh0 hh0Var = this.QVd7WzeM.ezDzCv6;
        if (hh0Var != null) {
            hh0Var.rj2oTU(nsVar);
        }
    }

    @Override // defpackage.mi
    public final boolean jFnKp() {
        return false;
    }

    @Override // defpackage.mi
    public final void m4bYvCvjS(mr0 mr0Var) {
        int i = s90.whjgU;
        s90.UgSSdblux("setVideoOptions Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
        int i = s90.whjgU;
        s90.UgSSdblux("setAdClickListener Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final l80 nccOKIk2y() {
        return this.ETXmI.UgSSdblux;
    }

    @Override // defpackage.mi
    public final void oths3(PXDHu pXDHu) {
    }

    @Override // defpackage.mi
    public final Bundle pCMOplmOO() {
        int i = s90.whjgU;
        s90.UgSSdblux("getAdMetadata Net_is not supported in Ad Manager AdView returned by AdLoader.");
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
        int i = s90.whjgU;
        s90.UgSSdblux("setManualImpressionsEnabled Net_is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mi
    public final void rhcemTaC(long j) {
        q00 q00Var = this.ETXmI.AAWjF6fH;
        if (q00Var != null) {
            q00Var.f6rOkeW(j);
        }
    }

    @Override // defpackage.mi
    public final ns u7AVZt5() {
        return this.QVd7WzeM.wZgCypW;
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

    @Override // defpackage.mi
    public final void wG8XtF() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        u10 u10Var = this.ETXmI.ezDzCv6;
        u10Var.getClass();
        u10Var.jjkMY231E(new xPgZWIjS(null, 4));
    }

    @Override // defpackage.mi
    public final void whjgU() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        u10 u10Var = this.ETXmI.ezDzCv6;
        u10Var.getClass();
        u10Var.jjkMY231E(new t10(null));
    }

    @Override // defpackage.mi
    public final c12 yzolvGg() {
        GLRender_Nah0nt.wZgCypW("getAdSize must be called on the main UI thread.");
        return EffectDef_b7ZaW2Sr.yzolvGg(this.ADIKda, Collections.singletonList(this.ETXmI.ezDzCv6()));
    }
}
