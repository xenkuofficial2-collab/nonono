package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_oh extends GHzvEz1v implements mi {
    public Ads_oh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager", 4);
    }

    @Override // defpackage.mi
    public final x90 EdgpIq() {
        x90 w80Var;
        Parcel ofb4fG = ofb4fG(ZcicS(), 26);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            w80Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            w80Var = queryLocalInterface instanceof x90 ? (x90) queryLocalInterface : new Ads_w80(readStrongBinder);
        }
        ofb4fG.recycle();
        return w80Var;
    }

    @Override // defpackage.mi
    public final String HyZdy() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 31);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.mi
    public final void IlzY9q(boolean Ads_z) {
        Parcel ZcicS = ZcicS();
        ClassLoader classLoader = o8.f6rOkeW;
        ZcicS.writeInt(Ads_z ? 1 : 0);
        WAs82OgJ(ZcicS, 34);
    }

    @Override // defpackage.mi
    public final void JiFoXN1(c12 c12Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, c12Var);
        WAs82OgJ(ZcicS, 13);
    }

    @Override // defpackage.mi
    public final long M2b6zB() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 47);
        long readLong = ofb4fG.readLong();
        ofb4fG.recycle();
        return readLong;
    }

    @Override // defpackage.mi
    public final boolean NrZbcH(sw1 sw1Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, sw1Var);
        Parcel ofb4fG = ofb4fG(ZcicS, 4);
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, f50Var);
        WAs82OgJ(ZcicS, 42);
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, m9Var);
        WAs82OgJ(ZcicS, 7);
    }

    @Override // defpackage.mi
    public final void ezDzCv6() {
        WAs82OgJ(ZcicS(), 6);
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 1));
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, nsVar);
        WAs82OgJ(ZcicS, 8);
    }

    @Override // defpackage.mi
    public final void m4bYvCvjS(mr0 mr0Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, mr0Var);
        WAs82OgJ(ZcicS, 29);
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, q7Var);
        WAs82OgJ(ZcicS, 20);
    }

    @Override // defpackage.mi
    public final l80 nccOKIk2y() {
        l80 m70Var;
        Parcel ofb4fG = ofb4fG(ZcicS(), 41);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            m70Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            m70Var = queryLocalInterface instanceof l80 ? (l80) queryLocalInterface : new Ads_m70(readStrongBinder);
        }
        ofb4fG.recycle();
        return m70Var;
    }

    @Override // defpackage.mi
    public final void oths3(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 44);
    }

    @Override // defpackage.mi
    public final void pKfbhz1(v9 v9Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, v9Var);
        WAs82OgJ(ZcicS, 40);
    }

    @Override // defpackage.mi
    public final void qoO48dx(boolean Ads_z) {
        Parcel ZcicS = ZcicS();
        ClassLoader classLoader = o8.f6rOkeW;
        ZcicS.writeInt(Ads_z ? 1 : 0);
        WAs82OgJ(ZcicS, 22);
    }

    @Override // defpackage.mi
    public final void rhcemTaC(long j) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeLong(j);
        WAs82OgJ(ZcicS, 48);
    }

    @Override // defpackage.mi
    public final void v3ytl(yv yvVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, yvVar);
        WAs82OgJ(ZcicS, 45);
    }

    @Override // defpackage.mi
    public final void vw9q9qHLp(sw1 sw1Var, yc ycVar) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, sw1Var);
        o8.l844Z(ZcicS, ycVar);
        WAs82OgJ(ZcicS, 43);
    }

    @Override // defpackage.mi
    public final void wG8XtF() {
        WAs82OgJ(ZcicS(), 2);
    }

    @Override // defpackage.mi
    public final void whjgU() {
        WAs82OgJ(ZcicS(), 5);
    }

    @Override // defpackage.mi
    public final c12 yzolvGg() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 12);
        c12 c12Var = (c12) o8.whjgU(ofb4fG, c12.CREATOR);
        ofb4fG.recycle();
        return c12Var;
    }
}
