package defpackage;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class bCaxHSD {
    public final SharedPreferences f6rOkeW;
    public static final Date l844Z = new Date(-1);
    public static final Date UgSSdblux = new Date(-1);
    public final Object whjgU = new Object();
    public final Object ezDzCv6 = new Object();
    public final Object ul9uLJUM = new Object();

    public bCaxHSD(SharedPreferences sharedPreferences) {
        this.f6rOkeW = sharedPreferences;
    }

    public final xSxnOPZ ezDzCv6() {
        xSxnOPZ xsxnopz;
        synchronized (this.ul9uLJUM) {
            int i = this.f6rOkeW.getInt("num_failed_realtime_streams", 0);
            Date date = new Date(this.f6rOkeW.getLong("realtime_backoff_end_time_in_millis", -1L));
            xsxnopz = new xSxnOPZ();
            xsxnopz.f6rOkeW = i;
            xsxnopz.whjgU = date;
        }
        return xsxnopz;
    }

    public final xSxnOPZ f6rOkeW() {
        xSxnOPZ xsxnopz;
        synchronized (this.ezDzCv6) {
            int i = this.f6rOkeW.getInt("num_failed_fetches", 0);
            Date date = new Date(this.f6rOkeW.getLong("backoff_end_time_in_millis", -1L));
            xsxnopz = new xSxnOPZ();
            xsxnopz.f6rOkeW = i;
            xsxnopz.whjgU = date;
        }
        return xsxnopz;
    }

    public final void l844Z(int i, Date date) {
        synchronized (this.ul9uLJUM) {
            this.f6rOkeW.edit().putInt("num_failed_realtime_streams", i).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final void ul9uLJUM(int i, Date date) {
        synchronized (this.ezDzCv6) {
            this.f6rOkeW.edit().putInt("num_failed_fetches", i).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final HashMap whjgU() {
        try {
            JSONObject jSONObject = new JSONObject(this.f6rOkeW.getString("customSignals", "{}"));
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.optString(next));
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }
}
