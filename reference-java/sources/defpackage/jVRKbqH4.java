package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class jVRKbqH4 implements vcdmTr {
    public final /* synthetic */ PoseTrack_I5TUgJER AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ jVRKbqH4(PoseTrack_I5TUgJER i5TUgJER, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = i5TUgJER;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_I5TUgJER i5TUgJER = this.AAWjF6fH;
        switch (i) {
            case 0:
                j1UP3eec j1up3eec = (j1UP3eec) obj;
                ((Number) obj2).intValue();
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj3;
                int intValue = ((Number) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.HFMOOd6dn(j1up3eec) ? 4 : 2;
                }
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & Token.RESERVED) != 130)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    i5TUgJER.whjgU(j1up3eec, a9wpCYS, Integer.valueOf(intValue & 14));
                    break;
                }
            default:
                elyh0W elyh0w = (elyh0W) obj;
                ((Number) obj2).intValue();
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= a9wpCYS2.HFMOOd6dn(elyh0w) ? 4 : 2;
                }
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & Token.RESERVED) != 130)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    i5TUgJER.whjgU(elyh0w, a9wpCYS2, Integer.valueOf(intValue2 & 14));
                    break;
                }
        }
        return rHta768t;
    }
}
