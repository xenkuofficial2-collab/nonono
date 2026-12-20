package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public abstract class n41 extends DataModel_b41 implements Set {
    public static final /* synthetic */ int QVd7WzeM = 0;
    public transient h41 AAWjF6fH;

    public static n41 K9OlLG(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        int length = objArr.length;
        int i = length + 6;
        Object[] objArr2 = new Object[i];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return O6GpiiET(i, objArr2);
    }

    public static n41 O6GpiiET(int i, Object... objArr) {
        if (i == 0) {
            return s51.qLct9R1Ik;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new o41(obj);
        }
        int VqSO4Lt = VqSO4Lt(i);
        Object[] objArr2 = new Object[VqSO4Lt];
        int i2 = VqSO4Lt - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            PoseTrack_Ws70Ncn.j8bBm6Bc(i5, obj2);
            int hashCode = obj2.hashCode();
            int VqSO4Lt2 = EffectDef_t4HKSl2w.VqSO4Lt(hashCode);
            while (true) {
                int i6 = VqSO4Lt2 & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    VqSO4Lt2++;
                }
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new o41(obj4);
        }
        if (VqSO4Lt(i4) < VqSO4Lt / 2) {
            return O6GpiiET(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new s51(i3, i2, i4, objArr, objArr2);
    }

    public static int VqSO4Lt(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            PoseTrack_ATPsxy9L.HyZdy("collection too large", max < 1073741824);
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    public static n41 qLct9R1Ik(Set set) {
        if ((set instanceof n41) && !(set instanceof SortedSet)) {
            n41 n41Var = (n41) set;
            if (!n41Var.LyrUgTu()) {
                return n41Var;
            }
        }
        Object[] array = set.toArray();
        return O6GpiiET(array.length, array);
    }

    public static m41 rGxYDgGQl(int i) {
        PoseTrack_WFQv2VwP.rDKpR1(i, "expectedSize");
        m41 m41Var = new m41(i);
        m41Var.ul9uLJUM = new Object[VqSO4Lt(i)];
        return m41Var;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n41) && (this instanceof s51) && (((n41) obj) instanceof s51) && hashCode() != obj.hashCode()) {
            return false;
        }
        return EffectDef_b7ZaW2Sr.v1apS(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return EffectDef_b7ZaW2Sr.qLct9R1Ik(this);
    }

    public h41 rj2oTU() {
        Object[] array = toArray(DataModel_b41.ADIKda);
        d41 d41Var = h41.AAWjF6fH;
        return h41.LjzdkTaiR(array.length, array);
    }

    @Override // defpackage.DataModel_b41
    public h41 yzolvGg() {
        h41 h41Var = this.AAWjF6fH;
        if (h41Var != null) {
            return h41Var;
        }
        h41 rj2oTU = rj2oTU();
        this.AAWjF6fH = rj2oTU;
        return rj2oTU;
    }
}
