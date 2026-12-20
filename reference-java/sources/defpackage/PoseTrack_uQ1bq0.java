package defpackage;

import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_uQ1bq0 {
    public static float ezDzCv6;
    public static long f6rOkeW;
    public static long l844Z;
    public static long ul9uLJUM;
    public static float whjgU;

    static {
        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
        f6rOkeW = XcKdE5p6S.LjzdkTaiR;
        whjgU = 9.0f;
        ezDzCv6 = 86.0f;
        ul9uLJUM = EffectDef_swMCD5Wa.kYyJL6z(11);
        l844Z = EffectDef_swMCD5Wa.kYyJL6z(9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ed, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.NypfFTf(), java.lang.Integer.valueOf(UI_r6)) == false) goto L130;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v25, types: [PoseTrack_I5TUgJER] */
    /* JADX WARN: Type inference failed for: r6v32, types: [PoseTrack_I5TUgJER] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(final String str, final boolean Ads_z, final boolean z2, final boolean z3, final OeH2scV0n oeH2scV0n, final boolean Ads_z4, boolean z5, final OeH2scV0n oeH2scV0n2, List list, boolean z6, boolean z7, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        boolean z8;
        int i5;
        int i6;
        int i7;
        PoseTrack_I5TUgJER i5TUgJER2;
        final List list2;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        long j;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        PoseTrack_JBDvxFC jBDvxFC;
        DataModel_cC6426 cc6426;
        PoseTrack_JBDvxFC jBDvxFC2;
        byte Ads_b;
        xxxBs8 ezDzCv62;
        bcOBOeMNL bcoboemnl3;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        KJ6awnFR5 kJ6awnFR5;
        Integer num;
        List list3;
        boolean z12;
        PoseTrack_A9wpCYS a9wpCYS2;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        boolean z13;
        List list4;
        boolean z14;
        PoseTrack_I5TUgJER i5TUgJER3;
        boolean z15;
        long j2;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(1242857316);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS3.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= a9wpCYS3.pCMOplmOO(z2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS3.pCMOplmOO(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= a9wpCYS3.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= a9wpCYS3.pCMOplmOO(Ads_z4) ? 131072 : Parser.ARGC_LIMIT;
        }
        int Ads_i8 = i3 & 64;
        if (Ads_i8 != 0) {
            i4 |= 1572864;
            z8 = z5;
        } else {
            z8 = z5;
            if ((i & 1572864) == 0) {
                i4 |= a9wpCYS3.pCMOplmOO(z8) ? 1048576 : 524288;
            }
        }
        if ((i & 12582912) == 0) {
            i4 |= a9wpCYS3.ADIKda(oeH2scV0n2) ? 8388608 : 4194304;
        }
        int UI_i9 = i3 & 256;
        if (UI_i9 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i4 |= a9wpCYS3.ADIKda(list) ? 67108864 : 33554432;
        }
        int i10 = i3 & 512;
        if (i10 != 0) {
            i5 = i10;
            i6 = i4 | 805306368;
        } else {
            if ((i & 805306368) == 0) {
                i5 = i10;
                i4 |= a9wpCYS3.pCMOplmOO(z6) ? 536870912 : 268435456;
            } else {
                i5 = i10;
            }
            i6 = i4;
        }
        int i11 = i3 & 1024;
        if (i11 != 0) {
            i7 = 54;
        } else if ((i2 & 6) == 0) {
            i7 = i2 | (a9wpCYS3.pCMOplmOO(z7) ? 4 : 2);
        } else {
            i7 = i2;
        }
        if (a9wpCYS3.EdgpIq(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            boolean z16 = Ads_i8 != 0 ? false : z8;
            List list5 = UI_i9 != 0 ? iSrlW8ZYG.ADIKda : list;
            boolean z17 = i5 != 0 ? false : z6;
            boolean z18 = i11 != 0 ? true : z7;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n2, a9wpCYS3);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS3);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(list5, a9wpCYS3);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(UgSSdblux, XcKdE5p6S.UgSSdblux);
            long j3 = XcKdE5p6S.K9OlLG;
            tjvwl whjgU2 = kw71SC.whjgU(6.0f);
            xxxBs8 applyActivePropertyOutline = ThemeColorManager.applyActivePropertyOutline(MediaCodec_X5PRUel.whjgU(pCMOplmOO, j3, whjgU2), Ads_z, whjgU2);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            List list6 = list5;
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, applyActivePropertyOutline);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8) {
                j = j3;
            } else {
                j = j3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi5);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, hnbcH);
            long f6rOkeW2 = ((KDFtU) a9wpCYS3.QVd7WzeM(RyRPy.rj2oTU)).f6rOkeW();
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                bcoboemnl = nxY6Wnl;
                bcoboemnl2 = nxY6Wnl2;
                NypfFTf2 = new DataModel_cC6426(0L);
                a9wpCYS3.IlzY9q(NypfFTf2);
            } else {
                bcoboemnl = nxY6Wnl;
                bcoboemnl2 = nxY6Wnl2;
            }
            DataModel_cC6426 cc64262 = (DataModel_cC6426) NypfFTf2;
            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, K9OlLG);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, yzolvGg2);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, hnbcH2);
            xxxBs8 ezDzCv63 = K1RHrz.ezDzCv6(ag92vGOx1, 1.0f);
            PoseTrack_JBDvxFC jBDvxFC3 = PoseTrack_JBDvxFC.f6rOkeW;
            xxxBs8 l844Z2 = ezDzCv63.l844Z(z18 ? ag92vGOx1 : jBDvxFC3.ezDzCv6(ag92vGOx1, 1.0f, true));
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = H6OWkXZ5h.ETXmI(a9wpCYS3);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf3;
            boolean HFMOOd6dn = a9wpCYS3.HFMOOd6dn(nxY6Wnl3);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn || NypfFTf4 == ss1Var) {
                jBDvxFC = jBDvxFC3;
                cc6426 = cc64262;
                NypfFTf4 = new GLRender_p0i3W26S(14, cc6426, nxY6Wnl3, bcoboemnl4);
                a9wpCYS3.IlzY9q(NypfFTf4);
            } else {
                jBDvxFC = jBDvxFC3;
                cc6426 = cc64262;
            }
            OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf4;
            boolean UgSSdblux2 = a9wpCYS3.UgSSdblux(f6rOkeW2) | a9wpCYS3.HFMOOd6dn(bcoboemnl) | a9wpCYS3.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (UgSSdblux2 || NypfFTf5 == ss1Var) {
                NypfFTf5 = new TW4UCHG6(cc6426, f6rOkeW2, bcoboemnl, bcoboemnl2);
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            xxxBs8 pCMOplmOO2 = MediaCodec_X5PRUel.pCMOplmOO(l844Z2, fz3a4Var, oeH2scV0n3, (OeH2scV0n) NypfFTf5, 444);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, pCMOplmOO2);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, hnbcH3);
            float f = ezDzCv6;
            if (z18) {
                ezDzCv62 = K1RHrz.rj2oTU(ag92vGOx1, f);
                jBDvxFC2 = jBDvxFC;
                Ads_b = 0;
            } else {
                jBDvxFC2 = jBDvxFC;
                Ads_b = 0;
                ezDzCv62 = jBDvxFC2.ezDzCv6(K1RHrz.O6GpiiET(ag92vGOx1, f, TimelineKeyframeEngine.ezDzCv6, 2), 1.0f, false);
            }
            uTZMx f6rOkeW5 = f5wae.f6rOkeW(new xCKivj(3.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
            PoseTrack_JBDvxFC jBDvxFC4 = jBDvxFC2;
            int hashCode4 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ezDzCv62);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, f6rOkeW5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, yzolvGg4);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS3, hashCode4, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, hnbcH4);
            pCMOplmOO(str, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, Ads_z, null, a9wpCYS3, (i6 & 14) | ((i6 << 3) & 896));
            float f2 = whjgU;
            xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(ag92vGOx1, f2);
            wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS3, 54);
            int hashCode5 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, pCMOplmOO3);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, f6rOkeW6);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, yzolvGg5);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS3, hashCode5, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, hnbcH5);
            if (z2) {
                a9wpCYS3.rinpGNjq6(843892261);
                if (z17) {
                    b4nhmkOZi = b4nhmkOZi4;
                    j2 = Timeline_an1.HyZdy(0.5f, j, XcKdE5p6S.LjzdkTaiR);
                } else {
                    b4nhmkOZi = b4nhmkOZi4;
                    j2 = XcKdE5p6S.LjzdkTaiR;
                }
                b4nhmkOZi2 = b4nhmkOZi5;
                kJ6awnFR5 = kJ6awnFR52;
                num = 54;
                long j4 = j2;
                list3 = list6;
                bcoboemnl3 = bcoboemnl4;
                Timeline_an1.QVd7WzeM(7.0f, z3, j4, XcKdE5p6S.nxY6Wnl, K1RHrz.wZgCypW(ag92vGOx1, f2), a9wpCYS3, ((i6 >> 6) & Token.DOT) | 199686, 16);
                a9wpCYS2 = a9wpCYS3;
                z12 = false;
            } else {
                bcoboemnl3 = bcoboemnl4;
                b4nhmkOZi = b4nhmkOZi4;
                kJ6awnFR5 = kJ6awnFR52;
                num = 54;
                list3 = list6;
                z12 = false;
                a9wpCYS2 = a9wpCYS3;
                b4nhmkOZi2 = b4nhmkOZi5;
                a9wpCYS2.rinpGNjq6(815078598);
            }
            a9wpCYS2.VqSO4Lt(z12);
            if (Ads_z4) {
                a9wpCYS2.rinpGNjq6(845009563);
                PoseTrack_SOH0xex.whjgU("PoseTrack_ex", null, z16 ? XcKdE5p6S.efpUr : f6rOkeW, EffectDef_swMCD5Wa.kYyJL6z(7), null, ZSYDwg6.K9OlLG, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(7), 0, false, 0, 0, null, null, a9wpCYS2, 1597446, 48, 260010);
                z13 = false;
            } else {
                z13 = false;
                a9wpCYS2.rinpGNjq6(815078598);
            }
            a9wpCYS2.VqSO4Lt(z13);
            x81uH1X.qLct9R1Ik(a9wpCYS2, true, true, true);
            if (z18) {
                a9wpCYS2.rinpGNjq6(1900120444);
                xxxBs8 ezDzCv64 = jBDvxFC4.ezDzCv6(ag92vGOx1, 1.0f, true);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, z13);
                int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ezDzCv64);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, ul9uLJUM3);
                PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg6);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH6);
                ag92vGOx1 = ag92vGOx1;
                xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW7 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                int hashCode7 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux3);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW7);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg7);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode7))) {
                    v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH7);
                ?? UI_r6 = i5TUgJER;
                UI_r6.whjgU(jBDvxFC4, a9wpCYS2, num);
                x81uH1X.qLct9R1Ik(a9wpCYS2, true, true, false);
                list4 = list3;
                z14 = true;
                i5TUgJER3 = UI_r6;
            } else {
                PoseTrack_B4nhmkOZi b4nhmkOZi8 = b4nhmkOZi;
                ?? r62 = i5TUgJER;
                a9wpCYS2.rinpGNjq6(1900571463);
                wf0ukyY f6rOkeW8 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                int hashCode8 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg8 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                a9wpCYS2.WfEYtijf();
                list4 = list3;
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW8);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, yzolvGg8);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode8))) {
                    v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH8);
                r62.whjgU(jBDvxFC4, a9wpCYS2, num);
                z14 = true;
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
                i5TUgJER3 = r62;
            }
            a9wpCYS2.VqSO4Lt(z14);
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-2000678516);
                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                int i12 = 11;
                if (NypfFTf6 == ss1Var) {
                    NypfFTf6 = new UeIFbT8(bcoboemnl3, i12);
                    a9wpCYS2.IlzY9q(NypfFTf6);
                }
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
                bXf5na.f6rOkeW(true, (OeH2scV0n) NypfFTf6, MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, kw71SC.whjgU(4.0f)), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(-1570357154, new PoseTrack_VBxM8JI(nxY6Wnl3, i12, bcoboemnl3), a9wpCYS2), a9wpCYS4, 54, 2040);
                a9wpCYS3 = a9wpCYS4;
                z15 = false;
            } else {
                a9wpCYS3 = a9wpCYS2;
                z15 = false;
                a9wpCYS3.rinpGNjq6(-2031705052);
            }
            a9wpCYS3.VqSO4Lt(z15);
            a9wpCYS3.VqSO4Lt(true);
            list2 = list4;
            z11 = z16;
            z9 = z17;
            z10 = z18;
            i5TUgJER2 = i5TUgJER3;
        } else {
            i5TUgJER2 = i5TUgJER;
            a9wpCYS3.VIhQS3();
            list2 = list;
            z9 = z6;
            z10 = z7;
            z11 = z8;
        }
        d1j8kzvbl v1apS = a9wpCYS3.v1apS();
        if (v1apS != null) {
            final PoseTrack_I5TUgJER i5TUgJER4 = i5TUgJER2;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: pCT7mY0BV
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    PoseTrack_uQ1bq0.ADIKda(str, Ads_z, z2, z3, oeH2scV0n, Ads_z4, z11, oeH2scV0n2, list2, z9, z10, i5TUgJER4, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i3);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void HFMOOd6dn(boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1943892754);
        int i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = K1RHrz.K9OlLG(ag92vGOx1, 38.0f, 20.0f);
            long j = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.wZgCypW;
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K9OlLG, j, tjvwlVar);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_qV9PEI7(nxY6Wnl, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(PoseTrack_xSvDYbMr.f6rOkeW(whjgU2, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf), 2.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(Ads_z ? DepthMeshTextureRenderer.K9OlLG : DepthMeshTextureRenderer.LyrUgTu, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(ag92vGOx1, 16.0f), Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.nxY6Wnl, tjvwlVar), a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IVpXi(Ads_z, oeH2scV0n, i, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(final String str, final List list, final int i, final dLG4I dlg4i, final boolean Ads_z, final boolean z2, final boolean z3, final boolean Ads_z4, final OeH2scV0n oeH2scV0n, final boolean z5, final boolean z6, final OeH2scV0n oeH2scV0n2, final List list2, ZD4P9q zD4P9q, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3, final int i4) {
        int i5;
        final ZD4P9q zD4P9q2;
        d1j8kzvbl v1apS;
        str.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1002200091);
        int i6 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.l844Z(i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.pCMOplmOO(Ads_z) ? 16384 : 8192) | (a9wpCYS.pCMOplmOO(z2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.pCMOplmOO(z3) ? 1048576 : 524288) | (a9wpCYS.pCMOplmOO(Ads_z4) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(oeH2scV0n) ? 67108864 : 33554432) | (a9wpCYS.pCMOplmOO(z5) ? 536870912 : 268435456);
        int i7 = i3 | (a9wpCYS.pCMOplmOO(z6) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 32 : 16) | (a9wpCYS.ADIKda(list2) ? 256 : Token.CATCH);
        int Ads_i8 = i4 & 8192;
        if (Ads_i8 != 0) {
            i7 |= 3072;
            i5 = Ads_i8;
        } else {
            i5 = Ads_i8;
            if ((i3 & 3072) == 0) {
                i7 |= a9wpCYS.HFMOOd6dn(zD4P9q) ? 2048 : 1024;
                if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 1171) != 1170)) {
                    a9wpCYS.VIhQS3();
                    zD4P9q2 = zD4P9q;
                } else {
                    ZD4P9q zD4P9q3 = i5 != 0 ? null : zD4P9q;
                    PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(278475712, new PoseTrack_F0ODe(list, i, zD4P9q3, dlg4i, 1), a9wpCYS);
                    int UI_i9 = i6 >> 9;
                    int i10 = (i6 & 14) | (UI_i9 & Token.DOT) | (UI_i9 & 896) | (UI_i9 & 7168);
                    int i11 = i6 >> 12;
                    int i12 = i7 << 18;
                    ADIKda(str, Ads_z, z2, z3, oeH2scV0n, z5, z6, oeH2scV0n2, list2, Ads_z4, false, ABtCvv, a9wpCYS, (i12 & 234881024) | i10 | (57344 & i11) | (i11 & 458752) | (3670016 & i12) | (29360128 & i12) | ((i6 << 6) & 1879048192), 48, 1024);
                    zD4P9q2 = zD4P9q3;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    v1apS.ul9uLJUM = new HZG6iE9(str, list, i, dlg4i, Ads_z, z2, z3, Ads_z4, oeH2scV0n, z5, z6, oeH2scV0n2, list2, zD4P9q2, i2, i3, i4) { // from class: dOqkxl
                        public final /* synthetic */ List AAWjF6fH;
                        public final /* synthetic */ String ADIKda;
                        public final /* synthetic */ dLG4I ETXmI;
                        public final /* synthetic */ boolean K9OlLG;
                        public final /* synthetic */ int LjzdkTaiR;
                        public final /* synthetic */ boolean LyrUgTu;
                        public final /* synthetic */ List O6GpiiET;
                        public final /* synthetic */ int QVd7WzeM;
                        public final /* synthetic */ OeH2scV0n VqSO4Lt;
                        public final /* synthetic */ int kYyJL6z;
                        public final /* synthetic */ boolean qLct9R1Ik;
                        public final /* synthetic */ OeH2scV0n rGxYDgGQl;
                        public final /* synthetic */ boolean rj2oTU;
                        public final /* synthetic */ ZD4P9q v1apS;
                        public final /* synthetic */ boolean wZgCypW;
                        public final /* synthetic */ boolean yzolvGg;

                        {
                            this.LjzdkTaiR = i3;
                            this.kYyJL6z = i4;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(this.LjzdkTaiR);
                            PoseTrack_uQ1bq0.UgSSdblux(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, this.kYyJL6z);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
        }
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i7 & 1171) != 1170)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void ezDzCv6(final String str, final int i, final List list, final dLG4I dlg4i, boolean Ads_z, boolean z2, boolean z3, OeH2scV0n oeH2scV0n, boolean Ads_z4, boolean z5, OeH2scV0n oeH2scV0n2, List list2, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3, final int i4) {
        int i5;
        boolean z6;
        int i6;
        boolean z7;
        int i7;
        int Ads_i8;
        OeH2scV0n oeH2scV0n3;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        final boolean z8;
        final boolean z9;
        final OeH2scV0n oeH2scV0n4;
        final OeH2scV0n oeH2scV0n5;
        final boolean z10;
        final boolean z11;
        final boolean z12;
        final List list3;
        OeH2scV0n oeH2scV0n6;
        str.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-1400402473);
        if ((i2 & 6) == 0) {
            i5 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i15 = i5 | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        int i16 = i4 & 16;
        if (i16 != 0) {
            i6 = i15 | 24576;
            z6 = Ads_z;
        } else {
            z6 = Ads_z;
            i6 = i15 | (a9wpCYS.pCMOplmOO(z6) ? 16384 : 8192);
        }
        int i17 = i4 & 32;
        if (i17 != 0) {
            i7 = i6 | 196608;
            z7 = z2;
        } else {
            z7 = z2;
            i7 = i6 | (a9wpCYS.pCMOplmOO(z7) ? 131072 : Parser.ARGC_LIMIT);
        }
        int i18 = i4 & 64;
        if (i18 != 0) {
            Ads_i8 = i7 | 1572864;
        } else {
            Ads_i8 = i7 | (a9wpCYS.pCMOplmOO(z3) ? 1048576 : 524288);
        }
        int i19 = i4 & Token.CATCH;
        if (i19 != 0) {
            UI_i9 = Ads_i8 | 12582912;
            oeH2scV0n3 = oeH2scV0n;
        } else {
            oeH2scV0n3 = oeH2scV0n;
            UI_i9 = Ads_i8 | (a9wpCYS.ADIKda(oeH2scV0n3) ? 8388608 : 4194304);
        }
        int i20 = i4 & 256;
        if (i20 != 0) {
            i10 = UI_i9 | 100663296;
        } else {
            i10 = UI_i9 | (a9wpCYS.pCMOplmOO(Ads_z4) ? 67108864 : 33554432);
        }
        int DataModel_i21 = i4 & 512;
        if (DataModel_i21 != 0) {
            i12 = i10 | 805306368;
            i11 = DataModel_i21;
        } else {
            i11 = DataModel_i21;
            i12 = i10 | (a9wpCYS.pCMOplmOO(z5) ? 536870912 : 268435456);
        }
        int i22 = i4 & 1024;
        if (i22 != 0) {
            i14 = i3 | 6;
            i13 = i22;
        } else if ((i3 & 6) == 0) {
            i13 = i22;
            i14 = i3 | (a9wpCYS.ADIKda(oeH2scV0n2) ? 4 : 2);
        } else {
            i13 = i22;
            i14 = i3;
        }
        int i23 = i4 & 2048;
        if (i23 != 0) {
            i14 |= 48;
        } else if ((i3 & 48) == 0) {
            i14 |= a9wpCYS.ADIKda(list2) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i12 & 1, ((i12 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true)) {
            boolean z13 = i16 != 0 ? false : z6;
            boolean z14 = i17 != 0 ? false : z7;
            int i24 = i12;
            boolean z15 = i18 != 0 ? false : z3;
            if (i19 != 0) {
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new GLRender_PvFTkx0(5);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                oeH2scV0n6 = (OeH2scV0n) NypfFTf;
            } else {
                oeH2scV0n6 = oeH2scV0n3;
            }
            boolean z16 = i20 != 0 ? false : Ads_z4;
            boolean z17 = i11 != 0 ? false : z5;
            OeH2scV0n oeH2scV0n7 = i13 != 0 ? null : oeH2scV0n2;
            List list4 = i23 != 0 ? iSrlW8ZYG.ADIKda : list2;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-647252398, new Tol6I9(i, dlg4i, list), a9wpCYS);
            int i25 = i24 & 14;
            int i26 = i24 >> 9;
            int i27 = (i26 & 3670016) | i25 | (i26 & Token.DOT) | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (458752 & i26);
            int i28 = i14 << 21;
            ADIKda(str, z13, z14, z15, oeH2scV0n6, z16, z17, oeH2scV0n7, list4, false, false, ABtCvv, a9wpCYS, i27 | (29360128 & i28) | (i28 & 234881024), 54, 512);
            z10 = z13;
            z11 = z14;
            z8 = z15;
            oeH2scV0n5 = oeH2scV0n6;
            z9 = z16;
            z12 = z17;
            oeH2scV0n4 = oeH2scV0n7;
            list3 = list4;
        } else {
            a9wpCYS.VIhQS3();
            z8 = z3;
            z9 = Ads_z4;
            oeH2scV0n4 = oeH2scV0n2;
            oeH2scV0n5 = oeH2scV0n3;
            z10 = z6;
            z11 = z7;
            z12 = z5;
            list3 = list2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: CuzWWCz
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i3);
                    PoseTrack_uQ1bq0.ezDzCv6(str, i, list, dlg4i, z10, z11, z8, oeH2scV0n5, z9, z12, oeH2scV0n4, list3, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i4);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void f6rOkeW(int i, int i2, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, List list) {
        boolean Ads_z;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dLG4I dlg4i2 = dlg4i;
        a9wpCYS2.tGbU5au(-1903417199);
        int i3 = (a9wpCYS2.l844Z(i) ? 4 : 2) | i2 | (a9wpCYS2.ADIKda(list) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS2);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f), XcKdE5p6S.wZgCypW, kw71SC.whjgU(6.0f));
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new UeIFbT8(bcoboemnl, 12);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            String str = (String) BVWVeKmIb.rhcemTaC(list, i);
            if (str == null) {
                str = String.valueOf(i);
            }
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 27648, 237482);
            a9wpCYS2 = a9wpCYS;
            PoseTrack_kDhNd.f6rOkeW(AudioDecodeAAC_Merged.nccOKIk2y(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-1263991585);
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                if (NypfFTf3 == ss1Var) {
                    NypfFTf3 = new UeIFbT8(bcoboemnl, 13);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                }
                xxxBs8 whjgU3 = MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, kw71SC.whjgU(4.0f));
                PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1969074473, new PoseTrack_F0ODe(list, i, nxY6Wnl, bcoboemnl, 0), a9wpCYS2);
                Ads_z = true;
                z2 = false;
                dlg4i2 = dlg4i;
                bXf5na.f6rOkeW(true, (OeH2scV0n) NypfFTf3, whjgU3, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, ABtCvv, a9wpCYS, 54, 2040);
                a9wpCYS2 = a9wpCYS;
            } else {
                dlg4i2 = dlg4i;
                Ads_z = true;
                z2 = false;
                a9wpCYS2.rinpGNjq6(-1275093429);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new g0KQnUWR(i, list, dlg4i2, i2);
        }
    }

    public static final void l844Z(final String str, final boolean Ads_z, final dLG4I dlg4i, boolean z2, boolean z3, boolean Ads_z4, OeH2scV0n oeH2scV0n, boolean z5, boolean z6, OeH2scV0n oeH2scV0n2, List list, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        boolean z7;
        int i4;
        boolean z8;
        int i5;
        boolean z9;
        int i6;
        OeH2scV0n oeH2scV0n3;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        final boolean z10;
        final OeH2scV0n oeH2scV0n4;
        final boolean z11;
        final boolean z12;
        final boolean z13;
        final OeH2scV0n oeH2scV0n5;
        final boolean z14;
        final List list2;
        OeH2scV0n oeH2scV0n6;
        str.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(299579095);
        if ((i & 6) == 0) {
            i3 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i13 = i3 | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        int i14 = i2 & 8;
        if (i14 != 0) {
            i4 = i13 | 3072;
            z7 = z2;
        } else {
            z7 = z2;
            i4 = i13 | (a9wpCYS.pCMOplmOO(z7) ? 2048 : 1024);
        }
        int i15 = i2 & 16;
        if (i15 != 0) {
            i5 = i4 | 24576;
            z8 = z3;
        } else {
            z8 = z3;
            i5 = i4 | (a9wpCYS.pCMOplmOO(z8) ? 16384 : 8192);
        }
        int i16 = i2 & 32;
        if (i16 != 0) {
            i6 = i5 | 196608;
            z9 = Ads_z4;
        } else {
            z9 = Ads_z4;
            i6 = i5 | (a9wpCYS.pCMOplmOO(z9) ? 131072 : Parser.ARGC_LIMIT);
        }
        int i17 = i2 & 64;
        if (i17 != 0) {
            i7 = i6 | 1572864;
            oeH2scV0n3 = oeH2scV0n;
        } else {
            oeH2scV0n3 = oeH2scV0n;
            i7 = i6 | (a9wpCYS.ADIKda(oeH2scV0n3) ? 1048576 : 524288);
        }
        int i18 = i2 & Token.CATCH;
        if (i18 != 0) {
            Ads_i8 = i7 | 12582912;
        } else {
            Ads_i8 = i7 | (a9wpCYS.pCMOplmOO(z5) ? 8388608 : 4194304);
        }
        int i19 = i2 & 256;
        if (i19 != 0) {
            i10 = Ads_i8 | 100663296;
            UI_i9 = i19;
        } else {
            UI_i9 = i19;
            i10 = Ads_i8 | (a9wpCYS.pCMOplmOO(z6) ? 67108864 : 33554432);
        }
        int i20 = i2 & 512;
        if (i20 != 0) {
            i12 = i10 | 805306368;
            i11 = i20;
        } else {
            i11 = i20;
            i12 = i10 | (a9wpCYS.ADIKda(oeH2scV0n2) ? 536870912 : 268435456);
        }
        int DataModel_i21 = i2 & 1024;
        int i22 = DataModel_i21 != 0 ? 6 : a9wpCYS.ADIKda(list) ? 4 : 2;
        if (a9wpCYS.EdgpIq(i12 & 1, ((i12 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true)) {
            boolean z15 = i14 != 0 ? false : z7;
            boolean z16 = i15 != 0 ? false : z8;
            int i23 = i12;
            boolean z17 = i16 != 0 ? false : z9;
            if (i17 != 0) {
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new GLRender_PvFTkx0(3);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                oeH2scV0n6 = (OeH2scV0n) NypfFTf;
            } else {
                oeH2scV0n6 = oeH2scV0n3;
            }
            boolean z18 = i18 != 0 ? false : z5;
            boolean z19 = UI_i9 != 0 ? false : z6;
            OeH2scV0n oeH2scV0n7 = i11 != 0 ? null : oeH2scV0n2;
            List list3 = DataModel_i21 != 0 ? iSrlW8ZYG.ADIKda : list;
            int i24 = i23 & 14;
            int i25 = i23 >> 6;
            ADIKda(str, z15, z16, z17, oeH2scV0n6, z18, z19, oeH2scV0n7, list3, false, false, EffectDef_ahYTF0COw.ABtCvv(1709347580, new PoseTrack_eUTOoB(Ads_z, dlg4i, 2), a9wpCYS), a9wpCYS, i24 | (i25 & Token.DOT) | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128) | ((i22 << 24) & 234881024), 54, 512);
            z11 = z15;
            z12 = z16;
            z13 = z17;
            oeH2scV0n5 = oeH2scV0n6;
            z10 = z18;
            z14 = z19;
            oeH2scV0n4 = oeH2scV0n7;
            list2 = list3;
        } else {
            a9wpCYS.VIhQS3();
            z10 = z5;
            oeH2scV0n4 = oeH2scV0n2;
            z11 = z7;
            z12 = z8;
            z13 = z9;
            oeH2scV0n5 = oeH2scV0n3;
            z14 = z6;
            list2 = list;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: IN7DTaNwY
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    PoseTrack_uQ1bq0.l844Z(str, Ads_z, dlg4i, z11, z12, z13, oeH2scV0n5, z10, z14, oeH2scV0n4, list2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void pCMOplmOO(final String str, final long j, final boolean Ads_z, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        final xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(1623040593);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        int i3 = i2 | 3072;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (z2 || NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new zqRE0(ul9uLJUM));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean z3 = i4 == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            long j2 = ((zqRE0) bcoboemnl.getValue()).f6rOkeW;
            long j3 = ((zqRE0) bcoboemnl.getValue()).f6rOkeW;
            EffectDef_swMCD5Wa.rj2oTU(j3);
            long efpUr = EffectDef_swMCD5Wa.efpUr(j3 & 1095216660480L, zqRE0.ezDzCv6(j3) * 1.2f);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.wZgCypW;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 ul9uLJUM2 = (Ads_z && ((Boolean) bcoboemnl2.getValue()).booleanValue()) ? MediaCodec_X5PRUel.ul9uLJUM() : ag92vGOx1;
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf3 == obj) {
                NypfFTf3 = new IWSn5n4if(bcoboemnl, bcoboemnl2, 6);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            PoseTrack_SOH0xex.whjgU(str, ul9uLJUM2, j, j2, null, zSYDwg6, null, 0L, null, efpUr, 2, false, 1, 0, (dLG4I) NypfFTf3, null, a9wpCYS, 1572864 | i4 | ((i3 << 3) & 896), 28032, 165800);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: sVsawXkkZ
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    PoseTrack_uQ1bq0.pCMOplmOO(str, j, Ads_z, xxxbs82, (PoseTrack_A9wpCYS) obj2, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(final String str, final int i, final dLG4I dlg4i, final yLL1s yll1s, boolean Ads_z, boolean z2, boolean z3, OeH2scV0n oeH2scV0n, dLG4I dlg4i2, int i2, boolean Ads_z4, ZD4P9q zD4P9q, boolean z5, boolean z6, OeH2scV0n oeH2scV0n2, List list, PoseTrack_A9wpCYS a9wpCYS, final int i3, final int i4, final int i5) {
        int i6;
        dLG4I dlg4i3;
        yLL1s yll1s2;
        boolean z7;
        int i7;
        boolean z8;
        int Ads_i8;
        boolean z9;
        int UI_i9;
        OeH2scV0n oeH2scV0n3;
        int i10;
        dLG4I dlg4i4;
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
        int i23;
        int i24;
        final int i25;
        final ZD4P9q zD4P9q2;
        final boolean z10;
        final boolean z11;
        final List list2;
        final boolean z12;
        final boolean z13;
        final boolean z14;
        final OeH2scV0n oeH2scV0n4;
        final dLG4I dlg4i5;
        final boolean z15;
        final OeH2scV0n oeH2scV0n5;
        d1j8kzvbl v1apS;
        int i26;
        OeH2scV0n oeH2scV0n6;
        boolean z16;
        List list3;
        str.getClass();
        dlg4i.getClass();
        yll1s.getClass();
        a9wpCYS.tGbU5au(-1901602795);
        if ((i3 & 6) == 0) {
            i6 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= a9wpCYS.l844Z(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            dlg4i3 = dlg4i;
            i6 |= a9wpCYS.ADIKda(dlg4i3) ? 256 : Token.CATCH;
        } else {
            dlg4i3 = dlg4i;
        }
        if ((i3 & 3072) == 0) {
            yll1s2 = yll1s;
            i6 |= a9wpCYS.ADIKda(yll1s2) ? 2048 : 1024;
        } else {
            yll1s2 = yll1s;
        }
        int i27 = i5 & 16;
        if (i27 != 0) {
            i6 |= 24576;
        } else if ((i3 & 24576) == 0) {
            z7 = Ads_z;
            i6 |= a9wpCYS.pCMOplmOO(z7) ? 16384 : 8192;
            i7 = i5 & 32;
            int i28 = Parser.ARGC_LIMIT;
            if (i7 == 0) {
                i6 |= 196608;
                z8 = z2;
            } else {
                z8 = z2;
                if ((i3 & 196608) == 0) {
                    i6 |= a9wpCYS.pCMOplmOO(z8) ? 131072 : 65536;
                }
            }
            Ads_i8 = i5 & 64;
            if (Ads_i8 == 0) {
                i6 |= 1572864;
                z9 = z3;
            } else {
                z9 = z3;
                if ((i3 & 1572864) == 0) {
                    i6 |= a9wpCYS.pCMOplmOO(z9) ? 1048576 : 524288;
                }
            }
            UI_i9 = i5 & Token.CATCH;
            if (UI_i9 == 0) {
                i6 |= 12582912;
                oeH2scV0n3 = oeH2scV0n;
            } else {
                oeH2scV0n3 = oeH2scV0n;
                if ((i3 & 12582912) == 0) {
                    i6 |= a9wpCYS.ADIKda(oeH2scV0n3) ? 8388608 : 4194304;
                }
            }
            i10 = i5 & 256;
            if (i10 == 0) {
                i6 |= 100663296;
                dlg4i4 = dlg4i2;
            } else {
                dlg4i4 = dlg4i2;
                if ((i3 & 100663296) == 0) {
                    i6 |= a9wpCYS.ADIKda(dlg4i4) ? 67108864 : 33554432;
                }
            }
            i11 = i5 & 512;
            if (i11 == 0) {
                i6 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                i6 |= a9wpCYS.l844Z(i2) ? 536870912 : 268435456;
            }
            i12 = i5 & 1024;
            if (i12 == 0) {
                i14 = i4 | 6;
                i13 = i12;
            } else {
                i13 = i12;
                i14 = i4 | (a9wpCYS.pCMOplmOO(Ads_z4) ? 4 : 2);
            }
            i15 = i5 & 2048;
            if (i15 == 0) {
                i14 |= 48;
                i16 = i15;
            } else if ((i4 & 48) == 0) {
                i16 = i15;
                i14 |= a9wpCYS.HFMOOd6dn(zD4P9q) ? 32 : 16;
            } else {
                i16 = i15;
            }
            int i29 = i14;
            i17 = i5 & 4096;
            if (i17 == 0) {
                i18 = i29 | 384;
            } else {
                i18 = i29 | (a9wpCYS.pCMOplmOO(z5) ? 256 : Token.CATCH);
            }
            i19 = i5 & 8192;
            if (i19 == 0) {
                i20 = i18 | 3072;
            } else {
                i20 = i18 | (a9wpCYS.pCMOplmOO(z6) ? 2048 : 1024);
            }
            DataModel_i21 = i5 & 16384;
            if (DataModel_i21 == 0) {
                i22 = i20 | 24576;
            } else {
                i22 = i20 | (a9wpCYS.ADIKda(oeH2scV0n2) ? 16384 : 8192);
            }
            i23 = i5 & 32768;
            if (i23 == 0) {
                i24 = i22 | 196608;
            } else {
                if (a9wpCYS.ADIKda(list)) {
                    i28 = 131072;
                }
                i24 = i22 | i28;
            }
            if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i24 & 74899) != 74898)) {
                a9wpCYS.VIhQS3();
                i25 = i2;
                zD4P9q2 = zD4P9q;
                z10 = z5;
                z11 = z6;
                list2 = list;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                oeH2scV0n4 = oeH2scV0n3;
                dlg4i5 = dlg4i4;
                z15 = Ads_z4;
                oeH2scV0n5 = oeH2scV0n2;
            } else {
                boolean z17 = i27 != 0 ? false : z7;
                boolean z18 = i7 != 0 ? false : z8;
                boolean z19 = Ads_i8 != 0 ? false : z9;
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (UI_i9 != 0) {
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == ss1Var) {
                        NypfFTf = new GLRender_PvFTkx0(4);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n7 = (OeH2scV0n) NypfFTf;
                    i26 = i11;
                    oeH2scV0n6 = oeH2scV0n7;
                } else {
                    i26 = i11;
                    oeH2scV0n6 = oeH2scV0n3;
                }
                if (i10 != 0) {
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == ss1Var) {
                        NypfFTf2 = new Graphics_Owk69U7t(17);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    dlg4i4 = (dLG4I) NypfFTf2;
                }
                int i30 = i26 != 0 ? 0 : i2;
                boolean z20 = i13 != 0 ? false : Ads_z4;
                ZD4P9q zD4P9q3 = i16 != 0 ? null : zD4P9q;
                int i31 = i6;
                boolean z21 = i17 != 0 ? false : z5;
                boolean z22 = i19 != 0 ? false : z6;
                final int i32 = i30;
                OeH2scV0n oeH2scV0n8 = DataModel_i21 != 0 ? null : oeH2scV0n2;
                if (i23 != 0) {
                    boolean z23 = z20;
                    list3 = iSrlW8ZYG.ADIKda;
                    z16 = z23;
                } else {
                    z16 = z20;
                    list3 = list;
                }
                final boolean z24 = z16;
                final dLG4I dlg4i6 = dlg4i3;
                final ZD4P9q zD4P9q4 = zD4P9q3;
                final yLL1s yll1s3 = yll1s2;
                final dLG4I dlg4i7 = dlg4i4;
                PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-230069446, new GDlMcAC() { // from class: HhyJ3
                    @Override // defpackage.GDlMcAC
                    public final Object whjgU(Object obj, Object obj2, Object obj3) {
                        PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                        int intValue = ((Integer) obj3).intValue();
                        ((deoSURiQh) obj).getClass();
                        if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                            yLL1s yll1s4 = yll1s3;
                            ZD4P9q zD4P9q5 = zD4P9q4;
                            if (zD4P9q5 == null) {
                                zD4P9q5 = UI_s6jImW7A.ETXmI(yll1s4);
                            }
                            EffectDef_sZJ9jWcP.f6rOkeW(i, dlg4i6, yll1s4, zD4P9q5, dlg4i7, i32, z24, 0L, K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), a9wpCYS2, 100663296, Token.CATCH);
                        } else {
                            a9wpCYS2.VIhQS3();
                        }
                        return RHta768t.f6rOkeW;
                    }
                }, a9wpCYS);
                int i33 = i31 >> 9;
                int i34 = (i31 & 14) | (i33 & Token.DOT) | (i33 & 896) | (i33 & 7168) | (i33 & 57344);
                int i35 = i24 << 9;
                ADIKda(str, z17, z18, z19, oeH2scV0n6, z21, z22, oeH2scV0n8, list3, false, false, ABtCvv, a9wpCYS, i34 | (458752 & i35) | (3670016 & i35) | (29360128 & i35) | (i35 & 234881024), 48, 1536);
                z10 = z21;
                z11 = z22;
                oeH2scV0n5 = oeH2scV0n8;
                dlg4i5 = dlg4i7;
                z15 = z24;
                zD4P9q2 = zD4P9q4;
                i25 = i32;
                z12 = z17;
                z13 = z18;
                z14 = z19;
                list2 = list3;
                oeH2scV0n4 = oeH2scV0n6;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: LkAsZi
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1);
                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4);
                        PoseTrack_uQ1bq0.ul9uLJUM(str, i, dlg4i, yll1s, z12, z13, z14, oeH2scV0n4, dlg4i5, i25, z15, zD4P9q2, z10, z11, oeH2scV0n5, list2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i5);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        z7 = Ads_z;
        i7 = i5 & 32;
        int i282 = Parser.ARGC_LIMIT;
        if (i7 == 0) {
        }
        Ads_i8 = i5 & 64;
        if (Ads_i8 == 0) {
        }
        UI_i9 = i5 & Token.CATCH;
        if (UI_i9 == 0) {
        }
        i10 = i5 & 256;
        if (i10 == 0) {
        }
        i11 = i5 & 512;
        if (i11 == 0) {
        }
        i12 = i5 & 1024;
        if (i12 == 0) {
        }
        i15 = i5 & 2048;
        if (i15 == 0) {
        }
        int i292 = i14;
        i17 = i5 & 4096;
        if (i17 == 0) {
        }
        i19 = i5 & 8192;
        if (i19 == 0) {
        }
        DataModel_i21 = i5 & 16384;
        if (DataModel_i21 == 0) {
        }
        i23 = i5 & 32768;
        if (i23 == 0) {
        }
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i24 & 74899) != 74898)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void whjgU(String str, final String str2, final OeH2scV0n oeH2scV0n, final long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(1064163736);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            ADIKda(str, false, false, false, oeH2scV0n, false, false, null, null, false, false, EffectDef_ahYTF0COw.ABtCvv(-1244642499, new GDlMcAC() { // from class: KgtlT
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((deoSURiQh) obj).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.O6GpiiET(K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f), TimelineKeyframeEngine.ezDzCv6, 180.0f, 1), XcKdE5p6S.wZgCypW, kw71SC.whjgU(6.0f));
                        OeH2scV0n oeH2scV0n2 = OeH2scV0n.this;
                        boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                        Object NypfFTf = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                            NypfFTf = new GLRender_yfKa3Cq9(5, oeH2scV0n2);
                            a9wpCYS2.IlzY9q(NypfFTf);
                        }
                        xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 10);
                        wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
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
                        PoseTrack_SOH0xex.whjgU(str2, new LayoutWeightElement(1.0f, false), j, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS2, 1597440, 28032, 233384);
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_r20.rDKpR1(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, (i2 & 14) | 12783024 | ((i2 << 6) & 57344), 54, 832);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ImrV1Fo(str, str2, oeH2scV0n, j, i);
        }
    }
}
