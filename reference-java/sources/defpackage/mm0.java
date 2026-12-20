package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class mm0 {
    public vo0 ADIKda;
    public final lp0 HFMOOd6dn;
    public dd UgSSdblux;
    public final Ads_cv ezDzCv6;
    public final Context f6rOkeW;
    public final pm0 l844Z;
    public final ln0 pCMOplmOO;
    public final hh0 ul9uLJUM;
    public final Executor whjgU;

    public mm0(Context context, Executor executor, Ads_cv cvVar, hh0 hh0Var, pm0 pm0Var, ln0 ln0Var) {
        this.f6rOkeW = context;
        this.whjgU = executor;
        this.ezDzCv6 = cvVar;
        this.ul9uLJUM = hh0Var;
        this.pCMOplmOO = ln0Var;
        this.l844Z = pm0Var;
        this.HFMOOd6dn = cvVar.ezDzCv6();
    }

    public final boolean f6rOkeW(sw1 sw1Var, String str, EffectDef_BglaSBzKQ bglaSBzKQ, rh0 rh0Var) {
        boolean Ads_z;
        kv kvVar;
        kp0 kp0Var;
        int i = 0;
        Executor executor = this.whjgU;
        if (str == null) {
            int i2 = s90.whjgU;
            s90.ul9uLJUM("Ad unit ID should not be null for interstitial ad.");
            executor.execute(new UI_n50(22, this));
            return false;
        }
        if (whjgU()) {
            return false;
        }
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
        c12 c12Var = ((km0) bglaSBzKQ).ul9uLJUM;
        Pair pair = new Pair("api-call", Long.valueOf(sw1Var.j8bBm6Bc));
        h32.YjE2wtb2.QVd7WzeM.getClass();
        Bundle JDp16 = EffectDef_swMCD5Wa.JDp16(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        ln0 ln0Var = this.pCMOplmOO;
        ln0Var.ezDzCv6 = str;
        ln0Var.whjgU = c12Var;
        ln0Var.f6rOkeW = sw1Var;
        ln0Var.rGxYDgGQl = JDp16;
        mn0 f6rOkeW = ln0Var.f6rOkeW();
        int j8bBm6Bc = EffectDef_s4NUsDJA4.j8bBm6Bc(f6rOkeW);
        Context context = this.f6rOkeW;
        hp0 ADIKda = hp0.ADIKda(context, j8bBm6Bc, 4, sw1Var);
        boolean booleanValue2 = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.zXwLF1)).booleanValue();
        hh0 hh0Var = this.ul9uLJUM;
        if (booleanValue2) {
            Ads_cv cvVar2 = cvVar.whjgU;
            y00 y00Var = new y00();
            y00Var.f6rOkeW = context;
            y00Var.whjgU = f6rOkeW;
            y00 y00Var2 = new y00(y00Var);
            k30 k30Var = new k30();
            k30Var.ul9uLJUM(hh0Var, executor);
            k30Var.whjgU(hh0Var, executor);
            Ads_z = true;
            kvVar = new kv(cvVar2, new MLInfer_cn(17, (byte) 0), new l30(k30Var), y00Var2, new zk(7), new Ads_rg0(0, this.UgSSdblux), null, null);
        } else {
            k30 k30Var2 = new k30();
            HashSet hashSet = (HashSet) k30Var2.pCMOplmOO;
            HashSet hashSet2 = (HashSet) k30Var2.l844Z;
            Ads_z = true;
            pm0 pm0Var = this.l844Z;
            if (pm0Var != null) {
                hashSet2.add(new y30(pm0Var, executor));
                hashSet.add(new y30(pm0Var, executor));
                k30Var2.f6rOkeW(pm0Var, executor);
            }
            Ads_cv cvVar3 = cvVar.whjgU;
            y00 y00Var3 = new y00();
            y00Var3.f6rOkeW = context;
            y00Var3.whjgU = f6rOkeW;
            y00 y00Var4 = new y00(y00Var3);
            k30Var2.ul9uLJUM(hh0Var, executor);
            hashSet2.add(new y30(hh0Var, executor));
            hashSet.add(new y30(hh0Var, executor));
            k30Var2.f6rOkeW(hh0Var, executor);
            ((HashSet) k30Var2.ezDzCv6).add(new y30(hh0Var, executor));
            k30Var2.ezDzCv6(hh0Var, executor);
            k30Var2.whjgU(hh0Var, executor);
            ((HashSet) k30Var2.yzolvGg).add(new y30(hh0Var, executor));
            ((HashSet) k30Var2.ETXmI).add(new y30(hh0Var, executor));
            kvVar = new kv(cvVar3, new MLInfer_cn(17, (byte) 0), new l30(k30Var2), y00Var4, new zk(7), new Ads_rg0(0, this.UgSSdblux), null, null);
        }
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            kp0Var = (kp0) kvVar.ADIKda.ul9uLJUM();
            kp0Var.ADIKda(4);
            kp0Var.ezDzCv6(sw1Var.kYyJL6z);
            kp0Var.ul9uLJUM(sw1Var.O6GpiiET);
        } else {
            kp0Var = null;
        }
        xz xzVar = (xz) kvVar.wZgCypW.ul9uLJUM();
        vo0 ezDzCv6 = xzVar.ezDzCv6(xzVar.whjgU());
        this.ADIKda = ezDzCv6;
        ezDzCv6.l844Z(new Ads_z71(ezDzCv6, i, new Graphics_VfGLH9F(this, rh0Var, kp0Var, ADIKda, kvVar, 16, false)), executor);
        return Ads_z;
    }

    public final boolean whjgU() {
        vo0 vo0Var = this.ADIKda;
        return (vo0Var == null || vo0Var.QVd7WzeM.isDone()) ? false : true;
    }
}
