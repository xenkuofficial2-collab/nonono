package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_wm extends n8 implements qp {
    public final /* synthetic */ Cvjyfc8Hy ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_wm(Analytics_xm xmVar, Cvjyfc8Hy cvjyfc8Hy) {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
        this.ADIKda = cvjyfc8Hy;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel.readString();
            parcel.readString();
            o8.UgSSdblux(parcel);
        } else if (i == 2) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            rj2oTU(readString);
        } else {
            if (i != 3) {
                return false;
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            o8.UgSSdblux(parcel);
            pkDLI9(readString2, bundle, readString3);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.qp
    public final void pkDLI9(String str, Bundle bundle, String str2) {
        this.ADIKda.whjgU(new WorkMgr_ODfsaj(14, new fa1(str, 4)));
    }

    @Override // defpackage.qp
    public final void rj2oTU(String str) {
        this.ADIKda.f6rOkeW(str);
    }
}
