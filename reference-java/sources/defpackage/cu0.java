package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class cu0 extends vxl0oNhg {
    public static final Parcelable.Creator<cu0> CREATOR = new DataModel_di(26);
    public final String AAWjF6fH;
    public final int ADIKda;
    public final String QVd7WzeM;

    public cu0(int i, String str, String str2) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
