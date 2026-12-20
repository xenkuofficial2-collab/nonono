package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class Ads_f90 extends n8 implements x90 {
    public Ads_f90() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static x90 kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return queryLocalInterface instanceof x90 ? (x90) queryLocalInterface : new Ads_w80(iBinder);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        Ads_ha0 ha0Var;
        switch (i) {
            case 1:
                whjgU();
                parcel2.writeNoException();
                return true;
            case 2:
                ezDzCv6();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean f6rOkeW = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                RJNeFuOXC(f6rOkeW);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean HFMOOd6dn = HFMOOd6dn();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(HFMOOd6dn ? 1 : 0);
                return true;
            case 5:
                int AAWjF6fH = AAWjF6fH();
                parcel2.writeNoException();
                parcel2.writeInt(AAWjF6fH);
                return true;
            case 6:
                float pCMOplmOO = pCMOplmOO();
                parcel2.writeNoException();
                parcel2.writeFloat(pCMOplmOO);
                return true;
            case 7:
                float ADIKda = ADIKda();
                parcel2.writeNoException();
                parcel2.writeFloat(ADIKda);
                return true;
            case 8:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    ha0Var = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    ha0Var = queryLocalInterface instanceof Ads_ha0 ? (Ads_ha0) queryLocalInterface : new Ads_ha0(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                IuQVpu28a(ha0Var);
                parcel2.writeNoException();
                return true;
            case 9:
                float yzolvGg = yzolvGg();
                parcel2.writeNoException();
                parcel2.writeFloat(yzolvGg);
                return true;
            case 10:
                boolean K9OlLG = K9OlLG();
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(K9OlLG ? 1 : 0);
                return true;
            case 11:
                Ads_ha0 qLct9R1Ik = qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik);
                return true;
            case 12:
                boolean VqSO4Lt = VqSO4Lt();
                parcel2.writeNoException();
                ClassLoader classLoader3 = o8.f6rOkeW;
                parcel2.writeInt(VqSO4Lt ? 1 : 0);
                return true;
            case 13:
                LyrUgTu();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
