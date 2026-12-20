package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_lo extends n8 implements mo {
    public Ads_lo() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        go foVar;
        switch (i) {
            case 1:
                whjgU();
                break;
            case 2:
                ezDzCv6();
                break;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    foVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    foVar = queryLocalInterface instanceof go ? (go) queryLocalInterface : new Ads_fo(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                d15MIt(foVar);
                break;
            case 4:
                int readInt = parcel.readInt();
                o8.UgSSdblux(parcel);
                YjE2wtb2(readInt);
                break;
            case 5:
                Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
                o8.UgSSdblux(parcel);
                gXH4ys8L(q90Var);
                break;
            case 6:
                pCMOplmOO();
                break;
            case 7:
                ADIKda();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
