package defpackage;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class vs0 {
    public static final ExecutorService f6rOkeW = Executors.newSingleThreadExecutor();
    public static WindowManager whjgU = null;
    public static volatile Point ezDzCv6 = null;
    public static us0 ul9uLJUM = null;
    public static final String[] l844Z = {"x", "y", "width", "height"};
    public static float UgSSdblux = Resources.getSystem().getDisplayMetrics().density;

    public static void ezDzCv6(JSONObject jSONObject) {
        float f;
        WindowManager windowManager = whjgU;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        try {
            if (windowManager != null) {
                Point point = ezDzCv6;
                if (point == null) {
                    if (whjgU != null) {
                        point = new Point(0, 0);
                        whjgU.getDefaultDisplay().getRealSize(point);
                    } else {
                        point = null;
                    }
                    ezDzCv6 = point;
                }
                if (point != null) {
                    float f3 = point.x;
                    float f4 = UgSSdblux;
                    f2 = f3 / f4;
                    f = point.y / f4;
                    jSONObject.put("width", f2);
                    jSONObject.put("height", f);
                    return;
                }
            }
            jSONObject.put("width", f2);
            jSONObject.put("height", f);
            return;
        } catch (JSONException unused) {
            return;
        }
        f = 0.0f;
    }

    public static JSONObject f6rOkeW(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i / UgSSdblux);
            jSONObject.put("y", i2 / UgSSdblux);
            jSONObject.put("width", i3 / UgSSdblux);
            jSONObject.put("height", i4 / UgSSdblux);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static boolean ul9uLJUM(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null && jSONObject2 != null) {
            String[] strArr = l844Z;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i < 4) {
                    String str = strArr[i];
                    if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                        break;
                    }
                    i++;
                } else if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                    if (optJSONArray != null || optJSONArray2 != null) {
                        if ((optJSONArray == null && optJSONArray2 == null) || (optJSONArray != null && optJSONArray2 != null && optJSONArray.length() == optJSONArray2.length())) {
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                if (!optJSONArray.optString(i2, "").equals(optJSONArray2.optString(i2, ""))) {
                                    break;
                                }
                            }
                        }
                    }
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("childViews");
                    JSONArray optJSONArray4 = jSONObject2.optJSONArray("childViews");
                    if (optJSONArray3 == null && optJSONArray4 == null) {
                        return true;
                    }
                    if ((optJSONArray3 == null && optJSONArray4 == null) || (optJSONArray3 != null && optJSONArray4 != null && optJSONArray3.length() == optJSONArray4.length())) {
                        for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                            if (ul9uLJUM(optJSONArray3.optJSONObject(i3), optJSONArray4.optJSONObject(i3))) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void whjgU(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException unused) {
            new StringBuilder(str.length() + 47);
        }
    }
}
