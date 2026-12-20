package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class SudRigEj implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ SudRigEj(AQxJ86p36 aQxJ86p36, Ary37 ary37, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Ary37 ary372) {
        this.ADIKda = 8;
        this.yzolvGg = aQxJ86p36;
        this.LyrUgTu = ary37;
        this.wZgCypW = umloksz;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
        this.ETXmI = bcoboemnl3;
        this.K9OlLG = ary372;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x048b  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        RHta768t rHta768t;
        Model3D_eCfmV ecfmv;
        Model3D_eCfmV IlzY9q;
        int i;
        RHta768t rHta768t2;
        boolean Ads_z;
        int size;
        boolean z2;
        int i2;
        boolean z3;
        ArrayList arrayList;
        int i3;
        int size2;
        int i4 = this.ADIKda;
        int i5 = -1;
        int i6 = 0;
        RHta768t rHta768t3 = RHta768t.f6rOkeW;
        Object obj = this.AAWjF6fH;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.ETXmI;
        Object obj7 = this.QVd7WzeM;
        switch (i4) {
            case 0:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj2;
                Long l = (Long) bcoboemnl.getValue();
                Long l2 = (Long) bcoboemnl2.getValue();
                if (l == null || l2 == null || l2.equals(l)) {
                    rHta768t = rHta768t3;
                } else {
                    dLG4I dlg4i = (dLG4I) bcoboemnl3.getValue();
                    String str = (String) bcoboemnl4.getValue();
                    if (str == null) {
                        String str2 = (String) bcoboemnl6.getValue();
                        if (str2 == null) {
                            rHta768t = rHta768t3;
                            ecfmv = (Model3D_eCfmV) bcoboemnl5.getValue();
                            String str3 = (String) bcoboemnl7.getValue();
                            long longValue = l.longValue();
                            long longValue2 = l2.longValue();
                            if (longValue2 < 0) {
                                ecfmv.getClass();
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                break;
                            } else {
                                ArrayList LjzdkTaiR = ecfmv.LjzdkTaiR(str3);
                                ArrayList arrayList2 = new ArrayList();
                                int size3 = LjzdkTaiR.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj8 = LjzdkTaiR.get(i7);
                                    i7++;
                                    List DVehOvVpO = ecfmv.DVehOvVpO((String) obj8);
                                    if (!DVehOvVpO.isEmpty()) {
                                        Iterator it = DVehOvVpO.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            if (((AXn6vn2N) it.next()).AAWjF6fH == longValue) {
                                                arrayList2.add(obj8);
                                            }
                                        }
                                    }
                                }
                                if (longValue == longValue2 || arrayList2.isEmpty()) {
                                    ecfmv = ecfmv;
                                } else {
                                    if (!arrayList2.isEmpty()) {
                                        int size4 = arrayList2.size();
                                        int Ads_i8 = 0;
                                        while (Ads_i8 < size4) {
                                            Object obj9 = arrayList2.get(Ads_i8);
                                            Ads_i8++;
                                            String str4 = (String) obj9;
                                            if (ecfmv.DeqBrqJkz(str4)) {
                                                List DVehOvVpO2 = ecfmv.DVehOvVpO(str4);
                                                if (!DVehOvVpO2.isEmpty()) {
                                                    Iterator it2 = DVehOvVpO2.iterator();
                                                    while (it2.hasNext()) {
                                                        if (((AXn6vn2N) it2.next()).AAWjF6fH == longValue2) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Map map = ecfmv.HFMOOd6dn;
                                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList2, 10));
                                    if (ABtCvv < 16) {
                                        ABtCvv = 16;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                                    int size5 = arrayList2.size();
                                    int UI_i9 = 0;
                                    while (UI_i9 < size5) {
                                        Object obj10 = arrayList2.get(UI_i9);
                                        UI_i9++;
                                        String str5 = (String) obj10;
                                        linkedHashMap.put(str5, EffectDef_mkhcLAB.nRQYckxJL(longValue, longValue2, ecfmv.DVehOvVpO(str5)));
                                    }
                                    IlzY9q = Model3D_eCfmV.YjE2wtb2(ecfmv, 0L, null, null, null, P70L5.QsFrG(map, linkedHashMap), null, null, null, null, false, 131007).IlzY9q();
                                    ecfmv = IlzY9q;
                                }
                                dlg4i.invoke(ecfmv);
                            }
                        } else {
                            Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) bcoboemnl5.getValue();
                            long longValue3 = l.longValue();
                            long longValue4 = l2.longValue();
                            ecfmv2.getClass();
                            if (longValue4 < 0) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                break;
                            } else {
                                ziZyFV NypfFTf = ecfmv2.NypfFTf(str2);
                                if (NypfFTf == null) {
                                    rHta768t = rHta768t3;
                                } else {
                                    ArrayList w1oFEcp8 = Model3D_eCfmV.w1oFEcp8(NypfFTf);
                                    ArrayList arrayList3 = new ArrayList();
                                    int size6 = w1oFEcp8.size();
                                    int i10 = 0;
                                    while (i10 < size6) {
                                        Object obj11 = w1oFEcp8.get(i10);
                                        i10++;
                                        List DVehOvVpO3 = ecfmv2.DVehOvVpO((String) obj11);
                                        if (!DVehOvVpO3.isEmpty()) {
                                            Iterator it3 = DVehOvVpO3.iterator();
                                            while (it3.hasNext()) {
                                                i = size6;
                                                rHta768t2 = rHta768t3;
                                                if (((AXn6vn2N) it3.next()).AAWjF6fH == longValue3) {
                                                    arrayList3.add(obj11);
                                                    size6 = i;
                                                    rHta768t3 = rHta768t2;
                                                } else {
                                                    size6 = i;
                                                    rHta768t3 = rHta768t2;
                                                }
                                            }
                                        }
                                        i = size6;
                                        rHta768t2 = rHta768t3;
                                        size6 = i;
                                        rHta768t3 = rHta768t2;
                                    }
                                    rHta768t = rHta768t3;
                                    if (longValue3 != longValue4 && !arrayList3.isEmpty()) {
                                        if (!arrayList3.isEmpty()) {
                                            int size7 = arrayList3.size();
                                            int i11 = 0;
                                            while (i11 < size7) {
                                                Object obj12 = arrayList3.get(i11);
                                                i11++;
                                                String str6 = (String) obj12;
                                                if (ecfmv2.DeqBrqJkz(str6)) {
                                                    List DVehOvVpO4 = ecfmv2.DVehOvVpO(str6);
                                                    if (!DVehOvVpO4.isEmpty()) {
                                                        Iterator it4 = DVehOvVpO4.iterator();
                                                        while (it4.hasNext()) {
                                                            if (((AXn6vn2N) it4.next()).AAWjF6fH == longValue4) {
                                                            }
                                                        }
                                                    }
                                                }
                                                ecfmv = ecfmv2;
                                                dlg4i.invoke(ecfmv);
                                            }
                                        }
                                        Map map2 = ecfmv2.HFMOOd6dn;
                                        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList3, 10));
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2 < 16 ? 16 : ABtCvv2);
                                        int size8 = arrayList3.size();
                                        int i12 = 0;
                                        while (i12 < size8) {
                                            Object obj13 = arrayList3.get(i12);
                                            i12++;
                                            String str7 = (String) obj13;
                                            linkedHashMap2.put(str7, EffectDef_mkhcLAB.nRQYckxJL(longValue3, longValue4, ecfmv2.DVehOvVpO(str7)));
                                        }
                                        IlzY9q = Model3D_eCfmV.YjE2wtb2(ecfmv2, 0L, null, null, null, P70L5.QsFrG(map2, linkedHashMap2), null, null, null, null, false, 131007).IlzY9q();
                                        ecfmv = IlzY9q;
                                        dlg4i.invoke(ecfmv);
                                    }
                                }
                                ecfmv = ecfmv2;
                                dlg4i.invoke(ecfmv);
                            }
                        }
                    } else {
                        ecfmv = (Model3D_eCfmV) bcoboemnl5.getValue();
                        long longValue5 = l.longValue();
                        long longValue6 = l2.longValue();
                        ecfmv.getClass();
                        if (longValue6 < 0) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            break;
                        } else {
                            if (ecfmv.qKXwb9(str) != null) {
                                String K9OlLG = EffectDef_AzTh91e.K9OlLG(str);
                                List DVehOvVpO5 = ecfmv.DVehOvVpO(K9OlLG);
                                if (longValue5 != longValue6 && ecfmv.DeqBrqJkz(K9OlLG)) {
                                    if (!DVehOvVpO5.isEmpty()) {
                                        Iterator it5 = DVehOvVpO5.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                if (((AXn6vn2N) it5.next()).AAWjF6fH == longValue5) {
                                                    if (!DVehOvVpO5.isEmpty()) {
                                                        Iterator it6 = DVehOvVpO5.iterator();
                                                        while (it6.hasNext()) {
                                                            if (((AXn6vn2N) it6.next()).AAWjF6fH == longValue6) {
                                                            }
                                                        }
                                                    }
                                                    ecfmv = Model3D_eCfmV.YjE2wtb2(ecfmv, 0L, null, null, null, P70L5.rinpGNjq6(ecfmv.HFMOOd6dn, new DataModel_yluye(K9OlLG, EffectDef_mkhcLAB.nRQYckxJL(longValue5, longValue6, DVehOvVpO5))), null, null, null, null, false, 131007).IlzY9q();
                                                }
                                            }
                                        }
                                    }
                                    rHta768t = rHta768t3;
                                    dlg4i.invoke(ecfmv);
                                }
                            }
                            ecfmv = ecfmv;
                            rHta768t = rHta768t3;
                            dlg4i.invoke(ecfmv);
                        }
                    }
                }
                bcoboemnl.setValue(null);
                bcoboemnl2.setValue(null);
                break;
            case 1:
                Ary37 ary37 = (Ary37) obj4;
                Ary37 ary372 = (Ary37) obj3;
                umLoksz umloksz = (umLoksz) obj2;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) obj5;
                if (!((Boolean) bcoboemnl8.getValue()).booleanValue()) {
                    Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) bcoboemnl9.getValue();
                    H2ruV u7AVZt5 = ecfmv3.u7AVZt5(ary37.f6rOkeW);
                    H2ruV u7AVZt52 = ecfmv3.u7AVZt5(ary372.f6rOkeW);
                    VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
                    bcoboemnl8.setValue(Boolean.TRUE);
                    bcoboemnl10.setValue(Boolean.FALSE);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new gsTqLCx(ecfmv3, ary37, ary372, vyuNBw, u7AVZt5, u7AVZt52, bcoboemnl8, bcoboemnl9, bcoboemnl10, bcoboemnl11, null), 3);
                    break;
                }
                break;
            case 2:
                Context context = (Context) obj7;
                clnTCv2M clntcv2m = (clnTCv2M) obj6;
                de0C1i de0c1i = (de0C1i) obj4;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj3;
                LeA3oG leA3oG = (LeA3oG) obj2;
                ArrayList Oniv55y = Timeline_G5BExk.Oniv55y((DataModel_ku1nCC8J) obj5, (bcOBOeMNL) obj, de0c1i);
                ArrayList arrayList4 = new ArrayList();
                int size9 = Oniv55y.size();
                int i13 = 0;
                while (i13 < size9) {
                    Object obj14 = Oniv55y.get(i13);
                    i13++;
                    if (Timeline_G5BExk.efpUr(de0c1i, (String) obj14)) {
                        arrayList4.add(obj14);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    int size10 = arrayList4.size();
                    int i14 = 0;
                    while (i14 < size10) {
                        Object obj15 = arrayList4.get(i14);
                        i14++;
                        wrznDVW wrzndvw = (wrznDVW) ((Map) de0c1i.getValue()).get((String) obj15);
                        if (wrzndvw == null || !wrzndvw.ETXmI) {
                            Ads_z = true;
                            size = arrayList4.size();
                            z2 = false;
                            i2 = 0;
                            while (i2 < size) {
                                Object obj16 = arrayList4.get(i2);
                                i2++;
                                String str8 = (String) obj16;
                                ListIterator listIterator = ku1ncc8j.listIterator();
                                int i15 = 0;
                                while (true) {
                                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                                    if (!l3yuamda6.hasNext()) {
                                        i15 = -1;
                                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str8)) {
                                        i15++;
                                    }
                                }
                                if (i15 != -1) {
                                    if (!Ads_z && ((wrznDVW) ku1ncc8j.get(i15)).ETXmI) {
                                        List<HyAptSK> ul9uLJUM = leA3oG.ul9uLJUM(str8);
                                        if (!ul9uLJUM.isEmpty()) {
                                            for (HyAptSK hyAptSK : ul9uLJUM) {
                                                List list = EffectDef_X5eGk7w.f6rOkeW;
                                                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
                                                if (whjgU != null && whjgU.rGxYDgGQl) {
                                                    z3 = Ads_z;
                                                    z2 = true;
                                                    Ads_z = z3;
                                                }
                                            }
                                        }
                                    }
                                    if (((wrznDVW) ku1ncc8j.get(i15)).ETXmI != Ads_z) {
                                        z3 = Ads_z;
                                        ku1ncc8j.set(i15, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i15), null, null, null, null, null, null, 0L, 0L, null, null, z3, false, false, null, null, null, null, null, false, null, 2095103));
                                        Ads_z = z3;
                                    }
                                }
                                z3 = Ads_z;
                                Ads_z = z3;
                            }
                            if (z2) {
                                UI_exqX7Ra.whjgU(context, clntcv2m.CzTLs(), false);
                                break;
                            }
                        }
                    }
                }
                Ads_z = false;
                size = arrayList4.size();
                z2 = false;
                i2 = 0;
                while (i2 < size) {
                }
                if (z2) {
                }
                break;
            case 3:
                Timeline_G5BExk.IexGxNR((clnTCv2M) obj6, (Context) obj5, (de0C1i) obj4, (BiWD0) obj3, (N1fObMQ) obj2, (String) obj, (List) obj7);
                break;
            case 4:
                ArrayList arrayList5 = (ArrayList) obj7;
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj6;
                Context context2 = (Context) obj5;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj4;
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj3;
                jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) obj2;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) obj;
                int size11 = arrayList5.size();
                int i16 = 0;
                while (i16 < size11) {
                    Object obj17 = arrayList5.get(i16);
                    i16++;
                    String str9 = (String) obj17;
                    ListIterator listIterator2 = ku1ncc8j2.listIterator();
                    int i17 = i6;
                    while (true) {
                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                        if (!l3yuamda62.hasNext()) {
                            i17 = i5;
                        } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str9)) {
                            i17++;
                        }
                    }
                    if (i17 != i5) {
                        wrznDVW wrzndvw2 = (wrznDVW) ku1ncc8j2.get(i17);
                        BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                        FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
                        if (fLGIkr != null && !FrFCZD.M2b6zB(fLGIkr.whjgU)) {
                            if (!ku1ncc8j2.isEmpty()) {
                                ListIterator listIterator3 = ku1ncc8j2.listIterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                    if (l3yuamda63.hasNext()) {
                                        arrayList = arrayList5;
                                        String str10 = ((wrznDVW) l3yuamda63.next()).f6rOkeW;
                                        i3 = size11;
                                        if (T2AXuk0.w1oFEcp8(str10, str9 + "_audio_")) {
                                            UI_exqX7Ra.whjgU(context2, clntcv2m2.jEfKC(), false);
                                        } else {
                                            arrayList5 = arrayList;
                                            size11 = i3;
                                        }
                                    }
                                }
                                arrayList5 = arrayList;
                                size11 = i3;
                                i5 = -1;
                                i6 = 0;
                            }
                            arrayList = arrayList5;
                            i3 = size11;
                            String str11 = str9 + "_audio_" + System.currentTimeMillis();
                            String AAWjF6fH = v9PYFr2V.AAWjF6fH(wrzndvw2.whjgU, " audio");
                            ku1ncc8j2.add(i17, new wrznDVW(str11, AAWjF6fH, rMiNPd.AUDIO, new hXQHzPE1(1, fLGIkr.l844Z, fLGIkr.UgSSdblux, fLGIkr.whjgU, AAWjF6fH), null, false, null, wrzndvw2.pCMOplmOO, wrzndvw2.ADIKda, wrzndvw2.AAWjF6fH, null, false, false, false, null, null, null, null, null, false, null, 2096240));
                            Timeline_G5BExk.IiCqZky(ku1ncc8j2, wrzndvw2.AAWjF6fH);
                            jal4kp1rj.put(str11, Boolean.TRUE);
                            Float f = (Float) jal4kp1rj2.get(str9);
                            jal4kp1rj2.put(str11, Float.valueOf(f != null ? f.floatValue() : 1.0f));
                            jal4kp1rj2.put(str9, Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                            bcoboemnl12.setValue(str11);
                            UI_exqX7Ra.whjgU(context2, clntcv2m2.jEfKC(), false);
                            arrayList5 = arrayList;
                            size11 = i3;
                            i5 = -1;
                            i6 = 0;
                        }
                    }
                    arrayList = arrayList5;
                    i3 = size11;
                    arrayList5 = arrayList;
                    size11 = i3;
                    i5 = -1;
                    i6 = 0;
                }
                break;
            case 5:
                EffectDef_lr.l844Z((List) obj2, (bcOBOeMNL) obj, (bcOBOeMNL) obj7, (bcOBOeMNL) obj6, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, ((HyAptSK) obj3).f6rOkeW);
                break;
            case 6:
                Fqod6 fqod6 = (Fqod6) obj7;
                String str12 = (String) obj6;
                String str13 = (String) obj5;
                kZP27GF kzp27gf = (kZP27GF) obj4;
                dLG4I dlg4i2 = (dLG4I) obj3;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) obj;
                DataModel_eQlr9C eqlr9c = xKWtec.f6rOkeW;
                String str14 = EffectDef_kpF3wsvz.efpUr(fqod6.f6rOkeW, (String) ((PoseTrack_BwRocq) obj2).ADIKda) ? null : fqod6.whjgU;
                str12.getClass();
                String concat = (str14 == null ? str12 : v9PYFr2V.ETXmI(H6OWkXZ5h.VqSO4Lt("thisComp.layer(", H6OWkXZ5h.VqSO4Lt("\"", T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str14, "\\", "\\\\"), "\"", "\\\""), "\""), ")"), ".", str12)).concat("");
                BeBZNROm.ETXmI.getClass();
                BeBZNROm ETXmI = as1.ETXmI(str12);
                if (ETXmI != null) {
                    size2 = ETXmI.QVd7WzeM.size();
                } else {
                    List IexGxNR = EffectDef_dw.IexGxNR(str12);
                    size2 = IexGxNR != null ? IexGxNR.size() : 1;
                }
                if (size2 > 1) {
                    bcoboemnl13.setValue(new D4PFovZdz(fqod6, str13, concat, BVWVeKmIb.tDwmhV29(PoseTrack_WRD4fCj7.whjgU, size2), false, kzp27gf));
                    break;
                } else {
                    dlg4i2.invoke(concat);
                    break;
                }
            case 7:
                FwjSc fwjSc = (FwjSc) obj6;
                umLoksz umloksz2 = (umLoksz) obj5;
                bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) obj7;
                RbHtkTk rbHtkTk = (RbHtkTk) obj4;
                clnTCv2M clntcv2m3 = (clnTCv2M) obj3;
                Context context3 = (Context) obj2;
                ((bcOBOeMNL) obj).setValue(null);
                if (EffectDef_kpF3wsvz.efpUr((String) bcoboemnl14.getValue(), fwjSc.f6rOkeW)) {
                    bcoboemnl14.setValue(null);
                }
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new S0zrp61M(rbHtkTk, clntcv2m3, fwjSc, context3, null, 16), 3);
                break;
            case 8:
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj5;
                Ary37 ary373 = (Ary37) obj4;
                umLoksz umloksz3 = (umLoksz) obj3;
                bcOBOeMNL bcoboemnl15 = (bcOBOeMNL) obj;
                bcOBOeMNL bcoboemnl16 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl17 = (bcOBOeMNL) obj6;
                Ary37 ary374 = (Ary37) obj2;
                if (!((Boolean) bcoboemnl15.getValue()).booleanValue()) {
                    H0hgFJ9 h0hgFJ9 = (H0hgFJ9) bcoboemnl16.getValue();
                    Model3D_eCfmV ecfmv4 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(h0hgFJ9.f6rOkeW, h0hgFJ9.whjgU, h0hgFJ9.ezDzCv6), h0hgFJ9.f6rOkeW.f6rOkeW, aQxJ86p36, h0hgFJ9.ul9uLJUM, h0hgFJ9.UgSSdblux, h0hgFJ9.l844Z).f6rOkeW;
                    H2ruV u7AVZt53 = ecfmv4.u7AVZt5(ary373.f6rOkeW);
                    bcoboemnl15.setValue(Boolean.TRUE);
                    bcoboemnl17.setValue(Boolean.FALSE);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz3, null, null, new n6zBHg6D(ecfmv4, ary373, ary374, aQxJ86p36, bcoboemnl15, bcoboemnl17, bcoboemnl16, u7AVZt53, null, 3), 3);
                    break;
                }
                break;
            default:
                WcEWMG wcEWMG = (WcEWMG) obj6;
                clnTCv2M clntcv2m4 = (clnTCv2M) obj3;
                AdiWBdA adiWBdA = (AdiWBdA) obj2;
                ((OeH2scV0n) obj7).f6rOkeW();
                kzQZc ADIKda = EffectDef_FnJjO.ADIKda(wcEWMG.f6rOkeW, ((wrznDVW) obj5).f6rOkeW, ((fGWhN) obj4).f6rOkeW, ((Boolean) ((bcOBOeMNL) obj).getValue()).booleanValue(), ((xIoW1C) wcEWMG.pCMOplmOO.getValue()).f6rOkeW);
                if (ADIKda.f6rOkeW.isEmpty()) {
                    wcEWMG.pCMOplmOO(clntcv2m4.EXVA7hdZ(), false);
                    break;
                } else {
                    Map map3 = ADIKda.f6rOkeW;
                    WcEWMG wcEWMG2 = adiWBdA.f6rOkeW;
                    if (!map3.isEmpty()) {
                        Object ADIKda2 = wcEWMG2.ADIKda();
                        for (Map.Entry entry : map3.entrySet()) {
                            wcEWMG2.AAWjF6fH((String) entry.getKey(), new S8E20((FibivntCh) entry.getValue(), 1));
                        }
                        wcEWMG2.whjgU(ADIKda2);
                    }
                    UI_exqX7Ra.whjgU(wcEWMG.wZgCypW, clntcv2m4.Ogv7kGi(ADIKda.whjgU, ADIKda.ezDzCv6), false);
                    break;
                }
        }
        return rHta768t3;
    }

    public /* synthetic */ SudRigEj(Ary37 ary37, Ary37 ary372, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        this.ADIKda = 1;
        this.LyrUgTu = ary37;
        this.wZgCypW = ary372;
        this.K9OlLG = umloksz;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
        this.ETXmI = bcoboemnl3;
        this.yzolvGg = bcoboemnl4;
    }

    public /* synthetic */ SudRigEj(HyAptSK hyAptSK, List list, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5) {
        this.ADIKda = 5;
        this.wZgCypW = hyAptSK;
        this.K9OlLG = list;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
        this.ETXmI = bcoboemnl3;
        this.yzolvGg = bcoboemnl4;
        this.LyrUgTu = bcoboemnl5;
    }

    public /* synthetic */ SudRigEj(FwjSc fwjSc, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, RbHtkTk rbHtkTk, clnTCv2M clntcv2m, Context context) {
        this.ADIKda = 7;
        this.ETXmI = fwjSc;
        this.yzolvGg = umloksz;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
        this.LyrUgTu = rbHtkTk;
        this.wZgCypW = clntcv2m;
        this.K9OlLG = context;
    }

    public /* synthetic */ SudRigEj(Context context, clnTCv2M clntcv2m, DataModel_ku1nCC8J ku1ncc8j, bcOBOeMNL bcoboemnl, de0C1i de0c1i, DataModel_ku1nCC8J ku1ncc8j2, LeA3oG leA3oG) {
        this.ADIKda = 2;
        this.QVd7WzeM = context;
        this.ETXmI = clntcv2m;
        this.yzolvGg = ku1ncc8j;
        this.AAWjF6fH = bcoboemnl;
        this.LyrUgTu = de0c1i;
        this.wZgCypW = ku1ncc8j2;
        this.K9OlLG = leA3oG;
    }

    public /* synthetic */ SudRigEj(Object obj, Object obj2, Object obj3, Object obj4, de0C1i de0c1i, Object obj5, Object obj6, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = de0c1i;
        this.wZgCypW = obj5;
        this.K9OlLG = obj6;
    }

    public /* synthetic */ SudRigEj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.wZgCypW = obj5;
        this.K9OlLG = obj6;
        this.AAWjF6fH = bcoboemnl;
    }
}
