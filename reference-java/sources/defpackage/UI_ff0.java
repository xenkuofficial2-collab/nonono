package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;

/* loaded from: classes2.dex */
public final class UI_ff0 extends n8 implements lk {
    public final /* synthetic */ UI_gf0 AAWjF6fH;
    public final re0 ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_ff0(UI_gf0 gf0Var, re0 re0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        this.AAWjF6fH = gf0Var;
        this.ADIKda = re0Var;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        Ads_vj vjVar;
        UI_gf0 gf0Var = this.AAWjF6fH;
        re0 re0Var = this.ADIKda;
        if (i == 1) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            gf0Var.ul9uLJUM = (View) Pb4JcqXq.VyNX2(MknLd6D);
            ((jf0) re0Var.ezDzCv6).pCMOplmOO();
        } else if (i == 2) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            ((jf0) re0Var.ezDzCv6).LhNpRwR(0, readString);
        } else if (i == 3) {
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            rGxYDgGQl(q90Var);
        } else {
            if (i != 4) {
                return false;
            }
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                vjVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
                vjVar = queryLocalInterface instanceof Ads_vj ? (Ads_vj) queryLocalInterface : new Ads_vj(readStrongBinder);
            }
            o8.UgSSdblux(parcel);
            gf0Var.l844Z = vjVar;
            ((jf0) re0Var.ezDzCv6).pCMOplmOO();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.lk
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        ((jf0) this.ADIKda.ezDzCv6).aAVitH(q90Var);
    }
}
