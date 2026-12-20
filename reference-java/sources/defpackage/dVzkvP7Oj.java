package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class dVzkvP7Oj {
    public static final ArrayList f6rOkeW;
    public static final Map whjgU;

    static {
        ArrayList arrayList = new ArrayList();
        OymPr oymPr = oppTp4jub.O6GpiiET;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (bkdhlj.hasNext()) {
            Object next = bkdhlj.next();
            if (((oppTp4jub) next) != oppTp4jub.rj2oTU) {
                arrayList.add(next);
            }
        }
        f6rOkeW = arrayList;
        whjgU = P70L5.VIhQS3(new DataModel_yluye(oppTp4jub.ADIKda, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y, PiPCnBQ.POSITION_Z), Timeline_xc1.LjzdkTaiR(BeBZNROm.yzolvGg))), new DataModel_yluye(oppTp4jub.AAWjF6fH, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.SCALE_X, PiPCnBQ.SCALE_Y), Timeline_xc1.LjzdkTaiR(BeBZNROm.LyrUgTu))), new DataModel_yluye(oppTp4jub.QVd7WzeM, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.ROTATION, PiPCnBQ.ROTATION_X, PiPCnBQ.ROTATION_Y), oq9Xze3p.w1oFEcp8(BeBZNROm.K9OlLG, BeBZNROm.VqSO4Lt, BeBZNROm.qLct9R1Ik))), new DataModel_yluye(oppTp4jub.ETXmI, new DataModel_yluye(oq9Xze3p.w1oFEcp8(PiPCnBQ.ANCHOR_X, PiPCnBQ.ANCHOR_Y), Timeline_xc1.LjzdkTaiR(BeBZNROm.wZgCypW))), new DataModel_yluye(oppTp4jub.yzolvGg, new DataModel_yluye(Timeline_xc1.LjzdkTaiR(PiPCnBQ.OPACITY), Timeline_xc1.LjzdkTaiR(BeBZNROm.rj2oTU))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Timeline_vJWZdu ezDzCv6(Timeline_vJWZdu vjwzdu, Set set) {
        Map map;
        iSrlW8ZYG isrlw8zyg;
        iSrlW8ZYG isrlw8zyg2;
        boolean Ads_z;
        HashSet hashSet;
        String str;
        String str2;
        BR5hKZl9 osrqzj57Var;
        List list;
        ib3rYY ib3ryy;
        wrznDVW wrzndvw = vjwzdu.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            map = whjgU;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            if (map.containsKey((oppTp4jub) next)) {
                arrayList.add(next);
            }
        }
        Set f14kZkD = BVWVeKmIb.f14kZkD(arrayList);
        Set QVd7WzeM = f14kZkD.contains(oppTp4jub.ADIKda) ? MediaCodec_L8WylxF6.QVd7WzeM(f14kZkD, oppTp4jub.ETXmI) : f14kZkD;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = QVd7WzeM.iterator();
        while (it2.hasNext()) {
            kD6XDyk.rinpGNjq6((Iterable) ((DataModel_yluye) P70L5.EdgpIq((oppTp4jub) it2.next(), map)).ADIKda, arrayList2);
        }
        Set<PiPCnBQ> veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = f14kZkD.iterator();
        while (it3.hasNext()) {
            kD6XDyk.rinpGNjq6((Iterable) ((DataModel_yluye) P70L5.EdgpIq((oppTp4jub) it3.next(), map)).AAWjF6fH, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList4.add(((BeBZNROm) obj).ADIKda);
        }
        Set f14kZkD2 = BVWVeKmIb.f14kZkD(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (PiPCnBQ piPCnBQ : veVFw0SX) {
            hdYbi.QVd7WzeM.getClass();
            arrayList5.add(Model3D_ts1.yzolvGg(piPCnBQ).ADIKda);
        }
        Set f14kZkD3 = BVWVeKmIb.f14kZkD(arrayList5);
        boolean contains = set.contains(oppTp4jub.LyrUgTu);
        iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
        if (contains) {
            List list2 = vjwzdu.l844Z;
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList6.add(HyAptSK.whjgU((HyAptSK) it4.next(), null, false, null, LQieKsISC.ADIKda, null, 47));
            }
            isrlw8zyg = arrayList6;
        } else {
            isrlw8zyg = isrlw8zyg3;
        }
        HashSet hashSet2 = new HashSet();
        Iterator<E> it5 = isrlw8zyg.iterator();
        while (it5.hasNext()) {
            hashSet2.add(((HyAptSK) it5.next()).f6rOkeW);
        }
        if (set.contains(oppTp4jub.K9OlLG)) {
            List list3 = wrzndvw.wZgCypW;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : list3) {
                if (!((l7wYZH) obj2).ul9uLJUM()) {
                    arrayList7.add(obj2);
                }
            }
            isrlw8zyg2 = arrayList7;
        } else {
            isrlw8zyg2 = isrlw8zyg3;
        }
        Iterator<E> it6 = isrlw8zyg2.iterator();
        while (it6.hasNext()) {
            String str3 = ((l7wYZH) it6.next()).f6rOkeW;
            str3.getClass();
            Da39ps whjgU2 = VYOb3qYYf.whjgU();
            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(whjgU2, 10));
            Iterator<E> it7 = whjgU2.iterator();
            while (it7.hasNext()) {
                arrayList8.add(EffectDef_vg0.rGxYDgGQl(str3, (VYOb3qYYf) it7.next()));
            }
            kD6XDyk.rinpGNjq6(arrayList8, f14kZkD3);
        }
        ib3rYY f6rOkeW2 = (!set.contains(oppTp4jub.VqSO4Lt) || (ib3ryy = wrzndvw.K9OlLG) == null) ? null : ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, null, null, 445);
        if (f6rOkeW2 != null && (list = f6rOkeW2.pCMOplmOO) != null) {
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                for (String str4 : EffectDef_dw.LjzdkTaiR(((u6rhnCywH) it8.next()).f6rOkeW)) {
                    f14kZkD3.add(str4);
                    f14kZkD2.add(str4);
                }
            }
        }
        oppTp4jub opptp4jub = oppTp4jub.wZgCypW;
        if (set.contains(opptp4jub)) {
            for (String str5 : aLKkE.f6rOkeW) {
                f14kZkD3.add(str5);
                f14kZkD2.add(str5);
            }
        }
        if (set.contains(oppTp4jub.qLct9R1Ik)) {
            kD6XDyk.rinpGNjq6(m89cWBg3t.f6rOkeW, f14kZkD3);
        }
        boolean contains2 = set.contains(opptp4jub);
        String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
        String str6 = wrzndvw.whjgU;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        boolean z2 = bR5hKZl9 instanceof yNf4kkN;
        rMiNPd rminpd = (z2 || (bR5hKZl9 instanceof WqvhZ9) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof xnXlp) || (bR5hKZl9 instanceof CHcog)) ? wrzndvw.ezDzCv6 : rMiNPd.SOLID;
        k2Ltq f6rOkeW3 = wrzndvw.f6rOkeW();
        if (!z2) {
            Ads_z = contains2;
            hashSet = hashSet2;
            str = null;
            str2 = str6;
            if (bR5hKZl9 instanceof WqvhZ9) {
                WqvhZ9 wqvhZ9 = (WqvhZ9) bR5hKZl9;
                osrqzj57Var = new WqvhZ9(null, wqvhZ9.whjgU, wqvhZ9.ezDzCv6, wqvhZ9.ul9uLJUM, null, 17);
            } else if (bR5hKZl9 instanceof Qcmk62) {
                osrqzj57Var = new Qcmk62(((Qcmk62) bR5hKZl9).f6rOkeW, 6, str);
            } else if (!(bR5hKZl9 instanceof p1HJVeMJ1) && !(bR5hKZl9 instanceof xnXlp)) {
                if (bR5hKZl9 instanceof CHcog) {
                    bR5hKZl9 = new CHcog(3);
                } else {
                    float whjgU3 = f6rOkeW3.whjgU();
                    float f = whjgU3 < 1.0f ? 1.0f : whjgU3;
                    float f6rOkeW4 = f6rOkeW3.f6rOkeW();
                    osrqzj57Var = new osrqzj57(4294967295L, f, f6rOkeW4 < 1.0f ? 1.0f : f6rOkeW4, null);
                }
            }
            wrznDVW wrzndvw2 = new wrznDVW(UhKhm3qDn, str2, rminpd, osrqzj57Var, null, false, !Ads_z ? wrzndvw.HFMOOd6dn : et8I6.NORMAL, wrzndvw.pCMOplmOO, 0L, null, null, wrzndvw.ETXmI, wrzndvw.yzolvGg, wrzndvw.LyrUgTu, isrlw8zyg2, f6rOkeW2, null, null, null, false, null, 2033200);
            Map map2 = vjwzdu.whjgU;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (veVFw0SX.contains((PiPCnBQ) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map map3 = vjwzdu.ezDzCv6;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                String str7 = (String) entry2.getKey();
                HashSet hashSet3 = hashSet;
                if (!((List) entry2.getValue()).isEmpty() && ul9uLJUM(f14kZkD3, hashSet3, str7)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
                hashSet = hashSet3;
            }
            HashSet hashSet4 = hashSet;
            Map map4 = vjwzdu.ul9uLJUM;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : map4.entrySet()) {
                String str8 = (String) entry3.getKey();
                if (f14kZkD2.contains(str8) || ul9uLJUM(f14kZkD3, hashSet4, str8)) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            return new Timeline_vJWZdu(wrzndvw2, linkedHashMap, linkedHashMap2, linkedHashMap3, isrlw8zyg, true, !Ads_z ? vjwzdu.HFMOOd6dn : str, !Ads_z ? vjwzdu.pCMOplmOO : str, !Ads_z ? vjwzdu.ADIKda : str, !Ads_z ? vjwzdu.AAWjF6fH : str, null, null);
        }
        str2 = str6;
        Ads_z = contains2;
        str = null;
        hashSet = hashSet2;
        bR5hKZl9 = yNf4kkN.f6rOkeW((yNf4kkN) bR5hKZl9, "Aa", TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, isrlw8zyg3, null, null, null, null, null, null, null, 2056190);
        osrqzj57Var = bR5hKZl9;
        wrznDVW wrzndvw22 = new wrznDVW(UhKhm3qDn, str2, rminpd, osrqzj57Var, null, false, !Ads_z ? wrzndvw.HFMOOd6dn : et8I6.NORMAL, wrzndvw.pCMOplmOO, 0L, null, null, wrzndvw.ETXmI, wrzndvw.yzolvGg, wrzndvw.LyrUgTu, isrlw8zyg2, f6rOkeW2, null, null, null, false, null, 2033200);
        Map map22 = vjwzdu.whjgU;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        while (r2.hasNext()) {
        }
        Map map32 = vjwzdu.ezDzCv6;
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        while (r2.hasNext()) {
        }
        HashSet hashSet42 = hashSet;
        Map map42 = vjwzdu.ul9uLJUM;
        LinkedHashMap linkedHashMap32 = new LinkedHashMap();
        while (r2.hasNext()) {
        }
        return new Timeline_vJWZdu(wrzndvw22, linkedHashMap4, linkedHashMap22, linkedHashMap32, isrlw8zyg, true, !Ads_z ? vjwzdu.HFMOOd6dn : str, !Ads_z ? vjwzdu.pCMOplmOO : str, !Ads_z ? vjwzdu.ADIKda : str, !Ads_z ? vjwzdu.AAWjF6fH : str, null, null);
    }

    public static String f6rOkeW(String str, String str2) {
        str.getClass();
        str2.getClass();
        Pattern compile = Pattern.compile("[\\p{Cntrl}]");
        compile.getClass();
        String replaceAll = compile.matcher(str).replaceAll(" ");
        replaceAll.getClass();
        String DVehOvVpO = FrFCZD.DVehOvVpO(60, FrFCZD.KGq6Kc274(replaceAll).toString());
        if (DVehOvVpO.length() != 0) {
            return DVehOvVpO;
        }
        String DVehOvVpO2 = FrFCZD.DVehOvVpO(60, FrFCZD.KGq6Kc274(str2).toString());
        return DVehOvVpO2.length() == 0 ? "Preset" : DVehOvVpO2;
    }

    public static final boolean ul9uLJUM(Set set, HashSet hashSet, String str) {
        String str2;
        if (set.contains(str)) {
            return true;
        }
        str.getClass();
        if (!str.startsWith("fx:")) {
            return false;
        }
        if (str.startsWith("fx:")) {
            String IlzY9q = FrFCZD.IlzY9q(str, "fx:");
            str2 = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
        } else {
            str2 = null;
        }
        return BVWVeKmIb.IlzY9q(hashSet, str2);
    }

    public static boolean whjgU(oppTp4jub opptp4jub, Timeline_vJWZdu vjwzdu) {
        opptp4jub.getClass();
        vjwzdu.getClass();
        if (opptp4jub == oppTp4jub.rj2oTU || vjwzdu.f6rOkeW.ezDzCv6 == rMiNPd.AUDIO) {
            return false;
        }
        Map map = lIfAVD.f6rOkeW;
        return lIfAVD.ETXmI(opptp4jub, vjwzdu);
    }
}
