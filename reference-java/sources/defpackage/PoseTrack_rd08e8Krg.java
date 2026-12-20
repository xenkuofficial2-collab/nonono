package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_rd08e8Krg {
    public static final long f6rOkeW;
    public static final List whjgU;

    static {
        int i = FLGa5.LyrUgTu;
        f6rOkeW = FLGa5.l844Z;
        whjgU = oq9Xze3p.w1oFEcp8(new LHPC59I("square", "Rect"), new LHPC59I("rounded_rect", "Round"), new LHPC59I("circle", "Circle"), new LHPC59I("triangle", "Triangle"), new LHPC59I("diamond", "Diamond"), new LHPC59I("star", "Star 5"), new LHPC59I("star4", "Star 4"), new LHPC59I("star6", "Star 6"), new LHPC59I("burst", "Burst"), new LHPC59I("pentagon", "Penta"), new LHPC59I("hexagon", "Hexagon"), new LHPC59I("octagon", "Octagon"), new LHPC59I("gear", "Gear"), new LHPC59I("flower", "Flower"), new LHPC59I("seal", "Seal"), new LHPC59I("blob", "Blob"), new LHPC59I("heart", "Heart"), new LHPC59I("bolt", "Bolt"), new LHPC59I("bubble", "Bubble"), new LHPC59I("wave", "Wave"), new LHPC59I("pie", "Pie"), new LHPC59I("arc", "Arc"), new LHPC59I("arrow", "Arrow"), new LHPC59I("cross", "Cross"), new LHPC59I("ring", "Ring"), new LHPC59I("trapezoid", "Trapez"), new LHPC59I("parallelogram", "Para"), new LHPC59I("line", "Line"));
    }

    public static final void HFMOOd6dn(GH189hEdB gH189hEdB, String str, long j) {
        x6BCUG VIhQS3 = Graphics_k91.VIhQS3(str);
        UgSSdblux(gH189hEdB, new dqe5KkZ(VIhQS3.ezDzCv6, Timeline_an1.nRQYckxJL(VIhQS3.whjgU) & 4294967295L, VIhQS3.pCMOplmOO, VIhQS3.ADIKda, VIhQS3.UgSSdblux, VIhQS3.ul9uLJUM, VIhQS3.l844Z, VIhQS3.HFMOOd6dn, 6156), j, f6rOkeW);
    }

    public static final void UgSSdblux(GH189hEdB gH189hEdB, dqe5KkZ dqe5kkz, long j, long j2) {
        float f = dqe5kkz.l844Z;
        int i = (int) (j >> 32);
        float JYycKj = gH189hEdB.JYycKj(7.0f) * 2.0f;
        float intBitsToFloat = Float.intBitsToFloat(i) - JYycKj;
        if (intBitsToFloat < 1.0f) {
            intBitsToFloat = 1.0f;
        }
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i2) - JYycKj;
        float f2 = intBitsToFloat2 >= 1.0f ? intBitsToFloat2 : 1.0f;
        float f3 = dqe5kkz.UgSSdblux;
        float min = Math.min(intBitsToFloat / f, f2 / f3);
        float f4 = f * min;
        float f5 = f3 * min;
        float intBitsToFloat3 = (Float.intBitsToFloat(i) - f4) / 2.0f;
        float intBitsToFloat4 = (Float.intBitsToFloat(i2) - f5) / 2.0f;
        if (dqe5kkz.f6rOkeW == yToyNaXI.LINE) {
            GH189hEdB.rGxYDgGQl(gH189hEdB, j2, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i2) / 2.0f) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3 + f4) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i2) / 2.0f) & 4294967295L), gH189hEdB.JYycKj(3.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            return;
        }
        OEaAD ul9uLJUM = EffectDef_s4NUsDJA4.ul9uLJUM(dqe5kkz, f4, f5);
        if (ul9uLJUM == null) {
            return;
        }
        ((UI_UCRH6ME) gH189hEdB.krCyMP().AAWjF6fH).wG8XtF(intBitsToFloat3, intBitsToFloat4);
        try {
            GH189hEdB.vw9q9qHLp(gH189hEdB, ul9uLJUM, j2, TimelineKeyframeEngine.ezDzCv6, null, 60);
        } finally {
            ((UI_UCRH6ME) gH189hEdB.krCyMP().AAWjF6fH).wG8XtF(-intBitsToFloat3, -intBitsToFloat4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ezDzCv6(String str, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dlg4i.getClass();
        a9wpCYS.tGbU5au(622828895);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | 384;
        boolean Ads_z = true;
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            float f = 1.0f;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            a9wpCYS.rinpGNjq6(-93183163);
            char c = 5;
            ArrayList krCyMP = BVWVeKmIb.krCyMP(whjgU, 5);
            int size = krCyMP.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                List list = (List) krCyMP.get(i4);
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, f);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, i3);
                Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                char c2 = c;
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n2);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi2);
                }
                Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH2, aeKBw8qF.ul9uLJUM, -1524063557, list);
                while (qLct9R1Ik.hasNext()) {
                    LHPC59I lhpc59i = (LHPC59I) qLct9R1Ik.next();
                    if (f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, Ads_z);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, layoutWeightElement);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(oeH2scV0n3);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH3);
                    ArrayList arrayList = krCyMP;
                    String str2 = lhpc59i.whjgU;
                    boolean HFMOOd6dn = ((i2 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(lhpc59i);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    Object obj = FIgRr.f6rOkeW;
                    if (HFMOOd6dn || NypfFTf == obj) {
                        NypfFTf = new Yes2mo(dlg4i, lhpc59i, 0);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf;
                    boolean equals = lhpc59i.f6rOkeW.equals(str);
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(lhpc59i);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf2 == obj) {
                        NypfFTf2 = new JbZ5MYnp(lhpc59i, 0);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    whjgU(str2, oeH2scV0n4, equals, (HZG6iE9) NypfFTf2, a9wpCYS, 0, 0);
                    a9wpCYS.VqSO4Lt(true);
                    Ads_z = true;
                    krCyMP = arrayList;
                    size = size;
                    list = list;
                    f = 1.0f;
                }
                ArrayList arrayList2 = krCyMP;
                int i6 = size;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.rinpGNjq6(-1524047667);
                int size2 = 5 - list.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                }
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                ag92vGOx1 = ag92vGOx12;
                krCyMP = arrayList2;
                i3 = 0;
                c = c2;
                size = i6;
                f = 1.0f;
                Ads_z = true;
                i4 = i5;
            }
            xxxbs8 = ag92vGOx1;
            a9wpCYS.VqSO4Lt(i3);
            a9wpCYS.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS.VIhQS3();
        }
        xxxBs8 xxxbs82 = xxxbs8;
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new envckJ(str, dlg4i, xxxbs82, i, 6);
        }
    }

    public static final void f6rOkeW(dqe5KkZ dqe5kkz, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-748239332);
        int i2 = (a9wpCYS.ADIKda(dqe5kkz) ? 4 : 2) | i | (a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            boolean ADIKda = a9wpCYS.ADIKda(dqe5kkz) | ((i2 & 896) == 256);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new wBMUm(dqe5kkz, j, 10);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LbIVx0P(dqe5kkz, xxxbs8, j, i, 3);
        }
    }

    public static final xxxBs8 l844Z(xxxBs8 xxxbs8, WBOC9 wboc9, boolean Ads_z, OeH2scV0n oeH2scV0n) {
        xxxbs8.getClass();
        wboc9.getClass();
        oeH2scV0n.getClass();
        xxxBs8 ul9uLJUM = MediaCodec_X5PRUel.ul9uLJUM(xxxbs8, new lOju6(wboc9, 1));
        xxxBs8 xxxbs82 = Ag92vGOx1.f6rOkeW;
        if (Ads_z) {
            xxxbs82 = PoseTrack_xSvDYbMr.f6rOkeW(xxxbs82, wboc9, new PoseTrack_GHWJe(wboc9, 3, oeH2scV0n));
        }
        return ul9uLJUM.l844Z(xxxbs82);
    }

    public static final xxxBs8 pCMOplmOO(xxxBs8 xxxbs8, WBOC9 wboc9) {
        xxxbs8.getClass();
        return MediaCodec_X5PRUel.ul9uLJUM(xxxbs8, new lOju6(wboc9, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0069  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(OeH2scV0n oeH2scV0n, dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, boolean z2, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z3;
        boolean Ads_z4;
        d1j8kzvbl v1apS;
        KJ6awnFR5 kJ6awnFR5;
        ?? r10;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-402917554);
        int i3 = (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16) | i;
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z3 = z2;
            i3 |= a9wpCYS2.pCMOplmOO(z3) ? 16384 : 8192;
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                a9wpCYS2.VIhQS3();
                Ads_z4 = z3;
            } else {
                boolean z5 = i4 != 0 ? true : z3;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(Ads_z ? androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(xxxbs8, 1.0f), XcKdE5p6S.QVd7WzeM, tkgrjv) : EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(xxxbs8, 1.0f), kw71SC.whjgU(16.0f)), XcKdE5p6S.K9OlLG, tkgrjv), 1.0f, XcKdE5p6S.rj2oTU, kw71SC.whjgU(16.0f)), TimelineKeyframeEngine.ezDzCv6, 12.0f, 1);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 UgSSdblux = Ads_z ? K1RHrz.ezDzCv6 : K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    kJ6awnFR5 = kJ6awnFR52;
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    kJ6awnFR5 = kJ6awnFR52;
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 16.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
                int i5 = i3;
                PoseTrack_SOH0xex.whjgU(clntcv2m.nEZWLFa(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                if (z5) {
                    a9wpCYS.rinpGNjq6(1088087099);
                    EffectDef_ts0.ADIKda(oeH2scV0n, K1RHrz.wZgCypW(ag92vGOx1, 24.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1520362727, new PoseTrack_Kdu3iXl5e(26, clntcv2m), a9wpCYS), a9wpCYS, 1572918, 60);
                    r10 = 0;
                } else {
                    r10 = 0;
                    a9wpCYS.rinpGNjq6(-635398412);
                }
                a9wpCYS.VqSO4Lt(r10);
                a9wpCYS.VqSO4Lt(true);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
                int i6 = 3;
                PoseTrack_PGGFC5a1 f6rOkeW4 = bX7eL.f6rOkeW(r10, 3, a9wpCYS);
                Object obj = FIgRr.f6rOkeW;
                if (Ads_z) {
                    a9wpCYS.rinpGNjq6(-1323404054);
                    q6GMn8ll q6gmn8ll = new q6GMn8ll(64.0f);
                    Avma1e ezDzCv6 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.ezDzCv6(12.0f, 12.0f, 32.0f, 2);
                    xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i6, (byte) 0));
                    xxxBs8 l844Z = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f).l844Z(new LayoutWeightElement(1.0f, true));
                    boolean z6 = (i5 & Token.DOT) == 32;
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (z6 || NypfFTf == obj) {
                        NypfFTf = new iQi7puyI(dlg4i, 23);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_IbZHUkiv.AAWjF6fH(q6gmn8ll, l844Z, null, ezDzCv6, xckivj, null, null, false, null, (dLG4I) NypfFTf, a9wpCYS, 199680, 980);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(-1322566093);
                    xxxBs8 udFZ2CUi = EffectDef_yk.udFZ2CUi(ag92vGOx1, f6rOkeW4);
                    Avma1e f6rOkeW5 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.f6rOkeW(12.0f, 2);
                    xCKivj xckivj2 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i6, (byte) 0));
                    boolean z7 = (i5 & Token.DOT) == 32;
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (z7 || NypfFTf2 == obj) {
                        NypfFTf2 = new iQi7puyI(dlg4i, 24);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    EffectDef_gFtJR2g0.ETXmI(udFZ2CUi, f6rOkeW4, f6rOkeW5, xckivj2, null, null, false, null, (dLG4I) NypfFTf2, a9wpCYS, 24960, 488);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                }
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 4.0f));
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(true);
                Ads_z4 = z5;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new PoseTrack_o95rx(oeH2scV0n, dlg4i, xxxbs8, Ads_z, Ads_z4, i, i2);
                return;
            }
            return;
        }
        z3 = z2;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void whjgU(String str, OeH2scV0n oeH2scV0n, boolean Ads_z, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        oeH2scV0n.getClass();
        hZG6iE9.getClass();
        a9wpCYS.tGbU5au(-1837968299);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i3 = i4 | (a9wpCYS.pCMOplmOO(z2) ? 256 : Token.CATCH);
        }
        int i6 = i3 | (a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 1171) != 1170)) {
            boolean Ads_z4 = i5 != 0 ? false : z2;
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.kYyJL6z;
            tjvwl whjgU2 = kw71SC.whjgU(12.0f);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(ag92vGOx1, whjgU2);
            boolean z5 = (i6 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z5 || NypfFTf == ss1Var) {
                NypfFTf = new e1Xlh(0, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z, false, null, null, (OeH2scV0n) NypfFTf, 15), 4.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(ag92vGOx1, 48.0f), XcKdE5p6S.rj2oTU, kw71SC.whjgU(8.0f)), Ads_z4 ? 2.0f : TimelineKeyframeEngine.ezDzCv6, Ads_z4 ? XcKdE5p6S.LjzdkTaiR : FLGa5.ETXmI, kw71SC.whjgU(8.0f));
            boolean z6 = (i6 & 7168) == 2048;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new yw3oPFkX(3, hZG6iE9);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wUzRf.f6rOkeW(K9OlLG, (dLG4I) NypfFTf2, a9wpCYS, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 4.0f));
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z4 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.jFnKp, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i6 & 14) | 1597440, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
            z3 = Ads_z4;
        } else {
            a9wpCYS.VIhQS3();
            z3 = z2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Ykk1ObBLQ(str, oeH2scV0n, z3, hZG6iE9, i, i2);
        }
    }
}
