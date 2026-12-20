package defpackage;

import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class MLInfer_uQWw0DwbQ {
    public static final Set f6rOkeW = MediaCodec_L8WylxF6.v1apS("json", "frag", "png", "txt");
    public static final List whjgU = oq9Xze3p.w1oFEcp8("Blur", "Warna", "Stilisasi", "Distorsi", "Gerak", "Generator", "Keying", "Transisi");
    public static final DataModel_eQlr9C ezDzCv6 = new DataModel_eQlr9C("^[a-z0-9]+(\\.[a-z0-9_-]+){1,4}$");
    public static final DataModel_eQlr9C ul9uLJUM = new DataModel_eQlr9C("^[a-z0-9][a-z0-9_-]{0,31}$");
    public static final DataModel_eQlr9C l844Z = new DataModel_eQlr9C("^[a-zA-Z][a-zA-Z0-9]{0,31}$");

    public static final int ezDzCv6(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0689 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x068a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0364 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0374 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x035c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f6rOkeW(u4c2o5s u4c2o5sVar, String str, String str2, String str3, HashMap hashMap, ArrayList arrayList) {
        int i;
        boolean Ads_z;
        int size;
        int i2;
        int i3;
        int i4;
        Double d;
        Integer num;
        String str4;
        int intValue;
        int i5;
        Iterator it;
        Iterator it2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i6;
        int intValue2;
        u4c2o5s u4c2o5sVar2 = u4c2o5sVar;
        String str10 = u4c2o5sVar2.f6rOkeW;
        String str11 = u4c2o5sVar2.ezDzCv6;
        List<MASAH> list = u4c2o5sVar2.ul9uLJUM;
        ArrayList arrayList2 = u4c2o5sVar2.pCMOplmOO;
        String str12 = "'";
        if (!str10.equals(str)) {
            arrayList.add(new rZajfrK("effect.id", cJndfciT.qLct9R1Ik("id '", str10, "' must equal the folder name '", str, "'"), 8, str3));
        }
        if (FrFCZD.M2b6zB(u4c2o5sVar2.whjgU)) {
            x81uH1X.rj2oTU("effect.name", "name must not be empty", str3, 8, arrayList);
        }
        List list2 = whjgU;
        if (!list2.contains(str11)) {
            arrayList.add(new rZajfrK("effect.category", H6OWkXZ5h.rj2oTU("category '", str11, "' Net_is not one Ads_of ", BVWVeKmIb.RB9Whqf(list2, null, null, null, null, 63)), 8, str3));
        }
        if (list.size() > 40) {
            x81uH1X.rj2oTU("param.count", "more than 40 parameters", str3, 8, arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MASAH masah : list) {
            String str13 = masah.f6rOkeW;
            if (!l844Z.ul9uLJUM(str13)) {
                arrayList.add(new rZajfrK("param.id", H6OWkXZ5h.VqSO4Lt("parameter id '", str13, "' must be a letter followed by letters or digits (max 32)"), 8, str3));
            } else if (linkedHashMap.put(str13, masah) != null) {
                arrayList.add(new rZajfrK("param.duplicate", H6OWkXZ5h.VqSO4Lt("parameter id '", str13, "' Net_is used twice"), 8, str3));
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            MASAH masah2 = (MASAH) it3.next();
            String str14 = masah2.f6rOkeW;
            List list3 = masah2.LyrUgTu;
            String str15 = masah2.yzolvGg;
            Double d2 = masah2.ul9uLJUM;
            Iterator it4 = it3;
            String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("parameter '", str14, str12);
            String str16 = masah2.ezDzCv6;
            int hashCode = str16.hashCode();
            ArrayList arrayList3 = arrayList2;
            if (hashCode != -1361224287) {
                if (hashCode != -908189716) {
                    if (hashCode == 3029738 && str16.equals("bool")) {
                        if (d2 != null) {
                            double doubleValue = d2.doubleValue();
                            if (doubleValue != 0.0d && doubleValue != 1.0d) {
                                arrayList.add(new rZajfrK("param.default", VqSO4Lt.concat(" (bool) default must be 0 or 1"), 8, str3));
                            }
                        }
                        str5 = str12;
                        str6 = str15;
                        str7 = masah2.QVd7WzeM;
                        if (str7 != null) {
                            MASAH masah3 = (MASAH) linkedHashMap.get(str7);
                            if (!EffectDef_kpF3wsvz.efpUr(masah3 != null ? masah3.ezDzCv6 : null, "bool")) {
                                arrayList.add(new rZajfrK("param.ref", cJndfciT.VqSO4Lt(VqSO4Lt, " hiddenWhenOn '", str7, "' Net_is not a bool parameter"), 8, str3));
                            }
                        }
                        if (str6 != null) {
                            str9 = str6;
                            MASAH masah4 = (MASAH) linkedHashMap.get(str9);
                            if (EffectDef_kpF3wsvz.efpUr(masah4 != null ? masah4.ezDzCv6 : null, "choice")) {
                                List list4 = masah4.wZgCypW;
                                int size2 = list4 != null ? list4.size() : 0;
                                if (list3 != null && !list3.isEmpty()) {
                                    if (!list3.isEmpty()) {
                                        Iterator it5 = list3.iterator();
                                        while (it5.hasNext()) {
                                            int intValue3 = ((Number) it5.next()).intValue();
                                            if (intValue3 < 0 || intValue3 >= size2) {
                                                str8 = str5;
                                                i6 = 8;
                                                arrayList.add(new rZajfrK("param.ref", cJndfciT.VqSO4Lt(VqSO4Lt, " shownForValues must be option indices Ads_of '", str9, str8), 8, str3));
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    str8 = str5;
                                    i6 = 8;
                                    arrayList.add(new rZajfrK("param.ref", VqSO4Lt.concat(" shownForChoice needs shownForValues"), 8, str3));
                                }
                                if (list3 != null && str9 == null) {
                                    arrayList.add(new rZajfrK("param.ref", VqSO4Lt.concat(" shownForValues needs shownForChoice"), i6, str3));
                                }
                                u4c2o5sVar2 = u4c2o5sVar;
                                str12 = str8;
                                it3 = it4;
                                arrayList2 = arrayList3;
                            } else {
                                arrayList.add(new rZajfrK("param.ref", cJndfciT.VqSO4Lt(VqSO4Lt, " shownForChoice '", str9, "' Net_is not a choice parameter"), 8, str3));
                            }
                            str8 = str5;
                        } else {
                            str8 = str5;
                            str9 = str6;
                        }
                        i6 = 8;
                        if (list3 != null) {
                            arrayList.add(new rZajfrK("param.ref", VqSO4Lt.concat(" shownForValues needs shownForChoice"), i6, str3));
                        }
                        u4c2o5sVar2 = u4c2o5sVar;
                        str12 = str8;
                        it3 = it4;
                        arrayList2 = arrayList3;
                    }
                    str5 = str12;
                    str6 = str15;
                } else {
                    if (str16.equals("scalar")) {
                        Double d3 = masah2.l844Z;
                        Double d4 = masah2.UgSSdblux;
                        if (d3 == null || d4 == null || d2 == null) {
                            str5 = str12;
                            str6 = str15;
                            arrayList.add(new rZajfrK("param.range", VqSO4Lt.concat(" needs default, min and max"), 8, str3));
                        } else {
                            if (d3.doubleValue() > d4.doubleValue()) {
                                str5 = str12;
                                str6 = str15;
                                arrayList.add(new rZajfrK("param.range", VqSO4Lt.concat(" has min above max"), 8, str3));
                            } else {
                                str5 = str12;
                                str6 = str15;
                            }
                            if (d2.doubleValue() < d3.doubleValue() || d2.doubleValue() > d4.doubleValue()) {
                                arrayList.add(new rZajfrK("param.default", VqSO4Lt + " default " + d2 + " Net_is outside [" + d3 + ", " + d4 + "]", 8, str3));
                            }
                        }
                        Double d5 = masah2.HFMOOd6dn;
                        if (d5 != null && d5.doubleValue() <= 0.0d) {
                            arrayList.add(new rZajfrK("param.displayScale", VqSO4Lt.concat(" displayScale must be greater than 0"), 8, str3));
                        }
                        Integer num2 = masah2.pCMOplmOO;
                        if (num2 != null && ((intValue2 = num2.intValue()) < 0 || intValue2 > 6)) {
                            arrayList.add(new rZajfrK("param.decimals", VqSO4Lt.concat(" decimals must be 0..6"), 8, str3));
                        }
                        str7 = masah2.QVd7WzeM;
                        if (str7 != null) {
                        }
                        if (str6 != null) {
                        }
                        i6 = 8;
                        if (list3 != null) {
                        }
                        u4c2o5sVar2 = u4c2o5sVar;
                        str12 = str8;
                        it3 = it4;
                        arrayList2 = arrayList3;
                    }
                    str5 = str12;
                    str6 = str15;
                }
                arrayList.add(new rZajfrK("param.type", cJndfciT.VqSO4Lt(VqSO4Lt, " has unknown type '", str16, "' (scalar, bool or choice)"), 8, str3));
                str7 = masah2.QVd7WzeM;
                if (str7 != null) {
                }
                if (str6 != null) {
                }
                i6 = 8;
                if (list3 != null) {
                }
                u4c2o5sVar2 = u4c2o5sVar;
                str12 = str8;
                it3 = it4;
                arrayList2 = arrayList3;
            } else {
                str5 = str12;
                str6 = str15;
                if (str16.equals("choice")) {
                    List list5 = masah2.wZgCypW;
                    if (list5 == null || list5.size() < 2) {
                        arrayList.add(new rZajfrK("param.choice", VqSO4Lt.concat(" (choice) needs at least 2 options"), 8, str3));
                    } else {
                        if (!list5.isEmpty()) {
                            Iterator it6 = list5.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    break;
                                }
                                if (FrFCZD.M2b6zB((String) it6.next())) {
                                    arrayList.add(new rZajfrK("param.choice", VqSO4Lt.concat(" has an empty option label"), 8, str3));
                                    break;
                                }
                            }
                        }
                        if (d2 != null) {
                            double doubleValue2 = d2.doubleValue();
                            if (doubleValue2 != Math.floor(doubleValue2) || doubleValue2 < 0.0d || doubleValue2 >= list5.size()) {
                                arrayList.add(new rZajfrK("param.default", H6OWkXZ5h.K9OlLG(VqSO4Lt, " default must be an option index 0..", list5.size() - 1), 8, str3));
                            }
                        }
                    }
                    str7 = masah2.QVd7WzeM;
                    if (str7 != null) {
                    }
                    if (str6 != null) {
                    }
                    i6 = 8;
                    if (list3 != null) {
                    }
                    u4c2o5sVar2 = u4c2o5sVar;
                    str12 = str8;
                    it3 = it4;
                    arrayList2 = arrayList3;
                }
                arrayList.add(new rZajfrK("param.type", cJndfciT.VqSO4Lt(VqSO4Lt, " has unknown type '", str16, "' (scalar, bool or choice)"), 8, str3));
                str7 = masah2.QVd7WzeM;
                if (str7 != null) {
                }
                if (str6 != null) {
                }
                i6 = 8;
                if (list3 != null) {
                }
                u4c2o5sVar2 = u4c2o5sVar;
                str12 = str8;
                it3 = it4;
                arrayList2 = arrayList3;
            }
        }
        ArrayList arrayList4 = arrayList2;
        String str17 = str12;
        Iterator it7 = u4c2o5sVar2.l844Z.iterator();
        while (it7.hasNext()) {
            UcT5p ucT5p = (UcT5p) it7.next();
            String str18 = ucT5p.whjgU;
            String str19 = ucT5p.f6rOkeW;
            Iterator it8 = oq9Xze3p.w1oFEcp8(str18, ucT5p.ezDzCv6, ucT5p.ul9uLJUM).iterator();
            while (true) {
                it2 = it7;
                if (!it8.hasNext()) {
                    break;
                }
                String str20 = (String) it8.next();
                Iterator it9 = it8;
                MASAH masah5 = (MASAH) linkedHashMap.get(str20);
                if (!EffectDef_kpF3wsvz.efpUr(masah5 != null ? masah5.ezDzCv6 : null, "scalar")) {
                    arrayList.add(new rZajfrK("color.ref", cJndfciT.qLct9R1Ik("color '", str19, "' refers to '", str20, "', which Net_is not a scalar parameter"), 8, str3));
                }
                it7 = it2;
                it8 = it9;
            }
            String str21 = ucT5p.l844Z;
            if (str21 != null) {
                MASAH masah6 = (MASAH) linkedHashMap.get(str21);
                if (!EffectDef_kpF3wsvz.efpUr(masah6 != null ? masah6.ezDzCv6 : null, "bool")) {
                    arrayList.add(new rZajfrK("color.ref", cJndfciT.qLct9R1Ik("color '", str19, "' enabled switch '", str21, "' Net_is not a bool parameter"), 8, str3));
                }
            }
            it7 = it2;
        }
        Iterator it10 = u4c2o5sVar2.UgSSdblux.iterator();
        while (it10.hasNext()) {
            tsZh3VErl tszh3verl = (tsZh3VErl) it10.next();
            ArrayList krCyMP = vgE25n5N.krCyMP(new String[]{tszh3verl.whjgU, tszh3verl.ezDzCv6, tszh3verl.ul9uLJUM});
            int size3 = krCyMP.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj = krCyMP.get(i7);
                i7++;
                String str22 = (String) obj;
                MASAH masah7 = (MASAH) linkedHashMap.get(str22);
                if (EffectDef_kpF3wsvz.efpUr(masah7 != null ? masah7.ezDzCv6 : null, "scalar")) {
                    it = it10;
                } else {
                    it = it10;
                    arrayList.add(new rZajfrK("point.ref", cJndfciT.qLct9R1Ik("point '", tszh3verl.f6rOkeW, "' refers to '", str22, "', which Net_is not a scalar parameter"), 8, str3));
                }
                it10 = it;
            }
        }
        HashSet hashSet = new HashSet();
        for (Lv4ZWhjiB lv4ZWhjiB : u4c2o5sVar2.HFMOOd6dn) {
            String str23 = lv4ZWhjiB.f6rOkeW;
            if (FrFCZD.M2b6zB(str23) || !hashSet.add(str23)) {
                i5 = 8;
                arrayList.add(new rZajfrK("preset.id", H6OWkXZ5h.VqSO4Lt("preset ids must be unique and non-empty ('", str23, "')"), 8, str3));
            } else {
                i5 = 8;
            }
            if (FrFCZD.M2b6zB(lv4ZWhjiB.whjgU)) {
                arrayList.add(new rZajfrK("preset.label", H6OWkXZ5h.VqSO4Lt("preset '", str23, "' has Ads_no label"), i5, str3));
            }
            whjgU(lv4ZWhjiB.ezDzCv6, H6OWkXZ5h.VqSO4Lt("preset '", str23, str17), linkedHashMap, str3, arrayList);
        }
        whjgU(u4c2o5sVar2.ADIKda, "newInstanceValues", linkedHashMap, str3, arrayList);
        whjgU(u4c2o5sVar2.AAWjF6fH, "thumbnailValues", linkedHashMap, str3, arrayList);
        String str24 = u4c2o5sVar2.QVd7WzeM;
        if (str24 != null && !str24.equals("full") && !str24.equals("split")) {
            x81uH1X.rj2oTU("effect.thumbnailStyle", "thumbnailStyle must be 'full' or 'split'", str3, 8, arrayList);
        }
        Double d6 = u4c2o5sVar2.ETXmI;
        if (d6 != null) {
            double doubleValue3 = d6.doubleValue();
            if (doubleValue3 < 0.0d || doubleValue3 >= 0.5d) {
                i = 8;
                x81uH1X.rj2oTU("effect.thumbnailInset", "thumbnailInset must be in [0, 0.5)", str3, 8, arrayList);
                if (arrayList4.isEmpty()) {
                    x81uH1X.rj2oTU("pass.count", "at least one pass Net_is required", str3, i, arrayList);
                }
                if (arrayList4.size() > i) {
                    x81uH1X.rj2oTU("pass.count", "more than 8 passes", str3, i, arrayList);
                }
                ArrayList arrayList5 = new ArrayList();
                Ads_z = arrayList4.isEmpty() && arrayList4.size() <= i;
                size = arrayList4.size();
                int Ads_i8 = 0;
                i2 = 0;
                while (i2 < size) {
                    ArrayList arrayList6 = arrayList4;
                    Object obj2 = arrayList6.get(i2);
                    int UI_i9 = i2 + 1;
                    int i10 = Ads_i8 + 1;
                    if (Ads_i8 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    JwzOHoI jwzOHoI = (JwzOHoI) obj2;
                    String str25 = jwzOHoI.f6rOkeW;
                    if (str25.length() == 0 || FrFCZD.EdgpIq(str25, '/') || !T2AXuk0.BeCsUfuE(str25, ".frag", false)) {
                        i3 = size;
                        i4 = UI_i9;
                        arrayList.add(new rZajfrK("pass.shader", "pass " + Ads_i8 + " shader '" + str25 + "' must be a .frag file name inside " + str2, 8, str3));
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        i3 = size;
                        sb.append("/");
                        sb.append(str25);
                        i4 = UI_i9;
                        GSvX4M34i gSvX4M34i = (GSvX4M34i) hashMap.get(sb.toString());
                        if (gSvX4M34i == null) {
                            StringBuilder sb2 = new StringBuilder("pass ");
                            sb2.append(Ads_i8);
                            sb2.append(" shader ");
                            sb2.append(str2);
                            sb2.append("/");
                            arrayList.add(new rZajfrK("pass.shader", H6OWkXZ5h.rGxYDgGQl(str25, " Net_is missing", sb2), 8, str3));
                        } else {
                            arrayList5.add(gSvX4M34i);
                            d = jwzOHoI.whjgU;
                            if (d != null) {
                                double doubleValue4 = d.doubleValue();
                                double d7 = 1.0d;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= 9) {
                                        arrayList.add(new rZajfrK("pass.scale", lwH0w.ADIKda(Ads_i8, "pass ", " scale must be 1, 1/2, 1/4 … 1/256"), 8, str3));
                                        break;
                                    }
                                    if (doubleValue4 == d7) {
                                        break;
                                    }
                                    d7 /= 2.0d;
                                    i11++;
                                }
                            }
                            num = jwzOHoI.ezDzCv6;
                            if (num != null && ((intValue = num.intValue()) < 0 || intValue >= Ads_i8)) {
                                arrayList.add(new rZajfrK("pass.prevPass", lwH0w.yzolvGg("pass ", " prevPass must be an earlier pass index (0..", Ads_i8, ")", Ads_i8 - 1), 8, str3));
                            }
                            str4 = jwzOHoI.UgSSdblux;
                            if (str4 == null && !linkedHashMap.containsKey(str4)) {
                                arrayList.add(new rZajfrK("pass.ref", "pass " + Ads_i8 + " requiredParam '" + str4 + "' Net_is not a parameter", 8, str3));
                            }
                            size = i3;
                            i2 = i4;
                            arrayList4 = arrayList6;
                            Ads_i8 = i10;
                        }
                    }
                    Ads_z = false;
                    d = jwzOHoI.whjgU;
                    if (d != null) {
                    }
                    num = jwzOHoI.ezDzCv6;
                    if (num != null) {
                        arrayList.add(new rZajfrK("pass.prevPass", lwH0w.yzolvGg("pass ", " prevPass must be an earlier pass index (0..", Ads_i8, ")", Ads_i8 - 1), 8, str3));
                    }
                    str4 = jwzOHoI.UgSSdblux;
                    if (str4 == null) {
                    }
                    size = i3;
                    i2 = i4;
                    arrayList4 = arrayList6;
                    Ads_i8 = i10;
                }
                if (Ads_z) {
                    return null;
                }
                return arrayList5;
            }
        }
        i = 8;
        if (arrayList4.isEmpty()) {
        }
        if (arrayList4.size() > i) {
        }
        ArrayList arrayList52 = new ArrayList();
        if (arrayList4.isEmpty()) {
        }
        size = arrayList4.size();
        int i82 = 0;
        i2 = 0;
        while (i2 < size) {
        }
        if (Ads_z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x04ad, code lost:
    
        if (r5.intValue() > 0) goto L198;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_BwRocq ul9uLJUM(List list) {
        String str;
        A8RNJK a8rnjk;
        String str2;
        String str3;
        List list2;
        char c;
        int i;
        String str4;
        DataModel_eQlr9C eqlr9c;
        String str5;
        String str6;
        String str7;
        String str8;
        List list3;
        String str9;
        String str10;
        String str11;
        String str12;
        DataModel_eQlr9C eqlr9c2;
        HashMap hashMap;
        String str13;
        String str14;
        Map map;
        String str15;
        A8RNJK a8rnjk2;
        String str16;
        String str17;
        String str18;
        int i2;
        u4c2o5s u4c2o5sVar;
        String str19;
        uPO8W upo8w;
        uPO8W upo8w2;
        DataModel_yluye yluyeVar;
        List list4;
        String str20;
        String str21;
        String str22;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        V1flrAY6 v1flrAY6 = null;
        if (list.size() > 64) {
            x81uH1X.rj2oTU("zip.too_many_entries", "more than 64 entries", null, 12, arrayList3);
        }
        long j = 0;
        while (list.iterator().hasNext()) {
            j += ((GSvX4M34i) r1.next()).whjgU.length;
        }
        if (j > 8388608) {
            x81uH1X.rj2oTU("zip.too_large_extracted", "more than 8 MB when extracted", null, 12, arrayList3);
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (true) {
            str = "/";
            boolean Ads_z = true;
            if (!it.hasNext()) {
                break;
            }
            GSvX4M34i gSvX4M34i = (GSvX4M34i) it.next();
            String str23 = gSvX4M34i.f6rOkeW;
            String str24 = gSvX4M34i.f6rOkeW;
            if (!hashSet.add(str23)) {
                x81uH1X.rj2oTU("zip.duplicate_entry", "entry name appears twice", str24, 8, arrayList3);
            }
            str24.getClass();
            if (str24.length() == 0) {
                str21 = "empty entry name";
            } else if (str24.length() > 200) {
                str21 = "entry name longer than 200 characters";
            } else {
                for (int i3 = 0; i3 < str24.length(); i3++) {
                    char charAt = str24.charAt(i3);
                    if (EffectDef_kpF3wsvz.rDKpR1(charAt, 32) < 0 || charAt > '~') {
                        str21 = "entry name must be printable ASCII";
                        break;
                    }
                }
                if (FrFCZD.EdgpIq(str24, '\\')) {
                    str21 = "backslashes are not allowed in entry names";
                } else if (str24.startsWith("/")) {
                    str21 = "absolute paths are not allowed";
                } else if (FrFCZD.EdgpIq(str24, ':')) {
                    str21 = "':' Net_is not allowed in entry names";
                } else if (T2AXuk0.BeCsUfuE(str24, "/", false)) {
                    str21 = "directory entries are not allowed";
                } else {
                    Iterator it2 = FrFCZD.vMWSEP5G(str24, new char[]{'/'}).iterator();
                    do {
                        if (!it2.hasNext()) {
                            str21 = null;
                            break;
                        }
                        str22 = (String) it2.next();
                        if (str22.length() == 0) {
                            str21 = "empty path segment";
                            break;
                        }
                        if (str22.equals(".")) {
                            break;
                        }
                    } while (!str22.equals(".."));
                    str21 = "'.' and '..' path segments are not allowed";
                }
            }
            if (str21 != null) {
                x81uH1X.rj2oTU("zip.unsafe_path", str21, str24, 8, arrayList3);
            } else {
                str24.getClass();
                if (!str24.equals("META-INF/KFSIGNED") && !str24.equals("META-INF/KFSIG")) {
                    String qKXwb9 = FrFCZD.qKXwb9(str24, '/', str24);
                    int OR3ZV9Ue = FrFCZD.OR3ZV9Ue(qKXwb9, '.');
                    if (OR3ZV9Ue <= 0) {
                        Ads_z = false;
                    } else {
                        String lowerCase = qKXwb9.substring(OR3ZV9Ue + 1).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        Ads_z = f6rOkeW.contains(lowerCase);
                    }
                }
                if (!Ads_z) {
                    x81uH1X.rj2oTU("zip.extension", "only .json, .frag, .png and .txt files are allowed", str24, 8, arrayList3);
                }
            }
        }
        kD6XDyk.rinpGNjq6(arrayList3, arrayList);
        HashMap hashMap2 = new HashMap();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            GSvX4M34i gSvX4M34i2 = (GSvX4M34i) it3.next();
            if (!hashMap2.containsKey(gSvX4M34i2.f6rOkeW)) {
                hashMap2.put(gSvX4M34i2.f6rOkeW, gSvX4M34i2);
            }
        }
        GSvX4M34i gSvX4M34i3 = (GSvX4M34i) hashMap2.get("manifest.json");
        List list5 = iSrlW8ZYG.ADIKda;
        if (gSvX4M34i3 == null) {
            arrayList.add(new rZajfrK("manifest.missing", "manifest.json Net_is missing", 8, "manifest.json"));
            return new PoseTrack_BwRocq((Object) null, list5, arrayList, arrayList2);
        }
        DataModel_yluye rDKpR1 = EffectDef_rFNUJbAal.rDKpR1(new String(gSvX4M34i3.whjgU, ePEtAg9.f6rOkeW), "manifest.json");
        Object obj = rDKpR1.ADIKda;
        rZajfrK rzajfrk = (rZajfrK) rDKpR1.AAWjF6fH;
        if (rzajfrk != null) {
            arrayList.add(rzajfrk);
            return new PoseTrack_BwRocq((Object) null, list5, arrayList, arrayList2);
        }
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 == null) {
            arrayList.add(new rZajfrK("manifest".concat(".field"), "the top level must be a JSON object", 8, "manifest.json"));
            str3 = "the top level must be a JSON object";
            str2 = ".field";
            list2 = list5;
            a8rnjk = null;
        } else {
            str2 = ".field";
            str3 = "the top level must be a JSON object";
            list2 = list5;
            a8rnjk = new A8RNJK(map2, "manifest.json", "manifest", arrayList, "");
        }
        String str25 = "name";
        if (a8rnjk == null) {
            c = '\f';
        } else {
            Integer whjgU2 = a8rnjk.whjgU("format", true);
            Integer whjgU3 = a8rnjk.whjgU("api", true);
            String pCMOplmOO = a8rnjk.pCMOplmOO("id", true);
            String pCMOplmOO2 = a8rnjk.pCMOplmOO("name", true);
            String pCMOplmOO3 = a8rnjk.pCMOplmOO(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, true);
            Integer whjgU4 = a8rnjk.whjgU("versionCode", true);
            String pCMOplmOO4 = a8rnjk.pCMOplmOO("author", false);
            String str26 = pCMOplmOO4 == null ? "" : pCMOplmOO4;
            String pCMOplmOO5 = a8rnjk.pCMOplmOO("description", false);
            String str27 = pCMOplmOO5 == null ? "" : pCMOplmOO5;
            String pCMOplmOO6 = a8rnjk.pCMOplmOO("license", false);
            c = '\f';
            List list6 = (List) a8rnjk.HFMOOd6dn("effects", true, "a list Ads_of strings", new KdoVZ(12));
            if (a8rnjk.UgSSdblux) {
                v1flrAY6 = null;
            } else {
                whjgU2.getClass();
                int intValue = whjgU2.intValue();
                whjgU3.getClass();
                int intValue2 = whjgU3.intValue();
                pCMOplmOO.getClass();
                pCMOplmOO2.getClass();
                pCMOplmOO3.getClass();
                whjgU4.getClass();
                int intValue3 = whjgU4.intValue();
                list6.getClass();
                v1flrAY6 = new V1flrAY6(intValue, intValue2, pCMOplmOO, pCMOplmOO2, pCMOplmOO3, intValue3, str26, str27, pCMOplmOO6, list6);
            }
        }
        if (v1flrAY6 == null) {
            return new PoseTrack_BwRocq((Object) null, list2, arrayList, arrayList2);
        }
        String str28 = v1flrAY6.ezDzCv6;
        List list7 = v1flrAY6.AAWjF6fH;
        int i4 = v1flrAY6.f6rOkeW;
        if (i4 < 1 || i4 > 1) {
            arrayList.add(new rZajfrK("manifest.format", lwH0w.ADIKda(i4, "format ", " Net_is not supported by this version Ads_of Keyflow (update Keyflow)"), 8, "manifest.json"));
        }
        int i5 = v1flrAY6.whjgU;
        if (i5 < 1 || i5 > 1) {
            i = 8;
            arrayList.add(new rZajfrK("manifest.api", lwH0w.ADIKda(i5, "api ", " Net_is not supported by this version Ads_of Keyflow (update Keyflow)"), 8, "manifest.json"));
        } else {
            i = 8;
        }
        if (!ezDzCv6.ul9uLJUM(str28)) {
            x81uH1X.rj2oTU("manifest.id", "id must look like 'author.pack' (lower-case letters, digits, '.', '_', '-'; 2 to 5 dot-separated parts)", "manifest.json", i, arrayList);
        }
        if (FrFCZD.M2b6zB(v1flrAY6.ul9uLJUM)) {
            x81uH1X.rj2oTU("manifest.name", "name must not be empty", "manifest.json", i, arrayList);
        }
        if (FrFCZD.M2b6zB(v1flrAY6.l844Z)) {
            x81uH1X.rj2oTU("manifest.version", "version must not be empty", "manifest.json", i, arrayList);
        }
        if (v1flrAY6.UgSSdblux < 1) {
            x81uH1X.rj2oTU("manifest.versionCode", "versionCode must be a positive whole number", "manifest.json", i, arrayList);
        }
        if (list7.isEmpty()) {
            x81uH1X.rj2oTU("manifest.effects", "effects must list at least one effect", "manifest.json", i, arrayList);
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = list7.iterator();
        while (true) {
            boolean hasNext = it4.hasNext();
            str4 = "effect '";
            Iterator it5 = it4;
            eqlr9c = ul9uLJUM;
            if (!hasNext) {
                break;
            }
            String str29 = (String) it5.next();
            if (eqlr9c.ul9uLJUM(str29)) {
                list4 = list7;
                if (!hashSet2.add(str29)) {
                    str20 = str25;
                    arrayList.add(new rZajfrK("manifest.effects", H6OWkXZ5h.VqSO4Lt("effect '", str29, "' Net_is listed twice"), 8, "manifest.json"));
                    it4 = it5;
                    list7 = list4;
                    str25 = str20;
                }
            } else {
                list4 = list7;
                arrayList.add(new rZajfrK("manifest.effects", H6OWkXZ5h.VqSO4Lt("effect id '", str29, "' must be lower-case letters, digits, '_' or '-' (max 32)"), 8, "manifest.json"));
            }
            str20 = str25;
            it4 = it5;
            list7 = list4;
            str25 = str20;
        }
        List list8 = list7;
        String str30 = str25;
        Set keySet = hashMap2.keySet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = keySet.iterator();
        while (true) {
            str5 = "effects/";
            if (!it6.hasNext()) {
                break;
            }
            Object next = it6.next();
            Iterator it7 = it6;
            if (T2AXuk0.w1oFEcp8((String) next, "effects/")) {
                arrayList4.add(next);
            }
            it6 = it7;
        }
        String str31 = "id";
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
        int size = arrayList4.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList4.get(i6);
            i6++;
            ArrayList arrayList6 = arrayList4;
            String IlzY9q = FrFCZD.IlzY9q((String) obj2, "effects/");
            arrayList5.add(FrFCZD.RB9Whqf(IlzY9q, '/', IlzY9q));
            size = size;
            arrayList4 = arrayList6;
        }
        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList5));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : ChGta) {
            if (!hashSet2.contains((String) obj3)) {
                arrayList7.add(obj3);
            }
        }
        int size2 = arrayList7.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj4 = arrayList7.get(i7);
            i7++;
            arrayList2.add(new rZajfrK("manifest.effects_unlisted", H6OWkXZ5h.VqSO4Lt("effects/", (String) obj4, " Net_is not listed in the manifest and will be ignored"), 8, "manifest.json"));
            size2 = size2;
            arrayList7 = arrayList7;
        }
        GSvX4M34i gSvX4M34i4 = (GSvX4M34i) hashMap2.get("icon.png");
        if (gSvX4M34i4 != null) {
            String str32 = gSvX4M34i4.f6rOkeW;
            byte[] bArr = gSvX4M34i4.whjgU;
            if (bArr.length >= 24) {
                int Ads_i8 = 8;
                byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
                int UI_i9 = 0;
                while (true) {
                    if (UI_i9 < Ads_i8) {
                        if (bArr[UI_i9] != bArr2[UI_i9]) {
                            break;
                        }
                        UI_i9++;
                        Ads_i8 = 8;
                    } else if (bArr[c] == 73 && bArr[13] == 72 && bArr[14] == 68 && bArr[15] == 82) {
                        yluyeVar = new DataModel_yluye(Integer.valueOf(ezDzCv6(16, bArr)), Integer.valueOf(ezDzCv6(20, bArr)));
                    }
                }
            }
            yluyeVar = null;
            if (yluyeVar == null) {
                x81uH1X.rj2oTU("icon.format", "icon.png Net_is not a PNG file", str32, 8, arrayList);
            } else {
                Object obj5 = yluyeVar.AAWjF6fH;
                Object obj6 = yluyeVar.ADIKda;
                Number number = (Number) obj6;
                if (number.intValue() <= 256) {
                    Number number2 = (Number) obj5;
                    if (number2.intValue() <= 256) {
                        if (number.intValue() > 0) {
                        }
                    }
                }
                arrayList.add(new rZajfrK("icon.size", "icon.png Net_is " + obj6 + "×" + obj5 + "; the limit Net_is 256×256", 8, str32));
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (String str33 : BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(list8))) {
            if (eqlr9c.ul9uLJUM(str33)) {
                String concat = str5.concat(str33);
                String concat2 = concat.concat("/effect.json");
                GSvX4M34i gSvX4M34i5 = (GSvX4M34i) hashMap2.get(concat2);
                if (gSvX4M34i5 == null) {
                    arrayList.add(new rZajfrK("effect.missing", cJndfciT.qLct9R1Ik(str4, str33, "' Net_is listed in the manifest but ", concat2, " Net_is missing"), 8, concat2));
                } else {
                    DataModel_yluye rDKpR12 = EffectDef_rFNUJbAal.rDKpR1(new String(gSvX4M34i5.whjgU, ePEtAg9.f6rOkeW), concat2);
                    Object obj7 = rDKpR12.ADIKda;
                    rZajfrK rzajfrk2 = (rZajfrK) rDKpR12.AAWjF6fH;
                    if (rzajfrk2 != null) {
                        arrayList.add(rzajfrk2);
                    } else {
                        if (obj7 instanceof Map) {
                            map = (Map) obj7;
                            str14 = concat;
                        } else {
                            str14 = concat;
                            map = null;
                        }
                        if (map == null) {
                            String str34 = str2;
                            eqlr9c2 = eqlr9c;
                            list3 = list2;
                            String str35 = str3;
                            arrayList.add(new rZajfrK("effect".concat(str34), str35, 8, concat2));
                            str15 = str14;
                            str11 = str34;
                            str10 = str35;
                            str16 = str30;
                            a8rnjk2 = null;
                            str17 = str31;
                            str9 = str5;
                        } else {
                            list3 = list2;
                            String str36 = str2;
                            eqlr9c2 = eqlr9c;
                            String str37 = str3;
                            str15 = str14;
                            str11 = str36;
                            str10 = str37;
                            str16 = str30;
                            str17 = str31;
                            str9 = str5;
                            a8rnjk2 = new A8RNJK(map, concat2, "effect", arrayList, "");
                        }
                        if (a8rnjk2 == null) {
                            str18 = concat2;
                            u4c2o5sVar = null;
                            i2 = 0;
                        } else {
                            String pCMOplmOO7 = a8rnjk2.pCMOplmOO(str17, true);
                            String pCMOplmOO8 = a8rnjk2.pCMOplmOO(str16, true);
                            String pCMOplmOO9 = a8rnjk2.pCMOplmOO("category", true);
                            List UgSSdblux = a8rnjk2.UgSSdblux("params", false, new HGxwpu8(23));
                            List UgSSdblux2 = a8rnjk2.UgSSdblux("colors", false, new HGxwpu8(24));
                            List UgSSdblux3 = a8rnjk2.UgSSdblux("points", false, new HGxwpu8(25));
                            str18 = concat2;
                            List UgSSdblux4 = a8rnjk2.UgSSdblux("presets", false, new HGxwpu8(26));
                            ArrayList UgSSdblux5 = a8rnjk2.UgSSdblux("passes", true, new HGxwpu8(27));
                            i2 = 0;
                            Map l844Z2 = a8rnjk2.l844Z("newInstanceValues", false);
                            LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
                            Map map3 = l844Z2 == null ? lQieKsISC : l844Z2;
                            Map l844Z3 = a8rnjk2.l844Z("thumbnailValues", false);
                            Map map4 = l844Z3 == null ? lQieKsISC : l844Z3;
                            String pCMOplmOO10 = a8rnjk2.pCMOplmOO("thumbnailStyle", false);
                            Double ul9uLJUM2 = A8RNJK.ul9uLJUM(a8rnjk2, "thumbnailInset");
                            if (a8rnjk2.UgSSdblux) {
                                u4c2o5sVar = null;
                            } else {
                                pCMOplmOO7.getClass();
                                pCMOplmOO8.getClass();
                                pCMOplmOO9.getClass();
                                List list9 = UgSSdblux == null ? list3 : UgSSdblux;
                                List list10 = UgSSdblux2 == null ? list3 : UgSSdblux2;
                                List list11 = UgSSdblux3 == null ? list3 : UgSSdblux3;
                                List list12 = UgSSdblux4 == null ? list3 : UgSSdblux4;
                                UgSSdblux5.getClass();
                                u4c2o5sVar = new u4c2o5s(pCMOplmOO7, pCMOplmOO8, pCMOplmOO9, list9, list10, list11, list12, UgSSdblux5, map3, map4, pCMOplmOO10, ul9uLJUM2);
                            }
                        }
                        if (u4c2o5sVar == null) {
                            str7 = str28;
                            str6 = str17;
                            str8 = str;
                            str12 = str16;
                            hashMap = hashMap2;
                            str13 = str4;
                            str5 = str9;
                            str4 = str13;
                            list2 = list3;
                            hashMap2 = hashMap;
                            eqlr9c = eqlr9c2;
                            str3 = str10;
                            str31 = str6;
                            str2 = str11;
                            str28 = str7;
                            str30 = str12;
                            str = str8;
                        } else {
                            int size3 = arrayList.size();
                            int i10 = i2;
                            ArrayList arrayList9 = arrayList;
                            HashMap hashMap3 = hashMap2;
                            String str38 = str15;
                            ArrayList f6rOkeW2 = f6rOkeW(u4c2o5sVar, str33, str38, str18, hashMap3, arrayList9);
                            u4c2o5s u4c2o5sVar2 = u4c2o5sVar;
                            arrayList = arrayList9;
                            if (arrayList.size() != size3 || f6rOkeW2 == null) {
                                hashMap = hashMap3;
                                str7 = str28;
                                str6 = str17;
                                str8 = str;
                                str12 = str16;
                                str13 = str4;
                            } else {
                                hashMap = hashMap3;
                                ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
                                int size4 = f6rOkeW2.size();
                                int i11 = i10;
                                while (i11 < size4) {
                                    Object obj8 = f6rOkeW2.get(i11);
                                    i11++;
                                    arrayList10.add(new String(((GSvX4M34i) obj8).whjgU, ePEtAg9.f6rOkeW));
                                    str17 = str17;
                                    size4 = size4;
                                    str16 = str16;
                                }
                                str6 = str17;
                                str12 = str16;
                                String rj2oTU = H6OWkXZ5h.rj2oTU("plg:", str28, str, u4c2o5sVar2.f6rOkeW);
                                String str39 = u4c2o5sVar2.whjgU;
                                String str40 = u4c2o5sVar2.ezDzCv6;
                                List list13 = u4c2o5sVar2.ul9uLJUM;
                                str7 = str28;
                                ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(list13, 10));
                                Iterator it8 = list13.iterator();
                                while (it8.hasNext()) {
                                    MASAH masah = (MASAH) it8.next();
                                    masah.getClass();
                                    String str41 = masah.whjgU;
                                    Iterator it9 = it8;
                                    String str42 = masah.f6rOkeW;
                                    Double d = masah.ul9uLJUM;
                                    List list14 = masah.LyrUgTu;
                                    Set veVFw0SX = list14 != null ? BVWVeKmIb.veVFw0SX(list14) : u3kuG.ADIKda;
                                    String str43 = masah.ezDzCv6;
                                    String str44 = str40;
                                    int i12 = ktWnG3.f6rOkeW[(str43.equals("bool") ? wecL2D87.BOOL : str43.equals("choice") ? wecL2D87.CHOICE : wecL2D87.SCALAR).ordinal()];
                                    if (i12 == 1) {
                                        str19 = str;
                                        upo8w = new uPO8W(str42, str41, d != null ? (float) d.doubleValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, masah.ADIKda, null, 0, false, masah.QVd7WzeM, false, masah.yzolvGg, veVFw0SX, 5920);
                                    } else if (i12 == 2) {
                                        str19 = str;
                                        List list15 = masah.wZgCypW;
                                        List list16 = list15 == null ? list3 : list15;
                                        float doubleValue = d != null ? (float) d.doubleValue() : 0.0f;
                                        int size5 = list16.size() - 1;
                                        if (size5 < 0) {
                                            size5 = i10;
                                        }
                                        upo8w = new uPO8W(str42, str41, doubleValue, TimelineKeyframeEngine.ezDzCv6, size5, TimelineKeyframeEngine.ezDzCv6, wecL2D87.CHOICE, masah.ADIKda, list16, 0, false, masah.QVd7WzeM, false, masah.yzolvGg, veVFw0SX, 5664);
                                    } else {
                                        if (i12 != 3) {
                                            Analytics_hLre3N.ADIKda();
                                            return null;
                                        }
                                        String str45 = str;
                                        float doubleValue2 = d != null ? (float) d.doubleValue() : 0.0f;
                                        Double d2 = masah.l844Z;
                                        float doubleValue3 = d2 != null ? (float) d2.doubleValue() : 0.0f;
                                        Double d3 = masah.UgSSdblux;
                                        float doubleValue4 = d3 != null ? (float) d3.doubleValue() : 1.0f;
                                        Double d4 = masah.HFMOOd6dn;
                                        float doubleValue5 = d4 != null ? (float) d4.doubleValue() : 1.0f;
                                        wecL2D87 wecl2d87 = wecL2D87.SCALAR;
                                        String str46 = masah.ADIKda;
                                        Integer num = masah.pCMOplmOO;
                                        int intValue4 = num != null ? num.intValue() : i10;
                                        Boolean bool = masah.AAWjF6fH;
                                        boolean booleanValue = bool != null ? bool.booleanValue() : i10;
                                        String str47 = masah.QVd7WzeM;
                                        str19 = str45;
                                        Boolean bool2 = masah.ETXmI;
                                        upo8w2 = new uPO8W(str42, str41, doubleValue2, doubleValue3, doubleValue4, doubleValue5, wecl2d87, str46, null, intValue4, booleanValue, str47, bool2 != null ? bool2.booleanValue() : i10, masah.yzolvGg, veVFw0SX, 256);
                                        arrayList11.add(upo8w2);
                                        it8 = it9;
                                        str40 = str44;
                                        str = str19;
                                    }
                                    upo8w2 = upo8w;
                                    arrayList11.add(upo8w2);
                                    it8 = it9;
                                    str40 = str44;
                                    str = str19;
                                }
                                String str48 = str40;
                                str8 = str;
                                ArrayList arrayList12 = u4c2o5sVar2.pCMOplmOO;
                                ArrayList arrayList13 = new ArrayList(vughN.nRQYckxJL(arrayList12, 10));
                                int size6 = arrayList12.size();
                                int i13 = i10;
                                int i14 = i13;
                                while (i14 < size6) {
                                    Object obj9 = arrayList12.get(i14);
                                    i14++;
                                    int i15 = i13 + 1;
                                    if (i13 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    ArrayList arrayList14 = arrayList12;
                                    JwzOHoI jwzOHoI = (JwzOHoI) obj9;
                                    String str49 = (String) arrayList10.get(i13);
                                    Double d5 = jwzOHoI.whjgU;
                                    int i16 = size6;
                                    float doubleValue6 = d5 != null ? (float) d5.doubleValue() : 1.0f;
                                    Integer num2 = jwzOHoI.ezDzCv6;
                                    String str50 = jwzOHoI.UgSSdblux;
                                    ArrayList arrayList15 = arrayList10;
                                    Double d6 = jwzOHoI.HFMOOd6dn;
                                    float doubleValue7 = d6 != null ? (float) d6.doubleValue() : 0.0f;
                                    Boolean bool3 = jwzOHoI.l844Z;
                                    boolean booleanValue2 = bool3 != null ? bool3.booleanValue() : i10;
                                    Boolean bool4 = jwzOHoI.ul9uLJUM;
                                    arrayList13.add(new Rq51cP(str49, doubleValue6, num2, str50, doubleValue7, booleanValue2, null, bool4 != null ? bool4.booleanValue() : i10, 320));
                                    size6 = i16;
                                    i13 = i15;
                                    arrayList12 = arrayList14;
                                    arrayList10 = arrayList15;
                                }
                                Map map5 = u4c2o5sVar2.ADIKda;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map5.size()));
                                for (Map.Entry entry : map5.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), Float.valueOf((float) ((Number) entry.getValue()).doubleValue()));
                                    str4 = str4;
                                    arrayList11 = arrayList11;
                                }
                                String str51 = str4;
                                ArrayList arrayList16 = arrayList11;
                                Map map6 = u4c2o5sVar2.AAWjF6fH;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(map6.size()));
                                for (Map.Entry entry2 : map6.entrySet()) {
                                    linkedHashMap2.put(entry2.getKey(), Float.valueOf((float) ((Number) entry2.getValue()).doubleValue()));
                                    str51 = str51;
                                }
                                str13 = str51;
                                bS5Un bs5un = EffectDef_kpF3wsvz.efpUr(u4c2o5sVar2.QVd7WzeM, "split") ? bS5Un.SPLIT : bS5Un.FULL;
                                Double d7 = u4c2o5sVar2.ETXmI;
                                float doubleValue8 = d7 != null ? (float) d7.doubleValue() : 0.0f;
                                List list17 = u4c2o5sVar2.l844Z;
                                ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(list17, 10));
                                for (Iterator it10 = list17.iterator(); it10.hasNext(); it10 = it10) {
                                    UcT5p ucT5p = (UcT5p) it10.next();
                                    arrayList17.add(new ka4UsLT1M(ucT5p.f6rOkeW, ucT5p.whjgU, ucT5p.ezDzCv6, ucT5p.ul9uLJUM, ucT5p.l844Z, TimelineKeyframeEngine.ezDzCv6, null, null, null, 992));
                                }
                                List list18 = u4c2o5sVar2.UgSSdblux;
                                ArrayList arrayList18 = new ArrayList(vughN.nRQYckxJL(list18, 10));
                                Iterator it11 = list18.iterator();
                                while (it11.hasNext()) {
                                    tsZh3VErl tszh3verl = (tsZh3VErl) it11.next();
                                    arrayList18.add(new X9vc8t(tszh3verl.f6rOkeW, tszh3verl.whjgU, tszh3verl.ezDzCv6, tszh3verl.ul9uLJUM));
                                    it11 = it11;
                                    arrayList13 = arrayList13;
                                    linkedHashMap2 = linkedHashMap2;
                                }
                                ArrayList arrayList19 = arrayList13;
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                List list19 = u4c2o5sVar2.HFMOOd6dn;
                                ArrayList arrayList20 = new ArrayList(vughN.nRQYckxJL(list19, 10));
                                Iterator it12 = list19.iterator();
                                while (it12.hasNext()) {
                                    Lv4ZWhjiB lv4ZWhjiB = (Lv4ZWhjiB) it12.next();
                                    String str52 = lv4ZWhjiB.f6rOkeW;
                                    String str53 = lv4ZWhjiB.whjgU;
                                    Map map7 = lv4ZWhjiB.ezDzCv6;
                                    Iterator it13 = it12;
                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(P70L5.ABtCvv(map7.size()));
                                    Iterator it14 = map7.entrySet().iterator();
                                    while (it14.hasNext()) {
                                        Map.Entry entry3 = (Map.Entry) it14.next();
                                        linkedHashMap4.put(entry3.getKey(), Float.valueOf((float) ((Number) entry3.getValue()).doubleValue()));
                                        it14 = it14;
                                        arrayList17 = arrayList17;
                                        arrayList18 = arrayList18;
                                    }
                                    arrayList20.add(new uhcXuDzt0(str52, str53, linkedHashMap4));
                                    it12 = it13;
                                }
                                ObpsH obpsH = new ObpsH(rj2oTU, str39, str48, arrayList16, arrayList19, linkedHashMap, linkedHashMap3, bs5un, doubleValue8, null, arrayList17, null, arrayList18, null, null, null, null, arrayList20, null, null, 0, null, null, null, 133944832);
                                ArrayList arrayList21 = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
                                int size7 = f6rOkeW2.size();
                                int i17 = i10;
                                while (i17 < size7) {
                                    Object obj10 = f6rOkeW2.get(i17);
                                    i17++;
                                    arrayList21.add(((GSvX4M34i) obj10).f6rOkeW);
                                }
                                int i18 = i10;
                                for (Object obj11 : obpsH.l844Z) {
                                    int i19 = i18 + 1;
                                    if (i18 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    Map map8 = MLInfer_mQDkU.f6rOkeW;
                                    MediaCodec_y40 f6rOkeW3 = MLInfer_mQDkU.f6rOkeW(((Rq51cP) obj11).f6rOkeW, (String) arrayList21.get(i18), obpsH.ul9uLJUM);
                                    kD6XDyk.rinpGNjq6((ArrayList) f6rOkeW3.AAWjF6fH, arrayList);
                                    kD6XDyk.rinpGNjq6((ArrayList) f6rOkeW3.QVd7WzeM, arrayList2);
                                    i18 = i19;
                                }
                                if (arrayList.size() == size3) {
                                    arrayList8.add(new BoPifn(u4c2o5sVar2, str38, arrayList21, obpsH));
                                }
                            }
                            str5 = str9;
                            str4 = str13;
                            list2 = list3;
                            hashMap2 = hashMap;
                            eqlr9c = eqlr9c2;
                            str3 = str10;
                            str31 = str6;
                            str2 = str11;
                            str28 = str7;
                            str30 = str12;
                            str = str8;
                        }
                    }
                }
            }
            str6 = str31;
            str7 = str28;
            str8 = str;
            list3 = list2;
            str9 = str5;
            str10 = str3;
            str11 = str2;
            str12 = str30;
            eqlr9c2 = eqlr9c;
            hashMap = hashMap2;
            str13 = str4;
            str5 = str9;
            str4 = str13;
            list2 = list3;
            hashMap2 = hashMap;
            eqlr9c = eqlr9c2;
            str3 = str10;
            str31 = str6;
            str2 = str11;
            str28 = str7;
            str30 = str12;
            str = str8;
        }
        return new PoseTrack_BwRocq(v1flrAY6, arrayList8, arrayList, arrayList2);
    }

    public static void whjgU(Map map, String str, LinkedHashMap linkedHashMap, String str2, ArrayList arrayList) {
        DataModel_yluye yluyeVar;
        String str3 = str;
        Double valueOf = Double.valueOf(0.0d);
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            double doubleValue = ((Number) entry.getValue()).doubleValue();
            MASAH masah = (MASAH) linkedHashMap.get(str4);
            if (masah == null) {
                arrayList.add(new rZajfrK("effect.values", cJndfciT.VqSO4Lt(str3, " refers to '", str4, "', which Net_is not a parameter"), 8, str2));
            } else {
                String str5 = masah.ezDzCv6;
                if (str5.equals("bool")) {
                    yluyeVar = new DataModel_yluye(valueOf, Double.valueOf(1.0d));
                } else if (str5.equals("choice")) {
                    yluyeVar = new DataModel_yluye(valueOf, Double.valueOf((masah.wZgCypW != null ? r9.size() : 1) - 1));
                } else {
                    Double d = masah.l844Z;
                    Double valueOf2 = Double.valueOf(d != null ? d.doubleValue() : Double.NEGATIVE_INFINITY);
                    Double d2 = masah.UgSSdblux;
                    yluyeVar = new DataModel_yluye(valueOf2, Double.valueOf(d2 != null ? d2.doubleValue() : Double.POSITIVE_INFINITY));
                }
                double doubleValue2 = ((Number) yluyeVar.ADIKda).doubleValue();
                double doubleValue3 = ((Number) yluyeVar.AAWjF6fH).doubleValue();
                if (doubleValue < doubleValue2 || doubleValue > doubleValue3) {
                    arrayList.add(new rZajfrK("effect.values", str3 + " value for '" + str4 + "' (" + doubleValue + ") Net_is outside [" + doubleValue2 + ", " + doubleValue3 + "]", 8, str2));
                }
            }
            str3 = str;
        }
    }
}
