package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class Model3D_UkhMl {
    public static final Set f6rOkeW = MediaCodec_L8WylxF6.v1apS("opacityTexture", "roughnessTexture", "metallicTexture", "bumpTexture");

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList UgSSdblux(List list) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Float YjE2wtb2 = HmzFimK.YjE2wtb2((String) it.next());
                if (YjE2wtb2 != null) {
                    if (Math.abs(YjE2wtb2.floatValue()) > Float.MAX_VALUE) {
                        YjE2wtb2 = null;
                    }
                    if (YjE2wtb2 == null) {
                        break;
                    }
                    arrayList.add(YjE2wtb2);
                } else {
                    break;
                }
            } else if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
    }

    public static final String ezDzCv6(DataModel_xFIPftT xfipftt, List list) {
        if (xfipftt.ADIKda >= list.size() - 1) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int i = xfipftt.ADIKda;
        xfipftt.ADIKda = i + 1;
        return ((R9L5E) list.get(i)).ezDzCv6();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x001e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dFMsijD f6rOkeW(String str) {
        x2svbq7ot x2svbq7otVar;
        Float f;
        Float f2;
        List w1oFEcp8;
        String lowerCase;
        List NypfFTf = PXGrCl.NypfFTf(DataModel_eQlr9C.whjgU(new DataModel_eQlr9C("\\S+"), str));
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = 1;
        boolean Ads_z = false;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        Float f3 = null;
        while (xfipftt.ADIKda < NypfFTf.size() && FrFCZD.fOimT(((R9L5E) NypfFTf.get(xfipftt.ADIKda)).ezDzCv6(), '-')) {
            int i = xfipftt.ADIKda;
            xfipftt.ADIKda = i + 1;
            String ezDzCv6 = ((R9L5E) NypfFTf.get(i)).ezDzCv6();
            Locale locale = Locale.ROOT;
            String lowerCase2 = ezDzCv6.toLowerCase(locale);
            lowerCase2.getClass();
            switch (lowerCase2.hashCode()) {
                case -1261478585:
                    if (!lowerCase2.equals("-imfchan")) {
                        break;
                    }
                    ezDzCv6(xfipftt, NypfFTf);
                case -103492431:
                    if (!lowerCase2.equals("-blendu")) {
                        break;
                    }
                    w1oFEcp8 = oq9Xze3p.w1oFEcp8("on", "off");
                    lowerCase = ezDzCv6(xfipftt, NypfFTf).toLowerCase(locale);
                    lowerCase.getClass();
                    if (!w1oFEcp8.contains(lowerCase)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        break;
                    }
                case -103492430:
                    if (!lowerCase2.equals("-blendv")) {
                        break;
                    }
                    w1oFEcp8 = oq9Xze3p.w1oFEcp8("on", "off");
                    lowerCase = ezDzCv6(xfipftt, NypfFTf).toLowerCase(locale);
                    lowerCase.getClass();
                    if (!w1oFEcp8.contains(lowerCase)) {
                    }
                    break;
                case 1506:
                    if (!lowerCase2.equals("-o")) {
                        break;
                    } else {
                        arrayList2 = whjgU(xfipftt, NypfFTf, 3);
                    }
                case 1510:
                    if (!lowerCase2.equals("-s")) {
                        break;
                    } else {
                        arrayList = whjgU(xfipftt, NypfFTf, 3);
                    }
                case 1511:
                    if (!lowerCase2.equals("-t")) {
                        break;
                    } else {
                        whjgU(xfipftt, NypfFTf, 3);
                    }
                case 46392:
                    if (!lowerCase2.equals("-bm")) {
                        break;
                    } else {
                        f3 = (Float) BVWVeKmIb.WAs82OgJ(whjgU(xfipftt, NypfFTf, 1));
                    }
                case 46413:
                    if (!lowerCase2.equals("-cc")) {
                        break;
                    }
                    w1oFEcp8 = oq9Xze3p.w1oFEcp8("on", "off");
                    lowerCase = ezDzCv6(xfipftt, NypfFTf).toLowerCase(locale);
                    lowerCase.getClass();
                    if (!w1oFEcp8.contains(lowerCase)) {
                    }
                    break;
                case 46733:
                    if (!lowerCase2.equals("-mm")) {
                        break;
                    } else {
                        whjgU(xfipftt, NypfFTf, 2);
                    }
                case 45134055:
                    if (!lowerCase2.equals("-type")) {
                        break;
                    }
                    ezDzCv6(xfipftt, NypfFTf);
                case 405937542:
                    if (!lowerCase2.equals("-texres")) {
                        break;
                    }
                    whjgU(xfipftt, NypfFTf, 1);
                case 1382234006:
                    if (!lowerCase2.equals("-boost")) {
                        break;
                    }
                    whjgU(xfipftt, NypfFTf, 1);
                case 1383054510:
                    if (!lowerCase2.equals("-clamp")) {
                        break;
                    } else {
                        String lowerCase3 = ezDzCv6(xfipftt, NypfFTf).toLowerCase(locale);
                        lowerCase3.getClass();
                        if (!oq9Xze3p.w1oFEcp8("on", "off").contains(lowerCase3)) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            break;
                        } else {
                            Ads_z = lowerCase3.equals("on");
                        }
                    }
            }
            return null;
        }
        if (xfipftt.ADIKda >= NypfFTf.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (arrayList == null && arrayList2 == null) {
            x2svbq7otVar = null;
        } else {
            float f4 = 1.0f;
            float floatValue = arrayList != null ? ((Number) arrayList.get(0)).floatValue() : 1.0f;
            if (arrayList != null && (f2 = (Float) BVWVeKmIb.rhcemTaC(arrayList, 1)) != null) {
                f4 = f2.floatValue();
            }
            float f5 = TimelineKeyframeEngine.ezDzCv6;
            float floatValue2 = arrayList2 != null ? ((Number) arrayList2.get(0)).floatValue() : 0.0f;
            if (arrayList2 != null && (f = (Float) BVWVeKmIb.rhcemTaC(arrayList2, 1)) != null) {
                f5 = f.floatValue();
            }
            x2svbq7otVar = new x2svbq7ot(floatValue, f4, floatValue2, f5);
        }
        return new dFMsijD(str.substring(((R9L5E) NypfFTf.get(xfipftt.ADIKda)).whjgU().ADIKda), x2svbq7otVar, Ads_z, f3);
    }

    public static final void l844Z(DataModel_EyVXRY eyVXRY, ArrayList arrayList, DataModel_EyVXRY eyVXRY2, DataModel_EyVXRY eyVXRY3, DataModel_EyVXRY eyVXRY4, DataModel_TXEfk3 tXEfk3, DataModel_EyVXRY eyVXRY5, DataModel_EyVXRY eyVXRY6, LinkedHashMap linkedHashMap) {
        tvAmOQAiJ tvamoqaij;
        String str = (String) eyVXRY.ADIKda;
        if (str != null) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj).whjgU, str)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                }
            }
            if (!((Map) eyVXRY2.ADIKda).containsKey("baseColorTexture") && (tvamoqaij = (tvAmOQAiJ) eyVXRY3.ADIKda) != null) {
                ((Map) eyVXRY2.ADIKda).put("baseColorTexture", tvamoqaij);
            }
            String pCMOplmOO = lwH0w.pCMOplmOO(arrayList.size(), "m");
            Map WfEYtijf = P70L5.WfEYtijf((Map) eyVXRY4.ADIKda);
            Map WfEYtijf2 = P70L5.WfEYtijf((Map) eyVXRY2.ADIKda);
            Float f = (Float) ((LinkedHashMap) eyVXRY4.ADIKda).get("baseColorFactor.a");
            arrayList.add(new kwxop(pCMOplmOO, str, (String) null, WfEYtijf, WfEYtijf2, (f != null ? f.floatValue() : 1.0f) < 1.0f ? "BLEND" : "OPAQUE", 68));
            rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
            long size2 = arrayList.size();
            rqxaqq.getClass();
            rQxAQQ.f6rOkeW(size2, 64L, "materials");
            x2svbq7ot x2svbq7otVar = (x2svbq7ot) (tXEfk3.ADIKda ? eyVXRY5.ADIKda : eyVXRY6.ADIKda);
            if (x2svbq7otVar != null) {
                if (x2svbq7otVar.f6rOkeW == 1.0f && x2svbq7otVar.whjgU == 1.0f && x2svbq7otVar.ezDzCv6 == TimelineKeyframeEngine.ezDzCv6 && x2svbq7otVar.ul9uLJUM == TimelineKeyframeEngine.ezDzCv6) {
                    x2svbq7otVar = null;
                }
                if (x2svbq7otVar != null) {
                    linkedHashMap.put(str, x2svbq7otVar);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(9:115|116|117|118|119|120|121|122|123)|(2:124|125)|(2:127|(6:129|(1:131)|132|133|134|135))|144|(4:146|147|148|135)|132|133|134|135) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x05d9, code lost:
    
        if (r5.equals(r9) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x05e4, code lost:
    
        r3 = "baseColorTexture";
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x05e0, code lost:
    
        if (r5.equals(r11) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0551, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0165, code lost:
    
        if (r5.equals("map_d") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x016c, code lost:
    
        if (r5.equals("norm") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0175, code lost:
    
        if (r5.equals("bump") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x017c, code lost:
    
        if (r5.equals("tr") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02fd, code lost:
    
        if (r7.ADIKda == null) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02ff, code lost:
    
        r2 = defpackage.BVWVeKmIb.ICM9sxe(r2, 1);
        r3 = new java.util.ArrayList();
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0310, code lost:
    
        if (r2.hasNext() == false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0312, code lost:
    
        UI_r6 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x031f, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr((java.lang.String) UI_r6, "-halo") != false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0321, code lost:
    
        r3.add(UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0325, code lost:
    
        r2 = UgSSdblux(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0329, code lost:
    
        if (r2 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x032b, code lost:
    
        r2 = (java.lang.Float) defpackage.BVWVeKmIb.mGCpGuKJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0331, code lost:
    
        if (r2 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0333, code lost:
    
        r2 = java.lang.Float.valueOf(defpackage.EffectDef_p54LN8d.j8bBm6Bc(r2.floatValue(), defpackage.TimelineKeyframeEngine.ezDzCv6, 1.0f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0345, code lost:
    
        if (r2 != 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0347, code lost:
    
        r4.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x034c, code lost:
    
        r1 = (java.util.Map) r11.ADIKda;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0354, code lost:
    
        if (r5.equals("tr") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0356, code lost:
    
        r2 = 1.0f - r2.floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0365, code lost:
    
        r1.put("baseColorFactor.a", java.lang.Float.valueOf(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x036c, code lost:
    
        r3 = r4;
        r10 = r24;
        r1 = r25;
        r13 = r26;
        r2 = r28;
        r14 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x035f, code lost:
    
        r2 = r2.floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0343, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0379, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW(EffectDef_r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x037c, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0142, code lost:
    
        if (r5.equals("map_bump") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0145, code lost:
    
        r10 = r24;
        r12 = r25;
        r13 = r26;
        r15 = "map_pm";
        r2 = r28;
        r39 = r29;
        r3 = "map_ke";
        UI_r6 = "map_pr";
        r17 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x025f, code lost:
    
        if (r5.equals("ks") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0275, code lost:
    
        if (r7.ADIKda == null) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0277, code lost:
    
        r0 = UgSSdblux(defpackage.BVWVeKmIb.ICM9sxe(r2, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x027f, code lost:
    
        if (r0 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0285, code lost:
    
        if (r0.size() == 1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0157, code lost:
    
        r24 = "rgb";
        r25 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0287, code lost:
    
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x028c, code lost:
    
        if (r0.size() >= 3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0290, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0291, code lost:
    
        if (r1 >= r3) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0297, code lost:
    
        if (r5.equals("kd") == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0299, code lost:
    
        r2 = "baseColorFactor";
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x02a7, code lost:
    
        r3 = (java.util.Map) r11.ADIKda;
        r2 = r2 + "." + "rgb".charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x02c7, code lost:
    
        if (r0.size() != 1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x02c9, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x02cc, code lost:
    
        r3.put(r2, java.lang.Float.valueOf(defpackage.EffectDef_p54LN8d.j8bBm6Bc(((java.lang.Number) r0.get(r8)).floatValue(), defpackage.TimelineKeyframeEngine.ezDzCv6, 1.0f)));
        r1 = r1 + 1;
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x02cb, code lost:
    
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x02a0, code lost:
    
        if (r5.equals("ke") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x02a2, code lost:
    
        r2 = "emissiveFactor";
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x02a5, code lost:
    
        r2 = "specularApprox";
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x028f, code lost:
    
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x02e8, code lost:
    
        r4.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x02ed, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW(EffectDef_r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x02f0, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0267, code lost:
    
        if (r5.equals("ke") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x026f, code lost:
    
        if (r5.equals("kd") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02f7, code lost:
    
        if (r5.equals("d") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0385, code lost:
    
        if (r5.equals("") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0482, code lost:
    
        if (r5.equals(r3) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x04c6, code lost:
    
        if (r5.equals(r11) == false) goto L173;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0572 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x06c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x04db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0580  */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BNXrt6Nsd ul9uLJUM(String str, String str2) {
        String str3;
        XqhpxJYiZ xqhpxJYiZ;
        ArrayList arrayList;
        DataModel_EyVXRY eyVXRY;
        DataModel_EyVXRY eyVXRY2;
        DataModel_TXEfk3 tXEfk3;
        Object obj;
        DataModel_EyVXRY eyVXRY3;
        DataModel_EyVXRY eyVXRY4;
        Object obj2;
        Object obj3;
        float f;
        String str4;
        DataModel_EyVXRY eyVXRY5;
        Object obj4;
        Object obj5;
        Set set;
        DataModel_EyVXRY eyVXRY6;
        DataModel_EyVXRY eyVXRY7;
        Float f2;
        dFMsijD dfmsijd;
        lEOFs2qQn leofs2qqn;
        Set set2;
        DataModel_EyVXRY eyVXRY8;
        String str5;
        String str6;
        String str7;
        String replace;
        char[] cArr;
        List vMWSEP5G;
        lEOFs2qQn leofs2qqn2;
        String str8;
        Float f3;
        Float valueOf = Float.valueOf(1.0f);
        String str9 = "Failed requirement.";
        if (str.length() > 8388608) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Set pCMOplmOO = MediaCodec_L8WylxF6.pCMOplmOO(lEOFs2qQn.QVd7WzeM);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DataModel_EyVXRY eyVXRY9 = new DataModel_EyVXRY();
        DataModel_EyVXRY eyVXRY10 = new DataModel_EyVXRY();
        eyVXRY10.ADIKda = new LinkedHashMap();
        DataModel_EyVXRY eyVXRY11 = new DataModel_EyVXRY();
        eyVXRY11.ADIKda = new LinkedHashMap();
        DataModel_EyVXRY eyVXRY12 = new DataModel_EyVXRY();
        DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
        DataModel_EyVXRY eyVXRY13 = new DataModel_EyVXRY();
        DataModel_EyVXRY eyVXRY14 = new DataModel_EyVXRY();
        BNXrt6Nsd bNXrt6Nsd = null;
        XqhpxJYiZ xqhpxJYiZ2 = new XqhpxJYiZ(str);
        boolean Ads_z = false;
        while (xqhpxJYiZ2.hasNext()) {
            String str10 = (String) xqhpxJYiZ2.next();
            String obj6 = FrFCZD.KGq6Kc274(FrFCZD.RB9Whqf(str10, '#', str10)).toString();
            Pattern compile = Pattern.compile("\\s+");
            compile.getClass();
            obj6.getClass();
            Matcher matcher = compile.matcher(obj6);
            if (matcher.find()) {
                str3 = str9;
                ArrayList arrayList3 = new ArrayList(10);
                xqhpxJYiZ = xqhpxJYiZ2;
                int i = 0;
                do {
                    arrayList3.add(obj6.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList3.add(obj6.subSequence(i, obj6.length()).toString());
                arrayList = arrayList3;
            } else {
                str3 = str9;
                xqhpxJYiZ = xqhpxJYiZ2;
                arrayList = Timeline_xc1.LjzdkTaiR(obj6.toString());
            }
            String lowerCase = ((String) arrayList.get(0)).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int hashCode = lowerCase.hashCode();
            ArrayList arrayList4 = arrayList2;
            DataModel_EyVXRY eyVXRY15 = eyVXRY11;
            lEOFs2qQn leofs2qqn3 = lEOFs2qQn.ETXmI;
            DataModel_EyVXRY eyVXRY16 = eyVXRY12;
            DataModel_TXEfk3 tXEfk33 = tXEfk32;
            DataModel_EyVXRY eyVXRY17 = eyVXRY13;
            DataModel_EyVXRY eyVXRY18 = eyVXRY14;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            Float f4 = valueOf;
            switch (hashCode) {
                case -1081376999:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    obj = "map_pm";
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    obj2 = "map_ke";
                    obj3 = "map_pr";
                    f = 1.0f;
                    str4 = "rgb";
                    eyVXRY5 = eyVXRY10;
                    obj4 = "map_ka";
                    obj5 = "map_kd";
                    break;
                case -1081376996:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    obj = "map_pm";
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    obj2 = "map_ke";
                    obj3 = "map_pr";
                    f = 1.0f;
                    str4 = "rgb";
                    obj5 = "map_kd";
                    if (lowerCase.equals(obj5)) {
                        eyVXRY5 = eyVXRY10;
                        obj4 = "map_ka";
                        if (eyVXRY9.ADIKda == null) {
                            Analytics_hLre3N.wZgCypW(str3);
                            return null;
                        }
                        try {
                            eyVXRY7 = eyVXRY9;
                            dfmsijd = f6rOkeW(obj6);
                        } catch (IllegalArgumentException unused) {
                            eyVXRY7 = eyVXRY9;
                            dfmsijd = null;
                        }
                        boolean z2 = (lowerCase.equals(obj5) || lowerCase.equals(obj2) || lowerCase.equals("norm")) ? false : true;
                        if (dfmsijd != null) {
                            try {
                                str7 = (String) dfmsijd.AAWjF6fH;
                                leofs2qqn = leofs2qqn3;
                                set2 = pCMOplmOO;
                                eyVXRY8 = eyVXRY2;
                                try {
                                    replace = str7.replace('\\', '/');
                                    replace.getClass();
                                    try {
                                        cArr = new char[1];
                                    } catch (ryLm9ErVE e) {
                                        e = e;
                                        if (!z2) {
                                            throw e;
                                        }
                                        str5 = null;
                                        str6 = str5;
                                        if (dfmsijd == null) {
                                        }
                                        set.add(leofs2qqn2);
                                        pCMOplmOO = set;
                                        valueOf = f2;
                                        eyVXRY11 = eyVXRY;
                                        tXEfk32 = tXEfk3;
                                        str9 = str3;
                                        xqhpxJYiZ2 = xqhpxJYiZ;
                                        arrayList2 = arrayList4;
                                        eyVXRY9 = eyVXRY7;
                                        linkedHashMap = linkedHashMap2;
                                        bNXrt6Nsd = null;
                                        eyVXRY12 = eyVXRY6;
                                        eyVXRY13 = eyVXRY3;
                                    }
                                } catch (ryLm9ErVE e2) {
                                    e = e2;
                                }
                            } catch (ryLm9ErVE e3) {
                                e = e3;
                                leofs2qqn = leofs2qqn3;
                                set2 = pCMOplmOO;
                                eyVXRY8 = eyVXRY2;
                            }
                            try {
                                cArr[0] = '/';
                                vMWSEP5G = FrFCZD.vMWSEP5G(replace, cArr);
                            } catch (ryLm9ErVE e4) {
                                e = e4;
                                if (!z2) {
                                }
                            }
                            if (!FrFCZD.fOimT(str7, '/')) {
                                if (!FrFCZD.fOimT(str7, '\\')) {
                                    if (FrFCZD.EdgpIq(str7, ':')) {
                                    }
                                    str5 = EffectDef_Vc02bE4.EdgpIq(str2, str7);
                                    str6 = str5;
                                }
                            }
                            if (!vMWSEP5G.contains("..")) {
                                str5 = EffectDef_Vc02bE4.EdgpIq(str2, (String) BVWVeKmIb.Kw4VCW3(vMWSEP5G));
                                str6 = str5;
                            }
                            str5 = EffectDef_Vc02bE4.EdgpIq(str2, str7);
                            str6 = str5;
                        } else {
                            leofs2qqn = leofs2qqn3;
                            set2 = pCMOplmOO;
                            eyVXRY8 = eyVXRY2;
                            str6 = null;
                        }
                        if (dfmsijd == null) {
                            x2svbq7ot x2svbq7otVar = (x2svbq7ot) dfmsijd.QVd7WzeM;
                            if (str6 == null) {
                                eyVXRY10 = eyVXRY5;
                                leofs2qqn2 = leofs2qqn;
                                set = set2;
                                eyVXRY6 = eyVXRY8;
                                f2 = f4;
                                eyVXRY14 = eyVXRY4;
                            } else {
                                switch (lowerCase.hashCode()) {
                                    case -1081376999:
                                        break;
                                    case -1081376996:
                                        break;
                                    case -1081376995:
                                        if (lowerCase.equals(obj2)) {
                                            str8 = "emissiveTexture";
                                            break;
                                        }
                                        str8 = "bumpTexture";
                                        break;
                                    case -1081376832:
                                        if (lowerCase.equals(obj)) {
                                            str8 = "metallicTexture";
                                            break;
                                        }
                                        str8 = "bumpTexture";
                                        break;
                                    case -1081376827:
                                        if (lowerCase.equals(obj3)) {
                                            str8 = "roughnessTexture";
                                            break;
                                        }
                                        str8 = "bumpTexture";
                                        break;
                                    case 3387324:
                                        if (lowerCase.equals("norm")) {
                                            str8 = "normalTexture";
                                            break;
                                        }
                                        str8 = "bumpTexture";
                                        break;
                                    case 103664193:
                                        if (lowerCase.equals("map_d")) {
                                            str8 = "opacityTexture";
                                            break;
                                        }
                                        str8 = "bumpTexture";
                                        break;
                                    default:
                                        str8 = "bumpTexture";
                                        break;
                                }
                                int i2 = dfmsijd.ADIKda ? 33071 : 10497;
                                tvAmOQAiJ tvamoqaij = new tvAmOQAiJ(i2, i2, 98, str6, (str8.equals("baseColorTexture") || str8.equals("emissiveTexture")) ? "srgb" : "linear");
                                if (lowerCase.equals(obj5) || (lowerCase.equals(obj4) && !((Map) eyVXRY.ADIKda).containsKey("baseColorTexture"))) {
                                    tXEfk3.ADIKda = true;
                                    eyVXRY3.ADIKda = x2svbq7otVar;
                                }
                                if (lowerCase.equals(obj4)) {
                                    eyVXRY6 = eyVXRY8;
                                    eyVXRY6.ADIKda = tvamoqaij;
                                } else {
                                    eyVXRY6 = eyVXRY8;
                                    ((Map) eyVXRY.ADIKda).put(str8, tvamoqaij);
                                }
                                eyVXRY14 = eyVXRY4;
                                if (eyVXRY14.ADIKda == null) {
                                    eyVXRY14.ADIKda = x2svbq7otVar;
                                }
                                eyVXRY10 = eyVXRY5;
                                if (str8.equals("bumpTexture")) {
                                    Map map = (Map) eyVXRY10.ADIKda;
                                    Float f5 = (Float) dfmsijd.ETXmI;
                                    map.put("bumpScale", Float.valueOf(f5 != null ? f5.floatValue() : f));
                                }
                                if (str8.equals("emissiveTexture")) {
                                    int i3 = 0;
                                    while (i3 < 3) {
                                        String str11 = str4;
                                        String AAWjF6fH = x81uH1X.AAWjF6fH("emissiveFactor.", str11.charAt(i3));
                                        if (((Map) eyVXRY10.ADIKda).containsKey(AAWjF6fH)) {
                                            f3 = f4;
                                        } else {
                                            f3 = f4;
                                            ((Map) eyVXRY10.ADIKda).put(AAWjF6fH, f3);
                                        }
                                        i3++;
                                        str4 = str11;
                                        f4 = f3;
                                    }
                                }
                                f2 = f4;
                                set = set2;
                                pCMOplmOO = set;
                                valueOf = f2;
                                eyVXRY11 = eyVXRY;
                                tXEfk32 = tXEfk3;
                                str9 = str3;
                                xqhpxJYiZ2 = xqhpxJYiZ;
                                arrayList2 = arrayList4;
                                eyVXRY9 = eyVXRY7;
                                linkedHashMap = linkedHashMap2;
                                bNXrt6Nsd = null;
                                eyVXRY12 = eyVXRY6;
                                eyVXRY13 = eyVXRY3;
                            }
                        } else {
                            eyVXRY10 = eyVXRY5;
                            eyVXRY6 = eyVXRY8;
                            f2 = f4;
                            eyVXRY14 = eyVXRY4;
                            leofs2qqn2 = leofs2qqn;
                            set = set2;
                        }
                        set.add(leofs2qqn2);
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                    eyVXRY5 = eyVXRY10;
                    pCMOplmOO.add(leofs2qqn3);
                    set = pCMOplmOO;
                    eyVXRY7 = eyVXRY9;
                    eyVXRY6 = eyVXRY2;
                    eyVXRY10 = eyVXRY5;
                    f2 = f4;
                    eyVXRY14 = eyVXRY4;
                    pCMOplmOO = set;
                    valueOf = f2;
                    eyVXRY11 = eyVXRY;
                    tXEfk32 = tXEfk3;
                    str9 = str3;
                    xqhpxJYiZ2 = xqhpxJYiZ;
                    arrayList2 = arrayList4;
                    eyVXRY9 = eyVXRY7;
                    linkedHashMap = linkedHashMap2;
                    bNXrt6Nsd = null;
                    eyVXRY12 = eyVXRY6;
                    eyVXRY13 = eyVXRY3;
                    break;
                case -1081376995:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    obj = "map_pm";
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    obj2 = "map_ke";
                    obj3 = "map_pr";
                    f = 1.0f;
                    break;
                case -1081376832:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    obj = "map_pm";
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    obj3 = "map_pr";
                    f = 1.0f;
                    if (lowerCase.equals(obj)) {
                        str4 = "rgb";
                        eyVXRY5 = eyVXRY10;
                        obj2 = "map_ke";
                        obj4 = "map_ka";
                        obj5 = "map_kd";
                        if (eyVXRY9.ADIKda == null) {
                        }
                    }
                    eyVXRY5 = eyVXRY10;
                    pCMOplmOO.add(leofs2qqn3);
                    set = pCMOplmOO;
                    eyVXRY7 = eyVXRY9;
                    eyVXRY6 = eyVXRY2;
                    eyVXRY10 = eyVXRY5;
                    f2 = f4;
                    eyVXRY14 = eyVXRY4;
                    pCMOplmOO = set;
                    valueOf = f2;
                    eyVXRY11 = eyVXRY;
                    tXEfk32 = tXEfk3;
                    str9 = str3;
                    xqhpxJYiZ2 = xqhpxJYiZ;
                    arrayList2 = arrayList4;
                    eyVXRY9 = eyVXRY7;
                    linkedHashMap = linkedHashMap2;
                    bNXrt6Nsd = null;
                    eyVXRY12 = eyVXRY6;
                    eyVXRY13 = eyVXRY3;
                    break;
                case -1081376827:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    obj3 = "map_pr";
                    f = 1.0f;
                    if (lowerCase.equals(obj3)) {
                        str4 = "rgb";
                        eyVXRY5 = eyVXRY10;
                        linkedHashMap2 = linkedHashMap2;
                        obj = "map_pm";
                        obj2 = "map_ke";
                        obj4 = "map_ka";
                        obj5 = "map_kd";
                        if (eyVXRY9.ADIKda == null) {
                        }
                    } else {
                        eyVXRY5 = eyVXRY10;
                        linkedHashMap2 = linkedHashMap2;
                        pCMOplmOO.add(leofs2qqn3);
                        set = pCMOplmOO;
                        eyVXRY7 = eyVXRY9;
                        eyVXRY6 = eyVXRY2;
                        eyVXRY10 = eyVXRY5;
                        f2 = f4;
                        eyVXRY14 = eyVXRY4;
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                    break;
                case -1048831483:
                    if (lowerCase.equals("newmtl")) {
                        linkedHashMap = linkedHashMap2;
                        l844Z(eyVXRY9, arrayList4, eyVXRY15, eyVXRY16, eyVXRY10, tXEfk33, eyVXRY17, eyVXRY18, linkedHashMap);
                        String RB9Whqf = BVWVeKmIb.RB9Whqf(BVWVeKmIb.ICM9sxe(arrayList, 1), " ", null, null, null, 62);
                        if (FrFCZD.M2b6zB(RB9Whqf)) {
                            BNXrt6Nsd bNXrt6Nsd2 = bNXrt6Nsd;
                            Analytics_hLre3N.wZgCypW(str3);
                            return bNXrt6Nsd2;
                        }
                        eyVXRY9.ADIKda = RB9Whqf;
                        DataModel_yluye[] yluyeVarArr = {new DataModel_yluye("metallicFactor", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("roughnessFactor", f4), new DataModel_yluye("baseColorFactor.a", f4)};
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(P70L5.ABtCvv(3));
                        P70L5.tGbU5au(linkedHashMap3, yluyeVarArr);
                        eyVXRY10.ADIKda = linkedHashMap3;
                        eyVXRY15.ADIKda = new LinkedHashMap();
                        BNXrt6Nsd bNXrt6Nsd3 = bNXrt6Nsd;
                        eyVXRY16.ADIKda = bNXrt6Nsd3;
                        tXEfk33.ADIKda = false;
                        eyVXRY17.ADIKda = bNXrt6Nsd3;
                        eyVXRY18.ADIKda = bNXrt6Nsd3;
                        eyVXRY14 = eyVXRY18;
                        valueOf = f4;
                        eyVXRY11 = eyVXRY15;
                        eyVXRY12 = eyVXRY16;
                        tXEfk32 = tXEfk33;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        Ads_z = false;
                        eyVXRY13 = eyVXRY17;
                    } else {
                        eyVXRY = eyVXRY15;
                        eyVXRY2 = eyVXRY16;
                        tXEfk3 = tXEfk33;
                        eyVXRY3 = eyVXRY17;
                        eyVXRY4 = eyVXRY18;
                        eyVXRY5 = eyVXRY10;
                        pCMOplmOO.add(leofs2qqn3);
                        set = pCMOplmOO;
                        eyVXRY7 = eyVXRY9;
                        eyVXRY6 = eyVXRY2;
                        eyVXRY10 = eyVXRY5;
                        f2 = f4;
                        eyVXRY14 = eyVXRY4;
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                case 0:
                    break;
                case 100:
                    break;
                case 3417:
                    break;
                case 3418:
                    break;
                case 3432:
                    break;
                case 3525:
                    if (lowerCase.equals("ns")) {
                        if (eyVXRY9.ADIKda == null) {
                            Analytics_hLre3N.wZgCypW(str3);
                            return bNXrt6Nsd;
                        }
                        ArrayList UgSSdblux = UgSSdblux(BVWVeKmIb.ICM9sxe(arrayList, 1));
                        ?? r0 = UgSSdblux != null ? (Float) BVWVeKmIb.mGCpGuKJ(UgSSdblux) : bNXrt6Nsd;
                        if (r0 == 0) {
                            pCMOplmOO.add(leofs2qqn3);
                        } else if (!Ads_z) {
                            ((Map) eyVXRY10.ADIKda).put("roughnessFactor", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc((float) Math.sqrt(2.0f / ((r0.floatValue() < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : r0) + 2.0f)), TimelineKeyframeEngine.ezDzCv6, 1.0f)));
                        }
                        set = pCMOplmOO;
                        eyVXRY = eyVXRY15;
                        eyVXRY6 = eyVXRY16;
                        tXEfk3 = tXEfk33;
                        eyVXRY3 = eyVXRY17;
                        eyVXRY14 = eyVXRY18;
                        eyVXRY7 = eyVXRY9;
                        f2 = f4;
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    eyVXRY5 = eyVXRY10;
                    pCMOplmOO.add(leofs2qqn3);
                    set = pCMOplmOO;
                    eyVXRY7 = eyVXRY9;
                    eyVXRY6 = eyVXRY2;
                    eyVXRY10 = eyVXRY5;
                    f2 = f4;
                    eyVXRY14 = eyVXRY4;
                    pCMOplmOO = set;
                    valueOf = f2;
                    eyVXRY11 = eyVXRY;
                    tXEfk32 = tXEfk3;
                    str9 = str3;
                    xqhpxJYiZ2 = xqhpxJYiZ;
                    arrayList2 = arrayList4;
                    eyVXRY9 = eyVXRY7;
                    linkedHashMap = linkedHashMap2;
                    bNXrt6Nsd = null;
                    eyVXRY12 = eyVXRY6;
                    eyVXRY13 = eyVXRY3;
                case 3581:
                    if (!lowerCase.equals("pm")) {
                        eyVXRY = eyVXRY15;
                        eyVXRY2 = eyVXRY16;
                        tXEfk3 = tXEfk33;
                        eyVXRY3 = eyVXRY17;
                        eyVXRY4 = eyVXRY18;
                        eyVXRY5 = eyVXRY10;
                        pCMOplmOO.add(leofs2qqn3);
                        set = pCMOplmOO;
                        eyVXRY7 = eyVXRY9;
                        eyVXRY6 = eyVXRY2;
                        eyVXRY10 = eyVXRY5;
                        f2 = f4;
                        eyVXRY14 = eyVXRY4;
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                    if (eyVXRY9.ADIKda != null) {
                        Analytics_hLre3N.wZgCypW(str3);
                        return bNXrt6Nsd;
                    }
                    ArrayList UgSSdblux2 = UgSSdblux(BVWVeKmIb.ICM9sxe(arrayList, 1));
                    ?? r02 = UgSSdblux2 != null ? (Float) BVWVeKmIb.mGCpGuKJ(UgSSdblux2) : bNXrt6Nsd;
                    if (r02 == 0) {
                        pCMOplmOO.add(leofs2qqn3);
                    } else {
                        ((Map) eyVXRY10.ADIKda).put(lowerCase.equals("UI_pr") ? "roughnessFactor" : "metallicFactor", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(r02.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f)));
                        if (lowerCase.equals("UI_pr")) {
                            Ads_z = true;
                            str9 = str3;
                            xqhpxJYiZ2 = xqhpxJYiZ;
                            arrayList2 = arrayList4;
                            eyVXRY11 = eyVXRY15;
                            eyVXRY12 = eyVXRY16;
                            tXEfk32 = tXEfk33;
                            eyVXRY13 = eyVXRY17;
                            eyVXRY14 = eyVXRY18;
                            linkedHashMap = linkedHashMap2;
                            valueOf = f4;
                        }
                    }
                    set = pCMOplmOO;
                    eyVXRY = eyVXRY15;
                    eyVXRY6 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    eyVXRY3 = eyVXRY17;
                    eyVXRY14 = eyVXRY18;
                    eyVXRY7 = eyVXRY9;
                    f2 = f4;
                    pCMOplmOO = set;
                    valueOf = f2;
                    eyVXRY11 = eyVXRY;
                    tXEfk32 = tXEfk3;
                    str9 = str3;
                    xqhpxJYiZ2 = xqhpxJYiZ;
                    arrayList2 = arrayList4;
                    eyVXRY9 = eyVXRY7;
                    linkedHashMap = linkedHashMap2;
                    bNXrt6Nsd = null;
                    eyVXRY12 = eyVXRY6;
                    eyVXRY13 = eyVXRY3;
                case 3586:
                    if (!lowerCase.equals("UI_pr")) {
                        eyVXRY = eyVXRY15;
                        eyVXRY2 = eyVXRY16;
                        tXEfk3 = tXEfk33;
                        eyVXRY3 = eyVXRY17;
                        eyVXRY4 = eyVXRY18;
                        eyVXRY5 = eyVXRY10;
                        pCMOplmOO.add(leofs2qqn3);
                        set = pCMOplmOO;
                        eyVXRY7 = eyVXRY9;
                        eyVXRY6 = eyVXRY2;
                        eyVXRY10 = eyVXRY5;
                        f2 = f4;
                        eyVXRY14 = eyVXRY4;
                        pCMOplmOO = set;
                        valueOf = f2;
                        eyVXRY11 = eyVXRY;
                        tXEfk32 = tXEfk3;
                        str9 = str3;
                        xqhpxJYiZ2 = xqhpxJYiZ;
                        arrayList2 = arrayList4;
                        eyVXRY9 = eyVXRY7;
                        linkedHashMap = linkedHashMap2;
                        bNXrt6Nsd = null;
                        eyVXRY12 = eyVXRY6;
                        eyVXRY13 = eyVXRY3;
                    }
                    if (eyVXRY9.ADIKda != null) {
                    }
                    break;
                case 3710:
                    break;
                case 3035446:
                    break;
                case 3387324:
                    break;
                case 103664193:
                    break;
                case 178544185:
                    break;
                default:
                    eyVXRY = eyVXRY15;
                    eyVXRY2 = eyVXRY16;
                    tXEfk3 = tXEfk33;
                    eyVXRY3 = eyVXRY17;
                    eyVXRY4 = eyVXRY18;
                    eyVXRY5 = eyVXRY10;
                    pCMOplmOO.add(leofs2qqn3);
                    set = pCMOplmOO;
                    eyVXRY7 = eyVXRY9;
                    eyVXRY6 = eyVXRY2;
                    eyVXRY10 = eyVXRY5;
                    f2 = f4;
                    eyVXRY14 = eyVXRY4;
                    pCMOplmOO = set;
                    valueOf = f2;
                    eyVXRY11 = eyVXRY;
                    tXEfk32 = tXEfk3;
                    str9 = str3;
                    xqhpxJYiZ2 = xqhpxJYiZ;
                    arrayList2 = arrayList4;
                    eyVXRY9 = eyVXRY7;
                    linkedHashMap = linkedHashMap2;
                    bNXrt6Nsd = null;
                    eyVXRY12 = eyVXRY6;
                    eyVXRY13 = eyVXRY3;
            }
        }
        Set set3 = pCMOplmOO;
        String str12 = str9;
        l844Z(eyVXRY9, arrayList2, eyVXRY11, eyVXRY12, eyVXRY10, tXEfk32, eyVXRY13, eyVXRY14, linkedHashMap);
        if (!arrayList2.isEmpty()) {
            return new BNXrt6Nsd(arrayList2, P70L5.WfEYtijf(linkedHashMap), set3);
        }
        Analytics_hLre3N.wZgCypW(str12);
        return bNXrt6Nsd;
    }

    public static final ArrayList whjgU(DataModel_xFIPftT xfipftt, List list, int i) {
        Float YjE2wtb2;
        ArrayList arrayList = new ArrayList();
        while (arrayList.size() < i && xfipftt.ADIKda < list.size() - 1 && (YjE2wtb2 = HmzFimK.YjE2wtb2(((R9L5E) list.get(xfipftt.ADIKda)).ezDzCv6())) != null) {
            if (Math.abs(YjE2wtb2.floatValue()) > Float.MAX_VALUE) {
                YjE2wtb2 = null;
            }
            if (YjE2wtb2 == null) {
                break;
            }
            arrayList.add(YjE2wtb2);
            xfipftt.ADIKda++;
        }
        if (arrayList.size() >= 1) {
            return arrayList;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }
}
