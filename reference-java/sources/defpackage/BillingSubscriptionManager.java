package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BillingSubscriptionManager {
    public static final WOEy44YKY AAWjF6fH;
    public static final bW8tfPp ADIKda;
    public static final WOEy44YKY ETXmI;
    public static final bW8tfPp HFMOOd6dn;
    public static final umV09vRkO LyrUgTu;
    public static final bW8tfPp QVd7WzeM;
    public static final bW8tfPp UgSSdblux;
    public static Billing_rcvRrKq ezDzCv6;
    public static final BillingSubscriptionManager f6rOkeW = new BillingSubscriptionManager();
    public static final WOEy44YKY l844Z;
    public static final WOEy44YKY pCMOplmOO;
    public static final bW8tfPp ul9uLJUM;
    public static final AW1fgN whjgU;
    public static final cTdogJy yzolvGg;

    static {
        bEFdO whjgU2 = Graphics_ucfY3hUbt.whjgU();
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        whjgU = EffectDef_VVuLd.whjgU(EffectDef_P7QN3tBz.IexGxNR(whjgU2, K7AczM5.f6rOkeW.LyrUgTu));
        bW8tfPp l844Z2 = GLRender_Nah0nt.l844Z(IR1o9YFUW.ADIKda);
        ul9uLJUM = l844Z2;
        l844Z = new WOEy44YKY(l844Z2);
        UgSSdblux = GLRender_Nah0nt.l844Z(null);
        bW8tfPp l844Z3 = GLRender_Nah0nt.l844Z(iSrlW8ZYG.ADIKda);
        HFMOOd6dn = l844Z3;
        pCMOplmOO = new WOEy44YKY(l844Z3);
        bW8tfPp l844Z4 = GLRender_Nah0nt.l844Z(Boolean.FALSE);
        ADIKda = l844Z4;
        AAWjF6fH = new WOEy44YKY(l844Z4);
        bW8tfPp l844Z5 = GLRender_Nah0nt.l844Z(null);
        QVd7WzeM = l844Z5;
        ETXmI = new WOEy44YKY(l844Z5);
        cTdogJy ezDzCv62 = EffectDef_kg2B870dM.ezDzCv6(4, 5, null);
        yzolvGg = ezDzCv62;
        LyrUgTu = new umV09vRkO(ezDzCv62);
    }

    public static void UgSSdblux() {
        if (ezDzCv6 != null) {
            bW8tfPp bw8tfpp = ul9uLJUM;
            Skjdi skjdi = null;
            if (bw8tfpp.getValue() != IR1o9YFUW.QVd7WzeM) {
                if (bw8tfpp.getValue() == IR1o9YFUW.AAWjF6fH && UgSSdblux.getValue() == null) {
                    EffectDef_kpF3wsvz.udFZ2CUi(whjgU, null, null, new dsWbGlE(2, skjdi, 3), 3);
                    return;
                }
                return;
            }
            Billing_rcvRrKq rcvrrkq = ezDzCv6;
            if (rcvrrkq == null) {
                return;
            }
            bw8tfpp.getClass();
            bw8tfpp.AAWjF6fH(null, IR1o9YFUW.ADIKda);
            rcvrrkq.ul9uLJUM(new Model3D_ts1(12));
        }
    }

    public static zB4Pml1Uz ezDzCv6(ArrayList arrayList) {
        Object next;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long optLong = ((PxXg4w) next).ezDzCv6.optLong("purchaseTime");
                do {
                    Object next2 = it.next();
                    long optLong2 = ((PxXg4w) next2).ezDzCv6.optLong("purchaseTime");
                    if (optLong < optLong2) {
                        next = next2;
                        optLong = optLong2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        PxXg4w pxXg4w = (PxXg4w) next;
        if (pxXg4w == null) {
            return null;
        }
        String str = pxXg4w.f6rOkeW;
        str.getClass();
        String str2 = pxXg4w.whjgU;
        str2.getClass();
        return new zB4Pml1Uz(str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0300, code lost:
    
        if (r3.equals("P7D") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0318, code lost:
    
        r28 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0309, code lost:
    
        if (r3.equals("P1Y") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0315, code lost:
    
        if (r3.equals("P1W") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0321, code lost:
    
        if (r3.equals("P1M") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02f7, code lost:
    
        if (r3.equals("P12M") == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x030c, code lost:
    
        r28 = r7;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:90:0x02ed. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(ZoQjxgQI zoQjxgQI) {
        Oy1WUj oy1WUj;
        int i;
        int i2;
        Object obj;
        iSrlW8ZYG isrlw8zyg;
        RHta768t rHta768t;
        List list;
        Object obj2;
        int i3;
        RHta768t rHta768t2;
        Integer num;
        Zz9gPye zz9gPye;
        Object obj3;
        szE7sZv sze7szv;
        Object obj4;
        Integer num2;
        aRiy19 ariy19;
        Zz9gPye zz9gPye2;
        szE7sZv sze7szv2;
        Integer valueOf;
        Integer num3;
        szE7sZv sze7szv3;
        if (zoQjxgQI instanceof Oy1WUj) {
            oy1WUj = (Oy1WUj) zoQjxgQI;
            int i4 = oy1WUj.AAWjF6fH;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oy1WUj.AAWjF6fH = i4 - Integer.MIN_VALUE;
                Object obj5 = oy1WUj.ADIKda;
                i = oy1WUj.AAWjF6fH;
                int i5 = 4;
                RHta768t rHta768t3 = RHta768t.f6rOkeW;
                int i6 = 0;
                ?? r5 = 0;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj5);
                    Billing_rcvRrKq rcvrrkq = ezDzCv6;
                    if (rcvrrkq == null) {
                        return rHta768t3;
                    }
                    g6 g6Var = new g6(13, (boolean) (r5 == true ? 1 : 0));
                    List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new sGrcUYlZL());
                    if (LjzdkTaiR.isEmpty()) {
                        Analytics_hLre3N.wZgCypW("Product list cannot be empty.");
                        return null;
                    }
                    HashSet hashSet = new HashSet();
                    Iterator it = LjzdkTaiR.iterator();
                    while (it.hasNext()) {
                        ((sGrcUYlZL) it.next()).getClass();
                        hashSet.add("subs");
                    }
                    if (hashSet.size() > 1) {
                        Analytics_hLre3N.wZgCypW("All products should be Ads_of the same product type.");
                        return null;
                    }
                    km VqSO4Lt = km.VqSO4Lt(LjzdkTaiR);
                    g6Var.AAWjF6fH = VqSO4Lt;
                    if (VqSO4Lt == null) {
                        Analytics_hLre3N.wZgCypW("Product list must be set to a non empty list.");
                        return null;
                    }
                    Ads_rg0 rg0Var = new Ads_rg0(g6Var);
                    oy1WUj.AAWjF6fH = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(oy1WUj));
                    fphcpxco.rj2oTU();
                    rcvrrkq.ezDzCv6(rg0Var, new UI_ld9AgrP2i(i5, fphcpxco));
                    obj5 = fphcpxco.VqSO4Lt();
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj5 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj5);
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) obj5;
                Object obj6 = yluyeVar.ADIKda;
                obj6.getClass();
                Object obj7 = yluyeVar.AAWjF6fH;
                obj7.getClass();
                List list2 = (List) obj7;
                i2 = ((BemFWjc) obj6).f6rOkeW;
                bW8tfPp bw8tfpp = ul9uLJUM;
                if (i2 == 0) {
                    bw8tfpp.getClass();
                    bw8tfpp.AAWjF6fH(null, IR1o9YFUW.QVd7WzeM);
                    return rHta768t3;
                }
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (EffectDef_kpF3wsvz.efpUr(((Billing_ZC4A2b1qk) obj).ezDzCv6, "keyflow_pro")) {
                        break;
                    }
                }
                Billing_ZC4A2b1qk zC4A2b1qk = (Billing_ZC4A2b1qk) obj;
                UgSSdblux.ADIKda(zC4A2b1qk);
                iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
                if (zC4A2b1qk != null) {
                    DataModel_eQlr9C eqlr9c = MZ0JgHC.f6rOkeW;
                    Iterable<EcJip5> iterable = zC4A2b1qk.pCMOplmOO;
                    if (iterable == null) {
                        iterable = isrlw8zyg2;
                    }
                    int i7 = 10;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                    for (EcJip5 ecJip5 : iterable) {
                        String str = ecJip5.f6rOkeW;
                        str.getClass();
                        String str2 = ecJip5.whjgU;
                        String str3 = ecJip5.ezDzCv6;
                        str3.getClass();
                        ArrayList arrayList2 = (ArrayList) ecJip5.ul9uLJUM.ADIKda;
                        arrayList2.getClass();
                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, i7));
                        int size = arrayList2.size();
                        while (i6 < size) {
                            Object obj8 = arrayList2.get(i6);
                            i6++;
                            RdNNM rdNNM = (RdNNM) obj8;
                            long j = rdNNM.whjgU;
                            String str4 = rdNNM.f6rOkeW;
                            str4.getClass();
                            String str5 = rdNNM.ezDzCv6;
                            str5.getClass();
                            iSrlW8ZYG isrlw8zyg3 = isrlw8zyg2;
                            String str6 = rdNNM.ul9uLJUM;
                            str6.getClass();
                            arrayList3.add(new szE7sZv(j, str4, str5, str6, rdNNM.l844Z));
                            arrayList2 = arrayList2;
                            isrlw8zyg2 = isrlw8zyg3;
                        }
                        arrayList.add(new vz8fQ0Ms(str, str2, str3, arrayList3));
                        isrlw8zyg2 = isrlw8zyg2;
                        i6 = 0;
                        i7 = 10;
                    }
                    isrlw8zyg = isrlw8zyg2;
                    ?? linkedHashMap = new LinkedHashMap();
                    int size2 = arrayList.size();
                    int Ads_i8 = 0;
                    while (Ads_i8 < size2) {
                        Object obj9 = arrayList.get(Ads_i8);
                        Ads_i8++;
                        String str7 = ((vz8fQ0Ms) obj9).f6rOkeW;
                        ?? r7 = linkedHashMap.get(str7);
                        if (r7 == null) {
                            r7 = lwH0w.rj2oTU(str7, linkedHashMap);
                        }
                        ((List) r7).add(obj9);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it3.hasNext();
                        aRiy19 ariy192 = aRiy19.MONTH;
                        aRiy19 ariy193 = aRiy19.WEEK;
                        aRiy19 ariy194 = aRiy19.YEAR;
                        long j2 = 0;
                        if (hasNext) {
                            Map.Entry entry = (Map.Entry) it3.next();
                            String str8 = (String) entry.getKey();
                            List list3 = (List) entry.getValue();
                            Iterator it4 = list3.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    obj3 = it4.next();
                                    if (((vz8fQ0Ms) obj3).whjgU == null) {
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            vz8fQ0Ms vz8fq0ms = (vz8fQ0Ms) obj3;
                            if (vz8fq0ms == null || (sze7szv = (szE7sZv) BVWVeKmIb.NrZbcH(vz8fq0ms.ul9uLJUM)) == null) {
                                zz9gPye2 = null;
                            } else {
                                Iterator it5 = list3.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        obj4 = it5.next();
                                        vz8fQ0Ms vz8fq0ms2 = (vz8fQ0Ms) obj4;
                                        if (vz8fq0ms2.whjgU == null || (sze7szv3 = (szE7sZv) BVWVeKmIb.Jtx7w0m(vz8fq0ms2.ul9uLJUM)) == null || sze7szv3.f6rOkeW != 0) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                vz8fQ0Ms vz8fq0ms3 = (vz8fQ0Ms) obj4;
                                if (vz8fq0ms3 == null || (sze7szv2 = (szE7sZv) BVWVeKmIb.Jtx7w0m(vz8fq0ms3.ul9uLJUM)) == null) {
                                    num2 = null;
                                } else {
                                    String str9 = sze7szv2.ul9uLJUM;
                                    DataModel_eQlr9C eqlr9c2 = MZ0JgHC.f6rOkeW;
                                    String upperCase = str9.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    R9L5E ezDzCv62 = eqlr9c2.ezDzCv6(upperCase);
                                    if (ezDzCv62 == null) {
                                        valueOf = null;
                                    } else {
                                        String str10 = (String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(1);
                                        String str11 = (String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(2);
                                        String str12 = (String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(3);
                                        String str13 = (String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(4);
                                        Integer JDp16 = IfHYK.JDp16(str10);
                                        int intValue = (JDp16 != null ? JDp16.intValue() : 0) * 365;
                                        Integer JDp162 = IfHYK.JDp16(str11);
                                        int intValue2 = ((JDp162 != null ? JDp162.intValue() : 0) * 30) + intValue;
                                        Integer JDp163 = IfHYK.JDp16(str12);
                                        int intValue3 = ((JDp163 != null ? JDp163.intValue() : 0) * 7) + intValue2;
                                        Integer JDp164 = IfHYK.JDp16(str13);
                                        int intValue4 = intValue3 + (JDp164 != null ? JDp164.intValue() : 0);
                                        valueOf = Integer.valueOf(intValue4);
                                        if (intValue4 <= 0) {
                                            valueOf = null;
                                        }
                                    }
                                    if (valueOf != null) {
                                        int intValue5 = valueOf.intValue();
                                        int UI_i9 = sze7szv2.l844Z;
                                        if (UI_i9 < 1) {
                                            UI_i9 = 1;
                                        }
                                        num3 = Integer.valueOf(intValue5 * UI_i9);
                                    } else {
                                        num3 = null;
                                    }
                                    num2 = num3;
                                }
                                String upperCase2 = sze7szv.ul9uLJUM.toUpperCase(Locale.ROOT);
                                upperCase2.getClass();
                                switch (upperCase2.hashCode()) {
                                    case 78476:
                                        break;
                                    case 78486:
                                        break;
                                    case 78488:
                                        break;
                                    case 78653:
                                        break;
                                    case 2431996:
                                        break;
                                    default:
                                        ariy192 = aRiy19.OTHER;
                                        ariy19 = ariy192;
                                        break;
                                }
                                zz9gPye2 = new Zz9gPye(str8, ariy19, sze7szv.whjgU, sze7szv.f6rOkeW, sze7szv.ezDzCv6, vz8fq0ms3 != null ? vz8fq0ms3.ezDzCv6 : vz8fq0ms.ezDzCv6, num2, null);
                            }
                            if (zz9gPye2 != null) {
                                arrayList4.add(zz9gPye2);
                            }
                        } else {
                            int size3 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 < size3) {
                                    obj2 = arrayList4.get(i10);
                                    i10++;
                                    if (((Zz9gPye) obj2).whjgU == ariy192) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            Zz9gPye zz9gPye3 = (Zz9gPye) obj2;
                            if (zz9gPye3 == null) {
                                int size4 = arrayList4.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 < size4) {
                                        zz9gPye = arrayList4.get(i11);
                                        i11++;
                                        if (((Zz9gPye) zz9gPye).whjgU == ariy193) {
                                        }
                                    } else {
                                        zz9gPye = 0;
                                    }
                                }
                                zz9gPye3 = zz9gPye;
                            }
                            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                            int size5 = arrayList4.size();
                            int i12 = 0;
                            while (i12 < size5) {
                                Object obj10 = arrayList4.get(i12);
                                i12++;
                                Zz9gPye zz9gPye4 = (Zz9gPye) obj10;
                                aRiy19 ariy195 = zz9gPye4.whjgU;
                                String str14 = zz9gPye4.l844Z;
                                if (ariy195 != ariy194 || zz9gPye3 == null) {
                                    i3 = size5;
                                    rHta768t2 = rHta768t3;
                                } else {
                                    if (str14.equals(zz9gPye3.l844Z)) {
                                        long j3 = zz9gPye3.ul9uLJUM;
                                        if (j3 > j2) {
                                            i3 = size5;
                                            rHta768t2 = rHta768t3;
                                            int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue((1.0d - ((zz9gPye4.ul9uLJUM * ariy195.ADIKda) / (j3 * zz9gPye3.whjgU.ADIKda))) * 100.0d);
                                            Integer valueOf2 = Integer.valueOf(OR3ZV9Ue);
                                            if (1 <= OR3ZV9Ue && OR3ZV9Ue < 100) {
                                                num = valueOf2;
                                                String str15 = zz9gPye4.f6rOkeW;
                                                String str16 = zz9gPye4.ezDzCv6;
                                                long j4 = zz9gPye4.ul9uLJUM;
                                                String str17 = zz9gPye4.UgSSdblux;
                                                Integer num4 = zz9gPye4.HFMOOd6dn;
                                                str15.getClass();
                                                str17.getClass();
                                                zz9gPye4 = new Zz9gPye(str15, ariy195, str16, j4, str14, str17, num4, num);
                                            }
                                            num = null;
                                            String str152 = zz9gPye4.f6rOkeW;
                                            String str162 = zz9gPye4.ezDzCv6;
                                            long j42 = zz9gPye4.ul9uLJUM;
                                            String str172 = zz9gPye4.UgSSdblux;
                                            Integer num42 = zz9gPye4.HFMOOd6dn;
                                            str152.getClass();
                                            str172.getClass();
                                            zz9gPye4 = new Zz9gPye(str152, ariy195, str162, j42, str14, str172, num42, num);
                                        }
                                    }
                                    i3 = size5;
                                    rHta768t2 = rHta768t3;
                                    num = null;
                                    String str1522 = zz9gPye4.f6rOkeW;
                                    String str1622 = zz9gPye4.ezDzCv6;
                                    long j422 = zz9gPye4.ul9uLJUM;
                                    String str1722 = zz9gPye4.UgSSdblux;
                                    Integer num422 = zz9gPye4.HFMOOd6dn;
                                    str1522.getClass();
                                    str1722.getClass();
                                    zz9gPye4 = new Zz9gPye(str1522, ariy195, str1622, j422, str14, str1722, num422, num);
                                }
                                arrayList5.add(zz9gPye4);
                                j2 = 0;
                                rHta768t3 = rHta768t2;
                                size5 = i3;
                            }
                            rHta768t = rHta768t3;
                            list = BVWVeKmIb.pKfbhz1(arrayList5, new H6eEapd(27));
                        }
                    }
                } else {
                    isrlw8zyg = isrlw8zyg2;
                    rHta768t = rHta768t3;
                    list = null;
                }
                if (list == null) {
                    list = isrlw8zyg;
                }
                bW8tfPp bw8tfpp2 = HFMOOd6dn;
                bw8tfpp2.getClass();
                bw8tfpp2.AAWjF6fH(null, list);
                bw8tfpp.getClass();
                bw8tfpp.AAWjF6fH(null, IR1o9YFUW.AAWjF6fH);
                return rHta768t;
            }
        }
        oy1WUj = new Oy1WUj(zoQjxgQI);
        Object obj52 = oy1WUj.ADIKda;
        i = oy1WUj.AAWjF6fH;
        int UI_i52 = 4;
        RHta768t rHta768t32 = RHta768t.f6rOkeW;
        int i62 = 0;
        ?? r52 = 0;
        if (i != 0) {
        }
        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj52;
        Object obj62 = yluyeVar2.ADIKda;
        obj62.getClass();
        Object obj72 = yluyeVar2.AAWjF6fH;
        obj72.getClass();
        List list22 = (List) obj72;
        i2 = ((BemFWjc) obj62).f6rOkeW;
        bW8tfPp bw8tfpp3 = ul9uLJUM;
        if (i2 == 0) {
        }
    }

    public static void ul9uLJUM(BemFWjc bemFWjc, List list) {
        bemFWjc.getClass();
        int i = bemFWjc.f6rOkeW;
        Skjdi skjdi = null;
        AW1fgN aW1fgN = whjgU;
        if (i == 0) {
            EffectDef_kpF3wsvz.udFZ2CUi(aW1fgN, null, null, new Billing_tJO1yKvz(list, null), 3);
            return;
        }
        int i2 = 1;
        if (i != 1) {
            if (i == 7) {
                EffectDef_kpF3wsvz.udFZ2CUi(aW1fgN, null, null, new dsWbGlE(2, skjdi, i2), 3);
            } else {
                yzolvGg.VqSO4Lt(new shvNfoec(i));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0091, code lost:
    
        if (r0 == r7) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(Skjdi skjdi) {
        NOxApf1t nOxApf1t;
        int i;
        Object obj;
        Object next;
        kNcgk kncgk;
        boolean Ads_z;
        List list;
        int i2;
        Iterator it;
        if (skjdi instanceof NOxApf1t) {
            nOxApf1t = (NOxApf1t) skjdi;
            int i3 = nOxApf1t.LyrUgTu;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nOxApf1t.LyrUgTu = i3 - Integer.MIN_VALUE;
                Object obj2 = nOxApf1t.ETXmI;
                i = nOxApf1t.LyrUgTu;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    Billing_rcvRrKq rcvrrkq = ezDzCv6;
                    if (rcvrrkq == null) {
                        return null;
                    }
                    nOxApf1t.QVd7WzeM = 0;
                    nOxApf1t.LyrUgTu = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(nOxApf1t));
                    fphcpxco.rj2oTU();
                    QnsCEK qnsCEK = new QnsCEK(fphcpxco);
                    if (Billing_rcvRrKq.UgSSdblux(new Billing_n5(rcvrrkq, qnsCEK), 30000L, new Ads_z71(rcvrrkq, 12, qnsCEK), rcvrrkq.HFMOOd6dn(), rcvrrkq.l844Z()) == null) {
                        BemFWjc AAWjF6fH2 = rcvrrkq.AAWjF6fH();
                        rcvrrkq.rj2oTU(25, 9, AAWjF6fH2);
                        rk rkVar = km.AAWjF6fH;
                        qnsCEK.f6rOkeW(AAWjF6fH2, mr.yzolvGg);
                    }
                    obj2 = fphcpxco.VqSO4Lt();
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i4 = nOxApf1t.QVd7WzeM;
                        it = nOxApf1t.AAWjF6fH;
                        list = nOxApf1t.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        i2 = i4;
                        while (it.hasNext()) {
                            PxXg4w pxXg4w = (PxXg4w) it.next();
                            pxXg4w.getClass();
                            nOxApf1t.ADIKda = list;
                            nOxApf1t.AAWjF6fH = it;
                            nOxApf1t.QVd7WzeM = i2;
                            nOxApf1t.LyrUgTu = 2;
                            if (f6rOkeW.whjgU(pxXg4w, nOxApf1t) == chvqd) {
                                return chvqd;
                            }
                        }
                        return Boolean.valueOf(!list.isEmpty());
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) obj2;
                obj = yluyeVar.ADIKda;
                obj.getClass();
                Object obj3 = yluyeVar.AAWjF6fH;
                obj3.getClass();
                List list2 = (List) obj3;
                if (((BemFWjc) obj).f6rOkeW == 0) {
                    bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                    nz7Qygf.whjgU();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list2) {
                    if (((PxXg4w) obj4).f6rOkeW().contains("keyflow_pro")) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj5 = arrayList.get(i5);
                    i5++;
                    PxXg4w pxXg4w2 = (PxXg4w) obj5;
                    pxXg4w2.getClass();
                    if (pxXg4w2.whjgU() == 1) {
                        xTCUf4aI xtcuf4ai = v4DeuRv.f6rOkeW;
                        String str = pxXg4w2.f6rOkeW;
                        str.getClass();
                        String str2 = pxXg4w2.whjgU;
                        str2.getClass();
                        if (v4DeuRv.f6rOkeW(str, str2)) {
                            arrayList2.add(obj5);
                        }
                    }
                }
                bW8tfPp bw8tfpp2 = nz7Qygf.f6rOkeW;
                nz7Qygf.ul9uLJUM(ezDzCv6(arrayList2));
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        long optLong = ((PxXg4w) next).ezDzCv6.optLong("purchaseTime");
                        do {
                            Object next2 = it2.next();
                            long optLong2 = ((PxXg4w) next2).ezDzCv6.optLong("purchaseTime");
                            if (optLong < optLong2) {
                                next = next2;
                                optLong = optLong2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                PxXg4w pxXg4w3 = (PxXg4w) next;
                if (pxXg4w3 != null) {
                    JSONObject jSONObject = pxXg4w3.ezDzCv6;
                    String optString = jSONObject.optString("orderId");
                    if (TextUtils.isEmpty(optString)) {
                        optString = null;
                    }
                    kncgk = new kNcgk(jSONObject.optLong("purchaseTime"), optString, jSONObject.optBoolean("autoRenewing"));
                } else {
                    kncgk = null;
                }
                QVd7WzeM.ADIKda(kncgk);
                if (arrayList2.isEmpty() && !arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj6 = arrayList.get(i6);
                        i6++;
                        if (((PxXg4w) obj6).whjgU() == 2) {
                            Ads_z = true;
                            break;
                        }
                    }
                }
                Ads_z = false;
                Boolean valueOf = Boolean.valueOf(Ads_z);
                bW8tfPp bw8tfpp3 = ADIKda;
                bw8tfpp3.getClass();
                bw8tfpp3.AAWjF6fH(null, valueOf);
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayList2.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj7 = arrayList2.get(i7);
                    i7++;
                    if (!((PxXg4w) obj7).ezDzCv6.optBoolean("acknowledged", true)) {
                        arrayList3.add(obj7);
                    }
                }
                list = arrayList2;
                i2 = 0;
                it = arrayList3.iterator();
                while (it.hasNext()) {
                }
                return Boolean.valueOf(!list.isEmpty());
            }
        }
        nOxApf1t = new NOxApf1t(this, skjdi);
        Object obj22 = nOxApf1t.ETXmI;
        i = nOxApf1t.LyrUgTu;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj22;
        obj = yluyeVar2.ADIKda;
        obj.getClass();
        Object obj32 = yluyeVar2.AAWjF6fH;
        obj32.getClass();
        List list22 = (List) obj32;
        if (((BemFWjc) obj).f6rOkeW == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(PxXg4w pxXg4w, ZoQjxgQI zoQjxgQI) {
        OoQwav ooQwav;
        int i;
        if (zoQjxgQI instanceof OoQwav) {
            ooQwav = (OoQwav) zoQjxgQI;
            int i2 = ooQwav.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ooQwav.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = ooQwav.ADIKda;
                i = ooQwav.QVd7WzeM;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Billing_rcvRrKq rcvrrkq = ezDzCv6;
                    if (rcvrrkq == null) {
                        return rHta768t;
                    }
                    JSONObject jSONObject = pxXg4w.ezDzCv6;
                    String optString = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
                    if (optString == null) {
                        Analytics_hLre3N.wZgCypW("Purchase token must be set");
                        return null;
                    }
                    z81 z81Var = new z81(3);
                    z81Var.whjgU = optString;
                    ooQwav.QVd7WzeM = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(ooQwav));
                    fphcpxco.rj2oTU();
                    rcvrrkq.f6rOkeW(z81Var, new UI_UCRH6ME(4, fphcpxco));
                    obj = fphcpxco.VqSO4Lt();
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                obj.getClass();
                return rHta768t;
            }
        }
        ooQwav = new OoQwav(this, zoQjxgQI);
        Object obj2 = ooQwav.ADIKda;
        i = ooQwav.QVd7WzeM;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        if (i != 0) {
        }
        obj2.getClass();
        return rHta768t2;
    }
}
