package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.alluka.keyflawx.playback.FrameStepManager;
import com.alluka.keyflawx.playback.PreviewSyncController;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class utwUmQi implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger;
        if (UI_f3UpLYpsfx.IIZXRTC) {
            return;
        }
        Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
        boolean Ads_z = false;
        if (GKq38MfC == null || GKq38MfC.isFinishing() || GKq38MfC.isDestroyed()) {
            UI_f3UpLYpsfx.be1UVu8 = false;
            return;
        }
        boolean z2 = q24bbNs0.VjuiSz15.get() || ((atomicInteger = VideoFileProbe.HFMOOd6dn) != null && atomicInteger.get() > 0);
        if (z2 != UI_f3UpLYpsfx.be1UVu8) {
            UI_f3UpLYpsfx.be1UVu8 = z2;
            UI_f3UpLYpsfx.be1UVu8 = z2;
            v459UqRFrH v459uqrfrh = new v459UqRFrH(GKq38MfC, z2);
            if (SpeIa36AK.GNJJJSAf(Looper.myLooper(), Looper.getMainLooper())) {
                v459uqrfrh.run();
            } else {
                new Handler(Looper.getMainLooper()).post(v459uqrfrh);
            }
        }
        boolean VjuiSz15 = PreviewSyncController.VjuiSz15();
        if (VjuiSz15) {
            NVU1I76T CGCJaHsiIM = FrameStepManager.CGCJaHsiIM();
            if (CGCJaHsiIM != null && CGCJaHsiIM.pCMOplmOO()) {
                Ads_z = true;
            }
            if (!Ads_z) {
                UI_f3UpLYpsfx.c3kDDFvK3();
            }
        } else {
            if (FrameStepManager.VjuiSz15) {
                FrameStepManager.gF9zmS4();
            }
            LinkedHashMap linkedHashMap = NcQeFSyUU.VjuiSz15;
            UI_f3UpLYpsfx.c3kDDFvK3();
        }
        UI_f3UpLYpsfx.sJLpDVHI.postDelayed(this, Ads_z ? 2000L : !VjuiSz15 ? 1000L : 450L);
    }
}
