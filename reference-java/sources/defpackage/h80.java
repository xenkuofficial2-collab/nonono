package defpackage;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class h80 extends xy {
    public final Context ETXmI;
    public final n10 K9OlLG;
    public boolean LjzdkTaiR;
    public final r40 LyrUgTu;
    public final kn0 O6GpiiET;
    public final b20 VqSO4Lt;
    public final gz qLct9R1Ik;
    public final pt0 rGxYDgGQl;
    public final Ads_wo rj2oTU;
    public final da0 v1apS;
    public final xo0 wZgCypW;
    public final WeakReference yzolvGg;

    public h80(PoseTrack_d2cKHXQx d2ckhxqx, Context context, UI_zs zsVar, r40 r40Var, xo0 xo0Var, n10 n10Var, b20 b20Var, gz gzVar, zm0 zm0Var, pt0 pt0Var, kn0 kn0Var, da0 da0Var) {
        super(d2ckhxqx);
        this.LjzdkTaiR = false;
        this.ETXmI = context;
        this.LyrUgTu = r40Var;
        this.yzolvGg = new WeakReference(zsVar);
        this.wZgCypW = xo0Var;
        this.K9OlLG = n10Var;
        this.VqSO4Lt = b20Var;
        this.qLct9R1Ik = gzVar;
        this.rGxYDgGQl = pt0Var;
        eo eoVar = zm0Var.ETXmI;
        this.rj2oTU = new Ads_wo(eoVar != null ? eoVar.ADIKda : "", eoVar != null ? eoVar.AAWjF6fH : 1);
        this.O6GpiiET = kn0Var;
        this.v1apS = da0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ezDzCv6(Activity activity, boolean Ads_z) {
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        r40 r40Var = this.LyrUgTu;
        boolean yzolvGg = UI_d22.yzolvGg(r40Var.ul9uLJUM());
        Context context = this.ETXmI;
        n10 n10Var = this.K9OlLG;
        if (!yzolvGg) {
            qc qcVar = PoseTrack_tc.AfvYCn;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                UI_d22.ETXmI(context, this.whjgU, this.v1apS);
            }
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.soZGydHlB)).booleanValue() && UI_d22.HFMOOd6dn(context)) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("Rewarded ads that show when your app Net_is in the background are a violation Ads_of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                n10Var.whjgU();
                if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.JN3AEsbZ)).booleanValue()) {
                    this.rGxYDgGQl.f6rOkeW(((bn0) this.f6rOkeW.whjgU.AAWjF6fH).whjgU);
                    return;
                }
                return;
            }
        }
        if (this.LjzdkTaiR) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("The rewarded ad have been showed.");
            n10Var.wDcZsq(PoseTrack_qaKvrPKX.BeCsUfuE(10, null, null));
            return;
        }
        this.LjzdkTaiR = true;
        UI_ap apVar = UI_ap.qLct9R1Ik;
        xo0 xo0Var = this.wZgCypW;
        xo0Var.jjkMY231E(apVar);
        if (activity == null) {
            activity = context;
        }
        try {
            r40Var.AAWjF6fH(Ads_z, activity, n10Var);
            xo0Var.zPZt4ZDH();
        } catch (q40 e) {
            n10Var.pKfbhz1(e);
        }
    }

    public final void finalize() {
        try {
            UI_zs zsVar = (UI_zs) this.yzolvGg.get();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DaKZR)).booleanValue()) {
                if (!this.LjzdkTaiR && zsVar != null) {
                    kq.UgSSdblux.execute(new jt(zsVar, 6));
                }
            } else if (zsVar != null) {
                zsVar.destroy();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }
}
