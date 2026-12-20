package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class pb0 extends vxl0oNhg {
    public static final Parcelable.Creator<pb0> CREATOR = new DataModel_di(16);
    public final int ADIKda;

    public pb0(int i) {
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
