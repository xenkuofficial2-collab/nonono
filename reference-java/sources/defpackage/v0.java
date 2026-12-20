package defpackage;

import android.util.Log;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class v0 {
    public static final boolean f6rOkeW = Log.isLoggable("Volley", 2);
    public static final String whjgU = v0.class.getName();

    public static void f6rOkeW(String str, Object... objArr) {
        if (f6rOkeW) {
            whjgU(str, objArr);
        }
    }

    public static void whjgU(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                break;
            }
            if (!stackTrace[i].getClassName().equals(whjgU)) {
                String className = stackTrace[i].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                String substring2 = substring.substring(substring.lastIndexOf(36) + 1);
                String methodName = stackTrace[i].getMethodName();
                StringBuilder sb = new StringBuilder(substring2.length() + 1 + String.valueOf(methodName).length());
                sb.append(substring2);
                sb.append(".");
                sb.append(methodName);
                break;
            }
            i++;
        }
        Locale locale = Locale.US;
        Thread.currentThread().getId();
    }
}
