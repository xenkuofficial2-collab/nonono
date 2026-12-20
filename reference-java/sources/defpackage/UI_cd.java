package defpackage;

import android.os.Parcel;
import android.view.View;

/* loaded from: classes2.dex */
public final class UI_cd extends n8 {
    public final String AAWjF6fH;
    public final UI_jt0 ADIKda;
    public final String QVd7WzeM;

    public UI_cd(UI_jt0 jt0Var, String str, String str2) {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
        this.ADIKda = jt0Var;
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.AAWjF6fH);
            return true;
        }
        if (i == 2) {
            parcel2.writeNoException();
            parcel2.writeString(this.QVd7WzeM);
            return true;
        }
        UI_jt0 jt0Var = this.ADIKda;
        if (i == 3) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            if (MknLd6D != null) {
                jt0Var.yzolvGg((View) Pb4JcqXq.VyNX2(MknLd6D));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            jt0Var.mo309ul9uLJUM();
            parcel2.writeNoException();
            return true;
        }
        if (i != 5) {
            return false;
        }
        jt0Var.mo10UgSSdblux();
        parcel2.writeNoException();
        return true;
    }
}
