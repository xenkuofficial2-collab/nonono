package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Ads_fh extends n8 implements dbfut {
    public final /* synthetic */ UI_hh AAWjF6fH;
    public final /* synthetic */ String ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_fh(UI_hh hhVar, String str) {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
        this.ADIKda = str;
        Objects.requireNonNull(hhVar);
        this.AAWjF6fH = hhVar;
    }

    @Override // defpackage.dbfut
    public final void A05T2PMh(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            this.AAWjF6fH.l844Z("hsdp_on_dismissed", bundle, this.ADIKda);
        }
    }

    @Override // defpackage.dbfut
    public final void BeCsUfuE(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            this.AAWjF6fH.l844Z("hsdp_on_error", bundle, this.ADIKda);
        }
    }

    @Override // defpackage.dbfut
    public final void DeqBrqJkz(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            this.AAWjF6fH.l844Z("hsdp_on_shown", bundle, this.ADIKda);
        }
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            o8.UgSSdblux(parcel);
            DeqBrqJkz(bundle);
        } else if (i == 2) {
            Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            o8.UgSSdblux(parcel);
            A05T2PMh(bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            Bundle bundle3 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
            o8.UgSSdblux(parcel);
            BeCsUfuE(bundle3);
        }
        parcel2.writeNoException();
        return true;
    }
}
