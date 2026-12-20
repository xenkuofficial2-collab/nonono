package androidx.compose.ui.layout;

import defpackage.MKA2OqNGg;
import defpackage.UMFWM;
import defpackage.WPeoRG;
import defpackage.pGtTvCWjs;
import defpackage.ts0;
import defpackage.vIwlDUz;

/* loaded from: classes.dex */
final class RulerProviderModifierElement extends pGtTvCWjs {
    public final vIwlDUz f6rOkeW;

    public RulerProviderModifierElement(vIwlDUz viwlduz) {
        this.f6rOkeW = viwlduz;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        UMFWM umfwm = (UMFWM) wPeoRG;
        vIwlDUz viwlduz = umfwm.LjzdkTaiR;
        vIwlDUz viwlduz2 = this.f6rOkeW;
        if (viwlduz != viwlduz2) {
            umfwm.LjzdkTaiR = viwlduz2;
            MKA2OqNGg.Je7HgT(ts0.tGbU5au(umfwm), false, 7);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.f6rOkeW : null) == this.f6rOkeW;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new UMFWM(this.f6rOkeW);
    }
}
