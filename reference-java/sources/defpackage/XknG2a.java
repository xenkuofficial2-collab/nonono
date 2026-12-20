package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class XknG2a implements Iterator, ySPXLQfd {
    public int AAWjF6fH;
    public Object[] ADIKda = QP2v47NP8.l844Z.ul9uLJUM;
    public int QVd7WzeM;

    public final void f6rOkeW(Object[] objArr, int i, int i2) {
        this.ADIKda = objArr;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.QVd7WzeM < this.AAWjF6fH;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }
}
