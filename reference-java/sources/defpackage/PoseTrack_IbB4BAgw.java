package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_IbB4BAgw implements GDlMcAC {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public PoseTrack_IbB4BAgw(OeH2scV0n oeH2scV0n, dLG4I dlg4i) {
        this.ADIKda = 1;
        this.QVd7WzeM = oeH2scV0n;
        this.AAWjF6fH = dlg4i;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = 18;
        Skjdi skjdi = null;
        dLG4I dlg4i = this.AAWjF6fH;
        ss1 ss1Var = FIgRr.f6rOkeW;
        Object obj4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Number) obj3).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == ss1Var) {
                        NypfFTf = new iWXnhy();
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    iWXnhy iwxnhy = (iWXnhy) NypfFTf;
                    iwxnhy.f6rOkeW.clear();
                    dlg4i.invoke(iwxnhy);
                    iwxnhy.f6rOkeW((Aq0YUbgp) obj4, a9wpCYS, 0);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return rHta768t;
            case 1:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS2.rinpGNjq6(759876635);
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj4;
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = EffectDef_lpDEzQ097.rj2oTU(oeH2scV0n);
                    a9wpCYS2.IlzY9q(NypfFTf2);
                }
                de0C1i de0c1i = (de0C1i) NypfFTf2;
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                if (NypfFTf3 == ss1Var) {
                    NypfFTf3 = new trRDpaY(new GXIrryl0(((GXIrryl0) de0c1i.getValue()).f6rOkeW), D3ItXpw.whjgU, new GXIrryl0(D3ItXpw.ezDzCv6), 8);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                }
                trRDpaY trrdpay = (trRDpaY) NypfFTf3;
                boolean ADIKda = a9wpCYS2.ADIKda(trrdpay);
                Object NypfFTf4 = a9wpCYS2.NypfFTf();
                if (ADIKda || NypfFTf4 == ss1Var) {
                    NypfFTf4 = new eC9x0(de0c1i, trrdpay, skjdi, 11);
                    a9wpCYS2.IlzY9q(NypfFTf4);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf4, rHta768t);
                G4tDHF71Z g4tDHF71Z = trrdpay.ezDzCv6;
                boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(g4tDHF71Z);
                Object NypfFTf5 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn || NypfFTf5 == ss1Var) {
                    NypfFTf5 = new A5tzX(g4tDHF71Z, 18);
                    a9wpCYS2.IlzY9q(NypfFTf5);
                }
                xxxBs8 xxxbs8 = (xxxBs8) dlg4i.invoke((OeH2scV0n) NypfFTf5);
                a9wpCYS2.VqSO4Lt(false);
                return xxxbs8;
            default:
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                fz3a4 fz3a4Var = (fz3a4) obj4;
                a9wpCYS3.rinpGNjq6(-102778667);
                Object NypfFTf6 = a9wpCYS3.NypfFTf();
                if (NypfFTf6 == ss1Var) {
                    NypfFTf6 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS3);
                    a9wpCYS3.IlzY9q(NypfFTf6);
                }
                umLoksz umloksz = (umLoksz) NypfFTf6;
                Object NypfFTf7 = a9wpCYS3.NypfFTf();
                if (NypfFTf7 == ss1Var) {
                    NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                    a9wpCYS3.IlzY9q(NypfFTf7);
                }
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf7;
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS3);
                boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(fz3a4Var);
                Object NypfFTf8 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf8 == ss1Var) {
                    NypfFTf8 = new Graphics_HFC7p(bcoboemnl, i2, fz3a4Var);
                    a9wpCYS3.IlzY9q(NypfFTf8);
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(fz3a4Var, (dLG4I) NypfFTf8, a9wpCYS3);
                boolean ADIKda2 = a9wpCYS3.ADIKda(umloksz) | a9wpCYS3.HFMOOd6dn(fz3a4Var) | a9wpCYS3.HFMOOd6dn(nxY6Wnl);
                Object NypfFTf9 = a9wpCYS3.NypfFTf();
                if (ADIKda2 || NypfFTf9 == ss1Var) {
                    NypfFTf9 = new PoseTrack_qIPpr0vD(umloksz, bcoboemnl, fz3a4Var, nxY6Wnl);
                    a9wpCYS3.IlzY9q(NypfFTf9);
                }
                xxxBs8 f6rOkeW = PoseTrack_xSvDYbMr.f6rOkeW(Ag92vGOx1.f6rOkeW, fz3a4Var, (PointerInputEventHandler) NypfFTf9);
                a9wpCYS3.VqSO4Lt(false);
                return f6rOkeW;
        }
    }

    public /* synthetic */ PoseTrack_IbB4BAgw(int i, dLG4I dlg4i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = obj;
    }
}
