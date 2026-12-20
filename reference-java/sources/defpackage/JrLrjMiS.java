package defpackage;

import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public abstract class JrLrjMiS {
    public static final double ezDzCv6;
    public static final float f6rOkeW = ViewConfiguration.getScrollFriction();
    public static final double whjgU;

    static {
        double log = Math.log(0.78d) / Math.log(0.9d);
        whjgU = log;
        ezDzCv6 = log - 1.0d;
    }
}
