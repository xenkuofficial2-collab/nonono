package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public class mauqOA {
    public static final /* synthetic */ AtomicIntegerFieldUpdater whjgU = AtomicIntegerFieldUpdater.newUpdater(mauqOA.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public iDKvz[] f6rOkeW;

    public final void ezDzCv6(int i) {
        while (i > 0) {
            iDKvz[] idkvzArr = this.f6rOkeW;
            idkvzArr.getClass();
            int i2 = (i - 1) / 2;
            iDKvz idkvz = idkvzArr[i2];
            idkvz.getClass();
            iDKvz idkvz2 = idkvzArr[i];
            idkvz2.getClass();
            if (idkvz.compareTo(idkvz2) <= 0) {
                return;
            }
            ul9uLJUM(i, i2);
            i = i2;
        }
    }

    public final void f6rOkeW(iDKvz idkvz) {
        idkvz.ul9uLJUM((Zpwokw) this);
        iDKvz[] idkvzArr = this.f6rOkeW;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = whjgU;
        if (idkvzArr == null) {
            idkvzArr = new iDKvz[4];
            this.f6rOkeW = idkvzArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= idkvzArr.length) {
            idkvzArr = (iDKvz[]) Arrays.copyOf(idkvzArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.f6rOkeW = idkvzArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        idkvzArr[i] = idkvz;
        idkvz.AAWjF6fH = i;
        ezDzCv6(i);
    }

    public final void ul9uLJUM(int i, int i2) {
        iDKvz[] idkvzArr = this.f6rOkeW;
        idkvzArr.getClass();
        iDKvz idkvz = idkvzArr[i2];
        idkvz.getClass();
        iDKvz idkvz2 = idkvzArr[i];
        idkvz2.getClass();
        idkvzArr[i] = idkvz;
        idkvzArr[i2] = idkvz2;
        idkvz.AAWjF6fH = i;
        idkvz2.AAWjF6fH = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (UI_r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iDKvz whjgU(int i) {
        Object[] objArr = this.f6rOkeW;
        objArr.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = whjgU;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            ul9uLJUM(i, atomicIntegerFieldUpdater.get(this));
            int i2 = (i - 1) / 2;
            if (i > 0) {
                iDKvz idkvz = objArr[i];
                idkvz.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (idkvz.compareTo(obj) < 0) {
                    ul9uLJUM(i, i2);
                    ezDzCv6(i2);
                }
            }
            while (true) {
                int i3 = i * 2;
                int i4 = i3 + 1;
                if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f6rOkeW;
                objArr2.getClass();
                int i5 = i3 + 2;
                if (i5 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i5];
                    comparable.getClass();
                    Object obj2 = objArr2[i4];
                    obj2.getClass();
                }
                i5 = i4;
                Comparable comparable2 = objArr2[i];
                comparable2.getClass();
                Comparable comparable3 = objArr2[i5];
                comparable3.getClass();
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                ul9uLJUM(i, i5);
                i = i5;
            }
        }
        iDKvz idkvz2 = objArr[atomicIntegerFieldUpdater.get(this)];
        idkvz2.getClass();
        idkvz2.ul9uLJUM(null);
        idkvz2.AAWjF6fH = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return idkvz2;
    }
}
