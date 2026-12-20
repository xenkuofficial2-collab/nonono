package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_x2pHAD implements PointerInputEventHandler {
    public final /* synthetic */ float ezDzCv6;
    public final /* synthetic */ DiUbf f6rOkeW;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ float whjgU;

    public PoseTrack_x2pHAD(DiUbf diUbf, float f, float f2, bcOBOeMNL bcoboemnl) {
        this.f6rOkeW = diUbf;
        this.whjgU = f;
        this.ezDzCv6 = f2;
        this.ul9uLJUM = bcoboemnl;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new K3jFwh9(this.f6rOkeW, this.whjgU, this.ezDzCv6, this.ul9uLJUM, null), skjdi);
        return j8bBm6Bc == cHVQD.ADIKda ? j8bBm6Bc : RHta768t.f6rOkeW;
    }
}
