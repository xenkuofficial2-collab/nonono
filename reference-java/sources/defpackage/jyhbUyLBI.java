package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class jyhbUyLBI extends VDCmgC6Pk implements Iterator {
    public xuyhRKMr AAWjF6fH;
    public xuyhRKMr ADIKda;
    public final /* synthetic */ int QVd7WzeM;

    public jyhbUyLBI(xuyhRKMr xuyhrkmr, xuyhRKMr xuyhrkmr2, int i) {
        this.QVd7WzeM = i;
        this.ADIKda = xuyhrkmr2;
        this.AAWjF6fH = xuyhrkmr;
    }

    @Override // defpackage.VDCmgC6Pk
    public final void f6rOkeW(xuyhRKMr xuyhrkmr) {
        xuyhRKMr xuyhrkmr2;
        xuyhRKMr xuyhrkmr3 = null;
        if (this.ADIKda == xuyhrkmr && xuyhrkmr == this.AAWjF6fH) {
            this.AAWjF6fH = null;
            this.ADIKda = null;
        }
        xuyhRKMr xuyhrkmr4 = this.ADIKda;
        if (xuyhrkmr4 == xuyhrkmr) {
            switch (this.QVd7WzeM) {
                case 0:
                    xuyhrkmr2 = xuyhrkmr4.ETXmI;
                    break;
                default:
                    xuyhrkmr2 = xuyhrkmr4.QVd7WzeM;
                    break;
            }
            this.ADIKda = xuyhrkmr2;
        }
        xuyhRKMr xuyhrkmr5 = this.AAWjF6fH;
        if (xuyhrkmr5 == xuyhrkmr) {
            xuyhRKMr xuyhrkmr6 = this.ADIKda;
            if (xuyhrkmr5 != xuyhrkmr6 && xuyhrkmr6 != null) {
                xuyhrkmr3 = whjgU(xuyhrkmr5);
            }
            this.AAWjF6fH = xuyhrkmr3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.AAWjF6fH != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        xuyhRKMr xuyhrkmr = this.AAWjF6fH;
        xuyhRKMr xuyhrkmr2 = this.ADIKda;
        this.AAWjF6fH = (xuyhrkmr == xuyhrkmr2 || xuyhrkmr2 == null) ? null : whjgU(xuyhrkmr);
        return xuyhrkmr;
    }

    public final xuyhRKMr whjgU(xuyhRKMr xuyhrkmr) {
        switch (this.QVd7WzeM) {
            case 0:
                return xuyhrkmr.QVd7WzeM;
            default:
                return xuyhrkmr.ETXmI;
        }
    }
}
