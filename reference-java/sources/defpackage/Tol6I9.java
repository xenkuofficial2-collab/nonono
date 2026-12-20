package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Tol6I9 implements GDlMcAC {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Tol6I9(int i, dLG4I dlg4i, List list) {
        this.AAWjF6fH = i;
        this.QVd7WzeM = list;
        this.ETXmI = dlg4i;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.AAWjF6fH;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        switch (i) {
            case 0:
                List list = (List) obj5;
                dLG4I dlg4i = (dLG4I) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (!a9wpCYS.EdgpIq(1 & intValue, (intValue & 17) != 16)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_uQ1bq0.f6rOkeW(i2, 0, a9wpCYS, dlg4i, list);
                    break;
                }
            default:
                PoseTrack_I5TUgJER i5TUgJER = (PoseTrack_I5TUgJER) obj5;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= (intValue2 & 8) == 0 ? a9wpCYS2.HFMOOd6dn(obj) : a9wpCYS2.ADIKda(obj) ? 4 : 2;
                }
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 19) != 18)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    i5TUgJER.UgSSdblux(obj, Boolean.valueOf(EffectDef_kpF3wsvz.efpUr(obj, obj4)), Ag92vGOx1.f6rOkeW, Boolean.FALSE, a9wpCYS2, Integer.valueOf(((i2 >> 6) & 8) | 3456 | (intValue2 & 14)));
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ Tol6I9(PoseTrack_I5TUgJER i5TUgJER, Object obj, int i) {
        this.QVd7WzeM = i5TUgJER;
        this.ETXmI = obj;
        this.AAWjF6fH = i;
    }
}
