package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class wc extends q0 {
    public final pq O6GpiiET;
    public final Net_jv1 v1apS;

    public wc(String str, pq pqVar) {
        super(0, str, new mc(pqVar));
        this.O6GpiiET = pqVar;
        Net_jv1 jv1Var = new Net_jv1();
        this.v1apS = jv1Var;
        if (Net_jv1.ezDzCv6()) {
            Object obj = null;
            jv1Var.l844Z("onNetworkRequest", new Graphics_hp(str, "GET", obj, obj, 23));
        }
    }

    @Override // defpackage.q0
    public final void ADIKda(Object obj) {
        m0 m0Var = (m0) obj;
        Map map = m0Var.ezDzCv6;
        int i = m0Var.f6rOkeW;
        Net_jv1 jv1Var = this.v1apS;
        jv1Var.getClass();
        if (Net_jv1.ezDzCv6()) {
            jv1Var.l844Z("onNetworkResponse", new pv(i, map));
            if (i < 200 || i >= 300) {
                jv1Var.l844Z("onNetworkRequestError", new f91(null, 7));
            }
        }
        byte[] bArr = m0Var.whjgU;
        if (Net_jv1.ezDzCv6() && bArr != null) {
            jv1Var.l844Z("onNetworkResponseBody", new yc0(11, bArr));
        }
        this.O6GpiiET.f6rOkeW(m0Var);
    }

    @Override // defpackage.q0
    public final dFMsijD pCMOplmOO(m0 m0Var) {
        return new dFMsijD(m0Var, PoseTrack_RG1xsfDXV.efpUr(m0Var));
    }
}
