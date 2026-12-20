package defpackage;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class er {
    public long whjgU;
    public final long f6rOkeW = TimeUnit.MILLISECONDS.toNanos(((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bZnQgG)).longValue());
    public boolean ezDzCv6 = true;

    public final void f6rOkeW(SurfaceTexture surfaceTexture, Graphics_cr crVar) {
        if (crVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (!this.ezDzCv6) {
            long j = timestamp - this.whjgU;
            if (Math.abs(j) < this.f6rOkeW) {
                return;
            }
        }
        this.ezDzCv6 = false;
        this.whjgU = timestamp;
        UI_d22.ETXmI.post(new UI_yq(crVar, 3));
    }
}
