package defpackage;

import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class bXf5na {
    public static final Eq1ja f6rOkeW = new Eq1ja(14, true);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(boolean Ads_z, final OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, long j, i54hsDt i54hsdt, Eq1ja eq1ja, QSmcwHoKz qSmcwHoKz, long j2, float f, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        final boolean z2;
        int i3;
        OeH2scV0n oeH2scV0n2;
        xxxBs8 xxxbs82;
        long j3;
        int i4;
        final long j4;
        final float f2;
        final xxxBs8 xxxbs83;
        final long j5;
        final i54hsDt i54hsdt2;
        final Eq1ja eq1ja2;
        final QSmcwHoKz qSmcwHoKz2;
        d1j8kzvbl v1apS;
        int i5;
        Eq1ja eq1ja3;
        xxxBs8 xxxbs84;
        i54hsDt i54hsdt3;
        long j6;
        float f3;
        QSmcwHoKz qSmcwHoKz3;
        int i6;
        a9wpCYS.tGbU5au(1725609375);
        if ((i & 6) == 0) {
            z2 = Ads_z;
            i3 = (a9wpCYS.pCMOplmOO(z2) ? 4 : 2) | i;
        } else {
            z2 = Ads_z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            oeH2scV0n2 = oeH2scV0n;
            i3 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 32 : 16;
        } else {
            oeH2scV0n2 = oeH2scV0n;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
            int Ads_i8 = i3 | 3072;
            if ((i & 24576) == 0) {
                Ads_i8 = i3 | 11264;
            }
            int UI_i9 = 196608 | Ads_i8;
            if ((1572864 & i) == 0) {
                UI_i9 = 720896 | Ads_i8;
            }
            if ((12582912 & i) != 0) {
                if ((i2 & Token.CATCH) == 0) {
                    j3 = j2;
                    if (a9wpCYS.UgSSdblux(j3)) {
                        i6 = 8388608;
                        UI_i9 |= i6;
                    }
                } else {
                    j3 = j2;
                }
                i6 = 4194304;
                UI_i9 |= i6;
            } else {
                j3 = j2;
            }
            i4 = UI_i9 | 905969664;
            int i10 = 0;
            if (a9wpCYS.EdgpIq(i4 & 1, (306783379 & i4) == 306783378)) {
                a9wpCYS.VIhQS3();
                j4 = j;
                f2 = f;
                xxxbs83 = xxxbs82;
                j5 = j3;
                i54hsdt2 = i54hsdt;
                eq1ja2 = eq1ja;
                qSmcwHoKz2 = qSmcwHoKz;
            } else {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                    xxxBs8 xxxbs85 = i7 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                    j4 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                    i54hsDt QVd7WzeM = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
                    float f4 = qX1wcO2Z.f6rOkeW;
                    QSmcwHoKz f6rOkeW2 = dFlWMLlNw.f6rOkeW(AudioDecodeAAC_Merged.l844Z, a9wpCYS);
                    int i11 = i4 & (-3727361);
                    if ((i2 & Token.CATCH) != 0) {
                        j3 = frhJOs.ul9uLJUM(AudioDecodeAAC_Merged.ezDzCv6, a9wpCYS);
                        i5 = i4 & (-33087489);
                    } else {
                        i5 = i11;
                    }
                    float f5 = qX1wcO2Z.f6rOkeW;
                    eq1ja3 = f6rOkeW;
                    xxxbs84 = xxxbs85;
                    i54hsdt3 = QVd7WzeM;
                    j6 = j3;
                    f3 = f5;
                    qSmcwHoKz3 = f6rOkeW2;
                } else {
                    a9wpCYS.VIhQS3();
                    int i12 = i4 & (-3727361);
                    if ((i2 & Token.CATCH) != 0) {
                        i12 = i4 & (-33087489);
                    }
                    i54hsdt3 = i54hsdt;
                    eq1ja3 = eq1ja;
                    qSmcwHoKz3 = qSmcwHoKz;
                    f3 = f;
                    i5 = i12;
                    xxxbs84 = xxxbs82;
                    j6 = j3;
                    j4 = j;
                }
                a9wpCYS.qLct9R1Ik();
                Object NypfFTf = a9wpCYS.NypfFTf();
                Object obj = FIgRr.f6rOkeW;
                if (NypfFTf == obj) {
                    NypfFTf = new GrIF41zF(Boolean.FALSE);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                GrIF41zF grIF41zF = (GrIF41zF) NypfFTf;
                grIF41zF.f6rOkeW(Boolean.valueOf(z2));
                if (((Boolean) grIF41zF.whjgU.getValue()).booleanValue() || ((Boolean) grIF41zF.ezDzCv6.getValue()).booleanValue()) {
                    a9wpCYS.rinpGNjq6(1165905588);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == obj) {
                        NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(new FdqY23(FdqY23.whjgU));
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
                    RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(rIs4oPKOG) | ((i5 & 7168) == 2048);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn || NypfFTf3 == obj) {
                        NypfFTf3 = new sMeQNU1NR(j4, rIs4oPKOG, new PoseTrack_xiegq(bcoboemnl, i10));
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    PoseTrack_M5fnhTK.f6rOkeW((sMeQNU1NR) NypfFTf3, oeH2scV0n2, eq1ja3, EffectDef_ahYTF0COw.ABtCvv(-917492520, new D9Igfca2(xxxbs84, grIF41zF, bcoboemnl, i54hsdt3, qSmcwHoKz3, j6, f3, i5TUgJER), a9wpCYS), a9wpCYS, ((i5 >> 9) & 896) | (i5 & Token.DOT) | 3072, 0);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(1166965571);
                    a9wpCYS.VqSO4Lt(false);
                }
                eq1ja2 = eq1ja3;
                xxxbs83 = xxxbs84;
                i54hsdt2 = i54hsdt3;
                qSmcwHoKz2 = qSmcwHoKz3;
                j5 = j6;
                f2 = f3;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: mbGl9Lg
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                        bXf5na.f6rOkeW(z2, oeH2scV0n, xxxbs83, j4, i54hsdt2, eq1ja2, qSmcwHoKz2, j5, f2, i5TUgJER, (PoseTrack_A9wpCYS) obj2, YjE2wtb2, i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        xxxbs82 = xxxbs8;
        int i82 = i3 | 3072;
        if ((i & 24576) == 0) {
        }
        int i92 = 196608 | i82;
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) != 0) {
        }
        i4 = i92 | 905969664;
        int i102 = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (306783379 & i4) == 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(PoseTrack_I5TUgJER i5TUgJER, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, boolean Ads_z, EDfeZl eDfeZl, zFzmRRpJ zfzmrrpj, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        OeH2scV0n oeH2scV0n2;
        xxxBs8 xxxbs82;
        int i4;
        HZG6iE9 hZG6iE93;
        int i5;
        HZG6iE9 hZG6iE94;
        int i6;
        boolean z2;
        int i7;
        zFzmRRpJ zfzmrrpj2;
        int Ads_i8;
        EDfeZl eDfeZl2;
        xxxBs8 xxxbs83;
        HZG6iE9 hZG6iE95;
        HZG6iE9 hZG6iE96;
        boolean z3;
        zFzmRRpJ zfzmrrpj3;
        d1j8kzvbl v1apS;
        xxxBs8 xxxbs84;
        int UI_i9;
        HZG6iE9 hZG6iE97;
        EDfeZl eDfeZl3;
        boolean Ads_z4;
        zFzmRRpJ zfzmrrpj4;
        HZG6iE9 hZG6iE98;
        a9wpCYS.tGbU5au(-532959117);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(i5TUgJER) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            oeH2scV0n2 = oeH2scV0n;
            i3 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 32 : 16;
        } else {
            oeH2scV0n2 = oeH2scV0n;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                hZG6iE93 = hZG6iE9;
                i3 |= a9wpCYS.ADIKda(hZG6iE93) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    hZG6iE94 = hZG6iE92;
                    i3 |= a9wpCYS.ADIKda(hZG6iE94) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((196608 & i) == 0) {
                        z2 = Ads_z;
                        i3 |= a9wpCYS.pCMOplmOO(z2) ? 131072 : Parser.ARGC_LIMIT;
                        if ((1572864 & i) == 0) {
                            i3 |= 524288;
                        }
                        i7 = i2 & Token.CATCH;
                        if (i7 != 0) {
                            i3 |= 12582912;
                        } else if ((12582912 & i) == 0) {
                            zfzmrrpj2 = zfzmrrpj;
                            i3 |= a9wpCYS.HFMOOd6dn(zfzmrrpj2) ? 8388608 : 4194304;
                            Ads_i8 = i3 | 100663296;
                            if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
                                a9wpCYS.VIhQS3();
                                eDfeZl2 = eDfeZl;
                                xxxbs83 = xxxbs82;
                                hZG6iE95 = hZG6iE93;
                                hZG6iE96 = hZG6iE94;
                                z3 = z2;
                                zfzmrrpj3 = zfzmrrpj2;
                            } else {
                                a9wpCYS.nRQYckxJL();
                                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                                    xxxbs84 = i10 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                                    if (i4 != 0) {
                                        hZG6iE93 = null;
                                    }
                                    if (i5 != 0) {
                                        hZG6iE94 = null;
                                    }
                                    if (i6 != 0) {
                                        z2 = true;
                                    }
                                    float f = qX1wcO2Z.f6rOkeW;
                                    AuZolZg1 auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                                    EDfeZl eDfeZl4 = auZolZg1.oi1me3gJ;
                                    if (eDfeZl4 == null) {
                                        eDfeZl4 = new EDfeZl(frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.ADIKda), frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.AAWjF6fH), frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.ETXmI), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.ezDzCv6), EffectDef_b22.ul9uLJUM), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.l844Z), EffectDef_b22.UgSSdblux), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_b22.HFMOOd6dn), EffectDef_b22.pCMOplmOO));
                                        auZolZg1.oi1me3gJ = eDfeZl4;
                                    }
                                    UI_i9 = Ads_i8 & (-3670017);
                                    if (i7 != 0) {
                                        zfzmrrpj2 = qX1wcO2Z.whjgU;
                                    }
                                    hZG6iE97 = hZG6iE93;
                                    eDfeZl3 = eDfeZl4;
                                    Ads_z4 = z2;
                                    zfzmrrpj4 = zfzmrrpj2;
                                    hZG6iE98 = hZG6iE94;
                                } else {
                                    a9wpCYS.VIhQS3();
                                    UI_i9 = Ads_i8 & (-3670017);
                                    xxxbs84 = xxxbs82;
                                    hZG6iE97 = hZG6iE93;
                                    eDfeZl3 = eDfeZl;
                                    hZG6iE98 = hZG6iE94;
                                    Ads_z4 = z2;
                                    zfzmrrpj4 = zfzmrrpj2;
                                }
                                a9wpCYS.qLct9R1Ik();
                                int i11 = 268435454 & UI_i9;
                                OeH2scV0n oeH2scV0n3 = oeH2scV0n2;
                                xxxBs8 xxxbs85 = xxxbs84;
                                EffectDef_gFtJR2g0.UgSSdblux(i5TUgJER, oeH2scV0n3, xxxbs85, hZG6iE97, hZG6iE98, Ads_z4, eDfeZl3, zfzmrrpj4, a9wpCYS, i11);
                                zfzmrrpj3 = zfzmrrpj4;
                                eDfeZl2 = eDfeZl3;
                                z3 = Ads_z4;
                                hZG6iE96 = hZG6iE98;
                                hZG6iE95 = hZG6iE97;
                                xxxbs83 = xxxbs85;
                            }
                            v1apS = a9wpCYS.v1apS();
                            if (v1apS == null) {
                                v1apS.ul9uLJUM = new n5tvF1dYh(i5TUgJER, oeH2scV0n, xxxbs83, hZG6iE95, hZG6iE96, z3, eDfeZl2, zfzmrrpj3, i, i2);
                                return;
                            }
                            return;
                        }
                        zfzmrrpj2 = zfzmrrpj;
                        Ads_i8 = i3 | 100663296;
                        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
                        }
                        v1apS = a9wpCYS.v1apS();
                        if (v1apS == null) {
                        }
                    }
                    z2 = Ads_z;
                    if ((1572864 & i) == 0) {
                    }
                    i7 = i2 & Token.CATCH;
                    if (i7 != 0) {
                    }
                    zfzmrrpj2 = zfzmrrpj;
                    Ads_i8 = i3 | 100663296;
                    if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                    }
                }
                hZG6iE94 = hZG6iE92;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                z2 = Ads_z;
                if ((1572864 & i) == 0) {
                }
                i7 = i2 & Token.CATCH;
                if (i7 != 0) {
                }
                zfzmrrpj2 = zfzmrrpj;
                Ads_i8 = i3 | 100663296;
                if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            hZG6iE93 = hZG6iE9;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            hZG6iE94 = hZG6iE92;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            z2 = Ads_z;
            if ((1572864 & i) == 0) {
            }
            i7 = i2 & Token.CATCH;
            if (i7 != 0) {
            }
            zfzmrrpj2 = zfzmrrpj;
            Ads_i8 = i3 | 100663296;
            if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        hZG6iE93 = hZG6iE9;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        hZG6iE94 = hZG6iE92;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        z2 = Ads_z;
        if ((1572864 & i) == 0) {
        }
        i7 = i2 & Token.CATCH;
        if (i7 != 0) {
        }
        zfzmrrpj2 = zfzmrrpj;
        Ads_i8 = i3 | 100663296;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) == 38347922)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }
}
