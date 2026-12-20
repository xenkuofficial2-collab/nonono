package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ba0 {
    public final mn0 ezDzCv6;
    public final ConcurrentHashMap f6rOkeW;
    public final Bundle l844Z;
    public final UI_c6 ul9uLJUM;
    public final gq whjgU;

    public ba0(Context context, ja0 ja0Var, gq gqVar, mn0 mn0Var, String str, String str2, UI_c6 c6Var, vbdRqQ9rg vbdrqq9rg) {
        ActivityManager.MemoryInfo ADIKda;
        sw1 sw1Var = mn0Var.ul9uLJUM;
        this.l844Z = new Bundle();
        ja0Var.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(ja0Var.f6rOkeW);
        this.f6rOkeW = concurrentHashMap;
        this.whjgU = gqVar;
        this.ezDzCv6 = mn0Var;
        this.ul9uLJUM = c6Var;
        concurrentHashMap.put("ad_format", str2.toUpperCase(Locale.ROOT));
        ul9uLJUM();
        qc qcVar = PoseTrack_tc.oBrRiE0vj;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            whjgU("rt_f", String.valueOf(runtime.freeMemory()));
            whjgU("rt_m", String.valueOf(runtime.maxMemory()));
            whjgU("rt_t", String.valueOf(runtime.totalMemory()));
            whjgU("wv_c", String.valueOf(h32.YjE2wtb2.pCMOplmOO.QVd7WzeM.get()));
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.P4R6v)).booleanValue() && (ADIKda = pj0.ADIKda(context)) != null) {
                whjgU("mem_avl", String.valueOf(ADIKda.availMem));
                whjgU("mem_tt", String.valueOf(ADIKda.totalMem));
                whjgU("low_m", true != ADIKda.lowMemory ? "0" : "1");
            }
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.TDDkpbJnh)).booleanValue()) {
            whjgU("ad_unit_id", mn0Var.HFMOOd6dn);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.q1hLB4)).booleanValue()) {
            whjgU("mem_tier", ((l4jguub9i) vbdrqq9rg.ezDzCv6.get()).name());
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.oqUbWdr)).booleanValue()) {
            whjgU("proc_tier", ((V5hI9Np4W) vbdrqq9rg.l844Z.get()).name());
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.B7MRo)).booleanValue()) {
            int DeqBrqJkz = EffectDef_swMCD5Wa.DeqBrqJkz(mn0Var) - 1;
            if (DeqBrqJkz == 0) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("scar", "false");
                return;
            }
            if (DeqBrqJkz == 1) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("se", "query_g");
            } else if (DeqBrqJkz == 2) {
                concurrentHashMap.put("se", "r_adinfo");
            } else if (DeqBrqJkz != 3) {
                concurrentHashMap.put("se", "r_both");
            } else {
                concurrentHashMap.put("se", "r_adstring");
            }
            concurrentHashMap.put("scar", "true");
            whjgU("ragent", sw1Var.kYyJL6z);
            whjgU("rtype", EffectDef_swMCD5Wa.Nz1TwXGk(EffectDef_swMCD5Wa.IexGxNR(sw1Var)));
        }
    }

    public final synchronized void ezDzCv6(long j, String str) {
        this.l844Z.putLong(str, j);
    }

    public final void f6rOkeW(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("cnt")) {
            whjgU("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            whjgU("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }

    public final void ul9uLJUM() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bgTuWPUhH)).booleanValue()) {
            UI_a6 a6Var = this.ul9uLJUM.whjgU;
            boolean Ads_z = a6Var instanceof UI_du1;
            ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
            if (Ads_z) {
                int i = ((UI_du1) a6Var).LjzdkTaiR;
                int i2 = i - 1;
                if (i == 0) {
                    throw null;
                }
                concurrentHashMap.put("asv", i2 != 0 ? "2" : "1");
                return;
            }
            if (!(a6Var instanceof UI_lu)) {
                concurrentHashMap.put("asv", "NA");
                return;
            }
            UI_ix0 ix0Var = (UI_ix0) ((xv0) ((UI_lu) a6Var).AAWjF6fH.ADIKda).whjgU.UgSSdblux.get();
            int l844Z = (ix0Var == null ? 1 : ix0Var.l844Z()) - 1;
            concurrentHashMap.put("asv", l844Z != 1 ? l844Z != 2 ? l844Z != 3 ? "uns" : "3.0" : "2.0" : "1.0");
        }
    }

    public final void whjgU(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f6rOkeW.put(str, str2);
    }
}
