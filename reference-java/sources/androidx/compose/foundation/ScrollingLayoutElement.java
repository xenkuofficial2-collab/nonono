package androidx.compose.foundation;

import defpackage.WPeoRG;
import defpackage.cJndfciT;
import defpackage.i54hsDt;
import defpackage.kpF3wsvz;
import defpackage.pGtTvCWjs;
import defpackage.uD8cVawc;

/* loaded from: classes.dex */
public final class ScrollingLayoutElement extends pGtTvCWjs {
    public final i54hsDt f6rOkeW;
    public final boolean whjgU;

    public ScrollingLayoutElement(i54hsDt i54hsdt, boolean z) {
        this.f6rOkeW = i54hsdt;
        this.whjgU = z;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        uD8cVawc ud8cvawc = (uD8cVawc) wPeoRG;
        ud8cvawc.LjzdkTaiR = this.f6rOkeW;
        ud8cvawc.kYyJL6z = this.whjgU;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return kpF3wsvz.efpUr(this.f6rOkeW, scrollingLayoutElement.f6rOkeW) && this.whjgU == scrollingLayoutElement.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + cJndfciT.yzolvGg(this.f6rOkeW.hashCode() * 31, 31, false);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        uD8cVawc ud8cvawc = new uD8cVawc();
        ud8cvawc.LjzdkTaiR = this.f6rOkeW;
        ud8cvawc.kYyJL6z = this.whjgU;
        return ud8cvawc;
    }
}
