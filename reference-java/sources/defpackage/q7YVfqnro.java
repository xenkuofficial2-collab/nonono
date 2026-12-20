package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class q7YVfqnro implements HZG6iE9 {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I ETXmI;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ int yzolvGg;

    public /* synthetic */ q7YVfqnro(String str, List list, int i, dLG4I dlg4i, int i2) {
        this.ADIKda = 2;
        this.QVd7WzeM = str;
        this.AAWjF6fH = list;
        this.yzolvGg = i;
        this.ETXmI = dlg4i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        int i2 = this.yzolvGg;
        dLG4I dlg4i = this.ETXmI;
        String str = this.QVd7WzeM;
        List list = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                EffectDef_lr.UgSSdblux(list, str, dlg4i, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                PoseTrack_QZskggy.l844Z(list, str, dlg4i, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                EffectDef_BglaSBzKQ.ezDzCv6(this.QVd7WzeM, this.AAWjF6fH, this.yzolvGg, this.ETXmI, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ q7YVfqnro(List list, String str, dLG4I dlg4i, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = list;
        this.QVd7WzeM = str;
        this.ETXmI = dlg4i;
        this.yzolvGg = i;
    }
}
