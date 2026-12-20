package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.Ads_io.EOFException;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Net_ts extends hc1 implements mr1 {
    public static final Pattern wDcZsq = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public final AssetMgmt_rZXh6A5 K9OlLG;
    public long LjzdkTaiR;
    public final int LyrUgTu;
    public boolean O6GpiiET;
    public ek1 VqSO4Lt;
    public final long YjE2wtb2;
    public long efpUr;
    public long kYyJL6z;
    public long nccOKIk2y;
    public HttpURLConnection qLct9R1Ik;
    public InputStream rGxYDgGQl;
    public final ArrayDeque rj2oTU;
    public long u7AVZt5;
    public int v1apS;
    public final long wG8XtF;
    public final String wZgCypW;
    public final int yzolvGg;

    public Net_ts(String str, rs rsVar, int i, int i2, long j, long j2) {
        super(true);
        PoseTrack_ATPsxy9L.IexGxNR(true ^ TextUtils.isEmpty(str));
        this.wZgCypW = str;
        this.K9OlLG = new AssetMgmt_rZXh6A5(29);
        this.yzolvGg = i;
        this.LyrUgTu = i2;
        this.rj2oTU = new ArrayDeque();
        this.wG8XtF = j;
        this.YjE2wtb2 = j2;
        if (rsVar != null) {
            LyrUgTu(rsVar);
        }
    }

    public final void AAWjF6fH() {
        while (true) {
            ArrayDeque arrayDeque = this.rj2oTU;
            if (arrayDeque.isEmpty()) {
                this.qLct9R1Ik = null;
                return;
            } else {
                try {
                    ((HttpURLConnection) arrayDeque.remove()).disconnect();
                } catch (Exception unused) {
                    int i = s90.whjgU;
                    s90.l844Z();
                }
            }
        }
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.LjzdkTaiR;
            long j2 = this.kYyJL6z;
            if (j - j2 == 0) {
                return -1;
            }
            long j3 = this.u7AVZt5 + j2;
            long j4 = i2;
            long j5 = j3 + j4 + this.YjE2wtb2;
            long j6 = this.efpUr;
            long j7 = j6 + 1;
            if (j5 > j7) {
                long j8 = this.nccOKIk2y;
                if (j6 < j8) {
                    long min = Math.min(j8, Math.max(((this.wG8XtF + j7) - r4) - 1, (-1) + j7 + j4));
                    HFMOOd6dn(j7, min, 2);
                    this.efpUr = min;
                    j6 = min;
                }
            }
            int read = this.rGxYDgGQl.read(bArr, i, (int) Math.min(j4, ((j6 + 1) - this.u7AVZt5) - this.kYyJL6z));
            if (read == -1) {
                throw new EOFException();
            }
            this.kYyJL6z += read;
            ezDzCv6(read);
            return read;
        } catch (IOException e) {
            throw new jp1(e, 2000, 2);
        }
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        try {
            InputStream inputStream = this.rGxYDgGQl;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new jp1(e, 2000, 3);
                }
            }
        } finally {
            this.rGxYDgGQl = null;
            AAWjF6fH();
            if (this.O6GpiiET) {
                this.O6GpiiET = false;
                l844Z();
            }
        }
    }

    public final HttpURLConnection HFMOOd6dn(long j, long j2, int i) {
        String uri = this.VqSO4Lt.f6rOkeW.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
            httpURLConnection.setConnectTimeout(this.yzolvGg);
            httpURLConnection.setReadTimeout(this.LyrUgTu);
            for (Map.Entry entry : this.K9OlLG.rj2oTU().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 7 + String.valueOf(j2).length());
            sb.append("bytes=");
            sb.append(j);
            sb.append("-");
            sb.append(j2);
            httpURLConnection.setRequestProperty("Range", sb.toString());
            httpURLConnection.setRequestProperty("User-Agent", this.wZgCypW);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.rj2oTU.add(httpURLConnection);
            String uri2 = this.VqSO4Lt.f6rOkeW.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.v1apS = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    httpURLConnection.getHeaderFields();
                    AAWjF6fH();
                    int i2 = this.v1apS;
                    throw new ss(H6OWkXZ5h.wZgCypW("Response code: ", i2, new StringBuilder(String.valueOf(i2).length() + 15)), 2000, i);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.rGxYDgGQl != null) {
                        inputStream = new SequenceInputStream(this.rGxYDgGQl, inputStream);
                    }
                    this.rGxYDgGQl = inputStream;
                    return httpURLConnection;
                } catch (IOException e) {
                    AAWjF6fH();
                    throw new jp1(e, 2000, i);
                }
            } catch (IOException e2) {
                AAWjF6fH();
                throw new jp1("Unable to connect to ".concat(String.valueOf(uri2)), e2, 2000, i);
            }
        } catch (IOException e3) {
            throw new jp1("Unable to connect to ".concat(String.valueOf(uri)), e3, 2000, i);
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

    @Override // defpackage.th1
    public final long ul9uLJUM(ek1 ek1Var) {
        this.VqSO4Lt = ek1Var;
        this.kYyJL6z = 0L;
        long j = ek1Var.ezDzCv6;
        long j2 = ek1Var.ul9uLJUM;
        long j3 = this.wG8XtF;
        if (j2 != -1) {
            j3 = Math.min(j3, j2);
        }
        this.u7AVZt5 = j;
        HttpURLConnection HFMOOd6dn = HFMOOd6dn(j, (j3 + j) - 1, 1);
        this.qLct9R1Ik = HFMOOd6dn;
        String headerField = HFMOOd6dn.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = wDcZsq.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long parseLong = Long.parseLong(matcher.group(2));
                    long parseLong2 = Long.parseLong(matcher.group(3));
                    if (j2 != -1) {
                        this.LjzdkTaiR = j2;
                        this.nccOKIk2y = Math.max(parseLong, (this.u7AVZt5 + j2) - 1);
                    } else {
                        this.LjzdkTaiR = parseLong2 - this.u7AVZt5;
                        this.nccOKIk2y = parseLong2 - 1;
                    }
                    this.efpUr = parseLong;
                    this.O6GpiiET = true;
                    whjgU(ek1Var);
                    return this.LjzdkTaiR;
                } catch (NumberFormatException unused) {
                    String LyrUgTu = lwH0w.LyrUgTu("Unexpected Content-Range [", headerField, "]", new StringBuilder(String.valueOf(headerField).length() + 27));
                    int i = s90.whjgU;
                    s90.ul9uLJUM(LyrUgTu);
                }
            }
        }
        throw new ss("Invalid content range: ".concat(String.valueOf(headerField)), 2000, 1);
    }
}
