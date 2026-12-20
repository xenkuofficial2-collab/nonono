package defpackage;

import android.os.Message;

/* loaded from: classes2.dex */
public final class oj0 extends PtZjJ {
    @Override // defpackage.PtZjJ
    public final void f6rOkeW(Message message) {
        try {
            super.f6rOkeW(message);
        } catch (Throwable th) {
            h32 h32Var = h32.YjE2wtb2;
            UI_d22 d22Var = h32Var.ezDzCv6;
            if (h32Var.pCMOplmOO.l844Z != null) {
                try {
                    ((Boolean) ne.whjgU.udFZ2CUi()).booleanValue();
                } catch (IllegalStateException unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobHandler.handleMessage", e);
        }
    }
}
