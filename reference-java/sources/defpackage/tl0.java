package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class tl0 extends Ads_yh implements d12 {
    public final Context AAWjF6fH;
    public final Ads_cv ADIKda;
    public final String ETXmI;
    public final da0 K9OlLG;
    public final pl0 LyrUgTu;
    public AtomicBoolean QVd7WzeM = new AtomicBoolean();
    public long VqSO4Lt = -1;
    public sx qLct9R1Ik;
    public vx rj2oTU;
    public final vQk05GH wZgCypW;
    public final UI_ql0 yzolvGg;

    public tl0(Ads_cv cvVar, Context context, String str, UI_ql0 ql0Var, pl0 pl0Var, vQk05GH vqk05gh, da0 da0Var) {
        this.ADIKda = cvVar;
        this.AAWjF6fH = context;
        this.ETXmI = str;
        this.yzolvGg = ql0Var;
        this.LyrUgTu = pl0Var;
        this.wZgCypW = vqk05gh;
        this.K9OlLG = da0Var;
        pl0Var.LyrUgTu.set(this);
    }

    @Override // defpackage.mi
    public final synchronized void ADIKda() {
    }

    @Override // defpackage.mi
    public final synchronized x90 EdgpIq() {
        return null;
    }

    @Override // defpackage.mi
    public final void H1QG77gck() {
    }

    @Override // defpackage.d12
    public final synchronized void HFMOOd6dn() {
        if (this.rj2oTU != null) {
            h32 h32Var = h32.YjE2wtb2;
            h32Var.QVd7WzeM.getClass();
            this.VqSO4Lt = SystemClock.elapsedRealtime();
            int i = this.rj2oTU.yzolvGg;
            if (i > 0) {
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.ADIKda.ul9uLJUM.ul9uLJUM();
                W5H5um5N w5H5um5N = h32Var.QVd7WzeM;
                sx sxVar = new sx(scheduledExecutorService, w5H5um5N);
                this.qLct9R1Ik = sxVar;
                sl0 sl0Var = new sl0(this, 0);
                synchronized (sxVar) {
                    sxVar.LyrUgTu = sl0Var;
                    w5H5um5N.getClass();
                    long j = i;
                    sxVar.ETXmI = SystemClock.elapsedRealtime() + j;
                    sxVar.QVd7WzeM = scheduledExecutorService.schedule(sl0Var, j, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    @Override // defpackage.mi
    public final synchronized String HyZdy() {
        return this.ETXmI;
    }

    @Override // defpackage.mi
    public final void IeSHm(String str) {
    }

    @Override // defpackage.mi
    public final void IexGxNR() {
    }

    @Override // defpackage.mi
    public final void IlzY9q(boolean Ads_z) {
    }

    @Override // defpackage.mi
    public final void JN3AEsbZ(k52 k52Var) {
        this.yzolvGg.ADIKda.ADIKda = k52Var;
    }

    @Override // defpackage.mi
    public final synchronized void JiFoXN1(c12 c12Var) {
        GLRender_Nah0nt.wZgCypW("setAdSize must be called on the main UI thread.");
    }

    @Override // defpackage.d12
    public final void LJVHr() {
    }

    @Override // defpackage.mi
    public final synchronized String LjzdkTaiR() {
        return null;
    }

    @Override // defpackage.mi
    public final synchronized String LyrUgTu() {
        return null;
    }

    @Override // defpackage.mi
    public final long M2b6zB() {
        return 0L;
    }

    @Override // defpackage.mi
    public final synchronized boolean NrZbcH(sw1 sw1Var) {
        boolean Ads_z;
        try {
            if (!sw1Var.whjgU()) {
                if (((Boolean) yd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                        Ads_z = true;
                        if (this.wZgCypW.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue() || !Ads_z) {
                            GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
                        }
                    }
                }
                Ads_z = false;
                if (this.wZgCypW.QVd7WzeM >= ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hulq3)).intValue()) {
                }
                GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            if (UI_d22.pCMOplmOO(this.AAWjF6fH) && sw1Var.efpUr == null) {
                int i = s90.whjgU;
                s90.ul9uLJUM("Failed to load the ad because app ID Net_is missing.");
                this.LyrUgTu.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(4, null, null));
                return false;
            }
            if (jFnKp()) {
                return false;
            }
            this.QVd7WzeM = new AtomicBoolean();
            return this.yzolvGg.f6rOkeW(sw1Var, this.ETXmI, new rl0(), new UI_c30(6, this));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final m9 Nz1TwXGk() {
        return null;
    }

    @Override // defpackage.mi
    public final synchronized boolean O6GpiiET() {
        return false;
    }

    @Override // defpackage.mi
    public final synchronized void Oniv55y(Ads_su suVar) {
    }

    @Override // defpackage.mi
    public final void Q4CvWU(f50 f50Var) {
    }

    @Override // defpackage.mi
    public final synchronized void QVd7WzeM() {
    }

    @Override // defpackage.mi
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.mi
    public final synchronized void VlVBNV4cW(dd ddVar) {
    }

    @Override // defpackage.mi
    public final void VqSO4Lt() {
    }

    @Override // defpackage.d12
    public final void WAs82OgJ() {
    }

    @Override // defpackage.mi
    public final void WTB4YtcMm(m9 m9Var) {
    }

    @Override // defpackage.d12
    public final void ZcicS() {
    }

    @Override // defpackage.mi
    public final void eqTAAq9U7() {
    }

    @Override // defpackage.mi
    public final synchronized void ezDzCv6() {
        GLRender_Nah0nt.wZgCypW("resume must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final PXDHu f6rOkeW() {
        return null;
    }

    @Override // defpackage.mi
    public final void fZaKR2H(ns nsVar) {
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
    }

    @Override // defpackage.mi
    public final synchronized boolean jFnKp() {
        boolean Ads_z;
        h2YQEP h2yqep = this.yzolvGg.AAWjF6fH;
        if (h2yqep != null) {
            Ads_z = h2yqep.isDone() ? false : true;
        }
        return Ads_z;
    }

    public final synchronized void kwUGX(int i) {
        try {
            if (this.QVd7WzeM.compareAndSet(false, true)) {
                this.LyrUgTu.ezDzCv6();
                sx sxVar = this.qLct9R1Ik;
                if (sxVar != null) {
                    h32.YjE2wtb2.HFMOOd6dn.ETXmI(sxVar);
                }
                if (this.rj2oTU != null) {
                    long j = -1;
                    if (this.VqSO4Lt != -1) {
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        j = SystemClock.elapsedRealtime() - this.VqSO4Lt;
                    }
                    this.rj2oTU.l844Z(i, j);
                }
                wG8XtF();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mi
    public final synchronized void m4bYvCvjS(mr0 mr0Var) {
    }

    @Override // defpackage.mi
    public final void mTwSo6MX3(q7 q7Var) {
    }

    @Override // defpackage.d12
    public final void nEZWLFa(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            kwUGX(2);
            return;
        }
        if (i2 == 1) {
            kwUGX(4);
        } else if (i2 != 2) {
            kwUGX(6);
        } else {
            kwUGX(3);
        }
    }

    @Override // defpackage.mi
    public final synchronized l80 nccOKIk2y() {
        return null;
    }

    @Override // defpackage.d12
    public final void njk9p() {
    }

    @Override // defpackage.d12
    public final void ofb4fG() {
    }

    @Override // defpackage.d12
    public final void oi1me3gJ() {
    }

    @Override // defpackage.mi
    public final void oths3(PXDHu pXDHu) {
    }

    @Override // defpackage.d12
    public final void owLafKR() {
    }

    @Override // defpackage.mi
    public final Bundle pCMOplmOO() {
        return new Bundle();
    }

    @Override // defpackage.mi
    public final void pKfbhz1(v9 v9Var) {
        this.LyrUgTu.AAWjF6fH.set(v9Var);
    }

    @Override // defpackage.mi
    public final void qLct9R1Ik() {
    }

    @Override // defpackage.mi
    public final synchronized void qoO48dx(boolean Ads_z) {
    }

    @Override // defpackage.mi
    public final void rhcemTaC(long j) {
    }

    @Override // defpackage.mi
    public final ns u7AVZt5() {
        return null;
    }

    @Override // defpackage.d12
    public final synchronized void ubMtR() {
        vx vxVar = this.rj2oTU;
        if (vxVar != null) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            vxVar.l844Z(1, SystemClock.elapsedRealtime() - this.VqSO4Lt);
        }
    }

    @Override // defpackage.mi
    public final void v3ytl(yv yvVar) {
    }

    @Override // defpackage.mi
    public final void veVFw0SX(Ads_xn xnVar) {
    }

    @Override // defpackage.mi
    public final void vw9q9qHLp(sw1 sw1Var, yc ycVar) {
    }

    @Override // defpackage.mi
    public final synchronized void wG8XtF() {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        vx vxVar = this.rj2oTU;
        if (vxVar != null) {
            vxVar.ul9uLJUM();
        }
    }

    @Override // defpackage.mi
    public final synchronized void whjgU() {
        GLRender_Nah0nt.wZgCypW("pause must be called on the main UI thread.");
    }

    @Override // defpackage.mi
    public final synchronized c12 yzolvGg() {
        return null;
    }
}
