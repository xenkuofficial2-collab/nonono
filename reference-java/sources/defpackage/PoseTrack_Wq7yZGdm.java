package defpackage;

import androidx.compose.foundation.lazy.layout.BJ6if9D7;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_Wq7yZGdm extends UI_wm1 {
    public final NJIyadCz AAWjF6fH;
    public final int ETXmI;
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ PoseTrack_SJR6O0 LyrUgTu;
    public final QshAU5w3 QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ int wZgCypW;
    public final /* synthetic */ QshAU5w3 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_Wq7yZGdm(NJIyadCz nJIyadCz, QshAU5w3 qshAU5w3, int i, PoseTrack_SJR6O0 sjr6o0, int i2, int i3, long j) {
        super(3);
        this.yzolvGg = qshAU5w3;
        this.LyrUgTu = sjr6o0;
        this.wZgCypW = i2;
        this.K9OlLG = i3;
        this.VqSO4Lt = j;
        this.AAWjF6fH = nJIyadCz;
        this.QVd7WzeM = qshAU5w3;
        this.ETXmI = i;
    }

    public final PoseTrack_LHyLa1wa zPZt4ZDH(int i, long j, int i2, int i3, int i4) {
        int ADIKda;
        NJIyadCz nJIyadCz = this.AAWjF6fH;
        Object ezDzCv6 = nJIyadCz.ezDzCv6(i);
        Object LjzdkTaiR = nJIyadCz.whjgU.LjzdkTaiR(i);
        List NUNRJ = NUNRJ(this.QVd7WzeM, i, j);
        if (uj7tU9.UgSSdblux(j)) {
            ADIKda = uj7tU9.AAWjF6fH(j);
        } else {
            if (!uj7tU9.l844Z(j)) {
                DpV6Uo.f6rOkeW("does not have fixed height");
            }
            ADIKda = uj7tU9.ADIKda(j);
        }
        bf7HG layoutDirection = this.yzolvGg.AAWjF6fH.getLayoutDirection();
        BJ6if9D7 bJ6if9D7 = this.LyrUgTu.yzolvGg;
        return new PoseTrack_LHyLa1wa(i, ezDzCv6, ADIKda, i4, layoutDirection, this.wZgCypW, this.K9OlLG, NUNRJ, this.VqSO4Lt, LjzdkTaiR, bJ6if9D7, j, i2, i3);
    }
}
