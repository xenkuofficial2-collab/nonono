package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.eureka.keytools.R;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Predicate;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class EffectDef_VVuLd {
    public static final h7SNN AAWjF6fH;
    public static final float ADIKda;
    public static final h7SNN ETXmI;
    public static final float HFMOOd6dn;
    public static final h7SNN K9OlLG;
    public static final MLInfer_WIy18LJq LjzdkTaiR;
    public static final DH5Fzgk LyrUgTu;
    public static final String[] O6GpiiET;
    public static final float QVd7WzeM;
    public static final h7SNN UgSSdblux;
    public static final float VqSO4Lt;
    public static PKZt48 efpUr;
    public static final MLInfer_WIy18LJq[] kYyJL6z;
    public static final h7SNN l844Z;
    public static PKZt48 nccOKIk2y;
    public static final h7SNN pCMOplmOO;
    public static final float qLct9R1Ik;
    public static final String[] rGxYDgGQl;
    public static final String[] rj2oTU;
    public static PKZt48 u7AVZt5;
    public static final MLInfer_p40 v1apS;
    public static final float wZgCypW;
    public static final float yzolvGg;
    public static final pn7NluK0v f6rOkeW = new pn7NluK0v(0);
    public static final pn7NluK0v whjgU = new pn7NluK0v(1);
    public static final Z7Ehm3 ezDzCv6 = new Z7Ehm3(18);
    public static final ba1 ul9uLJUM = new ba1("NO_OWNER", 3);

    static {
        h7SNN h7snn = h7SNN.rGxYDgGQl;
        l844Z = h7snn;
        h7SNN h7snn2 = h7SNN.K9OlLG;
        UgSSdblux = h7snn2;
        HFMOOd6dn = 0.38f;
        pCMOplmOO = h7snn2;
        ADIKda = 0.38f;
        AAWjF6fH = h7snn2;
        QVd7WzeM = 0.12f;
        ETXmI = h7snn;
        yzolvGg = 44.0f;
        LyrUgTu = DH5Fzgk.ETXmI;
        wZgCypW = 4.0f;
        K9OlLG = h7SNN.LjzdkTaiR;
        VqSO4Lt = 16.0f;
        qLct9R1Ik = 4.0f;
        rj2oTU = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
        rGxYDgGQl = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
        O6GpiiET = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
        v1apS = new MLInfer_p40(17);
        MLInfer_WIy18LJq wIy18LJq = new MLInfer_WIy18LJq("additional_video_csi", -1, 1L, true);
        LjzdkTaiR = wIy18LJq;
        kYyJL6z = new MLInfer_WIy18LJq[]{wIy18LJq};
    }

    public static I3SCFW A05T2PMh(I3SCFW i3scfw, xDn4fNikm xdn4fnikm, kyNQXH7st kynqxh7st) {
        xdn4fnikm.getClass();
        List list = i3scfw.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            if (i == xdn4fnikm.f6rOkeW) {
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
                    if (i3 == xdn4fnikm.whjgU) {
                        vlqFMIt = VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, kynqxh7st, 63);
                    }
                    arrayList2.add(vlqFMIt);
                    i3 = i4;
                }
                tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2);
            }
            arrayList.add(tIe1hOChq);
            i = i2;
        }
        return I3SCFW.f6rOkeW(i3scfw, arrayList, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022);
    }

    public static final Object AAWjF6fH(HZG6iE9 hZG6iE9, Skjdi skjdi) {
        KnM3GT knM3GT = new KnM3GT(skjdi, skjdi.getContext());
        return EffectDef_b7.YjE2wtb2(knM3GT, knM3GT, hZG6iE9);
    }

    public static final Object ABtCvv(URTwCe9Pt uRTwCe9Pt, Object obj, Object obj2, HZG6iE9 hZG6iE9, Skjdi skjdi) {
        Object invoke;
        Object tGbU5au = EffectDef_dw.tGbU5au(uRTwCe9Pt, obj2);
        try {
            Fxdlz fxdlz = new Fxdlz(skjdi, uRTwCe9Pt);
            if (hZG6iE9 == null) {
                invoke = EffectDef_ahYTF0COw.nRQYckxJL(hZG6iE9, obj, fxdlz);
            } else {
                GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
                invoke = hZG6iE9.invoke(obj, fxdlz);
            }
            EffectDef_dw.nRQYckxJL(uRTwCe9Pt, tGbU5au);
            if (invoke == cHVQD.ADIKda) {
                skjdi.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            EffectDef_dw.nRQYckxJL(uRTwCe9Pt, tGbU5au);
            throw th;
        }
    }

    public static final void ADIKda(int i) {
        if (i >= 1) {
            return;
        }
        MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "Expected positive parallelism level, but got "));
    }

    public static final String BeCsUfuE(byte[] bArr) {
        if (bArr.length >= 8 && Arrays.equals(vgE25n5N.rinpGNjq6(bArr, 0, 8), new byte[]{-119, 80, 78, 71, 13, 10, 26, 10})) {
            return "png";
        }
        if (bArr.length >= 3 && bArr[0] == -1 && bArr[1] == -40 && bArr[2] == -1) {
            return "jpg";
        }
        if (bArr.length >= 12 && T2AXuk0.Nz1TwXGk(0, 4, 4, bArr).equals("RIFF") && T2AXuk0.Nz1TwXGk(8, 12, 4, bArr).equals("WEBP")) {
            return "webp";
        }
        if (bArr.length >= 14 && bArr[0] == 66 && bArr[1] == 77) {
            return "bmp";
        }
        throw new ryLm9ErVE(ODAl9zR2E.K9OlLG, null, null, 6);
    }

    public static final ArrayList DeqBrqJkz(MEA2YiI mEA2YiI, List list) {
        float f = mEA2YiI.whjgU;
        float f2 = mEA2YiI.ezDzCv6;
        List<TIe1hOChq> tGbU5au = EffectDef_wUzRf.tGbU5au(list, -f, -f2);
        int i = 10;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(tGbU5au, 10));
        for (TIe1hOChq tIe1hOChq : tGbU5au) {
            List<VlqFMIt> list2 = tIe1hOChq.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, i));
            for (VlqFMIt vlqFMIt : list2) {
                kyNQXH7st kynqxh7st = vlqFMIt.HFMOOd6dn;
                if (kynqxh7st != null) {
                    WEjjVK wEjjVK = kynqxh7st.whjgU;
                    float f3 = wEjjVK.f6rOkeW;
                    float f4 = wEjjVK.ezDzCv6;
                    float f5 = (f4 * TimelineKeyframeEngine.ezDzCv6) + (f3 * 1.0f);
                    float f6 = wEjjVK.whjgU;
                    float UI_f7 = wEjjVK.ul9uLJUM;
                    vlqFMIt = VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, kyNQXH7st.f6rOkeW(kynqxh7st, new WEjjVK(f5, (UI_f7 * TimelineKeyframeEngine.ezDzCv6) + (f6 * 1.0f), (f4 * 1.0f) + (f3 * TimelineKeyframeEngine.ezDzCv6), (1.0f * UI_f7) + (TimelineKeyframeEngine.ezDzCv6 * f6), (f4 * f2) + (f3 * f) + wEjjVK.l844Z, (UI_f7 * f2) + (f6 * f) + wEjjVK.UgSSdblux)), 63);
                }
                arrayList2.add(vlqFMIt);
            }
            arrayList.add(TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2));
            i = 10;
        }
        return arrayList;
    }

    public static final Double ETXmI(String str, HashMap hashMap) {
        Double wG8XtF;
        String str2 = (String) hashMap.get(str);
        if (str2 == null || (wG8XtF = HmzFimK.wG8XtF(str2)) == null || Math.abs(wG8XtF.doubleValue()) > Double.MAX_VALUE) {
            return null;
        }
        return wG8XtF;
    }

    public static final long EdgpIq(long j, long j2) {
        int ul9uLJUM2;
        int UgSSdblux2 = daAp3zg.UgSSdblux(j);
        int l844Z2 = daAp3zg.l844Z(j);
        if ((daAp3zg.UgSSdblux(j2) < daAp3zg.l844Z(j)) && (daAp3zg.UgSSdblux(j) < daAp3zg.l844Z(j2))) {
            if ((daAp3zg.UgSSdblux(j2) <= daAp3zg.UgSSdblux(j)) && (daAp3zg.l844Z(j) <= daAp3zg.l844Z(j2))) {
                UgSSdblux2 = daAp3zg.UgSSdblux(j2);
                l844Z2 = UgSSdblux2;
            } else {
                if ((daAp3zg.UgSSdblux(j) <= daAp3zg.UgSSdblux(j2)) && (daAp3zg.l844Z(j2) <= daAp3zg.l844Z(j))) {
                    ul9uLJUM2 = daAp3zg.ul9uLJUM(j2);
                } else {
                    int UgSSdblux3 = daAp3zg.UgSSdblux(j2);
                    if (UgSSdblux2 >= daAp3zg.l844Z(j2) || UgSSdblux3 > UgSSdblux2) {
                        l844Z2 = daAp3zg.UgSSdblux(j2);
                    } else {
                        UgSSdblux2 = daAp3zg.UgSSdblux(j2);
                        ul9uLJUM2 = daAp3zg.ul9uLJUM(j2);
                    }
                }
                l844Z2 -= ul9uLJUM2;
            }
        } else if (l844Z2 > daAp3zg.UgSSdblux(j2)) {
            UgSSdblux2 -= daAp3zg.ul9uLJUM(j2);
            ul9uLJUM2 = daAp3zg.ul9uLJUM(j2);
            l844Z2 -= ul9uLJUM2;
        }
        return PoseTrack_ATPsxy9L.HFMOOd6dn(UgSSdblux2, l844Z2);
    }

    public static String HFMOOd6dn(boolean Ads_z) {
        return Ads_z ? "1" : "0";
    }

    public static final void HyZdy(List list, LinkedHashSet linkedHashSet, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            String str2 = wrzndvw.AAWjF6fH;
            String str3 = wrzndvw.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(str2, str) && linkedHashSet.add(str3) && (wrzndvw.ul9uLJUM instanceof WqvhZ9)) {
                HyZdy(list, linkedHashSet, str3);
            }
        }
    }

    public static int IexGxNR(float f) {
        return ModelVideoImportPipeline.JYycKj((Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, 1.0f, 100.0f) : 12.0f) * 10.0f) * 100000;
    }

    public static final boolean JDp16(umLoksz umloksz) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) umloksz.wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            return lbpc7rgt0.whjgU();
        }
        return true;
    }

    public static final boolean K9OlLG(VlqFMIt vlqFMIt, VlqFMIt vlqFMIt2) {
        return Math.abs(vlqFMIt.f6rOkeW - vlqFMIt2.f6rOkeW) <= 0.01f && Math.abs(vlqFMIt.whjgU - vlqFMIt2.whjgU) <= 0.01f;
    }

    public static String LjzdkTaiR(int i) {
        int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue(i / 100000.0d);
        int i2 = OR3ZV9Ue / 10;
        int i3 = OR3ZV9Ue % 10;
        if (i3 == 0) {
            return String.valueOf(i2);
        }
        return i2 + "." + i3;
    }

    public static final String LyrUgTu(String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(str2.length());
        int i = 0;
        while (i < str2.length()) {
            char charAt = str2.charAt(i);
            if (charAt == '%') {
                int i2 = i + 2;
                if (i2 >= str2.length()) {
                    return null;
                }
                int rinpGNjq6 = FrFCZD.rinpGNjq6("0123456789ABCDEF", str2.charAt(i + 1), 0, false, 6);
                int rinpGNjq62 = FrFCZD.rinpGNjq6("0123456789ABCDEF", str2.charAt(i2), 0, false, 6);
                if (rinpGNjq6 < 0 || rinpGNjq62 < 0) {
                    return null;
                }
                arrayList.add(Byte.valueOf((byte) (rinpGNjq62 | (rinpGNjq6 << 4))));
                i += 3;
            } else {
                if (!vnhhF08tq(charAt)) {
                    return null;
                }
                arrayList.add(Byte.valueOf((byte) charAt));
                i++;
            }
        }
        return new String(BVWVeKmIb.GzHHoVv(arrayList), ePEtAg9.f6rOkeW);
    }

    public static void NypfFTf(Context context, ArrayList arrayList) {
        context.getClass();
        try {
            JSONArray jSONArray = new JSONArray();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x1tKun x1tkun = (x1tKun) obj;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", x1tkun.l844Z);
                jSONObject.put("name", x1tkun.f6rOkeW);
                jSONObject.put("fps", x1tkun.whjgU);
                jSONObject.put("ratio", x1tkun.ezDzCv6);
                jSONObject.put("resolution", x1tkun.ul9uLJUM);
                jSONObject.put("createdAt", x1tkun.UgSSdblux);
                jSONObject.put("lastModified", x1tkun.HFMOOd6dn);
                jSONArray.put(jSONObject);
            }
            File file = new File(context.getFilesDir(), "projects.json");
            String jSONArray2 = jSONArray.toString();
            jSONArray2.getClass();
            EffectDef_AzTh91e.tGbU5au(file, jSONArray2);
        } catch (Exception unused) {
        }
    }

    public static List Nz1TwXGk(Context context) {
        context.getClass();
        List list = (List) EffectDef_AzTh91e.w1oFEcp8(new File(context.getFilesDir(), "projects.json"), new lAMYYDs(2));
        return list == null ? iSrlW8ZYG.ADIKda : list;
    }

    public static String O6GpiiET(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        for (byte Ads_b : T2AXuk0.IexGxNR(str)) {
            char c = (char) (Ads_b & 255);
            if (Ads_b < 0 || !vnhhF08tq(c)) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt((Ads_b >> 4) & 15));
                sb.append("0123456789ABCDEF".charAt(Ads_b & 15));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static final Boolean QVd7WzeM(String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return null;
        }
        int hashCode = str2.hashCode();
        if (hashCode == 48) {
            if (str2.equals("0")) {
                return Boolean.FALSE;
            }
            return null;
        }
        if (hashCode == 49 && str2.equals("1")) {
            return Boolean.TRUE;
        }
        return null;
    }

    public static List UgSSdblux(List list, Rru5O0Af7 rru5O0Af7, List list2) {
        list.getClass();
        if (rru5O0Af7.equals(eCLeP.f6rOkeW)) {
            return list;
        }
        if (rru5O0Af7.equals(rfaVvY.f6rOkeW)) {
            return list2;
        }
        if (rru5O0Af7 instanceof mgZMkFFPO) {
            mgZMkFFPO mgzmkffpo = (mgZMkFFPO) rru5O0Af7;
            TIe1hOChq tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(list, mgzmkffpo.f6rOkeW);
            if (tIe1hOChq != null) {
                int whjgU2 = tIe1hOChq.whjgU();
                int i = mgzmkffpo.whjgU;
                if (i >= 0 && i < whjgU2) {
                    List list3 = tIe1hOChq.f6rOkeW;
                    VlqFMIt vlqFMIt = (VlqFMIt) list3.get(i);
                    VlqFMIt vlqFMIt2 = (VlqFMIt) list3.get((i + 1) % list3.size());
                    float f = vlqFMIt.f6rOkeW;
                    float f2 = vlqFMIt.whjgU;
                    float f3 = vlqFMIt.l844Z + f;
                    float f4 = f2 + vlqFMIt.UgSSdblux;
                    float f5 = vlqFMIt2.f6rOkeW;
                    float f6 = f5 + vlqFMIt2.ezDzCv6;
                    float UI_f7 = vlqFMIt2.whjgU;
                    SEssj sEssj = new SEssj(f, f2, f3, f4, f6, UI_f7 + vlqFMIt2.ul9uLJUM, f5, UI_f7);
                    int i2 = mgzmkffpo.f6rOkeW;
                    int i3 = mgzmkffpo.whjgU;
                    float f8 = mgzmkffpo.ezDzCv6;
                    return (List) EffectDef_wUzRf.IexGxNR(list, new izwHodxG(f8, TimelineKeyframeEngine.ezDzCv6, sEssj.HFMOOd6dn(f8), sEssj.pCMOplmOO(mgzmkffpo.ezDzCv6), i2, i3)).ADIKda;
                }
            }
            return list2;
        }
        int i4 = 0;
        if (rru5O0Af7 instanceof ZSEMEceW) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                TIe1hOChq tIe1hOChq2 = (TIe1hOChq) obj;
                ZSEMEceW zSEMEceW = (ZSEMEceW) rru5O0Af7;
                boolean Ads_z = zSEMEceW.whjgU;
                if (i5 == zSEMEceW.f6rOkeW) {
                    List list4 = ((TIe1hOChq) list2.get(i5)).f6rOkeW;
                    VlqFMIt vlqFMIt3 = (VlqFMIt) (Ads_z ? BVWVeKmIb.K54fJgGL(list4) : BVWVeKmIb.Kw4VCW3(list4));
                    VlqFMIt vlqFMIt4 = (VlqFMIt) (Ads_z ? list4.get(1) : list4.get(oq9Xze3p.NypfFTf(list4) - 1));
                    VlqFMIt vlqFMIt5 = (VlqFMIt) (Ads_z ? BVWVeKmIb.K54fJgGL(tIe1hOChq2.f6rOkeW) : BVWVeKmIb.Kw4VCW3(tIe1hOChq2.f6rOkeW));
                    VlqFMIt f6rOkeW2 = VlqFMIt.f6rOkeW(vlqFMIt3, (vlqFMIt5.f6rOkeW + vlqFMIt3.f6rOkeW) - vlqFMIt4.f6rOkeW, (vlqFMIt5.whjgU + vlqFMIt3.whjgU) - vlqFMIt4.whjgU, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.BREAK);
                    tIe1hOChq2 = TIe1hOChq.f6rOkeW(tIe1hOChq2, Ads_z ? BVWVeKmIb.UwABhz(tIe1hOChq2.f6rOkeW, Timeline_xc1.LjzdkTaiR(f6rOkeW2)) : BVWVeKmIb.Iae6nVod2(tIe1hOChq2.f6rOkeW, f6rOkeW2), false, 2);
                }
                arrayList.add(tIe1hOChq2);
                i5 = i6;
            }
            return arrayList;
        }
        if (rru5O0Af7 instanceof FfNy6fF) {
            FfNy6fF ffNy6fF = (FfNy6fF) rru5O0Af7;
            return EffectDef_wUzRf.v1apS(list, new xDn4fNikm(ffNy6fF.f6rOkeW, ffNy6fF.whjgU));
        }
        if (rru5O0Af7 instanceof Ow46a) {
            ArrayList arrayList2 = new ArrayList(list);
            int i7 = ((Ow46a) rru5O0Af7).f6rOkeW;
            arrayList2.add(i7, list2.get(i7));
            return arrayList2;
        }
        if (rru5O0Af7 instanceof rSZzFFP6) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                int Ads_i8 = i4 + 1;
                if (i4 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                if (i4 != ((rSZzFFP6) rru5O0Af7).f6rOkeW) {
                    arrayList3.add(obj2);
                }
                i4 = Ads_i8;
            }
            return arrayList3;
        }
        if (!(rru5O0Af7 instanceof YE3AnIP)) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        YE3AnIP yE3AnIP = (YE3AnIP) rru5O0Af7;
        int UI_i9 = yE3AnIP.f6rOkeW;
        boolean z2 = yE3AnIP.whjgU;
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (Object obj3 : list) {
            int i10 = i4 + 1;
            if (i4 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq3 = (TIe1hOChq) obj3;
            if (i4 == UI_i9) {
                tIe1hOChq3 = TIe1hOChq.f6rOkeW(tIe1hOChq3, null, z2, 1);
            }
            arrayList4.add(tIe1hOChq3);
            i4 = i10;
        }
        return arrayList4;
    }

    public static void UhKhm3qDn(Context context, String str) {
        str.getClass();
        List<x1tKun> Nz1TwXGk = Nz1TwXGk(context);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(Nz1TwXGk, 10));
        for (x1tKun x1tkun : Nz1TwXGk) {
            if (EffectDef_kpF3wsvz.efpUr(x1tkun.l844Z, str)) {
                x1tkun = x1tKun.f6rOkeW(x1tkun, null, 0, null, null, null, 0L, System.currentTimeMillis(), 447);
            }
            arrayList.add(x1tkun);
        }
        NypfFTf(context, arrayList);
    }

    public static l51 VIhQS3(XmlPullParser xmlPullParser, String str, String str2) {
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        do {
            String concat = str.concat(":Item");
            xmlPullParser.next();
            if (EffectDef_GrA1D9F.v1apS(xmlPullParser, concat)) {
                String concat2 = str2.concat(":Mime");
                String concat3 = str2.concat(":Semantic");
                String concat4 = str2.concat(":Length");
                String concat5 = str2.concat(":Padding");
                String LjzdkTaiR2 = EffectDef_GrA1D9F.LjzdkTaiR(xmlPullParser, concat2);
                String LjzdkTaiR3 = EffectDef_GrA1D9F.LjzdkTaiR(xmlPullParser, concat3);
                String LjzdkTaiR4 = EffectDef_GrA1D9F.LjzdkTaiR(xmlPullParser, concat4);
                String LjzdkTaiR5 = EffectDef_GrA1D9F.LjzdkTaiR(xmlPullParser, concat5);
                if (LjzdkTaiR2 == null || LjzdkTaiR3 == null) {
                    return l51.yzolvGg;
                }
                Q69FwD q69FwD = new Q69FwD(LjzdkTaiR4 != null ? Long.parseLong(LjzdkTaiR4) : 0L, LjzdkTaiR5 != null ? Long.parseLong(LjzdkTaiR5) : 0L, LjzdkTaiR2);
                int length = objArr.length;
                int i2 = i + 1;
                int ul9uLJUM2 = a41.ul9uLJUM(length, i2);
                if (ul9uLJUM2 > length) {
                    objArr = Arrays.copyOf(objArr, ul9uLJUM2);
                }
                objArr[i] = q69FwD;
                i = i2;
            }
        } while (!EffectDef_GrA1D9F.rGxYDgGQl(xmlPullParser, str.concat(":Directory")));
        return h41.LjzdkTaiR(i, objArr);
    }

    public static final boolean VqSO4Lt(TIe1hOChq tIe1hOChq, TIe1hOChq tIe1hOChq2) {
        int nextInt;
        boolean Ads_z = tIe1hOChq.whjgU;
        List list = tIe1hOChq.f6rOkeW;
        boolean z2 = tIe1hOChq2.whjgU;
        List list2 = tIe1hOChq2.f6rOkeW;
        if (Ads_z != z2 || list.size() != list2.size()) {
            return false;
        }
        Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
        if ((udFZ2CUi instanceof Collection) && ((Collection) udFZ2CUi).isEmpty()) {
            return true;
        }
        Iterator it = udFZ2CUi.iterator();
        do {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return true;
            }
            nextInt = vga4y9fVar.nextInt();
        } while (K9OlLG((VlqFMIt) list.get(nextInt), (VlqFMIt) list2.get(nextInt)));
        return false;
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = efpUr;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.OpenWith", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(10.0f, 9.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(14.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.ADIKda(-5.0f, -5.0f);
        ol8hshfc.ADIKda(-5.0f, 5.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 10.0f);
        ol8hshfc.pCMOplmOO(6.0f, 10.0f);
        ol8hshfc.pCMOplmOO(6.0f, 7.0f);
        ol8hshfc.ADIKda(-5.0f, 5.0f);
        ol8hshfc.ADIKda(5.0f, 5.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(23.0f, 12.0f);
        ol8hshfc.ADIKda(-5.0f, -5.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.ADIKda(5.0f, -5.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(14.0f, 15.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.pCMOplmOO(7.0f, 18.0f);
        ol8hshfc.ADIKda(5.0f, 5.0f);
        ol8hshfc.ADIKda(5.0f, -5.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        efpUr = whjgU2;
        return whjgU2;
    }

    public static final String efpUr(fREUByvd freubyvd, Resources resources) {
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        ve0l8Zy8R ve0l8zy8r2 = freubyvd.ul9uLJUM;
        Object HFMOOd6dn2 = ve0l8zy8r.ADIKda.HFMOOd6dn(bY4lO.whjgU);
        String str = null;
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        J0ipPBO j0ipPBO = ve0l8zy8r2.ADIKda;
        Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(bY4lO.Nz1TwXGk);
        if (HFMOOd6dn3 == null) {
            HFMOOd6dn3 = null;
        }
        nu3SKHOkG nu3skhokg = (nu3SKHOkG) HFMOOd6dn3;
        Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(bY4lO.kYyJL6z);
        if (HFMOOd6dn4 == null) {
            HFMOOd6dn4 = null;
        }
        wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn4;
        if (nu3skhokg != null) {
            int ordinal = nu3skhokg.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    if (HFMOOd6dn2 == null) {
                        HFMOOd6dn2 = resources.getString(R.string.indeterminate);
                    }
                } else if (wiscaxpx != null && wiscaxpx.f6rOkeW == 2 && HFMOOd6dn2 == null) {
                    HFMOOd6dn2 = resources.getString(R.string.state_off);
                }
            } else if (wiscaxpx != null && wiscaxpx.f6rOkeW == 2 && HFMOOd6dn2 == null) {
                HFMOOd6dn2 = resources.getString(R.string.state_on);
            }
        }
        Object HFMOOd6dn5 = j0ipPBO.HFMOOd6dn(bY4lO.j8bBm6Bc);
        if (HFMOOd6dn5 == null) {
            HFMOOd6dn5 = null;
        }
        Boolean bool = (Boolean) HFMOOd6dn5;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((wiscaxpx == null || wiscaxpx.f6rOkeW != 4) && HFMOOd6dn2 == null) {
                HFMOOd6dn2 = booleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object HFMOOd6dn6 = j0ipPBO.HFMOOd6dn(bY4lO.ezDzCv6);
        if (HFMOOd6dn6 == null) {
            HFMOOd6dn6 = null;
        }
        wmLvcBAm wmlvcbam = (wmLvcBAm) HFMOOd6dn6;
        if (wmlvcbam != null) {
            if (wmlvcbam != wmLvcBAm.ul9uLJUM) {
                if (HFMOOd6dn2 == null) {
                    PZx69Wt pZx69Wt = wmlvcbam.whjgU;
                    float f = pZx69Wt.AAWjF6fH;
                    float f2 = pZx69Wt.ADIKda;
                    float floatValue = Float.valueOf(f).floatValue() - Float.valueOf(f2).floatValue() == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : (wmlvcbam.f6rOkeW - Float.valueOf(f2).floatValue()) / (Float.valueOf(pZx69Wt.AAWjF6fH).floatValue() - Float.valueOf(f2).floatValue());
                    if (floatValue < TimelineKeyframeEngine.ezDzCv6) {
                        floatValue = 0.0f;
                    }
                    if (floatValue > 1.0f) {
                        floatValue = 1.0f;
                    }
                    HFMOOd6dn2 = resources.getString(R.string.template_percent, Integer.valueOf(floatValue == TimelineKeyframeEngine.ezDzCv6 ? 0 : floatValue == 1.0f ? 100 : EffectDef_p54LN8d.Nz1TwXGk(Math.round(floatValue * 100.0f), 1, 99)));
                }
            } else if (HFMOOd6dn2 == null) {
                HFMOOd6dn2 = resources.getString(R.string.in_progress);
            }
        }
        y2rNGlqb y2rnglqb = bY4lO.JDp16;
        if (j0ipPBO.ezDzCv6(y2rnglqb)) {
            J0ipPBO j0ipPBO2 = new fREUByvd(freubyvd.f6rOkeW, true, freubyvd.ezDzCv6, ve0l8zy8r2).QVd7WzeM().ADIKda;
            Object HFMOOd6dn7 = j0ipPBO2.HFMOOd6dn(bY4lO.f6rOkeW);
            if (HFMOOd6dn7 == null) {
                HFMOOd6dn7 = null;
            }
            Collection collection = (Collection) HFMOOd6dn7;
            if (collection == null || collection.isEmpty()) {
                Object HFMOOd6dn8 = j0ipPBO2.HFMOOd6dn(bY4lO.efpUr);
                if (HFMOOd6dn8 == null) {
                    HFMOOd6dn8 = null;
                }
                Collection collection2 = (Collection) HFMOOd6dn8;
                if (collection2 == null || collection2.isEmpty()) {
                    Object HFMOOd6dn9 = j0ipPBO2.HFMOOd6dn(y2rnglqb);
                    if (HFMOOd6dn9 == null) {
                        HFMOOd6dn9 = null;
                    }
                    CharSequence charSequence = (CharSequence) HFMOOd6dn9;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = resources.getString(R.string.state_empty);
                    }
                }
            }
            HFMOOd6dn2 = str;
        }
        return (String) HFMOOd6dn2;
    }

    public static final boolean ezDzCv6(fREUByvd freubyvd) {
        ve0l8Zy8R QVd7WzeM2 = freubyvd.QVd7WzeM();
        return !QVd7WzeM2.ADIKda.ezDzCv6(bY4lO.ADIKda);
    }

    public static HCQru4 f6rOkeW() {
        HCQru4 hCQru4 = new HCQru4(true);
        hCQru4.udFZ2CUi(null);
        return hCQru4;
    }

    public static ArrayList j8bBm6Bc(List list, List list2) {
        List list3;
        VlqFMIt vlqFMIt;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            List list4 = tIe1hOChq.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list4, 10));
            int i3 = 0;
            for (Object obj2 : list4) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                VlqFMIt vlqFMIt2 = (VlqFMIt) obj2;
                TIe1hOChq tIe1hOChq2 = (TIe1hOChq) BVWVeKmIb.rhcemTaC(list2, i);
                arrayList2.add(VlqFMIt.f6rOkeW(vlqFMIt2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (tIe1hOChq2 == null || (list3 = tIe1hOChq2.f6rOkeW) == null || (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(list3, i3)) == null) ? null : vlqFMIt.HFMOOd6dn, 63));
                i3 = i4;
            }
            arrayList.add(TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2));
            i = i2;
        }
        return arrayList;
    }

    public static String jFnKp(double d) {
        return Math.abs(d) <= Double.MAX_VALUE ? (d != Math.floor(d) || Math.abs(d) >= 1.0E15d) ? String.valueOf(d) : String.valueOf((long) d) : "0";
    }

    public static final String kYyJL6z(long j) {
        if (j < 0) {
            j = 0;
        }
        long j2 = j / 3600000;
        long j3 = (j % 3600000) / 60000;
        long j4 = (j % 60000) / 1000;
        long j5 = j % 1000;
        return j2 > 0 ? AudioDecodeAAC_Merged.LjzdkTaiR("%d:%02d:%02d.%03d", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)) : AudioDecodeAAC_Merged.LjzdkTaiR("%d:%02d.%03d", Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
    }

    public static void l844Z(Context context, x1tKun x1tkun) {
        context.getClass();
        x1tkun.getClass();
        ArrayList arrayList = new ArrayList(Nz1TwXGk(context));
        final UjCghfYW ujCghfYW = new UjCghfYW(x1tkun, 1);
        arrayList.removeIf(new Predicate() { // from class: FByxYIAz
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) UjCghfYW.this.invoke(obj)).booleanValue();
            }
        });
        arrayList.add(0, x1tkun);
        NypfFTf(context, arrayList);
    }

    public static final float lfEweIeJ(float f, float f2, float f3) {
        return v9PYFr2V.whjgU(f3, f2, f, f2);
    }

    public static final boolean nccOKIk2y(fREUByvd freubyvd) {
        Object HFMOOd6dn2 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.Nz1TwXGk);
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        nu3SKHOkG nu3skhokg = (nu3SKHOkG) HFMOOd6dn2;
        J0ipPBO j0ipPBO = freubyvd.ul9uLJUM.ADIKda;
        Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(bY4lO.kYyJL6z);
        if (HFMOOd6dn3 == null) {
            HFMOOd6dn3 = null;
        }
        wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn3;
        boolean Ads_z = nu3skhokg != null;
        Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(bY4lO.j8bBm6Bc);
        if (((Boolean) (HFMOOd6dn4 != null ? HFMOOd6dn4 : null)) == null || (wiscaxpx != null && wiscaxpx.f6rOkeW == 4)) {
            return Ads_z;
        }
        return true;
    }

    public static List nxY6Wnl(I3SCFW i3scfw, List list, long j) {
        List list2;
        List list3 = i3scfw.f6rOkeW;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AXn6vn2N) obj).VqSO4Lt != null) {
                arrayList.add(obj);
            }
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList, new H6eEapd(20));
        if (pKfbhz1.isEmpty()) {
            return list3;
        }
        if (j <= ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).AAWjF6fH) {
            list2 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).VqSO4Lt;
            list2.getClass();
        } else if (j >= ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(pKfbhz1)).AAWjF6fH) {
            list2 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(pKfbhz1)).VqSO4Lt;
            list2.getClass();
        } else {
            Iterator it = pKfbhz1.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((AXn6vn2N) it.next()).AAWjF6fH >= j) {
                    break;
                }
                i++;
            }
            AXn6vn2N aXn6vn2N = (AXn6vn2N) pKfbhz1.get(i - 1);
            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) pKfbhz1.get(i);
            AXn6vn2N f6rOkeW2 = AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2043);
            List list4 = aXn6vn2N.VqSO4Lt;
            float lfEweIeJ = DepthMeshTextureRenderer.lfEweIeJ(oq9Xze3p.w1oFEcp8(f6rOkeW2, AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, 1.0f, null, null, null, 0, null, null, null, null, 2043)), j, TimelineKeyframeEngine.ezDzCv6);
            list4.getClass();
            List list5 = aXn6vn2N2.VqSO4Lt;
            list5.getClass();
            if (udFZ2CUi(list4, list5)) {
                int i2 = 10;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                int i3 = 0;
                for (Object obj2 : list4) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    TIe1hOChq tIe1hOChq = (TIe1hOChq) obj2;
                    List list6 = tIe1hOChq.f6rOkeW;
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list6, i2));
                    int i5 = 0;
                    for (Object obj3 : list6) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        VlqFMIt vlqFMIt = (VlqFMIt) obj3;
                        VlqFMIt vlqFMIt2 = (VlqFMIt) ((TIe1hOChq) list5.get(i3)).f6rOkeW.get(i5);
                        arrayList3.add(VlqFMIt.f6rOkeW(vlqFMIt, lfEweIeJ(lfEweIeJ, vlqFMIt.f6rOkeW, vlqFMIt2.f6rOkeW), lfEweIeJ(lfEweIeJ, vlqFMIt.whjgU, vlqFMIt2.whjgU), lfEweIeJ(lfEweIeJ, vlqFMIt.ezDzCv6, vlqFMIt2.ezDzCv6), lfEweIeJ(lfEweIeJ, vlqFMIt.ul9uLJUM, vlqFMIt2.ul9uLJUM), lfEweIeJ(lfEweIeJ, vlqFMIt.l844Z, vlqFMIt2.l844Z), lfEweIeJ(lfEweIeJ, vlqFMIt.UgSSdblux, vlqFMIt2.UgSSdblux), null, 64));
                        i5 = i6;
                    }
                    arrayList2.add(TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList3, false, 2));
                    i3 = i4;
                    i2 = 10;
                }
                list2 = arrayList2;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                list2 = list4;
            }
        }
        return j8bBm6Bc(list2, list3);
    }

    public static final void pCMOplmOO(umLoksz umloksz, CancellationException cancellationException) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) umloksz.wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.f6rOkeW(cancellationException);
        } else {
            Analytics_hLre3N.QVd7WzeM(umloksz, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static byte[] qLct9R1Ik(List list) {
        byte[] bArr = new byte[1024];
        byte round = (byte) Math.round((list.isEmpty() ? 0.0f : EffectDef_p54LN8d.j8bBm6Bc(BVWVeKmIb.SVzd8(list) / list.size(), TimelineKeyframeEngine.ezDzCv6, 1.0f)) * 255.0f);
        for (int i = 0; i < 256; i++) {
            Float f = (Float) BVWVeKmIb.rhcemTaC(list, i);
            int round2 = Math.round((f != null ? EffectDef_p54LN8d.j8bBm6Bc(f.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) : 0.0f) * 65535.0f);
            int i2 = i * 4;
            bArr[i2] = (byte) (round2 >> 8);
            bArr[i2 + 1] = (byte) (round2 & 255);
            bArr[i2 + 2] = round;
            bArr[i2 + 3] = -1;
        }
        return bArr;
    }

    public static final boolean rDKpR1(wrznDVW wrzndvw) {
        List list;
        wrzndvw.getClass();
        sV0X9q sv0x9q = wrzndvw.rj2oTU;
        if (sv0x9q == null || !sv0x9q.f6rOkeW) {
            return false;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
        if ((wqvhZ9 != null ? wqvhZ9.l844Z : null) != null || (bR5hKZl9 instanceof xnXlp) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof CHcog) || (bR5hKZl9 instanceof uPkbNEF)) {
            return false;
        }
        if (sv0x9q.whjgU()) {
            return true;
        }
        FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
        if (fibivntCh == null || (list = fibivntCh.f6rOkeW) == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((kQodHQ) it.next()).UgSSdblux;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    List list3 = ((fHqyRIS) it2.next()).pCMOplmOO;
                    if (list3 == null || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (((Number) it3.next()).floatValue() != TimelineKeyframeEngine.ezDzCv6) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean rGxYDgGQl(long j, long j2) {
        return j == j2;
    }

    public static final void rj2oTU(umLoksz umloksz) {
        EffectDef_gFtJR2g0.DeqBrqJkz(umloksz.wZgCypW());
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0334 A[LOOP:3: B:23:0x0091->B:95:0x0334, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0348 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oc864eBag u7AVZt5(oc864eBag oc864ebag, ArrayList arrayList, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        tvAmOQAiJ tvamoqaij;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        H2ruV h2ruV;
        oc864eBag oc864ebag2 = oc864ebag;
        ArrayList arrayList2 = arrayList;
        List list = oc864ebag2.ezDzCv6;
        int[] iArr = oc864ebag2.whjgU;
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        int i6 = rqxaqq.ezDzCv6;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                String str = "normalTexture";
                if (((kwxop) obj).l844Z.containsKey("normalTexture")) {
                    ArrayList arrayList3 = new ArrayList();
                    int[] copyOf = Arrays.copyOf(iArr, iArr.length);
                    HashMap hashMap = new HashMap();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        WZGFILxZ1 wZGFILxZ1 = (WZGFILxZ1) it.next();
                        int size2 = arrayList2.size();
                        int Ads_i8 = 0;
                        while (Ads_i8 < size2) {
                            Object obj2 = arrayList2.get(Ads_i8);
                            Ads_i8++;
                            kwxop kwxopVar = (kwxop) obj2;
                            if (EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, wZGFILxZ1.ezDzCv6)) {
                                tvAmOQAiJ tvamoqaij2 = (tvAmOQAiJ) kwxopVar.l844Z.get(str);
                                int UI_i9 = wZGFILxZ1.f6rOkeW;
                                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(UI_i9, wZGFILxZ1.whjgU + UI_i9), 3);
                                int i10 = QsFrG.ADIKda;
                                int i11 = QsFrG.AAWjF6fH;
                                int i12 = QsFrG.QVd7WzeM;
                                if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
                                    oc864ebag2 = oc864ebag;
                                    arrayList2 = arrayList;
                                } else {
                                    while (true) {
                                        if (i10 % 1023 == 0) {
                                            oeH2scV0n.f6rOkeW();
                                        }
                                        int[] iArr2 = iArr;
                                        yLL1s yll1s = new yLL1s(0, 2, 1);
                                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                                        Iterator it2 = yll1s.iterator();
                                        while (true) {
                                            vga4y9f vga4y9fVar = (vga4y9f) it2;
                                            if (!vga4y9fVar.QVd7WzeM) {
                                                break;
                                            }
                                            arrayList4.add(Integer.valueOf(iArr2[vga4y9fVar.nextInt() + i10]));
                                        }
                                        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                                        int size3 = arrayList4.size();
                                        int i13 = 0;
                                        while (i13 < size3) {
                                            Object obj3 = arrayList4.get(i13);
                                            i13++;
                                            arrayList5.add((bLo1z0) oc864ebag2.f6rOkeW.get(((Number) obj3).intValue()));
                                            it = it;
                                            str = str;
                                        }
                                        String str2 = str;
                                        Iterator it3 = it;
                                        if (tvamoqaij2 != null) {
                                            int i14 = tvamoqaij2.whjgU;
                                            if (!arrayList5.isEmpty()) {
                                                int size4 = arrayList5.size();
                                                int i15 = 0;
                                                while (i15 < size4) {
                                                    Object obj4 = arrayList5.get(i15);
                                                    i15++;
                                                    if (((bLo1z0) obj4).ezDzCv6 == null) {
                                                        H2ruV ezDzCv62 = ((bLo1z0) arrayList5.get(1)).f6rOkeW.ezDzCv6(((bLo1z0) arrayList5.get(0)).f6rOkeW);
                                                        H2ruV ezDzCv63 = ((bLo1z0) arrayList5.get(2)).f6rOkeW.ezDzCv6(((bLo1z0) arrayList5.get(0)).f6rOkeW);
                                                        bLo1z0 blo1z0 = (bLo1z0) arrayList5.get(1);
                                                        float f = i14 == 0 ? blo1z0.l844Z : blo1z0.QVd7WzeM;
                                                        tvamoqaij = tvamoqaij2;
                                                        bLo1z0 blo1z02 = (bLo1z0) arrayList5.get(0);
                                                        float f2 = f - (i14 == 0 ? blo1z02.l844Z : blo1z02.QVd7WzeM);
                                                        bLo1z0 blo1z03 = (bLo1z0) arrayList5.get(1);
                                                        float f3 = i14 == 0 ? blo1z03.UgSSdblux : blo1z03.ETXmI;
                                                        bLo1z0 blo1z04 = (bLo1z0) arrayList5.get(0);
                                                        float f4 = f3 - (i14 == 0 ? blo1z04.UgSSdblux : blo1z04.ETXmI);
                                                        bLo1z0 blo1z05 = (bLo1z0) arrayList5.get(2);
                                                        float f5 = i14 == 0 ? blo1z05.l844Z : blo1z05.QVd7WzeM;
                                                        bLo1z0 blo1z06 = (bLo1z0) arrayList5.get(0);
                                                        float f6 = f5 - (i14 == 0 ? blo1z06.l844Z : blo1z06.QVd7WzeM);
                                                        i = i12;
                                                        bLo1z0 blo1z07 = (bLo1z0) arrayList5.get(2);
                                                        float UI_f7 = i14 == 0 ? blo1z07.UgSSdblux : blo1z07.ETXmI;
                                                        bLo1z0 blo1z08 = (bLo1z0) arrayList5.get(0);
                                                        float f8 = UI_f7 - (i14 == 0 ? blo1z08.UgSSdblux : blo1z08.ETXmI);
                                                        float Ads_f9 = (f2 * f8) - (f6 * f4);
                                                        if (Math.abs(Ads_f9) <= 1.0E-12f) {
                                                            Analytics_hLre3N.wZgCypW("Normal map needs nondegenerate UVs");
                                                            return null;
                                                        }
                                                        H2ruV ezDzCv64 = ezDzCv62.l844Z(f8).ezDzCv6(ezDzCv63.l844Z(f4));
                                                        float f10 = 1.0f / Ads_f9;
                                                        H2ruV l844Z2 = ezDzCv64.l844Z(f10);
                                                        H2ruV l844Z3 = ezDzCv63.l844Z(f2).ezDzCv6(ezDzCv62.l844Z(f6)).l844Z(f10);
                                                        int i16 = 0;
                                                        while (true) {
                                                            c = 3;
                                                            if (i16 >= 3) {
                                                                break;
                                                            }
                                                            bLo1z0 blo1z09 = (bLo1z0) arrayList5.get(i16);
                                                            if (blo1z09.ezDzCv6 != null) {
                                                                int i17 = i10 + i16;
                                                                Object obj5 = arrayList4.get(i16);
                                                                Object obj6 = hashMap.get(obj5);
                                                                if (obj6 == null) {
                                                                    arrayList3.add(blo1z09);
                                                                    Integer valueOf = Integer.valueOf(arrayList3.size() - 1);
                                                                    hashMap.put(obj5, valueOf);
                                                                    obj6 = valueOf;
                                                                }
                                                                copyOf[i17] = ((Number) obj6).intValue();
                                                                i3 = i10;
                                                                i4 = i11;
                                                                rQxAQQ.f6rOkeW(arrayList3.size(), i6, "vertices");
                                                                h2ruV = l844Z2;
                                                                i5 = i16;
                                                            } else {
                                                                i3 = i10;
                                                                i4 = i11;
                                                                H2ruV h2ruV2 = blo1z09.whjgU;
                                                                i5 = i16;
                                                                H2ruV UgSSdblux2 = l844Z2.ezDzCv6(h2ruV2.l844Z((h2ruV2.ezDzCv6 * l844Z2.ezDzCv6) + (h2ruV2.whjgU * l844Z2.whjgU) + (h2ruV2.f6rOkeW * l844Z2.f6rOkeW))).UgSSdblux();
                                                                H2ruV whjgU2 = h2ruV2.whjgU(UgSSdblux2);
                                                                h2ruV = l844Z2;
                                                                float f11 = (whjgU2.ezDzCv6 * l844Z3.ezDzCv6) + ((whjgU2.whjgU * l844Z3.whjgU) + (whjgU2.f6rOkeW * l844Z3.f6rOkeW)) < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                                                                copyOf[i3 + i5] = arrayList3.size();
                                                                arrayList3.add(bLo1z0.f6rOkeW(blo1z09, null, null, UgSSdblux2, f11, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 16371));
                                                                rQxAQQ.f6rOkeW(arrayList3.size(), i6, "vertices");
                                                            }
                                                            i16 = i5 + 1;
                                                            i11 = i4;
                                                            i10 = i3;
                                                            l844Z2 = h2ruV;
                                                        }
                                                        i2 = i11;
                                                        if (i10 != i2) {
                                                            oc864ebag2 = oc864ebag;
                                                            arrayList2 = arrayList;
                                                            iArr = iArr2;
                                                            it = it3;
                                                            str = str2;
                                                            break;
                                                        }
                                                        i10 += i;
                                                        oc864ebag2 = oc864ebag;
                                                        i11 = i2;
                                                        iArr = iArr2;
                                                        it = it3;
                                                        str = str2;
                                                        tvamoqaij2 = tvamoqaij;
                                                        i12 = i;
                                                    }
                                                }
                                            }
                                        }
                                        tvamoqaij = tvamoqaij2;
                                        i = i12;
                                        int i18 = i10;
                                        i2 = i11;
                                        c = 3;
                                        for (int i19 = 0; i19 < 3; i19++) {
                                            int i20 = i18 + i19;
                                            Object obj7 = arrayList4.get(i19);
                                            Object obj8 = hashMap.get(obj7);
                                            if (obj8 == null) {
                                                arrayList3.add(arrayList5.get(i19));
                                                obj8 = Integer.valueOf(arrayList3.size() - 1);
                                                hashMap.put(obj7, obj8);
                                            }
                                            copyOf[i20] = ((Number) obj8).intValue();
                                        }
                                        rQxAQQ.f6rOkeW(arrayList3.size(), i6, "vertices");
                                        i10 = i18;
                                        if (i10 != i2) {
                                        }
                                    }
                                }
                            } else {
                                oc864ebag2 = oc864ebag;
                                arrayList2 = arrayList;
                            }
                        }
                        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                        return null;
                    }
                    return new oc864eBag(arrayList3, copyOf, list);
                }
                oc864ebag2 = oc864ebag;
                arrayList2 = arrayList;
            }
        }
        return oc864ebag;
    }

    public static boolean udFZ2CUi(List list, List list2) {
        int nextInt;
        list.getClass();
        list2.getClass();
        if (list.size() != list2.size()) {
            return false;
        }
        Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
        if ((udFZ2CUi instanceof Collection) && ((Collection) udFZ2CUi).isEmpty()) {
            return true;
        }
        Iterator it = udFZ2CUi.iterator();
        do {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return true;
            }
            nextInt = vga4y9fVar.nextInt();
            if (((TIe1hOChq) list.get(nextInt)).whjgU != ((TIe1hOChq) list2.get(nextInt)).whjgU) {
                return false;
            }
        } while (((TIe1hOChq) list.get(nextInt)).f6rOkeW.size() == ((TIe1hOChq) list2.get(nextInt)).f6rOkeW.size());
        return false;
    }

    public static final boolean ul9uLJUM(fREUByvd freubyvd, Resources resources) {
        Object HFMOOd6dn2 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.f6rOkeW);
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        List list = (List) HFMOOd6dn2;
        return !AudioDecodeAAC_Merged.JDp16(freubyvd) && (freubyvd.ul9uLJUM.QVd7WzeM || (freubyvd.LyrUgTu() && ((list != null ? (String) BVWVeKmIb.Jtx7w0m(list) : null) != null || wG8XtF(freubyvd) != null || efpUr(freubyvd, resources) != null || nccOKIk2y(freubyvd))));
    }

    public static final String v1apS(long j) {
        if (j < 0) {
            return "—";
        }
        if (j < 1000) {
            return v9PYFr2V.pCMOplmOO(j, " B");
        }
        String[] strArr = {"KB", "MB", "GB", "TB"};
        double d = j / 1000.0d;
        int i = 0;
        while (d >= 1000.0d && i < 3) {
            d /= 1000.0d;
            i++;
        }
        return AudioDecodeAAC_Merged.LjzdkTaiR(d < 10.0d ? "%.2f %s" : "%.1f %s", Double.valueOf(d), strArr[i]);
    }

    public static boolean vnhhF08tq(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' > c || c >= '[') {
            return ('0' <= c && c < ':') || c == '_' || c == '.' || c == '-';
        }
        return true;
    }

    public static final long w1oFEcp8(long j) {
        return (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    public static final boolean wDcZsq(wrznDVW wrzndvw) {
        ib3rYY ib3ryy;
        wrzndvw.getClass();
        DataModel_eQlr9C eqlr9c = pE6DD.f6rOkeW;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
        return (wqvhZ9 != null && wqvhZ9.l844Z == null && (ib3ryy = wrzndvw.K9OlLG) != null && ib3ryy.ezDzCv6()) || ((bR5hKZl9 instanceof WqvhZ9) && rDKpR1(wrzndvw));
    }

    public static final Zmx3Uz2p wG8XtF(fREUByvd freubyvd) {
        Object HFMOOd6dn2 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.JDp16);
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) HFMOOd6dn2;
        Object HFMOOd6dn3 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.efpUr);
        if (HFMOOd6dn3 == null) {
            HFMOOd6dn3 = null;
        }
        List list = (List) HFMOOd6dn3;
        return zmx3Uz2p == null ? list != null ? (Zmx3Uz2p) BVWVeKmIb.Jtx7w0m(list) : null : zmx3Uz2p;
    }

    public static Rru5O0Af7 wZgCypW(List list, List list2) {
        int nextInt;
        VlqFMIt vlqFMIt;
        boolean Ads_z;
        Object next;
        int nextInt2;
        VlqFMIt vlqFMIt2;
        int nextInt3;
        Object obj;
        int nextInt4;
        TIe1hOChq tIe1hOChq;
        Object obj2;
        int nextInt5;
        TIe1hOChq tIe1hOChq2;
        list.getClass();
        list2.getClass();
        if (udFZ2CUi(list, list2)) {
            return eCLeP.f6rOkeW;
        }
        boolean z2 = true;
        Object obj3 = null;
        if (list2.size() == list.size() + 1) {
            Iterator it = oq9Xze3p.udFZ2CUi(list2).iterator();
            loop0: while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    obj2 = null;
                    break;
                }
                obj2 = vga4y9fVar.next();
                int intValue = ((Number) obj2).intValue();
                Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
                if (!(udFZ2CUi instanceof Collection) || !((Collection) udFZ2CUi).isEmpty()) {
                    Iterator it2 = udFZ2CUi.iterator();
                    do {
                        vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                        if (!vga4y9fVar2.QVd7WzeM) {
                            break loop0;
                        }
                        nextInt5 = vga4y9fVar2.nextInt();
                        tIe1hOChq2 = (TIe1hOChq) list.get(nextInt5);
                        if (nextInt5 >= intValue) {
                            nextInt5++;
                        }
                    } while (VqSO4Lt(tIe1hOChq2, (TIe1hOChq) list2.get(nextInt5)));
                } else {
                    break;
                }
            }
            Integer num = (Integer) obj2;
            if (num != null) {
                return new Ow46a(num.intValue());
            }
        }
        if (list2.size() == list.size() - 1) {
            Iterator it3 = oq9Xze3p.udFZ2CUi(list).iterator();
            loop2: while (true) {
                vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                if (!vga4y9fVar3.QVd7WzeM) {
                    obj = null;
                    break;
                }
                obj = vga4y9fVar3.next();
                int intValue2 = ((Number) obj).intValue();
                Iterable udFZ2CUi2 = oq9Xze3p.udFZ2CUi(list2);
                if (!(udFZ2CUi2 instanceof Collection) || !((Collection) udFZ2CUi2).isEmpty()) {
                    Iterator it4 = udFZ2CUi2.iterator();
                    do {
                        vga4y9f vga4y9fVar4 = (vga4y9f) it4;
                        if (!vga4y9fVar4.QVd7WzeM) {
                            break loop2;
                        }
                        nextInt4 = vga4y9fVar4.nextInt();
                        tIe1hOChq = (TIe1hOChq) list2.get(nextInt4);
                        if (nextInt4 >= intValue2) {
                            nextInt4++;
                        }
                    } while (VqSO4Lt(tIe1hOChq, (TIe1hOChq) list.get(nextInt4)));
                } else {
                    break;
                }
            }
            Integer num2 = (Integer) obj;
            if (num2 != null) {
                int intValue3 = num2.intValue();
                return ((TIe1hOChq) list.get(intValue3)).f6rOkeW.size() == 1 ? new FfNy6fF(intValue3, 0) : new rSZzFFP6(intValue3);
            }
        }
        if (list.size() == list2.size()) {
            yLL1s udFZ2CUi3 = oq9Xze3p.udFZ2CUi(list);
            ArrayList arrayList = new ArrayList();
            Iterator it5 = udFZ2CUi3.iterator();
            while (true) {
                vga4y9f vga4y9fVar5 = (vga4y9f) it5;
                if (!vga4y9fVar5.QVd7WzeM) {
                    break;
                }
                Object next2 = vga4y9fVar5.next();
                int intValue4 = ((Number) next2).intValue();
                if (!VqSO4Lt((TIe1hOChq) list.get(intValue4), (TIe1hOChq) list2.get(intValue4))) {
                    arrayList.add(next2);
                }
            }
            if (arrayList.size() == 1) {
                int intValue5 = ((Number) BVWVeKmIb.WAs82OgJ(arrayList)).intValue();
                TIe1hOChq tIe1hOChq3 = (TIe1hOChq) list.get(intValue5);
                TIe1hOChq tIe1hOChq4 = (TIe1hOChq) list2.get(intValue5);
                List list3 = tIe1hOChq3.f6rOkeW;
                boolean z3 = tIe1hOChq3.whjgU;
                int size = list3.size();
                List list4 = tIe1hOChq4.f6rOkeW;
                boolean Ads_z4 = tIe1hOChq4.whjgU;
                if (size == list4.size() && z3 != Ads_z4) {
                    Iterable udFZ2CUi4 = oq9Xze3p.udFZ2CUi(list3);
                    if (!(udFZ2CUi4 instanceof Collection) || !((Collection) udFZ2CUi4).isEmpty()) {
                        Iterator it6 = udFZ2CUi4.iterator();
                        do {
                            vga4y9f vga4y9fVar6 = (vga4y9f) it6;
                            if (vga4y9fVar6.QVd7WzeM) {
                                nextInt3 = vga4y9fVar6.nextInt();
                            }
                        } while (K9OlLG((VlqFMIt) list3.get(nextInt3), (VlqFMIt) list4.get(nextInt3)));
                    }
                    return new YE3AnIP(intValue5, Ads_z4);
                }
                if (z3 == Ads_z4) {
                    if (list4.size() == list3.size() - 1) {
                        Iterator it7 = oq9Xze3p.udFZ2CUi(list3).iterator();
                        loop6: while (true) {
                            vga4y9f vga4y9fVar7 = (vga4y9f) it7;
                            if (!vga4y9fVar7.QVd7WzeM) {
                                break;
                            }
                            next = vga4y9fVar7.next();
                            int intValue6 = ((Number) next).intValue();
                            Iterable udFZ2CUi5 = oq9Xze3p.udFZ2CUi(list4);
                            if (!(udFZ2CUi5 instanceof Collection) || !((Collection) udFZ2CUi5).isEmpty()) {
                                Iterator it8 = udFZ2CUi5.iterator();
                                do {
                                    vga4y9f vga4y9fVar8 = (vga4y9f) it8;
                                    if (!vga4y9fVar8.QVd7WzeM) {
                                        break loop6;
                                    }
                                    nextInt2 = vga4y9fVar8.nextInt();
                                    vlqFMIt2 = (VlqFMIt) list4.get(nextInt2);
                                    if (nextInt2 >= intValue6) {
                                        nextInt2++;
                                    }
                                } while (K9OlLG(vlqFMIt2, (VlqFMIt) list3.get(nextInt2)));
                            } else {
                                break;
                            }
                        }
                        obj3 = next;
                        Integer num3 = (Integer) obj3;
                        if (num3 != null) {
                            return new FfNy6fF(intValue5, num3.intValue());
                        }
                    }
                    if (list4.size() == list3.size() + 1) {
                        int size2 = list4.size();
                        int i = 0;
                        while (i < size2) {
                            Iterable udFZ2CUi6 = oq9Xze3p.udFZ2CUi(list3);
                            if (!(udFZ2CUi6 instanceof Collection) || !((Collection) udFZ2CUi6).isEmpty()) {
                                Iterator it9 = udFZ2CUi6.iterator();
                                do {
                                    vga4y9f vga4y9fVar9 = (vga4y9f) it9;
                                    if (vga4y9fVar9.QVd7WzeM) {
                                        nextInt = vga4y9fVar9.nextInt();
                                        vlqFMIt = (VlqFMIt) list3.get(nextInt);
                                        if (nextInt >= i) {
                                            nextInt++;
                                        }
                                    }
                                } while (K9OlLG(vlqFMIt, (VlqFMIt) list4.get(nextInt)));
                                Ads_z = z2;
                                i++;
                                z2 = Ads_z;
                            }
                            int i2 = i - 1;
                            if (i2 < 0 || i2 >= tIe1hOChq3.whjgU()) {
                                Ads_z = z2;
                            } else {
                                VlqFMIt vlqFMIt3 = (VlqFMIt) list3.get(i2);
                                VlqFMIt vlqFMIt4 = (VlqFMIt) list3.get(i % list3.size());
                                float f = vlqFMIt3.f6rOkeW;
                                float f2 = vlqFMIt3.whjgU;
                                float f3 = vlqFMIt3.l844Z + f;
                                float f4 = f2 + vlqFMIt3.UgSSdblux;
                                float f5 = vlqFMIt4.f6rOkeW;
                                Ads_z = z2;
                                float f6 = f5 + vlqFMIt4.ezDzCv6;
                                float UI_f7 = vlqFMIt4.whjgU;
                                SEssj sEssj = new SEssj(f, f2, f3, f4, f6, UI_f7 + vlqFMIt4.ul9uLJUM, f5, UI_f7);
                                VlqFMIt vlqFMIt5 = (VlqFMIt) list4.get(i);
                                float f8 = vlqFMIt5.f6rOkeW;
                                float Ads_f9 = vlqFMIt5.whjgU;
                                float f6rOkeW2 = sEssj.f6rOkeW(f8, Ads_f9);
                                if (Math.abs(sEssj.HFMOOd6dn(f6rOkeW2) - vlqFMIt5.f6rOkeW) <= 0.02f && Math.abs(sEssj.pCMOplmOO(f6rOkeW2) - Ads_f9) <= 0.02f) {
                                    return new mgZMkFFPO(f6rOkeW2, intValue5, i2);
                                }
                            }
                            if (!z3 && (i == 0 || i == list4.size() - 1)) {
                                return new ZSEMEceW(intValue5, i == 0 ? Ads_z : false);
                            }
                            i++;
                            z2 = Ads_z;
                        }
                    }
                }
            }
        }
        return rfaVvY.f6rOkeW;
    }

    public static final AW1fgN whjgU(URTwCe9Pt uRTwCe9Pt) {
        if (uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt) == null) {
            uRTwCe9Pt = uRTwCe9Pt.rGxYDgGQl(EffectDef_gFtJR2g0.AAWjF6fH());
        }
        return new AW1fgN(uRTwCe9Pt);
    }

    public static final Integer yzolvGg(String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            return IfHYK.wDcZsq(10, str2);
        }
        return null;
    }
}
