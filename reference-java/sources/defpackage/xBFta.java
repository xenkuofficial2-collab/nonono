package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class xBFta implements Iterator, ySPXLQfd {
    public Object AAWjF6fH;
    public int ADIKda;

    public abstract void f6rOkeW();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.ADIKda;
        if (i == 0) {
            this.ADIKda = 3;
            f6rOkeW();
            return this.ADIKda == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        Analytics_hLre3N.wZgCypW("hasNext called when the iterator Net_is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.ADIKda;
        if (i == 1) {
            this.ADIKda = 0;
            return this.AAWjF6fH;
        }
        if (i != 2) {
            this.ADIKda = 3;
            f6rOkeW();
            if (this.ADIKda == 1) {
                this.ADIKda = 0;
                return this.AAWjF6fH;
            }
        }
        Analytics_hLre3N.yzolvGg();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }
}
