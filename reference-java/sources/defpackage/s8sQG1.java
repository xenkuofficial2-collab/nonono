package defpackage;

import com.alluka.keyflawx.ui.WaveSharpnessHelper;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class s8sQG1 {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(d24Zke.BEZIER, d24Zke.ELASTIC, d24Zke.BOUNCE, d24Zke.OSCILLATE, d24Zke.STEPS);

    public static final void UgSSdblux(OEaAD oEaAD, jpJVk jpjvk, dLG4I dlg4i, dLG4I dlg4i2, int i) {
        Float valueOf = Float.valueOf(1.0f);
        jpjvk.getClass();
        Float valueOf2 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        oEaAD.AAWjF6fH(((Number) dlg4i.invoke(valueOf2)).floatValue(), ((Number) dlg4i2.invoke(valueOf2)).floatValue());
        int i2 = 1;
        if (jpjvk instanceof oXd3UsLWG) {
            oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
            eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
            eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
            if (oxd3uslwg.ul9uLJUM <= 1) {
                oEaAD.HFMOOd6dn(((Number) dlg4i.invoke(Float.valueOf(en7m3vla2.f6rOkeW))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf(en7m3vla2.whjgU))).floatValue(), ((Number) dlg4i.invoke(Float.valueOf(en7m3vla.f6rOkeW))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf(en7m3vla.whjgU))).floatValue(), ((Number) dlg4i.invoke(valueOf)).floatValue(), ((Number) dlg4i2.invoke(valueOf)).floatValue());
                return;
            }
        }
        if (jpjvk instanceof IUa3s0Q0v) {
            IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
            d24Zke d24zke = iUa3s0Q0v.whjgU;
            d24Zke d24zke2 = d24Zke.STEPS;
            if (d24zke == d24zke2) {
                List list = pZuL4W.f6rOkeW;
                LGma1wH l844Z = pZuL4W.l844Z(d24zke2, iUa3s0Q0v.ezDzCv6);
                int JYycKj = ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW);
                if (l844Z.ul9uLJUM == jveii3.IN) {
                    int i3 = 0;
                    while (i3 < JYycKj) {
                        float f = JYycKj;
                        float floatValue = ((Number) dlg4i.invoke(Float.valueOf(i3 / f))).floatValue();
                        i3++;
                        float f2 = i3 / f;
                        oEaAD.ADIKda(floatValue, ((Number) dlg4i2.invoke(Float.valueOf(f2))).floatValue());
                        oEaAD.ADIKda(((Number) dlg4i.invoke(Float.valueOf(f2))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf(f2))).floatValue());
                    }
                    return;
                }
                if (1 > JYycKj) {
                    return;
                }
                while (true) {
                    float f3 = JYycKj;
                    float f4 = i2 / f3;
                    oEaAD.ADIKda(((Number) dlg4i.invoke(Float.valueOf(f4))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf((i2 - 1) / f3))).floatValue());
                    oEaAD.ADIKda(((Number) dlg4i.invoke(Float.valueOf(f4))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf(f4))).floatValue());
                    if (i2 == JYycKj) {
                        return;
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (1 > i) {
            return;
        }
        while (true) {
            float f5 = i2 / i;
            oEaAD.ADIKda(((Number) dlg4i.invoke(Float.valueOf(f5))).floatValue(), ((Number) dlg4i2.invoke(Float.valueOf(jpjvk.whjgU(f5)))).floatValue());
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static final String ezDzCv6(float f) {
        return AudioDecodeAAC_Merged.v1apS("%.2f", Float.valueOf(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final jpJVk jpjvk, final long j, xxxBs8 xxxbs8, float f, float f2, float f3, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        float f4;
        int i3;
        int i4;
        final xxxBs8 xxxbs82;
        final float f5;
        final float f6;
        final float UI_f7;
        d1j8kzvbl v1apS;
        a9wpCYS.tGbU5au(1435571676);
        int i5 = (a9wpCYS.HFMOOd6dn(jpjvk) ? 4 : 2) | i | (a9wpCYS.UgSSdblux(j) ? 32 : 16);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i5 |= 3072;
        } else if ((i & 3072) == 0) {
            f4 = f;
            i5 |= a9wpCYS.ul9uLJUM(f4) ? 2048 : 1024;
            i3 = i2 & 16;
            if (i3 == 0) {
                i5 |= 24576;
            } else if ((i & 24576) == 0) {
                i5 |= a9wpCYS.ul9uLJUM(f2) ? 16384 : 8192;
                i4 = i5 | 196608;
                if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
                    final float f8 = i6 != 0 ? 6.0f : f4;
                    final float Ads_f9 = i3 == 0 ? f2 : 6.0f;
                    boolean Ads_z = ((i4 & 14) == 4) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((i4 & Token.DOT) == 32);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    final float f10 = 1.2f;
                    if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                        dLG4I dlg4i = new dLG4I() { // from class: mT6GXDuj
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj) {
                                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                                gH189hEdB.getClass();
                                jpJVk jpjvk2 = jpJVk.this;
                                DataModel_yluye whjgU = s8sQG1.whjgU(jpjvk2);
                                float floatValue = ((Number) whjgU.ADIKda).floatValue();
                                float floatValue2 = ((Number) whjgU.AAWjF6fH).floatValue();
                                float JYycKj = gH189hEdB.JYycKj(f8);
                                float JYycKj2 = gH189hEdB.JYycKj(Ads_f9);
                                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - (2.0f * JYycKj);
                                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - (2.0f * JYycKj2);
                                float f11 = floatValue2 - floatValue;
                                float f12 = f11 >= 0.001f ? f11 : 0.001f;
                                OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                                s8sQG1.UgSSdblux(f6rOkeW2, jpjvk2, new CjvSq788t(JYycKj, intBitsToFloat, 0), new IOJ7PQW(JYycKj2, floatValue2, f12, intBitsToFloat2, 0), 48);
                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(f10), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS.IlzY9q(dlg4i);
                        NypfFTf = dlg4i;
                    }
                    xxxbs82 = xxxbs8;
                    EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf, a9wpCYS, 6);
                    f6 = f8;
                    UI_f7 = Ads_f9;
                    f5 = 1.2f;
                } else {
                    xxxbs82 = xxxbs8;
                    a9wpCYS.VIhQS3();
                    f5 = f3;
                    f6 = f4;
                    UI_f7 = f2;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: yjSuuNc
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            s8sQG1.f6rOkeW(jpJVk.this, j, xxxbs82, f6, UI_f7, f5, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
            i4 = i5 | 196608;
            if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        f4 = f;
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        i4 = i5 | 196608;
        if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static final String l844Z(d24Zke d24zke, clnTCv2M clntcv2m) {
        d24zke.getClass();
        clntcv2m.getClass();
        int i = KczsITF.f6rOkeW[d24zke.ordinal()];
        return i != 1 ? i != 2 ? (i == 3 || i == 4) ? clntcv2m.WEwnLV8() : i != 5 ? clntcv2m.NiCGPA() : clntcv2m.TLRZkAio() : clntcv2m.P8d6JZ() : clntcv2m.QXwVLq();
    }

    public static final d24Zke ul9uLJUM(jpJVk jpjvk) {
        jpjvk.getClass();
        if (jpjvk instanceof oXd3UsLWG) {
            return d24Zke.BEZIER;
        }
        if (jpjvk instanceof IUa3s0Q0v) {
            d24Zke d24zke = ((IUa3s0Q0v) jpjvk).whjgU;
            return d24zke == d24Zke.WAVE ? d24Zke.OSCILLATE : d24zke;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final DataModel_yluye whjgU(jpJVk jpjvk) {
        DataModel_yluye ezDzCv6;
        jpjvk.getClass();
        float f = TimelineKeyframeEngine.ezDzCv6;
        float f2 = 1.0f;
        for (int i = 0; i < 51; i++) {
            float whjgU = jpjvk.whjgU(i / 50.0f);
            if (whjgU < f) {
                f = whjgU;
            }
            if (whjgU > f2) {
                f2 = whjgU;
            }
        }
        if (jpjvk instanceof oXd3UsLWG) {
            oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
            eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
            eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
            f = Math.min(f, Math.min(en7m3vla2.whjgU, en7m3vla.whjgU));
            f2 = Math.max(f2, Math.max(en7m3vla2.whjgU, en7m3vla.whjgU));
        } else {
            if (!(jpjvk instanceof IUa3s0Q0v)) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
            if (((IUa3s0Q0v) jpjvk).whjgU == d24Zke.OSCILLATE) {
                f2 = WaveSharpnessHelper.resolveOscillateYMax(true, f2);
            }
            if (iWIkxkFAm.ezDzCv6(jpjvk)) {
                ezDzCv6 = iWIkxkFAm.whjgU((IUa3s0Q0v) jpjvk);
            } else {
                List list = pZuL4W.f6rOkeW;
                IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
                ezDzCv6 = pZuL4W.ezDzCv6(iUa3s0Q0v.whjgU, iUa3s0Q0v.ezDzCv6);
            }
            if (ezDzCv6 != null) {
                float floatValue = ((Number) ezDzCv6.AAWjF6fH).floatValue();
                f = Math.min(f, floatValue);
                f2 = Math.max(f2, floatValue);
            }
        }
        float f3 = (f2 - f) * 0.08f;
        return new DataModel_yluye(Float.valueOf(f - f3), Float.valueOf(f2 + f3));
    }
}
