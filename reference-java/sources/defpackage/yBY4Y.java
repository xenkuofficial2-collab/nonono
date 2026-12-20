package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class yBY4Y {
    public static volatile boolean AAWjF6fH;
    public static volatile boolean ADIKda;
    public static Thread UgSSdblux;
    public static O3OQM l844Z;
    public static volatile boolean pCMOplmOO;
    public static final Object f6rOkeW = new Object();
    public static final LinkedHashMap whjgU = new LinkedHashMap(32, 0.75f, true);
    public static final LinkedHashMap ezDzCv6 = new LinkedHashMap(16, 0.75f, true);
    public static final JAvXTOIr7 ul9uLJUM = new JAvXTOIr7();
    public static final LinkedHashMap HFMOOd6dn = new LinkedHashMap(8, 0.75f, true);

    public static void ezDzCv6(int i, LinkedHashMap linkedHashMap) {
        Iterator it = linkedHashMap.entrySet().iterator();
        for (int size = linkedHashMap.size() - i; size > 0 && it.hasNext(); size--) {
            it.next();
            it.remove();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x039a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vZoLCyL9 f6rOkeW(Graphics_gbgYnTns gbgyntns, byte[] bArr, int[] iArr, String str) {
        float[] fArr;
        char c;
        float[] fArr2;
        float[] fArr3;
        float f;
        float[] fArr4;
        int i;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        float f5;
        float f6;
        float[] fArr5;
        float UI_f7;
        float[] fArr6;
        char c2;
        char c3;
        char c4;
        float[] fArr7;
        int i4;
        float f8;
        float[] fArr8;
        EQ6FBnnl eQ6FBnnl = gbgyntns.AAWjF6fH;
        int i5 = eQ6FBnnl.AAWjF6fH;
        int i6 = eQ6FBnnl.QVd7WzeM;
        int i7 = 4;
        if (bArr.length < i5 * i6 * 4) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.yzolvGg("need ", "x", i5, " RGBA", i6));
            return null;
        }
        for (int Ads_i8 = 0; Ads_i8 < i6; Ads_i8++) {
            int UI_i9 = Ads_i8 * i5;
            int i10 = UI_i9 * 4;
            int i11 = 0;
            while (i11 < i5) {
                gbgyntns.whjgU(UI_i9, bArr[i10] & 255, bArr[i10 + 1] & 255, bArr[i10 + 2] & 255);
                i10 += 4;
                UI_i9++;
                i11++;
                i7 = i7;
            }
        }
        int i12 = i7;
        float[] ezDzCv62 = gbgyntns.ezDzCv6();
        int i13 = i5 - 1;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(iArr[0], 0, i13);
        int i14 = i6 - 1;
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(iArr[1], 0, i14);
        int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk(iArr[2], 1, i5 - Nz1TwXGk);
        int Nz1TwXGk4 = EffectDef_p54LN8d.Nz1TwXGk(iArr[3], 1, i6 - Nz1TwXGk2);
        if (Nz1TwXGk3 == i5 && Nz1TwXGk4 == i6) {
            fArr = ezDzCv62;
        } else {
            float[] fArr9 = new float[Nz1TwXGk3 * Nz1TwXGk4];
            for (int i15 = 0; i15 < Nz1TwXGk4; i15++) {
                System.arraycopy(ezDzCv62, x81uH1X.u7AVZt5(Nz1TwXGk2, i15, i5, Nz1TwXGk), fArr9, i15 * Nz1TwXGk3, Nz1TwXGk3);
            }
            fArr = fArr9;
        }
        float Ads_f9 = eQ6FBnnl == EQ6FBnnl.REALTIME ? 0.92f : 0.98f;
        fArr.getClass();
        int max = Math.max(1, fArr.length / 40000);
        float[] fArr10 = new float[((fArr.length + max) - 1) / max];
        int i16 = 0;
        for (int i17 = 0; i17 < fArr.length; i17 += max) {
            float f10 = fArr[i17];
            if (Math.abs(f10) <= Float.MAX_VALUE) {
                fArr10[i16] = f10;
                i16++;
            }
        }
        if (i16 == 0) {
            fArr2 = new float[]{TimelineKeyframeEngine.ezDzCv6, 1.0f};
            c = 0;
        } else {
            float[] copyOf = Arrays.copyOf(fArr10, i16);
            if (copyOf.length > 1) {
                Arrays.sort(copyOf);
            }
            int i18 = i16 - 1;
            float f11 = i18;
            c = 0;
            float f12 = copyOf[EffectDef_p54LN8d.Nz1TwXGk((int) (0.02f * f11), 0, i18)];
            float f13 = copyOf[EffectDef_p54LN8d.Nz1TwXGk((int) (f11 * Ads_f9), 0, i18)];
            fArr2 = f13 > f12 ? new float[]{f12, f13} : new float[]{f12, f12 + 1.0E-6f};
        }
        float f14 = fArr2[c];
        float f15 = fArr2[1];
        long uptimeMillis = SystemClock.uptimeMillis();
        LinkedHashMap linkedHashMap = HFMOOd6dn;
        lMuoY8 lmuoy8 = (lMuoY8) linkedHashMap.get(str);
        float[] fArr11 = fArr;
        if (lmuoy8 != null && lmuoy8.whjgU == i5 && lmuoy8.ezDzCv6 == i6) {
            float[] fArr12 = fArr2;
            f = f14;
            if (uptimeMillis - lmuoy8.UgSSdblux <= 1500) {
                float[] fArr13 = lmuoy8.f6rOkeW;
                ezDzCv62.getClass();
                fArr13.getClass();
                fArr3 = fArr12;
                float[] fArr14 = new float[2304];
                float[] fArr15 = new float[2304];
                fArr4 = ezDzCv62;
                f2 = f15;
                int i19 = 0;
                int i20 = 0;
                while (i19 < 36) {
                    int DataModel_i21 = i20;
                    int i22 = 0;
                    while (i22 < 64) {
                        int i23 = i5;
                        int i24 = i13;
                        int Nz1TwXGk5 = (EffectDef_p54LN8d.Nz1TwXGk((int) (((i19 + 0.5f) * i6) / 36.0f), 0, i14) * i23) + EffectDef_p54LN8d.Nz1TwXGk((int) ((i5 * (i22 + 0.5f)) / 64.0f), 0, i13);
                        float f16 = fArr4[Nz1TwXGk5];
                        float f17 = fArr13[Nz1TwXGk5];
                        if (Math.abs(f16) <= Float.MAX_VALUE && Math.abs(f17) <= Float.MAX_VALUE) {
                            fArr14[DataModel_i21] = f16;
                            fArr15[DataModel_i21] = f17;
                            DataModel_i21++;
                        }
                        i22++;
                        i5 = i23;
                        i13 = i24;
                    }
                    i19++;
                    i20 = DataModel_i21;
                }
                i = i5;
                if (i20 < 8) {
                    fArr7 = new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, Float.MAX_VALUE};
                    f6 = 0.25f;
                    c2 = 1;
                    c3 = 2;
                    c4 = 0;
                    f5 = 0.8f;
                } else {
                    float[] copyOf2 = Arrays.copyOf(fArr14, i20);
                    f5 = 0.8f;
                    if (copyOf2.length > 1) {
                        Arrays.sort(copyOf2);
                    }
                    float[] copyOf3 = Arrays.copyOf(fArr15, i20);
                    if (copyOf3.length > 1) {
                        Arrays.sort(copyOf3);
                    }
                    float yzolvGg = EffectDef_wUzRf.yzolvGg(0.75f, copyOf2) - EffectDef_wUzRf.yzolvGg(0.25f, copyOf2);
                    float yzolvGg2 = Math.abs(yzolvGg) > 1.0E-12f ? (EffectDef_wUzRf.yzolvGg(0.75f, copyOf3) - EffectDef_wUzRf.yzolvGg(0.25f, copyOf3)) / yzolvGg : 1.0f;
                    float yzolvGg3 = EffectDef_wUzRf.yzolvGg(0.5f, copyOf3) - (EffectDef_wUzRf.yzolvGg(0.5f, copyOf2) * yzolvGg2);
                    float[] fArr16 = new float[i20];
                    f6 = 0.25f;
                    int i25 = 0;
                    while (true) {
                        if (i25 >= 3) {
                            fArr5 = fArr14;
                            UI_f7 = yzolvGg2;
                            fArr6 = fArr15;
                            break;
                        }
                        for (int i26 = 0; i26 < i20; i26++) {
                            fArr16[i26] = Math.abs(((fArr14[i26] * yzolvGg2) + yzolvGg3) - fArr15[i26]);
                        }
                        float[] copyOf4 = Arrays.copyOf(fArr16, i20);
                        fArr5 = fArr14;
                        if (copyOf4.length > 1) {
                            Arrays.sort(copyOf4);
                        }
                        float f18 = copyOf4[(int) ((i20 - 1) * 0.8f)];
                        double d = 0.0d;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        int i27 = 0;
                        double d4 = 0.0d;
                        int i28 = 0;
                        while (i27 < i20) {
                            if (fArr16[i27] <= f18) {
                                i4 = i27;
                                f8 = yzolvGg2;
                                fArr8 = fArr15;
                                double d5 = fArr5[i4];
                                double d6 = fArr8[i4];
                                d += d5;
                                d2 += d6;
                                i28++;
                                d3 = (d6 * d5) + d3;
                                d4 = (d5 * d5) + d4;
                            } else {
                                i4 = i27;
                                f8 = yzolvGg2;
                                fArr8 = fArr15;
                            }
                            i27 = i4 + 1;
                            yzolvGg2 = f8;
                            fArr15 = fArr8;
                        }
                        UI_f7 = yzolvGg2;
                        fArr6 = fArr15;
                        if (i28 < 8) {
                            break;
                        }
                        double d7 = i28;
                        double d8 = (d4 * d7) - (d * d);
                        if (Math.abs(d8) < 1.0E-12d) {
                            yzolvGg3 = (float) ((d2 - d) / d7);
                            yzolvGg2 = 1.0f;
                        } else {
                            float whjgU2 = (float) H6OWkXZ5h.whjgU(d, d2, d3 * d7, d8);
                            float whjgU3 = (float) H6OWkXZ5h.whjgU(whjgU2, d, d2, d7);
                            yzolvGg2 = whjgU2;
                            yzolvGg3 = whjgU3;
                        }
                        i25++;
                        fArr14 = fArr5;
                        fArr15 = fArr6;
                    }
                    if (UI_f7 <= 0.001f || Math.abs(UI_f7) > Float.MAX_VALUE || Math.abs(yzolvGg3) > Float.MAX_VALUE) {
                        c2 = 1;
                        c3 = 2;
                        c4 = 0;
                        fArr7 = new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, Float.MAX_VALUE};
                    } else {
                        for (int i29 = 0; i29 < i20; i29++) {
                            fArr16[i29] = Math.abs(((UI_f7 * fArr5[i29]) + yzolvGg3) - fArr6[i29]);
                        }
                        c2 = 1;
                        if (i20 > 1) {
                            Arrays.sort(fArr16);
                        }
                        c3 = 2;
                        c4 = 0;
                        fArr7 = new float[]{UI_f7, yzolvGg3, fArr16[(i20 - 1) / 2]};
                    }
                }
                float f19 = fArr7[c4];
                float f20 = fArr7[c2];
                float f21 = fArr7[c3];
                float f22 = fArr3[c2];
                float f23 = fArr3[c4];
                float f24 = f22 - f23;
                float f25 = lmuoy8.ul9uLJUM;
                float f26 = (f25 - f20) / f19;
                float f27 = lmuoy8.l844Z;
                float f28 = (f27 - f20) / f19;
                if (f6 <= f19 && f19 <= 4.0f && f28 > f26 && f26 < f22 + f24 && f28 > f23 - f24 && f21 <= (f27 - f25) * 0.08f) {
                    f4 = (f22 * 0.19999999f) + (f28 * f5);
                    f3 = (f23 * 0.19999999f) + (f26 * f5);
                    linkedHashMap.put(str, new lMuoY8(fArr4, i, i6, f3, f4, uptimeMillis));
                    ezDzCv6(i12, linkedHashMap);
                    if (f4 <= f3) {
                        f3 = fArr3[0];
                        f4 = fArr3[1];
                    }
                    float f29 = 255.0f / (f4 - f3);
                    i2 = Nz1TwXGk3 * Nz1TwXGk4;
                    byte[] bArr2 = new byte[i2];
                    for (i3 = 0; i3 < i2; i3++) {
                        float f30 = fArr11[i3];
                        bArr2[i3] = (byte) (Math.abs(f30) <= Float.MAX_VALUE ? EffectDef_p54LN8d.Nz1TwXGk((int) v9PYFr2V.whjgU(f30, f3, f29, 0.5f), 0, 255) : 0);
                    }
                    return new vZoLCyL9(bArr2, Nz1TwXGk3, Nz1TwXGk4);
                }
                f3 = f;
                f4 = f2;
                linkedHashMap.put(str, new lMuoY8(fArr4, i, i6, f3, f4, uptimeMillis));
                ezDzCv6(i12, linkedHashMap);
                if (f4 <= f3) {
                }
                float f292 = 255.0f / (f4 - f3);
                i2 = Nz1TwXGk3 * Nz1TwXGk4;
                byte[] bArr22 = new byte[i2];
                while (i3 < i2) {
                }
                return new vZoLCyL9(bArr22, Nz1TwXGk3, Nz1TwXGk4);
            }
            fArr3 = fArr12;
        } else {
            fArr3 = fArr2;
            f = f14;
        }
        fArr4 = ezDzCv62;
        i = i5;
        f2 = f15;
        f3 = f;
        f4 = f2;
        linkedHashMap.put(str, new lMuoY8(fArr4, i, i6, f3, f4, uptimeMillis));
        ezDzCv6(i12, linkedHashMap);
        if (f4 <= f3) {
        }
        float f2922 = 255.0f / (f4 - f3);
        i2 = Nz1TwXGk3 * Nz1TwXGk4;
        byte[] bArr222 = new byte[i2];
        while (i3 < i2) {
        }
        return new vZoLCyL9(bArr222, Nz1TwXGk3, Nz1TwXGk4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if ((r1.HFMOOd6dn == defpackage.EQ6FBnnl.DETAILED || !defpackage.yBY4Y.AAWjF6fH) == true) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void whjgU() {
        int i;
        boolean Ads_z;
        int i2;
        synchronized (f6rOkeW) {
            try {
                JAvXTOIr7 jAvXTOIr7 = ul9uLJUM;
                int i3 = 1;
                if (jAvXTOIr7 == null || !jAvXTOIr7.isEmpty()) {
                    Iterator it = jAvXTOIr7.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        O3OQM o3oqm = (O3OQM) it.next();
                        o3oqm.getClass();
                        if (o3oqm.HFMOOd6dn != EQ6FBnnl.DETAILED && AAWjF6fH) {
                            Ads_z = false;
                            if (Ads_z && (i = i + 1) < 0) {
                                oq9Xze3p.VIhQS3();
                                throw null;
                            }
                        }
                        Ads_z = true;
                        if (Ads_z) {
                            oq9Xze3p.VIhQS3();
                            throw null;
                        }
                    }
                } else {
                    i = 0;
                }
                O3OQM o3oqm2 = l844Z;
                if (o3oqm2 != null) {
                }
                i3 = 0;
                i2 = i + i3;
            } catch (Throwable th) {
                throw th;
            }
        }
        GLRender_Nah0nt.yzolvGg = i2;
    }
}
