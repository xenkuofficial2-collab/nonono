package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

/* loaded from: classes2.dex */
public final /* synthetic */ class Ads_wa1 implements pc1, gd1, od1, rc1, id1, il1, t21, ga0 {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ Ads_wa1 AAWjF6fH = new Ads_wa1(0);
    public static final /* synthetic */ Ads_wa1 QVd7WzeM = new Ads_wa1(1);
    public static final /* synthetic */ Ads_wa1 ETXmI = new Ads_wa1(2);
    public static final /* synthetic */ Ads_wa1 yzolvGg = new Ads_wa1(3);
    public static final /* synthetic */ Ads_wa1 LyrUgTu = new Ads_wa1(4);
    public static final /* synthetic */ Ads_wa1 wZgCypW = new Ads_wa1(5);
    public static final /* synthetic */ Ads_wa1 K9OlLG = new Ads_wa1(6);
    public static final /* synthetic */ Ads_wa1 VqSO4Lt = new Ads_wa1(7);
    public static final /* synthetic */ Ads_wa1 qLct9R1Ik = new Ads_wa1(8);
    public static final /* synthetic */ Ads_wa1 rj2oTU = new Ads_wa1(9);
    public static final /* synthetic */ Ads_wa1 rGxYDgGQl = new Ads_wa1(10);
    public static final /* synthetic */ Ads_wa1 O6GpiiET = new Ads_wa1(11);
    public static final /* synthetic */ Ads_wa1 v1apS = new Ads_wa1(13);
    public static final /* synthetic */ Ads_wa1 LjzdkTaiR = new Ads_wa1(14);
    public static final /* synthetic */ Ads_wa1 kYyJL6z = new Ads_wa1(15);
    public static final /* synthetic */ Ads_wa1 u7AVZt5 = new Ads_wa1(16);
    public static final /* synthetic */ Ads_wa1 nccOKIk2y = new Ads_wa1(17);
    public static final /* synthetic */ Ads_wa1 efpUr = new Ads_wa1(18);
    public static final /* synthetic */ Ads_wa1 wG8XtF = new Ads_wa1(19);
    public static final /* synthetic */ Ads_wa1 YjE2wtb2 = new Ads_wa1(20);
    public static final /* synthetic */ Ads_wa1 wDcZsq = new Ads_wa1(23);

    public /* synthetic */ Ads_wa1(float f) {
        this.ADIKda = 25;
    }

    public static Cipher HFMOOd6dn() {
        try {
            Cipher cipher = (Cipher) cc1.f6rOkeW.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher Net_is invalid.");
        } catch (IllegalStateException e) {
            throw new GeneralSecurityException("AES GCM SIV cipher Net_is not available or Net_is invalid.", e);
        }
    }

    public static final void pCMOplmOO(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean Ads_z, da0 da0Var) {
        if (adOverlayInfoParcel.rj2oTU == 4 && adOverlayInfoParcel.QVd7WzeM == null) {
            HgJy4y4c hgJy4y4c = adOverlayInfoParcel.AAWjF6fH;
            if (hgJy4y4c != null) {
                hgJy4y4c.qKXwb9();
            }
            c40 c40Var = adOverlayInfoParcel.YjE2wtb2;
            if (c40Var != null) {
                c40Var.jaf6vzc1U();
            }
            Activity pCMOplmOO = adOverlayInfoParcel.ETXmI.pCMOplmOO();
            cm cmVar = adOverlayInfoParcel.ADIKda;
            Context context2 = (cmVar == null || !cmVar.qLct9R1Ik || pCMOplmOO == null) ? context : pCMOplmOO;
            Graphics_gYOzq72AO gyozq72ao = h32.YjE2wtb2.f6rOkeW;
            Graphics_gYOzq72AO.JDp16(context2, cmVar, adOverlayInfoParcel.VqSO4Lt, cmVar != null ? cmVar.VqSO4Lt : null, da0Var, adOverlayInfoParcel.u7AVZt5);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.O6GpiiET.ETXmI);
        intent.putExtra("shouldCallOnOverlayOpened", Ads_z);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v2bbm)).booleanValue()) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            UI_d22.v1apS(context, intent, da0Var, adOverlayInfoParcel.u7AVZt5);
        } else {
            UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
            UI_d22.rj2oTU(context, intent);
        }
    }

    @Override // defpackage.od1, defpackage.rc1
    public Graphics_VfGLH9F UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 15:
                cj1 cj1Var = (cj1) l2rF0s4;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", jk1.UgSSdblux(cj1Var).f6rOkeW(), f91.LyrUgTu, jk1.f6rOkeW(cj1Var.yzolvGg.ul9uLJUM), cj1Var.K9OlLG);
            case 16:
            default:
                wj1 wj1Var = (wj1) l2rF0s4;
                hd1 hd1Var = tk1.f6rOkeW;
                ki1 Nz1TwXGk = li1.Nz1TwXGk();
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).IexGxNR(0);
                ni1 ul9uLJUM = tk1.ul9uLJUM(wj1Var.yzolvGg);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).BeCsUfuE(ul9uLJUM);
                byte[] rj2oTU2 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.LyrUgTu.AAWjF6fH);
                nm1 nm1Var = pm1.AAWjF6fH;
                nm1 efpUr2 = pm1.efpUr(rj2oTU2, 0, rj2oTU2.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).jFnKp(efpUr2);
                byte[] rj2oTU3 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.wZgCypW.AAWjF6fH);
                nm1 efpUr3 = pm1.efpUr(rj2oTU3, 0, rj2oTU3.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).HyZdy(efpUr3);
                byte[] rj2oTU4 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.K9OlLG.AAWjF6fH);
                nm1 efpUr4 = pm1.efpUr(rj2oTU4, 0, rj2oTU4.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).DeqBrqJkz(efpUr4);
                byte[] rj2oTU5 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.VqSO4Lt.AAWjF6fH);
                nm1 efpUr5 = pm1.efpUr(rj2oTU5, 0, rj2oTU5.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).nxY6Wnl(efpUr5);
                byte[] rj2oTU6 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.qLct9R1Ik.AAWjF6fH);
                nm1 efpUr6 = pm1.efpUr(rj2oTU6, 0, rj2oTU6.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).vnhhF08tq(efpUr6);
                byte[] rj2oTU7 = PoseTrack_uoUWWh.rj2oTU((BigInteger) wj1Var.rj2oTU.AAWjF6fH);
                nm1 efpUr7 = pm1.efpUr(rj2oTU7, 0, rj2oTU7.length);
                Nz1TwXGk.whjgU();
                ((li1) Nz1TwXGk.AAWjF6fH).udFZ2CUi(efpUr7);
                nm1 f6rOkeW = ((li1) Nz1TwXGk.ezDzCv6()).f6rOkeW();
                f91 f91Var = f91.yzolvGg;
                xj1 xj1Var = wj1Var.yzolvGg;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", f6rOkeW, f91Var, tk1.f6rOkeW(xj1Var.yzolvGg.ezDzCv6), xj1Var.K9OlLG);
            case 17:
                fj1 fj1Var = (fj1) l2rF0s4;
                hd1 hd1Var2 = lk1.f6rOkeW;
                mg1 wDcZsq2 = ng1.wDcZsq();
                pg1 ezDzCv6 = lk1.ezDzCv6(fj1Var.yzolvGg);
                wDcZsq2.whjgU();
                ((ng1) wDcZsq2.AAWjF6fH).rDKpR1(ezDzCv6);
                byte[] whjgU = ((ol1) fj1Var.LyrUgTu.AAWjF6fH).whjgU();
                nm1 efpUr8 = pm1.efpUr(whjgU, 0, whjgU.length);
                wDcZsq2.whjgU();
                ((ng1) wDcZsq2.AAWjF6fH).JDp16(efpUr8);
                nm1 f6rOkeW2 = ((ng1) wDcZsq2.ezDzCv6()).f6rOkeW();
                f91 f91Var2 = f91.yzolvGg;
                ij1 ij1Var = fj1Var.yzolvGg;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", f6rOkeW2, f91Var2, lk1.f6rOkeW(ij1Var.yzolvGg.f6rOkeW), ij1Var.K9OlLG);
            case 18:
                rj1 rj1Var = (rj1) l2rF0s4;
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", qk1.ezDzCv6(rj1Var).f6rOkeW(), f91.LyrUgTu, qk1.f6rOkeW(rj1Var.yzolvGg.ezDzCv6), rj1Var.K9OlLG);
        }
    }

    @Override // defpackage.pc1
    public EffectDef_L2rF0s4 ezDzCv6(Graphics_VfGLH9F vfGLH9F) {
        hd1 hd1Var = ya1.f6rOkeW;
        if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            Analytics_hLre3N.wZgCypW("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            pm1 pm1Var = (pm1) vfGLH9F.QVd7WzeM;
            xm1 xm1Var = xm1.f6rOkeW;
            int i = jm1.f6rOkeW;
            rh1 wG8XtF2 = rh1.wG8XtF(pm1Var, xm1.whjgU);
            if (wG8XtF2.nccOKIk2y() != 0) {
                String valueOf = String.valueOf(wG8XtF2);
                StringBuilder sb = new StringBuilder(valueOf.length() + 58);
                sb.append("KmsEnvelopeAeadKeys are only accepted with version 0, got ");
                sb.append(valueOf);
                throw new GeneralSecurityException(sb.toString());
            }
            vh1 efpUr2 = wG8XtF2.efpUr();
            g91 g91Var = (g91) vfGLH9F.yzolvGg;
            g91 g91Var2 = g91.ul9uLJUM;
            if (g91Var != g91Var2 && g91Var != (g91Var2 = g91.UgSSdblux)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
            }
            return ua1.nxY6Wnl(ya1.whjgU(efpUr2, g91Var2), (Integer) vfGLH9F.LyrUgTu);
        } catch (pn1 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
        }
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        return new MLInfer_jt1();
    }

    @Override // defpackage.id1
    public Net_M1A8Hm7 l844Z(e91 e91Var) {
        switch (this.ADIKda) {
            case 16:
                aj1 aj1Var = (aj1) e91Var;
                hd1 hd1Var = jk1.f6rOkeW;
                g91 f6rOkeW = jk1.f6rOkeW(aj1Var.ul9uLJUM);
                dg1 wG8XtF2 = eg1.wG8XtF();
                gg1 l844Z = jk1.l844Z(aj1Var);
                wG8XtF2.whjgU();
                ((eg1) wG8XtF2.AAWjF6fH).YjE2wtb2(l844Z);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", f6rOkeW, ((eg1) wG8XtF2.ezDzCv6()).f6rOkeW());
            default:
                pj1 pj1Var = (pj1) e91Var;
                hd1 hd1Var2 = qk1.f6rOkeW;
                g91 f6rOkeW2 = qk1.f6rOkeW(pj1Var.ezDzCv6);
                yh1 wDcZsq2 = zh1.wDcZsq();
                ai1 efpUr2 = bi1.efpUr();
                qg1 qg1Var = (qg1) qk1.HFMOOd6dn.K9OlLG(pj1Var.ul9uLJUM);
                efpUr2.whjgU();
                ((bi1) efpUr2.AAWjF6fH).YjE2wtb2(qg1Var);
                bi1 bi1Var = (bi1) efpUr2.ezDzCv6();
                wDcZsq2.whjgU();
                ((zh1) wDcZsq2.AAWjF6fH).JDp16(bi1Var);
                int i = pj1Var.f6rOkeW;
                wDcZsq2.whjgU();
                ((zh1) wDcZsq2.AAWjF6fH).rDKpR1(i);
                byte[] rj2oTU2 = PoseTrack_uoUWWh.rj2oTU(pj1Var.whjgU);
                nm1 nm1Var = pm1.AAWjF6fH;
                nm1 efpUr3 = pm1.efpUr(rj2oTU2, 0, rj2oTU2.length);
                wDcZsq2.whjgU();
                ((zh1) wDcZsq2.AAWjF6fH).lfEweIeJ(efpUr3);
                return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", f6rOkeW2, ((zh1) wDcZsq2.ezDzCv6()).f6rOkeW());
        }
    }

    @Override // defpackage.gd1
    public e91 ul9uLJUM(Net_M1A8Hm7 m1A8Hm7) {
        x91 x91Var;
        switch (this.ADIKda) {
            case 1:
                hd1 hd1Var = jb1.f6rOkeW;
                String str = (String) m1A8Hm7.QVd7WzeM;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i = jm1.f6rOkeW;
                    df1 wG8XtF2 = df1.wG8XtF(pm1Var, xm1.whjgU);
                    if (wG8XtF2.efpUr().wG8XtF() != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Only version 0 keys are accepted");
                        return null;
                    }
                    GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ(7);
                    oJUnVTXYQ.QVd7WzeM(wG8XtF2.nccOKIk2y().efpUr());
                    oJUnVTXYQ.wZgCypW(wG8XtF2.efpUr().efpUr());
                    oJUnVTXYQ.qLct9R1Ik(wG8XtF2.nccOKIk2y().nccOKIk2y().nccOKIk2y());
                    oJUnVTXYQ.rj2oTU(wG8XtF2.efpUr().nccOKIk2y().efpUr());
                    oJUnVTXYQ.yzolvGg = jb1.ezDzCv6(wG8XtF2.efpUr().nccOKIk2y().nccOKIk2y());
                    oJUnVTXYQ.LyrUgTu = jb1.whjgU((g91) m1A8Hm7.ETXmI);
                    return oJUnVTXYQ.O6GpiiET();
                } catch (pn1 e) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
                }
            case 2:
                hd1 hd1Var2 = kb1.f6rOkeW;
                String str2 = (String) m1A8Hm7.QVd7WzeM;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    nf1 wG8XtF3 = nf1.wG8XtF(pm1Var2, xm1.whjgU);
                    UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(22);
                    ktuo5n5xh.UgSSdblux(wG8XtF3.efpUr());
                    ktuo5n5xh.ADIKda(wG8XtF3.nccOKIk2y().nccOKIk2y());
                    ktuo5n5xh.yzolvGg();
                    ktuo5n5xh.yzolvGg = kb1.whjgU((g91) m1A8Hm7.ETXmI);
                    return ktuo5n5xh.qLct9R1Ik();
                } catch (pn1 e2) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e2);
                }
            case 3:
                hd1 hd1Var3 = mb1.f6rOkeW;
                String str3 = (String) m1A8Hm7.QVd7WzeM;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str3)));
                    return null;
                }
                try {
                    pm1 pm1Var3 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var3 = xm1.f6rOkeW;
                    int i3 = jm1.f6rOkeW;
                    vf1 wG8XtF4 = vf1.wG8XtF(pm1Var3, xm1.whjgU);
                    if (wG8XtF4.efpUr() != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Only version 0 parameters are accepted");
                        return null;
                    }
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(22);
                    bwRocq.wZgCypW(wG8XtF4.nccOKIk2y());
                    bwRocq.qLct9R1Ik();
                    bwRocq.rj2oTU();
                    bwRocq.ETXmI = mb1.whjgU((g91) m1A8Hm7.ETXmI);
                    return bwRocq.O6GpiiET();
                } catch (pn1 e3) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e3);
                }
            case 4:
                hd1 hd1Var4 = pb1.f6rOkeW;
                String str4 = (String) m1A8Hm7.QVd7WzeM;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(str4)));
                    return null;
                }
                try {
                    pm1 pm1Var4 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var4 = xm1.f6rOkeW;
                    int i4 = jm1.f6rOkeW;
                    zf1 wG8XtF5 = zf1.wG8XtF(pm1Var4, xm1.whjgU);
                    if (wG8XtF5.efpUr() != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Only version 0 parameters are accepted");
                        return null;
                    }
                    int nccOKIk2y2 = wG8XtF5.nccOKIk2y();
                    if (nccOKIk2y2 == 16 || nccOKIk2y2 == 32) {
                        return new la1(nccOKIk2y2, pb1.whjgU((g91) m1A8Hm7.ETXmI));
                    }
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(nccOKIk2y2)));
                } catch (pn1 e4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e4);
                }
            case 5:
                hd1 hd1Var5 = rb1.f6rOkeW;
                String str5 = (String) m1A8Hm7.QVd7WzeM;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str5)));
                    return null;
                }
                try {
                    pm1 pm1Var5 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var5 = xm1.f6rOkeW;
                    int i5 = jm1.f6rOkeW;
                    cg1.nccOKIk2y(pm1Var5, xm1.whjgU);
                    return new oa1(rb1.whjgU((g91) m1A8Hm7.ETXmI));
                } catch (pn1 e5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e5);
                }
            case 6:
                hd1 hd1Var6 = zb1.f6rOkeW;
                String str6 = (String) m1A8Hm7.QVd7WzeM;
                if (!str6.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str6)));
                    return null;
                }
                try {
                    pm1 pm1Var6 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var6 = xm1.f6rOkeW;
                    int i6 = jm1.f6rOkeW;
                    ri1 wG8XtF6 = ri1.wG8XtF(pm1Var6, xm1.whjgU);
                    if (wG8XtF6.nccOKIk2y() != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Only version 0 parameters are accepted");
                        return null;
                    }
                    g91 g91Var = (g91) m1A8Hm7.ETXmI;
                    if (g91Var == g91.ul9uLJUM) {
                        x91Var = x91.LyrUgTu;
                    } else {
                        if (g91Var != g91.UgSSdblux) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
                        }
                        x91Var = x91.wZgCypW;
                    }
                    return db1.whjgU(x91Var, wG8XtF6.efpUr().nccOKIk2y());
                } catch (pn1 PoseTrack_e6) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", PoseTrack_e6);
                }
            case 7:
                hd1 hd1Var7 = bc1.f6rOkeW;
                String str7 = (String) m1A8Hm7.QVd7WzeM;
                if (!str7.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str7)));
                    return null;
                }
                try {
                    pm1 pm1Var7 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var7 = xm1.f6rOkeW;
                    int i7 = jm1.f6rOkeW;
                    if (yi1.efpUr(pm1Var7, xm1.whjgU).nccOKIk2y() == 0) {
                        return new ib1(bc1.whjgU((g91) m1A8Hm7.ETXmI));
                    }
                    Analytics_BvM6dqV.QVd7WzeM("Only version 0 parameters are accepted");
                    return null;
                } catch (pn1 e7) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e7);
                }
            case 8:
            case 9:
            default:
                Analytics_xm xmVar = me1.f6rOkeW;
                String str8 = (String) m1A8Hm7.QVd7WzeM;
                if (!str8.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(str8)));
                    return null;
                }
                try {
                    pm1 pm1Var8 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var8 = xm1.f6rOkeW;
                    int Ads_i8 = jm1.f6rOkeW;
                    wg1 YjE2wtb22 = wg1.YjE2wtb2(pm1Var8, xm1.whjgU);
                    if (YjE2wtb22.wG8XtF() != 0) {
                        int wG8XtF7 = YjE2wtb22.wG8XtF();
                        throw new GeneralSecurityException(H6OWkXZ5h.wZgCypW("Parsing HmacParameters failed: unknown Version ", wG8XtF7, new StringBuilder(String.valueOf(wG8XtF7).length() + 47)));
                    }
                    UI_ktUO5n5xH ktuo5n5xh2 = new UI_ktUO5n5xH(23);
                    ktuo5n5xh2.UgSSdblux(YjE2wtb22.efpUr());
                    ktuo5n5xh2.ADIKda(YjE2wtb22.nccOKIk2y().efpUr());
                    ktuo5n5xh2.ETXmI = (de1) me1.f6rOkeW.v1apS(YjE2wtb22.nccOKIk2y().nccOKIk2y());
                    ktuo5n5xh2.yzolvGg = me1.whjgU((g91) m1A8Hm7.ETXmI);
                    return ktuo5n5xh2.LjzdkTaiR();
                } catch (pn1 e8) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e8);
                }
            case 10:
                hd1 hd1Var8 = ke1.f6rOkeW;
                String str9 = (String) m1A8Hm7.QVd7WzeM;
                if (!str9.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(str9)));
                    return null;
                }
                try {
                    pm1 pm1Var9 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var9 = xm1.f6rOkeW;
                    int UI_i9 = jm1.f6rOkeW;
                    xe1 wG8XtF8 = xe1.wG8XtF(pm1Var9, xm1.whjgU);
                    Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(23);
                    m1A8Hm72.HFMOOd6dn(wG8XtF8.nccOKIk2y());
                    m1A8Hm72.qLct9R1Ik(wG8XtF8.efpUr().nccOKIk2y());
                    m1A8Hm72.ETXmI = ke1.whjgU((g91) m1A8Hm7.ETXmI);
                    return m1A8Hm72.LjzdkTaiR();
                } catch (pn1 e9) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e9);
                }
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 24:
                ((w3) obj).l844Z();
                break;
            case 25:
                int i = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).LjzdkTaiR();
                break;
            case 26:
            default:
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
            case 21:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    public /* synthetic */ Ads_wa1(int i) {
        this.ADIKda = i;
    }

    public /* synthetic */ Ads_wa1(MLInfer_gw1 gw1Var) {
        this.ADIKda = 24;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        byte[] bArr;
        switch (this.ADIKda) {
            case 9:
                wd1 wd1Var = (wd1) l2rF0s4;
                md1 md1Var = xd1.f6rOkeW;
                if (wd1Var.yzolvGg.f6rOkeW == 32) {
                    return new kl1(wd1Var);
                }
                Analytics_BvM6dqV.QVd7WzeM("AesCmacKey size wrong, must be 32 bytes");
                return null;
            case 13:
                ij1 ij1Var = (ij1) l2rF0s4;
                if (PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
                    try {
                        return ok1.f6rOkeW(ij1Var);
                    } catch (GeneralSecurityException unused) {
                        byte[] whjgU = ij1Var.LyrUgTu.whjgU();
                        byte[] whjgU2 = ij1Var.wZgCypW.whjgU();
                        if (ij1Var.yzolvGg.f6rOkeW != w91.rGxYDgGQl) {
                            bArr = new byte[0];
                        } else {
                            bArr = new byte[]{0};
                        }
                        return new pk1(whjgU, whjgU2, bArr);
                    }
                }
                Analytics_BvM6dqV.QVd7WzeM("Can not use Ed25519 in FIPS-mode.");
                return null;
            default:
                return ll1.f6rOkeW((rj1) l2rF0s4);
        }
    }
}
