package androidx.compose.foundation.layout;

import defpackage.MPkTA3x;
import defpackage.WPeoRG;
import defpackage.iCb8AHiE;
import defpackage.pGtTvCWjs;
import defpackage.v5QFy;

/* loaded from: classes.dex */
final class AspectRatioElement extends pGtTvCWjs {
    public final float f6rOkeW;

    public AspectRatioElement(float f) {
        this.f6rOkeW = f;
        if (f > MPkTA3x.ezDzCv6) {
            return;
        }
        v5QFy.f6rOkeW("aspectRatio " + f + " must be > 0");
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((iCb8AHiE) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null || this.f6rOkeW != aspectRatioElement.f6rOkeW) {
            return false;
        }
        ((AspectRatioElement) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.f6rOkeW) * 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        iCb8AHiE icb8ahie = new iCb8AHiE();
        icb8ahie.LjzdkTaiR = this.f6rOkeW;
        return icb8ahie;
    }
}
