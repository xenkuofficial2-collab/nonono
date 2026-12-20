package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_DSxij3ZAC implements PointerInputEventHandler {
    public final /* synthetic */ kZy9MHOj ezDzCv6;
    public final /* synthetic */ float f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public PoseTrack_DSxij3ZAC(float f, bcOBOeMNL bcoboemnl, kZy9MHOj kzy9mhoj, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.f6rOkeW = f;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = kzy9mhoj;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        bcOBOeMNL bcoboemnl = this.whjgU;
        kZy9MHOj kzy9mhoj = this.ezDzCv6;
        bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
        Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new gyXLVAJu(new GLRender_p0i3W26S(25, bcoboemnl, kzy9mhoj, bcoboemnl2), this.f6rOkeW, new Graphics_EP5YqZ(bcoboemnl, 14, kzy9mhoj), new M6ZM7EjC(22, kzy9mhoj, bcoboemnl2, this.l844Z), null), skjdi);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        if (j8bBm6Bc != chvqd) {
            j8bBm6Bc = rHta768t;
        }
        return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
    }
}
