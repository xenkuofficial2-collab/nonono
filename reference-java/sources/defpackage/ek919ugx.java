package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ek919ugx extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ek919ugx(int i, Object obj) {
        super(2);
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    ((PoseTrack_UqI6Edatb) obj3).f6rOkeW(0, a9wpCYS);
                    break;
                } else {
                    a9wpCYS.VIhQS3();
                    break;
                }
            case 1:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                if (a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    if (NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = PoseTrack_b2K87u.wZgCypW;
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    Timeline_lEaEuxc.LyrUgTu(PoseTrack_JJERC.f6rOkeW(ag92vGOx1, false, (dLG4I) NypfFTf), (HZG6iE9) ((bcOBOeMNL) obj3).getValue(), a9wpCYS2, 0);
                    break;
                } else {
                    a9wpCYS2.VIhQS3();
                    break;
                }
            case 2:
                ((Number) obj2).intValue();
                ((UI_YNwxC7nU) obj3).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                break;
            case 3:
                xxxBs8 xxxbs8 = (xxxBs8) obj;
                xxxBs8 xxxbs82 = (ZKvxV) obj2;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj3;
                if (xxxbs82 instanceof wH2HD7w) {
                    GDlMcAC gDlMcAC = ((wH2HD7w) xxxbs82).f6rOkeW;
                    GLRender_Nah0nt.QVd7WzeM(3, gDlMcAC);
                    xxxbs82 = EffectDef_wMIEmhTEE.qKXwb9(a9wpCYS3, (xxxBs8) gDlMcAC.whjgU(ag92vGOx1, a9wpCYS3, 0));
                }
                break;
            case 4:
                ((Number) obj2).intValue();
                ((UI_fIxHN) obj3).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                break;
            case 5:
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Number) obj2).intValue();
                if (a9wpCYS4.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    List list = (List) obj3;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        HZG6iE9 hZG6iE9 = (HZG6iE9) list.get(i2);
                        int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                        msyZfDThs.whjgU.getClass();
                        PoseTrack_h3ukQ h3ukq = aeKBw8qF.ezDzCv6;
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.w1oFEcp8) {
                            a9wpCYS4.ETXmI(h3ukq);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi);
                        }
                        hZG6iE9.invoke(a9wpCYS4, 0);
                        a9wpCYS4.VqSO4Lt(true);
                    }
                    break;
                } else {
                    a9wpCYS4.VIhQS3();
                    break;
                }
                break;
            default:
                ((Number) obj2).intValue();
                ((PoseTrack_T9qRd) obj3).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ek919ugx(PoseTrack_UqI6Edatb uqI6Edatb, int i, int i2) {
        super(2);
        this.AAWjF6fH = i2;
        this.QVd7WzeM = uqI6Edatb;
    }
}
