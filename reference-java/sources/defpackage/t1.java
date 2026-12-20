package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class t1 implements VduczD, INDktqpx, m32 {
    public static final LQRhjGo wZgCypW = new LQRhjGo(0.5f, 0.5f, 0.3f, 0.3f, 0);
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public t1(String str, String str2, Set set) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.ADIKda = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.yzolvGg = CxsnKGZ.whjgU;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.AAWjF6fH = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            Analytics_hLre3N.K9OlLG();
            throw null;
        }
    }

    public static w52 LjzdkTaiR(ry1 ry1Var, h41 h41Var, w52 w52Var, a7 a7Var) {
        g8 VDagiOUD = ry1Var.VDagiOUD();
        ry1Var.QVd7WzeM.whjgU();
        int g3Qmkc9 = ry1Var.AAWjF6fH.g3Qmkc9();
        Object UgSSdblux = VDagiOUD.HFMOOd6dn() ? null : VDagiOUD.UgSSdblux(g3Qmkc9);
        if (!ry1Var.ZvcCxQJ() && !VDagiOUD.HFMOOd6dn()) {
            a7 ul9uLJUM = VDagiOUD.ul9uLJUM(g3Qmkc9, a7Var, false);
            ry1Var.E9Jdjt();
            String str = to0.f6rOkeW;
            ul9uLJUM.getClass();
        }
        for (int i = 0; i < h41Var.size(); i++) {
            w52 w52Var2 = (w52) h41Var.get(i);
            if (u7AVZt5(w52Var2, UgSSdblux, ry1Var.ZvcCxQJ(), ry1Var.wG8XtF(), ry1Var.JYMJURE())) {
                return w52Var2;
            }
        }
        if (h41Var.isEmpty() && w52Var != null && u7AVZt5(w52Var, UgSSdblux, ry1Var.ZvcCxQJ(), ry1Var.wG8XtF(), ry1Var.JYMJURE())) {
            return w52Var;
        }
        return null;
    }

    public static void kYyJL6z(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        pj0 pj0Var = k3Var.f6rOkeW;
        String str2 = k3Var.ul9uLJUM.ADIKda;
        pj0Var.getClass();
        pj0.f6rOkeW(context, str2, bundle, new v01(pj0Var, context, false, 21));
    }

    public static boolean u7AVZt5(w52 w52Var, Object obj, boolean Ads_z, int i, int i2) {
        if (!w52Var.f6rOkeW.equals(obj)) {
            return false;
        }
        int i3 = w52Var.whjgU;
        return Ads_z ? i3 == i && w52Var.ezDzCv6 == i2 : i3 == -1 && w52Var.l844Z == -1;
    }

    public llfS79duH AAWjF6fH(Class cls) {
        return HFMOOd6dn(oOwmwT.f6rOkeW(cls));
    }

    @Override // defpackage.VduczD
    public Object ADIKda(oOwmwT oowmwt) {
        if (((Set) this.ADIKda).contains(oowmwt)) {
            return ((VduczD) this.LyrUgTu).ADIKda(oowmwt);
        }
        MLInfer_w0AmcI.pCMOplmOO(oowmwt, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public boolean ETXmI(String str) {
        str.getClass();
        return ((Boolean) ((DataModel_V5wTnZ) this.ETXmI).getValue()).booleanValue() && str.equals((String) ((DataModel_V5wTnZ) this.ADIKda).getValue());
    }

    @Override // defpackage.VduczD
    public llfS79duH HFMOOd6dn(oOwmwT oowmwt) {
        if (((Set) this.QVd7WzeM).contains(oowmwt)) {
            return ((VduczD) this.LyrUgTu).HFMOOd6dn(oowmwt);
        }
        MLInfer_w0AmcI.pCMOplmOO(oowmwt, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean K9OlLG(sw1 sw1Var, String str, EffectDef_BglaSBzKQ bglaSBzKQ, rh0 rh0Var) {
        kp0 kp0Var;
        hh0 hh0Var = (hh0) ((UI_SfPYoFu) this.ETXmI).QVd7WzeM;
        Ads_cv cvVar = (Ads_cv) this.AAWjF6fH;
        qc qcVar = PoseTrack_tc.kcpmEQ;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            Ads_k3.f6rOkeW();
        }
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        Context context = (Context) this.QVd7WzeM;
        final int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        final int i2 = 1;
        if (UI_d22.pCMOplmOO(context) && sw1Var.efpUr == null) {
            int i3 = s90.whjgU;
            s90.ul9uLJUM("Failed to load the ad because app ID Net_is missing.");
            cvVar.whjgU().execute(new Runnable(this) { // from class: th0
                public final /* synthetic */ t1 AAWjF6fH;

                {
                    this.AAWjF6fH = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i2;
                    t1 t1Var = this.AAWjF6fH;
                    switch (i4) {
                        case 0:
                            ((lh0) ((UI_SfPYoFu) t1Var.ETXmI).ETXmI).Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                            break;
                        default:
                            ((lh0) ((UI_SfPYoFu) t1Var.ETXmI).ETXmI).Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(4, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        if (str == null) {
            int i4 = s90.whjgU;
            s90.ul9uLJUM("Ad unit ID should not be null for NativeAdLoader.");
            cvVar.whjgU().execute(new Runnable(this) { // from class: th0
                public final /* synthetic */ t1 AAWjF6fH;

                {
                    this.AAWjF6fH = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i42 = i;
                    t1 t1Var = this.AAWjF6fH;
                    switch (i42) {
                        case 0:
                            ((lh0) ((UI_SfPYoFu) t1Var.ETXmI).ETXmI).Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                            break;
                        default:
                            ((lh0) ((UI_SfPYoFu) t1Var.ETXmI).ETXmI).Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(4, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        boolean Ads_z = sw1Var.LyrUgTu;
        BitmapEffectRenderer_Merged.A05T2PMh(context, Ads_z);
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue() && Ads_z) {
            ((sb0) cvVar.wDcZsq.ul9uLJUM()).whjgU(true);
        }
        int i5 = ((sh0) bglaSBzKQ).ul9uLJUM;
        h32Var.QVd7WzeM.getClass();
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        Bundle JDp16 = EffectDef_swMCD5Wa.JDp16(new Pair("api-call", valueOf), new Pair("dynamite-enter", valueOf));
        ln0 ln0Var = (ln0) this.ADIKda;
        ln0Var.f6rOkeW = sw1Var;
        ln0Var.rGxYDgGQl = JDp16;
        ln0Var.yzolvGg = i5;
        mn0 f6rOkeW = ln0Var.f6rOkeW();
        hp0 ADIKda = hp0.ADIKda(context, EffectDef_s4NUsDJA4.j8bBm6Bc(f6rOkeW), 8, sw1Var);
        ns nsVar = f6rOkeW.wZgCypW;
        if (nsVar != null) {
            hh0Var.rj2oTU(nsVar);
        }
        Ads_cv cvVar2 = cvVar.whjgU;
        y00 y00Var = new y00();
        y00Var.f6rOkeW = context;
        y00Var.whjgU = f6rOkeW;
        y00 y00Var2 = new y00(y00Var);
        k30 k30Var = new k30();
        k30Var.whjgU(hh0Var, cvVar.whjgU());
        bv bvVar = new bv(cvVar2, new zk(2, (Object) null), new MediaCodec_y40(r2.AAWjF6fH, (int) (objArr4 == true ? 1 : 0), (Object) hh0Var.wZgCypW()), new MLInfer_cn(17, objArr3 == true ? 1 : 0), new l30(k30Var), y00Var2, new zk(7), null, null);
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            kp0Var = (kp0) bvVar.l844Z.ul9uLJUM();
            kp0Var.ADIKda(8);
            kp0Var.ezDzCv6(sw1Var.kYyJL6z);
            kp0Var.ul9uLJUM(sw1Var.O6GpiiET);
        } else {
            kp0Var = null;
        }
        ((wn0) cvVar.w1oFEcp8.ul9uLJUM()).f6rOkeW(1);
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) cvVar.ul9uLJUM.ul9uLJUM();
        xz xzVar = (xz) bvVar.K9OlLG.ul9uLJUM();
        vo0 ezDzCv6 = xzVar.ezDzCv6(xzVar.whjgU());
        ez ezVar = new ez(jqVar, scheduledExecutorService, ezDzCv6);
        this.LyrUgTu = ezVar;
        ezDzCv6.l844Z(new Ads_z71((Object) ezDzCv6, (int) (objArr == true ? 1 : 0), (Object) new Analytics_xm(ezVar, new Graphics_VfGLH9F(this, (z30) rh0Var, kp0Var, ADIKda, bvVar, 14, false), objArr2 == true ? 1 : 0, 21)), jqVar);
        return true;
    }

    @Override // defpackage.o32
    /* renamed from: LyrUgTu, reason: merged with bridge method [inline-methods] */
    public Net_bTOPMZH ul9uLJUM() {
        Application application = (Application) ((o32) this.ADIKda).ul9uLJUM();
        gl glVar = (gl) ((l32) this.AAWjF6fH).ul9uLJUM();
        Handler handler = yy.f6rOkeW;
        PoseTrack_WFQv2VwP.wG8XtF(handler);
        oTeQW oteqw = yy.whjgU;
        PoseTrack_WFQv2VwP.wG8XtF(oteqw);
        return new Net_bTOPMZH(application, glVar, handler, (Executor) oteqw, (m90) ((o32) this.QVd7WzeM).ul9uLJUM(), ((QMPlca) ((o32) this.ETXmI)).ul9uLJUM(), (p7) ((UI_kt) this.yzolvGg).ul9uLJUM(), (ce280h) ((o32) this.LyrUgTu).ul9uLJUM());
    }

    public void O6GpiiET(g8 g8Var) {
        h41 h41Var;
        WorkMgr_w0 w0Var = new WorkMgr_w0(4, 24);
        if (((h41) this.AAWjF6fH).isEmpty()) {
            v1apS(w0Var, (w52) this.yzolvGg, g8Var);
            if (!Objects.equals((w52) this.LyrUgTu, (w52) this.yzolvGg)) {
                v1apS(w0Var, (w52) this.LyrUgTu, g8Var);
            }
            if (!Objects.equals((w52) this.ETXmI, (w52) this.yzolvGg) && !Objects.equals((w52) this.ETXmI, (w52) this.LyrUgTu)) {
                v1apS(w0Var, (w52) this.ETXmI, g8Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((h41) this.AAWjF6fH).size();
                h41Var = (h41) this.AAWjF6fH;
                if (i >= size) {
                    break;
                }
                v1apS(w0Var, (w52) h41Var.get(i), g8Var);
                i++;
            }
            if (!h41Var.contains((w52) this.ETXmI)) {
                v1apS(w0Var, (w52) this.ETXmI, g8Var);
            }
        }
        this.QVd7WzeM = w0Var.NypfFTf(true);
    }

    public WGVkoH QVd7WzeM() {
        return (WGVkoH) ((DataModel_V5wTnZ) this.AAWjF6fH).getValue();
    }

    @Override // defpackage.VduczD
    public LBGuNyY UgSSdblux(oOwmwT oowmwt) {
        if (((Set) this.yzolvGg).contains(oowmwt)) {
            return ((VduczD) this.LyrUgTu).UgSSdblux(oowmwt);
        }
        MLInfer_w0AmcI.pCMOplmOO(oowmwt, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    public t1 VqSO4Lt(qo0 qo0Var) {
        return qLct9R1Ik(new th(13, qo0Var));
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        Object ezDzCv6 = ((VEpzW) this.ADIKda).ezDzCv6();
        int i = 18;
        VEpzW vEpzW = new VEpzW(new Ads_rg0(i, (N8df0) this.AAWjF6fH));
        Object ezDzCv62 = ((VEpzW) this.QVd7WzeM).ezDzCv6();
        return new iI3NQF0NA((l9r0jK) ezDzCv6, vEpzW, (nhEnV) ezDzCv62, new VEpzW(new Ads_rg0(i, (VEpzW) this.ETXmI)), (SKWcI1I) ((VEpzW) this.yzolvGg).ezDzCv6(), (NmlOR8) ((VEpzW) this.LyrUgTu).ezDzCv6());
    }

    @Override // defpackage.VduczD
    public Object f6rOkeW(Class cls) {
        if (!((Set) this.ADIKda).contains(oOwmwT.f6rOkeW(cls))) {
            MLInfer_w0AmcI.pCMOplmOO(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object f6rOkeW = ((VduczD) this.LyrUgTu).f6rOkeW(cls);
        if (!cls.equals(KwIWI2dbU.class)) {
            return f6rOkeW;
        }
        return new Pd4XuP9e();
    }

    @Override // defpackage.VduczD
    public LBGuNyY l844Z(Class cls) {
        return pCMOplmOO(oOwmwT.f6rOkeW(cls));
    }

    @Override // defpackage.VduczD
    public LBGuNyY pCMOplmOO(oOwmwT oowmwt) {
        if (((Set) this.AAWjF6fH).contains(oowmwt)) {
            return ((VduczD) this.LyrUgTu).pCMOplmOO(oowmwt);
        }
        MLInfer_w0AmcI.pCMOplmOO(oowmwt, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    public t1 qLct9R1Ik(o71 o71Var) {
        yo0 yo0Var = (yo0) this.LyrUgTu;
        jq jqVar = yo0Var.f6rOkeW;
        return new t1(yo0Var, this.ADIKda, (String) this.AAWjF6fH, (h2YQEP) this.QVd7WzeM, (List) this.ETXmI, (h2YQEP) PoseTrack_fr1.nxY6Wnl((h2YQEP) this.yzolvGg, o71Var, jqVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vo0 rGxYDgGQl() {
        yo0 yo0Var = (yo0) this.LyrUgTu;
        Object obj = this.ADIKda;
        String str = (String) this.AAWjF6fH;
        if (str == null) {
            yo0Var.getClass();
            str = ((wo0) obj).ADIKda;
        }
        vo0 vo0Var = new vo0(obj, str, (h2YQEP) this.yzolvGg);
        yo0Var.ezDzCv6.jjkMY231E(new UI_kt(11, vo0Var));
        h2YQEP h2yqep = (h2YQEP) this.QVd7WzeM;
        UI_qs qsVar = new UI_qs(this, 22, vo0Var);
        jq jqVar = kq.pCMOplmOO;
        h2yqep.l844Z(qsVar, jqVar);
        vo0Var.l844Z(new Ads_z71((Object) vo0Var, (int) (0 == true ? 1 : 0), (Object) new WorkMgr_kKz4q((Object) this, (Object) vo0Var, false, 24)), jqVar);
        return vo0Var;
    }

    public t1 rj2oTU(long j) {
        yo0 yo0Var = (yo0) this.LyrUgTu;
        ScheduledExecutorService scheduledExecutorService = yo0Var.whjgU;
        return new t1(yo0Var, this.ADIKda, (String) this.AAWjF6fH, (h2YQEP) this.QVd7WzeM, (List) this.ETXmI, PoseTrack_fr1.DeqBrqJkz((h2YQEP) this.yzolvGg, j, TimeUnit.SECONDS, scheduledExecutorService));
    }

    public void v1apS(WorkMgr_w0 w0Var, w52 w52Var, g8 g8Var) {
        if (w52Var == null) {
            return;
        }
        if (g8Var.l844Z(w52Var.f6rOkeW) != -1) {
            w0Var.Nz1TwXGk(w52Var, g8Var);
            return;
        }
        g8 g8Var2 = (g8) ((r51) this.QVd7WzeM).get(w52Var);
        if (g8Var2 != null) {
            w0Var.Nz1TwXGk(w52Var, g8Var2);
        }
    }

    public String wZgCypW() {
        String str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aAWX8Fpzo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", (Long) this.ADIKda);
            jSONObject.put("eventCategory", (String) this.AAWjF6fH);
            jSONObject.putOpt("event", (String) this.QVd7WzeM);
            jSONObject.putOpt("errorCode", (Integer) this.ETXmI);
            jSONObject.putOpt("rewardType", (String) this.yzolvGg);
            jSONObject.putOpt("rewardAmount", (Integer) this.LyrUgTu);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Could not convert parameters to JSON.");
        }
        String jSONObject2 = jSONObject.toString();
        int length = String.valueOf(str).length();
        return x81uH1X.wZgCypW(new StringBuilder(String.valueOf(jSONObject2).length() + length + 14 + 2), str, "(\"h5adsEvent\",", jSONObject2, ");");
    }

    @Override // defpackage.VduczD
    public Set whjgU(oOwmwT oowmwt) {
        if (((Set) this.ETXmI).contains(oowmwt)) {
            return ((VduczD) this.LyrUgTu).whjgU(oowmwt);
        }
        MLInfer_w0AmcI.pCMOplmOO(oowmwt, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    public void yzolvGg(String str) {
        gmEdy1 gmedy1 = (gmEdy1) this.QVd7WzeM;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.QVd7WzeM = null;
        ((DataModel_V5wTnZ) this.ADIKda).setValue(str);
        ((DataModel_V5wTnZ) this.AAWjF6fH).setValue(QN0A0bX.f6rOkeW);
        ((DataModel_V5wTnZ) this.ETXmI).setValue(Boolean.FALSE);
    }

    public /* synthetic */ t1(String str) {
        this.AAWjF6fH = str;
    }

    public t1(yo0 yo0Var, Object obj, String str, h2YQEP h2yqep, List list, h2YQEP h2yqep2) {
        Objects.requireNonNull(yo0Var);
        this.LyrUgTu = yo0Var;
        this.ADIKda = obj;
        this.AAWjF6fH = str;
        this.QVd7WzeM = h2yqep;
        this.ETXmI = list;
        this.yzolvGg = h2yqep2;
    }

    public /* synthetic */ t1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
        this.LyrUgTu = obj6;
    }
}
