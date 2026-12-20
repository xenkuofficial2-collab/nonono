package defpackage;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_kt implements y71, h30, zt, Rkbbp, dd0, qo0, rh0, t21, ga0, m32 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public UI_kt(Matcher matcher) {
        this.ADIKda = 14;
        matcher.getClass();
        this.AAWjF6fH = matcher;
    }

    @Override // defpackage.rh0
    public void AAWjF6fH(xy xyVar) {
        wm0 wm0Var = (wm0) this.AAWjF6fH;
        h80 h80Var = (h80) xyVar;
        synchronized (wm0Var) {
            try {
                wm0Var.qLct9R1Ik = h80Var;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.g190Ew0u)).booleanValue()) {
                    h80Var.O6GpiiET.f6rOkeW = wm0Var.yzolvGg;
                }
                wm0Var.qLct9R1Ik.f6rOkeW();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dd0
    public /* synthetic */ h2YQEP HFMOOd6dn(pn pnVar) {
        return ((Ads_ld0) ((jr1) ((UI_SfPYoFu) this.AAWjF6fH).ETXmI).ul9uLJUM()).RWmEqU2p(pnVar, Binder.getCallingUid());
    }

    public void UgSSdblux(t1 t1Var) {
        String wZgCypW = t1Var.wZgCypW();
        String concat = "Dispatching AFMA event on publisher webview: ".concat(wZgCypW);
        int i = s90.whjgU;
        s90.UgSSdblux(concat);
        mh mhVar = (mh) this.AAWjF6fH;
        Parcel ZcicS = mhVar.ZcicS();
        ZcicS.writeString(wZgCypW);
        mhVar.WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        ((xz) this.AAWjF6fH).UgSSdblux.vnhhF08tq(false);
    }

    public JSONObject ezDzCv6(View view) {
        JSONObject f6rOkeW = vs0.f6rOkeW(0, 0, 0, 0);
        int i = EffectDef_ts0.krCyMP() != 1 ? 2 : EffectDef_sZJ9jWcP.l844Z;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        try {
            f6rOkeW.put("noOutputDevice", i2 == 0);
        } catch (JSONException unused) {
        }
        return f6rOkeW;
    }

    @Override // defpackage.rh0
    /* renamed from: f6rOkeW */
    public void mo11f6rOkeW() {
        wm0 wm0Var = (wm0) this.AAWjF6fH;
        synchronized (wm0Var) {
            wm0Var.qLct9R1Ik = null;
        }
    }

    public void l844Z(long j) {
        t1 t1Var = new t1("creation");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "nativeObjectNotCreated";
        UgSSdblux(t1Var);
    }

    @Override // defpackage.zt
    public /* synthetic */ void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        switch (this.ADIKda) {
            case 4:
                ((fa) this.AAWjF6fH).ezDzCv6();
                break;
            default:
                UI_zs zsVar = (UI_zs) this.AAWjF6fH;
                zsVar.VyNX2();
                zsVar.WfEYtijf().ABtCvv();
                break;
        }
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        ((xz) this.AAWjF6fH).UgSSdblux.vnhhF08tq(true);
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        l32 l32Var = (l32) this.AAWjF6fH;
        if (l32Var != null) {
            return l32Var.ul9uLJUM();
        }
        Analytics_xd5R7wH.ADIKda();
        return null;
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 2:
                ((p20) obj).fOimT((pn) this.AAWjF6fH);
                break;
            case 3:
                ((lh) obj).veVFw0SX((eo) this.AAWjF6fH);
                break;
            case 11:
                vo0 vo0Var = (vo0) this.AAWjF6fH;
                ((zo0) obj).BeCsUfuE(vo0Var.AAWjF6fH);
                break;
            default:
                zi ziVar = (zi) this.AAWjF6fH;
                ((wy1) obj).ADIKda(ziVar);
                int i = ziVar.f6rOkeW;
                break;
        }
    }

    @Override // defpackage.Rkbbp
    public void whjgU(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.AAWjF6fH;
        DataModel_s9gho s9ghoVar = (DataModel_s9gho) obj;
        Intent intent = s9ghoVar.AAWjF6fH;
        int i = s9ghoVar.ADIKda;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            int i2 = Billing_xl.f6rOkeW;
            Log.isLoggable("ProxyBillingActivityV2", 5);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", Token.LABEL);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i);
        }
        int i3 = Billing_xl.l844Z(intent, "ProxyBillingActivityV2").f6rOkeW;
        ResultReceiver resultReceiver = proxyBillingActivityV2.BeCsUfuE;
        if (resultReceiver != null) {
            resultReceiver.send(i3, extras);
        } else {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        if (i3 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    public /* synthetic */ UI_kt(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        int i = gu1.efpUr;
        return (nMQlWfB) this.AAWjF6fH;
    }

    public /* synthetic */ UI_kt() {
        this.ADIKda = 19;
    }

    public /* synthetic */ UI_kt(ty1 ty1Var, zi ziVar) {
        this.ADIKda = 18;
        this.AAWjF6fH = ziVar;
    }

    @Override // defpackage.qo0
    public /* synthetic */ Object wZgCypW(Object obj) {
        be0.ezDzCv6((SQLiteDatabase) obj, (Net_w32) this.AAWjF6fH);
        return null;
    }
}
