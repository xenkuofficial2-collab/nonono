package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class vQk05GH extends vxl0oNhg {
    public static final Parcelable.Creator<vQk05GH> CREATOR = new DataModel_bu1(13);
    public final int AAWjF6fH;
    public final String ADIKda;
    public final boolean ETXmI;
    public final int QVd7WzeM;
    public final boolean yzolvGg;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vQk05GH(int i, int i2, int i3, boolean Ads_z, boolean z2) {
        this(H6OWkXZ5h.rGxYDgGQl(".", r12, r0), i, i2, Ads_z, z2);
        String str = Ads_z ? "0" : "1";
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + String.valueOf(i).length() + 13 + 2);
        cJndfciT.O6GpiiET(i, i2, "afma-sdk-a-v", ".", sb);
    }

    public static vQk05GH f6rOkeW() {
        return new vQk05GH(12451000, 12451000, true);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.ETXmI ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 6, 4);
        parcel.writeInt(this.yzolvGg ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public vQk05GH(int i, int i2, boolean Ads_z) {
        this(i, i2, 0, Ads_z, false);
    }

    public vQk05GH(String str, int i, int i2, boolean Ads_z, boolean z2) {
        this.ADIKda = str;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = Ads_z;
        this.yzolvGg = z2;
    }
}
