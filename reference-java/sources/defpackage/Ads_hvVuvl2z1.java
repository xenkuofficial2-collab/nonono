package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class Ads_hvVuvl2z1 extends vxl0oNhg {
    public static final Parcelable.Creator<Ads_hvVuvl2z1> CREATOR = new DataModel_di(17);
    public final ns AAWjF6fH;
    public final boolean ADIKda;
    public final IBinder QVd7WzeM;

    public Ads_hvVuvl2z1(boolean Ads_z, IBinder iBinder, IBinder iBinder2) {
        ns nsVar;
        this.ADIKda = Ads_z;
        if (iBinder != null) {
            int i = Ads_d9.AAWjF6fH;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            nsVar = queryLocalInterface instanceof ns ? (ns) queryLocalInterface : new Ads_nr(iBinder);
        } else {
            nsVar = null;
        }
        this.AAWjF6fH = nsVar;
        this.QVd7WzeM = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda ? 1 : 0);
        ns nsVar = this.AAWjF6fH;
        PoseTrack_fr1.rj2oTU(parcel, 2, nsVar == null ? null : nsVar.asBinder());
        PoseTrack_fr1.rj2oTU(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
