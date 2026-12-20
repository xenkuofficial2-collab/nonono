package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class rG8e9y3Sh implements OeH2scV0n {
    public final /* synthetic */ bfH7b6 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ rG8e9y3Sh(bfH7b6 bfh7b6, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bfh7b6;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        PoseTrack_aFXv5A YjE2wtb2;
        q6SFg92 f6rOkeW;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bfH7b6 bfh7b6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                bfh7b6.UgSSdblux.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return rHta768t;
            case 1:
                DataModel_ku1nCC8J ku1ncc8j = bfh7b6.ADIKda;
                ku1ncc8j.getClass();
                DoXrBk doXrBk = ModelVideoImportPipeline.w1oFEcp8(ku1ncc8j).ezDzCv6;
                RVPYx rVPYx = bfh7b6.whjgU;
                doXrBk.getClass();
                ib3rYY LjzdkTaiR = bfh7b6.LjzdkTaiR();
                if (LjzdkTaiR != null) {
                    List list = LjzdkTaiR.pCMOplmOO;
                    Set veVFw0SX = BVWVeKmIb.veVFw0SX(doXrBk);
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (veVFw0SX.contains(((u6rhnCywH) it.next()).f6rOkeW)) {
                                    Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
                                    bfh7b6.l844Z();
                                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                                    PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                                    if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                                        Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                        return null;
                                    }
                                    try {
                                        pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                        try {
                                            Iterator it2 = veVFw0SX.iterator();
                                            while (it2.hasNext()) {
                                                bfh7b6.UgSSdblux(EffectDef_dw.LjzdkTaiR((String) it2.next()));
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj : list) {
                                                if (!veVFw0SX.contains(((u6rhnCywH) obj).f6rOkeW)) {
                                                    arrayList.add(obj);
                                                }
                                            }
                                            List<q6SFg92> list2 = LjzdkTaiR.ADIKda;
                                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                            for (q6SFg92 q6sfg92 : list2) {
                                                List list3 = q6sfg92.ul9uLJUM;
                                                if (list3 == null || !list3.isEmpty()) {
                                                    Iterator it3 = list3.iterator();
                                                    while (it3.hasNext()) {
                                                        if (veVFw0SX.contains((String) it3.next())) {
                                                            List list4 = q6sfg92.ul9uLJUM;
                                                            ArrayList arrayList3 = new ArrayList();
                                                            for (Object obj2 : list4) {
                                                                if (!veVFw0SX.contains((String) obj2)) {
                                                                    arrayList3.add(obj2);
                                                                }
                                                            }
                                                            f6rOkeW = q6SFg92.f6rOkeW(q6sfg92, false, arrayList3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 65527);
                                                            arrayList2.add(f6rOkeW);
                                                        }
                                                    }
                                                }
                                                f6rOkeW = q6sfg92;
                                                arrayList2.add(f6rOkeW);
                                            }
                                            rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, arrayList2, Token.WITH));
                                            kD6XDyk.M2b6zB(ku1ncc8j, new qg4dZRcm(2, veVFw0SX));
                                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                                            YjE2wtb2.LjzdkTaiR().wZgCypW();
                                            YjE2wtb2.ezDzCv6();
                                            rVPYx.whjgU(UgSSdblux);
                                        } catch (Throwable th) {
                                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            YjE2wtb2.ezDzCv6();
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return rHta768t;
            case 2:
                ib3rYY LjzdkTaiR2 = bfh7b6.LjzdkTaiR();
                bfh7b6.ul9uLJUM((LjzdkTaiR2 != null ? LjzdkTaiR2.whjgU : null) == null, null);
                return rHta768t;
            case 3:
                bfh7b6.ul9uLJUM(true, null);
                return rHta768t;
            case 4:
                bfh7b6.HFMOOd6dn.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return rHta768t;
            case 5:
                bfh7b6.pCMOplmOO.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return rHta768t;
            case 6:
                bfh7b6.wG8XtF(-1);
                return rHta768t;
            case 7:
                bfh7b6.l844Z.setValue(Boolean.valueOf(!bfh7b6.QVd7WzeM()));
                return rHta768t;
            case 8:
                bfh7b6.wG8XtF(1);
                return rHta768t;
            case 9:
                bfh7b6.efpUr(-1);
                return rHta768t;
            case 10:
                bfh7b6.efpUr(1);
                return rHta768t;
            default:
                bfh7b6.wZgCypW.setValue(Boolean.valueOf(!bfh7b6.yzolvGg()));
                return rHta768t;
        }
    }
}
