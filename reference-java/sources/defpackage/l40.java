package defpackage;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class l40 extends xy {
    public final Context ETXmI;
    public final gz K9OlLG;
    public final xo0 LyrUgTu;
    public boolean O6GpiiET;
    public final pt0 VqSO4Lt;
    public final n10 qLct9R1Ik;
    public final da0 rGxYDgGQl;
    public final gq rj2oTU;
    public final r40 wZgCypW;
    public final WeakReference yzolvGg;

    public l40(PoseTrack_d2cKHXQx d2ckhxqx, Context context, UI_zs zsVar, xo0 xo0Var, r40 r40Var, gz gzVar, pt0 pt0Var, n10 n10Var, gq gqVar, da0 da0Var) {
        super(d2ckhxqx);
        this.O6GpiiET = false;
        this.ETXmI = context;
        this.yzolvGg = new WeakReference(zsVar);
        this.LyrUgTu = xo0Var;
        this.wZgCypW = r40Var;
        this.K9OlLG = gzVar;
        this.VqSO4Lt = pt0Var;
        this.qLct9R1Ik = n10Var;
        this.rj2oTU = gqVar;
        this.rGxYDgGQl = da0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ezDzCv6(Activity activity, boolean Ads_z) {
        zm0 IexGxNR;
        int i;
        Context context = this.ETXmI;
        n10 n10Var = this.qLct9R1Ik;
        xo0 xo0Var = this.LyrUgTu;
        xo0Var.jjkMY231E(UI_ap.qLct9R1Ik);
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        r40 r40Var = this.wZgCypW;
        if (!UI_d22.yzolvGg(r40Var.ul9uLJUM())) {
            qc qcVar = PoseTrack_tc.AfvYCn;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                UI_d22.ETXmI(context, this.whjgU, this.rGxYDgGQl);
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.soZGydHlB)).booleanValue() && UI_d22.HFMOOd6dn(context)) {
                int i2 = s90.whjgU;
                s90.HFMOOd6dn("Interstitials that show when your app Net_is in the background are a violation Ads_of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                n10Var.whjgU();
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.JN3AEsbZ)).booleanValue()) {
                    this.VqSO4Lt.f6rOkeW(((bn0) this.f6rOkeW.whjgU.AAWjF6fH).whjgU);
                    return;
                }
                return;
            }
        }
        UI_zs zsVar = (UI_zs) this.yzolvGg.get();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.AYxwr)).booleanValue() && zsVar != null && (IexGxNR = zsVar.IexGxNR()) != null && IexGxNR.y5Wb1RRUB) {
            int i3 = IexGxNR.vMWSEP5G;
            gq gqVar = this.rj2oTU;
            synchronized (gqVar.ADIKda) {
                fq fqVar = gqVar.ETXmI;
                synchronized (fqVar.UgSSdblux) {
                    i = fqVar.ETXmI;
                }
            }
            if (i3 != i) {
                int i4 = s90.whjgU;
                s90.HFMOOd6dn("The interstitial consent form has been shown.");
                n10Var.wDcZsq(PoseTrack_qaKvrPKX.BeCsUfuE(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.O6GpiiET) {
            int i5 = s90.whjgU;
            s90.HFMOOd6dn("The interstitial ad has been shown.");
            n10Var.wDcZsq(PoseTrack_qaKvrPKX.BeCsUfuE(10, null, null));
        }
        if (this.O6GpiiET) {
            return;
        }
        if (activity == null) {
            activity = context;
        }
        try {
            r40Var.AAWjF6fH(Ads_z, activity, n10Var);
            xo0Var.zPZt4ZDH();
            this.O6GpiiET = true;
        } catch (q40 e) {
            n10Var.pKfbhz1(e);
        }
    }

    public final void finalize() {
        try {
            UI_zs zsVar = (UI_zs) this.yzolvGg.get();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DaKZR)).booleanValue()) {
                if (!this.O6GpiiET && zsVar != null) {
                    kq.UgSSdblux.execute(new jt(zsVar, 4));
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
