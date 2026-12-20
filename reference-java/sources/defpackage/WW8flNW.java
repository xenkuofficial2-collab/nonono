package defpackage;

import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class WW8flNW implements vcdmTr {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I QVd7WzeM;

    public /* synthetic */ WW8flNW(int i, dLG4I dlg4i, List list) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = dlg4i;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        List list = this.AAWjF6fH;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = FIgRr.f6rOkeW;
        int i4 = 4;
        switch (i3) {
            case 0:
                j1UP3eec j1up3eec = (j1UP3eec) obj;
                int intValue = ((Number) obj2).intValue();
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = intValue2 | (a9wpCYS.HFMOOd6dn(j1up3eec) ? 4 : 2);
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= a9wpCYS.l844Z(intValue) ? 32 : 16;
                }
                if (!a9wpCYS.EdgpIq(i & 1, (i & Token.DOTDOT) != 146)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    yJVlCeuoc yjvlceuoc = (yJVlCeuoc) list.get(intValue);
                    a9wpCYS.rinpGNjq6(1838671997);
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj5) | a9wpCYS.HFMOOd6dn(yjvlceuoc);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn || NypfFTf == obj6) {
                        NypfFTf = new maZ14R(obj5, i4, yjvlceuoc);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    PoseTrack_sF1K1F.f6rOkeW(yjvlceuoc, (OeH2scV0n) NypfFTf, null, a9wpCYS, 0);
                    a9wpCYS.VqSO4Lt(false);
                    break;
                }
            default:
                Object obj7 = (elyh0W) obj;
                int intValue3 = ((Number) obj2).intValue();
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = intValue4 | (a9wpCYS2.HFMOOd6dn(obj7) ? 4 : 2);
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= a9wpCYS2.l844Z(intValue3) ? 32 : 16;
                }
                if (!a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    LHPC59I lhpc59i = (LHPC59I) list.get(intValue3);
                    a9wpCYS2.rinpGNjq6(-2037243691);
                    String str = lhpc59i.whjgU;
                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(obj5) | a9wpCYS2.HFMOOd6dn(lhpc59i);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf2 == obj6) {
                        NypfFTf2 = new maZ14R(obj5, 7, lhpc59i);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf2;
                    boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(lhpc59i);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn3 || NypfFTf3 == obj6) {
                        NypfFTf3 = new PoseTrack_hMEUaPL4p(6, lhpc59i);
                        a9wpCYS2.IlzY9q(NypfFTf3);
                    }
                    PoseTrack_rd08e8Krg.whjgU(str, oeH2scV0n, false, (HZG6iE9) NypfFTf3, a9wpCYS2, 0, 4);
                    a9wpCYS2.VqSO4Lt(false);
                    break;
                }
        }
        return rHta768t;
    }
}
