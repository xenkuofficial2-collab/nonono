package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.Ads_io.BufferedReader;
import java.Ads_io.InputStreamReader;
import java.Ads_io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes3.dex */
public final class Net_N0o3gET {
    public static volatile Net_N0o3gET IIZXRTC;
    public volatile String CGCJaHsiIM;
    public volatile long GKq38MfC;
    public final SharedPreferences GNJJJSAf;
    public volatile String UHRdfFZU;
    public final Context VjuiSz15;
    public final ExecutorService c3kDDFvK3;
    public volatile String gF9zmS4;
    public final Handler sJLpDVHI;

    public Net_N0o3gET(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        this.VjuiSz15 = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("keyflaw_firebase_auth", 0);
        this.GNJJJSAf = sharedPreferences;
        this.CGCJaHsiIM = sharedPreferences.getString("firebase_uid", null);
        this.gF9zmS4 = sharedPreferences.getString("firebase_id_token", null);
        this.UHRdfFZU = sharedPreferences.getString("firebase_refresh_token", null);
        this.GKq38MfC = sharedPreferences.getLong("firebase_token_expires_at", 0L);
        this.c3kDDFvK3 = Executors.newSingleThreadExecutor();
        this.sJLpDVHI = new Handler(Looper.getMainLooper());
    }

    public final boolean CGCJaHsiIM() {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                byte[] bArr = {-32, -91, -79, 39, -19, 56, 34, -79, -110, 33, 125, 120, 114, 45, -48, -20, -12, -92, -62, -29, -15, -89, -23, -104, 47, -58, -87, -124, -71, -51, 114, 68, -48, -76, -43, 27, -57, -47, -105, -65, -35, 28, -41, 27, -106, 54, 58, 65, 91, -18, -116, 33, 124, -45, 95, -3, -12, -29, -25, 93, 43, 95, -115, 63, 90, 6, 114, -39, 42, -114, 94, 18, -67, -28, 105, -121, 105, 92, 7, 118, 92, 6, -82, 110, -77, -29, -121, 26, 41, Byte.MIN_VALUE, -90, -114, -113, -82, -9, -105, -13, 64, 14, -79, 13};
                byte[] bArr2 = new byte[Token.ASSIGN_SUB];
                int i = 648104291;
                for (int i2 = 0; i2 < 101; i2++) {
                    i = (i * 1664525) + 1013904223;
                    bArr2[i2] = (byte) (bArr[i2] ^ ((i >>> 16) & 255));
                }
                URLConnection openConnection = new URL(new String(bArr2, zBCF1fWsz6.VjuiSz15)).openConnection();
                SpeIa36AK.gF9zmS4(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(8000);
                httpURLConnection.setReadTimeout(8000);
                httpURLConnection.setRequestProperty("Content-Type", "application/json; UTF-8");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            String jSONObject = new JSONObject().put("returnSecureToken", true).toString();
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes = jSONObject.getBytes(charset);
            SpeIa36AK.UHRdfFZU(bytes, "getBytes(...)");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes);
                outputStream.flush();
                SpeIa36AK.c3kDDFvK3(outputStream, null);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    Log.w("FirebaseAuthManager", "Anonymous sign-in HTTP error: " + responseCode);
                    httpURLConnection.disconnect();
                    return false;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), charset));
                try {
                    String iAaOLnv = SpeIa36AK.iAaOLnv(bufferedReader);
                    SpeIa36AK.c3kDDFvK3(bufferedReader, null);
                    JSONObject jSONObject2 = new JSONObject(iAaOLnv);
                    String string = jSONObject2.getString("localId");
                    String string2 = jSONObject2.getString("idToken");
                    String string3 = jSONObject2.getString("refreshToken");
                    long optLong = (jSONObject2.optLong("expiresIn", 3600L) * 1000) + System.currentTimeMillis();
                    this.CGCJaHsiIM = string;
                    this.gF9zmS4 = string2;
                    this.UHRdfFZU = string3;
                    this.GKq38MfC = optLong;
                    this.GNJJJSAf.edit().putString("firebase_uid", string).putString("firebase_id_token", string2).putString("firebase_refresh_token", string3).putLong("firebase_token_expires_at", optLong).apply();
                    Log.i("FirebaseAuthManager", "Anonymous sign-in successful. UID: " + string);
                    httpURLConnection.disconnect();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            Log.w("FirebaseAuthManager", "Anonymous sign-in failed: " + e.getMessage());
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public final boolean GNJJJSAf() {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                byte[] bArr = {-27, -42, 109, 46, -3, 122, -122, 50, 28, -18, 14, 101, 65, 119, -66, -32, 69, 69, 119, -56, -6, 82, 15, 30, 20, -111, 92, 92, -20, -89, 10, -98, -64, -41, -29, -126, -89, 97, -112, 81, 3, -87, 101, -86, -101, 99, -122, -39, -84, -18, 111, 75, -11, -61, -81, -51, -3, 29, 9, 55, 7, 75, -36, -63, 62, 44, 78, 18, 85, 67, 90, 65, 97, 57, -100, -76, -25, -17, -4, -48, 60, -39, 23, -8, -84, 109, -63};
                byte[] bArr2 = new byte[87];
                int i = 931742267;
                for (int i2 = 0; i2 < 87; i2++) {
                    i = (i * 1664525) + 1013904223;
                    bArr2[i2] = (byte) (bArr[i2] ^ ((i >>> 16) & 255));
                }
                URLConnection openConnection = new URL(new String(bArr2, zBCF1fWsz6.VjuiSz15)).openConnection();
                SpeIa36AK.gF9zmS4(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(8000);
                httpURLConnection.setReadTimeout(8000);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String str = "grant_type=refresh_token&refresh_token=" + this.UHRdfFZU;
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            SpeIa36AK.UHRdfFZU(bytes, "getBytes(...)");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes);
                outputStream.flush();
                SpeIa36AK.c3kDDFvK3(outputStream, null);
                if (httpURLConnection.getResponseCode() != 200) {
                    httpURLConnection.disconnect();
                    return false;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), charset));
                try {
                    String iAaOLnv = SpeIa36AK.iAaOLnv(bufferedReader);
                    SpeIa36AK.c3kDDFvK3(bufferedReader, null);
                    JSONObject jSONObject = new JSONObject(iAaOLnv);
                    String string = jSONObject.getString("id_token");
                    String string2 = jSONObject.getString("refresh_token");
                    String string3 = jSONObject.getString("user_id");
                    long optLong = (jSONObject.optLong("expires_in", 3600L) * 1000) + System.currentTimeMillis();
                    this.gF9zmS4 = string;
                    this.UHRdfFZU = string2;
                    this.CGCJaHsiIM = string3;
                    this.GKq38MfC = optLong;
                    this.GNJJJSAf.edit().putString("firebase_uid", string3).putString("firebase_id_token", string).putString("firebase_refresh_token", string2).putLong("firebase_token_expires_at", optLong).apply();
                    httpURLConnection.disconnect();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            Log.w("FirebaseAuthManager", "Token refresh failed: " + e.getMessage());
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public final void VjuiSz15(nbQfuPv nbqfupv, String str, String str2) {
        this.sJLpDVHI.post(new UI_XdI7oYmM(nbqfupv, str, str2, 0));
    }
}
