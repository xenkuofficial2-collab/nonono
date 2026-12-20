package androidx.compose.ui.layout;

import defpackage.SFfW0j8o;
import defpackage.WPeoRG;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class LayoutIdElement extends pGtTvCWjs {
    public final Object f6rOkeW;

    public LayoutIdElement(Object obj) {
        this.f6rOkeW = obj;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((SFfW0j8o) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && this.f6rOkeW.equals(((LayoutIdElement) obj).f6rOkeW);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        SFfW0j8o sFfW0j8o = new SFfW0j8o();
        sFfW0j8o.LjzdkTaiR = this.f6rOkeW;
        return sFfW0j8o;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f6rOkeW + ')';
    }
}
