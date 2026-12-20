package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_p9 extends n8 implements v9 {
    public String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_p9(ub0 ub0Var, String str) {
        this((byte) 0);
        this.ADIKda = 0;
        this.QVd7WzeM = ub0Var;
        this.AAWjF6fH = str;
    }

    private final void kwUGX(int i) {
    }

    @Override // defpackage.v9
    public final void Gtg6c(t9 t9Var) {
        switch (this.ADIKda) {
            case 0:
                ub0 ub0Var = (ub0) this.QVd7WzeM;
                if (ub0Var != null) {
                    ub0Var.Je7HgT(new Ads_q9(t9Var, this.AAWjF6fH));
                    break;
                }
                break;
            default:
                Analytics_xm xmVar = (Analytics_xm) this.QVd7WzeM;
                if (xmVar != null) {
                    ((l81) xmVar.AAWjF6fH).ezDzCv6(t9Var);
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = null;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        t9 s9Var;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                s9Var = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                s9Var = queryLocalInterface instanceof t9 ? (t9) queryLocalInterface : new s9(readStrongBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd", 4);
            }
            o8.UgSSdblux(parcel);
            Gtg6c(s9Var);
        } else if (i == 2) {
            int readInt = parcel.readInt();
            o8.UgSSdblux(parcel);
            kYyJL6z(readInt);
        } else {
            if (i != 3) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            wDcZsq(q90Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.v9
    public final void kYyJL6z(int i) {
        switch (this.ADIKda) {
            case 0:
                break;
            default:
                this.QVd7WzeM = null;
                this.AAWjF6fH = null;
                break;
        }
    }

    @Override // defpackage.v9
    public final void wDcZsq(Ads_q90 q90Var) {
        switch (this.ADIKda) {
            case 0:
                ub0 ub0Var = (ub0) this.QVd7WzeM;
                if (ub0Var != null) {
                    ub0Var.VIhQS3(q90Var.whjgU());
                    break;
                }
                break;
            default:
                Analytics_xm xmVar = (Analytics_xm) this.QVd7WzeM;
                if (xmVar != null) {
                    String o2U4fKawy = q90Var.whjgU().toString();
                    String str = this.AAWjF6fH;
                    StringBuilder sb = new StringBuilder(o2U4fKawy.length() + 60 + String.valueOf(str).length());
                    sb.append("Failed to load app open ad with error parcel: ");
                    sb.append(o2U4fKawy);
                    sb.append(" for ad unit: ");
                    sb.append(str);
                    s90.HFMOOd6dn(sb.toString());
                    ((Ads_yq0) xmVar.QVd7WzeM).ezDzCv6(q90Var);
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = null;
                    break;
                }
                break;
        }
    }

    public Ads_p9(byte Ads_b) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ads_p9() {
        this((byte) 0);
        this.ADIKda = 1;
    }
}
