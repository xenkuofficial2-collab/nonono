package defpackage;

import java.Ads_io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes2.dex */
public final class u31 implements Map, Serializable {
    public static final Object wZgCypW = new Object();
    public transient int[] AAWjF6fH;
    public transient Object ADIKda;
    public transient Object[] ETXmI;
    public transient int LyrUgTu;
    public transient Object[] QVd7WzeM;
    public transient int yzolvGg;

    public final Object AAWjF6fH(Object obj) {
        if (!ul9uLJUM()) {
            int HFMOOd6dn = HFMOOd6dn();
            Object obj2 = this.ADIKda;
            Objects.requireNonNull(obj2);
            int ABtCvv = EffectDef_sTjtLM2WD.ABtCvv(obj, null, HFMOOd6dn, obj2, f6rOkeW(), whjgU(), null);
            if (ABtCvv != -1) {
                Object obj3 = ezDzCv6()[ABtCvv];
                UgSSdblux(ABtCvv, HFMOOd6dn);
                this.LyrUgTu--;
                this.yzolvGg += 32;
                return obj3;
            }
        }
        return wZgCypW;
    }

    public final int ADIKda(Object obj) {
        if (ul9uLJUM()) {
            return -1;
        }
        int rGxYDgGQl = EffectDef_t4HKSl2w.rGxYDgGQl(obj);
        int HFMOOd6dn = HFMOOd6dn();
        Object obj2 = this.ADIKda;
        Objects.requireNonNull(obj2);
        int vnhhF08tq = EffectDef_sTjtLM2WD.vnhhF08tq(rGxYDgGQl & HFMOOd6dn, obj2);
        if (vnhhF08tq != 0) {
            int i = ~HFMOOd6dn;
            int i2 = rGxYDgGQl & i;
            do {
                int i3 = vnhhF08tq - 1;
                int i4 = f6rOkeW()[i3];
                if ((i4 & i) == i2 && Objects.equals(obj, whjgU()[i3])) {
                    return i3;
                }
                vnhhF08tq = i4 & HFMOOd6dn;
            } while (vnhhF08tq != 0);
        }
        return -1;
    }

    public final int HFMOOd6dn() {
        return (1 << (this.yzolvGg & 31)) - 1;
    }

