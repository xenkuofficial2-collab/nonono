package com.alluka.keyflawx.playback;

import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.foundation.X5PRUel;
import androidx.compose.foundation.iPX7E8r;
import defpackage.Ag92vGOx1;
import defpackage.FYyWAWKx;
import defpackage.HtnQgChI;
import defpackage.NVU1I76T;
import defpackage.OeH2scV0n;
import defpackage.V5wTnZ;
import defpackage.aXXR203aB;
import defpackage.f3UpLYpsfx;
import defpackage.fz3a4;
import defpackage.hUwKQA0KD;
import defpackage.j7erPF;
import defpackage.l9NrQ9;
import defpackage.lZL2CQe;
import defpackage.lpDEzQ097;
import defpackage.rfDOEE8y6;
import defpackage.wiscaxPx;
import defpackage.xxxBs8;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class FrameStepManager {
    public static Context CGCJaHsiIM;
    public static Object GNJJJSAf;
    public static boolean VjuiSz15;
    public static V5wTnZ gF9zmS4;

    public static final NVU1I76T CGCJaHsiIM() {
        Object obj = GNJJJSAf;
        if (obj instanceof NVU1I76T) {
            return (NVU1I76T) obj;
        }
        return null;
    }

    public static final void GKq38MfC() {
        try {
            boolean z = VjuiSz15;
            VjuiSz15 = !z;
            V5wTnZ v5wTnZ = gF9zmS4;
            if (v5wTnZ == null) {
                v5wTnZ = lpDEzQ097.Nz1TwXGk(0);
                gF9zmS4 = v5wTnZ;
            }
            if (v5wTnZ != null) {
                v5wTnZ.setValue(!z ? 1 : 0);
            }
            Context GNJJJSAf2 = GNJJJSAf();
            if (GNJJJSAf2 != null) {
                c3kDDFvK3(GNJJJSAf2, 35L);
                new Handler(Looper.getMainLooper()).post(new HtnQgChI(GNJJJSAf2, !z ? "Frame-Step Jog Mode: ON" : "Frame-Step Jog Mode: OFF", 0));
            }
            f3UpLYpsfx.sJLpDVHI.post(new rfDOEE8y6(8));
        } catch (Throwable unused) {
        }
    }

    public static Context GNJJJSAf() {
        Context context = CGCJaHsiIM;
        if (context != null) {
            return context;
        }
        try {
            Context context2 = aXXR203aB.f6rOkeW;
            if (context2 != null) {
                CGCJaHsiIM = context2;
                return context2;
            }
        } catch (Throwable unused) {
        }
        try {
            Application currentApplication = ActivityThread.currentApplication();
            if (currentApplication == null) {
                return null;
            }
            CGCJaHsiIM = currentApplication;
            return currentApplication;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static final void UHRdfFZU(int i) {
        try {
            Object obj = GNJJJSAf;
            NVU1I76T nvu1i76t = obj instanceof NVU1I76T ? (NVU1I76T) obj : null;
            if (nvu1i76t == null) {
                return;
            }
            if (nvu1i76t.pCMOplmOO()) {
                nvu1i76t.AAWjF6fH();
            }
            int UgSSdblux = nvu1i76t.UgSSdblux() + i;
            if (UgSSdblux < 0) {
                UgSSdblux = 0;
            } else {
                int i2 = nvu1i76t.ETXmI;
                if (i2 > 0 && UgSSdblux > i2) {
                    UgSSdblux = i2;
                }
            }
            nvu1i76t.yzolvGg(UgSSdblux);
        } catch (Throwable unused) {
        }
    }

    public static final long VjuiSz15() {
        NVU1I76T CGCJaHsiIM2 = CGCJaHsiIM();
        if (CGCJaHsiIM2 == null) {
            return -1L;
        }
        try {
            return CGCJaHsiIM2.HFMOOd6dn();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static final xxxBs8 attachClickModifier(xxxBs8 xxxbs8, fz3a4 fz3a4Var, hUwKQA0KD huwkqa0kd, boolean z, wiscaxPx wiscaxpx, OeH2scV0n oeH2scV0n, int i) {
        try {
            if (oeH2scV0n instanceof FYyWAWKx) {
                j7erPF j7erpf = ((FYyWAWKx) oeH2scV0n).nccOKIk2y;
                captureShutterState(j7erpf);
                MotionBlurLayerManager.captureShutterState(j7erpf);
            } else if ((oeH2scV0n instanceof l9NrQ9) && ((l9NrQ9) oeH2scV0n).ADIKda == 17) {
                new WeakReference(oeH2scV0n);
                MotionBlurLayerManager.UHRdfFZU((l9NrQ9) oeH2scV0n);
                xxxBs8 xxxbs82 = xxxbs8 == null ? Ag92vGOx1.f6rOkeW : xxxbs8;
                if (fz3a4Var != null && huwkqa0kd != null) {
                    xxxbs82 = iPX7E8r.f6rOkeW(xxxbs82, fz3a4Var, huwkqa0kd);
                }
                return xxxbs82.l844Z(new CombinedClickableElement(oeH2scV0n, lZL2CQe.VjuiSz15, fz3a4Var, true));
            }
        } catch (Throwable unused) {
        }
        return X5PRUel.UgSSdblux(xxxbs8, fz3a4Var, huwkqa0kd, z, wiscaxpx, oeH2scV0n, i);
    }

    public static final xxxBs8 attachSimpleClickModifier(xxxBs8 xxxbs8, boolean z, String str, wiscaxPx wiscaxpx, OeH2scV0n oeH2scV0n, int i) {
        try {
            if (oeH2scV0n instanceof FYyWAWKx) {
                j7erPF j7erpf = ((FYyWAWKx) oeH2scV0n).nccOKIk2y;
                captureShutterState(j7erpf);
                MotionBlurLayerManager.captureShutterState(j7erpf);
            }
        } catch (Throwable unused) {
        }
        return X5PRUel.HFMOOd6dn(xxxbs8, z, str, wiscaxpx, oeH2scV0n, i);
    }

    public static void c3kDDFvK3(Context context, long j) {
        try {
            Object systemService = context.getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(j);
            }
        } catch (Throwable unused) {
        }
    }

    public static final void captureShutterState(j7erPF j7erpf) {
        if (j7erpf != null) {
            new WeakReference(j7erpf);
        }
    }

    public static final void gF9zmS4() {
        if (VjuiSz15) {
            VjuiSz15 = false;
            try {
                V5wTnZ v5wTnZ = gF9zmS4;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(0);
                }
            } catch (Throwable unused) {
            }
            f3UpLYpsfx.sJLpDVHI.post(new rfDOEE8y6(8));
        }
    }

    public static final void observeFrameStepMode() {
        try {
            V5wTnZ v5wTnZ = gF9zmS4;
            if (v5wTnZ == null) {
                v5wTnZ = lpDEzQ097.Nz1TwXGk(0);
                gF9zmS4 = v5wTnZ;
            }
            if (v5wTnZ != null) {
                v5wTnZ.getValue();
            }
        } catch (Throwable unused) {
        }
    }

    public static final void setPlaybackController(Object obj) {
        GNJJJSAf = obj;
        PlaybackScrubHelper.setPlaybackController(obj);
    }
}
