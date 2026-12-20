package defpackage;

import android.os.RemoteException;

/* loaded from: classes.dex */
public final class aS5QdZz extends UI_KnTaQbWEN {
    public bbMhSW[] getAdSizes() {
        return (bbMhSW[]) this.ADIKda.pCMOplmOO;
    }

    public epYvk getAppEventListener() {
        return (epYvk) this.ADIKda.ADIKda;
    }

    public FvmIop getVideoController() {
        return (FvmIop) this.ADIKda.ul9uLJUM;
    }

    public eSe10M getVideoOptions() {
        return (eSe10M) this.ADIKda.QVd7WzeM;
    }

    public void setAdSizes(bbMhSW... bbmhswArr) {
        if (bbmhswArr == null || bbmhswArr.length <= 0) {
            Analytics_hLre3N.wZgCypW("The supported ad sizes must contain at least one valid ad size.");
        } else {
            this.ADIKda.yzolvGg(bbmhswArr);
        }
    }

    public void setAppEventListener(epYvk epyvk) {
        this.ADIKda.LyrUgTu(epyvk);
    }

    public void setManualImpressionsEnabled(boolean Ads_z) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.f6rOkeW = Ads_z;
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null) {
                miVar.qoO48dx(Ads_z);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public void setVideoOptions(eSe10M ese10m) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.QVd7WzeM = ese10m;
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null) {
                miVar.m4bYvCvjS(ese10m == null ? null : new mr0(ese10m));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
