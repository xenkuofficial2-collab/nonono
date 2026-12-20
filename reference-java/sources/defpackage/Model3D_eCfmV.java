package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_eCfmV {
    public final Set AAWjF6fH;
    public final Set ADIKda;
    public final RBMrQ ETXmI;
    public final Map HFMOOd6dn;
    public final Timeline_DK9QFO K9OlLG;
    public final boolean LyrUgTu;
    public final Set QVd7WzeM;
    public final Set UgSSdblux;
    public final String VqSO4Lt;
    public final long ezDzCv6;
    public final Timeline_CIEeezFy f6rOkeW;
    public final Map l844Z;
    public final Set pCMOplmOO;
    public final g2n78u6N2 qLct9R1Ik;
    public final PoseTrack_gUo9vfan ul9uLJUM;
    public final hykPaUvU wZgCypW;
    public final String whjgU;
    public final long yzolvGg;

    public Model3D_eCfmV(Timeline_CIEeezFy cIEeezFy, String str, long j, PoseTrack_gUo9vfan guo9vfan, Map map, Set set, Map map2, Set set2, Set set3, Set set4, Set set5, RBMrQ rBMrQ, long j2, boolean Ads_z, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo, String str2) {
        this.f6rOkeW = cIEeezFy;
        this.whjgU = str;
        this.ezDzCv6 = j;
        this.ul9uLJUM = guo9vfan;
        this.l844Z = map;
        this.UgSSdblux = set;
        this.HFMOOd6dn = map2;
        this.pCMOplmOO = set2;
        this.ADIKda = set3;
        this.AAWjF6fH = set4;
        this.QVd7WzeM = set5;
        this.ETXmI = rBMrQ;
        this.yzolvGg = j2;
        this.LyrUgTu = Ads_z;
        this.wZgCypW = hykpauvu;
        this.K9OlLG = dk9qfo;
        this.VqSO4Lt = str2;
        List list = g2n78u6N2.ul9uLJUM;
        this.qLct9R1Ik = EffectDef_wUzRf.UhKhm3qDn(guo9vfan);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        if (r5 == null) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataModel_yluye AAWjF6fH(Model3D_eCfmV ecfmv, AQxJ86p36 aQxJ86p36, Map map) {
        Float valueOf;
        H2ruV h2ruV;
        Object qTFpCLH;
        H2ruV h2ruV2;
        Object obj;
        Object qTFpCLH2;
        H2ruV h2ruV3;
        Model3D_eCfmV ecfmv2 = ecfmv;
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        ecfmv2.getClass();
        aQxJ86p36.getClass();
        map.getClass();
        X6fMYNBX whjgU = aQxJ86p36.whjgU();
        if (whjgU == null) {
            return new DataModel_yluye(ecfmv2, 0);
        }
        ArrayList arrayList = whjgU.whjgU;
        QYVbb qYVbb = whjgU.UgSSdblux;
        QYVbb qYVbb2 = whjgU.l844Z;
        String str = whjgU.f6rOkeW;
        ArrayList arrayList2 = whjgU.ezDzCv6;
        String str2 = whjgU.ul9uLJUM;
        H2ruV pCMOplmOO = pCMOplmOO(str2, map);
        H2ruV pCMOplmOO2 = pCMOplmOO(str, map);
        H2ruV pCMOplmOO3 = pCMOplmOO(qYVbb2.whjgU, map);
        if (pCMOplmOO3 != null) {
            H2ruV pCMOplmOO4 = pCMOplmOO(qYVbb.whjgU, map);
            valueOf = pCMOplmOO4 != null ? Float.valueOf(QVd7WzeM(pCMOplmOO3, pCMOplmOO4)) : null;
        }
        valueOf = (pCMOplmOO == null || pCMOplmOO2 == null) ? null : Float.valueOf(QVd7WzeM(pCMOplmOO, pCMOplmOO2) * 0.5f);
        if (valueOf == null || valueOf.floatValue() <= 1.0E-4f) {
            return new DataModel_yluye(ecfmv2, 0);
        }
        ArrayList arrayList3 = new ArrayList();
        if (pCMOplmOO != null) {
            H2ruV pCMOplmOO5 = pCMOplmOO((String) BVWVeKmIb.Jtx7w0m(arrayList2), map);
            if (pCMOplmOO5 != null || (pCMOplmOO5 = pCMOplmOO((String) BVWVeKmIb.NrZbcH(arrayList), map)) != null) {
                pCMOplmOO2 = pCMOplmOO5;
            }
            if (pCMOplmOO2 != null) {
                try {
                    qTFpCLH2 = pCMOplmOO.ezDzCv6(pCMOplmOO2).UgSSdblux();
                } catch (Throwable th) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    qTFpCLH2 = null;
                }
                h2ruV3 = (H2ruV) qTFpCLH2;
            } else {
                h2ruV3 = null;
            }
            float floatValue = valueOf.floatValue() * 0.26f;
            if (h2ruV3 != null) {
                pCMOplmOO = pCMOplmOO.ul9uLJUM(h2ruV3.l844Z(floatValue));
            }
            h2ruV = null;
            arrayList3.add(new gRBUzkJ(floatValue, pCMOplmOO, null, str2));
        } else {
            h2ruV = null;
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList, Timeline_xc1.LjzdkTaiR(str));
        String str3 = (String) BVWVeKmIb.Jtx7w0m(arrayList2);
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList UwABhz2 = BVWVeKmIb.UwABhz(Timeline_xc1.LjzdkTaiR(str3), UwABhz);
        int size = UwABhz2.size() - 1;
        int i = 0;
        while (i < size) {
            String str4 = (String) UwABhz2.get(i);
            int i2 = i + 1;
            String str5 = (String) UwABhz2.get(i2);
            int i3 = size;
            ArrayList arrayList4 = arrayList3;
            float f = EffectDef_kpF3wsvz.efpUr(UwABhz2.get(i), str) ? 0.3f : 0.27f;
            Float f2 = valueOf;
            H2ruV h2ruV4 = h2ruV;
            ADIKda(arrayList4, f2, map, str4, str5, f);
            arrayList3 = arrayList4;
            valueOf = f2;
            i = i2;
            h2ruV = h2ruV4;
            size = i3;
        }
        H2ruV h2ruV5 = h2ruV;
        Float f3 = valueOf;
        ArrayList arrayList5 = arrayList3;
        String str6 = (String) BVWVeKmIb.Jtx7w0m(arrayList2);
        if (str6 != null) {
            String str7 = (String) BVWVeKmIb.rhcemTaC(arrayList2, 1);
            ADIKda(arrayList5, f3, map, str6, str7 == null ? str2 : str7, 0.12f);
        }
        for (QYVbb qYVbb3 : oq9Xze3p.w1oFEcp8(qYVbb2, qYVbb)) {
            ADIKda(arrayList5, f3, map, qYVbb3.whjgU, qYVbb3.ezDzCv6, 0.12f);
            ADIKda(arrayList5, f3, map, qYVbb3.ezDzCv6, qYVbb3.ul9uLJUM, 0.1f);
            ADIKda(arrayList5, f3, map, qYVbb3.l844Z, qYVbb3.UgSSdblux, 0.17f);
            ADIKda(arrayList5, f3, map, qYVbb3.UgSSdblux, qYVbb3.HFMOOd6dn, 0.12f);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList5.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList5.get(i4);
            i4++;
            if (hashSet.add(((gRBUzkJ) obj2).f6rOkeW)) {
                arrayList6.add(obj2);
            }
        }
        if (arrayList6.isEmpty()) {
            return new DataModel_yluye(ecfmv2, 0);
        }
        try {
            PoseTrack_gUo9vfan ICM9sxe = ecfmv2.ICM9sxe();
            Float efpUr = ecfmv2.efpUr();
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
            int size3 = arrayList6.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList6.get(i5);
                i5++;
                arrayList7.add(((gRBUzkJ) obj3).f6rOkeW);
            }
            J3bWI ADIKda = vyuNBw.ADIKda(ICM9sxe, efpUr, arrayList7, true);
            gA2SNIbCA ga2snibca = ADIKda instanceof gA2SNIbCA ? (gA2SNIbCA) ADIKda : h2ruV5;
            qTFpCLH = ga2snibca != 0 ? ga2snibca.f6rOkeW : h2ruV5;
        } catch (Throwable th2) {
            qTFpCLH = new DataModel_QTFpCLH(th2);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = h2ruV5;
        }
        Map map2 = (Map) qTFpCLH;
        if (map2 == null) {
            map2 = LQieKsISC.ADIKda;
        }
        int size4 = arrayList6.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList6.get(i6);
            i6++;
            gRBUzkJ grbuzkj = (gRBUzkJ) obj4;
            String str8 = grbuzkj.f6rOkeW;
            tCN3uD tcn3ud = (tCN3uD) map2.get(str8);
            H2ruV h2ruV6 = tcn3ud == null ? new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) : ETXmI(map, grbuzkj, tcn3ud, grbuzkj.whjgU);
            H2ruV ETXmI = (tcn3ud == null || (h2ruV2 = grbuzkj.ezDzCv6) == null) ? h2ruV5 : ETXmI(map, grbuzkj, tcn3ud, h2ruV2);
            Iterator it = ecfmv2.ul9uLJUM.efpUr.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = h2ruV5;
                    break;
                }
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((WTz79Z) obj).whjgU, str8)) {
                    break;
                }
            }
            WTz79Z wTz79Z = (WTz79Z) obj;
            float f4 = grbuzkj.ul9uLJUM;
            if (wTz79Z != null) {
                Model3D_eCfmV vw9q9qHLp = ecfmv2.vw9q9qHLp(WTz79Z.f6rOkeW(wTz79Z, null, h2ruV6, f4, ETXmI, 3));
                if (vw9q9qHLp != ecfmv2) {
                    i7++;
                    ecfmv2 = vw9q9qHLp;
                }
            } else {
                DataModel_yluye whjgU2 = ecfmv2.whjgU(f4, h2ruV6, ETXmI, str8);
                Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) whjgU2.ADIKda;
                if (((String) whjgU2.AAWjF6fH).length() > 0) {
                    i7++;
                    ecfmv2 = ecfmv3;
                }
            }
        }
        return new DataModel_yluye(ecfmv2, Integer.valueOf(i7));
    }

    public static final void ADIKda(ArrayList arrayList, Float f, Map map, String str, String str2, float f2) {
        H2ruV pCMOplmOO;
        H2ruV pCMOplmOO2 = pCMOplmOO(str, map);
        if (pCMOplmOO2 == null || (pCMOplmOO = pCMOplmOO(str2, map)) == null || QVd7WzeM(pCMOplmOO2, pCMOplmOO) <= 1.0E-4f) {
            return;
        }
        if (str != null) {
            arrayList.add(new gRBUzkJ(f.floatValue() * f2, pCMOplmOO2, pCMOplmOO, str));
        } else {
            Analytics_hLre3N.wZgCypW("Required value was null.");
        }
    }

    public static final H2ruV ETXmI(Map map, gRBUzkJ grbuzkj, tCN3uD tcn3ud, H2ruV h2ruV) {
        H2ruV h2ruV2 = (H2ruV) map.get(grbuzkj.f6rOkeW);
        if (h2ruV2 == null) {
            h2ruV2 = tcn3ud.f6rOkeW;
        }
        H2ruV ezDzCv6 = h2ruV.ezDzCv6(h2ruV2);
        return new H2ruV(yzolvGg(ezDzCv6, tcn3ud.whjgU), yzolvGg(ezDzCv6, tcn3ud.ezDzCv6), yzolvGg(ezDzCv6, tcn3ud.ul9uLJUM));
    }

    public static final float EdgpIq(List list, Model3D_eCfmV ecfmv, String str, ziZyFV zizyfv, int i) {
        String str2 = (String) BVWVeKmIb.rhcemTaC(list, i);
        if (str2 == null) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        Float f = (Float) ecfmv.l844Z.get(QZ1oqTZB.whjgU(str, str2));
        return f != null ? f.floatValue() : QZ1oqTZB.f6rOkeW(zizyfv, str2);
    }

    public static final String K9OlLG(Ary37 ary37) {
        DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
        String f6rOkeW = NVHKIx9A.f6rOkeW(ary37.whjgU);
        Pattern compile = Pattern.compile("[0-9]+");
        compile.getClass();
        String replaceAll = compile.matcher(f6rOkeW).replaceAll("");
        replaceAll.getClass();
        Pattern compile2 = Pattern.compile("[^A-Za-Ads_z]+");
        compile2.getClass();
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("_");
        replaceAll2.getClass();
        char[] cArr = {'_'};
        int length = replaceAll2.length() - 1;
        int i = 0;
        boolean Ads_z = false;
        while (i <= length) {
            char charAt = replaceAll2.charAt(!Ads_z ? i : length);
            int i2 = 0;
            while (true) {
                if (i2 >= 1) {
                    i2 = -1;
                    break;
                }
                if (charAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            boolean z2 = i2 >= 0;
            if (Ads_z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                Ads_z = true;
            }
        }
        return replaceAll2.subSequence(i, length + 1).toString();
    }

    public static final float QVd7WzeM(H2ruV h2ruV, H2ruV h2ruV2) {
        H2ruV ezDzCv6 = h2ruV.ezDzCv6(h2ruV2);
        float f = ezDzCv6.f6rOkeW;
        float f2 = ezDzCv6.whjgU;
        float f3 = f2 * f2;
        float f4 = ezDzCv6.ezDzCv6;
        return (float) Math.sqrt((f4 * f4) + f3 + (f * f));
    }

    public static final boolean UwABhz(Set set, Set set2, Set set3, String str) {
        String str2;
        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str);
        if (!((vm8bbaTX == null || (str2 = (String) vm8bbaTX.ADIKda) == null) ? true : !set3.contains(str2))) {
            return false;
        }
        Set set4 = set;
        DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str);
        String str3 = null;
        if (BVWVeKmIb.IlzY9q(set4, pCMOplmOO != null ? (String) pCMOplmOO.ADIKda : null)) {
            return false;
        }
        Set set5 = set2;
        if (str.startsWith("spring:")) {
            String RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "");
            if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                if (str.equals("spring:" + RB9Whqf + ":weight")) {
                    str3 = RB9Whqf;
                }
            }
        }
        return !BVWVeKmIb.IlzY9q(set5, str3);
    }

    public static final void VIhQS3(DataModel_EyVXRY eyVXRY, String str, H2ruV h2ruV) {
        int i = 0;
        for (Object obj : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6))) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            float floatValue = ((Number) obj).floatValue();
            Model3D_eCfmV ecfmv = (Model3D_eCfmV) eyVXRY.ADIKda;
            String str2 = "color." + "rgb".charAt(i);
            str.getClass();
            if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':')) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            } else {
                eyVXRY.ADIKda = ecfmv.JDp16(H6OWkXZ5h.rj2oTU("light:", str, ":", str2), floatValue);
                i = i2;
            }
        }
    }

    public static final H2ruV VqSO4Lt(LinkedHashMap linkedHashMap, PoseTrack_YF7Lw yF7Lw, List list, Model3D_eCfmV ecfmv, UI_un0 un0Var, LinkedHashMap linkedHashMap2, String str, H2ruV h2ruV, Long l) {
        DataModel_yluye yluyeVar;
        if (l == null) {
            yluyeVar = rj2oTU(yF7Lw, l, list, ecfmv, un0Var, linkedHashMap2);
        } else {
            Object obj = linkedHashMap.get(l);
            if (obj == null) {
                obj = rj2oTU(yF7Lw, l, list, ecfmv, un0Var, linkedHashMap2);
                linkedHashMap.put(l, obj);
            }
            yluyeVar = (DataModel_yluye) obj;
        }
        Map map = (Map) yluyeVar.ADIKda;
        List list2 = (List) yluyeVar.AAWjF6fH;
        double[] dArr = (double[]) map.get(str);
        if (dArr == null) {
            return null;
        }
        list2.getClass();
        double[] dArr2 = {0.0d, 0.0d, 0.0d, 1.0d};
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            double[] dArr3 = (double[]) ((Map) it.next()).get(str);
            if (dArr3 != null) {
                dArr2 = Graphics_k91.BeCsUfuE(dArr2, dArr3);
            }
        }
        return Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(Graphics_k91.wDcZsq(dArr2), dArr), dArr2), Graphics_k91.NypfFTf(h2ruV)));
    }

    public static Model3D_eCfmV YjE2wtb2(Model3D_eCfmV ecfmv, long j, PoseTrack_gUo9vfan guo9vfan, Map map, Set set, Map map2, Set set2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, LinkedHashSet linkedHashSet3, boolean Ads_z, int i) {
        Timeline_CIEeezFy cIEeezFy = ecfmv.f6rOkeW;
        String str = ecfmv.whjgU;
        long j2 = (i & 4) != 0 ? ecfmv.ezDzCv6 : j;
        PoseTrack_gUo9vfan guo9vfan2 = (i & 8) != 0 ? ecfmv.ul9uLJUM : guo9vfan;
        Map map3 = (i & 16) != 0 ? ecfmv.l844Z : map;
        Set set3 = (i & 32) != 0 ? ecfmv.UgSSdblux : set;
        Map map4 = (i & 64) != 0 ? ecfmv.HFMOOd6dn : map2;
        Set set4 = (i & Token.CATCH) != 0 ? ecfmv.pCMOplmOO : set2;
        Set set5 = (i & 256) != 0 ? ecfmv.ADIKda : linkedHashSet;
        Set set6 = (i & 512) != 0 ? ecfmv.AAWjF6fH : linkedHashSet2;
        Set set7 = (i & 1024) != 0 ? ecfmv.QVd7WzeM : linkedHashSet3;
        RBMrQ rBMrQ = ecfmv.ETXmI;
        long j3 = j2;
        PoseTrack_gUo9vfan guo9vfan3 = guo9vfan2;
        Map map5 = map3;
        Set set8 = set3;
        Map map6 = map4;
        Set set9 = set4;
        Set set10 = set5;
        Set set11 = set6;
        Set set12 = set7;
        long j4 = ecfmv.yzolvGg;
        boolean z2 = (i & 8192) != 0 ? ecfmv.LyrUgTu : Ads_z;
        hykPaUvU hykpauvu = ecfmv.wZgCypW;
        Timeline_DK9QFO dk9qfo = ecfmv.K9OlLG;
        String str2 = ecfmv.VqSO4Lt;
        ecfmv.getClass();
        return new Model3D_eCfmV(cIEeezFy, str, j3, guo9vfan3, map5, set8, map6, set9, set10, set11, set12, rBMrQ, j4, z2, hykpauvu, dk9qfo, str2);
    }

    public static DataModel_yluye hnbcH(Model3D_eCfmV ecfmv, PoseTrack_gUo9vfan guo9vfan) {
        Object obj;
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        ecfmv.getClass();
        guo9vfan.getClass();
        PoseTrack_gUo9vfan guo9vfan2 = ecfmv.ul9uLJUM;
        guo9vfan2.getClass();
        List list = guo9vfan2.nccOKIk2y;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj2;
            if (z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return new DataModel_yluye(guo9vfan, Boolean.TRUE);
        }
        Iterator it = ecfmv.f6rOkeW.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, ecfmv.whjgU)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        long j = wrzndvw != null ? wrzndvw.pCMOplmOO : 0L;
        UI_un0 wDcZsq = ecfmv.wDcZsq();
        List list2 = Timeline_sKUXmH8.f6rOkeW;
        return Timeline_sKUXmH8.f6rOkeW(guo9vfan, ecfmv.whjgU, ecfmv.ezDzCv6, j, Timeline_sKUXmH8.AAWjF6fH(ecfmv.ul9uLJUM, ecfmv.whjgU, j, wDcZsq, ecfmv.K9OlLG), new TvuGdMmR(ecfmv, wDcZsq, j, 1), vyuNBw, false, false, 256);
    }

    public static final H2ruV jaf6vzc1U(float[] fArr, H2ruV h2ruV) {
        float f = fArr[0];
        float f2 = h2ruV.f6rOkeW;
        float f3 = fArr[1];
        float f4 = h2ruV.whjgU;
        float f5 = (f3 * f4) + (f * f2);
        float f6 = fArr[2];
        float UI_f7 = h2ruV.ezDzCv6;
        return new H2ruV((f6 * UI_f7) + f5, (fArr[6] * UI_f7) + (fArr[5] * f4) + (fArr[4] * f2), (fArr[10] * UI_f7) + (fArr[9] * f4) + (fArr[8] * f2));
    }

    public static boolean kYyJL6z(String str) {
        if (EffectDef_ts0.vm8bbaTX(str) != null || EffectDef_vg0.A05T2PMh(str) != null || QZ1oqTZB.pCMOplmOO(str) != null) {
            return true;
        }
        String str2 = null;
        if (str.startsWith("spring:")) {
            String RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "");
            if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                if (str.equals("spring:" + RB9Whqf + ":weight")) {
                    str2 = RB9Whqf;
                }
            }
        }
        return str2 != null;
    }

    public static final boolean nATouEU(String str, String str2) {
        DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str2);
        return EffectDef_kpF3wsvz.efpUr(pCMOplmOO != null ? (String) pCMOplmOO.ADIKda : null, str);
    }

    public static H2ruV nccOKIk2y(H2ruV h2ruV) {
        return new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV.ezDzCv6, -20000.0f, 20000.0f));
    }

    public static final float ofb4fG(float f, float f2) {
        return Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 100.0f) : f2;
    }

    public static final H2ruV pCMOplmOO(String str, Map map) {
        if (str != null) {
            return (H2ruV) map.get(str);
        }
        return null;
    }

    public static final boolean qLct9R1Ik(Long l, Long l2, long j) {
        return l != null && l2 != null && l.longValue() <= j && j <= l2.longValue();
    }

    public static final float rGxYDgGQl(Model3D_eCfmV ecfmv, UI_un0 un0Var, LinkedHashMap linkedHashMap, PoseTrack_YF7Lw yF7Lw, Long l) {
        UI_un0 un0Var2;
        float pCMOplmOO;
        float pCMOplmOO2;
        if (l == null) {
            pCMOplmOO = ecfmv.CaRhJh1(yF7Lw.f6rOkeW);
            un0Var2 = un0Var;
        } else {
            List list = Model3D_mH4x0fxI.f6rOkeW;
            un0Var2 = un0Var;
            pCMOplmOO = Model3D_mH4x0fxI.pCMOplmOO(un0Var2, ecfmv.whjgU, Model3D_mH4x0fxI.UgSSdblux(yF7Lw), l.longValue(), ecfmv.K9OlLG);
        }
        List<DataModel_yluye> list2 = (List) linkedHashMap.get(yF7Lw.f6rOkeW);
        if (list2 == null) {
            return pCMOplmOO;
        }
        double d = 0.0d;
        for (DataModel_yluye yluyeVar : list2) {
            String str = (String) yluyeVar.ADIKda;
            double floatValue = ((Number) yluyeVar.AAWjF6fH).floatValue();
            if (l == null) {
                pCMOplmOO2 = ecfmv.Wfzx5PyIL(str);
            } else {
                List list3 = Model3D_mH4x0fxI.f6rOkeW;
                pCMOplmOO2 = Model3D_mH4x0fxI.pCMOplmOO(un0Var2, ecfmv.whjgU, ecfmv.tGbU5au(str), l.longValue(), ecfmv.K9OlLG);
            }
            d += floatValue * pCMOplmOO2;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(pCMOplmOO + ((float) d), yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM);
    }

    public static final DataModel_yluye rj2oTU(PoseTrack_YF7Lw yF7Lw, Long l, List list, Model3D_eCfmV ecfmv, UI_un0 un0Var, LinkedHashMap linkedHashMap) {
        Map oi1me3gJ = EffectDef_vg0.oi1me3gJ(yF7Lw, rGxYDgGQl(ecfmv, un0Var, linkedHashMap, yF7Lw, l));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PoseTrack_YF7Lw yF7Lw2 = (PoseTrack_YF7Lw) it.next();
            arrayList.add(EffectDef_vg0.oi1me3gJ(yF7Lw2, rGxYDgGQl(ecfmv, un0Var, linkedHashMap, yF7Lw2, l)));
        }
        return new DataModel_yluye(oi1me3gJ, arrayList);
    }

    public static ArrayList w1oFEcp8(ziZyFV zizyfv) {
        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
        ArrayList HFMOOd6dn = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(HFMOOd6dn, 10));
        int size = HFMOOd6dn.size();
        int i = 0;
        while (i < size) {
            Object obj = HFMOOd6dn.get(i);
            i++;
            H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
            arrayList.add(QZ1oqTZB.whjgU(zizyfv.f6rOkeW, (String) obj));
        }
        return arrayList;
    }

    public static DataModel_yluye wG8XtF(float f, float f2) {
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE) {
            return null;
        }
        float min = Math.min(f, TimelineKeyframeEngine.ezDzCv6);
        float max = Math.max(f2, TimelineKeyframeEngine.ezDzCv6);
        if (max > min) {
            return new DataModel_yluye(Float.valueOf(min), Float.valueOf(max));
        }
        return null;
    }

    public static final String wZgCypW(dLG4I dlg4i, XCwsb xCwsb) {
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274((String) dlg4i.invoke(xCwsb)).toString());
        return FrFCZD.M2b6zB(DVehOvVpO) ? xCwsb.name() : DVehOvVpO;
    }

    public static ziZyFV y5Wb1RRUB(ziZyFV zizyfv, Set set) {
        ziZyFV zizyfv2 = zizyfv;
        List list = zizyfv2.ul9uLJUM;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!set.contains((String) it.next())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (set.contains((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    int ordinal = zizyfv2.ezDzCv6.ordinal();
                    if (ordinal == 2) {
                        if (arrayList.isEmpty()) {
                            return null;
                        }
                        return ziZyFV.f6rOkeW(zizyfv, null, null, arrayList, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262135);
                    }
                    if (ordinal == 3) {
                        return ziZyFV.f6rOkeW(zizyfv, null, null, arrayList, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262135);
                    }
                    if (ordinal == 4 && set.contains(list.get(0))) {
                        return ziZyFV.f6rOkeW(zizyfv2, null, null, arrayList, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262135);
                    }
                    return null;
                }
                zizyfv2 = zizyfv;
            }
        }
        return zizyfv;
    }

    public static final float yzolvGg(H2ruV h2ruV, H2ruV h2ruV2) {
        return (h2ruV2.ezDzCv6 * h2ruV.ezDzCv6) + (h2ruV2.whjgU * h2ruV.whjgU) + (h2ruV2.f6rOkeW * h2ruV.f6rOkeW);
    }

    public final boolean A05T2PMh(String str) {
        str.getClass();
        List DVehOvVpO = DVehOvVpO(str);
        if (DVehOvVpO.isEmpty()) {
            return false;
        }
        Iterator it = DVehOvVpO.iterator();
        while (it.hasNext()) {
            if (((AXn6vn2N) it.next()).AAWjF6fH == M2b6zB(str)) {
                return true;
            }
        }
        return false;
    }

    public final float ABtCvv(String str) {
        str.getClass();
        ziZyFV NypfFTf = NypfFTf(str);
        if (NypfFTf == null) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        Float f = (Float) this.l844Z.get(QZ1oqTZB.whjgU(str, "weight"));
        return f != null ? f.floatValue() : NypfFTf.yzolvGg;
    }

    public final Model3D_eCfmV BeCsUfuE(float f, boolean Ads_z) {
        qkDvyY qkdvyy;
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        vIMA6 vima6 = guo9vfan.v1apS;
        return (vima6 != null && (qkdvyy = vima6.wZgCypW) != null && guo9vfan.O6GpiiET == null && qkdvyy.whjgU.equals("relief")) ? jFnKp(vIMA6.f6rOkeW(vima6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, qkDvyY.f6rOkeW(qkdvyy, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, Ads_z, 15), 2047)) : this;
    }

    public final float CaRhJh1(String str) {
        Object obj;
        str.getClass();
        Iterator it = this.ul9uLJUM.kYyJL6z.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj).f6rOkeW, str)) {
                break;
            }
        }
        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj;
        if (yF7Lw == null) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        Float f = (Float) this.l844Z.get(EffectDef_vg0.rj2oTU(str));
        return f != null ? f.floatValue() : yF7Lw.l844Z;
    }

    public final List DVehOvVpO(String str) {
        str.getClass();
        if (!RJNeFuOXC(str)) {
            List list = (List) this.HFMOOd6dn.get(str);
            if (list != null) {
                return list;
            }
            Map map = (Map) this.f6rOkeW.u7AVZt5.get(str);
            List list2 = map != null ? (List) map.get(this.whjgU) : null;
            if (list2 != null) {
                return list2;
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    public final boolean DeqBrqJkz(String str) {
        str.getClass();
        if (this.UgSSdblux.contains(str)) {
            return false;
        }
        Timeline_DK9QFO dk9qfo = this.K9OlLG;
        return dk9qfo == null || !dk9qfo.f6rOkeW(this.whjgU, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Map] */
    public final Timeline_CIEeezFy HFMOOd6dn() {
        Map rinpGNjq6;
        Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
        for (wrznDVW wrzndvw : cIEeezFy.f6rOkeW) {
            String str = wrzndvw.f6rOkeW;
            String str2 = this.whjgU;
            if (EffectDef_kpF3wsvz.efpUr(str, str2)) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                bR5hKZl9.getClass();
                PoseTrack_gUo9vfan guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                PoseTrack_gUo9vfan guo9vfan2 = this.ul9uLJUM;
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(guo9vfan2, guo9vfan);
                Map map = this.HFMOOd6dn;
                if (efpUr && map.isEmpty() && this.pCMOplmOO.isEmpty() && this.ADIKda.isEmpty() && this.AAWjF6fH.isEmpty() && this.QVd7WzeM.isEmpty()) {
                    return cIEeezFy;
                }
                Map map2 = cIEeezFy.u7AVZt5;
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    boolean isEmpty = list.isEmpty();
                    LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
                    if (isEmpty) {
                        ?? r7 = (Map) map2.get(str3);
                        if (r7 != 0) {
                            lQieKsISC = r7;
                        }
                        rinpGNjq6 = P70L5.Je7HgT(str2, lQieKsISC);
                    } else {
                        ?? r9 = (Map) map2.get(str3);
                        if (r9 != 0) {
                            lQieKsISC = r9;
                        }
                        rinpGNjq6 = P70L5.rinpGNjq6(lQieKsISC, new DataModel_yluye(str2, list));
                    }
                    map2 = rinpGNjq6.isEmpty() ? P70L5.Je7HgT(str3, map2) : P70L5.rinpGNjq6(map2, new DataModel_yluye(str3, rinpGNjq6));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map2.size()));
                for (Map.Entry entry2 : map2.entrySet()) {
                    Object key = entry2.getKey();
                    String str4 = (String) entry2.getKey();
                    Map map3 = (Map) entry2.getValue();
                    if (RJNeFuOXC(str4)) {
                        map3 = P70L5.Je7HgT(str2, map3);
                    }
                    linkedHashMap.put(key, map3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                Map map4 = cIEeezFy.nccOKIk2y;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(P70L5.ABtCvv(map4.size()));
                for (Map.Entry entry4 : map4.entrySet()) {
                    Object key2 = entry4.getKey();
                    String str5 = (String) entry4.getKey();
                    Map map5 = (Map) entry4.getValue();
                    if (RJNeFuOXC(str5)) {
                        map5 = P70L5.Je7HgT(str2, map5);
                    }
                    linkedHashMap3.put(key2, map5);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry5 : linkedHashMap3.entrySet()) {
                    if (!((Map) entry5.getValue()).isEmpty()) {
                        linkedHashMap4.put(entry5.getKey(), entry5.getValue());
                    }
                }
                List<wrznDVW> list2 = cIEeezFy.f6rOkeW;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                for (wrznDVW wrzndvw2 : list2) {
                    if (EffectDef_kpF3wsvz.efpUr(wrzndvw2.f6rOkeW, str2)) {
                        BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
                        bR5hKZl92.getClass();
                        wrzndvw2 = wrznDVW.whjgU(wrzndvw2, null, null, null, uPkbNEF.f6rOkeW((uPkbNEF) bR5hKZl92, guo9vfan2, null, 2), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                    }
                    arrayList.add(wrzndvw2);
                }
                return Timeline_CIEeezFy.f6rOkeW(cIEeezFy, arrayList, null, linkedHashMap2, linkedHashMap4, 218103806);
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    public final Model3D_eCfmV HyZdy(BNCXrIt bNCXrIt, GJCoMO1Io gJCoMO1Io) {
        Model3D_eCfmV ecfmv;
        float f;
        bNCXrIt.getClass();
        float f2 = bNCXrIt.HFMOOd6dn;
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        BNCXrIt bNCXrIt2 = guo9vfan.rj2oTU;
        BNCXrIt bNCXrIt3 = guo9vfan.rj2oTU;
        if (bNCXrIt2 == null || bNCXrIt.equals(bNCXrIt2)) {
            return this;
        }
        List list = Model3D_kWqxv.f6rOkeW;
        if (bNCXrIt3 == null) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        DataModel_yluye ezDzCv6 = Model3D_kWqxv.ezDzCv6(bNCXrIt, gJCoMO1Io);
        float floatValue = ((Number) ezDzCv6.ADIKda).floatValue();
        float floatValue2 = ((Number) ezDzCv6.AAWjF6fH).floatValue();
        PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, Model3D_kWqxv.whjgU(floatValue, floatValue2, EffectDef_p54LN8d.j8bBm6Bc(f2, bNCXrIt.pCMOplmOO * 2.0f * bNCXrIt.UgSSdblux, 4000.0f)), floatValue, floatValue2, null, null, null, null, null, bNCXrIt, null, null, null, null, null, null, null, null, 133955383);
        if (f2 == bNCXrIt3.HFMOOd6dn) {
            ecfmv = this;
            f = ecfmv.Wfzx5PyIL("text:depth");
        } else {
            ecfmv = this;
            f = f2;
        }
        return YjE2wtb2(ecfmv, 0L, f6rOkeW, H6OWkXZ5h.u7AVZt5("text:depth", Float.valueOf(f), ecfmv.l844Z), null, null, null, null, null, null, false, 131047);
    }

    public final PoseTrack_gUo9vfan ICM9sxe() {
        PoseTrack_gUo9vfan guo9vfan;
        Object obj;
        cGMDuv8 JDp16;
        PoseTrack_gUo9vfan guo9vfan2 = this.ul9uLJUM;
        if (guo9vfan2.rj2oTU == null && guo9vfan2.v1apS == null) {
            List list = Model3D_mH4x0fxI.f6rOkeW;
            guo9vfan = Model3D_mH4x0fxI.ADIKda(guo9vfan2, this.l844Z);
        } else {
            guo9vfan = tbvUv().f6rOkeW;
        }
        PoseTrack_gUo9vfan guo9vfan3 = guo9vfan;
        RBMrQ rBMrQ = this.ETXmI;
        if (rBMrQ == null) {
            return guo9vfan3;
        }
        String str = this.whjgU;
        guo9vfan3.getClass();
        Iterator it = rBMrQ.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw != null && (JDp16 = EffectDef_BglaSBzKQ.JDp16(wrzndvw, guo9vfan3.ETXmI, rBMrQ)) != null) {
            m9fuUr m9fuur = (m9fuUr) rBMrQ.whjgU.get(str);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            float[] HyZdy = EffectDef_vg0.HyZdy(m9fuur, guo9vfan3.HFMOOd6dn, guo9vfan3.pCMOplmOO);
            float f = m9fuur.ul9uLJUM;
            float f2 = m9fuur.ezDzCv6;
            float[] RB9Whqf = EffectDef_wMIEmhTEE.RB9Whqf(HyZdy);
            if (Math.abs(f2 * f) >= 1.0E-12f) {
                List<KluSSK> list2 = JDp16.whjgU;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                for (KluSSK kluSSK : list2) {
                    H2ruV UgSSdblux = jaf6vzc1U(RB9Whqf, kluSSK.whjgU).UgSSdblux();
                    H2ruV h2ruV = kluSSK.UgSSdblux;
                    float f3 = HyZdy[12];
                    float f4 = HyZdy[13];
                    float f5 = HyZdy[14];
                    if (Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return null;
                    }
                    h2ruV.getClass();
                    arrayList.add(KluSSK.f6rOkeW(kluSSK, UgSSdblux, TimelineKeyframeEngine.ezDzCv6, null, jaf6vzc1U(RB9Whqf, new H2ruV(h2ruV.f6rOkeW - f3, h2ruV.whjgU - f4, h2ruV.ezDzCv6 - f5)), kluSSK.HFMOOd6dn / ((float) Math.sqrt(Math.abs(r0))), 413));
                }
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(guo9vfan3.ETXmI, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, false, cGMDuv8.f6rOkeW(JDp16, arrayList), null, 767), null, null, null, null, null, null, null, null, null, null, null, 134215679);
            }
        }
        return guo9vfan3;
    }

    public final Model3D_eCfmV Iae6nVod2(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        PoseTrack_gUo9vfan guo9vfan2 = this.ul9uLJUM;
        if (PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, guo9vfan2.O6GpiiET, null, null, null, null, null, null, 133169151).equals(guo9vfan2) && guo9vfan.O6GpiiET != null) {
            return YjE2wtb2(this, 0L, guo9vfan, null, null, null, null, null, null, null, false, 131063);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public final Model3D_eCfmV IexGxNR(String str, float f) {
        str.getClass();
        if (Math.abs(f) <= Float.MAX_VALUE) {
            Model3D_eCfmV rinpGNjq6 = rinpGNjq6(str);
            return rinpGNjq6.ul9uLJUM.LjzdkTaiR.containsKey(str) ? rinpGNjq6.JDp16(EffectDef_gFtJR2g0.efpUr(str), f) : this;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public final Model3D_eCfmV IlzY9q() {
        UI_un0 wDcZsq = wDcZsq();
        List list = this.qLct9R1Ik.whjgU;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (kYyJL6z(((byduVZTB) obj).f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        Map map = this.l844Z;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            byduVZTB byduvztb = (byduVZTB) arrayList.get(i);
            String str = byduvztb.f6rOkeW;
            List list2 = Model3D_mH4x0fxI.f6rOkeW;
            linkedHashMap.put(str, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(wDcZsq, this.whjgU, byduvztb, this.ezDzCv6, this.K9OlLG)));
            i = i2;
        }
        return YjE2wtb2(this, 0L, null, P70L5.QsFrG(map, linkedHashMap), null, null, null, null, null, null, false, 131055);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
    
        if (r10 <= 1.0E-12d) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Model3D_eCfmV JDp16(String str, float f) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        str.getClass();
        if (DeqBrqJkz(str)) {
            if (Math.abs(f) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            byduVZTB tGbU5au = tGbU5au(str);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, tGbU5au.UgSSdblux, tGbU5au.HFMOOd6dn);
            if (tGbU5au.pCMOplmOO) {
                j8bBm6Bc = (int) j8bBm6Bc;
            }
            boolean Ads_z = false;
            if (!tGbU5au.ul9uLJUM && T2AXuk0.w1oFEcp8(tGbU5au.ezDzCv6, "direction.")) {
                double d = 0.0d;
                for (int i = 0; i < 3; i++) {
                    char charAt = "xyz".charAt(i);
                    String str2 = tGbU5au.whjgU;
                    String str3 = "direction." + charAt;
                    str2.getClass();
                    if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(str3) || FrFCZD.EdgpIq(str3, ':')) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    String rj2oTU = H6OWkXZ5h.rj2oTU("light:", str2, ":", str3);
                    float Wfzx5PyIL = rj2oTU.equals(str) ? j8bBm6Bc : Wfzx5PyIL(rj2oTU);
                    d += Wfzx5PyIL * Wfzx5PyIL;
                }
            }
            if (this.LyrUgTu && kYyJL6z(str)) {
                Ads_z = true;
            }
            if (j8bBm6Bc != Wfzx5PyIL(str) || (Ads_z && !A05T2PMh(str))) {
                if (Ads_z || !DVehOvVpO(str).isEmpty()) {
                    return xBmcM(tGbU5au, j8bBm6Bc);
                }
                List list = Model3D_mH4x0fxI.f6rOkeW;
                PoseTrack_gUo9vfan yzolvGg = Model3D_mH4x0fxI.yzolvGg(guo9vfan, tGbU5au, j8bBm6Bc);
                if (!yzolvGg.equals(guo9vfan)) {
                    return YjE2wtb2(this, 0L, yzolvGg, H6OWkXZ5h.u7AVZt5(str, Float.valueOf(j8bBm6Bc), this.l844Z), null, null, null, null, null, null, false, 131047);
                }
            }
        }
        return this;
    }

    public final Model3D_eCfmV JYycKj(String str) {
        Model3D_eCfmV ecfmv = this;
        str.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        List list = guo9vfan.kYyJL6z;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it.next()).f6rOkeW, str)) {
                    String rj2oTU = EffectDef_vg0.rj2oTU(str);
                    List<ziZyFV> list2 = guo9vfan.u7AVZt5;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (ziZyFV zizyfv : list2) {
                        String str2 = zizyfv.wZgCypW;
                        String str3 = zizyfv.K9OlLG;
                        if (EffectDef_kpF3wsvz.efpUr(str2, str) || EffectDef_kpF3wsvz.efpUr(str3, str)) {
                            String str4 = zizyfv.wZgCypW;
                            zizyfv = ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, !EffectDef_kpF3wsvz.efpUr(str4, str) ? str4 : null, !EffectDef_kpF3wsvz.efpUr(str3, str) ? str3 : null, null, false, 212991);
                        }
                        arrayList.add(zizyfv);
                    }
                    List list3 = guo9vfan.kYyJL6z;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list3) {
                        if (!EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj).f6rOkeW, str)) {
                            arrayList2.add(obj);
                        }
                    }
                    return YjE2wtb2(ecfmv, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, arrayList2, arrayList, null, null, 109051903), P70L5.Je7HgT(rj2oTU, ecfmv.l844Z), MediaCodec_L8WylxF6.UgSSdblux(ecfmv.UgSSdblux, rj2oTU), P70L5.Je7HgT(rj2oTU, ecfmv.HFMOOd6dn), null, MediaCodec_L8WylxF6.QVd7WzeM(ecfmv.ADIKda, str), null, null, false, 130695);
                }
                ecfmv = this;
            }
        }
        return this;
    }

    public final boolean Je7HgT(List list) {
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(list);
        for (wrznDVW wrzndvw : this.f6rOkeW.f6rOkeW) {
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, this.whjgU)) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                bR5hKZl9.getClass();
                List list2 = ((uPkbNEF) bR5hKZl9).f6rOkeW.ADIKda;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (veVFw0SX.contains(((kwxop) obj).f6rOkeW)) {
                        arrayList.add(obj);
                    }
                }
                List list3 = this.ul9uLJUM.ADIKda;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    if (veVFw0SX.contains(((kwxop) obj2).f6rOkeW)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList.equals(arrayList2)) {
                    return true;
                }
                Set<String> keySet = this.HFMOOd6dn.keySet();
                if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                    for (String str : keySet) {
                        List<byduVZTB> list4 = this.qLct9R1Ik.whjgU;
                        if (list4 == null || !list4.isEmpty()) {
                            for (byduVZTB byduvztb : list4) {
                                if (EffectDef_kpF3wsvz.efpUr(byduvztb.f6rOkeW, str) && byduvztb.ul9uLJUM && veVFw0SX.contains(byduvztb.whjgU)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return false;
    }

    public final Model3D_eCfmV Jtx7w0m(long j) {
        if (j >= 0) {
            return this.ezDzCv6 == j ? this : YjE2wtb2(this, j, null, null, null, null, null, null, null, null, false, 131067).IlzY9q();
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public final Model3D_eCfmV K54fJgGL() {
        HsZSY hsZSY = new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31);
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, hsZSY, null, lQieKsISC, null, null, null, isrlw8zyg, isrlw8zyg, isrlw8zyg, null, 74842111);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.l844Z.entrySet()) {
            if (EffectDef_ts0.vm8bbaTX((String) entry.getKey()) == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return YjE2wtb2(this, 0L, f6rOkeW, linkedHashMap, null, null, null, null, null, null, false, 131047);
    }

    public final String KGq6Kc274(String str, String str2) {
        List list = this.ul9uLJUM.kYyJL6z;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PoseTrack_YF7Lw) it.next()).whjgU);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str).toString());
        if (!FrFCZD.M2b6zB(DVehOvVpO)) {
            str2 = DVehOvVpO;
        }
        if (!veVFw0SX.contains(str2)) {
            return str2;
        }
        Iterator it2 = PXGrCl.udFZ2CUi(2, new tSurZN(17)).iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            String K9OlLG = H6OWkXZ5h.K9OlLG(FrFCZD.hRCPsn(FrFCZD.DVehOvVpO(80 - (" " + intValue).length(), str2)).toString(), " ", intValue);
            if (!veVFw0SX.contains(K9OlLG)) {
                return K9OlLG;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (defpackage.QZ1oqTZB.l844Z(r0.ezDzCv6).contains(UI_r6) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Model3D_eCfmV Kw4VCW3(String str, String str2) {
        ArrayList arrayList;
        str.getClass();
        ziZyFV NypfFTf = NypfFTf(str);
        if (NypfFTf != null) {
            if (str2 != null) {
                H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
            }
            if (str2 == null) {
                arrayList = w1oFEcp8(NypfFTf);
            } else {
                List ul9uLJUM = QZ1oqTZB.ul9uLJUM(str2);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(ul9uLJUM, 10));
                Iterator it = ul9uLJUM.iterator();
                while (it.hasNext()) {
                    arrayList2.add(QZ1oqTZB.whjgU(str, (String) it.next()));
                }
                arrayList = arrayList2;
            }
            int i = 0;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (!DeqBrqJkz((String) obj)) {
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (!A05T2PMh((String) obj2)) {
                        int size3 = arrayList.size();
                        while (i < size3) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            String str3 = (String) obj3;
                            if (!this.A05T2PMh(str3)) {
                                this = this.xBmcM(this.tGbU5au(str3), this.Wfzx5PyIL(str3));
                            }
                        }
                        return this;
                    }
                }
            }
            int size4 = arrayList.size();
            while (i < size4) {
                Object obj4 = arrayList.get(i);
                i++;
                String str4 = (String) obj4;
                this = this.OR3ZV9Ue(this.M2b6zB(str4), str4);
            }
            return this;
        }
        return this;
    }

    public final ArrayList LjzdkTaiR(String str) {
        boolean efpUr;
        List list = this.qLct9R1Ik.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((byduVZTB) it.next()).f6rOkeW);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str == null) {
                efpUr = kYyJL6z(str2);
            } else {
                DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str2);
                efpUr = EffectDef_kpF3wsvz.efpUr(vm8bbaTX != null ? (String) vm8bbaTX.ADIKda : null, str);
            }
            if (efpUr) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ad, code lost:
    
        if (r1 == r13) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r0v32, types: [Model3D_eCfmV] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object LyrUgTu(AQxJ86p36 aQxJ86p36, ROs9uS2J rOs9uS2J, ROs9uS2J rOs9uS2J2, VyuNBw vyuNBw, ZoQjxgQI zoQjxgQI) {
        Jp1vndT jp1vndT;
        int i;
        ROs9uS2J rOs9uS2J3;
        VyuNBw vyuNBw2;
        AQxJ86p36 aQxJ86p362;
        DataModel_EyVXRY eyVXRY;
        AQxJ86p36 aQxJ86p363;
        Object obj;
        DataModel_EyVXRY eyVXRY2;
        Iterator it;
        Object obj2;
        String str;
        Iterator it2;
        Object obj3;
        String str2;
        List list;
        ROs9uS2J rOs9uS2J4 = rOs9uS2J2;
        if (zoQjxgQI instanceof Jp1vndT) {
            jp1vndT = (Jp1vndT) zoQjxgQI;
            int i2 = jp1vndT.qLct9R1Ik;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jp1vndT.qLct9R1Ik = i2 - Integer.MIN_VALUE;
                Jp1vndT jp1vndT2 = jp1vndT;
                Object obj4 = jp1vndT2.K9OlLG;
                i = jp1vndT2.qLct9R1Ik;
                XCwsb xCwsb = XCwsb.AAWjF6fH;
                XCwsb xCwsb2 = XCwsb.ADIKda;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj4);
                    if (aQxJ86p36.whjgU() != null) {
                        DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                        eyVXRY3.ADIKda = this;
                        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(xCwsb2, xCwsb);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : w1oFEcp8) {
                            XCwsb xCwsb3 = (XCwsb) obj5;
                            List list2 = ((Model3D_eCfmV) eyVXRY3.ADIKda).ul9uLJUM.kYyJL6z;
                            if (list2 == null || !list2.isEmpty()) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it3.next()).whjgU, wZgCypW(rOs9uS2J4, xCwsb3))) {
                                        break;
                                    }
                                }
                            }
                            arrayList.add(obj5);
                        }
                        if (!arrayList.isEmpty()) {
                            PoseTrack_gUo9vfan guo9vfan = ((Model3D_eCfmV) eyVXRY3.ADIKda).ul9uLJUM;
                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                            aQxJ86p363 = aQxJ86p36;
                            BqgnMmMZ bqgnMmMZ = new BqgnMmMZ(vyuNBw, guo9vfan, aQxJ86p363, rOs9uS2J4, arrayList, null);
                            jp1vndT2.ADIKda = aQxJ86p363;
                            rOs9uS2J3 = rOs9uS2J;
                            jp1vndT2.AAWjF6fH = rOs9uS2J3;
                            jp1vndT2.QVd7WzeM = rOs9uS2J4;
                            vyuNBw2 = vyuNBw;
                            jp1vndT2.ETXmI = vyuNBw2;
                            jp1vndT2.yzolvGg = eyVXRY3;
                            jp1vndT2.LyrUgTu = null;
                            jp1vndT2.qLct9R1Ik = 1;
                            Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, bqgnMmMZ, jp1vndT2);
                            if (K54fJgGL != chvqd) {
                                obj = K54fJgGL;
                                eyVXRY2 = eyVXRY3;
                            }
                            return chvqd;
                        }
                        rOs9uS2J3 = rOs9uS2J;
                        vyuNBw2 = vyuNBw;
                        aQxJ86p362 = aQxJ86p36;
                        eyVXRY = eyVXRY3;
                        ROs9uS2J rOs9uS2J5 = rOs9uS2J3;
                        VyuNBw vyuNBw3 = vyuNBw2;
                        it = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj2).whjgU, wZgCypW(rOs9uS2J4, xCwsb2))) {
                                break;
                            }
                        }
                        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj2;
                        str = yF7Lw != null ? yF7Lw.f6rOkeW : null;
                        it2 = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it2.next();
                            if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj3).whjgU, wZgCypW(rOs9uS2J4, xCwsb))) {
                                break;
                            }
                        }
                        PoseTrack_YF7Lw yF7Lw2 = (PoseTrack_YF7Lw) obj3;
                        str2 = yF7Lw2 != null ? yF7Lw2.f6rOkeW : null;
                        PoseTrack_gUo9vfan ICM9sxe = ((Model3D_eCfmV) eyVXRY.ADIKda).ICM9sxe();
                        Float efpUr = ((Model3D_eCfmV) eyVXRY.ADIKda).efpUr();
                        NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                        UylqocfV uylqocfV = new UylqocfV(ICM9sxe, efpUr, aQxJ86p362, vyuNBw3, rOs9uS2J5, null, 4);
                        jp1vndT2.ADIKda = null;
                        jp1vndT2.AAWjF6fH = null;
                        jp1vndT2.QVd7WzeM = null;
                        jp1vndT2.ETXmI = null;
                        jp1vndT2.yzolvGg = eyVXRY;
                        jp1vndT2.LyrUgTu = str;
                        jp1vndT2.wZgCypW = str2;
                        jp1vndT2.qLct9R1Ik = 2;
                        obj4 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, uylqocfV, jp1vndT2);
                    }
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = jp1vndT2.wZgCypW;
                    str = jp1vndT2.LyrUgTu;
                    eyVXRY = jp1vndT2.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj4);
                    String str3 = str2;
                    String str4 = str;
                    List<ziZyFV> list3 = (List) obj4;
                    if (list3 != null) {
                        Object obj6 = eyVXRY.ADIKda;
                        for (ziZyFV zizyfv : list3) {
                            obj6 = (Model3D_eCfmV) obj6;
                            if (zizyfv.ezDzCv6 == WewPgth.ETXmI) {
                                if (str4 != null || str3 != null) {
                                    zizyfv = ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, str4, str3, null, str3 != null, 81919);
                                }
                            }
                            List<ziZyFV> list4 = obj6.ul9uLJUM.u7AVZt5;
                            if (list4 == null || !list4.isEmpty()) {
                                for (ziZyFV zizyfv2 : list4) {
                                    if (zizyfv2.ezDzCv6 != zizyfv.ezDzCv6 || !EffectDef_kpF3wsvz.efpUr(zizyfv2.ul9uLJUM, zizyfv.ul9uLJUM)) {
                                    }
                                }
                            }
                            obj6 = (Model3D_eCfmV) obj6.ezDzCv6(zizyfv).ADIKda;
                        }
                        return obj6;
                    }
                    return null;
                }
                eyVXRY2 = jp1vndT2.yzolvGg;
                vyuNBw2 = jp1vndT2.ETXmI;
                ROs9uS2J rOs9uS2J6 = jp1vndT2.QVd7WzeM;
                ROs9uS2J rOs9uS2J7 = jp1vndT2.AAWjF6fH;
                AQxJ86p36 aQxJ86p364 = jp1vndT2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj4);
                obj = obj4;
                rOs9uS2J3 = rOs9uS2J7;
                rOs9uS2J4 = rOs9uS2J6;
                aQxJ86p363 = aQxJ86p364;
                list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    eyVXRY2.ADIKda = ((Model3D_eCfmV) eyVXRY2.ADIKda).ul9uLJUM(list);
                }
                aQxJ86p362 = aQxJ86p363;
                eyVXRY = eyVXRY2;
                ROs9uS2J rOs9uS2J52 = rOs9uS2J3;
                VyuNBw vyuNBw32 = vyuNBw2;
                it = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                PoseTrack_YF7Lw yF7Lw3 = (PoseTrack_YF7Lw) obj2;
                if (yF7Lw3 != null) {
                }
                it2 = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                    }
                }
                PoseTrack_YF7Lw yF7Lw22 = (PoseTrack_YF7Lw) obj3;
                if (yF7Lw22 != null) {
                }
                PoseTrack_gUo9vfan ICM9sxe2 = ((Model3D_eCfmV) eyVXRY.ADIKda).ICM9sxe();
                Float efpUr2 = ((Model3D_eCfmV) eyVXRY.ADIKda).efpUr();
                NYQxJsd nYQxJsd22 = c3510L.f6rOkeW;
                UylqocfV uylqocfV2 = new UylqocfV(ICM9sxe2, efpUr2, aQxJ86p362, vyuNBw32, rOs9uS2J52, null, 4);
                jp1vndT2.ADIKda = null;
                jp1vndT2.AAWjF6fH = null;
                jp1vndT2.QVd7WzeM = null;
                jp1vndT2.ETXmI = null;
                jp1vndT2.yzolvGg = eyVXRY;
                jp1vndT2.LyrUgTu = str;
                jp1vndT2.wZgCypW = str2;
                jp1vndT2.qLct9R1Ik = 2;
                obj4 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd22, uylqocfV2, jp1vndT2);
            }
        }
        jp1vndT = new Jp1vndT(this, zoQjxgQI);
        Jp1vndT jp1vndT22 = jp1vndT;
        Object obj42 = jp1vndT22.K9OlLG;
        i = jp1vndT22.qLct9R1Ik;
        XCwsb xCwsb4 = XCwsb.AAWjF6fH;
        XCwsb xCwsb22 = XCwsb.ADIKda;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        list = (List) obj;
        if (list != null) {
            eyVXRY2.ADIKda = ((Model3D_eCfmV) eyVXRY2.ADIKda).ul9uLJUM(list);
        }
        aQxJ86p362 = aQxJ86p363;
        eyVXRY = eyVXRY2;
        ROs9uS2J rOs9uS2J522 = rOs9uS2J3;
        VyuNBw vyuNBw322 = vyuNBw2;
        it = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        PoseTrack_YF7Lw yF7Lw32 = (PoseTrack_YF7Lw) obj2;
        if (yF7Lw32 != null) {
        }
        it2 = ((Model3D_eCfmV) eyVXRY.ADIKda).ul9uLJUM.kYyJL6z.iterator();
        while (true) {
            if (!it2.hasNext()) {
            }
        }
        PoseTrack_YF7Lw yF7Lw222 = (PoseTrack_YF7Lw) obj3;
        if (yF7Lw222 != null) {
        }
        PoseTrack_gUo9vfan ICM9sxe22 = ((Model3D_eCfmV) eyVXRY.ADIKda).ICM9sxe();
        Float efpUr22 = ((Model3D_eCfmV) eyVXRY.ADIKda).efpUr();
        NYQxJsd nYQxJsd222 = c3510L.f6rOkeW;
        UylqocfV uylqocfV22 = new UylqocfV(ICM9sxe22, efpUr22, aQxJ86p362, vyuNBw322, rOs9uS2J522, null, 4);
        jp1vndT22.ADIKda = null;
        jp1vndT22.AAWjF6fH = null;
        jp1vndT22.QVd7WzeM = null;
        jp1vndT22.ETXmI = null;
        jp1vndT22.yzolvGg = eyVXRY;
        jp1vndT22.LyrUgTu = str;
        jp1vndT22.wZgCypW = str2;
        jp1vndT22.qLct9R1Ik = 2;
        obj42 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd222, uylqocfV22, jp1vndT22);
    }

    public final long M2b6zB(String str) {
        return kYyJL6z(str) ? this.ezDzCv6 : this.yzolvGg;
    }

    public final Model3D_eCfmV NrZbcH(String str) {
        str.getClass();
        return !DeqBrqJkz(str) ? this : !A05T2PMh(str) ? xBmcM(tGbU5au(str), Wfzx5PyIL(str)) : OR3ZV9Ue(M2b6zB(str), str);
    }

    public final ziZyFV NypfFTf(String str) {
        Object obj;
        Iterator it = this.ul9uLJUM.u7AVZt5.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj).f6rOkeW, str)) {
                break;
            }
        }
        return (ziZyFV) obj;
    }

    public final Model3D_eCfmV Nz1TwXGk(String str, float f) {
        str.getClass();
        ziZyFV NypfFTf = NypfFTf(str);
        if (NypfFTf == null) {
            return this;
        }
        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
        return (!QZ1oqTZB.l844Z(NypfFTf.ezDzCv6).contains("weight") || Math.abs(f) > Float.MAX_VALUE) ? this : JDp16(QZ1oqTZB.whjgU(str, "weight"), f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O6GpiiET(List list, long j, long j2, int i, VyuNBw vyuNBw, JWdYp jWdYp, ZoQjxgQI zoQjxgQI) {
        aGReLx agrelx;
        int i2;
        PoseTrack_gUo9vfan guo9vfan;
        Object obj;
        String str;
        long j3;
        Object obj2;
        List list2;
        Model3D_eCfmV ecfmv;
        long j4;
        Set set;
        Map map;
        int i3;
        float f;
        if (zoQjxgQI instanceof aGReLx) {
            agrelx = (aGReLx) zoQjxgQI;
            int i4 = agrelx.K9OlLG;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                agrelx.K9OlLG = i4 - Integer.MIN_VALUE;
                aGReLx agrelx2 = agrelx;
                Object obj3 = agrelx2.LyrUgTu;
                i2 = agrelx2.K9OlLG;
                if (i2 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj3);
                    Set veVFw0SX = BVWVeKmIb.veVFw0SX(list);
                    List list3 = this.ul9uLJUM.nccOKIk2y;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj4;
                        if (veVFw0SX.contains(z0ijdx5D.f6rOkeW) && z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                            arrayList.add(obj4);
                        }
                    }
                    if (!arrayList.isEmpty() && i > 0) {
                        long max = Math.max(0L, Math.min(j, j2));
                        long max2 = Math.max(max, Math.max(j, j2));
                        ArrayList AAWjF6fH = Analytics_js1.AAWjF6fH(max, max2, 1000.0d / i);
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj5 = arrayList.get(i5);
                            i5++;
                            kD6XDyk.rinpGNjq6(((Z0ijdx5D) obj5).ezDzCv6, arrayList2);
                        }
                        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2));
                        if (AAWjF6fH.size() * ChGta.size() * 3 <= 200000) {
                            Iterator it = ChGta.iterator();
                            Model3D_eCfmV ecfmv2 = this;
                            while (true) {
                                guo9vfan = ecfmv2.ul9uLJUM;
                                if (!it.hasNext()) {
                                    break;
                                }
                                ecfmv2 = ecfmv2.QsFrG((String) it.next());
                            }
                            if (!ChGta.isEmpty()) {
                                Iterator it2 = ChGta.iterator();
                                loop10: while (it2.hasNext()) {
                                    String str2 = (String) it2.next();
                                    if (!guo9vfan.rGxYDgGQl.containsKey(str2)) {
                                        break;
                                    }
                                    str2.getClass();
                                    ArrayList arrayList3 = new ArrayList(3);
                                    Iterator it3 = it2;
                                    int i6 = 0;
                                    for (int i7 = 3; i6 < i7; i7 = 3) {
                                        arrayList3.add(EffectDef_ts0.WfEYtijf(str2, "xyz".charAt(i6)));
                                        i6++;
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        int size2 = arrayList3.size();
                                        int Ads_i8 = 0;
                                        while (Ads_i8 < size2) {
                                            Object obj6 = arrayList3.get(Ads_i8);
                                            Ads_i8++;
                                            if (!ecfmv2.DeqBrqJkz((String) obj6)) {
                                                break loop10;
                                            }
                                        }
                                    }
                                    it2 = it3;
                                }
                            }
                            Iterator it4 = this.f6rOkeW.f6rOkeW.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it4.next();
                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, this.whjgU)) {
                                    break;
                                }
                            }
                            wrznDVW wrzndvw = (wrznDVW) obj;
                            long j5 = wrzndvw != null ? wrzndvw.pCMOplmOO : 0L;
                            List<Z0ijdx5D> list4 = guo9vfan.nccOKIk2y;
                            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                            for (Z0ijdx5D z0ijdx5D2 : list4) {
                                if (!veVFw0SX.contains(z0ijdx5D2.f6rOkeW)) {
                                    z0ijdx5D2 = Z0ijdx5D.f6rOkeW(z0ijdx5D2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, false, TimelineKeyframeEngine.ezDzCv6, 1535);
                                }
                                arrayList4.add(z0ijdx5D2);
                            }
                            PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, arrayList4, null, 100663295);
                            UI_un0 wDcZsq = ecfmv2.wDcZsq();
                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                            str = "xyz";
                            jDzuuz jdzuuz = new jDzuuz(f6rOkeW, this, j5, wDcZsq, this.K9OlLG, ChGta, AAWjF6fH, vyuNBw, ecfmv2, jWdYp, null);
                            agrelx2.ADIKda = veVFw0SX;
                            agrelx2.AAWjF6fH = ChGta;
                            agrelx2.QVd7WzeM = ecfmv2;
                            agrelx2.ETXmI = max;
                            j3 = max2;
                            agrelx2.yzolvGg = j3;
                            agrelx2.K9OlLG = 1;
                            Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, jdzuuz, agrelx2);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (K54fJgGL == chvqd) {
                                return chvqd;
                            }
                            obj2 = K54fJgGL;
                            list2 = ChGta;
                            ecfmv = ecfmv2;
                            j4 = max;
                            set = veVFw0SX;
                        }
                    }
                    return null;
                }
                if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j6 = agrelx2.yzolvGg;
                j4 = agrelx2.ETXmI;
                ecfmv = agrelx2.QVd7WzeM;
                list2 = agrelx2.AAWjF6fH;
                set = agrelx2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj3);
                obj2 = obj3;
                j3 = j6;
                str = "xyz";
                map = (Map) obj2;
                if (map != null) {
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        String str3 = (String) it5.next();
                        ArrayList arrayList5 = (ArrayList) P70L5.EdgpIq(str3, map);
                        str3.getClass();
                        ArrayList arrayList6 = new ArrayList(3);
                        for (int UI_i9 = 0; UI_i9 < 3; UI_i9++) {
                            arrayList6.add(EffectDef_ts0.WfEYtijf(str3, str.charAt(UI_i9)));
                        }
                        String str4 = str;
                        int size3 = arrayList6.size();
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size3) {
                            Object obj7 = arrayList6.get(i11);
                            i11++;
                            int i12 = i10 + 1;
                            if (i10 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            String str5 = (String) obj7;
                            List DVehOvVpO = ecfmv.DVehOvVpO(str5);
                            Map map2 = map;
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj8 : DVehOvVpO) {
                                Iterator it6 = it5;
                                long j7 = j3;
                                long j8 = ((AXn6vn2N) obj8).AAWjF6fH;
                                if (j8 < j4 || j8 > j7) {
                                    arrayList7.add(obj8);
                                }
                                it5 = it6;
                                j3 = j7;
                            }
                            Iterator it7 = it5;
                            long j9 = j3;
                            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(DVehOvVpO, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                            for (Object obj9 : DVehOvVpO) {
                                linkedHashMap.put(new Long(((AXn6vn2N) obj9).AAWjF6fH), obj9);
                                j4 = j4;
                            }
                            long j10 = j4;
                            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
                            int size4 = arrayList5.size();
                            int i13 = 0;
                            while (i13 < size4) {
                                Object obj10 = arrayList5.get(i13);
                                i13++;
                                DataModel_yluye yluyeVar = (DataModel_yluye) obj10;
                                int i14 = size3;
                                long longValue = ((Number) yluyeVar.ADIKda).longValue();
                                H2ruV h2ruV = (H2ruV) yluyeVar.AAWjF6fH;
                                if (i10 != 0) {
                                    i3 = size4;
                                    f = i10 != 1 ? h2ruV.ezDzCv6 : h2ruV.whjgU;
                                } else {
                                    i3 = size4;
                                    f = h2ruV.f6rOkeW;
                                }
                                float f2 = f;
                                AXn6vn2N aXn6vn2N = (AXn6vn2N) linkedHashMap.get(new Long(longValue));
                                arrayList8.add(aXn6vn2N != null ? AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, f2, d24Zke.LINEAR, null, null, 0, null, null, null, null, 2035) : new AXn6vn2N(null, longValue, f2, null, null, null, 0, null, null, null, null, 2041));
                                size3 = i14;
                                size4 = i3;
                            }
                            ecfmv = ecfmv.krCyMP(str5, BVWVeKmIb.UwABhz(arrayList8, arrayList7));
                            map = map2;
                            j3 = j9;
                            j4 = j10;
                            i10 = i12;
                            it5 = it7;
                        }
                        str = str4;
                    }
                    PoseTrack_gUo9vfan guo9vfan2 = ecfmv.ul9uLJUM;
                    List<Z0ijdx5D> list5 = guo9vfan2.nccOKIk2y;
                    ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                    for (Z0ijdx5D z0ijdx5D3 : list5) {
                        if (set.contains(z0ijdx5D3.f6rOkeW)) {
                            z0ijdx5D3 = Z0ijdx5D.f6rOkeW(z0ijdx5D3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, false, TimelineKeyframeEngine.ezDzCv6, 1535);
                        }
                        arrayList9.add(z0ijdx5D3);
                    }
                    return YjE2wtb2(ecfmv, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, arrayList9, null, 100663295), null, null, null, null, null, null, null, false, 131063).IlzY9q();
                }
                return null;
            }
        }
        agrelx = new aGReLx(this, zoQjxgQI);
        aGReLx agrelx22 = agrelx;
        Object obj32 = agrelx22.LyrUgTu;
        i2 = agrelx22.K9OlLG;
        if (i2 != 0) {
        }
        map = (Map) obj2;
        if (map != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Model3D_eCfmV OOSfM96gc(ziZyFV zizyfv) {
        Object qTFpCLH;
        ziZyFV zizyfv2;
        Object qTFpCLH2;
        ziZyFV zizyfv3;
        ziZyFV NypfFTf = NypfFTf(zizyfv.f6rOkeW);
        if (NypfFTf != null) {
            try {
                qTFpCLH = zizyfv.VqSO4Lt.UgSSdblux();
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            H2ruV h2ruV = (H2ruV) qTFpCLH;
            if (h2ruV == null) {
                h2ruV = NypfFTf.VqSO4Lt;
            }
            H2ruV h2ruV2 = h2ruV;
            try {
                String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(zizyfv.whjgU).toString());
                if (FrFCZD.M2b6zB(DVehOvVpO)) {
                    DVehOvVpO = NypfFTf.whjgU;
                }
                zizyfv2 = NypfFTf;
                try {
                    qTFpCLH2 = ziZyFV.f6rOkeW(zizyfv2, null, DVehOvVpO, zizyfv.ul9uLJUM, zizyfv.l844Z, zizyfv.UgSSdblux, EffectDef_p54LN8d.j8bBm6Bc(zizyfv.HFMOOd6dn, 0.25f, 4.0f), null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, zizyfv.LyrUgTu, zizyfv.wZgCypW, zizyfv.K9OlLG, h2ruV2, zizyfv.qLct9R1Ik, 8069);
                } catch (Throwable th2) {
                    th = th2;
                    qTFpCLH2 = new DataModel_QTFpCLH(th);
                    zizyfv3 = (ziZyFV) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
                    if (zizyfv3 != null) {
                        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
                        List<ziZyFV> list = guo9vfan.u7AVZt5;
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                        while (r3.hasNext()) {
                        }
                        return YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, 117440511), null, null, null, null, null, null, null, false, 131063);
                    }
                    return this;
                }
            } catch (Throwable th3) {
                th = th3;
                zizyfv2 = NypfFTf;
            }
            zizyfv3 = (ziZyFV) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
            if (zizyfv3 != null && !zizyfv3.equals(zizyfv2)) {
                PoseTrack_gUo9vfan guo9vfan2 = this.ul9uLJUM;
                List<ziZyFV> list2 = guo9vfan2.u7AVZt5;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                for (ziZyFV zizyfv4 : list2) {
                    if (EffectDef_kpF3wsvz.efpUr(zizyfv4.f6rOkeW, zizyfv2.f6rOkeW)) {
                        zizyfv4 = zizyfv3;
                    }
                    arrayList2.add(zizyfv4);
                }
                return YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, arrayList2, null, null, 117440511), null, null, null, null, null, null, null, false, 131063);
            }
            return this;
        }
        return this;
    }

    public final Model3D_eCfmV OR3ZV9Ue(long j, String str) {
        str.getClass();
        if (!DeqBrqJkz(str)) {
            return this;
        }
        List DVehOvVpO = DVehOvVpO(str);
        if (DVehOvVpO.isEmpty()) {
            return this;
        }
        Iterator it = DVehOvVpO.iterator();
        while (it.hasNext()) {
            if (((AXn6vn2N) it.next()).AAWjF6fH == j) {
                List DVehOvVpO2 = DVehOvVpO(str);
                ArrayList arrayList = new ArrayList();
                for (Object obj : DVehOvVpO2) {
                    if (((AXn6vn2N) obj).AAWjF6fH != j) {
                        arrayList.add(obj);
                    }
                }
                return krCyMP(str, arrayList);
            }
        }
        return this;
    }

    public final Model3D_eCfmV QsFrG(String str) {
        z55NQeg z55nqeg;
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        str.getClass();
        if (str.length() > 0) {
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else if (!this.pCMOplmOO.contains(str) && !guo9vfan.rGxYDgGQl.containsKey(str) && guo9vfan.rGxYDgGQl.size() < 1024) {
                    PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, P70L5.rinpGNjq6(guo9vfan.rGxYDgGQl, new DataModel_yluye(str, new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6))), null, null, null, null, null, null, null, 133693439);
                    List list = Model3D_mH4x0fxI.f6rOkeW;
                    List l844Z = Model3D_mH4x0fxI.l844Z(f6rOkeW);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : l844Z) {
                        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(((byduVZTB) obj).f6rOkeW);
                        if (EffectDef_kpF3wsvz.efpUr(vm8bbaTX != null ? (String) vm8bbaTX.ADIKda : null, str)) {
                            arrayList.add(obj);
                        }
                    }
                    Map map = this.l844Z;
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        byduVZTB byduvztb = (byduVZTB) obj2;
                        String str2 = byduvztb.f6rOkeW;
                        List list2 = Model3D_mH4x0fxI.f6rOkeW;
                        linkedHashMap.put(str2, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(wDcZsq(), this.whjgU, byduvztb, this.ezDzCv6, this.K9OlLG)));
                    }
                    LinkedHashMap QsFrG = P70L5.QsFrG(map, linkedHashMap);
                    Set set = this.UgSSdblux;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        arrayList2.add(((byduVZTB) obj3).f6rOkeW);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList2.get(i4);
                        i4++;
                        Map map2 = (Map) this.f6rOkeW.nccOKIk2y.get((String) obj4);
                        if (map2 != null && (z55nqeg = (z55NQeg) map2.get(this.whjgU)) != null && z55nqeg.ezDzCv6()) {
                            arrayList3.add(obj4);
                        }
                    }
                    return YjE2wtb2(this, 0L, f6rOkeW, QsFrG, MediaCodec_L8WylxF6.AAWjF6fH(set, arrayList3), null, null, null, null, null, false, 131015);
                }
            }
        }
        return this;
    }

    public final LinkedHashMap RB9Whqf() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = this.ul9uLJUM.u7AVZt5;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ziZyFV) obj).ezDzCv6 == WewPgth.ETXmI) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ziZyFV zizyfv = (ziZyFV) obj2;
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(zizyfv.wZgCypW, "stick.x"), new DataModel_yluye(zizyfv.K9OlLG, "stick.y"))) {
                String str = (String) yluyeVar.ADIKda;
                String str2 = (String) yluyeVar.AAWjF6fH;
                if (str != null) {
                    Object obj3 = linkedHashMap.get(str);
                    if (obj3 == null) {
                        obj3 = lwH0w.rj2oTU(str, linkedHashMap);
                    }
                    Collection collection = (Collection) obj3;
                    H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                    collection.add(new DataModel_yluye(QZ1oqTZB.whjgU(zizyfv.f6rOkeW, str2), Float.valueOf((str2.equals("stick.y") && zizyfv.qLct9R1Ik) ? -1.0f : 1.0f)));
                }
            }
        }
        return linkedHashMap;
    }

    public final boolean RJNeFuOXC(String str) {
        Set set = this.pCMOplmOO;
        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str);
        String str2 = null;
        if (BVWVeKmIb.IlzY9q(set, vm8bbaTX != null ? (String) vm8bbaTX.ADIKda : null) || BVWVeKmIb.IlzY9q(this.ADIKda, EffectDef_vg0.A05T2PMh(str))) {
            return true;
        }
        Set set2 = this.AAWjF6fH;
        DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str);
        if (BVWVeKmIb.IlzY9q(set2, pCMOplmOO != null ? (String) pCMOplmOO.ADIKda : null)) {
            return true;
        }
        Set set3 = this.QVd7WzeM;
        if (str.startsWith("spring:")) {
            String RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "");
            if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                if (str.equals("spring:" + RB9Whqf + ":weight")) {
                    str2 = RB9Whqf;
                }
            }
        }
        return BVWVeKmIb.IlzY9q(set3, str2);
    }

    public final Model3D_eCfmV UgSSdblux(HsZSY hsZSY) {
        return hsZSY.equals(this.ul9uLJUM.qLct9R1Ik) ? this : YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(this.ul9uLJUM, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, hsZSY, null, null, null, null, null, null, null, null, null, 134086655), null, null, null, null, null, null, null, false, 131063);
    }

    public final H2ruV UhKhm3qDn(String str, String str2) {
        str.getClass();
        str2.getClass();
        ziZyFV NypfFTf = NypfFTf(str);
        if (NypfFTf == null) {
            return new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        }
        List ul9uLJUM = QZ1oqTZB.ul9uLJUM(str2);
        return new H2ruV(EdgpIq(ul9uLJUM, this, str, NypfFTf, 0), EdgpIq(ul9uLJUM, this, str, NypfFTf, 1), EdgpIq(ul9uLJUM, this, str, NypfFTf, 2));
    }

    public final Model3D_eCfmV WAs82OgJ(PoseTrack_YF7Lw yF7Lw) {
        List list = Model3D_mH4x0fxI.f6rOkeW;
        byduVZTB UgSSdblux = Model3D_mH4x0fxI.UgSSdblux(yF7Lw);
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        return YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, BVWVeKmIb.Iae6nVod2(guo9vfan.kYyJL6z, yF7Lw), null, null, null, 125829119), H6OWkXZ5h.u7AVZt5(UgSSdblux.f6rOkeW, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(wDcZsq(), this.whjgU, UgSSdblux, this.ezDzCv6, this.K9OlLG)), this.l844Z), null, null, null, null, null, null, false, 131047);
    }

    public final Model3D_eCfmV WfEYtijf(long j, String str) {
        str.getClass();
        ArrayList LjzdkTaiR = LjzdkTaiR(str);
        int i = 0;
        if (!LjzdkTaiR.isEmpty()) {
            int size = LjzdkTaiR.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = LjzdkTaiR.get(i2);
                i2++;
                if (!DeqBrqJkz((String) obj)) {
                    return this;
                }
            }
        }
        int size2 = LjzdkTaiR.size();
        while (i < size2) {
            Object obj2 = LjzdkTaiR.get(i);
            i++;
            this = this.OR3ZV9Ue(j, (String) obj2);
        }
        return this;
    }

    public final float Wfzx5PyIL(String str) {
        str.getClass();
        return ((Number) P70L5.EdgpIq(str, this.l844Z)).floatValue();
    }

    public final String ZcicS(String str, String str2) {
        List list = this.ul9uLJUM.nccOKIk2y;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Z0ijdx5D) it.next()).whjgU);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str).toString());
        if (!FrFCZD.M2b6zB(DVehOvVpO)) {
            str2 = DVehOvVpO;
        }
        if (!veVFw0SX.contains(str2)) {
            return str2;
        }
        Iterator it2 = PXGrCl.udFZ2CUi(2, new tSurZN(19)).iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            String K9OlLG = H6OWkXZ5h.K9OlLG(FrFCZD.hRCPsn(FrFCZD.DVehOvVpO(80 - (" " + intValue).length(), str2)).toString(), " ", intValue);
            if (!veVFw0SX.contains(K9OlLG)) {
                return K9OlLG;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bZnQgG(String str, AQxJ86p36 aQxJ86p36, VyuNBw vyuNBw, ZoQjxgQI zoQjxgQI) {
        zDkvPP zdkvpp;
        int i;
        ziZyFV NypfFTf;
        Model3D_eCfmV j8bBm6Bc;
        ziZyFV zizyfv;
        String str2 = str;
        if (zoQjxgQI instanceof zDkvPP) {
            zdkvpp = (zDkvPP) zoQjxgQI;
            int i2 = zdkvpp.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zdkvpp.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = zdkvpp.QVd7WzeM;
                i = zdkvpp.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NypfFTf = NypfFTf(str);
                    if (NypfFTf != null) {
                        H2ruV h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        int ordinal = NypfFTf.ezDzCv6.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal == 2) {
                                    j8bBm6Bc = j8bBm6Bc(str2, "rot", h2ruV);
                                } else if (ordinal == 3) {
                                    j8bBm6Bc = j8bBm6Bc(str2, "stick", h2ruV);
                                } else if (ordinal != 4) {
                                    Analytics_hLre3N.ADIKda();
                                    return null;
                                }
                            }
                            PoseTrack_gUo9vfan ICM9sxe = ICM9sxe();
                            List list = ICM9sxe.u7AVZt5;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (!EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj2).f6rOkeW, str2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(ICM9sxe, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, 117440511);
                            Float efpUr = efpUr();
                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                            UylqocfV uylqocfV = new UylqocfV(NypfFTf, f6rOkeW, efpUr, aQxJ86p36, vyuNBw, null, 7);
                            zdkvpp.ADIKda = str2;
                            zdkvpp.AAWjF6fH = NypfFTf;
                            zdkvpp.yzolvGg = 1;
                            obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, uylqocfV, zdkvpp);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (obj == chvqd) {
                                return chvqd;
                            }
                        } else {
                            j8bBm6Bc = j8bBm6Bc(str2, "pos", h2ruV);
                        }
                        H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
                        return !QZ1oqTZB.l844Z(NypfFTf.ezDzCv6).contains("weight") ? j8bBm6Bc.Nz1TwXGk(str2, 100.0f) : j8bBm6Bc;
                    }
                    return null;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ziZyFV zizyfv2 = zdkvpp.AAWjF6fH;
                String str3 = zdkvpp.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                NypfFTf = zizyfv2;
                str2 = str3;
                zizyfv = (ziZyFV) obj;
                if (zizyfv != null) {
                    j8bBm6Bc = j8bBm6Bc(str2, "pos", zizyfv.pCMOplmOO);
                    if (NypfFTf.ezDzCv6 == WewPgth.AAWjF6fH) {
                        j8bBm6Bc = j8bBm6Bc.j8bBm6Bc(str2, "pole", zizyfv.ADIKda);
                    }
                    H2ruV h2ruV22 = QZ1oqTZB.f6rOkeW;
                    if (!QZ1oqTZB.l844Z(NypfFTf.ezDzCv6).contains("weight")) {
                    }
                }
                return null;
            }
        }
        zdkvpp = new zDkvPP(this, zoQjxgQI);
        Object obj3 = zdkvpp.QVd7WzeM;
        i = zdkvpp.yzolvGg;
        if (i != 0) {
        }
        zizyfv = (ziZyFV) obj3;
        if (zizyfv != null) {
        }
        return null;
    }

    public final Float efpUr() {
        Object obj;
        float rDKpR1;
        Iterator it = this.f6rOkeW.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, this.whjgU)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null) {
            return null;
        }
        PoseTrack_gUo9vfan K9OlLG = Timeline_an1.K9OlLG(wrzndvw.pCMOplmOO, this.ezDzCv6, this.K9OlLG, this.ul9uLJUM, wDcZsq(), this.whjgU);
        long j = wrzndvw.pCMOplmOO;
        R7ZJN QVd7WzeM = EffectDef_lr.QVd7WzeM(K9OlLG);
        if (QVd7WzeM == null) {
            return null;
        }
        HsZSY hsZSY = K9OlLG.qLct9R1Ik;
        Float f = hsZSY.l844Z;
        float f2 = QVd7WzeM.ezDzCv6;
        if (f != null) {
            rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, f.floatValue() / 1000.0f, f2);
        } else {
            long j2 = this.ezDzCv6 - j;
            rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, ((Math.max(0L, j2) / 1000.0f) * hsZSY.whjgU) + hsZSY.ul9uLJUM, f2);
        }
        return Float.valueOf(rDKpR1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Model3D_eCfmV)) {
            return false;
        }
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
        return this.f6rOkeW.equals(ecfmv.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, ecfmv.whjgU) && this.ezDzCv6 == ecfmv.ezDzCv6 && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, ecfmv.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, ecfmv.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, ecfmv.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, ecfmv.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, ecfmv.pCMOplmOO) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, ecfmv.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, ecfmv.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, ecfmv.QVd7WzeM) && EffectDef_kpF3wsvz.efpUr(this.ETXmI, ecfmv.ETXmI) && this.yzolvGg == ecfmv.yzolvGg && this.LyrUgTu == ecfmv.LyrUgTu && this.wZgCypW.equals(ecfmv.wZgCypW) && EffectDef_kpF3wsvz.efpUr(this.K9OlLG, ecfmv.K9OlLG) && this.VqSO4Lt.equals(ecfmv.VqSO4Lt);
    }

    public final DataModel_yluye ezDzCv6(ziZyFV zizyfv) {
        Object qTFpCLH;
        DataModel_yluye pCMOplmOO;
        String str;
        DataModel_yluye pCMOplmOO2;
        String str2;
        String str3;
        Model3D_eCfmV ecfmv = this;
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        if (guo9vfan.u7AVZt5.size() >= 32) {
            return new DataModel_yluye(ecfmv, "");
        }
        String str4 = ecfmv.whjgU;
        Timeline_CIEeezFy cIEeezFy = ecfmv.f6rOkeW;
        List list = guo9vfan.u7AVZt5;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((ziZyFV) it.next()).f6rOkeW);
        }
        kD6XDyk.rinpGNjq6(ecfmv.AAWjF6fH, hashSet);
        Iterator it2 = ecfmv.HFMOOd6dn.keySet().iterator();
        while (it2.hasNext()) {
            DataModel_yluye pCMOplmOO3 = QZ1oqTZB.pCMOplmOO((String) it2.next());
            if (pCMOplmOO3 != null && (str3 = (String) pCMOplmOO3.ADIKda) != null) {
                hashSet.add(str3);
            }
        }
        for (Map.Entry entry : cIEeezFy.u7AVZt5.entrySet()) {
            String str5 = (String) entry.getKey();
            Collection collection = (List) ((Map) entry.getValue()).get(str4);
            if (collection == null) {
                collection = iSrlW8ZYG.ADIKda;
            }
            if (!collection.isEmpty() && (pCMOplmOO2 = QZ1oqTZB.pCMOplmOO(str5)) != null && (str2 = (String) pCMOplmOO2.ADIKda) != null) {
                hashSet.add(str2);
            }
        }
        for (Map.Entry entry2 : cIEeezFy.nccOKIk2y.entrySet()) {
            String str6 = (String) entry2.getKey();
            if (((Map) entry2.getValue()).containsKey(str4) && (pCMOplmOO = QZ1oqTZB.pCMOplmOO(str6)) != null && (str = (String) pCMOplmOO.ADIKda) != null) {
                hashSet.add(str);
            }
        }
        Iterator it3 = PXGrCl.udFZ2CUi(1, new tSurZN(21)).iterator();
        while (true) {
            if (!it3.hasNext()) {
                MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
                return null;
            }
            String pCMOplmOO4 = lwH0w.pCMOplmOO(((Integer) it3.next()).intValue(), "h");
            if (!hashSet.contains(pCMOplmOO4)) {
                try {
                    qTFpCLH = ziZyFV.f6rOkeW(zizyfv, pCMOplmOO4, ecfmv.hRCPsn(zizyfv.whjgU, pCMOplmOO4), null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262140);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                ziZyFV zizyfv2 = (ziZyFV) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (zizyfv2 == null) {
                    return new DataModel_yluye(ecfmv, "");
                }
                UI_un0 wDcZsq = ecfmv.wDcZsq();
                PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, BVWVeKmIb.Iae6nVod2(guo9vfan.u7AVZt5, zizyfv2), null, null, 117440511);
                Map map = ecfmv.l844Z;
                List list2 = Model3D_mH4x0fxI.f6rOkeW;
                ArrayList ul9uLJUM = Model3D_mH4x0fxI.ul9uLJUM(zizyfv2);
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ul9uLJUM, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                int size = ul9uLJUM.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    byduVZTB byduvztb = (byduVZTB) ul9uLJUM.get(i);
                    String str7 = byduvztb.f6rOkeW;
                    List list3 = Model3D_mH4x0fxI.f6rOkeW;
                    linkedHashMap.put(str7, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(wDcZsq, ecfmv.whjgU, byduvztb, ecfmv.ezDzCv6, ecfmv.K9OlLG)));
                    i = i2;
                }
                return new DataModel_yluye(YjE2wtb2(ecfmv, 0L, f6rOkeW, P70L5.QsFrG(map, linkedHashMap), null, null, null, null, null, null, false, 131047), pCMOplmOO4);
            }
            ecfmv = this;
        }
    }

    public final Model3D_eCfmV f6rOkeW(String str) {
        str.getClass();
        Model3D_eCfmV QsFrG = QsFrG(str);
        ArrayList LjzdkTaiR = QsFrG.LjzdkTaiR(str);
        if (!LjzdkTaiR.isEmpty()) {
            int i = 0;
            if (!LjzdkTaiR.isEmpty()) {
                int size = LjzdkTaiR.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = LjzdkTaiR.get(i2);
                    i2++;
                    if (!QsFrG.DeqBrqJkz((String) obj)) {
                    }
                }
            }
            int size2 = LjzdkTaiR.size();
            while (i < size2) {
                Object obj2 = LjzdkTaiR.get(i);
                i++;
                String str2 = (String) obj2;
                QsFrG = QsFrG.xBmcM(QsFrG.tGbU5au(str2), QsFrG.Wfzx5PyIL(str2));
            }
            return QsFrG;
        }
        return this;
    }

    public final Model3D_eCfmV f8UnRI8(String str, Set set) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        Map map = guo9vfan.rGxYDgGQl;
        List list = guo9vfan.nccOKIk2y;
        List list2 = guo9vfan.u7AVZt5;
        Set keySet = map.keySet();
        Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
        Set keySet2 = cIEeezFy.u7AVZt5.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = keySet2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX((String) it.next());
            String str2 = vm8bbaTX != null ? (String) vm8bbaTX.ADIKda : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        LinkedHashSet AAWjF6fH = MediaCodec_L8WylxF6.AAWjF6fH(keySet, arrayList);
        Set keySet3 = cIEeezFy.nccOKIk2y.keySet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = keySet3.iterator();
        while (it2.hasNext()) {
            DataModel_yluye vm8bbaTX2 = EffectDef_ts0.vm8bbaTX((String) it2.next());
            String str3 = vm8bbaTX2 != null ? (String) vm8bbaTX2.ADIKda : null;
            if (str3 != null) {
                arrayList2.add(str3);
            }
        }
        Set set2 = set;
        Set HFMOOd6dn = MediaCodec_L8WylxF6.HFMOOd6dn(MediaCodec_L8WylxF6.AAWjF6fH(AAWjF6fH, arrayList2), set2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ziZyFV y5Wb1RRUB = y5Wb1RRUB((ziZyFV) it3.next(), set);
            if (y5Wb1RRUB != null) {
                arrayList3.add(y5Wb1RRUB);
            }
        }
        int i = 10;
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((ziZyFV) it4.next()).f6rOkeW);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList4);
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList3.get(i3);
            i3++;
            arrayList5.add(((ziZyFV) obj).f6rOkeW);
        }
        Set HFMOOd6dn2 = MediaCodec_L8WylxF6.HFMOOd6dn(veVFw0SX, BVWVeKmIb.veVFw0SX(arrayList5));
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : list) {
            List list3 = ((Z0ijdx5D) obj2).ezDzCv6;
            if (!list3.isEmpty()) {
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    if (!set.contains((String) it5.next())) {
                        break;
                    }
                }
            }
            arrayList6.add(obj2);
        }
        ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            arrayList7.add(((Z0ijdx5D) it6.next()).f6rOkeW);
        }
        Set veVFw0SX2 = BVWVeKmIb.veVFw0SX(arrayList7);
        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
        int size2 = arrayList6.size();
        while (i2 < size2) {
            Object obj3 = arrayList6.get(i2);
            i2++;
            arrayList8.add(((Z0ijdx5D) obj3).f6rOkeW);
        }
        Set HFMOOd6dn3 = MediaCodec_L8WylxF6.HFMOOd6dn(veVFw0SX2, BVWVeKmIb.veVFw0SX(arrayList8));
        Map map2 = guo9vfan.rGxYDgGQl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (set.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List<PoseTrack_YF7Lw> list4 = guo9vfan.kYyJL6z;
        ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(list4, 10));
        for (PoseTrack_YF7Lw yF7Lw : list4) {
            List list5 = yF7Lw.UgSSdblux;
            Set set3 = HFMOOd6dn;
            ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(list5, i));
            Iterator it7 = list5.iterator();
            while (it7.hasNext()) {
                PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) it7.next();
                Map map3 = xt3f2.whjgU;
                Iterator it8 = it7;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map3.entrySet()) {
                    Set set4 = HFMOOd6dn3;
                    if (set.contains((String) entry2.getKey())) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        HFMOOd6dn3 = set4;
                        HFMOOd6dn2 = HFMOOd6dn2;
                    } else {
                        HFMOOd6dn3 = set4;
                    }
                }
                arrayList10.add(new PoseTrack_Xt3f2(xt3f2.f6rOkeW, linkedHashMap2));
                it7 = it8;
                HFMOOd6dn3 = HFMOOd6dn3;
                HFMOOd6dn2 = HFMOOd6dn2;
            }
            arrayList9.add(PoseTrack_YF7Lw.f6rOkeW(yF7Lw, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList10, 31));
            HFMOOd6dn = set3;
            i = 10;
        }
        Set set5 = HFMOOd6dn;
        Set set6 = HFMOOd6dn3;
        Set set7 = HFMOOd6dn2;
        List list6 = guo9vfan.efpUr;
        ArrayList arrayList11 = new ArrayList();
        for (Object obj4 : list6) {
            if (set.contains(((WTz79Z) obj4).whjgU)) {
                arrayList11.add(obj4);
            }
        }
        PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31), null, linkedHashMap, str, null, null, arrayList9, arrayList3, arrayList6, arrayList11, 6684671);
        Set HFMOOd6dn4 = MediaCodec_L8WylxF6.HFMOOd6dn(MediaCodec_L8WylxF6.AAWjF6fH(this.pCMOplmOO, set5), set2);
        LinkedHashSet AAWjF6fH2 = MediaCodec_L8WylxF6.AAWjF6fH(this.AAWjF6fH, set7);
        LinkedHashSet AAWjF6fH3 = MediaCodec_L8WylxF6.AAWjF6fH(this.QVd7WzeM, set6);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : this.l844Z.entrySet()) {
            if (UwABhz(set7, set6, set5, (String) entry3.getKey())) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        Set set8 = this.UgSSdblux;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj5 : set8) {
            if (UwABhz(set7, set6, set5, (String) obj5)) {
                linkedHashSet.add(obj5);
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry4 : this.HFMOOd6dn.entrySet()) {
            if (UwABhz(set7, set6, set5, (String) entry4.getKey())) {
                linkedHashMap4.put(entry4.getKey(), entry4.getValue());
            }
        }
        return YjE2wtb2(this, 0L, f6rOkeW, linkedHashMap3, linkedHashSet, linkedHashMap4, HFMOOd6dn4, null, AAWjF6fH2, AAWjF6fH3, false, 129287);
    }

    public final boolean fOimT(Model3D_eCfmV ecfmv) {
        ecfmv.getClass();
        return EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, ecfmv.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, ecfmv.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, ecfmv.pCMOplmOO) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, ecfmv.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, ecfmv.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, ecfmv.QVd7WzeM);
    }

    public final String hRCPsn(String str, String str2) {
        List list = this.ul9uLJUM.u7AVZt5;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ziZyFV) it.next()).whjgU);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str).toString());
        if (!FrFCZD.M2b6zB(DVehOvVpO)) {
            str2 = DVehOvVpO;
        }
        if (!veVFw0SX.contains(str2)) {
            return str2;
        }
        Iterator it2 = PXGrCl.udFZ2CUi(2, new tSurZN(18)).iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            String K9OlLG = H6OWkXZ5h.K9OlLG(FrFCZD.hRCPsn(FrFCZD.DVehOvVpO(80 - (" " + intValue).length(), str2)).toString(), " ", intValue);
            if (!veVFw0SX.contains(K9OlLG)) {
                return K9OlLG;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
        return null;
    }

    public final int hashCode() {
        int hashCode = (this.QVd7WzeM.hashCode() + ((this.AAWjF6fH.hashCode() + ((this.ADIKda.hashCode() + ((this.pCMOplmOO.hashCode() + cJndfciT.LyrUgTu(this.HFMOOd6dn, (this.UgSSdblux.hashCode() + cJndfciT.LyrUgTu(this.l844Z, (this.ul9uLJUM.hashCode() + x81uH1X.UgSSdblux(this.ezDzCv6, cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31)) * 31, 31)) * 31, 31)) * 31)) * 31)) * 31)) * 31;
        RBMrQ rBMrQ = this.ETXmI;
        int hashCode2 = (this.wZgCypW.hashCode() + cJndfciT.yzolvGg(x81uH1X.UgSSdblux(this.yzolvGg, (hashCode + (rBMrQ == null ? 0 : rBMrQ.hashCode())) * 31, 31), 31, this.LyrUgTu)) * 31;
        Timeline_DK9QFO dk9qfo = this.K9OlLG;
        return this.VqSO4Lt.hashCode() + ((hashCode2 + (dk9qfo != null ? dk9qfo.hashCode() : 0)) * 31);
    }

    public final Model3D_eCfmV j8bBm6Bc(String str, String str2, H2ruV h2ruV) {
        int nextInt;
        str.getClass();
        h2ruV.getClass();
        ziZyFV NypfFTf = NypfFTf(str);
        if (NypfFTf != null) {
            H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
            if (QZ1oqTZB.l844Z(NypfFTf.ezDzCv6).contains(str2)) {
                List ul9uLJUM = QZ1oqTZB.ul9uLJUM(str2);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ul9uLJUM, 10));
                Iterator it = ul9uLJUM.iterator();
                while (it.hasNext()) {
                    arrayList.add(QZ1oqTZB.whjgU(str, (String) it.next()));
                }
                int i = 0;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!DeqBrqJkz((String) obj)) {
                            break;
                        }
                    }
                }
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6));
                if (!this.LyrUgTu) {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            if (!DVehOvVpO((String) obj2).isEmpty()) {
                            }
                        }
                    }
                    Iterator it2 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it2;
                        if (!vga4y9fVar.QVd7WzeM) {
                            return this;
                        }
                        int nextInt2 = vga4y9fVar.nextInt();
                        this = this.JDp16((String) arrayList.get(nextInt2), ((Number) w1oFEcp8.get(nextInt2)).floatValue());
                    }
                }
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                Iterator it3 = udFZ2CUi.iterator();
                while (true) {
                    vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                    if (!vga4y9fVar2.QVd7WzeM) {
                        break;
                    }
                    int nextInt3 = vga4y9fVar2.nextInt();
                    byduVZTB tGbU5au = tGbU5au((String) arrayList.get(nextInt3));
                    arrayList2.add(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) w1oFEcp8.get(nextInt3)).floatValue(), tGbU5au.UgSSdblux, tGbU5au.HFMOOd6dn)));
                }
                Iterable udFZ2CUi2 = oq9Xze3p.udFZ2CUi(arrayList);
                if (!(udFZ2CUi2 instanceof Collection) || !((Collection) udFZ2CUi2).isEmpty()) {
                    Iterator it4 = udFZ2CUi2.iterator();
                    do {
                        vga4y9f vga4y9fVar3 = (vga4y9f) it4;
                        if (!vga4y9fVar3.QVd7WzeM) {
                            break;
                        }
                        nextInt = vga4y9fVar3.nextInt();
                        if (((Number) arrayList2.get(nextInt)).floatValue() != Wfzx5PyIL((String) arrayList.get(nextInt))) {
                            break;
                        }
                    } while (A05T2PMh((String) arrayList.get(nextInt)));
                    Iterator it5 = oq9Xze3p.udFZ2CUi(arrayList).iterator();
                    while (true) {
                        vga4y9f vga4y9fVar4 = (vga4y9f) it5;
                        if (!vga4y9fVar4.QVd7WzeM) {
                            break;
                        }
                        int nextInt4 = vga4y9fVar4.nextInt();
                        this = this.xBmcM(this.tGbU5au((String) arrayList.get(nextInt4)), ((Number) arrayList2.get(nextInt4)).floatValue());
                    }
                }
            }
        }
        return this;
    }

    public final Model3D_eCfmV jFnKp(vIMA6 vima6) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        vIMA6 vima62 = guo9vfan.v1apS;
        return (vima62 == null || vima6.equals(vima62)) ? this : YjE2wtb2(this, 0L, Timeline_an1.WfEYtijf(guo9vfan, vima6), null, null, null, null, null, null, null, false, 131063);
    }

    public final Model3D_eCfmV jdqpC(moqyAYg moqyayg) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(guo9vfan.ETXmI, null, TimelineKeyframeEngine.ezDzCv6, null, moqyayg, null, null, false, null, null, 1007), null, null, null, null, null, null, null, null, null, null, null, 134215679);
        if (moqyayg == null) {
            return YjE2wtb2(this, 0L, f6rOkeW, null, null, null, null, null, null, null, false, 131063);
        }
        return YjE2wtb2(this, 0L, f6rOkeW, H6OWkXZ5h.u7AVZt5(EffectDef_a21.vm8bbaTX("environment", "rotation"), Float.valueOf(moqyayg.ul9uLJUM), H6OWkXZ5h.u7AVZt5(EffectDef_a21.vm8bbaTX("environment", "intensity"), Float.valueOf(moqyayg.ezDzCv6), this.l844Z)), null, null, null, null, null, null, false, 131047);
    }

    public final Model3D_eCfmV kpJ6UDC(String str, tvAmOQAiJ tvamoqaij) {
        List list;
        Model3D_eCfmV ecfmv = this;
        tvAmOQAiJ tvamoqaij2 = tvamoqaij;
        str.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        if ((guo9vfan.rj2oTU != null || guo9vfan.v1apS != null) && Model3D_kWqxv.ezDzCv6.contains(str) && ((list = guo9vfan.ADIKda) == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (EffectDef_kpF3wsvz.efpUr(((kwxop) it.next()).f6rOkeW, str)) {
                    if (tvamoqaij2 != null) {
                        for (int i = 0; i < 4; i++) {
                            String AAWjF6fH = x81uH1X.AAWjF6fH("baseColorFactor.", "rgba".charAt(i));
                            if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(AAWjF6fH) || FrFCZD.EdgpIq(AAWjF6fH, ':')) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            if (ecfmv.DeqBrqJkz("mat:" + str + ":" + AAWjF6fH)) {
                            }
                        }
                    }
                    String VqSO4Lt = cJndfciT.VqSO4Lt(guo9vfan.rj2oTU != null ? "text" : "shape", "-", str, "-image");
                    List<kwxop> list2 = guo9vfan.ADIKda;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (kwxop kwxopVar : list2) {
                        if (EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, str)) {
                            Map map = kwxopVar.l844Z;
                            kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, null, tvamoqaij2 == null ? P70L5.Je7HgT("baseColorTexture", map) : P70L5.rinpGNjq6(map, new DataModel_yluye("baseColorTexture", tvamoqaij2)), null, false, Token.DEC);
                        }
                        arrayList.add(kwxopVar);
                    }
                    Map map2 = guo9vfan.AAWjF6fH;
                    String str2 = "rgba";
                    Model3D_eCfmV YjE2wtb2 = YjE2wtb2(ecfmv, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList, tvamoqaij2 == null ? P70L5.Je7HgT(VqSO4Lt, map2) : P70L5.rinpGNjq6(map2, new DataModel_yluye(VqSO4Lt, tvamoqaij2.f6rOkeW)), null, null, null, null, null, null, null, null, null, null, null, null, 134216959), null, null, null, null, null, null, null, false, 131063);
                    if (tvamoqaij == null) {
                        return YjE2wtb2;
                    }
                    int i2 = 0;
                    while (i2 < 4) {
                        String str3 = str2;
                        String AAWjF6fH2 = x81uH1X.AAWjF6fH("baseColorFactor.", str3.charAt(i2));
                        if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(AAWjF6fH2) || FrFCZD.EdgpIq(AAWjF6fH2, ':')) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        YjE2wtb2 = YjE2wtb2.JDp16(H6OWkXZ5h.rj2oTU("mat:", str, ":", AAWjF6fH2), 1.0f);
                        i2++;
                        str2 = str3;
                    }
                    return YjE2wtb2;
                }
                ecfmv = this;
                tvamoqaij2 = tvamoqaij;
            }
        }
        return this;
    }

    public final Model3D_eCfmV krCyMP(String str, ArrayList arrayList) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        str.getClass();
        if (DeqBrqJkz(str)) {
            byduVZTB tGbU5au = tGbU5au(str);
            int i = 0;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
                    if (aXn6vn2N.AAWjF6fH < 0 || Math.abs(aXn6vn2N.QVd7WzeM) > Float.MAX_VALUE || aXn6vn2N.VqSO4Lt != null) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                arrayList2.add(Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            }
            if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2)).size() == arrayList.size()) {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    arrayList3.add(((AXn6vn2N) obj3).ADIKda);
                }
                if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)).size() == arrayList.size()) {
                    List<AXn6vn2N> pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList, new Z7Ehm3(23));
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                    for (AXn6vn2N aXn6vn2N2 : pKfbhz1) {
                        arrayList4.add(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, EffectDef_p54LN8d.j8bBm6Bc(aXn6vn2N2.QVd7WzeM, tGbU5au.UgSSdblux, tGbU5au.HFMOOd6dn), tGbU5au.pCMOplmOO ? d24Zke.HOLD : aXn6vn2N2.ETXmI, null, null, 0, null, null, null, null, 2035));
                    }
                    if (!arrayList4.equals(DVehOvVpO(str))) {
                        if (arrayList4.isEmpty()) {
                            List list = Model3D_mH4x0fxI.f6rOkeW;
                            guo9vfan = Model3D_mH4x0fxI.yzolvGg(guo9vfan, tGbU5au, Wfzx5PyIL(str));
                        }
                        Model3D_eCfmV YjE2wtb2 = YjE2wtb2(this, 0L, guo9vfan, null, null, P70L5.rinpGNjq6(this.HFMOOd6dn, new DataModel_yluye(str, arrayList4)), null, null, null, null, false, 130999);
                        List list2 = Model3D_mH4x0fxI.f6rOkeW;
                        return YjE2wtb2(YjE2wtb2, 0L, null, H6OWkXZ5h.u7AVZt5(str, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(YjE2wtb2.wDcZsq(), this.whjgU, YjE2wtb2.tGbU5au(str), M2b6zB(str), this.K9OlLG)), YjE2wtb2.l844Z), null, null, null, null, null, null, false, 131055);
                    }
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x02f7, code lost:
    
        if (r7.equals("spring:" + r10 + ":weight") != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x035e, code lost:
    
        if (r7.equals("spring:" + r4 + ":weight") != false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03b9, code lost:
    
        if (r7.equals("spring:" + r4 + ":weight") != false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0174, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_yluye l844Z(List list, AQxJ86p36 aQxJ86p36, String str) {
        String str2;
        Object qTFpCLH;
        Z0ijdx5D z0ijdx5D;
        Map map;
        Set set;
        z55NQeg z55nqeg;
        String RB9Whqf;
        String RB9Whqf2;
        String RB9Whqf3;
        Integer num;
        Map map2;
        PoseTrack_gUo9vfan guo9vfan;
        String str3;
        int i;
        ArrayList arrayList;
        List list2;
        Model3D_eCfmV ecfmv = this;
        Set set2 = ecfmv.UgSSdblux;
        Timeline_CIEeezFy cIEeezFy = ecfmv.f6rOkeW;
        Map map3 = cIEeezFy.nccOKIk2y;
        String str4 = ecfmv.whjgU;
        aQxJ86p36.getClass();
        List<Ary37> list3 = aQxJ86p36.f6rOkeW;
        LinkedHashMap linkedHashMap = aQxJ86p36.whjgU;
        str.getClass();
        PoseTrack_gUo9vfan guo9vfan2 = ecfmv.ul9uLJUM;
        List list4 = guo9vfan2.nccOKIk2y;
        List list5 = guo9vfan2.nccOKIk2y;
        if (list4.size() >= 32) {
            return new DataModel_yluye(ecfmv, "");
        }
        Iterator it = list5.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((Z0ijdx5D) it.next()).ezDzCv6.size();
        }
        int min = Math.min(256, 512 - i2);
        if (min <= 0) {
            return new DataModel_yluye(ecfmv, "");
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = list5.iterator();
        while (it2.hasNext()) {
            kD6XDyk.rinpGNjq6(((Z0ijdx5D) it2.next()).ezDzCv6, hashSet);
        }
        HashMap hashMap = new HashMap();
        for (Ary37 ary37 : list3) {
            String str5 = ary37.ezDzCv6;
            if (str5 != null) {
                Object obj = hashMap.get(str5);
                if (obj == null) {
                    list2 = list3;
                    ArrayList arrayList2 = new ArrayList();
                    hashMap.put(str5, arrayList2);
                    obj = arrayList2;
                } else {
                    list2 = list3;
                }
                ((Collection) obj).add(ary37.f6rOkeW);
            } else {
                list2 = list3;
            }
            list3 = list2;
        }
        List list6 = list3;
        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(list));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : ChGta) {
            if (linkedHashMap.containsKey((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList3.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            int i4 = size;
            Object obj3 = arrayList3.get(i3);
            int i5 = i3 + 1;
            String str6 = (String) obj3;
            if (arrayList3.isEmpty()) {
                map2 = map3;
                guo9vfan = guo9vfan2;
            } else {
                map2 = map3;
                int size2 = arrayList3.size();
                guo9vfan = guo9vfan2;
                int i6 = 0;
                while (i6 < size2) {
                    Object obj4 = arrayList3.get(i6);
                    int i7 = i6 + 1;
                    int Ads_i8 = size2;
                    String str7 = (String) obj4;
                    if (EffectDef_kpF3wsvz.efpUr(str7, str6)) {
                        str3 = str6;
                        i = i7;
                    } else {
                        str3 = str6;
                        Ary37 ary372 = (Ary37) linkedHashMap.get(str6);
                        String str8 = ary372 != null ? ary372.ezDzCv6 : null;
                        i = i7;
                        int UI_i9 = 0;
                        while (str8 != null) {
                            int i10 = UI_i9 + 1;
                            arrayList = arrayList3;
                            if (UI_i9 <= list6.size()) {
                                if (str8.equals(str7)) {
                                    break;
                                }
                                Ary37 ary373 = (Ary37) linkedHashMap.get(str8);
                                str8 = ary373 != null ? ary373.ezDzCv6 : null;
                                UI_i9 = i10;
                                arrayList3 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList3;
                    i6 = i;
                    size2 = Ads_i8;
                    str6 = str3;
                    arrayList3 = arrayList;
                }
            }
            arrayList = arrayList3;
            arrayList5.add(obj3);
            size = i4;
            i3 = i5;
            arrayList3 = arrayList;
            map3 = map2;
            guo9vfan2 = guo9vfan;
        }
        Map map4 = map3;
        PoseTrack_gUo9vfan guo9vfan3 = guo9vfan2;
        int size3 = arrayList5.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj5 = arrayList5.get(i11);
            i11++;
            JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7(Timeline_xc1.LjzdkTaiR((String) obj5));
            while (!jAvXTOIr7.isEmpty() && arrayList4.size() < min) {
                String str9 = (String) jAvXTOIr7.removeLast();
                if (hashSet2.add(str9)) {
                    if (!hashSet.contains(str9)) {
                        arrayList4.add(str9);
                    }
                    List list7 = (List) hashMap.get(str9);
                    if (list7 != null) {
                        Iterator it3 = new MLssvD(list7).iterator();
                        while (true) {
                            ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it3).AAWjF6fH;
                            if (listIterator.hasPrevious()) {
                                jAvXTOIr7.addLast((String) listIterator.previous());
                            }
                        }
                    }
                }
            }
        }
        if (arrayList4.isEmpty()) {
            return new DataModel_yluye(ecfmv, "");
        }
        XH4K0BqL PnSrZ3uQZ = BVWVeKmIb.PnSrZ3uQZ(arrayList4);
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(PnSrZ3uQZ, 10));
        int i12 = 16;
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
        Iterator it4 = PnSrZ3uQZ.iterator();
        while (true) {
            BKDHLJ bkdhlj = (BKDHLJ) it4;
            if (!((Iterator) bkdhlj.QVd7WzeM).hasNext()) {
                break;
            }
            K0nzAmpx k0nzAmpx = (K0nzAmpx) bkdhlj.next();
            linkedHashMap2.put(k0nzAmpx.whjgU, Integer.valueOf(k0nzAmpx.f6rOkeW));
        }
        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
        int size4 = arrayList4.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj6 = arrayList4.get(i13);
            i13++;
            Ary37 ary374 = (Ary37) linkedHashMap.get((String) obj6);
            String str10 = ary374 != null ? ary374.ezDzCv6 : null;
            int i14 = 0;
            while (str10 != null && !linkedHashMap2.containsKey(str10)) {
                int i15 = i14 + 1;
                if (i14 > list6.size()) {
                    break;
                }
                Ary37 ary375 = (Ary37) linkedHashMap.get(str10);
                str10 = ary375 != null ? ary375.ezDzCv6 : null;
                i14 = i15;
            }
            arrayList6.add(Integer.valueOf((str10 == null || (num = (Integer) linkedHashMap2.get(str10)) == null) ? -1 : num.intValue()));
        }
        HashSet hashSet3 = new HashSet();
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            hashSet3.add(((Z0ijdx5D) it5.next()).f6rOkeW);
        }
        kD6XDyk.rinpGNjq6(ecfmv.QVd7WzeM, hashSet3);
        for (String str11 : ecfmv.HFMOOd6dn.keySet()) {
            str11.getClass();
            if (str11.startsWith("spring:")) {
                RB9Whqf3 = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str11, "spring:"), ':', "");
                if (EffectDef_AzTh91e.QsFrG(RB9Whqf3)) {
                }
            }
            RB9Whqf3 = null;
            if (RB9Whqf3 != null) {
                hashSet3.add(RB9Whqf3);
            }
        }
        for (Map.Entry entry : cIEeezFy.u7AVZt5.entrySet()) {
            String str12 = (String) entry.getKey();
            Collection collection = (List) ((Map) entry.getValue()).get(str4);
            if (collection == null) {
                collection = iSrlW8ZYG.ADIKda;
            }
            if (!collection.isEmpty()) {
                str12.getClass();
                if (str12.startsWith("spring:")) {
                    RB9Whqf2 = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str12, "spring:"), ':', "");
                    if (EffectDef_AzTh91e.QsFrG(RB9Whqf2)) {
                    }
                }
                RB9Whqf2 = null;
                if (RB9Whqf2 != null) {
                    hashSet3.add(RB9Whqf2);
                }
            }
        }
        for (Map.Entry entry2 : map4.entrySet()) {
            String str13 = (String) entry2.getKey();
            if (((Map) entry2.getValue()).containsKey(str4)) {
                str13.getClass();
                if (str13.startsWith("spring:")) {
                    RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str13, "spring:"), ':', "");
                    if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                    }
                }
                RB9Whqf = null;
                if (RB9Whqf != null) {
                    hashSet3.add(RB9Whqf);
                }
            }
        }
        Iterator it6 = PXGrCl.udFZ2CUi(1, new tSurZN(i12)).iterator();
        while (it6.hasNext()) {
            String pCMOplmOO = lwH0w.pCMOplmOO(((Integer) it6.next()).intValue(), "s");
            if (!hashSet3.contains(pCMOplmOO)) {
                try {
                    try {
                        Object z0ijdx5D2 = new Z0ijdx5D(pCMOplmOO, ecfmv.ZcicS(str, pCMOplmOO), arrayList4, arrayList6, 40.0f, 60.0f, 40.0f, 4.0f, true, true, 100.0f);
                        str2 = pCMOplmOO;
                        qTFpCLH = z0ijdx5D2;
                    } catch (Throwable th) {
                        th = th;
                        str2 = pCMOplmOO;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        z0ijdx5D = (Z0ijdx5D) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                        if (z0ijdx5D != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = pCMOplmOO;
                }
                z0ijdx5D = (Z0ijdx5D) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (z0ijdx5D != null) {
                    return new DataModel_yluye(ecfmv, "");
                }
                List list8 = Model3D_mH4x0fxI.f6rOkeW;
                byduVZTB ETXmI = Model3D_mH4x0fxI.ETXmI(z0ijdx5D);
                String str14 = ETXmI.f6rOkeW;
                PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, BVWVeKmIb.Iae6nVod2(guo9vfan3.nccOKIk2y, z0ijdx5D), null, 100663295);
                Map u7AVZt5 = H6OWkXZ5h.u7AVZt5(str14, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(ecfmv.wDcZsq(), ecfmv.whjgU, ETXmI, ecfmv.ezDzCv6, ecfmv.K9OlLG)), ecfmv.l844Z);
                Map map5 = (Map) map4.get(str14);
                if (map5 == null || (z55nqeg = (z55NQeg) map5.get(str4)) == null || !z55nqeg.ezDzCv6()) {
                    map = u7AVZt5;
                    set = set2;
                } else {
                    map = u7AVZt5;
                    set = MediaCodec_L8WylxF6.QVd7WzeM(set2, str14);
                }
                return new DataModel_yluye(YjE2wtb2(ecfmv, 0L, f6rOkeW, map, set, null, null, null, null, null, false, 131015), str2);
            }
            ecfmv = this;
        }
        MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
        return null;
    }

    public final Model3D_eCfmV lfEweIeJ(String str, H2ruV h2ruV) {
        str.getClass();
        h2ruV.getClass();
        ArrayList arrayList = new ArrayList(3);
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            String AAWjF6fH = x81uH1X.AAWjF6fH("direction.", "xyz".charAt(i2));
            if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(AAWjF6fH) || FrFCZD.EdgpIq(AAWjF6fH, ':')) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            arrayList.add("light:" + str + ":" + AAWjF6fH);
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!DeqBrqJkz((String) obj)) {
                    return this;
                }
            }
        }
        H2ruV UgSSdblux = h2ruV.UgSSdblux();
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(UgSSdblux.f6rOkeW), Float.valueOf(UgSSdblux.whjgU), Float.valueOf(UgSSdblux.ezDzCv6));
        Iterator it = BVWVeKmIb.pKfbhz1(oq9Xze3p.udFZ2CUi(arrayList), new pLeqNID(7, w1oFEcp8)).iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            this = this.JDp16((String) arrayList.get(intValue), ((Number) w1oFEcp8.get(intValue)).floatValue());
        }
        return this;
    }

    public final Model3D_eCfmV mGCpGuKJ(PoseTrack_YF7Lw yF7Lw) {
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        List<PoseTrack_YF7Lw> list = guo9vfan.kYyJL6z;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (PoseTrack_YF7Lw yF7Lw2 : list) {
            if (EffectDef_kpF3wsvz.efpUr(yF7Lw2.f6rOkeW, yF7Lw.f6rOkeW)) {
                yF7Lw2 = yF7Lw;
            }
            arrayList.add(yF7Lw2);
        }
        return YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, null, 125829119), null, null, null, null, null, null, null, false, 131063);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da A[EDGE_INSN: B:37:0x00da->B:15:0x00da BREAK  A[LOOP:0: B:19:0x00a3->B:36:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object nRQYckxJL(String str, AQxJ86p36 aQxJ86p36, String str2, VyuNBw vyuNBw, ZoQjxgQI zoQjxgQI) {
        e5H7n e5h7n;
        int i;
        Object obj;
        PoseTrack_YF7Lw yF7Lw;
        String str3;
        Object K54fJgGL;
        List list;
        Iterator it;
        if (zoQjxgQI instanceof e5H7n) {
            e5h7n = (e5H7n) zoQjxgQI;
            int i2 = e5h7n.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e5h7n.yzolvGg = i2 - Integer.MIN_VALUE;
                e5H7n e5h7n2 = e5h7n;
                Object obj2 = e5h7n2.QVd7WzeM;
                i = e5h7n2.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
                    Iterator it2 = guo9vfan.kYyJL6z.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj).f6rOkeW, str)) {
                            break;
                        }
                    }
                    yF7Lw = (PoseTrack_YF7Lw) obj;
                    if (yF7Lw != null && guo9vfan.kYyJL6z.size() < 64) {
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        UylqocfV uylqocfV = new UylqocfV(this, yF7Lw, aQxJ86p36, vyuNBw, null, 6);
                        str3 = str2;
                        e5h7n2.ADIKda = str3;
                        e5h7n2.AAWjF6fH = yF7Lw;
                        e5h7n2.yzolvGg = 1;
                        K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, uylqocfV, e5h7n2);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (K54fJgGL == chvqd) {
                            return chvqd;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yF7Lw = e5h7n2.AAWjF6fH;
                String str4 = e5h7n2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj2);
                K54fJgGL = obj2;
                str3 = str4;
                List list2 = (List) K54fJgGL;
                list = yF7Lw.UgSSdblux;
                if (list != null || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!((PoseTrack_Xt3f2) it.next()).whjgU.isEmpty()) {
                            if (list2 == null || !list2.isEmpty()) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    if (!((PoseTrack_Xt3f2) it3.next()).whjgU.isEmpty()) {
                                    }
                                }
                            }
                        }
                    }
                }
                String nxY6Wnl = nxY6Wnl();
                return WAs82OgJ(new PoseTrack_YF7Lw(nxY6Wnl, KGq6Kc274(str3, nxY6Wnl), yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, list2));
            }
        }
        e5h7n = new e5H7n(this, zoQjxgQI);
        e5H7n e5h7n22 = e5h7n;
        Object obj22 = e5h7n22.QVd7WzeM;
        i = e5h7n22.yzolvGg;
        if (i != 0) {
        }
        List list22 = (List) K54fJgGL;
        list = yF7Lw.UgSSdblux;
        if (list != null) {
        }
        it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        String nxY6Wnl2 = nxY6Wnl();
        return WAs82OgJ(new PoseTrack_YF7Lw(nxY6Wnl2, KGq6Kc274(str3, nxY6Wnl2), yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, list22));
    }

    public final String nxY6Wnl() {
        String pCMOplmOO;
        Iterator it = PXGrCl.udFZ2CUi(1, new tSurZN(20)).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
                return null;
            }
            pCMOplmOO = lwH0w.pCMOplmOO(((Integer) it.next()).intValue(), "c");
            String rj2oTU = EffectDef_vg0.rj2oTU(pCMOplmOO);
            PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
            List list = guo9vfan.kYyJL6z;
            if (list == null || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it2.next()).f6rOkeW, pCMOplmOO)) {
                        break;
                    }
                }
            }
            if (!this.ADIKda.contains(pCMOplmOO) && !this.HFMOOd6dn.containsKey(rj2oTU)) {
                Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
                Map map = (Map) cIEeezFy.u7AVZt5.get(rj2oTU);
                String str = this.whjgU;
                List list2 = map != null ? (List) map.get(str) : null;
                if (list2 == null || list2.isEmpty()) {
                    Map map2 = (Map) cIEeezFy.nccOKIk2y.get(rj2oTU);
                    if (map2 == null || !map2.containsKey(str)) {
                        List<ziZyFV> list3 = guo9vfan.u7AVZt5;
                        if (list3 != null && list3.isEmpty()) {
                            break;
                        }
                        for (ziZyFV zizyfv : list3) {
                            if (!EffectDef_kpF3wsvz.efpUr(zizyfv.wZgCypW, pCMOplmOO) && !EffectDef_kpF3wsvz.efpUr(zizyfv.K9OlLG, pCMOplmOO)) {
                            }
                        }
                        break loop0;
                    }
                }
            }
        }
        return pCMOplmOO;
    }

    public final Model3D_eCfmV oi1me3gJ(Collection collection, String str) {
        Object obj;
        str.getClass();
        Iterator it = collection.iterator();
        loop0: while (it.hasNext()) {
            String str2 = (String) it.next();
            Float valueOf = Float.valueOf(1.0f);
            str2.getClass();
            Map f6rOkeW = Model3D_ICgZbCiN2.f6rOkeW(str);
            Iterator it2 = this.ul9uLJUM.ADIKda.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj).f6rOkeW, str2)) {
                    break;
                }
            }
            kwxop kwxopVar = (kwxop) obj;
            if (kwxopVar != null) {
                Map map = kwxopVar.l844Z;
                if (map.containsKey("emissiveTexture") && !map.containsKey("baseColorTexture")) {
                    if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB("glowAsColor") || FrFCZD.EdgpIq("glowAsColor", ':')) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (this.Wfzx5PyIL("mat:" + str2 + ":glowAsColor") < 0.5f) {
                        int i = 0;
                        while (true) {
                            if (i < 3) {
                                String AAWjF6fH = x81uH1X.AAWjF6fH("baseColorFactor.", "rgb".charAt(i));
                                if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(AAWjF6fH) || FrFCZD.EdgpIq(AAWjF6fH, ':')) {
                                    break loop0;
                                }
                                if (this.Wfzx5PyIL("mat:" + str2 + ":" + AAWjF6fH) >= 0.02f) {
                                    break;
                                }
                                i++;
                            } else {
                                for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye("glowAsColor", valueOf), new DataModel_yluye("baseColorFactor.r", valueOf), new DataModel_yluye("baseColorFactor.g", valueOf), new DataModel_yluye("baseColorFactor.Ads_b", valueOf))) {
                                    String str3 = (String) yluyeVar.ADIKda;
                                    float floatValue = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                    str3.getClass();
                                    if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(str3) || FrFCZD.EdgpIq(str3, ':')) {
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        return null;
                                    }
                                    this = this.JDp16(H6OWkXZ5h.rj2oTU("mat:", str2, ":", str3), floatValue);
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
            }
            for (Map.Entry entry : f6rOkeW.entrySet()) {
                String str4 = (String) entry.getKey();
                float floatValue2 = ((Number) entry.getValue()).floatValue();
                str4.getClass();
                if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB(str4) || FrFCZD.EdgpIq(str4, ':')) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                this = this.JDp16(H6OWkXZ5h.rj2oTU("mat:", str2, ":", str4), floatValue2);
            }
        }
        return this;
    }

    public final Z0ijdx5D qKXwb9(String str) {
        Object obj;
        Iterator it = this.ul9uLJUM.nccOKIk2y.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj).f6rOkeW, str)) {
                break;
            }
        }
        return (Z0ijdx5D) obj;
    }

    public final Model3D_eCfmV rDKpR1(String str, H2ruV h2ruV) {
        str.getClass();
        Model3D_eCfmV QsFrG = QsFrG(str);
        if (QsFrG.ul9uLJUM.rGxYDgGQl.containsKey(str)) {
            ArrayList arrayList = new ArrayList(3);
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                arrayList.add(EffectDef_ts0.WfEYtijf(str, "xyz".charAt(i2)));
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (!QsFrG.DeqBrqJkz((String) obj)) {
                    }
                }
            }
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6));
            Iterator it = oq9Xze3p.udFZ2CUi(arrayList).iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    return QsFrG;
                }
                int nextInt = vga4y9fVar.nextInt();
                QsFrG = QsFrG.JDp16((String) arrayList.get(nextInt), ((Number) w1oFEcp8.get(nextInt)).floatValue());
            }
        }
        return this;
    }

    public final String rhcemTaC(String str) {
        str.getClass();
        String str2 = (String) Lpyiv.f6rOkeW.get((int) Wfzx5PyIL(EffectDef_a21.QsFrG(str, "shader")));
        if (EffectDef_kpF3wsvz.efpUr(str2, "standard")) {
            return EffectDef_a21.QsFrG(str, "roughnessFactor");
        }
        if (EffectDef_kpF3wsvz.efpUr(str2, "toon")) {
            return EffectDef_a21.QsFrG(str, "toonSpecular");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Model3D_eCfmV rinpGNjq6(String str) {
        String str2;
        String str3;
        long j;
        float f;
        float f2;
        boolean Ads_z;
        float f3;
        float ADIKda;
        boolean z2;
        String str4;
        z55NQeg z55nqeg;
        String str5 = this.whjgU;
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        str.getClass();
        if (!EffectDef_gFtJR2g0.M2b6zB(str) || guo9vfan.LjzdkTaiR.containsKey(str) || guo9vfan.LjzdkTaiR.size() >= 4096 || !EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
            return this;
        }
        String efpUr = EffectDef_gFtJR2g0.efpUr(str);
        float f4 = (128 & 32) != 0 ? TimelineKeyframeEngine.ezDzCv6 : -2.0f;
        float f5 = (128 & 64) != 0 ? 1.0f : 2.0f;
        boolean z3 = (128 & Token.CATCH) == 0;
        Map map = (Map) this.f6rOkeW.nccOKIk2y.get(efpUr);
        boolean Ads_z4 = (map == null || (z55nqeg = (z55NQeg) map.get(str5)) == null || !z55nqeg.ezDzCv6()) ? false : true;
        PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, H6OWkXZ5h.u7AVZt5(str, Float.valueOf(TimelineKeyframeEngine.ezDzCv6), guo9vfan.LjzdkTaiR), null, null, null, null, 130023423);
        Map map2 = this.l844Z;
        List list = Model3D_mH4x0fxI.f6rOkeW;
        UI_un0 wDcZsq = wDcZsq();
        long j2 = this.yzolvGg;
        Timeline_DK9QFO dk9qfo = this.K9OlLG;
        str5.getClass();
        if (dk9qfo != null) {
            str4 = efpUr;
            boolean z5 = z3;
            Float l844Z = dk9qfo.l844Z(wDcZsq, str5, str4, j2, new li92Nyw(wDcZsq, str5, str4, z5, TimelineKeyframeEngine.ezDzCv6, f4, f5));
            if (l844Z != null) {
                ADIKda = l844Z.floatValue();
                f = f4;
                f2 = f5;
                z2 = z5;
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f, f2);
                if (z2) {
                    j8bBm6Bc = (int) j8bBm6Bc;
                }
                Map u7AVZt5 = H6OWkXZ5h.u7AVZt5(str4, Float.valueOf(j8bBm6Bc), map2);
                Set set = this.UgSSdblux;
                if (Ads_z4) {
                    set = MediaCodec_L8WylxF6.QVd7WzeM(set, str4);
                }
                return YjE2wtb2(this, 0L, f6rOkeW, u7AVZt5, set, null, null, null, null, null, false, 131015);
            }
            wDcZsq = wDcZsq;
            str2 = str5;
            str3 = str4;
            f2 = f5;
            Ads_z = z5;
            f = f4;
            j = j2;
            f3 = 0.0f;
        } else {
            str2 = str5;
            str3 = efpUr;
            j = j2;
            f = f4;
            f2 = f5;
            Ads_z = z3;
            f3 = 0.0f;
        }
        ADIKda = Timeline_t78RT.ADIKda(wDcZsq, str2, str3, Ads_z, f3, f, f2, j);
        z2 = Ads_z;
        str4 = str3;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f, f2);
        if (z2) {
        }
        Map u7AVZt52 = H6OWkXZ5h.u7AVZt5(str4, Float.valueOf(j8bBm6Bc2), map2);
        Set set2 = this.UgSSdblux;
        if (Ads_z4) {
        }
        return YjE2wtb2(this, 0L, f6rOkeW, u7AVZt52, set2, null, null, null, null, null, false, 131015);
    }

    public final Model3D_eCfmV s58UT5AXy(boolean Ads_z) {
        return this.LyrUgTu == Ads_z ? this : YjE2wtb2(this, 0L, null, null, null, null, null, null, null, null, Ads_z, 122879);
    }

    public final byduVZTB tGbU5au(String str) {
        str.getClass();
        return (byduVZTB) P70L5.EdgpIq(str, this.qLct9R1Ik.ezDzCv6);
    }

    public final lfMxK tbvUv() {
        Object obj;
        Object obj2;
        Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
        GLRender_lv1 lv1Var = new GLRender_lv1(this.wZgCypW, this);
        PoseTrack_gUo9vfan wG8XtF = EffectDef_kg2B870dM.wG8XtF(this.ul9uLJUM, this.whjgU, this.yzolvGg, lv1Var, this.K9OlLG);
        List list = Model3D_mH4x0fxI.f6rOkeW;
        PoseTrack_gUo9vfan ADIKda = Model3D_mH4x0fxI.ADIKda(wG8XtF, this.l844Z);
        DataModel_V5wTnZ v5wTnZ = tayS9qDq.f6rOkeW;
        lfMxK lfmxk = new lfMxK(ADIKda, false, 30);
        Iterator it = cIEeezFy.f6rOkeW.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            String str = ((wrznDVW) obj2).f6rOkeW;
            vIMA6 vima6 = ADIKda.v1apS;
            if (EffectDef_kpF3wsvz.efpUr(str, vima6 != null ? vima6.pCMOplmOO : null)) {
                break;
            }
        }
        long j = this.yzolvGg;
        PoseTrack_IBowIUW iBowIUW = new PoseTrack_IBowIUW(lv1Var, 2, obj);
        tayS9qDq.f6rOkeW.getValue();
        return tayS9qDq.whjgU.whjgU(lfmxk, (wrznDVW) obj2, j, iBowIUW);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Edit3DSession(original=");
        sb.append(this.f6rOkeW);
        sb.append(", layerId=");
        sb.append(this.whjgU);
        sb.append(", timeMs=");
        sb.append(this.ezDzCv6);
        sb.append(", asset=");
        sb.append(this.ul9uLJUM);
        sb.append(", values=");
        sb.append(this.l844Z);
        sb.append(", expressionChannels=");
        sb.append(this.UgSSdblux);
        sb.append(", changedTracks=");
        sb.append(this.HFMOOd6dn);
        sb.append(", removedBoneKeys=");
        sb.append(this.pCMOplmOO);
        sb.append(", removedControlIds=");
        sb.append(this.ADIKda);
        sb.append(", removedHandleIds=");
        sb.append(this.AAWjF6fH);
        sb.append(", removedSpringIds=");
        sb.append(this.QVd7WzeM);
        sb.append(", sceneFrame=");
        sb.append(this.ETXmI);
        x81uH1X.rGxYDgGQl(sb, ", openingTimeMs=", this.yzolvGg, ", autoKey=");
        sb.append(this.LyrUgTu);
        sb.append(", openingSource=");
        sb.append(this.wZgCypW);
        sb.append(", expressionRuntime=");
        sb.append(this.K9OlLG);
        sb.append(", sessionId=");
        sb.append(this.VqSO4Lt);
        sb.append(")");
        return sb.toString();
    }

    public final H2ruV u7AVZt5(String str) {
        str.getClass();
        H2ruV h2ruV = (H2ruV) this.ul9uLJUM.rGxYDgGQl.get(str);
        if (h2ruV == null) {
            h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        }
        String WfEYtijf = EffectDef_ts0.WfEYtijf(str, 'x');
        Map map = this.l844Z;
        Float f = (Float) map.get(WfEYtijf);
        float floatValue = f != null ? f.floatValue() : h2ruV.f6rOkeW;
        Float f2 = (Float) map.get(EffectDef_ts0.WfEYtijf(str, 'y'));
        float floatValue2 = f2 != null ? f2.floatValue() : h2ruV.whjgU;
        Float f3 = (Float) map.get(EffectDef_ts0.WfEYtijf(str, 'Ads_z'));
        return new H2ruV(floatValue, floatValue2, f3 != null ? f3.floatValue() : h2ruV.ezDzCv6);
    }

    public final String udFZ2CUi() {
        return this.VqSO4Lt;
    }

    public final Model3D_eCfmV ul9uLJUM(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) it.next();
            if (this.ul9uLJUM.kYyJL6z.size() < 64) {
                String nxY6Wnl = this.nxY6Wnl();
                this = this.WAs82OgJ(PoseTrack_YF7Lw.f6rOkeW(yF7Lw, nxY6Wnl, this.KGq6Kc274(yF7Lw.whjgU, nxY6Wnl), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_p54LN8d.j8bBm6Bc(yF7Lw.l844Z, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM), null, 44));
            }
        }
        return this;
    }

    public final DataModel_yluye v1apS(String str, float f) {
        str.getClass();
        for (PoseTrack_YF7Lw yF7Lw : this.ul9uLJUM.kYyJL6z) {
            if (EffectDef_kpF3wsvz.efpUr(yF7Lw.f6rOkeW, str)) {
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Math.abs(f) <= Float.MAX_VALUE ? f : 0.0f, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM);
                ArrayList vm8bbaTX = vughN.vm8bbaTX(RB9Whqf().values());
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(vm8bbaTX, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                int size = vm8bbaTX.size();
                int i = 0;
                while (i < size) {
                    Object obj = vm8bbaTX.get(i);
                    i++;
                    linkedHashMap.put((String) ((DataModel_yluye) obj).ADIKda, Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                }
                return new DataModel_yluye(YjE2wtb2(this, 0L, null, P70L5.rinpGNjq6(P70L5.QsFrG(this.l844Z, linkedHashMap), new DataModel_yluye(EffectDef_vg0.rj2oTU(str), Float.valueOf(j8bBm6Bc))), null, null, null, null, null, null, false, 131055), new a6JIQ8tgD(str, j8bBm6Bc, this));
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01fe, code lost:
    
        r13 = UI_r6.f6rOkeW;
        r5 = defpackage.Model3D_mH4x0fxI.f6rOkeW;
        r4.put(r13, java.lang.Float.valueOf(defpackage.Model3D_mH4x0fxI.pCMOplmOO(r5, r0.whjgU, r7, r0.yzolvGg, r0.K9OlLG)));
        r5 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Model3D_eCfmV vMWSEP5G(Collection collection) {
        kwxop kwxopVar;
        Model3D_eCfmV ecfmv = this;
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(collection);
        Timeline_CIEeezFy cIEeezFy = ecfmv.f6rOkeW;
        for (wrznDVW wrzndvw : cIEeezFy.f6rOkeW) {
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, ecfmv.whjgU)) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                bR5hKZl9.getClass();
                PoseTrack_gUo9vfan guo9vfan2 = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                GLRender_qv0 qv0Var = new GLRender_qv0(cIEeezFy);
                List list = ecfmv.qLct9R1Ik.whjgU;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    byduVZTB byduvztb = (byduVZTB) obj;
                    if (byduvztb.ul9uLJUM && veVFw0SX.contains(byduvztb.whjgU) && ecfmv.DeqBrqJkz(byduvztb.f6rOkeW)) {
                        arrayList.add(obj);
                    }
                }
                List list2 = guo9vfan2.ADIKda;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (Object obj2 : list2) {
                    linkedHashMap.put(((kwxop) obj2).f6rOkeW, obj2);
                }
                List<kwxop> list3 = guo9vfan.ADIKda;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                for (kwxop kwxopVar2 : list3) {
                    if (veVFw0SX.contains(kwxopVar2.f6rOkeW) && (kwxopVar = (kwxop) linkedHashMap.get(kwxopVar2.f6rOkeW)) != null) {
                        kwxopVar2 = kwxopVar;
                    }
                    arrayList2.add(kwxopVar2);
                }
                BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
                Map map = guo9vfan.AAWjF6fH;
                if (bNCXrIt != null || guo9vfan.v1apS != null) {
                    Set<String> set = veVFw0SX;
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(set, 10));
                    for (String str : set) {
                        arrayList3.add((guo9vfan.rj2oTU != null ? "text" : "shape") + "-" + str + "-image");
                    }
                    Set veVFw0SX2 = BVWVeKmIb.veVFw0SX(arrayList3);
                    Map nRQYckxJL = P70L5.nRQYckxJL(map, veVFw0SX2);
                    Map map2 = guo9vfan2.AAWjF6fH;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (veVFw0SX2.contains((String) entry.getKey())) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    map = P70L5.QsFrG(nRQYckxJL, linkedHashMap2);
                }
                PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList2, map, null, null, null, null, null, null, null, null, null, null, null, null, 134216959);
                Map map3 = ecfmv.HFMOOd6dn;
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    arrayList4.add(((byduVZTB) obj3).f6rOkeW);
                }
                Map nRQYckxJL2 = P70L5.nRQYckxJL(map3, BVWVeKmIb.veVFw0SX(arrayList4));
                Map map4 = ecfmv.l844Z;
                int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
                if (ABtCvv2 < 16) {
                    ABtCvv2 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv2);
                int size2 = arrayList.size();
                while (i < size2) {
                    int i3 = i + 1;
                    byduVZTB byduvztb2 = (byduVZTB) arrayList.get(i);
                    List list4 = Model3D_mH4x0fxI.f6rOkeW;
                    for (byduVZTB byduvztb3 : Model3D_mH4x0fxI.l844Z(guo9vfan2)) {
                        if (EffectDef_kpF3wsvz.efpUr(byduvztb3.f6rOkeW, byduvztb2.f6rOkeW)) {
                            break;
                        }
                    }
                    MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                    return null;
                }
                return YjE2wtb2(ecfmv, 0L, f6rOkeW, P70L5.QsFrG(map4, linkedHashMap3), null, nRQYckxJL2, null, null, null, null, false, 130983);
            }
            ecfmv = this;
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    public final a9JyKR vm8bbaTX() {
        gUgBW1mY gugbw1my = XV9Gj7ty.f6rOkeW;
        PoseTrack_gUo9vfan ICM9sxe = ICM9sxe();
        ICM9sxe.getClass();
        vIMA6 vima6 = ICM9sxe.v1apS;
        int i = 14;
        int i2 = 0;
        String str = null;
        if (vima6 != null) {
            qkDvyY qkdvyy = vima6.wZgCypW;
            if (!EffectDef_kpF3wsvz.efpUr(qkdvyy != null ? qkdvyy.whjgU : null, "relief")) {
                vima6 = null;
            }
            if (vima6 != null) {
                vIMA6 ezDzCv6 = vima6.ezDzCv6();
                gUgBW1mY gugbw1my2 = XV9Gj7ty.f6rOkeW;
                gugbw1my2.DeqBrqJkz();
                try {
                    Set entrySet = XV9Gj7ty.whjgU.entrySet();
                    entrySet.getClass();
                    Object obj = null;
                    for (Object obj2 : entrySet) {
                        if (EffectDef_kpF3wsvz.efpUr(((S73FsUb4e) ((Map.Entry) obj2).getKey()).f6rOkeW, ezDzCv6)) {
                            obj = obj2;
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    a9JyKR a9jykr = entry != null ? (a9JyKR) entry.getValue() : null;
                    gugbw1my2.A05T2PMh();
                    return a9jykr == null ? new a9JyKR(BkXrj8.AAWjF6fH, i2, str, i) : a9jykr;
                } catch (Throwable th) {
                    gugbw1my2.A05T2PMh();
                    throw th;
                }
            }
        }
        return new a9JyKR(BkXrj8.ADIKda, i2, str, i);
    }

    public final PoseTrack_gUo9vfan vnhhF08tq() {
        return this.ul9uLJUM;
    }

    public final Model3D_eCfmV vw9q9qHLp(WTz79Z wTz79Z) {
        Object obj;
        Object qTFpCLH;
        float f = wTz79Z.ul9uLJUM;
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        Iterator it = guo9vfan.efpUr.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((WTz79Z) obj).f6rOkeW, wTz79Z.f6rOkeW)) {
                break;
            }
        }
        WTz79Z wTz79Z2 = (WTz79Z) obj;
        if (wTz79Z2 != null) {
            try {
                String str = wTz79Z.whjgU;
                H2ruV nccOKIk2y = nccOKIk2y(wTz79Z.ezDzCv6);
                H2ruV h2ruV = wTz79Z.l844Z;
                qTFpCLH = WTz79Z.f6rOkeW(wTz79Z2, str, nccOKIk2y, Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, 0.01f, 20000.0f) : wTz79Z2.ul9uLJUM, h2ruV != null ? nccOKIk2y(h2ruV) : null, 1);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            WTz79Z wTz79Z3 = (WTz79Z) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            if (wTz79Z3 != null && !wTz79Z3.equals(wTz79Z2)) {
                List<WTz79Z> list = guo9vfan.efpUr;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (WTz79Z wTz79Z4 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(wTz79Z4.f6rOkeW, wTz79Z2.f6rOkeW)) {
                        wTz79Z4 = wTz79Z3;
                    }
                    arrayList.add(wTz79Z4);
                }
                return YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, 67108863), null, null, null, null, null, null, null, false, 131063);
            }
            return this;
        }
        return this;
    }

    public final UI_un0 wDcZsq() {
        return new UI_un0(this.wZgCypW, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        r8 = new defpackage.DataModel_QTFpCLH(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_yluye whjgU(float f, H2ruV h2ruV, H2ruV h2ruV2, String str) {
        String pCMOplmOO;
        str.getClass();
        PoseTrack_gUo9vfan guo9vfan = this.ul9uLJUM;
        if (guo9vfan.efpUr.size() >= 32 || Math.abs(f) > Float.MAX_VALUE) {
            return new DataModel_yluye(this, "");
        }
        List list = guo9vfan.efpUr;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((WTz79Z) it.next()).f6rOkeW);
        }
        Iterator it2 = PXGrCl.udFZ2CUi(1, new tSurZN(22)).iterator();
        do {
            if (!it2.hasNext()) {
                MLInfer_w0AmcI.rGxYDgGQl("Sequence contains Ads_no element matching the predicate.");
                return null;
            }
            pCMOplmOO = lwH0w.pCMOplmOO(((Integer) it2.next()).intValue(), "c");
        } while (hashSet.contains(pCMOplmOO));
        Object qTFpCLH = new WTz79Z(pCMOplmOO, str, nccOKIk2y(h2ruV), EffectDef_p54LN8d.j8bBm6Bc(f, 0.01f, 20000.0f), h2ruV2 != null ? nccOKIk2y(h2ruV2) : null);
        WTz79Z wTz79Z = (WTz79Z) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        return wTz79Z == null ? new DataModel_yluye(this, "") : new DataModel_yluye(YjE2wtb2(this, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, BVWVeKmIb.Iae6nVod2(guo9vfan.efpUr, wTz79Z), 67108863), null, null, null, null, null, null, null, false, 131063), pCMOplmOO);
    }

    public final Model3D_eCfmV xBmcM(byduVZTB byduvztb, float f) {
        Object obj;
        List DVehOvVpO = DVehOvVpO(byduvztb.f6rOkeW);
        String str = byduvztb.f6rOkeW;
        long M2b6zB = M2b6zB(str);
        Iterator it = DVehOvVpO.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AXn6vn2N) obj).AAWjF6fH == M2b6zB) {
                break;
            }
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
        AXn6vn2N aXn6vn2N2 = aXn6vn2N == null ? new AXn6vn2N(null, M2b6zB, f, null, null, null, 0, null, null, null, null, 2041) : AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, f, null, null, null, 0, null, null, null, null, 2043);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : DVehOvVpO) {
            if (((AXn6vn2N) obj2).AAWjF6fH != M2b6zB) {
                arrayList.add(obj2);
            }
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.Iae6nVod2(arrayList, aXn6vn2N2), new Z7Ehm3(24));
        if (byduvztb.pCMOplmOO) {
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
            Iterator it2 = pKfbhz1.iterator();
            while (it2.hasNext()) {
                arrayList2.add(AXn6vn2N.f6rOkeW((AXn6vn2N) it2.next(), null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.HOLD, null, null, 0, null, null, null, null, 2039));
            }
            pKfbhz1 = arrayList2;
        }
        return YjE2wtb2(this, 0L, null, H6OWkXZ5h.u7AVZt5(str, Float.valueOf(f), this.l844Z), null, P70L5.rinpGNjq6(this.HFMOOd6dn, new DataModel_yluye(str, pKfbhz1)), null, null, null, null, false, 130991);
    }
}
