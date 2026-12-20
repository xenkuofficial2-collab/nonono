package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class Om5cyfA implements GDlMcAC {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DzgBfVgY ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ Om5cyfA(int i, long j, long j2, DzgBfVgY dzgBfVgY) {
        this.ADIKda = i;
        this.ETXmI = dzgBfVgY;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DzgBfVgY dzgBfVgY = this.ETXmI;
        switch (i) {
            case 0:
                ZBJonTSW zBJonTSW = (ZBJonTSW) dzgBfVgY;
                PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                jmuqrVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                }
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar, zBJonTSW, this.AAWjF6fH, this.QVd7WzeM, null, null, null, null, a9wpCYS, intValue & 14, 120);
                    break;
                }
            default:
                UrnQF9PpA urnQF9PpA = (UrnQF9PpA) dzgBfVgY;
                PoseTrack_jmuqr jmuqrVar2 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                jmuqrVar2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS2.HFMOOd6dn(jmuqrVar2) ? 4 : 2;
                }
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 19) != 18)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar2, urnQF9PpA, this.AAWjF6fH, this.QVd7WzeM, null, null, null, null, a9wpCYS2, intValue2 & 14, 120);
                    break;
                }
        }
        return rHta768t;
    }
}
