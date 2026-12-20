package androidx.compose.foundation.layout;

import defpackage.WPeoRG;
import defpackage.bRCd2;
import defpackage.pGtTvCWjs;
import defpackage.zoc2E;

/* loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends pGtTvCWjs {
    public final float f6rOkeW;
    public final float whjgU;

    public UnspecifiedConstraintsElement(float f, float f2) {
        this.f6rOkeW = f;
        this.whjgU = f2;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        bRCd2 brcd2 = (bRCd2) wPeoRG;
        brcd2.LjzdkTaiR = this.f6rOkeW;
        brcd2.kYyJL6z = this.whjgU;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return zoc2E.whjgU(this.f6rOkeW, unspecifiedConstraintsElement.f6rOkeW) && zoc2E.whjgU(this.whjgU, unspecifiedConstraintsElement.whjgU);
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU) + (Float.hashCode(this.f6rOkeW) * 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        bRCd2 brcd2 = new bRCd2();
        brcd2.LjzdkTaiR = this.f6rOkeW;
        brcd2.kYyJL6z = this.whjgU;
        return brcd2;
    }
}
