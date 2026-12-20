package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_io extends n8 implements jo {
    public static final /* synthetic */ int ADIKda = 0;

    public Ads_io() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        qo qoVar = null;
        qo qoVar2 = null;
        o30 o30Var = null;
        ro roVar = null;
        mo moVar = null;
        switch (i) {
            case 1:
                sw1 sw1Var = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    qoVar = queryLocalInterface instanceof qo ? (qo) queryLocalInterface : new Ads_oo(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                OJjKHmD(sw1Var, qoVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    moVar = queryLocalInterface2 instanceof mo ? (mo) queryLocalInterface2 : new ko(readStrongBinder2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback", 4);
                }
                o8.UgSSdblux(parcel);
                WEXH8(moVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean HFMOOd6dn = HFMOOd6dn();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(HFMOOd6dn ? 1 : 0);
                return true;
            case 4:
                String AAWjF6fH = AAWjF6fH();
                parcel2.writeNoException();
                parcel2.writeString(AAWjF6fH);
                return true;
            case 5:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                P4R6v(MknLd6D);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    roVar = queryLocalInterface3 instanceof ro ? (ro) queryLocalInterface3 : new ro(readStrongBinder3, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener", 4);
                }
                o8.UgSSdblux(parcel);
                YOD5Gbn6z(roVar);
                parcel2.writeNoException();
                return true;
            case 7:
                vo voVar = (vo) o8.whjgU(parcel, vo.CREATOR);
                o8.UgSSdblux(parcel);
                HumColm(voVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    o30Var = queryLocalInterface4 instanceof o30 ? (o30) queryLocalInterface4 : new o30(readStrongBinder4, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener", 4);
                }
                o8.UgSSdblux(parcel);
                KFVXOEM(o30Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle ezDzCv6 = ezDzCv6();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, ezDzCv6);
                return true;
            case 10:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                ClassLoader classLoader2 = o8.f6rOkeW;
                boolean Ads_z = parcel.readInt() != 0;
                o8.UgSSdblux(parcel);
                U1vIYi(MknLd6D2, Ads_z);
                parcel2.writeNoException();
                return true;
            case 11:
                go ADIKda2 = ADIKda();
                parcel2.writeNoException();
                o8.l844Z(parcel2, ADIKda2);
                return true;
            case 12:
                l80 QVd7WzeM = QVd7WzeM();
                parcel2.writeNoException();
                o8.l844Z(parcel2, QVd7WzeM);
                return true;
            case 13:
                f50 kwUGX = Ads_bo0.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                kcpmEQ(kwUGX);
                parcel2.writeNoException();
                return true;
            case 14:
                sw1 sw1Var2 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    qoVar2 = queryLocalInterface5 instanceof qo ? (qo) queryLocalInterface5 : new Ads_oo(readStrongBinder5);
                }
                o8.UgSSdblux(parcel);
                iWnsRg(sw1Var2, qoVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean f6rOkeW = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                cOscr(f6rOkeW);
                parcel2.writeNoException();
                return true;
            case 16:
                String yzolvGg = yzolvGg();
                parcel2.writeNoException();
                parcel2.writeString(yzolvGg);
                return true;
            case 17:
                long VqSO4Lt = VqSO4Lt();
                parcel2.writeNoException();
                parcel2.writeLong(VqSO4Lt);
                return true;
            case 18:
                long readLong = parcel.readLong();
                o8.UgSSdblux(parcel);
                cj4w5rcop(readLong);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
