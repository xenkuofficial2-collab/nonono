package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_om extends n8 implements pm {
    public static final /* synthetic */ int ADIKda = 0;

    public Ads_om() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                DVehOvVpO(bundle);
                parcel2.writeNoException();
                return true;
            case 2:
                HFMOOd6dn();
                parcel2.writeNoException();
                return true;
            case 3:
                AAWjF6fH();
                parcel2.writeNoException();
                return true;
            case 4:
                pCMOplmOO();
                parcel2.writeNoException();
                return true;
            case 5:
                ADIKda();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                XONlhL95(bundle2);
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle2);
                return true;
            case 7:
                JDp16();
                parcel2.writeNoException();
                return true;
            case 8:
                CaRhJh1();
                parcel2.writeNoException();
                return true;
            case 9:
                OOSfM96gc();
                parcel2.writeNoException();
                return true;
            case 10:
                ETXmI();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean ezDzCv6 = ezDzCv6();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(ezDzCv6 ? 1 : 0);
                return true;
            case 12:
                int readInt = parcel.readInt();
                int readInt2 = parcel.readInt();
                Intent intent = (Intent) o8.whjgU(parcel, Intent.CREATOR);
                o8.UgSSdblux(parcel);
                EqMcJppq(readInt, readInt2, intent);
                parcel2.writeNoException();
                return true;
            case 13:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 14:
                whjgU();
                parcel2.writeNoException();
                return true;
            case 15:
                int readInt3 = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                o8.UgSSdblux(parcel);
                iOwM6EM(readInt3, createStringArray, createIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
