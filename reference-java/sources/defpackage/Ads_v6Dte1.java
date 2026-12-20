package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class Ads_v6Dte1 extends n8 implements tIomBPYCO {
    public static tIomBPYCO asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
        return queryLocalInterface instanceof tIomBPYCO ? (tIomBPYCO) queryLocalInterface : new RZs1wskt(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper", 4);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        dbfut jjqDwrrL9;
        nHZlb84 nhzlb84 = null;
        dbfut dbfutVar = null;
        if (i == 1) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            ArrayList createTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
                nhzlb84 = queryLocalInterface instanceof nHZlb84 ? (nHZlb84) queryLocalInterface : new Fhck2uU(readStrongBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback", 4);
            }
            o8.UgSSdblux(parcel);
            prewarm(MknLd6D, createTypedArrayList, nhzlb84);
        } else if (i == 2) {
            PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            endSession(MknLd6D2, readString);
        } else {
            if (i != 3) {
                return false;
            }
            PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            boolean Ads_z = parcel.readInt() != 0;
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
                if (queryLocalInterface2 instanceof dbfut) {
                    dbfutVar = (dbfut) queryLocalInterface2;
                } else {
                    jjqDwrrL9 = new JjqDwrrL9(readStrongBinder2, "com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback", 4);
                    o8.UgSSdblux(parcel);
                    open(MknLd6D3, readString2, readString3, bundle, Ads_z, jjqDwrrL9);
                }
            }
            jjqDwrrL9 = dbfutVar;
            o8.UgSSdblux(parcel);
            open(MknLd6D3, readString2, readString3, bundle, Ads_z, jjqDwrrL9);
        }
        parcel2.writeNoException();
        return true;
    }
}
