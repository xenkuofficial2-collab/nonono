package defpackage;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class pi0 implements rk0 {
    public final ScheduledExecutorService ezDzCv6;
    public final eq f6rOkeW;
    public final Context l844Z;
    public final jq ul9uLJUM;
    public final MediaCodec_wx1 whjgU;

    public pi0(Context context, eq eqVar, ScheduledExecutorService scheduledExecutorService, jq jqVar) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mtpd5pOCx)).booleanValue()) {
            this.whjgU = new MediaCodec_wx1(context);
        }
        this.l844Z = context;
        this.f6rOkeW = eqVar;
        this.ezDzCv6 = scheduledExecutorService;
        this.ul9uLJUM = jqVar;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        w42 ul9uLJUM;
        qc qcVar = PoseTrack_tc.HEa3aGKs;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xzdBJO2)).booleanValue()) {
                if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kcz1d)).booleanValue()) {
                    return PoseTrack_fr1.vnhhF08tq(EffectDef_L2rF0s4.IexGxNR(this.whjgU.ul9uLJUM()), xUr1Qlpx.VqSO4Lt, kq.pCMOplmOO);
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mtpd5pOCx)).booleanValue()) {
                    EffectDef_lr.QsFrG(this.l844Z, false);
                    synchronized (EffectDef_lr.QVd7WzeM) {
                        ul9uLJUM = EffectDef_lr.ADIKda;
                    }
                } else {
                    ul9uLJUM = this.whjgU.ul9uLJUM();
                }
                if (ul9uLJUM == null) {
                    return PoseTrack_fr1.YjE2wtb2(new qi0(null, -1, 0));
                }
                h2YQEP nxY6Wnl = PoseTrack_fr1.nxY6Wnl(EffectDef_L2rF0s4.IexGxNR(ul9uLJUM), M5e2D.QVd7WzeM, kq.pCMOplmOO);
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.OK3eyrL)).booleanValue()) {
                    nxY6Wnl = PoseTrack_fr1.DeqBrqJkz(nxY6Wnl, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ufnX8BM)).longValue(), TimeUnit.MILLISECONDS, this.ezDzCv6);
                }
                return PoseTrack_fr1.jFnKp(nxY6Wnl, Exception.class, new N8jPnP9z(5, this), this.ul9uLJUM);
            }
        }
        return PoseTrack_fr1.YjE2wtb2(new qi0(null, -1, 0));
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 11;
    }
}
