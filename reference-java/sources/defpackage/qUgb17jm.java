package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class qUgb17jm implements HZG6iE9 {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ qUgb17jm(Object obj, Object obj2, Object obj3, long j, long j2, int i, int i2) {
        this.ADIKda = i2;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = obj3;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.ETXmI = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.ETXmI;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.yzolvGg;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                EffectDef_lr.whjgU((xVEesW2p7) obj4, this.LyrUgTu, (dLG4I) obj3, this.AAWjF6fH, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                break;
            default:
                ((Integer) obj2).getClass();
                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                EffectDef_wUzRf.pCMOplmOO((String) obj4, (ArrayList) this.LyrUgTu, (PKZt48) obj3, this.AAWjF6fH, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                break;
        }
        return rHta768t;
    }
}
