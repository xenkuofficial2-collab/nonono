package defpackage;

import android.webkit.ConsoleMessage;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class xs {
    public static final /* synthetic */ int[] f6rOkeW;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        f6rOkeW = iArr;
        try {
            iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6rOkeW[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6rOkeW[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6rOkeW[ConsoleMessage.MessageLevel.TIP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6rOkeW[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
