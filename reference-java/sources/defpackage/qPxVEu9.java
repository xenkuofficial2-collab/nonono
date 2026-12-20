package defpackage;

/* loaded from: classes.dex */
public final class qPxVEu9 implements HZG6iE9 {
    public final /* synthetic */ HZG6iE9 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ YFwnwbi LyrUgTu;
    public final /* synthetic */ PoseTrack_I5TUgJER QVd7WzeM;
    public final /* synthetic */ HZG6iE9 wZgCypW;
    public final /* synthetic */ HZG6iE9 yzolvGg;

    public qPxVEu9(int i, HZG6iE9 hZG6iE9, PoseTrack_I5TUgJER i5TUgJER, HZG6iE9 hZG6iE92, HZG6iE9 hZG6iE93, YFwnwbi yFwnwbi, HZG6iE9 hZG6iE94) {
        this.ADIKda = i;
        this.AAWjF6fH = hZG6iE9;
        this.QVd7WzeM = i5TUgJER;
        this.ETXmI = hZG6iE92;
        this.yzolvGg = hZG6iE93;
        this.LyrUgTu = yFwnwbi;
        this.wZgCypW = hZG6iE94;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
            EffectDef_kkE67MZZm.ul9uLJUM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
