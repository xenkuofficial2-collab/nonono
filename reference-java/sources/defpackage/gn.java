package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
public final class gn extends vxl0oNhg {
    public static final Parcelable.Creator<gn> CREATOR = new DataModel_di(4);
    public final List AAWjF6fH;
    public final boolean ADIKda;

    public gn(List list, boolean Ads_z) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.ADIKda ? 1 : 0);
        PoseTrack_fr1.LjzdkTaiR(parcel, 3, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
