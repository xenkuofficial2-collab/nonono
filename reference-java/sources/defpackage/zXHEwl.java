package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class zXHEwl implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ zXHEwl(int i, int i2, PoseTrack_I5TUgJER i5TUgJER) {
        this.ADIKda = 3;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i5TUgJER;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        int i2 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i3 = this.AAWjF6fH;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_mkhcLAB.pCMOplmOO((Model3D_eCfmV) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_q6Jrxn.ETXmI((x1tKun) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1));
                break;
            case 2:
                clnTCv2M clntcv2m = (clnTCv2M) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_SOH0xex.whjgU(clntcv2m.qLct9R1Ik(i3), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    break;
                }
            case 3:
                ((Integer) obj2).getClass();
                EffectDef_SzY3wFc.UgSSdblux(i3, (PoseTrack_I5TUgJER) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                break;
            case 4:
                w2wd8d w2wd8dVar = (w2wd8d) obj3;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    w2wd8dVar.getClass();
                    int i4 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
                    if (i4 == 1) {
                        i2 = 3;
                    } else if (i4 != 2 && i4 != 3) {
                        Analytics_hLre3N.ADIKda();
                        break;
                    }
                    PoseTrack_SOH0xex.whjgU(i3 + "/" + i2, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                    break;
                }
            default:
                ((Integer) obj2).intValue();
                EffectDef_rLzOoo.whjgU((dJBiaVVI) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ zXHEwl(int i, w2wd8d w2wd8dVar) {
        this.ADIKda = 4;
        this.AAWjF6fH = i;
        this.QVd7WzeM = w2wd8dVar;
    }

    public /* synthetic */ zXHEwl(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
    }
}
