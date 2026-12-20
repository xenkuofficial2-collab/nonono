package defpackage;

import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public class ZFJHZ41h {
    public Object[] AAWjF6fH;
    public int[] ADIKda;
    public int QVd7WzeM;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public ZFJHZ41h(ZFJHZ41h zFJHZ41h) {
        this(0);
        int i = zFJHZ41h.QVd7WzeM;
        whjgU(this.QVd7WzeM + i);
        if (this.QVd7WzeM != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(zFJHZ41h.UgSSdblux(i2), zFJHZ41h.ADIKda(i2));
            }
        } else if (i > 0) {
            vgE25n5N.EdgpIq(0, 0, i, zFJHZ41h.ADIKda, this.ADIKda);
            vgE25n5N.ABtCvv(0, 0, i << 1, zFJHZ41h.AAWjF6fH, this.AAWjF6fH);
            this.QVd7WzeM = i;
        }
    }

    public final Object ADIKda(int i) {
        boolean Ads_z = false;
        if (i >= 0 && i < this.QVd7WzeM) {
            Ads_z = true;
        }
        if (Ads_z) {
            return this.AAWjF6fH[(i << 1) + 1];
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final Object HFMOOd6dn(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.QVd7WzeM)) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.AAWjF6fH;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.ADIKda;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                vgE25n5N.EdgpIq(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.AAWjF6fH;
                vgE25n5N.ABtCvv(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.AAWjF6fH;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.ADIKda = Arrays.copyOf(iArr, i7);
            this.AAWjF6fH = Arrays.copyOf(this.AAWjF6fH, i7 << 1);
            if (i2 != this.QVd7WzeM) {
                Analytics_xd5R7wH.HFMOOd6dn();
                return null;
            }
            if (i > 0) {
                vgE25n5N.EdgpIq(0, 0, i, iArr, this.ADIKda);
                vgE25n5N.ABtCvv(0, 0, i3, objArr, this.AAWjF6fH);
            }
            if (i < i4) {
                int Ads_i8 = i + 1;
                vgE25n5N.EdgpIq(i, Ads_i8, i2, iArr, this.ADIKda);
                vgE25n5N.ABtCvv(i3, Ads_i8 << 1, i2 << 1, objArr, this.AAWjF6fH);
            }
        }
        if (i2 == this.QVd7WzeM) {
            this.QVd7WzeM = i4;
            return obj;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
        return null;
    }

    public final Object UgSSdblux(int i) {
        boolean Ads_z = false;
        if (i >= 0 && i < this.QVd7WzeM) {
            Ads_z = true;
        }
        if (Ads_z) {
            return this.AAWjF6fH[i << 1];
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final void clear() {
        if (this.QVd7WzeM > 0) {
            this.ADIKda = EffectDef_AzTh91e.HFMOOd6dn;
            this.AAWjF6fH = EffectDef_AzTh91e.ADIKda;
            this.QVd7WzeM = 0;
        }
        if (this.QVd7WzeM <= 0) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    public boolean containsKey(Object obj) {
        return ul9uLJUM(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return f6rOkeW(obj) >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof ZFJHZ41h) {
                int i = this.QVd7WzeM;
                if (i != ((ZFJHZ41h) obj).QVd7WzeM) {
                    return false;
                }
                ZFJHZ41h zFJHZ41h = (ZFJHZ41h) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object UgSSdblux = UgSSdblux(i2);
                    Object ADIKda = ADIKda(i2);
                    Object obj2 = zFJHZ41h.get(UgSSdblux);
                    if (ADIKda == null) {
                        if (obj2 != null || !zFJHZ41h.containsKey(UgSSdblux)) {
                            return false;
                        }
                    } else if (!ADIKda.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.QVd7WzeM != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.QVd7WzeM;
            for (int i4 = 0; i4 < i3; i4++) {
                Object UgSSdblux2 = UgSSdblux(i4);
                Object ADIKda2 = ADIKda(i4);
                Object obj3 = ((Map) obj).get(UgSSdblux2);
                if (ADIKda2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(UgSSdblux2)) {
                        return false;
                    }
                } else if (!ADIKda2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int ezDzCv6(int i, Object obj) {
        int i2 = this.QVd7WzeM;
        if (i2 == 0) {
            return -1;
        }
        int QVd7WzeM = EffectDef_AzTh91e.QVd7WzeM(this.ADIKda, i2, i);
        if (QVd7WzeM < 0 || EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[QVd7WzeM << 1])) {
            return QVd7WzeM;
        }
        int i3 = QVd7WzeM + 1;
        while (i3 < i2 && this.ADIKda[i3] == i) {
            if (EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = QVd7WzeM - 1; i4 >= 0 && this.ADIKda[i4] == i; i4--) {
            if (EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int f6rOkeW(Object obj) {
        int i = this.QVd7WzeM * 2;
        Object[] objArr = this.AAWjF6fH;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public Object get(Object obj) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM >= 0) {
            return this.AAWjF6fH[(ul9uLJUM << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int ul9uLJUM = ul9uLJUM(obj);
        return ul9uLJUM >= 0 ? this.AAWjF6fH[(ul9uLJUM << 1) + 1] : obj2;
    }

    public final int hashCode() {
        int[] iArr = this.ADIKda;
        Object[] objArr = this.AAWjF6fH;
        int i = this.QVd7WzeM;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final boolean isEmpty() {
        return this.QVd7WzeM <= 0;
    }

    public final int l844Z() {
        int i = this.QVd7WzeM;
        if (i == 0) {
            return -1;
        }
        int QVd7WzeM = EffectDef_AzTh91e.QVd7WzeM(this.ADIKda, i, 0);
        if (QVd7WzeM < 0 || this.AAWjF6fH[QVd7WzeM << 1] == null) {
            return QVd7WzeM;
        }
        int i2 = QVd7WzeM + 1;
        while (i2 < i && this.ADIKda[i2] == 0) {
            if (this.AAWjF6fH[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = QVd7WzeM - 1; i3 >= 0 && this.ADIKda[i3] == 0; i3--) {
            if (this.AAWjF6fH[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object pCMOplmOO(int i, Object obj) {
        boolean Ads_z = false;
        if (i >= 0 && i < this.QVd7WzeM) {
            Ads_z = true;
        }
        if (!Ads_z) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.AAWjF6fH;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.QVd7WzeM;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int ezDzCv6 = obj != null ? ezDzCv6(hashCode, obj) : l844Z();
        if (ezDzCv6 >= 0) {
            int i2 = (ezDzCv6 << 1) + 1;
            Object[] objArr = this.AAWjF6fH;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~ezDzCv6;
        int[] iArr = this.ADIKda;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.ADIKda = Arrays.copyOf(iArr, i4);
            this.AAWjF6fH = Arrays.copyOf(this.AAWjF6fH, i4 << 1);
            if (i != this.QVd7WzeM) {
                Analytics_xd5R7wH.HFMOOd6dn();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.ADIKda;
            int i5 = i3 + 1;
            vgE25n5N.EdgpIq(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.AAWjF6fH;
            vgE25n5N.ABtCvv(i5 << 1, i3 << 1, this.QVd7WzeM << 1, objArr2, objArr2);
        }
        int i6 = this.QVd7WzeM;
        if (i == i6) {
            int[] iArr3 = this.ADIKda;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.AAWjF6fH;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.QVd7WzeM = i6 + 1;
                return null;
            }
        }
        Analytics_xd5R7wH.HFMOOd6dn();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM < 0 || !EffectDef_kpF3wsvz.efpUr(obj2, ADIKda(ul9uLJUM))) {
            return false;
        }
        HFMOOd6dn(ul9uLJUM);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM < 0 || !EffectDef_kpF3wsvz.efpUr(obj2, ADIKda(ul9uLJUM))) {
            return false;
        }
        pCMOplmOO(ul9uLJUM, obj3);
        return true;
    }

    public final int size() {
        return this.QVd7WzeM;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.QVd7WzeM * 28);
        sb.append('{');
        int i = this.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object UgSSdblux = UgSSdblux(i2);
            if (UgSSdblux != sb) {
                sb.append(UgSSdblux);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object ADIKda = ADIKda(i2);
            if (ADIKda != sb) {
                sb.append(ADIKda);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final int ul9uLJUM(Object obj) {
        return obj == null ? l844Z() : ezDzCv6(obj.hashCode(), obj);
    }

    public final void whjgU(int i) {
        int i2 = this.QVd7WzeM;
        int[] iArr = this.ADIKda;
        if (iArr.length < i) {
            this.ADIKda = Arrays.copyOf(iArr, i);
            this.AAWjF6fH = Arrays.copyOf(this.AAWjF6fH, i * 2);
        }
        if (this.QVd7WzeM == i2) {
            return;
        }
        Analytics_xd5R7wH.HFMOOd6dn();
    }

    public Object remove(Object obj) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM >= 0) {
            return HFMOOd6dn(ul9uLJUM);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM >= 0) {
            return pCMOplmOO(ul9uLJUM, obj2);
        }
        return null;
    }

    public ZFJHZ41h(int i) {
        int[] iArr;
        Object[] objArr;
        if (i == 0) {
            iArr = EffectDef_AzTh91e.HFMOOd6dn;
        } else {
            iArr = new int[i];
        }
        this.ADIKda = iArr;
        if (i == 0) {
            objArr = EffectDef_AzTh91e.ADIKda;
        } else {
            objArr = new Object[i << 1];
        }
        this.AAWjF6fH = objArr;
    }
}
