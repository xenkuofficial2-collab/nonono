package defpackage;

import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import java.util.WeakHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Timeline_UIHeku9 {
    public static final long HFMOOd6dn;
    public static final long UgSSdblux;
    public static final float ezDzCv6;
    public static final float f6rOkeW;
    public static final long l844Z;
    public static final float ul9uLJUM;
    public static final float whjgU;

    static {
        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
        f6rOkeW = XcKdE5p6S.HFMOOd6dn;
        whjgU = 4.0f;
        ezDzCv6 = 6.0f;
        ul9uLJUM = 6.0f + XcKdE5p6S.ul9uLJUM;
        l844Z = XcKdE5p6S.ETXmI;
        UgSSdblux = XcKdE5p6S.QVd7WzeM;
        HFMOOd6dn = XcKdE5p6S.rGxYDgGQl;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(int i, int i2, long j, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        int i3;
        long j2;
        int i4;
        boolean z2;
        boolean z3;
        long j3;
        d1j8kzvbl v1apS;
        pKZt48.getClass();
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1674447502);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            j2 = j;
            i3 |= a9wpCYS.UgSSdblux(j2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = Ads_z;
                i3 |= a9wpCYS.pCMOplmOO(z2) ? 16384 : 8192;
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
                    long j4 = i5 != 0 ? XcKdE5p6S.LjzdkTaiR : j2;
                    boolean Ads_z4 = i4 != 0 ? true : z2;
                    int i6 = i3 >> 6;
                    EffectDef_ts0.ADIKda(oeH2scV0n, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, f6rOkeW), Ads_z4, null, null, EffectDef_ahYTF0COw.ABtCvv(680238864, new PoseTrack_onacFuf(Ads_z4, j4, pKZt48, str), a9wpCYS), a9wpCYS, (i6 & 14) | 1572912 | (i6 & 896), 56);
                    j3 = j4;
                    z3 = Ads_z4;
                } else {
                    a9wpCYS.VIhQS3();
                    z3 = z2;
                    j3 = j2;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new vgsWHBSWT(i, i2, j3, oeH2scV0n, pKZt48, str, z3);
                    return;
                }
                return;
            }
            z2 = Ads_z;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        j2 = j;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z2 = Ads_z;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z, boolean z2) {
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean z3;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-625963001);
        int i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16) | 384 | (a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 << 3;
            a9wpCYS2 = a9wpCYS;
            z3 = z2;
            ezDzCv6((i3 & 896) | 48 | (i3 & 57344), 0, Ads_z ? XcKdE5p6S.efpUr : XcKdE5p6S.LjzdkTaiR, a9wpCYS2, oeH2scV0n, (PKZt48) MJlnE7.whjgU.getValue(), "keyframe", z3);
            str = "keyframe";
        } else {
            a9wpCYS2 = a9wpCYS;
            z3 = z2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new uGBmviW(Ads_z, oeH2scV0n, str, z3, i);
        }
    }

    public static final float l844Z(PoseTrack_A9wpCYS a9wpCYS) {
        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
        if (!XcKdE5p6S.HFMOOd6dn()) {
            a9wpCYS.rinpGNjq6(-1841735799);
            a9wpCYS.VqSO4Lt(false);
            return TimelineKeyframeEngine.ezDzCv6;
        }
        a9wpCYS.rinpGNjq6(-1841736774);
        zoc2E zoc2e = new zoc2E((XcKdE5p6S.pCMOplmOO() - 252.0f) - ul9uLJUM(a9wpCYS));
        zoc2E zoc2e2 = new zoc2E(TimelineKeyframeEngine.ezDzCv6);
        if (zoc2e.compareTo(zoc2e2) < 0) {
            zoc2e = zoc2e2;
        }
        a9wpCYS.VqSO4Lt(false);
        return zoc2e.ADIKda;
    }

    public static final float ul9uLJUM(PoseTrack_A9wpCYS a9wpCYS) {
        RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        a9wpCYS.rinpGNjq6(443499102);
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        float UhKhm3qDn = rIs4oPKOG.UhKhm3qDn(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).l844Z.l844Z().ul9uLJUM);
        a9wpCYS.VqSO4Lt(false);
        return EffectDef_merbN6e.VqSO4Lt(a9wpCYS) + UhKhm3qDn;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x034b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n2, GDlMcAC gDlMcAC, GDlMcAC gDlMcAC2, GDlMcAC gDlMcAC3, i54hsDt i54hsdt, String str, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        OeH2scV0n oeH2scV0n3;
        int i4;
        GDlMcAC gDlMcAC4;
        int i5;
        int i6;
        GDlMcAC gDlMcAC5;
        i54hsDt i54hsdt2;
        int i7;
        int Ads_i8;
        PoseTrack_A9wpCYS a9wpCYS2;
        final i54hsDt i54hsdt3;
        final OeH2scV0n oeH2scV0n4;
        final GDlMcAC gDlMcAC6;
        final GDlMcAC gDlMcAC7;
        final String str2;
        d1j8kzvbl v1apS;
        GDlMcAC gDlMcAC8;
        int UI_i9;
        GDlMcAC gDlMcAC9;
        GDlMcAC gDlMcAC10;
        String str3;
        boolean HFMOOd6dn2;
        float f;
        int i10;
        xxxBs8 qLct9R1Ik;
        int hashCode;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        int hashCode2;
        GDlMcAC gDlMcAC11;
        GDlMcAC gDlMcAC12;
        int hashCode3;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        int i11;
        PoseTrack_jmuqr jmuqrVar;
        GDlMcAC gDlMcAC13;
        GDlMcAC gDlMcAC14;
        boolean Ads_z;
        float f2;
        boolean z2;
        int hashCode4;
        final PoseTrack_I5TUgJER i5TUgJER2 = i5TUgJER;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-65340726);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            oeH2scV0n3 = oeH2scV0n2;
            i3 |= a9wpCYS.ADIKda(oeH2scV0n3) ? 256 : Token.CATCH;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                gDlMcAC4 = gDlMcAC;
                i3 |= a9wpCYS.ADIKda(gDlMcAC4) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= a9wpCYS.ADIKda(gDlMcAC2) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((196608 & i) == 0) {
                        gDlMcAC5 = gDlMcAC3;
                        i3 |= a9wpCYS.ADIKda(gDlMcAC5) ? 131072 : Parser.ARGC_LIMIT;
                        if ((i & 1572864) == 0) {
                            i54hsdt2 = i54hsdt;
                            i3 |= ((i2 & 64) == 0 && a9wpCYS.HFMOOd6dn(i54hsdt2)) ? 1048576 : 524288;
                        } else {
                            i54hsdt2 = i54hsdt;
                        }
                        i7 = i2 & Token.CATCH;
                        if (i7 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            Ads_i8 = i7;
                            i3 |= a9wpCYS.HFMOOd6dn(str) ? 8388608 : 4194304;
                            if ((i & 100663296) == 0) {
                                i3 |= a9wpCYS.ADIKda(i5TUgJER2) ? 67108864 : 33554432;
                            }
                            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.VIhQS3();
                                i54hsdt3 = i54hsdt2;
                                oeH2scV0n4 = oeH2scV0n3;
                                gDlMcAC6 = gDlMcAC4;
                                gDlMcAC7 = gDlMcAC2;
                                str2 = str;
                            } else {
                                a9wpCYS.nRQYckxJL();
                                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                                    if (i12 != 0) {
                                        oeH2scV0n3 = null;
                                    }
                                    gDlMcAC8 = i4 != 0 ? EffectDef_b22.whjgU : gDlMcAC4;
                                    GDlMcAC gDlMcAC15 = i5 != 0 ? null : gDlMcAC2;
                                    if (i6 != 0) {
                                        gDlMcAC5 = null;
                                    }
                                    if ((i2 & 64) != 0) {
                                        i54hsdt2 = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
                                        i3 &= -3670017;
                                    }
                                    UI_i9 = i3;
                                    if (Ads_i8 != 0) {
                                        gDlMcAC10 = gDlMcAC5;
                                        str3 = null;
                                        gDlMcAC9 = gDlMcAC15;
                                        a9wpCYS.qLct9R1Ik();
                                        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                                        float pCMOplmOO = XcKdE5p6S.pCMOplmOO();
                                        HFMOOd6dn2 = XcKdE5p6S.HFMOOd6dn();
                                        if (HFMOOd6dn2) {
                                            a9wpCYS.rinpGNjq6(1632124620);
                                            a9wpCYS.VqSO4Lt(false);
                                            f = TimelineKeyframeEngine.ezDzCv6;
                                        } else {
                                            a9wpCYS.rinpGNjq6(1632123866);
                                            float ul9uLJUM2 = ul9uLJUM(a9wpCYS);
                                            a9wpCYS.VqSO4Lt(false);
                                            f = ul9uLJUM2;
                                        }
                                        float f3 = pCMOplmOO - (gDlMcAC9 == null ? XcKdE5p6S.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6);
                                        float f4 = ul9uLJUM;
                                        float f5 = f3 - (gDlMcAC10 == null ? f4 : TimelineKeyframeEngine.ezDzCv6);
                                        xxxBs8 v1apS2 = K1RHrz.v1apS(K1RHrz.UgSSdblux(xxxbs8, 1.0f), 3);
                                        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
                                        i54hsDt i54hsdt4 = i54hsdt2;
                                        xxxBs8 K9OlLG = EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(v1apS2, UgSSdblux, tkgrjv));
                                        K9OlLG.getClass();
                                        long j = HFMOOd6dn;
                                        xxxBs8 f6rOkeW2 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(K9OlLG, new APYNkonMU(j, 3));
                                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                                        if (HFMOOd6dn2) {
                                            i10 = 0;
                                            a9wpCYS.rinpGNjq6(1632153220);
                                            qLct9R1Ik = EffectDef_merbN6e.qLct9R1Ik(a9wpCYS, ag92vGOx1);
                                            a9wpCYS.VqSO4Lt(false);
                                        } else {
                                            a9wpCYS.rinpGNjq6(1632152466);
                                            i10 = 0;
                                            a9wpCYS.VqSO4Lt(false);
                                            qLct9R1Ik = ag92vGOx1;
                                        }
                                        xxxBs8 l844Z2 = f6rOkeW2.l844Z(qLct9R1Ik);
                                        pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
                                        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
                                        wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, i10);
                                        hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                                        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z2);
                                        msyZfDThs.whjgU.getClass();
                                        OeH2scV0n oeH2scV0n5 = aeKBw8qF.whjgU;
                                        a9wpCYS.WfEYtijf();
                                        if (a9wpCYS.w1oFEcp8) {
                                            a9wpCYS.tbvUv();
                                        } else {
                                            a9wpCYS.ETXmI(oeH2scV0n5);
                                        }
                                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW3);
                                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg);
                                        b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                                        if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                                        }
                                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH);
                                        float f6 = f6rOkeW;
                                        String str4 = str3;
                                        GDlMcAC gDlMcAC16 = gDlMcAC8;
                                        xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, f6), pCMOplmOO), l844Z, tkgrjv);
                                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.kYyJL6z;
                                        gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
                                        uTZMx f6rOkeW4 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS, 54);
                                        hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                                        SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
                                        a9wpCYS.WfEYtijf();
                                        if (a9wpCYS.w1oFEcp8) {
                                            a9wpCYS.tbvUv();
                                        } else {
                                            a9wpCYS.ETXmI(oeH2scV0n5);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW4);
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg2);
                                        if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH2);
                                        gDlMcAC11 = gDlMcAC10;
                                        OeH2scV0n oeH2scV0n6 = oeH2scV0n3;
                                        gDlMcAC12 = gDlMcAC9;
                                        EffectDef_ts0.ADIKda(oeH2scV0n3 != null ? oeH2scV0n : oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx1, f6), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1567112386, new PoseTrack_YAetuEyy(oeH2scV0n3, str4), a9wpCYS), a9wpCYS, 1572912, 60);
                                        a9wpCYS2 = a9wpCYS;
                                        wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), j, tkgrjv), a9wpCYS2, 6);
                                        int i13 = UI_i9 >> 6;
                                        Integer valueOf = Integer.valueOf((i13 & Token.DOT) | 6);
                                        PoseTrack_jmuqr jmuqrVar2 = PoseTrack_jmuqr.f6rOkeW;
                                        gDlMcAC16.whjgU(jmuqrVar2, a9wpCYS2, valueOf);
                                        a9wpCYS2.VqSO4Lt(true);
                                        wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 1.0f), pCMOplmOO), j, tkgrjv), a9wpCYS2, 0);
                                        PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                                        xxxBs8 decorateRightPanelColumnModifier = LandscapeIdlePanel.decorateRightPanelColumnModifier(jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true));
                                        satMbpofb resolveRightPanelOuterArrangement = LandscapeIdlePanel.resolveRightPanelOuterArrangement(glnyys);
                                        NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.LjzdkTaiR;
                                        uTZMx f6rOkeW5 = f5wae.f6rOkeW(resolveRightPanelOuterArrangement, ncUaWNd2, a9wpCYS2, 0);
                                        hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, decorateRightPanelColumnModifier);
                                        a9wpCYS2.WfEYtijf();
                                        if (a9wpCYS2.w1oFEcp8) {
                                            a9wpCYS2.tbvUv();
                                        } else {
                                            a9wpCYS2.ETXmI(oeH2scV0n5);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW5);
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg3);
                                        if (a9wpCYS2.w1oFEcp8 && EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                                            b4nhmkOZi2 = b4nhmkOZi;
                                        } else {
                                            b4nhmkOZi2 = b4nhmkOZi;
                                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi2);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
                                        if (gDlMcAC12 == null) {
                                            a9wpCYS2.rinpGNjq6(-1570870157);
                                            gDlMcAC13 = gDlMcAC16;
                                            xxxBs8 whjgU3 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.ezDzCv6), XcKdE5p6S.wZgCypW, tkgrjv);
                                            jmuqrVar = jmuqrVar2;
                                            wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 0);
                                            i11 = i13;
                                            int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                                            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU3);
                                            a9wpCYS2.WfEYtijf();
                                            if (a9wpCYS2.w1oFEcp8) {
                                                a9wpCYS2.ETXmI(oeH2scV0n5);
                                            } else {
                                                a9wpCYS2.tbvUv();
                                            }
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW6);
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg4);
                                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                                                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi2);
                                            }
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH4);
                                            gDlMcAC14 = gDlMcAC12;
                                            gDlMcAC14.whjgU(jBDvxFC, a9wpCYS2, Integer.valueOf(6 | ((UI_i9 >> 9) & Token.DOT)));
                                            a9wpCYS2.VqSO4Lt(true);
                                            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), j, tkgrjv), a9wpCYS2, 6);
                                            Ads_z = false;
                                        } else {
                                            i11 = i13;
                                            jmuqrVar = jmuqrVar2;
                                            gDlMcAC13 = gDlMcAC16;
                                            gDlMcAC14 = gDlMcAC12;
                                            Ads_z = false;
                                            a9wpCYS2.rinpGNjq6(-1577388217);
                                        }
                                        a9wpCYS2.VqSO4Lt(Ads_z);
                                        float UI_f7 = whjgU;
                                        if (gDlMcAC11 == null) {
                                            a9wpCYS2.rinpGNjq6(-1570369290);
                                            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(EffectShapeDefinitions.VqSO4Lt(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), f4), 1.0f), TimelineKeyframeEngine.ezDzCv6, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                                            f2 = TimelineKeyframeEngine.ezDzCv6;
                                            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(qLct9R1Ik2, UI_f7, TimelineKeyframeEngine.ezDzCv6, 2);
                                            int i14 = (i11 & 7168) | 6;
                                            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                                            int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                            SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                                            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
                                            a9wpCYS2.WfEYtijf();
                                            if (a9wpCYS2.w1oFEcp8) {
                                                a9wpCYS2.ETXmI(oeH2scV0n5);
                                            } else {
                                                a9wpCYS2.tbvUv();
                                            }
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, ul9uLJUM3);
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg5);
                                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                                                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi2);
                                            }
                                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH5);
                                            gDlMcAC5 = gDlMcAC11;
                                            gDlMcAC5.whjgU(BJ6if9D7.f6rOkeW, a9wpCYS2, Integer.valueOf(((i14 >> 6) & Token.DOT) | 6));
                                            a9wpCYS2.VqSO4Lt(true);
                                            z2 = false;
                                        } else {
                                            gDlMcAC5 = gDlMcAC11;
                                            f2 = TimelineKeyframeEngine.ezDzCv6;
                                            z2 = false;
                                            a9wpCYS2.rinpGNjq6(-1577388217);
                                        }
                                        a9wpCYS2.VqSO4Lt(z2);
                                        xxxBs8 qLct9R1Ik3 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(PoseTrack_fr1.yzolvGg(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(LandscapeIdlePanel.applyPanelContentHeight(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), f5), UI_f7, f2, 2), TimelineKeyframeEngine.ezDzCv6, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f, 5), i54hsdt4, true), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, 7);
                                        uTZMx f6rOkeW7 = f5wae.f6rOkeW(LandscapeIdlePanel.resolvePanelContentArrangement(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0))), ncUaWNd2, a9wpCYS2, 0);
                                        GDlMcAC gDlMcAC17 = gDlMcAC14;
                                        hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                        SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                                        xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik3);
                                        a9wpCYS2.WfEYtijf();
                                        if (a9wpCYS2.w1oFEcp8) {
                                            a9wpCYS2.tbvUv();
                                        } else {
                                            a9wpCYS2.ETXmI(oeH2scV0n5);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW7);
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg6);
                                        if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi2);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH6);
                                        i5TUgJER2 = i5TUgJER;
                                        i5TUgJER2.whjgU(jmuqrVar, a9wpCYS2, Integer.valueOf(6 | ((UI_i9 >> 21) & Token.DOT)));
                                        a9wpCYS2.VqSO4Lt(true);
                                        a9wpCYS2.VqSO4Lt(true);
                                        a9wpCYS2.VqSO4Lt(true);
                                        i54hsdt3 = i54hsdt4;
                                        oeH2scV0n4 = oeH2scV0n6;
                                        gDlMcAC7 = gDlMcAC17;
                                        gDlMcAC6 = gDlMcAC13;
                                        str2 = str4;
                                    } else {
                                        gDlMcAC9 = gDlMcAC15;
                                    }
                                } else {
                                    a9wpCYS.VIhQS3();
                                    if ((i2 & 64) != 0) {
                                        i3 &= -3670017;
                                    }
                                    gDlMcAC9 = gDlMcAC2;
                                    UI_i9 = i3;
                                    gDlMcAC8 = gDlMcAC4;
                                }
                                gDlMcAC10 = gDlMcAC5;
                                str3 = str;
                                a9wpCYS.qLct9R1Ik();
                                DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                                float pCMOplmOO2 = XcKdE5p6S.pCMOplmOO();
                                HFMOOd6dn2 = XcKdE5p6S.HFMOOd6dn();
                                if (HFMOOd6dn2) {
                                }
                                float f32 = pCMOplmOO2 - (gDlMcAC9 == null ? XcKdE5p6S.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6);
                                float f42 = ul9uLJUM;
                                float f52 = f32 - (gDlMcAC10 == null ? f42 : TimelineKeyframeEngine.ezDzCv6);
                                xxxBs8 v1apS22 = K1RHrz.v1apS(K1RHrz.UgSSdblux(xxxbs8, 1.0f), 3);
                                tkGRjv tkgrjv2 = EffectDef_vg0.l844Z;
                                i54hsDt i54hsdt42 = i54hsdt2;
                                xxxBs8 K9OlLG3 = EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(v1apS22, UgSSdblux, tkgrjv2));
                                K9OlLG3.getClass();
                                long j2 = HFMOOd6dn;
                                xxxBs8 f6rOkeW22 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(K9OlLG3, new APYNkonMU(j2, 3));
                                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                                if (HFMOOd6dn2) {
                                }
                                xxxBs8 l844Z22 = f6rOkeW22.l844Z(qLct9R1Ik);
                                pn7NluK0v pn7nluk0v2 = EffectDef_kpF3wsvz.f6rOkeW;
                                Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
                                wf0ukyY f6rOkeW32 = CLSlJ9DB.f6rOkeW(pn7nluk0v2, rn7KVJ2, a9wpCYS, i10);
                                hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                                SLvc5Mh yzolvGg7 = a9wpCYS.yzolvGg();
                                xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z22);
                                msyZfDThs.whjgU.getClass();
                                OeH2scV0n oeH2scV0n52 = aeKBw8qF.whjgU;
                                a9wpCYS.WfEYtijf();
                                if (a9wpCYS.w1oFEcp8) {
                                }
                                PoseTrack_B4nhmkOZi b4nhmkOZi32 = aeKBw8qF.UgSSdblux;
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi32, f6rOkeW32);
                                PoseTrack_B4nhmkOZi b4nhmkOZi42 = aeKBw8qF.l844Z;
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi42, yzolvGg7);
                                b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                                if (!a9wpCYS.w1oFEcp8) {
                                }
                                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                                PoseTrack_B4nhmkOZi b4nhmkOZi52 = aeKBw8qF.ul9uLJUM;
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi52, hnbcH7);
                                float f62 = f6rOkeW;
                                String str42 = str3;
                                GDlMcAC gDlMcAC162 = gDlMcAC8;
                                xxxBs8 whjgU22 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx12, f62), pCMOplmOO2), l844Z, tkgrjv2);
                                NcUaWNd ncUaWNd3 = DepthMeshTextureRenderer.kYyJL6z;
                                gLNyYS glnyys2 = EffectDef_kpF3wsvz.ezDzCv6;
                                uTZMx f6rOkeW42 = f5wae.f6rOkeW(glnyys2, ncUaWNd3, a9wpCYS, 54);
                                hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                                SLvc5Mh yzolvGg22 = a9wpCYS.yzolvGg();
                                xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU22);
                                a9wpCYS.WfEYtijf();
                                if (a9wpCYS.w1oFEcp8) {
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi32, f6rOkeW42);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi42, yzolvGg22);
                                if (!a9wpCYS.w1oFEcp8) {
                                }
                                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi52, hnbcH22);
                                gDlMcAC11 = gDlMcAC10;
                                OeH2scV0n oeH2scV0n62 = oeH2scV0n3;
                                gDlMcAC12 = gDlMcAC9;
                                EffectDef_ts0.ADIKda(oeH2scV0n3 != null ? oeH2scV0n : oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx12, f62), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1567112386, new PoseTrack_YAetuEyy(oeH2scV0n3, str42), a9wpCYS), a9wpCYS, 1572912, 60);
                                a9wpCYS2 = a9wpCYS;
                                wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 1.0f), j2, tkgrjv2), a9wpCYS2, 6);
                                int i132 = UI_i9 >> 6;
                                Integer valueOf2 = Integer.valueOf((i132 & Token.DOT) | 6);
                                PoseTrack_jmuqr jmuqrVar22 = PoseTrack_jmuqr.f6rOkeW;
                                gDlMcAC162.whjgU(jmuqrVar22, a9wpCYS2, valueOf2);
                                a9wpCYS2.VqSO4Lt(true);
                                wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx12, 1.0f), pCMOplmOO2), j2, tkgrjv2), a9wpCYS2, 0);
                                PoseTrack_JBDvxFC jBDvxFC2 = PoseTrack_JBDvxFC.f6rOkeW;
                                xxxBs8 decorateRightPanelColumnModifier2 = LandscapeIdlePanel.decorateRightPanelColumnModifier(jBDvxFC2.ezDzCv6(ag92vGOx12, 1.0f, true));
                                satMbpofb resolveRightPanelOuterArrangement2 = LandscapeIdlePanel.resolveRightPanelOuterArrangement(glnyys2);
                                NcUaWNd ncUaWNd22 = DepthMeshTextureRenderer.LjzdkTaiR;
                                uTZMx f6rOkeW52 = f5wae.f6rOkeW(resolveRightPanelOuterArrangement2, ncUaWNd22, a9wpCYS2, 0);
                                hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg32 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, decorateRightPanelColumnModifier2);
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi32, f6rOkeW52);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, yzolvGg32);
                                if (a9wpCYS2.w1oFEcp8) {
                                }
                                b4nhmkOZi2 = b4nhmkOZi;
                                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi2);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi52, hnbcH32);
                                if (gDlMcAC12 == null) {
                                }
                                a9wpCYS2.VqSO4Lt(Ads_z);
                                float f72 = whjgU;
                                if (gDlMcAC11 == null) {
                                }
                                a9wpCYS2.VqSO4Lt(z2);
                                xxxBs8 qLct9R1Ik32 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(PoseTrack_fr1.yzolvGg(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(LandscapeIdlePanel.applyPanelContentHeight(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), f52), f72, f2, 2), TimelineKeyframeEngine.ezDzCv6, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f, 5), i54hsdt42, true), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, 7);
                                uTZMx f6rOkeW72 = f5wae.f6rOkeW(LandscapeIdlePanel.resolvePanelContentArrangement(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0))), ncUaWNd22, a9wpCYS2, 0);
                                GDlMcAC gDlMcAC172 = gDlMcAC14;
                                hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg62 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH62 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik32);
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi32, f6rOkeW72);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, yzolvGg62);
                                if (!a9wpCYS2.w1oFEcp8) {
                                }
                                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi2);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi52, hnbcH62);
                                i5TUgJER2 = i5TUgJER;
                                i5TUgJER2.whjgU(jmuqrVar, a9wpCYS2, Integer.valueOf(6 | ((UI_i9 >> 21) & Token.DOT)));
                                a9wpCYS2.VqSO4Lt(true);
                                a9wpCYS2.VqSO4Lt(true);
                                a9wpCYS2.VqSO4Lt(true);
                                i54hsdt3 = i54hsdt42;
                                oeH2scV0n4 = oeH2scV0n62;
                                gDlMcAC7 = gDlMcAC172;
                                gDlMcAC6 = gDlMcAC13;
                                str2 = str42;
                            }
                            final GDlMcAC gDlMcAC18 = gDlMcAC5;
                            v1apS = a9wpCYS2.v1apS();
                            if (v1apS == null) {
                                v1apS.ul9uLJUM = new HZG6iE9() { // from class: GRUyZ
                                    @Override // defpackage.HZG6iE9
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        Timeline_UIHeku9.whjgU(OeH2scV0n.this, xxxbs8, oeH2scV0n4, gDlMcAC6, gDlMcAC7, gDlMcAC18, i54hsdt3, str2, i5TUgJER2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        Ads_i8 = i7;
                        if ((i & 100663296) == 0) {
                        }
                        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
                        }
                        final GDlMcAC gDlMcAC182 = gDlMcAC5;
                        v1apS = a9wpCYS2.v1apS();
                        if (v1apS == null) {
                        }
                    }
                    gDlMcAC5 = gDlMcAC3;
                    if ((i & 1572864) == 0) {
                    }
                    i7 = i2 & Token.CATCH;
                    if (i7 != 0) {
                    }
                    Ads_i8 = i7;
                    if ((i & 100663296) == 0) {
                    }
                    if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
                    }
                    final GDlMcAC gDlMcAC1822 = gDlMcAC5;
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                gDlMcAC5 = gDlMcAC3;
                if ((i & 1572864) == 0) {
                }
                i7 = i2 & Token.CATCH;
                if (i7 != 0) {
                }
                Ads_i8 = i7;
                if ((i & 100663296) == 0) {
                }
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
                }
                final GDlMcAC gDlMcAC18222 = gDlMcAC5;
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                }
            }
            gDlMcAC4 = gDlMcAC;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            gDlMcAC5 = gDlMcAC3;
            if ((i & 1572864) == 0) {
            }
            i7 = i2 & Token.CATCH;
            if (i7 != 0) {
            }
            Ads_i8 = i7;
            if ((i & 100663296) == 0) {
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
            }
            final GDlMcAC gDlMcAC182222 = gDlMcAC5;
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
            }
        }
        oeH2scV0n3 = oeH2scV0n2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        gDlMcAC4 = gDlMcAC;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        gDlMcAC5 = gDlMcAC3;
        if ((i & 1572864) == 0) {
        }
        i7 = i2 & Token.CATCH;
        if (i7 != 0) {
        }
        Ads_i8 = i7;
        if ((i & 100663296) == 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 38347923) == 38347922)) {
        }
        final GDlMcAC gDlMcAC1822222 = gDlMcAC5;
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }
}
