package androidx.compose.ui.input.pointer;

import defpackage.JLJstn;
import defpackage.WPeoRG;
import defpackage.cJndfciT;
import defpackage.kpF3wsvz;
import defpackage.nOC8XYXN;
import defpackage.pGtTvCWjs;
import defpackage.yk;
import defpackage.zS8FvDHmq;

/* loaded from: classes.dex */
public final class StylusHoverIconModifierElement extends pGtTvCWjs {
    public final zS8FvDHmq f6rOkeW;

    public StylusHoverIconModifierElement(zS8FvDHmq zs8fvdhmq) {
        this.f6rOkeW = zs8fvdhmq;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        nOC8XYXN noc8xyxn = (nOC8XYXN) wPeoRG;
        JLJstn jLJstn = yk.ul9uLJUM;
        if (!kpF3wsvz.efpUr(noc8xyxn.kYyJL6z, jLJstn)) {
            noc8xyxn.kYyJL6z = jLJstn;
            if (noc8xyxn.u7AVZt5) {
                noc8xyxn.MknLd6D();
            }
        }
        noc8xyxn.LjzdkTaiR = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StylusHoverIconModifierElement)) {
            return false;
        }
        StylusHoverIconModifierElement stylusHoverIconModifierElement = (StylusHoverIconModifierElement) obj;
        JLJstn jLJstn = yk.ul9uLJUM;
        return jLJstn.equals(jLJstn) && kpF3wsvz.efpUr(this.f6rOkeW, stylusHoverIconModifierElement.f6rOkeW);
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg(1022 * 31, 31, false);
        zS8FvDHmq zs8fvdhmq = this.f6rOkeW;
        return yzolvGg + (zs8fvdhmq != null ? zs8fvdhmq.hashCode() : 0);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new nOC8XYXN(yk.ul9uLJUM, this.f6rOkeW);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + yk.ul9uLJUM + ", overrideDescendants=false, touchBoundsExpansion=" + this.f6rOkeW + ')';
    }
}
