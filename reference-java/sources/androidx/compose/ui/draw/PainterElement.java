package androidx.compose.ui.draw;

import defpackage.WPeoRG;
import defpackage.YgFZlYP;
import defpackage.ZbzY8;
import defpackage.bMLWfak7N;
import defpackage.cJndfciT;
import defpackage.gGXc3OEx;
import defpackage.kpF3wsvz;
import defpackage.lwH0w;
import defpackage.nLLrn971;
import defpackage.pGtTvCWjs;
import defpackage.pI9VjHN;
import defpackage.pb3dsSK;
import defpackage.q6Jrxn;

/* loaded from: classes.dex */
final class PainterElement extends pGtTvCWjs {
    public final pb3dsSK ezDzCv6;
    public final bMLWfak7N f6rOkeW;
    public final pI9VjHN l844Z;
    public final float ul9uLJUM;
    public final nLLrn971 whjgU;

    public PainterElement(bMLWfak7N bmlwfak7n, nLLrn971 nllrn971, pb3dsSK pb3dssk, float f, pI9VjHN pi9vjhn) {
        this.f6rOkeW = bmlwfak7n;
        this.whjgU = nllrn971;
        this.ezDzCv6 = pb3dssk;
        this.ul9uLJUM = f;
        this.l844Z = pi9vjhn;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        YgFZlYP ygFZlYP = (YgFZlYP) wPeoRG;
        boolean z = ygFZlYP.kYyJL6z;
        bMLWfak7N bmlwfak7n = this.f6rOkeW;
        boolean z2 = (z && gGXc3OEx.f6rOkeW(ygFZlYP.LjzdkTaiR.ul9uLJUM(), bmlwfak7n.ul9uLJUM())) ? false : true;
        ygFZlYP.LjzdkTaiR = bmlwfak7n;
        ygFZlYP.kYyJL6z = true;
        ygFZlYP.u7AVZt5 = this.whjgU;
        ygFZlYP.nccOKIk2y = this.ezDzCv6;
        ygFZlYP.efpUr = this.ul9uLJUM;
        ygFZlYP.wG8XtF = this.l844Z;
        if (z2) {
            q6Jrxn.kYyJL6z(ygFZlYP);
        }
        ZbzY8.O6GpiiET(ygFZlYP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return kpF3wsvz.efpUr(this.f6rOkeW, painterElement.f6rOkeW) && kpF3wsvz.efpUr(this.whjgU, painterElement.whjgU) && kpF3wsvz.efpUr(this.ezDzCv6, painterElement.ezDzCv6) && Float.compare(this.ul9uLJUM, painterElement.ul9uLJUM) == 0 && kpF3wsvz.efpUr(this.l844Z, painterElement.l844Z);
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.ul9uLJUM, (this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + cJndfciT.yzolvGg(this.f6rOkeW.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        pI9VjHN pi9vjhn = this.l844Z;
        return whjgU + (pi9vjhn == null ? 0 : pi9vjhn.hashCode());
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        YgFZlYP ygFZlYP = new YgFZlYP();
        ygFZlYP.LjzdkTaiR = this.f6rOkeW;
        ygFZlYP.kYyJL6z = true;
        ygFZlYP.u7AVZt5 = this.whjgU;
        ygFZlYP.nccOKIk2y = this.ezDzCv6;
        ygFZlYP.efpUr = this.ul9uLJUM;
        ygFZlYP.wG8XtF = this.l844Z;
        return ygFZlYP;
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f6rOkeW + ", sizeToIntrinsics=true, alignment=" + this.whjgU + ", contentScale=" + this.ezDzCv6 + ", alpha=" + this.ul9uLJUM + ", colorFilter=" + this.l844Z + ')';
    }
}
