package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class bi extends vxl0oNhg {
    public static final Parcelable.Creator<bi> CREATOR = new DataModel_YDlohaoX(29);
    public final Bundle AAWjF6fH;
    public final String ADIKda;

    public bi(String str, Bundle bundle) {
        this.ADIKda = str;
        this.AAWjF6fH = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.VqSO4Lt(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
