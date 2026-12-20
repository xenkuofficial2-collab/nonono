package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.MxOrvpb7;
import defpackage.mpQR3S;
import defpackage.w6epFAJOX;
import defpackage.xj0x3;
import defpackage.z71;
import defpackage.zSahf;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends zSahf {
    public static final /* synthetic */ int LyrUgTu = 0;
    public Handler AAWjF6fH;
    public mpQR3S ETXmI;
    public boolean QVd7WzeM;
    public NotificationManager yzolvGg;

    static {
        MxOrvpb7.A05T2PMh("SystemFgService");
    }

    public final void f6rOkeW() {
        this.AAWjF6fH = new Handler(Looper.getMainLooper());
        this.yzolvGg = (NotificationManager) getApplicationContext().getSystemService("notification");
        mpQR3S mpqr3s = new mpQR3S(getApplicationContext());
        this.ETXmI = mpqr3s;
        if (mpqr3s.VqSO4Lt != null) {
            MxOrvpb7.wDcZsq().getClass();
        } else {
            mpqr3s.VqSO4Lt = this;
        }
    }

    @Override // defpackage.zSahf, android.app.Service
    public final void onCreate() {
        super.onCreate();
        f6rOkeW();
    }

    @Override // defpackage.zSahf, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.ETXmI.UgSSdblux();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = false;
        if (this.QVd7WzeM) {
            MxOrvpb7.wDcZsq().getClass();
            this.ETXmI.UgSSdblux();
            f6rOkeW();
            this.QVd7WzeM = false;
        }
        if (intent == null) {
            return 3;
        }
        mpQR3S mpqr3s = this.ETXmI;
        mpqr3s.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            MxOrvpb7 wDcZsq = MxOrvpb7.wDcZsq();
            Objects.toString(intent);
            wDcZsq.getClass();
            mpqr3s.AAWjF6fH.f6rOkeW(new z71(mpqr3s, intent.getStringExtra("KEY_WORKSPEC_ID"), z, 5));
            mpqr3s.l844Z(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            mpqr3s.l844Z(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            MxOrvpb7.wDcZsq().getClass();
            SystemForegroundService systemForegroundService = mpqr3s.VqSO4Lt;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.QVd7WzeM = true;
            MxOrvpb7.wDcZsq().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        MxOrvpb7 wDcZsq2 = MxOrvpb7.wDcZsq();
        Objects.toString(intent);
        wDcZsq2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        w6epFAJOX w6epfajox = mpqr3s.ADIKda;
        UUID fromString = UUID.fromString(stringExtra);
        w6epfajox.getClass();
        w6epfajox.ul9uLJUM.f6rOkeW(new xj0x3(w6epfajox, fromString));
        return 3;
    }
}
