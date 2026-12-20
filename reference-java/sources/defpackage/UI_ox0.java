package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class UI_ox0 implements UI_ix0 {
    public final zv0 HFMOOd6dn;
    public final cw0 UgSSdblux;
    public final jr1 ezDzCv6;
    public final ExecutorService f6rOkeW;
    public final jr1 l844Z;
    public final UI_t01 ul9uLJUM;
    public final jr1 whjgU;

    public UI_ox0(ExecutorService executorService, jr1 jr1Var, jr1 jr1Var2, UI_t01 t01Var, jr1 jr1Var3, cw0 cw0Var, zv0 zv0Var) {
        this.f6rOkeW = executorService;
        this.whjgU = jr1Var;
        this.ezDzCv6 = jr1Var2;
        this.ul9uLJUM = t01Var;
        this.l844Z = jr1Var3;
        this.UgSSdblux = cw0Var;
        this.HFMOOd6dn = zv0Var;
    }

    @Override // defpackage.UI_ix0
    public final h2YQEP HFMOOd6dn(Context context, String str, View view) {
        jr1 jr1Var = this.l844Z;
        HashMap ezDzCv6 = this.ul9uLJUM.ezDzCv6();
        rx0 rx0Var = (rx0) jr1Var.ul9uLJUM();
        synchronized (rx0Var) {
            try {
                InputEvent inputEvent = rx0Var.whjgU;
                if (inputEvent != null) {
                    ezDzCv6.put("evt", inputEvent);
                }
                MotionEvent motionEvent = rx0Var.ezDzCv6;
                if (motionEvent != null) {
                    ezDzCv6.put("Ads_nv", motionEvent);
                }
                ezDzCv6.put("oe", rx0Var.ul9uLJUM);
                ArrayDeque arrayDeque = rx0Var.f6rOkeW;
                ezDzCv6.put("ro", arrayDeque.toArray(new qx0[arrayDeque.size()]));
                rx0Var.ul9uLJUM = new px0();
                arrayDeque.clear();
                MotionEvent motionEvent2 = rx0Var.ezDzCv6;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                    rx0Var.ezDzCv6 = null;
                }
                rx0Var.whjgU = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.UgSSdblux.ul9uLJUM();
        context.getClass();
        ujaf4f.ETXmI = context;
        ujaf4f.yzolvGg = view;
        ujaf4f.LyrUgTu = null;
        ujaf4f.wZgCypW = str;
        ujaf4f.K9OlLG = ezDzCv6;
        ujaf4f.qLct9R1Ik = iw0.QVd7WzeM;
        p3 OOSfM96gc = g4.OOSfM96gc();
        OOSfM96gc.getClass();
        ujaf4f.VqSO4Lt = OOSfM96gc;
        return ((tx0) ujaf4f.K9OlLG().f6rOkeW.ul9uLJUM()).f6rOkeW();
    }

    @Override // defpackage.UI_ix0
    public final h2YQEP UgSSdblux(Context context) {
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.UgSSdblux.ul9uLJUM();
        ujaf4f.ETXmI = context;
        ujaf4f.K9OlLG = this.ul9uLJUM.f6rOkeW();
        p3 OOSfM96gc = g4.OOSfM96gc();
        OOSfM96gc.getClass();
        ujaf4f.VqSO4Lt = OOSfM96gc;
        ujaf4f.qLct9R1Ik = iw0.ADIKda;
        return ((tx0) ujaf4f.K9OlLG().f6rOkeW.ul9uLJUM()).f6rOkeW();
    }

    @Override // defpackage.UI_ix0
    public final void ezDzCv6(InputEvent inputEvent) {
        rx0 rx0Var = (rx0) this.l844Z.ul9uLJUM();
        synchronized (rx0Var) {
            try {
                rx0Var.whjgU = inputEvent;
                if (inputEvent instanceof MotionEvent) {
                    MotionEvent motionEvent = (MotionEvent) inputEvent;
                    if (motionEvent.getAction() == 1) {
                        rx0Var.ezDzCv6 = MotionEvent.obtain(motionEvent);
                    }
                    rx0Var.ul9uLJUM.f6rOkeW(motionEvent);
                    ArrayDeque arrayDeque = rx0Var.f6rOkeW;
                    if (arrayDeque.size() >= 6) {
                        arrayDeque.remove();
                    }
                    arrayDeque.add(new qx0(motionEvent));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UI_ix0
    public final String f6rOkeW() {
        return "1.960507516";
    }

    @Override // defpackage.UI_ix0
    public final int l844Z() {
        return 2;
    }

    @Override // defpackage.UI_ix0
    public final h2YQEP ul9uLJUM() {
        return PoseTrack_fr1.IexGxNR(new Ads_xk0(7, this), this.f6rOkeW);
    }

    @Override // defpackage.UI_ix0
    public final h2YQEP whjgU(Context context, View view, Activity activity) {
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.UgSSdblux.ul9uLJUM();
        context.getClass();
        ujaf4f.ETXmI = context;
        ujaf4f.yzolvGg = view;
        ujaf4f.LyrUgTu = activity;
        ujaf4f.wZgCypW = true != this.HFMOOd6dn.VIhQS3() ? "" : null;
        ujaf4f.K9OlLG = this.ul9uLJUM.whjgU(context, view);
        p3 OOSfM96gc = g4.OOSfM96gc();
        OOSfM96gc.getClass();
        ujaf4f.VqSO4Lt = OOSfM96gc;
        ujaf4f.qLct9R1Ik = iw0.AAWjF6fH;
        return ((tx0) ujaf4f.K9OlLG().f6rOkeW.ul9uLJUM()).f6rOkeW();
    }
}
