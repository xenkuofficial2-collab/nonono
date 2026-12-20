package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final /* synthetic */ class Ads_p90 implements Runnable {
    public final /* synthetic */ UI_KnTaQbWEN AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Ads_p90(UI_KnTaQbWEN knTaQbWEN, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = knTaQbWEN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        UI_KnTaQbWEN knTaQbWEN = this.AAWjF6fH;
        switch (i) {
            case 0:
                try {
                    UI_B85RScQ1 b85RScQ1 = knTaQbWEN.ADIKda;
                    b85RScQ1.getClass();
                    try {
                        mi miVar = (mi) b85RScQ1.AAWjF6fH;
                        if (miVar != null) {
                            miVar.whjgU();
                        }
                    } catch (RemoteException e) {
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    }
                    break;
                } catch (IllegalStateException e2) {
                    bn.HFMOOd6dn(knTaQbWEN.getContext()).AAWjF6fH("BaseAdView.pause", e2);
                    return;
                }
            case 1:
                try {
                    UI_B85RScQ1 b85RScQ12 = knTaQbWEN.ADIKda;
                    b85RScQ12.getClass();
                    try {
                        mi miVar2 = (mi) b85RScQ12.AAWjF6fH;
                        if (miVar2 != null) {
                            miVar2.ezDzCv6();
                        }
                    } catch (RemoteException e3) {
                        s90.ADIKda(e3, "#007 Could not call remote method.");
                    }
                    break;
                } catch (IllegalStateException e4) {
                    bn.HFMOOd6dn(knTaQbWEN.getContext()).AAWjF6fH("BaseAdView.resume", e4);
                    return;
                }
            default:
                try {
                    UI_B85RScQ1 b85RScQ13 = knTaQbWEN.ADIKda;
                    b85RScQ13.getClass();
                    try {
                        mi miVar3 = (mi) b85RScQ13.AAWjF6fH;
                        if (miVar3 != null) {
                            miVar3.wG8XtF();
                            break;
                        }
                    } catch (RemoteException e5) {
                        s90.ADIKda(e5, "#007 Could not call remote method.");
                        return;
                    }
                } catch (IllegalStateException PoseTrack_e6) {
                    bn.HFMOOd6dn(knTaQbWEN.getContext()).AAWjF6fH("BaseAdView.destroy", PoseTrack_e6);
                    return;
                }
                break;
        }
    }
}
