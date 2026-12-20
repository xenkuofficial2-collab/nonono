package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class EMnjO implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ int yzolvGg;

    public /* synthetic */ EMnjO(int i, long j, xxxBs8 xxxbs8, int i2) {
        this.AAWjF6fH = i;
        this.QVd7WzeM = j;
        this.ETXmI = xxxbs8;
        this.yzolvGg = i2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        int i2 = this.yzolvGg;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.ETXmI;
        switch (i) {
            case 0:
                xxxBs8 xxxbs8 = (xxxBs8) obj3;
                ((Integer) obj2).getClass();
                AudioDecodeAAC_Merged.ezDzCv6(PoseTrack_m6rBuRHqC.YjE2wtb2(this.AAWjF6fH | 1), this.yzolvGg, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, xxxbs8);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                int i3 = this.AAWjF6fH;
                long j = this.QVd7WzeM;
                EffectDef_mkhcLAB.AAWjF6fH(i3, YjE2wtb2, j, (PoseTrack_A9wpCYS) obj, (xxxBs8) obj3);
                break;
            default:
                ((Integer) obj2).intValue();
                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                ModelVideoImportPipeline.ADIKda((OeH2scV0n) obj3, this.QVd7WzeM, this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ EMnjO(long j, xxxBs8 xxxbs8, int i, int i2) {
        this.QVd7WzeM = j;
        this.ETXmI = xxxbs8;
        this.AAWjF6fH = i;
        this.yzolvGg = i2;
    }

    public /* synthetic */ EMnjO(OeH2scV0n oeH2scV0n, long j, int i, int i2) {
        this.ETXmI = oeH2scV0n;
        this.QVd7WzeM = j;
        this.AAWjF6fH = i;
        this.yzolvGg = i2;
    }
}
