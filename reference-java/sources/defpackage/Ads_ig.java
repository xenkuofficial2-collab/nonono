package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class Ads_ig extends DRR6J {
    public final /* synthetic */ int ul9uLJUM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ads_ig(String str, int i) {
        super(str);
        this.ul9uLJUM = i;
    }

    public mi VqSO4Lt(Context context, c12 c12Var, String str, pj pjVar, int i) {
        c12 c12Var2;
        String str2;
        pj pjVar2;
        int i2;
        Ads_yi yiVar;
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue()) {
            try {
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
                try {
                    IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.ChimeraAdManagerCreatorImpl");
                    if (whjgU == null) {
                        c12Var2 = c12Var;
                        str2 = str;
                        pjVar2 = pjVar;
                        i2 = i;
                        yiVar = null;
                    } else {
                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                        c12Var2 = c12Var;
                        str2 = str;
                        pjVar2 = pjVar;
                        i2 = i;
                        yiVar = queryLocalInterface instanceof Ads_yi ? (Ads_yi) queryLocalInterface : new Ads_yi(whjgU);
                    }
                    IBinder ubMtR = yiVar.ubMtR(pb4JcqXq, c12Var2, str2, pjVar2, i2);
                    if (ubMtR != null) {
                        IInterface queryLocalInterface2 = ubMtR.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                        return queryLocalInterface2 instanceof mi ? (mi) queryLocalInterface2 : new Ads_oh(ubMtR);
                    }
                } catch (Exception e) {
                    throw new e12(e);
                }
            } catch (RemoteException e2) {
                e = e2;
                Exception exc = e;
                bn.HFMOOd6dn(context).AAWjF6fH("AdManagerCreator.newAdManagerByDynamiteLoader", exc);
                s90.ADIKda(exc, "#007 Could not call remote method.");
                return null;
            } catch (e12 e3) {
                e = e3;
                Exception exc2 = e;
                bn.HFMOOd6dn(context).AAWjF6fH("AdManagerCreator.newAdManagerByDynamiteLoader", exc2);
                s90.ADIKda(exc2, "#007 Could not call remote method.");
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                Exception exc22 = e;
                bn.HFMOOd6dn(context).AAWjF6fH("AdManagerCreator.newAdManagerByDynamiteLoader", exc22);
                s90.ADIKda(exc22, "#007 Could not call remote method.");
                return null;
            }
        } else {
            try {
                IBinder ubMtR2 = ((Ads_yi) l844Z(context)).ubMtR(new Pb4JcqXq(context), c12Var, str, pjVar, i);
                if (ubMtR2 != null) {
                    IInterface queryLocalInterface3 = ubMtR2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    return queryLocalInterface3 instanceof mi ? (mi) queryLocalInterface3 : new Ads_oh(ubMtR2);
                }
            } catch (QALzkRA | RemoteException unused) {
                s90.AAWjF6fH(3);
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.DRR6J
    public final /* synthetic */ Object ul9uLJUM(IBinder iBinder) {
        switch (this.ul9uLJUM) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                return queryLocalInterface instanceof qf ? (qf) queryLocalInterface : new Ads_of(iBinder);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                return queryLocalInterface2 instanceof sm ? (sm) queryLocalInterface2 : new Ads_qm(iBinder);
            case 2:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                return queryLocalInterface3 instanceof Ads_zy ? (Ads_zy) queryLocalInterface3 : new Ads_zy(iBinder);
            case 3:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface4 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                return queryLocalInterface4 instanceof Ads_dh ? (Ads_dh) queryLocalInterface4 : new Ads_dh(iBinder);
            case 4:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface5 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                return queryLocalInterface5 instanceof Ads_yi ? (Ads_yi) queryLocalInterface5 : new Ads_yi(iBinder);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface6 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                return queryLocalInterface6 instanceof Ads_ar ? (Ads_ar) queryLocalInterface6 : new Ads_ar(iBinder);
        }
    }
}
