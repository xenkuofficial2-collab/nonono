package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* loaded from: classes2.dex */
public final class Ads_kn extends GHzvEz1v implements mn {
    public Ads_kn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener", 4);
    }

    @Override // defpackage.mn
    public final void IBQujCqNK(ParcelFileDescriptor parcelFileDescriptor, pn pnVar) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, parcelFileDescriptor);
        o8.ezDzCv6(ZcicS, pnVar);
        WAs82OgJ(ZcicS, 3);
    }

    @Override // defpackage.mn
    public final void YaynioL8(b5 b5Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, b5Var);
        WAs82OgJ(ZcicS, 2);
    }

    @Override // defpackage.mn
    public final void oBrRiE0vj(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, parcelFileDescriptor);
        WAs82OgJ(ZcicS, 1);
    }
}
