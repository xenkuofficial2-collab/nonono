package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Ads_ey extends n8 implements ly {
    public Ads_ey() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        ai aiVar = null;
        j30 j30Var = null;
        switch (i) {
            case 1:
                whjgU();
                parcel2.writeNoException();
                return true;
            case 2:
                float readFloat = parcel.readFloat();
                o8.UgSSdblux(parcel);
                ChGta(readFloat);
                parcel2.writeNoException();
                return true;
            case 3:
                String readString = parcel.readString();
                o8.UgSSdblux(parcel);
                hRkZy9y4(readString);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean f6rOkeW = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                VIhQS3(f6rOkeW);
                parcel2.writeNoException();
                return true;
            case 5:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                SdXBdlhcv(MknLd6D, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                String readString3 = parcel.readString();
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ybHySMqe(MknLd6D2, readString3);
                parcel2.writeNoException();
                return true;
            case 7:
                float ADIKda = ADIKda();
                parcel2.writeNoException();
                parcel2.writeFloat(ADIKda);
                return true;
            case 8:
                boolean QVd7WzeM = QVd7WzeM();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(QVd7WzeM ? 1 : 0);
                return true;
            case 9:
                String yzolvGg = yzolvGg();
                parcel2.writeNoException();
                parcel2.writeString(yzolvGg);
                return true;
            case 10:
                String readString4 = parcel.readString();
                o8.UgSSdblux(parcel);
                sUIDbO(readString4);
                parcel2.writeNoException();
                return true;
            case 11:
                pj kwUGX = Ads_nj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                hpecdqBCZ(kwUGX);
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
                    aiVar = queryLocalInterface instanceof ai ? (ai) queryLocalInterface : new xh(readStrongBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback", 4);
                }
                o8.UgSSdblux(parcel);
                jjkMY231E(aiVar);
                parcel2.writeNoException();
                return true;
            case 13:
                List LyrUgTu = LyrUgTu();
                parcel2.writeNoException();
                parcel2.writeTypedList(LyrUgTu);
                return true;
            case 14:
                bp0 bp0Var = (bp0) o8.whjgU(parcel, bp0.CREATOR);
                o8.UgSSdblux(parcel);
                Zy8sLeM(bp0Var);
                parcel2.writeNoException();
                return true;
            case 15:
                nccOKIk2y();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    j30Var = queryLocalInterface2 instanceof j30 ? (j30) queryLocalInterface2 : new t20(readStrongBinder2, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener", 4);
                }
                o8.UgSSdblux(parcel);
                Wfzx5PyIL(j30Var);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean f6rOkeW2 = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                Kw4VCW3(f6rOkeW2);
                parcel2.writeNoException();
                return true;
            case 18:
                String readString5 = parcel.readString();
                o8.UgSSdblux(parcel);
                w1oFEcp8(readString5);
                parcel2.writeNoException();
                return true;
            case 19:
                UhKhm3qDn();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
