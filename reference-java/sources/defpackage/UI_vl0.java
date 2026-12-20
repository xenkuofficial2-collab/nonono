package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class UI_vl0 {
    public final b30 AAWjF6fH;
    public final lp0 ADIKda;
    public vo0 ETXmI;
    public dd HFMOOd6dn;
    public Ads_q90 LyrUgTu;
    public final ln0 QVd7WzeM;
    public final FrameLayout UgSSdblux;
    public final Ads_cv ezDzCv6;
    public final Context f6rOkeW;
    public final jh0 l844Z;
    public final m20 pCMOplmOO;
    public final hh0 ul9uLJUM;
    public rh0 wZgCypW;
    public final Executor whjgU;
    public boolean yzolvGg;

    public UI_vl0(Context context, Executor executor, c12 c12Var, Ads_cv cvVar, hh0 hh0Var, jh0 jh0Var, ln0 ln0Var, b30 b30Var) {
        this.f6rOkeW = context;
        this.whjgU = executor;
        this.ezDzCv6 = cvVar;
        this.ul9uLJUM = hh0Var;
        this.l844Z = jh0Var;
        this.QVd7WzeM = ln0Var;
        this.pCMOplmOO = new m20((ScheduledExecutorService) cvVar.ul9uLJUM.ul9uLJUM(), (W5H5um5N) cvVar.UgSSdblux.ul9uLJUM(), (da0) cvVar.yzolvGg.ul9uLJUM());
        this.ADIKda = cvVar.ezDzCv6();
        this.UgSSdblux = new FrameLayout(context);
        this.AAWjF6fH = b30Var;
        ln0Var.whjgU = c12Var;
        this.yzolvGg = true;
        this.LyrUgTu = null;
        this.wZgCypW = null;
    }

    public final void ezDzCv6() {
        synchronized (this) {
            try {
                vo0 vo0Var = this.ETXmI;
                if (vo0Var != null && vo0Var.QVd7WzeM.isDone()) {
                    try {
                        UI_yx yxVar = (UI_yx) this.ETXmI.QVd7WzeM.get();
                        this.ETXmI = null;
                        FrameLayout frameLayout = this.UgSSdblux;
                        frameLayout.removeAllViews();
                        yxVar.getClass();
                        ViewParent parent = yxVar.yzolvGg.getParent();
                        if (parent instanceof ViewGroup) {
                            String str = yxVar.UgSSdblux.ADIKda;
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 78);
                            sb.append("Banner view provided from ");
                            sb.append(str);
                            sb.append(" already has a parent view. Removing its old parent.");
                            String sb2 = sb.toString();
                            int i = s90.whjgU;
                            s90.HFMOOd6dn(sb2);
                            ((ViewGroup) parent).removeView(yxVar.yzolvGg);
                        }
                        qc qcVar = PoseTrack_tc.tuSvBfW;
                        g5 g5Var = g5.l844Z;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                            MediaCodec_q20 q20Var = yxVar.HFMOOd6dn.ADIKda;
                            hh0 hh0Var = this.ul9uLJUM;
                            u20 u20Var = (u20) q20Var.AAWjF6fH;
                            u20Var.AAWjF6fH = hh0Var;
                            u20Var.QVd7WzeM = this.l844Z;
                        }
                        frameLayout.addView(yxVar.yzolvGg);
                        rh0 rh0Var = this.wZgCypW;
                        if (rh0Var != null) {
                            rh0Var.AAWjF6fH(yxVar);
                        }
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                            Executor executor = this.whjgU;
                            hh0 hh0Var2 = this.ul9uLJUM;
                            Objects.requireNonNull(hh0Var2);
                            executor.execute(new UI_n50(21, hh0Var2));
                        }
                        int i2 = ((bn0) yxVar.f6rOkeW.whjgU.AAWjF6fH).ul9uLJUM;
                        if (i2 >= 0) {
                            this.yzolvGg = false;
                            m20 m20Var = this.pCMOplmOO;
                            m20Var.zPZt4ZDH(i2);
                            m20Var.A18VK(yxVar.ul9uLJUM());
                        } else {
                            this.yzolvGg = true;
                            this.pCMOplmOO.zPZt4ZDH(yxVar.ul9uLJUM());
                        }
                    } catch (InterruptedException | ExecutionException unused) {
                        l844Z();
                        s90.whjgU();
                        this.yzolvGg = true;
                        this.pCMOplmOO.rDKpR1();
                    }
                } else if (this.ETXmI != null) {
                    s90.f6rOkeW("Show timer went off but there Net_is an ongoing ad request.");
                    this.yzolvGg = true;
                } else {
                    s90.f6rOkeW("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.yzolvGg = true;
                    this.pCMOplmOO.rDKpR1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f6rOkeW(sw1 sw1Var, String str, EffectDef_BglaSBzKQ bglaSBzKQ, rh0 rh0Var) {
        hv hvVar;
        Executor executor = this.whjgU;
        if (str == null) {
            int i = s90.whjgU;
            s90.ul9uLJUM("Ad unit ID should not be null for banner ad.");
            executor.execute(new UI_n50(20, this));
            return false;
        }
        boolean whjgU = whjgU();
        ln0 ln0Var = this.QVd7WzeM;
        if (!whjgU) {
            qc qcVar = PoseTrack_tc.kcpmEQ;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                Ads_k3.f6rOkeW();
            }
            boolean booleanValue = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue();
            Ads_cv cvVar = this.ezDzCv6;
            if (booleanValue && sw1Var.LyrUgTu) {
                ((sb0) cvVar.wDcZsq.ul9uLJUM()).whjgU(true);
            }
            Pair pair = new Pair("api-call", Long.valueOf(sw1Var.j8bBm6Bc));
            h32.YjE2wtb2.QVd7WzeM.getClass();
            Bundle JDp16 = EffectDef_swMCD5Wa.JDp16(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
            ln0Var.ezDzCv6 = str;
            ln0Var.f6rOkeW = sw1Var;
            ln0Var.rGxYDgGQl = JDp16;
            mn0 f6rOkeW = ln0Var.f6rOkeW();
            int j8bBm6Bc = EffectDef_s4NUsDJA4.j8bBm6Bc(f6rOkeW);
            Context context = this.f6rOkeW;
            hp0 ADIKda = hp0.ADIKda(context, j8bBm6Bc, 3, sw1Var);
            boolean booleanValue2 = ((Boolean) ge.UgSSdblux.udFZ2CUi()).booleanValue();
            hh0 hh0Var = this.ul9uLJUM;
            kp0 kp0Var = null;
            if (!booleanValue2 || !ln0Var.whjgU.rj2oTU) {
                boolean booleanValue3 = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.tuSvBfW)).booleanValue();
                FrameLayout frameLayout = this.UgSSdblux;
                b30 b30Var = this.AAWjF6fH;
                m20 m20Var = this.pCMOplmOO;
                if (booleanValue3) {
                    Ads_cv cvVar2 = cvVar.whjgU;
                    y00 y00Var = new y00();
                    y00Var.f6rOkeW = context;
                    y00Var.whjgU = f6rOkeW;
                    y00 y00Var2 = new y00(y00Var);
                    k30 k30Var = new k30();
                    k30Var.ul9uLJUM(hh0Var, executor);
                    k30Var.whjgU(hh0Var, executor);
                    l30 l30Var = new l30(k30Var);
                    Ads_rg0 rg0Var = new Ads_rg0(0, this.HFMOOd6dn);
                    MediaCodec_y40 y40Var = new MediaCodec_y40(y50.pCMOplmOO, 0, (Object) null);
                    AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(m20Var, b30Var);
                    hvVar = new hv(cvVar2, new zk(2, frameLayout), y40Var, new MLInfer_cn(17, (byte) 0), l30Var, y00Var2, new zk(7), rg0Var, rzxh6a5, null, null);
                } else {
                    Ads_cv cvVar3 = cvVar.whjgU;
                    y00 y00Var3 = new y00();
                    y00Var3.f6rOkeW = context;
                    y00Var3.whjgU = f6rOkeW;
                    y00 y00Var4 = new y00(y00Var3);
                    k30 k30Var2 = new k30();
                    HashSet hashSet = (HashSet) k30Var2.ezDzCv6;
                    k30Var2.ul9uLJUM(hh0Var, executor);
                    hashSet.add(new y30(hh0Var, executor));
                    hashSet.add(new y30(this.l844Z, executor));
                    k30Var2.ezDzCv6(hh0Var, executor);
                    ((HashSet) k30Var2.UgSSdblux).add(new y30(hh0Var, executor));
                    ((HashSet) k30Var2.l844Z).add(new y30(hh0Var, executor));
                    ((HashSet) k30Var2.pCMOplmOO).add(new y30(hh0Var, executor));
                    k30Var2.f6rOkeW(hh0Var, executor);
                    k30Var2.whjgU(hh0Var, executor);
                    ((HashSet) k30Var2.yzolvGg).add(new y30(hh0Var, executor));
                    l30 l30Var2 = new l30(k30Var2);
                    Ads_rg0 rg0Var2 = new Ads_rg0(0, this.HFMOOd6dn);
                    MediaCodec_y40 y40Var2 = new MediaCodec_y40(y50.pCMOplmOO, 0, (Object) null);
                    AssetMgmt_rZXh6A5 rzxh6a52 = new AssetMgmt_rZXh6A5(m20Var, b30Var);
                    hvVar = new hv(cvVar3, new zk(2, frameLayout), y40Var2, new MLInfer_cn(17, (byte) 0), l30Var2, y00Var4, new zk(7), rg0Var2, rzxh6a52, null, null);
                }
                if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
                    kp0Var = (kp0) hvVar.ETXmI.ul9uLJUM();
                    kp0Var.ADIKda(3);
                    kp0Var.ezDzCv6(sw1Var.kYyJL6z);
                    kp0Var.ul9uLJUM(sw1Var.O6GpiiET);
                }
                this.wZgCypW = rh0Var;
                xz xzVar = (xz) hvVar.rGxYDgGQl.ul9uLJUM();
                vo0 ezDzCv6 = xzVar.ezDzCv6(xzVar.whjgU());
                this.ETXmI = ezDzCv6;
                ezDzCv6.l844Z(new Ads_z71(ezDzCv6, 0, new Graphics_hp(this, kp0Var, ADIKda, hvVar, false, 18)), executor);
                return true;
            }
            if (hh0Var != null) {
                hh0Var.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(7, null, null));
            }
        } else if (!ln0Var.K9OlLG) {
            this.yzolvGg = true;
            return false;
        }
        return false;
    }

    public final void l844Z() {
        this.ETXmI = null;
        Ads_q90 q90Var = this.LyrUgTu;
        this.LyrUgTu = null;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tuSvBfW)).booleanValue() && q90Var != null) {
            this.whjgU.execute(new UI_ut(this, 18, q90Var));
        }
        rh0 rh0Var = this.wZgCypW;
        if (rh0Var != null) {
            rh0Var.mo11f6rOkeW();
        }
    }

    public final boolean ul9uLJUM() {
        Object parent = this.UgSSdblux.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return UI_d22.qLct9R1Ik(view, powerManager, keyguardManager);
    }

    public final boolean whjgU() {
        vo0 vo0Var = this.ETXmI;
        return (vo0Var == null || vo0Var.QVd7WzeM.isDone()) ? false : true;
    }
}
