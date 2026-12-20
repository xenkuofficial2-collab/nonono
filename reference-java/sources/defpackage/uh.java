package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class uh extends vxl0oNhg {
    public static final Parcelable.Creator<uh> CREATOR = new DataModel_YDlohaoX(28);
    public final boolean AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public final int QVd7WzeM;

    public uh(int i, String str, String str2, boolean Ads_z) {
        this.ADIKda = str;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
        this.ETXmI = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.QVd7WzeM);
        PoseTrack_fr1.O6GpiiET(parcel, 4, this.ETXmI);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
