package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class b5 extends vxl0oNhg {
    public static final Parcelable.Creator<b5> CREATOR = new DataModel_YDlohaoX(22);
    public final int AAWjF6fH;
    public final String ADIKda;

    public b5(String str, int i) {
        this.ADIKda = str == null ? "" : str;
        this.AAWjF6fH = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
