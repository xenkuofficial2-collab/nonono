package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class HD8eqgbgE extends vxl0oNhg {
    public static final Parcelable.Creator<HD8eqgbgE> CREATOR = new DataModel_YDlohaoX(17);
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public final int ETXmI;
    public final boolean QVd7WzeM;
    public final int yzolvGg;

    public HD8eqgbgE(int i, int i2, int i3, boolean Ads_z, boolean z2) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = i2;
        this.yzolvGg = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.QVd7WzeM ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(this.ETXmI);
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.yzolvGg);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
