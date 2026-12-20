package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class YRRQLZ extends vxl0oNhg {
    public static final Parcelable.Creator<YRRQLZ> CREATOR = new DataModel_YDlohaoX(19);
    public final boolean ADIKda;

    public YRRQLZ(boolean Ads_z) {
        this.ADIKda = Ads_z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
