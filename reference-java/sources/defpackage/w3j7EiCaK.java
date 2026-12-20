package defpackage;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class w3j7EiCaK extends i5UjmW {
    public final WindowInsetsAnimation l844Z;

    public w3j7EiCaK(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.l844Z = windowInsetsAnimation;
    }

    @Override // defpackage.i5UjmW
    public final int ezDzCv6() {
        int typeMask;
        typeMask = this.l844Z.getTypeMask();
        return typeMask;
    }

    @Override // defpackage.i5UjmW
    public final long f6rOkeW() {
        long durationMillis;
        durationMillis = this.l844Z.getDurationMillis();
        return durationMillis;
    }

    @Override // defpackage.i5UjmW
    public final void ul9uLJUM(float f) {
        this.l844Z.setFraction(f);
    }

    @Override // defpackage.i5UjmW
    public final float whjgU() {
        float interpolatedFraction;
        interpolatedFraction = this.l844Z.getInterpolatedFraction();
        return interpolatedFraction;
    }
}
