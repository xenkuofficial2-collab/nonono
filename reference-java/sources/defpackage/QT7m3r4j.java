package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class QT7m3r4j implements HZG6iE9 {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ QT7m3r4j(dLG4I dlg4i, w0ntNMG w0ntnmg, bcOBOeMNL bcoboemnl, clnTCv2M clntcv2m) {
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = w0ntnmg;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = clntcv2m;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        switch (i) {
            case 0:
                w0ntNMG w0ntnmg = (w0ntNMG) obj5;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                clnTCv2M clntcv2m = (clnTCv2M) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    dLG4I dlg4i = this.AAWjF6fH;
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.HFMOOd6dn(w0ntnmg);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new GLRender_XMYt1(25, dlg4i, w0ntnmg, bcoboemnl);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-264964117, new czPOJl7(7, clntcv2m), a9wpCYS), a9wpCYS, 805306368, 510);
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                EffectDef_rLzOoo.ETXmI((Zp39t) obj5, (dJBiaVVI) obj4, this.AAWjF6fH, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ QT7m3r4j(Zp39t zp39t, dJBiaVVI djbiavvi, dLG4I dlg4i, dLG4I dlg4i2, int i) {
        this.QVd7WzeM = zp39t;
        this.ETXmI = djbiavvi;
        this.AAWjF6fH = dlg4i;
        this.yzolvGg = dlg4i2;
    }
}
