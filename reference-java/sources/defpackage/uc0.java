package defpackage;

import android.content.Context;
import android.os.Binder;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public abstract class uc0 implements Xaz5EbFQ, ZqhwpIqb {
    public Ads_ca LyrUgTu;
    public pn yzolvGg;
    public final pq ADIKda = new pq();
    public final Object AAWjF6fH = new Object();
    public boolean QVd7WzeM = false;
    public boolean ETXmI = false;

    public static void whjgU(Context context, pq pqVar, Executor executor) {
        if (((Boolean) ud.AAWjF6fH.udFZ2CUi()).booleanValue() || ((Boolean) ud.pCMOplmOO.udFZ2CUi()).booleanValue()) {
            FOORCj fOORCj = new FOORCj();
            fOORCj.ADIKda = context;
            pqVar.l844Z(new Ads_z71(pqVar, 0, fOORCj), executor);
        }
    }

    public final void f6rOkeW() {
        synchronized (this.AAWjF6fH) {
            try {
                this.ETXmI = true;
                if (!this.LyrUgTu.HFMOOd6dn()) {
                    if (this.LyrUgTu.ul9uLJUM()) {
                    }
                    Binder.flushPendingCommands();
                }
                this.LyrUgTu.wZgCypW();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Xaz5EbFQ
    public void rinpGNjq6(int i) {
        int i2 = s90.whjgU;
        s90.ezDzCv6("Cannot connect to remote service, fallback to local instance.");
    }

    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        int i = s90.whjgU;
        s90.ezDzCv6("Disconnected from remote ad request service.");
        this.ADIKda.whjgU(new bd0(1));
    }
}
