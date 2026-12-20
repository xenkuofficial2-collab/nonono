package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class DhQ3Ik implements GDlMcAC {
    public final /* synthetic */ DzgBfVgY AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ DhQ3Ik(int i, long j, long j2, DzgBfVgY dzgBfVgY) {
        this.ADIKda = i;
        this.AAWjF6fH = dzgBfVgY;
        this.QVd7WzeM = j;
        this.ETXmI = j2;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                boolean Ads_z = false;
                PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                jmuqrVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                }
                if ((intValue & 19) != 18) {
                    Ads_z = true;
                }
                if (!a9wpCYS.EdgpIq(intValue & 1, Ads_z)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, null, null, null, null, a9wpCYS, intValue & 14, 120);
                    break;
                }
            case 1:
                boolean z2 = false;
                PoseTrack_jmuqr jmuqrVar2 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                jmuqrVar2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS2.HFMOOd6dn(jmuqrVar2) ? 4 : 2;
                }
                if ((intValue2 & 19) != 18) {
                    z2 = true;
                }
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, z2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar2, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, null, null, null, null, a9wpCYS2, intValue2 & 14, 120);
                    break;
                }
            case 2:
                boolean z3 = false;
                PoseTrack_jmuqr jmuqrVar3 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                jmuqrVar3.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= a9wpCYS3.HFMOOd6dn(jmuqrVar3) ? 4 : 2;
                }
                if ((intValue3 & 19) != 18) {
                    z3 = true;
                }
                if (!a9wpCYS3.EdgpIq(intValue3 & 1, z3)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar3, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, null, null, null, null, a9wpCYS3, intValue3 & 14, 120);
                    break;
                }
            default:
                PoseTrack_jmuqr jmuqrVar4 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                jmuqrVar4.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= a9wpCYS4.HFMOOd6dn(jmuqrVar4) ? 4 : 2;
                }
                if (!a9wpCYS4.EdgpIq(intValue4 & 1, (intValue4 & 19) != 18)) {
                    a9wpCYS4.VIhQS3();
                    break;
                } else {
                    EffectDef_rFNUJbAal.l844Z(jmuqrVar4, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, null, null, null, null, a9wpCYS4, intValue4 & 14, 120);
                    break;
                }
        }
        return rHta768t;
    }
}
