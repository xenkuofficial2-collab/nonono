package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;

/* loaded from: classes2.dex */
public final /* synthetic */ class xa1 implements id1, rc1, od1, pc1, gd1, il1, ga0 {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ xa1 AAWjF6fH = new xa1(0);
    public static final /* synthetic */ xa1 QVd7WzeM = new xa1(1);
    public static final /* synthetic */ xa1 ETXmI = new xa1(2);
    public static final /* synthetic */ xa1 yzolvGg = new xa1(3);
    public static final /* synthetic */ xa1 LyrUgTu = new xa1(4);
    public static final /* synthetic */ xa1 wZgCypW = new xa1(5);
    public static final /* synthetic */ xa1 K9OlLG = new xa1(6);
    public static final /* synthetic */ xa1 VqSO4Lt = new xa1(7);
    public static final /* synthetic */ xa1 qLct9R1Ik = new xa1(8);
    public static final /* synthetic */ xa1 rj2oTU = new xa1(9);
    public static final /* synthetic */ xa1 rGxYDgGQl = new xa1(10);
    public static final /* synthetic */ xa1 O6GpiiET = new xa1(11);
    public static final /* synthetic */ xa1 v1apS = new xa1(12);
    public static final /* synthetic */ xa1 LjzdkTaiR = new xa1(13);
    public static final /* synthetic */ xa1 kYyJL6z = new xa1(14);
    public static final /* synthetic */ xa1 u7AVZt5 = new xa1(15);
    public static final /* synthetic */ xa1 nccOKIk2y = new xa1(16);
    public static final /* synthetic */ xa1 efpUr = new xa1(17);
    public static final /* synthetic */ xa1 wG8XtF = new xa1(18);
    public static final /* synthetic */ xa1 YjE2wtb2 = new xa1(19);
    public static final /* synthetic */ xa1 wDcZsq = new xa1(20);

    public /* synthetic */ xa1(int i, int i2) {
        this.ADIKda = 24;
    }

    @Override // defpackage.rc1
    public Graphics_VfGLH9F UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        g91 g91Var;
        switch (this.ADIKda) {
            case 1:
                r91 r91Var = (r91) l2rF0s4;
                hd1 hd1Var = jb1.f6rOkeW;
                af1 wDcZsq2 = bf1.wDcZsq();
                ef1 YjE2wtb22 = ff1.YjE2wtb2();
                if1 efpUr2 = jf1.efpUr();
                int i = r91Var.yzolvGg.ezDzCv6;
                efpUr2.whjgU();
                ((jf1) efpUr2.AAWjF6fH).YjE2wtb2(i);
                jf1 jf1Var = (jf1) efpUr2.ezDzCv6();
                YjE2wtb22.whjgU();
                ((ff1) YjE2wtb22.AAWjF6fH).JDp16(jf1Var);
                byte[] whjgU = ((ol1) r91Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr3 = pm1.efpUr(whjgU, 0, whjgU.length);
                YjE2wtb22.whjgU();
                ((ff1) YjE2wtb22.AAWjF6fH).rDKpR1(efpUr3);
                ff1 ff1Var = (ff1) YjE2wtb22.ezDzCv6();
                wDcZsq2.whjgU();
                ((bf1) wDcZsq2.AAWjF6fH).JDp16(ff1Var);
                rg1 wDcZsq3 = ug1.wDcZsq();
                y91 y91Var = r91Var.yzolvGg;
                yg1 ul9uLJUM = jb1.ul9uLJUM(y91Var);
                wDcZsq3.whjgU();
                ((ug1) wDcZsq3.AAWjF6fH).rDKpR1(ul9uLJUM);
                byte[] whjgU2 = ((ol1) r91Var.wZgCypW.AAWjF6fH).whjgU();
                nm1 efpUr4 = pm1.efpUr(whjgU2, 0, whjgU2.length);
                wDcZsq3.whjgU();
                ((ug1) wDcZsq3.AAWjF6fH).lfEweIeJ(efpUr4);
                ug1 ug1Var = (ug1) wDcZsq3.ezDzCv6();
                wDcZsq2.whjgU();
                ((bf1) wDcZsq2.AAWjF6fH).rDKpR1(ug1Var);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((bf1) wDcZsq2.ezDzCv6()).f6rOkeW(), f91.ETXmI, jb1.f6rOkeW(y91Var.l844Z), r91Var.VqSO4Lt);
            case 2:
                z91 z91Var = (z91) l2rF0s4;
                hd1 hd1Var2 = kb1.f6rOkeW;
                kf1 wDcZsq4 = lf1.wDcZsq();
                ca1 ca1Var = z91Var.yzolvGg;
                of1 efpUr5 = pf1.efpUr();
                int i2 = ca1Var.whjgU;
                efpUr5.whjgU();
                ((pf1) efpUr5.AAWjF6fH).YjE2wtb2(i2);
                pf1 pf1Var = (pf1) efpUr5.ezDzCv6();
                wDcZsq4.whjgU();
                ((lf1) wDcZsq4.AAWjF6fH).JDp16(pf1Var);
                byte[] whjgU3 = ((ol1) z91Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr6 = pm1.efpUr(whjgU3, 0, whjgU3.length);
                wDcZsq4.whjgU();
                ((lf1) wDcZsq4.AAWjF6fH).rDKpR1(efpUr6);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.AesEaxKey", ((lf1) wDcZsq4.ezDzCv6()).f6rOkeW(), f91.ETXmI, kb1.f6rOkeW(z91Var.yzolvGg.ezDzCv6), z91Var.K9OlLG);
            case 3:
                da1 da1Var = (da1) l2rF0s4;
                hd1 hd1Var3 = mb1.f6rOkeW;
                qf1 YjE2wtb23 = rf1.YjE2wtb2();
                byte[] whjgU4 = ((ol1) da1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr7 = pm1.efpUr(whjgU4, 0, whjgU4.length);
                YjE2wtb23.whjgU();
                ((rf1) YjE2wtb23.AAWjF6fH).wDcZsq(efpUr7);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.AesGcmKey", ((rf1) YjE2wtb23.ezDzCv6()).f6rOkeW(), f91.ETXmI, mb1.f6rOkeW(da1Var.yzolvGg.whjgU), da1Var.K9OlLG);
            case 4:
                ha1 ha1Var = (ha1) l2rF0s4;
                hd1 hd1Var4 = pb1.f6rOkeW;
                wf1 YjE2wtb24 = xf1.YjE2wtb2();
                byte[] whjgU5 = ((ol1) ha1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr8 = pm1.efpUr(whjgU5, 0, whjgU5.length);
                YjE2wtb24.whjgU();
                ((xf1) YjE2wtb24.AAWjF6fH).wDcZsq(efpUr8);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((xf1) YjE2wtb24.ezDzCv6()).f6rOkeW(), f91.ETXmI, pb1.f6rOkeW(ha1Var.yzolvGg.whjgU), ha1Var.K9OlLG);
            case 5:
                ma1 ma1Var = (ma1) l2rF0s4;
                hd1 hd1Var5 = rb1.f6rOkeW;
                ag1 YjE2wtb25 = bg1.YjE2wtb2();
                byte[] whjgU6 = ((ol1) ma1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr9 = pm1.efpUr(whjgU6, 0, whjgU6.length);
                YjE2wtb25.whjgU();
                ((bg1) YjE2wtb25.AAWjF6fH).wDcZsq(efpUr9);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((bg1) YjE2wtb25.ezDzCv6()).f6rOkeW(), f91.ETXmI, rb1.f6rOkeW(ma1Var.yzolvGg.f6rOkeW), ma1Var.K9OlLG);
            case 6:
                ab1 ab1Var = (ab1) l2rF0s4;
                hd1 hd1Var6 = zb1.f6rOkeW;
                oi1 wDcZsq5 = pi1.wDcZsq();
                byte[] whjgU7 = ((ol1) ab1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr10 = pm1.efpUr(whjgU7, 0, whjgU7.length);
                wDcZsq5.whjgU();
                ((pi1) wDcZsq5.AAWjF6fH).rDKpR1(efpUr10);
                si1 efpUr11 = vi1.efpUr();
                db1 db1Var = ab1Var.yzolvGg;
                int i3 = db1Var.whjgU;
                efpUr11.whjgU();
                ((vi1) efpUr11.AAWjF6fH).YjE2wtb2(i3);
                vi1 vi1Var = (vi1) efpUr11.ezDzCv6();
                wDcZsq5.whjgU();
                ((pi1) wDcZsq5.AAWjF6fH).JDp16(vi1Var);
                nm1 f6rOkeW = ((pi1) wDcZsq5.ezDzCv6()).f6rOkeW();
                f91 f91Var = f91.ETXmI;
                x91 x91Var = db1Var.f6rOkeW;
                if (x91Var == x91.LyrUgTu) {
                    g91Var = g91.ul9uLJUM;
                } else {
                    if (x91Var != x91.wZgCypW) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(x91Var.AAWjF6fH));
                    }
                    g91Var = g91.UgSSdblux;
                }
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.XAesGcmKey", f6rOkeW, f91Var, g91Var, ab1Var.K9OlLG);
            case 7:
                eb1 eb1Var = (eb1) l2rF0s4;
                hd1 hd1Var7 = bc1.f6rOkeW;
                wi1 YjE2wtb26 = xi1.YjE2wtb2();
                byte[] whjgU8 = ((ol1) eb1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr12 = pm1.efpUr(whjgU8, 0, whjgU8.length);
                YjE2wtb26.whjgU();
                ((xi1) YjE2wtb26.AAWjF6fH).wDcZsq(efpUr12);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((xi1) YjE2wtb26.ezDzCv6()).f6rOkeW(), f91.ETXmI, bc1.f6rOkeW(eb1Var.yzolvGg.f6rOkeW), eb1Var.K9OlLG);
            case 8:
                Graphics_VfGLH9F vfGLH9F = ((vc1) l2rF0s4).yzolvGg;
                Object obj = vfGLH9F.ETXmI;
                return vfGLH9F;
            case 9:
            default:
                be1 be1Var = (be1) l2rF0s4;
                Analytics_xm xmVar = me1.f6rOkeW;
                rg1 wDcZsq6 = ug1.wDcZsq();
                ee1 ee1Var = be1Var.yzolvGg;
                xg1 wG8XtF2 = yg1.wG8XtF();
                int i4 = ee1Var.whjgU;
                wG8XtF2.whjgU();
                ((yg1) wG8XtF2.AAWjF6fH).JDp16(i4);
                qg1 qg1Var = (qg1) me1.f6rOkeW.K9OlLG(ee1Var.ul9uLJUM);
                wG8XtF2.whjgU();
                ((yg1) wG8XtF2.AAWjF6fH).wDcZsq(qg1Var);
                yg1 yg1Var = (yg1) wG8XtF2.ezDzCv6();
                wDcZsq6.whjgU();
                ((ug1) wDcZsq6.AAWjF6fH).rDKpR1(yg1Var);
                byte[] whjgU9 = ((ol1) be1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr13 = pm1.efpUr(whjgU9, 0, whjgU9.length);
                wDcZsq6.whjgU();
                ((ug1) wDcZsq6.AAWjF6fH).lfEweIeJ(efpUr13);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.HmacKey", ((ug1) wDcZsq6.ezDzCv6()).f6rOkeW(), f91.ETXmI, me1.f6rOkeW(be1Var.yzolvGg.ezDzCv6), be1Var.K9OlLG);
            case 10:
                wd1 wd1Var = (wd1) l2rF0s4;
                hd1 hd1Var8 = ke1.f6rOkeW;
                ue1 wDcZsq7 = ve1.wDcZsq();
                yd1 yd1Var = wd1Var.yzolvGg;
                ye1 efpUr14 = ze1.efpUr();
                int i5 = yd1Var.whjgU;
                efpUr14.whjgU();
                ((ze1) efpUr14.AAWjF6fH).YjE2wtb2(i5);
                ze1 ze1Var = (ze1) efpUr14.ezDzCv6();
                wDcZsq7.whjgU();
                ((ve1) wDcZsq7.AAWjF6fH).rDKpR1(ze1Var);
                byte[] whjgU10 = ((ol1) wd1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr15 = pm1.efpUr(whjgU10, 0, whjgU10.length);
                wDcZsq7.whjgU();
                ((ve1) wDcZsq7.AAWjF6fH).JDp16(efpUr15);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.AesCmacKey", ((ve1) wDcZsq7.ezDzCv6()).f6rOkeW(), f91.ETXmI, ke1.f6rOkeW(wd1Var.yzolvGg.ezDzCv6), wd1Var.K9OlLG);
        }
    }

    @Override // defpackage.pc1
    public EffectDef_L2rF0s4 ezDzCv6(Graphics_VfGLH9F vfGLH9F) {
        int i = 25;
        boolean Ads_z = false;
        switch (this.ADIKda) {
            case 15:
                hd1 hd1Var = jk1.f6rOkeW;
                String str = (String) vfGLH9F.AAWjF6fH;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    kg1 wDcZsq2 = kg1.wDcZsq(pm1Var, xm1.whjgU);
                    if (wDcZsq2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(23);
                    bwRocq.QVd7WzeM = jk1.whjgU(wDcZsq2.efpUr().nccOKIk2y());
                    bwRocq.ADIKda = jk1.pCMOplmOO(wDcZsq2.efpUr().JDp16());
                    bwRocq.AAWjF6fH = jk1.HFMOOd6dn(wDcZsq2.efpUr().wDcZsq());
                    bwRocq.ETXmI = jk1.ezDzCv6((g91) vfGLH9F.yzolvGg);
                    aj1 v1apS2 = bwRocq.v1apS();
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(24, Ads_z);
                    m1A8Hm7.AAWjF6fH = v1apS2;
                    m1A8Hm7.QVd7WzeM = new ECPoint(new BigInteger(1, wDcZsq2.wG8XtF().l844Z()), new BigInteger(1, wDcZsq2.YjE2wtb2().l844Z()));
                    m1A8Hm7.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return m1A8Hm7.u7AVZt5();
                } catch (IllegalArgumentException | pn1 unused) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing EcdsaPublicKey failed");
                    return null;
                }
            case 16:
            default:
                hd1 hd1Var2 = tk1.f6rOkeW;
                String str2 = (String) vfGLH9F.AAWjF6fH;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i3 = jm1.f6rOkeW;
                    li1 j8bBm6Bc = li1.j8bBm6Bc(pm1Var2, xm1.whjgU);
                    if (j8bBm6Bc.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ni1 efpUr2 = j8bBm6Bc.efpUr();
                    if (efpUr2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger = new BigInteger(1, efpUr2.wG8XtF().l844Z());
                    int bitLength = bigInteger.bitLength();
                    BigInteger bigInteger2 = new BigInteger(1, efpUr2.YjE2wtb2().l844Z());
                    BigInteger bigInteger3 = vj1.HFMOOd6dn;
                    tj1 tj1Var = new tj1();
                    Analytics_xm xmVar = tk1.HFMOOd6dn;
                    tj1Var.ezDzCv6 = (uj1) xmVar.v1apS(efpUr2.efpUr().nccOKIk2y());
                    tj1Var.ul9uLJUM = (uj1) xmVar.v1apS(efpUr2.efpUr().efpUr());
                    tj1Var.whjgU = bigInteger2;
                    tj1Var.f6rOkeW(bitLength);
                    tj1Var.whjgU(efpUr2.efpUr().wG8XtF());
                    tj1Var.UgSSdblux = tk1.whjgU((g91) vfGLH9F.yzolvGg);
                    vj1 ezDzCv6 = tj1Var.ezDzCv6();
                    Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(i, Ads_z);
                    m1A8Hm72.AAWjF6fH = ezDzCv6;
                    m1A8Hm72.QVd7WzeM = bigInteger;
                    m1A8Hm72.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    xj1 nccOKIk2y2 = m1A8Hm72.nccOKIk2y();
                    Ads_VXsn68o vXsn68o = new Ads_VXsn68o();
                    vXsn68o.ADIKda = nccOKIk2y2;
                    UI_kt l844Z = tk1.l844Z(j8bBm6Bc.YjE2wtb2());
                    UI_kt l844Z2 = tk1.l844Z(j8bBm6Bc.wDcZsq());
                    vXsn68o.QVd7WzeM = l844Z;
                    vXsn68o.ETXmI = l844Z2;
                    vXsn68o.AAWjF6fH = tk1.l844Z(j8bBm6Bc.wG8XtF());
                    UI_kt l844Z3 = tk1.l844Z(j8bBm6Bc.JDp16());
                    UI_kt l844Z4 = tk1.l844Z(j8bBm6Bc.rDKpR1());
                    vXsn68o.yzolvGg = l844Z3;
                    vXsn68o.LyrUgTu = l844Z4;
                    vXsn68o.wZgCypW = tk1.l844Z(j8bBm6Bc.lfEweIeJ());
                    return vXsn68o.AAWjF6fH();
                } catch (IllegalArgumentException | pn1 unused2) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing RsaSsaPssPrivateKey failed");
                    return null;
                }
            case 17:
                hd1 hd1Var3 = lk1.f6rOkeW;
                String str3 = (String) vfGLH9F.AAWjF6fH;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str3)));
                    return null;
                }
                try {
                    pm1 pm1Var3 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var3 = xm1.f6rOkeW;
                    int i4 = jm1.f6rOkeW;
                    ng1 YjE2wtb22 = ng1.YjE2wtb2(pm1Var3, xm1.whjgU);
                    if (YjE2wtb22.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    pg1 wG8XtF2 = YjE2wtb22.wG8XtF();
                    if (wG8XtF2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    return fj1.nxY6Wnl(ij1.nxY6Wnl(lk1.whjgU((g91) vfGLH9F.yzolvGg), ol1.f6rOkeW(wG8XtF2.efpUr().l844Z()), (Integer) vfGLH9F.LyrUgTu), new MediaCodec_q20(12, ol1.f6rOkeW(YjE2wtb22.efpUr().l844Z())));
                } catch (pn1 unused3) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing Ed25519PrivateKey failed");
                    return null;
                }
            case 18:
                hd1 hd1Var4 = qk1.f6rOkeW;
                String str4 = (String) vfGLH9F.AAWjF6fH;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str4)));
                    return null;
                }
                try {
                    pm1 pm1Var4 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var4 = xm1.f6rOkeW;
                    int i5 = jm1.f6rOkeW;
                    fi1 wDcZsq3 = fi1.wDcZsq(pm1Var4, xm1.whjgU);
                    if (wDcZsq3.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger4 = new BigInteger(1, wDcZsq3.wG8XtF().l844Z());
                    int bitLength2 = bigInteger4.bitLength();
                    BigInteger bigInteger5 = pj1.l844Z;
                    nj1 nj1Var = new nj1();
                    nj1Var.ezDzCv6 = (oj1) qk1.HFMOOd6dn.v1apS(wDcZsq3.efpUr().nccOKIk2y());
                    nj1Var.whjgU = new BigInteger(1, wDcZsq3.YjE2wtb2().l844Z());
                    nj1Var.f6rOkeW(bitLength2);
                    nj1Var.ul9uLJUM = qk1.whjgU((g91) vfGLH9F.yzolvGg);
                    pj1 whjgU = nj1Var.whjgU();
                    UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(i, Ads_z);
                    sfPYoFu.AAWjF6fH = whjgU;
                    sfPYoFu.QVd7WzeM = bigInteger4;
                    sfPYoFu.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return sfPYoFu.LjzdkTaiR();
                } catch (IllegalArgumentException | pn1 unused4) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing RsaSsaPkcs1PublicKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.id1
    public Net_M1A8Hm7 l844Z(e91 e91Var) {
        g91 g91Var;
        va1 va1Var = (va1) e91Var;
        hd1 hd1Var = ya1.f6rOkeW;
        w91 w91Var = va1Var.f6rOkeW;
        if (w91.K9OlLG == w91Var) {
            g91Var = g91.ul9uLJUM;
        } else {
            if (w91.VqSO4Lt != w91Var) {
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(w91Var)));
            }
            g91Var = g91.UgSSdblux;
        }
        return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", g91Var, ya1.f6rOkeW(va1Var).f6rOkeW());
    }

    @Override // defpackage.gd1
    public e91 ul9uLJUM(Net_M1A8Hm7 m1A8Hm7) {
        switch (this.ADIKda) {
            case 16:
                hd1 hd1Var = lk1.f6rOkeW;
                String str = (String) m1A8Hm7.QVd7WzeM;
                if (!str.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i = jm1.f6rOkeW;
                    if (lg1.efpUr(pm1Var, xm1.whjgU).nccOKIk2y() == 0) {
                        return new ej1(lk1.whjgU((g91) m1A8Hm7.ETXmI));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (pn1 e) {
                    throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e);
                }
            default:
                hd1 hd1Var2 = tk1.f6rOkeW;
                String str2 = (String) m1A8Hm7.QVd7WzeM;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    hi1 YjE2wtb22 = hi1.YjE2wtb2(pm1Var2, xm1.whjgU);
                    BigInteger bigInteger = vj1.HFMOOd6dn;
                    tj1 tj1Var = new tj1();
                    Analytics_xm xmVar = tk1.HFMOOd6dn;
                    tj1Var.ezDzCv6 = (uj1) xmVar.v1apS(YjE2wtb22.nccOKIk2y().nccOKIk2y());
                    tj1Var.ul9uLJUM = (uj1) xmVar.v1apS(YjE2wtb22.nccOKIk2y().efpUr());
                    tj1Var.whjgU = new BigInteger(1, YjE2wtb22.wG8XtF().l844Z());
                    tj1Var.f6rOkeW(YjE2wtb22.efpUr());
                    tj1Var.whjgU(YjE2wtb22.nccOKIk2y().wG8XtF());
                    tj1Var.UgSSdblux = tk1.whjgU((g91) m1A8Hm7.ETXmI);
                    return tj1Var.ezDzCv6();
                } catch (pn1 e2) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e2);
                }
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 23:
                ((w3) obj).nccOKIk2y();
                break;
            case 24:
                int i = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).u7AVZt5();
                break;
            case 25:
                int i2 = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).UgSSdblux();
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.il1
    public /* bridge */ /* synthetic */ Object whjgU(String str, Provider provider) {
        switch (this.ADIKda) {
            case 21:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    public /* synthetic */ xa1(int i) {
        this.ADIKda = i;
    }

    public /* synthetic */ xa1(ufeb9o ufeb9oVar, int i) {
        this.ADIKda = 25;
    }

    public /* synthetic */ xa1(boolean Ads_z) {
        this.ADIKda = 23;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        KeyFactory keyFactory;
        switch (this.ADIKda) {
            case 9:
                le1 le1Var = new le1();
                if (PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
                    return le1Var;
                }
                Analytics_BvM6dqV.QVd7WzeM("Can not use HMAC in FIPS-mode, as BoringCrypto module Net_is not available.");
                return null;
            case 10:
            case 11:
            default:
                wj1 wj1Var = (wj1) l2rF0s4;
                try {
                    return mk1.whjgU(wj1Var);
                } catch (NoSuchProviderException unused) {
                    KeyFactory keyFactory2 = (KeyFactory) gl1.HFMOOd6dn.f6rOkeW.rj2oTU("RSA");
                    xj1 xj1Var = wj1Var.yzolvGg;
                    xj1 xj1Var2 = wj1Var.yzolvGg;
                    BigInteger bigInteger = xj1Var.LyrUgTu;
                    vj1 vj1Var = xj1Var2.yzolvGg;
                    vj1 vj1Var2 = xj1Var2.yzolvGg;
                    RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory2.generatePrivate(new RSAPrivateCrtKeySpec(bigInteger, vj1Var.whjgU, (BigInteger) wj1Var.LyrUgTu.AAWjF6fH, (BigInteger) wj1Var.wZgCypW.AAWjF6fH, (BigInteger) wj1Var.K9OlLG.AAWjF6fH, (BigInteger) wj1Var.VqSO4Lt.AAWjF6fH, (BigInteger) wj1Var.qLct9R1Ik.AAWjF6fH, (BigInteger) wj1Var.rj2oTU.AAWjF6fH));
                    Analytics_xm xmVar = nl1.f6rOkeW;
                    jl1 jl1Var = (jl1) xmVar.K9OlLG(vj1Var2.ul9uLJUM);
                    jl1 jl1Var2 = (jl1) xmVar.K9OlLG(vj1Var2.l844Z);
                    xj1Var2.wZgCypW.whjgU();
                    mk1 mk1Var = new mk1();
                    if (!ec1.f6rOkeW()) {
                        EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
                        if (jl1Var.equals(jl1Var2)) {
                            EffectDef_b7ZaW2Sr.rj2oTU(rSAPrivateCrtKey.getModulus().bitLength());
                            EffectDef_b7ZaW2Sr.O6GpiiET(rSAPrivateCrtKey.getPublicExponent());
                            return mk1Var;
                        }
                        Analytics_BvM6dqV.QVd7WzeM("sigHash and mgf1Hash must be the same");
                        return null;
                    }
                    Analytics_BvM6dqV.QVd7WzeM("Can not use RSA PSS in FIPS-mode, as BoringCrypto module Net_is not available.");
                    return null;
                }
            case 12:
                bj1 bj1Var = (bj1) l2rF0s4;
                Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
                jl1 jl1Var3 = (jl1) kk1.ADIKda.K9OlLG(bj1Var.yzolvGg.yzolvGg.ezDzCv6);
                Analytics_xm xmVar2 = kk1.AAWjF6fH;
                cj1 cj1Var = bj1Var.yzolvGg;
                ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec((BigInteger) bj1Var.LyrUgTu.AAWjF6fH, EffectDef_SzY3wFc.BeCsUfuE((cl1) kk1.QVd7WzeM.K9OlLG(cj1Var.yzolvGg.whjgU)));
                if (A05T2PMh != null) {
                    keyFactory = KeyFactory.getInstance("EC", A05T2PMh);
                } else {
                    keyFactory = (KeyFactory) gl1.HFMOOd6dn.f6rOkeW.rj2oTU("EC");
                }
                cj1Var.wZgCypW.whjgU();
                mk1 mk1Var2 = new mk1();
                if (PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
                    EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var3);
                    jl1Var3.toString().concat("withECDSA");
                    return mk1Var2;
                }
                Analytics_BvM6dqV.QVd7WzeM("Can not use ECDSA in FIPS-mode, as BoringCrypto Net_is not available.");
                return null;
            case 13:
                Graphics_VfGLH9F vfGLH9F = ((vc1) l2rF0s4).yzolvGg;
                Object obj = vfGLH9F.ETXmI;
                EffectDef_sTjtLM2WD.jFnKp((g91) vfGLH9F.yzolvGg, (Integer) vfGLH9F.LyrUgTu).whjgU();
                return new mk1();
        }
    }
}
