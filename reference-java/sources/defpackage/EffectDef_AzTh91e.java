package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_AzTh91e {
    public static final GLRender_lv1 AAWjF6fH;
    public static final Object[] ADIKda;
    public static final DH5Fzgk ETXmI;
    public static final int[] HFMOOd6dn;
    public static final int[] K9OlLG;
    public static final MLInfer_p40 LjzdkTaiR;
    public static final int[] LyrUgTu;
    public static final int[] O6GpiiET;
    public static GLRender_lv1 QVd7WzeM;
    public static final h7SNN UgSSdblux;
    public static final int[] VqSO4Lt;
    public static PKZt48 YjE2wtb2;
    public static PKZt48 efpUr;
    public static final h7SNN ezDzCv6;
    public static final h7SNN f6rOkeW = h7SNN.kYyJL6z;
    public static final ak0 kYyJL6z;
    public static final h7SNN l844Z;
    public static PKZt48 nccOKIk2y;
    public static final long[] pCMOplmOO;
    public static final int[] qLct9R1Ik;
    public static final int[] rGxYDgGQl;
    public static final int[] rj2oTU;
    public static PKZt48 u7AVZt5;
    public static final h7SNN ul9uLJUM;
    public static final int[] v1apS;
    public static PKZt48 wG8XtF;
    public static final int[] wZgCypW;
    public static final h7SNN whjgU;
    public static final float yzolvGg;

    static {
        h7SNN h7snn = h7SNN.K9OlLG;
        whjgU = h7snn;
        ezDzCv6 = h7SNN.u7AVZt5;
        h7SNN h7snn2 = h7SNN.VqSO4Lt;
        ul9uLJUM = h7snn2;
        l844Z = h7snn;
        UgSSdblux = h7snn2;
        HFMOOd6dn = new int[0];
        pCMOplmOO = new long[0];
        ADIKda = new Object[0];
        Object obj = null;
        AAWjF6fH = new GLRender_lv1(16, obj, obj, obj);
        ETXmI = DH5Fzgk.AAWjF6fH;
        yzolvGg = 1.0f;
        LyrUgTu = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        wZgCypW = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        K9OlLG = new int[]{64, Token.DOT, Token.CATCH, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
        VqSO4Lt = new int[]{8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
        qLct9R1Ik = new int[]{5, 8, 10, 12};
        rj2oTU = new int[]{6, 9, 12, 15};
        rGxYDgGQl = new int[]{2, 4, 6, 8};
        O6GpiiET = new int[]{9, 11, 13, 16};
        v1apS = new int[]{5, 8, 10, 12};
        LjzdkTaiR = new MLInfer_p40(15);
        kYyJL6z = new ak0(21);
    }

    public static KEWwzdu A05T2PMh(long j, int i, boolean Ads_z) {
        Object obj;
        long j2 = j / 4;
        long j3 = Ads_z ? 6L : 2L;
        Iterator it = oq9Xze3p.w1oFEcp8(1024, 512).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            int intValue = ((Number) obj).intValue();
            if (intValue <= i) {
                long j4 = intValue;
                if (j4 * j4 * j3 <= j2 / 2) {
                    break;
                }
            }
        }
        Integer num = (Integer) obj;
        if (num == null) {
            Analytics_xd5R7wH.UgSSdblux("Model shadow budget/texture limit too small");
            return null;
        }
        int intValue2 = num.intValue();
        long j5 = intValue2;
        long j6 = j5 * j5 * j3;
        return new KEWwzdu(j6, j - (4 * j6), intValue2);
    }

    public static final int AAWjF6fH(int i, long j, long[] jArr) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x019b A[EDGE_INSN: B:151:0x019b->B:132:0x019b BREAK  A[LOOP:5: B:91:0x012c->B:146:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean ABtCvv(WQHbpS wQHbpS, WQHbpS wQHbpS2, int i, Graphics_a7iScCOR0 a7isccor0) {
        WPeoRG wPeoRG;
        MKA2OqNGg tGbU5au;
        wCoRN wcorn;
        if (wQHbpS.MknLd6D() != EuNWYEeI.AAWjF6fH) {
            Analytics_xd5R7wH.UgSSdblux("This function should only be used within a parent that has focus.");
            return false;
        }
        WQHbpS[] wQHbpSArr = new WQHbpS[16];
        if (!wQHbpS.ADIKda.v1apS) {
            C7CkTP.whjgU("visitChildren called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG2 = wQHbpS.ADIKda;
        WPeoRG wPeoRG3 = wPeoRG2.LyrUgTu;
        if (wPeoRG3 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG2);
        } else {
            vu2eyto.ezDzCv6(wPeoRG3);
        }
        int i2 = 0;
        while (true) {
            int i3 = vu2eyto.QVd7WzeM;
            wPeoRG = null;
            if (i3 == 0) {
                break;
            }
            WPeoRG wPeoRG4 = (WPeoRG) vu2eyto.yzolvGg(i3 - 1);
            if ((wPeoRG4.ETXmI & 1024) == 0) {
                EffectDef_ts0.JDp16(vu2eyto, wPeoRG4);
            } else {
                while (true) {
                    if (wPeoRG4 == null) {
                        break;
                    }
                    if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                        vu2EyTO vu2eyto2 = null;
                        while (wPeoRG4 != null) {
                            if (wPeoRG4 instanceof WQHbpS) {
                                WQHbpS wQHbpS3 = (WQHbpS) wPeoRG4;
                                int i4 = i2 + 1;
                                if (wQHbpSArr.length < i4) {
                                    int length = wQHbpSArr.length;
                                    ?? r11 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(wQHbpSArr, 0, r11, 0, length);
                                    wQHbpSArr = r11;
                                }
                                wQHbpSArr[i2] = wQHbpS3;
                                i2 = i4;
                            } else if ((wPeoRG4.QVd7WzeM & 1024) != 0 && (wPeoRG4 instanceof QHaOL)) {
                                int i5 = 0;
                                for (WPeoRG wPeoRG5 = ((QHaOL) wPeoRG4).kYyJL6z; wPeoRG5 != null; wPeoRG5 = wPeoRG5.LyrUgTu) {
                                    if ((wPeoRG5.QVd7WzeM & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            wPeoRG4 = wPeoRG5;
                                        } else {
                                            if (vu2eyto2 == null) {
                                                vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG4 != null) {
                                                vu2eyto2.ezDzCv6(wPeoRG4);
                                                wPeoRG4 = null;
                                            }
                                            vu2eyto2.ezDzCv6(wPeoRG5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            wPeoRG4 = EffectDef_ts0.j8bBm6Bc(vu2eyto2);
                        }
                    } else {
                        wPeoRG4 = wPeoRG4.LyrUgTu;
                    }
                }
            }
        }
        Arrays.sort(wQHbpSArr, 0, i2, Z7Ehm3.AAWjF6fH);
        if (i != 1) {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 1-D focus search");
                return false;
            }
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i2);
            int i6 = rinpGNjq6.ADIKda;
            int i7 = rinpGNjq6.AAWjF6fH;
            if (i6 <= i7) {
                boolean Ads_z = false;
                while (true) {
                    if (Ads_z) {
                        WQHbpS wQHbpS4 = wQHbpSArr[i7];
                        if (EffectDef_t4.VqSO4Lt(wQHbpS4) && ADIKda(wQHbpS4, a7isccor0)) {
                            break;
                        }
                    }
                    if (EffectDef_kpF3wsvz.efpUr(wQHbpSArr[i7], wQHbpS2)) {
                        Ads_z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
                return true;
            }
            if (i != 1) {
                if (!wQHbpS.ADIKda.v1apS) {
                }
                WPeoRG wPeoRG6 = wQHbpS.ADIKda.yzolvGg;
                tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
                loop5: while (true) {
                    if (tGbU5au == null) {
                    }
                }
                if (wPeoRG != null) {
                }
            }
            return false;
        }
        yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, i2);
        int Ads_i8 = rinpGNjq62.ADIKda;
        int UI_i9 = rinpGNjq62.AAWjF6fH;
        if (Ads_i8 <= UI_i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    WQHbpS wQHbpS5 = wQHbpSArr[Ads_i8];
                    if (EffectDef_t4.VqSO4Lt(wQHbpS5) && v1apS(wQHbpS5, a7isccor0)) {
                        break;
                    }
                }
                if (EffectDef_kpF3wsvz.efpUr(wQHbpSArr[Ads_i8], wQHbpS2)) {
                    z2 = true;
                }
                if (Ads_i8 == UI_i9) {
                    break;
                }
                Ads_i8++;
            }
            return true;
        }
        if (i != 1 && wQHbpS.tDwmhV29().f6rOkeW) {
            if (!wQHbpS.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG62 = wQHbpS.ADIKda.yzolvGg;
            tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
            loop5: while (true) {
                if (tGbU5au == null) {
                    break;
                }
                if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 1024) != 0) {
                    while (wPeoRG62 != null) {
                        if ((wPeoRG62.QVd7WzeM & 1024) != 0) {
                            WPeoRG wPeoRG7 = wPeoRG62;
                            vu2EyTO vu2eyto3 = null;
                            while (wPeoRG7 != null) {
                                if (wPeoRG7 instanceof WQHbpS) {
                                    wPeoRG = wPeoRG7;
                                    break loop5;
                                }
                                if ((wPeoRG7.QVd7WzeM & 1024) != 0 && (wPeoRG7 instanceof QHaOL)) {
                                    int i10 = 0;
                                    for (WPeoRG wPeoRG8 = ((QHaOL) wPeoRG7).kYyJL6z; wPeoRG8 != null; wPeoRG8 = wPeoRG8.LyrUgTu) {
                                        if ((wPeoRG8.QVd7WzeM & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                wPeoRG7 = wPeoRG8;
                                            } else {
                                                if (vu2eyto3 == null) {
                                                    vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG7 != null) {
                                                    vu2eyto3.ezDzCv6(wPeoRG7);
                                                    wPeoRG7 = null;
                                                }
                                                vu2eyto3.ezDzCv6(wPeoRG8);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                wPeoRG7 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                            }
                        }
                        wPeoRG62 = wPeoRG62.yzolvGg;
                    }
                }
                tGbU5au = tGbU5au.O6GpiiET();
                wPeoRG62 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
            if (wPeoRG != null) {
                return ((Boolean) a7isccor0.invoke(wQHbpS)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean ADIKda(WQHbpS wQHbpS, Graphics_a7iScCOR0 a7isccor0) {
        int ordinal = wQHbpS.MknLd6D().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                WQHbpS QVd7WzeM2 = EffectDef_t4.QVd7WzeM(wQHbpS);
                if (QVd7WzeM2 == null) {
                    Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                    return false;
                }
                int ordinal2 = QVd7WzeM2.MknLd6D().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                Analytics_hLre3N.ADIKda();
                                return false;
                            }
                            Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                            return false;
                        }
                    } else if (ADIKda(QVd7WzeM2, a7isccor0) || kYyJL6z(wQHbpS, QVd7WzeM2, 2, a7isccor0) || (QVd7WzeM2.tDwmhV29().f6rOkeW && ((Boolean) a7isccor0.invoke(QVd7WzeM2)).booleanValue())) {
                        return true;
                    }
                }
                return kYyJL6z(wQHbpS, QVd7WzeM2, 2, a7isccor0);
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    Analytics_hLre3N.ADIKda();
                    return false;
                }
                if (!DeqBrqJkz(wQHbpS, a7isccor0)) {
                    if (!(wQHbpS.tDwmhV29().f6rOkeW ? ((Boolean) a7isccor0.invoke(wQHbpS)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return DeqBrqJkz(wQHbpS, a7isccor0);
    }

    public static final boolean BeCsUfuE(NwW454 nwW454, long j, long j2) {
        int i = nwW454.ADIKda == 1 ? 1 : 0;
        long j3 = nwW454.ezDzCv6;
        float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + intBitsToFloat3;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (intBitsToFloat > f2) | (intBitsToFloat < (-intBitsToFloat3)) | (intBitsToFloat2 < (-intBitsToFloat4)) | (intBitsToFloat2 > ((int) (j & 4294967295L)) + intBitsToFloat4);
    }

    public static float CaRhJh1(I3SCFW i3scfw, lzfJt10 lzfjt10) {
        i3scfw.getClass();
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        return EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean DeqBrqJkz(WQHbpS wQHbpS, Graphics_a7iScCOR0 a7isccor0) {
        WQHbpS[] wQHbpSArr = new WQHbpS[16];
        if (!wQHbpS.ADIKda.v1apS) {
            C7CkTP.whjgU("visitChildren called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG = wQHbpS.ADIKda;
        WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
        if (wPeoRG2 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG);
        } else {
            vu2eyto.ezDzCv6(wPeoRG2);
        }
        int i = 0;
        while (true) {
            int i2 = vu2eyto.QVd7WzeM;
            if (i2 == 0) {
                break;
            }
            WPeoRG wPeoRG3 = (WPeoRG) vu2eyto.yzolvGg(i2 - 1);
            if ((wPeoRG3.ETXmI & 1024) == 0) {
                EffectDef_ts0.JDp16(vu2eyto, wPeoRG3);
            } else {
                while (true) {
                    if (wPeoRG3 == null) {
                        break;
                    }
                    if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                        vu2EyTO vu2eyto2 = null;
                        while (wPeoRG3 != null) {
                            if (wPeoRG3 instanceof WQHbpS) {
                                WQHbpS wQHbpS2 = (WQHbpS) wPeoRG3;
                                int i3 = i + 1;
                                if (wQHbpSArr.length < i3) {
                                    int length = wQHbpSArr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(wQHbpSArr, 0, r10, 0, length);
                                    wQHbpSArr = r10;
                                }
                                wQHbpSArr[i] = wQHbpS2;
                                i = i3;
                            } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                int i4 = 0;
                                for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                    if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            wPeoRG3 = wPeoRG4;
                                        } else {
                                            if (vu2eyto2 == null) {
                                                vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG3 != null) {
                                                vu2eyto2.ezDzCv6(wPeoRG3);
                                                wPeoRG3 = null;
                                            }
                                            vu2eyto2.ezDzCv6(wPeoRG4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto2);
                        }
                    } else {
                        wPeoRG3 = wPeoRG3.LyrUgTu;
                    }
                }
            }
        }
        Arrays.sort(wQHbpSArr, 0, i, Z7Ehm3.AAWjF6fH);
        int i5 = i - 1;
        if (i5 < wQHbpSArr.length) {
            while (i5 >= 0) {
                WQHbpS wQHbpS3 = wQHbpSArr[i5];
                if (EffectDef_t4.VqSO4Lt(wQHbpS3) && ADIKda(wQHbpS3, a7isccor0)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static float[] ETXmI(PoseTrack_gUo9vfan guo9vfan, m9fuUr m9fuur, float f, float f2, ixiNe ixine) {
        int i;
        char c;
        PGKvqj pGKvqj;
        guo9vfan.getClass();
        m9fuur.getClass();
        ixine.getClass();
        x2H0KUDb1 HyZdy = Timeline_xc1.HyZdy(guo9vfan.ul9uLJUM, guo9vfan.ETXmI.HFMOOd6dn);
        int i2 = 8;
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.wZgCypW(f, f2, ixine, 8), EffectDef_vg0.HyZdy(m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO));
        ArrayList f6rOkeW2 = HyZdy.f6rOkeW();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
        int size = f6rOkeW2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f6rOkeW2.get(i3);
            i3++;
            H2ruV h2ruV = (H2ruV) obj;
            h2ruV.getClass();
            float[] fArr = new float[4];
            for (int i4 = 0; i4 < 4; i4++) {
                fArr[i4] = (BeCsUfuE[i4 + 8] * h2ruV.ezDzCv6) + (BeCsUfuE[i4 + 4] * h2ruV.whjgU) + (BeCsUfuE[i4] * h2ruV.f6rOkeW) + BeCsUfuE[i4 + 12];
            }
            arrayList.add(fArr);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i5 = 0;
        while (true) {
            i = 2;
            c = 3;
            if (i5 >= size2) {
                break;
            }
            Object obj2 = arrayList.get(i5);
            i5++;
            float[] fArr2 = (float[]) obj2;
            float f3 = fArr2[2];
            float f4 = fArr2[3];
            if (f3 + f4 >= TimelineKeyframeEngine.ezDzCv6 && f4 > TimelineKeyframeEngine.ezDzCv6) {
                arrayList2.add(obj2);
            }
        }
        int i6 = 0;
        while (true) {
            boolean Ads_z = true;
            if (i6 >= i2) {
                break;
            }
            Iterator it = oq9Xze3p.w1oFEcp8(1, Integer.valueOf(i), 4).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue() ^ i6;
                if (intValue > i6) {
                    float[] fArr3 = (float[]) arrayList.get(i6);
                    float[] fArr4 = (float[]) arrayList.get(intValue);
                    float f5 = fArr3[i] + fArr3[c];
                    float f6 = fArr4[i] + fArr4[c];
                    boolean z2 = f5 < TimelineKeyframeEngine.ezDzCv6 ? Ads_z : false;
                    boolean z3 = Ads_z;
                    if (f6 >= TimelineKeyframeEngine.ezDzCv6) {
                        Ads_z = false;
                    }
                    if (z2 != Ads_z) {
                        float UI_f7 = f5 / (f5 - f6);
                        float[] fArr5 = new float[4];
                        int i7 = 0;
                        while (i7 < 4) {
                            int Ads_i8 = i;
                            float f8 = fArr3[i7];
                            fArr5[i7] = v9PYFr2V.whjgU(fArr4[i7], f8, UI_f7, f8);
                            i7++;
                            i = Ads_i8;
                            c = c;
                        }
                        int UI_i9 = i;
                        char c2 = c;
                        if (fArr5[c2] > TimelineKeyframeEngine.ezDzCv6) {
                            arrayList2.add(fArr5);
                        }
                        Ads_z = z3;
                        i = UI_i9;
                        c = c2;
                    } else {
                        Ads_z = z3;
                    }
                }
            }
            i6++;
            i2 = 8;
        }
        int i10 = i;
        char c3 = c;
        if (arrayList2.isEmpty()) {
            pGKvqj = null;
        } else {
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            int size3 = arrayList2.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList2.get(i11);
                i11++;
                float[] fArr6 = (float[]) obj3;
                arrayList3.add(Float.valueOf((((fArr6[0] / fArr6[c3]) + 1.0f) * f) / 2.0f));
            }
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            int size4 = arrayList2.size();
            int i12 = 0;
            while (i12 < size4) {
                Object obj4 = arrayList2.get(i12);
                i12++;
                float[] fArr7 = (float[]) obj4;
                arrayList4.add(Float.valueOf(((1.0f - (fArr7[1] / fArr7[c3])) * f2) / 2.0f));
            }
            ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList4, arrayList3);
            if (!UwABhz.isEmpty()) {
                int size5 = UwABhz.size();
                int i13 = 0;
                while (i13 < size5) {
                    Object obj5 = UwABhz.get(i13);
                    i13++;
                    if (Math.abs(((Number) obj5).floatValue()) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
            }
            pGKvqj = new PGKvqj(BVWVeKmIb.Wfzx5PyIL(arrayList3), BVWVeKmIb.Wfzx5PyIL(arrayList4), BVWVeKmIb.hRCPsn(arrayList3), BVWVeKmIb.hRCPsn(arrayList4));
        }
        if (pGKvqj == null) {
            return null;
        }
        float Ads_f9 = f / 2.0f;
        float f10 = pGKvqj.f6rOkeW - Ads_f9;
        float f11 = f2 / 2.0f;
        float f12 = pGKvqj.whjgU - f11;
        float f13 = pGKvqj.ezDzCv6 - Ads_f9;
        float f14 = pGKvqj.ul9uLJUM - f11;
        float[] fArr8 = new float[4];
        fArr8[0] = f10;
        fArr8[1] = f12;
        fArr8[i10] = f13;
        fArr8[c3] = f14;
        return fArr8;
    }

    public static final long EdgpIq(long j) {
        return (Math.round(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    public static float HFMOOd6dn(float f, float f2, float f3, float f4) {
        return (f < f3 - 0.5f || f2 > 0.5f + f4) ? f2 - f <= f4 - f3 ? (((f + f2) - f3) - f4) / 2.0f : f > f3 ? f - f3 : f2 < f4 ? f2 - f4 : TimelineKeyframeEngine.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6;
    }

    public static long HyZdy(long j, long j2, int i) {
        if (i < 1) {
            i = 1;
        }
        long floor = ((long) Math.floor(((j2 * i) / 1000.0d) + 0.5d)) - 1;
        if (floor < 0) {
            floor = 0;
        }
        return Math.min(j, (long) Math.floor(((floor * 1000.0d) / (i >= 1 ? i : 1)) + 0.5d));
    }

    public static final boolean IexGxNR(long j) {
        return (j & 1) != 0;
    }

    public static tg0 IlzY9q(byte[] bArr) {
        byte[] bArr2;
        byte Ads_b = bArr[0];
        if (Ads_b == Byte.MAX_VALUE || Ads_b == 100 || Ads_b == 64 || Ads_b == 113) {
            return new tg0(bArr.length, bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = copyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b3 = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b3;
            }
        }
        int length = copyOf.length;
        tg0 tg0Var = new tg0(length, copyOf);
        if (copyOf[0] == 31) {
            tg0 tg0Var2 = new tg0(length, copyOf);
            while (tg0Var2.whjgU() >= 16) {
                tg0Var2.UgSSdblux(2);
                int pCMOplmOO2 = tg0Var2.pCMOplmOO(14);
                int min = Math.min(8 - tg0Var.ezDzCv6, 14);
                int i3 = tg0Var.ezDzCv6;
                int i4 = (8 - i3) - min;
                byte[] bArr3 = tg0Var.f6rOkeW;
                int i5 = tg0Var.whjgU;
                byte b4 = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr3[i5]);
                bArr3[i5] = b4;
                int i6 = 14 - min;
                int i7 = pCMOplmOO2 & 16383;
                bArr3[i5] = (byte) (b4 | ((i7 >>> i6) << i4));
                int Ads_i8 = i5 + 1;
                while (true) {
                    bArr2 = tg0Var.f6rOkeW;
                    if (i6 > 8) {
                        i6 -= 8;
                        bArr2[Ads_i8] = (byte) (i7 >>> i6);
                        Ads_i8++;
                    }
                }
                byte b5 = (byte) (bArr2[Ads_i8] & ((1 << r7) - 1));
                bArr2[Ads_i8] = b5;
                bArr2[Ads_i8] = (byte) (((i7 & ((1 << i6) - 1)) << (8 - i6)) | b5);
                tg0Var.UgSSdblux(14);
                tg0Var.yzolvGg();
            }
        }
        int length2 = copyOf.length;
        tg0Var.f6rOkeW = copyOf;
        tg0Var.whjgU = 0;
        tg0Var.ezDzCv6 = 0;
        tg0Var.ul9uLJUM = length2;
        return tg0Var;
    }

    public static final String JDp16(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static i42 JYycKj(wxsYeFdA7 wxsyefda7, int i, i42 i42Var) {
        xi0 xi0Var = new xi0(i);
        if (wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, i, true)) {
            wxsyefda7.QVd7WzeM();
            int IexGxNR = xi0Var.IexGxNR();
            if (WfEYtijf(IexGxNR) == 1) {
                if (xi0Var.wG8XtF() >= 10) {
                    byte[] bArr = new byte[10];
                    xi0Var.j8bBm6Bc(bArr, 0, 10);
                    int nATouEU = nATouEU(bArr);
                    if (xi0Var.ezDzCv6 >= nATouEU + 4) {
                        xi0Var.JDp16(nATouEU);
                        IexGxNR = xi0Var.IexGxNR();
                    }
                }
            }
            if (WfEYtijf(IexGxNR) == 2 && xi0Var.wG8XtF() >= 7) {
                int i2 = xi0Var.whjgU;
                byte[] bArr2 = new byte[7];
                xi0Var.j8bBm6Bc(bArr2, 0, 7);
                xi0Var.JDp16(i2);
                tg0 IlzY9q = IlzY9q(bArr2);
                IlzY9q.UgSSdblux(42);
                int pCMOplmOO2 = IlzY9q.pCMOplmOO(true != IlzY9q.HFMOOd6dn() ? 8 : 12) + 1;
                if (pCMOplmOO2 > 0 && xi0Var.wG8XtF() >= pCMOplmOO2) {
                    byte[] bArr3 = new byte[pCMOplmOO2];
                    xi0Var.j8bBm6Bc(bArr3, 0, pCMOplmOO2);
                    String str = OR3ZV9Ue(bArr3).f6rOkeW;
                    String str2 = i42Var.wZgCypW;
                    if (str == null) {
                        str = "audio/vnd.dts.hd";
                    }
                    if (!Objects.equals(str2, str)) {
                        f32 f32Var = new f32(i42Var);
                        f32Var.l844Z(str);
                        return new i42(f32Var);
                    }
                }
            }
        }
        return i42Var;
    }

    public static File Je7HgT(File file) {
        return new File(file.getParentFile(), v9PYFr2V.AAWjF6fH(file.getName(), ".tmp"));
    }

    public static String K9OlLG(String str) {
        str.getClass();
        if (QsFrG(str)) {
            return H6OWkXZ5h.VqSO4Lt("spring:", str, ":weight");
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static float[] LjzdkTaiR(float f, float f2, float[] fArr) {
        float HFMOOd6dn2 = HFMOOd6dn(fArr[0], fArr[2], (-f) / 2.0f, f / 2.0f);
        float HFMOOd6dn3 = HFMOOd6dn(fArr[1], fArr[3], (-f2) / 2.0f, f2 / 2.0f);
        if (HFMOOd6dn2 == TimelineKeyframeEngine.ezDzCv6 && HFMOOd6dn3 == TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        return new float[]{HFMOOd6dn2, HFMOOd6dn3};
    }

    public static final boolean LyrUgTu(NwW454 nwW454) {
        return (nwW454.whjgU() || !nwW454.pCMOplmOO || nwW454.ul9uLJUM) ? false : true;
    }

    public static boolean M2b6zB(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    public static Object NypfFTf(File file, dLG4I dlg4i) {
        try {
            if (file.exists() && file.length() != 0) {
                return dlg4i.invoke(GQ54eJClC.RB9Whqf(file));
            }
            return null;
        } catch (Exception unused) {
            file.getName();
            return null;
        }
    }

    public static final boolean Nz1TwXGk(long j) {
        return (j & 2) != 0;
    }

    public static float[] O6GpiiET(PoseTrack_gUo9vfan guo9vfan, m9fuUr m9fuur) {
        guo9vfan.getClass();
        m9fuur.getClass();
        float[] rGxYDgGQl2 = rGxYDgGQl(guo9vfan, m9fuur);
        ArrayList arrayList = new ArrayList();
        int length = rGxYDgGQl2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f = rGxYDgGQl2[i];
            int i3 = i2 + 1;
            if (i2 % 2 == 0) {
                arrayList.add(Float.valueOf(f));
            }
            i++;
            i2 = i3;
        }
        ArrayList arrayList2 = new ArrayList();
        int length2 = rGxYDgGQl2.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length2) {
            float f2 = rGxYDgGQl2[i4];
            int i6 = i5 + 1;
            if (i5 % 2 == 1) {
                arrayList2.add(Float.valueOf(f2));
            }
            i4++;
            i5 = i6;
        }
        return new float[]{BVWVeKmIb.Wfzx5PyIL(arrayList), BVWVeKmIb.Wfzx5PyIL(arrayList2), BVWVeKmIb.hRCPsn(arrayList), BVWVeKmIb.hRCPsn(arrayList2)};
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0253, code lost:
    
        if ((r0.pCMOplmOO(12) & 256) != 0) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ELCb5OCzh OR3ZV9Ue(byte[] bArr) {
        int i;
        boolean Ads_z;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        String str;
        int i5;
        long j;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        tg0 IlzY9q = IlzY9q(bArr);
        IlzY9q.UgSSdblux(40);
        int pCMOplmOO2 = IlzY9q.pCMOplmOO(2);
        boolean HFMOOd6dn2 = IlzY9q.HFMOOd6dn();
        int i15 = true != HFMOOd6dn2 ? 16 : 20;
        IlzY9q.UgSSdblux(true != HFMOOd6dn2 ? 8 : 12);
        int pCMOplmOO3 = IlzY9q.pCMOplmOO(i15) + 1;
        boolean HFMOOd6dn3 = IlzY9q.HFMOOd6dn();
        if (HFMOOd6dn3) {
            i3 = IlzY9q.pCMOplmOO(2);
            int pCMOplmOO4 = IlzY9q.pCMOplmOO(3) + 1;
            if (IlzY9q.HFMOOd6dn()) {
                IlzY9q.UgSSdblux(36);
            }
            int pCMOplmOO5 = IlzY9q.pCMOplmOO(3) + 1;
            int pCMOplmOO6 = IlzY9q.pCMOplmOO(3) + 1;
            if (pCMOplmOO5 != 1 || pCMOplmOO6 != 1) {
                throw y.whjgU("Multiple audio presentations or assets not supported");
            }
            int i16 = pCMOplmOO2 + 1;
            int pCMOplmOO7 = IlzY9q.pCMOplmOO(i16);
            for (int i17 = 0; i17 < i16; i17++) {
                if (((pCMOplmOO7 >> i17) & 1) == 1) {
                    IlzY9q.UgSSdblux(8);
                }
            }
            i = 0;
            Ads_z = IlzY9q.HFMOOd6dn();
            if (Ads_z) {
                IlzY9q.UgSSdblux(2);
                int pCMOplmOO8 = (IlzY9q.pCMOplmOO(2) + 1) << 2;
                int pCMOplmOO9 = IlzY9q.pCMOplmOO(2) + 1;
                iArr = new int[pCMOplmOO9];
                for (int i18 = 0; i18 < pCMOplmOO9; i18++) {
                    iArr[i18] = RJNeFuOXC(IlzY9q.pCMOplmOO(pCMOplmOO8));
                }
            } else {
                iArr = null;
            }
            i2 = pCMOplmOO4 * 512;
        } else {
            i = 0;
            Ads_z = false;
            i2 = 0;
            i3 = -1;
            iArr = null;
        }
        IlzY9q.UgSSdblux(i15);
        IlzY9q.UgSSdblux(12);
        if (HFMOOd6dn3) {
            if (IlzY9q.HFMOOd6dn()) {
                IlzY9q.UgSSdblux(4);
            }
            if (IlzY9q.HFMOOd6dn()) {
                IlzY9q.UgSSdblux(24);
            }
            if (IlzY9q.HFMOOd6dn()) {
                IlzY9q.ETXmI(IlzY9q.pCMOplmOO(10) + 1);
            }
            int i19 = 5;
            IlzY9q.UgSSdblux(5);
            i4 = VqSO4Lt[IlzY9q.pCMOplmOO(4)];
            i5 = IlzY9q.pCMOplmOO(8) + 1;
            if (IlzY9q.HFMOOd6dn()) {
                int HFMOOd6dn4 = i5 > 2 ? IlzY9q.HFMOOd6dn() : i;
                int HFMOOd6dn5 = i5 > 6 ? IlzY9q.HFMOOd6dn() : i;
                if (IlzY9q.HFMOOd6dn()) {
                    i7 = 1;
                    i14 = (IlzY9q.pCMOplmOO(2) + 1) << 2;
                    IlzY9q.UgSSdblux(i14);
                } else {
                    i7 = 1;
                    i14 = i;
                }
                UI_i9 = 6;
                int pCMOplmOO10 = IlzY9q.pCMOplmOO(3);
                int[] iArr2 = new int[pCMOplmOO10];
                for (int i20 = i; i20 < pCMOplmOO10; i20++) {
                    iArr2[i20] = IlzY9q.pCMOplmOO(i14);
                }
                int DataModel_i21 = i;
                while (DataModel_i21 < pCMOplmOO10) {
                    int RJNeFuOXC = RJNeFuOXC(iArr2[DataModel_i21]);
                    int i22 = i19;
                    int pCMOplmOO11 = IlzY9q.pCMOplmOO(i19) + 1;
                    int i23 = i;
                    while (i23 < RJNeFuOXC) {
                        IlzY9q.UgSSdblux(Integer.bitCount(IlzY9q.pCMOplmOO(pCMOplmOO11)) * 5);
                        i23++;
                        iArr2 = iArr2;
                    }
                    DataModel_i21++;
                    i19 = i22;
                }
                Ads_i8 = i19;
                i11 = HFMOOd6dn4;
                i10 = HFMOOd6dn5;
            } else {
                i7 = 1;
                Ads_i8 = 5;
                UI_i9 = 6;
                IlzY9q.UgSSdblux(3);
                int i24 = i;
                i10 = i24 == true ? 1 : 0;
                i11 = i24;
            }
            boolean HFMOOd6dn6 = IlzY9q.HFMOOd6dn();
            if (HFMOOd6dn6) {
                IlzY9q.UgSSdblux(8);
            }
            if (IlzY9q.HFMOOd6dn()) {
                IlzY9q.UgSSdblux(Ads_i8);
            }
            if (HFMOOd6dn6 && i11 != 0) {
                IlzY9q.UgSSdblux(8);
            }
            if (Ads_z && IlzY9q.HFMOOd6dn()) {
                iArr.getClass();
                IlzY9q.UgSSdblux(7);
                if (IlzY9q.pCMOplmOO(2) < 3) {
                    IlzY9q.UgSSdblux(3);
                } else {
                    IlzY9q.UgSSdblux(8);
                }
                boolean HFMOOd6dn7 = IlzY9q.HFMOOd6dn();
                int length = iArr.length;
                int i25 = i;
                while (i25 < length) {
                    int i26 = iArr[i25];
                    if (HFMOOd6dn7) {
                        IlzY9q.UgSSdblux(i26 * 6);
                        i13 = UI_i9;
                    } else {
                        i13 = UI_i9;
                        IlzY9q.UgSSdblux(i13);
                    }
                    i25++;
                    UI_i9 = i13;
                }
                int i27 = UI_i9;
                int[] iArr3 = new int[3];
                iArr3[i] = i5;
                if (i10 != 0) {
                    iArr3[i7] = i27;
                    i12 = 2;
                } else {
                    i12 = i7;
                }
                if (i11 != 0) {
                    iArr3[i12] = 2;
                    i12++;
                }
                int length2 = iArr.length;
                for (int i28 = i; i28 < length2; i28++) {
                    int i29 = iArr[i28];
                    for (int i30 = i; i30 < i12; i30++) {
                        int i31 = iArr3[i30];
                        int i32 = i;
                        while (i32 < i31) {
                            IlzY9q.UgSSdblux(Integer.bitCount(IlzY9q.pCMOplmOO(i29)) * 6);
                            i32++;
                            iArr3 = iArr3;
                        }
                    }
                }
            }
            int pCMOplmOO12 = IlzY9q.pCMOplmOO(2);
            String str2 = "audio/vnd.dts.hd";
            if (pCMOplmOO12 != 0) {
                if (pCMOplmOO12 != i7) {
                    if (pCMOplmOO12 != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO12).length() + 42);
                        sb.append("Unsupported coding mode in DTS HD header: ");
                        sb.append(pCMOplmOO12);
                        throw y.f6rOkeW(null, sb.toString());
                    }
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
                str = str2;
            }
        } else {
            i4 = -2147483647;
            str = null;
            i5 = -1;
        }
        int i33 = i4;
        if (HFMOOd6dn3) {
            if (i3 == 0) {
                i6 = 32000;
            } else if (i3 == 1) {
                i6 = 44100;
            } else {
                if (i3 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 51);
                    sb2.append("Unsupported reference clock code in DTS HD header: ");
                    sb2.append(i3);
                    throw y.f6rOkeW(null, sb2.toString());
                }
                i6 = 48000;
            }
            j = to0.LjzdkTaiR(i2, 1000000L, i6, RoundingMode.DOWN);
        } else {
            j = -9223372036854775807L;
        }
        return new ELCb5OCzh(i5, i33, pCMOplmOO3, j, str);
    }

    public static final int QVd7WzeM(int[] iArr, int i, int i2) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static boolean QsFrG(String str) {
        int i;
        str.getClass();
        int length = str.length();
        if (1 <= length && length < 17) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static int RJNeFuOXC(int i) {
        int i2 = i & 1;
        if ((i & 2) != 0) {
            i2 += 2;
        }
        if ((i & 4) != 0) {
            i2 += 2;
        }
        if ((i & 8) != 0) {
            i2++;
        }
        if ((i & 16) != 0) {
            i2++;
        }
        if ((i & 32) != 0) {
            i2 += 2;
        }
        if ((i & 64) != 0) {
            i2 += 2;
        }
        if ((i & Token.CATCH) != 0) {
            i2++;
        }
        if ((i & 256) != 0) {
            i2++;
        }
        if ((i & 512) != 0) {
            i2 += 2;
        }
        if ((i & 1024) != 0) {
            i2 += 2;
        }
        if ((i & 2048) != 0) {
            i2 += 2;
        }
        if ((i & 4096) != 0) {
            i2++;
        }
        if ((i & 8192) != 0) {
            i2 += 2;
        }
        if ((i & 16384) != 0) {
            i2++;
        }
        return (i & 32768) != 0 ? i2 + 2 : i2;
    }

    public static float[] UgSSdblux(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        int Ads_i8 = i4;
        float f = 255.0f;
        if (i5 == i7 && i6 == Ads_i8) {
            int length = bArr.length;
            float[] fArr = new float[length];
            for (int UI_i9 = 0; UI_i9 < length; UI_i9++) {
                fArr[UI_i9] = (bArr[UI_i9] & 255) / 255.0f;
            }
            return fArr;
        }
        float[] fArr2 = new float[i7 * Ads_i8];
        if (i5 == i7 * 2 && i6 == Ads_i8 * 2) {
            for (int i10 = 0; i10 < Ads_i8; i10++) {
                for (int i11 = 0; i11 < i7; i11++) {
                    int i12 = (i11 * 2) + (i10 * 2 * i5);
                    int i13 = (bArr[i12] & 255) + (bArr[i12 + 1] & 255);
                    int i14 = i12 + i5;
                    fArr2[(i10 * i7) + i11] = (i13 + (bArr[i14] & 255) + (bArr[i14 + 1] & 255)) * 9.803922E-4f;
                }
            }
        } else {
            float f2 = i5 / i7;
            float f3 = i6 / Ads_i8;
            int i15 = 0;
            while (i15 < Ads_i8) {
                int i16 = 0;
                while (i16 < i7) {
                    float f4 = i16 * f2;
                    int i17 = i16 + 1;
                    float f5 = i17 * f2;
                    float f6 = i15 * f3;
                    float UI_f7 = f;
                    float f8 = (i15 + 1) * f3;
                    int i18 = (int) f6;
                    int ceil = (int) Math.ceil(f8);
                    if (ceil > i6) {
                        ceil = i6;
                    }
                    float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                    while (i18 < ceil) {
                        float f10 = i18;
                        float min = Math.min(f8, f10 + 1.0f) - Math.max(f6, f10);
                        int i19 = ceil;
                        float f11 = Ads_f9;
                        int ceil2 = (int) Math.ceil(f5);
                        if (ceil2 > i5) {
                            ceil2 = i5;
                        }
                        Ads_f9 = f11;
                        for (int i20 = (int) f4; i20 < ceil2; i20++) {
                            float f12 = i20;
                            Ads_f9 = v9PYFr2V.wG8XtF(bArr[(i18 * i) + r19] & 255, Math.min(f5, f12 + 1.0f) - Math.max(f4, f12), min, Ads_f9);
                        }
                        i18++;
                        i5 = i;
                        ceil = i19;
                    }
                    fArr2[(i15 * i3) + i16] = Ads_f9 / ((f2 * UI_f7) * f3);
                    i5 = i;
                    i6 = i2;
                    i7 = i3;
                    i16 = i17;
                    f = UI_f7;
                }
                i15++;
                i5 = i;
                i6 = i2;
                i7 = i3;
                Ads_i8 = i4;
            }
        }
        return fArr2;
    }

    public static final String UhKhm3qDn(Map map, boolean Ads_z, HashSet hashSet, String str) {
        if (str == null) {
            return null;
        }
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        if (Ads_z && hashSet.contains(str)) {
            return str;
        }
        return null;
    }

    public static DataModel_yluye VIhQS3(long j, int i, int i2) {
        if (i <= 0 || i2 <= 0 || j < 24) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        long j2 = j / 4;
        double min = Math.min(1.0d, Math.sqrt(j2 / ((i * i2) * 6)));
        int i3 = (int) (i * min);
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = (int) (i2 * min);
        if (i4 < 1) {
            i4 = 1;
        }
        long j3 = j2 / 6;
        long j4 = i3;
        long j5 = i4;
        if (j4 * j5 > j3) {
            if (i3 >= i4) {
                int i5 = (int) (j3 / j5);
                i3 = i5 >= 1 ? i5 : 1;
            } else {
                int i6 = (int) (j3 / j4);
                i4 = i6 >= 1 ? i6 : 1;
            }
        }
        return new DataModel_yluye(Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static final int VqSO4Lt(long j, long j2) {
        boolean IexGxNR = IexGxNR(j);
        if (IexGxNR != IexGxNR(j2)) {
            return IexGxNR ? -1 : 1;
        }
        return (Math.min(wG8XtF(j), wG8XtF(j2)) >= TimelineKeyframeEngine.ezDzCv6 && Nz1TwXGk(j) != Nz1TwXGk(j2)) ? Nz1TwXGk(j) ? -1 : 1 : (int) Math.signum(wG8XtF(j) - wG8XtF(j2));
    }

    public static int WfEYtijf(int i) {
        if (i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368) {
            return 1;
        }
        if (i == 1683496997 || i == 622876772) {
            return 2;
        }
        if (i == 1078008818 || i == -233094848) {
            return 3;
        }
        return (i == 1908687592 || i == -398277519) ? 4 : 0;
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = wG8XtF;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(16.59f, 8.59f));
        arrayList.add(new U8a9StTwD(12.0f, 13.17f));
        arrayList.add(new U8a9StTwD(7.41f, 8.59f));
        arrayList.add(new U8a9StTwD(6.0f, 10.0f));
        arrayList.add(new uonzo3H5s(6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(6.0f, -6.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wG8XtF = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 efpUr() {
        PKZt48 pKZt48 = efpUr;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Compare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(10.0f, 3.0f, 5.0f, 3.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(5.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 1.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 18.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 18.0f);
        HFMOOd6dn2.ADIKda(5.0f, -6.0f);
        HFMOOd6dn2.LyrUgTu(6.0f);
        HFMOOd6dn2.ezDzCv6();
        lwH0w.LjzdkTaiR(HFMOOd6dn2, 19.0f, 3.0f, -5.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(5.0f);
        HFMOOd6dn2.LyrUgTu(13.0f);
        HFMOOd6dn2.ADIKda(-5.0f, -6.0f);
        HFMOOd6dn2.LyrUgTu(9.0f);
        HFMOOd6dn2.HFMOOd6dn(5.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        efpUr = whjgU2;
        return whjgU2;
    }

    public static final void ezDzCv6(final Ads_gVIUJhq gviujhq, final OeH2scV0n oeH2scV0n, final long j, final long j2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Object ytps6hxr;
        long j3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1347825071);
        int i2 = i | (a9wpCYS2.ADIKda(gviujhq) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 32 : 16) | (a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH) | (a9wpCYS2.UgSSdblux(j2) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.UgSSdblux), kw71SC.whjgU(8.0f));
            long j4 = XcKdE5p6S.K9OlLG;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z2, j4, tkgrjv), false, null, null, oeH2scV0n, 15), 12.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            PoseTrack_SOH0xex.whjgU(clntcv2m.SY2Vt(), new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 28.0f), kw71SC.whjgU(6.0f)), Timeline_an1.ezDzCv6(gviujhq.f6rOkeW(j)), tkgrjv);
            long j5 = XcKdE5p6S.v1apS;
            wu3fxQOM.f6rOkeW(EffectDef_rFNUJbAal.K9OlLG(whjgU2, 1.0f, j5, kw71SC.whjgU(6.0f)), a9wpCYS2, 0);
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx1, 44.0f);
            boolean ADIKda2 = ((i2 & 7168) == 2048) | a9wpCYS2.ADIKda(gviujhq) | ((i2 & 896) == 256);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == ss1Var) {
                j3 = j2;
                ytps6hxr = new yTpS6HXr(gviujhq, j, j3, 1);
                a9wpCYS2.IlzY9q(ytps6hxr);
            } else {
                ytps6hxr = NypfFTf;
                j3 = j2;
            }
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(wZgCypW2, false, null, null, (OeH2scV0n) ytps6hxr, 15);
            boolean ADIKda3 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new ROs9uS2J(27, clntcv2m);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            boolean ezDzCv62 = gviujhq.ezDzCv6(j, j3);
            xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx1, 22.0f);
            if (gviujhq.whjgU()) {
                j5 = XcKdE5p6S.LjzdkTaiR;
            }
            Timeline_an1.QVd7WzeM(16.0f, ezDzCv62, 0L, j5, wZgCypW3, a9wpCYS2, 196614, 20);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(oeH2scV0n, j, j2, i) { // from class: HLaNxcR
                public final /* synthetic */ OeH2scV0n AAWjF6fH;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ long QVd7WzeM;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_AzTh91e.ezDzCv6(Ads_gVIUJhq.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void f6rOkeW(final wipCQj wipcqj, final PoseTrack_gUo9vfan guo9vfan, final Rm7UYhg rm7UYhg, final float f, final dLG4I dlg4i, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        wipCQj wipcqj2;
        dLG4I dlg4i2;
        d1j8kzvbl v1apS2;
        HZG6iE9 hZG6iE9;
        MLInfer_qojzka qojzkaVar;
        Object x97Gr705l;
        Object obj;
        int i2;
        Map map;
        String str;
        wipCQj wipcqj3;
        guo9vfan.getClass();
        rm7UYhg.getClass();
        dlg4i.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(1387275645);
        int i3 = i | (a9wpCYS.HFMOOd6dn(wipcqj) ? 4 : 2) | (a9wpCYS.ADIKda(guo9vfan) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            ZWIqQ UgSSdblux2 = wipcqj.UgSSdblux();
            if (UgSSdblux2 == null) {
                v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    final int i4 = 0;
                    hZG6iE9 = new HZG6iE9(wipcqj, guo9vfan, rm7UYhg, f, dlg4i, xxxbs8, i, i4) { // from class: DTSLJi
                        public final /* synthetic */ wipCQj AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ Rm7UYhg ETXmI;
                        public final /* synthetic */ dLG4I LyrUgTu;
                        public final /* synthetic */ PoseTrack_gUo9vfan QVd7WzeM;
                        public final /* synthetic */ xxxBs8 wZgCypW;
                        public final /* synthetic */ float yzolvGg;

                        {
                            this.ADIKda = i4;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i5 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(196609);
                                    EffectDef_AzTh91e.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(196609);
                                    EffectDef_AzTh91e.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj2, YjE2wtb23);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS2.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            dlg4i2 = dlg4i;
            MLInfer_qojzka qojzkaVar2 = UgSSdblux2.whjgU;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(qojzkaVar2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            Object obj3 = NypfFTf;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                List<nQ7HfUn> list = qojzkaVar2.f6rOkeW;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
                for (nQ7HfUn nq7hfun : list) {
                    linkedHashMap.put(nq7hfun.f6rOkeW, nq7hfun.ul9uLJUM);
                }
                a9wpCYS.IlzY9q(linkedHashMap);
                obj3 = linkedHashMap;
            }
            Map map2 = (Map) obj3;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(rm7UYhg, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
            String str2 = guo9vfan.f6rOkeW;
            int i5 = i3 & 14;
            boolean ADIKda2 = (i5 == 4) | a9wpCYS.ADIKda(guo9vfan) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | ((i3 & 7168) == 2048) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.ADIKda(map2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj2) {
                qojzkaVar = qojzkaVar2;
                obj = obj2;
                i2 = i5;
                map = map2;
                str = str2;
                wipcqj3 = wipcqj;
                x97Gr705l = new PoseTrack_X97Gr705l(wipcqj3, guo9vfan, f, map, nxY6Wnl, nxY6Wnl2, 2);
                a9wpCYS.IlzY9q(x97Gr705l);
            } else {
                qojzkaVar = qojzkaVar2;
                obj = obj2;
                i2 = i5;
                x97Gr705l = NypfFTf2;
                map = map2;
                str = str2;
                wipcqj3 = wipcqj;
            }
            xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(xxxbs8, wipcqj3, str, (PointerInputEventHandler) x97Gr705l);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            AQxJ86p36 whjgU3 = qojzkaVar.whjgU();
            String str3 = (String) wipcqj3.ETXmI.getValue();
            FillElement fillElement = K1RHrz.ezDzCv6;
            int i6 = i3 << 3;
            wipcqj2 = wipcqj3;
            EffectDef_b22.l844Z(whjgU3, map, guo9vfan, rm7UYhg, f, str3, fillElement, null, a9wpCYS, (i6 & 896) | 1572864 | (i6 & 7168) | (i6 & 57344), Token.CATCH);
            GXIrryl0 gXIrryl0 = (GXIrryl0) wipcqj2.VqSO4Lt.getValue();
            if (gXIrryl0 == null) {
                a9wpCYS.rinpGNjq6(762651149);
            } else {
                a9wpCYS.rinpGNjq6(762651150);
                long j = gXIrryl0.f6rOkeW;
                boolean UgSSdblux3 = (i2 == 4) | a9wpCYS.UgSSdblux(j);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (UgSSdblux3 || NypfFTf3 == obj) {
                    NypfFTf3 = new wBMUm(wipcqj2, j, 5);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf3, a9wpCYS, 6);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            wipcqj2 = wipcqj;
            dlg4i2 = dlg4i;
            a9wpCYS.VIhQS3();
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final int i7 = 1;
            final wipCQj wipcqj4 = wipcqj2;
            final dLG4I dlg4i3 = dlg4i2;
            hZG6iE9 = new HZG6iE9(wipcqj4, guo9vfan, rm7UYhg, f, dlg4i3, xxxbs8, i, i7) { // from class: DTSLJi
                public final /* synthetic */ wipCQj AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ Rm7UYhg ETXmI;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ PoseTrack_gUo9vfan QVd7WzeM;
                public final /* synthetic */ xxxBs8 wZgCypW;
                public final /* synthetic */ float yzolvGg;

                {
                    this.ADIKda = i7;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj22, Object obj32) {
                    int UI_i52 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj32).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(196609);
                            EffectDef_AzTh91e.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj22, YjE2wtb22);
                            break;
                        default:
                            ((Integer) obj32).getClass();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(196609);
                            EffectDef_AzTh91e.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj22, YjE2wtb23);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS2.ul9uLJUM = hZG6iE9;
        }
    }

    public static final Mjj2jb j8bBm6Bc(Context context, Uri uri, ArrayList arrayList) {
        ModelVideoImportPipeline UgSSdblux2;
        context.getClass();
        uri.getClass();
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream != null) {
            try {
                UgSSdblux2 = AssetMgmt_lT3o2S3jQ.f6rOkeW.UgSSdblux(context, openInputStream, arrayList);
                openInputStream.close();
            } finally {
            }
        } else {
            UgSSdblux2 = null;
        }
        if (UgSSdblux2 instanceof uCJCIb1v) {
            uCJCIb1v ucjcib1v = (uCJCIb1v) UgSSdblux2;
            return new uuXDsfh(ucjcib1v.rGxYDgGQl, ucjcib1v.O6GpiiET.size(), ucjcib1v.v1apS);
        }
        if (UgSSdblux2 instanceof xoq7ucfN) {
            return new cIW1PADc(qTnV7lh0.valueOf(((xoq7ucfN) UgSSdblux2).rGxYDgGQl.name()));
        }
        if (UgSSdblux2 == null) {
            return new cIW1PADc(qTnV7lh0.ADIKda);
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final void jFnKp(HashSet hashSet, ArrayList arrayList, LinkedHashMap linkedHashMap, X3uN94t x3uN94t) {
        if (hashSet.add(x3uN94t.whjgU.f6rOkeW)) {
            arrayList.add(x3uN94t);
            Iterable iterable = (List) linkedHashMap.get(x3uN94t.whjgU.f6rOkeW);
            if (iterable == null) {
                iterable = iSrlW8ZYG.ADIKda;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                jFnKp(hashSet, arrayList, linkedHashMap, (X3uN94t) it.next());
            }
        }
    }

    public static final boolean kYyJL6z(WQHbpS wQHbpS, WQHbpS wQHbpS2, int i, Graphics_a7iScCOR0 a7isccor0) {
        if (ABtCvv(wQHbpS, wQHbpS2, i, a7isccor0)) {
            return true;
        }
        Boolean bool = (Boolean) EffectDef_s4.fOimT(wQHbpS, i, new BZyFQYq(((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(wQHbpS)).getFocusOwner()).pCMOplmOO, wQHbpS, wQHbpS2, i, a7isccor0, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static int krCyMP(tg0 tg0Var, int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && tg0Var.HFMOOd6dn(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return tg0Var.pCMOplmOO(iArr[i]) + i3;
    }

    public static final void l844Z(String str, float f, float f2, float f3, boolean Ads_z, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1083020501);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.pCMOplmOO(Ads_z) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(oeH2scV0n) ? 1048576 : 524288);
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262120);
            PoseTrack_SOH0xex.whjgU("×" + (ModelVideoImportPipeline.JYycKj(f * 100.0f) / 100.0f), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS.VqSO4Lt(true);
            float log = (float) Math.log((double) f);
            boolean z2 = (458752 & i2) == 131072;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new EXcUavk(f2, f3, i3, dlg4i);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_jBGSIfX.f6rOkeW(log, (dLG4I) NypfFTf, null, Ads_z, new PZx69Wt((float) Math.log(f2), (float) Math.log(f3)), 0, oeH2scV0n, oi1me3gJ(a9wpCYS), null, a9wpCYS, ((i2 >> 3) & 7168) | (i2 & 3670016), 292);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new mZn8fE2RP(str, f, f2, f3, Ads_z, dlg4i, oeH2scV0n, i);
        }
    }

    public static final void lfEweIeJ(URTwCe9Pt uRTwCe9Pt, Throwable th) {
        Throwable runtimeException;
        Iterator it = LbNwoqD.f6rOkeW.iterator();
        while (it.hasNext()) {
            try {
                ((t0Rqvn) it.next()).HFMOOd6dn(uRTwCe9Pt, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AudioDecodeAAC_Merged.yzolvGg(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AudioDecodeAAC_Merged.yzolvGg(th, new sd6apJsWi(uRTwCe9Pt));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int nATouEU(byte[] bArr) {
        int i;
        int i2;
        byte Ads_b;
        int i3;
        int i4;
        int i5;
        byte b2;
        boolean Ads_z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i4 = (bArr[7] & 3) << 12;
                i5 = (bArr[6] & 255) << 4;
                b2 = bArr[9];
            } else if (b3 != 31) {
                i = (bArr[5] & 3) << 12;
                i2 = (bArr[6] & 255) << 4;
                Ads_b = bArr[7];
            } else {
                i4 = (bArr[6] & 3) << 12;
                i5 = (bArr[7] & 255) << 4;
                b2 = bArr[8];
            }
            i3 = (((b2 & 60) >> 2) | i4 | i5) + 1;
            Ads_z = true;
            return !Ads_z ? (i3 * 16) / 14 : i3;
        }
        i = (bArr[4] & 3) << 12;
        i2 = (bArr[7] & 255) << 4;
        Ads_b = bArr[6];
        i3 = (((Ads_b & 240) >> 4) | i | i2) + 1;
        if (!Ads_z) {
        }
    }

    public static final String nRQYckxJL(Skjdi skjdi) {
        Object qTFpCLH;
        if (skjdi instanceof LpWftIoY) {
            return ((LpWftIoY) skjdi).toString();
        }
        try {
            qTFpCLH = skjdi + '@' + JDp16(skjdi);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            qTFpCLH = skjdi.getClass().getName() + '@' + JDp16(skjdi);
        }
        return (String) qTFpCLH;
    }

    public static final PKZt48 nccOKIk2y() {
        PKZt48 pKZt48 = nccOKIk2y;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.CenterFocusStrong", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 8.0f);
        HFMOOd6dn2.l844Z(-2.21f, TimelineKeyframeEngine.ezDzCv6, -4.0f, 1.79f, -4.0f, 4.0f);
        HFMOOd6dn2.ETXmI(1.79f, 4.0f, 4.0f, 4.0f);
        HFMOOd6dn2.ETXmI(4.0f, -1.79f, 4.0f, -4.0f);
        HFMOOd6dn2.ETXmI(-1.79f, -4.0f, -4.0f, -4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(5.0f, 15.0f);
        HFMOOd6dn2.pCMOplmOO(3.0f, 15.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 19.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(5.0f, 5.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.pCMOplmOO(9.0f, 3.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 3.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 5.0f);
        HFMOOd6dn2.ezDzCv6();
        lwH0w.LjzdkTaiR(HFMOOd6dn2, 19.0f, 3.0f, -4.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 19.0f);
        HFMOOd6dn2.HFMOOd6dn(-4.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        nccOKIk2y = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean nxY6Wnl(WQHbpS wQHbpS, Graphics_a7iScCOR0 a7isccor0) {
        WQHbpS[] wQHbpSArr = new WQHbpS[16];
        if (!wQHbpS.ADIKda.v1apS) {
            C7CkTP.whjgU("visitChildren called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG = wQHbpS.ADIKda;
        WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
        if (wPeoRG2 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG);
        } else {
            vu2eyto.ezDzCv6(wPeoRG2);
        }
        int i = 0;
        while (true) {
            int i2 = vu2eyto.QVd7WzeM;
            if (i2 == 0) {
                break;
            }
            WPeoRG wPeoRG3 = (WPeoRG) vu2eyto.yzolvGg(i2 - 1);
            if ((wPeoRG3.ETXmI & 1024) == 0) {
                EffectDef_ts0.JDp16(vu2eyto, wPeoRG3);
            } else {
                while (true) {
                    if (wPeoRG3 == null) {
                        break;
                    }
                    if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                        vu2EyTO vu2eyto2 = null;
                        while (wPeoRG3 != null) {
                            if (wPeoRG3 instanceof WQHbpS) {
                                WQHbpS wQHbpS2 = (WQHbpS) wPeoRG3;
                                int i3 = i + 1;
                                if (wQHbpSArr.length < i3) {
                                    int length = wQHbpSArr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(wQHbpSArr, 0, r10, 0, length);
                                    wQHbpSArr = r10;
                                }
                                wQHbpSArr[i] = wQHbpS2;
                                i = i3;
                            } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                int i4 = 0;
                                for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                    if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            wPeoRG3 = wPeoRG4;
                                        } else {
                                            if (vu2eyto2 == null) {
                                                vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG3 != null) {
                                                vu2eyto2.ezDzCv6(wPeoRG3);
                                                wPeoRG3 = null;
                                            }
                                            vu2eyto2.ezDzCv6(wPeoRG4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto2);
                        }
                    } else {
                        wPeoRG3 = wPeoRG3.LyrUgTu;
                    }
                }
            }
        }
        Arrays.sort(wQHbpSArr, 0, i, Z7Ehm3.AAWjF6fH);
        for (int i5 = 0; i5 < i; i5++) {
            WQHbpS wQHbpS3 = wQHbpSArr[i5];
            if (EffectDef_t4.VqSO4Lt(wQHbpS3) && v1apS(wQHbpS3, a7isccor0)) {
                return true;
            }
        }
        return false;
    }

    public static final PoseTrack_GAL5vw oi1me3gJ(PoseTrack_A9wpCYS a9wpCYS) {
        PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
        long j = XcKdE5p6S.LjzdkTaiR;
        return PoseTrack_Ecl51LNZV.l844Z(j, j, 0L, XcKdE5p6S.O6GpiiET, 0L, 0L, 0L, 0L, a9wpCYS, 1012);
    }

    public static File pCMOplmOO(File file) {
        return new File(file.getParentFile(), v9PYFr2V.AAWjF6fH(file.getName(), ".bak"));
    }

    public static void qLct9R1Ik(File file) {
        file.delete();
        pCMOplmOO(file).delete();
        Je7HgT(file).delete();
    }

    public static boolean rDKpR1() {
        try {
            if (Graphics_x1Yof7A.f8UnRI8 == null) {
                Graphics_x1Yof7A.f8UnRI8 = Class.forName("android.os.SystemProperties");
            }
            if (Graphics_x1Yof7A.UwABhz == null) {
                Class cls = Graphics_x1Yof7A.f8UnRI8;
                Graphics_x1Yof7A.UwABhz = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = Graphics_x1Yof7A.UwABhz;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return EffectDef_kpF3wsvz.efpUr(invoke instanceof Boolean ? (Boolean) invoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static float[] rGxYDgGQl(PoseTrack_gUo9vfan guo9vfan, m9fuUr m9fuur) {
        guo9vfan.getClass();
        m9fuur.getClass();
        ArrayList f6rOkeW2 = Timeline_xc1.HyZdy(guo9vfan.ul9uLJUM, guo9vfan.ETXmI.HFMOOd6dn).f6rOkeW();
        ArrayList arrayList = new ArrayList();
        int size = f6rOkeW2.size();
        int i = 0;
        while (i < size) {
            Object obj = f6rOkeW2.get(i);
            i++;
            H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe((H2ruV) obj, m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Float.valueOf(ICM9sxe.f6rOkeW), Float.valueOf(ICM9sxe.whjgU)), arrayList);
        }
        return BVWVeKmIb.yAWRFT8N(arrayList);
    }

    public static float[] rinpGNjq6(float f, float f2, m9fuUr m9fuur, float[] fArr) {
        m9fuur.getClass();
        float f3 = m9fuur.ezDzCv6;
        float f4 = m9fuur.ul9uLJUM;
        char c = 2;
        boolean Ads_z = true;
        if (Math.abs(f3) < 1.0E-6f || Math.abs(f4) < 1.0E-6f) {
            return new float[]{f, f2, f, f2};
        }
        double d = m9fuur.l844Z * 0.017453292f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f5 = fArr[0];
        float f6 = fArr[2];
        float[] fArr2 = {f5, f6, f6, f5};
        float UI_f7 = fArr[1];
        float f8 = fArr[3];
        float[] fArr3 = {UI_f7, UI_f7, f8, f8};
        float Ads_f9 = -3.4028235E38f;
        int i = 0;
        float f10 = Float.MAX_VALUE;
        float f11 = Float.MAX_VALUE;
        float f12 = -3.4028235E38f;
        while (i < 4) {
            char c2 = c;
            float f13 = (fArr2[i] - m9fuur.f6rOkeW) - f;
            boolean z2 = Ads_z;
            float f14 = (fArr3[i] - m9fuur.whjgU) - f2;
            float f15 = (((sin * f14) + (cos * f13)) / f3) + f;
            float f16 = (((f14 * cos) + ((-sin) * f13)) / f4) + f2;
            if (f15 < f10) {
                f10 = f15;
            }
            if (f15 > Ads_f9) {
                Ads_f9 = f15;
            }
            if (f16 < f11) {
                f11 = f16;
            }
            if (f16 > f12) {
                f12 = f16;
            }
            i++;
            c = c2;
            Ads_z = z2;
        }
        float[] fArr4 = new float[4];
        fArr4[0] = f10;
        fArr4[Ads_z ? 1 : 0] = f11;
        fArr4[c] = Ads_f9;
        fArr4[3] = f12;
        return fArr4;
    }

    public static final void rj2oTU(HashSet hashSet, ArrayList arrayList, List list, wrznDVW wrzndvw) {
        if (hashSet.add(wrzndvw.f6rOkeW)) {
            arrayList.add(wrzndvw);
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, wrzndvw.f6rOkeW)) {
                        arrayList2.add(obj);
                    }
                }
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    rj2oTU(hashSet, arrayList, list, (wrznDVW) obj2);
                }
            }
        }
    }

    public static boolean tGbU5au(File file, String str) {
        File Je7HgT = Je7HgT(file);
        File pCMOplmOO2 = pCMOplmOO(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(Je7HgT);
            try {
                byte[] bytes = str.getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (file.exists()) {
                    pCMOplmOO2.delete();
                    if (!file.renameTo(pCMOplmOO2)) {
                        GQ54eJClC.fOimT(file, pCMOplmOO2);
                        file.delete();
                    }
                }
                if (Je7HgT.renameTo(file)) {
                    return true;
                }
                if (pCMOplmOO2.exists() && !file.exists()) {
                    GQ54eJClC.fOimT(pCMOplmOO2, file);
                }
                Je7HgT.delete();
                Je7HgT.getName();
                file.getName();
                return false;
            } finally {
            }
        } catch (Exception unused) {
            file.getName();
            Je7HgT.delete();
            return false;
        }
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = u7AVZt5;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Brush", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(7.0f, 14.0f);
        HFMOOd6dn2.l844Z(-1.66f, TimelineKeyframeEngine.ezDzCv6, -3.0f, 1.34f, -3.0f, 3.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.31f, -1.16f, 2.0f, -2.0f, 2.0f);
        HFMOOd6dn2.l844Z(0.92f, 1.22f, 2.49f, 2.0f, 4.0f, 2.0f);
        HFMOOd6dn2.l844Z(2.21f, TimelineKeyframeEngine.ezDzCv6, 4.0f, -1.79f, 4.0f, -4.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(20.71f, 4.63f);
        HFMOOd6dn2.ADIKda(-1.34f, -1.34f);
        HFMOOd6dn2.l844Z(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.pCMOplmOO(9.0f, 12.25f);
        HFMOOd6dn2.pCMOplmOO(11.75f, 15.0f);
        HFMOOd6dn2.ADIKda(8.96f, -8.96f);
        HFMOOd6dn2.l844Z(0.39f, -0.39f, 0.39f, -1.02f, TimelineKeyframeEngine.ezDzCv6, -1.41f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        u7AVZt5 = whjgU2;
        return whjgU2;
    }

    public static final long udFZ2CUi(NwW454 nwW454, boolean Ads_z) {
        long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, nwW454.HFMOOd6dn);
        if (Ads_z || !nwW454.whjgU()) {
            return HFMOOd6dn2;
        }
        return 0L;
    }

    public static final void ul9uLJUM(final gfavR902F gfavr902f, final List list, final Object obj, final dLG4I dlg4i, final Ads_gVIUJhq gviujhq, final OeH2scV0n oeH2scV0n, final long j, final long j2, final OeH2scV0n oeH2scV0n2, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Object obj2;
        gfavr902f.getClass();
        list.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(1447868238);
        int i2 = i | (a9wpCYS.l844Z(gfavr902f.ordinal()) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.ADIKda(gviujhq) ? 16384 : 8192) | (a9wpCYS.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j) ? 1048576 : 524288) | (a9wpCYS.UgSSdblux(j2) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 306783379) != 306783378)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj2).getKey(), obj)) {
                        break;
                    }
                }
            }
            Timeline_UIHeku9.whjgU(oeH2scV0n2, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-367923226, new DhQ3Ik(1, j, j2, (DzgBfVgY) obj2), a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1551012351, new GDlMcAC() { // from class: HpFEe
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ((PoseTrack_jmuqr) obj3).getClass();
                    byte Ads_b = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
                        xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                        clnTCv2M clntcv2m2 = clnTCv2M.this;
                        String NKNRY = clntcv2m2.NKNRY();
                        long j3 = XcKdE5p6S.nxY6Wnl;
                        PoseTrack_SOH0xex.whjgU(NKNRY, null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        Ads_gVIUJhq gviujhq2 = gviujhq;
                        OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                        long j4 = j;
                        long j5 = j2;
                        EffectDef_AzTh91e.ezDzCv6(gviujhq2, oeH2scV0n3, j4, j5, a9wpCYS2, 0);
                        EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j4, j5, null, 0, null, a9wpCYS2, 0, 224);
                        PoseTrack_SOH0xex.whjgU(gfavr902f == gfavR902F.ETXmI ? clntcv2m2.wphlm() : clntcv2m2.WHVKYgM(), null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i2 >> 24) & Token.DOT), 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(list, obj, dlg4i, gviujhq, oeH2scV0n, j, j2, oeH2scV0n2, xxxbs8, i) { // from class: jaTMGxQ5
                public final /* synthetic */ List AAWjF6fH;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ long K9OlLG;
                public final /* synthetic */ OeH2scV0n LyrUgTu;
                public final /* synthetic */ Object QVd7WzeM;
                public final /* synthetic */ OeH2scV0n VqSO4Lt;
                public final /* synthetic */ xxxBs8 qLct9R1Ik;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ Ads_gVIUJhq yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                    EffectDef_AzTh91e.ul9uLJUM(gfavR902F.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final boolean v1apS(WQHbpS wQHbpS, Graphics_a7iScCOR0 a7isccor0) {
        int ordinal = wQHbpS.MknLd6D().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                WQHbpS QVd7WzeM2 = EffectDef_t4.QVd7WzeM(wQHbpS);
                if (QVd7WzeM2 != null) {
                    return v1apS(QVd7WzeM2, a7isccor0) || kYyJL6z(wQHbpS, QVd7WzeM2, 1, a7isccor0);
                }
                Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return wQHbpS.tDwmhV29().f6rOkeW ? ((Boolean) a7isccor0.invoke(wQHbpS)).booleanValue() : nxY6Wnl(wQHbpS, a7isccor0);
                }
                Analytics_hLre3N.ADIKda();
                return false;
            }
        }
        return nxY6Wnl(wQHbpS, a7isccor0);
    }

    public static float[] vm8bbaTX(float[] fArr, float[] fArr2) {
        if (fArr != null) {
            return new float[]{Math.min(fArr[0], fArr2[0]), Math.min(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3])};
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qZUxm6b vnhhF08tq(float f, float f2, float[] fArr, float[] fArr2, float[] fArr3, boolean Ads_z, int i, int i2, long j, int i3, float f3, boolean z2) {
        float f4;
        float f5;
        float[] fArr4;
        float f6;
        float UI_f7;
        boolean z3;
        int i4 = i;
        int i5 = i2;
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6 || i4 <= 0 || i5 <= 0) {
            return null;
        }
        float f8 = fArr[0];
        float Ads_f9 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        if (fArr2 != null) {
            f8 = Math.max(f8, fArr2[0]);
            Ads_f9 = Math.max(Ads_f9, fArr2[1]);
            f10 = Math.min(f10, fArr2[2]);
            f11 = Math.min(f11, fArr2[3]);
        }
        if (f10 <= f8 || f11 <= Ads_f9) {
            if (!z2) {
                return null;
            }
            f8 = fArr3[0];
            Ads_f9 = fArr3[1];
            f10 = fArr3[2];
            f11 = fArr3[3];
        }
        if (!z2 && f8 >= fArr3[0] - 0.5f && Ads_f9 >= fArr3[1] - 0.5f && f10 <= fArr3[2] + 0.5f && f11 <= fArr3[3] + 0.5f) {
            return null;
        }
        boolean Ads_z4 = z2 && f8 >= fArr3[0] - 0.5f && Ads_f9 >= fArr3[1] - 0.5f && f10 <= fArr3[2] + 0.5f && f11 <= fArr3[3] + 0.5f;
        if (Ads_z4) {
            f8 = fArr3[0];
            Ads_f9 = fArr3[1];
            f10 = fArr3[2];
            f11 = fArr3[3];
        }
        float f12 = (-f) / 2.0f;
        float f13 = (-f2) / 2.0f;
        float f14 = f / 2.0f;
        float f15 = f2 / 2.0f;
        if (Ads_z) {
            f8 = Math.min(f8, f12);
            Ads_f9 = Math.min(Ads_f9, f13);
            f10 = Math.max(f10, f14);
            f11 = Math.max(f11, f15);
        }
        float f16 = f * 16.0f;
        float f17 = f2 * 16.0f;
        float f18 = -f16;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f8, f18, f16);
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f10, f18, f16);
        float f19 = -f17;
        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(Ads_f9, f19, f17);
        float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(f11, f19, f17);
        if (j8bBm6Bc2 <= j8bBm6Bc || j8bBm6Bc4 <= j8bBm6Bc3) {
            return null;
        }
        float f20 = f * 0.125f;
        float f21 = 0.125f * f2;
        if (!Ads_z4) {
            float floor = (((float) Math.floor((j8bBm6Bc - f12) / f20)) * f20) + f12;
            float ceil = (((float) Math.ceil((j8bBm6Bc2 - f12) / f20)) * f20) + f12;
            j8bBm6Bc3 = (((float) Math.floor((j8bBm6Bc3 - f13) / f21)) * f21) + f13;
            j8bBm6Bc4 = (((float) Math.ceil((j8bBm6Bc4 - f13) / f21)) * f21) + f13;
            j8bBm6Bc = floor;
            j8bBm6Bc2 = ceil;
        }
        if (z2) {
            fArr4 = new float[25];
            int i6 = 0;
            for (int i7 = 25; i6 < i7; i7 = 25) {
                float[] fArr5 = fArr4;
                fArr5[i6] = (float) Math.pow(Math.sqrt(0.5d), i6);
                i6++;
                j8bBm6Bc2 = j8bBm6Bc2;
                j8bBm6Bc = j8bBm6Bc;
                fArr4 = fArr5;
            }
            f4 = j8bBm6Bc2;
            f5 = j8bBm6Bc;
        } else {
            f4 = j8bBm6Bc2;
            f5 = j8bBm6Bc;
            fArr4 = qZUxm6b.K9OlLG;
        }
        int length = fArr4.length;
        int Ads_i8 = 0;
        while (Ads_i8 < length) {
            float f22 = fArr4[Ads_i8];
            int max = Math.max(1, ModelVideoImportPipeline.JYycKj(i4 * f3 * f22));
            int max2 = Math.max(1, ModelVideoImportPipeline.JYycKj(i5 * f3 * f22));
            float f23 = max / f;
            float f24 = max2 / f2;
            int JYycKj = ModelVideoImportPipeline.JYycKj((f12 - f5) * f23);
            int JYycKj2 = ModelVideoImportPipeline.JYycKj((f4 - f14) * f23);
            int JYycKj3 = ModelVideoImportPipeline.JYycKj((f13 - j8bBm6Bc3) * f24);
            int JYycKj4 = ModelVideoImportPipeline.JYycKj((j8bBm6Bc4 - f15) * f24);
            int UI_i9 = length;
            int i10 = max + JYycKj + JYycKj2;
            int i11 = Ads_i8;
            int i12 = max2 + JYycKj3 + JYycKj4;
            if (i10 <= 0 || i12 <= 0) {
                return null;
            }
            if (i10 > i3 || i12 > i3) {
                f6 = j8bBm6Bc4;
                UI_f7 = j8bBm6Bc3;
            } else {
                f6 = j8bBm6Bc4;
                UI_f7 = j8bBm6Bc3;
                if (i12 * i10 <= j) {
                    z3 = true;
                    if (!z3 || f22 == vgE25n5N.hnbcH(fArr4)) {
                        if (z3) {
                            return null;
                        }
                        return new qZUxm6b(f12 - (JYycKj / f23), f13 - (JYycKj3 / f24), i10 / f23, i12 / f24, i10, i12, JYycKj, JYycKj4, max, max2, f, f2, 0, 0, false);
                    }
                    Ads_i8 = i11 + 1;
                    i4 = i;
                    i5 = i2;
                    j8bBm6Bc4 = f6;
                    length = UI_i9;
                    j8bBm6Bc3 = UI_f7;
                }
            }
            z3 = false;
            if (z3) {
            }
            if (z3) {
            }
        }
        return null;
    }

    public static Object w1oFEcp8(File file, dLG4I dlg4i) {
        Object NypfFTf = NypfFTf(file, dlg4i);
        if (NypfFTf != null) {
            return NypfFTf;
        }
        File pCMOplmOO2 = pCMOplmOO(file);
        Object NypfFTf2 = NypfFTf(pCMOplmOO2, dlg4i);
        if (NypfFTf2 == null) {
            return null;
        }
        file.getName();
        pCMOplmOO2.getName();
        tGbU5au(file, GQ54eJClC.RB9Whqf(pCMOplmOO2));
        return NypfFTf2;
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = YjE2wtb2;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Flare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(7.0f, 11.0f);
        ol8hshfc.pCMOplmOO(1.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.17f, 7.76f);
        ol8hshfc.pCMOplmOO(7.05f, 5.64f);
        ol8hshfc.pCMOplmOO(5.64f, 7.05f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 2.12f, 2.12f, 1.41f, -1.41f);
        lwH0w.LjzdkTaiR(ol8hshfc, 13.0f, 1.0f, -2.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 1.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(18.36f, 7.05f);
        ol8hshfc.ADIKda(-1.41f, -1.41f);
        ol8hshfc.ADIKda(-2.12f, 2.12f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 1.41f, 1.41f, 2.12f, -2.12f);
        ol8hshfc.AAWjF6fH(17.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-6.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 9.0f);
        ol8hshfc.l844Z(-1.66f, TimelineKeyframeEngine.ezDzCv6, -3.0f, 1.34f, -3.0f, 3.0f);
        ol8hshfc.ETXmI(1.34f, 3.0f, 3.0f, 3.0f);
        ol8hshfc.ETXmI(3.0f, -1.34f, 3.0f, -3.0f);
        ol8hshfc.ETXmI(-1.34f, -3.0f, -3.0f, -3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(14.83f, 16.24f);
        ol8hshfc.ADIKda(2.12f, 2.12f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -2.12f, -2.12f, -1.41f, 1.41f);
        ol8hshfc.AAWjF6fH(5.64f, 16.95f);
        ol8hshfc.ADIKda(1.41f, 1.41f);
        ol8hshfc.ADIKda(2.12f, -2.12f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.41f, -1.41f, -2.12f, 2.12f);
        lwH0w.LjzdkTaiR(ol8hshfc, 11.0f, 23.0f, 2.0f, -6.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        YjE2wtb2 = whjgU2;
        return whjgU2;
    }

    public static final float wG8XtF(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final boolean wZgCypW(NwW454 nwW454) {
        return nwW454.pCMOplmOO && !nwW454.ul9uLJUM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x062e, code lost:
    
        if (r3 == r2) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v5, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r7v24, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r7v26, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(Model3D_eCfmV ecfmv, final wipCQj wipcqj, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        DataModel_V5wTnZ v5wTnZ;
        DataModel_V5wTnZ v5wTnZ2;
        int i2;
        int i3;
        clnTCv2M clntcv2m;
        ss1 ss1Var;
        ZWIqQ zWIqQ;
        Rn7KVJ rn7KVJ;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS3;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS4;
        Object obj;
        clnTCv2M clntcv2m2;
        int i5;
        boolean z2;
        ss1 ss1Var2;
        int i6;
        ?? r24;
        ss1 ss1Var3;
        ss1 ss1Var4;
        final wipCQj wipcqj2;
        PoseTrack_A9wpCYS a9wpCYS5;
        ?? r0;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        Rn7KVJ rn7KVJ2;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        Ag92vGOx1 ag92vGOx1;
        KJ6awnFR5 kJ6awnFR5;
        ?? r7;
        boolean z3;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS6;
        int i7;
        PoseTrack_A9wpCYS a9wpCYS7;
        PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS;
        DataModel_V5wTnZ v5wTnZ3 = wipcqj.UgSSdblux;
        DataModel_V5wTnZ v5wTnZ4 = wipcqj.HFMOOd6dn;
        DataModel_V5wTnZ v5wTnZ5 = wipcqj.ETXmI;
        Rn7KVJ rn7KVJ3 = DepthMeshTextureRenderer.rGxYDgGQl;
        a9wpCYS8.tGbU5au(-1282097001);
        int Ads_i8 = i | (a9wpCYS8.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS8.HFMOOd6dn(wipcqj) ? 32 : 16) | (a9wpCYS8.ADIKda(dlg4i) ? 256 : Token.CATCH);
        byte Ads_b = 0;
        if (a9wpCYS8.EdgpIq(Ads_i8 & 1, (Ads_i8 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS8.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            ZWIqQ UgSSdblux2 = wipcqj.UgSSdblux();
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6, PoseTrack_fr1.QVd7WzeM(a9wpCYS8), true), 12.0f, 8.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS8, 6);
            int hashCode = Long.hashCode(a9wpCYS8.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS8.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS8, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS8.WfEYtijf();
            if (a9wpCYS8.w1oFEcp8) {
                a9wpCYS8.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS8.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS8, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS8, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS8.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS8.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS8, hashCode, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS8, aeKBw8qF.ul9uLJUM, hnbcH);
            a9wpCYS8.rinpGNjq6(846484769);
            boolean l844Z2 = wipcqj.l844Z();
            ss1 ss1Var5 = FIgRr.f6rOkeW;
            if (l844Z2) {
                a9wpCYS8.rinpGNjq6(846406028);
                Float f = (Float) wipcqj.ul9uLJUM.getValue();
                String vQQJd5K = f != null ? clntcv2m3.vQQJd5K(ModelVideoImportPipeline.JYycKj(f.floatValue() * 100.0f)) : clntcv2m3.p2h5R();
                DataModel_V5wTnZ v5wTnZ6 = XcKdE5p6S.f6rOkeW;
                clntcv2m = clntcv2m3;
                i2 = Ads_i8;
                v5wTnZ2 = v5wTnZ5;
                ss1Var = ss1Var5;
                rn7KVJ = rn7KVJ3;
                i4 = 32;
                v5wTnZ = v5wTnZ3;
                zWIqQ = UgSSdblux2;
                PoseTrack_SOH0xex.whjgU(vQQJd5K, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                String FHhCT8TJV = clntcv2m.FHhCT8TJV();
                boolean ADIKda2 = a9wpCYS.ADIKda(zWIqQ) | ((i2 & Token.DOT) == 32);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda2 || NypfFTf == ss1Var) {
                    NypfFTf = new Q4tmNhX(zWIqQ, 5, wipcqj);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                Timeline_L4D3H2.f6rOkeW(FHhCT8TJV, (OeH2scV0n) NypfFTf, false, null, false, a9wpCYS, 0, 28);
                PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS;
                a9wpCYS9.VqSO4Lt(false);
                i3 = 833035201;
                a9wpCYS3 = a9wpCYS9;
            } else {
                v5wTnZ = v5wTnZ3;
                v5wTnZ2 = v5wTnZ5;
                i2 = Ads_i8;
                i3 = 833035201;
                clntcv2m = clntcv2m3;
                ss1Var = ss1Var5;
                zWIqQ = UgSSdblux2;
                rn7KVJ = rn7KVJ3;
                i4 = 32;
                a9wpCYS8.rinpGNjq6(833035201);
                a9wpCYS8.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS8;
            }
            if (((Boolean) wipcqj.l844Z.getValue()).booleanValue()) {
                a9wpCYS3.rinpGNjq6(1966976623);
                String ezIpL = clntcv2m.ezIpL();
                DataModel_V5wTnZ v5wTnZ7 = XcKdE5p6S.f6rOkeW;
                PoseTrack_SOH0xex.whjgU(ezIpL, null, XcKdE5p6S.efpUr, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS4 = a9wpCYS;
                Ads_z = false;
            } else {
                Ads_z = false;
                a9wpCYS3.rinpGNjq6(i3);
                a9wpCYS4 = a9wpCYS3;
            }
            a9wpCYS4.VqSO4Lt(Ads_z);
            if (zWIqQ == null) {
                a9wpCYS4.VqSO4Lt(Ads_z);
                dlg4i2 = dlg4i;
                z3 = true;
                a9wpCYS7 = a9wpCYS4;
            } else {
                List list = zWIqQ.whjgU.f6rOkeW;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) obj).f6rOkeW, (String) v5wTnZ2.getValue())) {
                            break;
                        }
                    }
                }
                nQ7HfUn nq7hfun = (nQ7HfUn) obj;
                String str = nq7hfun != null ? nq7hfun.whjgU : null;
                if (str == null) {
                    str = "";
                }
                clnTCv2M clntcv2m4 = clntcv2m;
                Timeline_L4D3H2.lfEweIeJ(clntcv2m4.AYxwr(str), null, a9wpCYS4, 0, 2);
                i54hsDt QVd7WzeM2 = PoseTrack_fr1.QVd7WzeM(a9wpCYS4);
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(ag92vGOx12, QVd7WzeM2);
                Rn7KVJ rn7KVJ4 = rn7KVJ;
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ4, a9wpCYS4, 6);
                int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, vnhhF08tq);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(kJ6awnFR53);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi5);
                }
                Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS4, hnbcH2, aeKBw8qF.ul9uLJUM, 145802401, list);
                PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS4;
                while (qLct9R1Ik2.hasNext()) {
                    nQ7HfUn nq7hfun2 = (nQ7HfUn) qLct9R1Ik2.next();
                    String str2 = nq7hfun2.whjgU;
                    boolean HFMOOd6dn2 = ((i2 & Token.DOT) == i4) | a9wpCYS10.HFMOOd6dn(nq7hfun2);
                    Object NypfFTf2 = a9wpCYS10.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new Q4tmNhX(wipcqj, 6, nq7hfun2);
                        a9wpCYS10.IlzY9q(NypfFTf2);
                    }
                    Timeline_L4D3H2.f6rOkeW(str2, (OeH2scV0n) NypfFTf2, EffectDef_kpF3wsvz.efpUr(nq7hfun2.f6rOkeW, (String) v5wTnZ2.getValue()), null, false, a9wpCYS, 0, 24);
                    a9wpCYS10 = a9wpCYS;
                    rn7KVJ4 = rn7KVJ4;
                    ag92vGOx12 = ag92vGOx12;
                }
                Rn7KVJ rn7KVJ5 = rn7KVJ4;
                Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
                a9wpCYS10.VqSO4Lt(false);
                a9wpCYS10.VqSO4Lt(true);
                ArrayList krCyMP = vgE25n5N.krCyMP(new nJNxgV8z[]{nJNxgV8z.ADIKda, nJNxgV8z.AAWjF6fH, ((Boolean) v5wTnZ4.getValue()).booleanValue() ? nJNxgV8z.QVd7WzeM : null});
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(krCyMP, 10));
                int size = krCyMP.size();
                int UI_i9 = 0;
                while (UI_i9 < size) {
                    Object obj2 = krCyMP.get(UI_i9);
                    UI_i9++;
                    arrayList.add(clntcv2m4.oeUUG(((nJNxgV8z) obj2).ordinal()));
                }
                int indexOf = krCyMP.indexOf((nJNxgV8z) v5wTnZ.getValue());
                int i10 = i2 & Token.DOT;
                boolean HFMOOd6dn3 = (i10 == i4) | a9wpCYS10.HFMOOd6dn(krCyMP);
                Object NypfFTf3 = a9wpCYS10.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                    NypfFTf3 = new MediaCodec_HyCS97(wipcqj, krCyMP);
                    a9wpCYS10.IlzY9q(NypfFTf3);
                }
                Timeline_L4D3H2.ul9uLJUM(arrayList, indexOf, (dLG4I) NypfFTf3, !wipcqj.l844Z(), a9wpCYS, 0, 0);
                PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS;
                int ordinal = ((nJNxgV8z) v5wTnZ.getValue()).ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        clntcv2m2 = clntcv2m4;
                        a9wpCYS11.rinpGNjq6(1967021993);
                        Timeline_L4D3H2.ETXmI(clntcv2m2.iUuhCJp(), null, a9wpCYS11, 0, 2);
                        a9wpCYS11.VqSO4Lt(false);
                        i5 = i10;
                        ss1Var4 = ss1Var;
                        wipcqj2 = wipcqj;
                        Ads_z4 = false;
                        a9wpCYS6 = a9wpCYS11;
                    } else {
                        if (ordinal != 2) {
                            throw lwH0w.UgSSdblux(1967003761, a9wpCYS11, false);
                        }
                        a9wpCYS11.rinpGNjq6(848237229);
                        OymPr oymPr = hJA4O4PD7.QVd7WzeM;
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(oymPr, 10));
                        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                        while (bkdhlj.hasNext()) {
                            arrayList2.add(clntcv2m4.O2mmy7(((hJA4O4PD7) bkdhlj.next()).ordinal()));
                        }
                        int ordinal2 = ((hJA4O4PD7) wipcqj.pCMOplmOO.getValue()).ordinal();
                        boolean z5 = i10 == i4;
                        Object NypfFTf4 = a9wpCYS11.NypfFTf();
                        if (z5 || NypfFTf4 == ss1Var) {
                            i7 = 3;
                            NypfFTf4 = new JXaGP(wipcqj, i7);
                            a9wpCYS11.IlzY9q(NypfFTf4);
                        } else {
                            i7 = 3;
                        }
                        Timeline_L4D3H2.ul9uLJUM(arrayList2, ordinal2, (dLG4I) NypfFTf4, false, a9wpCYS11, 0, 8);
                        String rblF2lPu = clntcv2m4.rblF2lPu();
                        DataModel_V5wTnZ v5wTnZ8 = XcKdE5p6S.f6rOkeW;
                        long j = XcKdE5p6S.IexGxNR;
                        clntcv2m2 = clntcv2m4;
                        PoseTrack_SOH0xex.whjgU(rblF2lPu, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        float floatValue = ((Number) wipcqj.ADIKda.getValue()).floatValue();
                        boolean z6 = i10 == i4;
                        Object NypfFTf5 = a9wpCYS.NypfFTf();
                        if (z6 || NypfFTf5 == ss1Var) {
                            NypfFTf5 = new JXaGP(wipcqj, 4);
                            a9wpCYS.IlzY9q(NypfFTf5);
                        }
                        PoseTrack_jBGSIfX.f6rOkeW(floatValue, (dLG4I) NypfFTf5, null, false, new PZx69Wt(12.0f, 96.0f), 0, null, oi1me3gJ(a9wpCYS), null, a9wpCYS, 0, 364);
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.iXuPi(), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        float floatValue2 = ((Number) wipcqj.AAWjF6fH.getValue()).floatValue();
                        boolean z7 = i10 == i4;
                        Object NypfFTf6 = a9wpCYS.NypfFTf();
                        if (z7 || NypfFTf6 == ss1Var) {
                            NypfFTf6 = new JXaGP(wipcqj, 5);
                            a9wpCYS.IlzY9q(NypfFTf6);
                        }
                        PoseTrack_jBGSIfX.f6rOkeW(floatValue2, (dLG4I) NypfFTf6, null, false, new PZx69Wt(0.05f, 1.0f), 0, null, oi1me3gJ(a9wpCYS), null, a9wpCYS, 0, 364);
                        String l5elqu = clntcv2m2.l5elqu();
                        boolean z8 = i10 == i4;
                        Object NypfFTf7 = a9wpCYS.NypfFTf();
                        if (z8 || NypfFTf7 == ss1Var) {
                            final int i11 = 0;
                            NypfFTf7 = new OeH2scV0n() { // from class: KRLT4OoG
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i12 = i11;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    wipCQj wipcqj3 = wipcqj;
                                    switch (i12) {
                                        case 0:
                                            wipcqj3.QVd7WzeM.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                                            break;
                                        default:
                                            DataModel_V5wTnZ v5wTnZ9 = wipcqj3.UgSSdblux;
                                            DataModel_V5wTnZ v5wTnZ10 = wipcqj3.HFMOOd6dn;
                                            v5wTnZ10.setValue(Boolean.valueOf(!((Boolean) v5wTnZ10.getValue()).booleanValue()));
                                            if (!((Boolean) v5wTnZ10.getValue()).booleanValue() && ((nJNxgV8z) v5wTnZ9.getValue()) == nJNxgV8z.QVd7WzeM) {
                                                v5wTnZ9.setValue(nJNxgV8z.ADIKda);
                                                break;
                                            }
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS.IlzY9q(NypfFTf7);
                        }
                        Timeline_L4D3H2.f6rOkeW(l5elqu, (OeH2scV0n) NypfFTf7, ((Boolean) wipcqj.QVd7WzeM.getValue()).booleanValue(), null, false, a9wpCYS, 0, 24);
                        Timeline_L4D3H2.ETXmI(clntcv2m2.YPhgs(), null, a9wpCYS, 0, 2);
                        a9wpCYS.VqSO4Lt(false);
                        i5 = i10;
                        ss1Var4 = ss1Var;
                        wipcqj2 = wipcqj;
                        Ads_z4 = false;
                        a9wpCYS6 = a9wpCYS;
                    }
                    i6 = i2;
                    r24 = 1;
                    r0 = Ads_z4;
                    a9wpCYS5 = a9wpCYS6;
                } else {
                    clntcv2m2 = clntcv2m4;
                    a9wpCYS11.rinpGNjq6(847595405);
                    Timeline_L4D3H2.ETXmI(clntcv2m2.AolgDABUP(), null, a9wpCYS11, 0, 2);
                    String yee1uIs = clntcv2m2.yee1uIs();
                    float floatValue3 = ((Number) wipcqj.yzolvGg.getValue()).floatValue();
                    int i12 = 1;
                    boolean z9 = !wipcqj.l844Z();
                    boolean z10 = i10 == i4;
                    Object NypfFTf8 = a9wpCYS11.NypfFTf();
                    if (z10 || NypfFTf8 == ss1Var) {
                        NypfFTf8 = new JXaGP(wipcqj, i12);
                        a9wpCYS11.IlzY9q(NypfFTf8);
                    }
                    dLG4I dlg4i3 = (dLG4I) NypfFTf8;
                    boolean z11 = i10 == i4;
                    Object NypfFTf9 = a9wpCYS11.NypfFTf();
                    if (z11 || NypfFTf9 == ss1Var) {
                        i5 = i10;
                        z2 = false;
                        ss1Var2 = ss1Var;
                        i6 = i2;
                        r24 = 1;
                        UI_PxYfQ pxYfQ = new UI_PxYfQ(0, wipcqj, wipCQj.class, "applyParameters", "applyParameters()V", 0, 0, 10);
                        a9wpCYS11.IlzY9q(pxYfQ);
                        NypfFTf9 = pxYfQ;
                    } else {
                        i5 = i10;
                        ss1Var2 = ss1Var;
                        r24 = 1;
                        z2 = false;
                        i6 = i2;
                    }
                    l844Z(yee1uIs, floatValue3, 0.05f, 20.0f, z9, dlg4i3, (OeH2scV0n) ((igZqu) NypfFTf9), a9wpCYS11, 3456);
                    String E2gbl0 = clntcv2m2.E2gbl0();
                    float floatValue4 = ((Number) wipcqj.LyrUgTu.getValue()).floatValue();
                    boolean z12 = !wipcqj.l844Z();
                    boolean z13 = i5 == 32 ? r24 : z2;
                    Object NypfFTf10 = a9wpCYS11.NypfFTf();
                    if (z13 == 0) {
                        ss1Var3 = ss1Var2;
                    } else {
                        ss1Var3 = ss1Var2;
                    }
                    NypfFTf10 = new JXaGP(wipcqj, 2);
                    a9wpCYS11.IlzY9q(NypfFTf10);
                    dLG4I dlg4i4 = (dLG4I) NypfFTf10;
                    boolean z14 = i5 == 32 ? r24 : z2;
                    Object NypfFTf11 = a9wpCYS11.NypfFTf();
                    if (z14 != 0 || NypfFTf11 == ss1Var3) {
                        ss1Var4 = ss1Var3;
                        UI_PxYfQ pxYfQ2 = new UI_PxYfQ(0, wipcqj, wipCQj.class, "applyParameters", "applyParameters()V", 0, 0, 5);
                        a9wpCYS11.IlzY9q(pxYfQ2);
                        NypfFTf11 = pxYfQ2;
                    } else {
                        ss1Var4 = ss1Var3;
                    }
                    l844Z(E2gbl0, floatValue4, 0.25f, 4.0f, z12, dlg4i4, (OeH2scV0n) ((igZqu) NypfFTf11), a9wpCYS11, 3456);
                    String o0ZUlGl = clntcv2m2.o0ZUlGl();
                    boolean z15 = i5 == 32 ? r24 : z2;
                    Object NypfFTf12 = a9wpCYS11.NypfFTf();
                    if (z15 != 0 || NypfFTf12 == ss1Var4) {
                        UI_PxYfQ pxYfQ3 = new UI_PxYfQ(0, wipcqj, wipCQj.class, "smooth", "smooth()V", 0, 0, 6);
                        wipcqj2 = wipcqj;
                        a9wpCYS11.IlzY9q(pxYfQ3);
                        NypfFTf12 = pxYfQ3;
                    } else {
                        wipcqj2 = wipcqj;
                    }
                    PoseTrack_A9wpCYS a9wpCYS12 = a9wpCYS11;
                    Timeline_L4D3H2.f6rOkeW(o0ZUlGl, (OeH2scV0n) ((igZqu) NypfFTf12), false, null, false, a9wpCYS12, 0, 28);
                    a9wpCYS12.VqSO4Lt(z2);
                    r0 = z2;
                    a9wpCYS5 = a9wpCYS12;
                }
                String BRpXtesT = clntcv2m2.BRpXtesT();
                boolean z16 = i5 == 32 ? r24 : r0;
                Object NypfFTf13 = a9wpCYS5.NypfFTf();
                if (z16 != 0 || NypfFTf13 == ss1Var4) {
                    final int i13 = r24;
                    NypfFTf13 = new OeH2scV0n() { // from class: KRLT4OoG
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            int i122 = i13;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            wipCQj wipcqj3 = wipcqj2;
                            switch (i122) {
                                case 0:
                                    wipcqj3.QVd7WzeM.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                                    break;
                                default:
                                    DataModel_V5wTnZ v5wTnZ9 = wipcqj3.UgSSdblux;
                                    DataModel_V5wTnZ v5wTnZ10 = wipcqj3.HFMOOd6dn;
                                    v5wTnZ10.setValue(Boolean.valueOf(!((Boolean) v5wTnZ10.getValue()).booleanValue()));
                                    if (!((Boolean) v5wTnZ10.getValue()).booleanValue() && ((nJNxgV8z) v5wTnZ9.getValue()) == nJNxgV8z.QVd7WzeM) {
                                        v5wTnZ9.setValue(nJNxgV8z.ADIKda);
                                        break;
                                    }
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    a9wpCYS5.IlzY9q(NypfFTf13);
                }
                Timeline_L4D3H2.f6rOkeW(BRpXtesT, (OeH2scV0n) NypfFTf13, ((Boolean) v5wTnZ4.getValue()).booleanValue(), null, false, a9wpCYS5, 0, 24);
                ?? r14 = a9wpCYS5;
                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, r0)), rn7KVJ5, r14, 6);
                int hashCode3 = Long.hashCode(r14.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = r14.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(r14, ag92vGOx13);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                r14.WfEYtijf();
                if (r14.w1oFEcp8) {
                    r14.ETXmI(kJ6awnFR54);
                } else {
                    r14.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(r14, b4nhmkOZi6, f6rOkeW4);
                PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(r14, b4nhmkOZi7, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                if (r14.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(r14.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, r14, hashCode3, b4nhmkOZi8);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(r14, b4nhmkOZi9, hnbcH3);
                if (((Boolean) wipcqj2.wZgCypW.getValue()).booleanValue()) {
                    r14.rinpGNjq6(1658448398);
                    String EvVuT9FBt = clntcv2m2.EvVuT9FBt();
                    boolean z17 = i5 == 32 ? true : r0;
                    Object NypfFTf14 = r14.NypfFTf();
                    if (z17 || NypfFTf14 == ss1Var4) {
                        b4nhmkOZi2 = b4nhmkOZi6;
                        b4nhmkOZi = b4nhmkOZi7;
                        b4nhmkOZi3 = b4nhmkOZi8;
                        kJ6awnFR5 = kJ6awnFR54;
                        rn7KVJ2 = rn7KVJ5;
                        ag92vGOx1 = ag92vGOx13;
                        UI_PxYfQ pxYfQ4 = new UI_PxYfQ(0, wipcqj, wipCQj.class, "undo", "undo()V", 0, 0, 7);
                        wipcqj2 = wipcqj;
                        r14.IlzY9q(pxYfQ4);
                        NypfFTf14 = pxYfQ4;
                    } else {
                        b4nhmkOZi = b4nhmkOZi7;
                        rn7KVJ2 = rn7KVJ5;
                        b4nhmkOZi2 = b4nhmkOZi6;
                        b4nhmkOZi3 = b4nhmkOZi8;
                        ag92vGOx1 = ag92vGOx13;
                        kJ6awnFR5 = kJ6awnFR54;
                    }
                    Timeline_L4D3H2.f6rOkeW(EvVuT9FBt, (OeH2scV0n) ((igZqu) NypfFTf14), false, null, false, r14, 0, 28);
                } else {
                    b4nhmkOZi = b4nhmkOZi7;
                    rn7KVJ2 = rn7KVJ5;
                    b4nhmkOZi2 = b4nhmkOZi6;
                    b4nhmkOZi3 = b4nhmkOZi8;
                    ag92vGOx1 = ag92vGOx13;
                    kJ6awnFR5 = kJ6awnFR54;
                    r14.rinpGNjq6(-144068516);
                }
                r14.VqSO4Lt(r0);
                if (((Boolean) wipcqj2.K9OlLG.getValue()).booleanValue()) {
                    r14.rinpGNjq6(1658450734);
                    String ShT7yzZT5 = clntcv2m2.ShT7yzZT5();
                    boolean z18 = i5 == 32 ? true : r0;
                    Object NypfFTf15 = r14.NypfFTf();
                    if (z18 || NypfFTf15 == ss1Var4) {
                        UI_PxYfQ pxYfQ5 = new UI_PxYfQ(0, wipcqj, wipCQj.class, "redo", "redo()V", 0, 0, 8);
                        wipcqj2 = wipcqj;
                        r14.IlzY9q(pxYfQ5);
                        NypfFTf15 = pxYfQ5;
                    }
                    PoseTrack_A9wpCYS a9wpCYS13 = r14;
                    Timeline_L4D3H2.f6rOkeW(ShT7yzZT5, (OeH2scV0n) ((igZqu) NypfFTf15), false, null, false, a9wpCYS13, 0, 28);
                    r7 = a9wpCYS13;
                } else {
                    PoseTrack_A9wpCYS a9wpCYS14 = r14;
                    a9wpCYS14.rinpGNjq6(-144068516);
                    r7 = a9wpCYS14;
                }
                r7.VqSO4Lt(r0);
                r7.VqSO4Lt(true);
                wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, r0)), rn7KVJ2, r7, 6);
                int hashCode4 = Long.hashCode(r7.UhKhm3qDn);
                SLvc5Mh yzolvGg5 = r7.yzolvGg();
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(r7, ag92vGOx1);
                r7.WfEYtijf();
                if (r7.w1oFEcp8) {
                    r7.ETXmI(kJ6awnFR5);
                } else {
                    r7.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(r7, b4nhmkOZi2, f6rOkeW5);
                UI_s6jImW7A.qLct9R1Ik(r7, b4nhmkOZi, yzolvGg5);
                if (r7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(r7.NypfFTf(), Integer.valueOf(hashCode4))) {
                    v9PYFr2V.rGxYDgGQl(hashCode4, r7, hashCode4, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(r7, b4nhmkOZi9, hnbcH4);
                String gYzyDbw = clntcv2m2.gYzyDbw();
                boolean ADIKda3 = (i5 == 32 ? true : r0) | r7.ADIKda(ecfmv) | ((i6 & 896) == 256 ? true : r0);
                Object NypfFTf16 = r7.NypfFTf();
                if (ADIKda3 || NypfFTf16 == ss1Var4) {
                    dlg4i2 = dlg4i;
                    NypfFTf16 = new GLRender_Liogb(24, wipcqj2, ecfmv, dlg4i2);
                    r7.IlzY9q(NypfFTf16);
                } else {
                    dlg4i2 = dlg4i;
                }
                Timeline_L4D3H2.f6rOkeW(gYzyDbw, (OeH2scV0n) NypfFTf16, false, null, true, r7, 24576, 12);
                PoseTrack_A9wpCYS a9wpCYS15 = r7;
                String FHhCT8TJV2 = clntcv2m2.FHhCT8TJV();
                boolean z19 = i5 == 32 ? true : r0;
                Object NypfFTf17 = a9wpCYS15.NypfFTf();
                if (z19 || NypfFTf17 == ss1Var4) {
                    NypfFTf17 = new UI_PxYfQ(0, wipcqj, wipCQj.class, "cancel", "cancel()V", 0, 0, 9);
                    a9wpCYS15.IlzY9q(NypfFTf17);
                }
                ?? r72 = a9wpCYS15;
                Timeline_L4D3H2.f6rOkeW(FHhCT8TJV2, (OeH2scV0n) ((igZqu) NypfFTf17), false, null, false, r72, 0, 28);
                z3 = true;
                r72.VqSO4Lt(true);
                r72.VqSO4Lt(r0);
                a9wpCYS7 = r72;
            }
            a9wpCYS7.VqSO4Lt(z3);
            a9wpCYS2 = a9wpCYS7;
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS8.VIhQS3();
            a9wpCYS2 = a9wpCYS8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_HJB2i4(ecfmv, wipcqj, dlg4i2, i, 11);
        }
    }

    public static final boolean yzolvGg(NwW454 nwW454) {
        return !nwW454.pCMOplmOO && nwW454.ul9uLJUM;
    }
}
