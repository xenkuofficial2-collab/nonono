package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class zn extends vxl0oNhg {
    public static final Parcelable.Creator<zn> CREATOR = new DataModel_di(7);
    public final String AAWjF6fH;
    public final sw1 ADIKda;

    public zn(String str, sw1 sw1Var) {
        this.ADIKda = sw1Var;
        this.AAWjF6fH = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.rGxYDgGQl(parcel, 2, this.ADIKda, i);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
