package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class g00 implements p20, g40 {
    public Ads_VXsn68o ADIKda;
    public final lp0 ETXmI;
    public final Executor LyrUgTu;
    public final Context QVd7WzeM;
    public final vQk05GH yzolvGg;
    public boolean wZgCypW = false;
    public boolean K9OlLG = false;
    public final AtomicBoolean AAWjF6fH = new AtomicBoolean();

    public g00(Context context, lp0 lp0Var, vQk05GH vqk05gh, jq jqVar) {
        this.QVd7WzeM = context;
        this.ETXmI = lp0Var;
        this.yzolvGg = vqk05gh;
        this.LyrUgTu = jqVar;
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
    }

    @Override // defpackage.g40
    public final void ezDzCv6(String str) {
        f6rOkeW();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (android.text.TextUtils.equals(r0, "service") != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW() {
        Ads_VXsn68o vXsn68o;
        h2YQEP h2yqep;
        int i;
        int i2;
        ej VqSO4Lt;
        boolean andSet = this.AAWjF6fH.getAndSet(true);
        Executor executor = this.LyrUgTu;
        if (!andSet) {
            if (!((Boolean) ae.wZgCypW.udFZ2CUi()).booleanValue()) {
                i = 3;
                if (!((Boolean) ae.K9OlLG.udFZ2CUi()).booleanValue()) {
                    if (((Boolean) ae.LyrUgTu.udFZ2CUi()).booleanValue()) {
                        try {
                            String optString = new JSONObject(h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z).optString("local_flag_write");
                            if (TextUtils.equals(optString, "client")) {
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    i = 1;
                }
                i2 = i - 1;
                lp0 lp0Var = this.ETXmI;
                Context context = this.QVd7WzeM;
                if (i2 != 1) {
                    VqSO4Lt = h32.YjE2wtb2.qLct9R1Ik.VqSO4Lt(context, vQk05GH.f6rOkeW(), lp0Var);
                } else if (i2 == 2) {
                    VqSO4Lt = h32.YjE2wtb2.qLct9R1Ik.yzolvGg(context, vQk05GH.f6rOkeW(), lp0Var);
                }
                Graphics_eUIIUBuip euiiubuip = EffectDef_gFtJR2g0.l844Z;
                this.ADIKda = new Ads_VXsn68o(context, VqSO4Lt.f6rOkeW("google.afma.sdkConstants.getSdkConstants", euiiubuip, euiiubuip), this.yzolvGg, executor);
                this.wZgCypW = true;
            }
            i = 2;
            i2 = i - 1;
            lp0 lp0Var2 = this.ETXmI;
            Context context2 = this.QVd7WzeM;
            if (i2 != 1) {
            }
            Graphics_eUIIUBuip euiiubuip2 = EffectDef_gFtJR2g0.l844Z;
            this.ADIKda = new Ads_VXsn68o(context2, VqSO4Lt.f6rOkeW("google.afma.sdkConstants.getSdkConstants", euiiubuip2, euiiubuip2), this.yzolvGg, executor);
            this.wZgCypW = true;
        }
        if (this.wZgCypW && (vXsn68o = this.ADIKda) != null) {
            if (!((Boolean) ae.f6rOkeW.udFZ2CUi()).booleanValue()) {
                h2yqep = vXsn68o.pCMOplmOO();
            } else if (((AtomicBoolean) vXsn68o.LyrUgTu).compareAndSet(false, true)) {
                h2YQEP pCMOplmOO = vXsn68o.pCMOplmOO();
                pCMOplmOO.l844Z(new Net_uc(8, vXsn68o), kq.pCMOplmOO);
                h2yqep = pCMOplmOO;
            } else {
                h2yqep = c81.AAWjF6fH;
            }
            if (!this.K9OlLG && ((Boolean) ud.ADIKda.udFZ2CUi()).booleanValue()) {
                h2yqep.l844Z(new Net_uc(25, this), executor);
            }
            EffectDef_L2rF0s4.jFnKp(h2yqep, "persistFlagsClient", kq.pCMOplmOO);
        }
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
        f6rOkeW();
    }

    @Override // defpackage.g40
    public final void ul9uLJUM(k6 k6Var) {
        f6rOkeW();
    }
}
