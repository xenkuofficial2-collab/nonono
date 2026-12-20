package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* loaded from: classes2.dex */
public final class Ads_sh extends n8 {
    public final /* synthetic */ pq ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_sh(th thVar, pq pqVar) {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
        this.ADIKda = pqVar;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) o8.whjgU(parcel, ParcelFileDescriptor.CREATOR);
        o8.UgSSdblux(parcel);
        this.ADIKda.f6rOkeW(parcelFileDescriptor);
        return true;
    }
}
