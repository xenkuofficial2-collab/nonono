package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class k42 extends vxl0oNhg {
    public static final Parcelable.Creator<k42> CREATOR = new DataModel_bu1(11);
    public long AAWjF6fH;
    public final String ADIKda;
    public final Bundle ETXmI;
    public final String K9OlLG;
    public final String LyrUgTu;
    public Ads_q90 QVd7WzeM;
    public final String wZgCypW;
    public final String yzolvGg;

    public k42(String str, long j, Ads_q90 q90Var, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.ADIKda = str;
        this.AAWjF6fH = j;
        this.QVd7WzeM = q90Var;
        this.ETXmI = bundle;
        this.yzolvGg = str2;
        this.LyrUgTu = str3;
        this.wZgCypW = str4;
        this.K9OlLG = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 1, this.ADIKda);
        long j = this.AAWjF6fH;
        PoseTrack_fr1.wDcZsq(parcel, 2, 8);
        parcel.writeLong(j);
        PoseTrack_fr1.rGxYDgGQl(parcel, 3, this.QVd7WzeM, i);
        PoseTrack_fr1.VqSO4Lt(parcel, 4, this.ETXmI);
        PoseTrack_fr1.O6GpiiET(parcel, 5, this.yzolvGg);
        PoseTrack_fr1.O6GpiiET(parcel, 6, this.LyrUgTu);
        PoseTrack_fr1.O6GpiiET(parcel, 7, this.wZgCypW);
        PoseTrack_fr1.O6GpiiET(parcel, 8, this.K9OlLG);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
