package defpackage;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes.dex */
public final class WorkMgr_FedBq implements Runnable {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Parcelable ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public WorkMgr_FedBq(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.yzolvGg = systemForegroundService;
        this.AAWjF6fH = i;
        this.ETXmI = notification;
        this.QVd7WzeM = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        int i2 = this.AAWjF6fH;
        Parcelable parcelable = this.ETXmI;
        Object obj = this.yzolvGg;
        int i3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((n3M2wu) obj).AAWjF6fH.ezDzCv6(i2, i3, (Bundle) parcelable);
                break;
            default:
                SystemForegroundService systemForegroundService = (SystemForegroundService) obj;
                Notification notification = (Notification) parcelable;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 31) {
                    if (i4 < 29) {
                        systemForegroundService.startForeground(i2, notification);
                        break;
                    } else {
                        W5dNCV5n.f6rOkeW(systemForegroundService, i2, notification, i3);
                        break;
                    }
                } else {
                    WorkMgr_a5z3AswZ0.f6rOkeW(systemForegroundService, i2, notification, i3);
                    break;
                }
        }
    }

    public WorkMgr_FedBq(n3M2wu n3m2wu, int i, int i2, Bundle bundle) {
        this.yzolvGg = n3m2wu;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = bundle;
    }
}
