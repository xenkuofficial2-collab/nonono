package androidx.compose.ui.graphics;

import defpackage.S5IhT;
import defpackage.WPeoRG;
import defpackage.Yxwxy7kq;
import defpackage.dLG4I;
import defpackage.pGtTvCWjs;
import defpackage.ts0;

/* loaded from: classes.dex */
final class BlockGraphicsLayerElement extends pGtTvCWjs {
    public final dLG4I f6rOkeW;

    public BlockGraphicsLayerElement(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    @Override // defpackage.pGtTvCWjs
    public final void ADIKda(WPeoRG wPeoRG) {
        Yxwxy7kq yxwxy7kq = (Yxwxy7kq) wPeoRG;
        yxwxy7kq.LjzdkTaiR = this.f6rOkeW;
        S5IhT s5IhT = ts0.rinpGNjq6(yxwxy7kq, 2).kYyJL6z;
        if (s5IhT != null) {
            s5IhT.HumColm(yxwxy7kq.LjzdkTaiR, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlockGraphicsLayerElement) {
            return this.f6rOkeW == ((BlockGraphicsLayerElement) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.pGtTvCWjs
    public final WPeoRG pCMOplmOO() {
        return new Yxwxy7kq(this.f6rOkeW);
    }
}
