package defpackage;

import android.util.Log;
import java.Ads_io.BufferedWriter;
import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class o2Sz4x {
    public static final Charset whjgU = Charset.forName("UTF-8");
    public final Ads_VXsn68o f6rOkeW;

    public o2Sz4x(Ads_VXsn68o vXsn68o) {
        this.f6rOkeW = vXsn68o;
    }

    public static void UgSSdblux(File file) {
        if (file.exists() && file.delete()) {
            file.getAbsolutePath();
        }
    }

    public static HashMap f6rOkeW(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String str2 = null;
            if (!jSONObject.isNull(next)) {
                str2 = jSONObject.optString(next, null);
            }
            hashMap.put(next, str2);
        }
        return hashMap;
    }

    public static String l844Z(List list) {
        HashMap hashMap = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(new JSONObject(Lzzkzwr.f6rOkeW.ezDzCv6(list.get(i))));
            } catch (JSONException unused) {
            }
        }
        hashMap.put("rolloutsState", jSONArray);
        return new JSONObject(hashMap).toString();
    }

    public static ArrayList whjgU(String str) {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                g6 g6Var = Lzzkzwr.f6rOkeW;
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("rolloutId");
                String string3 = jSONObject.getString("parameterKey");
                String string4 = jSONObject.getString("parameterValue");
                String string5 = jSONObject.getString("variantId");
                long j = jSONObject.getLong("templateVersion");
                if (string4.length() > 256) {
                    string4 = string4.substring(0, 256);
                }
                arrayList.add(new c42eB63W8(string2, string3, string4, string5, j));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public final void HFMOOd6dn(String str, Map map, boolean Ads_z) {
        String jSONObject;
        BufferedWriter bufferedWriter;
        Ads_VXsn68o vXsn68o = this.f6rOkeW;
        File ezDzCv6 = Ads_z ? vXsn68o.ezDzCv6(str, "internal-keys") : vXsn68o.ezDzCv6(str, "keys");
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                jSONObject = new JSONObject(map).toString();
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ezDzCv6), whjgU));
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(jSONObject);
            bufferedWriter.flush();
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter);
        } catch (Exception unused2) {
            bufferedWriter2 = bufferedWriter;
            UgSSdblux(ezDzCv6);
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter2);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter2);
            throw th;
        }
    }

    public final Map ezDzCv6(String str, boolean Ads_z) {
        FileInputStream fileInputStream;
        Ads_VXsn68o vXsn68o = this.f6rOkeW;
        File ezDzCv6 = Ads_z ? vXsn68o.ezDzCv6(str, "internal-keys") : vXsn68o.ezDzCv6(str, "keys");
        if (!ezDzCv6.exists() || ezDzCv6.length() == 0) {
            if (ezDzCv6.exists() && ezDzCv6.delete()) {
                ezDzCv6.getAbsolutePath();
            }
            return Collections.EMPTY_MAP;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(ezDzCv6);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            HashMap f6rOkeW = f6rOkeW(EffectDef_wUzRf.rinpGNjq6(fileInputStream));
            EffectDef_wUzRf.qLct9R1Ik(fileInputStream);
            return f6rOkeW;
        } catch (Exception unused2) {
            fileInputStream2 = fileInputStream;
            UgSSdblux(ezDzCv6);
            EffectDef_wUzRf.qLct9R1Ik(fileInputStream2);
            return Collections.EMPTY_MAP;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            EffectDef_wUzRf.qLct9R1Ik(fileInputStream2);
            throw th;
        }
    }

    public final void pCMOplmOO(String str, List list) {
        String l844Z;
        BufferedWriter bufferedWriter;
        File ezDzCv6 = this.f6rOkeW.ezDzCv6(str, "rollouts-state");
        if (list.isEmpty()) {
            if (ezDzCv6.exists() && ezDzCv6.delete()) {
                ezDzCv6.getAbsolutePath();
                return;
            }
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                l844Z = l844Z(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ezDzCv6), whjgU));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception unused) {
        }
        try {
            bufferedWriter.write(l844Z);
            bufferedWriter.flush();
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter);
        } catch (Exception unused2) {
            bufferedWriter2 = bufferedWriter;
            UgSSdblux(ezDzCv6);
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter2);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            EffectDef_wUzRf.qLct9R1Ik(bufferedWriter2);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    public final String ul9uLJUM(String str) {
        FileInputStream fileInputStream;
        File ezDzCv6 = this.f6rOkeW.ezDzCv6(str, "user-data");
        Closeable closeable = null;
        if (ezDzCv6.exists()) {
            ?? r8 = (ezDzCv6.length() > 0L ? 1 : (ezDzCv6.length() == 0L ? 0 : -1));
            try {
                if (r8 != 0) {
                    try {
                        fileInputStream = new FileInputStream(ezDzCv6);
                        try {
                            JSONObject jSONObject = new JSONObject(EffectDef_wUzRf.rinpGNjq6(fileInputStream));
                            String optString = !jSONObject.isNull("userId") ? jSONObject.optString("userId", null) : null;
                            Log.isLoggable("FirebaseCrashlytics", 3);
                            EffectDef_wUzRf.qLct9R1Ik(fileInputStream);
                            return optString;
                        } catch (Exception unused) {
                            UgSSdblux(ezDzCv6);
                            EffectDef_wUzRf.qLct9R1Ik(fileInputStream);
                            return null;
                        }
                    } catch (Exception unused2) {
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        EffectDef_wUzRf.qLct9R1Ik(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                closeable = r8;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        UgSSdblux(ezDzCv6);
        return null;
    }
}
