package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class Ads_n70 {
    public final ba0 AAWjF6fH;
    public final Ads_p00 ADIKda;
    public final rq0 HFMOOd6dn;
    public final pa0 QVd7WzeM;
    public final da0 UgSSdblux;
    public final r80 ezDzCv6;
    public final mn0 f6rOkeW;
    public final Context l844Z;
    public final be0 pCMOplmOO;
    public final e80 ul9uLJUM;
    public final Executor whjgU;

    public Ads_n70(mn0 mn0Var, Executor executor, r80 r80Var, Context context, da0 da0Var, rq0 rq0Var, be0 be0Var, e80 e80Var, ba0 ba0Var, pa0 pa0Var, Ads_p00 p00Var) {
        this.f6rOkeW = mn0Var;
        this.whjgU = executor;
        this.ezDzCv6 = r80Var;
        this.l844Z = context;
        this.UgSSdblux = da0Var;
        this.HFMOOd6dn = rq0Var;
        this.pCMOplmOO = be0Var;
        this.ul9uLJUM = e80Var;
        this.AAWjF6fH = ba0Var;
        this.QVd7WzeM = pa0Var;
        this.ADIKda = p00Var;
    }

    public static final void whjgU(UI_zs zsVar) {
        zsVar.f14kZkD("/videoClicked", xg.ul9uLJUM);
        Graphics_xt WfEYtijf = zsVar.WfEYtijf();
        synchronized (WfEYtijf.ETXmI) {
            WfEYtijf.nccOKIk2y = true;
        }
        zsVar.f14kZkD("/getNativeAdViewSignals", xg.LyrUgTu);
        zsVar.f14kZkD("/getNativeClickMeta", xg.wZgCypW);
    }

    public final void f6rOkeW(UI_zs zsVar, y4 y4Var, zo zoVar) {
        pa0 pa0Var;
        whjgU(zsVar);
        zsVar.f14kZkD("/video", xg.HFMOOd6dn);
        zsVar.f14kZkD("/videoMeta", xg.pCMOplmOO);
        zsVar.f14kZkD("/precache", new UI_rg(26));
        zsVar.f14kZkD("/delayPageLoaded", xg.QVd7WzeM);
        zsVar.f14kZkD("/instrument", xg.ADIKda);
        zsVar.f14kZkD("/log", xg.ezDzCv6);
        zsVar.f14kZkD("/click", new PoseTrack_vg(null, 0, null));
        if (this.f6rOkeW.whjgU != null) {
            Graphics_xt WfEYtijf = zsVar.WfEYtijf();
            synchronized (WfEYtijf.ETXmI) {
                WfEYtijf.wG8XtF = true;
            }
            zsVar.f14kZkD("/open", new UI_hh(true != ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aVT8UTdKa)).booleanValue() ? null : y4Var, null, null, null, null, null, this.ADIKda));
        } else {
            Graphics_xt WfEYtijf2 = zsVar.WfEYtijf();
            synchronized (WfEYtijf2.ETXmI) {
                WfEYtijf2.wG8XtF = false;
            }
        }
        if (h32.YjE2wtb2.u7AVZt5.f6rOkeW(zsVar.getContext())) {
            HashMap hashMap = new HashMap();
            if (zsVar.IexGxNR() != null) {
                hashMap = zsVar.IexGxNR().rhcemTaC;
            }
            zsVar.f14kZkD("/logScionEvent", new PoseTrack_vg(zsVar.getContext(), 1, hashMap));
        }
        qc qcVar = PoseTrack_tc.aVT8UTdKa;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            zsVar.WfEYtijf().JDp16 = y4Var;
            zsVar.WfEYtijf().lfEweIeJ = zoVar;
        }
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.PHYknYa)).booleanValue() || (pa0Var = this.QVd7WzeM) == null) {
            return;
        }
        zsVar.f14kZkD("/onDeviceStorageEvent", new Ads_ng(3, pa0Var));
    }
}
