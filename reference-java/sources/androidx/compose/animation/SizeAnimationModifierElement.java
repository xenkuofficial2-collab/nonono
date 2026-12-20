package androidx.compose.animation;

import defpackage.MxOrvpb7;
import defpackage.WPeoRG;
import defpackage.bjLJVUC;
import defpackage.dJrprtRJ;
import defpackage.pGtTvCWjs;
import defpackage.xrwK4I;

/* loaded from: classes.dex */
final class SizeAnimationModifierElement extends pGtTvCWjs {
    public final xrwK4I f6rOkeW;

    public SizeAnimationModifierElement(xrwK4I xrwk4i) {
        this.f6rOkeW = xrwk4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((bjLJVUC) wPeoRG).kYyJL6z = this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement) || !this.f6rOkeW.equals(((SizeAnimationModifierElement) obj).f6rOkeW)) {
            return false;
        }
        dJrprtRJ djrprtrj = MxOrvpb7.QVd7WzeM;
        return djrprtrj.equals(djrprtrj);
    }

    public final int hashCode() {
        return (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.f6rOkeW.hashCode() * 31)) * 31;
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new bjLJVUC(this.f6rOkeW);
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.f6rOkeW + ", alignment=" + MxOrvpb7.QVd7WzeM + ", finishedListener=null)";
    }
}
