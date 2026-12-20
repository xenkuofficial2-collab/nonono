package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class wc0 extends uc0 {
    public int K9OlLG;
    public String wZgCypW;

    @Override // defpackage.Xaz5EbFQ
    public final void oi1me3gJ() {
        synchronized (this.AAWjF6fH) {
            try {
                if (!this.ETXmI) {
                    this.ETXmI = true;
                    try {
                        try {
                            int i = this.K9OlLG;
                            if (i == 2) {
                                ((jn) this.LyrUgTu.rGxYDgGQl()).XhH81k9D(this.yzolvGg, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Wdbqe)).booleanValue() ? new tc0(this.ADIKda, this.yzolvGg) : new sc0(this));
                            } else if (i == 3) {
                                ((jn) this.LyrUgTu.rGxYDgGQl()).b8aw51l(this.wZgCypW, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Wdbqe)).booleanValue() ? new tc0(this.ADIKda, this.yzolvGg) : new sc0(this));
                            } else {
                                this.ADIKda.whjgU(new bd0(1));
                            }
                        } catch (Throwable th) {
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("RemoteUrlAndCacheKeyClientTask.onConnected", th);
                            this.ADIKda.whjgU(new bd0(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.ADIKda.whjgU(new bd0(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.uc0, defpackage.ZqhwpIqb
    public final void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        int i = s90.whjgU;
        s90.ezDzCv6("Cannot connect to remote service, fallback to local instance.");
        this.ADIKda.whjgU(new bd0(1));
    }
}
