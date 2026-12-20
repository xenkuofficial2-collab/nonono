package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class pp extends GHzvEz1v implements qp {
    @Override // defpackage.qp
    public final void pkDLI9(String str, Bundle bundle, String str2) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.ezDzCv6(ZcicS, bundle);
        WAs82OgJ(ZcicS, 3);
    }

    @Override // defpackage.qp
    public final void rj2oTU(String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        WAs82OgJ(ZcicS, 2);
    }
}
