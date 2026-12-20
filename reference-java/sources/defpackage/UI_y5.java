package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class UI_y5 implements UI_a6 {
    public static UI_y5 nccOKIk2y;
    public final Graphics_hp AAWjF6fH;
    public final Context ADIKda;
    public final ku0 ETXmI;
    public final c8 K9OlLG;
    public final dt0 LyrUgTu;
    public final Ads_rg0 O6GpiiET;
    public final UI_iu0 QVd7WzeM;
    public final QU1NFV VqSO4Lt;
    public volatile boolean kYyJL6z;
    public final UI_L6QQSU2yD rGxYDgGQl;
    public final e7 rj2oTU;
    public volatile boolean u7AVZt5;
    public final Executor wZgCypW;
    public final UI_r6 yzolvGg;
    public volatile long v1apS = 0;
    public final Object LjzdkTaiR = new Object();
    public final CountDownLatch qLct9R1Ik = new CountDownLatch(1);

    public UI_y5(Context context, dt0 dt0Var, Graphics_hp hpVar, UI_iu0 iu0Var, ku0 ku0Var, UI_r6 r6Var, Executor executor, ct0 ct0Var, c8 c8Var, e7 e7Var, UI_L6QQSU2yD l6QQSU2yD, Ads_rg0 rg0Var) {
        this.u7AVZt5 = false;
        this.ADIKda = context;
        this.LyrUgTu = dt0Var;
        this.AAWjF6fH = hpVar;
        this.QVd7WzeM = iu0Var;
        this.ETXmI = ku0Var;
        this.yzolvGg = r6Var;
        this.wZgCypW = executor;
        this.K9OlLG = c8Var;
        this.rj2oTU = e7Var;
        this.rGxYDgGQl = l6QQSU2yD;
        this.O6GpiiET = rg0Var;
        this.u7AVZt5 = false;
        this.VqSO4Lt = new QU1NFV(this, ct0Var);
    }

    public static synchronized UI_y5 yzolvGg(Context context, ExecutorService executorService, ot0 ot0Var, boolean Ads_z) {
        UI_y5 y5Var;
        synchronized (UI_y5.class) {
            try {
                if (nccOKIk2y == null) {
                    dt0 f6rOkeW = dt0.f6rOkeW(context, executorService, Ads_z);
                    g6 K9OlLG = g6.K9OlLG(context);
                    e7 f6rOkeW2 = e7.f6rOkeW(context, executorService);
                    UI_L6QQSU2yD l6QQSU2yD = new UI_L6QQSU2yD();
                    Ads_rg0 rg0Var = new Ads_rg0(26);
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq();
                    bwRocq.ADIKda = context;
                    bwRocq.AAWjF6fH = executorService;
                    bwRocq.QVd7WzeM = f6rOkeW;
                    w42 QVd7WzeM = PoseTrack_RG1xsfDXV.QVd7WzeM(new Ads_xk0(5, bwRocq), executorService);
                    QVd7WzeM.ezDzCv6(executorService, new l10(12, bwRocq));
                    bwRocq.ETXmI = QVd7WzeM;
                    q6 q6Var = new q6(context);
                    UI_r6 r6Var = new UI_r6(ot0Var, bwRocq, new UI_y6(context, q6Var), q6Var, K9OlLG, f6rOkeW2, l6QQSU2yD, rg0Var);
                    c8 whjgU = vt0.whjgU(context, f6rOkeW);
                    ct0 ct0Var = new ct0();
                    UI_y5 y5Var2 = new UI_y5(context, f6rOkeW, new Graphics_hp(context, whjgU), new UI_iu0(context, whjgU, new WorkMgr_ODfsaj(27, f6rOkeW), ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bvXUS)).booleanValue()), new ku0(context, r6Var, f6rOkeW, ct0Var, false), r6Var, executorService, ct0Var, whjgU, f6rOkeW2, l6QQSU2yD, rg0Var);
                    nccOKIk2y = y5Var2;
                    y5Var2.AAWjF6fH();
                    nccOKIk2y.QVd7WzeM();
                }
                y5Var = nccOKIk2y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y5Var;
    }

    public final synchronized void AAWjF6fH() {
        long currentTimeMillis = System.currentTimeMillis();
        fu0 LyrUgTu = LyrUgTu();
        if (LyrUgTu == null) {
            this.LyrUgTu.whjgU(4013, System.currentTimeMillis() - currentTimeMillis);
        } else if (this.ETXmI.f6rOkeW(LyrUgTu)) {
            this.u7AVZt5 = true;
            this.qLct9R1Ik.countDown();
        }
    }

    @Override // defpackage.UI_a6
    public final String ADIKda(Context context, View view, Activity activity) {
        e7 e7Var = this.rj2oTU;
        if (e7Var.ul9uLJUM) {
            e7Var.whjgU = System.currentTimeMillis();
        }
        this.rGxYDgGQl.whjgU(context, view);
        QVd7WzeM();
        UI_iu0 whjgU = this.ETXmI.whjgU();
        if (whjgU == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String pCMOplmOO = whjgU.pCMOplmOO(context, view, activity);
        this.LyrUgTu.l844Z(5002, System.currentTimeMillis() - currentTimeMillis, null, pCMOplmOO, null);
        return pCMOplmOO;
    }

    public final void ETXmI() {
        String str;
        String str2;
        int length;
        boolean HFMOOd6dn;
        long currentTimeMillis = System.currentTimeMillis();
        fu0 LyrUgTu = LyrUgTu();
        if (LyrUgTu != null) {
            str = LyrUgTu.f6rOkeW.nccOKIk2y();
            str2 = LyrUgTu.f6rOkeW.efpUr();
        } else {
            str = null;
            str2 = null;
        }
        try {
            try {
                Context context = this.ADIKda;
                c8 c8Var = this.K9OlLG;
                dt0 dt0Var = this.LyrUgTu;
                hu0 rj2oTU = EffectDef_bapWYK.rj2oTU(context, c8Var, str, str2, dt0Var);
                byte[] bArr = rj2oTU.AAWjF6fH;
                if (bArr == null || (length = bArr.length) == 0) {
                    dt0Var.whjgU(5009, System.currentTimeMillis() - currentTimeMillis);
                } else {
                    try {
                        nm1 efpUr = pm1.efpUr(bArr, 0, length);
                        xm1 xm1Var = xm1.f6rOkeW;
                        int i = jm1.f6rOkeW;
                        d8 YjE2wtb2 = d8.YjE2wtb2(efpUr, xm1.whjgU);
                        if (!YjE2wtb2.nccOKIk2y().nccOKIk2y().isEmpty()) {
                            if (!YjE2wtb2.nccOKIk2y().efpUr().isEmpty()) {
                                if (YjE2wtb2.wG8XtF().l844Z().length != 0) {
                                    fu0 LyrUgTu2 = LyrUgTu();
                                    if (LyrUgTu2 != null) {
                                        l8 l8Var = LyrUgTu2.f6rOkeW;
                                        if (l8Var != null) {
                                            if (YjE2wtb2.nccOKIk2y().nccOKIk2y().equals(l8Var.nccOKIk2y())) {
                                                if (!YjE2wtb2.nccOKIk2y().efpUr().equals(l8Var.efpUr())) {
                                                }
                                            }
                                        }
                                    }
                                    QU1NFV qu1nfv = this.VqSO4Lt;
                                    int i2 = rj2oTU.QVd7WzeM;
                                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.m4bYvCvjS)).booleanValue()) {
                                        HFMOOd6dn = this.AAWjF6fH.HFMOOd6dn(YjE2wtb2, qu1nfv);
                                    } else if (i2 == 3) {
                                        HFMOOd6dn = this.QVd7WzeM.ADIKda(YjE2wtb2);
                                    } else {
                                        if (i2 == 4) {
                                            HFMOOd6dn = this.QVd7WzeM.HFMOOd6dn(YjE2wtb2, qu1nfv);
                                        }
                                        this.LyrUgTu.whjgU(4009, System.currentTimeMillis() - currentTimeMillis);
                                    }
                                    if (HFMOOd6dn) {
                                        fu0 LyrUgTu3 = LyrUgTu();
                                        if (LyrUgTu3 != null) {
                                            if (this.ETXmI.f6rOkeW(LyrUgTu3)) {
                                                this.u7AVZt5 = true;
                                            }
                                            this.v1apS = System.currentTimeMillis() / 1000;
                                        }
                                    }
                                    this.LyrUgTu.whjgU(4009, System.currentTimeMillis() - currentTimeMillis);
                                }
                            }
                        }
                        this.LyrUgTu.whjgU(5010, System.currentTimeMillis() - currentTimeMillis);
                    } catch (NullPointerException unused) {
                        this.LyrUgTu.whjgU(2030, System.currentTimeMillis() - currentTimeMillis);
                    }
                }
            } catch (pn1 e) {
                this.LyrUgTu.ezDzCv6(4002, System.currentTimeMillis() - currentTimeMillis, e);
            }
            this.qLct9R1Ik.countDown();
        } catch (Throwable th) {
            this.qLct9R1Ik.countDown();
            throw th;
        }
    }

    @Override // defpackage.UI_a6
    public final void HFMOOd6dn(View view) {
        this.yzolvGg.ezDzCv6.f6rOkeW(view);
    }

    public final fu0 LyrUgTu() {
        if (vt0.f6rOkeW(this.K9OlLG)) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.m4bYvCvjS)).booleanValue()) {
                UI_iu0 iu0Var = this.QVd7WzeM;
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (UI_iu0.LyrUgTu) {
                    try {
                        l8 O6GpiiET = iu0Var.O6GpiiET(1);
                        if (O6GpiiET == null) {
                            iu0Var.rj2oTU(4022, currentTimeMillis);
                            return null;
                        }
                        File ETXmI = iu0Var.ETXmI(O6GpiiET.nccOKIk2y());
                        File file = new File(ETXmI, "pcam.jar");
                        if (!file.exists()) {
                            file = new File(ETXmI, "pcam");
                        }
                        File file2 = new File(ETXmI, "pcbc");
                        File file3 = new File(ETXmI, "pcopt");
                        iu0Var.rj2oTU(5016, currentTimeMillis);
                        return new fu0(O6GpiiET, file, file2, file3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Graphics_hp hpVar = this.AAWjF6fH;
            l8 ETXmI2 = hpVar.ETXmI(1);
            if (ETXmI2 != null) {
                String nccOKIk2y2 = ETXmI2.nccOKIk2y();
                File wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam.jar", hpVar.yzolvGg());
                if (!wDcZsq.exists()) {
                    wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam", hpVar.yzolvGg());
                }
                return new fu0(ETXmI2, wDcZsq, Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcbc", hpVar.yzolvGg()), Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcopt", hpVar.yzolvGg()));
            }
        }
        return null;
    }

    public final void QVd7WzeM() {
        fu0 fu0Var;
        if (this.kYyJL6z) {
            return;
        }
        synchronized (this.LjzdkTaiR) {
            try {
                if (!this.kYyJL6z) {
                    if ((System.currentTimeMillis() / 1000) - this.v1apS < 3600) {
                        return;
                    }
                    ku0 ku0Var = this.ETXmI;
                    synchronized (ku0Var.HFMOOd6dn) {
                        try {
                            UI_iu0 iu0Var = ku0Var.UgSSdblux;
                            fu0Var = iu0Var != null ? (fu0) iu0Var.QVd7WzeM : null;
                        } finally {
                        }
                    }
                    if ((fu0Var == null || fu0Var.f6rOkeW.wG8XtF() - (System.currentTimeMillis() / 1000) < 3600) && vt0.f6rOkeW(this.K9OlLG)) {
                        this.wZgCypW.execute(new UI_Q0IZm(22, this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UI_a6
    public final String UgSSdblux(Context context) {
        e7 e7Var = this.rj2oTU;
        if (e7Var.ul9uLJUM) {
            e7Var.whjgU = System.currentTimeMillis();
        }
        UI_L6QQSU2yD l6QQSU2yD = this.rGxYDgGQl;
        l6QQSU2yD.whjgU = l6QQSU2yD.f6rOkeW;
        l6QQSU2yD.f6rOkeW = SystemClock.uptimeMillis();
        QVd7WzeM();
        UI_iu0 whjgU = this.ETXmI.whjgU();
        if (whjgU == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String l844Z = whjgU.l844Z(context);
        this.LyrUgTu.l844Z(5001, System.currentTimeMillis() - currentTimeMillis, null, l844Z, null);
        return l844Z;
    }

    @Override // defpackage.UI_a6
    public final String ezDzCv6(Context context, String str, View view, Activity activity) {
        e7 e7Var = this.rj2oTU;
        if (e7Var.ul9uLJUM) {
            e7Var.whjgU = System.currentTimeMillis();
        }
        UI_L6QQSU2yD l6QQSU2yD = this.rGxYDgGQl;
        l6QQSU2yD.pCMOplmOO = l6QQSU2yD.HFMOOd6dn;
        l6QQSU2yD.HFMOOd6dn = SystemClock.uptimeMillis();
        QVd7WzeM();
        UI_iu0 whjgU = this.ETXmI.whjgU();
        if (whjgU == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String AAWjF6fH = whjgU.AAWjF6fH(context, str, view, activity);
        this.LyrUgTu.l844Z(5000, System.currentTimeMillis() - currentTimeMillis, null, AAWjF6fH, null);
        return AAWjF6fH;
    }

    @Override // defpackage.UI_a6
    public final void f6rOkeW(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.MaUFXo)).booleanValue() || (displayMetrics = this.ADIKda.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, 0);
        whjgU(obtain);
        obtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, 0);
        whjgU(obtain2);
        obtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent obtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, 0);
        whjgU(obtain3);
        obtain3.recycle();
    }

    @Override // defpackage.UI_a6
    public final void l844Z(StackTraceElement[] stackTraceElementArr) {
        this.O6GpiiET.AAWjF6fH = new ArrayList(Arrays.asList(stackTraceElementArr));
    }

    @Override // defpackage.UI_a6
    public final String pCMOplmOO(Context context, String str, View view) {
        return ezDzCv6(context, str, view, null);
    }

    @Override // defpackage.UI_a6
    public final String ul9uLJUM(Context context) {
        return "19";
    }

    @Override // defpackage.UI_a6
    public final void whjgU(MotionEvent motionEvent) {
        UI_iu0 whjgU = this.ETXmI.whjgU();
        if (whjgU != null) {
            try {
                whjgU.QVd7WzeM(motionEvent);
            } catch (ju0 e) {
                this.LyrUgTu.ezDzCv6(e.ADIKda, -1L, e);
            }
        }
    }
}
