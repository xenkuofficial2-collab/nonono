package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_Ae1Rkn {
    public static final Avma1e ezDzCv6;
    public static final Avma1e f6rOkeW = new Avma1e(24.0f, 24.0f, 24.0f, 24.0f);
    public static final jtMa5 ul9uLJUM;
    public static final Avma1e whjgU;

    static {
        MediaCodec_X5PRUel.ezDzCv6(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 16.0f, 7);
        whjgU = MediaCodec_X5PRUel.ezDzCv6(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 16.0f, 7);
        ezDzCv6 = MediaCodec_X5PRUel.ezDzCv6(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24.0f, 7);
        ul9uLJUM = new jtMa5(new ADtrlR9(8));
    }

    public static final void ezDzCv6(final OeH2scV0n oeH2scV0n, final PoseTrack_I5TUgJER i5TUgJER, final xxxBs8 xxxbs8, final HZG6iE9 hZG6iE9, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final QSmcwHoKz qSmcwHoKz, final long j, final long j2, final long j3, final long j4, final eoLs3DHP eols3dhp, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        PoseTrack_I5TUgJER i5TUgJER2;
        HZG6iE9 hZG6iE94;
        int i4;
        a9wpCYS.tGbU5au(-867616355);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i5TUgJER2 = i5TUgJER;
            i3 |= a9wpCYS.ADIKda(i5TUgJER2) ? 32 : 16;
        } else {
            i5TUgJER2 = i5TUgJER;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            hZG6iE94 = hZG6iE9;
            i3 |= a9wpCYS.ADIKda(hZG6iE94) ? 2048 : 1024;
        } else {
            hZG6iE94 = hZG6iE9;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.ADIKda(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE92) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE93) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS.UgSSdblux(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.UgSSdblux(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(eols3dhp) ? 2048 : 1024;
        }
        int i5 = i4;
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            ul9uLJUM(oeH2scV0n, xxxbs8, eols3dhp, EffectDef_ahYTF0COw.ABtCvv(527420759, new tKUwng(hZG6iE92, hZG6iE93, qSmcwHoKz, j, j2, j3, j4, hZG6iE94, i5TUgJER2), a9wpCYS), a9wpCYS, (i3 & 14) | 3072 | ((i3 >> 3) & Token.DOT) | ((i5 >> 3) & 896));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: a56Czh
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    PoseTrack_Ae1Rkn.ezDzCv6(OeH2scV0n.this, i5TUgJER, xxxbs8, hZG6iE9, hZG6iE92, hZG6iE93, qSmcwHoKz, j, j2, j3, j4, eols3dhp, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void f6rOkeW(final PoseTrack_I5TUgJER i5TUgJER, xxxBs8 xxxbs8, final HZG6iE9 hZG6iE9, final HZG6iE9 hZG6iE92, final QSmcwHoKz qSmcwHoKz, final long j, final long j2, final long j3, final long j4, final long j5, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(1378716401);
        int i2 = i | 48 | (a9wpCYS.ADIKda(null) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024) | (a9wpCYS.ADIKda(hZG6iE92) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j) ? 1048576 : 524288) | (a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6) ? 8388608 : 4194304) | (a9wpCYS.UgSSdblux(j2) ? 67108864 : 33554432) | (a9wpCYS.UgSSdblux(j3) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i2 & 1, ((306783379 & i2) == 306783378 && (((a9wpCYS.UgSSdblux(j5) ? ' ' : (char) 16) | (a9wpCYS.UgSSdblux(j4) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-652798794, new PoseTrack_DXFMm76(hZG6iE9, hZG6iE92, j3, j4, j5, j2, i5TUgJER), a9wpCYS);
            int i3 = i2 >> 12;
            int i4 = (i3 & 896) | (i3 & Token.DOT) | 12582918 | ((i2 >> 9) & 57344);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_FkG7Z0.f6rOkeW(ag92vGOx1, qSmcwHoKz, j, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, ABtCvv, a9wpCYS, i4, Token.ASSIGN_MOD);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(xxxbs82, hZG6iE9, hZG6iE92, qSmcwHoKz, j, j2, j3, j4, j5, i) { // from class: JYjiB0o
                public final /* synthetic */ xxxBs8 AAWjF6fH;
                public final /* synthetic */ HZG6iE9 ETXmI;
                public final /* synthetic */ long K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ HZG6iE9 QVd7WzeM;
                public final /* synthetic */ long VqSO4Lt;
                public final /* synthetic */ long qLct9R1Ik;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ QSmcwHoKz yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(7);
                    PoseTrack_Ae1Rkn.f6rOkeW(PoseTrack_I5TUgJER.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void ul9uLJUM(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, eoLs3DHP eols3dhp, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(24925658);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(eols3dhp) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            ((G42zofr) a9wpCYS.QVd7WzeM(ul9uLJUM)).f6rOkeW(new Graphics_hp(oeH2scV0n, xxxbs8, eols3dhp, i5TUgJER, 1), a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(oeH2scV0n, xxxbs8, eols3dhp, i5TUgJER, i, 0);
        }
    }

    public static final void whjgU(PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-917637668);
        int i2 = 0;
        if (a9wpCYS.EdgpIq(i & 1, (i & Token.DOTDOT) != 146)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_Onhx0(8);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf;
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            lwH0w.O6GpiiET(6, i5TUgJER, a9wpCYS, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_YdwKNi(i, i2, i5TUgJER);
        }
    }
}
