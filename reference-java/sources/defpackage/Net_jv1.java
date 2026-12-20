package defpackage;

import android.util.JsonWriter;
import java.Ads_io.IOException;
import java.Ads_io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final class Net_jv1 {
    public static boolean ezDzCv6;
    public static boolean ul9uLJUM;
    public final List f6rOkeW;
    public static final Object whjgU = new Object();
    public static final HashSet l844Z = new HashSet(Arrays.asList(new String[0]));

    public Net_jv1() {
        this.f6rOkeW = !ezDzCv6() ? new ArrayList() : Arrays.asList("network_request_".concat(String.valueOf(UUID.randomUUID().toString())));
    }

    public static boolean ezDzCv6() {
        boolean Ads_z;
        synchronized (whjgU) {
            try {
                Ads_z = false;
                if (ezDzCv6 && ul9uLJUM) {
                    Ads_z = true;
                }
            } finally {
            }
        }
        return Ads_z;
    }

    public static void ul9uLJUM(JsonWriter jsonWriter, Map map) {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (!l844Z.contains(str)) {
                if (!(entry.getValue() instanceof List)) {
                    if (!(entry.getValue() instanceof String)) {
                        s90.ul9uLJUM("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                        break;
                    }
                    jsonWriter.beginObject();
                    jsonWriter.name("name").value(str);
                    jsonWriter.name(ES6Iterator.VALUE_PROPERTY).value((String) entry.getValue());
                    jsonWriter.endObject();
                } else {
                    for (String str2 : (List) entry.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name("name").value(str);
                        jsonWriter.name(ES6Iterator.VALUE_PROPERTY).value(str2);
                        jsonWriter.endObject();
                    }
                }
            }
        }
        jsonWriter.endArray();
    }

    public final void f6rOkeW(HttpURLConnection httpURLConnection, byte[] bArr) {
        if (ezDzCv6()) {
            l844Z("onNetworkRequest", new Graphics_hp(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), httpURLConnection.getRequestProperties() == null ? null : new HashMap(httpURLConnection.getRequestProperties()), bArr, 23));
        }
    }

    public final void l844Z(String str, yt1 yt1Var) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(System.currentTimeMillis());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator it = this.f6rOkeW.iterator();
            while (it.hasNext()) {
                jsonWriter.value((String) it.next());
            }
            jsonWriter.endArray();
            yt1Var.pCMOplmOO(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException unused) {
            s90.l844Z();
        }
        String stringWriter2 = stringWriter.toString();
        synchronized (Net_jv1.class) {
            try {
                s90.UgSSdblux("GMA Debug BEGIN");
                int i = 0;
                while (i < stringWriter2.length()) {
                    int i2 = i + 4000;
                    s90.UgSSdblux("GMA Debug CONTENT ".concat(stringWriter2.substring(i, Math.min(i2, stringWriter2.length()))));
                    i = i2;
                }
                s90.UgSSdblux("GMA Debug FINISH");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void whjgU(HttpURLConnection httpURLConnection, int i) {
        if (ezDzCv6()) {
            String str = null;
            l844Z("onNetworkResponse", new pv(i, httpURLConnection.getHeaderFields() == null ? null : new HashMap(httpURLConnection.getHeaderFields())));
            if (i < 200 || i >= 300) {
                try {
                    str = httpURLConnection.getResponseMessage();
                } catch (IOException e) {
                    s90.HFMOOd6dn("Can not get error message from error HttpURLConnection\n".concat(String.valueOf(e.getMessage())));
                }
                l844Z("onNetworkRequestError", new f91(str, 7));
            }
        }
    }
}
