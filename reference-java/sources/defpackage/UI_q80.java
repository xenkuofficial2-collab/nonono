package defpackage;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class UI_q80 {
    public final y4 AAWjF6fH;
    public final ox ADIKda;
    public final UI_c6 ETXmI;
    public final Executor HFMOOd6dn;
    public final da0 K9OlLG;
    public final be0 LyrUgTu;
    public final q00 O6GpiiET;
    public final zo QVd7WzeM;
    public final a30 UgSSdblux;
    public final sw VqSO4Lt;
    public final v10 ezDzCv6;
    public final f10 f6rOkeW;
    public final g20 l844Z;
    public final UI_a40 pCMOplmOO;
    public final u80 qLct9R1Ik;
    public final w00 rGxYDgGQl;
    public final pa0 rj2oTU;
    public final b20 ul9uLJUM;
    public final Ads_p00 v1apS;
    public final rq0 wZgCypW;
    public final b40 whjgU;
    public final v20 yzolvGg;

    public UI_q80(f10 f10Var, v10 v10Var, b20 b20Var, g20 g20Var, a30 a30Var, Executor executor, UI_a40 a40Var, ox oxVar, y4 y4Var, zo zoVar, UI_c6 c6Var, v20 v20Var, be0 be0Var, rq0 rq0Var, da0 da0Var, b40 b40Var, sw swVar, u80 u80Var, pa0 pa0Var, w00 w00Var, q00 q00Var, Ads_p00 p00Var) {
        this.f6rOkeW = f10Var;
        this.ezDzCv6 = v10Var;
        this.ul9uLJUM = b20Var;
        this.l844Z = g20Var;
        this.UgSSdblux = a30Var;
        this.HFMOOd6dn = executor;
        this.pCMOplmOO = a40Var;
        this.ADIKda = oxVar;
        this.AAWjF6fH = y4Var;
        this.QVd7WzeM = zoVar;
        this.ETXmI = c6Var;
        this.yzolvGg = v20Var;
        this.LyrUgTu = be0Var;
        this.wZgCypW = rq0Var;
        this.K9OlLG = da0Var;
        this.whjgU = b40Var;
        this.VqSO4Lt = swVar;
        this.qLct9R1Ik = u80Var;
        this.rj2oTU = pa0Var;
        this.rGxYDgGQl = w00Var;
        this.O6GpiiET = q00Var;
        this.v1apS = p00Var;
    }

    public static final pq whjgU(UI_zs zsVar, String str, String str2, ba0 ba0Var, kp0 kp0Var) {
        qc qcVar = PoseTrack_tc.IiCqZky;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var, "rendering-webview-load-html-start");
        }
        pq pqVar = new pq();
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.UPqvNMx)).booleanValue()) {
            hp0 pCMOplmOO = hp0.pCMOplmOO(zsVar.getContext(), Token.DOT);
            pCMOplmOO.f6rOkeW();
            EffectDef_s4NUsDJA4.jFnKp(pqVar, kp0Var, pCMOplmOO, false);
        }
        zsVar.WfEYtijf().wZgCypW = new AssetMgmt_rZXh6A5(ba0Var, pqVar);
        zsVar.rinpGNjq6(str, str2);
        return pqVar;
    }

    public final void f6rOkeW(UI_zs zsVar, boolean Ads_z, ah ahVar, ba0 ba0Var) {
        UI_a6 a6Var;
        qc qcVar = PoseTrack_tc.IiCqZky;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var, "rendering-configure-webview-start");
        }
        int i = 5;
        zsVar.WfEYtijf().rGxYDgGQl(new HgJy4y4c() { // from class: p80
            @Override // defpackage.HgJy4y4c
            public final /* synthetic */ void qKXwb9() {
                UI_q80.this.f6rOkeW.qKXwb9();
            }
        }, this.ul9uLJUM, this.l844Z, new pg() { // from class: n80
            @Override // defpackage.pg
            public final /* synthetic */ void yAWRFT8N(String str, String str2) {
                UI_q80.this.UgSSdblux.yAWRFT8N(str, str2);
            }
        }, new y70(2, this), Ads_z, ahVar, this.AAWjF6fH, new zk(5, this), this.QVd7WzeM, this.LyrUgTu, this.wZgCypW, this.K9OlLG, null, this.whjgU, null, null, null, this.VqSO4Lt, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS);
        zsVar.setOnTouchListener(new View.OnTouchListener() { // from class: o80
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                UI_q80 q80Var = UI_q80.this;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HWwJL)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
                    q80Var.qLct9R1Ik.f6rOkeW = motionEvent;
                }
                q80Var.AAWjF6fH.whjgU = true;
                if (view == null) {
                    return false;
                }
                view.performClick();
                return false;
            }
        });
        zsVar.setOnClickListener(new UI_s1(3, this));
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.TPBS1O)).booleanValue() && (a6Var = this.ETXmI.whjgU) != null) {
            a6Var.HFMOOd6dn(zsVar.EdgpIq());
        }
        UI_a40 a40Var = this.pCMOplmOO;
        Executor executor = this.HFMOOd6dn;
        a40Var.ojng3(zsVar, executor);
        a40Var.ojng3(new i70(zsVar, 2), executor);
        a40Var.zPZt4ZDH(zsVar.EdgpIq());
        zsVar.f14kZkD("/trackActiveViewUnit", new PoseTrack_vg(this, i, zsVar));
        ox oxVar = this.ADIKda;
        oxVar.getClass();
        oxVar.qLct9R1Ik = new WeakReference(zsVar);
        if (((Boolean) scVar2.f6rOkeW(qcVar)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var, "rendering-configure-webview-end");
        }
    }
}
