package defpackage;

import android.graphics.Path;

/* loaded from: classes.dex */
public abstract class Z4fwu {
    public static final void ezDzCv6(String str) {
        throw new IllegalStateException(str);
    }

    public static final OEaAD f6rOkeW() {
        return new OEaAD(new Path());
    }

    public static final Path.Direction whjgU(GpxqdIf gpxqdIf) {
        int ordinal = gpxqdIf.ordinal();
        if (ordinal == 0) {
            return Path.Direction.CCW;
        }
        if (ordinal == 1) {
            return Path.Direction.CW;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }
}
