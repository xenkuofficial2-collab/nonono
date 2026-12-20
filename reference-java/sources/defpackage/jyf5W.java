package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public final class jyf5W extends vxl0oNhg {
    public static final Parcelable.Creator<jyf5W> CREATOR = new DataModel_YDlohaoX(8);
    public List AAWjF6fH;
    public final int ADIKda;

    public jyf5W(List list, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.u7AVZt5(parcel, 2, this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
