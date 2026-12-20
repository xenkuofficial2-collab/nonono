package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class Ads_cNgyf2 extends Ads_p2 {
    public final /* synthetic */ String ezDzCv6;
    public final /* synthetic */ Ads_nj ul9uLJUM;
    public final /* synthetic */ Context whjgU;

    public Ads_cNgyf2(t1 t1Var, Context context, String str, Ads_nj njVar) {
        this.whjgU = context;
        this.ezDzCv6 = str;
        this.ul9uLJUM = njVar;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.OpqCGLpaz(new Pb4JcqXq(this.whjgU), this.ezDzCv6, this.ul9uLJUM, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "rewarded");
        return new hn0();
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        Ads_no noVar;
        String str = this.ezDzCv6;
        Ads_nj njVar = this.ul9uLJUM;
        Context context = this.whjgU;
        Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
        try {
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl");
                if (whjgU == null) {
                    noVar = null;
                } else {
                    IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    noVar = queryLocalInterface instanceof Ads_no ? (Ads_no) queryLocalInterface : new Ads_no(whjgU, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator", 4);
                }
                IBinder ubMtR = noVar.ubMtR(pb4JcqXq, str, njVar);
                if (ubMtR == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = ubMtR.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
                return queryLocalInterface2 instanceof jo ? (jo) queryLocalInterface2 : new Ads_ho(ubMtR);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException e2) {
            e = e2;
            s90.ADIKda(e, "#007 Could not call remote method.");
            return null;
        } catch (e12 e3) {
            e = e3;
            s90.ADIKda(e, "#007 Could not call remote method.");
            return null;
        }
    }
}
