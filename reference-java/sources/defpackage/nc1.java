package defpackage;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class nc1 {
    public static final Logger ezDzCv6 = Logger.getLogger(nc1.class.getName());
    public static final nc1 ul9uLJUM = new nc1();
    public final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();
    public final ConcurrentHashMap whjgU = new ConcurrentHashMap();

    public final synchronized void ezDzCv6(tc1 tc1Var, int i, boolean Ads_z) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(i)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        l844Z(tc1Var, Ads_z);
    }

    public final synchronized void f6rOkeW(tc1 tc1Var, boolean Ads_z) {
        ezDzCv6(tc1Var, 1, Ads_z);
    }

    public final synchronized void l844Z(tc1 tc1Var, boolean Ads_z) {
        try {
            String str = tc1Var.f6rOkeW;
            if (Ads_z) {
                ConcurrentHashMap concurrentHashMap = this.whjgU;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = this.f6rOkeW;
            tc1 tc1Var2 = (tc1) concurrentHashMap2.get(str);
            if (tc1Var2 != null && !tc1Var2.getClass().equals(tc1Var.getClass())) {
                ezDzCv6.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite Ads_of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") Net_is already registered with " + tc1Var2.getClass().getName() + ", cannot be re-registered with " + tc1Var.getClass().getName());
            }
            concurrentHashMap2.putIfAbsent(str, tc1Var);
            this.whjgU.put(str, Boolean.valueOf(Ads_z));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized tc1 ul9uLJUM(String str) {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = this.f6rOkeW;
        if (!concurrentHashMap.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 98);
            sb.append("No key manager found for key type ");
            sb.append(str);
            sb.append(", see https://developers.google.com/tink/faq/registration_errors");
            throw new GeneralSecurityException(sb.toString());
        }
        return (tc1) concurrentHashMap.get(str);
    }

    public final tc1 whjgU(Class cls, String str) {
        tc1 ul9uLJUM2 = ul9uLJUM(str);
        if (ul9uLJUM2.whjgU.equals(cls)) {
            return ul9uLJUM2;
        }
        String name = cls.getName();
        String valueOf = String.valueOf(ul9uLJUM2.getClass());
        String obj = ul9uLJUM2.whjgU.toString();
        StringBuilder sb = new StringBuilder(cJndfciT.efpUr(name.length() + 53, 23, valueOf) + obj.length());
        x81uH1X.O6GpiiET(sb, "Primitive type ", name, " not supported by key manager Ads_of type ", valueOf);
        throw new GeneralSecurityException(H6OWkXZ5h.rGxYDgGQl(", which only supports: ", obj, sb));
    }
}
