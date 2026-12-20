package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Ads_y90 implements z20, HgJy4y4c, q10, k10, k20 {
    public final tn0 AAWjF6fH;
    public final Context ADIKda;
    public final in0 ETXmI;
    public final be0 LyrUgTu;
    public final da0 QVd7WzeM;
    public Boolean VqSO4Lt;
    public final String wZgCypW;
    public final zm0 yzolvGg;
    public long K9OlLG = -1;
    public final AtomicBoolean rj2oTU = new AtomicBoolean(false);
    public final AtomicBoolean rGxYDgGQl = new AtomicBoolean(false);
    public final boolean qLct9R1Ik = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.sMrqKdx7)).booleanValue();

    public Ads_y90(Context context, tn0 tn0Var, da0 da0Var, in0 in0Var, zm0 zm0Var, be0 be0Var, String str) {
        this.ADIKda = context;
        this.AAWjF6fH = tn0Var;
        this.QVd7WzeM = da0Var;
        this.ETXmI = in0Var;
        this.yzolvGg = zm0Var;
        this.LyrUgTu = be0Var;
        this.wZgCypW = str;
    }

    @Override // defpackage.k20
    public final void ADIKda() {
        if (ezDzCv6()) {
            this.rGxYDgGQl.set(true);
            h32 h32Var = h32.YjE2wtb2;
            h32Var.QVd7WzeM.getClass();
            this.K9OlLG = System.currentTimeMillis();
            Analytics_xm ul9uLJUM = ul9uLJUM("presentation");
            qc qcVar = PoseTrack_tc.CQOy3m;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && UgSSdblux()) {
                boolean Ads_z = !UI_d22.HFMOOd6dn(this.ADIKda);
                AtomicBoolean atomicBoolean = this.rj2oTU;
                atomicBoolean.set(Ads_z);
                ul9uLJUM.kYyJL6z("foreground", true != atomicBoolean.get() ? "0" : "1");
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.rUC2C)).booleanValue() && UgSSdblux()) {
                ul9uLJUM.kYyJL6z("fg_al", true != h32Var.HFMOOd6dn.K9OlLG() ? "0" : "1");
            }
            ul9uLJUM.nccOKIk2y();
        }
    }

    @Override // defpackage.z20
    public final void JDp16() {
        if (ezDzCv6()) {
            Analytics_xm ul9uLJUM = ul9uLJUM("adapter_impression");
            ul9uLJUM.kYyJL6z("imp_type", String.valueOf(this.yzolvGg.l844Z));
            if (this.rGxYDgGQl.get()) {
                ul9uLJUM.kYyJL6z("Ads_po", "1");
                h32.YjE2wtb2.QVd7WzeM.getClass();
                ul9uLJUM.kYyJL6z("pil", String.valueOf(System.currentTimeMillis() - this.K9OlLG));
            } else {
                ul9uLJUM.kYyJL6z("Ads_po", "0");
            }
            qc qcVar = PoseTrack_tc.CQOy3m;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && UgSSdblux()) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                ul9uLJUM.kYyJL6z("foreground", true != UI_d22.HFMOOd6dn(this.ADIKda) ? "1" : "0");
                ul9uLJUM.kYyJL6z("fg_show", true != this.rj2oTU.get() ? "0" : "1");
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.rUC2C)).booleanValue() && UgSSdblux()) {
                ul9uLJUM.kYyJL6z("fg_al", true == h32.YjE2wtb2.HFMOOd6dn.K9OlLG() ? "1" : "0");
            }
            ul9uLJUM.nccOKIk2y();
        }
    }

    public final boolean UgSSdblux() {
        int i = this.yzolvGg.whjgU;
        return i == 2 || i == 5 || i == 6 || i == 7;
    }

    public final boolean ezDzCv6() {
        String str;
        if (this.VqSO4Lt == null) {
            synchronized (this) {
                if (this.VqSO4Lt == null) {
                    String str2 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zPZt4ZDH);
                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                    try {
                        str = UI_d22.jFnKp(this.ADIKda);
                    } catch (RemoteException unused) {
                        str = null;
                    }
                    boolean Ads_z = false;
                    if (str2 != null && str != null) {
                        try {
                            Ads_z = Pattern.matches(str2, str);
                        } catch (RuntimeException e) {
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CsiActionsListener.isPatternMatched", e);
                        }
                    }
                    this.VqSO4Lt = Boolean.valueOf(Ads_z);
                }
            }
        }
        return this.VqSO4Lt.booleanValue();
    }

    public final void l844Z(Analytics_xm xmVar) {
        if (!this.yzolvGg.whjgU()) {
            xmVar.nccOKIk2y();
            return;
        }
        ja0 ja0Var = ((da0) xmVar.QVd7WzeM).f6rOkeW;
        String whjgU = ja0Var.UgSSdblux.whjgU((ConcurrentHashMap) xmVar.AAWjF6fH);
        h32.YjE2wtb2.QVd7WzeM.getClass();
        HRz2F9a hRz2F9a = new HRz2F9a(2, System.currentTimeMillis(), ((bn0) this.ETXmI.whjgU.AAWjF6fH).whjgU, whjgU);
        be0 be0Var = this.LyrUgTu;
        be0Var.getClass();
        be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        boolean ezDzCv6 = ezDzCv6();
        zm0 zm0Var = this.yzolvGg;
        if (ezDzCv6 || zm0Var.whjgU()) {
            Analytics_xm ul9uLJUM = ul9uLJUM("impression");
            ul9uLJUM.kYyJL6z("imp_type", String.valueOf(zm0Var.l844Z));
            if (this.K9OlLG > 0) {
                h32.YjE2wtb2.QVd7WzeM.getClass();
                ul9uLJUM.kYyJL6z("p_imp_l", String.valueOf(System.currentTimeMillis() - this.K9OlLG));
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CQOy3m)).booleanValue() && UgSSdblux()) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                ul9uLJUM.kYyJL6z("foreground", true != UI_d22.HFMOOd6dn(this.ADIKda) ? "1" : "0");
                ul9uLJUM.kYyJL6z("fg_show", true == this.rj2oTU.get() ? "1" : "0");
            }
            l844Z(ul9uLJUM);
        }
    }

    @Override // defpackage.k10
    public final void pKfbhz1(q40 q40Var) {
        if (this.qLct9R1Ik) {
            Analytics_xm ul9uLJUM = ul9uLJUM("ifts");
            ul9uLJUM.kYyJL6z("reason", "exception");
            if (!TextUtils.isEmpty(q40Var.getMessage())) {
                ul9uLJUM.kYyJL6z("msg", q40Var.getMessage());
            }
            ul9uLJUM.nccOKIk2y();
        }
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        if (this.yzolvGg.whjgU()) {
            l844Z(ul9uLJUM("click"));
        }
    }

    public final Analytics_xm ul9uLJUM(String str) {
        in0 in0Var = this.ETXmI;
        PoseTrack_BwRocq bwRocq = in0Var.whjgU;
        UI_c30 c30Var = in0Var.f6rOkeW;
        Analytics_xm f6rOkeW = this.QVd7WzeM.f6rOkeW();
        f6rOkeW.kYyJL6z("gqi", ((bn0) bwRocq.AAWjF6fH).whjgU);
        zm0 zm0Var = this.yzolvGg;
        f6rOkeW.rj2oTU(zm0Var);
        f6rOkeW.kYyJL6z("action", str);
        f6rOkeW.kYyJL6z("ad_format", this.wZgCypW.toUpperCase(Locale.ROOT));
        List list = zm0Var.rGxYDgGQl;
        if (!list.isEmpty()) {
            f6rOkeW.kYyJL6z("ancn", (String) list.get(0));
        }
        if (zm0Var.whjgU()) {
            h32 h32Var = h32.YjE2wtb2;
            f6rOkeW.kYyJL6z("device_connectivity", true != h32Var.pCMOplmOO.ADIKda(this.ADIKda) ? "offline" : "online");
            h32Var.QVd7WzeM.getClass();
            f6rOkeW.kYyJL6z("event_timestamp", String.valueOf(System.currentTimeMillis()));
            f6rOkeW.kYyJL6z("offline_ad", "1");
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B7MRo)).booleanValue()) {
            boolean Ads_z = EffectDef_swMCD5Wa.DeqBrqJkz((mn0) c30Var.AAWjF6fH) != 1;
            f6rOkeW.kYyJL6z("scar", String.valueOf(Ads_z));
            if (Ads_z) {
                sw1 sw1Var = ((mn0) c30Var.AAWjF6fH).ul9uLJUM;
                f6rOkeW.kYyJL6z("ragent", sw1Var.kYyJL6z);
                f6rOkeW.kYyJL6z("rtype", EffectDef_swMCD5Wa.Nz1TwXGk(EffectDef_swMCD5Wa.IexGxNR(sw1Var)));
            }
        }
        return f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    @Override // defpackage.k10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wDcZsq(Ads_q90 q90Var) {
        String str;
        Ads_q90 q90Var2;
        if (this.qLct9R1Ik) {
            Analytics_xm ul9uLJUM = ul9uLJUM("ifts");
            ul9uLJUM.kYyJL6z("reason", "adapter");
            int i = q90Var.ADIKda;
            String str2 = q90Var.AAWjF6fH;
            if (q90Var.QVd7WzeM.equals("com.google.android.gms.ads") && (q90Var2 = q90Var.ETXmI) != null && !q90Var2.QVd7WzeM.equals("com.google.android.gms.ads")) {
                Ads_q90 q90Var3 = q90Var.ETXmI;
                i = q90Var3.ADIKda;
                str2 = q90Var3.AAWjF6fH;
            }
            if (i >= 0) {
                ul9uLJUM.kYyJL6z("arec", String.valueOf(i));
            }
            Pattern pattern = this.AAWjF6fH.f6rOkeW;
            if (pattern != null && str2 != null) {
                Matcher matcher = pattern.matcher(str2);
                if (matcher.find()) {
                    str = matcher.group();
                    if (str != null) {
                        ul9uLJUM.kYyJL6z("areec", str);
                    }
                    ul9uLJUM.nccOKIk2y();
                }
            }
            str = null;
            if (str != null) {
            }
            ul9uLJUM.nccOKIk2y();
        }
    }

    @Override // defpackage.z20
    public final void wZgCypW() {
        if (ezDzCv6()) {
            ul9uLJUM("adapter_shown").nccOKIk2y();
        }
    }

    @Override // defpackage.k10
    public final void whjgU() {
        if (this.qLct9R1Ik) {
            Analytics_xm ul9uLJUM = ul9uLJUM("ifts");
            ul9uLJUM.kYyJL6z("reason", "blocked");
            ul9uLJUM.nccOKIk2y();
        }
    }
}
