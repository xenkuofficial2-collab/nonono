package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.AdActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_cshJSvMn extends Ads_p2 {
    public final /* synthetic */ t1 ezDzCv6;
    public final /* synthetic */ AdActivity whjgU;

    public Ads_cshJSvMn(t1 t1Var, AdActivity adActivity) {
        this.whjgU = adActivity;
        Objects.requireNonNull(t1Var);
        this.ezDzCv6 = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.zzf(new Pb4JcqXq(this.whjgU));
    }

    @Override // defpackage.Ads_p2
    public final /* bridge */ /* synthetic */ Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "ad_overlay");
        return null;
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        IInterface qmVar;
        AdActivity adActivity = this.whjgU;
        PoseTrack_tc.f6rOkeW(adActivity);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue();
        t1 t1Var = this.ezDzCv6;
        if (!booleanValue) {
            Ads_ig igVar = (Ads_ig) t1Var.yzolvGg;
            try {
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(adActivity);
                Ads_qm qmVar2 = (Ads_qm) ((sm) igVar.l844Z(adActivity));
                Parcel ZcicS = qmVar2.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                Parcel ofb4fG = qmVar2.ofb4fG(ZcicS, 1);
                IBinder readStrongBinder = ofb4fG.readStrongBinder();
                ofb4fG.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return queryLocalInterface instanceof pm ? (pm) queryLocalInterface : new Ads_nm(readStrongBinder);
            } catch (QALzkRA unused) {
                s90.AAWjF6fH(5);
                return null;
            } catch (RemoteException unused2) {
                s90.AAWjF6fH(5);
                return null;
            }
        }
        try {
            Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(adActivity);
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(adActivity).whjgU("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl");
                int i = rm.ADIKda;
                if (whjgU == null) {
                    qmVar = null;
                } else {
                    IInterface queryLocalInterface2 = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                    qmVar = queryLocalInterface2 instanceof sm ? (sm) queryLocalInterface2 : new Ads_qm(whjgU);
                }
                Ads_qm qmVar3 = (Ads_qm) qmVar;
                Parcel ZcicS2 = qmVar3.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq2);
                Parcel ofb4fG2 = qmVar3.ofb4fG(ZcicS2, 1);
                IBinder readStrongBinder2 = ofb4fG2.readStrongBinder();
                ofb4fG2.recycle();
                int i2 = Ads_om.ADIKda;
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return queryLocalInterface3 instanceof pm ? (pm) queryLocalInterface3 : new Ads_nm(readStrongBinder2);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException | e12 | NullPointerException e2) {
            dn HFMOOd6dn = bn.HFMOOd6dn(adActivity.getApplicationContext());
            t1Var.getClass();
            HFMOOd6dn.AAWjF6fH("ClientApiBroker.createAdOverlay", e2);
            return null;
        }
    }
}
