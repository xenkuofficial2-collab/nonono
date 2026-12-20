package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class um0 {
    public h2YQEP ADIKda;
    public final lp0 HFMOOd6dn;
    public final jn0 UgSSdblux;
    public final Ads_cv ezDzCv6;
    public final Context f6rOkeW;
    public final hm0 l844Z;
    public final ln0 pCMOplmOO;
    public final pm0 ul9uLJUM;
    public final Executor whjgU;

    public um0(Context context, Executor executor, Ads_cv cvVar, hm0 hm0Var, pm0 pm0Var, ln0 ln0Var, jn0 jn0Var) {
        this.f6rOkeW = context;
        this.whjgU = executor;
        this.ezDzCv6 = cvVar;
        this.l844Z = hm0Var;
        this.ul9uLJUM = pm0Var;
        this.pCMOplmOO = ln0Var;
        this.UgSSdblux = jn0Var;
        this.HFMOOd6dn = cvVar.ezDzCv6();
    }

    public final boolean f6rOkeW(sw1 sw1Var, String str, EffectDef_BglaSBzKQ bglaSBzKQ, rh0 rh0Var) {
        kp0 kp0Var;
        int i = 0;
        Executor executor = this.whjgU;
        if (str == null) {
            int i2 = s90.whjgU;
            s90.ul9uLJUM("Ad unit ID should not be null for rewarded video ad.");
            executor.execute(new UI_n50(25, this));
            return false;
        }
        h2YQEP h2yqep = this.ADIKda;
        if (h2yqep != null && !h2yqep.isDone()) {
            return false;
        }
        qc qcVar = PoseTrack_tc.kcpmEQ;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            Ads_k3.f6rOkeW();
        }
        boolean booleanValue = ((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue();
        hm0 hm0Var = this.l844Z;
        if (!booleanValue || hm0Var.ETXmI() == null) {
            kp0Var = null;
        } else {
            kp0Var = (kp0) ((rv) hm0Var.ETXmI()).HFMOOd6dn.ul9uLJUM();
            kp0Var.ADIKda(5);
            kp0Var.ezDzCv6(sw1Var.kYyJL6z);
            kp0Var.ul9uLJUM(sw1Var.O6GpiiET);
        }
        boolean Ads_z = sw1Var.LyrUgTu;
        Context context = this.f6rOkeW;
        BitmapEffectRenderer_Merged.A05T2PMh(context, Ads_z);
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue() && Ads_z) {
            ((sb0) this.ezDzCv6.wDcZsq.ul9uLJUM()).whjgU(true);
        }
        Pair pair = new Pair("api-call", Long.valueOf(sw1Var.j8bBm6Bc));
        h32.YjE2wtb2.QVd7WzeM.getClass();
        Bundle JDp16 = EffectDef_swMCD5Wa.JDp16(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        ln0 ln0Var = this.pCMOplmOO;
        ln0Var.ezDzCv6 = str;
        ln0Var.whjgU = new c12("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
        ln0Var.f6rOkeW = sw1Var;
        ln0Var.rGxYDgGQl = JDp16;
        mn0 f6rOkeW = ln0Var.f6rOkeW();
        hp0 ADIKda = hp0.ADIKda(context, EffectDef_s4NUsDJA4.j8bBm6Bc(f6rOkeW), 5, sw1Var);
        tm0 tm0Var = new tm0();
        tm0Var.f6rOkeW = f6rOkeW;
        h2YQEP VqSO4Lt = hm0Var.VqSO4Lt(new MediaCodec_y40((Object) tm0Var, (Object) null, false, 24), new z30(5, this));
        this.ADIKda = VqSO4Lt;
        VqSO4Lt.l844Z(new Ads_z71(VqSO4Lt, i, new Graphics_VfGLH9F(this, rh0Var, kp0Var, ADIKda, tm0Var, 17, false)), executor);
        return true;
    }

    public final ev whjgU(fm0 fm0Var) {
        ev evVar = new ev(this.ezDzCv6.whjgU, 1);
        y00 y00Var = new y00();
        y00Var.f6rOkeW = this.f6rOkeW;
        y00Var.whjgU = ((tm0) fm0Var).f6rOkeW;
        y00Var.ul9uLJUM = this.UgSSdblux;
        evVar.UgSSdblux = new y00(y00Var);
        evVar.l844Z = new l30(new k30());
        return evVar;
    }
}
