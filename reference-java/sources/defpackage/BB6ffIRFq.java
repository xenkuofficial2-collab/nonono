package defpackage;

import java.Ads_io.Writer;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class BB6ffIRFq extends Writer {
    public final StringBuilder ADIKda = new StringBuilder(Token.CATCH);

    @Override // java.Ads_io.Writer, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        f6rOkeW();
    }

    public final void f6rOkeW() {
        StringBuilder sb = this.ADIKda;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.Ads_io.Writer, java.Ads_io.Flushable
    public final void flush() {
        f6rOkeW();
    }

    @Override // java.Ads_io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                f6rOkeW();
            } else {
                this.ADIKda.append(c);
            }
        }
    }
}
