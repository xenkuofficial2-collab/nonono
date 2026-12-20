package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class s7BVW implements aenmv2 {
    public final float f6rOkeW;

    public s7BVW(float f) {
        this.f6rOkeW = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s7BVW) && this.f6rOkeW == ((s7BVW) obj).f6rOkeW;
    }

    @Override // defpackage.aenmv2
    public final float f6rOkeW(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f6rOkeW;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f6rOkeW)});
    }
}
