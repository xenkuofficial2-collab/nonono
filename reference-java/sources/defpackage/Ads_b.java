package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_b extends Ads_p2 {
    public final /* synthetic */ Ads_nj ezDzCv6;
    public final /* synthetic */ t1 ul9uLJUM;
    public final /* synthetic */ Context whjgU;

    public Ads_b(t1 t1Var, Context context, Ads_nj njVar) {
        this.whjgU = context;
        this.ezDzCv6 = njVar;
        Objects.requireNonNull(t1Var);
        this.ul9uLJUM = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.KZQH4xdDe(new Pb4JcqXq(this.whjgU), this.ezDzCv6, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final /* bridge */ /* synthetic */ Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "ads_preloader");
        return null;
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        Ads_ar arVar;
        oq jpVar;
        Context context = this.whjgU;
        Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
        PoseTrack_tc.f6rOkeW(context);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue();
        t1 t1Var = this.ul9uLJUM;
        Ads_nj njVar = this.ezDzCv6;
        if (!booleanValue) {
            Ads_ig igVar = (Ads_ig) t1Var.LyrUgTu;
            try {
                Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(context);
                Ads_ar arVar2 = (Ads_ar) igVar.l844Z(context);
                Parcel ZcicS = arVar2.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq2);
                o8.l844Z(ZcicS, njVar);
                ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG = arVar2.ofb4fG(ZcicS, 1);
                IBinder readStrongBinder = ofb4fG.readStrongBinder();
                ofb4fG.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                return queryLocalInterface instanceof oq ? (oq) queryLocalInterface : new Ads_jp(readStrongBinder);
            } catch (QALzkRA | RemoteException | NullPointerException unused) {
                s90.AAWjF6fH(5);
                return null;
            }
        }
        try {
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl");
                if (whjgU == null) {
                    arVar = null;
                } else {
                    IInterface queryLocalInterface2 = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                    arVar = queryLocalInterface2 instanceof Ads_ar ? (Ads_ar) queryLocalInterface2 : new Ads_ar(whjgU);
                }
                Parcel ZcicS2 = arVar.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq);
                o8.l844Z(ZcicS2, njVar);
                ZcicS2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG2 = arVar.ofb4fG(ZcicS2, 1);
                IBinder readStrongBinder2 = ofb4fG2.readStrongBinder();
                ofb4fG2.recycle();
                if (readStrongBinder2 == null) {
                    jpVar = null;
                } else {
                    IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                    jpVar = queryLocalInterface3 instanceof oq ? (oq) queryLocalInterface3 : new Ads_jp(readStrongBinder2);
                }
                jpVar.HB8Lld(njVar);
                return jpVar;
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException e2) {
            e = e2;
            dn HFMOOd6dn = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn.AAWjF6fH("ClientApiBroker.getAdPreloader", e);
            return null;
        } catch (e12 e3) {
            e = e3;
            dn HFMOOd6dn2 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn2.AAWjF6fH("ClientApiBroker.getAdPreloader", e);
            return null;
        } catch (NullPointerException e4) {
            e = e4;
            dn HFMOOd6dn22 = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn22.AAWjF6fH("ClientApiBroker.getAdPreloader", e);
            return null;
        }
    }
}
