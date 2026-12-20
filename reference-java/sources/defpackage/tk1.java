package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class tk1 {
    public static final Analytics_xm HFMOOd6dn;
    public static final hd1 f6rOkeW = new hd1(vj1.class, bb1.wDcZsq);
    public static final fd1 whjgU = new fd1("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", xa1.YjE2wtb2);
    public static final qc1 ezDzCv6 = new qc1(xj1.class, bb1.YjE2wtb2);
    public static final oc1 ul9uLJUM = new oc1("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", MLInfer_gb1.YjE2wtb2);
    public static final qc1 l844Z = new qc1(wj1.class, Ads_wa1.YjE2wtb2);
    public static final oc1 UgSSdblux = new oc1("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", xa1.wDcZsq);

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        qg1 qg1Var = qg1.SHA256;
        uj1 uj1Var = uj1.whjgU;
        hashMap.put(qg1Var, uj1Var);
        hashMap2.put(uj1Var, qg1Var);
        qg1 qg1Var2 = qg1.SHA384;
        uj1 uj1Var2 = uj1.ezDzCv6;
        hashMap.put(qg1Var2, uj1Var2);
        hashMap2.put(uj1Var2, qg1Var2);
        qg1 qg1Var3 = qg1.SHA512;
        uj1 uj1Var3 = uj1.ul9uLJUM;
        hashMap.put(qg1Var3, uj1Var3);
        hashMap2.put(uj1Var3, qg1Var3);
        HFMOOd6dn = new Analytics_xm(Collections.unmodifiableMap(hashMap), 28, Collections.unmodifiableMap(hashMap2));
    }

    public static ji1 ezDzCv6(vj1 vj1Var) {
        ii1 YjE2wtb2 = ji1.YjE2wtb2();
        uj1 uj1Var = vj1Var.ul9uLJUM;
        Analytics_xm xmVar = HFMOOd6dn;
        qg1 qg1Var = (qg1) xmVar.K9OlLG(uj1Var);
        YjE2wtb2.whjgU();
        ((ji1) YjE2wtb2.AAWjF6fH).JDp16(qg1Var);
        qg1 qg1Var2 = (qg1) xmVar.K9OlLG(vj1Var.l844Z);
        YjE2wtb2.whjgU();
        ((ji1) YjE2wtb2.AAWjF6fH).rDKpR1(qg1Var2);
        int i = vj1Var.UgSSdblux;
        YjE2wtb2.whjgU();
        ((ji1) YjE2wtb2.AAWjF6fH).lfEweIeJ(i);
        return (ji1) YjE2wtb2.ezDzCv6();
    }

    public static g91 f6rOkeW(ba1 ba1Var) {
        if (ba1Var.equals(ba1.rGxYDgGQl)) {
            return g91.UgSSdblux;
        }
        if (ba1Var == ba1.VqSO4Lt) {
            return g91.ul9uLJUM;
        }
        if (ba1Var == ba1.qLct9R1Ik) {
            return g91.HFMOOd6dn;
        }
        if (ba1Var == ba1.rj2oTU) {
            return g91.l844Z;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ba1Var)));
    }

    public static UI_kt l844Z(pm1 pm1Var) {
        return new UI_kt(16, new BigInteger(1, pm1Var.l844Z()));
    }

    public static ni1 ul9uLJUM(xj1 xj1Var) {
        mi1 JDp16 = ni1.JDp16();
        ji1 ezDzCv62 = ezDzCv6(xj1Var.yzolvGg);
        JDp16.whjgU();
        ((ni1) JDp16.AAWjF6fH).j8bBm6Bc(ezDzCv62);
        byte[] rj2oTU = PoseTrack_uoUWWh.rj2oTU(xj1Var.LyrUgTu);
        nm1 nm1Var = pm1.AAWjF6fH;
        nm1 efpUr = pm1.efpUr(rj2oTU, 0, rj2oTU.length);
        JDp16.whjgU();
        ((ni1) JDp16.AAWjF6fH).Nz1TwXGk(efpUr);
        byte[] rj2oTU2 = PoseTrack_uoUWWh.rj2oTU(xj1Var.yzolvGg.whjgU);
        nm1 efpUr2 = pm1.efpUr(rj2oTU2, 0, rj2oTU2.length);
        JDp16.whjgU();
        ((ni1) JDp16.AAWjF6fH).IexGxNR(efpUr2);
        JDp16.whjgU();
        ((ni1) JDp16.AAWjF6fH).lfEweIeJ(0);
        return (ni1) JDp16.ezDzCv6();
    }

    public static ba1 whjgU(g91 g91Var) {
        if (g91Var == g91.UgSSdblux) {
            return ba1.rGxYDgGQl;
        }
        if (g91Var == g91.ul9uLJUM) {
            return ba1.VqSO4Lt;
        }
        if (g91Var == g91.HFMOOd6dn) {
            return ba1.qLct9R1Ik;
        }
        if (g91Var == g91.l844Z) {
            return ba1.rj2oTU;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
    }
}
