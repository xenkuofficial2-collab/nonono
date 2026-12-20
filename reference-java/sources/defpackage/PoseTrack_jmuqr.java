package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* loaded from: classes.dex */
public final class PoseTrack_jmuqr {
    public static final PoseTrack_jmuqr f6rOkeW = new PoseTrack_jmuqr();

    public final xxxBs8 f6rOkeW(xxxBs8 xxxbs8, float f, boolean Ads_z) {
        if (f <= 0.0d) {
            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return xxxbs8.l844Z(new LayoutWeightElement(f, Ads_z));
    }
}
