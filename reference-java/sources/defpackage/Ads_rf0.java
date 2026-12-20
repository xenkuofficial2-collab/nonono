package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_rf0 extends n8 implements pk {
    public final /* synthetic */ UI_gf0 AAWjF6fH;
    public final re0 ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_rf0(UI_gf0 gf0Var, re0 re0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        this.AAWjF6fH = gf0Var;
        this.ADIKda = re0Var;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        zj yjVar;
        re0 re0Var = this.ADIKda;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                yjVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                yjVar = queryLocalInterface instanceof zj ? (zj) queryLocalInterface : new Ads_yj(readStrongBinder);
            }
            o8.UgSSdblux(parcel);
            this.AAWjF6fH.ul9uLJUM = yjVar;
            ((jf0) re0Var.ezDzCv6).pCMOplmOO();
        } else if (i == 2) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            ((jf0) re0Var.ezDzCv6).LhNpRwR(0, readString);
        } else {
            if (i != 3) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            rGxYDgGQl(q90Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.pk
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        ((jf0) this.ADIKda.ezDzCv6).aAVitH(q90Var);
    }
}
