package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class bd1 {
    public static final bd1 whjgU = new bd1();
    public final HashMap f6rOkeW = new HashMap();

    public final synchronized void f6rOkeW(String str, e91 e91Var) {
        try {
            HashMap hashMap = this.f6rOkeW;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, e91Var);
                return;
            }
            if (((e91) hashMap.get(str)).equals(e91Var)) {
                return;
            }
            String valueOf = String.valueOf(hashMap.get(str));
            String valueOf2 = String.valueOf(e91Var);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + valueOf.length() + 17 + valueOf2.length());
            sb.append("Parameters object with name ");
            sb.append(str);
            sb.append(" already exists (");
            sb.append(valueOf);
            sb.append("), cannot insert ");
            sb.append(valueOf2);
            throw new GeneralSecurityException(sb.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void whjgU(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            f6rOkeW((String) entry.getKey(), (e91) entry.getValue());
        }
    }
}
