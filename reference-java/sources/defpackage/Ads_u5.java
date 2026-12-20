package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class Ads_u5 extends n8 implements yv {
    public final Ads_rz ADIKda;

    public Ads_u5(Ads_rz rzVar) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.ADIKda = rzVar;
    }

    @Override // defpackage.yv
    public final void ETXmI() {
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            f14kZkD(q90Var);
        } else if (i == 2) {
            wG8XtF();
        } else if (i == 3) {
            rDKpR1();
        } else if (i != 4 && i != 5) {
            return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.yv
    public final void f14kZkD(Ads_q90 q90Var) {
        if (this.ADIKda != null) {
            q90Var.f6rOkeW();
        }
    }

    @Override // defpackage.yv
    public final void rDKpR1() {
        Ads_rz rzVar = this.ADIKda;
        if (rzVar != null) {
            UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) rzVar.wG8XtF;
            sfPYoFu.getClass();
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            s90.ezDzCv6("Adapter called onAdClosed.");
            try {
                ((uj) sfPYoFu.AAWjF6fH).ezDzCv6();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // defpackage.yv
    public final void wG8XtF() {
        Ads_rz rzVar = this.ADIKda;
        if (rzVar != null) {
            UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) rzVar.wG8XtF;
            sfPYoFu.getClass();
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            s90.ezDzCv6("Adapter called onAdOpened.");
            try {
                ((uj) sfPYoFu.AAWjF6fH).AAWjF6fH();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // defpackage.yv
    public final void whjgU() {
    }
}
