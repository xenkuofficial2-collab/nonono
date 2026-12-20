package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class cp0 implements s30, o10, u30 {
    public final hp0 AAWjF6fH;
    public final kp0 ADIKda;

    public cp0(Context context, kp0 kp0Var) {
        this.ADIKda = kp0Var;
        this.AAWjF6fH = hp0.pCMOplmOO(context, 13);
    }

    @Override // defpackage.s30
    public final void HFMOOd6dn() {
        if (((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            this.AAWjF6fH.f6rOkeW();
        }
    }

    @Override // defpackage.s30
    public final void l844Z() {
    }

    @Override // defpackage.o10
    public final void ul9uLJUM(Ads_q90 q90Var) {
        if (((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            String kyvkgun = q90Var.f6rOkeW().toString();
            hp0 hp0Var = this.AAWjF6fH;
            hp0Var.vnhhF08tq(kyvkgun);
            hp0Var.whjgU(false);
            this.ADIKda.f6rOkeW(hp0Var);
        }
    }

    @Override // defpackage.u30
    public final void wG8XtF() {
    }

    @Override // defpackage.u30
    public final void wZgCypW() {
        if (((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            hp0 hp0Var = this.AAWjF6fH;
            hp0Var.whjgU(true);
            this.ADIKda.f6rOkeW(hp0Var);
        }
    }
}
