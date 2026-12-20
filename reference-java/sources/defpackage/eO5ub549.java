package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class eO5ub549 extends N5T89 implements Collection, esKr5Aps {
    public Object[] AAWjF6fH;
    public DoXrBk ADIKda;
    public int ETXmI;
    public int K9OlLG;
    public Object[] LyrUgTu;
    public Object[] QVd7WzeM;
    public Object[] wZgCypW;
    public QU1NFV yzolvGg = new QU1NFV(1);

    public eO5ub549(DoXrBk doXrBk, Object[] objArr, Object[] objArr2, int i) {
        this.ADIKda = doXrBk;
        this.AAWjF6fH = objArr;
        this.QVd7WzeM = objArr2;
        this.ETXmI = i;
        this.LyrUgTu = objArr;
        this.wZgCypW = objArr2;
        this.K9OlLG = doXrBk.l844Z();
    }

    public static void ETXmI(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final int BeCsUfuE() {
        int i = this.K9OlLG;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final int DeqBrqJkz() {
        int i = this.K9OlLG;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    public final void HyZdy(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] O6GpiiET;
        if (i3 < 1) {
            brlA9J.f6rOkeW("requires at least one nullBuffer");
        }
        Object[] rj2oTU = rj2oTU(objArr);
        objArr2[0] = rj2oTU;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            vgE25n5N.ABtCvv(size + 1, i4, i2, rj2oTU, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                O6GpiiET = rj2oTU;
            } else {
                O6GpiiET = O6GpiiET();
                i3--;
                objArr2[i3] = O6GpiiET;
            }
            int i7 = i2 - i6;
            vgE25n5N.ABtCvv(0, i7, i2, rj2oTU, objArr3);
            vgE25n5N.ABtCvv(size + 1, i4, i7, rj2oTU, O6GpiiET);
            objArr3 = O6GpiiET;
        }
        Iterator it = collection.iterator();
        ETXmI(rj2oTU, i4, it);
        for (int Ads_i8 = 1; Ads_i8 < i3; Ads_i8++) {
            Object[] O6GpiiET2 = O6GpiiET();
            ETXmI(O6GpiiET2, 0, it);
            objArr2[Ads_i8] = O6GpiiET2;
        }
        ETXmI(objArr3, 0, it);
    }

    public final Object IexGxNR(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.K9OlLG - i;
        Object[] objArr2 = this.wZgCypW;
        if (i4 == 1) {
            Object obj = objArr2[0];
            u7AVZt5(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] rj2oTU = rj2oTU(objArr2);
        vgE25n5N.ABtCvv(i3, i3 + 1, i4, objArr2, rj2oTU);
        rj2oTU[i4 - 1] = null;
        this.LyrUgTu = objArr;
        this.wZgCypW = rj2oTU;
        this.K9OlLG = (i + i4) - 1;
        this.ETXmI = i2;
        return obj2;
    }

    public final int JDp16(dLG4I dlg4i, Object[] objArr, int i, int i2, g6 g6Var, ArrayList arrayList, ArrayList arrayList2) {
        if (VqSO4Lt(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = g6Var.AAWjF6fH;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) dlg4i.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : O6GpiiET();
                    i2 = 0;
                }
                objArr3[i2] = obj2;
                i2++;
            }
        }
        g6Var.AAWjF6fH = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final void K9OlLG(int i, Object obj, Object[] objArr) {
        int DeqBrqJkz = DeqBrqJkz();
        Object[] rj2oTU = rj2oTU(this.wZgCypW);
        Object[] objArr2 = this.wZgCypW;
        if (DeqBrqJkz >= 32) {
            Object obj2 = objArr2[31];
            vgE25n5N.ABtCvv(i + 1, i, 31, objArr2, rj2oTU);
            rj2oTU[i] = obj;
            wG8XtF(objArr, rj2oTU, v1apS(obj2));
            return;
        }
        vgE25n5N.ABtCvv(i + 1, i, DeqBrqJkz, objArr2, rj2oTU);
        rj2oTU[i] = obj;
        this.LyrUgTu = objArr;
        this.wZgCypW = rj2oTU;
        this.K9OlLG++;
    }

    public final Object[] LjzdkTaiR(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            brlA9J.f6rOkeW("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i, i2);
        Object obj = objArr[lfEweIeJ];
        obj.getClass();
        Object LjzdkTaiR = LjzdkTaiR((Object[]) obj, i, i2 - 5);
        if (lfEweIeJ < 31) {
            int i3 = lfEweIeJ + 1;
            if (objArr[i3] != null) {
                if (VqSO4Lt(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] O6GpiiET = O6GpiiET();
                vgE25n5N.ABtCvv(0, 0, i3, objArr, O6GpiiET);
                objArr = O6GpiiET;
            }
        }
        if (LjzdkTaiR == objArr[lfEweIeJ]) {
            return objArr;
        }
        Object[] rj2oTU = rj2oTU(objArr);
        rj2oTU[lfEweIeJ] = LjzdkTaiR;
        return rj2oTU;
    }

    public final void LyrUgTu(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.LyrUgTu == null) {
            Analytics_xd5R7wH.UgSSdblux("root Net_is null");
            return;
        }
        int i4 = i >> 5;
        mRBNcgD qLct9R1Ik = qLct9R1Ik(BeCsUfuE() >> 5);
        int i5 = i3;
        Object[] objArr3 = objArr2;
        while (qLct9R1Ik.ADIKda - 1 != i4) {
            Object[] objArr4 = (Object[]) qLct9R1Ik.previous();
            vgE25n5N.ABtCvv(0, 32 - i2, 32, objArr4, objArr3);
            objArr3 = rGxYDgGQl(i2, objArr4);
            i5--;
            objArr[i5] = objArr3;
        }
        Object[] objArr5 = (Object[]) qLct9R1Ik.previous();
        int BeCsUfuE = i3 - (((BeCsUfuE() >> 5) - 1) - i4);
        if (BeCsUfuE < i3) {
            objArr2 = objArr[BeCsUfuE];
            objArr2.getClass();
        }
        HyZdy(collection, i, objArr5, 32, objArr, BeCsUfuE, objArr2);
    }

    public final Object[] Nz1TwXGk(Object[] objArr, int i, int i2, g6 g6Var) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        if (i == 0) {
            Object obj = objArr[lfEweIeJ];
            Object[] rj2oTU = rj2oTU(objArr);
            vgE25n5N.ABtCvv(lfEweIeJ, lfEweIeJ + 1, 32, objArr, rj2oTU);
            rj2oTU[31] = g6Var.AAWjF6fH;
            g6Var.AAWjF6fH = obj;
            return rj2oTU;
        }
        int lfEweIeJ2 = objArr[31] == null ? EffectDef_L2rF0s4.lfEweIeJ(BeCsUfuE() - 1, i) : 31;
        Object[] rj2oTU2 = rj2oTU(objArr);
        int i3 = i - 5;
        int i4 = lfEweIeJ + 1;
        if (i4 <= lfEweIeJ2) {
            while (true) {
                Object obj2 = rj2oTU2[lfEweIeJ2];
                obj2.getClass();
                rj2oTU2[lfEweIeJ2] = Nz1TwXGk((Object[]) obj2, i3, 0, g6Var);
                if (lfEweIeJ2 == i4) {
                    break;
                }
                lfEweIeJ2--;
            }
        }
        Object obj3 = rj2oTU2[lfEweIeJ];
        obj3.getClass();
        rj2oTU2[lfEweIeJ] = Nz1TwXGk((Object[]) obj3, i3, i2, g6Var);
        return rj2oTU2;
    }

    public final Object[] O6GpiiET() {
        Object[] objArr = new Object[33];
        objArr[32] = this.yzolvGg;
        return objArr;
    }

    @Override // defpackage.N5T89
    public final Object UgSSdblux(int i) {
        EffectDef_ZbzY8.pCMOplmOO(i, l844Z());
        ((AbstractList) this).modCount++;
        int BeCsUfuE = BeCsUfuE();
        if (i >= BeCsUfuE) {
            return IexGxNR(this.LyrUgTu, BeCsUfuE, this.ETXmI, i - BeCsUfuE);
        }
        g6 g6Var = new g6(11, this.wZgCypW[0]);
        Object[] objArr = this.LyrUgTu;
        objArr.getClass();
        IexGxNR(Nz1TwXGk(objArr, this.ETXmI, i, g6Var), BeCsUfuE, this.ETXmI, 0);
        return g6Var.AAWjF6fH;
    }

    public final boolean VqSO4Lt(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.yzolvGg;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        EffectDef_ZbzY8.ADIKda(i, l844Z());
        if (i == l844Z()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int BeCsUfuE = BeCsUfuE();
        if (i >= BeCsUfuE) {
            K9OlLG(i - BeCsUfuE, obj, this.LyrUgTu);
            return;
        }
        g6 g6Var = new g6(11, (Object) null);
        Object[] objArr = this.LyrUgTu;
        objArr.getClass();
        K9OlLG(0, g6Var.AAWjF6fH, wZgCypW(objArr, this.ETXmI, i, obj, g6Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] O6GpiiET;
        EffectDef_ZbzY8.ADIKda(i, this.K9OlLG);
        if (i == this.K9OlLG) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.K9OlLG - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.wZgCypW;
            Object[] rj2oTU = rj2oTU(objArr);
            vgE25n5N.ABtCvv(size2 + 1, i3, DeqBrqJkz(), objArr, rj2oTU);
            ETXmI(rj2oTU, i3, collection.iterator());
            this.wZgCypW = rj2oTU;
            this.K9OlLG = collection.size() + this.K9OlLG;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int DeqBrqJkz = DeqBrqJkz();
        int size3 = collection.size() + this.K9OlLG;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= BeCsUfuE()) {
            O6GpiiET = O6GpiiET();
            collection2 = collection;
            HyZdy(collection2, i, this.wZgCypW, DeqBrqJkz, objArr2, size, O6GpiiET);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.wZgCypW;
            if (size3 > DeqBrqJkz) {
                int i4 = size3 - DeqBrqJkz;
                Object[] rGxYDgGQl = rGxYDgGQl(i4, objArr3);
                LyrUgTu(collection2, i, i4, objArr2, size, rGxYDgGQl);
                objArr2 = objArr2;
                O6GpiiET = rGxYDgGQl;
            } else {
                O6GpiiET = O6GpiiET();
                int i5 = DeqBrqJkz - size3;
                vgE25n5N.ABtCvv(0, i5, DeqBrqJkz, objArr3, O6GpiiET);
                int i6 = 32 - i5;
                Object[] rGxYDgGQl2 = rGxYDgGQl(i6, this.wZgCypW);
                int i7 = size - 1;
                objArr2[i7] = rGxYDgGQl2;
                LyrUgTu(collection2, i, i6, objArr2, i7, rGxYDgGQl2);
                collection2 = collection2;
            }
        }
        this.LyrUgTu = efpUr(this.LyrUgTu, i2, objArr2);
        this.wZgCypW = O6GpiiET;
        this.K9OlLG = collection2.size() + this.K9OlLG;
        return true;
    }

    public final Object[] efpUr(Object[] objArr, int i, Object[][] objArr2) {
        BKDHLJ bkdhlj = new BKDHLJ(objArr2);
        int i2 = i >> 5;
        int i3 = this.ETXmI;
        Object[] nccOKIk2y = i2 < (1 << i3) ? nccOKIk2y(objArr, i, i3, bkdhlj) : rj2oTU(objArr);
        while (bkdhlj.hasNext()) {
            this.ETXmI += 5;
            nccOKIk2y = v1apS(nccOKIk2y);
            int i4 = this.ETXmI;
            nccOKIk2y(nccOKIk2y, 1 << i4, i4, bkdhlj);
        }
        return nccOKIk2y;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        EffectDef_ZbzY8.pCMOplmOO(i, l844Z());
        if (BeCsUfuE() <= i) {
            objArr = this.wZgCypW;
        } else {
            Object[] objArr2 = this.LyrUgTu;
            objArr2.getClass();
            for (int i2 = this.ETXmI; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[EffectDef_L2rF0s4.lfEweIeJ(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (lfEweIeJ(r1, r8, r5) != r8) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j8bBm6Bc(dLG4I dlg4i) {
        int i;
        dLG4I dlg4i2 = dlg4i;
        int DeqBrqJkz = DeqBrqJkz();
        Object[] objArr = null;
        g6 g6Var = new g6(11, objArr);
        boolean Ads_z = false;
        if (this.LyrUgTu != null) {
            mRBNcgD qLct9R1Ik = qLct9R1Ik(0);
            int i2 = 32;
            while (i2 == 32 && qLct9R1Ik.hasNext()) {
                i2 = rDKpR1(dlg4i2, (Object[]) qLct9R1Ik.next(), 32, g6Var);
            }
            if (i2 == 32) {
                int lfEweIeJ = lfEweIeJ(dlg4i2, DeqBrqJkz, g6Var);
                if (lfEweIeJ == 0) {
                    u7AVZt5(this.LyrUgTu, this.K9OlLG, this.ETXmI);
                }
            } else {
                int i3 = (qLct9R1Ik.ADIKda - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i4 = i2;
                while (qLct9R1Ik.hasNext()) {
                    i4 = JDp16(dlg4i2, (Object[]) qLct9R1Ik.next(), 32, i4, g6Var, arrayList2, arrayList);
                    dlg4i2 = dlg4i;
                }
                int JDp16 = JDp16(dlg4i, this.wZgCypW, DeqBrqJkz, i4, g6Var, arrayList2, arrayList);
                Object obj = g6Var.AAWjF6fH;
                obj.getClass();
                Object[] objArr2 = (Object[]) obj;
                Arrays.fill(objArr2, JDp16, 32, (Object) null);
                boolean isEmpty = arrayList.isEmpty();
                Object[] objArr3 = this.LyrUgTu;
                if (isEmpty) {
                    objArr3.getClass();
                } else {
                    objArr3 = nccOKIk2y(objArr3, i3, this.ETXmI, arrayList.iterator());
                }
                int size = i3 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    brlA9J.f6rOkeW("invalid size");
                }
                if (size == 0) {
                    this.ETXmI = 0;
                } else {
                    int i5 = size - 1;
                    while (true) {
                        i = this.ETXmI;
                        if ((i5 >> i) != 0) {
                            break;
                        }
                        this.ETXmI = i - 5;
                        Object[] objArr4 = objArr3[0];
                        objArr4.getClass();
                        objArr3 = objArr4;
                    }
                    objArr = LjzdkTaiR(objArr3, i5, i);
                }
                this.LyrUgTu = objArr;
                this.wZgCypW = objArr2;
                this.K9OlLG = size + JDp16;
            }
            Ads_z = true;
        }
        if (Ads_z) {
            ((AbstractList) this).modCount++;
        }
        return Ads_z;
    }

    public final Object[] jFnKp(Object[] objArr, int i, int i2, Object obj, g6 g6Var) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        Object[] rj2oTU = rj2oTU(objArr);
        if (i != 0) {
            Object obj2 = rj2oTU[lfEweIeJ];
            obj2.getClass();
            rj2oTU[lfEweIeJ] = jFnKp((Object[]) obj2, i - 5, i2, obj, g6Var);
            return rj2oTU;
        }
        if (rj2oTU != objArr) {
            ((AbstractList) this).modCount++;
        }
        g6Var.AAWjF6fH = rj2oTU[lfEweIeJ];
        rj2oTU[lfEweIeJ] = obj;
        return rj2oTU;
    }

    public final Object[] kYyJL6z(Object[] objArr, int i, int i2, g6 g6Var) {
        Object[] kYyJL6z;
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2 - 1, i);
        if (i == 5) {
            g6Var.AAWjF6fH = objArr[lfEweIeJ];
            kYyJL6z = null;
        } else {
            Object obj = objArr[lfEweIeJ];
            obj.getClass();
            kYyJL6z = kYyJL6z((Object[]) obj, i - 5, i2, g6Var);
        }
        if (kYyJL6z == null && lfEweIeJ == 0) {
            return null;
        }
        Object[] rj2oTU = rj2oTU(objArr);
        rj2oTU[lfEweIeJ] = kYyJL6z;
        return rj2oTU;
    }

    @Override // defpackage.N5T89
    public final int l844Z() {
        return this.K9OlLG;
    }

    public final int lfEweIeJ(dLG4I dlg4i, int i, g6 g6Var) {
        int rDKpR1 = rDKpR1(dlg4i, this.wZgCypW, i, g6Var);
        Object obj = g6Var.AAWjF6fH;
        if (rDKpR1 == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, rDKpR1, i, (Object) null);
        this.wZgCypW = objArr;
        this.K9OlLG -= i - rDKpR1;
        return rDKpR1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        EffectDef_ZbzY8.ADIKda(i, this.K9OlLG);
        return new pzD6R9(this, i);
    }

    public final Object[] nccOKIk2y(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            brlA9J.f6rOkeW("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            brlA9J.f6rOkeW("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] rj2oTU = rj2oTU(objArr);
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i, i2);
        int i3 = i2 - 5;
        rj2oTU[lfEweIeJ] = nccOKIk2y((Object[]) rj2oTU[lfEweIeJ], i, i3, it);
        while (true) {
            lfEweIeJ++;
            if (lfEweIeJ >= 32 || !it.hasNext()) {
                break;
            }
            rj2oTU[lfEweIeJ] = nccOKIk2y((Object[]) rj2oTU[lfEweIeJ], 0, i3, it);
        }
        return rj2oTU;
    }

    public final DoXrBk pCMOplmOO() {
        DoXrBk e7FbU;
        Object[] objArr = this.LyrUgTu;
        if (objArr == this.AAWjF6fH && this.wZgCypW == this.QVd7WzeM) {
            e7FbU = this.ADIKda;
        } else {
            this.yzolvGg = new QU1NFV(1);
            this.AAWjF6fH = objArr;
            Object[] objArr2 = this.wZgCypW;
            this.QVd7WzeM = objArr2;
            e7FbU = objArr == null ? objArr2.length == 0 ? E7FbU.AAWjF6fH : new E7FbU(Arrays.copyOf(objArr2, this.K9OlLG)) : new ldnakUkT(objArr, objArr2, this.K9OlLG, this.ETXmI);
        }
        this.ADIKda = e7FbU;
        return e7FbU;
    }

    public final mRBNcgD qLct9R1Ik(int i) {
        Object[] objArr = this.LyrUgTu;
        if (objArr == null) {
            Analytics_xd5R7wH.UgSSdblux("Invalid root");
            return null;
        }
        int BeCsUfuE = BeCsUfuE() >> 5;
        EffectDef_ZbzY8.ADIKda(i, BeCsUfuE);
        int i2 = this.ETXmI;
        return i2 == 0 ? new xz7q6oA(i, objArr) : new l4P1X9W(objArr, i, BeCsUfuE, i2 / 5);
    }

    public final int rDKpR1(dLG4I dlg4i, Object[] objArr, int i, g6 g6Var) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean Ads_z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) dlg4i.invoke(obj)).booleanValue()) {
                if (!Ads_z) {
                    objArr2 = rj2oTU(objArr);
                    Ads_z = true;
                    i2 = i3;
                }
            } else if (Ads_z) {
                objArr2[i2] = obj;
                i2++;
            }
        }
        g6Var.AAWjF6fH = objArr2;
        return i2;
    }

    public final Object[] rGxYDgGQl(int i, Object[] objArr) {
        if (VqSO4Lt(objArr)) {
            vgE25n5N.ABtCvv(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] O6GpiiET = O6GpiiET();
        vgE25n5N.ABtCvv(i, 0, 32 - i, objArr, O6GpiiET);
        return O6GpiiET;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return j8bBm6Bc(new nRb3BcSa(1, collection));
    }

    public final Object[] rj2oTU(Object[] objArr) {
        if (objArr == null) {
            return O6GpiiET();
        }
        if (VqSO4Lt(objArr)) {
            return objArr;
        }
        Object[] O6GpiiET = O6GpiiET();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        vgE25n5N.nRQYckxJL(0, length, 6, objArr, O6GpiiET);
        return O6GpiiET;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        EffectDef_ZbzY8.pCMOplmOO(i, l844Z());
        if (BeCsUfuE() > i) {
            g6 g6Var = new g6(11, (Object) null);
            Object[] objArr = this.LyrUgTu;
            objArr.getClass();
            this.LyrUgTu = jFnKp(objArr, this.ETXmI, i, obj, g6Var);
            return g6Var.AAWjF6fH;
        }
        Object[] rj2oTU = rj2oTU(this.wZgCypW);
        if (rj2oTU != this.wZgCypW) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = rj2oTU[i2];
        rj2oTU[i2] = obj;
        this.wZgCypW = rj2oTU;
        return obj2;
    }

    public final void u7AVZt5(Object[] objArr, int i, int i2) {
        Object obj = null;
        if (i2 == 0) {
            this.LyrUgTu = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.wZgCypW = objArr;
            this.K9OlLG = i;
            this.ETXmI = i2;
            return;
        }
        g6 g6Var = new g6(11, obj);
        objArr.getClass();
        Object[] kYyJL6z = kYyJL6z(objArr, i2, i, g6Var);
        kYyJL6z.getClass();
        Object obj2 = g6Var.AAWjF6fH;
        obj2.getClass();
        this.wZgCypW = (Object[]) obj2;
        this.K9OlLG = i;
        if (kYyJL6z[1] == null) {
            this.LyrUgTu = (Object[]) kYyJL6z[0];
            this.ETXmI = i2 - 5;
        } else {
            this.LyrUgTu = kYyJL6z;
            this.ETXmI = i2;
        }
    }

    public final Object[] v1apS(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.yzolvGg;
        return objArr;
    }

    public final Object[] wDcZsq(int i, Object[] objArr, Object[] objArr2) {
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(l844Z() - 1, i);
        Object[] rj2oTU = rj2oTU(objArr);
        if (i == 5) {
            rj2oTU[lfEweIeJ] = objArr2;
            return rj2oTU;
        }
        rj2oTU[lfEweIeJ] = wDcZsq(i - 5, (Object[]) rj2oTU[lfEweIeJ], objArr2);
        return rj2oTU;
    }

    public final void wG8XtF(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.K9OlLG;
        int i2 = i >> 5;
        int i3 = this.ETXmI;
        if (i2 > (1 << i3)) {
            this.LyrUgTu = wDcZsq(this.ETXmI + 5, v1apS(objArr), objArr2);
            this.wZgCypW = objArr3;
            this.ETXmI += 5;
            this.K9OlLG++;
            return;
        }
        if (objArr == null) {
            this.LyrUgTu = objArr2;
            this.wZgCypW = objArr3;
            this.K9OlLG = i + 1;
        } else {
            this.LyrUgTu = wDcZsq(i3, objArr, objArr2);
            this.wZgCypW = objArr3;
            this.K9OlLG++;
        }
    }

    public final Object[] wZgCypW(Object[] objArr, int i, int i2, Object obj, g6 g6Var) {
        Object obj2;
        int lfEweIeJ = EffectDef_L2rF0s4.lfEweIeJ(i2, i);
        if (i == 0) {
            g6Var.AAWjF6fH = objArr[31];
            Object[] rj2oTU = rj2oTU(objArr);
            vgE25n5N.ABtCvv(lfEweIeJ + 1, lfEweIeJ, 31, objArr, rj2oTU);
            rj2oTU[lfEweIeJ] = obj;
            return rj2oTU;
        }
        Object[] rj2oTU2 = rj2oTU(objArr);
        int i3 = i - 5;
        Object obj3 = rj2oTU2[lfEweIeJ];
        obj3.getClass();
        rj2oTU2[lfEweIeJ] = wZgCypW((Object[]) obj3, i3, i2, obj, g6Var);
        while (true) {
            lfEweIeJ++;
            if (lfEweIeJ >= 32 || (obj2 = rj2oTU2[lfEweIeJ]) == null) {
                break;
            }
            rj2oTU2[lfEweIeJ] = wZgCypW((Object[]) obj2, i3, 0, g6Var.AAWjF6fH, g6Var);
        }
        return rj2oTU2;
    }

    public final int yzolvGg() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int DeqBrqJkz = DeqBrqJkz();
        if (DeqBrqJkz < 32) {
            Object[] rj2oTU = rj2oTU(this.wZgCypW);
            rj2oTU[DeqBrqJkz] = obj;
            this.wZgCypW = rj2oTU;
            this.K9OlLG = l844Z() + 1;
        } else {
            wG8XtF(this.LyrUgTu, this.wZgCypW, v1apS(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int DeqBrqJkz = DeqBrqJkz();
        Iterator it = collection.iterator();
        if (32 - DeqBrqJkz >= collection.size()) {
            Object[] rj2oTU = rj2oTU(this.wZgCypW);
            ETXmI(rj2oTU, DeqBrqJkz, it);
            this.wZgCypW = rj2oTU;
            this.K9OlLG = collection.size() + this.K9OlLG;
            return true;
        }
        int size = ((collection.size() + DeqBrqJkz) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] rj2oTU2 = rj2oTU(this.wZgCypW);
        ETXmI(rj2oTU2, DeqBrqJkz, it);
        objArr[0] = rj2oTU2;
        for (int i = 1; i < size; i++) {
            Object[] O6GpiiET = O6GpiiET();
            ETXmI(O6GpiiET, 0, it);
            objArr[i] = O6GpiiET;
        }
        this.LyrUgTu = efpUr(this.LyrUgTu, BeCsUfuE(), objArr);
        Object[] O6GpiiET2 = O6GpiiET();
        ETXmI(O6GpiiET2, 0, it);
        this.wZgCypW = O6GpiiET2;
        this.K9OlLG = collection.size() + this.K9OlLG;
        return true;
    }
}
