package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ci extends vxl0oNhg {
    public static final Parcelable.Creator<ci> CREATOR = new DataModel_di(0);
    public final int AAWjF6fH;
    public final int ADIKda;
    public final int ETXmI;
    public final String QVd7WzeM;

    public ci(String str, int i, int i2, int i3) {
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = str;
        this.ETXmI = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.ETXmI);
        PoseTrack_fr1.wDcZsq(parcel, 1000, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