    public final void UgSSdblux(int i, int i2) {
        Object obj = this.ADIKda;
        Objects.requireNonNull(obj);
        int[] f6rOkeW = f6rOkeW();
        Object[] whjgU = whjgU();
        Object[] ezDzCv6 = ezDzCv6();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            whjgU[i] = null;
            ezDzCv6[i] = null;
            f6rOkeW[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = whjgU[i3];
        whjgU[i] = obj2;
        ezDzCv6[i] = ezDzCv6[i3];
        whjgU[i3] = null;
        ezDzCv6[i3] = null;
        f6rOkeW[i] = f6rOkeW[i3];
        f6rOkeW[i3] = 0;
        int rGxYDgGQl = EffectDef_t4HKSl2w.rGxYDgGQl(obj2) & i2;
        int vnhhF08tq = EffectDef_sTjtLM2WD.vnhhF08tq(rGxYDgGQl, obj);
        if (vnhhF08tq == size) {
            EffectDef_sTjtLM2WD.EdgpIq(rGxYDgGQl, i4, obj);
            return;
        }
        while (true) {
            int i5 = vnhhF08tq - 1;
            int i6 = f6rOkeW[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                f6rOkeW[i5] = ((~i2) & i6) | (i4 & i2);
                return;
            }
            vnhhF08tq = i7;
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (ul9uLJUM()) {
            return;
        }
        this.yzolvGg += 32;
        Map l844Z = l844Z();
        if (l844Z != null) {
            this.yzolvGg = Math.min(Math.max(size(), 3), 1073741823);
            l844Z.clear();
            this.ADIKda = null;
            this.LyrUgTu = 0;
            return;
        }
        Arrays.fill(whjgU(), 0, this.LyrUgTu, (Object) null);
        Arrays.fill(ezDzCv6(), 0, this.LyrUgTu, (Object) null);
        Object obj = this.ADIKda;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(f6rOkeW(), 0, this.LyrUgTu, 0);
        this.LyrUgTu = 0;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        Map l844Z = l844Z();
        return l844Z != null ? l844Z.containsKey(obj) : ADIKda(obj) != -1;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Map l844Z = l844Z();
        if (l844Z != null) {
            return l844Z.containsValue(obj);
        }
        for (int i = 0; i < this.LyrUgTu; i++) {
            if (Objects.equals(obj, ezDzCv6()[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new s31(this, 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return EffectDef_BglaSBzKQ.DeqBrqJkz(obj, this);
    }

    public final Object[] ezDzCv6() {
        Object[] objArr = this.ETXmI;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] f6rOkeW() {
        int[] iArr = this.AAWjF6fH;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Map l844Z = l844Z();
        if (l844Z != null) {
            return l844Z.get(obj);
        }
        int ADIKda = ADIKda(obj);
        if (ADIKda == -1) {
            return null;
        }
        return ezDzCv6()[ADIKda];
    }

    @Override // java.util.Map
    public final int hashCode() {
        return new s31(this, 0).hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new s31(this, 1);
    }

    public final Map l844Z() {
        Object obj = this.ADIKda;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int pCMOplmOO(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object IexGxNR = EffectDef_sTjtLM2WD.IexGxNR(i2);
        if (i4 != 0) {
            EffectDef_sTjtLM2WD.EdgpIq(i3 & i5, i4 + 1, IexGxNR);
        }
        Object obj = this.ADIKda;
        Objects.requireNonNull(obj);
        int[] f6rOkeW = f6rOkeW();
        for (int i6 = 0; i6 <= i; i6++) {
            int vnhhF08tq = EffectDef_sTjtLM2WD.vnhhF08tq(i6, obj);
            while (vnhhF08tq != 0) {
                int i7 = vnhhF08tq - 1;
                int Ads_i8 = f6rOkeW[i7];
                int UI_i9 = ((~i) & Ads_i8) | i6;
                int i10 = UI_i9 & i5;
                int vnhhF08tq2 = EffectDef_sTjtLM2WD.vnhhF08tq(i10, IexGxNR);
                EffectDef_sTjtLM2WD.EdgpIq(i10, vnhhF08tq, IexGxNR);
                f6rOkeW[i7] = ((~i5) & UI_i9) | (vnhhF08tq2 & i5);
                vnhhF08tq = Ads_i8 & i;
            }
        }
        this.ADIKda = IexGxNR;
        this.yzolvGg = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.yzolvGg & (-32));
        return i5;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 32;
        if (ul9uLJUM()) {
            PoseTrack_ATPsxy9L.rinpGNjq6("Arrays already allocated", ul9uLJUM());
            int i3 = this.yzolvGg;
            int max = Math.max(i3 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.ADIKda = EffectDef_sTjtLM2WD.IexGxNR(max2);
            this.yzolvGg = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.yzolvGg & (-32));
            this.AAWjF6fH = new int[i3];
            this.QVd7WzeM = new Object[i3];
            this.ETXmI = new Object[i3];
        }
        Map l844Z = l844Z();
        if (l844Z != null) {
            return l844Z.put(obj, obj2);
        }
        int[] f6rOkeW = f6rOkeW();
        Object[] whjgU = whjgU();
        Object[] ezDzCv6 = ezDzCv6();
        int i4 = this.LyrUgTu;
        int i5 = i4 + 1;
        int rGxYDgGQl = EffectDef_t4HKSl2w.rGxYDgGQl(obj);
        int HFMOOd6dn = HFMOOd6dn();
        int i6 = rGxYDgGQl & HFMOOd6dn;
        Object obj3 = this.ADIKda;
        Objects.requireNonNull(obj3);
        int vnhhF08tq = EffectDef_sTjtLM2WD.vnhhF08tq(i6, obj3);
        if (vnhhF08tq == 0) {
            if (i5 > HFMOOd6dn) {
                HFMOOd6dn = pCMOplmOO(HFMOOd6dn, (HFMOOd6dn + 1) * (HFMOOd6dn < 32 ? 4 : 2), rGxYDgGQl, i4);
            } else {
                Object obj4 = this.ADIKda;
                Objects.requireNonNull(obj4);
                EffectDef_sTjtLM2WD.EdgpIq(i6, i5, obj4);
            }
            i = 1;
        } else {
            int i7 = ~HFMOOd6dn;
            int Ads_i8 = rGxYDgGQl & i7;
            int UI_i9 = 0;
            while (true) {
                int i10 = vnhhF08tq - 1;
                int i11 = f6rOkeW[i10];
                i = 1;
                int i12 = i11 & i7;
                int i13 = i2;
                if (i12 == Ads_i8 && Objects.equals(obj, whjgU[i10])) {
                    Object obj5 = ezDzCv6[i10];
                    ezDzCv6[i10] = obj2;
                    return obj5;
                }
                int i14 = i11 & HFMOOd6dn;
                int i15 = UI_i9 + 1;
                if (i14 != 0) {
                    vnhhF08tq = i14;
                    UI_i9 = i15;
                    i2 = i13;
                } else {
                    if (i15 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(HFMOOd6dn() + 1, 1.0f);
                        int i16 = isEmpty() ? -1 : 0;
                        while (i16 >= 0) {
                            linkedHashMap.put(whjgU()[i16], ezDzCv6()[i16]);
                            int i17 = i16 + 1;
                            i16 = i17 < this.LyrUgTu ? i17 : -1;
                        }
                        this.ADIKda = linkedHashMap;
                        this.AAWjF6fH = null;
                        this.QVd7WzeM = null;
                        this.ETXmI = null;
                        this.yzolvGg += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i5 > HFMOOd6dn) {
                        HFMOOd6dn = pCMOplmOO(HFMOOd6dn, (HFMOOd6dn < i13 ? 4 : 2) * (HFMOOd6dn + 1), rGxYDgGQl, i4);
                    } else {
                        f6rOkeW[i10] = (i5 & HFMOOd6dn) | i12;
                    }
                }
            }
        }
        int length = f6rOkeW().length;
        if (i5 > length) {
            int i18 = i;
            int min = Math.min(1073741823, (Math.max(i18, length >>> 1) + length) | i18);
            if (min != length) {
                this.AAWjF6fH = Arrays.copyOf(f6rOkeW(), min);
                this.QVd7WzeM = Arrays.copyOf(whjgU(), min);
                this.ETXmI = Arrays.copyOf(ezDzCv6(), min);
            }
        }
        f6rOkeW()[i4] = (~HFMOOd6dn) & rGxYDgGQl;
        whjgU()[i4] = obj;
        ezDzCv6()[i4] = obj2;
        this.LyrUgTu = i5;
        this.yzolvGg += 32;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Map l844Z = l844Z();
        if (l844Z != null) {
            return l844Z.remove(obj);
        }
        Object AAWjF6fH = AAWjF6fH(obj);
        if (AAWjF6fH == wZgCypW) {
            return null;
        }
        return AAWjF6fH;
    }

    @Override // java.util.Map
    public final int size() {
        Map l844Z = l844Z();
        return l844Z != null ? l844Z.size() : this.LyrUgTu;
    }

    public final String toString() {
        return EffectDef_BglaSBzKQ.vnhhF08tq(this);
    }

    public final boolean ul9uLJUM() {
        return this.ADIKda == null;
    }

    @Override // java.util.Map
    public final Collection values() {
        return new l31(1, this);
    }

    public final Object[] whjgU() {
        Object[] objArr = this.QVd7WzeM;
        Objects.requireNonNull(objArr);
        return objArr;
    }
}
