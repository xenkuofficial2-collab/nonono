package androidx.compose.ui.semantics;

import defpackage.U1Z7Fe6Dz;
import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.pGtTvCWjs;
import defpackage.ve0l8Zy8R;
import defpackage.xxyQYym;

/* loaded from: classes.dex */
public final class AppendedSemanticsElement extends pGtTvCWjs implements U1Z7Fe6Dz {
    public final boolean f6rOkeW;
    public final dLG4I whjgU;

    public AppendedSemanticsElement(dLG4I dlg4i, boolean z) {
        this.f6rOkeW = z;
        this.whjgU = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        xxyQYym xxyqyym = (xxyQYym) wPeoRG;
        xxyqyym.LjzdkTaiR = this.f6rOkeW;
        xxyqyym.u7AVZt5 = this.whjgU;
    }

    @Override // defpackage.U1Z7Fe6Dz
    public final ve0l8Zy8R HFMOOd6dn() {
        ve0l8Zy8R ve0l8zy8r = new ve0l8Zy8R();
        ve0l8zy8r.QVd7WzeM = this.f6rOkeW;
        this.whjgU.invoke(ve0l8zy8r);
        return ve0l8zy8r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f6rOkeW == appendedSemanticsElement.f6rOkeW && this.whjgU == appendedSemanticsElement.whjgU;
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (Boolean.hashCode(this.f6rOkeW) * 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new xxyQYym(this.whjgU, this.f6rOkeW, false);
    }
}
