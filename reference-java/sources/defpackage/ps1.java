package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class ps1 extends vxl0oNhg {
    public static final Parcelable.Creator<ps1> CREATOR = new DataModel_bu1(0);
    public MLInfer_WIy18LJq[] AAWjF6fH;
    public Bundle ADIKda;
    public Dfvufy ETXmI;
    public int QVd7WzeM;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.VqSO4Lt(parcel, 1, this.ADIKda);
        PoseTrack_fr1.kYyJL6z(parcel, 2, this.AAWjF6fH, i);
        int i2 = this.QVd7WzeM;
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(i2);
        PoseTrack_fr1.rGxYDgGQl(parcel, 4, this.ETXmI, i);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
