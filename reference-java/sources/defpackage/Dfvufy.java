package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Dfvufy extends vxl0oNhg {
    public static final Parcelable.Creator<Dfvufy> CREATOR = new DataModel_bu1(1);
    public final boolean AAWjF6fH;
    public final HD8eqgbgE ADIKda;
    public final int[] ETXmI;
    public final int[] LyrUgTu;
    public final boolean QVd7WzeM;
    public final int yzolvGg;

    public Dfvufy(HD8eqgbgE hD8eqgbgE, boolean Ads_z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.ADIKda = hD8eqgbgE;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = iArr;
        this.yzolvGg = i;
        this.LyrUgTu = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.rGxYDgGQl(parcel, 1, this.ADIKda, i);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.QVd7WzeM ? 1 : 0);
        int[] iArr = this.ETXmI;
        if (iArr != null) {
            int rDKpR12 = PoseTrack_fr1.rDKpR1(parcel, 4);
            parcel.writeIntArray(iArr);
            PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR12);
        }
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.yzolvGg);
        int[] iArr2 = this.LyrUgTu;
        if (iArr2 != null) {
            int rDKpR13 = PoseTrack_fr1.rDKpR1(parcel, 6);
            parcel.writeIntArray(iArr2);
            PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR13);
        }
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
