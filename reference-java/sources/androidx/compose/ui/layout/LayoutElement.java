package androidx.compose.ui.layout;

import defpackage.GDlMcAC;
import defpackage.WPeoRG;
import defpackage.oP08X;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class LayoutElement extends pGtTvCWjs {
    public final GDlMcAC f6rOkeW;

    public LayoutElement(GDlMcAC gDlMcAC) {
        this.f6rOkeW = gDlMcAC;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((oP08X) wPeoRG).LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutElement) {
            return this.f6rOkeW == ((LayoutElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        oP08X op08x = new oP08X();
        op08x.LjzdkTaiR = this.f6rOkeW;
        return op08x;
    }
}
