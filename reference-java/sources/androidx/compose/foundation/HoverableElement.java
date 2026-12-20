package androidx.compose.foundation;

import defpackage.WPeoRG;
import defpackage.fz3a4;
import defpackage.kpF3wsvz;
import defpackage.lthdR;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class HoverableElement extends pGtTvCWjs {
    public final fz3a4 f6rOkeW;

    public HoverableElement(fz3a4 fz3a4Var) {
        this.f6rOkeW = fz3a4Var;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        lthdR lthdr = (lthdR) wPeoRG;
        fz3a4 fz3a4Var = lthdr.LjzdkTaiR;
        fz3a4 fz3a4Var2 = this.f6rOkeW;
        if (kpF3wsvz.efpUr(fz3a4Var, fz3a4Var2)) {
            return;
        }
        lthdr.MknLd6D();
        lthdr.LjzdkTaiR = fz3a4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && kpF3wsvz.efpUr(((HoverableElement) obj).f6rOkeW, this.f6rOkeW);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() * 31;
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        lthdR lthdr = new lthdR();
        lthdr.LjzdkTaiR = this.f6rOkeW;
        return lthdr;
    }
}
