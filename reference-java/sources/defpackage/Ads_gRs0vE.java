package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class Ads_gRs0vE extends UI_sp {
    public final Ads_cv AAWjF6fH;
    public final AtomicBoolean BeCsUfuE;
    public final ns1 DeqBrqJkz;
    public final UI_c6 ETXmI;
    public final id HyZdy;
    public final AtomicBoolean IexGxNR;
    public final String JDp16;
    public final ScheduledExecutorService K9OlLG;
    public final boolean LjzdkTaiR;
    public final wn0 LyrUgTu;
    public final ArrayList Nz1TwXGk;
    public final rq0 O6GpiiET;
    public Context QVd7WzeM;
    public UI_ym VqSO4Lt;
    public final vQk05GH YjE2wtb2;
    public final String efpUr;
    public final ArrayList j8bBm6Bc;
    public final AtomicInteger jFnKp;
    public final boolean kYyJL6z;
    public final ArrayList lfEweIeJ;
    public final String nccOKIk2y;
    public final NlXgJi nxY6Wnl;
    public Point qLct9R1Ik;
    public final ArrayList rDKpR1;
    public final ja0 rGxYDgGQl;
    public Point rj2oTU;
    public final boolean u7AVZt5;
    public final boolean v1apS;
    public String wDcZsq;
    public final AtomicInteger wG8XtF;
    public final jq wZgCypW;
    public final UI_nn0 yzolvGg;
    public static final ArrayList vnhhF08tq = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    public static final ArrayList udFZ2CUi = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    public static final ArrayList NypfFTf = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    public static final ArrayList w1oFEcp8 = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));

    public Ads_gRs0vE(Ads_cv cvVar, Context context, UI_c6 c6Var, wn0 wn0Var, jq jqVar, ScheduledExecutorService scheduledExecutorService, ja0 ja0Var, rq0 rq0Var, vQk05GH vqk05gh, id idVar, UI_nn0 nn0Var, ns1 ns1Var, NlXgJi nlXgJi) {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        ArrayList arrayList;
        this.qLct9R1Ik = new Point();
        this.rj2oTU = new Point();
        this.wG8XtF = new AtomicInteger(0);
        this.IexGxNR = new AtomicBoolean(false);
        this.BeCsUfuE = new AtomicBoolean(false);
        this.jFnKp = new AtomicInteger(0);
        this.AAWjF6fH = cvVar;
        this.QVd7WzeM = context;
        this.ETXmI = c6Var;
        this.yzolvGg = nn0Var;
        this.LyrUgTu = wn0Var;
        this.wZgCypW = jqVar;
        this.K9OlLG = scheduledExecutorService;
        this.rGxYDgGQl = ja0Var;
        this.O6GpiiET = rq0Var;
        this.YjE2wtb2 = vqk05gh;
        this.HyZdy = idVar;
        qc qcVar = PoseTrack_tc.lRtpNGHU;
        g5 g5Var = g5.l844Z;
        this.v1apS = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        qc qcVar2 = PoseTrack_tc.IgLI0pL;
        Ads_sc scVar = g5Var.ezDzCv6;
        this.LjzdkTaiR = ((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue();
        this.kYyJL6z = ((Boolean) scVar.f6rOkeW(PoseTrack_tc.fl0gBm)).booleanValue();
        this.u7AVZt5 = ((Boolean) scVar.f6rOkeW(PoseTrack_tc.kQxWNR)).booleanValue();
        this.nccOKIk2y = (String) scVar.f6rOkeW(PoseTrack_tc.iYUn58yo);
        this.efpUr = (String) scVar.f6rOkeW(PoseTrack_tc.Nm2t6);
        this.JDp16 = (String) scVar.f6rOkeW(PoseTrack_tc.k8rCoeWM);
        this.DeqBrqJkz = ns1Var;
        this.nxY6Wnl = nlXgJi;
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.xfi3Z)).booleanValue()) {
            this.rDKpR1 = xzdBJO2((String) scVar.f6rOkeW(PoseTrack_tc.NKNRY));
            this.lfEweIeJ = xzdBJO2((String) scVar.f6rOkeW(PoseTrack_tc.qXx8A));
            this.j8bBm6Bc = xzdBJO2((String) scVar.f6rOkeW(PoseTrack_tc.PDyqTgjB));
            arrayList = xzdBJO2((String) scVar.f6rOkeW(PoseTrack_tc.e3HaO4Wz));
        } else {
            this.rDKpR1 = vnhhF08tq;
            this.lfEweIeJ = udFZ2CUi;
            this.j8bBm6Bc = NypfFTf;
            arrayList = w1oFEcp8;
        }
        this.Nz1TwXGk = arrayList;
    }

    public static boolean kcz1d(Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Uri mtpd5pOCx(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl=");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl=");
        }
        if (indexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i = indexOf + 1;
        StringBuilder sb = new StringBuilder(uri2.substring(0, i));
        x81uH1X.O6GpiiET(sb, str, "=", str2, "&");
        sb.append(uri2.substring(i));
        return Uri.parse(sb.toString());
    }

    public static kp0 rCIjswu(h2YQEP h2yqep, xp xpVar) {
        if (lp0.f6rOkeW() && ((Boolean) vd.l844Z.udFZ2CUi()).booleanValue()) {
            try {
                kp0 kp0Var = (kp0) ((sv) PoseTrack_fr1.UhKhm3qDn(h2yqep)).f6rOkeW.ul9uLJUM();
                kp0Var.whjgU(new ArrayList(Collections.singletonList(xpVar.AAWjF6fH)));
                sw1 sw1Var = xpVar.ETXmI;
                kp0Var.ezDzCv6(sw1Var == null ? "" : sw1Var.kYyJL6z);
                kp0Var.ul9uLJUM(sw1Var.O6GpiiET);
                return kp0Var;
            } catch (ExecutionException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SignalGeneratorImpl.getConfiguredCriticalUserJourney", e);
            }
        }
        return null;
    }

    public static final ArrayList xzdBJO2(String str) {
        String[] split = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            if (!PoseTrack_m6rBuRHqC.Nz1TwXGk(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public final void HEa3aGKs() {
        Ads_gRs0vE grs0ve;
        h2YQEP j8bBm6Bc;
        int i = 0;
        if (((Boolean) fe.l844Z.udFZ2CUi()).booleanValue()) {
            ns1 ns1Var = this.DeqBrqJkz;
            synchronized (ns1Var) {
                ns1Var.ezDzCv6(true);
                ns1Var.ezDzCv6(false);
            }
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QVEUB)).booleanValue()) {
            j8bBm6Bc = PoseTrack_fr1.BeCsUfuE(new WorkMgr_ODfsaj(22, this), kq.f6rOkeW);
            grs0ve = this;
        } else {
            try {
                grs0ve = this;
            } catch (NullPointerException e) {
                e = e;
                grs0ve = this;
            }
            try {
                j8bBm6Bc = (h2YQEP) grs0ve.OK3eyrL(this.QVd7WzeM, null, "BANNER", null, null, new Bundle()).whjgU.ul9uLJUM();
            } catch (NullPointerException e2) {
                e = e2;
                j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(e);
                g6 g6Var = new g6(18, grs0ve);
                j8bBm6Bc.l844Z(new Ads_z71(j8bBm6Bc, i, g6Var), grs0ve.AAWjF6fH.whjgU());
            }
        }
        g6 g6Var2 = new g6(18, grs0ve);
        j8bBm6Bc.l844Z(new Ads_z71(j8bBm6Bc, i, g6Var2), grs0ve.AAWjF6fH.whjgU());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ad, code lost:
    
        if (r43.equals("REWARDED_INTERSTITIAL") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b6, code lost:
    
        r0 = new defpackage.c12("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b4, code lost:
    
        if (r43.equals("REWARDED") != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sv OK3eyrL(Context context, String str, String str2, c12 c12Var, sw1 sw1Var, Bundle bundle) {
        c12 c12Var2;
        ln0 ln0Var = new ln0();
        boolean equals = "REWARDED".equals(str2);
        yvIgG yvigg = ln0Var.wZgCypW;
        if (equals) {
            yvigg.AAWjF6fH = 2;
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            yvigg.AAWjF6fH = 3;
        }
        Ads_cv cvVar = this.AAWjF6fH.whjgU;
        y00 y00Var = new y00();
        y00Var.f6rOkeW = context;
        ln0Var.ezDzCv6 = str == null ? "adUnitId" : str;
        ln0Var.f6rOkeW = sw1Var == null ? new sw1(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, 0L, 0L, -1) : sw1Var;
        if (c12Var == null) {
            switch (str2.hashCode()) {
                case -1999289321:
                    if (str2.equals("NATIVE")) {
                        c12Var2 = c12.f6rOkeW();
                        break;
                    }
                    c12Var2 = new c12();
                    break;
                case -428325382:
                    if (str2.equals("APP_OPEN_AD")) {
                        c12Var2 = c12.whjgU();
                        break;
                    }
                    c12Var2 = new c12();
                    break;
                case 543046670:
                    break;
                case 1854800829:
                    break;
                case 1951953708:
                    if (str2.equals("BANNER")) {
                        c12Var2 = new c12(context, bbMhSW.pCMOplmOO);
                        break;
                    }
                    c12Var2 = new c12();
                    break;
                default:
                    c12Var2 = new c12();
                    break;
            }
        } else {
            c12Var2 = c12Var;
        }
        ln0Var.whjgU = c12Var2;
        ln0Var.rj2oTU = true;
        ln0Var.rGxYDgGQl = bundle;
        y00Var.whjgU = ln0Var.f6rOkeW();
        y00 y00Var2 = new y00(y00Var);
        w91 w91Var = new w91(5);
        w91Var.AAWjF6fH = str2;
        ka1 ka1Var = new ka1(w91Var);
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        return new sv(cvVar, ka1Var, y00Var2);
    }

    public final void RWmEqU2p(ArrayList arrayList, PXDHu pXDHu, vm vmVar, boolean Ads_z) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        h2YQEP h2yqep;
        Map map;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QQyhf6dn)).booleanValue()) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("The updating URL feature Net_is not enabled.");
            try {
                tm tmVar = (tm) vmVar;
                Parcel ZcicS = tmVar.ZcicS();
                ZcicS.writeString("The updating URL feature Net_is not enabled.");
                tmVar.WAs82OgJ(ZcicS, 2);
                return;
            } catch (RemoteException unused) {
                s90.l844Z();
                return;
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            arrayList2 = this.lfEweIeJ;
            arrayList3 = this.rDKpR1;
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            if (kcz1d((Uri) obj, arrayList3, arrayList2)) {
                i3++;
            }
        }
        int i5 = 1;
        if (i3 > 1) {
            String valueOf = String.valueOf(arrayList);
            int i6 = s90.whjgU;
            s90.HFMOOd6dn("Multiple google urls found: ".concat(valueOf));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            Uri uri = (Uri) obj2;
            if (kcz1d(uri, arrayList3, arrayList2)) {
                UI_Vf3bI vf3bI = new UI_Vf3bI(i5, this, uri, pXDHu);
                jq jqVar = this.wZgCypW;
                h2YQEP whjgU = jqVar.whjgU(vf3bI);
                UI_ym ymVar = this.VqSO4Lt;
                if (ymVar == null || (map = ymVar.AAWjF6fH) == null || map.isEmpty()) {
                    int Ads_i8 = s90.whjgU;
                    s90.UgSSdblux("Asset view map Net_is empty.");
                    h2yqep = whjgU;
                } else {
                    h2yqep = PoseTrack_fr1.nxY6Wnl(whjgU, new Za3xnAg(this, i5), jqVar);
                }
            } else {
                String valueOf2 = String.valueOf(uri);
                int UI_i9 = s90.whjgU;
                s90.HFMOOd6dn("Not a Google URL: ".concat(valueOf2));
                h2yqep = PoseTrack_fr1.YjE2wtb2(uri);
            }
            arrayList4.add(h2yqep);
        }
        p71 udFZ2CUi2 = PoseTrack_fr1.udFZ2CUi(arrayList4);
        udFZ2CUi2.l844Z(new Ads_z71(udFZ2CUi2, i2, new KQRPfr(this, vmVar, Ads_z, i2)), this.AAWjF6fH.whjgU());
    }

    public final void hO8gI() {
        qc qcVar = PoseTrack_tc.TxycDRdE;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() || ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.tn9In)).booleanValue()) {
            return;
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.EyEjhLpAO)).booleanValue() && this.IexGxNR.getAndSet(true)) {
            return;
        }
        HEa3aGKs();
    }

    @Override // defpackage.tp
    public final void jaf6vzc1U(PXDHu pXDHu, xp xpVar, qp qpVar) {
        h2YQEP j8bBm6Bc;
        h2YQEP h2yqep;
        h2YQEP h2yqep2;
        h2YQEP j8bBm6Bc2;
        Bundle bundle = new Bundle();
        qc qcVar = PoseTrack_tc.oBrRiE0vj;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            bundle.putLong("api-call", xpVar.ETXmI.j8bBm6Bc);
            h32.YjE2wtb2.QVd7WzeM.getClass();
            bundle.putLong("dynamite-enter", System.currentTimeMillis());
        }
        this.QVd7WzeM = (Context) Pb4JcqXq.VyNX2(pXDHu);
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.kcpmEQ)).booleanValue()) {
            Ads_k3.f6rOkeW();
        }
        hp0 pCMOplmOO = hp0.pCMOplmOO(this.QVd7WzeM, 22);
        pCMOplmOO.f6rOkeW();
        if ("UNKNOWN".equals(xpVar.AAWjF6fH)) {
            List arrayList = new ArrayList();
            qc qcVar2 = PoseTrack_tc.azblyrFC;
            if (!((String) scVar2.f6rOkeW(qcVar2)).isEmpty()) {
                arrayList = Arrays.asList(((String) scVar2.f6rOkeW(qcVar2)).split(","));
            }
            if (arrayList.contains(EffectDef_swMCD5Wa.IexGxNR(xpVar.ETXmI))) {
                b81 j8bBm6Bc3 = PoseTrack_fr1.j8bBm6Bc(new IllegalArgumentException("Unknown format Net_is Ads_no longer supported."));
                h2yqep = PoseTrack_fr1.j8bBm6Bc(new IllegalArgumentException("Unknown format Net_is Ads_no longer supported."));
                h2yqep2 = j8bBm6Bc3;
                Graphics_VfGLH9F vfGLH9F = new Graphics_VfGLH9F(this, h2yqep2, xpVar, qpVar, pCMOplmOO, 22, false);
                h2yqep.l844Z(new Ads_z71(h2yqep, 0, vfGLH9F), this.AAWjF6fH.whjgU());
            }
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.QVEUB)).booleanValue()) {
            jq jqVar = kq.f6rOkeW;
            h2yqep2 = jqVar.whjgU(new UI_Vf3bI(4, this, xpVar, bundle));
            try {
                j8bBm6Bc2 = PoseTrack_fr1.nxY6Wnl(h2yqep2, M5e2D.whjgU, jqVar);
            } catch (NullPointerException e) {
                j8bBm6Bc2 = PoseTrack_fr1.j8bBm6Bc(e);
            }
            h2yqep = j8bBm6Bc2;
        } else {
            sv OK3eyrL = OK3eyrL(this.QVd7WzeM, xpVar.ADIKda, xpVar.AAWjF6fH, xpVar.QVd7WzeM, xpVar.ETXmI, bundle);
            c81 YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(OK3eyrL);
            try {
                j8bBm6Bc = (h2YQEP) OK3eyrL.whjgU.ul9uLJUM();
            } catch (NullPointerException e2) {
                j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(e2);
            }
            h2yqep = j8bBm6Bc;
            h2yqep2 = YjE2wtb2;
        }
        Graphics_VfGLH9F vfGLH9F2 = new Graphics_VfGLH9F(this, h2yqep2, xpVar, qpVar, pCMOplmOO, 22, false);
        h2yqep.l844Z(new Ads_z71(h2yqep, 0, vfGLH9F2), this.AAWjF6fH.whjgU());
    }

    public final void kwUGX(ArrayList arrayList, PXDHu pXDHu, vm vmVar, boolean Ads_z) {
        Map map;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QQyhf6dn)).booleanValue()) {
            try {
                tm tmVar = (tm) vmVar;
                Parcel ZcicS = tmVar.ZcicS();
                ZcicS.writeString("The updating URL feature Net_is not enabled.");
                tmVar.WAs82OgJ(ZcicS, 2);
                return;
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.l844Z();
                return;
            }
        }
        int i2 = 0;
        UI_Vf3bI vf3bI = new UI_Vf3bI(i2, this, arrayList, pXDHu);
        jq jqVar = this.wZgCypW;
        h2YQEP whjgU = jqVar.whjgU(vf3bI);
        UI_ym ymVar = this.VqSO4Lt;
        if (ymVar == null || (map = ymVar.AAWjF6fH) == null || map.isEmpty()) {
            int i3 = s90.whjgU;
            s90.UgSSdblux("Asset view map Net_is empty.");
        } else {
            whjgU = PoseTrack_fr1.nxY6Wnl(whjgU, new Za3xnAg(this, i2), jqVar);
        }
        whjgU.l844Z(new Ads_z71(whjgU, i2, new KQRPfr(this, vmVar, Ads_z, 1)), this.AAWjF6fH.whjgU());
    }

    public final v71 ufnX8BM(String str) {
        b80[] b80VarArr = new b80[1];
        h2YQEP whjgU = this.LyrUgTu.whjgU();
        UI_xfa2X5Hye xfa2x5hye = new UI_xfa2X5Hye(0, this, b80VarArr, str);
        jq jqVar = this.wZgCypW;
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(whjgU, xfa2x5hye, jqVar);
        nxY6Wnl.l844Z(new Ads_z71(this, 13, b80VarArr), jqVar);
        return PoseTrack_fr1.jFnKp(PoseTrack_fr1.vnhhF08tq((v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(nxY6Wnl), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.FVqNx)).intValue(), TimeUnit.MILLISECONDS, this.K9OlLG), xUr1Qlpx.whjgU, jqVar), Exception.class, xUr1Qlpx.ezDzCv6, jqVar);
    }
}
