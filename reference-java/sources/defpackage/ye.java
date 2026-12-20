package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class ye extends vxl0oNhg {
    public static final Parcelable.Creator<ye> CREATOR = new DataModel_YDlohaoX(25);
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public final boolean ETXmI;
    public final int K9OlLG;
    public final mr0 LyrUgTu;
    public final int QVd7WzeM;
    public final int VqSO4Lt;
    public final boolean qLct9R1Ik;
    public final int rj2oTU;
    public final boolean wZgCypW;
    public final int yzolvGg;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ye(bqy5N bqy5n) {
        this(4, r2, r3, r4, r5, r0 != null ? new mr0(r0) : null, bqy5n.HFMOOd6dn, bqy5n.ezDzCv6, 0, false, 0);
        boolean Ads_z = bqy5n.f6rOkeW;
        int i = bqy5n.whjgU;
        boolean z2 = bqy5n.ul9uLJUM;
        int i2 = bqy5n.l844Z;
        eSe10M ese10m = bqy5n.UgSSdblux;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(this.AAWjF6fH ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(this.ETXmI ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.yzolvGg);
        PoseTrack_fr1.rGxYDgGQl(parcel, 6, this.LyrUgTu, i);
        PoseTrack_fr1.wDcZsq(parcel, 7, 4);
        parcel.writeInt(this.wZgCypW ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 8, 4);
        parcel.writeInt(this.K9OlLG);
        PoseTrack_fr1.wDcZsq(parcel, 9, 4);
        parcel.writeInt(this.VqSO4Lt);
        PoseTrack_fr1.wDcZsq(parcel, 10, 4);
        parcel.writeInt(this.qLct9R1Ik ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 11, 4);
        parcel.writeInt(this.rj2oTU);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public ye(int i, boolean Ads_z, int i2, boolean z2, int i3, mr0 mr0Var, boolean z3, int i4, int i5, boolean Ads_z4, int i6) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i2;
        this.ETXmI = z2;
        this.yzolvGg = i3;
        this.LyrUgTu = mr0Var;
        this.wZgCypW = z3;
        this.K9OlLG = i4;
        this.qLct9R1Ik = Ads_z4;
        this.VqSO4Lt = i5;
        this.rj2oTU = i6;
    }
}
