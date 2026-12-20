package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_al extends n8 implements vk {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public final RtbAdapter ADIKda;

    public Ads_al(RtbAdapter rtbAdapter) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        this.ADIKda = rtbAdapter;
    }

    public static final void HEa3aGKs(String str, sw1 sw1Var) {
        String str2 = sw1Var.YjE2wtb2;
        try {
            new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
        }
    }

    public static final void RWmEqU2p(String str) {
        s90.HFMOOd6dn("Server parameters: ".concat(String.valueOf(str)));
        try {
            new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            }
        } catch (JSONException unused) {
            s90.l844Z();
            Analytics_BvM6dqV.whjgU();
        }
    }

    public static final void hO8gI(sw1 sw1Var) {
        if (sw1Var.LyrUgTu) {
            return;
        }
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        pj0.VqSO4Lt();
    }

    @Override // defpackage.vk
    public final boolean ABtCvv(PXDHu pXDHu) {
        return false;
    }

    @Override // defpackage.vk
    public final void Cv9s9ayQ(String str) {
    }

    @Override // defpackage.vk
    public final x90 HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        xk wkVar;
        nk mkVar;
        jk ikVar;
        xk xkVar = null;
        jk jkVar = null;
        pk okVar = null;
        lk kkVar = null;
        tk skVar = null;
        pk okVar2 = null;
        tk skVar2 = null;
        nk nkVar = null;
        lk kkVar2 = null;
        if (i == 1) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            String readString = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) o8.whjgU(parcel, creator);
            Bundle bundle2 = (Bundle) o8.whjgU(parcel, creator);
            c12 c12Var = (c12) o8.whjgU(parcel, c12.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                if (!(queryLocalInterface instanceof xk)) {
                    wkVar = new wk(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback", 4);
                    o8.UgSSdblux(parcel);
                    UJwlhs(MknLd6D, readString, bundle, bundle2, c12Var, wkVar);
                    parcel2.writeNoException();
                    return true;
                }
                xkVar = (xk) queryLocalInterface;
            }
            wkVar = xkVar;
            o8.UgSSdblux(parcel);
            UJwlhs(MknLd6D, readString, bundle, bundle2, c12Var, wkVar);
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            ezDzCv6();
            throw null;
        }
        if (i == 3) {
            l844Z();
            throw null;
        }
        if (i == 5) {
            x90 HFMOOd6dn = HFMOOd6dn();
            parcel2.writeNoException();
            o8.l844Z(parcel2, HFMOOd6dn);
            return true;
        }
        if (i == 10) {
            Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            parcel2.writeNoException();
            return true;
        }
        if (i == 11) {
            parcel.createStringArray();
            o8.UgSSdblux(parcel);
            parcel2.writeNoException();
            return true;
        }
        switch (i) {
            case 13:
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                sw1 sw1Var = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    kkVar2 = queryLocalInterface2 instanceof lk ? (lk) queryLocalInterface2 : new Ads_kk(readStrongBinder2);
                }
                lk lkVar = kkVar2;
                uj kwUGX = Ads_tj.kwUGX(parcel.readStrongBinder());
                c12 c12Var2 = (c12) o8.whjgU(parcel, c12.CREATOR);
                o8.UgSSdblux(parcel);
                zPZt4ZDH(readString2, readString3, sw1Var, MknLd6D2, lkVar, kwUGX, c12Var2);
                parcel2.writeNoException();
                return true;
            case 14:
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                sw1 sw1Var2 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                    if (!(queryLocalInterface3 instanceof nk)) {
                        mkVar = new mk(readStrongBinder3, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback", 4);
                        uj kwUGX2 = Ads_tj.kwUGX(parcel.readStrongBinder());
                        o8.UgSSdblux(parcel);
                        UwABhz(readString4, readString5, sw1Var2, MknLd6D3, mkVar, kwUGX2);
                        parcel2.writeNoException();
                        return true;
                    }
                    nkVar = (nk) queryLocalInterface3;
                }
                mkVar = nkVar;
                uj kwUGX22 = Ads_tj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                UwABhz(readString4, readString5, sw1Var2, MknLd6D3, mkVar, kwUGX22);
                parcel2.writeNoException();
                return true;
            case 15:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 16:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                sw1 sw1Var3 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    skVar2 = queryLocalInterface4 instanceof tk ? (tk) queryLocalInterface4 : new Ads_sk(readStrongBinder4);
                }
                tk tkVar = skVar2;
                uj kwUGX3 = Ads_tj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                QcPIEQ(readString6, readString7, sw1Var3, MknLd6D4, tkVar, kwUGX3);
                parcel2.writeNoException();
                return true;
            case 17:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 18:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                sw1 sw1Var4 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    okVar2 = queryLocalInterface5 instanceof pk ? (pk) queryLocalInterface5 : new Ads_ok(readStrongBinder5);
                }
                pk pkVar = okVar2;
                uj kwUGX4 = Ads_tj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                LUtSgM(readString8, readString9, sw1Var4, MknLd6D5, pkVar, kwUGX4, null);
                parcel2.writeNoException();
                return true;
            case 19:
                parcel.readString();
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 20:
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                sw1 sw1Var5 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    skVar = queryLocalInterface6 instanceof tk ? (tk) queryLocalInterface6 : new Ads_sk(readStrongBinder6);
                }
                tk tkVar2 = skVar;
                uj kwUGX5 = Ads_tj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                vzmVbI(readString10, readString11, sw1Var5, MknLd6D6, tkVar2, kwUGX5);
                parcel2.writeNoException();
                return true;
            case 21:
                String readString12 = parcel.readString();
                String readString13 = parcel.readString();
                sw1 sw1Var6 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    kkVar = queryLocalInterface7 instanceof lk ? (lk) queryLocalInterface7 : new Ads_kk(readStrongBinder7);
                }
                lk lkVar2 = kkVar;
                uj kwUGX6 = Ads_tj.kwUGX(parcel.readStrongBinder());
                c12 c12Var3 = (c12) o8.whjgU(parcel, c12.CREATOR);
                o8.UgSSdblux(parcel);
                NUNRJ(readString12, readString13, sw1Var6, MknLd6D7, lkVar2, kwUGX6, c12Var3);
                parcel2.writeNoException();
                return true;
            case 22:
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                sw1 sw1Var7 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    okVar = queryLocalInterface8 instanceof pk ? (pk) queryLocalInterface8 : new Ads_ok(readStrongBinder8);
                }
                pk pkVar2 = okVar;
                uj kwUGX7 = Ads_tj.kwUGX(parcel.readStrongBinder());
                ye yeVar = (ye) o8.whjgU(parcel, ye.CREATOR);
                o8.UgSSdblux(parcel);
                LUtSgM(readString14, readString15, sw1Var7, MknLd6D8, pkVar2, kwUGX7, yeVar);
                parcel2.writeNoException();
                return true;
            case 23:
                String readString16 = parcel.readString();
                String readString17 = parcel.readString();
                sw1 sw1Var8 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                PXDHu MknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                    if (!(queryLocalInterface9 instanceof jk)) {
                        ikVar = new ik(readStrongBinder9, "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback", 4);
                        uj kwUGX8 = Ads_tj.kwUGX(parcel.readStrongBinder());
                        o8.UgSSdblux(parcel);
                        KWsiwx2xp(readString16, readString17, sw1Var8, MknLd6D9, ikVar, kwUGX8);
                        parcel2.writeNoException();
                        return true;
                    }
                    jkVar = (jk) queryLocalInterface9;
                }
                ikVar = jkVar;
                uj kwUGX82 = Ads_tj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                KWsiwx2xp(readString16, readString17, sw1Var8, MknLd6D9, ikVar, kwUGX82);
                parcel2.writeNoException();
                return true;
            case 24:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vk
    public final void KWsiwx2xp(String str, String str2, sw1 sw1Var, PXDHu pXDHu, jk jkVar, uj ujVar) {
        try {
            zk zkVar = new zk(this, 0, jkVar);
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            rtbAdapter.loadRtbAppOpenAd(new ZaS0FdG(), zkVar);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbAppOpenAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final void LUtSgM(String str, String str2, sw1 sw1Var, PXDHu pXDHu, pk pkVar, uj ujVar, ye yeVar) {
        RtbAdapter rtbAdapter = this.ADIKda;
        try {
            UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(this, pkVar);
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            rtbAdapter.loadRtbNativeAdMapper(new DqmpEI(), ld9agrp2i);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method Net_is not found")) {
                Analytics_BvM6dqV.whjgU();
                return;
            }
            try {
                gUgBW1mY gugbw1my = new gUgBW1mY(this, pkVar);
                RWmEqU2p(str2);
                kwUGX(sw1Var);
                hO8gI(sw1Var);
                HEa3aGKs(str2, sw1Var);
                rtbAdapter.loadRtbNativeAd(new DqmpEI(), gugbw1my);
            } catch (Throwable th2) {
                s90.l844Z();
                EffectDef_naDfNLY.IexGxNR(pXDHu, th2, "adapter.loadRtbNativeAd");
                Analytics_BvM6dqV.whjgU();
            }
        }
    }

    @Override // defpackage.vk
    public final void NUNRJ(String str, String str2, sw1 sw1Var, PXDHu pXDHu, lk lkVar, uj ujVar, c12 c12Var) {
        try {
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            new bbMhSW(c12Var.yzolvGg, c12Var.AAWjF6fH, c12Var.ADIKda);
            try {
                lkVar.rGxYDgGQl(new Ads_q90(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", null, null));
            } catch (RemoteException unused) {
                s90.l844Z();
            }
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbInterscrollerAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final boolean QEqajtNvz(Pb4JcqXq pb4JcqXq) {
        return false;
    }

    @Override // defpackage.vk
    public final void QcPIEQ(String str, String str2, sw1 sw1Var, PXDHu pXDHu, tk tkVar, uj ujVar) {
        try {
            g6 g6Var = new g6(this, tkVar);
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            rtbAdapter.loadRtbRewardedAd(new MdXcdqO0(), g6Var);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbRewardedAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final boolean TDDkpbJnh(Pb4JcqXq pb4JcqXq) {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.RZJhYR7)).booleanValue() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r3.equals("app_open") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r3.equals("interstitial") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r3.equals("rewarded") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r3.equals("native") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (r3.equals("banner") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r3.equals("rewarded_interstitial") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0068, code lost:
    
        new java.util.ArrayList().add(new defpackage.as1(28));
        r5 = (android.content.Context) defpackage.Pb4JcqXq.VyNX2(r2);
        new defpackage.bbMhSW(UI_r6.yzolvGg, UI_r6.AAWjF6fH, UI_r6.ADIKda);
        r1.collectSignals(new defpackage.KbpuTpgBQ(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x008c, code lost:
    
        return;
     */
    @Override // defpackage.vk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void UJwlhs(PXDHu pXDHu, String str, Bundle bundle, Bundle bundle2, c12 c12Var, xk xkVar) {
        try {
            PoseTrack_SidGeT8 sidGeT8 = new PoseTrack_SidGeT8(29);
            RtbAdapter rtbAdapter = this.ADIKda;
            switch (str.hashCode()) {
                case -1396342996:
                    break;
                case -1052618729:
                    break;
                case -239580146:
                    break;
                case 604727084:
                    break;
                case 1167692200:
                    break;
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        break;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1911491517:
                    break;
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.collectSignals");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final void UwABhz(String str, String str2, sw1 sw1Var, PXDHu pXDHu, nk nkVar, uj ujVar) {
        try {
            UI_UCRH6ME ucrh6me = new UI_UCRH6ME(this, 26, nkVar);
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            rtbAdapter.loadRtbInterstitialAd(new pXmDWxn(), ucrh6me);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbInterstitialAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final void cuyukJgsw(String str, String str2, sw1 sw1Var, Pb4JcqXq pb4JcqXq, Ads_rf0 rf0Var, uj ujVar) {
        LUtSgM(str, str2, sw1Var, pb4JcqXq, rf0Var, ujVar, null);
    }

    @Override // defpackage.vk
    public final bl ezDzCv6() {
        this.ADIKda.getVersionInfo();
        throw null;
    }

    public final void kwUGX(sw1 sw1Var) {
        Bundle bundle = sw1Var.O6GpiiET;
        if (bundle == null || bundle.getBundle(this.ADIKda.getClass().getName()) == null) {
            new Bundle();
        }
    }

    @Override // defpackage.vk
    public final bl l844Z() {
        this.ADIKda.getSDKVersionInfo();
        throw null;
    }

    @Override // defpackage.vk
    public final void vzmVbI(String str, String str2, sw1 sw1Var, PXDHu pXDHu, tk tkVar, uj ujVar) {
        try {
            g6 g6Var = new g6(this, tkVar);
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            rtbAdapter.loadRtbRewardedInterstitialAd(new MdXcdqO0(), g6Var);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbRewardedInterstitialAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.vk
    public final void zPZt4ZDH(String str, String str2, sw1 sw1Var, PXDHu pXDHu, lk lkVar, uj ujVar, c12 c12Var) {
        try {
            UI_uv0 uv0Var = new UI_uv0(this, lkVar);
            RtbAdapter rtbAdapter = this.ADIKda;
            RWmEqU2p(str2);
            kwUGX(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str2, sw1Var);
            new bbMhSW(c12Var.yzolvGg, c12Var.AAWjF6fH, c12Var.ADIKda);
            rtbAdapter.loadRtbBannerAd(new SqO7bfXf(), uv0Var);
        } catch (Throwable th) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadRtbBannerAd");
            Analytics_BvM6dqV.whjgU();
        }
    }
}
