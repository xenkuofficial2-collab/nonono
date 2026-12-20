package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_bo extends n8 implements co {
    public Ads_bo() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Dvw0y(MknLd6D);
                break;
            case 2:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                parcel.readInt();
                o8.UgSSdblux(parcel);
                mkerS();
                break;
            case 3:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                wb4yn3(MknLd6D2);
                break;
            case 4:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                QsFrG(MknLd6D3);
                break;
            case 5:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ywkS2(MknLd6D4);
                break;
            case 6:
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ZgcfN(MknLd6D5);
                break;
            case 7:
                PXDHu MknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                eo eoVar = (eo) o8.whjgU(parcel, eo.CREATOR);
                o8.UgSSdblux(parcel);
                BzgPQ(MknLd6D6, eoVar);
                break;
            case 8:
                PXDHu MknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                vgWUZteRi(MknLd6D7);
                break;
            case 9:
                PXDHu MknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                o8.UgSSdblux(parcel);
                rryIyb(MknLd6D8, readInt);
                break;
            case 10:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                LFT4GofUr();
                break;
            case 11:
                PXDHu MknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                p18l1(MknLd6D9);
                break;
            case 12:
                o8.UgSSdblux(parcel);
                break;
            case 13:
                PXDHu MknLd6D10 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                wlyTGo(MknLd6D10);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
