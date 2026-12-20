package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.VerticalAlignElement;

/* loaded from: classes.dex */
public final class PoseTrack_JBDvxFC implements deoSURiQh {
    public static final PoseTrack_JBDvxFC f6rOkeW = new PoseTrack_JBDvxFC();

    @Override // defpackage.deoSURiQh
    public final xxxBs8 ezDzCv6(xxxBs8 xxxbs8, float f, boolean Ads_z) {
        if (f <= 0.0d) {
            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return xxxbs8.l844Z(new LayoutWeightElement(f, Ads_z));
    }

    @Override // defpackage.deoSURiQh
    public final xxxBs8 whjgU() {
        return new VerticalAlignElement();
    }
}
