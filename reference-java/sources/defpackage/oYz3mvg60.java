package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class oYz3mvg60 {
    public i5UjmW f6rOkeW;

    public oYz3mvg60(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6rOkeW = new w3j7EiCaK(saBwNACiN.rGxYDgGQl(i, interpolator, j));
        } else {
            this.f6rOkeW = new UI_qJgh24dk(i, interpolator, j);
        }
    }
}
