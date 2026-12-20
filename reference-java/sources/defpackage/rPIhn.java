package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class rPIhn implements KDFtU {
    public final ViewConfiguration f6rOkeW;

    public rPIhn(ViewConfiguration viewConfiguration) {
        this.f6rOkeW = viewConfiguration;
    }

    @Override // defpackage.KDFtU
    public final float HFMOOd6dn() {
        int scaledHandwritingGestureLineMargin;
        if (Build.VERSION.SDK_INT < 34) {
            return 16.0f;
        }
        scaledHandwritingGestureLineMargin = this.f6rOkeW.getScaledHandwritingGestureLineMargin();
        return scaledHandwritingGestureLineMargin;
    }

    @Override // defpackage.KDFtU
    public final float UgSSdblux() {
        return this.f6rOkeW.getScaledTouchSlop();
    }

    @Override // defpackage.KDFtU
    public final float ezDzCv6() {
        int scaledHandwritingSlop;
        if (Build.VERSION.SDK_INT < 34) {
            return 2.0f;
        }
        scaledHandwritingSlop = this.f6rOkeW.getScaledHandwritingSlop();
        return scaledHandwritingSlop;
    }

    @Override // defpackage.KDFtU
    public final long f6rOkeW() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.KDFtU
    public final float l844Z() {
        return this.f6rOkeW.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.KDFtU
    public final long whjgU() {
        return ViewConfiguration.getLongPressTimeout();
    }
}
