package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class o00 implements h10, s30, z20, o10, x8 {
    public final j20 AAWjF6fH;
    public final p10 ADIKda;
    public final ScheduledExecutorService ETXmI;
    public final zm0 QVd7WzeM;
    public final String VqSO4Lt;
    public ScheduledFuture wZgCypW;
    public final Executor yzolvGg;
    public final l81 LyrUgTu = new l81();
    public final AtomicBoolean K9OlLG = new AtomicBoolean();

    public o00(p10 p10Var, zm0 zm0Var, ScheduledExecutorService scheduledExecutorService, jq jqVar, String str, j20 j20Var) {
        this.ADIKda = p10Var;
        this.QVd7WzeM = zm0Var;
        this.ETXmI = scheduledExecutorService;
        this.yzolvGg = jqVar;
        this.VqSO4Lt = str;
        this.AAWjF6fH = j20Var;
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
    }

    @Override // defpackage.s30
    public final void HFMOOd6dn() {
    }

    @Override // defpackage.z20
    public final synchronized void JDp16() {
        if (this.QVd7WzeM.l844Z == 4) {
            this.ADIKda.wZgCypW();
            return;
        }
        l81 l81Var = this.LyrUgTu;
        if (l81Var.isDone()) {
            return;
        }
        ScheduledFuture scheduledFuture = this.wZgCypW;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        l81Var.ezDzCv6(Boolean.TRUE);
    }

    @Override // defpackage.h10
    public final void efpUr() {
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
    }

    @Override // defpackage.s30
    public final void l844Z() {
        zm0 zm0Var = this.QVd7WzeM;
        int i = zm0Var.l844Z;
        if (i == 3) {
            return;
        }
        if (i == 4) {
            this.AAWjF6fH.wZgCypW();
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ISKYepzJ)).booleanValue() && zm0Var.Je7HgT == 2) {
            int i2 = zm0Var.VqSO4Lt;
            if (i2 == 0) {
                this.ADIKda.wZgCypW();
                return;
            }
            Billing_jm jmVar = new Billing_jm(2, this);
            l81 l81Var = this.LyrUgTu;
            l81Var.l844Z(new Ads_z71(l81Var, 0, jmVar), this.yzolvGg);
            this.wZgCypW = this.ETXmI.schedule(new Net_uc(26, this), i2, TimeUnit.MILLISECONDS);
        }
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
        zm0 zm0Var = this.QVd7WzeM;
        if (zm0Var.l844Z == 3) {
            return;
        }
        int i = zm0Var.Je7HgT;
        if (i == 0 || i == 1) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.miCrDdKTD)).booleanValue() && this.VqSO4Lt.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                return;
            }
            this.ADIKda.wZgCypW();
        }
    }

    @Override // defpackage.o10
    public final synchronized void ul9uLJUM(Ads_q90 q90Var) {
        try {
            l81 l81Var = this.LyrUgTu;
            if (l81Var.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.wZgCypW;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            l81Var.ul9uLJUM(new Exception());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.z20
    public final void wZgCypW() {
    }

    @Override // defpackage.h10
    public final void whjgU() {
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.miCrDdKTD)).booleanValue() && this.VqSO4Lt.equals("com.google.ads.mediation.admob.AdMobAdapter") && w8Var.AAWjF6fH && this.K9OlLG.compareAndSet(false, true) && this.QVd7WzeM.l844Z != 3) {
            s90.f6rOkeW("Full screen 1px impression occurred");
            this.ADIKda.wZgCypW();
        }
    }
}
