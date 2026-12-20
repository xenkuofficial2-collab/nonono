package defpackage;

/* loaded from: classes.dex */
public final class np6HaGGA implements HZG6iE9 {
    public final /* synthetic */ PoseTrack_I5TUgJER AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ np6HaGGA(PoseTrack_I5TUgJER i5TUgJER, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = i5TUgJER;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_I5TUgJER i5TUgJER = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    uTZMx f6rOkeW = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
                    int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                        v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    i5TUgJER.whjgU(PoseTrack_jmuqr.f6rOkeW, a9wpCYS, 6);
                    a9wpCYS.VqSO4Lt(true);
                    break;
                }
            default:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    i5TUgJER.whjgU(PoseTrack_vP85tRaL.f6rOkeW, a9wpCYS2, 6);
                    break;
                }
        }
        return rHta768t;
    }
}
