package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_tY44sAOx implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public /* synthetic */ PoseTrack_tY44sAOx(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i) {
        this.f6rOkeW = i;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.ezDzCv6;
        bcOBOeMNL bcoboemnl2 = this.whjgU;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                Object ul9uLJUM = PvRAL9.ul9uLJUM(xNqlM46, null, new QIjc9iU(bcoboemnl2, 11), null, new QIjc9iU(bcoboemnl, 12), skjdi, 5);
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
            case 1:
                Object ul9uLJUM2 = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new f1nT5(21, xNqlM46, bcoboemnl2, bcoboemnl), skjdi, 7);
                return ul9uLJUM2 == chvqd ? ul9uLJUM2 : rHta768t;
            case 2:
                XhCyHgS5Z xhCyHgS5Z = new XhCyHgS5Z(bcoboemnl2, 12);
                PoseTrack_xiegq xiegqVar = new PoseTrack_xiegq(bcoboemnl, 1);
                float f = StY3WZPBH.f6rOkeW;
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new FuMy8U3xG(xhCyHgS5Z, xiegqVar, new gt9xXj4M1(5), new gt9xXj4M1(6), null, 1), skjdi);
                if (j8bBm6Bc != chvqd) {
                    j8bBm6Bc = rHta768t;
                }
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            case 3:
                Object ul9uLJUM3 = PvRAL9.ul9uLJUM(xNqlM46, new XhCyHgS5Z(bcoboemnl2, 13), null, null, new XhCyHgS5Z(bcoboemnl, 14), skjdi, 6);
                return ul9uLJUM3 == chvqd ? ul9uLJUM3 : rHta768t;
            case 4:
                Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new S0zrp61M(xNqlM46, this.whjgU, this.ezDzCv6, null, 14), skjdi);
                return AAWjF6fH == chvqd ? AAWjF6fH : rHta768t;
            default:
                Object pCMOplmOO = StY3WZPBH.pCMOplmOO(xNqlM46, null, null, null, new Jw9qmPnLq(bcoboemnl2, bcoboemnl, 4), skjdi, 7);
                return pCMOplmOO == chvqd ? pCMOplmOO : rHta768t;
        }
    }
}
