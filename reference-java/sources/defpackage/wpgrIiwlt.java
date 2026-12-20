package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class wpgrIiwlt {
    public static final wpgrIiwlt f6rOkeW = new wpgrIiwlt();
    public static final gUgBW1mY whjgU = new gUgBW1mY(7);
    public static final LinkedHashMap ezDzCv6 = new LinkedHashMap();
    public static final UI_UCRH6ME ul9uLJUM = new UI_UCRH6ME(new t8uXYFVy(1));

    public static float HFMOOd6dn(fGWhN fgwhn, eLs9D els9d, double d) {
        return (float) ((((((d * 180.0d) / 3.141592653589793d) * (fgwhn.ul9uLJUM - fgwhn.ezDzCv6)) / 90.0d) * (Math.abs(els9d.l844Z) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(els9d.l844Z, -500.0f, 500.0f) : 100.0f)) / 100.0d);
    }

    public static String ezDzCv6(String str, String str2) {
        return v9PYFr2V.ETXmI(str, "/", str2);
    }

    public static KezeJwhXs f6rOkeW(xUcmJ xucmj, long j) {
        Object next;
        ArrayList arrayList = xucmj.ezDzCv6;
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            HashMap hashMap = xucmj.f6rOkeW;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((KezeJwhXs) obj).f6rOkeW <= j) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            KezeJwhXs kezeJwhXs = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j2 = ((KezeJwhXs) next).f6rOkeW;
                    do {
                        Object next2 = it.next();
                        long j3 = ((KezeJwhXs) next2).f6rOkeW;
                        if (j2 < j3) {
                            next = next2;
                            j2 = j3;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            KezeJwhXs kezeJwhXs2 = (KezeJwhXs) next;
            long j4 = -1;
            for (Object obj2 : hashMap.keySet()) {
                obj2.getClass();
                long longValue = ((Number) obj2).longValue();
                if (1 + j4 <= longValue && longValue <= j) {
                    j4 = longValue;
                }
            }
            if (kezeJwhXs2 == null || kezeJwhXs2.f6rOkeW < j4) {
                KezeJwhXs kezeJwhXs3 = (KezeJwhXs) hashMap.get(Long.valueOf(j4));
                if (kezeJwhXs3 != null) {
                    kezeJwhXs = new KezeJwhXs(kezeJwhXs3.f6rOkeW, kezeJwhXs3.whjgU, kezeJwhXs3.ezDzCv6, kezeJwhXs3.ul9uLJUM, kezeJwhXs3.l844Z, kezeJwhXs3.UgSSdblux);
                }
            } else {
                arrayList.remove(kezeJwhXs2);
                kezeJwhXs = kezeJwhXs2;
            }
            gugbw1my.A05T2PMh();
            return kezeJwhXs;
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public static KjfnQ l844Z(hykPaUvU hykpauvu, PquFic3D pquFic3D, fGWhN fgwhn, eLs9D els9d, Timeline_DK9QFO dk9qfo, ArrayList arrayList) {
        String str;
        a5hMyo a5hmyo;
        double d;
        fGWhN fgwhn2;
        eNP8ABdjK enp8abdjk;
        fGWhN fgwhn3;
        eLs9D els9d2;
        KjfnQ kjfnQ;
        int i;
        int i2;
        Object obj;
        PquFic3D pquFic3D2 = pquFic3D;
        String str2 = (String) pquFic3D2.whjgU;
        String ezDzCv62 = ezDzCv6(str2, fgwhn.f6rOkeW);
        float f = els9d.ezDzCv6;
        List list = els9d.whjgU;
        float f2 = els9d.ul9uLJUM;
        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(Math.abs(f) <= Float.MAX_VALUE ? els9d.ezDzCv6 : 100.0d, 10.0d, 1000.0d);
        double lfEweIeJ2 = EffectDef_p54LN8d.lfEweIeJ(Math.abs(f2) <= Float.MAX_VALUE ? f2 : 0.25d, 0.0d, 1.0d);
        double d2 = 4000.0d / lfEweIeJ;
        int hashCode = Double.hashCode(lfEweIeJ2) + cJndfciT.AAWjF6fH(lfEweIeJ, cJndfciT.ETXmI(x81uH1X.UgSSdblux(pquFic3D2.f6rOkeW, str2.hashCode() * 31, 31), 31, fgwhn.f6rOkeW), 31);
        arrayList.add(ezDzCv62);
        ArrayList arrayList2 = new ArrayList(list.size());
        try {
            for (eNP8ABdjK enp8abdjk2 : BVWVeKmIb.tDwmhV29(list, 8)) {
                float f3 = enp8abdjk2.ezDzCv6;
                a5hMyo a5hmyo2 = enp8abdjk2.f6rOkeW;
                if (Math.abs(f3) <= Float.MAX_VALUE) {
                    str = ezDzCv62;
                    a5hmyo = a5hmyo2;
                    d = EffectDef_p54LN8d.j8bBm6Bc(enp8abdjk2.ezDzCv6, -500.0f, 500.0f);
                } else {
                    str = ezDzCv62;
                    a5hmyo = a5hmyo2;
                    d = 0.0d;
                }
                double d3 = d;
                int ordinal = (((hashCode * 31) + a5hmyo.ordinal()) * 31) + Double.hashCode(d3);
                int[] iArr = dwdQrx.f6rOkeW;
                int i3 = iArr[a5hmyo.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    if (i3 == 3) {
                        String str3 = enp8abdjk2.whjgU;
                        if (str3 != null) {
                            fgwhn2 = (fGWhN) pquFic3D2.ul9uLJUM;
                            if (!str3.equals(fgwhn2.f6rOkeW)) {
                                Iterator it = ((List) pquFic3D2.ezDzCv6).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    Object next = it.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((fGWhN) next).f6rOkeW, str3)) {
                                        obj = next;
                                        break;
                                    }
                                }
                                fgwhn2 = (fGWhN) obj;
                            }
                        } else {
                            fgwhn2 = null;
                        }
                        if (fgwhn2 == null) {
                            hashCode = (ordinal * 31) + 1835627379;
                            arrayList2.add(new omLOx(enp8abdjk2.f6rOkeW, d3, null, null, null));
                        } else {
                            eLs9D els9d3 = fgwhn2.pCMOplmOO;
                            String str4 = fgwhn2.f6rOkeW;
                            str4.getClass();
                            String str5 = "param:" + str4 + ":value";
                            hashCode = (((((((((((ordinal * 31) + str4.hashCode()) * 31) + Float.hashCode(fgwhn2.ezDzCv6)) * 31) + Float.hashCode(fgwhn2.ul9uLJUM)) * 31) + Float.hashCode(fgwhn2.l844Z)) * 31) + hykpauvu.UgSSdblux(str2, str5).hashCode()) * 31) + Boolean.hashCode(dk9qfo != null && dk9qfo.f6rOkeW(str2, str5));
                            if (!whjgU(fgwhn2) || arrayList.contains(ezDzCv6(str2, str4)) || arrayList.size() >= 4) {
                                pquFic3D2 = pquFic3D;
                                enp8abdjk = enp8abdjk2;
                                fgwhn3 = fgwhn2;
                                els9d2 = els9d3;
                                kjfnQ = null;
                            } else {
                                els9d3.getClass();
                                pquFic3D2 = pquFic3D;
                                enp8abdjk = enp8abdjk2;
                                fGWhN fgwhn4 = fgwhn2;
                                els9d2 = els9d3;
                                kjfnQ = l844Z(hykpauvu, pquFic3D2, fgwhn4, els9d2, dk9qfo, arrayList);
                                fgwhn3 = fgwhn4;
                            }
                            if (kjfnQ != null) {
                                i = ((hashCode * 31) + kjfnQ.HFMOOd6dn) * 31;
                                els9d2.getClass();
                                i2 = Float.hashCode(els9d2.l844Z);
                            } else {
                                if (whjgU(fgwhn3)) {
                                    i = hashCode * 31;
                                    i2 = 1801812339;
                                }
                                arrayList2.add(new omLOx(enp8abdjk.f6rOkeW, d3, fgwhn3, kjfnQ, null));
                            }
                            hashCode = i + i2;
                            arrayList2.add(new omLOx(enp8abdjk.f6rOkeW, d3, fgwhn3, kjfnQ, null));
                        }
                        ezDzCv62 = str;
                    } else if (i3 != 4) {
                        throw new FVZOGnye(false);
                    }
                }
                int i4 = iArr[a5hmyo.ordinal()];
                PiPCnBQ piPCnBQ = i4 != 1 ? i4 != 2 ? PiPCnBQ.ROTATION : PiPCnBQ.POSITION_Y : PiPCnBQ.POSITION_X;
                hdYbi.QVd7WzeM.getClass();
                int hashCode2 = ((ordinal * 31) + hykpauvu.l844Z(str2, Model3D_ts1.yzolvGg(piPCnBQ)).hashCode()) * 31;
                Float HFMOOd6dn = hykpauvu.HFMOOd6dn(str2, piPCnBQ);
                hashCode = hashCode2 + (HFMOOd6dn != null ? HFMOOd6dn.hashCode() : 0);
                if (dk9qfo != null) {
                    OymPr oymPr = BeBZNROm.kYyJL6z;
                    oymPr.getClass();
                    BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                    while (bkdhlj.hasNext()) {
                        BeBZNROm beBZNROm = (BeBZNROm) bkdhlj.next();
                        if (beBZNROm.QVd7WzeM.contains(piPCnBQ)) {
                            hashCode = (hashCode * 31) + Boolean.hashCode(dk9qfo.f6rOkeW(str2, beBZNROm.ADIKda));
                        }
                    }
                }
                arrayList2.add(new omLOx(enp8abdjk2.f6rOkeW, d3, null, null, piPCnBQ));
                ezDzCv62 = str;
            }
            arrayList.remove(arrayList.size() - 1);
            return new KjfnQ(ezDzCv62, (String) pquFic3D2.whjgU, pquFic3D2.f6rOkeW, fgwhn, els9d, arrayList2, hashCode, d2, Math.sqrt(d2) * lfEweIeJ2 * 2.0d, 1.0d / lfEweIeJ);
        } catch (Throwable th) {
            arrayList.remove(arrayList.size() - 1);
            throw th;
        }
    }

    public static boolean whjgU(fGWhN fgwhn) {
        fgwhn.getClass();
        eLs9D els9d = fgwhn.pCMOplmOO;
        return (els9d == null || !els9d.f6rOkeW || els9d.whjgU.isEmpty()) ? false : true;
    }

    public final float ADIKda(hykPaUvU hykpauvu, String str, long j, List list, fGWhN fgwhn, eLs9D els9d, float f, long j2, Timeline_DK9QFO dk9qfo) {
        hykpauvu.getClass();
        str.getClass();
        fgwhn.getClass();
        els9d.getClass();
        if (els9d.f6rOkeW && !els9d.whjgU.isEmpty() && j2 >= j) {
            try {
                ArrayList arrayList = (ArrayList) ((ThreadLocal) ul9uLJUM.AAWjF6fH).get();
                if (!arrayList.contains(ezDzCv6(str, fgwhn.f6rOkeW))) {
                    float HFMOOd6dn = HFMOOd6dn(fgwhn, els9d, pCMOplmOO(hykpauvu, l844Z(hykpauvu, new PquFic3D(str, j, list, fgwhn), fgwhn, els9d, dk9qfo, new ArrayList(arrayList)), j2, dk9qfo));
                    if (Math.abs(HFMOOd6dn) <= Float.MAX_VALUE) {
                        if (Math.abs(HFMOOd6dn) > Math.abs(fgwhn.ul9uLJUM - fgwhn.ezDzCv6) * 1.0E-5f) {
                            return f + HFMOOd6dn;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return f;
    }

    public final void UgSSdblux(hykPaUvU hykpauvu, KjfnQ kjfnQ, KezeJwhXs kezeJwhXs, Timeline_DK9QFO dk9qfo) {
        double d;
        double d2;
        int i;
        double d3;
        long j = kezeJwhXs.f6rOkeW;
        gUgBW1mY gugbw1my = p8Rgwf.f6rOkeW;
        long j2 = kjfnQ.ezDzCv6;
        long j3 = kjfnQ.ezDzCv6;
        long j4 = j + 1;
        double ul9uLJUM2 = ul9uLJUM(hykpauvu, kjfnQ, p8Rgwf.whjgU(j2, j4), dk9qfo);
        if (Math.abs(ul9uLJUM2) > Double.MAX_VALUE) {
            ul9uLJUM2 = kezeJwhXs.UgSSdblux;
        }
        double whjgU2 = p8Rgwf.whjgU(j3, j - 1) / 1000.0d;
        double whjgU3 = p8Rgwf.whjgU(j3, j) / 1000.0d;
        double whjgU4 = p8Rgwf.whjgU(j3, j4) / 1000.0d;
        if (whjgU4 <= whjgU3 || whjgU3 <= whjgU2) {
            d = 0.0d;
            d2 = 0.0d;
        } else {
            d = 0.0d;
            double d4 = kezeJwhXs.UgSSdblux;
            d2 = ((((ul9uLJUM2 - d4) / (whjgU4 - whjgU3)) - ((d4 - kezeJwhXs.l844Z) / (whjgU3 - whjgU2))) * 2.0d) / (whjgU4 - whjgU2);
        }
        double lfEweIeJ = Math.abs(d2) <= Double.MAX_VALUE ? EffectDef_p54LN8d.lfEweIeJ(d2, -1.0E7d, 1.0E7d) : d;
        double d5 = kezeJwhXs.whjgU;
        double d6 = kezeJwhXs.ezDzCv6;
        while (i < 4) {
            d6 = EffectDef_p54LN8d.lfEweIeJ(((((Math.sin(d5) * (-kjfnQ.pCMOplmOO)) - (Math.cos(d5) * (kjfnQ.AAWjF6fH * lfEweIeJ))) - (kjfnQ.ADIKda * d6)) * 0.004166666666666667d) + d6, -60.0d, 60.0d);
            double d7 = (0.004166666666666667d * d6) + d5;
            d5 = 2.0943951023931953d;
            if (d7 > 2.0943951023931953d) {
                i = d6 <= d ? i + 1 : 0;
                d6 = d;
            } else {
                d5 = -2.0943951023931953d;
                if (d7 < -2.0943951023931953d) {
                    if (d6 >= d) {
                    }
                    d6 = d;
                } else {
                    d5 = d7;
                }
            }
        }
        if (Math.abs(d5) > Double.MAX_VALUE || Math.abs(d6) > Double.MAX_VALUE) {
            d6 = d;
            d3 = d6;
        } else {
            d3 = d5;
        }
        kezeJwhXs.ul9uLJUM = kezeJwhXs.whjgU;
        kezeJwhXs.whjgU = d3;
        kezeJwhXs.ezDzCv6 = d6;
        kezeJwhXs.l844Z = kezeJwhXs.UgSSdblux;
        kezeJwhXs.UgSSdblux = ul9uLJUM2;
        kezeJwhXs.f6rOkeW = j4;
    }

    public final double pCMOplmOO(hykPaUvU hykpauvu, KjfnQ kjfnQ, long j, Timeline_DK9QFO dk9qfo) {
        ArrayList arrayList;
        KjfnQ kjfnQ2 = kjfnQ;
        LinkedHashMap linkedHashMap = ezDzCv6;
        long j2 = kjfnQ2.ezDzCv6;
        if (j < j2) {
            return 0.0d;
        }
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            tSS65OBQe tss65obqe = new tSS65OBQe(kjfnQ2.whjgU, kjfnQ2.ul9uLJUM.f6rOkeW, kjfnQ2.HFMOOd6dn);
            xUcmJ xucmj = (xUcmJ) linkedHashMap.remove(tss65obqe);
            if (xucmj == null) {
                xucmj = new xUcmJ();
            }
            xUcmJ xucmj2 = xucmj;
            linkedHashMap.put(tss65obqe, xucmj2);
            while (linkedHashMap.size() > 96) {
                Set keySet = linkedHashMap.keySet();
                keySet.getClass();
                linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
            }
            gugbw1my.A05T2PMh();
            double d = (j - j2) / 16.666666666666668d;
            long floor = (long) Math.floor(d);
            double d2 = d - floor;
            long j3 = floor + 1;
            ArrayList arrayList2 = (ArrayList) ((ThreadLocal) ul9uLJUM.AAWjF6fH).get();
            arrayList2.add(kjfnQ2.f6rOkeW);
            try {
                KezeJwhXs f6rOkeW2 = f6rOkeW(xucmj2, j3);
                if (f6rOkeW2 == null) {
                    double ul9uLJUM2 = ul9uLJUM(hykpauvu, kjfnQ2, p8Rgwf.whjgU(j2, 0L), dk9qfo);
                    kjfnQ2 = kjfnQ;
                    double ul9uLJUM3 = ul9uLJUM(hykpauvu, kjfnQ2, p8Rgwf.whjgU(j2, -1L), dk9qfo);
                    f6rOkeW2 = new KezeJwhXs(0L, 0.0d, 0.0d, 0.0d, Math.abs(ul9uLJUM3) <= Double.MAX_VALUE ? ul9uLJUM3 : ul9uLJUM2, ul9uLJUM2);
                    gugbw1my.DeqBrqJkz();
                    try {
                        xucmj2.f6rOkeW(f6rOkeW2);
                        gugbw1my.A05T2PMh();
                    } finally {
                    }
                }
                while (f6rOkeW2.f6rOkeW < j3) {
                    UgSSdblux(hykpauvu, kjfnQ2, f6rOkeW2, dk9qfo);
                    gugbw1my.DeqBrqJkz();
                    try {
                        xucmj2.f6rOkeW(f6rOkeW2);
                        gugbw1my.A05T2PMh();
                    } finally {
                    }
                }
                double d3 = f6rOkeW2.ul9uLJUM;
                arrayList = arrayList2;
                try {
                    double LjzdkTaiR = x81uH1X.LjzdkTaiR(f6rOkeW2.whjgU, d3, d2, d3);
                    gugbw1my.DeqBrqJkz();
                    try {
                        ArrayList arrayList3 = xucmj2.ezDzCv6;
                        arrayList3.add(f6rOkeW2);
                        while (arrayList3.size() > 3) {
                            arrayList3.remove(0);
                        }
                        gugbw1my.A05T2PMh();
                        double d4 = Math.abs(LjzdkTaiR) <= Double.MAX_VALUE ? LjzdkTaiR : 0.0d;
                        arrayList.remove(arrayList.size() - 1);
                        return d4;
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    arrayList.remove(arrayList.size() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                arrayList = arrayList2;
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double ul9uLJUM(hykPaUvU hykpauvu, KjfnQ kjfnQ, long j, Timeline_DK9QFO dk9qfo) {
        double d;
        double tGbU5au;
        float f;
        String str;
        float ADIKda;
        KjfnQ kjfnQ2;
        ArrayList arrayList = kjfnQ.UgSSdblux;
        int size = arrayList.size();
        double d2 = 0.0d;
        int i = 0;
        double d3 = 0.0d;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            omLOx omlox = (omLOx) obj;
            if (omlox.whjgU != d2) {
                if (dwdQrx.f6rOkeW[omlox.f6rOkeW.ordinal()] == 3) {
                    fGWhN fgwhn = omlox.ezDzCv6;
                    if (fgwhn != null) {
                        float f2 = fgwhn.ezDzCv6;
                        float f3 = fgwhn.ul9uLJUM;
                        double d4 = f3 - f2;
                        if (Math.abs(d4) >= 1.0E-6d) {
                            float min = Math.min(f2, f3);
                            float max = Math.max(f2, f3);
                            String str2 = kjfnQ.whjgU;
                            String str3 = fgwhn.f6rOkeW;
                            String ETXmI = x81uH1X.ETXmI(str3, "param:", str3, ":value");
                            float f4 = fgwhn.l844Z;
                            hykpauvu.getClass();
                            str2.getClass();
                            boolean Ads_z = false;
                            if (dk9qfo != null) {
                                li92Nyw li92nyw = new li92Nyw(hykpauvu, str2, ETXmI, false, f4, min, max);
                                Ads_z = false;
                                f = f4;
                                min = min;
                                max = max;
                                Float l844Z = dk9qfo.l844Z(hykpauvu, str2, ETXmI, j, li92nyw);
                                if (l844Z != null) {
                                    ADIKda = l844Z.floatValue();
                                    float f5 = min;
                                    float f6 = max;
                                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f5, f6);
                                    kjfnQ2 = omlox.ul9uLJUM;
                                    if (kjfnQ2 != null) {
                                        d = 100.0d;
                                    } else {
                                        d = 100.0d;
                                        float HFMOOd6dn = HFMOOd6dn(fgwhn, kjfnQ2.l844Z, pCMOplmOO(hykpauvu, kjfnQ2, j, dk9qfo));
                                        if (Math.abs(HFMOOd6dn) <= Float.MAX_VALUE) {
                                            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc + HFMOOd6dn, f5, f6);
                                        }
                                    }
                                    tGbU5au = ((j8bBm6Bc - fgwhn.l844Z) / d4) * d;
                                } else {
                                    str = str2;
                                }
                            } else {
                                f = f4;
                                str = str2;
                            }
                            ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, ETXmI, Ads_z, f, min, max, j);
                            float f52 = min;
                            float f62 = max;
                            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f52, f62);
                            kjfnQ2 = omlox.ul9uLJUM;
                            if (kjfnQ2 != null) {
                            }
                            tGbU5au = ((j8bBm6Bc2 - fgwhn.l844Z) / d4) * d;
                        }
                    }
                } else {
                    d = 100.0d;
                    String str4 = kjfnQ.whjgU;
                    PiPCnBQ piPCnBQ = omlox.l844Z;
                    piPCnBQ.getClass();
                    tGbU5au = Timeline_t78RT.tGbU5au(hykpauvu, str4, piPCnBQ, j, dk9qfo);
                }
                if (Math.abs(tGbU5au) <= Double.MAX_VALUE) {
                    d3 += (tGbU5au * omlox.whjgU) / d;
                }
            }
            d2 = 0.0d;
        }
        return d3;
    }
}
