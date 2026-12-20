package androidx.compose.material3.internal;

import defpackage.HZG6iE9;
import defpackage.WPeoRG;
import defpackage.kpF3wsvz;
import defpackage.m2OfPOg7;
import defpackage.pGtTvCWjs;
import defpackage.xPpWBp;
import defpackage.xtuy1;

/* loaded from: classes.dex */
final class DraggableAnchorsElement<T> extends pGtTvCWjs {
    public final xPpWBp f6rOkeW;
    public final HZG6iE9 whjgU;

    public DraggableAnchorsElement(xPpWBp xppwbp, HZG6iE9 hZG6iE9) {
        this.f6rOkeW = xppwbp;
        this.whjgU = hZG6iE9;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        xtuy1 xtuy1Var = (xtuy1) wPeoRG;
        xtuy1Var.LjzdkTaiR = this.f6rOkeW;
        xtuy1Var.kYyJL6z = this.whjgU;
        xtuy1Var.u7AVZt5 = m2OfPOg7.ADIKda;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return kpF3wsvz.efpUr(this.f6rOkeW, draggableAnchorsElement.f6rOkeW) && this.whjgU == draggableAnchorsElement.whjgU;
    }

    public final int hashCode() {
        return m2OfPOg7.ADIKda.hashCode() + ((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        xtuy1 xtuy1Var = new xtuy1();
        xtuy1Var.LjzdkTaiR = this.f6rOkeW;
        xtuy1Var.kYyJL6z = this.whjgU;
        xtuy1Var.u7AVZt5 = m2OfPOg7.ADIKda;
        return xtuy1Var;
    }
}
