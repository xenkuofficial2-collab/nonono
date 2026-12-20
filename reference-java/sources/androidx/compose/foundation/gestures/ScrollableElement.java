package androidx.compose.foundation.gestures;

import defpackage.BjKJWH;
import defpackage.LdR6VJ;
import defpackage.WPeoRG;
import defpackage.cJndfciT;
import defpackage.fz3a4;
import defpackage.kpF3wsvz;
import defpackage.m2OfPOg7;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class ScrollableElement extends pGtTvCWjs {
    public final boolean ezDzCv6;
    public final BjKJWH f6rOkeW;
    public final fz3a4 l844Z;
    public final boolean ul9uLJUM;
    public final m2OfPOg7 whjgU;

    public ScrollableElement(BjKJWH bjKJWH, m2OfPOg7 m2ofpog7, boolean z, boolean z2, fz3a4 fz3a4Var) {
        this.f6rOkeW = bjKJWH;
        this.whjgU = m2ofpog7;
        this.ezDzCv6 = z;
        this.ul9uLJUM = z2;
        this.l844Z = fz3a4Var;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        ((LdR6VJ) wPeoRG).mEMVIKn1G(null, null, null, this.l844Z, this.whjgU, this.f6rOkeW, this.ezDzCv6, this.ul9uLJUM);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return kpF3wsvz.efpUr(this.f6rOkeW, scrollableElement.f6rOkeW) && this.whjgU == scrollableElement.whjgU && this.ezDzCv6 == scrollableElement.ezDzCv6 && this.ul9uLJUM == scrollableElement.ul9uLJUM && kpF3wsvz.efpUr(this.l844Z, scrollableElement.l844Z);
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg(cJndfciT.yzolvGg((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 961, 31, this.ezDzCv6), 961, this.ul9uLJUM);
        fz3a4 fz3a4Var = this.l844Z;
        return (yzolvGg + (fz3a4Var != null ? fz3a4Var.hashCode() : 0)) * 31;
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new LdR6VJ(null, null, null, this.l844Z, this.whjgU, this.f6rOkeW, this.ezDzCv6, this.ul9uLJUM);
    }
}
