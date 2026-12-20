package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_z extends Ads_p2 {
    public final /* synthetic */ t1 ezDzCv6;
    public final /* synthetic */ Context whjgU;

    public Ads_z(t1 t1Var, Context context) {
        this.whjgU = context;
        Objects.requireNonNull(t1Var);
        this.ezDzCv6 = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.E9Jdjt(new Pb4JcqXq(this.whjgU), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "mobile_ads_settings");
        return new cm0();
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        Ads_zy zyVar;
        Context context = this.whjgU;
        PoseTrack_tc.f6rOkeW(context);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue();
        t1 t1Var = this.ezDzCv6;
        if (!booleanValue) {
            Ads_ig igVar = (Ads_ig) t1Var.QVd7WzeM;
            try {
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
                Ads_zy zyVar2 = (Ads_zy) igVar.l844Z(context);
                Parcel ZcicS = zyVar2.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG = zyVar2.ofb4fG(ZcicS, 1);
                IBinder readStrongBinder = ofb4fG.readStrongBinder();
                ofb4fG.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                return queryLocalInterface instanceof ly ? (ly) queryLocalInterface : new Ads_tx(readStrongBinder);
            } catch (QALzkRA | RemoteException unused) {
                s90.AAWjF6fH(5);
                return null;
            }
        }
        try {
            Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(context);
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl");
                if (whjgU == null) {
                    zyVar = null;
                } else {
                    IInterface queryLocalInterface2 = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                    zyVar = queryLocalInterface2 instanceof Ads_zy ? (Ads_zy) queryLocalInterface2 : new Ads_zy(whjgU);
                }
                Parcel ZcicS2 = zyVar.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq2);
                ZcicS2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG2 = zyVar.ofb4fG(ZcicS2, 1);
                IBinder readStrongBinder2 = ofb4fG2.readStrongBinder();
                ofb4fG2.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                return queryLocalInterface3 instanceof ly ? (ly) queryLocalInterface3 : new Ads_tx(readStrongBinder2);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException e2) {
            e = e2;
            dn HFMOOd6dn = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn.AAWjF6fH("ClientApiBroker.getMobileAdsSettingsManager", e);
            return null;
        } catch (e12 e3) {
            e = e3;
            dn HFMOOd6dn2 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn2.AAWjF6fH("ClientApiBroker.getMobileAdsSettingsManager", e);
            return null;
        } catch (NullPointerException e4) {
            e = e4;
            dn HFMOOd6dn22 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn22.AAWjF6fH("ClientApiBroker.getMobileAdsSettingsManager", e);
            return null;
        }
    }
}
