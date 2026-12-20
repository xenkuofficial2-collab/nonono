package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class EB0R1dRr {
    public static final fHqyRIS f6rOkeW = new fHqyRIS(479);

    public static P4OAy HFMOOd6dn(float f, List list) {
        int size = list.size() - 1;
        int i = 0;
        if (size <= 0 || f <= ((Number) list.get(0)).floatValue()) {
            return new P4OAy(0, TimelineKeyframeEngine.ezDzCv6);
        }
        if (f >= ((Number) list.get(size)).floatValue()) {
            return new P4OAy(size, TimelineKeyframeEngine.ezDzCv6);
        }
        while (size - i > 1) {
            int i2 = (i + size) >>> 1;
            if (((Number) list.get(i2)).floatValue() <= f) {
                i = i2;
            } else {
                size = i2;
            }
        }
        int i3 = i + 1;
        float floatValue = ((Number) list.get(i3)).floatValue() - ((Number) list.get(i)).floatValue();
        float j8bBm6Bc = floatValue > TimelineKeyframeEngine.ezDzCv6 ? EffectDef_p54LN8d.j8bBm6Bc((f - ((Number) list.get(i)).floatValue()) / floatValue, TimelineKeyframeEngine.ezDzCv6, 1.0f) : 0.0f;
        return j8bBm6Bc >= 1.0f ? new P4OAy(i3, TimelineKeyframeEngine.ezDzCv6) : new P4OAy(i, j8bBm6Bc);
    }

    public static float UgSSdblux(hykPaUvU hykpauvu, wrznDVW wrzndvw, fGWhN fgwhn, long j, Timeline_DK9QFO dk9qfo) {
        boolean Ads_z;
        float f;
        float f2;
        float f3;
        hykPaUvU hykpauvu2;
        String str;
        long j2;
        float ADIKda;
        float f4;
        float j8bBm6Bc;
        eLs9D els9d;
        hykpauvu.getClass();
        wrzndvw.getClass();
        fgwhn.getClass();
        float f5 = fgwhn.ezDzCv6;
        float f6 = fgwhn.ul9uLJUM;
        float min = Math.min(f5, f6);
        float max = Math.max(f5, f6);
        String str2 = wrzndvw.f6rOkeW;
        String str3 = fgwhn.f6rOkeW;
        String ETXmI = x81uH1X.ETXmI(str3, "param:", str3, ":value");
        float UI_f7 = fgwhn.l844Z;
        str2.getClass();
        float f8 = min;
        if (dk9qfo != null) {
            li92Nyw li92nyw = new li92Nyw(hykpauvu, str2, ETXmI, false, UI_f7, f8, max);
            Ads_z = false;
            Float l844Z = dk9qfo.l844Z(hykpauvu, str2, ETXmI, j, li92nyw);
            if (l844Z != null) {
                ADIKda = l844Z.floatValue();
                f4 = max;
                j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f8, f4);
                els9d = fgwhn.pCMOplmOO;
                if (els9d != null || !els9d.f6rOkeW || els9d.whjgU.isEmpty()) {
                    return j8bBm6Bc;
                }
                wpgrIiwlt wpgriiwlt = wpgrIiwlt.f6rOkeW;
                String str4 = wrzndvw.f6rOkeW;
                long j3 = wrzndvw.pCMOplmOO;
                eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
                List list = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
                if (list == null) {
                    list = iSrlW8ZYG.ADIKda;
                }
                return EffectDef_p54LN8d.j8bBm6Bc(wpgriiwlt.ADIKda(hykpauvu, str4, j3, list, fgwhn, els9d, j8bBm6Bc, j, dk9qfo), f8, f4);
            }
            f = UI_f7;
            f2 = f8;
            str2 = str2;
            f3 = max;
            hykpauvu2 = hykpauvu;
            j2 = j;
            str = ETXmI;
        } else {
            Ads_z = false;
            f = UI_f7;
            f2 = f8;
            f3 = max;
            hykpauvu2 = hykpauvu;
            str = ETXmI;
            j2 = j;
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu2, str2, str, Ads_z, f, f2, f3, j2);
        f4 = f3;
        f8 = f2;
        j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f8, f4);
        els9d = fgwhn.pCMOplmOO;
        if (els9d != null) {
        }
        return j8bBm6Bc;
    }

    public static final fHqyRIS ezDzCv6(kQodHQ kqodhq, int i, int i2, int i3) {
        fHqyRIS fhqyris = (fHqyRIS) BVWVeKmIb.rhcemTaC(kqodhq.UgSSdblux, (i3 * i) + i2);
        return fhqyris == null ? fHqyRIS.AAWjF6fH : fhqyris;
    }

    public static fHqyRIS f6rOkeW(QoGMi qoGMi, hykPaUvU hykpauvu, wrznDVW wrzndvw, long j, Timeline_DK9QFO dk9qfo) {
        fHqyRIS fhqyris;
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        fGWhN ezDzCv6;
        qoGMi.getClass();
        hykpauvu.getClass();
        wrzndvw.getClass();
        FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
        if (fibivntCh != null) {
            List<WnMok> list = fibivntCh.whjgU;
            if (!fibivntCh.whjgU()) {
                List<kQodHQ> list2 = fibivntCh.f6rOkeW;
                ArrayList efpUr = EffectDef_sTjtLM2WD.efpUr(qoGMi, wrzndvw);
                if (!list.isEmpty()) {
                    for (WnMok wnMok : list) {
                        String str = wnMok.f6rOkeW;
                        float f = wnMok.ezDzCv6;
                        float f2 = wnMok.whjgU;
                        str.getClass();
                        int size = efpUr.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                yluyeVar2 = null;
                                break;
                            }
                            Object obj = efpUr.get(i);
                            i++;
                            wrznDVW wrzndvw2 = (wrznDVW) obj;
                            eCD0vO1o ecd0vo1o = wrzndvw2.VqSO4Lt;
                            if (ecd0vo1o != null && (ezDzCv6 = ecd0vo1o.ezDzCv6(str)) != null) {
                                yluyeVar2 = new DataModel_yluye(wrzndvw2, ezDzCv6);
                                break;
                            }
                        }
                        if (yluyeVar2 != null) {
                            float UgSSdblux = UgSSdblux(hykpauvu, (wrznDVW) yluyeVar2.ADIKda, (fGWhN) yluyeVar2.AAWjF6fH, j, dk9qfo);
                            float min = Math.min(f2, f);
                            float max = Math.max(f2, f);
                            if (UgSSdblux < min - 1.0E-4f || UgSSdblux > max + 1.0E-4f) {
                                return f6rOkeW;
                            }
                        }
                    }
                }
                if (!list2.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list2.size());
                    for (kQodHQ kqodhq : list2) {
                        DataModel_yluye u7AVZt5 = EffectDef_sTjtLM2WD.u7AVZt5(kqodhq.whjgU, efpUr);
                        if (u7AVZt5 != null) {
                            String str2 = kqodhq.ul9uLJUM;
                            if (str2 == null || kqodhq.l844Z.isEmpty()) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                yluyeVar = EffectDef_sTjtLM2WD.u7AVZt5(str2, efpUr);
                                if (yluyeVar == null) {
                                }
                            } else {
                                yluyeVar = null;
                            }
                            arrayList.add(whjgU(kqodhq, UgSSdblux(hykpauvu, (wrznDVW) u7AVZt5.ADIKda, (fGWhN) u7AVZt5.AAWjF6fH, j, dk9qfo), yluyeVar != null ? UgSSdblux(hykpauvu, (wrznDVW) yluyeVar.ADIKda, (fGWhN) yluyeVar.AAWjF6fH, j, dk9qfo) : TimelineKeyframeEngine.ezDzCv6));
                        }
                    }
                    int size2 = arrayList.size();
                    if (size2 != 0) {
                        if (size2 != 1) {
                            fHqyRIS[] fhqyrisArr = (fHqyRIS[]) arrayList.toArray(new fHqyRIS[0]);
                            int size3 = arrayList.size();
                            float[] fArr = new float[size3];
                            for (int i2 = 0; i2 < size3; i2++) {
                                fArr[i2] = 1.0f;
                            }
                            fhqyris = pCMOplmOO(fhqyrisArr, fArr);
                        } else {
                            fhqyris = (fHqyRIS) arrayList.get(0);
                        }
                        fhqyris.getClass();
                        if (!fhqyris.whjgU()) {
                            return fhqyris;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static float l844Z(r6tv99dhV r6tv99dhv, wrznDVW wrzndvw, fGWhN fgwhn, long j, Timeline_DK9QFO dk9qfo) {
        long j2;
        String str;
        String str2;
        r6tv99dhV r6tv99dhv2;
        float ADIKda;
        r6tv99dhv.getClass();
        wrzndvw.getClass();
        fgwhn.getClass();
        float f = fgwhn.ezDzCv6;
        float f2 = fgwhn.ul9uLJUM;
        float min = Math.min(f, f2);
        float max = Math.max(f, f2);
        String str3 = wrzndvw.f6rOkeW;
        String str4 = fgwhn.f6rOkeW;
        String ETXmI = x81uH1X.ETXmI(str4, "param:", str4, ":value");
        float f3 = fgwhn.l844Z;
        str3.getClass();
        boolean Ads_z = false;
        if (dk9qfo != null) {
            li92Nyw li92nyw = new li92Nyw(r6tv99dhv, str3, ETXmI, false, f3, min, max);
            min = min;
            max = max;
            Float l844Z = dk9qfo.l844Z(r6tv99dhv, str3, ETXmI, j, li92nyw);
            if (l844Z != null) {
                ADIKda = l844Z.floatValue();
                return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, min, max);
            }
            f3 = f3;
            Ads_z = false;
            str = ETXmI;
            str2 = str3;
            r6tv99dhv2 = r6tv99dhv;
            j2 = j;
        } else {
            j2 = j;
            str = ETXmI;
            str2 = str3;
            r6tv99dhv2 = r6tv99dhv;
        }
        ADIKda = Timeline_t78RT.ADIKda(r6tv99dhv2, str2, str, Ads_z, f3, min, max, j2);
        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, min, max);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [LQieKsISC] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    public static fHqyRIS pCMOplmOO(fHqyRIS[] fhqyrisArr, float[] fArr) {
        float f;
        LinkedHashMap linkedHashMap;
        boolean Ads_z;
        Iterator it;
        fHqyRIS[] fhqyrisArr2 = fhqyrisArr;
        fhqyrisArr2.getClass();
        int length = fArr.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            f = TimelineKeyframeEngine.ezDzCv6;
            if (i2 >= length) {
                break;
            }
            if (fArr[i2] != TimelineKeyframeEngine.ezDzCv6) {
                i3++;
                i = i2;
            }
            i2++;
        }
        if (i3 == 0) {
            return fHqyRIS.AAWjF6fH;
        }
        boolean z2 = true;
        if (i3 == 1 && fArr[i] == 1.0f) {
            return fhqyrisArr2[i];
        }
        int length2 = fhqyrisArr2.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length2; i5++) {
            if (fArr[i5] != TimelineKeyframeEngine.ezDzCv6) {
                i4 = Math.max(i4, fhqyrisArr2[i5].pCMOplmOO.size());
            }
        }
        LinkedHashMap linkedHashMap2 = null;
        float[] fArr2 = i4 > 0 ? new float[i4] : null;
        int length3 = fhqyrisArr2.length;
        LinkedHashMap linkedHashMap3 = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float UI_f7 = 0.0f;
        int i6 = 0;
        while (i6 < length3) {
            float f8 = fArr[i6];
            if (f8 == f) {
                Ads_z = z2;
            } else {
                Ads_z = z2;
                fHqyRIS fhqyris = fhqyrisArr2[i6];
                float Ads_f9 = fhqyris.f6rOkeW;
                List list = fhqyris.pCMOplmOO;
                Map map = fhqyris.HFMOOd6dn;
                Map map2 = fhqyris.ADIKda;
                f2 += Ads_f9 * f8;
                f3 += fhqyris.whjgU * f8;
                f4 += fhqyris.ezDzCv6 * f8;
                f5 += fhqyris.ul9uLJUM * f8;
                f6 += fhqyris.l844Z * f8;
                UI_f7 = (fhqyris.UgSSdblux * f8) + UI_f7;
                if (!map2.isEmpty()) {
                    if (linkedHashMap3 == null) {
                        linkedHashMap3 = new LinkedHashMap();
                    }
                    for (Map.Entry entry : map2.entrySet()) {
                        String str = (String) entry.getKey();
                        float floatValue = ((Number) entry.getValue()).floatValue();
                        Float f10 = (Float) linkedHashMap3.get(str);
                        linkedHashMap3.put(str, Float.valueOf((floatValue * f8) + (f10 != null ? f10.floatValue() : TimelineKeyframeEngine.ezDzCv6)));
                    }
                }
                if (!map.isEmpty()) {
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                    }
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        String str2 = (String) entry2.getKey();
                        yVubfW yvubfw = (yVubfW) entry2.getValue();
                        Object obj = linkedHashMap2.get(str2);
                        if (obj == null) {
                            it = it2;
                            float[] fArr3 = new float[2];
                            linkedHashMap2.put(str2, fArr3);
                            obj = fArr3;
                        } else {
                            it = it2;
                        }
                        float[] fArr4 = (float[]) obj;
                        fArr4[0] = (yvubfw.f6rOkeW * f8) + fArr4[0];
                        fArr4[Ads_z ? 1 : 0] = (yvubfw.whjgU * f8) + fArr4[Ads_z ? 1 : 0];
                        it2 = it;
                    }
                }
                if (fArr2 != null) {
                    int size = list.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        fArr2[i7] = (((Number) list.get(i7)).floatValue() * f8) + fArr2[i7];
                    }
                }
            }
            i6++;
            fhqyrisArr2 = fhqyrisArr;
            z2 = Ads_z;
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        boolean z3 = z2;
        ?? r0 = LQieKsISC.ADIKda;
        if (linkedHashMap2 != null) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap2.size()));
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                Object key = entry3.getKey();
                float[] fArr5 = (float[]) entry3.getValue();
                linkedHashMap4.put(key, new yVubfW(fArr5[0], fArr5[z3 ? 1 : 0]));
            }
            linkedHashMap = linkedHashMap4;
        } else {
            linkedHashMap = r0;
        }
        return new fHqyRIS(f2, f3, f4, f5, f6, UI_f7, linkedHashMap, fArr2 != null ? vgE25n5N.Wfzx5PyIL(fArr2) : iSrlW8ZYG.ADIKda, linkedHashMap3 != null ? linkedHashMap3 : r0);
    }

    public static fHqyRIS ul9uLJUM(fHqyRIS[] fhqyrisArr, float[] fArr) {
        fHqyRIS pCMOplmOO = pCMOplmOO(fhqyrisArr, fArr);
        for (fHqyRIS fhqyris : fhqyrisArr) {
            Set<String> keySet = fhqyris.ADIKda.keySet();
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                for (String str : keySet) {
                    str.getClass();
                    if (FrFCZD.nRQYckxJL(str)) {
                        int length = fArr.length;
                        int i = 0;
                        for (int i2 = 0; i2 < length; i2++) {
                            if (fArr[i2] >= fArr[i]) {
                                i = i2;
                            }
                        }
                        HashSet hashSet = new HashSet();
                        for (fHqyRIS fhqyris2 : fhqyrisArr) {
                            for (String str2 : fhqyris2.ADIKda.keySet()) {
                                str2.getClass();
                                if (FrFCZD.nRQYckxJL(str2)) {
                                    hashSet.add(str2);
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(pCMOplmOO.ADIKda);
                        Iterator it = hashSet.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            String str3 = (String) next;
                            Float f = (Float) fhqyrisArr[i].ADIKda.get(str3);
                            float floatValue = f != null ? f.floatValue() : 0.0f;
                            if (floatValue == TimelineKeyframeEngine.ezDzCv6) {
                                linkedHashMap.remove(str3);
                            } else {
                                linkedHashMap.put(str3, Float.valueOf(floatValue));
                            }
                        }
                        return fHqyRIS.f6rOkeW(pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, linkedHashMap, 255);
                    }
                }
            }
        }
        return pCMOplmOO;
    }

    public static fHqyRIS whjgU(kQodHQ kqodhq, float f, float f2) {
        kqodhq.getClass();
        List list = kqodhq.l844Z;
        List list2 = kqodhq.ezDzCv6;
        int size = list2.size();
        if (size == 0 || kqodhq.UgSSdblux.isEmpty()) {
            return fHqyRIS.AAWjF6fH;
        }
        P4OAy HFMOOd6dn = HFMOOd6dn(f, list2);
        float f3 = HFMOOd6dn.whjgU;
        int i = HFMOOd6dn.f6rOkeW;
        if (kqodhq.ul9uLJUM == null || list.isEmpty()) {
            return f3 == TimelineKeyframeEngine.ezDzCv6 ? ezDzCv6(kqodhq, size, i, 0) : ul9uLJUM(new fHqyRIS[]{ezDzCv6(kqodhq, size, i, 0), ezDzCv6(kqodhq, size, i + 1, 0)}, new float[]{1.0f - f3, f3});
        }
        P4OAy HFMOOd6dn2 = HFMOOd6dn(f2, list);
        float f4 = HFMOOd6dn2.whjgU;
        int i2 = HFMOOd6dn2.f6rOkeW;
        int i3 = f3 == TimelineKeyframeEngine.ezDzCv6 ? i : i + 1;
        int i4 = f4 == TimelineKeyframeEngine.ezDzCv6 ? i2 : i2 + 1;
        fHqyRIS[] fhqyrisArr = {ezDzCv6(kqodhq, size, i, i2), ezDzCv6(kqodhq, size, i3, i2), ezDzCv6(kqodhq, size, i, i4), ezDzCv6(kqodhq, size, i3, i4)};
        float f5 = 1.0f - f3;
        float f6 = 1.0f - f4;
        return ul9uLJUM(fhqyrisArr, new float[]{f6 * f5, f6 * f3, f5 * f4, f3 * f4});
    }
}
