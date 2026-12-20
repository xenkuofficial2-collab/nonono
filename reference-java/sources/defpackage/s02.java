package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* loaded from: classes2.dex */
public final class s02 {
    public static final s02 ezDzCv6;
    public final String f6rOkeW;
    public final l10 whjgU;

    static {
        new s02("");
        ezDzCv6 = new s02("preload");
    }

    public s02(String str) {
        l10 l10Var;
        LogSessionId logSessionId;
        this.f6rOkeW = str;
        if (Build.VERSION.SDK_INT >= 31) {
            l10Var = new l10(22);
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            l10Var.AAWjF6fH = logSessionId;
        } else {
            l10Var = null;
        }
        this.whjgU = l10Var;
    }
}
