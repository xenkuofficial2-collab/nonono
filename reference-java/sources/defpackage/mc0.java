package defpackage;

import android.content.Context;
import android.os.Binder;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class mc0 implements ad0 {
    public static final Pattern pCMOplmOO = Pattern.compile("Received error HTTP response code: (.*)");
    public final Context HFMOOd6dn;
    public final kp0 UgSSdblux;
    public final mn0 ezDzCv6;
    public final Graphics_hp f6rOkeW;
    public final td0 l844Z;
    public final ScheduledExecutorService ul9uLJUM;
    public final jq whjgU;

    public mc0(Context context, mn0 mn0Var, Graphics_hp hpVar, jq jqVar, ScheduledExecutorService scheduledExecutorService, td0 td0Var, kp0 kp0Var) {
        this.HFMOOd6dn = context;
        this.ezDzCv6 = mn0Var;
        this.f6rOkeW = hpVar;
        this.whjgU = jqVar;
        this.ul9uLJUM = scheduledExecutorService;
        this.l844Z = td0Var;
        this.UgSSdblux = kp0Var;
    }

    @Override // defpackage.ad0
    public final h2YQEP HFMOOd6dn(pn pnVar) {
        Graphics_hp hpVar = this.f6rOkeW;
        jq jqVar = (jq) hpVar.QVd7WzeM;
        String str = pnVar.ETXmI;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        q61 HyZdy = PoseTrack_fr1.HyZdy(UI_d22.l844Z(str) ? PoseTrack_fr1.j8bBm6Bc(new bd0(1)) : PoseTrack_fr1.HyZdy(((jq) hpVar.AAWjF6fH).whjgU(new Billing_n5(hpVar, 8, pnVar)), ExecutionException.class, M5e2D.ul9uLJUM, jqVar), bd0.class, new ic0(hpVar, pnVar, Binder.getCallingUid(), 0), jqVar);
        hp0 pCMOplmOO2 = hp0.pCMOplmOO(this.HFMOOd6dn, 11);
        EffectDef_s4NUsDJA4.kYyJL6z(HyZdy, pCMOplmOO2);
        h2YQEP nxY6Wnl = PoseTrack_fr1.nxY6Wnl(HyZdy, new th(5, this), this.whjgU);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LyM2S)).booleanValue()) {
            nxY6Wnl = PoseTrack_fr1.HyZdy(PoseTrack_fr1.DeqBrqJkz(nxY6Wnl, ((Integer) r2.ezDzCv6.f6rOkeW(PoseTrack_tc.rpGjxz)).intValue(), TimeUnit.SECONDS, this.ul9uLJUM), TimeoutException.class, M5e2D.l844Z, kq.pCMOplmOO);
        }
        EffectDef_s4NUsDJA4.jFnKp(nxY6Wnl, this.UgSSdblux, pCMOplmOO2, false);
        nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, 0, new MediaCodec_q20(3, this)), kq.pCMOplmOO);
        return nxY6Wnl;
    }
}
