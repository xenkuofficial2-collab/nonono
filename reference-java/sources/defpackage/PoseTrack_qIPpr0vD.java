package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_qIPpr0vD implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final /* synthetic */ Object l844Z;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public PoseTrack_qIPpr0vD(ptLakm ptlakm, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.l844Z = ptlakm;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = bcoboemnl3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.ul9uLJUM;
        Object obj2 = this.l844Z;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new h4H6InyB((ptLakm) obj2, this.whjgU, this.ezDzCv6, (bcOBOeMNL) obj, null, 0), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            case 1:
                bcOBOeMNL bcoboemnl = this.whjgU;
                Object pCMOplmOO = StY3WZPBH.pCMOplmOO(xNqlM46, null, new WLwdfdEN(bcoboemnl, 14), new WLwdfdEN(bcoboemnl, 15), new Graphics_bERKTYS2P(bcoboemnl, this.ezDzCv6, (bcOBOeMNL) obj, (bcOBOeMNL) obj2, 25), skjdi, 1);
                return pCMOplmOO == chvqd ? pCMOplmOO : rHta768t;
            default:
                Hdw9Eq9 hdw9Eq9 = new Hdw9Eq9((umLoksz) obj2, this.whjgU, (fz3a4) obj, null);
                qi60KUK qi60kuk = new qi60KUK(this.ezDzCv6, 1);
                jL8WRDF jl8wrdf = PvRAL9.f6rOkeW;
                Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new PoseTrack_qenqFZ4(xNqlM46, hdw9Eq9, qi60kuk, new X6v89H4g(xNqlM46), (Skjdi) null), skjdi);
                if (AAWjF6fH != chvqd) {
                    AAWjF6fH = rHta768t;
                }
                return AAWjF6fH == chvqd ? AAWjF6fH : rHta768t;
        }
    }

    public PoseTrack_qIPpr0vD(umLoksz umloksz, bcOBOeMNL bcoboemnl, fz3a4 fz3a4Var, bcOBOeMNL bcoboemnl2) {
        this.l844Z = umloksz;
        this.whjgU = bcoboemnl;
        this.ul9uLJUM = fz3a4Var;
        this.ezDzCv6 = bcoboemnl2;
    }

    public PoseTrack_qIPpr0vD(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = bcoboemnl3;
        this.l844Z = bcoboemnl4;
    }
}
