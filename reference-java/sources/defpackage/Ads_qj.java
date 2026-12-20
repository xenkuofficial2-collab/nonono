package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class Ads_qj extends GHzvEz1v implements rj {
    @Override // defpackage.rj
    public final void A18VK(PXDHu pXDHu, c12 c12Var, sw1 sw1Var, String str, String str2, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, c12Var);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 6);
    }

    @Override // defpackage.rj
    public final void AAWjF6fH() {
        WAs82OgJ(ZcicS(), 5);
    }

    @Override // defpackage.rj
    public final void CaRhJh1() {
        WAs82OgJ(ZcicS(), 12);
    }

    @Override // defpackage.rj
    public final void EaMcrDf(PXDHu pXDHu, wh whVar, ArrayList arrayList) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, whVar);
        ZcicS.writeTypedList(arrayList);
        WAs82OgJ(ZcicS, 31);
    }

    @Override // defpackage.rj
    public final void HFMOOd6dn() {
        WAs82OgJ(ZcicS(), 4);
    }

    @Override // defpackage.rj
    public final zj IexGxNR() {
        zj yjVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 27);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            yjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            yjVar = queryLocalInterface instanceof zj ? (zj) queryLocalInterface : new Ads_yj(readStrongBinder);
        }
        ofb4fG.recycle();
        return yjVar;
    }

    @Override // defpackage.rj
    public final boolean LyrUgTu() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 13);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.rj
    public final void N2oP35c(PXDHu pXDHu, sw1 sw1Var, String str, String str2, uj ujVar, ye yeVar, ArrayList arrayList) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.l844Z(ZcicS, ujVar);
        o8.ezDzCv6(ZcicS, yeVar);
        ZcicS.writeStringList(arrayList);
        WAs82OgJ(ZcicS, 14);
    }

    @Override // defpackage.rj
    public final void OR3ZV9Ue(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 21);
    }

    @Override // defpackage.rj
    public final void QVd7WzeM() {
        WAs82OgJ(ZcicS(), 8);
    }

    @Override // defpackage.rj
    public final void TgaWQ(PXDHu pXDHu, sw1 sw1Var, co coVar, String str) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(null);
        o8.l844Z(ZcicS, coVar);
        ZcicS.writeString(str);
        WAs82OgJ(ZcicS, 10);
    }

    @Override // defpackage.rj
    public final xj WfEYtijf() {
        xj xjVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 16);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            xjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            xjVar = queryLocalInterface instanceof xj ? (xj) queryLocalInterface : new xj(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper", 4);
        }
        ofb4fG.recycle();
        return xjVar;
    }

    @Override // defpackage.rj
    public final bl aiTr9M() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 34);
        bl blVar = (bl) o8.whjgU(ofb4fG, bl.CREATOR);
        ofb4fG.recycle();
        return blVar;
    }

    @Override // defpackage.rj
    public final void cjTGaAf(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 38);
    }

    @Override // defpackage.rj
    public final void eV98xC0(String str, sw1 sw1Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        WAs82OgJ(ZcicS, 11);
    }

    @Override // defpackage.rj
    public final PXDHu ezDzCv6() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 2));
    }

    @Override // defpackage.rj
    public final void f8UnRI8(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 37);
    }

    @Override // defpackage.rj
    public final boolean j8bBm6Bc() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 22);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.rj
    public final void l8D8scy7d(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 32);
    }

    @Override // defpackage.rj
    public final void mEMVIKn1G(PXDHu pXDHu, c12 c12Var, sw1 sw1Var, String str, String str2, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, c12Var);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 35);
    }

    @Override // defpackage.rj
    public final bl nATouEU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 33);
        bl blVar = (bl) o8.whjgU(ofb4fG, bl.CREATOR);
        ofb4fG.recycle();
        return blVar;
    }

    @Override // defpackage.rj
    public final void ojng3(boolean Ads_z) {
        Parcel ZcicS = ZcicS();
        ClassLoader classLoader = o8.f6rOkeW;
        ZcicS.writeInt(Ads_z ? 1 : 0);
        WAs82OgJ(ZcicS, 25);
    }

    @Override // defpackage.rj
    public final void q1hLB4() {
        WAs82OgJ(ZcicS(), 9);
    }

    @Override // defpackage.rj
    public final void s58UT5AXy(PXDHu pXDHu, co coVar, List list) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, coVar);
        ZcicS.writeStringList(list);
        WAs82OgJ(ZcicS, 23);
    }

    @Override // defpackage.rj
    public final Ads_vj tGbU5au() {
        Ads_vj vjVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 36);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            vjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            vjVar = queryLocalInterface instanceof Ads_vj ? (Ads_vj) queryLocalInterface : new Ads_vj(readStrongBinder);
        }
        ofb4fG.recycle();
        return vjVar;
    }

    @Override // defpackage.rj
    public final void txjLFkfK(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 30);
    }

    @Override // defpackage.rj
    public final wj udFZ2CUi() {
        wj wjVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 15);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            wjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            wjVar = queryLocalInterface instanceof wj ? (wj) queryLocalInterface : new wj(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper", 4);
        }
        ofb4fG.recycle();
        return wjVar;
    }

    @Override // defpackage.rj
    public final void uvZhFkX(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 28);
    }

    @Override // defpackage.rj
    public final void v0e67C(PXDHu pXDHu, sw1 sw1Var, String str, String str2, uj ujVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, sw1Var);
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        o8.l844Z(ZcicS, ujVar);
        WAs82OgJ(ZcicS, 7);
    }

    @Override // defpackage.rj
    public final x90 vm8bbaTX() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 26);
        x90 kwUGX = Ads_f90.kwUGX(ofb4fG.readStrongBinder());
        ofb4fG.recycle();
        return kwUGX;
    }

    @Override // defpackage.rj
    public final void y3OWt(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 39);
    }
}
