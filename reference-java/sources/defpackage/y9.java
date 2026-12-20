package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class y9 implements g9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;

    public y9(GLRender_OJUnVTXYQ oJUnVTXYQ) {
        Objects.requireNonNull(oJUnVTXYQ);
        this.AAWjF6fH = oJUnVTXYQ;
    }

    @Override // defpackage.g9
    public final void rinpGNjq6(boolean Ads_z) {
        switch (this.ADIKda) {
            case 0:
                GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.AAWjF6fH;
                if (!Ads_z) {
                    oJUnVTXYQ.v1apS();
                    break;
                } else {
                    oJUnVTXYQ.LjzdkTaiR();
                    break;
                }
            case 1:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wDcZsq)).booleanValue()) {
                    ((xq0) this.AAWjF6fH).f6rOkeW(Ads_z);
                    break;
                }
                break;
            default:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wDcZsq)).booleanValue()) {
                    ((er0) this.AAWjF6fH).ezDzCv6(Ads_z);
                    break;
                }
                break;
        }
    }

    public y9(xq0 xq0Var) {
        Objects.requireNonNull(xq0Var);
        this.AAWjF6fH = xq0Var;
    }

    public y9(er0 er0Var) {
        Objects.requireNonNull(er0Var);
        this.AAWjF6fH = er0Var;
    }
}
