package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class l3YuaMdA6 implements ListIterator, ySPXLQfd {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public int ETXmI;
    public int QVd7WzeM;
    public final Object yzolvGg;

    public l3YuaMdA6(DataModel_ku1nCC8J ku1ncc8j, int i) {
        this.ADIKda = 3;
        this.yzolvGg = ku1ncc8j;
        this.AAWjF6fH = i - 1;
        this.QVd7WzeM = -1;
        this.ETXmI = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i2;
        int i3 = this.ADIKda;
        Object obj2 = this.yzolvGg;
        switch (i3) {
            case 0:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
            case 1:
                f6rOkeW();
                nqAHA nqaha = (nqAHA) obj2;
                int i4 = this.AAWjF6fH;
                this.AAWjF6fH = i4 + 1;
                nqaha.add(i4, obj);
                this.QVd7WzeM = -1;
                i = ((AbstractList) nqaha).modCount;
                this.ETXmI = i;
                return;
            case 2:
                whjgU();
                keVpa kevpa = (keVpa) obj2;
                int i5 = this.AAWjF6fH;
                this.AAWjF6fH = i5 + 1;
                kevpa.add(i5, obj);
                this.QVd7WzeM = -1;
                i2 = ((AbstractList) kevpa).modCount;
                this.ETXmI = i2;
                return;
            default:
                ezDzCv6();
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj2;
                ku1ncc8j.add(this.AAWjF6fH + 1, obj);
                this.QVd7WzeM = -1;
                this.AAWjF6fH++;
                this.ETXmI = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
                return;
        }
    }

    public void ezDzCv6() {
        if (ModelVideoImportPipeline.UhKhm3qDn((DataModel_ku1nCC8J) this.yzolvGg) == this.ETXmI) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    public void f6rOkeW() {
        int i;
        i = ((AbstractList) ((nqAHA) this.yzolvGg).yzolvGg).modCount;
        if (i == this.ETXmI) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.ADIKda;
        Object obj = this.yzolvGg;
        switch (i) {
            case 0:
                if (this.AAWjF6fH < this.ETXmI) {
                    break;
                }
                break;
            case 1:
                if (this.AAWjF6fH < ((nqAHA) obj).QVd7WzeM) {
                    break;
                }
                break;
            case 2:
                if (this.AAWjF6fH < ((keVpa) obj).AAWjF6fH) {
                    break;
                }
                break;
            default:
                if (this.AAWjF6fH < ((DataModel_ku1nCC8J) obj).size() - 1) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.ADIKda) {
            case 0:
                if (this.AAWjF6fH > this.QVd7WzeM) {
                }
                break;
            case 1:
                if (this.AAWjF6fH > 0) {
                }
                break;
            case 2:
                if (this.AAWjF6fH > 0) {
                }
                break;
            default:
                if (this.AAWjF6fH >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.ADIKda;
        Object obj = this.yzolvGg;
        switch (i) {
            case 0:
                V4v3QFHZ v4v3QFHZ = ((G0TDE) obj).ADIKda;
                int i2 = this.AAWjF6fH;
                this.AAWjF6fH = i2 + 1;
                Object l844Z = v4v3QFHZ.l844Z(i2);
                l844Z.getClass();
                return (WPeoRG) l844Z;
            case 1:
                f6rOkeW();
                int i3 = this.AAWjF6fH;
                nqAHA nqaha = (nqAHA) obj;
                if (i3 >= nqaha.QVd7WzeM) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                this.AAWjF6fH = i3 + 1;
                this.QVd7WzeM = i3;
                return nqaha.ADIKda[nqaha.AAWjF6fH + i3];
            case 2:
                whjgU();
                int i4 = this.AAWjF6fH;
                keVpa kevpa = (keVpa) obj;
                if (i4 >= kevpa.AAWjF6fH) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                this.AAWjF6fH = i4 + 1;
                this.QVd7WzeM = i4;
                return kevpa.ADIKda[i4];
            default:
                ezDzCv6();
                int i5 = this.AAWjF6fH + 1;
                this.QVd7WzeM = i5;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj;
                ModelVideoImportPipeline.u7AVZt5(i5, ku1ncc8j.size());
                Object obj2 = ku1ncc8j.get(i5);
                this.AAWjF6fH = i5;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.ADIKda) {
            case 0:
                return this.AAWjF6fH - this.QVd7WzeM;
            case 1:
                return this.AAWjF6fH;
            case 2:
                return this.AAWjF6fH;
            default:
                return this.AAWjF6fH + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.ADIKda;
        Object obj = this.yzolvGg;
        switch (i) {
            case 0:
                V4v3QFHZ v4v3QFHZ = ((G0TDE) obj).ADIKda;
                int i2 = this.AAWjF6fH - 1;
                this.AAWjF6fH = i2;
                Object l844Z = v4v3QFHZ.l844Z(i2);
                l844Z.getClass();
                return (WPeoRG) l844Z;
            case 1:
                f6rOkeW();
                int i3 = this.AAWjF6fH;
                if (i3 <= 0) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                int i4 = i3 - 1;
                this.AAWjF6fH = i4;
                this.QVd7WzeM = i4;
                nqAHA nqaha = (nqAHA) obj;
                return nqaha.ADIKda[nqaha.AAWjF6fH + i4];
            case 2:
                whjgU();
                int i5 = this.AAWjF6fH;
                if (i5 <= 0) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                int i6 = i5 - 1;
                this.AAWjF6fH = i6;
                this.QVd7WzeM = i6;
                return ((keVpa) obj).ADIKda[i6];
            default:
                ezDzCv6();
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj;
                ModelVideoImportPipeline.u7AVZt5(this.AAWjF6fH, ku1ncc8j.size());
                int i7 = this.AAWjF6fH;
                this.QVd7WzeM = i7;
                this.AAWjF6fH--;
                return ku1ncc8j.get(i7);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.ADIKda) {
            case 0:
                return (this.AAWjF6fH - this.QVd7WzeM) - 1;
            case 1:
                i = this.AAWjF6fH;
                break;
            case 2:
                i = this.AAWjF6fH;
                break;
            default:
                return this.AAWjF6fH;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i2;
        int i3 = this.ADIKda;
        Object obj = this.yzolvGg;
        switch (i3) {
            case 0:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
            case 1:
                nqAHA nqaha = (nqAHA) obj;
                f6rOkeW();
                int i4 = this.QVd7WzeM;
                if (i4 == -1) {
                    Analytics_xd5R7wH.UgSSdblux("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                nqaha.UgSSdblux(i4);
                this.AAWjF6fH = this.QVd7WzeM;
                this.QVd7WzeM = -1;
                i = ((AbstractList) nqaha).modCount;
                this.ETXmI = i;
                return;
            case 2:
                keVpa kevpa = (keVpa) obj;
                whjgU();
                int i5 = this.QVd7WzeM;
                if (i5 == -1) {
                    Analytics_xd5R7wH.UgSSdblux("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                kevpa.UgSSdblux(i5);
                this.AAWjF6fH = this.QVd7WzeM;
                this.QVd7WzeM = -1;
                i2 = ((AbstractList) kevpa).modCount;
                this.ETXmI = i2;
                return;
            default:
                ezDzCv6();
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj;
                ku1ncc8j.remove(this.QVd7WzeM);
                this.AAWjF6fH--;
                this.QVd7WzeM = -1;
                this.ETXmI = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
            case 1:
                f6rOkeW();
                int i2 = this.QVd7WzeM;
                if (i2 != -1) {
                    ((nqAHA) obj2).set(i2, obj);
                    return;
                } else {
                    Analytics_xd5R7wH.UgSSdblux("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                whjgU();
                int i3 = this.QVd7WzeM;
                if (i3 != -1) {
                    ((keVpa) obj2).set(i3, obj);
                    return;
                } else {
                    Analytics_xd5R7wH.UgSSdblux("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj2;
                ezDzCv6();
                int i4 = this.QVd7WzeM;
                if (i4 < 0) {
                    Analytics_xd5R7wH.UgSSdblux("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    ku1ncc8j.set(i4, obj);
                    this.ETXmI = ModelVideoImportPipeline.UhKhm3qDn(ku1ncc8j);
                    return;
                }
        }
    }

    public void whjgU() {
        int i;
        i = ((AbstractList) ((keVpa) this.yzolvGg)).modCount;
        if (i == this.ETXmI) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    public l3YuaMdA6(keVpa kevpa, int i) {
        int i2;
        this.ADIKda = 2;
        this.yzolvGg = kevpa;
        this.AAWjF6fH = i;
        this.QVd7WzeM = -1;
        i2 = ((AbstractList) kevpa).modCount;
        this.ETXmI = i2;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public l3YuaMdA6(G0TDE g0tde, int i, int i2) {
        this(g0tde, (i2 & 1) != 0 ? 0 : i, 0, g0tde.ADIKda.whjgU);
        this.ADIKda = 0;
    }

    public l3YuaMdA6(G0TDE g0tde, int i, int i2, int i3) {
        this.ADIKda = 0;
        this.yzolvGg = g0tde;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = i3;
    }

    public l3YuaMdA6(nqAHA nqaha, int i) {
        int i2;
        this.ADIKda = 1;
        this.yzolvGg = nqaha;
        this.AAWjF6fH = i;
        this.QVd7WzeM = -1;
        i2 = ((AbstractList) nqaha).modCount;
        this.ETXmI = i2;
    }
}
