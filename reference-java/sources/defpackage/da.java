package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
public final class da extends vxl0oNhg {
    public static final Parcelable.Creator<da> CREATOR = new DataModel_YDlohaoX(24);
    public final long AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public long K9OlLG;
    public final Bundle LyrUgTu;
    public final String QVd7WzeM;
    public String VqSO4Lt;
    public int qLct9R1Ik;
    public final boolean wZgCypW;
    public final String yzolvGg;

    public da(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean Ads_z, long j2, String str5, int i) {
        this.ADIKda = str;
        this.AAWjF6fH = j;
        this.QVd7WzeM = str2 == null ? "" : str2;
        this.ETXmI = str3 == null ? "" : str3;
        this.yzolvGg = str4 == null ? "" : str4;
        this.LyrUgTu = bundle == null ? new Bundle() : bundle;
        this.wZgCypW = Ads_z;
        this.K9OlLG = j2;
        this.VqSO4Lt = str5;
        this.qLct9R1Ik = i;
    }

    public static da f6rOkeW(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 51);
                sb.append("Expected 2 path parts for namespace and id, found :");
                sb.append(size);
                String sb2 = sb.toString();
                int i = s90.whjgU;
                s90.HFMOOd6dn(sb2);
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean equals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long parseLong = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new da(queryParameter, parseLong, host, str, str2, bundle, equals, 0L, "", 0);
        } catch (NullPointerException | NumberFormatException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 3, 8);
        parcel.writeLong(this.AAWjF6fH);
        PoseTrack_fr1.O6GpiiET(parcel, 4, this.QVd7WzeM);
        PoseTrack_fr1.O6GpiiET(parcel, 5, this.ETXmI);
        PoseTrack_fr1.O6GpiiET(parcel, 6, this.yzolvGg);
        PoseTrack_fr1.VqSO4Lt(parcel, 7, this.LyrUgTu);
        PoseTrack_fr1.wDcZsq(parcel, 8, 4);
        parcel.writeInt(this.wZgCypW ? 1 : 0);
        long j = this.K9OlLG;
        PoseTrack_fr1.wDcZsq(parcel, 9, 8);
        parcel.writeLong(j);
        PoseTrack_fr1.O6GpiiET(parcel, 10, this.VqSO4Lt);
        int i2 = this.qLct9R1Ik;
        PoseTrack_fr1.wDcZsq(parcel, 11, 4);
        parcel.writeInt(i2);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
