package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class lk0 implements rk0 {
    public static final vj0 AAWjF6fH = new vj0(new JSONArray().toString(), new Bundle(), "");
    public final String ADIKda;
    public final Ads_b90 HFMOOd6dn;
    public final wg0 UgSSdblux;
    public final yg0 ezDzCv6;
    public final jq f6rOkeW;
    public final mn0 l844Z;
    public final gb0 pCMOplmOO;
    public final Context ul9uLJUM;
    public final ScheduledExecutorService whjgU;

    public lk0(jq jqVar, ScheduledExecutorService scheduledExecutorService, String str, yg0 yg0Var, Context context, mn0 mn0Var, wg0 wg0Var, Ads_b90 b90Var, gb0 gb0Var) {
        this.f6rOkeW = jqVar;
        this.whjgU = scheduledExecutorService;
        this.ADIKda = str;
        this.ezDzCv6 = yg0Var;
        this.ul9uLJUM = context;
        this.l844Z = mn0Var;
        this.UgSSdblux = wg0Var;
        this.HFMOOd6dn = b90Var;
        this.pCMOplmOO = gb0Var;
    }

    public final v71 ezDzCv6(String str, List list, Bundle bundle, boolean Ads_z, boolean z2) {
        ik0 ik0Var = new ik0(this, str, list, bundle, Ads_z, z2);
        jq jqVar = this.f6rOkeW;
        v71 rj2oTU = v71.rj2oTU(PoseTrack_fr1.BeCsUfuE(ik0Var, jqVar));
        qc qcVar = PoseTrack_tc.qoO48dx;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            rj2oTU = (v71) PoseTrack_fr1.DeqBrqJkz(rj2oTU, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.KZQH4xdDe)).longValue(), TimeUnit.MILLISECONDS, this.whjgU);
        }
        return PoseTrack_fr1.jFnKp(rj2oTU, Throwable.class, new ug(str, 3), jqVar);
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        mn0 mn0Var = this.l844Z;
        if (mn0Var.rj2oTU) {
            if (!Arrays.asList(((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.OgsYTs)).split(",")).contains(EffectDef_swMCD5Wa.Nz1TwXGk(EffectDef_swMCD5Wa.IexGxNR(mn0Var.ul9uLJUM)))) {
                return PoseTrack_fr1.YjE2wtb2(AAWjF6fH);
            }
        }
        return PoseTrack_fr1.BeCsUfuE(new MediaCodec_q20(6, this), this.f6rOkeW);
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 32;
    }

    public final void whjgU(ArrayList arrayList, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            bh0 bh0Var = (bh0) ((Map.Entry) it.next()).getValue();
            String str = bh0Var.f6rOkeW;
            Bundle bundle = this.l844Z.ul9uLJUM.O6GpiiET;
            Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
            lk0 lk0Var = this;
            arrayList.add(lk0Var.ezDzCv6(str, Collections.singletonList(bh0Var.l844Z), bundle2, bh0Var.whjgU, bh0Var.ezDzCv6));
            this = lk0Var;
        }
    }
}
