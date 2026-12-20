package defpackage;

import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class Ads_j50 extends n8 implements gf {
    public PXDHu AAWjF6fH;
    public final UI_u50 ADIKda;

    public Ads_j50(UI_u50 u50Var) {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        this.ADIKda = u50Var;
    }

    public static float kwUGX(PXDHu pXDHu) {
        Drawable drawable;
        return (pXDHu == null || (drawable = (Drawable) Pb4JcqXq.VyNX2(pXDHu)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) ? TimelineKeyframeEngine.ezDzCv6 : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        float f;
        C9ZOf8Kr8 qLct9R1Ik;
        int i2;
        int i3;
        int i4;
        bg bgVar;
        UI_zs zsVar;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        switch (i) {
            case 2:
                UI_u50 u50Var = this.ADIKda;
                synchronized (u50Var) {
                    f = u50Var.kYyJL6z;
                }
                if (f != TimelineKeyframeEngine.ezDzCv6) {
                    synchronized (u50Var) {
                        f2 = u50Var.kYyJL6z;
                    }
                } else if (u50Var.qLct9R1Ik() != null) {
                    try {
                        f2 = u50Var.qLct9R1Ik().yzolvGg();
                    } catch (RemoteException unused) {
                        int i5 = s90.whjgU;
                        s90.l844Z();
                    }
                } else {
                    PXDHu pXDHu = this.AAWjF6fH;
                    if (pXDHu != null) {
                        f2 = kwUGX(pXDHu);
                    } else if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TNCMbByD)).booleanValue() || u50Var.ADIKda() == null || (qLct9R1Ik = u50Var.ADIKda().qLct9R1Ik()) == null || (i2 = qLct9R1Ik.ezDzCv6) < 0 || (i3 = qLct9R1Ik.whjgU) <= 0) {
                        jf whjgU = u50Var.whjgU();
                        if (whjgU != null) {
                            float ETXmI = (whjgU.ETXmI() == -1 || whjgU.whjgU() == -1) ? 0.0f : whjgU.ETXmI() / whjgU.whjgU();
                            f2 = ETXmI == TimelineKeyframeEngine.ezDzCv6 ? kwUGX(whjgU.f6rOkeW()) : ETXmI;
                        }
                    } else {
                        f2 = i2 / i3;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f2);
                return true;
            case 3:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                this.AAWjF6fH = MknLd6D;
                parcel2.writeNoException();
                return true;
            case 4:
                PXDHu l844Z = l844Z();
                parcel2.writeNoException();
                o8.l844Z(parcel2, l844Z);
                return true;
            case 5:
                UI_u50 u50Var2 = this.ADIKda;
                if (u50Var2.qLct9R1Ik() != null) {
                    f2 = u50Var2.qLct9R1Ik().pCMOplmOO();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f2);
                return true;
            case 6:
                UI_u50 u50Var3 = this.ADIKda;
                if (u50Var3.qLct9R1Ik() != null) {
                    f2 = u50Var3.qLct9R1Ik().ADIKda();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f2);
                return true;
            case 7:
                x90 qLct9R1Ik2 = this.ADIKda.qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik2);
                return true;
            case 8:
                i4 = this.ADIKda.qLct9R1Ik() != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(i4);
                return true;
            case 9:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    bgVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    bgVar = queryLocalInterface instanceof bg ? (bg) queryLocalInterface : new bg(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener", 4);
                }
                o8.UgSSdblux(parcel);
                UI_u50 u50Var4 = this.ADIKda;
                if (u50Var4.qLct9R1Ik() instanceof vt) {
                    vt vtVar = (vt) u50Var4.qLct9R1Ik();
                    synchronized (vtVar.AAWjF6fH) {
                        vtVar.v1apS = bgVar;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 10:
                UI_u50 u50Var5 = this.ADIKda;
                synchronized (u50Var5) {
                    zsVar = u50Var5.AAWjF6fH;
                }
                i4 = zsVar != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(i4);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.gf
    public final PXDHu l844Z() {
        PXDHu pXDHu = this.AAWjF6fH;
        if (pXDHu != null) {
            return pXDHu;
        }
        jf whjgU = this.ADIKda.whjgU();
        if (whjgU == null) {
            return null;
        }
        return whjgU.f6rOkeW();
    }
}
