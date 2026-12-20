package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_Dt9EQlL implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ int UgSSdblux;
    public final /* synthetic */ float ezDzCv6;
    public final /* synthetic */ dLG4I f6rOkeW;
    public final /* synthetic */ OeH2scV0n l844Z;
    public final /* synthetic */ float ul9uLJUM;
    public final /* synthetic */ List whjgU;

    public PoseTrack_Dt9EQlL(dLG4I dlg4i, List list, float f, float f2, OeH2scV0n oeH2scV0n, int i, bcOBOeMNL bcoboemnl) {
        this.f6rOkeW = dlg4i;
        this.whjgU = list;
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = oeH2scV0n;
        this.UgSSdblux = i;
        this.HFMOOd6dn = bcoboemnl;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
        Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(qktTpJUK, new C3SiHIT8X(this.f6rOkeW, this.whjgU, this.ezDzCv6, qktTpJUK.f6rOkeW() * 14.0f, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, null), skjdi);
        return j8bBm6Bc == cHVQD.ADIKda ? j8bBm6Bc : RHta768t.f6rOkeW;
    }
}
