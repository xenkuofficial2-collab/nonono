package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_Ecl51LNZV {
    public static final float ezDzCv6;
    public static final PoseTrack_Ecl51LNZV f6rOkeW = new PoseTrack_Ecl51LNZV();
    public static final OEaAD ul9uLJUM;
    public static final float whjgU;

    static {
        float f = EffectDef_VVuLd.qLct9R1Ik;
        whjgU = f;
        ezDzCv6 = f;
        ul9uLJUM = Z4fwu.f6rOkeW();
    }

    public static PoseTrack_GAL5vw HFMOOd6dn(AuZolZg1 auZolZg1) {
        PoseTrack_GAL5vw gAL5vw = auZolZg1.tGbU5au;
        if (gAL5vw != null) {
            return gAL5vw;
        }
        long ezDzCv62 = frhJOs.ezDzCv6(auZolZg1, EffectDef_VVuLd.ETXmI);
        h7SNN h7snn = EffectDef_VVuLd.l844Z;
        long ezDzCv63 = frhJOs.ezDzCv6(auZolZg1, h7snn);
        h7SNN h7snn2 = EffectDef_VVuLd.K9OlLG;
        long ezDzCv64 = frhJOs.ezDzCv6(auZolZg1, h7snn2);
        long ezDzCv65 = frhJOs.ezDzCv6(auZolZg1, h7snn2);
        long ezDzCv66 = frhJOs.ezDzCv6(auZolZg1, h7snn);
        long LjzdkTaiR = Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_VVuLd.pCMOplmOO), EffectDef_VVuLd.ADIKda), auZolZg1.K9OlLG);
        h7SNN h7snn3 = EffectDef_VVuLd.UgSSdblux;
        long ezDzCv67 = frhJOs.ezDzCv6(auZolZg1, h7snn3);
        float f = EffectDef_VVuLd.HFMOOd6dn;
        long ezDzCv68 = FLGa5.ezDzCv6(ezDzCv67, f);
        h7SNN h7snn4 = EffectDef_VVuLd.AAWjF6fH;
        long ezDzCv69 = frhJOs.ezDzCv6(auZolZg1, h7snn4);
        float f2 = EffectDef_VVuLd.QVd7WzeM;
        PoseTrack_GAL5vw gAL5vw2 = new PoseTrack_GAL5vw(ezDzCv62, ezDzCv63, ezDzCv64, ezDzCv65, ezDzCv66, LjzdkTaiR, ezDzCv68, FLGa5.ezDzCv6(ezDzCv69, f2), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn4), f2), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn3), f));
        auZolZg1.tGbU5au = gAL5vw2;
        return gAL5vw2;
    }

    public static void UgSSdblux(GH189hEdB gH189hEdB, m2OfPOg7 m2ofpog7, long j, long j2, long j3, float f, float f2) {
        BseKmlQs bseKmlQs;
        long floatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
        if (m2ofpog7 == m2OfPOg7.ADIKda) {
            float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            G47j96X ezDzCv62 = PoseTrack_RG1xsfDXV.ezDzCv6(j, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
            bseKmlQs = new BseKmlQs(ezDzCv62.f6rOkeW, ezDzCv62.whjgU, ezDzCv62.ezDzCv6, ezDzCv62.ul9uLJUM, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits2);
        } else {
            float intBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
            float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            G47j96X ezDzCv63 = PoseTrack_RG1xsfDXV.ezDzCv6(j, (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32));
            bseKmlQs = new BseKmlQs(ezDzCv63.f6rOkeW, ezDzCv63.whjgU, ezDzCv63.ezDzCv6, ezDzCv63.ul9uLJUM, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits);
        }
        OEaAD oEaAD = ul9uLJUM;
        OEaAD.ul9uLJUM(oEaAD, bseKmlQs);
        GH189hEdB.vw9q9qHLp(gH189hEdB, oEaAD, j3, TimelineKeyframeEngine.ezDzCv6, null, 60);
        oEaAD.yzolvGg();
    }

    public static PoseTrack_GAL5vw l844Z(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j9;
        long j10;
        long j11 = (i & 4) != 0 ? FLGa5.yzolvGg : j3;
        long j12 = (i & 16) != 0 ? FLGa5.yzolvGg : j5;
        long j13 = (i & 32) != 0 ? FLGa5.yzolvGg : j6;
        long j14 = (i & 64) != 0 ? FLGa5.yzolvGg : j7;
        long j15 = FLGa5.yzolvGg;
        long j16 = (i & 256) != 0 ? j15 : j8;
        PoseTrack_GAL5vw HFMOOd6dn = HFMOOd6dn((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW));
        if (j != 16) {
            j10 = j;
            j9 = 16;
        } else {
            j9 = 16;
            j10 = HFMOOd6dn.f6rOkeW;
        }
        long j17 = j2 != j9 ? j2 : HFMOOd6dn.whjgU;
        if (j11 == j9) {
            j11 = HFMOOd6dn.ezDzCv6;
        }
        long j18 = j11;
        long j19 = j4 != j9 ? j4 : HFMOOd6dn.ul9uLJUM;
        if (j12 == j9) {
            j12 = HFMOOd6dn.l844Z;
        }
        long j20 = j12;
        if (j13 == j9) {
            j13 = HFMOOd6dn.UgSSdblux;
        }
        long DataModel_j21 = j13;
        if (j14 == j9) {
            j14 = HFMOOd6dn.HFMOOd6dn;
        }
        long j22 = j14;
        long j23 = j15 != j9 ? j15 : HFMOOd6dn.pCMOplmOO;
        if (j16 == j9) {
            j16 = HFMOOd6dn.ADIKda;
        }
        long j24 = j16;
        if (j15 == j9) {
            j15 = HFMOOd6dn.AAWjF6fH;
        }
        return new PoseTrack_GAL5vw(j10, j17, j18, j19, j20, DataModel_j21, j22, j23, j24, j15);
    }

    public static PoseTrack_GAL5vw ul9uLJUM(PoseTrack_A9wpCYS a9wpCYS) {
        return HFMOOd6dn((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW));
    }

    public final void ezDzCv6(final jQluvKfRB jqluvkfrb, final xxxBs8 xxxbs8, final boolean Ads_z, final PoseTrack_GAL5vw gAL5vw, final HZG6iE9 hZG6iE9, final GDlMcAC gDlMcAC, final float f, final float f2, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        float f3;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS2;
        long j;
        long j2;
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(133396521);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(jqluvkfrb) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(Float.NaN) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(gAL5vw) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE9) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i3 |= a9wpCYS.ADIKda(gDlMcAC) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            f3 = f;
            i3 |= a9wpCYS.ul9uLJUM(f3) ? 8388608 : 4194304;
        } else {
            f3 = f;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(f2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(false) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS.pCMOplmOO(false) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            final long f6rOkeW2 = gAL5vw.f6rOkeW(Ads_z, false);
            long f6rOkeW3 = gAL5vw.f6rOkeW(Ads_z, true);
            if (Ads_z) {
                j = f6rOkeW3;
                j2 = gAL5vw.l844Z;
            } else {
                j = f6rOkeW3;
                j2 = gAL5vw.AAWjF6fH;
            }
            long j3 = Ads_z ? gAL5vw.ezDzCv6 : gAL5vw.pCMOplmOO;
            xxxBs8 ezDzCv62 = jqluvkfrb.yzolvGg == m2OfPOg7.ADIKda ? K1RHrz.ezDzCv6(K1RHrz.rj2oTU(xxxbs8, PoseTrack_jBGSIfX.f6rOkeW), 1.0f) : K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(xxxbs8, 1.0f), PoseTrack_jBGSIfX.f6rOkeW);
            int i5 = i3 & Token.DOT;
            int i6 = i3;
            boolean ADIKda = (i5 == 32) | a9wpCYS.ADIKda(jqluvkfrb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda || NypfFTf == ss1Var) {
                NypfFTf = new PoseTrack_YaAnWTbN(11, jqluvkfrb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 l844Z = ezDzCv62.l844Z(MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, (GDlMcAC) NypfFTf));
            boolean ADIKda2 = ((i6 & 29360128) == 8388608) | (i5 == 32) | a9wpCYS.ADIKda(jqluvkfrb) | a9wpCYS.UgSSdblux(f6rOkeW2) | a9wpCYS.UgSSdblux(j) | a9wpCYS.UgSSdblux(j2) | a9wpCYS.UgSSdblux(j3) | ((i6 & 234881024) == 67108864) | ((i6 & 458752) == 131072) | ((i6 & 3670016) == 1048576) | ((i6 & 1879048192) == 536870912) | ((i4 & 14) == 4);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == ss1Var) {
                final long j4 = j3;
                a9wpCYS2 = a9wpCYS;
                final long j5 = j2;
                xxxbs82 = l844Z;
                final float f4 = f3;
                final long j6 = j;
                dLG4I dlg4i = new dLG4I() { // from class: fxKMu0
                    /* JADX WARN: Removed duplicated region for block: B:62:0x023f  */
                    @Override // defpackage.dLG4I
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj) {
                        float JYycKj;
                        long j7;
                        long l844Z2;
                        float f5;
                        m2OfPOg7 m2ofpog7;
                        float f6;
                        char c;
                        HZG6iE9 hZG6iE92;
                        float UI_f7;
                        float f8;
                        long floatToRawIntBits;
                        int floatToRawIntBits2;
                        long j8;
                        long floatToRawIntBits3;
                        int floatToRawIntBits4;
                        GH189hEdB gH189hEdB;
                        m2OfPOg7 m2ofpog72;
                        long floatToRawIntBits5;
                        int floatToRawIntBits6;
                        long j9;
                        long floatToRawIntBits7;
                        int floatToRawIntBits8;
                        GH189hEdB gH189hEdB2;
                        long floatToRawIntBits9;
                        int floatToRawIntBits10;
                        long j10;
                        long floatToRawIntBits11;
                        int floatToRawIntBits12;
                        long floatToRawIntBits13;
                        float JYycKj2;
                        float JYycKj3;
                        GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                        boolean whjgU2 = zoc2E.whjgU(Float.NaN, Float.NaN);
                        m2OfPOg7 m2ofpog73 = m2OfPOg7.ADIKda;
                        jQluvKfRB jqluvkfrb2 = jQluvKfRB.this;
                        if (whjgU2) {
                            JYycKj = (jqluvkfrb2.yzolvGg == m2ofpog73 ? Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) : Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L))) / 2.0f;
                        } else {
                            JYycKj = gH189hEdB3.JYycKj(Float.NaN);
                        }
                        PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                        float[] fArr = jqluvkfrb2.HFMOOd6dn;
                        float ezDzCv63 = jqluvkfrb2.ezDzCv6();
                        int i7 = 0;
                        float UhKhm3qDn = gH189hEdB3.UhKhm3qDn(0);
                        float UhKhm3qDn2 = gH189hEdB3.UhKhm3qDn(0);
                        float UhKhm3qDn3 = gH189hEdB3.UhKhm3qDn(jqluvkfrb2.QVd7WzeM.HFMOOd6dn());
                        float UhKhm3qDn4 = gH189hEdB3.UhKhm3qDn(jqluvkfrb2.ETXmI.HFMOOd6dn());
                        float A05T2PMh = gH189hEdB3.A05T2PMh(JYycKj);
                        m2OfPOg7 m2ofpog74 = jqluvkfrb2.yzolvGg;
                        boolean z2 = m2ofpog74 == m2ofpog73;
                        boolean z3 = gH189hEdB3.getLayoutDirection() == bf7HG.AAWjF6fH;
                        boolean Ads_z4 = z3 && !z2;
                        float JYycKj4 = gH189hEdB3.JYycKj(A05T2PMh);
                        if (z2) {
                            j7 = 4294967295L;
                            l844Z2 = gH189hEdB3.l844Z() & 4294967295L;
                        } else {
                            j7 = 4294967295L;
                            l844Z2 = gH189hEdB3.l844Z() >> 32;
                        }
                        float intBitsToFloat = Float.intBitsToFloat((int) l844Z2);
                        if (EffectDef_kpF3wsvz.kYyJL6z(TimelineKeyframeEngine.ezDzCv6, vgE25n5N.bZnQgG(fArr)) || EffectDef_kpF3wsvz.kYyJL6z(TimelineKeyframeEngine.ezDzCv6, vgE25n5N.Kw4VCW3(fArr))) {
                        }
                        float whjgU3 = (fArr.length == 0 || (EffectDef_kpF3wsvz.kYyJL6z(ezDzCv63, vgE25n5N.bZnQgG(fArr)) || EffectDef_kpF3wsvz.kYyJL6z(ezDzCv63, vgE25n5N.Kw4VCW3(fArr)))) ? v9PYFr2V.whjgU(intBitsToFloat, TimelineKeyframeEngine.ezDzCv6, ezDzCv63, TimelineKeyframeEngine.ezDzCv6) : (((intBitsToFloat - TimelineKeyframeEngine.ezDzCv6) - (JYycKj4 * 2.0f)) * ezDzCv63) + TimelineKeyframeEngine.ezDzCv6 + JYycKj4;
                        int length = fArr.length;
                        float JYycKj5 = gH189hEdB3.JYycKj(f2);
                        float Ads_f9 = f4;
                        if (Float.compare(Ads_f9, TimelineKeyframeEngine.ezDzCv6) > 0) {
                            if (z2) {
                                gH189hEdB3.JYycKj(UhKhm3qDn2);
                                gH189hEdB3.JYycKj(Ads_f9);
                                JYycKj2 = gH189hEdB3.JYycKj(UhKhm3qDn4) / 2.0f;
                                JYycKj3 = gH189hEdB3.JYycKj(Ads_f9);
                            } else {
                                gH189hEdB3.JYycKj(UhKhm3qDn);
                                gH189hEdB3.JYycKj(Ads_f9);
                                JYycKj2 = gH189hEdB3.JYycKj(UhKhm3qDn3) / 2.0f;
                                JYycKj3 = gH189hEdB3.JYycKj(Ads_f9);
                            }
                            f5 = JYycKj3 + JYycKj2;
                        } else {
                            f5 = 0.0f;
                        }
                        long K54fJgGL = gH189hEdB3.K54fJgGL();
                        Float.intBitsToFloat((int) (z2 ? K54fJgGL & j7 : K54fJgGL >> 32));
                        float f10 = (intBitsToFloat - f5) - JYycKj4;
                        HZG6iE9 hZG6iE93 = hZG6iE9;
                        if (whjgU3 < f10) {
                            float f11 = Ads_z4 ? JYycKj4 : JYycKj5;
                            float f12 = Ads_z4 ? JYycKj5 : JYycKj4;
                            float f13 = whjgU3 + f5;
                            float f14 = intBitsToFloat - f13;
                            if (z2) {
                                floatToRawIntBits7 = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
                                floatToRawIntBits8 = Float.floatToRawIntBits(f13);
                                f6 = 0.0f;
                                c = ' ';
                            } else {
                                f6 = 0.0f;
                                c = ' ';
                                if (z3) {
                                    floatToRawIntBits7 = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
                                    floatToRawIntBits8 = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
                                } else {
                                    floatToRawIntBits7 = Float.floatToRawIntBits(f13);
                                    floatToRawIntBits8 = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
                                }
                            }
                            long j11 = (floatToRawIntBits7 << c) | (floatToRawIntBits8 & j7);
                            if (z2) {
                                floatToRawIntBits9 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> c)));
                                gH189hEdB2 = gH189hEdB3;
                                j10 = Float.floatToRawIntBits(f14);
                            } else {
                                gH189hEdB2 = gH189hEdB3;
                                if (z3) {
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> c)) - f13;
                                    float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & j7));
                                    floatToRawIntBits9 = Float.floatToRawIntBits(intBitsToFloat2);
                                    floatToRawIntBits10 = Float.floatToRawIntBits(intBitsToFloat3);
                                } else {
                                    float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & j7));
                                    floatToRawIntBits9 = Float.floatToRawIntBits(f14);
                                    floatToRawIntBits10 = Float.floatToRawIntBits(intBitsToFloat4);
                                }
                                j10 = floatToRawIntBits10;
                            }
                            long j12 = (j10 & j7) | (floatToRawIntBits9 << c);
                            m2ofpog7 = m2ofpog74;
                            gH189hEdB3 = gH189hEdB2;
                            hZG6iE92 = hZG6iE93;
                            PoseTrack_Ecl51LNZV.UgSSdblux(gH189hEdB3, m2ofpog7, j11, j12, f6rOkeW2, f11, f12);
                            if (z2) {
                                floatToRawIntBits11 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() >> c)));
                                floatToRawIntBits12 = Float.floatToRawIntBits(intBitsToFloat - JYycKj4);
                            } else if (z3) {
                                floatToRawIntBits13 = (Float.floatToRawIntBits(JYycKj4) << c) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() & j7))) & j7);
                                if (hZG6iE92 != null) {
                                    hZG6iE92.invoke(gH189hEdB3, new GXIrryl0(floatToRawIntBits13));
                                }
                            } else {
                                float intBitsToFloat5 = Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() & j7));
                                floatToRawIntBits11 = Float.floatToRawIntBits(intBitsToFloat - JYycKj4);
                                floatToRawIntBits12 = Float.floatToRawIntBits(intBitsToFloat5);
                            }
                            floatToRawIntBits13 = (floatToRawIntBits12 & j7) | (floatToRawIntBits11 << c);
                            if (hZG6iE92 != null) {
                            }
                        } else {
                            m2ofpog7 = m2ofpog74;
                            f6 = 0.0f;
                            c = ' ';
                            hZG6iE92 = hZG6iE93;
                        }
                        float f15 = whjgU3 - f5;
                        float f16 = !Ads_z4 ? JYycKj4 : JYycKj5;
                        float f17 = Ads_z4 ? JYycKj4 : JYycKj5;
                        float f18 = Ads_z4 ? f15 : f15 - f6;
                        if (f18 > f16) {
                            if (z2) {
                                floatToRawIntBits3 = Float.floatToRawIntBits(f6);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f6);
                            } else if (z3) {
                                floatToRawIntBits3 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> c)) - f15);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f6);
                            } else {
                                floatToRawIntBits3 = Float.floatToRawIntBits(f6);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f6);
                            }
                            long j13 = (floatToRawIntBits3 << c) | (floatToRawIntBits4 & j7);
                            if (z2) {
                                gH189hEdB = gH189hEdB3;
                                m2ofpog72 = m2ofpog7;
                                j9 = (Float.floatToRawIntBits(f18) & j7) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> c))) << c);
                            } else {
                                gH189hEdB = gH189hEdB3;
                                m2ofpog72 = m2ofpog7;
                                if (z3) {
                                    float intBitsToFloat6 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & j7));
                                    floatToRawIntBits5 = Float.floatToRawIntBits(f15);
                                    floatToRawIntBits6 = Float.floatToRawIntBits(intBitsToFloat6);
                                } else {
                                    float intBitsToFloat7 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & j7));
                                    floatToRawIntBits5 = Float.floatToRawIntBits(f18);
                                    floatToRawIntBits6 = Float.floatToRawIntBits(intBitsToFloat7);
                                }
                                j9 = (floatToRawIntBits5 << c) | (floatToRawIntBits6 & j7);
                            }
                            long j14 = j9;
                            gH189hEdB3 = gH189hEdB;
                            PoseTrack_Ecl51LNZV.UgSSdblux(gH189hEdB3, m2ofpog72, j13, j14, j6, f16, f17);
                        }
                        float f19 = f6 + JYycKj4;
                        float f20 = intBitsToFloat - JYycKj4;
                        float f21 = whjgU3 - f5;
                        float f22 = whjgU3 + f5;
                        int length2 = fArr.length;
                        int Ads_i8 = 0;
                        while (i7 < length2) {
                            float f23 = fArr[i7];
                            int UI_i9 = Ads_i8 + 1;
                            if (hZG6iE92 == null || Ads_i8 != fArr.length - 1) {
                                float Nz1TwXGk = AudioDecodeAAC_Merged.Nz1TwXGk(f19, f20, f23);
                                if (Nz1TwXGk < f21 || Nz1TwXGk > f22) {
                                    if (z2) {
                                        floatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() >> c)));
                                        UI_f7 = f19;
                                        f8 = f21;
                                        j8 = Float.floatToRawIntBits(Nz1TwXGk);
                                    } else {
                                        UI_f7 = f19;
                                        f8 = f21;
                                        if (z3) {
                                            float intBitsToFloat8 = Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> c)) - Nz1TwXGk;
                                            float intBitsToFloat9 = Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() & j7));
                                            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat8);
                                            floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat9);
                                        } else {
                                            float intBitsToFloat10 = Float.intBitsToFloat((int) (gH189hEdB3.K54fJgGL() & j7));
                                            floatToRawIntBits = Float.floatToRawIntBits(Nz1TwXGk);
                                            floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat10);
                                        }
                                        j8 = floatToRawIntBits2;
                                    }
                                    gDlMcAC.whjgU(gH189hEdB3, new GXIrryl0((j8 & j7) | (floatToRawIntBits << c)), new FLGa5((Nz1TwXGk < f6 || Nz1TwXGk > f15) ? j5 : j4));
                                    i7++;
                                    Ads_i8 = UI_i9;
                                    f19 = UI_f7;
                                    f21 = f8;
                                }
                            }
                            UI_f7 = f19;
                            f8 = f21;
                            i7++;
                            Ads_i8 = UI_i9;
                            f19 = UI_f7;
                            f21 = f8;
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS2.IlzY9q(dlg4i);
                NypfFTf2 = dlg4i;
            } else {
                a9wpCYS2 = a9wpCYS;
                xxxbs82 = l844Z;
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf2, a9wpCYS2, 0);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: BUN3vO
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    PoseTrack_Ecl51LNZV.this.ezDzCv6(jqluvkfrb, xxxbs8, Ads_z, gAL5vw, hZG6iE9, gDlMcAC, f, f2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), PoseTrack_m6rBuRHqC.YjE2wtb2(i2));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public final void f6rOkeW(fz3a4 fz3a4Var, xxxBs8 xxxbs8, PoseTrack_GAL5vw gAL5vw, boolean Ads_z, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        long j2;
        long j3;
        xxxBs8 xxxbs83;
        a9wpCYS.tGbU5au(-290277409);
        int i2 = 2;
        int i3 = i | (a9wpCYS.HFMOOd6dn(fz3a4Var) ? 4 : 2) | 48 | (a9wpCYS.HFMOOd6dn(gAL5vw) ? 256 : Token.CATCH) | (a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024) | 24576;
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                j3 = PoseTrack_jBGSIfX.ezDzCv6;
                xxxbs83 = Ag92vGOx1.f6rOkeW;
            } else {
                a9wpCYS.VIhQS3();
                xxxbs83 = xxxbs8;
                j3 = j;
            }
            a9wpCYS.qLct9R1Ik();
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = new DataModel_ku1nCC8J();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) NypfFTf;
            boolean z2 = (i3 & 14) == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new H7kcbwTI(fz3a4Var, ku1ncc8j, null, i2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, fz3a4Var);
            long floatToRawIntBits = !ku1ncc8j.isEmpty() ? (Float.floatToRawIntBits(Z6fZ8Q.whjgU(j3) / 2.0f) << 32) | (Float.floatToRawIntBits(Z6fZ8Q.f6rOkeW(j3)) & 4294967295L) : j3;
            FillElement fillElement = K1RHrz.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.MediaCodec_X5PRUel.QVd7WzeM(K1RHrz.K9OlLG(xxxbs83, Z6fZ8Q.whjgU(floatToRawIntBits), Z6fZ8Q.f6rOkeW(floatToRawIntBits)), fz3a4Var), Ads_z ? gAL5vw.f6rOkeW : gAL5vw.UgSSdblux, dFlWMLlNw.f6rOkeW(EffectDef_VVuLd.LyrUgTu, a9wpCYS)));
            j2 = j3;
            xxxbs82 = xxxbs83;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            j2 = j;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ZxDFzM(this, fz3a4Var, xxxbs82, gAL5vw, Ads_z, j2, i);
        }
    }

    public final void whjgU(final jQluvKfRB jqluvkfrb, xxxBs8 xxxbs8, final boolean Ads_z, final PoseTrack_GAL5vw gAL5vw, HZG6iE9 hZG6iE9, GDlMcAC gDlMcAC, float f, float f2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        final xxxBs8 xxxbs82;
        final HZG6iE9 hZG6iE92;
        final GDlMcAC gDlMcAC2;
        final float f3;
        final float f4;
        int i3;
        HZG6iE9 hZG6iE93;
        float f5;
        GDlMcAC gDlMcAC3;
        xxxBs8 xxxbs83;
        float f6;
        a9wpCYS.tGbU5au(49984771);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(jqluvkfrb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(gAL5vw) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = i4 | 14352384;
        if ((100663296 & i) == 0) {
            i5 |= a9wpCYS.HFMOOd6dn(this) ? 67108864 : 33554432;
        }
        if (a9wpCYS.EdgpIq(i5 & 1, (38347923 & i5) != 38347922)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                boolean z2 = ((((i5 & 7168) ^ 3072) > 2048 && a9wpCYS.HFMOOd6dn(gAL5vw)) || (i5 & 3072) == 2048) | ((i5 & 896) == 256);
                Object NypfFTf = a9wpCYS.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (z2 || NypfFTf == ss1Var) {
                    NypfFTf = new EffectDef_usEymCAlp(gAL5vw, Ads_z, 7);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                HZG6iE9 hZG6iE94 = (HZG6iE9) NypfFTf;
                i3 = i5 & (-57345);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = PoseTrack_Bzea5.K9OlLG;
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                float UI_f7 = PoseTrack_jBGSIfX.ul9uLJUM;
                hZG6iE93 = hZG6iE94;
                f5 = PoseTrack_jBGSIfX.l844Z;
                gDlMcAC3 = (GDlMcAC) NypfFTf2;
                xxxbs83 = Ag92vGOx1.f6rOkeW;
                f6 = UI_f7;
            } else {
                a9wpCYS.VIhQS3();
                i3 = i5 & (-57345);
                xxxbs83 = xxxbs8;
                hZG6iE93 = hZG6iE9;
                gDlMcAC3 = gDlMcAC;
                f6 = f;
                f5 = f2;
            }
            a9wpCYS.qLct9R1Ik();
            int i6 = i3 << 3;
            ezDzCv6(jqluvkfrb, xxxbs83, Ads_z, gAL5vw, hZG6iE93, gDlMcAC3, f6, f5, a9wpCYS, 805306416 | (i3 & 14) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (3670016 & i6) | (29360128 & i6) | (i6 & 234881024), ((i3 >> 21) & Token.DOT) | 6);
            xxxbs82 = xxxbs83;
            f4 = f5;
            f3 = f6;
            gDlMcAC2 = gDlMcAC3;
            hZG6iE92 = hZG6iE93;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            hZG6iE92 = hZG6iE9;
            gDlMcAC2 = gDlMcAC;
            f3 = f;
            f4 = f2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: KTAvx9dBB
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    PoseTrack_Ecl51LNZV.this.whjgU(jqluvkfrb, xxxbs82, Ads_z, gAL5vw, hZG6iE92, gDlMcAC2, f3, f4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }
}
