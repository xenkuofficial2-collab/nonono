package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_iXdhs7R {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("^-?\\d{0,5}([.,]\\d{0,2})?$");
    public static final List whjgU = oq9Xze3p.w1oFEcp8(4294967295L, 4279308561L, 4294956554L, 4294919482L, 4280138068L, 4278879487L);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void AAWjF6fH(gchGcLaB gchgclab, dLG4I dlg4i, lCFmWy0v lcfmwy0v, boolean Ads_z, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        xCKivj xckivj;
        gchgclab.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1615010071);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.l844Z(gchgclab.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(lcfmwy0v) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            OymPr oymPr = (OymPr) gchGcLaB.f6rOkeW();
            int indexOf = oymPr.indexOf(gchgclab) - 1;
            PoseTrack_PGGFC5a1 f6rOkeW2 = bX7eL.f6rOkeW(indexOf < 0 ? 0 : indexOf, 2, a9wpCYS);
            xxxBs8 udFZ2CUi = EffectDef_yk.udFZ2CUi(xxxbs8, f6rOkeW2);
            xCKivj xckivj2 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, r13));
            boolean z2 = ((i2 & 14) == 4 ? (char) 1 : (char) 0) | (a9wpCYS.ADIKda(oymPr) ? 1 : 0) | ((i2 & Token.DOT) == 32 ? (char) 1 : (char) 0) | ((i2 & 7168) == 2048 ? (char) 1 : (char) 0) | ((i2 & 896) == 256 ? (byte) 1 : (byte) 0);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 != 0 || NypfFTf == FIgRr.f6rOkeW) {
                xckivj = xckivj2;
                Object rFi0NoM = new RFi0NoM(oymPr, gchgclab, dlg4i, Ads_z, lcfmwy0v, 7);
                a9wpCYS.IlzY9q(rFi0NoM);
                NypfFTf = rFi0NoM;
            } else {
                xckivj = xckivj2;
            }
            EffectDef_gFtJR2g0.ETXmI(udFZ2CUi, f6rOkeW2, null, xckivj, null, null, false, null, (dLG4I) NypfFTf, a9wpCYS, 24576, 492);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dFDrTw0(gchgclab, dlg4i, lcfmwy0v, Ads_z, xxxbs8, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(String str, dLG4I dlg4i, OeH2scV0n oeH2scV0n, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        dLG4I dlg4i3;
        dLG4I dlg4i4;
        d1j8kzvbl v1apS;
        str.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-389775506);
        int i3 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            dlg4i3 = dlg4i2;
            i3 |= a9wpCYS.ADIKda(dlg4i3) ? 2048 : 1024;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
                a9wpCYS.VIhQS3();
                dlg4i4 = dlg4i3;
            } else {
                dLG4I dlg4i5 = i4 != 0 ? null : dlg4i3;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new Qblxt(nxY6Wnl, 28);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_ts0.QVd7WzeM((OeH2scV0n) NypfFTf, EffectDef_ahYTF0COw.ABtCvv(804170102, new PoseTrack_o4Evb((Object) str, (Object) nxY6Wnl, dlg4i5, (Object) clntcv2m, (Object) dlg4i, 17), a9wpCYS), a9wpCYS, 48);
                dlg4i4 = dlg4i5;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new dRC05Fb(str, dlg4i, oeH2scV0n, dlg4i4, i, i2, 4);
                return;
            }
            return;
        }
        dlg4i3 = dlg4i2;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void HFMOOd6dn(String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(-668767000);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 48.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(10.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), false, clntcv2m.qGXFYSSO(), new wiscaxPx(0), oeH2scV0n, 9), 10.0f, 6.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str.length() == 0 ? clntcv2m.KZQH4xdDe() : str, new LayoutWeightElement(1.0f, true), str.length() == 0 ? XcKdE5p6S.NypfFTf : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(18), 2, false, 2, 0, null, null, a9wpCYS, 24576, 25008, 239592);
            a9wpCYS2 = a9wpCYS;
            PoseTrack_kDhNd.f6rOkeW(Timeline_vOY1MgJ.kYyJL6z(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_YAetuEyy(str, oeH2scV0n, i, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(Long l, boolean Ads_z, OeH2scV0n oeH2scV0n, String str, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        String str2;
        int i4;
        xxxBs8 xxxbs82;
        String str3;
        xxxBs8 xxxbs83;
        d1j8kzvbl v1apS;
        xxxBs8 xxxbs84;
        String str4;
        xxxBs8 xxxbs85;
        a9wpCYS.tGbU5au(-426676153);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(l) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str2 = str;
            i3 |= a9wpCYS.HFMOOd6dn(str2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                xxxbs82 = xxxbs8;
                i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 16384 : 8192;
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
                    String str5 = i5 != 0 ? null : str2;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 xxxbs86 = i4 != 0 ? ag92vGOx1 : xxxbs82;
                    boolean z2 = l != null && (l.longValue() >>> 24) == 0;
                    xxxBs8 wZgCypW = K1RHrz.wZgCypW(xxxbs86, 32.0f);
                    tjvwl tjvwlVar = kw71SC.f6rOkeW;
                    xxxBs8 HFMOOd6dn = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_dw.kYyJL6z(wZgCypW, tjvwlVar), false, null, new wiscaxPx(0), oeH2scV0n, 11);
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (str5 != null) {
                        a9wpCYS.rinpGNjq6(-2013876337);
                        boolean z3 = (i3 & 7168) == 2048;
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (z3 || NypfFTf == ss1Var) {
                            NypfFTf = new dJXlO9avQ(str5, 14);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        xxxbs84 = PoseTrack_JJERC.f6rOkeW(ag92vGOx1, false, (dLG4I) NypfFTf);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(-2013874897);
                        a9wpCYS.VqSO4Lt(false);
                        xxxbs84 = ag92vGOx1;
                    }
                    xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(HFMOOd6dn.l844Z(xxxbs84), 2.0f, Ads_z ? XcKdE5p6S.IexGxNR : FLGa5.ETXmI, tjvwlVar), 5.0f), tjvwlVar), l == null ? XcKdE5p6S.qLct9R1Ik : z2 ? XcKdE5p6S.O6GpiiET : Timeline_an1.ezDzCv6(l.longValue() | 4278190080L), EffectDef_vg0.l844Z), 1.0f, XcKdE5p6S.v1apS, tjvwlVar);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    if (l == null) {
                        a9wpCYS.rinpGNjq6(-967544323);
                        xxxbs85 = xxxbs86;
                        str4 = str5;
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_IbZHUkiv.nxY6Wnl(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), XcKdE5p6S.jFnKp, a9wpCYS, 3504, 0);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        str4 = str5;
                        xxxbs85 = xxxbs86;
                        if (z2) {
                            a9wpCYS.rinpGNjq6(245889719);
                            FillElement fillElement = K1RHrz.ezDzCv6;
                            Object NypfFTf2 = a9wpCYS.NypfFTf();
                            if (NypfFTf2 == ss1Var) {
                                NypfFTf2 = new jIrlR(1);
                                a9wpCYS.IlzY9q(NypfFTf2);
                            }
                            EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf2, a9wpCYS, 54);
                        } else {
                            a9wpCYS.rinpGNjq6(-979730175);
                        }
                        a9wpCYS.VqSO4Lt(false);
                    }
                    a9wpCYS.VqSO4Lt(true);
                    xxxbs83 = xxxbs85;
                    str3 = str4;
                } else {
                    a9wpCYS.VIhQS3();
                    str3 = str2;
                    xxxbs83 = xxxbs82;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new Yda4ZmDj(l, Ads_z, oeH2scV0n, str3, xxxbs83, i, i2);
                    return;
                }
                return;
            }
            xxxbs82 = xxxbs8;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        str2 = str;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        xxxbs82 = xxxbs8;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(float f, PZx69Wt pZx69Wt, int i, dLG4I dlg4i, String str, float f2, PoseTrack_A9wpCYS a9wpCYS, int i2, int i3) {
        int i4;
        float f3;
        d1j8kzvbl v1apS;
        String str2;
        DhbmbeV dhbmbeV;
        U9XepNgT u9XepNgT;
        bcOBOeMNL bcoboemnl;
        xxxBs8 xxxbs8;
        boolean Ads_z;
        float f4;
        boolean z2;
        int i5;
        Object obj;
        bcOBOeMNL bcoboemnl2;
        int i6;
        T6lqm57d t6lqm57d;
        bcOBOeMNL bcoboemnl3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        str.getClass();
        a9wpCYS2.tGbU5au(1766339850);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS2.ul9uLJUM(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS2.HFMOOd6dn(pZx69Wt) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= a9wpCYS2.l844Z(i) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS2.HFMOOd6dn(str) ? 16384 : 8192;
        }
        int i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= 196608;
        } else if ((196608 & i2) == 0) {
            f3 = f2;
            i4 |= a9wpCYS2.ul9uLJUM(f3) ? 131072 : Parser.ARGC_LIMIT;
            if (a9wpCYS2.EdgpIq(i4 & 1, (74899 & i4) == 74898)) {
                a9wpCYS2.VIhQS3();
            } else {
                float f5 = i7 != 0 ? 48.0f : f3;
                U9XepNgT u9XepNgT2 = (U9XepNgT) a9wpCYS2.QVd7WzeM(RyRPy.K9OlLG);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                Object obj2 = FIgRr.f6rOkeW;
                if (NypfFTf == obj2) {
                    NypfFTf = new DhbmbeV();
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                DhbmbeV dhbmbeV2 = (DhbmbeV) NypfFTf;
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (NypfFTf2 == obj2) {
                    NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                    a9wpCYS2.IlzY9q(NypfFTf2);
                }
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf2;
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                if (NypfFTf3 == obj2) {
                    NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, ""));
                    a9wpCYS2.IlzY9q(NypfFTf3);
                }
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf3;
                Object NypfFTf4 = a9wpCYS2.NypfFTf();
                if (NypfFTf4 == obj2) {
                    NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                    a9wpCYS2.IlzY9q(NypfFTf4);
                }
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf4;
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS2);
                String valueOf = i <= 0 ? String.valueOf(ModelVideoImportPipeline.JYycKj(f)) : AudioDecodeAAC_Merged.LjzdkTaiR(lwH0w.ADIKda(i, "%.", "f"), Float.valueOf(f));
                Boolean bool = (Boolean) bcoboemnl4.getValue();
                bool.getClass();
                boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(valueOf) | a9wpCYS2.HFMOOd6dn(u9XepNgT2);
                Object NypfFTf5 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn || NypfFTf5 == obj2) {
                    str2 = valueOf;
                    NypfFTf5 = new BqgnMmMZ(str2, dhbmbeV2, u9XepNgT2, bcoboemnl4, bcoboemnl5, bcoboemnl6, null, 3);
                    dhbmbeV = dhbmbeV2;
                    u9XepNgT = u9XepNgT2;
                    bcoboemnl = bcoboemnl4;
                    a9wpCYS2.IlzY9q(NypfFTf5);
                } else {
                    str2 = valueOf;
                    u9XepNgT = u9XepNgT2;
                    dhbmbeV = dhbmbeV2;
                    bcoboemnl = bcoboemnl4;
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf5, bool);
                tjvwl whjgU2 = kw71SC.whjgU(6.0f);
                xxxBs8 xxxbs82 = Ag92vGOx1.f6rOkeW;
                xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(xxxbs82, f5), 30.0f), whjgU2), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), 1.0f, ((Boolean) bcoboemnl.getValue()).booleanValue() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rj2oTU, whjgU2);
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                    xxxbs8 = xxxbs82;
                    Ads_z = false;
                    a9wpCYS2.rinpGNjq6(940568690);
                } else {
                    a9wpCYS2.rinpGNjq6(940567002);
                    wiscaxPx wiscaxpx = new wiscaxPx(0);
                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                    if (NypfFTf6 == obj2) {
                        NypfFTf6 = new Qblxt(bcoboemnl, 27);
                        a9wpCYS2.IlzY9q(NypfFTf6);
                    }
                    xxxbs82 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(xxxbs82, false, null, wiscaxpx, (OeH2scV0n) NypfFTf6, 11);
                    xxxbs8 = xxxbs82;
                    Ads_z = false;
                }
                a9wpCYS2.VqSO4Lt(Ads_z);
                xxxBs8 l844Z = K9OlLG.l844Z(xxxbs82);
                boolean z3 = (57344 & i4) == 16384;
                Object NypfFTf7 = a9wpCYS2.NypfFTf();
                if (z3 || NypfFTf7 == obj2) {
                    NypfFTf7 = new dJXlO9avQ(str, 13);
                    a9wpCYS2.IlzY9q(NypfFTf7);
                }
                xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(l844Z, false, (dLG4I) NypfFTf7);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                bcOBOeMNL bcoboemnl7 = bcoboemnl;
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                if (((Boolean) bcoboemnl7.getValue()).booleanValue()) {
                    a9wpCYS2.rinpGNjq6(2028014159);
                    TYxuuP tYxuuP = (TYxuuP) bcoboemnl5.getValue();
                    xxxBs8 f6rOkeW3 = androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(xxxbs8, 1.0f), 3.0f, TimelineKeyframeEngine.ezDzCv6, 2), dhbmbeV);
                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl);
                    int Ads_i8 = i4 & Token.DOT;
                    int UI_i9 = i4 & 896;
                    boolean HFMOOd6dn3 = HFMOOd6dn2 | (Ads_i8 == 32) | (UI_i9 == 256) | a9wpCYS2.HFMOOd6dn(u9XepNgT);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn3 || NypfFTf8 == obj2) {
                        i5 = UI_i9;
                        obj = obj2;
                        bcoboemnl2 = bcoboemnl7;
                        i6 = 12;
                        U9XepNgT u9XepNgT3 = u9XepNgT;
                        Vjglgs vjglgs = new Vjglgs(bcoboemnl6, u9XepNgT3, bcoboemnl5, pZx69Wt, i, nxY6Wnl, bcoboemnl2);
                        u9XepNgT = u9XepNgT3;
                        nxY6Wnl = nxY6Wnl;
                        a9wpCYS2.IlzY9q(vjglgs);
                        NypfFTf8 = vjglgs;
                    } else {
                        i5 = UI_i9;
                        obj = obj2;
                        bcoboemnl2 = bcoboemnl7;
                        i6 = 12;
                    }
                    xxxBs8 whjgU3 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(f6rOkeW3, (dLG4I) NypfFTf8);
                    long j = XcKdE5p6S.LjzdkTaiR;
                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(j, EffectDef_swMCD5Wa.kYyJL6z(i6), ZSYDwg6.K9OlLG, null, null, null, 0L, 3, 0L, null, 16744440);
                    T6lqm57d t6lqm57d2 = new T6lqm57d(j);
                    float f6 = f5;
                    Mh1YfN8t mh1YfN8t = new Mh1YfN8t(9, 7, Token.IMPORT);
                    boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | (Ads_i8 == 32) | (i5 == 256) | a9wpCYS2.HFMOOd6dn(u9XepNgT);
                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn4 || NypfFTf9 == obj) {
                        t6lqm57d = t6lqm57d2;
                        bcoboemnl3 = bcoboemnl5;
                        Vjglgs vjglgs2 = new Vjglgs(u9XepNgT, bcoboemnl3, pZx69Wt, i, nxY6Wnl, bcoboemnl6, bcoboemnl2);
                        a9wpCYS2.IlzY9q(vjglgs2);
                        NypfFTf9 = vjglgs2;
                    } else {
                        bcoboemnl3 = bcoboemnl5;
                        t6lqm57d = t6lqm57d2;
                    }
                    XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf9, null, 62);
                    Object NypfFTf10 = a9wpCYS2.NypfFTf();
                    if (NypfFTf10 == obj) {
                        NypfFTf10 = new qi60KUK(bcoboemnl3, 3);
                        a9wpCYS2.IlzY9q(NypfFTf10);
                    }
                    dLG4I dlg4i2 = (dLG4I) NypfFTf10;
                    z2 = true;
                    f4 = f6;
                    ZQ9rhrD.f6rOkeW(tYxuuP, dlg4i2, whjgU3, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS2, 102236208, 24576, 48664);
                    a9wpCYS2 = a9wpCYS2;
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    f4 = f5;
                    z2 = true;
                    a9wpCYS2.rinpGNjq6(2029045808);
                    PoseTrack_SOH0xex.whjgU(str2, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 27648, 237482);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                }
                a9wpCYS2.VqSO4Lt(z2);
                f3 = f4;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new Graphics_JxBnA7jSu(f, pZx69Wt, i, dlg4i, str, f3, i2, i3);
                return;
            }
            return;
        }
        f3 = f2;
        if (a9wpCYS2.EdgpIq(i4 & 1, (74899 & i4) == 74898)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void f6rOkeW(String str, lCFmWy0v lcfmwy0v, ZSYDwg6 zSYDwg6, String str2, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        str2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(2125074303);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(lcfmwy0v) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(zSYDwg6) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 46.0f), kw71SC.whjgU(10.0f));
            long j = XcKdE5p6S.K9OlLG;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, tkgrjv), false, null, new wiscaxPx(0), oeH2scV0n, 11), 6.0f, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int i3 = i2;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 34.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, tkgrjv);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            long j2 = XcKdE5p6S.IexGxNR;
            int i4 = (i3 << 18) & 29360128;
            PoseTrack_SOH0xex.whjgU("Aa", null, j2, EffectDef_swMCD5Wa.kYyJL6z(16), null, zSYDwg6, lcfmwy0v, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i3 << 12) & 3670016) | 24966 | i4, 24576, 245546);
            a9wpCYS.VqSO4Lt(true);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, layoutWeightElement);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
            String H1QG77gck = clntcv2m.H1QG77gck();
            long j3 = XcKdE5p6S.nxY6Wnl;
            PoseTrack_SOH0xex.whjgU(H1QG77gck, null, j3, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(12), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
            PoseTrack_SOH0xex.whjgU(str, null, j2, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, lcfmwy0v, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(18), 2, false, 1, 0, null, null, a9wpCYS, (i3 & 14) | 24960 | i4, 25008, 239466);
            a9wpCYS.VqSO4Lt(true);
            PoseTrack_SOH0xex.whjgU(str2, null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i3 >> 9) & 14) | 24960, 24576, 245738);
            a9wpCYS2 = a9wpCYS;
            PoseTrack_kDhNd.f6rOkeW(EffectDef_s4.nRQYckxJL(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j3, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Bg9QtG(str, lcfmwy0v, zSYDwg6, str2, oeH2scV0n, i, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(long j, dLG4I dlg4i, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        d1j8kzvbl v1apS;
        boolean Ads_z4;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1598677076);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = Ads_z;
            i3 |= a9wpCYS.pCMOplmOO(z2) ? 16384 : 8192;
            byte Ads_b = 0;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                a9wpCYS.VIhQS3();
                z3 = z2;
            } else {
                boolean z5 = i4 != 0 ? false : z2;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                Long valueOf = Long.valueOf(j);
                List list = whjgU;
                boolean contains = list.contains(valueOf);
                xCKivj xckivj = new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
                Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(xckivj, rn7KVJ, a9wpCYS, 54);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
                xxxBs8 LyrUgTu = AudioDecodeAAC_Merged.LyrUgTu(EffectDef_yk.vnhhF08tq(new LayoutWeightElement(1.0f, true), PoseTrack_fr1.QVd7WzeM(a9wpCYS)), z5 ? 0.45f : 1.0f);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS, 54);
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
                }
                Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH2, b4nhmkOZi4, -790349147, list);
                while (qLct9R1Ik.hasNext()) {
                    long longValue = ((Number) qLct9R1Ik.next()).longValue();
                    Long valueOf2 = Long.valueOf(longValue);
                    boolean z6 = longValue == j;
                    boolean UgSSdblux = a9wpCYS.UgSSdblux(longValue) | ((i3 & Token.DOT) == 32);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (UgSSdblux || NypfFTf == FIgRr.f6rOkeW) {
                        Ads_z4 = true;
                        NypfFTf = new dFbnaKMs(dlg4i, longValue, 1);
                        a9wpCYS.IlzY9q(NypfFTf);
                    } else {
                        Ads_z4 = true;
                    }
                    UgSSdblux(valueOf2, z6, (OeH2scV0n) NypfFTf, null, null, a9wpCYS, 0, 24);
                }
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                UgSSdblux(contains ? null : Long.valueOf(j), (contains || z5) ? false : true, oeH2scV0n, clntcv2m.qXx8A(), AudioDecodeAAC_Merged.LyrUgTu(Ag92vGOx1.f6rOkeW, z5 ? 0.45f : 1.0f), a9wpCYS, i3 & 896, 0);
                a9wpCYS.VqSO4Lt(true);
                z3 = z5;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new vgsWHBSWT(j, dlg4i, oeH2scV0n, xxxbs8, z3, i, i2);
                return;
            }
            return;
        }
        z2 = Ads_z;
        byte b2 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0797, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r11.NypfFTf(), java.lang.Integer.valueOf(r0)) == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0214, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r11.NypfFTf(), java.lang.Integer.valueOf(r13)) == false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(String str, List list, dLG4I dlg4i, OeH2scV0n oeH2scV0n, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        o3fCpO o3fcpo;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        bcOBOeMNL bcoboemnl;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        boolean Ads_z;
        long j;
        ArrayList arrayList;
        long j2;
        clnTCv2M clntcv2m;
        bcOBOeMNL bcoboemnl2;
        boolean z2;
        xxxBs8 xxxbs8;
        clnTCv2M clntcv2m2;
        bcOBOeMNL bcoboemnl3;
        boolean z3;
        Object obj;
        bcOBOeMNL bcoboemnl4;
        int hashCode;
        ArrayList arrayList2;
        int i2;
        ListIterator listIterator;
        dLG4I dlg4i3 = dlg4i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
        dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
        list.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        dlg4i3.getClass();
        a9wpCYS2.tGbU5au(-1079520028);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ADIKda(list) ? 32 : 16) | (a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i3) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk("");
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            o3fCpO o3fcpo2 = o3fCpO.ADIKda;
            if (NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(o3fcpo2);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == obj2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf3;
            keVpa yzolvGg = Timeline_xc1.yzolvGg();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w0ntNMG w0ntnmg = (w0ntNMG) it.next();
                yzolvGg.add(new okDHh40aW(w0ntnmg.f6rOkeW, w0ntnmg.whjgU, w0ntnmg));
                i3 = i3;
                obj2 = obj2;
            }
            int i4 = i3;
            Object obj3 = obj2;
            yzolvGg.add(new okDHh40aW(null, clntcv2m3.BShIA(), null));
            for (Iterator it2 = Y8dQu.f6rOkeW.iterator(); it2.hasNext(); it2 = it2) {
                w0ntNMG w0ntnmg2 = (w0ntNMG) it2.next();
                yzolvGg.add(new okDHh40aW(w0ntnmg2.f6rOkeW, w0ntnmg2.whjgU, null));
            }
            keVpa AAWjF6fH = Timeline_xc1.AAWjF6fH(yzolvGg);
            ArrayList arrayList3 = new ArrayList();
            ListIterator listIterator2 = AAWjF6fH.listIterator(0);
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator2;
                if (l3yuamda6.hasNext()) {
                    Object next = l3yuamda6.next();
                    okDHh40aW okdhh40aw = (okDHh40aW) next;
                    int ordinal = ((o3fCpO) bcoboemnl6.getValue()).ordinal();
                    if (ordinal != 0) {
                        listIterator = listIterator2;
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                Analytics_hLre3N.ADIKda();
                                return;
                            } else if (okdhh40aw.ezDzCv6 != null) {
                                listIterator2 = listIterator;
                            }
                        } else if (okdhh40aw.ezDzCv6 == null) {
                            listIterator2 = listIterator;
                        }
                    } else {
                        listIterator = listIterator2;
                    }
                    arrayList3.add(next);
                    listIterator2 = listIterator;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        int i6 = i5 + 1;
                        int i7 = size;
                        okDHh40aW okdhh40aw2 = (okDHh40aW) obj4;
                        if (FrFCZD.M2b6zB((String) bcoboemnl5.getValue())) {
                            arrayList2 = arrayList3;
                            i2 = i6;
                        } else {
                            arrayList2 = arrayList3;
                            i2 = i6;
                            if (!FrFCZD.UhKhm3qDn(okdhh40aw2.whjgU, FrFCZD.KGq6Kc274((String) bcoboemnl5.getValue()).toString(), true)) {
                                size = i7;
                                i5 = i2;
                                arrayList3 = arrayList2;
                            }
                        }
                        arrayList4.add(obj4);
                        size = i7;
                        i5 = i2;
                        arrayList3 = arrayList2;
                    }
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 36.0f);
                    bcOBOeMNL bcoboemnl8 = bcoboemnl6;
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8) {
                        o3fcpo = o3fcpo2;
                    } else {
                        o3fcpo = o3fcpo2;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH);
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), kw71SC.whjgU(8.0f));
                    DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                    xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, XcKdE5p6S.K9OlLG, tkgrjv), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
                    int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg3);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                        b4nhmkOZi = b4nhmkOZi5;
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi);
                    } else {
                        b4nhmkOZi = b4nhmkOZi5;
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH2);
                    int Ads_i8 = i4;
                    o3fCpO o3fcpo3 = o3fcpo;
                    float f = 8.0f;
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_L2rF0s4.rDKpR1(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
                    String str2 = (String) bcoboemnl5.getValue();
                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, null, 0L, 0, 0L, null, 16777212);
                    long j3 = XcKdE5p6S.LjzdkTaiR;
                    T6lqm57d t6lqm57d = new T6lqm57d(j3);
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    boolean ADIKda = a9wpCYS2.ADIKda(clntcv2m3);
                    Object NypfFTf4 = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf4 == obj3) {
                        NypfFTf4 = new cjz9J6(17, clntcv2m3);
                        a9wpCYS2.IlzY9q(NypfFTf4);
                    }
                    xxxBs8 f6rOkeW4 = PoseTrack_JJERC.f6rOkeW(layoutWeightElement, false, (dLG4I) NypfFTf4);
                    Object NypfFTf5 = a9wpCYS2.NypfFTf();
                    if (NypfFTf5 == obj3) {
                        bcoboemnl = bcoboemnl5;
                        NypfFTf5 = new qi60KUK(bcoboemnl, 4);
                        a9wpCYS2.IlzY9q(NypfFTf5);
                    } else {
                        bcoboemnl = bcoboemnl5;
                    }
                    dJrprtRJ djrprtrj2 = djrprtrj;
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
                    bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                    Object obj5 = obj3;
                    clnTCv2M clntcv2m4 = clntcv2m3;
                    ArrayList arrayList5 = arrayList4;
                    boolean Ads_z4 = true;
                    ZQ9rhrD.whjgU(str2, (dLG4I) NypfFTf5, f6rOkeW4, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(-252587201, new PoseTrack_lAzwWBu5(clntcv2m3, bcoboemnl, 10), a9wpCYS2), a9wpCYS, 100859952, 221184, 16088);
                    a9wpCYS.VqSO4Lt(true);
                    xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(ag92vGOx1, 1.0f), kw71SC.whjgU(8.0f)), Timeline_an1.HyZdy(0.22f, XcKdE5p6S.qLct9R1Ik, j3), tkgrjv), false, null, new wiscaxPx(0), oeH2scV0n, 11), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS, 54);
                    int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg4);
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                        b4nhmkOZi2 = b4nhmkOZi7;
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi2);
                    } else {
                        b4nhmkOZi2 = b4nhmkOZi7;
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = b4nhmkOZi2;
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_a21.udFZ2CUi(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j3, a9wpCYS, 3504, 0);
                    Rn7KVJ rn7KVJ2 = rn7KVJ;
                    AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m4.Jqjm8(), null, j3, EffectDef_swMCD5Wa.kYyJL6z(12), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 994);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(true);
                    a9wpCYS2.VqSO4Lt(true);
                    wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                    int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW6);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg5);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi8);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH4);
                    a9wpCYS2.rinpGNjq6(1489324626);
                    for (Iterator it3 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(o3fcpo3, clntcv2m4.XUwdTqYf9()), new DataModel_yluye(o3fCpO.AAWjF6fH, clntcv2m4.z0RjZJX()), new DataModel_yluye(o3fCpO.QVd7WzeM, clntcv2m4.ERbgsa())).iterator(); it3.hasNext(); it3 = it3) {
                        DataModel_yluye yluyeVar = (DataModel_yluye) it3.next();
                        o3fCpO o3fcpo4 = (o3fCpO) yluyeVar.ADIKda;
                        String str3 = (String) yluyeVar.AAWjF6fH;
                        boolean z5 = ((o3fCpO) bcoboemnl8.getValue()) == o3fcpo4;
                        xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 30.0f), kw71SC.whjgU(15.0f));
                        DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                        xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z2, z5 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rGxYDgGQl, tkgrjv);
                        wiscaxPx wiscaxpx = new wiscaxPx(0);
                        boolean l844Z = a9wpCYS2.l844Z(o3fcpo4.ordinal());
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (l844Z) {
                            obj = obj5;
                        } else {
                            obj = obj5;
                            if (NypfFTf6 != obj) {
                                bcoboemnl4 = bcoboemnl8;
                                xxxBs8 K9OlLG3 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, wiscaxpx, (OeH2scV0n) NypfFTf6, 11), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                                dJrprtRJ djrprtrj3 = djrprtrj2;
                                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                                hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG3);
                                msyZfDThs.whjgU.getClass();
                                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                    a9wpCYS2.tbvUv();
                                } else {
                                    a9wpCYS2.ETXmI(kJ6awnFR52);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg6);
                                PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                                if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi9);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH5);
                                DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                                bcoboemnl8 = bcoboemnl4;
                                AudioDecodeAAC_Merged.pCMOplmOO(str3, null, !z5 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.VqSO4Lt(true);
                                obj5 = obj;
                                djrprtrj2 = djrprtrj3;
                            }
                        }
                        bcoboemnl4 = bcoboemnl8;
                        NypfFTf6 = new NjTMcn(o3fcpo4, 27, bcoboemnl4);
                        a9wpCYS2.IlzY9q(NypfFTf6);
                        xxxBs8 K9OlLG32 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, wiscaxpx, (OeH2scV0n) NypfFTf6, 11), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        dJrprtRJ djrprtrj32 = djrprtrj2;
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj32, false);
                        hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg62 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH52 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG32);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR522 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg62);
                        PoseTrack_B4nhmkOZi b4nhmkOZi92 = aeKBw8qF.HFMOOd6dn;
                        if (!a9wpCYS2.w1oFEcp8) {
                        }
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi92);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH52);
                        DataModel_V5wTnZ v5wTnZ32 = XcKdE5p6S.f6rOkeW;
                        bcoboemnl8 = bcoboemnl4;
                        AudioDecodeAAC_Merged.pCMOplmOO(str3, null, !z5 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.VqSO4Lt(true);
                        obj5 = obj;
                        djrprtrj2 = djrprtrj32;
                    }
                    dJrprtRJ djrprtrj4 = djrprtrj2;
                    Object obj6 = obj5;
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.VqSO4Lt(true);
                    if (arrayList5.isEmpty()) {
                        a9wpCYS2.rinpGNjq6(737928286);
                        String jI7E8j0kt = clntcv2m4.jI7E8j0kt();
                        DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                        PoseTrack_SOH0xex.whjgU(jI7E8j0kt, MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 16.0f, 1), XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                        a9wpCYS2 = a9wpCYS;
                        Ads_z = false;
                    } else {
                        Ads_z = false;
                        a9wpCYS2.rinpGNjq6(715689630);
                    }
                    a9wpCYS2.VqSO4Lt(Ads_z);
                    a9wpCYS2.rinpGNjq6(1963477265);
                    int size2 = arrayList5.size();
                    int UI_i9 = 0;
                    while (UI_i9 < size2) {
                        ArrayList arrayList6 = arrayList5;
                        int i10 = UI_i9 + 1;
                        okDHh40aW okdhh40aw3 = (okDHh40aW) arrayList6.get(UI_i9);
                        String str4 = okdhh40aw3.f6rOkeW;
                        w0ntNMG w0ntnmg3 = okdhh40aw3.ezDzCv6;
                        boolean efpUr = EffectDef_kpF3wsvz.efpUr(str4, str);
                        xxxBs8 kYyJL6z3 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 44.0f), kw71SC.whjgU(f));
                        if (efpUr) {
                            DataModel_V5wTnZ v5wTnZ5 = XcKdE5p6S.f6rOkeW;
                            j = XcKdE5p6S.K9OlLG;
                        } else {
                            int i11 = FLGa5.LyrUgTu;
                            j = FLGa5.ETXmI;
                        }
                        xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z3, j, tkgrjv);
                        wiscaxPx wiscaxpx2 = new wiscaxPx(0);
                        int i12 = Ads_i8;
                        boolean HFMOOd6dn = ((i12 & 896) == 256 ? Ads_z4 : false) | a9wpCYS2.HFMOOd6dn(okdhh40aw3);
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn || NypfFTf7 == obj6) {
                            NypfFTf7 = new NjTMcn(28, dlg4i, okdhh40aw3);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, wiscaxpx2, (OeH2scV0n) NypfFTf7, 11), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 10);
                        tkGRjv tkgrjv2 = tkgrjv;
                        Rn7KVJ rn7KVJ3 = rn7KVJ2;
                        wf0ukyY f6rOkeW7 = CLSlJ9DB.f6rOkeW(new xCKivj(f, Ads_z4, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ3, a9wpCYS2, 54);
                        int i13 = size2;
                        int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi10, f6rOkeW7);
                        PoseTrack_B4nhmkOZi b4nhmkOZi11 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi11, yzolvGg7);
                        PoseTrack_B4nhmkOZi b4nhmkOZi12 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8) {
                            arrayList = arrayList6;
                        } else {
                            arrayList = arrayList6;
                        }
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi12);
                        PoseTrack_B4nhmkOZi b4nhmkOZi13 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi13, hnbcH6);
                        String str5 = okdhh40aw3.whjgU;
                        DataModel_V5wTnZ v5wTnZ6 = XcKdE5p6S.f6rOkeW;
                        long j4 = XcKdE5p6S.IexGxNR;
                        long kYyJL6z4 = EffectDef_swMCD5Wa.kYyJL6z(17);
                        List list2 = Y8dQu.f6rOkeW;
                        lCFmWy0v whjgU4 = Y8dQu.whjgU(okdhh40aw3.f6rOkeW);
                        if (whjgU4 == null) {
                            whjgU4 = lCFmWy0v.ADIKda;
                        }
                        Ads_i8 = i12;
                        rn7KVJ2 = rn7KVJ3;
                        int i14 = 29;
                        ArrayList arrayList7 = arrayList;
                        PoseTrack_SOH0xex.whjgU(str5, new LayoutWeightElement(1.0f, true), j4, kYyJL6z4, null, null, whjgU4, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 24960, 24960, 241512);
                        String z0RjZJX = w0ntnmg3 != null ? clntcv2m4.z0RjZJX() : clntcv2m4.ERbgsa();
                        long j5 = XcKdE5p6S.vnhhF08tq;
                        PoseTrack_SOH0xex.whjgU(z0RjZJX, null, j5, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 24960, 24576, 245738);
                        PKZt48 tbvUv = EffectDef_wMIEmhTEE.tbvUv();
                        if (efpUr) {
                            j2 = XcKdE5p6S.LjzdkTaiR;
                        } else {
                            int i15 = FLGa5.LyrUgTu;
                            j2 = FLGa5.ETXmI;
                        }
                        a9wpCYS2 = a9wpCYS;
                        PoseTrack_kDhNd.f6rOkeW(tbvUv, null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j2, a9wpCYS2, 432, 0);
                        xxxBs8 kYyJL6z5 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 40.0f), kw71SC.f6rOkeW);
                        if (w0ntnmg3 != null) {
                            a9wpCYS2.rinpGNjq6(-789319286);
                            wiscaxPx wiscaxpx3 = new wiscaxPx(0);
                            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(w0ntnmg3);
                            Object NypfFTf8 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf8 == obj6) {
                                bcoboemnl2 = bcoboemnl9;
                                NypfFTf8 = new NjTMcn(w0ntnmg3, i14, bcoboemnl2);
                                a9wpCYS2.IlzY9q(NypfFTf8);
                            } else {
                                bcoboemnl2 = bcoboemnl9;
                            }
                            xxxBs8 HFMOOd6dn3 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1, false, null, wiscaxpx3, (OeH2scV0n) NypfFTf8, 11);
                            clntcv2m = clntcv2m4;
                            boolean ADIKda2 = a9wpCYS2.ADIKda(clntcv2m);
                            Object NypfFTf9 = a9wpCYS2.NypfFTf();
                            if (ADIKda2 || NypfFTf9 == obj6) {
                                NypfFTf9 = new cjz9J6(19, clntcv2m);
                                a9wpCYS2.IlzY9q(NypfFTf9);
                            }
                            z2 = false;
                            xxxbs8 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn3, false, (dLG4I) NypfFTf9);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            clntcv2m = clntcv2m4;
                            bcoboemnl2 = bcoboemnl9;
                            z2 = false;
                            a9wpCYS2.rinpGNjq6(-789316799);
                            a9wpCYS2.VqSO4Lt(false);
                            xxxbs8 = ag92vGOx1;
                        }
                        xxxBs8 l844Z2 = kYyJL6z5.l844Z(xxxbs8);
                        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj4, z2);
                        int hashCode7 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg8 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi10, ul9uLJUM3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi11, yzolvGg8);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode7))) {
                            v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, b4nhmkOZi12);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi13, hnbcH7);
                        if (w0ntnmg3 != null) {
                            a9wpCYS2.rinpGNjq6(2088338700);
                            bcoboemnl3 = bcoboemnl2;
                            clntcv2m2 = clntcv2m;
                            PoseTrack_kDhNd.f6rOkeW(EffectDef_a21.w1oFEcp8(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j5, a9wpCYS2, 3504, 0);
                            z3 = false;
                        } else {
                            clntcv2m2 = clntcv2m;
                            bcoboemnl3 = bcoboemnl2;
                            z3 = false;
                            a9wpCYS2.rinpGNjq6(2063877251);
                        }
                        a9wpCYS2.VqSO4Lt(z3);
                        Ads_z4 = true;
                        a9wpCYS2.VqSO4Lt(true);
                        a9wpCYS2.VqSO4Lt(true);
                        bcoboemnl9 = bcoboemnl3;
                        clntcv2m4 = clntcv2m2;
                        UI_i9 = i10;
                        tkgrjv = tkgrjv2;
                        size2 = i13;
                        arrayList5 = arrayList7;
                        f = 8.0f;
                    }
                    clnTCv2M clntcv2m5 = clntcv2m4;
                    bcOBOeMNL bcoboemnl10 = bcoboemnl9;
                    a9wpCYS2.VqSO4Lt(false);
                    w0ntNMG w0ntnmg4 = (w0ntNMG) bcoboemnl10.getValue();
                    if (w0ntnmg4 == null) {
                        a9wpCYS2.rinpGNjq6(740429055);
                        a9wpCYS2.VqSO4Lt(false);
                        dlg4i3 = dlg4i2;
                    } else {
                        a9wpCYS2.rinpGNjq6(740429056);
                        DataModel_V5wTnZ v5wTnZ7 = XcKdE5p6S.f6rOkeW;
                        long j6 = XcKdE5p6S.QVd7WzeM;
                        Object NypfFTf10 = a9wpCYS2.NypfFTf();
                        if (NypfFTf10 == obj6) {
                            NypfFTf10 = new Qblxt(bcoboemnl10, 29);
                            a9wpCYS2.IlzY9q(NypfFTf10);
                        }
                        dlg4i3 = dlg4i2;
                        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                        EffectDef_P7QN3tBz.f6rOkeW((OeH2scV0n) NypfFTf10, EffectDef_ahYTF0COw.ABtCvv(465581678, new QT7m3r4j(dlg4i3, w0ntnmg4, bcoboemnl10, clntcv2m5), a9wpCYS2), null, EffectDef_ahYTF0COw.ABtCvv(-848248208, new PoseTrack_oVpAj6Kv4(bcoboemnl10, clntcv2m5, 9), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(2132889202, new PoseTrack_aKkBB3WU(clntcv2m5, 23, w0ntnmg4), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(-671509389, new b7hm8V(4, clntcv2m5), a9wpCYS2), null, j6, 0L, 0L, 0L, null, a9wpCYS3, 102435894, 0, 16020);
                        a9wpCYS2 = a9wpCYS3;
                        a9wpCYS2.VqSO4Lt(false);
                    }
                }
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_o4Evb(str, list, dlg4i, oeH2scV0n, dlg4i3, i, 18);
        }
    }

    public static final void ul9uLJUM(bcOBOeMNL bcoboemnl, U9XepNgT u9XepNgT, bcOBOeMNL bcoboemnl2, PZx69Wt pZx69Wt, int i, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        Float YjE2wtb2 = HmzFimK.YjE2wtb2(T2AXuk0.vnhhF08tq(FrFCZD.KGq6Kc274(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH).toString(), ',', '.'));
        if (YjE2wtb2 != null) {
            float floatValue = YjE2wtb2.floatValue();
            dLG4I dlg4i = (dLG4I) bcoboemnl2.getValue();
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue, Float.valueOf(pZx69Wt.ADIKda).floatValue(), Float.valueOf(pZx69Wt.AAWjF6fH).floatValue());
            dlg4i.invoke(Float.valueOf(i <= 0 ? ModelVideoImportPipeline.JYycKj(j8bBm6Bc) : ModelVideoImportPipeline.JYycKj(j8bBm6Bc * 10.0f) / 10.0f));
        }
        Boolean bool = Boolean.FALSE;
        bcoboemnl3.setValue(bool);
        bcoboemnl4.setValue(bool);
        if (u9XepNgT != null) {
            ((Lig4Y) u9XepNgT).f6rOkeW();
        }
    }

    public static final void whjgU(String str, float f, dLG4I dlg4i, PZx69Wt pZx69Wt, PZx69Wt pZx69Wt2, int i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-593925685);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS2.ul9uLJUM(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS2.HFMOOd6dn(pZx69Wt) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= a9wpCYS2.HFMOOd6dn(pZx69Wt2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= a9wpCYS2.l844Z(i) ? 131072 : Parser.ARGC_LIMIT;
        }
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = (i3 >> 3) & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS2);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 34.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 52.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), ZSYDwg6.LyrUgTu, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 28080, 992);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, Float.valueOf(pZx69Wt.ADIKda).floatValue(), Float.valueOf(pZx69Wt.AAWjF6fH).floatValue());
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j = XcKdE5p6S.LjzdkTaiR;
            PoseTrack_GAL5vw l844Z = PoseTrack_Ecl51LNZV.l844Z(j, j, 0L, XcKdE5p6S.O6GpiiET, 0L, 0L, 0L, 0L, a9wpCYS, 1012);
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f, true), 24.0f);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl) | ((458752 & i3) == 131072) | ((i3 & 896) == 256);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new wN5Uvs(i, dlg4i, nxY6Wnl, 5);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            int i5 = i3 << 3;
            int i6 = i3;
            PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf, pCMOplmOO2, false, pZx69Wt, 0, null, l844Z, null, a9wpCYS, i5 & 57344, 360);
            int i7 = i6 >> 9;
            ezDzCv6(f, pZx69Wt2, i, dlg4i, str, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i5 & 7168) | (i7 & 896) | i4 | (i7 & Token.DOT) | ((i6 << 12) & 57344), 32);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dEegH(str, f, dlg4i, pZx69Wt, pZx69Wt2, i, i2);
        }
    }
}
