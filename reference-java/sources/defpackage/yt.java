package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class yt {
    public static final Pattern f6rOkeW = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);
    public static final Pattern whjgU = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);

    public static String f6rOkeW(String str, String... strArr) {
        String str2;
        StringBuilder sb = new StringBuilder();
        Matcher matcher = f6rOkeW.matcher(str);
        if (matcher.find()) {
            int end = matcher.end();
            sb.append(str.substring(0, end));
            String str3 = strArr[0];
            if (str3 != null) {
                sb.append(str3);
            }
            sb.append(str.substring(end));
        } else {
            if (!whjgU.matcher(str).find() && (str2 = strArr[0]) != null) {
                sb.append(str2);
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static String whjgU(zm0 zm0Var) {
        qc qcVar = PoseTrack_tc.VcK4pvpo;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && zm0Var.UhKhm3qDn) {
            l10 l10Var = zm0Var.ABtCvv;
            l10Var.getClass();
            if (((JSONObject) l10Var.AAWjF6fH).optBoolean((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Ttgigzj), true) && zm0Var.whjgU != 4) {
                int i = l10Var.Nz1TwXGk() == 1 ? 3 : 1;
                String str = zm0Var.RJNeFuOXC;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("creativeType", cJndfciT.UgSSdblux(i));
                    jSONObject.put("contentUrl", str);
                    return "<script>Object.defineProperty(window,'GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                } catch (JSONException unused) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                }
            }
        }
        return null;
    }
}
