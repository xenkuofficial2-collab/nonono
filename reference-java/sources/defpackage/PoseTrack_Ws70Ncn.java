package defpackage;

import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import javax.crypto.Mac;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_Ws70Ncn implements qe1 {
    public static PKZt48 ADIKda;

    public static void A05T2PMh(int i) {
        if (i < 100) {
            return;
        }
        Analytics_BvM6dqV.HFMOOd6dn("Protocol message had too many levels Ads_of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static final long AAWjF6fH() {
        return Thread.currentThread().getId();
    }

    public static long ABtCvv(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static void ADIKda(double[][] dArr, double[][] dArr2, int i, double d, double[] dArr3) {
        double d2 = dArr[0][i];
        double d3 = dArr[1][i];
        double LjzdkTaiR = x81uH1X.LjzdkTaiR(dArr2[0][i], d2, d, d2);
        double LjzdkTaiR2 = x81uH1X.LjzdkTaiR(dArr2[1][i], d3, d, d3);
        double d4 = (dArr2[2][i] - dArr[2][i]) * d;
        double exp = Math.exp((dArr2[3][i] - dArr[3][i]) * d);
        double cos = Math.cos(d4) * exp;
        double sin = Math.sin(d4) * exp;
        dArr3[0] = cos;
        dArr3[1] = sin;
        dArr3[2] = LjzdkTaiR - ((cos * d2) - (sin * d3));
        dArr3[3] = LjzdkTaiR2 - ((cos * d3) + (sin * d2));
    }

    public static long BeCsUfuE(int i, long j) {
        if (i == 1) {
            return j;
        }
        int i2 = i >> 1;
        long j2 = (j * j) % 1073807359;
        return (i & 1) == 0 ? BeCsUfuE(i2, j2) % 1073807359 : ((BeCsUfuE(i2, j2) % 1073807359) * j) % 1073807359;
    }

    public static int DeqBrqJkz(byte[] bArr, int i, s11 s11Var, kk0 kk0Var) {
        c01 c01Var = (c01) s11Var;
        int vnhhF08tq = vnhhF08tq(bArr, i, kk0Var);
        int i2 = kk0Var.f6rOkeW;
        if (i2 < 0) {
            Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - vnhhF08tq) {
            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i3 = i2 + vnhhF08tq;
        while (vnhhF08tq < i3) {
            vnhhF08tq = vnhhF08tq(bArr, vnhhF08tq, kk0Var);
            c01Var.ETXmI(kk0Var.f6rOkeW);
        }
        if (vnhhF08tq == i3) {
            return vnhhF08tq;
        }
        Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static Set ETXmI(List list, Set set) {
        list.getClass();
        set.getClass();
        if (!set.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                wrznDVW wrzndvw = (wrznDVW) obj;
                if (set.contains(wrzndvw.f6rOkeW) && EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                hashSet.add(((wrznDVW) obj2).f6rOkeW);
            }
            if (!hashSet.isEmpty()) {
                HashSet hashSet2 = new HashSet(set);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    wrznDVW wrzndvw2 = (wrznDVW) it.next();
                    String str = wrzndvw2.AAWjF6fH;
                    String str2 = wrzndvw2.f6rOkeW;
                    if (str != null && !str.equals(str2) && hashSet.contains(wrzndvw2.AAWjF6fH)) {
                        hashSet2.add(str2);
                    }
                }
                return hashSet2;
            }
        }
        return set;
    }

    public static int EdgpIq(Object obj, nk1 nk1Var, byte[] bArr, int i, int i2, kk0 kk0Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = udFZ2CUi(i4, i3, kk0Var, bArr);
            i4 = kk0Var.f6rOkeW;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i6;
        A05T2PMh(i6);
        int i7 = i5 + i4;
        nk1Var.HFMOOd6dn(obj, bArr, i5, i7, kk0Var);
        kk0Var.ul9uLJUM--;
        kk0Var.ezDzCv6 = obj;
        return i7;
    }

    public static int HFMOOd6dn(double d, int i) {
        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(d, 0.001d, 0.999d);
        double d2 = 1.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d2 *= lfEweIeJ;
        }
        double log = Math.log(1.0d - d2);
        if (log >= 0.0d || Double.isNaN(log)) {
            return 300;
        }
        return Math.max(16, Math.min(300, ((int) (Math.log(0.01d) / log)) + 1));
    }

    public static long HyZdy(String[] strArr, int i) {
        long jFnKp = (EffectDef_BglaSBzKQ.jFnKp(strArr[0]) + 2147483647L) % 1073807359;
        for (int i2 = 1; i2 < i; i2++) {
            jFnKp = (((EffectDef_BglaSBzKQ.jFnKp(strArr[i2]) + 2147483647L) % 1073807359) + ((jFnKp * 16785407) % 1073807359)) % 1073807359;
        }
        return jFnKp;
    }

    public static String IexGxNR(String[] strArr, int i, int i2) {
        int i3 = i2 + i;
        if (strArr.length < i3) {
            int i4 = s90.whjgU;
            s90.ul9uLJUM("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i5 = i3 - 1;
            if (i >= i5) {
                sb.append(strArr[i5]);
                return sb.toString();
            }
            sb.append(strArr[i]);
            sb.append(' ');
            i++;
        }
    }

    public static int JDp16(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static double[] K9OlLG(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        int size2 = arrayList.size();
        double d = 0.0d;
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            d += ((Number) obj).doubleValue();
        }
        double d2 = size;
        double d3 = d / d2;
        int size3 = arrayList2.size();
        double d4 = 0.0d;
        int i2 = 0;
        while (i2 < size3) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            d4 += ((Number) obj2).doubleValue();
        }
        double d5 = d4 / d2;
        double d6 = 0.0d;
        for (int i3 = 0; i3 < size; i3++) {
            d6 += Math.sqrt(((((Number) arrayList2.get(i3)).doubleValue() - d5) * (((Number) arrayList2.get(i3)).doubleValue() - d5)) + ((((Number) arrayList.get(i3)).doubleValue() - d3) * (((Number) arrayList.get(i3)).doubleValue() - d3)));
        }
        double d7 = d6 / d2;
        double sqrt = d7 > 1.0E-12d ? Math.sqrt(2.0d) / d7 : 1.0d;
        double d8 = -sqrt;
        return new double[]{sqrt, 0.0d, d3 * d8, d8 * d5};
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double LjzdkTaiR(double d, double d2, double[] dArr) {
        double d3;
        double d4;
        double d5 = dArr[0];
        int i = 1;
        double d6 = dArr[1];
        double d7 = (d6 * d6) + (d5 * d5);
        double d8 = d5 / d7;
        double Ads_d9 = (-d6) / d7;
        int i2 = 2;
        double Graphics_d10 = dArr[2];
        double UI_d11 = dArr[3];
        double d12 = -((Graphics_d10 * d8) - (UI_d11 * Ads_d9));
        double d13 = -((UI_d11 * d8) + (Graphics_d10 * Ads_d9));
        if (Math.abs(d12) >= d || Math.abs(d13) >= d2) {
            return Double.POSITIVE_INFINITY;
        }
        int i3 = -1;
        int[] iArr = {-1, 1};
        int i4 = 0;
        double d14 = 1.0d;
        while (i4 < i2) {
            int i5 = iArr[i4];
            int[] iArr2 = {i3, i};
            int[] iArr3 = iArr;
            double d15 = d14;
            int i6 = 0;
            while (i6 < i2) {
                double d16 = i5 * d;
                double d17 = d8;
                int i7 = i5;
                double d18 = iArr2[i6] * d2;
                double d19 = (d16 * d17) - (d18 * Ads_d9);
                double d20 = (d18 * d17) + (d16 * Ads_d9);
                if (d19 > 0.0d) {
                    d4 = d - d12;
                } else if (d19 < 0.0d) {
                    d19 = -d19;
                    d4 = d + d12;
                } else {
                    d3 = 1.0d;
                    d15 = Math.max(Math.max(d15, d3), d20 <= 0.0d ? d20 / (d2 - d13) : d20 < 0.0d ? (-d20) / (d2 + d13) : 1.0d);
                    i6++;
                    i5 = i7;
                    d8 = d17;
                    i2 = 2;
                }
                d3 = d19 / d4;
                d15 = Math.max(Math.max(d15, d3), d20 <= 0.0d ? d20 / (d2 - d13) : d20 < 0.0d ? (-d20) / (d2 + d13) : 1.0d);
                i6++;
                i5 = i7;
                d8 = d17;
                i2 = 2;
            }
            i4++;
            d14 = d15;
            iArr = iArr3;
            i = 1;
            i2 = 2;
            i3 = -1;
        }
        return d14;
    }

    public static final void LyrUgTu(ArrayList[] arrayListArr, DataModel_xFIPftT xfipftt, DataModel_EyVXRY eyVXRY, DataModel_EyVXRY eyVXRY2, DataModel_EyVXRY eyVXRY3, DataModel_EyVXRY eyVXRY4, double[] dArr, double[] dArr2, double d, double[] dArr3, double d2, double[] dArr4, double d3, double d4, double d5, double d6, double d7, double[] dArr5, double[] dArr6, double[] dArr7, int i, int i2, int i3) {
        ArrayList arrayList = arrayListArr[i3];
        List<iCSxP> list = arrayList;
        if (arrayList == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        if (list.size() > xfipftt.ADIKda) {
            int size = list.size();
            xfipftt.ADIKda = size;
            eyVXRY.ADIKda = new double[size];
            eyVXRY2.ADIKda = new double[size];
            eyVXRY3.ADIKda = new double[size];
            eyVXRY4.ADIKda = new double[size];
        }
        double d8 = dArr[i];
        double Ads_d9 = dArr2[i];
        double Graphics_d10 = (Ads_d9 * Ads_d9) + (d8 * d8);
        double UI_d11 = d8 / Graphics_d10;
        double d12 = (-Ads_d9) / Graphics_d10;
        int i4 = 0;
        for (iCSxP icsxp : list) {
            double ul9uLJUM = (icsxp.ul9uLJUM(i) - d) - dArr3[i];
            double d13 = UI_d11;
            double l844Z = (icsxp.l844Z(i) - d2) - dArr4[i];
            double d14 = ((d13 * ul9uLJUM) - (d12 * l844Z)) - d3;
            double d15 = ((l844Z * d13) + (ul9uLJUM * d12)) - d4;
            if (Math.abs(d14) <= d5 && Math.abs(d15) <= d6) {
                ((double[]) eyVXRY.ADIKda)[i4] = icsxp.ul9uLJUM(i) - d;
                ((double[]) eyVXRY2.ADIKda)[i4] = icsxp.l844Z(i) - d2;
                ((double[]) eyVXRY3.ADIKda)[i4] = icsxp.ul9uLJUM(i2) - d;
                ((double[]) eyVXRY4.ADIKda)[i4] = icsxp.l844Z(i2) - d2;
                i4++;
            }
            UI_d11 = d13;
        }
        int i5 = i4;
        if (!wZgCypW((double[]) eyVXRY.ADIKda, (double[]) eyVXRY2.ADIKda, (double[]) eyVXRY3.ADIKda, (double[]) eyVXRY4.ADIKda, i4, d7, PoseTrack_HQZUzW.whjgU((i2 - i) + (i3 * 2)), dArr5, 3) && i5 > 0) {
            double[] dArr8 = new double[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                dArr8[i6] = ((double[]) eyVXRY3.ADIKda)[i6] - ((double[]) eyVXRY.ADIKda)[i6];
            }
            if (i5 > 1) {
                Arrays.sort(dArr8);
            }
            double[] dArr9 = new double[i5];
            for (int i7 = 0; i7 < i5; i7++) {
                dArr9[i7] = ((double[]) eyVXRY4.ADIKda)[i7] - ((double[]) eyVXRY2.ADIKda)[i7];
            }
            if (i5 > 1) {
                Arrays.sort(dArr9);
            }
            dArr5[0] = 1.0d;
            dArr5[1] = 0.0d;
            int Ads_i8 = i5 / 2;
            dArr5[2] = dArr8[Ads_i8];
            dArr5[3] = dArr9[Ads_i8];
        }
        double d16 = dArr5[0];
        double d17 = dArr5[1];
        dArr[i2] = (dArr[i] * d16) - (dArr2[i] * d17);
        dArr2[i2] = (dArr2[i] * d16) + (dArr[i] * d17);
        dArr3[i2] = ((dArr3[i] * d16) - (dArr4[i] * d17)) + dArr5[2];
        dArr4[i2] = (dArr4[i] * d16) + (dArr3[i] * d17) + dArr5[3];
        dArr6[i2] = Math.atan2(d17, d16) + dArr6[i];
        dArr7[i2] = Math.log(Math.hypot(d16, d17)) + dArr7[i];
    }

    public static int NypfFTf(int i, byte[] bArr, int i2, int i3, s11 s11Var, kk0 kk0Var) {
        c01 c01Var = (c01) s11Var;
        int vnhhF08tq = vnhhF08tq(bArr, i2, kk0Var);
        c01Var.ETXmI(kk0Var.f6rOkeW);
        while (vnhhF08tq < i3) {
            int vnhhF08tq2 = vnhhF08tq(bArr, vnhhF08tq, kk0Var);
            if (i != kk0Var.f6rOkeW) {
                break;
            }
            vnhhF08tq = vnhhF08tq(bArr, vnhhF08tq2, kk0Var);
            c01Var.ETXmI(kk0Var.f6rOkeW);
        }
        return vnhhF08tq;
    }

    public static int Nz1TwXGk(int i, xi0 xi0Var) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return xi0Var.BeCsUfuE() + 1;
            case 7:
                return xi0Var.jFnKp() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public static double[] O6GpiiET(dXgw8gEq dxgw8geq, int i, double[] dArr) {
        double exp = Math.exp(dxgw8geq.HFMOOd6dn[i]);
        float[] fArr = dxgw8geq.UgSSdblux;
        double cos = Math.cos(fArr[i]) * exp;
        double sin = Math.sin(fArr[i]) * exp;
        double d = cos - 1.0d;
        double d2 = dArr[0];
        double d3 = dArr[1];
        return new double[]{(d * d2) - (sin * d3), (d * d3) + (sin * d2)};
    }

    public static final OEaAD QVd7WzeM(float f, float f2, float f3, float f4, float f5, float f6) {
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        float whjgU = v9PYFr2V.whjgU(f2, f, f6, f);
        float whjgU2 = v9PYFr2V.whjgU(f4, f3, f6, f3);
        f6rOkeW.AAWjF6fH(f, f5 - f3);
        f6rOkeW.ADIKda(whjgU, f5 - whjgU2);
        f6rOkeW.ADIKda(whjgU, whjgU2 + f5);
        f6rOkeW.ADIKda(f, f5 + f3);
        f6rOkeW.UgSSdblux();
        return f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(Timeline_xsf5Ve8AE xsf5ve8ae, boolean Ads_z, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, xxxBs8 xxxbs8, final OeH2scV0n oeH2scV0n5, boolean z2, xxxBs8 xxxbs82, final dLG4I dlg4i, final List list, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        xxxBs8 xxxbs83;
        Timeline_xsf5Ve8AE xsf5ve8ae2;
        boolean z3;
        final boolean Ads_z4;
        final xxxBs8 xxxbs84;
        final xxxBs8 xxxbs85;
        tjvwl tjvwlVar;
        Ag92vGOx1 ag92vGOx1;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        clnTCv2M clntcv2m;
        PoseTrack_A9wpCYS a9wpCYS2;
        ss1 ss1Var;
        int i4;
        boolean z5;
        int i5;
        ss1 ss1Var2;
        int i6;
        int hashCode;
        int hashCode2;
        boolean z6;
        Object NypfFTf;
        boolean z7;
        Ag92vGOx1 ag92vGOx12;
        boolean z8;
        xsf5ve8ae.getClass();
        String str = xsf5ve8ae.f6rOkeW;
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        a9wpCYS.tGbU5au(1919096072);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(xsf5ve8ae) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n4) ? 131072 : Parser.ARGC_LIMIT;
        }
        int i7 = i3 | 1572864;
        if ((i & 12582912) == 0) {
            i7 |= a9wpCYS.ADIKda(oeH2scV0n5) ? 8388608 : 4194304;
        }
        int Ads_i8 = i2 & 256;
        if (Ads_i8 != 0) {
            i7 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i7 |= a9wpCYS.pCMOplmOO(z2) ? 67108864 : 33554432;
        }
        int UI_i9 = i2 & 512;
        if (UI_i9 != 0) {
            i7 |= 805306368;
            xxxbs83 = xxxbs82;
        } else {
            xxxbs83 = xxxbs82;
            if ((i & 805306368) == 0) {
                i7 |= a9wpCYS.HFMOOd6dn(xxxbs83) ? 536870912 : 268435456;
            }
        }
        int i10 = i7;
        if (a9wpCYS.EdgpIq(i10 & 1, ((i10 & 306783379) == 306783378 && (((a9wpCYS.ADIKda(dlg4i) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(list) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            boolean z9 = Ads_i8 != 0 ? false : z2;
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            xxxBs8 xxxbs86 = UI_i9 != 0 ? ag92vGOx13 : xxxbs83;
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            tjvwl whjgU = kw71SC.whjgU(8.0f);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(str);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            ss1 ss1Var3 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf2 == ss1Var3) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(str);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == ss1Var3) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(xsf5ve8ae.whjgU);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf3;
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(1482666280);
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        if (T2AXuk0.HyZdy((String) it.next(), FrFCZD.KGq6Kc274((String) bcoboemnl4.getValue()).toString(), true)) {
                            ag92vGOx12 = ag92vGOx13;
                            z8 = true;
                            break;
                        }
                        it = it2;
                    }
                }
                ag92vGOx12 = ag92vGOx13;
                z8 = false;
                long j = XcKdE5p6S.QVd7WzeM;
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl3);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf4 == ss1Var3) {
                    NypfFTf4 = new Qblxt(bcoboemnl3, 4);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                clntcv2m = clntcv2m2;
                i5 = 9;
                tjvwlVar = whjgU;
                i4 = i10;
                bcoboemnl2 = bcoboemnl3;
                bcoboemnl = bcoboemnl4;
                ss1Var = ss1Var3;
                ag92vGOx1 = ag92vGOx12;
                z5 = false;
                EffectDef_P7QN3tBz.f6rOkeW((OeH2scV0n) NypfFTf4, EffectDef_ahYTF0COw.ABtCvv(-1205451563, new PoseTrack_e1hDne(z8, dlg4i, bcoboemnl4, bcoboemnl3, clntcv2m2), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-1380573865, new PoseTrack_oVpAj6Kv4(bcoboemnl3, clntcv2m2, 7), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-1555696167, new PoseTrack_Kdu3iXl5e(27, clntcv2m2), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(504226330, new PoseTrack_aDsHfHm5X(bcoboemnl4, z8, clntcv2m2, 9), a9wpCYS), null, j, 0L, 0L, 0L, null, a9wpCYS, 102435888, 0, 16020);
                a9wpCYS2 = a9wpCYS;
            } else {
                tjvwlVar = whjgU;
                ag92vGOx1 = ag92vGOx13;
                bcoboemnl = bcoboemnl4;
                bcoboemnl2 = bcoboemnl3;
                clntcv2m = clntcv2m2;
                a9wpCYS2 = a9wpCYS;
                ss1Var = ss1Var3;
                i4 = i10;
                z5 = false;
                i5 = 9;
                a9wpCYS2.rinpGNjq6(1479725434);
            }
            a9wpCYS2.VqSO4Lt(z5);
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.ul9uLJUM), tjvwlVar), z9 ? XcKdE5p6S.VqSO4Lt : XcKdE5p6S.K9OlLG, tjvwlVar);
            boolean z10 = (i4 & 7168) == 2048 ? true : z5;
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (z10) {
                ss1Var2 = ss1Var;
            } else {
                ss1Var2 = ss1Var;
                if (NypfFTf5 != ss1Var2) {
                    i6 = 2;
                    xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf5, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, i6);
                    wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                    hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                    xxxBs8 xxxbs87 = xxxbs86;
                    xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(xxxbs87, TimelineKeyframeEngine.ezDzCv6, 12.0f, 10.0f, 12.0f, 1);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z5);
                    hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_q6Jrxn.v1apS(), "Reorder", K1RHrz.wZgCypW(ag92vGOx1, 14.0f), !z9 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS, 432, 0);
                    a9wpCYS.VqSO4Lt(true);
                    String BD3Vg = !xsf5ve8ae.l844Z() ? clntcv2m.BD3Vg() : clntcv2m.C5ARi();
                    long j2 = XcKdE5p6S.NypfFTf;
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(i5);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                    int i11 = i4;
                    PoseTrack_SOH0xex.whjgU(BD3Vg, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx14, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, 11), j2, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597872, 0, 262056);
                    AudioDecodeAAC_Merged.pCMOplmOO(xsf5ve8ae.whjgU, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), zSYDwg6, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
                    EffectDef_ts0.ADIKda(oeH2scV0n, K1RHrz.wZgCypW(ag92vGOx14, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1728617658, new PoseTrack_QEu4ziTZ(5, xsf5ve8ae), a9wpCYS), a9wpCYS, ((i11 >> 6) & 14) | 1572912, 60);
                    z3 = Ads_z;
                    clnTCv2M clntcv2m3 = clntcv2m;
                    xsf5ve8ae2 = xsf5ve8ae;
                    EffectDef_ts0.ADIKda(oeH2scV0n2, K1RHrz.wZgCypW(ag92vGOx14, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1061519407, new PoseTrack_W8CJC(z3, clntcv2m3, 7), a9wpCYS), a9wpCYS, ((i11 >> 9) & 14) | 1572912, 60);
                    int i12 = i11 >> 12;
                    EffectDef_ts0.ADIKda(oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx14, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(718635598, new PoseTrack_Kdu3iXl5e(28, clntcv2m3), a9wpCYS), a9wpCYS, (i12 & 14) | 1572912, 60);
                    String O6yGQWd = clntcv2m3.O6yGQWd();
                    OeH2scV0n oeH2scV0n6 = null;
                    String FZAHrWL = oeH2scV0n5 == null ? clntcv2m3.FZAHrWL() : null;
                    z6 = (i11 & 29360128) != 8388608;
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!z6 || NypfFTf == ss1Var2) {
                        NypfFTf = new e1Xlh(3, oeH2scV0n5);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n7 = (OeH2scV0n) NypfFTf;
                    String Eubmlj9pJ = dlg4i == null ? clntcv2m3.Eubmlj9pJ() : null;
                    if (dlg4i == null) {
                        a9wpCYS.rinpGNjq6(-5478283);
                        bcOBOeMNL bcoboemnl5 = bcoboemnl;
                        bcOBOeMNL bcoboemnl6 = bcoboemnl2;
                        boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(bcoboemnl5) | a9wpCYS.ADIKda(xsf5ve8ae2) | a9wpCYS.HFMOOd6dn(bcoboemnl6);
                        Object NypfFTf6 = a9wpCYS.NypfFTf();
                        if (HFMOOd6dn4 || NypfFTf6 == ss1Var2) {
                            NypfFTf6 = new GLRender_XMYt1(xsf5ve8ae2, bcoboemnl5, bcoboemnl6, 23);
                            a9wpCYS.IlzY9q(NypfFTf6);
                        }
                        oeH2scV0n6 = (OeH2scV0n) NypfFTf6;
                        z7 = false;
                    } else {
                        z7 = false;
                        a9wpCYS.rinpGNjq6(-5431815);
                    }
                    a9wpCYS.VqSO4Lt(z7);
                    PoseTrack_AMB0wZuB.f6rOkeW(O6yGQWd, oeH2scV0n4, null, FZAHrWL, oeH2scV0n7, Eubmlj9pJ, oeH2scV0n6, a9wpCYS, i12 & Token.DOT);
                    a9wpCYS.VqSO4Lt(true);
                    xxxbs85 = ag92vGOx14;
                    Ads_z4 = z9;
                    xxxbs84 = xxxbs87;
                }
            }
            i6 = 2;
            NypfFTf5 = new e1Xlh(2, oeH2scV0n2);
            a9wpCYS2.IlzY9q(NypfFTf5);
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf5, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, i6);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi22 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi22, yzolvGg3);
            PoseTrack_B4nhmkOZi b4nhmkOZi32 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi32);
            PoseTrack_B4nhmkOZi b4nhmkOZi42 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, hnbcH3);
            xxxBs8 xxxbs872 = xxxbs86;
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(xxxbs872, TimelineKeyframeEngine.ezDzCv6, 12.0f, 10.0f, 12.0f, 1);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z5);
            hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg22 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi22, yzolvGg22);
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi32);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, hnbcH22);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_q6Jrxn.v1apS(), "Reorder", K1RHrz.wZgCypW(ag92vGOx1, 14.0f), !z9 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS, 432, 0);
            a9wpCYS.VqSO4Lt(true);
            String BD3Vg2 = !xsf5ve8ae.l844Z() ? clntcv2m.BD3Vg() : clntcv2m.C5ARi();
            long j22 = XcKdE5p6S.NypfFTf;
            long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(i5);
            ZSYDwg6 zSYDwg62 = ZSYDwg6.K9OlLG;
            Ag92vGOx1 ag92vGOx142 = ag92vGOx1;
            int i112 = i4;
            PoseTrack_SOH0xex.whjgU(BD3Vg2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx142, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, 11), j22, kYyJL6z2, null, zSYDwg62, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597872, 0, 262056);
            AudioDecodeAAC_Merged.pCMOplmOO(xsf5ve8ae.whjgU, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), zSYDwg62, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
            EffectDef_ts0.ADIKda(oeH2scV0n, K1RHrz.wZgCypW(ag92vGOx142, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1728617658, new PoseTrack_QEu4ziTZ(5, xsf5ve8ae), a9wpCYS), a9wpCYS, ((i112 >> 6) & 14) | 1572912, 60);
            z3 = Ads_z;
            clnTCv2M clntcv2m32 = clntcv2m;
            xsf5ve8ae2 = xsf5ve8ae;
            EffectDef_ts0.ADIKda(oeH2scV0n2, K1RHrz.wZgCypW(ag92vGOx142, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1061519407, new PoseTrack_W8CJC(z3, clntcv2m32, 7), a9wpCYS), a9wpCYS, ((i112 >> 9) & 14) | 1572912, 60);
            int i122 = i112 >> 12;
            EffectDef_ts0.ADIKda(oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx142, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(718635598, new PoseTrack_Kdu3iXl5e(28, clntcv2m32), a9wpCYS), a9wpCYS, (i122 & 14) | 1572912, 60);
            String O6yGQWd2 = clntcv2m32.O6yGQWd();
            OeH2scV0n oeH2scV0n62 = null;
            if (oeH2scV0n5 == null) {
            }
            if ((i112 & 29360128) != 8388608) {
            }
            NypfFTf = a9wpCYS.NypfFTf();
            if (!z6) {
            }
            NypfFTf = new e1Xlh(3, oeH2scV0n5);
            a9wpCYS.IlzY9q(NypfFTf);
            OeH2scV0n oeH2scV0n72 = (OeH2scV0n) NypfFTf;
            if (dlg4i == null) {
            }
            if (dlg4i == null) {
            }
            a9wpCYS.VqSO4Lt(z7);
            PoseTrack_AMB0wZuB.f6rOkeW(O6yGQWd2, oeH2scV0n4, null, FZAHrWL, oeH2scV0n72, Eubmlj9pJ, oeH2scV0n62, a9wpCYS, i122 & Token.DOT);
            a9wpCYS.VqSO4Lt(true);
            xxxbs85 = ag92vGOx142;
            Ads_z4 = z9;
            xxxbs84 = xxxbs872;
        } else {
            xsf5ve8ae2 = xsf5ve8ae;
            z3 = Ads_z;
            a9wpCYS.VIhQS3();
            Ads_z4 = z2;
            xxxbs84 = xxxbs83;
            xxxbs85 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final boolean z11 = z3;
            final Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae2;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: fg5f3Jq
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    PoseTrack_Ws70Ncn.UgSSdblux(Timeline_xsf5Ve8AE.this, z11, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, xxxbs85, oeH2scV0n5, Ads_z4, xxxbs84, dlg4i, list, (PoseTrack_A9wpCYS) obj, YjE2wtb2, i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static int UhKhm3qDn(Object obj, nk1 nk1Var, byte[] bArr, int i, int i2, int i3, kk0 kk0Var) {
        int i4 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i4;
        A05T2PMh(i4);
        int rGxYDgGQl = ((sf1) nk1Var).rGxYDgGQl(obj, bArr, i, i2, i3, kk0Var);
        kk0Var.ul9uLJUM--;
        kk0Var.ezDzCv6 = obj;
        return rGxYDgGQl;
    }

    public static double[] VqSO4Lt(ArrayList arrayList, int[] iArr) {
        ArrayList arrayList2 = new ArrayList(iArr.length);
        int i = 0;
        for (int i2 : iArr) {
            arrayList2.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i2)).f6rOkeW));
        }
        ArrayList arrayList3 = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList3.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i3)).whjgU));
        }
        double[] K9OlLG = K9OlLG(arrayList2, arrayList3);
        ArrayList arrayList4 = new ArrayList(iArr.length);
        for (int i4 : iArr) {
            arrayList4.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i4)).ezDzCv6));
        }
        ArrayList arrayList5 = new ArrayList(iArr.length);
        for (int i5 : iArr) {
            arrayList5.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i5)).ul9uLJUM));
        }
        double[] K9OlLG2 = K9OlLG(arrayList4, arrayList5);
        double[] dArr = new double[iArr.length * 18];
        int length = iArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = iArr[i6];
            double d = (K9OlLG[i] * ((C6AEa5tMO) arrayList.get(i7)).f6rOkeW) + K9OlLG[2];
            double d2 = (K9OlLG[i] * ((C6AEa5tMO) arrayList.get(i7)).whjgU) + K9OlLG[3];
            int Ads_i8 = i;
            double d3 = (K9OlLG2[i] * ((C6AEa5tMO) arrayList.get(i7)).ezDzCv6) + K9OlLG2[2];
            double d4 = (K9OlLG2[Ads_i8] * ((C6AEa5tMO) arrayList.get(i7)).ul9uLJUM) + K9OlLG2[3];
            int UI_i9 = i6 * 18;
            double d5 = -d;
            dArr[UI_i9] = d5;
            double[] dArr2 = K9OlLG;
            double d6 = -d2;
            dArr[UI_i9 + 1] = d6;
            dArr[UI_i9 + 2] = -1.0d;
            dArr[UI_i9 + 6] = d3 * d;
            dArr[UI_i9 + 7] = d3 * d2;
            dArr[UI_i9 + 8] = d3;
            dArr[UI_i9 + 12] = d5;
            dArr[UI_i9 + 13] = d6;
            dArr[UI_i9 + 14] = -1.0d;
            dArr[UI_i9 + 15] = d * d4;
            dArr[UI_i9 + 16] = d2 * d4;
            dArr[UI_i9 + 17] = d4;
            i6++;
            K9OlLG = dArr2;
            i = Ads_i8;
            K9OlLG2 = K9OlLG2;
        }
        double[] dArr3 = K9OlLG;
        int i10 = i;
        double[] vm8bbaTX = EffectDef_kpF3wsvz.vm8bbaTX(dArr, iArr.length * 2, 9);
        double[] qLct9R1Ik = qLct9R1Ik(u7AVZt5(K9OlLG2));
        if (qLct9R1Ik == null) {
            return null;
        }
        double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(qLct9R1Ik, vm8bbaTX), u7AVZt5(dArr3));
        double d7 = ABtCvv[8];
        if (Math.abs(d7) < 1.0E-12d) {
            return ABtCvv;
        }
        double[] dArr4 = new double[9];
        for (int i11 = i10; i11 < 9; i11++) {
            dArr4[i11] = ABtCvv[i11] / d7;
        }
        return dArr4;
    }

    public static void YjE2wtb2(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            j8bBm6Bc(i2, objArr[i2]);
        }
    }

    public static double[] efpUr(List list, double[] dArr, double[] dArr2) {
        int size = list.size();
        int i = size * 2;
        double[] dArr3 = new double[size * 8];
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            LEH3aiY lEH3aiY = (LEH3aiY) it.next();
            double[] dArr4 = lEH3aiY.f6rOkeW;
            double[] dArr5 = lEH3aiY.whjgU;
            double d = dArr[i2];
            double d2 = dArr2[i2];
            int i4 = i2 * 8;
            dArr3[i4] = (dArr4[6] * d) - dArr4[0];
            dArr3[i4 + 1] = (dArr4[7] * d) - dArr4[1];
            dArr3[i4 + 2] = (dArr4[8] * d) - dArr4[2];
            dArr3[i4 + 3] = (d * dArr5[2]) - dArr5[0];
            dArr3[i4 + 4] = (dArr4[6] * d2) - dArr4[3];
            dArr3[i4 + 5] = (dArr4[7] * d2) - dArr4[4];
            dArr3[i4 + 6] = (dArr4[8] * d2) - dArr4[5];
            dArr3[i4 + 7] = (d2 * dArr5[2]) - dArr5[1];
            i2 = i3;
        }
        double[] vm8bbaTX = EffectDef_kpF3wsvz.vm8bbaTX(dArr3, i, 4);
        if (Math.abs(vm8bbaTX[3]) < 1.0E-12d) {
            return null;
        }
        double d3 = vm8bbaTX[0];
        double d4 = vm8bbaTX[3];
        double[] dArr6 = {d3 / d4, vm8bbaTX[1] / d4, vm8bbaTX[2] / d4};
        if (Math.abs(dArr6[0]) > Double.MAX_VALUE || Math.abs(dArr6[1]) > Double.MAX_VALUE || Math.abs(dArr6[2]) > Double.MAX_VALUE) {
            return null;
        }
        return dArr6;
    }

    public static final void ezDzCv6(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, U9XepNgT u9XepNgT, bcOBOeMNL bcoboemnl3, dLG4I dlg4i) {
        if (IfHYK.JDp16(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH) != null) {
            dlg4i.invoke(Float.valueOf(r0.intValue()));
        }
        Boolean bool = Boolean.FALSE;
        bcoboemnl2.setValue(bool);
        bcoboemnl3.setValue(bool);
        if (u9XepNgT != null) {
            ((Lig4Y) u9XepNgT).f6rOkeW();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [xxxBs8] */
    public static final void f6rOkeW(final float f, int i, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, String str) {
        Boolean bool;
        Object j4LLUf8f;
        Ag92vGOx1 ag92vGOx1;
        Ag92vGOx1 ag92vGOx12;
        bcOBOeMNL bcoboemnl;
        dLG4I dlg4i2;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-1032299195);
        int i2 = (a9wpCYS2.ul9uLJUM(f) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            U9XepNgT u9XepNgT = (U9XepNgT) a9wpCYS2.QVd7WzeM(RyRPy.K9OlLG);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, ""));
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (NypfFTf4 == obj) {
                NypfFTf4 = new DhbmbeV();
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            DhbmbeV dhbmbeV = (DhbmbeV) NypfFTf4;
            Boolean bool2 = (Boolean) bcoboemnl4.getValue();
            bool2.getClass();
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(u9XepNgT);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            Skjdi skjdi = null;
            if (HFMOOd6dn || NypfFTf5 == obj) {
                bool = bool2;
                j4LLUf8f = new J4LLUf8f(dhbmbeV, u9XepNgT, bcoboemnl4, skjdi, 0);
                u9XepNgT = u9XepNgT;
                bcoboemnl4 = bcoboemnl4;
                a9wpCYS2.IlzY9q(j4LLUf8f);
            } else {
                j4LLUf8f = NypfFTf5;
                bool = bool2;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) j4LLUf8f, bool);
            tjvwl whjgU = kw71SC.whjgU(6.0f);
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx13, 38.0f), 26.0f), whjgU), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), 1.0f, ((Boolean) bcoboemnl4.getValue()).booleanValue() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, whjgU);
            if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(97957549);
                a9wpCYS2.VqSO4Lt(false);
                Ag92vGOx1 ag92vGOx14 = ag92vGOx13;
                ag92vGOx1 = ag92vGOx14;
                ag92vGOx12 = ag92vGOx14;
            } else {
                a9wpCYS2.rinpGNjq6(97958595);
                boolean Ads_z = (i2 & 14) == 4;
                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                if (Ads_z || NypfFTf6 == obj) {
                    NypfFTf6 = new OeH2scV0n() { // from class: kcqDnm
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            String valueOf = String.valueOf(ModelVideoImportPipeline.JYycKj(f));
                            bcoboemnl5.setValue(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(0, valueOf.length()), valueOf));
                            bcoboemnl6.setValue(Boolean.FALSE);
                            bcoboemnl4.setValue(Boolean.TRUE);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS2.IlzY9q(NypfFTf6);
                }
                ?? HFMOOd6dn2 = MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx13, false, null, null, (OeH2scV0n) NypfFTf6, 15);
                ag92vGOx1 = ag92vGOx13;
                a9wpCYS2.VqSO4Lt(false);
                ag92vGOx12 = HFMOOd6dn2;
            }
            xxxBs8 l844Z = K9OlLG.l844Z(ag92vGOx12);
            boolean z2 = (i2 & Token.DOT) == 32;
            Object NypfFTf7 = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf7 == obj) {
                NypfFTf7 = new dJXlO9avQ(str, 4);
                a9wpCYS2.IlzY9q(NypfFTf7);
            }
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(l844Z, false, (dLG4I) NypfFTf7);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-1240914660);
                TYxuuP tYxuuP = (TYxuuP) bcoboemnl5.getValue();
                xxxBs8 f6rOkeW2 = androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), dhbmbeV);
                int i3 = i2 & 896;
                boolean HFMOOd6dn3 = (i3 == 256) | a9wpCYS2.HFMOOd6dn(u9XepNgT);
                Object NypfFTf8 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf8 == obj) {
                    bcoboemnl = bcoboemnl5;
                    dlg4i2 = null;
                    U9XepNgT u9XepNgT2 = u9XepNgT;
                    NJOxU06c3 nJOxU06c3 = new NJOxU06c3(bcoboemnl6, bcoboemnl4, u9XepNgT2, bcoboemnl, dlg4i);
                    bcoboemnl2 = bcoboemnl6;
                    u9XepNgT = u9XepNgT2;
                    a9wpCYS2.IlzY9q(nJOxU06c3);
                    NypfFTf8 = nJOxU06c3;
                } else {
                    bcoboemnl = bcoboemnl5;
                    dlg4i2 = null;
                    bcoboemnl2 = bcoboemnl6;
                }
                xxxBs8 whjgU2 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(f6rOkeW2, (dLG4I) NypfFTf8);
                k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), ZSYDwg6.K9OlLG, null, null, null, 0L, 3, 0L, null, 16744440);
                T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
                Mh1YfN8t mh1YfN8t = new Mh1YfN8t(3, 7, Token.IMPORT);
                boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(u9XepNgT) | (i3 == 256);
                Object NypfFTf9 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf9 == obj) {
                    bcOBOeMNL bcoboemnl7 = bcoboemnl;
                    bcOBOeMNL bcoboemnl8 = bcoboemnl4;
                    bcoboemnl3 = bcoboemnl7;
                    NJOxU06c3 nJOxU06c32 = new NJOxU06c3(u9XepNgT, bcoboemnl3, dlg4i, bcoboemnl8, bcoboemnl2);
                    a9wpCYS2.IlzY9q(nJOxU06c32);
                    NypfFTf9 = nJOxU06c32;
                } else {
                    bcoboemnl3 = bcoboemnl;
                }
                XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf9, dlg4i2, 62);
                Object NypfFTf10 = a9wpCYS2.NypfFTf();
                if (NypfFTf10 == obj) {
                    NypfFTf10 = new LuV0X(bcoboemnl3, 18);
                    a9wpCYS2.IlzY9q(NypfFTf10);
                }
                ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) NypfFTf10, whjgU2, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS2, 102236208, 24576, 48664);
                a9wpCYS2 = a9wpCYS2;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(-1239910136);
                PoseTrack_SOH0xex.whjgU(String.valueOf(ModelVideoImportPipeline.JYycKj(f)), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 24576, 245674);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new nhUTGq1hN(f, str, dlg4i, i);
        }
    }

    public static void j8bBm6Bc(int i, Object obj) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn(H6OWkXZ5h.wZgCypW("at index ", i, new StringBuilder(String.valueOf(i).length() + 9)));
    }

    public static int jFnKp(nk1 nk1Var, int i, byte[] bArr, int i2, int i3, s11 s11Var, kk0 kk0Var) {
        sz0 whjgU = nk1Var.whjgU();
        nk1 nk1Var2 = nk1Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        kk0 kk0Var2 = kk0Var;
        int EdgpIq = EdgpIq(whjgU, nk1Var2, bArr2, i2, i4, kk0Var2);
        nk1Var2.ul9uLJUM(whjgU);
        kk0Var2.ezDzCv6 = whjgU;
        s11Var.add(whjgU);
        while (EdgpIq < i4) {
            kk0 kk0Var3 = kk0Var2;
            int i5 = i4;
            int vnhhF08tq = vnhhF08tq(bArr2, EdgpIq, kk0Var3);
            if (i != kk0Var3.f6rOkeW) {
                break;
            }
            byte[] bArr3 = bArr2;
            nk1 nk1Var3 = nk1Var2;
            sz0 whjgU2 = nk1Var3.whjgU();
            EdgpIq = EdgpIq(whjgU2, nk1Var3, bArr3, vnhhF08tq, i5, kk0Var3);
            nk1Var2 = nk1Var3;
            bArr2 = bArr3;
            i4 = i5;
            kk0Var2 = kk0Var3;
            nk1Var2.ul9uLJUM(whjgU2);
            kk0Var2.ezDzCv6 = whjgU2;
            s11Var.add(whjgU2);
        }
        return EdgpIq;
    }

    public static double kYyJL6z(double[] dArr, C6AEa5tMO c6AEa5tMO) {
        double d = dArr[0];
        double d2 = c6AEa5tMO.f6rOkeW;
        double d3 = dArr[1];
        double d4 = c6AEa5tMO.whjgU;
        double d5 = (d3 * d4) + (d * d2) + dArr[2];
        double d6 = dArr[3];
        double d7 = dArr[4];
        double d8 = (d7 * d4) + (d6 * d2) + dArr[5];
        double Ads_d9 = dArr[6];
        double Graphics_d10 = dArr[7];
        double UI_d11 = (d4 * Graphics_d10) + (d2 * Ads_d9) + dArr[8];
        double d12 = c6AEa5tMO.ezDzCv6;
        double d13 = c6AEa5tMO.ul9uLJUM;
        double d14 = (d6 * d13) + (d * d12) + Ads_d9;
        double d15 = (d7 * d13) + (d3 * d12) + Graphics_d10;
        double d16 = (d13 * d8) + (d12 * d5) + UI_d11;
        double d17 = d14 * d14;
        double d18 = d15 * d15;
        double d19 = d18 + d17 + (d8 * d8) + (d5 * d5);
        if (d19 > 0.0d) {
            return (d16 * d16) / d19;
        }
        return Double.MAX_VALUE;
    }

    public static final void l844Z(String str, ArrayList arrayList, OeH2scV0n oeH2scV0n, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        str.getClass();
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(568417173);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(arrayList) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            String obj = FrFCZD.KGq6Kc274((String) bcoboemnl.getValue()).toString();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (T2AXuk0.HyZdy((String) obj2, obj, true)) {
                        Ads_z = true;
                        break;
                    }
                }
            }
            Ads_z = false;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n, null, EffectDef_ahYTF0COw.ABtCvv(560479966, new PoseTrack_GxEWLn7Ce(clntcv2m, Ads_z, bcoboemnl, oeH2scV0n, obj.length() > 0 && !Ads_z, dlg4i, obj, 0), a9wpCYS), a9wpCYS, ((i2 >> 6) & 14) | 384, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(str, (Object) arrayList, (Object) oeH2scV0n, (Object) dlg4i, i, 19);
        }
    }

    public static void lfEweIeJ(int i, long j, String str, int i2, PriorityQueue priorityQueue) {
        l9 l9Var = new l9(i2, j, str);
        if ((priorityQueue.size() != i || (((l9) priorityQueue.peek()).ezDzCv6 <= i2 && ((l9) priorityQueue.peek()).f6rOkeW <= j)) && !priorityQueue.contains(l9Var)) {
            priorityQueue.add(l9Var);
            if (priorityQueue.size() > i) {
                priorityQueue.poll();
            }
        }
    }

    public static double nccOKIk2y(double[] dArr, double[] dArr2, C6AEa5tMO c6AEa5tMO) {
        double d = dArr[6] * c6AEa5tMO.f6rOkeW;
        double d2 = dArr[7];
        double d3 = c6AEa5tMO.whjgU;
        double d4 = (d2 * d3) + d + dArr[8];
        double d5 = dArr2[6];
        double d6 = c6AEa5tMO.ezDzCv6;
        double d7 = dArr2[7];
        double d8 = c6AEa5tMO.ul9uLJUM;
        double Ads_d9 = (d7 * d8) + (d5 * d6) + dArr2[8];
        if (Math.abs(d4) < 1.0E-12d || Math.abs(Ads_d9) < 1.0E-12d) {
            return Double.MAX_VALUE;
        }
        double Graphics_d10 = dArr[0];
        double UI_d11 = c6AEa5tMO.f6rOkeW;
        double d12 = (((dArr[1] * d3) + (Graphics_d10 * UI_d11)) + dArr[2]) / d4;
        double d13 = (((dArr[4] * d3) + (dArr[3] * UI_d11)) + dArr[5]) / d4;
        double d14 = (((dArr2[1] * d8) + (dArr2[0] * d6)) + dArr2[2]) / Ads_d9;
        double d15 = d12 - d6;
        double d16 = d13 - d8;
        double d17 = d16 * d16;
        double d18 = d14 - UI_d11;
        double d19 = ((((dArr2[4] * d8) + (dArr2[3] * d6)) + dArr2[5]) / Ads_d9) - d3;
        return ((d19 * d19) + (d18 * d18) + d17 + (d15 * d15)) * 0.5d;
    }

    public static int nxY6Wnl(int i, byte[] bArr, int i2, int i3, zr1 zr1Var, kk0 kk0Var) {
        if ((i >>> 3) == 0) {
            Analytics_BvM6dqV.HFMOOd6dn("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int w1oFEcp8 = w1oFEcp8(bArr, i2, kk0Var);
            zr1Var.ezDzCv6(i, Long.valueOf(kk0Var.whjgU));
            return w1oFEcp8;
        }
        if (i4 == 1) {
            zr1Var.ezDzCv6(i, Long.valueOf(ABtCvv(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int vnhhF08tq = vnhhF08tq(bArr, i2, kk0Var);
            int i5 = kk0Var.f6rOkeW;
            if (i5 < 0) {
                Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - vnhhF08tq) {
                Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                zr1Var.ezDzCv6(i, gn0.AAWjF6fH);
            } else {
                zr1Var.ezDzCv6(i, gn0.VqSO4Lt(bArr, vnhhF08tq, i5));
            }
            return vnhhF08tq + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zr1Var.ezDzCv6(i, Integer.valueOf(JDp16(i2, bArr)));
                return i2 + 4;
            }
            Analytics_BvM6dqV.HFMOOd6dn("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        zr1 whjgU = zr1.whjgU();
        int i7 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i7;
        A05T2PMh(i7);
        int Ads_i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int vnhhF08tq2 = vnhhF08tq(bArr, i2, kk0Var);
            int UI_i9 = kk0Var.f6rOkeW;
            if (UI_i9 == i6) {
                Ads_i8 = UI_i9;
                i2 = vnhhF08tq2;
                break;
            }
            i2 = nxY6Wnl(UI_i9, bArr, vnhhF08tq2, i3, whjgU, kk0Var);
            Ads_i8 = UI_i9;
        }
        kk0Var.ul9uLJUM--;
        if (i2 > i3 || Ads_i8 != i6) {
            Analytics_BvM6dqV.HFMOOd6dn("Failed to parse the message.");
            return 0;
        }
        zr1Var.ezDzCv6(i, whjgU);
        return i2;
    }

    public static CxxXZgLm pCMOplmOO(double d, ArrayList arrayList, boolean Ads_z, double[] dArr, double[] dArr2, int[] iArr) {
        double d2;
        int i;
        int i2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        double[] dArr3;
        char c;
        int[] iArr2 = iArr;
        LEH3aiY lEH3aiY = new LEH3aiY(new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d}, new double[3]);
        LEH3aiY lEH3aiY2 = new LEH3aiY(dArr, dArr2);
        double[] f6rOkeW = lEH3aiY2.f6rOkeW();
        double d3 = 4.0d * d * d;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int length = iArr2.length;
        int i3 = 0;
        while (true) {
            d2 = 0.0d;
            if (i3 >= length) {
                break;
            }
            int i4 = iArr2[i3];
            C6AEa5tMO c6AEa5tMO = (C6AEa5tMO) arrayList.get(i4);
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(lEH3aiY, lEH3aiY2);
            LEH3aiY lEH3aiY3 = lEH3aiY;
            double d4 = c6AEa5tMO.f6rOkeW;
            double d5 = c6AEa5tMO.ul9uLJUM;
            double d6 = c6AEa5tMO.whjgU;
            double d7 = c6AEa5tMO.ezDzCv6;
            double[] efpUr = efpUr(w1oFEcp8, new double[]{d4, d7}, new double[]{d6, d5});
            if (efpUr != null) {
                double d8 = efpUr[2];
                if (d8 > 0.0d) {
                    i = length;
                    i2 = i3;
                    arrayList2 = arrayList5;
                    arrayList3 = arrayList6;
                    double[] ezDzCv6 = lEH3aiY2.ezDzCv6(efpUr[0], efpUr[1], d8);
                    double Ads_d9 = ezDzCv6[2];
                    if (Ads_d9 > 0.0d) {
                        double Graphics_d10 = efpUr[0];
                        double UI_d11 = efpUr[2];
                        dArr3 = f6rOkeW;
                        double d12 = (Graphics_d10 / UI_d11) - c6AEa5tMO.f6rOkeW;
                        double d13 = (efpUr[1] / UI_d11) - d6;
                        double d14 = (ezDzCv6[0] / Ads_d9) - d7;
                        double d15 = (ezDzCv6[1] / Ads_d9) - d5;
                        if ((d13 * d13) + (d12 * d12) <= d3 && (d15 * d15) + (d14 * d14) <= d3) {
                            c = 3;
                            double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(EffectDef_kpF3wsvz.BeCsUfuE(EffectDef_kpF3wsvz.nRQYckxJL(efpUr), EffectDef_kpF3wsvz.nRQYckxJL(new double[]{efpUr[0] - dArr3[0], efpUr[1] - dArr3[1], efpUr[2] - dArr3[2]})), -1.0d, 1.0d);
                            arrayList4.add(Integer.valueOf(i4));
                            arrayList2.add(efpUr);
                            arrayList3.add(Double.valueOf((Math.acos(lfEweIeJ) * 180.0d) / 3.141592653589793d));
                            i3 = i2 + 1;
                            length = i;
                            iArr2 = iArr;
                            arrayList5 = arrayList2;
                            arrayList6 = arrayList3;
                            f6rOkeW = dArr3;
                            lEH3aiY = lEH3aiY3;
                        }
                    } else {
                        dArr3 = f6rOkeW;
                    }
                    c = 3;
                    i3 = i2 + 1;
                    length = i;
                    iArr2 = iArr;
                    arrayList5 = arrayList2;
                    arrayList6 = arrayList3;
                    f6rOkeW = dArr3;
                    lEH3aiY = lEH3aiY3;
                }
            }
            dArr3 = f6rOkeW;
            arrayList3 = arrayList6;
            i = length;
            i2 = i3;
            arrayList2 = arrayList5;
            c = 3;
            i3 = i2 + 1;
            length = i;
            iArr2 = iArr;
            arrayList5 = arrayList2;
            arrayList6 = arrayList3;
            f6rOkeW = dArr3;
            lEH3aiY = lEH3aiY3;
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = arrayList5;
        ZX2rm3VDs.QsFrG(arrayList7);
        if (!arrayList7.isEmpty()) {
            Object obj = arrayList7.get(arrayList7.size() / 2);
            obj.getClass();
            d2 = ((Number) obj).doubleValue();
        }
        return new CxxXZgLm(d2, arrayList8, Ads_z, dArr, dArr2, BVWVeKmIb.VlVBNV4cW(arrayList4));
    }

    public static double[] qLct9R1Ik(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[4];
        double d3 = dArr[8];
        double d4 = dArr[5];
        double d5 = dArr[7];
        double f6rOkeW = lwH0w.f6rOkeW(d4, d5, d2 * d3, d);
        double d6 = dArr[1];
        double d7 = dArr[3];
        double d8 = dArr[6];
        double Ads_d9 = (((d7 * d5) - (d2 * d8)) * dArr[2]) + (f6rOkeW - (((d3 * d7) - (d4 * d8)) * d6));
        if (Math.abs(Ads_d9) < 1.0E-300d || Double.isNaN(Ads_d9)) {
            return null;
        }
        double Graphics_d10 = 1.0d / Ads_d9;
        double UI_d11 = dArr[4];
        double d12 = dArr[8];
        double d13 = dArr[5];
        double d14 = dArr[7];
        double f6rOkeW2 = lwH0w.f6rOkeW(d13, d14, UI_d11 * d12, Graphics_d10);
        double d15 = dArr[2];
        double d16 = dArr[1];
        double f6rOkeW3 = lwH0w.f6rOkeW(d16, d12, d15 * d14, Graphics_d10);
        double f6rOkeW4 = lwH0w.f6rOkeW(d15, UI_d11, d16 * d13, Graphics_d10);
        double d17 = dArr[6];
        double d18 = d13 * d17;
        double d19 = dArr[3];
        double f6rOkeW5 = lwH0w.f6rOkeW(d19, d12, d18, Graphics_d10);
        double d20 = dArr[0];
        return new double[]{f6rOkeW2, f6rOkeW3, f6rOkeW4, f6rOkeW5, lwH0w.f6rOkeW(d15, d17, d20 * d12, Graphics_d10), lwH0w.f6rOkeW(d20, d13, d15 * d19, Graphics_d10), lwH0w.f6rOkeW(UI_d11, d17, d19 * d14, Graphics_d10), lwH0w.f6rOkeW(d20, d14, d16 * d17, Graphics_d10), lwH0w.f6rOkeW(d16, d19, d20 * UI_d11, Graphics_d10)};
    }

    public static qe1 rDKpR1(oe1 oe1Var) {
        MediaCodec_q20 q20Var = oe1Var.LyrUgTu;
        te1 te1Var = new te1(((ol1) q20Var.AAWjF6fH).whjgU());
        try {
            Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
            if (A05T2PMh == null) {
                throw new GeneralSecurityException("Conscrypt not available");
            }
            Mac.getInstance("AESCMAC", A05T2PMh);
            return new WorkMgr_UtE8I3HR0(te1Var, 29, new WorkMgr_kKz4q(((ol1) q20Var.AAWjF6fH).whjgU(), A05T2PMh));
        } catch (GeneralSecurityException unused) {
            return te1Var;
        }
    }

    public static void rGxYDgGQl(DataModel_a9Dr4 a9dr4, int i, int[] iArr) {
        int i2 = 0;
        while (i2 < iArr.length) {
            int ezDzCv6 = a9dr4.ezDzCv6(0, i);
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    iArr[i2] = ezDzCv6;
                    i2++;
                    break;
                } else if (iArr[i3] == ezDzCv6) {
                    break;
                } else {
                    i3++;
                }
            }
        }
    }

    public static boolean rj2oTU(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double Ads_d9) {
        double Graphics_d10 = (((d5 * d) - (d6 * d2)) + d7) - d3;
        double UI_d11 = (((d5 * d2) + (d * d6)) + d8) - d4;
        return (UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10) <= Ads_d9;
    }

    public static double[] u7AVZt5(double[] dArr) {
        double d = dArr[0];
        return new double[]{d, 0.0d, dArr[2], 0.0d, d, dArr[3], 0.0d, 0.0d, 1.0d};
    }

    public static int udFZ2CUi(int i, int i2, kk0 kk0Var, byte[] bArr) {
        byte Ads_b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & Token.WITH;
        if (Ads_b >= 0) {
            kk0Var.f6rOkeW = i4 | (Ads_b << 7);
            return i3;
        }
        int i5 = i4 | ((Ads_b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            kk0Var.f6rOkeW = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int Ads_i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            kk0Var.f6rOkeW = i7 | (b3 << 21);
            return Ads_i8;
        }
        int UI_i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[Ads_i8];
        if (b4 >= 0) {
            kk0Var.f6rOkeW = UI_i9 | (b4 << 28);
            return i10;
        }
        int i11 = UI_i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                kk0Var.f6rOkeW = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static final void ul9uLJUM(final float f, final long j, final String str, final dLG4I dlg4i, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        str.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1206466236);
        int i2 = i | (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            float pow = (float) Math.pow(EffectDef_p54LN8d.j8bBm6Bc((f - 6.0f) / 74.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f), 0.5882352590560913d);
            xxxBs8 ezDzCv6 = K1RHrz.ezDzCv6(xxxbs8, 1.0f);
            boolean HFMOOd6dn = ((i2 & 896) == 256) | ((i2 & 14) == 4) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj) {
                NypfFTf = new zHCuvYh(str, f, nxY6Wnl, 2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(ezDzCv6, false, (dLG4I) NypfFTf);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                NypfFTf2 = new PoseTrack_qV9PEI7(nxY6Wnl, 5);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf2);
            boolean ul9uLJUM = a9wpCYS.ul9uLJUM(pow) | ((i2 & Token.DOT) == 32);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ul9uLJUM || NypfFTf3 == obj) {
                NypfFTf3 = new GzlyJNwML(pow, j, 3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf3));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(f, j, str, dlg4i, xxxbs8, i) { // from class: eg9Lbo
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ float ADIKda;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ String QVd7WzeM;
                public final /* synthetic */ xxxBs8 yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    PoseTrack_Ws70Ncn.ul9uLJUM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static Object v1apS(KZyfnzK kZyfnzK, Hbh8MYh hbh8MYh, int i) {
        switch (hbh8MYh.ordinal()) {
            case 0:
                return Double.valueOf(kZyfnzK.LyrUgTu());
            case 1:
                return Float.valueOf(kZyfnzK.qLct9R1Ik());
            case 2:
                return Long.valueOf(kZyfnzK.O6GpiiET());
            case 3:
                return Long.valueOf(kZyfnzK.lfEweIeJ());
            case 4:
                return Integer.valueOf(kZyfnzK.rGxYDgGQl());
            case 5:
                return Long.valueOf(kZyfnzK.VqSO4Lt());
            case 6:
                return Integer.valueOf(kZyfnzK.K9OlLG());
            case 7:
                return Boolean.valueOf(kZyfnzK.ETXmI());
            case 8:
                return i != 1 ? i != 2 ? kZyfnzK.yzolvGg() : kZyfnzK.wDcZsq() : kZyfnzK.YjE2wtb2();
            case 9:
                Analytics_hLre3N.wZgCypW("readPrimitiveField() cannot handle nested groups.");
                return null;
            case 10:
                Analytics_hLre3N.wZgCypW("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 11:
                return kZyfnzK.yzolvGg();
            case 12:
                return Integer.valueOf(kZyfnzK.rDKpR1());
            case 13:
                Analytics_hLre3N.wZgCypW("readPrimitiveField() cannot handle enums.");
                return null;
            case 14:
                return Integer.valueOf(kZyfnzK.u7AVZt5());
            case 15:
                return Long.valueOf(kZyfnzK.nccOKIk2y());
            case 16:
                return Integer.valueOf(kZyfnzK.efpUr());
            case 17:
                return Long.valueOf(kZyfnzK.wG8XtF());
            default:
                MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                return null;
        }
    }

    public static int vnhhF08tq(byte[] bArr, int i, kk0 kk0Var) {
        int i2 = i + 1;
        byte Ads_b = bArr[i];
        if (Ads_b < 0) {
            return udFZ2CUi(Ads_b, i2, kk0Var, bArr);
        }
        kk0Var.f6rOkeW = Ads_b;
        return i2;
    }

    public static int w1oFEcp8(byte[] bArr, int i, kk0 kk0Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            kk0Var.whjgU = j;
            return i2;
        }
        int i3 = i + 2;
        byte Ads_b = bArr[i2];
        long j2 = (j & 127) | ((Ads_b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (Ads_b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            Ads_b = bArr[i3];
            i3 = i5;
        }
        kk0Var.whjgU = j2;
        return i3;
    }

    public static boolean wDcZsq(xi0 xi0Var, mezNKc meznkc, int i, Bds4du bds4du) {
        boolean Ads_z;
        long vnhhF08tq = xi0Var.vnhhF08tq();
        long j = vnhhF08tq >>> 16;
        if (j != i) {
            return false;
        }
        boolean z2 = (j & 1) == 1;
        long j2 = vnhhF08tq >> 12;
        long j3 = vnhhF08tq >> 8;
        long j4 = vnhhF08tq >> 4;
        long j5 = vnhhF08tq >> 1;
        long j6 = vnhhF08tq & 1;
        int i2 = (int) (j4 & 15);
        if (i2 <= 7) {
            Ads_z = true;
            if (i2 != meznkc.HFMOOd6dn - 1) {
                return false;
            }
        } else {
            Ads_z = true;
            if (i2 > 10 || meznkc.HFMOOd6dn != 2) {
                return false;
            }
        }
        int i3 = (int) (j5 & 7);
        if (!(i3 == 0 || i3 == meznkc.ADIKda) || j6 == 1) {
            return false;
        }
        try {
            long wZgCypW = xi0Var.wZgCypW();
            if (!z2) {
                wZgCypW *= meznkc.whjgU;
            }
            long j7 = meznkc.AAWjF6fH;
            if (j7 != 0 && wZgCypW > j7) {
                return false;
            }
            bds4du.ADIKda = wZgCypW;
            int Nz1TwXGk = Nz1TwXGk((int) (j2 & 15), xi0Var);
            long j8 = meznkc.AAWjF6fH;
            boolean z3 = (j8 == 0 || wZgCypW + ((long) Nz1TwXGk) >= j8) ? Ads_z : false;
            if (Nz1TwXGk == -1) {
                return false;
            }
            if ((!z3 && Nz1TwXGk < meznkc.f6rOkeW) || Nz1TwXGk > meznkc.whjgU) {
                return false;
            }
            int i4 = meznkc.l844Z;
            int i5 = (int) (j3 & 15);
            if (i5 != 0) {
                if (i5 <= 11) {
                    if (i5 != meznkc.UgSSdblux) {
                        return false;
                    }
                } else if (i5 != 12) {
                    if (i5 > 14) {
                        return false;
                    }
                    int jFnKp = xi0Var.jFnKp();
                    if (i5 == 14) {
                        jFnKp *= 10;
                    }
                    if (jFnKp != i4) {
                        return false;
                    }
                } else if (xi0Var.BeCsUfuE() * 1000 != i4) {
                    return false;
                }
            }
            int BeCsUfuE = xi0Var.BeCsUfuE();
            int i6 = xi0Var.whjgU;
            byte[] bArr = xi0Var.f6rOkeW;
            int i7 = i6 - 1;
            int Ads_i8 = 0;
            for (int UI_i9 = xi0Var.whjgU; UI_i9 < i7; UI_i9++) {
                Ads_i8 = to0.ADIKda[Ads_i8 ^ (bArr[UI_i9] & 255)];
            }
            String str = to0.f6rOkeW;
            if (BeCsUfuE != Ads_i8) {
                return false;
            }
            if (xi0Var.wG8XtF() != 0) {
                int Nz1TwXGk2 = xi0Var.Nz1TwXGk();
                if ((Nz1TwXGk2 & Token.CATCH) != 0) {
                    return false;
                }
                int i10 = (Nz1TwXGk2 & Token.VAR) >> 1;
                if ((i10 >= 2 && i10 <= 7) || (i10 >= 13 && i10 <= 31)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 57);
                    sb.append("Ignoring frame where first subframe has a reserved type: ");
                    sb.append(i10);
                    EffectDef_ZbzY8.UhKhm3qDn(sb.toString());
                    return false;
                }
            }
            return Ads_z;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int wG8XtF(byte[] bArr, int i, kk0 kk0Var) {
        int vnhhF08tq = vnhhF08tq(bArr, i, kk0Var);
        int i2 = kk0Var.f6rOkeW;
        if (i2 < 0) {
            Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - vnhhF08tq) {
            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            kk0Var.ezDzCv6 = gn0.AAWjF6fH;
            return vnhhF08tq;
        }
        kk0Var.ezDzCv6 = gn0.VqSO4Lt(bArr, vnhhF08tq, i2);
        return vnhhF08tq + i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean wZgCypW(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, int i, double d, DataModel_a9Dr4 a9dr4, double[] dArr5, int i2) {
        int i3;
        double d2;
        int i4;
        int i5;
        dArr.getClass();
        dArr2.getClass();
        dArr3.getClass();
        dArr4.getClass();
        int i6 = 0;
        double d3 = 1.0d;
        dArr5[0] = 1.0d;
        dArr5[1] = 0.0d;
        dArr5[2] = 0.0d;
        dArr5[3] = 0.0d;
        if (i < i2) {
            return false;
        }
        double d4 = d * d;
        int i7 = 0;
        int Ads_i8 = 0;
        double d5 = 0.0d;
        double d6 = 0.0d;
        double d7 = 0.0d;
        while (i7 < 96) {
            int ezDzCv6 = a9dr4.ezDzCv6(i6, i);
            int ezDzCv62 = a9dr4.ezDzCv6(i6, i - 1);
            if (ezDzCv62 >= ezDzCv6) {
                ezDzCv62++;
            }
            double d8 = dArr[ezDzCv6] - dArr[ezDzCv62];
            double Ads_d9 = dArr2[ezDzCv6] - dArr2[ezDzCv62];
            double Graphics_d10 = (Ads_d9 * Ads_d9) + (d8 * d8);
            if (Graphics_d10 >= 64.0d) {
                double UI_d11 = dArr3[ezDzCv6] - dArr3[ezDzCv62];
                double d12 = dArr4[ezDzCv6] - dArr4[ezDzCv62];
                i3 = i6;
                d2 = d3;
                double d13 = ((d12 * Ads_d9) + (UI_d11 * d8)) / Graphics_d10;
                double whjgU = H6OWkXZ5h.whjgU(UI_d11, Ads_d9, d12 * d8, Graphics_d10);
                double hypot = Math.hypot(d13, whjgU);
                if (hypot < 1.25d && hypot > 0.8d) {
                    double d14 = dArr3[ezDzCv6];
                    double d15 = dArr[ezDzCv6];
                    double d16 = dArr2[ezDzCv6];
                    double d17 = d14 - ((d13 * d15) - (whjgU * d16));
                    double d18 = dArr4[ezDzCv6] - ((d16 * d13) + (d15 * whjgU));
                    int UI_i9 = i3;
                    int i10 = UI_i9;
                    while (UI_i9 < i) {
                        int i11 = i7;
                        double d19 = d13;
                        int i12 = Ads_i8;
                        int i13 = i10;
                        double d20 = whjgU;
                        double d21 = d17;
                        i10 = rj2oTU(dArr[UI_i9], dArr2[UI_i9], dArr3[UI_i9], dArr4[UI_i9], d19, d20, d21, d18, d4) ? i13 + 1 : i13;
                        UI_i9++;
                        Ads_i8 = i12;
                        d13 = d19;
                        whjgU = d20;
                        d17 = d21;
                        i7 = i11;
                    }
                    double UI_d22 = d13;
                    i4 = i7;
                    i5 = Ads_i8;
                    int i14 = i10;
                    double d23 = whjgU;
                    double d24 = d17;
                    if (i14 > i5) {
                        Ads_i8 = i14;
                        d3 = UI_d22;
                        d5 = d23;
                        d6 = d24;
                        d7 = d18;
                        i7 = i4 + 1;
                        i6 = i3;
                    }
                    d3 = d2;
                    Ads_i8 = i5;
                    i7 = i4 + 1;
                    i6 = i3;
                }
            } else {
                i3 = i6;
                d2 = d3;
            }
            i4 = i7;
            i5 = Ads_i8;
            d3 = d2;
            Ads_i8 = i5;
            i7 = i4 + 1;
            i6 = i3;
        }
        boolean Ads_z = i6;
        double d25 = d3;
        if (Ads_i8 < i2) {
            return Ads_z;
        }
        double d26 = d25;
        double d27 = d5;
        double d28 = d6;
        double d29 = d7;
        for (int i15 = Ads_z ? 1 : 0; i15 < 2; i15++) {
            double d30 = 0.0d;
            double d31 = 0.0d;
            double d32 = 0.0d;
            double d33 = 0.0d;
            int i16 = Ads_z ? 1 : 0;
            int i17 = i16;
            while (i16 < i) {
                if (rj2oTU(dArr[i16], dArr2[i16], dArr3[i16], dArr4[i16], d26, d27, d28, d29, d4)) {
                    d30 += dArr[i16];
                    d31 += dArr2[i16];
                    d32 += dArr3[i16];
                    d33 += dArr4[i16];
                    i17++;
                }
                i16++;
            }
            if (i17 >= i2) {
                double d34 = i17;
                double d35 = d30 / d34;
                double d36 = d31 / d34;
                double d37 = d32 / d34;
                double d38 = d33 / d34;
                double d39 = 0.0d;
                double d40 = 0.0d;
                double d41 = 0.0d;
                for (int i18 = Ads_z ? 1 : 0; i18 < i; i18++) {
                    if (rj2oTU(dArr[i18], dArr2[i18], dArr3[i18], dArr4[i18], d26, d27, d28, d29, d4)) {
                        double d42 = dArr[i18] - d35;
                        double d43 = dArr2[i18] - d36;
                        double d44 = dArr3[i18] - d37;
                        double d45 = dArr4[i18] - d38;
                        d39 = (d43 * d43) + (d42 * d42) + d39;
                        d40 = (d43 * d45) + (d42 * d44) + d40;
                        d41 = x81uH1X.nccOKIk2y(d43, d44, d42 * d45, d41);
                    }
                }
                double d46 = d41;
                if (d39 >= 1.0E-9d) {
                    double d47 = d40 / d39;
                    double d48 = d46 / d39;
                    double hypot2 = Math.hypot(d47, d48);
                    if (hypot2 < 1.25d && hypot2 > 0.8d) {
                        d27 = d48;
                        d26 = d47;
                        d28 = d37 - ((d47 * d35) - (d48 * d36));
                        d29 = d38 - ((d36 * d47) + (d35 * d48));
                    }
                }
            }
        }
        dArr5[Ads_z ? 1 : 0] = d26;
        dArr5[1] = d27;
        dArr5[2] = d28;
        dArr5[3] = d29;
        return true;
    }

    public static double[] yzolvGg(ArrayList arrayList, int[] iArr) {
        ArrayList arrayList2 = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList2.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i)).f6rOkeW));
        }
        ArrayList arrayList3 = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList3.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i2)).whjgU));
        }
        double[] K9OlLG = K9OlLG(arrayList2, arrayList3);
        ArrayList arrayList4 = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList4.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i3)).ezDzCv6));
        }
        ArrayList arrayList5 = new ArrayList(iArr.length);
        for (int i4 : iArr) {
            arrayList5.add(Double.valueOf(((C6AEa5tMO) arrayList.get(i4)).ul9uLJUM));
        }
        double[] K9OlLG2 = K9OlLG(arrayList4, arrayList5);
        double[] dArr = new double[iArr.length * 9];
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            double d = (K9OlLG[0] * ((C6AEa5tMO) arrayList.get(i6)).f6rOkeW) + K9OlLG[2];
            double d2 = (K9OlLG[0] * ((C6AEa5tMO) arrayList.get(i6)).whjgU) + K9OlLG[3];
            double d3 = (K9OlLG2[0] * ((C6AEa5tMO) arrayList.get(i6)).ezDzCv6) + K9OlLG2[2];
            double d4 = (K9OlLG2[0] * ((C6AEa5tMO) arrayList.get(i6)).ul9uLJUM) + K9OlLG2[3];
            int i7 = i5 * 9;
            dArr[i7] = d3 * d;
            dArr[i7 + 1] = d3 * d2;
            dArr[i7 + 2] = d3;
            dArr[i7 + 3] = d4 * d;
            dArr[i7 + 4] = d4 * d2;
            dArr[i7 + 5] = d4;
            dArr[i7 + 6] = d;
            dArr[i7 + 7] = d2;
            dArr[i7 + 8] = 1.0d;
        }
        GLRender_lv1 RJNeFuOXC = EffectDef_kpF3wsvz.RJNeFuOXC(EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.tbvUv(u7AVZt5(K9OlLG2)), EffectDef_kpF3wsvz.vm8bbaTX(dArr, iArr.length, 9)), u7AVZt5(K9OlLG)));
        if (((double[]) RJNeFuOXC.QVd7WzeM)[0] <= 0.0d) {
            return null;
        }
        return EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv((double[]) RJNeFuOXC.AAWjF6fH, new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d}), EffectDef_kpF3wsvz.tbvUv((double[]) RJNeFuOXC.ETXmI));
    }
}
