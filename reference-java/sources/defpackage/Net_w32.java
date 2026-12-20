package defpackage;

import android.content.Context;
import java.Ads_io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Net_w32 implements t90 {
    public final String AAWjF6fH;
    public final Context ADIKda;
    public String QVd7WzeM;

    public Net_w32(Context context, String str) {
        this.ADIKda = context;
        this.AAWjF6fH = str;
    }

    public final void ezDzCv6(Exception exc, String str) {
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(str.length() + 32 + String.valueOf(message).length());
        sb.append("Error while parsing ping URL: ");
        sb.append(str);
        sb.append(". ");
        sb.append(message);
        s90.HFMOOd6dn(sb.toString());
        bn.HFMOOd6dn(this.ADIKda).QVd7WzeM(exc, "HttpUrlPinger.pingUrl", ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bIZI8uXQb)).intValue() / 100.0f);
    }

    public final d32 f6rOkeW(String str, HashMap hashMap) {
        d32 d32Var = d32.QVd7WzeM;
        d32 d32Var2 = d32.AAWjF6fH;
        if (str != null) {
            qc qcVar = PoseTrack_tc.HFMOOd6dn;
            g5 g5Var = g5.l844Z;
            if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() || !str.isEmpty()) {
                if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kcpmEQ)).booleanValue() || !Ads_k3.HFMOOd6dn.ezDzCv6) {
                    try {
                        StringBuilder sb = new StringBuilder(str.length() + 13);
                        sb.append("Pinging URL: ");
                        sb.append(str);
                        s90.ezDzCv6(sb.toString());
                        HttpURLConnection httpURLConnection = (HttpURLConnection) whjgU(str).openConnection();
                        try {
                            pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                            String str2 = this.AAWjF6fH;
                            httpURLConnection.setConnectTimeout(60000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setReadTimeout(60000);
                            if (str2 != null) {
                                httpURLConnection.setRequestProperty("User-Agent", str2);
                            }
                            httpURLConnection.setUseCaches(false);
                            if (hashMap != null) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                            }
                            Net_jv1 jv1Var = new Net_jv1();
                            jv1Var.f6rOkeW(httpURLConnection, null);
                            int responseCode = httpURLConnection.getResponseCode();
                            jv1Var.whjgU(httpURLConnection, responseCode);
                            if (responseCode >= 200 && responseCode < 300) {
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.i7IS6EX)).booleanValue()) {
                                    this.QVd7WzeM = httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                                }
                                d32Var2 = d32.ADIKda;
                                httpURLConnection.disconnect();
                                return d32Var2;
                            }
                            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 54 + str.length());
                            sb2.append("Received non-success response code ");
                            sb2.append(responseCode);
                            sb2.append(" from pinging URL: ");
                            sb2.append(str);
                            s90.HFMOOd6dn(sb2.toString());
                            if (responseCode == 502) {
                                d32Var2 = d32Var;
                            }
                            httpURLConnection.disconnect();
                            return d32Var2;
                        } catch (Throwable th) {
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    } catch (IOException e) {
                        e = e;
                        String message = e.getMessage();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + str.length() + 27);
                        sb3.append("Error while pinging URL: ");
                        sb3.append(str);
                        sb3.append(". ");
                        sb3.append(message);
                        s90.HFMOOd6dn(sb3.toString());
                        return d32Var;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        d32Var = d32Var2;
                        ezDzCv6(e, str);
                        return d32Var;
                    } catch (RuntimeException e3) {
                        e = e3;
                        String message2 = e.getMessage();
                        StringBuilder sb32 = new StringBuilder(String.valueOf(message2).length() + str.length() + 27);
                        sb32.append("Error while pinging URL: ");
                        sb32.append(str);
                        sb32.append(". ");
                        sb32.append(message2);
                        s90.HFMOOd6dn(sb32.toString());
                        return d32Var;
                    } catch (MalformedURLException e4) {
                        e = e4;
                        d32Var = d32Var2;
                        ezDzCv6(e, str);
                        return d32Var;
                    }
                }
            }
        }
        return d32Var2;
    }

    @Override // defpackage.t90
    public final d32 rj2oTU(String str) {
        return f6rOkeW(str, null);
    }

    public final URL whjgU(String str) {
        URL url = null;
        try {
            url = new URI(str).toURL();
        } catch (IllegalArgumentException e) {
            e = e;
            ezDzCv6(e, str);
        } catch (MalformedURLException e2) {
            e = e2;
            ezDzCv6(e, str);
        } catch (URISyntaxException e3) {
            ezDzCv6(e3, str);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UgSSdblux)).booleanValue()) {
                try {
                    s90.ezDzCv6("Attempting to parse components, encode, and reconstruct URI.");
                    URL url2 = new URL(str);
                    URI uri = new URI(url2.getProtocol(), url2.getUserInfo(), url2.getHost(), url2.getPort(), url2.getPath(), url2.getQuery(), url2.getRef());
                    url = uri.toURL();
                    String obj = uri.toString();
                    StringBuilder sb = new StringBuilder(str.length() + Token.EXPORT + obj.length());
                    sb.append("Successfully constructed URL after component encoding via new URI(parts).toURL() for original: \"");
                    sb.append(str);
                    sb.append("\" -> encoded URI: ");
                    sb.append(obj);
                    s90.ezDzCv6(sb.toString());
                } catch (IllegalArgumentException | MalformedURLException | URISyntaxException e4) {
                    ezDzCv6(e4, str);
                }
            }
        }
        if (url != null) {
            return url;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 47);
        sb2.append("Falling back to direct new URL(\"");
        sb2.append(str);
        sb2.append("\") constructor.");
        s90.ezDzCv6(sb2.toString());
        return new URL(str);
    }
}
