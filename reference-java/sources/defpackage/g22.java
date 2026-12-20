package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class g22 extends Ads_yh {
    public final c12 AAWjF6fH;
    public final vQk05GH ADIKda;
    public final GLRender_OJUnVTXYQ ETXmI;
    public m9 LyrUgTu;
    public final Context QVd7WzeM;
    public AsyncTask wZgCypW;
    public WebView yzolvGg;

    public g22(Context context, c12 c12Var, String str, vQk05GH vqk05gh) {
        String concat;
        this.QVd7WzeM = context;
        this.ADIKda = vqk05gh;
        this.AAWjF6fH = c12Var;
        this.yzolvGg = new WebView(context);
        GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ();
        oJUnVTXYQ.ADIKda = context.getApplicationContext();
        oJUnVTXYQ.AAWjF6fH = str;
        oJUnVTXYQ.QVd7WzeM = new TreeMap();
        String packageName = context.getPackageName();
        try {
            String str2 = F2hTx.f6rOkeW(context).ezDzCv6(0, context.getPackageName()).versionName;
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 1 + String.valueOf(str2).length());
            sb.append(packageName);
            sb.append("-");
            sb.append(str2);
            concat = sb.toString();
        } catch (PackageManager.NameNotFoundException unused) {
            int i = s90.whjgU;
            s90.l844Z();
            concat = String.valueOf(packageName).concat("-missing");
        }
        oJUnVTXYQ.LyrUgTu = concat;
        this.ETXmI = oJUnVTXYQ;
        kwUGX(0);
        this.yzolvGg.setVerticalScrollBarEnabled(false);
        this.yzolvGg.getSettings().setJavaScriptEnabled(true);
        this.yzolvGg.setWebViewClient(new Graphics_aj(this));
        this.yzolvGg.setOnTouchListener(new UI_sz1());
    }

    @Override // defpackage.mi
    public final void ADIKda() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final x90 EdgpIq() {
        return null;
    }

    @Override // defpackage.mi
    public final void H1QG77gck() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final String HyZdy() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // defpackage.mi
    public final void IeSHm(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void IexGxNR() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void IlzY9q(boolean Ads_z) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void JN3AEsbZ(k52 k52Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void JiFoXN1(c12 c12Var) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // defpackage.mi
    public final String LjzdkTaiR() {
        return null;
    }

    @Override // defpackage.mi
    public final String LyrUgTu() {
        return null;
    }

    @Override // defpackage.mi
    public final long M2b6zB() {
        return 0L;
    }

    @Override // defpackage.mi
    public final boolean NrZbcH(sw1 sw1Var) {
        GLRender_Nah0nt.rGxYDgGQl(this.yzolvGg, "This Search Ad has already been torn down");
        GLRender_OJUnVTXYQ oJUnVTXYQ = this.ETXmI;
        TreeMap treeMap = (TreeMap) oJUnVTXYQ.QVd7WzeM;
        gq0 gq0Var = sw1Var.qLct9R1Ik;
        if (gq0Var != null) {
            oJUnVTXYQ.ETXmI = gq0Var.ADIKda;
        }
        Bundle bundle = sw1Var.O6GpiiET;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 != null) {
            String str = (String) pd.ezDzCv6.udFZ2CUi();
            for (String str2 : bundle2.keySet()) {
                if (str.equals(str2)) {
                    oJUnVTXYQ.yzolvGg = bundle2.getString(str2);
                } else if (str2.startsWith("csa_")) {
                    treeMap.put(str2.substring(4), bundle2.getString(str2));
                }
            }
            treeMap.put("SDKVersion", this.ADIKda.ADIKda);
            if (((Boolean) pd.f6rOkeW.udFZ2CUi()).booleanValue()) {
                Bundle NypfFTf = EffectDef_sTjtLM2WD.NypfFTf((Context) oJUnVTXYQ.ADIKda, (String) pd.whjgU.udFZ2CUi());
                for (String str3 : NypfFTf.keySet()) {
                    treeMap.put(str3, NypfFTf.get(str3).toString());
                }
            }
        }
        this.wZgCypW = new h02(this).execute(new Void[0]);
        return true;
    }

    @Override // defpackage.mi
    public final m9 Nz1TwXGk() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // defpackage.mi
    public final boolean O6GpiiET() {
        return false;
    }

    @Override // defpackage.mi
    public final void Oniv55y(Ads_su suVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
    }

    @Override // defpackage.mi
    public final void QVd7WzeM() {
        throw new IllegalStateException("Unused method");
    }

    public final String RWmEqU2p() {
        String str = (String) this.ETXmI.yzolvGg;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        String str2 = (String) pd.ul9uLJUM.udFZ2CUi();
        return lwH0w.LyrUgTu("https://", str, str2, new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length()));
    }

    @Override // defpackage.mi
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.mi
    public final void VlVBNV4cW(dd ddVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void VqSO4Lt() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
        this.LyrUgTu = m9Var;
    }

    @Override // defpackage.mi
    public final void eqTAAq9U7() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void ezDzCv6() {
        GLRender_Nah0nt.wZgCypW("resume must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        GLRender_Nah0nt.wZgCypW("getAdFrame must be called on the main UI thread.");
        return new Pb4JcqXq(this.yzolvGg);
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final boolean jFnKp() {
        return false;
    }

    public final void kwUGX(int i) {
        if (this.yzolvGg == null) {
            return;
        }
        this.yzolvGg.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
    }

    @Override // defpackage.mi
    public final void m4bYvCvjS(mr0 mr0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final l80 nccOKIk2y() {
        return null;
    }

    @Override // defpackage.mi
    public final void oths3(PXDHu pXDHu) {
    }

    @Override // defpackage.mi
    public final Bundle pCMOplmOO() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void pKfbhz1(v9 v9Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void qLct9R1Ik() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void qoO48dx(boolean Ads_z) {
    }

    @Override // defpackage.mi
    public final void rhcemTaC(long j) {
    }

    @Override // defpackage.mi
    public final ns u7AVZt5() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // defpackage.mi
    public final void v3ytl(yv yvVar) {
    }

    @Override // defpackage.mi
    public final void veVFw0SX(Ads_xn xnVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mi
    public final void vw9q9qHLp(sw1 sw1Var, yc ycVar) {
    }

    @Override // defpackage.mi
    public final void wG8XtF() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        this.wZgCypW.cancel(true);
        this.yzolvGg.destroy();
        this.yzolvGg = null;
    }

    @Override // defpackage.mi
    public final void whjgU() {
        GLRender_Nah0nt.wZgCypW("pause must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final c12 yzolvGg() {
        return this.AAWjF6fH;
    }
}
