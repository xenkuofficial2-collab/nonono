package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class a80 implements Callable {
    public final UI_nn0 AAWjF6fH;
    public final Graphics_he0 ADIKda;
    public final vQk05GH HFMOOd6dn;
    public final Ads_p00 QVd7WzeM;
    public final UI_c6 UgSSdblux;
    public final da0 ezDzCv6;
    public final MediaCodec_y40 f6rOkeW;
    public final Executor l844Z;
    public final rq0 pCMOplmOO;
    public final be0 ul9uLJUM;
    public final Context whjgU;

    public a80(Context context, Executor executor, UI_c6 c6Var, vQk05GH vqk05gh, MediaCodec_y40 y40Var, be0 be0Var, rq0 rq0Var, da0 da0Var, Graphics_he0 he0Var, UI_nn0 nn0Var, Ads_p00 p00Var) {
        this.whjgU = context;
        this.l844Z = executor;
        this.UgSSdblux = c6Var;
        this.HFMOOd6dn = vqk05gh;
        this.f6rOkeW = y40Var;
        this.ul9uLJUM = be0Var;
        this.pCMOplmOO = rq0Var;
        this.ezDzCv6 = da0Var;
        this.ADIKda = he0Var;
        this.AAWjF6fH = nn0Var;
        this.QVd7WzeM = p00Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        b80 b80Var = new b80(this);
        synchronized (b80Var) {
            String str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.I0qEEqxL);
            UI_c6 c6Var = b80Var.UgSSdblux;
            MediaCodec_y40 y40Var = b80Var.whjgU;
            Graphics_he0 he0Var = b80Var.QVd7WzeM;
            h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.BeCsUfuE(new Net_bTOPMZH(b80Var.ezDzCv6, c6Var, b80Var.HFMOOd6dn, y40Var, he0Var, b80Var.ETXmI, b80Var.ul9uLJUM, str), kq.UgSSdblux), new N8jPnP9z(2, b80Var), b80Var.l844Z);
            b80Var.LyrUgTu = vnhhF08tq;
            EffectDef_L2rF0s4.jFnKp(vnhhF08tq, "NativeJavascriptExecutor.initializeEngine", kq.pCMOplmOO);
        }
        return b80Var;
    }
}
