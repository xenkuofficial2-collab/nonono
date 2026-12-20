package androidx.compose.ui.draw;

import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.l1ghD0sf;
import defpackage.pGtTvCWjs;
import defpackage.zyF6k;

/* loaded from: classes.dex */
final class DrawWithCacheElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;

    public DrawWithCacheElement(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        zyF6k zyf6k = (zyF6k) wPeoRG;
        zyf6k.u7AVZt5 = this.f6rOkeW;
        zyf6k.SVzd8();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DrawWithCacheElement) {
            return this.f6rOkeW == ((DrawWithCacheElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new zyF6k(new l1ghD0sf(), this.f6rOkeW);
    }
}
