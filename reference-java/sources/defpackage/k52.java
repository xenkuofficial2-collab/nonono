package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class k52 extends vxl0oNhg {
    public static final Parcelable.Creator<k52> CREATOR = new DataModel_bu1(12);
    public final int ADIKda;

    public k52(int i) {
        this.ADIKda = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
