package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_ek extends n8 implements rj {
    public UI_SfPYoFu AAWjF6fH;
    public final Object ADIKda;
    public PXDHu ETXmI;
    public co QVd7WzeM;

    public Ads_ek() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    public static final String HEa3aGKs(String str, sw1 sw1Var) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return sw1Var.YjE2wtb2;
        }
    }

    public static final boolean hO8gI(sw1 sw1Var) {
        if (sw1Var.LyrUgTu) {
            return true;
        }
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        return pj0.VqSO4Lt();
    }

    @Override // defpackage.rj
    public final void A18VK(PXDHu pXDHu, c12 c12Var, sw1 sw1Var, String str, String str2, uj ujVar) {
        bbMhSW bbmhsw;
        Object obj = this.ADIKda;
        boolean Ads_z = obj instanceof MediationBannerAdapter;
        if (!Ads_z && !(obj instanceof Ads_Aku6H)) {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = Ads_Aku6H.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            x81uH1X.O6GpiiET(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting banner ad from adapter.");
        boolean z2 = c12Var.v1apS;
        int i = c12Var.AAWjF6fH;
        int i2 = c12Var.yzolvGg;
        if (z2) {
            bbMhSW bbmhsw2 = new bbMhSW(i2, i);
            bbmhsw2.ul9uLJUM = true;
            bbmhsw2.l844Z = i;
            bbmhsw = bbmhsw2;
        } else {
            bbmhsw = new bbMhSW(i2, i, c12Var.ADIKda);
        }
        if (!Ads_z) {
            if (obj instanceof Ads_Aku6H) {
                try {
                    WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q((Object) this, (Object) ujVar, false, 19);
                    kwUGX(str, sw1Var, str2);
                    RWmEqU2p(sw1Var);
                    hO8gI(sw1Var);
                    HEa3aGKs(str, sw1Var);
                    ((Ads_Aku6H) obj).loadBannerAd(new SqO7bfXf(), kkz4q);
                    return;
                } catch (Throwable th) {
                    s90.l844Z();
                    EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadBannerAd");
                    Analytics_BvM6dqV.whjgU();
                    return;
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
            List list = sw1Var.yzolvGg;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = sw1Var.AAWjF6fH;
            if (j != -1) {
                new Date(j);
            }
            boolean hO8gI = hO8gI(sw1Var);
            int i3 = sw1Var.wZgCypW;
            boolean z3 = sw1Var.nccOKIk2y;
            HEa3aGKs(str, sw1Var);
            bk bkVar = new bk(hashSet, hO8gI, i3, z3);
            Bundle bundle = sw1Var.O6GpiiET;
            mediationBannerAdapter.requestBannerAd((Context) Pb4JcqXq.VyNX2(pXDHu), new UI_SfPYoFu(7, ujVar), kwUGX(str, sw1Var, str2), bbmhsw, bkVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th2) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th2, "adapter.requestBannerAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final void AAWjF6fH() {
        Object obj = this.ADIKda;
        if (obj instanceof bItHZD) {
            try {
                ((bItHZD) obj).onDestroy();
            } catch (Throwable unused) {
                s90.l844Z();
                Analytics_BvM6dqV.whjgU();
            }
        }
    }

    @Override // defpackage.rj
    public final void CaRhJh1() {
        Object obj = this.ADIKda;
        if (obj instanceof Ads_Aku6H) {
            s90.ul9uLJUM("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        throw new RemoteException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.RZJhYR7)).booleanValue() != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        UI_r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r4.equals("app_open") != false) goto L20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // defpackage.rj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void EaMcrDf(PXDHu pXDHu, wh whVar, ArrayList arrayList) {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            Analytics_BvM6dqV.whjgU();
            return;
        }
        try {
            int i = 28;
            Graphics_gYOzq72AO gyozq72ao = new Graphics_gYOzq72AO(i);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                String str = ((bi) obj2).ADIKda;
                int hashCode = str.hashCode();
                PIWWIs pIWWIs = null;
                PIWWIs pIWWIs2 = PIWWIs.APP_OPEN_AD;
                switch (hashCode) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            pIWWIs = PIWWIs.BANNER;
                            break;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            pIWWIs = PIWWIs.NATIVE;
                            break;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            pIWWIs = PIWWIs.REWARDED;
                            break;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            pIWWIs = PIWWIs.INTERSTITIAL;
                            break;
                        }
                        break;
                    case 1167692200:
                        break;
                    case 1778294298:
                        if (str.equals("app_open_ad")) {
                            break;
                        }
                        break;
                    case 1911491517:
                        if (str.equals("rewarded_interstitial")) {
                            pIWWIs = PIWWIs.REWARDED_INTERSTITIAL;
                            break;
                        }
                        break;
                }
                if (pIWWIs != null) {
                    arrayList2.add(new as1(i));
                }
            }
            ((Ads_Aku6H) obj).initialize((Context) Pb4JcqXq.VyNX2(pXDHu), gyozq72ao, arrayList2);
        } catch (Throwable th) {
            EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.initialize");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final void HFMOOd6dn() {
        Object obj = this.ADIKda;
        if (obj instanceof MediationInterstitialAdapter) {
            s90.ezDzCv6("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable unused) {
                s90.l844Z();
                Analytics_BvM6dqV.whjgU();
                return;
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        co coVar;
        UI_uv0 uv0Var;
        uj ujVar = null;
        uj ujVar2 = null;
        uj ujVar3 = null;
        uj ujVar4 = null;
        wh whVar = null;
        uj ujVar5 = null;
        UI_r6 = null;
        sf sfVar = null;
        uj sjVar = null;
        co coVar2 = null;
        uj sjVar2 = null;
        uj ujVar6 = null;
        uj sjVar3 = null;
        switch (i) {
            case 1:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var = (c12) o8.whjgU(parcel, c12.CREATOR);
                sw1 sw1Var = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString = parcel.readString();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar = queryLocalInterface instanceof uj ? (uj) queryLocalInterface : new Ads_sj(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                A18VK(MknLd6D, c12Var, sw1Var, readString, null, ujVar);
                parcel2.writeNoException();
                return true;
            case 2:
                PXDHu ezDzCv6 = ezDzCv6();
                parcel2.writeNoException();
                o8.l844Z(parcel2, ezDzCv6);
                return true;
            case 3:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var2 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString2 = parcel.readString();
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    sjVar3 = queryLocalInterface2 instanceof uj ? (uj) queryLocalInterface2 : new Ads_sj(readStrongBinder2);
                }
                uj ujVar7 = sjVar3;
                o8.UgSSdblux(parcel);
                v0e67C(MknLd6D2, sw1Var2, readString2, null, ujVar7);
                parcel2.writeNoException();
                return true;
            case 4:
                HFMOOd6dn();
                parcel2.writeNoException();
                return true;
            case 5:
                AAWjF6fH();
                parcel2.writeNoException();
                return true;
            case 6:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var2 = (c12) o8.whjgU(parcel, c12.CREATOR);
                sw1 sw1Var3 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar6 = queryLocalInterface3 instanceof uj ? (uj) queryLocalInterface3 : new Ads_sj(readStrongBinder3);
                }
                o8.UgSSdblux(parcel);
                A18VK(MknLd6D3, c12Var2, sw1Var3, readString3, readString4, ujVar6);
                parcel2.writeNoException();
                return true;
            case 7:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var4 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    sjVar2 = queryLocalInterface4 instanceof uj ? (uj) queryLocalInterface4 : new Ads_sj(readStrongBinder4);
                }
                uj ujVar8 = sjVar2;
                o8.UgSSdblux(parcel);
                v0e67C(MknLd6D4, sw1Var4, readString5, readString6, ujVar8);
                parcel2.writeNoException();
                return true;
            case 8:
                QVd7WzeM();
                parcel2.writeNoException();
                return true;
            case 9:
                q1hLB4();
                parcel2.writeNoException();
                return true;
            case 10:
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var5 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                parcel.readString();
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    coVar2 = queryLocalInterface5 instanceof co ? (co) queryLocalInterface5 : new ao(readStrongBinder5, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 4);
                }
                String readString7 = parcel.readString();
                o8.UgSSdblux(parcel);
                TgaWQ(MknLd6D5, sw1Var5, coVar2, readString7);
                parcel2.writeNoException();
                return true;
            case 11:
                sw1 sw1Var6 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString8 = parcel.readString();
                o8.UgSSdblux(parcel);
                kcz1d(readString8, sw1Var6);
                parcel2.writeNoException();
                return true;
            case 12:
                CaRhJh1();
                throw null;
            case 13:
                boolean LyrUgTu = LyrUgTu();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(LyrUgTu ? 1 : 0);
                return true;
            case 14:
                PXDHu MknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var7 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    sjVar = queryLocalInterface6 instanceof uj ? (uj) queryLocalInterface6 : new Ads_sj(readStrongBinder6);
                }
                uj ujVar9 = sjVar;
                ye yeVar = (ye) o8.whjgU(parcel, ye.CREATOR);
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                o8.UgSSdblux(parcel);
                N2oP35c(MknLd6D6, sw1Var7, readString9, readString10, ujVar9, yeVar, createStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                ClassLoader classLoader3 = o8.f6rOkeW;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundle = new Bundle();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle);
                return true;
            case 18:
                Bundle bundle2 = new Bundle();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle2);
                return true;
            case 19:
                Bundle bundle3 = new Bundle();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle3);
                return true;
            case 20:
                sw1 sw1Var8 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString11 = parcel.readString();
                parcel.readString();
                o8.UgSSdblux(parcel);
                kcz1d(readString11, sw1Var8);
                parcel2.writeNoException();
                return true;
            case 21:
                PXDHu MknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                OR3ZV9Ue(MknLd6D7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader4 = o8.f6rOkeW;
                parcel2.writeInt(0);
                return true;
            case 23:
                PXDHu MknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    coVar = queryLocalInterface7 instanceof co ? (co) queryLocalInterface7 : new ao(readStrongBinder7, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 4);
                } else {
                    coVar = null;
                }
                ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                o8.UgSSdblux(parcel);
                s58UT5AXy(MknLd6D8, coVar, createStringArrayList2);
                throw null;
            case 24:
                UI_SfPYoFu sfPYoFu = this.AAWjF6fH;
                if (sfPYoFu != null && (uv0Var = (UI_uv0) sfPYoFu.ETXmI) != null) {
                    sfVar = (sf) uv0Var.AAWjF6fH;
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, sfVar);
                return true;
            case 25:
                boolean f6rOkeW = o8.f6rOkeW(parcel);
                o8.UgSSdblux(parcel);
                ojng3(f6rOkeW);
                parcel2.writeNoException();
                return true;
            case 26:
                x90 vm8bbaTX = vm8bbaTX();
                parcel2.writeNoException();
                o8.l844Z(parcel2, vm8bbaTX);
                return true;
            case 27:
                zj IexGxNR = IexGxNR();
                parcel2.writeNoException();
                o8.l844Z(parcel2, IexGxNR);
                return true;
            case 28:
                PXDHu MknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var9 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString12 = parcel.readString();
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar5 = queryLocalInterface8 instanceof uj ? (uj) queryLocalInterface8 : new Ads_sj(readStrongBinder8);
                }
                o8.UgSSdblux(parcel);
                uvZhFkX(MknLd6D9, sw1Var9, readString12, ujVar5);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case Token.NEW /* 30 */:
                PXDHu MknLd6D10 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                txjLFkfK(MknLd6D10);
                throw null;
            case Token.DELPROP /* 31 */:
                PXDHu MknLd6D11 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
                    whVar = queryLocalInterface9 instanceof wh ? (wh) queryLocalInterface9 : new vh(readStrongBinder9, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback", 4);
                }
                ArrayList createTypedArrayList = parcel.createTypedArrayList(bi.CREATOR);
                o8.UgSSdblux(parcel);
                EaMcrDf(MknLd6D11, whVar, createTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                PXDHu MknLd6D12 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var10 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString13 = parcel.readString();
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar4 = queryLocalInterface10 instanceof uj ? (uj) queryLocalInterface10 : new Ads_sj(readStrongBinder10);
                }
                o8.UgSSdblux(parcel);
                l8D8scy7d(MknLd6D12, sw1Var10, readString13, ujVar4);
                parcel2.writeNoException();
                return true;
            case Token.GETPROP /* 33 */:
                nATouEU();
                parcel2.writeNoException();
                ClassLoader classLoader5 = o8.f6rOkeW;
                parcel2.writeInt(0);
                return true;
            case Token.GETPROPNOWARN /* 34 */:
                aiTr9M();
                parcel2.writeNoException();
                ClassLoader classLoader6 = o8.f6rOkeW;
                parcel2.writeInt(0);
                return true;
            case Token.SETPROP /* 35 */:
                PXDHu MknLd6D13 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var3 = (c12) o8.whjgU(parcel, c12.CREATOR);
                sw1 sw1Var11 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar3 = queryLocalInterface11 instanceof uj ? (uj) queryLocalInterface11 : new Ads_sj(readStrongBinder11);
                }
                o8.UgSSdblux(parcel);
                mEMVIKn1G(MknLd6D13, c12Var3, sw1Var11, readString14, readString15, ujVar3);
                parcel2.writeNoException();
                return true;
            case Token.GETELEM /* 36 */:
                parcel2.writeNoException();
                ClassLoader classLoader7 = o8.f6rOkeW;
                parcel2.writeStrongBinder(null);
                return true;
            case Token.SETELEM /* 37 */:
                PXDHu MknLd6D14 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                f8UnRI8(MknLd6D14);
                parcel2.writeNoException();
                return true;
            case Token.CALL /* 38 */:
                PXDHu MknLd6D15 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                sw1 sw1Var12 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
                String readString16 = parcel.readString();
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    ujVar2 = queryLocalInterface12 instanceof uj ? (uj) queryLocalInterface12 : new Ads_sj(readStrongBinder12);
                }
                o8.UgSSdblux(parcel);
                cjTGaAf(MknLd6D15, sw1Var12, readString16, ujVar2);
                parcel2.writeNoException();
                return true;
            case Token.NAME /* 39 */:
                PXDHu MknLd6D16 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                y3OWt(MknLd6D16);
                throw null;
        }
    }

    @Override // defpackage.rj
    public final zj IexGxNR() {
        UI_SfPYoFu sfPYoFu;
        LrnHpv lrnHpv;
        if (!(this.ADIKda instanceof MediationNativeAdapter) || (sfPYoFu = this.AAWjF6fH) == null || (lrnHpv = (LrnHpv) sfPYoFu.QVd7WzeM) == null) {
            return null;
        }
        return new UI_hk(lrnHpv);
    }

    @Override // defpackage.rj
    public final boolean LyrUgTu() {
        Object obj = this.ADIKda;
        if ((obj instanceof Ads_Aku6H) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.QVd7WzeM != null;
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
        return false;
    }

    @Override // defpackage.rj
    public final void N2oP35c(PXDHu pXDHu, sw1 sw1Var, String str, String str2, uj ujVar, ye yeVar, ArrayList arrayList) {
        Object obj = this.ADIKda;
        boolean Ads_z = obj instanceof MediationNativeAdapter;
        if (!Ads_z && !(obj instanceof Ads_Aku6H)) {
            String canonicalName = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName2 = Ads_Aku6H.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            x81uH1X.O6GpiiET(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting native ad from adapter.");
        if (Ads_z) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list = sw1Var.yzolvGg;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j = sw1Var.AAWjF6fH;
                if (j != -1) {
                    new Date(j);
                }
                boolean hO8gI = hO8gI(sw1Var);
                int i = sw1Var.wZgCypW;
                boolean z2 = sw1Var.nccOKIk2y;
                HEa3aGKs(str, sw1Var);
                gk gkVar = new gk(hashSet, hO8gI, i, yeVar, arrayList, z2);
                Bundle bundle = sw1Var.O6GpiiET;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.AAWjF6fH = new UI_SfPYoFu(7, ujVar);
                mediationNativeAdapter.requestNativeAd((Context) Pb4JcqXq.VyNX2(pXDHu), this.AAWjF6fH, kwUGX(str, sw1Var, str2), gkVar, bundle2);
                return;
            } catch (Throwable th) {
                s90.l844Z();
                EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.requestNativeAd");
                Analytics_BvM6dqV.whjgU();
                return;
            }
        }
        if (obj instanceof Ads_Aku6H) {
            try {
                AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5((Object) this, (Object) ujVar, false);
                kwUGX(str, sw1Var, str2);
                RWmEqU2p(sw1Var);
                hO8gI(sw1Var);
                HEa3aGKs(str, sw1Var);
                ((Ads_Aku6H) obj).loadNativeAdMapper(new DqmpEI(), rzxh6a5);
            } catch (Throwable th2) {
                s90.l844Z();
                EffectDef_naDfNLY.IexGxNR(pXDHu, th2, "adapter.loadNativeAdMapper");
                String message = th2.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method Net_is not found")) {
                    Analytics_BvM6dqV.whjgU();
                    return;
                }
                try {
                    WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(this, ujVar);
                    kwUGX(str, sw1Var, str2);
                    RWmEqU2p(sw1Var);
                    hO8gI(sw1Var);
                    HEa3aGKs(str, sw1Var);
                    ((Ads_Aku6H) obj).loadNativeAd(new DqmpEI(), utE8I3HR0);
                } catch (Throwable th3) {
                    s90.l844Z();
                    EffectDef_naDfNLY.IexGxNR(pXDHu, th3, "adapter.loadNativeAd");
                    Analytics_BvM6dqV.whjgU();
                }
            }
        }
    }

    @Override // defpackage.rj
    public final void OR3ZV9Ue(PXDHu pXDHu) {
    }

    @Override // defpackage.rj
    public final void QVd7WzeM() {
        Object obj = this.ADIKda;
        if (obj instanceof bItHZD) {
            try {
                ((bItHZD) obj).onPause();
            } catch (Throwable unused) {
                s90.l844Z();
                Analytics_BvM6dqV.whjgU();
            }
        }
    }

    public final void RWmEqU2p(sw1 sw1Var) {
        Bundle bundle = sw1Var.O6GpiiET;
        if (bundle == null || bundle.getBundle(this.ADIKda.getClass().getName()) == null) {
            new Bundle();
        }
    }

    @Override // defpackage.rj
    public final void TgaWQ(PXDHu pXDHu, sw1 sw1Var, co coVar, String str) {
        Object obj = this.ADIKda;
        if ((obj instanceof Ads_Aku6H) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.ETXmI = pXDHu;
            this.QVd7WzeM = coVar;
            coVar.Dvw0y(new Pb4JcqXq(obj));
            return;
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
    }

    @Override // defpackage.rj
    public final xj WfEYtijf() {
        return null;
    }

    @Override // defpackage.rj
    public final bl aiTr9M() {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            return null;
        }
        ((Ads_Aku6H) obj).getSDKVersionInfo();
        throw null;
    }

    @Override // defpackage.rj
    public final void cjTGaAf(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            String canonicalName = Ads_Aku6H.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting app open ad from adapter.");
        try {
            MediaCodec_y40 y40Var = new MediaCodec_y40((Object) this, (Object) ujVar, false, 18);
            kwUGX(str, sw1Var, null);
            RWmEqU2p(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str, sw1Var);
            ((Ads_Aku6H) obj).loadAppOpenAd(new ZaS0FdG(), y40Var);
        } catch (Exception e) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, e, "adapter.loadAppOpenAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final void eV98xC0(String str, sw1 sw1Var) {
        kcz1d(str, sw1Var);
    }

    @Override // defpackage.rj
    public final PXDHu ezDzCv6() {
        Object obj = this.ADIKda;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new Pb4JcqXq(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable unused) {
                s90.l844Z();
                Analytics_BvM6dqV.whjgU();
                return null;
            }
        }
        if (obj instanceof Ads_Aku6H) {
            return new Pb4JcqXq(null);
        }
        String canonicalName = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName2 = Ads_Aku6H.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        x81uH1X.O6GpiiET(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
        sb.append(canonicalName3);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
        return null;
    }

    @Override // defpackage.rj
    public final void f8UnRI8(PXDHu pXDHu) {
        Object obj = this.ADIKda;
        if ((obj instanceof Ads_Aku6H) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                HFMOOd6dn();
                return;
            }
            s90.ezDzCv6("Show interstitial ad from adapter.");
            s90.ul9uLJUM("Can not show null mediation interstitial ad.");
            Analytics_BvM6dqV.whjgU();
            return;
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = Ads_Aku6H.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        x81uH1X.O6GpiiET(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
        sb.append(canonicalName3);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
    }

    @Override // defpackage.rj
    public final boolean j8bBm6Bc() {
        return false;
    }

    public final void kcz1d(String str, sw1 sw1Var) {
        Object obj = this.ADIKda;
        if (obj instanceof Ads_Aku6H) {
            uvZhFkX(this.ETXmI, sw1Var, str, new fk((Ads_Aku6H) obj, this.QVd7WzeM));
            return;
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        Analytics_BvM6dqV.whjgU();
    }

    public final Bundle kwUGX(String str, sw1 sw1Var, String str2) {
        s90.ezDzCv6("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.ADIKda instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (sw1Var != null) {
                    bundle.putInt("tagForChildDirectedTreatment", sw1Var.wZgCypW);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable unused) {
            s90.l844Z();
            Analytics_BvM6dqV.whjgU();
            return null;
        }
    }

    @Override // defpackage.rj
    public final void l8D8scy7d(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            String canonicalName = Ads_Aku6H.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting rewarded interstitial ad from adapter.");
        try {
            Analytics_xm xmVar = new Analytics_xm(this, ujVar, false, 19);
            kwUGX(str, sw1Var, null);
            RWmEqU2p(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str, sw1Var);
            ((Ads_Aku6H) obj).loadRewardedInterstitialAd(new MdXcdqO0(), xmVar);
        } catch (Exception e) {
            EffectDef_naDfNLY.IexGxNR(pXDHu, e, "adapter.loadRewardedInterstitialAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final void mEMVIKn1G(PXDHu pXDHu, c12 c12Var, sw1 sw1Var, String str, String str2, uj ujVar) {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            String canonicalName = Ads_Aku6H.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting interscroller ad from adapter.");
        try {
            Ads_Aku6H aku6H = (Ads_Aku6H) obj;
            v01 v01Var = new v01(this, ujVar, aku6H);
            kwUGX(str, sw1Var, str2);
            RWmEqU2p(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str, sw1Var);
            int i = c12Var.yzolvGg;
            int i2 = c12Var.AAWjF6fH;
            bbMhSW bbmhsw = new bbMhSW(i, i2);
            bbmhsw.UgSSdblux = true;
            bbmhsw.HFMOOd6dn = i2;
            v01Var.wDcZsq(new kYvkGUN(7, aku6H.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", (kYvkGUN) null));
        } catch (Exception e) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, e, "adapter.loadInterscrollerAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final bl nATouEU() {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            return null;
        }
        ((Ads_Aku6H) obj).getVersionInfo();
        throw null;
    }

    @Override // defpackage.rj
    public final void ojng3(boolean Ads_z) {
        Object obj = this.ADIKda;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(Ads_z);
                return;
            } catch (Throwable unused) {
                s90.l844Z();
                return;
            }
        }
        String canonicalName = AbstractAdViewAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.ezDzCv6(sb.toString());
    }

    @Override // defpackage.rj
    public final void q1hLB4() {
        Object obj = this.ADIKda;
        if (obj instanceof bItHZD) {
            try {
                ((bItHZD) obj).onResume();
            } catch (Throwable unused) {
                s90.l844Z();
                Analytics_BvM6dqV.whjgU();
            }
        }
    }

    @Override // defpackage.rj
    public final void s58UT5AXy(PXDHu pXDHu, co coVar, List list) {
        s90.HFMOOd6dn("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // defpackage.rj
    public final Ads_vj tGbU5au() {
        return null;
    }

    @Override // defpackage.rj
    public final void txjLFkfK(PXDHu pXDHu) {
        Object obj = this.ADIKda;
        if (obj instanceof Ads_Aku6H) {
            s90.ezDzCv6("Show rewarded ad from adapter.");
            s90.ul9uLJUM("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        throw new RemoteException();
    }

    @Override // defpackage.rj
    public final wj udFZ2CUi() {
        return null;
    }

    @Override // defpackage.rj
    public final void uvZhFkX(PXDHu pXDHu, sw1 sw1Var, String str, uj ujVar) {
        Object obj = this.ADIKda;
        if (!(obj instanceof Ads_Aku6H)) {
            String canonicalName = Ads_Aku6H.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting rewarded ad from adapter.");
        try {
            Analytics_xm xmVar = new Analytics_xm(this, ujVar, false, 19);
            kwUGX(str, sw1Var, null);
            RWmEqU2p(sw1Var);
            hO8gI(sw1Var);
            HEa3aGKs(str, sw1Var);
            ((Ads_Aku6H) obj).loadRewardedAd(new MdXcdqO0(), xmVar);
        } catch (Exception e) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, e, "adapter.loadRewardedAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final void v0e67C(PXDHu pXDHu, sw1 sw1Var, String str, String str2, uj ujVar) {
        Object obj = this.ADIKda;
        boolean Ads_z = obj instanceof MediationInterstitialAdapter;
        if (!Ads_z && !(obj instanceof Ads_Aku6H)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = Ads_Aku6H.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            x81uH1X.O6GpiiET(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            s90.HFMOOd6dn(sb.toString());
            Analytics_BvM6dqV.whjgU();
            return;
        }
        s90.ezDzCv6("Requesting interstitial ad from adapter.");
        if (!Ads_z) {
            if (obj instanceof Ads_Aku6H) {
                try {
                    MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL((Object) this, (Object) ujVar, false, 18);
                    kwUGX(str, sw1Var, str2);
                    RWmEqU2p(sw1Var);
                    hO8gI(sw1Var);
                    HEa3aGKs(str, sw1Var);
                    ((Ads_Aku6H) obj).loadInterstitialAd(new pXmDWxn(), khwfzl);
                    return;
                } catch (Throwable th) {
                    s90.l844Z();
                    EffectDef_naDfNLY.IexGxNR(pXDHu, th, "adapter.loadInterstitialAd");
                    Analytics_BvM6dqV.whjgU();
                    return;
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
            List list = sw1Var.yzolvGg;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = sw1Var.AAWjF6fH;
            if (j != -1) {
                new Date(j);
            }
            boolean hO8gI = hO8gI(sw1Var);
            int i = sw1Var.wZgCypW;
            boolean z2 = sw1Var.nccOKIk2y;
            HEa3aGKs(str, sw1Var);
            bk bkVar = new bk(hashSet, hO8gI, i, z2);
            Bundle bundle = sw1Var.O6GpiiET;
            mediationInterstitialAdapter.requestInterstitialAd((Context) Pb4JcqXq.VyNX2(pXDHu), new UI_SfPYoFu(7, ujVar), kwUGX(str, sw1Var, str2), bkVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th2) {
            s90.l844Z();
            EffectDef_naDfNLY.IexGxNR(pXDHu, th2, "adapter.requestInterstitialAd");
            Analytics_BvM6dqV.whjgU();
        }
    }

    @Override // defpackage.rj
    public final x90 vm8bbaTX() {
        Object obj = this.ADIKda;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable unused) {
                s90.l844Z();
            }
        }
        return null;
    }

    @Override // defpackage.rj
    public final void y3OWt(PXDHu pXDHu) {
        Object obj = this.ADIKda;
        if (obj instanceof Ads_Aku6H) {
            s90.ezDzCv6("Show app open ad from adapter.");
            s90.ul9uLJUM("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        String canonicalName = Ads_Aku6H.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        s90.HFMOOd6dn(sb.toString());
        throw new RemoteException();
    }

    public Ads_ek(Ads_Aku6H aku6H) {
        this();
        this.ADIKda = aku6H;
    }

    public Ads_ek(bItHZD bithzd) {
        this();
        this.ADIKda = bithzd;
    }
}
