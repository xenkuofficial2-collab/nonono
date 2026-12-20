package defpackage;

import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.Map;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_SOH0xex {
    public static final jtMa5 f6rOkeW = new jtMa5(new t8uXYFVy(26));

    /* JADX WARN: Removed duplicated region for block: B:105:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final Zmx3Uz2p zmx3Uz2p, xxxBs8 xxxbs8, long j, long j2, ZSYDwg6 zSYDwg6, long j3, long j4, int i, boolean Ads_z, int i2, int i3, Map map, dLG4I dlg4i, k9aSAXlAz k9asaxlaz, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5, final int i6) {
        int i7;
        xxxBs8 xxxbs82;
        int Ads_i8;
        long j5;
        int UI_i9;
        long j6;
        int i10;
        ZSYDwg6 zSYDwg62;
        int i11;
        int i12;
        int i13;
        long j7;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        final int i20;
        final Map map2;
        final dLG4I dlg4i2;
        final k9aSAXlAz k9asaxlaz2;
        final xxxBs8 xxxbs83;
        final long j8;
        final int DataModel_i21;
        final boolean z2;
        final long j9;
        final long j10;
        final ZSYDwg6 zSYDwg63;
        final long j11;
        final int i22;
        d1j8kzvbl v1apS;
        long j12;
        long j13;
        Map map3;
        k9aSAXlAz k9asaxlaz3;
        int i23;
        int i24;
        dLG4I dlg4i3;
        int i25;
        boolean z3;
        int i26;
        long ezDzCv6;
        boolean Ads_z4;
        boolean z5;
        a9wpCYS.tGbU5au(292247417);
        if ((i4 & 6) == 0) {
            i7 = (a9wpCYS.HFMOOd6dn(zmx3Uz2p) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i27 = i6 & 2;
        if (i27 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            xxxbs82 = xxxbs8;
            i7 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            Ads_i8 = i6 & 4;
            if (Ads_i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                j5 = j;
                i7 |= a9wpCYS.UgSSdblux(j5) ? 256 : Token.CATCH;
                int i28 = i7 | 3072;
                UI_i9 = i6 & 16;
                if (UI_i9 != 0) {
                    i28 = i7 | 27648;
                    j6 = j2;
                } else {
                    j6 = j2;
                    if ((i4 & 24576) == 0) {
                        i28 |= a9wpCYS.UgSSdblux(j6) ? 16384 : 8192;
                    }
                }
                int i29 = i28 | 196608;
                i10 = i6 & 64;
                if (i10 != 0) {
                    i29 = i28 | 1769472;
                } else if ((1572864 & i4) == 0) {
                    zSYDwg62 = zSYDwg6;
                    i29 |= a9wpCYS.HFMOOd6dn(zSYDwg62) ? 1048576 : 524288;
                    i11 = i29 | 918552576;
                    int i30 = i5 | 6;
                    i12 = i6 & 2048;
                    if (i12 == 0) {
                        i13 = i27;
                        i14 = i5 | 54;
                        j7 = j4;
                    } else {
                        i13 = i27;
                        j7 = j4;
                        if ((i5 & 48) == 0) {
                            i30 |= a9wpCYS.UgSSdblux(j7) ? 32 : 16;
                        }
                        i14 = i30;
                    }
                    int i31 = i14 | 384;
                    i15 = i6 & 8192;
                    if (i15 == 0) {
                        i16 = i14 | 3456;
                    } else {
                        if ((i5 & 3072) == 0) {
                            i31 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
                        }
                        i16 = i31;
                    }
                    i17 = i6 & 16384;
                    if (i17 == 0) {
                        i18 = i16 | 24576;
                    } else {
                        int i32 = i16;
                        if ((i5 & 24576) == 0) {
                            i18 = i32 | (a9wpCYS.l844Z(i2) ? 16384 : 8192);
                        } else {
                            i18 = i32;
                        }
                    }
                    i19 = i18 | 14352384 | (((i6 & 262144) == 0 || !a9wpCYS.HFMOOd6dn(k9asaxlaz)) ? 33554432 : 67108864);
                    if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                        a9wpCYS.VIhQS3();
                        i20 = i3;
                        map2 = map;
                        dlg4i2 = dlg4i;
                        k9asaxlaz2 = k9asaxlaz;
                        xxxbs83 = xxxbs82;
                        j8 = j5;
                        DataModel_i21 = i;
                        z2 = Ads_z;
                        j9 = j7;
                        j10 = j6;
                        zSYDwg63 = zSYDwg62;
                        j11 = j3;
                        i22 = i2;
                    } else {
                        a9wpCYS.nRQYckxJL();
                        int i33 = i4 & 1;
                        ss1 ss1Var = FIgRr.f6rOkeW;
                        if (i33 == 0 || a9wpCYS.YjE2wtb2()) {
                            if (i13 != 0) {
                                xxxbs82 = Ag92vGOx1.f6rOkeW;
                            }
                            j12 = Ads_i8 != 0 ? FLGa5.yzolvGg : j5;
                            if (UI_i9 != 0) {
                                j6 = zqRE0.ezDzCv6;
                            }
                            if (i10 != 0) {
                                zSYDwg62 = null;
                            }
                            j13 = zqRE0.ezDzCv6;
                            if (i12 != 0) {
                                j7 = j13;
                            }
                            boolean z6 = i15 != 0 ? true : Ads_z;
                            int i34 = i17 != 0 ? Integer.MAX_VALUE : i2;
                            Object NypfFTf = a9wpCYS.NypfFTf();
                            if (NypfFTf == ss1Var) {
                                NypfFTf = new nPYtsYGf(28);
                                a9wpCYS.IlzY9q(NypfFTf);
                            }
                            dLG4I dlg4i4 = (dLG4I) NypfFTf;
                            int i35 = i6 & 262144;
                            map3 = LQieKsISC.ADIKda;
                            if (i35 != 0) {
                                i19 &= -234881025;
                                k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(f6rOkeW);
                            } else {
                                k9asaxlaz3 = k9asaxlaz;
                            }
                            i23 = i19;
                            i24 = 1;
                            dlg4i3 = dlg4i4;
                            i25 = i34;
                            z3 = z6;
                            i26 = 1;
                        } else {
                            a9wpCYS.VIhQS3();
                            if ((i6 & 262144) != 0) {
                                i19 &= -234881025;
                            }
                            j13 = j3;
                            i26 = i;
                            z3 = Ads_z;
                            i24 = i3;
                            map3 = map;
                            k9asaxlaz3 = k9asaxlaz;
                            j12 = j5;
                            i23 = i19;
                            i25 = i2;
                            dlg4i3 = dlg4i;
                        }
                        a9wpCYS.qLct9R1Ik();
                        a9wpCYS.rinpGNjq6(1676919644);
                        if (j12 != 16) {
                            Ads_z4 = z3;
                            ezDzCv6 = j12;
                            z5 = false;
                        } else {
                            a9wpCYS.rinpGNjq6(1676920417);
                            ezDzCv6 = k9asaxlaz3.ezDzCv6();
                            if (ezDzCv6 != 16) {
                                Ads_z4 = z3;
                            } else {
                                Ads_z4 = z3;
                                ezDzCv6 = ((FLGa5) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                            }
                            z5 = false;
                            a9wpCYS.VqSO4Lt(false);
                        }
                        a9wpCYS.VqSO4Lt(z5);
                        long resolveDarkAccentForegroundComposeColor = ThemeColorManager.resolveDarkAccentForegroundComposeColor(ezDzCv6);
                        long j14 = ((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW)).f6rOkeW;
                        boolean UgSSdblux = a9wpCYS.UgSSdblux(j14);
                        int i36 = i26;
                        Object NypfFTf2 = a9wpCYS.NypfFTf();
                        if (UgSSdblux || NypfFTf2 == ss1Var) {
                            NypfFTf2 = new mNIwt(new lgwbZ1J(j14, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, YTBtfvRE4.ezDzCv6, (PjpjxCns) null, 61438), null, null, null);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        mNIwt mniwt = (mNIwt) NypfFTf2;
                        boolean HFMOOd6dn = ((i11 & 14) == 4) | a9wpCYS.HFMOOd6dn(mniwt);
                        Object NypfFTf3 = a9wpCYS.NypfFTf();
                        int i37 = 9;
                        if (HFMOOd6dn || NypfFTf3 == ss1Var) {
                            NypfFTf3 = zmx3Uz2p.whjgU(new SCODRa(i37, mniwt));
                            a9wpCYS.IlzY9q(NypfFTf3);
                        }
                        k9aSAXlAz k9asaxlaz4 = k9asaxlaz3;
                        int i38 = i23 << 6;
                        boolean z7 = Ads_z4;
                        int i39 = i25;
                        int i40 = i24;
                        dLG4I dlg4i5 = dlg4i3;
                        EffectDef_IbZHUkiv.f6rOkeW((Zmx3Uz2p) NypfFTf3, xxxbs82, k9aSAXlAz.UgSSdblux(k9asaxlaz4, resolveDarkAccentForegroundComposeColor, j6, zSYDwg62, null, null, j13, Integer.MIN_VALUE, j7, 16609104), dlg4i5, i36, z7, i39, i40, map3, null, a9wpCYS, (i11 & Token.DOT) | 27648 | (i38 & 458752) | (i38 & 3670016) | 113246208, (i11 >> 9) & 14, 512);
                        i20 = i40;
                        k9asaxlaz2 = k9asaxlaz4;
                        j8 = j12;
                        map2 = map3;
                        DataModel_i21 = i36;
                        dlg4i2 = dlg4i5;
                        z2 = z7;
                        xxxbs83 = xxxbs82;
                        j9 = j7;
                        zSYDwg63 = zSYDwg62;
                        i22 = i39;
                        j10 = j6;
                        j11 = j13;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: stbBO1o8
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1);
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5);
                                PoseTrack_SOH0xex.ezDzCv6(Zmx3Uz2p.this, xxxbs83, j8, j10, zSYDwg63, j11, j9, DataModel_i21, z2, i22, i20, map2, dlg4i2, k9asaxlaz2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i6);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                zSYDwg62 = zSYDwg6;
                i11 = i29 | 918552576;
                int i302 = i5 | 6;
                i12 = i6 & 2048;
                if (i12 == 0) {
                }
                int i312 = i14 | 384;
                i15 = i6 & 8192;
                if (i15 == 0) {
                }
                i17 = i6 & 16384;
                if (i17 == 0) {
                }
                i19 = i18 | 14352384 | (((i6 & 262144) == 0 || !a9wpCYS.HFMOOd6dn(k9asaxlaz)) ? 33554432 : 67108864);
                if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            j5 = j;
            int i282 = i7 | 3072;
            UI_i9 = i6 & 16;
            if (UI_i9 != 0) {
            }
            int i292 = i282 | 196608;
            i10 = i6 & 64;
            if (i10 != 0) {
            }
            zSYDwg62 = zSYDwg6;
            i11 = i292 | 918552576;
            int i3022 = i5 | 6;
            i12 = i6 & 2048;
            if (i12 == 0) {
            }
            int i3122 = i14 | 384;
            i15 = i6 & 8192;
            if (i15 == 0) {
            }
            i17 = i6 & 16384;
            if (i17 == 0) {
            }
            i19 = i18 | 14352384 | (((i6 & 262144) == 0 || !a9wpCYS.HFMOOd6dn(k9asaxlaz)) ? 33554432 : 67108864);
            if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        Ads_i8 = i6 & 4;
        if (Ads_i8 == 0) {
        }
        j5 = j;
        int i2822 = i7 | 3072;
        UI_i9 = i6 & 16;
        if (UI_i9 != 0) {
        }
        int i2922 = i2822 | 196608;
        i10 = i6 & 64;
        if (i10 != 0) {
        }
        zSYDwg62 = zSYDwg6;
        i11 = i2922 | 918552576;
        int i30222 = i5 | 6;
        i12 = i6 & 2048;
        if (i12 == 0) {
        }
        int i31222 = i14 | 384;
        i15 = i6 & 8192;
        if (i15 == 0) {
        }
        i17 = i6 & 16384;
        if (i17 == 0) {
        }
        i19 = i18 | 14352384 | (((i6 & 262144) == 0 || !a9wpCYS.HFMOOd6dn(k9asaxlaz)) ? 33554432 : 67108864);
        if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void f6rOkeW(k9aSAXlAz k9asaxlaz, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(15327438);
        int i2 = (a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            jtMa5 jtma5 = f6rOkeW;
            EffectDef_gFtJR2g0.ezDzCv6(jtma5.f6rOkeW(((k9aSAXlAz) a9wpCYS.QVd7WzeM(jtma5)).l844Z(k9asaxlaz)), i5TUgJER, a9wpCYS, (i2 & Token.DOT) | 8);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(k9asaxlaz, i5TUgJER, i, 22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final String str, xxxBs8 xxxbs8, long j, long j2, guTeYB guteyb, ZSYDwg6 zSYDwg6, lCFmWy0v lcfmwy0v, long j3, SZcY8lIx sZcY8lIx, long j4, int i, boolean Ads_z, int i2, int i3, dLG4I dlg4i, k9aSAXlAz k9asaxlaz, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5, final int i6) {
        int i7;
        int Ads_i8;
        int UI_i9;
        long j5;
        int i10;
        final guTeYB guteyb2;
        int i11;
        ZSYDwg6 zSYDwg62;
        int i12;
        lCFmWy0v lcfmwy0v2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        final xxxBs8 xxxbs82;
        final long j6;
        final SZcY8lIx sZcY8lIx2;
        final boolean z2;
        final int i29;
        final int i30;
        final dLG4I dlg4i2;
        final k9aSAXlAz k9asaxlaz2;
        final ZSYDwg6 zSYDwg63;
        final lCFmWy0v lcfmwy0v3;
        final long j7;
        final int i31;
        final long j8;
        final long j9;
        d1j8kzvbl v1apS;
        xxxBs8 xxxbs83;
        long j10;
        long j11;
        SZcY8lIx sZcY8lIx3;
        long j12;
        boolean z3;
        int i32;
        int i33;
        dLG4I dlg4i3;
        k9aSAXlAz k9asaxlaz3;
        long ezDzCv6;
        xxxBs8 xxxbs84;
        a9wpCYS.tGbU5au(1809465675);
        if ((i4 & 6) == 0) {
            i7 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i34 = i6 & 2;
        if (i34 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            i7 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
            Ads_i8 = i6 & 4;
            if (Ads_i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                i7 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
            }
            int i35 = i7 | 3072;
            UI_i9 = i6 & 16;
            if (UI_i9 == 0) {
                i35 = i7 | 27648;
                j5 = j2;
            } else {
                j5 = j2;
                if ((i4 & 24576) == 0) {
                    i35 |= a9wpCYS.UgSSdblux(j5) ? 16384 : 8192;
                }
            }
            i10 = i6 & 32;
            if (i10 == 0) {
                i35 |= 196608;
                guteyb2 = guteyb;
            } else {
                guteyb2 = guteyb;
                if ((i4 & 196608) == 0) {
                    i35 |= a9wpCYS.HFMOOd6dn(guteyb2) ? 131072 : 65536;
                }
            }
            i11 = i6 & 64;
            if (i11 == 0) {
                i35 |= 1572864;
                zSYDwg62 = zSYDwg6;
            } else {
                zSYDwg62 = zSYDwg6;
                if ((i4 & 1572864) == 0) {
                    i35 |= a9wpCYS.HFMOOd6dn(zSYDwg62) ? 1048576 : 524288;
                }
            }
            i12 = i6 & Token.CATCH;
            int i36 = 4194304;
            if (i12 == 0) {
                i35 |= 12582912;
                lcfmwy0v2 = lcfmwy0v;
            } else {
                lcfmwy0v2 = lcfmwy0v;
                if ((i4 & 12582912) == 0) {
                    i35 |= a9wpCYS.HFMOOd6dn(lcfmwy0v2) ? 8388608 : 4194304;
                }
            }
            i13 = i6 & 256;
            if (i13 == 0) {
                i35 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                i35 |= a9wpCYS.UgSSdblux(j3) ? 67108864 : 33554432;
            }
            i14 = 805306368 | i35;
            i15 = i6 & 1024;
            if (i15 == 0) {
                i17 = i5 | 6;
                i16 = i13;
            } else {
                i16 = i13;
                i17 = i5 | (a9wpCYS.HFMOOd6dn(sZcY8lIx) ? 4 : 2);
            }
            i18 = i6 & 2048;
            if (i18 == 0) {
                i17 |= 48;
            } else if ((i5 & 48) == 0) {
                i17 |= a9wpCYS.UgSSdblux(j4) ? 32 : 16;
            }
            int i37 = i17;
            i19 = i6 & 4096;
            if (i19 == 0) {
                i37 |= 384;
            } else if ((i5 & 384) == 0) {
                i20 = i;
                i37 |= a9wpCYS.l844Z(i20) ? 256 : Token.CATCH;
                DataModel_i21 = i6 & 8192;
                if (DataModel_i21 != 0) {
                    i22 = i37 | 3072;
                } else {
                    int i38 = i37;
                    if ((i5 & 3072) == 0) {
                        i38 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
                    }
                    i22 = i38;
                }
                i23 = i6 & 16384;
                if (i23 != 0) {
                    i24 = i22 | 24576;
                } else {
                    i24 = i22;
                    if ((i5 & 24576) == 0) {
                        i24 |= a9wpCYS.l844Z(i2) ? 16384 : 8192;
                        i25 = i6 & 32768;
                        if (i25 == 0) {
                            i24 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i24 |= a9wpCYS.l844Z(i3) ? 131072 : 65536;
                        }
                        i26 = i6 & Parser.ARGC_LIMIT;
                        if (i26 == 0) {
                            i27 = i24 | 1572864;
                        } else {
                            i27 = i24 | (a9wpCYS.ADIKda(dlg4i) ? 1048576 : 524288);
                        }
                        if ((i6 & 131072) == 0 && a9wpCYS.HFMOOd6dn(k9asaxlaz)) {
                            i36 = 8388608;
                        }
                        i28 = i27 | i36;
                        if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i28 & 4793491) != 4793490)) {
                            a9wpCYS.VIhQS3();
                            xxxbs82 = xxxbs8;
                            j6 = j;
                            sZcY8lIx2 = sZcY8lIx;
                            z2 = Ads_z;
                            i29 = i2;
                            i30 = i3;
                            dlg4i2 = dlg4i;
                            k9asaxlaz2 = k9asaxlaz;
                            zSYDwg63 = zSYDwg62;
                            lcfmwy0v3 = lcfmwy0v2;
                            j7 = j4;
                            i31 = i20;
                            j8 = j5;
                            j9 = j3;
                        } else {
                            a9wpCYS.nRQYckxJL();
                            if ((i4 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                                xxxbs83 = i34 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs8;
                                j10 = Ads_i8 != 0 ? FLGa5.yzolvGg : j;
                                if (UI_i9 != 0) {
                                    j5 = zqRE0.ezDzCv6;
                                }
                                if (i10 != 0) {
                                    guteyb2 = null;
                                }
                                if (i11 != 0) {
                                    zSYDwg62 = null;
                                }
                                if (i12 != 0) {
                                    lcfmwy0v2 = null;
                                }
                                j11 = i16 != 0 ? zqRE0.ezDzCv6 : j3;
                                sZcY8lIx3 = i15 != 0 ? null : sZcY8lIx;
                                j12 = i18 != 0 ? zqRE0.ezDzCv6 : j4;
                                if (i19 != 0) {
                                    i20 = 1;
                                }
                                z3 = DataModel_i21 != 0 ? true : Ads_z;
                                i32 = i23 != 0 ? Integer.MAX_VALUE : i2;
                                i33 = i25 == 0 ? i3 : 1;
                                dlg4i3 = i26 == 0 ? dlg4i : null;
                                if ((i6 & 131072) != 0) {
                                    k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(f6rOkeW);
                                    i28 &= -29360129;
                                    a9wpCYS.qLct9R1Ik();
                                    a9wpCYS.rinpGNjq6(-565217106);
                                    if (j10 == 16) {
                                        xxxbs84 = xxxbs83;
                                        ezDzCv6 = j10;
                                    } else {
                                        a9wpCYS.rinpGNjq6(-565216333);
                                        ezDzCv6 = k9asaxlaz3.ezDzCv6();
                                        if (ezDzCv6 != 16) {
                                            xxxbs84 = xxxbs83;
                                        } else {
                                            xxxbs84 = xxxbs83;
                                            ezDzCv6 = ((FLGa5) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                                        }
                                        a9wpCYS.VqSO4Lt(false);
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    int i39 = i28 << 6;
                                    xxxBs8 xxxbs85 = xxxbs84;
                                    EffectDef_IbZHUkiv.whjgU(str, xxxbs85, k9aSAXlAz.UgSSdblux(k9asaxlaz3, ThemeColorManager.resolveDarkAccentForegroundComposeColor(ezDzCv6), j5, zSYDwg62, guteyb2, lcfmwy0v2, j11, sZcY8lIx3 == null ? sZcY8lIx3.f6rOkeW : Integer.MIN_VALUE, j12, 16609104), dlg4i3, i20, z3, i32, i33, a9wpCYS, (i14 & Token.VAR) | ((i28 >> 9) & 7168) | (i39 & 57344) | (i39 & 458752) | (i39 & 3670016) | (i39 & 29360128) | ((i14 << 18) & 1879048192), 256);
                                    xxxbs82 = xxxbs85;
                                    dlg4i2 = dlg4i3;
                                    z2 = z3;
                                    zSYDwg63 = zSYDwg62;
                                    k9asaxlaz2 = k9asaxlaz3;
                                    j7 = j12;
                                    i30 = i33;
                                    i29 = i32;
                                    sZcY8lIx2 = sZcY8lIx3;
                                    lcfmwy0v3 = lcfmwy0v2;
                                    j6 = j10;
                                    i31 = i20;
                                    j8 = j5;
                                    j9 = j11;
                                }
                            } else {
                                a9wpCYS.VIhQS3();
                                if ((i6 & 131072) != 0) {
                                    i28 &= -29360129;
                                }
                                xxxbs83 = xxxbs8;
                                j10 = j;
                                j11 = j3;
                                sZcY8lIx3 = sZcY8lIx;
                                j12 = j4;
                                z3 = Ads_z;
                                i32 = i2;
                                i33 = i3;
                                dlg4i3 = dlg4i;
                            }
                            k9asaxlaz3 = k9asaxlaz;
                            a9wpCYS.qLct9R1Ik();
                            a9wpCYS.rinpGNjq6(-565217106);
                            if (j10 == 16) {
                            }
                            a9wpCYS.VqSO4Lt(false);
                            int i392 = i28 << 6;
                            xxxBs8 xxxbs852 = xxxbs84;
                            EffectDef_IbZHUkiv.whjgU(str, xxxbs852, k9aSAXlAz.UgSSdblux(k9asaxlaz3, ThemeColorManager.resolveDarkAccentForegroundComposeColor(ezDzCv6), j5, zSYDwg62, guteyb2, lcfmwy0v2, j11, sZcY8lIx3 == null ? sZcY8lIx3.f6rOkeW : Integer.MIN_VALUE, j12, 16609104), dlg4i3, i20, z3, i32, i33, a9wpCYS, (i14 & Token.VAR) | ((i28 >> 9) & 7168) | (i392 & 57344) | (i392 & 458752) | (i392 & 3670016) | (i392 & 29360128) | ((i14 << 18) & 1879048192), 256);
                            xxxbs82 = xxxbs852;
                            dlg4i2 = dlg4i3;
                            z2 = z3;
                            zSYDwg63 = zSYDwg62;
                            k9asaxlaz2 = k9asaxlaz3;
                            j7 = j12;
                            i30 = i33;
                            i29 = i32;
                            sZcY8lIx2 = sZcY8lIx3;
                            lcfmwy0v3 = lcfmwy0v2;
                            j6 = j10;
                            i31 = i20;
                            j8 = j5;
                            j9 = j11;
                        }
                        v1apS = a9wpCYS.v1apS();
                        if (v1apS == null) {
                            v1apS.ul9uLJUM = new HZG6iE9() { // from class: LMdDeEG
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5);
                                    PoseTrack_SOH0xex.whjgU(str, xxxbs82, j6, j8, guteyb2, zSYDwg63, lcfmwy0v3, j9, sZcY8lIx2, j7, i31, z2, i29, i30, dlg4i2, k9asaxlaz2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i6);
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            return;
                        }
                        return;
                    }
                }
                i25 = i6 & 32768;
                if (i25 == 0) {
                }
                i26 = i6 & Parser.ARGC_LIMIT;
                if (i26 == 0) {
                }
                if ((i6 & 131072) == 0) {
                    i36 = 8388608;
                }
                i28 = i27 | i36;
                if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i28 & 4793491) != 4793490)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            i20 = i;
            DataModel_i21 = i6 & 8192;
            if (DataModel_i21 != 0) {
            }
            i23 = i6 & 16384;
            if (i23 != 0) {
            }
            i25 = i6 & 32768;
            if (i25 == 0) {
            }
            i26 = i6 & Parser.ARGC_LIMIT;
            if (i26 == 0) {
            }
            if ((i6 & 131072) == 0) {
            }
            i28 = i27 | i36;
            if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i28 & 4793491) != 4793490)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        Ads_i8 = i6 & 4;
        if (Ads_i8 == 0) {
        }
        int i352 = i7 | 3072;
        UI_i9 = i6 & 16;
        if (UI_i9 == 0) {
        }
        i10 = i6 & 32;
        if (i10 == 0) {
        }
        i11 = i6 & 64;
        if (i11 == 0) {
        }
        i12 = i6 & Token.CATCH;
        int i362 = 4194304;
        if (i12 == 0) {
        }
        i13 = i6 & 256;
        if (i13 == 0) {
        }
        i14 = 805306368 | i352;
        i15 = i6 & 1024;
        if (i15 == 0) {
        }
        i18 = i6 & 2048;
        if (i18 == 0) {
        }
        int i372 = i17;
        i19 = i6 & 4096;
        if (i19 == 0) {
        }
        i20 = i;
        DataModel_i21 = i6 & 8192;
        if (DataModel_i21 != 0) {
        }
        i23 = i6 & 16384;
        if (i23 != 0) {
        }
        i25 = i6 & 32768;
        if (i25 == 0) {
        }
        i26 = i6 & Parser.ARGC_LIMIT;
        if (i26 == 0) {
        }
        if ((i6 & 131072) == 0) {
        }
        i28 = i27 | i362;
        if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i28 & 4793491) != 4793490)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }
}
