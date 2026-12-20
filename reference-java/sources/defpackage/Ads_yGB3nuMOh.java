package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_yGB3nuMOh extends Ads_p2 {
    public final /* synthetic */ String ezDzCv6;
    public final /* synthetic */ t1 l844Z;
    public final /* synthetic */ Ads_nj ul9uLJUM;
    public final /* synthetic */ Context whjgU;

    public Ads_yGB3nuMOh(t1 t1Var, Context context, String str, Ads_nj njVar) {
        this.whjgU = context;
        this.ezDzCv6 = str;
        this.ul9uLJUM = njVar;
        Objects.requireNonNull(t1Var);
        this.l844Z = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.JYMJURE(new Pb4JcqXq(this.whjgU), this.ezDzCv6, this.ul9uLJUM, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "native_ad");
        return new fl0();
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        Ads_dh dhVar;
        Context context = this.whjgU;
        PoseTrack_tc.f6rOkeW(context);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue();
        t1 t1Var = this.l844Z;
        Ads_nj njVar = this.ul9uLJUM;
        String str = this.ezDzCv6;
        if (!booleanValue) {
            Ads_ig igVar = (Ads_ig) t1Var.AAWjF6fH;
            try {
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
                Ads_dh dhVar2 = (Ads_dh) igVar.l844Z(context);
                Parcel ZcicS = dhVar2.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                ZcicS.writeString(str);
                o8.l844Z(ZcicS, njVar);
                ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG = dhVar2.ofb4fG(ZcicS, 1);
                IBinder readStrongBinder = ofb4fG.readStrongBinder();
                ofb4fG.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return queryLocalInterface instanceof tg ? (tg) queryLocalInterface : new Ads_uf(readStrongBinder);
            } catch (QALzkRA | RemoteException unused) {
                s90.AAWjF6fH(5);
                return null;
            }
        }
        try {
            Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(context);
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl");
                if (whjgU == null) {
                    dhVar = null;
                } else {
                    IInterface queryLocalInterface2 = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    dhVar = queryLocalInterface2 instanceof Ads_dh ? (Ads_dh) queryLocalInterface2 : new Ads_dh(whjgU);
                }
                Parcel ZcicS2 = dhVar.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq2);
                ZcicS2.writeString(str);
                o8.l844Z(ZcicS2, njVar);
                ZcicS2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG2 = dhVar.ofb4fG(ZcicS2, 1);
                IBinder readStrongBinder2 = ofb4fG2.readStrongBinder();
                ofb4fG2.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return queryLocalInterface3 instanceof tg ? (tg) queryLocalInterface3 : new Ads_uf(readStrongBinder2);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException e2) {
            e = e2;
            dn HFMOOd6dn = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn.AAWjF6fH("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (e12 e3) {
            e = e3;
            dn HFMOOd6dn2 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn2.AAWjF6fH("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (NullPointerException e4) {
            e = e4;
            dn HFMOOd6dn22 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn22.AAWjF6fH("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        }
    }
}
