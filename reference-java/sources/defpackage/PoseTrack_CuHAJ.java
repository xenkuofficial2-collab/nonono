package defpackage;

import androidx.compose.foundation.layout.K1RHrz;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_CuHAJ implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ PoseTrack_CuHAJ(long j, String str, boolean Ads_z) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = j;
        this.ETXmI = str;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        long j = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.ETXmI;
        switch (i) {
            case 0:
                String str = (String) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(12);
                    if (!Ads_z) {
                        j = XcKdE5p6S.NypfFTf;
                    }
                    PoseTrack_SOH0xex.whjgU(str, null, j, kYyJL6z, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262122);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_mkhcLAB.v1apS(this.AAWjF6fH, (xxxBs8) obj3, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                NEY1uf nEY1uf = (NEY1uf) obj3;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    PKZt48 pKZt48 = Ads_z ? (PKZt48) MJlnE7.ul9uLJUM.getValue() : (PKZt48) MJlnE7.l844Z.getValue();
                    if (!nEY1uf.whjgU) {
                        j = XcKdE5p6S.NypfFTf;
                    } else if (!Ads_z) {
                        j = XcKdE5p6S.nxY6Wnl;
                    }
                    PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, XcKdE5p6S.pCMOplmOO), j, a9wpCYS2, 432, 0);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_CuHAJ(boolean Ads_z, xxxBs8 xxxbs8, long j, int i) {
        this.AAWjF6fH = Ads_z;
        this.ETXmI = xxxbs8;
        this.QVd7WzeM = j;
    }

    public /* synthetic */ PoseTrack_CuHAJ(boolean Ads_z, NEY1uf nEY1uf, long j) {
        this.AAWjF6fH = Ads_z;
        this.ETXmI = nEY1uf;
        this.QVd7WzeM = j;
    }
}
