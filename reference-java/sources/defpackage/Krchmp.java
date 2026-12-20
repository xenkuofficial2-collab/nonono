package defpackage;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class Krchmp {
    public static final qlTxumot1 f6rOkeW;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        f6rOkeW = lowerCase.equals("robolectric") ? new qlTxumot1() : null;
    }
}
