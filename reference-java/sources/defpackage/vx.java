package defpackage;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class vx extends xy {
    public final UI_zs ETXmI;
    public final r40 K9OlLG;
    public final Context LyrUgTu;
    public final da0 O6GpiiET;
    public final xo0 VqSO4Lt;
    public final n10 qLct9R1Ik;
    public final gq rGxYDgGQl;
    public final boolean rj2oTU;
    public boolean v1apS;
    public final WorkMgr_UtE8I3HR0 wZgCypW;
    public final int yzolvGg;

    public vx(PoseTrack_d2cKHXQx d2ckhxqx, Context context, UI_zs zsVar, int i, WorkMgr_UtE8I3HR0 utE8I3HR0, r40 r40Var, xo0 xo0Var, n10 n10Var, gq gqVar, da0 da0Var) {
        super(d2ckhxqx);
        this.v1apS = false;
        this.ETXmI = zsVar;
        this.LyrUgTu = context;
        this.yzolvGg = i;
        this.wZgCypW = utE8I3HR0;
        this.K9OlLG = r40Var;
        this.VqSO4Lt = xo0Var;
        this.qLct9R1Ik = n10Var;
        this.rj2oTU = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Whm4qt)).booleanValue();
        this.rGxYDgGQl = gqVar;
        this.O6GpiiET = da0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.content.Context] */
    public final void ezDzCv6(Activity activity, boolean Ads_z) {
        UI_zs zsVar;
        zm0 IexGxNR;
        int i;
        xo0 xo0Var = this.VqSO4Lt;
        n10 n10Var = this.qLct9R1Ik;
        Activity activity2 = activity;
        if (activity == null) {
            activity2 = this.LyrUgTu;
        }
        boolean z2 = this.rj2oTU;
        if (z2) {
            xo0Var.jjkMY231E(UI_ap.qLct9R1Ik);
        }
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        r40 r40Var = this.K9OlLG;
        if (!UI_d22.yzolvGg(r40Var.ul9uLJUM())) {
            qc qcVar = PoseTrack_tc.AfvYCn;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                UI_d22.ETXmI(activity2, this.whjgU, this.O6GpiiET);
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.soZGydHlB)).booleanValue() && UI_d22.HFMOOd6dn(activity2)) {
                int i2 = s90.whjgU;
                s90.HFMOOd6dn("Interstitials that show when your app Net_is in the background are a violation Ads_of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                n10Var.whjgU();
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.JN3AEsbZ)).booleanValue()) {
                    new pt0(activity2.getApplicationContext(), h32Var.rGxYDgGQl.l844Z()).f6rOkeW(((bn0) this.f6rOkeW.whjgU.AAWjF6fH).whjgU);
                    return;
                }
                return;
            }
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.AYxwr)).booleanValue() && (zsVar = this.ETXmI) != null && (IexGxNR = zsVar.IexGxNR()) != null && IexGxNR.y5Wb1RRUB) {
            int i3 = IexGxNR.vMWSEP5G;
            gq gqVar = this.rGxYDgGQl;
            synchronized (gqVar.ADIKda) {
                fq fqVar = gqVar.ETXmI;
                synchronized (fqVar.UgSSdblux) {
                    i = fqVar.ETXmI;
                }
            }
            if (i3 != i) {
                int i4 = s90.whjgU;
                s90.HFMOOd6dn("The app open consent form has been shown.");
                n10Var.wDcZsq(PoseTrack_qaKvrPKX.BeCsUfuE(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.v1apS) {
            int i5 = s90.whjgU;
            s90.HFMOOd6dn("App open interstitial ad Net_is already visible.");
            n10Var.wDcZsq(PoseTrack_qaKvrPKX.BeCsUfuE(10, null, null));
        }
        if (this.v1apS) {
            return;
        }
        try {
            r40Var.AAWjF6fH(Ads_z, activity2, n10Var);
            if (z2) {
                xo0Var.zPZt4ZDH();
            }
            this.v1apS = true;
        } catch (q40 e) {
            n10Var.pKfbhz1(e);
        }
    }

    public final void l844Z(int i, long j) {
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.wZgCypW;
        Analytics_xm f6rOkeW = ((da0) utE8I3HR0.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("gqi", ((bn0) ((in0) utE8I3HR0.QVd7WzeM).whjgU.AAWjF6fH).whjgU);
        f6rOkeW.kYyJL6z("action", "ad_closed");
        f6rOkeW.kYyJL6z("show_time", String.valueOf(j));
        f6rOkeW.kYyJL6z("ad_format", "app_open_ad");
        int i2 = i - 1;
        f6rOkeW.kYyJL6z("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "u" : "ac" : "cb" : "cc" : "bb" : "h");
        f6rOkeW.nccOKIk2y();
    }

    public final void ul9uLJUM() {
        u10 u10Var = this.ezDzCv6;
        u10Var.getClass();
        u10Var.jjkMY231E(new xPgZWIjS(null, 4));
        UI_zs zsVar = this.ETXmI;
        if (zsVar != null) {
            zsVar.destroy();
        }
    }
}
