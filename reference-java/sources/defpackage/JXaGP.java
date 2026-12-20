package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class JXaGP implements dLG4I {
    public final /* synthetic */ wipCQj AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ JXaGP(wipCQj wipcqj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = wipcqj;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        wipCQj wipcqj = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((HSWWpyqj) obj).getClass();
                break;
            case 1:
                Float f = (Float) obj;
                final float floatValue = f.floatValue();
                DataModel_V5wTnZ v5wTnZ = wipcqj.LyrUgTu;
                final float floatValue2 = ((Number) v5wTnZ.getValue()).floatValue();
                wipcqj.yzolvGg.setValue(f);
                v5wTnZ.setValue(Float.valueOf(floatValue2));
                wipcqj.HFMOOd6dn(false, new GDlMcAC() { // from class: fcXc62fbD
                    @Override // defpackage.GDlMcAC
                    public final Object whjgU(Object obj2, Object obj3, Object obj4) {
                        ZWIqQ zWIqQ = (ZWIqQ) obj2;
                        zWIqQ.getClass();
                        ((OeH2scV0n) obj3).getClass();
                        ((dLG4I) obj4).getClass();
                        String str = zWIqQ.qLct9R1Ik;
                        str.getClass();
                        zWIqQ.f6rOkeW();
                        if (!zWIqQ.AAWjF6fH()) {
                            List list = zWIqQ.whjgU.f6rOkeW;
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) it.next()).f6rOkeW, str)) {
                                        sWgXv swgxv = new sWgXv(floatValue, floatValue2);
                                        boolean equals = swgxv.equals(new sWgXv());
                                        Map map = zWIqQ.ADIKda;
                                        zWIqQ.ADIKda = equals ? P70L5.Je7HgT(str, map) : P70L5.rinpGNjq6(map, new DataModel_yluye(str, swgxv));
                                        return RHta768t.f6rOkeW;
                                    }
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                });
                break;
            case 2:
                Float f2 = (Float) obj;
                final float floatValue3 = f2.floatValue();
                DataModel_V5wTnZ v5wTnZ2 = wipcqj.yzolvGg;
                final float floatValue4 = ((Number) v5wTnZ2.getValue()).floatValue();
                v5wTnZ2.setValue(Float.valueOf(floatValue4));
                wipcqj.LyrUgTu.setValue(f2);
                wipcqj.HFMOOd6dn(false, new GDlMcAC() { // from class: fcXc62fbD
                    @Override // defpackage.GDlMcAC
                    public final Object whjgU(Object obj2, Object obj3, Object obj4) {
                        ZWIqQ zWIqQ = (ZWIqQ) obj2;
                        zWIqQ.getClass();
                        ((OeH2scV0n) obj3).getClass();
                        ((dLG4I) obj4).getClass();
                        String str = zWIqQ.qLct9R1Ik;
                        str.getClass();
                        zWIqQ.f6rOkeW();
                        if (!zWIqQ.AAWjF6fH()) {
                            List list = zWIqQ.whjgU.f6rOkeW;
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) it.next()).f6rOkeW, str)) {
                                        sWgXv swgxv = new sWgXv(floatValue4, floatValue3);
                                        boolean equals = swgxv.equals(new sWgXv());
                                        Map map = zWIqQ.ADIKda;
                                        zWIqQ.ADIKda = equals ? P70L5.Je7HgT(str, map) : P70L5.rinpGNjq6(map, new DataModel_yluye(str, swgxv));
                                        return RHta768t.f6rOkeW;
                                    }
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                });
                break;
            case 3:
                hJA4O4PD7 hja4o4pd7 = (hJA4O4PD7) hJA4O4PD7.QVd7WzeM.get(((Integer) obj).intValue());
                hja4o4pd7.getClass();
                wipcqj.pCMOplmOO.setValue(hja4o4pd7);
                break;
            case 4:
                Float f3 = (Float) obj;
                f3.getClass();
                wipcqj.ADIKda.setValue(f3);
                break;
            case 5:
                Float f4 = (Float) obj;
                f4.getClass();
                wipcqj.AAWjF6fH.setValue(f4);
                break;
            case 6:
                Float f5 = (Float) obj;
                f5.getClass();
                wipcqj.AAWjF6fH(f5);
                break;
            case 7:
                Float f6 = (Float) obj;
                f6.getClass();
                wipcqj.AAWjF6fH(f6);
                break;
            default:
                Float UI_f7 = (Float) obj;
                UI_f7.getClass();
                wipcqj.AAWjF6fH(UI_f7);
                break;
        }
        return rHta768t;
    }
}
