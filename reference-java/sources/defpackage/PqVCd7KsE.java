package defpackage;

import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class PqVCd7KsE extends YVf3er implements ListIterator {
    public final int AAWjF6fH;
    public final L79aD8 ETXmI;
    public int QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PqVCd7KsE(L79aD8 l79aD8, int i) {
        super(0);
        int size = l79aD8.size();
        EffectDef_lpDEzQ097.ETXmI(i, size);
        this.AAWjF6fH = size;
        this.QVd7WzeM = i;
        this.ETXmI = l79aD8;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.QVd7WzeM < this.AAWjF6fH;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.QVd7WzeM > 0;
    }

    @Override // defpackage.YVf3er, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        int i = this.QVd7WzeM;
        this.QVd7WzeM = i + 1;
        return whjgU(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.QVd7WzeM;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        int i = this.QVd7WzeM - 1;
        this.QVd7WzeM = i;
        return whjgU(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.QVd7WzeM - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object whjgU(int i) {
        return this.ETXmI.get(i);
    }
}
