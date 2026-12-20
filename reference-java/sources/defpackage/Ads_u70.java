package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_u70 extends n8 implements hg {
    public final UI_o50 AAWjF6fH;
    public final String ADIKda;
    public final da0 ETXmI;
    public final UI_u50 QVd7WzeM;

    public Ads_u70(String str, UI_o50 o50Var, UI_u50 u50Var, da0 da0Var) {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        this.ADIKda = str;
        this.AAWjF6fH = o50Var;
        this.QVd7WzeM = u50Var;
        this.ETXmI = da0Var;
    }

    @Override // defpackage.hg
    public final String AAWjF6fH() {
        return this.QVd7WzeM.l844Z();
    }

    @Override // defpackage.hg
    public final double ADIKda() {
        double d;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            d = u50Var.qLct9R1Ik;
        }
        return d;
    }

    @Override // defpackage.hg
    public final jf HFMOOd6dn() {
        jf jfVar;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            jfVar = u50Var.rj2oTU;
        }
        return jfVar;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        List list;
        jf jfVar;
        double d;
        String K9OlLG;
        String K9OlLG2;
        PXDHu pXDHu;
        List list2;
        Ads_ei0 ei0Var;
        gf gfVar;
        boolean HFMOOd6dn;
        q00 q00Var;
        q00 q00Var2;
        int i2 = 0;
        fg fgVar = null;
        sz szVar = null;
        switch (i) {
            case 2:
                String f6rOkeW = this.QVd7WzeM.f6rOkeW();
                parcel2.writeNoException();
                parcel2.writeString(f6rOkeW);
                return true;
            case 3:
                UI_u50 u50Var = this.QVd7WzeM;
                synchronized (u50Var) {
                    list = u50Var.l844Z;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 4:
                String ezDzCv6 = this.QVd7WzeM.ezDzCv6();
                parcel2.writeNoException();
                parcel2.writeString(ezDzCv6);
                return true;
            case 5:
                UI_u50 u50Var2 = this.QVd7WzeM;
                synchronized (u50Var2) {
                    jfVar = u50Var2.rj2oTU;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, jfVar);
                return true;
            case 6:
                String l844Z = this.QVd7WzeM.l844Z();
                parcel2.writeNoException();
                parcel2.writeString(l844Z);
                return true;
            case 7:
                String UgSSdblux = this.QVd7WzeM.UgSSdblux();
                parcel2.writeNoException();
                parcel2.writeString(UgSSdblux);
                return true;
            case 8:
                UI_u50 u50Var3 = this.QVd7WzeM;
                synchronized (u50Var3) {
                    d = u50Var3.qLct9R1Ik;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d);
                return true;
            case 9:
                UI_u50 u50Var4 = this.QVd7WzeM;
                synchronized (u50Var4) {
                    K9OlLG = u50Var4.K9OlLG("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(K9OlLG);
                return true;
            case 10:
                UI_u50 u50Var5 = this.QVd7WzeM;
                synchronized (u50Var5) {
                    K9OlLG2 = u50Var5.K9OlLG("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(K9OlLG2);
                return true;
            case 11:
                x90 qLct9R1Ik = this.QVd7WzeM.qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik);
                return true;
            case 12:
                String str = this.ADIKda;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                this.AAWjF6fH.wZgCypW();
                parcel2.writeNoException();
                return true;
            case 14:
                bf rj2oTU = this.QVd7WzeM.rj2oTU();
                parcel2.writeNoException();
                o8.l844Z(parcel2, rj2oTU);
                return true;
            case 15:
                Bundle bundle = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                UI_o50 o50Var = this.AAWjF6fH;
                synchronized (o50Var) {
                    o50Var.LyrUgTu.ul9uLJUM(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                boolean K9OlLG3 = this.AAWjF6fH.K9OlLG(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(K9OlLG3 ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                UI_o50 o50Var2 = this.AAWjF6fH;
                synchronized (o50Var2) {
                    o50Var2.LyrUgTu.VqSO4Lt(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 18:
                PXDHu u7AVZt5 = u7AVZt5();
                parcel2.writeNoException();
                o8.l844Z(parcel2, u7AVZt5);
                return true;
            case 19:
                UI_u50 u50Var6 = this.QVd7WzeM;
                synchronized (u50Var6) {
                    pXDHu = u50Var6.VqSO4Lt;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, pXDHu);
                return true;
            case 20:
                Bundle ul9uLJUM = this.QVd7WzeM.ul9uLJUM();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, ul9uLJUM);
                return true;
            case 21:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    fgVar = queryLocalInterface instanceof fg ? (fg) queryLocalInterface : new fg(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener", 4);
                }
                o8.UgSSdblux(parcel);
                hO8gI(fgVar);
                parcel2.writeNoException();
                return true;
            case 22:
                UI_o50 o50Var3 = this.AAWjF6fH;
                synchronized (o50Var3) {
                    o50Var3.LyrUgTu.LyrUgTu();
                }
                parcel2.writeNoException();
                return true;
            case 23:
                List O6GpiiET = O6GpiiET();
                parcel2.writeNoException();
                parcel2.writeList(O6GpiiET);
                return true;
            case 24:
                UI_u50 u50Var7 = this.QVd7WzeM;
                synchronized (u50Var7) {
                    list2 = u50Var7.UgSSdblux;
                }
                if (!list2.isEmpty()) {
                    synchronized (u50Var7) {
                        ei0Var = u50Var7.HFMOOd6dn;
                    }
                    if (ei0Var != null) {
                        i2 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(i2);
                return true;
            case 25:
                e20 kwUGX = Ads_ei0.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                kwUGX(kwUGX);
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    szVar = queryLocalInterface2 instanceof sz ? (sz) queryLocalInterface2 : new sz(readStrongBinder2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener", 4);
                }
                o8.UgSSdblux(parcel);
                RWmEqU2p(szVar);
                parcel2.writeNoException();
                return true;
            case 27:
                UI_o50 o50Var4 = this.AAWjF6fH;
                synchronized (o50Var4) {
                    o50Var4.LyrUgTu.l844Z();
                }
                parcel2.writeNoException();
                return true;
            case 28:
                UI_o50 o50Var5 = this.AAWjF6fH;
                synchronized (o50Var5) {
                    UI_r60 r60Var = o50Var5.LjzdkTaiR;
                    if (r60Var == null) {
                        int i3 = s90.whjgU;
                        s90.ezDzCv6("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                    } else {
                        o50Var5.ETXmI.execute(new kl(o50Var5, r60Var instanceof UI_a60, 1));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 29:
                s50 s50Var = this.AAWjF6fH.rDKpR1;
                synchronized (s50Var) {
                    gfVar = s50Var.f6rOkeW;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, gfVar);
                return true;
            case Token.NEW /* 30 */:
                UI_o50 o50Var6 = this.AAWjF6fH;
                synchronized (o50Var6) {
                    HFMOOd6dn = o50Var6.LyrUgTu.HFMOOd6dn();
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(HFMOOd6dn ? 1 : 0);
                return true;
            case Token.DELPROP /* 31 */:
                l80 nATouEU = nATouEU();
                parcel2.writeNoException();
                o8.l844Z(parcel2, nATouEU);
                return true;
            case 32:
                f50 kwUGX2 = Ads_bo0.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                try {
                    if (!kwUGX2.ezDzCv6()) {
                        this.ETXmI.whjgU();
                    }
                } catch (RemoteException unused) {
                    int i4 = s90.whjgU;
                    s90.AAWjF6fH(3);
                }
                UI_o50 o50Var7 = this.AAWjF6fH;
                synchronized (o50Var7) {
                    o50Var7.lfEweIeJ.ADIKda.set(kwUGX2);
                }
                parcel2.writeNoException();
                return true;
            case Token.GETPROP /* 33 */:
                Bundle bundle4 = (Bundle) o8.whjgU(parcel, Bundle.CREATOR);
                o8.UgSSdblux(parcel);
                g3Qmkc9(bundle4);
                parcel2.writeNoException();
                return true;
            case Token.GETPROPNOWARN /* 34 */:
                UI_o50 o50Var8 = this.AAWjF6fH;
                long j = (o50Var8 == null || (q00Var = o50Var8.AAWjF6fH) == null) ? 0L : q00Var.f6rOkeW.get();
                parcel2.writeNoException();
                parcel2.writeLong(j);
                return true;
            case Token.SETPROP /* 35 */:
                long readLong = parcel.readLong();
                o8.UgSSdblux(parcel);
                UI_o50 o50Var9 = this.AAWjF6fH;
                if (o50Var9 != null && (q00Var2 = o50Var9.AAWjF6fH) != null) {
                    q00Var2.f6rOkeW(readLong);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.hg
    public final x90 K9OlLG() {
        return this.QVd7WzeM.qLct9R1Ik();
    }

    @Override // defpackage.hg
    public final bf LyrUgTu() {
        return this.QVd7WzeM.rj2oTU();
    }

    @Override // defpackage.hg
    public final PXDHu Nz1TwXGk() {
        PXDHu pXDHu;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            pXDHu = u50Var.VqSO4Lt;
        }
        return pXDHu;
    }

    @Override // defpackage.hg
    public final List O6GpiiET() {
        List list;
        Ads_ei0 ei0Var;
        List list2;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            list = u50Var.UgSSdblux;
        }
        if (!list.isEmpty()) {
            synchronized (u50Var) {
                ei0Var = u50Var.HFMOOd6dn;
            }
            if (ei0Var != null) {
                UI_u50 u50Var2 = this.QVd7WzeM;
                synchronized (u50Var2) {
                    list2 = u50Var2.UgSSdblux;
                }
                return list2;
            }
        }
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.hg
    public final String QVd7WzeM() {
        String K9OlLG;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            K9OlLG = u50Var.K9OlLG("store");
        }
        return K9OlLG;
    }

    public final void RWmEqU2p(sz szVar) {
        UI_o50 o50Var = this.AAWjF6fH;
        synchronized (o50Var) {
            o50Var.LyrUgTu.UgSSdblux(szVar);
        }
    }

    @Override // defpackage.hg
    public final List ezDzCv6() {
        List list;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            list = u50Var.l844Z;
        }
        return list;
    }

    @Override // defpackage.hg
    public final void g3Qmkc9(Bundle bundle) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mCGmCRW)).booleanValue()) {
            UI_o50 o50Var = this.AAWjF6fH;
            UI_zs pCMOplmOO = o50Var.yzolvGg.pCMOplmOO();
            if (pCMOplmOO == null) {
                int i = s90.whjgU;
                s90.ul9uLJUM("Video webview Net_is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : bundle.keySet()) {
                    jSONObject.put(str, bundle.get(str));
                }
                o50Var.ETXmI.execute(new UI_qs(pCMOplmOO, 9, jSONObject));
            } catch (JSONException unused) {
                int i2 = s90.whjgU;
                s90.l844Z();
            }
        }
    }

    public final void hO8gI(fg fgVar) {
        UI_o50 o50Var = this.AAWjF6fH;
        synchronized (o50Var) {
            o50Var.LyrUgTu.QVd7WzeM(fgVar);
        }
    }

    public final void kwUGX(e20 e20Var) {
        UI_o50 o50Var = this.AAWjF6fH;
        synchronized (o50Var) {
            o50Var.LyrUgTu.qLct9R1Ik(e20Var);
        }
    }

    @Override // defpackage.hg
    public final String l844Z() {
        return this.QVd7WzeM.ezDzCv6();
    }

    @Override // defpackage.hg
    public final l80 nATouEU() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZsjSaqg)).booleanValue()) {
            return this.AAWjF6fH.UgSSdblux;
        }
        return null;
    }

    @Override // defpackage.hg
    public final String pCMOplmOO() {
        return this.QVd7WzeM.UgSSdblux();
    }

    @Override // defpackage.hg
    public final PXDHu u7AVZt5() {
        return new Pb4JcqXq(this.AAWjF6fH);
    }

    @Override // defpackage.hg
    public final String whjgU() {
        return this.QVd7WzeM.f6rOkeW();
    }

    @Override // defpackage.hg
    public final String yzolvGg() {
        String K9OlLG;
        UI_u50 u50Var = this.QVd7WzeM;
        synchronized (u50Var) {
            K9OlLG = u50Var.K9OlLG("price");
        }
        return K9OlLG;
    }
}
