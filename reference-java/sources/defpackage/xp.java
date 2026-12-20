package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class xp extends vxl0oNhg {
    public static final Parcelable.Creator<xp> CREATOR = new DataModel_di(11);
    public final String AAWjF6fH;
    public final String ADIKda;
    public final sw1 ETXmI;
    public final c12 QVd7WzeM;

    public xp(String str, String str2, c12 c12Var, sw1 sw1Var) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = c12Var;
        this.ETXmI = sw1Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.rGxYDgGQl(parcel, 3, this.QVd7WzeM, i);
        PoseTrack_fr1.rGxYDgGQl(parcel, 4, this.ETXmI, i);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
