package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class OF4w0o implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ List ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ dLG4I LyrUgTu;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ OF4w0o(String str, int i, int i2, List list, List list2, Object obj, dLG4I dlg4i, long j, long j2, int i3) {
        this.qLct9R1Ik = str;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = list;
        this.rj2oTU = list2;
        this.yzolvGg = obj;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.VqSO4Lt = i3;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.rj2oTU;
        Object obj4 = this.qLct9R1Ik;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(this.QVd7WzeM | 1);
                EffectDef_rFNUJbAal.ul9uLJUM(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (xxxBs8) obj4, this.AAWjF6fH, (GDlMcAC) obj3, (PoseTrack_A9wpCYS) obj, YjE2wtb2, this.VqSO4Lt);
                break;
            default:
                ((Integer) obj2).intValue();
                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(this.VqSO4Lt | 1);
                EffectDef_mkhcLAB.ETXmI((String) obj4, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, (List) obj3, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ OF4w0o(List list, Object obj, dLG4I dlg4i, long j, long j2, xxxBs8 xxxbs8, int i, GDlMcAC gDlMcAC, int i2, int i3) {
        this.ETXmI = list;
        this.yzolvGg = obj;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.qLct9R1Ik = xxxbs8;
        this.AAWjF6fH = i;
        this.rj2oTU = gDlMcAC;
        this.QVd7WzeM = i2;
        this.VqSO4Lt = i3;
    }
}
