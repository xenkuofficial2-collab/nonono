package defpackage;

import java.Ads_io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes2.dex */
public final class fu implements Map, Serializable {
    public static final fu wZgCypW = new fu(0, null, new Object[0]);
    public transient bt AAWjF6fH;
    public transient ps ADIKda;
    public final transient Object ETXmI;
    public final transient int LyrUgTu;
    public transient qt QVd7WzeM;
    public final transient Object[] yzolvGg;

    public fu(int i, Object obj, Object[] objArr) {
        this.ETXmI = obj;
        this.yzolvGg = objArr;
        this.LyrUgTu = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x019e  */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fu f6rOkeW(int i, Object[] objArr, WorkMgr_w0 w0Var) {
        boolean Ads_z;
        int i2;
        char c;
        Object obj;
        char c2;
        short[] sArr;
        boolean z2;
        int i3;
        ?? r16;
        boolean z3;
        boolean Ads_z4;
        int i4 = i;
        Object[] objArr2 = objArr;
        if (i4 == 0) {
            return wZgCypW;
        }
        Object obj2 = null;
        boolean z5 = false;
        int i5 = 1;
        if (i4 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new fu(1, null, objArr2);
        }
        PoseTrack_qaKvrPKX.j8bBm6Bc(i4, objArr2.length >> 1);
        int wZgCypW2 = ip.wZgCypW(i4);
        char c3 = 2;
        if (i4 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            Ads_z4 = false;
            i4 = 1;
            i2 = 1;
        } else {
            int i6 = wZgCypW2 - 1;
            if (wZgCypW2 <= 128) {
                byte[] bArr = new byte[wZgCypW2];
                Arrays.fill(bArr, (byte) -1);
                int i7 = 0;
                int Ads_i8 = 0;
                while (i7 < i4) {
                    int UI_i9 = Ads_i8 + Ads_i8;
                    int i10 = i7 + i7;
                    Object obj3 = objArr2[i10];
                    Objects.requireNonNull(obj3);
                    Object obj4 = objArr2[i10 ^ i5];
                    Objects.requireNonNull(obj4);
                    int LjzdkTaiR = UI_s6jImW7A.LjzdkTaiR(obj3.hashCode());
                    while (true) {
                        int i11 = LjzdkTaiR & i6;
                        z2 = z5;
                        i3 = i5;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            bArr[i11] = (byte) UI_i9;
                            if (Ads_i8 < i7) {
                                objArr2[UI_i9] = obj3;
                                objArr2[UI_i9 ^ 1] = obj4;
                            }
                            Ads_i8++;
                        } else {
                            if (obj3.equals(objArr2[i12])) {
                                int i13 = i12 ^ 1;
                                Object obj5 = objArr2[i13];
                                Objects.requireNonNull(obj5);
                                an anVar = new an(obj3, obj4, obj5);
                                objArr2[i13] = obj4;
                                obj2 = anVar;
                                break;
                            }
                            LjzdkTaiR = i11 + 1;
                            z5 = z2;
                            i5 = i3;
                        }
                    }
                    i7++;
                    z5 = z2;
                    i5 = i3;
                }
                Ads_z = z5;
                i2 = i5;
                if (Ads_i8 == i4) {
                    obj2 = bArr;
                    Ads_z4 = Ads_z;
                } else {
                    sArr = new Object[3];
                    sArr[Ads_z ? 1 : 0] = bArr;
                    sArr[i2] = Integer.valueOf(Ads_i8);
                    sArr[2] = obj2;
                    obj2 = sArr;
                    Ads_z4 = Ads_z;
                }
            } else {
                Ads_z = false;
                i2 = 1;
                if (wZgCypW2 > 32768) {
                    int[] iArr = new int[wZgCypW2];
                    Arrays.fill(iArr, -1);
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < i4) {
                        int i16 = i15 + i15;
                        int i17 = i14 + i14;
                        Object obj6 = objArr2[i17];
                        Objects.requireNonNull(obj6);
                        Object obj7 = objArr2[i17 ^ 1];
                        Objects.requireNonNull(obj7);
                        int LjzdkTaiR2 = UI_s6jImW7A.LjzdkTaiR(obj6.hashCode());
                        while (true) {
                            int i18 = LjzdkTaiR2 & i6;
                            int i19 = iArr[i18];
                            if (i19 == -1) {
                                iArr[i18] = i16;
                                if (i15 < i14) {
                                    objArr2[i16] = obj6;
                                    objArr2[i16 ^ 1] = obj7;
                                }
                                i15++;
                                c2 = c3;
                            } else {
                                c2 = c3;
                                if (obj6.equals(objArr2[i19])) {
                                    int i20 = i19 ^ 1;
                                    Object obj8 = objArr2[i20];
                                    Objects.requireNonNull(obj8);
                                    an anVar2 = new an(obj6, obj7, obj8);
                                    objArr2[i20] = obj7;
                                    obj2 = anVar2;
                                    break;
                                }
                                LjzdkTaiR2 = i18 + 1;
                                c3 = c2;
                            }
                        }
                        i14++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i15 == i4) {
                        obj = iArr;
                        r16 = Ads_z;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i15);
                        objArr3[c] = obj2;
                        obj = objArr3;
                        r16 = Ads_z;
                    }
                    z3 = obj instanceof Object[];
                    Object obj9 = obj;
                    if (z3) {
                        Object[] objArr4 = (Object[]) obj;
                        an anVar3 = (an) objArr4[c];
                        if (w0Var == null) {
                            throw anVar3.f6rOkeW();
                        }
                        w0Var.ETXmI = anVar3;
                        Object obj10 = objArr4[r16];
                        int intValue = ((Integer) objArr4[i2]).intValue();
                        objArr2 = Arrays.copyOf(objArr2, intValue + intValue);
                        obj9 = obj10;
                        i4 = intValue;
                    }
                    return new fu(i4, obj9, objArr2);
                }
                sArr = new short[wZgCypW2];
                Arrays.fill(sArr, (short) -1);
                int DataModel_i21 = 0;
                for (int i22 = 0; i22 < i4; i22++) {
                    int i23 = DataModel_i21 + DataModel_i21;
                    int i24 = i22 + i22;
                    Object obj11 = objArr2[i24];
                    Objects.requireNonNull(obj11);
                    Object obj12 = objArr2[i24 ^ 1];
                    Objects.requireNonNull(obj12);
                    int LjzdkTaiR3 = UI_s6jImW7A.LjzdkTaiR(obj11.hashCode());
                    while (true) {
                        int i25 = LjzdkTaiR3 & i6;
                        char c4 = (char) sArr[i25];
                        if (c4 == 65535) {
                            sArr[i25] = (short) i23;
                            if (DataModel_i21 < i22) {
                                objArr2[i23] = obj11;
                                objArr2[i23 ^ 1] = obj12;
                            }
                            DataModel_i21++;
                        } else {
                            if (obj11.equals(objArr2[c4])) {
                                int i26 = c4 ^ 1;
                                Object obj13 = objArr2[i26];
                                Objects.requireNonNull(obj13);
                                an anVar4 = new an(obj11, obj12, obj13);
                                objArr2[i26] = obj12;
                                obj2 = anVar4;
                                break;
                            }
                            LjzdkTaiR3 = i25 + 1;
                        }
                    }
                }
                if (DataModel_i21 != i4) {
                    obj2 = new Object[]{sArr, Integer.valueOf(DataModel_i21), obj2};
                    Ads_z4 = Ads_z;
                }
                obj2 = sArr;
                Ads_z4 = Ads_z;
            }
        }
        c = 2;
        obj = obj2;
        r16 = Ads_z4;
        z3 = obj instanceof Object[];
        Object obj92 = obj;
        if (z3) {
        }
        return new fu(i4, obj92, objArr2);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        qt qtVar = this.QVd7WzeM;
        if (qtVar == null) {
            qtVar = new qt(this.yzolvGg, 1, this.LyrUgTu);
            this.QVd7WzeM = qtVar;
        }
        return qtVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ps psVar = this.ADIKda;
        if (psVar != null) {
            return psVar;
        }
        ps psVar2 = new ps(this, this.yzolvGg, this.LyrUgTu);
        this.ADIKda = psVar2;
        return psVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i = this.LyrUgTu;
            Object[] objArr = this.yzolvGg;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.ETXmI;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int LjzdkTaiR = UI_s6jImW7A.LjzdkTaiR(obj.hashCode());
                        while (true) {
                            int i2 = LjzdkTaiR & length;
                            int i3 = bArr[i2] & 255;
                            if (i3 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i3])) {
                                obj2 = objArr[i3 ^ 1];
                                break;
                            }
                            LjzdkTaiR = i2 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int LjzdkTaiR2 = UI_s6jImW7A.LjzdkTaiR(obj.hashCode());
                        while (true) {
                            int i4 = LjzdkTaiR2 & length2;
                            char c = (char) sArr[i4];
                            if (c == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c])) {
                                obj2 = objArr[c ^ 1];
                                break;
                            }
                            LjzdkTaiR2 = i4 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int LjzdkTaiR3 = UI_s6jImW7A.LjzdkTaiR(obj.hashCode());
                        while (true) {
                            int i5 = LjzdkTaiR3 & length3;
                            int i6 = iArr[i5];
                            if (i6 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i6])) {
                                obj2 = objArr[i6 ^ 1];
                                break;
                            }
                            LjzdkTaiR3 = i5 + 1;
                        }
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        ps psVar = this.ADIKda;
        if (psVar == null) {
            psVar = new ps(this, this.yzolvGg, this.LyrUgTu);
            this.ADIKda = psVar;
        }
        Iterator it = psVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        bt btVar = this.AAWjF6fH;
        if (btVar != null) {
            return btVar;
        }
        bt btVar2 = new bt(this, new qt(this.yzolvGg, 0, this.LyrUgTu));
        this.AAWjF6fH = btVar2;
        return btVar2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.LyrUgTu;
    }

    public final String toString() {
        int i = this.LyrUgTu;
        if (i < 0) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "size cannot be negative but was: "));
            return null;
        }
        StringBuilder sb = new StringBuilder((int) Math.min(i * 8, 1073741824L));
        sb.append('{');
        Iterator it = ((ps) entrySet()).iterator();
        boolean Ads_z = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!Ads_z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            Ads_z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        qt qtVar = this.QVd7WzeM;
        if (qtVar != null) {
            return qtVar;
        }
        qt qtVar2 = new qt(this.yzolvGg, 1, this.LyrUgTu);
        this.QVd7WzeM = qtVar2;
        return qtVar2;
    }
}
