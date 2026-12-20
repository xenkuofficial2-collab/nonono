package defpackage;

import android.util.Base64;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ku {
    public yq1 ezDzCv6;
    public String f6rOkeW;
    public final AtomicBoolean l844Z = new AtomicBoolean(false);
    public final ScheduledExecutorService ul9uLJUM;
    public ap1 whjgU;

    public ku(ScheduledExecutorService scheduledExecutorService) {
        this.ul9uLJUM = scheduledExecutorService;
    }

    public final void f6rOkeW() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VnaAqpU)).booleanValue() && !this.l844Z.getAndSet(true)) {
            whjgU();
        }
    }

    public final void whjgU() {
        try {
            String whjgU = PoseTrack_m6rBuRHqC.rj2oTU("GET_VARIATIONS_HEADER") ? cC10bBuk2.whjgU() : null;
            if (whjgU != null && !whjgU.isEmpty()) {
                this.f6rOkeW = whjgU;
                byte[] decode = Base64.decode(whjgU, 10);
                this.whjgU = ap1.nccOKIk2y(decode, xm1.f6rOkeW());
                qc qcVar = PoseTrack_tc.EV8w3vB;
                try {
                    g5 g5Var = g5.l844Z;
                    Ads_sc scVar = g5Var.ezDzCv6;
                    Ads_sc scVar2 = g5Var.ezDzCv6;
                    if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                        this.ezDzCv6 = yq1.nccOKIk2y(decode, xm1.f6rOkeW());
                    }
                    if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.Yr17B4)).booleanValue() && ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.VnaAqpU)).booleanValue()) {
                        this.ul9uLJUM.schedule(new Net_uc(18, this), ((Integer) scVar2.f6rOkeW(PoseTrack_tc.WQnR5)).intValue(), TimeUnit.MINUTES);
                    }
                } catch (pn1 e) {
                    e = e;
                    h32.YjE2wtb2.pCMOplmOO.l844Z("ChromeVariations", e);
                }
            }
        } catch (IllegalArgumentException | pn1 e2) {
            e = e2;
        }
    }
}
