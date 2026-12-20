package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class cm extends vxl0oNhg {
    public static final Parcelable.Creator<cm> CREATOR = new DataModel_YDlohaoX(21);
    public final String AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public final Intent K9OlLG;
    public final String LyrUgTu;
    public final String QVd7WzeM;
    public final yJuho VqSO4Lt;
    public final boolean qLct9R1Ik;
    public final Bundle rj2oTU;
    public final String wZgCypW;
    public final String yzolvGg;

    public cm(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean Ads_z, Bundle bundle) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = str3;
        this.ETXmI = str4;
        this.yzolvGg = str5;
        this.LyrUgTu = str6;
        this.wZgCypW = str7;
        this.K9OlLG = intent;
        this.VqSO4Lt = (yJuho) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder));
        this.qLct9R1Ik = Ads_z;
        this.rj2oTU = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.ADIKda);
        PoseTrack_fr1.O6GpiiET(parcel, 3, this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 4, this.QVd7WzeM);
        PoseTrack_fr1.O6GpiiET(parcel, 5, this.ETXmI);
        PoseTrack_fr1.O6GpiiET(parcel, 6, this.yzolvGg);
        PoseTrack_fr1.O6GpiiET(parcel, 7, this.LyrUgTu);
        PoseTrack_fr1.O6GpiiET(parcel, 8, this.wZgCypW);
        PoseTrack_fr1.rGxYDgGQl(parcel, 9, this.K9OlLG, i);
        PoseTrack_fr1.rj2oTU(parcel, 10, new Pb4JcqXq(this.VqSO4Lt));
        PoseTrack_fr1.wDcZsq(parcel, 11, 4);
        parcel.writeInt(this.qLct9R1Ik ? 1 : 0);
        PoseTrack_fr1.VqSO4Lt(parcel, 12, this.rj2oTU);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public cm(Intent intent, yJuho yjuho) {
        this(null, null, null, null, null, null, null, intent, new Pb4JcqXq(yjuho), false, new Bundle());
    }

    public cm(String str, String str2, String str3, String str4, String str5, String str6, String str7, yJuho yjuho) {
        this(str, str2, str3, str4, str5, str6, str7, null, new Pb4JcqXq(yjuho), false, new Bundle());
    }
}
