package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class c32 extends vxl0oNhg {
    public static final Parcelable.Creator<c32> CREATOR = new DataModel_bu1(10);
    public final int AAWjF6fH;
    public final int ADIKda;
    public final long ETXmI;
    public final String QVd7WzeM;

    public c32(int i, int i2, long j, String str) {
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = str;
        this.ETXmI = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 4, 8);
        parcel.writeLong(this.ETXmI);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
