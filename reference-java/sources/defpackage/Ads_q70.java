package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes2.dex */
public final class Ads_q70 extends n8 implements IInterface {
    public final UI_o50 AAWjF6fH;
    public final String ADIKda;
    public final UI_u50 QVd7WzeM;

    public Ads_q70(String str, UI_o50 o50Var, UI_u50 u50Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        this.ADIKda = str;
        this.AAWjF6fH = o50Var;
        this.QVd7WzeM = u50Var;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        List list;
        jf jfVar;
        double d;
        String K9OlLG;
        String K9OlLG2;
        PXDHu pXDHu;
        UI_o50 o50Var = this.AAWjF6fH;
        UI_u50 u50Var = this.QVd7WzeM;
        switch (i) {
            case 2:
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(o50Var);
                parcel2.writeNoException();
                o8.l844Z(parcel2, pb4JcqXq);
                return true;
            case 3:
                String f6rOkeW = u50Var.f6rOkeW();
                parcel2.writeNoException();
                parcel2.writeString(f6rOkeW);
                return true;
            case 4:
                synchronized (u50Var) {
                    list = u50Var.l844Z;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String ezDzCv6 = u50Var.ezDzCv6();
                parcel2.writeNoException();
                parcel2.writeString(ezDzCv6);
                return true;
            case 6:
                synchronized (u50Var) {
                    jfVar = u50Var.rj2oTU;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, jfVar);
                return true;
            case 7:
                String l844Z = u50Var.l844Z();
                parcel2.writeNoException();
                parcel2.writeString(l844Z);
                return true;
            case 8:
                synchronized (u50Var) {
                    d = u50Var.qLct9R1Ik;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d);
                return true;
            case 9:
                synchronized (u50Var) {
                    K9OlLG = u50Var.K9OlLG("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(K9OlLG);
                return true;
            case 10:
                synchronized (u50Var) {
                    K9OlLG2 = u50Var.K9OlLG("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(K9OlLG2);
                return true;
            case 11:
                Bundle ul9uLJUM = u50Var.ul9uLJUM();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, ul9uLJUM);
                return true;
            case 12:
                o50Var.wZgCypW();
                parcel2.writeNoException();
                return true;
            case 13:
                x90 qLct9R1Ik = u50Var.qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik);
                return true;
            case 14:
                Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                synchronized (o50Var) {
                    o50Var.LyrUgTu.ul9uLJUM(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                boolean K9OlLG3 = o50Var.K9OlLG(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(K9OlLG3 ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                synchronized (o50Var) {
                    o50Var.LyrUgTu.VqSO4Lt(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 17:
                bf rj2oTU = u50Var.rj2oTU();
                parcel2.writeNoException();
                o8.l844Z(parcel2, rj2oTU);
                return true;
            case 18:
                synchronized (u50Var) {
                    pXDHu = u50Var.VqSO4Lt;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, pXDHu);
                return true;
            case 19:
                String str = this.ADIKda;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
