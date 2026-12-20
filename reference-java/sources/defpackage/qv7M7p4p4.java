package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class qv7M7p4p4 extends vxl0oNhg {
    public static final Parcelable.Creator<qv7M7p4p4> CREATOR = new DataModel_YDlohaoX(9);
    public final int AAWjF6fH;
    public final int ADIKda;
    public final Intent QVd7WzeM;

    public qv7M7p4p4(int i, int i2, Intent intent) {
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.rGxYDgGQl(parcel, 3, this.QVd7WzeM, i);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
