package defpackage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class UI_DMjHHT implements XKOUBzeFB {
    public final /* synthetic */ lcJCxw9yq AAWjF6fH;
    public final /* synthetic */ AW1fgN ADIKda;
    public final /* synthetic */ DataModel_EyVXRY ETXmI;
    public final /* synthetic */ PoseTrack_FyL4l QVd7WzeM;
    public final /* synthetic */ View yzolvGg;

    public UI_DMjHHT(AW1fgN aW1fgN, lcJCxw9yq lcjcxw9yq, PoseTrack_FyL4l fyL4l, DataModel_EyVXRY eyVXRY, View view) {
        this.ADIKda = aW1fgN;
        this.AAWjF6fH = lcjcxw9yq;
        this.QVd7WzeM = fyL4l;
        this.ETXmI = eyVXRY;
        this.yzolvGg = view;
    }

    @Override // defpackage.XKOUBzeFB
    public final void ezDzCv6(fQrfCTWK fqrfctwk, uWFZd8 uwfzd8) {
        boolean Ads_z;
        Neb3bh neb3bh = null;
        switch (ytZRkBG.f6rOkeW[uwfzd8.ordinal()]) {
            case 1:
                EffectDef_kpF3wsvz.udFZ2CUi(this.ADIKda, null, Pi26iq7t.ETXmI, new UI_ruZAPGb(this.ETXmI, this.QVd7WzeM, fqrfctwk, this, this.yzolvGg, (Skjdi) null, 15), 1);
                return;
            case 2:
                lcJCxw9yq lcjcxw9yq = this.AAWjF6fH;
                if (lcjcxw9yq != null) {
                    dFMsijD dfmsijd = (dFMsijD) lcjcxw9yq.QVd7WzeM;
                    synchronized (dfmsijd.AAWjF6fH) {
                        try {
                            synchronized (dfmsijd.AAWjF6fH) {
                                Ads_z = dfmsijd.ADIKda;
                            }
                            if (!Ads_z) {
                                ArrayList arrayList = (ArrayList) dfmsijd.ETXmI;
                                dfmsijd.ETXmI = (ArrayList) dfmsijd.QVd7WzeM;
                                dfmsijd.QVd7WzeM = arrayList;
                                dfmsijd.ADIKda = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((Skjdi) arrayList.get(i)).resumeWith(RHta768t.f6rOkeW);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                PoseTrack_FyL4l fyL4l = this.QVd7WzeM;
                synchronized (fyL4l.whjgU) {
                    if (fyL4l.rj2oTU) {
                        fyL4l.rj2oTU = false;
                        neb3bh = fyL4l.LjzdkTaiR();
                    }
                }
                if (neb3bh != null) {
                    ((PoseTrack_fPHcPXCO) neb3bh).resumeWith(RHta768t.f6rOkeW);
                    return;
                }
                return;
            case 3:
                PoseTrack_FyL4l fyL4l2 = this.QVd7WzeM;
                synchronized (fyL4l2.whjgU) {
                    fyL4l2.rj2oTU = true;
                }
                return;
            case 4:
                this.QVd7WzeM.v1apS();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                Analytics_hLre3N.ADIKda();
                return;
        }
    }
}
