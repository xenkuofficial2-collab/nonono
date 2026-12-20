package defpackage;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes2.dex */
public final class ojGSIEdkY {
    public static volatile float ezDzCv6 = -1.0f;
    public static final Object l844Z = new Object();
    public static volatile long ul9uLJUM;
    public boolean f6rOkeW;
    public float whjgU;

    public static float whjgU(Context context) {
        qc qcVar = PoseTrack_tc.OfgwsMjT;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (!booleanValue) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return TimelineKeyframeEngine.ezDzCv6;
            }
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            return streamMaxVolume == 0 ? TimelineKeyframeEngine.ezDzCv6 : audioManager.getStreamVolume(3) / streamMaxVolume;
        }
        h32 h32Var = h32.YjE2wtb2;
        h32Var.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.JHrN3W)).intValue();
        if (ezDzCv6 != -1.0f && currentTimeMillis - ul9uLJUM < intValue) {
            return ezDzCv6;
        }
        synchronized (l844Z) {
            try {
                h32Var.QVd7WzeM.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                if (ezDzCv6 != -1.0f && currentTimeMillis2 - ul9uLJUM < intValue) {
                    return ezDzCv6;
                }
                AudioManager audioManager2 = (AudioManager) context.getSystemService("audio");
                if (audioManager2 == null) {
                    ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
                    ul9uLJUM = currentTimeMillis2;
                    return TimelineKeyframeEngine.ezDzCv6;
                }
                int streamMaxVolume2 = audioManager2.getStreamMaxVolume(3);
                int streamVolume = audioManager2.getStreamVolume(3);
                if (streamMaxVolume2 != 0) {
                    f = streamVolume / streamMaxVolume2;
                }
                ezDzCv6 = f;
                ul9uLJUM = currentTimeMillis2;
                return ezDzCv6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized float f6rOkeW() {
        synchronized (this) {
            float f = this.whjgU;
            if (f >= TimelineKeyframeEngine.ezDzCv6) {
                return f;
            }
            return 1.0f;
        }
    }
}
