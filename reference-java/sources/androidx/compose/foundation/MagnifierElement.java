package androidx.compose.foundation;

import android.view.View;
import defpackage.FNca4Px;
import defpackage.RIs4oPKOG;
import defpackage.WPeoRG;
import defpackage.cJndfciT;
import defpackage.e2XuJ;
import defpackage.fiqUS;
import defpackage.kpF3wsvz;
import defpackage.lw0;
import defpackage.lwH0w;
import defpackage.mIliQjoMj;
import defpackage.ogtn1Z;
import defpackage.pGtTvCWjs;
import defpackage.ts0;
import defpackage.x81uH1X;
import defpackage.y2rNGlqb;
import defpackage.zoc2E;

/* loaded from: classes.dex */
public final class MagnifierElement extends pGtTvCWjs {
    public final ogtn1Z ezDzCv6;
    public final e2XuJ f6rOkeW;
    public final FNca4Px whjgU;

    public MagnifierElement(e2XuJ e2xuj, FNca4Px fNca4Px, ogtn1Z ogtn1z) {
        this.f6rOkeW = e2xuj;
        this.whjgU = fNca4Px;
        this.ezDzCv6 = ogtn1z;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        fiqUS fiqus = (fiqUS) wPeoRG;
        fiqus.getClass();
        ogtn1Z ogtn1z = fiqus.u7AVZt5;
        View view = fiqus.nccOKIk2y;
        RIs4oPKOG rIs4oPKOG = fiqus.efpUr;
        fiqus.LjzdkTaiR = this.f6rOkeW;
        fiqus.kYyJL6z = this.whjgU;
        ogtn1Z ogtn1z2 = this.ezDzCv6;
        fiqus.u7AVZt5 = ogtn1z2;
        View RJNeFuOXC = lw0.RJNeFuOXC(fiqus);
        RIs4oPKOG rIs4oPKOG2 = ts0.tGbU5au(fiqus).rDKpR1;
        if (fiqus.wG8XtF != null) {
            y2rNGlqb y2rnglqb = mIliQjoMj.f6rOkeW;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) && !ogtn1z2.f6rOkeW()) || !zoc2E.whjgU(Float.NaN, Float.NaN) || !zoc2E.whjgU(Float.NaN, Float.NaN) || !ogtn1z2.equals(ogtn1z) || !RJNeFuOXC.equals(view) || !kpF3wsvz.efpUr(rIs4oPKOG2, rIs4oPKOG)) {
                fiqus.tDwmhV29();
            }
        }
        fiqus.MknLd6D();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + cJndfciT.yzolvGg(lwH0w.whjgU(Float.NaN, lwH0w.whjgU(Float.NaN, x81uH1X.UgSSdblux(9205357640488583168L, cJndfciT.yzolvGg(lwH0w.whjgU(Float.NaN, this.f6rOkeW.hashCode() * 961, 31), 31, true), 31), 31), 31), 31, true)) * 31);
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new fiqUS(this.f6rOkeW, this.whjgU, this.ezDzCv6);
    }
}
