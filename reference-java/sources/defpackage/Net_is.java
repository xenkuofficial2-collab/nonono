package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.Ads_io.EOFException;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes2.dex */
public final class Net_is extends hc1 implements mr1 {
    public final String K9OlLG;
    public long LjzdkTaiR;
    public final int LyrUgTu;
    public int O6GpiiET;
    public final AssetMgmt_rZXh6A5 VqSO4Lt;
    public final ConcurrentHashMap.KeySetView efpUr;
    public long kYyJL6z;
    public int nccOKIk2y;
    public HttpURLConnection qLct9R1Ik;
    public boolean rGxYDgGQl;
    public InputStream rj2oTU;
    public long u7AVZt5;
    public long v1apS;
    public final int wZgCypW;
    public final hs yzolvGg;
    public static final Pattern wG8XtF = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference YjE2wtb2 = new AtomicReference();

    public Net_is(String str, rs rsVar, int i, int i2, int i3) {
        super(true);
        this.yzolvGg = new hs(this);
        this.efpUr = ConcurrentHashMap.newKeySet();
        PoseTrack_ATPsxy9L.IexGxNR(true ^ TextUtils.isEmpty(str));
        this.K9OlLG = str;
        this.VqSO4Lt = new AssetMgmt_rZXh6A5(29);
        this.LyrUgTu = i;
        this.wZgCypW = i2;
        this.nccOKIk2y = i3;
        if (rsVar != null) {
            LyrUgTu(rsVar);
        }
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        try {
            if (this.kYyJL6z != this.v1apS) {
                AtomicReference atomicReference = YjE2wtb2;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j = this.kYyJL6z;
                    long j2 = this.v1apS;
                    if (j == j2) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int read = this.rj2oTU.read(bArr2, 0, (int) Math.min(j2 - j, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (read == -1) {
                        throw new EOFException();
                    }
                    this.kYyJL6z += read;
                    ezDzCv6(read);
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.LjzdkTaiR;
            if (j3 != -1) {
                long j4 = j3 - this.u7AVZt5;
                if (j4 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j4);
            }
            int read2 = this.rj2oTU.read(bArr, i, i2);
            if (read2 == -1) {
                if (this.LjzdkTaiR != -1) {
                    throw new EOFException();
                }
                return -1;
            }
            this.u7AVZt5 += read2;
            ezDzCv6(read2);
            return read2;
        } catch (IOException e) {
            throw new jp1(e, 2000, 2);
        }
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        ConcurrentHashMap.KeySetView keySetView = this.efpUr;
        try {
            InputStream inputStream = this.rj2oTU;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new jp1(e, 2000, 3);
                }
            }
        } finally {
            this.rj2oTU = null;
            HFMOOd6dn();
            if (this.rGxYDgGQl) {
                this.rGxYDgGQl = false;
                l844Z();
            }
            keySetView.clear();
        }
    }

    public final void HFMOOd6dn() {
        HttpURLConnection httpURLConnection = this.qLct9R1Ik;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (RuntimeException unused) {
                int i = s90.whjgU;
                s90.l844Z();
            }
            this.qLct9R1Ik = null;
        }
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        HttpURLConnection httpURLConnection = this.qLct9R1Ik;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // defpackage.th1
    public final Map pCMOplmOO() {
        HttpURLConnection httpURLConnection = this.qLct9R1Ik;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x028b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025d A[Catch: IOException -> 0x003d, TryCatch #3 {IOException -> 0x003d, blocks: (B:3:0x000c, B:4:0x001e, B:6:0x0026, B:8:0x0034, B:9:0x0040, B:10:0x0058, B:12:0x005e, B:19:0x0088, B:21:0x00ab, B:22:0x00d1, B:23:0x00d6, B:37:0x010c, B:93:0x0250, B:95:0x025d, B:97:0x026e, B:103:0x0277, B:104:0x0284, B:107:0x028b, B:108:0x0292, B:113:0x0293, B:114:0x02b0), top: B:2:0x000c }] */
    @Override // defpackage.th1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ul9uLJUM(ek1 ek1Var) {
        long j;
        int i;
        int responseCode;
        String headerField;
        int responseCode2;
        long parseLong;
        String headerField2;
        long j2 = 0;
        this.u7AVZt5 = 0L;
        this.kYyJL6z = 0L;
        try {
            Uri uri = ek1Var.f6rOkeW;
            long j3 = ek1Var.ul9uLJUM;
            long j4 = ek1Var.ezDzCv6;
            URL url = new URL(uri.toString());
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                long j5 = j2;
                if (i2 > 20) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 20);
                    sb.append("Too many redirects: ");
                    sb.append(i3);
                    throw new NoRouteToHostException(sb.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.yzolvGg);
                }
                httpURLConnection.setConnectTimeout(this.LyrUgTu);
                httpURLConnection.setReadTimeout(this.wZgCypW);
                for (Map.Entry entry : this.VqSO4Lt.rj2oTU().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int i4 = (j4 > j5 ? 1 : (j4 == j5 ? 0 : -1));
                if (i4 != 0) {
                    j = j4;
                } else if (j3 != -1) {
                    j = j5;
                } else {
                    i = i4;
                    httpURLConnection.setRequestProperty("User-Agent", this.K9OlLG);
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        this.qLct9R1Ik = httpURLConnection;
                        try {
                            responseCode2 = httpURLConnection.getResponseCode();
                            this.O6GpiiET = responseCode2;
                            if (responseCode2 >= 200 || responseCode2 > 299) {
                                this.qLct9R1Ik.getHeaderFields();
                                HFMOOd6dn();
                                int i5 = this.O6GpiiET;
                                String str = to0.f6rOkeW;
                                kq1 kq1Var = new kq1(i5, null);
                                if (this.O6GpiiET == 416) {
                                    throw kq1Var;
                                }
                                kq1Var.initCause(new ui1());
                                throw kq1Var;
                            }
                            if (responseCode2 != 200 || i == 0) {
                                j4 = j5;
                            }
                            this.v1apS = j4;
                            if (j3 != -1) {
                                this.LjzdkTaiR = j3;
                            } else {
                                HttpURLConnection httpURLConnection2 = this.qLct9R1Ik;
                                String headerField3 = httpURLConnection2.getHeaderField("Content-Length");
                                if (!TextUtils.isEmpty(headerField3)) {
                                    try {
                                        parseLong = Long.parseLong(headerField3);
                                    } catch (NumberFormatException unused) {
                                        String LyrUgTu = lwH0w.LyrUgTu("Unexpected Content-Length [", headerField3, "]", new StringBuilder(String.valueOf(headerField3).length() + 28));
                                        int i6 = s90.whjgU;
                                        s90.ul9uLJUM(LyrUgTu);
                                    }
                                    headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                                    if (!TextUtils.isEmpty(headerField2)) {
                                        Matcher matcher = wG8XtF.matcher(headerField2);
                                        if (matcher.find()) {
                                            try {
                                                long parseLong2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                                if (parseLong < j5) {
                                                    parseLong = parseLong2;
                                                } else if (parseLong != parseLong2) {
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(headerField3).length() + 25 + String.valueOf(headerField2).length() + 1);
                                                    sb2.append("Inconsistent headers [");
                                                    sb2.append(headerField3);
                                                    sb2.append("] [");
                                                    sb2.append(headerField2);
                                                    sb2.append("]");
                                                    String sb3 = sb2.toString();
                                                    int i7 = s90.whjgU;
                                                    s90.HFMOOd6dn(sb3);
                                                    parseLong = Math.max(parseLong, parseLong2);
                                                }
                                            } catch (NumberFormatException unused2) {
                                                String LyrUgTu2 = lwH0w.LyrUgTu("Unexpected Content-Range [", headerField2, "]", new StringBuilder(String.valueOf(headerField2).length() + 27));
                                                int Ads_i8 = s90.whjgU;
                                                s90.ul9uLJUM(LyrUgTu2);
                                            }
                                        }
                                    }
                                    this.LjzdkTaiR = parseLong != -1 ? parseLong - this.v1apS : -1L;
                                }
                                parseLong = -1;
                                headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                                if (!TextUtils.isEmpty(headerField2)) {
                                }
                                this.LjzdkTaiR = parseLong != -1 ? parseLong - this.v1apS : -1L;
                            }
                            try {
                                this.rj2oTU = this.qLct9R1Ik.getInputStream();
                                this.rGxYDgGQl = true;
                                whjgU(ek1Var);
                                return this.LjzdkTaiR;
                            } catch (IOException e) {
                                HFMOOd6dn();
                                throw new jp1(e, 2000, 1);
                            }
                        } catch (IOException e2) {
                            HFMOOd6dn();
                            throw new jp1("Unable to connect to ".concat(ek1Var.f6rOkeW.toString()), e2, 2000, 1);
                        }
                    }
                    headerField = httpURLConnection.getHeaderField("Location");
                    httpURLConnection.disconnect();
                    if (headerField != null) {
                        throw new ProtocolException("Null location redirect");
                    }
                    URL url2 = new URL(url, headerField);
                    String protocol = url2.getProtocol();
                    if (!"https".equals(protocol) && !"http".equals(protocol)) {
                        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                    }
                    url = url2;
                    i2 = i3;
                    j2 = j5;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 7);
                sb4.append("bytes=");
                long j6 = j;
                sb4.append(j6);
                sb4.append("-");
                String sb5 = sb4.toString();
                if (j3 != -1) {
                    long j7 = (j6 + j3) - 1;
                    i = i4;
                    StringBuilder sb6 = new StringBuilder(sb5.length() + String.valueOf(j7).length());
                    sb6.append(sb5);
                    sb6.append(j7);
                    sb5 = sb6.toString();
                } else {
                    i = i4;
                }
                httpURLConnection.setRequestProperty("Range", sb5);
                httpURLConnection.setRequestProperty("User-Agent", this.K9OlLG);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 300) {
                    this.qLct9R1Ik = httpURLConnection;
                    responseCode2 = httpURLConnection.getResponseCode();
                    this.O6GpiiET = responseCode2;
                    if (responseCode2 >= 200) {
                    }
                    this.qLct9R1Ik.getHeaderFields();
                    HFMOOd6dn();
                    int UI_i52 = this.O6GpiiET;
                    String str2 = to0.f6rOkeW;
                    kq1 kq1Var2 = new kq1(UI_i52, null);
                    if (this.O6GpiiET == 416) {
                    }
                }
                headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField != null) {
                }
            }
        } catch (IOException e3) {
            throw new jp1("Unable to connect to ".concat(ek1Var.f6rOkeW.toString()), e3, 2000, 1);
        }
    }
}
