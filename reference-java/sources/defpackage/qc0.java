package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class qc0 extends uc0 {
    public final Context K9OlLG;
    public final Executor VqSO4Lt;
    public final /* synthetic */ int wZgCypW;

    public qc0(Context context, jq jqVar, int i) {
        this.wZgCypW = i;
        switch (i) {
            case 1:
                this.K9OlLG = context;
                this.VqSO4Lt = jqVar;
                this.LyrUgTu = new Ads_ca(context, h32.YjE2wtb2.rGxYDgGQl.l844Z(), this, this, 2);
                break;
            default:
                this.K9OlLG = context;
                this.VqSO4Lt = jqVar;
                this.LyrUgTu = new Ads_ca(context, h32.YjE2wtb2.rGxYDgGQl.l844Z(), this, this, 2);
                break;
        }
    }

    public h2YQEP ezDzCv6(pn pnVar) {
        synchronized (this.AAWjF6fH) {
            try {
                if (this.QVd7WzeM) {
                    return this.ADIKda;
                }
                this.QVd7WzeM = true;
                this.yzolvGg = pnVar;
                this.LyrUgTu.yzolvGg();
                pq pqVar = this.ADIKda;
                pqVar.ADIKda.l844Z(new UI_n50(7, this), kq.pCMOplmOO);
                uc0.whjgU(this.K9OlLG, pqVar, this.VqSO4Lt);
                return pqVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Xaz5EbFQ
    public final void oi1me3gJ() {
        switch (this.wZgCypW) {
            case 0:
                synchronized (this.AAWjF6fH) {
                    try {
                        if (!this.ETXmI) {
                            this.ETXmI = true;
                            try {
                                try {
                                    ((jn) this.LyrUgTu.rGxYDgGQl()).mGCpGuKJ(this.yzolvGg, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Wdbqe)).booleanValue() ? new tc0(this.ADIKda, this.yzolvGg) : new sc0(this));
                                } catch (Throwable th) {
                                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("RemoteAdRequestClientTask.onConnected", th);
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
                return;
            default:
                synchronized (this.AAWjF6fH) {
                    try {
                        if (!this.ETXmI) {
                            this.ETXmI = true;
                            try {
                                ((jn) this.LyrUgTu.rGxYDgGQl()).KGq6Kc274(this.yzolvGg, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Wdbqe)).booleanValue() ? new tc0(this.ADIKda, this.yzolvGg) : new sc0(this));
                            } catch (RemoteException | IllegalArgumentException unused2) {
                                this.ADIKda.whjgU(new bd0(1));
                            } catch (Throwable th3) {
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("RemoteSignalsClientTask.onConnected", th3);
                                this.ADIKda.whjgU(new bd0(1));
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }

    @Override // defpackage.uc0, defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        switch (this.wZgCypW) {
            case 0:
                int i = s90.whjgU;
                s90.ezDzCv6("Cannot connect to remote service, fallback to local instance.");
                this.ADIKda.whjgU(new bd0(1));
                break;
            default:
                super.vnhhF08tq(nmSZyOoG);
                break;
        }
    }
}
