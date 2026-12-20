package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class me1 {
    public static final fd1 ezDzCv6;
    public static final Analytics_xm f6rOkeW;
    public static final oc1 l844Z;
    public static final qc1 ul9uLJUM;
    public static final hd1 whjgU;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        qg1 qg1Var = qg1.SHA1;
        de1 de1Var = de1.whjgU;
        hashMap.put(qg1Var, de1Var);
        hashMap2.put(de1Var, qg1Var);
        qg1 qg1Var2 = qg1.SHA224;
        de1 de1Var2 = de1.ezDzCv6;
        hashMap.put(qg1Var2, de1Var2);
        hashMap2.put(de1Var2, qg1Var2);
        qg1 qg1Var3 = qg1.SHA256;
        de1 de1Var3 = de1.ul9uLJUM;
        hashMap.put(qg1Var3, de1Var3);
        hashMap2.put(de1Var3, qg1Var3);
        qg1 qg1Var4 = qg1.SHA384;
        de1 de1Var4 = de1.l844Z;
        hashMap.put(qg1Var4, de1Var4);
        hashMap2.put(de1Var4, qg1Var4);
        qg1 qg1Var5 = qg1.SHA512;
        de1 de1Var5 = de1.UgSSdblux;
        hashMap.put(qg1Var5, de1Var5);
        hashMap2.put(de1Var5, qg1Var5);
        f6rOkeW = new Analytics_xm(Collections.unmodifiableMap(hashMap), 28, Collections.unmodifiableMap(hashMap2));
        whjgU = new hd1(ee1.class, MLInfer_gb1.O6GpiiET);
        ezDzCv6 = new fd1("type.googleapis.com/google.crypto.tink.HmacKey", Ads_wa1.O6GpiiET);
        ul9uLJUM = new qc1(be1.class, xa1.O6GpiiET);
        l844Z = new oc1("type.googleapis.com/google.crypto.tink.HmacKey", bb1.O6GpiiET);
    }

    public static g91 f6rOkeW(ka1 ka1Var) {
        if (ka1Var == ka1.VqSO4Lt) {
            return g91.UgSSdblux;
        }
        if (ka1Var == ka1.LyrUgTu) {
            return g91.ul9uLJUM;
        }
        if (ka1Var == ka1.K9OlLG) {
            return g91.l844Z;
        }
        if (ka1Var == ka1.wZgCypW) {
            return g91.HFMOOd6dn;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(ka1Var)));
    }

    public static ka1 whjgU(g91 g91Var) {
        if (g91Var == g91.UgSSdblux) {
            return ka1.VqSO4Lt;
        }
        if (g91Var == g91.ul9uLJUM) {
            return ka1.LyrUgTu;
        }
        if (g91Var == g91.l844Z) {
            return ka1.K9OlLG;
        }
        if (g91Var == g91.HFMOOd6dn) {
            return ka1.wZgCypW;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(g91Var.whjgU));
    }
}
