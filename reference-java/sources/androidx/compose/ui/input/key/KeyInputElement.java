package androidx.compose.ui.input.key;

import defpackage.W856yQD5A;
import defpackage.WPeoRG;
import defpackage.dLG4I;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class KeyInputElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;
    public final dLG4I whjgU;

    public KeyInputElement(dLG4I dlg4i, dLG4I dlg4i2) {
        this.f6rOkeW = dlg4i;
        this.whjgU = dlg4i2;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        W856yQD5A w856yQD5A = (W856yQD5A) wPeoRG;
        w856yQD5A.LjzdkTaiR = this.f6rOkeW;
        w856yQD5A.kYyJL6z = this.whjgU;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return this.f6rOkeW == keyInputElement.f6rOkeW && this.whjgU == keyInputElement.whjgU;
    }

    public final int hashCode() {
        dLG4I dlg4i = this.f6rOkeW;
        int hashCode = (dlg4i != null ? dlg4i.hashCode() : 0) * 31;
        dLG4I dlg4i2 = this.whjgU;
        return hashCode + (dlg4i2 != null ? dlg4i2.hashCode() : 0);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        W856yQD5A w856yQD5A = new W856yQD5A();
        w856yQD5A.LjzdkTaiR = this.f6rOkeW;
        w856yQD5A.kYyJL6z = this.whjgU;
        return w856yQD5A;
    }
}
