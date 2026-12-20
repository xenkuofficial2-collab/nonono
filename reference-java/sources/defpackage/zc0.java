package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class zc0 implements ad0 {
    public final o20 ezDzCv6;
    public final Map f6rOkeW;
    public final jq whjgU;

    public zc0(Map map, jq jqVar, o20 o20Var) {
        this.f6rOkeW = map;
        this.whjgU = jqVar;
        this.ezDzCv6 = o20Var;
    }

    @Override // defpackage.ad0
    public final h2YQEP HFMOOd6dn(pn pnVar) {
        this.ezDzCv6.fOimT(pnVar);
        f71 j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(new gc0(3));
        int i = 0;
        for (String str : ((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aB2c1)).split(",")) {
            tr1 tr1Var = (tr1) this.f6rOkeW.get(str.trim());
            if (tr1Var != null) {
                j8bBm6Bc = PoseTrack_fr1.HyZdy(j8bBm6Bc, gc0.class, new c5(tr1Var, 8, pnVar), this.whjgU);
            }
        }
        j8bBm6Bc.l844Z(new Ads_z71(j8bBm6Bc, i, new yc0(0, this)), kq.pCMOplmOO);
        return j8bBm6Bc;
    }
}
