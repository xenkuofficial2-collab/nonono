package defpackage;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.auth.AuthConfig;
import java.Ads_io.InputStream;
import java.Ads_io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Net_N0DYOj99nj {
    public static volatile Net_N0DYOj99nj UHRdfFZU;
    public volatile boolean CGCJaHsiIM;
    public volatile long GNJJJSAf;
    public final SharedPreferences VjuiSz15;
    public final ExecutorService gF9zmS4;

    public Net_N0DYOj99nj(MainActivity mainActivity) {
        SharedPreferences sharedPreferences = mainActivity.getApplicationContext().getSharedPreferences("keyflaw_user_profile", 0);
        this.VjuiSz15 = sharedPreferences;
        this.GNJJJSAf = sharedPreferences.getLong("user_number", 0L);
        this.gF9zmS4 = Executors.newSingleThreadExecutor();
        new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x03c9 A[Catch: Exception -> 0x0356, TryCatch #9 {Exception -> 0x0356, blocks: (B:116:0x0311, B:119:0x0321, B:121:0x034e, B:122:0x0359, B:125:0x0363, B:127:0x0378, B:129:0x037e, B:130:0x0393, B:132:0x03c9, B:133:0x03d0, B:136:0x0408, B:154:0x0427, B:155:0x042a, B:135:0x0402, B:151:0x0425), top: B:115:0x0311, outer: #10, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00fe A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final KZR0TKDCTF GNJJJSAf(String str, String str2) {
        JSONObject jSONObject;
        String str3;
        boolean Ads_z;
        long j;
        long j2;
        String str4;
        long j3;
        HttpURLConnection httpURLConnection;
        Charset charset;
        OutputStream outputStream;
        String sb;
        HttpURLConnection httpURLConnection2;
        String str5;
        String str6;
        long j4;
        long j5;
        int responseCode;
        String str7;
        long j6;
        HttpURLConnection httpURLConnection3;
        HttpURLConnection httpURLConnection4;
        HttpURLConnection httpURLConnection5;
        HttpURLConnection httpURLConnection6;
        String[] strArr;
        HttpURLConnection httpURLConnection7;
        StringBuilder sb2;
        int responseCode2;
        Net_N0DYOj99nj n0DYOj99nj = this;
        if (str == null || str.length() == 0) {
            return null;
        }
        String str8 = "keyflaw";
        String[] strArr2 = {"keyflaw", "(default)"};
        int i = 0;
        while (i < 2) {
            str3 = strArr2[i];
            try {
                try {
                    sb2 = new StringBuilder();
                    strArr = strArr2;
                } catch (Exception e) {
                    e = e;
                    strArr = strArr2;
                }
                try {
                    sb2.append(SpeIa36AK.hwGIq43(str3));
                    sb2.append("/users/");
                    sb2.append(str);
                    URLConnection openConnection = new URL(sb2.toString()).openConnection();
                    SpeIa36AK.gF9zmS4(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection7 = (HttpURLConnection) openConnection;
                    httpURLConnection7.setRequestMethod("GET");
                    httpURLConnection7.setConnectTimeout(6000);
                    httpURLConnection7.setReadTimeout(6000);
                    if (str2 != null && str2.length() != 0) {
                        httpURLConnection7.setRequestProperty("Authorization", "Bearer " + str2);
                    }
                    try {
                        try {
                            responseCode2 = httpURLConnection7.getResponseCode();
                        } catch (Exception e2) {
                            e = e2;
                            Log.w("FirestoreManager", "Testing db candidate " + str3 + " error: " + e.getMessage());
                            if (httpURLConnection7 == null) {
                                i++;
                                strArr2 = strArr;
                            }
                            httpURLConnection7.disconnect();
                            i++;
                            strArr2 = strArr;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection6 = httpURLConnection7;
                        if (httpURLConnection6 != null) {
                            httpURLConnection6.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection7 = null;
                    Log.w("FirestoreManager", "Testing db candidate " + str3 + " error: " + e.getMessage());
                    if (httpURLConnection7 == null) {
                    }
                    httpURLConnection7.disconnect();
                    i++;
                    strArr2 = strArr;
                }
                if (responseCode2 == 200) {
                    jSONObject = new JSONObject(Graphics_YRGtOdXc.UHRdfFZU(httpURLConnection7.getInputStream())).optJSONObject("fields");
                    httpURLConnection7.disconnect();
                    Ads_z = true;
                    break;
                }
                if (responseCode2 == 404) {
                    InputStream errorStream = httpURLConnection7.getErrorStream();
                    String UHRdfFZU2 = errorStream != null ? Graphics_YRGtOdXc.UHRdfFZU(errorStream) : null;
                    if (UHRdfFZU2 == null || !DtCPkAhvHS.RgszFzzQd(UHRdfFZU2, "Database") || !DtCPkAhvHS.RgszFzzQd(UHRdfFZU2, "not found")) {
                        httpURLConnection7.disconnect();
                        jSONObject = null;
                        break;
                    }
                }
                httpURLConnection7.disconnect();
                i++;
                strArr2 = strArr;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection6 = null;
            }
        }
        jSONObject = null;
        str3 = null;
        Ads_z = false;
        SharedPreferences.Editor edit = n0DYOj99nj.VjuiSz15.edit();
        if (str3 == null) {
            str3 = "keyflaw";
        }
        edit.putString("firestore_db_id", str3).apply();
        if (Ads_z && jSONObject != null) {
            if (jSONObject.has("userNumber")) {
                str7 = "Authorization";
                j6 = jSONObject.getJSONObject("userNumber").optLong("integerValue", n0DYOj99nj.GNJJJSAf);
            } else {
                str7 = "Authorization";
                j6 = n0DYOj99nj.GNJJJSAf;
            }
            try {
                StringBuilder sb3 = new StringBuilder();
                String string = n0DYOj99nj.VjuiSz15.getString("firestore_db_id", "keyflaw");
                if (string != null) {
                    str8 = string;
                }
                sb3.append(SpeIa36AK.hwGIq43(str8));
                sb3.append("/users/");
                sb3.append(str);
                sb3.append("?updateMask.fieldPaths=lastSeenAt&updateMask.fieldPaths=appVersion&updateMask.fieldPaths=firstLaunch");
                URLConnection openConnection2 = new URL(sb3.toString()).openConnection();
                SpeIa36AK.gF9zmS4(openConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection5 = (HttpURLConnection) openConnection2;
                httpURLConnection5.setRequestMethod("PATCH");
                httpURLConnection5.setConnectTimeout(6000);
                httpURLConnection5.setReadTimeout(6000);
                httpURLConnection5.setRequestProperty("Content-Type", "application/json");
                if (str2 != null) {
                    httpURLConnection5.setRequestProperty(str7, "Bearer ".concat(str2));
                }
                httpURLConnection5.setDoOutput(true);
            } catch (Exception unused) {
                httpURLConnection4 = null;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection3 = null;
            }
            try {
                byte[] bytes = new JSONObject().put("fields", new JSONObject().put("lastSeenAt", new JSONObject().put("timestampValue", Graphics_YRGtOdXc.VjuiSz15())).put("appVersion", new JSONObject().put("stringValue", AuthConfig.APP_VERSION)).put("firstLaunch", new JSONObject().put("booleanValue", false))).toString().getBytes(StandardCharsets.UTF_8);
                SpeIa36AK.UHRdfFZU(bytes, "getBytes(...)");
                outputStream = httpURLConnection5.getOutputStream();
                try {
                    outputStream.write(bytes);
                    outputStream.flush();
                    SpeIa36AK.c3kDDFvK3(outputStream, null);
                    httpURLConnection5.getResponseCode();
                    httpURLConnection5.disconnect();
                } finally {
                }
            } catch (Exception unused2) {
                httpURLConnection4 = httpURLConnection5;
                if (httpURLConnection4 != null) {
                    httpURLConnection4.disconnect();
                }
                return new KZR0TKDCTF(str, j6, false);
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection3 = httpURLConnection5;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                }
                throw th;
            }
            return new KZR0TKDCTF(str, j6, false);
        }
        try {
            byte[] bArr = {112, -48, 50, 55, -14, -103, -92, 88, 105, -41, 8, -29, -6, -121, 85, -53, -85, -6, 98, 28, 94, 10, 55, 117, 6, -66, -32, 100, 86, 86, 120, 19, 92, 35, -70, -48, -96, Byte.MIN_VALUE, -71, -73, -115, 0, 69, 104, -36, 29};
            byte[] bArr2 = new byte[46];
            int i2 = 120441151;
            int i3 = 0;
            for (int i4 = 46; i3 < i4; i4 = 46) {
                i2 = (i2 * 1664525) + 1013904223;
                bArr2[i3] = (byte) (bArr[i3] ^ ((i2 >>> 16) & 255));
                i3++;
            }
            URLConnection openConnection3 = new URL(new String(bArr2, zBCF1fWsz6.VjuiSz15).concat("/allocateUserNumber")).openConnection();
            SpeIa36AK.gF9zmS4(openConnection3, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) openConnection3;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(6000);
            httpURLConnection.setReadTimeout(6000);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            if (str2 != null) {
                httpURLConnection.setRequestProperty("Authorization", "Bearer ".concat(str2));
            }
            httpURLConnection.setDoOutput(true);
            String jSONObject2 = new JSONObject().put("uid", str).put("appVersion", AuthConfig.APP_VERSION).toString();
            charset = StandardCharsets.UTF_8;
            byte[] bytes2 = jSONObject2.getBytes(charset);
            SpeIa36AK.UHRdfFZU(bytes2, "getBytes(...)");
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes2);
                outputStream.flush();
                outputStream.close();
            } finally {
            }
        } catch (Exception unused3) {
        }
        if (httpURLConnection.getResponseCode() == 200) {
            String UHRdfFZU3 = Graphics_YRGtOdXc.UHRdfFZU(httpURLConnection.getInputStream());
            httpURLConnection.disconnect();
            j2 = new JSONObject(UHRdfFZU3).optLong("userNumber", 0L);
            j = 0;
        } else {
            httpURLConnection.disconnect();
            try {
                StringBuilder sb4 = new StringBuilder();
                String string2 = n0DYOj99nj.VjuiSz15.getString("firestore_db_id", "keyflaw");
                if (string2 == null) {
                    string2 = "keyflaw";
                }
                sb4.append(SpeIa36AK.hwGIq43(string2));
                sb4.append("/counters/userCounter");
                sb = sb4.toString();
                URLConnection openConnection4 = new URL(sb).openConnection();
                SpeIa36AK.gF9zmS4(openConnection4, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection2 = (HttpURLConnection) openConnection4;
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setConnectTimeout(6000);
                httpURLConnection2.setReadTimeout(6000);
                if (str2 != null) {
                    httpURLConnection2.setRequestProperty("Authorization", "Bearer ".concat(str2));
                }
            } catch (Exception e4) {
                Log.w("FirestoreManager", "Counter allocation fallback error: " + e4.getMessage());
            }
            try {
                if (httpURLConnection2.getResponseCode() == 200) {
                    str5 = "fields";
                    JSONObject optJSONObject = new JSONObject(Graphics_YRGtOdXc.UHRdfFZU(httpURLConnection2.getInputStream())).optJSONObject(str5);
                    if (optJSONObject != null && optJSONObject.has("lastUserNumber")) {
                        str6 = "integerValue";
                        j4 = optJSONObject.getJSONObject("lastUserNumber").optLong(str6, 0L);
                        httpURLConnection2.disconnect();
                        j5 = j4 + 1;
                        URLConnection openConnection5 = new URL(sb + "?updateMask.fieldPaths=lastUserNumber").openConnection();
                        SpeIa36AK.gF9zmS4(openConnection5, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection8 = (HttpURLConnection) openConnection5;
                        httpURLConnection8.setRequestMethod("PATCH");
                        httpURLConnection8.setConnectTimeout(6000);
                        httpURLConnection8.setReadTimeout(6000);
                        httpURLConnection8.setRequestProperty("Content-Type", "application/json");
                        if (str2 != null) {
                            httpURLConnection8.setRequestProperty("Authorization", "Bearer ".concat(str2));
                        }
                        httpURLConnection8.setDoOutput(true);
                        byte[] bytes3 = new JSONObject().put(str5, new JSONObject().put("lastUserNumber", new JSONObject().put(str6, String.valueOf(j5)))).toString().getBytes(charset);
                        SpeIa36AK.UHRdfFZU(bytes3, "getBytes(...)");
                        outputStream = httpURLConnection8.getOutputStream();
                        outputStream.write(bytes3);
                        outputStream.flush();
                        outputStream.close();
                        responseCode = httpURLConnection8.getResponseCode();
                        httpURLConnection8.disconnect();
                        if (200 <= responseCode && responseCode < 300) {
                            j = 0;
                            j2 = j5;
                            n0DYOj99nj = this;
                        }
                        n0DYOj99nj = this;
                        j = 0;
                        j2 = n0DYOj99nj.GNJJJSAf <= 0 ? n0DYOj99nj.GNJJJSAf : 1L;
                    }
                } else {
                    str5 = "fields";
                }
                outputStream.write(bytes3);
                outputStream.flush();
                outputStream.close();
                responseCode = httpURLConnection8.getResponseCode();
                httpURLConnection8.disconnect();
                if (200 <= responseCode) {
                    j = 0;
                    j2 = j5;
                    n0DYOj99nj = this;
                }
                n0DYOj99nj = this;
                j = 0;
                if (n0DYOj99nj.GNJJJSAf <= 0) {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
            str6 = "integerValue";
            j4 = 0;
            httpURLConnection2.disconnect();
            j5 = j4 + 1;
            URLConnection openConnection52 = new URL(sb + "?updateMask.fieldPaths=lastUserNumber").openConnection();
            SpeIa36AK.gF9zmS4(openConnection52, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection82 = (HttpURLConnection) openConnection52;
            httpURLConnection82.setRequestMethod("PATCH");
            httpURLConnection82.setConnectTimeout(6000);
            httpURLConnection82.setReadTimeout(6000);
            httpURLConnection82.setRequestProperty("Content-Type", "application/json");
            if (str2 != null) {
            }
            httpURLConnection82.setDoOutput(true);
            byte[] bytes32 = new JSONObject().put(str5, new JSONObject().put("lastUserNumber", new JSONObject().put(str6, String.valueOf(j5)))).toString().getBytes(charset);
            SpeIa36AK.UHRdfFZU(bytes32, "getBytes(...)");
            outputStream = httpURLConnection82.getOutputStream();
        }
        if (j2 > j) {
            str4 = str;
            j3 = j2;
        } else if (n0DYOj99nj.GNJJJSAf > j) {
            j3 = n0DYOj99nj.GNJJJSAf;
            str4 = str;
        } else {
            str4 = str;
            j3 = 1;
        }
        n0DYOj99nj.VjuiSz15(str4, str2, j3);
        return new KZR0TKDCTF(str4, j3, true);
    }

    public final void VjuiSz15(String str, String str2, long j) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            StringBuilder sb = new StringBuilder();
            try {
                try {
                    String str3 = "keyflaw";
                    String string = this.VjuiSz15.getString("firestore_db_id", "keyflaw");
                    if (string != null) {
                        str3 = string;
                    }
                    sb.append(SpeIa36AK.hwGIq43(str3));
                    sb.append("/users?documentId=");
                    sb.append(str);
                    URLConnection openConnection = new URL(sb.toString()).openConnection();
                    SpeIa36AK.gF9zmS4(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) openConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setConnectTimeout(6000);
                    httpURLConnection.setReadTimeout(6000);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    if (str2 != null) {
                        httpURLConnection.setRequestProperty("Authorization", "Bearer ".concat(str2));
                    }
                    httpURLConnection.setDoOutput(true);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                String VjuiSz15 = Graphics_YRGtOdXc.VjuiSz15();
                byte[] bytes = new JSONObject().put("fields", new JSONObject().put("uid", new JSONObject().put("stringValue", str)).put("userNumber", new JSONObject().put("integerValue", String.valueOf(j))).put("createdAt", new JSONObject().put("timestampValue", VjuiSz15)).put("lastSeenAt", new JSONObject().put("timestampValue", VjuiSz15)).put("appVersion", new JSONObject().put("stringValue", AuthConfig.APP_VERSION)).put("appBuild", new JSONObject().put("integerValue", "45")).put("platform", new JSONObject().put("stringValue", AuthConfig.PLATFORM)).put("firstLaunch", new JSONObject().put("booleanValue", true))).toString().getBytes(StandardCharsets.UTF_8);
                SpeIa36AK.UHRdfFZU(bytes, "getBytes(...)");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
                    outputStream.flush();
                    SpeIa36AK.c3kDDFvK3(outputStream, null);
                    Log.i("FirestoreManager", "Create user doc code: " + httpURLConnection.getResponseCode());
                    httpURLConnection.disconnect();
                } finally {
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                Log.w("FirestoreManager", "Create user document failed: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
