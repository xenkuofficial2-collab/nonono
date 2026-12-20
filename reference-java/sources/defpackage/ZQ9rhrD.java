package defpackage;

import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class ZQ9rhrD {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        EffectDef_ahYTF0COw.ezDzCv6(40.0f, 40.0f);
    }

    public static final void f6rOkeW(TYxuuP tYxuuP, dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, k9aSAXlAz k9asaxlaz, Mh1YfN8t mh1YfN8t, XpHwyHLfo xpHwyHLfo, boolean z2, int i, int i2, sQ1y4Win sq1y4win, dLG4I dlg4i2, fz3a4 fz3a4Var, T6lqm57d t6lqm57d, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        Mh1YfN8t mh1YfN8t2;
        XpHwyHLfo xpHwyHLfo2;
        int Ads_i8;
        boolean Ads_z4;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        sQ1y4Win sq1y4win2;
        fz3a4 fz3a4Var2;
        GDlMcAC gDlMcAC2;
        boolean z5;
        boolean z6;
        XpHwyHLfo xpHwyHLfo3;
        Mh1YfN8t mh1YfN8t3;
        dLG4I dlg4i3;
        int i15;
        Mh1YfN8t mh1YfN8t4;
        fz3a4 fz3a4Var3;
        boolean z7;
        int i16;
        int i17;
        sQ1y4Win sq1y4win3;
        boolean z8;
        int i18;
        GDlMcAC gDlMcAC3;
        XpHwyHLfo xpHwyHLfo4;
        dLG4I dlg4i4;
        Mh1YfN8t mh1YfN8t5;
        int i19;
        a9wpCYS.tGbU5au(-971111025);
        int i20 = (a9wpCYS.HFMOOd6dn(tYxuuP) ? 4 : 2) | i3;
        if ((i3 & 48) == 0) {
            i20 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i20 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        int DataModel_i21 = i5 & 8;
        if (DataModel_i21 != 0) {
            i6 = i20 | 3072;
            z3 = Ads_z;
        } else {
            z3 = Ads_z;
            i6 = i20 | (a9wpCYS.pCMOplmOO(z3) ? 2048 : 1024);
        }
        if ((i5 & 16) != 0) {
            i7 = i6 | 24576;
        } else {
            i7 = i6 | (a9wpCYS.pCMOplmOO(false) ? 16384 : 8192);
        }
        int i22 = i3 & 196608;
        int i23 = Parser.ARGC_LIMIT;
        if (i22 == 0) {
            i7 |= a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 131072 : 65536;
        }
        int i24 = i5 & 64;
        if (i24 != 0) {
            i7 |= 1572864;
            mh1YfN8t2 = mh1YfN8t;
        } else {
            mh1YfN8t2 = mh1YfN8t;
            if ((i3 & 1572864) == 0) {
                i7 |= a9wpCYS.HFMOOd6dn(mh1YfN8t2) ? 1048576 : 524288;
            }
        }
        int i25 = i5 & Token.CATCH;
        if (i25 != 0) {
            Ads_i8 = i7 | 12582912;
            xpHwyHLfo2 = xpHwyHLfo;
        } else {
            xpHwyHLfo2 = xpHwyHLfo;
            Ads_i8 = i7 | (a9wpCYS.HFMOOd6dn(xpHwyHLfo2) ? 8388608 : 4194304);
        }
        int i26 = i5 & 256;
        if (i26 != 0) {
            Ads_i8 |= 100663296;
            Ads_z4 = z2;
        } else {
            Ads_z4 = z2;
            if ((i3 & 100663296) == 0) {
                Ads_i8 |= a9wpCYS.pCMOplmOO(Ads_z4) ? 67108864 : 33554432;
            }
        }
        if ((i3 & 805306368) == 0) {
            if ((i5 & 512) == 0 && a9wpCYS.l844Z(i)) {
                i19 = 536870912;
                Ads_i8 |= i19;
            }
            i19 = 268435456;
            Ads_i8 |= i19;
        }
        int i27 = i5 & 1024;
        if (i27 != 0) {
            i10 = i4 | 6;
            UI_i9 = i27;
        } else {
            UI_i9 = i27;
            i10 = i4 | (a9wpCYS.l844Z(i2) ? 4 : 2);
        }
        int i28 = i5 & 2048;
        if (i28 != 0) {
            i10 |= 48;
            i11 = i28;
        } else if ((i4 & 48) == 0) {
            i11 = i28;
            i10 |= a9wpCYS.HFMOOd6dn(sq1y4win) ? 32 : 16;
        } else {
            i11 = i28;
        }
        int i29 = i10;
        int i30 = Ads_i8;
        int i31 = i29 | 384;
        int i32 = i5 & 8192;
        if (i32 != 0) {
            i12 = i29 | 3456;
        } else {
            i12 = i31 | (a9wpCYS.HFMOOd6dn(fz3a4Var) ? 2048 : 1024);
        }
        if ((i4 & 24576) == 0) {
            i12 |= a9wpCYS.HFMOOd6dn(t6lqm57d) ? 16384 : 8192;
        }
        int i33 = i5 & 32768;
        if (i33 != 0) {
            i12 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (a9wpCYS.ADIKda(gDlMcAC)) {
                i23 = 131072;
            }
            i12 |= i23;
        }
        if (a9wpCYS.EdgpIq(i30 & 1, ((i30 & 306783379) == 306783378 && (i12 & 74899) == 74898) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            int i34 = i3 & 1;
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (i34 == 0 || a9wpCYS.YjE2wtb2()) {
                if (DataModel_i21 != 0) {
                    z3 = true;
                }
                Mh1YfN8t mh1YfN8t6 = i24 != 0 ? Mh1YfN8t.l844Z : mh1YfN8t2;
                if (i25 != 0) {
                    xpHwyHLfo2 = XpHwyHLfo.ezDzCv6;
                }
                if (i26 != 0) {
                    Ads_z4 = false;
                }
                if ((i5 & 512) != 0) {
                    i15 = Ads_z4 ? 1 : Integer.MAX_VALUE;
                    i30 &= -1879048193;
                } else {
                    i15 = i;
                }
                int i35 = UI_i9 != 0 ? 1 : i2;
                sQ1y4Win sq1y4win4 = i11 != 0 ? Graphics_k91.efpUr : sq1y4win;
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == ss1Var) {
                    mh1YfN8t4 = mh1YfN8t6;
                    NypfFTf = new aCfaIW(28);
                    a9wpCYS.IlzY9q(NypfFTf);
                } else {
                    mh1YfN8t4 = mh1YfN8t6;
                }
                dLG4I dlg4i5 = (dLG4I) NypfFTf;
                fz3a4 fz3a4Var4 = i32 != 0 ? null : fz3a4Var;
                if (i33 != 0) {
                    boolean z9 = Ads_z4;
                    fz3a4Var3 = fz3a4Var4;
                    z7 = z9;
                    boolean z10 = z3;
                    gDlMcAC3 = vTyjc2Mf.whjgU;
                    z8 = z10;
                    i16 = i15;
                    i17 = i35;
                    sq1y4win3 = sq1y4win4;
                    i18 = i30;
                } else {
                    boolean z11 = Ads_z4;
                    fz3a4Var3 = fz3a4Var4;
                    z7 = z11;
                    i16 = i15;
                    i17 = i35;
                    sq1y4win3 = sq1y4win4;
                    z8 = z3;
                    i18 = i30;
                    gDlMcAC3 = gDlMcAC;
                }
                xpHwyHLfo4 = xpHwyHLfo2;
                dlg4i4 = dlg4i5;
                mh1YfN8t5 = mh1YfN8t4;
            } else {
                a9wpCYS.VIhQS3();
                if ((i5 & 512) != 0) {
                    i16 = i;
                    i17 = i2;
                    sq1y4win3 = sq1y4win;
                    i18 = i30 & (-1879048193);
                    z7 = Ads_z4;
                    mh1YfN8t5 = mh1YfN8t2;
                    z8 = z3;
                } else {
                    i16 = i;
                    i17 = i2;
                    sq1y4win3 = sq1y4win;
                    z7 = Ads_z4;
                    mh1YfN8t5 = mh1YfN8t2;
                    z8 = z3;
                    i18 = i30;
                }
                fz3a4Var3 = fz3a4Var;
                gDlMcAC3 = gDlMcAC;
                xpHwyHLfo4 = xpHwyHLfo2;
                dlg4i4 = dlg4i2;
            }
            a9wpCYS.qLct9R1Ik();
            VgWOo3NpF f6rOkeW2 = mh1YfN8t5.f6rOkeW(z7);
            boolean z12 = !z7;
            int i36 = z7 ? 1 : i17;
            int i37 = z7 ? 1 : i16;
            Mh1YfN8t mh1YfN8t7 = mh1YfN8t5;
            sQ1y4Win sq1y4win5 = sq1y4win3;
            boolean z13 = ((i18 & 14) == 4) | ((i18 & Token.DOT) == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z13 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new MediaCodec_HyCS97(tYxuuP, 2, dlg4i);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            int i38 = i12 << 9;
            boolean z14 = z7;
            dLG4I dlg4i6 = dlg4i4;
            fz3a4 fz3a4Var5 = fz3a4Var3;
            EffectDef_wUzRf.UgSSdblux(tYxuuP, (dLG4I) NypfFTf2, xxxbs8, k9asaxlaz, sq1y4win5, dlg4i6, fz3a4Var5, t6lqm57d, z12, i37, i36, f6rOkeW2, xpHwyHLfo4, z8, gDlMcAC3, a9wpCYS, (i18 & 910) | ((i18 >> 6) & 7168) | (i38 & 57344) | 196608 | (i38 & 3670016) | (i38 & 29360128), ((i18 >> 15) & 896) | (i18 & 7168) | (i18 & 57344) | (i12 & 458752));
            sq1y4win2 = sq1y4win5;
            xpHwyHLfo3 = xpHwyHLfo4;
            z6 = z8;
            gDlMcAC2 = gDlMcAC3;
            i13 = i16;
            z5 = z14;
            i14 = i17;
            dlg4i3 = dlg4i6;
            fz3a4Var2 = fz3a4Var5;
            mh1YfN8t3 = mh1YfN8t7;
        } else {
            a9wpCYS.VIhQS3();
            i13 = i;
            i14 = i2;
            sq1y4win2 = sq1y4win;
            fz3a4Var2 = fz3a4Var;
            gDlMcAC2 = gDlMcAC;
            z5 = Ads_z4;
            z6 = z3;
            xpHwyHLfo3 = xpHwyHLfo2;
            mh1YfN8t3 = mh1YfN8t2;
            dlg4i3 = dlg4i2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new qmPLc9LI(tYxuuP, dlg4i, xxxbs8, z6, k9asaxlaz, mh1YfN8t3, xpHwyHLfo3, z5, i13, i14, sq1y4win2, dlg4i3, fz3a4Var2, t6lqm57d, gDlMcAC2, i3, i4, i5, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(String str, dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, k9aSAXlAz k9asaxlaz, Mh1YfN8t mh1YfN8t, XpHwyHLfo xpHwyHLfo, boolean z2, int i, int i2, sQ1y4Win sq1y4win, dLG4I dlg4i2, fz3a4 fz3a4Var, T6lqm57d t6lqm57d, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i3, int i4, int i5) {
        int i6;
        xxxBs8 xxxbs82;
        boolean z3;
        int i7;
        int Ads_i8;
        int UI_i9;
        Mh1YfN8t mh1YfN8t2;
        int i10;
        XpHwyHLfo xpHwyHLfo2;
        int i11;
        int i12;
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
        sQ1y4Win sq1y4win2;
        fz3a4 fz3a4Var2;
        boolean Ads_z4;
        Mh1YfN8t mh1YfN8t3;
        GDlMcAC gDlMcAC2;
        int i23;
        XpHwyHLfo xpHwyHLfo3;
        dLG4I dlg4i3;
        d1j8kzvbl v1apS;
        XpHwyHLfo xpHwyHLfo4;
        GDlMcAC gDlMcAC3;
        dLG4I dlg4i4;
        boolean z5;
        sQ1y4Win sq1y4win3;
        Mh1YfN8t mh1YfN8t4;
        int i24;
        fz3a4 fz3a4Var3;
        int i25;
        int i26;
        XpHwyHLfo xpHwyHLfo5;
        int i27;
        a9wpCYS.tGbU5au(2026950908);
        if ((i3 & 6) == 0) {
            i6 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            xxxbs82 = xxxbs8;
            i6 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
        } else {
            xxxbs82 = xxxbs8;
        }
        int i28 = i5 & 8;
        if (i28 != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            z3 = Ads_z;
            i6 |= a9wpCYS.pCMOplmOO(z3) ? 2048 : 1024;
            if ((i5 & 16) == 0) {
                i6 |= 24576;
            } else if ((i3 & 24576) == 0) {
                i6 |= a9wpCYS.pCMOplmOO(false) ? 16384 : 8192;
            }
            i7 = i3 & 196608;
            int i29 = Parser.ARGC_LIMIT;
            if (i7 != 0) {
                Ads_i8 = 196608;
                i6 |= a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 131072 : 65536;
            } else {
                Ads_i8 = 196608;
            }
            UI_i9 = i5 & 64;
            if (UI_i9 == 0) {
                i6 |= 1572864;
                mh1YfN8t2 = mh1YfN8t;
            } else {
                mh1YfN8t2 = mh1YfN8t;
                if ((i3 & 1572864) == 0) {
                    i6 |= a9wpCYS.HFMOOd6dn(mh1YfN8t2) ? 1048576 : 524288;
                }
            }
            i10 = i5 & Token.CATCH;
            if (i10 == 0) {
                i6 |= 12582912;
                xpHwyHLfo2 = xpHwyHLfo;
            } else {
                xpHwyHLfo2 = xpHwyHLfo;
                if ((i3 & 12582912) == 0) {
                    i6 |= a9wpCYS.HFMOOd6dn(xpHwyHLfo2) ? 8388608 : 4194304;
                }
            }
            if ((i3 & 100663296) == 0) {
                i6 |= a9wpCYS.pCMOplmOO(z2) ? 67108864 : 33554432;
            }
            if ((i3 & 805306368) != 0) {
                if ((i5 & 512) == 0) {
                    i11 = i;
                    if (a9wpCYS.l844Z(i11)) {
                        i27 = 536870912;
                        i6 |= i27;
                    }
                } else {
                    i11 = i;
                }
                i27 = 268435456;
                i6 |= i27;
            } else {
                i11 = i;
            }
            i12 = i5 & 1024;
            if (i12 == 0) {
                i14 = i4 | 6;
                i13 = i12;
            } else {
                i13 = i12;
                i14 = i4 | (a9wpCYS.l844Z(i2) ? 4 : 2);
            }
            i15 = i5 & 2048;
            if (i15 == 0) {
                i17 = i14 | 48;
                i16 = i15;
            } else {
                i16 = i15;
                i17 = i14 | (a9wpCYS.HFMOOd6dn(sq1y4win) ? 32 : 16);
            }
            int i30 = i17;
            i18 = i6;
            int i31 = i30 | 384;
            i19 = i5 & 8192;
            if (i19 == 0) {
                i20 = i30 | 3456;
            } else {
                i20 = i31 | (a9wpCYS.HFMOOd6dn(fz3a4Var) ? 2048 : 1024);
            }
            if ((i4 & 24576) == 0) {
                i20 |= a9wpCYS.HFMOOd6dn(t6lqm57d) ? 16384 : 8192;
            }
            DataModel_i21 = i5 & 32768;
            if (DataModel_i21 == 0) {
                i20 |= Ads_i8;
            } else if ((i4 & Ads_i8) == 0) {
                if (a9wpCYS.ADIKda(gDlMcAC)) {
                    i29 = 131072;
                }
                i20 |= i29;
            }
            if (a9wpCYS.EdgpIq(i18 & 1, (i18 & 306783379) == 306783378 || (i20 & 74899) != 74898)) {
                a9wpCYS.VIhQS3();
                i22 = i2;
                sq1y4win2 = sq1y4win;
                fz3a4Var2 = fz3a4Var;
                Ads_z4 = z3;
                mh1YfN8t3 = mh1YfN8t2;
                gDlMcAC2 = gDlMcAC;
                i23 = i11;
                xpHwyHLfo3 = xpHwyHLfo2;
                dlg4i3 = dlg4i2;
            } else {
                a9wpCYS.nRQYckxJL();
                int i32 = i3 & 1;
                Object obj = FIgRr.f6rOkeW;
                if (i32 == 0 || a9wpCYS.YjE2wtb2()) {
                    if (i28 != 0) {
                        z3 = true;
                    }
                    if (UI_i9 != 0) {
                        mh1YfN8t2 = Mh1YfN8t.l844Z;
                    }
                    XpHwyHLfo xpHwyHLfo6 = i10 != 0 ? XpHwyHLfo.ezDzCv6 : xpHwyHLfo2;
                    if ((i5 & 512) != 0) {
                        i11 = z2 ? 1 : Integer.MAX_VALUE;
                        i18 &= -1879048193;
                    }
                    int i33 = i13 != 0 ? 1 : i2;
                    sQ1y4Win sq1y4win4 = i16 != 0 ? Graphics_k91.efpUr : sq1y4win;
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == obj) {
                        xpHwyHLfo4 = xpHwyHLfo6;
                        NypfFTf = new aCfaIW(27);
                        a9wpCYS.IlzY9q(NypfFTf);
                    } else {
                        xpHwyHLfo4 = xpHwyHLfo6;
                    }
                    dLG4I dlg4i5 = (dLG4I) NypfFTf;
                    fz3a4 fz3a4Var4 = i19 != 0 ? null : fz3a4Var;
                    if (DataModel_i21 != 0) {
                        dlg4i4 = dlg4i5;
                        z5 = z3;
                        gDlMcAC3 = vTyjc2Mf.f6rOkeW;
                        mh1YfN8t4 = mh1YfN8t2;
                        i24 = i18;
                        fz3a4Var3 = fz3a4Var4;
                        i25 = i33;
                        sq1y4win3 = sq1y4win4;
                    } else {
                        gDlMcAC3 = gDlMcAC;
                        dlg4i4 = dlg4i5;
                        z5 = z3;
                        sq1y4win3 = sq1y4win4;
                        mh1YfN8t4 = mh1YfN8t2;
                        i24 = i18;
                        fz3a4Var3 = fz3a4Var4;
                        i25 = i33;
                    }
                    i26 = Ads_i8;
                    xpHwyHLfo5 = xpHwyHLfo4;
                } else {
                    a9wpCYS.VIhQS3();
                    if ((i5 & 512) != 0) {
                        sq1y4win3 = sq1y4win;
                        dlg4i4 = dlg4i2;
                        gDlMcAC3 = gDlMcAC;
                        z5 = z3;
                        mh1YfN8t4 = mh1YfN8t2;
                        i26 = Ads_i8;
                        fz3a4Var3 = fz3a4Var;
                        i24 = i18 & (-1879048193);
                        xpHwyHLfo5 = xpHwyHLfo2;
                        i25 = i2;
                    } else {
                        i25 = i2;
                        sq1y4win3 = sq1y4win;
                        dlg4i4 = dlg4i2;
                        gDlMcAC3 = gDlMcAC;
                        z5 = z3;
                        mh1YfN8t4 = mh1YfN8t2;
                        i24 = i18;
                        i26 = Ads_i8;
                        fz3a4Var3 = fz3a4Var;
                        xpHwyHLfo5 = xpHwyHLfo2;
                    }
                }
                a9wpCYS.qLct9R1Ik();
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                int i34 = i25;
                int i35 = i26;
                if (NypfFTf2 == obj) {
                    NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, str));
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
                int i36 = i11;
                TYxuuP whjgU = TYxuuP.whjgU((TYxuuP) bcoboemnl.getValue(), str, 0L, 6);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(whjgU);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf3 == obj) {
                    NypfFTf3 = new b70gUx(whjgU, 5, bcoboemnl);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf3, a9wpCYS);
                boolean z6 = (i24 & 14) == 4;
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (z6 || NypfFTf4 == obj) {
                    NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf4;
                VgWOo3NpF f6rOkeW2 = mh1YfN8t4.f6rOkeW(z2);
                int i37 = i20;
                boolean z7 = !z2;
                int i38 = z2 ? 1 : i34;
                int i39 = z2 ? 1 : i36;
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl2) | ((i24 & Token.DOT) == 32);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf5 == obj) {
                    NypfFTf5 = new MXi8xf(dlg4i, bcoboemnl, bcoboemnl2, 0);
                    a9wpCYS.IlzY9q(NypfFTf5);
                }
                int i40 = i37 << 9;
                EffectDef_wUzRf.UgSSdblux(whjgU, (dLG4I) NypfFTf5, xxxbs82, k9asaxlaz, sq1y4win3, dlg4i4, fz3a4Var3, t6lqm57d, z7, i39, i38, f6rOkeW2, xpHwyHLfo5, z5, gDlMcAC3, a9wpCYS, (i24 & 896) | ((i24 >> 6) & 7168) | (i40 & 57344) | i35 | (3670016 & i40) | (i40 & 29360128), ((i24 >> 15) & 896) | (i24 & 7168) | (i24 & 57344) | (458752 & i37));
                i22 = i34;
                i23 = i36;
                mh1YfN8t3 = mh1YfN8t4;
                sq1y4win2 = sq1y4win3;
                dlg4i3 = dlg4i4;
                fz3a4Var2 = fz3a4Var3;
                xpHwyHLfo3 = xpHwyHLfo5;
                Ads_z4 = z5;
                gDlMcAC2 = gDlMcAC3;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new qmPLc9LI(str, dlg4i, xxxbs8, Ads_z4, k9asaxlaz, mh1YfN8t3, xpHwyHLfo3, z2, i23, i22, sq1y4win2, dlg4i3, fz3a4Var2, t6lqm57d, gDlMcAC2, i3, i4, i5, 0);
                return;
            }
            return;
        }
        z3 = Ads_z;
        if ((i5 & 16) == 0) {
        }
        i7 = i3 & 196608;
        int i292 = Parser.ARGC_LIMIT;
        if (i7 != 0) {
        }
        UI_i9 = i5 & 64;
        if (UI_i9 == 0) {
        }
        i10 = i5 & Token.CATCH;
        if (i10 == 0) {
        }
        if ((i3 & 100663296) == 0) {
        }
        if ((i3 & 805306368) != 0) {
        }
        i12 = i5 & 1024;
        if (i12 == 0) {
        }
        i15 = i5 & 2048;
        if (i15 == 0) {
        }
        int i302 = i17;
        i18 = i6;
        int i312 = i302 | 384;
        i19 = i5 & 8192;
        if (i19 == 0) {
        }
        if ((i4 & 24576) == 0) {
        }
        DataModel_i21 = i5 & 32768;
        if (DataModel_i21 == 0) {
        }
        if (a9wpCYS.EdgpIq(i18 & 1, (i18 & 306783379) == 306783378 || (i20 & 74899) != 74898)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }
}
