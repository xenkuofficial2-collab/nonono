package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class d7igh {
    public final HashMap HFMOOd6dn;
    public final LinkedHashMap UgSSdblux;
    public final HashMap ezDzCv6;
    public final ArrayList f6rOkeW;
    public final LinkedHashMap l844Z;
    public final LinkedHashMap ul9uLJUM;
    public final HashMap whjgU;
    public static final DataModel_eQlr9C pCMOplmOO = new DataModel_eQlr9C("(hips?|pelvis)\\d*");
    public static final DataModel_eQlr9C ADIKda = new DataModel_eQlr9C("head\\d*");
    public static final DataModel_eQlr9C AAWjF6fH = new DataModel_eQlr9C("(hand|wrist)\\d*");
    public static final DataModel_eQlr9C QVd7WzeM = new DataModel_eQlr9C("(foot|ankle)\\d*");
    public static final DataModel_eQlr9C ETXmI = new DataModel_eQlr9C("spine0*");
    public static final DataModel_eQlr9C yzolvGg = new DataModel_eQlr9C("spine\\d+");
    public static final DataModel_eQlr9C LyrUgTu = new DataModel_eQlr9C("neck");
    public static final DataModel_eQlr9C wZgCypW = new DataModel_eQlr9C("forearm|lowerarm|lowarm|elbow");
    public static final DataModel_eQlr9C K9OlLG = new DataModel_eQlr9C("upperarm|uparm|^arm\\d*$");
    public static final DataModel_eQlr9C VqSO4Lt = new DataModel_eQlr9C("shoulder|clavicle|collar");
    public static final DataModel_eQlr9C qLct9R1Ik = new DataModel_eQlr9C("calf|shin|lowerleg|lowleg|knee|^leg\\d*$");
    public static final DataModel_eQlr9C rj2oTU = new DataModel_eQlr9C("thigh|upleg|upperleg");
    public static final DataModel_eQlr9C rGxYDgGQl = new DataModel_eQlr9C("toe|ball");
    public static final DataModel_eQlr9C O6GpiiET = new DataModel_eQlr9C("^finger(\\d)");
    public static final DataModel_eQlr9C v1apS = new DataModel_eQlr9C("finger|digit|palm|metacarpal|knuckle");
    public static final DataModel_eQlr9C LjzdkTaiR = new DataModel_eQlr9C("twist|roll|helper|corrective|ctrl|pole|target|socket|tweak|share|adjust");
    public static final DataModel_eQlr9C kYyJL6z = new DataModel_eQlr9C("(^|[^a-Ads_z])ik([^a-Ads_z]|$)|ik$|^ik");

    public d7igh(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Ary37) it.next()).f6rOkeW);
        }
        this.f6rOkeW = arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            Ary37 ary37 = (Ary37) obj;
            if (!hashMap.containsKey(ary37.f6rOkeW)) {
                hashMap.put(ary37.f6rOkeW, Integer.valueOf(i2));
            }
            i2 = i3;
        }
        this.whjgU = hashMap;
        HashMap hashMap2 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Ary37 ary372 = (Ary37) it2.next();
            String str = ary372.f6rOkeW;
            String str2 = ary372.ezDzCv6;
            if (str2 == null || !this.whjgU.containsKey(str2) || str2.equals(ary372.f6rOkeW)) {
                str2 = null;
            }
            hashMap2.put(str, str2);
        }
        this.ezDzCv6 = hashMap2;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Ary37 ary373 = (Ary37) it3.next();
            String str3 = ary373.f6rOkeW;
            Set set = TlNu9WR.l844Z;
            DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
            linkedHashMap.put(str3, Timeline_lw0.EdgpIq(NVHKIx9A.ezDzCv6(ary373.whjgU)));
        }
        this.ul9uLJUM = linkedHashMap;
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2 >= 16 ? ABtCvv2 : 16);
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            Ary37 ary374 = (Ary37) it4.next();
            String str4 = ary374.f6rOkeW;
            DataModel_eQlr9C eqlr9c2 = NVHKIx9A.f6rOkeW;
            linkedHashMap2.put(str4, NVHKIx9A.whjgU(ary374.whjgU));
        }
        this.l844Z = linkedHashMap2;
        ArrayList arrayList2 = this.f6rOkeW;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            if (this.ezDzCv6.get((String) obj2) != null) {
                arrayList3.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj3 = arrayList3.get(i);
            i++;
            Object EdgpIq = P70L5.EdgpIq((String) obj3, this.ezDzCv6);
            EdgpIq.getClass();
            String str5 = (String) EdgpIq;
            Object obj4 = linkedHashMap3.get(str5);
            if (obj4 == null) {
                obj4 = lwH0w.rj2oTU(str5, linkedHashMap3);
            }
            ((List) obj4).add(obj3);
        }
        this.UgSSdblux = linkedHashMap3;
        this.HFMOOd6dn = new HashMap();
    }

    public static final boolean ETXmI(d7igh d7ighVar, ArrayList arrayList, int i, DataModel_eQlr9C eqlr9c) {
        return eqlr9c.f6rOkeW(d7ighVar.l844Z((String) arrayList.get(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v32 */
    public static final QYVbb LyrUgTu(d7igh d7ighVar, String str, String str2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        LinkedHashMap linkedHashMap;
        String next;
        Object next2;
        List ezDzCv6 = d7ighVar.ezDzCv6(str3, str);
        LinkedHashMap linkedHashMap2 = d7ighVar.UgSSdblux;
        HashMap hashMap = d7ighVar.whjgU;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (ezDzCv6 == null) {
            ezDzCv6 = isrlw8zyg;
        }
        List ezDzCv62 = d7ighVar.ezDzCv6(str4, str2);
        if (ezDzCv62 == null) {
            ezDzCv62 = isrlw8zyg;
        }
        DataModel_ghIqyIBc QVd7WzeM2 = d7ighVar.QVd7WzeM(ezDzCv6, wZgCypW, K9OlLG, VqSO4Lt);
        String str10 = (String) QVd7WzeM2.ADIKda;
        String str11 = (String) QVd7WzeM2.AAWjF6fH;
        String str12 = (String) QVd7WzeM2.QVd7WzeM;
        DataModel_ghIqyIBc QVd7WzeM3 = d7ighVar.QVd7WzeM(ezDzCv62, qLct9R1Ik, rj2oTU, null);
        String str13 = (String) QVd7WzeM3.ADIKda;
        String str14 = (String) QVd7WzeM3.AAWjF6fH;
        List list = (List) linkedHashMap2.get(str4);
        if (list == null) {
            list = isrlw8zyg;
        }
        int i = 0;
        while (true) {
            if (i >= 3) {
                str5 = str12;
                str6 = str10;
                str7 = str11;
                str8 = str14;
                str9 = null;
                break;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str15 = str12;
                String str16 = str10;
                String str17 = (String) obj;
                String str18 = str11;
                String str19 = str14;
                if (rGxYDgGQl.f6rOkeW(d7ighVar.l844Z(str17)) && !d7ighVar.wZgCypW(str17)) {
                    arrayList.add(obj);
                }
                str12 = str15;
                str10 = str16;
                str11 = str18;
                str14 = str19;
            }
            str5 = str12;
            str6 = str10;
            str7 = str11;
            str8 = str14;
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    int intValue = ((Number) P70L5.EdgpIq((String) next2, hashMap)).intValue();
                    do {
                        Object next3 = it.next();
                        int intValue2 = ((Number) P70L5.EdgpIq((String) next3, hashMap)).intValue();
                        if (intValue > intValue2) {
                            next2 = next3;
                            intValue = intValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next2 = null;
            }
            str9 = (String) next2;
            if (str9 != null) {
                break;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                List list2 = (List) linkedHashMap2.get((String) it2.next());
                if (list2 == null) {
                    list2 = isrlw8zyg;
                }
                kD6XDyk.rinpGNjq6(list2, arrayList2);
            }
            i++;
            list = arrayList2;
            str12 = str5;
            str10 = str6;
            str11 = str7;
            str14 = str8;
        }
        kD6XDyk.rinpGNjq6(ezDzCv6, linkedHashSet);
        linkedHashSet.add(str3);
        kD6XDyk.rinpGNjq6(ezDzCv62, linkedHashSet);
        linkedHashSet.add(str4);
        if (str9 != null) {
            List ezDzCv63 = d7ighVar.ezDzCv6(str9, str4);
            if (ezDzCv63 == null) {
                ezDzCv63 = isrlw8zyg;
            }
            kD6XDyk.rinpGNjq6(ezDzCv63, linkedHashSet);
            linkedHashSet.add(str9);
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList UgSSdblux = d7ighVar.UgSSdblux(str3);
        int size = UgSSdblux.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = UgSSdblux.get(i2);
            i2++;
            String str20 = (String) obj2;
            if (d7ighVar.pCMOplmOO(str20)) {
                List ezDzCv64 = d7ighVar.ezDzCv6(str20, str3);
                if (ezDzCv64 == null) {
                    ezDzCv64 = isrlw8zyg;
                }
                kD6XDyk.rinpGNjq6(ezDzCv64, linkedHashSet3);
                linkedHashSet3.add(str20);
            }
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(linkedHashSet3, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
        for (Object obj3 : linkedHashSet3) {
            linkedHashMap3.put(obj3, d7ighVar.HFMOOd6dn((String) obj3));
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        OymPr oymPr = nzLX2USK.wZgCypW;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (bkdhlj.hasNext()) {
            nzLX2USK nzlx2usk = (nzLX2USK) bkdhlj.next();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : linkedHashSet3) {
                String str21 = (String) obj4;
                if (linkedHashMap3.get(str21) == nzlx2usk) {
                    String str22 = (String) d7ighVar.ezDzCv6.get(str21);
                    if ((str22 != null ? (nzLX2USK) linkedHashMap3.get(str22) : null) != nzlx2usk) {
                        arrayList3.add(obj4);
                    }
                }
            }
            String str23 = (String) BVWVeKmIb.s58UT5AXy(arrayList3, Timeline_vOY1MgJ.ETXmI(new mqfxZFY(d7ighVar, 0), new mqfxZFY(d7ighVar, 1)));
            if (str23 != null) {
                ArrayList nxY6Wnl = oq9Xze3p.nxY6Wnl(str23);
                while (true) {
                    if (nxY6Wnl.size() > d7ighVar.f6rOkeW.size()) {
                        linkedHashMap = linkedHashMap3;
                        break;
                    }
                    List list3 = (List) linkedHashMap2.get(str23);
                    if (list3 == null) {
                        list3 = isrlw8zyg;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : list3) {
                        if (linkedHashMap3.get((String) obj5) == nzlx2usk) {
                            arrayList4.add(obj5);
                        }
                    }
                    Iterator it3 = arrayList4.iterator();
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (it3.hasNext()) {
                            int intValue3 = ((Number) P70L5.EdgpIq((String) next, hashMap)).intValue();
                            boolean Ads_z = next;
                            while (true) {
                                Object next4 = it3.next();
                                linkedHashMap = linkedHashMap3;
                                int intValue4 = ((Number) P70L5.EdgpIq((String) next4, hashMap)).intValue();
                                next = Ads_z;
                                if (intValue3 > intValue4) {
                                    intValue3 = intValue4;
                                    next = next4;
                                }
                                if (!it3.hasNext()) {
                                    break;
                                }
                                linkedHashMap3 = linkedHashMap;
                                Ads_z = next;
                            }
                        } else {
                            linkedHashMap = linkedHashMap3;
                        }
                    } else {
                        linkedHashMap = linkedHashMap3;
                        next = 0;
                    }
                    str23 = next;
                    if (str23 == null) {
                        break;
                    }
                    nxY6Wnl.add(str23);
                    linkedHashMap3 = linkedHashMap;
                }
                ArrayList arrayList5 = new ArrayList();
                int size2 = nxY6Wnl.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj6 = nxY6Wnl.get(i3);
                    i3++;
                    DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    String str24 = (String) P70L5.EdgpIq((String) obj6, d7ighVar.l844Z);
                    str24.getClass();
                    if (!NVHKIx9A.ul9uLJUM.f6rOkeW(str24)) {
                        arrayList5.add(obj6);
                    }
                    linkedHashMap2 = linkedHashMap5;
                }
                LinkedHashMap linkedHashMap6 = linkedHashMap2;
                if (arrayList5.isEmpty()) {
                    arrayList5 = null;
                }
                if (arrayList5 != null) {
                    linkedHashMap4.put(nzlx2usk, arrayList5);
                }
                linkedHashMap3 = linkedHashMap;
                linkedHashMap2 = linkedHashMap6;
            }
        }
        kD6XDyk.rinpGNjq6(linkedHashSet3, linkedHashSet2);
        return new QYVbb(str5, str7, str6, str3, str8, str13, str4, str9, linkedHashMap4);
    }

    public final String AAWjF6fH(List list) {
        Object obj;
        List<String> ICM9sxe = BVWVeKmIb.ICM9sxe(list, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ICM9sxe, 10));
        for (String str : ICM9sxe) {
            arrayList.add(BVWVeKmIb.i7GiwZz(BVWVeKmIb.Iae6nVod2(f6rOkeW(str), str)));
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(f6rOkeW((String) list.get(0)), Timeline_xc1.LjzdkTaiR(list.get(0)));
        int size = UwABhz.size();
        int i = 0;
        loop1: while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = UwABhz.get(i);
            i++;
            String str2 = (String) obj;
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (!((HashSet) obj2).contains(str2)) {
                        break;
                    }
                }
                break loop1;
            }
            break;
        }
        return (String) obj;
    }

    public final boolean ADIKda(String str, String str2) {
        return f6rOkeW(str2).contains(str);
    }

    public final nzLX2USK HFMOOd6dn(String str) {
        TlNu9WR tlNu9WR = (TlNu9WR) P70L5.EdgpIq(str, this.ul9uLJUM);
        boolean Ads_z = tlNu9WR.ezDzCv6;
        String str2 = tlNu9WR.whjgU;
        if (Ads_z) {
            DataModel_eQlr9C eqlr9c = O6GpiiET;
            eqlr9c.getClass();
            str2.getClass();
            Matcher matcher = eqlr9c.ADIKda.matcher(str2);
            matcher.getClass();
            R9L5E r9l5e = !matcher.find(0) ? null : new R9L5E(matcher, str2);
            if (r9l5e != null) {
                return (nzLX2USK) BVWVeKmIb.rhcemTaC(nzLX2USK.wZgCypW, Integer.parseInt((String) ((lfRFENUDn) r9l5e.f6rOkeW()).get(1)));
            }
        }
        if (FrFCZD.UhKhm3qDn(str2, "thumb", false)) {
            return nzLX2USK.ADIKda;
        }
        if (FrFCZD.UhKhm3qDn(str2, "index", false)) {
            return nzLX2USK.AAWjF6fH;
        }
        if (FrFCZD.UhKhm3qDn(str2, "middle", false)) {
            return nzLX2USK.QVd7WzeM;
        }
        if (FrFCZD.UhKhm3qDn(str2, "ring", false)) {
            return nzLX2USK.ETXmI;
        }
        if (FrFCZD.UhKhm3qDn(str2, "pinky", false) || FrFCZD.UhKhm3qDn(str2, "pinkie", false) || FrFCZD.UhKhm3qDn(str2, "little", false)) {
            return nzLX2USK.yzolvGg;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4 A[EDGE_INSN: B:69:0x00e4->B:70:0x00e4 BREAK  A[LOOP:4: B:53:0x00c6->B:65:0x00c6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012f A[EDGE_INSN: B:89:0x012f->B:90:0x012f BREAK  A[LOOP:5: B:76:0x0113->B:86:0x0113], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_ghIqyIBc QVd7WzeM(List list, DataModel_eQlr9C eqlr9c, DataModel_eQlr9C eqlr9c2, DataModel_eQlr9C eqlr9c3) {
        Object obj;
        int size;
        Iterator it;
        vga4y9f vga4y9fVar;
        Integer num;
        int intValue;
        Iterator it2;
        vga4y9f vga4y9fVar2;
        Integer num2;
        Object obj2;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (!wZgCypW((String) obj3)) {
                arrayList.add(obj3);
            }
        }
        Iterator it3 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
        while (true) {
            vga4y9f vga4y9fVar3 = (vga4y9f) it3;
            if (!vga4y9fVar3.QVd7WzeM) {
                obj = null;
                break;
            }
            obj = vga4y9fVar3.next();
            if (ETXmI(this, arrayList, ((Number) obj).intValue(), eqlr9c2)) {
                break;
            }
        }
        Integer num3 = (Integer) obj;
        int intValue2 = num3 != null ? num3.intValue() : arrayList.size();
        Iterator it4 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
        Object obj4 = null;
        while (true) {
            vga4y9f vga4y9fVar4 = (vga4y9f) it4;
            if (!vga4y9fVar4.QVd7WzeM) {
                break;
            }
            Object next = vga4y9fVar4.next();
            int intValue3 = ((Number) next).intValue();
            if (intValue3 < intValue2 && ETXmI(this, arrayList, intValue3, eqlr9c)) {
                obj4 = next;
            }
        }
        Integer num4 = (Integer) obj4;
        int i = -1;
        int intValue4 = num4 != null ? num4.intValue() : (intValue2 <= 0 || arrayList.isEmpty()) ? -1 : 0;
        if (eqlr9c3 != null) {
            Iterator it5 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
            while (true) {
                vga4y9f vga4y9fVar5 = (vga4y9f) it5;
                if (!vga4y9fVar5.QVd7WzeM) {
                    obj2 = null;
                    break;
                }
                obj2 = vga4y9fVar5.next();
                int intValue5 = ((Number) obj2).intValue();
                if (intValue5 > intValue4 && ETXmI(this, arrayList, intValue5, eqlr9c3)) {
                    break;
                }
            }
            Integer num5 = (Integer) obj2;
            if (num5 != null) {
                size = num5.intValue();
                it = oq9Xze3p.udFZ2CUi(arrayList).iterator();
                Object obj5 = null;
                while (true) {
                    vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        break;
                    }
                    Object next2 = vga4y9fVar.next();
                    int intValue6 = ((Number) next2).intValue();
                    if (intValue6 > intValue4 && intValue6 < size && ETXmI(this, arrayList, intValue6, eqlr9c2)) {
                        obj5 = next2;
                    }
                }
                num = (Integer) obj5;
                if (num == null) {
                    intValue = num.intValue();
                } else {
                    int i2 = intValue4 + 1;
                    Integer valueOf = Integer.valueOf(i2);
                    if (i2 >= size || i2 >= arrayList.size()) {
                        valueOf = null;
                    }
                    intValue = valueOf != null ? valueOf.intValue() : -1;
                }
                if (eqlr9c3 != null && intValue >= 0) {
                    it2 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
                    Object obj6 = null;
                    while (true) {
                        vga4y9fVar2 = (vga4y9f) it2;
                        if (vga4y9fVar2.QVd7WzeM) {
                            break;
                        }
                        Object next3 = vga4y9fVar2.next();
                        int intValue7 = ((Number) next3).intValue();
                        if (intValue7 > intValue && ETXmI(this, arrayList, intValue7, eqlr9c3)) {
                            obj6 = next3;
                        }
                    }
                    num2 = (Integer) obj6;
                    if (num2 == null) {
                        i = num2.intValue();
                    } else {
                        int i3 = intValue + 1;
                        Integer valueOf2 = Integer.valueOf(i3);
                        if (i3 >= arrayList.size()) {
                            valueOf2 = null;
                        }
                        if (valueOf2 != null) {
                            i = valueOf2.intValue();
                        }
                    }
                }
                return new DataModel_ghIqyIBc(intValue4 < 0 ? (String) arrayList.get(intValue4) : null, intValue < 0 ? (String) arrayList.get(intValue) : null, i >= 0 ? (String) arrayList.get(i) : null);
            }
        }
        size = arrayList.size();
        it = oq9Xze3p.udFZ2CUi(arrayList).iterator();
        Object obj52 = null;
        while (true) {
            vga4y9fVar = (vga4y9f) it;
            if (vga4y9fVar.QVd7WzeM) {
            }
        }
        num = (Integer) obj52;
        if (num == null) {
        }
        if (eqlr9c3 != null) {
            it2 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
            Object obj62 = null;
            while (true) {
                vga4y9fVar2 = (vga4y9f) it2;
                if (vga4y9fVar2.QVd7WzeM) {
                }
            }
            num2 = (Integer) obj62;
            if (num2 == null) {
            }
        }
        return new DataModel_ghIqyIBc(intValue4 < 0 ? (String) arrayList.get(intValue4) : null, intValue < 0 ? (String) arrayList.get(intValue) : null, i >= 0 ? (String) arrayList.get(i) : null);
    }

    public final ArrayList UgSSdblux(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.UgSSdblux;
        List list = (List) linkedHashMap.get(str);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (list == null) {
            list = isrlw8zyg;
        }
        JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7(list);
        while (!jAvXTOIr7.isEmpty() && arrayList.size() <= this.f6rOkeW.size()) {
            String str2 = (String) jAvXTOIr7.removeFirst();
            arrayList.add(str2);
            List list2 = (List) linkedHashMap.get(str2);
            if (list2 == null) {
                list2 = isrlw8zyg;
            }
            jAvXTOIr7.addAll(list2);
        }
        return arrayList;
    }

    public final List ezDzCv6(String str, String str2) {
        List f6rOkeW = f6rOkeW(str);
        int indexOf = f6rOkeW.indexOf(str2);
        if (indexOf < 0) {
            return null;
        }
        return f6rOkeW.subList(0, indexOf);
    }

    public final List f6rOkeW(String str) {
        HashMap hashMap = this.HFMOOd6dn;
        Object obj = hashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap2 = this.ezDzCv6;
            for (String str2 = (String) hashMap2.get(str); str2 != null && arrayList.size() <= this.f6rOkeW.size(); str2 = (String) hashMap2.get(str2)) {
                arrayList.add(str2);
            }
            hashMap.put(str, arrayList);
            obj2 = arrayList;
        }
        return (List) obj2;
    }

    public final String l844Z(String str) {
        return ((TlNu9WR) P70L5.EdgpIq(str, this.ul9uLJUM)).whjgU;
    }

    public final boolean pCMOplmOO(String str) {
        DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
        String str2 = (String) P70L5.EdgpIq(str, this.l844Z);
        str2.getClass();
        if (NVHKIx9A.l844Z.f6rOkeW(str2)) {
            return false;
        }
        return HFMOOd6dn(str) != null || v1apS.f6rOkeW(l844Z(str));
    }

    public final ArrayList ul9uLJUM(DataModel_eQlr9C eqlr9c, Character ch) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f6rOkeW;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (EffectDef_kpF3wsvz.efpUr(((TlNu9WR) P70L5.EdgpIq(str, this.ul9uLJUM)).f6rOkeW, ch) && eqlr9c.ul9uLJUM(l844Z(str))) {
                DataModel_eQlr9C eqlr9c2 = NVHKIx9A.f6rOkeW;
                String str2 = (String) P70L5.EdgpIq(str, this.l844Z);
                str2.getClass();
                if (!NVHKIx9A.l844Z.f6rOkeW(str2)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final boolean wZgCypW(String str) {
        LinkedHashMap linkedHashMap = this.l844Z;
        String str2 = (String) P70L5.EdgpIq(str, linkedHashMap);
        if (LjzdkTaiR.f6rOkeW(l844Z(str)) || kYyJL6z.f6rOkeW(str2) || NVHKIx9A.l844Z.f6rOkeW(str2)) {
            return true;
        }
        String str3 = (String) P70L5.EdgpIq(str, linkedHashMap);
        str3.getClass();
        return NVHKIx9A.ul9uLJUM.f6rOkeW(str3);
    }

    public final String whjgU(ArrayList arrayList, dLG4I dlg4i) {
        return (String) BVWVeKmIb.s58UT5AXy(arrayList, Timeline_vOY1MgJ.ETXmI(new iQi7puyI(dlg4i, 8), new mqfxZFY(this, 2), new mqfxZFY(this, 3)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d7, code lost:
    
        if (r2 == null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0191, code lost:
    
        if (r15 == null) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final X6fMYNBX yzolvGg() {
        String whjgU;
        String whjgU2;
        String AAWjF6fH2;
        int i;
        DataModel_eQlr9C eqlr9c;
        Object obj;
        String str;
        DataModel_eQlr9C eqlr9c2 = AAWjF6fH;
        String whjgU3 = whjgU(ul9uLJUM(eqlr9c2, 'l'), new mqfxZFY(this, 4));
        if (whjgU3 != null && (whjgU = whjgU(ul9uLJUM(eqlr9c2, 'r'), new mqfxZFY(this, 5))) != null) {
            DataModel_eQlr9C eqlr9c3 = QVd7WzeM;
            String whjgU4 = whjgU(ul9uLJUM(eqlr9c3, 'l'), new mqfxZFY(this, 6));
            if (whjgU4 != null && (whjgU2 = whjgU(ul9uLJUM(eqlr9c3, 'r'), new mqfxZFY(this, 7))) != null && (AAWjF6fH2 = AAWjF6fH(oq9Xze3p.w1oFEcp8(whjgU3, whjgU))) != null) {
                String whjgU5 = whjgU(ul9uLJUM(ADIKda, null), new Graphics_LOUczobE(this, 24, AAWjF6fH2));
                LinkedHashMap linkedHashMap = this.ul9uLJUM;
                if (whjgU5 == null) {
                    ArrayList UgSSdblux = UgSSdblux(AAWjF6fH2);
                    ArrayList arrayList = new ArrayList();
                    int size = UgSSdblux.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = UgSSdblux.get(i2);
                        i2++;
                        String str2 = (String) obj2;
                        if (((TlNu9WR) P70L5.EdgpIq(str2, linkedHashMap)).f6rOkeW == null && yzolvGg.ul9uLJUM(l844Z(str2))) {
                            arrayList.add(obj2);
                        }
                    }
                    i = 0;
                    whjgU5 = (String) BVWVeKmIb.vw9q9qHLp(arrayList, Timeline_vOY1MgJ.ETXmI(new mqfxZFY(this, 8), new mqfxZFY(this, 9)));
                } else {
                    i = 0;
                }
                String str3 = whjgU5;
                String AAWjF6fH3 = AAWjF6fH(oq9Xze3p.w1oFEcp8(str3, whjgU3, whjgU, whjgU4, whjgU2));
                if (AAWjF6fH3 != null) {
                    ArrayList UwABhz = BVWVeKmIb.UwABhz(f6rOkeW(AAWjF6fH3), Timeline_xc1.LjzdkTaiR(AAWjF6fH3));
                    int size2 = UwABhz.size();
                    int i3 = i;
                    while (true) {
                        eqlr9c = pCMOplmOO;
                        if (i3 >= size2) {
                            obj = null;
                            break;
                        }
                        obj = UwABhz.get(i3);
                        i3++;
                        String str4 = (String) obj;
                        if (((TlNu9WR) P70L5.EdgpIq(str4, linkedHashMap)).f6rOkeW == null && eqlr9c.ul9uLJUM(l844Z(str4))) {
                            break;
                        }
                    }
                    String str5 = (String) obj;
                    if (str5 == null) {
                        int size3 = UwABhz.size();
                        int i4 = i;
                        while (true) {
                            if (i4 >= size3) {
                                str = 0;
                                break;
                            }
                            str = UwABhz.get(i4);
                            i4++;
                            String str6 = (String) str;
                            if (((TlNu9WR) P70L5.EdgpIq(str6, linkedHashMap)).f6rOkeW == null && ETXmI.ul9uLJUM(l844Z(str6))) {
                                break;
                            }
                        }
                        str5 = str;
                        if (str5 == null) {
                            ArrayList ul9uLJUM = ul9uLJUM(eqlr9c, null);
                            ArrayList arrayList2 = new ArrayList();
                            int size4 = ul9uLJUM.size();
                            int i5 = i;
                            while (i5 < size4) {
                                Object obj3 = ul9uLJUM.get(i5);
                                i5++;
                                String str7 = (String) obj3;
                                if (ADIKda(str7, whjgU4) && ADIKda(str7, whjgU2)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            str5 = whjgU(arrayList2, new zwEsaTUr(2));
                        }
                    }
                    if (str5.equals(AAWjF6fH3) || ADIKda(str5, AAWjF6fH3)) {
                        AAWjF6fH3 = str5;
                    }
                    List ezDzCv6 = ezDzCv6(str3, AAWjF6fH3);
                    if (ezDzCv6 != null) {
                        List xBmcM = BVWVeKmIb.xBmcM(ezDzCv6);
                        boolean contains = xBmcM.contains(AAWjF6fH2);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : xBmcM) {
                            String str8 = (String) obj4;
                            if (!ADIKda(str8, whjgU3) && !ADIKda(str8, whjgU) && (contains || LyrUgTu.f6rOkeW(l844Z(str8)))) {
                                arrayList3.add(obj4);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj5 : xBmcM) {
                            if (!arrayList3.contains((String) obj5)) {
                                arrayList4.add(obj5);
                            }
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.add(str5);
                        kD6XDyk.rinpGNjq6(f6rOkeW(str5), linkedHashSet);
                        linkedHashSet.add(AAWjF6fH3);
                        kD6XDyk.rinpGNjq6(xBmcM, linkedHashSet);
                        linkedHashSet.add(str3);
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        return new X6fMYNBX(str5, arrayList4, arrayList3, str3, LyrUgTu(this, AAWjF6fH2, AAWjF6fH3, linkedHashSet, linkedHashSet2, whjgU3, whjgU4), LyrUgTu(this, AAWjF6fH2, AAWjF6fH3, linkedHashSet, linkedHashSet2, whjgU, whjgU2), linkedHashSet, MediaCodec_L8WylxF6.HFMOOd6dn(linkedHashSet2, linkedHashSet));
                    }
                    return null;
                }
            }
        }
        return null;
    }
}
