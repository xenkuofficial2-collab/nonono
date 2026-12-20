package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class pHeEm0 {
    public final long HFMOOd6dn;
    public final b828m UgSSdblux;
    public final m9fuUr ezDzCv6;
    public final gxyqcTMAJ f6rOkeW;
    public final float l844Z;
    public final float[][] pCMOplmOO;
    public final float ul9uLJUM;
    public final gxyqcTMAJ whjgU;

    public pHeEm0(gxyqcTMAJ gxyqctmaj, gxyqcTMAJ gxyqctmaj2, m9fuUr m9fuur, float f, float f2, b828m b828mVar, long j) {
        this.f6rOkeW = gxyqctmaj;
        this.whjgU = gxyqctmaj2;
        this.ezDzCv6 = m9fuur;
        this.ul9uLJUM = f;
        this.l844Z = f2;
        this.UgSSdblux = b828mVar;
        this.HFMOOd6dn = j;
        gxyqcTMAJ f6rOkeW = f6rOkeW(gxyqctmaj);
        gxyqcTMAJ f6rOkeW2 = f6rOkeW(gxyqctmaj2);
        float[][] fArr = {whjgU(f6rOkeW, f6rOkeW2, 1000.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), whjgU(f6rOkeW, f6rOkeW2, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6), whjgU(f6rOkeW, f6rOkeW2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1000.0f)};
        float[][] fArr2 = new float[3][];
        for (int i = 0; i < 3; i++) {
            float[] fArr3 = new float[3];
            for (int i2 = 0; i2 < 3; i2++) {
                fArr3[i2] = fArr[i2][i];
            }
            fArr2[i] = fArr3;
        }
        this.pCMOplmOO = fArr2;
    }

    public static boolean ADIKda(float[] fArr, float[] fArr2) {
        double radians = Math.toRadians(0.10000000149011612d);
        double[] rj2oTU = PoseTrack_ATPsxy9L.rj2oTU(fArr[0], fArr[1], fArr[2]);
        double[] rj2oTU2 = PoseTrack_ATPsxy9L.rj2oTU(fArr2[0], fArr2[1], fArr2[2]);
        double d = 0.0d;
        for (int i = 0; i < 9; i++) {
            d += rj2oTU[i] * rj2oTU2[i];
        }
        return 3.0d - d <= radians * radians;
    }

    public static final float[] HFMOOd6dn(pHeEm0 pheem0, Net_bTOPMZH btopmzh, DataModel_EyVXRY eyVXRY, long j) {
        float[] fArr;
        m9fuUr m9fuur = pheem0.ezDzCv6;
        m9fuUr f6rOkeW = m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Graphics_k91.VqSO4Lt((List) btopmzh.LyrUgTu, j, m9fuur.l844Z), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Graphics_k91.VqSO4Lt((List) btopmzh.ETXmI, j, m9fuur.AAWjF6fH), Graphics_k91.VqSO4Lt((List) btopmzh.yzolvGg, j, m9fuur.QVd7WzeM), 495);
        b828m b828mVar = pheem0.UgSSdblux;
        float f = pheem0.l844Z;
        float f2 = pheem0.ul9uLJUM;
        gxyqcTMAJ gxyqctmaj = pheem0.f6rOkeW;
        if (gxyqctmaj != null) {
            f6rOkeW = gxyqctmaj.ezDzCv6(f6rOkeW, f2, f, b828mVar);
        }
        gxyqcTMAJ gxyqctmaj2 = pheem0.whjgU;
        if (gxyqctmaj2 != null) {
            f6rOkeW = gxyqctmaj2.whjgU(f6rOkeW, f2, f, b828mVar);
        }
        float[] fArr2 = {f6rOkeW.AAWjF6fH, f6rOkeW.QVd7WzeM, f6rOkeW.l844Z};
        float[] fArr3 = (float[]) eyVXRY.ADIKda;
        if (fArr2[0] != TimelineKeyframeEngine.ezDzCv6 || Math.abs(fArr2[1]) <= 89.9f) {
            float[] fArr4 = {Graphics_k91.HyZdy(fArr2[0], fArr3[0]), Graphics_k91.HyZdy(fArr2[1], fArr3[1]), Graphics_k91.HyZdy(fArr2[2], fArr3[2])};
            fArr = new float[]{Graphics_k91.HyZdy(fArr2[0] + 180.0f, fArr3[0]), Graphics_k91.HyZdy(180.0f - fArr2[1], fArr3[1]), Graphics_k91.HyZdy(fArr2[2] + 180.0f, fArr3[2])};
            if (Graphics_k91.DeqBrqJkz(fArr3, fArr) >= Graphics_k91.DeqBrqJkz(fArr3, fArr4)) {
                fArr = fArr4;
            }
        } else {
            float f3 = fArr3[0];
            float f4 = fArr2[1];
            fArr = new float[]{f3, Graphics_k91.HyZdy(f4, fArr3[1]), Graphics_k91.HyZdy(f4 > TimelineKeyframeEngine.ezDzCv6 ? fArr2[2] + f3 : fArr2[2] - f3, fArr3[2])};
        }
        eyVXRY.ADIKda = fArr;
        return fArr;
    }

    public static final boolean UgSSdblux(List list, ArrayList arrayList, int i) {
        if (!((Boolean) list.get(i)).booleanValue()) {
            return false;
        }
        Iterable iterable = (Iterable) arrayList.get(i);
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (Math.abs(((AXn6vn2N) it.next()).QVd7WzeM - ((AXn6vn2N) BVWVeKmIb.K54fJgGL((List) arrayList.get(i))).QVd7WzeM) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    public static final gxyqcTMAJ f6rOkeW(gxyqcTMAJ gxyqctmaj) {
        if (gxyqctmaj != null) {
            return new gxyqcTMAJ(m9fuUr.f6rOkeW(gxyqctmaj.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1788), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, gxyqctmaj.l844Z);
        }
        return null;
    }

    public static final float l844Z(ArrayList arrayList, List list, int i, float f) {
        return UgSSdblux(list, arrayList, i) ? ((AXn6vn2N) BVWVeKmIb.K54fJgGL((List) arrayList.get(i))).QVd7WzeM : f;
    }

    public static final void pCMOplmOO(ArrayList arrayList, List list, float f) {
        if (list.isEmpty() || Math.abs(f) <= 1.0E-5f) {
            return;
        }
        arrayList.add(new lY6vTus9q(f, BVWVeKmIb.pKfbhz1(list, new H6eEapd(11))));
    }

    public static final float[] whjgU(gxyqcTMAJ gxyqctmaj, gxyqcTMAJ gxyqctmaj2, float f, float f2, float f3) {
        m9fuUr m9fuur = new m9fuUr(f, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1596);
        if (gxyqctmaj != null) {
            m9fuur = gxyqctmaj.ezDzCv6(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null);
        }
        if (gxyqctmaj2 != null) {
            m9fuur = gxyqctmaj2.whjgU(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null);
        }
        return new float[]{m9fuur.f6rOkeW / 1000.0f, m9fuur.whjgU / 1000.0f, m9fuur.ADIKda / 1000.0f};
    }

    public final float ezDzCv6(Net_bTOPMZH btopmzh, long j, int i) {
        List list = (List) btopmzh.ADIKda;
        m9fuUr m9fuur = this.ezDzCv6;
        m9fuUr f6rOkeW = m9fuUr.f6rOkeW(m9fuur, Graphics_k91.VqSO4Lt(list, j, m9fuur.f6rOkeW), Graphics_k91.VqSO4Lt((List) btopmzh.AAWjF6fH, j, m9fuur.whjgU), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Graphics_k91.VqSO4Lt((List) btopmzh.wZgCypW, j, m9fuur.HFMOOd6dn), Graphics_k91.VqSO4Lt((List) btopmzh.K9OlLG, j, m9fuur.pCMOplmOO), Graphics_k91.VqSO4Lt((List) btopmzh.QVd7WzeM, j, m9fuur.ADIKda), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1596);
        b828m b828mVar = this.UgSSdblux;
        float f = this.l844Z;
        float f2 = this.ul9uLJUM;
        gxyqcTMAJ gxyqctmaj = this.f6rOkeW;
        if (gxyqctmaj != null) {
            f6rOkeW = gxyqctmaj.ezDzCv6(f6rOkeW, f2, f, b828mVar);
        }
        gxyqcTMAJ gxyqctmaj2 = this.whjgU;
        if (gxyqctmaj2 != null) {
            f6rOkeW = gxyqctmaj2.whjgU(f6rOkeW, f2, f, b828mVar);
        }
        return i != 0 ? i != 1 ? f6rOkeW.ADIKda : f6rOkeW.whjgU : f6rOkeW.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List ul9uLJUM(inNtt inntt, int i) {
        ArrayList arrayList;
        int i2;
        float f;
        int i3;
        float[] fArr;
        l1lJDdG6 l1ljddg6;
        Net_bTOPMZH btopmzh;
        char c;
        float f2;
        int i4;
        int i5;
        float[] fArr2;
        float f3;
        float f4;
        ArrayList arrayList2 = new ArrayList(5);
        List list = inntt.f6rOkeW;
        float[][] fArr3 = this.pCMOplmOO;
        int i6 = 0;
        pCMOplmOO(arrayList2, list, fArr3[i][0]);
        boolean Ads_z = true;
        pCMOplmOO(arrayList2, inntt.whjgU, fArr3[i][1]);
        pCMOplmOO(arrayList2, inntt.ezDzCv6, fArr3[i][2]);
        if (this.UgSSdblux == null) {
            pCMOplmOO(arrayList2, inntt.ADIKda, (fArr3[i][0] - (i == 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6)) * this.ul9uLJUM);
            pCMOplmOO(arrayList2, inntt.AAWjF6fH, (fArr3[i][1] - (i != 1 ? TimelineKeyframeEngine.ezDzCv6 : 1.0f)) * this.l844Z);
        }
        if (arrayList2.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        Net_bTOPMZH btopmzh2 = new Net_bTOPMZH(inntt);
        List list2 = i != 0 ? i != 1 ? (List) btopmzh2.QVd7WzeM : (List) btopmzh2.AAWjF6fH : (List) btopmzh2.ADIKda;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            arrayList3.add(((lY6vTus9q) obj).f6rOkeW);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int Ads_i8 = 0;
        while (Ads_i8 < size2) {
            Object obj2 = arrayList3.get(Ads_i8);
            Ads_i8++;
            List list3 = (List) obj2;
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList5.add(Long.valueOf(((AXn6vn2N) it.next()).AAWjF6fH));
                i6 = i6;
                Ads_z = Ads_z;
            }
            kD6XDyk.rinpGNjq6(arrayList5, arrayList4);
        }
        int UI_i9 = i6;
        boolean z2 = Ads_z;
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)));
        ArrayList arrayList6 = new ArrayList(kpJ6UDC.size());
        int size3 = kpJ6UDC.size();
        AXn6vn2N aXn6vn2N = null;
        Float f5 = null;
        for (int i10 = UI_i9; i10 < size3; i10 = i3) {
            long longValue = ((Number) kpJ6UDC.get(i10)).longValue();
            float ezDzCv6 = ezDzCv6(btopmzh2, longValue, i);
            AXn6vn2N f6rOkeW = AXn6vn2N.f6rOkeW(Graphics_k91.qLct9R1Ik(list2, arrayList3, longValue), null, 0L, ezDzCv6, null, null, null, 0, null, null, f5, null, 507);
            if (aXn6vn2N != null) {
                f6rOkeW = AXn6vn2N.f6rOkeW(f6rOkeW, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, aXn6vn2N.yzolvGg, null, 0, null, null, null, null, 2031);
            }
            AXn6vn2N aXn6vn2N2 = f6rOkeW;
            if (i10 == kpJ6UDC.size() - 1) {
                arrayList6.add(aXn6vn2N2);
                return arrayList6;
            }
            int i11 = i10 + 1;
            long longValue2 = ((Number) kpJ6UDC.get(i11)).longValue();
            float ezDzCv62 = ezDzCv6(btopmzh2, longValue2, i);
            List list4 = list2;
            l1lJDdG6 K9OlLG = Graphics_k91.K9OlLG(arrayList3, longValue, longValue2);
            List list5 = kpJ6UDC;
            boolean z3 = K9OlLG instanceof h8L56OI;
            sHG9lP shg9lp = sHG9lP.f6rOkeW;
            if (z3) {
                i2 = size3;
                f = ezDzCv62;
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size4 = arrayList2.size();
                for (int i12 = UI_i9; i12 < size4; i12++) {
                    ArrayList arrayList8 = arrayList2;
                    lY6vTus9q ly6vtus9q = (lY6vTus9q) arrayList2.get(i12);
                    arrayList7.add(new DataModel_yluye(ly6vtus9q, Graphics_k91.CaRhJh1(longValue, longValue2, ly6vtus9q.f6rOkeW)));
                    size4 = size4;
                    arrayList2 = arrayList8;
                }
                arrayList = arrayList2;
                if (!arrayList7.isEmpty()) {
                    int size5 = arrayList7.size();
                    int i13 = UI_i9;
                    while (i13 < size5) {
                        Object obj3 = arrayList7.get(i13);
                        i13++;
                        f2 = 3.0f;
                        bDihOsQ bdihosq = (bDihOsQ) ((DataModel_yluye) obj3).AAWjF6fH;
                        if (bdihosq != null) {
                            i4 = size5;
                            if (bdihosq.f6rOkeW() == z2) {
                                int size6 = arrayList7.size();
                                int i14 = UI_i9;
                                float f6 = TimelineKeyframeEngine.ezDzCv6;
                                float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                while (i14 < size6) {
                                    Object obj4 = arrayList7.get(i14);
                                    i14++;
                                    int i15 = size6;
                                    DataModel_yluye yluyeVar = (DataModel_yluye) obj4;
                                    ArrayList arrayList9 = arrayList7;
                                    lY6vTus9q ly6vtus9q2 = (lY6vTus9q) yluyeVar.ADIKda;
                                    bDihOsQ bdihosq2 = (bDihOsQ) yluyeVar.AAWjF6fH;
                                    if (bdihosq2 != null) {
                                        AXn6vn2N aXn6vn2N3 = bdihosq2.f6rOkeW;
                                        float f8 = f6;
                                        AXn6vn2N aXn6vn2N4 = bdihosq2.whjgU;
                                        float Ads_f9 = (aXn6vn2N4.QVd7WzeM - aXn6vn2N3.QVd7WzeM) / 3.0f;
                                        int i16 = i11;
                                        float f10 = ly6vtus9q2.whjgU;
                                        if (bdihosq2.f6rOkeW()) {
                                            Float f11 = aXn6vn2N3.rj2oTU;
                                            f3 = f11 != null ? f11.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                                        } else {
                                            f3 = Ads_f9;
                                        }
                                        UI_f7 = (f10 * f3) + UI_f7;
                                        float f12 = ly6vtus9q2.whjgU;
                                        if (bdihosq2.f6rOkeW()) {
                                            Float f13 = aXn6vn2N4.qLct9R1Ik;
                                            f4 = f13 != null ? f13.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                                        } else {
                                            f4 = -Ads_f9;
                                        }
                                        f6 = (f12 * f4) + f8;
                                        arrayList7 = arrayList9;
                                        size6 = i15;
                                        i14 = i14;
                                        i11 = i16;
                                    } else {
                                        arrayList7 = arrayList9;
                                        size6 = i15;
                                    }
                                }
                                i3 = i11;
                                i5 = 2;
                                fArr2 = new float[2];
                                fArr2[UI_i9] = UI_f7;
                                fArr2[1] = f6;
                                if (i == i5 || fArr2 == null) {
                                    fArr = fArr2;
                                    l1ljddg6 = K9OlLG;
                                    if (!l1ljddg6.equals(BZ0Z9V.f6rOkeW)) {
                                        arrayList6.add(aXn6vn2N2);
                                    } else if (l1ljddg6.equals(iT4V1J.f6rOkeW)) {
                                        arrayList6.add(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.LINEAR, null, null, 0, null, null, null, null, 2039));
                                    } else if (l1ljddg6 instanceof h8L56OI) {
                                        h8L56OI h8l56oi = (h8L56OI) l1ljddg6;
                                        AXn6vn2N aXn6vn2N5 = h8l56oi.f6rOkeW;
                                        arrayList6.add(AXn6vn2N.f6rOkeW(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, TimelineKeyframeEngine.ezDzCv6, aXn6vn2N5.ETXmI, null, aXn6vn2N5.LyrUgTu, aXn6vn2N5.wZgCypW, aXn6vn2N5.K9OlLG, null, null, null, 1815), null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, fArr != null ? Float.valueOf(fArr[UI_i9]) : null, 1023));
                                        aXn6vn2N = h8l56oi.whjgU;
                                        btopmzh = btopmzh2;
                                        f5 = fArr != null ? Float.valueOf(fArr[1]) : null;
                                        c = '\n';
                                        z2 = true;
                                        btopmzh2 = btopmzh;
                                        list2 = list4;
                                        kpJ6UDC = list5;
                                        size3 = i2;
                                        arrayList2 = arrayList;
                                    } else {
                                        if (!l1ljddg6.equals(shg9lp)) {
                                            Analytics_hLre3N.ADIKda();
                                            return null;
                                        }
                                        arrayList6.add(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.LINEAR, null, null, 0, null, null, null, null, 2039));
                                        btopmzh = btopmzh2;
                                        ArrayList LyrUgTu = Graphics_k91.LyrUgTu(longValue, longValue2, (int) EffectDef_p54LN8d.BeCsUfuE((longValue2 - longValue) / this.HFMOOd6dn, 1L, 64L));
                                        boolean wZgCypW = Graphics_k91.wZgCypW(arrayList3, longValue, longValue2);
                                        keVpa yzolvGg = Timeline_xc1.yzolvGg();
                                        yzolvGg.add(Long.valueOf(longValue));
                                        yzolvGg.addAll(LyrUgTu);
                                        if (wZgCypW) {
                                            Long l = (Long) BVWVeKmIb.NrZbcH(LyrUgTu);
                                            if (l != null) {
                                                longValue = l.longValue();
                                            }
                                            long j = longValue2 - 1;
                                            if (longValue < j) {
                                                yzolvGg.add(Long.valueOf(j));
                                            }
                                        }
                                        yzolvGg.add(Long.valueOf(longValue2));
                                        keVpa AAWjF6fH = Timeline_xc1.AAWjF6fH(yzolvGg);
                                        int l844Z = AAWjF6fH.l844Z();
                                        float[] fArr4 = new float[l844Z];
                                        int i17 = UI_i9;
                                        while (i17 < l844Z) {
                                            fArr4[i17] = i17 == 0 ? ezDzCv6 : i17 == AAWjF6fH.l844Z() + (-1) ? f : ezDzCv6(btopmzh, ((Number) AAWjF6fH.get(i17)).longValue(), i);
                                            i17++;
                                        }
                                        z2 = true;
                                        int l844Z2 = AAWjF6fH.l844Z() - 1;
                                        m6YU1MpE m6yu1mpe = new m6YU1MpE(wZgCypW, l844Z2, AAWjF6fH, fArr4);
                                        ArrayList arrayList10 = new ArrayList();
                                        int i18 = UI_i9;
                                        while (i18 < l844Z2) {
                                            int i19 = i18 + 1;
                                            while (i19 < l844Z2) {
                                                int i20 = i19 + 1;
                                                if (!((Boolean) m6yu1mpe.invoke(Integer.valueOf(i18), Integer.valueOf(i20))).booleanValue()) {
                                                    break;
                                                }
                                                i19 = i20;
                                            }
                                            if (i19 < l844Z2) {
                                                arrayList10.add(Integer.valueOf(i19));
                                            }
                                            i18 = i19;
                                        }
                                        c = '\n';
                                        ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
                                        int size7 = arrayList10.size();
                                        int DataModel_i21 = UI_i9;
                                        while (DataModel_i21 < size7) {
                                            Object obj5 = arrayList10.get(DataModel_i21);
                                            DataModel_i21++;
                                            int intValue = ((Number) obj5).intValue();
                                            arrayList11.add(new AXn6vn2N(null, ((Number) AAWjF6fH.get(intValue)).longValue(), fArr4[intValue], null, null, null, 0, null, null, null, null, 2041));
                                        }
                                        kD6XDyk.rinpGNjq6(arrayList11, arrayList6);
                                        aXn6vn2N = null;
                                        f5 = null;
                                        btopmzh2 = btopmzh;
                                        list2 = list4;
                                        kpJ6UDC = list5;
                                        size3 = i2;
                                        arrayList2 = arrayList;
                                    }
                                    btopmzh = btopmzh2;
                                    c = '\n';
                                    z2 = true;
                                    aXn6vn2N = null;
                                    f5 = null;
                                    btopmzh2 = btopmzh;
                                    list2 = list4;
                                    kpJ6UDC = list5;
                                    size3 = i2;
                                    arrayList2 = arrayList;
                                } else {
                                    float f14 = (f - ezDzCv6) / f2;
                                    if (Math.abs(fArr2[UI_i9] - f14) > 0.02f || Math.abs(fArr2[1] + f14) > 0.02f) {
                                        fArr = null;
                                        l1ljddg6 = shg9lp;
                                        if (!l1ljddg6.equals(BZ0Z9V.f6rOkeW)) {
                                        }
                                        btopmzh = btopmzh2;
                                        c = '\n';
                                        z2 = true;
                                        aXn6vn2N = null;
                                        f5 = null;
                                        btopmzh2 = btopmzh;
                                        list2 = list4;
                                        kpJ6UDC = list5;
                                        size3 = i2;
                                        arrayList2 = arrayList;
                                    }
                                }
                            }
                        } else {
                            i4 = size5;
                        }
                        size5 = i4;
                        arrayList7 = arrayList7;
                        i11 = i11;
                        z2 = true;
                    }
                }
                i3 = i11;
                i5 = 2;
                f2 = 3.0f;
                fArr2 = null;
                if (i == i5) {
                }
                fArr = fArr2;
                l1ljddg6 = K9OlLG;
                if (!l1ljddg6.equals(BZ0Z9V.f6rOkeW)) {
                }
                btopmzh = btopmzh2;
                c = '\n';
                z2 = true;
                aXn6vn2N = null;
                f5 = null;
                btopmzh2 = btopmzh;
                list2 = list4;
                kpJ6UDC = list5;
                size3 = i2;
                arrayList2 = arrayList;
            } else {
                arrayList = arrayList2;
                i2 = size3;
                f = ezDzCv62;
                i3 = i11;
            }
            fArr = null;
            l1ljddg6 = K9OlLG;
            if (!l1ljddg6.equals(BZ0Z9V.f6rOkeW)) {
            }
            btopmzh = btopmzh2;
            c = '\n';
            z2 = true;
            aXn6vn2N = null;
            f5 = null;
            btopmzh2 = btopmzh;
            list2 = list4;
            kpJ6UDC = list5;
            size3 = i2;
            arrayList2 = arrayList;
        }
        return arrayList6;
    }
}
