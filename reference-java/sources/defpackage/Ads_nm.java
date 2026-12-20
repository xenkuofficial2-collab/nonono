package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_nm extends GHzvEz1v implements pm {
    public Ads_nm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay", 4);
    }

    @Override // defpackage.pm
    public final void AAWjF6fH() {
        WAs82OgJ(ZcicS(), 3);
    }

    @Override // defpackage.pm
    public final void ADIKda() {
        WAs82OgJ(ZcicS(), 5);
    }

    @Override // defpackage.pm
    public final void CaRhJh1() {
        WAs82OgJ(ZcicS(), 8);
    }

    @Override // defpackage.pm
    public final void DVehOvVpO(Bundle bundle) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, bundle);
        WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.pm
    public final void ETXmI() {
        WAs82OgJ(ZcicS(), 10);
    }

    @Override // defpackage.pm
    public final void EqMcJppq(int i, int i2, Intent intent) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeInt(i);
        ZcicS.writeInt(i2);
        o8.ezDzCv6(ZcicS, intent);
        WAs82OgJ(ZcicS, 12);
    }

    @Override // defpackage.pm
    public final void HFMOOd6dn() {
        WAs82OgJ(ZcicS(), 2);
    }

    @Override // defpackage.pm
    public final void JDp16() {
        WAs82OgJ(ZcicS(), 7);
    }

    @Override // defpackage.pm
    public final void OOSfM96gc() {
        WAs82OgJ(ZcicS(), 9);
    }

    @Override // defpackage.pm
    public final void XONlhL95(Bundle bundle) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, bundle);
        Parcel ofb4fG = ofb4fG(ZcicS, 6);
        if (ofb4fG.readInt() != 0) {
            bundle.readFromParcel(ofb4fG);
        }
        ofb4fG.recycle();
    }

    @Override // defpackage.pm
    public final void bZnQgG(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 13);
    }

    @Override // defpackage.pm
    public final boolean ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 11);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.pm
    public final void iOwM6EM(int i, String[] strArr, int[] iArr) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeInt(i);
        ZcicS.writeStringArray(strArr);
        ZcicS.writeIntArray(iArr);
        WAs82OgJ(ZcicS, 15);
    }

    @Override // defpackage.pm
    public final void pCMOplmOO() {
        WAs82OgJ(ZcicS(), 4);
    }

    @Override // defpackage.pm
    public final void whjgU() {
        WAs82OgJ(ZcicS(), 14);
    }
}
