package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class fnXdGT implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ fnXdGT(uLtCOm ultcom, FcxfHPJn fcxfHPJn, uOT3x3828 uot3x3828, int i) {
        this.ADIKda = 2;
        this.QVd7WzeM = ultcom;
        this.yzolvGg = fcxfHPJn;
        this.ETXmI = uot3x3828;
        this.AAWjF6fH = i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        List list;
        long j;
        Timeline_DK9QFO dk9qfo;
        z55NQeg z55nqeg;
        Double d;
        o9bWH9am f6rOkeW;
        Object obj2;
        float ADIKda;
        float f;
        Object obj3;
        String substring;
        int rinpGNjq6;
        o9bWH9am f6rOkeW2;
        Object obj4;
        float ADIKda2;
        float f2;
        long j2;
        float ADIKda3;
        float f3;
        int i = this.ADIKda;
        bf7HG bf7hg = bf7HG.ADIKda;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i3 = this.AAWjF6fH;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.ETXmI;
        Object obj7 = this.QVd7WzeM;
        switch (i) {
            case 0:
                int i4 = 0;
                ArrayList arrayList = (ArrayList) obj7;
                FcxfHPJn fcxfHPJn = (FcxfHPJn) obj5;
                ArrayList arrayList2 = (ArrayList) obj6;
                z8QOJ z8qoj = (z8QOJ) obj;
                int size = arrayList.size();
                while (i2 < size) {
                    List list2 = (List) arrayList.get(i2);
                    int size2 = list2.size();
                    int[] iArr = new int[size2];
                    int i5 = i4;
                    while (i5 < size2) {
                        iArr[i5] = ((uOT3x3828) list2.get(i5)).ADIKda + (i5 < list2.size() + (-1) ? fcxfHPJn.tbvUv(8.0f) : 0);
                        i5++;
                    }
                    int[] iArr2 = new int[size2];
                    if (fcxfHPJn.getLayoutDirection() == bf7hg) {
                        int i6 = 0;
                        for (int i7 = 0; i7 < size2; i7++) {
                            i6 += iArr[i7];
                        }
                        int Ads_i8 = i3 - i6;
                        int UI_i9 = 0;
                        int i10 = 0;
                        while (UI_i9 < size2) {
                            int i11 = iArr[UI_i9];
                            iArr2[i10] = Ads_i8;
                            Ads_i8 += i11;
                            UI_i9++;
                            i10++;
                        }
                    } else {
                        int i12 = 0;
                        for (int i13 = size2 - 1; -1 < i13; i13--) {
                            int i14 = iArr[i13];
                            iArr2[i13] = i12;
                            i12 += i14;
                        }
                    }
                    int size3 = list2.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        z8QOJ.pCMOplmOO(z8qoj, (uOT3x3828) list2.get(i15), iArr2[i15], ((Number) arrayList2.get(i2)).intValue());
                    }
                    i2++;
                    i4 = 0;
                }
                return rHta768t;
            case 1:
                enDRTPl endrtpl = (enDRTPl) obj6;
                MnV6U717 mnV6U717 = (MnV6U717) obj5;
                if (obj == ((RYpepIW) obj7)) {
                    Analytics_xd5R7wH.UgSSdblux("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof SyU8I) {
                    int i16 = endrtpl.f6rOkeW - i3;
                    int ul9uLJUM = mnV6U717.ul9uLJUM(obj);
                    mnV6U717.pCMOplmOO(Math.min(i16, ul9uLJUM >= 0 ? mnV6U717.ezDzCv6[ul9uLJUM] : Integer.MAX_VALUE), obj);
                }
                return rHta768t;
            case 2:
                uLtCOm ultcom = (uLtCOm) obj7;
                FcxfHPJn fcxfHPJn2 = (FcxfHPJn) obj5;
                uOT3x3828 uot3x3828 = (uOT3x3828) obj6;
                z8QOJ z8qoj2 = (z8QOJ) obj;
                int i17 = ultcom.whjgU;
                xPzoRE xpzore = ultcom.f6rOkeW;
                sLCBS slcbs = ultcom.ezDzCv6;
                Op8KtroR op8KtroR = (Op8KtroR) ultcom.ul9uLJUM.f6rOkeW();
                xpzore.f6rOkeW(m2OfPOg7.AAWjF6fH, EffectDef_GrA1D9F.ul9uLJUM(z8qoj2, i17, slcbs, op8KtroR != null ? op8KtroR.f6rOkeW : null, fcxfHPJn2.getLayoutDirection() == bf7HG.AAWjF6fH, uot3x3828.ADIKda), i3, uot3x3828.ADIKda);
                z8QOJ.ETXmI(z8qoj2, uot3x3828, Math.round(-xpzore.f6rOkeW.HFMOOd6dn()), 0);
                return rHta768t;
            case 3:
                AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) obj7;
                String str = (String) obj6;
                String str2 = (String) obj5;
                long longValue = ((Long) obj).longValue();
                hykPaUvU hykpauvu = (hykPaUvU) rzxh6a5.ADIKda;
                Timeline_DK9QFO dk9qfo2 = (Timeline_DK9QFO) rzxh6a5.AAWjF6fH;
                OeH2scV0n oeH2scV0n = dk9qfo2.ezDzCv6;
                str.getClass();
                str2.getClass();
                if (EffectDef_dw.IexGxNR(str2) != null) {
                    String substring2 = (str2.startsWith("pin:") && (rinpGNjq6 = FrFCZD.rinpGNjq6((substring = str2.substring(4)), ':', 0, false, 6)) > 0) ? substring.substring(0, rinpGNjq6) : null;
                    if (substring2 != null && (f6rOkeW2 = ((S0HUl) oeH2scV0n.f6rOkeW()).f6rOkeW(str)) != null) {
                        Iterator it = f6rOkeW2.AAWjF6fH.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj4 = it.next();
                                if (((T0fXqus9l) obj4).f6rOkeW.equals(substring2)) {
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        T0fXqus9l t0fXqus9l = (T0fXqus9l) obj4;
                        if (t0fXqus9l != null) {
                            float f4 = t0fXqus9l.ezDzCv6;
                            float f5 = t0fXqus9l.ul9uLJUM;
                            hykpauvu.getClass();
                            String str3 = substring2;
                            DataModel_yluye mGCpGuKJ = Graphics_yhKfRoIU.mGCpGuKJ(hykpauvu, str, str3, f4, f5, longValue, dk9qfo2);
                            String str4 = str;
                            hykPaUvU hykpauvu2 = hykpauvu;
                            if (mGCpGuKJ == null) {
                                String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str3, ":pos.x");
                                Float l844Z = dk9qfo2.l844Z(hykpauvu2, str4, VqSO4Lt, longValue, new li92Nyw(hykpauvu2, str4, VqSO4Lt, false, f4, -1.0E7f, 1.0E7f));
                                if (l844Z != null) {
                                    ADIKda2 = l844Z.floatValue();
                                    j2 = longValue;
                                    f2 = 1.0E7f;
                                } else {
                                    ADIKda2 = Timeline_t78RT.ADIKda(hykpauvu2, str4, VqSO4Lt, false, f4, -1.0E7f, 1.0E7f, longValue);
                                    str4 = str4;
                                    f2 = 1.0E7f;
                                    j2 = longValue;
                                    hykpauvu2 = hykpauvu2;
                                }
                                Float valueOf = Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(ADIKda2, -1.0E7f, f2));
                                String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", str3, ":pos.y");
                                long j3 = j2;
                                Float l844Z2 = dk9qfo2.l844Z(hykpauvu2, str4, VqSO4Lt2, j3, new li92Nyw(hykpauvu2, str4, VqSO4Lt2, false, f5, -1.0E7f, 1.0E7f));
                                if (l844Z2 != null) {
                                    ADIKda3 = l844Z2.floatValue();
                                    f3 = 1.0E7f;
                                } else {
                                    ADIKda3 = Timeline_t78RT.ADIKda(hykpauvu2, str4, VqSO4Lt2, false, f5, -1.0E7f, 1.0E7f, j3);
                                    f3 = 1.0E7f;
                                }
                                mGCpGuKJ = new DataModel_yluye(valueOf, Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(ADIKda3, -1.0E7f, f3)));
                            }
                            list = oq9Xze3p.w1oFEcp8(Double.valueOf(((Number) mGCpGuKJ.ADIKda).floatValue()), Double.valueOf(((Number) mGCpGuKJ.AAWjF6fH).floatValue()));
                        }
                    }
                    list = null;
                } else if (str2.startsWith("param:") && T2AXuk0.BeCsUfuE(str2, ":value", false)) {
                    String kYyJL6z = EffectDef_kkE67MZZm.kYyJL6z(str2);
                    if (kYyJL6z != null && (f6rOkeW = ((S0HUl) oeH2scV0n.f6rOkeW()).f6rOkeW(str)) != null) {
                        List list3 = f6rOkeW.QVd7WzeM;
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj2 = it2.next();
                                cOhUU cohuu = (cOhUU) obj2;
                                if (!EffectDef_kpF3wsvz.efpUr(cohuu.f6rOkeW, str) || !EffectDef_kpF3wsvz.efpUr(cohuu.whjgU, kYyJL6z)) {
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        cOhUU cohuu2 = (cOhUU) obj2;
                        if (cohuu2 != null) {
                            float f6 = cohuu2.UgSSdblux;
                            float UI_f7 = cohuu2.l844Z;
                            float min = Math.min(UI_f7, f6);
                            float max = Math.max(UI_f7, f6);
                            float f8 = cohuu2.ul9uLJUM;
                            hykpauvu.getClass();
                            long j4 = longValue;
                            Float l844Z3 = dk9qfo2.l844Z(hykpauvu, str, str2, j4, new li92Nyw(hykpauvu, str, str2, false, f8, min, max));
                            if (l844Z3 != null) {
                                ADIKda = l844Z3.floatValue();
                                f = max;
                            } else {
                                ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, false, f8, min, max, j4);
                                str = str;
                                f = max;
                                j4 = j4;
                            }
                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, min, f);
                            eLs9D els9d = cohuu2.HFMOOd6dn;
                            if (els9d == null || !els9d.f6rOkeW || els9d.whjgU.isEmpty()) {
                                list = Timeline_xc1.LjzdkTaiR(Double.valueOf(j8bBm6Bc));
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj8 : list3) {
                                    if (EffectDef_kpF3wsvz.efpUr(((cOhUU) obj8).f6rOkeW, str)) {
                                        arrayList3.add(obj8);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                int i18 = 0;
                                for (int size4 = arrayList3.size(); i18 < size4; size4 = size4) {
                                    Object obj9 = arrayList3.get(i18);
                                    i18++;
                                    cOhUU cohuu3 = (cOhUU) obj9;
                                    arrayList4.add(new fGWhN(cohuu3.whjgU, cohuu3.ezDzCv6, cohuu3.l844Z, cohuu3.UgSSdblux, cohuu3.ul9uLJUM, cohuu3.HFMOOd6dn, 96));
                                }
                                int size5 = arrayList4.size();
                                int i19 = 0;
                                while (true) {
                                    if (i19 < size5) {
                                        obj3 = arrayList4.get(i19);
                                        i19++;
                                        if (EffectDef_kpF3wsvz.efpUr(((fGWhN) obj3).f6rOkeW, kYyJL6z)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                list = ((fGWhN) obj3) == null ? Timeline_xc1.LjzdkTaiR(Double.valueOf(j8bBm6Bc)) : Timeline_xc1.LjzdkTaiR(Double.valueOf(EffectDef_p54LN8d.j8bBm6Bc(wpgrIiwlt.f6rOkeW.ADIKda((hykPaUvU) rzxh6a5.ADIKda, str, f6rOkeW.ul9uLJUM, arrayList4, r18, els9d, j8bBm6Bc, j4, dk9qfo2), min, f)));
                            }
                        }
                    }
                    list = null;
                } else {
                    BeBZNROm.ETXmI.getClass();
                    BeBZNROm ETXmI = as1.ETXmI(str2);
                    if (ETXmI == null) {
                        list = null;
                    } else {
                        hykPaUvU hykpauvu3 = (hykPaUvU) rzxh6a5.ADIKda;
                        Timeline_DK9QFO dk9qfo3 = dk9qfo2;
                        List HFMOOd6dn = dk9qfo3.HFMOOd6dn(hykpauvu3, str, ETXmI, longValue);
                        long j5 = longValue;
                        if (HFMOOd6dn == null) {
                            HFMOOd6dn = Timeline_DK9QFO.ezDzCv6(hykpauvu3, str, ETXmI, j5);
                        }
                        if (ETXmI == BeBZNROm.yzolvGg) {
                            ArrayList arrayList5 = null;
                            int i20 = 0;
                            for (Object obj10 : ETXmI.QVd7WzeM) {
                                int DataModel_i21 = i20 + 1;
                                if (i20 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                BeBZNROm.ETXmI.getClass();
                                BeBZNROm pCMOplmOO = as1.pCMOplmOO((PiPCnBQ) obj10);
                                if (pCMOplmOO == null || (z55nqeg = (z55NQeg) dk9qfo3.whjgU.invoke(str, pCMOplmOO.ADIKda)) == null || !z55nqeg.ezDzCv6()) {
                                    j = j5;
                                    dk9qfo = dk9qfo3;
                                } else {
                                    j = j5;
                                    List HFMOOd6dn2 = dk9qfo3.HFMOOd6dn(hykpauvu3, str, pCMOplmOO, j);
                                    dk9qfo = dk9qfo3;
                                    if (HFMOOd6dn2 != null && (d = (Double) BVWVeKmIb.Jtx7w0m(HFMOOd6dn2)) != null && i20 < HFMOOd6dn.size()) {
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList(HFMOOd6dn);
                                        }
                                        arrayList5.set(i20, d);
                                    }
                                }
                                i20 = DataModel_i21;
                                j5 = j;
                                dk9qfo3 = dk9qfo;
                            }
                            if (arrayList5 != null) {
                                list = arrayList5;
                            }
                        }
                        list = HFMOOd6dn;
                    }
                }
                if (list == null) {
                    list = iSrlW8ZYG.ADIKda;
                }
                if (i3 >= 0) {
                    return Timeline_xc1.LjzdkTaiR((i3 < 0 || i3 >= list.size()) ? Double.valueOf(0.0d) : list.get(i3));
                }
                return list;
            case 4:
                uOT3x3828[] uot3x3828Arr = (uOT3x3828[]) obj7;
                wf0ukyY wf0ukyy = (wf0ukyY) obj6;
                int[] iArr3 = (int[]) obj5;
                z8QOJ z8qoj3 = (z8QOJ) obj;
                int length = uot3x3828Arr.length;
                int i22 = 0;
                int i23 = 0;
                while (i22 < length) {
                    uOT3x3828 uot3x38282 = uot3x3828Arr[i22];
                    int i24 = i23 + 1;
                    uot3x38282.getClass();
                    Object wDcZsq = uot3x38282.wDcZsq();
                    m6hN6x m6hn6x = wDcZsq instanceof m6hN6x ? (m6hN6x) wDcZsq : null;
                    EffectDef_ZbzY8 zbzY8 = m6hn6x != null ? m6hn6x.ezDzCv6 : null;
                    z8QOJ.pCMOplmOO(z8qoj3, uot3x38282, iArr3[i23], zbzY8 != null ? zbzY8.UgSSdblux(i3 - uot3x38282.AAWjF6fH, bf7hg) : wf0ukyy.whjgU.f6rOkeW(0, i3 - uot3x38282.AAWjF6fH));
                    i22++;
                    i23 = i24;
                }
                return rHta768t;
            default:
                dLG4I dlg4i = (dLG4I) obj7;
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj6;
                String str5 = (String) obj5;
                shc8cS shc8cs = (shc8cS) obj;
                shc8cs.getClass();
                xsf5ve8ae.getClass();
                QardIN whjgU = xsf5ve8ae.HFMOOd6dn.whjgU(str5);
                if (whjgU != null && shc8cs != whjgU.l844Z) {
                    xsf5ve8ae = EffectDef_t4HKSl2w.wZgCypW(xsf5ve8ae, str5, new PoseTrack_XWtVkYo(28, shc8cs));
                    if (i3 > 0) {
                        float Ads_f9 = shc8cs == shc8cS.INDEX ? i3 / 100.0f : 100.0f / i3;
                        Net_bTOPMZH wZgCypW = MediaCodec_L8WylxF6.wZgCypW(whjgU.whjgU);
                        for (ixQaRVkBD ixqarvkbd : oq9Xze3p.w1oFEcp8((ixQaRVkBD) wZgCypW.ADIKda, (ixQaRVkBD) wZgCypW.AAWjF6fH, (ixQaRVkBD) wZgCypW.QVd7WzeM)) {
                            Timeline_xsf5Ve8AE ADIKda4 = xsf5ve8ae.ADIKda(ixqarvkbd, xsf5ve8ae.whjgU(ixqarvkbd) * Ads_f9);
                            List<AXn6vn2N> UgSSdblux = xsf5ve8ae.UgSSdblux(ixqarvkbd);
                            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                            for (AXn6vn2N aXn6vn2N : UgSSdblux) {
                                arrayList6.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, aXn6vn2N.QVd7WzeM * Ads_f9, null, null, null, 0, null, null, null, null, 2043));
                            }
                            xsf5ve8ae = ADIKda4.AAWjF6fH(ixqarvkbd, arrayList6);
                        }
                    }
                }
                dlg4i.invoke(xsf5ve8ae);
                return rHta768t;
        }
    }

    public /* synthetic */ fnXdGT(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.AAWjF6fH = i;
    }

    public /* synthetic */ fnXdGT(ArrayList arrayList, FcxfHPJn fcxfHPJn, int i, ArrayList arrayList2) {
        this.ADIKda = 0;
        this.QVd7WzeM = arrayList;
        this.yzolvGg = fcxfHPJn;
        this.AAWjF6fH = i;
        this.ETXmI = arrayList2;
    }

    public /* synthetic */ fnXdGT(uOT3x3828[] uot3x3828Arr, wf0ukyY wf0ukyy, int i, int[] iArr) {
        this.ADIKda = 4;
        this.QVd7WzeM = uot3x3828Arr;
        this.ETXmI = wf0ukyy;
        this.AAWjF6fH = i;
        this.yzolvGg = iArr;
    }
}
