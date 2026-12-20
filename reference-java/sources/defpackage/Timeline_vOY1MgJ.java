package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Path;
import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.File;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Timeline_vOY1MgJ {
    public static PKZt48 LjzdkTaiR;
    public static PKZt48 O6GpiiET;
    public static Context f6rOkeW;
    public static PKZt48 rGxYDgGQl;
    public static PKZt48 rj2oTU;
    public static PKZt48 v1apS;
    public static Boolean whjgU;
    public static final float[] ezDzCv6 = new float[91];
    public static final dSta2FfV2 ul9uLJUM = new dSta2FfV2(0);
    public static final float[] l844Z = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public static final long[] UgSSdblux = new long[0];
    public static final String[] HFMOOd6dn = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] pCMOplmOO = {44100, 48000, 32000};
    public static final int[] ADIKda = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] AAWjF6fH = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] QVd7WzeM = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] ETXmI = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] yzolvGg = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final MLInfer_p40 LyrUgTu = new MLInfer_p40(16);
    public static final byte[] wZgCypW = {0, 0, 0, 1};
    public static final float[] K9OlLG = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object VqSO4Lt = new Object();
    public static int[] qLct9R1Ik = new int[10];

    public static final float[] A05T2PMh(float f, float f2, float[] fArr, float[] fArr2) {
        return EffectDef_kkE67MZZm.QVd7WzeM(vgE25n5N.oi1me3gJ(13, 22, fArr), EffectDef_kkE67MZZm.QVd7WzeM(new float[]{1.0f / f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f / f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f}, EffectDef_kkE67MZZm.QVd7WzeM(fArr2, EffectDef_kkE67MZZm.QVd7WzeM(new float[]{f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f}, vgE25n5N.oi1me3gJ(4, 13, fArr)))));
    }

    public static final void AAWjF6fH(int i, float[] fArr) {
        float f = i * 0.05882353f;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) f, 0, 15);
        float f2 = f - Nz1TwXGk;
        fArr[Nz1TwXGk] = (1.0f - f2) + fArr[Nz1TwXGk];
        if (Nz1TwXGk < 15) {
            int i2 = Nz1TwXGk + 1;
            fArr[i2] = fArr[i2] + f2;
        }
    }

    public static final void ABtCvv(OEaAD oEaAD, List list) {
        float f;
        int i;
        AXb7q aXb7q;
        Path path;
        int i2;
        AXb7q aXb7q2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        OEaAD oEaAD2 = oEaAD;
        List list2 = list;
        Path path2 = oEaAD2.f6rOkeW;
        Path path3 = oEaAD2.f6rOkeW;
        int i3 = 0;
        int i4 = path2.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        oEaAD2.yzolvGg();
        oEaAD2.LyrUgTu(i4);
        AXb7q aXb7q3 = list2.isEmpty() ? t9lJdj.ezDzCv6 : (AXb7q) list2.get(0);
        int size = list2.size();
        float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i3 < size) {
            AXb7q aXb7q4 = (AXb7q) list2.get(i3);
            if (aXb7q4 instanceof t9lJdj) {
                oEaAD2.UgSSdblux();
                f = Ads_f9;
                i = i3;
                path = path3;
                aXb7q2 = aXb7q4;
                i2 = size;
                f10 = f14;
                f12 = f10;
                f11 = f15;
            } else {
                if (aXb7q4 instanceof EvZ61) {
                    EvZ61 evZ61 = (EvZ61) aXb7q4;
                    float f16 = evZ61.ezDzCv6;
                    f10 += f16;
                    float f17 = evZ61.ul9uLJUM;
                    f11 += f17;
                    path3.rMoveTo(f16, f17);
                    f = Ads_f9;
                    i = i3;
                    f14 = f10;
                    f15 = f11;
                } else if (aXb7q4 instanceof bLzE5q) {
                    bLzE5q blze5q = (bLzE5q) aXb7q4;
                    f10 = blze5q.ezDzCv6;
                    float f18 = blze5q.ul9uLJUM;
                    oEaAD2.AAWjF6fH(f10, f18);
                    f11 = f18;
                    f15 = f11;
                    f = Ads_f9;
                    i = i3;
                    f14 = f10;
                } else {
                    if (aXb7q4 instanceof uonzo3H5s) {
                        uonzo3H5s uonzo3h5s = (uonzo3H5s) aXb7q4;
                        float f19 = uonzo3h5s.ul9uLJUM;
                        float f20 = uonzo3h5s.ezDzCv6;
                        path3.rLineTo(f20, f19);
                        f10 += f20;
                        f11 += f19;
                    } else {
                        if (aXb7q4 instanceof U8a9StTwD) {
                            U8a9StTwD u8a9StTwD = (U8a9StTwD) aXb7q4;
                            float f21 = u8a9StTwD.ul9uLJUM;
                            f2 = u8a9StTwD.ezDzCv6;
                            oEaAD2.ADIKda(f2, f21);
                            f = Ads_f9;
                            i = i3;
                            f11 = f21;
                            path = path3;
                            aXb7q2 = aXb7q4;
                            i2 = size;
                        } else if (aXb7q4 instanceof HjjZ8) {
                            float f22 = ((HjjZ8) aXb7q4).ezDzCv6;
                            path3.rLineTo(f22, Ads_f9);
                            f10 += f22;
                        } else if (aXb7q4 instanceof FLNiR1) {
                            float f23 = ((FLNiR1) aXb7q4).ezDzCv6;
                            oEaAD2.ADIKda(f23, f11);
                            f10 = f23;
                        } else if (aXb7q4 instanceof pcf73e) {
                            float f24 = ((pcf73e) aXb7q4).ezDzCv6;
                            path3.rLineTo(Ads_f9, f24);
                            f11 += f24;
                        } else if (aXb7q4 instanceof lk90kxk) {
                            float f25 = ((lk90kxk) aXb7q4).ezDzCv6;
                            oEaAD2.ADIKda(f10, f25);
                            f11 = f25;
                        } else {
                            if (aXb7q4 instanceof P2ygzH392) {
                                P2ygzH392 p2ygzH392 = (P2ygzH392) aXb7q4;
                                path3.rCubicTo(p2ygzH392.ezDzCv6, p2ygzH392.ul9uLJUM, p2ygzH392.l844Z, p2ygzH392.UgSSdblux, p2ygzH392.HFMOOd6dn, p2ygzH392.pCMOplmOO);
                                float f26 = p2ygzH392.l844Z + f10;
                                float f27 = p2ygzH392.UgSSdblux + f11;
                                f10 += p2ygzH392.HFMOOd6dn;
                                f11 += p2ygzH392.pCMOplmOO;
                                f = Ads_f9;
                                i = i3;
                                aXb7q2 = aXb7q4;
                                path = path3;
                                f12 = f26;
                                f13 = f27;
                            } else if (aXb7q4 instanceof MTla2sKeD) {
                                MTla2sKeD mTla2sKeD = (MTla2sKeD) aXb7q4;
                                i = i3;
                                f = Ads_f9;
                                oEaAD2.HFMOOd6dn(mTla2sKeD.ezDzCv6, mTla2sKeD.ul9uLJUM, mTla2sKeD.l844Z, mTla2sKeD.UgSSdblux, mTla2sKeD.HFMOOd6dn, mTla2sKeD.pCMOplmOO);
                                float f28 = mTla2sKeD.l844Z;
                                float f29 = mTla2sKeD.UgSSdblux;
                                float f30 = mTla2sKeD.HFMOOd6dn;
                                float f31 = mTla2sKeD.pCMOplmOO;
                                f12 = f28;
                                f13 = f29;
                                f10 = f30;
                                f11 = f31;
                            } else {
                                f = Ads_f9;
                                i = i3;
                                if (aXb7q4 instanceof cnpAqWaz) {
                                    if (aXb7q3.f6rOkeW) {
                                        float f32 = f11 - f13;
                                        f8 = f10 - f12;
                                        UI_f7 = f32;
                                    } else {
                                        UI_f7 = f;
                                        f8 = UI_f7;
                                    }
                                    cnpAqWaz cnpaqwaz = (cnpAqWaz) aXb7q4;
                                    path3.rCubicTo(f8, UI_f7, cnpaqwaz.ezDzCv6, cnpaqwaz.ul9uLJUM, cnpaqwaz.l844Z, cnpaqwaz.UgSSdblux);
                                    float f33 = cnpaqwaz.ezDzCv6 + f10;
                                    float f34 = cnpaqwaz.ul9uLJUM + f11;
                                    f10 += cnpaqwaz.l844Z;
                                    f11 += cnpaqwaz.UgSSdblux;
                                    f12 = f33;
                                    aXb7q2 = aXb7q4;
                                    f13 = f34;
                                    path = path3;
                                } else {
                                    if (aXb7q4 instanceof k11uA) {
                                        if (aXb7q3.f6rOkeW) {
                                            f10 = (f10 * 2.0f) - f12;
                                            f11 = (2.0f * f11) - f13;
                                        }
                                        k11uA k11ua = (k11uA) aXb7q4;
                                        aXb7q = aXb7q4;
                                        oEaAD.HFMOOd6dn(f10, f11, k11ua.ezDzCv6, k11ua.ul9uLJUM, k11ua.l844Z, k11ua.UgSSdblux);
                                        f12 = k11ua.ezDzCv6;
                                        f13 = k11ua.ul9uLJUM;
                                        f10 = k11ua.l844Z;
                                        f11 = k11ua.UgSSdblux;
                                    } else {
                                        aXb7q = aXb7q4;
                                        if (aXb7q instanceof FYBNzEoXl) {
                                            FYBNzEoXl fYBNzEoXl = (FYBNzEoXl) aXb7q;
                                            float f35 = fYBNzEoXl.UgSSdblux;
                                            float f36 = fYBNzEoXl.l844Z;
                                            float f37 = fYBNzEoXl.ul9uLJUM;
                                            float f38 = fYBNzEoXl.ezDzCv6;
                                            path3.rQuadTo(f38, f37, f36, f35);
                                            f6 = f38 + f10;
                                            f5 = f37 + f11;
                                            f10 += f36;
                                            f11 += f35;
                                        } else if (aXb7q instanceof j41sE) {
                                            j41sE j41se = (j41sE) aXb7q;
                                            float f39 = j41se.UgSSdblux;
                                            float f40 = j41se.l844Z;
                                            f5 = j41se.ul9uLJUM;
                                            f6 = j41se.ezDzCv6;
                                            path3.quadTo(f6, f5, f40, f39);
                                            f11 = f39;
                                            f10 = f40;
                                        } else if (aXb7q instanceof ZtjZLU8B) {
                                            if (aXb7q3.whjgU) {
                                                f4 = f10 - f12;
                                                f3 = f11 - f13;
                                            } else {
                                                f3 = f;
                                                f4 = f3;
                                            }
                                            ZtjZLU8B ztjZLU8B = (ZtjZLU8B) aXb7q;
                                            float f41 = ztjZLU8B.ul9uLJUM;
                                            float f42 = ztjZLU8B.ezDzCv6;
                                            path3.rQuadTo(f4, f3, f42, f41);
                                            float f43 = f4 + f10;
                                            float f44 = f3 + f11;
                                            f10 += f42;
                                            f11 += f41;
                                            f13 = f44;
                                            f12 = f43;
                                        } else if (aXb7q instanceof VaIEGw) {
                                            if (aXb7q3.whjgU) {
                                                f10 = (f10 * 2.0f) - f12;
                                                f11 = (2.0f * f11) - f13;
                                            }
                                            VaIEGw vaIEGw = (VaIEGw) aXb7q;
                                            float f45 = vaIEGw.ul9uLJUM;
                                            f2 = vaIEGw.ezDzCv6;
                                            path3.quadTo(f10, f11, f2, f45);
                                            f12 = f10;
                                            f13 = f11;
                                            path = path3;
                                            aXb7q2 = aXb7q;
                                            i2 = size;
                                            f11 = f45;
                                        } else if (aXb7q instanceof UxZ06EB) {
                                            UxZ06EB uxZ06EB = (UxZ06EB) aXb7q;
                                            float f46 = uxZ06EB.pCMOplmOO + f10;
                                            float f47 = uxZ06EB.ADIKda + f11;
                                            aXb7q2 = aXb7q;
                                            path = path3;
                                            i2 = size;
                                            qLct9R1Ik(oEaAD, f10, f11, f46, f47, uxZ06EB.ezDzCv6, uxZ06EB.ul9uLJUM, uxZ06EB.l844Z, uxZ06EB.UgSSdblux, uxZ06EB.HFMOOd6dn);
                                            f10 = f46;
                                            f12 = f10;
                                            f11 = f47;
                                        } else {
                                            path = path3;
                                            i2 = size;
                                            if (!(aXb7q instanceof wy3I6)) {
                                                Analytics_hLre3N.ADIKda();
                                                return;
                                            }
                                            double d = f11;
                                            wy3I6 wy3i6 = (wy3I6) aXb7q;
                                            float f48 = wy3i6.ADIKda;
                                            float f49 = wy3i6.pCMOplmOO;
                                            aXb7q2 = aXb7q;
                                            qLct9R1Ik(oEaAD, f10, d, f49, f48, wy3i6.ezDzCv6, wy3i6.ul9uLJUM, wy3i6.l844Z, wy3i6.UgSSdblux, wy3i6.HFMOOd6dn);
                                            f11 = f48;
                                            f13 = f11;
                                            f10 = f49;
                                            f12 = f10;
                                            i3 = i + 1;
                                            oEaAD2 = oEaAD;
                                            list2 = list;
                                            Ads_f9 = f;
                                            path3 = path;
                                            size = i2;
                                            aXb7q3 = aXb7q2;
                                        }
                                        f13 = f5;
                                        f12 = f6;
                                    }
                                    path = path3;
                                    aXb7q2 = aXb7q;
                                }
                            }
                            i2 = size;
                            i3 = i + 1;
                            oEaAD2 = oEaAD;
                            list2 = list;
                            Ads_f9 = f;
                            path3 = path;
                            size = i2;
                            aXb7q3 = aXb7q2;
                        }
                        f10 = f2;
                        i3 = i + 1;
                        oEaAD2 = oEaAD;
                        list2 = list;
                        Ads_f9 = f;
                        path3 = path;
                        size = i2;
                        aXb7q3 = aXb7q2;
                    }
                    f = Ads_f9;
                    i = i3;
                }
                path = path3;
                aXb7q2 = aXb7q4;
                i2 = size;
                i3 = i + 1;
                oEaAD2 = oEaAD;
                list2 = list;
                Ads_f9 = f;
                path3 = path;
                size = i2;
                aXb7q3 = aXb7q2;
            }
            f13 = f11;
            i3 = i + 1;
            oEaAD2 = oEaAD;
            list2 = list;
            Ads_f9 = f;
            path3 = path;
            size = i2;
            aXb7q3 = aXb7q2;
        }
    }

    public static boolean ADIKda(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (pE6DD.UgSSdblux((wrznDVW) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static Comparable BeCsUfuE(zoc2E zoc2e, zoc2E zoc2e2) {
        return zoc2e.compareTo(zoc2e2) <= 0 ? zoc2e : zoc2e2;
    }

    public static final void CaRhJh1(Gs0LuPN gs0LuPN, int i, int i2, int i3, OeH2scV0n oeH2scV0n, oc864eBag oc864ebag, owCtUf owctuf, DataModel_xFIPftT xfipftt, ArrayList arrayList, owCtUf owctuf2, rQxAQQ rqxaqq, String str, int i4, HZG6iE9 hZG6iE9) {
        gs0LuPN.f6rOkeW.put(str, Integer.valueOf(QsFrG(owctuf, xfipftt, arrayList, owctuf2, rqxaqq, lwH0w.pCMOplmOO(i4, "VEC"), 5126, i, i4, new fbbKrY6v(i2, i3, oeH2scV0n, hZG6iE9, oc864ebag))));
    }

    public static xxxBs8 DeqBrqJkz(xxxBs8 xxxbs8, JLJstn jLJstn) {
        return xxxbs8.l844Z(new PointerHoverIconModifierElement(jLJstn));
    }

    public static hjRtC ETXmI(dLG4I... dlg4iArr) {
        if (dlg4iArr.length > 0) {
            return new hjRtC(0, dlg4iArr);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final float EdgpIq(Xke4AdRM xke4AdRM, String str, float f) {
        Float f2 = (Float) xke4AdRM.whjgU.get(str);
        return f2 != null ? f2.floatValue() : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        int i3;
        int i4;
        char c;
        int hashCode;
        int hashCode2;
        int hashCode3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1849917371);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 32 : 16;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS2);
            long j = XcKdE5p6S.LjzdkTaiR;
            long j2 = XcKdE5p6S.ADIKda;
            long HyZdy = Timeline_an1.HyZdy(0.14f, j2, j);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            boolean UgSSdblux3 = a9wpCYS2.UgSSdblux(HyZdy);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (UgSSdblux3) {
                c = 0;
            } else if (NypfFTf == FIgRr.f6rOkeW) {
                c = 0;
            } else {
                xxxBs8 VqSO4Lt2 = MediaCodec_X5PRUel.VqSO4Lt(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(UgSSdblux2, (dLG4I) NypfFTf), 22.0f, 18.0f, 22.0f, 24.0f);
                uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, VqSO4Lt2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.tbvUv();
                } else {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.tbvUv();
                } else {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                String upperCase = clntcv2m.cs0u1pGu1().toUpperCase(Locale.ROOT);
                upperCase.getClass();
                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                PoseTrack_SOH0xex.whjgU(upperCase, new LayoutWeightElement(1.0f, true), ThemeColorManager.getFixedKeyflowGreenComposeColor(), kYyJL6z, null, zSYDwg6, lCFmWy0v.ETXmI, EffectDef_swMCD5Wa.kYyJL6z(2), null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 102261120, 0, 261672);
                l844Z(((Boolean) wZgCypW2.getValue()).booleanValue(), oeH2scV0n2, a9wpCYS, i2 & Token.DOT);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx1, 38.0f);
                tjvwl tjvwlVar = kw71SC.f6rOkeW;
                xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(EffectDef_dw.kYyJL6z(wZgCypW3, tjvwlVar), 1.0f, XcKdE5p6S.rGxYDgGQl, tjvwlVar), false, null, null, oeH2scV0n, 15);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn2);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.tbvUv();
                } else {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
                if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
                i4 = 16;
                i3 = i;
                PoseTrack_kDhNd.f6rOkeW((PKZt48) jW6AA4Gg.l844Z.getValue(), clntcv2m.I0qEEqxL(), K1RHrz.wZgCypW(ag92vGOx1, 17.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3456, 0);
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(true);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 8.0f));
                PoseTrack_SOH0xex.whjgU(clntcv2m.KDTYvFGP(), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 56.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(38), null, zSYDwg6, null, EffectDef_swMCD5Wa.kYyJL6z(-1), null, EffectDef_swMCD5Wa.kYyJL6z(42), 0, false, 0, 0, null, null, a9wpCYS, 102261168, 48, 259752);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
            }
            iBVBL8 ibvbl8 = new iBVBL8(HyZdy, j2, 1);
            a9wpCYS2.IlzY9q(ibvbl8);
            NypfFTf = ibvbl8;
            xxxBs8 VqSO4Lt22 = MediaCodec_X5PRUel.VqSO4Lt(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(UgSSdblux2, (dLG4I) NypfFTf), 22.0f, 18.0f, 22.0f, 24.0f);
            uTZMx f6rOkeW22 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg22 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, VqSO4Lt22);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW22);
            PoseTrack_B4nhmkOZi b4nhmkOZi22 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi22, yzolvGg22);
            PoseTrack_B4nhmkOZi b4nhmkOZi32 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi32);
            PoseTrack_B4nhmkOZi b4nhmkOZi42 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, hnbcH4);
            wf0ukyY f6rOkeW32 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg32 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW32);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi22, yzolvGg32);
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi32);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, hnbcH22);
            String upperCase2 = clntcv2m.cs0u1pGu1().toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(11);
            ZSYDwg6 zSYDwg62 = ZSYDwg6.K9OlLG;
            PoseTrack_SOH0xex.whjgU(upperCase2, new LayoutWeightElement(1.0f, true), ThemeColorManager.getFixedKeyflowGreenComposeColor(), kYyJL6z2, null, zSYDwg62, lCFmWy0v.ETXmI, EffectDef_swMCD5Wa.kYyJL6z(2), null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 102261120, 0, 261672);
            l844Z(((Boolean) wZgCypW2.getValue()).booleanValue(), oeH2scV0n2, a9wpCYS, i2 & Token.DOT);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            xxxBs8 wZgCypW32 = K1RHrz.wZgCypW(ag92vGOx1, 38.0f);
            tjvwl tjvwlVar2 = kw71SC.f6rOkeW;
            xxxBs8 HFMOOd6dn22 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(EffectDef_dw.kYyJL6z(wZgCypW32, tjvwlVar2), 1.0f, XcKdE5p6S.rGxYDgGQl, tjvwlVar2), false, null, null, oeH2scV0n, 15);
            BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg42 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn22);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, ul9uLJUM22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi22, yzolvGg42);
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi32);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi42, hnbcH32);
            i4 = 16;
            i3 = i;
            PoseTrack_kDhNd.f6rOkeW((PKZt48) jW6AA4Gg.l844Z.getValue(), clntcv2m.I0qEEqxL(), K1RHrz.wZgCypW(ag92vGOx1, 17.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3456, 0);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 8.0f));
            PoseTrack_SOH0xex.whjgU(clntcv2m.KDTYvFGP(), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 56.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(38), null, zSYDwg62, null, EffectDef_swMCD5Wa.kYyJL6z(-1), null, EffectDef_swMCD5Wa.kYyJL6z(42), 0, false, 0, 0, null, null, a9wpCYS, 102261168, 48, 259752);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i3 = i;
            i4 = 16;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_VmFU5i(oeH2scV0n, oeH2scV0n2, i3, i4);
        }
    }

    public static final void HyZdy(LinkedHashMap linkedHashMap, HashSet hashSet, String str, int i) {
        List<wrznDVW> list;
        if (i < 32 && (list = (List) linkedHashMap.get(str)) != null) {
            for (wrznDVW wrzndvw : list) {
                hashSet.add(wrzndvw.f6rOkeW);
                HyZdy(linkedHashMap, hashSet, wrzndvw.f6rOkeW, i + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xx0 ICM9sxe(MediaCodec_CMVPZf8S cMVPZf8S, boolean Ads_z, int i, xx0 xx0Var) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (Ads_z) {
            int LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(2);
            z3 = cMVPZf8S.v1apS();
            i5 = cMVPZf8S.LjzdkTaiR(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (cMVPZf8S.v1apS()) {
                    i6 |= 1 << i7;
                }
            }
            for (int Ads_i8 = 0; Ads_i8 < 6; Ads_i8++) {
                iArr2[Ads_i8] = cMVPZf8S.LjzdkTaiR(8);
            }
            i2 = LjzdkTaiR2;
        } else {
            if (xx0Var == null) {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
                int LjzdkTaiR3 = cMVPZf8S.LjzdkTaiR(8);
                int UI_i9 = 0;
                for (int i10 = 0; i10 < i; i10++) {
                    if (cMVPZf8S.v1apS()) {
                        UI_i9 += 88;
                    }
                    if (cMVPZf8S.v1apS()) {
                        UI_i9 += 8;
                    }
                }
                cMVPZf8S.rGxYDgGQl(UI_i9);
                if (i > 0) {
                    int i11 = 8 - i;
                    cMVPZf8S.rGxYDgGQl(i11 + i11);
                }
                return new xx0(i2, z2, i3, i4, iArr, LjzdkTaiR3);
            }
            int i12 = xx0Var.f6rOkeW;
            z3 = xx0Var.whjgU;
            i5 = xx0Var.ezDzCv6;
            i6 = xx0Var.ul9uLJUM;
            iArr2 = xx0Var.l844Z;
            i2 = i12;
        }
        iArr = iArr2;
        z2 = z3;
        i3 = i5;
        i4 = i6;
        int LjzdkTaiR32 = cMVPZf8S.LjzdkTaiR(8);
        int i92 = 0;
        while (i10 < i) {
        }
        cMVPZf8S.rGxYDgGQl(i92);
        if (i > 0) {
        }
        return new xx0(i2, z2, i3, i4, iArr, LjzdkTaiR32);
    }

    public static float IexGxNR(float f, float... fArr) {
        for (float f2 : fArr) {
            f = Math.max(f, f2);
        }
        return f;
    }

    public static String IlzY9q(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                d41 d41Var = h41.AAWjF6fH;
                PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i2 >= length2) {
                        break;
                    }
                    int RJNeFuOXC = RJNeFuOXC(bArr, i2, length2, zArr);
                    if (RJNeFuOXC != length2) {
                        Integer valueOf = Integer.valueOf(RJNeFuOXC);
                        int length3 = objArr.length;
                        int i4 = i3 + 1;
                        int ul9uLJUM2 = a41.ul9uLJUM(length3, i4);
                        if (ul9uLJUM2 > length3) {
                            objArr = Arrays.copyOf(objArr, ul9uLJUM2);
                        }
                        objArr[i3] = valueOf;
                        i3 = i4;
                    }
                    i2 = RJNeFuOXC + 3;
                }
                l51 LjzdkTaiR2 = h41.LjzdkTaiR(i3, objArr);
                for (int i5 = 0; i5 < LjzdkTaiR2.ETXmI; i5++) {
                    if (((Integer) LjzdkTaiR2.get(i5)).intValue() + 3 < length) {
                        MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S(bArr, ((Integer) LjzdkTaiR2.get(i5)).intValue() + 3, length);
                        C9ZOf8Kr8 bZnQgG = bZnQgG(cMVPZf8S);
                        if (bZnQgG.f6rOkeW == 33 && bZnQgG.whjgU == 0) {
                            cMVPZf8S.rGxYDgGQl(4);
                            int LjzdkTaiR3 = cMVPZf8S.LjzdkTaiR(3);
                            cMVPZf8S.qLct9R1Ik();
                            xx0 ICM9sxe = ICM9sxe(cMVPZf8S, true, LjzdkTaiR3, null);
                            return q50.f6rOkeW(ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6, ICM9sxe.ul9uLJUM, ICM9sxe.l844Z, ICM9sxe.UgSSdblux);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static boolean JDp16(Xke4AdRM xke4AdRM) {
        xke4AdRM.getClass();
        String str = xke4AdRM.f6rOkeW;
        if (!rDKpR1(str)) {
            return false;
        }
        if (!str.equals("twitch")) {
            return true;
        }
        List list = rU4Rk7QB.f6rOkeW;
        return !rU4Rk7QB.f6rOkeW(xke4AdRM.whjgU);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tz0 JYycKj(byte[] bArr, int i, int i2, PoseTrack_BwRocq bwRocq) {
        int i3;
        boolean Ads_z;
        int i4;
        int i5;
        int i6;
        int i7;
        int u7AVZt5;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int u7AVZt52;
        int i12;
        float f;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        MediaCodec_y40 y40Var;
        int i20;
        int DataModel_i21;
        int i22;
        Analytics_xm xmVar;
        C9ZOf8Kr8 bZnQgG = bZnQgG(new MediaCodec_CMVPZf8S(bArr, i, i2));
        MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S(bArr, i + 2, i2);
        int i23 = 4;
        cMVPZf8S.rGxYDgGQl(4);
        int LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(3);
        int i24 = bZnQgG.whjgU;
        if (i24 == 0 || LjzdkTaiR2 != 7) {
            i3 = LjzdkTaiR2;
            Ads_z = false;
        } else {
            Ads_z = true;
            i3 = 7;
        }
        if (bwRocq != null) {
            h41 h41Var = (h41) bwRocq.ADIKda;
            if (!h41Var.isEmpty()) {
                i4 = ((zw0) h41Var.get(Math.min(i24, h41Var.size() - 1))).f6rOkeW;
                xx0 xx0Var = null;
                if (Ads_z) {
                    cMVPZf8S.qLct9R1Ik();
                    xx0Var = ICM9sxe(cMVPZf8S, true, i3, null);
                } else if (bwRocq != null) {
                    AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) bwRocq.AAWjF6fH;
                    int i25 = ((int[]) rzxh6a5.AAWjF6fH)[i4];
                    h41 h41Var2 = (h41) rzxh6a5.ADIKda;
                    if (h41Var2.size() > i25) {
                        xx0Var = (xx0) h41Var2.get(i25);
                    }
                }
                xx0 xx0Var2 = xx0Var;
                cMVPZf8S.u7AVZt5();
                if (Ads_z) {
                    int u7AVZt53 = cMVPZf8S.u7AVZt5();
                    if (u7AVZt53 == 3) {
                        cMVPZf8S.qLct9R1Ik();
                        u7AVZt53 = 3;
                    }
                    int u7AVZt54 = cMVPZf8S.u7AVZt5();
                    int u7AVZt55 = cMVPZf8S.u7AVZt5();
                    if (cMVPZf8S.v1apS()) {
                        int u7AVZt56 = cMVPZf8S.u7AVZt5();
                        int u7AVZt57 = cMVPZf8S.u7AVZt5();
                        int u7AVZt58 = cMVPZf8S.u7AVZt5();
                        int u7AVZt59 = cMVPZf8S.u7AVZt5();
                        i5 = u7AVZt54 - ((u7AVZt56 + u7AVZt57) * ((u7AVZt53 == 1 || u7AVZt53 == 2) ? 2 : 1));
                        i6 = u7AVZt55 - ((u7AVZt53 == 1 ? 2 : 1) * (u7AVZt58 + u7AVZt59));
                    } else {
                        i5 = u7AVZt54;
                        i6 = u7AVZt55;
                    }
                    int u7AVZt510 = cMVPZf8S.u7AVZt5();
                    i7 = u7AVZt54;
                    u7AVZt5 = cMVPZf8S.u7AVZt5();
                    Ads_i8 = u7AVZt55;
                    UI_i9 = i5;
                    i10 = u7AVZt510;
                } else {
                    int LjzdkTaiR3 = cMVPZf8S.v1apS() ? cMVPZf8S.LjzdkTaiR(8) : -1;
                    if (bwRocq != null && (xmVar = (Analytics_xm) bwRocq.QVd7WzeM) != null) {
                        if (LjzdkTaiR3 == -1) {
                            LjzdkTaiR3 = ((int[]) xmVar.QVd7WzeM)[i4];
                        }
                        if (LjzdkTaiR3 != -1) {
                            h41 h41Var3 = (h41) xmVar.AAWjF6fH;
                            if (h41Var3.size() > LjzdkTaiR3) {
                                ty0 ty0Var = (ty0) h41Var3.get(LjzdkTaiR3);
                                int i26 = ty0Var.f6rOkeW;
                                int i27 = ty0Var.ul9uLJUM;
                                int i28 = ty0Var.l844Z;
                                int i29 = ty0Var.whjgU;
                                i7 = i27;
                                Ads_i8 = i28;
                                u7AVZt5 = ty0Var.ezDzCv6;
                                UI_i9 = i7;
                                i10 = i29;
                                i6 = Ads_i8;
                            }
                        }
                    }
                    i6 = 0;
                    i10 = 0;
                    u7AVZt5 = 0;
                    UI_i9 = 0;
                    i7 = 0;
                    Ads_i8 = 0;
                }
                int u7AVZt511 = cMVPZf8S.u7AVZt5();
                if (Ads_z) {
                    int i30 = -1;
                    for (int i31 = true != cMVPZf8S.v1apS() ? i3 : 0; i31 <= i3; i31++) {
                        cMVPZf8S.u7AVZt5();
                        i30 = Math.max(cMVPZf8S.u7AVZt5(), i30);
                        cMVPZf8S.u7AVZt5();
                    }
                    i11 = i30;
                } else {
                    i11 = -1;
                }
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.u7AVZt5();
                if (cMVPZf8S.v1apS()) {
                    if (Ads_z && cMVPZf8S.v1apS()) {
                        cMVPZf8S.rGxYDgGQl(6);
                    } else if (cMVPZf8S.v1apS()) {
                        int i32 = 0;
                        while (i32 < i23) {
                            int i33 = 0;
                            while (i33 < 6) {
                                if (cMVPZf8S.v1apS()) {
                                    int min = Math.min(64, 1 << ((i32 + i32) + i23));
                                    if (i32 > 1) {
                                        cMVPZf8S.kYyJL6z();
                                    }
                                    for (int i34 = 0; i34 < min; i34++) {
                                        cMVPZf8S.kYyJL6z();
                                    }
                                } else {
                                    cMVPZf8S.u7AVZt5();
                                }
                                i33 += i32 == 3 ? 3 : 1;
                                i23 = 4;
                            }
                            i32++;
                            i23 = 4;
                        }
                    }
                }
                cMVPZf8S.rGxYDgGQl(2);
                if (cMVPZf8S.v1apS()) {
                    cMVPZf8S.rGxYDgGQl(8);
                    cMVPZf8S.u7AVZt5();
                    cMVPZf8S.u7AVZt5();
                    cMVPZf8S.qLct9R1Ik();
                }
                u7AVZt52 = cMVPZf8S.u7AVZt5();
                int[] iArr = new int[0];
                int[] iArr2 = new int[0];
                i12 = 0;
                int i35 = -1;
                int i36 = -1;
                while (i12 < u7AVZt52) {
                    if (i12 == 0 || !cMVPZf8S.v1apS()) {
                        i20 = u7AVZt52;
                        DataModel_i21 = i4;
                        int u7AVZt512 = cMVPZf8S.u7AVZt5();
                        int u7AVZt513 = cMVPZf8S.u7AVZt5();
                        int[] iArr3 = new int[u7AVZt512];
                        int i37 = 0;
                        while (i37 < u7AVZt512) {
                            iArr3[i37] = (i37 > 0 ? iArr3[i37 - 1] : 0) - (cMVPZf8S.u7AVZt5() + 1);
                            cMVPZf8S.qLct9R1Ik();
                            i37++;
                        }
                        int[] iArr4 = new int[u7AVZt513];
                        int i38 = 0;
                        while (i38 < u7AVZt513) {
                            iArr4[i38] = cMVPZf8S.u7AVZt5() + 1 + (i38 > 0 ? iArr4[i38 - 1] : 0);
                            cMVPZf8S.qLct9R1Ik();
                            i38++;
                        }
                        i36 = u7AVZt513;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        i35 = u7AVZt512;
                    } else {
                        int i39 = i35 + i36;
                        boolean v1apS2 = cMVPZf8S.v1apS();
                        int u7AVZt514 = cMVPZf8S.u7AVZt5() + 1;
                        int i40 = 1 - ((v1apS2 ? 1 : 0) + (v1apS2 ? 1 : 0));
                        i20 = u7AVZt52;
                        int i41 = i39 + 1;
                        DataModel_i21 = i4;
                        boolean[] zArr = new boolean[i41];
                        for (int i42 = 0; i42 <= i39; i42++) {
                            if (cMVPZf8S.v1apS()) {
                                zArr[i42] = true;
                            } else {
                                zArr[i42] = cMVPZf8S.v1apS();
                            }
                        }
                        int i43 = i36 - 1;
                        int[] iArr5 = new int[i41];
                        int[] iArr6 = new int[i41];
                        int i44 = 0;
                        while (true) {
                            i22 = i40 * u7AVZt514;
                            if (i43 < 0) {
                                break;
                            }
                            int i45 = iArr2[i43] + i22;
                            if (i45 < 0 && zArr[i35 + i43]) {
                                iArr5[i44] = i45;
                                i44++;
                            }
                            i43--;
                        }
                        if (i22 < 0 && zArr[i39]) {
                            iArr5[i44] = i22;
                            i44++;
                        }
                        int[] iArr7 = iArr;
                        int i46 = i44;
                        for (int i47 = 0; i47 < i35; i47++) {
                            int i48 = iArr7[i47] + i22;
                            if (i48 < 0 && zArr[i47]) {
                                iArr5[i46] = i48;
                                i46++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr5, i46);
                        int i49 = 0;
                        for (int i50 = i35 - 1; i50 >= 0; i50--) {
                            int DataModel_i51 = iArr7[i50] + i22;
                            if (DataModel_i51 > 0 && zArr[i50]) {
                                iArr6[i49] = DataModel_i51;
                                i49++;
                            }
                        }
                        if (i22 > 0 && zArr[i39]) {
                            iArr6[i49] = i22;
                            i49++;
                        }
                        int UI_i52 = i49;
                        for (int i53 = 0; i53 < i36; i53++) {
                            int i54 = iArr2[i53] + i22;
                            if (i54 > 0 && zArr[i35 + i53]) {
                                iArr6[UI_i52] = i54;
                                UI_i52++;
                            }
                        }
                        iArr2 = Arrays.copyOf(iArr6, UI_i52);
                        i35 = i46;
                        i36 = UI_i52;
                        iArr = copyOf;
                    }
                    i12++;
                    u7AVZt52 = i20;
                    i4 = DataModel_i21;
                }
                int i55 = i4;
                if (cMVPZf8S.v1apS()) {
                    int u7AVZt515 = cMVPZf8S.u7AVZt5();
                    for (int i56 = 0; i56 < u7AVZt515; i56++) {
                        cMVPZf8S.rGxYDgGQl(u7AVZt511 + 5);
                    }
                }
                cMVPZf8S.rGxYDgGQl(2);
                float f2 = 1.0f;
                if (cMVPZf8S.v1apS()) {
                    f = 1.0f;
                    i13 = i6;
                    i14 = -1;
                    i15 = -1;
                    i16 = -1;
                } else {
                    if (cMVPZf8S.v1apS()) {
                        int LjzdkTaiR4 = cMVPZf8S.LjzdkTaiR(8);
                        if (LjzdkTaiR4 == 255) {
                            int LjzdkTaiR5 = cMVPZf8S.LjzdkTaiR(16);
                            int LjzdkTaiR6 = cMVPZf8S.LjzdkTaiR(16);
                            if (LjzdkTaiR5 != 0 && LjzdkTaiR6 != 0) {
                                f2 = LjzdkTaiR5 / LjzdkTaiR6;
                            }
                        } else if (LjzdkTaiR4 < 17) {
                            f2 = K9OlLG[LjzdkTaiR4];
                        } else {
                            cJndfciT.u7AVZt5("Unexpected aspect_ratio_idc value: ", LjzdkTaiR4, new StringBuilder(String.valueOf(LjzdkTaiR4).length() + 35));
                        }
                    }
                    if (cMVPZf8S.v1apS()) {
                        cMVPZf8S.qLct9R1Ik();
                    }
                    if (cMVPZf8S.v1apS()) {
                        cMVPZf8S.rGxYDgGQl(3);
                        i19 = true != cMVPZf8S.v1apS() ? 2 : 1;
                        if (cMVPZf8S.v1apS()) {
                            int LjzdkTaiR7 = cMVPZf8S.LjzdkTaiR(8);
                            int LjzdkTaiR8 = cMVPZf8S.LjzdkTaiR(8);
                            cMVPZf8S.rGxYDgGQl(8);
                            i17 = ak1.whjgU(LjzdkTaiR7);
                            i18 = ak1.ezDzCv6(LjzdkTaiR8);
                        } else {
                            i17 = -1;
                            i18 = -1;
                        }
                    } else {
                        if (bwRocq != null && (y40Var = (MediaCodec_y40) bwRocq.ETXmI) != null) {
                            int i57 = ((int[]) y40Var.QVd7WzeM)[i55];
                            h41 h41Var4 = (h41) y40Var.AAWjF6fH;
                            if (h41Var4.size() > i57) {
                                d01 d01Var = (d01) h41Var4.get(i57);
                                int i58 = d01Var.f6rOkeW;
                                int i59 = d01Var.whjgU;
                                i18 = d01Var.ezDzCv6;
                                i17 = i58;
                                i19 = i59;
                            }
                        }
                        i17 = -1;
                        i18 = -1;
                        i19 = -1;
                    }
                    if (cMVPZf8S.v1apS()) {
                        cMVPZf8S.u7AVZt5();
                        cMVPZf8S.u7AVZt5();
                    }
                    cMVPZf8S.qLct9R1Ik();
                    if (cMVPZf8S.v1apS()) {
                        i6 += i6;
                    }
                    i14 = i17;
                    i16 = i18;
                    f = f2;
                    i15 = i19;
                    i13 = i6;
                }
                return new tz0(i3, xx0Var2, i10, u7AVZt5, UI_i9, i13, i7, Ads_i8, f, i11, i14, i15, i16);
            }
        }
        i4 = 0;
        xx0 xx0Var3 = null;
        if (Ads_z) {
        }
        xx0 xx0Var22 = xx0Var3;
        cMVPZf8S.u7AVZt5();
        if (Ads_z) {
        }
        int u7AVZt5112 = cMVPZf8S.u7AVZt5();
        if (Ads_z) {
        }
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.u7AVZt5();
        if (cMVPZf8S.v1apS()) {
        }
        cMVPZf8S.rGxYDgGQl(2);
        if (cMVPZf8S.v1apS()) {
        }
        u7AVZt52 = cMVPZf8S.u7AVZt5();
        int[] iArr8 = new int[0];
        int[] iArr22 = new int[0];
        i12 = 0;
        int i352 = -1;
        int i362 = -1;
        while (i12 < u7AVZt52) {
        }
        int i552 = i4;
        if (cMVPZf8S.v1apS()) {
        }
        cMVPZf8S.rGxYDgGQl(2);
        float f22 = 1.0f;
        if (cMVPZf8S.v1apS()) {
        }
        return new tz0(i3, xx0Var22, i10, u7AVZt5, UI_i9, i13, i7, Ads_i8, f, i11, i14, i15, i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r33v0, types: [dLG4I, java.lang.Object] */
    public static Analytics_xm Je7HgT(List list, Map map, dLG4I dlg4i) {
        m9fuUr nRQYckxJL;
        AssetMgmt_rZXh6A5 rzxh6a5;
        int i;
        b828m b828mVar;
        String str;
        list.getClass();
        map.getClass();
        dlg4i.getClass();
        if (!ADIKda(list)) {
            return new Analytics_xm(list, map);
        }
        HashSet hashSet = new HashSet();
        AssetMgmt_rZXh6A5 rzxh6a52 = new AssetMgmt_rZXh6A5(list);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (rzxh6a52.LyrUgTu(wrzndvw)) {
                hashSet.add(wrzndvw.f6rOkeW);
                wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, true, false, false, null, null, null, null, null, false, null, 2095103);
            }
            arrayList.add(wrzndvw);
        }
        AssetMgmt_rZXh6A5 rzxh6a53 = new AssetMgmt_rZXh6A5(arrayList);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap(map);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wrznDVW wrzndvw2 = (wrznDVW) obj;
            if (!(wrzndvw2.ul9uLJUM instanceof Qcmk62)) {
                int i4 = i2;
                wrznDVW wrzndvw3 = wrzndvw2;
                ?? r14 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i4 >= 32 || (str = wrzndvw3.AAWjF6fH) == null || str.equals(wrzndvw3.f6rOkeW) || !rzxh6a53.UgSSdblux(i2, str) || (wrzndvw3 = (wrznDVW) ((LinkedHashMap) rzxh6a53.ADIKda).get(str)) == null) {
                        break;
                    }
                    if (r14 == 0) {
                        r14 = new ArrayList(2);
                    }
                    r14.add(wrzndvw3);
                    i4 = i5;
                    r14 = r14;
                }
                r14 = iSrlW8ZYG.ADIKda;
                if (!r14.isEmpty() && (nRQYckxJL = nRQYckxJL(map, hashSet, wrzndvw2)) != null) {
                    k2Ltq f6rOkeW2 = wrzndvw2.f6rOkeW();
                    if (wrzndvw2.ul9uLJUM instanceof WqvhZ9) {
                        DataModel_yluye yluyeVar = (DataModel_yluye) dlg4i.invoke(wrzndvw2);
                        rzxh6a5 = rzxh6a53;
                        i = size;
                        b828mVar = new b828m(((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue(), TimelineKeyframeEngine.ezDzCv6, 4);
                    } else {
                        rzxh6a5 = rzxh6a53;
                        i = size;
                        b828mVar = null;
                    }
                    for (wrznDVW wrzndvw4 : r14) {
                        String str2 = wrzndvw4.f6rOkeW;
                        Object obj2 = hashMap.get(str2);
                        if (obj2 == null) {
                            DataModel_yluye yluyeVar2 = (DataModel_yluye) dlg4i.invoke(wrzndvw4);
                            float floatValue = ((Number) yluyeVar2.ADIKda).floatValue();
                            float floatValue2 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                            m9fuUr nRQYckxJL2 = nRQYckxJL(map, hashSet, wrzndvw4);
                            m9fuUr m9fuur = nRQYckxJL2 == null ? wrzndvw4.l844Z : nRQYckxJL2;
                            obj2 = new gxyqcTMAJ(PoseTrack_ATPsxy9L.u7AVZt5(m9fuur, floatValue, floatValue2), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, PoseTrack_ATPsxy9L.LyrUgTu(m9fuur));
                            hashMap.put(str2, obj2);
                        }
                        nRQYckxJL = ((gxyqcTMAJ) obj2).ezDzCv6(nRQYckxJL, f6rOkeW2.whjgU(), f6rOkeW2.f6rOkeW(), b828mVar);
                    }
                    hashMap2.put(wrzndvw2.f6rOkeW, nRQYckxJL);
                    rzxh6a53 = rzxh6a5;
                    size = i;
                    i2 = 0;
                }
            }
        }
        return new Analytics_xm(arrayList, hashMap2);
    }

    public static final void K9OlLG(HashSet hashSet, HashSet hashSet2, z5lAflaR z5laflar, Graphics_LOUczobE lOUczobE, HashMap hashMap, ArrayList arrayList, Analytics_xm xmVar, HashMap hashMap2, wrznDVW wrzndvw, String str, float f, int i) {
        String str2;
        wrznDVW whjgU2;
        HashMap hashMap3 = hashMap;
        String str3 = wrzndvw.f6rOkeW;
        if (hashSet.contains(str3)) {
            return;
        }
        HashSet hashSet3 = hashSet2;
        if (!hashSet3.contains(str3) || i >= 32) {
            hashSet.add(str3);
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.AAWjF6fH, str)) {
                str2 = str3;
                whjgU2 = wrzndvw;
            } else {
                str2 = str3;
                whjgU2 = wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, str, null, false, false, false, null, null, null, null, null, false, null, 2096639);
            }
            arrayList.add(whjgU2);
            if (f == 1.0f) {
                return;
            }
            m9fuUr m9fuur = (m9fuUr) ((Map) xmVar.QVd7WzeM).get(str2);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            m9fuUr m9fuur2 = m9fuur;
            hashMap2.put(str2, m9fuUr.f6rOkeW(m9fuur2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, m9fuur2.UgSSdblux * f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015));
            return;
        }
        z5lAflaR z5laflar2 = z5laflar;
        if (!((Boolean) z5laflar2.invoke(wrzndvw)).booleanValue()) {
            wZgCypW(hashSet, hashMap3, wrzndvw, i);
            return;
        }
        hashSet.add(str3);
        Graphics_LOUczobE lOUczobE2 = lOUczobE;
        float floatValue = ((Number) lOUczobE2.invoke(wrzndvw)).floatValue() * f;
        ArrayList arrayList2 = (ArrayList) hashMap3.get(str3);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                K9OlLG(hashSet, hashSet3, z5laflar2, lOUczobE2, hashMap3, arrayList, xmVar, hashMap2, (wrznDVW) arrayList2.get(i2), str, floatValue, i + 1);
                hashSet3 = hashSet2;
                z5laflar2 = z5laflar;
                lOUczobE2 = lOUczobE;
                hashMap3 = hashMap;
                i2 = i3;
            }
        }
    }

    public static final ArrayList LjzdkTaiR(g31EN g31en) {
        g31en.getClass();
        MKA2OqNGg jaf6vzc1U = ((v9ecn1GaI) g31en).jaf6vzc1U();
        boolean lfEweIeJ = lfEweIeJ(jaf6vzc1U);
        NKoo5yoFF nKoo5yoFF = (NKoo5yoFF) jaf6vzc1U.wZgCypW();
        vu2EyTO vu2eyto = (vu2EyTO) nKoo5yoFF.AAWjF6fH;
        ArrayList arrayList = new ArrayList(vu2eyto.QVd7WzeM);
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) nKoo5yoFF.get(i2);
            arrayList.add(lfEweIeJ ? mKA2OqNGg.ETXmI() : mKA2OqNGg.yzolvGg());
        }
        return arrayList;
    }

    public static final boolean LyrUgTu(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((wrznDVW) it.next()).ul9uLJUM instanceof uPkbNEF) {
                return true;
            }
        }
        return false;
    }

    public static int M2b6zB(i42 i42Var) {
        String y5Wb1RRUB = y5Wb1RRUB(i42Var);
        if (Objects.equals(y5Wb1RRUB, "video/avc")) {
            return 1;
        }
        return (Objects.equals(y5Wb1RRUB, "video/hevc") || Objects.equals(y5Wb1RRUB, "video/vvc")) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList NypfFTf(Timeline_CIEeezFy cIEeezFy, long j) {
        ArrayList arrayList;
        Iterator it;
        DataModel_yluye yluyeVar;
        long j2;
        long j3;
        long j4;
        wGMl1V HFMOOd6dn2;
        long j5;
        long j6;
        Float f;
        boolean isEmpty;
        List list;
        float j8bBm6Bc;
        long j7;
        lHeGSFXII lhegsfxii;
        double d;
        dLG4I dlg4i;
        KXPxCb4jI kXPxCb4jI;
        long j8;
        long j9;
        long j10;
        dLG4I dlg4i2;
        KXPxCb4jI kXPxCb4jI2;
        Timeline_CIEeezFy cIEeezFy2 = cIEeezFy;
        long j11 = j;
        cIEeezFy2.getClass();
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy2, 1);
        List list2 = cIEeezFy2.f6rOkeW;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it2.next();
            Map map = cIEeezFy2.yzolvGg;
            String str = wrzndvw.f6rOkeW;
            long j12 = wrzndvw.pCMOplmOO;
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            if (!EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || (bR5hKZl9 instanceof FLGIkr)) {
                boolean Ads_z = bR5hKZl9 instanceof hXQHzPE1;
                if (Ads_z) {
                    hXQHzPE1 hxqhzpe1 = (hXQHzPE1) bR5hKZl9;
                    yluyeVar = new DataModel_yluye(hxqhzpe1.whjgU, Long.valueOf(hxqhzpe1.ezDzCv6));
                    arrayList = arrayList2;
                    it = it2;
                } else if (bR5hKZl9 instanceof FLGIkr) {
                    FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
                    arrayList = arrayList2;
                    it = it2;
                    yluyeVar = new DataModel_yluye(fLGIkr.whjgU, Long.valueOf(fLGIkr.l844Z));
                }
                String str2 = (String) yluyeVar.ADIKda;
                long longValue = ((Number) yluyeVar.AAWjF6fH).longValue();
                if (FrFCZD.M2b6zB(str2)) {
                    list = list2;
                } else {
                    if (Ads_z) {
                        j2 = 0;
                        j4 = ((hXQHzPE1) bR5hKZl9).l844Z;
                    } else {
                        j2 = 0;
                        if (bR5hKZl9 instanceof FLGIkr) {
                            j4 = ((FLGIkr) bR5hKZl9).UgSSdblux;
                        } else {
                            j3 = longValue;
                            j4 = 0;
                            HFMOOd6dn2 = pE6DD.HFMOOd6dn(list2, wrzndvw, j11, null);
                            long max = HFMOOd6dn2 != null ? j12 : Math.max(j12, HFMOOd6dn2.ADIKda);
                            j5 = wrzndvw.ADIKda;
                            if (j5 == j2) {
                                j5 = j;
                            }
                            if (HFMOOd6dn2 != null) {
                                j6 = max;
                            } else {
                                j6 = max;
                                j5 = Math.min(j5, HFMOOd6dn2.AAWjF6fH + 1);
                            }
                            f = (Float) cIEeezFy2.v1apS.get(str);
                            str.getClass();
                            isEmpty = qf9sqxl.UgSSdblux(str, "audio:volume").isEmpty();
                            list = list2;
                            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f == null ? f.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f);
                            if (j8bBm6Bc <= TimelineKeyframeEngine.ezDzCv6 || !isEmpty) {
                                f1nT5 f1nt5 = !isEmpty ? null : new f1nT5(0, qf9sqxl, wrzndvw, f);
                                if (j5 > j) {
                                    j5 = j;
                                }
                                if (qf9sqxl.UgSSdblux(str, "time:remap").isEmpty()) {
                                    if (bR5hKZl9 instanceof FLGIkr) {
                                        FLGIkr fLGIkr2 = (FLGIkr) bR5hKZl9;
                                        j7 = j5;
                                        lhegsfxii = new lHeGSFXII(fLGIkr2.l844Z, fLGIkr2.UgSSdblux);
                                    } else {
                                        j7 = j5;
                                        if (Ads_z) {
                                            hXQHzPE1 hxqhzpe12 = (hXQHzPE1) bR5hKZl9;
                                            lhegsfxii = new lHeGSFXII(hxqhzpe12.ezDzCv6, hxqhzpe12.l844Z);
                                        } else {
                                            lhegsfxii = null;
                                        }
                                    }
                                    final List UgSSdblux2 = qf9sqxl.UgSSdblux(str, "time:remap");
                                    final double d2 = lhegsfxii != null ? lhegsfxii.whjgU : j2;
                                    final double d3 = j12;
                                    if (lhegsfxii != null) {
                                        long j13 = lhegsfxii.f6rOkeW;
                                        if (j13 > j2) {
                                            d = j13;
                                            final double d4 = d;
                                            dlg4i = (!UgSSdblux2.isEmpty() || lhegsfxii == null) ? new dLG4I() { // from class: t95pQV
                                                @Override // defpackage.dLG4I
                                                public final Object invoke(Object obj) {
                                                    return Double.valueOf(EffectDef_p54LN8d.lfEweIeJ((((Double) obj).doubleValue() - d3) + d2, 0.0d, d4));
                                                }
                                            } : new dLG4I() { // from class: UpoTCU42
                                                @Override // defpackage.dLG4I
                                                public final Object invoke(Object obj) {
                                                    double doubleValue = ((Double) obj).doubleValue();
                                                    long floor = (long) Math.floor(doubleValue);
                                                    double d5 = doubleValue - floor;
                                                    float f2 = (float) ((doubleValue - d3) + d2);
                                                    return Double.valueOf(EffectDef_p54LN8d.lfEweIeJ(((DepthMeshTextureRenderer.lfEweIeJ(r0, floor + 1, f2) - r1) * d5) + DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux2, floor, f2), 0.0d, d4));
                                                }
                                            };
                                        }
                                    }
                                    d = Double.MAX_VALUE;
                                    final double d42 = d;
                                    if (UgSSdblux2.isEmpty()) {
                                    }
                                } else {
                                    j7 = j5;
                                    dlg4i = null;
                                }
                                long j14 = (j6 - j12) + j4;
                                if (j3 >= j2) {
                                    j9 = j7;
                                    j8 = j2;
                                    dlg4i2 = dlg4i;
                                    j10 = j6;
                                } else {
                                    j8 = j3;
                                    j9 = j7;
                                    j10 = j6;
                                    dlg4i2 = dlg4i;
                                }
                                kXPxCb4jI = new KXPxCb4jI(str2, j10, j9, j14, j8bBm6Bc, f1nt5, dlg4i2, j8);
                                if (j9 > j10 && j3 != j2) {
                                    kXPxCb4jI2 = kXPxCb4jI;
                                    if (kXPxCb4jI2 == null) {
                                        arrayList.add(kXPxCb4jI2);
                                    }
                                    cIEeezFy2 = cIEeezFy;
                                    j11 = j;
                                    arrayList2 = arrayList;
                                    it2 = it;
                                    list2 = list;
                                }
                            }
                        }
                    }
                    j3 = longValue;
                    HFMOOd6dn2 = pE6DD.HFMOOd6dn(list2, wrzndvw, j11, null);
                    if (HFMOOd6dn2 != null) {
                    }
                    j5 = wrzndvw.ADIKda;
                    if (j5 == j2) {
                    }
                    if (HFMOOd6dn2 != null) {
                    }
                    f = (Float) cIEeezFy2.v1apS.get(str);
                    str.getClass();
                    isEmpty = qf9sqxl.UgSSdblux(str, "audio:volume").isEmpty();
                    list = list2;
                    j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f == null ? f.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f);
                    if (j8bBm6Bc <= TimelineKeyframeEngine.ezDzCv6) {
                    }
                    if (!isEmpty) {
                    }
                    if (j5 > j) {
                    }
                    if (qf9sqxl.UgSSdblux(str, "time:remap").isEmpty()) {
                    }
                    long j142 = (j6 - j12) + j4;
                    if (j3 >= j2) {
                    }
                    kXPxCb4jI = new KXPxCb4jI(str2, j10, j9, j142, j8bBm6Bc, f1nt5, dlg4i2, j8);
                    if (j9 > j10) {
                        kXPxCb4jI2 = kXPxCb4jI;
                        if (kXPxCb4jI2 == null) {
                        }
                        cIEeezFy2 = cIEeezFy;
                        j11 = j;
                        arrayList2 = arrayList;
                        it2 = it;
                        list2 = list;
                    }
                }
                kXPxCb4jI2 = null;
                if (kXPxCb4jI2 == null) {
                }
                cIEeezFy2 = cIEeezFy;
                j11 = j;
                arrayList2 = arrayList;
                it2 = it;
                list2 = list;
            }
            list = list2;
            arrayList = arrayList2;
            it = it2;
            kXPxCb4jI2 = null;
            if (kXPxCb4jI2 == null) {
            }
            cIEeezFy2 = cIEeezFy;
            j11 = j;
            arrayList2 = arrayList;
            it2 = it;
            list2 = list;
        }
        return arrayList2;
    }

    public static QMm6QO Nz1TwXGk(String str, r6tv99dhV r6tv99dhv, BiWD0 biWD0, p1HJVeMJ1 p1hjvemj1, dLG4I dlg4i, LinkedHashMap linkedHashMap, long j, HZG6iE9 hZG6iE9, String str2, String str3, float f, yLL1s yll1s, xvIt4wS4 xvit4ws4, List list, int i) {
        return new QMm6QO(str, r6tv99dhv, biWD0, p1hjvemj1, dlg4i, (pqQzwqi3) P70L5.EdgpIq(str2, linkedHashMap), str3, f, yll1s, (i & 4096) != 0 ? null : ZD4P9q.UgSSdblux, (i & 8192) != 0 ? xvIt4wS4.ADIKda : xvit4ws4, (i & 16384) != 0 ? iSrlW8ZYG.ADIKda : list, j, hZG6iE9);
    }

    public static float[] O6GpiiET(ArrayList arrayList, float f) {
        int size = arrayList.size();
        float[] fArr = l844Z;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float[] w1oFEcp8 = w1oFEcp8((IYhew0) obj, f, false);
            float[] fArr2 = new float[9];
            for (int i2 = 0; i2 < 3; i2++) {
                for (int i3 = 0; i3 < 3; i3++) {
                    float f2 = TimelineKeyframeEngine.ezDzCv6;
                    for (int i4 = 0; i4 < 3; i4++) {
                        f2 += w1oFEcp8[(i4 * 3) + i3] * fArr[(i2 * 3) + i4];
                    }
                    fArr2[(i2 * 3) + i3] = f2;
                }
            }
            fArr = fArr2;
        }
        return fArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_BwRocq OR3ZV9Ue(byte[] bArr, int i, int i2) {
        int[] iArr;
        MediaCodec_y40 y40Var;
        boolean Ads_z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        int Ads_i8;
        int[] iArr2;
        boolean[][] zArr;
        l51 l51Var;
        boolean[][] zArr2;
        int[] iArr3;
        int UI_i9;
        int i10;
        int i11;
        boolean v1apS2;
        int i12;
        int i13;
        int i14;
        int i15;
        int u7AVZt5;
        int i16;
        int i17;
        boolean Ads_z4;
        boolean z5;
        MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S(bArr, i, i2);
        bZnQgG(cMVPZf8S);
        cMVPZf8S.rGxYDgGQl(4);
        boolean v1apS3 = cMVPZf8S.v1apS();
        boolean v1apS4 = cMVPZf8S.v1apS();
        int LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(6);
        int i18 = LjzdkTaiR2 + 1;
        int LjzdkTaiR3 = cMVPZf8S.LjzdkTaiR(3);
        cMVPZf8S.rGxYDgGQl(17);
        xx0 ICM9sxe = ICM9sxe(cMVPZf8S, true, LjzdkTaiR3, null);
        for (int i19 = true != cMVPZf8S.v1apS() ? LjzdkTaiR3 : 0; i19 <= LjzdkTaiR3; i19++) {
            cMVPZf8S.u7AVZt5();
            cMVPZf8S.u7AVZt5();
            cMVPZf8S.u7AVZt5();
        }
        int LjzdkTaiR4 = cMVPZf8S.LjzdkTaiR(6);
        int u7AVZt52 = cMVPZf8S.u7AVZt5() + 1;
        int i20 = 6;
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(h41.VqSO4Lt(ICM9sxe), new int[1]);
        boolean z6 = i18 >= 2 && u7AVZt52 >= 2;
        boolean z7 = v1apS3 && v1apS4;
        int DataModel_i21 = LjzdkTaiR4 + 1;
        if (!z6 || !z7 || DataModel_i21 < i18) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, u7AVZt52, DataModel_i21);
        int i22 = 1;
        int[] iArr5 = new int[u7AVZt52];
        int[] iArr6 = new int[u7AVZt52];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i23 = 1; i23 < u7AVZt52; i23++) {
            int i24 = 0;
            for (int i25 = 0; i25 <= LjzdkTaiR4; i25++) {
                if (cMVPZf8S.v1apS()) {
                    iArr4[i23][i24] = i25;
                    iArr6[i23] = i25;
                    i24++;
                }
                iArr5[i23] = i24;
            }
        }
        if (cMVPZf8S.v1apS()) {
            cMVPZf8S.rGxYDgGQl(64);
            if (cMVPZf8S.v1apS()) {
                cMVPZf8S.u7AVZt5();
            }
            int u7AVZt53 = cMVPZf8S.u7AVZt5();
            int i26 = 0;
            while (i26 < u7AVZt53) {
                cMVPZf8S.u7AVZt5();
                if (i26 == 0 || cMVPZf8S.v1apS()) {
                    boolean v1apS5 = cMVPZf8S.v1apS();
                    boolean v1apS6 = cMVPZf8S.v1apS();
                    z5 = v1apS5;
                    Ads_z4 = v1apS6;
                    if (v1apS5 || v1apS6) {
                        v1apS2 = cMVPZf8S.v1apS();
                        if (v1apS2) {
                            cMVPZf8S.rGxYDgGQl(19);
                        }
                        cMVPZf8S.rGxYDgGQl(8);
                        if (v1apS2) {
                            cMVPZf8S.rGxYDgGQl(4);
                        }
                        cMVPZf8S.rGxYDgGQl(15);
                        i13 = v1apS5;
                        i12 = v1apS6;
                        i14 = 0;
                        while (i14 <= LjzdkTaiR3) {
                            if (cMVPZf8S.v1apS() || cMVPZf8S.v1apS()) {
                                cMVPZf8S.u7AVZt5();
                            } else if (cMVPZf8S.v1apS()) {
                                i15 = i26;
                                u7AVZt5 = 0;
                                int[][] iArr7 = iArr4;
                                i16 = i13 + i12;
                                int[] iArr8 = iArr6;
                                i17 = 0;
                                while (i17 < i16) {
                                    int i27 = i16;
                                    for (int i28 = 0; i28 <= u7AVZt5; i28++) {
                                        cMVPZf8S.u7AVZt5();
                                        cMVPZf8S.u7AVZt5();
                                        if (v1apS2) {
                                            cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                        }
                                        cMVPZf8S.qLct9R1Ik();
                                    }
                                    i17++;
                                    i16 = i27;
                                }
                                i14++;
                                iArr4 = iArr7;
                                i26 = i15;
                                iArr6 = iArr8;
                            }
                            i15 = i26;
                            u7AVZt5 = cMVPZf8S.u7AVZt5();
                            int[][] iArr72 = iArr4;
                            i16 = i13 + i12;
                            int[] iArr82 = iArr6;
                            i17 = 0;
                            while (i17 < i16) {
                            }
                            i14++;
                            iArr4 = iArr72;
                            i26 = i15;
                            iArr6 = iArr82;
                        }
                        i26++;
                    }
                } else {
                    z5 = false;
                    Ads_z4 = false;
                }
                v1apS2 = false;
                i13 = z5;
                i12 = Ads_z4;
                i14 = 0;
                while (i14 <= LjzdkTaiR3) {
                }
                i26++;
            }
        }
        int[][] iArr9 = iArr4;
        int[] iArr10 = iArr6;
        if (!cMVPZf8S.v1apS()) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int i29 = cMVPZf8S.yzolvGg;
        if (i29 > 0) {
            cMVPZf8S.rGxYDgGQl(8 - i29);
        }
        xx0 ICM9sxe2 = ICM9sxe(cMVPZf8S, false, LjzdkTaiR3, ICM9sxe);
        boolean v1apS7 = cMVPZf8S.v1apS();
        boolean[] zArr3 = new boolean[16];
        int i30 = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            boolean v1apS8 = cMVPZf8S.v1apS();
            zArr3[i31] = v1apS8;
            if (v1apS8) {
                i30++;
            }
        }
        if (i30 == 0 || !zArr3[1]) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int i32 = i30 + 1;
        int[] iArr11 = new int[i30];
        for (int i33 = 0; i33 < i30 - (v1apS7 ? 1 : 0); i33++) {
            iArr11[i33] = cMVPZf8S.LjzdkTaiR(3);
        }
        int[] iArr12 = new int[i32];
        if (v1apS7) {
            for (int i34 = 1; i34 < i30; i34++) {
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr12[i34] = iArr11[i35] + 1 + iArr12[i34];
                }
            }
            iArr12[i30] = 6;
        }
        int[][] iArr13 = (int[][]) Array.newInstance((Class<?>) cls, i18, i30);
        int[] iArr14 = new int[i18];
        iArr14[0] = 0;
        boolean v1apS9 = cMVPZf8S.v1apS();
        int i36 = 1;
        while (i36 < i18) {
            if (v1apS9) {
                iArr14[i36] = cMVPZf8S.LjzdkTaiR(i20);
            } else {
                iArr14[i36] = i36;
            }
            if (v1apS7) {
                i11 = i36;
                for (int i37 = 0; i37 < i30; i37++) {
                    iArr13[i11][i37] = (iArr14[i11] & ((1 << iArr12[r32]) - 1)) >> iArr12[i37];
                }
            } else {
                int i38 = 0;
                while (i38 < i30) {
                    iArr13[i36][i38] = cMVPZf8S.LjzdkTaiR(iArr11[i38] + 1);
                    i38++;
                    i36 = i36;
                }
                i11 = i36;
            }
            i36 = i11 + 1;
            i20 = 6;
        }
        int[] iArr15 = new int[DataModel_i21];
        int i39 = 1;
        int i40 = 0;
        while (i40 < i18) {
            iArr15[iArr14[i40]] = -1;
            int[] iArr16 = iArr15;
            int i41 = 0;
            int i42 = 0;
            while (i41 < 16) {
                if (zArr3[i41]) {
                    i10 = i22;
                    if (i41 == i10) {
                        iArr16[iArr14[i40]] = iArr13[i40][i42];
                        i41 = i10;
                    }
                    i42++;
                } else {
                    i10 = i22;
                }
                i41 += i10;
                i22 = i10;
            }
            if (i40 > 0) {
                int i43 = 0;
                while (true) {
                    if (i43 >= i40) {
                        i39++;
                        break;
                    }
                    int i44 = i43;
                    if (iArr16[iArr14[i40]] == iArr16[iArr14[i43]]) {
                        break;
                    }
                    i43 = i44 + 1;
                }
            }
            i40++;
            iArr15 = iArr16;
            i22 = 1;
        }
        int[] iArr17 = iArr15;
        int LjzdkTaiR5 = cMVPZf8S.LjzdkTaiR(4);
        if (i39 < 2 || LjzdkTaiR5 == 0) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int[] iArr18 = new int[i39];
        for (int i45 = 0; i45 < i39; i45++) {
            iArr18[i45] = cMVPZf8S.LjzdkTaiR(LjzdkTaiR5);
        }
        int[] iArr19 = new int[DataModel_i21];
        for (int i46 = 0; i46 < i18; i46++) {
            iArr19[Math.min(iArr14[i46], LjzdkTaiR4)] = i46;
        }
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i47 = i39;
        int i48 = 0;
        int i49 = 0;
        while (i49 <= LjzdkTaiR4) {
            int[] iArr20 = iArr19;
            int[] iArr21 = iArr14;
            int min = Math.min(iArr17[i49], i47 - 1);
            int i50 = i49;
            zw0 zw0Var = new zw0(iArr20[i50], min >= 0 ? iArr18[min] : -1);
            int length = objArr.length;
            int DataModel_i51 = i48 + 1;
            int ul9uLJUM2 = a41.ul9uLJUM(length, DataModel_i51);
            if (ul9uLJUM2 > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM2);
            }
            objArr[i48] = zw0Var;
            i49 = i50 + 1;
            i48 = DataModel_i51;
            iArr19 = iArr20;
            iArr14 = iArr21;
        }
        int[] iArr22 = iArr14;
        l51 LjzdkTaiR6 = h41.LjzdkTaiR(i48, objArr);
        if (((zw0) LjzdkTaiR6.get(0)).whjgU == -1) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int UI_i52 = 1;
        while (true) {
            if (UI_i52 > LjzdkTaiR4) {
                UI_i52 = -1;
                break;
            }
            if (((zw0) LjzdkTaiR6.get(UI_i52)).whjgU != -1) {
                break;
            }
            UI_i52++;
        }
        if (UI_i52 == -1) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i18, i18);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i18, i18);
        int i53 = 1;
        while (i53 < i18) {
            boolean[][] zArr6 = zArr5;
            for (int i54 = 0; i54 < i53; i54++) {
                boolean[] zArr7 = zArr4[i53];
                boolean[] zArr8 = zArr6[i53];
                boolean v1apS10 = cMVPZf8S.v1apS();
                zArr8[i54] = v1apS10;
                zArr7[i54] = v1apS10;
            }
            i53++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i55 = 1; i55 < i18; i55++) {
            int i56 = 0;
            while (i56 < LjzdkTaiR2) {
                boolean[][] zArr10 = zArr4;
                int i57 = 0;
                while (true) {
                    if (i57 < i55) {
                        boolean[] zArr11 = zArr9[i55];
                        if (zArr11[i57] && zArr9[i57][i56]) {
                            zArr11[i56] = true;
                            break;
                        }
                        i57++;
                    }
                }
                i56++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr23 = new int[DataModel_i21];
        for (int i58 = 0; i58 < i18; i58++) {
            int i59 = 0;
            for (int i60 = 0; i60 < i58; i60++) {
                i59 += zArr12[i58][i60] ? 1 : 0;
            }
            iArr23[iArr22[i58]] = i59;
        }
        int i61 = 0;
        for (int i62 = 0; i62 < i18; i62++) {
            if (iArr23[iArr22[i62]] == 0) {
                i61++;
            }
        }
        if (i61 > 1) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int[] iArr24 = new int[i18];
        int[] iArr25 = new int[u7AVZt52];
        if (cMVPZf8S.v1apS()) {
            iArr = iArr23;
            int i63 = 0;
            while (i63 < i18) {
                int i64 = i63;
                iArr24[i64] = cMVPZf8S.LjzdkTaiR(3);
                i63 = i64 + 1;
            }
        } else {
            iArr = iArr23;
            Arrays.fill(iArr24, 0, i18, LjzdkTaiR3);
        }
        int i65 = 0;
        while (i65 < u7AVZt52) {
            int i66 = i65;
            int[] iArr26 = iArr24;
            int[] iArr27 = iArr25;
            int i67 = 0;
            for (int i68 = 0; i68 < iArr5[i66]; i68++) {
                i67 = Math.max(i67, iArr26[((zw0) LjzdkTaiR6.get(iArr9[i66][i68])).f6rOkeW]);
            }
            iArr27[i66] = i67 + 1;
            i65 = i66 + 1;
            iArr24 = iArr26;
            iArr25 = iArr27;
        }
        int[] iArr28 = iArr25;
        if (cMVPZf8S.v1apS()) {
            int i69 = 0;
            while (i69 < LjzdkTaiR2) {
                int i70 = i69 + 1;
                int i71 = i70;
                while (i71 < i18) {
                    if (zArr12[i71][i69]) {
                        UI_i9 = LjzdkTaiR2;
                        cMVPZf8S.rGxYDgGQl(3);
                    } else {
                        UI_i9 = LjzdkTaiR2;
                    }
                    i71++;
                    LjzdkTaiR2 = UI_i9;
                }
                i69 = i70;
            }
        }
        cMVPZf8S.qLct9R1Ik();
        int u7AVZt54 = cMVPZf8S.u7AVZt5() + 1;
        c41 c41Var = new c41(4);
        c41Var.f6rOkeW(ICM9sxe);
        if (u7AVZt54 > 1) {
            c41Var.f6rOkeW(ICM9sxe2);
            for (int i72 = 2; i72 < u7AVZt54; i72++) {
                ICM9sxe2 = ICM9sxe(cMVPZf8S, cMVPZf8S.v1apS(), LjzdkTaiR3, ICM9sxe2);
                c41Var.f6rOkeW(ICM9sxe2);
            }
        }
        l51 UgSSdblux2 = c41Var.UgSSdblux();
        int u7AVZt55 = cMVPZf8S.u7AVZt5() + u7AVZt52;
        if (u7AVZt55 > u7AVZt52) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int LjzdkTaiR7 = cMVPZf8S.LjzdkTaiR(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, u7AVZt55, DataModel_i21);
        int[] iArr29 = new int[u7AVZt55];
        int i73 = 0;
        int[] iArr30 = new int[u7AVZt55];
        int i74 = 0;
        while (i74 < u7AVZt52) {
            iArr29[i74] = i73;
            int i75 = i74;
            int i76 = iArr10[i75];
            iArr30[i75] = i76;
            if (LjzdkTaiR7 == 0) {
                zArr2 = zArr13;
                l51Var = UgSSdblux2;
                iArr3 = iArr29;
                Arrays.fill(zArr13[i75], i73, iArr5[i75], true);
                iArr3[i75] = iArr5[i75];
            } else {
                l51Var = UgSSdblux2;
                zArr2 = zArr13;
                iArr3 = iArr29;
                if (LjzdkTaiR7 == 1) {
                    for (int i77 = 0; i77 < iArr5[i75]; i77++) {
                        zArr2[i75][i77] = iArr9[i75][i77] == i76;
                    }
                    iArr3[i75] = 1;
                } else {
                    i73 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i74 = i75 + 1;
                    zArr13 = zArr2;
                    iArr29 = iArr3;
                    UgSSdblux2 = l51Var;
                }
            }
            i73 = 0;
            i74 = i75 + 1;
            zArr13 = zArr2;
            iArr29 = iArr3;
            UgSSdblux2 = l51Var;
        }
        l51 l51Var2 = UgSSdblux2;
        boolean[][] zArr14 = zArr13;
        int[] iArr31 = iArr29;
        int[] iArr32 = new int[DataModel_i21];
        int i78 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = DataModel_i21;
        iArr33[i73] = u7AVZt55;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i79 = 1;
        int i80 = 0;
        while (i79 < u7AVZt55) {
            if (LjzdkTaiR7 == i78) {
                for (int i81 = 0; i81 < iArr5[i79]; i81++) {
                    zArr14[i79][i81] = cMVPZf8S.v1apS();
                    int i82 = iArr31[i79];
                    boolean z8 = zArr14[i79][i81];
                    iArr31[i79] = i82 + (z8 ? 1 : 0);
                    if (z8) {
                        iArr30[i79] = iArr9[i79][i81];
                    }
                }
            }
            if (i80 == 0) {
                Ads_i8 = 0;
                if (iArr9[i79][0] == 0 && zArr14[i79][0]) {
                    i80 = 0;
                    for (int i83 = 1; i83 < iArr5[i79]; i83++) {
                        if (iArr9[i79][i83] == UI_i52 && zArr14[i79][UI_i52]) {
                            i80 = i79;
                        }
                    }
                } else {
                    i80 = 0;
                }
            } else {
                Ads_i8 = 0;
            }
            int i84 = Ads_i8;
            while (i84 < iArr5[i79]) {
                if (u7AVZt54 > 1) {
                    zArr15[i79][i84] = zArr14[i79][i84];
                    iArr2 = iArr32;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int whjgU2 = j61.whjgU(u7AVZt54);
                    if (!zArr[i79][i84]) {
                        int i85 = ((zw0) LjzdkTaiR6.get(iArr9[i79][i84])).f6rOkeW;
                        int i86 = Ads_i8;
                        while (true) {
                            if (i86 >= i84) {
                                break;
                            }
                            int i87 = i86;
                            if (zArr9[i85][((zw0) LjzdkTaiR6.get(iArr9[i79][i87])).f6rOkeW]) {
                                zArr[i79][i84] = true;
                                break;
                            }
                            i86 = i87 + 1;
                        }
                    }
                    if (zArr[i79][i84]) {
                        if (i80 <= 0 || i79 != i80) {
                            cMVPZf8S.rGxYDgGQl(whjgU2);
                        } else {
                            iArr2[i84] = cMVPZf8S.LjzdkTaiR(whjgU2);
                        }
                    }
                } else {
                    iArr2 = iArr32;
                    zArr = zArr15;
                }
                i84++;
                iArr32 = iArr2;
                zArr15 = zArr;
            }
            int[] iArr34 = iArr32;
            boolean[][] zArr16 = zArr15;
            if (iArr31[i79] == 1 && iArr[iArr30[i79]] > 0) {
                cMVPZf8S.qLct9R1Ik();
            }
            i79++;
            iArr32 = iArr34;
            zArr15 = zArr16;
            i78 = 2;
        }
        int[] iArr35 = iArr32;
        boolean[][] zArr17 = zArr15;
        if (i80 == 0) {
            return new PoseTrack_BwRocq((l51) null, rzxh6a5, (Analytics_xm) null, (MediaCodec_y40) null);
        }
        int u7AVZt56 = cMVPZf8S.u7AVZt5();
        int i88 = u7AVZt56 + 1;
        PoseTrack_WFQv2VwP.rDKpR1(i88, "expectedSize");
        PoseTrack_WFQv2VwP.rDKpR1(i88, "initialCapacity");
        int[] iArr36 = new int[i18];
        Object[] objArr2 = new Object[i88];
        int i89 = 0;
        int i90 = 0;
        boolean z9 = false;
        while (i89 < i88) {
            int LjzdkTaiR8 = cMVPZf8S.LjzdkTaiR(16);
            int LjzdkTaiR9 = cMVPZf8S.LjzdkTaiR(16);
            if (cMVPZf8S.v1apS()) {
                i4 = i89;
                i5 = cMVPZf8S.LjzdkTaiR(2);
                if (i5 == 3) {
                    cMVPZf8S.qLct9R1Ik();
                }
                i6 = cMVPZf8S.LjzdkTaiR(4);
                i7 = cMVPZf8S.LjzdkTaiR(4);
            } else {
                i4 = i89;
                i5 = 0;
                i6 = 0;
                i7 = 0;
            }
            if (cMVPZf8S.v1apS()) {
                int u7AVZt57 = cMVPZf8S.u7AVZt5();
                int u7AVZt58 = cMVPZf8S.u7AVZt5();
                int u7AVZt59 = cMVPZf8S.u7AVZt5();
                int u7AVZt510 = cMVPZf8S.u7AVZt5();
                z2 = z9;
                LjzdkTaiR8 -= (u7AVZt57 + u7AVZt58) * ((i5 == 1 || i5 == 2) ? 2 : 1);
                LjzdkTaiR9 -= (i5 == 1 ? 2 : 1) * (u7AVZt59 + u7AVZt510);
            } else {
                z2 = z9;
            }
            ty0 ty0Var = new ty0(i5, i6, i7, LjzdkTaiR8, LjzdkTaiR9);
            int length2 = objArr2.length;
            int ul9uLJUM3 = a41.ul9uLJUM(length2, i90 + 1);
            if (ul9uLJUM3 > length2 || z2) {
                objArr2 = Arrays.copyOf(objArr2, ul9uLJUM3);
                z3 = false;
            } else {
                z3 = z2;
            }
            objArr2[i90] = ty0Var;
            i90++;
            i89 = i4 + 1;
            z9 = z3;
        }
        if (i88 <= 1 || !cMVPZf8S.v1apS()) {
            for (int i91 = 1; i91 < i18; i91++) {
                iArr36[i91] = Math.min(i91, u7AVZt56);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int whjgU3 = j61.whjgU(i88);
            for (int i92 = 1; i92 < i18; i92++) {
                iArr36[i92] = cMVPZf8S.LjzdkTaiR(whjgU3);
            }
        }
        Analytics_xm xmVar = new Analytics_xm(h41.LjzdkTaiR(i90, objArr2), iArr36);
        cMVPZf8S.rGxYDgGQl(2);
        for (int i93 = 1; i93 < i18; i93++) {
            if (iArr[iArr22[i93]] == 0) {
                cMVPZf8S.qLct9R1Ik();
            }
        }
        for (int i94 = 1; i94 < u7AVZt55; i94++) {
            boolean v1apS11 = cMVPZf8S.v1apS();
            int i95 = 0;
            while (i95 < iArr28[i94]) {
                if ((i95 <= 0 || !v1apS11) ? i95 == 0 : cMVPZf8S.v1apS()) {
                    for (int i96 = 0; i96 < iArr5[i94]; i96++) {
                        if (zArr17[i94][i96]) {
                            cMVPZf8S.u7AVZt5();
                        }
                    }
                    cMVPZf8S.u7AVZt5();
                    cMVPZf8S.u7AVZt5();
                }
                i95++;
            }
        }
        int u7AVZt511 = cMVPZf8S.u7AVZt5() + 2;
        if (cMVPZf8S.v1apS()) {
            cMVPZf8S.rGxYDgGQl(u7AVZt511);
        } else {
            for (int i97 = 1; i97 < i18; i97++) {
                for (int i98 = 0; i98 < i97; i98++) {
                    if (zArr12[i97][i98]) {
                        cMVPZf8S.rGxYDgGQl(u7AVZt511);
                    }
                }
            }
        }
        int u7AVZt512 = cMVPZf8S.u7AVZt5();
        for (int i99 = 1; i99 <= u7AVZt512; i99++) {
            cMVPZf8S.rGxYDgGQl(8);
        }
        if (cMVPZf8S.v1apS()) {
            int i100 = cMVPZf8S.yzolvGg;
            if (i100 > 0) {
                cMVPZf8S.rGxYDgGQl(8 - i100);
            }
            if (cMVPZf8S.v1apS() || cMVPZf8S.v1apS()) {
                cMVPZf8S.qLct9R1Ik();
            }
            boolean v1apS12 = cMVPZf8S.v1apS();
            boolean v1apS13 = cMVPZf8S.v1apS();
            if (v1apS12 || v1apS13) {
                for (int i101 = 0; i101 < u7AVZt52; i101++) {
                    for (int i102 = 0; i102 < iArr28[i101]; i102++) {
                        boolean v1apS14 = v1apS12 ? cMVPZf8S.v1apS() : false;
                        boolean v1apS15 = v1apS13 ? cMVPZf8S.v1apS() : false;
                        if (v1apS14) {
                            cMVPZf8S.rGxYDgGQl(32);
                        }
                        if (v1apS15) {
                            cMVPZf8S.rGxYDgGQl(18);
                        }
                    }
                }
            }
            boolean v1apS16 = cMVPZf8S.v1apS();
            if (v1apS16) {
                Ads_z = true;
                i3 = cMVPZf8S.LjzdkTaiR(4) + 1;
            } else {
                Ads_z = true;
                i3 = i18;
            }
            PoseTrack_WFQv2VwP.rDKpR1(i3, "expectedSize");
            PoseTrack_WFQv2VwP.rDKpR1(i3, "initialCapacity");
            int[] iArr37 = new int[i18];
            Object[] objArr3 = new Object[i3];
            int i103 = 0;
            int i104 = 0;
            boolean z10 = false;
            while (i103 < i3) {
                cMVPZf8S.rGxYDgGQl(3);
                int i105 = Ads_z != cMVPZf8S.v1apS() ? 2 : 1;
                int whjgU4 = ak1.whjgU(cMVPZf8S.LjzdkTaiR(8));
                int ezDzCv62 = ak1.ezDzCv6(cMVPZf8S.LjzdkTaiR(8));
                cMVPZf8S.rGxYDgGQl(8);
                d01 d01Var = new d01(whjgU4, i105, ezDzCv62);
                int length3 = objArr3.length;
                int ul9uLJUM4 = a41.ul9uLJUM(length3, i104 + 1);
                if (ul9uLJUM4 > length3 || z10) {
                    objArr3 = Arrays.copyOf(objArr3, ul9uLJUM4);
                    z10 = false;
                }
                objArr3[i104] = d01Var;
                i103++;
                i104++;
                Ads_z = true;
                z10 = z10;
            }
            if (v1apS16 && i3 > 1) {
                for (int i106 = 0; i106 < i18; i106++) {
                    iArr37[i106] = cMVPZf8S.LjzdkTaiR(4);
                }
            }
            y40Var = new MediaCodec_y40(h41.LjzdkTaiR(i104, objArr3), iArr37);
        } else {
            y40Var = null;
        }
        return new PoseTrack_BwRocq(LjzdkTaiR6, new AssetMgmt_rZXh6A5(l51Var2, iArr35), xmVar, y40Var);
    }

    public static UeQ7e2QJ QVd7WzeM(Context context, Timeline_CIEeezFy cIEeezFy, long j, String str, sG9PT sg9pt, Uu1AN uu1AN) {
        UeQ7e2QJ ueQ7e2QJ = UeQ7e2QJ.QVd7WzeM;
        long j2 = 0;
        UeQ7e2QJ ueQ7e2QJ2 = UeQ7e2QJ.ADIKda;
        if (j <= 0) {
            return ueQ7e2QJ2;
        }
        ArrayList NypfFTf = NypfFTf(cIEeezFy, j);
        if (NypfFTf.isEmpty()) {
            return ueQ7e2QJ2;
        }
        HashMap hashMap = new HashMap();
        int size = NypfFTf.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = NypfFTf.get(i2);
            i2++;
            KXPxCb4jI kXPxCb4jI = (KXPxCb4jI) obj;
            String str2 = kXPxCb4jI.f6rOkeW;
            Long l = (Long) hashMap.get(str2);
            hashMap.put(str2, Long.valueOf(Math.max(l != null ? l.longValue() : 0L, kXPxCb4jI.pCMOplmOO)));
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(NypfFTf, 10));
        int size2 = NypfFTf.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = NypfFTf.get(i3);
            i3++;
            arrayList.add(((KXPxCb4jI) obj2).f6rOkeW);
        }
        List<String> ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str3 : ChGta) {
            str3.getClass();
            uu1AN.f6rOkeW();
            linkedHashMap.put(str3, GZJKf1Pc.ul9uLJUM(str3));
        }
        for (String str4 : ChGta) {
            if (linkedHashMap.get(str4) == null) {
                str4.getClass();
                Long l2 = (Long) hashMap.get(str4);
                long longValue = l2 != null ? l2.longValue() : j2;
                TuLYGN tuLYGN = TuLYGN.ADIKda;
                if (((longValue > j2 && (((longValue * 48000) / 1000) * 102) / 100 >= 33554432) ? TuLYGN.AAWjF6fH : tuLYGN) == tuLYGN) {
                    uu1AN.f6rOkeW();
                    GZJKf1Pc.ezDzCv6(context);
                    File whjgU2 = GZJKf1Pc.whjgU(str4);
                    if (whjgU2 != null) {
                        GZJKf1Pc.ul9uLJUM.remove(whjgU2.getName());
                    }
                    GZJKf1Pc.l844Z(str4);
                    uu1AN.f6rOkeW();
                    linkedHashMap.put(str4, GZJKf1Pc.ul9uLJUM(str4));
                }
                j2 = 0;
            }
        }
        uu1AN.f6rOkeW();
        if (!linkedHashMap.isEmpty()) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    i++;
                }
            }
        }
        if (i > 0) {
            linkedHashMap.size();
        }
        try {
            MediaCodec_X5PRUel x5PRUel = new MediaCodec_X5PRUel(str);
            long j3 = (48000 * j) / 1000;
            u4a1Hk u4a1hk = new u4a1Hk(0, j3 < 1 ? 1L : j3, x5PRUel, new DataModel_fWKegs(), sg9pt);
            SystemClock.elapsedRealtime();
            try {
                boolean wZgCypW2 = EffectDef_s4NUsDJA4.wZgCypW(NypfFTf, j, new MediaCodec_HyCS97(linkedHashMap, 1, uu1AN), u4a1hk, new aCfaIW(25), uu1AN);
                boolean ezDzCv62 = x5PRUel.ezDzCv6();
                x5PRUel.ul9uLJUM();
                NypfFTf.size();
                SystemClock.elapsedRealtime();
                if (wZgCypW2) {
                    return ezDzCv62 ? UeQ7e2QJ.AAWjF6fH : ueQ7e2QJ;
                }
                try {
                    new File(str).delete();
                } catch (Throwable unused) {
                }
                return ueQ7e2QJ2;
            } catch (Throwable th) {
                x5PRUel.ul9uLJUM();
                throw th;
            }
        } catch (Exception unused2) {
            return ueQ7e2QJ;
        }
    }

    public static final int QsFrG(owCtUf owctuf, DataModel_xFIPftT xfipftt, ArrayList arrayList, owCtUf owctuf2, rQxAQQ rqxaqq, String str, int i, int i2, int i3, dLG4I dlg4i) {
        int rinpGNjq6 = rinpGNjq6(xfipftt, arrayList, owctuf2, rqxaqq, i3 * i2 * 4, dlg4i);
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        Integer valueOf = Integer.valueOf(rinpGNjq6);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("bufferView", valueOf);
        linkedHashMap.put("componentType", Integer.valueOf(i));
        linkedHashMap.put("count", Integer.valueOf(i2));
        gs0LuPN.v1apS(str, "type");
        owctuf.LyrUgTu(gs0LuPN);
        return owctuf.f6rOkeW.size() - 1;
    }

    public static int RJNeFuOXC(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        PoseTrack_ATPsxy9L.QsFrG(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            krCyMP(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            krCyMP(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            krCyMP(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte Ads_b = bArr[i5];
            if ((Ads_b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && Ads_b == 1) {
                    krCyMP(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static final void UgSSdblux(List list, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, String str, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, dLG4I dlg4i4, Uri uri, dLG4I dlg4i5, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        dLG4I dlg4i6;
        xxxBs8 xxxbs82;
        bcOBOeMNL bcoboemnl;
        puAd90CU puad90cu;
        Object obj;
        clnTCv2M clntcv2m;
        int i2;
        float f;
        puAd90CU puad90cu2;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        int i3;
        clnTCv2M clntcv2m2;
        ArrayList arrayList;
        int i4;
        ArrayList arrayList2;
        boolean Ads_z;
        bcOBOeMNL bcoboemnl6;
        dLG4I dlg4i7 = dlg4i2;
        HZG6iE9 hZG6iE93 = hZG6iE9;
        dlg4i.getClass();
        dlg4i7.getClass();
        a9wpCYS.tGbU5au(-1893385299);
        int i5 = i | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i7) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i3) ? 2048 : 1024) | (a9wpCYS.ADIKda(hZG6iE93) ? 16384 : 8192) | (a9wpCYS.ADIKda(hZG6iE92) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i5 & 1, ((i5 & 306783379) == 306783378 && (((a9wpCYS.ADIKda(uri) ? (char) 4 : (char) 2) | 432) & Token.DOTDOT) == 146) ? false : true)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf == obj2) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            if (NypfFTf3 == obj2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj2) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj2) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) NypfFTf5;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == obj2) {
                NypfFTf6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf6;
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(((x1tKun) it.next()).f6rOkeW);
                i5 = i5;
            }
            int i6 = i5;
            boolean ADIKda2 = a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(arrayList3);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf7 == obj2) {
                NypfFTf7 = new QdmiphM((Object) umloksz, (Object) bcoboemnl11, dlg4i4, (Object) context, (Object) arrayList3, 14);
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            puAd90CU YjE2wtb2 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) NypfFTf7, a9wpCYS, 0);
            Boolean valueOf = Boolean.valueOf(((RioTN2) bcoboemnl11.getValue()) instanceof CBvOxjn6);
            boolean ADIKda3 = a9wpCYS.ADIKda(uri) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(arrayList3);
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf8 == obj2) {
                bcoboemnl = bcoboemnl7;
                puad90cu = YjE2wtb2;
                obj = obj2;
                clntcv2m = clntcv2m3;
                i2 = 2;
                NypfFTf8 = new qf5xmec(uri, dlg4i5, bcoboemnl11, umloksz, dlg4i4, context, arrayList3, (Skjdi) null);
                context = context;
                a9wpCYS.IlzY9q(NypfFTf8);
            } else {
                bcoboemnl = bcoboemnl7;
                obj = obj2;
                puad90cu = YjE2wtb2;
                clntcv2m = clntcv2m3;
                i2 = 2;
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(uri, valueOf, (HZG6iE9) NypfFTf8, a9wpCYS);
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            if (NypfFTf9 == obj) {
                NypfFTf9 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf9);
            }
            bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf9;
            Integer valueOf2 = Integer.valueOf(list.size());
            boolean ADIKda4 = a9wpCYS.ADIKda(context);
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf10 == obj) {
                NypfFTf10 = new o1cGhLgA(context, bcoboemnl12, skjdi, i2);
                a9wpCYS.IlzY9q(NypfFTf10);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf10, valueOf2);
            xxxBs8 yzolvGg2 = EffectDef_t4HKSl2w.yzolvGg(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6, XcKdE5p6S.ADIKda, EffectDef_vg0.l844Z));
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, yzolvGg2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            HFMOOd6dn(oeH2scV0n, oeH2scV0n2, a9wpCYS, 54);
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
            Avma1e f6rOkeW3 = MediaCodec_X5PRUel.f6rOkeW(22.0f, i2);
            boolean ADIKda5 = ((i6 & 3670016) == 1048576) | a9wpCYS.ADIKda(list) | a9wpCYS.ADIKda(clntcv2m) | ((i6 & Token.DOT) == 32) | ((i6 & 458752) == 131072) | a9wpCYS.ADIKda(arrayList3);
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf11 == obj) {
                clnTCv2M clntcv2m4 = clntcv2m;
                f = 1.0f;
                puad90cu2 = puad90cu;
                bcoboemnl2 = bcoboemnl11;
                bcoboemnl3 = bcoboemnl8;
                bcoboemnl4 = bcoboemnl9;
                bcoboemnl5 = bcoboemnl10;
                i3 = i6;
                M9hQ5Cyr m9hQ5Cyr = new M9hQ5Cyr(list, clntcv2m4, str, dlg4i, hZG6iE92, arrayList3, bcoboemnl4, bcoboemnl3, bcoboemnl5, bcoboemnl12, 0);
                clntcv2m2 = clntcv2m4;
                arrayList = arrayList3;
                a9wpCYS.IlzY9q(m9hQ5Cyr);
                NypfFTf11 = m9hQ5Cyr;
            } else {
                f = 1.0f;
                arrayList = arrayList3;
                clntcv2m2 = clntcv2m;
                puad90cu2 = puad90cu;
                bcoboemnl2 = bcoboemnl11;
                bcoboemnl3 = bcoboemnl8;
                bcoboemnl4 = bcoboemnl9;
                bcoboemnl5 = bcoboemnl10;
                i3 = i6;
            }
            ArrayList arrayList4 = arrayList;
            bcOBOeMNL bcoboemnl13 = bcoboemnl3;
            bcOBOeMNL bcoboemnl14 = bcoboemnl4;
            bcOBOeMNL bcoboemnl15 = bcoboemnl5;
            EffectDef_gFtJR2g0.QVd7WzeM(UgSSdblux2, null, f6rOkeW3, null, null, null, false, null, (dLG4I) NypfFTf11, a9wpCYS, 384, 506);
            a9wpCYS2 = a9wpCYS;
            String uY5ba5R = clntcv2m2.uY5ba5R();
            PKZt48 lfEweIeJ = EffectDef_dw.lfEweIeJ();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, f), 22.0f, TimelineKeyframeEngine.ezDzCv6, 2), TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
            puAd90CU puad90cu3 = puad90cu2;
            boolean ADIKda6 = a9wpCYS2.ADIKda(puad90cu3);
            Object NypfFTf12 = a9wpCYS2.NypfFTf();
            if (ADIKda6 || NypfFTf12 == obj) {
                NypfFTf12 = new hm9c1y2(puad90cu3, 3);
                a9wpCYS2.IlzY9q(NypfFTf12);
            }
            EffectDef_dw.QVd7WzeM((OeH2scV0n) NypfFTf12, qLct9R1Ik2, uY5ba5R, lfEweIeJ, XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.kYyJL6z, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, false, false, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 48, 0, 16320);
            String Uh8mXh3Y = clntcv2m2.Uh8mXh3Y();
            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
            long j = XcKdE5p6S.LjzdkTaiR;
            long j2 = XcKdE5p6S.kYyJL6z;
            xxxBs8 qLct9R1Ik3 = EffectDef_merbN6e.qLct9R1Ik(a9wpCYS2, MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, f), 22.0f, TimelineKeyframeEngine.ezDzCv6, 2), TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, 14.0f, 5));
            Object NypfFTf13 = a9wpCYS2.NypfFTf();
            if (NypfFTf13 == obj) {
                NypfFTf13 = new PnLjT(bcoboemnl, 20);
                a9wpCYS2.IlzY9q(NypfFTf13);
            }
            EffectDef_dw.QVd7WzeM((OeH2scV0n) NypfFTf13, qLct9R1Ik3, Uh8mXh3Y, udFZ2CUi, j, j2, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, false, false, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 221190, 0, 16320);
            int i7 = 1;
            a9wpCYS2.VqSO4Lt(true);
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-25294306);
                arrayList2 = arrayList4;
                String y5Wb1RRUB = EffectDef_kpF3wsvz.y5Wb1RRUB("Project " + (list.size() + 1), arrayList2);
                Object NypfFTf14 = a9wpCYS2.NypfFTf();
                if (NypfFTf14 == obj) {
                    NypfFTf14 = new PnLjT(bcoboemnl, 21);
                    a9wpCYS2.IlzY9q(NypfFTf14);
                }
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf14;
                i4 = i3;
                boolean ADIKda7 = a9wpCYS2.ADIKda(arrayList2) | ((i4 & 896) == 256);
                Object NypfFTf15 = a9wpCYS2.NypfFTf();
                if (ADIKda7 || NypfFTf15 == obj) {
                    dlg4i7 = dlg4i2;
                    NypfFTf15 = new ZEjVpLdAB(i7, dlg4i7, arrayList2, bcoboemnl);
                    a9wpCYS2.IlzY9q(NypfFTf15);
                } else {
                    dlg4i7 = dlg4i2;
                }
                PoseTrack_nUSbh9Ev.f6rOkeW(y5Wb1RRUB, oeH2scV0n3, (vcdmTr) NypfFTf15, a9wpCYS2, 48);
                Ads_z = false;
            } else {
                dlg4i7 = dlg4i2;
                i4 = i3;
                arrayList2 = arrayList4;
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(-39984555);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            x1tKun x1tkun = (x1tKun) bcoboemnl15.getValue();
            if (x1tkun == null) {
                a9wpCYS2.rinpGNjq6(-24667859);
            } else {
                a9wpCYS2.rinpGNjq6(-24667858);
                Object NypfFTf16 = a9wpCYS2.NypfFTf();
                if (NypfFTf16 == obj) {
                    NypfFTf16 = new PnLjT(bcoboemnl15, 22);
                    a9wpCYS2.IlzY9q(NypfFTf16);
                }
                EffectDef_q6Jrxn.l844Z(x1tkun, (OeH2scV0n) NypfFTf16, a9wpCYS2, 48);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            RioTN2 rioTN2 = (RioTN2) bcoboemnl2.getValue();
            if (rioTN2 == null) {
                a9wpCYS2.rinpGNjq6(-24546959);
            } else {
                a9wpCYS2.rinpGNjq6(-24546958);
                Object NypfFTf17 = a9wpCYS2.NypfFTf();
                if (NypfFTf17 == obj) {
                    NypfFTf17 = new PnLjT(bcoboemnl2, 23);
                    a9wpCYS2.IlzY9q(NypfFTf17);
                }
                EffectDef_b22.ADIKda(rioTN2, (OeH2scV0n) NypfFTf17, a9wpCYS2, 48);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            x1tKun x1tkun2 = (x1tKun) bcoboemnl14.getValue();
            if (x1tkun2 == null) {
                a9wpCYS2.rinpGNjq6(-24428198);
                a9wpCYS2.VqSO4Lt(Ads_z);
                dlg4i6 = dlg4i3;
            } else {
                a9wpCYS2.rinpGNjq6(-24428197);
                Object NypfFTf18 = a9wpCYS2.NypfFTf();
                if (NypfFTf18 == obj) {
                    bcoboemnl6 = bcoboemnl14;
                    NypfFTf18 = new PnLjT(bcoboemnl6, 18);
                    a9wpCYS2.IlzY9q(NypfFTf18);
                } else {
                    bcoboemnl6 = bcoboemnl14;
                }
                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf18;
                boolean HFMOOd6dn2 = ((i4 & 7168) == 2048 ? true : Ads_z) | a9wpCYS2.HFMOOd6dn(x1tkun2);
                Object NypfFTf19 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf19 == obj) {
                    dlg4i6 = dlg4i3;
                    NypfFTf19 = new GLRender_XMYt1(4, dlg4i6, x1tkun2, bcoboemnl6);
                    a9wpCYS2.IlzY9q(NypfFTf19);
                } else {
                    dlg4i6 = dlg4i3;
                }
                Timeline_an1.UgSSdblux(x1tkun2, oeH2scV0n4, (OeH2scV0n) NypfFTf19, a9wpCYS2, 48);
                a9wpCYS2.VqSO4Lt(Ads_z);
            }
            x1tKun x1tkun3 = (x1tKun) bcoboemnl13.getValue();
            if (x1tkun3 == null) {
                a9wpCYS2.rinpGNjq6(-24162373);
                a9wpCYS2.VqSO4Lt(Ads_z);
                hZG6iE93 = hZG6iE9;
            } else {
                a9wpCYS2.rinpGNjq6(-24162372);
                Object NypfFTf20 = a9wpCYS2.NypfFTf();
                if (NypfFTf20 == obj) {
                    NypfFTf20 = new PnLjT(bcoboemnl13, 19);
                    a9wpCYS2.IlzY9q(NypfFTf20);
                }
                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf20;
                boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(x1tkun3) | ((57344 & i4) == 16384 ? true : Ads_z);
                Object NypfFTf21 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf21 == obj) {
                    hZG6iE93 = hZG6iE9;
                    NypfFTf21 = new M6ZM7EjC(25, hZG6iE93, x1tkun3, bcoboemnl13);
                    a9wpCYS2.IlzY9q(NypfFTf21);
                } else {
                    hZG6iE93 = hZG6iE9;
                }
                PoseTrack_hIZMnwM.pCMOplmOO(x1tkun3, arrayList2, oeH2scV0n5, (dLG4I) NypfFTf21, a9wpCYS2, 384);
                a9wpCYS2.VqSO4Lt(Ads_z);
            }
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS2 = a9wpCYS;
            dlg4i6 = dlg4i3;
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new aAnFuSNNh(list, dlg4i, dlg4i7, dlg4i6, hZG6iE93, hZG6iE92, str, oeH2scV0n, oeH2scV0n2, dlg4i4, uri, dlg4i5, xxxbs82, i);
        }
    }

    public static ArrayList UhKhm3qDn(List list, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float UI_f7, float f8, float Ads_f9, float f10, int i, boolean Ads_z) {
        ArrayList arrayList;
        char c;
        boolean z2;
        XQikaOb xQikaOb;
        IYhew0 iYhew0;
        IYhew0 iYhew02;
        ArrayList arrayList2;
        char c2;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4 = fArr;
        float f11 = UI_f7;
        float f12 = f8;
        fArr4.getClass();
        float f13 = f < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f;
        float f14 = 0.5f;
        float f15 = (f3 + f5) * 0.5f;
        float f16 = (f4 + f6) * 0.5f;
        float max = Math.max(f5 - f3, 1.0E-4f);
        float max2 = Math.max(f6 - f4, 1.0E-4f);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            String str = xke4AdRM.f6rOkeW;
            Map map = xke4AdRM.whjgU;
            float f17 = f14;
            float f18 = max;
            float f19 = f15;
            float f20 = f16;
            ArrayList arrayList4 = arrayList3;
            IYhew0 iYhew03 = null;
            float f21 = f13;
            switch (str.hashCode()) {
                case -860844077:
                    arrayList = arrayList4;
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    c = 46871;
                    if (str.equals("twitch")) {
                        List list2 = rU4Rk7QB.f6rOkeW;
                        if (!rU4Rk7QB.f6rOkeW(map)) {
                            if (!jwkh1hh6.ezDzCv6(map)) {
                                float exp = (float) Math.exp((-EdgpIq(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f13);
                                float EdgpIq = EdgpIq(xke4AdRM, "frequency", 14.0f) * f13;
                                float floor = (float) Math.floor(EdgpIq);
                                float f22 = EdgpIq - floor;
                                float EdgpIq2 = EdgpIq(xke4AdRM, "seed", TimelineKeyframeEngine.ezDzCv6) * 37.0f;
                                float EdgpIq3 = EdgpIq(xke4AdRM, "strength", 0.015f) * exp;
                                z2 = false;
                                iYhew03 = new IYhew0(f15, f16, (Timeline_an1.QsFrG(xke4AdRM, EdgpIq2, floor, f22) * EdgpIq3) / f2, Timeline_an1.QsFrG(xke4AdRM, EdgpIq2 + 11.0f, floor, f22) * EdgpIq3, EdgpIq(xke4AdRM, "rotation", 2.0f) * Timeline_an1.QsFrG(xke4AdRM, 23.0f + EdgpIq2, floor, f22) * exp, (EdgpIq(xke4AdRM, "scale", 0.02f) * Timeline_an1.QsFrG(xke4AdRM, EdgpIq2 + 41.0f, floor, f22) * exp) + 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                                iYhew0 = iYhew03;
                                break;
                            } else {
                                if (Ads_z) {
                                    xQikaOb = null;
                                } else {
                                    double[] dArr = new double[2];
                                    xQikaOb = new XQikaOb((float) dArr[0], (float) dArr[1], jwkh1hh6.f6rOkeW(jwkh1hh6.ul9uLJUM(i, map), f13, dArr));
                                }
                                iYhew0 = new IYhew0(f15, f16, (xQikaOb != null ? xQikaOb.f6rOkeW : TimelineKeyframeEngine.ezDzCv6) / Math.max(f2, 1.0f), Math.min(f2, 1.0f) * (xQikaOb != null ? xQikaOb.whjgU : TimelineKeyframeEngine.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                            }
                        } else {
                            iYhew0 = null;
                        }
                        z2 = false;
                        break;
                    }
                    z2 = false;
                    iYhew0 = iYhew03;
                case -591149716:
                    arrayList = arrayList4;
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    c = 46871;
                    if (!str.equals("camera_shake")) {
                        f17 = f17;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    } else {
                        PoseTrack_QMgeL5 EdgpIq4 = EffectDef_dw.EdgpIq(f13, map);
                        iYhew02 = new IYhew0(0.5f, 0.5f, EdgpIq4.f6rOkeW / f2, EdgpIq4.whjgU, EdgpIq4.ul9uLJUM, EdgpIq4.f6rOkeW(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                        f17 = f17;
                        iYhew03 = iYhew02;
                        z2 = false;
                        iYhew0 = iYhew03;
                    }
                case -341977881:
                    arrayList = arrayList4;
                    f13 = f21;
                    c = 46871;
                    if (str.equals("pulse_size")) {
                        f15 = f19;
                        f16 = f20;
                        f17 = f17;
                        iYhew03 = new IYhew0(f15, f16, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, o7Mog.whjgU(f13, map), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                    } else {
                        f17 = f17;
                        f15 = f19;
                        f16 = f20;
                    }
                    z2 = false;
                    iYhew0 = iYhew03;
                    break;
                case 3536962:
                    arrayList = arrayList4;
                    c = 46871;
                    if (str.equals("spin")) {
                        f13 = f21;
                        iYhew02 = new IYhew0((EdgpIq(xke4AdRM, "pivotX", 0.5f) * f18) + f3, ((1.0f - EdgpIq(xke4AdRM, "pivotY", 0.5f)) * max2) + f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, qcFZR.f6rOkeW(f13, map), 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                        f17 = 0.5f;
                        f15 = f19;
                        f16 = f20;
                        iYhew03 = iYhew02;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    }
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    f17 = 0.5f;
                    z2 = false;
                    iYhew0 = iYhew03;
                case 109854462:
                    arrayList = arrayList4;
                    c = 46871;
                    if (str.equals("swing")) {
                        float EdgpIq5 = EdgpIq(xke4AdRM, "angle", 12.0f);
                        float EdgpIq6 = (EdgpIq(xke4AdRM, "phase", TimelineKeyframeEngine.ezDzCv6) / 360.0f) + (EdgpIq(xke4AdRM, "speed", 0.5f) * f21);
                        float sin = EdgpIq5 * ((float) Math.sin((EdgpIq6 - ((float) Math.floor(EdgpIq6))) * 6.2831855f)) * ((float) Math.exp((-EdgpIq(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f21));
                        f15 = f19;
                        f16 = f20;
                        f13 = f21;
                        iYhew03 = new IYhew0((EdgpIq(xke4AdRM, "pivotX", 0.5f) * f18) + f3, ((1.0f - EdgpIq(xke4AdRM, "pivotY", TimelineKeyframeEngine.ezDzCv6)) * max2) + f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, sin, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                        f17 = 0.5f;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    }
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    f17 = 0.5f;
                    z2 = false;
                    iYhew0 = iYhew03;
                case 573409800:
                    arrayList = arrayList4;
                    c = 46871;
                    if (str.equals("oscillate")) {
                        float EdgpIq7 = (EdgpIq(xke4AdRM, "phase", TimelineKeyframeEngine.ezDzCv6) / 360.0f) + (EdgpIq(xke4AdRM, "speed", 1.0f) * f21);
                        float EdgpIq8 = EdgpIq(xke4AdRM, "strength", 0.06f) * ((float) Math.exp((-EdgpIq(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f21)) * ((float) Math.sin((EdgpIq7 - ((float) Math.floor(EdgpIq7))) * 6.2831855f));
                        double radians = Math.toRadians(EdgpIq(xke4AdRM, "angle", TimelineKeyframeEngine.ezDzCv6));
                        f15 = f19;
                        f16 = f20;
                        iYhew03 = new IYhew0(f15, f16, (((float) Math.cos(radians)) * EdgpIq8) / f2, ((float) Math.sin(radians)) * EdgpIq8, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                        f13 = f21;
                        f17 = 0.5f;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    }
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    f17 = 0.5f;
                    z2 = false;
                    iYhew0 = iYhew03;
                case 1052666732:
                    if (!str.equals("transform")) {
                        arrayList = arrayList4;
                        c = 46871;
                        f15 = f19;
                        f16 = f20;
                        f13 = f21;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    } else if (EffectDef_lpDEzQ097.wDcZsq(map) || EdgpIq(xke4AdRM, "skew", TimelineKeyframeEngine.ezDzCv6) != TimelineKeyframeEngine.ezDzCv6 || EdgpIq(xke4AdRM, "uniformScale", 1.0f) < f17 || EdgpIq(xke4AdRM, "scale", 1.0f) < 0.001f) {
                        Float f23 = (Float) map.get("mode");
                        if ((f23 != null ? f23.floatValue() : TimelineKeyframeEngine.ezDzCv6) >= 0.5f && fArr4.length >= 22) {
                            float[] oi1me3gJ = vgE25n5N.oi1me3gJ(4, 13, fArr4);
                            int length = oi1me3gJ.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    if (oi1me3gJ[i2] == TimelineKeyframeEngine.ezDzCv6) {
                                        i2++;
                                    } else if (f11 > TimelineKeyframeEngine.ezDzCv6 && f12 > TimelineKeyframeEngine.ezDzCv6) {
                                        float[] A05T2PMh = A05T2PMh(f11, f12, fArr4, EffectDef_lpDEzQ097.u7AVZt5(map, f11, f12, Ads_f9, f10));
                                        float[] YjE2wtb2 = EffectDef_lpDEzQ097.YjE2wtb2(map, f11, f12, Ads_f9, f10);
                                        fArr2 = YjE2wtb2 != null ? A05T2PMh(f11, f12, fArr4, YjE2wtb2) : new float[9];
                                        arrayList2 = arrayList4;
                                        fArr3 = A05T2PMh;
                                        c2 = 46871;
                                    }
                                }
                            }
                        }
                        float[] lfEweIeJ = EffectDef_lpDEzQ097.lfEweIeJ(map);
                        arrayList2 = arrayList4;
                        float[] fArr5 = {lfEweIeJ[0], -lfEweIeJ[1], -lfEweIeJ[2], lfEweIeJ[3]};
                        float f24 = fArr4[0];
                        Float f25 = (Float) map.get("anchorX");
                        float max3 = (Math.max(fArr4[2] - fArr4[0], 1.0E-4f) * (f25 != null ? f25.floatValue() : 0.5f)) + f24;
                        float f26 = fArr4[1];
                        Float f27 = (Float) map.get("anchorY");
                        c2 = 46871;
                        float max4 = (Math.max(fArr4[3] - fArr4[1], 1.0E-4f) * (f27 != null ? f27.floatValue() : 0.5f)) + f26;
                        Float f28 = (Float) map.get("positionX");
                        float floatValue = (f28 != null ? f28.floatValue() : TimelineKeyframeEngine.ezDzCv6) + max3;
                        Float f29 = (Float) map.get("positionY");
                        float floatValue2 = f29 != null ? f29.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                        float f30 = fArr5[2] / f2;
                        float f31 = fArr5[1] * f2;
                        float f32 = fArr5[3];
                        float[] fArr6 = {fArr5[0], f31, TimelineKeyframeEngine.ezDzCv6, f30, f32, TimelineKeyframeEngine.ezDzCv6, (floatValue - (fArr5[0] * max3)) - (f30 * max4), ((floatValue2 + max4) - (f31 * max3)) - (f32 * max4), 1.0f};
                        float[] VqSO4Lt2 = EffectDef_kkE67MZZm.VqSO4Lt(fArr6);
                        if (VqSO4Lt2 == null) {
                            VqSO4Lt2 = new float[9];
                        }
                        fArr2 = VqSO4Lt2;
                        fArr3 = fArr6;
                        c = c2;
                        f15 = f19;
                        f16 = f20;
                        arrayList = arrayList2;
                        f13 = f21;
                        iYhew03 = new IYhew0(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fArr3, fArr2, 192);
                        f17 = 0.5f;
                        z2 = false;
                        iYhew0 = iYhew03;
                    } else {
                        arrayList = arrayList4;
                        f15 = f19;
                        f16 = f20;
                        f13 = f21;
                        iYhew03 = new IYhew0((EdgpIq(xke4AdRM, "anchorX", f17) * f18) + f3, (EdgpIq(xke4AdRM, "anchorY", f17) * max2) + f4, EdgpIq(xke4AdRM, "positionX", TimelineKeyframeEngine.ezDzCv6), EdgpIq(xke4AdRM, "positionY", TimelineKeyframeEngine.ezDzCv6), EdgpIq(xke4AdRM, "rotation", TimelineKeyframeEngine.ezDzCv6), EdgpIq(xke4AdRM, "scale", 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 960);
                        f17 = 0.5f;
                        z2 = false;
                        c = 46871;
                        iYhew0 = iYhew03;
                    }
                    break;
                case 1913935003:
                    if (str.equals("stretch_axis")) {
                        f15 = f19;
                        f16 = f20;
                        arrayList = arrayList4;
                        c = 46871;
                        iYhew03 = new IYhew0(f15, f16, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, EdgpIq(xke4AdRM, "scale", 1.0f), EdgpIq(xke4AdRM, "angle", TimelineKeyframeEngine.ezDzCv6), null, null, 768);
                        f13 = f21;
                        z2 = false;
                        iYhew0 = iYhew03;
                        break;
                    }
                default:
                    arrayList = arrayList4;
                    f15 = f19;
                    f16 = f20;
                    f13 = f21;
                    c = 46871;
                    z2 = false;
                    iYhew0 = iYhew03;
                    break;
            }
            if (iYhew0 != null) {
                arrayList.add(iYhew0);
            }
            max = f18;
            fArr4 = fArr;
            f11 = UI_f7;
            f12 = f8;
            arrayList3 = arrayList;
            f14 = f17;
        }
        return arrayList3;
    }

    public static ArrayList VIhQS3(List list, boolean Ads_z) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (JDp16((Xke4AdRM) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final ArrayList VqSO4Lt(HashSet hashSet, HashMap hashMap, List list, int i) {
        Iterable LjzdkTaiR2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!hashSet.contains(str) || i >= 32) {
                LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(str);
            } else {
                Iterable iterable = (List) hashMap.get(str);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((wrznDVW) it2.next()).f6rOkeW);
                }
                LjzdkTaiR2 = VqSO4Lt(hashSet, hashMap, arrayList2, i + 1);
            }
            kD6XDyk.rinpGNjq6(LjzdkTaiR2, arrayList);
        }
        return arrayList;
    }

    public static boolean WfEYtijf(byte[] bArr, int i, i42 i42Var) {
        int i2;
        String str = i42Var.wZgCypW;
        if (Objects.equals(str, "video/avc")) {
            byte Ads_b = bArr[4];
            if (((Ads_b & 96) >> 5) == 0 && ((i2 = Ads_b & 31) == 1 || i2 == 9 || i2 == 14)) {
                return false;
            }
        } else if (Objects.equals(str, "video/hevc")) {
            C9ZOf8Kr8 bZnQgG = bZnQgG(new MediaCodec_CMVPZf8S(bArr, 4, i + 4));
            int i3 = bZnQgG.f6rOkeW;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && bZnQgG.ezDzCv6 == i42Var.lfEweIeJ - 1) {
                return false;
            }
        }
        return true;
    }

    public static float[] YjE2wtb2(ArrayList arrayList, float f) {
        int size = arrayList.size();
        float[] fArr = l844Z;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float[] w1oFEcp8 = w1oFEcp8((IYhew0) obj, f, true);
            float[] fArr2 = new float[9];
            for (int i2 = 0; i2 < 3; i2++) {
                for (int i3 = 0; i3 < 3; i3++) {
                    float f2 = TimelineKeyframeEngine.ezDzCv6;
                    for (int i4 = 0; i4 < 3; i4++) {
                        f2 += fArr[(i4 * 3) + i3] * w1oFEcp8[(i2 * 3) + i4];
                    }
                    fArr2[(i2 * 3) + i3] = f2;
                }
            }
            fArr = fArr2;
        }
        return fArr;
    }

    public static C9ZOf8Kr8 bZnQgG(MediaCodec_CMVPZf8S cMVPZf8S) {
        cMVPZf8S.qLct9R1Ik();
        return new C9ZOf8Kr8(cMVPZf8S.LjzdkTaiR(6), cMVPZf8S.LjzdkTaiR(6), cMVPZf8S.LjzdkTaiR(3) - 1, false);
    }

    public static final void efpUr(URTwCe9Pt uRTwCe9Pt, Throwable th) {
        try {
            t0Rqvn t0rqvn = (t0Rqvn) uRTwCe9Pt.O6GpiiET(Timeline_t78RT.QVd7WzeM);
            if (t0rqvn != null) {
                t0rqvn.HFMOOd6dn(uRTwCe9Pt, th);
            } else {
                EffectDef_AzTh91e.lfEweIeJ(uRTwCe9Pt, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AudioDecodeAAC_Merged.yzolvGg(runtimeException, th);
                th = runtimeException;
            }
            EffectDef_AzTh91e.lfEweIeJ(uRTwCe9Pt, th);
        }
    }

    public static final void ezDzCv6(final long j, final boolean Ads_z, final boolean z2, final String str, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean z3;
        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
        a9wpCYS.tGbU5au(951825168);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = Ads_z ? androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(ag92vGOx1, 1.5f, XcKdE5p6S.IexGxNR, kw71SC.whjgU(6.0f)), 3.0f), kw71SC.whjgU(3.0f)), j, tkgrjv) : EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ag92vGOx1, kw71SC.whjgU(5.0f)), j, tkgrjv), 1.0f, XcKdE5p6S.rGxYDgGQl, kw71SC.whjgU(5.0f));
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.wZgCypW(ag92vGOx1, 22.0f), false, null, null, oeH2scV0n, 15);
            boolean Ads_z4 = (i2 & 7168) == 2048;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z4 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new kBLQA7O(str, 14);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 l844Z2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf).l844Z(whjgU2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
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
            if (z2) {
                a9wpCYS.rinpGNjq6(305482196);
                z3 = false;
                PoseTrack_SOH0xex.whjgU("A", null, Timeline_an1.nxY6Wnl(j) > 0.55f ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(10), 0, false, 0, 0, null, null, a9wpCYS, 1597446, 48, 260010);
                a9wpCYS2 = a9wpCYS;
            } else {
                a9wpCYS2 = a9wpCYS;
                z3 = false;
                a9wpCYS2.rinpGNjq6(300775032);
            }
            a9wpCYS2.VqSO4Lt(z3);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: cKsUrw21
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    Timeline_vOY1MgJ.ezDzCv6(j, Ads_z, z2, str, oeH2scV0n, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(xxxBs8 xxxbs8, float f, long j, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        xxxBs8 xxxbs82;
        int i3;
        float f2;
        final long j2;
        final xxxBs8 xxxbs83;
        final float f3;
        d1j8kzvbl v1apS2;
        xxxBs8 xxxbs84;
        float f4;
        boolean Ads_z;
        Object NypfFTf;
        a9wpCYS.tGbU5au(75144485);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            xxxbs82 = xxxbs8;
        } else if ((i & 6) == 0) {
            xxxbs82 = xxxbs8;
            i3 = i | (a9wpCYS.HFMOOd6dn(xxxbs82) ? 4 : 2);
        } else {
            xxxbs82 = xxxbs8;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            f2 = f;
            i3 |= a9wpCYS.ul9uLJUM(f2) ? 32 : 16;
            int i6 = 0;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
                j2 = j;
                a9wpCYS.VIhQS3();
                xxxbs83 = xxxbs82;
                f3 = f2;
            } else {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                    xxxbs84 = i4 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                    if (i5 != 0) {
                        f4 = edbPq9JK.f6rOkeW;
                        a9wpCYS.qLct9R1Ik();
                        xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(xxxbs84, 1.0f), f4);
                        Ads_z = (i3 & Token.DOT) == 32;
                        NypfFTf = a9wpCYS.NypfFTf();
                        if (!Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                            j2 = j;
                            NypfFTf = new GzlyJNwML(f4, j2, i6);
                            a9wpCYS.IlzY9q(NypfFTf);
                        } else {
                            j2 = j;
                        }
                        EffectDef_wUzRf.f6rOkeW(pCMOplmOO2, (dLG4I) NypfFTf, a9wpCYS, 0);
                        xxxbs83 = xxxbs84;
                        f3 = f4;
                    }
                } else {
                    a9wpCYS.VIhQS3();
                    xxxbs84 = xxxbs82;
                }
                f4 = f2;
                a9wpCYS.qLct9R1Ik();
                xxxBs8 pCMOplmOO22 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(xxxbs84, 1.0f), f4);
                if ((i3 & Token.DOT) == 32) {
                }
                NypfFTf = a9wpCYS.NypfFTf();
                if (Ads_z) {
                }
                j2 = j;
                NypfFTf = new GzlyJNwML(f4, j2, i6);
                a9wpCYS.IlzY9q(NypfFTf);
                EffectDef_wUzRf.f6rOkeW(pCMOplmOO22, (dLG4I) NypfFTf, a9wpCYS, 0);
                xxxbs83 = xxxbs84;
                f3 = f4;
            }
            v1apS2 = a9wpCYS.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new HZG6iE9() { // from class: ThxhJVOp
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        Timeline_vOY1MgJ.f6rOkeW(xxxBs8.this, f3, j2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        f2 = f;
        int i62 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static synchronized boolean j8bBm6Bc(Context context) {
        Boolean bool;
        synchronized (Timeline_vOY1MgJ.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f6rOkeW;
            if (context2 != null && (bool = whjgU) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            whjgU = null;
            Boolean valueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            whjgU = valueOf;
            f6rOkeW = applicationContext;
            return valueOf.booleanValue();
        }
    }

    public static Set jFnKp(List list, Set set) {
        list.getClass();
        set.getClass();
        if (!set.isEmpty() && ADIKda(list)) {
            AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(list);
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (rzxh6a5.UgSSdblux(0, (String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                HashSet hashSet = new HashSet(set);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list) {
                    String str = ((wrznDVW) obj2).AAWjF6fH;
                    Object obj3 = linkedHashMap.get(str);
                    if (obj3 == null) {
                        obj3 = lwH0w.rj2oTU(str, linkedHashMap);
                    }
                    ((List) obj3).add(obj2);
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    String str2 = (String) obj4;
                    hashSet.remove(str2);
                    HyZdy(linkedHashMap, hashSet, str2, 0);
                }
                kD6XDyk.tGbU5au(hashSet, new knpFlr2(7, rzxh6a5));
                return hashSet;
            }
        }
        return set;
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = O6GpiiET;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.0f, 17.25f);
        ol8hshfc.yzolvGg(21.0f);
        ol8hshfc.HFMOOd6dn(3.75f);
        ol8hshfc.pCMOplmOO(17.81f, 9.94f);
        ol8hshfc.ADIKda(-3.75f, -3.75f);
        ol8hshfc.pCMOplmOO(3.0f, 17.25f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.71f, 7.04f);
        ol8hshfc.l844Z(0.39f, -0.39f, 0.39f, -1.02f, TimelineKeyframeEngine.ezDzCv6, -1.41f);
        ol8hshfc.ADIKda(-2.34f, -2.34f);
        ol8hshfc.l844Z(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ADIKda(-1.83f, 1.83f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 3.75f, 3.75f, 1.83f, -1.83f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        O6GpiiET = whjgU2;
        return whjgU2;
    }

    public static void krCyMP(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static final void l844Z(boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i3;
        a9wpCYS.tGbU5au(-517052103);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            long j = Ads_z ? XcKdE5p6S.JDp16 : XcKdE5p6S.nxY6Wnl;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(ag92vGOx1, 38.0f);
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(EffectDef_dw.kYyJL6z(pCMOplmOO2, tjvwlVar), 1.0f, Ads_z ? XcKdE5p6S.JDp16 : XcKdE5p6S.rGxYDgGQl, tjvwlVar), false, clntcv2m.getProfile(), null, oeH2scV0n, 13), 11.0f, TimelineKeyframeEngine.ezDzCv6, 13.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, qLct9R1Ik2);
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
            PoseTrack_kDhNd.f6rOkeW(EffectDef_q6Jrxn.LjzdkTaiR(), clntcv2m.getProfile(), K1RHrz.wZgCypW(ag92vGOx1, 17.0f), j, a9wpCYS, 384, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
            i3 = 1;
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m.t1JJUv4nR() : clntcv2m.GNxzq85x(), null, j, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, lCFmWy0v.ETXmI, EffectDef_swMCD5Wa.kYyJL6z(1), null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 102260736, 0, 261674);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            i3 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new T3aE5io(Ads_z, oeH2scV0n, i, i3);
        }
    }

    public static final boolean lfEweIeJ(MKA2OqNGg mKA2OqNGg) {
        int ordinal = mKA2OqNGg.DeqBrqJkz.ul9uLJUM.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            Analytics_hLre3N.ADIKda();
                            return false;
                        }
                        MKA2OqNGg O6GpiiET2 = mKA2OqNGg.O6GpiiET();
                        if (O6GpiiET2 != null) {
                            return lfEweIeJ(O6GpiiET2);
                        }
                        Analytics_hLre3N.wZgCypW("Ads_no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t11 nATouEU(byte[] bArr, int i, int i2) {
        int u7AVZt5;
        int i3;
        int i4;
        int u7AVZt52;
        int i5;
        int u7AVZt53;
        boolean v1apS2;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f;
        int i14;
        float f2;
        int i15;
        int i16;
        boolean v1apS3;
        boolean v1apS4;
        int i17;
        MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S(bArr, i, i2);
        int LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(8);
        int LjzdkTaiR3 = cMVPZf8S.LjzdkTaiR(8);
        int LjzdkTaiR4 = cMVPZf8S.LjzdkTaiR(8);
        int u7AVZt54 = cMVPZf8S.u7AVZt5();
        if (LjzdkTaiR2 != 100 && LjzdkTaiR2 != 110 && LjzdkTaiR2 != 122 && LjzdkTaiR2 != 244 && LjzdkTaiR2 != 44 && LjzdkTaiR2 != 83 && LjzdkTaiR2 != 86 && LjzdkTaiR2 != 118 && LjzdkTaiR2 != 128) {
            if (LjzdkTaiR2 != 138) {
                u7AVZt5 = 1;
                i4 = 16;
                i5 = 0;
                u7AVZt52 = 0;
                cMVPZf8S.u7AVZt5();
                u7AVZt53 = cMVPZf8S.u7AVZt5();
                if (u7AVZt53 != 0) {
                    cMVPZf8S.u7AVZt5();
                } else if (u7AVZt53 == 1) {
                    cMVPZf8S.v1apS();
                    cMVPZf8S.kYyJL6z();
                    cMVPZf8S.kYyJL6z();
                    long u7AVZt55 = cMVPZf8S.u7AVZt5();
                    for (int i18 = 0; i18 < u7AVZt55; i18++) {
                        cMVPZf8S.u7AVZt5();
                    }
                }
                cMVPZf8S.u7AVZt5();
                cMVPZf8S.qLct9R1Ik();
                int u7AVZt56 = cMVPZf8S.u7AVZt5() + 1;
                int u7AVZt57 = cMVPZf8S.u7AVZt5() + 1;
                v1apS2 = cMVPZf8S.v1apS();
                int i19 = 2 - (v1apS2 ? 1 : 0);
                if (!v1apS2) {
                    cMVPZf8S.qLct9R1Ik();
                }
                cMVPZf8S.qLct9R1Ik();
                int i20 = u7AVZt56 * 16;
                int DataModel_i21 = u7AVZt57 * i19 * 16;
                if (cMVPZf8S.v1apS()) {
                    int u7AVZt58 = cMVPZf8S.u7AVZt5();
                    int u7AVZt59 = cMVPZf8S.u7AVZt5();
                    int u7AVZt510 = cMVPZf8S.u7AVZt5();
                    int u7AVZt511 = cMVPZf8S.u7AVZt5();
                    if (u7AVZt5 == 0) {
                        i17 = 1;
                    } else {
                        i17 = u7AVZt5 == 3 ? 1 : 2;
                        i19 *= u7AVZt5 == 1 ? 2 : 1;
                    }
                    i20 -= (u7AVZt58 + u7AVZt59) * i17;
                    DataModel_i21 -= (u7AVZt510 + u7AVZt511) * i19;
                }
                int i22 = i20;
                if (LjzdkTaiR2 != 44 || LjzdkTaiR2 == 86 || LjzdkTaiR2 == 100 || LjzdkTaiR2 == 110 || LjzdkTaiR2 == 122) {
                    i6 = LjzdkTaiR2;
                } else {
                    if (LjzdkTaiR2 != 244) {
                        i7 = i4;
                        Ads_i8 = LjzdkTaiR2;
                        int i23 = -1;
                        if (cMVPZf8S.v1apS()) {
                            if (cMVPZf8S.v1apS()) {
                                int LjzdkTaiR5 = cMVPZf8S.LjzdkTaiR(8);
                                if (LjzdkTaiR5 == 255) {
                                    int i24 = i4;
                                    int LjzdkTaiR6 = cMVPZf8S.LjzdkTaiR(i24);
                                    int LjzdkTaiR7 = cMVPZf8S.LjzdkTaiR(i24);
                                    if (LjzdkTaiR6 != 0 && LjzdkTaiR7 != 0) {
                                        f2 = LjzdkTaiR6 / LjzdkTaiR7;
                                        if (cMVPZf8S.v1apS()) {
                                            cMVPZf8S.qLct9R1Ik();
                                        }
                                        if (cMVPZf8S.v1apS()) {
                                            cMVPZf8S.rGxYDgGQl(3);
                                            int i25 = true != cMVPZf8S.v1apS() ? 2 : 1;
                                            if (cMVPZf8S.v1apS()) {
                                                int LjzdkTaiR8 = cMVPZf8S.LjzdkTaiR(8);
                                                int LjzdkTaiR9 = cMVPZf8S.LjzdkTaiR(8);
                                                cMVPZf8S.rGxYDgGQl(8);
                                                i15 = ak1.whjgU(LjzdkTaiR8);
                                                i16 = ak1.ezDzCv6(LjzdkTaiR9);
                                            } else {
                                                i15 = -1;
                                                i16 = -1;
                                            }
                                            i23 = i25;
                                        } else {
                                            i15 = -1;
                                            i16 = -1;
                                        }
                                        if (cMVPZf8S.v1apS()) {
                                            cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                        }
                                        if (cMVPZf8S.v1apS()) {
                                            cMVPZf8S.rGxYDgGQl(65);
                                        }
                                        v1apS3 = cMVPZf8S.v1apS();
                                        if (v1apS3) {
                                            tbvUv(cMVPZf8S);
                                        }
                                        v1apS4 = cMVPZf8S.v1apS();
                                        if (v1apS4) {
                                            tbvUv(cMVPZf8S);
                                        }
                                        if (!v1apS3 || v1apS4) {
                                            cMVPZf8S.qLct9R1Ik();
                                        }
                                        cMVPZf8S.qLct9R1Ik();
                                        if (cMVPZf8S.v1apS()) {
                                            cMVPZf8S.qLct9R1Ik();
                                            cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                            i7 = cMVPZf8S.u7AVZt5();
                                            cMVPZf8S.u7AVZt5();
                                        }
                                        i11 = i16;
                                        i10 = i23;
                                        i12 = u7AVZt52;
                                        f = f2;
                                        UI_i9 = DataModel_i21;
                                        i13 = i7;
                                        i14 = i15;
                                    }
                                } else if (LjzdkTaiR5 < 17) {
                                    f2 = K9OlLG[LjzdkTaiR5];
                                    if (cMVPZf8S.v1apS()) {
                                    }
                                    if (cMVPZf8S.v1apS()) {
                                    }
                                    if (cMVPZf8S.v1apS()) {
                                    }
                                    if (cMVPZf8S.v1apS()) {
                                    }
                                    v1apS3 = cMVPZf8S.v1apS();
                                    if (v1apS3) {
                                    }
                                    v1apS4 = cMVPZf8S.v1apS();
                                    if (v1apS4) {
                                    }
                                    if (!v1apS3) {
                                    }
                                    cMVPZf8S.qLct9R1Ik();
                                    cMVPZf8S.qLct9R1Ik();
                                    if (cMVPZf8S.v1apS()) {
                                    }
                                    i11 = i16;
                                    i10 = i23;
                                    i12 = u7AVZt52;
                                    f = f2;
                                    UI_i9 = DataModel_i21;
                                    i13 = i7;
                                    i14 = i15;
                                } else {
                                    cJndfciT.u7AVZt5("Unexpected aspect_ratio_idc value: ", LjzdkTaiR5, new StringBuilder(String.valueOf(LjzdkTaiR5).length() + 35));
                                }
                            }
                            f2 = 1.0f;
                            if (cMVPZf8S.v1apS()) {
                            }
                            if (cMVPZf8S.v1apS()) {
                            }
                            if (cMVPZf8S.v1apS()) {
                            }
                            if (cMVPZf8S.v1apS()) {
                            }
                            v1apS3 = cMVPZf8S.v1apS();
                            if (v1apS3) {
                            }
                            v1apS4 = cMVPZf8S.v1apS();
                            if (v1apS4) {
                            }
                            if (!v1apS3) {
                            }
                            cMVPZf8S.qLct9R1Ik();
                            cMVPZf8S.qLct9R1Ik();
                            if (cMVPZf8S.v1apS()) {
                            }
                            i11 = i16;
                            i10 = i23;
                            i12 = u7AVZt52;
                            f = f2;
                            UI_i9 = DataModel_i21;
                            i13 = i7;
                            i14 = i15;
                        } else {
                            UI_i9 = DataModel_i21;
                            i10 = -1;
                            i11 = -1;
                            i12 = u7AVZt52;
                            i13 = i7;
                            f = 1.0f;
                            i14 = -1;
                        }
                        return new t11(Ads_i8, LjzdkTaiR3, LjzdkTaiR4, u7AVZt54, i22, UI_i9, f, i12, i5, i14, i10, i11, i13);
                    }
                    i6 = 244;
                }
                if ((LjzdkTaiR3 & 16) == 0) {
                    Ads_i8 = i6;
                    i7 = 0;
                } else {
                    i7 = i4;
                    Ads_i8 = i6;
                }
                int i232 = -1;
                if (cMVPZf8S.v1apS()) {
                }
                return new t11(Ads_i8, LjzdkTaiR3, LjzdkTaiR4, u7AVZt54, i22, UI_i9, f, i12, i5, i14, i10, i11, i13);
            }
            LjzdkTaiR2 = 138;
        }
        u7AVZt5 = cMVPZf8S.u7AVZt5();
        if (u7AVZt5 == 3) {
            cMVPZf8S.v1apS();
            i3 = 3;
        } else {
            i3 = u7AVZt5;
        }
        i4 = 16;
        u7AVZt52 = cMVPZf8S.u7AVZt5();
        int u7AVZt512 = cMVPZf8S.u7AVZt5();
        cMVPZf8S.qLct9R1Ik();
        if (cMVPZf8S.v1apS()) {
            int i26 = i3 != 3 ? 8 : 12;
            int i27 = 0;
            while (i27 < i26) {
                if (cMVPZf8S.v1apS()) {
                    int i28 = i27 < 6 ? 16 : 64;
                    int i29 = 8;
                    int i30 = 8;
                    for (int i31 = 0; i31 < i28; i31++) {
                        if (i29 != 0) {
                            i29 = ((cMVPZf8S.kYyJL6z() + i30) + 256) % 256;
                        }
                        if (i29 != 0) {
                            i30 = i29;
                        }
                    }
                }
                i27++;
            }
        }
        i5 = u7AVZt512;
        cMVPZf8S.u7AVZt5();
        u7AVZt53 = cMVPZf8S.u7AVZt5();
        if (u7AVZt53 != 0) {
        }
        cMVPZf8S.u7AVZt5();
        cMVPZf8S.qLct9R1Ik();
        int u7AVZt562 = cMVPZf8S.u7AVZt5() + 1;
        int u7AVZt572 = cMVPZf8S.u7AVZt5() + 1;
        v1apS2 = cMVPZf8S.v1apS();
        int i192 = 2 - (v1apS2 ? 1 : 0);
        if (!v1apS2) {
        }
        cMVPZf8S.qLct9R1Ik();
        int i202 = u7AVZt562 * 16;
        int i212 = u7AVZt572 * i192 * 16;
        if (cMVPZf8S.v1apS()) {
        }
        int i222 = i202;
        if (LjzdkTaiR2 != 44) {
        }
        i6 = LjzdkTaiR2;
        if ((LjzdkTaiR3 & 16) == 0) {
        }
        int i2322 = -1;
        if (cMVPZf8S.v1apS()) {
        }
        return new t11(Ads_i8, LjzdkTaiR3, LjzdkTaiR4, u7AVZt54, i222, UI_i9, f, i12, i5, i14, i10, i11, i13);
    }

    public static final m9fuUr nRQYckxJL(Map map, HashSet hashSet, wrznDVW wrzndvw) {
        String str = wrzndvw.f6rOkeW;
        m9fuUr m9fuur = (m9fuUr) map.get(str);
        if (m9fuur == null) {
            return null;
        }
        return (!hashSet.contains(str) || (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6)) ? m9fuur : m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
    }

    public static final PKZt48 nccOKIk2y() {
        PKZt48 pKZt48 = LjzdkTaiR;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Opacity", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(17.66f, 8.0f, 12.0f, 2.35f);
        HFMOOd6dn2.pCMOplmOO(6.34f, 8.0f);
        HFMOOd6dn2.ul9uLJUM(4.78f, 9.56f, 4.0f, 11.64f, 4.0f, 13.64f);
        HFMOOd6dn2.ETXmI(0.78f, 4.11f, 2.34f, 5.67f);
        HFMOOd6dn2.ETXmI(3.61f, 2.35f, 5.66f, 2.35f);
        HFMOOd6dn2.ETXmI(4.1f, -0.79f, 5.66f, -2.35f);
        HFMOOd6dn2.QVd7WzeM(20.0f, 15.64f, 20.0f, 13.64f);
        HFMOOd6dn2.QVd7WzeM(19.22f, 9.56f, 17.66f, 8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 14.0f);
        HFMOOd6dn2.l844Z(0.01f, -2.0f, 0.62f, -3.27f, 1.76f, -4.4f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 5.27f);
        HFMOOd6dn2.ADIKda(4.24f, 4.38f);
        HFMOOd6dn2.ul9uLJUM(17.38f, 10.77f, 17.99f, 12.0f, 18.0f, 14.0f);
        HFMOOd6dn2.UgSSdblux(6.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LjzdkTaiR = whjgU2;
        return whjgU2;
    }

    public static List nxY6Wnl(List list) {
        if (!ADIKda(list)) {
            return list;
        }
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(list);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (rzxh6a5.LyrUgTu(wrzndvw)) {
                wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, true, false, false, null, null, null, null, null, false, null, 2095103);
            }
            arrayList.add(wrzndvw);
        }
        return arrayList;
    }

    public static int oi1me3gJ(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = i4 - 1;
        int i7 = pCMOplmOO[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int Ads_i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? ADIKda[i6] : AAWjF6fH[i6]) * 12) / i7) + Ads_i8) * 4;
        }
        int UI_i9 = i2 == 3 ? i3 == 2 ? QVd7WzeM[i6] : ETXmI[i6] : yzolvGg[i6];
        int i10 = Token.SETELEM_OP;
        if (i2 == 3) {
            return x81uH1X.ezDzCv6(UI_i9, Token.SETELEM_OP, i7, Ads_i8);
        }
        if (i3 == 1) {
            i10 = 72;
        }
        return x81uH1X.ezDzCv6(i10, UI_i9, i7, Ads_i8);
    }

    public static final void pCMOplmOO(IpEYJvcJe ipEYJvcJe, fREUByvd freubyvd) {
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
        Object HFMOOd6dn2 = ve0l8zy8r.ADIKda.HFMOOd6dn(bY4lO.kYyJL6z);
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn2;
        if (EffectDef_VVuLd.ezDzCv6(freubyvd)) {
            if (wiscaxpx != null && wiscaxpx.f6rOkeW == 8) {
                return;
            }
            Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(cSlMYE7u.kYyJL6z);
            if (HFMOOd6dn3 == null) {
                HFMOOd6dn3 = null;
            }
            mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn3;
            if (mvn6m5 != null) {
                ipEYJvcJe.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionPageUp, mvn6m5.f6rOkeW));
            }
            Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(cSlMYE7u.nccOKIk2y);
            if (HFMOOd6dn4 == null) {
                HFMOOd6dn4 = null;
            }
            mVN6m5 mvn6m52 = (mVN6m5) HFMOOd6dn4;
            if (mvn6m52 != null) {
                ipEYJvcJe.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionPageDown, mvn6m52.f6rOkeW));
            }
            Object HFMOOd6dn5 = j0ipPBO.HFMOOd6dn(cSlMYE7u.u7AVZt5);
            if (HFMOOd6dn5 == null) {
                HFMOOd6dn5 = null;
            }
            mVN6m5 mvn6m53 = (mVN6m5) HFMOOd6dn5;
            if (mvn6m53 != null) {
                ipEYJvcJe.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionPageLeft, mvn6m53.f6rOkeW));
            }
            Object HFMOOd6dn6 = j0ipPBO.HFMOOd6dn(cSlMYE7u.efpUr);
            mVN6m5 mvn6m54 = (mVN6m5) (HFMOOd6dn6 != null ? HFMOOd6dn6 : null);
            if (mvn6m54 != null) {
                ipEYJvcJe.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionPageRight, mvn6m54.f6rOkeW));
            }
        }
    }

    public static final void qLct9R1Ik(OEaAD oEaAD, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean Ads_z, boolean z2) {
        double d8;
        double Ads_d9;
        double Graphics_d10 = d5;
        double UI_d11 = (d7 / 180.0d) * 3.141592653589793d;
        double cos = Math.cos(UI_d11);
        double sin = Math.sin(UI_d11);
        double d12 = ((d2 * sin) + (d * cos)) / Graphics_d10;
        double d13 = ((d2 * cos) + ((-d) * sin)) / d6;
        double d14 = ((d4 * sin) + (d3 * cos)) / Graphics_d10;
        double d15 = ((d4 * cos) + ((-d3) * sin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double sqrt = (float) (Math.sqrt(d20) / 1.99999d);
            qLct9R1Ik(oEaAD, d, d2, d3, d4, Graphics_d10 * sqrt, d6 * sqrt, d7, Ads_z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d21);
        double UI_d22 = d16 * sqrt2;
        double d23 = sqrt2 * d17;
        if (Ads_z == z2) {
            d8 = d18 - d23;
            Ads_d9 = d19 + UI_d22;
        } else {
            d8 = d18 + d23;
            Ads_d9 = d19 - UI_d22;
        }
        double atan2 = Math.atan2(d13 - Ads_d9, d12 - d8);
        double atan22 = Math.atan2(d15 - Ads_d9, d14 - d8) - atan2;
        if (z2 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d24 = d8 * Graphics_d10;
        double d25 = Ads_d9 * d6;
        double d26 = (d24 * cos) - (d25 * sin);
        double d27 = (d25 * cos) + (d24 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(UI_d11);
        double sin2 = Math.sin(UI_d11);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d28 = -Graphics_d10;
        double d29 = d28 * cos2;
        double d30 = d6 * sin2;
        double d31 = (d29 * sin3) - (d30 * cos3);
        double d32 = d28 * sin2;
        double d33 = d6 * cos2;
        double d34 = (cos3 * d33) + (sin3 * d32);
        double d35 = atan22 / ceil;
        double d36 = d;
        double d37 = atan2;
        double d38 = d34;
        double d39 = d31;
        int i = 0;
        double d40 = d2;
        while (i < ceil) {
            double d41 = d37 + d35;
            double sin4 = Math.sin(d41);
            double cos4 = Math.cos(d41);
            double f6rOkeW2 = x81uH1X.f6rOkeW(Graphics_d10, cos2, cos4, d26) - (d30 * sin4);
            double d42 = sin2;
            double f6rOkeW3 = (d33 * sin4) + x81uH1X.f6rOkeW(d5, d42, cos4, d27);
            double d43 = (d29 * sin4) - (d30 * cos4);
            double d44 = (cos4 * d33) + (sin4 * d32);
            double d45 = d41 - d37;
            double tan = Math.tan(d45 / 2.0d);
            double sqrt3 = ((Math.sqrt(x81uH1X.f6rOkeW(tan, 3.0d, tan, 4.0d)) - 1.0d) * Math.sin(d45)) / 3.0d;
            oEaAD.HFMOOd6dn((float) ((d39 * sqrt3) + d36), (float) ((d38 * sqrt3) + d40), (float) (f6rOkeW2 - (sqrt3 * d43)), (float) (f6rOkeW3 - (sqrt3 * d44)), (float) f6rOkeW2, (float) f6rOkeW3);
            i++;
            ceil = ceil;
            d35 = d35;
            d26 = d26;
            d36 = f6rOkeW2;
            d40 = f6rOkeW3;
            d37 = d41;
            sin2 = d42;
            d39 = d43;
            d38 = d44;
            Graphics_d10 = d5;
        }
    }

    public static boolean rDKpR1(String str) {
        str.getClass();
        return (!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis");
    }

    public static float[] rGxYDgGQl(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2) {
        wrzndvw.getClass();
        m9fuur.getClass();
        float f3 = m9fuur.HFMOOd6dn * f;
        float f4 = m9fuur.pCMOplmOO * f2;
        boolean Ads_z = wrzndvw.ETXmI;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        float f6 = Ads_z ? m9fuur.AAWjF6fH : 0.0f;
        float UI_f7 = Ads_z ? m9fuur.QVd7WzeM : 0.0f;
        float[] fArr = new float[8];
        int i = 2;
        float[] fArr2 = {TimelineKeyframeEngine.ezDzCv6, f2};
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            float f8 = fArr2[i3];
            float[] fArr3 = new float[i];
            fArr3[0] = f5;
            fArr3[1] = f;
            int i4 = i2;
            int i5 = 0;
            while (i5 < i) {
                int i6 = i5;
                float[] fArr4 = fArr3;
                float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(f6, UI_f7, m9fuur.l844Z, (fArr3[i5] - f3) * m9fuur.ezDzCv6, (f8 - f4) * m9fuur.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6);
                int i7 = i4 + 1;
                fArr[i4] = m9fuur.f6rOkeW + f3 + OOSfM96gc[0];
                i4 += 2;
                fArr[i7] = m9fuur.whjgU + f4 + OOSfM96gc[1];
                i5 = i6 + 1;
                fArr3 = fArr4;
                i = 2;
            }
            i3++;
            i2 = i4;
            f5 = TimelineKeyframeEngine.ezDzCv6;
            i = 2;
        }
        return fArr;
    }

    public static final int rinpGNjq6(DataModel_xFIPftT xfipftt, ArrayList arrayList, owCtUf owctuf, rQxAQQ rqxaqq, int i, dLG4I dlg4i) {
        int i2 = (4 - (xfipftt.ADIKda % 4)) % 4;
        if (i2 != 0) {
            arrayList.add(new GLRender_SUeOQ7x(i2, 3));
        }
        xfipftt.ADIKda += i2;
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("buffer", 0);
        linkedHashMap.put("byteOffset", Integer.valueOf(xfipftt.ADIKda));
        linkedHashMap.put("byteLength", Integer.valueOf(i));
        owctuf.LyrUgTu(gs0LuPN);
        rQxAQQ.f6rOkeW(xfipftt.ADIKda + i, rqxaqq.l844Z, "baked GLB bytes");
        xfipftt.ADIKda += i;
        arrayList.add(dlg4i);
        return owctuf.f6rOkeW.size() - 1;
    }

    public static List rj2oTU(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (rDKpR1(((Xke4AdRM) it.next()).f6rOkeW)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (JDp16((Xke4AdRM) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    public static int tGbU5au(int i, byte[] bArr) {
        int i2;
        synchronized (VqSO4Lt) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    try {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = qLct9R1Ik;
                    int length = iArr.length;
                    if (length <= i4) {
                        qLct9R1Ik = Arrays.copyOf(iArr, length + length);
                    }
                    qLct9R1Ik[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int Ads_i8 = 0; Ads_i8 < i4; Ads_i8++) {
                int UI_i9 = qLct9R1Ik[Ads_i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, UI_i9);
                int i10 = i7 + UI_i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += UI_i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    public static void tbvUv(MediaCodec_CMVPZf8S cMVPZf8S) {
        int u7AVZt5 = cMVPZf8S.u7AVZt5() + 1;
        cMVPZf8S.rGxYDgGQl(8);
        for (int i = 0; i < u7AVZt5; i++) {
            cMVPZf8S.u7AVZt5();
            cMVPZf8S.u7AVZt5();
            cMVPZf8S.qLct9R1Ik();
        }
        cMVPZf8S.rGxYDgGQl(20);
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = v1apS;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FlashOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(7.0f, 2.0f));
        arrayList.add(new pcf73e(11.0f));
        arrayList.add(new HjjZ8(3.0f));
        arrayList.add(new pcf73e(9.0f));
        arrayList.add(new uonzo3H5s(7.0f, -12.0f));
        arrayList.add(new HjjZ8(-4.0f));
        arrayList.add(new uonzo3H5s(4.0f, -8.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        v1apS = whjgU2;
        return whjgU2;
    }

    public static final ulLZ5hwB udFZ2CUi(G47j96X g47j96X) {
        return new ulLZ5hwB(Math.round(g47j96X.f6rOkeW), Math.round(g47j96X.whjgU), Math.round(g47j96X.ezDzCv6), Math.round(g47j96X.ul9uLJUM));
    }

    public static final void ul9uLJUM(String str, boolean Ads_z, long j, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        long j2;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        dlg4i.getClass();
        a9wpCYS3.tGbU5au(-962068563);
        int i2 = i | (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS3.UgSSdblux(j) ? 256 : Token.CATCH) | (a9wpCYS3.ADIKda(dlg4i) ? 2048 : 1024);
        if (a9wpCYS3.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 VqSO4Lt2 = MediaCodec_X5PRUel.VqSO4Lt(ag92vGOx1, 12.0f, 2.0f, 12.0f, 8.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 0);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, VqSO4Lt2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
            int i3 = 2048;
            PoseTrack_SOH0xex.whjgU(clntcv2m.ElQwYHj(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(ag92vGOx1, PoseTrack_fr1.QVd7WzeM(a9wpCYS4));
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS4, 54);
            int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, vnhhF08tq);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH2);
            boolean z3 = !Ads_z && str == null;
            String mR9lCDKMT = clntcv2m.mR9lCDKMT();
            int i4 = i2 & 7168;
            boolean Ads_z4 = i4 == 2048;
            Object NypfFTf = a9wpCYS4.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (Ads_z4 || NypfFTf == obj) {
                NypfFTf = new NDgmBkj(dlg4i, 20);
                a9wpCYS4.IlzY9q(NypfFTf);
            }
            ezDzCv6(j, z3, true, mR9lCDKMT, (OeH2scV0n) NypfFTf, a9wpCYS4, ((i2 >> 6) & 14) | 384);
            a9wpCYS4.rinpGNjq6(-2034799606);
            int i5 = 0;
            for (Object obj2 : OtnpdvDRR.f6rOkeW) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                eDu4l edu4l = (eDu4l) obj2;
                long j3 = edu4l.whjgU;
                if (Ads_z || !EffectDef_kpF3wsvz.efpUr(str, edu4l.f6rOkeW)) {
                    j2 = j3;
                    z2 = false;
                } else {
                    j2 = j3;
                    z2 = true;
                }
                String K9OlLG2 = H6OWkXZ5h.K9OlLG(clntcv2m.ElQwYHj(), " ", i6);
                boolean HFMOOd6dn2 = (i4 == i3) | a9wpCYS4.HFMOOd6dn(edu4l);
                Object NypfFTf2 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf2 == obj) {
                    NypfFTf2 = new Billing_d7QC5z58(dlg4i, 7, edu4l);
                    a9wpCYS4.IlzY9q(NypfFTf2);
                }
                ezDzCv6(j2, z2, false, K9OlLG2, (OeH2scV0n) NypfFTf2, a9wpCYS4, 384);
                i5 = i6;
                i3 = 2048;
            }
            x81uH1X.qLct9R1Ik(a9wpCYS4, false, true, true);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), a9wpCYS4, 6);
            a9wpCYS2 = a9wpCYS4;
        } else {
            a9wpCYS3.VIhQS3();
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_onacFuf(str, Ads_z, j, dlg4i, i);
        }
    }

    public static final PKZt48 v1apS() {
        PKZt48 pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.BubbleChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(7.2f, 14.4f));
        arrayList.add(new EvZ61(-3.2f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, TimelineKeyframeEngine.ezDzCv6, true, true, 6.4f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, TimelineKeyframeEngine.ezDzCv6, true, true, -6.4f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new bLzE5q(14.8f, 18.0f));
        arrayList2.add(new EvZ61(-2.0f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(new UxZ06EB(2.0f, 2.0f, TimelineKeyframeEngine.ezDzCv6, true, true, 4.0f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(new UxZ06EB(2.0f, 2.0f, TimelineKeyframeEngine.ezDzCv6, true, true, -4.0f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d3 = new T6lqm57d(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new bLzE5q(15.2f, 8.8f));
        arrayList3.add(new EvZ61(-4.8f, TimelineKeyframeEngine.ezDzCv6));
        arrayList3.add(new UxZ06EB(4.8f, 4.8f, TimelineKeyframeEngine.ezDzCv6, true, true, 9.6f, TimelineKeyframeEngine.ezDzCv6));
        arrayList3.add(new UxZ06EB(4.8f, 4.8f, TimelineKeyframeEngine.ezDzCv6, true, true, -9.6f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rj2oTU = whjgU2;
        return whjgU2;
    }

    public static final void vm8bbaTX(Gs0LuPN gs0LuPN) {
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        Gs0LuPN wZgCypW2 = gs0LuPN.wZgCypW("extensions");
        Gs0LuPN wZgCypW3 = wZgCypW2 != null ? wZgCypW2.wZgCypW("KHR_texture_transform") : null;
        if (wZgCypW3 != null && linkedHashMap.containsKey("index")) {
            if (wZgCypW3.f6rOkeW.containsKey("texCoord")) {
                gs0LuPN.v1apS(wZgCypW3.f6rOkeW("texCoord"), "texCoord");
            }
            LinkedHashMap linkedHashMap2 = gs0LuPN.UgSSdblux("extensions").f6rOkeW;
            GLRender_Nah0nt.AAWjF6fH(linkedHashMap2).remove("KHR_texture_transform");
            if (linkedHashMap2.size() == 0) {
                GLRender_Nah0nt.AAWjF6fH(linkedHashMap).remove("extensions");
            }
        }
        Iterator it = PXGrCl.NypfFTf(PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH())).iterator();
        while (it.hasNext()) {
            Gs0LuPN wZgCypW4 = gs0LuPN.wZgCypW((String) it.next());
            if (wZgCypW4 != null) {
                vm8bbaTX(wZgCypW4);
            }
        }
    }

    public static w42 vnhhF08tq(w42 w42Var, w42 w42Var2) {
        UI_uv0 uv0Var = new UI_uv0(3);
        pvwaZB pvwazb = new pvwaZB((g6) uv0Var.AAWjF6fH);
        Net_RFYrcIjg rFYrcIjg = new Net_RFYrcIjg(1, pvwazb, new AtomicBoolean(false), uv0Var);
        dSta2FfV2 dsta2ffv2 = ul9uLJUM;
        w42Var.UgSSdblux(dsta2ffv2, rFYrcIjg);
        w42Var2.UgSSdblux(dsta2ffv2, rFYrcIjg);
        return pvwazb.f6rOkeW;
    }

    public static float[] w1oFEcp8(IYhew0 iYhew0, float f, boolean Ads_z) {
        float[] fArr = iYhew0.ADIKda;
        float f2 = iYhew0.ul9uLJUM;
        float f3 = iYhew0.whjgU;
        float f4 = iYhew0.ezDzCv6;
        float f5 = iYhew0.f6rOkeW;
        if (fArr != null) {
            if (!Ads_z) {
                return fArr;
            }
            float[] fArr2 = iYhew0.AAWjF6fH;
            fArr2.getClass();
            return fArr2;
        }
        float max = Math.max(iYhew0.UgSSdblux, 1.0E-4f);
        if (Ads_z) {
            max = 1.0f / max;
        }
        float f6 = iYhew0.l844Z;
        if (!Ads_z) {
            f6 = -f6;
        }
        double radians = Math.toRadians(f6);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        double radians2 = Math.toRadians(iYhew0.pCMOplmOO);
        float cos2 = (float) Math.cos(radians2);
        float UI_f7 = -((float) Math.sin(radians2));
        float max2 = Math.max(iYhew0.HFMOOd6dn, 0.01f);
        if (Ads_z) {
            max2 = 1.0f / max2;
        }
        float f8 = max2 - 1.0f;
        float Ads_f9 = f8 * cos2;
        float f10 = (cos2 * Ads_f9) + 1.0f;
        float f11 = Ads_f9 * UI_f7;
        float wG8XtF = v9PYFr2V.wG8XtF(f8, UI_f7, UI_f7, 1.0f);
        float f12 = sin * f11;
        float f13 = ((cos * f10) - f12) * max;
        float f14 = f11 * cos;
        float f15 = ((f14 - (sin * wG8XtF)) * max) / f;
        float f16 = ((sin * f10) + f14) * max * f;
        float efpUr = v9PYFr2V.efpUr(cos, wG8XtF, f12, max);
        float f17 = Ads_z ? f5 + f4 : f5;
        float f18 = Ads_z ? f3 + f2 : f3;
        if (!Ads_z) {
            f5 += f4;
        }
        if (!Ads_z) {
            f3 += f2;
        }
        return new float[]{f13, f16, TimelineKeyframeEngine.ezDzCv6, f15, efpUr, TimelineKeyframeEngine.ezDzCv6, f5 - ((f15 * f18) + (f13 * f17)), f3 - ((f18 * efpUr) + (f17 * f16)), 1.0f};
    }

    public static final void wDcZsq(PoseTrack_A9wpCYS a9wpCYS, HZG6iE9 hZG6iE9) {
        hZG6iE9.getClass();
        GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
        hZG6iE9.invoke(a9wpCYS, 1);
    }

    public static boolean wG8XtF(Timeline_CIEeezFy cIEeezFy, long j) {
        cIEeezFy.getClass();
        return j > 0 && !NypfFTf(cIEeezFy, j).isEmpty();
    }

    public static final void wZgCypW(HashSet hashSet, HashMap hashMap, wrznDVW wrzndvw, int i) {
        ArrayList arrayList;
        if (!hashSet.add(wrzndvw.f6rOkeW) || i >= 32 || (arrayList = (ArrayList) hashMap.get(wrzndvw.f6rOkeW)) == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wZgCypW(hashSet, hashMap, (wrznDVW) obj, i + 1);
        }
    }

    public static final ulLZ5hwB whjgU(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new ulLZ5hwB(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    public static String y5Wb1RRUB(i42 i42Var) {
        String str;
        String str2 = i42Var.wZgCypW;
        if (Objects.equals(str2, "video/dolby-vision") && (str = i42Var.QVd7WzeM) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }

    public static int yzolvGg(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }
}
