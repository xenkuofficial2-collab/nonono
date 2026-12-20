package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class ip extends DataModel_dk implements Set {
    public static final /* synthetic */ int QVd7WzeM = 0;
    public transient km AAWjF6fH;

    public static ip VqSO4Lt(int i, Object... objArr) {
        if (i == 0) {
            return ru.qLct9R1Ik;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new ov(obj);
        }
        int wZgCypW = wZgCypW(i);
        Object[] objArr2 = new Object[wZgCypW];
        int i2 = wZgCypW - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                Analytics_hLre3N.HFMOOd6dn(lwH0w.pCMOplmOO(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int LjzdkTaiR = UI_s6jImW7A.LjzdkTaiR(hashCode);
            while (true) {
                int i6 = LjzdkTaiR & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    LjzdkTaiR++;
                }
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new ov(obj4);
        }
        if (wZgCypW(i4) < wZgCypW / 2) {
            return VqSO4Lt(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new ru(i3, i2, i4, objArr, objArr2);
    }

    public static int wZgCypW(int i) {
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit += highestOneBit;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        }
        if (max < 1073741824) {
            return 1073741824;
        }
        Analytics_hLre3N.wZgCypW("collection too large");
        return 0;
    }

    @Override // defpackage.DataModel_dk
    public km ETXmI() {
        km kmVar = this.AAWjF6fH;
        if (kmVar != null) {
            return kmVar;
        }
        km K9OlLG = K9OlLG();
        this.AAWjF6fH = K9OlLG;
        return K9OlLG;
    }

    public km K9OlLG() {
        Object[] array = toArray(DataModel_dk.ADIKda);
        rk rkVar = km.AAWjF6fH;
        return km.K9OlLG(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ip) && (this instanceof ru) && (((ip) obj) instanceof ru) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }
}
