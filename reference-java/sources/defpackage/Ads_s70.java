package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes2.dex */
public final class Ads_s70 extends n8 implements IInterface {
    public final UI_o50 AAWjF6fH;
    public final String ADIKda;
    public final UI_u50 QVd7WzeM;

    public Ads_s70(String str, UI_o50 o50Var, UI_u50 u50Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
        this.ADIKda = str;
        this.AAWjF6fH = o50Var;
        this.QVd7WzeM = u50Var;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        List list;
        jf jfVar;
        PXDHu pXDHu;
        switch (i) {
            case 2:
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(this.AAWjF6fH);
                parcel2.writeNoException();
                o8.l844Z(parcel2, pb4JcqXq);
                return true;
            case 3:
                String f6rOkeW = this.QVd7WzeM.f6rOkeW();
                parcel2.writeNoException();
                parcel2.writeString(f6rOkeW);
                return true;
            case 4:
                UI_u50 u50Var = this.QVd7WzeM;
                synchronized (u50Var) {
                    list = u50Var.l844Z;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String ezDzCv6 = this.QVd7WzeM.ezDzCv6();
                parcel2.writeNoException();
                parcel2.writeString(ezDzCv6);
                return true;
            case 6:
                UI_u50 u50Var2 = this.QVd7WzeM;
                synchronized (u50Var2) {
                    jfVar = u50Var2.rGxYDgGQl;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, jfVar);
                return true;
            case 7:
                String l844Z = this.QVd7WzeM.l844Z();
                parcel2.writeNoException();
                parcel2.writeString(l844Z);
                return true;
            case 8:
                String UgSSdblux = this.QVd7WzeM.UgSSdblux();
                parcel2.writeNoException();
                parcel2.writeString(UgSSdblux);
                return true;
            case 9:
                Bundle ul9uLJUM = this.QVd7WzeM.ul9uLJUM();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, ul9uLJUM);
                return true;
            case 10:
                this.AAWjF6fH.wZgCypW();
                parcel2.writeNoException();
                return true;
            case 11:
                x90 qLct9R1Ik = this.QVd7WzeM.qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik);
                return true;
            case 12:
                Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                UI_o50 o50Var = this.AAWjF6fH;
                synchronized (o50Var) {
                    o50Var.LyrUgTu.ul9uLJUM(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                boolean K9OlLG = this.AAWjF6fH.K9OlLG(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(K9OlLG ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                UI_o50 o50Var2 = this.AAWjF6fH;
                synchronized (o50Var2) {
                    o50Var2.LyrUgTu.VqSO4Lt(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                bf rj2oTU = this.QVd7WzeM.rj2oTU();
                parcel2.writeNoException();
                o8.l844Z(parcel2, rj2oTU);
                return true;
            case 16:
                UI_u50 u50Var3 = this.QVd7WzeM;
                synchronized (u50Var3) {
                    pXDHu = u50Var3.VqSO4Lt;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, pXDHu);
                return true;
            case 17:
                String str = this.ADIKda;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
