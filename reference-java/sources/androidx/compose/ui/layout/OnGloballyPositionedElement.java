package androidx.compose.ui.layout;

import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.fDm3Hjz;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class OnGloballyPositionedElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;

    public OnGloballyPositionedElement(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((fDm3Hjz) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f6rOkeW == ((OnGloballyPositionedElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        fDm3Hjz fdm3hjz = new fDm3Hjz();
        fdm3hjz.LjzdkTaiR = this.f6rOkeW;
        return fdm3hjz;
    }
}
