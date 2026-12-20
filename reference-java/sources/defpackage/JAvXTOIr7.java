package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class JAvXTOIr7 extends N5T89 {
    public static final Object[] ETXmI = new Object[0];
    public Object[] AAWjF6fH;
    public int ADIKda;
    public int QVd7WzeM;

    public JAvXTOIr7(Collection collection) {
        Object[] array = collection.toArray(new Object[0]);
        this.AAWjF6fH = array;
        this.QVd7WzeM = array.length;
        if (array.length == 0) {
            this.AAWjF6fH = ETXmI;
        }
    }

    public final void ETXmI(int i) {
        if (i < 0) {
            Analytics_xd5R7wH.UgSSdblux("Deque Net_is too big.");
            return;
        }
        Object[] objArr = this.AAWjF6fH;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == ETXmI) {
            if (i < 10) {
                i = 10;
            }
            this.AAWjF6fH = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        vgE25n5N.ABtCvv(0, this.ADIKda, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.AAWjF6fH;
        int length2 = objArr3.length;
        int i3 = this.ADIKda;
        vgE25n5N.ABtCvv(length2 - i3, 0, i3, objArr3, objArr2);
        this.ADIKda = 0;
        this.AAWjF6fH = objArr2;
    }

    public final void K9OlLG(int i, int i2) {
        Object[] objArr = this.AAWjF6fH;
        if (i < i2) {
            vgE25n5N.WfEYtijf(i, i2, null, objArr);
        } else {
            vgE25n5N.WfEYtijf(i, objArr.length, null, objArr);
            vgE25n5N.WfEYtijf(0, i2, null, this.AAWjF6fH);
        }
    }

    public final Object LyrUgTu() {
        if (isEmpty()) {
            return null;
        }
        return this.AAWjF6fH[VqSO4Lt((size() - 1) + this.ADIKda)];
    }

    @Override // defpackage.N5T89
    public final Object UgSSdblux(int i) {
        int i2 = this.QVd7WzeM;
        if (i < 0 || i >= i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
            return null;
        }
        if (i == l844Z() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        qLct9R1Ik();
        int VqSO4Lt = VqSO4Lt(this.ADIKda + i);
        Object[] objArr = this.AAWjF6fH;
        Object obj = objArr[VqSO4Lt];
        int i3 = this.QVd7WzeM >> 1;
        int i4 = this.ADIKda;
        if (i < i3) {
            if (VqSO4Lt >= i4) {
                vgE25n5N.ABtCvv(i4 + 1, i4, VqSO4Lt, objArr, objArr);
            } else {
                vgE25n5N.ABtCvv(1, 0, VqSO4Lt, objArr, objArr);
                Object[] objArr2 = this.AAWjF6fH;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.ADIKda;
                vgE25n5N.ABtCvv(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.AAWjF6fH;
            int i6 = this.ADIKda;
            objArr3[i6] = null;
            this.ADIKda = yzolvGg(i6);
        } else {
            int VqSO4Lt2 = VqSO4Lt((l844Z() - 1) + i4);
            Object[] objArr4 = this.AAWjF6fH;
            if (VqSO4Lt <= VqSO4Lt2) {
                vgE25n5N.ABtCvv(VqSO4Lt, VqSO4Lt + 1, VqSO4Lt2 + 1, objArr4, objArr4);
            } else {
                vgE25n5N.ABtCvv(VqSO4Lt, VqSO4Lt + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.AAWjF6fH;
                objArr5[objArr5.length - 1] = objArr5[0];
                vgE25n5N.ABtCvv(0, 1, VqSO4Lt2 + 1, objArr5, objArr5);
            }
            this.AAWjF6fH[VqSO4Lt2] = null;
        }
        this.QVd7WzeM--;
        return obj;
    }

    public final int VqSO4Lt(int i) {
        Object[] objArr = this.AAWjF6fH;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int i3 = this.QVd7WzeM;
        if (i < 0 || i > i3) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i3));
            return;
        }
        if (i == i3) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        qLct9R1Ik();
        ETXmI(this.QVd7WzeM + 1);
        int VqSO4Lt = VqSO4Lt(this.ADIKda + i);
        int i4 = this.QVd7WzeM;
        if (i < ((i4 + 1) >> 1)) {
            if (VqSO4Lt == 0) {
                Object[] objArr = this.AAWjF6fH;
                objArr.getClass();
                i2 = objArr.length - 1;
            } else {
                i2 = VqSO4Lt - 1;
            }
            int i5 = this.ADIKda;
            if (i5 == 0) {
                Object[] objArr2 = this.AAWjF6fH;
                objArr2.getClass();
                i5 = objArr2.length;
            }
            int i6 = i5 - 1;
            int i7 = this.ADIKda;
            Object[] objArr3 = this.AAWjF6fH;
            if (i2 >= i7) {
                objArr3[i6] = objArr3[i7];
                vgE25n5N.ABtCvv(i7, i7 + 1, i2 + 1, objArr3, objArr3);
            } else {
                vgE25n5N.ABtCvv(i7 - 1, i7, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.AAWjF6fH;
                objArr4[objArr4.length - 1] = objArr4[0];
                vgE25n5N.ABtCvv(0, 1, i2 + 1, objArr4, objArr4);
            }
            this.AAWjF6fH[i2] = obj;
            this.ADIKda = i6;
        } else {
            int VqSO4Lt2 = VqSO4Lt(i4 + this.ADIKda);
            Object[] objArr5 = this.AAWjF6fH;
            if (VqSO4Lt < VqSO4Lt2) {
                vgE25n5N.ABtCvv(VqSO4Lt + 1, VqSO4Lt, VqSO4Lt2, objArr5, objArr5);
            } else {
                vgE25n5N.ABtCvv(1, 0, VqSO4Lt2, objArr5, objArr5);
                Object[] objArr6 = this.AAWjF6fH;
                objArr6[0] = objArr6[objArr6.length - 1];
                vgE25n5N.ABtCvv(VqSO4Lt + 1, VqSO4Lt, objArr6.length - 1, objArr6, objArr6);
            }
            this.AAWjF6fH[VqSO4Lt] = obj;
        }
        this.QVd7WzeM++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.QVd7WzeM;
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.QVd7WzeM) {
            return addAll(collection);
        }
        qLct9R1Ik();
        ETXmI(collection.size() + this.QVd7WzeM);
        int VqSO4Lt = VqSO4Lt(this.QVd7WzeM + this.ADIKda);
        int VqSO4Lt2 = VqSO4Lt(this.ADIKda + i);
        int size = collection.size();
        if (i >= ((this.QVd7WzeM + 1) >> 1)) {
            int i3 = VqSO4Lt2 + size;
            Object[] objArr = this.AAWjF6fH;
            if (VqSO4Lt2 < VqSO4Lt) {
                int i4 = size + VqSO4Lt;
                if (i4 <= objArr.length) {
                    vgE25n5N.ABtCvv(i3, VqSO4Lt2, VqSO4Lt, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    vgE25n5N.ABtCvv(i3 - objArr.length, VqSO4Lt2, VqSO4Lt, objArr, objArr);
                } else {
                    int length = VqSO4Lt - (i4 - objArr.length);
                    vgE25n5N.ABtCvv(0, length, VqSO4Lt, objArr, objArr);
                    Object[] objArr2 = this.AAWjF6fH;
                    vgE25n5N.ABtCvv(i3, VqSO4Lt2, length, objArr2, objArr2);
                }
            } else {
                vgE25n5N.ABtCvv(size, 0, VqSO4Lt, objArr, objArr);
                Object[] objArr3 = this.AAWjF6fH;
                if (i3 >= objArr3.length) {
                    vgE25n5N.ABtCvv(i3 - objArr3.length, VqSO4Lt2, objArr3.length, objArr3, objArr3);
                } else {
                    vgE25n5N.ABtCvv(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.AAWjF6fH;
                    vgE25n5N.ABtCvv(i3, VqSO4Lt2, objArr4.length - size, objArr4, objArr4);
                }
            }
            pCMOplmOO(VqSO4Lt2, collection);
            return true;
        }
        int i5 = this.ADIKda;
        int i6 = i5 - size;
        Object[] objArr5 = this.AAWjF6fH;
        if (VqSO4Lt2 < i5) {
            vgE25n5N.ABtCvv(i6, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.AAWjF6fH;
            if (size >= VqSO4Lt2) {
                vgE25n5N.ABtCvv(objArr6.length - size, 0, VqSO4Lt2, objArr6, objArr6);
            } else {
                vgE25n5N.ABtCvv(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.AAWjF6fH;
                vgE25n5N.ABtCvv(0, size, VqSO4Lt2, objArr7, objArr7);
            }
        } else if (i6 >= 0) {
            vgE25n5N.ABtCvv(i6, i5, VqSO4Lt2, objArr5, objArr5);
        } else {
            i6 += objArr5.length;
            int i7 = VqSO4Lt2 - i5;
            int length2 = objArr5.length - i6;
            if (length2 >= i7) {
                vgE25n5N.ABtCvv(i6, i5, VqSO4Lt2, objArr5, objArr5);
            } else {
                vgE25n5N.ABtCvv(i6, i5, i5 + length2, objArr5, objArr5);
                Object[] objArr8 = this.AAWjF6fH;
                vgE25n5N.ABtCvv(0, this.ADIKda + length2, VqSO4Lt2, objArr8, objArr8);
            }
        }
        this.ADIKda = i6;
        pCMOplmOO(wZgCypW(VqSO4Lt2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        qLct9R1Ik();
        ETXmI(this.QVd7WzeM + 1);
        int i = this.ADIKda;
        if (i == 0) {
            Object[] objArr = this.AAWjF6fH;
            objArr.getClass();
            i = objArr.length;
        }
        int i2 = i - 1;
        this.ADIKda = i2;
        this.AAWjF6fH[i2] = obj;
        this.QVd7WzeM++;
    }

    public final void addLast(Object obj) {
        qLct9R1Ik();
        ETXmI(l844Z() + 1);
        this.AAWjF6fH[VqSO4Lt(l844Z() + this.ADIKda)] = obj;
        this.QVd7WzeM = l844Z() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            qLct9R1Ik();
            K9OlLG(this.ADIKda, VqSO4Lt(l844Z() + this.ADIKda));
        }
        this.ADIKda = 0;
        this.QVd7WzeM = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.AAWjF6fH[this.ADIKda];
        }
        MLInfer_w0AmcI.rGxYDgGQl("ArrayDeque Net_is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int l844Z = l844Z();
        if (i >= 0 && i < l844Z) {
            return this.AAWjF6fH[VqSO4Lt(this.ADIKda + i)];
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", l844Z));
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int VqSO4Lt = VqSO4Lt(l844Z() + this.ADIKda);
        int i2 = this.ADIKda;
        if (i2 < VqSO4Lt) {
            while (i2 < VqSO4Lt) {
                if (EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[i2])) {
                    i = this.ADIKda;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < VqSO4Lt) {
            return -1;
        }
        int length = this.AAWjF6fH.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < VqSO4Lt; i3++) {
                    if (EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[i3])) {
                        i2 = i3 + this.AAWjF6fH.length;
                        i = this.ADIKda;
                    }
                }
                return -1;
            }
            if (EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[i2])) {
                i = this.ADIKda;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return l844Z() == 0;
    }

    @Override // defpackage.N5T89
    public final int l844Z() {
        return this.QVd7WzeM;
    }

    public final Object last() {
        if (isEmpty()) {
            MLInfer_w0AmcI.rGxYDgGQl("ArrayDeque Net_is empty.");
            return null;
        }
        return this.AAWjF6fH[VqSO4Lt((size() - 1) + this.ADIKda)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int VqSO4Lt = VqSO4Lt(this.QVd7WzeM + this.ADIKda);
        int i2 = this.ADIKda;
        if (i2 < VqSO4Lt) {
            length = VqSO4Lt - 1;
            if (i2 <= length) {
                while (!EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.ADIKda;
                return length - i;
            }
            return -1;
        }
        if (i2 > VqSO4Lt) {
            while (true) {
                VqSO4Lt--;
                Object[] objArr = this.AAWjF6fH;
                if (-1 >= VqSO4Lt) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.ADIKda;
                    if (i3 <= length) {
                        while (!EffectDef_kpF3wsvz.efpUr(obj, this.AAWjF6fH[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.ADIKda;
                    }
                } else if (EffectDef_kpF3wsvz.efpUr(obj, objArr[VqSO4Lt])) {
                    length = VqSO4Lt + this.AAWjF6fH.length;
                    i = this.ADIKda;
                    break;
                }
            }
        }
        return -1;
    }

    public final void pCMOplmOO(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.AAWjF6fH.length;
        while (i < length && it.hasNext()) {
            this.AAWjF6fH[i] = it.next();
            i++;
        }
        int i2 = this.ADIKda;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.AAWjF6fH[i3] = it.next();
        }
        this.QVd7WzeM = collection.size() + this.QVd7WzeM;
    }

    public final void qLct9R1Ik() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        UgSSdblux(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int VqSO4Lt;
        Object[] objArr;
        collection.getClass();
        boolean Ads_z = false;
        Ads_z = false;
        Ads_z = false;
        if (!isEmpty() && this.AAWjF6fH.length != 0) {
            int VqSO4Lt2 = VqSO4Lt(l844Z() + this.ADIKda);
            int i = this.ADIKda;
            if (i < VqSO4Lt2) {
                VqSO4Lt = i;
                while (true) {
                    objArr = this.AAWjF6fH;
                    if (i >= VqSO4Lt2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        Ads_z = true;
                    } else {
                        this.AAWjF6fH[VqSO4Lt] = obj;
                        VqSO4Lt++;
                    }
                    i++;
                }
                vgE25n5N.WfEYtijf(VqSO4Lt, VqSO4Lt2, null, objArr);
            } else {
                int length = this.AAWjF6fH.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.AAWjF6fH;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.AAWjF6fH[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                VqSO4Lt = VqSO4Lt(i2);
                for (int i3 = 0; i3 < VqSO4Lt2; i3++) {
                    Object[] objArr3 = this.AAWjF6fH;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.AAWjF6fH[VqSO4Lt] = obj3;
                        VqSO4Lt = yzolvGg(VqSO4Lt);
                    }
                }
                Ads_z = z2;
            }
            if (Ads_z) {
                qLct9R1Ik();
                this.QVd7WzeM = wZgCypW(VqSO4Lt - this.ADIKda);
            }
        }
        return Ads_z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            MLInfer_w0AmcI.rGxYDgGQl("ArrayDeque Net_is empty.");
            return null;
        }
        qLct9R1Ik();
        Object[] objArr = this.AAWjF6fH;
        int i = this.ADIKda;
        Object obj = objArr[i];
        objArr[i] = null;
        this.ADIKda = yzolvGg(i);
        this.QVd7WzeM = l844Z() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            MLInfer_w0AmcI.rGxYDgGQl("ArrayDeque Net_is empty.");
            return null;
        }
        qLct9R1Ik();
        int VqSO4Lt = VqSO4Lt((size() - 1) + this.ADIKda);
        Object[] objArr = this.AAWjF6fH;
        Object obj = objArr[VqSO4Lt];
        objArr[VqSO4Lt] = null;
        this.QVd7WzeM = l844Z() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        EffectDef_Vc02bE4.pCMOplmOO(i, i2, this.QVd7WzeM);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.QVd7WzeM) {
            clear();
            return;
        }
        if (i3 == 1) {
            UgSSdblux(i);
            return;
        }
        qLct9R1Ik();
        int i4 = this.QVd7WzeM - i2;
        int i5 = this.ADIKda;
        if (i < i4) {
            int VqSO4Lt = VqSO4Lt((i - 1) + i5);
            int VqSO4Lt2 = VqSO4Lt(this.ADIKda + (i2 - 1));
            while (i > 0) {
                int i6 = VqSO4Lt + 1;
                int min = Math.min(i, Math.min(i6, VqSO4Lt2 + 1));
                Object[] objArr = this.AAWjF6fH;
                int i7 = VqSO4Lt2 - min;
                int Ads_i8 = VqSO4Lt - min;
                vgE25n5N.ABtCvv(i7 + 1, Ads_i8 + 1, i6, objArr, objArr);
                VqSO4Lt = wZgCypW(Ads_i8);
                VqSO4Lt2 = wZgCypW(i7);
                i -= min;
            }
            int VqSO4Lt3 = VqSO4Lt(this.ADIKda + i3);
            K9OlLG(this.ADIKda, VqSO4Lt3);
            this.ADIKda = VqSO4Lt3;
        } else {
            int VqSO4Lt4 = VqSO4Lt(i5 + i2);
            int VqSO4Lt5 = VqSO4Lt(this.ADIKda + i);
            int UI_i9 = this.QVd7WzeM;
            while (true) {
                UI_i9 -= i2;
                if (UI_i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.AAWjF6fH;
                i2 = Math.min(UI_i9, Math.min(objArr2.length - VqSO4Lt4, objArr2.length - VqSO4Lt5));
                Object[] objArr3 = this.AAWjF6fH;
                int i10 = VqSO4Lt4 + i2;
                vgE25n5N.ABtCvv(VqSO4Lt5, VqSO4Lt4, i10, objArr3, objArr3);
                VqSO4Lt4 = VqSO4Lt(i10);
                VqSO4Lt5 = VqSO4Lt(VqSO4Lt5 + i2);
            }
            int VqSO4Lt6 = VqSO4Lt(this.QVd7WzeM + this.ADIKda);
            K9OlLG(wZgCypW(VqSO4Lt6 - i3), VqSO4Lt6);
        }
        this.QVd7WzeM -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int VqSO4Lt;
        Object[] objArr;
        collection.getClass();
        boolean Ads_z = false;
        Ads_z = false;
        Ads_z = false;
        if (!isEmpty() && this.AAWjF6fH.length != 0) {
            int VqSO4Lt2 = VqSO4Lt(l844Z() + this.ADIKda);
            int i = this.ADIKda;
            if (i < VqSO4Lt2) {
                VqSO4Lt = i;
                while (true) {
                    objArr = this.AAWjF6fH;
                    if (i >= VqSO4Lt2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.AAWjF6fH[VqSO4Lt] = obj;
                        VqSO4Lt++;
                    } else {
                        Ads_z = true;
                    }
                    i++;
                }
                vgE25n5N.WfEYtijf(VqSO4Lt, VqSO4Lt2, null, objArr);
            } else {
                int length = this.AAWjF6fH.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.AAWjF6fH;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.AAWjF6fH[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                VqSO4Lt = VqSO4Lt(i2);
                for (int i3 = 0; i3 < VqSO4Lt2; i3++) {
                    Object[] objArr3 = this.AAWjF6fH;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.AAWjF6fH[VqSO4Lt] = obj3;
                        VqSO4Lt = yzolvGg(VqSO4Lt);
                    } else {
                        z2 = true;
                    }
                }
                Ads_z = z2;
            }
            if (Ads_z) {
                qLct9R1Ik();
                this.QVd7WzeM = wZgCypW(VqSO4Lt - this.ADIKda);
            }
        }
        return Ads_z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int l844Z = l844Z();
        if (i < 0 || i >= l844Z) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", l844Z));
            return null;
        }
        int VqSO4Lt = VqSO4Lt(this.ADIKda + i);
        Object[] objArr = this.AAWjF6fH;
        Object obj2 = objArr[VqSO4Lt];
        objArr[VqSO4Lt] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.QVd7WzeM;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            newInstance.getClass();
            objArr = (Object[]) newInstance;
        }
        int VqSO4Lt = VqSO4Lt(this.QVd7WzeM + this.ADIKda);
        int i2 = this.ADIKda;
        if (i2 < VqSO4Lt) {
            vgE25n5N.nRQYckxJL(i2, VqSO4Lt, 2, this.AAWjF6fH, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.AAWjF6fH;
            vgE25n5N.ABtCvv(0, this.ADIKda, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.AAWjF6fH;
            vgE25n5N.ABtCvv(objArr3.length - this.ADIKda, 0, VqSO4Lt, objArr3, objArr);
        }
        int i3 = this.QVd7WzeM;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public final int wZgCypW(int i) {
        return i < 0 ? i + this.AAWjF6fH.length : i;
    }

    public final int yzolvGg(int i) {
        this.AAWjF6fH.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public JAvXTOIr7(int i) {
        this.AAWjF6fH = new Object[24];
    }

    public JAvXTOIr7() {
        this.AAWjF6fH = ETXmI;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[l844Z()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        qLct9R1Ik();
        ETXmI(collection.size() + l844Z());
        pCMOplmOO(VqSO4Lt(l844Z() + this.ADIKda), collection);
        return true;
    }
}
