package defpackage;

import androidx.compose.ui.graphics.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_RI5cdOLM implements GDlMcAC {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ de0C1i ADIKda;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ k9aSAXlAz QVd7WzeM;

    public PoseTrack_RI5cdOLM(lmSQ2x lmsq2x, long j, k9aSAXlAz k9asaxlaz, HZG6iE9 hZG6iE9) {
        this.ADIKda = lmsq2x;
        this.AAWjF6fH = j;
        this.QVd7WzeM = k9asaxlaz;
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        xxxBs8 xxxbs8 = (xxxBs8) obj;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2;
        }
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
            de0C1i de0c1i = this.ADIKda;
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(de0c1i);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new zoMsT(de0c1i, 2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW = MediaCodec_X5PRUel.f6rOkeW(xxxbs8, (dLG4I) NypfFTf);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            UI_s6jImW7A.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
