package com.alluka.keyflawx.compat;

import defpackage.AXn6vn2N;
import defpackage.CIEeezFy;
import defpackage.DtCPkAhvHS;
import defpackage.HyAptSK;
import defpackage.NCJVZmqK;
import defpackage.SpeIa36AK;
import defpackage.YEM40JkT;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ProjectCompatMigrator {
    public static String CGCJaHsiIM(Object obj, HashSet hashSet) {
        int length;
        if (!(obj instanceof String) || hashSet == null || hashSet.isEmpty()) {
            return null;
        }
        String str = (String) obj;
        if (!DtCPkAhvHS.Zzys6L4(str, "fx:") || !str.endsWith(":crop") || str.length() - 5 <= 3) {
            return null;
        }
        String substring = str.substring(3, length);
        SpeIa36AK.UHRdfFZU(substring, "substring(...)");
        if (hashSet.contains(substring)) {
            return substring;
        }
        return null;
    }

    public static LinkedHashMap GNJJJSAf(Map map, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == obj || (key != null && key.equals(obj))) {
                break;
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public static final float VjuiSz15(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f) || f <= 0.001f) {
            return -0.5f;
        }
        return YEM40JkT.gF9zmS4((1.0f - (1.0f / f)) * 0.5f, -0.5f, 0.49f);
    }

    public static final boolean gF9zmS4(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f) || f <= 0.495f) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01ff A[Catch: all -> 0x0419, LOOP:7: B:179:0x01fd->B:180:0x01ff, LOOP_END, TryCatch #0 {all -> 0x0419, blocks: (B:6:0x0006, B:10:0x000c, B:13:0x0014, B:14:0x001e, B:17:0x0028, B:19:0x0030, B:22:0x0037, B:23:0x003b, B:25:0x0041, B:27:0x0049, B:30:0x0050, B:33:0x0058, B:36:0x005e, B:37:0x0063, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:44:0x0074, B:48:0x0082, B:51:0x0089, B:73:0x0093, B:76:0x009a, B:78:0x00a0, B:79:0x00a8, B:81:0x00ae, B:83:0x00b6, B:86:0x00bd, B:87:0x00c5, B:89:0x00cb, B:93:0x00e2, B:96:0x00e9, B:98:0x00ed, B:101:0x00f4, B:104:0x00fb, B:105:0x00ff, B:107:0x0105, B:110:0x010d, B:114:0x0119, B:115:0x011e, B:143:0x0122, B:144:0x012b, B:146:0x0131, B:148:0x0143, B:151:0x014c, B:155:0x0153, B:157:0x015a, B:159:0x0162, B:161:0x016d, B:163:0x0174, B:165:0x0183, B:167:0x018b, B:169:0x0192, B:172:0x01a0, B:175:0x01a8, B:178:0x01f3, B:180:0x01ff, B:183:0x020b, B:185:0x020e, B:194:0x021b, B:195:0x0220, B:198:0x022b, B:204:0x0231, B:208:0x023b, B:210:0x0241, B:211:0x024a, B:213:0x0250, B:215:0x0262, B:218:0x026b, B:222:0x0276, B:223:0x027f, B:225:0x0285, B:227:0x0299, B:229:0x029d, B:230:0x02b1, B:232:0x02b7, B:239:0x02c3, B:235:0x0329, B:245:0x0346, B:246:0x034b, B:250:0x0362, B:258:0x0370, B:259:0x0375, B:262:0x0382, B:271:0x0393, B:274:0x03e8, B:277:0x03f7, B:280:0x03f1, B:281:0x03e2), top: B:5:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020b A[Catch: all -> 0x0419, TryCatch #0 {all -> 0x0419, blocks: (B:6:0x0006, B:10:0x000c, B:13:0x0014, B:14:0x001e, B:17:0x0028, B:19:0x0030, B:22:0x0037, B:23:0x003b, B:25:0x0041, B:27:0x0049, B:30:0x0050, B:33:0x0058, B:36:0x005e, B:37:0x0063, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:44:0x0074, B:48:0x0082, B:51:0x0089, B:73:0x0093, B:76:0x009a, B:78:0x00a0, B:79:0x00a8, B:81:0x00ae, B:83:0x00b6, B:86:0x00bd, B:87:0x00c5, B:89:0x00cb, B:93:0x00e2, B:96:0x00e9, B:98:0x00ed, B:101:0x00f4, B:104:0x00fb, B:105:0x00ff, B:107:0x0105, B:110:0x010d, B:114:0x0119, B:115:0x011e, B:143:0x0122, B:144:0x012b, B:146:0x0131, B:148:0x0143, B:151:0x014c, B:155:0x0153, B:157:0x015a, B:159:0x0162, B:161:0x016d, B:163:0x0174, B:165:0x0183, B:167:0x018b, B:169:0x0192, B:172:0x01a0, B:175:0x01a8, B:178:0x01f3, B:180:0x01ff, B:183:0x020b, B:185:0x020e, B:194:0x021b, B:195:0x0220, B:198:0x022b, B:204:0x0231, B:208:0x023b, B:210:0x0241, B:211:0x024a, B:213:0x0250, B:215:0x0262, B:218:0x026b, B:222:0x0276, B:223:0x027f, B:225:0x0285, B:227:0x0299, B:229:0x029d, B:230:0x02b1, B:232:0x02b7, B:239:0x02c3, B:235:0x0329, B:245:0x0346, B:246:0x034b, B:250:0x0362, B:258:0x0370, B:259:0x0375, B:262:0x0382, B:271:0x0393, B:274:0x03e8, B:277:0x03f7, B:280:0x03f1, B:281:0x03e2), top: B:5:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03f1 A[Catch: all -> 0x0419, TryCatch #0 {all -> 0x0419, blocks: (B:6:0x0006, B:10:0x000c, B:13:0x0014, B:14:0x001e, B:17:0x0028, B:19:0x0030, B:22:0x0037, B:23:0x003b, B:25:0x0041, B:27:0x0049, B:30:0x0050, B:33:0x0058, B:36:0x005e, B:37:0x0063, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:44:0x0074, B:48:0x0082, B:51:0x0089, B:73:0x0093, B:76:0x009a, B:78:0x00a0, B:79:0x00a8, B:81:0x00ae, B:83:0x00b6, B:86:0x00bd, B:87:0x00c5, B:89:0x00cb, B:93:0x00e2, B:96:0x00e9, B:98:0x00ed, B:101:0x00f4, B:104:0x00fb, B:105:0x00ff, B:107:0x0105, B:110:0x010d, B:114:0x0119, B:115:0x011e, B:143:0x0122, B:144:0x012b, B:146:0x0131, B:148:0x0143, B:151:0x014c, B:155:0x0153, B:157:0x015a, B:159:0x0162, B:161:0x016d, B:163:0x0174, B:165:0x0183, B:167:0x018b, B:169:0x0192, B:172:0x01a0, B:175:0x01a8, B:178:0x01f3, B:180:0x01ff, B:183:0x020b, B:185:0x020e, B:194:0x021b, B:195:0x0220, B:198:0x022b, B:204:0x0231, B:208:0x023b, B:210:0x0241, B:211:0x024a, B:213:0x0250, B:215:0x0262, B:218:0x026b, B:222:0x0276, B:223:0x027f, B:225:0x0285, B:227:0x0299, B:229:0x029d, B:230:0x02b1, B:232:0x02b7, B:239:0x02c3, B:235:0x0329, B:245:0x0346, B:246:0x034b, B:250:0x0362, B:258:0x0370, B:259:0x0375, B:262:0x0382, B:271:0x0393, B:274:0x03e8, B:277:0x03f7, B:280:0x03f1, B:281:0x03e2), top: B:5:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03e2 A[Catch: all -> 0x0419, TryCatch #0 {all -> 0x0419, blocks: (B:6:0x0006, B:10:0x000c, B:13:0x0014, B:14:0x001e, B:17:0x0028, B:19:0x0030, B:22:0x0037, B:23:0x003b, B:25:0x0041, B:27:0x0049, B:30:0x0050, B:33:0x0058, B:36:0x005e, B:37:0x0063, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:44:0x0074, B:48:0x0082, B:51:0x0089, B:73:0x0093, B:76:0x009a, B:78:0x00a0, B:79:0x00a8, B:81:0x00ae, B:83:0x00b6, B:86:0x00bd, B:87:0x00c5, B:89:0x00cb, B:93:0x00e2, B:96:0x00e9, B:98:0x00ed, B:101:0x00f4, B:104:0x00fb, B:105:0x00ff, B:107:0x0105, B:110:0x010d, B:114:0x0119, B:115:0x011e, B:143:0x0122, B:144:0x012b, B:146:0x0131, B:148:0x0143, B:151:0x014c, B:155:0x0153, B:157:0x015a, B:159:0x0162, B:161:0x016d, B:163:0x0174, B:165:0x0183, B:167:0x018b, B:169:0x0192, B:172:0x01a0, B:175:0x01a8, B:178:0x01f3, B:180:0x01ff, B:183:0x020b, B:185:0x020e, B:194:0x021b, B:195:0x0220, B:198:0x022b, B:204:0x0231, B:208:0x023b, B:210:0x0241, B:211:0x024a, B:213:0x0250, B:215:0x0262, B:218:0x026b, B:222:0x0276, B:223:0x027f, B:225:0x0285, B:227:0x0299, B:229:0x029d, B:230:0x02b1, B:232:0x02b7, B:239:0x02c3, B:235:0x0329, B:245:0x0346, B:246:0x034b, B:250:0x0362, B:258:0x0370, B:259:0x0375, B:262:0x0382, B:271:0x0393, B:274:0x03e8, B:277:0x03f7, B:280:0x03f1, B:281:0x03e2), top: B:5:0x0006 }] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CIEeezFy migrateLoadedProject(CIEeezFy cIEeezFy) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        String str;
        Map map;
        Map map2;
        LinkedHashMap linkedHashMap4;
        Iterator it;
        HashSet hashSet;
        LinkedHashMap linkedHashMap5;
        Iterator it2;
        HashSet hashSet2;
        Iterator it3;
        LinkedHashMap linkedHashMap6;
        Iterator it4;
        Iterator it5;
        Object obj;
        int i;
        ArrayList arrayList = null;
        if (cIEeezFy == null) {
            return null;
        }
        try {
            Map map3 = cIEeezFy.efpUr;
            if (map3 != null && !map3.isEmpty()) {
                HashSet hashSet3 = null;
                HashSet hashSet4 = null;
                for (Object obj2 : map3.values()) {
                    List list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null) {
                        for (Object obj3 : list) {
                            HyAptSK hyAptSK = obj3 instanceof HyAptSK ? (HyAptSK) obj3 : null;
                            if (hyAptSK != null && SpeIa36AK.GNJJJSAf(hyAptSK.whjgU, "motion_tile")) {
                                String str2 = hyAptSK.f6rOkeW;
                                if (str2 != null) {
                                    if (hashSet3 == null) {
                                        hashSet3 = new HashSet();
                                    }
                                    hashSet3.add(str2);
                                }
                                Map map4 = hyAptSK.ul9uLJUM;
                                Object obj4 = map4 != null ? map4.get("crop") : null;
                                if ((obj4 instanceof Number) && gF9zmS4(((Number) obj4).floatValue())) {
                                    if (hashSet4 == null) {
                                        hashSet4 = new HashSet();
                                    }
                                    if (str2 != null) {
                                        hashSet4.add(str2);
                                    }
                                }
                            }
                        }
                    }
                }
                if (hashSet3 != null || hashSet4 != null) {
                    Map map5 = cIEeezFy.u7AVZt5;
                    if (hashSet3 != null && map5 != null && !map5.isEmpty()) {
                        for (Object obj5 : map5.values()) {
                            Map map6 = obj5 instanceof Map ? (Map) obj5 : null;
                            if (map6 != null) {
                                for (Map.Entry entry : map6.entrySet()) {
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    String CGCJaHsiIM = CGCJaHsiIM(key, hashSet3);
                                    if (CGCJaHsiIM != null && (hashSet4 == null || !hashSet4.contains(CGCJaHsiIM))) {
                                        List list2 = value instanceof List ? (List) value : null;
                                        if (list2 != null && !list2.isEmpty()) {
                                            Iterator it6 = list2.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    Object next = it6.next();
                                                    if ((next instanceof AXn6vn2N) && gF9zmS4(((AXn6vn2N) next).QVd7WzeM)) {
                                                        if (hashSet4 == null) {
                                                            hashSet4 = new HashSet();
                                                        }
                                                        hashSet4.add(CGCJaHsiIM);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Iterator it7 = map3.entrySet().iterator();
                    LinkedHashMap linkedHashMap7 = null;
                    while (it7.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it7.next();
                        Object key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        List list3 = value2 instanceof List ? (List) value2 : arrayList;
                        if (list3 == null) {
                            if (linkedHashMap7 != null) {
                                linkedHashMap7.put(key2, value2);
                            }
                            it4 = it7;
                        } else {
                            int size = list3.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj6 = list3.get(i2);
                                if ((obj6 instanceof HyAptSK) && SpeIa36AK.GNJJJSAf(((HyAptSK) obj6).whjgU, "motion_tile") && ((HyAptSK) obj6).ul9uLJUM != null) {
                                    Object obj7 = ((HyAptSK) obj6).ul9uLJUM.get("crop");
                                    it5 = it7;
                                    if (obj7 instanceof Number) {
                                        float floatValue = ((Number) obj7).floatValue();
                                        boolean z = (hashSet4 == null || ((HyAptSK) obj6).f6rOkeW == null || !hashSet4.contains(((HyAptSK) obj6).f6rOkeW)) ? false : true;
                                        if (gF9zmS4(floatValue) || z) {
                                            LinkedHashMap linkedHashMap8 = new LinkedHashMap(((HyAptSK) obj6).ul9uLJUM);
                                            linkedHashMap8.put("crop", Float.valueOf(VjuiSz15(floatValue)));
                                            obj = new HyAptSK(((HyAptSK) obj6).f6rOkeW, ((HyAptSK) obj6).whjgU, ((HyAptSK) obj6).ezDzCv6, linkedHashMap8, ((HyAptSK) obj6).l844Z, ((HyAptSK) obj6).UgSSdblux);
                                            if (obj != obj6 && arrayList == null) {
                                                arrayList = new ArrayList(list3.size());
                                                for (i = 0; i < i2; i++) {
                                                    arrayList.add(list3.get(i));
                                                }
                                            }
                                            if (arrayList == null) {
                                                arrayList.add(obj);
                                            }
                                            i2++;
                                            it7 = it5;
                                        }
                                    }
                                } else {
                                    it5 = it7;
                                }
                                obj = obj6;
                                if (obj != obj6) {
                                    arrayList = new ArrayList(list3.size());
                                    while (i < i2) {
                                    }
                                }
                                if (arrayList == null) {
                                }
                                i2++;
                                it7 = it5;
                            }
                            it4 = it7;
                            if (arrayList != null) {
                                if (linkedHashMap7 == null) {
                                    linkedHashMap7 = GNJJJSAf(map3, key2);
                                }
                                linkedHashMap7.put(key2, arrayList);
                            } else if (linkedHashMap7 != null) {
                                linkedHashMap7.put(key2, value2);
                            }
                        }
                        it7 = it4;
                        arrayList = null;
                    }
                    if (hashSet4 != null && !hashSet4.isEmpty() && map5 != null && !map5.isEmpty()) {
                        Iterator it8 = map5.entrySet().iterator();
                        LinkedHashMap linkedHashMap9 = null;
                        while (it8.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it8.next();
                            Object key3 = entry3.getKey();
                            Object value3 = entry3.getValue();
                            Map map7 = value3 instanceof Map ? (Map) value3 : null;
                            if (map7 == null) {
                                if (linkedHashMap9 != null) {
                                    linkedHashMap9.put(key3, value3);
                                }
                                it = it8;
                                hashSet = hashSet4;
                                linkedHashMap5 = linkedHashMap7;
                            } else {
                                Iterator it9 = map7.entrySet().iterator();
                                LinkedHashMap linkedHashMap10 = null;
                                while (it9.hasNext()) {
                                    Map.Entry entry4 = (Map.Entry) it9.next();
                                    Object key4 = entry4.getKey();
                                    Object value4 = entry4.getValue();
                                    if (CGCJaHsiIM(key4, hashSet4) == null || !(value4 instanceof List)) {
                                        it2 = it8;
                                        hashSet2 = hashSet4;
                                        it3 = it9;
                                        linkedHashMap6 = linkedHashMap7;
                                    } else {
                                        ArrayList arrayList2 = new ArrayList(((List) value4).size());
                                        boolean z2 = false;
                                        for (Object obj8 : (List) value4) {
                                            Iterator it10 = it8;
                                            HashSet hashSet5 = hashSet4;
                                            if (obj8 instanceof AXn6vn2N) {
                                                arrayList2.add(new AXn6vn2N(((AXn6vn2N) obj8).ADIKda, ((AXn6vn2N) obj8).AAWjF6fH, VjuiSz15(((AXn6vn2N) obj8).QVd7WzeM), ((AXn6vn2N) obj8).ETXmI, ((AXn6vn2N) obj8).yzolvGg, ((AXn6vn2N) obj8).LyrUgTu, ((AXn6vn2N) obj8).wZgCypW, ((AXn6vn2N) obj8).K9OlLG, ((AXn6vn2N) obj8).VqSO4Lt, ((AXn6vn2N) obj8).qLct9R1Ik, ((AXn6vn2N) obj8).rj2oTU));
                                                it8 = it10;
                                                hashSet4 = hashSet5;
                                                linkedHashMap7 = linkedHashMap7;
                                                it9 = it9;
                                                z2 = true;
                                            } else {
                                                arrayList2.add(obj8);
                                                it8 = it10;
                                                hashSet4 = hashSet5;
                                                linkedHashMap7 = linkedHashMap7;
                                                it9 = it9;
                                            }
                                        }
                                        it2 = it8;
                                        hashSet2 = hashSet4;
                                        it3 = it9;
                                        linkedHashMap6 = linkedHashMap7;
                                        if (z2) {
                                            if (linkedHashMap10 == null) {
                                                linkedHashMap10 = GNJJJSAf(map7, key4);
                                            }
                                            linkedHashMap10.put(key4, arrayList2);
                                            it8 = it2;
                                            hashSet4 = hashSet2;
                                            linkedHashMap7 = linkedHashMap6;
                                            it9 = it3;
                                        }
                                    }
                                    if (linkedHashMap10 != null) {
                                        linkedHashMap10.put(key4, value4);
                                    }
                                    it8 = it2;
                                    hashSet4 = hashSet2;
                                    linkedHashMap7 = linkedHashMap6;
                                    it9 = it3;
                                }
                                it = it8;
                                hashSet = hashSet4;
                                linkedHashMap5 = linkedHashMap7;
                                if (linkedHashMap10 != null) {
                                    if (linkedHashMap9 == null) {
                                        linkedHashMap9 = GNJJJSAf(map5, key3);
                                    }
                                    linkedHashMap9.put(key3, linkedHashMap10);
                                } else if (linkedHashMap9 != null) {
                                    linkedHashMap9.put(key3, value3);
                                }
                            }
                            it8 = it;
                            hashSet4 = hashSet;
                            linkedHashMap7 = linkedHashMap5;
                        }
                        linkedHashMap = linkedHashMap7;
                        linkedHashMap2 = linkedHashMap9;
                        if (linkedHashMap == null || linkedHashMap2 != null) {
                            List list4 = cIEeezFy.f6rOkeW;
                            Map map8 = cIEeezFy.whjgU;
                            Map map9 = cIEeezFy.ezDzCv6;
                            Map map10 = cIEeezFy.ul9uLJUM;
                            Map map11 = cIEeezFy.l844Z;
                            Map map12 = cIEeezFy.UgSSdblux;
                            Map map13 = cIEeezFy.HFMOOd6dn;
                            Map map14 = cIEeezFy.pCMOplmOO;
                            Map map15 = cIEeezFy.ADIKda;
                            Map map16 = cIEeezFy.AAWjF6fH;
                            Map map17 = cIEeezFy.QVd7WzeM;
                            Map map18 = cIEeezFy.ETXmI;
                            Map map19 = cIEeezFy.yzolvGg;
                            linkedHashMap3 = linkedHashMap2;
                            Map map20 = cIEeezFy.LyrUgTu;
                            Map map21 = cIEeezFy.wZgCypW;
                            Map map22 = cIEeezFy.K9OlLG;
                            Map map23 = cIEeezFy.VqSO4Lt;
                            Map map24 = cIEeezFy.qLct9R1Ik;
                            float f = cIEeezFy.rj2oTU;
                            long j = cIEeezFy.rGxYDgGQl;
                            List list5 = cIEeezFy.O6GpiiET;
                            Map map25 = cIEeezFy.v1apS;
                            NCJVZmqK nCJVZmqK = cIEeezFy.LjzdkTaiR;
                            String str3 = cIEeezFy.kYyJL6z;
                            if (linkedHashMap3 == null) {
                                map = linkedHashMap3;
                                str = str3;
                            } else {
                                str = str3;
                                map = cIEeezFy.u7AVZt5;
                            }
                            Map map26 = cIEeezFy.nccOKIk2y;
                            if (linkedHashMap == null) {
                                map2 = map26;
                                linkedHashMap4 = linkedHashMap;
                            } else {
                                map2 = map26;
                                linkedHashMap4 = cIEeezFy.efpUr;
                            }
                            return new CIEeezFy(list4, map8, map9, map10, map11, map12, map13, map14, map15, map16, map17, map18, map19, map20, map21, map22, map23, map24, f, j, list5, map25, nCJVZmqK, str, map, map2, linkedHashMap4, cIEeezFy.wG8XtF);
                        }
                    }
                    linkedHashMap = linkedHashMap7;
                    linkedHashMap2 = null;
                    if (linkedHashMap == null) {
                    }
                    List list42 = cIEeezFy.f6rOkeW;
                    Map map82 = cIEeezFy.whjgU;
                    Map map92 = cIEeezFy.ezDzCv6;
                    Map map102 = cIEeezFy.ul9uLJUM;
                    Map map112 = cIEeezFy.l844Z;
                    Map map122 = cIEeezFy.UgSSdblux;
                    Map map132 = cIEeezFy.HFMOOd6dn;
                    Map map142 = cIEeezFy.pCMOplmOO;
                    Map map152 = cIEeezFy.ADIKda;
                    Map map162 = cIEeezFy.AAWjF6fH;
                    Map map172 = cIEeezFy.QVd7WzeM;
                    Map map182 = cIEeezFy.ETXmI;
                    Map map192 = cIEeezFy.yzolvGg;
                    linkedHashMap3 = linkedHashMap2;
                    Map map202 = cIEeezFy.LyrUgTu;
                    Map map212 = cIEeezFy.wZgCypW;
                    Map map222 = cIEeezFy.K9OlLG;
                    Map map232 = cIEeezFy.VqSO4Lt;
                    Map map242 = cIEeezFy.qLct9R1Ik;
                    float f2 = cIEeezFy.rj2oTU;
                    long j2 = cIEeezFy.rGxYDgGQl;
                    List list52 = cIEeezFy.O6GpiiET;
                    Map map252 = cIEeezFy.v1apS;
                    NCJVZmqK nCJVZmqK2 = cIEeezFy.LjzdkTaiR;
                    String str32 = cIEeezFy.kYyJL6z;
                    if (linkedHashMap3 == null) {
                    }
                    Map map262 = cIEeezFy.nccOKIk2y;
                    if (linkedHashMap == null) {
                    }
                    return new CIEeezFy(list42, map82, map92, map102, map112, map122, map132, map142, map152, map162, map172, map182, map192, map202, map212, map222, map232, map242, f2, j2, list52, map252, nCJVZmqK2, str, map, map2, linkedHashMap4, cIEeezFy.wG8XtF);
                }
            }
        } catch (Throwable unused) {
        }
        return cIEeezFy;
    }
}
