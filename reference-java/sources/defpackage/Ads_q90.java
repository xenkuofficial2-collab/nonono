package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class Ads_q90 extends vxl0oNhg {
    public static final Parcelable.Creator<Ads_q90> CREATOR = new DataModel_di(18);
    public final String AAWjF6fH;
    public final int ADIKda;
    public Ads_q90 ETXmI;
    public final String QVd7WzeM;
    public IBinder yzolvGg;

    public Ads_q90(int i, String str, String str2, Ads_q90 q90Var, IBinder iBinder) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
        this.ETXmI = q90Var;
        this.yzolvGg = iBinder;
    }

    public final kYvkGUN f6rOkeW() {
        Ads_q90 q90Var = this.ETXmI;
        kYvkGUN kyvkgun = null;
        if (q90Var != null) {
            String str = q90Var.QVd7WzeM;
            kyvkgun = new kYvkGUN(q90Var.ADIKda, q90Var.AAWjF6fH, str, (kYvkGUN) null);
        }
        return new kYvkGUN(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, kyvkgun);
    }

    public final O2U4fKawy whjgU() {
        kYvkGUN kyvkgun;
        l80 m70Var;
        Ads_q90 q90Var = this.ETXmI;
        if (q90Var == null) {
            kyvkgun = null;
        } else {
            kyvkgun = new kYvkGUN(q90Var.ADIKda, q90Var.AAWjF6fH, q90Var.QVd7WzeM, (kYvkGUN) null);
        }
        IBinder iBinder = this.yzolvGg;
        if (iBinder == null) {
            m70Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            m70Var = queryLocalInterface instanceof l80 ? (l80) queryLocalInterface : new Ads_m70(iBinder);
        }
        return new O2U4fKawy(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, kyvkgun, m70Var != null ? new rZopcBX(m70Var) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.rGxYDgGQl(parcel, 4, this.ETXmI, i);
        PoseTrack_fr1.rj2oTU(parcel, 5, this.yzolvGg);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
