package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Billing_jm implements m32, y71, h30, au, Rkbbp, dd0, r40, gm0, qo0, zt, s21, t21, ga0 {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public Billing_jm() {
        this.ADIKda = 19;
        this.AAWjF6fH = n41.O6GpiiET(2, 1, 5);
    }

    private final void ADIKda(Throwable th) {
    }

    private final void UgSSdblux(Throwable th) {
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
    }

    public void ETXmI(int i, Object obj, ho1 ho1Var) {
        UI_wm1 wm1Var = (UI_wm1) this.AAWjF6fH;
        hm1 hm1Var = (hm1) obj;
        wm1Var.oths3(i, 2);
        wm1Var.pEOZpdvmo(hm1Var.ul9uLJUM(ho1Var));
        ho1Var.AAWjF6fH(hm1Var, this);
    }

    @Override // defpackage.dd0
    public /* synthetic */ h2YQEP HFMOOd6dn(pn pnVar) {
        return ((Ads_ld0) ((jr1) ((UI_SfPYoFu) this.AAWjF6fH).ETXmI).ul9uLJUM()).hO8gI(pnVar.K9OlLG);
    }

    @Override // defpackage.s21
    public /* synthetic */ Iterator QVd7WzeM(JFQRMx jFQRMx, CharSequence charSequence) {
        return new p21(jFQRMx, charSequence, (d21) this.AAWjF6fH, 0);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        int i = this.ADIKda;
    }

    @Override // defpackage.gm0
    public /* synthetic */ ev ezDzCv6(fm0 fm0Var) {
        return ((UI_ql0) this.AAWjF6fH).whjgU(fm0Var);
    }

    @Override // defpackage.au
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public /* synthetic */ void mo304f6rOkeW() {
        ((fa) this.AAWjF6fH).ezDzCv6();
    }

    public void l844Z(p11 p11Var) {
        CoGiQC coGiQC = (CoGiQC) this.AAWjF6fH;
        coGiQC.getClass();
        String str = p11Var.whjgU;
        int i = p11Var.f6rOkeW;
        if (!TextUtils.isEmpty(str)) {
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BoG8w)).booleanValue()) {
                coGiQC.AAWjF6fH = str;
            }
        }
        switch (i) {
            case 8152:
                coGiQC.UgSSdblux("onLMDOverlayOpened", new HashMap());
                break;
            case 8153:
                coGiQC.UgSSdblux("onLMDOverlayClicked", new HashMap());
                break;
            case 8155:
                coGiQC.UgSSdblux("onLMDOverlayClose", new HashMap());
                break;
            case 8157:
                coGiQC.AAWjF6fH = null;
                coGiQC.QVd7WzeM = null;
                coGiQC.ADIKda = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap hashMap = new HashMap();
                hashMap.put("error", String.valueOf(i));
                coGiQC.UgSSdblux("onLMDOverlayFailedToOpen", hashMap);
                break;
        }
    }

    @Override // defpackage.zt
    public /* synthetic */ void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        UI_zs zsVar = ((UI_qPOQV9uC) this.AAWjF6fH).ETXmI;
        if (zsVar != null) {
            zsVar.jFnKp();
        }
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 2:
                ((o00) this.AAWjF6fH).ADIKda.wZgCypW();
                break;
            default:
                in0 in0Var = (in0) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Gtg6c)).booleanValue()) {
                    ((pc0) this.AAWjF6fH).QVd7WzeM.DVehOvVpO(in0Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new gl((Application) ((o32) obj).ul9uLJUM());
            default:
                return new eu((Application) ((MediaCodec_q20) obj).AAWjF6fH);
        }
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        int i = this.ADIKda;
        Object obj2 = this.AAWjF6fH;
        switch (i) {
            case 3:
                ((e30) obj).krCyMP((nb) obj2);
                break;
            case 4:
                ((g40) obj).ul9uLJUM((k6) obj2);
                break;
            default:
                int i2 = MLInfer_gw1.OR3ZV9Ue;
                boolean Ads_z = ((dy1) obj2).ETXmI;
                ((w3) obj).pCMOplmOO();
                break;
        }
    }

    @Override // defpackage.Rkbbp
    public void whjgU(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.AAWjF6fH;
        DataModel_s9gho s9ghoVar = (DataModel_s9gho) obj;
        Intent intent = s9ghoVar.AAWjF6fH;
        int i = Billing_xl.l844Z(intent, "ProxyBillingActivityV2").f6rOkeW;
        ResultReceiver resultReceiver = proxyBillingActivityV2.j8bBm6Bc;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        if (s9ghoVar.ADIKda != -1 || i != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    public void yzolvGg(int i, Object obj, h22 h22Var) {
        yz1 yz1Var = (yz1) this.AAWjF6fH;
        tz1 tz1Var = (tz1) obj;
        yz1Var.udFZ2CUi(i, 2);
        yz1Var.w1oFEcp8(tz1Var.whjgU(h22Var));
        h22Var.pCMOplmOO(tz1Var, this);
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        int i = gu1.efpUr;
        return (UI_ld9AgrP2i) this.AAWjF6fH;
    }

    public /* synthetic */ Billing_jm(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public Billing_jm(l10 l10Var, zm0 zm0Var) {
        this.ADIKda = 9;
        this.AAWjF6fH = zm0Var;
    }

    public Billing_jm(UI_wm1 wm1Var) {
        this.ADIKda = 16;
        this.AAWjF6fH = wm1Var;
        wm1Var.ADIKda = this;
    }

    public Billing_jm(yz1 yz1Var) {
        this.ADIKda = 20;
        Charset charset = y02.f6rOkeW;
        this.AAWjF6fH = yz1Var;
        yz1Var.AAWjF6fH = this;
    }

    @Override // defpackage.o32
    public zm0 ul9uLJUM() {
        return (zm0) this.AAWjF6fH;
    }

    @Override // defpackage.qo0
    public /* synthetic */ Object wZgCypW(Object obj) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            ((hp0) this.AAWjF6fH).f6rOkeW();
        }
        return obj;
    }
}
