package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class jh0 implements HgJy4y4c, c40 {
    public q7 ADIKda;

    @Override // defpackage.c40
    public final synchronized void jaf6vzc1U() {
        q7 q7Var = this.ADIKda;
        if (q7Var != null) {
            try {
                q7Var.wZgCypW();
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
    }

    @Override // defpackage.HgJy4y4c
    public final synchronized void qKXwb9() {
        q7 q7Var = this.ADIKda;
        if (q7Var != null) {
            try {
                q7Var.wZgCypW();
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
    }

    @Override // defpackage.c40
    public final synchronized void vm8bbaTX() {
    }
}
