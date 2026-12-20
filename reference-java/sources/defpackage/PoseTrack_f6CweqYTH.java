package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import com.alluka.keyflawx.ui.ThemeColorManager;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_f6CweqYTH implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    public /* synthetic */ PoseTrack_f6CweqYTH(clnTCv2M clntcv2m, boolean Ads_z, boolean z2) {
        this.ETXmI = clntcv2m;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.ETXmI;
        boolean Ads_z = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                clnTCv2M clntcv2m = (clnTCv2M) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_kDhNd.f6rOkeW((PKZt48) jW6AA4Gg.whjgU.getValue(), clntcv2m.rUC2C(), K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 34.0f), !z2 ? XcKdE5p6S.NypfFTf : Ads_z ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : FLGa5.l844Z, a9wpCYS, 384, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                PoseTrack_qaKvrPKX.ezDzCv6(z2, Ads_z, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_f6CweqYTH(boolean Ads_z, boolean z2, dLG4I dlg4i, int i) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = dlg4i;
    }
}
