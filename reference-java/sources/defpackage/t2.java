package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class t2 implements Comparator {
    public final boolean ADIKda;

    public t2(boolean Ads_z) {
        this.ADIKda = Ads_z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb A[RETURN] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int length;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int Ads_i8 = iArr[6];
        int UI_i9 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, Ads_i8);
        int i10 = UI_i9 % 496612959;
        w2 w2Var = (w2) obj;
        w2 w2Var2 = (w2) obj2;
        int i11 = w2Var.HFMOOd6dn;
        if (i11 != w2Var2.HFMOOd6dn) {
            Analytics_hLre3N.whjgU();
            return 0;
        }
        int i12 = i10 ^ QVd7WzeM;
        try {
            if (i11 == 0) {
                throw null;
            }
            int i13 = i11 + i12;
            boolean Ads_z = this.ADIKda;
            switch (i13) {
                case 1:
                    if (Ads_z) {
                        return w2Var.ETXmI() != w2Var2.ETXmI() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(w2Var.yzolvGg(), w2Var2.yzolvGg());
                case 3:
                    b2 LyrUgTu = w2Var.LyrUgTu();
                    b2 LyrUgTu2 = w2Var2.LyrUgTu();
                    int i14 = 0;
                    while (true) {
                        length = LyrUgTu.f6rOkeW.length;
                        if (i < length && i14 < LyrUgTu2.f6rOkeW.length) {
                            int compare = Integer.compare(b2.UgSSdblux(LyrUgTu.whjgU(i)), b2.UgSSdblux(LyrUgTu2.whjgU(i14)));
                            if (compare != 0) {
                                return compare;
                            }
                            i++;
                            i14++;
                        }
                    }
                    return Integer.compare(length, LyrUgTu2.f6rOkeW.length);
                case 4:
                    List wZgCypW = w2Var.wZgCypW();
                    List wZgCypW2 = w2Var2.wZgCypW();
                    Iterator it = ((ArrayList) wZgCypW).iterator();
                    Iterator it2 = ((ArrayList) wZgCypW2).iterator();
                    while (it.hasNext()) {
                        if (it2.hasNext()) {
                            int compare2 = compare(it.next(), it2.next());
                            if (compare2 != 0) {
                                return compare2;
                            }
                        }
                    }
                    if (it2.hasNext()) {
                        return -1;
                    }
                    break;
                case 5:
                    if (Ads_z) {
                        if (w2Var.K9OlLG() != w2Var2.K9OlLG()) {
                        }
                    }
                    throw new IllegalArgumentException();
                case 6:
                    return Double.compare(w2Var.VqSO4Lt(), w2Var2.VqSO4Lt());
            }
        } catch (u2 e) {
            throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
        }
    }
}
