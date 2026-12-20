package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_rf extends GHzvEz1v implements sf {
    public Ads_rf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd", 4);
    }

    @Override // defpackage.sf
    public final boolean ABtCvv(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        Parcel ofb4fG = ofb4fG(ZcicS, 17);
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.sf
    public final String HFMOOd6dn() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 4);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.sf
    public final PXDHu nRQYckxJL() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 9));
    }

    @Override // defpackage.sf
    public final boolean tDwmhV29(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        Parcel ofb4fG = ofb4fG(ZcicS, 10);
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }
}
