package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public final class Net_dn1 extends hc1 implements mr1 {
    public final String K9OlLG;
    public int LjzdkTaiR;
    public final int LyrUgTu;
    public InputStream O6GpiiET;
    public final AssetMgmt_rZXh6A5 VqSO4Lt;
    public long kYyJL6z;
    public final AssetMgmt_rZXh6A5 qLct9R1Ik;
    public HttpURLConnection rGxYDgGQl;
    public ek1 rj2oTU;
    public long u7AVZt5;
    public boolean v1apS;
    public final int wZgCypW;
    public final boolean yzolvGg;

    public /* synthetic */ Net_dn1(String str, int i, int i2, boolean Ads_z, AssetMgmt_rZXh6A5 rzxh6a5) {
        super(true);
        this.K9OlLG = str;
        this.LyrUgTu = i;
        this.wZgCypW = i2;
        this.yzolvGg = Ads_z;
        this.VqSO4Lt = rzxh6a5;
        this.qLct9R1Ik = new AssetMgmt_rZXh6A5(29);
    }

    public final URL AAWjF6fH(URL url, String str) {
        if (str == null) {
            throw new jp1("Null location redirect", 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new jp1("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), 2001, 1);
            }
            if (this.yzolvGg || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb = new StringBuilder(cJndfciT.efpUr(String.valueOf(protocol2).length() + 40, 1, protocol));
            sb.append("Disallowed cross-protocol redirect (");
            sb.append(protocol2);
            sb.append(" to ");
            sb.append(protocol);
            sb.append(")");
            throw new jp1(sb.toString(), 2001, 1);
        } catch (MalformedURLException e) {
            throw new jp1(e, 2001, 1);
        }
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.kYyJL6z;
            if (j != -1) {
                long j2 = j - this.u7AVZt5;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.O6GpiiET;
            String str = to0.f6rOkeW;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.u7AVZt5 += read;
                ezDzCv6(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            String str2 = to0.f6rOkeW;
            throw jp1.f6rOkeW(e, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        try {
            InputStream inputStream = this.O6GpiiET;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = to0.f6rOkeW;
                    throw new jp1(e, 2000, 3);
                }
            }
        } finally {
            this.O6GpiiET = null;
            wZgCypW();
            if (this.v1apS) {
                this.v1apS = false;
                l844Z();
            }
            this.rGxYDgGQl = null;
            this.rj2oTU = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HttpURLConnection HFMOOd6dn(URL url, long j, long j2, boolean Ads_z, boolean z2, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.LyrUgTu);
        httpURLConnection.setReadTimeout(this.wZgCypW);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.VqSO4Lt.rj2oTU());
        hashMap.putAll(this.qLct9R1Ik.rj2oTU());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j == 0) {
            if (j2 == -1) {
                sb = null;
                if (sb != null) {
                    httpURLConnection.setRequestProperty("Range", sb);
                }
                str = this.K9OlLG;
                if (str != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str);
                }
                httpURLConnection.setRequestProperty("Accept-Encoding", true == Ads_z ? "identity" : "gzip");
                httpURLConnection.setInstanceFollowRedirects(z2);
                httpURLConnection.setDoOutput(false);
                int i = ek1.UgSSdblux;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                return httpURLConnection;
            }
            j = 0;
        }
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j, "bytes=", "-");
        if (j2 != -1) {
            VqSO4Lt.append((j + j2) - 1);
        }
        sb = VqSO4Lt.toString();
        if (sb != null) {
        }
        str = this.K9OlLG;
        if (str != null) {
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true == Ads_z ? "identity" : "gzip");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(false);
        int i2 = ek1.UgSSdblux;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        HttpURLConnection httpURLConnection = this.rGxYDgGQl;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        ek1 ek1Var = this.rj2oTU;
        if (ek1Var != null) {
            return ek1Var.f6rOkeW;
        }
        return null;
    }

    @Override // defpackage.th1
    public final Map pCMOplmOO() {
        HttpURLConnection httpURLConnection = this.rGxYDgGQl;
        return httpURLConnection == null ? r51.ETXmI : new rm1(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01c4 A[Catch: IOException -> 0x01ce, TRY_LEAVE, TryCatch #7 {IOException -> 0x01ce, blocks: (B:27:0x01bc, B:29:0x01c4), top: B:26:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b3  */
    @Override // defpackage.th1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ul9uLJUM(ek1 ek1Var) {
        Net_dn1 dn1Var;
        HttpURLConnection httpURLConnection;
        long j;
        long parseLong;
        long j2;
        String group;
        Net_dn1 dn1Var2 = this;
        dn1Var2.rj2oTU = ek1Var;
        dn1Var2.u7AVZt5 = 0L;
        dn1Var2.kYyJL6z = 0L;
        f6rOkeW(ek1Var);
        try {
            Thread currentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? currentThread.getId() : currentThread.threadId()));
            Uri uri = ek1Var.f6rOkeW;
            long j3 = ek1Var.ul9uLJUM;
            long j4 = ek1Var.ezDzCv6;
            URL url = new URL(uri.toString());
            long j5 = ek1Var.ezDzCv6;
            long j6 = ek1Var.ul9uLJUM;
            long j7 = j4;
            boolean Ads_z = false;
            try {
                if (dn1Var2.yzolvGg) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        if (i > 20) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 20);
                            sb.append("Too many redirects: ");
                            sb.append(i2);
                            throw new jp1(new NoRouteToHostException(sb.toString()), 2001, 1);
                        }
                        dn1Var = this;
                        HttpURLConnection HFMOOd6dn = dn1Var.HFMOOd6dn(url, j5, j6, Ads_z, false, ek1Var.whjgU);
                        int responseCode = HFMOOd6dn.getResponseCode();
                        String headerField = HFMOOd6dn.getHeaderField("Location");
                        if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                            httpURLConnection = HFMOOd6dn;
                            break;
                        }
                        HFMOOd6dn.disconnect();
                        url = dn1Var.AAWjF6fH(url, headerField);
                        i = i2;
                        Ads_z = false;
                    }
                } else {
                    httpURLConnection = dn1Var2.HFMOOd6dn(url, j5, j6, false, true, ek1Var.whjgU);
                    dn1Var = this;
                }
                dn1Var.rGxYDgGQl = httpURLConnection;
                dn1Var.LjzdkTaiR = httpURLConnection.getResponseCode();
                httpURLConnection.getResponseMessage();
                int i3 = dn1Var.LjzdkTaiR;
                if (i3 < 200 || i3 > 299) {
                    httpURLConnection.getHeaderFields();
                    if (dn1Var.LjzdkTaiR == 416) {
                        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
                        Pattern pattern = yr1.f6rOkeW;
                        if (!TextUtils.isEmpty(headerField2)) {
                            Matcher matcher = yr1.whjgU.matcher(headerField2);
                            if (matcher.matches()) {
                                String group2 = matcher.group(1);
                                group2.getClass();
                                j = Long.parseLong(group2);
                                if (j7 == j) {
                                    dn1Var.v1apS = true;
                                    whjgU(ek1Var);
                                    if (j3 != -1) {
                                        return j3;
                                    }
                                    return 0L;
                                }
                            }
                        }
                        j = -1;
                        if (j7 == j) {
                        }
                    }
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    try {
                        if (errorStream != null) {
                            g61.f6rOkeW(errorStream);
                        } else {
                            String str = to0.f6rOkeW;
                        }
                    } catch (IOException unused) {
                        String str2 = to0.f6rOkeW;
                    }
                    dn1Var.wZgCypW();
                    throw new kq1(dn1Var.LjzdkTaiR, dn1Var.LjzdkTaiR == 416 ? new ui1() : null);
                }
                httpURLConnection.getContentType();
                if (dn1Var.LjzdkTaiR != 200 || j7 == 0) {
                    j7 = 0;
                }
                boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
                if (equalsIgnoreCase) {
                    dn1Var.kYyJL6z = j3;
                } else if (j3 != -1) {
                    dn1Var.kYyJL6z = j3;
                } else {
                    String headerField3 = httpURLConnection.getHeaderField("Content-Length");
                    String headerField4 = httpURLConnection.getHeaderField("Content-Range");
                    Pattern pattern2 = yr1.f6rOkeW;
                    if (!TextUtils.isEmpty(headerField3)) {
                        try {
                            parseLong = Long.parseLong(headerField3);
                        } catch (NumberFormatException unused2) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(headerField3).length() + 28);
                            sb2.append("Unexpected Content-Length [");
                            sb2.append(headerField3);
                            sb2.append("]");
                            EffectDef_ZbzY8.A05T2PMh(sb2.toString());
                        }
                        if (!TextUtils.isEmpty(headerField4)) {
                            Matcher matcher2 = yr1.f6rOkeW.matcher(headerField4);
                            if (matcher2.matches()) {
                                try {
                                    group = matcher2.group(2);
                                    try {
                                    } catch (NumberFormatException unused3) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(headerField4).length() + 27);
                                        sb3.append("Unexpected Content-Range [");
                                        sb3.append(headerField4);
                                        sb3.append("]");
                                        EffectDef_ZbzY8.A05T2PMh(sb3.toString());
                                        dn1Var.kYyJL6z = parseLong == j2 ? parseLong - j7 : j2;
                                        dn1Var.O6GpiiET = httpURLConnection.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        dn1Var.v1apS = true;
                                        whjgU(ek1Var);
                                        if (j7 != 0) {
                                        }
                                        return dn1Var.kYyJL6z;
                                    }
                                } catch (NumberFormatException unused4) {
                                    j2 = -1;
                                }
                                if (group == null) {
                                    throw null;
                                }
                                long parseLong2 = Long.parseLong(group);
                                String group3 = matcher2.group(1);
                                if (group3 == null) {
                                    throw null;
                                }
                                j2 = -1;
                                long parseLong3 = (parseLong2 - Long.parseLong(group3)) + 1;
                                if (parseLong < 0) {
                                    parseLong = parseLong3;
                                } else if (parseLong != parseLong3) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(headerField3).length() + 25 + String.valueOf(headerField4).length() + 1);
                                    sb4.append("Inconsistent headers [");
                                    sb4.append(headerField3);
                                    sb4.append("] [");
                                    sb4.append(headerField4);
                                    sb4.append("]");
                                    EffectDef_ZbzY8.EdgpIq(sb4.toString());
                                    parseLong = Math.max(parseLong, parseLong3);
                                }
                                dn1Var.kYyJL6z = parseLong == j2 ? parseLong - j7 : j2;
                            }
                        }
                        j2 = -1;
                        dn1Var.kYyJL6z = parseLong == j2 ? parseLong - j7 : j2;
                    }
                    parseLong = -1;
                    if (!TextUtils.isEmpty(headerField4)) {
                    }
                    j2 = -1;
                    dn1Var.kYyJL6z = parseLong == j2 ? parseLong - j7 : j2;
                }
                try {
                    dn1Var.O6GpiiET = httpURLConnection.getInputStream();
                    if (equalsIgnoreCase) {
                        dn1Var.O6GpiiET = new GZIPInputStream(dn1Var.O6GpiiET);
                    }
                    dn1Var.v1apS = true;
                    whjgU(ek1Var);
                    if (j7 != 0) {
                        try {
                            byte[] bArr = new byte[4096];
                            long j8 = j7;
                            while (j8 > 0) {
                                int min = (int) Math.min(j8, 4096L);
                                InputStream inputStream = dn1Var.O6GpiiET;
                                String str3 = to0.f6rOkeW;
                                int read = inputStream.read(bArr, 0, min);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new jp1(new InterruptedIOException(), 2000, 1);
                                }
                                if (read == -1) {
                                    throw new jp1();
                                }
                                j8 -= read;
                                dn1Var.ezDzCv6(read);
                            }
                        } catch (IOException e) {
                            dn1Var.wZgCypW();
                            if (e instanceof jp1) {
                                throw ((jp1) e);
                            }
                            throw new jp1(e, 2000, 1);
                        }
                    }
                    return dn1Var.kYyJL6z;
                } catch (IOException e2) {
                    dn1Var.wZgCypW();
                    throw new jp1(e2, 2000, 1);
                }
            } catch (IOException e3) {
                e = e3;
                dn1Var2 = this;
                dn1Var2.wZgCypW();
                throw jp1.f6rOkeW(e, 1);
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    public final void wZgCypW() {
        HttpURLConnection httpURLConnection = this.rGxYDgGQl;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                EffectDef_ZbzY8.VIhQS3("Unexpected error while disconnecting", e);
            }
        }
    }
}
