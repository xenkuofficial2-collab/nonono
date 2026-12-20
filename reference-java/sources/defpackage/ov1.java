package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ov1 extends vxl0oNhg {
    public static final Parcelable.Creator<ov1> CREATOR = new DataModel_bu1(4);
    public final boolean AAWjF6fH;
    public final boolean ADIKda;
    public final boolean ETXmI;
    public final boolean K9OlLG;
    public final int LyrUgTu;
    public final String QVd7WzeM;
    public final boolean VqSO4Lt;
    public final boolean wZgCypW;
    public final float yzolvGg;

    public ov1(boolean Ads_z, boolean z2, String str, boolean z3, float f, int i, boolean Ads_z4, boolean z5, boolean z6) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = z2;
        this.QVd7WzeM = str;
        this.ETXmI = z3;
        this.yzolvGg = f;
        this.LyrUgTu = i;
        this.wZgCypW = Ads_z4;
        this.K9OlLG = z5;
        this.VqSO4Lt = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.ADIKda ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.AAWjF6fH ? 1 : 0);
        PoseTrack_fr1.O6GpiiET(parcel, 4, this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.ETXmI ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 6, 4);
        parcel.writeFloat(this.yzolvGg);
        PoseTrack_fr1.wDcZsq(parcel, 7, 4);
        parcel.writeInt(this.LyrUgTu);
        PoseTrack_fr1.wDcZsq(parcel, 8, 4);
        parcel.writeInt(this.wZgCypW ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 9, 4);
        parcel.writeInt(this.K9OlLG ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 10, 4);
        parcel.writeInt(this.VqSO4Lt ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public ov1(boolean Ads_z, boolean z2, boolean z3, float f, boolean Ads_z4, boolean z5, boolean z6) {
        this(Ads_z, z2, null, z3, f, -1, Ads_z4, z5, z6);
    }
}
