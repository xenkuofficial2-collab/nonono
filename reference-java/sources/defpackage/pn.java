package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class pn extends vxl0oNhg {
    public static final Parcelable.Creator<pn> CREATOR = new DataModel_di(6);
    public final vQk05GH AAWjF6fH;
    public final Bundle ADIKda;
    public final String ETXmI;
    public final String K9OlLG;
    public final PackageInfo LyrUgTu;
    public final Bundle O6GpiiET;
    public final ApplicationInfo QVd7WzeM;
    public eo0 VqSO4Lt;
    public String qLct9R1Ik;
    public final boolean rGxYDgGQl;
    public final boolean rj2oTU;
    public final String wZgCypW;
    public final List yzolvGg;

    public pn(Bundle bundle, vQk05GH vqk05gh, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, String str2, String str3, eo0 eo0Var, String str4, boolean Ads_z, boolean z2, Bundle bundle2) {
        this.ADIKda = bundle;
        this.AAWjF6fH = vqk05gh;
        this.ETXmI = str;
        this.QVd7WzeM = applicationInfo;
        this.yzolvGg = arrayList;
        this.LyrUgTu = packageInfo;
        this.wZgCypW = str2;
        this.K9OlLG = str3;
        this.VqSO4Lt = eo0Var;
        this.qLct9R1Ik = str4;
        this.rj2oTU = Ads_z;
        this.rGxYDgGQl = z2;
        this.O6GpiiET = bundle2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.VqSO4Lt(parcel, 1, this.ADIKda);
        PoseTrack_fr1.rGxYDgGQl(parcel, 2, this.AAWjF6fH, i);
        PoseTrack_fr1.rGxYDgGQl(parcel, 3, this.QVd7WzeM, i);
        PoseTrack_fr1.O6GpiiET(parcel, 4, this.ETXmI);
        PoseTrack_fr1.LjzdkTaiR(parcel, 5, this.yzolvGg);
        PoseTrack_fr1.rGxYDgGQl(parcel, 6, this.LyrUgTu, i);
        PoseTrack_fr1.O6GpiiET(parcel, 7, this.wZgCypW);
        PoseTrack_fr1.O6GpiiET(parcel, 9, this.K9OlLG);
        PoseTrack_fr1.rGxYDgGQl(parcel, 10, this.VqSO4Lt, i);
        PoseTrack_fr1.O6GpiiET(parcel, 11, this.qLct9R1Ik);
        PoseTrack_fr1.wDcZsq(parcel, 12, 4);
        parcel.writeInt(this.rj2oTU ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 13, 4);
        parcel.writeInt(this.rGxYDgGQl ? 1 : 0);
        PoseTrack_fr1.VqSO4Lt(parcel, 14, this.O6GpiiET);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
