package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class i22 {
    public static final lz1 f6rOkeW;

    static {
        int i = vz1.f6rOkeW;
        f6rOkeW = new lz1(7);
    }

    public static int AAWjF6fH(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += yz1.wG8XtF(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int ADIKda(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r02)) {
            int i2 = 0;
            while (i < size) {
                i2 += yz1.wG8XtF(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        r02 r02Var = (r02) list;
        int i3 = 0;
        while (i < size) {
            i3 += yz1.wG8XtF(r02Var.UgSSdblux(i));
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
            i += yz1.wG8XtF((longValue >> 63) ^ (longValue + longValue));
        }
        return i;
    }

    public static int HFMOOd6dn(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (yz1.efpUr(i << 3) + 4) * size;
    }

    public static void K9OlLG(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i2)).booleanValue();
                yz1Var.wDcZsq(11);
                yz1Var.lfEweIeJ(i << 3);
                byte[] bArr = yz1Var.QVd7WzeM;
                int i3 = yz1Var.yzolvGg;
                bArr[i3] = booleanValue;
                yz1Var.yzolvGg = i3 + 1;
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            i4++;
        }
        yz1Var.w1oFEcp8(i4);
        while (i2 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i2)).booleanValue();
            if (yz1Var.yzolvGg == yz1Var.ETXmI) {
                yz1Var.YjE2wtb2();
            }
            byte[] bArr2 = yz1Var.QVd7WzeM;
            int i6 = yz1Var.yzolvGg;
            bArr2[i6] = booleanValue2;
            yz1Var.yzolvGg = i6 + 1;
            i2++;
        }
    }

    public static void LjzdkTaiR(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.UhKhm3qDn(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += yz1.wG8XtF(((Long) list.get(i4)).longValue());
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.EdgpIq(((Long) list.get(i2)).longValue());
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
            i += yz1.wG8XtF(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void O6GpiiET(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.IexGxNR(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.BeCsUfuE(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int QVd7WzeM(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r02)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += yz1.efpUr((intValue >> 31) ^ (intValue + intValue));
                i++;
            }
            return i2;
        }
        r02 r02Var = (r02) list;
        int i3 = 0;
        while (i < size) {
            int UgSSdblux = r02Var.UgSSdblux(i);
            i3 += yz1.efpUr((UgSSdblux >> 31) ^ (UgSSdblux + UgSSdblux));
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
        if (!(list instanceof r02)) {
            int i2 = 0;
            while (i < size) {
                i2 += yz1.wG8XtF(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        r02 r02Var = (r02) list;
        int i3 = 0;
        while (i < size) {
            i3 += yz1.wG8XtF(r02Var.UgSSdblux(i));
            i++;
        }
        return i3;
    }

    public static void VqSO4Lt(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.jFnKp(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.HyZdy(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void ezDzCv6(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    yz1Var.NypfFTf(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += yz1.efpUr(((Integer) list.get(i4)).intValue());
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                yz1Var.w1oFEcp8(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                yz1Var.NypfFTf(i, r02Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            i5 += yz1.efpUr(r02Var.UgSSdblux(i6));
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            yz1Var.w1oFEcp8(r02Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void f6rOkeW(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    yz1Var.NypfFTf(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += yz1.efpUr((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                yz1Var.w1oFEcp8((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                int UgSSdblux = r02Var.UgSSdblux(i2);
                yz1Var.NypfFTf(i, (UgSSdblux >> 31) ^ (UgSSdblux + UgSSdblux));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            int UgSSdblux2 = r02Var.UgSSdblux(i6);
            i5 += yz1.efpUr((UgSSdblux2 >> 31) ^ (UgSSdblux2 + UgSSdblux2));
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            int UgSSdblux3 = r02Var.UgSSdblux(i2);
            yz1Var.w1oFEcp8((UgSSdblux3 >> 31) ^ (UgSSdblux3 + UgSSdblux3));
            i2++;
        }
    }

    public static void kYyJL6z(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    yz1Var.IexGxNR(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                yz1Var.BeCsUfuE(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                yz1Var.IexGxNR(i, r02Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            r02Var.UgSSdblux(i6);
            i5 += 4;
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            yz1Var.BeCsUfuE(r02Var.UgSSdblux(i2));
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
        return (yz1.efpUr(i << 3) + 8) * size;
    }

    public static void qLct9R1Ik(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    yz1Var.DeqBrqJkz(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += yz1.wG8XtF(((Integer) list.get(i4)).intValue());
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                yz1Var.nxY6Wnl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                yz1Var.DeqBrqJkz(i, r02Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            i5 += yz1.wG8XtF(r02Var.UgSSdblux(i6));
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            yz1Var.nxY6Wnl(r02Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void rGxYDgGQl(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.jFnKp(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.HyZdy(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void rj2oTU(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    yz1Var.IexGxNR(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                yz1Var.BeCsUfuE(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                yz1Var.IexGxNR(i, r02Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            r02Var.UgSSdblux(i6);
            i5 += 4;
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            yz1Var.BeCsUfuE(r02Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void u7AVZt5(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.jFnKp(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.HyZdy(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void ul9uLJUM(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                yz1Var.UhKhm3qDn(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += yz1.wG8XtF(((Long) list.get(i4)).longValue());
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            yz1Var.EdgpIq(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void v1apS(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof r02)) {
            if (!Ads_z) {
                while (i2 < list.size()) {
                    yz1Var.DeqBrqJkz(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yz1Var.udFZ2CUi(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += yz1.wG8XtF(((Integer) list.get(i4)).intValue());
            }
            yz1Var.w1oFEcp8(i3);
            while (i2 < list.size()) {
                yz1Var.nxY6Wnl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        r02 r02Var = (r02) list;
        if (!Ads_z) {
            while (i2 < r02Var.QVd7WzeM) {
                yz1Var.DeqBrqJkz(i, r02Var.UgSSdblux(i2));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < r02Var.QVd7WzeM; i6++) {
            i5 += yz1.wG8XtF(r02Var.UgSSdblux(i6));
        }
        yz1Var.w1oFEcp8(i5);
        while (i2 < r02Var.QVd7WzeM) {
            yz1Var.nxY6Wnl(r02Var.UgSSdblux(i2));
            i2++;
        }
    }

    public static void wZgCypW(Object obj, Object obj2) {
        q02 q02Var = (q02) obj;
        r22 r22Var = q02Var.zzc;
        r22 r22Var2 = ((q02) obj2).zzc;
        r22 r22Var3 = r22.l844Z;
        if (!r22Var3.equals(r22Var2)) {
            if (r22Var3.equals(r22Var)) {
                r22Var.getClass();
                r22Var2.getClass();
                int[] copyOf = Arrays.copyOf(r22Var.f6rOkeW, 0);
                System.arraycopy(r22Var2.f6rOkeW, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(r22Var.whjgU, 0);
                System.arraycopy(r22Var2.whjgU, 0, copyOf2, 0, 0);
                r22Var = new r22(copyOf, copyOf2, true);
            } else {
                r22Var.getClass();
                if (!r22Var2.equals(r22Var3)) {
                    if (!r22Var.ul9uLJUM) {
                        Analytics_xd5R7wH.whjgU();
                        return;
                    } else {
                        System.arraycopy(r22Var2.f6rOkeW, 0, r22Var.f6rOkeW, 0, 0);
                        System.arraycopy(r22Var2.whjgU, 0, r22Var.whjgU, 0, 0);
                    }
                }
            }
        }
        q02Var.zzc = r22Var;
    }

    public static void whjgU(int i, List list, Billing_jm jmVar, boolean Ads_z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        int i2 = 0;
        if (!Ads_z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                yz1Var.UhKhm3qDn(i, (longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
            return;
        }
        yz1Var.udFZ2CUi(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += yz1.wG8XtF((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        yz1Var.w1oFEcp8(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            yz1Var.EdgpIq((longValue3 >> 63) ^ (longValue3 + longValue3));
            i2++;
        }
    }

    public static int yzolvGg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r02)) {
            int i2 = 0;
            while (i < size) {
                i2 += yz1.efpUr(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        r02 r02Var = (r02) list;
        int i3 = 0;
        while (i < size) {
            i3 += yz1.efpUr(r02Var.UgSSdblux(i));
            i++;
        }
        return i3;
    }
}
