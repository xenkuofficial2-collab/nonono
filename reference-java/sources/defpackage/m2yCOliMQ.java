package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class m2yCOliMQ implements kmkB5Mu2w {
    public static final m2yCOliMQ AAWjF6fH = new m2yCOliMQ(0);
    public static final m2yCOliMQ QVd7WzeM = new m2yCOliMQ(1);
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ m2yCOliMQ(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.kmkB5Mu2w
    public final Object HFMOOd6dn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        int i3 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i4 = Token.CATCH;
        switch (i3) {
            case 0:
                NBD6W1 nbd6w1 = (NBD6W1) obj;
                HwvrvC6 hwvrvC6 = (HwvrvC6) obj2;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj4;
                int intValue = ((Number) obj5).intValue();
                if ((intValue & 6) == 0) {
                    i = intValue | ((intValue & 8) == 0 ? a9wpCYS.HFMOOd6dn(nbd6w1) : a9wpCYS.ADIKda(nbd6w1) ? 4 : 2);
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= (intValue & 64) == 0 ? a9wpCYS.HFMOOd6dn(hwvrvC6) : a9wpCYS.ADIKda(hwvrvC6) ? 32 : 16;
                }
                if ((intValue & 384) == 0) {
                    if (a9wpCYS.ADIKda(oeH2scV0n)) {
                        i4 = 256;
                    }
                    i |= i4;
                }
                if (!a9wpCYS.EdgpIq(i & 1, (i & 1171) != 1170)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_nYRA3r.ezDzCv6(nbd6w1, hwvrvC6, oeH2scV0n, a9wpCYS, i & 1022);
                    break;
                }
            default:
                NBD6W1 nbd6w12 = (NBD6W1) obj;
                HwvrvC6 hwvrvC62 = (HwvrvC6) obj2;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj3;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                int intValue2 = ((Number) obj5).intValue();
                if ((intValue2 & 6) == 0) {
                    i2 = intValue2 | ((intValue2 & 8) == 0 ? a9wpCYS2.HFMOOd6dn(nbd6w12) : a9wpCYS2.ADIKda(nbd6w12) ? 4 : 2);
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= (intValue2 & 64) == 0 ? a9wpCYS2.HFMOOd6dn(hwvrvC62) : a9wpCYS2.ADIKda(hwvrvC62) ? 32 : 16;
                }
                if ((intValue2 & 384) == 0) {
                    if (a9wpCYS2.ADIKda(oeH2scV0n2)) {
                        i4 = 256;
                    }
                    i2 |= i4;
                }
                if (!a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    PoseTrack_nYRA3r.ezDzCv6(nbd6w12, hwvrvC62, oeH2scV0n2, a9wpCYS2, i2 & 1022);
                    break;
                }
        }
        return rHta768t;
    }
}
