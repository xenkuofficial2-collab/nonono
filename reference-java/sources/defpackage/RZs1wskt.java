package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes2.dex */
public final class RZs1wskt extends GHzvEz1v implements tIomBPYCO {
    @Override // defpackage.tIomBPYCO
    public final void endSession(PXDHu pXDHu, String str) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeString(str);
        WAs82OgJ(ZcicS, 2);
    }

    @Override // defpackage.tIomBPYCO
    public final void open(PXDHu pXDHu, String str, String str2, Bundle bundle, boolean Ads_z, dbfut dbfutVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.ezDzCv6(ZcicS, bundle);
        ZcicS.writeInt(Ads_z ? 1 : 0);
        o8.l844Z(ZcicS, dbfutVar);
        WAs82OgJ(ZcicS, 3);
    }

    @Override // defpackage.tIomBPYCO
    public final void prewarm(PXDHu pXDHu, List list, nHZlb84 nhzlb84) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeTypedList(list);
        o8.l844Z(ZcicS, nhzlb84);
        WAs82OgJ(ZcicS, 1);
    }
}
