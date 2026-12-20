package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class f80 {
    public final UI_u50 f6rOkeW;

    public f80(UI_u50 u50Var) {
        this.f6rOkeW = u50Var;
    }

    public final void f6rOkeW() {
        x90 qLct9R1Ik = this.f6rOkeW.qLct9R1Ik();
        Ads_ha0 ha0Var = null;
        if (qLct9R1Ik != null) {
            try {
                ha0Var = qLct9R1Ik.qLct9R1Ik();
            } catch (RemoteException unused) {
            }
        }
        if (ha0Var == null) {
            return;
        }
        try {
            ha0Var.whjgU();
        } catch (RemoteException unused2) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }
}
