package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileWriter;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Analytics_xm implements xN5HsWy5r, b5dEjDG7, aeJj2uU, Ko0TMs, INDktqpx, r0, cIa0MIvb, dPByL, tg1, y71, t00, je0, hm0 {
    public static tp ETXmI;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    public Analytics_xm(utsFAYc utsfayc) {
        this.ADIKda = 6;
        utsfayc.getClass();
        int whjgU = utsfayc.whjgU();
        int f6rOkeW = utsfayc.f6rOkeW();
        int[] iArr = utsfayc.whjgU;
        int[] iArr2 = new int[whjgU];
        for (int i = 0; i < f6rOkeW; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[(i * 3) + i2];
                iArr2[i3] = iArr2[i3] + 2;
            }
        }
        this.AAWjF6fH = new int[whjgU + 1];
        int i4 = 0;
        while (i4 < whjgU) {
            int[] iArr3 = (int[]) this.AAWjF6fH;
            int i5 = i4 + 1;
            iArr3[i5] = iArr3[i4] + iArr2[i4];
            i4 = i5;
        }
        int[] iArr4 = new int[whjgU];
        this.QVd7WzeM = new int[((int[]) this.AAWjF6fH)[whjgU]];
        for (int i6 = 0; i6 < f6rOkeW; i6++) {
            int i7 = i6 * 3;
            int Ads_i8 = iArr[i7];
            int UI_i9 = iArr[i7 + 1];
            int i10 = iArr[i7 + 2];
            int[] iArr5 = (int[]) this.QVd7WzeM;
            int[] iArr6 = (int[]) this.AAWjF6fH;
            int i11 = iArr6[Ads_i8];
            int i12 = iArr4[Ads_i8];
            iArr4[Ads_i8] = i12 + 1;
            iArr5[i11 + i12] = UI_i9;
            int i13 = iArr6[Ads_i8];
            int i14 = iArr4[Ads_i8];
            iArr4[Ads_i8] = i14 + 1;
            iArr5[i13 + i14] = i10;
            int i15 = iArr6[UI_i9];
            int i16 = iArr4[UI_i9];
            iArr4[UI_i9] = i16 + 1;
            iArr5[i15 + i16] = Ads_i8;
            int i17 = iArr6[UI_i9];
            int i18 = iArr4[UI_i9];
            iArr4[UI_i9] = i18 + 1;
            iArr5[i17 + i18] = i10;
            int i19 = iArr6[i10];
            int i20 = iArr4[i10];
            iArr4[i10] = i20 + 1;
            iArr5[i19 + i20] = Ads_i8;
            int DataModel_i21 = iArr6[i10];
            int i22 = iArr4[i10];
            iArr4[i10] = i22 + 1;
            iArr5[DataModel_i21 + i22] = UI_i9;
        }
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        FileWriter fileWriter;
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.QVd7WzeM;
        JSONObject jSONObject = (JSONObject) ((ExecutorService) ((oTeQW) ((UI_un0) this.AAWjF6fH).ETXmI).AAWjF6fH).submit(new WorkMgr_qeJE77ACV(6, this)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            gUgBW1mY gugbw1my = (gUgBW1mY) ujaf4f.ETXmI;
            gugbw1my.getClass();
            y8Gazsl whjgU = (jSONObject.getInt("settings_version") != 3 ? new as1(19) : new PoseTrack_SidGeT8(9)).whjgU((QU1NFV) gugbw1my.AAWjF6fH, jSONObject);
            GLRender_qv0 qv0Var = (GLRender_qv0) ujaf4f.LyrUgTu;
            long j = whjgU.ezDzCv6;
            qv0Var.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) qv0Var.ADIKda);
            } catch (Exception unused) {
                fileWriter = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                EffectDef_wUzRf.qLct9R1Ik(fileWriter2);
                throw th;
            }
            EffectDef_wUzRf.qLct9R1Ik(fileWriter);
            jSONObject.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            String str = ((zMijNvmXN) ujaf4f.QVd7WzeM).UgSSdblux;
            SharedPreferences.Editor edit = ((Context) ujaf4f.AAWjF6fH).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit.putString("existing_instance_identifier", str);
            edit.apply();
            ((AtomicReference) ujaf4f.VqSO4Lt).set(whjgU);
            ((pvwaZB) ((AtomicReference) ujaf4f.qLct9R1Ik).get()).ezDzCv6(whjgU);
        }
        return PoseTrack_RG1xsfDXV.wZgCypW(null);
    }

    @Override // defpackage.cIa0MIvb
    public void ADIKda() {
        Billing_xl.HFMOOd6dn("BillingClient", "Reconnection attempt failed.");
        try {
            ((mz1) this.AAWjF6fH).f6rOkeW(Billing_l20.AAWjF6fH);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.QVd7WzeM;
        if (rcvrrkq.wG8XtF != null) {
            Net_uc ucVar = new Net_uc(6, this);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ucVar.run();
            } else {
                rcvrrkq.l844Z.post(ucVar);
            }
        }
    }

    public void BeCsUfuE(lt1 lt1Var, nu1 nu1Var) {
        try {
            ev1 qLct9R1Ik = gv1.qLct9R1Ik();
            qLct9R1Ik.ezDzCv6(nu1Var);
            qLct9R1Ik.whjgU();
            gv1.rGxYDgGQl((gv1) qLct9R1Ik.AAWjF6fH, lt1Var);
            ((GLRender_NOXDWhz) this.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    @Override // defpackage.hm0
    public Object ETXmI() {
        x00 x00Var;
        synchronized (this) {
            x00Var = (x00) this.QVd7WzeM;
        }
        return x00Var;
    }

    public Map HFMOOd6dn() {
        return (Map) this.QVd7WzeM;
    }

    public void IexGxNR(ft1 ft1Var, nu1 nu1Var) {
        if (ft1Var == null) {
            return;
        }
        try {
            ev1 qLct9R1Ik = gv1.qLct9R1Ik();
            qLct9R1Ik.ezDzCv6(nu1Var);
            qLct9R1Ik.whjgU();
            gv1.rj2oTU((gv1) qLct9R1Ik.AAWjF6fH, ft1Var);
            ((GLRender_NOXDWhz) this.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public void JDp16(ft1 ft1Var, int i, long j, boolean Ads_z) {
        try {
            mu1 mu1Var = (mu1) ((nu1) this.AAWjF6fH).ETXmI();
            mu1Var.whjgU();
            nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
            this.AAWjF6fH = (nu1) mu1Var.f6rOkeW();
            ct1 ct1Var = (ct1) ft1Var.ETXmI();
            wu1 wu1Var = (wu1) ft1Var.O6GpiiET().ETXmI();
            wu1Var.whjgU();
            dv1.VqSO4Lt((dv1) wu1Var.AAWjF6fH, Ads_z);
            ct1Var.whjgU();
            ft1.K9OlLG((ft1) ct1Var.AAWjF6fH, (dv1) wu1Var.f6rOkeW());
            ft1 ft1Var2 = (ft1) ct1Var.f6rOkeW();
            nu1 nu1Var = (nu1) this.AAWjF6fH;
            if (j != 0) {
                mu1 mu1Var2 = (mu1) nu1Var.ETXmI();
                mu1Var2.l844Z(j);
                nu1Var = (nu1) mu1Var2.f6rOkeW();
            }
            IexGxNR(ft1Var2, nu1Var);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public Enum K9OlLG(Object obj) {
        Enum r1 = (Enum) ((Map) this.QVd7WzeM).get(obj);
        if (r1 != null) {
            return r1;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public ur1 LjzdkTaiR() {
        return new ur1((List) this.AAWjF6fH, (List) this.QVd7WzeM);
    }

    public void LyrUgTu(ft1 ft1Var) {
        try {
            IexGxNR(ft1Var, (nu1) this.AAWjF6fH);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public void Nz1TwXGk(wv1 wv1Var) {
        try {
            GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) this.QVd7WzeM;
            ev1 qLct9R1Ik = gv1.qLct9R1Ik();
            qLct9R1Ik.ezDzCv6((nu1) this.AAWjF6fH);
            qLct9R1Ik.whjgU();
            gv1.K9OlLG((gv1) qLct9R1Ik.AAWjF6fH, wv1Var);
            nOXDWhz.LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public void O6GpiiET(tr1 tr1Var) {
        ((List) this.QVd7WzeM).add(tr1Var);
    }

    public void QVd7WzeM(tWQNJN twqnjn, int i) {
        twqnjn.getClass();
        ((cFE5auiGH) this.QVd7WzeM).f6rOkeW(new UI_ns5W4r((WorkMgr_QuMH90fp) this.AAWjF6fH, twqnjn, false, i));
    }

    public List UgSSdblux() {
        return (List) this.AAWjF6fH;
    }

    @Override // defpackage.hm0
    public /* bridge */ /* synthetic */ h2YQEP VqSO4Lt(MediaCodec_y40 y40Var, gm0 gm0Var) {
        return wZgCypW(y40Var, gm0Var, null);
    }

    public d32 YjE2wtb2() {
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.vTfV1sc9)).booleanValue();
        d32 d32Var = d32.ADIKda;
        if (!booleanValue) {
            nccOKIk2y();
            return d32Var;
        }
        da0 da0Var = (da0) this.QVd7WzeM;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.AAWjF6fH;
        ja0 ja0Var = da0Var.f6rOkeW;
        ja0Var.getClass();
        if (concurrentHashMap.isEmpty()) {
            int i = s90.whjgU;
            s90.ezDzCv6("Empty paramMap.");
            return d32Var;
        }
        String whjgU = ja0Var.UgSSdblux.whjgU(concurrentHashMap);
        s90.f6rOkeW(whjgU);
        return ja0Var.ul9uLJUM.f6rOkeW(whjgU, null);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        ((Graphics_VfGLH9F) this.AAWjF6fH).efpUr(th);
        ez ezVar = (ez) this.QVd7WzeM;
        ezVar.getClass();
        kq.UgSSdblux.execute(new Net_uc(24, ezVar));
    }

    @Override // defpackage.INDktqpx
    public /* bridge */ /* synthetic */ Object ezDzCv6() {
        VEpzW vEpzW = (VEpzW) this.QVd7WzeM;
        return new NmlOR8((l9r0jK) ((VEpzW) this.AAWjF6fH).ezDzCv6(), (oJID90Wrz) vEpzW.ezDzCv6());
    }

    @Override // defpackage.je0
    public Object f6rOkeW() {
        vQk05GH vqk05gh = (vQk05GH) this.AAWjF6fH;
        int i = vqk05gh.AAWjF6fH;
        int i2 = vqk05gh.QVd7WzeM;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        String sb2 = sb.toString();
        String str = "Google";
        if (TextUtils.isEmpty("Google")) {
            Analytics_hLre3N.wZgCypW("Name Net_is null or empty");
            return null;
        }
        if (!TextUtils.isEmpty(sb2)) {
            return new UI_ur0(new MediaCodec_y40(str, 25, sb2), (WebView) this.QVd7WzeM);
        }
        Analytics_hLre3N.wZgCypW("Version Net_is null or empty");
        return null;
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 4:
                Context context = (Context) ((UGWua6aB9) this.AAWjF6fH).ADIKda;
                URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) ((J64n9) this.QVd7WzeM).get();
                context.getClass();
                uRTwCe9Pt.getClass();
                return Timeline_t78RT.ETXmI(DepthMeshTextureRenderer.udFZ2CUi, new UI_ld9AgrP2i(12, new KdoVZ(17)), EffectDef_VVuLd.whjgU(uRTwCe9Pt), new Analytics_XYyjqFp(context, 0));
            default:
                Graphics_gYOzq72AO gyozq72ao = new Graphics_gYOzq72AO(15);
                PoseTrack_SidGeT8 sidGeT8 = new PoseTrack_SidGeT8(14);
                Object obj = ((fEPHY8l) this.AAWjF6fH).get();
                fEPHY8l fephy8l = (fEPHY8l) this.QVd7WzeM;
                return new pcD6QGD1(gyozq72ao, sidGeT8, QjdIAv8m.UgSSdblux, (Sn5cbb) obj, fephy8l);
        }
    }

    public void j8bBm6Bc(sv1 sv1Var) {
        try {
            ev1 qLct9R1Ik = gv1.qLct9R1Ik();
            qLct9R1Ik.ezDzCv6((nu1) this.AAWjF6fH);
            fu1 K9OlLG = ju1.K9OlLG();
            K9OlLG.whjgU();
            ju1.rj2oTU((ju1) K9OlLG.AAWjF6fH);
            K9OlLG.whjgU();
            ju1.O6GpiiET((ju1) K9OlLG.AAWjF6fH, 2);
            K9OlLG.whjgU();
            ju1.rGxYDgGQl((ju1) K9OlLG.AAWjF6fH, sv1Var);
            qLct9R1Ik.whjgU();
            gv1.v1apS((gv1) qLct9R1Ik.AAWjF6fH, (ju1) K9OlLG.f6rOkeW());
            ((GLRender_NOXDWhz) this.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public void kYyJL6z(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ((ConcurrentHashMap) this.AAWjF6fH).put(str, str2);
    }

    @Override // defpackage.cIa0MIvb
    public void l844Z(BemFWjc bemFWjc) {
        Billing_xl.HFMOOd6dn("BillingClient", "Reconnection finished with result: " + bemFWjc.f6rOkeW);
        try {
            ((mz1) this.AAWjF6fH).f6rOkeW(bemFWjc);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.QVd7WzeM;
        if (rcvrrkq.wG8XtF != null) {
            Graphics_d10 d10Var = new Graphics_d10(this, 24, bemFWjc);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                d10Var.run();
            } else {
                rcvrrkq.l844Z.post(d10Var);
            }
        }
    }

    public void lfEweIeJ(BemFWjc bemFWjc, long j) {
        try {
            fu1 K9OlLG = ju1.K9OlLG();
            K9OlLG.whjgU();
            ju1.O6GpiiET((ju1) K9OlLG.AAWjF6fH, 4);
            vt1 vt1Var = vt1.IN_APP_BILLING_RESULT_UPDATE_ACTION;
            K9OlLG.whjgU();
            ju1.VqSO4Lt((ju1) K9OlLG.AAWjF6fH, vt1Var);
            if (bemFWjc != null) {
                mt1 VqSO4Lt = qt1.VqSO4Lt();
                int i = bemFWjc.f6rOkeW;
                VqSO4Lt.whjgU();
                qt1.K9OlLG((qt1) VqSO4Lt.AAWjF6fH, i);
                String str = bemFWjc.ezDzCv6;
                VqSO4Lt.whjgU();
                qt1.rj2oTU((qt1) VqSO4Lt.AAWjF6fH, str);
                K9OlLG.whjgU();
                ju1.qLct9R1Ik((ju1) K9OlLG.AAWjF6fH, (qt1) VqSO4Lt.f6rOkeW());
            }
            ev1 qLct9R1Ik = gv1.qLct9R1Ik();
            nu1 nu1Var = (nu1) this.AAWjF6fH;
            if (j != 0) {
                mu1 mu1Var = (mu1) nu1Var.ETXmI();
                mu1Var.l844Z(j);
                nu1Var = (nu1) mu1Var.f6rOkeW();
            }
            qLct9R1Ik.ezDzCv6(nu1Var);
            qLct9R1Ik.whjgU();
            gv1.v1apS((gv1) qLct9R1Ik.AAWjF6fH, (ju1) K9OlLG.f6rOkeW());
            ((GLRender_NOXDWhz) this.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public void nccOKIk2y() {
        ((da0) this.QVd7WzeM).whjgU.execute(new ca0(this, 1));
    }

    public void pCMOplmOO(tWQNJN twqnjn, UI_un0 un0Var) {
        ((cFE5auiGH) this.QVd7WzeM).f6rOkeW(new WorkMgr_Kbtp3P((WorkMgr_QuMH90fp) this.AAWjF6fH, twqnjn, un0Var));
    }

    public void qLct9R1Ik(Cvjyfc8Hy cvjyfc8Hy) {
        tp tpVar;
        Pb4JcqXq pb4JcqXq;
        tp tpVar2;
        sw1 VqSO4Lt;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = (Context) this.AAWjF6fH;
        synchronized (Analytics_xm.class) {
            try {
                if (ETXmI == null) {
                    t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
                    Ads_nj njVar = new Ads_nj();
                    t1Var.getClass();
                    ETXmI = (tp) new Ads_GJpHJBCI(t1Var, context, njVar).ul9uLJUM(context, false);
                }
                tpVar = ETXmI;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tpVar == null) {
            cvjyfc8Hy.f6rOkeW("Internal Error, query info generator Net_is null.");
            return;
        }
        Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(context);
        nc0 nc0Var = (nc0) this.QVd7WzeM;
        if (nc0Var == null) {
            pb4JcqXq = pb4JcqXq2;
            tpVar2 = tpVar;
            VqSO4Lt = new sw1(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, currentTimeMillis, 0L, -1);
        } else {
            pb4JcqXq = pb4JcqXq2;
            tpVar2 = tpVar;
            nc0Var.yzolvGg = currentTimeMillis;
            VqSO4Lt = as1.VqSO4Lt(context, nc0Var);
        }
        try {
            tpVar2.jaf6vzc1U(pb4JcqXq, new xp(null, "BANNER", null, VqSO4Lt), new Ads_wm(this, cvjyfc8Hy));
        } catch (RemoteException unused) {
            cvjyfc8Hy.f6rOkeW("Internal Error.");
        }
    }

    public void rDKpR1() {
        ((da0) this.QVd7WzeM).whjgU.execute(new ca0(this, 0));
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        List list = ((cz) obj).f6rOkeW;
        Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) this.AAWjF6fH;
        ez ezVar = (ez) this.QVd7WzeM;
        Executor executor = ezVar.f6rOkeW;
        int i = 0;
        if (list == null || list.isEmpty()) {
            executor.execute(new dz(vfGLH9F, i));
            return;
        }
        h2YQEP h2yqep = c81.AAWjF6fH;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h2yqep = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.HyZdy(h2yqep, Throwable.class, new th(3, vfGLH9F), executor), new UI_xfa2X5Hye(1, ezVar, vfGLH9F, (h2YQEP) it.next()), executor);
        }
        h2yqep.l844Z(new Ads_z71(h2yqep, i, new MediaCodec_y40(ezVar, vfGLH9F)), executor);
    }

    public void rj2oTU(zm0 zm0Var) {
        kYyJL6z("aai", zm0Var.LjzdkTaiR);
        kYyJL6z("request_id", zm0Var.IlzY9q);
        kYyJL6z("ad_format", zm0.f6rOkeW(zm0Var.whjgU));
    }

    public String toString() {
        switch (this.ADIKda) {
            case 8:
                StringBuilder sb = new StringBuilder();
                String str = (String) this.AAWjF6fH;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    int i3 = i2 + 1;
                    sb.append(str.charAt(i));
                    if (((Set) this.QVd7WzeM).contains(Integer.valueOf(i2))) {
                        sb.append(':');
                    }
                    i++;
                    i2 = i3;
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u7AVZt5(ft1 ft1Var, int i, long j) {
        try {
            mu1 mu1Var = (mu1) ((nu1) this.AAWjF6fH).ETXmI();
            mu1Var.whjgU();
            nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
            nu1 nu1Var = (nu1) mu1Var.f6rOkeW();
            this.AAWjF6fH = nu1Var;
            if (j != 0) {
                mu1 mu1Var2 = (mu1) nu1Var.ETXmI();
                mu1Var2.l844Z(j);
                nu1Var = (nu1) mu1Var2.f6rOkeW();
            }
            IexGxNR(ft1Var, nu1Var);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    @Override // defpackage.r0
    public void ul9uLJUM(s0 s0Var) {
        String str = (String) this.AAWjF6fH;
        String obj = s0Var.toString();
        String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(obj).length()), "Failed to load URL: ", str, "\n", obj);
        int i = s90.whjgU;
        s90.HFMOOd6dn(wZgCypW);
        ((ba) this.QVd7WzeM).f6rOkeW(null);
    }

    public Object v1apS(qg1 qg1Var) {
        Object obj = ((Map) this.AAWjF6fH).get(qg1Var);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(Integer.toString(qg1Var.ADIKda)));
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            String canonicalName = ((Ads_ek) this.QVd7WzeM).ADIKda.getClass().getCanonicalName();
            int i = kyvkgun.AAWjF6fH;
            String str = (String) kyvkgun.QVd7WzeM;
            String str2 = (String) kyvkgun.ETXmI;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(i).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to load mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            s90.ezDzCv6(sb.toString());
            uj ujVar = (uj) this.AAWjF6fH;
            ujVar.aAVitH(kyvkgun.UgSSdblux());
            ujVar.LhNpRwR(i, str);
            ujVar.JYycKj(i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void wG8XtF(ft1 ft1Var, long j, boolean Ads_z) {
        try {
            ct1 ct1Var = (ct1) ft1Var.ETXmI();
            wu1 wu1Var = (wu1) ft1Var.O6GpiiET().ETXmI();
            wu1Var.whjgU();
            dv1.VqSO4Lt((dv1) wu1Var.AAWjF6fH, Ads_z);
            ct1Var.whjgU();
            ft1.K9OlLG((ft1) ct1Var.AAWjF6fH, (dv1) wu1Var.f6rOkeW());
            ft1 ft1Var2 = (ft1) ct1Var.f6rOkeW();
            nu1 nu1Var = (nu1) this.AAWjF6fH;
            if (j != 0) {
                mu1 mu1Var = (mu1) nu1Var.ETXmI();
                mu1Var.l844Z(j);
                nu1Var = (nu1) mu1Var.f6rOkeW();
            }
            IexGxNR(ft1Var2, nu1Var);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingLogger");
        }
    }

    public synchronized h2YQEP wZgCypW(MediaCodec_y40 y40Var, gm0 gm0Var, x00 x00Var) {
        pn pnVar;
        this.QVd7WzeM = x00Var;
        if (x00Var == null || (pnVar = (pn) y40Var.AAWjF6fH) == null) {
            return ((zk) this.AAWjF6fH).ul9uLJUM(y40Var, gm0Var, x00Var);
        }
        xz f6rOkeW = x00Var.f6rOkeW();
        return f6rOkeW.ezDzCv6(f6rOkeW.f6rOkeW(PoseTrack_fr1.YjE2wtb2(pnVar)));
    }

    @Override // defpackage.b5dEjDG7
    public void whjgU(kXRO8 kxro8, int i) {
        int[] iArr = (int[]) this.QVd7WzeM;
        try {
            kxro8.read((byte[]) this.AAWjF6fH, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            kxro8.close();
        }
    }

    public void yzolvGg(tr1 tr1Var) {
        ((List) this.AAWjF6fH).add(tr1Var);
    }

    @Override // defpackage.tg1
    /* renamed from: f6rOkeW */
    public /* synthetic */ th1 mo0f6rOkeW() {
        AtomicInteger atomicInteger = rs.YjE2wtb2;
        th1 mo0f6rOkeW = ((tg1) this.AAWjF6fH).mo0f6rOkeW();
        byte[] bArr = (byte[]) this.QVd7WzeM;
        return new ls(new zd1(bArr), bArr.length, mo0f6rOkeW);
    }

    public /* synthetic */ Analytics_xm(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }

    public Analytics_xm(zk zkVar) {
        this.ADIKda = 25;
        this.AAWjF6fH = zkVar;
    }

    public Analytics_xm(int i) {
        this.ADIKda = i;
        switch (i) {
            case 7:
                this.AAWjF6fH = new J0ipPBO();
                this.QVd7WzeM = new J0ipPBO();
                break;
            case 16:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.AAWjF6fH = byteArrayOutputStream;
                this.QVd7WzeM = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public Analytics_xm(int i, int i2) {
        List arrayList;
        Object arrayList2;
        this.ADIKda = 29;
        if (i == 0) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(i);
        }
        this.AAWjF6fH = arrayList;
        if (i2 == 0) {
            arrayList2 = Collections.EMPTY_LIST;
        } else {
            arrayList2 = new ArrayList(i2);
        }
        this.QVd7WzeM = arrayList2;
    }

    public Analytics_xm(Context context, nu1 nu1Var) {
        this.ADIKda = 22;
        GLRender_NOXDWhz nOXDWhz = new GLRender_NOXDWhz();
        try {
            HJNK3PWbq.whjgU(context);
            nOXDWhz.AAWjF6fH = HJNK3PWbq.f6rOkeW().ezDzCv6(XPtua.l844Z).f6rOkeW("PLAY_BILLING_LIBRARY", new kXHpHa("proto"), new un(16));
        } catch (Throwable unused) {
            nOXDWhz.ADIKda = true;
        }
        this.QVd7WzeM = nOXDWhz;
        this.AAWjF6fH = nu1Var;
    }

    public Analytics_xm(ld ldVar, String str, ba baVar) {
        this.ADIKda = 17;
        this.AAWjF6fH = str;
        this.QVd7WzeM = baVar;
    }

    public Analytics_xm(da0 da0Var) {
        this.ADIKda = 23;
        this.QVd7WzeM = da0Var;
        this.AAWjF6fH = new ConcurrentHashMap();
    }

    public Analytics_xm(l51 l51Var, int[] iArr) {
        this.ADIKda = 27;
        this.AAWjF6fH = h41.O6GpiiET(l51Var);
        this.QVd7WzeM = iArr;
    }

    public Analytics_xm(Context context) {
        this.ADIKda = 3;
        this.AAWjF6fH = context;
        this.QVd7WzeM = null;
    }

    public Analytics_xm(List list, Map map) {
        this.ADIKda = 5;
        list.getClass();
        map.getClass();
        this.AAWjF6fH = list;
        this.QVd7WzeM = map;
    }

    public Analytics_xm(WorkMgr_QuMH90fp quMH90fp, cFE5auiGH cfe5auigh) {
        this.ADIKda = 13;
        quMH90fp.getClass();
        cfe5auigh.getClass();
        this.AAWjF6fH = quMH90fp;
        this.QVd7WzeM = cfe5auigh;
    }

    public /* synthetic */ Analytics_xm(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
