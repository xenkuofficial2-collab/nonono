package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class DF2obX7 extends bJD8g implements lQVkBCB, RandomAccess, jfAzlXYk {
    public static final DF2obX7 ETXmI = new DF2obX7(new boolean[0], 0, false);
    public boolean[] AAWjF6fH;
    public int QVd7WzeM;

    public DF2obX7(boolean[] zArr, int i, boolean Ads_z) {
        super(Ads_z);
        this.AAWjF6fH = zArr;
        this.QVd7WzeM = i;
    }

    @Override // defpackage.ySi0j
    public final ySi0j HFMOOd6dn(int i) {
        if (i >= this.QVd7WzeM) {
            return new DF2obX7(Arrays.copyOf(this.AAWjF6fH, i), this.QVd7WzeM, true);
        }
        Analytics_hLre3N.whjgU();
        return null;
    }

    public final void UgSSdblux(boolean Ads_z) {
        l844Z();
        int i = this.QVd7WzeM;
        boolean[] zArr = this.AAWjF6fH;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[x81uH1X.ezDzCv6(i, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.AAWjF6fH = zArr2;
        }
        boolean[] zArr3 = this.AAWjF6fH;
        int i2 = this.QVd7WzeM;
        this.QVd7WzeM = i2 + 1;
        zArr3[i2] = Ads_z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        l844Z();
        if (i < 0 || i > (i2 = this.QVd7WzeM)) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i, "Index:", ", Size:"), this.QVd7WzeM);
            return;
        }
        boolean[] zArr = this.AAWjF6fH;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[x81uH1X.ezDzCv6(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.AAWjF6fH, i, zArr2, i + 1, this.QVd7WzeM - i);
            this.AAWjF6fH = zArr2;
        }
        this.AAWjF6fH[i] = booleanValue;
        this.QVd7WzeM++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.bJD8g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        l844Z();
        Charset charset = piv5era.f6rOkeW;
        collection.getClass();
        if (!(collection instanceof DF2obX7)) {
            return super.addAll(collection);
        }
        DF2obX7 dF2obX7 = (DF2obX7) collection;
        int i = dF2obX7.QVd7WzeM;
        if (i == 0) {
            return false;
        }
        int i2 = this.QVd7WzeM;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.AAWjF6fH;
        if (i3 > zArr.length) {
            this.AAWjF6fH = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(dF2obX7.AAWjF6fH, 0, this.AAWjF6fH, this.QVd7WzeM, dF2obX7.QVd7WzeM);
        this.QVd7WzeM = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DF2obX7)) {
            return super.equals(obj);
        }
        DF2obX7 dF2obX7 = (DF2obX7) obj;
        if (this.QVd7WzeM != dF2obX7.QVd7WzeM) {
            return false;
        }
        boolean[] zArr = dF2obX7.AAWjF6fH;
        for (int i = 0; i < this.QVd7WzeM; i++) {
            if (this.AAWjF6fH[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        pCMOplmOO(i);
        return Boolean.valueOf(this.AAWjF6fH[i]);
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.QVd7WzeM; i2++) {
            int i3 = i * 31;
            boolean Ads_z = this.AAWjF6fH[i2];
            Charset charset = piv5era.f6rOkeW;
            i = i3 + (Ads_z ? 1231 : 1237);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = this.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.AAWjF6fH[i2] == booleanValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void pCMOplmOO(int i) {
        if (i < 0 || i >= this.QVd7WzeM) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i, "Index:", ", Size:"), this.QVd7WzeM);
        }
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        l844Z();
        pCMOplmOO(i);
        boolean[] zArr = this.AAWjF6fH;
        boolean Ads_z = zArr[i];
        if (i < this.QVd7WzeM - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.QVd7WzeM--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(Ads_z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        l844Z();
        if (i2 < i) {
            Analytics_xd5R7wH.pCMOplmOO("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.AAWjF6fH;
        System.arraycopy(zArr, i2, zArr, i, this.QVd7WzeM - i2);
        this.QVd7WzeM -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        l844Z();
        pCMOplmOO(i);
        boolean[] zArr = this.AAWjF6fH;
        boolean Ads_z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(Ads_z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.bJD8g, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        UgSSdblux(((Boolean) obj).booleanValue());
        return true;
    }
}
