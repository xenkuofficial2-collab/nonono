package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class dc0 {
    public final Context f6rOkeW;
    public Graphics_o35Jb whjgU;

    public dc0(Context context) {
        this.f6rOkeW = context;
    }

    public final void f6rOkeW(z30 z30Var) {
        ServiceInfo serviceInfo;
        Graphics_o35Jb o35jb = this.whjgU;
        Context context = (Context) o35jb.QVd7WzeM;
        if (o35jb.j8bBm6Bc()) {
            PoseTrack_m6rBuRHqC.rDKpR1();
            z30Var.ul9uLJUM(0);
            return;
        }
        int i = o35jb.AAWjF6fH;
        if (i == 1) {
            PoseTrack_m6rBuRHqC.IexGxNR();
            z30Var.ul9uLJUM(3);
            return;
        }
        if (i == 3) {
            PoseTrack_m6rBuRHqC.IexGxNR();
            z30Var.ul9uLJUM(3);
            return;
        }
        PoseTrack_m6rBuRHqC.rDKpR1();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            o35jb.AAWjF6fH = 0;
            PoseTrack_m6rBuRHqC.rDKpR1();
            z30Var.ul9uLJUM(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", Token.CATCH).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    w wVar = new w(o35jb, z30Var);
                    o35jb.LyrUgTu = wVar;
                    try {
                        if (context.bindService(intent2, wVar, 1)) {
                            PoseTrack_m6rBuRHqC.rDKpR1();
                            return;
                        }
                        PoseTrack_m6rBuRHqC.IexGxNR();
                        o35jb.AAWjF6fH = 0;
                        z30Var.ul9uLJUM(1);
                        return;
                    } catch (SecurityException unused) {
                        PoseTrack_m6rBuRHqC.IexGxNR();
                        o35jb.AAWjF6fH = 0;
                        z30Var.ul9uLJUM(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        PoseTrack_m6rBuRHqC.IexGxNR();
        o35jb.AAWjF6fH = 0;
        z30Var.ul9uLJUM(2);
    }
}
