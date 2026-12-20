package androidx.compose.foundation.layout;

import defpackage.MPkTA3x;
import defpackage.WPeoRG;
import defpackage.lwH0w;
import defpackage.pGtTvCWjs;
import defpackage.qlmEYWn;
import defpackage.v5QFy;
import defpackage.zoc2E;

/* loaded from: classes.dex */
final class PaddingElement extends pGtTvCWjs {
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float ul9uLJUM;
    public final float whjgU;

    public PaddingElement(float f, float f2, float f3, float f4) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        boolean z = true;
        boolean z2 = (f >= MPkTA3x.ezDzCv6 || Float.isNaN(f)) & (f2 >= MPkTA3x.ezDzCv6 || Float.isNaN(f2)) & (f3 >= MPkTA3x.ezDzCv6 || Float.isNaN(f3));
        if (f4 < MPkTA3x.ezDzCv6 && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            v5QFy.f6rOkeW("Padding must be non-negative");
        }
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        qlmEYWn qlmeywn = (qlmEYWn) wPeoRG;
        qlmeywn.LjzdkTaiR = this.f6rOkeW;
        qlmeywn.kYyJL6z = this.whjgU;
        qlmeywn.u7AVZt5 = this.ezDzCv6;
        qlmeywn.nccOKIk2y = this.ul9uLJUM;
        qlmeywn.efpUr = true;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && zoc2E.whjgU(this.f6rOkeW, paddingElement.f6rOkeW) && zoc2E.whjgU(this.whjgU, paddingElement.whjgU) && zoc2E.whjgU(this.ezDzCv6, paddingElement.ezDzCv6) && zoc2E.whjgU(this.ul9uLJUM, paddingElement.ul9uLJUM);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        qlmEYWn qlmeywn = new qlmEYWn();
        qlmeywn.LjzdkTaiR = this.f6rOkeW;
        qlmeywn.kYyJL6z = this.whjgU;
        qlmeywn.u7AVZt5 = this.ezDzCv6;
        qlmeywn.nccOKIk2y = this.ul9uLJUM;
        qlmeywn.efpUr = true;
        return qlmeywn;
    }
}
