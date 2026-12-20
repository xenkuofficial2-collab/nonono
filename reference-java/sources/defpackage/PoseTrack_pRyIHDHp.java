package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_pRyIHDHp {
    public static final o6297 f6rOkeW = KcX1hhBo.whjgU;

    public static final void ezDzCv6(final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, long j, long j2, int i, float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        long j3;
        long j4;
        final float f2;
        final dLG4I dlg4i2;
        final long j5;
        final long j6;
        final int i4;
        dLG4I dlg4i3;
        int i5;
        final int i6;
        final float f3;
        final dLG4I dlg4i4;
        final long j7;
        final long j8;
        a9wpCYS.tGbU5au(-339970038);
        int i7 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i2;
        if ((i2 & 384) == 0) {
            j3 = j;
            i7 |= ((i3 & 4) == 0 && a9wpCYS.UgSSdblux(j3)) ? 256 : Token.CATCH;
        } else {
            j3 = j;
        }
        if ((i2 & 3072) == 0) {
            j4 = j2;
            i7 |= ((i3 & 8) == 0 && a9wpCYS.UgSSdblux(j4)) ? 2048 : 1024;
        } else {
            j4 = j2;
        }
        int Ads_i8 = i7 | 745472;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (599187 & Ads_i8) != 599186)) {
            a9wpCYS.nRQYckxJL();
            int UI_i9 = i2 & 1;
            Object obj = FIgRr.f6rOkeW;
            if (UI_i9 == 0 || a9wpCYS.YjE2wtb2()) {
                if ((i3 & 4) != 0) {
                    j3 = frhJOs.ul9uLJUM(EffectDef_uz.l844Z, a9wpCYS);
                    Ads_i8 &= -897;
                }
                if ((i3 & 8) != 0) {
                    j4 = frhJOs.ul9uLJUM(EffectDef_uz.UgSSdblux, a9wpCYS);
                    Ads_i8 &= -7169;
                }
                boolean Ads_z = (((Ads_i8 & 896) ^ 384) > 256 && a9wpCYS.UgSSdblux(j3)) || (Ads_i8 & 384) == 256;
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (Ads_z || NypfFTf == obj) {
                    NypfFTf = new APYNkonMU(j3, 11);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                dlg4i3 = (dLG4I) NypfFTf;
                i5 = Ads_i8 & (-3670017);
                i6 = 1;
                f3 = 4.0f;
            } else {
                a9wpCYS.VIhQS3();
                if ((i3 & 4) != 0) {
                    Ads_i8 &= -897;
                }
                if ((i3 & 8) != 0) {
                    Ads_i8 &= -7169;
                }
                i5 = Ads_i8 & (-3670017);
                i6 = i;
                f3 = f;
                dlg4i3 = dlg4i;
            }
            a9wpCYS.qLct9R1Ik();
            boolean z2 = (i5 & 14) == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == obj) {
                NypfFTf2 = new GLRender_yfKa3Cq9(26, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf2;
            xxxBs8 l844Z = xxxbs8.l844Z(PoseTrack_vlos4B.whjgU);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(oeH2scV0n2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf3 == obj) {
                NypfFTf3 = new Graphics_e2XuJ(10, oeH2scV0n2);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 K9OlLG = K1RHrz.K9OlLG(PoseTrack_JJERC.f6rOkeW(l844Z, true, (dLG4I) NypfFTf3), 240.0f, 4.0f);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(oeH2scV0n2) | ((((i5 & 7168) ^ 3072) > 2048 && a9wpCYS.UgSSdblux(j4)) || (i5 & 3072) == 2048) | ((((i5 & 896) ^ 384) > 256 && a9wpCYS.UgSSdblux(j3)) || (i5 & 384) == 256) | a9wpCYS.HFMOOd6dn(dlg4i3);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf4 == obj) {
                dlg4i4 = dlg4i3;
                j7 = j3;
                j8 = j4;
                NypfFTf4 = new dLG4I() { // from class: hUtF3i7
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj2) {
                        GH189hEdB gH189hEdB = (GH189hEdB) obj2;
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                        int i10 = i6;
                        float f4 = f3;
                        if (i10 != 0 && Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) <= Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) {
                            f4 += gH189hEdB.A05T2PMh(intBitsToFloat);
                        }
                        float A05T2PMh = f4 / gH189hEdB.A05T2PMh(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)));
                        float floatValue = ((Number) oeH2scV0n2.f6rOkeW()).floatValue();
                        float min = Math.min(floatValue, A05T2PMh) + floatValue;
                        if (min <= 1.0f) {
                            PoseTrack_pRyIHDHp.l844Z(gH189hEdB, min, 1.0f, j8, intBitsToFloat, i10);
                        }
                        PoseTrack_pRyIHDHp.l844Z(gH189hEdB, TimelineKeyframeEngine.ezDzCv6, floatValue, j7, intBitsToFloat, i10);
                        dlg4i4.invoke(gH189hEdB);
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(NypfFTf4);
            } else {
                dlg4i4 = dlg4i3;
                j7 = j3;
                j8 = j4;
            }
            EffectDef_wUzRf.f6rOkeW(K9OlLG, (dLG4I) NypfFTf4, a9wpCYS, 0);
            i4 = i6;
            f2 = f3;
            j6 = j8;
            j5 = j7;
            dlg4i2 = dlg4i4;
        } else {
            a9wpCYS.VIhQS3();
            f2 = f;
            dlg4i2 = dlg4i;
            j5 = j3;
            j6 = j4;
            i4 = i;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: qJNWaxJB
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    PoseTrack_pRyIHDHp.ezDzCv6(OeH2scV0n.this, xxxbs8, j5, j6, i4, f2, dlg4i2, (PoseTrack_A9wpCYS) obj2, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1), i3);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(xxxBs8 xxxbs8, final long j, float f, long j2, int i, float f2, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        xxxBs8 xxxbs82;
        int i4;
        float f3;
        long j3;
        int i5;
        final int i6;
        final float f4;
        final xxxBs8 xxxbs83;
        final float f5;
        final long j4;
        d1j8kzvbl v1apS;
        float f6;
        long j5;
        int i7;
        xxxBs8 xxxbs84;
        final long j6;
        final float UI_f7;
        float f8;
        a9wpCYS.tGbU5au(333154241);
        int Ads_i8 = i3 & 1;
        if (Ads_i8 != 0) {
            i4 = i2 | 6;
            xxxbs82 = xxxbs8;
        } else if ((i2 & 6) == 0) {
            xxxbs82 = xxxbs8;
            i4 = (a9wpCYS.HFMOOd6dn(xxxbs82) ? 4 : 2) | i2;
        } else {
            xxxbs82 = xxxbs8;
            i4 = i2;
        }
        int UI_i9 = i3 & 4;
        if (UI_i9 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            f3 = f;
            i4 |= a9wpCYS.ul9uLJUM(f3) ? 256 : Token.CATCH;
            if ((i2 & 3072) != 0) {
                j3 = j2;
                i4 |= ((i3 & 8) == 0 && a9wpCYS.UgSSdblux(j3)) ? 2048 : 1024;
            } else {
                j3 = j2;
            }
            i5 = i4 | 221184;
            int i10 = 0;
            if (a9wpCYS.EdgpIq(i5 & 1, (74899 & i5) == 74898)) {
                a9wpCYS.VIhQS3();
                i6 = i;
                f4 = f2;
                xxxbs83 = xxxbs82;
                f5 = f3;
                j4 = j3;
            } else {
                a9wpCYS.nRQYckxJL();
                if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                    xxxBs8 xxxbs85 = Ads_i8 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                    if (UI_i9 != 0) {
                        f3 = 4.0f;
                    }
                    if ((i3 & 8) != 0) {
                        j3 = FLGa5.ETXmI;
                        i5 &= -7169;
                    }
                    f6 = 4.0f;
                    j5 = j3;
                    i7 = 1;
                    xxxbs84 = xxxbs85;
                } else {
                    a9wpCYS.VIhQS3();
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                    }
                    i7 = i;
                    f6 = f2;
                    j5 = j3;
                    xxxbs84 = xxxbs82;
                }
                float Ads_f9 = f3;
                a9wpCYS.qLct9R1Ik();
                final int i11 = i7;
                final rt0wCs rt0wcs = new rt0wCs(((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).JYycKj(Ads_f9), TimelineKeyframeEngine.ezDzCv6, i11, 0, null, 26);
                m8KOINc BeCsUfuE = EffectDef_rFNUJbAal.BeCsUfuE(null, a9wpCYS, 1);
                int i12 = i5;
                long j7 = j5;
                final pgHyA2 yzolvGg = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1080.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(6000, 2, LYqOGN.ezDzCv6), 0L, 6), null, a9wpCYS, 4536, 8);
                lAMYYDs lamyyds = new lAMYYDs(i10);
                mxGS9MdWo mxgs9mdwo = new mxGS9MdWo();
                lamyyds.invoke(mxgs9mdwo);
                final pgHyA2 yzolvGg2 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 360.0f, EffectDef_vg0.BeCsUfuE(new K4SMN7X(mxgs9mdwo), 0L, 6), null, a9wpCYS, 4536, 8);
                mxGS9MdWo mxgs9mdwo2 = new mxGS9MdWo();
                mxgs9mdwo2.f6rOkeW = 6000;
                mxgs9mdwo2.f6rOkeW(3000, Float.valueOf(0.87f)).whjgU = f6rOkeW;
                mxgs9mdwo2.f6rOkeW(6000, Float.valueOf(0.1f));
                final pgHyA2 yzolvGg3 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, 0.1f, 0.87f, EffectDef_vg0.BeCsUfuE(new K4SMN7X(mxgs9mdwo2), 0L, 6), null, a9wpCYS, 4536, 8);
                xxxBs8 wZgCypW = K1RHrz.wZgCypW(PoseTrack_JJERC.f6rOkeW(xxxbs84, true, new lAMYYDs(1)), 40.0f);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg3) | ((i12 & 896) == 256) | a9wpCYS.HFMOOd6dn(yzolvGg) | a9wpCYS.HFMOOd6dn(yzolvGg2) | ((((i12 & 7168) ^ 3072) > 2048 && a9wpCYS.UgSSdblux(j7)) || (i12 & 3072) == 2048) | a9wpCYS.ADIKda(rt0wcs);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                    j6 = j7;
                    UI_f7 = Ads_f9;
                    final float f10 = f6;
                    NypfFTf = new dLG4I() { // from class: FbOwD
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj) {
                            long j8 = j6;
                            rt0wCs rt0wcs2 = rt0wcs;
                            long j9 = j;
                            GH189hEdB gH189hEdB = (GH189hEdB) obj;
                            float floatValue = ((Number) yzolvGg3.getValue()).floatValue() * 360.0f;
                            int i13 = i11;
                            float f11 = f10;
                            if (i13 != 0 && Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) <= Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) {
                                f11 += UI_f7;
                            }
                            float A05T2PMh = (f11 / ((float) (gH189hEdB.A05T2PMh(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) * 3.141592653589793d))) * 360.0f;
                            float floatValue2 = ((Number) yzolvGg2.getValue()).floatValue() + ((Number) yzolvGg.getValue()).floatValue();
                            long K54fJgGL = gH189hEdB.K54fJgGL();
                            UI_un0 krCyMP = gH189hEdB.krCyMP();
                            long kYyJL6z = krCyMP.kYyJL6z();
                            krCyMP.rGxYDgGQl().HFMOOd6dn();
                            try {
                                ((UI_UCRH6ME) krCyMP.AAWjF6fH).kYyJL6z(K54fJgGL, floatValue2);
                                PoseTrack_pRyIHDHp.ul9uLJUM(gH189hEdB, Math.min(floatValue, A05T2PMh) + floatValue, (360.0f - floatValue) - (Math.min(floatValue, A05T2PMh) * 2.0f), j8, rt0wcs2);
                                PoseTrack_pRyIHDHp.ul9uLJUM(gH189hEdB, TimelineKeyframeEngine.ezDzCv6, floatValue, j9, rt0wcs2);
                                v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
                                return RHta768t.f6rOkeW;
                            } catch (Throwable th) {
                                v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
                                throw th;
                            }
                        }
                    };
                    f8 = f10;
                    i11 = i11;
                    a9wpCYS.IlzY9q(NypfFTf);
                } else {
                    j6 = j7;
                    UI_f7 = Ads_f9;
                    f8 = f6;
                }
                EffectDef_wUzRf.f6rOkeW(wZgCypW, (dLG4I) NypfFTf, a9wpCYS, 0);
                f4 = f8;
                xxxbs83 = xxxbs84;
                i6 = i11;
                f5 = UI_f7;
                j4 = j6;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: n0nVvgsi
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        PoseTrack_pRyIHDHp.f6rOkeW(xxxBs8.this, j, f5, j4, i6, f4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1), i3);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        f3 = f;
        if ((i2 & 3072) != 0) {
        }
        i5 = i4 | 221184;
        int i102 = 0;
        if (a9wpCYS.EdgpIq(i5 & 1, (74899 & i5) == 74898)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void l844Z(GH189hEdB gH189hEdB, float f, float f2, long j, float f3, int i) {
        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
        float f4 = intBitsToFloat2 / 2.0f;
        boolean Ads_z = gH189hEdB.getLayoutDirection() == bf7HG.ADIKda;
        float f5 = (Ads_z ? f : 1.0f - f2) * intBitsToFloat;
        float f6 = (Ads_z ? f2 : 1.0f - f) * intBitsToFloat;
        if (i == 0 || intBitsToFloat2 > intBitsToFloat) {
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f3, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            return;
        }
        float UI_f7 = f3 / 2.0f;
        float f8 = intBitsToFloat - UI_f7;
        if (f5 < UI_f7) {
            f5 = UI_f7;
        }
        if (f5 > f8) {
            f5 = f8;
        }
        if (f6 < UI_f7) {
            f6 = UI_f7;
        }
        if (f6 <= f8) {
            f8 = f6;
        }
        if (Math.abs(f2 - f) > TimelineKeyframeEngine.ezDzCv6) {
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f3, i, null, TimelineKeyframeEngine.ezDzCv6, 480);
        }
    }

    public static final void ul9uLJUM(GH189hEdB gH189hEdB, float f, float f2, long j, rt0wCs rt0wcs) {
        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - (2.0f * (rt0wcs.f6rOkeW / 2.0f));
        gH189hEdB.QVd7WzeM(j, f, f2, (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), rt0wcs);
    }

    public static final void whjgU(final OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, final long j, final float f, final long j2, int i, float f2, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        final xxxBs8 xxxbs82;
        final int i3;
        final float f3;
        float f4;
        int i4;
        a9wpCYS.tGbU5au(-1798883595);
        int i5 = i2 | (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | 1769472;
        if (a9wpCYS.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
            a9wpCYS.nRQYckxJL();
            if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                f4 = 4.0f;
                i4 = 1;
            } else {
                a9wpCYS.VIhQS3();
                i4 = i;
                f4 = f2;
            }
            a9wpCYS.qLct9R1Ik();
            boolean Ads_z = (i5 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == obj) {
                NypfFTf = new GLRender_yfKa3Cq9(27, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf;
            final int i6 = i4;
            final rt0wCs rt0wcs = new rt0wCs(((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).JYycKj(f), TimelineKeyframeEngine.ezDzCv6, i6, 0, null, 26);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(oeH2scV0n2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == obj) {
                NypfFTf2 = new Graphics_e2XuJ(11, oeH2scV0n2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxbs82 = xxxbs8;
            xxxBs8 wZgCypW = K1RHrz.wZgCypW(PoseTrack_JJERC.f6rOkeW(xxxbs82, true, (dLG4I) NypfFTf2), 40.0f);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(oeH2scV0n2) | a9wpCYS.ADIKda(rt0wcs);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == obj) {
                final float f5 = f4;
                Object obj2 = new dLG4I() { // from class: Plua99
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj3) {
                        GH189hEdB gH189hEdB = (GH189hEdB) obj3;
                        float floatValue = ((Number) OeH2scV0n.this.f6rOkeW()).floatValue() * 360.0f;
                        int i7 = i6;
                        float f6 = f5;
                        if (i7 != 0 && Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) <= Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) {
                            f6 += f;
                        }
                        float A05T2PMh = (f6 / ((float) (gH189hEdB.A05T2PMh(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) * 3.141592653589793d))) * 360.0f;
                        float min = Math.min(floatValue, A05T2PMh) + 270.0f + floatValue;
                        float min2 = (360.0f - floatValue) - (Math.min(floatValue, A05T2PMh) * 2.0f);
                        long j3 = j2;
                        rt0wCs rt0wcs2 = rt0wcs;
                        PoseTrack_pRyIHDHp.ul9uLJUM(gH189hEdB, min, min2, j3, rt0wcs2);
                        PoseTrack_pRyIHDHp.ul9uLJUM(gH189hEdB, 270.0f, floatValue, j, rt0wcs2);
                        return RHta768t.f6rOkeW;
                    }
                };
                i6 = i6;
                a9wpCYS.IlzY9q(obj2);
                NypfFTf3 = obj2;
            }
            EffectDef_wUzRf.f6rOkeW(wZgCypW, (dLG4I) NypfFTf3, a9wpCYS, 0);
            f3 = f4;
            i3 = i6;
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
            i3 = i;
            f3 = f2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(xxxbs82, j, f, j2, i3, f3, i2) { // from class: zOiITB
                public final /* synthetic */ xxxBs8 AAWjF6fH;
                public final /* synthetic */ float ETXmI;
                public final /* synthetic */ int LyrUgTu;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ float wZgCypW;
                public final /* synthetic */ long yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(28081);
                    PoseTrack_pRyIHDHp.whjgU(OeH2scV0n.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }
}
