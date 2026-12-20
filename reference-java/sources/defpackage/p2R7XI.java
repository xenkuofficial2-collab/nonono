package defpackage;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class p2R7XI {
    public final WorkMgr_xPpWBp f6rOkeW;

    public p2R7XI(WorkMgr_xPpWBp xppwbp) {
        this.f6rOkeW = xppwbp;
    }

    public static p2R7XI f6rOkeW() {
        Analytics_xAHeaZ whjgU = Analytics_xAHeaZ.whjgU();
        whjgU.f6rOkeW();
        p2R7XI p2r7xi = (p2R7XI) whjgU.ul9uLJUM.f6rOkeW(p2R7XI.class);
        if (p2r7xi != null) {
            return p2r7xi;
        }
        Analytics_hLre3N.HFMOOd6dn("FirebaseCrashlytics component Net_is not present.");
        return null;
    }

    public final void ezDzCv6(String str, String str2) {
        WorkMgr_xPpWBp xppwbp = this.f6rOkeW;
        ((oTeQW) ((UI_un0) xppwbp.LyrUgTu).AAWjF6fH).f6rOkeW(new eqYVbwT(1, xppwbp, str, str2));
    }

    public final void whjgU(Throwable th) {
        Map map = Collections.EMPTY_MAP;
        WorkMgr_xPpWBp xppwbp = this.f6rOkeW;
        ((oTeQW) ((UI_un0) xppwbp.LyrUgTu).AAWjF6fH).f6rOkeW(new Graphics_gSRIzyH7(xppwbp, th));
    }
}
