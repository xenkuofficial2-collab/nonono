package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class zc1 {
    public static final zc1 whjgU;
    public final HashMap f6rOkeW = new HashMap();

    static {
        s91 s91Var = s91.QVd7WzeM;
        zc1 zc1Var = new zc1();
        try {
            zc1Var.f6rOkeW(s91Var, wc1.class);
            whjgU = zc1Var;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public final synchronized void f6rOkeW(s91 s91Var, Class cls) {
        try {
            HashMap hashMap = this.f6rOkeW;
            s91 s91Var2 = (s91) hashMap.get(cls);
            if (s91Var2 != null && !s91Var2.equals(s91Var)) {
                String obj = cls.toString();
                StringBuilder sb = new StringBuilder(obj.length() + 60);
                sb.append("Different key creator for parameters class ");
                sb.append(obj);
                sb.append(" already inserted");
                throw new GeneralSecurityException(sb.toString());
            }
            hashMap.put(cls, s91Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final EffectDef_L2rF0s4 whjgU(e91 e91Var, Integer num) {
        EffectDef_L2rF0s4 f6rOkeW;
        synchronized (this) {
            s91 s91Var = (s91) this.f6rOkeW.get(e91Var.getClass());
            if (s91Var == null) {
                String obj = e91Var.toString();
                StringBuilder sb = new StringBuilder(obj.length() + 86);
                sb.append("Cannot create a new key for parameters ");
                sb.append(obj);
                sb.append(": Ads_no key creator for this class was registered.");
                throw new GeneralSecurityException(sb.toString());
            }
            f6rOkeW = s91Var.f6rOkeW(e91Var, num);
        }
        return f6rOkeW;
    }
}
