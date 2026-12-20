package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class yKA2A extends vxl0oNhg {
    public static final Parcelable.Creator<yKA2A> CREATOR = new DataModel_YDlohaoX(20);
    public final String AAWjF6fH;
    public final String ADIKda;
    public final String QVd7WzeM;

    public yKA2A(String str, String str2, String str3) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
