package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class bm extends vxl0oNhg {
    public static final Parcelable.Creator<bm> CREATOR = new DataModel_di(13);
    public final String AAWjF6fH;
    public final String ADIKda;

    public bm(String str, String str2) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
