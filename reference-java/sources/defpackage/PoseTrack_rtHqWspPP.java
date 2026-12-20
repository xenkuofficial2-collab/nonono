package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_rtHqWspPP implements HZG6iE9 {
    public final /* synthetic */ QSmcwHoKz AAWjF6fH;
    public final /* synthetic */ xxxBs8 ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ PoseTrack_I5TUgJER wZgCypW;
    public final /* synthetic */ PNx7Pcb6 yzolvGg;

    public PoseTrack_rtHqWspPP(xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz, long j, float f, PNx7Pcb6 pNx7Pcb6, float f2, PoseTrack_I5TUgJER i5TUgJER) {
        this.ADIKda = xxxbs8;
        this.AAWjF6fH = qSmcwHoKz;
        this.QVd7WzeM = j;
        this.ETXmI = f;
        this.yzolvGg = pNx7Pcb6;
        this.LyrUgTu = f2;
        this.wZgCypW = i5TUgJER;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        boolean EdgpIq = a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (!EdgpIq) {
            a9wpCYS.VIhQS3();
            return rHta768t;
        }
        xxxBs8 whjgU = PoseTrack_FkG7Z0.whjgU(this.ADIKda, this.AAWjF6fH, PoseTrack_FkG7Z0.ezDzCv6(this.QVd7WzeM, this.ETXmI, a9wpCYS), this.yzolvGg, ((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).JYycKj(this.LyrUgTu));
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = new nPYtsYGf(7);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(whjgU, false, (dLG4I) NypfFTf);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (NypfFTf2 == ss1Var) {
            NypfFTf2 = PoseTrack_yxnojMprx.l844Z;
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW, rHta768t, (PointerInputEventHandler) NypfFTf2);
        BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, true);
        int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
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
        lwH0w.O6GpiiET(0, this.wZgCypW, a9wpCYS, true);
        return rHta768t;
    }
}
