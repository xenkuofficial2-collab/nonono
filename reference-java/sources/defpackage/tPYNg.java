package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class tPYNg extends BpZA3S2u {
    public final pvwaZB whjgU;

    public tPYNg(pvwaZB pvwazb) {
        super(4);
        this.whjgU = pvwazb;
    }

    @Override // defpackage.BpZA3S2u
    public final /* bridge */ /* synthetic */ void UgSSdblux(WorkMgr_UtE8I3HR0 utE8I3HR0, boolean Ads_z) {
    }

    @Override // defpackage.BpZA3S2u
    public final void ezDzCv6(Status status) {
        this.whjgU.whjgU(new TXjpR0(status));
    }

    @Override // defpackage.BpZA3S2u
    public final boolean f6rOkeW(sm6AP4URp sm6ap4urp) {
        if (sm6ap4urp.LyrUgTu.get(null) == null) {
            return false;
        }
        Analytics_hLre3N.K9OlLG();
        return false;
    }

    @Override // defpackage.BpZA3S2u
    public final void l844Z(sm6AP4URp sm6ap4urp) {
        try {
            pCMOplmOO(sm6ap4urp);
        } catch (DeadObjectException e) {
            ezDzCv6(BpZA3S2u.HFMOOd6dn(e));
            throw e;
        } catch (RemoteException e2) {
            ezDzCv6(BpZA3S2u.HFMOOd6dn(e2));
        } catch (RuntimeException e3) {
            this.whjgU.whjgU(e3);
        }
    }

    public final void pCMOplmOO(sm6AP4URp sm6ap4urp) {
        if (sm6ap4urp.LyrUgTu.remove(null) == null) {
            this.whjgU.ezDzCv6(Boolean.FALSE);
        } else {
            Analytics_hLre3N.K9OlLG();
        }
    }

    @Override // defpackage.BpZA3S2u
    public final void ul9uLJUM(Exception exc) {
        this.whjgU.whjgU(exc);
    }

    @Override // defpackage.BpZA3S2u
    public final MLInfer_WIy18LJq[] whjgU(sm6AP4URp sm6ap4urp) {
        if (sm6ap4urp.LyrUgTu.get(null) == null) {
            return null;
        }
        Analytics_hLre3N.K9OlLG();
        return null;
    }
}
