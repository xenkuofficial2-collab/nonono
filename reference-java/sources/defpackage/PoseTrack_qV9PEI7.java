package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_qV9PEI7 implements PointerInputEventHandler {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public /* synthetic */ PoseTrack_qV9PEI7(bcOBOeMNL bcoboemnl, int i) {
        this.f6rOkeW = i;
        this.whjgU = bcoboemnl;
    }

    public static final void f6rOkeW(float f, PoseTrack_QktTpJUK qktTpJUK, bcOBOeMNL bcoboemnl, float f2) {
        ((dLG4I) bcoboemnl.getValue()).invoke(Float.valueOf((((float) Math.pow(EffectDef_p54LN8d.j8bBm6Bc((f2 - f) / (((int) (qktTpJUK.lfEweIeJ >> 32)) - (2.0f * f)), TimelineKeyframeEngine.ezDzCv6, 1.0f), 1.7000000476837158d)) * 74.0f) + 6.0f));
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        int i2 = 3;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        bcOBOeMNL bcoboemnl = this.whjgU;
        switch (i) {
            case 0:
                Object ul9uLJUM = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new QIjc9iU(bcoboemnl, 3), skjdi, 7);
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
            case 1:
                Object ul9uLJUM2 = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new vQg7V(bcoboemnl, 17), skjdi, 7);
                return ul9uLJUM2 == chvqd ? ul9uLJUM2 : rHta768t;
            case 2:
                Object ul9uLJUM3 = PvRAL9.ul9uLJUM(xNqlM46, null, new vQg7V(bcoboemnl, 18), null, new vQg7V(bcoboemnl, 19), skjdi, 5);
                return ul9uLJUM3 == chvqd ? ul9uLJUM3 : rHta768t;
            case 3:
                Object ul9uLJUM4 = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new UI_b87gYzZ(bcoboemnl, i2), skjdi, 7);
                return ul9uLJUM4 == chvqd ? ul9uLJUM4 : rHta768t;
            case 4:
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new Nv4p3A1D(bcoboemnl, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            default:
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                Object j8bBm6Bc2 = EffectDef_a21.j8bBm6Bc(qktTpJUK, new OnSaWO8R(qktTpJUK.f6rOkeW() * 13.0f, qktTpJUK, bcoboemnl, null), skjdi);
                return j8bBm6Bc2 == chvqd ? j8bBm6Bc2 : rHta768t;
        }
    }
}
