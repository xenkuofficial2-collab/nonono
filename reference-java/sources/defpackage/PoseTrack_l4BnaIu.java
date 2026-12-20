package defpackage;

import androidx.compose.foundation.gestures.DraggableElement;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_l4BnaIu {
    public static final jL8WRDF f6rOkeW = new jL8WRDF(3, null, 0);
    public static final jL8WRDF whjgU = new jL8WRDF(3, null, 1);

    public static xxxBs8 f6rOkeW(xxxBs8 xxxbs8, GLtNW gLtNW, m2OfPOg7 m2ofpog7, boolean Ads_z, fz3a4 fz3a4Var, boolean z2, GDlMcAC gDlMcAC, boolean z3, int i) {
        if ((i & 4) != 0) {
            Ads_z = true;
        }
        boolean Ads_z4 = Ads_z;
        if ((i & 8) != 0) {
            fz3a4Var = null;
        }
        return xxxbs8.l844Z(new DraggableElement(gLtNW, m2ofpog7, Ads_z4, fz3a4Var, (i & 16) != 0 ? false : z2, f6rOkeW, (i & 64) != 0 ? whjgU : gDlMcAC, (i & Token.CATCH) != 0 ? false : z3));
    }
}
