package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.RSAPublicKeySpec;

/* loaded from: classes2.dex */
public final /* synthetic */ class bb1 implements od1, pc1, id1, rc1, il1, ga0, qa0 {
    public static final /* synthetic */ bb1 AAWjF6fH;
    public static final /* synthetic */ bb1 ETXmI;
    public static final /* synthetic */ bb1 JDp16;
    public static final /* synthetic */ bb1 K9OlLG;
    public static final /* synthetic */ bb1 LjzdkTaiR;
    public static final /* synthetic */ bb1 LyrUgTu;
    public static final /* synthetic */ bb1 O6GpiiET;
    public static final /* synthetic */ bb1 QVd7WzeM;
    public static final /* synthetic */ bb1 VqSO4Lt;
    public static final /* synthetic */ bb1 YjE2wtb2;
    public static final /* synthetic */ bb1 efpUr;
    public static final /* synthetic */ bb1 kYyJL6z;
    public static final /* synthetic */ bb1 nccOKIk2y;
    public static final /* synthetic */ bb1 qLct9R1Ik;
    public static final /* synthetic */ bb1 rGxYDgGQl;
    public static final /* synthetic */ bb1 rj2oTU;
    public static final /* synthetic */ bb1 u7AVZt5;
    public static final /* synthetic */ bb1 v1apS;
    public static final /* synthetic */ bb1 wDcZsq;
    public static final /* synthetic */ bb1 wG8XtF;
    public static final /* synthetic */ bb1 wZgCypW;
    public static final /* synthetic */ bb1 yzolvGg;
    public final /* synthetic */ int ADIKda;

    static {
        byte Ads_b = 0;
        AAWjF6fH = new bb1(0, Ads_b);
        QVd7WzeM = new bb1(1, Ads_b);
        ETXmI = new bb1(2, Ads_b);
        yzolvGg = new bb1(3, Ads_b);
        LyrUgTu = new bb1(4, Ads_b);
        wZgCypW = new bb1(5, Ads_b);
        K9OlLG = new bb1(6, Ads_b);
        VqSO4Lt = new bb1(7, Ads_b);
        qLct9R1Ik = new bb1(8, Ads_b);
        rj2oTU = new bb1(9, Ads_b);
        rGxYDgGQl = new bb1(10, Ads_b);
        O6GpiiET = new bb1(11, Ads_b);
        v1apS = new bb1(12, Ads_b);
        LjzdkTaiR = new bb1(13, Ads_b);
        kYyJL6z = new bb1(14, Ads_b);
        u7AVZt5 = new bb1(15, Ads_b);
        nccOKIk2y = new bb1(16, Ads_b);
        efpUr = new bb1(17, Ads_b);
        wG8XtF = new bb1(18, Ads_b);
        YjE2wtb2 = new bb1(19, Ads_b);
        wDcZsq = new bb1(20, Ads_b);
        JDp16 = new bb1(23, Ads_b);
    }

    public /* synthetic */ bb1(int i) {
        this.ADIKda = 24;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Graphics_VfGLH9F UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 15:
                bj1 bj1Var = (bj1) l2rF0s4;
                hd1 hd1Var = jk1.f6rOkeW;
                int ul9uLJUM = jk1.ul9uLJUM(bj1Var.yzolvGg.yzolvGg.whjgU);
                hg1 wDcZsq2 = ig1.wDcZsq();
                cj1 cj1Var = bj1Var.yzolvGg;
                kg1 UgSSdblux = jk1.UgSSdblux(cj1Var);
                wDcZsq2.whjgU();
                ((ig1) wDcZsq2.AAWjF6fH).JDp16(UgSSdblux);
                byte[] O6GpiiET2 = PoseTrack_uoUWWh.O6GpiiET((BigInteger) bj1Var.LyrUgTu.AAWjF6fH, ul9uLJUM);
                nm1 nm1Var = pm1.AAWjF6fH;
                nm1 efpUr2 = pm1.efpUr(O6GpiiET2, 0, O6GpiiET2.length);
                wDcZsq2.whjgU();
                ((ig1) wDcZsq2.AAWjF6fH).rDKpR1(efpUr2);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((ig1) wDcZsq2.ezDzCv6()).f6rOkeW(), f91.yzolvGg, jk1.f6rOkeW(cj1Var.yzolvGg.ul9uLJUM), cj1Var.K9OlLG);
            case 16:
                ij1 ij1Var = (ij1) l2rF0s4;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", lk1.ezDzCv6(ij1Var).f6rOkeW(), f91.LyrUgTu, lk1.f6rOkeW(ij1Var.yzolvGg.f6rOkeW), ij1Var.K9OlLG);
            case 17:
            default:
                xj1 xj1Var = (xj1) l2rF0s4;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", tk1.ul9uLJUM(xj1Var).f6rOkeW(), f91.LyrUgTu, tk1.f6rOkeW(xj1Var.yzolvGg.ezDzCv6), xj1Var.K9OlLG);
            case 18:
                qj1 qj1Var = (qj1) l2rF0s4;
                hd1 hd1Var2 = qk1.f6rOkeW;
                ci1 Nz1TwXGk = di1.Nz1TwXGk();
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).IexGxNR(0);
                fi1 ezDzCv6 = qk1.ezDzCv6(qj1Var.yzolvGg);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).BeCsUfuE(ezDzCv6);
                byte[] rj2oTU2 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.LyrUgTu.AAWjF6fH);
                nm1 nm1Var2 = pm1.AAWjF6fH;
                nm1 efpUr3 = pm1.efpUr(rj2oTU2, 0, rj2oTU2.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).jFnKp(efpUr3);
                byte[] rj2oTU3 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.wZgCypW.AAWjF6fH);
                nm1 efpUr4 = pm1.efpUr(rj2oTU3, 0, rj2oTU3.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).HyZdy(efpUr4);
                byte[] rj2oTU4 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.K9OlLG.AAWjF6fH);
                nm1 efpUr5 = pm1.efpUr(rj2oTU4, 0, rj2oTU4.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).DeqBrqJkz(efpUr5);
                byte[] rj2oTU5 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.VqSO4Lt.AAWjF6fH);
                nm1 efpUr6 = pm1.efpUr(rj2oTU5, 0, rj2oTU5.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).nxY6Wnl(efpUr6);
                byte[] rj2oTU6 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.qLct9R1Ik.AAWjF6fH);
                nm1 efpUr7 = pm1.efpUr(rj2oTU6, 0, rj2oTU6.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).vnhhF08tq(efpUr7);
                byte[] rj2oTU7 = PoseTrack_uoUWWh.rj2oTU((BigInteger) qj1Var.rj2oTU.AAWjF6fH);
                nm1 efpUr8 = pm1.efpUr(rj2oTU7, 0, rj2oTU7.length);
                Nz1TwXGk.whjgU();
                ((di1) Nz1TwXGk.AAWjF6fH).udFZ2CUi(efpUr8);
                nm1 f6rOkeW = ((di1) Nz1TwXGk.ezDzCv6()).f6rOkeW();
                f91 f91Var = f91.yzolvGg;
                rj1 rj1Var = qj1Var.yzolvGg;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", f6rOkeW, f91Var, qk1.f6rOkeW(rj1Var.yzolvGg.ezDzCv6), rj1Var.K9OlLG);
        }
    }

    @Override // defpackage.pc1
    public EffectDef_L2rF0s4 ezDzCv6(Graphics_VfGLH9F vfGLH9F) {
        x91 x91Var;
        int i = 21;
        int i2 = 22;
        int i3 = 23;
        boolean Ads_z = false;
        int i4 = 12;
        switch (this.ADIKda) {
            case 1:
                hd1 hd1Var = jb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i5 = jm1.f6rOkeW;
                    bf1 YjE2wtb22 = bf1.YjE2wtb2(pm1Var, xm1.whjgU);
                    if (YjE2wtb22.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (YjE2wtb22.efpUr().nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (YjE2wtb22.wG8XtF().nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ(7);
                    oJUnVTXYQ.QVd7WzeM(YjE2wtb22.efpUr().wG8XtF().yzolvGg());
                    oJUnVTXYQ.wZgCypW(YjE2wtb22.wG8XtF().wG8XtF().yzolvGg());
                    oJUnVTXYQ.qLct9R1Ik(YjE2wtb22.efpUr().efpUr().nccOKIk2y());
                    oJUnVTXYQ.rj2oTU(YjE2wtb22.wG8XtF().efpUr().efpUr());
                    oJUnVTXYQ.yzolvGg = jb1.ezDzCv6(YjE2wtb22.wG8XtF().efpUr().nccOKIk2y());
                    oJUnVTXYQ.LyrUgTu = jb1.whjgU((g91) vfGLH9F.yzolvGg);
                    y91 O6GpiiET2 = oJUnVTXYQ.O6GpiiET();
                    Graphics_hp hpVar = new Graphics_hp(21);
                    hpVar.AAWjF6fH = O6GpiiET2;
                    hpVar.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb22.efpUr().wG8XtF().l844Z()));
                    hpVar.ETXmI = new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb22.wG8XtF().wG8XtF().l844Z()));
                    hpVar.yzolvGg = (Integer) vfGLH9F.LyrUgTu;
                    return hpVar.K9OlLG();
                } catch (pn1 unused) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing AesCtrHmacAeadKey failed");
                    return null;
                }
            case 2:
                hd1 hd1Var2 = kb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i6 = jm1.f6rOkeW;
                    lf1 YjE2wtb23 = lf1.YjE2wtb2(pm1Var2, xm1.whjgU);
                    if (YjE2wtb23.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(22);
                    ktuo5n5xh.UgSSdblux(YjE2wtb23.wG8XtF().yzolvGg());
                    ktuo5n5xh.ADIKda(YjE2wtb23.efpUr().nccOKIk2y());
                    ktuo5n5xh.yzolvGg();
                    ktuo5n5xh.yzolvGg = kb1.whjgU((g91) vfGLH9F.yzolvGg);
                    ca1 qLct9R1Ik2 = ktuo5n5xh.qLct9R1Ik();
                    UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(i, Ads_z);
                    sfPYoFu.AAWjF6fH = qLct9R1Ik2;
                    sfPYoFu.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb23.wG8XtF().l844Z()));
                    sfPYoFu.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return sfPYoFu.rj2oTU();
                } catch (pn1 unused2) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing AesEaxKey failed");
                    return null;
                }
            case 3:
                hd1 hd1Var3 = mb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var3 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var3 = xm1.f6rOkeW;
                    int i7 = jm1.f6rOkeW;
                    rf1 wG8XtF2 = rf1.wG8XtF(pm1Var3, xm1.whjgU);
                    if (wG8XtF2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(22);
                    bwRocq.wZgCypW(wG8XtF2.efpUr().yzolvGg());
                    bwRocq.qLct9R1Ik();
                    bwRocq.rj2oTU();
                    bwRocq.ETXmI = mb1.whjgU((g91) vfGLH9F.yzolvGg);
                    ga1 O6GpiiET3 = bwRocq.O6GpiiET();
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(i, Ads_z);
                    m1A8Hm7.AAWjF6fH = O6GpiiET3;
                    m1A8Hm7.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(wG8XtF2.efpUr().l844Z()));
                    m1A8Hm7.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return m1A8Hm7.v1apS();
                } catch (pn1 unused3) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing AesGcmKey failed");
                    return null;
                }
            case 4:
                hd1 hd1Var4 = pb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var4 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var4 = xm1.f6rOkeW;
                    int Ads_i8 = jm1.f6rOkeW;
                    xf1 wG8XtF3 = xf1.wG8XtF(pm1Var4, xm1.whjgU);
                    if (wG8XtF3.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    int yzolvGg2 = wG8XtF3.efpUr().yzolvGg();
                    if (yzolvGg2 != 16 && yzolvGg2 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(yzolvGg2)));
                    }
                    la1 la1Var = new la1(yzolvGg2, pb1.whjgU((g91) vfGLH9F.yzolvGg));
                    UI_SfPYoFu sfPYoFu2 = new UI_SfPYoFu(i2, Ads_z);
                    sfPYoFu2.AAWjF6fH = la1Var;
                    sfPYoFu2.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(wG8XtF3.efpUr().l844Z()));
                    sfPYoFu2.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return sfPYoFu2.rGxYDgGQl();
                } catch (pn1 unused4) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing AesGcmSivKey failed");
                    return null;
                }
            case 5:
                hd1 hd1Var5 = rb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var5 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var5 = xm1.f6rOkeW;
                    int UI_i9 = jm1.f6rOkeW;
                    bg1 wG8XtF4 = bg1.wG8XtF(pm1Var5, xm1.whjgU);
                    if (wG8XtF4.nccOKIk2y() == 0) {
                        return ma1.nxY6Wnl(rb1.whjgU((g91) vfGLH9F.yzolvGg), new MediaCodec_q20(i4, ol1.f6rOkeW(wG8XtF4.efpUr().l844Z())), (Integer) vfGLH9F.LyrUgTu);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (pn1 unused5) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing ChaCha20Poly1305Key failed");
                    return null;
                }
            case 6:
                hd1 hd1Var6 = zb1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var6 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var6 = xm1.f6rOkeW;
                    int i10 = jm1.f6rOkeW;
                    pi1 YjE2wtb24 = pi1.YjE2wtb2(pm1Var6, xm1.whjgU);
                    if (YjE2wtb24.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (YjE2wtb24.wG8XtF().yzolvGg() != 32) {
                        throw new GeneralSecurityException("Only 32 byte key size Net_is accepted");
                    }
                    g91 g91Var = (g91) vfGLH9F.yzolvGg;
                    if (g91Var == g91.ul9uLJUM) {
                        x91Var = x91.LyrUgTu;
                    } else {
                        if (g91Var != g91.UgSSdblux) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
                        }
                        x91Var = x91.wZgCypW;
                    }
                    return ab1.nxY6Wnl(db1.whjgU(x91Var, YjE2wtb24.efpUr().nccOKIk2y()), new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb24.wG8XtF().l844Z())), (Integer) vfGLH9F.LyrUgTu);
                } catch (pn1 unused6) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing XAesGcmKey failed");
                    return null;
                }
            case 7:
                hd1 hd1Var7 = bc1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var7 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var7 = xm1.f6rOkeW;
                    int i11 = jm1.f6rOkeW;
                    xi1 wG8XtF5 = xi1.wG8XtF(pm1Var7, xm1.whjgU);
                    if (wG8XtF5.nccOKIk2y() == 0) {
                        return eb1.nxY6Wnl(bc1.whjgU((g91) vfGLH9F.yzolvGg), new MediaCodec_q20(i4, ol1.f6rOkeW(wG8XtF5.efpUr().l844Z())), (Integer) vfGLH9F.LyrUgTu);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (pn1 unused7) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing XChaCha20Poly1305Key failed");
                    return null;
                }
            case 8:
            case 9:
            default:
                Analytics_xm xmVar = me1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to HmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var8 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var8 = xm1.f6rOkeW;
                    int i12 = jm1.f6rOkeW;
                    ug1 YjE2wtb25 = ug1.YjE2wtb2(pm1Var8, xm1.whjgU);
                    if (YjE2wtb25.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    UI_ktUO5n5xH ktuo5n5xh2 = new UI_ktUO5n5xH(23);
                    ktuo5n5xh2.UgSSdblux(YjE2wtb25.wG8XtF().yzolvGg());
                    ktuo5n5xh2.ADIKda(YjE2wtb25.efpUr().efpUr());
                    ktuo5n5xh2.ETXmI = (de1) me1.f6rOkeW.v1apS(YjE2wtb25.efpUr().nccOKIk2y());
                    ktuo5n5xh2.yzolvGg = me1.whjgU((g91) vfGLH9F.yzolvGg);
                    ee1 LjzdkTaiR2 = ktuo5n5xh2.LjzdkTaiR();
                    UI_SfPYoFu sfPYoFu3 = new UI_SfPYoFu(24, Ads_z);
                    sfPYoFu3.AAWjF6fH = LjzdkTaiR2;
                    sfPYoFu3.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb25.wG8XtF().l844Z()));
                    sfPYoFu3.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return sfPYoFu3.v1apS();
                } catch (IllegalArgumentException | pn1 unused8) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing HmacKey failed");
                    return null;
                }
            case 10:
                hd1 hd1Var8 = ke1.f6rOkeW;
                if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    pm1 pm1Var9 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var9 = xm1.f6rOkeW;
                    int i13 = jm1.f6rOkeW;
                    ve1 YjE2wtb26 = ve1.YjE2wtb2(pm1Var9, xm1.whjgU);
                    if (YjE2wtb26.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(23);
                    m1A8Hm72.HFMOOd6dn(YjE2wtb26.efpUr().yzolvGg());
                    m1A8Hm72.qLct9R1Ik(YjE2wtb26.wG8XtF().nccOKIk2y());
                    m1A8Hm72.ETXmI = ke1.whjgU((g91) vfGLH9F.yzolvGg);
                    yd1 LjzdkTaiR3 = m1A8Hm72.LjzdkTaiR();
                    UI_SfPYoFu sfPYoFu4 = new UI_SfPYoFu(i3, Ads_z);
                    sfPYoFu4.AAWjF6fH = LjzdkTaiR3;
                    sfPYoFu4.QVd7WzeM = new MediaCodec_q20(i4, ol1.f6rOkeW(YjE2wtb26.efpUr().l844Z()));
                    sfPYoFu4.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return sfPYoFu4.O6GpiiET();
                } catch (IllegalArgumentException | pn1 unused9) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing AesCmacKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.qa0
    public /* synthetic */ void f6rOkeW(Object obj, e22 e22Var) {
        ((w3) obj).f6rOkeW();
    }

    @Override // defpackage.id1
    public Net_M1A8Hm7 l844Z(e91 e91Var) {
        switch (this.ADIKda) {
            case 8:
                return ((wc1) e91Var).f6rOkeW;
            case 17:
                hd1 hd1Var = lk1.f6rOkeW;
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", lk1.f6rOkeW(((ej1) e91Var).f6rOkeW), lg1.wG8XtF().f6rOkeW());
            default:
                vj1 vj1Var = (vj1) e91Var;
                hd1 hd1Var2 = tk1.f6rOkeW;
                g91 f6rOkeW = tk1.f6rOkeW(vj1Var.ezDzCv6);
                gi1 wDcZsq2 = hi1.wDcZsq();
                ji1 ezDzCv6 = tk1.ezDzCv6(vj1Var);
                wDcZsq2.whjgU();
                ((hi1) wDcZsq2.AAWjF6fH).JDp16(ezDzCv6);
                int i = vj1Var.f6rOkeW;
                wDcZsq2.whjgU();
                ((hi1) wDcZsq2.AAWjF6fH).rDKpR1(i);
                byte[] rj2oTU2 = PoseTrack_uoUWWh.rj2oTU(vj1Var.whjgU);
                nm1 nm1Var = pm1.AAWjF6fH;
                nm1 efpUr2 = pm1.efpUr(rj2oTU2, 0, rj2oTU2.length);
                wDcZsq2.whjgU();
                ((hi1) wDcZsq2.AAWjF6fH).lfEweIeJ(efpUr2);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", f6rOkeW, ((hi1) wDcZsq2.ezDzCv6()).f6rOkeW());
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 23:
                break;
            case 24:
                int i = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).LyrUgTu();
                break;
            case 25:
            default:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
    }

    @Override // defpackage.il1
    public /* bridge */ /* synthetic */ Object whjgU(String str, Provider provider) {
        return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
    }

    public /* synthetic */ bb1(int i, byte Ads_b) {
        this.ADIKda = i;
    }

    public /* synthetic */ bb1(MLInfer_gw1 gw1Var) {
        this.ADIKda = 25;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        KeyFactory keyFactory;
        byte[] bArr;
        switch (this.ADIKda) {
            case 0:
                ab1 ab1Var = (ab1) l2rF0s4;
                ab1Var.getClass();
                return new yb1(((ol1) ab1Var.LyrUgTu.AAWjF6fH).whjgU(), ab1Var.wZgCypW, ab1Var.yzolvGg.whjgU);
            case 9:
                return new kl1((be1) l2rF0s4);
            case 12:
                cj1 cj1Var = (cj1) l2rF0s4;
                byte[] bArr2 = kk1.HFMOOd6dn;
                Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
                Analytics_xm xmVar = kk1.QVd7WzeM;
                aj1 aj1Var = cj1Var.yzolvGg;
                ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(cj1Var.LyrUgTu, EffectDef_SzY3wFc.BeCsUfuE((cl1) xmVar.K9OlLG(aj1Var.whjgU)));
                if (A05T2PMh != null) {
                    keyFactory = KeyFactory.getInstance("EC", A05T2PMh);
                } else {
                    keyFactory = (KeyFactory) gl1.HFMOOd6dn.f6rOkeW.rj2oTU("EC");
                }
                ECPublicKey eCPublicKey = (ECPublicKey) keyFactory.generatePublic(eCPublicKeySpec);
                jl1 jl1Var = (jl1) kk1.ADIKda.K9OlLG(aj1Var.ezDzCv6);
                dl1 dl1Var = (dl1) kk1.AAWjF6fH.K9OlLG(aj1Var.f6rOkeW);
                byte[] whjgU = cj1Var.wZgCypW.whjgU();
                if (aj1Var.ul9uLJUM != g91.VqSO4Lt) {
                    bArr = kk1.HFMOOd6dn;
                } else {
                    bArr = kk1.pCMOplmOO;
                }
                return new kk1(eCPublicKey, jl1Var, dl1Var, whjgU, bArr, A05T2PMh);
            case 13:
                Graphics_VfGLH9F vfGLH9F = ((vc1) l2rF0s4).yzolvGg;
                Object obj = vfGLH9F.ETXmI;
                j91 j91Var = (j91) nc1.ul9uLJUM.whjgU(j91.class, (String) vfGLH9F.AAWjF6fH).f6rOkeW((pm1) vfGLH9F.QVd7WzeM);
                g91 g91Var = (g91) vfGLH9F.yzolvGg;
                return new pk1(j91Var, EffectDef_sTjtLM2WD.jFnKp(g91Var, (Integer) vfGLH9F.LyrUgTu).whjgU(), g91Var != g91.l844Z ? new byte[0] : new byte[]{0});
            default:
                xj1 xj1Var = (xj1) l2rF0s4;
                Analytics_xm xmVar2 = nl1.f6rOkeW;
                try {
                    return uk1.ul9uLJUM(xj1Var);
                } catch (NoSuchProviderException unused) {
                    KeyFactory keyFactory2 = (KeyFactory) gl1.HFMOOd6dn.f6rOkeW.rj2oTU("RSA");
                    BigInteger bigInteger = xj1Var.LyrUgTu;
                    vj1 vj1Var = xj1Var.yzolvGg;
                    RSAPublicKey rSAPublicKey = (RSAPublicKey) keyFactory2.generatePublic(new RSAPublicKeySpec(bigInteger, vj1Var.whjgU));
                    Analytics_xm xmVar3 = nl1.f6rOkeW;
                    return new ml1(rSAPublicKey, (jl1) xmVar3.K9OlLG(vj1Var.ul9uLJUM), (jl1) xmVar3.K9OlLG(vj1Var.l844Z), vj1Var.UgSSdblux, xj1Var.wZgCypW.whjgU(), vj1Var.ezDzCv6.equals(ba1.rj2oTU) ? nl1.ezDzCv6 : nl1.whjgU);
                }
        }
    }
}
