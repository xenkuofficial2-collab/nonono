package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class xk1 {
    public static final MLInfer_gb1 f6rOkeW;

    static {
        int i = dk0.f6rOkeW;
        f6rOkeW = new MLInfer_gb1(22);
    }

    public static int AAWjF6fH(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += UI_gvdXcGa4.j8bBm6Bc(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int ADIKda(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c01)) {
            int i2 = 0;
            while (i < size) {
                i2 += UI_gvdXcGa4.j8bBm6Bc(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        c01 c01Var = (c01) list;
        int i3 = 0;
        while (i < size) {
            i3 += UI_gvdXcGa4.j8bBm6Bc(c01Var.UgSSdblux(i));
            i++;
        }
        return i3;
    }

    public static int ETXmI(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += UI_gvdXcGa4.j8bBm6Bc((longValue >> 63) ^ (longValue + longValue));
        }
        return i;
    }

    public static int HFMOOd6dn(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (UI_gvdXcGa4.lfEweIeJ(i << 3) + 4) * size;
    }

    public static void K9OlLG(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                gvdxcga4.wDcZsq(i << 3);
                gvdxcga4.K9OlLG(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.K9OlLG(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void LjzdkTaiR(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.JDp16(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += UI_gvdXcGa4.j8bBm6Bc(((Long) list.get(i4)).longValue());
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.rDKpR1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int LyrUgTu(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += UI_gvdXcGa4.j8bBm6Bc(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void O6GpiiET(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.v1apS(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.LjzdkTaiR(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int QVd7WzeM(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c01)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += UI_gvdXcGa4.lfEweIeJ((intValue >> 31) ^ (intValue + intValue));
                i++;
            }
            return i2;
        }
        c01 c01Var = (c01) list;
        int i3 = 0;
        while (i < size) {
            int UgSSdblux = c01Var.UgSSdblux(i);
            i3 += UI_gvdXcGa4.lfEweIeJ((UgSSdblux >> 31) ^ (UgSSdblux + UgSSdblux));
            i++;
        }
        return i3;
    }

    public static int UgSSdblux(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c01)) {
            int i2 = 0;
            while (i < size) {
                i2 += UI_gvdXcGa4.j8bBm6Bc(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        c01 c01Var = (c01) list;
        int i3 = 0;
        while (i < size) {
            i3 += UI_gvdXcGa4.j8bBm6Bc(c01Var.UgSSdblux(i));
            i++;
        }
        return i3;
    }

    public static void VqSO4Lt(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.kYyJL6z(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.u7AVZt5(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void ezDzCv6(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    gvdxcga4.YjE2wtb2(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += UI_gvdXcGa4.lfEweIeJ(((Integer) list.get(i4)).intValue());
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                gvdxcga4.wDcZsq(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                gvdxcga4.YjE2wtb2(i, c01Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            i5 += UI_gvdXcGa4.lfEweIeJ(c01Var.UgSSdblux(i6));
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            gvdxcga4.wDcZsq(c01Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void f6rOkeW(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    gvdxcga4.YjE2wtb2(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += UI_gvdXcGa4.lfEweIeJ((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                gvdxcga4.wDcZsq((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                int UgSSdblux = c01Var.UgSSdblux(i2);
                gvdxcga4.YjE2wtb2(i, (UgSSdblux >> 31) ^ (UgSSdblux + UgSSdblux));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            int UgSSdblux2 = c01Var.UgSSdblux(i6);
            i5 += UI_gvdXcGa4.lfEweIeJ((UgSSdblux2 >> 31) ^ (UgSSdblux2 + UgSSdblux2));
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            int UgSSdblux3 = c01Var.UgSSdblux(i2);
            gvdxcga4.wDcZsq((UgSSdblux3 >> 31) ^ (UgSSdblux3 + UgSSdblux3));
            i2++;
        }
    }

    public static void kYyJL6z(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    gvdxcga4.v1apS(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                gvdxcga4.LjzdkTaiR(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                gvdxcga4.v1apS(i, c01Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            c01Var.UgSSdblux(i6);
            i5 += 4;
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            gvdxcga4.LjzdkTaiR(c01Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static boolean l844Z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int pCMOplmOO(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (UI_gvdXcGa4.lfEweIeJ(i << 3) + 8) * size;
    }

    public static void qLct9R1Ik(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    gvdxcga4.nccOKIk2y(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += UI_gvdXcGa4.j8bBm6Bc(((Integer) list.get(i4)).intValue());
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                gvdxcga4.efpUr(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                gvdxcga4.nccOKIk2y(i, c01Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            i5 += UI_gvdXcGa4.j8bBm6Bc(c01Var.UgSSdblux(i6));
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            gvdxcga4.efpUr(c01Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void rGxYDgGQl(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.kYyJL6z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.u7AVZt5(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void rj2oTU(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    gvdxcga4.v1apS(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                gvdxcga4.LjzdkTaiR(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                gvdxcga4.v1apS(i, c01Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            c01Var.UgSSdblux(i6);
            i5 += 4;
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            gvdxcga4.LjzdkTaiR(c01Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void u7AVZt5(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.kYyJL6z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.u7AVZt5(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void ul9uLJUM(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                gvdxcga4.JDp16(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += UI_gvdXcGa4.j8bBm6Bc(((Long) list.get(i4)).longValue());
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            gvdxcga4.rDKpR1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void v1apS(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof c01)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    gvdxcga4.nccOKIk2y(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gvdxcga4.wG8XtF(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += UI_gvdXcGa4.j8bBm6Bc(((Integer) list.get(i4)).intValue());
            }
            gvdxcga4.wDcZsq(i3);
            while (i2 < list.size()) {
                gvdxcga4.efpUr(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c01 c01Var = (c01) list;
        if (!Ads_z) {
            while (i2 < c01Var.QVd7WzeM) {
                gvdxcga4.nccOKIk2y(i, c01Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c01Var.QVd7WzeM; i6++) {
            i5 += UI_gvdXcGa4.j8bBm6Bc(c01Var.UgSSdblux(i6));
        }
        gvdxcga4.wDcZsq(i5);
        while (i2 < c01Var.QVd7WzeM) {
            gvdxcga4.efpUr(c01Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void wZgCypW(Object obj, Object obj2) {
        sz0 sz0Var = (sz0) obj;
        zr1 zr1Var = sz0Var.zzc;
        zr1 zr1Var2 = ((sz0) obj2).zzc;
        zr1 zr1Var3 = zr1.UgSSdblux;
        if (!zr1Var3.equals(zr1Var2)) {
            if (zr1Var3.equals(zr1Var)) {
                int i = zr1Var.f6rOkeW + zr1Var2.f6rOkeW;
                int[] copyOf = Arrays.copyOf(zr1Var.whjgU, i);
                System.arraycopy(zr1Var2.whjgU, 0, copyOf, zr1Var.f6rOkeW, zr1Var2.f6rOkeW);
                Object[] copyOf2 = Arrays.copyOf(zr1Var.ezDzCv6, i);
                System.arraycopy(zr1Var2.ezDzCv6, 0, copyOf2, zr1Var.f6rOkeW, zr1Var2.f6rOkeW);
                zr1Var = new zr1(i, copyOf, copyOf2, true);
            } else {
                zr1Var.getClass();
                if (!zr1Var2.equals(zr1Var3)) {
                    if (!zr1Var.l844Z) {
                        Analytics_xd5R7wH.whjgU();
                        return;
                    }
                    int i2 = zr1Var.f6rOkeW + zr1Var2.f6rOkeW;
                    zr1Var.l844Z(i2);
                    System.arraycopy(zr1Var2.whjgU, 0, zr1Var.whjgU, zr1Var.f6rOkeW, zr1Var2.f6rOkeW);
                    System.arraycopy(zr1Var2.ezDzCv6, 0, zr1Var.ezDzCv6, zr1Var.f6rOkeW, zr1Var2.f6rOkeW);
                    zr1Var.f6rOkeW = i2;
                }
            }
        }
        sz0Var.zzc = zr1Var;
    }

    public static void whjgU(int i, List list, zk zkVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gvdxcga4.JDp16(i, (longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
            return;
        }
        gvdxcga4.wG8XtF(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += UI_gvdXcGa4.j8bBm6Bc((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        gvdxcga4.wDcZsq(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            gvdxcga4.rDKpR1((longValue3 >> 63) ^ (longValue3 + longValue3));
            i2++;
        }
    }

    public static int yzolvGg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof c01)) {
            int i2 = 0;
            while (i < size) {
                i2 += UI_gvdXcGa4.lfEweIeJ(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        c01 c01Var = (c01) list;
        int i3 = 0;
        while (i < size) {
            i3 += UI_gvdXcGa4.lfEweIeJ(c01Var.UgSSdblux(i));
            i++;
        }
        return i3;
    }
}
