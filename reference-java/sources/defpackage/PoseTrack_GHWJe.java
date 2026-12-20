package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_GHWJe implements PointerInputEventHandler {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public PoseTrack_GHWJe(JFQRMx jFQRMx, FHdArsFQ3 fHdArsFQ3) {
        this.f6rOkeW = 2;
        this.ezDzCv6 = jFQRMx;
        this.whjgU = fHdArsFQ3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.ezDzCv6;
        Object obj2 = this.whjgU;
        switch (i) {
            case 0:
                Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new JmGljJ(xNqlM46, (FHdArsFQ3) obj2, (FfwSpBk) obj, null, 2), skjdi);
                return AAWjF6fH == chvqd ? AAWjF6fH : rHta768t;
            case 1:
                Object ul9uLJUM = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new Graphics_LOUczobE((MnRVUi) obj2, 7, (bcOBOeMNL) obj), skjdi, 7);
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
            case 2:
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                qktTpJUK.getClass();
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new cS32FiX94((JFQRMx) obj, new WorkMgr_w0(2, EffectDef_ts0.tGbU5au(qktTpJUK).j8bBm6Bc), (FHdArsFQ3) obj2, null, 3), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            default:
                Object j8bBm6Bc2 = EffectDef_a21.j8bBm6Bc(xNqlM46, new uzSc443m((WBOC9) obj2, (OeH2scV0n) obj, null, 3), skjdi);
                return j8bBm6Bc2 == chvqd ? j8bBm6Bc2 : rHta768t;
        }
    }

    public /* synthetic */ PoseTrack_GHWJe(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }
}
