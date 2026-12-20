package androidx.compose.foundation.lazy.layout;

import defpackage.LUdKpL;
import defpackage.WPeoRG;
import defpackage.kpF3wsvz;
import defpackage.mLnolHr;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends pGtTvCWjs {
    public final mLnolHr f6rOkeW;

    public TraversablePrefetchStateModifierElement(mLnolHr mlnolhr) {
        this.f6rOkeW = mlnolhr;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((LUdKpL) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && kpF3wsvz.efpUr(this.f6rOkeW, ((TraversablePrefetchStateModifierElement) obj).f6rOkeW);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        LUdKpL lUdKpL = new LUdKpL();
        lUdKpL.LjzdkTaiR = this.f6rOkeW;
        return lUdKpL;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f6rOkeW + ')';
    }
}
