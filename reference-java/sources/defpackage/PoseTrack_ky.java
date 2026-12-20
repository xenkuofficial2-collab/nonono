package defpackage;

import android.view.ViewParent;

/* loaded from: classes2.dex */
public final class PoseTrack_ky implements q10 {
    public final da0 AAWjF6fH;
    public final UI_zs ADIKda;
    public final zm0 QVd7WzeM;

    public PoseTrack_ky(UI_zs zsVar, da0 da0Var, zm0 zm0Var) {
        this.ADIKda = zsVar;
        this.AAWjF6fH = da0Var;
        this.QVd7WzeM = zm0Var;
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        UI_zs zsVar;
        String str;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.r9phQ)).booleanValue() || (zsVar = this.ADIKda) == null) {
            return;
        }
        ViewParent parent = zsVar.EdgpIq().getParent();
        while (true) {
            if (parent == null) {
                str = "0";
                break;
            } else {
                if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                    str = "1";
                    break;
                }
                parent = parent.getParent();
            }
        }
        Analytics_xm f6rOkeW = this.AAWjF6fH.f6rOkeW();
        f6rOkeW.kYyJL6z("action", "hcp");
        f6rOkeW.kYyJL6z("hcp", str);
        f6rOkeW.rj2oTU(this.QVd7WzeM);
        f6rOkeW.nccOKIk2y();
    }
}
