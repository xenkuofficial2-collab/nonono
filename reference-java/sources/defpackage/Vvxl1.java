package defpackage;

/* loaded from: classes2.dex */
public final class Vvxl1 extends YVf3er {
    public final Object AAWjF6fH;
    public boolean QVd7WzeM;

    public Vvxl1(Object obj) {
        super(0);
        this.AAWjF6fH = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.QVd7WzeM;
    }

    @Override // defpackage.YVf3er, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (this.QVd7WzeM) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        this.QVd7WzeM = true;
        return this.AAWjF6fH;
    }
}
