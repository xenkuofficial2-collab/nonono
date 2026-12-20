package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class lTTMnZxqa {
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    public static final int f6rOkeW(HashMap hashMap, int i, int[] iArr, DataModel_xFIPftT xfipftt, int[] iArr2, int i2, int i3) {
        int min = Math.min(i2, i3);
        int max = Math.max(i2, i3);
        long j = (min << 32) | max;
        Integer num = (Integer) hashMap.get(Long.valueOf(j));
        if (num != null) {
            return num.intValue() + i;
        }
        int i4 = xfipftt.ADIKda;
        iArr[i4] = min;
        iArr2[i4] = max;
        hashMap.put(Long.valueOf(j), Integer.valueOf(xfipftt.ADIKda));
        int i5 = xfipftt.ADIKda;
        xfipftt.ADIKda = i5 + 1;
        return i + i5;
    }

    public static UUmx3J whjgU(utsFAYc utsfayc) {
        utsfayc.getClass();
        float[] fArr = utsfayc.f6rOkeW;
        int whjgU2 = utsfayc.whjgU();
        int f6rOkeW2 = utsfayc.f6rOkeW();
        HashMap hashMap = new HashMap(f6rOkeW2 * 2);
        int i = f6rOkeW2 * 3;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        int[] iArr3 = new int[f6rOkeW2 * 12];
        int[] iArr4 = new int[f6rOkeW2 * 4];
        for (int i2 = 0; i2 < f6rOkeW2; i2++) {
            int[] iArr5 = utsfayc.whjgU;
            int i3 = i2 * 3;
            int i4 = iArr5[i3];
            int i5 = iArr5[i3 + 1];
            int i6 = iArr5[i3 + 2];
            int f6rOkeW3 = f6rOkeW(hashMap, whjgU2, iArr, xfipftt, iArr2, i4, i5);
            int f6rOkeW4 = f6rOkeW(hashMap, whjgU2, iArr, xfipftt, iArr2, i5, i6);
            int f6rOkeW5 = f6rOkeW(hashMap, whjgU2, iArr, xfipftt, iArr2, i6, i4);
            int i7 = i2 * 12;
            iArr3[i7] = i4;
            iArr3[i7 + 1] = f6rOkeW3;
            iArr3[i7 + 2] = f6rOkeW5;
            iArr3[i7 + 3] = f6rOkeW3;
            iArr3[i7 + 4] = i5;
            iArr3[i7 + 5] = f6rOkeW4;
            iArr3[i7 + 6] = f6rOkeW5;
            iArr3[i7 + 7] = f6rOkeW4;
            iArr3[i7 + 8] = i6;
            iArr3[i7 + 9] = f6rOkeW3;
            iArr3[i7 + 10] = f6rOkeW4;
            iArr3[i7 + 11] = f6rOkeW5;
            int Ads_i8 = utsfayc.ezDzCv6[i2];
            int UI_i9 = i2 * 4;
            iArr4[UI_i9] = Ads_i8;
            iArr4[UI_i9 + 1] = Ads_i8;
            iArr4[UI_i9 + 2] = Ads_i8;
            iArr4[UI_i9 + 3] = Ads_i8;
        }
        int i10 = xfipftt.ADIKda + whjgU2;
        if (i10 > 65535) {
            return null;
        }
        float[] fArr2 = new float[i10 * 2];
        vgE25n5N.A05T2PMh(fArr, fArr2, 0, 0, whjgU2 * 2);
        int i11 = xfipftt.ADIKda;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (whjgU2 + i12) * 2;
            int i14 = iArr[i12] * 2;
            float f = fArr[i14];
            int i15 = iArr2[i12] * 2;
            fArr2[i13] = (f + fArr[i15]) * 0.5f;
            fArr2[i13 + 1] = (fArr[i14 + 1] + fArr[i15 + 1]) * 0.5f;
        }
        return new UUmx3J(new utsFAYc(fArr2, iArr3, iArr4, utsfayc.ul9uLJUM, utsfayc.l844Z, utsfayc.UgSSdblux, utsfayc.HFMOOd6dn, utsfayc.pCMOplmOO, utsfayc.ADIKda / 2.0f), whjgU2, Arrays.copyOf(iArr, xfipftt.ADIKda), Arrays.copyOf(iArr2, xfipftt.ADIKda));
    }
}
