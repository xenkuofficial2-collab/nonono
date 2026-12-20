package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class rc0 extends uc0 {
    public final vQk05GH K9OlLG;
    public final UI_c30 VqSO4Lt;
    public final Context wZgCypW;

    public rc0(Context context, vQk05GH vqk05gh, UI_c30 c30Var) {
        this.wZgCypW = context;
        this.K9OlLG = vqk05gh;
        this.VqSO4Lt = c30Var;
    }

    @Override // defpackage.Xaz5EbFQ
    public final void oi1me3gJ() {
        synchronized (this.AAWjF6fH) {
            if (!this.ETXmI) {
                this.ETXmI = true;
                try {
                    ((jn) this.LyrUgTu.rGxYDgGQl()).fOimT(this.K9OlLG.ADIKda);
                    this.VqSO4Lt.mo11f6rOkeW();
                } catch (RemoteException e) {
                    this.VqSO4Lt.l844Z(e);
                }
            }
        }
    }

    @Override // defpackage.uc0, defpackage.Xaz5EbFQ
    public final void rinpGNjq6(int i) {
        int i2 = s90.whjgU;
        s90.ezDzCv6("Cannot connect to remote service, fallback to local instance.");
        this.VqSO4Lt.l844Z(new RemoteException(H6OWkXZ5h.wZgCypW("Connection suspended with cause: ", i, new StringBuilder(String.valueOf(i).length() + 33))));
    }

    @Override // defpackage.uc0, defpackage.ZqhwpIqb
    public final void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        super.vnhhF08tq(nmSZyOoG);
        this.VqSO4Lt.l844Z(new RemoteException("Connection failed: ".concat(String.valueOf(nmSZyOoG.ETXmI))));
    }
}
