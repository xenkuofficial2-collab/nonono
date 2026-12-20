package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class ldnakUkT extends DoXrBk {
    public final Object[] AAWjF6fH;
    public final Object[] ADIKda;
    public final int ETXmI;
    public final int QVd7WzeM;

    public ldnakUkT(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.ADIKda = objArr;
        this.AAWjF6fH = objArr2;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
        if (!(l844Z() > 32)) {
            brlA9J.f6rOkeW("Trie-based persistent vector should have at least 33 elements, got " + l844Z());
        }
        int length = objArr2.length;
    }

    public static Object[] VqSO4Lt(Object[] objArr, int i, int i2, Object obj, g6 g6Var) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        if (i == 0) {
            Object[] copyOf = lfEweIeJ == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            vgE25n5N.ABtCvv(lfEweIeJ + 1, lfEweIeJ, 31, objArr, copyOf);
            g6Var.AAWjF6fH = objArr[31];
            copyOf[lfEweIeJ] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[lfEweIeJ];
        obj2.getClass();
        copyOf2[lfEweIeJ] = VqSO4Lt((Object[]) obj2, i3, i2, obj, g6Var);
        while (true) {
            lfEweIeJ++;
            if (lfEweIeJ >= 32 || copyOf2[lfEweIeJ] == null) {
                break;
            }
            Object obj3 = objArr[lfEweIeJ];
            obj3.getClass();
            copyOf2[lfEweIeJ] = VqSO4Lt((Object[]) obj3, i3, 0, g6Var.AAWjF6fH, g6Var);
        }
        return copyOf2;
    }

    public static Object[] rj2oTU(Object[] objArr, int i, int i2, g6 g6Var) {
        Object[] rj2oTU;
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        if (i == 5) {
            g6Var.AAWjF6fH = objArr[lfEweIeJ];
            rj2oTU = null;
        } else {
            Object obj = objArr[lfEweIeJ];
            obj.getClass();
            rj2oTU = rj2oTU((Object[]) obj, i - 5, i2, g6Var);
        }
        if (rj2oTU == null && lfEweIeJ == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        copyOf[lfEweIeJ] = rj2oTU;
        return copyOf;
    }

    public static Object[] u7AVZt5(int i, int i2, Object obj, Object[] objArr) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            copyOf[lfEweIeJ] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[lfEweIeJ];
        obj2.getClass();
        copyOf[lfEweIeJ] = u7AVZt5(i - 5, i2, obj, (Object[]) obj2);
        return copyOf;
    }

    @Override // defpackage.DoXrBk
    public final DoXrBk K9OlLG(int i, Object obj) {
        int i2 = this.QVd7WzeM;
        EffectDef_ZbzY8.pCMOplmOO(i, i2);
        int kYyJL6z = kYyJL6z();
        Object[] objArr = this.ADIKda;
        Object[] objArr2 = this.AAWjF6fH;
        int i3 = this.ETXmI;
        if (kYyJL6z > i) {
            return new ldnakUkT(u7AVZt5(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        copyOf[i & 31] = obj;
        return new ldnakUkT(objArr, copyOf, i2, i3);
    }

    public final DoXrBk LjzdkTaiR(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.QVd7WzeM - i;
        Object obj = null;
        if (i4 != 1) {
            Object[] objArr2 = this.AAWjF6fH;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                vgE25n5N.ABtCvv(i3, i3 + 1, i4, objArr2, copyOf);
            }
            copyOf[i5] = null;
            return new ldnakUkT(objArr, copyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new E7FbU(objArr);
        }
        g6 g6Var = new g6(11, obj);
        Object[] rj2oTU = rj2oTU(objArr, i2, i - 1, g6Var);
        rj2oTU.getClass();
        Object obj2 = g6Var.AAWjF6fH;
        obj2.getClass();
        Object[] objArr3 = (Object[]) obj2;
        if (rj2oTU[1] != null) {
            return new ldnakUkT(rj2oTU, objArr3, i, i2);
        }
        Object obj3 = rj2oTU[0];
        obj3.getClass();
        return new ldnakUkT((Object[]) obj3, objArr3, i, i2 - 5);
    }

    @Override // defpackage.DoXrBk
    public final DoXrBk LyrUgTu(nRb3BcSa nrb3bcsa) {
        eO5ub549 eo5ub549 = new eO5ub549(this, this.ADIKda, this.AAWjF6fH, this.ETXmI);
        eo5ub549.j8bBm6Bc(nrb3bcsa);
        return eo5ub549.pCMOplmOO();
    }

    public final Object[] O6GpiiET(int i, Object[] objArr, Object[] objArr2) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(l844Z() - 1, i);
        Object[] copyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            copyOf[lfEweIeJ] = objArr2;
            return copyOf;
        }
        copyOf[lfEweIeJ] = O6GpiiET(i - 5, (Object[]) copyOf[lfEweIeJ], objArr2);
        return copyOf;
    }

    @Override // defpackage.DoXrBk
    public final DoXrBk UgSSdblux(int i, Object obj) {
        int i2 = this.QVd7WzeM;
        EffectDef_ZbzY8.ADIKda(i, i2);
        if (i == i2) {
            return pCMOplmOO(obj);
        }
        int kYyJL6z = kYyJL6z();
        Object[] objArr = this.ADIKda;
        if (i >= kYyJL6z) {
            return qLct9R1Ik(i - kYyJL6z, obj, objArr);
        }
        g6 g6Var = new g6(11, (Object) null);
        return qLct9R1Ik(0, g6Var.AAWjF6fH, VqSO4Lt(objArr, this.ETXmI, i, obj, g6Var));
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        EffectDef_ZbzY8.pCMOplmOO(i, l844Z());
        if (kYyJL6z() <= i) {
            objArr = this.AAWjF6fH;
        } else {
            Object[] objArr2 = this.ADIKda;
            for (int i2 = this.ETXmI; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[EffectDef_L2rF0s4.lfEweIeJ(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final int kYyJL6z() {
        return (this.QVd7WzeM - 1) & (-32);
    }

    @Override // defpackage.q9MYrp
    public final int l844Z() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.aPndiDPVp, java.util.List
    public final ListIterator listIterator(int i) {
        EffectDef_ZbzY8.ADIKda(i, this.QVd7WzeM);
        return new gxxEA(i, this.QVd7WzeM, (this.ETXmI / 5) + 1, this.ADIKda, this.AAWjF6fH);
    }

    @Override // defpackage.DoXrBk
    public final DoXrBk pCMOplmOO(Object obj) {
        int kYyJL6z = kYyJL6z();
        int i = this.QVd7WzeM;
        int i2 = i - kYyJL6z;
        Object[] objArr = this.ADIKda;
        Object[] objArr2 = this.AAWjF6fH;
        if (i2 < 32) {
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            copyOf[i2] = obj;
            return new ldnakUkT(objArr, copyOf, i + 1, this.ETXmI);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return rGxYDgGQl(objArr, objArr2, objArr3);
    }

    public final ldnakUkT qLct9R1Ik(int i, Object obj, Object[] objArr) {
        int kYyJL6z = kYyJL6z();
        int i2 = this.QVd7WzeM;
        int i3 = i2 - kYyJL6z;
        Object[] objArr2 = this.AAWjF6fH;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            vgE25n5N.ABtCvv(i + 1, i, i3, objArr2, copyOf);
            copyOf[i] = obj;
            return new ldnakUkT(objArr, copyOf, i2 + 1, this.ETXmI);
        }
        Object obj2 = objArr2[31];
        vgE25n5N.ABtCvv(i + 1, i, i3 - 1, objArr2, copyOf);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return rGxYDgGQl(objArr, copyOf, objArr3);
    }

    public final ldnakUkT rGxYDgGQl(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.QVd7WzeM;
        int i2 = i >> 5;
        int i3 = this.ETXmI;
        if (i2 <= (1 << i3)) {
            return new ldnakUkT(O6GpiiET(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new ldnakUkT(O6GpiiET(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] v1apS(Object[] objArr, int i, int i2, g6 g6Var) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        if (i == 0) {
            Object[] copyOf = lfEweIeJ == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            vgE25n5N.ABtCvv(lfEweIeJ, lfEweIeJ + 1, 32, objArr, copyOf);
            copyOf[31] = g6Var.AAWjF6fH;
            g6Var.AAWjF6fH = objArr[lfEweIeJ];
            return copyOf;
        }
        int lfEweIeJ2 = objArr[31] == null ? EffectDef_L2rF0s4.lfEweIeJ(kYyJL6z() - 1, i) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = lfEweIeJ + 1;
        if (i4 <= lfEweIeJ2) {
            while (true) {
                Object obj = copyOf2[lfEweIeJ2];
                obj.getClass();
                copyOf2[lfEweIeJ2] = v1apS((Object[]) obj, i3, 0, g6Var);
                if (lfEweIeJ2 == i4) {
                    break;
                }
                lfEweIeJ2--;
            }
        }
        Object obj2 = copyOf2[lfEweIeJ];
        obj2.getClass();
        copyOf2[lfEweIeJ] = v1apS((Object[]) obj2, i3, i2, g6Var);
        return copyOf2;
    }

    @Override // defpackage.DoXrBk
    public final DoXrBk wZgCypW(int i) {
        EffectDef_ZbzY8.pCMOplmOO(i, l844Z());
        int kYyJL6z = kYyJL6z();
        int i2 = this.ETXmI;
        Object[] objArr = this.ADIKda;
        if (i >= kYyJL6z) {
            return LjzdkTaiR(objArr, kYyJL6z, i2, i - kYyJL6z);
        }
        return LjzdkTaiR(v1apS(objArr, i2, i, new g6(11, this.AAWjF6fH[0])), kYyJL6z, i2, 0);
    }

    @Override // defpackage.DoXrBk
    public final eO5ub549 yzolvGg() {
        return new eO5ub549(this, this.ADIKda, this.AAWjF6fH, this.ETXmI);
    }
}
