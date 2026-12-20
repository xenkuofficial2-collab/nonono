package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class HnToppe {
    public static long UgSSdblux;
    public static long ezDzCv6;
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();
    public static final gUgBW1mY ul9uLJUM = new gUgBW1mY(7);
    public static final LinkedHashMap l844Z = new LinkedHashMap();

    public static void AAWjF6fH(long j) {
        while (UgSSdblux > j) {
            LinkedHashMap linkedHashMap = l844Z;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            Set keySet = linkedHashMap.keySet();
            keySet.getClass();
            Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(keySet);
            vMWSEP5G.getClass();
            cOQBi coqbi = (cOQBi) linkedHashMap.remove((String) vMWSEP5G);
            if (coqbi != null) {
                UgSSdblux -= coqbi.UgSSdblux;
            }
        }
    }

    public static void ADIKda(long j) {
        while (ezDzCv6 > j) {
            LinkedHashMap linkedHashMap = whjgU;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            Set keySet = linkedHashMap.keySet();
            keySet.getClass();
            Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(keySet);
            vMWSEP5G.getClass();
            utsFAYc utsfayc = (utsFAYc) linkedHashMap.remove((String) vMWSEP5G);
            if (utsfayc != null) {
                ezDzCv6 -= whjgU(utsfayc);
            }
        }
    }

    public static String ETXmI(String str, ArrayList arrayList) {
        str.getClass();
        StringBuilder sb = new StringBuilder((arrayList.size() * 48) + str.length());
        sb.append(str);
        for (pZqXG pzqxg : BVWVeKmIb.pKfbhz1(arrayList, new sYPHYbc(3))) {
            sb.append('|');
            String str2 = pzqxg.f6rOkeW;
            Map map = pzqxg.l844Z;
            sb.append(str2);
            sb.append(':');
            sb.append(Float.floatToRawIntBits(pzqxg.whjgU));
            sb.append(':');
            sb.append(Float.floatToRawIntBits(pzqxg.ezDzCv6));
            sb.append(':');
            sb.append(pzqxg.ul9uLJUM.name());
            if (!map.isEmpty()) {
                for (String str3 : BVWVeKmIb.kpJ6UDC(map.keySet())) {
                    sb.append(':');
                    sb.append(str3);
                    sb.append('=');
                    Float f = (Float) map.get(str3);
                    sb.append(f != null ? Float.floatToRawIntBits(f.floatValue()) : 0);
                }
            }
        }
        return sb.toString();
    }

    public static final void HFMOOd6dn(byte[] bArr, DataModel_xFIPftT xfipftt, int i) {
        int i2 = xfipftt.ADIKda;
        int i3 = i2 + 1;
        xfipftt.ADIKda = i3;
        bArr[i2] = (byte) (i >>> 8);
        xfipftt.ADIKda = i2 + 2;
        bArr[i3] = (byte) i;
    }

    public static void QVd7WzeM(String str, utsFAYc utsfayc) {
        str.getClass();
        gUgBW1mY gugbw1my = f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            LinkedHashMap linkedHashMap = whjgU;
            utsFAYc utsfayc2 = (utsFAYc) linkedHashMap.remove(str);
            if (utsfayc2 != null) {
                ezDzCv6 -= whjgU(utsfayc2);
            }
            linkedHashMap.put(str, utsfayc);
            ezDzCv6 += whjgU(utsfayc);
            ADIKda(16777216L);
            gugbw1my.A05T2PMh();
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public static final void UgSSdblux(byte[] bArr, DataModel_xFIPftT xfipftt, float f) {
        pCMOplmOO(bArr, xfipftt, Float.floatToRawIntBits(f));
    }

    public static int ezDzCv6(utsFAYc utsfayc, float f, float f2) {
        utsfayc.getClass();
        int[] iArr = utsfayc.whjgU;
        float[] fArr = utsfayc.f6rOkeW;
        double d = f;
        double d2 = f2;
        int f6rOkeW2 = utsfayc.f6rOkeW();
        int i = 0;
        while (i < f6rOkeW2) {
            int i2 = i * 3;
            int i3 = iArr[i2];
            int i4 = iArr[i2 + 1];
            int i5 = iArr[i2 + 2];
            int i6 = i3 * 2;
            double d3 = fArr[i6];
            double d4 = fArr[i6 + 1];
            int i7 = i4 * 2;
            int Ads_i8 = f6rOkeW2;
            int[] iArr2 = iArr;
            double d5 = fArr[i7];
            double d6 = fArr[i7 + 1];
            double d7 = d5 - d3;
            double d8 = fArr[r8 + 1] - d4;
            double Ads_d9 = fArr[i5 * 2] - d3;
            double Graphics_d10 = d6 - d4;
            double UI_d11 = (d7 * d8) - (Ads_d9 * Graphics_d10);
            if (Math.abs(UI_d11) >= 1.0E-12d) {
                double d12 = d - d3;
                double d13 = d2 - d4;
                double whjgU2 = H6OWkXZ5h.whjgU(Ads_d9, d13, d12 * d8, UI_d11);
                double whjgU3 = H6OWkXZ5h.whjgU(d12, Graphics_d10, d7 * d13, UI_d11);
                if ((1.0d - whjgU2) - whjgU3 >= -1.0E-5d && whjgU2 >= -1.0E-5d && whjgU3 >= -1.0E-5d) {
                    return i;
                }
            }
            i++;
            f6rOkeW2 = Ads_i8;
            iArr = iArr2;
        }
        return -1;
    }

    public static boolean f6rOkeW(float[] fArr, int[] iArr, int i, double d, double d2, float[] fArr2) {
        int i2 = i * 3;
        int i3 = iArr[i2];
        int i4 = iArr[i2 + 1];
        int i5 = iArr[i2 + 2];
        int i6 = i3 * 2;
        double d3 = fArr[i6];
        double d4 = fArr[i6 + 1];
        int i7 = i4 * 2;
        double d5 = fArr[i7];
        double d6 = fArr[i7 + 1];
        double d7 = d5 - d3;
        double d8 = fArr[r0 + 1] - d4;
        double Ads_d9 = fArr[i5 * 2] - d3;
        double Graphics_d10 = d6 - d4;
        double UI_d11 = (d7 * d8) - (Ads_d9 * Graphics_d10);
        if (Math.abs(UI_d11) < 1.0E-12d) {
            fArr2[0] = 0.33333334f;
            fArr2[1] = 0.33333334f;
            fArr2[2] = 0.33333334f;
            return false;
        }
        double d12 = d - d3;
        double d13 = d2 - d4;
        double whjgU2 = H6OWkXZ5h.whjgU(Ads_d9, d13, d12 * d8, UI_d11);
        double whjgU3 = H6OWkXZ5h.whjgU(d12, Graphics_d10, d7 * d13, UI_d11);
        fArr2[0] = (float) ((1.0d - whjgU2) - whjgU3);
        fArr2[1] = (float) whjgU2;
        fArr2[2] = (float) whjgU3;
        return true;
    }

    public static final int l844Z(byte[] bArr, DataModel_xFIPftT xfipftt) {
        int i = xfipftt.ADIKda;
        int i2 = (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        xfipftt.ADIKda = i + 4;
        return i2;
    }

    public static final void pCMOplmOO(byte[] bArr, DataModel_xFIPftT xfipftt, int i) {
        int i2 = xfipftt.ADIKda;
        int i3 = i2 + 1;
        xfipftt.ADIKda = i3;
        bArr[i2] = (byte) (i >>> 24);
        int i4 = i2 + 2;
        xfipftt.ADIKda = i4;
        bArr[i3] = (byte) (i >>> 16);
        int i5 = i2 + 3;
        xfipftt.ADIKda = i5;
        bArr[i4] = (byte) (i >>> 8);
        xfipftt.ADIKda = i2 + 4;
        bArr[i5] = (byte) i;
    }

    public static final int ul9uLJUM(byte[] bArr, DataModel_xFIPftT xfipftt) {
        int i = xfipftt.ADIKda;
        int i2 = (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
        xfipftt.ADIKda = i + 2;
        return i2;
    }

    public static long whjgU(utsFAYc utsfayc) {
        return ((utsfayc.f6rOkeW.length + utsfayc.whjgU.length + utsfayc.ezDzCv6.length) * 4) + 64;
    }
}
