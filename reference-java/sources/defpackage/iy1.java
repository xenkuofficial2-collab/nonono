package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class iy1 extends g8 {
    public static final /* synthetic */ int QVd7WzeM = 0;
    public final HashMap AAWjF6fH;
    public final Object[] ADIKda;
    public final int[] HFMOOd6dn;
    public final int[] UgSSdblux;
    public final w62 ezDzCv6;
    public final int l844Z;
    public final g8[] pCMOplmOO;
    public final int ul9uLJUM;
    public final int whjgU;

    public iy1(g8[] g8VarArr, Object[] objArr, w62 w62Var) {
        this.ezDzCv6 = w62Var;
        this.whjgU = w62Var.whjgU.length;
        this.pCMOplmOO = g8VarArr;
        int length = g8VarArr.length;
        this.UgSSdblux = new int[length];
        this.HFMOOd6dn = new int[length];
        this.ADIKda = objArr;
        this.AAWjF6fH = new HashMap();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < g8VarArr.length) {
            g8 g8Var = g8VarArr[i];
            this.pCMOplmOO[i4] = g8Var;
            this.HFMOOd6dn[i4] = i2;
            this.UgSSdblux[i4] = i3;
            i2 += g8Var.f6rOkeW();
            i3 += this.pCMOplmOO[i4].ezDzCv6();
            this.AAWjF6fH.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.ul9uLJUM = i2;
        this.l844Z = i3;
    }

    @Override // defpackage.g8
    public final int AAWjF6fH(boolean Ads_z) {
        int i;
        int i2 = this.whjgU;
        if (i2 != 0) {
            if (Ads_z) {
                int[] iArr = this.ezDzCv6.whjgU;
                int length = iArr.length;
                i = length > 0 ? iArr[length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            do {
                g8[] g8VarArr = this.pCMOplmOO;
                if (!g8VarArr[i].HFMOOd6dn()) {
                    return g8VarArr[i].AAWjF6fH(Ads_z) + this.HFMOOd6dn[i];
                }
                i = VqSO4Lt(i, Ads_z);
            } while (i != -1);
        }
        return -1;
    }

    @Override // defpackage.g8
    public final int ADIKda(int i) {
        int[] iArr = this.HFMOOd6dn;
        int qLct9R1Ik = to0.qLct9R1Ik(iArr, i + 1, false, false);
        int i2 = iArr[qLct9R1Ik];
        g8[] g8VarArr = this.pCMOplmOO;
        int ADIKda = g8VarArr[qLct9R1Ik].ADIKda(i - i2);
        if (ADIKda != -1) {
            return i2 + ADIKda;
        }
        int VqSO4Lt = VqSO4Lt(qLct9R1Ik, false);
        while (VqSO4Lt != -1 && g8VarArr[VqSO4Lt].HFMOOd6dn()) {
            VqSO4Lt = VqSO4Lt(VqSO4Lt, false);
        }
        if (VqSO4Lt == -1) {
            return -1;
        }
        return g8VarArr[VqSO4Lt].AAWjF6fH(false) + iArr[VqSO4Lt];
    }

    public final int K9OlLG(int i, boolean Ads_z) {
        if (!Ads_z) {
            if (i >= this.whjgU - 1) {
                return -1;
            }
            return i + 1;
        }
        w62 w62Var = this.ezDzCv6;
        int i2 = w62Var.ezDzCv6[i] + 1;
        int[] iArr = w62Var.whjgU;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    @Override // defpackage.g8
    public final int QVd7WzeM(boolean Ads_z) {
        if (this.whjgU != 0) {
            int i = 0;
            if (Ads_z) {
                int[] iArr = this.ezDzCv6.whjgU;
                i = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                g8[] g8VarArr = this.pCMOplmOO;
                if (!g8VarArr[i].HFMOOd6dn()) {
                    return g8VarArr[i].QVd7WzeM(Ads_z) + this.HFMOOd6dn[i];
                }
                i = K9OlLG(i, Ads_z);
            } while (i != -1);
        }
        return -1;
    }

    @Override // defpackage.g8
    public final Object UgSSdblux(int i) {
        int[] iArr = this.UgSSdblux;
        int qLct9R1Ik = to0.qLct9R1Ik(iArr, i + 1, false, false);
        return Pair.create(this.ADIKda[qLct9R1Ik], this.pCMOplmOO[qLct9R1Ik].UgSSdblux(i - iArr[qLct9R1Ik]));
    }

    public final int VqSO4Lt(int i, boolean Ads_z) {
        if (!Ads_z) {
            if (i <= 0) {
                return -1;
            }
            return i - 1;
        }
        w62 w62Var = this.ezDzCv6;
        int i2 = w62Var.ezDzCv6[i] - 1;
        if (i2 >= 0) {
            return w62Var.whjgU[i2];
        }
        return -1;
    }

    @Override // defpackage.g8
    public final int ezDzCv6() {
        return this.l844Z;
    }

    @Override // defpackage.g8
    public final int f6rOkeW() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.g8
    public final int l844Z(Object obj) {
        int l844Z;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.AAWjF6fH.get(obj2);
            int intValue = num == null ? -1 : num.intValue();
            if (intValue != -1 && (l844Z = this.pCMOplmOO[intValue].l844Z(obj3)) != -1) {
                return this.UgSSdblux[intValue] + l844Z;
            }
        }
        return -1;
    }

    @Override // defpackage.g8
    public final int pCMOplmOO(int i, int i2, boolean Ads_z) {
        int[] iArr = this.HFMOOd6dn;
        int qLct9R1Ik = to0.qLct9R1Ik(iArr, i + 1, false, false);
        int i3 = iArr[qLct9R1Ik];
        g8[] g8VarArr = this.pCMOplmOO;
        int pCMOplmOO = g8VarArr[qLct9R1Ik].pCMOplmOO(i - i3, i2 != 2 ? i2 : 0, Ads_z);
        if (pCMOplmOO != -1) {
            return i3 + pCMOplmOO;
        }
        int K9OlLG = K9OlLG(qLct9R1Ik, Ads_z);
        while (K9OlLG != -1 && g8VarArr[K9OlLG].HFMOOd6dn()) {
            K9OlLG = K9OlLG(K9OlLG, Ads_z);
        }
        if (K9OlLG != -1) {
            return g8VarArr[K9OlLG].QVd7WzeM(Ads_z) + iArr[K9OlLG];
        }
        if (i2 == 2) {
            return QVd7WzeM(Ads_z);
        }
        return -1;
    }

    @Override // defpackage.g8
    public final a7 ul9uLJUM(int i, a7 a7Var, boolean Ads_z) {
        int[] iArr = this.UgSSdblux;
        int qLct9R1Ik = to0.qLct9R1Ik(iArr, i + 1, false, false);
        int i2 = this.HFMOOd6dn[qLct9R1Ik];
        this.pCMOplmOO[qLct9R1Ik].ul9uLJUM(i - iArr[qLct9R1Ik], a7Var, Ads_z);
        a7Var.ezDzCv6 += i2;
        if (Ads_z) {
            Object obj = this.ADIKda[qLct9R1Ik];
            Object obj2 = a7Var.whjgU;
            obj2.getClass();
            a7Var.whjgU = Pair.create(obj, obj2);
        }
        return a7Var;
    }

    @Override // defpackage.g8
    public final a7 wZgCypW(Object obj, a7 a7Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.AAWjF6fH.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i = this.HFMOOd6dn[intValue];
        this.pCMOplmOO[intValue].wZgCypW(obj3, a7Var);
        a7Var.ezDzCv6 += i;
        a7Var.whjgU = obj;
        return a7Var;
    }

    @Override // defpackage.g8
    public final o7 whjgU(int i, o7 o7Var, long j) {
        int[] iArr = this.HFMOOd6dn;
        int qLct9R1Ik = to0.qLct9R1Ik(iArr, i + 1, false, false);
        int i2 = iArr[qLct9R1Ik];
        int i3 = this.UgSSdblux[qLct9R1Ik];
        this.pCMOplmOO[qLct9R1Ik].whjgU(i - i2, o7Var, j);
        Object obj = this.ADIKda[qLct9R1Ik];
        Object obj2 = o7.yzolvGg;
        Object obj3 = o7Var.f6rOkeW;
        if (obj2 != obj3) {
            obj = Pair.create(obj, obj3);
        }
        o7Var.f6rOkeW = obj;
        o7Var.QVd7WzeM += i3;
        o7Var.ETXmI += i3;
        return o7Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iy1(List list, w62 w62Var) {
        this(r0, r1, w62Var);
        g8[] g8VarArr = new g8[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            g8VarArr[i2] = ((mx1) it.next()).ul9uLJUM();
            i2++;
        }
        Object[] objArr = new Object[list.size()];
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((mx1) it2.next()).f6rOkeW();
            i++;
        }
    }
}
