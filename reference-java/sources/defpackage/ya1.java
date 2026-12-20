package defpackage;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class ya1 {
    public static final hd1 f6rOkeW = new hd1(va1.class, xa1.AAWjF6fH);
    public static final fd1 whjgU = new fd1("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", to.wDcZsq);
    public static final qc1 ezDzCv6 = new qc1(ua1.class, UI_ap.wDcZsq);
    public static final oc1 ul9uLJUM = new oc1("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", Ads_wa1.AAWjF6fH);

    public static vh1 f6rOkeW(va1 va1Var) {
        p91 p91Var = va1Var.ul9uLJUM;
        h91 h91Var = (h91) (h91.class.equals(h91.class) ? h91.class.cast(EffectDef_kpF3wsvz.kYyJL6z) : (!h91.class.equals(Graphics_k91.class) || ((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) ? null : h91.class.cast(new Graphics_k91(0)));
        if (h91Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
            return null;
        }
        Net_M1A8Hm7 l844Z = h91Var.l844Z(p91Var);
        bh1 YjE2wtb2 = ch1.YjE2wtb2();
        String str = (String) l844Z.QVd7WzeM;
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).JDp16(str);
        pm1 pm1Var = (pm1) l844Z.AAWjF6fH;
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).rDKpR1(pm1Var);
        int VIhQS3 = EffectDef_sTjtLM2WD.VIhQS3((g91) l844Z.ETXmI);
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).j8bBm6Bc(VIhQS3);
        byte[] whjgU2 = ((ch1) YjE2wtb2.ezDzCv6()).whjgU();
        try {
            xm1 xm1Var = xm1.f6rOkeW;
            int i = jm1.f6rOkeW;
            ch1 wG8XtF = ch1.wG8XtF(whjgU2, xm1.whjgU);
            uh1 YjE2wtb22 = vh1.YjE2wtb2();
            String str2 = va1Var.whjgU;
            YjE2wtb22.whjgU();
            ((vh1) YjE2wtb22.AAWjF6fH).JDp16(str2);
            YjE2wtb22.whjgU();
            ((vh1) YjE2wtb22.AAWjF6fH).rDKpR1(wG8XtF);
            return (vh1) YjE2wtb22.ezDzCv6();
        } catch (pn1 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    public static va1 whjgU(vh1 vh1Var, g91 g91Var) {
        g91 g91Var2;
        w91 w91Var = w91.VqSO4Lt;
        g91 g91Var3 = g91.LyrUgTu;
        g91 g91Var4 = g91.yzolvGg;
        g91 g91Var5 = g91.ETXmI;
        g91 g91Var6 = g91.AAWjF6fH;
        g91 g91Var7 = g91.QVd7WzeM;
        g91 g91Var8 = g91.ADIKda;
        bh1 YjE2wtb2 = ch1.YjE2wtb2();
        String nccOKIk2y = vh1Var.efpUr().nccOKIk2y();
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).JDp16(nccOKIk2y);
        pm1 efpUr = vh1Var.efpUr().efpUr();
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).rDKpR1(efpUr);
        YjE2wtb2.whjgU();
        ((ch1) YjE2wtb2.AAWjF6fH).j8bBm6Bc(5);
        e91 O6GpiiET = EffectDef_z3JbSK.O6GpiiET(((ch1) YjE2wtb2.ezDzCv6()).whjgU());
        if (O6GpiiET instanceof ga1) {
            g91Var2 = g91Var8;
        } else if (O6GpiiET instanceof oa1) {
            g91Var2 = g91Var7;
        } else if (O6GpiiET instanceof ib1) {
            g91Var2 = g91Var6;
        } else if (O6GpiiET instanceof y91) {
            g91Var2 = g91Var5;
        } else if (O6GpiiET instanceof ca1) {
            g91Var2 = g91Var4;
        } else {
            if (!(O6GpiiET instanceof la1)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(O6GpiiET.toString()));
            }
            g91Var2 = g91Var3;
        }
        if (g91Var == g91.ul9uLJUM) {
            w91Var = w91.K9OlLG;
        } else if (g91Var != g91.UgSSdblux) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
        }
        String nccOKIk2y2 = vh1Var.nccOKIk2y();
        p91 p91Var = (p91) O6GpiiET;
        if (nccOKIk2y2 == null) {
            Analytics_BvM6dqV.QVd7WzeM("kekUri must be set");
            return null;
        }
        if (p91Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("dekParametersForNewKeys must be set");
            return null;
        }
        if (p91Var.f6rOkeW()) {
            Analytics_BvM6dqV.QVd7WzeM("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((g91Var2 == g91Var8 && (p91Var instanceof ga1)) || ((g91Var2 == g91Var7 && (p91Var instanceof oa1)) || ((g91Var2 == g91Var6 && (p91Var instanceof ib1)) || ((g91Var2 == g91Var5 && (p91Var instanceof y91)) || ((g91Var2 == g91Var4 && (p91Var instanceof ca1)) || (g91Var2 == g91Var3 && (p91Var instanceof la1))))))) {
            return new va1(w91Var, nccOKIk2y2, g91Var2, p91Var);
        }
        String str = g91Var2.whjgU;
        String valueOf = String.valueOf(p91Var);
        StringBuilder sb = new StringBuilder(valueOf.length() + str.length() + 67 + 1);
        x81uH1X.O6GpiiET(sb, "Cannot use parsing strategy ", str, " when new keys are picked according to ", valueOf);
        sb.append(".");
        throw new GeneralSecurityException(sb.toString());
    }
}
