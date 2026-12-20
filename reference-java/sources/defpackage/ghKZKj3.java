package defpackage;

import com.alluka.keyflawx.RotoOpacitySliderHelper;

/* loaded from: classes.dex */
public final /* synthetic */ class ghKZKj3 implements GDlMcAC {
    public static l7wYZH sRotoModel;
    public static AssetMgmt_Yu0bm sViewModel;
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ DzgBfVgY QVd7WzeM;
    public final /* synthetic */ long yzolvGg;

    public /* synthetic */ ghKZKj3(int i, long j, long j2, DzgBfVgY dzgBfVgY) {
        this.ADIKda = 0;
        this.AAWjF6fH = i;
        this.ETXmI = j;
        this.yzolvGg = j2;
        this.QVd7WzeM = dzgBfVgY;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        l7wYZH l7wyzh;
        PoseTrack_A9wpCYS a9wpCYS;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                jmuqrVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS3.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                }
                if (!a9wpCYS3.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    int i3 = intValue;
                    long j = this.ETXmI;
                    long j2 = this.yzolvGg;
                    if (i2 == 1) {
                        a9wpCYS3.rinpGNjq6(-1938867127);
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, null, j, j2, null, null, null, null, a9wpCYS3, (i3 & 14) | 48, 120);
                        a9wpCYS3.VqSO4Lt(false);
                        break;
                    } else if (i2 == 2) {
                        a9wpCYS3.rinpGNjq6(-1938862799);
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, this.QVd7WzeM, j, j2, null, null, null, null, a9wpCYS3, i3 & 14, 120);
                        a9wpCYS3.VqSO4Lt(false);
                        break;
                    } else if (i2 != 3 || (l7wyzh = sRotoModel) == null || !l7wyzh.ul9uLJUM()) {
                        a9wpCYS3.rinpGNjq6(-1938858616);
                        a9wpCYS3.VqSO4Lt(false);
                        break;
                    } else {
                        a9wpCYS3.rinpGNjq6(558283161);
                        RotoOpacitySliderHelper.renderRotoSlider(sViewModel, a9wpCYS3, 0);
                        a9wpCYS3.VqSO4Lt(false);
                        break;
                    }
                }
                break;
            case 1:
                PoseTrack_jmuqr jmuqrVar2 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                jmuqrVar2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS4.HFMOOd6dn(jmuqrVar2) ? 4 : 2;
                }
                if (!a9wpCYS4.EdgpIq(intValue2 & 1, (intValue2 & 19) != 18)) {
                    a9wpCYS4.VIhQS3();
                    break;
                } else {
                    if (i2 == 0) {
                        a9wpCYS4.rinpGNjq6(-1641314446);
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar2, this.QVd7WzeM, this.ETXmI, this.yzolvGg, null, null, null, null, a9wpCYS4, intValue2 & 14, 120);
                        a9wpCYS = a9wpCYS4;
                    } else {
                        a9wpCYS = a9wpCYS4;
                        a9wpCYS.rinpGNjq6(-1647155745);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    break;
                }
            default:
                PoseTrack_jmuqr jmuqrVar3 = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                jmuqrVar3.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= a9wpCYS5.HFMOOd6dn(jmuqrVar3) ? 4 : 2;
                }
                if (!a9wpCYS5.EdgpIq(intValue3 & 1, (intValue3 & 19) != 18)) {
                    a9wpCYS5.VIhQS3();
                    break;
                } else {
                    if (i2 == 1) {
                        a9wpCYS5.rinpGNjq6(-1486217087);
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar3, this.QVd7WzeM, this.ETXmI, this.yzolvGg, null, null, null, null, a9wpCYS5, intValue3 & 14, 120);
                        a9wpCYS2 = a9wpCYS5;
                    } else {
                        a9wpCYS2 = a9wpCYS5;
                        a9wpCYS2.rinpGNjq6(1167306627);
                    }
                    a9wpCYS2.VqSO4Lt(false);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ ghKZKj3(int i, DzgBfVgY dzgBfVgY, long j, long j2, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i;
        this.QVd7WzeM = dzgBfVgY;
        this.ETXmI = j;
        this.yzolvGg = j2;
    }
}
