package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import defpackage.B0iq3dAE;
import defpackage.NuDET4P;
import defpackage.YziMe;
import defpackage.dw;
import defpackage.ilvUW61U;
import defpackage.oPCxjDsMs;
import defpackage.qWG4ljV;
import defpackage.rgehlSVK;
import defpackage.uz;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ConfigFetchHttpClient {
    public static final Pattern pCMOplmOO = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    public final long HFMOOd6dn;
    public final long UgSSdblux;
    public final String ezDzCv6;
    public final Context f6rOkeW;
    public final String l844Z;
    public final String ul9uLJUM;
    public final String whjgU;

    public ConfigFetchHttpClient(Context context, String str, String str2, long j, long j2) {
        this.f6rOkeW = context;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        Matcher matcher = pCMOplmOO.matcher(str);
        this.ul9uLJUM = matcher.matches() ? matcher.group(1) : null;
        this.l844Z = "firebase";
        this.UgSSdblux = j;
        this.HFMOOd6dn = j2;
    }

    public static JSONObject ezDzCv6(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = bufferedReader.read();
            if (read == -1) {
                return new JSONObject(sb.toString());
            }
            sb.append((char) read);
        }
    }

    public static void ul9uLJUM(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final JSONObject f6rOkeW(String str, String str2, Map map, Long l, Map map2) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            throw new NuDET4P("Fetch failed: Firebase installation id is null.");
        }
        hashMap.put("appInstanceId", str);
        hashMap.put("appInstanceIdToken", str2);
        hashMap.put("appId", this.whjgU);
        Context context = this.f6rOkeW;
        Locale locale = context.getResources().getConfiguration().locale;
        hashMap.put("countryCode", locale.getCountry());
        hashMap.put("languageCode", locale.toLanguageTag());
        int i = Build.VERSION.SDK_INT;
        hashMap.put("platformVersion", Integer.toString(i));
        hashMap.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                hashMap.put("appVersion", packageInfo.versionName);
                hashMap.put("appBuild", Long.toString(i >= 28 ? oPCxjDsMs.l844Z(packageInfo) : packageInfo.versionCode));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        hashMap.put("packageName", context.getPackageName());
        hashMap.put("sdkVersion", "23.1.0");
        hashMap.put("analyticsUserProperties", new JSONObject(map));
        if (!map2.isEmpty()) {
            hashMap.put("customSignals", new JSONObject(map2));
            Objects.toString(map2.keySet());
        }
        if (l != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            hashMap.put("firstOpenTime", simpleDateFormat.format(l));
        }
        return new JSONObject(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0075 A[LOOP:0: B:8:0x006f->B:10:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af A[Catch: all -> 0x0161, IOException | JSONException -> 0x0164, IOException -> 0x0167, TRY_LEAVE, TryCatch #1 {all -> 0x0161, blocks: (B:14:0x0093, B:16:0x00af, B:83:0x0169, B:84:0x0172, B:96:0x0173, B:97:0x017a), top: B:13:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0169 A[Catch: all -> 0x0161, IOException | JSONException -> 0x0164, IOException -> 0x0167, TRY_ENTER, TryCatch #1 {all -> 0x0161, blocks: (B:14:0x0093, B:16:0x00af, B:83:0x0169, B:84:0x0172, B:96:0x0173, B:97:0x017a), top: B:13:0x0093 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public YziMe fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l, Date date, Map<String, String> map3) {
        String str4;
        int responseCode;
        JSONObject jSONObject;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONArray jSONArray2;
        boolean z;
        byte[] Nz1TwXGk;
        httpURLConnection.setDoOutput(true);
        long j = this.UgSSdblux;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(j));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.HFMOOd6dn));
        httpURLConnection.setRequestProperty("If-None-Match", str3);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.ezDzCv6);
        Context context = this.f6rOkeW;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            Nz1TwXGk = dw.Nz1TwXGk(context, context.getPackageName());
        } catch (PackageManager.NameNotFoundException unused) {
            context.getPackageName();
        }
        if (Nz1TwXGk == null) {
            context.getPackageName();
            str4 = null;
            httpURLConnection.setRequestProperty("X-Android-Cert", str4);
            httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
            httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            try {
                try {
                    ul9uLJUM(httpURLConnection, f6rOkeW(str, str2, map, l, map3).toString().getBytes("utf-8"));
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        throw new qWG4ljV(responseCode, httpURLConnection.getResponseMessage());
                    }
                    String headerField = httpURLConnection.getHeaderField("ETag");
                    JSONObject ezDzCv6 = ezDzCv6(httpURLConnection);
                    httpURLConnection.disconnect();
                    try {
                        httpURLConnection.getInputStream().close();
                    } catch (IOException unused2) {
                    }
                    try {
                        rgehlSVK ul9uLJUM = ilvUW61U.ul9uLJUM();
                        ul9uLJUM.ul9uLJUM = date;
                        try {
                            jSONObject = ezDzCv6.getJSONObject("entries");
                        } catch (JSONException unused3) {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            try {
                                ul9uLJUM.whjgU = new JSONObject(jSONObject.toString());
                            } catch (JSONException unused4) {
                            }
                        }
                        try {
                            jSONArray = ezDzCv6.getJSONArray("experimentDescriptions");
                        } catch (JSONException unused5) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            try {
                                ul9uLJUM.l844Z = new JSONArray(jSONArray.toString());
                            } catch (JSONException unused6) {
                            }
                        }
                        try {
                            jSONObject2 = ezDzCv6.getJSONObject("personalizationMetadata");
                        } catch (JSONException unused7) {
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            try {
                                ul9uLJUM.ezDzCv6 = new JSONObject(jSONObject2.toString());
                            } catch (JSONException unused8) {
                            }
                        }
                        String string = ezDzCv6.has("templateVersion") ? ezDzCv6.getString("templateVersion") : null;
                        if (string != null) {
                            ul9uLJUM.f6rOkeW = Long.parseLong(string);
                        }
                        try {
                            jSONArray2 = ezDzCv6.getJSONArray("rolloutMetadata");
                        } catch (JSONException unused9) {
                            jSONArray2 = null;
                        }
                        if (jSONArray2 != null) {
                            try {
                                ul9uLJUM.UgSSdblux = new JSONArray(jSONArray2.toString());
                            } catch (JSONException unused10) {
                            }
                        }
                        ilvUW61U f6rOkeW = ul9uLJUM.f6rOkeW();
                        try {
                            z = !ezDzCv6.get("state").equals("NO_CHANGE");
                        } catch (JSONException unused11) {
                            z = true;
                        }
                        return !z ? new YziMe(1, f6rOkeW, null) : new YziMe(0, f6rOkeW, headerField);
                    } catch (JSONException e) {
                        throw new NuDET4P(e, "Fetch failed: fetch response could not be parsed.");
                    }
                } finally {
                }
            } catch (IOException | JSONException e2) {
                throw new NuDET4P(e2, "The client had an error while calling the backend!");
            }
        } else {
            str4 = uz.QVd7WzeM(Nz1TwXGk);
            httpURLConnection.setRequestProperty("X-Android-Cert", str4);
            httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
            httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            while (r14.hasNext()) {
            }
            ul9uLJUM(httpURLConnection, f6rOkeW(str, str2, map, l, map3).toString().getBytes("utf-8"));
            httpURLConnection.connect();
            responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
            }
        }
    }

    public final HttpURLConnection whjgU() {
        try {
            return (HttpURLConnection) new URL("https://firebaseremoteconfig.googleapis.com/v1/projects/" + this.ul9uLJUM + "/namespaces/" + this.l844Z + ":fetch").openConnection();
        } catch (IOException e) {
            throw new B0iq3dAE(e.getMessage());
        }
    }
}
