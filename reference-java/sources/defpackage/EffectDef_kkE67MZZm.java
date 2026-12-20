package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_kkE67MZZm implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static PKZt48 ADIKda;

    public static double[] AAWjF6fH(ixiNe ixine) {
        double d = (ixine.UgSSdblux * 3.141592653589793d) / 180.0d;
        double d2 = ((-ixine.l844Z) * 3.141592653589793d) / 180.0d;
        double d3 = ((-ixine.ul9uLJUM) * 3.141592653589793d) / 180.0d;
        return EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(new double[]{Math.cos(d), -Math.sin(d), 0.0d, Math.sin(d), Math.cos(d), 0.0d, 0.0d, 0.0d, 1.0d}, new double[]{Math.cos(d2), 0.0d, Math.sin(d2), 0.0d, 1.0d, 0.0d, -Math.sin(d2), 0.0d, Math.cos(d2)}), new double[]{1.0d, 0.0d, 0.0d, 0.0d, Math.cos(d3), -Math.sin(d3), 0.0d, Math.sin(d3), Math.cos(d3)});
    }

    public static final boolean ETXmI(long j, long j2) {
        return j == j2;
    }

    public static String HFMOOd6dn(String str, String str2) {
        return v9PYFr2V.ETXmI(str, ":", str2);
    }

    public static boolean IexGxNR(byte Ads_b) {
        return Ads_b > -65;
    }

    public static WorkMgr_kKz4q JDp16(String str) {
        try {
            byte[] whjgU = new y81(new ByteArrayInputStream(str.getBytes(y81.whjgU))).f6rOkeW().whjgU();
            try {
                xm1 xm1Var = xm1.f6rOkeW;
                int i = jm1.f6rOkeW;
                hh1 YjE2wtb2 = hh1.YjE2wtb2(whjgU, xm1.whjgU);
                for (gh1 gh1Var : YjE2wtb2.efpUr()) {
                    if (gh1Var.nccOKIk2y().rDKpR1() == 2 || gh1Var.nccOKIk2y().rDKpR1() == 3 || gh1Var.nccOKIk2y().rDKpR1() == 4) {
                        int rDKpR1 = gh1Var.nccOKIk2y().rDKpR1();
                        throw new GeneralSecurityException("keyset contains key material Ads_of type " + (rDKpR1 != 2 ? rDKpR1 != 3 ? rDKpR1 != 4 ? rDKpR1 != 5 ? rDKpR1 != 6 ? "UNRECOGNIZED" : "REMOTE" : "ASYMMETRIC_PUBLIC" : "ASYMMETRIC_PRIVATE" : "SYMMETRIC" : "UNKNOWN_KEYMATERIAL") + " for type url " + gh1Var.nccOKIk2y().nccOKIk2y());
                    }
                }
                return WorkMgr_kKz4q.LyrUgTu(YjE2wtb2);
            } catch (pn1 unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            Analytics_BvM6dqV.QVd7WzeM("Parse keyset failed");
            return null;
        }
    }

    public static final PKZt48 K9OlLG() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.SwapHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = lwH0w.HFMOOd6dn(6.99f, 11.0f, 3.0f, 15.0f);
        HFMOOd6dn.ADIKda(3.99f, 4.0f);
        HFMOOd6dn.LyrUgTu(-3.0f);
        HFMOOd6dn.UgSSdblux(14.0f);
        HFMOOd6dn.LyrUgTu(-2.0f);
        HFMOOd6dn.UgSSdblux(6.99f);
        HFMOOd6dn.LyrUgTu(-3.0f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(21.0f, 9.0f);
        HFMOOd6dn.ADIKda(-3.99f, -4.0f);
        HFMOOd6dn.LyrUgTu(3.0f);
        HFMOOd6dn.UgSSdblux(10.0f);
        HFMOOd6dn.LyrUgTu(2.0f);
        HFMOOd6dn.HFMOOd6dn(7.01f);
        HFMOOd6dn.LyrUgTu(3.0f);
        HFMOOd6dn.pCMOplmOO(21.0f, 9.0f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static final HNN5Y LjzdkTaiR(Set set, Timeline_xsf5Ve8AE xsf5ve8ae, long j, boolean Ads_z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean contains = set.contains(Ads_z ? WelpCxzvB.STROKE_COLOR : WelpCxzvB.FILL_COLOR);
        boolean contains2 = set.contains(Ads_z ? WelpCxzvB.STROKE_HSB : WelpCxzvB.FILL_HSB);
        if (!contains && !contains2) {
            return null;
        }
        List f6rOkeW = xsf5ve8ae.f6rOkeW(Ads_z ? WelpCxzvB.STROKE_COLOR : WelpCxzvB.FILL_COLOR);
        List f6rOkeW2 = xsf5ve8ae.f6rOkeW(Ads_z ? WelpCxzvB.STROKE_HSB : WelpCxzvB.FILL_HSB);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW.get(0), j), TimelineKeyframeEngine.ezDzCv6, 255.0f) / 255.0f;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW.get(1), j), TimelineKeyframeEngine.ezDzCv6, 255.0f) / 255.0f;
        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW.get(2), j), TimelineKeyframeEngine.ezDzCv6, 255.0f) / 255.0f;
        float UI_f7 = contains ? 1.0f : 0.0f;
        float l844Z = contains2 ? o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW2.get(0), j) : 0.0f;
        float l844Z2 = contains2 ? o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW2.get(1), j) / 100.0f : TimelineKeyframeEngine.ezDzCv6;
        float l844Z3 = contains2 ? o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW2.get(2), j) / 100.0f : TimelineKeyframeEngine.ezDzCv6;
        if (contains) {
            float f8 = l844Z2;
            f = l844Z;
            f2 = j8bBm6Bc;
            f3 = j8bBm6Bc2;
            f4 = f8;
            f5 = j8bBm6Bc3;
            f6 = EffectDef_p54LN8d.j8bBm6Bc(o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) f6rOkeW.get(3), j), TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f;
        } else {
            float Ads_f9 = l844Z2;
            f = l844Z;
            f2 = j8bBm6Bc;
            f3 = j8bBm6Bc2;
            f4 = Ads_f9;
            f5 = j8bBm6Bc3;
            f6 = 1.0f;
        }
        return new HNN5Y(f2, f3, f5, UI_f7, f, f4, l844Z3, f6);
    }

    public static double LyrUgTu(ixiNe ixine, float f) {
        return (f / 2.0d) / Math.tan((((float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(ixine.HFMOOd6dn, 0.05f, 20.0f))) * 2.0d)) * 3.141592653589793d) / 360.0d);
    }

    public static float[] O6GpiiET(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (Math.abs(f5) < 1.0E-9f || Math.abs(f6) < 1.0E-9f) ? new float[9] : new float[]{f5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -f6, TimelineKeyframeEngine.ezDzCv6, f, f4, 1.0f};
    }

    public static float[] QVd7WzeM(float[] fArr, float[] fArr2) {
        fArr.getClass();
        float[] fArr3 = new float[9];
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                float f = TimelineKeyframeEngine.ezDzCv6;
                for (int i3 = 0; i3 < 3; i3++) {
                    f += fArr[(i3 * 3) + i2] * fArr2[(i * 3) + i3];
                }
                fArr3[(i * 3) + i2] = f;
            }
        }
        return fArr3;
    }

    public static final void UgSSdblux(final xwLV3Abo9 xwlv3abo9, xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz, long j, long j2, long j3, long j4, long j5, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        final xxxBs8 xxxbs82;
        final QSmcwHoKz qSmcwHoKz2;
        final long j6;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        long ul9uLJUM;
        long ul9uLJUM2;
        QSmcwHoKz qSmcwHoKz3;
        xxxBs8 xxxbs83;
        int i3;
        long j11;
        long j12;
        long j13;
        a9wpCYS.tGbU5au(274621471);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xwlv3abo9) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if (a9wpCYS.EdgpIq(i4 & 1, (38347923 & i4) != 38347922)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                QSmcwHoKz f6rOkeW = dFlWMLlNw.f6rOkeW(Timeline_lEaEuxc.jFnKp, a9wpCYS);
                ul9uLJUM = frhJOs.ul9uLJUM(Timeline_lEaEuxc.IexGxNR, a9wpCYS);
                ul9uLJUM2 = frhJOs.ul9uLJUM(Timeline_lEaEuxc.DeqBrqJkz, a9wpCYS);
                h7SNN h7snn = Timeline_lEaEuxc.j8bBm6Bc;
                long ul9uLJUM3 = frhJOs.ul9uLJUM(h7snn, a9wpCYS);
                long ul9uLJUM4 = frhJOs.ul9uLJUM(h7snn, a9wpCYS);
                long ul9uLJUM5 = frhJOs.ul9uLJUM(Timeline_lEaEuxc.HyZdy, a9wpCYS);
                int i5 = i4 & (-268434433);
                qSmcwHoKz3 = f6rOkeW;
                xxxbs83 = Ag92vGOx1.f6rOkeW;
                i3 = i5;
                j11 = ul9uLJUM3;
                j12 = ul9uLJUM4;
                j13 = ul9uLJUM5;
            } else {
                a9wpCYS.VIhQS3();
                int i6 = i4 & (-268434433);
                qSmcwHoKz3 = qSmcwHoKz;
                ul9uLJUM = j;
                ul9uLJUM2 = j2;
                j11 = j3;
                j12 = j4;
                j13 = j5;
                i3 = i6;
                xxxbs83 = xxxbs8;
            }
            a9wpCYS.qLct9R1Ik();
            xwlv3abo9.f6rOkeW.getClass();
            a9wpCYS.rinpGNjq6(-663517017);
            a9wpCYS.VqSO4Lt(false);
            xwlv3abo9.f6rOkeW.getClass();
            a9wpCYS.rinpGNjq6(-662974393);
            a9wpCYS.VqSO4Lt(false);
            QSmcwHoKz qSmcwHoKz4 = qSmcwHoKz3;
            long j14 = ul9uLJUM;
            long j15 = ul9uLJUM2;
            j9 = j12;
            j10 = j13;
            l844Z(MediaCodec_X5PRUel.LyrUgTu(xxxbs83, 12.0f), null, null, qSmcwHoKz4, j14, j15, j9, j10, EffectDef_ahYTF0COw.ABtCvv(-1266389126, new Voi3M(xwlv3abo9, 1), a9wpCYS), a9wpCYS, ((i3 << 3) & 7168) | 805306368);
            xxxbs82 = xxxbs83;
            qSmcwHoKz2 = qSmcwHoKz4;
            j6 = j14;
            j7 = j15;
            j8 = j11;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            qSmcwHoKz2 = qSmcwHoKz;
            j6 = j;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: gYXmUql
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    EffectDef_kkE67MZZm.UgSSdblux(xwLV3Abo9.this, xxxbs82, qSmcwHoKz2, j6, j7, j8, j9, j10, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static float[] VqSO4Lt(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float UI_f7 = fArr[2];
        float f8 = fArr[5];
        float Ads_f9 = fArr[8];
        float[] fArr2 = {(f5 * Ads_f9) - (f6 * f8), (f6 * UI_f7) - (f4 * Ads_f9), (f4 * f8) - (f5 * UI_f7), (f3 * f8) - (f2 * Ads_f9), (Ads_f9 * f) - (f3 * UI_f7), (UI_f7 * f2) - (f8 * f), (f2 * f6) - (f3 * f5), (f3 * f4) - (f6 * f), (f5 * f) - (f4 * f2)};
        float f10 = (f3 * fArr2[2]) + (f2 * fArr2[1]) + (f * fArr2[0]);
        if (Math.abs(f10) > Float.MAX_VALUE || Math.abs(f10) < 1.0E-6f) {
            return null;
        }
        float[] fArr3 = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr3[i] = fArr2[i] / f10;
        }
        return fArr3;
    }

    public static boolean YjE2wtb2(String str) {
        int i;
        int length = str.length();
        if (1 <= length && length < 17) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static float[] efpUr(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        float[] fArr5;
        fArr.getClass();
        fArr2.getClass();
        fArr3.getClass();
        fArr4.getClass();
        float[] nccOKIk2y = nccOKIk2y(fArr, fArr2, fArr3, fArr4);
        if (nccOKIk2y == null) {
            return new float[9];
        }
        float f = nccOKIk2y[0];
        float f2 = nccOKIk2y[1];
        float f3 = nccOKIk2y[2];
        float f4 = nccOKIk2y[3];
        float f5 = nccOKIk2y[4];
        float f6 = nccOKIk2y[5];
        float UI_f7 = nccOKIk2y[6];
        float f8 = nccOKIk2y[7];
        float Ads_f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr2[0];
        float f12 = fArr2[1];
        float f13 = fArr4[0];
        float f14 = fArr4[1];
        float f15 = fArr3[0];
        float f16 = fArr3[1];
        float f17 = f5 - (f6 * f8);
        float f18 = (f3 * f8) - f2;
        float f19 = (f2 * f6) - (f3 * f5);
        float f20 = (f6 * UI_f7) - f4;
        float f21 = f - (f3 * UI_f7);
        float f22 = (f3 * f4) - (f6 * f);
        float f23 = (f4 * f8) - (f5 * UI_f7);
        float f24 = (UI_f7 * f2) - (f8 * f);
        float f25 = (f * f5) - (f2 * f4);
        if (Math.abs(f25) < 1.0E-9f && Math.abs(f23) < 1.0E-9f && Math.abs(f24) < 1.0E-9f) {
            return new float[9];
        }
        float f26 = f13 - Ads_f9;
        float f27 = f14 - f10;
        float f28 = f15 - f11;
        float f29 = f16 - f12;
        float f30 = (f26 * f29) - (f27 * f28);
        if (Math.abs(f30) < 1.0E-9f) {
            fArr5 = new float[]{(((Ads_f9 + f11) + f13) + f15) / 4.0f, (((f10 + f12) + f14) + f16) / 4.0f};
        } else {
            float f31 = (((f11 - Ads_f9) * f29) - ((f12 - f10) * f28)) / f30;
            fArr5 = new float[]{(f26 * f31) + Ads_f9, (f31 * f27) + f10};
        }
        float kYyJL6z = x81uH1X.kYyJL6z(f24, fArr5[1], fArr5[0] * f23, f25);
        if (Math.abs(kYyJL6z) < 1.0E-9f) {
            return new float[9];
        }
        float f32 = 1.0f / kYyJL6z;
        return new float[]{f17 * f32, f20 * f32, f23 * f32, f18 * f32, f21 * f32, f24 * f32, f19 * f32, f22 * f32, f25 * f32};
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, HZG6iE9 hZG6iE93, HZG6iE9 hZG6iE94, int i, final long j, long j2, q5Ppg q5ppg, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        xxxBs8 xxxbs82;
        int i4;
        HZG6iE9 hZG6iE95;
        int i5;
        HZG6iE9 hZG6iE96;
        int i6;
        PoseTrack_I5TUgJER i5TUgJER2;
        final HZG6iE9 hZG6iE97;
        final int i7;
        final long j3;
        final q5Ppg q5ppg2;
        final xxxBs8 xxxbs83;
        final HZG6iE9 hZG6iE98;
        final HZG6iE9 hZG6iE99;
        final HZG6iE9 hZG6iE910;
        d1j8kzvbl v1apS;
        q5Ppg zCMrCxvb;
        int Ads_i8;
        HZG6iE9 hZG6iE911;
        xxxBs8 xxxbs84;
        HZG6iE9 hZG6iE912;
        HZG6iE9 hZG6iE913;
        long j4;
        int UI_i9;
        a9wpCYS.tGbU5au(-1211482744);
        int i10 = i3 & 1;
        if (i10 != 0) {
            i4 = i2 | 6;
            xxxbs82 = xxxbs8;
        } else if ((i2 & 6) == 0) {
            xxxbs82 = xxxbs8;
            i4 = (a9wpCYS.HFMOOd6dn(xxxbs82) ? 4 : 2) | i2;
        } else {
            xxxbs82 = xxxbs8;
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            hZG6iE95 = hZG6iE9;
            i4 |= a9wpCYS.ADIKda(hZG6iE95) ? 32 : 16;
            int i12 = i4 | 384;
            i5 = i3 & 8;
            if (i5 == 0) {
                i12 = i4 | 3456;
            } else if ((i2 & 3072) == 0) {
                hZG6iE96 = hZG6iE93;
                i12 |= a9wpCYS.ADIKda(hZG6iE96) ? 2048 : 1024;
                i6 = i12 | 221184;
                if ((1572864 & i2) == 0) {
                    i6 |= a9wpCYS.UgSSdblux(j) ? 1048576 : 524288;
                }
                if ((i2 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                if ((100663296 & i2) == 0) {
                    i6 |= 33554432;
                }
                if ((805306368 & i2) == 0) {
                    i5TUgJER2 = i5TUgJER;
                    i6 |= a9wpCYS.ADIKda(i5TUgJER2) ? 536870912 : 268435456;
                } else {
                    i5TUgJER2 = i5TUgJER;
                }
                if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
                    a9wpCYS.nRQYckxJL();
                    if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                        if (i10 != 0) {
                            xxxbs82 = Ag92vGOx1.f6rOkeW;
                        }
                        if (i11 != 0) {
                            hZG6iE95 = RbXx0Fb.f6rOkeW;
                        }
                        PoseTrack_I5TUgJER i5TUgJER3 = RbXx0Fb.whjgU;
                        if (i5 != 0) {
                            hZG6iE96 = RbXx0Fb.ezDzCv6;
                        }
                        PoseTrack_I5TUgJER i5TUgJER4 = RbXx0Fb.ul9uLJUM;
                        long whjgU = frhJOs.whjgU(j, a9wpCYS);
                        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
                        zCMrCxvb = new ZCMrCxvb(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).HFMOOd6dn, PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).whjgU);
                        Ads_i8 = i6 & (-264241153);
                        hZG6iE911 = i5TUgJER3;
                        xxxbs84 = xxxbs82;
                        hZG6iE912 = hZG6iE96;
                        hZG6iE913 = i5TUgJER4;
                        j4 = whjgU;
                        UI_i9 = 2;
                    } else {
                        a9wpCYS.VIhQS3();
                        hZG6iE911 = hZG6iE92;
                        hZG6iE913 = hZG6iE94;
                        UI_i9 = i;
                        zCMrCxvb = q5ppg;
                        Ads_i8 = i6 & (-264241153);
                        xxxbs84 = xxxbs82;
                        hZG6iE912 = hZG6iE96;
                        j4 = j2;
                    }
                    HZG6iE9 hZG6iE914 = hZG6iE95;
                    a9wpCYS.qLct9R1Ik();
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(zCMrCxvb);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    Object obj = FIgRr.f6rOkeW;
                    if (HFMOOd6dn || NypfFTf == obj) {
                        NypfFTf = new YFwnwbi(zCMrCxvb);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    YFwnwbi yFwnwbi = (YFwnwbi) NypfFTf;
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(yFwnwbi) | a9wpCYS.HFMOOd6dn(zCMrCxvb);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    int i13 = 12;
                    if (HFMOOd6dn2 || NypfFTf2 == obj) {
                        NypfFTf2 = new Graphics_HFC7p(yFwnwbi, i13, zCMrCxvb);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    PoseTrack_FkG7Z0.f6rOkeW(EffectDef_wMIEmhTEE.JYycKj(xxxbs84, new PoseTrack_ADRHX(10, (dLG4I) NypfFTf2)), null, j, j4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, EffectDef_ahYTF0COw.ABtCvv(848889571, new qPxVEu9(UI_i9, hZG6iE914, i5TUgJER2, hZG6iE912, hZG6iE913, yFwnwbi, hZG6iE911), a9wpCYS), a9wpCYS, ((Ads_i8 >> 12) & 896) | 12582912, Token.EXPORT);
                    j3 = j4;
                    q5ppg2 = zCMrCxvb;
                    i7 = UI_i9;
                    hZG6iE99 = hZG6iE914;
                    xxxbs83 = xxxbs84;
                    hZG6iE98 = hZG6iE912;
                    hZG6iE910 = hZG6iE913;
                    hZG6iE97 = hZG6iE911;
                } else {
                    a9wpCYS.VIhQS3();
                    hZG6iE97 = hZG6iE92;
                    i7 = i;
                    j3 = j2;
                    q5ppg2 = q5ppg;
                    xxxbs83 = xxxbs82;
                    hZG6iE98 = hZG6iE96;
                    hZG6iE99 = hZG6iE95;
                    hZG6iE910 = hZG6iE94;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: rE1wP
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                            EffectDef_kkE67MZZm.ezDzCv6(xxxBs8.this, hZG6iE99, hZG6iE97, hZG6iE98, hZG6iE910, i7, j, j3, q5ppg2, i5TUgJER, (PoseTrack_A9wpCYS) obj2, YjE2wtb2, i3);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
            hZG6iE96 = hZG6iE93;
            i6 = i12 | 221184;
            if ((1572864 & i2) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((100663296 & i2) == 0) {
            }
            if ((805306368 & i2) == 0) {
            }
            if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        hZG6iE95 = hZG6iE9;
        int i122 = i4 | 384;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        hZG6iE96 = hZG6iE93;
        i6 = i122 | 221184;
        if ((1572864 & i2) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((100663296 & i2) == 0) {
        }
        if ((805306368 & i2) == 0) {
        }
        if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static String kYyJL6z(String str) {
        str.getClass();
        if (!str.startsWith("param:") || !T2AXuk0.BeCsUfuE(str, ":value", false)) {
            return null;
        }
        String ICM9sxe = FrFCZD.ICM9sxe(FrFCZD.IlzY9q(str, "param:"), ":value");
        if (YjE2wtb2(ICM9sxe)) {
            return ICM9sxe;
        }
        return null;
    }

    public static final void l844Z(final xxxBs8 xxxbs8, final HZG6iE9 hZG6iE9, final HZG6iE9 hZG6iE92, final QSmcwHoKz qSmcwHoKz, final long j, final long j2, final long j3, final long j4, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        HZG6iE9 hZG6iE93;
        HZG6iE9 hZG6iE94;
        QSmcwHoKz qSmcwHoKz2;
        long j5;
        a9wpCYS.tGbU5au(-1218779924);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            hZG6iE93 = hZG6iE9;
            i2 |= a9wpCYS.ADIKda(hZG6iE93) ? 32 : 16;
        } else {
            hZG6iE93 = hZG6iE9;
        }
        if ((i & 384) == 0) {
            hZG6iE94 = hZG6iE92;
            i2 |= a9wpCYS.ADIKda(hZG6iE94) ? 256 : Token.CATCH;
        } else {
            hZG6iE94 = hZG6iE92;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            qSmcwHoKz2 = qSmcwHoKz;
            i2 |= a9wpCYS.HFMOOd6dn(qSmcwHoKz2) ? 16384 : 8192;
        } else {
            qSmcwHoKz2 = qSmcwHoKz;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            j5 = j3;
            i2 |= a9wpCYS.UgSSdblux(j5) ? 8388608 : 4194304;
        } else {
            j5 = j3;
        }
        if ((100663296 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 536870912 : 268435456;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (306783379 & i2) != 306783378)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            float f = Timeline_lEaEuxc.BeCsUfuE;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1343524879, new jwI4oo(hZG6iE93, i5TUgJER, hZG6iE94, j5, j4), a9wpCYS);
            int i3 = (i2 & 14) | 12779520;
            int i4 = i2 >> 9;
            PoseTrack_FkG7Z0.f6rOkeW(xxxbs8, qSmcwHoKz2, j, j2, TimelineKeyframeEngine.ezDzCv6, f, null, ABtCvv, a9wpCYS, i3 | (i4 & Token.DOT) | (i4 & 896) | (i4 & 7168), 80);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: Z4uTT1eYq
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    EffectDef_kkE67MZZm.l844Z(xxxBs8.this, hZG6iE9, hZG6iE92, qSmcwHoKz, j, j2, j3, j4, i5TUgJER, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static float[] nccOKIk2y(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        float YjE2wtb2;
        float YjE2wtb22;
        float f;
        float f2;
        float f3;
        float f4;
        float f5 = fArr[0];
        float f6 = fArr[1];
        float UI_f7 = fArr2[0];
        float f8 = fArr2[1];
        float Ads_f9 = fArr4[0];
        float f10 = fArr4[1];
        float f11 = fArr3[0];
        float f12 = fArr3[1];
        float f13 = ((f5 - UI_f7) + Ads_f9) - f11;
        float f14 = ((f6 - f8) + f10) - f12;
        if (Math.abs(f13) >= 1.0E-9f || Math.abs(f14) >= 1.0E-9f) {
            float f15 = UI_f7 - Ads_f9;
            float f16 = f8 - f10;
            float f17 = f11 - Ads_f9;
            float f18 = f12 - f10;
            float f19 = (f15 * f18) - (f16 * f17);
            if (Math.abs(f19) < 1.0E-9f) {
                return null;
            }
            YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(f17, f14, f18 * f13, f19);
            YjE2wtb22 = H6OWkXZ5h.YjE2wtb2(f13, f16, f15 * f14, f19);
            f = (UI_f7 * YjE2wtb2) + (UI_f7 - f5);
            f2 = (f11 * YjE2wtb22) + (f11 - f5);
            f3 = (f8 * YjE2wtb2) + (f8 - f6);
            f4 = (f12 * YjE2wtb22) + (f12 - f6);
        } else {
            f = UI_f7 - f5;
            f2 = f11 - f5;
            f3 = f8 - f6;
            f4 = f12 - f6;
            YjE2wtb2 = TimelineKeyframeEngine.ezDzCv6;
            YjE2wtb22 = 0.0f;
        }
        return new float[]{f, f2, f5, f3, f4, f6, YjE2wtb2, YjE2wtb22};
    }

    public static String pCMOplmOO(String str, String str2, String str3) {
        return str + ":" + str2 + ":" + str3;
    }

    public static final boolean qLct9R1Ik(Object obj) {
        return obj == EffectDef_kg2B870dM.whjgU;
    }

    public static float[] rGxYDgGQl(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        fArr.getClass();
        fArr2.getClass();
        fArr3.getClass();
        fArr4.getClass();
        float[] nccOKIk2y = nccOKIk2y(fArr, fArr2, fArr3, fArr4);
        if (nccOKIk2y == null) {
            return new float[9];
        }
        float f = nccOKIk2y[0];
        float f2 = nccOKIk2y[1];
        float f3 = nccOKIk2y[2];
        float f4 = nccOKIk2y[3];
        float f5 = nccOKIk2y[4];
        float f6 = nccOKIk2y[5];
        float UI_f7 = nccOKIk2y[6];
        float f8 = nccOKIk2y[7];
        return Math.abs((((f4 * f8) - (f5 * UI_f7)) * f3) + (x81uH1X.whjgU(f6, f8, f5, f) - ((f4 - (f6 * UI_f7)) * f2))) < 1.0E-9f ? new float[9] : new float[]{f, f4, UI_f7, f2, f5, f8, f3, f6, 1.0f};
    }

    public static a1eFj rj2oTU(sV0X9q sv0x9q, fHqyRIS fhqyris) {
        if (sv0x9q == null || !sv0x9q.f6rOkeW) {
            return null;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(sv0x9q.whjgU, 1, 8);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(sv0x9q.ezDzCv6, 1, 8);
        int i = Nz1TwXGk + 1;
        int i2 = (Nz1TwXGk2 + 1) * i;
        List list = sv0x9q.ADIKda;
        List list2 = fhqyris != null ? fhqyris.pCMOplmOO : null;
        if (list2 == null) {
            list2 = iSrlW8ZYG.ADIKda;
        }
        int i3 = 2;
        float[] fArr = new float[i2 * 2];
        if (Nz1TwXGk2 >= 0) {
            int i4 = 0;
            while (true) {
                float f = sv0x9q.UgSSdblux;
                float f2 = (((sv0x9q.pCMOplmOO - f) * i4) / Nz1TwXGk2) + f;
                if (Nz1TwXGk >= 0) {
                    int i5 = 0;
                    while (true) {
                        float f3 = sv0x9q.l844Z;
                        float f4 = (((sv0x9q.HFMOOd6dn - f3) * i5) / Nz1TwXGk) + f3;
                        int ul9uLJUM = lwH0w.ul9uLJUM(i4, i, i5, i3);
                        if (ul9uLJUM < list.size()) {
                            f4 += ((Number) list.get(ul9uLJUM)).floatValue();
                        }
                        int i6 = ul9uLJUM + 1;
                        float floatValue = i6 < list.size() ? ((Number) list.get(i6)).floatValue() + f2 : f2;
                        if (ul9uLJUM < list2.size()) {
                            f4 += ((Number) list2.get(ul9uLJUM)).floatValue();
                        }
                        if (i6 < list2.size()) {
                            floatValue += ((Number) list2.get(i6)).floatValue();
                        }
                        fArr[ul9uLJUM] = f4;
                        fArr[i6] = floatValue;
                        if (i5 == Nz1TwXGk) {
                            break;
                        }
                        i5++;
                        i3 = 2;
                    }
                }
                if (i4 == Nz1TwXGk2) {
                    break;
                }
                i4++;
                i3 = 2;
            }
        }
        return new a1eFj(Nz1TwXGk, Nz1TwXGk2, sv0x9q.ul9uLJUM, sv0x9q.l844Z, sv0x9q.UgSSdblux, sv0x9q.HFMOOd6dn, sv0x9q.pCMOplmOO, fArr);
    }

    public static boolean u7AVZt5(ixiNe ixine, double[] dArr, double[] dArr2, double d, double d2, double d3, double d4, double[] dArr3) {
        double d5;
        double[] A05T2PMh = EffectDef_kpF3wsvz.A05T2PMh(dArr, d2 - dArr2[0], d3 - dArr2[1], d4 - dArr2[2]);
        double d6 = A05T2PMh[2];
        if (d6 <= 1.0E-6d) {
            return false;
        }
        double d7 = (A05T2PMh[0] * d) / d6;
        double d8 = (A05T2PMh[1] * d) / d6;
        rb3uIK rb3uik = ixine.pCMOplmOO;
        if (rb3uik == null) {
            d5 = d7;
        } else {
            d5 = (rb3uik.whjgU * d8) + (rb3uik.f6rOkeW * d7) + rb3uik.ezDzCv6;
        }
        dArr3[0] = d5;
        if (rb3uik != null) {
            d8 = rb3uik.UgSSdblux + (rb3uik.l844Z * d8) + (rb3uik.ul9uLJUM * d7);
        }
        dArr3[1] = d8;
        if (dArr3.length > 2) {
            dArr3[2] = d6;
        }
        return true;
    }

    public static final void ul9uLJUM(int i, HZG6iE9 hZG6iE9, PoseTrack_I5TUgJER i5TUgJER, HZG6iE9 hZG6iE92, HZG6iE9 hZG6iE93, q5Ppg q5ppg, HZG6iE9 hZG6iE94, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        int i4;
        int i5;
        a9wpCYS.tGbU5au(-280287501);
        int i6 = i2 | (a9wpCYS.l844Z(i) ? 4 : 2) | (a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16) | (a9wpCYS.ADIKda(i5TUgJER) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(hZG6iE92) ? 2048 : 1024) | (a9wpCYS.ADIKda(hZG6iE93) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(q5ppg) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(hZG6iE94) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i6 & 1, (599187 & i6) != 599186)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = new kSN462g0y();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            kSN462g0y ksn462g0y = (kSN462g0y) NypfFTf;
            boolean Ads_z = (i6 & Token.DOT) == 32;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf2 == obj) {
                NypfFTf2 = new PoseTrack_I5TUgJER(new PoseTrack_r6LxheEYc(7, hZG6iE9), true, 605195056);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            HZG6iE9 hZG6iE95 = (HZG6iE9) NypfFTf2;
            boolean z2 = (i6 & 7168) == 2048;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            int i7 = 6;
            if (z2 || NypfFTf3 == obj) {
                NypfFTf3 = new PoseTrack_I5TUgJER(new PoseTrack_r6LxheEYc(i7, hZG6iE92), true, 418899191);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            HZG6iE9 hZG6iE96 = (HZG6iE9) NypfFTf3;
            boolean z3 = (57344 & i6) == 16384;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf4 == obj) {
                NypfFTf4 = new PoseTrack_I5TUgJER(new PoseTrack_r6LxheEYc(5, hZG6iE93), true, 338600263);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            HZG6iE9 hZG6iE97 = (HZG6iE9) NypfFTf4;
            boolean Ads_z4 = (i6 & 896) == 256;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (Ads_z4 || NypfFTf5 == obj) {
                i3 = i6;
                NypfFTf5 = new PoseTrack_I5TUgJER(new PoseTrack_xxMXqPJ(i5TUgJER, ksn462g0y, 6), true, -1776388365);
                a9wpCYS.IlzY9q(NypfFTf5);
            } else {
                i3 = i6;
            }
            HZG6iE9 hZG6iE98 = (HZG6iE9) NypfFTf5;
            boolean z5 = (i3 & 3670016) == 1048576;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (z5 || NypfFTf6 == obj) {
                NypfFTf6 = new PoseTrack_I5TUgJER(new PoseTrack_r6LxheEYc(4, hZG6iE94), true, -1731662488);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            HZG6iE9 hZG6iE99 = (HZG6iE9) NypfFTf6;
            boolean HFMOOd6dn = ((i3 & 458752) == 131072) | a9wpCYS.HFMOOd6dn(hZG6iE95) | a9wpCYS.HFMOOd6dn(hZG6iE96) | a9wpCYS.HFMOOd6dn(hZG6iE97) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(hZG6iE99) | a9wpCYS.HFMOOd6dn(hZG6iE98);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf7 == obj) {
                i4 = 0;
                i5 = 1;
                Object hhivn = new PoseTrack_hHIvn(q5ppg, hZG6iE95, hZG6iE96, hZG6iE97, i, hZG6iE99, ksn462g0y, hZG6iE98);
                a9wpCYS.IlzY9q(hhivn);
                NypfFTf7 = hhivn;
            } else {
                i4 = 0;
                i5 = 1;
            }
            EffectDef_gFtJR2g0.K9OlLG(null, (HZG6iE9) NypfFTf7, a9wpCYS, i4, i5);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IvNNCZXV(i, hZG6iE9, i5TUgJER, hZG6iE92, hZG6iE93, q5ppg, hZG6iE94, i2);
        }
    }

    public static float[] v1apS(float f, float f2, float[] fArr) {
        float f3 = (fArr[5] * f2) + (fArr[2] * f) + fArr[8];
        if (Math.abs(f3) < 1.0E-9f) {
            return new float[9];
        }
        float f4 = 1.0f / f3;
        float[] fArr2 = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr2[i] = fArr[i] * f4;
        }
        return fArr2;
    }

    public static int wDcZsq(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }

    public static float[] wG8XtF(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (Math.abs(f5) < 1.0E-9f || Math.abs(f6) < 1.0E-9f) ? new float[9] : new float[]{1.0f / f5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (-1.0f) / f6, TimelineKeyframeEngine.ezDzCv6, (-f) / f5, f4 / f6, 1.0f};
    }

    public static final LVYjUYW wZgCypW(Object obj) {
        if (obj != EffectDef_kg2B870dM.whjgU) {
            return (LVYjUYW) obj;
        }
        Analytics_xd5R7wH.UgSSdblux("Does not contain segment");
        return null;
    }

    public static final void whjgU(PoseTrack_I5TUgJER i5TUgJER, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, k9aSAXlAz k9asaxlaz, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        HZG6iE9 hZG6iE93;
        HZG6iE9 hZG6iE94;
        k9aSAXlAz k9asaxlaz2;
        long j3;
        boolean Ads_z;
        int i2;
        boolean z2;
        a9wpCYS.tGbU5au(-931325388);
        int i3 = i | (a9wpCYS.ADIKda(i5TUgJER) ? 4 : 2) | (a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16) | (a9wpCYS.ADIKda(hZG6iE92) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            float f = hZG6iE92 == null ? 8.0f : TimelineKeyframeEngine.ezDzCv6;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, 16.0f, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, 10);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_Onhx0(9);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf;
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, qLct9R1Ik);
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
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "text"), TimelineKeyframeEngine.ezDzCv6, 6.0f, 1);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int YjE2wtb22 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb22))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb22, a9wpCYS, YjE2wtb22, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            lwH0w.O6GpiiET(i3 & 14, i5TUgJER, a9wpCYS, true);
            if (hZG6iE9 != null) {
                a9wpCYS.rinpGNjq6(-1014168049);
                xxxBs8 ezDzCv6 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "action");
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                int YjE2wtb23 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
                SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv6);
                a9wpCYS.WfEYtijf();
                i2 = 8;
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb23))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb23, a9wpCYS, YjE2wtb23, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
                k9asaxlaz2 = k9asaxlaz;
                hZG6iE93 = hZG6iE9;
                EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{v9PYFr2V.UgSSdblux(j, Ucrd6dHCp.f6rOkeW), PoseTrack_SOH0xex.f6rOkeW.f6rOkeW(k9asaxlaz2)}, hZG6iE93, a9wpCYS, 8 | (i3 & Token.DOT));
                a9wpCYS.VqSO4Lt(true);
                Ads_z = false;
                a9wpCYS.VqSO4Lt(false);
            } else {
                hZG6iE93 = hZG6iE9;
                k9asaxlaz2 = k9asaxlaz;
                Ads_z = false;
                i2 = 8;
                a9wpCYS.rinpGNjq6(-1013852841);
                a9wpCYS.VqSO4Lt(false);
            }
            if (hZG6iE92 != null) {
                a9wpCYS.rinpGNjq6(-1013804481);
                xxxBs8 ezDzCv62 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "dismissAction");
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, Ads_z);
                int YjE2wtb24 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
                SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb24))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb24, a9wpCYS, YjE2wtb24, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH4);
                j3 = j2;
                UI_l8wZe UgSSdblux = v9PYFr2V.UgSSdblux(j3, Ucrd6dHCp.f6rOkeW);
                int i4 = i2 | ((i3 >> 3) & Token.DOT);
                hZG6iE94 = hZG6iE92;
                EffectDef_gFtJR2g0.ezDzCv6(UgSSdblux, hZG6iE94, a9wpCYS, i4);
                z2 = true;
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(false);
            } else {
                hZG6iE94 = hZG6iE92;
                j3 = j2;
                z2 = true;
                a9wpCYS.rinpGNjq6(-1013535401);
                a9wpCYS.VqSO4Lt(Ads_z);
            }
            a9wpCYS.VqSO4Lt(z2);
        } else {
            hZG6iE93 = hZG6iE9;
            hZG6iE94 = hZG6iE92;
            k9asaxlaz2 = k9asaxlaz;
            j3 = j2;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            HZG6iE9 hZG6iE95 = hZG6iE93;
            v1apS.ul9uLJUM = new TrDBis2(i5TUgJER, hZG6iE95, hZG6iE94, k9asaxlaz2, j, j3, i);
        }
    }

    public static double[] yzolvGg(ixiNe ixine, float f) {
        return new double[]{ixine.f6rOkeW, ixine.whjgU, ixine.ezDzCv6 - ((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))))};
    }

    public abstract boolean BeCsUfuE(s40 s40Var, nw nwVar, nw nwVar2);

    public abstract boolean HyZdy(fx fxVar, cx cxVar, cx cxVar2);

    public abstract void Nz1TwXGk(cx cxVar, Thread thread);

    public abstract void j8bBm6Bc(cx cxVar, cx cxVar2);

    public abstract boolean jFnKp(fx fxVar, Object obj, Object obj2);

    public abstract cx lfEweIeJ(s40 s40Var);

    public abstract nw rDKpR1(s40 s40Var);
}
