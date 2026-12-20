package androidx.compose.foundation.text.contextmenu.modifier;

import defpackage.SLGfkW;
import defpackage.WPeoRG;
import defpackage.inlxaV;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class TextContextMenuGestureElement extends pGtTvCWjs {
    public final inlxaV f6rOkeW;

    public TextContextMenuGestureElement(inlxaV inlxav) {
        this.f6rOkeW = inlxav;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((SLGfkW) wPeoRG).u7AVZt5 = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextContextMenuGestureElement) {
            return this.f6rOkeW == ((TextContextMenuGestureElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new SLGfkW(this.f6rOkeW);
    }
}
