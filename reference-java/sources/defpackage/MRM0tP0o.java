package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class MRM0tP0o implements HZG6iE9 {
    public final /* synthetic */ C1rnDE AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ dLG4I LyrUgTu;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ int yzolvGg;

    public /* synthetic */ MRM0tP0o(C1rnDE c1rnDE, Model3D_eCfmV ecfmv, Map map, ljNPIuUHy ljnpiuuhy, long j, int i, dLG4I dlg4i, bcOBOeMNL bcoboemnl) {
        this.AAWjF6fH = c1rnDE;
        this.QVd7WzeM = ecfmv;
        this.K9OlLG = map;
        this.VqSO4Lt = ljnpiuuhy;
        this.ETXmI = j;
        this.yzolvGg = i;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = bcoboemnl;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        PoseTrack_A9wpCYS a9wpCYS;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.wZgCypW;
        Object obj4 = this.VqSO4Lt;
        Object obj5 = this.K9OlLG;
        switch (i) {
            case 0:
                hwENHFgmw hwenhfgmw = (hwENHFgmw) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    String str = (String) bcoboemnl.getValue();
                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (HFMOOd6dn || NypfFTf == ss1Var) {
                        NypfFTf = new XhCyHgS5Z(bcoboemnl, 6);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    dLG4I dlg4i = (dLG4I) NypfFTf;
                    J2DyI j2DyI = (J2DyI) bcoboemnl2.getValue();
                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl2);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new XhCyHgS5Z(bcoboemnl2, 7);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_NDs8Sf.f6rOkeW(this.QVd7WzeM, this.AAWjF6fH, hwenhfgmw, str, dlg4i, j2DyI, (dLG4I) NypfFTf2, this.yzolvGg, this.ETXmI, this.LyrUgTu, a9wpCYS2, 0);
                    break;
                }
            default:
                Map map = (Map) obj5;
                ljNPIuUHy ljnpiuuhy = (ljNPIuUHy) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!a9wpCYS3.EdgpIq(1 & intValue2, (intValue2 & 3) != 2)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    AQxJ86p36 aQxJ86p36 = this.AAWjF6fH.f6rOkeW;
                    if (aQxJ86p36 != null) {
                        a9wpCYS3.rinpGNjq6(2077288180);
                        Model3D_eCfmV ecfmv = this.QVd7WzeM;
                        Iterator it = ecfmv.f6rOkeW.f6rOkeW.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj3 = it.next();
                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, ecfmv.whjgU)) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        wrznDVW wrzndvw = (wrznDVW) obj3;
                        if (wrzndvw == null) {
                            a9wpCYS3.rinpGNjq6(-199997104);
                            a9wpCYS3.VqSO4Lt(false);
                            a9wpCYS = a9wpCYS3;
                        } else {
                            a9wpCYS3.rinpGNjq6(-199997103);
                            EffectDef_ts0.HFMOOd6dn(ecfmv, aQxJ86p36, (String) bcoboemnl.getValue(), map, ljnpiuuhy, wrzndvw.pCMOplmOO, wrzndvw.ezDzCv6(this.ETXmI), this.yzolvGg, this.LyrUgTu, a9wpCYS3, 0);
                            a9wpCYS = a9wpCYS3;
                            a9wpCYS.VqSO4Lt(false);
                        }
                        a9wpCYS.VqSO4Lt(false);
                        break;
                    } else {
                        a9wpCYS3.rinpGNjq6(2077288179);
                        a9wpCYS3.VqSO4Lt(false);
                        break;
                    }
                }
        }
        return rHta768t;
    }

    public /* synthetic */ MRM0tP0o(Model3D_eCfmV ecfmv, C1rnDE c1rnDE, hwENHFgmw hwenhfgmw, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i, long j, dLG4I dlg4i) {
        this.QVd7WzeM = ecfmv;
        this.AAWjF6fH = c1rnDE;
        this.K9OlLG = hwenhfgmw;
        this.wZgCypW = bcoboemnl;
        this.VqSO4Lt = bcoboemnl2;
        this.yzolvGg = i;
        this.ETXmI = j;
        this.LyrUgTu = dlg4i;
    }
}
