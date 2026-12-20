package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_r00 extends n8 implements nHZlb84 {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ String ADIKda;
    public final /* synthetic */ u00 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_r00(u00 u00Var, String str, long j) {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
        this.ADIKda = str;
        this.AAWjF6fH = j;
        this.QVd7WzeM = u00Var;
    }

    @Override // defpackage.nHZlb84
    public final void BeCsUfuE(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            this.QVd7WzeM.f6rOkeW(this.ADIKda, this.AAWjF6fH, "0", bundle);
        }
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            o8.UgSSdblux(parcel);
            LukGpD(bundle);
            return true;
        }
        if (i != 2) {
            return false;
        }
        Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
        o8.UgSSdblux(parcel);
        BeCsUfuE(bundle2);
        return true;
    }

    @Override // defpackage.nHZlb84
    public final void LukGpD(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            this.QVd7WzeM.f6rOkeW(this.ADIKda, this.AAWjF6fH, "1", bundle);
        }
    }
}
