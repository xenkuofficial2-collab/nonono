package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_mH4x0fxI {
    public static volatile List f6rOkeW = iSrlW8ZYG.ADIKda;

    public static final float AAWjF6fH(String str, String str2, Map map) {
        str.getClass();
        if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return ((Number) P70L5.EdgpIq("light:" + str + ":" + str2, map)).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v38 */
    public static PoseTrack_gUo9vfan ADIKda(PoseTrack_gUo9vfan guo9vfan, Map map) {
        H2ruV h2ruV;
        PoseTrack_gUo9vfan guo9vfan2;
        moqyAYg moqyayg;
        H2ruV h2ruV2;
        guo9vfan.getClass();
        AT7YH2do aT7YH2do = guo9vfan.ETXmI;
        map.getClass();
        List l844Z = l844Z(guo9vfan);
        ArrayList arrayList = new ArrayList();
        for (Object obj : l844Z) {
            byduVZTB byduvztb = (byduVZTB) obj;
            if (byduvztb.ul9uLJUM && !oq9Xze3p.w1oFEcp8("shader", "alphaMode", "doubleSided").contains(byduvztb.ezDzCv6)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str = ((byduVZTB) obj2).whjgU;
            Object obj3 = linkedHashMap.get(str);
            if (obj3 == null) {
                obj3 = lwH0w.rj2oTU(str, linkedHashMap);
            }
            ((List) obj3).add(obj2);
        }
        PoseTrack_gUo9vfan JDp16 = EffectDef_kg2B870dM.JDp16(guo9vfan, map);
        Map map2 = guo9vfan.LjzdkTaiR;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            String str2 = (String) entry.getKey();
            float floatValue = ((Number) entry.getValue()).floatValue();
            Float f = (Float) map.get(EffectDef_gFtJR2g0.efpUr(str2));
            if (f != null) {
                floatValue = f.floatValue();
            }
            linkedHashMap2.put(key, Float.valueOf(EffectDef_gFtJR2g0.JDp16(floatValue)));
        }
        BNCXrIt bNCXrIt = JDp16.rj2oTU;
        vIMA6 vima6 = JDp16.v1apS;
        x2H0KUDb1 x2h0kudb1 = JDp16.ul9uLJUM;
        List<kwxop> list = guo9vfan.ADIKda;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (kwxop kwxopVar : list) {
            String str3 = (String) Lpyiv.f6rOkeW.get((int) QVd7WzeM(map, kwxopVar, "shader"));
            String str4 = (String) Lpyiv.whjgU.get((int) QVd7WzeM(map, kwxopVar, "alphaMode"));
            boolean Ads_z = QVd7WzeM(map, kwxopVar, "doubleSided") >= 0.5f;
            Map map3 = kwxopVar.ul9uLJUM;
            Iterable iterable = (Iterable) P70L5.EdgpIq(kwxopVar.f6rOkeW, linkedHashMap);
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(iterable, 10));
            x2H0KUDb1 x2h0kudb12 = x2h0kudb1;
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv);
            for (Iterator it = iterable.iterator(); it.hasNext(); it = it) {
                String str5 = ((byduVZTB) it.next()).ezDzCv6;
                linkedHashMap4.put(str5, Float.valueOf(QVd7WzeM(map, kwxopVar, str5)));
            }
            arrayList2.add(kwxop.f6rOkeW(kwxopVar, null, null, str3, P70L5.QsFrG(map3, linkedHashMap4), null, str4, Ads_z, 19));
            linkedHashMap = linkedHashMap3;
            x2h0kudb1 = x2h0kudb12;
        }
        x2H0KUDb1 x2h0kudb13 = x2h0kudb1;
        AT7YH2do aT7YH2do2 = guo9vfan.ETXmI;
        LP8aN lP8aN = new LP8aN(AAWjF6fH("ao", "strength", map), AAWjF6fH("ao", "radius", map), AAWjF6fH("ao", "enabled", map) >= 0.5f);
        w3fDSVV w3fdsvv = aT7YH2do.HFMOOd6dn;
        boolean z2 = AAWjF6fH("shadow", "enabled", map) >= 0.5f;
        boolean z3 = AAWjF6fH("shadow", "catcher", map) >= 0.5f;
        float AAWjF6fH = AAWjF6fH("shadow", "strength", map);
        float AAWjF6fH2 = AAWjF6fH("shadow", "softness", map);
        float AAWjF6fH3 = AAWjF6fH("shadow", "catcherOffset", map);
        w3fdsvv.getClass();
        w3fDSVV w3fdsvv2 = new w3fDSVV(z2, AAWjF6fH, AAWjF6fH2, z3, AAWjF6fH3);
        float AAWjF6fH4 = AAWjF6fH("ambient", "intensity", map);
        String str6 = "color.r";
        String str7 = "color.g";
        H2ruV h2ruV3 = new H2ruV(AAWjF6fH("ambient", "color.r", map), AAWjF6fH("ambient", "color.g", map), AAWjF6fH("ambient", "color.Ads_b", map));
        moqyAYg moqyayg2 = aT7YH2do.l844Z;
        if (moqyayg2 != null) {
            guo9vfan2 = null;
            h2ruV = h2ruV3;
            moqyayg = moqyAYg.f6rOkeW(moqyayg2, AAWjF6fH("environment", "intensity", map), AAWjF6fH("environment", "rotation", map), 3);
        } else {
            h2ruV = h2ruV3;
            guo9vfan2 = null;
            moqyayg = null;
        }
        List list2 = aT7YH2do.UgSSdblux;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            KluSSK kluSSK = (KluSSK) it2.next();
            String str8 = kluSSK.f6rOkeW;
            float AAWjF6fH5 = AAWjF6fH(str8, "direction.x", map);
            Iterator it3 = it2;
            float AAWjF6fH6 = AAWjF6fH(str8, "direction.y", map);
            float AAWjF6fH7 = AAWjF6fH(str8, "direction.Ads_z", map);
            if (Math.abs(AAWjF6fH5) > Float.MAX_VALUE || Math.abs(AAWjF6fH6) > Float.MAX_VALUE || Math.abs(AAWjF6fH7) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                return guo9vfan2;
            }
            float f2 = (AAWjF6fH7 * AAWjF6fH7) + (AAWjF6fH6 * AAWjF6fH6) + (AAWjF6fH5 * AAWjF6fH5);
            BNCXrIt bNCXrIt2 = bNCXrIt;
            String str9 = str6;
            String str10 = str7;
            H2ruV h2ruV4 = new H2ruV(AAWjF6fH(str8, str6, map), AAWjF6fH(str8, str7, map), AAWjF6fH(str8, "color.Ads_b", map));
            float AAWjF6fH8 = AAWjF6fH(str8, "intensity", map);
            if (f2 > 1.0E-12f) {
                float sqrt = (float) Math.sqrt(f2);
                if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                    Analytics_hLre3N.wZgCypW("Degenerate model normal");
                    return guo9vfan2;
                }
                float f3 = 1.0f / sqrt;
                h2ruV2 = new H2ruV(AAWjF6fH5 * f3, AAWjF6fH6 * f3, f3 * AAWjF6fH7);
            } else {
                h2ruV2 = kluSSK.whjgU;
            }
            arrayList3.add(KluSSK.f6rOkeW(kluSSK, h2ruV2, AAWjF6fH8, h2ruV4, null, TimelineKeyframeEngine.ezDzCv6, 497));
            it2 = it3;
            str6 = str9;
            bNCXrIt = bNCXrIt2;
            str7 = str10;
        }
        BNCXrIt bNCXrIt3 = bNCXrIt;
        AT7YH2do f6rOkeW2 = AT7YH2do.f6rOkeW(aT7YH2do2, null, AAWjF6fH4, h2ruV, moqyayg, arrayList3, w3fdsvv2, false, null, lP8aN, 389);
        Map map4 = guo9vfan.rGxYDgGQl;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(P70L5.ABtCvv(map4.size()));
        for (Map.Entry entry2 : map4.entrySet()) {
            Object key2 = entry2.getKey();
            String str11 = (String) entry2.getKey();
            H2ruV h2ruV5 = (H2ruV) entry2.getValue();
            Float f4 = (Float) map.get(EffectDef_ts0.WfEYtijf(str11, 'x'));
            float floatValue2 = f4 != null ? f4.floatValue() : h2ruV5.f6rOkeW;
            Float f5 = (Float) map.get(EffectDef_ts0.WfEYtijf(str11, 'y'));
            float floatValue3 = f5 != null ? f5.floatValue() : h2ruV5.whjgU;
            Float f6 = (Float) map.get(EffectDef_ts0.WfEYtijf(str11, 'Ads_z'));
            linkedHashMap5.put(key2, new H2ruV(floatValue2, floatValue3, f6 != null ? f6.floatValue() : h2ruV5.ezDzCv6));
        }
        List<ziZyFV> list3 = guo9vfan.u7AVZt5;
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
        for (ziZyFV zizyfv : list3) {
            H2ruV h2ruV6 = QZ1oqTZB.f6rOkeW;
            ArrayList HFMOOd6dn = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
            int size2 = HFMOOd6dn.size();
            ziZyFV zizyfv2 = zizyfv;
            int i2 = 0;
            while (i2 < size2) {
                Object obj4 = HFMOOd6dn.get(i2);
                i2++;
                String str12 = (String) obj4;
                H2ruV h2ruV7 = QZ1oqTZB.f6rOkeW;
                Float UI_f7 = (Float) map.get(QZ1oqTZB.whjgU(zizyfv.f6rOkeW, str12));
                if (UI_f7 != null) {
                    zizyfv2 = QZ1oqTZB.ETXmI(zizyfv2, str12, UI_f7.floatValue());
                }
            }
            arrayList4.add(zizyfv2);
        }
        List<Z0ijdx5D> list4 = guo9vfan.nccOKIk2y;
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list4, 10));
        for (Z0ijdx5D z0ijdx5D : list4) {
            Float f8 = (Float) map.get(EffectDef_AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW));
            if (f8 != null) {
                float abs = Math.abs(f8.floatValue());
                ?? UI_r6 = f8;
                if (abs > Float.MAX_VALUE) {
                    UI_r6 = guo9vfan2;
                }
                if (UI_r6 != 0) {
                    z0ijdx5D = Z0ijdx5D.f6rOkeW(z0ijdx5D, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, false, EffectDef_p54LN8d.j8bBm6Bc(UI_r6.floatValue(), TimelineKeyframeEngine.ezDzCv6, 100.0f), 1023);
                }
            }
            arrayList5.add(z0ijdx5D);
        }
        return HFMOOd6dn(PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, x2h0kudb13, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList2, null, f6rOkeW2, null, null, bNCXrIt3, linkedHashMap5, null, vima6, linkedHashMap2, null, arrayList4, arrayList5, null, 76805879), map);
    }

    public static byduVZTB ETXmI(Z0ijdx5D z0ijdx5D) {
        z0ijdx5D.getClass();
        String K9OlLG = EffectDef_AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW);
        String str = z0ijdx5D.f6rOkeW;
        int i = Token.CATCH;
        return new byduVZTB(z0ijdx5D.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 100.0f, i, K9OlLG, str, "weight");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0082  */
    /* JADX WARN: Type inference failed for: r4v16, types: [LQieKsISC] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_gUo9vfan HFMOOd6dn(PoseTrack_gUo9vfan guo9vfan, Map map) {
        ?? linkedHashMap;
        Map linkedHashMap2;
        int i;
        ArrayList arrayList;
        char c;
        int i2;
        double d;
        double[] NypfFTf;
        PoseTrack_gUo9vfan guo9vfan2 = guo9vfan;
        guo9vfan2.getClass();
        List<PoseTrack_YF7Lw> list = guo9vfan2.kYyJL6z;
        map.getClass();
        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
        List<ziZyFV> list2 = guo9vfan2.u7AVZt5;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                WewPgth wewPgth = ((ziZyFV) it.next()).ezDzCv6;
                WewPgth wewPgth2 = WewPgth.ETXmI;
                if (wewPgth == wewPgth2) {
                    HashSet hashSet = new HashSet();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(((PoseTrack_YF7Lw) it2.next()).f6rOkeW);
                    }
                    linkedHashMap = new LinkedHashMap();
                    for (ziZyFV zizyfv : list2) {
                        if (zizyfv.ezDzCv6 == wewPgth2) {
                            QZ1oqTZB.UgSSdblux(hashSet, linkedHashMap, zizyfv.wZgCypW, zizyfv.QVd7WzeM);
                            QZ1oqTZB.UgSSdblux(hashSet, linkedHashMap, zizyfv.K9OlLG, (zizyfv.qLct9R1Ik ? -1.0f : 1.0f) * zizyfv.ETXmI);
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
                        if (ABtCvv < 16) {
                            ABtCvv = 16;
                        }
                        linkedHashMap2 = new LinkedHashMap(ABtCvv);
                        for (PoseTrack_YF7Lw yF7Lw : list) {
                            String rj2oTU = EffectDef_vg0.rj2oTU(yF7Lw.f6rOkeW);
                            Float f = (Float) map.get(rj2oTU);
                            float floatValue = f != null ? f.floatValue() : yF7Lw.l844Z;
                            Float f2 = (Float) linkedHashMap.get(yF7Lw.f6rOkeW);
                            if (f2 != null) {
                                floatValue = EffectDef_p54LN8d.j8bBm6Bc(f2.floatValue() + floatValue, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM);
                            }
                            linkedHashMap2.put(rj2oTU, Float.valueOf(floatValue));
                        }
                    } else {
                        linkedHashMap2 = map;
                    }
                    H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
                    if (!list.isEmpty()) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = ((PoseTrack_YF7Lw) it3.next()).UgSSdblux.iterator();
                            while (it4.hasNext()) {
                                for (String str : ((PoseTrack_Xt3f2) it4.next()).whjgU.keySet()) {
                                    if (!linkedHashMap3.containsKey(str)) {
                                        linkedHashMap3.put(str, new double[]{0.0d, 0.0d, 0.0d, 1.0d});
                                    }
                                }
                            }
                        }
                        if (!linkedHashMap3.isEmpty()) {
                            for (PoseTrack_YF7Lw yF7Lw2 : list) {
                                Float f3 = (Float) linkedHashMap2.get(EffectDef_vg0.rj2oTU(yF7Lw2.f6rOkeW));
                                for (Map.Entry entry : EffectDef_vg0.oi1me3gJ(yF7Lw2, f3 != null ? f3.floatValue() : yF7Lw2.l844Z).entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    linkedHashMap3.put(str2, Graphics_k91.BeCsUfuE((double[]) P70L5.EdgpIq(str2, linkedHashMap3), (double[]) entry.getValue()));
                                }
                            }
                            Map map2 = guo9vfan2.rGxYDgGQl;
                            map2.getClass();
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(map2);
                            for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                                String str3 = (String) entry2.getKey();
                                double[] dArr = (double[]) entry2.getValue();
                                H2ruV h2ruV3 = (H2ruV) linkedHashMap4.get(str3);
                                if (h2ruV3 != null || linkedHashMap4.size() < 1024) {
                                    if (!Graphics_k91.rDKpR1(0.001d, dArr)) {
                                        h2ruV3 = h2ruV3 == null ? Graphics_k91.nccOKIk2y(dArr) : Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(dArr, Graphics_k91.NypfFTf(h2ruV3)));
                                    } else if (h2ruV3 == null) {
                                        h2ruV3 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    }
                                    linkedHashMap4.put(str3, h2ruV3);
                                }
                            }
                            i = 4;
                            guo9vfan2 = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, linkedHashMap4, null, null, null, null, null, null, null, 133693439);
                            PoseTrack_gUo9vfan guo9vfan3 = guo9vfan2;
                            List list3 = guo9vfan3.u7AVZt5;
                            arrayList = new ArrayList();
                            for (Object obj : list3) {
                                if (((ziZyFV) obj).ezDzCv6 == WewPgth.QVd7WzeM) {
                                    arrayList.add(obj);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                return guo9vfan3;
                            }
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                for (String str4 : ((ziZyFV) obj2).ul9uLJUM) {
                                    if (!linkedHashMap5.containsKey(str4)) {
                                        double[] dArr2 = new double[i];
                                        // fill-array-data instruction
                                        dArr2[0] = 0.0d;
                                        dArr2[1] = 0.0d;
                                        dArr2[2] = 0.0d;
                                        dArr2[3] = 1.0d;
                                        linkedHashMap5.put(str4, dArr2);
                                    }
                                }
                            }
                            int size2 = arrayList.size();
                            for (int i4 = 0; i4 < size2; i4 = i2) {
                                Object obj3 = arrayList.get(i4);
                                int i5 = i4 + 1;
                                ziZyFV zizyfv2 = (ziZyFV) obj3;
                                float f4 = zizyfv2.yzolvGg;
                                List<String> list4 = zizyfv2.ul9uLJUM;
                                double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(f4 / 100.0d, 0.0d, 1.0d) * (zizyfv2.LyrUgTu ? 1.0d / list4.size() : 1.0d);
                                H2ruV h2ruV4 = zizyfv2.AAWjF6fH;
                                if (lfEweIeJ <= 0.0d || lfEweIeJ >= 1.0d) {
                                    c = 1;
                                    i2 = i5;
                                    d = 1.0d;
                                } else {
                                    float f5 = h2ruV4.f6rOkeW;
                                    d = 1.0d;
                                    float f6 = h2ruV4.ezDzCv6;
                                    float UI_f7 = h2ruV4.whjgU;
                                    if ((Math.abs(f5) > 1.0E-4f ? 1 : 0) + (Math.abs(UI_f7) > 1.0E-4f ? 1 : 0) + (Math.abs(f6) > 1.0E-4f ? 1 : 0) == 1) {
                                        float f8 = (float) (h2ruV4.f6rOkeW * lfEweIeJ);
                                        i2 = i5;
                                        float Ads_f9 = (float) (UI_f7 * lfEweIeJ);
                                        float f10 = (float) (f6 * lfEweIeJ);
                                        if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE) {
                                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                            return null;
                                        }
                                        double w1oFEcp8 = Graphics_k91.w1oFEcp8(f8);
                                        double w1oFEcp82 = Graphics_k91.w1oFEcp8(Ads_f9);
                                        double w1oFEcp83 = Graphics_k91.w1oFEcp8(f10);
                                        double sin = Math.sin(w1oFEcp8);
                                        double cos = Math.cos(w1oFEcp8);
                                        double[] dArr3 = new double[i];
                                        dArr3[0] = sin;
                                        dArr3[1] = 0.0d;
                                        dArr3[2] = 0.0d;
                                        dArr3[3] = cos;
                                        double sin2 = Math.sin(w1oFEcp82);
                                        double cos2 = Math.cos(w1oFEcp82);
                                        double[] dArr4 = new double[i];
                                        dArr4[0] = 0.0d;
                                        dArr4[1] = sin2;
                                        dArr4[2] = 0.0d;
                                        dArr4[3] = cos2;
                                        double sin3 = Math.sin(w1oFEcp83);
                                        double cos3 = Math.cos(w1oFEcp83);
                                        double[] dArr5 = new double[i];
                                        dArr5[0] = 0.0d;
                                        dArr5[1] = 0.0d;
                                        dArr5[2] = sin3;
                                        dArr5[3] = cos3;
                                        NypfFTf = Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(dArr5, dArr4), dArr3);
                                        if (Graphics_k91.rDKpR1(0.001d, NypfFTf)) {
                                            for (String str5 : list4) {
                                                linkedHashMap5.put(str5, Graphics_k91.BeCsUfuE((double[]) P70L5.EdgpIq(str5, linkedHashMap5), NypfFTf));
                                            }
                                        }
                                    } else {
                                        c = 1;
                                        i2 = i5;
                                    }
                                }
                                NypfFTf = Graphics_k91.NypfFTf(h2ruV4);
                                if (lfEweIeJ < d) {
                                    if (lfEweIeJ <= 0.0d) {
                                        NypfFTf = new double[i];
                                        // fill-array-data instruction
                                        NypfFTf[0] = 0.0d;
                                        NypfFTf[1] = 0.0d;
                                        NypfFTf[2] = 0.0d;
                                        NypfFTf[3] = 1.0d;
                                    } else {
                                        double d2 = NypfFTf[0];
                                        double d3 = NypfFTf[c];
                                        double d4 = (d3 * d3) + (d2 * d2);
                                        double d5 = NypfFTf[2];
                                        double sqrt = Math.sqrt((d5 * d5) + d4);
                                        if (sqrt < 1.0E-12d) {
                                            NypfFTf = new double[i];
                                            // fill-array-data instruction
                                            NypfFTf[0] = 0.0d;
                                            NypfFTf[1] = 0.0d;
                                            NypfFTf[2] = 0.0d;
                                            NypfFTf[3] = 1.0d;
                                        } else {
                                            double atan2 = Math.atan2(sqrt, NypfFTf[3]) * lfEweIeJ;
                                            double sin4 = Math.sin(atan2) / sqrt;
                                            double d6 = NypfFTf[0] * sin4;
                                            double d7 = NypfFTf[c] * sin4;
                                            double d8 = NypfFTf[2] * sin4;
                                            double cos4 = Math.cos(atan2);
                                            NypfFTf = new double[i];
                                            NypfFTf[0] = d6;
                                            NypfFTf[c] = d7;
                                            NypfFTf[2] = d8;
                                            NypfFTf[3] = cos4;
                                        }
                                    }
                                }
                                if (Graphics_k91.rDKpR1(0.001d, NypfFTf)) {
                                }
                            }
                            Map map3 = guo9vfan3.rGxYDgGQl;
                            map3.getClass();
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap(map3);
                            for (Map.Entry entry3 : linkedHashMap5.entrySet()) {
                                String str6 = (String) entry3.getKey();
                                double[] dArr6 = (double[]) entry3.getValue();
                                H2ruV h2ruV5 = (H2ruV) linkedHashMap6.get(str6);
                                if (h2ruV5 == null && linkedHashMap6.size() >= 1024) {
                                }
                                if (!Graphics_k91.rDKpR1(0.001d, dArr6)) {
                                    h2ruV5 = h2ruV5 == null ? Graphics_k91.nccOKIk2y(dArr6) : Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(dArr6, Graphics_k91.NypfFTf(h2ruV5)));
                                } else if (h2ruV5 == null) {
                                    h2ruV5 = QZ1oqTZB.f6rOkeW;
                                }
                                linkedHashMap6.put(str6, h2ruV5);
                            }
                            return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, linkedHashMap6, null, null, null, null, null, null, null, 133693439);
                        }
                    }
                    i = 4;
                    PoseTrack_gUo9vfan guo9vfan32 = guo9vfan2;
                    List list32 = guo9vfan32.u7AVZt5;
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                }
            }
        }
        linkedHashMap = LQieKsISC.ADIKda;
        if (linkedHashMap.isEmpty()) {
        }
        H2ruV h2ruV22 = QZ1oqTZB.f6rOkeW;
        if (!list.isEmpty()) {
        }
        i = 4;
        PoseTrack_gUo9vfan guo9vfan322 = guo9vfan2;
        List list322 = guo9vfan322.u7AVZt5;
        arrayList = new ArrayList();
        while (r1.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r3.equals("y") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0052, code lost:
    
        return defpackage.H2ruV.f6rOkeW(r5, defpackage.TimelineKeyframeEngine.ezDzCv6, r4, defpackage.TimelineKeyframeEngine.ezDzCv6, 5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if (r3.equals("x") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return defpackage.H2ruV.f6rOkeW(r5, r4, defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (r3.equals("r") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r3.equals("g") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final H2ruV LyrUgTu(byduVZTB byduvztb, float f, H2ruV h2ruV) {
        String str = byduvztb.ezDzCv6;
        String Jtx7w0m = FrFCZD.Jtx7w0m(str, '.', str);
        int hashCode = Jtx7w0m.hashCode();
        if (hashCode != 103) {
            if (hashCode != 114) {
                if (hashCode != 120) {
                    if (hashCode == 121) {
                    }
                }
                return H2ruV.f6rOkeW(h2ruV, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, 3);
            }
        }
    }

    public static final float QVd7WzeM(Map map, kwxop kwxopVar, String str) {
        String str2 = kwxopVar.f6rOkeW;
        str2.getClass();
        str.getClass();
        if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return ((Number) P70L5.EdgpIq("mat:" + str2 + ":" + str, map)).floatValue();
    }

    public static byduVZTB UgSSdblux(PoseTrack_YF7Lw yF7Lw) {
        yF7Lw.getClass();
        return new byduVZTB(yF7Lw.l844Z, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM, Token.CATCH, EffectDef_vg0.rj2oTU(yF7Lw.f6rOkeW), yF7Lw.f6rOkeW, ES6Iterator.VALUE_PROPERTY);
    }

    public static /* synthetic */ void ezDzCv6(keVpa kevpa, String str, String str2, float f, float f2, int i) {
        if ((i & 32) != 0) {
            f2 = 1.0f;
        }
        whjgU(kevpa, str, str2, f, TimelineKeyframeEngine.ezDzCv6, f2);
    }

    public static void f6rOkeW(kwxop kwxopVar, keVpa kevpa, String str, float f, float f2, float f3, float f4, int i) {
        float f5;
        float f6 = (i & 16) != 0 ? TimelineKeyframeEngine.ezDzCv6 : f2;
        float UI_f7 = (i & 32) != 0 ? 1.0f : f3;
        boolean Ads_z = (i & 64) == 0;
        if ((i & Token.CATCH) != 0) {
            Float f8 = (Float) kwxopVar.ul9uLJUM.get(str);
            f5 = f8 != null ? f8.floatValue() : f;
        } else {
            f5 = f4;
        }
        String str2 = kwxopVar.f6rOkeW;
        str2.getClass();
        if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
        } else {
            kevpa.add(new byduVZTB(H6OWkXZ5h.rj2oTU("mat:", str2, ":", str), kwxopVar.f6rOkeW, str, true, f5, Math.min(f6, f5), Math.max(UI_f7, f5), Ads_z));
        }
    }

    public static List l844Z(PoseTrack_gUo9vfan guo9vfan) {
        Object obj;
        guo9vfan.getClass();
        List list = f6rOkeW;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((DataModel_yluye) obj).ADIKda == guo9vfan) {
                break;
            }
        }
        DataModel_yluye yluyeVar = (DataModel_yluye) obj;
        if (yluyeVar != null) {
            return (List) yluyeVar.AAWjF6fH;
        }
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        Map map = guo9vfan.LjzdkTaiR;
        AT7YH2do aT7YH2do = guo9vfan.ETXmI;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            float floatValue = ((Number) entry.getValue()).floatValue();
            str.getClass();
            yzolvGg.add(new byduVZTB(floatValue, -2.0f, 2.0f, Token.CATCH, EffectDef_gFtJR2g0.efpUr(str), "morph", str));
        }
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        if (bNCXrIt != null) {
            yzolvGg.add(new byduVZTB(bNCXrIt.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, 4000.0f, Token.CATCH, "text:depth", "text", "depth"));
            yzolvGg.add(new byduVZTB(bNCXrIt.pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, 0.06f, Token.CATCH, "text:bevel", "text", "bevel"));
        }
        vIMA6 vima6 = guo9vfan.v1apS;
        if (vima6 != null) {
            yzolvGg.add(new byduVZTB(vima6.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 4000.0f, Token.CATCH, "shape:depth", "shape", "depth"));
            yzolvGg.add(new byduVZTB(vima6.l844Z, TimelineKeyframeEngine.ezDzCv6, Math.min(vima6.f6rOkeW, vima6.whjgU) * 0.06f, Token.CATCH, "shape:bevel", "shape", "bevel"));
            qkDvyY qkdvyy = vima6.wZgCypW;
            if (qkdvyy != null) {
                if (!qkdvyy.whjgU.equals("relief")) {
                    qkdvyy = null;
                }
                if (qkdvyy != null) {
                    yzolvGg.add(new byduVZTB(qkdvyy.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1000.0f, Token.CATCH, "shape:relief", "shape", "relief"));
                }
            }
        }
        for (kwxop kwxopVar : guo9vfan.ADIKda) {
            f6rOkeW(kwxopVar, yzolvGg, "shader", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 3.0f, Lpyiv.f6rOkeW.indexOf(kwxopVar.ezDzCv6), 16);
            for (int i = 0; i < 4; i++) {
                f6rOkeW(kwxopVar, yzolvGg, x81uH1X.AAWjF6fH("baseColorFactor.", "rgba".charAt(i)), 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            }
            for (int i2 = 0; i2 < 3; i2++) {
                f6rOkeW(kwxopVar, yzolvGg, x81uH1X.AAWjF6fH("emissiveFactor.", "rgb".charAt(i2)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            }
            f6rOkeW(kwxopVar, yzolvGg, "emissiveStrength", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, 208);
            f6rOkeW(kwxopVar, yzolvGg, "metallicFactor", 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            f6rOkeW(kwxopVar, yzolvGg, "roughnessFactor", 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            f6rOkeW(kwxopVar, yzolvGg, "matcap", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 3.0f, TimelineKeyframeEngine.ezDzCv6, Token.SETELEM_OP);
            f6rOkeW(kwxopVar, yzolvGg, "toonBands", 4.0f, 2.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, 192);
            f6rOkeW(kwxopVar, yzolvGg, "toonSpecular", 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            f6rOkeW(kwxopVar, yzolvGg, "toonShininess", 32.0f, 1.0f, 256.0f, TimelineKeyframeEngine.ezDzCv6, 192);
            f6rOkeW(kwxopVar, yzolvGg, "scale", 1.0f, -1000.0f, 1000.0f, TimelineKeyframeEngine.ezDzCv6, 192);
            f6rOkeW(kwxopVar, yzolvGg, "strength", 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            f6rOkeW(kwxopVar, yzolvGg, "alphaMode", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2.0f, Lpyiv.whjgU.indexOf(kwxopVar.UgSSdblux), 16);
            f6rOkeW(kwxopVar, yzolvGg, "alphaCutoff", 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 240);
            f6rOkeW(kwxopVar, yzolvGg, "doubleSided", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, kwxopVar.HFMOOd6dn ? 1.0f : 0.0f, 48);
            f6rOkeW(kwxopVar, yzolvGg, "glowAsColor", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 176);
        }
        if (FrFCZD.M2b6zB("ao") || FrFCZD.EdgpIq("ao", ':') || FrFCZD.M2b6zB("enabled") || FrFCZD.EdgpIq("enabled", ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        yzolvGg.add(new byduVZTB(aT7YH2do.AAWjF6fH.f6rOkeW ? 1.0f : 0.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 96, "light:ao:enabled", "ao", "enabled"));
        ezDzCv6(yzolvGg, "ao", "strength", aT7YH2do.AAWjF6fH.whjgU, TimelineKeyframeEngine.ezDzCv6, 48);
        whjgU(yzolvGg, "ao", "radius", aT7YH2do.AAWjF6fH.ezDzCv6, 1.0f, 512.0f);
        for (DataModel_yluye yluyeVar2 : oq9Xze3p.w1oFEcp8(new DataModel_yluye("enabled", Boolean.valueOf(aT7YH2do.HFMOOd6dn.f6rOkeW)), new DataModel_yluye("catcher", Boolean.valueOf(aT7YH2do.HFMOOd6dn.ul9uLJUM)))) {
            String str2 = (String) yluyeVar2.ADIKda;
            boolean booleanValue = ((Boolean) yluyeVar2.AAWjF6fH).booleanValue();
            str2.getClass();
            if (FrFCZD.M2b6zB("shadow") || FrFCZD.EdgpIq("shadow", ':') || FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':')) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            yzolvGg.add(new byduVZTB(booleanValue ? 1.0f : 0.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 96, "light:shadow:".concat(str2), "shadow", str2));
        }
        ezDzCv6(yzolvGg, "shadow", "strength", aT7YH2do.HFMOOd6dn.whjgU, TimelineKeyframeEngine.ezDzCv6, 48);
        ezDzCv6(yzolvGg, "shadow", "softness", aT7YH2do.HFMOOd6dn.ezDzCv6, 4.0f, 16);
        whjgU(yzolvGg, "shadow", "catcherOffset", aT7YH2do.HFMOOd6dn.l844Z, -10000.0f, 10000.0f);
        ezDzCv6(yzolvGg, "ambient", "intensity", aT7YH2do.whjgU, 100.0f, 16);
        keVpa kevpa = yzolvGg;
        H2ruV h2ruV = aT7YH2do.ul9uLJUM;
        int i3 = 0;
        for (Object obj2 : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6))) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            float floatValue2 = ((Number) obj2).floatValue();
            String AAWjF6fH = x81uH1X.AAWjF6fH("color.", "rgb".charAt(i3));
            keVpa kevpa2 = kevpa;
            ezDzCv6(kevpa2, "ambient", AAWjF6fH, floatValue2, TimelineKeyframeEngine.ezDzCv6, 48);
            kevpa = kevpa2;
            i3 = i4;
        }
        moqyAYg moqyayg = aT7YH2do.l844Z;
        if (moqyayg != null) {
            keVpa kevpa3 = kevpa;
            ezDzCv6(kevpa3, "environment", "intensity", moqyayg.ezDzCv6, 10.0f, 16);
            whjgU(kevpa3, "environment", "rotation", moqyayg.ul9uLJUM, -360.0f, 360.0f);
            kevpa = kevpa3;
        }
        for (KluSSK kluSSK : aT7YH2do.UgSSdblux) {
            keVpa kevpa4 = kevpa;
            String str3 = kluSSK.f6rOkeW;
            H2ruV h2ruV2 = kluSSK.whjgU;
            H2ruV h2ruV3 = kluSSK.ul9uLJUM;
            ezDzCv6(kevpa4, str3, "intensity", kluSSK.ezDzCv6, 100.0f, 16);
            kevpa = kevpa4;
            int i5 = 0;
            for (Object obj3 : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV3.f6rOkeW), Float.valueOf(h2ruV3.whjgU), Float.valueOf(h2ruV3.ezDzCv6))) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                float floatValue3 = ((Number) obj3).floatValue();
                keVpa kevpa5 = kevpa;
                ezDzCv6(kevpa5, kluSSK.f6rOkeW, x81uH1X.AAWjF6fH("color.", "rgb".charAt(i5)), floatValue3, TimelineKeyframeEngine.ezDzCv6, 48);
                kevpa = kevpa5;
                i5 = i6;
            }
            int i7 = 0;
            for (Object obj4 : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV2.f6rOkeW), Float.valueOf(h2ruV2.whjgU), Float.valueOf(h2ruV2.ezDzCv6))) {
                int Ads_i8 = i7 + 1;
                if (i7 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                float floatValue4 = ((Number) obj4).floatValue();
                keVpa kevpa6 = kevpa;
                whjgU(kevpa6, kluSSK.f6rOkeW, x81uH1X.AAWjF6fH("direction.", "xyz".charAt(i7)), floatValue4, -1.0f, 1.0f);
                kevpa = kevpa6;
                i7 = Ads_i8;
            }
        }
        for (Map.Entry entry2 : guo9vfan.rGxYDgGQl.entrySet()) {
            String str4 = (String) entry2.getKey();
            H2ruV h2ruV4 = (H2ruV) entry2.getValue();
            int UI_i9 = 0;
            for (Object obj5 : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV4.f6rOkeW), Float.valueOf(h2ruV4.whjgU), Float.valueOf(h2ruV4.ezDzCv6))) {
                int i10 = UI_i9 + 1;
                if (UI_i9 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                float floatValue5 = ((Number) obj5).floatValue();
                char charAt = "xyz".charAt(UI_i9);
                String str5 = str4;
                kevpa.add(new byduVZTB(floatValue5, Math.min(-720.0f, floatValue5), Math.max(720.0f, floatValue5), Token.CATCH, EffectDef_ts0.WfEYtijf(str4, charAt), str5, x81uH1X.AAWjF6fH("rotation.", charAt)));
                UI_i9 = i10;
                str4 = str5;
            }
        }
        Iterator it2 = guo9vfan.kYyJL6z.iterator();
        while (it2.hasNext()) {
            kevpa.add(UgSSdblux((PoseTrack_YF7Lw) it2.next()));
        }
        Iterator it3 = guo9vfan.u7AVZt5.iterator();
        while (it3.hasNext()) {
            kevpa.addAll(ul9uLJUM((ziZyFV) it3.next()));
        }
        Iterator it4 = guo9vfan.nccOKIk2y.iterator();
        while (it4.hasNext()) {
            kevpa.add(ETXmI((Z0ijdx5D) it4.next()));
        }
        keVpa AAWjF6fH2 = Timeline_xc1.AAWjF6fH(kevpa);
        f6rOkeW = BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(list, Timeline_xc1.LjzdkTaiR(new DataModel_yluye(guo9vfan, AAWjF6fH2))), 8);
        return AAWjF6fH2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float pCMOplmOO(hykPaUvU hykpauvu, String str, byduVZTB byduvztb, long j, Timeline_DK9QFO dk9qfo) {
        long j2;
        hykPaUvU hykpauvu2;
        String str2;
        String str3;
        boolean Ads_z;
        float ADIKda;
        float f;
        float f2;
        str.getClass();
        byduvztb.getClass();
        String str4 = byduvztb.f6rOkeW;
        float f3 = byduvztb.l844Z;
        float f4 = byduvztb.UgSSdblux;
        float f5 = byduvztb.HFMOOd6dn;
        boolean z2 = byduvztb.pCMOplmOO;
        str4.getClass();
        if (dk9qfo != null) {
            f2 = f5;
            li92Nyw li92nyw = new li92Nyw(hykpauvu, str, str4, z2, f3, f4, f2);
            f = f4;
            Float l844Z = dk9qfo.l844Z(hykpauvu, str, str4, j, li92nyw);
            if (l844Z != null) {
                ADIKda = l844Z.floatValue();
                return !z2 ? (int) r9 : EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f, f2);
            }
            f5 = f2;
            j2 = j;
            hykpauvu2 = hykpauvu;
            str2 = str;
            str3 = str4;
            Ads_z = z2;
            f3 = f3;
            f4 = f;
        } else {
            j2 = j;
            hykpauvu2 = hykpauvu;
            str2 = str;
            str3 = str4;
            Ads_z = z2;
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu2, str2, str3, Ads_z, f3, f4, f5, j2);
        z2 = Ads_z;
        f = f4;
        f2 = f5;
        if (!z2) {
        }
    }

    public static ArrayList ul9uLJUM(ziZyFV zizyfv) {
        zizyfv.getClass();
        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
        ArrayList HFMOOd6dn = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(HFMOOd6dn, 10));
        int size = HFMOOd6dn.size();
        int i = 0;
        while (i < size) {
            Object obj = HFMOOd6dn.get(i);
            i++;
            String str = (String) obj;
            PZx69Wt ADIKda = QZ1oqTZB.ADIKda(str);
            arrayList.add(new byduVZTB(QZ1oqTZB.f6rOkeW(zizyfv, str), ADIKda.ADIKda, ADIKda.AAWjF6fH, Token.CATCH, QZ1oqTZB.whjgU(zizyfv.f6rOkeW, str), zizyfv.f6rOkeW, str));
        }
        return arrayList;
    }

    public static final void whjgU(keVpa kevpa, String str, String str2, float f, float f2, float f3) {
        str.getClass();
        if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
        } else {
            kevpa.add(new byduVZTB(f, Math.min(f2, f), Math.max(f3, f), Token.CATCH, H6OWkXZ5h.rj2oTU("light:", str, ":", str2), str, str2));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x00e8, code lost:
    
        if (r4.equals("spring:" + r11 + ":weight") != false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_gUo9vfan yzolvGg(PoseTrack_gUo9vfan guo9vfan, byduVZTB byduvztb, float f) {
        String RB9Whqf;
        vIMA6 vima6;
        qkDvyY qkdvyy;
        int i;
        float f2;
        String str;
        boolean Ads_z;
        Float f3;
        float f4;
        float f5;
        boolean z2;
        String str2;
        String str3;
        long j;
        float f6;
        AT7YH2do f6rOkeW2;
        w3fDSVV f6rOkeW3;
        qkDvyY qkdvyy2;
        guo9vfan.getClass();
        Map map = guo9vfan.rGxYDgGQl;
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        vIMA6 vima62 = guo9vfan.v1apS;
        byduvztb.getClass();
        String str4 = byduvztb.whjgU;
        String str5 = byduvztb.ezDzCv6;
        String str6 = byduvztb.f6rOkeW;
        if (!EffectDef_kpF3wsvz.efpUr(str6, "shape:relief")) {
            String A05T2PMh = EffectDef_vg0.A05T2PMh(str6);
            if (A05T2PMh != null) {
                List<PoseTrack_YF7Lw> list = guo9vfan.kYyJL6z;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (PoseTrack_YF7Lw yF7Lw : list) {
                    if (EffectDef_kpF3wsvz.efpUr(yF7Lw.f6rOkeW, A05T2PMh)) {
                        yF7Lw = PoseTrack_YF7Lw.f6rOkeW(yF7Lw, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_p54LN8d.j8bBm6Bc(f, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM), null, 47);
                    }
                    arrayList.add(yF7Lw);
                }
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, null, 125829119);
            }
            if (str6.startsWith("spring:")) {
                RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str6, "spring:"), ':', "");
                if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                }
            }
            RB9Whqf = null;
            float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
            if (RB9Whqf == null) {
                DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str6);
                if (pCMOplmOO != null) {
                    String str7 = (String) pCMOplmOO.ADIKda;
                    String str8 = (String) pCMOplmOO.AAWjF6fH;
                    List<ziZyFV> list2 = guo9vfan.u7AVZt5;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (ziZyFV zizyfv : list2) {
                        if (EffectDef_kpF3wsvz.efpUr(zizyfv.f6rOkeW, str7)) {
                            H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                            if (QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6).contains(str8)) {
                                zizyfv = QZ1oqTZB.ETXmI(zizyfv, str8, f);
                            }
                        }
                        arrayList2.add(zizyfv);
                    }
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, arrayList2, null, null, 117440511);
                }
                String IlzY9q = FrFCZD.IlzY9q(str6, "morph:");
                if (!str6.startsWith("morph:") || !EffectDef_gFtJR2g0.M2b6zB(IlzY9q)) {
                    IlzY9q = null;
                }
                if (IlzY9q != null) {
                    Map map2 = guo9vfan.LjzdkTaiR;
                    if (Math.abs(f) <= Float.MAX_VALUE) {
                        UI_f7 = EffectDef_p54LN8d.j8bBm6Bc(f, -2.0f, 2.0f);
                    }
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, H6OWkXZ5h.u7AVZt5(IlzY9q, Float.valueOf(UI_f7), map2), null, null, null, null, 130023423);
                }
                if (str6.equals("text:bevel")) {
                    if (bNCXrIt == null) {
                        return guo9vfan;
                    }
                    PoseTrack_gUo9vfan f6rOkeW4 = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, null, null, 895), null, null, null, null, null, null, null, null, 133955583);
                    List list3 = Model3D_kWqxv.f6rOkeW;
                    return PoseTrack_gUo9vfan.f6rOkeW(f6rOkeW4, Model3D_kWqxv.pCMOplmOO(f6rOkeW4, bNCXrIt.HFMOOd6dn).ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217719);
                }
                if (str6.equals("shape:depth") || str6.equals("shape:bevel")) {
                    if (vima62 == null) {
                        return guo9vfan;
                    }
                    if (str6.equals("shape:depth")) {
                        qkdvyy = null;
                        i = 4094;
                        f6 = TimelineKeyframeEngine.ezDzCv6;
                        str = null;
                        Ads_z = false;
                        f3 = null;
                        vima6 = vima62;
                        f4 = TimelineKeyframeEngine.ezDzCv6;
                        f5 = TimelineKeyframeEngine.ezDzCv6;
                        z2 = false;
                        str2 = null;
                        str3 = null;
                        j = 0;
                        f2 = f;
                    } else {
                        vima6 = vima62;
                        qkdvyy = null;
                        i = 4093;
                        f2 = TimelineKeyframeEngine.ezDzCv6;
                        str = null;
                        Ads_z = false;
                        f3 = null;
                        f4 = TimelineKeyframeEngine.ezDzCv6;
                        f5 = TimelineKeyframeEngine.ezDzCv6;
                        z2 = false;
                        str2 = null;
                        str3 = null;
                        j = 0;
                        f6 = f;
                    }
                    return Timeline_an1.WfEYtijf(guo9vfan, vIMA6.f6rOkeW(vima6, f2, f6, str, Ads_z, f3, f4, f5, z2, str2, str3, j, qkdvyy, i));
                }
                if (str6.equals("text:depth")) {
                    if (bNCXrIt == null) {
                        return guo9vfan;
                    }
                    BNCXrIt f6rOkeW5 = BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, null, null, 959);
                    List list4 = Model3D_kWqxv.f6rOkeW;
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, Model3D_kWqxv.pCMOplmOO(guo9vfan, f).ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, f6rOkeW5, null, null, null, null, null, null, null, null, 133955575);
                }
                float f8 = f;
                DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str6);
                if (vm8bbaTX != null) {
                    String str9 = (String) vm8bbaTX.ADIKda;
                    char charValue = ((Character) vm8bbaTX.AAWjF6fH).charValue();
                    H2ruV h2ruV2 = (H2ruV) map.get(str9);
                    if (h2ruV2 == null) {
                        h2ruV2 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    }
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, P70L5.rinpGNjq6(map, new DataModel_yluye(str9, charValue != 'x' ? charValue != 'y' ? H2ruV.f6rOkeW(h2ruV2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f8, 3) : H2ruV.f6rOkeW(h2ruV2, TimelineKeyframeEngine.ezDzCv6, f8, TimelineKeyframeEngine.ezDzCv6, 5) : H2ruV.f6rOkeW(h2ruV2, f8, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6))), null, null, null, null, null, null, null, 133693439);
                }
                if (byduvztb.ul9uLJUM) {
                    List<kwxop> list5 = guo9vfan.ADIKda;
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                    for (kwxop kwxopVar : list5) {
                        if (EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, str4)) {
                            int hashCode = str5.hashCode();
                            if (hashCode == -1629152100) {
                                if (str5.equals("doubleSided")) {
                                    kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, null, null, null, f8 >= 0.5f, 63);
                                }
                                kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, H6OWkXZ5h.u7AVZt5(str5, Float.valueOf(f8), kwxopVar.ul9uLJUM), null, null, false, Token.CASE);
                            } else if (hashCode != -903579675) {
                                if (hashCode == -593854431 && str5.equals("alphaMode")) {
                                    kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, null, null, (String) Lpyiv.whjgU.get((int) f8), false, 95);
                                }
                                kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, H6OWkXZ5h.u7AVZt5(str5, Float.valueOf(f8), kwxopVar.ul9uLJUM), null, null, false, Token.CASE);
                            } else {
                                if (str5.equals("shader")) {
                                    kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, (String) Lpyiv.f6rOkeW.get((int) f8), null, null, null, false, Token.FOR);
                                }
                                kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, H6OWkXZ5h.u7AVZt5(str5, Float.valueOf(f8), kwxopVar.ul9uLJUM), null, null, false, Token.CASE);
                            }
                        }
                        arrayList3.add(kwxopVar);
                    }
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList3, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217471);
                }
                AT7YH2do aT7YH2do = guo9vfan.ETXmI;
                if (EffectDef_kpF3wsvz.efpUr(str4, "ao")) {
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(aT7YH2do, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, false, null, EffectDef_kpF3wsvz.efpUr(str5, "enabled") ? LP8aN.f6rOkeW(aT7YH2do.AAWjF6fH, f8 >= 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6) : EffectDef_kpF3wsvz.efpUr(str5, "strength") ? LP8aN.f6rOkeW(aT7YH2do.AAWjF6fH, false, EffectDef_p54LN8d.j8bBm6Bc(f8, TimelineKeyframeEngine.ezDzCv6, 1.0f), TimelineKeyframeEngine.ezDzCv6, 5) : LP8aN.f6rOkeW(aT7YH2do.AAWjF6fH, false, TimelineKeyframeEngine.ezDzCv6, EffectDef_p54LN8d.j8bBm6Bc(f8, 1.0f, 512.0f), 3), 511), null, null, null, null, null, null, null, null, null, null, null, 134215679);
                }
                if (EffectDef_kpF3wsvz.efpUr(str4, "shadow")) {
                    switch (str5.hashCode()) {
                        case -1609594047:
                            if (str5.equals("enabled")) {
                                f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, f >= 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 30);
                                break;
                            }
                            f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f, 15);
                            break;
                        case 555759784:
                            if (str5.equals("catcher")) {
                                f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f >= 0.5f, TimelineKeyframeEngine.ezDzCv6, 23);
                                break;
                            }
                            f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f, 15);
                            break;
                        case 1319065985:
                            if (str5.equals("softness")) {
                                f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, f, false, TimelineKeyframeEngine.ezDzCv6, 27);
                                break;
                            }
                            f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f, 15);
                            break;
                        case 1791316033:
                            if (str5.equals("strength")) {
                                f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, f, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 29);
                                break;
                            }
                            f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f, 15);
                            break;
                        default:
                            f6rOkeW3 = w3fDSVV.f6rOkeW(aT7YH2do.HFMOOd6dn, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f, 15);
                            break;
                    }
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(aT7YH2do, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, f6rOkeW3, false, null, null, 959), null, null, null, null, null, null, null, null, null, null, null, 134215679);
                }
                if (EffectDef_kpF3wsvz.efpUr(str4, "environment")) {
                    moqyAYg moqyayg = aT7YH2do.l844Z;
                    return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(aT7YH2do, null, TimelineKeyframeEngine.ezDzCv6, null, moqyayg != null ? EffectDef_kpF3wsvz.efpUr(str5, "intensity") ? moqyAYg.f6rOkeW(moqyayg, f8, TimelineKeyframeEngine.ezDzCv6, 11) : moqyAYg.f6rOkeW(moqyayg, TimelineKeyframeEngine.ezDzCv6, f8, 7) : null, null, null, false, null, null, 1007), null, null, null, null, null, null, null, null, null, null, null, 134215679);
                }
                if (EffectDef_kpF3wsvz.efpUr(str4, "ambient")) {
                    f6rOkeW2 = EffectDef_kpF3wsvz.efpUr(str5, "intensity") ? AT7YH2do.f6rOkeW(aT7YH2do, null, f, null, null, null, null, false, null, null, 1021) : AT7YH2do.f6rOkeW(aT7YH2do, null, TimelineKeyframeEngine.ezDzCv6, LyrUgTu(byduvztb, f8, aT7YH2do.ul9uLJUM), null, null, null, false, null, null, 1015);
                } else {
                    List<KluSSK> list6 = aT7YH2do.UgSSdblux;
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list6, 10));
                    for (KluSSK kluSSK : list6) {
                        if (EffectDef_kpF3wsvz.efpUr(kluSSK.f6rOkeW, str4)) {
                            if (EffectDef_kpF3wsvz.efpUr(str5, "intensity")) {
                                kluSSK = KluSSK.f6rOkeW(kluSSK, null, f, null, null, TimelineKeyframeEngine.ezDzCv6, 507);
                                f8 = f;
                            } else if (T2AXuk0.w1oFEcp8(str5, "color.")) {
                                kluSSK = KluSSK.f6rOkeW(kluSSK, null, TimelineKeyframeEngine.ezDzCv6, LyrUgTu(byduvztb, f8, kluSSK.ul9uLJUM), null, TimelineKeyframeEngine.ezDzCv6, 503);
                            } else {
                                H2ruV LyrUgTu = LyrUgTu(byduvztb, f8, kluSSK.whjgU);
                                if (LyrUgTu.f6rOkeW != TimelineKeyframeEngine.ezDzCv6 || LyrUgTu.whjgU != TimelineKeyframeEngine.ezDzCv6 || LyrUgTu.ezDzCv6 != TimelineKeyframeEngine.ezDzCv6) {
                                    kluSSK = KluSSK.f6rOkeW(kluSSK, LyrUgTu, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, 509);
                                }
                            }
                        }
                        arrayList4.add(kluSSK);
                    }
                    f6rOkeW2 = AT7YH2do.f6rOkeW(aT7YH2do, null, TimelineKeyframeEngine.ezDzCv6, null, null, arrayList4, null, false, null, null, 991);
                }
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, f6rOkeW2, null, null, null, null, null, null, null, null, null, null, null, 134215679);
            }
            if (Math.abs(f) <= Float.MAX_VALUE) {
                List<Z0ijdx5D> list7 = guo9vfan.nccOKIk2y;
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                for (Z0ijdx5D z0ijdx5D : list7) {
                    if (EffectDef_kpF3wsvz.efpUr(z0ijdx5D.f6rOkeW, RB9Whqf)) {
                        z0ijdx5D = Z0ijdx5D.f6rOkeW(z0ijdx5D, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, false, EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 100.0f), 1023);
                    }
                    arrayList5.add(z0ijdx5D);
                }
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, arrayList5, null, 100663295);
            }
        } else if (vima62 != null && (qkdvyy2 = vima62.wZgCypW) != null) {
            return Timeline_an1.WfEYtijf(guo9vfan, vIMA6.f6rOkeW(vima62, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, qkDvyY.f6rOkeW(qkdvyy2, null, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, false, 55), 2047));
        }
        return guo9vfan;
    }
}
