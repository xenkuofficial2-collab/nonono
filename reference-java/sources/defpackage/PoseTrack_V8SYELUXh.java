package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_V8SYELUXh extends igZqu implements dLG4I {
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public final /* synthetic */ MediaCodec_khwFzL O6GpiiET;
    public final /* synthetic */ DataModel_ku1nCC8J VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL kYyJL6z;
    public final /* synthetic */ BiWD0 qLct9R1Ik;
    public final /* synthetic */ R33OqMyX rGxYDgGQl;
    public final /* synthetic */ N1fObMQ rj2oTU;
    public final /* synthetic */ clnTCv2M v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_V8SYELUXh(DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, N1fObMQ n1fObMQ, R33OqMyX r33OqMyX, MediaCodec_khwFzL khwfzl, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        super(1, EffectDef_VVuLd.class, "timelineExtraLanes", "EditorScreenContent$timelineExtraLanes(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/angkin/keyflow/engine/KeyframeStore;Lcom/angkin/keyflow/engine/ExpressionStore;Lcom/angkin/keyflow/ui/screens/editor/panels/PoseUiState;Lcom/angkin/keyflow/ui/screens/editor/edit3d/ModelTimelineSources;Lcom/angkin/keyflow/i18n/Strings;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)Ljava/util/List;", 0);
        this.VqSO4Lt = ku1ncc8j;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = n1fObMQ;
        this.rGxYDgGQl = r33OqMyX;
        this.O6GpiiET = khwfzl;
        this.v1apS = clntcv2m;
        this.LjzdkTaiR = bcoboemnl;
        this.kYyJL6z = bcoboemnl2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v32 */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        String str;
        iSrlW8ZYG isrlw8zyg;
        Collection collection;
        List list;
        u6rhnCywH O6GpiiET;
        Collection collection2;
        ?? arrayList;
        PoseTrack_gUo9vfan guo9vfan;
        AQxJ86p36 aQxJ86p36;
        Object obj3;
        ?? arrayList2;
        AQxJ86p36 aQxJ86p362;
        DataModel_yluye yluyeVar;
        String str2 = (String) obj;
        str2.getClass();
        ListIterator listIterator = this.VqSO4Lt.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = l3yuamda6.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str2)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj2;
        clnTCv2M clntcv2m = this.v1apS;
        iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
        if (wrzndvw != null) {
            String str3 = wrzndvw.f6rOkeW;
            AQxJ86p36 aQxJ86p363 = (AQxJ86p36) ((Map) this.O6GpiiET.AAWjF6fH).get(str2);
            N1fObMQ n1fObMQ = this.rj2oTU;
            n1fObMQ.getClass();
            R33OqMyX r33OqMyX = this.rGxYDgGQl;
            r33OqMyX.getClass();
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            BiWD0 biWD0 = this.qLct9R1Ik;
            if (upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null) {
                str = str2;
                isrlw8zyg = isrlw8zyg2;
                collection2 = isrlw8zyg;
            } else {
                List<ziZyFV> list2 = guo9vfan.u7AVZt5;
                ArrayList arrayList3 = new ArrayList();
                for (ziZyFV zizyfv : list2) {
                    zizyfv.getClass();
                    int ordinal = zizyfv.ezDzCv6.ordinal();
                    iSrlW8ZYG isrlw8zyg3 = isrlw8zyg2;
                    String str4 = ordinal != 2 ? ordinal != 3 ? "pos" : "stick" : "rot";
                    String str5 = zizyfv.f6rOkeW;
                    List ul9uLJUM = QZ1oqTZB.ul9uLJUM(str4);
                    if (!ul9uLJUM.isEmpty()) {
                        Iterator it = ul9uLJUM.iterator();
                        while (it.hasNext()) {
                            aQxJ86p362 = aQxJ86p363;
                            if (!biWD0.ADIKda(str3, QZ1oqTZB.whjgU(str5, (String) it.next())).isEmpty()) {
                                yluyeVar = null;
                                break;
                            }
                            aQxJ86p363 = aQxJ86p362;
                        }
                    }
                    aQxJ86p362 = aQxJ86p363;
                    yluyeVar = new DataModel_yluye(QZ1oqTZB.whjgU(str5, str4), v9PYFr2V.ETXmI(zizyfv.whjgU, " · ", clntcv2m.ttsFboFV4(str4)));
                    if (yluyeVar != null) {
                        arrayList3.add(yluyeVar);
                    }
                    isrlw8zyg2 = isrlw8zyg3;
                    aQxJ86p363 = aQxJ86p362;
                }
                isrlw8zyg = isrlw8zyg2;
                AQxJ86p36 aQxJ86p364 = aQxJ86p363;
                List<Z0ijdx5D> list3 = guo9vfan.nccOKIk2y;
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                for (Z0ijdx5D z0ijdx5D : list3) {
                    arrayList4.add(new DataModel_yluye(EffectDef_AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW), v9PYFr2V.ETXmI(z0ijdx5D.whjgU, " · ", clntcv2m.ttsFboFV4("weight"))));
                }
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList4.get(i);
                    i++;
                    if (biWD0.ADIKda(str3, (String) ((DataModel_yluye) obj4).ADIKda).isEmpty()) {
                        arrayList5.add(obj4);
                    }
                }
                List<PoseTrack_YF7Lw> list4 = guo9vfan.kYyJL6z;
                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                for (PoseTrack_YF7Lw yF7Lw : list4) {
                    arrayList6.add(new DataModel_yluye(EffectDef_vg0.rj2oTU(yF7Lw.f6rOkeW), yF7Lw.whjgU));
                }
                ArrayList arrayList7 = new ArrayList();
                int size2 = arrayList6.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj5 = arrayList6.get(i2);
                    i2++;
                    if (biWD0.ADIKda(str3, (String) ((DataModel_yluye) obj5).ADIKda).isEmpty()) {
                        arrayList7.add(obj5);
                    }
                }
                collection2 = BVWVeKmIb.UwABhz(arrayList5, BVWVeKmIb.UwABhz(arrayList3, arrayList7));
                AQxJ86p36 aQxJ86p365 = (AQxJ86p36) r33OqMyX.pCMOplmOO.get(str3);
                if (aQxJ86p365 != null) {
                    aQxJ86p36 = aQxJ86p365;
                } else if (aQxJ86p364 == null) {
                    str = str2;
                } else {
                    aQxJ86p36 = aQxJ86p364;
                }
                String str6 = (String) r33OqMyX.whjgU.getValue();
                if (!EffectDef_kpF3wsvz.efpUr((String) r33OqMyX.f6rOkeW.getValue(), str3)) {
                    str6 = null;
                }
                Timeline_CIEeezFy WfEYtijf = ModelVideoImportPipeline.WfEYtijf(wrzndvw, biWD0, n1fObMQ);
                Iterable O6GpiiET2 = str6 != null ? MediaCodec_L8WylxF6.O6GpiiET(str6) : u3kuG.ADIKda;
                Map map = WfEYtijf.u7AVZt5;
                str3.getClass();
                Iterator it2 = WfEYtijf.f6rOkeW.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it2.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str3)) {
                        break;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj3;
                BR5hKZl9 bR5hKZl92 = wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null;
                uPkbNEF upkbnef2 = bR5hKZl92 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl92 : null;
                PoseTrack_gUo9vfan guo9vfan2 = upkbnef2 != null ? upkbnef2.f6rOkeW : null;
                if (guo9vfan2 == null) {
                    arrayList2 = isrlw8zyg;
                } else {
                    LinkedHashSet AAWjF6fH = MediaCodec_L8WylxF6.AAWjF6fH(guo9vfan2.rGxYDgGQl.keySet(), O6GpiiET2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        List list5 = (List) ((Map) entry.getValue()).get(str3);
                        if (list5 == null) {
                            list5 = isrlw8zyg;
                        }
                        if (!list5.isEmpty()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set keySet = linkedHashMap.keySet();
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it3 = keySet.iterator();
                    while (it3.hasNext()) {
                        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX((String) it3.next());
                        String str7 = vm8bbaTX != null ? (String) vm8bbaTX.ADIKda : null;
                        if (str7 != null) {
                            arrayList8.add(str7);
                        }
                    }
                    LinkedHashSet AAWjF6fH2 = MediaCodec_L8WylxF6.AAWjF6fH(AAWjF6fH, arrayList8);
                    Map map2 = WfEYtijf.nccOKIk2y;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : map2.entrySet()) {
                        if (((Map) entry2.getValue()).containsKey(str3)) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Set keySet2 = linkedHashMap2.keySet();
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it4 = keySet2.iterator();
                    while (it4.hasNext()) {
                        DataModel_yluye vm8bbaTX2 = EffectDef_ts0.vm8bbaTX((String) it4.next());
                        String str8 = vm8bbaTX2 != null ? (String) vm8bbaTX2.ADIKda : null;
                        if (str8 != null) {
                            arrayList9.add(str8);
                        }
                    }
                    LinkedHashSet AAWjF6fH3 = MediaCodec_L8WylxF6.AAWjF6fH(AAWjF6fH2, arrayList9);
                    List list6 = aQxJ86p36.f6rOkeW;
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj6 : list6) {
                        if (AAWjF6fH3.contains(((Ary37) obj6).f6rOkeW)) {
                            arrayList10.add(obj6);
                        }
                    }
                    arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
                    int size3 = arrayList10.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj7 = arrayList10.get(i3);
                        i3++;
                        Ary37 ary37 = (Ary37) obj7;
                        String str9 = ary37.f6rOkeW;
                        str9.getClass();
                        ArrayList arrayList11 = new ArrayList(3);
                        int i4 = size3;
                        int i5 = 0;
                        for (int i6 = 3; i5 < i6; i6 = 3) {
                            arrayList11.add(EffectDef_ts0.WfEYtijf(str9, "xyz".charAt(i5)));
                            i5++;
                        }
                        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("bone:", ary37.f6rOkeW, ":rotation");
                        ArrayList arrayList12 = new ArrayList();
                        int size4 = arrayList11.size();
                        ArrayList arrayList13 = arrayList10;
                        int i7 = 0;
                        while (i7 < size4) {
                            Object obj8 = arrayList11.get(i7);
                            int Ads_i8 = i7 + 1;
                            Map map3 = (Map) map.get((String) obj8);
                            List list7 = map3 != null ? (List) map3.get(str3) : null;
                            if (list7 == null) {
                                list7 = isrlw8zyg;
                            }
                            Map map4 = map;
                            int UI_i9 = i3;
                            int i10 = size4;
                            ArrayList arrayList14 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                            Iterator it5 = list7.iterator();
                            while (it5.hasNext()) {
                                arrayList14.add(Long.valueOf(((AXn6vn2N) it5.next()).AAWjF6fH));
                                str2 = str2;
                            }
                            kD6XDyk.rinpGNjq6(arrayList14, arrayList12);
                            map = map4;
                            i7 = Ads_i8;
                            i3 = UI_i9;
                            size4 = i10;
                        }
                        arrayList2.add(new PoseTrack_rNv8RLReJ(ary37, VqSO4Lt, arrayList11, BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList12)))));
                        str2 = str2;
                        size3 = i4;
                        arrayList10 = arrayList13;
                    }
                }
                str = str2;
                ArrayList arrayList15 = new ArrayList();
                for (Object obj9 : arrayList2) {
                    if (((PoseTrack_rNv8RLReJ) obj9).ul9uLJUM.isEmpty()) {
                        arrayList15.add(obj9);
                    }
                }
                ArrayList arrayList16 = new ArrayList(vughN.nRQYckxJL(arrayList15, 10));
                int size5 = arrayList15.size();
                int i11 = 0;
                while (i11 < size5) {
                    Object obj10 = arrayList15.get(i11);
                    i11++;
                    PoseTrack_rNv8RLReJ rnv8rlrej = (PoseTrack_rNv8RLReJ) obj10;
                    String str10 = rnv8rlrej.whjgU;
                    Ary37 ary372 = rnv8rlrej.f6rOkeW;
                    String str11 = ary372.whjgU;
                    String qKXwb9 = FrFCZD.qKXwb9(str11, ':', str11);
                    if (FrFCZD.M2b6zB(qKXwb9)) {
                        qKXwb9 = ary372.f6rOkeW;
                    }
                    arrayList16.add(new DataModel_yluye(str10, qKXwb9));
                }
                collection2 = BVWVeKmIb.UwABhz(collection2, arrayList16);
            }
            eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
            List<fGWhN> list8 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
            if (list8 == null) {
                list8 = isrlw8zyg;
            }
            if (list8.isEmpty()) {
                arrayList = isrlw8zyg;
            } else {
                arrayList = new ArrayList();
                for (fGWhN fgwhn : list8) {
                    String str12 = fgwhn.f6rOkeW;
                    String ETXmI = x81uH1X.ETXmI(str12, "param:", str12, ":value");
                    DataModel_yluye yluyeVar2 = !biWD0.ADIKda(str3, ETXmI).isEmpty() ? null : new DataModel_yluye(ETXmI, EffectDef_t4HKSl2w.AAWjF6fH(clntcv2m, fgwhn.whjgU));
                    if (yluyeVar2 != null) {
                        arrayList.add(yluyeVar2);
                    }
                }
            }
            collection = BVWVeKmIb.UwABhz(arrayList, collection2);
        } else {
            str = str2;
            isrlw8zyg = isrlw8zyg2;
            collection = null;
        }
        if (collection == null) {
            collection = isrlw8zyg;
        }
        bfH7b6 bfh7b6 = (bfH7b6) this.LjzdkTaiR.getValue();
        if (bfh7b6 != null) {
            bfH7b6 bfh7b62 = (((K0ByhRNIW) this.kYyJL6z.getValue()) == K0ByhRNIW.u7AVZt5 && bfh7b6.f6rOkeW.equals(str)) ? bfh7b6 : null;
            if (bfh7b62 != null && (O6GpiiET = bfh7b62.O6GpiiET(bfh7b62.ETXmI())) != null) {
                String K9OlLG = PoseTrack_Q0RgxZDQx.K9OlLG(O6GpiiET);
                if (!((K9OlLG.startsWith("pin:") && (T2AXuk0.BeCsUfuE(K9OlLG, ":front", false) || T2AXuk0.BeCsUfuE(K9OlLG, ":rot", false) || T2AXuk0.BeCsUfuE(K9OlLG, ":scale", false))) ? !bfh7b62.whjgU.ETXmI.ADIKda(bfh7b62.f6rOkeW, K9OlLG).isEmpty() : bfh7b62.LyrUgTu(O6GpiiET.f6rOkeW))) {
                    list = Timeline_xc1.LjzdkTaiR(new DataModel_yluye(K9OlLG, PoseTrack_Q0RgxZDQx.wZgCypW(O6GpiiET, K9OlLG, clntcv2m)));
                    return BVWVeKmIb.UwABhz(list, collection);
                }
            }
        }
        list = isrlw8zyg;
        return BVWVeKmIb.UwABhz(list, collection);
    }
}
