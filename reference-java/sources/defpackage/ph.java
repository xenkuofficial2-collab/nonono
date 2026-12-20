package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ph extends vxl0oNhg {
    public static final Parcelable.Creator<ph> CREATOR = new DataModel_YDlohaoX(26);
    public final String[] AAWjF6fH;
    public final String ADIKda;
    public final String[] QVd7WzeM;

    public ph(String str, String[] strArr, String[] strArr2) {
        this.ADIKda = str;
        this.AAWjF6fH = strArr;
        this.QVd7WzeM = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.v1apS(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.v1apS(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
