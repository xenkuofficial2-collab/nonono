package defpackage;

import java.Ads_io.IOException;
import java.Ads_io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes2.dex */
public class jp1 extends ui1 {
    public final int AAWjF6fH;

    public jp1(IOException iOException, int i, int i2) {
        super(i == 2000 ? i2 != 1 ? 2000 : 2001 : i, iOException);
        this.AAWjF6fH = i2;
    }

    public static jp1 f6rOkeW(IOException iOException, int i) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !EffectDef_p54LN8d.tGbU5au(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new yo1("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007, 1) : new jp1(iOException, i2, i);
    }

    public jp1() {
        this.AAWjF6fH = 1;
    }

    public jp1(String str, int i, int i2) {
        super(str, i == 2000 ? i2 != 1 ? 2000 : 2001 : i);
        this.AAWjF6fH = i2;
    }

    public jp1(String str, IOException iOException, int i, int i2) {
        super(str, iOException, i == 2000 ? i2 != 1 ? 2000 : 2001 : i);
        this.AAWjF6fH = i2;
    }
}
