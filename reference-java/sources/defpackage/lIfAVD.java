package defpackage;

import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class lIfAVD {
    public static final Map f6rOkeW = P70L5.VIhQS3(new DataModel_yluye(oppTp4jub.ADIKda, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y, PiPCnBQ.POSITION_Z), oq9Xze3p.w1oFEcp8(BeBZNROm.yzolvGg, BeBZNROm.rGxYDgGQl, BeBZNROm.O6GpiiET, BeBZNROm.v1apS))), new DataModel_yluye(oppTp4jub.AAWjF6fH, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.SCALE_X, PiPCnBQ.SCALE_Y), Timeline_xc1.LjzdkTaiR(BeBZNROm.LyrUgTu))), new DataModel_yluye(oppTp4jub.QVd7WzeM, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.ROTATION, PiPCnBQ.ROTATION_X, PiPCnBQ.ROTATION_Y), oq9Xze3p.w1oFEcp8(BeBZNROm.K9OlLG, BeBZNROm.VqSO4Lt, BeBZNROm.qLct9R1Ik))), new DataModel_yluye(oppTp4jub.ETXmI, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.ANCHOR_X, PiPCnBQ.ANCHOR_Y), Timeline_xc1.LjzdkTaiR(BeBZNROm.wZgCypW))), new DataModel_yluye(oppTp4jub.yzolvGg, new DataModel_yluye(Timeline_xc1.LjzdkTaiR(PiPCnBQ.OPACITY), Timeline_xc1.LjzdkTaiR(BeBZNROm.rj2oTU))));

    public static ArrayList AAWjF6fH(List list) {
        list.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((Timeline_vJWZdu) it.next()).f6rOkeW.f6rOkeW);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((Timeline_vJWZdu) obj).f6rOkeW.AAWjF6fH;
            if (str == null || !hashSet.contains(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void ADIKda(MLInfer_uJAF4F ujaf4f, Timeline_vJWZdu vjwzdu, String str, oppTp4jub opptp4jub, qR9uKQjPj qr9ukqjpj, long j, long j2) {
        float f;
        boolean Ads_z = qr9ukqjpj.ezDzCv6;
        DataModel_yluye yluyeVar = (DataModel_yluye) P70L5.EdgpIq(opptp4jub, f6rOkeW);
        List<PiPCnBQ> list = (List) yluyeVar.ADIKda;
        List<BeBZNROm> list2 = (List) yluyeVar.AAWjF6fH;
        for (PiPCnBQ piPCnBQ : list) {
            String l844Z = l844Z(piPCnBQ);
            List list3 = (List) vjwzdu.ezDzCv6.get(l844Z);
            List list4 = iSrlW8ZYG.ADIKda;
            if (list3 == null) {
                list3 = list4;
            }
            Float f2 = (Float) vjwzdu.whjgU.get(piPCnBQ);
            if (!Ads_z && !list3.isEmpty()) {
                if (f2 != null) {
                    f = f2.floatValue();
                } else {
                    int i = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                    f = (i == 1 || i == 2) ? 100.0f : i != 3 ? (i == 4 || i == 5) ? 0.5f : TimelineKeyframeEngine.ezDzCv6 : 1.0f;
                }
                f2 = Float.valueOf(DepthMeshTextureRenderer.lfEweIeJ(list3, j2, f));
            }
            t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) ujaf4f.QVd7WzeM;
            if (f2 == null) {
                t5tkskvf0.ul9uLJUM(piPCnBQ).remove(str);
            } else {
                t5tkskvf0.HFMOOd6dn(str, piPCnBQ, f2.floatValue());
            }
            if (Ads_z) {
                list4 = QVd7WzeM(j, list3);
            }
            LyrUgTu(ujaf4f, str, l844Z, list4);
        }
        for (BeBZNROm beBZNROm : list2) {
            Map map = vjwzdu.ul9uLJUM;
            String str2 = beBZNROm.ADIKda;
            z55NQeg z55nqeg = (z55NQeg) map.get(str2);
            N1fObMQ n1fObMQ = (N1fObMQ) ujaf4f.yzolvGg;
            if (z55nqeg == null) {
                n1fObMQ.getClass();
                str.getClass();
                n1fObMQ.ul9uLJUM(str, str2);
            } else {
                n1fObMQ.getClass();
                str.getClass();
                n1fObMQ.l844Z(str, str2, z55nqeg);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean ETXmI(oppTp4jub opptp4jub, Timeline_vJWZdu vjwzdu) {
        List list;
        opptp4jub.getClass();
        vjwzdu.getClass();
        wrznDVW wrzndvw = vjwzdu.f6rOkeW;
        switch (opptp4jub.ordinal()) {
            case 5:
                return !vjwzdu.l844Z.isEmpty();
            case 6:
            default:
                return f6rOkeW(opptp4jub, wrzndvw);
            case 7:
                List list2 = wrzndvw.wZgCypW;
                if (list2 != null && list2.isEmpty()) {
                    return false;
                }
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!((l7wYZH) it.next()).ul9uLJUM()) {
                    }
                }
                return false;
            case 8:
                ib3rYY ib3ryy = wrzndvw.K9OlLG;
                if (ib3ryy == null || (list = ib3ryy.pCMOplmOO) == null || !(!list.isEmpty())) {
                    return false;
                }
                break;
            case 9:
                return wrzndvw.ul9uLJUM instanceof yNf4kkN;
            case 10:
                return false;
        }
    }

    public static final boolean HFMOOd6dn(Timeline_vJWZdu vjwzdu, String str) {
        Collection collection = (List) vjwzdu.ezDzCv6.get(str);
        if (collection == null) {
            collection = iSrlW8ZYG.ADIKda;
        }
        return !collection.isEmpty();
    }

    public static void LyrUgTu(MLInfer_uJAF4F ujaf4f, String str, String str2, List list) {
        boolean isEmpty = list.isEmpty();
        BiWD0 biWD0 = (BiWD0) ujaf4f.ETXmI;
        if (!isEmpty) {
            biWD0.UgSSdblux(str, str2, list);
        } else {
            if (biWD0.ADIKda(str, str2).isEmpty()) {
                return;
            }
            biWD0.whjgU(str2).remove(str);
        }
    }

    public static List QVd7WzeM(long j, List list) {
        if (KeyflawPresetEffectsHelper.isNoOpKeyframeShift(j)) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AXn6vn2N aXn6vn2N = (AXn6vn2N) it.next();
            arrayList.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, KeyflawPresetEffectsHelper.mapKeyframeTimestamp(aXn6vn2N.AAWjF6fH, j), TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045));
        }
        return arrayList;
    }

    public static boolean UgSSdblux(oppTp4jub opptp4jub, Timeline_vJWZdu vjwzdu, YR5qZM yR5qZM) {
        List list;
        if (opptp4jub == oppTp4jub.rj2oTU) {
            return yR5qZM != null;
        }
        if (vjwzdu != null) {
            wrznDVW wrzndvw = vjwzdu.f6rOkeW;
            Map map = vjwzdu.ul9uLJUM;
            switch (opptp4jub.ordinal()) {
                case 5:
                    Map map2 = vjwzdu.ezDzCv6;
                    if (!map2.isEmpty()) {
                        for (Map.Entry entry : map2.entrySet()) {
                            String str = (String) entry.getKey();
                            List list2 = (List) entry.getValue();
                            str.getClass();
                            if (!str.startsWith("fx:") || list2.isEmpty()) {
                            }
                        }
                        break;
                    }
                    break;
                case 6:
                    List list3 = aLKkE.f6rOkeW;
                    if (list3 == null || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            if (HFMOOd6dn(vjwzdu, (String) it.next())) {
                            }
                        }
                        break;
                    }
                    break;
                case 7:
                    List list4 = wrzndvw.wZgCypW;
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            String str2 = ((l7wYZH) it2.next()).f6rOkeW;
                            str2.getClass();
                            Da39ps whjgU = VYOb3qYYf.whjgU();
                            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(whjgU, 10));
                            Iterator<E> it3 = whjgU.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(EffectDef_vg0.rGxYDgGQl(str2, (VYOb3qYYf) it3.next()));
                            }
                            if (!arrayList.isEmpty()) {
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (HFMOOd6dn(vjwzdu, (String) obj)) {
                                    }
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 8:
                    ib3rYY ib3ryy = wrzndvw.K9OlLG;
                    if (ib3ryy != null && (list = ib3ryy.pCMOplmOO) != null && !list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            List<String> LjzdkTaiR = EffectDef_dw.LjzdkTaiR(((u6rhnCywH) it4.next()).f6rOkeW);
                            if (!LjzdkTaiR.isEmpty()) {
                                for (String str3 : LjzdkTaiR) {
                                    if (!HFMOOd6dn(vjwzdu, str3) && map.get(str3) == null) {
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 9:
                    ArrayList arrayList2 = m89cWBg3t.f6rOkeW;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (HFMOOd6dn(vjwzdu, (String) obj2)) {
                            }
                        }
                        break;
                    }
                    break;
                default:
                    Map map3 = f6rOkeW;
                    Iterable<PiPCnBQ> iterable = (Iterable) ((DataModel_yluye) P70L5.EdgpIq(opptp4jub, map3)).ADIKda;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (PiPCnBQ piPCnBQ : iterable) {
                            hdYbi.QVd7WzeM.getClass();
                            if (HFMOOd6dn(vjwzdu, Model3D_ts1.yzolvGg(piPCnBQ).ADIKda)) {
                            }
                        }
                    }
                    Iterable iterable2 = (Iterable) ((DataModel_yluye) P70L5.EdgpIq(opptp4jub, map3)).AAWjF6fH;
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it5 = iterable2.iterator();
                        while (it5.hasNext()) {
                            if (map.get(((BeBZNROm) it5.next()).ADIKda) != null) {
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0cc4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0c96  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0449  */
    /* JADX WARN: Type inference failed for: r120v0, types: [HZG6iE9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r121v0, types: [GDlMcAC] */
    /* JADX WARN: Type inference failed for: r27v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r29v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r33v18, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g414i4Hq ezDzCv6(final MLInfer_uJAF4F ujaf4f, Timeline_vJWZdu vjwzdu, YR5qZM yR5qZM, List list, qR9uKQjPj qr9ukqjpj, long j, long j2, HZG6iE9 hZG6iE9, GDlMcAC gDlMcAC, OeH2scV0n oeH2scV0n) {
        Object obj;
        boolean Ads_z;
        DataModel_ku1nCC8J ku1ncc8j;
        Set set;
        ArrayList arrayList;
        HashMap hashMap;
        ArrayList arrayList2;
        String str;
        LeA3oG leA3oG;
        BiWD0 biWD0;
        N1fObMQ n1fObMQ;
        boolean z2;
        Set set2;
        BiWD0 biWD02;
        ArrayList arrayList3;
        String str2;
        LeA3oG leA3oG2;
        ArrayList arrayList4;
        BR5hKZl9 bR5hKZl9;
        Map map;
        Map map2;
        BiWD0 biWD03;
        N1fObMQ n1fObMQ2;
        boolean z3;
        boolean Ads_z4;
        long j3;
        String str3;
        HashMap hashMap2;
        ArrayList arrayList5;
        N1fObMQ n1fObMQ3;
        wrznDVW wrzndvw;
        BiWD0 biWD04;
        wrznDVW wrzndvw2;
        HashMap hashMap3;
        long j4;
        N1fObMQ n1fObMQ4;
        DataModel_ku1nCC8J ku1ncc8j2;
        Map map3;
        long j5;
        wrznDVW wrzndvw3;
        Map map4;
        Map map5;
        wrznDVW wrzndvw4;
        long j6;
        float f;
        MLInfer_uJAF4F ujaf4f2;
        BiWD0 biWD05;
        Map map6;
        boolean ul9uLJUM;
        final Timeline_vJWZdu vjwzdu2;
        qR9uKQjPj qr9ukqjpj2;
        String str4;
        long j7;
        Object obj2;
        String str5;
        Object obj3;
        Iterator it;
        boolean z5;
        float f2;
        float f3;
        wrznDVW wrzndvw5;
        Iterator it2;
        iSrlW8ZYG isrlw8zyg;
        wrznDVW wrzndvw6;
        wrznDVW wrzndvw7;
        boolean equals;
        boolean z6;
        Iterator it3;
        wrznDVW wrzndvw8;
        DataModel_yluye yluyeVar;
        float f4;
        DataModel_yluye yluyeVar2;
        float f5;
        long j8;
        Map map7;
        z55NQeg z55nqeg;
        u6rhnCywH u6rhncywh;
        kyNQXH7st kynqxh7st;
        int i;
        String str6;
        String str7;
        Djsh1Uwy djsh1Uwy;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        List list2;
        Iterator it4;
        long j9;
        String str8;
        l7wYZH l7wyzh;
        long j10;
        BiWD0 biWD06;
        HyAptSK hyAptSK;
        z55NQeg z55nqeg2;
        float UgSSdblux;
        Iterator it5;
        String str9;
        String str10;
        yNf4kkN f6rOkeW2;
        Map map8;
        BiWD0 biWD07;
        iSrlW8ZYG isrlw8zyg2;
        MLInfer_uJAF4F ujaf4f3 = ujaf4f;
        Timeline_vJWZdu vjwzdu3 = vjwzdu;
        qR9uKQjPj qr9ukqjpj3 = qr9ukqjpj;
        long j11 = j;
        LeA3oG leA3oG3 = (LeA3oG) ujaf4f3.LyrUgTu;
        BiWD0 biWD08 = (BiWD0) ujaf4f3.ETXmI;
        N1fObMQ n1fObMQ5 = (N1fObMQ) ujaf4f3.yzolvGg;
        DataModel_ku1nCC8J ku1ncc8j3 = (DataModel_ku1nCC8J) ujaf4f3.AAWjF6fH;
        Set set3 = qr9ukqjpj3.f6rOkeW;
        boolean z7 = qr9ukqjpj3.ezDzCv6;
        hZG6iE9.getClass();
        oeH2scV0n.getClass();
        ArrayList arrayList6 = new ArrayList();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList7 = new ArrayList();
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            String str11 = (String) it6.next();
            ListIterator listIterator = ku1ncc8j3.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                if (!l3yuamda6.hasNext()) {
                    obj = null;
                    break;
                }
                obj = l3yuamda6.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str11)) {
                    break;
                }
            }
            wrznDVW wrzndvw9 = (wrznDVW) obj;
            if (wrzndvw9 == null) {
                ku1ncc8j = ku1ncc8j3;
                Ads_z = z7;
                arrayList4 = arrayList6;
                hashMap = hashMap4;
                arrayList3 = arrayList7;
                biWD02 = biWD08;
                n1fObMQ = n1fObMQ5;
                set2 = set3;
                leA3oG2 = leA3oG3;
            } else {
                Ads_z = z7;
                if (vjwzdu3 != null) {
                    Map map9 = vjwzdu3.whjgU;
                    ArrayList arrayList8 = arrayList6;
                    Map map10 = vjwzdu3.ezDzCv6;
                    wrznDVW wrzndvw10 = vjwzdu3.f6rOkeW;
                    Set set4 = set3;
                    Map map11 = vjwzdu3.ul9uLJUM;
                    HashMap hashMap5 = hashMap4;
                    ArrayList arrayList9 = arrayList7;
                    long j12 = wrzndvw9.pCMOplmOO;
                    long j13 = wrzndvw10.pCMOplmOO;
                    DataModel_ku1nCC8J ku1ncc8j4 = ku1ncc8j3;
                    BR5hKZl9 bR5hKZl92 = wrzndvw10.ul9uLJUM;
                    long j14 = j12 - j13;
                    KeyflawPresetEffectsHelper.beginLayerKeyframeMapping(vjwzdu3, wrzndvw9, j2);
                    boolean ul9uLJUM2 = ul9uLJUM(qr9ukqjpj3, vjwzdu3, wrzndvw9, oppTp4jub.qLct9R1Ik);
                    iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
                    if (ul9uLJUM2) {
                        yNf4kkN ynf4kkn = bR5hKZl92 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl92 : null;
                        if (ynf4kkn == null) {
                            bR5hKZl9 = bR5hKZl92;
                            map = map11;
                        } else {
                            bR5hKZl9 = bR5hKZl92;
                            BR5hKZl9 bR5hKZl93 = wrzndvw9.ul9uLJUM;
                            map = map11;
                            yNf4kkN ynf4kkn2 = bR5hKZl93 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl93 : null;
                            if (ynf4kkn2 != null) {
                                p6aM5 p6am5 = ynf4kkn.wZgCypW;
                                Iterator it7 = kgYC8Hg.f6rOkeW().iterator();
                                while (it7.hasNext()) {
                                    Iterator it8 = it7;
                                    kgYC8Hg kgyc8hg = (kgYC8Hg) it7.next();
                                    N1fObMQ n1fObMQ6 = n1fObMQ5;
                                    String f6rOkeW3 = m89cWBg3t.f6rOkeW(kgyc8hg);
                                    ?? r29 = (List) map10.get(f6rOkeW3);
                                    iSrlW8ZYG isrlw8zyg4 = r29 == 0 ? isrlw8zyg3 : r29;
                                    if (Ads_z || isrlw8zyg4.isEmpty() || p6am5 == null) {
                                        map8 = map10;
                                        biWD07 = biWD08;
                                        isrlw8zyg2 = isrlw8zyg4;
                                    } else {
                                        map8 = map10;
                                        biWD07 = biWD08;
                                        isrlw8zyg2 = isrlw8zyg4;
                                        p6am5 = p6am5.ezDzCv6(kgyc8hg, DepthMeshTextureRenderer.lfEweIeJ(isrlw8zyg2, j11, p6am5.whjgU(kgyc8hg)));
                                    }
                                    LyrUgTu(ujaf4f3, wrzndvw9.f6rOkeW, f6rOkeW3, Ads_z ? QVd7WzeM(j14, isrlw8zyg2) : isrlw8zyg3);
                                    n1fObMQ5 = n1fObMQ6;
                                    it7 = it8;
                                    biWD08 = biWD07;
                                    map10 = map8;
                                }
                                map2 = map10;
                                biWD03 = biWD08;
                                n1fObMQ2 = n1fObMQ5;
                                f6rOkeW2 = yNf4kkN.f6rOkeW(ynf4kkn2, null, ynf4kkn.whjgU, ynf4kkn.ezDzCv6, ynf4kkn.ul9uLJUM, ynf4kkn.l844Z, ynf4kkn.UgSSdblux, ynf4kkn.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ynf4kkn.AAWjF6fH, ynf4kkn.QVd7WzeM, ynf4kkn.ETXmI, ynf4kkn.yzolvGg, null, p6am5, null, ynf4kkn.VqSO4Lt, ynf4kkn.qLct9R1Ik, ynf4kkn.rj2oTU, ynf4kkn.rGxYDgGQl, null, 1089921);
                                if (f6rOkeW2 != null) {
                                    hZG6iE9.invoke(str11, f6rOkeW2);
                                    z3 = true;
                                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu3, wrzndvw9, oppTp4jub.LyrUgTu)) {
                                        Ads_z4 = z3;
                                        j3 = j14;
                                        str3 = str11;
                                        hashMap2 = hashMap5;
                                        arrayList5 = arrayList9;
                                        n1fObMQ3 = n1fObMQ2;
                                        wrzndvw = wrzndvw10;
                                        biWD04 = biWD03;
                                    } else {
                                        String str12 = "fx:";
                                        if (qr9ukqjpj3.whjgU) {
                                            List ul9uLJUM3 = leA3oG3.ul9uLJUM(str11);
                                            HashSet hashSet = new HashSet();
                                            Iterator it9 = ul9uLJUM3.iterator();
                                            while (it9.hasNext()) {
                                                hashSet.add(((HyAptSK) it9.next()).f6rOkeW);
                                            }
                                            Iterator it10 = leA3oG3.ul9uLJUM(str11).iterator();
                                            while (it10.hasNext()) {
                                                leA3oG3.pCMOplmOO(str11, ((HyAptSK) it10.next()).f6rOkeW);
                                            }
                                            biWD06 = biWD03;
                                            Set veVFw0SX = BVWVeKmIb.veVFw0SX(biWD06.f6rOkeW.QVd7WzeM);
                                            ArrayList arrayList10 = new ArrayList();
                                            for (Object obj4 : veVFw0SX) {
                                                long j15 = j14;
                                                String str13 = (String) obj4;
                                                str13.getClass();
                                                if (str13.startsWith("fx:")) {
                                                    String IlzY9q = FrFCZD.IlzY9q(str13, "fx:");
                                                    str10 = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                                                } else {
                                                    str10 = null;
                                                }
                                                if (BVWVeKmIb.IlzY9q(hashSet, str10)) {
                                                    arrayList10.add(obj4);
                                                }
                                                j14 = j15;
                                            }
                                            j10 = j14;
                                            int size = arrayList10.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj5 = arrayList10.get(i2);
                                                i2++;
                                                String str14 = (String) obj5;
                                                if (!biWD06.ADIKda(str11, str14).isEmpty()) {
                                                    biWD06.whjgU(str14).remove(str11);
                                                }
                                            }
                                            Set keySet = n1fObMQ2.UgSSdblux().keySet();
                                            ArrayList arrayList11 = new ArrayList();
                                            for (Iterator it11 = keySet.iterator(); it11.hasNext(); it11 = it5) {
                                                Object next = it11.next();
                                                String str15 = (String) next;
                                                str15.getClass();
                                                if (str15.startsWith("fx:")) {
                                                    String IlzY9q2 = FrFCZD.IlzY9q(str15, "fx:");
                                                    it5 = it11;
                                                    str9 = FrFCZD.RB9Whqf(IlzY9q2, ':', IlzY9q2);
                                                } else {
                                                    it5 = it11;
                                                    str9 = null;
                                                }
                                                if (BVWVeKmIb.IlzY9q(hashSet, str9)) {
                                                    arrayList11.add(next);
                                                }
                                            }
                                            int size2 = arrayList11.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj6 = arrayList11.get(i3);
                                                i3++;
                                                n1fObMQ2.ul9uLJUM(str11, (String) obj6);
                                            }
                                        } else {
                                            j10 = j14;
                                            biWD06 = biWD03;
                                        }
                                        N1fObMQ n1fObMQ7 = n1fObMQ2;
                                        List list3 = vjwzdu3.l844Z;
                                        ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                        Iterator it12 = list3.iterator();
                                        while (it12.hasNext()) {
                                            HyAptSK hyAptSK2 = (HyAptSK) it12.next();
                                            HashMap hashMap6 = new HashMap();
                                            Iterator it13 = it12;
                                            HashMap hashMap7 = new HashMap();
                                            BiWD0 biWD09 = biWD06;
                                            ObpsH UgSSdblux2 = hyAptSK2.UgSSdblux();
                                            List<uPO8W> list4 = UgSSdblux2 != null ? UgSSdblux2.ul9uLJUM : null;
                                            if (list4 == null) {
                                                list4 = isrlw8zyg3;
                                            }
                                            HyAptSK hyAptSK3 = hyAptSK2;
                                            for (uPO8W upo8w : list4) {
                                                N1fObMQ n1fObMQ8 = n1fObMQ7;
                                                String str16 = hyAptSK2.f6rOkeW;
                                                String str17 = upo8w.f6rOkeW;
                                                StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str16, str17, str12, str16, ":");
                                                VqSO4Lt.append(str17);
                                                String sb = VqSO4Lt.toString();
                                                String str18 = str12;
                                                Map map12 = map2;
                                                ?? r33 = (List) map12.get(sb);
                                                iSrlW8ZYG isrlw8zyg5 = r33 == 0 ? isrlw8zyg3 : r33;
                                                if (isrlw8zyg5.isEmpty()) {
                                                    map2 = map12;
                                                } else if (Ads_z) {
                                                    map2 = map12;
                                                    hashMap6.put(str17, isrlw8zyg5);
                                                } else {
                                                    map2 = map12;
                                                    iSrlW8ZYG isrlw8zyg6 = isrlw8zyg5;
                                                    Float f6rOkeW4 = hyAptSK2.f6rOkeW(str17);
                                                    if (f6rOkeW4 != null) {
                                                        UgSSdblux = f6rOkeW4.floatValue();
                                                        hyAptSK = hyAptSK2;
                                                    } else {
                                                        hyAptSK = hyAptSK2;
                                                        ObpsH UgSSdblux3 = hyAptSK.UgSSdblux();
                                                        UgSSdblux3.getClass();
                                                        UgSSdblux = UgSSdblux3.UgSSdblux(upo8w);
                                                    }
                                                    hyAptSK3 = hyAptSK3.pCMOplmOO(str17, DepthMeshTextureRenderer.lfEweIeJ(isrlw8zyg6, j11, UgSSdblux));
                                                    Map map13 = map;
                                                    z55nqeg2 = (z55NQeg) map13.get(sb);
                                                    if (z55nqeg2 == null) {
                                                        hashMap7.put(str17, z55nqeg2);
                                                    }
                                                    map = map13;
                                                    hyAptSK2 = hyAptSK;
                                                    n1fObMQ7 = n1fObMQ8;
                                                    str12 = str18;
                                                }
                                                hyAptSK = hyAptSK2;
                                                Map map132 = map;
                                                z55nqeg2 = (z55NQeg) map132.get(sb);
                                                if (z55nqeg2 == null) {
                                                }
                                                map = map132;
                                                hyAptSK2 = hyAptSK;
                                                n1fObMQ7 = n1fObMQ8;
                                                str12 = str18;
                                            }
                                            arrayList12.add(new Timeline_v0CDyjQf(hyAptSK3, hashMap6, hashMap7, wrzndvw10.pCMOplmOO));
                                            it12 = it13;
                                            biWD06 = biWD09;
                                            str12 = str12;
                                        }
                                        BiWD0 biWD010 = biWD06;
                                        N1fObMQ n1fObMQ9 = n1fObMQ7;
                                        wrzndvw = wrzndvw10;
                                        Map map14 = map;
                                        long j16 = wrzndvw.pCMOplmOO + j10;
                                        str11.getClass();
                                        leA3oG3.getClass();
                                        n1fObMQ9.getClass();
                                        char c = '\n';
                                        ArrayList arrayList13 = new ArrayList(vughN.nRQYckxJL(arrayList12, 10));
                                        int size3 = arrayList12.size();
                                        int i4 = 0;
                                        while (i4 < size3) {
                                            int i5 = i4 + 1;
                                            Timeline_v0CDyjQf v0cdyjqf = (Timeline_v0CDyjQf) arrayList12.get(i4);
                                            String str19 = str11;
                                            Map map15 = map14;
                                            ArrayList arrayList14 = arrayList13;
                                            int i6 = size3;
                                            BiWD0 biWD011 = biWD010;
                                            arrayList14.add(EffectDef_Vc02bE4.NypfFTf(str19, v0cdyjqf, leA3oG3.ul9uLJUM(str11).size(), leA3oG3, biWD011, n1fObMQ9, j16 - v0cdyjqf.ul9uLJUM, oeH2scV0n));
                                            hashMap5 = hashMap5;
                                            c = '\n';
                                            str11 = str19;
                                            i4 = i5;
                                            arrayList12 = arrayList12;
                                            arrayList9 = arrayList9;
                                            j16 = j16;
                                            arrayList13 = arrayList14;
                                            biWD010 = biWD011;
                                            size3 = i6;
                                            map14 = map15;
                                        }
                                        map = map14;
                                        ArrayList arrayList15 = arrayList13;
                                        str3 = str11;
                                        hashMap2 = hashMap5;
                                        biWD04 = biWD010;
                                        j3 = j10;
                                        n1fObMQ3 = n1fObMQ9;
                                        hashMap2.put(str3, arrayList15);
                                        arrayList5 = arrayList9;
                                        Ads_z4 = true;
                                    }
                                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu, wrzndvw9, oppTp4jub.K9OlLG)) {
                                        wrzndvw2 = wrzndvw;
                                        hashMap3 = hashMap2;
                                        j4 = j3;
                                        arrayList2 = arrayList5;
                                        leA3oG = leA3oG3;
                                        n1fObMQ4 = n1fObMQ3;
                                        ku1ncc8j2 = ku1ncc8j4;
                                        map3 = map2;
                                        j5 = j;
                                    } else {
                                        List list5 = wrzndvw.wZgCypW;
                                        ArrayList arrayList16 = new ArrayList();
                                        for (Object obj7 : list5) {
                                            if (!((l7wYZH) obj7).ul9uLJUM()) {
                                                arrayList16.add(obj7);
                                            }
                                        }
                                        hashMap3 = hashMap2;
                                        ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(arrayList16, 10));
                                        int size4 = arrayList16.size();
                                        int i7 = 0;
                                        while (i7 < size4) {
                                            Object obj8 = arrayList16.get(i7);
                                            int Ads_i8 = i7 + 1;
                                            l7wYZH l7wyzh2 = (l7wYZH) obj8;
                                            String str20 = (String) oeH2scV0n.f6rOkeW();
                                            l7wYZH f6rOkeW5 = l7wYZH.f6rOkeW(l7wyzh2, str20, null, null, null, null, false, null, null, 254);
                                            int UI_i9 = size4;
                                            l7wYZH l7wyzh3 = l7wyzh2;
                                            l7wYZH l7wyzh4 = f6rOkeW5;
                                            for (VYOb3qYYf vYOb3qYYf : VYOb3qYYf.whjgU()) {
                                                ArrayList arrayList18 = arrayList16;
                                                ArrayList arrayList19 = arrayList5;
                                                String str21 = l7wyzh3.f6rOkeW;
                                                str21.getClass();
                                                vYOb3qYYf.getClass();
                                                LeA3oG leA3oG4 = leA3oG3;
                                                N1fObMQ n1fObMQ10 = n1fObMQ3;
                                                wrznDVW wrzndvw11 = wrzndvw;
                                                Map map16 = map2;
                                                List list6 = (List) map16.get("mask:" + str21 + ":" + vYOb3qYYf.getId());
                                                if (list6 == null) {
                                                    list6 = isrlw8zyg3;
                                                }
                                                if (list6.isEmpty()) {
                                                    j9 = j3;
                                                    str8 = str20;
                                                } else if (Ads_z) {
                                                    str20.getClass();
                                                    str8 = str20;
                                                    biWD04.UgSSdblux(str3, H6OWkXZ5h.rj2oTU("mask:", str8, ":", vYOb3qYYf.getId()), QVd7WzeM(j3, list6));
                                                    j9 = j3;
                                                } else {
                                                    str8 = str20;
                                                    j9 = j3;
                                                    l7wyzh = l7wyzh3;
                                                    l7wyzh4 = Timeline_xc1.DeqBrqJkz(l7wyzh4, vYOb3qYYf, DepthMeshTextureRenderer.lfEweIeJ(list6, j, Timeline_xc1.jFnKp(l7wyzh3, vYOb3qYYf)));
                                                    l7wyzh3 = l7wyzh;
                                                    map2 = map16;
                                                    str20 = str8;
                                                    arrayList5 = arrayList19;
                                                    arrayList16 = arrayList18;
                                                    leA3oG3 = leA3oG4;
                                                    n1fObMQ3 = n1fObMQ10;
                                                    wrzndvw = wrzndvw11;
                                                    j3 = j9;
                                                }
                                                l7wyzh = l7wyzh3;
                                                l7wyzh3 = l7wyzh;
                                                map2 = map16;
                                                str20 = str8;
                                                arrayList5 = arrayList19;
                                                arrayList16 = arrayList18;
                                                leA3oG3 = leA3oG4;
                                                n1fObMQ3 = n1fObMQ10;
                                                wrzndvw = wrzndvw11;
                                                j3 = j9;
                                            }
                                            arrayList17.add(l7wyzh4);
                                            size4 = UI_i9;
                                            i7 = Ads_i8;
                                            leA3oG3 = leA3oG3;
                                            j3 = j3;
                                        }
                                        wrzndvw2 = wrzndvw;
                                        j4 = j3;
                                        arrayList2 = arrayList5;
                                        leA3oG = leA3oG3;
                                        n1fObMQ4 = n1fObMQ3;
                                        map3 = map2;
                                        j5 = j;
                                        ListIterator listIterator2 = ku1ncc8j4.listIterator();
                                        int i10 = 0;
                                        while (true) {
                                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                            if (!l3yuamda62.hasNext()) {
                                                i10 = -1;
                                                break;
                                            }
                                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str3)) {
                                                break;
                                            }
                                            i10++;
                                        }
                                        if (i10 != -1) {
                                            ku1ncc8j2 = ku1ncc8j4;
                                            ku1ncc8j2.set(i10, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(i10), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, BVWVeKmIb.UwABhz(arrayList17, ((wrznDVW) ku1ncc8j2.get(i10)).wZgCypW), null, null, null, null, false, null, 2080767));
                                        } else {
                                            ku1ncc8j2 = ku1ncc8j4;
                                        }
                                        Ads_z4 = true;
                                    }
                                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu, wrzndvw9, oppTp4jub.VqSO4Lt)) {
                                        wrzndvw3 = wrzndvw9;
                                        map4 = map3;
                                        map5 = map;
                                        n1fObMQ = n1fObMQ4;
                                        wrzndvw4 = wrzndvw2;
                                        j6 = j4;
                                        f = TimelineKeyframeEngine.ezDzCv6;
                                    } else {
                                        ListIterator listIterator3 = ku1ncc8j2.listIterator();
                                        int i11 = 0;
                                        while (true) {
                                            l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                            if (!l3yuamda63.hasNext()) {
                                                i11 = -1;
                                                break;
                                            }
                                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda63.next()).f6rOkeW, str3)) {
                                                break;
                                            }
                                            i11++;
                                        }
                                        if (i11 == -1) {
                                            wrzndvw6 = wrzndvw2;
                                        } else {
                                            wrznDVW wrzndvw12 = (wrznDVW) ku1ncc8j2.get(i11);
                                            wrzndvw6 = wrzndvw2;
                                            ib3rYY ib3ryy = wrzndvw6.K9OlLG;
                                            if (ib3ryy != null) {
                                                ib3rYY ib3ryy2 = wrzndvw12.K9OlLG;
                                                if (ib3ryy2 != null && (list2 = ib3ryy2.pCMOplmOO) != null) {
                                                    Iterator it14 = list2.iterator();
                                                    while (it14.hasNext()) {
                                                        Iterator it15 = EffectDef_dw.LjzdkTaiR(((u6rhnCywH) it14.next()).f6rOkeW).iterator();
                                                        while (it15.hasNext()) {
                                                            String str22 = (String) it15.next();
                                                            if (biWD04.ADIKda(str3, str22).isEmpty()) {
                                                                it4 = it15;
                                                            } else {
                                                                it4 = it15;
                                                                biWD04.whjgU(str22).remove(str3);
                                                            }
                                                            N1fObMQ n1fObMQ11 = n1fObMQ4;
                                                            n1fObMQ11.ul9uLJUM(str3, str22);
                                                            n1fObMQ4 = n1fObMQ11;
                                                            it15 = it4;
                                                        }
                                                    }
                                                }
                                                n1fObMQ = n1fObMQ4;
                                                f = TimelineKeyframeEngine.ezDzCv6;
                                                if (EffectDef_kpF3wsvz.efpUr(wrzndvw6.f6rOkeW, wrzndvw12.f6rOkeW)) {
                                                    wrzndvw7 = wrzndvw12;
                                                } else {
                                                    BR5hKZl9 bR5hKZl94 = wrzndvw12.ul9uLJUM;
                                                    BR5hKZl9 bR5hKZl95 = bR5hKZl9;
                                                    wrzndvw7 = wrzndvw12;
                                                    if ((bR5hKZl95 instanceof bDB2c) && (bR5hKZl94 instanceof bDB2c)) {
                                                        equals = EffectDef_kpF3wsvz.efpUr(((bDB2c) bR5hKZl95).whjgU, ((bDB2c) bR5hKZl94).whjgU);
                                                    } else if ((bR5hKZl95 instanceof FLGIkr) && (bR5hKZl94 instanceof FLGIkr)) {
                                                        equals = EffectDef_kpF3wsvz.efpUr(((FLGIkr) bR5hKZl95).whjgU, ((FLGIkr) bR5hKZl94).whjgU);
                                                    } else if (!(bR5hKZl95 instanceof osrqzj57) || !(bR5hKZl94 instanceof osrqzj57)) {
                                                        equals = ((bR5hKZl95 instanceof dqe5KkZ) && (bR5hKZl94 instanceof dqe5KkZ)) ? dqe5KkZ.f6rOkeW((dqe5KkZ) bR5hKZl95, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 4089).equals(dqe5KkZ.f6rOkeW((dqe5KkZ) bR5hKZl94, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 4089)) : ((bR5hKZl95 instanceof I3SCFW) && (bR5hKZl94 instanceof I3SCFW)) ? EffectDef_kpF3wsvz.efpUr(((I3SCFW) bR5hKZl95).f6rOkeW, ((I3SCFW) bR5hKZl94).f6rOkeW) : ((bR5hKZl95 instanceof yNf4kkN) && (bR5hKZl94 instanceof yNf4kkN)) ? yNf4kkN.f6rOkeW((yNf4kkN) bR5hKZl95, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, isrlw8zyg3, null, null, null, null, null, null, null, 2072563).equals(yNf4kkN.f6rOkeW((yNf4kkN) bR5hKZl94, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, isrlw8zyg3, null, null, null, null, null, null, null, 2072563)) : false;
                                                    }
                                                    if (equals) {
                                                        k2Ltq f6rOkeW6 = wrzndvw6.f6rOkeW();
                                                        k2Ltq f6rOkeW7 = wrzndvw7.f6rOkeW();
                                                        if (f6rOkeW6.whjgU() == f6rOkeW7.whjgU() && f6rOkeW6.f6rOkeW() == f6rOkeW7.f6rOkeW()) {
                                                            z6 = true;
                                                            List list7 = ib3ryy.pCMOplmOO;
                                                            boolean z8 = z6;
                                                            ArrayList arrayList20 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                                                            it3 = list7.iterator();
                                                            while (it3.hasNext()) {
                                                                u6rhnCywH u6rhncywh2 = (u6rhnCywH) it3.next();
                                                                String str23 = u6rhncywh2.f6rOkeW;
                                                                Map map17 = u6rhncywh2.ADIKda;
                                                                Iterator it16 = it3;
                                                                u6rhnCywH u6rhncywh3 = u6rhncywh2;
                                                                for (String str24 : EffectDef_dw.LjzdkTaiR(str23)) {
                                                                    wrznDVW wrzndvw13 = wrzndvw6;
                                                                    ?? r30 = (List) map3.get(str24);
                                                                    iSrlW8ZYG isrlw8zyg7 = r30 == 0 ? isrlw8zyg3 : r30;
                                                                    Map map18 = map3;
                                                                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(str24, EffectDef_dw.w1oFEcp8(str23));
                                                                    if (EffectDef_kpF3wsvz.efpUr(str24, EffectDef_dw.JDp16(str23))) {
                                                                        map17.getClass();
                                                                        Float f10 = (Float) map17.get("front");
                                                                        if (f10 != null) {
                                                                            if (Math.abs(f10.floatValue()) > Float.MAX_VALUE) {
                                                                                f10 = null;
                                                                            }
                                                                            if (f10 != null) {
                                                                                Ads_f9 = f10.floatValue();
                                                                                wrzndvw8 = wrzndvw9;
                                                                                yluyeVar = new DataModel_yluye("front", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(Ads_f9, -100.0f, 100.0f)));
                                                                            }
                                                                        }
                                                                        Ads_f9 = 50.0f;
                                                                        wrzndvw8 = wrzndvw9;
                                                                        yluyeVar = new DataModel_yluye("front", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(Ads_f9, -100.0f, 100.0f)));
                                                                    } else {
                                                                        wrzndvw8 = wrzndvw9;
                                                                        if (EffectDef_kpF3wsvz.efpUr(str24, EffectDef_dw.vm8bbaTX(str23))) {
                                                                            map17.getClass();
                                                                            Float f11 = (Float) map17.get("rot");
                                                                            if (f11 != null) {
                                                                                if (Math.abs(f11.floatValue()) > Float.MAX_VALUE) {
                                                                                    f11 = null;
                                                                                }
                                                                                if (f11 != null) {
                                                                                    f5 = f11.floatValue();
                                                                                    yluyeVar2 = new DataModel_yluye("rot", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f5, -720.0f, 720.0f)));
                                                                                }
                                                                            }
                                                                            f5 = 0.0f;
                                                                            yluyeVar2 = new DataModel_yluye("rot", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f5, -720.0f, 720.0f)));
                                                                        } else if (EffectDef_kpF3wsvz.efpUr(str24, EffectDef_dw.QsFrG(str23))) {
                                                                            map17.getClass();
                                                                            Float f12 = (Float) map17.get("scale");
                                                                            if (f12 != null) {
                                                                                if (Math.abs(f12.floatValue()) > Float.MAX_VALUE) {
                                                                                    f12 = null;
                                                                                }
                                                                                if (f12 != null) {
                                                                                    f4 = f12.floatValue();
                                                                                    yluyeVar2 = new DataModel_yluye("scale", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f4, 5.0f, 2000.0f)));
                                                                                }
                                                                            }
                                                                            f4 = 100.0f;
                                                                            yluyeVar2 = new DataModel_yluye("scale", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f4, 5.0f, 2000.0f)));
                                                                        } else {
                                                                            yluyeVar = null;
                                                                        }
                                                                        yluyeVar = yluyeVar2;
                                                                    }
                                                                    if (isrlw8zyg7.isEmpty()) {
                                                                        j8 = j4;
                                                                    } else if (Ads_z) {
                                                                        j8 = j4;
                                                                        biWD04.UgSSdblux(str3, str24, QVd7WzeM(j8, isrlw8zyg7));
                                                                    } else {
                                                                        iSrlW8ZYG isrlw8zyg8 = isrlw8zyg7;
                                                                        j8 = j4;
                                                                        if (yluyeVar != null) {
                                                                            map7 = map17;
                                                                            u6rhncywh3 = u6rhnCywH.f6rOkeW(u6rhncywh3, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, P70L5.rinpGNjq6(u6rhncywh3.ADIKda, new DataModel_yluye(yluyeVar.ADIKda, Float.valueOf(DepthMeshTextureRenderer.lfEweIeJ(isrlw8zyg8, j5, ((Number) yluyeVar.AAWjF6fH).floatValue())))), null, 767);
                                                                        } else {
                                                                            map7 = map17;
                                                                            u6rhnCywH u6rhncywh4 = u6rhncywh3;
                                                                            float lfEweIeJ = DepthMeshTextureRenderer.lfEweIeJ(isrlw8zyg8, j5, efpUr ? u6rhncywh2.UgSSdblux : u6rhncywh2.HFMOOd6dn);
                                                                            if (efpUr) {
                                                                                kynqxh7st = null;
                                                                                i = 991;
                                                                                u6rhncywh = u6rhncywh4;
                                                                                str6 = null;
                                                                                str7 = null;
                                                                                djsh1Uwy = null;
                                                                                f6 = TimelineKeyframeEngine.ezDzCv6;
                                                                                UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                                                                f8 = TimelineKeyframeEngine.ezDzCv6;
                                                                            } else {
                                                                                u6rhncywh = u6rhncywh4;
                                                                                kynqxh7st = null;
                                                                                i = 959;
                                                                                str6 = null;
                                                                                str7 = null;
                                                                                djsh1Uwy = null;
                                                                                f6 = TimelineKeyframeEngine.ezDzCv6;
                                                                                UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                                                                f8 = lfEweIeJ;
                                                                                lfEweIeJ = TimelineKeyframeEngine.ezDzCv6;
                                                                            }
                                                                            u6rhncywh3 = u6rhnCywH.f6rOkeW(u6rhncywh, str6, str7, djsh1Uwy, f6, UI_f7, lfEweIeJ, f8, false, null, kynqxh7st, i);
                                                                        }
                                                                        Map map19 = map;
                                                                        if (Ads_z && (z55nqeg = (z55NQeg) map19.get(str24)) != null) {
                                                                            n1fObMQ.l844Z(str3, str24, z55nqeg);
                                                                        }
                                                                        map = map19;
                                                                        j4 = j8;
                                                                        wrzndvw6 = wrzndvw13;
                                                                        wrzndvw9 = wrzndvw8;
                                                                        map17 = map7;
                                                                        map3 = map18;
                                                                    }
                                                                    map7 = map17;
                                                                    Map map192 = map;
                                                                    if (Ads_z) {
                                                                        n1fObMQ.l844Z(str3, str24, z55nqeg);
                                                                    }
                                                                    map = map192;
                                                                    j4 = j8;
                                                                    wrzndvw6 = wrzndvw13;
                                                                    wrzndvw9 = wrzndvw8;
                                                                    map17 = map7;
                                                                    map3 = map18;
                                                                }
                                                                arrayList20.add(u6rhncywh3);
                                                                it3 = it16;
                                                                map3 = map3;
                                                            }
                                                            wrzndvw4 = wrzndvw6;
                                                            wrzndvw3 = wrzndvw9;
                                                            map4 = map3;
                                                            map5 = map;
                                                            j6 = j4;
                                                            ku1ncc8j2.set(i11, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(i11), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, z8 ? ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList20, null, 383) : ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList20, null, 317), null, null, null, false, null, 2064383));
                                                            Ads_z4 = true;
                                                        }
                                                    }
                                                    z6 = false;
                                                    List list72 = ib3ryy.pCMOplmOO;
                                                    boolean z82 = z6;
                                                    ArrayList arrayList202 = new ArrayList(vughN.nRQYckxJL(list72, 10));
                                                    it3 = list72.iterator();
                                                    while (it3.hasNext()) {
                                                    }
                                                    wrzndvw4 = wrzndvw6;
                                                    wrzndvw3 = wrzndvw9;
                                                    map4 = map3;
                                                    map5 = map;
                                                    j6 = j4;
                                                    ku1ncc8j2.set(i11, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(i11), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, z82 ? ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList202, null, 383) : ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList202, null, 317), null, null, null, false, null, 2064383));
                                                    Ads_z4 = true;
                                                }
                                                equals = true;
                                                if (equals) {
                                                }
                                                z6 = false;
                                                List list722 = ib3ryy.pCMOplmOO;
                                                boolean z822 = z6;
                                                ArrayList arrayList2022 = new ArrayList(vughN.nRQYckxJL(list722, 10));
                                                it3 = list722.iterator();
                                                while (it3.hasNext()) {
                                                }
                                                wrzndvw4 = wrzndvw6;
                                                wrzndvw3 = wrzndvw9;
                                                map4 = map3;
                                                map5 = map;
                                                j6 = j4;
                                                ku1ncc8j2.set(i11, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(i11), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, z822 ? ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList2022, null, 383) : ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList2022, null, 317), null, null, null, false, null, 2064383));
                                                Ads_z4 = true;
                                            }
                                        }
                                        wrzndvw4 = wrzndvw6;
                                        wrzndvw3 = wrzndvw9;
                                        map4 = map3;
                                        map5 = map;
                                        n1fObMQ = n1fObMQ4;
                                        j6 = j4;
                                        f = TimelineKeyframeEngine.ezDzCv6;
                                        Ads_z4 = true;
                                    }
                                    wrzndvw9 = wrzndvw3;
                                    if (ul9uLJUM(qr9ukqjpj, vjwzdu, wrzndvw9, oppTp4jub.wZgCypW)) {
                                        ujaf4f2 = ujaf4f;
                                        biWD05 = biWD04;
                                        map6 = map4;
                                    } else {
                                        ujaf4f2 = ujaf4f;
                                        Map map20 = (Map) ujaf4f2.wZgCypW;
                                        String str25 = vjwzdu.HFMOOd6dn;
                                        if (str25 == null) {
                                            map20.remove(str3);
                                        } else {
                                            map20.put(str3, str25);
                                        }
                                        Map map21 = (Map) ujaf4f2.qLct9R1Ik;
                                        String str26 = vjwzdu.AAWjF6fH;
                                        if (str26 == null) {
                                            map21.remove(str3);
                                        } else {
                                            map21.put(str3, str26);
                                        }
                                        biWD05 = biWD04;
                                        Iterator it17 = oq9Xze3p.w1oFEcp8(new DataModel_ghIqyIBc("blend:opacity", (Map) ujaf4f2.K9OlLG, vjwzdu.pCMOplmOO), new DataModel_ghIqyIBc("blend:strength", (Map) ujaf4f2.VqSO4Lt, vjwzdu.ADIKda)).iterator();
                                        while (it17.hasNext()) {
                                            DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) it17.next();
                                            String str27 = (String) ghiqyibc.ADIKda;
                                            Map map22 = (Map) ghiqyibc.AAWjF6fH;
                                            Float f13 = (Float) ghiqyibc.QVd7WzeM;
                                            Map map23 = map4;
                                            ?? r27 = (List) map23.get(str27);
                                            iSrlW8ZYG isrlw8zyg9 = r27 == 0 ? isrlw8zyg3 : r27;
                                            if (Ads_z || isrlw8zyg9.isEmpty()) {
                                                it2 = it17;
                                                isrlw8zyg = isrlw8zyg9;
                                            } else {
                                                it2 = it17;
                                                isrlw8zyg = isrlw8zyg9;
                                                f13 = Float.valueOf(DepthMeshTextureRenderer.lfEweIeJ(isrlw8zyg, j5, f13 != null ? f13.floatValue() : 1.0f));
                                            }
                                            if (f13 == null) {
                                                map22.remove(str3);
                                            } else {
                                                map22.put(str3, f13);
                                            }
                                            LyrUgTu(ujaf4f2, str3, str27, Ads_z ? QVd7WzeM(j6, isrlw8zyg) : isrlw8zyg3);
                                            z55NQeg z55nqeg3 = (z55NQeg) map5.get(str27);
                                            if (z55nqeg3 == null) {
                                                n1fObMQ.ul9uLJUM(str3, str27);
                                            } else {
                                                n1fObMQ.l844Z(str3, str27, z55nqeg3);
                                            }
                                            map4 = map23;
                                            it17 = it2;
                                        }
                                        map6 = map4;
                                        ListIterator listIterator4 = ku1ncc8j2.listIterator();
                                        int i12 = 0;
                                        while (true) {
                                            l3YuaMdA6 l3yuamda64 = (l3YuaMdA6) listIterator4;
                                            if (!l3yuamda64.hasNext()) {
                                                i12 = -1;
                                                break;
                                            }
                                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda64.next()).f6rOkeW, str3)) {
                                                break;
                                            }
                                            i12++;
                                        }
                                        if (i12 != -1) {
                                            wrzndvw5 = wrzndvw4;
                                            ku1ncc8j2.set(i12, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(i12), null, null, null, null, null, wrzndvw5.HFMOOd6dn, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097087));
                                        } else {
                                            wrzndvw5 = wrzndvw4;
                                        }
                                        wrzndvw4 = wrzndvw5;
                                        Ads_z4 = true;
                                    }
                                    oppTp4jub opptp4jub = oppTp4jub.ETXmI;
                                    ul9uLJUM = ul9uLJUM(qr9ukqjpj, vjwzdu, wrzndvw9, opptp4jub);
                                    oppTp4jub opptp4jub2 = oppTp4jub.ADIKda;
                                    if (ul9uLJUM) {
                                        ku1ncc8j = ku1ncc8j2;
                                        vjwzdu2 = vjwzdu;
                                        qr9ukqjpj2 = qr9ukqjpj;
                                        str4 = str3;
                                        j7 = j6;
                                        hashMap = hashMap3;
                                        arrayList = arrayList8;
                                        set = set4;
                                        biWD0 = biWD05;
                                        obj2 = null;
                                    } else {
                                        if (UgSSdblux(opptp4jub, vjwzdu, null)) {
                                            j7 = j6;
                                            biWD0 = biWD05;
                                        } else {
                                            List list8 = BeBZNROm.wZgCypW.QVd7WzeM;
                                            if (!list8.isEmpty()) {
                                                Iterator it18 = list8.iterator();
                                                while (it18.hasNext()) {
                                                    j7 = j6;
                                                    biWD0 = biWD05;
                                                    if (!biWD0.ADIKda(str3, l844Z((PiPCnBQ) it18.next())).isEmpty()) {
                                                        break;
                                                    }
                                                    biWD05 = biWD0;
                                                    j6 = j7;
                                                }
                                            }
                                            j7 = j6;
                                            biWD0 = biWD05;
                                            if (n1fObMQ.f6rOkeW(str3, BeBZNROm.wZgCypW) == null) {
                                                z5 = true;
                                                if (set4.contains(opptp4jub2) && z5) {
                                                    PiPCnBQ piPCnBQ = PiPCnBQ.ANCHOR_X;
                                                    Float f14 = (Float) map9.get(piPCnBQ);
                                                    float f15 = 0.5f;
                                                    ku1ncc8j = ku1ncc8j2;
                                                    if (f14 != null) {
                                                        f2 = f14.floatValue();
                                                    } else {
                                                        piPCnBQ.getClass();
                                                        int i13 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                                                        f2 = (i13 == 1 || i13 == 2) ? 100.0f : i13 != 3 ? (i13 == 4 || i13 == 5) ? 0.5f : f : 1.0f;
                                                    }
                                                    Float valueOf = Float.valueOf(f2);
                                                    PiPCnBQ piPCnBQ2 = PiPCnBQ.ANCHOR_Y;
                                                    Float f16 = (Float) map9.get(piPCnBQ2);
                                                    if (f16 != null) {
                                                        f3 = f16.floatValue();
                                                    } else {
                                                        piPCnBQ2.getClass();
                                                        int i14 = UeCjX.f6rOkeW[piPCnBQ2.ordinal()];
                                                        if (i14 == 1 || i14 == 2) {
                                                            f15 = 100.0f;
                                                        } else if (i14 == 3) {
                                                            f15 = 1.0f;
                                                        } else if (i14 != 4 && i14 != 5) {
                                                            f15 = f;
                                                        }
                                                        f3 = f15;
                                                    }
                                                    if (((Boolean) gDlMcAC.whjgU(str3, valueOf, Float.valueOf(f3))).booleanValue()) {
                                                        vjwzdu2 = vjwzdu;
                                                        qr9ukqjpj2 = qr9ukqjpj;
                                                        set = set4;
                                                        str4 = str3;
                                                        hashMap = hashMap3;
                                                        arrayList = arrayList8;
                                                        obj2 = null;
                                                        Ads_z4 = true;
                                                    }
                                                } else {
                                                    ku1ncc8j = ku1ncc8j2;
                                                }
                                                MLInfer_uJAF4F ujaf4f4 = ujaf4f2;
                                                vjwzdu2 = vjwzdu;
                                                qr9ukqjpj2 = qr9ukqjpj;
                                                set = set4;
                                                str4 = str3;
                                                hashMap = hashMap3;
                                                arrayList = arrayList8;
                                                long j17 = j7;
                                                obj2 = null;
                                                ADIKda(ujaf4f4, vjwzdu2, str4, opptp4jub, qr9ukqjpj2, j17, j);
                                                j7 = j17;
                                                Ads_z4 = true;
                                            }
                                        }
                                        z5 = false;
                                        if (set4.contains(opptp4jub2)) {
                                        }
                                        ku1ncc8j = ku1ncc8j2;
                                        MLInfer_uJAF4F ujaf4f42 = ujaf4f2;
                                        vjwzdu2 = vjwzdu;
                                        qr9ukqjpj2 = qr9ukqjpj;
                                        set = set4;
                                        str4 = str3;
                                        hashMap = hashMap3;
                                        arrayList = arrayList8;
                                        long j172 = j7;
                                        obj2 = null;
                                        ADIKda(ujaf4f42, vjwzdu2, str4, opptp4jub, qr9ukqjpj2, j172, j);
                                        j7 = j172;
                                        Ads_z4 = true;
                                    }
                                    boolean z9 = Ads_z4;
                                    for (oppTp4jub opptp4jub3 : oq9Xze3p.w1oFEcp8(oppTp4jub.AAWjF6fH, oppTp4jub.QVd7WzeM, oppTp4jub.yzolvGg, opptp4jub2)) {
                                        if (ul9uLJUM(qr9ukqjpj2, vjwzdu2, wrzndvw9, opptp4jub3)) {
                                            ADIKda(ujaf4f, vjwzdu2, str4, opptp4jub3, qr9ukqjpj2, j7, j);
                                            if (opptp4jub3 == opptp4jub2) {
                                                ListIterator listIterator5 = ku1ncc8j.listIterator();
                                                while (true) {
                                                    l3YuaMdA6 l3yuamda65 = (l3YuaMdA6) listIterator5;
                                                    if (!l3yuamda65.hasNext()) {
                                                        obj3 = obj2;
                                                        break;
                                                    }
                                                    obj3 = l3yuamda65.next();
                                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str4)) {
                                                        break;
                                                    }
                                                }
                                                final wrznDVW wrzndvw14 = (wrznDVW) obj3;
                                                if (wrzndvw14 == null) {
                                                    wrzndvw14 = wrzndvw9;
                                                }
                                                k2Ltq f6rOkeW8 = wrzndvw4.f6rOkeW();
                                                k2Ltq f6rOkeW9 = wrzndvw14.f6rOkeW();
                                                String str28 = wrzndvw14.f6rOkeW;
                                                if (f6rOkeW8.whjgU() > f && f6rOkeW8.f6rOkeW() > f && f6rOkeW9.whjgU() > f && f6rOkeW9.f6rOkeW() > f) {
                                                    str5 = str4;
                                                    wrznDVW wrzndvw15 = wrzndvw4;
                                                    if ((wrzndvw15.ul9uLJUM instanceof WqvhZ9) || (wrzndvw14.ul9uLJUM instanceof WqvhZ9)) {
                                                        wrzndvw4 = wrzndvw15;
                                                    } else {
                                                        PiPCnBQ piPCnBQ3 = PiPCnBQ.ANCHOR_X;
                                                        final int i15 = 0;
                                                        dLG4I dlg4i = new dLG4I() { // from class: wjgo3Bnd
                                                            @Override // defpackage.dLG4I
                                                            public final Object invoke(Object obj9) {
                                                                int i16 = i15;
                                                                Timeline_vJWZdu vjwzdu4 = vjwzdu2;
                                                                PiPCnBQ piPCnBQ4 = (PiPCnBQ) obj9;
                                                                switch (i16) {
                                                                    case 0:
                                                                        piPCnBQ4.getClass();
                                                                        break;
                                                                    default:
                                                                        piPCnBQ4.getClass();
                                                                        break;
                                                                }
                                                                return (Float) vjwzdu4.whjgU.get(piPCnBQ4);
                                                            }
                                                        };
                                                        List list9 = (List) map6.get(l844Z(piPCnBQ3));
                                                        if (list9 == null) {
                                                            list9 = isrlw8zyg3;
                                                        }
                                                        float whjgU = whjgU(j, piPCnBQ3, dlg4i, list9);
                                                        PiPCnBQ piPCnBQ4 = PiPCnBQ.ANCHOR_Y;
                                                        wrzndvw4 = wrzndvw15;
                                                        final int i16 = 1;
                                                        dLG4I dlg4i2 = new dLG4I() { // from class: wjgo3Bnd
                                                            @Override // defpackage.dLG4I
                                                            public final Object invoke(Object obj9) {
                                                                int i162 = i16;
                                                                Timeline_vJWZdu vjwzdu4 = vjwzdu2;
                                                                PiPCnBQ piPCnBQ42 = (PiPCnBQ) obj9;
                                                                switch (i162) {
                                                                    case 0:
                                                                        piPCnBQ42.getClass();
                                                                        break;
                                                                    default:
                                                                        piPCnBQ42.getClass();
                                                                        break;
                                                                }
                                                                return (Float) vjwzdu4.whjgU.get(piPCnBQ42);
                                                            }
                                                        };
                                                        List list10 = (List) map6.get(l844Z(piPCnBQ4));
                                                        if (list10 == null) {
                                                            list10 = isrlw8zyg3;
                                                        }
                                                        float whjgU2 = whjgU(j, piPCnBQ4, dlg4i2, list10);
                                                        final int i17 = 0;
                                                        final int i18 = 1;
                                                        Iterator it19 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(PiPCnBQ.POSITION_X, Float.valueOf((f6rOkeW8.whjgU() * whjgU) - (f6rOkeW9.whjgU() * whjgU(j, piPCnBQ3, new dLG4I() { // from class: ZzhtWgm8
                                                            @Override // defpackage.dLG4I
                                                            public final Object invoke(Object obj9) {
                                                                int i19 = i17;
                                                                wrznDVW wrzndvw16 = wrzndvw14;
                                                                MLInfer_uJAF4F ujaf4f5 = ujaf4f;
                                                                PiPCnBQ piPCnBQ5 = (PiPCnBQ) obj9;
                                                                switch (i19) {
                                                                    case 0:
                                                                        piPCnBQ5.getClass();
                                                                        break;
                                                                    default:
                                                                        piPCnBQ5.getClass();
                                                                        break;
                                                                }
                                                                return (Float) ((t5tKsKVF0) ujaf4f5.QVd7WzeM).ul9uLJUM(piPCnBQ5).get(wrzndvw16.f6rOkeW);
                                                            }
                                                        }, biWD0.ADIKda(str28, l844Z(piPCnBQ3)))))), new DataModel_yluye(PiPCnBQ.POSITION_Y, Float.valueOf((f6rOkeW8.f6rOkeW() * whjgU2) - (f6rOkeW9.f6rOkeW() * whjgU(j, piPCnBQ4, new dLG4I() { // from class: ZzhtWgm8
                                                            @Override // defpackage.dLG4I
                                                            public final Object invoke(Object obj9) {
                                                                int i19 = i18;
                                                                wrznDVW wrzndvw16 = wrzndvw14;
                                                                MLInfer_uJAF4F ujaf4f5 = ujaf4f;
                                                                PiPCnBQ piPCnBQ5 = (PiPCnBQ) obj9;
                                                                switch (i19) {
                                                                    case 0:
                                                                        piPCnBQ5.getClass();
                                                                        break;
                                                                    default:
                                                                        piPCnBQ5.getClass();
                                                                        break;
                                                                }
                                                                return (Float) ((t5tKsKVF0) ujaf4f5.QVd7WzeM).ul9uLJUM(piPCnBQ5).get(wrzndvw16.f6rOkeW);
                                                            }
                                                        }, biWD0.ADIKda(str28, l844Z(piPCnBQ4))))))).iterator();
                                                        while (it19.hasNext()) {
                                                            DataModel_yluye yluyeVar3 = (DataModel_yluye) it19.next();
                                                            PiPCnBQ piPCnBQ5 = (PiPCnBQ) yluyeVar3.ADIKda;
                                                            float floatValue = ((Number) yluyeVar3.AAWjF6fH).floatValue();
                                                            if (floatValue != f) {
                                                                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) ujaf4f.QVd7WzeM;
                                                                t5tkskvf0.HFMOOd6dn(str28, piPCnBQ5, t5tkskvf0.f6rOkeW(str28, piPCnBQ5) + floatValue);
                                                                String l844Z = l844Z(piPCnBQ5);
                                                                List<AXn6vn2N> ADIKda = biWD0.ADIKda(str28, l844Z);
                                                                if (!ADIKda.isEmpty() && Ads_z) {
                                                                    it = it19;
                                                                    ArrayList arrayList21 = new ArrayList(vughN.nRQYckxJL(ADIKda, 10));
                                                                    for (AXn6vn2N aXn6vn2N : ADIKda) {
                                                                        arrayList21.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, aXn6vn2N.QVd7WzeM + floatValue, null, null, null, 0, null, null, null, null, 2043));
                                                                    }
                                                                    biWD0.UgSSdblux(str28, l844Z, arrayList21);
                                                                    it19 = it;
                                                                }
                                                            }
                                                            it = it19;
                                                            it19 = it;
                                                        }
                                                    }
                                                    z9 = true;
                                                }
                                            }
                                            str5 = str4;
                                            z9 = true;
                                        } else {
                                            str5 = str4;
                                        }
                                        vjwzdu2 = vjwzdu;
                                        qr9ukqjpj2 = qr9ukqjpj;
                                        str4 = str5;
                                    }
                                    ujaf4f3 = ujaf4f;
                                    j11 = j;
                                    str = str4;
                                    z2 = z9;
                                }
                            }
                        }
                        map2 = map10;
                        biWD03 = biWD08;
                        n1fObMQ2 = n1fObMQ5;
                        f6rOkeW2 = null;
                        if (f6rOkeW2 != null) {
                        }
                    } else {
                        bR5hKZl9 = bR5hKZl92;
                        map = map11;
                        map2 = map10;
                        biWD03 = biWD08;
                        n1fObMQ2 = n1fObMQ5;
                    }
                    z3 = false;
                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu3, wrzndvw9, oppTp4jub.LyrUgTu)) {
                    }
                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu, wrzndvw9, oppTp4jub.K9OlLG)) {
                    }
                    if (ul9uLJUM(qr9ukqjpj3, vjwzdu, wrzndvw9, oppTp4jub.VqSO4Lt)) {
                    }
                    wrzndvw9 = wrzndvw3;
                    if (ul9uLJUM(qr9ukqjpj, vjwzdu, wrzndvw9, oppTp4jub.wZgCypW)) {
                    }
                    oppTp4jub opptp4jub4 = oppTp4jub.ETXmI;
                    ul9uLJUM = ul9uLJUM(qr9ukqjpj, vjwzdu, wrzndvw9, opptp4jub4);
                    oppTp4jub opptp4jub22 = oppTp4jub.ADIKda;
                    if (ul9uLJUM) {
                    }
                    boolean z92 = Ads_z4;
                    while (r17.hasNext()) {
                    }
                    ujaf4f3 = ujaf4f;
                    j11 = j;
                    str = str4;
                    z2 = z92;
                } else {
                    ku1ncc8j = ku1ncc8j3;
                    set = set3;
                    arrayList = arrayList6;
                    hashMap = hashMap4;
                    arrayList2 = arrayList7;
                    str = str11;
                    leA3oG = leA3oG3;
                    biWD0 = biWD08;
                    n1fObMQ = n1fObMQ5;
                    z2 = false;
                }
                set2 = set;
                if (!set2.contains(oppTp4jub.rj2oTU) || yR5qZM == null) {
                    biWD02 = biWD0;
                    arrayList3 = arrayList2;
                    str2 = str;
                    leA3oG2 = leA3oG;
                } else {
                    leA3oG2 = leA3oG;
                    if (pCMOplmOO(yR5qZM, wrzndvw9, leA3oG2)) {
                        BiWD0 biWD012 = biWD0;
                        String str29 = str;
                        LFg4D8FG YjE2wtb2 = Timeline_xc1.YjE2wtb2((DataModel_ku1nCC8J) ujaf4f3.AAWjF6fH, biWD012, (LeA3oG) ujaf4f3.LyrUgTu, yR5qZM, str29, j11, j2);
                        biWD02 = biWD012;
                        str2 = str29;
                        boolean z10 = !YjE2wtb2.f6rOkeW.isEmpty() ? true : z2;
                        if (YjE2wtb2.ul9uLJUM) {
                            arrayList3 = arrayList2;
                            arrayList3.add(str2);
                        } else {
                            arrayList3 = arrayList2;
                        }
                        z2 = z10;
                    } else {
                        biWD02 = biWD0;
                        arrayList3 = arrayList2;
                        str2 = str;
                    }
                }
                arrayList4 = arrayList;
                if (z2) {
                    arrayList4.add(str2);
                }
            }
            qr9ukqjpj3 = qr9ukqjpj;
            j11 = j;
            arrayList6 = arrayList4;
            set3 = set2;
            n1fObMQ5 = n1fObMQ;
            leA3oG3 = leA3oG2;
            z7 = Ads_z;
            ku1ncc8j3 = ku1ncc8j;
            biWD08 = biWD02;
            hashMap4 = hashMap;
            vjwzdu3 = vjwzdu;
            arrayList7 = arrayList3;
            ujaf4f3 = ujaf4f;
        }
        KeyflawPresetEffectsHelper.endLayerKeyframeMapping();
        return new g414i4Hq(arrayList6, hashMap4, arrayList7);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f6rOkeW(oppTp4jub opptp4jub, wrznDVW wrzndvw) {
        opptp4jub.getClass();
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        rMiNPd rminpd = wrzndvw.ezDzCv6;
        boolean Ads_z = rminpd == rMiNPd.AUDIO;
        boolean z2 = rminpd == rMiNPd.CAMERA || rminpd == rMiNPd.LIGHT;
        switch (opptp4jub.ordinal()) {
            case 0:
            case 2:
                return !Ads_z;
            case 1:
            case 4:
                if (Ads_z || z2) {
                }
                break;
            case 3:
                if (Ads_z || z2 || (bR5hKZl9 instanceof WqvhZ9)) {
                }
                break;
            case 5:
            case 6:
                if (Ads_z || z2) {
                }
                break;
            case 7:
                return Timeline_G5BExk.TDDkpbJnh(rminpd);
            case 8:
                return Timeline_G5BExk.SdXBdlhcv(rminpd);
            case 9:
                return bR5hKZl9 instanceof yNf4kkN;
            case 10:
                if (!Ads_z) {
                }
                break;
            default:
                Analytics_hLre3N.ADIKda();
                return false;
        }
    }

    public static String l844Z(PiPCnBQ piPCnBQ) {
        hdYbi.QVd7WzeM.getClass();
        return Model3D_ts1.yzolvGg(piPCnBQ).ADIKda;
    }

    public static boolean pCMOplmOO(YR5qZM yR5qZM, wrznDVW wrzndvw, LeA3oG leA3oG) {
        boolean wZgCypW;
        yR5qZM.getClass();
        wrzndvw.getClass();
        String str = wrzndvw.f6rOkeW;
        leA3oG.getClass();
        ArrayList arrayList = yR5qZM.l844Z;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                L3Aipom l3Aipom = (L3Aipom) obj;
                String str2 = l3Aipom.f6rOkeW;
                if (DepthMeshTextureRenderer.DeqBrqJkz(str2) != null) {
                    wZgCypW = EffectDef_kpF3wsvz.efpUr(yR5qZM.f6rOkeW, str);
                } else if (str2.startsWith("fx:")) {
                    List ul9uLJUM = leA3oG.ul9uLJUM(str);
                    if (!ul9uLJUM.isEmpty()) {
                        Iterator it = ul9uLJUM.iterator();
                        while (it.hasNext()) {
                            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).whjgU, l3Aipom.ezDzCv6)) {
                                wZgCypW = true;
                                break;
                            }
                        }
                    }
                    wZgCypW = false;
                } else {
                    wZgCypW = Timeline_xc1.wZgCypW(str2, yR5qZM, wrzndvw);
                }
                if (wZgCypW) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean ul9uLJUM(qR9uKQjPj qr9ukqjpj, Timeline_vJWZdu vjwzdu, wrznDVW wrzndvw, oppTp4jub opptp4jub) {
        return qr9ukqjpj.f6rOkeW.contains(opptp4jub) && vjwzdu != null && ETXmI(opptp4jub, vjwzdu) && f6rOkeW(opptp4jub, wrzndvw);
    }

    public static final float whjgU(long j, PiPCnBQ piPCnBQ, dLG4I dlg4i, List list) {
        float f;
        Float f2 = (Float) dlg4i.invoke(piPCnBQ);
        if (f2 != null) {
            f = f2.floatValue();
        } else {
            piPCnBQ.getClass();
            int i = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
            f = (i == 1 || i == 2) ? 100.0f : i != 3 ? (i == 4 || i == 5) ? 0.5f : TimelineKeyframeEngine.ezDzCv6 : 1.0f;
        }
        return list.isEmpty() ? f : DepthMeshTextureRenderer.lfEweIeJ(list, j, f);
    }

    public static HP53d0 yzolvGg(oppTp4jub opptp4jub, Timeline_vJWZdu vjwzdu, YR5qZM yR5qZM, ArrayList arrayList, LeA3oG leA3oG) {
        opptp4jub.getClass();
        leA3oG.getClass();
        oppTp4jub opptp4jub2 = oppTp4jub.rj2oTU;
        HP53d0 hP53d0 = HP53d0.yzolvGg;
        int i = 0;
        if (opptp4jub == opptp4jub2) {
            if (yR5qZM == null) {
                return HP53d0.ETXmI;
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (pCMOplmOO(yR5qZM, (wrznDVW) obj, leA3oG)) {
                        return null;
                    }
                }
            }
            return hP53d0;
        }
        if (vjwzdu == null) {
            return HP53d0.ADIKda;
        }
        if (opptp4jub == oppTp4jub.qLct9R1Ik && !(vjwzdu.f6rOkeW.ul9uLJUM instanceof yNf4kkN)) {
            return HP53d0.QVd7WzeM;
        }
        if (!ETXmI(opptp4jub, vjwzdu)) {
            return HP53d0.AAWjF6fH;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                if (f6rOkeW(opptp4jub, (wrznDVW) obj2)) {
                    return null;
                }
            }
        }
        return hP53d0;
    }
}
