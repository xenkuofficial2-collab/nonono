package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes.dex */
public abstract class WorkMgr_a5z3AswZ0 {
    public static void f6rOkeW(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            int i3 = SystemForegroundService.LyrUgTu;
            wDcZsq.getClass();
        } catch (SecurityException unused2) {
            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
            int i4 = SystemForegroundService.LyrUgTu;
            wDcZsq2.getClass();
        }
    }
}
