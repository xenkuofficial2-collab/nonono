package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class e7 {
    public static final String[] l844Z = {"android:establish_vpn_service", "android:establish_vpn_manager"};
    public long ezDzCv6;
    public long f6rOkeW;
    public boolean ul9uLJUM;
    public long whjgU;

    public static e7 f6rOkeW(Context context, Executor executor) {
        String[] strArr = l844Z;
        e7 e7Var = new e7();
        e7Var.f6rOkeW = 0L;
        e7Var.whjgU = 0L;
        e7Var.ezDzCv6 = -1L;
        e7Var.ul9uLJUM = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ((AppOpsManager) context.getSystemService("appops")).startWatchingActive(strArr, executor, new z6(0, e7Var));
            } catch (IllegalArgumentException | NoSuchMethodError unused) {
            }
        }
        return e7Var;
    }
}
