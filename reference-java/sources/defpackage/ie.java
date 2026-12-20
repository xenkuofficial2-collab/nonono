package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class ie extends GHzvEz1v implements vf {
    @Override // defpackage.vf
    public final boolean zze(PXDHu pXDHu, String str, String str2) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.vf
    public final void zzf(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 2);
    }

    @Override // defpackage.vf
    public final boolean zzg(PXDHu pXDHu, yKA2A yka2a) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, yka2a);
        Parcel ofb4fG = ofb4fG(ZcicS, 3);
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }
}
