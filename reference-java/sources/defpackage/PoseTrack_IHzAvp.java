package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_IHzAvp implements GDlMcAC {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ PoseTrack_IHzAvp(List list, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ss1 ss1Var = FIgRr.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        List<NEY1uf> list = this.AAWjF6fH;
        int i2 = 1;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                    for (NEY1uf nEY1uf : list) {
                        boolean Ads_z = nEY1uf.whjgU;
                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(203701829, new aGuXdXFQ5(nEY1uf, i2), a9wpCYS);
                        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nEY1uf);
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (HFMOOd6dn || NypfFTf == ss1Var) {
                            NypfFTf = new sS1g7B(nEY1uf, bcoboemnl, 1);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        bXf5na.whjgU(ABtCvv, (OeH2scV0n) NypfFTf, null, null, null, Ads_z, null, null, a9wpCYS, 6, 476);
                    }
                    break;
                } else {
                    a9wpCYS.VIhQS3();
                    break;
                }
            default:
                zFzmRRpJ zfzmrrpj = (zFzmRRpJ) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                zfzmrrpj.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS2.HFMOOd6dn(zfzmrrpj) ? 4 : 2;
                }
                if (a9wpCYS2.EdgpIq(1 & intValue2, (intValue2 & 19) != 18)) {
                    xxxBs8 yzolvGg = MediaCodec_X5PRUel.yzolvGg(K1RHrz.ezDzCv6, zfzmrrpj);
                    Avma1e avma1e = new Avma1e(16.0f, 12.0f, 16.0f, 40.0f);
                    boolean ADIKda = a9wpCYS2.ADIKda(list);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new Graphics_EP5YqZ(list, 20, bcoboemnl);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_gFtJR2g0.QVd7WzeM(yzolvGg, null, avma1e, null, null, null, false, null, (dLG4I) NypfFTf2, a9wpCYS2, 0, 506);
                    break;
                } else {
                    a9wpCYS2.VIhQS3();
                    break;
                }
        }
        return rHta768t;
    }
}
