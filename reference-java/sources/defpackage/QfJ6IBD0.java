package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class QfJ6IBD0 implements Iterator {
    public final /* synthetic */ Object ETXmI;
    public final int QVd7WzeM;
    public final /* synthetic */ int ADIKda = 1;
    public int AAWjF6fH = 0;

    public QfJ6IBD0(gn0 gn0Var) {
        this.ETXmI = gn0Var;
        this.QVd7WzeM = gn0Var.pCMOplmOO();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.ADIKda) {
            case 0:
                if (this.AAWjF6fH < this.QVd7WzeM) {
                }
                break;
            case 1:
                if (this.AAWjF6fH < this.QVd7WzeM) {
                }
                break;
            case 2:
                if (this.AAWjF6fH < this.QVd7WzeM) {
                }
                break;
            default:
                if (this.AAWjF6fH < this.QVd7WzeM) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.ADIKda;
        Object obj = this.ETXmI;
        int i2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                int i3 = this.AAWjF6fH;
                if (i3 >= i2) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.AAWjF6fH = i3 + 1;
                    break;
                }
            case 1:
                int i4 = this.AAWjF6fH;
                if (i4 >= i2) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.AAWjF6fH = i4 + 1;
                    break;
                }
            case 2:
                int i5 = this.AAWjF6fH;
                if (i5 >= i2) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.AAWjF6fH = i5 + 1;
                    break;
                }
            default:
                int i6 = this.AAWjF6fH;
                if (i6 >= i2) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.AAWjF6fH = i6 + 1;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ADIKda) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public QfJ6IBD0(xz1 xz1Var) {
        this.ETXmI = xz1Var;
        this.QVd7WzeM = xz1Var.pCMOplmOO();
    }

    public QfJ6IBD0(UG6npKp5 uG6npKp5) {
        this.ETXmI = uG6npKp5;
        this.QVd7WzeM = uG6npKp5.size();
    }

    public QfJ6IBD0(T7GWHzI t7GWHzI) {
        this.ETXmI = t7GWHzI;
        this.QVd7WzeM = t7GWHzI.size();
    }
}
