package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class qIPloBmp implements OeH2scV0n {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;

    public /* synthetic */ qIPloBmp(dLG4I dlg4i, Model3D_eCfmV ecfmv, String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = ecfmv;
        this.ETXmI = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02b1  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        AT7YH2do aT7YH2do;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.ETXmI;
        Model3D_eCfmV ecfmv = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                dlg4i.invoke(ecfmv.NrZbcH(str));
                break;
            case 1:
                dlg4i.invoke(ecfmv.NrZbcH(str));
                break;
            case 2:
                dlg4i.invoke(ecfmv.NrZbcH(str));
                break;
            default:
                str.getClass();
                List list = nwMz6.f6rOkeW;
                int hashCode = str.hashCode();
                if (hashCode == -891901482) {
                    if (str.equals("studio")) {
                        aT7YH2do = new AT7YH2do((String) null, TimelineKeyframeEngine.ezDzCv6, 0, (H2ruV) null, (moqyAYg) null, (List) null, (w3fDSVV) null, false, (LP8aN) null, 1023);
                        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                        if (FrFCZD.M2b6zB("ambient")) {
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                    }
                    Analytics_xd5R7wH.UgSSdblux("Unknown lighting preset");
                } else if (hashCode != -835725113) {
                    if (hashCode == 3535914 && str.equals("soft")) {
                        if (Math.abs(-0.4f) > Float.MAX_VALUE || Math.abs(-0.4f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE) {
                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                            break;
                        } else {
                            float sqrt = (float) Math.sqrt(1.3200000524520874d);
                            if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                break;
                            } else {
                                float f = 1.0f / sqrt;
                                float f2 = (-0.4f) * f;
                                KluSSK kluSSK = new KluSSK("key", new H2ruV(f2, f2, f * 1.0f), 0.65f, null, 504);
                                if (Math.abs(0.6f) > Float.MAX_VALUE || Math.abs(0.2f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE) {
                                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                    break;
                                } else {
                                    float sqrt2 = (float) Math.sqrt(1.399999976158142d);
                                    if (Math.abs(sqrt2) > Float.MAX_VALUE || sqrt2 <= 1.0E-12f) {
                                        Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                        break;
                                    } else {
                                        float f3 = 1.0f / sqrt2;
                                        KluSSK kluSSK2 = new KluSSK("fill", new H2ruV(0.6f * f3, 0.2f * f3, f3 * 1.0f), 0.5f, null, 504);
                                        if (Math.abs(0.2f) > Float.MAX_VALUE || Math.abs(-0.4f) > Float.MAX_VALUE || Math.abs(-1.0f) > Float.MAX_VALUE) {
                                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                            break;
                                        } else {
                                            float sqrt3 = (float) Math.sqrt(1.2000000476837158d);
                                            if (Math.abs(sqrt3) > Float.MAX_VALUE || sqrt3 <= 1.0E-12f) {
                                                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                                break;
                                            } else {
                                                float f4 = 1.0f / sqrt3;
                                                aT7YH2do = new AT7YH2do((String) null, 0.3f, 0, (H2ruV) null, (moqyAYg) null, oq9Xze3p.w1oFEcp8(kluSSK, kluSSK2, new KluSSK("rim", new H2ruV(0.2f * f4, (-0.4f) * f4, (-1.0f) * f4), 0.15f, null, 504)), (w3fDSVV) null, false, (LP8aN) null, 989);
                                                DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                                                if (FrFCZD.M2b6zB("ambient") && !FrFCZD.EdgpIq("ambient", ':') && !FrFCZD.M2b6zB("intensity") && !FrFCZD.EdgpIq("intensity", ':')) {
                                                    eyVXRY2.ADIKda = ecfmv.JDp16("light:ambient:intensity", aT7YH2do.whjgU);
                                                    Model3D_eCfmV.VIhQS3(eyVXRY2, "ambient", aT7YH2do.ul9uLJUM);
                                                    ArrayList arrayList = new ArrayList();
                                                    for (Object obj : aT7YH2do.UgSSdblux) {
                                                        KluSSK kluSSK3 = (KluSSK) obj;
                                                        List list2 = ecfmv.ul9uLJUM.ETXmI.UgSSdblux;
                                                        if (list2 == null || !list2.isEmpty()) {
                                                            Iterator it = list2.iterator();
                                                            while (true) {
                                                                if (!it.hasNext()) {
                                                                    break;
                                                                }
                                                                if (EffectDef_kpF3wsvz.efpUr(((KluSSK) it.next()).f6rOkeW, kluSSK3.f6rOkeW)) {
                                                                    arrayList.add(obj);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    int size = arrayList.size();
                                                    int i2 = 0;
                                                    while (i2 < size) {
                                                        Object obj2 = arrayList.get(i2);
                                                        i2++;
                                                        KluSSK kluSSK4 = (KluSSK) obj2;
                                                        Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) eyVXRY2.ADIKda;
                                                        String str2 = kluSSK4.f6rOkeW;
                                                        str2.getClass();
                                                        if (FrFCZD.M2b6zB(str2) || FrFCZD.EdgpIq(str2, ':') || FrFCZD.M2b6zB("intensity") || FrFCZD.EdgpIq("intensity", ':')) {
                                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                        } else {
                                                            eyVXRY2.ADIKda = ecfmv2.JDp16(H6OWkXZ5h.VqSO4Lt("light:", str2, ":intensity"), kluSSK4.ezDzCv6);
                                                            Model3D_eCfmV.VIhQS3(eyVXRY2, str2, kluSSK4.ul9uLJUM);
                                                            eyVXRY2.ADIKda = ((Model3D_eCfmV) eyVXRY2.ADIKda).lfEweIeJ(str2, kluSSK4.whjgU);
                                                        }
                                                    }
                                                    dlg4i.invoke((Model3D_eCfmV) eyVXRY2.ADIKda);
                                                    break;
                                                } else {
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Analytics_xd5R7wH.UgSSdblux("Unknown lighting preset");
                    break;
                } else {
                    if (str.equals("dramatic")) {
                        if (Math.abs(-0.75f) > Float.MAX_VALUE || Math.abs(-0.4f) > Float.MAX_VALUE || Math.abs(0.4f) > Float.MAX_VALUE) {
                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                            break;
                        } else {
                            float sqrt4 = (float) Math.sqrt(0.8825000524520874d);
                            if (Math.abs(sqrt4) > Float.MAX_VALUE || sqrt4 <= 1.0E-12f) {
                                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                break;
                            } else {
                                float f5 = 1.0f / sqrt4;
                                KluSSK kluSSK5 = new KluSSK("key", new H2ruV((-0.75f) * f5, (-0.4f) * f5, 0.4f * f5), 1.6f, null, 504);
                                if (Math.abs(0.6f) > Float.MAX_VALUE || Math.abs(0.2f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE) {
                                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                    break;
                                } else {
                                    float sqrt5 = (float) Math.sqrt(1.399999976158142d);
                                    if (Math.abs(sqrt5) > Float.MAX_VALUE || sqrt5 <= 1.0E-12f) {
                                        Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                        break;
                                    } else {
                                        float f6 = 1.0f / sqrt5;
                                        KluSSK kluSSK6 = new KluSSK("fill", new H2ruV(0.6f * f6, 0.2f * f6, f6 * 1.0f), 0.1f, null, 504);
                                        if (Math.abs(0.2f) > Float.MAX_VALUE || Math.abs(-0.4f) > Float.MAX_VALUE || Math.abs(-1.0f) > Float.MAX_VALUE) {
                                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                            break;
                                        } else {
                                            float sqrt6 = (float) Math.sqrt(1.2000000476837158d);
                                            if (Math.abs(sqrt6) > Float.MAX_VALUE || sqrt6 <= 1.0E-12f) {
                                                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                                break;
                                            } else {
                                                float UI_f7 = 1.0f / sqrt6;
                                                aT7YH2do = new AT7YH2do((String) null, 0.04f, 0, (H2ruV) null, (moqyAYg) null, oq9Xze3p.w1oFEcp8(kluSSK5, kluSSK6, new KluSSK("rim", new H2ruV(0.2f * UI_f7, (-0.4f) * UI_f7, (-1.0f) * UI_f7), 0.8f, null, 504)), (w3fDSVV) null, false, (LP8aN) null, 989);
                                                DataModel_EyVXRY eyVXRY22 = new DataModel_EyVXRY();
                                                if (FrFCZD.M2b6zB("ambient")) {
                                                }
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Analytics_xd5R7wH.UgSSdblux("Unknown lighting preset");
                }
                break;
        }
        return rHta768t;
    }
}
