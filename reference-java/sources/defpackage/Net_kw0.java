package defpackage;

import android.util.Pair;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.Serializable;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final /* synthetic */ class Net_kw0 implements Runnable {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Serializable wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Net_kw0(nw0 nw0Var, String str, zf7veNueC zf7venuec, boolean Ads_z, String str2, byte[] bArr) {
        this.QVd7WzeM = nw0Var;
        this.ETXmI = str;
        this.LyrUgTu = zf7venuec;
        this.AAWjF6fH = Ads_z;
        this.yzolvGg = str2;
        this.wZgCypW = bArr;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        SocketTimeoutException socketTimeoutException;
        HttpURLConnection httpURLConnection;
        byte[] byteArray;
        int i = this.ADIKda;
        Object obj = this.wZgCypW;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.QVd7WzeM;
        Object obj5 = this.ETXmI;
        switch (i) {
            case 0:
                nw0 nw0Var = (nw0) obj4;
                zf7veNueC zf7venuec = (zf7veNueC) obj2;
                String str = (String) obj3;
                byte[] bArr = (byte[]) obj;
                HttpURLConnection httpURLConnection2 = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) URI.create((String) obj5).toURL().openConnection();
                        try {
                            Objects.requireNonNull(httpURLConnection);
                            Net_rs0 rs0Var = new Net_rs0(4, httpURLConnection);
                            ExecutorService executorService = nw0Var.f6rOkeW;
                            rdU0H rdu0h = zf7venuec.ezDzCv6;
                            if (rdu0h != null) {
                                rdu0h.l844Z(rs0Var, executorService);
                            }
                            httpURLConnection.setRequestProperty("User-Agent", nw0Var.whjgU);
                            int i2 = (int) nw0Var.ezDzCv6;
                            httpURLConnection.setConnectTimeout(i2);
                            httpURLConnection.setReadTimeout(i2);
                            if (this.AAWjF6fH) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setRequestMethod("POST");
                                if (str != null) {
                                    httpURLConnection.setRequestProperty("Content-Type", str);
                                }
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    bufferedOutputStream.close();
                                } finally {
                                }
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            InputStream inputStream = responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    if (inputStream == null) {
                                        byteArray = new byte[0];
                                        byteArrayOutputStream.close();
                                    } else {
                                        byte[] bArr2 = new byte[4096];
                                        while (true) {
                                            int read = inputStream.read(bArr2);
                                            if (read != -1) {
                                                byteArrayOutputStream.write(bArr2, 0, read);
                                            } else {
                                                byteArray = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                inputStream.close();
                                            }
                                        }
                                    }
                                    zf7venuec.f6rOkeW(new mw0(responseCode, byteArray));
                                } finally {
                                }
                            } finally {
                            }
                        } catch (SocketTimeoutException e) {
                            socketTimeoutException = e;
                            httpURLConnection2 = httpURLConnection;
                            String message = socketTimeoutException.getMessage();
                            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 9);
                            sb.append("Timeout: ");
                            sb.append(message);
                            zf7venuec.whjgU(new TimeoutException(sb.toString()));
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection2 = httpURLConnection;
                            zf7venuec.whjgU(th);
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                            }
                        }
                    } catch (Throwable th3) {
                        if (httpURLConnection2 == null) {
                            throw th3;
                        }
                        httpURLConnection2.disconnect();
                        throw th3;
                    }
                } catch (SocketTimeoutException e2) {
                    socketTimeoutException = e2;
                } catch (Throwable th4) {
                    th = th4;
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    return;
                }
                return;
            default:
                Pair pair = (Pair) obj5;
                ((MLInfer_a02) ((qx1) obj4).whjgU.qLct9R1Ik).yzolvGg(((Integer) pair.first).intValue(), (w52) pair.second, (p52) obj3, (mhYgwG) obj2, (IOException) obj, this.AAWjF6fH);
                return;
        }
    }

    public /* synthetic */ Net_kw0(qx1 qx1Var, Pair pair, p52 p52Var, mhYgwG mhygwg, IOException iOException, boolean Ads_z) {
        this.QVd7WzeM = qx1Var;
        this.ETXmI = pair;
        this.yzolvGg = p52Var;
        this.LyrUgTu = mhygwg;
        this.wZgCypW = iOException;
        this.AAWjF6fH = Ads_z;
    }
}
