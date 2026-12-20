package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_bR0Q07nbX implements PointerInputEventHandler {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Y1pAmPwcu whjgU;

    public /* synthetic */ PoseTrack_bR0Q07nbX(Y1pAmPwcu y1pAmPwcu, int i) {
        this.f6rOkeW = i;
        this.whjgU = y1pAmPwcu;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Y1pAmPwcu y1pAmPwcu = this.whjgU;
        switch (i) {
            case 0:
                Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new mU1QNH(xNqlM46, y1pAmPwcu, null, 0), skjdi);
                return AAWjF6fH == chvqd ? AAWjF6fH : rHta768t;
            default:
                Object AAWjF6fH2 = EffectDef_VVuLd.AAWjF6fH(new mU1QNH(xNqlM46, y1pAmPwcu, null, 1), skjdi);
                return AAWjF6fH2 == chvqd ? AAWjF6fH2 : rHta768t;
        }
    }
}
