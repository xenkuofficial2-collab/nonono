package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_jBGSIfX {
    public static final CmMRVT UgSSdblux;
    public static final long ezDzCv6;
    public static final float f6rOkeW = EffectDef_VVuLd.VqSO4Lt;
    public static final float l844Z;
    public static final float ul9uLJUM;
    public static final float whjgU;

    static {
        float f = EffectDef_VVuLd.wZgCypW;
        whjgU = f;
        float f2 = EffectDef_VVuLd.yzolvGg;
        ezDzCv6 = EffectDef_ahYTF0COw.ezDzCv6(f, f2);
        EffectDef_ahYTF0COw.ezDzCv6(f2, f);
        ul9uLJUM = 6.0f;
        l844Z = 2.0f;
        UgSSdblux = new CmMRVT(cqSZc8.VqSO4Lt);
    }

    public static final void ezDzCv6(jQluvKfRB jqluvkfrb, xxxBs8 xxxbs8, boolean Ads_z, PoseTrack_GAL5vw gAL5vw, fz3a4 fz3a4Var, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_I5TUgJER i5TUgJER2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_GAL5vw gAL5vw2;
        int i3;
        PoseTrack_GAL5vw ul9uLJUM2;
        a9wpCYS.tGbU5au(409861960);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(jqluvkfrb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(fz3a4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER2) ? 1048576 : 524288;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                i3 = i2 & (-7169);
                ul9uLJUM2 = PoseTrack_Ecl51LNZV.ul9uLJUM(a9wpCYS);
            } else {
                a9wpCYS.VIhQS3();
                i3 = i2 & (-7169);
                ul9uLJUM2 = gAL5vw;
            }
            a9wpCYS.qLct9R1Ik();
            if (jqluvkfrb.f6rOkeW < 0) {
                Analytics_hLre3N.wZgCypW("steps should be >= 0");
                return;
            } else {
                int i4 = i3 >> 3;
                ul9uLJUM(xxxbs8, jqluvkfrb, Ads_z, fz3a4Var, i5TUgJER, i5TUgJER2, a9wpCYS, (i3 & 896) | (i4 & 14) | ((i3 << 3) & Token.DOT) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
                gAL5vw2 = ul9uLJUM2;
            }
        } else {
            a9wpCYS.VIhQS3();
            gAL5vw2 = gAL5vw;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new pTuosRS(jqluvkfrb, xxxbs8, Ads_z, gAL5vw2, fz3a4Var, i5TUgJER, i5TUgJER2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final float f, final dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, XDGk235gC xDGk235gC, int i, OeH2scV0n oeH2scV0n, PoseTrack_GAL5vw gAL5vw, fz3a4 fz3a4Var, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        int i4;
        dLG4I dlg4i2;
        xxxBs8 xxxbs82;
        int i5;
        boolean z2;
        XDGk235gC xDGk235gC2;
        int i6;
        int i7;
        int Ads_i8;
        OeH2scV0n oeH2scV0n2;
        PoseTrack_GAL5vw gAL5vw2;
        int UI_i9;
        int i10;
        final xxxBs8 xxxbs83;
        final boolean z3;
        final XDGk235gC xDGk235gC3;
        final int i11;
        final OeH2scV0n oeH2scV0n3;
        final PoseTrack_GAL5vw gAL5vw3;
        final fz3a4 fz3a4Var2;
        d1j8kzvbl v1apS;
        int i12;
        boolean Ads_z4;
        XDGk235gC xDGk235gC4;
        int i13;
        PoseTrack_GAL5vw gAL5vw4;
        fz3a4 fz3a4Var3;
        int i14;
        int i15;
        a9wpCYS.tGbU5au(-202044027);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            dlg4i2 = dlg4i;
            i4 |= a9wpCYS.ADIKda(dlg4i2) ? 32 : 16;
        } else {
            dlg4i2 = dlg4i;
        }
        int i16 = i3 & 4;
        if (i16 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            xxxbs82 = xxxbs8;
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                z2 = Ads_z;
                i4 |= a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024;
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        xDGk235gC2 = xDGk235gC;
                        if (a9wpCYS.HFMOOd6dn(xDGk235gC2)) {
                            i15 = 16384;
                            i4 |= i15;
                        }
                    } else {
                        xDGk235gC2 = xDGk235gC;
                    }
                    i15 = 8192;
                    i4 |= i15;
                } else {
                    xDGk235gC2 = xDGk235gC;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else if ((196608 & i2) == 0) {
                    i7 = i;
                    i4 |= a9wpCYS.l844Z(i7) ? 131072 : Parser.ARGC_LIMIT;
                    Ads_i8 = i3 & 64;
                    if (Ads_i8 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        oeH2scV0n2 = oeH2scV0n;
                        i4 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 1048576 : 524288;
                        if ((12582912 & i2) == 0) {
                            if ((i3 & Token.CATCH) == 0) {
                                gAL5vw2 = gAL5vw;
                                if (a9wpCYS.HFMOOd6dn(gAL5vw2)) {
                                    i14 = 8388608;
                                    i4 |= i14;
                                }
                            } else {
                                gAL5vw2 = gAL5vw;
                            }
                            i14 = 4194304;
                            i4 |= i14;
                        } else {
                            gAL5vw2 = gAL5vw;
                        }
                        UI_i9 = i4 | 100663296;
                        i10 = UI_i9;
                        if (a9wpCYS.EdgpIq(i10 & 1, (UI_i9 & 38347923) != 38347922)) {
                            a9wpCYS.nRQYckxJL();
                            if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                                if (i16 != 0) {
                                    xxxbs82 = Ag92vGOx1.f6rOkeW;
                                }
                                if (i5 != 0) {
                                    z2 = true;
                                }
                                if ((i3 & 16) != 0) {
                                    xDGk235gC2 = new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                    i10 &= -57345;
                                }
                                if (i6 != 0) {
                                    i7 = 0;
                                }
                                if (Ads_i8 != 0) {
                                    oeH2scV0n2 = null;
                                }
                                if ((i3 & Token.CATCH) != 0) {
                                    PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                                    gAL5vw2 = PoseTrack_Ecl51LNZV.ul9uLJUM(a9wpCYS);
                                    i12 = i10 & (-29360129);
                                } else {
                                    i12 = i10;
                                }
                                Object NypfFTf = a9wpCYS.NypfFTf();
                                if (NypfFTf == FIgRr.f6rOkeW) {
                                    NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
                                }
                                Ads_z4 = z2;
                                xDGk235gC4 = xDGk235gC2;
                                i13 = i7;
                                gAL5vw4 = gAL5vw2;
                                fz3a4Var3 = (fz3a4) NypfFTf;
                            } else {
                                a9wpCYS.VIhQS3();
                                i12 = (i3 & 16) != 0 ? i10 & (-57345) : i10;
                                if ((i3 & Token.CATCH) != 0) {
                                    i12 &= -29360129;
                                }
                                Ads_z4 = z2;
                                xDGk235gC4 = xDGk235gC2;
                                i13 = i7;
                                gAL5vw4 = gAL5vw2;
                                fz3a4Var3 = fz3a4Var;
                            }
                            a9wpCYS.qLct9R1Ik();
                            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(308249025, new PoseTrack_BrTaiNxp(fz3a4Var3, gAL5vw4, Ads_z4), a9wpCYS);
                            PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-1843234110, new PoseTrack_OVQN85(Ads_z4, gAL5vw4), a9wpCYS);
                            int i17 = i12 >> 6;
                            int i18 = (i12 & 14) | 905969664 | (i12 & Token.DOT) | (i12 & 896) | (i12 & 7168) | (i17 & 57344) | (i17 & 458752) | (i17 & 3670016) | ((i12 << 6) & 29360128);
                            int i19 = (i12 >> 12) & 14;
                            OeH2scV0n oeH2scV0n4 = oeH2scV0n2;
                            dLG4I dlg4i3 = dlg4i2;
                            xxxBs8 xxxbs84 = xxxbs82;
                            whjgU(f, dlg4i3, xxxbs84, Ads_z4, oeH2scV0n4, gAL5vw4, fz3a4Var3, i13, ABtCvv, ABtCvv2, xDGk235gC4, a9wpCYS, i18, i19);
                            gAL5vw3 = gAL5vw4;
                            fz3a4Var2 = fz3a4Var3;
                            i11 = i13;
                            xDGk235gC3 = xDGk235gC4;
                            oeH2scV0n3 = oeH2scV0n4;
                            z3 = Ads_z4;
                            xxxbs83 = xxxbs84;
                        } else {
                            a9wpCYS.VIhQS3();
                            xxxbs83 = xxxbs82;
                            z3 = z2;
                            xDGk235gC3 = xDGk235gC2;
                            i11 = i7;
                            oeH2scV0n3 = oeH2scV0n2;
                            gAL5vw3 = gAL5vw2;
                            fz3a4Var2 = fz3a4Var;
                        }
                        v1apS = a9wpCYS.v1apS();
                        if (v1apS != null) {
                            v1apS.ul9uLJUM = new HZG6iE9() { // from class: xMAglG
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    PoseTrack_jBGSIfX.f6rOkeW(f, dlg4i, xxxbs83, z3, xDGk235gC3, i11, oeH2scV0n3, gAL5vw3, fz3a4Var2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1), i3);
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    oeH2scV0n2 = oeH2scV0n;
                    if ((12582912 & i2) == 0) {
                    }
                    UI_i9 = i4 | 100663296;
                    i10 = UI_i9;
                    if (a9wpCYS.EdgpIq(i10 & 1, (UI_i9 & 38347923) != 38347922)) {
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS != null) {
                    }
                }
                i7 = i;
                Ads_i8 = i3 & 64;
                if (Ads_i8 == 0) {
                }
                oeH2scV0n2 = oeH2scV0n;
                if ((12582912 & i2) == 0) {
                }
                UI_i9 = i4 | 100663296;
                i10 = UI_i9;
                if (a9wpCYS.EdgpIq(i10 & 1, (UI_i9 & 38347923) != 38347922)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                }
            }
            z2 = Ads_z;
            if ((i2 & 24576) == 0) {
            }
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i7 = i;
            Ads_i8 = i3 & 64;
            if (Ads_i8 == 0) {
            }
            oeH2scV0n2 = oeH2scV0n;
            if ((12582912 & i2) == 0) {
            }
            UI_i9 = i4 | 100663296;
            i10 = UI_i9;
            if (a9wpCYS.EdgpIq(i10 & 1, (UI_i9 & 38347923) != 38347922)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        xxxbs82 = xxxbs8;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        z2 = Ads_z;
        if ((i2 & 24576) == 0) {
        }
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i7 = i;
        Ads_i8 = i3 & 64;
        if (Ads_i8 == 0) {
        }
        oeH2scV0n2 = oeH2scV0n;
        if ((12582912 & i2) == 0) {
        }
        UI_i9 = i4 | 100663296;
        i10 = UI_i9;
        if (a9wpCYS.EdgpIq(i10 & 1, (UI_i9 & 38347923) != 38347922)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static final float l844Z(float f, float f2, float f3, float[] fArr) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f4 = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f4);
            } else {
                float abs = Math.abs(AudioDecodeAAC_Merged.Nz1TwXGk(f2, f3, f4) - f);
                if (1 <= length) {
                    while (true) {
                        float f5 = fArr[i];
                        float abs2 = Math.abs(AudioDecodeAAC_Merged.Nz1TwXGk(f2, f3, f5) - f);
                        if (Float.compare(abs, abs2) > 0) {
                            f4 = f5;
                            abs = abs2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                valueOf = Float.valueOf(f4);
            }
        }
        return valueOf != null ? AudioDecodeAAC_Merged.Nz1TwXGk(f2, f3, valueOf.floatValue()) : f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ul9uLJUM(xxxBs8 xxxbs8, jQluvKfRB jqluvkfrb, boolean Ads_z, fz3a4 fz3a4Var, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_I5TUgJER i5TUgJER2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_I5TUgJER i5TUgJER3;
        PoseTrack_I5TUgJER i5TUgJER4;
        jQluvKfRB jqluvkfrb2;
        boolean z2;
        a9wpCYS.tGbU5au(898172835);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(jqluvkfrb) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(fz3a4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER2) ? 131072 : Parser.ARGC_LIMIT;
        }
        int i3 = i2;
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            boolean z3 = a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu) == bf7HG.AAWjF6fH;
            jqluvkfrb.AAWjF6fH = z3;
            DataModel_j7erPF j7erpf = jqluvkfrb.ul9uLJUM;
            m2OfPOg7 m2ofpog7 = jqluvkfrb.yzolvGg;
            boolean Ads_z4 = m2ofpog7 == m2OfPOg7.AAWjF6fH && z3;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = Ads_z ? PoseTrack_xSvDYbMr.whjgU(ag92vGOx1, jqluvkfrb, fz3a4Var, new PoseTrack_ZCUPcB58w(8, jqluvkfrb)) : ag92vGOx1;
            m2OfPOg7 m2ofpog72 = jqluvkfrb.yzolvGg;
            boolean booleanValue = ((Boolean) jqluvkfrb.LyrUgTu.getValue()).booleanValue();
            boolean ADIKda = a9wpCYS.ADIKda(jqluvkfrb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda || NypfFTf == ss1Var) {
                NypfFTf = new yzscE(jqluvkfrb, null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 xxxbs82 = whjgU2;
            xxxBs8 f6rOkeW2 = PoseTrack_l4BnaIu.f6rOkeW(ag92vGOx1, jqluvkfrb, m2ofpog72, Ads_z, fz3a4Var, booleanValue, (GDlMcAC) NypfFTf, Ads_z4, 32);
            TV5CW1MrM tV5CW1MrM = TV5CW1MrM.ADIKda;
            int i4 = 3;
            m2OfPOg7 m2ofpog73 = m2OfPOg7.ADIKda;
            xxxBs8 v1apS = m2ofpog7 == m2ofpog73 ? K1RHrz.v1apS(MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, tV5CW1MrM), 3) : K1RHrz.kYyJL6z(MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, tV5CW1MrM));
            tJZwnV tjzwnv = Foxmjk.f6rOkeW;
            xxxBs8 l844Z2 = xxxbs8.l844Z(MinimumInteractiveModifier.f6rOkeW);
            float f = whjgU;
            float f2 = f6rOkeW;
            float f3 = f2;
            if (m2ofpog7 != m2ofpog73) {
                f2 = f;
            }
            if (m2ofpog7 == m2ofpog73) {
                f3 = f;
            }
            xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(K1RHrz.yzolvGg(l844Z2, f2, f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12), false, new uMpvMK2yQ(Ads_z, jqluvkfrb, i4));
            XDGk235gC xDGk235gC = jqluvkfrb.ezDzCv6;
            xxxBs8 AAWjF6fH = androidx.compose.foundation.MediaCodec_X5PRUel.AAWjF6fH(PoseTrack_JJERC.f6rOkeW(f6rOkeW3.l844Z(m2ofpog7 == m2ofpog73 ? PoseTrack_vlos4B.whjgU : PoseTrack_vlos4B.f6rOkeW), true, new d4vKZKxX(j7erpf.HFMOOd6dn(), new PZx69Wt(((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue()), jqluvkfrb.f6rOkeW)), Ads_z, fz3a4Var);
            xxxBs8 xxxbs83 = v1apS;
            int i5 = jqluvkfrb.f6rOkeW;
            XDGk235gC xDGk235gC2 = jqluvkfrb.ezDzCv6;
            float HFMOOd6dn = j7erpf.HFMOOd6dn();
            dLG4I dlg4i = jqluvkfrb.l844Z;
            boolean z5 = Ads_z4;
            OeH2scV0n oeH2scV0n = jqluvkfrb.whjgU;
            if (i5 < 0) {
                Analytics_hLre3N.wZgCypW("steps should be >= 0");
                return;
            }
            int i6 = 3;
            jqluvkfrb2 = jqluvkfrb;
            xxxBs8 l844Z3 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.f6rOkeW(AAWjF6fH, new MEYFHGx(Ads_z, dlg4i, xDGk235gC2, i5, z5, HFMOOd6dn, oeH2scV0n)).l844Z(xxxbs82).l844Z(f6rOkeW2);
            boolean ADIKda2 = a9wpCYS.ADIKda(jqluvkfrb2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new PoseTrack_q5b6sw(i6, jqluvkfrb2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf2;
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z3);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7v);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            boolean ADIKda3 = a9wpCYS.ADIKda(jqluvkfrb2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf3 == ss1Var) {
                z2 = false;
                NypfFTf3 = new qkjsDCi(jqluvkfrb2, 0 == true ? 1 : 0);
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                z2 = false;
            }
            xxxBs8 l844Z4 = MediaCodec_X5PRUel.l844Z(xxxbs83, (dLG4I) NypfFTf3);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, z2);
            int YjE2wtb22 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z4);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb22))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb22, a9wpCYS, YjE2wtb22, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            int i7 = (i3 >> 3) & 14;
            i5TUgJER3 = i5TUgJER;
            i5TUgJER3.whjgU(jqluvkfrb2, a9wpCYS, Integer.valueOf(((i3 >> 9) & Token.DOT) | i7));
            a9wpCYS.VqSO4Lt(true);
            xxxBs8 ezDzCv62 = MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, TV5CW1MrM.AAWjF6fH);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int YjE2wtb23 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb23))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb23, a9wpCYS, YjE2wtb23, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
            i5TUgJER4 = i5TUgJER2;
            i5TUgJER4.whjgU(jqluvkfrb2, a9wpCYS, Integer.valueOf(((i3 >> 12) & Token.DOT) | i7));
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            i5TUgJER3 = i5TUgJER;
            i5TUgJER4 = i5TUgJER2;
            jqluvkfrb2 = jqluvkfrb;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new mfQtOocA6(xxxbs8, jqluvkfrb2, Ads_z, fz3a4Var, i5TUgJER3, i5TUgJER4, i);
        }
    }

    public static final void whjgU(final float f, final dLG4I dlg4i, final xxxBs8 xxxbs8, final boolean Ads_z, final OeH2scV0n oeH2scV0n, PoseTrack_GAL5vw gAL5vw, final fz3a4 fz3a4Var, final int i, final PoseTrack_I5TUgJER i5TUgJER, final PoseTrack_I5TUgJER i5TUgJER2, final XDGk235gC xDGk235gC, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        int i4;
        PoseTrack_GAL5vw gAL5vw2;
        fz3a4 fz3a4Var2;
        PoseTrack_I5TUgJER i5TUgJER3;
        int i5;
        a9wpCYS.tGbU5au(985901935);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            gAL5vw2 = gAL5vw;
            i4 |= a9wpCYS.HFMOOd6dn(gAL5vw2) ? 131072 : Parser.ARGC_LIMIT;
        } else {
            gAL5vw2 = gAL5vw;
        }
        if ((1572864 & i2) == 0) {
            fz3a4Var2 = fz3a4Var;
            i4 |= a9wpCYS.HFMOOd6dn(fz3a4Var2) ? 1048576 : 524288;
        } else {
            fz3a4Var2 = fz3a4Var;
        }
        if ((12582912 & i2) == 0) {
            i4 |= a9wpCYS.l844Z(i) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i5TUgJER3 = i5TUgJER;
            i4 |= a9wpCYS.ADIKda(i5TUgJER3) ? 67108864 : 33554432;
        } else {
            i5TUgJER3 = i5TUgJER;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= a9wpCYS.ADIKda(i5TUgJER2) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (a9wpCYS.HFMOOd6dn(xDGk235gC) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if (a9wpCYS.EdgpIq(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((i2 & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            boolean z2 = ((29360128 & i4) == 8388608) | ((((i5 & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(xDGk235gC)) || (i5 & 6) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new jQluvKfRB(f, i, oeH2scV0n, xDGk235gC);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            jQluvKfRB jqluvkfrb = (jQluvKfRB) NypfFTf;
            jqluvkfrb.whjgU = oeH2scV0n;
            jqluvkfrb.l844Z = dlg4i;
            jqluvkfrb.ul9uLJUM(f);
            int i6 = ((i4 >> 3) & 1008) | ((i4 >> 6) & 57344);
            int i7 = i4 >> 9;
            ezDzCv6(jqluvkfrb, xxxbs8, Ads_z, null, fz3a4Var2, i5TUgJER3, i5TUgJER2, a9wpCYS, i6 | (458752 & i7) | (i7 & 3670016));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final PoseTrack_GAL5vw gAL5vw3 = gAL5vw2;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: mMUpu
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i3);
                    PoseTrack_jBGSIfX.whjgU(f, dlg4i, xxxbs8, Ads_z, oeH2scV0n, gAL5vw3, fz3a4Var, i, i5TUgJER, i5TUgJER2, xDGk235gC, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }
}
