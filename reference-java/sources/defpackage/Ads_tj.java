package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_tj extends n8 implements uj {
    public Ads_tj() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static uj kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return queryLocalInterface instanceof uj ? (uj) queryLocalInterface : new Ads_sj(iBinder);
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
                int readInt = parcel.readInt();
                o8.UgSSdblux(parcel);
                JYycKj(readInt);
                break;
            case 4:
                HFMOOd6dn();
                break;
            case 5:
                AAWjF6fH();
                break;
            case 6:
                pCMOplmOO();
                break;
            case 7:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                o8.UgSSdblux(parcel);
                break;
            case 8:
                ADIKda();
                break;
            case 9:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                bvXUS(readString, readString2);
                break;
            case 10:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                }
                parcel.readString();
                o8.UgSSdblux(parcel);
                break;
            case 11:
                K9OlLG();
                break;
            case 12:
                parcel.readString();
                o8.UgSSdblux(parcel);
                break;
            case 13:
                JDp16();
                break;
            case 14:
                eo eoVar = (eo) o8.whjgU(parcel, eo.CREATOR);
                o8.UgSSdblux(parcel);
                ArC5gVS(eoVar);
                break;
            case 15:
                LyrUgTu();
                break;
            case 16:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 == null) {
                    foVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    foVar = queryLocalInterface instanceof go ? (go) queryLocalInterface : new Ads_fo(readStrongBinder3);
                }
                o8.UgSSdblux(parcel);
                Qaj6kQjxm(foVar);
                break;
            case 17:
                int readInt2 = parcel.readInt();
                o8.UgSSdblux(parcel);
                NypfFTf(readInt2);
                break;
            case 18:
                TPBS1O();
                break;
            case 19:
                o8.UgSSdblux(parcel);
                break;
            case 20:
                u7AVZt5();
                break;
            case 21:
                String readString3 = parcel.readString();
                o8.UgSSdblux(parcel);
                w1oFEcp8(readString3);
                break;
            case 22:
                int readInt3 = parcel.readInt();
                String readString4 = parcel.readString();
                o8.UgSSdblux(parcel);
                LhNpRwR(readInt3, readString4);
                break;
            case 23:
                Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
                o8.UgSSdblux(parcel);
                aAVitH(q90Var);
                break;
            case 24:
                Ads_q90 q90Var2 = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
                o8.UgSSdblux(parcel);
                IiCqZky(q90Var2);
                break;
            case 25:
                O6GpiiET();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
