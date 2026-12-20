package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class nAWvZYE implements ldvGb, Iterable, ySPXLQfd {
    public final char AAWjF6fH;
    public final char ADIKda;
    public final int QVd7WzeM = 1;

    static {
        new nAWvZYE((char) 1, (char) 0);
    }

    public nAWvZYE(char c, char c2) {
        this.ADIKda = c;
        this.AAWjF6fH = (char) EffectDef_P7QN3tBz.efpUr(c, c2, 1);
    }

    @Override // defpackage.ldvGb
    public final Comparable UgSSdblux() {
        return Character.valueOf(this.ADIKda);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nAWvZYE)) {
            return false;
        }
        if (isEmpty() && ((nAWvZYE) obj).isEmpty()) {
            return true;
        }
        nAWvZYE nawvzye = (nAWvZYE) obj;
        return this.ADIKda == nawvzye.ADIKda && this.AAWjF6fH == nawvzye.AAWjF6fH;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.ADIKda * 31) + this.AAWjF6fH;
    }

    @Override // defpackage.ldvGb
    public final boolean isEmpty() {
        return EffectDef_kpF3wsvz.rDKpR1(this.ADIKda, this.AAWjF6fH) > 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new OO6ss(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM);
    }

    @Override // defpackage.ldvGb
    public final Comparable pCMOplmOO() {
        return Character.valueOf(this.AAWjF6fH);
    }

    public final String toString() {
        return this.ADIKda + ".." + this.AAWjF6fH;
    }
}
