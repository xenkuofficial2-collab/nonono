package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class Ads_wx extends n8 implements t9 {
    public final mi AAWjF6fH;
    public final vx ADIKda;
    public boolean ETXmI;
    public final pl0 QVd7WzeM;
    public final da0 yzolvGg;

    public Ads_wx(vx vxVar, mi miVar, pl0 pl0Var, da0 da0Var) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        this.ADIKda = vxVar;
        this.AAWjF6fH = miVar;
        this.QVd7WzeM = pl0Var;
        this.yzolvGg = da0Var;
        qc qcVar = PoseTrack_tc.NUNRJ;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.ETXmI = true;
        } else {
            this.ETXmI = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xiLTFQbO)).booleanValue();
        }
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        q00 q00Var;
        q00 q00Var2;
        x9 x9Var = null;
        String str = null;
        mi miVar = this.AAWjF6fH;
        vx vxVar = this.ADIKda;
        switch (i) {
            case 2:
                parcel2.writeNoException();
                o8.l844Z(parcel2, miVar);
                return true;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                }
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    x9Var = queryLocalInterface instanceof x9 ? (x9) queryLocalInterface : new w9(readStrongBinder2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback", 4);
                }
                o8.UgSSdblux(parcel);
                R1vdR7EM7(MknLd6D, x9Var);
                parcel2.writeNoException();
                return true;
            case 5:
                l80 l844Z = l844Z();
                parcel2.writeNoException();
                o8.l844Z(parcel2, l844Z);
                return true;
            case 6:
                boolean f6rOkeW = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                this.ETXmI = f6rOkeW;
                parcel2.writeNoException();
                return true;
            case 7:
                f50 kwUGX = Ads_bo0.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                GLRender_Nah0nt.wZgCypW("setOnPaidEventListener must be called on the main UI thread.");
                pl0 pl0Var = this.QVd7WzeM;
                if (pl0Var != null) {
                    try {
                        if (!kwUGX.ezDzCv6()) {
                            this.yzolvGg.whjgU();
                        }
                    } catch (RemoteException unused) {
                        int i2 = s90.whjgU;
                        s90.AAWjF6fH(3);
                    }
                    pl0Var.wZgCypW.set(kwUGX);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                try {
                    str = miVar.HyZdy();
                } catch (RemoteException e) {
                    int i3 = s90.whjgU;
                    s90.ADIKda(e, "#007 Could not call remote method.");
                }
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 9:
                long j = (vxVar == null || (q00Var = vxVar.AAWjF6fH) == null) ? 0L : q00Var.f6rOkeW.get();
                parcel2.writeNoException();
                parcel2.writeLong(j);
                return true;
            case 10:
                long readLong = parcel.readLong();
                o8.UgSSdblux(parcel);
                if (vxVar != null && (q00Var2 = vxVar.AAWjF6fH) != null) {
                    q00Var2.f6rOkeW(readLong);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.t9
    public final void R1vdR7EM7(PXDHu pXDHu, x9 x9Var) {
        try {
            this.QVd7WzeM.ETXmI.set(x9Var);
            this.ADIKda.ezDzCv6((Activity) Pb4JcqXq.VyNX2(pXDHu), this.ETXmI);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.t9
    public final l80 l844Z() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZsjSaqg)).booleanValue()) {
            return this.ADIKda.UgSSdblux;
        }
        return null;
    }
}
