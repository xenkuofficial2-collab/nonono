package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.Ads_io.File;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class EffectDef_QiFiuoIc {
    public static PKZt48 UgSSdblux;
    public static PKZt48 ezDzCv6;
    public static PKZt48 f6rOkeW;
    public static PKZt48 l844Z;
    public static PKZt48 ul9uLJUM;
    public static PKZt48 whjgU;

    public static int AAWjF6fH(long j) {
        int i = (int) j;
        PoseTrack_ATPsxy9L.ABtCvv(j, "Out Ads_of range: %s", ((long) i) == j);
        return i;
    }

    public static float ADIKda(float f, float f2, float f3, float f4, float f5) {
        float f6 = f2 - TimelineKeyframeEngine.ezDzCv6;
        if (f6 > TimelineKeyframeEngine.ezDzCv6 && f3 > TimelineKeyframeEngine.ezDzCv6 && f4 > TimelineKeyframeEngine.ezDzCv6 && f5 > TimelineKeyframeEngine.ezDzCv6) {
            float min = Math.min(f3, f6 / 3.0f);
            float UI_f7 = (TimelineKeyframeEngine.ezDzCv6 + min) - f;
            float max = Math.max(UI_f7, f - (f2 - min));
            if (max > TimelineKeyframeEngine.ezDzCv6) {
                float f8 = max / f4;
                if (f8 > 1.0f) {
                    f8 = 1.0f;
                }
                float efpUr = v9PYFr2V.efpUr(f8, 0.75f, 0.25f, f5);
                return UI_f7 > TimelineKeyframeEngine.ezDzCv6 ? -efpUr : efpUr;
            }
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static void ETXmI(Context context, String str, yc0 yc0Var) {
        MLInfer_yr0 lfEweIeJ;
        if (context == null || str == null) {
            return;
        }
        try {
            if (str.trim().isEmpty()) {
                return;
            }
            xr0.f6rOkeW(context).getClass();
            zr0 zr0Var = (zr0) xr0.ezDzCv6.get(str);
            if ((zr0Var != null ? zr0Var.whjgU() : false) && (lfEweIeJ = EffectDef_b7.lfEweIeJ(context, str)) != null) {
                lfEweIeJ.f6rOkeW(yc0Var);
            }
        } catch (Exception unused) {
            "Error during attestation with mechanism: ".concat(str);
        }
    }

    public static String HFMOOd6dn(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            Analytics_hLre3N.wZgCypW("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static int K9OlLG(byte[] bArr) {
        int length = bArr.length;
        if (length >= 4) {
            return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }
        Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR("array too small: %s < %s", Integer.valueOf(length), 4));
        return 0;
    }

    public static Integer LjzdkTaiR(String str) {
        byte Ads_b;
        Long valueOf;
        byte b2;
        str.getClass();
        if (!str.isEmpty()) {
            char charAt = str.charAt(0);
            int i = charAt == '-' ? 1 : 0;
            if (i != str.length()) {
                int i2 = i + 1;
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    Ads_b = p61.f6rOkeW[charAt2];
                } else {
                    byte[] bArr = p61.f6rOkeW;
                    Ads_b = -1;
                }
                if (Ads_b >= 0 && Ads_b < 10) {
                    long j = -Ads_b;
                    while (true) {
                        if (i2 < str.length()) {
                            int i3 = i2 + 1;
                            char charAt3 = str.charAt(i2);
                            if (charAt3 < 128) {
                                b2 = p61.f6rOkeW[charAt3];
                            } else {
                                byte[] bArr2 = p61.f6rOkeW;
                                b2 = -1;
                            }
                            if (b2 < 0 || b2 >= 10 || j < -922337203685477580L) {
                                break;
                            }
                            long j2 = j * 10;
                            long j3 = b2;
                            if (j2 < Long.MIN_VALUE + j3) {
                                break;
                            }
                            j = j2 - j3;
                            i2 = i3;
                        } else if (charAt == '-') {
                            valueOf = Long.valueOf(j);
                        } else if (j != Long.MIN_VALUE) {
                            valueOf = Long.valueOf(-j);
                        }
                    }
                }
            }
        }
        valueOf = null;
        if (valueOf == null || valueOf.longValue() != valueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(valueOf.intValue());
    }

    public static final void LyrUgTu(pm1 pm1Var, ArrayDeque arrayDeque) {
        if (!pm1Var.u7AVZt5()) {
            if (!(pm1Var instanceof go1)) {
                Analytics_hLre3N.wZgCypW("Has a new type Ads_of ByteString been created? Found ".concat(String.valueOf(pm1Var.getClass())));
                return;
            }
            go1 go1Var = (go1) pm1Var;
            LyrUgTu(go1Var.ETXmI, arrayDeque);
            LyrUgTu(go1Var.yzolvGg, arrayDeque);
            return;
        }
        int binarySearch = Arrays.binarySearch(go1.K9OlLG, pm1Var.yzolvGg());
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        int JDp16 = go1.JDp16(binarySearch + 1);
        if (arrayDeque.isEmpty() || ((pm1) arrayDeque.peek()).yzolvGg() >= JDp16) {
            arrayDeque.push(pm1Var);
            return;
        }
        int JDp162 = go1.JDp16(binarySearch);
        pm1 pm1Var2 = (pm1) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((pm1) arrayDeque.peek()).yzolvGg() < JDp162) {
            pm1Var2 = new go1((pm1) arrayDeque.pop(), pm1Var2);
        }
        go1 go1Var2 = new go1(pm1Var2, pm1Var);
        while (!arrayDeque.isEmpty()) {
            int binarySearch2 = Arrays.binarySearch(go1.K9OlLG, go1Var2.QVd7WzeM);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((pm1) arrayDeque.peek()).yzolvGg() >= go1.JDp16(binarySearch2 + 1)) {
                break;
            } else {
                go1Var2 = new go1((pm1) arrayDeque.pop(), go1Var2);
            }
        }
        arrayDeque.push(go1Var2);
    }

    public static int O6GpiiET(xi0 xi0Var) {
        int whjgU2 = xi0Var.whjgU();
        if (xi0Var.whjgU() == 1684108385) {
            xi0Var.lfEweIeJ(8);
            int i = whjgU2 - 16;
            if (i == 1) {
                return xi0Var.BeCsUfuE();
            }
            if (i == 2) {
                return xi0Var.jFnKp();
            }
            if (i == 3) {
                return xi0Var.nxY6Wnl();
            }
            if (i == 4 && (xi0Var.Nz1TwXGk() & Token.CATCH) == 0) {
                return xi0Var.pCMOplmOO();
            }
        }
        EffectDef_ZbzY8.EdgpIq("Failed to parse data atom to int");
        return -1;
    }

    public static void QVd7WzeM(int i, KQeVqO kQeVqO, f32 f32Var, KQeVqO kQeVqO2, KQeVqO... kQeVqOArr) {
        if (kQeVqO2 == null) {
            kQeVqO2 = new KQeVqO(new b0RV0Gzu[0]);
        }
        if (kQeVqO != null) {
            d41 d41Var = h41.AAWjF6fH;
            PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i2 = 0;
            for (b0RV0Gzu b0rv0gzu : kQeVqO.f6rOkeW) {
                if (au0.class.isAssignableFrom(b0rv0gzu.getClass())) {
                    b0RV0Gzu b0rv0gzu2 = (b0RV0Gzu) au0.class.cast(b0rv0gzu);
                    b0rv0gzu2.getClass();
                    int length = objArr.length;
                    int i3 = i2 + 1;
                    int ul9uLJUM2 = a41.ul9uLJUM(length, i3);
                    if (ul9uLJUM2 > length) {
                        objArr = Arrays.copyOf(objArr, ul9uLJUM2);
                    }
                    objArr[i2] = b0rv0gzu2;
                    i2 = i3;
                }
            }
            l51 LjzdkTaiR = h41.LjzdkTaiR(i2, objArr);
            int i4 = LjzdkTaiR.ETXmI;
            for (int i5 = 0; i5 < i4; i5++) {
                au0 au0Var = (au0) LjzdkTaiR.get(i5);
                if (!au0Var.f6rOkeW.equals("com.android.capture.fps") || i == 2) {
                    kQeVqO2 = kQeVqO2.ezDzCv6(au0Var);
                }
            }
        }
        for (KQeVqO kQeVqO3 : kQeVqOArr) {
            kQeVqO2 = kQeVqO2.whjgU(kQeVqO3);
        }
        if (kQeVqO2.f6rOkeW.length > 0) {
            f32Var.QVd7WzeM = kQeVqO2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static utsFAYc UgSSdblux(String str) {
        Object qTFpCLH;
        int ul9uLJUM2;
        utsFAYc utsfayc;
        str.getClass();
        gUgBW1mY gugbw1my = HnToppe.f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            LinkedHashMap linkedHashMap = HnToppe.whjgU;
            utsFAYc utsfayc2 = (utsFAYc) linkedHashMap.remove(str);
            if (utsfayc2 != null) {
                linkedHashMap.put(str, utsfayc2);
                return utsfayc2;
            }
            try {
                File file = new File(str);
                if (!file.isFile()) {
                    file = null;
                }
                qTFpCLH = file != null ? GQ54eJClC.hnbcH(file) : null;
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            byte[] bArr = (byte[]) qTFpCLH;
            if (bArr != null) {
                if (bArr.length >= 45) {
                    DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                    if (HnToppe.l844Z(bArr, xfipftt) == 1262899277 && (ul9uLJUM2 = HnToppe.ul9uLJUM(bArr, xfipftt)) <= 1 && ul9uLJUM2 >= 1) {
                        HnToppe.ul9uLJUM(bArr, xfipftt);
                        int l844Z2 = HnToppe.l844Z(bArr, xfipftt);
                        int l844Z3 = HnToppe.l844Z(bArr, xfipftt);
                        int l844Z4 = HnToppe.l844Z(bArr, xfipftt);
                        if (l844Z2 >= 0 && l844Z3 >= 0 && l844Z4 >= 0 && l844Z2 <= 10000000 && l844Z3 <= 10000000) {
                            float intBitsToFloat = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                            float intBitsToFloat2 = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                            float intBitsToFloat3 = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                            float intBitsToFloat4 = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                            float intBitsToFloat5 = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                            if (Math.abs(intBitsToFloat) <= Float.MAX_VALUE && Math.abs(intBitsToFloat2) <= Float.MAX_VALUE && Math.abs(intBitsToFloat3) <= Float.MAX_VALUE && Math.abs(intBitsToFloat4) <= Float.MAX_VALUE && Math.abs(intBitsToFloat5) <= Float.MAX_VALUE) {
                                if (bArr.length >= H6OWkXZ5h.HFMOOd6dn(l844Z2, 8L, xfipftt.ADIKda, 1L)) {
                                    int i = l844Z2 * 2;
                                    float[] fArr = new float[i];
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < i) {
                                            float intBitsToFloat6 = Float.intBitsToFloat(HnToppe.l844Z(bArr, xfipftt));
                                            fArr[i2] = intBitsToFloat6;
                                            if (Math.abs(intBitsToFloat6) > Float.MAX_VALUE) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            int i3 = xfipftt.ADIKda;
                                            int i4 = i3 + 1;
                                            xfipftt.ADIKda = i4;
                                            byte Ads_b = bArr[i3];
                                            if (Ads_b == 2 || Ads_b == 4) {
                                                long j = l844Z3;
                                                if (bArr.length == (((3 * j) + j) * Ads_b) + i4 + 4) {
                                                    int i5 = l844Z3 * 3;
                                                    int[] iArr = new int[i5];
                                                    int i6 = 0;
                                                    while (true) {
                                                        if (i6 < i5) {
                                                            int l844Z5 = Ads_b == 4 ? HnToppe.l844Z(bArr, xfipftt) : HnToppe.ul9uLJUM(bArr, xfipftt);
                                                            if (l844Z5 < 0 || l844Z5 >= l844Z2) {
                                                                break;
                                                            }
                                                            iArr[i6] = l844Z5;
                                                            i6++;
                                                        } else {
                                                            int[] iArr2 = new int[l844Z3];
                                                            int i7 = 0;
                                                            while (true) {
                                                                if (i7 < l844Z3) {
                                                                    int l844Z6 = Ads_b == 4 ? HnToppe.l844Z(bArr, xfipftt) : HnToppe.ul9uLJUM(bArr, xfipftt);
                                                                    if (l844Z6 < 0 || (l844Z4 > 0 && l844Z6 >= l844Z4)) {
                                                                        break;
                                                                    }
                                                                    iArr2[i7] = l844Z6;
                                                                    i7++;
                                                                } else {
                                                                    int l844Z7 = HnToppe.l844Z(bArr, xfipftt);
                                                                    int length = bArr.length - 4;
                                                                    int Ads_i8 = -2128831035;
                                                                    for (int UI_i9 = 0; UI_i9 < length; UI_i9++) {
                                                                        Ads_i8 = (Ads_i8 ^ (bArr[UI_i9] & 255)) * 16777619;
                                                                    }
                                                                    if (l844Z7 == Ads_i8) {
                                                                        utsfayc = new utsFAYc(fArr, iArr, iArr2, l844Z4, intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, intBitsToFloat5);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (utsfayc != null) {
                                        HnToppe.QVd7WzeM(str, utsfayc);
                                        return utsfayc;
                                    }
                                }
                            }
                        }
                    }
                }
                utsfayc = null;
                if (utsfayc != null) {
                }
            }
            return null;
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public static final Intent VqSO4Lt(Intent intent, ResolveInfo resolveInfo) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static final PKZt48 ezDzCv6() {
        PKZt48 pKZt48 = ezDzCv6;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ShowChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.5f, 18.49f);
        ol8hshfc.ADIKda(6.0f, -6.01f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.pCMOplmOO(22.0f, 6.92f);
        ol8hshfc.ADIKda(-1.41f, -1.41f);
        ol8hshfc.ADIKda(-7.09f, 7.97f);
        ol8hshfc.ADIKda(-4.0f, -4.0f);
        ol8hshfc.pCMOplmOO(2.0f, 16.99f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ezDzCv6 = whjgU2;
        return whjgU2;
    }

    public static final float f6rOkeW(z8QOJ z8qoj, boolean Ads_z, BlRTkdT[] blRTkdTArr, float f) {
        float f2 = Float.NaN;
        for (BlRTkdT blRTkdT : blRTkdTArr) {
            float ezDzCv62 = z8qoj.ezDzCv6(blRTkdT);
            if (!Float.isNaN(f2)) {
                int i = Ads_z != (ezDzCv62 > f2) ? i + 1 : 0;
            }
            f2 = ezDzCv62;
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static ba9gE kYyJL6z(int i, String str, xi0 xi0Var) {
        int whjgU2 = xi0Var.whjgU();
        if (xi0Var.whjgU() == 1684108385 && whjgU2 >= 22) {
            xi0Var.lfEweIeJ(10);
            int jFnKp = xi0Var.jFnKp();
            if (jFnKp > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(jFnKp).length());
                sb.append(jFnKp);
                String sb2 = sb.toString();
                int jFnKp2 = xi0Var.jFnKp();
                if (jFnKp2 > 0) {
                    StringBuilder sb3 = new StringBuilder(sb2.length() + 1 + String.valueOf(jFnKp2).length());
                    sb3.append(sb2);
                    sb3.append("/");
                    sb3.append(jFnKp2);
                    sb2 = sb3.toString();
                }
                return new ba9gE(str, null, h41.VqSO4Lt(sb2));
            }
        }
        EffectDef_ZbzY8.EdgpIq("Failed to parse index/count attribute: ".concat(v4d9lUot.f6rOkeW(i)));
        return null;
    }

    public static final PKZt48 l844Z() {
        PKZt48 pKZt48 = l844Z;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(12.0f, 7.0f);
        HFMOOd6dn.l844Z(2.76f, TimelineKeyframeEngine.ezDzCv6, 5.0f, 2.24f, 5.0f, 5.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.65f, -0.13f, 1.26f, -0.36f, 1.83f);
        HFMOOd6dn.ADIKda(2.92f, 2.92f);
        HFMOOd6dn.l844Z(1.51f, -1.26f, 2.7f, -2.89f, 3.43f, -4.75f);
        HFMOOd6dn.l844Z(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
        HFMOOd6dn.l844Z(-1.4f, TimelineKeyframeEngine.ezDzCv6, -2.74f, 0.25f, -3.98f, 0.7f);
        HFMOOd6dn.ADIKda(2.16f, 2.16f);
        HFMOOd6dn.ul9uLJUM(10.74f, 7.13f, 11.35f, 7.0f, 12.0f, 7.0f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(2.0f, 4.27f);
        HFMOOd6dn.ADIKda(2.28f, 2.28f);
        HFMOOd6dn.ADIKda(0.46f, 0.46f);
        HFMOOd6dn.ul9uLJUM(3.08f, 8.3f, 1.78f, 10.02f, 1.0f, 12.0f);
        HFMOOd6dn.l844Z(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
        HFMOOd6dn.l844Z(1.55f, TimelineKeyframeEngine.ezDzCv6, 3.03f, -0.3f, 4.38f, -0.84f);
        HFMOOd6dn.ADIKda(0.42f, 0.42f);
        HFMOOd6dn.pCMOplmOO(19.73f, 22.0f);
        HFMOOd6dn.pCMOplmOO(21.0f, 20.73f);
        cJndfciT.kYyJL6z(HFMOOd6dn, 3.27f, 3.0f, 2.0f, 4.27f);
        HFMOOd6dn.AAWjF6fH(7.53f, 9.8f);
        HFMOOd6dn.ADIKda(1.55f, 1.55f);
        HFMOOd6dn.l844Z(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        HFMOOd6dn.l844Z(0.22f, TimelineKeyframeEngine.ezDzCv6, 0.44f, -0.03f, 0.65f, -0.08f);
        HFMOOd6dn.ADIKda(1.55f, 1.55f);
        HFMOOd6dn.l844Z(-0.67f, 0.33f, -1.41f, 0.53f, -2.2f, 0.53f);
        HFMOOd6dn.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, -2.24f, -5.0f, -5.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.79f, 0.2f, -1.53f, 0.53f, -2.2f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(11.84f, 9.02f);
        HFMOOd6dn.ADIKda(3.15f, 3.15f);
        HFMOOd6dn.ADIKda(0.02f, -0.16f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        HFMOOd6dn.ADIKda(-0.17f, 0.01f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        l844Z = whjgU2;
        return whjgU2;
    }

    public static void pCMOplmOO(TYxuuP tYxuuP, U8kTzE u8kTzE, QM13DLl5f qM13DLl5f, HCC68jVF hCC68jVF, IgWn7pu igWn7pu, boolean Ads_z, fcjID4v fcjid4v) {
        long f6rOkeW2;
        G47j96X g47j96X;
        if (Ads_z) {
            int rGxYDgGQl = fcjid4v.rGxYDgGQl(daAp3zg.l844Z(tYxuuP.whjgU));
            String str = TZaOsS.f6rOkeW;
            if (rGxYDgGQl < qM13DLl5f.f6rOkeW.f6rOkeW.AAWjF6fH.length()) {
                g47j96X = qM13DLl5f.whjgU(rGxYDgGQl);
            } else if (rGxYDgGQl != 0) {
                g47j96X = qM13DLl5f.whjgU(rGxYDgGQl - 1);
            } else {
                f6rOkeW2 = TZaOsS.f6rOkeW(u8kTzE.whjgU, u8kTzE.HFMOOd6dn, u8kTzE.pCMOplmOO, TZaOsS.f6rOkeW, 1);
                g47j96X = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, (int) (f6rOkeW2 & 4294967295L));
            }
            float f = g47j96X.whjgU;
            float f2 = g47j96X.f6rOkeW;
            long w1oFEcp8 = hCC68jVF.w1oFEcp8((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            float intBitsToFloat = Float.intBitsToFloat((int) (w1oFEcp8 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L));
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            float f3 = g47j96X.ezDzCv6 - f2;
            float f4 = g47j96X.ul9uLJUM - f;
            G47j96X ezDzCv62 = PoseTrack_RG1xsfDXV.ezDzCv6(floatToRawIntBits, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L));
            if (EffectDef_kpF3wsvz.efpUr((IgWn7pu) igWn7pu.f6rOkeW.whjgU.get(), igWn7pu)) {
                igWn7pu.whjgU.pCMOplmOO(ezDzCv62);
            }
        }
    }

    public static ba9gE qLct9R1Ik(int i, String str, xi0 xi0Var) {
        int whjgU2 = xi0Var.whjgU();
        if (xi0Var.whjgU() == 1684108385) {
            xi0Var.lfEweIeJ(8);
            return new ba9gE(str, null, h41.VqSO4Lt(xi0Var.ETXmI(whjgU2 - 16)));
        }
        EffectDef_ZbzY8.EdgpIq("Failed to parse text attribute: ".concat(v4d9lUot.f6rOkeW(i)));
        return null;
    }

    public static int[] rGxYDgGQl(AbstractCollection abstractCollection) {
        if (abstractCollection instanceof o61) {
            o61 o61Var = (o61) abstractCollection;
            return Arrays.copyOfRange(o61Var.ADIKda, o61Var.AAWjF6fH, o61Var.QVd7WzeM);
        }
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static armd1bwwd rj2oTU(int i, String str, xi0 xi0Var, boolean Ads_z, boolean z2) {
        int O6GpiiET = O6GpiiET(xi0Var);
        if (z2) {
            O6GpiiET = Math.min(1, O6GpiiET);
        }
        if (O6GpiiET >= 0) {
            return Ads_z ? new ba9gE(str, null, h41.VqSO4Lt(Integer.toString(O6GpiiET))) : new KXuuQQ("und", str, Integer.toString(O6GpiiET));
        }
        EffectDef_ZbzY8.EdgpIq("Failed to parse uint8 attribute: ".concat(v4d9lUot.f6rOkeW(i)));
        return null;
    }

    public static final PKZt48 ul9uLJUM() {
        PKZt48 pKZt48 = ul9uLJUM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.Undo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(12.5f, 8.0f);
        HFMOOd6dn.l844Z(-2.65f, TimelineKeyframeEngine.ezDzCv6, -5.05f, 0.99f, -6.9f, 2.6f);
        HFMOOd6dn.pCMOplmOO(2.0f, 7.0f);
        HFMOOd6dn.LyrUgTu(9.0f);
        HFMOOd6dn.HFMOOd6dn(9.0f);
        HFMOOd6dn.ADIKda(-3.62f, -3.62f);
        HFMOOd6dn.l844Z(1.39f, -1.16f, 3.16f, -1.88f, 5.12f, -1.88f);
        HFMOOd6dn.l844Z(3.54f, TimelineKeyframeEngine.ezDzCv6, 6.55f, 2.31f, 7.6f, 5.5f);
        HFMOOd6dn.ADIKda(2.37f, -0.78f);
        HFMOOd6dn.ul9uLJUM(21.08f, 11.03f, 17.15f, 8.0f, 12.5f, 8.0f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ul9uLJUM = whjgU2;
        return whjgU2;
    }

    public static List v1apS(int... iArr) {
        int length = iArr.length;
        return length == 0 ? Collections.EMPTY_LIST : new o61(iArr, 0, length);
    }

    public static final ResolveInfo wZgCypW(Intent intent, ArrayList arrayList, Context context) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, Parser.ARGC_LIMIT);
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, Parser.ARGC_LIMIT);
            if (queryIntentActivities != null && resolveActivity != null) {
                int i = 0;
                while (true) {
                    if (i >= queryIntentActivities.size()) {
                        break;
                    }
                    if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i).activityInfo.name)) {
                        resolveInfo = resolveActivity;
                        break;
                    }
                    i++;
                }
            }
            arrayList.addAll(queryIntentActivities);
            return resolveInfo;
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent", th);
            return resolveInfo;
        }
    }

    public static final PKZt48 whjgU() {
        PKZt48 pKZt48 = f6rOkeW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.RestartAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(12.0f, 5.0f);
        ol8hshfc.yzolvGg(2.0f);
        ol8hshfc.pCMOplmOO(8.0f, 6.0f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.l844Z(3.31f, TimelineKeyframeEngine.ezDzCv6, 6.0f, 2.69f, 6.0f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.97f, -2.17f, 5.43f, -5.0f, 5.91f);
        ol8hshfc.LyrUgTu(2.02f);
        ol8hshfc.l844Z(3.95f, -0.49f, 7.0f, -3.85f, 7.0f, -7.93f);
        ol8hshfc.ul9uLJUM(20.0f, 8.58f, 16.42f, 5.0f, 12.0f, 5.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(6.0f, 13.0f));
        arrayList.add(new P2ygzH392(TimelineKeyframeEngine.ezDzCv6, -1.65f, 0.67f, -3.15f, 1.76f, -4.24f));
        arrayList.add(new U8a9StTwD(6.34f, 7.34f));
        arrayList.add(new MTla2sKeD(4.9f, 8.79f, 4.0f, 10.79f, 4.0f, 13.0f));
        arrayList.add(new P2ygzH392(TimelineKeyframeEngine.ezDzCv6, 4.08f, 3.05f, 7.44f, 7.0f, 7.93f));
        arrayList.add(new pcf73e(-2.02f));
        arrayList.add(new MTla2sKeD(8.17f, 18.43f, 6.0f, 15.97f, 6.0f, 13.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        f6rOkeW = whjgU2;
        return whjgU2;
    }

    public static int yzolvGg(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }
}
