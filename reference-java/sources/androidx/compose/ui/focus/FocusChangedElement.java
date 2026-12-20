package androidx.compose.ui.focus;

import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.kzvxdYSQD;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class FocusChangedElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;

    public FocusChangedElement(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((kzvxdYSQD) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusChangedElement) {
            return this.f6rOkeW == ((FocusChangedElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        kzvxdYSQD kzvxdysqd = new kzvxdYSQD();
        kzvxdysqd.LjzdkTaiR = this.f6rOkeW;
        return kzvxdysqd;
    }
}
