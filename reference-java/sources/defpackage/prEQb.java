package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class prEQb implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 2;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ long yzolvGg;

    public /* synthetic */ prEQb(GLRender_JSgGb7 jSgGb7, wrznDVW wrzndvw, long j, long j2, Map map) {
        this.AAWjF6fH = jSgGb7;
        this.QVd7WzeM = wrzndvw;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
        this.ETXmI = map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01d8, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r14.subList(0, r15), r13) == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x008b, code lost:
    
        if (r0.whjgU.rGxYDgGQl(r3, UI_r6, r8) != r0.whjgU.rGxYDgGQl(r3, UI_r6, r4)) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0182, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(UI_r6, r10 != null ? java.lang.Long.valueOf(r10.f6rOkeW()) : null) == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b0, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r0.whjgU.LyrUgTu(r3, r8), r0.whjgU.LyrUgTu(r3, r4)) == false) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        List list;
        switch (this.ADIKda) {
            case 0:
                UI_un0 un0Var = (UI_un0) this.AAWjF6fH;
                Object obj3 = this.QVd7WzeM;
                dLG4I dlg4i = (dLG4I) this.ETXmI;
                long j = this.yzolvGg;
                long j2 = this.LyrUgTu;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    PoseTrack_m6rBuRHqC.pCMOplmOO(un0Var, obj3, dlg4i, j, j2, a9wpCYS, 0);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return RHta768t.f6rOkeW;
            case 1:
                ((Integer) obj2).getClass();
                PoseTrack_m6rBuRHqC.pCMOplmOO((UI_un0) this.AAWjF6fH, this.QVd7WzeM, (dLG4I) this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            default:
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) this.QVd7WzeM;
                long j3 = this.yzolvGg;
                long j4 = this.LyrUgTu;
                Map map = (Map) this.ETXmI;
                Long l = (Long) obj;
                long longValue = l.longValue();
                int intValue2 = ((Integer) obj2).intValue();
                GLRender_co48WC co48wc = jSgGb7.HFMOOd6dn;
                wrzndvw.getClass();
                if (longValue != j3) {
                    if (!pE6DD.VqSO4Lt(wrzndvw) && longValue >= wrzndvw.pCMOplmOO && longValue < wrzndvw.ezDzCv6(j4)) {
                        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                        if (!(bR5hKZl9 instanceof WqvhZ9) && !(bR5hKZl9 instanceof uPkbNEF)) {
                            if (bR5hKZl9 instanceof yNf4kkN) {
                                List list2 = ((yNf4kkN) bR5hKZl9).LyrUgTu;
                                if (list2 == null || !list2.isEmpty()) {
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                                        }
                                    }
                                }
                                list = (List) map.get(wrzndvw.f6rOkeW);
                                if (list == null) {
                                    list = iSrlW8ZYG.ADIKda;
                                }
                                if (intValue2 <= list.size()) {
                                    List subList = list.subList(0, intValue2);
                                    Iterator it2 = subList.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            List list3 = wrzndvw.wZgCypW;
                                            if (list3 == null || !list3.isEmpty()) {
                                                Iterator it3 = list3.iterator();
                                                while (it3.hasNext()) {
                                                    if (((l7wYZH) it3.next()).pCMOplmOO != null) {
                                                    }
                                                }
                                            }
                                            if (wrzndvw.K9OlLG == null || EffectDef_kpF3wsvz.efpUr(co48wc.whjgU.K9OlLG(wrzndvw, longValue), co48wc.whjgU.K9OlLG(wrzndvw, j3))) {
                                                if (wrzndvw.rj2oTU != null) {
                                                    a1eFj kYyJL6z = co48wc.whjgU.kYyJL6z(wrzndvw, longValue);
                                                    Long valueOf = kYyJL6z != null ? Long.valueOf(kYyJL6z.f6rOkeW()) : null;
                                                    a1eFj kYyJL6z2 = co48wc.whjgU.kYyJL6z(wrzndvw, j3);
                                                    break;
                                                }
                                                if (EffectDef_kpF3wsvz.efpUr(co48wc.whjgU.whjgU(wrzndvw, longValue), co48wc.whjgU.whjgU(wrzndvw, j3))) {
                                                    if (!wrzndvw.wZgCypW.isEmpty()) {
                                                        break;
                                                    }
                                                    if (!subList.isEmpty()) {
                                                        HZG6iE9 hZG6iE9 = co48wc.whjgU.jFnKp;
                                                        if (hZG6iE9 != null) {
                                                            List list4 = (List) hZG6iE9.invoke(wrzndvw.f6rOkeW, l);
                                                            if (list4 != null) {
                                                                if (list4.size() >= intValue2) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            Xke4AdRM xke4AdRM = (Xke4AdRM) it2.next();
                                            List list5 = EffectDef_X5eGk7w.f6rOkeW;
                                            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                                            if (whjgU != null && !whjgU.JDp16 && !whjgU.rDKpR1 && whjgU.qLct9R1Ik == rNQUL1DZ.SHADER && whjgU.K9OlLG.isEmpty() && xke4AdRM.ul9uLJUM.isEmpty()) {
                                                if (co48wc.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW)) {
                                                    String str = xke4AdRM.f6rOkeW;
                                                    str.getClass();
                                                    if ((!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis")) {
                                                        if (str.equals("twitch")) {
                                                            List list6 = rU4Rk7QB.f6rOkeW;
                                                            if (!rU4Rk7QB.f6rOkeW(xke4AdRM.whjgU)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (bR5hKZl9 instanceof FLGIkr) {
                                    FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
                                    break;
                                }
                                list = (List) map.get(wrzndvw.f6rOkeW);
                                if (list == null) {
                                }
                                if (intValue2 <= list.size()) {
                                }
                            }
                        }
                    }
                    return Boolean.valueOf(r1);
                }
                r1 = true;
                return Boolean.valueOf(r1);
        }
    }

    public /* synthetic */ prEQb(UI_un0 un0Var, Object obj, dLG4I dlg4i, long j, long j2) {
        this.AAWjF6fH = un0Var;
        this.QVd7WzeM = obj;
        this.ETXmI = dlg4i;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
    }

    public /* synthetic */ prEQb(UI_un0 un0Var, Object obj, dLG4I dlg4i, long j, long j2, int i) {
        this.AAWjF6fH = un0Var;
        this.QVd7WzeM = obj;
        this.ETXmI = dlg4i;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
    }
}
