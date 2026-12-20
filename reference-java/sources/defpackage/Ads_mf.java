package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_mf extends n8 implements nf {
    public static final /* synthetic */ int ADIKda = 0;

    public Ads_mf() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        gf ffVar;
        switch (i) {
            case 1:
                String readString = parcel.readString();
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                X9AvorPge(MknLd6D, readString);
                parcel2.writeNoException();
                return true;
            case 2:
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                PXDHu efpUr = efpUr(readString2);
                parcel2.writeNoException();
                o8.l844Z(parcel2, efpUr);
                return true;
            case 3:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                pEOZpdvmo(MknLd6D2);
                parcel2.writeNoException();
                return true;
            case 4:
                ETXmI();
                parcel2.writeNoException();
                return true;
            case 5:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                parcel.readInt();
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                hRCPsn(MknLd6D3);
                parcel2.writeNoException();
                return true;
            case 7:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                a38pU(MknLd6D4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    ffVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    ffVar = queryLocalInterface instanceof gf ? (gf) queryLocalInterface : new ff(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent", 4);
                }
                o8.UgSSdblux(parcel);
                y5Wb1RRUB(ffVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                jLEBeR(MknLd6D5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
