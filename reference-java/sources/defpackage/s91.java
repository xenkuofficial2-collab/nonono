package defpackage;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final /* synthetic */ class s91 {
    public final /* synthetic */ int f6rOkeW;
    public static final /* synthetic */ s91 whjgU = new s91(0);
    public static final /* synthetic */ s91 ezDzCv6 = new s91(1);
    public static final /* synthetic */ s91 ul9uLJUM = new s91(2);
    public static final /* synthetic */ s91 l844Z = new s91(3);
    public static final /* synthetic */ s91 UgSSdblux = new s91(4);
    public static final /* synthetic */ s91 HFMOOd6dn = new s91(5);
    public static final /* synthetic */ s91 pCMOplmOO = new s91(6);
    public static final /* synthetic */ s91 ADIKda = new s91(7);
    public static final /* synthetic */ s91 AAWjF6fH = new s91(8);
    public static final /* synthetic */ s91 QVd7WzeM = new s91(9);
    public static final /* synthetic */ s91 ETXmI = new s91(10);
    public static final /* synthetic */ s91 yzolvGg = new s91(11);
    public static final /* synthetic */ s91 LyrUgTu = new s91(12);
    public static final /* synthetic */ s91 wZgCypW = new s91(13);
    public static final /* synthetic */ s91 K9OlLG = new s91(14);
    public static final /* synthetic */ s91 VqSO4Lt = new s91(15);

    public /* synthetic */ s91(int i) {
        this.f6rOkeW = i;
    }

    public final EffectDef_L2rF0s4 f6rOkeW(e91 e91Var, Integer num) {
        switch (this.f6rOkeW) {
            case 0:
                y91 y91Var = (y91) e91Var;
                md1 md1Var = u91.f6rOkeW;
                int i = y91Var.f6rOkeW;
                if (i != 16 && i != 32) {
                    Analytics_BvM6dqV.QVd7WzeM("AES key size must be 16 or 32 bytes");
                    return null;
                }
                Graphics_hp hpVar = new Graphics_hp(21);
                hpVar.AAWjF6fH = y91Var;
                hpVar.yzolvGg = num;
                hpVar.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(i);
                hpVar.ETXmI = MediaCodec_q20.qLct9R1Ik(y91Var.whjgU);
                return hpVar.K9OlLG();
            case 1:
                ca1 ca1Var = (ca1) e91Var;
                md1 md1Var2 = aa1.f6rOkeW;
                int i2 = ca1Var.f6rOkeW;
                if (i2 == 24) {
                    Analytics_BvM6dqV.QVd7WzeM("192 bit AES EAX Parameters are not valid");
                    return null;
                }
                UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(21, false);
                sfPYoFu.AAWjF6fH = ca1Var;
                sfPYoFu.ETXmI = num;
                sfPYoFu.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(i2);
                return sfPYoFu.rj2oTU();
            case 2:
                ga1 ga1Var = (ga1) e91Var;
                md1 md1Var3 = ea1.f6rOkeW;
                int i3 = ga1Var.f6rOkeW;
                if (i3 == 24) {
                    Analytics_BvM6dqV.QVd7WzeM("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(21, false);
                m1A8Hm7.AAWjF6fH = ga1Var;
                m1A8Hm7.ETXmI = num;
                m1A8Hm7.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(i3);
                return m1A8Hm7.v1apS();
            case 3:
                la1 la1Var = (la1) e91Var;
                md1 md1Var4 = ia1.f6rOkeW;
                UI_SfPYoFu sfPYoFu2 = new UI_SfPYoFu(22, false);
                sfPYoFu2.AAWjF6fH = la1Var;
                sfPYoFu2.ETXmI = num;
                sfPYoFu2.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(la1Var.f6rOkeW);
                return sfPYoFu2.rGxYDgGQl();
            case 4:
                md1 md1Var5 = na1.f6rOkeW;
                return ma1.nxY6Wnl(((oa1) e91Var).f6rOkeW, MediaCodec_q20.qLct9R1Ik(32), num);
            case 5:
                md1 md1Var6 = pa1.f6rOkeW;
                return ra1.nxY6Wnl((sa1) e91Var, num);
            case 6:
                tc1 tc1Var = qa1.f6rOkeW;
                return ua1.nxY6Wnl((va1) e91Var, num);
            case 7:
                return ab1.nxY6Wnl((db1) e91Var, MediaCodec_q20.qLct9R1Ik(32), num);
            case 8:
                md1 md1Var7 = hb1.f6rOkeW;
                return eb1.nxY6Wnl(((ib1) e91Var).f6rOkeW, MediaCodec_q20.qLct9R1Ik(32), num);
            case 9:
                zc1 zc1Var = zc1.whjgU;
                Net_M1A8Hm7 m1A8Hm72 = ((wc1) e91Var).f6rOkeW;
                nc1 nc1Var = nc1.ul9uLJUM;
                String str = (String) m1A8Hm72.QVd7WzeM;
                tc1 ul9uLJUM2 = nc1Var.ul9uLJUM(str);
                if (!((Boolean) nc1Var.whjgU.get(str)).booleanValue()) {
                    Analytics_BvM6dqV.QVd7WzeM("Creating new keys Net_is not allowed.");
                    return null;
                }
                Net_M1A8Hm7 ezDzCv62 = Net_M1A8Hm7.ezDzCv6(ul9uLJUM2.f6rOkeW, g91.UgSSdblux, (pm1) m1A8Hm72.AAWjF6fH);
                dd1 dd1Var = dd1.whjgU;
                Graphics_VfGLH9F UgSSdblux2 = ((ud1) dd1Var.f6rOkeW.get()).UgSSdblux(zc1.whjgU.whjgU(((ud1) dd1Var.f6rOkeW.get()).ul9uLJUM(ezDzCv62), null));
                zg1 wG8XtF = ah1.wG8XtF();
                String str2 = (String) UgSSdblux2.AAWjF6fH;
                wG8XtF.whjgU();
                ((ah1) wG8XtF.AAWjF6fH).wDcZsq(str2);
                pm1 pm1Var = (pm1) UgSSdblux2.QVd7WzeM;
                wG8XtF.whjgU();
                ((ah1) wG8XtF.AAWjF6fH).JDp16(pm1Var);
                int udFZ2CUi = EffectDef_sTjtLM2WD.udFZ2CUi((f91) UgSSdblux2.ETXmI);
                wG8XtF.whjgU();
                ((ah1) wG8XtF.AAWjF6fH).lfEweIeJ(udFZ2CUi);
                ah1 ah1Var = (ah1) wG8XtF.ezDzCv6();
                return new vc1(Graphics_VfGLH9F.qLct9R1Ik(ah1Var.nccOKIk2y(), ah1Var.efpUr(), EffectDef_sTjtLM2WD.UhKhm3qDn(ah1Var.rDKpR1()), (g91) m1A8Hm72.ETXmI, num));
            case 10:
                yd1 yd1Var = (yd1) e91Var;
                md1 md1Var8 = xd1.f6rOkeW;
                int i4 = yd1Var.f6rOkeW;
                if (i4 != 32) {
                    Analytics_BvM6dqV.QVd7WzeM("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                UI_SfPYoFu sfPYoFu3 = new UI_SfPYoFu(23, false);
                sfPYoFu3.AAWjF6fH = yd1Var;
                sfPYoFu3.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(i4);
                sfPYoFu3.ETXmI = num;
                return sfPYoFu3.O6GpiiET();
            case 11:
                ee1 ee1Var = (ee1) e91Var;
                md1 md1Var9 = ce1.f6rOkeW;
                UI_SfPYoFu sfPYoFu4 = new UI_SfPYoFu(24, false);
                sfPYoFu4.AAWjF6fH = ee1Var;
                sfPYoFu4.QVd7WzeM = MediaCodec_q20.qLct9R1Ik(ee1Var.f6rOkeW);
                sfPYoFu4.ETXmI = num;
                return sfPYoFu4.v1apS();
            case 12:
                aj1 aj1Var = (aj1) e91Var;
                if (ec1.f6rOkeW() && !ec1.whjgU().booleanValue()) {
                    Analytics_BvM6dqV.QVd7WzeM("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
                    return null;
                }
                ECParameterSpec eCParameterSpec = aj1Var.whjgU.whjgU;
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) gl1.UgSSdblux.f6rOkeW.rj2oTU("EC");
                keyPairGenerator.initialize(eCParameterSpec);
                KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) generateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) generateKeyPair.getPrivate();
                Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(24, false);
                m1A8Hm73.AAWjF6fH = aj1Var;
                m1A8Hm73.ETXmI = num;
                m1A8Hm73.QVd7WzeM = eCPublicKey.getW();
                cj1 u7AVZt5 = m1A8Hm73.u7AVZt5();
                MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(27);
                khwfzl.AAWjF6fH = u7AVZt5;
                khwfzl.QVd7WzeM = new UI_kt(16, eCPrivateKey.getS());
                return khwfzl.u7AVZt5();
            case 13:
                ej1 ej1Var = (ej1) e91Var;
                if (ec1.f6rOkeW()) {
                    Analytics_BvM6dqV.QVd7WzeM("Cannot create a new Ed25519 Key as FIPS mode Net_is enabled.");
                    return null;
                }
                byte[] f6rOkeW = td1.f6rOkeW(32);
                if (f6rOkeW.length == 32) {
                    return fj1.nxY6Wnl(ij1.nxY6Wnl(ej1Var.f6rOkeW, ol1.f6rOkeW(Arrays.copyOf(ModelVideoImportPipeline.tbvUv(ModelVideoImportPipeline.y5Wb1RRUB(f6rOkeW)), 32)), num), new MediaCodec_q20(12, ol1.f6rOkeW(Arrays.copyOf(f6rOkeW, f6rOkeW.length))));
                }
                Analytics_hLre3N.wZgCypW("Given secret seed length Net_is not 32");
                return null;
            case 14:
                pj1 pj1Var = (pj1) e91Var;
                KeyPairGenerator keyPairGenerator2 = (KeyPairGenerator) gl1.UgSSdblux.f6rOkeW.rj2oTU("RSA");
                keyPairGenerator2.initialize(new RSAKeyGenParameterSpec(pj1Var.f6rOkeW, new BigInteger(1, pj1Var.whjgU.toByteArray())));
                KeyPair generateKeyPair2 = keyPairGenerator2.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) generateKeyPair2.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) generateKeyPair2.getPrivate();
                UI_SfPYoFu sfPYoFu5 = new UI_SfPYoFu(25, false);
                sfPYoFu5.AAWjF6fH = pj1Var;
                sfPYoFu5.QVd7WzeM = rSAPublicKey.getModulus();
                sfPYoFu5.ETXmI = num;
                rj1 LjzdkTaiR = sfPYoFu5.LjzdkTaiR();
                Graphics_vIPEtc6 vipetc6 = new Graphics_vIPEtc6(8);
                vipetc6.ADIKda = LjzdkTaiR;
                UI_kt ktVar = new UI_kt(16, rSAPrivateCrtKey.getPrimeP());
                UI_kt ktVar2 = new UI_kt(16, rSAPrivateCrtKey.getPrimeQ());
                vipetc6.QVd7WzeM = ktVar;
                vipetc6.ETXmI = ktVar2;
                vipetc6.AAWjF6fH = new UI_kt(16, rSAPrivateCrtKey.getPrivateExponent());
                UI_kt ktVar3 = new UI_kt(16, rSAPrivateCrtKey.getPrimeExponentP());
                UI_kt ktVar4 = new UI_kt(16, rSAPrivateCrtKey.getPrimeExponentQ());
                vipetc6.yzolvGg = ktVar3;
                vipetc6.LyrUgTu = ktVar4;
                vipetc6.wZgCypW = new UI_kt(16, rSAPrivateCrtKey.getCrtCoefficient());
                return vipetc6.wG8XtF();
            default:
                vj1 vj1Var = (vj1) e91Var;
                KeyPairGenerator keyPairGenerator3 = (KeyPairGenerator) gl1.UgSSdblux.f6rOkeW.rj2oTU("RSA");
                keyPairGenerator3.initialize(new RSAKeyGenParameterSpec(vj1Var.f6rOkeW, new BigInteger(1, vj1Var.whjgU.toByteArray())));
                KeyPair generateKeyPair3 = keyPairGenerator3.generateKeyPair();
                RSAPublicKey rSAPublicKey2 = (RSAPublicKey) generateKeyPair3.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey2 = (RSAPrivateCrtKey) generateKeyPair3.getPrivate();
                Net_M1A8Hm7 m1A8Hm74 = new Net_M1A8Hm7(25, false);
                m1A8Hm74.AAWjF6fH = vj1Var;
                m1A8Hm74.QVd7WzeM = rSAPublicKey2.getModulus();
                m1A8Hm74.ETXmI = num;
                xj1 nccOKIk2y = m1A8Hm74.nccOKIk2y();
                Ads_VXsn68o vXsn68o = new Ads_VXsn68o();
                vXsn68o.ADIKda = nccOKIk2y;
                UI_kt ktVar5 = new UI_kt(16, rSAPrivateCrtKey2.getPrimeP());
                UI_kt ktVar6 = new UI_kt(16, rSAPrivateCrtKey2.getPrimeQ());
                vXsn68o.QVd7WzeM = ktVar5;
                vXsn68o.ETXmI = ktVar6;
                vXsn68o.AAWjF6fH = new UI_kt(16, rSAPrivateCrtKey2.getPrivateExponent());
                UI_kt ktVar7 = new UI_kt(16, rSAPrivateCrtKey2.getPrimeExponentP());
                UI_kt ktVar8 = new UI_kt(16, rSAPrivateCrtKey2.getPrimeExponentQ());
                vXsn68o.yzolvGg = ktVar7;
                vXsn68o.LyrUgTu = ktVar8;
                vXsn68o.wZgCypW = new UI_kt(16, rSAPrivateCrtKey2.getCrtCoefficient());
                return vXsn68o.AAWjF6fH();
        }
    }
}
