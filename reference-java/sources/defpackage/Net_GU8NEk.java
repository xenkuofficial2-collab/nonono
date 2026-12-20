package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.JsonReader;
import java.Ads_io.BufferedReader;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.Ads_io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Net_GU8NEk {
    public final Graphics_dVNAZ1rfE ezDzCv6 = new Graphics_dVNAZ1rfE(2);
    public final Context f6rOkeW;
    public final LBGuNyY whjgU;
    public static final Pattern ul9uLJUM = Pattern.compile("[0-9]+s");
    public static final Charset l844Z = Charset.forName("UTF-8");

    public Net_GU8NEk(Context context, LBGuNyY lBGuNyY) {
        this.f6rOkeW = context;
        this.whjgU = lBGuNyY;
    }

    public static void ADIKda(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            Analytics_hLre3N.ETXmI("Cannot send request to FIS servers. No OutputStream available.");
            return;
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void HFMOOd6dn(HttpURLConnection httpURLConnection, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:19.1.2");
            ADIKda(httpURLConnection, jSONObject.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            Analytics_BvM6dqV.ADIKda(e);
        }
    }

    public static fQUmA UgSSdblux(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, l844Z));
        byte Ads_b = (byte) (0 | 1);
        jsonReader.beginObject();
        long j = 0;
        String str = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("token")) {
                str = jsonReader.nextString();
            } else if (nextName.equals("expiresIn")) {
                j = ul9uLJUM(jsonReader.nextString());
                Ads_b = (byte) (Ads_b | 1);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        if (Ads_b == 1) {
            return new fQUmA(1, j, str);
        }
        Analytics_xd5R7wH.UgSSdblux("Missing required properties: tokenExpirationTimestamp");
        return null;
    }

    public static URL f6rOkeW(String str) {
        try {
            return new URL("https://firebaseinstallations.googleapis.com/v1/".concat(str));
        } catch (MalformedURLException e) {
            throw new ibhfVfH(e.getMessage());
        }
    }

    public static PhRr240 l844Z(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, l844Z));
        byte Ads_b = (byte) (0 | 1);
        jsonReader.beginObject();
        long j = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        fQUmA fquma = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("name")) {
                str2 = jsonReader.nextString();
            } else if (nextName.equals("fid")) {
                str3 = jsonReader.nextString();
            } else if (nextName.equals("refreshToken")) {
                str4 = jsonReader.nextString();
            } else if (nextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if (nextName2.equals("token")) {
                        str = jsonReader.nextString();
                    } else if (nextName2.equals("expiresIn")) {
                        j = ul9uLJUM(jsonReader.nextString());
                        Ads_b = (byte) (Ads_b | 1);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                if (Ads_b != 1) {
                    Analytics_xd5R7wH.UgSSdblux("Missing required properties: tokenExpirationTimestamp");
                    return null;
                }
                fquma = new fQUmA(0, j, str);
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return new PhRr240(str2, str3, str4, fquma, 1);
    }

    public static void pCMOplmOO(HttpURLConnection httpURLConnection) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:19.1.2");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            ADIKda(httpURLConnection, jSONObject2.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            Analytics_BvM6dqV.ADIKda(e);
        }
    }

    public static long ul9uLJUM(String str) {
        GLRender_Nah0nt.ETXmI("Invalid Expiration Timestamp.", ul9uLJUM.matcher(str).matches());
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    public static void whjgU(HttpURLConnection httpURLConnection, String str) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        String str2 = null;
        if (errorStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, l844Z));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                    sb.append('\n');
                }
                str2 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
            } catch (IOException unused) {
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        TextUtils.isEmpty(str);
    }

    public final HttpURLConnection ezDzCv6(URL url, String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "Ads_no-cache");
            Context context = this.f6rOkeW;
            httpURLConnection.addRequestProperty("X-Android-Package", context.getPackageName());
            N1NvM n1NvM = (N1NvM) this.whjgU.get();
            if (n1NvM != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) PoseTrack_RG1xsfDXV.pCMOplmOO(((zbBakjMk) n1NvM).f6rOkeW()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            String str2 = null;
            try {
                byte[] Nz1TwXGk = EffectDef_dw.Nz1TwXGk(context, context.getPackageName());
                if (Nz1TwXGk == null) {
                    context.getPackageName();
                } else {
                    str2 = EffectDef_uz.QVd7WzeM(Nz1TwXGk);
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                context.getPackageName();
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", str2);
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused4) {
            throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
        }
    }
}
