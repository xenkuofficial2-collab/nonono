package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class UI_if0 implements oe0 {
    public final Object UgSSdblux;
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public final Context whjgU;

    public UI_if0(Context context, Executor executor, kv kvVar, ym0 ym0Var, da0 da0Var) {
        this.whjgU = context;
        this.ezDzCv6 = kvVar;
        this.ul9uLJUM = executor;
        this.l844Z = ym0Var;
        this.UgSSdblux = da0Var;
    }

    @Override // defpackage.oe0
    public final boolean f6rOkeW(in0 in0Var, zm0 zm0Var) {
        String str;
        dn0 dn0Var;
        switch (this.f6rOkeW) {
            case 0:
                Context context = this.whjgU;
                if ((context instanceof Activity) && gd.f6rOkeW(context)) {
                    try {
                        str = zm0Var.v1apS.getString("tab_url");
                    } catch (Exception unused) {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
                break;
            default:
                if (((dd) this.ul9uLJUM) != null && (dn0Var = zm0Var.rj2oTU) != null && dn0Var.f6rOkeW != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.oe0
    public final h2YQEP whjgU(in0 in0Var, zm0 zm0Var) {
        String str;
        int i = this.f6rOkeW;
        Object obj = this.UgSSdblux;
        switch (i) {
            case 0:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.h7yR2)).booleanValue()) {
                    Analytics_xm f6rOkeW = ((da0) obj).f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "cstm_tbs_rndr");
                    f6rOkeW.nccOKIk2y();
                }
                try {
                    str = zm0Var.v1apS.getString("tab_url");
                } catch (Exception unused) {
                    str = null;
                }
                return PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new Ads_hf0(this, str != null ? Uri.parse(str) : null, in0Var, zm0Var, (bn0) in0Var.whjgU.AAWjF6fH, 0), (Executor) this.ul9uLJUM);
            default:
                qg0 qg0Var = new qg0(new View(this.whjgU), null, un.LjzdkTaiR, (an0) zm0Var.O6GpiiET.get(0));
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(in0Var, zm0Var, (String) null);
                hv hvVar = (hv) this.ezDzCv6;
                UI_gv gvVar = new UI_gv(hvVar.ul9uLJUM, hvVar.l844Z, m1A8Hm7, qg0Var);
                f10 f10Var = (f10) gvVar.rGxYDgGQl.ul9uLJUM();
                p10 p10Var = (p10) gvVar.LjzdkTaiR.ul9uLJUM();
                d40 d40Var = (d40) gvVar.u7AVZt5.ul9uLJUM();
                UI_a40 a40Var = (UI_a40) gvVar.j8bBm6Bc.ul9uLJUM();
                ox oxVar = (ox) gvVar.LyrUgTu.ul9uLJUM();
                GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ();
                oJUnVTXYQ.LyrUgTu = new AtomicBoolean(false);
                oJUnVTXYQ.ADIKda = f10Var;
                oJUnVTXYQ.AAWjF6fH = p10Var;
                oJUnVTXYQ.QVd7WzeM = d40Var;
                oJUnVTXYQ.ETXmI = a40Var;
                oJUnVTXYQ.yzolvGg = oxVar;
                dn0 dn0Var = zm0Var.rj2oTU;
                UI_cd cdVar = new UI_cd(oJUnVTXYQ, dn0Var.whjgU, dn0Var.f6rOkeW);
                yo0 yo0Var = (yo0) obj;
                Objects.requireNonNull(yo0Var);
                t1 t1Var = new t1(yo0Var, (Object) wo0.CUSTOM_RENDER_SYN, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, ((jq) this.l844Z).whjgU(new Ads_xk0(4, new WorkMgr_UtE8I3HR0(this, 25, cdVar))));
                t1 f6rOkeW2 = ((yo0) t1Var.LyrUgTu).f6rOkeW(t1Var.rGxYDgGQl(), wo0.CUSTOM_RENDER_ACK);
                return new t1((yo0) f6rOkeW2.LyrUgTu, f6rOkeW2.ADIKda, (String) f6rOkeW2.AAWjF6fH, (h2YQEP) f6rOkeW2.QVd7WzeM, (List) f6rOkeW2.ETXmI, (h2YQEP) PoseTrack_fr1.nxY6Wnl((h2YQEP) f6rOkeW2.yzolvGg, new ij(2, PoseTrack_fr1.YjE2wtb2(gvVar.jFnKp())), kq.pCMOplmOO)).rGxYDgGQl();
        }
    }

    public UI_if0(Context context, hv hvVar, yo0 yo0Var, jq jqVar, dd ddVar) {
        this.whjgU = context;
        this.ezDzCv6 = hvVar;
        this.UgSSdblux = yo0Var;
        this.l844Z = jqVar;
        this.ul9uLJUM = ddVar;
    }
}
