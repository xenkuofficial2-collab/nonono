package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MLInfer_WIy18LJq extends vxl0oNhg {
    public static final Parcelable.Creator<MLInfer_WIy18LJq> CREATOR = new DataModel_YDlohaoX(18);
    public final int AAWjF6fH;
    public final String ADIKda;
    public final boolean ETXmI;
    public final long QVd7WzeM;

    public MLInfer_WIy18LJq(String str, int i, long j, boolean Ads_z) {
        this.ADIKda = str;
        this.AAWjF6fH = i;
        this.QVd7WzeM = j;
        this.ETXmI = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MLInfer_WIy18LJq) {
            MLInfer_WIy18LJq wIy18LJq = (MLInfer_WIy18LJq) obj;
            if (EffectDef_mkhcLAB.IexGxNR(this.ADIKda, wIy18LJq.ADIKda) && f6rOkeW() == wIy18LJq.f6rOkeW() && this.ETXmI == wIy18LJq.ETXmI) {
                return true;
            }
        }
        return false;
    }

    public final long f6rOkeW() {
        long j = this.QVd7WzeM;
        return j == -1 ? this.AAWjF6fH : j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.ADIKda, Long.valueOf(f6rOkeW()), Boolean.valueOf(this.ETXmI)});
    }

    public final String toString() {
        MediaCodec_y40 y40Var = new MediaCodec_y40(this);
        y40Var.l844Z(this.ADIKda, "name");
        y40Var.l844Z(Long.valueOf(f6rOkeW()), AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
        y40Var.l844Z(Boolean.valueOf(this.ETXmI), "is_fully_rolled_out");
        return y40Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH);
        long f6rOkeW = f6rOkeW();
        PoseTrack_fr1.wDcZsq(parcel, 3, 8);
        parcel.writeLong(f6rOkeW);
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(this.ETXmI ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public MLInfer_WIy18LJq(String str) {
        this(str, -1, 1L, false);
    }
}
