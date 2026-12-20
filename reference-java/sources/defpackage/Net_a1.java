package defpackage;

import java.Ads_io.FilterInputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public final class Net_a1 extends FilterInputStream {
    public final HttpURLConnection ADIKda;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Net_a1(HttpURLConnection httpURLConnection) {
        super(r0);
        InputStream errorStream;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        this.ADIKda = httpURLConnection;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        this.ADIKda.disconnect();
    }
}
