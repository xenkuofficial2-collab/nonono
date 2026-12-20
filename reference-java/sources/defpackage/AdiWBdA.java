package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class AdiWBdA {
    public final WcEWMG f6rOkeW;
    public final GkvO8DQb whjgU;

    public AdiWBdA(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb) {
        wcEWMG.getClass();
        gkvO8DQb.getClass();
        this.f6rOkeW = wcEWMG;
        this.whjgU = gkvO8DQb;
    }

    public static fGWhN AAWjF6fH(fGWhN fgwhn, String str) {
        float f;
        String str2 = fgwhn.whjgU;
        float f2 = fgwhn.l844Z;
        float f3 = fgwhn.ul9uLJUM;
        float f4 = fgwhn.ezDzCv6;
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str2).toString());
        String str3 = DVehOvVpO.length() == 0 ? str : DVehOvVpO;
        if (Math.abs(f4) > Float.MAX_VALUE) {
            f4 = -30.0f;
        }
        if (Math.abs(f3) > Float.MAX_VALUE) {
            f3 = 30.0f;
        }
        if (f3 < f4) {
            f = f3;
        } else {
            f = f4;
            f4 = f3;
        }
        if (f4 - f < 0.01f) {
            f4 = f + 1.0f;
        }
        float f5 = f4;
        if (Math.abs(f2) > Float.MAX_VALUE) {
            f2 = f;
        }
        return fGWhN.f6rOkeW(fgwhn, str3, f, f5, EffectDef_p54LN8d.j8bBm6Bc(f2, f, f5), null, null, null, 225);
    }

    public static final fGWhN ADIKda(Set set, String str, float f, float f2, float f3) {
        String O6GpiiET = PoseTrack_HQZUzW.O6GpiiET(set);
        fGWhN fgwhn = new fGWhN(O6GpiiET, str, f, f2, f3, null, 224);
        set.add(O6GpiiET);
        return fgwhn;
    }

    public static String pCMOplmOO(wrznDVW wrzndvw, clnTCv2M clntcv2m) {
        List list;
        eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
        List list2 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
        if (list2 == null) {
            list2 = iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((fGWhN) it.next()).whjgU);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        int size = (ecd0vo1o == null || (list = ecd0vo1o.f6rOkeW) == null) ? 0 : list.size();
        do {
            size++;
        } while (veVFw0SX.contains(clntcv2m.DPdYBU(size)));
        return clntcv2m.DPdYBU(size);
    }

    public final wGMl1V ETXmI(wrznDVW wrzndvw) {
        return new wGMl1V(wrzndvw.pCMOplmOO, wrzndvw.ezDzCv6(((Number) this.f6rOkeW.ADIKda.getValue()).longValue()));
    }

    public final int HFMOOd6dn(wrznDVW wrzndvw, fGWhN fgwhn) {
        wGMl1V ETXmI = ETXmI(wrzndvw);
        List<AXn6vn2N> LyrUgTu = LyrUgTu(wrzndvw, fgwhn);
        int i = 0;
        if (LyrUgTu.isEmpty()) {
            return 0;
        }
        for (AXn6vn2N aXn6vn2N : LyrUgTu) {
            long j = ETXmI.ADIKda;
            long j2 = ETXmI.AAWjF6fH;
            long j3 = aXn6vn2N.AAWjF6fH;
            if (j <= j3 && j3 <= j2 && (i = i + 1) < 0) {
                oq9Xze3p.VIhQS3();
                throw null;
            }
        }
        return i;
    }

    public final void K9OlLG(String str, dLG4I dlg4i) {
        Object obj;
        eCD0vO1o ecd0vo1o;
        str.getClass();
        WcEWMG wcEWMG = this.f6rOkeW;
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null) {
            return;
        }
        eCD0vO1o ecd0vo1o2 = (eCD0vO1o) dlg4i.invoke(ecd0vo1o);
        if (EffectDef_kpF3wsvz.efpUr(ecd0vo1o2, ecd0vo1o)) {
            return;
        }
        Object ADIKda = wcEWMG.ADIKda();
        wcEWMG.AAWjF6fH(str, new PoseTrack_XWtVkYo(12, ecd0vo1o2));
        wcEWMG.whjgU(ADIKda);
    }

    public final List LyrUgTu(wrznDVW wrzndvw, fGWhN fgwhn) {
        wrzndvw.getClass();
        fgwhn.getClass();
        BiWD0 biWD0 = this.f6rOkeW.whjgU;
        String str = wrzndvw.f6rOkeW;
        String str2 = fgwhn.f6rOkeW;
        return biWD0.ADIKda(str, x81uH1X.ETXmI(str2, "param:", str2, ":value"));
    }

    public final void QVd7WzeM(String str, int i, int i2, clnTCv2M clntcv2m) {
        Object obj;
        sV0X9q sv0x9q;
        str.getClass();
        GkvO8DQb gkvO8DQb = this.whjgU;
        vGids f6rOkeW = gkvO8DQb.f6rOkeW();
        WcEWMG wcEWMG = this.f6rOkeW;
        if (f6rOkeW != null) {
            wcEWMG.pCMOplmOO(clntcv2m.VOJbUaEdM(), false);
            return;
        }
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null || (sv0x9q = wrzndvw.rj2oTU) == null) {
            return;
        }
        final int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 8);
        final int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i2, 1, 8);
        if (Nz1TwXGk == sv0x9q.whjgU && Nz1TwXGk2 == sv0x9q.ezDzCv6) {
            return;
        }
        Object ADIKda = wcEWMG.ADIKda();
        wcEWMG.AAWjF6fH(str, new dLG4I() { // from class: FjVZ0vc
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj2) {
                List VIhQS3;
                FibivntCh fibivntCh;
                wrznDVW wrzndvw2 = (wrznDVW) obj2;
                wrzndvw2.getClass();
                sV0X9q sv0x9q2 = wrzndvw2.rj2oTU;
                if (sv0x9q2 == null) {
                    return wrzndvw2;
                }
                int i3 = sv0x9q2.ezDzCv6;
                int i4 = sv0x9q2.whjgU;
                List list = sv0x9q2.ADIKda;
                boolean isEmpty = list.isEmpty();
                boolean Ads_z = false;
                int i5 = Nz1TwXGk;
                int i6 = Nz1TwXGk2;
                if (isEmpty) {
                    VIhQS3 = iSrlW8ZYG.ADIKda;
                } else {
                    int i7 = (i3 + 1) * (i4 + 1) * 2;
                    if (list.size() != i7) {
                        if (list.size() > i7) {
                            list = BVWVeKmIb.tDwmhV29(list, i7);
                        } else {
                            int size = i7 - list.size();
                            ArrayList arrayList = new ArrayList(size);
                            for (int Ads_i8 = 0; Ads_i8 < size; Ads_i8++) {
                                arrayList.add(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                            }
                            list = BVWVeKmIb.UwABhz(arrayList, list);
                        }
                    }
                    VIhQS3 = EffectDef_p54LN8d.VIhQS3(list, i4, i3, i5, i6);
                }
                sV0X9q f6rOkeW2 = sV0X9q.f6rOkeW(sv0x9q2, false, i5, i6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, VIhQS3, 249);
                FibivntCh fibivntCh2 = wrzndvw2.qLct9R1Ik;
                if (fibivntCh2 == null) {
                    fibivntCh = null;
                } else {
                    List<kQodHQ> list2 = fibivntCh2.f6rOkeW;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (kQodHQ kqodhq : list2) {
                        List list3 = kqodhq.UgSSdblux;
                        if (!list3.isEmpty()) {
                            Iterator it = list3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (!((fHqyRIS) it.next()).pCMOplmOO.isEmpty()) {
                                    List<fHqyRIS> list4 = kqodhq.UgSSdblux;
                                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                                    for (fHqyRIS fhqyris : list4) {
                                        if (!fhqyris.pCMOplmOO.isEmpty()) {
                                            fhqyris = fHqyRIS.f6rOkeW(fhqyris, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, EffectDef_p54LN8d.VIhQS3(fhqyris.pCMOplmOO, i4, i3, i5, i6), null, 383);
                                        }
                                        arrayList3.add(fhqyris);
                                    }
                                    kqodhq = kQodHQ.f6rOkeW(kqodhq, null, null, arrayList3, 31);
                                    Ads_z = true;
                                }
                            }
                        }
                        arrayList2.add(kqodhq);
                    }
                    if (Ads_z) {
                        fibivntCh2 = FibivntCh.f6rOkeW(fibivntCh2, arrayList2, null, 2);
                    }
                    fibivntCh = fibivntCh2;
                }
                return wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, f6rOkeW2, false, null, 1703935);
            }
        });
        wcEWMG.whjgU(ADIKda);
        gkvO8DQb.HFMOOd6dn.setValue(null);
    }

    public final float UgSSdblux(wrznDVW wrzndvw, fGWhN fgwhn, long j) {
        wrzndvw.getClass();
        fgwhn.getClass();
        fHqyRIS fhqyris = EB0R1dRr.f6rOkeW;
        WcEWMG wcEWMG = this.f6rOkeW;
        return EB0R1dRr.l844Z(wcEWMG.ul9uLJUM(), wrzndvw, fgwhn, j, wcEWMG.ezDzCv6());
    }

    public final void VqSO4Lt(String str, String str2, List list) {
        boolean isEmpty = list.isEmpty();
        WcEWMG wcEWMG = this.f6rOkeW;
        if (!isEmpty) {
            wcEWMG.whjgU.UgSSdblux(str, str2, list);
        } else {
            if (wcEWMG.whjgU.ADIKda(str, str2).isEmpty()) {
                return;
            }
            wcEWMG.whjgU.whjgU(str2).remove(str);
        }
    }

    public final void ezDzCv6(String str, boolean Ads_z, dLG4I dlg4i) {
        Object obj;
        sV0X9q sv0x9q;
        str.getClass();
        WcEWMG wcEWMG = this.f6rOkeW;
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null || (sv0x9q = wrzndvw.rj2oTU) == null) {
            return;
        }
        sV0X9q sv0x9q2 = (sV0X9q) dlg4i.invoke(sv0x9q);
        if (EffectDef_kpF3wsvz.efpUr(sv0x9q2, sv0x9q)) {
            return;
        }
        Object ADIKda = Ads_z ? wcEWMG.ADIKda() : null;
        wcEWMG.AAWjF6fH(str, new PoseTrack_XWtVkYo(11, sv0x9q2));
        if (ADIKda != null) {
            wcEWMG.whjgU(ADIKda);
        }
    }

    public final boolean f6rOkeW(wrznDVW wrzndvw, int i, clnTCv2M clntcv2m) {
        List list;
        eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
        if (((ecd0vo1o == null || (list = ecd0vo1o.f6rOkeW) == null) ? 0 : list.size()) + i <= 64) {
            return true;
        }
        this.f6rOkeW.pCMOplmOO(clntcv2m.O8bTd5m(), false);
        return false;
    }

    public final void l844Z(String str, String str2, List list, dLG4I dlg4i) {
        Object obj;
        str.getClass();
        str2.getClass();
        WcEWMG wcEWMG = this.f6rOkeW;
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (l3yuamda6.hasNext()) {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null) {
            return;
        }
        eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
        if ((ecd0vo1o != null ? ecd0vo1o.ezDzCv6(str2) : null) == null) {
            return;
        }
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("param:", str2, ":value");
        wGMl1V ETXmI = ETXmI(wrzndvw);
        Object ADIKda = wcEWMG.ADIKda();
        List ADIKda2 = wcEWMG.whjgU.ADIKda(str, VqSO4Lt);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : ADIKda2) {
            long j = ETXmI.ADIKda;
            long j2 = ETXmI.AAWjF6fH;
            long j3 = ((AXn6vn2N) obj2).AAWjF6fH;
            if (j > j3 || j3 > j2) {
                arrayList.add(obj2);
            }
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(list, arrayList), new sYPHYbc(10));
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : pKfbhz1) {
            if (hashSet.add(Long.valueOf(((AXn6vn2N) obj3).AAWjF6fH))) {
                arrayList2.add(obj3);
            }
        }
        VqSO4Lt(str, VqSO4Lt, arrayList2);
        wcEWMG.AAWjF6fH(str, new UI_zqwWz(str2, dlg4i));
        wcEWMG.whjgU(ADIKda);
        this.whjgU.l844Z(VqSO4Lt);
    }

    public final void qLct9R1Ik(wrznDVW wrzndvw, fGWhN fgwhn, float f) {
        wrzndvw.getClass();
        fgwhn.getClass();
        if (this.whjgU.f6rOkeW() != null) {
            return;
        }
        String str = fgwhn.f6rOkeW;
        String ETXmI = x81uH1X.ETXmI(str, "param:", str, ":value");
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, fgwhn.ezDzCv6, fgwhn.ul9uLJUM);
        List LyrUgTu = LyrUgTu(wrzndvw, fgwhn);
        WcEWMG wcEWMG = this.f6rOkeW;
        wcEWMG.whjgU.UgSSdblux(wrzndvw.f6rOkeW, ETXmI, DepthMeshTextureRenderer.QVd7WzeM(LyrUgTu, wcEWMG.UgSSdblux.HFMOOd6dn(), j8bBm6Bc, d24Zke.LINEAR, ((Number) wcEWMG.HFMOOd6dn.getValue()).longValue()));
    }

    public final void ul9uLJUM(String str) {
        Object obj;
        float[] fArr;
        float[] fArr2;
        str.getClass();
        WcEWMG wcEWMG = this.f6rOkeW;
        DataModel_ku1nCC8J ku1ncc8j = wcEWMG.f6rOkeW;
        bcOBOeMNL bcoboemnl = wcEWMG.pCMOplmOO;
        ListIterator listIterator = ku1ncc8j.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw != null && wrzndvw.rj2oTU == null) {
            float f = ((xIoW1C) bcoboemnl.getValue()).f6rOkeW;
            float f2 = ((xIoW1C) bcoboemnl.getValue()).whjgU;
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                String str2 = wrzndvw.f6rOkeW;
                str2.getClass();
                float[] fArr3 = (float[]) ((dLG4I) wcEWMG.qLct9R1Ik.getValue()).invoke(str2);
                if (fArr3 != null) {
                    float f3 = fArr3[2];
                    float f4 = fArr3[0];
                    if (f3 - f4 > 1.0f) {
                        float f5 = fArr3[3];
                        float f6 = fArr3[1];
                        if (f5 - f6 > 1.0f) {
                            float UI_f7 = f / 2.0f;
                            float f8 = f2 / 2.0f;
                            fArr2 = new float[]{f4 + UI_f7, f6 + f8, f3 + UI_f7, f5 + f8};
                            Object ADIKda = wcEWMG.ADIKda();
                            wcEWMG.AAWjF6fH(str, new f2cltZm(1, fArr2));
                            wcEWMG.whjgU(ADIKda);
                            this.whjgU.HFMOOd6dn.setValue(null);
                        }
                    }
                }
                fArr = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2};
            } else {
                k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                float whjgU = f6rOkeW.whjgU();
                Float valueOf = Float.valueOf(whjgU);
                if (whjgU <= 1.0f) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    f = valueOf.floatValue();
                }
                float f6rOkeW2 = f6rOkeW.f6rOkeW();
                Float valueOf2 = Float.valueOf(f6rOkeW2);
                if (f6rOkeW2 <= 1.0f) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    f2 = valueOf2.floatValue();
                }
                fArr = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2};
            }
            fArr2 = fArr;
            Object ADIKda2 = wcEWMG.ADIKda();
            wcEWMG.AAWjF6fH(str, new f2cltZm(1, fArr2));
            wcEWMG.whjgU(ADIKda2);
            this.whjgU.HFMOOd6dn.setValue(null);
        }
    }

    public final void wZgCypW(String str, dLG4I dlg4i) {
        Object obj;
        str.getClass();
        WcEWMG wcEWMG = this.f6rOkeW;
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null) {
            return;
        }
        FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
        if (fibivntCh == null) {
            fibivntCh = new FibivntCh();
        }
        FibivntCh fibivntCh2 = (FibivntCh) dlg4i.invoke(fibivntCh);
        if (EffectDef_kpF3wsvz.efpUr(fibivntCh2, fibivntCh)) {
            return;
        }
        Object ADIKda = wcEWMG.ADIKda();
        wcEWMG.AAWjF6fH(str, new S8E20(fibivntCh2, 0));
        wcEWMG.whjgU(ADIKda);
    }

    public final void whjgU(String str, String str2, dLG4I dlg4i) {
        Object obj;
        eCD0vO1o ecd0vo1o;
        fGWhN ezDzCv6;
        WcEWMG wcEWMG = this.f6rOkeW;
        ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null || (ezDzCv6 = ecd0vo1o.ezDzCv6(str2)) == null) {
            return;
        }
        fGWhN fgwhn = (fGWhN) dlg4i.invoke(ezDzCv6);
        if (EffectDef_kpF3wsvz.efpUr(fgwhn, ezDzCv6)) {
            return;
        }
        Object ADIKda = wcEWMG.ADIKda();
        wcEWMG.AAWjF6fH(str, new Graphics_HFC7p(fgwhn, str2, 10));
        wcEWMG.whjgU(ADIKda);
    }

    public final void yzolvGg(wrznDVW wrzndvw, fGWhN fgwhn) {
        wrznDVW wrzndvw2;
        fGWhN fgwhn2;
        List list;
        wrzndvw.getClass();
        fgwhn.getClass();
        if (this.whjgU.f6rOkeW() != null) {
            return;
        }
        WcEWMG wcEWMG = this.f6rOkeW;
        NVU1I76T nvu1i76t = wcEWMG.UgSSdblux;
        bcOBOeMNL bcoboemnl = wcEWMG.HFMOOd6dn;
        long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
        List LyrUgTu = LyrUgTu(wrzndvw, fgwhn);
        AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(HFMOOd6dn, ((Number) bcoboemnl.getValue()).longValue(), LyrUgTu);
        Object ADIKda = wcEWMG.ADIKda();
        if (jFnKp != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : LyrUgTu) {
                if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj).ADIKda, jFnKp.ADIKda)) {
                    arrayList.add(obj);
                }
            }
            fgwhn2 = fgwhn;
            wrzndvw2 = wrzndvw;
            list = arrayList;
        } else {
            fHqyRIS fhqyris = EB0R1dRr.f6rOkeW;
            float UgSSdblux = EB0R1dRr.UgSSdblux(wcEWMG.ul9uLJUM(), wrzndvw, fgwhn, HFMOOd6dn, wcEWMG.ezDzCv6());
            wrzndvw2 = wrzndvw;
            fgwhn2 = fgwhn;
            list = DepthMeshTextureRenderer.QVd7WzeM(LyrUgTu, HFMOOd6dn, UgSSdblux, d24Zke.LINEAR, ((Number) bcoboemnl.getValue()).longValue());
        }
        String str = wrzndvw2.f6rOkeW;
        String str2 = fgwhn2.f6rOkeW;
        VqSO4Lt(str, x81uH1X.ETXmI(str2, "param:", str2, ":value"), list);
        wcEWMG.whjgU(ADIKda);
    }
}
