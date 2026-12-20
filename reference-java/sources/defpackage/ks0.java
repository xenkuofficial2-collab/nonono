package defpackage;

import android.os.Handler;

/* loaded from: classes2.dex */
public final class ks0 implements fs0 {
    public static ks0 ul9uLJUM;
    public es0 ezDzCv6;
    public float f6rOkeW;
    public bs0 whjgU;

    public static ks0 f6rOkeW() {
        if (ul9uLJUM == null) {
            ks0 ks0Var = new ks0();
            ks0Var.f6rOkeW = TimelineKeyframeEngine.ezDzCv6;
            ul9uLJUM = ks0Var;
        }
        return ul9uLJUM;
    }

    @Override // defpackage.fs0
    public final void whjgU(boolean Ads_z) {
        if (Ads_z) {
            PoseTrack_ys0.UgSSdblux.getClass();
            PoseTrack_ys0.whjgU();
            return;
        }
        PoseTrack_ys0.UgSSdblux.getClass();
        Handler handler = PoseTrack_ys0.pCMOplmOO;
        if (handler != null) {
            handler.removeCallbacks(PoseTrack_ys0.AAWjF6fH);
            PoseTrack_ys0.pCMOplmOO = null;
        }
    }
}
