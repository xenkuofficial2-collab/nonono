package defpackage;

import java.Ads_io.Closeable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* loaded from: classes2.dex */
public final class Net_uu0 implements Closeable {
    public z81 AAWjF6fH;
    public t21 ADIKda;
    public HttpURLConnection QVd7WzeM;

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HttpURLConnection httpURLConnection = this.QVd7WzeM;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public final HttpURLConnection f6rOkeW(z81 z81Var) {
        this.ADIKda = new un(24);
        this.AAWjF6fH = z81Var;
        ((Integer) this.ADIKda.mo308f6rOkeW()).getClass();
        z81 z81Var2 = this.AAWjF6fH;
        z81Var2.getClass();
        Set set = Net_ds.LyrUgTu;
        un unVar = h32.YjE2wtb2.VqSO4Lt;
        int intValue = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JYycKj)).intValue();
        URL url = new URL(z81Var2.whjgU);
        int i = 0;
        while (true) {
            i++;
            if (i > 20) {
                Analytics_hLre3N.ETXmI("Too many redirects (20)");
                return null;
            }
            URLConnection openConnection = url.openConnection();
            openConnection.setConnectTimeout(intValue);
            openConnection.setReadTimeout(intValue);
            if (!(openConnection instanceof HttpURLConnection)) {
                Analytics_hLre3N.ETXmI("Invalid protocol.");
                return null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            Net_jv1 jv1Var = new Net_jv1();
            jv1Var.f6rOkeW(httpURLConnection, null);
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            jv1Var.whjgU(httpURLConnection, responseCode);
            if (responseCode / 100 != 3) {
                this.QVd7WzeM = httpURLConnection;
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (headerField == null) {
                Analytics_hLre3N.ETXmI("Missing Location header in redirect");
                return null;
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (protocol == null) {
                Analytics_hLre3N.ETXmI("Protocol Net_is null");
                return null;
            }
            if (!protocol.equals("http") && !protocol.equals("https")) {
                Analytics_hLre3N.ETXmI("Unsupported scheme: ".concat(protocol));
                return null;
            }
            String concat = "Redirecting to ".concat(headerField);
            int i2 = s90.whjgU;
            s90.ezDzCv6(concat);
            httpURLConnection.disconnect();
            url = url2;
        }
    }
}
