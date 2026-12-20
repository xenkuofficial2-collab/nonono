package androidx.compose.ui.input.nestedscroll;

import defpackage.WHiAFgHTk;
import defpackage.WPeoRG;
import defpackage.XLz1l;
import defpackage.a3EWJHoo;
import defpackage.kpF3wsvz;
import defpackage.myIlNXjX8;
import defpackage.pGtTvCWjs;

/* loaded from: classes.dex */
final class NestedScrollElement extends pGtTvCWjs {
    public final myIlNXjX8 f6rOkeW;
    public final WHiAFgHTk whjgU;

    public NestedScrollElement(myIlNXjX8 myilnxjx8, WHiAFgHTk wHiAFgHTk) {
        this.f6rOkeW = myilnxjx8;
        this.whjgU = wHiAFgHTk;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        a3EWJHoo a3ewjhoo = (a3EWJHoo) wPeoRG;
        a3ewjhoo.LjzdkTaiR = this.f6rOkeW;
        WHiAFgHTk wHiAFgHTk = a3ewjhoo.kYyJL6z;
        if (wHiAFgHTk.f6rOkeW == a3ewjhoo) {
            wHiAFgHTk.f6rOkeW = null;
        }
        WHiAFgHTk wHiAFgHTk2 = this.whjgU;
        if (wHiAFgHTk2 == null) {
            a3ewjhoo.kYyJL6z = new WHiAFgHTk();
        } else if (wHiAFgHTk2 != wHiAFgHTk) {
            a3ewjhoo.kYyJL6z = wHiAFgHTk2;
        }
        if (a3ewjhoo.v1apS) {
            WHiAFgHTk wHiAFgHTk3 = a3ewjhoo.kYyJL6z;
            wHiAFgHTk3.f6rOkeW = a3ewjhoo;
            wHiAFgHTk3.whjgU = null;
            a3ewjhoo.u7AVZt5 = null;
            wHiAFgHTk3.ezDzCv6 = new XLz1l(12, a3ewjhoo);
            wHiAFgHTk3.ul9uLJUM = a3ewjhoo.Wfzx5PyIL();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return kpF3wsvz.efpUr(nestedScrollElement.f6rOkeW, this.f6rOkeW) && kpF3wsvz.efpUr(nestedScrollElement.whjgU, this.whjgU);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        WHiAFgHTk wHiAFgHTk = this.whjgU;
        return hashCode + (wHiAFgHTk != null ? wHiAFgHTk.hashCode() : 0);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new a3EWJHoo(this.f6rOkeW, this.whjgU);
    }
}
