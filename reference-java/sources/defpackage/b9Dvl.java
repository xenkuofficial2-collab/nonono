package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class b9Dvl implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String QVd7WzeM;

    public /* synthetic */ b9Dvl(String str, String str2) {
        this.ADIKda = 2;
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.QVd7WzeM;
        String str2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                Timeline_L4D3H2.yzolvGg(str2, str, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_ahYTF0COw.LyrUgTu(str2, str, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 2:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    if (EffectDef_kpF3wsvz.efpUr(str2, str)) {
                        a9wpCYS.rinpGNjq6(-1001466329);
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, null, XcKdE5p6S.LjzdkTaiR, a9wpCYS, 3120, 4);
                    } else {
                        a9wpCYS.rinpGNjq6(-983018123);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    break;
                }
            case 3:
                ((Integer) obj2).getClass();
                EffectDef_wMIEmhTEE.jFnKp(str2, str, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                ((Integer) obj2).getClass();
                EffectDef_p54LN8d.UgSSdblux(str2, str, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ b9Dvl(String str, int i, String str2, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
    }
}
