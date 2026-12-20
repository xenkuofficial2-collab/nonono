package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class yo7hO implements GDlMcAC {
    public final /* synthetic */ DataModel_TXEfk3 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ yo7hO(DataModel_TXEfk3 tXEfk3, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = tXEfk3;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_TXEfk3 tXEfk3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                str.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.HFMOOd6dn(str) ? 4 : 2;
                }
                int i2 = intValue;
                if (!a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    if (tXEfk3.ADIKda) {
                        a9wpCYS.rinpGNjq6(-1302464036);
                    } else {
                        a9wpCYS.rinpGNjq6(-1149650791);
                        Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rj2oTU, a9wpCYS, 384, 3);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    PoseTrack_hIZMnwM.ul9uLJUM(str, a9wpCYS, i2 & 14);
                    tXEfk3.ADIKda = false;
                    break;
                }
            default:
                String str2 = (String) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                str2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS2.HFMOOd6dn(str2) ? 4 : 2;
                }
                int i3 = intValue2;
                if (!a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    if (tXEfk3.ADIKda) {
                        a9wpCYS2.rinpGNjq6(-2083266983);
                    } else {
                        a9wpCYS2.rinpGNjq6(1874138076);
                        Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rj2oTU, a9wpCYS2, 384, 3);
                    }
                    a9wpCYS2.VqSO4Lt(false);
                    EffectDef_b7.pCMOplmOO(str2, a9wpCYS2, i3 & 14);
                    tXEfk3.ADIKda = false;
                    break;
                }
        }
        return rHta768t;
    }
}
