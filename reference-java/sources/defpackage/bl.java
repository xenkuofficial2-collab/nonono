package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class bl extends vxl0oNhg {
    public static final Parcelable.Creator<bl> CREATOR = new DataModel_di(1);
    public final int AAWjF6fH;
    public final int ADIKda;
    public final int QVd7WzeM;

    public bl(int i, int i2, int i3) {
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = i3;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof bl)) {
            bl blVar = (bl) obj;
            if (blVar.QVd7WzeM == this.QVd7WzeM && blVar.AAWjF6fH == this.AAWjF6fH && blVar.ADIKda == this.ADIKda) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.ADIKda, this.AAWjF6fH, this.QVd7WzeM});
    }

    public final String toString() {
        int i = this.ADIKda;
        int length = String.valueOf(i).length();
        int i2 = this.AAWjF6fH;
        int length2 = String.valueOf(i2).length();
        int i3 = this.QVd7WzeM;
        StringBuilder sb = new StringBuilder(length + 1 + length2 + 1 + String.valueOf(i3).length());
        H6OWkXZ5h.nccOKIk2y(i, i2, ".", ".", sb);
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.QVd7WzeM);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
