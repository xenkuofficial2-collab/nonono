package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.Ads_io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_ld0 extends n8 implements jn {
    public final jq AAWjF6fH;
    public final Context ADIKda;
    public final Ads_cv ETXmI;
    public final lp0 LyrUgTu;
    public final l10 QVd7WzeM;
    public final ku wZgCypW;
    public final ArrayDeque yzolvGg;

    public Ads_ld0(Context context, jq jqVar, un unVar, Ads_cv cvVar, l10 l10Var, ArrayDeque arrayDeque, lp0 lp0Var, ku kuVar) {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
        PoseTrack_tc.f6rOkeW(context);
        this.ADIKda = context;
        this.AAWjF6fH = jqVar;
        this.QVd7WzeM = l10Var;
        this.ETXmI = cvVar;
        this.yzolvGg = arrayDeque;
        this.LyrUgTu = lp0Var;
        this.wZgCypW = kuVar;
    }

    public static vo0 kcz1d(vo0 vo0Var, yo0 yo0Var, ej ejVar, kp0 kp0Var, hp0 hp0Var) {
        UI_gj f6rOkeW = ejVar.f6rOkeW("AFMA_getAdDictionary", EffectDef_gFtJR2g0.l844Z, un.v1apS);
        EffectDef_s4NUsDJA4.kYyJL6z(vo0Var, hp0Var);
        vo0 rGxYDgGQl = yo0Var.f6rOkeW(vo0Var, wo0.BUILD_URL).qLct9R1Ik(f6rOkeW).rGxYDgGQl();
        if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            return rGxYDgGQl;
        }
        v71 rj2oTU = v71.rj2oTU(rGxYDgGQl);
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(kp0Var, 26, hp0Var);
        rj2oTU.l844Z(new Ads_z71(rj2oTU, 0, utE8I3HR0), kq.pCMOplmOO);
        return rGxYDgGQl;
    }

    public final h2YQEP HEa3aGKs(pn pnVar, int i) {
        PoseTrack_BwRocq bwRocq = h32.YjE2wtb2.qLct9R1Ik;
        vQk05GH f6rOkeW = vQk05GH.f6rOkeW();
        lp0 lp0Var = this.LyrUgTu;
        Context context = this.ADIKda;
        ej yzolvGg = bwRocq.yzolvGg(context, f6rOkeW, lp0Var);
        if (!((Boolean) pe.f6rOkeW.udFZ2CUi()).booleanValue()) {
            return PoseTrack_fr1.j8bBm6Bc(new Exception("Signal collection disabled."));
        }
        Ads_cv cvVar = this.ETXmI;
        cvVar.getClass();
        int i2 = 10;
        pv pvVar = new pv(pnVar, i, i2);
        Ads_cv cvVar2 = cvVar.whjgU;
        kl0 kl0Var = new kl0(pvVar, 0);
        v5 v5Var = new v5(22, kl0Var);
        or1 or1Var = cvVar2.ul9uLJUM;
        pu puVar = cvVar2.HFMOOd6dn;
        jy jyVar = new jy(or1Var, puVar, i2);
        int i3 = 1;
        kl0 kl0Var2 = new kl0(pvVar, i3);
        kl0 kl0Var3 = new kl0(pvVar, 2);
        kl0 kl0Var4 = new kl0(pvVar, 3);
        ei6MKI ei6mki = new ei6MKI(puVar, or1Var, kl0Var2, kl0Var3, kl0Var4, 15);
        ak0 ak0Var = new ak0(i3);
        kj0 kj0Var = new kj0(puVar, 9);
        or1 or1Var2 = cvVar2.rDKpR1;
        fp fpVar = new fp(kl0Var, or1Var2, or1Var, 28);
        ei6MKI ei6mki2 = new ei6MKI((tr1) or1Var2, (tr1) kl0Var4, (tr1) kl0Var, (tr1) or1Var, (tr1) new kl0(pvVar, 5), 16);
        or1 f6rOkeW2 = or1.f6rOkeW(new kj0(cvVar2.kYyJL6z, 13));
        kl0 kl0Var5 = new kl0(pvVar, 4);
        or1 f6rOkeW3 = or1.f6rOkeW(EffectDef_AzTh91e.LjzdkTaiR);
        or1 f6rOkeW4 = or1.f6rOkeW(EffectDef_kg2B870dM.UgSSdblux);
        or1 f6rOkeW5 = or1.f6rOkeW(Timeline_vOY1MgJ.LyrUgTu);
        or1 f6rOkeW6 = or1.f6rOkeW(EffectDef_VVuLd.v1apS);
        int i4 = rr1.whjgU;
        LinkedHashMap v1apS = EffectDef_bapWYK.v1apS(4);
        v1apS.put(wo0.GMS_SIGNALS, f6rOkeW3);
        v1apS.put(wo0.BUILD_URL, f6rOkeW4);
        v1apS.put(wo0.HTTP, f6rOkeW5);
        v1apS.put(wo0.PRE_PROCESS, f6rOkeW6);
        or1 f6rOkeW7 = or1.f6rOkeW(new fp(kl0Var5, cvVar2.HFMOOd6dn, new rr1(v1apS), 10));
        int i5 = ur1.ezDzCv6;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(f6rOkeW7);
        or1 f6rOkeW8 = or1.f6rOkeW(new ij0(cvVar2.ul9uLJUM, new g10(new ur1(list, arrayList), 25)));
        or1 or1Var3 = cvVar2.xBmcM;
        Context context2 = cvVar2.f6rOkeW.whjgU;
        Graphics_ucfY3hUbt.lfEweIeJ(context2);
        Object ul9uLJUM = or1Var3.ul9uLJUM();
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        String string = ((pn) pvVar.QVd7WzeM).ADIKda.getString("ms");
        if (string == null) {
            string = "";
        }
        ni0 ni0Var = new ni0(jqVar, 5, string);
        jq jqVar2 = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
        List list2 = pnVar.yzolvGg;
        Graphics_ucfY3hUbt.lfEweIeJ(list2);
        ni0 ni0Var2 = new ni0(jqVar2, 6, list2);
        jr1 whjgU = or1.whjgU(ei6mki);
        jr1 whjgU2 = or1.whjgU(kj0Var);
        or1.whjgU(v5Var);
        jr1 whjgU3 = or1.whjgU(jyVar);
        jr1 whjgU4 = or1.whjgU(ak0Var);
        or1.whjgU(ei6mki2);
        jr1 whjgU5 = or1.whjgU(fpVar);
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
        kp0 kp0Var = (kp0) f6rOkeW2.ul9uLJUM();
        HashSet hashSet = new HashSet();
        hashSet.add((hl0) ul9uLJUM);
        hashSet.add(ni0Var);
        hashSet.add(ni0Var2);
        qc qcVar = PoseTrack_tc.BpCXa3;
        Ads_sc scVar = g5.l844Z.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            hashSet.add((rk0) whjgU.ul9uLJUM());
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.o0BzguZfK)).booleanValue()) {
            hashSet.add((rk0) whjgU2.ul9uLJUM());
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.YRoQQi1NB)).booleanValue()) {
            hashSet.add((rk0) whjgU3.ul9uLJUM());
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.RTT4ocz)).booleanValue()) {
            hashSet.add((rk0) whjgU4.ul9uLJUM());
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.rCIjswu)).booleanValue()) {
            hashSet.add((rk0) whjgU5.ul9uLJUM());
        }
        PoseTrack_BwRocq bwRocq2 = new PoseTrack_BwRocq(context2, jqVar2, (Set) hashSet, kp0Var);
        UI_gj f6rOkeW9 = yzolvGg.f6rOkeW("google.afma.request.getSignals", EffectDef_gFtJR2g0.l844Z, Graphics_gYOzq72AO.ETXmI);
        hp0 pCMOplmOO = hp0.pCMOplmOO(context, 22);
        yo0 yo0Var = (yo0) f6rOkeW8.ul9uLJUM();
        Bundle bundle = pnVar.ADIKda;
        t1 qLct9R1Ik = yo0Var.f6rOkeW(PoseTrack_fr1.YjE2wtb2(bundle), wo0.GET_SIGNALS).VqSO4Lt(new Billing_jm(11, pCMOplmOO)).qLct9R1Ik(new c5(bwRocq2, 10, pnVar));
        vo0 rGxYDgGQl = ((yo0) qLct9R1Ik.LyrUgTu).f6rOkeW(qLct9R1Ik.rGxYDgGQl(), wo0.JS_SIGNALS).qLct9R1Ik(f6rOkeW9).rGxYDgGQl();
        kp0 kp0Var2 = (kp0) f6rOkeW2.ul9uLJUM();
        kp0Var2.whjgU(bundle.getStringArrayList("ad_types"));
        kp0Var2.ul9uLJUM(bundle.getBundle("extras"));
        EffectDef_s4NUsDJA4.jFnKp(rGxYDgGQl, kp0Var2, pCMOplmOO, true);
        if (((Boolean) ae.AAWjF6fH.udFZ2CUi()).booleanValue()) {
            l10 l10Var = this.QVd7WzeM;
            Objects.requireNonNull(l10Var);
            rGxYDgGQl.l844Z(new kd0(l10Var, 0), this.AAWjF6fH);
        }
        return rGxYDgGQl;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        int i2 = 0;
        mn mnVar = null;
        nn nnVar = null;
        mn mnVar2 = null;
        mn mnVar3 = null;
        mn mnVar4 = null;
        switch (i) {
            case 1:
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 2:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                }
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                pn pnVar = (pn) o8.whjgU(parcel, pn.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    mnVar = queryLocalInterface instanceof mn ? (mn) queryLocalInterface : new Ads_kn(readStrongBinder2);
                }
                o8.UgSSdblux(parcel);
                mGCpGuKJ(pnVar, mnVar);
                parcel2.writeNoException();
                return true;
            case 5:
                pn pnVar2 = (pn) o8.whjgU(parcel, pn.CREATOR);
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    mnVar4 = queryLocalInterface2 instanceof mn ? (mn) queryLocalInterface2 : new Ads_kn(readStrongBinder3);
                }
                o8.UgSSdblux(parcel);
                KGq6Kc274(pnVar2, mnVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                pn pnVar3 = (pn) o8.whjgU(parcel, pn.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    mnVar3 = queryLocalInterface3 instanceof mn ? (mn) queryLocalInterface3 : new Ads_kn(readStrongBinder4);
                }
                o8.UgSSdblux(parcel);
                XhH81k9D(pnVar3, mnVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String readString = parcel.readString();
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    mnVar2 = queryLocalInterface4 instanceof mn ? (mn) queryLocalInterface4 : new Ads_kn(readStrongBinder5);
                }
                o8.UgSSdblux(parcel);
                b8aw51l(readString, mnVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                hn hnVar = (hn) o8.whjgU(parcel, hn.CREATOR);
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    nnVar = queryLocalInterface5 instanceof nn ? (nn) queryLocalInterface5 : new nn(readStrongBinder6, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener", 4);
                }
                o8.UgSSdblux(parcel);
                if (((Boolean) re.f6rOkeW.udFZ2CUi()).booleanValue()) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qJTKy)).booleanValue()) {
                        int callingUid = Binder.getCallingUid();
                        Context context = this.ADIKda;
                        if (context != null && context.getPackageManager() != null) {
                            context.getPackageManager().getNameForUid(callingUid);
                        }
                    }
                    this.ETXmI.getClass();
                    c81 c81Var = c81.AAWjF6fH;
                    c81Var.l844Z(new Ads_z71(c81Var, i2, new v01(this, nnVar, hnVar)), kq.pCMOplmOO);
                } else if (nnVar != null) {
                    try {
                        Parcel ZcicS = nnVar.ZcicS();
                        ZcicS.writeString("");
                        o8.ezDzCv6(ZcicS, hnVar);
                        nnVar.WAs82OgJ(ZcicS, 1);
                    } catch (RemoteException unused) {
                        s90.whjgU();
                    }
                }
                parcel2.writeNoException();
                return true;
            case 9:
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                fOimT(readString2);
                parcel2.writeNoException();
                return true;
        }
    }

    @Override // defpackage.jn
    public final void KGq6Kc274(pn pnVar, mn mnVar) {
        Bundle bundle;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && (bundle = pnVar.O6GpiiET) != null) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        OK3eyrL(HEa3aGKs(pnVar, Binder.getCallingUid()), mnVar, pnVar);
    }

    public final void OK3eyrL(h2YQEP h2yqep, mn mnVar, pn pnVar) {
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(h2yqep, new M5e2D(8), kq.f6rOkeW);
        WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q(22, this, pnVar, mnVar);
        nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, 0, kkz4q), kq.pCMOplmOO);
    }

    public final h2YQEP RWmEqU2p(final pn pnVar, int i) {
        if (!((Boolean) he.f6rOkeW.udFZ2CUi()).booleanValue()) {
            return PoseTrack_fr1.j8bBm6Bc(new Exception("Split request Net_is disabled."));
        }
        eo0 eo0Var = pnVar.VqSO4Lt;
        if (eo0Var == null) {
            return PoseTrack_fr1.j8bBm6Bc(new Exception("Pool configuration missing from request."));
        }
        if (eo0Var.ETXmI == 0 || eo0Var.yzolvGg == 0) {
            return PoseTrack_fr1.j8bBm6Bc(new Exception("Caching Net_is disabled."));
        }
        PoseTrack_BwRocq bwRocq = h32.YjE2wtb2.qLct9R1Ik;
        vQk05GH f6rOkeW = vQk05GH.f6rOkeW();
        Context context = this.ADIKda;
        ej yzolvGg = bwRocq.yzolvGg(context, f6rOkeW, this.LyrUgTu);
        Ads_cv cvVar = this.ETXmI;
        cvVar.getClass();
        wCoRN wcorn = new wCoRN(cvVar.whjgU, new pv(pnVar, i, 10));
        yo0 yo0Var = (yo0) ((or1) wcorn.rj2oTU).ul9uLJUM();
        final vo0 rGxYDgGQl = yo0Var.f6rOkeW(PoseTrack_fr1.YjE2wtb2(pnVar.ADIKda), wo0.GMS_SIGNALS).qLct9R1Ik(new c5(wcorn, 9, pnVar)).VqSO4Lt(MLInfer_cn.LjzdkTaiR).rGxYDgGQl();
        kp0 kp0Var = (kp0) ((or1) wcorn.qLct9R1Ik).ul9uLJUM();
        final hp0 pCMOplmOO = hp0.pCMOplmOO(context, 9);
        final vo0 kcz1d = kcz1d(rGxYDgGQl, yo0Var, yzolvGg, kp0Var, pCMOplmOO);
        List asList = Arrays.asList(rGxYDgGQl, kcz1d);
        Callable callable = new Callable() { // from class: hd0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Ads_ld0 ld0Var = Ads_ld0.this;
                vo0 vo0Var = kcz1d;
                vo0 vo0Var2 = rGxYDgGQl;
                pn pnVar2 = pnVar;
                hp0 hp0Var = pCMOplmOO;
                String str = ((qn) vo0Var.QVd7WzeM.get()).ADIKda;
                id0 id0Var = new id0((qn) vo0Var.QVd7WzeM.get(), (JSONObject) vo0Var2.QVd7WzeM.get(), pnVar2.K9OlLG, hp0Var);
                synchronized (ld0Var) {
                    synchronized (ld0Var) {
                        int intValue = ((Long) he.whjgU.udFZ2CUi()).intValue();
                        while (true) {
                            ArrayDeque arrayDeque = ld0Var.yzolvGg;
                            if (arrayDeque.size() >= intValue) {
                                arrayDeque.removeFirst();
                            }
                        }
                    }
                    return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
                }
                ld0Var.yzolvGg.addLast(id0Var);
                return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
            }
        };
        GLRender_NOXDWhz NypfFTf = PoseTrack_fr1.NypfFTf(asList);
        return new t1(yo0Var, (Object) wo0.GET_URL_AND_CACHE_KEY, (String) null, (h2YQEP) NypfFTf.rj2oTU(kc.UgSSdblux, kq.pCMOplmOO), asList, (h2YQEP) NypfFTf.rj2oTU(callable, yo0Var.f6rOkeW)).rGxYDgGQl();
    }

    @Override // defpackage.jn
    public final void XhH81k9D(pn pnVar, mn mnVar) {
        OK3eyrL(RWmEqU2p(pnVar, Binder.getCallingUid()), mnVar, pnVar);
    }

    @Override // defpackage.jn
    public final void b8aw51l(String str, mn mnVar) {
        OK3eyrL(hO8gI(str), mnVar, null);
    }

    @Override // defpackage.jn
    public final void fOimT(String str) {
        nd0 K9OlLG;
        Binder.getCallingUid();
        qc qcVar = PoseTrack_tc.kppSbArm;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            String str2 = (String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VYA65X);
            if (str2.isEmpty()) {
                return;
            }
            JFQRMx l844Z = JFQRMx.l844Z(new d21(','));
            s90.f6rOkeW("AdRequestServiceImpl: Preconnecting");
            Iterator QVd7WzeM = ((s21) l844Z.ETXmI).QVd7WzeM(l844Z, str2);
            do {
                r21 r21Var = (r21) QVd7WzeM;
                if (!r21Var.hasNext()) {
                    return;
                }
                String str3 = (String) r21Var.next();
                Context context = this.ADIKda;
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(13, context, str, "HEAD", false);
                HashMap hashMap = new HashMap();
                hashMap.put("User-Agent", h32.YjE2wtb2.ezDzCv6.wDcZsq(context, str));
                try {
                    K9OlLG = m1A8Hm7.K9OlLG(new md0(str3, 30000, hashMap, new byte[0], ""));
                } catch (Exception e) {
                    throw new RemoteException(e.getMessage());
                }
            } while (K9OlLG.f6rOkeW == 200);
            int i = K9OlLG.f6rOkeW;
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
            sb.append("Unexpected preconnect response: ");
            sb.append(i);
            throw new RemoteException(sb.toString());
        }
    }

    public final h2YQEP hO8gI(String str) {
        if (((Boolean) he.f6rOkeW.udFZ2CUi()).booleanValue()) {
            return ufnX8BM(str) == null ? PoseTrack_fr1.j8bBm6Bc(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : PoseTrack_fr1.YjE2wtb2(new gd0());
        }
        return PoseTrack_fr1.j8bBm6Bc(new Exception("Split request Net_is disabled."));
    }

    public final vo0 kwUGX(pn pnVar, int i) {
        id0 ufnX8BM;
        kp0 kp0Var;
        vo0 rGxYDgGQl;
        kc kcVar = kc.UgSSdblux;
        PoseTrack_BwRocq bwRocq = h32.YjE2wtb2.qLct9R1Ik;
        vQk05GH f6rOkeW = vQk05GH.f6rOkeW();
        lp0 lp0Var = this.LyrUgTu;
        Context context = this.ADIKda;
        ej yzolvGg = bwRocq.yzolvGg(context, f6rOkeW, lp0Var);
        Ads_cv cvVar = this.ETXmI;
        cvVar.getClass();
        wCoRN wcorn = new wCoRN(cvVar.whjgU, new pv(pnVar, i, 10));
        UI_gj f6rOkeW2 = yzolvGg.f6rOkeW("google.afma.response.normalize", jd0.ul9uLJUM, Graphics_gYOzq72AO.ETXmI);
        Object obj = null;
        if (((Boolean) he.f6rOkeW.udFZ2CUi()).booleanValue()) {
            ufnX8BM = ufnX8BM(pnVar.K9OlLG);
            if (ufnX8BM == null) {
                s90.f6rOkeW("Request contained a PoolKey but Ads_no matching parameters were found.");
            }
        } else {
            String str = pnVar.qLct9R1Ik;
            if (str != null && !str.isEmpty()) {
                s90.f6rOkeW("Request contained a PoolKey but split request Net_is disabled.");
            }
            ufnX8BM = null;
        }
        int i2 = 9;
        hp0 pCMOplmOO = ufnX8BM == null ? hp0.pCMOplmOO(context, 9) : ufnX8BM.ul9uLJUM;
        kp0 kp0Var2 = (kp0) ((or1) wcorn.qLct9R1Ik).ul9uLJUM();
        kp0Var2.whjgU(pnVar.ADIKda.getStringArrayList("ad_types"));
        qd0 qd0Var = new qd0(pnVar.wZgCypW, kp0Var2, pCMOplmOO, this.wZgCypW);
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(13, context, pnVar.AAWjF6fH.ADIKda, obj, false);
        yo0 yo0Var = (yo0) ((or1) wcorn.rj2oTU).ul9uLJUM();
        hp0 pCMOplmOO2 = hp0.pCMOplmOO(context, 11);
        wo0 wo0Var = wo0.PRE_PROCESS;
        wo0 wo0Var2 = wo0.HTTP;
        if (ufnX8BM == null) {
            c5 c5Var = new c5(wcorn, i2, pnVar);
            MLInfer_cn cnVar = MLInfer_cn.LjzdkTaiR;
            t1 f6rOkeW3 = yo0Var.f6rOkeW(PoseTrack_fr1.YjE2wtb2(pnVar.ADIKda), wo0.GMS_SIGNALS);
            jq jqVar = yo0Var.f6rOkeW;
            vo0 rGxYDgGQl2 = f6rOkeW3.qLct9R1Ik(c5Var).VqSO4Lt(cnVar).rGxYDgGQl();
            vo0 kcz1d = kcz1d(rGxYDgGQl2, yo0Var, yzolvGg, kp0Var2, pCMOplmOO);
            hp0 pCMOplmOO3 = hp0.pCMOplmOO(context, 10);
            List asList = Arrays.asList(kcz1d, rGxYDgGQl2);
            UI_Vf3bI vf3bI = new UI_Vf3bI(8, kcz1d, pnVar, rGxYDgGQl2);
            GLRender_NOXDWhz NypfFTf = PoseTrack_fr1.NypfFTf(asList);
            vo0 rGxYDgGQl3 = new t1(yo0Var, (Object) wo0Var2, (String) null, (h2YQEP) NypfFTf.rj2oTU(kcVar, kq.pCMOplmOO), asList, (h2YQEP) NypfFTf.rj2oTU(vf3bI, jqVar)).VqSO4Lt(qd0Var).VqSO4Lt(new Billing_jm(11, pCMOplmOO3)).VqSO4Lt(m1A8Hm7).rGxYDgGQl();
            EffectDef_s4NUsDJA4.jFnKp(rGxYDgGQl3, kp0Var2, pCMOplmOO3, false);
            EffectDef_s4NUsDJA4.kYyJL6z(rGxYDgGQl3, pCMOplmOO2);
            List asList2 = Arrays.asList(rGxYDgGQl2, kcz1d, rGxYDgGQl3);
            kp0Var = kp0Var2;
            UI_z60 z60Var = new UI_z60(pnVar, rGxYDgGQl3, rGxYDgGQl2, kcz1d, 1);
            GLRender_NOXDWhz NypfFTf2 = PoseTrack_fr1.NypfFTf(asList2);
            rGxYDgGQl = new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) NypfFTf2.rj2oTU(kcVar, kq.pCMOplmOO), asList2, (h2YQEP) NypfFTf2.rj2oTU(z60Var, jqVar)).qLct9R1Ik(f6rOkeW2).rGxYDgGQl();
        } else {
            kp0Var = kp0Var2;
            od0 od0Var = new od0(ufnX8BM.whjgU, ufnX8BM.f6rOkeW);
            hp0 pCMOplmOO4 = hp0.pCMOplmOO(context, 10);
            vo0 rGxYDgGQl4 = yo0Var.f6rOkeW(PoseTrack_fr1.YjE2wtb2(od0Var), wo0Var2).VqSO4Lt(qd0Var).VqSO4Lt(new Billing_jm(11, pCMOplmOO4)).VqSO4Lt(m1A8Hm7).rGxYDgGQl();
            EffectDef_s4NUsDJA4.jFnKp(rGxYDgGQl4, kp0Var, pCMOplmOO4, false);
            c81 YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(ufnX8BM);
            EffectDef_s4NUsDJA4.kYyJL6z(rGxYDgGQl4, pCMOplmOO2);
            List asList3 = Arrays.asList(rGxYDgGQl4, YjE2wtb2);
            Billing_n5 n5Var = new Billing_n5(rGxYDgGQl4, 11, YjE2wtb2);
            GLRender_NOXDWhz NypfFTf3 = PoseTrack_fr1.NypfFTf(asList3);
            rGxYDgGQl = new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) NypfFTf3.rj2oTU(kcVar, kq.pCMOplmOO), asList3, (h2YQEP) NypfFTf3.rj2oTU(n5Var, yo0Var.f6rOkeW)).qLct9R1Ik(f6rOkeW2).rGxYDgGQl();
        }
        EffectDef_s4NUsDJA4.jFnKp(rGxYDgGQl, kp0Var, pCMOplmOO2, false);
        return rGxYDgGQl;
    }

    @Override // defpackage.jn
    public final void mGCpGuKJ(pn pnVar, mn mnVar) {
        Bundle bundle;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && (bundle = pnVar.O6GpiiET) != null) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        vo0 kwUGX = kwUGX(pnVar, Binder.getCallingUid());
        OK3eyrL(kwUGX, mnVar, pnVar);
        if (((Boolean) ae.ADIKda.udFZ2CUi()).booleanValue()) {
            l10 l10Var = this.QVd7WzeM;
            Objects.requireNonNull(l10Var);
            kwUGX.l844Z(new kd0(l10Var, 1), this.AAWjF6fH);
        }
    }

    public final synchronized id0 ufnX8BM(String str) {
        Iterator it = this.yzolvGg.iterator();
        while (it.hasNext()) {
            id0 id0Var = (id0) it.next();
            if (id0Var.ezDzCv6.equals(str)) {
                it.remove();
                return id0Var;
            }
        }
        return null;
    }
}
