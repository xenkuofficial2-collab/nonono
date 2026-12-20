package defpackage;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public interface ji extends pi, ii {
    @Override // defpackage.ii
    default void ezDzCv6(String str, Map map) {
        try {
            ul9uLJUM("openIntentAsync", Ads_k3.HFMOOd6dn.f6rOkeW.QVd7WzeM(map));
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Could not convert parameters to JSON.");
        }
    }

    @Override // defpackage.pi
    default void rGxYDgGQl(String str, String str2) {
        rj2oTU(x81uH1X.wZgCypW(new StringBuilder(cJndfciT.efpUr(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // defpackage.pi
    void rj2oTU(String str);

    @Override // defpackage.ii
    default void ul9uLJUM(String str, JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('openIntentAsync',");
        sb.append(jSONObject2);
        sb.append(");");
        String sb2 = sb.toString();
        int i = s90.whjgU;
        s90.ezDzCv6("Dispatching AFMA event: ".concat(sb2));
        rj2oTU(sb.toString());
    }
}
