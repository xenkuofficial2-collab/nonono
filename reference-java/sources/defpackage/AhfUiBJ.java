package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class AhfUiBJ implements OeH2scV0n {
    public final /* synthetic */ u6rhnCywH AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bfH7b6 QVd7WzeM;

    public /* synthetic */ AhfUiBJ(bfH7b6 bfh7b6, u6rhnCywH u6rhncywh) {
        this.ADIKda = 0;
        this.QVd7WzeM = bfh7b6;
        this.AAWjF6fH = u6rhncywh;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object obj;
        ib3rYY u7AVZt5;
        List list;
        Object obj2;
        PoseTrack_aFXv5A YjE2wtb2;
        pXEiAqk AAWjF6fH;
        RHta768t rHta768t;
        Object obj3;
        float f;
        String str;
        int i = this.ADIKda;
        bfH7b6 bfh7b6 = this.QVd7WzeM;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        u6rhnCywH u6rhncywh = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str2 = u6rhncywh.f6rOkeW;
                bfH7b6 bfh7b62 = this.QVd7WzeM;
                RVPYx rVPYx = bfh7b62.whjgU;
                ib3rYY LjzdkTaiR = bfh7b62.LjzdkTaiR();
                if (LjzdkTaiR != null) {
                    Iterator it = LjzdkTaiR.pCMOplmOO.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((u6rhnCywH) obj).f6rOkeW.equals(str2)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj;
                    if (u6rhncywh2 != null) {
                        Djsh1Uwy djsh1Uwy = u6rhncywh2.ezDzCv6;
                        if (djsh1Uwy == Djsh1Uwy.FRONT || djsh1Uwy == Djsh1Uwy.BEND) {
                            u6rhncywh2 = null;
                        }
                        if (u6rhncywh2 != null && (u7AVZt5 = bfH7b6.u7AVZt5(bfh7b62)) != null && (list = u7AVZt5.pCMOplmOO) != null) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    obj2 = it2.next();
                                    if (((u6rhnCywH) obj2).f6rOkeW.equals(str2)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            u6rhnCywH u6rhncywh3 = (u6rhnCywH) obj2;
                            if (u6rhncywh3 != null) {
                                wrznDVW ul9uLJUM = rVPYx.ul9uLJUM();
                                String ul9uLJUM2 = ul9uLJUM != null ? pE6DD.ul9uLJUM(ul9uLJUM) : null;
                                if (ul9uLJUM2 == null) {
                                    ul9uLJUM2 = "";
                                }
                                String ETXmI = v9PYFr2V.ETXmI(ul9uLJUM2, " · ", u6rhncywh2.whjgU);
                                Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
                                DataModel_yluye yluyeVar = (DataModel_yluye) ((vcdmTr) ((igZqu) rVPYx.AAWjF6fH.getValue())).l844Z(rVPYx.ADIKda, ETXmI, Float.valueOf(u6rhncywh3.UgSSdblux), Float.valueOf(u6rhncywh3.HFMOOd6dn));
                                if (yluyeVar != null) {
                                    String str3 = (String) yluyeVar.ADIKda;
                                    WEjjVK wEjjVK = (WEjjVK) yluyeVar.AAWjF6fH;
                                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                                    PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                                    if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                                        Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                        return null;
                                    }
                                    try {
                                        AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                        try {
                                            ib3rYY nATouEU = Timeline_lw0.nATouEU(LjzdkTaiR, str2, str3, new M6ZM7EjC(str3, wEjjVK, bfh7b62, 28), new WejB6I9(bfh7b62, 2), new Ww9PdhNP(2, bfh7b62, bfH7b6.class, "writeTrack", "writeTrack(Ljava/lang/String;Ljava/util/List;)V", 0, 0, 8));
                                            if (nATouEU != null) {
                                                rVPYx.l844Z(nATouEU);
                                            }
                                            YjE2wtb2.LjzdkTaiR().wZgCypW();
                                            YjE2wtb2.ezDzCv6();
                                            rVPYx.whjgU(UgSSdblux);
                                        } finally {
                                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                }
                return rHta768t2;
            case 1:
                if (u6rhncywh != null) {
                    String str4 = u6rhncywh.f6rOkeW;
                    String str5 = bfh7b6.f6rOkeW;
                    RVPYx rVPYx2 = bfh7b6.whjgU;
                    ib3rYY LjzdkTaiR2 = bfh7b6.LjzdkTaiR();
                    if (LjzdkTaiR2 != null) {
                        List list2 = LjzdkTaiR2.pCMOplmOO;
                        Iterator it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj3 = it3.next();
                                if (((u6rhnCywH) obj3).f6rOkeW.equals(str4)) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        u6rhnCywH u6rhncywh4 = (u6rhnCywH) obj3;
                        if (u6rhncywh4 != null) {
                            String str6 = u6rhncywh4.f6rOkeW;
                            float f2 = u6rhncywh4.ul9uLJUM;
                            utsFAYc VqSO4Lt = bfh7b6.VqSO4Lt();
                            if (VqSO4Lt != null) {
                                f = VqSO4Lt.ADIKda;
                                if (f < 4.0f) {
                                    f = 4.0f;
                                }
                            } else {
                                f = 10.0f;
                            }
                            float f3 = f;
                            Zd3i3HDas UgSSdblux2 = rVPYx2.UgSSdblux();
                            N1fObMQ n1fObMQ = rVPYx2.yzolvGg;
                            BiWD0 biWD0 = rVPYx2.ETXmI;
                            String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
                            String UhKhm3qDn2 = EffectDef_vg0.UhKhm3qDn(list2, new aCbh91Rx(1, bfh7b6.whjgU, RVPYx.class, "pinName", "pinName(I)Ljava/lang/String;", 0, 0, 4));
                            float f4 = f2 + f3;
                            float f5 = u6rhncywh4.l844Z;
                            float f6 = u6rhncywh4.UgSSdblux + f3;
                            utsFAYc VqSO4Lt2 = bfh7b6.VqSO4Lt();
                            u6rhnCywH f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh4, UhKhm3qDn, UhKhm3qDn2, null, f4, f5, f6, TimelineKeyframeEngine.ezDzCv6, VqSO4Lt2 != null ? HnToppe.ezDzCv6(VqSO4Lt2, f4, u6rhncywh4.l844Z) >= 0 : u6rhncywh4.pCMOplmOO, null, null, 836);
                            String str7 = f6rOkeW.f6rOkeW;
                            pXEiAqk QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                            PoseTrack_aFXv5A afxv5a2 = QVd7WzeM2 instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM2 : null;
                            if (afxv5a2 == null || (YjE2wtb2 = afxv5a2.YjE2wtb2(null, null)) == null) {
                                Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                return null;
                            }
                            try {
                                AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                try {
                                    ArrayList x54gS = BVWVeKmIb.x54gS(EffectDef_dw.LjzdkTaiR(str6), EffectDef_dw.LjzdkTaiR(str7));
                                    int size = x54gS.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = x54gS.get(i2);
                                        i2++;
                                        RHta768t rHta768t3 = rHta768t2;
                                        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj4;
                                        ib3rYY ib3ryy = LjzdkTaiR2;
                                        String str8 = (String) yluyeVar2.ADIKda;
                                        String str9 = (String) yluyeVar2.AAWjF6fH;
                                        String str10 = str7;
                                        List ADIKda = biWD0.ADIKda(str5, str8);
                                        ArrayList arrayList = x54gS;
                                        int i3 = size;
                                        StringBuilder sb = new StringBuilder("pin:");
                                        sb.append(str6);
                                        sb.append(":pos.x");
                                        float UI_f7 = str8.equals(sb.toString()) ? f3 : TimelineKeyframeEngine.ezDzCv6;
                                        if (ADIKda.isEmpty()) {
                                            str = str6;
                                        } else {
                                            str = str6;
                                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(ADIKda, 10));
                                            for (Iterator it4 = ADIKda.iterator(); it4.hasNext(); it4 = it4) {
                                                AXn6vn2N aXn6vn2N = (AXn6vn2N) it4.next();
                                                arrayList2.add(AXn6vn2N.f6rOkeW(aXn6vn2N, EffectDef_yk.UhKhm3qDn(), 0L, aXn6vn2N.QVd7WzeM + UI_f7, null, null, null, 0, null, null, null, null, 2042));
                                            }
                                            biWD0.UgSSdblux(str5, str9, arrayList2);
                                        }
                                        z55NQeg whjgU = n1fObMQ.whjgU(str5, str8);
                                        if (whjgU != null) {
                                            n1fObMQ.l844Z(str5, str9, whjgU);
                                        }
                                        LjzdkTaiR2 = ib3ryy;
                                        str7 = str10;
                                        x54gS = arrayList;
                                        size = i3;
                                        rHta768t2 = rHta768t3;
                                        str6 = str;
                                    }
                                    rHta768t = rHta768t2;
                                    ib3rYY ib3ryy2 = LjzdkTaiR2;
                                    String str11 = str7;
                                    Iterator it5 = list2.iterator();
                                    int i4 = 0;
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            i4 = -1;
                                        } else if (!((u6rhnCywH) it5.next()).f6rOkeW.equals(str4)) {
                                            i4++;
                                        }
                                    }
                                    ArrayList arrayList3 = new ArrayList(list2);
                                    arrayList3.add(i4 + 1, f6rOkeW);
                                    rVPYx2.l844Z(ib3rYY.f6rOkeW(ib3ryy2, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList3, null, 383));
                                    bfh7b6.nccOKIk2y(str11, false);
                                    YjE2wtb2.LjzdkTaiR().wZgCypW();
                                    YjE2wtb2.ezDzCv6();
                                    rVPYx2.whjgU(UgSSdblux2);
                                    return rHta768t;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } finally {
                            }
                        }
                    }
                }
                rHta768t = rHta768t2;
                return rHta768t;
            default:
                if (u6rhncywh != null) {
                    bfh7b6.kYyJL6z(u6rhncywh.f6rOkeW);
                }
                return rHta768t2;
        }
    }

    public /* synthetic */ AhfUiBJ(int i, bfH7b6 bfh7b6, u6rhnCywH u6rhncywh) {
        this.ADIKda = i;
        this.AAWjF6fH = u6rhncywh;
        this.QVd7WzeM = bfh7b6;
    }
}
