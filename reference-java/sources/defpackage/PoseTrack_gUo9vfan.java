package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_gUo9vfan {
    public final Map AAWjF6fH;
    public final List ADIKda;
    public final AT7YH2do ETXmI;
    public final float HFMOOd6dn;
    public final ieDEI K9OlLG;
    public final Map LjzdkTaiR;
    public final PoseTrack_p9iBoa4Xc LyrUgTu;
    public final String O6GpiiET;
    public final String QVd7WzeM;
    public final float UgSSdblux;
    public final List VqSO4Lt;
    public final List efpUr;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final List kYyJL6z;
    public final H2ruV l844Z;
    public final List nccOKIk2y;
    public final float pCMOplmOO;
    public final HsZSY qLct9R1Ik;
    public final Map rGxYDgGQl;
    public final BNCXrIt rj2oTU;
    public final List u7AVZt5;
    public final x2H0KUDb1 ul9uLJUM;
    public final vIMA6 v1apS;
    public final boolean wZgCypW;
    public final String whjgU;
    public final int yzolvGg;

    public PoseTrack_gUo9vfan(String str, String str2, String str3, x2H0KUDb1 x2h0kudb1, H2ruV h2ruV, float f, float f2, float f3, List list, Map map, String str4, AT7YH2do aT7YH2do, int i, PoseTrack_p9iBoa4Xc p9iboa4xc, boolean Ads_z, ieDEI iedei, List list2, HsZSY hsZSY, BNCXrIt bNCXrIt, Map map2, String str5, vIMA6 vima6, Map map3, List list3, List list4, List list5, List list6) {
        Throwable th;
        x2h0kudb1.getClass();
        h2ruV.getClass();
        list.getClass();
        map.getClass();
        str4.getClass();
        p9iboa4xc.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = x2h0kudb1;
        this.l844Z = h2ruV;
        this.UgSSdblux = f;
        this.HFMOOd6dn = f2;
        this.pCMOplmOO = f3;
        this.ADIKda = list;
        this.AAWjF6fH = map;
        this.QVd7WzeM = str4;
        this.ETXmI = aT7YH2do;
        this.yzolvGg = i;
        this.LyrUgTu = p9iboa4xc;
        this.wZgCypW = Ads_z;
        this.K9OlLG = iedei;
        this.VqSO4Lt = list2;
        this.qLct9R1Ik = hsZSY;
        this.rj2oTU = bNCXrIt;
        this.rGxYDgGQl = map2;
        this.O6GpiiET = str5;
        this.v1apS = vima6;
        this.LjzdkTaiR = map3;
        this.kYyJL6z = list3;
        this.u7AVZt5 = list4;
        this.nccOKIk2y = list5;
        this.efpUr = list6;
        if (i == 1) {
            th = null;
            if (oq9Xze3p.w1oFEcp8("glb", "obj", "text", "shape").contains(str3)) {
                int i2 = 0;
                if (str3.equals("text") != (bNCXrIt != null)) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
                if (str3.equals("shape") != (vima6 != null)) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
                if (FrFCZD.M2b6zB(str) || FrFCZD.M2b6zB(str2)) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
                if (Math.abs(f) > Float.MAX_VALUE || f <= TimelineKeyframeEngine.ezDzCv6) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
                if (Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE || f2 < TimelineKeyframeEngine.ezDzCv6 || f3 < TimelineKeyframeEngine.ezDzCv6) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
                int size = list.size();
                if (1 <= size && size < 65) {
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((kwxop) it.next()).f6rOkeW);
                    }
                    if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)).size() == this.ADIKda.size()) {
                        if (this.AAWjF6fH.size() > 256) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            throw null;
                        }
                        if (this.VqSO4Lt.size() <= 256) {
                            List list7 = this.VqSO4Lt;
                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                            Iterator it2 = list7.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(Integer.valueOf(((R7ZJN) it2.next()).f6rOkeW));
                            }
                            if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2)).size() == this.VqSO4Lt.size()) {
                                if (this.rGxYDgGQl.size() <= 1024) {
                                    Set<String> keySet = this.rGxYDgGQl.keySet();
                                    if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                                        loop10: for (String str6 : keySet) {
                                            str6.getClass();
                                            if (str6.length() <= 0) {
                                                break;
                                            }
                                            for (int i3 = 0; i3 < str6.length(); i3++) {
                                                if (!Character.isDigit(str6.charAt(i3))) {
                                                    break loop10;
                                                }
                                            }
                                        }
                                    }
                                    Collection<H2ruV> values = this.rGxYDgGQl.values();
                                    if (!(values instanceof Collection) || !values.isEmpty()) {
                                        for (H2ruV h2ruV2 : values) {
                                            if (Math.abs(h2ruV2.f6rOkeW) <= Float.MAX_VALUE && Math.abs(h2ruV2.whjgU) <= Float.MAX_VALUE && Math.abs(h2ruV2.ezDzCv6) <= Float.MAX_VALUE) {
                                            }
                                        }
                                    }
                                    if (this.LjzdkTaiR.size() <= 4096) {
                                        Set keySet2 = this.LjzdkTaiR.keySet();
                                        if (!(keySet2 instanceof Collection) || !keySet2.isEmpty()) {
                                            Iterator it3 = keySet2.iterator();
                                            while (it3.hasNext()) {
                                                if (!EffectDef_gFtJR2g0.M2b6zB((String) it3.next())) {
                                                    break;
                                                }
                                            }
                                        }
                                        Collection values2 = this.LjzdkTaiR.values();
                                        if (!(values2 instanceof Collection) || !values2.isEmpty()) {
                                            Iterator it4 = values2.iterator();
                                            while (it4.hasNext()) {
                                                float floatValue = ((Number) it4.next()).floatValue();
                                                if (Math.abs(floatValue) <= Float.MAX_VALUE && -2.0f <= floatValue && floatValue <= 2.0f) {
                                                }
                                            }
                                        }
                                        if (this.kYyJL6z.size() <= 64) {
                                            List list8 = this.kYyJL6z;
                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                                            Iterator it5 = list8.iterator();
                                            while (it5.hasNext()) {
                                                arrayList3.add(((PoseTrack_YF7Lw) it5.next()).f6rOkeW);
                                            }
                                            if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)).size() == this.kYyJL6z.size()) {
                                                if (this.u7AVZt5.size() <= 32) {
                                                    List list9 = this.u7AVZt5;
                                                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list9, 10));
                                                    Iterator it6 = list9.iterator();
                                                    while (it6.hasNext()) {
                                                        arrayList4.add(((ziZyFV) it6.next()).f6rOkeW);
                                                    }
                                                    if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)).size() == this.u7AVZt5.size()) {
                                                        if (this.nccOKIk2y.size() <= 32) {
                                                            List list10 = this.nccOKIk2y;
                                                            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list10, 10));
                                                            Iterator it7 = list10.iterator();
                                                            while (it7.hasNext()) {
                                                                arrayList5.add(((Z0ijdx5D) it7.next()).f6rOkeW);
                                                            }
                                                            if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList5)).size() == this.nccOKIk2y.size()) {
                                                                Iterator it8 = this.nccOKIk2y.iterator();
                                                                while (it8.hasNext()) {
                                                                    i2 += ((Z0ijdx5D) it8.next()).ezDzCv6.size();
                                                                }
                                                                if (i2 <= 512) {
                                                                    if (this.efpUr.size() <= 32) {
                                                                        List list11 = this.efpUr;
                                                                        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list11, 10));
                                                                        Iterator it9 = list11.iterator();
                                                                        while (it9.hasNext()) {
                                                                            arrayList6.add(((WTz79Z) it9.next()).f6rOkeW);
                                                                        }
                                                                        if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList6)).size() == this.efpUr.size()) {
                                                                            EffectDef_Vc02bE4.VIhQS3(this.QVd7WzeM);
                                                                            return;
                                                                        }
                                                                    }
                                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                    throw null;
                                                                }
                                                            }
                                                        }
                                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                        throw null;
                                                    }
                                                }
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                throw null;
                                            }
                                        }
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        throw null;
                                    }
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    throw null;
                                }
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                throw null;
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        throw null;
                    }
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
        } else {
            th = null;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw th;
    }

    public static PoseTrack_gUo9vfan f6rOkeW(PoseTrack_gUo9vfan guo9vfan, x2H0KUDb1 x2h0kudb1, float f, float f2, List list, Map map, AT7YH2do aT7YH2do, List list2, HsZSY hsZSY, BNCXrIt bNCXrIt, Map map2, String str, vIMA6 vima6, Map map3, List list3, List list4, List list5, List list6, int i) {
        ieDEI iedei;
        List list7;
        String str2 = guo9vfan.f6rOkeW;
        String str3 = guo9vfan.whjgU;
        String str4 = guo9vfan.ezDzCv6;
        x2H0KUDb1 x2h0kudb12 = (i & 8) != 0 ? guo9vfan.ul9uLJUM : x2h0kudb1;
        H2ruV h2ruV = guo9vfan.l844Z;
        x2H0KUDb1 x2h0kudb13 = x2h0kudb12;
        float f3 = guo9vfan.UgSSdblux;
        float f4 = (i & 64) != 0 ? guo9vfan.HFMOOd6dn : f;
        float f5 = (i & Token.CATCH) != 0 ? guo9vfan.pCMOplmOO : f2;
        List list8 = (i & 256) != 0 ? guo9vfan.ADIKda : list;
        Map map4 = (i & 512) != 0 ? guo9vfan.AAWjF6fH : map;
        String str5 = guo9vfan.QVd7WzeM;
        AT7YH2do aT7YH2do2 = (i & 2048) != 0 ? guo9vfan.ETXmI : aT7YH2do;
        int i2 = guo9vfan.yzolvGg;
        float f6 = f4;
        float UI_f7 = f5;
        List list9 = list8;
        Map map5 = map4;
        AT7YH2do aT7YH2do3 = aT7YH2do2;
        PoseTrack_p9iBoa4Xc p9iboa4xc = guo9vfan.LyrUgTu;
        boolean Ads_z = guo9vfan.wZgCypW;
        ieDEI iedei2 = guo9vfan.K9OlLG;
        if ((i & Parser.ARGC_LIMIT) != 0) {
            iedei = iedei2;
            list7 = guo9vfan.VqSO4Lt;
        } else {
            iedei = iedei2;
            list7 = list2;
        }
        HsZSY hsZSY2 = (i & 131072) != 0 ? guo9vfan.qLct9R1Ik : hsZSY;
        BNCXrIt bNCXrIt2 = (i & 262144) != 0 ? guo9vfan.rj2oTU : bNCXrIt;
        Map map6 = (i & 524288) != 0 ? guo9vfan.rGxYDgGQl : map2;
        String str6 = (i & 1048576) != 0 ? guo9vfan.O6GpiiET : str;
        vIMA6 vima62 = (i & 2097152) != 0 ? guo9vfan.v1apS : vima6;
        Map map7 = (i & 4194304) != 0 ? guo9vfan.LjzdkTaiR : map3;
        List list10 = (i & 8388608) != 0 ? guo9vfan.kYyJL6z : list3;
        List list11 = (i & 16777216) != 0 ? guo9vfan.u7AVZt5 : list4;
        List list12 = (i & 33554432) != 0 ? guo9vfan.nccOKIk2y : list5;
        List list13 = (i & 67108864) != 0 ? guo9vfan.efpUr : list6;
        guo9vfan.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        x2h0kudb13.getClass();
        h2ruV.getClass();
        list9.getClass();
        map5.getClass();
        str5.getClass();
        aT7YH2do3.getClass();
        p9iboa4xc.getClass();
        list7.getClass();
        hsZSY2.getClass();
        map6.getClass();
        map7.getClass();
        list10.getClass();
        list11.getClass();
        list12.getClass();
        list13.getClass();
        return new PoseTrack_gUo9vfan(str2, str3, str4, x2h0kudb13, h2ruV, f3, f6, UI_f7, list9, map5, str5, aT7YH2do3, i2, p9iboa4xc, Ads_z, iedei, list7, hsZSY2, bNCXrIt2, map6, str6, vima62, map7, list10, list11, list12, list13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_gUo9vfan)) {
            return false;
        }
        PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, guo9vfan.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, guo9vfan.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, guo9vfan.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, guo9vfan.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, guo9vfan.l844Z) && Float.compare(this.UgSSdblux, guo9vfan.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, guo9vfan.HFMOOd6dn) == 0 && Float.compare(this.pCMOplmOO, guo9vfan.pCMOplmOO) == 0 && EffectDef_kpF3wsvz.efpUr(this.ADIKda, guo9vfan.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, guo9vfan.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, guo9vfan.QVd7WzeM) && EffectDef_kpF3wsvz.efpUr(this.ETXmI, guo9vfan.ETXmI) && this.yzolvGg == guo9vfan.yzolvGg && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, guo9vfan.LyrUgTu) && this.wZgCypW == guo9vfan.wZgCypW && EffectDef_kpF3wsvz.efpUr(this.K9OlLG, guo9vfan.K9OlLG) && EffectDef_kpF3wsvz.efpUr(this.VqSO4Lt, guo9vfan.VqSO4Lt) && EffectDef_kpF3wsvz.efpUr(this.qLct9R1Ik, guo9vfan.qLct9R1Ik) && EffectDef_kpF3wsvz.efpUr(this.rj2oTU, guo9vfan.rj2oTU) && EffectDef_kpF3wsvz.efpUr(this.rGxYDgGQl, guo9vfan.rGxYDgGQl) && EffectDef_kpF3wsvz.efpUr(this.O6GpiiET, guo9vfan.O6GpiiET) && EffectDef_kpF3wsvz.efpUr(this.v1apS, guo9vfan.v1apS) && EffectDef_kpF3wsvz.efpUr(this.LjzdkTaiR, guo9vfan.LjzdkTaiR) && EffectDef_kpF3wsvz.efpUr(this.kYyJL6z, guo9vfan.kYyJL6z) && EffectDef_kpF3wsvz.efpUr(this.u7AVZt5, guo9vfan.u7AVZt5) && EffectDef_kpF3wsvz.efpUr(this.nccOKIk2y, guo9vfan.nccOKIk2y) && EffectDef_kpF3wsvz.efpUr(this.efpUr, guo9vfan.efpUr);
    }

    public final BNCXrIt ezDzCv6() {
        return this.rj2oTU;
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg((this.LyrUgTu.hashCode() + lwH0w.ezDzCv6(this.yzolvGg, (this.ETXmI.hashCode() + cJndfciT.ETXmI(cJndfciT.LyrUgTu(this.AAWjF6fH, x81uH1X.l844Z(lwH0w.whjgU(this.pCMOplmOO, lwH0w.whjgU(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.l844Z(this.l844Z, (this.ul9uLJUM.hashCode() + cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6)) * 31, 31), 31), 31), 31), this.ADIKda, 31), 31), 31, this.QVd7WzeM)) * 31, 31)) * 31, 31, this.wZgCypW);
        ieDEI iedei = this.K9OlLG;
        int hashCode = (this.qLct9R1Ik.hashCode() + x81uH1X.l844Z((yzolvGg + (iedei == null ? 0 : iedei.hashCode())) * 31, this.VqSO4Lt, 31)) * 31;
        BNCXrIt bNCXrIt = this.rj2oTU;
        int LyrUgTu = cJndfciT.LyrUgTu(this.rGxYDgGQl, (hashCode + (bNCXrIt == null ? 0 : bNCXrIt.hashCode())) * 31, 31);
        String str = this.O6GpiiET;
        int hashCode2 = (LyrUgTu + (str == null ? 0 : str.hashCode())) * 31;
        vIMA6 vima6 = this.v1apS;
        return this.efpUr.hashCode() + x81uH1X.l844Z(x81uH1X.l844Z(x81uH1X.l844Z(cJndfciT.LyrUgTu(this.LjzdkTaiR, (hashCode2 + (vima6 != null ? vima6.hashCode() : 0)) * 31, 31), this.kYyJL6z, 31), this.u7AVZt5, 31), this.nccOKIk2y, 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelAsset(assetId=", this.f6rOkeW, ", assetPath=", this.whjgU, ", format=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", bounds=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", sourceCenter=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", importScale=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", width=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.HFMOOd6dn, ", height=", this.pCMOplmOO, ", materials=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", dependencies=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", sourceName=");
        kYyJL6z.append(this.QVd7WzeM);
        kYyJL6z.append(", lighting=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(", schemaVersion=");
        kYyJL6z.append(this.yzolvGg);
        kYyJL6z.append(", pose=");
        kYyJL6z.append(this.LyrUgTu);
        kYyJL6z.append(", needsPoseBake=");
        kYyJL6z.append(this.wZgCypW);
        kYyJL6z.append(", info=");
        kYyJL6z.append(this.K9OlLG);
        kYyJL6z.append(", clips=");
        kYyJL6z.append(this.VqSO4Lt);
        kYyJL6z.append(", animation=");
        kYyJL6z.append(this.qLct9R1Ik);
        kYyJL6z.append(", text=");
        kYyJL6z.append(this.rj2oTU);
        kYyJL6z.append(", bonePose=");
        kYyJL6z.append(this.rGxYDgGQl);
        kYyJL6z.append(", customRig=");
        kYyJL6z.append(this.O6GpiiET);
        kYyJL6z.append(", shape=");
        kYyJL6z.append(this.v1apS);
        kYyJL6z.append(", morphWeights=");
        kYyJL6z.append(this.LjzdkTaiR);
        kYyJL6z.append(", poseControls=");
        kYyJL6z.append(this.kYyJL6z);
        kYyJL6z.append(", handles=");
        kYyJL6z.append(this.u7AVZt5);
        kYyJL6z.append(", springs=");
        kYyJL6z.append(this.nccOKIk2y);
        kYyJL6z.append(", springColliders=");
        return cJndfciT.rj2oTU(kYyJL6z, this.efpUr, ")");
    }

    public final float whjgU() {
        return this.UgSSdblux;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PoseTrack_gUo9vfan(String str, String str2, String str3, x2H0KUDb1 x2h0kudb1, H2ruV h2ruV, float f, float f2, float f3, List list, Map map, String str4, PoseTrack_p9iBoa4Xc p9iboa4xc, boolean Ads_z, ieDEI iedei, BNCXrIt bNCXrIt, vIMA6 vima6, int i) {
        this(str, str2, str3, x2h0kudb1, h2ruV, f, f2, f3, list, r12, str4, r14, 1, r16, r17, r18, r19, r3, r21, r22, null, r24, r22, r19, r19, r19, r19);
        int i2 = i & 512;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        Map map2 = i2 != 0 ? lQieKsISC : map;
        AT7YH2do aT7YH2do = new AT7YH2do((String) null, TimelineKeyframeEngine.ezDzCv6, 0, (H2ruV) null, (moqyAYg) null, (List) null, (w3fDSVV) null, false, (LP8aN) null, 1023);
        PoseTrack_p9iBoa4Xc p9iboa4xc2 = (i & 8192) != 0 ? new PoseTrack_p9iBoa4Xc() : p9iboa4xc;
        boolean z2 = (i & 16384) != 0 ? false : Ads_z;
        ieDEI iedei2 = (32768 & i) != 0 ? null : iedei;
        HsZSY hsZSY = new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31);
        BNCXrIt bNCXrIt2 = (262144 & i) != 0 ? null : bNCXrIt;
        vIMA6 vima62 = (i & 2097152) != 0 ? null : vima6;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
    }
}
