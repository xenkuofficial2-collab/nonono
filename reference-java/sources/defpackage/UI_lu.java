package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class UI_lu implements UI_a6 {
    public final GLRender_qv0 AAWjF6fH;
    public final Context ADIKda;

    public UI_lu(Context context, vQk05GH vqk05gh) {
        GLRender_qv0 qv0Var;
        this.ADIKda = context;
        qc qcVar = PoseTrack_tc.BzgPQ;
        g5 g5Var = g5.l844Z;
        int intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
        int i = 4;
        int i2 = intValue != 1 ? intValue != 3 ? 3 : 4 : 2;
        dw0 wDcZsq = ew0.wDcZsq();
        float floatValue = ((Float) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.hpecdqBCZ)).floatValue();
        wDcZsq.whjgU();
        ((ew0) wDcZsq.AAWjF6fH).rDKpR1(floatValue);
        ew0 ew0Var = (ew0) wDcZsq.ezDzCv6();
        fw0 lfEweIeJ = gw0.lfEweIeJ();
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.KFVXOEM)).booleanValue();
        lfEweIeJ.whjgU();
        ((gw0) lfEweIeJ.AAWjF6fH).Nz1TwXGk(booleanValue);
        long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.QcPIEQ)).longValue();
        lfEweIeJ.whjgU();
        ((gw0) lfEweIeJ.AAWjF6fH).IexGxNR(longValue);
        gw0 gw0Var = (gw0) lfEweIeJ.ezDzCv6();
        yv0 ICM9sxe = zv0.ICM9sxe();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).nxY6Wnl(i2);
        int intValue2 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.JiFoXN1)).intValue();
        if (intValue2 == 1) {
            i = 2;
        } else if (intValue2 != 3) {
            i = 3;
        }
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).vnhhF08tq(i);
        String str = vqk05gh.ADIKda;
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).YjE2wtb2(str);
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).udFZ2CUi(3);
        boolean booleanValue2 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.fhnNz6)).booleanValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).nccOKIk2y(booleanValue2);
        boolean booleanValue3 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.txjLFkfK)).booleanValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).efpUr(booleanValue3);
        boolean booleanValue4 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Ia2SOCR)).booleanValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).wG8XtF(booleanValue4);
        boolean booleanValue5 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kwUGX)).booleanValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).BeCsUfuE(booleanValue5);
        boolean Ads_z = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.y3OWt)).intValue() == -1;
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).Nz1TwXGk(Ads_z);
        long intValue3 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.XhH81k9D)).intValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).j8bBm6Bc(intValue3);
        long longValue2 = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.KWsiwx2xp)).longValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).rDKpR1(longValue2);
        long intValue4 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.a38pU)).intValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).JDp16(intValue4);
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).wDcZsq(ew0Var);
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).lfEweIeJ(gw0Var);
        boolean booleanValue6 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.tfOBee)).booleanValue();
        ICM9sxe.whjgU();
        ((zv0) ICM9sxe.AAWjF6fH).IexGxNR(booleanValue6);
        zv0 zv0Var = (zv0) ICM9sxe.ezDzCv6();
        jq jqVar = kq.f6rOkeW;
        synchronized (GLRender_qv0.QVd7WzeM) {
            try {
                if (GLRender_qv0.ETXmI == null) {
                    GLRender_qv0.ETXmI = new GLRender_qv0(context, jqVar, zv0Var);
                }
                qv0Var = GLRender_qv0.ETXmI;
            } finally {
            }
        }
        this.AAWjF6fH = qv0Var;
        ax0 ax0Var = ((xv0) qv0Var.ADIKda).f6rOkeW;
        synchronized (ax0Var) {
            try {
                if (ax0Var.l844Z != null) {
                    return;
                }
                Set set = (Set) ax0Var.whjgU.ul9uLJUM();
                ArrayList arrayList = new ArrayList(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xw0) it.next()).f6rOkeW());
                }
                f11 f11Var = (f11) ax0Var.ul9uLJUM.ul9uLJUM();
                h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.udFZ2CUi(arrayList), xUr1Qlpx.kYyJL6z, ax0Var.ezDzCv6);
                f11Var.l844Z(2, vnhhF08tq);
                ax0Var.l844Z = vnhhF08tq;
                Iterator it2 = ((Set) ax0Var.f6rOkeW.ul9uLJUM()).iterator();
                while (it2.hasNext()) {
                    ((xw0) it2.next()).f6rOkeW();
                }
                if (ax0Var.l844Z != null) {
                } else {
                    throw null;
                }
            } finally {
            }
        }
    }

    @Override // defpackage.UI_a6
    public final String ADIKda(Context context, View view, Activity activity) {
        String num;
        xv0 xv0Var = (xv0) this.AAWjF6fH.ADIKda;
        ow0 ow0Var = xv0Var.l844Z;
        f11 f11Var = xv0Var.ul9uLJUM;
        pfhQSRUnJ f6rOkeW = f11Var.f6rOkeW(4);
        boolean Ads_z = xv0Var.ETXmI;
        ax0 ax0Var = xv0Var.f6rOkeW;
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(Ads_z ? PoseTrack_fr1.w1oFEcp8(ax0Var.f6rOkeW()) : ax0Var.f6rOkeW(), new UI_gj(xv0Var, context, view, activity, 7), t71.ADIKda);
        try {
            try {
                try {
                    f6rOkeW.f6rOkeW();
                    num = (String) nxY6Wnl.get(xv0Var.UgSSdblux, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    f6rOkeW.whjgU(e);
                    num = "";
                } catch (Throwable th) {
                    f6rOkeW.whjgU(th);
                    throw th;
                }
            } catch (ExecutionException e2) {
                Throwable th2 = e2;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                f6rOkeW.whjgU(th2);
                num = Integer.toString(3);
            } catch (TimeoutException unused) {
                if (Ads_z) {
                    nxY6Wnl.cancel(false);
                }
                f11Var.whjgU(57);
                num = Integer.toString(17);
            }
            f6rOkeW.ezDzCv6();
            ow0Var.ul9uLJUM();
            return num;
        } catch (Throwable th3) {
            f6rOkeW.ezDzCv6();
            ow0Var.ul9uLJUM();
            throw th3;
        }
    }

    @Override // defpackage.UI_a6
    public final void HFMOOd6dn(View view) {
    }

    @Override // defpackage.UI_a6
    public final String UgSSdblux(Context context) {
        return this.AAWjF6fH.kYyJL6z(context);
    }

    @Override // defpackage.UI_a6
    public final String ezDzCv6(Context context, String str, View view, Activity activity) {
        return this.AAWjF6fH.u7AVZt5(context, str, view);
    }

    @Override // defpackage.UI_a6
    public final void f6rOkeW(int i, int i2, int i3) {
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        Context context = this.ADIKda;
        long j = i3;
        MotionEvent obtain = MotionEvent.obtain(0L, j, 0, pj0.whjgU(context, i), pj0.K9OlLG(context.getResources().getDisplayMetrics(), i2), 0);
        GLRender_qv0 qv0Var = this.AAWjF6fH;
        qv0Var.wG8XtF(obtain);
        obtain.recycle();
        MotionEvent obtain2 = MotionEvent.obtain(0L, j, 2, pj0.K9OlLG(context.getResources().getDisplayMetrics(), i), pj0.K9OlLG(context.getResources().getDisplayMetrics(), i2), 0);
        qv0Var.wG8XtF(obtain2);
        obtain2.recycle();
        MotionEvent obtain3 = MotionEvent.obtain(0L, j, 1, pj0.K9OlLG(context.getResources().getDisplayMetrics(), i), pj0.K9OlLG(context.getResources().getDisplayMetrics(), i2), 0);
        qv0Var.wG8XtF(obtain3);
        obtain3.recycle();
    }

    @Override // defpackage.UI_a6
    public final void l844Z(StackTraceElement[] stackTraceElementArr) {
        GLRender_qv0 qv0Var = this.AAWjF6fH;
        List asList = Arrays.asList(stackTraceElementArr);
        UI_b11 b11Var = ((xv0) qv0Var.ADIKda).ezDzCv6.whjgU;
        synchronized (b11Var) {
            ArrayList arrayList = b11Var.f6rOkeW;
            arrayList.clear();
            arrayList.addAll(asList);
        }
    }

    @Override // defpackage.UI_a6
    public final String pCMOplmOO(Context context, String str, View view) {
        return this.AAWjF6fH.u7AVZt5(context, str, view);
    }

    @Override // defpackage.UI_a6
    public final String ul9uLJUM(Context context) {
        return this.AAWjF6fH.kYyJL6z(context);
    }

    @Override // defpackage.UI_a6
    public final void whjgU(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.AAWjF6fH.wG8XtF(motionEvent);
    }
}
