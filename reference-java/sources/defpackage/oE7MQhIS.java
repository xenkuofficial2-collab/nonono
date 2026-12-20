package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class oE7MQhIS extends vxl0oNhg {
    public static final Parcelable.Creator<oE7MQhIS> CREATOR = new DataModel_YDlohaoX(11);
    public final String AAWjF6fH;
    public final List ADIKda;

    public oE7MQhIS(String str, ArrayList arrayList) {
        this.ADIKda = arrayList;
        this.AAWjF6fH = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.LjzdkTaiR(parcel, 1, this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
