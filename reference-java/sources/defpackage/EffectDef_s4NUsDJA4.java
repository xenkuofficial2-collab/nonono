package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.eureka.keytools.R;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_s4NUsDJA4 {
    public static PKZt48 f6rOkeW;
    public static boolean whjgU;

    public static int A05T2PMh(int i, byte[] bArr, int i2, int i3, kk0 kk0Var) {
        if ((i >>> 3) == 0) {
            Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return efpUr(bArr, i2, kk0Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return u7AVZt5(i2, bArr.length, kk0Var, bArr) + kk0Var.f6rOkeW;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i6;
        VIhQS3(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = rGxYDgGQl(bArr, i2, kk0Var);
            i7 = kk0Var.f6rOkeW;
            if (i7 == i5) {
                break;
            }
            i2 = A05T2PMh(i7, bArr, i2, i3, kk0Var);
        }
        kk0Var.ul9uLJUM--;
        if (i2 <= i3 && i7 == i5) {
            return i2;
        }
        Analytics_BvM6dqV.yzolvGg("Failed to parse the message.");
        return 0;
    }

    public static final XrrhSesa AAWjF6fH(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            XrrhSesa xrrhSesa = tag instanceof XrrhSesa ? (XrrhSesa) tag : null;
            if (xrrhSesa != null) {
                return xrrhSesa;
            }
            Object qLct9R1Ik = Graphics_lc1.qLct9R1Ik(view);
            view = qLct9R1Ik instanceof View ? (View) qLct9R1Ik : null;
        }
        return null;
    }

    public static int ABtCvv(int i, byte[] bArr, int i2, int i3, no1 no1Var, kk0 kk0Var) {
        if ((i >>> 3) == 0) {
            Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int efpUr = efpUr(bArr, i2, kk0Var);
            no1Var.ul9uLJUM(i, Long.valueOf(kk0Var.whjgU));
            return efpUr;
        }
        if (i4 == 1) {
            no1Var.ul9uLJUM(i, Long.valueOf(lfEweIeJ(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int u7AVZt5 = u7AVZt5(i2, bArr.length, kk0Var, bArr);
            int i5 = kk0Var.f6rOkeW;
            if (i5 == 0) {
                no1Var.ul9uLJUM(i, pm1.AAWjF6fH);
            } else {
                no1Var.ul9uLJUM(i, pm1.efpUr(bArr, u7AVZt5, i5));
            }
            return u7AVZt5 + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                no1Var.ul9uLJUM(i, Integer.valueOf(YjE2wtb2(i2, bArr)));
                return i2 + 4;
            }
            Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        no1 f6rOkeW2 = no1.f6rOkeW();
        int i7 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i7;
        VIhQS3(i7);
        int Ads_i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int rGxYDgGQl = rGxYDgGQl(bArr, i2, kk0Var);
            int UI_i9 = kk0Var.f6rOkeW;
            if (UI_i9 == i6) {
                Ads_i8 = UI_i9;
                i2 = rGxYDgGQl;
                break;
            }
            i2 = ABtCvv(UI_i9, bArr, rGxYDgGQl, i3, f6rOkeW2, kk0Var);
            Ads_i8 = UI_i9;
        }
        kk0Var.ul9uLJUM--;
        if (i2 > i3 || Ads_i8 != i6) {
            Analytics_BvM6dqV.yzolvGg("Failed to parse the message.");
            return 0;
        }
        no1Var.ul9uLJUM(i, f6rOkeW2);
        return i2;
    }

    public static List ADIKda(wrznDVW wrzndvw, long j) {
        wrzndvw.getClass();
        lHeGSFXII K9OlLG = K9OlLG(wrzndvw);
        if (K9OlLG != null) {
            long j2 = wrzndvw.pCMOplmOO;
            long ezDzCv6 = wrzndvw.ezDzCv6(j);
            long j3 = 1 + j2;
            long j4 = ezDzCv6 < j3 ? j3 : ezDzCv6;
            long j5 = K9OlLG.whjgU;
            if (j5 < 0) {
                j5 = 0;
            }
            long j6 = (j4 - j2) + j5;
            long j7 = K9OlLG.f6rOkeW;
            if (j7 > 0 && j6 > j7) {
                j6 = j7;
            }
            return oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, j2, j5, null, null, null, 0, null, null, null, null, 2041), new AXn6vn2N(null, j4, j6, null, null, null, 0, null, null, null, null, 2041));
        }
        R7ZJN v1apS = Timeline_an1.v1apS(wrzndvw);
        if (v1apS == null) {
            return iSrlW8ZYG.ADIKda;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        bR5hKZl9.getClass();
        HsZSY hsZSY = ((uPkbNEF) bR5hKZl9).f6rOkeW.qLct9R1Ik;
        long j8 = wrzndvw.pCMOplmOO;
        long ezDzCv62 = wrzndvw.ezDzCv6(j);
        long j9 = 1 + j8;
        long j10 = ezDzCv62 < j9 ? j9 : ezDzCv62;
        float DeqBrqJkz = Timeline_an1.DeqBrqJkz(hsZSY, j8, j8);
        float f = v1apS.ezDzCv6 * 1000.0f;
        boolean Ads_z = hsZSY.ezDzCv6;
        if (!Ads_z && DeqBrqJkz >= f) {
            return oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, j8, f, null, null, null, 0, null, null, null, null, 2041), new AXn6vn2N(null, j10, f, null, null, null, 0, null, null, null, null, 2041));
        }
        long j11 = j10;
        if (!Ads_z && Timeline_an1.DeqBrqJkz(hsZSY, j8, j11) > f) {
            long j12 = j8 + ((long) ((f - DeqBrqJkz) / hsZSY.whjgU));
            if (j9 <= j12 && j12 < j11) {
                return oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, j8, DeqBrqJkz, null, null, null, 0, null, null, null, null, 2041), new AXn6vn2N(null, j12, f, null, null, null, 0, null, null, null, null, 2041));
            }
        }
        return oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, j8, DeqBrqJkz, null, null, null, 0, null, null, null, null, 2041), new AXn6vn2N(null, j11, Timeline_an1.DeqBrqJkz(hsZSY, j8, j11), null, null, null, 0, null, null, null, null, 2041));
    }

    public static String BeCsUfuE(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int DeqBrqJkz(int i, byte[] bArr) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    public static final boolean ETXmI(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
        return (wqvhZ9 != null ? wqvhZ9.l844Z : null) != null;
    }

    public static int EdgpIq(ho1 ho1Var, int i, byte[] bArr, int i2, int i3, ln1 ln1Var, kk0 kk0Var) {
        en1 f6rOkeW2 = ho1Var.f6rOkeW();
        ho1 ho1Var2 = ho1Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        kk0 kk0Var2 = kk0Var;
        int vnhhF08tq = vnhhF08tq(f6rOkeW2, ho1Var2, bArr2, i2, i4, kk0Var2);
        ho1Var2.ezDzCv6(f6rOkeW2);
        kk0Var2.ezDzCv6 = f6rOkeW2;
        ln1Var.add(f6rOkeW2);
        while (vnhhF08tq < i4) {
            kk0 kk0Var3 = kk0Var2;
            int i5 = i4;
            int rGxYDgGQl = rGxYDgGQl(bArr2, vnhhF08tq, kk0Var3);
            if (i != kk0Var3.f6rOkeW) {
                break;
            }
            byte[] bArr3 = bArr2;
            ho1 ho1Var3 = ho1Var2;
            en1 f6rOkeW3 = ho1Var3.f6rOkeW();
            vnhhF08tq = vnhhF08tq(f6rOkeW3, ho1Var3, bArr3, rGxYDgGQl, i5, kk0Var3);
            ho1Var2 = ho1Var3;
            bArr2 = bArr3;
            i4 = i5;
            kk0Var2 = kk0Var3;
            ho1Var2.ezDzCv6(f6rOkeW3);
            kk0Var2.ezDzCv6 = f6rOkeW3;
            ln1Var.add(f6rOkeW3);
        }
        return vnhhF08tq;
    }

    public static final long HFMOOd6dn(float f, float f2, double d, float f3, float f4, float f5, double d2) {
        double d3 = d2 + d;
        float cos = (float) ((Math.cos(d3) * f2 * f5) + f);
        double sin = Math.sin(d3) * f4 * f5;
        return (Float.floatToRawIntBits((float) (sin + f3)) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32);
    }

    public static int HyZdy(byte[] bArr, int i, int i2) {
        int DeqBrqJkz = DeqBrqJkz(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return DeqBrqJkz;
        }
        while (true) {
            int length = bArr.length;
            if (DeqBrqJkz >= length - 1) {
                return length;
            }
            int i3 = DeqBrqJkz + 1;
            if ((DeqBrqJkz - i) % 2 == 0 && bArr[i3] == 0) {
                return DeqBrqJkz;
            }
            DeqBrqJkz = DeqBrqJkz(i3, bArr);
        }
    }

    public static int IexGxNR(byte[] bArr, int i, kk0 kk0Var) {
        int u7AVZt5 = u7AVZt5(i, bArr.length, kk0Var, bArr);
        int i2 = kk0Var.f6rOkeW;
        if (i2 == 0) {
            kk0Var.ezDzCv6 = pm1.AAWjF6fH;
            return u7AVZt5;
        }
        kk0Var.ezDzCv6 = pm1.efpUr(bArr, u7AVZt5, i2);
        return u7AVZt5 + i2;
    }

    public static l51 JDp16(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return h41.VqSO4Lt("");
        }
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int HyZdy = HyZdy(bArr, i2, i);
        int i3 = 0;
        while (i2 < HyZdy) {
            String str = new String(bArr, i2, HyZdy - i2, Nz1TwXGk(i));
            int length = objArr.length;
            int i4 = i3 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i4);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i3] = str;
            i2 = nxY6Wnl(i) + HyZdy;
            HyZdy = HyZdy(bArr, i2, i);
            i3 = i4;
        }
        l51 LjzdkTaiR = h41.LjzdkTaiR(i3, objArr);
        return LjzdkTaiR.isEmpty() ? h41.VqSO4Lt("") : LjzdkTaiR;
    }

    public static lHeGSFXII K9OlLG(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof FLGIkr) {
            FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
            return new lHeGSFXII(fLGIkr.l844Z, fLGIkr.UgSSdblux);
        }
        if (!(bR5hKZl9 instanceof hXQHzPE1)) {
            return null;
        }
        hXQHzPE1 hxqhzpe1 = (hXQHzPE1) bR5hKZl9;
        return new lHeGSFXII(hxqhzpe1.ezDzCv6, hxqhzpe1.l844Z);
    }

    public static String LjzdkTaiR(String str, Object... objArr) {
        int length;
        int indexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (indexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, indexOf);
            sb.append(wDcZsq(objArr[i]));
            i2 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(wDcZsq(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static float LyrUgTu(List list) {
        if (list.size() < 2) {
            return 1.0f;
        }
        float f = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(list)).AAWjF6fH - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list)).AAWjF6fH;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return 1.0f;
        }
        float f2 = (((AXn6vn2N) BVWVeKmIb.Kw4VCW3(list)).QVd7WzeM - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list)).QVd7WzeM) / f;
        if (Math.abs(f2) <= Float.MAX_VALUE) {
            return f2;
        }
        return 1.0f;
    }

    public static int NypfFTf(int i, byte[] bArr, int i2, int i3, ln1 ln1Var, kk0 kk0Var) {
        fn1 fn1Var = (fn1) ln1Var;
        int rGxYDgGQl = rGxYDgGQl(bArr, i2, kk0Var);
        fn1Var.ETXmI(kk0Var.f6rOkeW);
        while (rGxYDgGQl < i3) {
            int rGxYDgGQl2 = rGxYDgGQl(bArr, rGxYDgGQl, kk0Var);
            if (i != kk0Var.f6rOkeW) {
                break;
            }
            rGxYDgGQl = rGxYDgGQl(bArr, rGxYDgGQl2, kk0Var);
            fn1Var.ETXmI(kk0Var.f6rOkeW);
        }
        return rGxYDgGQl;
    }

    public static Charset Nz1TwXGk(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static int O6GpiiET(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (k61.f6rOkeW[roundingMode.ordinal()]) {
            case 1:
                EffectDef_b7.IexGxNR(false);
                return i3;
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int abs = Math.abs(i4);
                int abs2 = abs - (Math.abs(i2) - abs);
                if (abs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (abs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }

    public static final PKZt48 QVd7WzeM() {
        PKZt48 pKZt48 = f6rOkeW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Route", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 15.18f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        ol8hshfc.ETXmI(-4.0f, 1.79f, -4.0f, 4.0f);
        ol8hshfc.LyrUgTu(10.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        ol8hshfc.ETXmI(-2.0f, -0.9f, -2.0f, -2.0f);
        ol8hshfc.yzolvGg(8.82f);
        ol8hshfc.ul9uLJUM(8.16f, 8.4f, 9.0f, 7.3f, 9.0f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        ol8hshfc.QVd7WzeM(3.0f, 4.34f, 3.0f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        ol8hshfc.yzolvGg(17.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        ol8hshfc.ETXmI(4.0f, -1.79f, 4.0f, -4.0f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        ol8hshfc.ETXmI(2.0f, 0.9f, 2.0f, 2.0f);
        ol8hshfc.LyrUgTu(8.18f);
        ol8hshfc.l844Z(-1.16f, 0.41f, -2.0f, 1.51f, -2.0f, 2.82f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        ol8hshfc.ETXmI(3.0f, -1.34f, 3.0f, -3.0f);
        ol8hshfc.ul9uLJUM(21.0f, 16.7f, 20.16f, 15.6f, 19.0f, 15.18f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        f6rOkeW = whjgU2;
        return whjgU2;
    }

    public static final float UgSSdblux(LinkedHashMap linkedHashMap, dqe5KkZ dqe5kkz, TjRrM3 tjRrM3) {
        kMVczY kmvczy = (kMVczY) linkedHashMap.get(tjRrM3);
        if (kmvczy != null) {
            return PoseTrack_qaKvrPKX.O6GpiiET(dqe5kkz, kmvczy);
        }
        switch (vt950b.whjgU[tjRrM3.ordinal()]) {
            case 1:
                break;
            case 2:
            case 8:
                break;
            case 3:
            case 6:
            case 12:
            case 13:
            case 14:
                break;
            case 4:
                break;
            case 5:
                break;
            case 7:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            default:
                Analytics_hLre3N.ADIKda();
                break;
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static int UhKhm3qDn(byte[] bArr, int i, ln1 ln1Var, kk0 kk0Var) {
        fn1 fn1Var = (fn1) ln1Var;
        int u7AVZt5 = u7AVZt5(i, bArr.length, kk0Var, bArr);
        int i2 = kk0Var.f6rOkeW + u7AVZt5;
        while (u7AVZt5 < i2) {
            u7AVZt5 = rGxYDgGQl(bArr, u7AVZt5, kk0Var);
            fn1Var.ETXmI(kk0Var.f6rOkeW);
        }
        if (u7AVZt5 == i2) {
            return u7AVZt5;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static void VIhQS3(int i) {
        if (i < 100) {
            return;
        }
        Analytics_BvM6dqV.yzolvGg("Protocol message had too many levels Ads_of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static List VqSO4Lt(List list, long j, long j2, long j3) {
        Object obj;
        Object obj2;
        if (list.size() < 2 || j2 <= j) {
            return list;
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) BVWVeKmIb.K54fJgGL(list);
        AXn6vn2N aXn6vn2N2 = (AXn6vn2N) BVWVeKmIb.Kw4VCW3(list);
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((AXn6vn2N) obj2).AAWjF6fH == j) {
                break;
            }
        }
        AXn6vn2N aXn6vn2N3 = (AXn6vn2N) obj2;
        AXn6vn2N aXn6vn2N4 = aXn6vn2N3 == null ? new AXn6vn2N(null, j, qLct9R1Ik(aXn6vn2N, list, aXn6vn2N2, j3, j), null, null, null, 0, null, null, null, null, 2041) : aXn6vn2N3;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((AXn6vn2N) next).AAWjF6fH == j2) {
                obj = next;
                break;
            }
        }
        AXn6vn2N aXn6vn2N5 = (AXn6vn2N) obj;
        if (aXn6vn2N5 == null) {
            aXn6vn2N5 = new AXn6vn2N(null, j2, qLct9R1Ik(aXn6vn2N, list, aXn6vn2N2, j3, j2), null, null, null, 0, null, null, null, null, 2041);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            long j4 = ((AXn6vn2N) obj3).AAWjF6fH;
            if (j4 > j && j4 < j2) {
                arrayList.add(obj3);
            }
        }
        return BVWVeKmIb.Iae6nVod2(BVWVeKmIb.UwABhz(arrayList, Timeline_xc1.LjzdkTaiR(aXn6vn2N4)), aXn6vn2N5);
    }

    public static int YjE2wtb2(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int efpUr(byte[] bArr, int i, kk0 kk0Var) {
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

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f6, code lost:
    
        if (r3.equals("repeater_stagger") != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x01b0, code lost:
    
        if (r9 > 1024) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02e1, code lost:
    
        if (r3.equals("repeater_morph") == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02f8, code lost:
    
        r4 = "order";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c7  */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v46, types: [f91] */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(List list, int i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        Long valueOf;
        Object obj;
        clnTCv2M clntcv2m;
        String str;
        ?? r4;
        HyAptSK hyAptSK;
        HyAptSK hyAptSK2;
        uPO8W l844Z;
        f91 f91Var;
        ?? MediaCodec_r42;
        int AAWjF6fH;
        Float f;
        a9wpCYS.tGbU5au(142742780);
        int i4 = (i2 & 6) == 0 ? (a9wpCYS.ADIKda(list) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.l844Z(i) ? 32 : 16;
        }
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Set set = OxPs1.f6rOkeW;
            list.getClass();
            HyAptSK hyAptSK3 = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
            if (EffectDef_kpF3wsvz.efpUr(hyAptSK3 != null ? hyAptSK3.whjgU : null, "repeater")) {
                ArrayList ezDzCv6 = OxPs1.ezDzCv6(list);
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
                ArrayList arrayList = new ArrayList();
                Iterator it = udFZ2CUi.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (!vga4y9fVar.QVd7WzeM) {
                        break;
                    }
                    Object next = vga4y9fVar.next();
                    int intValue = ((Number) next).intValue();
                    HyAptSK hyAptSK4 = (HyAptSK) list.get(intValue);
                    List list2 = EffectDef_X5eGk7w.f6rOkeW;
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK4.whjgU);
                    if (hyAptSK4.ezDzCv6 && ezDzCv6.get(intValue) != IVy471p.QVd7WzeM && whjgU2 != null && whjgU2.ul9uLJUM() && whjgU2.qLct9R1Ik != rNQUL1DZ.CONTROL) {
                        arrayList.add(next);
                    }
                }
                int indexOf = arrayList.indexOf(Integer.valueOf(i));
                if (indexOf >= 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                        if (!JmgJQgjg.HFMOOd6dn(((HyAptSK) list.get(((Number) arrayList.get(i5 - 1)).intValue())).whjgU)) {
                            break;
                        } else {
                            i5--;
                        }
                    }
                    while (true) {
                        int i6 = indexOf + 1;
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        JmgJQgjg jmgJQgjg2 = JmgJQgjg.f6rOkeW;
                        if (!JmgJQgjg.HFMOOd6dn(((HyAptSK) list.get(((Number) arrayList.get(i6)).intValue())).whjgU)) {
                            break;
                        } else {
                            indexOf = i6;
                        }
                    }
                    long j = 1;
                    if (i5 <= indexOf) {
                        while (true) {
                            HyAptSK hyAptSK5 = (HyAptSK) list.get(((Number) arrayList.get(i5)).intValue());
                            JmgJQgjg jmgJQgjg3 = JmgJQgjg.f6rOkeW;
                            if (JmgJQgjg.pCMOplmOO(hyAptSK5.whjgU)) {
                                Integer nccOKIk2y = BitmapEffectRenderer_Merged.nccOKIk2y(hyAptSK5.ul9uLJUM);
                                if (nccOKIk2y == null) {
                                    break;
                                }
                                int intValue2 = nccOKIk2y.intValue();
                                if (intValue2 < 0) {
                                    intValue2 = 0;
                                }
                                j *= intValue2;
                                if (j > 1000000000) {
                                    j = 1000000000;
                                }
                            }
                            if (i5 == indexOf) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    valueOf = Long.valueOf(j);
                }
            }
            valueOf = null;
            if (valueOf == null) {
                a9wpCYS.rinpGNjq6(-1356609759);
                a9wpCYS.VqSO4Lt(false);
                clntcv2m = clntcv2m2;
                obj = "repeater";
                str = null;
            } else {
                a9wpCYS.rinpGNjq6(-1356609758);
                obj = "repeater";
                clntcv2m = clntcv2m2;
                str = null;
                f6rOkeW(clntcv2m2.mkerS(valueOf.longValue()), EffectDef_bapWYK.LyrUgTu(), XcKdE5p6S.JDp16, null, null, a9wpCYS, 384, 24);
                a9wpCYS.VqSO4Lt(false);
            }
            Set set2 = OxPs1.f6rOkeW;
            HyAptSK hyAptSK6 = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
            if (hyAptSK6 != null) {
                Map map = hyAptSK6.ul9uLJUM;
                if (EffectDef_kpF3wsvz.efpUr(hyAptSK6.whjgU, obj)) {
                    Float f2 = (Float) map.get("timeOffset");
                    if ((f2 != null ? f2.floatValue() : 0.0f) != TimelineKeyframeEngine.ezDzCv6) {
                        Integer nccOKIk2y2 = BitmapEffectRenderer_Merged.nccOKIk2y(map);
                        r4 = Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(nccOKIk2y2 != null ? nccOKIk2y2.intValue() : 32, 1, 32));
                        if (r4 != 0) {
                            a9wpCYS.rinpGNjq6(-1356319413);
                        } else {
                            a9wpCYS.rinpGNjq6(-1356319412);
                            f6rOkeW(clntcv2m.C43Scbnp(r4.intValue()), AudioDecodeAAC_Merged.wDcZsq(), XcKdE5p6S.rDKpR1, null, null, a9wpCYS, 384, 24);
                        }
                        a9wpCYS.VqSO4Lt(false);
                        hyAptSK = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
                        if (EffectDef_kpF3wsvz.efpUr(hyAptSK == null ? hyAptSK.whjgU : str, "repeater_morph") && (AAWjF6fH = EffectShapeDefinitions.AAWjF6fH(list, i)) >= 0) {
                            f = (Float) ((HyAptSK) list.get(AAWjF6fH)).ul9uLJUM.get("layout");
                            if (ModelVideoImportPipeline.JYycKj(f == null ? f.floatValue() : 2.0f) == 7) {
                                a9wpCYS.rinpGNjq6(-1356129630);
                                f6rOkeW(clntcv2m.fKff1QJAo(), EffectDef_bapWYK.LyrUgTu(), XcKdE5p6S.JDp16, null, null, a9wpCYS, 384, 24);
                                a9wpCYS.VqSO4Lt(false);
                                hyAptSK2 = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
                                if (hyAptSK2 != null) {
                                    String str2 = hyAptSK2.whjgU;
                                    int hashCode2 = str2.hashCode();
                                    if (hashCode2 != -1239880202) {
                                        if (hashCode2 != -1151398932) {
                                            if (hashCode2 == -1142157935) {
                                            }
                                        } else if (str2.equals("repeater_color")) {
                                            String str3 = "source";
                                            ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(str2);
                                            if (whjgU3 != null && (l844Z = whjgU3.l844Z(str3)) != null && EffectDef_dw.YjE2wtb2(whjgU3, hyAptSK2, l844Z, 0)) {
                                                Float f3 = (Float) hyAptSK2.ul9uLJUM.get(str3);
                                                if (ModelVideoImportPipeline.JYycKj(f3 != null ? f3.floatValue() : l844Z.ezDzCv6) == 5) {
                                                    ArrayList wZgCypW = EffectShapeDefinitions.wZgCypW(list);
                                                    if (wZgCypW.get(i) == IVy471p.AAWjF6fH) {
                                                        for (int i7 = i - 1; -1 < i7 && wZgCypW.get(i7) != IVy471p.ADIKda; i7--) {
                                                            HyAptSK hyAptSK7 = (HyAptSK) list.get(i7);
                                                            if (EffectDef_kpF3wsvz.efpUr(hyAptSK7.whjgU, "repeater_proximity") && hyAptSK7.ezDzCv6) {
                                                                Float f4 = (Float) hyAptSK7.ul9uLJUM.get("combine");
                                                                if (ModelVideoImportPipeline.JYycKj(f4 != null ? f4.floatValue() : 0.0f) != 1) {
                                                                    f91Var = new f91(hyAptSK7.ul9uLJUM(), 4);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        f91Var = new f91(str, 4);
                                                        MediaCodec_r42 = f91Var;
                                                        if (MediaCodec_r42 != 0) {
                                                            a9wpCYS.rinpGNjq6(-1355963502);
                                                        } else {
                                                            a9wpCYS.rinpGNjq6(-1355963501);
                                                            String str4 = MediaCodec_r42.AAWjF6fH;
                                                            f6rOkeW(str4 != null ? clntcv2m.bJs3AND(str4) : clntcv2m.rHZZw(), AudioDecodeAAC_Merged.wDcZsq(), str4 != null ? XcKdE5p6S.rDKpR1 : XcKdE5p6S.udFZ2CUi, null, null, a9wpCYS, 0, 24);
                                                        }
                                                        a9wpCYS.VqSO4Lt(false);
                                                        i3 = 1;
                                                        a9wpCYS.VqSO4Lt(true);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                MediaCodec_r42 = str;
                                if (MediaCodec_r42 != 0) {
                                }
                                a9wpCYS.VqSO4Lt(false);
                                i3 = 1;
                                a9wpCYS.VqSO4Lt(true);
                            }
                        }
                        a9wpCYS.rinpGNjq6(-1359887760);
                        a9wpCYS.VqSO4Lt(false);
                        hyAptSK2 = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
                        if (hyAptSK2 != null) {
                        }
                        MediaCodec_r42 = str;
                        if (MediaCodec_r42 != 0) {
                        }
                        a9wpCYS.VqSO4Lt(false);
                        i3 = 1;
                        a9wpCYS.VqSO4Lt(true);
                    }
                }
            }
            r4 = str;
            if (r4 != 0) {
            }
            a9wpCYS.VqSO4Lt(false);
            hyAptSK = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
            if (EffectDef_kpF3wsvz.efpUr(hyAptSK == null ? hyAptSK.whjgU : str, "repeater_morph")) {
                f = (Float) ((HyAptSK) list.get(AAWjF6fH)).ul9uLJUM.get("layout");
                if (ModelVideoImportPipeline.JYycKj(f == null ? f.floatValue() : 2.0f) == 7) {
                }
            }
            a9wpCYS.rinpGNjq6(-1359887760);
            a9wpCYS.VqSO4Lt(false);
            hyAptSK2 = (HyAptSK) BVWVeKmIb.rhcemTaC(list, i);
            if (hyAptSK2 != null) {
            }
            MediaCodec_r42 = str;
            if (MediaCodec_r42 != 0) {
            }
            a9wpCYS.VqSO4Lt(false);
            i3 = 1;
            a9wpCYS.VqSO4Lt(true);
        } else {
            i3 = 1;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new sdFJI8(list, i, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(String str, PKZt48 pKZt48, long j, String str2, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        String str3;
        int i4;
        OeH2scV0n oeH2scV0n2;
        int i5;
        String str4;
        OeH2scV0n oeH2scV0n3;
        d1j8kzvbl v1apS;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1385186354);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS2.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str3 = str2;
            i3 |= a9wpCYS2.HFMOOd6dn(str3) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                oeH2scV0n2 = oeH2scV0n;
                i3 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 16384 : 8192;
                i5 = i3;
                byte Ads_b = 0;
                if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
                    String str5 = i6 != 0 ? null : str3;
                    OeH2scV0n oeH2scV0n4 = i4 != 0 ? null : oeH2scV0n2;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(8.0f));
                    long j2 = XcKdE5p6S.yzolvGg;
                    tkGRjv tkgrjv = EffectDef_vg0.l844Z;
                    xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j2, tkgrjv), 10.0f, 8.0f);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi4);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
                    Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                    pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                        b4nhmkOZi = b4nhmkOZi4;
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi);
                    } else {
                        b4nhmkOZi = b4nhmkOZi4;
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = b4nhmkOZi;
                    PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j, a9wpCYS2, ((i5 << 3) & 7168) | ((i5 >> 3) & 14) | 432, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                    PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i5 & 14) | 24960, 0, 262122);
                    boolean z2 = true;
                    a9wpCYS.VqSO4Lt(true);
                    if (str5 == null || oeH2scV0n4 == null) {
                        a9wpCYS2 = a9wpCYS;
                        str4 = str5;
                        Ads_z = false;
                        a9wpCYS2.rinpGNjq6(-554520374);
                    } else {
                        a9wpCYS.rinpGNjq6(-549336337);
                        xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ag92vGOx1, kw71SC.whjgU(7.0f)), XcKdE5p6S.LjzdkTaiR, tkgrjv), false, null, null, oeH2scV0n4, 15), 12.0f, 7.0f);
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
                        int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg3);
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH3);
                        PKZt48 QVd7WzeM = EffectDef_bapWYK.QVd7WzeM();
                        long j3 = XcKdE5p6S.nccOKIk2y;
                        PoseTrack_kDhNd.f6rOkeW(QVd7WzeM, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j3, a9wpCYS, 3504, 0);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
                        str4 = str5;
                        PoseTrack_SOH0xex.whjgU(str4, null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i5 >> 9) & 14) | 1597824, 0, 262058);
                        a9wpCYS2 = a9wpCYS;
                        z2 = true;
                        a9wpCYS2.VqSO4Lt(true);
                        Ads_z = false;
                    }
                    a9wpCYS2.VqSO4Lt(Ads_z);
                    a9wpCYS2.VqSO4Lt(z2);
                    oeH2scV0n3 = oeH2scV0n4;
                } else {
                    a9wpCYS2.VIhQS3();
                    str4 = str3;
                    oeH2scV0n3 = oeH2scV0n2;
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new qLOFQg(str, pKZt48, j, str4, oeH2scV0n3, i, i2);
                    return;
                }
                return;
            }
            oeH2scV0n2 = oeH2scV0n;
            i5 = i3;
            byte b2 = 0;
            if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS != null) {
            }
        }
        str3 = str2;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        oeH2scV0n2 = oeH2scV0n;
        i5 = i3;
        byte EffectDef_b22 = 0;
        if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
        }
    }

    public static int j8bBm6Bc(mn0 mn0Var) {
        int DeqBrqJkz = EffectDef_swMCD5Wa.DeqBrqJkz(mn0Var) - 1;
        return (DeqBrqJkz == 0 || DeqBrqJkz == 1) ? 7 : 23;
    }

    public static void jFnKp(h2YQEP h2yqep, kp0 kp0Var, hp0 hp0Var, boolean Ads_z) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            v71 rj2oTU = v71.rj2oTU(h2yqep);
            JFQRMx jFQRMx = new JFQRMx(kp0Var, hp0Var, Ads_z);
            rj2oTU.l844Z(new Ads_z71(rj2oTU, 0, jFQRMx), kq.pCMOplmOO);
        }
    }

    public static void kYyJL6z(h2YQEP h2yqep, hp0 hp0Var) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            v71 rj2oTU = v71.rj2oTU(h2yqep);
            MediaCodec_q20 q20Var = new MediaCodec_q20(8, hp0Var);
            rj2oTU.l844Z(new Ads_z71(rj2oTU, 0, q20Var), kq.pCMOplmOO);
        }
    }

    public static final long l844Z(float f, int i, float f2, float f3, int i2, int i3, float f4) {
        float sin = f3 * ((float) Math.sin(((i2 * 6.283185307179586d) * i3) / i));
        return (Float.floatToRawIntBits((f * i3) / i) << 32) | (Float.floatToRawIntBits(sin + f2 + f4) & 4294967295L);
    }

    public static long lfEweIeJ(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r4 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean nccOKIk2y(xi0 xi0Var, int i, int i2, boolean Ads_z) {
        boolean z2;
        int nxY6Wnl;
        long nxY6Wnl2;
        int i3;
        int i4;
        int i5 = xi0Var.whjgU;
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i6 = 1;
                int i7 = 1;
                if (xi0Var.wG8XtF() < i2) {
                    break;
                }
                if (i >= 3) {
                    nxY6Wnl = xi0Var.whjgU();
                    nxY6Wnl2 = xi0Var.vnhhF08tq();
                    i3 = xi0Var.jFnKp();
                } else {
                    nxY6Wnl = xi0Var.nxY6Wnl();
                    nxY6Wnl2 = xi0Var.nxY6Wnl();
                    i3 = 0;
                }
                if (nxY6Wnl != 0 || nxY6Wnl2 != 0 || i3 != 0) {
                    if (i == 4 && !Ads_z) {
                        if ((8421504 & nxY6Wnl2) != 0) {
                            break;
                        }
                        nxY6Wnl2 = ((nxY6Wnl2 >> 24) << 21) | (((nxY6Wnl2 >> 16) & 255) << 14) | (nxY6Wnl2 & 255) | (((nxY6Wnl2 >> 8) & 255) << 7);
                    }
                    if (i == 4) {
                        if ((i3 & 64) == 0) {
                            i6 = 0;
                        }
                        int Ads_i8 = i6;
                        i7 = i3 & 1;
                        i4 = Ads_i8;
                    } else if (i == 3) {
                        i4 = (i3 & 32) != 0 ? 1 : 0;
                        if ((i3 & Token.CATCH) == 0) {
                            i7 = 0;
                        }
                    } else {
                        i4 = 0;
                        i7 = 0;
                    }
                    if (i7 != 0) {
                        i4 += 4;
                    }
                    if (nxY6Wnl2 >= i4 && xi0Var.wG8XtF() >= nxY6Wnl2) {
                        xi0Var.lfEweIeJ((int) nxY6Wnl2);
                    }
                }
            } finally {
                xi0Var.JDp16(i5);
            }
        }
        return z2;
    }

    public static int nxY6Wnl(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static final int pCMOplmOO(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final float qLct9R1Ik(AXn6vn2N aXn6vn2N, List list, AXn6vn2N aXn6vn2N2, long j, long j2) {
        float lfEweIeJ;
        long j3 = aXn6vn2N.AAWjF6fH;
        long j4 = aXn6vn2N.AAWjF6fH;
        float f = aXn6vn2N.QVd7WzeM;
        if (j2 <= j3) {
            AXn6vn2N aXn6vn2N3 = (AXn6vn2N) list.get(1);
            float f2 = aXn6vn2N3.AAWjF6fH - j4;
            lfEweIeJ = ((f2 > TimelineKeyframeEngine.ezDzCv6 ? (aXn6vn2N3.QVd7WzeM - f) / f2 : LyrUgTu(list)) * (j2 - j4)) + f;
        } else {
            long j5 = aXn6vn2N2.AAWjF6fH;
            long j6 = aXn6vn2N2.AAWjF6fH;
            float f3 = aXn6vn2N2.QVd7WzeM;
            if (j2 >= j5) {
                AXn6vn2N aXn6vn2N4 = (AXn6vn2N) list.get(list.size() - 2);
                float f4 = j6 - aXn6vn2N4.AAWjF6fH;
                lfEweIeJ = ((f4 > TimelineKeyframeEngine.ezDzCv6 ? (f3 - aXn6vn2N4.QVd7WzeM) / f4 : LyrUgTu(list)) * (j2 - j6)) + f3;
            } else {
                lfEweIeJ = DepthMeshTextureRenderer.lfEweIeJ(list, j2, f);
            }
        }
        return EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ, TimelineKeyframeEngine.ezDzCv6, j > 0 ? j : Float.MAX_VALUE);
    }

    public static int rDKpR1(int i, xi0 xi0Var) {
        byte[] bArr = xi0Var.f6rOkeW;
        int i2 = xi0Var.whjgU;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    public static int rGxYDgGQl(byte[] bArr, int i, kk0 kk0Var) {
        int i2 = i + 1;
        byte Ads_b = bArr[i];
        if (Ads_b < 0) {
            return v1apS(Ads_b, i2, kk0Var, bArr);
        }
        kk0Var.f6rOkeW = Ads_b;
        return i2;
    }

    public static final Object rj2oTU(ZoQjxgQI zoQjxgQI) {
        Object obj;
        URTwCe9Pt context = zoQjxgQI.getContext();
        EffectDef_gFtJR2g0.DeqBrqJkz(context);
        Skjdi HyZdy = EffectDef_ahYTF0COw.HyZdy(zoQjxgQI);
        LpWftIoY lpWftIoY = HyZdy instanceof LpWftIoY ? (LpWftIoY) HyZdy : null;
        Object obj2 = cHVQD.ADIKda;
        Object obj3 = RHta768t.f6rOkeW;
        if (lpWftIoY == null) {
            obj = obj3;
        } else {
            FNuV1kd fNuV1kd = lpWftIoY.ETXmI;
            if (fNuV1kd.nccOKIk2y(context)) {
                lpWftIoY.LyrUgTu = obj3;
                lpWftIoY.QVd7WzeM = 1;
                fNuV1kd.u7AVZt5(context, lpWftIoY);
            } else {
                URTwCe9Pt rGxYDgGQl = context.rGxYDgGQl(new z0dmc8(z0dmc8.AAWjF6fH));
                lpWftIoY.LyrUgTu = obj3;
                lpWftIoY.QVd7WzeM = 1;
                fNuV1kd.u7AVZt5(rGxYDgGQl, lpWftIoY);
            }
            obj = obj2;
        }
        return obj == obj2 ? obj : obj3;
    }

    public static int u7AVZt5(int i, int i2, kk0 kk0Var, byte[] bArr) {
        int rGxYDgGQl = rGxYDgGQl(bArr, i, kk0Var);
        int i3 = kk0Var.f6rOkeW;
        if (i3 < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 <= i2 - rGxYDgGQl) {
            return rGxYDgGQl;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int udFZ2CUi(Object obj, ho1 ho1Var, byte[] bArr, int i, int i2, int i3, kk0 kk0Var) {
        int i4 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i4;
        VIhQS3(i4);
        int kYyJL6z = ((yn1) ho1Var).kYyJL6z(obj, bArr, i, i2, i3, kk0Var);
        kk0Var.ul9uLJUM--;
        kk0Var.ezDzCv6 = obj;
        return kYyJL6z;
    }

    public static OEaAD ul9uLJUM(dqe5KkZ dqe5kkz, float f, float f2) {
        G47j96X g47j96X;
        float f3;
        int i;
        int i2;
        Object qTFpCLH;
        dqe5KkZ dqe5kkz2 = dqe5kkz;
        float f4 = f2;
        dqe5kkz2.getClass();
        yToyNaXI ytoynaxi = dqe5kkz2.f6rOkeW;
        if (f > TimelineKeyframeEngine.ezDzCv6 && f4 > TimelineKeyframeEngine.ezDzCv6) {
            float f5 = f / 2.0f;
            float f6 = f4 / 2.0f;
            float min = Math.min(f, f2);
            G47j96X g47j96X2 = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f4);
            if (dqe5kkz2.l844Z == f && dqe5kkz2.UgSSdblux == f4) {
                f3 = 0.0f;
                g47j96X = g47j96X2;
            } else {
                g47j96X = g47j96X2;
                f3 = 0.0f;
                dqe5kkz2 = dqe5KkZ.f6rOkeW(dqe5kkz2, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, f, f2, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8143);
                f4 = f2;
            }
            dqe5KkZ dqe5kkz3 = dqe5kkz2;
            List ul9uLJUM = MmrCFq.ul9uLJUM(ytoynaxi);
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ul9uLJUM, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
            for (Object obj : ul9uLJUM) {
                linkedHashMap.put(((kMVczY) obj).f6rOkeW, obj);
            }
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.DEPTH) / 100.0f, 0.05f, 0.95f);
            TjRrM3 tjRrM3 = TjRrM3.ANGLE;
            double radians = Math.toRadians(UgSSdblux(linkedHashMap, dqe5kkz3, tjRrM3));
            int i3 = vt950b.f6rOkeW[ytoynaxi.ordinal()];
            GpxqdIf gpxqdIf = GpxqdIf.ADIKda;
            int i4 = 0;
            switch (i3) {
                case 1:
                    break;
                case 2:
                case 3:
                    float UI_f7 = f3;
                    if (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.CORNER) <= UI_f7) {
                        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                        OEaAD.ezDzCv6(f6rOkeW2, g47j96X);
                        return f6rOkeW2;
                    }
                    OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                    long floatToRawIntBits = (Float.floatToRawIntBits(r1) << 32) | (Float.floatToRawIntBits(r1) & 4294967295L);
                    OEaAD.ul9uLJUM(f6rOkeW3, PoseTrack_qaKvrPKX.ul9uLJUM(g47j96X.f6rOkeW, g47j96X.whjgU, g47j96X.ezDzCv6, g47j96X.ul9uLJUM, Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))));
                    return f6rOkeW3;
                case 4:
                    OEaAD f6rOkeW4 = Z4fwu.f6rOkeW();
                    OEaAD.f6rOkeW(f6rOkeW4, g47j96X);
                    return f6rOkeW4;
                case 5:
                    float f8 = f3;
                    OEaAD f6rOkeW5 = Z4fwu.f6rOkeW();
                    f6rOkeW5.AAWjF6fH((UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.TIP) / 100.0f) * f, f8);
                    f6rOkeW5.ADIKda(f, f4);
                    f6rOkeW5.ADIKda(f8, f4);
                    f6rOkeW5.UgSSdblux();
                    return f6rOkeW5;
                case 6:
                    OEaAD f6rOkeW6 = Z4fwu.f6rOkeW();
                    float UgSSdblux = (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.TIP) / 100.0f) * f4;
                    f6rOkeW6.AAWjF6fH(f5, TimelineKeyframeEngine.ezDzCv6);
                    f6rOkeW6.ADIKda(f, UgSSdblux);
                    f6rOkeW6.ADIKda(f5, f4);
                    f6rOkeW6.ADIKda(TimelineKeyframeEngine.ezDzCv6, UgSSdblux);
                    f6rOkeW6.UgSSdblux();
                    return f6rOkeW6;
                case 7:
                    OEaAD f6rOkeW7 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 3, 64);
                    while (i4 < Nz1TwXGk) {
                        long HFMOOd6dn = HFMOOd6dn(f5, f5, radians, f6, f6, 1.0f, (((i4 * 2) * 3.141592653589793d) / Nz1TwXGk) - 1.5707963267948966d);
                        if (i4 == 0) {
                            f6rOkeW7.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn & 4294967295L)));
                        } else {
                            f6rOkeW7.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn & 4294967295L)));
                        }
                        i4++;
                    }
                    f6rOkeW7.UgSSdblux();
                    return f6rOkeW7;
                case 8:
                    OEaAD f6rOkeW8 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 3, 64);
                    int i5 = Nz1TwXGk2 * 2;
                    while (i4 < i5) {
                        float Ads_f9 = j8bBm6Bc;
                        int i6 = i4;
                        long HFMOOd6dn2 = HFMOOd6dn(f5, f5, radians, f6, f6, i4 % 2 == 0 ? 1.0f : j8bBm6Bc, ((i4 * 3.141592653589793d) / Nz1TwXGk2) - 1.5707963267948966d);
                        if (i6 == 0) {
                            f6rOkeW8.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn2 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn2 & 4294967295L)));
                        } else {
                            f6rOkeW8.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn2 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn2 & 4294967295L)));
                        }
                        i4 = i6 + 1;
                        j8bBm6Bc = Ads_f9;
                    }
                    f6rOkeW8.UgSSdblux();
                    return f6rOkeW8;
                case 9:
                    float f10 = f3;
                    OEaAD f6rOkeW9 = Z4fwu.f6rOkeW();
                    float f11 = j8bBm6Bc * f * 0.5f;
                    f6rOkeW9.AAWjF6fH(f11, f10);
                    f6rOkeW9.ADIKda(f - f11, f10);
                    f6rOkeW9.ADIKda(f, f4);
                    f6rOkeW9.ADIKda(f10, f4);
                    f6rOkeW9.UgSSdblux();
                    return f6rOkeW9;
                case 10:
                    float f12 = f3;
                    OEaAD f6rOkeW10 = Z4fwu.f6rOkeW();
                    float f13 = j8bBm6Bc * f * 0.5f;
                    f6rOkeW10.AAWjF6fH(f13, f12);
                    f6rOkeW10.ADIKda(f, f12);
                    f6rOkeW10.ADIKda(f - f13, f4);
                    f6rOkeW10.ADIKda(f12, f4);
                    f6rOkeW10.UgSSdblux();
                    return f6rOkeW10;
                case 11:
                    float f14 = f3;
                    OEaAD f6rOkeW11 = Z4fwu.f6rOkeW();
                    float f15 = (1.0f - j8bBm6Bc) / 2.0f;
                    float f16 = f * f15;
                    float f17 = 1.0f - f15;
                    float f18 = f * f17;
                    float f19 = f4 * f15;
                    float f20 = f17 * f4;
                    f6rOkeW11.AAWjF6fH(f16, f14);
                    f6rOkeW11.ADIKda(f18, f14);
                    f6rOkeW11.ADIKda(f18, f19);
                    f6rOkeW11.ADIKda(f, f19);
                    f6rOkeW11.ADIKda(f, f20);
                    f6rOkeW11.ADIKda(f18, f20);
                    f6rOkeW11.ADIKda(f18, f4);
                    f6rOkeW11.ADIKda(f16, f4);
                    f6rOkeW11.ADIKda(f16, f20);
                    f6rOkeW11.ADIKda(f14, f20);
                    f6rOkeW11.ADIKda(f14, f19);
                    f6rOkeW11.ADIKda(f16, f19);
                    f6rOkeW11.UgSSdblux();
                    return f6rOkeW11;
                case 12:
                    OEaAD f6rOkeW12 = Z4fwu.f6rOkeW();
                    float j8bBm6Bc2 = f - EffectDef_p54LN8d.j8bBm6Bc((UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.HEAD) / 100.0f) * f, 1.0f > f ? f : 1.0f, f);
                    float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.SHAFT) / 100.0f) * f4, 1.0f > f4 ? f4 : 1.0f, f4) / 2.0f;
                    float f21 = f6 - j8bBm6Bc3;
                    float f22 = j8bBm6Bc3 + f6;
                    float f23 = f3;
                    f6rOkeW12.AAWjF6fH(f23, f21);
                    f6rOkeW12.ADIKda(j8bBm6Bc2, f21);
                    f6rOkeW12.ADIKda(j8bBm6Bc2, f23);
                    f6rOkeW12.ADIKda(f, f6);
                    f6rOkeW12.ADIKda(j8bBm6Bc2, f4);
                    f6rOkeW12.ADIKda(j8bBm6Bc2, f22);
                    f6rOkeW12.ADIKda(f23, f22);
                    f6rOkeW12.UgSSdblux();
                    return f6rOkeW12;
                case 13:
                    OEaAD f6rOkeW13 = Z4fwu.f6rOkeW();
                    float f24 = f4 * j8bBm6Bc * 0.625f;
                    f6rOkeW13.AAWjF6fH(f5, f24);
                    float f25 = f * 0.25f;
                    float f26 = f4 * 0.35f;
                    f6rOkeW13.HFMOOd6dn(f5 - f25, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f26);
                    float f27 = f4 * 0.6f;
                    float f28 = 0.85f * f4;
                    f6rOkeW13.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, f27, f5, f28, f5, f4);
                    f6rOkeW13.HFMOOd6dn(f5, f28, f, f27, f, f26);
                    f6rOkeW13.HFMOOd6dn(f, TimelineKeyframeEngine.ezDzCv6, f5 + f25, TimelineKeyframeEngine.ezDzCv6, f5, f24);
                    f6rOkeW13.UgSSdblux();
                    return f6rOkeW13;
                case 14:
                    OEaAD f6rOkeW14 = Z4fwu.f6rOkeW();
                    float UgSSdblux2 = (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.THICKNESS) / 100.0f) * min;
                    float f29 = (min / 2.0f) - 0.5f;
                    if (f29 < f3) {
                        f29 = f3;
                    }
                    if (UgSSdblux2 > f29) {
                        UgSSdblux2 = f29;
                    }
                    f6rOkeW14.LyrUgTu(1);
                    OEaAD.f6rOkeW(f6rOkeW14, g47j96X);
                    float f30 = f - UgSSdblux2;
                    float f31 = f4 - UgSSdblux2;
                    if (f6rOkeW14.whjgU == null) {
                        f6rOkeW14.whjgU = new RectF();
                    }
                    RectF rectF = f6rOkeW14.whjgU;
                    rectF.getClass();
                    rectF.set(UgSSdblux2, UgSSdblux2, f30, f31);
                    Path path = f6rOkeW14.f6rOkeW;
                    RectF rectF2 = f6rOkeW14.whjgU;
                    rectF2.getClass();
                    path.addOval(rectF2, Z4fwu.whjgU(gpxqdIf));
                    return f6rOkeW14;
                case 15:
                    OEaAD f6rOkeW15 = Z4fwu.f6rOkeW();
                    float UgSSdblux3 = UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.SWEEP);
                    float UgSSdblux4 = UgSSdblux(linkedHashMap, dqe5kkz3, tjRrM3) - 90.0f;
                    if (UgSSdblux3 >= 359.9f) {
                        OEaAD.f6rOkeW(f6rOkeW15, g47j96X);
                        return f6rOkeW15;
                    }
                    f6rOkeW15.AAWjF6fH(f5, f6);
                    f6rOkeW15.l844Z(g47j96X, UgSSdblux4, UgSSdblux3, false);
                    f6rOkeW15.UgSSdblux();
                    return f6rOkeW15;
                case 16:
                    OEaAD f6rOkeW16 = Z4fwu.f6rOkeW();
                    Path path2 = f6rOkeW16.f6rOkeW;
                    float UgSSdblux5 = (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.THICKNESS) / 100.0f) * min;
                    float f32 = (min / 2.0f) - 0.5f;
                    if (f32 < f3) {
                        f32 = f3;
                    }
                    if (UgSSdblux5 > f32) {
                        UgSSdblux5 = f32;
                    }
                    float f33 = f - UgSSdblux5;
                    float f34 = f4 - UgSSdblux5;
                    float UgSSdblux6 = UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.SWEEP);
                    float UgSSdblux7 = UgSSdblux(linkedHashMap, dqe5kkz3, tjRrM3) - 90.0f;
                    if (UgSSdblux6 >= 359.9f) {
                        f6rOkeW16.LyrUgTu(1);
                        OEaAD.f6rOkeW(f6rOkeW16, g47j96X);
                        if (f6rOkeW16.whjgU == null) {
                            f6rOkeW16.whjgU = new RectF();
                        }
                        RectF rectF3 = f6rOkeW16.whjgU;
                        rectF3.getClass();
                        rectF3.set(UgSSdblux5, UgSSdblux5, f33, f34);
                        RectF rectF4 = f6rOkeW16.whjgU;
                        rectF4.getClass();
                        path2.addOval(rectF4, Z4fwu.whjgU(gpxqdIf));
                        return f6rOkeW16;
                    }
                    f6rOkeW16.l844Z(g47j96X, UgSSdblux7, UgSSdblux6, true);
                    float f35 = UgSSdblux7 + UgSSdblux6;
                    float f36 = -UgSSdblux6;
                    if (f6rOkeW16.whjgU == null) {
                        f6rOkeW16.whjgU = new RectF();
                    }
                    RectF rectF5 = f6rOkeW16.whjgU;
                    rectF5.getClass();
                    rectF5.set(UgSSdblux5, UgSSdblux5, f33, f34);
                    RectF rectF6 = f6rOkeW16.whjgU;
                    rectF6.getClass();
                    path2.arcTo(rectF6, f35, f36, false);
                    f6rOkeW16.UgSSdblux();
                    return f6rOkeW16;
                case 17:
                    OEaAD f6rOkeW17 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 3, 32);
                    double d = 6.283185307179586d / Nz1TwXGk3;
                    double d2 = d * 0.25d;
                    double d3 = d * 0.09d;
                    float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(1.0f - (j8bBm6Bc * 0.5f), 0.3f, 0.95f);
                    f6rOkeW17.LyrUgTu(1);
                    while (i4 < Nz1TwXGk3) {
                        double d4 = (i4 * d) - 1.5707963267948966d;
                        double d5 = d4 - d2;
                        long HFMOOd6dn3 = HFMOOd6dn(f5, f5, radians, f6, f6, j8bBm6Bc4, d5);
                        long HFMOOd6dn4 = HFMOOd6dn(f5, f5, radians, f6, f6, 1.0f, d5 + d3);
                        double d6 = d4 + d2;
                        long HFMOOd6dn5 = HFMOOd6dn(f5, f5, radians, f6, f6, 1.0f, d6 - d3);
                        j8bBm6Bc4 = j8bBm6Bc4;
                        long HFMOOd6dn6 = HFMOOd6dn(f5, f5, radians, f6, f6, j8bBm6Bc4, d6);
                        if (i4 == 0) {
                            i = Nz1TwXGk3;
                            i2 = i4;
                            f6rOkeW17.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn3 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn3 & 4294967295L)));
                        } else {
                            i = Nz1TwXGk3;
                            i2 = i4;
                            f6rOkeW17.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn3 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn3 & 4294967295L)));
                        }
                        f6rOkeW17.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn4 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn4 & 4294967295L)));
                        f6rOkeW17.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn5 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn5 & 4294967295L)));
                        f6rOkeW17.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn6 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn6 & 4294967295L)));
                        i4 = i2 + 1;
                        Nz1TwXGk3 = i;
                    }
                    f6rOkeW17.UgSSdblux();
                    float UgSSdblux8 = (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.HUB) / 100.0f) * j8bBm6Bc4;
                    if (UgSSdblux8 > 0.01f) {
                        float f37 = f5 * UgSSdblux8;
                        float f38 = f5 - f37;
                        float f39 = f6 * UgSSdblux8;
                        float f40 = f6 - f39;
                        float f41 = f5 + f37;
                        float f42 = f6 + f39;
                        if (f6rOkeW17.whjgU == null) {
                            f6rOkeW17.whjgU = new RectF();
                        }
                        RectF rectF7 = f6rOkeW17.whjgU;
                        rectF7.getClass();
                        rectF7.set(f38, f40, f41, f42);
                        Path path3 = f6rOkeW17.f6rOkeW;
                        RectF rectF8 = f6rOkeW17.whjgU;
                        rectF8.getClass();
                        path3.addOval(rectF8, Z4fwu.whjgU(gpxqdIf));
                    }
                    return f6rOkeW17;
                case 18:
                    float f43 = f5;
                    OEaAD f6rOkeW18 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk4 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 3, 32);
                    double d7 = 6.283185307179586d / Nz1TwXGk4;
                    float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, 0.05f, 0.9f);
                    float whjgU2 = v9PYFr2V.whjgU(1.0f, j8bBm6Bc5, 0.55f, j8bBm6Bc5);
                    while (i4 < Nz1TwXGk4) {
                        double d8 = (i4 * d7) - 1.5707963267948966d;
                        double Ads_d9 = d7 / 2.0d;
                        double Graphics_d10 = d8 - Ads_d9;
                        double UI_d11 = d8 + Ads_d9;
                        float f44 = f43;
                        long HFMOOd6dn7 = HFMOOd6dn(f44, f43, radians, f6, f6, j8bBm6Bc5, Graphics_d10);
                        float f45 = j8bBm6Bc5;
                        long HFMOOd6dn8 = HFMOOd6dn(f44, f44, radians, f6, f6, 1.0f, d8);
                        long HFMOOd6dn9 = HFMOOd6dn(f44, f44, radians, f6, f6, f45, UI_d11);
                        if (i4 == 0) {
                            f6rOkeW18.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn7 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn7 & 4294967295L)));
                        }
                        long HFMOOd6dn10 = HFMOOd6dn(f44, f44, radians, f6, f6, whjgU2, Graphics_d10);
                        double d12 = d7 * 0.42d;
                        long HFMOOd6dn11 = HFMOOd6dn(f44, f44, radians, f6, f6, 1.0f, d8 - d12);
                        OEaAD oEaAD = f6rOkeW18;
                        oEaAD.HFMOOd6dn(Float.intBitsToFloat((int) (HFMOOd6dn10 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn10 & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn11 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn11 & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn8 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn8 & 4294967295L)));
                        long HFMOOd6dn12 = HFMOOd6dn(f44, f44, radians, f6, f6, 1.0f, d8 + d12);
                        long HFMOOd6dn13 = HFMOOd6dn(f44, f44, radians, f6, f6, whjgU2, UI_d11);
                        oEaAD.HFMOOd6dn(Float.intBitsToFloat((int) (HFMOOd6dn12 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn12 & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn13 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn13 & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn9 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn9 & 4294967295L)));
                        i4++;
                        Nz1TwXGk4 = Nz1TwXGk4;
                        f43 = f44;
                        j8bBm6Bc5 = f45;
                        f6rOkeW18 = oEaAD;
                    }
                    OEaAD oEaAD2 = f6rOkeW18;
                    oEaAD2.UgSSdblux();
                    return oEaAD2;
                case 19:
                    float f46 = f5;
                    OEaAD f6rOkeW19 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk5 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 3, 48);
                    double d13 = 6.283185307179586d / Nz1TwXGk5;
                    double d14 = d13 / 2.0d;
                    float j8bBm6Bc6 = 1.0f - EffectDef_p54LN8d.j8bBm6Bc(Math.min(j8bBm6Bc * 0.35f, ((float) Math.sin(d14)) * 1.05f), 0.02f, 0.45f);
                    float cos = 2.0f - (((float) Math.cos(d14)) * j8bBm6Bc6);
                    if (cos < j8bBm6Bc6) {
                        cos = j8bBm6Bc6;
                    }
                    long HFMOOd6dn14 = HFMOOd6dn(f46, f46, radians, f6, f6, j8bBm6Bc6, -1.5707963267948966d);
                    float f47 = j8bBm6Bc6;
                    f6rOkeW19.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn14 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn14 & 4294967295L)));
                    while (i4 < Nz1TwXGk5) {
                        double d15 = (i4 * d13) - 1.5707963267948966d;
                        float f48 = f46;
                        long HFMOOd6dn15 = HFMOOd6dn(f46, f48, radians, f6, f6, cos, d15 + d14);
                        float f49 = f47;
                        long HFMOOd6dn16 = HFMOOd6dn(f46, f48, radians, f6, f6, f49, d15 + d13);
                        f6rOkeW19.f6rOkeW.quadTo(Float.intBitsToFloat((int) (HFMOOd6dn15 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn15 & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn16 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn16 & 4294967295L)));
                        i4++;
                        Nz1TwXGk5 = Nz1TwXGk5;
                        f46 = f46;
                        f47 = f49;
                    }
                    f6rOkeW19.UgSSdblux();
                    return f6rOkeW19;
                case 20:
                    float f50 = f4 * 0.78f;
                    float UgSSdblux9 = UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.CORNER);
                    float min2 = Math.min(f, f50) / 2.0f;
                    if (UgSSdblux9 > min2) {
                        UgSSdblux9 = min2;
                    }
                    OEaAD f6rOkeW20 = Z4fwu.f6rOkeW();
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(UgSSdblux9) & 4294967295L) | (Float.floatToRawIntBits(UgSSdblux9) << 32);
                    OEaAD.ul9uLJUM(f6rOkeW20, PoseTrack_qaKvrPKX.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f50, Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L))));
                    float j8bBm6Bc7 = EffectDef_p54LN8d.j8bBm6Bc(((UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.TIP) / 100.0f) - 0.5f) * f, (-f) * 0.22f, 0.52f * f);
                    OEaAD f6rOkeW21 = Z4fwu.f6rOkeW();
                    float f51 = f50 - 1.0f;
                    f6rOkeW21.AAWjF6fH((0.22f * f) + j8bBm6Bc7, f51);
                    f6rOkeW21.ADIKda((f * 0.3f) + j8bBm6Bc7, f4);
                    f6rOkeW21.ADIKda((0.48f * f) + j8bBm6Bc7, f51);
                    f6rOkeW21.UgSSdblux();
                    OEaAD f6rOkeW22 = Z4fwu.f6rOkeW();
                    try {
                        qTFpCLH = Boolean.valueOf(f6rOkeW22.QVd7WzeM(f6rOkeW20, f6rOkeW21, 2));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = obj2;
                    }
                    if (((Boolean) qTFpCLH).booleanValue()) {
                        return f6rOkeW22;
                    }
                    OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                    OEaAD.whjgU(f6rOkeW23, f6rOkeW20);
                    OEaAD.whjgU(f6rOkeW23, f6rOkeW21);
                    return f6rOkeW23;
                case 21:
                    OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                    float UgSSdblux10 = ((UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.TIP) / 100.0f) - 0.5f) * 0.8f;
                    float[] fArr = {0.55f, TimelineKeyframeEngine.ezDzCv6, 0.16f, 0.56f, 0.44f, 0.56f, 0.34f, 1.0f, 0.86f, 0.42f, 0.56f, 0.42f, 0.8f, TimelineKeyframeEngine.ezDzCv6};
                    float f52 = fArr[0];
                    float f53 = fArr[1];
                    f6rOkeW24.AAWjF6fH((((1.0f - f53) * UgSSdblux10) + f52) * f, f53 * f4);
                    Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(2, 14), 2);
                    int i7 = QsFrG.ADIKda;
                    int Ads_i8 = QsFrG.AAWjF6fH;
                    int UI_i9 = QsFrG.QVd7WzeM;
                    if ((UI_i9 > 0 && i7 <= Ads_i8) || (UI_i9 < 0 && Ads_i8 <= i7)) {
                        while (true) {
                            float f54 = fArr[i7];
                            float f55 = fArr[i7 + 1];
                            f6rOkeW24.ADIKda((((1.0f - f55) * UgSSdblux10) + f54) * f, f55 * f4);
                            if (i7 != Ads_i8) {
                                i7 += UI_i9;
                            }
                        }
                    }
                    f6rOkeW24.UgSSdblux();
                    return f6rOkeW24;
                case 22:
                    float f56 = f6;
                    OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk6 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 1, 16);
                    float j8bBm6Bc8 = EffectDef_p54LN8d.j8bBm6Bc(f4 * j8bBm6Bc, 2.0f > f4 ? f4 : 2.0f, f4);
                    float f57 = (f4 - j8bBm6Bc8) / 2.0f;
                    if (f57 < f3) {
                        f57 = f3;
                    }
                    float f58 = (f / Nz1TwXGk6) * 0.16f;
                    if (f57 > f58) {
                        f57 = f58;
                    }
                    float UgSSdblux11 = f57 * (UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.AMPLITUDE) / 100.0f);
                    int Nz1TwXGk7 = EffectDef_p54LN8d.Nz1TwXGk(Nz1TwXGk6 * 32, 32, 512);
                    float f59 = (-j8bBm6Bc8) / 2.0f;
                    long l844Z = l844Z(f, Nz1TwXGk7, f56, UgSSdblux11, Nz1TwXGk6, 0, f59);
                    f6rOkeW25.AAWjF6fH(Float.intBitsToFloat((int) (l844Z >> 32)), Float.intBitsToFloat((int) (l844Z & 4294967295L)));
                    if (1 <= Nz1TwXGk7) {
                        int i10 = 1;
                        float f60 = f;
                        float f61 = f56;
                        while (true) {
                            long l844Z2 = l844Z(f60, Nz1TwXGk7, f61, UgSSdblux11, Nz1TwXGk6, i10, f59);
                            f56 = f61;
                            int i11 = i10;
                            f6rOkeW25.ADIKda(Float.intBitsToFloat((int) (l844Z2 >> 32)), Float.intBitsToFloat((int) (l844Z2 & 4294967295L)));
                            if (i11 != Nz1TwXGk7) {
                                i10 = i11 + 1;
                                f61 = f56;
                                f60 = f;
                            }
                        }
                    }
                    for (int i12 = Nz1TwXGk7; -1 < i12; i12--) {
                        long l844Z3 = l844Z(f, Nz1TwXGk7, f56, UgSSdblux11, Nz1TwXGk6, i12, j8bBm6Bc8 / 2.0f);
                        f6rOkeW25.ADIKda(Float.intBitsToFloat((int) (l844Z3 >> 32)), Float.intBitsToFloat((int) (l844Z3 & 4294967295L)));
                    }
                    f6rOkeW25.UgSSdblux();
                    return f6rOkeW25;
                case 23:
                    OEaAD f6rOkeW26 = Z4fwu.f6rOkeW();
                    int Nz1TwXGk8 = EffectDef_p54LN8d.Nz1TwXGk((int) UgSSdblux(linkedHashMap, dqe5kkz3, TjRrM3.POINTS), 2, 16);
                    float j8bBm6Bc9 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc * 0.35f, 0.02f, 0.4f);
                    while (i4 < 180) {
                        double d16 = ((i4 * 6.283185307179586d) / 180.0d) - 1.5707963267948966d;
                        double d17 = radians;
                        float f62 = f5;
                        float f63 = f6;
                        long HFMOOd6dn17 = HFMOOd6dn(f62, f5, d17, f63, f6, (float) (((j8bBm6Bc9 * ((Math.sin(((Nz1TwXGk8 + 1) * d16) + 2.1d) * 0.42d) + (Math.sin(Nz1TwXGk8 * d16) * 0.58d))) + 1.0d) / (j8bBm6Bc9 + 1.0f)), d16);
                        if (i4 == 0) {
                            f6rOkeW26.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn17 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn17 & 4294967295L)));
                        } else {
                            f6rOkeW26.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn17 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn17 & 4294967295L)));
                        }
                        i4++;
                        f5 = f62;
                        f6 = f63;
                        radians = d17;
                    }
                    f6rOkeW26.UgSSdblux();
                    return f6rOkeW26;
                default:
                    Analytics_hLre3N.ADIKda();
                    return null;
            }
        }
        return null;
    }

    public static int v1apS(int i, int i2, kk0 kk0Var, byte[] bArr) {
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

    public static int vnhhF08tq(Object obj, ho1 ho1Var, byte[] bArr, int i, int i2, kk0 kk0Var) {
        int u7AVZt5 = u7AVZt5(i, i2, kk0Var, bArr);
        int i3 = kk0Var.f6rOkeW;
        int i4 = kk0Var.ul9uLJUM + 1;
        kk0Var.ul9uLJUM = i4;
        VIhQS3(i4);
        int i5 = i3 + u7AVZt5;
        ho1Var.pCMOplmOO(obj, bArr, u7AVZt5, i5, kk0Var);
        kk0Var.ul9uLJUM--;
        kk0Var.ezDzCv6 = obj;
        return i5;
    }

    public static String w1oFEcp8(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static String wDcZsq(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String ETXmI = v9PYFr2V.ETXmI(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(ETXmI), (Throwable) e);
            return cJndfciT.qLct9R1Ik("<", ETXmI, " threw ", e.getClass().getName(), ">");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x025e, code lost:
    
        if (r8 == 67) goto L149;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static armd1bwwd wG8XtF(int i, xi0 xi0Var, boolean Ads_z, PoseTrack_SidGeT8 sidGeT8) {
        int pCMOplmOO;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        int i4;
        armd1bwwd armd1bwwdVar;
        int i5;
        armd1bwwd zhcfk;
        armd1bwwd sx0ql2dzi;
        int DeqBrqJkz;
        String concat;
        armd1bwwd n7QeYoOW;
        int BeCsUfuE = xi0Var.BeCsUfuE();
        int BeCsUfuE2 = xi0Var.BeCsUfuE();
        int BeCsUfuE3 = xi0Var.BeCsUfuE();
        int BeCsUfuE4 = i >= 3 ? xi0Var.BeCsUfuE() : 0;
        if (i == 4) {
            pCMOplmOO = xi0Var.pCMOplmOO();
            if (!Ads_z) {
                pCMOplmOO = ((pCMOplmOO >> 24) << 21) | (pCMOplmOO & 255) | (((pCMOplmOO >> 8) & 255) << 7) | (((pCMOplmOO >> 16) & 255) << 14);
            }
        } else {
            pCMOplmOO = i == 3 ? xi0Var.pCMOplmOO() : xi0Var.nxY6Wnl();
        }
        int jFnKp = i >= 3 ? xi0Var.jFnKp() : 0;
        if (BeCsUfuE == 0 && BeCsUfuE2 == 0 && BeCsUfuE3 == 0 && BeCsUfuE4 == 0 && pCMOplmOO == 0 && jFnKp == 0) {
            xi0Var.JDp16(xi0Var.ezDzCv6);
            return null;
        }
        int wDcZsq = xi0Var.wDcZsq() + pCMOplmOO;
        if (wDcZsq > xi0Var.ezDzCv6) {
            EffectDef_ZbzY8.EdgpIq("Frame size exceeds remaining tag data");
            xi0Var.JDp16(xi0Var.ezDzCv6);
            return null;
        }
        if (sidGeT8 != null) {
            xi0Var.JDp16(wDcZsq);
            return null;
        }
        if (i == 3) {
            int i6 = jFnKp & 64;
            i2 = (jFnKp & Token.CATCH) != 0 ? 1 : 0;
            Ads_z4 = false;
            z3 = i6 != 0;
            z2 = (jFnKp & 32) != 0;
            i3 = i2;
        } else if (i == 4) {
            boolean z5 = (jFnKp & 64) != 0;
            int i7 = (jFnKp & 8) != 0 ? 1 : 0;
            z3 = (jFnKp & 4) != 0;
            Ads_z4 = (jFnKp & 2) != 0;
            i3 = jFnKp & 1;
            int Ads_i8 = i7;
            z2 = z5;
            i2 = Ads_i8;
        } else {
            i2 = 0;
            i3 = 0;
            z2 = false;
            z3 = false;
            Ads_z4 = false;
        }
        if (i2 != 0 || z3) {
            EffectDef_ZbzY8.EdgpIq("Skipping unsupported compressed or encrypted frame");
            xi0Var.JDp16(wDcZsq);
            return null;
        }
        if (z2) {
            xi0Var.lfEweIeJ(1);
            pCMOplmOO--;
        }
        if (i3 != 0) {
            xi0Var.lfEweIeJ(4);
            pCMOplmOO -= 4;
        }
        if (Ads_z4) {
            pCMOplmOO = rDKpR1(pCMOplmOO, xi0Var);
        }
        try {
            try {
                if (BeCsUfuE == 84 && BeCsUfuE2 == 88 && BeCsUfuE3 == 88 && (i == 2 || BeCsUfuE4 == 88)) {
                    if (pCMOplmOO > 0) {
                        int BeCsUfuE5 = xi0Var.BeCsUfuE();
                        int UI_i9 = pCMOplmOO - 1;
                        byte[] bArr = new byte[UI_i9];
                        xi0Var.j8bBm6Bc(bArr, 0, UI_i9);
                        int HyZdy = HyZdy(bArr, 0, BeCsUfuE5);
                        zhcfk = new ba9gE("TXXX", new String(bArr, 0, HyZdy, Nz1TwXGk(BeCsUfuE5)), JDp16(bArr, BeCsUfuE5, HyZdy + nxY6Wnl(BeCsUfuE5)));
                        i4 = BeCsUfuE;
                    }
                    i4 = BeCsUfuE;
                    zhcfk = null;
                } else if (BeCsUfuE == 84) {
                    String BeCsUfuE6 = BeCsUfuE(i, 84, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4);
                    if (pCMOplmOO <= 0) {
                        i4 = BeCsUfuE;
                        zhcfk = null;
                    } else {
                        int BeCsUfuE7 = xi0Var.BeCsUfuE();
                        int i10 = pCMOplmOO - 1;
                        byte[] bArr2 = new byte[i10];
                        xi0Var.j8bBm6Bc(bArr2, 0, i10);
                        n7QeYoOW = new ba9gE(BeCsUfuE6, null, JDp16(bArr2, BeCsUfuE7, 0));
                        i4 = BeCsUfuE;
                        zhcfk = n7QeYoOW;
                    }
                } else {
                    if (BeCsUfuE == 87) {
                        if (BeCsUfuE2 != 88 || BeCsUfuE3 != 88 || (i != 2 && BeCsUfuE4 != 88)) {
                            i5 = 87;
                        }
                        int BeCsUfuE8 = xi0Var.BeCsUfuE();
                        int i11 = pCMOplmOO - 1;
                        byte[] bArr3 = new byte[i11];
                        xi0Var.j8bBm6Bc(bArr3, 0, i11);
                        int HyZdy2 = HyZdy(bArr3, 0, BeCsUfuE8);
                        String str = new String(bArr3, 0, HyZdy2, Nz1TwXGk(BeCsUfuE8));
                        int nxY6Wnl = HyZdy2 + nxY6Wnl(BeCsUfuE8);
                        zhcfk = new rnvmps1("WXXX", str, w1oFEcp8(bArr3, nxY6Wnl, DeqBrqJkz(nxY6Wnl, bArr3), StandardCharsets.ISO_8859_1));
                        i4 = BeCsUfuE;
                    } else {
                        i5 = BeCsUfuE;
                    }
                    if (i5 == 87) {
                        String BeCsUfuE9 = BeCsUfuE(i, 87, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4);
                        byte[] bArr4 = new byte[pCMOplmOO];
                        xi0Var.j8bBm6Bc(bArr4, 0, pCMOplmOO);
                        zhcfk = new rnvmps1(BeCsUfuE9, null, new String(bArr4, 0, DeqBrqJkz(0, bArr4), StandardCharsets.ISO_8859_1));
                    } else {
                        if (i5 == 80) {
                            if (BeCsUfuE2 == 82 && BeCsUfuE3 == 73 && BeCsUfuE4 == 86) {
                                byte[] bArr5 = new byte[pCMOplmOO];
                                xi0Var.j8bBm6Bc(bArr5, 0, pCMOplmOO);
                                int DeqBrqJkz2 = DeqBrqJkz(0, bArr5);
                                String str2 = new String(bArr5, 0, DeqBrqJkz2, StandardCharsets.ISO_8859_1);
                                int i12 = DeqBrqJkz2 + 1;
                                zhcfk = new kQpjQ(str2, pCMOplmOO <= i12 ? to0.whjgU : Arrays.copyOfRange(bArr5, i12, pCMOplmOO));
                            } else {
                                i5 = 80;
                            }
                        }
                        if (i5 == 71) {
                            if (BeCsUfuE2 != 69 || BeCsUfuE3 != 79 || (BeCsUfuE4 != 66 && i != 2)) {
                                i5 = 71;
                            }
                            int BeCsUfuE10 = xi0Var.BeCsUfuE();
                            Charset Nz1TwXGk = Nz1TwXGk(BeCsUfuE10);
                            int i13 = pCMOplmOO - 1;
                            byte[] bArr6 = new byte[i13];
                            xi0Var.j8bBm6Bc(bArr6, 0, i13);
                            int DeqBrqJkz3 = DeqBrqJkz(0, bArr6);
                            String pCMOplmOO2 = n.pCMOplmOO(new String(bArr6, 0, DeqBrqJkz3, StandardCharsets.ISO_8859_1));
                            int i14 = DeqBrqJkz3 + 1;
                            int HyZdy3 = HyZdy(bArr6, i14, BeCsUfuE10);
                            String w1oFEcp8 = w1oFEcp8(bArr6, i14, HyZdy3, Nz1TwXGk);
                            int nxY6Wnl2 = HyZdy3 + nxY6Wnl(BeCsUfuE10);
                            int HyZdy4 = HyZdy(bArr6, nxY6Wnl2, BeCsUfuE10);
                            String w1oFEcp82 = w1oFEcp8(bArr6, nxY6Wnl2, HyZdy4, Nz1TwXGk);
                            int nxY6Wnl3 = HyZdy4 + nxY6Wnl(BeCsUfuE10);
                            i4 = BeCsUfuE;
                            zhcfk = new JTYnyjHmv(pCMOplmOO2, w1oFEcp8, w1oFEcp82, i13 <= nxY6Wnl3 ? to0.whjgU : Arrays.copyOfRange(bArr6, nxY6Wnl3, i13));
                        }
                        try {
                            if (i == 2) {
                                if (i5 == 80 && BeCsUfuE2 == 73 && BeCsUfuE3 == 67) {
                                    int BeCsUfuE11 = xi0Var.BeCsUfuE();
                                    Charset Nz1TwXGk2 = Nz1TwXGk(BeCsUfuE11);
                                    int i15 = pCMOplmOO - 1;
                                    byte[] bArr7 = new byte[i15];
                                    xi0Var.j8bBm6Bc(bArr7, 0, i15);
                                    if (i == 2) {
                                        i4 = BeCsUfuE;
                                        concat = "image/".concat(String.valueOf(EffectDef_p54LN8d.tGbU5au(new String(bArr7, 0, 3, StandardCharsets.ISO_8859_1))));
                                        if ("image/jpg".equals(concat)) {
                                            concat = "image/jpeg";
                                        }
                                        DeqBrqJkz = 2;
                                    } else {
                                        i4 = BeCsUfuE;
                                        DeqBrqJkz = DeqBrqJkz(0, bArr7);
                                        String tGbU5au = EffectDef_p54LN8d.tGbU5au(new String(bArr7, 0, DeqBrqJkz, StandardCharsets.ISO_8859_1));
                                        concat = tGbU5au.indexOf(47) == -1 ? "image/".concat(tGbU5au) : tGbU5au;
                                    }
                                    int i16 = bArr7[DeqBrqJkz + 1] & 255;
                                    int i17 = DeqBrqJkz + 2;
                                    int HyZdy5 = HyZdy(bArr7, i17, BeCsUfuE11);
                                    String str3 = new String(bArr7, i17, HyZdy5 - i17, Nz1TwXGk2);
                                    int nxY6Wnl4 = HyZdy5 + nxY6Wnl(BeCsUfuE11);
                                    n7QeYoOW = new N7QeYoOW(concat, str3, i16, i15 <= nxY6Wnl4 ? to0.whjgU : Arrays.copyOfRange(bArr7, nxY6Wnl4, i15));
                                    zhcfk = n7QeYoOW;
                                }
                                i4 = BeCsUfuE;
                                if (i5 != 67 && BeCsUfuE2 == 79 && BeCsUfuE3 == 77 && (BeCsUfuE4 == 77 || i == 2)) {
                                    if (pCMOplmOO >= 4) {
                                        int BeCsUfuE12 = xi0Var.BeCsUfuE();
                                        Charset Nz1TwXGk3 = Nz1TwXGk(BeCsUfuE12);
                                        byte[] bArr8 = new byte[3];
                                        xi0Var.j8bBm6Bc(bArr8, 0, 3);
                                        String str4 = new String(bArr8, 0, 3);
                                        int i18 = pCMOplmOO - 4;
                                        byte[] bArr9 = new byte[i18];
                                        xi0Var.j8bBm6Bc(bArr9, 0, i18);
                                        int HyZdy6 = HyZdy(bArr9, 0, BeCsUfuE12);
                                        String str5 = new String(bArr9, 0, HyZdy6, Nz1TwXGk3);
                                        int nxY6Wnl5 = HyZdy6 + nxY6Wnl(BeCsUfuE12);
                                        zhcfk = new KXuuQQ(str4, str5, w1oFEcp8(bArr9, nxY6Wnl5, HyZdy(bArr9, nxY6Wnl5, BeCsUfuE12), Nz1TwXGk3));
                                    }
                                    zhcfk = null;
                                } else {
                                    if (i5 != 67 && BeCsUfuE2 == 72 && BeCsUfuE3 == 65 && BeCsUfuE4 == 80) {
                                        int wDcZsq2 = xi0Var.wDcZsq();
                                        int DeqBrqJkz4 = DeqBrqJkz(wDcZsq2, xi0Var.rDKpR1());
                                        String str6 = new String(xi0Var.rDKpR1(), wDcZsq2, DeqBrqJkz4 - wDcZsq2, StandardCharsets.ISO_8859_1);
                                        xi0Var.JDp16(DeqBrqJkz4 + 1);
                                        int whjgU2 = xi0Var.whjgU();
                                        int whjgU3 = xi0Var.whjgU();
                                        if (whjgU2 > whjgU3) {
                                            zhcfk = null;
                                        } else {
                                            long vnhhF08tq = xi0Var.vnhhF08tq();
                                            long j = vnhhF08tq == 4294967295L ? -1L : vnhhF08tq;
                                            long vnhhF08tq2 = xi0Var.vnhhF08tq();
                                            long j2 = vnhhF08tq2 == 4294967295L ? -1L : vnhhF08tq2;
                                            ArrayList arrayList = new ArrayList();
                                            int i19 = wDcZsq2 + pCMOplmOO;
                                            while (xi0Var.wDcZsq() < i19) {
                                                armd1bwwd wG8XtF = wG8XtF(i, xi0Var, Ads_z, null);
                                                if (wG8XtF != null) {
                                                    arrayList.add(wG8XtF);
                                                }
                                            }
                                            sx0ql2dzi = new vPcxmL(str6, whjgU2, whjgU3, j, j2, (armd1bwwd[]) arrayList.toArray(new armd1bwwd[0]));
                                        }
                                    } else if (i5 != 67 && BeCsUfuE2 == 84 && BeCsUfuE3 == 79 && BeCsUfuE4 == 67) {
                                        int wDcZsq3 = xi0Var.wDcZsq();
                                        int DeqBrqJkz5 = DeqBrqJkz(wDcZsq3, xi0Var.rDKpR1());
                                        String str7 = new String(xi0Var.rDKpR1(), wDcZsq3, DeqBrqJkz5 - wDcZsq3, StandardCharsets.ISO_8859_1);
                                        xi0Var.JDp16(DeqBrqJkz5 + 1);
                                        int BeCsUfuE13 = xi0Var.BeCsUfuE();
                                        boolean z6 = (BeCsUfuE13 & 2) != 0;
                                        int i20 = BeCsUfuE13 & 1;
                                        int BeCsUfuE14 = xi0Var.BeCsUfuE();
                                        String[] strArr = new String[BeCsUfuE14];
                                        int DataModel_i21 = 0;
                                        while (DataModel_i21 < BeCsUfuE14) {
                                            int wDcZsq4 = xi0Var.wDcZsq();
                                            int DeqBrqJkz6 = DeqBrqJkz(wDcZsq4, xi0Var.rDKpR1());
                                            strArr[DataModel_i21] = new String(xi0Var.rDKpR1(), wDcZsq4, DeqBrqJkz6 - wDcZsq4, StandardCharsets.ISO_8859_1);
                                            xi0Var.JDp16(DeqBrqJkz6 + 1);
                                            DataModel_i21++;
                                            wDcZsq3 = wDcZsq3;
                                            BeCsUfuE14 = BeCsUfuE14;
                                            str7 = str7;
                                        }
                                        int i22 = wDcZsq3;
                                        String str8 = str7;
                                        ArrayList arrayList2 = new ArrayList();
                                        int i23 = i22 + pCMOplmOO;
                                        while (xi0Var.wDcZsq() < i23) {
                                            armd1bwwd wG8XtF2 = wG8XtF(i, xi0Var, Ads_z, null);
                                            if (wG8XtF2 != null) {
                                                arrayList2.add(wG8XtF2);
                                            }
                                        }
                                        sx0ql2dzi = new h8akF(str8, z6, 1 == i20, strArr, (armd1bwwd[]) arrayList2.toArray(new armd1bwwd[0]));
                                    } else if (i5 != 77 && BeCsUfuE2 == 76 && BeCsUfuE3 == 76 && BeCsUfuE4 == 84) {
                                        int jFnKp2 = xi0Var.jFnKp();
                                        int nxY6Wnl6 = xi0Var.nxY6Wnl();
                                        int nxY6Wnl7 = xi0Var.nxY6Wnl();
                                        int BeCsUfuE15 = xi0Var.BeCsUfuE();
                                        int BeCsUfuE16 = xi0Var.BeCsUfuE();
                                        tg0 tg0Var = new tg0();
                                        tg0Var.f6rOkeW(xi0Var);
                                        int i24 = ((pCMOplmOO - 10) * 8) / (BeCsUfuE15 + BeCsUfuE16);
                                        int[] iArr = new int[i24];
                                        int[] iArr2 = new int[i24];
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            int pCMOplmOO3 = tg0Var.pCMOplmOO(BeCsUfuE15);
                                            int pCMOplmOO4 = tg0Var.pCMOplmOO(BeCsUfuE16);
                                            iArr[i25] = pCMOplmOO3;
                                            iArr2[i25] = pCMOplmOO4;
                                        }
                                        sx0ql2dzi = new sx0qL2dzi(jFnKp2, nxY6Wnl6, nxY6Wnl7, iArr, iArr2);
                                    } else {
                                        String BeCsUfuE17 = BeCsUfuE(i, i5, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4);
                                        byte[] bArr10 = new byte[pCMOplmOO];
                                        xi0Var.j8bBm6Bc(bArr10, 0, pCMOplmOO);
                                        zhcfk = new zhcFk(BeCsUfuE17, bArr10);
                                    }
                                    zhcfk = sx0ql2dzi;
                                }
                            } else {
                                if (i5 == 65) {
                                    if (BeCsUfuE2 == 80) {
                                        if (BeCsUfuE3 == 73) {
                                        }
                                    }
                                }
                                i4 = BeCsUfuE;
                                if (i5 != 67) {
                                }
                                if (i5 != 67) {
                                }
                                if (i5 != 67) {
                                }
                                if (i5 != 77) {
                                }
                                String BeCsUfuE172 = BeCsUfuE(i, i5, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4);
                                byte[] bArr102 = new byte[pCMOplmOO];
                                xi0Var.j8bBm6Bc(bArr102, 0, pCMOplmOO);
                                zhcfk = new zhcFk(BeCsUfuE172, bArr102);
                            }
                        } catch (Exception e) {
                            e = e;
                            xi0Var.JDp16(wDcZsq);
                            armd1bwwdVar = null;
                            if (armd1bwwdVar == null) {
                            }
                            return armd1bwwdVar;
                        } catch (OutOfMemoryError e2) {
                            e = e2;
                            xi0Var.JDp16(wDcZsq);
                            armd1bwwdVar = null;
                            if (armd1bwwdVar == null) {
                            }
                            return armd1bwwdVar;
                        }
                    }
                    i4 = BeCsUfuE;
                }
                xi0Var.JDp16(wDcZsq);
                armd1bwwdVar = zhcfk;
                e = null;
            } catch (Throwable th) {
                xi0Var.JDp16(wDcZsq);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            i4 = BeCsUfuE;
            xi0Var.JDp16(wDcZsq);
            armd1bwwdVar = null;
            if (armd1bwwdVar == null) {
            }
            return armd1bwwdVar;
        } catch (OutOfMemoryError e4) {
            e = e4;
            i4 = BeCsUfuE;
            xi0Var.JDp16(wDcZsq);
            armd1bwwdVar = null;
            if (armd1bwwdVar == null) {
            }
            return armd1bwwdVar;
        }
        if (armd1bwwdVar == null) {
            String BeCsUfuE18 = BeCsUfuE(i, i4, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4);
            StringBuilder sb = new StringBuilder(BeCsUfuE18.length() + 39 + String.valueOf(pCMOplmOO).length());
            sb.append("Failed to decode frame: id=");
            sb.append(BeCsUfuE18);
            sb.append(", frameSize=");
            sb.append(pCMOplmOO);
            EffectDef_ZbzY8.ABtCvv(sb.toString(), e);
        }
        return armd1bwwdVar;
    }

    public static boolean wZgCypW(ArrayList arrayList, long j, MediaCodec_HyCS97 hyCS97, u4a1Hk u4a1hk, aCfaIW acfaiw, Uu1AN uu1AN) {
        int i;
        int i2;
        DataModel_fWKegs fwkegs;
        u4a1Hk u4a1hk2 = u4a1hk;
        long j2 = 0;
        int i3 = 0;
        if (j <= 0 || arrayList.isEmpty()) {
            return false;
        }
        long j3 = 48000;
        long j4 = 1000;
        long j5 = (j * 48000) / 1000;
        long j6 = 1;
        if (j5 < 1) {
            j5 = 1;
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(new vwu0TyV((KXPxCb4jI) obj, j5, acfaiw));
            j2 = j2;
            j3 = j3;
        }
        long j7 = j2;
        long j8 = j3;
        Xf9BNCqkM xf9BNCqkM = new Xf9BNCqkM(6, arrayList2);
        float[] fArr = new float[8192];
        short[] sArr = new short[8192];
        float[] fArr2 = new float[2];
        boolean Ads_z = false;
        long j9 = j7;
        long j10 = j9;
        while (j9 < j5) {
            try {
                uu1AN.f6rOkeW();
                long j11 = j4;
                int min = (int) Math.min(4096L, j5 - j9);
                int i5 = min * 2;
                Arrays.fill(fArr, i3, i5, TimelineKeyframeEngine.ezDzCv6);
                int size2 = arrayList2.size();
                int i6 = i3;
                while (i6 < size2) {
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    Xf9BNCqkM xf9BNCqkM2 = xf9BNCqkM;
                    float[] fArr3 = fArr;
                    float[] fArr4 = fArr2;
                    int i7 = min;
                    if (((vwu0TyV) obj2).whjgU(fArr3, j9, i7, j10, hyCS97, xf9BNCqkM2, fArr4)) {
                        Ads_z = true;
                    }
                    min = i7;
                    fArr = fArr3;
                    xf9BNCqkM = xf9BNCqkM2;
                    fArr2 = fArr4;
                }
                Xf9BNCqkM xf9BNCqkM3 = xf9BNCqkM;
                float[] fArr5 = fArr;
                float[] fArr6 = fArr2;
                int Ads_i8 = min;
                for (int UI_i9 = i3; UI_i9 < i5; UI_i9++) {
                    sArr[UI_i9] = (short) (EffectDef_p54LN8d.j8bBm6Bc(fArr5[UI_i9], -1.0f, 1.0f) * 32767.0f);
                }
                MediaCodec_X5PRUel x5PRUel = (MediaCodec_X5PRUel) u4a1hk2.QVd7WzeM;
                DataModel_fWKegs fwkegs2 = (DataModel_fWKegs) u4a1hk2.ETXmI;
                sG9PT sg9pt = (sG9PT) u4a1hk2.yzolvGg;
                long j12 = u4a1hk2.AAWjF6fH;
                long j13 = j6;
                long j14 = x5PRUel.AAWjF6fH;
                int i10 = x5PRUel.QVd7WzeM;
                if (j14 < j7 || Ads_i8 < 0 || i10 < 0) {
                    i2 = i3;
                    fwkegs = fwkegs2;
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                } else {
                    i2 = i3;
                    fwkegs = fwkegs2;
                    long j15 = Ads_i8;
                    try {
                        int BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE(i10 - j14, 0L, j15);
                        x5PRUel.AAWjF6fH += j15;
                        x5PRUel.whjgU(sArr, BeCsUfuE, Ads_i8 - BeCsUfuE);
                    } catch (Throwable th) {
                        th = th;
                        int size3 = arrayList2.size();
                        int i11 = i2;
                        while (i11 < size3) {
                            Object obj3 = arrayList2.get(i11);
                            i11++;
                            ((vwu0TyV) obj3).f6rOkeW();
                        }
                        throw th;
                    }
                }
                DataModel_fWKegs fwkegs3 = fwkegs;
                long j16 = Ads_i8;
                long j17 = fwkegs3.ADIKda + j16;
                fwkegs3.ADIKda = j17;
                sg9pt.invoke(Float.valueOf(j17 / j12));
                j9 += j16;
                j10 += j13;
                j4 = j11;
                u4a1hk2 = u4a1hk;
                i3 = i2;
                fArr = fArr5;
                xf9BNCqkM = xf9BNCqkM3;
                fArr2 = fArr6;
                j6 = j13;
            } catch (Throwable th2) {
                th = th2;
                i2 = i3;
            }
        }
        int i12 = i3;
        long j18 = j4;
        int size4 = arrayList2.size();
        int i13 = i12;
        while (i13 < size4) {
            Object obj4 = arrayList2.get(i13);
            i13++;
            ((vwu0TyV) obj4).f6rOkeW();
        }
        int size5 = arrayList2.size();
        int i14 = i12;
        while (i14 < size5) {
            Object obj5 = arrayList2.get(i14);
            i14++;
            vwu0TyV vwu0tyv = (vwu0TyV) obj5;
            KXPxCb4jI kXPxCb4jI = vwu0tyv.f6rOkeW;
            if (vwu0tyv.AAWjF6fH > j7 || vwu0tyv.pCMOplmOO != 0) {
                aCfaIW acfaiw2 = vwu0tyv.whjgU;
                String str = kXPxCb4jI.f6rOkeW;
                String qKXwb9 = FrFCZD.qKXwb9(str, '/', str);
                long j19 = kXPxCb4jI.whjgU;
                long j20 = kXPxCb4jI.ezDzCv6;
                long DataModel_j21 = (vwu0tyv.AAWjF6fH * j18) / j8;
                int i15 = vwu0tyv.pCMOplmOO;
                String str2 = "";
                String str3 = vwu0tyv.HFMOOd6dn ? ", given Ads_up" : "";
                String str4 = vwu0tyv.QVd7WzeM;
                if (str4 != null) {
                    i = size5;
                    str2 = H6OWkXZ5h.VqSO4Lt(" (", str4, ")");
                } else {
                    i = size5;
                }
                StringBuilder sb = new StringBuilder("clip ");
                sb.append(qKXwb9);
                sb.append(" at ");
                sb.append(j19);
                x81uH1X.rGxYDgGQl(sb, "..", j20, "ms: ");
                sb.append(DataModel_j21);
                sb.append("ms without audio after ");
                sb.append(i15);
                sb.append(" decoder refusal(s)");
                sb.append(str3);
                sb.append(str2);
                acfaiw2.invoke(sb.toString());
            } else {
                i = size5;
            }
            size5 = i;
        }
        return Ads_z;
    }

    public static final void whjgU(final HyAptSK hyAptSK, final List list, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        final OeH2scV0n oeH2scV0n2;
        List list2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        hyAptSK.getClass();
        list.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1800658170);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(hyAptSK) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            oeH2scV0n2 = oeH2scV0n;
            i2 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH;
        } else {
            oeH2scV0n2 = oeH2scV0n;
        }
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.HFMOOd6dn(hyAptSK.whjgU)) {
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).f6rOkeW, hyAptSK.f6rOkeW)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        return;
                    }
                    final int i4 = 1;
                    hZG6iE9 = new HZG6iE9() { // from class: uGQyWaN7
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i6 = i;
                            OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                            List list3 = list;
                            HyAptSK hyAptSK2 = hyAptSK;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                            ((Integer) obj2).intValue();
                            switch (i5) {
                                case 0:
                                    EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                    break;
                                case 1:
                                    EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                    break;
                                default:
                                    EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                } else {
                    list2 = list;
                    clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                    IVy471p iVy471p = (IVy471p) OxPs1.ezDzCv6(list2).get(i3);
                    xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    if (iVy471p == IVy471p.QVd7WzeM) {
                        a9wpCYS.rinpGNjq6(269478588);
                        f6rOkeW(clntcv2m.f96LEpA(), EffectDef_bapWYK.LyrUgTu(), XcKdE5p6S.JDp16, clntcv2m.MgROj4h(), oeH2scV0n, a9wpCYS, ((i2 << 6) & 57344) | 384, 0);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(424344316);
                        ezDzCv6(list2, i3, a9wpCYS, (i2 >> 3) & 14);
                        a9wpCYS.VqSO4Lt(false);
                    }
                    a9wpCYS.VqSO4Lt(true);
                }
            } else {
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    return;
                }
                final int i5 = 0;
                hZG6iE9 = new HZG6iE9() { // from class: uGQyWaN7
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        int UI_i52 = i5;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        int i6 = i;
                        OeH2scV0n oeH2scV0n3 = oeH2scV0n2;
                        List list3 = list;
                        HyAptSK hyAptSK2 = hyAptSK;
                        PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                        ((Integer) obj2).intValue();
                        switch (UI_i52) {
                            case 0:
                                EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                break;
                            case 1:
                                EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                break;
                            default:
                                EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list3, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1));
                                break;
                        }
                        return rHta768t;
                    }
                };
            }
            v1apS.ul9uLJUM = hZG6iE9;
        }
        list2 = list;
        a9wpCYS.VIhQS3();
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final int i6 = 2;
            final List list3 = list2;
            hZG6iE9 = new HZG6iE9() { // from class: uGQyWaN7
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int UI_i52 = i6;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i62 = i;
                    OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                    List list32 = list3;
                    HyAptSK hyAptSK2 = hyAptSK;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                    ((Integer) obj2).intValue();
                    switch (UI_i52) {
                        case 0:
                            EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list32, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i62 | 1));
                            break;
                        case 1:
                            EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list32, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i62 | 1));
                            break;
                        default:
                            EffectDef_s4NUsDJA4.whjgU(hyAptSK2, list32, oeH2scV0n3, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i62 | 1));
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static long yzolvGg(wrznDVW wrzndvw, long j) {
        wrzndvw.getClass();
        lHeGSFXII K9OlLG = K9OlLG(wrzndvw);
        if (K9OlLG == null) {
            return j;
        }
        long j2 = K9OlLG.f6rOkeW;
        if (j2 <= 0) {
            j2 = Long.MAX_VALUE;
        }
        return EffectDef_p54LN8d.BeCsUfuE((j - wrzndvw.pCMOplmOO) + K9OlLG.whjgU, 0L, j2);
    }
}
