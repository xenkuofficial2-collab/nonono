package defpackage;

import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_vkKG5k {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(J2DyI.ADIKda, J2DyI.AAWjF6fH, J2DyI.QVd7WzeM, null);

    public static final keVpa HFMOOd6dn(AQxJ86p36 aQxJ86p36, J2DyI j2DyI, String str, Set set) {
        Set ezDzCv6;
        aQxJ86p36.getClass();
        str.getClass();
        set.getClass();
        List list = aQxJ86p36.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Ary37 ary37 = (Ary37) obj;
            ary37.getClass();
            if (!FrFCZD.M2b6zB(str) || j2DyI == null || ary37.UgSSdblux == j2DyI) {
                arrayList.add(obj);
            }
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((Ary37) obj2).f6rOkeW, obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap.size()));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Ary37 ary372 = (Ary37) entry.getValue();
            String str3 = ary372.ezDzCv6;
            Set pCMOplmOO = MediaCodec_L8WylxF6.pCMOplmOO(ary372.f6rOkeW);
            while (true) {
                if (str3 != null && pCMOplmOO.add(str3)) {
                    if (linkedHashMap.containsKey(str3)) {
                        str2 = str3;
                        break;
                    }
                    Ary37 ary373 = (Ary37) aQxJ86p36.whjgU.get(str3);
                    str3 = ary373 != null ? ary373.ezDzCv6 : null;
                }
            }
            linkedHashMap2.put(key, str2);
        }
        String obj3 = FrFCZD.KGq6Kc274(str).toString();
        if (FrFCZD.M2b6zB(obj3)) {
            ezDzCv6 = linkedHashMap.keySet();
        } else {
            DataModel_WJqja wJqja = new DataModel_WJqja();
            Collection values = linkedHashMap.values();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : values) {
                Ary37 ary374 = (Ary37) obj4;
                if (FrFCZD.UhKhm3qDn(UgSSdblux(ary374), obj3, true) || EffectDef_kpF3wsvz.efpUr(ary374.f6rOkeW, obj3)) {
                    arrayList2.add(obj4);
                }
            }
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj5 = arrayList2.get(i3);
                i3++;
                for (String str4 = ((Ary37) obj5).f6rOkeW; str4 != null && wJqja.add(str4); str4 = (String) linkedHashMap2.get(str4)) {
                }
            }
            ezDzCv6 = MediaCodec_L8WylxF6.ezDzCv6(wJqja);
        }
        Collection values2 = linkedHashMap.values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj6 : values2) {
            if (ezDzCv6.contains(((Ary37) obj6).f6rOkeW)) {
                arrayList3.add(obj6);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj7 = arrayList3.get(i4);
            i4++;
            String str5 = (String) linkedHashMap2.get(((Ary37) obj7).f6rOkeW);
            Object obj8 = linkedHashMap3.get(str5);
            if (obj8 == null) {
                obj8 = lwH0w.rj2oTU(str5, linkedHashMap3);
            }
            ((List) obj8).add(obj7);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        Iterable iterable = (List) linkedHashMap3.get(null);
        if (iterable == null) {
            iterable = iSrlW8ZYG.ADIKda;
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            pCMOplmOO(linkedHashSet, linkedHashMap3, obj3, set, yzolvGg, (Ary37) it2.next(), 0);
        }
        Collection values3 = linkedHashMap.values();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj9 : values3) {
            Ary37 ary375 = (Ary37) obj9;
            if (ezDzCv6.contains(ary375.f6rOkeW) && !linkedHashSet.contains(ary375.f6rOkeW)) {
                arrayList4.add(obj9);
            }
        }
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj10 = arrayList4.get(i);
            i++;
            Ary37 ary376 = (Ary37) obj10;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            String str6 = ary376.f6rOkeW;
            while (str6 != null && linkedHashSet2.add(str6)) {
                str6 = (String) linkedHashMap2.get(str6);
            }
            if (str6 != null) {
                pCMOplmOO(linkedHashSet, linkedHashMap3, obj3, set, yzolvGg, ary376, 0);
            }
        }
        return Timeline_xc1.AAWjF6fH(yzolvGg);
    }

    public static final String UgSSdblux(Ary37 ary37) {
        ary37.getClass();
        String str = ary37.whjgU;
        String qKXwb9 = FrFCZD.qKXwb9(str, ':', str);
        return FrFCZD.M2b6zB(qKXwb9) ? ary37.f6rOkeW : qKXwb9;
    }

    public static final void ezDzCv6(H2ruV h2ruV, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-2028782530);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(h2ruV) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i3 = Timeline_L4D3H2.whjgU;
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux, 40.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean z2 = ((i2 & Token.DOT) == 32) | ((i2 & 896) == 256);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new QVZ6rHbb6(2, dlg4i, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(whjgU, false, null, null, (OeH2scV0n) NypfFTf, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 pCMOplmOO = EffectDef_t4HKSl2w.pCMOplmOO();
            long j = XcKdE5p6S.nxY6Wnl;
            PoseTrack_kDhNd.f6rOkeW(pCMOplmOO, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j, a9wpCYS2, 3504, 0);
            PoseTrack_SOH0xex.whjgU(clntcv2m.SvUUO(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            AudioDecodeAAC_Merged.pCMOplmOO(lwH0w.QVd7WzeM("°", ModelVideoImportPipeline.JYycKj(h2ruV.ezDzCv6), lwH0w.qLct9R1Ik("X ", "°  Y ", ModelVideoImportPipeline.JYycKj(h2ruV.f6rOkeW), "°  Z ", ModelVideoImportPipeline.JYycKj(h2ruV.whjgU))), new LayoutWeightElement(1.0f, true), j, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1008);
            PoseTrack_SOH0xex.whjgU(Ads_z ? "▾" : "▸", null, j, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 384, 0, 262138);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new m6YU1MpE(i, 0, h2ruV, dlg4i, Ads_z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    public static final void f6rOkeW(Model3D_eCfmV ecfmv, Ary37 ary37, AQxJ86p36 aQxJ86p36, dLG4I dlg4i, dLG4I dlg4i2, boolean Ads_z, dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        Ary37 ary372;
        PoseTrack_A9wpCYS a9wpCYS2;
        bcOBOeMNL bcoboemnl;
        int i2;
        int i3;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS3;
        boolean Ads_z4;
        boolean z5;
        int i4;
        Ary37 ary373;
        ss1 ss1Var;
        String str;
        int i5;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        a9wpCYS4.tGbU5au(-1367294820);
        int i6 = (a9wpCYS4.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS4.HFMOOd6dn(ary37) ? 32 : 16) | (a9wpCYS4.ADIKda(aQxJ86p36) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            i6 |= a9wpCYS4.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= a9wpCYS4.ADIKda(dlg4i2) ? 16384 : 8192;
        }
        int i7 = i6 | (a9wpCYS4.pCMOplmOO(Ads_z) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS4.ADIKda(dlg4i3) ? 1048576 : 524288);
        if (a9wpCYS4.EdgpIq(i7 & 1, (599187 & i7) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS4.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS4.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var2) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS4);
                a9wpCYS4.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            int Ads_i8 = i7 & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS4);
            int UI_i9 = i7 >> 12;
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS4);
            Object NypfFTf2 = a9wpCYS4.NypfFTf();
            if (NypfFTf2 == ss1Var2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS4.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS4.NypfFTf();
            if (NypfFTf3 == ss1Var2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS4.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf3;
            String str2 = ary37.l844Z;
            String str3 = ary37.f6rOkeW;
            Ary37 ary374 = str2 != null ? (Ary37) aQxJ86p36.whjgU.get(str2) : null;
            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(Ag92vGOx1.f6rOkeW, PoseTrack_fr1.QVd7WzeM(a9wpCYS4));
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS4, 54);
            int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, vnhhF08tq);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(UgSSdblux(ary37), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597824, 0, 262058);
            String mYdOu1Q = clntcv2m.mYdOu1Q();
            boolean ADIKda = a9wpCYS4.ADIKda(ecfmv) | ((i7 & 57344) == 16384);
            int i10 = i7 & Token.DOT;
            boolean z6 = ADIKda | (i10 == 32);
            Object NypfFTf4 = a9wpCYS4.NypfFTf();
            if (z6 || NypfFTf4 == ss1Var2) {
                NypfFTf4 = new GLRender_Liogb(19, dlg4i2, ecfmv, ary37);
                a9wpCYS4.IlzY9q(NypfFTf4);
            }
            Timeline_L4D3H2.f6rOkeW(mYdOu1Q, (OeH2scV0n) NypfFTf4, false, null, false, a9wpCYS4, 0, 28);
            if (ary374 != null) {
                a9wpCYS4.rinpGNjq6(-198878663);
                String qrcXwAQp = ((Boolean) bcoboemnl2.getValue()).booleanValue() ? clntcv2m.qrcXwAQp() : clntcv2m.qeHVffBS();
                boolean HFMOOd6dn = a9wpCYS4.HFMOOd6dn(nxY6Wnl) | (i10 == 32) | a9wpCYS4.HFMOOd6dn(ary374) | a9wpCYS4.ADIKda(umloksz) | a9wpCYS4.HFMOOd6dn(nxY6Wnl2);
                Object NypfFTf5 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn || NypfFTf5 == ss1Var2) {
                    ary373 = ary374;
                    ss1Var = ss1Var2;
                    str = qrcXwAQp;
                    i5 = 2048;
                    i2 = i7;
                    i3 = UI_i9;
                    SudRigEj sudRigEj = new SudRigEj(ary37, ary373, umloksz, bcoboemnl2, nxY6Wnl, bcoboemnl3, nxY6Wnl2);
                    bcoboemnl = bcoboemnl3;
                    a9wpCYS4.IlzY9q(sudRigEj);
                    NypfFTf5 = sudRigEj;
                } else {
                    ary373 = ary374;
                    ss1Var = ss1Var2;
                    str = qrcXwAQp;
                    i5 = 2048;
                    bcoboemnl = bcoboemnl3;
                    i2 = i7;
                    i3 = UI_i9;
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf5;
                Ary37 ary375 = ary373;
                a9wpCYS2 = a9wpCYS4;
                ary372 = ary37;
                Timeline_L4D3H2.f6rOkeW(str, oeH2scV0n, false, null, false, a9wpCYS2, 0, 28);
                String nGnEu0xuK = clntcv2m.nGnEu0xuK();
                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(ary375) | ((i2 & 7168) == i5);
                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf6 == ss1Var) {
                    z3 = false;
                    NypfFTf6 = new Q4tmNhX(dlg4i, false ? 1 : 0, ary375);
                    a9wpCYS2.IlzY9q(NypfFTf6);
                } else {
                    z3 = false;
                }
                Timeline_L4D3H2.f6rOkeW(nGnEu0xuK, (OeH2scV0n) NypfFTf6, false, null, false, a9wpCYS2, 0, 28);
            } else {
                a9wpCYS2 = a9wpCYS4;
                bcoboemnl = bcoboemnl3;
                i2 = i7;
                i3 = UI_i9;
                z3 = false;
                ary372 = ary37;
                a9wpCYS2.rinpGNjq6(-209760438);
            }
            a9wpCYS2.VqSO4Lt(z3);
            a9wpCYS2.VqSO4Lt(true);
            H2ruV u7AVZt5 = ecfmv.u7AVZt5(str3);
            PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
            z2 = Ads_z;
            ezDzCv6(u7AVZt5, z2, dlg4i3, a9wpCYS2, i3 & 1008);
            if (z2) {
                a9wpCYS2.rinpGNjq6(392256448);
                int i11 = 0;
                while (i11 < 3) {
                    PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS2;
                    whjgU(ecfmv, ary372.f6rOkeW, "xyz".charAt(i11), dlg4i2, a9wpCYS5, Ads_i8 | ((i2 >> 3) & 7168));
                    i11++;
                    a9wpCYS2 = a9wpCYS5;
                }
                a9wpCYS3 = a9wpCYS2;
                Ads_z4 = false;
            } else {
                a9wpCYS3 = a9wpCYS2;
                Ads_z4 = false;
                a9wpCYS3.rinpGNjq6(380110214);
            }
            a9wpCYS3.VqSO4Lt(Ads_z4);
            ?? r5 = Ads_z4;
            while (true) {
                if (r5 >= 3) {
                    z5 = Ads_z4;
                    a9wpCYS4 = a9wpCYS3;
                    i4 = 380110214;
                    a9wpCYS4.rinpGNjq6(380110214);
                    break;
                }
                if (!ecfmv.DeqBrqJkz(EffectDef_ts0.WfEYtijf(str3, "xyz".charAt(r5)))) {
                    a9wpCYS3.rinpGNjq6(289753840);
                    z5 = Ads_z4;
                    i4 = 380110214;
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.wcOHhm(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 24960, 0, 262122);
                    a9wpCYS4 = a9wpCYS6;
                    break;
                }
                Ads_z4 = Ads_z4;
                r5++;
            }
            a9wpCYS4.VqSO4Lt(z5);
            if (guo9vfan.rGxYDgGQl.containsKey(str3) || guo9vfan.rGxYDgGQl.size() < 1024) {
                a9wpCYS4.rinpGNjq6(i4);
            } else {
                a9wpCYS4.rinpGNjq6(289760145);
                PoseTrack_SOH0xex.whjgU(clntcv2m.ogOb1yHLE(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
            }
            a9wpCYS4.VqSO4Lt(z5);
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS4.rinpGNjq6(289763604);
                PoseTrack_SOH0xex.whjgU(clntcv2m.vm8bbaTX(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
            } else {
                a9wpCYS4.rinpGNjq6(i4);
            }
            a9wpCYS4.VqSO4Lt(z5);
        } else {
            z2 = Ads_z;
            ary372 = ary37;
            a9wpCYS4.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS4.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new pTuosRS(ecfmv, ary372, aQxJ86p36, dlg4i, dlg4i2, z2, dlg4i3, i, 1);
        }
    }

    public static final void l844Z(J2DyI j2DyI, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-389741589);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.l844Z(j2DyI == null ? -1 : j2DyI.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            List list = f6rOkeW;
            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
            int i3 = i2;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
            Iterator it = udFZ2CUi.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                } else {
                    arrayList.add(clntcv2m.JcKZFJQve(vga4y9fVar.nextInt()));
                }
            }
            int indexOf = list.indexOf(j2DyI);
            boolean Ads_z = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new iQi7puyI(dlg4i, 4);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Timeline_L4D3H2.ul9uLJUM(arrayList, indexOf, (dLG4I) NypfFTf, false, a9wpCYS, 0, 8);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(j2DyI, dlg4i, i, 6);
        }
    }

    public static final void pCMOplmOO(LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, String str, Set set, keVpa kevpa, Ary37 ary37, int i) {
        String str2 = ary37.f6rOkeW;
        if (linkedHashSet.add(str2)) {
            Collection collection = (List) linkedHashMap.get(str2);
            if (collection == null) {
                collection = iSrlW8ZYG.ADIKda;
            }
            boolean Ads_z = (FrFCZD.M2b6zB(str) && set.contains(str2)) ? false : true;
            kevpa.add(new eIbOzF(ary37, i, !collection.isEmpty(), Ads_z));
            if (Ads_z) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    pCMOplmOO(linkedHashSet, linkedHashMap, str, set, kevpa, (Ary37) it.next(), i + 1);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x031f, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r9.NypfFTf(), java.lang.Integer.valueOf(r5)) == false) goto L139;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(final Model3D_eCfmV ecfmv, final C1rnDE c1rnDE, final String str, final dLG4I dlg4i, final dLG4I dlg4i2, final J2DyI j2DyI, final dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        boolean Ads_z;
        bcOBOeMNL bcoboemnl;
        AQxJ86p36 aQxJ86p36;
        List list;
        PoseTrack_PGGFC5a1 pGGFC5a1;
        bcOBOeMNL bcoboemnl2;
        Object qf5xmecVar;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        int i2;
        Object obj;
        Skjdi skjdi;
        AQxJ86p36 aQxJ86p362;
        String str2;
        J2DyI j2DyI2;
        dLG4I dlg4i4;
        bcOBOeMNL bcoboemnl5;
        boolean z2;
        int i3;
        Object obj2;
        String str3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        String str4 = ecfmv.VqSO4Lt;
        dlg4i.getClass();
        dlg4i3.getClass();
        a9wpCYS2.tGbU5au(1394580012);
        int i4 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS2.ADIKda(c1rnDE) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= a9wpCYS2.HFMOOd6dn(str) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= a9wpCYS2.ADIKda(dlg4i2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= a9wpCYS2.l844Z(j2DyI == null ? -1 : j2DyI.ordinal()) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i4 |= a9wpCYS2.ADIKda(dlg4i3) ? 1048576 : 524288;
        }
        int i5 = i4;
        if (a9wpCYS2.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            AQxJ86p36 aQxJ86p363 = c1rnDE.f6rOkeW;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (aQxJ86p363 == null) {
                a9wpCYS2.rinpGNjq6(714856371);
                PoseTrack_SOH0xex.whjgU(c1rnDE.whjgU ? clntcv2m.p2h5R() : c1rnDE.ezDzCv6 ? clntcv2m.pL8Qp2() : clntcv2m.JqvipCe(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(ag92vGOx1, 16.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 25008, 0, 262120);
                a9wpCYS2.VqSO4Lt(false);
                v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    final int i6 = 1;
                    hZG6iE9 = new HZG6iE9() { // from class: pb9akMb
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj3, Object obj4) {
                            int i7 = i6;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int Ads_i8 = i;
                            switch (i7) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(Ads_i8 | 1);
                                    PoseTrack_vkKG5k.ul9uLJUM(ecfmv, c1rnDE, str, dlg4i, dlg4i2, j2DyI, dlg4i3, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(Ads_i8 | 1);
                                    PoseTrack_vkKG5k.ul9uLJUM(ecfmv, c1rnDE, str, dlg4i, dlg4i2, j2DyI, dlg4i3, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            a9wpCYS2.rinpGNjq6(709550070);
            a9wpCYS2.VqSO4Lt(false);
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(str4);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj3) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk("");
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str4);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj3) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(u3kuG.ADIKda);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str4);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == obj3) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf3;
            int i7 = i5 & 458752;
            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(aQxJ86p363) | (i7 == 131072) | a9wpCYS2.HFMOOd6dn((String) bcoboemnl6.getValue()) | a9wpCYS2.HFMOOd6dn((Set) bcoboemnl7.getValue());
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf4 == obj3) {
                NypfFTf4 = HFMOOd6dn(aQxJ86p363, j2DyI, (String) bcoboemnl6.getValue(), (Set) bcoboemnl7.getValue());
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            List list2 = (List) NypfFTf4;
            PoseTrack_PGGFC5a1 f6rOkeW2 = bX7eL.f6rOkeW(0, 3, a9wpCYS2);
            int Ads_i8 = i5 & 3670016;
            boolean ADIKda = (i7 == 131072) | a9wpCYS2.ADIKda(aQxJ86p363) | (Ads_i8 == 1048576);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            Skjdi skjdi2 = null;
            if (ADIKda || NypfFTf5 == obj3) {
                Ads_z = false;
                bcoboemnl = bcoboemnl7;
                aQxJ86p36 = aQxJ86p363;
                list = list2;
                pGGFC5a1 = f6rOkeW2;
                bcoboemnl2 = bcoboemnl8;
                NypfFTf5 = new Graphics_RyQn1YFc(j2DyI, aQxJ86p36, dlg4i3, skjdi2, 8);
                a9wpCYS2.IlzY9q(NypfFTf5);
            } else {
                bcoboemnl = bcoboemnl7;
                aQxJ86p36 = aQxJ86p363;
                Ads_z = false;
                list = list2;
                pGGFC5a1 = f6rOkeW2;
                bcoboemnl2 = bcoboemnl8;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf5, aQxJ86p36);
            int UI_i9 = i5 & 896;
            List list3 = list;
            boolean ADIKda2 = a9wpCYS2.ADIKda(aQxJ86p36) | (UI_i9 == 256 ? true : Ads_z) | (i7 == 131072 ? true : Ads_z) | (Ads_i8 == 1048576 ? true : Ads_z) | a9wpCYS2.HFMOOd6dn(bcoboemnl6) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.HFMOOd6dn(bcoboemnl);
            Object NypfFTf6 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf6 == obj3) {
                bcoboemnl3 = bcoboemnl;
                bcoboemnl4 = bcoboemnl6;
                i2 = UI_i9;
                AQxJ86p36 aQxJ86p364 = aQxJ86p36;
                obj = obj3;
                skjdi = null;
                qf5xmecVar = new qf5xmec(aQxJ86p364, str, j2DyI, dlg4i3, list3, bcoboemnl4, bcoboemnl3, (Skjdi) null);
                aQxJ86p362 = aQxJ86p364;
                str2 = str;
                j2DyI2 = j2DyI;
                dlg4i4 = dlg4i3;
                a9wpCYS2.IlzY9q(qf5xmecVar);
            } else {
                i2 = UI_i9;
                qf5xmecVar = NypfFTf6;
                skjdi = null;
                obj = obj3;
                str2 = str;
                dlg4i4 = dlg4i3;
                aQxJ86p362 = aQxJ86p36;
                bcoboemnl3 = bcoboemnl;
                bcoboemnl4 = bcoboemnl6;
                j2DyI2 = j2DyI;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) qf5xmecVar, str2);
            bcOBOeMNL bcoboemnl9 = bcoboemnl3;
            PoseTrack_PGGFC5a1 pGGFC5a12 = pGGFC5a1;
            boolean ADIKda3 = a9wpCYS2.ADIKda(list3) | (i2 == 256) | a9wpCYS2.HFMOOd6dn(pGGFC5a12);
            Object NypfFTf7 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf7 == obj) {
                NypfFTf7 = new djZuxwP(list3, pGGFC5a12, str2, skjdi);
                a9wpCYS2.IlzY9q(NypfFTf7);
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(str2, list3, (HZG6iE9) NypfFTf7, a9wpCYS2);
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6, PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 12.0f, 8.0f);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            bcOBOeMNL bcoboemnl10 = bcoboemnl4;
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
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            AQxJ86p36 aQxJ86p365 = aQxJ86p362;
            if (a9wpCYS2.w1oFEcp8) {
                bcoboemnl5 = bcoboemnl10;
            } else {
                bcoboemnl5 = bcoboemnl10;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            l844Z(j2DyI2, dlg4i4, a9wpCYS2, (i5 >> 15) & Token.VAR);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            String str5 = (String) bcoboemnl5.getValue();
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(new LayoutWeightElement(1.0f, true), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, 9.0f);
            boolean ADIKda4 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf8 = a9wpCYS2.NypfFTf();
            if (ADIKda4 || NypfFTf8 == obj) {
                NypfFTf8 = new ROs9uS2J(19, clntcv2m);
                a9wpCYS2.IlzY9q(NypfFTf8);
            }
            xxxBs8 f6rOkeW5 = PoseTrack_JJERC.f6rOkeW(wZgCypW2, false, (dLG4I) NypfFTf8);
            bcOBOeMNL bcoboemnl11 = bcoboemnl5;
            boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(bcoboemnl11);
            Object NypfFTf9 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf9 == obj) {
                NypfFTf9 = new QIjc9iU(bcoboemnl11, 20);
                a9wpCYS2.IlzY9q(NypfFTf9);
            }
            int i10 = i2;
            Object obj4 = obj;
            clnTCv2M clntcv2m2 = clntcv2m;
            ZQ9rhrD.whjgU(str5, (dLG4I) NypfFTf9, f6rOkeW5, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(982318211, new PoseTrack_lAzwWBu5(clntcv2m, bcoboemnl11, 4), a9wpCYS2), a9wpCYS, 100859904, 221184, 16088);
            a9wpCYS2 = a9wpCYS;
            String y2SOaP60t = clntcv2m2.y2SOaP60t();
            boolean ADIKda5 = a9wpCYS2.ADIKda(ecfmv) | ((i5 & 57344) == 16384);
            Object NypfFTf10 = a9wpCYS2.NypfFTf();
            if (ADIKda5 || NypfFTf10 == obj4) {
                NypfFTf10 = new EuCpmhonq(dlg4i2, ecfmv, 3);
                a9wpCYS2.IlzY9q(NypfFTf10);
            }
            Timeline_L4D3H2.f6rOkeW(y2SOaP60t, (OeH2scV0n) NypfFTf10, false, null, false, a9wpCYS2, 0, 28);
            a9wpCYS2.VqSO4Lt(true);
            if (list3.isEmpty()) {
                a9wpCYS2.rinpGNjq6(-39601001);
                PoseTrack_SOH0xex.whjgU(clntcv2m2.qzAK4(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                z2 = false;
                a9wpCYS2.VqSO4Lt(false);
                str3 = str;
                i3 = i5;
                obj2 = obj4;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-39596658);
                xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 160.0f);
                i3 = i5;
                boolean ADIKda6 = a9wpCYS2.ADIKda(list3) | (i10 == 256) | ((i3 & 7168) == 2048) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.ADIKda(clntcv2m2);
                Object NypfFTf11 = a9wpCYS2.NypfFTf();
                obj2 = obj4;
                if (ADIKda6 || NypfFTf11 == obj2) {
                    clntcv2m2 = clntcv2m2;
                    QdmiphM qdmiphM = new QdmiphM((Object) list3, (Object) str, dlg4i, (Object) bcoboemnl9, (Object) clntcv2m2, 2);
                    str3 = str;
                    a9wpCYS2.IlzY9q(qdmiphM);
                    NypfFTf11 = qdmiphM;
                } else {
                    str3 = str;
                    clntcv2m2 = clntcv2m2;
                }
                EffectDef_gFtJR2g0.QVd7WzeM(pCMOplmOO, pGGFC5a12, null, null, null, null, false, null, (dLG4I) NypfFTf11, a9wpCYS2, 6, 508);
                a9wpCYS2.VqSO4Lt(false);
            }
            Ary37 ary37 = (Ary37) aQxJ86p365.whjgU.get(str3);
            if (ary37 == null) {
                a9wpCYS2.rinpGNjq6(-39555404);
                PoseTrack_SOH0xex.whjgU(clntcv2m2.xn4SbcnBu(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(-1235765088);
                a9wpCYS2.QsFrG(-39552321, ary37.f6rOkeW);
                boolean booleanValue = ((Boolean) bcoboemnl2.getValue()).booleanValue();
                bcOBOeMNL bcoboemnl12 = bcoboemnl2;
                boolean HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
                Object NypfFTf12 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn6 || NypfFTf12 == obj2) {
                    NypfFTf12 = new QIjc9iU(bcoboemnl12, 19);
                    a9wpCYS2.IlzY9q(NypfFTf12);
                }
                f6rOkeW(ecfmv, ary37, aQxJ86p365, dlg4i, dlg4i2, booleanValue, (dLG4I) NypfFTf12, a9wpCYS2, i3 & 64526);
                a9wpCYS2.VqSO4Lt(z2);
                a9wpCYS2.VqSO4Lt(z2);
            }
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i11 = 0;
            hZG6iE9 = new HZG6iE9() { // from class: pb9akMb
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj32, Object obj42) {
                    int i72 = i11;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i82 = i;
                    switch (i72) {
                        case 0:
                            ((Integer) obj42).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i82 | 1);
                            PoseTrack_vkKG5k.ul9uLJUM(ecfmv, c1rnDE, str, dlg4i, dlg4i2, j2DyI, dlg4i3, (PoseTrack_A9wpCYS) obj32, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj42).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i82 | 1);
                            PoseTrack_vkKG5k.ul9uLJUM(ecfmv, c1rnDE, str, dlg4i, dlg4i2, j2DyI, dlg4i3, (PoseTrack_A9wpCYS) obj32, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(Model3D_eCfmV ecfmv, final String str, final char c, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        char c2;
        int i2;
        int i3;
        Model3D_eCfmV ecfmv2;
        d1j8kzvbl v1apS;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        int i4;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        PoseTrack_B4nhmkOZi b4nhmkOZi4;
        ss1 ss1Var;
        String str2;
        dJrprtRJ djrprtrj;
        KJ6awnFR5 kJ6awnFR52;
        PoseTrack_B4nhmkOZi b4nhmkOZi5;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        Object vcrhxp;
        String str3;
        boolean z5;
        KJ6awnFR5 kJ6awnFR53;
        int i5;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(23202367);
        int i6 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        Object IexGxNR = a9wpCYS2.IexGxNR();
        if (IexGxNR instanceof Character) {
            c2 = c;
            if (c2 == ((Character) IexGxNR).charValue()) {
                i2 = Token.CATCH;
                i3 = i6 | i2;
                if ((i & 3072) == 0) {
                    i3 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
                }
                if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
                    ecfmv2 = ecfmv;
                    a9wpCYS2.VIhQS3();
                } else {
                    clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                    String WfEYtijf = EffectDef_ts0.WfEYtijf(str, c);
                    Map map = ecfmv.l844Z;
                    PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
                    Float f = (Float) map.get(WfEYtijf);
                    float floatValue = f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                    boolean z6 = ecfmv.DeqBrqJkz(WfEYtijf) && (guo9vfan.rGxYDgGQl.containsKey(str) || guo9vfan.rGxYDgGQl.size() < 1024);
                    String sMTcF = clntcv2m.sMTcF(String.valueOf(c2));
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    int i7 = Timeline_L4D3H2.whjgU;
                    xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux, 40.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR54);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi8);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH);
                    PoseTrack_SOH0xex.whjgU(sMTcF, K1RHrz.rj2oTU(ag92vGOx1, 64.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
                    a9wpCYS2 = a9wpCYS;
                    xxxBs8 ezDzCv6 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
                    dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.wZgCypW;
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ezDzCv6);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        kJ6awnFR5 = kJ6awnFR54;
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        kJ6awnFR5 = kJ6awnFR54;
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg2);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                        b4nhmkOZi = b4nhmkOZi8;
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi);
                    } else {
                        b4nhmkOZi = b4nhmkOZi8;
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH2);
                    ss1 ss1Var2 = FIgRr.f6rOkeW;
                    if (z6) {
                        a9wpCYS2.rinpGNjq6(-492445390);
                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(floatValue), -720, 720);
                        if ((i3 & 7168) == 2048) {
                            Ads_z4 = true;
                            z3 = true;
                        } else {
                            z3 = true;
                            Ads_z4 = false;
                        }
                        boolean ADIKda = Ads_z4 | a9wpCYS2.ADIKda(ecfmv) | ((i3 & Token.DOT) == 32 ? z3 : false) | a9wpCYS2.HFMOOd6dn(WfEYtijf);
                        Object NypfFTf = a9wpCYS2.NypfFTf();
                        if (ADIKda || NypfFTf == ss1Var2) {
                            str3 = WfEYtijf;
                            b4nhmkOZi2 = b4nhmkOZi9;
                            z5 = false;
                            kJ6awnFR53 = kJ6awnFR5;
                            z2 = z3;
                            i5 = i3;
                            vcrhxp = new UI_vCrHxP(dlg4i, (Object) ecfmv, (Object) str, (Object) str3, 7);
                            a9wpCYS2.IlzY9q(vcrhxp);
                        } else {
                            b4nhmkOZi2 = b4nhmkOZi9;
                            vcrhxp = NypfFTf;
                            str3 = WfEYtijf;
                            z5 = false;
                            kJ6awnFR53 = kJ6awnFR5;
                            z2 = z3;
                            i5 = i3;
                        }
                        dLG4I dlg4i2 = (dLG4I) vcrhxp;
                        yLL1s yll1s = new yLL1s(-720, 720, z2 ? 1 : 0);
                        Object NypfFTf2 = a9wpCYS2.NypfFTf();
                        if (NypfFTf2 == ss1Var2) {
                            NypfFTf2 = new tSurZN(11);
                            a9wpCYS2.IlzY9q(NypfFTf2);
                        }
                        str2 = str3;
                        ss1Var = ss1Var2;
                        i4 = i5;
                        b4nhmkOZi4 = b4nhmkOZi7;
                        b4nhmkOZi3 = b4nhmkOZi;
                        EffectDef_sZJ9jWcP.f6rOkeW(Nz1TwXGk, dlg4i2, yll1s, ZD4P9q.l844Z, (dLG4I) NypfFTf2, 0, false, 0L, K1RHrz.ezDzCv6, a9wpCYS2, 100690944, 224);
                        a9wpCYS2.VqSO4Lt(z5);
                        Ads_z = z5;
                        b4nhmkOZi5 = b4nhmkOZi6;
                        djrprtrj = djrprtrj2;
                        kJ6awnFR52 = kJ6awnFR53;
                    } else {
                        b4nhmkOZi2 = b4nhmkOZi9;
                        i4 = i3;
                        b4nhmkOZi3 = b4nhmkOZi;
                        b4nhmkOZi4 = b4nhmkOZi7;
                        ss1Var = ss1Var2;
                        str2 = WfEYtijf;
                        a9wpCYS2.rinpGNjq6(-492437508);
                        djrprtrj = djrprtrj2;
                        kJ6awnFR52 = kJ6awnFR5;
                        b4nhmkOZi5 = b4nhmkOZi6;
                        PoseTrack_SOH0xex.whjgU(v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(floatValue), "°"), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        a9wpCYS2 = a9wpCYS;
                        Ads_z = false;
                        a9wpCYS2.VqSO4Lt(false);
                        z2 = true;
                    }
                    a9wpCYS2.VqSO4Lt(z2);
                    xxxBs8 wZgCypW = K1RHrz.wZgCypW(ag92vGOx1, 40.0f);
                    int Ads_i8 = i4;
                    String str4 = str2;
                    boolean ADIKda2 = a9wpCYS2.ADIKda(ecfmv) | ((Ads_i8 & 7168) == 2048 ? z2 : Ads_z) | ((Ads_i8 & Token.DOT) == 32 ? z2 : Ads_z) | a9wpCYS2.HFMOOd6dn(str4);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    ss1 ss1Var3 = ss1Var;
                    if (ADIKda2 || NypfFTf3 == ss1Var3) {
                        UI_l9NrQ9 l9nrq9 = new UI_l9NrQ9(dlg4i, ecfmv, str, str4, 10);
                        ecfmv2 = ecfmv;
                        a9wpCYS2.IlzY9q(l9nrq9);
                        NypfFTf3 = l9nrq9;
                    } else {
                        ecfmv2 = ecfmv;
                    }
                    xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(wZgCypW, z6, null, null, (OeH2scV0n) NypfFTf3, 14);
                    boolean ADIKda3 = a9wpCYS2.ADIKda(clntcv2m);
                    Object NypfFTf4 = a9wpCYS2.NypfFTf();
                    if (ADIKda3 || NypfFTf4 == ss1Var3) {
                        NypfFTf4 = new ROs9uS2J(18, clntcv2m);
                        a9wpCYS2.IlzY9q(NypfFTf4);
                    }
                    xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn, Ads_z, (dLG4I) NypfFTf4);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, Ads_z);
                    int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW3);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg3);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, hnbcH3);
                    Timeline_an1.QVd7WzeM(16.0f, ecfmv2.A05T2PMh(str4), 0L, !ecfmv2.DVehOvVpO(str4).isEmpty() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), a9wpCYS2, 196614, 20);
                    a9wpCYS2.VqSO4Lt(z2);
                    a9wpCYS2.VqSO4Lt(z2);
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                    final Model3D_eCfmV ecfmv3 = ecfmv2;
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: WDV2Kd
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            PoseTrack_vkKG5k.whjgU(Model3D_eCfmV.this, str, c, dlg4i, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
        } else {
            c2 = c;
        }
        a9wpCYS2.bZnQgG(Character.valueOf(c2));
        i2 = 256;
        i3 = i6 | i2;
        if ((i & 3072) == 0) {
        }
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }
}
