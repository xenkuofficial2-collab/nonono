package defpackage;

import android.os.Build;
import android.os.Parcel;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.ECPoint;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_gb1 implements od1, id1, gd1, pc1, il1, ga0, e3xf2cqAT {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ MLInfer_gb1 AAWjF6fH = new MLInfer_gb1(0);
    public static final /* synthetic */ MLInfer_gb1 QVd7WzeM = new MLInfer_gb1(1);
    public static final /* synthetic */ MLInfer_gb1 ETXmI = new MLInfer_gb1(2);
    public static final /* synthetic */ MLInfer_gb1 yzolvGg = new MLInfer_gb1(3);
    public static final /* synthetic */ MLInfer_gb1 LyrUgTu = new MLInfer_gb1(4);
    public static final /* synthetic */ MLInfer_gb1 wZgCypW = new MLInfer_gb1(5);
    public static final /* synthetic */ MLInfer_gb1 K9OlLG = new MLInfer_gb1(6);
    public static final /* synthetic */ MLInfer_gb1 VqSO4Lt = new MLInfer_gb1(7);
    public static final /* synthetic */ MLInfer_gb1 qLct9R1Ik = new MLInfer_gb1(8);
    public static final /* synthetic */ MLInfer_gb1 rj2oTU = new MLInfer_gb1(9);
    public static final /* synthetic */ MLInfer_gb1 rGxYDgGQl = new MLInfer_gb1(10);
    public static final /* synthetic */ MLInfer_gb1 O6GpiiET = new MLInfer_gb1(11);
    public static final /* synthetic */ MLInfer_gb1 v1apS = new MLInfer_gb1(12);
    public static final /* synthetic */ MLInfer_gb1 LjzdkTaiR = new MLInfer_gb1(13);
    public static final /* synthetic */ MLInfer_gb1 kYyJL6z = new MLInfer_gb1(14);
    public static final /* synthetic */ MLInfer_gb1 u7AVZt5 = new MLInfer_gb1(15);
    public static final /* synthetic */ MLInfer_gb1 nccOKIk2y = new MLInfer_gb1(16);
    public static final /* synthetic */ MLInfer_gb1 efpUr = new MLInfer_gb1(17);
    public static final /* synthetic */ MLInfer_gb1 wG8XtF = new MLInfer_gb1(18);
    public static final /* synthetic */ MLInfer_gb1 YjE2wtb2 = new MLInfer_gb1(19);
    public static final /* synthetic */ MLInfer_gb1 wDcZsq = new MLInfer_gb1(24);

    public /* synthetic */ MLInfer_gb1(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 0:
                eb1 eb1Var = (eb1) l2rF0s4;
                md1 md1Var = hb1.f6rOkeW;
                try {
                    qb1.f6rOkeW();
                    return new ac1(((ol1) eb1Var.LyrUgTu.AAWjF6fH).whjgU(), eb1Var.wZgCypW.whjgU(), qb1.f6rOkeW().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new vb1(3, ((ol1) eb1Var.LyrUgTu.AAWjF6fH).whjgU(), eb1Var.wZgCypW.whjgU());
                }
            case 8:
                wd1 wd1Var = (wd1) l2rF0s4;
                md1 md1Var2 = xd1.f6rOkeW;
                if (wd1Var.yzolvGg.f6rOkeW != 32) {
                    Analytics_BvM6dqV.QVd7WzeM("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
                    Analytics_BvM6dqV.QVd7WzeM("Cannot use AES-CMAC in FIPS-mode.");
                    return null;
                }
                Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
                if (A05T2PMh != null) {
                    try {
                        return le1.f6rOkeW(wd1Var, A05T2PMh);
                    } catch (GeneralSecurityException unused2) {
                    }
                }
                return new le1();
            case 9:
                vc1 vc1Var = (vc1) l2rF0s4;
                Graphics_VfGLH9F vfGLH9F = vc1Var.yzolvGg;
                Object obj = vfGLH9F.ETXmI;
                g91 g91Var = (g91) vfGLH9F.yzolvGg;
                EffectDef_sTjtLM2WD.VIhQS3(g91Var);
                EffectDef_sTjtLM2WD.jFnKp(g91Var, (Integer) vc1Var.yzolvGg.LyrUgTu).whjgU();
                return new ne1();
            case 12:
                fj1 fj1Var = (fj1) l2rF0s4;
                if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
                    Analytics_BvM6dqV.QVd7WzeM("Can not use Ed25519 in FIPS-mode.");
                    return null;
                }
                try {
                    return mk1.f6rOkeW(fj1Var);
                } catch (GeneralSecurityException unused3) {
                    MediaCodec_q20 q20Var = fj1Var.LyrUgTu;
                    ij1 ij1Var = fj1Var.yzolvGg;
                    byte[] whjgU = ((ol1) q20Var.AAWjF6fH).whjgU();
                    ij1Var.wZgCypW.whjgU();
                    mk1 mk1Var = new mk1();
                    if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
                        Analytics_BvM6dqV.QVd7WzeM("Can not use Ed25519 in FIPS-mode.");
                        return null;
                    }
                    if (whjgU.length == 32) {
                        ModelVideoImportPipeline.tbvUv(ModelVideoImportPipeline.y5Wb1RRUB(whjgU));
                        return mk1Var;
                    }
                    Analytics_hLre3N.wZgCypW("Given private key's length Net_is not 32");
                    return null;
                }
            default:
                qj1 qj1Var = (qj1) l2rF0s4;
                int i = vd1.f6rOkeW;
                if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
                    (Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? Integer.valueOf(Build.VERSION.SDK_INT) : null).getClass();
                }
                Provider A05T2PMh2 = Timeline_lEaEuxc.A05T2PMh();
                KeyFactory keyFactory = A05T2PMh2 != null ? KeyFactory.getInstance("RSA", A05T2PMh2) : (KeyFactory) gl1.HFMOOd6dn.f6rOkeW.rj2oTU("RSA");
                rj1 rj1Var = qj1Var.yzolvGg;
                BigInteger bigInteger = rj1Var.LyrUgTu;
                pj1 pj1Var = rj1Var.yzolvGg;
                rk1 rk1Var = new rk1((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(bigInteger, pj1Var.whjgU, (BigInteger) qj1Var.LyrUgTu.AAWjF6fH, (BigInteger) qj1Var.wZgCypW.AAWjF6fH, (BigInteger) qj1Var.K9OlLG.AAWjF6fH, (BigInteger) qj1Var.VqSO4Lt.AAWjF6fH, (BigInteger) qj1Var.qLct9R1Ik.AAWjF6fH, (BigInteger) qj1Var.rj2oTU.AAWjF6fH)), pj1Var.ul9uLJUM, rj1Var.wZgCypW.whjgU(), pj1Var.ezDzCv6.equals(x91.qLct9R1Ik) ? rk1.pCMOplmOO : rk1.HFMOOd6dn, A05T2PMh2 != null ? sk1.ezDzCv6(rj1Var, A05T2PMh2) : ll1.f6rOkeW(rj1Var), A05T2PMh2);
                Provider provider = rk1Var.UgSSdblux;
                String str = rk1Var.whjgU;
                Signature signature = provider != null ? Signature.getInstance(str, provider) : (Signature) gl1.ul9uLJUM.f6rOkeW.rj2oTU(str);
                signature.initSign(rk1Var.f6rOkeW);
                byte[] bArr = rk1.ADIKda;
                signature.update(bArr);
                byte[] bArr2 = rk1Var.ul9uLJUM;
                if (bArr2.length > 0) {
                    signature.update(bArr2);
                }
                byte[] sign = signature.sign();
                byte[] bArr3 = rk1Var.ezDzCv6;
                if (bArr3.length > 0) {
                    sign = MediaCodec_L8WylxF6.wDcZsq(bArr3, sign);
                }
                try {
                    rk1Var.l844Z.whjgU(sign, bArr);
                    return rk1Var;
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException("RSA signature computation error", e);
                }
        }
    }

    @Override // defpackage.e3xf2cqAT
    public void accept(Object obj, Object obj2) {
        et0 et0Var = (et0) ((mz) obj).rGxYDgGQl();
        lHlHs83 lhlhs83 = new lHlHs83((pvwaZB) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i = vl.f6rOkeW;
        obtain.writeInt(1);
        PoseTrack_fr1.Nz1TwXGk(obtain, PoseTrack_fr1.rDKpR1(obtain, 20293));
        obtain.writeStrongBinder(lhlhs83);
        Parcel obtain2 = Parcel.obtain();
        try {
            et0Var.ADIKda.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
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
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    ig1 YjE2wtb22 = ig1.YjE2wtb2(pm1Var, xm1.whjgU);
                    if (YjE2wtb22.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    kg1 efpUr2 = YjE2wtb22.efpUr();
                    if (efpUr2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(23);
                    bwRocq.QVd7WzeM = jk1.whjgU(efpUr2.efpUr().nccOKIk2y());
                    bwRocq.ADIKda = jk1.pCMOplmOO(efpUr2.efpUr().JDp16());
                    bwRocq.AAWjF6fH = jk1.HFMOOd6dn(efpUr2.efpUr().wDcZsq());
                    bwRocq.ETXmI = jk1.ezDzCv6((g91) vfGLH9F.yzolvGg);
                    aj1 v1apS2 = bwRocq.v1apS();
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(24, Ads_z);
                    m1A8Hm7.AAWjF6fH = v1apS2;
                    m1A8Hm7.QVd7WzeM = new ECPoint(new BigInteger(1, efpUr2.wG8XtF().l844Z()), new BigInteger(1, efpUr2.YjE2wtb2().l844Z()));
                    m1A8Hm7.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    cj1 u7AVZt52 = m1A8Hm7.u7AVZt5();
                    MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(27);
                    khwfzl.AAWjF6fH = u7AVZt52;
                    khwfzl.QVd7WzeM = new UI_kt(16, new BigInteger(1, YjE2wtb22.wG8XtF().l844Z()));
                    return khwfzl.u7AVZt5();
                } catch (IllegalArgumentException | pn1 unused) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing EcdsaPrivateKey failed");
                    return null;
                }
            case 16:
                hd1 hd1Var2 = lk1.f6rOkeW;
                String str2 = (String) vfGLH9F.AAWjF6fH;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i3 = jm1.f6rOkeW;
                    pg1 wG8XtF2 = pg1.wG8XtF(pm1Var2, xm1.whjgU);
                    if (wG8XtF2.nccOKIk2y() == 0) {
                        return ij1.nxY6Wnl(lk1.whjgU((g91) vfGLH9F.yzolvGg), ol1.f6rOkeW(wG8XtF2.efpUr().l844Z()), (Integer) vfGLH9F.LyrUgTu);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (pn1 unused2) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing Ed25519PublicKey failed");
                    return null;
                }
            case 17:
            default:
                hd1 hd1Var3 = tk1.f6rOkeW;
                String str3 = (String) vfGLH9F.AAWjF6fH;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(str3)));
                    return null;
                }
                try {
                    pm1 pm1Var3 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var3 = xm1.f6rOkeW;
                    int i4 = jm1.f6rOkeW;
                    ni1 wDcZsq2 = ni1.wDcZsq(pm1Var3, xm1.whjgU);
                    if (wDcZsq2.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger = new BigInteger(1, wDcZsq2.wG8XtF().l844Z());
                    int bitLength = bigInteger.bitLength();
                    BigInteger bigInteger2 = vj1.HFMOOd6dn;
                    tj1 tj1Var = new tj1();
                    Analytics_xm xmVar = tk1.HFMOOd6dn;
                    tj1Var.ezDzCv6 = (uj1) xmVar.v1apS(wDcZsq2.efpUr().nccOKIk2y());
                    tj1Var.ul9uLJUM = (uj1) xmVar.v1apS(wDcZsq2.efpUr().efpUr());
                    tj1Var.whjgU = new BigInteger(1, wDcZsq2.YjE2wtb2().l844Z());
                    tj1Var.f6rOkeW(bitLength);
                    tj1Var.whjgU(wDcZsq2.efpUr().wG8XtF());
                    tj1Var.UgSSdblux = tk1.whjgU((g91) vfGLH9F.yzolvGg);
                    vj1 ezDzCv6 = tj1Var.ezDzCv6();
                    Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(i, Ads_z);
                    m1A8Hm72.AAWjF6fH = ezDzCv6;
                    m1A8Hm72.QVd7WzeM = bigInteger;
                    m1A8Hm72.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    return m1A8Hm72.nccOKIk2y();
                } catch (IllegalArgumentException | pn1 unused3) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing RsaSsaPssPublicKey failed");
                    return null;
                }
            case 18:
                hd1 hd1Var4 = qk1.f6rOkeW;
                String str4 = (String) vfGLH9F.AAWjF6fH;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str4)));
                    return null;
                }
                try {
                    pm1 pm1Var4 = (pm1) vfGLH9F.QVd7WzeM;
                    xm1 xm1Var4 = xm1.f6rOkeW;
                    int i5 = jm1.f6rOkeW;
                    di1 j8bBm6Bc = di1.j8bBm6Bc(pm1Var4, xm1.whjgU);
                    if (j8bBm6Bc.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    fi1 efpUr3 = j8bBm6Bc.efpUr();
                    if (efpUr3.nccOKIk2y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger3 = new BigInteger(1, efpUr3.wG8XtF().l844Z());
                    int bitLength2 = bigInteger3.bitLength();
                    BigInteger bigInteger4 = new BigInteger(1, efpUr3.YjE2wtb2().l844Z());
                    BigInteger bigInteger5 = pj1.l844Z;
                    nj1 nj1Var = new nj1();
                    nj1Var.ezDzCv6 = (oj1) qk1.HFMOOd6dn.v1apS(efpUr3.efpUr().nccOKIk2y());
                    nj1Var.whjgU = bigInteger4;
                    nj1Var.f6rOkeW(bitLength2);
                    nj1Var.ul9uLJUM = qk1.whjgU((g91) vfGLH9F.yzolvGg);
                    pj1 whjgU = nj1Var.whjgU();
                    UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(i, Ads_z);
                    sfPYoFu.AAWjF6fH = whjgU;
                    sfPYoFu.QVd7WzeM = bigInteger3;
                    sfPYoFu.ETXmI = (Integer) vfGLH9F.LyrUgTu;
                    rj1 LjzdkTaiR2 = sfPYoFu.LjzdkTaiR();
                    Graphics_vIPEtc6 vipetc6 = new Graphics_vIPEtc6(8);
                    vipetc6.ADIKda = LjzdkTaiR2;
                    UI_kt ul9uLJUM = qk1.ul9uLJUM(j8bBm6Bc.YjE2wtb2());
                    UI_kt ul9uLJUM2 = qk1.ul9uLJUM(j8bBm6Bc.wDcZsq());
                    vipetc6.QVd7WzeM = ul9uLJUM;
                    vipetc6.ETXmI = ul9uLJUM2;
                    vipetc6.AAWjF6fH = qk1.ul9uLJUM(j8bBm6Bc.wG8XtF());
                    UI_kt ul9uLJUM3 = qk1.ul9uLJUM(j8bBm6Bc.JDp16());
                    UI_kt ul9uLJUM4 = qk1.ul9uLJUM(j8bBm6Bc.rDKpR1());
                    vipetc6.yzolvGg = ul9uLJUM3;
                    vipetc6.LyrUgTu = ul9uLJUM4;
                    vipetc6.wZgCypW = qk1.ul9uLJUM(j8bBm6Bc.lfEweIeJ());
                    return vipetc6.wG8XtF();
                } catch (IllegalArgumentException | pn1 unused4) {
                    Analytics_BvM6dqV.QVd7WzeM("Parsing RsaSsaPkcs1PrivateKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.id1
    public Net_M1A8Hm7 l844Z(e91 e91Var) {
        g91 g91Var;
        switch (this.ADIKda) {
            case 1:
                y91 y91Var = (y91) e91Var;
                hd1 hd1Var = jb1.f6rOkeW;
                g91 f6rOkeW = jb1.f6rOkeW(y91Var.l844Z);
                cf1 YjE2wtb22 = df1.YjE2wtb2();
                gf1 wG8XtF2 = hf1.wG8XtF();
                if1 efpUr2 = jf1.efpUr();
                int i = y91Var.ezDzCv6;
                efpUr2.whjgU();
                ((jf1) efpUr2.AAWjF6fH).YjE2wtb2(i);
                jf1 jf1Var = (jf1) efpUr2.ezDzCv6();
                wG8XtF2.whjgU();
                ((hf1) wG8XtF2.AAWjF6fH).wDcZsq(jf1Var);
                int i2 = y91Var.f6rOkeW;
                wG8XtF2.whjgU();
                ((hf1) wG8XtF2.AAWjF6fH).JDp16(i2);
                hf1 hf1Var = (hf1) wG8XtF2.ezDzCv6();
                YjE2wtb22.whjgU();
                ((df1) YjE2wtb22.AAWjF6fH).wDcZsq(hf1Var);
                vg1 wDcZsq2 = wg1.wDcZsq();
                yg1 ul9uLJUM = jb1.ul9uLJUM(y91Var);
                wDcZsq2.whjgU();
                ((wg1) wDcZsq2.AAWjF6fH).rDKpR1(ul9uLJUM);
                int i3 = y91Var.whjgU;
                wDcZsq2.whjgU();
                ((wg1) wDcZsq2.AAWjF6fH).lfEweIeJ(i3);
                wg1 wg1Var = (wg1) wDcZsq2.ezDzCv6();
                YjE2wtb22.whjgU();
                ((df1) YjE2wtb22.AAWjF6fH).JDp16(wg1Var);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", f6rOkeW, ((df1) YjE2wtb22.ezDzCv6()).f6rOkeW());
            case 2:
                ca1 ca1Var = (ca1) e91Var;
                hd1 hd1Var2 = kb1.f6rOkeW;
                g91 f6rOkeW2 = kb1.f6rOkeW(ca1Var.ezDzCv6);
                mf1 YjE2wtb23 = nf1.YjE2wtb2();
                of1 efpUr3 = pf1.efpUr();
                int i4 = ca1Var.whjgU;
                efpUr3.whjgU();
                ((pf1) efpUr3.AAWjF6fH).YjE2wtb2(i4);
                pf1 pf1Var = (pf1) efpUr3.ezDzCv6();
                YjE2wtb23.whjgU();
                ((nf1) YjE2wtb23.AAWjF6fH).wDcZsq(pf1Var);
                int i5 = ca1Var.f6rOkeW;
                YjE2wtb23.whjgU();
                ((nf1) YjE2wtb23.AAWjF6fH).JDp16(i5);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.AesEaxKey", f6rOkeW2, ((nf1) YjE2wtb23.ezDzCv6()).f6rOkeW());
            case 3:
                ga1 ga1Var = (ga1) e91Var;
                hd1 hd1Var3 = mb1.f6rOkeW;
                g91 f6rOkeW3 = mb1.f6rOkeW(ga1Var.whjgU);
                uf1 YjE2wtb24 = vf1.YjE2wtb2();
                int i6 = ga1Var.f6rOkeW;
                YjE2wtb24.whjgU();
                ((vf1) YjE2wtb24.AAWjF6fH).wDcZsq(i6);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.AesGcmKey", f6rOkeW3, ((vf1) YjE2wtb24.ezDzCv6()).f6rOkeW());
            case 4:
                la1 la1Var = (la1) e91Var;
                hd1 hd1Var4 = pb1.f6rOkeW;
                g91 f6rOkeW4 = pb1.f6rOkeW(la1Var.whjgU);
                yf1 YjE2wtb25 = zf1.YjE2wtb2();
                int i7 = la1Var.f6rOkeW;
                YjE2wtb25.whjgU();
                ((zf1) YjE2wtb25.AAWjF6fH).wDcZsq(i7);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.AesGcmSivKey", f6rOkeW4, ((zf1) YjE2wtb25.ezDzCv6()).f6rOkeW());
            case 5:
                hd1 hd1Var5 = rb1.f6rOkeW;
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", rb1.f6rOkeW(((oa1) e91Var).f6rOkeW), cg1.efpUr().f6rOkeW());
            case 6:
                db1 db1Var = (db1) e91Var;
                hd1 hd1Var6 = zb1.f6rOkeW;
                x91 x91Var = db1Var.f6rOkeW;
                if (x91Var == x91.LyrUgTu) {
                    g91Var = g91.ul9uLJUM;
                } else {
                    if (x91Var != x91.wZgCypW) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(x91Var.AAWjF6fH));
                    }
                    g91Var = g91.UgSSdblux;
                }
                qi1 YjE2wtb26 = ri1.YjE2wtb2();
                si1 efpUr4 = vi1.efpUr();
                int Ads_i8 = db1Var.whjgU;
                efpUr4.whjgU();
                ((vi1) efpUr4.AAWjF6fH).YjE2wtb2(Ads_i8);
                vi1 vi1Var = (vi1) efpUr4.ezDzCv6();
                YjE2wtb26.whjgU();
                ((ri1) YjE2wtb26.AAWjF6fH).wDcZsq(vi1Var);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.XAesGcmKey", g91Var, ((ri1) YjE2wtb26.ezDzCv6()).f6rOkeW());
            case 7:
                hd1 hd1Var7 = bc1.f6rOkeW;
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", bc1.f6rOkeW(((ib1) e91Var).f6rOkeW), yi1.wG8XtF().f6rOkeW());
            case 8:
            case 9:
            default:
                ee1 ee1Var = (ee1) e91Var;
                Analytics_xm xmVar = me1.f6rOkeW;
                g91 f6rOkeW5 = me1.f6rOkeW(ee1Var.ezDzCv6);
                vg1 wDcZsq3 = wg1.wDcZsq();
                xg1 wG8XtF3 = yg1.wG8XtF();
                int UI_i9 = ee1Var.whjgU;
                wG8XtF3.whjgU();
                ((yg1) wG8XtF3.AAWjF6fH).JDp16(UI_i9);
                qg1 qg1Var = (qg1) me1.f6rOkeW.K9OlLG(ee1Var.ul9uLJUM);
                wG8XtF3.whjgU();
                ((yg1) wG8XtF3.AAWjF6fH).wDcZsq(qg1Var);
                yg1 yg1Var = (yg1) wG8XtF3.ezDzCv6();
                wDcZsq3.whjgU();
                ((wg1) wDcZsq3.AAWjF6fH).rDKpR1(yg1Var);
                int i10 = ee1Var.f6rOkeW;
                wDcZsq3.whjgU();
                ((wg1) wDcZsq3.AAWjF6fH).lfEweIeJ(i10);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.HmacKey", f6rOkeW5, ((wg1) wDcZsq3.ezDzCv6()).f6rOkeW());
            case 10:
                yd1 yd1Var = (yd1) e91Var;
                hd1 hd1Var8 = ke1.f6rOkeW;
                g91 f6rOkeW6 = ke1.f6rOkeW(yd1Var.ezDzCv6);
                we1 YjE2wtb27 = xe1.YjE2wtb2();
                ye1 efpUr5 = ze1.efpUr();
                int i11 = yd1Var.whjgU;
                efpUr5.whjgU();
                ((ze1) efpUr5.AAWjF6fH).YjE2wtb2(i11);
                ze1 ze1Var = (ze1) efpUr5.ezDzCv6();
                YjE2wtb27.whjgU();
                ((xe1) YjE2wtb27.AAWjF6fH).JDp16(ze1Var);
                int i12 = yd1Var.f6rOkeW;
                YjE2wtb27.whjgU();
                ((xe1) YjE2wtb27.AAWjF6fH).wDcZsq(i12);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.AesCmacKey", f6rOkeW6, ((xe1) YjE2wtb27.ezDzCv6()).f6rOkeW());
        }
    }

    @Override // defpackage.gd1
    public e91 ul9uLJUM(Net_M1A8Hm7 m1A8Hm7) {
        switch (this.ADIKda) {
            case 14:
                hd1 hd1Var = jk1.f6rOkeW;
                String str = (String) m1A8Hm7.QVd7WzeM;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i = jm1.f6rOkeW;
                    eg1 efpUr2 = eg1.efpUr(pm1Var, xm1.whjgU);
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(23);
                    bwRocq.QVd7WzeM = jk1.whjgU(efpUr2.nccOKIk2y().nccOKIk2y());
                    bwRocq.ADIKda = jk1.pCMOplmOO(efpUr2.nccOKIk2y().JDp16());
                    bwRocq.AAWjF6fH = jk1.HFMOOd6dn(efpUr2.nccOKIk2y().wDcZsq());
                    bwRocq.ETXmI = jk1.ezDzCv6((g91) m1A8Hm7.ETXmI);
                    return bwRocq.v1apS();
                } catch (pn1 e) {
                    throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e);
                }
            default:
                hd1 hd1Var2 = qk1.f6rOkeW;
                String str2 = (String) m1A8Hm7.QVd7WzeM;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    zh1 YjE2wtb22 = zh1.YjE2wtb2(pm1Var2, xm1.whjgU);
                    BigInteger bigInteger = pj1.l844Z;
                    nj1 nj1Var = new nj1();
                    nj1Var.ezDzCv6 = (oj1) qk1.HFMOOd6dn.v1apS(YjE2wtb22.nccOKIk2y().nccOKIk2y());
                    nj1Var.whjgU = new BigInteger(1, YjE2wtb22.wG8XtF().l844Z());
                    nj1Var.f6rOkeW(YjE2wtb22.efpUr());
                    nj1Var.ul9uLJUM = qk1.whjgU((g91) m1A8Hm7.ETXmI);
                    return nj1Var.whjgU();
                } catch (pn1 e2) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e2);
                }
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public void mo305wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 23:
                int i = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).whjgU();
                break;
            case 24:
                int i2 = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).QsFrG(ot1.f6rOkeW(new FVZOGnye("Player release timed out.", 15), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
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
        switch (this.ADIKda) {
            case 20:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    public /* synthetic */ MLInfer_gb1(int i, Object obj) {
        this.ADIKda = i;
    }
}
