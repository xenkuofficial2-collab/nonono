package defpackage;

import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final class n3R36x extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n3R36x(Throwable th) {
        super(lwH0w.LyrUgTu("Unexpected ", r0, r1, new StringBuilder(r1.length() + r0.length() + 11)), th);
        String simpleName = th.getClass().getSimpleName();
        String concat = th.getMessage() != null ? ": ".concat(String.valueOf(th.getMessage())) : "";
    }
}
