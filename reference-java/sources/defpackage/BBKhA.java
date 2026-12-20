package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BBKhA {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y, PiPCnBQ.POSITION_Z, PiPCnBQ.SCALE_X, PiPCnBQ.SCALE_Y, PiPCnBQ.ROTATION, PiPCnBQ.ROTATION_X, PiPCnBQ.ROTATION_Y);

    public static Timeline_CIEeezFy ezDzCv6(List list) {
        Iterator it;
        DataModel_yluye yluyeVar;
        Iterator it2;
        DataModel_yluye yluyeVar2;
        Iterator it3;
        DataModel_yluye yluyeVar3;
        Iterator it4;
        DataModel_yluye yluyeVar4;
        Iterator it5;
        DataModel_yluye yluyeVar5;
        HashMap hashMap;
        DataModel_yluye yluyeVar6;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            Timeline_vJWZdu vjwzdu = (Timeline_vJWZdu) it6.next();
            Map map = vjwzdu.ezDzCv6;
            wrznDVW wrzndvw = vjwzdu.f6rOkeW;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                Object obj = hashMap2.get(str);
                if (obj == null) {
                    obj = new HashMap();
                    hashMap2.put(str, obj);
                }
                ((Map) obj).put(wrzndvw.f6rOkeW, list2);
            }
            for (Map.Entry entry2 : vjwzdu.ul9uLJUM.entrySet()) {
                String str2 = (String) entry2.getKey();
                z55NQeg z55nqeg = (z55NQeg) entry2.getValue();
                Object obj2 = hashMap3.get(str2);
                if (obj2 == null) {
                    obj2 = new HashMap();
                    hashMap3.put(str2, obj2);
                }
                ((Map) obj2).put(wrzndvw.f6rOkeW, z55nqeg);
            }
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            arrayList.add(((Timeline_vJWZdu) it7.next()).f6rOkeW);
        }
        Map l844Z = l844Z(list, PiPCnBQ.POSITION_X);
        Map l844Z2 = l844Z(list, PiPCnBQ.POSITION_Y);
        Map l844Z3 = l844Z(list, PiPCnBQ.POSITION_Z);
        Map l844Z4 = l844Z(list, PiPCnBQ.SCALE_X);
        Map l844Z5 = l844Z(list, PiPCnBQ.SCALE_Y);
        Map l844Z6 = l844Z(list, PiPCnBQ.ROTATION);
        Map l844Z7 = l844Z(list, PiPCnBQ.ROTATION_X);
        Map l844Z8 = l844Z(list, PiPCnBQ.ROTATION_Y);
        Map ul9uLJUM = ul9uLJUM(list, PiPCnBQ.ANCHOR_X);
        Map ul9uLJUM2 = ul9uLJUM(list, PiPCnBQ.ANCHOR_Y);
        Map ul9uLJUM3 = ul9uLJUM(list, PiPCnBQ.OPACITY);
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        Iterator it8 = list.iterator();
        while (it8.hasNext()) {
            Timeline_vJWZdu vjwzdu2 = (Timeline_vJWZdu) it8.next();
            linkedHashMap.put(vjwzdu2.f6rOkeW.f6rOkeW, Boolean.valueOf(vjwzdu2.UgSSdblux));
            hashMap2 = hashMap2;
        }
        HashMap hashMap4 = hashMap2;
        ArrayList arrayList2 = new ArrayList();
        Iterator it9 = list.iterator();
        while (it9.hasNext()) {
            Timeline_vJWZdu vjwzdu3 = (Timeline_vJWZdu) it9.next();
            Iterator it10 = it9;
            String str3 = vjwzdu3.HFMOOd6dn;
            if (str3 != null) {
                hashMap = hashMap3;
                yluyeVar6 = new DataModel_yluye(vjwzdu3.f6rOkeW.f6rOkeW, str3);
            } else {
                hashMap = hashMap3;
                yluyeVar6 = null;
            }
            if (yluyeVar6 != null) {
                arrayList2.add(yluyeVar6);
            }
            it9 = it10;
            hashMap3 = hashMap;
        }
        HashMap hashMap5 = hashMap3;
        Map M2b6zB = P70L5.M2b6zB(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it11 = list.iterator();
        while (it11.hasNext()) {
            Timeline_vJWZdu vjwzdu4 = (Timeline_vJWZdu) it11.next();
            Map map2 = M2b6zB;
            Float f = vjwzdu4.pCMOplmOO;
            if (f != null) {
                it5 = it11;
                yluyeVar5 = new DataModel_yluye(vjwzdu4.f6rOkeW.f6rOkeW, Float.valueOf(f.floatValue()));
            } else {
                it5 = it11;
                yluyeVar5 = null;
            }
            if (yluyeVar5 != null) {
                arrayList3.add(yluyeVar5);
            }
            M2b6zB = map2;
            it11 = it5;
        }
        Map map3 = M2b6zB;
        Map M2b6zB2 = P70L5.M2b6zB(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it12 = list.iterator();
        while (it12.hasNext()) {
            Timeline_vJWZdu vjwzdu5 = (Timeline_vJWZdu) it12.next();
            Map map4 = M2b6zB2;
            Float f2 = vjwzdu5.ADIKda;
            if (f2 != null) {
                it4 = it12;
                yluyeVar4 = new DataModel_yluye(vjwzdu5.f6rOkeW.f6rOkeW, Float.valueOf(f2.floatValue()));
            } else {
                it4 = it12;
                yluyeVar4 = null;
            }
            if (yluyeVar4 != null) {
                arrayList4.add(yluyeVar4);
            }
            M2b6zB2 = map4;
            it12 = it4;
        }
        Map map5 = M2b6zB2;
        Map M2b6zB3 = P70L5.M2b6zB(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        Iterator it13 = list.iterator();
        while (it13.hasNext()) {
            Timeline_vJWZdu vjwzdu6 = (Timeline_vJWZdu) it13.next();
            Map map6 = M2b6zB3;
            String str4 = vjwzdu6.AAWjF6fH;
            if (str4 != null) {
                it3 = it13;
                yluyeVar3 = new DataModel_yluye(vjwzdu6.f6rOkeW.f6rOkeW, str4);
            } else {
                it3 = it13;
                yluyeVar3 = null;
            }
            if (yluyeVar3 != null) {
                arrayList5.add(yluyeVar3);
            }
            M2b6zB3 = map6;
            it13 = it3;
        }
        Map map7 = M2b6zB3;
        Map M2b6zB4 = P70L5.M2b6zB(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        Iterator it14 = list.iterator();
        while (it14.hasNext()) {
            Timeline_vJWZdu vjwzdu7 = (Timeline_vJWZdu) it14.next();
            Map map8 = M2b6zB4;
            Boolean bool = vjwzdu7.QVd7WzeM;
            if (bool != null) {
                it2 = it14;
                yluyeVar2 = new DataModel_yluye(vjwzdu7.f6rOkeW.f6rOkeW, bool);
            } else {
                it2 = it14;
                yluyeVar2 = null;
            }
            if (yluyeVar2 != null) {
                arrayList6.add(yluyeVar2);
            }
            M2b6zB4 = map8;
            it14 = it2;
        }
        Map map9 = M2b6zB4;
        Map M2b6zB5 = P70L5.M2b6zB(arrayList6);
        ArrayList arrayList7 = new ArrayList();
        Iterator it15 = list.iterator();
        while (it15.hasNext()) {
            Timeline_vJWZdu vjwzdu8 = (Timeline_vJWZdu) it15.next();
            Map map10 = M2b6zB5;
            Float f3 = vjwzdu8.ETXmI;
            if (f3 != null) {
                it = it15;
                yluyeVar = new DataModel_yluye(vjwzdu8.f6rOkeW.f6rOkeW, Float.valueOf(f3.floatValue()));
            } else {
                it = it15;
                yluyeVar = null;
            }
            if (yluyeVar != null) {
                arrayList7.add(yluyeVar);
            }
            M2b6zB5 = map10;
            it15 = it;
        }
        Map map11 = M2b6zB5;
        Map M2b6zB6 = P70L5.M2b6zB(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : list) {
            Map map12 = M2b6zB6;
            if (!((Timeline_vJWZdu) obj3).l844Z.isEmpty()) {
                arrayList8.add(obj3);
            }
            M2b6zB6 = map12;
        }
        Map map13 = M2b6zB6;
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList8, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2);
        int size = arrayList8.size();
        int i = 0;
        while (i < size) {
            Object obj4 = arrayList8.get(i);
            i++;
            int i2 = size;
            Timeline_vJWZdu vjwzdu9 = (Timeline_vJWZdu) obj4;
            linkedHashMap2.put(vjwzdu9.f6rOkeW.f6rOkeW, vjwzdu9.l844Z);
            size = i2;
            arrayList8 = arrayList8;
        }
        return new Timeline_CIEeezFy(arrayList, l844Z, l844Z2, l844Z4, l844Z3, l844Z7, l844Z8, l844Z5, l844Z6, ul9uLJUM, ul9uLJUM2, ul9uLJUM3, linkedHashMap, map3, map5, map7, map9, map11, map13, hashMap4, hashMap5, linkedHashMap2, 148635648);
    }

    public static String f6rOkeW(String str, ArrayList arrayList) {
        str.getClass();
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        gs0LuPN.f6rOkeW.put("clipboardVersion", 1);
        gs0LuPN.v1apS(str, "sourceProjectId");
        DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
        gs0LuPN.v1apS(new Gs0LuPN(Timeline_NnFHqt.pCMOplmOO(ezDzCv6(arrayList))), "state");
        return gs0LuPN.toString();
    }

    public static final Map l844Z(List list, PiPCnBQ piPCnBQ) {
        DataModel_yluye yluyeVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Timeline_vJWZdu vjwzdu = (Timeline_vJWZdu) it.next();
            Float f = (Float) vjwzdu.whjgU.get(piPCnBQ);
            if (f != null) {
                yluyeVar = new DataModel_yluye(vjwzdu.f6rOkeW.f6rOkeW, Integer.valueOf(ModelVideoImportPipeline.JYycKj(f.floatValue())));
            } else {
                yluyeVar = null;
            }
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public static final Map ul9uLJUM(List list, PiPCnBQ piPCnBQ) {
        DataModel_yluye yluyeVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Timeline_vJWZdu vjwzdu = (Timeline_vJWZdu) it.next();
            Float f = (Float) vjwzdu.whjgU.get(piPCnBQ);
            if (f != null) {
                yluyeVar = new DataModel_yluye(vjwzdu.f6rOkeW.f6rOkeW, Float.valueOf(f.floatValue()));
            } else {
                yluyeVar = null;
            }
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public static ArrayList whjgU(Timeline_CIEeezFy cIEeezFy) {
        Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye(PiPCnBQ.POSITION_X, cIEeezFy.whjgU), new DataModel_yluye(PiPCnBQ.POSITION_Y, cIEeezFy.ezDzCv6), new DataModel_yluye(PiPCnBQ.POSITION_Z, cIEeezFy.l844Z), new DataModel_yluye(PiPCnBQ.SCALE_X, cIEeezFy.ul9uLJUM), new DataModel_yluye(PiPCnBQ.SCALE_Y, cIEeezFy.pCMOplmOO), new DataModel_yluye(PiPCnBQ.ROTATION, cIEeezFy.ADIKda), new DataModel_yluye(PiPCnBQ.ROTATION_X, cIEeezFy.UgSSdblux), new DataModel_yluye(PiPCnBQ.ROTATION_Y, cIEeezFy.HFMOOd6dn));
        Map VIhQS32 = P70L5.VIhQS3(new DataModel_yluye(PiPCnBQ.ANCHOR_X, cIEeezFy.AAWjF6fH), new DataModel_yluye(PiPCnBQ.ANCHOR_Y, cIEeezFy.QVd7WzeM), new DataModel_yluye(PiPCnBQ.OPACITY, cIEeezFy.ETXmI));
        List<wrznDVW> list = cIEeezFy.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (wrznDVW wrzndvw : list) {
            String str = wrzndvw.f6rOkeW;
            CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
            for (PiPCnBQ piPCnBQ : f6rOkeW) {
                if (((Integer) ((Map) P70L5.EdgpIq(piPCnBQ, VIhQS3)).get(str)) != null) {
                    cg2ol92z7.put(piPCnBQ, Float.valueOf(r10.intValue()));
                }
            }
            for (Map.Entry entry : VIhQS32.entrySet()) {
                PiPCnBQ piPCnBQ2 = (PiPCnBQ) entry.getKey();
                Float f = (Float) ((Map) entry.getValue()).get(str);
                if (f != null) {
                    cg2ol92z7.put(piPCnBQ2, Float.valueOf(f.floatValue()));
                }
            }
            CG2OL92Z7 whjgU = cg2ol92z7.whjgU();
            Map map = cIEeezFy.u7AVZt5;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = map.entrySet().iterator();
            while (true) {
                DataModel_yluye yluyeVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                String str2 = (String) entry2.getKey();
                List list2 = (List) ((Map) entry2.getValue()).get(str);
                if (list2 != null) {
                    if (list2.isEmpty()) {
                        list2 = null;
                    }
                    if (list2 != null) {
                        yluyeVar = new DataModel_yluye(str2, list2);
                    }
                }
                if (yluyeVar != null) {
                    arrayList2.add(yluyeVar);
                }
            }
            Map M2b6zB = P70L5.M2b6zB(arrayList2);
            Map map2 = cIEeezFy.nccOKIk2y;
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry3 : map2.entrySet()) {
                String str3 = (String) entry3.getKey();
                z55NQeg z55nqeg = (z55NQeg) ((Map) entry3.getValue()).get(str);
                DataModel_yluye yluyeVar2 = z55nqeg != null ? new DataModel_yluye(str3, z55nqeg) : null;
                if (yluyeVar2 != null) {
                    arrayList3.add(yluyeVar2);
                }
            }
            Map M2b6zB2 = P70L5.M2b6zB(arrayList3);
            List list3 = (List) cIEeezFy.efpUr.get(str);
            if (list3 == null) {
                list3 = iSrlW8ZYG.ADIKda;
            }
            List list4 = list3;
            Boolean bool = (Boolean) cIEeezFy.yzolvGg.get(str);
            arrayList.add(new Timeline_vJWZdu(wrzndvw, whjgU, M2b6zB, M2b6zB2, list4, bool != null ? bool.booleanValue() : true, (String) cIEeezFy.LyrUgTu.get(str), (Float) cIEeezFy.wZgCypW.get(str), (Float) cIEeezFy.K9OlLG.get(str), (String) cIEeezFy.VqSO4Lt.get(str), (Boolean) cIEeezFy.qLct9R1Ik.get(str), (Float) cIEeezFy.v1apS.get(str)));
        }
        return arrayList;
    }
}
