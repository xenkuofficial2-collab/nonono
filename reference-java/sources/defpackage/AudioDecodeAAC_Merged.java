package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class AudioDecodeAAC_Merged {
    public static final MLInfer_p40 ADIKda;
    public static PKZt48 ETXmI;
    public static PKZt48 LyrUgTu;
    public static PKZt48 QVd7WzeM;
    public static final PoseTrack_I5TUgJER whjgU;
    public static PKZt48 yzolvGg;
    public static final HOlzja5 f6rOkeW = new HOlzja5();
    public static final h7SNN ezDzCv6 = h7SNN.u7AVZt5;
    public static final float ul9uLJUM = 3.0f;
    public static final DH5Fzgk l844Z = DH5Fzgk.QVd7WzeM;
    public static final G47j96X UgSSdblux = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, 10.0f);
    public static final int[] HFMOOd6dn = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] pCMOplmOO = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final ak0 AAWjF6fH = new ak0(18);

    static {
        int i = 12;
        whjgU = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(i), false, 1547919108);
        ADIKda = new MLInfer_p40(i);
    }

    public static int A05T2PMh(tg0 tg0Var) {
        int pCMOplmOO2 = tg0Var.pCMOplmOO(4);
        if (pCMOplmOO2 == 15) {
            if (tg0Var.whjgU() >= 24) {
                return tg0Var.pCMOplmOO(24);
            }
            throw y.f6rOkeW(null, "AAC header insufficient data");
        }
        if (pCMOplmOO2 < 13) {
            return HFMOOd6dn[pCMOplmOO2];
        }
        throw y.f6rOkeW(null, "AAC header wrong Sampling Frequency Index");
    }

    public static final void AAWjF6fH(String str, String str2, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-407318765);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), false, null, null, oeH2scV0n, 15), 24.0f, 12.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, layoutWeightElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597440, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            if (str2 != null) {
                a9wpCYS2.rinpGNjq6(1082982924);
                PoseTrack_SOH0xex.whjgU(str2, null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                a9wpCYS2 = a9wpCYS;
            } else {
                a9wpCYS2.rinpGNjq6(1078721013);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(273416286);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
                PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), XcKdE5p6S.LjzdkTaiR, a9wpCYS2, 3504, 0);
            } else {
                a9wpCYS2.rinpGNjq6(269012395);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vLDbb7rza(str, str2, Ads_z, oeH2scV0n, i, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d4, code lost:
    
        if (r12 != 3) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SPynTFN ABtCvv(tg0 tg0Var, boolean Ads_z) {
        int i;
        int pCMOplmOO2 = tg0Var.pCMOplmOO(5);
        if (pCMOplmOO2 == 31) {
            pCMOplmOO2 = tg0Var.pCMOplmOO(6) + 32;
        }
        int A05T2PMh = A05T2PMh(tg0Var);
        int pCMOplmOO3 = tg0Var.pCMOplmOO(4);
        String wZgCypW = H6OWkXZ5h.wZgCypW("mp4a.40.", pCMOplmOO2, new StringBuilder(String.valueOf(pCMOplmOO2).length() + 8));
        if (pCMOplmOO2 == 5 || pCMOplmOO2 == 29) {
            A05T2PMh = A05T2PMh(tg0Var);
            int pCMOplmOO4 = tg0Var.pCMOplmOO(5);
            if (pCMOplmOO4 == 31) {
                pCMOplmOO4 = tg0Var.pCMOplmOO(6) + 32;
            }
            pCMOplmOO2 = pCMOplmOO4;
            if (pCMOplmOO2 == 22) {
                pCMOplmOO3 = tg0Var.pCMOplmOO(4);
            }
        }
        if (Ads_z) {
            int i2 = 3;
            if (pCMOplmOO2 != 1 && pCMOplmOO2 != 2 && pCMOplmOO2 != 3 && pCMOplmOO2 != 4 && pCMOplmOO2 != 6 && pCMOplmOO2 != 7 && pCMOplmOO2 != 17) {
                switch (pCMOplmOO2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO2).length() + 31);
                        sb.append("Unsupported audio object type: ");
                        sb.append(pCMOplmOO2);
                        throw y.whjgU(sb.toString());
                }
            }
            if (tg0Var.HFMOOd6dn()) {
                EffectDef_ZbzY8.EdgpIq("Unexpected frameLengthFlag = 1");
            }
            if (tg0Var.HFMOOd6dn()) {
                tg0Var.UgSSdblux(14);
            }
            boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
            if (pCMOplmOO3 == 0) {
                Analytics_xd5R7wH.whjgU();
                return null;
            }
            if (pCMOplmOO2 != 6) {
                if (pCMOplmOO2 == 20) {
                    pCMOplmOO2 = 20;
                }
                if (HFMOOd6dn2) {
                    if (pCMOplmOO2 == 22) {
                        tg0Var.UgSSdblux(16);
                        i = 22;
                    } else {
                        i = pCMOplmOO2;
                    }
                    if (i == 17 || i == 19 || i == 20 || i == 23) {
                        tg0Var.UgSSdblux(3);
                    }
                    tg0Var.UgSSdblux(1);
                }
                switch (pCMOplmOO2) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int pCMOplmOO5 = tg0Var.pCMOplmOO(2);
                        if (pCMOplmOO5 == 2) {
                            i2 = pCMOplmOO5;
                        }
                        StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(i2, 22));
                        sb2.append("Unsupported epConfig: ");
                        sb2.append(i2);
                        throw y.whjgU(sb2.toString());
                }
            }
            tg0Var.UgSSdblux(3);
            if (HFMOOd6dn2) {
            }
            switch (pCMOplmOO2) {
            }
        }
        int i3 = pCMOplmOO[pCMOplmOO3];
        if (i3 == -1) {
            throw y.f6rOkeW(null, null);
        }
        SPynTFN sPynTFN = new SPynTFN();
        sPynTFN.whjgU = A05T2PMh;
        sPynTFN.ezDzCv6 = i3;
        sPynTFN.f6rOkeW = wZgCypW;
        return sPynTFN;
    }

    public static final void ADIKda(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        OeH2scV0n oeH2scV0n2;
        PoseTrack_A9wpCYS a9wpCYS2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-164060772);
        int i2 = 1;
        if (a9wpCYS.EdgpIq(i & 1, (i & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            gmZTl04 gmztl04 = (gmZTl04) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.ezDzCv6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                BHyKwVlF6.QVd7WzeM.getClass();
                NypfFTf = HSF4q.f6rOkeW();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(gmztl04);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                NypfFTf2 = new Graphics_LOUczobE(gmztl04, 27, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1183594765, new PoseTrack_GP0C9LT(clntcv2m, bHyKwVlF6, gmztl04, (dLG4I) NypfFTf2, 0), a9wpCYS);
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n2, null, ABtCvv, a9wpCYS2, 390, 2);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new N21sYh(oeH2scV0n2, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List BeCsUfuE(List list, dLG4I dlg4i, boolean Ads_z) {
        WEjjVK wEjjVK;
        VlqFMIt whjgU2;
        HashMap hashMap = new HashMap();
        int i = 10;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it.next();
            List<VlqFMIt> list2 = tIe1hOChq.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, i));
            boolean z3 = false;
            for (VlqFMIt vlqFMIt : list2) {
                kyNQXH7st kynqxh7st = vlqFMIt.HFMOOd6dn;
                WEjjVK wEjjVK2 = null;
                if (kynqxh7st != null) {
                    String str = kynqxh7st.f6rOkeW;
                    Object obj = hashMap.get(str);
                    if (obj == null) {
                        WEjjVK wEjjVK3 = (WEjjVK) dlg4i.invoke(str);
                        hashMap.put(str, wEjjVK3);
                        obj = wEjjVK3;
                    }
                    WEjjVK wEjjVK4 = (WEjjVK) obj;
                    if (wEjjVK4 != null) {
                        wEjjVK = kynqxh7st.whjgU.l844Z(wEjjVK4);
                        if (Ads_z) {
                            wEjjVK2 = wEjjVK;
                        } else if (wEjjVK != null) {
                            wEjjVK2 = wEjjVK.f6rOkeW();
                        }
                        whjgU2 = wEjjVK2 == null ? wEjjVK2.whjgU(vlqFMIt) : vlqFMIt;
                        if (whjgU2.equals(vlqFMIt)) {
                            z3 = true;
                        }
                        arrayList2.add(whjgU2);
                    }
                }
                wEjjVK = null;
                if (Ads_z) {
                }
                if (wEjjVK2 == null) {
                }
                if (whjgU2.equals(vlqFMIt)) {
                }
                arrayList2.add(whjgU2);
            }
            if (z3) {
                tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2);
                z2 = true;
            }
            arrayList.add(tIe1hOChq);
            i = 10;
        }
        return z2 ? arrayList : list;
    }

    public static final String DeqBrqJkz(pBzAaf7u pbzaaf7u, clnTCv2M clntcv2m) {
        clntcv2m.getClass();
        int ordinal = pbzaaf7u.ordinal();
        if (ordinal == 0) {
            return clntcv2m.nK3JlSVix();
        }
        if (ordinal == 1) {
            return clntcv2m.RAhG6CWS4();
        }
        if (ordinal == 2) {
            return clntcv2m.gewAgjjDL();
        }
        if (ordinal == 3) {
            return clntcv2m.dvLRIWfK8();
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final void ETXmI(UI_k8uVWV89Z k8uvwv89z, MKA2OqNGg mKA2OqNGg) {
        long w1oFEcp8 = ((EK2o2) mKA2OqNGg.HyZdy.ETXmI).w1oFEcp8(0L);
        int round = Math.round(Float.intBitsToFloat((int) (w1oFEcp8 >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)));
        k8uvwv89z.layout(round, round2, k8uvwv89z.getMeasuredWidth() + round, k8uvwv89z.getMeasuredHeight() + round2);
    }

    public static final ArrayList EdgpIq(CG2OL92Z7 cg2ol92z7, List list) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            List list2 = tIe1hOChq.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            int i3 = 0;
            for (Object obj2 : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                VlqFMIt vlqFMIt = (VlqFMIt) obj2;
                DataModel_yluye yluyeVar = new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i3));
                if (cg2ol92z7.containsKey(yluyeVar)) {
                    WEjjVK wEjjVK = (WEjjVK) cg2ol92z7.get(yluyeVar);
                    if (wEjjVK != null) {
                        vlqFMIt = wEjjVK.whjgU(vlqFMIt);
                    }
                    vlqFMIt = VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 63);
                }
                arrayList2.add(vlqFMIt);
                i3 = i4;
            }
            arrayList.add(TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2));
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(Zmx3Uz2p zmx3Uz2p, xxxBs8 xxxbs8, long j, long j2, ZSYDwg6 zSYDwg6, lCFmWy0v lcfmwy0v, long j3, int i, k9aSAXlAz k9asaxlaz, float f, PoseTrack_A9wpCYS a9wpCYS, int i2, int i3) {
        int i4;
        xxxBs8 xxxbs82;
        long j4;
        int i5;
        ZSYDwg6 zSYDwg62;
        int i6;
        lCFmWy0v lcfmwy0v2;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        long j5;
        k9aSAXlAz k9asaxlaz2;
        xxxBs8 xxxbs83;
        ZSYDwg6 zSYDwg63;
        lCFmWy0v lcfmwy0v3;
        int i11;
        float f2;
        d1j8kzvbl v1apS;
        int i12;
        k9aSAXlAz k9asaxlaz3;
        float f3;
        lCFmWy0v lcfmwy0v4;
        int i13;
        k9aSAXlAz k9asaxlaz4;
        ZSYDwg6 zSYDwg64;
        long j6;
        xxxBs8 xxxbs84;
        long j7;
        int i14;
        int i15;
        a9wpCYS.tGbU5au(987477395);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS.HFMOOd6dn(zmx3Uz2p) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i16 = i3 & 2;
        if (i16 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            xxxbs82 = xxxbs8;
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            if ((i2 & 384) == 0) {
                i4 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
            }
            if ((i2 & 3072) != 0) {
                j4 = j2;
                i4 |= a9wpCYS.UgSSdblux(j4) ? 2048 : 1024;
            } else {
                j4 = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                zSYDwg62 = zSYDwg6;
                i4 |= a9wpCYS.HFMOOd6dn(zSYDwg62) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else if ((196608 & i2) == 0) {
                    lcfmwy0v2 = lcfmwy0v;
                    i4 |= a9wpCYS.HFMOOd6dn(lcfmwy0v2) ? 131072 : Parser.ARGC_LIMIT;
                    i7 = i3 & 64;
                    if (i7 == 0) {
                        Ads_i8 = i4 | 1572864;
                    } else {
                        Ads_i8 = i4;
                        if ((i2 & 1572864) == 0) {
                            Ads_i8 |= a9wpCYS.UgSSdblux(j3) ? 1048576 : 524288;
                        }
                    }
                    if ((i2 & 12582912) == 0) {
                        if ((i3 & Token.CATCH) == 0 && a9wpCYS.l844Z(i)) {
                            i15 = 8388608;
                            Ads_i8 |= i15;
                        }
                        i15 = 4194304;
                        Ads_i8 |= i15;
                    }
                    if ((i2 & 100663296) == 0) {
                        if ((i3 & 256) == 0 && a9wpCYS.HFMOOd6dn(k9asaxlaz)) {
                            i14 = 67108864;
                            Ads_i8 |= i14;
                        }
                        i14 = 33554432;
                        Ads_i8 |= i14;
                    }
                    UI_i9 = i3 & 512;
                    if (UI_i9 == 0) {
                        Ads_i8 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        i10 = UI_i9;
                        Ads_i8 |= a9wpCYS.ul9uLJUM(f) ? 536870912 : 268435456;
                        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 306783379) != 306783378)) {
                            a9wpCYS.nRQYckxJL();
                            if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                                xxxBs8 xxxbs85 = i16 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                                if (i5 != 0) {
                                    zSYDwg62 = null;
                                }
                                lCFmWy0v lcfmwy0v5 = i6 == 0 ? lcfmwy0v2 : null;
                                long j8 = i7 != 0 ? zqRE0.ezDzCv6 : j3;
                                if ((i3 & Token.CATCH) != 0) {
                                    Ads_i8 &= -29360129;
                                    i12 = Integer.MIN_VALUE;
                                } else {
                                    i12 = i;
                                }
                                if ((i3 & 256) != 0) {
                                    k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(PoseTrack_SOH0xex.f6rOkeW);
                                    Ads_i8 = (-234881025) & Ads_i8;
                                } else {
                                    k9asaxlaz3 = k9asaxlaz;
                                }
                                f3 = i10 != 0 ? 0.75f : f;
                                lcfmwy0v4 = lcfmwy0v5;
                                i13 = i12;
                                k9asaxlaz4 = k9asaxlaz3;
                                zSYDwg64 = zSYDwg62;
                                j6 = j8;
                                xxxbs84 = xxxbs85;
                            } else {
                                a9wpCYS.VIhQS3();
                                if ((i3 & Token.CATCH) != 0) {
                                    Ads_i8 &= -29360129;
                                }
                                if ((i3 & 256) != 0) {
                                    Ads_i8 &= -234881025;
                                }
                                j6 = j3;
                                i13 = i;
                                k9asaxlaz4 = k9asaxlaz;
                                f3 = f;
                                xxxbs84 = xxxbs82;
                                zSYDwg64 = zSYDwg62;
                                lcfmwy0v4 = lcfmwy0v2;
                            }
                            a9wpCYS.qLct9R1Ik();
                            a9wpCYS.rinpGNjq6(-221980490);
                            if (j != 16) {
                                j7 = j;
                            } else {
                                a9wpCYS.rinpGNjq6(-221979717);
                                long ezDzCv62 = k9asaxlaz4.ezDzCv6();
                                if (ezDzCv62 == 16) {
                                    ezDzCv62 = ((FLGa5) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                                }
                                a9wpCYS.VqSO4Lt(false);
                                j7 = ezDzCv62;
                            }
                            a9wpCYS.VqSO4Lt(false);
                            k9aSAXlAz UgSSdblux2 = k9aSAXlAz.UgSSdblux(k9asaxlaz4, ThemeColorManager.resolveDarkAccentForegroundComposeColor(j7), j4, zSYDwg64, null, lcfmwy0v4, j6, i13, 0L, 16744280);
                            k9aSAXlAz k9asaxlaz5 = k9asaxlaz4;
                            long j9 = UgSSdblux2.f6rOkeW.whjgU;
                            if ((1095216660480L & j9) == 0) {
                                j9 = EffectDef_swMCD5Wa.kYyJL6z(14);
                            }
                            EffectDef_IbZHUkiv.f6rOkeW(zmx3Uz2p, xxxbs84, UgSSdblux2, null, 2, false, 1, 0, null, new kfyfeIs(EffectDef_swMCD5Wa.efpUr(4294967296L, ModelVideoImportPipeline.JYycKj((zqRE0.ezDzCv6(j9) * f3) * 4.0f) / 4.0f), j9, EffectDef_swMCD5Wa.LjzdkTaiR(0.25d)), a9wpCYS, (Ads_i8 & 14) | 1597440 | (Ads_i8 & Token.DOT), 0, 936);
                            k9asaxlaz2 = k9asaxlaz5;
                            f2 = f3;
                            xxxbs83 = xxxbs84;
                            zSYDwg63 = zSYDwg64;
                            lcfmwy0v3 = lcfmwy0v4;
                            j5 = j6;
                            i11 = i13;
                        } else {
                            a9wpCYS.VIhQS3();
                            j5 = j3;
                            k9asaxlaz2 = k9asaxlaz;
                            xxxbs83 = xxxbs82;
                            zSYDwg63 = zSYDwg62;
                            lcfmwy0v3 = lcfmwy0v2;
                            i11 = i;
                            f2 = f;
                        }
                        v1apS = a9wpCYS.v1apS();
                        if (v1apS != null) {
                            v1apS.ul9uLJUM = new kcf1u(zmx3Uz2p, xxxbs83, j, j2, zSYDwg63, lcfmwy0v3, j5, i11, k9asaxlaz2, f2, i2, i3, 1);
                            return;
                        }
                        return;
                    }
                    i10 = UI_i9;
                    if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 306783379) != 306783378)) {
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS != null) {
                    }
                }
                lcfmwy0v2 = lcfmwy0v;
                i7 = i3 & 64;
                if (i7 == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                UI_i9 = i3 & 512;
                if (UI_i9 == 0) {
                }
                i10 = UI_i9;
                if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 306783379) != 306783378)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                }
            }
            zSYDwg62 = zSYDwg6;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            lcfmwy0v2 = lcfmwy0v;
            i7 = i3 & 64;
            if (i7 == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            UI_i9 = i3 & 512;
            if (UI_i9 == 0) {
            }
            i10 = UI_i9;
            if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 306783379) != 306783378)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        xxxbs82 = xxxbs8;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        zSYDwg62 = zSYDwg6;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        lcfmwy0v2 = lcfmwy0v;
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        UI_i9 = i3 & 512;
        if (UI_i9 == 0) {
        }
        i10 = UI_i9;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 306783379) != 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static void HyZdy(float[] fArr, int i, float[] fArr2, int i2, float[] fArr3, int i3) {
        fArr.getClass();
        fArr2.getClass();
        fArr3.getClass();
        for (int i4 = 0; i4 < 4; i4++) {
            for (int i5 = 0; i5 < 4; i5++) {
                double d = 0.0d;
                for (int i6 = 0; i6 < 4; i6++) {
                    d += fArr[H6OWkXZ5h.l844Z(i6, 4, i, i5)] * fArr2[H6OWkXZ5h.l844Z(i4, 4, i2, i6)];
                }
                fArr3[H6OWkXZ5h.l844Z(i4, 4, i3, i5)] = (float) d;
            }
        }
    }

    public static final int IexGxNR(float f, int i, int i2) {
        return i + ((int) Math.round((i2 - i) * f));
    }

    public static final boolean JDp16(fREUByvd freubyvd) {
        S5IhT ul9uLJUM2 = freubyvd.ul9uLJUM();
        J0ipPBO j0ipPBO = freubyvd.ul9uLJUM.ADIKda;
        return (ul9uLJUM2 != null ? ul9uLJUM2.x54gS() : false) || j0ipPBO.ezDzCv6(bY4lO.K9OlLG) || j0ipPBO.ezDzCv6(bY4lO.wZgCypW);
    }

    public static void K9OlLG(int i, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = sLWuc.UgSSdblux;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            List list = sLWuc.f6rOkeW;
            Integer HFMOOd6dn2 = sLWuc.HFMOOd6dn(((uPO8W) obj).f6rOkeW);
            if (HFMOOd6dn2 != null && HFMOOd6dn2.intValue() == i) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            uPO8W upo8w = (uPO8W) obj2;
            linkedHashMap.put(upo8w.f6rOkeW, Float.valueOf(upo8w.ezDzCv6));
        }
        linkedHashMap.put(sLWuc.ezDzCv6(i, "Type"), Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
    }

    public static final String LjzdkTaiR(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final xxxBs8 LyrUgTu(xxxBs8 xxxbs8, float f) {
        return f == 1.0f ? xxxbs8 : androidx.compose.ui.graphics.MediaCodec_X5PRUel.ezDzCv6(xxxbs8, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, null, 520187);
    }

    public static void NypfFTf(int i, int i2, float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        float f = fArr[i + 3];
        float f2 = fArr[i + 4];
        float f3 = fArr[i + 5];
        float f4 = fArr[i + 6];
        if (Math.abs(((((f * f) + (f2 * f2)) + (f3 * f3)) + (f4 * f4)) - 1.0d) >= 1.0E-4d) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        float f5 = fArr[i + 7];
        float f6 = fArr[i + 8];
        float UI_f7 = fArr[i + 9];
        float f8 = 2.0f * f2;
        float Ads_f9 = f8 * f2;
        float f10 = 2.0f * f3;
        float f11 = f10 * f3;
        fArr2[i2] = ((1.0f - Ads_f9) - f11) * f5;
        float f12 = 2.0f * f;
        float f13 = f2 * f12;
        float f14 = f10 * f4;
        fArr2[i2 + 1] = (f13 + f14) * f5;
        float f15 = f12 * f3;
        float f16 = f8 * f4;
        fArr2[i2 + 2] = (f15 - f16) * f5;
        fArr2[i2 + 3] = 0.0f;
        fArr2[i2 + 4] = (f13 - f14) * f6;
        float f17 = 1.0f - (f * f12);
        fArr2[i2 + 5] = (f17 - f11) * f6;
        float f18 = f8 * f3;
        float f19 = f12 * f4;
        fArr2[i2 + 6] = (f18 + f19) * f6;
        fArr2[i2 + 7] = 0.0f;
        fArr2[i2 + 8] = (f15 + f16) * UI_f7;
        fArr2[i2 + 9] = (f18 - f19) * UI_f7;
        fArr2[i2 + 10] = (f17 - Ads_f9) * UI_f7;
        fArr2[i2 + 11] = 0.0f;
        fArr2[i2 + 12] = fArr[i];
        fArr2[i2 + 13] = fArr[i + 1];
        fArr2[i2 + 14] = fArr[i + 2];
        fArr2[i2 + 15] = 1.0f;
    }

    public static final float Nz1TwXGk(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static Integer O6GpiiET(LinkedHashMap linkedHashMap) {
        Object obj;
        Iterator it = new yLL1s(1, 12, 1).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                obj = null;
                break;
            }
            obj = vga4y9fVar.next();
            if (w1oFEcp8(((Number) obj).intValue(), linkedHashMap) == 0) {
                break;
            }
        }
        return (Integer) obj;
    }

    public static final void QVd7WzeM(List list, HZG6iE9 hZG6iE9, List list2, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        List list3;
        dLG4I dlg4i4;
        dLG4I dlg4i5;
        xxxBs8 xxxbs82;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        String str;
        Ag92vGOx1 ag92vGOx1;
        ss1 ss1Var;
        int i3;
        int i4;
        zFgK768Tb zfgk768tb;
        PoseTrack_A9wpCYS a9wpCYS3;
        HZG6iE9 hZG6iE92;
        Object obj2;
        Object obj3;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        hZG6iE9.getClass();
        list2.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        a9wpCYS4.tGbU5au(-1492748253);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS4.ADIKda(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS4.ADIKda(hZG6iE9) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            list3 = list2;
            i2 |= a9wpCYS4.ADIKda(list3) ? 256 : Token.CATCH;
        } else {
            list3 = list2;
        }
        if ((i & 3072) == 0) {
            dlg4i4 = dlg4i;
            i2 |= a9wpCYS4.ADIKda(dlg4i4) ? 2048 : 1024;
        } else {
            dlg4i4 = dlg4i;
        }
        if ((i & 24576) == 0) {
            dlg4i5 = dlg4i2;
            i2 |= a9wpCYS4.ADIKda(dlg4i5) ? 16384 : 8192;
        } else {
            dlg4i5 = dlg4i2;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS4.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT;
        }
        int i5 = i2 | 14155776;
        byte Ads_b = 0;
        if (!a9wpCYS4.EdgpIq(i5 & 1, (i5 & 4793491) != 4793490)) {
            a9wpCYS4.VIhQS3();
            xxxbs82 = xxxbs8;
            a9wpCYS2 = a9wpCYS4;
        } else {
            if (list.isEmpty()) {
                d1j8kzvbl v1apS = a9wpCYS4.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new IvNNCZXV(list, hZG6iE9, list3, dlg4i4, dlg4i5, dlg4i3, i);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((zFgK768Tb) it.next()).f6rOkeW);
            }
            boolean HFMOOd6dn2 = a9wpCYS4.HFMOOd6dn(arrayList) | ((i5 & 3670016) == 1048576);
            Object NypfFTf = a9wpCYS4.NypfFTf();
            Object obj4 = null;
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            Object obj5 = NypfFTf;
            if (HFMOOd6dn2 || NypfFTf == ss1Var2) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it2.next();
                        if (EffectDef_kpF3wsvz.efpUr(((zFgK768Tb) obj).f6rOkeW, null)) {
                            break;
                        }
                    }
                }
                zFgK768Tb zfgk768tb2 = (zFgK768Tb) obj;
                if (zfgk768tb2 == null || (str = zfgk768tb2.f6rOkeW) == null) {
                    str = ((zFgK768Tb) BVWVeKmIb.K54fJgGL(list)).f6rOkeW;
                }
                DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS4.IlzY9q(Nz1TwXGk);
                obj5 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                if (EffectDef_kpF3wsvz.efpUr(((zFgK768Tb) next).f6rOkeW, (String) bcoboemnl.getValue())) {
                    obj4 = next;
                    break;
                }
            }
            zFgK768Tb zfgk768tb3 = (zFgK768Tb) obj4;
            if (zfgk768tb3 == null) {
                zfgk768tb3 = (zFgK768Tb) BVWVeKmIb.K54fJgGL(list);
            }
            zFgK768Tb zfgk768tb4 = zfgk768tb3;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS4, 6);
            bcOBOeMNL bcoboemnl2 = bcoboemnl;
            int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH);
            if (list.size() > 1) {
                a9wpCYS4.rinpGNjq6(-1427164948);
                xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                float f = 8.0f;
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS4, 6);
                int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux3);
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi3);
                }
                Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS4, hnbcH2, b4nhmkOZi4, -950595061, list);
                PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                while (qLct9R1Ik.hasNext()) {
                    zFgK768Tb zfgk768tb5 = (zFgK768Tb) qLct9R1Ik.next();
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(zfgk768tb5.f6rOkeW, zfgk768tb4.f6rOkeW);
                    xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(new LayoutWeightElement(1.0f, true), efpUr ? XcKdE5p6S.rj2oTU : XcKdE5p6S.K9OlLG, kw71SC.whjgU(f));
                    bcOBOeMNL bcoboemnl3 = bcoboemnl2;
                    boolean HFMOOd6dn3 = a9wpCYS5.HFMOOd6dn(bcoboemnl3) | a9wpCYS5.HFMOOd6dn(zfgk768tb5);
                    Object NypfFTf2 = a9wpCYS5.NypfFTf();
                    Object obj6 = NypfFTf2;
                    if (HFMOOd6dn3 || NypfFTf2 == ss1Var2) {
                        b70gUx b70gux = new b70gUx(zfgk768tb5, 9, bcoboemnl3);
                        a9wpCYS5.IlzY9q(b70gux);
                        obj6 = b70gux;
                    }
                    xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) obj6, 15), TimelineKeyframeEngine.ezDzCv6, 7.0f, 1);
                    wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS5, 54);
                    int hashCode3 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS5.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, K9OlLG);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.w1oFEcp8) {
                        a9wpCYS5.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH3);
                    Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
                    float f2 = f;
                    ezDzCv6(0, 2, zfgk768tb5.ezDzCv6, a9wpCYS5, null);
                    PoseTrack_SOH0xex.whjgU(zfgk768tb5.whjgU, null, efpUr ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, efpUr ? ZSYDwg6.K9OlLG : ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262058);
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS;
                    a9wpCYS6.VqSO4Lt(true);
                    ag92vGOx12 = ag92vGOx13;
                    f = f2;
                    bcoboemnl2 = bcoboemnl3;
                    zfgk768tb4 = zfgk768tb4;
                    ss1Var2 = ss1Var2;
                    a9wpCYS5 = a9wpCYS6;
                }
                ag92vGOx1 = ag92vGOx12;
                ss1Var = ss1Var2;
                zfgk768tb = zfgk768tb4;
                i4 = 1;
                i3 = 0;
                x81uH1X.qLct9R1Ik(a9wpCYS5, false, true, false);
                a9wpCYS3 = a9wpCYS5;
            } else {
                ag92vGOx1 = ag92vGOx12;
                ss1Var = ss1Var2;
                i3 = 0;
                i4 = 1;
                zfgk768tb = zfgk768tb4;
                a9wpCYS4.rinpGNjq6(-1430833271);
                a9wpCYS4.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS4;
            }
            zFgK768Tb zfgk768tb6 = zfgk768tb;
            a9wpCYS3.QsFrG(1062407496, zfgk768tb6.f6rOkeW);
            long j = zfgk768tb6.ezDzCv6;
            int i6 = i5 & Token.DOT;
            int i7 = (a9wpCYS3.HFMOOd6dn(zfgk768tb6) ? 1 : 0) | (i6 == 32 ? i4 : i3);
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            ss1 ss1Var3 = ss1Var;
            if (i7 != 0 || NypfFTf3 == ss1Var3) {
                hZG6iE92 = hZG6iE9;
                p0stAmVH p0stamvh = new p0stAmVH(hZG6iE92, zfgk768tb6, i4);
                a9wpCYS3.IlzY9q(p0stamvh);
                obj2 = p0stamvh;
            } else {
                hZG6iE92 = hZG6iE9;
                obj2 = NypfFTf3;
            }
            dLG4I dlg4i6 = (dLG4I) obj2;
            int Ads_i8 = (i6 == 32 ? i4 : i3) | ((i5 & 458752) == 131072 ? i4 : i3) | (a9wpCYS3.HFMOOd6dn(zfgk768tb6) ? 1 : 0);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (Ads_i8 != 0 || NypfFTf4 == ss1Var3) {
                GLRender_Liogb liogb = new GLRender_Liogb(2, dlg4i3, hZG6iE92, zfgk768tb6);
                a9wpCYS3.IlzY9q(liogb);
                obj3 = liogb;
            } else {
                obj3 = NypfFTf4;
            }
            EffectDef_mkhcLAB.ezDzCv6(j, dlg4i6, list2, dlg4i, dlg4i2, (OeH2scV0n) obj3, zfgk768tb6.ul9uLJUM, null, zfgk768tb6.l844Z, zfgk768tb6.UgSSdblux, false, a9wpCYS3, i5 & 65408, 0, 1152);
            a9wpCYS3.VqSO4Lt(false);
            a9wpCYS3.VqSO4Lt(true);
            xxxbs82 = ag92vGOx1;
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_hHIvn(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3, xxxbs82, i);
        }
    }

    public static final void UgSSdblux(de0C1i de0c1i, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, de0C1i de0c1i2, BNCXrIt bNCXrIt) {
        BNCXrIt bNCXrIt2 = ((Model3D_eCfmV) de0c1i.getValue()).ul9uLJUM.rj2oTU;
        BNCXrIt f6rOkeW2 = bNCXrIt2 == null ? bNCXrIt : BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, bNCXrIt2.HFMOOd6dn, bNCXrIt2.pCMOplmOO, null, null, 831);
        bcoboemnl.setValue(f6rOkeW2);
        Tk7Rnue tk7Rnue = Tk7Rnue.f6rOkeW;
        GJCoMO1Io f6rOkeW3 = Tk7Rnue.f6rOkeW(f6rOkeW2);
        bcoboemnl2.setValue(Boolean.valueOf(f6rOkeW3 == null));
        if (f6rOkeW3 != null) {
            Model3D_eCfmV HyZdy = ((Model3D_eCfmV) de0c1i.getValue()).HyZdy(f6rOkeW2, f6rOkeW3);
            BNCXrIt bNCXrIt3 = HyZdy.ul9uLJUM.rj2oTU;
            if (bNCXrIt3 != null) {
                f6rOkeW2 = bNCXrIt3;
            }
            bcoboemnl3.setValue(f6rOkeW2);
            ((dLG4I) de0c1i2.getValue()).invoke(HyZdy);
        }
    }

    public static yahm6B UhKhm3qDn(I3SCFW i3scfw, List list, GDlMcAC gDlMcAC, dLG4I dlg4i) {
        list.getClass();
        HashMap hashMap = new HashMap();
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        List list2 = i3scfw.f6rOkeW;
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            int i3 = 0;
            for (Object obj2 : ((TIe1hOChq) obj).f6rOkeW) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                kyNQXH7st kynqxh7st = ((VlqFMIt) obj2).HFMOOd6dn;
                if (kynqxh7st != null) {
                    String str = kynqxh7st.f6rOkeW;
                    if (((Boolean) gDlMcAC.whjgU(Integer.valueOf(i), Integer.valueOf(i3), kynqxh7st)).booleanValue()) {
                        DataModel_yluye yluyeVar = new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i3));
                        Object obj3 = hashMap.get(str);
                        if (obj3 == null) {
                            obj3 = (WEjjVK) dlg4i.invoke(str);
                            hashMap.put(str, obj3);
                        }
                        WEjjVK wEjjVK = (WEjjVK) obj3;
                        cg2ol92z7.put(yluyeVar, wEjjVK != null ? kynqxh7st.whjgU.l844Z(wEjjVK) : null);
                        i3 = i4;
                    }
                }
                i3 = i4;
            }
            i = i2;
        }
        CG2OL92Z7 whjgU2 = cg2ol92z7.whjgU();
        if (whjgU2.isEmpty()) {
            return new yahm6B(list2, list);
        }
        ArrayList EdgpIq = EdgpIq(whjgU2, list2);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AXn6vn2N aXn6vn2N = (AXn6vn2N) it.next();
            List list3 = aXn6vn2N.VqSO4Lt;
            if (list3 != null) {
                aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, EdgpIq(whjgU2, list3), null, null, 1791);
            }
            arrayList.add(aXn6vn2N);
        }
        return new yahm6B(EdgpIq, arrayList);
    }

    public static LinkedHashMap VqSO4Lt(Map map) {
        ArrayList arrayList = sLWuc.UgSSdblux;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uPO8W upo8w = (uPO8W) obj;
            String str = upo8w.f6rOkeW;
            Float f = (Float) map.get(str);
            linkedHashMap.put(str, Float.valueOf(f != null ? f.floatValue() : upo8w.ezDzCv6));
        }
        return new LinkedHashMap(linkedHashMap);
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Grid3x3", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.0f, 10.0f);
        ol8hshfc.yzolvGg(8.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.yzolvGg(4.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.yzolvGg(4.0f);
        ol8hshfc.UgSSdblux(8.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.UgSSdblux(4.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.UgSSdblux(4.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.UgSSdblux(20.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(14.0f, 14.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.yzolvGg(14.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    public static Cz1Uw4yUt efpUr(AuZolZg1 auZolZg1) {
        Cz1Uw4yUt cz1Uw4yUt = auZolZg1.nRQYckxJL;
        if (cz1Uw4yUt != null) {
            return cz1Uw4yUt;
        }
        h7SNN h7snn = EffectDef_Vc02bE4.K9OlLG;
        Cz1Uw4yUt cz1Uw4yUt2 = new Cz1Uw4yUt(frhJOs.ezDzCv6(auZolZg1, h7snn), frhJOs.f6rOkeW(auZolZg1, frhJOs.ezDzCv6(auZolZg1, h7snn)), Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_Vc02bE4.VqSO4Lt), EffectDef_Vc02bE4.qLct9R1Ik), frhJOs.ezDzCv6(auZolZg1, h7snn)), FLGa5.ezDzCv6(frhJOs.f6rOkeW(auZolZg1, frhJOs.ezDzCv6(auZolZg1, h7snn)), 0.38f));
        auZolZg1.nRQYckxJL = cz1Uw4yUt2;
        return cz1Uw4yUt2;
    }

    public static final void ezDzCv6(int i, int i2, long j, PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(1308832602);
        int i3 = i | (a9wpCYS.UgSSdblux(j) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        int i5 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            xxxBs8 wZgCypW = i4 != 0 ? K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 12.0f) : xxxbs8;
            int i6 = (int) ((j >>> 24) & 255);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.qLct9R1Ik(wZgCypW, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, 11), kw71SC.whjgU(4.0f)), XcKdE5p6S.ABtCvv, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            FillElement fillElement = K1RHrz.ezDzCv6;
            boolean l844Z2 = ((i3 & 14) == 4) | a9wpCYS.l844Z(i6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new MjRjj7V(j, i6, i5);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf, a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
            xxxbs82 = wZgCypW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EMnjO(j, xxxbs82, i, i2);
        }
    }

    public static final void f6rOkeW(xxxBs8 xxxbs8, nLLrn971 nllrn971, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        a9wpCYS.tGbU5au(380139498);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(nllrn971) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if ((i & 3072) == 0) {
            i6 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        int i7 = 0;
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 1171) != 1170)) {
            if (i4 != 0) {
                xxxbs8 = Ag92vGOx1.f6rOkeW;
            }
            if (i5 != 0) {
                nllrn971 = DepthMeshTextureRenderer.QVd7WzeM;
            }
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(nllrn971, false);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(ul9uLJUM2) | ((i6 & 7168) == 2048);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_IBowIUW(ul9uLJUM2, i7, i5TUgJER);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_gFtJR2g0.K9OlLG(xxxbs8, (HZG6iE9) NypfFTf, a9wpCYS, i6 & 14, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        xxxBs8 xxxbs82 = xxxbs8;
        nLLrn971 nllrn9712 = nllrn971;
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vIJXVK(xxxbs82, nllrn9712, i5TUgJER, i, i2);
        }
    }

    public static DataModel_ghIqyIBc j8bBm6Bc(psoBTDn psobtdn, Map map, String str, float f, float f2) {
        boolean Ads_z;
        float f3;
        psobtdn.getClass();
        str.getClass();
        m9fuUr m9fuur = (m9fuUr) map.get(str);
        if (m9fuur == null) {
            return null;
        }
        boolean l844Z2 = psobtdn.l844Z(str);
        if (!l844Z2 || (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6)) {
            Ads_z = l844Z2;
            f3 = 0.0f;
        } else {
            Ads_z = l844Z2;
            f3 = 0.0f;
            m9fuur = m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
        }
        m9fuUr m9fuur2 = m9fuur;
        DataModel_yluye f6rOkeW2 = psobtdn.f6rOkeW(str);
        float floatValue = ((Number) f6rOkeW2.ADIKda).floatValue();
        float floatValue2 = ((Number) f6rOkeW2.AAWjF6fH).floatValue();
        b828m pCMOplmOO2 = psobtdn.pCMOplmOO(str);
        if (Ads_z && pCMOplmOO2 != null && pCMOplmOO2.ezDzCv6 != f3) {
            pCMOplmOO2 = new b828m(pCMOplmOO2.f6rOkeW, pCMOplmOO2.whjgU, f3);
        }
        b828m b828mVar = pCMOplmOO2;
        m9fuUr wZgCypW = PoseTrack_ATPsxy9L.wZgCypW(m9fuur2, floatValue, floatValue2, new m9fuUr(f - (b828mVar != null ? b828mVar.f6rOkeW : m9fuur2.HFMOOd6dn * floatValue), f2 - (b828mVar != null ? b828mVar.whjgU : m9fuur2.pCMOplmOO * floatValue2), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2044), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, b828mVar, null, 1.0f);
        return new DataModel_ghIqyIBc(Float.valueOf(wZgCypW.f6rOkeW), Float.valueOf(wZgCypW.whjgU), Float.valueOf(wZgCypW.ADIKda));
    }

    public static final rQxAQQ jFnKp(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("activity");
        systemService.getClass();
        ActivityManager activityManager = (ActivityManager) systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
        long j = memoryInfo.totalMem;
        return (activityManager.isLowRamDevice() || j < 2684354560L) ? rQxAQQ.ADIKda : j < 5368709120L ? rQxAQQ.AAWjF6fH : j < 7516192768L ? rQxAQQ.QVd7WzeM : rQxAQQ.ETXmI;
    }

    public static final Gd97N kYyJL6z(blDKN bldkn) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            fREUByvd f6rOkeW2 = bldkn.f6rOkeW();
            MKA2OqNGg mKA2OqNGg = f6rOkeW2.ezDzCv6;
            if (mKA2OqNGg.IexGxNR() && mKA2OqNGg.Nz1TwXGk()) {
                Gd97N gd97N = new Gd97N(48);
                UI_uv0 uv0Var = new UI_uv0(14);
                ulLZ5hwB udFZ2CUi = Timeline_vOY1MgJ.udFZ2CUi(f6rOkeW2.HFMOOd6dn());
                ((Region) uv0Var.AAWjF6fH).set(udFZ2CUi.f6rOkeW, udFZ2CUi.whjgU, udFZ2CUi.ezDzCv6, udFZ2CUi.ul9uLJUM);
                u7AVZt5(uv0Var, f6rOkeW2, gd97N, f6rOkeW2, new UI_uv0(14));
                return gd97N;
            }
            Gd97N gd97N2 = hr146OA9.f6rOkeW;
            gd97N2.getClass();
            return gd97N2;
        } finally {
            Trace.endSection();
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void l844Z(defpackage.Model3D_eCfmV r63, defpackage.dLG4I r64, defpackage.OeH2scV0n r65, defpackage.PoseTrack_A9wpCYS r66, int r67) {
        /*
            Method dump skipped, instructions count: 1913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AudioDecodeAAC_Merged.l844Z(Model3D_eCfmV, dLG4I, OeH2scV0n, PoseTrack_A9wpCYS, int):void");
    }

    public static final String lfEweIeJ(clnTCv2M clntcv2m) {
        clntcv2m.getClass();
        String str = Timeline_XuN3CnSN.rUC2C;
        return EffectDef_kpF3wsvz.efpUr(clntcv2m.BIbGIy7Wf(), str) ? str : v9PYFr2V.ETXmI(clntcv2m.BIbGIy7Wf(), " · ", str);
    }

    public static final PKZt48 nccOKIk2y() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(7.0f, 10.0f));
        arrayList.add(new uonzo3H5s(5.0f, 5.0f));
        arrayList.add(new uonzo3H5s(5.0f, -5.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static final pBzAaf7u nxY6Wnl(ARK7g aRK7g) {
        int ordinal = aRK7g.ordinal();
        if (ordinal == 0) {
            return pBzAaf7u.ADIKda;
        }
        if (ordinal == 1) {
            return pBzAaf7u.AAWjF6fH;
        }
        if (ordinal == 2) {
            return pBzAaf7u.QVd7WzeM;
        }
        if (ordinal == 3) {
            return pBzAaf7u.ETXmI;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(String str, xxxBs8 xxxbs8, long j, long j2, ZSYDwg6 zSYDwg6, lCFmWy0v lcfmwy0v, long j3, int i, k9aSAXlAz k9asaxlaz, float f, PoseTrack_A9wpCYS a9wpCYS, int i2, int i3) {
        int i4;
        xxxBs8 xxxbs82;
        long j4;
        int i5;
        ZSYDwg6 zSYDwg62;
        int i6;
        lCFmWy0v lcfmwy0v2;
        int i7;
        int Ads_i8;
        int UI_i9;
        long j5;
        k9aSAXlAz k9asaxlaz2;
        xxxBs8 xxxbs83;
        ZSYDwg6 zSYDwg63;
        lCFmWy0v lcfmwy0v3;
        int i10;
        float f2;
        d1j8kzvbl v1apS;
        int i11;
        float f3;
        xxxBs8 xxxbs84;
        int i12;
        lCFmWy0v lcfmwy0v4;
        ZSYDwg6 zSYDwg64;
        k9aSAXlAz k9asaxlaz3;
        int i13;
        long j6;
        int i14;
        str.getClass();
        a9wpCYS.tGbU5au(-1128469349);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i15 = i3 & 2;
        if (i15 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            xxxbs82 = xxxbs8;
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            if ((i2 & 384) != 0) {
                j4 = j;
                i4 |= a9wpCYS.UgSSdblux(j4) ? 256 : Token.CATCH;
            } else {
                j4 = j;
            }
            if ((i2 & 3072) == 0) {
                i4 |= a9wpCYS.UgSSdblux(j2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                zSYDwg62 = zSYDwg6;
                i4 |= a9wpCYS.HFMOOd6dn(zSYDwg62) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else if ((196608 & i2) == 0) {
                    lcfmwy0v2 = lcfmwy0v;
                    i4 |= a9wpCYS.HFMOOd6dn(lcfmwy0v2) ? 131072 : Parser.ARGC_LIMIT;
                    int i16 = i4 | 1572864;
                    if ((12582912 & i2) != 0) {
                        if ((i3 & Token.CATCH) == 0) {
                            i7 = i;
                            if (a9wpCYS.l844Z(i7)) {
                                i14 = 8388608;
                                i16 |= i14;
                            }
                        } else {
                            i7 = i;
                        }
                        i14 = 4194304;
                        i16 |= i14;
                    } else {
                        i7 = i;
                    }
                    if ((i2 & 100663296) == 0) {
                        i16 |= 33554432;
                    }
                    Ads_i8 = i16 | 805306368;
                    UI_i9 = Ads_i8;
                    if (a9wpCYS.EdgpIq(UI_i9 & 1, (Ads_i8 & 306783379) == 306783378)) {
                        a9wpCYS.VIhQS3();
                        j5 = j3;
                        k9asaxlaz2 = k9asaxlaz;
                        xxxbs83 = xxxbs82;
                        zSYDwg63 = zSYDwg62;
                        lcfmwy0v3 = lcfmwy0v2;
                        i10 = i7;
                        f2 = f;
                    } else {
                        a9wpCYS.nRQYckxJL();
                        if ((i2 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                            xxxBs8 xxxbs85 = i15 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                            if (i5 != 0) {
                                zSYDwg62 = null;
                            }
                            lCFmWy0v lcfmwy0v5 = i6 == 0 ? lcfmwy0v2 : null;
                            long j7 = zqRE0.ezDzCv6;
                            if ((i3 & Token.CATCH) != 0) {
                                i11 = Integer.MIN_VALUE;
                                UI_i9 &= -29360129;
                            } else {
                                i11 = i7;
                            }
                            f3 = 0.75f;
                            xxxbs84 = xxxbs85;
                            i12 = UI_i9 & (-234881025);
                            lcfmwy0v4 = lcfmwy0v5;
                            zSYDwg64 = zSYDwg62;
                            k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(PoseTrack_SOH0xex.f6rOkeW);
                            i13 = i11;
                            j6 = j7;
                        } else {
                            a9wpCYS.VIhQS3();
                            i12 = ((i3 & Token.CATCH) != 0 ? UI_i9 & (-29360129) : UI_i9) & (-234881025);
                            xxxbs84 = xxxbs82;
                            zSYDwg64 = zSYDwg62;
                            lcfmwy0v4 = lcfmwy0v2;
                            i13 = i7;
                            j6 = j3;
                            k9asaxlaz3 = k9asaxlaz;
                            f3 = f;
                        }
                        a9wpCYS.qLct9R1Ik();
                        HFMOOd6dn(new Zmx3Uz2p(str), xxxbs84, j4, j2, zSYDwg64, lcfmwy0v4, j6, i13, k9asaxlaz3, f3, a9wpCYS, i12 & 2147483632, 0);
                        xxxbs83 = xxxbs84;
                        zSYDwg63 = zSYDwg64;
                        lcfmwy0v3 = lcfmwy0v4;
                        j5 = j6;
                        i10 = i13;
                        k9asaxlaz2 = k9asaxlaz3;
                        f2 = f3;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new kcf1u(str, xxxbs83, j, j2, zSYDwg63, lcfmwy0v3, j5, i10, k9asaxlaz2, f2, i2, i3, 0);
                        return;
                    }
                    return;
                }
                lcfmwy0v2 = lcfmwy0v;
                int i162 = i4 | 1572864;
                if ((12582912 & i2) != 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                Ads_i8 = i162 | 805306368;
                UI_i9 = Ads_i8;
                if (a9wpCYS.EdgpIq(UI_i9 & 1, (Ads_i8 & 306783379) == 306783378)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            zSYDwg62 = zSYDwg6;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            lcfmwy0v2 = lcfmwy0v;
            int i1622 = i4 | 1572864;
            if ((12582912 & i2) != 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            Ads_i8 = i1622 | 805306368;
            UI_i9 = Ads_i8;
            if (a9wpCYS.EdgpIq(UI_i9 & 1, (Ads_i8 & 306783379) == 306783378)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        if ((i2 & 384) != 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        zSYDwg62 = zSYDwg6;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        lcfmwy0v2 = lcfmwy0v;
        int i16222 = i4 | 1572864;
        if ((12582912 & i2) != 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        Ads_i8 = i16222 | 805306368;
        UI_i9 = Ads_i8;
        if (a9wpCYS.EdgpIq(UI_i9 & 1, (Ads_i8 & 306783379) == 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static bcOBOeMNL qLct9R1Ik() {
        return new DataModel_V5wTnZ(RHta768t.f6rOkeW, DepthMeshTextureRenderer.lfEweIeJ);
    }

    public static final boolean rDKpR1(fREUByvd freubyvd) {
        if (!JDp16(freubyvd)) {
            ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
            if (ve0l8zy8r.QVd7WzeM) {
                return true;
            }
            J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
            Object[] objArr = j0ipPBO.whjgU;
            Object[] objArr2 = j0ipPBO.ezDzCv6;
            long[] jArr = j0ipPBO.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((y2rNGlqb) obj).ezDzCv6) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    public static final float rGxYDgGQl(float f) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f) & 8589934591L) / 3)) + 709952852);
        float f2 = intBitsToFloat - ((intBitsToFloat - (f / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    public static final void rj2oTU(GH189hEdB gH189hEdB, long j, float f, float f2) {
        float f3 = f / 2.0f;
        float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - f3) - f2;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f;
        GH189hEdB.nRQYckxJL(gH189hEdB, j, f3, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
    }

    public static final void u7AVZt5(UI_uv0 uv0Var, fREUByvd freubyvd, Gd97N gd97N, fREUByvd freubyvd2, UI_uv0 uv0Var2) {
        G47j96X oths3;
        MKA2OqNGg mKA2OqNGg;
        int i = freubyvd.HFMOOd6dn;
        Region region = (Region) uv0Var2.AAWjF6fH;
        MKA2OqNGg mKA2OqNGg2 = freubyvd2.ezDzCv6;
        int i2 = freubyvd2.HFMOOd6dn;
        boolean Ads_z = (mKA2OqNGg2.IexGxNR() && mKA2OqNGg2.Nz1TwXGk()) ? false : true;
        Region region2 = (Region) uv0Var.AAWjF6fH;
        if (!region2.isEmpty() || i2 == i) {
            if (!Ads_z || freubyvd2.l844Z) {
                Object UgSSdblux2 = freubyvd2.UgSSdblux();
                if (UgSSdblux2 == null) {
                    oths3 = ((EK2o2) mKA2OqNGg2.HyZdy.ETXmI).oths3();
                } else {
                    WPeoRG wPeoRG = ((WPeoRG) UgSSdblux2).ADIKda;
                    Object HFMOOd6dn2 = freubyvd2.ul9uLJUM.ADIKda.HFMOOd6dn(cSlMYE7u.whjgU);
                    if (HFMOOd6dn2 == null) {
                        HFMOOd6dn2 = null;
                    }
                    boolean z2 = HFMOOd6dn2 != null;
                    if (!wPeoRG.ADIKda.v1apS) {
                        oths3 = G47j96X.l844Z;
                    } else if (z2) {
                        oths3 = EffectDef_ts0.rinpGNjq6(wPeoRG, 8).oths3();
                    } else {
                        S5IhT rinpGNjq6 = EffectDef_ts0.rinpGNjq6(wPeoRG, 8);
                        oths3 = Timeline_lEaEuxc.v1apS(rinpGNjq6).NypfFTf(rinpGNjq6, true);
                    }
                }
                ulLZ5hwB udFZ2CUi = Timeline_vOY1MgJ.udFZ2CUi(oths3);
                region.set(udFZ2CUi.f6rOkeW, udFZ2CUi.whjgU, udFZ2CUi.ezDzCv6, udFZ2CUi.ul9uLJUM);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.UI_op(region2, Region.Op.INTERSECT)) {
                    if (freubyvd2.l844Z) {
                        fREUByvd ETXmI2 = freubyvd2.ETXmI();
                        gd97N.pCMOplmOO(i2, new AygWxDl(freubyvd2, Timeline_vOY1MgJ.udFZ2CUi((ETXmI2 == null || (mKA2OqNGg = ETXmI2.ezDzCv6) == null || !mKA2OqNGg.IexGxNR()) ? UgSSdblux : ETXmI2.HFMOOd6dn())));
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            gd97N.pCMOplmOO(i2, new AygWxDl(freubyvd2, new ulLZ5hwB(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                gd97N.pCMOplmOO(i2, new AygWxDl(freubyvd2, new ulLZ5hwB(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, freubyvd2);
                for (int size = AAWjF6fH2.size() - 1; -1 < size; size--) {
                    if (!((fREUByvd) AAWjF6fH2.get(size)).QVd7WzeM().ADIKda.ezDzCv6(bY4lO.nccOKIk2y)) {
                        u7AVZt5(uv0Var, freubyvd, gd97N, (fREUByvd) AAWjF6fH2.get(size), uv0Var2);
                    }
                }
                if (rDKpR1(freubyvd2)) {
                    region2.UI_op(udFZ2CUi.f6rOkeW, udFZ2CUi.whjgU, udFZ2CUi.ezDzCv6, udFZ2CUi.ul9uLJUM, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final DataModel_yluye udFZ2CUi(gxyqcTMAJ gxyqctmaj, m9fuUr m9fuur, float f, float f2, b828m b828mVar, float f3, float f4, float f5, float f6) {
        m9fuUr ezDzCv62 = gxyqctmaj.ezDzCv6(new m9fuUr(f5, f6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2044), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null);
        DataModel_yluye j8bBm6Bc = PoseTrack_ATPsxy9L.j8bBm6Bc(m9fuur, f, f2, ezDzCv62.f6rOkeW, ezDzCv62.whjgU, b828mVar, ezDzCv62.ADIKda);
        return new DataModel_yluye(Float.valueOf(((Number) j8bBm6Bc.ADIKda).floatValue() + f3), Float.valueOf(((Number) j8bBm6Bc.AAWjF6fH).floatValue() + f4));
    }

    public static final void ul9uLJUM(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(1541379985);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        int i3 = i2 | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(Ag92vGOx1.f6rOkeW, 40.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), Ads_z ? Timeline_L4D3H2.f6rOkeW : XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean z2 = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tWZdrgNAJ(9, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(PoseTrack_JJERC.f6rOkeW(whjgU2, false, (dLG4I) NypfFTf), false, null, null, oeH2scV0n, 15), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            pCMOplmOO(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 3456, 1010);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IaxyP(str, Ads_z, oeH2scV0n, i, 1, (byte) 0);
        }
    }

    public static final String v1apS(String str, Object... objArr) {
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static WEjjVK vnhhF08tq(psoBTDn psobtdn, Map map, String str, String str2) {
        m9fuUr m9fuur;
        gxyqcTMAJ ezDzCv62;
        float f;
        psobtdn.getClass();
        map.getClass();
        str.getClass();
        str2.getClass();
        if (str2.equals(str) || (m9fuur = (m9fuUr) map.get(str)) == null || (ezDzCv62 = psobtdn.ezDzCv6(str2, str, map)) == null) {
            return null;
        }
        if (!psobtdn.l844Z(str) || (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6)) {
            f = 0.0f;
        } else {
            f = 0.0f;
            m9fuur = m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
        }
        m9fuUr m9fuur2 = m9fuur;
        if (Math.abs(m9fuur2.ezDzCv6 * m9fuur2.ul9uLJUM) < 1.0E-9f) {
            return null;
        }
        DataModel_yluye f6rOkeW2 = psobtdn.f6rOkeW(str);
        float floatValue = ((Number) f6rOkeW2.ADIKda).floatValue();
        float floatValue2 = ((Number) f6rOkeW2.AAWjF6fH).floatValue();
        b828m pCMOplmOO2 = psobtdn.pCMOplmOO(str);
        if (psobtdn.l844Z(str) && pCMOplmOO2 != null && pCMOplmOO2.ezDzCv6 != f) {
            pCMOplmOO2 = new b828m(pCMOplmOO2.f6rOkeW, pCMOplmOO2.whjgU, f);
        }
        b828m b828mVar = pCMOplmOO2;
        float f2 = b828mVar != null ? b828mVar.f6rOkeW : m9fuur2.HFMOOd6dn * floatValue;
        float f3 = b828mVar != null ? b828mVar.whjgU : m9fuur2.pCMOplmOO * floatValue2;
        DataModel_yluye udFZ2CUi = udFZ2CUi(ezDzCv62, m9fuur2, floatValue, floatValue2, b828mVar, f2, f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Object obj = udFZ2CUi.AAWjF6fH;
        Object obj2 = udFZ2CUi.ADIKda;
        DataModel_yluye udFZ2CUi2 = udFZ2CUi(ezDzCv62, m9fuur2, floatValue, floatValue2, b828mVar, f2, f3, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        DataModel_yluye udFZ2CUi3 = udFZ2CUi(ezDzCv62, m9fuur2, floatValue, floatValue2, b828mVar, f2, f3, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Number number = (Number) obj2;
        Number number2 = (Number) obj;
        return new WEjjVK(((Number) udFZ2CUi2.ADIKda).floatValue() - number.floatValue(), ((Number) udFZ2CUi2.AAWjF6fH).floatValue() - number2.floatValue(), ((Number) udFZ2CUi3.ADIKda).floatValue() - number.floatValue(), ((Number) udFZ2CUi3.AAWjF6fH).floatValue() - number2.floatValue(), number.floatValue(), number2.floatValue());
    }

    public static int w1oFEcp8(int i, LinkedHashMap linkedHashMap) {
        float f;
        Float f2 = (Float) linkedHashMap.get(sLWuc.ezDzCv6(i, "Type"));
        if (f2 == null) {
            ArrayList arrayList = sLWuc.UgSSdblux;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uPO8W upo8w = (uPO8W) obj;
                if (EffectDef_kpF3wsvz.efpUr(upo8w.f6rOkeW, sLWuc.ezDzCv6(i, "Type"))) {
                    f = upo8w.ezDzCv6;
                }
            }
            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
            return 0;
        }
        f = f2.floatValue();
        return EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f), 0, 12);
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = LyrUgTu;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 2.0f);
        HFMOOd6dn2.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        HFMOOd6dn2.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
        HFMOOd6dn2.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
        HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 17.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.LyrUgTu(-6.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.LyrUgTu(6.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 9.0f);
        H6OWkXZ5h.efpUr(HFMOOd6dn2, -2.0f, 11.0f, 7.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LyrUgTu = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 wG8XtF() {
        PKZt48 pKZt48 = ETXmI;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Diamond", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.16f, 3.0f));
        arrayList.add(new uonzo3H5s(-0.32f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new uonzo3H5s(-2.63f, 5.25f));
        arrayList.add(new uonzo3H5s(5.58f, TimelineKeyframeEngine.ezDzCv6));
        t9lJdj t9ljdj = t9lJdj.ezDzCv6;
        arrayList.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new bLzE5q(16.46f, 8.25f));
        arrayList2.add(new uonzo3H5s(5.16f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(new uonzo3H5s(-2.62f, -5.25f));
        arrayList2.add(new uonzo3H5s(-5.16f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d3 = new T6lqm57d(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new bLzE5q(21.38f, 9.75f));
        arrayList3.add(new uonzo3H5s(-8.63f, TimelineKeyframeEngine.ezDzCv6));
        arrayList3.add(new uonzo3H5s(TimelineKeyframeEngine.ezDzCv6, 10.35f));
        arrayList3.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d4 = new T6lqm57d(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new bLzE5q(11.25f, 20.1f));
        arrayList4.add(new uonzo3H5s(TimelineKeyframeEngine.ezDzCv6, -10.35f));
        arrayList4.add(new uonzo3H5s(-8.63f, TimelineKeyframeEngine.ezDzCv6));
        arrayList4.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList4, 0, t6lqm57d4, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d5 = new T6lqm57d(j);
        ArrayList arrayList5 = new ArrayList(32);
        arrayList5.add(new bLzE5q(7.54f, 8.25f));
        arrayList5.add(new uonzo3H5s(2.62f, -5.25f));
        arrayList5.add(new uonzo3H5s(-5.16f, TimelineKeyframeEngine.ezDzCv6));
        arrayList5.add(new uonzo3H5s(-2.62f, 5.25f));
        arrayList5.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList5, 0, t6lqm57d5, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ETXmI = whjgU2;
        return whjgU2;
    }

    public static oPOnE wZgCypW(xlF9P6c5u xlf9p6c5u) {
        zf7veNueC zf7venuec = new zf7veNueC();
        zf7venuec.ezDzCv6 = new rdU0H();
        oPOnE opone = new oPOnE(zf7venuec);
        zf7venuec.whjgU = opone;
        zf7venuec.f6rOkeW = v9PYFr2V.class;
        try {
            xlf9p6c5u.ETXmI(new PoseTrack_SFHymAY(zf7venuec, 9, xlf9p6c5u));
            zf7venuec.f6rOkeW = "Deferred.asListenableFuture";
            return opone;
        } catch (Exception e) {
            opone.AAWjF6fH.ETXmI(e);
            return opone;
        }
    }

    public static final void whjgU(final List list, final HZG6iE9 hZG6iE9, final List list2, final dLG4I dlg4i, final dLG4I dlg4i2, final dLG4I dlg4i3, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE92;
        hZG6iE9.getClass();
        list2.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(13618338);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16) | (a9wpCYS.ADIKda(list2) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT);
        if ((i & 1572864) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 1048576 : 524288;
        }
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304);
        if (!a9wpCYS.EdgpIq(i3 & 1, (4793491 & i3) != 4793490)) {
            a9wpCYS.VIhQS3();
        } else {
            if (list.isEmpty()) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i4 = 0;
                    hZG6iE92 = new HZG6iE9() { // from class: z6bxPQoq
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i6 = i;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                                    AudioDecodeAAC_Merged.whjgU(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3, oeH2scV0n, xxxbs8, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                                    AudioDecodeAAC_Merged.whjgU(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3, oeH2scV0n, xxxbs8, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE92;
                }
                return;
            }
            int i5 = i3 >> 18;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, null, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-787093355, new EffectDef_pEJ5421(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3), a9wpCYS), a9wpCYS, (i5 & 14) | 100663296 | (i5 & Token.DOT), 252);
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final int i6 = 1;
            hZG6iE92 = new HZG6iE9() { // from class: z6bxPQoq
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int UI_i52 = i6;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i62 = i;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i62 | 1);
                            AudioDecodeAAC_Merged.whjgU(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3, oeH2scV0n, xxxbs8, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i62 | 1);
                            AudioDecodeAAC_Merged.whjgU(list, hZG6iE9, list2, dlg4i, dlg4i2, dlg4i3, oeH2scV0n, xxxbs8, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE92;
        }
    }

    public static void yzolvGg(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = sYSwZ4h.f6rOkeW;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = EP6wrl8.f6rOkeW;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }
}
