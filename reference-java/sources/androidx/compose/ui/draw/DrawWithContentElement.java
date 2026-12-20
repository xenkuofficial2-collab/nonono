package androidx.compose.ui.draw;

import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.lbsCT1XN;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class DrawWithContentElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;

    public DrawWithContentElement(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((lbsCT1XN) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DrawWithContentElement) {
            return this.f6rOkeW == ((DrawWithContentElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        lbsCT1XN lbsct1xn = new lbsCT1XN();
        lbsct1xn.LjzdkTaiR = this.f6rOkeW;
        return lbsct1xn;
    }
}
