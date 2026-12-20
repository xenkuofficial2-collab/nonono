package defpackage;

/* loaded from: classes.dex */
public final class xz7q6oA extends mRBNcgD {
    public final Object ETXmI;
    public final /* synthetic */ int QVd7WzeM = 1;

    public xz7q6oA(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.ETXmI = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.QVd7WzeM;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    int i2 = this.ADIKda;
                    this.ADIKda = i2 + 1;
                    break;
                }
            default:
                if (!hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.ADIKda++;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.QVd7WzeM;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                if (!hasPrevious()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    int i2 = this.ADIKda - 1;
                    this.ADIKda = i2;
                    break;
                }
            default:
                if (!hasPrevious()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.ADIKda--;
                    break;
                }
        }
        return null;
    }

    public xz7q6oA(int i, Object obj) {
        super(i, 1);
        this.ETXmI = obj;
    }
}
