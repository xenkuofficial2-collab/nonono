package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Ads_yh extends n8 implements mi {
    public Ads_yh() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        m9 m9Var = null;
        yv yvVar = null;
        yc ycVar = null;
        f50 f50Var = null;
        v9 v9Var = null;
        Ads_xn xnVar = null;
        Ads_su suVar = null;
        q7 q7Var = null;
        dd ddVar = null;
        ns nsVar = null;
        switch (i) {
            case 1:
                PXDHu f6rOkeW = f6rOkeW();
                parcel2.writeNoException();
                o8.l844Z(parcel2, f6rOkeW);
                return true;
            case 2:
                wG8XtF();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean UgSSdblux = UgSSdblux();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(UgSSdblux ? 1 : 0);
                return true;
            case 4:
                sw1 sw1Var = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                o8.UgSSdblux(parcel);
                boolean NrZbcH = NrZbcH(sw1Var);
                parcel2.writeNoException();
                parcel2.writeInt(NrZbcH ? 1 : 0);
                return true;
            case 5:
                whjgU();
                parcel2.writeNoException();
                return true;
            case 6:
                ezDzCv6();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    m9Var = queryLocalInterface instanceof m9 ? (m9) queryLocalInterface : new Ads_i8(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                WTB4YtcMm(m9Var);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    nsVar = queryLocalInterface2 instanceof ns ? (ns) queryLocalInterface2 : new Ads_nr(readStrongBinder2);
                }
                o8.UgSSdblux(parcel);
                fZaKR2H(nsVar);
                parcel2.writeNoException();
                return true;
            case 9:
                ADIKda();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                QVd7WzeM();
                parcel2.writeNoException();
                return true;
            case 12:
                c12 yzolvGg = yzolvGg();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, yzolvGg);
                return true;
            case 13:
                c12 c12Var = (c12) o8.whjgU(parcel, c12.CREATOR);
                o8.UgSSdblux(parcel);
                JiFoXN1(c12Var);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
                }
                o8.UgSSdblux(parcel);
                qLct9R1Ik();
                parcel2.writeNoException();
                return true;
            case 15:
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
                }
                parcel.readString();
                o8.UgSSdblux(parcel);
                VqSO4Lt();
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String LyrUgTu = LyrUgTu();
                parcel2.writeNoException();
                parcel2.writeString(LyrUgTu);
                return true;
            case 19:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
                    ddVar = queryLocalInterface3 instanceof dd ? (dd) queryLocalInterface3 : new dd(readStrongBinder5, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener", 4);
                }
                o8.UgSSdblux(parcel);
                VlVBNV4cW(ddVar);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    q7Var = queryLocalInterface4 instanceof q7 ? (q7) queryLocalInterface4 : new n6(readStrongBinder6, "com.google.android.gms.ads.internal.client.IAdClickListener", 4);
                }
                o8.UgSSdblux(parcel);
                mTwSo6MX3(q7Var);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    suVar = queryLocalInterface5 instanceof Ads_su ? (Ads_su) queryLocalInterface5 : new Ads_su(readStrongBinder7);
                }
                o8.UgSSdblux(parcel);
                Oniv55y(suVar);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean f6rOkeW2 = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                qoO48dx(f6rOkeW2);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean jFnKp = jFnKp();
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(jFnKp ? 1 : 0);
                return true;
            case 24:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    xnVar = queryLocalInterface6 instanceof Ads_xn ? (Ads_xn) queryLocalInterface6 : new Ads_xn(readStrongBinder8);
                }
                o8.UgSSdblux(parcel);
                veVFw0SX(xnVar);
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.readString();
                o8.UgSSdblux(parcel);
                IexGxNR();
                parcel2.writeNoException();
                return true;
            case 26:
                x90 EdgpIq = EdgpIq();
                parcel2.writeNoException();
                o8.l844Z(parcel2, EdgpIq);
                return true;
            case 29:
                mr0 mr0Var = (mr0) o8.whjgU(parcel, mr0.CREATOR);
                o8.UgSSdblux(parcel);
                m4bYvCvjS(mr0Var);
                parcel2.writeNoException();
                return true;
            case Token.NEW /* 30 */:
                o8.UgSSdblux(parcel);
                eqTAAq9U7();
                parcel2.writeNoException();
                return true;
            case Token.DELPROP /* 31 */:
                String HyZdy = HyZdy();
                parcel2.writeNoException();
                parcel2.writeString(HyZdy);
                return true;
            case 32:
                ns u7AVZt5 = u7AVZt5();
                parcel2.writeNoException();
                o8.l844Z(parcel2, u7AVZt5);
                return true;
            case Token.GETPROP /* 33 */:
                m9 Nz1TwXGk = Nz1TwXGk();
                parcel2.writeNoException();
                o8.l844Z(parcel2, Nz1TwXGk);
                return true;
            case Token.GETPROPNOWARN /* 34 */:
                boolean f6rOkeW3 = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                IlzY9q(f6rOkeW3);
                parcel2.writeNoException();
                return true;
            case Token.SETPROP /* 35 */:
                String LjzdkTaiR = LjzdkTaiR();
                parcel2.writeNoException();
                parcel2.writeString(LjzdkTaiR);
                return true;
            case Token.GETELEM /* 36 */:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                }
                o8.UgSSdblux(parcel);
                H1QG77gck();
                parcel2.writeNoException();
                return true;
            case Token.SETELEM /* 37 */:
                Bundle pCMOplmOO = pCMOplmOO();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, pCMOplmOO);
                return true;
            case Token.CALL /* 38 */:
                String readString = parcel.readString();
                o8.UgSSdblux(parcel);
                IeSHm(readString);
                parcel2.writeNoException();
                return true;
            case Token.NAME /* 39 */:
                k52 k52Var = (k52) o8.whjgU(parcel, k52.CREATOR);
                o8.UgSSdblux(parcel);
                JN3AEsbZ(k52Var);
                parcel2.writeNoException();
                return true;
            case Token.NUMBER /* 40 */:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
                    v9Var = queryLocalInterface7 instanceof v9 ? (v9) queryLocalInterface7 : new u9(readStrongBinder10, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback", 4);
                }
                o8.UgSSdblux(parcel);
                pKfbhz1(v9Var);
                parcel2.writeNoException();
                return true;
            case Token.STRING /* 41 */:
                l80 nccOKIk2y = nccOKIk2y();
                parcel2.writeNoException();
                o8.l844Z(parcel2, nccOKIk2y);
                return true;
            case Token.NULL /* 42 */:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    f50Var = queryLocalInterface8 instanceof f50 ? (f50) queryLocalInterface8 : new Ads_n40(readStrongBinder11);
                }
                o8.UgSSdblux(parcel);
                Q4CvWU(f50Var);
                parcel2.writeNoException();
                return true;
            case Token.THIS /* 43 */:
                sw1 sw1Var2 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    ycVar = queryLocalInterface9 instanceof yc ? (yc) queryLocalInterface9 : new aa(readStrongBinder12, "com.google.android.gms.ads.internal.client.IAdLoadCallback", 4);
                }
                o8.UgSSdblux(parcel);
                vw9q9qHLp(sw1Var2, ycVar);
                parcel2.writeNoException();
                return true;
            case Token.FALSE /* 44 */:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                oths3(MknLd6D);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder13.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    yvVar = queryLocalInterface10 instanceof yv ? (yv) queryLocalInterface10 : new av(readStrongBinder13, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback", 4);
                }
                o8.UgSSdblux(parcel);
                v3ytl(yvVar);
                parcel2.writeNoException();
                return true;
            case Token.SHEQ /* 46 */:
                boolean O6GpiiET = O6GpiiET();
                parcel2.writeNoException();
                ClassLoader classLoader3 = o8.f6rOkeW;
                parcel2.writeInt(O6GpiiET ? 1 : 0);
                return true;
            case Token.SHNE /* 47 */:
                long M2b6zB = M2b6zB();
                parcel2.writeNoException();
                parcel2.writeLong(M2b6zB);
                return true;
            case Token.REGEXP /* 48 */:
                long readLong = parcel.readLong();
                o8.UgSSdblux(parcel);
                rhcemTaC(readLong);
                parcel2.writeNoException();
                return true;
        }
    }
}
