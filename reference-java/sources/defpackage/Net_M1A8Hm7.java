package defpackage;

import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.WindowManager;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.ECPoint;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class Net_M1A8Hm7 implements dQNTq86T, Xaz5EbFQ, qq, h30, zt, qo0, r40, hm0, mbcmDHmU, a70 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Net_M1A8Hm7(int i) {
        this(new long[10], new long[10], new long[10]);
        this.ADIKda = i;
        switch (i) {
            case 7:
                break;
            case 19:
                this.QVd7WzeM = new ArrayDeque();
                this.ETXmI = null;
                this.AAWjF6fH = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            case 22:
                break;
            case 23:
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = fa1.VqSO4Lt;
                break;
            default:
                this.AAWjF6fH = new ArrayList();
                this.QVd7WzeM = new ArrayList();
                this.ETXmI = new ArrayList();
                break;
        }
    }

    public static void ADIKda(MediaCodec_khwFzL khwfzl, Net_M1A8Hm7 m1A8Hm7) {
        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) khwfzl.AAWjF6fH;
        long[] jArr = (long[]) m1A8Hm7.QVd7WzeM;
        long[] jArr2 = (long[]) m1A8Hm72.QVd7WzeM;
        long[] jArr3 = (long[]) khwfzl.QVd7WzeM;
        EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) m1A8Hm7.ETXmI;
        long[] jArr5 = (long[]) m1A8Hm72.ETXmI;
        long[] jArr6 = (long[]) m1A8Hm72.AAWjF6fH;
        EffectDef_q6Jrxn.BeCsUfuE(jArr4, jArr5, jArr6);
        EffectDef_q6Jrxn.BeCsUfuE((long[]) m1A8Hm7.AAWjF6fH, jArr6, jArr3);
    }

    public static Net_M1A8Hm7 ezDzCv6(String str, g91 g91Var, pm1 pm1Var) {
        int i = vd1.f6rOkeW;
        byte[] bArr = new byte[str.length()];
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb = new StringBuilder(String.valueOf(charAt).length() + 33);
                sb.append("Not a printable ASCII character: ");
                sb.append(charAt);
                throw new GeneralSecurityException(sb.toString());
            }
            bArr[i2] = (byte) charAt;
        }
        ol1.f6rOkeW(bArr);
        return new Net_M1A8Hm7(20, pm1Var, str, g91Var, false);
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        on0 on0Var;
        try {
            vn0 vn0Var = (vn0) ((re0) this.AAWjF6fH).whjgU;
            vn0Var.whjgU(Ads_z);
            int i = ((vQk05GH) ((UI_gf0) this.ETXmI).ul9uLJUM).QVd7WzeM;
            int intValue = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.R1vdR7EM7)).intValue();
            rj rjVar = vn0Var.f6rOkeW;
            if (i < intValue) {
                try {
                    rjVar.HFMOOd6dn();
                    return;
                } finally {
                }
            } else {
                try {
                    rjVar.f8UnRI8(new Pb4JcqXq(context));
                    return;
                } finally {
                }
            }
        } catch (on0 e) {
            int i2 = s90.whjgU;
            s90.UgSSdblux("Cannot show interstitial.");
            throw new q40(e.getCause());
        }
        int i22 = s90.whjgU;
        s90.UgSSdblux("Cannot show interstitial.");
        throw new q40(e.getCause());
    }

    @Override // defpackage.mbcmDHmU
    /* renamed from: ETXmI, reason: collision with other method in class */
    public synchronized void mo2ETXmI() {
        ((MLInfer_jt1) this.ETXmI).ezDzCv6.mo2ETXmI();
    }

    public void HFMOOd6dn(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.AAWjF6fH = Integer.valueOf(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x028d, code lost:
    
        r2 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 35);
        r2.append("Received error HTTP response code: ");
        r2.append(r0);
        defpackage.s90.HFMOOd6dn(r2.toString());
        r3 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 35);
        r3.append("Received error HTTP response code: ");
        r3.append(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02c8, code lost:
    
        throw new defpackage.gc0(1, r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0206, code lost:
    
        r13.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02eb, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nd0 K9OlLG(md0 md0Var) {
        int i;
        InputStreamReader inputStreamReader;
        BufferedOutputStream bufferedOutputStream;
        Net_M1A8Hm7 m1A8Hm7 = this;
        String str = md0Var.f6rOkeW;
        int i2 = md0Var.whjgU;
        HashMap hashMap = md0Var.ezDzCv6;
        byte[] bArr = md0Var.ul9uLJUM;
        String str2 = md0Var.l844Z;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            nd0 nd0Var = new nd0();
            nd0Var.f6rOkeW = 0;
            nd0Var.whjgU = new HashMap();
            nd0Var.ezDzCv6 = "";
            nd0Var.ul9uLJUM = -1L;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.kcpmEQ)).booleanValue() && Ads_k3.HFMOOd6dn.ezDzCv6) {
                nd0Var.f6rOkeW = 410;
                return nd0Var;
            }
            String str3 = (String) m1A8Hm7.QVd7WzeM;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 13);
            sb.append("SDK version: ");
            sb.append(str3);
            String sb2 = sb.toString();
            int i3 = s90.whjgU;
            s90.UgSSdblux(sb2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 39);
            sb3.append("AdRequestServiceImpl: Sending request: ");
            sb3.append(str);
            s90.ezDzCv6(sb3.toString());
            URL url = new URL(str);
            HashMap hashMap2 = new HashMap();
            int i4 = 0;
            while (true) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                String str4 = (String) m1A8Hm7.ETXmI;
                if (str4 != null) {
                    httpURLConnection.setRequestMethod(str4);
                }
                try {
                    try {
                        h32.YjE2wtb2.ezDzCv6.efpUr((Context) m1A8Hm7.AAWjF6fH, str3, httpURLConnection, i2);
                        for (Iterator it = hashMap.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        Net_jv1 jv1Var = new Net_jv1();
                        try {
                            jv1Var.f6rOkeW(httpURLConnection, bArr);
                            i = i2;
                        } catch (Throwable th) {
                            s90.l844Z();
                            i = i2;
                            h32.YjE2wtb2.pCMOplmOO.l844Z("HttpRequestFunction.logAdRequest", th);
                        }
                        int length = bArr.length;
                        int i5 = 1;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    EffectDef_vg0.v1apS(bufferedOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    EffectDef_vg0.v1apS(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedOutputStream = null;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        Iterator<Map.Entry<String, List<String>>> it2 = httpURLConnection.getHeaderFields().entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<String, List<String>> next = it2.next();
                            int i6 = i5;
                            String key = next.getKey();
                            Iterator<Map.Entry<String, List<String>>> it3 = it2;
                            List<String> value = next.getValue();
                            if (hashMap2.containsKey(key)) {
                                ((List) hashMap2.get(key)).addAll(value);
                            } else {
                                hashMap2.put(key, new ArrayList(value));
                                hashMap = hashMap;
                            }
                            it2 = it3;
                            i5 = i6;
                        }
                        int i7 = i5;
                        HashMap hashMap3 = hashMap;
                        jv1Var.whjgU(httpURLConnection, responseCode);
                        nd0Var.f6rOkeW = responseCode;
                        nd0Var.whjgU = hashMap2;
                        nd0Var.ezDzCv6 = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                                    StringBuilder sb4 = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int read = inputStreamReader.read(cArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        sb4.append(cArr, 0, read);
                                    }
                                    String sb5 = sb4.toString();
                                    EffectDef_vg0.v1apS(inputStreamReader);
                                    if (Net_jv1.ezDzCv6()) {
                                        jv1Var.l844Z("onNetworkResponseBody", new yc0(11, sb5.getBytes()));
                                    }
                                    nd0Var.ezDzCv6 = sb5;
                                    if (TextUtils.isEmpty(sb5)) {
                                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZguRX)).booleanValue()) {
                                            throw new gc0(3);
                                        }
                                    }
                                    h32.YjE2wtb2.QVd7WzeM.getClass();
                                    nd0Var.ul9uLJUM = SystemClock.elapsedRealtime() - elapsedRealtime;
                                } catch (Throwable th4) {
                                    th = th4;
                                    EffectDef_vg0.v1apS(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                break;
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                s90.HFMOOd6dn("No location header to follow redirect.");
                                throw new gc0(1, "No location header to follow redirect");
                            }
                            qc qcVar = PoseTrack_tc.DrZmwry;
                            g5 g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                try {
                                    url = new URI(headerField).toURL();
                                } catch (URISyntaxException e) {
                                    throw new gc0(e.getMessage(), e);
                                }
                            } else {
                                url = new URL(headerField);
                            }
                            i4++;
                            if (i4 > ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.HCDT5u)).intValue()) {
                                s90.HFMOOd6dn("Too many redirects.");
                                throw new gc0(i7, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            m1A8Hm7 = this;
                            i2 = i;
                            hashMap = hashMap3;
                        }
                    } catch (gc0 e2) {
                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.diPhZ)).booleanValue()) {
                            throw e2;
                        }
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        nd0Var.ul9uLJUM = SystemClock.elapsedRealtime() - elapsedRealtime;
                    }
                } catch (Throwable th6) {
                    httpURLConnection.disconnect();
                    throw th6;
                }
            }
        } catch (IOException e3) {
            String valueOf = String.valueOf(e3.getMessage());
            int Ads_i8 = s90.whjgU;
            String concat = "Error while connecting to ad server: ".concat(valueOf);
            s90.HFMOOd6dn(concat);
            throw new gc0(concat, e3);
        }
    }

    public yd1 LjzdkTaiR() {
        Integer num = (Integer) this.AAWjF6fH;
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("key size not set");
            return null;
        }
        if (((Integer) this.QVd7WzeM) != null) {
            return new yd1(num.intValue(), ((Integer) this.QVd7WzeM).intValue(), (fa1) this.ETXmI);
        }
        Analytics_BvM6dqV.QVd7WzeM("tag size not set");
        return null;
    }

    @Override // defpackage.mbcmDHmU
    public synchronized void LyrUgTu(uJBfz2bD ujbfz2bd) {
        ((MLInfer_jt1) this.ETXmI).ezDzCv6.LyrUgTu(ujbfz2bd);
        while (ujbfz2bd != null) {
            uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
            uvawn.getClass();
            efpUr(uvawn);
            ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
            if (ujbfz2bd == null || ((uvAWn) ujbfz2bd.QVd7WzeM) == null) {
                ujbfz2bd = null;
            }
        }
    }

    public bn0 O6GpiiET() {
        return (bn0) ((in0) this.AAWjF6fH).whjgU.AAWjF6fH;
    }

    public void QVd7WzeM(eDfWaj edfwaj, SkK71T skK71T) {
        int i = 0;
        while (true) {
            Y9v3dfF5[] y9v3dfF5Arr = (Y9v3dfF5[]) this.QVd7WzeM;
            if (i >= y9v3dfF5Arr.length) {
                return;
            }
            skK71T.f6rOkeW();
            skK71T.whjgU();
            Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 3);
            i42 i42Var = (i42) ((List) this.AAWjF6fH).get(i);
            String str = i42Var.wZgCypW;
            boolean Ads_z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                Ads_z = false;
            }
            PoseTrack_ATPsxy9L.Je7HgT(Ads_z, "Invalid closed caption MIME type provided: %s", str);
            String str2 = i42Var.f6rOkeW;
            if (str2 == null) {
                skK71T.whjgU();
                str2 = (String) skK71T.l844Z;
            }
            f32 f32Var = new f32();
            f32Var.f6rOkeW = str2;
            f32Var.ul9uLJUM("video/mp2t");
            f32Var.l844Z(str);
            f32Var.l844Z = i42Var.l844Z;
            f32Var.ul9uLJUM = i42Var.ul9uLJUM;
            f32Var.HyZdy = i42Var.DeqBrqJkz;
            f32Var.VqSO4Lt = i42Var.qLct9R1Ik;
            l844Z.l844Z(new i42(f32Var));
            y9v3dfF5Arr[i] = l844Z;
            i++;
        }
    }

    public void UgSSdblux(double d, double d2, String str) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) this.QVd7WzeM;
        ArrayList arrayList3 = (ArrayList) this.ETXmI;
        int i = 0;
        while (true) {
            arrayList = (ArrayList) this.AAWjF6fH;
            if (i >= arrayList.size()) {
                break;
            }
            double doubleValue = ((Double) arrayList3.get(i)).doubleValue();
            double doubleValue2 = ((Double) arrayList2.get(i)).doubleValue();
            if (d < doubleValue || (doubleValue == d && d2 < doubleValue2)) {
                break;
            } else {
                i++;
            }
        }
        arrayList.add(i, str);
        arrayList3.add(i, Double.valueOf(d));
        arrayList2.add(i, Double.valueOf(d2));
    }

    @Override // defpackage.hm0
    public /* bridge */ /* synthetic */ h2YQEP VqSO4Lt(MediaCodec_y40 y40Var, gm0 gm0Var) {
        return l844Z(null);
    }

    public void efpUr(uvAWn uvawn) {
        s02 s02Var = (s02) ((HashMap) this.AAWjF6fH).remove(uvawn);
        s02Var.getClass();
        ht1 ht1Var = (ht1) ((MLInfer_jt1) this.ETXmI).LyrUgTu.get(s02Var);
        if (ht1Var != null) {
            synchronized (ht1Var) {
                ht1Var.ul9uLJUM--;
            }
        }
    }

    @Override // defpackage.qq
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public void mo4f6rOkeW() {
        lp0 lp0Var;
        s90.f6rOkeW("loadNewJavascriptEngine (failure): Trying to acquire lock");
        HbE13TyMD hbE13TyMD = (HbE13TyMD) this.ETXmI;
        synchronized (hbE13TyMD.whjgU) {
            try {
                s90.f6rOkeW("loadNewJavascriptEngine (failure): Lock acquired");
                hbE13TyMD.f6rOkeW = 1;
                s90.f6rOkeW("Failed loading new engine. Marking new engine destroyable.");
                ((wi) this.AAWjF6fH).rj2oTU();
                if (((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue() && (lp0Var = (lp0) hbE13TyMD.UgSSdblux) != null) {
                    hp0 hp0Var = (hp0) this.QVd7WzeM;
                    hp0Var.vnhhF08tq("Failed loading new engine");
                    hp0Var.whjgU(false);
                    lp0Var.whjgU(hp0Var.yzolvGg());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s90.f6rOkeW("loadNewJavascriptEngine (failure): Lock released");
    }

    @Override // defpackage.dQNTq86T
    public long kYyJL6z(int i) {
        PoseTrack_ATPsxy9L.IexGxNR(i >= 0);
        long[] jArr = (long[]) this.ETXmI;
        PoseTrack_ATPsxy9L.IexGxNR(i < jArr.length);
        return jArr[i];
    }

    public v71 l844Z(x00 x00Var) {
        h2YQEP YjE2wtb2;
        h2YQEP jFnKp;
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        Executor executor = (Executor) this.QVd7WzeM;
        UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(sfPYoFu, x00Var, executor);
        dm0 dm0Var = (dm0) ktuo5n5xh.yzolvGg;
        if (dm0Var == null) {
            if (((Boolean) he.f6rOkeW.udFZ2CUi()).booleanValue()) {
                xz f6rOkeW = x00Var.f6rOkeW();
                eo0 eo0Var = (eo0) sfPYoFu.QVd7WzeM;
                zMKNSE0bB zmknse0bb = f6rOkeW.ADIKda;
                vo0 rGxYDgGQl = f6rOkeW.ezDzCv6.f6rOkeW(zmknse0bb.UgSSdblux(), wo0.GET_CACHE_KEY).qLct9R1Ik(new c5(f6rOkeW, 4, eo0Var)).rGxYDgGQl();
                g6 g6Var = new g6(28, f6rOkeW);
                int i = 0;
                rGxYDgGQl.l844Z(new Ads_z71(rGxYDgGQl, i, g6Var), f6rOkeW.AAWjF6fH);
                jFnKp = PoseTrack_fr1.jFnKp(PoseTrack_fr1.vnhhF08tq(v71.rj2oTU(rGxYDgGQl), new am0(ktuo5n5xh, 1), executor), bd0.class, new am0(ktuo5n5xh, i), executor);
            } else {
                dm0 dm0Var2 = new dm0(null, ktuo5n5xh.K9OlLG());
                ktuo5n5xh.yzolvGg = dm0Var2;
                jFnKp = PoseTrack_fr1.YjE2wtb2(dm0Var2);
            }
            YjE2wtb2 = PoseTrack_fr1.vnhhF08tq(jFnKp, xUr1Qlpx.O6GpiiET, executor);
        } else {
            YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(dm0Var);
        }
        return PoseTrack_fr1.jFnKp(PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(YjE2wtb2), new c5(this, 14, x00Var), executor), Exception.class, new xUr1Qlpx(21), executor);
    }

    public xj1 nccOKIk2y() {
        ol1 f6rOkeW;
        if (((vj1) this.AAWjF6fH) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = (BigInteger) this.QVd7WzeM;
        if (bigInteger == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without modulus");
            return null;
        }
        int bitLength = bigInteger.bitLength();
        vj1 vj1Var = (vj1) this.AAWjF6fH;
        int i = vj1Var.f6rOkeW;
        if (bitLength != i) {
            throw new GeneralSecurityException(x81uH1X.pCMOplmOO(bitLength, i, "Got modulus size ", ", but parameters requires modulus size ", new StringBuilder(String.valueOf(bitLength).length() + 56 + String.valueOf(i).length())));
        }
        if (vj1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((vj1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ba1 ba1Var = ((vj1) this.AAWjF6fH).ezDzCv6;
        if (ba1Var == ba1.rGxYDgGQl) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (ba1Var == ba1.rj2oTU || ba1Var == ba1.qLct9R1Ik) {
            f6rOkeW = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (ba1Var != ba1.VqSO4Lt) {
                Analytics_xd5R7wH.UgSSdblux("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(ba1Var)));
                return null;
            }
            f6rOkeW = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new xj1((vj1) this.AAWjF6fH, (BigInteger) this.QVd7WzeM, f6rOkeW, (Integer) this.ETXmI);
    }

    @Override // defpackage.Xaz5EbFQ
    public void oi1me3gJ() {
        JFQRMx jFQRMx = (JFQRMx) this.ETXmI;
        synchronized (jFQRMx.ETXmI) {
            try {
                if (jFQRMx.AAWjF6fH) {
                    return;
                }
                jFQRMx.AAWjF6fH = true;
                Ads_ca caVar = (Ads_ca) jFQRMx.QVd7WzeM;
                if (caVar == null) {
                    return;
                }
                jq jqVar = kq.f6rOkeW;
                da daVar = (da) this.AAWjF6fH;
                fa faVar = (fa) this.QVd7WzeM;
                faVar.ADIKda.l844Z(new Ads_z71(faVar, 22, jqVar.f6rOkeW(new UI_Ym8an(this, caVar, daVar, faVar, 6))), kq.pCMOplmOO);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zt
    public void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        Ads_n70 n70Var = (Ads_n70) this.AAWjF6fH;
        UI_zs zsVar = (UI_zs) this.QVd7WzeM;
        fa faVar = (fa) this.ETXmI;
        n70Var.getClass();
        mn0 mn0Var = n70Var.f6rOkeW;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YpQWV0i)).booleanValue()) {
            mr0 mr0Var = mn0Var.f6rOkeW;
            if (mr0Var != null && zsVar.HFMOOd6dn() != null) {
                zsVar.HFMOOd6dn().RWmEqU2p(mr0Var);
            }
            faVar.ezDzCv6();
            return;
        }
        if (Ads_z) {
            mr0 mr0Var2 = mn0Var.f6rOkeW;
            if (mr0Var2 != null && zsVar.HFMOOd6dn() != null) {
                zsVar.HFMOOd6dn().RWmEqU2p(mr0Var2);
            }
            faVar.ezDzCv6();
            return;
        }
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 64 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Native Video WebView failed to load. Error code: ");
        sb.append(i);
        sb.append(", Description: ");
        sb.append(str);
        faVar.whjgU(new dg0(1, H6OWkXZ5h.rGxYDgGQl(", Failing URL: ", str2, sb)));
    }

    public void qLct9R1Ik(int i) {
        if (i < 10 || i > 16) {
            throw new GeneralSecurityException(H6OWkXZ5h.wZgCypW("Invalid tag size for AesCmacParameters: ", i, new StringBuilder(String.valueOf(i).length() + 40)));
        }
        this.QVd7WzeM = Integer.valueOf(i);
    }

    public byte[] rGxYDgGQl() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = (long[]) this.AAWjF6fH;
        EffectDef_q6Jrxn.jFnKp(jArr4, jArr14);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr4);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.BeCsUfuE(jArr5, jArr12, jArr14);
        EffectDef_q6Jrxn.BeCsUfuE(jArr6, jArr5, jArr4);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr6);
        EffectDef_q6Jrxn.BeCsUfuE(jArr7, jArr12, jArr5);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr7);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.BeCsUfuE(jArr8, jArr12, jArr7);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr8);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        for (int i = 2; i < 10; i += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr13, jArr8);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr9);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        for (int i2 = 2; i2 < 20; i2 += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr12, jArr13, jArr9);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        for (int i3 = 2; i3 < 10; i3 += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr12, jArr8);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr10);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        for (int i4 = 2; i4 < 50; i4 += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr11, jArr13, jArr10);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr11);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        for (int i5 = 2; i5 < 100; i5 += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr13, jArr12, jArr11);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        for (int i6 = 2; i6 < 50; i6 += 2) {
            EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
            EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        }
        EffectDef_q6Jrxn.BeCsUfuE(jArr12, jArr13, jArr10);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.jFnKp(jArr12, jArr13);
        EffectDef_q6Jrxn.jFnKp(jArr13, jArr12);
        EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr13, jArr6);
        EffectDef_q6Jrxn.BeCsUfuE(jArr2, (long[]) this.QVd7WzeM, jArr);
        EffectDef_q6Jrxn.BeCsUfuE(jArr3, (long[]) this.ETXmI, jArr);
        byte[] DeqBrqJkz = EffectDef_q6Jrxn.DeqBrqJkz(jArr3);
        DeqBrqJkz[31] = (byte) (DeqBrqJkz[31] ^ ((EffectDef_q6Jrxn.DeqBrqJkz(jArr2)[0] & 1) << 7));
        return DeqBrqJkz;
    }

    @Override // defpackage.Xaz5EbFQ
    public void rinpGNjq6(int i) {
    }

    public synchronized void rj2oTU(sw1 sw1Var, int i) {
        this.ETXmI = null;
        sh0 sh0Var = new sh0(i);
        z30 z30Var = new z30(this);
        ((t1) this.AAWjF6fH).K9OlLG(sw1Var, (String) this.QVd7WzeM, sh0Var, z30Var);
    }

    public cj1 u7AVZt5() {
        ol1 f6rOkeW;
        aj1 aj1Var = (aj1) this.AAWjF6fH;
        if (aj1Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters");
            return null;
        }
        ECPoint eCPoint = (ECPoint) this.QVd7WzeM;
        if (eCPoint == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without public point");
            return null;
        }
        kc1.f6rOkeW(eCPoint, aj1Var.whjgU.whjgU.getCurve());
        if (((aj1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((aj1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        g91 g91Var = ((aj1) this.AAWjF6fH).ul9uLJUM;
        if (g91Var == g91.qLct9R1Ik) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (g91Var == g91.VqSO4Lt || g91Var == g91.K9OlLG) {
            f6rOkeW = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (g91Var != g91.wZgCypW) {
                Analytics_xd5R7wH.UgSSdblux("Unknown EcdsaParameters.Variant: ".concat(g91Var.whjgU));
                return null;
            }
            f6rOkeW = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new cj1((aj1) this.AAWjF6fH, (ECPoint) this.QVd7WzeM, f6rOkeW, (Integer) this.ETXmI);
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.QVd7WzeM;
    }

    public da1 v1apS() {
        MediaCodec_q20 q20Var;
        ol1 whjgU;
        ga1 ga1Var = (ga1) this.AAWjF6fH;
        if (ga1Var == null || (q20Var = (MediaCodec_q20) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters and/or key material");
            return null;
        }
        if (ga1Var.f6rOkeW != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
            return null;
        }
        if (ga1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ga1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        fa1 fa1Var = ((ga1) this.AAWjF6fH).whjgU;
        if (fa1Var == fa1.yzolvGg) {
            whjgU = ed1.f6rOkeW;
        } else if (fa1Var == fa1.ETXmI) {
            whjgU = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (fa1Var != fa1.QVd7WzeM) {
                Analytics_xd5R7wH.UgSSdblux("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(fa1Var)));
                return null;
            }
            whjgU = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new da1((ga1) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, whjgU, (Integer) this.ETXmI);
    }

    public boolean wG8XtF() {
        return (((Activity) this.AAWjF6fH).getResources().getConfiguration().uiMode & 48) == 32;
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW, reason: collision with other method in class */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 9:
                ((h10) obj).lfEweIeJ((Ads_vn) this.AAWjF6fH, (String) this.QVd7WzeM, (String) this.ETXmI);
                break;
            default:
                ((d62) obj).wZgCypW(0, (w52) ((c62) this.AAWjF6fH).f6rOkeW, (p52) this.QVd7WzeM, (mhYgwG) this.ETXmI);
                break;
        }
    }

    @Override // defpackage.dQNTq86T
    public ArrayList whjgU(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            List list = (List) this.AAWjF6fH;
            if (i2 >= list.size()) {
                break;
            }
            long[] jArr = (long[]) this.QVd7WzeM;
            int i3 = i2 + i2;
            if (jArr[i3] <= j && j < jArr[i3 + 1]) {
                SWEN7o1h sWEN7o1h = (SWEN7o1h) list.get(i2);
                Graphics_my myVar = sWEN7o1h.f6rOkeW;
                if (myVar.l844Z == -3.4028235E38f) {
                    arrayList2.add(sWEN7o1h);
                } else {
                    arrayList.add(myVar);
                }
            }
            i2++;
        }
        Collections.sort(arrayList2, fLotV250.kYyJL6z);
        while (i < arrayList2.size()) {
            Graphics_my myVar2 = ((SWEN7o1h) arrayList2.get(i)).f6rOkeW;
            arrayList.add(new Graphics_my(myVar2.f6rOkeW, myVar2.whjgU, myVar2.ezDzCv6, myVar2.ul9uLJUM, (-1) - i, 1, myVar2.HFMOOd6dn, myVar2.pCMOplmOO, myVar2.ADIKda, myVar2.ETXmI, myVar2.yzolvGg, myVar2.AAWjF6fH, myVar2.QVd7WzeM, myVar2.LyrUgTu, myVar2.wZgCypW, myVar2.K9OlLG));
            i++;
            arrayList2 = arrayList2;
        }
        return arrayList;
    }

    @Override // defpackage.mbcmDHmU
    public synchronized void yzolvGg(uvAWn uvawn) {
        ((MLInfer_jt1) this.ETXmI).ezDzCv6.yzolvGg(uvawn);
        efpUr(uvawn);
    }

    @Override // defpackage.hm0
    public /* bridge */ /* synthetic */ Object ETXmI() {
        return null;
    }

    @Override // defpackage.qo0
    public Object wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 13:
                return K9OlLG((md0) obj);
            default:
                be0 be0Var = (be0) this.AAWjF6fH;
                Net_w32 w32Var = (Net_w32) this.QVd7WzeM;
                String str = (String) this.ETXmI;
                be0Var.getClass();
                be0Var.AAWjF6fH.execute(new WorkMgr_Kbtp3P(18, (SQLiteDatabase) obj, str, w32Var));
                return null;
        }
    }

    @Override // defpackage.mbcmDHmU
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public synchronized uvAWn mo3f6rOkeW() {
        uvAWn mo3f6rOkeW;
        MLInfer_jt1 jt1Var = (MLInfer_jt1) this.ETXmI;
        ZsGXTw2sM zsGXTw2sM = jt1Var.ezDzCv6;
        HashMap hashMap = (HashMap) this.AAWjF6fH;
        mo3f6rOkeW = zsGXTw2sM.mo3f6rOkeW();
        s02 s02Var = (s02) this.QVd7WzeM;
        hashMap.put(mo3f6rOkeW, s02Var);
        ht1 ht1Var = (ht1) jt1Var.LyrUgTu.get(s02Var);
        if (ht1Var != null) {
            synchronized (ht1Var) {
                ht1Var.ul9uLJUM++;
            }
        }
        return mo3f6rOkeW;
    }

    public /* synthetic */ Net_M1A8Hm7(int i, Object obj, Object obj2, Object obj3, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public /* synthetic */ Net_M1A8Hm7(int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = null;
    }

    public /* synthetic */ Net_M1A8Hm7(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // defpackage.dQNTq86T
    public int f6rOkeW() {
        return ((long[]) this.ETXmI).length;
    }

    public Net_M1A8Hm7(in0 in0Var, zm0 zm0Var, String str) {
        this.ADIKda = 8;
        this.AAWjF6fH = in0Var;
        this.QVd7WzeM = zm0Var;
        this.ETXmI = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public Net_M1A8Hm7(long[] jArr, long[] jArr2, long[] jArr3) {
        this.ADIKda = 22;
        this.QVd7WzeM = jArr;
        this.ETXmI = jArr2;
        this.AAWjF6fH = jArr3;
    }

    public /* synthetic */ Net_M1A8Hm7(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj;
    }

    public Net_M1A8Hm7(Activity activity) {
        this.ADIKda = 2;
        this.ETXmI = null;
        this.AAWjF6fH = activity;
        this.QVd7WzeM = (WindowManager) activity.getSystemService("window");
    }

    public Net_M1A8Hm7(ArrayList arrayList) {
        this.ADIKda = 0;
        this.AAWjF6fH = Collections.unmodifiableList(new ArrayList(arrayList));
        int size = arrayList.size();
        this.QVd7WzeM = new long[size + size];
        for (int i = 0; i < arrayList.size(); i++) {
            SWEN7o1h sWEN7o1h = (SWEN7o1h) arrayList.get(i);
            long[] jArr = (long[]) this.QVd7WzeM;
            int i2 = i + i;
            jArr[i2] = sWEN7o1h.whjgU;
            jArr[i2 + 1] = sWEN7o1h.ezDzCv6;
        }
        long[] jArr2 = (long[]) this.QVd7WzeM;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.ETXmI = copyOf;
        Arrays.sort(copyOf);
    }

    public Net_M1A8Hm7(List list) {
        this.ADIKda = 1;
        this.AAWjF6fH = list;
        this.QVd7WzeM = new Y9v3dfF5[list.size()];
        this.ETXmI = new Graphics_YAHK1u(new UI_ld9AgrP2i(21, this));
    }

    public Net_M1A8Hm7(UI_SfPYoFu sfPYoFu, jq jqVar) {
        this.ADIKda = 17;
        this.ETXmI = new un(22);
        this.AAWjF6fH = sfPYoFu;
        this.QVd7WzeM = jqVar;
    }

    public Net_M1A8Hm7(MLInfer_jt1 jt1Var, s02 s02Var) {
        this.ADIKda = 26;
        this.ETXmI = jt1Var;
        this.AAWjF6fH = new HashMap();
        this.QVd7WzeM = s02Var;
    }

    public /* synthetic */ Net_M1A8Hm7(n32 n32Var) {
        this.ADIKda = 27;
        this.ETXmI = n32Var;
        Handler K9OlLG = to0.K9OlLG();
        this.AAWjF6fH = K9OlLG;
        k32 k32Var = new k32(this);
        this.QVd7WzeM = k32Var;
        n32Var.f6rOkeW.registerStreamEventCallback(new wQbYB0Rfh(K9OlLG, 5), k32Var);
    }

    public Net_M1A8Hm7(qu[] quVarArr) {
        this.ADIKda = 28;
        b42 b42Var = new b42();
        b42Var.yzolvGg = 0;
        b42Var.wZgCypW = 0;
        b42Var.K9OlLG = 0;
        byte[] bArr = to0.whjgU;
        b42Var.LyrUgTu = bArr;
        b42Var.VqSO4Lt = bArr;
        dx dxVar = new dx();
        dxVar.ezDzCv6 = 1.0f;
        dxVar.ul9uLJUM = 1.0f;
        os osVar = os.l844Z;
        dxVar.l844Z = osVar;
        dxVar.UgSSdblux = osVar;
        dxVar.HFMOOd6dn = osVar;
        dxVar.pCMOplmOO = osVar;
        ByteBuffer byteBuffer = qu.f6rOkeW;
        dxVar.QVd7WzeM = byteBuffer;
        dxVar.ETXmI = byteBuffer;
        dxVar.whjgU = -1;
        qu[] quVarArr2 = {b42Var, dxVar};
        this.AAWjF6fH = quVarArr2;
        System.arraycopy(quVarArr, 0, quVarArr2, 0, 0);
        this.QVd7WzeM = b42Var;
        this.ETXmI = dxVar;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Net_M1A8Hm7(MediaCodec_khwFzL khwfzl) {
        this(22);
        this.ADIKda = 22;
        ADIKda(khwfzl, this);
    }

    public Net_M1A8Hm7(Net_M1A8Hm7 m1A8Hm7) {
        this.ADIKda = 22;
        this.QVd7WzeM = Arrays.copyOf((long[]) m1A8Hm7.QVd7WzeM, 10);
        this.ETXmI = Arrays.copyOf((long[]) m1A8Hm7.ETXmI, 10);
        this.AAWjF6fH = Arrays.copyOf((long[]) m1A8Hm7.AAWjF6fH, 10);
    }
}
