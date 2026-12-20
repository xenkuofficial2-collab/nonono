package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.Surface;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class Graphics_YhKCKO03 implements ScrollCaptureCallback {
    public final DCBStKz UgSSdblux;
    public final GLRender_qv0 ezDzCv6;
    public final fREUByvd f6rOkeW;
    public final AW1fgN l844Z;
    public final Graphics_x1Yof7A ul9uLJUM;
    public final ulLZ5hwB whjgU;

    public Graphics_YhKCKO03(fREUByvd freubyvd, ulLZ5hwB ullz5hwb, AW1fgN aW1fgN, GLRender_qv0 qv0Var, Graphics_x1Yof7A x1yof7a) {
        this.f6rOkeW = freubyvd;
        this.whjgU = ullz5hwb;
        this.ezDzCv6 = qv0Var;
        this.ul9uLJUM = x1yof7a;
        this.l844Z = new AW1fgN(aW1fgN.ADIKda.rGxYDgGQl(nLeylGa.AAWjF6fH));
        this.UgSSdblux = new DCBStKz(ullz5hwb.whjgU(), new hj4jAKiC6(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        if (r9 == r5) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(Graphics_YhKCKO03 yhKCKO03, ScrollCaptureSession scrollCaptureSession, ulLZ5hwB ullz5hwb, ZoQjxgQI zoQjxgQI) {
        jVHS7 jvhs7;
        int i;
        cHVQD chvqd;
        int i2;
        int i3;
        PoseTrack_b2K87u b2k87u;
        ScrollCaptureSession scrollCaptureSession2;
        int i4;
        ulLZ5hwB ullz5hwb2;
        int i5;
        int Nz1TwXGk;
        int Nz1TwXGk2;
        Surface surface;
        Surface surface2;
        Surface surface3;
        if (zoQjxgQI instanceof jVHS7) {
            jvhs7 = (jVHS7) zoQjxgQI;
            int i6 = jvhs7.wZgCypW;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                jvhs7.wZgCypW = i6 - Integer.MIN_VALUE;
                Object obj = jvhs7.yzolvGg;
                i = jvhs7.wZgCypW;
                chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i2 = ullz5hwb.whjgU;
                    i3 = ullz5hwb.ul9uLJUM;
                    DCBStKz dCBStKz = yhKCKO03.UgSSdblux;
                    jvhs7.ADIKda = scrollCaptureSession;
                    jvhs7.AAWjF6fH = ullz5hwb;
                    jvhs7.QVd7WzeM = i2;
                    jvhs7.ETXmI = i3;
                    jvhs7.wZgCypW = 1;
                    int i7 = dCBStKz.f6rOkeW;
                    if (i2 > i3) {
                        MLInfer_w0AmcI.K9OlLG(lwH0w.AAWjF6fH("Expected min=", i2, " ≤ max=", i3));
                        return null;
                    }
                    int Ads_i8 = i3 - i2;
                    if (Ads_i8 > i7) {
                        MLInfer_w0AmcI.K9OlLG(lwH0w.AAWjF6fH("Expected range (", Ads_i8, ") to be ≤ viewportSize=", i7));
                        return null;
                    }
                    float f = i2;
                    float f2 = dCBStKz.whjgU;
                    Object obj2 = RHta768t.f6rOkeW;
                    if (f < f2 || i3 > i7 + f2) {
                        Object whjgU = dCBStKz.whjgU((f < f2 ? i2 : i3 - i7) - f2, jvhs7);
                        if (whjgU != chvqd) {
                            whjgU = obj2;
                        }
                        if (whjgU == chvqd) {
                            obj2 = whjgU;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i4 = jvhs7.ETXmI;
                        i5 = jvhs7.QVd7WzeM;
                        ullz5hwb2 = jvhs7.AAWjF6fH;
                        scrollCaptureSession2 = UI_tHwGk9.wG8XtF(jvhs7.ADIKda);
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        DCBStKz dCBStKz2 = yhKCKO03.UgSSdblux;
                        Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i5 - ModelVideoImportPipeline.JYycKj(dCBStKz2.whjgU), 0, dCBStKz2.f6rOkeW);
                        DCBStKz dCBStKz3 = yhKCKO03.UgSSdblux;
                        Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i4 - ModelVideoImportPipeline.JYycKj(dCBStKz3.whjgU), 0, dCBStKz3.f6rOkeW);
                        int UI_i9 = ullz5hwb2.f6rOkeW;
                        int i10 = ullz5hwb2.ezDzCv6;
                        if (Nz1TwXGk != Nz1TwXGk2) {
                            return ulLZ5hwB.l844Z;
                        }
                        surface = scrollCaptureSession2.getSurface();
                        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                        try {
                            lockHardwareCanvas.save();
                            lockHardwareCanvas.translate(-UI_i9, -Nz1TwXGk);
                            ulLZ5hwB ullz5hwb3 = yhKCKO03.whjgU;
                            lockHardwareCanvas.translate(-ullz5hwb3.f6rOkeW, -ullz5hwb3.whjgU);
                            yhKCKO03.ul9uLJUM.getRootView().draw(lockHardwareCanvas);
                            surface3 = scrollCaptureSession2.getSurface();
                            surface3.unlockCanvasAndPost(lockHardwareCanvas);
                            int JYycKj = ModelVideoImportPipeline.JYycKj(yhKCKO03.UgSSdblux.whjgU);
                            return new ulLZ5hwB(UI_i9, Nz1TwXGk + JYycKj, i10, Nz1TwXGk2 + JYycKj);
                        } catch (Throwable th) {
                            surface2 = scrollCaptureSession2.getSurface();
                            surface2.unlockCanvasAndPost(lockHardwareCanvas);
                            throw th;
                        }
                    }
                    int i11 = jvhs7.ETXmI;
                    int i12 = jvhs7.QVd7WzeM;
                    ulLZ5hwB ullz5hwb4 = jvhs7.AAWjF6fH;
                    ScrollCaptureSession wG8XtF = UI_tHwGk9.wG8XtF(jvhs7.ADIKda);
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i2 = i12;
                    ullz5hwb = ullz5hwb4;
                    i3 = i11;
                    scrollCaptureSession = wG8XtF;
                }
                b2k87u = PoseTrack_b2K87u.YjE2wtb2;
                jvhs7.ADIKda = scrollCaptureSession;
                jvhs7.AAWjF6fH = ullz5hwb;
                jvhs7.QVd7WzeM = i2;
                jvhs7.ETXmI = i3;
                jvhs7.wZgCypW = 2;
                if (EffectDef_gFtJR2g0.A05T2PMh(jvhs7.getContext()).QVd7WzeM(b2k87u, jvhs7) != chvqd) {
                    scrollCaptureSession2 = scrollCaptureSession;
                    i4 = i3;
                    ullz5hwb2 = ullz5hwb;
                    i5 = i2;
                    DCBStKz dCBStKz22 = yhKCKO03.UgSSdblux;
                    Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i5 - ModelVideoImportPipeline.JYycKj(dCBStKz22.whjgU), 0, dCBStKz22.f6rOkeW);
                    DCBStKz dCBStKz32 = yhKCKO03.UgSSdblux;
                    Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i4 - ModelVideoImportPipeline.JYycKj(dCBStKz32.whjgU), 0, dCBStKz32.f6rOkeW);
                    int i92 = ullz5hwb2.f6rOkeW;
                    int i102 = ullz5hwb2.ezDzCv6;
                    if (Nz1TwXGk != Nz1TwXGk2) {
                    }
                }
                return chvqd;
            }
        }
        jvhs7 = new jVHS7(yhKCKO03, zoQjxgQI);
        Object obj3 = jvhs7.yzolvGg;
        i = jvhs7.wZgCypW;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
        b2k87u = PoseTrack_b2K87u.YjE2wtb2;
        jvhs7.ADIKda = scrollCaptureSession;
        jvhs7.AAWjF6fH = ullz5hwb;
        jvhs7.QVd7WzeM = i2;
        jvhs7.ETXmI = i3;
        jvhs7.wZgCypW = 2;
        if (EffectDef_gFtJR2g0.A05T2PMh(jvhs7.getContext()).QVd7WzeM(b2k87u, jvhs7) != chvqd) {
        }
        return chvqd;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        EffectDef_kpF3wsvz.udFZ2CUi(this.l844Z, kmmhgfU.AAWjF6fH, null, new YxwFqnhGZ(this, runnable, null, 11), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi(this.l844Z, null, null, new S0zrp61M(this, scrollCaptureSession, rect, consumer, null, 2), 3);
        udFZ2CUi.ETXmI(new PoseTrack_mJxlXbh(8, cancellationSignal));
        cancellationSignal.setOnCancelListener(new wAO6mxyhJ(0, udFZ2CUi));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(PoseTrack_uoUWWh.yzolvGg(this.whjgU));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.UgSSdblux.whjgU = TimelineKeyframeEngine.ezDzCv6;
        ((DataModel_V5wTnZ) this.ezDzCv6.ADIKda).setValue(Boolean.TRUE);
        runnable.run();
    }
}
