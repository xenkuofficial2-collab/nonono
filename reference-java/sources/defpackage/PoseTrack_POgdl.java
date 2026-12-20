package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_POgdl extends igZqu implements HZG6iE9 {
    public final /* synthetic */ clnTCv2M O6GpiiET;
    public final /* synthetic */ DataModel_ku1nCC8J VqSO4Lt;
    public final /* synthetic */ BiWD0 qLct9R1Ik;
    public final /* synthetic */ Context rGxYDgGQl;
    public final /* synthetic */ LeA3oG rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_POgdl(DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, LeA3oG leA3oG, Context context, clnTCv2M clntcv2m) {
        super(2, EffectDef_VVuLd.class, "copyLaneKeyframes", "EditorScreenContent$copyLaneKeyframes(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/angkin/keyflow/engine/KeyframeStore;Lcom/angkin/keyflow/engine/EffectStore;Landroid/content/Context;Lcom/angkin/keyflow/i18n/Strings;Ljava/lang/String;Ljava/util/List;)V", 0);
        this.VqSO4Lt = ku1ncc8j;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = leA3oG;
        this.rGxYDgGQl = context;
        this.O6GpiiET = clntcv2m;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        YR5qZM yR5qZM;
        String str;
        String str2;
        Object obj4;
        wrznDVW wrzndvw;
        Object obj5;
        Object obj6;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        List UgSSdblux;
        Object obj7;
        Object obj8;
        String str3 = (String) obj;
        List list = (List) obj2;
        str3.getClass();
        list.getClass();
        ListIterator listIterator = this.VqSO4Lt.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = l3yuamda6.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str3)) {
                break;
            }
        }
        wrznDVW wrzndvw2 = (wrznDVW) obj3;
        if (wrzndvw2 == null) {
            yR5qZM = null;
        } else {
            BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            for (Object obj9 : list) {
                if (EffectDef_kpF3wsvz.efpUr(((xb1SeqG) obj9).f6rOkeW, str3)) {
                    arrayList.add(obj9);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj10 = arrayList.get(i);
                i++;
                xb1SeqG xb1seqg = (xb1SeqG) obj10;
                String str4 = xb1seqg.whjgU;
                long j = xb1seqg.ezDzCv6;
                DataModel_yluye DeqBrqJkz = DepthMeshTextureRenderer.DeqBrqJkz(str4);
                if (DeqBrqJkz != null) {
                    ixQaRVkBD ixqarvkbd = (ixQaRVkBD) DeqBrqJkz.ADIKda;
                    String str5 = (String) DeqBrqJkz.AAWjF6fH;
                    List rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                    if (rGxYDgGQl != null) {
                        Iterator it = rGxYDgGQl.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj6 = null;
                                obj8 = null;
                                break;
                            }
                            obj8 = it.next();
                            obj6 = null;
                            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj8).f6rOkeW, str5)) {
                                break;
                            }
                        }
                        xsf5ve8ae = (Timeline_xsf5Ve8AE) obj8;
                    } else {
                        obj6 = null;
                        xsf5ve8ae = null;
                    }
                    if (xsf5ve8ae != null && (UgSSdblux = xsf5ve8ae.UgSSdblux(ixqarvkbd)) != null) {
                        Iterator it2 = UgSSdblux.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj7 = obj6;
                                break;
                            }
                            obj7 = it2.next();
                            if (((AXn6vn2N) obj7).AAWjF6fH == j) {
                                break;
                            }
                        }
                        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj7;
                        if (aXn6vn2N != null) {
                            Object obj11 = linkedHashMap.get(str4);
                            if (obj11 == null) {
                                obj11 = new LinkedHashMap();
                                linkedHashMap.put(str4, obj11);
                            }
                            ((Map) obj11).put(Long.valueOf(aXn6vn2N.AAWjF6fH), aXn6vn2N);
                        }
                    }
                } else {
                    hdYbi.QVd7WzeM.getClass();
                    List<String> rj2oTU = Model3D_ts1.rj2oTU(str4);
                    if (rj2oTU == null) {
                        rj2oTU = Timeline_xc1.LjzdkTaiR(str4);
                    }
                    for (String str6 : rj2oTU) {
                        Iterator it3 = this.qLct9R1Ik.ADIKda(str3, str6).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                wrzndvw = wrzndvw2;
                                obj5 = null;
                                break;
                            }
                            obj5 = it3.next();
                            wrzndvw = wrzndvw2;
                            if (((AXn6vn2N) obj5).AAWjF6fH == j) {
                                break;
                            }
                            wrzndvw2 = wrzndvw;
                        }
                        AXn6vn2N aXn6vn2N2 = (AXn6vn2N) obj5;
                        if (aXn6vn2N2 != null) {
                            Object obj12 = linkedHashMap.get(str6);
                            if (obj12 == null) {
                                obj12 = new LinkedHashMap();
                                linkedHashMap.put(str6, obj12);
                            }
                            ((Map) obj12).put(Long.valueOf(aXn6vn2N2.AAWjF6fH), aXn6vn2N2);
                        }
                        wrzndvw2 = wrzndvw;
                    }
                }
                wrzndvw2 = wrzndvw2;
            }
            wrznDVW wrzndvw3 = wrzndvw2;
            if (linkedHashMap.isEmpty()) {
                yR5qZM = null;
            } else {
                Collection values = linkedHashMap.values();
                values.getClass();
                Iterator it4 = values.iterator();
                if (!it4.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                long longValue = ((Number) BVWVeKmIb.jaf6vzc1U(((Map) it4.next()).keySet())).longValue();
                while (it4.hasNext()) {
                    long longValue2 = ((Number) BVWVeKmIb.jaf6vzc1U(((Map) it4.next()).keySet())).longValue();
                    if (longValue > longValue2) {
                        longValue = longValue2;
                    }
                }
                List ul9uLJUM = this.rj2oTU.ul9uLJUM(str3);
                String str7 = wrzndvw3.f6rOkeW;
                String str8 = wrzndvw3.whjgU;
                rMiNPd rminpd = wrzndvw3.ezDzCv6;
                dqe5KkZ dqe5kkz = bR5hKZl9 instanceof dqe5KkZ ? (dqe5KkZ) bR5hKZl9 : null;
                yToyNaXI ytoynaxi = dqe5kkz != null ? dqe5kkz.f6rOkeW : null;
                ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str9 = (String) entry.getKey();
                    List<AXn6vn2N> pKfbhz1 = BVWVeKmIb.pKfbhz1(((Map) entry.getValue()).values(), new hmdnWs(14));
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                    for (AXn6vn2N aXn6vn2N3 : pKfbhz1) {
                        arrayList3.add(AXn6vn2N.f6rOkeW(aXn6vn2N3, null, aXn6vn2N3.AAWjF6fH - longValue, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045));
                    }
                    str9.getClass();
                    if (str9.startsWith("fx:")) {
                        String IlzY9q = FrFCZD.IlzY9q(str9, "fx:");
                        str = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        Iterator it5 = ul9uLJUM.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                obj4 = null;
                                break;
                            }
                            obj4 = it5.next();
                            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj4).f6rOkeW, str)) {
                                break;
                            }
                        }
                        HyAptSK hyAptSK = (HyAptSK) obj4;
                        if (hyAptSK != null) {
                            str2 = hyAptSK.whjgU;
                            arrayList2.add(new L3Aipom(str9, str2, arrayList3));
                        }
                    }
                    str2 = null;
                    arrayList2.add(new L3Aipom(str9, str2, arrayList3));
                }
                yR5qZM = new YR5qZM(str7, str8, rminpd, ytoynaxi, arrayList2);
            }
        }
        if (yR5qZM != null) {
            NhtWj.l844Z.setValue(yR5qZM);
            UI_exqX7Ra.whjgU(this.rGxYDgGQl, this.O6GpiiET.uwu3zPk3(yR5qZM.f6rOkeW(), yR5qZM.whjgU), false);
        }
        return RHta768t.f6rOkeW;
    }
}
