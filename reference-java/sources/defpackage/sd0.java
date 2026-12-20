package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class sd0 implements y10, j10 {
    public static int ETXmI;
    public static final Object QVd7WzeM = new Object();
    public final vd0 AAWjF6fH;
    public final ms1 ADIKda;

    public sd0(vd0 vd0Var, ms1 ms1Var) {
        this.AAWjF6fH = vd0Var;
        this.ADIKda = ms1Var;
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        f6rOkeW(false);
    }

    public final void f6rOkeW(boolean Ads_z) {
        int i;
        int intValue;
        qc qcVar = PoseTrack_tc.nCCX3NG;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && !this.ADIKda.rGxYDgGQl()) {
            Object obj = QVd7WzeM;
            synchronized (obj) {
                i = ETXmI;
                intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ZEs6HvYC)).intValue();
            }
            if (i < intValue) {
                vd0 vd0Var = this.AAWjF6fH;
                vo0 l844Z = vd0Var.l844Z.l844Z(new Bundle());
                l844Z.l844Z(new Ads_z71(l844Z, 0, new GLRender_NOXDWhz(vd0Var, Ads_z)), kq.pCMOplmOO);
                synchronized (obj) {
                    ETXmI++;
                }
            }
        }
    }

    @Override // defpackage.y10
    public final void l844Z() {
        f6rOkeW(true);
    }
}
