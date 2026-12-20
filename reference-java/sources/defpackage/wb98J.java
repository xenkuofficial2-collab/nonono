package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class wb98J implements HZG6iE9 {
    public final /* synthetic */ HyAptSK AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ List ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ dLG4I LyrUgTu;
    public final /* synthetic */ List QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ wb98J(HyAptSK hyAptSK, List list, List list2, Object obj, dLG4I dlg4i, long j, long j2, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = hyAptSK;
        this.QVd7WzeM = list;
        this.ETXmI = list2;
        this.yzolvGg = obj;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.VqSO4Lt = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.VqSO4Lt;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                EffectDef_s4.pCMOplmOO(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                break;
            default:
                ((Integer) obj2).intValue();
                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                EffectDef_IbZHUkiv.HFMOOd6dn(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                break;
        }
        return rHta768t;
    }
}
