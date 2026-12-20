package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
public abstract class DjrdD {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("WakeLocks");
    }

    public static final PowerManager.WakeLock f6rOkeW(Context context, String str) {
        context.getClass();
        Object systemService = context.getApplicationContext().getSystemService("power");
        systemService.getClass();
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (HOTD7UK30.f6rOkeW) {
        }
        newWakeLock.getClass();
        return newWakeLock;
    }
}
