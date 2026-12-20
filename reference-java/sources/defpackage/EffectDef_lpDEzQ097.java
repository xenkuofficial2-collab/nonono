package defpackage;

import android.content.Intent;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_lpDEzQ097 implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static PKZt48 ADIKda;

    public static Intent A05T2PMh(String str, String str2, Map map) {
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    appendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", appendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    public static void AAWjF6fH(yCstJF ycstjf, List list, PoseTrack_tjtcvTYgF tjtcvtygf) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int ezDzCv6 = ycstjf.ezDzCv6((mZqYa7MrZ) list.get(i));
            int HyZdy = ycstjf.HyZdy(ycstjf.qLct9R1Ik(ezDzCv6), ycstjf.whjgU);
            Object obj = HyZdy < ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(ezDzCv6 + 1), ycstjf.whjgU) ? ycstjf.ezDzCv6[ycstjf.pCMOplmOO(HyZdy)] : FIgRr.f6rOkeW;
            d1j8kzvbl d1j8kzvblVar = obj instanceof d1j8kzvbl ? (d1j8kzvbl) obj : null;
            if (d1j8kzvblVar != null) {
                d1j8kzvblVar.f6rOkeW = tjtcvtygf;
            }
        }
    }

    public static float ABtCvv(Map map, String str, float f) {
        Float f2 = (Float) map.get(str);
        return f2 != null ? f2.floatValue() : f;
    }

    public static final bcOBOeMNL BeCsUfuE(PoseTrack_A9wpCYS a9wpCYS, HZG6iE9 hZG6iE9, Object obj) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        boolean ADIKda2 = a9wpCYS.ADIKda(hZG6iE9);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == ss1Var) {
            NypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 0);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, RHta768t.f6rOkeW);
        return bcoboemnl;
    }

    public static final bcOBOeMNL DeqBrqJkz(Object obj, Object[] objArr, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean ADIKda2 = a9wpCYS.ADIKda(hZG6iE9);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == ss1Var) {
            NypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 4);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.vnhhF08tq(copyOf, (HZG6iE9) NypfFTf2, a9wpCYS);
        return bcoboemnl;
    }

    public static void ETXmI(int i, int i2) {
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(kYyJL6z(i, i2, "index"));
        }
    }

    public static OEaAD EdgpIq(List list, etFoia etfoia) {
        list.getClass();
        etfoia.getClass();
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        f6rOkeW.LyrUgTu(etfoia == etFoia.EVEN_ODD ? 1 : 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it.next();
            List list2 = tIe1hOChq.f6rOkeW;
            if (!list2.isEmpty()) {
                f6rOkeW.AAWjF6fH(((VlqFMIt) list2.get(0)).f6rOkeW, ((VlqFMIt) list2.get(0)).whjgU);
                int whjgU = tIe1hOChq.whjgU();
                int i = 0;
                while (i < whjgU) {
                    List list3 = tIe1hOChq.f6rOkeW;
                    VlqFMIt vlqFMIt = (VlqFMIt) list3.get(i);
                    int i2 = i + 1;
                    VlqFMIt vlqFMIt2 = (VlqFMIt) list3.get(i2 % list3.size());
                    float f = vlqFMIt.f6rOkeW;
                    float f2 = vlqFMIt.whjgU;
                    float f3 = vlqFMIt.l844Z + f;
                    float f4 = vlqFMIt.UgSSdblux + f2;
                    float f5 = vlqFMIt2.f6rOkeW;
                    float f6 = vlqFMIt2.ezDzCv6 + f5;
                    float UI_f7 = vlqFMIt2.whjgU;
                    float f8 = vlqFMIt2.ul9uLJUM + UI_f7;
                    if (f3 == f && f4 == f2 && f6 == f5 && f8 == UI_f7) {
                        f6rOkeW.ADIKda(f5, UI_f7);
                    } else {
                        f6rOkeW.HFMOOd6dn(f3, f4, f6, f8, f5, UI_f7);
                    }
                    i = i2;
                }
                if (tIe1hOChq.whjgU && list2.size() > 1) {
                    f6rOkeW.UgSSdblux();
                }
            }
        }
        return f6rOkeW;
    }

    public static final void HFMOOd6dn(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(2020697398);
        int i2 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 52.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_s4.CaRhJh1(), null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), XcKdE5p6S.LjzdkTaiR, a9wpCYS2, 3504, 0);
            AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.jsrRc(), new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.wZgCypW, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_r20.rDKpR1(), null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3504, 0);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new N21sYh(oeH2scV0n, i, 4);
        }
    }

    public static final bcOBOeMNL HyZdy(Object obj, Object obj2, Object obj3, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        boolean ADIKda2 = a9wpCYS.ADIKda(hZG6iE9);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == ss1Var) {
            NypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 2);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.DeqBrqJkz(obj2, obj3, (HZG6iE9) NypfFTf2, a9wpCYS);
        return bcoboemnl;
    }

    public static DataModel_yluye IexGxNR(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        return new DataModel_yluye(Float.valueOf((ABtCvv(map, "positionX", TimelineKeyframeEngine.ezDzCv6) * f3) + (f * 0.5f)), Float.valueOf((ABtCvv(map, "positionY", TimelineKeyframeEngine.ezDzCv6) * f4) + (f2 * 0.5f)));
    }

    public static boolean JDp16(I3SCFW i3scfw) {
        i3scfw.getClass();
        if (w1oFEcp8(i3scfw) > TimelineKeyframeEngine.ezDzCv6) {
            return EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.TAPER_START) > TimelineKeyframeEngine.ezDzCv6 || EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.TAPER_END) > TimelineKeyframeEngine.ezDzCv6;
        }
        return false;
    }

    public static boolean Je7HgT() {
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        return str.contains("generic") || str.contains("emulator") || Build.HARDWARE.contains("ranchu");
    }

    public static void K9OlLG(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? kYyJL6z(i, i3, "start index") : (i2 < 0 || i2 > i3) ? kYyJL6z(i2, i3, "end index") : PoseTrack_m6rBuRHqC.AAWjF6fH("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static List LjzdkTaiR(I3SCFW i3scfw) {
        float f;
        Iterator it;
        List krCyMP;
        i3scfw.getClass();
        float CaRhJh1 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_START);
        float CaRhJh12 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_END);
        float abs = Math.abs(CaRhJh1 - CaRhJh12);
        List list = i3scfw.f6rOkeW;
        if (abs >= 100.0f) {
            return list;
        }
        float CaRhJh13 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_OFFSET);
        list.getClass();
        float min = Math.min(CaRhJh1, CaRhJh12) / 100.0f;
        float max = (Math.max(CaRhJh1, CaRhJh12) / 100.0f) - min;
        List list2 = iSrlW8ZYG.ADIKda;
        if (max <= TimelineKeyframeEngine.ezDzCv6) {
            return list2;
        }
        float f2 = 1.0f;
        if (max >= 1.0f) {
            return list;
        }
        float f3 = ((CaRhJh13 / 360.0f) + min) % 1.0f;
        if (f3 < TimelineKeyframeEngine.ezDzCv6) {
            f3 += 1.0f;
        }
        float f4 = max + f3;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it2.next();
            tIe1hOChq.getClass();
            int whjgU = tIe1hOChq.whjgU();
            ArrayList arrayList2 = new ArrayList(whjgU);
            for (int i = 0; i < whjgU; i++) {
                arrayList2.add(EffectDef_mkhcLAB.JDp16(tIe1hOChq, i));
            }
            if (arrayList2.isEmpty()) {
                f = f2;
                it = it2;
            } else {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    arrayList3.add(((SEssj) obj).ul9uLJUM());
                }
                int size2 = arrayList3.size();
                double d = 0.0d;
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    d += vgE25n5N.hnbcH((float[]) obj2);
                    f2 = f2;
                    it2 = it2;
                }
                f = f2;
                it = it2;
                float f5 = (float) d;
                if (f5 > TimelineKeyframeEngine.ezDzCv6) {
                    if (f4 <= f) {
                        ArrayList nATouEU = EffectDef_kpF3wsvz.nATouEU(arrayList2, arrayList3, f3 * f5, f5 * f4);
                        krCyMP = oq9Xze3p.UhKhm3qDn(nATouEU != null ? EffectDef_mkhcLAB.BeCsUfuE(nATouEU, false) : null);
                    } else {
                        List nATouEU2 = EffectDef_kpF3wsvz.nATouEU(arrayList2, arrayList3, f3 * f5, f5);
                        List nATouEU3 = EffectDef_kpF3wsvz.nATouEU(arrayList2, arrayList3, TimelineKeyframeEngine.ezDzCv6, (f4 - f) * f5);
                        if (tIe1hOChq.whjgU) {
                            if (nATouEU2 == null) {
                                nATouEU2 = list2;
                            }
                            if (nATouEU3 == null) {
                                nATouEU3 = list2;
                            }
                            ArrayList UwABhz = BVWVeKmIb.UwABhz(nATouEU3, nATouEU2);
                            if (UwABhz.isEmpty()) {
                                UwABhz = null;
                            }
                            krCyMP = oq9Xze3p.UhKhm3qDn(UwABhz != null ? EffectDef_mkhcLAB.BeCsUfuE(UwABhz, false) : null);
                        } else {
                            krCyMP = vgE25n5N.krCyMP(new TIe1hOChq[]{nATouEU2 != null ? EffectDef_mkhcLAB.BeCsUfuE(nATouEU2, false) : null, nATouEU3 != null ? EffectDef_mkhcLAB.BeCsUfuE(nATouEU3, false) : null});
                        }
                    }
                    kD6XDyk.rinpGNjq6(krCyMP, arrayList);
                    f2 = f;
                    it2 = it;
                }
            }
            krCyMP = list2;
            kD6XDyk.rinpGNjq6(krCyMP, arrayList);
            f2 = f;
            it2 = it;
        }
        return arrayList;
    }

    public static final void LyrUgTu(UI_UCRH6ME ucrh6me, QM13DLl5f qM13DLl5f) {
        if (!qM13DLl5f.ul9uLJUM() || qM13DLl5f.f6rOkeW.UgSSdblux == 3) {
            return;
        }
        long j = qM13DLl5f.ezDzCv6;
        ucrh6me.pCMOplmOO(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (int) (j >> 32), (int) (j & 4294967295L), 1);
    }

    public static rt0wCs NypfFTf(I3SCFW i3scfw) {
        i3scfw.getClass();
        Graphics_mwICN mwicn = null;
        if (w1oFEcp8(i3scfw) <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        float CaRhJh1 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH);
        if (CaRhJh1 > TimelineKeyframeEngine.ezDzCv6) {
            float CaRhJh12 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.GAP);
            if (CaRhJh12 <= TimelineKeyframeEngine.ezDzCv6) {
                CaRhJh12 = CaRhJh1;
            }
            mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{CaRhJh1, CaRhJh12}, EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH_OFFSET)));
        }
        return new rt0wCs(w1oFEcp8(i3scfw) * (i3scfw.ADIKda ? 2.0f : 1.0f), 4.0f, yzolvGg(i3scfw), rDKpR1(i3scfw), mwicn);
    }

    public static DataModel_V5wTnZ Nz1TwXGk(Object obj) {
        return new DataModel_V5wTnZ(obj, Graphics_yhKfRoIU.nccOKIk2y);
    }

    public static void O6GpiiET(GH189hEdB gH189hEdB, QM13DLl5f qM13DLl5f, LfEb3 lfEb3, long j, int i) {
        z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
        ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
        float f = (i & 8) != 0 ? Float.NaN : 1.0f;
        int i2 = (i & Token.CATCH) != 0 ? 3 : 4;
        lgwbZ1J lgwbz1j = z3u0ir.whjgU.f6rOkeW;
        PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
        YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            LyrUgTu(ucrh6me, qM13DLl5f);
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
            if (Float.isNaN(f)) {
                f = z3u0ir.whjgU.whjgU();
            }
            k7lr2i.AAWjF6fH(rGxYDgGQl, lfEb3, f, pjpjxCns, yTBtfvRE4, ytmfren3v, i2);
        } finally {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        }
    }

    public static DataModel_yluye QVd7WzeM(Map map, float f, float f2) {
        map.getClass();
        return new DataModel_yluye(Float.valueOf(ABtCvv(map, "anchorX", 0.5f) * f), Float.valueOf(ABtCvv(map, "anchorY", 0.5f) * f2));
    }

    public static final void QsFrG(StringBuilder sb, Iterator it, String str) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static final void UgSSdblux(String str, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS2.tGbU5au(1396867646);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | 3072;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(EffectDef_t4HKSl2w.yzolvGg(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f)), 56.0f);
            long j = XcKdE5p6S.QVd7WzeM;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO, j, tkgrjv);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            EffectDef_ts0.ADIKda(oeH2scV0n, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-2072638400, new PoseTrack_Kdu3iXl5e(23, clntcv2m), a9wpCYS2), a9wpCYS2, 1572918, 60);
            PKZt48 v1apS = EffectDef_SzY3wFc.v1apS();
            long j2 = XcKdE5p6S.LjzdkTaiR;
            PoseTrack_kDhNd.f6rOkeW(v1apS, null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), j2, a9wpCYS, 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824 | (i2 & 14), 24960, 241576);
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, 12.0f, TimelineKeyframeEngine.ezDzCv6, 2), 40.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), j2, tkgrjv), false, null, null, oeH2scV0n2, 15), 18.0f, 8.0f);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            xxxbs82 = ag92vGOx1;
            PoseTrack_SOH0xex.whjgU(clntcv2m.QtK94(), null, XcKdE5p6S.nccOKIk2y, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 24576, 245674);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_bERKTYS2P(str, (Object) oeH2scV0n, (Object) oeH2scV0n2, (Object) xxxbs82, i, 24);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OEaAD UhKhm3qDn(I3SCFW i3scfw, List list) {
        float f;
        Iterator it;
        int i;
        TOx3m tOx3m;
        float[] fArr;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        float f11;
        float f12;
        float HFMOOd6dn;
        float pCMOplmOO;
        SEssj sEssj;
        I3SCFW i3scfw2 = i3scfw;
        i3scfw2.getClass();
        list.getClass();
        float w1oFEcp8 = w1oFEcp8(i3scfw2);
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        f6rOkeW.LyrUgTu(0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it2.next();
            float CaRhJh1 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_START) / 100.0f;
            float CaRhJh12 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_END) / 100.0f;
            float CaRhJh13 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_EASE) / 100.0f;
            int CaRhJh14 = (int) EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.CAP);
            float CaRhJh15 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.DASH);
            float CaRhJh16 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.GAP);
            float CaRhJh17 = EffectDef_AzTh91e.CaRhJh1(i3scfw2, lzfJt10.DASH_OFFSET);
            tIe1hOChq.getClass();
            Iterable<float[]> iterable = iSrlW8ZYG.ADIKda;
            if (w1oFEcp8 <= TimelineKeyframeEngine.ezDzCv6 || tIe1hOChq.whjgU() == 0) {
                f = w1oFEcp8;
                it = it2;
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int whjgU = tIe1hOChq.whjgU();
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                int i4 = 0;
                while (i4 < whjgU) {
                    float f16 = w1oFEcp8;
                    List list2 = tIe1hOChq.f6rOkeW;
                    int i5 = i4;
                    VlqFMIt vlqFMIt = (VlqFMIt) list2.get(i4);
                    int i6 = i5 + 1;
                    int i7 = whjgU;
                    VlqFMIt vlqFMIt2 = (VlqFMIt) list2.get(i6 % list2.size());
                    float f17 = vlqFMIt.f6rOkeW;
                    float f18 = vlqFMIt.whjgU;
                    float f19 = f17 + vlqFMIt.l844Z;
                    float f20 = f18 + vlqFMIt.UgSSdblux;
                    float f21 = vlqFMIt2.f6rOkeW;
                    float f22 = f21 + vlqFMIt2.ezDzCv6;
                    float f23 = vlqFMIt2.whjgU;
                    SEssj sEssj2 = new SEssj(f17, f18, f19, f20, f22, f23 + vlqFMIt2.ul9uLJUM, f21, f23);
                    Iterator it3 = it2;
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(vgE25n5N.hnbcH(sEssj2.ul9uLJUM()) / 4.0f), 1, 96);
                    int Ads_i8 = i5 == 0 ? 0 : 1;
                    if (Ads_i8 <= Nz1TwXGk) {
                        while (true) {
                            float f24 = Ads_i8 / Nz1TwXGk;
                            HFMOOd6dn = sEssj2.HFMOOd6dn(f24);
                            pCMOplmOO = sEssj2.pCMOplmOO(f24);
                            if (arrayList.isEmpty()) {
                                sEssj = sEssj2;
                                f11 = CaRhJh15;
                                f12 = CaRhJh16;
                            } else {
                                float f25 = HFMOOd6dn - f14;
                                float f26 = pCMOplmOO - f15;
                                sEssj = sEssj2;
                                f11 = CaRhJh15;
                                f12 = CaRhJh16;
                                f13 += (float) Math.sqrt((f26 * f26) + (f25 * f25));
                            }
                            arrayList.add(Float.valueOf(HFMOOd6dn));
                            arrayList2.add(Float.valueOf(pCMOplmOO));
                            arrayList3.add(Float.valueOf(f13));
                            if (Ads_i8 == Nz1TwXGk) {
                                break;
                            }
                            Ads_i8++;
                            f15 = pCMOplmOO;
                            f14 = HFMOOd6dn;
                            sEssj2 = sEssj;
                            CaRhJh15 = f11;
                            CaRhJh16 = f12;
                        }
                        f15 = pCMOplmOO;
                        f14 = HFMOOd6dn;
                    } else {
                        f11 = CaRhJh15;
                        f12 = CaRhJh16;
                    }
                    w1oFEcp8 = f16;
                    i4 = i6;
                    it2 = it3;
                    whjgU = i7;
                    CaRhJh15 = f11;
                    CaRhJh16 = f12;
                }
                f = w1oFEcp8;
                it = it2;
                float f27 = CaRhJh15;
                float f28 = CaRhJh16;
                float[] yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList);
                float[] yAWRFT8N2 = BVWVeKmIb.yAWRFT8N(arrayList2);
                float[] yAWRFT8N3 = BVWVeKmIb.yAWRFT8N(arrayList3);
                TOx3m tOx3m2 = new TOx3m(yAWRFT8N, yAWRFT8N2, yAWRFT8N3);
                float hnbcH = vgE25n5N.hnbcH(yAWRFT8N3);
                if (hnbcH > TimelineKeyframeEngine.ezDzCv6) {
                    float f29 = f / 2.0f;
                    float f30 = 1.0f;
                    float f31 = 0.0f;
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(CaRhJh1, TimelineKeyframeEngine.ezDzCv6, 1.0f) * hnbcH;
                    float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(CaRhJh12, TimelineKeyframeEngine.ezDzCv6, 1.0f) * hnbcH;
                    int length = yAWRFT8N.length;
                    float[] fArr2 = new float[length];
                    int UI_i9 = 0;
                    while (UI_i9 < length) {
                        float f32 = yAWRFT8N3[UI_i9];
                        if (j8bBm6Bc > f31) {
                            i2 = length;
                            i3 = UI_i9;
                            f3 = f29;
                            f4 = f30;
                            f5 = f31;
                            f6 = ((float) Math.pow(EffectDef_p54LN8d.j8bBm6Bc(f32 / j8bBm6Bc, f31, f30), (EffectDef_p54LN8d.j8bBm6Bc(CaRhJh13, f31, f30) * 2.0f) + f30)) * f4;
                        } else {
                            i2 = length;
                            i3 = UI_i9;
                            f3 = f29;
                            f4 = f30;
                            f5 = f31;
                            f6 = f4;
                        }
                        if (j8bBm6Bc2 > f5) {
                            Ads_f9 = f4;
                            float f33 = f5;
                            f10 = CaRhJh17;
                            double j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((hnbcH - f32) / j8bBm6Bc2, f33, Ads_f9);
                            float j8bBm6Bc4 = (EffectDef_p54LN8d.j8bBm6Bc(CaRhJh13, f33, Ads_f9) * 2.0f) + Ads_f9;
                            UI_f7 = j8bBm6Bc2;
                            f8 = CaRhJh13;
                            f6 *= (float) Math.pow(j8bBm6Bc3, j8bBm6Bc4);
                        } else {
                            UI_f7 = j8bBm6Bc2;
                            f8 = CaRhJh13;
                            Ads_f9 = f4;
                            f10 = CaRhJh17;
                        }
                        fArr2[i3] = f6 * f3;
                        UI_i9 = i3 + 1;
                        f30 = Ads_f9;
                        CaRhJh13 = f8;
                        length = i2;
                        f29 = f3;
                        CaRhJh17 = f10;
                        j8bBm6Bc2 = UI_f7;
                        f31 = TimelineKeyframeEngine.ezDzCv6;
                    }
                    float f34 = CaRhJh17;
                    float f35 = f31;
                    float[] fArr3 = tOx3m2.whjgU;
                    float[] fArr4 = tOx3m2.f6rOkeW;
                    if (f27 <= f35) {
                        iterable = Timeline_xc1.LjzdkTaiR(PoseTrack_ATPsxy9L.YjE2wtb2(fArr4, fArr3, fArr2, tIe1hOChq.whjgU, CaRhJh14));
                    } else {
                        float f36 = f27 + (f28 > f35 ? f28 : f27);
                        ArrayList arrayList4 = new ArrayList();
                        float f37 = -(((f34 % f36) + f36) % f36);
                        while (f37 < hnbcH) {
                            float f38 = f37 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f37;
                            float f39 = f37 + f27;
                            if (f39 > hnbcH) {
                                f39 = hnbcH;
                            }
                            if (f39 - f38 > 0.001f) {
                                ArrayList arrayList5 = new ArrayList();
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                tOx3m = tOx3m2;
                                fArr = fArr2;
                                PoseTrack_ATPsxy9L.rDKpR1(tOx3m, arrayList5, arrayList6, arrayList7, fArr, f38);
                                float f40 = f38;
                                int length2 = yAWRFT8N3.length;
                                int i10 = 0;
                                while (i10 < length2) {
                                    float f41 = yAWRFT8N3[i10];
                                    if (f41 <= f40 || f41 >= f39) {
                                        f2 = f40;
                                    } else {
                                        f2 = f40;
                                        arrayList5.add(Float.valueOf(fArr4[i10]));
                                        arrayList6.add(Float.valueOf(fArr3[i10]));
                                        arrayList7.add(Float.valueOf(fArr[i10]));
                                    }
                                    i10++;
                                    f40 = f2;
                                }
                                PoseTrack_ATPsxy9L.rDKpR1(tOx3m, arrayList5, arrayList6, arrayList7, fArr, f39);
                                DataModel_ghIqyIBc ghiqyibc = arrayList5.size() < 2 ? null : new DataModel_ghIqyIBc(BVWVeKmIb.yAWRFT8N(arrayList5), BVWVeKmIb.yAWRFT8N(arrayList6), BVWVeKmIb.yAWRFT8N(arrayList7));
                                if (ghiqyibc != null) {
                                    arrayList4.add(PoseTrack_ATPsxy9L.YjE2wtb2((float[]) ghiqyibc.ADIKda, (float[]) ghiqyibc.AAWjF6fH, (float[]) ghiqyibc.QVd7WzeM, false, CaRhJh14));
                                }
                            } else {
                                tOx3m = tOx3m2;
                                fArr = fArr2;
                            }
                            f37 += f36;
                            tOx3m2 = tOx3m;
                            fArr2 = fArr;
                        }
                        i = 2;
                        iterable = arrayList4;
                        for (float[] fArr5 : iterable) {
                            if (fArr5.length >= 6) {
                                f6rOkeW.AAWjF6fH(fArr5[0], fArr5[1]);
                                for (int i11 = i; i11 < fArr5.length; i11 += 2) {
                                    f6rOkeW.ADIKda(fArr5[i11], fArr5[i11 + 1]);
                                }
                                f6rOkeW.UgSSdblux();
                            }
                        }
                        i3scfw2 = i3scfw;
                        w1oFEcp8 = f;
                        it2 = it;
                    }
                }
            }
            i = 2;
            while (r0.hasNext()) {
            }
            i3scfw2 = i3scfw;
            w1oFEcp8 = f;
            it2 = it;
        }
        return f6rOkeW;
    }

    public static final ob1 VIhQS3(Object obj, Object obj2) {
        ob1 ob1Var = (ob1) obj;
        ob1 ob1Var2 = (ob1) obj2;
        if (!ob1Var2.isEmpty()) {
            if (!ob1Var.ADIKda) {
                if (ob1Var.isEmpty()) {
                    ob1Var = new ob1();
                } else {
                    ob1 ob1Var3 = new ob1(ob1Var);
                    ob1Var3.ADIKda = true;
                    ob1Var = ob1Var3;
                }
            }
            ob1Var.whjgU();
            if (!ob1Var2.isEmpty()) {
                ob1Var.putAll(ob1Var2);
            }
        }
        return ob1Var;
    }

    public static boolean VqSO4Lt(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return EffectDef_kpF3wsvz.efpUr(FrFCZD.KGq6Kc274(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static float[] YjE2wtb2(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        float[] lfEweIeJ = lfEweIeJ(map);
        float f5 = (lfEweIeJ[0] * lfEweIeJ[3]) - (lfEweIeJ[2] * lfEweIeJ[1]);
        if (Math.abs(f5) < 1.0E-6f || Math.abs(f5) > Float.MAX_VALUE) {
            return null;
        }
        float f6 = lfEweIeJ[3] / f5;
        float UI_f7 = (-lfEweIeJ[1]) / f5;
        float f8 = (-lfEweIeJ[2]) / f5;
        float Ads_f9 = lfEweIeJ[0] / f5;
        DataModel_yluye QVd7WzeM = QVd7WzeM(map, f, f2);
        float floatValue = ((Number) QVd7WzeM.ADIKda).floatValue();
        float floatValue2 = ((Number) QVd7WzeM.AAWjF6fH).floatValue();
        DataModel_yluye IexGxNR = IexGxNR(map, f, f2, f3, f4);
        float floatValue3 = ((Number) IexGxNR.ADIKda).floatValue();
        float floatValue4 = ((Number) IexGxNR.AAWjF6fH).floatValue();
        return new float[]{f6, UI_f7, TimelineKeyframeEngine.ezDzCv6, f8, Ads_f9, TimelineKeyframeEngine.ezDzCv6, floatValue - ((f8 * floatValue4) + (f6 * floatValue3)), floatValue2 - ((floatValue4 * Ads_f9) + (floatValue3 * UI_f7)), 1.0f};
    }

    public static final PKZt48 efpUr() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.WbSunny", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(6.76f, 4.84f);
        ol8hshfc.ADIKda(-1.8f, -1.79f);
        ol8hshfc.ADIKda(-1.41f, 1.41f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 1.79f, 1.79f, 1.42f, -1.41f);
        ol8hshfc.AAWjF6fH(4.0f, 10.5f);
        ol8hshfc.pCMOplmOO(1.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 0.55f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.pCMOplmOO(11.0f, 3.5f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 0.55f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.45f, 4.46f);
        ol8hshfc.ADIKda(-1.41f, -1.41f);
        ol8hshfc.ADIKda(-1.79f, 1.79f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 1.41f, 1.41f, 1.79f, -1.79f);
        ol8hshfc.AAWjF6fH(17.24f, 18.16f);
        ol8hshfc.ADIKda(1.79f, 1.8f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.8f, -1.79f, -1.4f, 1.4f);
        ol8hshfc.AAWjF6fH(20.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 5.5f);
        ol8hshfc.l844Z(-3.31f, TimelineKeyframeEngine.ezDzCv6, -6.0f, 2.69f, -6.0f, 6.0f);
        ol8hshfc.ETXmI(2.69f, 6.0f, 6.0f, 6.0f);
        ol8hshfc.ETXmI(6.0f, -2.69f, 6.0f, -6.0f);
        ol8hshfc.ETXmI(-2.69f, -6.0f, -6.0f, -6.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(11.0f, 22.45f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 19.5f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.95f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.55f, 18.54f);
        ol8hshfc.ADIKda(1.41f, 1.41f);
        ol8hshfc.ADIKda(1.79f, -1.8f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.41f, -1.41f, -1.79f, 1.8f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static final void ezDzCv6(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Skjdi skjdi;
        Object obj;
        eCD0vO1o ecd0vo1o;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(352752393);
        int i2 = 4;
        int i3 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            bBuM7W7Q bbum7w7q = (bBuM7W7Q) gkvO8DQb.AAWjF6fH.getValue();
            if (bbum7w7q == null) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i2);
                    return;
                }
                return;
            }
            ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                skjdi = null;
                if (!l3yuamda6.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = l3yuamda6.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, bbum7w7q.f6rOkeW)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw = (wrznDVW) obj;
            fGWhN ezDzCv6 = (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(bbum7w7q.whjgU);
            if (wrzndvw == null || ezDzCv6 == null) {
                a9wpCYS.rinpGNjq6(-938169482);
                boolean ADIKda2 = a9wpCYS.ADIKda(gkvO8DQb) | a9wpCYS.HFMOOd6dn(bbum7w7q);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new EoC7Goa(gkvO8DQb, bbum7w7q, skjdi, i4);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, bbum7w7q);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 5);
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(-940047431);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.QsFrG(-307351939, bbum7w7q);
            whjgU(wcEWMG, gkvO8DQb, wrzndvw, ezDzCv6, a9wpCYS, i3 & Token.VAR);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS.v1apS();
        if (v1apS3 != null) {
            v1apS3.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 6);
        }
    }

    public static final DataModel_ku1nCC8J j8bBm6Bc() {
        return new DataModel_ku1nCC8J();
    }

    public static final bcOBOeMNL jFnKp(Object obj, Object obj2, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        boolean ADIKda2 = a9wpCYS.ADIKda(hZG6iE9);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == ss1Var) {
            NypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 1);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, obj2);
        return bcoboemnl;
    }

    public static String kYyJL6z(int i, int i2, String str) {
        if (i < 0) {
            return PoseTrack_m6rBuRHqC.AAWjF6fH("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return PoseTrack_m6rBuRHqC.AAWjF6fH("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
        return null;
    }

    public static final void l844Z(uxoGxbTU uxogxbtu, dLG4I dlg4i, boolean Ads_z, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        tkGRjv tkgrjv;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        uxogxbtu.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        a9wpCYS2.tGbU5au(-1419241023);
        int i2 = i | (a9wpCYS2.l844Z(uxogxbtu.ordinal()) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n3) ? 131072 : Parser.ARGC_LIMIT) | 1572864;
        if (a9wpCYS2.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(EffectDef_merbN6e.qLct9R1Ik(a9wpCYS2, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f)), 56.0f);
            long j = XcKdE5p6S.QVd7WzeM;
            tkGRjv tkgrjv2 = EffectDef_vg0.l844Z;
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO, j, tkgrjv2), 4.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 pKZt48 = (PKZt48) jW6AA4Gg.UgSSdblux.getValue();
            String cuyukJgsw = clntcv2m.cuyukJgsw();
            if (uxogxbtu == uxoGxbTU.ADIKda) {
                tkgrjv = tkgrjv2;
                z2 = true;
            } else {
                tkgrjv = tkgrjv2;
                z2 = false;
            }
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = new NDgmBkj(dlg4i, 26);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            tkGRjv tkgrjv3 = tkgrjv;
            ul9uLJUM(6, a9wpCYS2, (OeH2scV0n) NypfFTf, pKZt48, cuyukJgsw, z2);
            PKZt48 pCMOplmOO2 = EffectDef_GrA1D9F.pCMOplmOO();
            String hwtiy2jFx = clntcv2m.hwtiy2jFx();
            boolean z3 = uxogxbtu == uxoGxbTU.AAWjF6fH;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new NDgmBkj(dlg4i, 27);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            ul9uLJUM(6, a9wpCYS2, (OeH2scV0n) NypfFTf2, pCMOplmOO2, hwtiy2jFx, z3);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 1.0f), 24.0f), XcKdE5p6S.rGxYDgGQl, tkgrjv3), a9wpCYS2, 6);
            ul9uLJUM(((i2 << 3) & 7168) | 24582, a9wpCYS2, oeH2scV0n, EffectDef_t4HKSl2w.ADIKda(), clntcv2m.zvVt8V1ny(), Ads_z);
            a9wpCYS2 = a9wpCYS;
            ul9uLJUM(27654, a9wpCYS2, oeH2scV0n2, EffectDef_AzTh91e.nccOKIk2y(), clntcv2m.cW5EbA(), false);
            ul9uLJUM(3078 | ((i2 >> 3) & 57344), a9wpCYS2, oeH2scV0n3, EffectDef_SzY3wFc.v1apS(), clntcv2m.omWECnm3(), false);
            a9wpCYS2.VqSO4Lt(true);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ezmZP4ul(uxogxbtu, dlg4i, Ads_z, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, xxxbs82, i);
        }
    }

    public static float[] lfEweIeJ(Map map) {
        map.getClass();
        DataModel_yluye vnhhF08tq = vnhhF08tq(map);
        float floatValue = ((Number) vnhhF08tq.ADIKda).floatValue();
        float floatValue2 = ((Number) vnhhF08tq.AAWjF6fH).floatValue();
        float tan = ((float) Math.tan(Math.toRadians(EffectDef_p54LN8d.j8bBm6Bc(ABtCvv(map, "skew", TimelineKeyframeEngine.ezDzCv6), -85.0f, 85.0f)))) * (-1.0f);
        double radians = Math.toRadians(ABtCvv(map, "skewAxis", TimelineKeyframeEngine.ezDzCv6));
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float f = tan * cos;
        float f2 = 1.0f - (f * sin);
        float f3 = f * cos;
        float f4 = (-tan) * sin * sin;
        float wG8XtF = v9PYFr2V.wG8XtF(tan, sin, cos, 1.0f);
        double radians2 = Math.toRadians(ABtCvv(map, "rotation", TimelineKeyframeEngine.ezDzCv6));
        float cos2 = (float) Math.cos(radians2);
        float sin2 = (float) Math.sin(radians2);
        return new float[]{((cos2 * f2) - (sin2 * f4)) * floatValue, ((f4 * cos2) + (f2 * sin2)) * floatValue, ((cos2 * f3) - (sin2 * wG8XtF)) * floatValue2, ((cos2 * wG8XtF) + (sin2 * f3)) * floatValue2};
    }

    public static Intent nRQYckxJL(String str, String str2, String str3, HashMap hashMap) {
        Intent intent = new Intent("android.intent.action.VIEW", vm8bbaTX(str, str2, hashMap));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    public static final fu4co nccOKIk2y(QM13DLl5f qM13DLl5f, int i) {
        z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        if (z3u0ir.f6rOkeW.AAWjF6fH.length() != 0) {
            int ul9uLJUM = k7lr2i.ul9uLJUM(i);
            if ((i != 0 && ul9uLJUM == k7lr2i.ul9uLJUM(i - 1)) || (i != z3u0ir.f6rOkeW.AAWjF6fH.length() && ul9uLJUM == k7lr2i.ul9uLJUM(i + 1))) {
                return qM13DLl5f.f6rOkeW(i);
            }
        }
        return qM13DLl5f.pCMOplmOO(i);
    }

    public static final bcOBOeMNL nxY6Wnl(Object obj, PoseTrack_A9wpCYS a9wpCYS) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        bcoboemnl.setValue(obj);
        return bcoboemnl;
    }

    public static void pCMOplmOO(int i, int i2) {
        String AAWjF6fH2;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                AAWjF6fH2 = PoseTrack_m6rBuRHqC.AAWjF6fH("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
                    return;
                }
                AAWjF6fH2 = PoseTrack_m6rBuRHqC.AAWjF6fH("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(AAWjF6fH2);
        }
    }

    public static final vu2EyTO qLct9R1Ik() {
        GLRender_lv1 lv1Var = jvggMH0.whjgU;
        vu2EyTO vu2eyto = (vu2EyTO) lv1Var.get();
        if (vu2eyto != null) {
            return vu2eyto;
        }
        vu2EyTO vu2eyto2 = new vu2EyTO(new sIBPr[0]);
        lv1Var.j8bBm6Bc(vu2eyto2);
        return vu2eyto2;
    }

    public static int rDKpR1(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.JOIN;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        int j8bBm6Bc = (int) EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        if (j8bBm6Bc != 0) {
            return j8bBm6Bc != 2 ? 1 : 2;
        }
        return 0;
    }

    public static final RYpepIW rGxYDgGQl(OeH2scV0n oeH2scV0n, MQJI7Wx mQJI7Wx) {
        GLRender_lv1 lv1Var = jvggMH0.f6rOkeW;
        return new RYpepIW(oeH2scV0n, mQJI7Wx);
    }

    public static final RYpepIW rj2oTU(OeH2scV0n oeH2scV0n) {
        GLRender_lv1 lv1Var = jvggMH0.f6rOkeW;
        return new RYpepIW(oeH2scV0n, null);
    }

    public static float[] u7AVZt5(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        float[] lfEweIeJ = lfEweIeJ(map);
        DataModel_yluye QVd7WzeM = QVd7WzeM(map, f, f2);
        float floatValue = ((Number) QVd7WzeM.ADIKda).floatValue();
        float floatValue2 = ((Number) QVd7WzeM.AAWjF6fH).floatValue();
        DataModel_yluye IexGxNR = IexGxNR(map, f, f2, f3, f4);
        float floatValue3 = ((Number) IexGxNR.ADIKda).floatValue();
        float floatValue4 = ((Number) IexGxNR.AAWjF6fH).floatValue();
        float f5 = lfEweIeJ[0];
        float f6 = lfEweIeJ[1];
        float UI_f7 = lfEweIeJ[2];
        float f8 = lfEweIeJ[3];
        return new float[]{f5, f6, TimelineKeyframeEngine.ezDzCv6, UI_f7, f8, TimelineKeyframeEngine.ezDzCv6, floatValue3 - ((UI_f7 * floatValue2) + (f5 * floatValue)), floatValue4 - ((floatValue2 * f8) + (floatValue * f6)), 1.0f};
    }

    public static final NkUGF udFZ2CUi(OeH2scV0n oeH2scV0n) {
        return new NkUGF(1, new Uh7pZ(oeH2scV0n, null));
    }

    public static final void ul9uLJUM(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        int i2;
        a9wpCYS.tGbU5au(-1364130781);
        int i3 = i & 6;
        PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
        if (i3 == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(jBDvxFC) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-612080357, new PoseTrack_aDsHfHm5X(pKZt48, str, Ads_z, 7), a9wpCYS);
            xxxBs8 ezDzCv6 = K1RHrz.ezDzCv6(jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true), 1.0f);
            boolean z2 = (i2 & 7168) == 2048;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tWZdrgNAJ(17, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_smRyB1C.pCMOplmOO(ABtCvv, str, oeH2scV0n, PoseTrack_JJERC.f6rOkeW(ezDzCv6, false, (dLG4I) NypfFTf), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, a9wpCYS, ((i2 >> 3) & Token.DOT) | 6 | ((i2 >> 6) & 896), 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new keItQ(pKZt48, str, Ads_z, oeH2scV0n, i, 5);
        }
    }

    public static void v1apS(GH189hEdB gH189hEdB, QM13DLl5f qM13DLl5f, long j, long j2, float f, AE05qdu aE05qdu, int i, int i2) {
        long j3 = (i2 & 2) != 0 ? FLGa5.yzolvGg : j;
        float f2 = (i2 & 8) != 0 ? Float.NaN : f;
        AE05qdu aE05qdu2 = (i2 & 64) != 0 ? null : aE05qdu;
        int i3 = (i2 & Token.CATCH) != 0 ? 3 : i;
        lgwbZ1J lgwbz1j = qM13DLl5f.f6rOkeW.whjgU.f6rOkeW;
        PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
        YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
        if (aE05qdu2 == null) {
            aE05qdu2 = lgwbz1j.K9OlLG;
        }
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            LyrUgTu(ucrh6me, qM13DLl5f);
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            k9aSAXlAz k9asaxlaz = qM13DLl5f.f6rOkeW.whjgU;
            GzURhGOF whjgU = k9asaxlaz.f6rOkeW.f6rOkeW.whjgU();
            if (whjgU == null || j3 != 16) {
                AE05qdu aE05qdu3 = aE05qdu2;
                aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
                if (j3 == 16) {
                    j3 = k9asaxlaz.ezDzCv6();
                }
                k7lr2i.ADIKda(rGxYDgGQl, EffectShapeDefinitions.yzolvGg(j3, f2), pjpjxCns, yTBtfvRE4, aE05qdu3, i3);
            } else {
                aj7olK rGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
                if (Float.isNaN(f2)) {
                    f2 = k9asaxlaz.whjgU();
                }
                k7lr2i.AAWjF6fH(rGxYDgGQl2, whjgU, f2, pjpjxCns, yTBtfvRE4, aE05qdu2, i3);
            }
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        } catch (Throwable th) {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
            throw th;
        }
    }

    public static Uri vm8bbaTX(String str, String str2, HashMap hashMap) {
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            if (!str3.equals("id") && !str3.equals("referrer")) {
                appendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
            }
        }
        return appendQueryParameter.build();
    }

    public static DataModel_yluye vnhhF08tq(Map map) {
        map.getClass();
        float ABtCvv = ABtCvv(map, "scale", 1.0f);
        return new DataModel_yluye(Float.valueOf(ABtCvv(map, "uniformScale", 1.0f) >= 0.5f ? ABtCvv : ABtCvv(map, "scaleWidth", 1.0f)), Float.valueOf(ABtCvv));
    }

    public static float w1oFEcp8(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.STROKE_WIDTH;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        return (j8bBm6Bc <= TimelineKeyframeEngine.ezDzCv6 || (i3scfw.l844Z >>> 24) == 0) ? TimelineKeyframeEngine.ezDzCv6 : j8bBm6Bc;
    }

    public static boolean wDcZsq(Map map) {
        map.getClass();
        return ABtCvv(map, "mode", TimelineKeyframeEngine.ezDzCv6) >= 0.5f;
    }

    public static float wG8XtF(I3SCFW i3scfw) {
        float f;
        i3scfw.getClass();
        float w1oFEcp8 = w1oFEcp8(i3scfw) * (i3scfw.ADIKda ? 2.0f : 1.0f);
        if (w1oFEcp8 > TimelineKeyframeEngine.ezDzCv6) {
            float f2 = w1oFEcp8 / 2.0f;
            float f3 = rDKpR1(i3scfw) == 0 ? 4.0f * f2 : f2;
            if (yzolvGg(i3scfw) == 2) {
                f3 = Math.max(f3, f2 * ((float) Math.sqrt(2.0d)));
            }
            f = f3 + 1.0f;
        } else {
            f = 0.0f;
        }
        float[] wG8XtF = EffectDef_mkhcLAB.wG8XtF(i3scfw.f6rOkeW);
        if (wG8XtF == null) {
            return f;
        }
        float IexGxNR = Timeline_vOY1MgJ.IexGxNR(-wG8XtF[0], -wG8XtF[1], wG8XtF[2] - i3scfw.whjgU, wG8XtF[3] - i3scfw.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        return IexGxNR > TimelineKeyframeEngine.ezDzCv6 ? f + IexGxNR : f;
    }

    public static final bcOBOeMNL wZgCypW(w53NJuo74 w53njuo74, PoseTrack_A9wpCYS a9wpCYS) {
        Object value = w53njuo74.getValue();
        eNIMli enimli = eNIMli.ADIKda;
        boolean ADIKda2 = a9wpCYS.ADIKda(enimli) | a9wpCYS.ADIKda(w53njuo74);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new eC9x0(enimli, w53njuo74, null, 12);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return HyZdy(value, w53njuo74, enimli, (HZG6iE9) NypfFTf, a9wpCYS, 0);
    }

    public static final void whjgU(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, fGWhN fgwhn, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str = wrzndvw.f6rOkeW;
        String str2 = fgwhn.f6rOkeW;
        a9wpCYS.tGbU5au(-1155064711);
        int i2 = 2;
        int i3 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(fgwhn) ? 2048 : 1024);
        byte Ads_b = 0;
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn = ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            DataModel_ku1nCC8J ku1ncc8j = wcEWMG.f6rOkeW;
            int i5 = ((xIoW1C) wcEWMG.pCMOplmOO.getValue()).f6rOkeW;
            kzQZc ADIKda2 = EffectDef_FnJjO.ADIKda(ku1ncc8j, str, str2, true, i5);
            kzQZc ADIKda3 = EffectDef_FnJjO.ADIKda(ku1ncc8j, str, str2, false, i5);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = Nz1TwXGk(Boolean.valueOf(ADIKda2.whjgU > 0 || ADIKda3.whjgU == 0));
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            if (!((Boolean) bcoboemnl.getValue()).booleanValue()) {
                ADIKda2 = ADIKda3;
            }
            boolean Ads_z = gkvO8DQb.f6rOkeW() != null;
            boolean ADIKda4 = a9wpCYS.ADIKda(gkvO8DQb);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new fwjMbrFke(gkvO8DQb, i2);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf3;
            kzQZc kzqzc = ADIKda2;
            EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-1309332287, new PoseTrack_ifOu1Z(kzqzc, Ads_z, oeH2scV0n, wcEWMG, wrzndvw, fgwhn, clntcv2m, adiWBdA, bcoboemnl), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-882777789, new CxhWm2f8(oeH2scV0n, clntcv2m, 17, Ads_b), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-456223291, new anaFe(clntcv2m, fgwhn, i4), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(1904537606, new Graphics_bERKTYS2P(clntcv2m, fgwhn, kzqzc, bcoboemnl, 23), a9wpCYS), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102435888, 0, 16020);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new R9qz2(wcEWMG, gkvO8DQb, wrzndvw, fgwhn, i, 2);
        }
    }

    public static int yzolvGg(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.CAP;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        int j8bBm6Bc = (int) EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        if (j8bBm6Bc != 0) {
            return j8bBm6Bc != 2 ? 1 : 2;
        }
        return 0;
    }
}
