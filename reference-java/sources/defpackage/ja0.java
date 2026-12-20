package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ja0 {
    public final AtomicReference ADIKda;
    public final boolean HFMOOd6dn;
    public final f91 UgSSdblux;
    public final Executor ezDzCv6;
    public final HashMap f6rOkeW;
    public final boolean l844Z;
    public final AtomicBoolean pCMOplmOO;
    public final Net_w32 ul9uLJUM;
    public final Context whjgU;

    public ja0(jq jqVar, Net_w32 w32Var, t1 t1Var, f91 f91Var, Context context) {
        PackageInfo packageInfo;
        HashMap hashMap = new HashMap();
        this.f6rOkeW = hashMap;
        this.pCMOplmOO = new AtomicBoolean();
        this.ADIKda = new AtomicReference(new Bundle());
        this.ezDzCv6 = jqVar;
        this.ul9uLJUM = w32Var;
        qc qcVar = PoseTrack_tc.cuyukJgsw;
        g5 g5Var = g5.l844Z;
        this.l844Z = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        this.UgSSdblux = f91Var;
        qc qcVar2 = PoseTrack_tc.lzpv3;
        Ads_sc scVar = g5Var.ezDzCv6;
        this.HFMOOd6dn = ((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue();
        this.whjgU = context;
        vbdRqQ9rg vbdrqq9rg = (vbdRqQ9rg) t1Var.LyrUgTu;
        hashMap.put("s", "gmob_sdk");
        hashMap.put("v", "3");
        hashMap.put("os", Build.VERSION.RELEASE);
        hashMap.put("api_v", Build.VERSION.SDK);
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        eq eqVar = h32Var.pCMOplmOO;
        hashMap.put("device", UI_d22.DeqBrqJkz());
        hashMap.put("app", (String) t1Var.AAWjF6fH);
        Context context2 = (Context) t1Var.ADIKda;
        hashMap.put("is_lite_sdk", true != UI_d22.UgSSdblux(context2) ? "0" : "1");
        ArrayList efpUr = g5Var.f6rOkeW.efpUr();
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.eD3O29)).booleanValue()) {
            efpUr.addAll(eqVar.HFMOOd6dn().LyrUgTu().ADIKda);
        }
        hashMap.put("e", TextUtils.join(",", efpUr));
        hashMap.put("sdkVersion", (String) t1Var.QVd7WzeM);
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.vc6Poe)).booleanValue()) {
            hashMap.put("is_bstar", true != UI_d22.ul9uLJUM(context2) ? "0" : "1");
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.hGdTRFb)).booleanValue() && ((Boolean) scVar.f6rOkeW(PoseTrack_tc.p18l1)).booleanValue()) {
            String str = eqVar.HFMOOd6dn;
            hashMap.put("plugin", str == null ? "" : str);
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.SehmFRzp)).booleanValue()) {
            String str2 = (String) t1Var.yzolvGg;
            hashMap.put("uev", str2 != null ? str2 : "");
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.mkerS)).booleanValue()) {
            hashMap.put("mem_tier", ((l4jguub9i) vbdrqq9rg.ezDzCv6.get()).name());
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.Ah6rduia)).booleanValue()) {
            hashMap.put("proc_tier", ((V5hI9Np4W) vbdrqq9rg.l844Z.get()).name());
        }
        if (!((Boolean) scVar.f6rOkeW(PoseTrack_tc.u1FG3qB)).booleanValue() || (packageInfo = (PackageInfo) t1Var.ETXmI) == null) {
            return;
        }
        hashMap.put("vc", String.valueOf(packageInfo.versionCode));
        hashMap.put("Ads_vn", String.valueOf(packageInfo.versionName));
    }

    public final void ezDzCv6(AbstractMap abstractMap) {
        if (abstractMap.isEmpty()) {
            int i = s90.whjgU;
            s90.ezDzCv6("Empty paramMap.");
            return;
        }
        f6rOkeW(abstractMap);
        String whjgU = this.UgSSdblux.whjgU(abstractMap);
        s90.f6rOkeW(whjgU);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fTkY3b8)).booleanValue() || this.l844Z) {
            this.ezDzCv6.execute(new UI_ut(this, 10, whjgU));
        }
    }

    public final void f6rOkeW(Map map) {
        Bundle NypfFTf;
        if (map == null || map.isEmpty()) {
            int i = s90.whjgU;
            s90.ezDzCv6("Empty or null paramMap.");
            return;
        }
        boolean andSet = this.pCMOplmOO.getAndSet(true);
        AtomicReference atomicReference = this.ADIKda;
        if (!andSet) {
            String str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ze6Fba);
            kj kjVar = new kj(str, this);
            if (TextUtils.isEmpty(str)) {
                NypfFTf = Bundle.EMPTY;
            } else {
                Context context = this.whjgU;
                PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(kjVar);
                NypfFTf = EffectDef_sTjtLM2WD.NypfFTf(context, str);
            }
            atomicReference.set(NypfFTf);
        }
        Bundle bundle = (Bundle) atomicReference.get();
        for (String str2 : bundle.keySet()) {
            map.put(str2, String.valueOf(bundle.get(str2)));
        }
    }

    public final void whjgU(Map map) {
        if (map.isEmpty()) {
            int i = s90.whjgU;
            s90.ezDzCv6("Empty paramMap.");
            return;
        }
        f6rOkeW(map);
        String whjgU = this.UgSSdblux.whjgU(map);
        s90.f6rOkeW(whjgU);
        boolean parseBoolean = Boolean.parseBoolean((String) map.get("scar"));
        if (this.l844Z) {
            if (!parseBoolean || this.HFMOOd6dn) {
                this.ezDzCv6.execute(new UI_qs(this, 12, whjgU));
            }
        }
    }
}
