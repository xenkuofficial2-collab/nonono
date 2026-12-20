package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class V4v3QFHZ {
    public NKoo5yoFF ezDzCv6;
    public Object[] f6rOkeW;
    public int whjgU;

    public V4v3QFHZ(int i) {
        this.f6rOkeW = i == 0 ? FInZ8.f6rOkeW : new Object[i];
    }

    public final Object AAWjF6fH(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.whjgU)) {
            yzolvGg(i);
            throw null;
        }
        Object[] objArr = this.f6rOkeW;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            vgE25n5N.ABtCvv(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.whjgU - 1;
        this.whjgU = i3;
        objArr[i3] = null;
        return obj;
    }

    public final boolean ADIKda(Object obj) {
        int UgSSdblux = UgSSdblux(obj);
        if (UgSSdblux < 0) {
            return false;
        }
        AAWjF6fH(UgSSdblux);
        return true;
    }

    public final void ETXmI(int i, Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        vgE25n5N.ABtCvv(0, 0, length, objArr, objArr2);
        this.f6rOkeW = objArr2;
    }

    public final boolean HFMOOd6dn() {
        return this.whjgU == 0;
    }

    public final void LyrUgTu(int i) {
        StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "Index ", " must be in 0..");
        VqSO4Lt.append(this.whjgU);
        throw new IndexOutOfBoundsException(VqSO4Lt.toString());
    }

    public final void QVd7WzeM(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.whjgU) || i2 < 0 || i2 > i3) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.qLct9R1Ik("Start (", ") and end (", i, ") must be in 0..", i2), this.whjgU);
            return;
        }
        if (i2 < i) {
            throw new IllegalArgumentException("Start (" + i + ") Net_is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.f6rOkeW;
                vgE25n5N.ABtCvv(i, i2, i3, objArr, objArr);
            }
            int i4 = this.whjgU;
            int i5 = i4 - (i2 - i);
            vgE25n5N.WfEYtijf(i5, i4, null, this.f6rOkeW);
            this.whjgU = i5;
        }
    }

    public final int UgSSdblux(Object obj) {
        Object[] objArr = this.f6rOkeW;
        int i = 0;
        if (obj == null) {
            int i2 = this.whjgU;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this.whjgU;
        while (i < i3) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof V4v3QFHZ) {
            V4v3QFHZ v4v3QFHZ = (V4v3QFHZ) obj;
            int i = v4v3QFHZ.whjgU;
            int i2 = this.whjgU;
            if (i == i2) {
                Object[] objArr = this.f6rOkeW;
                Object[] objArr2 = v4v3QFHZ.f6rOkeW;
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i2);
                int i3 = rinpGNjq6.ADIKda;
                int i4 = rinpGNjq6.AAWjF6fH;
                if (i3 > i4) {
                    return true;
                }
                while (EffectDef_kpF3wsvz.efpUr(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final void ezDzCv6() {
        vgE25n5N.WfEYtijf(0, this.whjgU, null, this.f6rOkeW);
        this.whjgU = 0;
    }

    public final void f6rOkeW(Object obj) {
        int i = this.whjgU + 1;
        Object[] objArr = this.f6rOkeW;
        if (objArr.length < i) {
            ETXmI(i, objArr);
        }
        Object[] objArr2 = this.f6rOkeW;
        int i2 = this.whjgU;
        objArr2[i2] = obj;
        this.whjgU = i2 + 1;
    }

    public final int hashCode() {
        Object[] objArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i2;
    }

    public final Object l844Z(int i) {
        if (i >= 0 && i < this.whjgU) {
            return this.f6rOkeW[i];
        }
        yzolvGg(i);
        throw null;
    }

    public final boolean pCMOplmOO() {
        return this.whjgU != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i2++;
        }
        return sb.toString();
    }

    public final Object ul9uLJUM() {
        if (!HFMOOd6dn()) {
            return this.f6rOkeW[0];
        }
        MLInfer_w0AmcI.rGxYDgGQl("ObjectList Net_is empty.");
        return null;
    }

    public final void whjgU(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i = this.whjgU;
        int size = list.size() + i;
        Object[] objArr = this.f6rOkeW;
        if (objArr.length < size) {
            ETXmI(size, objArr);
        }
        Object[] objArr2 = this.f6rOkeW;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.whjgU = list.size() + this.whjgU;
    }

    public final void yzolvGg(int i) {
        StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "Index ", " must be in 0..");
        VqSO4Lt.append(this.whjgU - 1);
        throw new IndexOutOfBoundsException(VqSO4Lt.toString());
    }

    public /* synthetic */ V4v3QFHZ() {
        this(16);
    }
}
