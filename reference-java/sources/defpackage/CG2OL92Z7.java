package defpackage;

import java.Ads_io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class CG2OL92Z7 implements Map, Serializable, NmmK3C {
    public static final CG2OL92Z7 v1apS;
    public Object[] AAWjF6fH;
    public Object[] ADIKda;
    public int[] ETXmI;
    public int K9OlLG;
    public int LyrUgTu;
    public boolean O6GpiiET;
    public int[] QVd7WzeM;
    public int VqSO4Lt;
    public OB8tk qLct9R1Ik;
    public OB8tk rGxYDgGQl;
    public unUAI rj2oTU;
    public int wZgCypW;
    public int yzolvGg;

    static {
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7(0);
        cg2ol92z7.O6GpiiET = true;
        v1apS = cg2ol92z7;
    }

    public CG2OL92Z7(int i) {
        if (i < 0) {
            Analytics_hLre3N.wZgCypW("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.ADIKda = objArr;
        this.AAWjF6fH = null;
        this.QVd7WzeM = iArr;
        this.ETXmI = new int[highestOneBit];
        this.yzolvGg = 2;
        this.LyrUgTu = 0;
        this.wZgCypW = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = UI_r6;
        r5.QVd7WzeM[r2] = r0;
        r2 = UI_r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AAWjF6fH(int i) {
        this.K9OlLG++;
        int i2 = 0;
        if (this.LyrUgTu > this.VqSO4Lt) {
            ul9uLJUM(false);
        }
        this.ETXmI = new int[i];
        this.wZgCypW = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.LyrUgTu) {
            int i3 = i2 + 1;
            int ADIKda = ADIKda(this.ADIKda[i2]);
            int i4 = this.yzolvGg;
            while (true) {
                int[] iArr = this.ETXmI;
                if (iArr[ADIKda] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    Analytics_xd5R7wH.UgSSdblux("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                ADIKda = ADIKda == 0 ? iArr.length - 1 : ADIKda - 1;
            }
        }
    }

    public final int ADIKda(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.wZgCypW;
    }

    public final int HFMOOd6dn(Object obj) {
        int ADIKda = ADIKda(obj);
        int i = this.yzolvGg;
        while (true) {
            int i2 = this.ETXmI[ADIKda];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (EffectDef_kpF3wsvz.efpUr(this.ADIKda[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            ADIKda = ADIKda == 0 ? this.ETXmI.length - 1 : ADIKda - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0022->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void QVd7WzeM(int i) {
        Object[] objArr = this.ADIKda;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.AAWjF6fH;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int i2 = this.QVd7WzeM[i];
        int i3 = this.yzolvGg * 2;
        int length = this.ETXmI.length / 2;
        if (i3 > length) {
            i3 = length;
        }
        int i4 = i3;
        int i5 = 0;
        int i6 = i2;
        while (true) {
            i2 = i2 == 0 ? this.ETXmI.length - 1 : i2 - 1;
            i5++;
            int i7 = this.yzolvGg;
            int[] iArr = this.ETXmI;
            if (i5 > i7) {
                iArr[i6] = 0;
                break;
            }
            int Ads_i8 = iArr[i2];
            if (Ads_i8 == 0) {
                iArr[i6] = 0;
                break;
            }
            if (Ads_i8 < 0) {
                iArr[i6] = -1;
            } else {
                int UI_i9 = Ads_i8 - 1;
                int ADIKda = ADIKda(this.ADIKda[UI_i9]) - i2;
                int[] iArr2 = this.ETXmI;
                if ((ADIKda & (iArr2.length - 1)) >= i5) {
                    iArr2[i6] = Ads_i8;
                    this.QVd7WzeM[UI_i9] = i6;
                }
                i4--;
                if (i4 >= 0) {
                    this.ETXmI[i6] = -1;
                    break;
                }
            }
            i6 = i2;
            i5 = 0;
            i4--;
            if (i4 >= 0) {
            }
        }
        this.QVd7WzeM[i] = -1;
        this.VqSO4Lt--;
        this.K9OlLG++;
    }

    public final void UgSSdblux(int i) {
        Object[] objArr = this.ADIKda;
        int length = objArr.length;
        int i2 = this.LyrUgTu;
        int i3 = length - i2;
        int i4 = i2 - this.VqSO4Lt;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            ul9uLJUM(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.ADIKda = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.AAWjF6fH;
            this.AAWjF6fH = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.QVd7WzeM = Arrays.copyOf(this.QVd7WzeM, i6);
            int highestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (highestOneBit > this.ETXmI.length) {
                AAWjF6fH(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        ezDzCv6();
        int i = this.LyrUgTu - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.QVd7WzeM;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.ETXmI[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        EffectDef_wMIEmhTEE.ZcicS(this.ADIKda, 0, this.LyrUgTu);
        Object[] objArr = this.AAWjF6fH;
        if (objArr != null) {
            EffectDef_wMIEmhTEE.ZcicS(objArr, 0, this.LyrUgTu);
        }
        this.VqSO4Lt = 0;
        this.LyrUgTu = 0;
        this.K9OlLG++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return HFMOOd6dn(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return pCMOplmOO(obj) >= 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        OB8tk oB8tk = this.rGxYDgGQl;
        if (oB8tk != null) {
            return oB8tk;
        }
        OB8tk oB8tk2 = new OB8tk(this, 0);
        this.rGxYDgGQl = oB8tk2;
        return oB8tk2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.VqSO4Lt == map.size() && l844Z(map.entrySet());
    }

    public final void ezDzCv6() {
        if (this.O6GpiiET) {
            Analytics_xd5R7wH.whjgU();
        }
    }

    public final int f6rOkeW(Object obj) {
        ezDzCv6();
        while (true) {
            int ADIKda = ADIKda(obj);
            int i = this.yzolvGg * 2;
            int length = this.ETXmI.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.ETXmI;
                int i3 = iArr[ADIKda];
                if (i3 <= 0) {
                    int i4 = this.LyrUgTu;
                    Object[] objArr = this.ADIKda;
                    if (i4 < objArr.length) {
                        int i5 = i4 + 1;
                        this.LyrUgTu = i5;
                        objArr[i4] = obj;
                        this.QVd7WzeM[i4] = ADIKda;
                        iArr[ADIKda] = i5;
                        this.VqSO4Lt++;
                        this.K9OlLG++;
                        if (i2 > this.yzolvGg) {
                            this.yzolvGg = i2;
                        }
                        return i4;
                    }
                    UgSSdblux(1);
                } else {
                    if (EffectDef_kpF3wsvz.efpUr(this.ADIKda[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        AAWjF6fH(this.ETXmI.length * 2);
                        break;
                    }
                    ADIKda = ADIKda == 0 ? this.ETXmI.length - 1 : ADIKda - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int HFMOOd6dn = HFMOOd6dn(obj);
        if (HFMOOd6dn < 0) {
            return null;
        }
        Object[] objArr = this.AAWjF6fH;
        objArr.getClass();
        return objArr[HFMOOd6dn];
    }

    @Override // java.util.Map
    public final int hashCode() {
        ViHxbYQi viHxbYQi = new ViHxbYQi(this, 0);
        int i = 0;
        while (viHxbYQi.hasNext()) {
            int i2 = viHxbYQi.ADIKda;
            CG2OL92Z7 cg2ol92z7 = (CG2OL92Z7) viHxbYQi.ETXmI;
            if (i2 >= cg2ol92z7.LyrUgTu) {
                Analytics_hLre3N.yzolvGg();
                return 0;
            }
            viHxbYQi.ADIKda = i2 + 1;
            viHxbYQi.AAWjF6fH = i2;
            Object obj = cg2ol92z7.ADIKda[i2];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = cg2ol92z7.AAWjF6fH;
            objArr.getClass();
            Object obj2 = objArr[viHxbYQi.AAWjF6fH];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            viHxbYQi.ezDzCv6();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.VqSO4Lt == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        OB8tk oB8tk = this.qLct9R1Ik;
        if (oB8tk != null) {
            return oB8tk;
        }
        OB8tk oB8tk2 = new OB8tk(this, 1);
        this.qLct9R1Ik = oB8tk2;
        return oB8tk2;
    }

    public final boolean l844Z(Collection collection) {
        boolean efpUr;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int HFMOOd6dn = HFMOOd6dn(entry.getKey());
                    if (HFMOOd6dn < 0) {
                        efpUr = false;
                    } else {
                        Object[] objArr = this.AAWjF6fH;
                        objArr.getClass();
                        efpUr = EffectDef_kpF3wsvz.efpUr(objArr[HFMOOd6dn], entry.getValue());
                    }
                    if (!efpUr) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final int pCMOplmOO(Object obj) {
        int i = this.LyrUgTu;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.QVd7WzeM[i] >= 0) {
                Object[] objArr = this.AAWjF6fH;
                objArr.getClass();
                if (EffectDef_kpF3wsvz.efpUr(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        ezDzCv6();
        int f6rOkeW = f6rOkeW(obj);
        Object[] objArr = this.AAWjF6fH;
        if (objArr == null) {
            int length = this.ADIKda.length;
            if (length < 0) {
                Analytics_hLre3N.wZgCypW("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.AAWjF6fH = objArr;
        }
        if (f6rOkeW >= 0) {
            objArr[f6rOkeW] = obj2;
            return null;
        }
        int i = (-f6rOkeW) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        ezDzCv6();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        UgSSdblux(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int f6rOkeW = f6rOkeW(entry.getKey());
            Object[] objArr = this.AAWjF6fH;
            if (objArr == null) {
                int length = this.ADIKda.length;
                if (length < 0) {
                    Analytics_hLre3N.wZgCypW("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.AAWjF6fH = objArr;
                }
            }
            if (f6rOkeW >= 0) {
                objArr[f6rOkeW] = entry.getValue();
            } else {
                int i = (-f6rOkeW) - 1;
                if (!EffectDef_kpF3wsvz.efpUr(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        ezDzCv6();
        int HFMOOd6dn = HFMOOd6dn(obj);
        if (HFMOOd6dn < 0) {
            return null;
        }
        Object[] objArr = this.AAWjF6fH;
        objArr.getClass();
        Object obj2 = objArr[HFMOOd6dn];
        QVd7WzeM(HFMOOd6dn);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.VqSO4Lt;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.VqSO4Lt * 3) + 2);
        sb.append("{");
        int i = 0;
        ViHxbYQi viHxbYQi = new ViHxbYQi(this, 0);
        while (viHxbYQi.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = viHxbYQi.ADIKda;
            CG2OL92Z7 cg2ol92z7 = (CG2OL92Z7) viHxbYQi.ETXmI;
            if (i2 >= cg2ol92z7.LyrUgTu) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            viHxbYQi.ADIKda = i2 + 1;
            viHxbYQi.AAWjF6fH = i2;
            Object obj = cg2ol92z7.ADIKda[i2];
            if (obj == cg2ol92z7) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = cg2ol92z7.AAWjF6fH;
            objArr.getClass();
            Object obj2 = objArr[viHxbYQi.AAWjF6fH];
            if (obj2 == cg2ol92z7) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            viHxbYQi.ezDzCv6();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    public final void ul9uLJUM(boolean Ads_z) {
        int i;
        Object[] objArr = this.AAWjF6fH;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.LyrUgTu;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.QVd7WzeM;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.ADIKda;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (Ads_z) {
                    iArr[i3] = i4;
                    this.ETXmI[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        EffectDef_wMIEmhTEE.ZcicS(this.ADIKda, i3, i);
        if (objArr != null) {
            EffectDef_wMIEmhTEE.ZcicS(objArr, i3, this.LyrUgTu);
        }
        this.LyrUgTu = i3;
    }

    @Override // java.util.Map
    public final Collection values() {
        unUAI unuai = this.rj2oTU;
        if (unuai != null) {
            return unuai;
        }
        unUAI unuai2 = new unUAI(0, this);
        this.rj2oTU = unuai2;
        return unuai2;
    }

    public final CG2OL92Z7 whjgU() {
        ezDzCv6();
        this.O6GpiiET = true;
        if (this.VqSO4Lt > 0) {
            return this;
        }
        CG2OL92Z7 cg2ol92z7 = v1apS;
        cg2ol92z7.getClass();
        return cg2ol92z7;
    }

    public CG2OL92Z7() {
        this(8);
    }
}
