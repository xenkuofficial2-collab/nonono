package com.google.protobuf;

import defpackage.GfFprWvyJ;
import defpackage.HR4BK;
import defpackage.KKZpE3;
import defpackage.NVX7Z3;
import defpackage.OHcOk;
import defpackage.W9I6SzU;
import defpackage.cfsmx7;
import defpackage.fYtANAXOh;
import defpackage.ld9AgrP2i;
import defpackage.n6fEPxr;
import defpackage.oEssMy;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class YxwFqnhGZ {
    public static final SLua6ZE ezDzCv6;
    public static final Class f6rOkeW;
    public static final SLua6ZE whjgU;

    static {
        Class<?> cls;
        Class<?> cls2;
        SLua6ZE sLua6ZE = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f6rOkeW = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                sLua6ZE = (SLua6ZE) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        whjgU = sLua6ZE;
        ezDzCv6 = new SLua6ZE();
    }

    public static Object AAWjF6fH(Object obj, int i, AbstractList abstractList, GfFprWvyJ gfFprWvyJ, Object obj2, SLua6ZE sLua6ZE) {
        if (gfFprWvyJ == null) {
            return obj2;
        }
        int size = abstractList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) abstractList.get(i3);
            int intValue = num.intValue();
            if (gfFprWvyJ.findValueByNumber(intValue) != null) {
                if (i3 != i2) {
                    abstractList.set(i2, num);
                }
                i2++;
            } else {
                obj2 = LyrUgTu(obj, i, intValue, obj2, sLua6ZE);
            }
        }
        if (i2 != size) {
            abstractList.subList(i2, size).clear();
        }
        return obj2;
    }

    public static int ADIKda(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof HR4BK)) {
            int i2 = 0;
            while (i < size) {
                i2 += NVX7Z3.l844Z(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = 0;
        while (i < size) {
            hr4bk.pCMOplmOO(i);
            i3 += NVX7Z3.l844Z(hr4bk.AAWjF6fH[i]);
            i++;
        }
        return i3;
    }

    public static void ETXmI(SLua6ZE sLua6ZE, Object obj, Object obj2) {
        sLua6ZE.getClass();
        V1u4irID v1u4irID = (V1u4irID) obj;
        oEssMy oessmy = v1u4irID.unknownFields;
        oEssMy oessmy2 = ((V1u4irID) obj2).unknownFields;
        oEssMy oessmy3 = oEssMy.UgSSdblux;
        if (!oessmy3.equals(oessmy2)) {
            if (oessmy3.equals(oessmy)) {
                oessmy = oEssMy.l844Z(oessmy, oessmy2);
            } else {
                oessmy.getClass();
                if (!oessmy2.equals(oessmy3)) {
                    oessmy.f6rOkeW();
                    int i = oessmy.f6rOkeW + oessmy2.f6rOkeW;
                    oessmy.whjgU(i);
                    System.arraycopy(oessmy2.whjgU, 0, oessmy.whjgU, oessmy.f6rOkeW, oessmy2.f6rOkeW);
                    System.arraycopy(oessmy2.ezDzCv6, 0, oessmy.ezDzCv6, oessmy.f6rOkeW, oessmy2.f6rOkeW);
                    oessmy.f6rOkeW = i;
                }
            }
        }
        v1u4irID.unknownFields = oessmy;
    }

    public static int HFMOOd6dn(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof HR4BK)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += NVX7Z3.l844Z((longValue >> 63) ^ (longValue << 1));
                i++;
            }
            return i2;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = 0;
        while (i < size) {
            hr4bk.pCMOplmOO(i);
            long j = hr4bk.AAWjF6fH[i];
            i3 += NVX7Z3.l844Z((j >> 63) ^ (j << 1));
            i++;
        }
        return i3;
    }

    public static void JDp16(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.nccOKIk2y(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += NVX7Z3.ul9uLJUM(((Integer) list.get(i4)).intValue());
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.efpUr(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void K9OlLG(int i, List list, ld9AgrP2i ld9agrp2i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ld9agrp2i.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((NVX7Z3) ld9agrp2i.AAWjF6fH).AAWjF6fH(i, (OHcOk) list.get(i2));
        }
    }

    public static void LjzdkTaiR(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.K9OlLG(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += NVX7Z3.l844Z(((Integer) list.get(i4)).intValue());
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.VqSO4Lt(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static Object LyrUgTu(Object obj, int i, int i2, Object obj2, SLua6ZE sLua6ZE) {
        if (obj2 == null) {
            sLua6ZE.getClass();
            obj2 = SLua6ZE.f6rOkeW(obj);
        }
        sLua6ZE.getClass();
        ((oEssMy) obj2).UgSSdblux(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void O6GpiiET(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                nvx7z3.getClass();
                nvx7z3.ETXmI(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 4;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.yzolvGg(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static Object QVd7WzeM(Object obj, int i, List list, KKZpE3 kKZpE3, Object obj2, SLua6ZE sLua6ZE) {
        if (kKZpE3 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!kKZpE3.isInRange(intValue)) {
                    obj2 = LyrUgTu(obj, i, intValue, obj2, sLua6ZE);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int intValue2 = num.intValue();
            if (kKZpE3.isInRange(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = LyrUgTu(obj, i, intValue2, obj2, sLua6ZE);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static int UgSSdblux(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cfsmx7)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += NVX7Z3.ul9uLJUM((intValue >> 31) ^ (intValue << 1));
                i++;
            }
            return i2;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = 0;
        while (i < size) {
            int ETXmI = cfsmx7Var.ETXmI(i);
            i3 += NVX7Z3.ul9uLJUM((ETXmI >> 31) ^ (ETXmI << 1));
            i++;
        }
        return i3;
    }

    public static void VqSO4Lt(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                nvx7z3.getClass();
                nvx7z3.LyrUgTu(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 8;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.wZgCypW(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void YjE2wtb2(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                nvx7z3.wG8XtF(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += NVX7Z3.l844Z((longValue2 >> 63) ^ (longValue2 << 1));
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            nvx7z3.YjE2wtb2((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    public static void efpUr(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.LyrUgTu(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 8;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.wZgCypW(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int ezDzCv6(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (NVX7Z3.ezDzCv6(i) + 8) * size;
    }

    public static int f6rOkeW(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cfsmx7)) {
            int i2 = 0;
            while (i < size) {
                i2 += NVX7Z3.l844Z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = 0;
        while (i < size) {
            i3 += NVX7Z3.l844Z(cfsmx7Var.ETXmI(i));
            i++;
        }
        return i3;
    }

    public static void kYyJL6z(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.wG8XtF(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += NVX7Z3.l844Z(((Long) list.get(i4)).longValue());
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.YjE2wtb2(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int l844Z(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof HR4BK)) {
            int i2 = 0;
            while (i < size) {
                i2 += NVX7Z3.l844Z(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = 0;
        while (i < size) {
            hr4bk.pCMOplmOO(i);
            i3 += NVX7Z3.l844Z(hr4bk.AAWjF6fH[i]);
            i++;
        }
        return i3;
    }

    public static void nccOKIk2y(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.ETXmI(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 4;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.yzolvGg(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static int pCMOplmOO(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cfsmx7)) {
            int i2 = 0;
            while (i < size) {
                i2 += NVX7Z3.ul9uLJUM(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = 0;
        while (i < size) {
            i3 += NVX7Z3.ul9uLJUM(cfsmx7Var.ETXmI(i));
            i++;
        }
        return i3;
    }

    public static void qLct9R1Ik(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.K9OlLG(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += NVX7Z3.l844Z(((Integer) list.get(i4)).intValue());
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.VqSO4Lt(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void rDKpR1(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.wG8XtF(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += NVX7Z3.l844Z(((Long) list.get(i4)).longValue());
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.YjE2wtb2(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void rGxYDgGQl(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.LyrUgTu(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 8;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.wZgCypW(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void rj2oTU(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.ETXmI(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3 += 4;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.yzolvGg(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void u7AVZt5(int i, List list, ld9AgrP2i ld9agrp2i, W9I6SzU w9I6SzU) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ld9agrp2i.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((NVX7Z3) ld9agrp2i.AAWjF6fH).rj2oTU(i, (fYtANAXOh) list.get(i2), w9I6SzU);
        }
    }

    public static int ul9uLJUM(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cfsmx7)) {
            int i2 = 0;
            while (i < size) {
                i2 += NVX7Z3.l844Z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = 0;
        while (i < size) {
            i3 += NVX7Z3.l844Z(cfsmx7Var.ETXmI(i));
            i++;
        }
        return i3;
    }

    public static void v1apS(int i, List list, ld9AgrP2i ld9agrp2i, W9I6SzU w9I6SzU) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ld9agrp2i.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ld9agrp2i.K9OlLG(i, list.get(i2), w9I6SzU);
        }
    }

    public static void wDcZsq(int i, List list, ld9AgrP2i ld9agrp2i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!(list instanceof n6fEPxr)) {
            while (i2 < list.size()) {
                nvx7z3.LjzdkTaiR(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        n6fEPxr n6fepxr = (n6fEPxr) list;
        while (i2 < list.size()) {
            Object QVd7WzeM = n6fepxr.QVd7WzeM(i2);
            if (QVd7WzeM instanceof String) {
                nvx7z3.LjzdkTaiR(i, (String) QVd7WzeM);
            } else {
                nvx7z3.AAWjF6fH(i, (OHcOk) QVd7WzeM);
            }
            i2++;
        }
    }

    public static void wG8XtF(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nvx7z3.nccOKIk2y(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += NVX7Z3.ul9uLJUM((intValue2 >> 31) ^ (intValue2 << 1));
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            nvx7z3.efpUr((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    public static void wZgCypW(int i, List list, ld9AgrP2i ld9agrp2i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                nvx7z3.pCMOplmOO(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        nvx7z3.u7AVZt5(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = NVX7Z3.whjgU;
            i3++;
        }
        nvx7z3.efpUr(i3);
        while (i2 < list.size()) {
            nvx7z3.HFMOOd6dn(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int whjgU(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (NVX7Z3.ezDzCv6(i) + 4) * size;
    }

    public static boolean yzolvGg(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
