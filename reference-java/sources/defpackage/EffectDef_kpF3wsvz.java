package defpackage;

import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.opengl.GLES20;
import android.os.Build;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.playback.PreviewSyncController;
import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_kpF3wsvz {
    public static final ba1 K9OlLG;
    public static final MLInfer_WIy18LJq[] LjzdkTaiR;
    public static final Analytics_js1 UgSSdblux;
    public static final ba1 VqSO4Lt;
    public static PKZt48 YjE2wtb2;
    public static PKZt48 efpUr;
    public static final pn7NluK0v f6rOkeW;
    public static final l91 kYyJL6z;
    public static final ss1 l844Z;
    public static PKZt48 nccOKIk2y;
    public static final UI_ap u7AVZt5;
    public static final as1 ul9uLJUM;
    public static final MLInfer_WIy18LJq v1apS;
    public static PKZt48 wDcZsq;
    public static PKZt48 wG8XtF;
    public static final pn7NluK0v whjgU = new pn7NluK0v(2);
    public static final gLNyYS ezDzCv6 = new gLNyYS();
    public static final h7SNN HFMOOd6dn = h7SNN.rGxYDgGQl;
    public static final EgQKZ pCMOplmOO = EgQKZ.ETXmI;
    public static final h7SNN ADIKda = h7SNN.nccOKIk2y;
    public static final DH5Fzgk AAWjF6fH = DH5Fzgk.ADIKda;
    public static final h7SNN QVd7WzeM = h7SNN.K9OlLG;
    public static final EgQKZ ETXmI = EgQKZ.QVd7WzeM;
    public static final h7SNN yzolvGg = h7SNN.VqSO4Lt;
    public static final EgQKZ LyrUgTu = EgQKZ.ADIKda;
    public static final h7SNN wZgCypW = h7SNN.v1apS;
    public static final DH5Fzgk qLct9R1Ik = DH5Fzgk.ETXmI;
    public static final float rj2oTU = 8.0f;
    public static final float rGxYDgGQl = 24.0f;
    public static final int[] O6GpiiET = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    static {
        int i = 3;
        f6rOkeW = new pn7NluK0v(i);
        int i2 = 11;
        ul9uLJUM = new as1(i2);
        l844Z = new ss1(i2);
        UgSSdblux = new Analytics_js1(i2);
        K9OlLG = new ba1("NULL", i);
        VqSO4Lt = new ba1("UNINITIALIZED", i);
        MLInfer_WIy18LJq wIy18LJq = new MLInfer_WIy18LJq("app_set_id");
        v1apS = wIy18LJq;
        LjzdkTaiR = new MLInfer_WIy18LJq[]{wIy18LJq};
        kYyJL6z = new l91();
        u7AVZt5 = new UI_ap(25);
    }

    public static double[] A05T2PMh(double[] dArr, double d, double d2, double d3) {
        dArr.getClass();
        return new double[]{(dArr[6] * d3) + (dArr[3] * d2) + (dArr[0] * d), (dArr[7] * d3) + (dArr[4] * d2) + (dArr[1] * d), (dArr[8] * d3) + (dArr[5] * d2) + (dArr[2] * d)};
    }

    public static final ngElQn AAWjF6fH(final long j, final long j2, final xIoW1C xiow1c, final ixiNe ixine, wrznDVW wrzndvw, final List list, final Map map, final Map map2, final Map map3, final Map map4, final Map map5, final boolean Ads_z) {
        return Graphics_yhKfRoIU.NypfFTf(wrzndvw, list, new dLG4I() { // from class: jHdnlQR4
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                String str = wrzndvw2.f6rOkeW;
                Map map6 = map;
                boolean z2 = Ads_z;
                if (EffectDef_kpF3wsvz.ADIKda(str, map6, z2)) {
                    return null;
                }
                return EffectDef_kpF3wsvz.yzolvGg(j, j2, xiow1c, ixine, wrzndvw2, list, map2, map6, map3, map4, map5, z2);
            }
        });
    }

    public static double[] ABtCvv(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        double[] dArr3 = new double[9];
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = i * 3;
                dArr3[i3 + i2] = (dArr[i3 + 2] * dArr2[i2 + 6]) + (dArr[i3 + 1] * dArr2[i2 + 3]) + (dArr[i3] * dArr2[i2]);
            }
        }
        return dArr3;
    }

    public static final boolean ADIKda(String str, Map map, boolean Ads_z) {
        wrznDVW wrzndvw;
        return Ads_z && str != null && (wrzndvw = (wrznDVW) map.get(str)) != null && pE6DD.UgSSdblux(wrzndvw);
    }

    public static double BeCsUfuE(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    public static void CaRhJh1(int i, int[] iArr, int[] iArr2, boolean Ads_z) {
        if (iArr.length == 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float max = (i - i3) / Math.max(iArr.length - 1, 1);
        float f = (Ads_z && iArr.length == 1) ? max : TimelineKeyframeEngine.ezDzCv6;
        if (Ads_z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                iArr2[length] = Math.round(f);
                f += i5 + max;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        while (i2 < length2) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f);
            f += i7 + max;
            i2++;
            i6++;
        }
    }

    public static final PKZt48 DeqBrqJkz() {
        PKZt48 pKZt48 = wG8XtF;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FlipToBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(9.0f, 7.0f);
        ol8hshfc.pCMOplmOO(7.0f, 7.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(9.0f, 7.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 11.0f);
        ol8hshfc.pCMOplmOO(7.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 3.0f);
        ol8hshfc.l844Z(-1.11f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(9.0f, 3.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 13.0f, 15.0f, -2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 3.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 3.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 17.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(7.0f, 15.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 13.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 9.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 2.0f, 21.0f, 7.0f, -2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 17.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(5.0f, 7.0f);
        ol8hshfc.pCMOplmOO(3.0f, 7.0f);
        ol8hshfc.LyrUgTu(12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(12.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 19.0f);
        ol8hshfc.pCMOplmOO(5.0f, 7.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.0f, 5.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 2.0f, 17.0f, 3.0f, -2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.0f, 17.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wG8XtF = whjgU2;
        return whjgU2;
    }

    public static /* synthetic */ float[] ETXmI(List list, boolean Ads_z, Map map, Map map2, long j, long j2, Map map3, Map map4, xIoW1C xiow1c, ixiNe ixine, String str) {
        return QVd7WzeM(j, j2, xiow1c, ixine, str, list, map, map2, map3, map4, u3kuG.ADIKda, Ads_z, false);
    }

    public static String EdgpIq(Lo1wW3vo lo1wW3vo, String str) {
        String name;
        Long l;
        Long l2;
        str.getClass();
        ODAl9zR2E oDAl9zR2E = lo1wW3vo.f6rOkeW;
        String name2 = oDAl9zR2E.name();
        VF0DVqz vF0DVqz = lo1wW3vo.whjgU;
        if (vF0DVqz == null || (name = vF0DVqz.f6rOkeW) == null) {
            name = oDAl9zR2E.name();
        }
        long j = -1;
        long longValue = (vF0DVqz == null || (l2 = vF0DVqz.whjgU) == null) ? -1L : l2.longValue();
        if (vF0DVqz != null && (l = vF0DVqz.ezDzCv6) != null) {
            j = l.longValue();
        }
        StringBuilder kYyJL6z2 = H6OWkXZ5h.kYyJL6z("import failure=", name2, " tier=", str, " reason=");
        kYyJL6z2.append(name);
        kYyJL6z2.append(" actual=");
        kYyJL6z2.append(longValue);
        kYyJL6z2.append(" limit=");
        kYyJL6z2.append(j);
        return kYyJL6z2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void HFMOOd6dn(GH189hEdB gH189hEdB, String str, RIs4oPKOG rIs4oPKOG, Map map, Map map2, LinkedHashMap linkedHashMap, xIoW1C xiow1c, ixiNe ixine, List list, List list2, boolean Ads_z, jAL4kp1Rj jal4kp1rj, long j, long j2, Map map3, wrznDVW wrzndvw, float f, boolean z2) {
        W6rmK8c rj2oTU2;
        float f2;
        float f3;
        long j3;
        List list3;
        boolean efpUr2 = efpUr(wrzndvw.f6rOkeW, str);
        if ((wrzndvw.ul9uLJUM instanceof Qcmk62) || (rj2oTU2 = rj2oTU(map, map2, linkedHashMap, xiow1c, ixine, list, list2, Ads_z, jal4kp1rj, j, j2, map3, wrzndvw, z2)) == null) {
            return;
        }
        List list4 = rj2oTU2.f6rOkeW;
        if (!efpUr2) {
            int i = Graphics_zo2DwT.whjgU;
            gH189hEdB.getClass();
            rIs4oPKOG.getClass();
            if (list4.size() != 4) {
                return;
            }
            f2 = f >= 1.0E-4f ? f : 1.0E-4f;
            Graphics_zo2DwT.whjgU(gH189hEdB, list4, FLGa5.ezDzCv6(Graphics_zo2DwT.f6rOkeW, 0.55f), rIs4oPKOG.JYycKj(1.0f) / f2, rIs4oPKOG.JYycKj(5.0f) / f2);
            return;
        }
        int i2 = Graphics_zo2DwT.whjgU;
        long j4 = rj2oTU2.whjgU;
        gH189hEdB.getClass();
        rIs4oPKOG.getClass();
        if (list4.size() != 4) {
            return;
        }
        f2 = f >= 1.0E-4f ? f : 1.0E-4f;
        float JYycKj = rIs4oPKOG.JYycKj(6.0f) / f2;
        float JYycKj2 = rIs4oPKOG.JYycKj(1.5f) / f2;
        float JYycKj3 = rIs4oPKOG.JYycKj(1.0f) / f2;
        long j5 = Graphics_zo2DwT.f6rOkeW;
        Graphics_zo2DwT.whjgU(gH189hEdB, list4, j5, JYycKj2, rIs4oPKOG.JYycKj(8.0f) / f2);
        if (Graphics_zo2DwT.l844Z(list4, f2, rIs4oPKOG)) {
            j3 = j4;
            f3 = JYycKj3;
            list3 = oq9Xze3p.w1oFEcp8(list4.get(0), new GXIrryl0(Graphics_zo2DwT.ezDzCv6(((GXIrryl0) list4.get(0)).f6rOkeW, ((GXIrryl0) list4.get(1)).f6rOkeW)), list4.get(1), new GXIrryl0(Graphics_zo2DwT.ezDzCv6(((GXIrryl0) list4.get(1)).f6rOkeW, ((GXIrryl0) list4.get(2)).f6rOkeW)), list4.get(2), new GXIrryl0(Graphics_zo2DwT.ezDzCv6(((GXIrryl0) list4.get(2)).f6rOkeW, ((GXIrryl0) list4.get(3)).f6rOkeW)), list4.get(3), new GXIrryl0(Graphics_zo2DwT.ezDzCv6(((GXIrryl0) list4.get(3)).f6rOkeW, ((GXIrryl0) list4.get(0)).f6rOkeW)));
        } else {
            f3 = JYycKj3;
            j3 = j4;
            list3 = list4;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            long j6 = ((GXIrryl0) it.next()).f6rOkeW;
            int i3 = (int) (j6 >> 32);
            float f4 = JYycKj / 2.0f;
            int i4 = (int) (j6 & 4294967295L);
            GH189hEdB.IexGxNR(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(Float.intBitsToFloat(i4) - f4) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat(i3) - f4) << 32), (Float.floatToRawIntBits(r39) & 4294967295L) | (Float.floatToRawIntBits(r39) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
            float f5 = f3;
            GH189hEdB.IexGxNR(gH189hEdB, j5, (Float.floatToRawIntBits(Float.intBitsToFloat(i4) - f4) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat(i3) - f4) << 32), (Float.floatToRawIntBits(r39) << 32) | (Float.floatToRawIntBits(r39) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f5, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
            JYycKj2 = JYycKj2;
            JYycKj = JYycKj;
            f3 = f5;
        }
        float f6 = JYycKj2;
        Graphics_zo2DwT.f6rOkeW(gH189hEdB, j3, rIs4oPKOG, f, false);
        long ezDzCv62 = Graphics_zo2DwT.ezDzCv6(((GXIrryl0) list4.get(0)).f6rOkeW, ((GXIrryl0) list4.get(1)).f6rOkeW);
        long ul9uLJUM2 = Graphics_zo2DwT.ul9uLJUM(rIs4oPKOG.JYycKj(24.0f) / f2, list4);
        float JYycKj4 = rIs4oPKOG.JYycKj(5.0f) / f2;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j5, ezDzCv62, ul9uLJUM2, f6, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long j7 = FLGa5.l844Z;
        ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
        GH189hEdB.nRQYckxJL(gH189hEdB, j7, JYycKj4, ul9uLJUM2, TimelineKeyframeEngine.ezDzCv6, ytmfren3v, Token.ASSIGN_MOD);
        GH189hEdB.nRQYckxJL(gH189hEdB, j5, JYycKj4, ul9uLJUM2, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
        float JYycKj5 = rIs4oPKOG.JYycKj(3.0f) / f2;
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        int i5 = (int) (ul9uLJUM2 >> 32);
        int i6 = (int) (ul9uLJUM2 & 4294967295L);
        float UI_f7 = 0.5f * JYycKj5;
        f6rOkeW2.AAWjF6fH(Float.intBitsToFloat(i5) - JYycKj5, Float.intBitsToFloat(i6) - UI_f7);
        float f8 = 0.3f * JYycKj5;
        float Ads_f9 = 0.8f * JYycKj5;
        f6rOkeW2.f6rOkeW.quadTo(Float.intBitsToFloat(i5) - UI_f7, Float.intBitsToFloat(i6) - JYycKj5, Float.intBitsToFloat(i5) + f8, Float.intBitsToFloat(i6) - Ads_f9);
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j5, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f3, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
        f6rOkeW3.AAWjF6fH(Float.intBitsToFloat(i5) + f8, Float.intBitsToFloat(i6) - Ads_f9);
        f6rOkeW3.ADIKda((0.6f * JYycKj5) + Float.intBitsToFloat(i5), Float.intBitsToFloat(i6) - f8);
        f6rOkeW3.ADIKda(Float.intBitsToFloat(i5) - (JYycKj5 * 0.1f), Float.intBitsToFloat(i6) - UI_f7);
        f6rOkeW3.UgSSdblux();
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW3, j5, TimelineKeyframeEngine.ezDzCv6, ytmfren3v, 52);
    }

    public static final PKZt48 HyZdy() {
        PKZt48 pKZt48 = nccOKIk2y;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 9.0f);
        ol8hshfc.ADIKda(1.25f, -2.75f);
        ol8hshfc.pCMOplmOO(23.0f, 5.0f);
        ol8hshfc.ADIKda(-2.75f, -1.25f);
        ol8hshfc.pCMOplmOO(19.0f, 1.0f);
        ol8hshfc.ADIKda(-1.25f, 2.75f);
        ol8hshfc.pCMOplmOO(15.0f, 5.0f);
        ol8hshfc.ADIKda(2.75f, 1.25f);
        ol8hshfc.pCMOplmOO(19.0f, 9.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(11.5f, 9.5f);
        ol8hshfc.pCMOplmOO(9.0f, 4.0f);
        ol8hshfc.pCMOplmOO(6.5f, 9.5f);
        ol8hshfc.pCMOplmOO(1.0f, 12.0f);
        ol8hshfc.ADIKda(5.5f, 2.5f);
        ol8hshfc.pCMOplmOO(9.0f, 20.0f);
        ol8hshfc.ADIKda(2.5f, -5.5f);
        ol8hshfc.pCMOplmOO(17.0f, 12.0f);
        ol8hshfc.ADIKda(-5.5f, -2.5f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 15.0f);
        ol8hshfc.ADIKda(-1.25f, 2.75f);
        ol8hshfc.pCMOplmOO(15.0f, 19.0f);
        ol8hshfc.ADIKda(2.75f, 1.25f);
        ol8hshfc.pCMOplmOO(19.0f, 23.0f);
        ol8hshfc.ADIKda(1.25f, -2.75f);
        ol8hshfc.pCMOplmOO(23.0f, 19.0f);
        ol8hshfc.ADIKda(-2.75f, -1.25f);
        ol8hshfc.pCMOplmOO(19.0f, 15.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        nccOKIk2y = whjgU2;
        return whjgU2;
    }

    public static H2ruV ICM9sxe(float[] fArr, H2ruV h2ruV) {
        h2ruV.getClass();
        float f = fArr[0];
        float f2 = h2ruV.f6rOkeW;
        float f3 = fArr[4];
        float f4 = h2ruV.whjgU;
        float f5 = (f3 * f4) + (f * f2);
        float f6 = fArr[8];
        float UI_f7 = h2ruV.ezDzCv6;
        return new H2ruV((f6 * UI_f7) + f5 + fArr[12], (fArr[9] * UI_f7) + (fArr[5] * f4) + (fArr[1] * f2) + fArr[13], (fArr[10] * UI_f7) + (fArr[6] * f4) + (fArr[2] * f2) + fArr[14]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r4 = r4.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r4 = r4.getText();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void IexGxNR(UI_GDNnJe gDNnJe, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        AygWxDl aygWxDl;
        fREUByvd freubyvd;
        dLG4I dlg4i;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long keyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse j8bBm6Bc = UI_tHwGk9.j8bBm6Bc(longSparseArray.get(keyAt));
            if (j8bBm6Bc != null && value != null && text != null && (aygWxDl = (AygWxDl) gDNnJe.HFMOOd6dn().whjgU((int) keyAt)) != null && (freubyvd = aygWxDl.f6rOkeW) != null) {
                Object HFMOOd6dn2 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(cSlMYE7u.QVd7WzeM);
                if (HFMOOd6dn2 == null) {
                    HFMOOd6dn2 = null;
                }
                mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn2;
                if (mvn6m5 != null && (dlg4i = (dLG4I) mvn6m5.whjgU) != null) {
                }
            }
        }
    }

    public static void IlzY9q(String str) {
        FVZOGnye fVZOGnye = new FVZOGnye(H6OWkXZ5h.VqSO4Lt("lateinit property ", str, " has not been initialized"), 8);
        WfEYtijf(fVZOGnye, EffectDef_kpF3wsvz.class.getName());
        throw fVZOGnye;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final String JDp16(String str) {
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1664118616:
                if (lowerCase.equals("video/3gpp")) {
                    return "H.263";
                }
                break;
            case -1662735862:
                if (lowerCase.equals("video/av01")) {
                    return "AV1";
                }
                break;
            case -1662541442:
                if (lowerCase.equals("video/hevc")) {
                    return "H.265 (HEVC)";
                }
                break;
            case -1606874997:
                if (lowerCase.equals("audio/amr-wb")) {
                    return "AMR-WB";
                }
                break;
            case -1003765268:
                if (lowerCase.equals("audio/vorbis")) {
                    return "Vorbis";
                }
                break;
            case -53558318:
                if (lowerCase.equals("audio/mp4a-latm")) {
                    return "AAC";
                }
                break;
            case 187094639:
                if (lowerCase.equals("audio/raw")) {
                    return "PCM";
                }
                break;
            case 1187890754:
                if (lowerCase.equals("video/mp4v-es")) {
                    return "MPEG-4";
                }
                break;
            case 1331836730:
                if (lowerCase.equals("video/avc")) {
                    return "H.264";
                }
                break;
            case 1503095341:
                if (lowerCase.equals("audio/3gpp")) {
                    return "AMR-NB";
                }
                break;
            case 1504619009:
                if (lowerCase.equals("audio/flac")) {
                    return "FLAC";
                }
                break;
            case 1504831518:
                if (lowerCase.equals("audio/mpeg")) {
                    return "MP3";
                }
                break;
            case 1504891608:
                if (lowerCase.equals("audio/opus")) {
                    return "Opus";
                }
                break;
            case 1599127256:
                if (lowerCase.equals("video/x-vnd.on2.vp8")) {
                    return "VP8";
                }
                break;
            case 1599127257:
                if (lowerCase.equals("video/x-vnd.on2.vp9")) {
                    return "VP9";
                }
                break;
        }
        String upperCase = FrFCZD.Jtx7w0m(str, '/', str).toUpperCase(locale);
        upperCase.getClass();
        return upperCase;
    }

    public static LinkedHashSet JYycKj(String str, List list) {
        boolean Ads_z;
        list.getClass();
        str.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(str);
        for (boolean z2 = true; z2; z2 = Ads_z) {
            Iterator it = list.iterator();
            Ads_z = false;
            while (it.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it.next();
                String str2 = wrzndvw.AAWjF6fH;
                if (str2 != null && linkedHashSet.contains(str2) && linkedHashSet.add(wrzndvw.f6rOkeW)) {
                    Ads_z = true;
                }
            }
        }
        return linkedHashSet;
    }

    public static String Je7HgT(String str) {
        str.getClass();
        String obj = FrFCZD.KGq6Kc274(str).toString();
        Pattern compile = Pattern.compile("\\s+");
        compile.getClass();
        obj.getClass();
        String replaceAll = compile.matcher(obj).replaceAll(" ");
        replaceAll.getClass();
        return FrFCZD.DVehOvVpO(60, replaceAll);
    }

    public static final Object K54fJgGL(URTwCe9Pt uRTwCe9Pt, HZG6iE9 hZG6iE9, Skjdi skjdi) {
        URTwCe9Pt context = skjdi.getContext();
        URTwCe9Pt rGxYDgGQl2 = !((Boolean) uRTwCe9Pt.AAWjF6fH(new EffectDef_XjXER(16), Boolean.FALSE)).booleanValue() ? context.rGxYDgGQl(uRTwCe9Pt) : EffectDef_kg2B870dM.ETXmI(context, uRTwCe9Pt, false);
        EffectDef_gFtJR2g0.DeqBrqJkz(rGxYDgGQl2);
        if (rGxYDgGQl2 == context) {
            KnM3GT knM3GT = new KnM3GT(skjdi, rGxYDgGQl2);
            return EffectDef_b7.YjE2wtb2(knM3GT, knM3GT, hZG6iE9);
        }
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.nccOKIk2y;
        if (efpUr(rGxYDgGQl2.O6GpiiET(mxOrvpb7), context.O6GpiiET(mxOrvpb7))) {
            BF4hSPBF bF4hSPBF = new BF4hSPBF(skjdi, rGxYDgGQl2);
            URTwCe9Pt uRTwCe9Pt2 = bF4hSPBF.yzolvGg;
            Object tGbU5au = EffectDef_dw.tGbU5au(uRTwCe9Pt2, null);
            try {
                return EffectDef_b7.YjE2wtb2(bF4hSPBF, bF4hSPBF, hZG6iE9);
            } finally {
                EffectDef_dw.nRQYckxJL(uRTwCe9Pt2, tGbU5au);
            }
        }
        u2sUxbx u2suxbx = new u2sUxbx(skjdi, rGxYDgGQl2);
        try {
            EffectDef_ahYTF0COw.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(EffectDef_ahYTF0COw.efpUr(u2suxbx, u2suxbx, hZG6iE9)), RHta768t.f6rOkeW);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = u2sUxbx.wZgCypW;
            do {
                int i = atomicIntegerFieldUpdater.get(u2suxbx);
                if (i != 0) {
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("Already suspended");
                        return null;
                    }
                    Object JYycKj = EffectDef_ts0.JYycKj(u2suxbx.DeqBrqJkz());
                    if (JYycKj instanceof XVygzJb0X) {
                        throw ((XVygzJb0X) JYycKj).f6rOkeW;
                    }
                    return JYycKj;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(u2suxbx, 0, 1));
            return cHVQD.ADIKda;
        } catch (Throwable th) {
            u2suxbx.resumeWith(new DataModel_QTFpCLH(th));
            throw th;
        }
    }

    public static final boolean K9OlLG(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static double[] LjzdkTaiR(double[] dArr) {
        return nRQYckxJL(j8bBm6Bc(dArr, Math.abs(dArr[0]) < 0.9d ? new double[]{1.0d, 0.0d, 0.0d} : new double[]{0.0d, 1.0d, 0.0d}));
    }

    public static final void LyrUgTu(final xIoW1C xiow1c, final NCJVZmqK nCJVZmqK, final long j, final float f, final String str, final List list, final long j2, final long j3, final LinkedHashMap linkedHashMap, final Graphics_NMJWMwF nMJWMwF, final umLoksz umloksz, final VflyhM vflyhM, final jAL4kp1Rj jal4kp1rj, final boolean Ads_z, final Set set, final boolean z2, final Map map, final Map map2, final ixiNe ixine, final Map map3, final List list2, final Set set2, final dLG4I dlg4i, final String str2, final RIs4oPKOG rIs4oPKOG, final List list3, final ixiNe ixine2, final ixiNe ixine3, final RBMrQ rBMrQ, final Set set3, final IPZeZUvD1 iPZeZUvD1, final boolean z3, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        FillElement fillElement;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i3 = xiow1c.f6rOkeW;
        final boolean Ads_z4 = (i2 & 2) != 0;
        int i4 = xiow1c.whjgU;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nCJVZmqK) | a9wpCYS.l844Z(i3) | a9wpCYS.l844Z(i4);
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (HFMOOd6dn2 || NypfFTf == ss1Var) {
            NypfFTf = new LdKEsM(nCJVZmqK, i3, i4);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        final LdKEsM ldKEsM = (LdKEsM) NypfFTf;
        FillElement fillElement2 = K1RHrz.ezDzCv6;
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(xiow1c) | a9wpCYS.UgSSdblux(j) | a9wpCYS.ul9uLJUM(f) | a9wpCYS.HFMOOd6dn(nCJVZmqK) | a9wpCYS.ADIKda(ldKEsM) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.ADIKda(list) | a9wpCYS.UgSSdblux(j2) | a9wpCYS.UgSSdblux(j3) | a9wpCYS.ADIKda(linkedHashMap) | a9wpCYS.ADIKda(nMJWMwF) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.HFMOOd6dn(vflyhM) | ((((i & Token.DOT) ^ 48) > 32 && a9wpCYS.pCMOplmOO(Ads_z4)) || (i & 48) == 32) | a9wpCYS.ADIKda(jal4kp1rj) | a9wpCYS.pCMOplmOO(Ads_z) | a9wpCYS.ADIKda(set) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.ADIKda(map) | a9wpCYS.ADIKda(map2) | a9wpCYS.HFMOOd6dn(ixine) | a9wpCYS.ADIKda(map3) | a9wpCYS.ADIKda(list2) | a9wpCYS.ADIKda(set2) | a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.HFMOOd6dn(str2) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.ADIKda(list3) | a9wpCYS.HFMOOd6dn(ixine2) | a9wpCYS.HFMOOd6dn(ixine3) | a9wpCYS.ADIKda(rBMrQ) | a9wpCYS.ADIKda(set3);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf2 == ss1Var) {
            fillElement = fillElement2;
            NypfFTf2 = new dLG4I() { // from class: zv7qKb1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0216  */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0258 A[Catch: all -> 0x01e1, TRY_ENTER, TryCatch #0 {all -> 0x01e1, blocks: (B:120:0x018e, B:14:0x022d, B:18:0x0258, B:19:0x025c, B:21:0x0262, B:23:0x0270, B:25:0x027c, B:33:0x02df, B:37:0x02ec, B:40:0x02fc, B:41:0x0300, B:43:0x0306, B:47:0x0318, B:49:0x031c, B:53:0x0331, B:55:0x0349, B:58:0x035f, B:62:0x0369, B:66:0x0376), top: B:119:0x018e }] */
                /* JADX WARN: Removed duplicated region for block: B:33:0x02df A[Catch: all -> 0x01e1, TryCatch #0 {all -> 0x01e1, blocks: (B:120:0x018e, B:14:0x022d, B:18:0x0258, B:19:0x025c, B:21:0x0262, B:23:0x0270, B:25:0x027c, B:33:0x02df, B:37:0x02ec, B:40:0x02fc, B:41:0x0300, B:43:0x0306, B:47:0x0318, B:49:0x031c, B:53:0x0331, B:55:0x0349, B:58:0x035f, B:62:0x0369, B:66:0x0376), top: B:119:0x018e }] */
                /* JADX WARN: Removed duplicated region for block: B:57:0x035d A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0374  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x03a9  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x023d  */
                /* JADX WARN: Type inference failed for: r13v1, types: [OeH2scV0n, gt9xXj4M1] */
                @Override // defpackage.dLG4I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj) {
                    long j4;
                    Graphics_NMJWMwF nMJWMwF2;
                    Object obj2;
                    UI_un0 un0Var;
                    long j5;
                    LinkedHashMap linkedHashMap2;
                    dLG4I dlg4i2;
                    Set set4;
                    Set set5;
                    GH189hEdB gH189hEdB;
                    long j6;
                    xIoW1C xiow1c2;
                    Set set6;
                    boolean z5;
                    jAL4kp1Rj jal4kp1rj2;
                    Map map4;
                    Map map5;
                    ixiNe ixine4;
                    List list4;
                    boolean z6;
                    Map map6;
                    long j7;
                    GH189hEdB gH189hEdB2;
                    boolean z7;
                    float f2;
                    ixiNe ixine5;
                    List list5;
                    Object obj3;
                    float f3;
                    long j8;
                    RIs4oPKOG rIs4oPKOG2;
                    jAL4kp1Rj jal4kp1rj3;
                    Map map7;
                    long j9 = j;
                    float f4 = f;
                    NCJVZmqK nCJVZmqK2 = nCJVZmqK;
                    LdKEsM ldKEsM2 = ldKEsM;
                    ixiNe ixine6 = ixine3;
                    IPZeZUvD1 iPZeZUvD12 = iPZeZUvD1;
                    Graphics_NMJWMwF nMJWMwF3 = nMJWMwF;
                    umLoksz umloksz2 = umloksz;
                    VflyhM vflyhM2 = vflyhM;
                    boolean z8 = Ads_z;
                    Set set7 = set;
                    dLG4I dlg4i3 = dlg4i;
                    Set set8 = set3;
                    GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                    gH189hEdB3.getClass();
                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32));
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L));
                    long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat / 2.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 / 2.0f) & 4294967295L);
                    xIoW1C xiow1c3 = xIoW1C.this;
                    float f5 = xiow1c3.f6rOkeW;
                    float f6 = xiow1c3.whjgU;
                    float min = Math.min(intBitsToFloat / f5, intBitsToFloat2 / f6);
                    UI_un0 krCyMP = gH189hEdB3.krCyMP();
                    long kYyJL6z2 = krCyMP.kYyJL6z();
                    krCyMP.rGxYDgGQl().HFMOOd6dn();
                    try {
                        UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
                        try {
                            Graphics_NMJWMwF nMJWMwF4 = nMJWMwF3;
                            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) + Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) + Float.intBitsToFloat((int) (j9 & 4294967295L)));
                            float UI_f7 = f4 * min;
                            ucrh6me.u7AVZt5(UI_f7, UI_f7, 0L);
                            Timeline_an1.efpUr(gH189hEdB3, nCJVZmqK2, ldKEsM2, UI_f7);
                            String str3 = str;
                            List list6 = list;
                            long j10 = j2;
                            List<wrznDVW> list7 = list6;
                            long j11 = j3;
                            float f8 = UI_f7;
                            LinkedHashMap linkedHashMap3 = linkedHashMap;
                            if (str3 != null) {
                                try {
                                    Iterator it = list7.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nMJWMwF2 = nMJWMwF4;
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = it.next();
                                        nMJWMwF2 = nMJWMwF4;
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str3)) {
                                            break;
                                        }
                                        nMJWMwF4 = nMJWMwF2;
                                    }
                                    wrznDVW wrzndvw = (wrznDVW) obj2;
                                    if (wrzndvw != null) {
                                        if (!wrzndvw.K9OlLG(j10, j11)) {
                                            wrzndvw = null;
                                        }
                                        if (wrzndvw != null) {
                                            m9fuUr m9fuur = (m9fuUr) linkedHashMap3.get(wrzndvw.f6rOkeW);
                                            if (m9fuur == null) {
                                                m9fuur = wrzndvw.l844Z;
                                            }
                                            k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
                                            float whjgU2 = f6rOkeW2.whjgU();
                                            float f6rOkeW3 = f6rOkeW2.f6rOkeW();
                                            try {
                                                m9fuur.getClass();
                                                wrznDVW wrzndvw2 = wrzndvw;
                                                Matrix matrix = new Matrix();
                                                j5 = j11;
                                                float Ads_f9 = m9fuur.f6rOkeW;
                                                float f10 = m9fuur.whjgU;
                                                float f11 = m9fuur.HFMOOd6dn * whjgU2;
                                                float f12 = m9fuur.pCMOplmOO * f6rOkeW3;
                                                linkedHashMap2 = linkedHashMap3;
                                                matrix.preTranslate(Ads_f9 + f11, f10 + f12);
                                                float f13 = m9fuur.l844Z;
                                                if (f13 != TimelineKeyframeEngine.ezDzCv6) {
                                                    matrix.preRotate(f13);
                                                }
                                                matrix.preScale(m9fuur.ezDzCv6, m9fuur.ul9uLJUM);
                                                matrix.preTranslate(-f11, -f12);
                                                float[] f6rOkeW4 = NpRM5k.f6rOkeW();
                                                EffectDef_ZbzY8.lfEweIeJ(matrix, f6rOkeW4);
                                                aj7olK rGxYDgGQl2 = gH189hEdB3.krCyMP().rGxYDgGQl();
                                                rGxYDgGQl2.HFMOOd6dn();
                                                rGxYDgGQl2.AAWjF6fH(f6rOkeW4);
                                                DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
                                                bf7HG layoutDirection = gH189hEdB3.getLayoutDirection();
                                                long l844Z2 = gH189hEdB3.l844Z();
                                                pUn1Sv9b pun1sv9b = iPZeZUvD12.ADIKda;
                                                RIs4oPKOG rIs4oPKOG3 = pun1sv9b.f6rOkeW;
                                                un0Var = krCyMP;
                                                try {
                                                    bf7HG bf7hg = pun1sv9b.whjgU;
                                                    aj7olK aj7olk = pun1sv9b.ezDzCv6;
                                                    long j12 = pun1sv9b.ul9uLJUM;
                                                    pun1sv9b.f6rOkeW = dCw78;
                                                    pun1sv9b.whjgU = layoutDirection;
                                                    pun1sv9b.ezDzCv6 = rGxYDgGQl2;
                                                    pun1sv9b.ul9uLJUM = l844Z2;
                                                    rGxYDgGQl2.HFMOOd6dn();
                                                    dlg4i2 = dlg4i3;
                                                    H7oSE h7oSE = H7oSE.ETXmI;
                                                    set4 = set8;
                                                    ?? gt9xxj4m1 = new gt9xXj4M1(27);
                                                    set5 = set7;
                                                    gH189hEdB = gH189hEdB3;
                                                    j6 = j10;
                                                    xiow1c2 = xiow1c3;
                                                    Timeline_t78RT.rj2oTU(iPZeZUvD12, wrzndvw2, nMJWMwF2, umloksz2, h7oSE, gt9xxj4m1, vflyhM2, j6, null, null, xiow1c3.ezDzCv6);
                                                    rGxYDgGQl2.VqSO4Lt();
                                                    pUn1Sv9b pun1sv9b2 = iPZeZUvD12.ADIKda;
                                                    pun1sv9b2.f6rOkeW = rIs4oPKOG3;
                                                    pun1sv9b2.whjgU = bf7hg;
                                                    pun1sv9b2.ezDzCv6 = aj7olk;
                                                    pun1sv9b2.ul9uLJUM = j12;
                                                    rGxYDgGQl2.VqSO4Lt();
                                                    set6 = gt9xxj4m1;
                                                    z5 = Ads_z4;
                                                    jAL4kp1Rj jal4kp1rj4 = jal4kp1rj;
                                                    Map map8 = map;
                                                    Map map9 = map3;
                                                    ixiNe ixine7 = ixine;
                                                    List filterSelectedNullLayers = PreviewSyncController.filterSelectedNullLayers(list2, set6);
                                                    boolean z9 = z2;
                                                    Map map10 = map2;
                                                    if (z5) {
                                                        jal4kp1rj2 = jal4kp1rj4;
                                                        map4 = map8;
                                                        map5 = map9;
                                                        ixine4 = ixine7;
                                                        list4 = filterSelectedNullLayers;
                                                        z6 = z9;
                                                        map6 = map10;
                                                        j7 = j6;
                                                        gH189hEdB2 = gH189hEdB;
                                                    } else {
                                                        z6 = z9;
                                                        j7 = j6;
                                                        gH189hEdB2 = gH189hEdB;
                                                        map5 = map9;
                                                        EffectDef_kpF3wsvz.pCMOplmOO(gH189hEdB2, list7, jal4kp1rj4, j7, j5, z8, set5, map8, map5, linkedHashMap2, xiow1c2, ixine7, filterSelectedNullLayers, z6, map10, f8, true);
                                                        map4 = map8;
                                                        ixine4 = ixine7;
                                                        list4 = filterSelectedNullLayers;
                                                        map6 = map10;
                                                        list7 = list7;
                                                        jal4kp1rj2 = jal4kp1rj4;
                                                    }
                                                    z7 = z3;
                                                    String str4 = str2;
                                                    Set set9 = set2;
                                                    RIs4oPKOG rIs4oPKOG4 = rIs4oPKOG;
                                                    if (z7) {
                                                        for (wrznDVW wrzndvw3 : list7) {
                                                            if (set9.contains(wrzndvw3.f6rOkeW) && ((Boolean) dlg4i2.invoke(wrzndvw3)).booleanValue()) {
                                                                rIs4oPKOG2 = rIs4oPKOG4;
                                                                float f14 = f8;
                                                                long j13 = j7;
                                                                Map map11 = map4;
                                                                Map map12 = map5;
                                                                List list8 = list4;
                                                                boolean z10 = z6;
                                                                long j14 = j5;
                                                                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                                                xIoW1C xiow1c4 = xiow1c2;
                                                                jAL4kp1Rj jal4kp1rj5 = jal4kp1rj2;
                                                                map7 = map6;
                                                                EffectDef_kpF3wsvz.HFMOOd6dn(gH189hEdB2, str4, rIs4oPKOG2, map11, map12, linkedHashMap4, xiow1c4, ixine4, list8, list7, z10, jal4kp1rj5, j13, j14, map7, wrzndvw3, f14, true);
                                                                jal4kp1rj3 = jal4kp1rj5;
                                                                linkedHashMap2 = linkedHashMap4;
                                                                map4 = map11;
                                                                map5 = map12;
                                                                f3 = f14;
                                                                j8 = j13;
                                                                xiow1c2 = xiow1c4;
                                                                list4 = list8;
                                                                j5 = j14;
                                                                z6 = z10;
                                                            } else {
                                                                f3 = f8;
                                                                j8 = j7;
                                                                rIs4oPKOG2 = rIs4oPKOG4;
                                                                jal4kp1rj3 = jal4kp1rj2;
                                                                map7 = map6;
                                                            }
                                                            long j15 = j8;
                                                            f8 = f3;
                                                            j7 = j15;
                                                            map6 = map7;
                                                            jal4kp1rj2 = jal4kp1rj3;
                                                            rIs4oPKOG4 = rIs4oPKOG2;
                                                        }
                                                    }
                                                    long j16 = j7;
                                                    float f15 = f8;
                                                    RIs4oPKOG rIs4oPKOG5 = rIs4oPKOG4;
                                                    jAL4kp1Rj jal4kp1rj6 = jal4kp1rj2;
                                                    Map map13 = map6;
                                                    if (z7) {
                                                        if ((OR1Qejm.f6rOkeW.HFMOOd6dn() > 0) && ((Boolean) OR1Qejm.whjgU.getValue()).booleanValue() && str4 != null) {
                                                            Iterator it2 = list7.iterator();
                                                            while (true) {
                                                                if (!it2.hasNext()) {
                                                                    obj3 = null;
                                                                    break;
                                                                }
                                                                obj3 = it2.next();
                                                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str4)) {
                                                                    break;
                                                                }
                                                            }
                                                            wrznDVW wrzndvw4 = (wrznDVW) obj3;
                                                            if (wrzndvw4 != null) {
                                                                wrznDVW wrzndvw5 = !EffectDef_kpF3wsvz.efpUr(jal4kp1rj6.get(wrzndvw4.f6rOkeW), Boolean.FALSE) ? wrzndvw4 : null;
                                                                if (wrzndvw5 != null) {
                                                                    W6rmK8c rj2oTU2 = EffectDef_kpF3wsvz.rj2oTU(map4, map5, linkedHashMap2, xiow1c2, ixine4, list4, list7, z6, jal4kp1rj6, j16, j5, map13, wrzndvw5, true);
                                                                    if (rj2oTU2 != null) {
                                                                        int i5 = Graphics_zo2DwT.whjgU;
                                                                        Graphics_zo2DwT.f6rOkeW(gH189hEdB2, rj2oTU2.whjgU, rIs4oPKOG5, f15, true);
                                                                        f2 = f15;
                                                                        if (z7 && str4 != null && set9.contains(str4) && (list5 = list3) != null) {
                                                                            Graphics_lc1.yzolvGg(gH189hEdB2, list5, f2, gH189hEdB2.f6rOkeW());
                                                                        }
                                                                        ixine5 = ixine2;
                                                                        if (ixine5 != null) {
                                                                            float JYycKj = gH189hEdB2.JYycKj(1.5f) / f2;
                                                                            GH189hEdB gH189hEdB4 = gH189hEdB2;
                                                                            j4 = kYyJL6z2;
                                                                            try {
                                                                                EffectDef_s4.vnhhF08tq(gH189hEdB4, ixine6, ixine5, f5, f6, XcKdE5p6S.lfEweIeJ, JYycKj);
                                                                                RBMrQ rBMrQ2 = rBMrQ;
                                                                                if (rBMrQ2 != null) {
                                                                                    Timeline_an1.nccOKIk2y(gH189hEdB4, rBMrQ2, ixine5, f5, f6, set4, XcKdE5p6S.LjzdkTaiR, JYycKj);
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                krCyMP = un0Var;
                                                                                v9PYFr2V.kYyJL6z(krCyMP, j4);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            j4 = kYyJL6z2;
                                                                        }
                                                                        v9PYFr2V.kYyJL6z(un0Var, j4);
                                                                        return RHta768t.f6rOkeW;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    f2 = f15;
                                                    if (z7) {
                                                        Graphics_lc1.yzolvGg(gH189hEdB2, list5, f2, gH189hEdB2.f6rOkeW());
                                                    }
                                                    ixine5 = ixine2;
                                                    if (ixine5 != null) {
                                                    }
                                                    v9PYFr2V.kYyJL6z(un0Var, j4);
                                                    return RHta768t.f6rOkeW;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j4 = kYyJL6z2;
                                                    krCyMP = un0Var;
                                                    v9PYFr2V.kYyJL6z(krCyMP, j4);
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                un0Var = krCyMP;
                                                j4 = kYyJL6z2;
                                                krCyMP = un0Var;
                                                v9PYFr2V.kYyJL6z(krCyMP, j4);
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    j4 = kYyJL6z2;
                                    v9PYFr2V.kYyJL6z(krCyMP, j4);
                                    throw th;
                                }
                            }
                            xiow1c2 = xiow1c3;
                            un0Var = krCyMP;
                            j5 = j11;
                            linkedHashMap2 = linkedHashMap3;
                            dlg4i2 = dlg4i3;
                            set4 = set8;
                            gH189hEdB = gH189hEdB3;
                            set5 = set7;
                            j6 = j10;
                            set6 = set8;
                            z5 = Ads_z4;
                            jAL4kp1Rj jal4kp1rj42 = jal4kp1rj;
                            Map map82 = map;
                            Map map92 = map3;
                            ixiNe ixine72 = ixine;
                            List filterSelectedNullLayers2 = PreviewSyncController.filterSelectedNullLayers(list2, set6);
                            boolean z92 = z2;
                            Map map102 = map2;
                            if (z5) {
                            }
                            z7 = z3;
                            String str42 = str2;
                            Set set92 = set2;
                            RIs4oPKOG rIs4oPKOG42 = rIs4oPKOG;
                            if (z7) {
                            }
                            long j162 = j7;
                            float f152 = f8;
                            RIs4oPKOG rIs4oPKOG52 = rIs4oPKOG42;
                            jAL4kp1Rj jal4kp1rj62 = jal4kp1rj2;
                            Map map132 = map6;
                            if (z7) {
                            }
                            f2 = f152;
                            if (z7) {
                            }
                            ixine5 = ixine2;
                            if (ixine5 != null) {
                            }
                            v9PYFr2V.kYyJL6z(un0Var, j4);
                            return RHta768t.f6rOkeW;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        j4 = kYyJL6z2;
                    }
                }
            };
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.IlzY9q(NypfFTf2);
        } else {
            a9wpCYS2 = a9wpCYS;
            fillElement = fillElement2;
        }
        EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf2, a9wpCYS2, 6);
    }

    public static final Object M2b6zB(URTwCe9Pt uRTwCe9Pt, HZG6iE9 hZG6iE9) {
        w72Vm w72vm;
        URTwCe9Pt ETXmI2;
        Thread currentThread = Thread.currentThread();
        uv2HvE uv2hve = DepthMeshTextureRenderer.nccOKIk2y;
        FNuV1kd fNuV1kd = (FNuV1kd) uRTwCe9Pt.O6GpiiET(uv2hve);
        eNIMli enimli = eNIMli.ADIKda;
        if (fNuV1kd == null) {
            w72vm = ffyVhVy.f6rOkeW();
            ETXmI2 = EffectDef_kg2B870dM.ETXmI(enimli, uRTwCe9Pt.rGxYDgGQl(w72vm), true);
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            if (ETXmI2 != nYQxJsd && ETXmI2.O6GpiiET(uv2hve) == null) {
                ETXmI2 = ETXmI2.rGxYDgGQl(nYQxJsd);
            }
        } else {
            w72vm = (w72Vm) ffyVhVy.f6rOkeW.get();
            ETXmI2 = EffectDef_kg2B870dM.ETXmI(enimli, uRTwCe9Pt, true);
            NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
            if (ETXmI2 != nYQxJsd2 && ETXmI2.O6GpiiET(uv2hve) == null) {
                ETXmI2 = ETXmI2.rGxYDgGQl(nYQxJsd2);
            }
        }
        F7DaH f7DaH = new F7DaH(ETXmI2, currentThread, w72vm);
        f7DaH.nATouEU(Pi26iq7t.ADIKda, f7DaH, hZG6iE9);
        w72Vm w72vm2 = f7DaH.wZgCypW;
        if (w72vm2 != null) {
            int i = w72Vm.LyrUgTu;
            w72vm2.wDcZsq(false);
        }
        while (!Thread.interrupted()) {
            try {
                long JDp16 = w72vm2 != null ? w72vm2.JDp16() : Long.MAX_VALUE;
                if (!(f7DaH.DeqBrqJkz() instanceof Xty5I)) {
                    if (w72vm2 != null) {
                        int i2 = w72Vm.LyrUgTu;
                        w72vm2.wG8XtF(false);
                    }
                    Object JYycKj = EffectDef_ts0.JYycKj(f7DaH.DeqBrqJkz());
                    XVygzJb0X xVygzJb0X = JYycKj instanceof XVygzJb0X ? (XVygzJb0X) JYycKj : null;
                    if (xVygzJb0X == null) {
                        return JYycKj;
                    }
                    throw xVygzJb0X.f6rOkeW;
                }
                LockSupport.parkNanos(f7DaH, JDp16);
            } catch (Throwable th) {
                if (w72vm2 != null) {
                    int i3 = w72Vm.LyrUgTu;
                    w72vm2.wG8XtF(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        f7DaH.nccOKIk2y(interruptedException);
        throw interruptedException;
    }

    public static ArrayList NypfFTf(String str, List list) {
        list.getClass();
        str.getClass();
        LinkedHashSet JYycKj = JYycKj(str, list);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (efpUr(wrzndvw.f6rOkeW, str)) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
                if (wqvhZ9 != null) {
                    bR5hKZl9 = WqvhZ9.f6rOkeW(wqvhZ9, null, null, null, false, null, 23);
                }
                wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, bR5hKZl9, null, null, 0L, 0L, null, null, false, false, false, iSrlW8ZYG.ADIKda, null, null, null, null, false, null, 1259511);
            } else if (!JYycKj.contains(wrzndvw.f6rOkeW) && wrzndvw.rGxYDgGQl) {
                wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 1572863);
            }
            arrayList.add(wrzndvw);
        }
        return arrayList;
    }

    public static double Nz1TwXGk(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[4];
        double d3 = dArr[8];
        double d4 = dArr[5];
        double d5 = dArr[7];
        double f6rOkeW2 = lwH0w.f6rOkeW(d4, d5, d2 * d3, d);
        double d6 = dArr[1];
        double d7 = dArr[3];
        double d8 = dArr[6];
        return (((d7 * d5) - (d2 * d8)) * dArr[2]) + (f6rOkeW2 - (((d3 * d7) - (d4 * d8)) * d6));
    }

    public static final void O6GpiiET(xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(2106473059);
        int i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            YXHoPRu yXHoPRu = (YXHoPRu) EffectDef_lpDEzQ097.wZgCypW(VideoFileProbe.UgSSdblux, a9wpCYS).getValue();
            if (yXHoPRu == null) {
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new zYjMSV(xxxbs8, i, i3);
                    return;
                }
                return;
            }
            PoseTrack_SOH0xex.whjgU(((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).BbCaqb(yXHoPRu.f6rOkeW, yXHoPRu.whjgU), MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.O6GpiiET(xxxbs8, TimelineKeyframeEngine.ezDzCv6, 240.0f, 1), FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.75f), kw71SC.whjgU(6.0f)), 8.0f, 3.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 2, 0, null, null, a9wpCYS, 24960, 24576, 245736);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS.v1apS();
        if (v1apS3 != null) {
            v1apS3.ul9uLJUM = new zYjMSV(xxxbs8, i, 1);
        }
    }

    public static iBO9FsVB OR3ZV9Ue(BNCXrIt bNCXrIt, GJCoMO1Io gJCoMO1Io, List list, long j, long j2, int i) {
        long j3;
        int i2;
        String str;
        float f;
        float f2;
        char c;
        char c2;
        char c3;
        bNCXrIt.getClass();
        float f3 = bNCXrIt.HFMOOd6dn;
        String str2 = bNCXrIt.f6rOkeW;
        float f4 = gJCoMO1Io.whjgU;
        float f5 = gJCoMO1Io.ezDzCv6;
        ArrayList arrayList = gJCoMO1Io.f6rOkeW;
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((Timeline_xsf5Ve8AE) obj).ul9uLJUM) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        pv pvVar = ccO9W.f6rOkeW;
        bVWC7MU pCMOplmOO2 = ccO9W.pCMOplmOO(str2);
        String str3 = bNCXrIt.f6rOkeW;
        ArrayList HFMOOd6dn2 = ccO9W.HFMOOd6dn(arrayList2);
        String str4 = bNCXrIt.l844Z;
        if (efpUr(str4, "center")) {
            i2 = i;
            str = str2;
            f2 = 0.5f;
            f = 1.0f;
            j3 = j;
        } else if (efpUr(str4, "right")) {
            j3 = j;
            i2 = i;
            str = str2;
            f = 1.0f;
            f2 = 1.0f;
        } else {
            j3 = j;
            i2 = i;
            str = str2;
            f = 1.0f;
            f2 = 0.0f;
        }
        CxyMMlU[] UgSSdblux2 = ccO9W.UgSSdblux(str3, arrayList2, pCMOplmOO2, HFMOOd6dn2, j3, j2, f2, i2);
        dsyn3n ul9uLJUM2 = ccO9W.ul9uLJUM(arrayList2);
        boolean yzolvGg2 = ccO9W.yzolvGg(arrayList2);
        DataModel_yluye f6rOkeW2 = ccO9W.f6rOkeW(arrayList2, j2 + j);
        float f6 = bNCXrIt.UgSSdblux / 200.0f;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            gJkQW gjkqw = (gJkQW) obj2;
            ct5DDcp ct5ddcp = gjkqw.f6rOkeW;
            float UI_f7 = gjkqw.ezDzCv6;
            float f8 = gjkqw.whjgU;
            float[] fArr = ct5ddcp.ul9uLJUM;
            float Ads_f9 = f6;
            float f10 = f4;
            float f11 = f5;
            arrayList3.add(new x2H0KUDb1(new H2ruV(((f8 + fArr[0]) - f4) * Ads_f9, ((UI_f7 + fArr[1]) - f5) * Ads_f9, (-f3) / 2.0f), new H2ruV(((f8 + fArr[2]) - f10) * Ads_f9, ((UI_f7 + fArr[3]) - f11) * Ads_f9, f3 / 2.0f)));
            f6 = Ads_f9;
            UgSSdblux2 = UgSSdblux2;
            f5 = f11;
            f4 = f10;
        }
        float f12 = f6;
        float f13 = f5;
        CxyMMlU[] cxyMMlUArr = UgSSdblux2;
        int i4 = 3;
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList.get(i5);
            i5++;
            gJkQW gjkqw2 = (gJkQW) obj3;
            int length = str.length();
            int i6 = gjkqw2.ul9uLJUM;
            if (i6 >= 0 && i6 < length) {
                int i7 = i6 + 1;
                int length2 = str.length();
                int Ads_i8 = gjkqw2.l844Z;
                if (i7 <= Ads_i8 && Ads_i8 <= length2) {
                    pv pvVar2 = ccO9W.f6rOkeW;
                    arrayList4.add(Integer.valueOf(ccO9W.QVd7WzeM(pCMOplmOO2, ul9uLJUM2, gjkqw2.ul9uLJUM)));
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = udFZ2CUi.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            Object next = vga4y9fVar.next();
            Integer valueOf = Integer.valueOf(((Number) arrayList4.get(((Number) next).intValue())).intValue());
            Object obj4 = linkedHashMap.get(valueOf);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(valueOf, obj4);
            }
            ((List) obj4).add(next);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list2 = (List) entry.getValue();
            Iterator it2 = list2.iterator();
            if (!it2.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            float f14 = ((x2H0KUDb1) arrayList3.get(((Number) it2.next()).intValue())).f6rOkeW.f6rOkeW;
            while (it2.hasNext()) {
                f14 = Math.min(f14, ((x2H0KUDb1) arrayList3.get(((Number) it2.next()).intValue())).f6rOkeW.f6rOkeW);
            }
            Iterator it3 = list2.iterator();
            if (!it3.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            float f15 = ((x2H0KUDb1) arrayList3.get(((Number) it3.next()).intValue())).whjgU.f6rOkeW;
            while (it3.hasNext()) {
                f15 = Math.max(f15, ((x2H0KUDb1) arrayList3.get(((Number) it3.next()).intValue())).whjgU.f6rOkeW);
            }
            Iterator it4 = list2.iterator();
            if (!it4.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            float f16 = ((x2H0KUDb1) arrayList3.get(((Number) it4.next()).intValue())).f6rOkeW.whjgU;
            while (it4.hasNext()) {
                f16 = Math.min(f16, ((x2H0KUDb1) arrayList3.get(((Number) it4.next()).intValue())).f6rOkeW.whjgU);
            }
            Iterator it5 = list2.iterator();
            if (!it5.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            float f17 = ((x2H0KUDb1) arrayList3.get(((Number) it5.next()).intValue())).whjgU.whjgU;
            while (it5.hasNext()) {
                f17 = Math.max(f17, ((x2H0KUDb1) arrayList3.get(((Number) it5.next()).intValue())).whjgU.whjgU);
            }
            float f18 = (((gJkQW) arrayList.get(((Number) BVWVeKmIb.K54fJgGL(list2)).intValue())).ezDzCv6 - f13) * f12;
            float whjgU2 = v9PYFr2V.whjgU(f15, f14, ((Number) f6rOkeW2.ADIKda).floatValue(), (f14 + f15) / 2.0f);
            if (!yzolvGg2) {
                f18 = (f16 + f17) / 2.0f;
            }
            linkedHashMap2.put(key, new H2ruV(whjgU2, v9PYFr2V.whjgU(f17, f16, ((Number) f6rOkeW2.AAWjF6fH).floatValue(), f18), TimelineKeyframeEngine.ezDzCv6));
        }
        char c4 = '\Ads_b';
        ArrayList arrayList5 = new ArrayList(arrayList3.size() * 8);
        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size3 = arrayList3.size();
        int UI_i9 = 0;
        int i10 = 0;
        while (i10 < size3) {
            Object obj5 = arrayList3.get(i10);
            int i11 = i10 + 1;
            int i12 = UI_i9 + 1;
            if (UI_i9 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            x2H0KUDb1 x2h0kudb1 = (x2H0KUDb1) obj5;
            CxyMMlU cxyMMlU = cxyMMlUArr[((gJkQW) arrayList.get(UI_i9)).ul9uLJUM];
            H2ruV h2ruV = (H2ruV) P70L5.EdgpIq(arrayList4.get(UI_i9), linkedHashMap2);
            cxyMMlU.getClass();
            h2ruV.getClass();
            double d = (cxyMMlU.UgSSdblux * 3.141592653589793d) / 180.0d;
            char c5 = c4;
            int i13 = size3;
            double d2 = (cxyMMlU.HFMOOd6dn * 3.141592653589793d) / 180.0d;
            ArrayList arrayList7 = arrayList4;
            ArrayList arrayList8 = arrayList;
            double d3 = (cxyMMlU.l844Z * 3.141592653589793d) / 180.0d;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float cos2 = (float) Math.cos(d2);
            float sin2 = (float) Math.sin(d2);
            float cos3 = (float) Math.cos(d3);
            float sin3 = (float) Math.sin(d3);
            float f19 = cxyMMlU.ul9uLJUM / 100.0f;
            float f20 = cxyMMlU.pCMOplmOO / 100.0f;
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            float sqrt = (float) Math.sqrt(f19 * f20);
            float[] fArr2 = new float[16];
            float f21 = cos3 * cos2;
            fArr2[0] = f21 * f19;
            float f22 = sin3 * cos2;
            fArr2[1] = f22 * f19;
            float f23 = -sin2;
            fArr2[2] = f23 * f19;
            fArr2[i4] = 0.0f;
            float f24 = cos3 * sin2;
            float f25 = (f24 * sin) - (sin3 * cos);
            fArr2[4] = f25 * f20;
            float f26 = sin2 * sin3;
            float f27 = (cos3 * cos) + (f26 * sin);
            fArr2[5] = f27 * f20;
            float f28 = cos2 * sin;
            fArr2[6] = f28 * f20;
            fArr2[7] = 0.0f;
            fArr2[c5] = v9PYFr2V.efpUr(sin3, sin, f24 * cos, sqrt);
            fArr2[9] = x81uH1X.whjgU(cos3, sin, f26 * cos, sqrt);
            fArr2[10] = cos2 * cos * sqrt;
            fArr2[11] = 0.0f;
            fArr2[12] = 0.0f;
            fArr2[13] = 0.0f;
            fArr2[14] = 0.0f;
            fArr2[15] = f;
            float f29 = cxyMMlU.QVd7WzeM;
            if (Math.abs(f29) > 1.0E-4f) {
                double d4 = (cxyMMlU.ETXmI * 3.141592653589793d) / 180.0d;
                c = '\f';
                c2 = '\r';
                float cos4 = (float) Math.cos(d4);
                float sin4 = (float) Math.sin(d4);
                float tan = (float) Math.tan((f29 * 3.141592653589793d) / 180.0d);
                float f30 = f;
                float wG8XtF2 = v9PYFr2V.wG8XtF(tan, cos4, sin4, f30);
                c3 = 14;
                float f31 = (-tan) * cos4 * cos4;
                float f32 = tan * sin4;
                float f33 = sin4 * f32;
                float f34 = f30 - (f32 * cos4);
                int i14 = i4;
                float[] fArr3 = new float[i14];
                fArr3[0] = f21;
                fArr3[1] = f22;
                fArr3[2] = f23;
                float[] fArr4 = new float[i14];
                fArr4[0] = f25;
                fArr4[1] = f27;
                fArr4[2] = f28;
                int i15 = 0;
                while (i15 < i14) {
                    float f35 = fArr3[i15];
                    float f36 = fArr4[i15];
                    int i16 = i15;
                    fArr2[i16] = v9PYFr2V.efpUr(f36, f33, f35 * wG8XtF2, f19);
                    fArr2[i16 + 4] = v9PYFr2V.efpUr(f36, f34, f35 * f31, f20);
                    i15 = i16 + 1;
                    f33 = f33;
                    i14 = 3;
                }
            } else {
                c = '\f';
                c2 = '\r';
                c3 = 14;
            }
            float f37 = h2ruV.f6rOkeW;
            float f38 = cxyMMlU.ADIKda + f37;
            float f39 = h2ruV.whjgU;
            float f40 = cxyMMlU.AAWjF6fH + f39;
            fArr2[c] = ((f37 + cxyMMlU.whjgU) - (fArr2[0] * f38)) - (fArr2[4] * f40);
            fArr2[c2] = ((f39 + cxyMMlU.ezDzCv6) - (fArr2[1] * f38)) - (fArr2[5] * f40);
            fArr2[c3] = ((-cxyMMlU.yzolvGg) - (fArr2[2] * f38)) - (fArr2[6] * f40);
            ArrayList f6rOkeW3 = x2h0kudb1.f6rOkeW();
            ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(f6rOkeW3, 10));
            int size4 = f6rOkeW3.size();
            int i17 = 0;
            while (i17 < size4) {
                Object obj6 = f6rOkeW3.get(i17);
                i17++;
                arrayList9.add(ICM9sxe(fArr2, (H2ruV) obj6));
            }
            kD6XDyk.rinpGNjq6(arrayList9, arrayList5);
            arrayList6.add(new FdpW8(fArr2, cxyMMlU.f6rOkeW / 100.0f, ICM9sxe(fArr2, x2h0kudb1.whjgU()), cxyMMlU.LyrUgTu, cxyMMlU.wZgCypW));
            c4 = c5;
            size3 = i13;
            arrayList4 = arrayList7;
            UI_i9 = i12;
            arrayList = arrayList8;
            linkedHashMap2 = linkedHashMap3;
            i10 = i11;
            f = 1.0f;
            i4 = 3;
        }
        Iterator it6 = arrayList5.iterator();
        if (!it6.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f41 = ((H2ruV) it6.next()).f6rOkeW;
        while (it6.hasNext()) {
            f41 = Math.min(f41, ((H2ruV) it6.next()).f6rOkeW);
        }
        Iterator it7 = arrayList5.iterator();
        if (!it7.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f42 = ((H2ruV) it7.next()).whjgU;
        while (it7.hasNext()) {
            f42 = Math.min(f42, ((H2ruV) it7.next()).whjgU);
        }
        Iterator it8 = arrayList5.iterator();
        if (!it8.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f43 = ((H2ruV) it8.next()).ezDzCv6;
        while (it8.hasNext()) {
            f43 = Math.min(f43, ((H2ruV) it8.next()).ezDzCv6);
        }
        H2ruV h2ruV2 = new H2ruV(f41, f42, f43);
        Iterator it9 = arrayList5.iterator();
        if (!it9.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f44 = ((H2ruV) it9.next()).f6rOkeW;
        while (it9.hasNext()) {
            f44 = Math.max(f44, ((H2ruV) it9.next()).f6rOkeW);
        }
        Iterator it10 = arrayList5.iterator();
        if (!it10.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f45 = ((H2ruV) it10.next()).whjgU;
        while (it10.hasNext()) {
            f45 = Math.max(f45, ((H2ruV) it10.next()).whjgU);
        }
        Iterator it11 = arrayList5.iterator();
        if (!it11.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f46 = ((H2ruV) it11.next()).ezDzCv6;
        while (it11.hasNext()) {
            f46 = Math.max(f46, ((H2ruV) it11.next()).ezDzCv6);
        }
        return new iBO9FsVB(arrayList6, new x2H0KUDb1(h2ruV2, new H2ruV(f44, f45, f46)));
    }

    public static final float[] QVd7WzeM(final long j, final long j2, final xIoW1C xiow1c, final ixiNe ixine, final String str, final List list, final Map map, final Map map2, final Map map3, final Map map4, final Set set, final boolean Ads_z, boolean z2) {
        if (set.contains(str)) {
            return null;
        }
        final boolean z3 = z2 || ADIKda(str, map, Ads_z);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                arrayList.add(obj);
            }
        }
        return EffectDef_q6Jrxn.wG8XtF(new lfRFENUDn(arrayList), new Graphics_Js4ARJAK(map2, j, j2, map3, 2), new dLG4I() { // from class: hmvL7Wmb
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj2) {
                float[] fArr;
                float f;
                wrznDVW wrzndvw = (wrznDVW) obj2;
                wrzndvw.getClass();
                m9fuUr m9fuur = wrzndvw.l844Z;
                String str2 = wrzndvw.f6rOkeW;
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                boolean Ads_z4 = bR5hKZl9 instanceof WqvhZ9;
                boolean z5 = z3;
                Map map5 = map4;
                xIoW1C xiow1c2 = xiow1c;
                List list2 = list;
                ixiNe ixine2 = ixine;
                if (Ads_z4) {
                    return EffectDef_kpF3wsvz.QVd7WzeM(j, j2, xiow1c2, ixine2, str2, list2, map, map2, map3, map5, MediaCodec_L8WylxF6.QVd7WzeM(set, str), Ads_z, z5);
                }
                if (bR5hKZl9 instanceof uPkbNEF) {
                    PoseTrack_gUo9vfan guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                    m9fuUr m9fuur2 = (m9fuUr) map5.get(str2);
                    if (m9fuur2 != null) {
                        m9fuur = m9fuur2;
                    }
                    if (z5) {
                        return EffectDef_AzTh91e.O6GpiiET(guo9vfan, m9fuur);
                    }
                    return EffectDef_AzTh91e.ETXmI(guo9vfan, m9fuur, xiow1c2.f6rOkeW, xiow1c2.whjgU, pE6DD.ezDzCv6(wrzndvw, list2) ? ixine2 : ixiNe.ADIKda);
                }
                k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
                if (f6rOkeW2.whjgU() <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) {
                    return null;
                }
                m9fuUr m9fuur3 = (m9fuUr) map5.get(str2);
                if (m9fuur3 != null) {
                    m9fuur = m9fuur3;
                }
                if (z5) {
                    fArr = Timeline_vOY1MgJ.rGxYDgGQl(wrzndvw, m9fuur, f6rOkeW2.whjgU(), f6rOkeW2.f6rOkeW());
                } else if (pE6DD.ezDzCv6(wrzndvw, list2)) {
                    List u7AVZt52 = Graphics_yhKfRoIU.u7AVZt5(wrzndvw, m9fuur, xiow1c2.f6rOkeW, xiow1c2.whjgU, ixine2, list2, null);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = u7AVZt52.iterator();
                    while (it.hasNext()) {
                        long j3 = ((GXIrryl0) it.next()).f6rOkeW;
                        kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Float.valueOf(Float.intBitsToFloat((int) (j3 >> 32))), Float.valueOf(Float.intBitsToFloat((int) (j3 & 4294967295L)))), arrayList2);
                    }
                    fArr = BVWVeKmIb.yAWRFT8N(arrayList2);
                } else {
                    m9fuUr m9fuur4 = m9fuur;
                    float[] fArr2 = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW2.whjgU(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW2.f6rOkeW(), f6rOkeW2.whjgU(), f6rOkeW2.f6rOkeW()};
                    float whjgU2 = f6rOkeW2.whjgU();
                    float f6rOkeW3 = f6rOkeW2.f6rOkeW();
                    m9fuur4.getClass();
                    Matrix matrix = new Matrix();
                    float f2 = m9fuur4.f6rOkeW;
                    float f3 = m9fuur4.whjgU;
                    float f4 = m9fuur4.HFMOOd6dn * whjgU2;
                    float f5 = m9fuur4.pCMOplmOO * f6rOkeW3;
                    matrix.preTranslate(f2 + f4, f3 + f5);
                    float f6 = m9fuur4.l844Z;
                    if (f6 != TimelineKeyframeEngine.ezDzCv6) {
                        matrix.preRotate(f6);
                    }
                    matrix.preScale(m9fuur4.ezDzCv6, m9fuur4.ul9uLJUM);
                    matrix.preTranslate(-f4, -f5);
                    matrix.mapPoints(fArr2);
                    fArr = fArr2;
                }
                int efpUr2 = EffectDef_P7QN3tBz.efpUr(0, fArr.length - 1, 2);
                float UI_f7 = -3.4028235E38f;
                float f8 = Float.MAX_VALUE;
                float Ads_f9 = Float.MAX_VALUE;
                if (efpUr2 >= 0) {
                    int i = 0;
                    f = -3.4028235E38f;
                    while (true) {
                        float f10 = fArr[i];
                        if (f10 < f8) {
                            f8 = f10;
                        }
                        if (f10 > UI_f7) {
                            UI_f7 = f10;
                        }
                        float f11 = fArr[i + 1];
                        if (f11 < Ads_f9) {
                            Ads_f9 = f11;
                        }
                        if (f11 > f) {
                            f = f11;
                        }
                        if (i == efpUr2) {
                            break;
                        }
                        i += 2;
                    }
                } else {
                    f = -3.4028235E38f;
                }
                return new float[]{f8, Ads_f9, UI_f7, f};
            }
        });
    }

    public static void QsFrG(int i, int[] iArr, int[] iArr2, boolean Ads_z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2.0f;
        if (!Ads_z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i7;
        }
    }

    public static GLRender_lv1 RJNeFuOXC(double[] dArr) {
        double[] LjzdkTaiR2;
        double[] j8bBm6Bc;
        dArr.getClass();
        double[] dArr2 = dArr;
        WorkMgr_w0 krCyMP = krCyMP(ABtCvv(tbvUv(dArr), dArr2), 3);
        double[] dArr3 = new double[9];
        double[] dArr4 = new double[3];
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            int i2 = 2 - i;
            double d = ((double[]) krCyMP.QVd7WzeM)[i2];
            dArr4[i] = Math.sqrt(d >= 0.0d ? d : 0.0d);
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = i3 * 3;
                dArr3[i4 + i] = ((double[]) krCyMP.ETXmI)[i4 + i2];
            }
            i++;
        }
        double[] dArr5 = new double[9];
        double[][] dArr6 = new double[3][];
        int i5 = 0;
        while (i5 < 3) {
            double[] dArr7 = {dArr3[i5], dArr3[i5 + 3], dArr3[i5 + 6]};
            dArr6[i5] = VIhQS3(dArr2, dArr7[0], dArr7[1], dArr7[2]);
            i5++;
            dArr2 = dArr;
        }
        double d2 = dArr4[0];
        double d3 = (d2 >= 1.0E-300d ? d2 : 1.0E-300d) * 1.0E-12d;
        double[] nRQYckxJL = d2 > d3 ? nRQYckxJL(dArr6[0]) : new double[]{1.0d, 0.0d, 0.0d};
        if (dArr4[1] > d3) {
            double[] dArr8 = dArr6[1];
            double BeCsUfuE = BeCsUfuE(dArr8, nRQYckxJL);
            LjzdkTaiR2 = nRQYckxJL(new double[]{dArr8[0] - (nRQYckxJL[0] * BeCsUfuE), dArr8[1] - (nRQYckxJL[1] * BeCsUfuE), dArr8[2] - (BeCsUfuE * nRQYckxJL[2])});
        } else {
            LjzdkTaiR2 = LjzdkTaiR(nRQYckxJL);
        }
        if (dArr4[2] > d3) {
            double[] dArr9 = dArr6[2];
            double BeCsUfuE2 = BeCsUfuE(dArr9, nRQYckxJL);
            double BeCsUfuE3 = BeCsUfuE(dArr9, LjzdkTaiR2);
            double[] dArr10 = {(dArr9[0] - (nRQYckxJL[0] * BeCsUfuE2)) - (LjzdkTaiR2[0] * BeCsUfuE3), (dArr9[1] - (nRQYckxJL[1] * BeCsUfuE2)) - (LjzdkTaiR2[1] * BeCsUfuE3), (dArr9[2] - (BeCsUfuE2 * nRQYckxJL[2])) - (BeCsUfuE3 * LjzdkTaiR2[2])};
            j8bBm6Bc = Math.sqrt(BeCsUfuE(dArr10, dArr10)) > 1.0E-9d ? nRQYckxJL(dArr10) : j8bBm6Bc(nRQYckxJL, LjzdkTaiR2);
        } else {
            j8bBm6Bc = j8bBm6Bc(nRQYckxJL, LjzdkTaiR2);
        }
        for (int i6 = 0; i6 < 3; i6++) {
            int i7 = i6 * 3;
            dArr5[i7] = nRQYckxJL[i6];
            dArr5[i7 + 1] = LjzdkTaiR2[i6];
            dArr5[i7 + 2] = j8bBm6Bc[i6];
        }
        return new GLRender_lv1(14, dArr5, dArr4, dArr3);
    }

    public static final Map UgSSdblux(List list, Map map, Map map2, Map map3, Map map4) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((wrznDVW) it.next()).f6rOkeW;
            String str2 = (String) map.get(str);
            Float f = (Float) map3.get(str);
            Float f2 = (Float) map4.get(str);
            String str3 = (String) map2.get(str);
            if (str2 == null) {
                str2 = "Normal";
            }
            DSuqhX dSuqhX = new DSuqhX(EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(f2 != null ? f2.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_lr.wDcZsq(str2), T8sVV.f6rOkeW(str3));
            DataModel_yluye yluyeVar = dSuqhX.ul9uLJUM() ? null : new DataModel_yluye(str, dSuqhX);
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public static Lo1wW3vo UhKhm3qDn() {
        Runtime runtime = Runtime.getRuntime();
        return new Lo1wW3vo(ODAl9zR2E.rj2oTU, new VF0DVqz("process heap bytes", Long.valueOf(runtime.totalMemory() - runtime.freeMemory()), Long.valueOf(runtime.maxMemory())));
    }

    public static double[] VIhQS3(double[] dArr, double d, double d2, double d3) {
        dArr.getClass();
        return new double[]{(dArr[2] * d3) + (dArr[1] * d2) + (dArr[0] * d), (dArr[5] * d3) + (dArr[4] * d2) + (dArr[3] * d), (dArr[8] * d3) + (dArr[7] * d2) + (dArr[6] * d)};
    }

    public static final GXIrryl0 VqSO4Lt(long j, long j2, xIoW1C xiow1c, ixiNe ixine, jAL4kp1Rj jal4kp1rj, String str, LinkedHashMap linkedHashMap, List list, List list2, Map map, Map map2, Map map3, boolean Ads_z) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw != null) {
            String str2 = wrzndvw.f6rOkeW;
            wrznDVW wrzndvw2 = (wrznDVW) map.get(str2);
            wrznDVW wrzndvw3 = wrzndvw2 == null ? wrzndvw : wrzndvw2;
            m9fuUr m9fuur = (m9fuUr) map2.get(str2);
            if (m9fuur == null && (m9fuur = (m9fuUr) linkedHashMap.get(str2)) == null) {
                m9fuur = wrzndvw.l844Z;
            }
            m9fuUr m9fuur2 = m9fuur;
            k2Ltq f6rOkeW2 = wrzndvw3.f6rOkeW();
            long j3 = ((GXIrryl0) Graphics_yhKfRoIU.oi1me3gJ(wrzndvw3, m9fuur2, xiow1c.f6rOkeW, xiow1c.whjgU, ixine, list2, AAWjF6fH(j, j2, xiow1c, ixine, wrzndvw, list, map, map2, jal4kp1rj, map3, linkedHashMap, Ads_z)).invoke(Float.valueOf(f6rOkeW2.whjgU() * m9fuur2.HFMOOd6dn), Float.valueOf(f6rOkeW2.f6rOkeW() * m9fuur2.pCMOplmOO))).f6rOkeW;
            GXIrryl0 gXIrryl0 = new GXIrryl0(j3);
            if (!GXIrryl0.ul9uLJUM(j3, 9205357640488583168L) && Math.abs(Float.intBitsToFloat((int) (j3 >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (j3 & 4294967295L))) <= Float.MAX_VALUE) {
                return gXIrryl0;
            }
        }
        return null;
    }

    public static void WfEYtijf(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void YjE2wtb2(GLRender_iAknp iaknp, ObpsH obpsH, Map map, float f, dLG4I dlg4i, String str, int i, boolean Ads_z, AssetMgmt_rZXh6A5 rzxh6a5, int i2) {
        Map map2;
        if ((i2 & 32) != 0) {
            str = "u";
        }
        if ((i2 & 64) != 0) {
            i = 30;
        }
        if ((i2 & Token.CATCH) != 0) {
            Ads_z = false;
        }
        if ((i2 & 256) != 0) {
            rzxh6a5 = null;
        }
        iaknp.getClass();
        obpsH.getClass();
        map.getClass();
        String str2 = obpsH.f6rOkeW;
        if (efpUr(str2, "twitch")) {
            List list = rU4Rk7QB.f6rOkeW;
            map2 = rU4Rk7QB.VqSO4Lt(map, f, i, Ads_z, ((Number) dlg4i.invoke(str.concat("OpPath[0]"))).intValue() >= 0);
        } else {
            HZG6iE9 hZG6iE9 = obpsH.efpUr;
            map2 = hZG6iE9 != null ? (Map) hZG6iE9.invoke(map, Float.valueOf(f)) : null;
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str3 = (String) entry.getKey();
                qHamZwj0 qhamzwj0 = (qHamZwj0) entry.getValue();
                int intValue = ((Number) dlg4i.invoke(str.concat(FrFCZD.IlzY9q(str3, "u")))).intValue();
                if (intValue >= 0) {
                    qhamzwj0.getClass();
                    float[] fArr = qhamzwj0.f6rOkeW;
                    GLES20.glUniform4fv(intValue, fArr.length / 4, fArr, 0);
                }
            }
        }
        if (efpUr(str2, "camera_shake")) {
            Object invoke = dlg4i.invoke(str.concat("ShakeCount"));
            if (((Number) invoke).intValue() < 0) {
                invoke = null;
            }
            Integer num = (Integer) invoke;
            if (num != null) {
                GLES20.glUniform1f(num.intValue(), rzxh6a5 != null ? ((float[]) rzxh6a5.ADIKda).length : 1);
            }
            if (rzxh6a5 != null) {
                float[] fArr2 = (float[]) rzxh6a5.ADIKda;
                if (fArr2.length > 1) {
                    Object invoke2 = dlg4i.invoke(str.concat("ShakePath[0]"));
                    Integer num2 = (Integer) (((Number) invoke2).intValue() >= 0 ? invoke2 : null);
                    if (num2 != null) {
                        GLES20.glUniform4fv(num2.intValue(), fArr2.length, (float[]) rzxh6a5.AAWjF6fH, 0);
                    }
                }
            }
        }
    }

    public static final void bZnQgG(X2nRp x2nRp, long j, dLG4I dlg4i, boolean Ads_z) {
        JFQRMx jFQRMx = x2nRp.whjgU;
        MotionEvent motionEvent = jFQRMx != null ? (MotionEvent) ((WorkMgr_kKz4q) jFQRMx.ETXmI).QVd7WzeM : null;
        if (motionEvent == null) {
            Analytics_hLre3N.wZgCypW("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEvent.getAction();
        if (Ads_z) {
            motionEvent.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEvent.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        dlg4i.invoke(motionEvent);
        motionEvent.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEvent.setAction(action);
    }

    public static boolean efpUr(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj;
        boolean ADIKda2;
        Object NypfFTf;
        boolean Ads_z;
        Object NypfFTf2;
        dLG4I dlg4i2;
        bcOBOeMNL bcoboemnl;
        boolean z2;
        Object NypfFTf3;
        dLG4I dlg4i3 = dlg4i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-784154645);
        int i2 = i | (a9wpCYS2.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i3) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            fFCP1 ffcp1 = (fFCP1) a9wpCYS2.QVd7WzeM(RyRPy.ADIKda);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf4 == obj2) {
                oV6mVb ov6mvb = oV6mVb.ezDzCv6;
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(EffectDef_VVuLd.LjzdkTaiR(EffectDef_VVuLd.IexGxNR(f)));
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (NypfFTf5 == obj2) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf5;
            Float valueOf = Float.valueOf(f);
            Boolean bool = (Boolean) bcoboemnl3.getValue();
            bool.getClass();
            boolean z3 = (i2 & 14) == 4;
            Object NypfFTf6 = a9wpCYS2.NypfFTf();
            if (z3 || NypfFTf6 == obj2) {
                NypfFTf6 = new Je7YKt(f, bcoboemnl3, bcoboemnl2, null);
                a9wpCYS2.IlzY9q(NypfFTf6);
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(valueOf, bool, (HZG6iE9) NypfFTf6, a9wpCYS2);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 1.0f, 100.0f);
            PZx69Wt pZx69Wt = new PZx69Wt(1.0f, 100.0f);
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j = XcKdE5p6S.LjzdkTaiR;
            PoseTrack_GAL5vw l844Z2 = PoseTrack_Ecl51LNZV.l844Z(j, j, 0L, XcKdE5p6S.rGxYDgGQl, 0L, 0L, 0L, 0L, a9wpCYS, 1012);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            boolean ADIKda3 = a9wpCYS.ADIKda(ffcp1);
            int i3 = i2 & Token.DOT;
            boolean Ads_z4 = ADIKda3 | (i3 == 32);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (Ads_z4) {
                obj = obj2;
            } else {
                obj = obj2;
                if (NypfFTf7 != obj) {
                    Object obj3 = obj;
                    PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf7, layoutWeightElement, false, pZx69Wt, 0, null, l844Z2, null, a9wpCYS, 0, 360);
                    String str = (String) bcoboemnl2.getValue();
                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), ZSYDwg6.K9OlLG, null, null, null, 0L, 6, 0L, null, 16744440);
                    T6lqm57d t6lqm57d = new T6lqm57d(j);
                    Mh1YfN8t mh1YfN8t = new Mh1YfN8t(9, 7, Token.IMPORT);
                    ADIKda2 = a9wpCYS.ADIKda(ffcp1);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!ADIKda2 || NypfFTf == obj3) {
                        NypfFTf = new oh2sV(ffcp1, 1);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf, null, 62);
                    xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 76.0f), 44.0f);
                    Ads_z = i3 != 32;
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (!Ads_z || NypfFTf2 == obj3) {
                        dlg4i2 = dlg4i;
                        bcoboemnl = bcoboemnl2;
                        NypfFTf2 = new MXi8xf(dlg4i2, bcoboemnl3, bcoboemnl, 1);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    } else {
                        dlg4i2 = dlg4i;
                        bcoboemnl = bcoboemnl2;
                    }
                    xxxBs8 whjgU2 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(pCMOplmOO2, (dLG4I) NypfFTf2);
                    z2 = i3 == 32;
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (!z2 || NypfFTf3 == obj3) {
                        NypfFTf3 = new O3UM30(dlg4i2, bcoboemnl, 3);
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    dlg4i3 = dlg4i;
                    ZQ9rhrD.whjgU(str, (dLG4I) NypfFTf3, whjgU2, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, EffectDef_yk.f6rOkeW, a9wpCYS, 102236160, 221184, 15896);
                    PoseTrack_SOH0xex.whjgU("Mbps", null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(true);
                }
            }
            NypfFTf7 = new Graphics_LOUczobE(ffcp1, 12, dlg4i);
            a9wpCYS.IlzY9q(NypfFTf7);
            Object obj32 = obj;
            PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf7, layoutWeightElement, false, pZx69Wt, 0, null, l844Z2, null, a9wpCYS, 0, 360);
            String str2 = (String) bcoboemnl2.getValue();
            k9aSAXlAz k9asaxlaz2 = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), ZSYDwg6.K9OlLG, null, null, null, 0L, 6, 0L, null, 16744440);
            T6lqm57d t6lqm57d2 = new T6lqm57d(j);
            Mh1YfN8t mh1YfN8t2 = new Mh1YfN8t(9, 7, Token.IMPORT);
            ADIKda2 = a9wpCYS.ADIKda(ffcp1);
            NypfFTf = a9wpCYS.NypfFTf();
            if (!ADIKda2) {
            }
            NypfFTf = new oh2sV(ffcp1, 1);
            a9wpCYS.IlzY9q(NypfFTf);
            XpHwyHLfo xpHwyHLfo2 = new XpHwyHLfo((dLG4I) NypfFTf, null, 62);
            xxxBs8 pCMOplmOO22 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 76.0f), 44.0f);
            if (i3 != 32) {
            }
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (Ads_z) {
            }
            dlg4i2 = dlg4i;
            bcoboemnl = bcoboemnl2;
            NypfFTf2 = new MXi8xf(dlg4i2, bcoboemnl3, bcoboemnl, 1);
            a9wpCYS.IlzY9q(NypfFTf2);
            xxxBs8 whjgU22 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(pCMOplmOO22, (dLG4I) NypfFTf2);
            if (i3 == 32) {
            }
            NypfFTf3 = a9wpCYS.NypfFTf();
            if (!z2) {
            }
            NypfFTf3 = new O3UM30(dlg4i2, bcoboemnl, 3);
            a9wpCYS.IlzY9q(NypfFTf3);
            dlg4i3 = dlg4i;
            ZQ9rhrD.whjgU(str2, (dLG4I) NypfFTf3, whjgU22, false, k9asaxlaz2, mh1YfN8t2, xpHwyHLfo2, true, 0, 0, null, null, null, t6lqm57d2, EffectDef_yk.f6rOkeW, a9wpCYS, 102236160, 221184, 15896);
            PoseTrack_SOH0xex.whjgU("Mbps", null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new BOVoEOo4T(f, i, dlg4i3);
        }
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(-321966917);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(xxxbs8, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(12.0f)), 1.0f, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rGxYDgGQl, kw71SC.whjgU(12.0f)), false, null, null, oeH2scV0n, 15), 6.0f, 14.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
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
            if (a9wpCYS.w1oFEcp8 || !efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, Ads_z ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), ZSYDwg6.K9OlLG, null, 0L, 3, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (14 & i2) | 27648, 866);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new DIntvRW5(str, Ads_z, oeH2scV0n, xxxbs8, i, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x00cd, code lost:
    
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0088, code lost:
    
        return new defpackage.OdyDGa(r3, r13, r15);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0177 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aPoUV194k fOimT(wxsYeFdA7 wxsyefda7, boolean Ads_z) {
        aPoUV194k apouv194k;
        long j;
        xi0 xi0Var;
        int i;
        int i2;
        xi0 xi0Var2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        long qLct9R1Ik2 = wxsyefda7.qLct9R1Ik();
        long j2 = -1;
        long j3 = 4096;
        if (qLct9R1Ik2 != -1 && qLct9R1Ik2 <= 4096) {
            j3 = qLct9R1Ik2;
        }
        xi0 xi0Var3 = new xi0(64);
        int i6 = (int) j3;
        int i7 = 0;
        int Ads_i8 = 0;
        int UI_i9 = 0;
        while (true) {
            if (Ads_i8 >= i6) {
                apouv194k = null;
                break;
            }
            xi0Var3.u7AVZt5(8);
            if (!wxsyefda7.wG8XtF(xi0Var3.f6rOkeW, i7, 8, true)) {
                apouv194k = null;
                break;
            }
            long vnhhF08tq = xi0Var3.vnhhF08tq();
            int whjgU2 = xi0Var3.whjgU();
            if (vnhhF08tq == 1) {
                wxsyefda7.kYyJL6z(xi0Var3.f6rOkeW, 8, 8);
                i = 16;
                xi0Var3.YjE2wtb2(16);
                j = xi0Var3.ul9uLJUM();
                xi0Var = xi0Var3;
            } else {
                if (vnhhF08tq == 0) {
                    long qLct9R1Ik3 = wxsyefda7.qLct9R1Ik();
                    if (qLct9R1Ik3 != j2) {
                        vnhhF08tq = (qLct9R1Ik3 - wxsyefda7.yzolvGg()) + 8;
                    }
                }
                j = vnhhF08tq;
                xi0Var = xi0Var3;
                i = 8;
            }
            long j4 = i;
            if (j < j4) {
                apouv194k = null;
                if (whjgU2 != 1718773093) {
                    break;
                }
                if (i != 8) {
                    whjgU2 = 1718773093;
                    break;
                }
                whjgU2 = 1718773093;
                j = 8;
            } else {
                apouv194k = null;
            }
            Ads_i8 += i;
            if (whjgU2 != 1836019574) {
                if (whjgU2 == 1970628964) {
                    whjgU2 = 1970628964;
                } else {
                    i2 = 1;
                    if (whjgU2 != 1953653099 || whjgU2 == 1835297121 || whjgU2 == 1835626086) {
                        xi0Var2 = xi0Var;
                    } else {
                        if (whjgU2 == 1836019558 || whjgU2 == 1836475768) {
                            break;
                        }
                        UI_i9 |= (whjgU2 == 1835295092 ? 0 : i2) ^ 1;
                        if (whjgU2 == 1937007212) {
                            if (j > 1000000) {
                                break;
                            }
                            whjgU2 = 1937007212;
                        }
                        int i10 = whjgU2;
                        if ((Ads_i8 + j) - j4 >= i6) {
                            break;
                        }
                        int i11 = (int) (j - j4);
                        Ads_i8 += i11;
                        if (i10 != 1718909296) {
                            xi0Var2 = xi0Var;
                            if (i11 != 0) {
                                wxsyefda7.rj2oTU(i11);
                            }
                        } else {
                            if (i11 < 8) {
                                return new OdyDGa(i11, 1718909296, 8);
                            }
                            xi0Var2 = xi0Var;
                            xi0Var2.u7AVZt5(i11);
                            wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, i11);
                            int whjgU3 = xi0Var2.whjgU();
                            int i12 = whjgU3 >>> 8;
                            int[] iArr2 = O6GpiiET;
                            int i13 = 3368816;
                            if (i12 != 3368816) {
                                for (int i14 = 0; i14 < 29; i14++) {
                                    if (iArr2[i14] != whjgU3) {
                                    }
                                }
                                i3 = 0;
                                i4 = i3 | UI_i9;
                                xi0Var2.lfEweIeJ(4);
                                int wG8XtF2 = xi0Var2.wG8XtF() / 4;
                                if (i4 == 0 || wG8XtF2 <= 0) {
                                    i5 = i4;
                                    iArr = apouv194k;
                                } else {
                                    int[] iArr3 = new int[wG8XtF2];
                                    int i15 = 0;
                                    while (i15 < wG8XtF2) {
                                        int whjgU4 = xi0Var2.whjgU();
                                        iArr3[i15] = whjgU4;
                                        if ((whjgU4 >>> 8) != i13) {
                                            for (int i16 = 0; i16 < 29; i16++) {
                                                if (iArr2[i16] != whjgU4) {
                                                }
                                            }
                                            i15++;
                                            i13 = 3368816;
                                        }
                                        iArr = iArr3;
                                        i5 = i2;
                                        break;
                                    }
                                    i5 = i4;
                                    iArr = iArr3;
                                }
                                if (i5 != 0) {
                                    return new pv(whjgU3, iArr);
                                }
                                UI_i9 = i5;
                            }
                            i3 = i2;
                            i4 = i3 | UI_i9;
                            xi0Var2.lfEweIeJ(4);
                            int wG8XtF22 = xi0Var2.wG8XtF() / 4;
                            if (i4 == 0) {
                            }
                            i5 = i4;
                            iArr = apouv194k;
                            if (i5 != 0) {
                            }
                        }
                    }
                    xi0Var3 = xi0Var2;
                    j2 = -1;
                    i7 = 0;
                }
            }
            i6 += (int) j;
            i2 = 1;
            if (qLct9R1Ik2 != -1 && i6 > qLct9R1Ik2) {
                i6 = (int) qLct9R1Ik2;
            }
            if (whjgU2 == 1836019574) {
                xi0Var3 = xi0Var;
                j2 = -1;
                i7 = 0;
            }
            if (whjgU2 != 1953653099) {
            }
            xi0Var2 = xi0Var;
            xi0Var3 = xi0Var2;
            j2 = -1;
            i7 = 0;
        }
        i7 = 0;
        return UI_i9 == 0 ? DepthMeshTextureRenderer.VIhQS3 : Ads_z != i7 ? i7 != 0 ? pR1mssnZ.QVd7WzeM : pR1mssnZ.ETXmI : apouv194k;
    }

    public static double[] j8bBm6Bc(double[] dArr, double[] dArr2) {
        double d = dArr[1];
        double d2 = dArr2[2];
        double d3 = dArr[2];
        double d4 = dArr2[1];
        double d5 = dArr2[0];
        double d6 = dArr[0];
        return new double[]{(d * d2) - (d3 * d4), (d3 * d5) - (d2 * d6), (d6 * d4) - (d * d5)};
    }

    public static double[] jFnKp(double d, double d2, double d3) {
        double sqrt = Math.sqrt((d3 * d3) + (d2 * d2) + (d * d));
        if (sqrt < 1.0E-12d) {
            return new double[]{1.0d, -d3, d2, d3, 1.0d, -d, -d2, d, 1.0d};
        }
        double d4 = d / sqrt;
        double d5 = d2 / sqrt;
        double d6 = d3 / sqrt;
        double cos = Math.cos(sqrt);
        double sin = Math.sin(sqrt);
        double d7 = 1.0d - cos;
        double d8 = d4 * d5 * d7;
        double Ads_d9 = d6 * sin;
        double Graphics_d10 = d4 * d6 * d7;
        double UI_d11 = d5 * sin;
        double d12 = d5 * d6 * d7;
        double d13 = d4 * sin;
        return new double[]{x81uH1X.f6rOkeW(d4, d4, d7, cos), d8 - Ads_d9, Graphics_d10 + UI_d11, d8 + Ads_d9, x81uH1X.f6rOkeW(d5, d5, d7, cos), d12 - d13, Graphics_d10 - UI_d11, d12 + d13, x81uH1X.f6rOkeW(d6, d6, d7, cos)};
    }

    public static boolean kYyJL6z(float f, Float f2) {
        return f2 != null && f == f2.floatValue();
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [double[], java.Ads_io.Serializable] */
    public static WorkMgr_w0 krCyMP(double[] dArr, int i) {
        double d;
        double[] copyOf = Arrays.copyOf(dArr, dArr.length);
        int i2 = i * i;
        double[] dArr2 = new double[i2];
        int i3 = 0;
        while (true) {
            d = 1.0d;
            if (i3 >= i) {
                break;
            }
            dArr2[(i3 * i) + i3] = 1.0d;
            i3++;
        }
        double d2 = 0.0d;
        double d3 = 0.0d;
        for (double d4 : copyOf) {
            d3 += d4 * d4;
        }
        if (d3 < 1.0E-300d) {
            d3 = 1.0E-300d;
        }
        double d5 = d3 * 1.0E-30d;
        int i4 = 0;
        while (i4 < 64) {
            int i5 = 0;
            double d6 = d2;
            while (i5 < i) {
                int i6 = i5 + 1;
                double d7 = d;
                for (int i7 = i6; i7 < i; i7++) {
                    double d8 = copyOf[(i5 * i) + i7];
                    d6 = (d8 * d8) + d6;
                }
                i5 = i6;
                d = d7;
            }
            double Ads_d9 = d;
            if (d6 <= d5) {
                break;
            }
            int Ads_i8 = i - 1;
            int UI_i9 = 0;
            while (UI_i9 < Ads_i8) {
                int i10 = UI_i9 + 1;
                int i11 = i10;
                while (i11 < i) {
                    int i12 = UI_i9 * i;
                    double Graphics_d10 = copyOf[i12 + i11];
                    if (Graphics_d10 != d2) {
                        int i13 = i11 * i;
                        double UI_d11 = (copyOf[i13 + i11] - copyOf[i12 + UI_i9]) / (Graphics_d10 * 2.0d);
                        double sqrt = (UI_d11 >= d2 ? Ads_d9 : -1.0d) / (Math.sqrt((UI_d11 * UI_d11) + Ads_d9) + Math.abs(UI_d11));
                        double sqrt2 = Ads_d9 / Math.sqrt((sqrt * sqrt) + Ads_d9);
                        double d12 = sqrt * sqrt2;
                        for (int i14 = 0; i14 < i; i14++) {
                            int i15 = i14 * i;
                            int i16 = i15 + UI_i9;
                            double d13 = copyOf[i16];
                            int i17 = i15 + i11;
                            double d14 = copyOf[i17];
                            copyOf[i16] = (sqrt2 * d13) - (d12 * d14);
                            copyOf[i17] = (d14 * sqrt2) + (d13 * d12);
                        }
                        for (int i18 = 0; i18 < i; i18++) {
                            int i19 = i12 + i18;
                            double d15 = copyOf[i19];
                            int i20 = i13 + i18;
                            double d16 = copyOf[i20];
                            copyOf[i19] = (sqrt2 * d15) - (d12 * d16);
                            copyOf[i20] = (d16 * sqrt2) + (d15 * d12);
                        }
                        for (int DataModel_i21 = 0; DataModel_i21 < i; DataModel_i21++) {
                            int i22 = DataModel_i21 * i;
                            int i23 = i22 + UI_i9;
                            double d17 = dArr2[i23];
                            int i24 = i22 + i11;
                            double d18 = dArr2[i24];
                            dArr2[i23] = (sqrt2 * d17) - (d12 * d18);
                            dArr2[i24] = (d18 * sqrt2) + (d17 * d12);
                        }
                    }
                    i11++;
                    d2 = 0.0d;
                }
                UI_i9 = i10;
            }
            i4++;
            d = Ads_d9;
            d2 = 0.0d;
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(EffectDef_p54LN8d.rinpGNjq6(0, i), new JlxCVgW(copyOf, i));
        ?? UI_r6 = new double[i];
        for (int i25 = 0; i25 < i; i25++) {
            UI_r6[i25] = copyOf[((Number) pKfbhz1.get(i25)).intValue() + (((Number) pKfbhz1.get(i25)).intValue() * i)];
        }
        double[] dArr3 = new double[i2];
        for (int i26 = 0; i26 < i; i26++) {
            for (int i27 = 0; i27 < i; i27++) {
                int i28 = i27 * i;
                dArr3[i28 + i26] = dArr2[((Number) pKfbhz1.get(i26)).intValue() + i28];
            }
        }
        return new WorkMgr_w0((Serializable) UI_r6, dArr3, i, 7);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void l844Z(defpackage.NCJVZmqK r123, long r124, long r126, boolean r128, defpackage.jAL4kp1Rj r129, java.lang.String r130, java.util.Set r131, defpackage.xIoW1C r132, java.util.Map r133, java.util.Map r134, java.util.Map r135, defpackage.dLG4I r136, java.util.Map r137, java.util.List r138, java.util.List r139, java.util.Map r140, java.util.Set r141, float r142, long r143, defpackage.dLG4I r145, defpackage.dLG4I r146, defpackage.HZG6iE9 r147, int r148, defpackage.HZG6iE9 r149, defpackage.HZG6iE9 r150, defpackage.dLG4I r151, defpackage.HZG6iE9 r152, defpackage.HZG6iE9 r153, int r154, int r155, defpackage.GQXct r156, defpackage.VlEiRPE r157, float r158, long r159, defpackage.HZG6iE9 r161, defpackage.dLG4I r162, defpackage.dLG4I r163, defpackage.HZG6iE9 r164, defpackage.GDlMcAC r165, defpackage.vcdmTr r166, defpackage.HZG6iE9 r167, defpackage.OeH2scV0n r168, defpackage.DiUbf r169, defpackage.HZG6iE9 r170, defpackage.HZG6iE9 r171, defpackage.KOgPpo r172, defpackage.JsI7OgD r173, defpackage.bfH7b6 r174, defpackage.HZG6iE9 r175, defpackage.HZG6iE9 r176, defpackage.pG1II r177, float r178, defpackage.dLG4I r179, java.lang.String r180, defpackage.aM3NVof r181, defpackage.xxxBs8 r182, defpackage.PoseTrack_A9wpCYS r183, int r184) {
        /*
            Method dump skipped, instructions count: 8108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_kpF3wsvz.l844Z(NCJVZmqK, long, long, boolean, jAL4kp1Rj, java.lang.String, java.util.Set, xIoW1C, java.util.Map, java.util.Map, java.util.Map, dLG4I, java.util.Map, java.util.List, java.util.List, java.util.Map, java.util.Set, float, long, dLG4I, dLG4I, HZG6iE9, int, HZG6iE9, HZG6iE9, dLG4I, HZG6iE9, HZG6iE9, int, int, GQXct, VlEiRPE, float, long, HZG6iE9, dLG4I, dLG4I, HZG6iE9, GDlMcAC, vcdmTr, HZG6iE9, OeH2scV0n, DiUbf, HZG6iE9, HZG6iE9, KOgPpo, JsI7OgD, bfH7b6, HZG6iE9, HZG6iE9, pG1II, float, dLG4I, java.lang.String, aM3NVof, xxxBs8, PoseTrack_A9wpCYS, int):void");
    }

    public static int lfEweIeJ(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static ArrayList nATouEU(ArrayList arrayList, ArrayList arrayList2, float f, float f2) {
        float UgSSdblux2;
        float UgSSdblux3;
        if (f2 - f > 1.0E-4f) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            float f3 = 0.0f;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                SEssj sEssj = (SEssj) obj;
                float hnbcH = vgE25n5N.hnbcH((float[]) arrayList2.get(i));
                float f4 = f3 + hnbcH;
                if (hnbcH > TimelineKeyframeEngine.ezDzCv6 && f4 > f && f3 < f2) {
                    if (f <= f3) {
                        UgSSdblux2 = 0.0f;
                    } else {
                        float[] fArr = (float[]) arrayList2.get(i);
                        sEssj.getClass();
                        UgSSdblux2 = SEssj.UgSSdblux(f - f3, fArr);
                    }
                    if (f2 >= f4) {
                        UgSSdblux3 = 1.0f;
                    } else {
                        float[] fArr2 = (float[]) arrayList2.get(i);
                        sEssj.getClass();
                        UgSSdblux3 = SEssj.UgSSdblux(f2 - f3, fArr2);
                    }
                    float f5 = UgSSdblux3 - UgSSdblux2;
                    if (f5 > 1.0E-5f) {
                        sEssj.getClass();
                        if (UgSSdblux2 > TimelineKeyframeEngine.ezDzCv6 || UgSSdblux3 < 1.0f) {
                            if (UgSSdblux2 > TimelineKeyframeEngine.ezDzCv6) {
                                sEssj = (SEssj) sEssj.l844Z(UgSSdblux2).AAWjF6fH;
                            }
                            if (UgSSdblux3 < 1.0f) {
                                float f6 = 1.0f - UgSSdblux2;
                                sEssj = (SEssj) sEssj.l844Z(f6 > 1.0E-6f ? EffectDef_p54LN8d.j8bBm6Bc(f5 / f6, TimelineKeyframeEngine.ezDzCv6, 1.0f) : 1.0f).ADIKda;
                            }
                        }
                        arrayList3.add(sEssj);
                    }
                }
                i = i3;
                f3 = f4;
            }
            if (!arrayList3.isEmpty()) {
                return arrayList3;
            }
        }
        return null;
    }

    public static double[] nRQYckxJL(double[] dArr) {
        dArr.getClass();
        double sqrt = Math.sqrt(BeCsUfuE(dArr, dArr));
        return sqrt > 0.0d ? new double[]{dArr[0] / sqrt, dArr[1] / sqrt, dArr[2] / sqrt} : Arrays.copyOf(dArr, dArr.length);
    }

    public static boolean nccOKIk2y(Float f, Float f2) {
        return f == null ? f2 == null : f2 != null && f.floatValue() == f2.floatValue();
    }

    public static final PKZt48 nxY6Wnl() {
        PKZt48 pKZt48 = wDcZsq;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(11.99f, 18.54f);
        ol8hshfc.ADIKda(-7.37f, -5.73f);
        ol8hshfc.pCMOplmOO(3.0f, 14.07f);
        ol8hshfc.ADIKda(9.0f, 7.0f);
        ol8hshfc.ADIKda(9.0f, -7.0f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.63f, -1.27f, -7.38f, 5.74f);
        ol8hshfc.AAWjF6fH(12.0f, 16.0f);
        ol8hshfc.ADIKda(7.36f, -5.73f);
        ol8hshfc.pCMOplmOO(21.0f, 9.0f);
        ol8hshfc.ADIKda(-9.0f, -7.0f);
        ol8hshfc.ADIKda(-9.0f, 7.0f);
        ol8hshfc.ADIKda(1.63f, 1.27f);
        ol8hshfc.pCMOplmOO(12.0f, 16.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wDcZsq = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x00fe, code lost:
    
        if (r14.intValue() == 270) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0100, code lost:
    
        EffectDef_r20 = r10;
        r10 = r8;
        r8 = EffectDef_r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00f3, code lost:
    
        if (r14.intValue() != 90) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x00d5, code lost:
    
        if (r14 > defpackage.TimelineKeyframeEngine.ezDzCv6) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0189 A[Catch: all -> 0x0196, Exception -> 0x01e0, TRY_ENTER, TryCatch #8 {Exception -> 0x01e0, blocks: (B:82:0x015d, B:85:0x0167, B:89:0x0189, B:91:0x0191, B:101:0x0198, B:104:0x01a2, B:107:0x01ba), top: B:81:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Long, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final bI7TBFTZ oi1me3gJ(String str, boolean Ads_z) {
        Integer num;
        Integer num2;
        ?? r11;
        Long l;
        ?? r13;
        Integer num3;
        MediaExtractor mediaExtractor;
        Integer num4;
        String str2;
        Integer num5;
        String str3;
        Integer num6;
        long j;
        Float f;
        int trackCount;
        int i;
        int i2;
        MediaFormat trackFormat;
        String string;
        Float valueOf;
        Integer num7;
        Integer num8;
        String extractMetadata;
        str.getClass();
        File file = new File(str);
        String name = file.getName();
        if (name.length() == 0) {
            name = FrFCZD.qKXwb9(str, '/', str);
        }
        String str4 = name;
        long j2 = -1;
        try {
            if (file.isFile()) {
                j2 = file.length();
            }
        } catch (Exception unused) {
        }
        long j3 = j2;
        String qKXwb9 = FrFCZD.qKXwb9(str4, '.', "");
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = qKXwb9.toUpperCase(locale);
        upperCase.getClass();
        String str5 = upperCase.length() == 0 ? null : upperCase;
        if (Ads_z) {
            DataModel_yluye efpUr2 = EffectDef_vg0.efpUr(str);
            return new bI7TBFTZ(str4, j3, str5, efpUr2 != null ? (Integer) efpUr2.ADIKda : null, efpUr2 != null ? (Integer) efpUr2.AAWjF6fH : null, null, null, null, null, null, null, null);
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                if (extractMetadata2 != null) {
                    try {
                        num = IfHYK.wDcZsq(10, extractMetadata2);
                    } catch (Exception unused2) {
                        num = null;
                        num7 = null;
                        r11 = num7;
                        num8 = num7;
                        l = r11;
                        num2 = num8;
                        r13 = l;
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused3) {
                        }
                        num3 = null;
                        mediaExtractor = new MediaExtractor();
                        try {
                            mediaExtractor.setDataSource(str);
                            trackCount = mediaExtractor.getTrackCount();
                            i = 0;
                            str2 = null;
                            num5 = null;
                            str3 = null;
                            num6 = null;
                            r13 = r13;
                            while (i < trackCount) {
                            }
                            num4 = num3;
                        } catch (Exception unused4) {
                            num4 = num3;
                            str2 = null;
                            num5 = null;
                            str3 = null;
                            num6 = null;
                        }
                        try {
                            mediaExtractor.release();
                        } catch (Exception unused5) {
                        }
                        if (r13 == 0) {
                        }
                        j = 0;
                        f = r13;
                        if (num != null) {
                        }
                        num = null;
                        if (num2 != null) {
                        }
                        if (r11 != null) {
                        }
                        if (l != null) {
                        }
                        l = null;
                        if (num5 != null) {
                        }
                        num5 = null;
                        return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                    }
                } else {
                    num = null;
                }
            } catch (Exception unused6) {
                num = null;
            }
            try {
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                if (extractMetadata3 != null) {
                    try {
                        num2 = IfHYK.wDcZsq(10, extractMetadata3);
                    } catch (Exception unused7) {
                        num7 = null;
                        r11 = num7;
                        num8 = num7;
                        l = r11;
                        num2 = num8;
                        r13 = l;
                        mediaMetadataRetriever.release();
                        num3 = null;
                        mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(str);
                        trackCount = mediaExtractor.getTrackCount();
                        i = 0;
                        str2 = null;
                        num5 = null;
                        str3 = null;
                        num6 = null;
                        r13 = r13;
                        while (i < trackCount) {
                        }
                        num4 = num3;
                        mediaExtractor.release();
                        if (r13 == 0) {
                        }
                        j = 0;
                        f = r13;
                        if (num != null) {
                        }
                        num = null;
                        if (num2 != null) {
                        }
                        if (r11 != null) {
                        }
                        if (l != null) {
                        }
                        l = null;
                        if (num5 != null) {
                        }
                        num5 = null;
                        return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                    }
                } else {
                    num2 = null;
                }
            } catch (Exception unused8) {
                num2 = null;
                r11 = null;
                l = null;
                r13 = 0;
                mediaMetadataRetriever.release();
                num3 = null;
                mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(str);
                trackCount = mediaExtractor.getTrackCount();
                i = 0;
                str2 = null;
                num5 = null;
                str3 = null;
                num6 = null;
                r13 = r13;
                while (i < trackCount) {
                }
                num4 = num3;
                mediaExtractor.release();
                if (r13 == 0) {
                }
                j = 0;
                f = r13;
                if (num != null) {
                }
                num = null;
                if (num2 != null) {
                }
                if (r11 != null) {
                }
                if (l != null) {
                }
                l = null;
                if (num5 != null) {
                }
                num5 = null;
                return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
            }
            try {
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(9);
                if (extractMetadata4 != null) {
                    try {
                        r11 = IfHYK.rDKpR1(10, extractMetadata4);
                    } catch (Exception unused9) {
                        r11 = null;
                        num8 = num2;
                        l = r11;
                        num2 = num8;
                        r13 = l;
                        mediaMetadataRetriever.release();
                        num3 = null;
                        mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(str);
                        trackCount = mediaExtractor.getTrackCount();
                        i = 0;
                        str2 = null;
                        num5 = null;
                        str3 = null;
                        num6 = null;
                        r13 = r13;
                        while (i < trackCount) {
                        }
                        num4 = num3;
                        mediaExtractor.release();
                        if (r13 == 0) {
                        }
                        j = 0;
                        f = r13;
                        if (num != null) {
                        }
                        num = null;
                        if (num2 != null) {
                        }
                        if (r11 != null) {
                        }
                        if (l != null) {
                        }
                        l = null;
                        if (num5 != null) {
                        }
                        num5 = null;
                        return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                    }
                } else {
                    r11 = null;
                }
                try {
                    String extractMetadata5 = mediaMetadataRetriever.extractMetadata(20);
                    if (extractMetadata5 != null) {
                        try {
                            l = IfHYK.rDKpR1(10, extractMetadata5);
                        } catch (Exception unused10) {
                            l = null;
                            num2 = num2;
                            r13 = l;
                            mediaMetadataRetriever.release();
                            num3 = null;
                            mediaExtractor = new MediaExtractor();
                            mediaExtractor.setDataSource(str);
                            trackCount = mediaExtractor.getTrackCount();
                            i = 0;
                            str2 = null;
                            num5 = null;
                            str3 = null;
                            num6 = null;
                            r13 = r13;
                            while (i < trackCount) {
                            }
                            num4 = num3;
                            mediaExtractor.release();
                            if (r13 == 0) {
                            }
                            j = 0;
                            f = r13;
                            if (num != null) {
                            }
                            num = null;
                            if (num2 != null) {
                            }
                            if (r11 != null) {
                            }
                            if (l != null) {
                            }
                            l = null;
                            if (num5 != null) {
                            }
                            num5 = null;
                            return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                        }
                    } else {
                        l = null;
                    }
                } catch (Exception unused11) {
                    l = null;
                    r13 = 0;
                    mediaMetadataRetriever.release();
                    num3 = null;
                    mediaExtractor = new MediaExtractor();
                    mediaExtractor.setDataSource(str);
                    trackCount = mediaExtractor.getTrackCount();
                    i = 0;
                    str2 = null;
                    num5 = null;
                    str3 = null;
                    num6 = null;
                    r13 = r13;
                    while (i < trackCount) {
                    }
                    num4 = num3;
                    mediaExtractor.release();
                    if (r13 == 0) {
                    }
                    j = 0;
                    f = r13;
                    if (num != null) {
                    }
                    num = null;
                    if (num2 != null) {
                    }
                    if (r11 != null) {
                    }
                    if (l != null) {
                    }
                    l = null;
                    if (num5 != null) {
                    }
                    num5 = null;
                    return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                }
                try {
                    String extractMetadata6 = mediaMetadataRetriever.extractMetadata(25);
                    if (extractMetadata6 != null) {
                        try {
                            Float YjE2wtb22 = HmzFimK.YjE2wtb2(extractMetadata6);
                            if (YjE2wtb22 != null) {
                                float floatValue = YjE2wtb22.floatValue();
                                r13 = YjE2wtb22;
                            }
                        } catch (Exception unused12) {
                            r13 = 0;
                            mediaMetadataRetriever.release();
                            num3 = null;
                            mediaExtractor = new MediaExtractor();
                            mediaExtractor.setDataSource(str);
                            trackCount = mediaExtractor.getTrackCount();
                            i = 0;
                            str2 = null;
                            num5 = null;
                            str3 = null;
                            num6 = null;
                            r13 = r13;
                            while (i < trackCount) {
                            }
                            num4 = num3;
                            mediaExtractor.release();
                            if (r13 == 0) {
                            }
                            j = 0;
                            f = r13;
                            if (num != null) {
                            }
                            num = null;
                            if (num2 != null) {
                            }
                            if (r11 != null) {
                            }
                            if (l != null) {
                            }
                            l = null;
                            if (num5 != null) {
                            }
                            num5 = null;
                            return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                        }
                    }
                    r13 = 0;
                    try {
                        String extractMetadata7 = mediaMetadataRetriever.extractMetadata(24);
                        Integer wDcZsq2 = extractMetadata7 != null ? IfHYK.wDcZsq(10, extractMetadata7) : null;
                        if (wDcZsq2 != null) {
                        }
                        if (wDcZsq2 != null) {
                            num2 = num2;
                        }
                        num3 = (Build.VERSION.SDK_INT < 28 || (extractMetadata = mediaMetadataRetriever.extractMetadata(32)) == null) ? null : IfHYK.wDcZsq(10, extractMetadata);
                    } catch (Exception unused13) {
                        mediaMetadataRetriever.release();
                        num3 = null;
                        mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(str);
                        trackCount = mediaExtractor.getTrackCount();
                        i = 0;
                        str2 = null;
                        num5 = null;
                        str3 = null;
                        num6 = null;
                        r13 = r13;
                        while (i < trackCount) {
                        }
                        num4 = num3;
                        mediaExtractor.release();
                        if (r13 == 0) {
                        }
                        j = 0;
                        f = r13;
                        if (num != null) {
                        }
                        num = null;
                        if (num2 != null) {
                        }
                        if (r11 != null) {
                        }
                        if (l != null) {
                        }
                        l = null;
                        if (num5 != null) {
                        }
                        num5 = null;
                        return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                    }
                } catch (Exception unused14) {
                    r13 = 0;
                    mediaMetadataRetriever.release();
                    num3 = null;
                    mediaExtractor = new MediaExtractor();
                    mediaExtractor.setDataSource(str);
                    trackCount = mediaExtractor.getTrackCount();
                    i = 0;
                    str2 = null;
                    num5 = null;
                    str3 = null;
                    num6 = null;
                    r13 = r13;
                    while (i < trackCount) {
                    }
                    num4 = num3;
                    mediaExtractor.release();
                    if (r13 == 0) {
                    }
                    j = 0;
                    f = r13;
                    if (num != null) {
                    }
                    num = null;
                    if (num2 != null) {
                    }
                    if (r11 != null) {
                    }
                    if (l != null) {
                    }
                    l = null;
                    if (num5 != null) {
                    }
                    num5 = null;
                    return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
                }
            } catch (Exception unused15) {
                r11 = null;
                l = null;
                r13 = 0;
                mediaMetadataRetriever.release();
                num3 = null;
                mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(str);
                trackCount = mediaExtractor.getTrackCount();
                i = 0;
                str2 = null;
                num5 = null;
                str3 = null;
                num6 = null;
                r13 = r13;
                while (i < trackCount) {
                }
                num4 = num3;
                mediaExtractor.release();
                if (r13 == 0) {
                }
                j = 0;
                f = r13;
                if (num != null) {
                }
                num = null;
                if (num2 != null) {
                }
                if (r11 != null) {
                }
                if (l != null) {
                }
                l = null;
                if (num5 != null) {
                }
                num5 = null;
                return new bI7TBFTZ(str4, j3, str5, num, r9, r10, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
            }
            mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                trackCount = mediaExtractor.getTrackCount();
                i = 0;
                str2 = null;
                num5 = null;
                str3 = null;
                num6 = null;
                r13 = r13;
                while (i < trackCount) {
                    float f3 = f2;
                    try {
                        trackFormat = mediaExtractor.getTrackFormat(i);
                        try {
                            trackFormat.getClass();
                            i2 = trackCount;
                            string = trackFormat.getString("mime");
                        } catch (Exception unused16) {
                        }
                    } catch (Exception unused17) {
                        i2 = trackCount;
                    }
                    if (string != null) {
                        num4 = num3;
                        try {
                            if (string.startsWith("video/") && str2 == null) {
                                str2 = JDp16(string);
                                if (trackFormat.containsKey("frame-rate")) {
                                    try {
                                        try {
                                            valueOf = Float.valueOf(trackFormat.getInteger("frame-rate"));
                                        } catch (Exception unused18) {
                                        }
                                    } catch (Exception unused19) {
                                        valueOf = Float.valueOf(trackFormat.getFloat("frame-rate"));
                                    }
                                    if (valueOf == null) {
                                        float floatValue2 = valueOf.floatValue();
                                        if (floatValue2 > f3) {
                                            r13 = Float.valueOf(floatValue2);
                                        }
                                    }
                                }
                                valueOf = null;
                                if (valueOf == null) {
                                }
                            } else if (string.startsWith("audio/") && str3 == null) {
                                str3 = JDp16(string);
                                if (trackFormat.containsKey("sample-rate")) {
                                    try {
                                        num5 = Integer.valueOf(trackFormat.getInteger("sample-rate"));
                                    } catch (Exception unused20) {
                                    }
                                    if (trackFormat.containsKey("channel-count")) {
                                        try {
                                            num6 = Integer.valueOf(trackFormat.getInteger("channel-count"));
                                        } catch (Exception unused21) {
                                        }
                                    }
                                    num6 = null;
                                }
                                num5 = null;
                                if (trackFormat.containsKey("channel-count")) {
                                }
                                num6 = null;
                            }
                            i++;
                            trackCount = i2;
                            f2 = f3;
                            num3 = num4;
                            r13 = r13;
                        } catch (Exception unused22) {
                        }
                    }
                    num4 = num3;
                    i++;
                    trackCount = i2;
                    f2 = f3;
                    num3 = num4;
                    r13 = r13;
                }
                num4 = num3;
                mediaExtractor.release();
                if (r13 == 0 || num4 == null || num4.intValue() <= 1 || r11 == null || r11.longValue() <= 0) {
                    j = 0;
                    f = r13;
                } else {
                    j = 0;
                    f = Float.valueOf((num4.intValue() * 1000.0f) / r11.longValue());
                }
                if (num != null || num.intValue() <= 0) {
                    num = null;
                }
                Integer num9 = (num2 != null || num2.intValue() <= 0) ? null : num2;
                Long l2 = (r11 != null || r11.longValue() <= j) ? null : r11;
                if (l != null || l.longValue() <= j) {
                    l = null;
                }
                if (num5 != null || num5.intValue() <= 0) {
                    num5 = null;
                }
                return new bI7TBFTZ(str4, j3, str5, num, num9, l2, f, l, str2, str3, num5, (num6 != null || num6.intValue() <= 0) ? null : num6);
            } finally {
                try {
                    mediaExtractor.release();
                } catch (Exception unused23) {
                }
            }
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused24) {
            }
        }
    }

    public static final void pCMOplmOO(GH189hEdB gH189hEdB, List list, jAL4kp1Rj jal4kp1rj, long j, long j2, boolean Ads_z, Set set, Map map, Map map2, LinkedHashMap linkedHashMap, xIoW1C xiow1c, ixiNe ixine, List list2, boolean z2, Map map3, float f, boolean z3) {
        float f2;
        long floatToRawIntBits;
        GH189hEdB gH189hEdB2 = gH189hEdB;
        int i = CwJPPlkdr.whjgU;
        gH189hEdB2.getClass();
        set.getClass();
        if (Ads_z) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            wrzndvw.getClass();
            if ((wrzndvw.ul9uLJUM instanceof xnXlp) && set.contains(wrzndvw.f6rOkeW) && pE6DD.qLct9R1Ik(list, wrzndvw, jal4kp1rj) && pE6DD.wZgCypW(list, wrzndvw, j, j2, null)) {
                W6rmK8c rj2oTU2 = rj2oTU(map, map2, linkedHashMap, xiow1c, ixine, list2, list, z2, jal4kp1rj, j, j2, map3, wrzndvw, z3);
                if (rj2oTU2 != null) {
                    boolean contains = set.contains(wrzndvw.f6rOkeW);
                    List list3 = rj2oTU2.f6rOkeW;
                    if (rj2oTU2.whjgU()) {
                        if (!list3.isEmpty()) {
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                long j3 = ((GXIrryl0) it2.next()).f6rOkeW;
                                if (Math.abs(Float.intBitsToFloat((int) (j3 >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (j3 & 4294967295L))) > Float.MAX_VALUE) {
                                    break;
                                }
                            }
                        }
                        long j4 = rj2oTU2.whjgU;
                        if (Math.abs(Float.intBitsToFloat((int) (j4 >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (j4 & 4294967295L))) <= Float.MAX_VALUE) {
                            float f3 = f >= 1.0E-4f ? f : 1.0E-4f;
                            float JYycKj = gH189hEdB2.JYycKj(contains ? 1.5f : 1.0f) / f3;
                            float JYycKj2 = (gH189hEdB2.JYycKj(1.5f) / f3) + JYycKj;
                            float f4 = contains ? 1.0f : 0.6f;
                            long ezDzCv62 = FLGa5.ezDzCv6(CwJPPlkdr.f6rOkeW, f4);
                            long ezDzCv63 = FLGa5.ezDzCv6(FLGa5.whjgU, f4 * 0.3f);
                            float f5 = f3;
                            OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                            f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (((GXIrryl0) list3.get(0)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list3.get(0)).f6rOkeW & 4294967295L)));
                            int i2 = 1;
                            for (int size = list3.size(); i2 < size; size = size) {
                                f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) list3.get(i2)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list3.get(i2)).f6rOkeW & 4294967295L)));
                                i2++;
                            }
                            f6rOkeW2.UgSSdblux();
                            float JYycKj3 = gH189hEdB2.JYycKj(7.0f) / f5;
                            GXIrryl0 f6rOkeW3 = list3.size() == 4 ? CwJPPlkdr.f6rOkeW(GXIrryl0.HFMOOd6dn(((GXIrryl0) list3.get(1)).f6rOkeW, ((GXIrryl0) list3.get(0)).f6rOkeW)) : null;
                            GXIrryl0 f6rOkeW4 = list3.size() == 4 ? CwJPPlkdr.f6rOkeW(GXIrryl0.HFMOOd6dn(((GXIrryl0) list3.get(3)).f6rOkeW, ((GXIrryl0) list3.get(0)).f6rOkeW)) : null;
                            GXIrryl0 f6rOkeW5 = (f6rOkeW3 == null || f6rOkeW4 == null) ? null : CwJPPlkdr.f6rOkeW(GXIrryl0.pCMOplmOO(f6rOkeW3.f6rOkeW, f6rOkeW4.f6rOkeW));
                            if (f6rOkeW5 != null) {
                                floatToRawIntBits = f6rOkeW5.f6rOkeW;
                                f2 = 0.70710677f;
                            } else {
                                f2 = 0.70710677f;
                                floatToRawIntBits = (Float.floatToRawIntBits(0.70710677f) << 32) | (Float.floatToRawIntBits(0.70710677f) & 4294967295L);
                            }
                            GXIrryl0 f6rOkeW6 = (f6rOkeW3 == null || f6rOkeW4 == null) ? null : CwJPPlkdr.f6rOkeW(GXIrryl0.HFMOOd6dn(f6rOkeW3.f6rOkeW, f6rOkeW4.f6rOkeW));
                            long floatToRawIntBits2 = f6rOkeW6 != null ? f6rOkeW6.f6rOkeW : (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(-0.70710677f) & 4294967295L);
                            List<DataModel_yluye> w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(new GXIrryl0(GXIrryl0.HFMOOd6dn(j4, GXIrryl0.ADIKda(floatToRawIntBits, JYycKj3))), new GXIrryl0(GXIrryl0.pCMOplmOO(j4, GXIrryl0.ADIKda(floatToRawIntBits, JYycKj3)))), new DataModel_yluye(new GXIrryl0(GXIrryl0.HFMOOd6dn(j4, GXIrryl0.ADIKda(floatToRawIntBits2, JYycKj3))), new GXIrryl0(GXIrryl0.pCMOplmOO(j4, GXIrryl0.ADIKda(floatToRawIntBits2, JYycKj3)))));
                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, ezDzCv63, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            for (DataModel_yluye yluyeVar : w1oFEcp8) {
                                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv63, ((GXIrryl0) yluyeVar.ADIKda).f6rOkeW, ((GXIrryl0) yluyeVar.AAWjF6fH).f6rOkeW, JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            }
                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, ezDzCv62, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            for (DataModel_yluye yluyeVar2 : w1oFEcp8) {
                                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv62, ((GXIrryl0) yluyeVar2.ADIKda).f6rOkeW, ((GXIrryl0) yluyeVar2.AAWjF6fH).f6rOkeW, JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            }
                        }
                    }
                }
            }
            gH189hEdB2 = gH189hEdB;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList qLct9R1Ik(HZG6iE9 hZG6iE9, List list, jAL4kp1Rj jal4kp1rj, long j, long j2, Map map, xIoW1C xiow1c, Map map2, ixiNe ixine, List list2, boolean Ads_z, Map map3, LinkedHashMap linkedHashMap, String str) {
        Object obj;
        List list3;
        char c;
        Object qTFpCLH;
        gy9h6v4x gy9h6v4xVar;
        ArrayList arrayList;
        xIoW1C xiow1c2 = xiow1c;
        ArrayList arrayList2 = null;
        if (hZG6iE9 != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
            wrznDVW wrzndvw = (wrznDVW) obj;
            if (wrzndvw != null) {
                long j3 = wrzndvw.pCMOplmOO;
                String str2 = wrzndvw.f6rOkeW;
                jAL4kp1Rj jal4kp1rj2 = jal4kp1rj;
                if (!efpUr(jal4kp1rj2.get(str2), Boolean.FALSE) && pE6DD.wZgCypW(list, wrzndvw, j, j2, null)) {
                    BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                    if (!(bR5hKZl9 instanceof WqvhZ9) && !(bR5hKZl9 instanceof uPkbNEF) && !(bR5hKZl9 instanceof CHcog)) {
                        List list4 = (List) hZG6iE9.invoke(str, Long.valueOf(j));
                        list4.getClass();
                        if (!list4.isEmpty()) {
                            Iterator it2 = list4.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Xke4AdRM xke4AdRM = (Xke4AdRM) it2.next();
                                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                                if (JmgJQgjg.pCMOplmOO(xke4AdRM.f6rOkeW)) {
                                    wrznDVW wrzndvw2 = (wrznDVW) map.get(str2);
                                    wrznDVW wrzndvw3 = wrzndvw2 == null ? wrzndvw : wrzndvw2;
                                    k2Ltq f6rOkeW2 = wrzndvw3.f6rOkeW();
                                    if (f6rOkeW2.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW2.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                                        float f = xiow1c2.f6rOkeW;
                                        float f2 = xiow1c2.whjgU;
                                        m9fuUr m9fuur = (m9fuUr) map2.get(str2);
                                        if (m9fuur == null) {
                                            m9fuur = wrzndvw.l844Z;
                                        }
                                        m9fuUr m9fuur2 = m9fuur;
                                        yuVIJjIt NypfFTf = EffectDef_gFtJR2g0.NypfFTf(Graphics_yhKfRoIU.u7AVZt5(wrzndvw3, m9fuur2, f, f2, ixine, list2, AAWjF6fH(j, j2, xiow1c2, ixine, wrzndvw, list, map, map2, jal4kp1rj2, map3, linkedHashMap, Ads_z)), null, new gGXc3OEx((Float.floatToRawIntBits(f6rOkeW2.f6rOkeW()) & 4294967295L) | (Float.floatToRawIntBits(f6rOkeW2.whjgU()) << 32)));
                                        if (NypfFTf != null) {
                                            float whjgU2 = f6rOkeW2.whjgU();
                                            float f6rOkeW3 = f6rOkeW2.f6rOkeW();
                                            float whjgU3 = f6rOkeW2.whjgU() * m9fuur2.HFMOOd6dn;
                                            float f6rOkeW4 = f6rOkeW2.f6rOkeW() * m9fuur2.pCMOplmOO;
                                            float f3 = (j - j3) / 1000.0f;
                                            float ezDzCv62 = (wrzndvw.ezDzCv6(j2) - j3) / 1000.0f;
                                            float f4 = xiow1c2.ezDzCv6;
                                            List list5 = list4;
                                            PoseTrack_mQg0fh mqg0fh = new PoseTrack_mQg0fh(list, map, map2, linkedHashMap, xiow1c2, ixine, list2, Ads_z, jal4kp1rj, j, j2, map3);
                                            if (whjgU2 > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW3 > TimelineKeyframeEngine.ezDzCv6) {
                                                ArrayList LyrUgTu2 = EffectShapeDefinitions.LyrUgTu(list5);
                                                if (!LyrUgTu2.isEmpty()) {
                                                    xUxCQX3 xuxcqx3 = new xUxCQX3(f3, ezDzCv62, f4, whjgU2, f6rOkeW3, whjgU3, f6rOkeW4, f, f2, NypfFTf, mqg0fh);
                                                    List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
                                                    int size = LyrUgTu2.size();
                                                    List<float[]> list6 = LjzdkTaiR2;
                                                    int i = 0;
                                                    while (i < size) {
                                                        int i2 = i + 1;
                                                        l9Yak l9yak = (l9Yak) LyrUgTu2.get(i);
                                                        try {
                                                            list3 = list5;
                                                            c = 1;
                                                            try {
                                                                qTFpCLH = BitmapEffectRenderer_Merged.efpUr(list3.subList(l9yak.f6rOkeW, l9yak.whjgU), xuxcqx3);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                qTFpCLH = new DataModel_QTFpCLH(th);
                                                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                }
                                                                gy9h6v4xVar = (gy9h6v4x) qTFpCLH;
                                                                if (gy9h6v4xVar == null) {
                                                                }
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            list3 = list5;
                                                            c = 1;
                                                        }
                                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                            qTFpCLH = arrayList2;
                                                        }
                                                        gy9h6v4xVar = (gy9h6v4x) qTFpCLH;
                                                        if (gy9h6v4xVar == null) {
                                                            List list7 = gy9h6v4xVar.f6rOkeW;
                                                            ArrayList arrayList3 = new ArrayList();
                                                            Iterator it3 = list7.iterator();
                                                            while (true) {
                                                                if (!it3.hasNext()) {
                                                                    arrayList = arrayList2;
                                                                    break;
                                                                }
                                                                FLai6z fLai6z = (FLai6z) it3.next();
                                                                if (fLai6z.HFMOOd6dn > 0.002f) {
                                                                    for (float[] fArr : list6) {
                                                                        float f5 = fLai6z.f6rOkeW;
                                                                        float f6 = fArr[0];
                                                                        arrayList = arrayList2;
                                                                        float UI_f7 = fLai6z.ezDzCv6;
                                                                        float f8 = fArr[c];
                                                                        float Ads_f9 = (UI_f7 * f8) + (f5 * f6);
                                                                        float f10 = fLai6z.whjgU;
                                                                        float f11 = fLai6z.ul9uLJUM;
                                                                        float f12 = (f8 * f11) + (f6 * f10);
                                                                        float f13 = fArr[2];
                                                                        float f14 = fArr[3];
                                                                        float f15 = (UI_f7 * f14) + (f5 * f13);
                                                                        float f16 = (f14 * f11) + (f13 * f10);
                                                                        float f17 = fArr[4];
                                                                        float f18 = fArr[5];
                                                                        float f19 = (UI_f7 * f18) + (f5 * f17) + fLai6z.l844Z;
                                                                        float f20 = (f11 * f18) + (f10 * f17) + fLai6z.UgSSdblux;
                                                                        float[] fArr2 = new float[6];
                                                                        fArr2[0] = Ads_f9;
                                                                        fArr2[c] = f12;
                                                                        fArr2[2] = f15;
                                                                        fArr2[3] = f16;
                                                                        fArr2[4] = f19;
                                                                        fArr2[5] = f20;
                                                                        arrayList3.add(fArr2);
                                                                        if (arrayList3.size() >= 1024) {
                                                                            break;
                                                                        }
                                                                        arrayList2 = arrayList;
                                                                    }
                                                                }
                                                            }
                                                            list6 = arrayList3;
                                                            list5 = list3;
                                                            i = i2;
                                                            arrayList2 = arrayList;
                                                        } else {
                                                            list5 = list3;
                                                            i = i2;
                                                        }
                                                    }
                                                    ArrayList arrayList4 = arrayList2;
                                                    int i3 = 4;
                                                    float[] fArr3 = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, whjgU2, TimelineKeyframeEngine.ezDzCv6, whjgU2, f6rOkeW3, TimelineKeyframeEngine.ezDzCv6, f6rOkeW3};
                                                    ArrayList arrayList5 = new ArrayList();
                                                    for (float[] fArr4 : list6) {
                                                        int i4 = i3;
                                                        ArrayList arrayList6 = new ArrayList(i4);
                                                        int i5 = 0;
                                                        while (true) {
                                                            if (i5 >= i4) {
                                                                break;
                                                            }
                                                            int i6 = i5 * 2;
                                                            float f21 = fArr3[i6];
                                                            float f22 = fArr3[i6 + 1];
                                                            GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits((((fArr4[3] * f22) + (fArr4[1] * f21)) + fArr4[5]) / f6rOkeW3) & 4294967295L) | (Float.floatToRawIntBits((((fArr4[2] * f22) + (fArr4[0] * f21)) + fArr4[i4]) / whjgU2) << 32), NypfFTf.f6rOkeW);
                                                            if (vm8bbaTX == null) {
                                                                arrayList6 = arrayList4;
                                                                break;
                                                            }
                                                            arrayList6.add(new GXIrryl0(vm8bbaTX.f6rOkeW));
                                                            i5++;
                                                        }
                                                        if (arrayList6 != null) {
                                                            arrayList5.add(arrayList6);
                                                        }
                                                        i3 = i4;
                                                    }
                                                    return arrayList5;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    jal4kp1rj2 = jal4kp1rj;
                                    xiow1c2 = xiow1c;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int rDKpR1(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static final void rGxYDgGQl(oV6mVb ov6mvb, int i, P3kFyK0g4 p3kFyK0g4, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        boolean Ads_z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        String IALHzKX;
        ArrayList arrayList;
        P3kFyK0g4 p3kFyK0g42 = p3kFyK0g4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        ov6mvb.getClass();
        ou8pz ou8pzVar = ov6mvb.f6rOkeW;
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-1330846190);
        int i6 = i2 | (a9wpCYS2.HFMOOd6dn(ov6mvb) ? 4 : 2) | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(p3kFyK0g42) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 HFMOOd6dn2 = androidx.compose.animation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn2);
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
            if (a9wpCYS2.w1oFEcp8 || !efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            int i7 = 3;
            PoseTrack_SOH0xex.whjgU(clntcv2m.S9P2nrG1(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            a9wpCYS.rinpGNjq6(695387954);
            ArrayList krCyMP = BVWVeKmIb.krCyMP(ou8pz.wZgCypW, 3);
            int size = krCyMP.size();
            int Ads_i8 = 0;
            while (true) {
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (Ads_i8 < size) {
                    int UI_i9 = Ads_i8 + 1;
                    List list = (List) krCyMP.get(Ads_i8);
                    xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    boolean z3 = true;
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i7, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                    int i10 = i6;
                    int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi2);
                    }
                    Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH2, aeKBw8qF.ul9uLJUM, 527828452, list);
                    while (qLct9R1Ik2.hasNext()) {
                        ou8pz ou8pzVar2 = (ou8pz) qLct9R1Ik2.next();
                        ou8pzVar2.getClass();
                        int ordinal = ou8pzVar2.ordinal();
                        if (ordinal == 0) {
                            i5 = 4;
                            IALHzKX = clntcv2m.IALHzKX();
                        } else if (ordinal == z3) {
                            i5 = 4;
                            IALHzKX = clntcv2m.MRrS92BS();
                        } else if (ordinal == 2) {
                            i5 = 4;
                            IALHzKX = clntcv2m.QIEm9345();
                        } else if (ordinal != 3) {
                            i5 = 4;
                            if (ordinal == 4) {
                                IALHzKX = clntcv2m.l5YgV1();
                            } else {
                                if (ordinal != 5) {
                                    Analytics_hLre3N.ADIKda();
                                    return;
                                }
                                IALHzKX = clntcv2m.G1r4vC();
                            }
                        } else {
                            i5 = 4;
                            IALHzKX = clntcv2m.nATouEU();
                        }
                        String str = IALHzKX;
                        int i11 = i10;
                        boolean Ads_z4 = ou8pzVar == ou8pzVar2 ? z3 : false;
                        boolean l844Z2 = ((i11 & 14) == i5 ? z3 : false) | ((i11 & 7168) == 2048 ? z3 : false) | a9wpCYS.l844Z(ou8pzVar2.ordinal());
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (l844Z2 || NypfFTf == ss1Var) {
                            arrayList = krCyMP;
                            NypfFTf = new GLRender_p0i3W26S(7, dlg4i, ov6mvb, ou8pzVar2);
                            a9wpCYS.IlzY9q(NypfFTf);
                        } else {
                            arrayList = krCyMP;
                        }
                        f6rOkeW(0, a9wpCYS, (OeH2scV0n) NypfFTf, new LayoutWeightElement(1.0f, z3), str, Ads_z4);
                        z3 = z3;
                        size = size;
                        krCyMP = arrayList;
                        i10 = i11;
                    }
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.VqSO4Lt(z3);
                    Ads_i8 = UI_i9;
                    i6 = i10;
                    size = size;
                    i7 = 3;
                    krCyMP = krCyMP;
                } else {
                    int i12 = i6;
                    a9wpCYS.VqSO4Lt(false);
                    if (ou8pzVar == ou8pz.yzolvGg) {
                        a9wpCYS.rinpGNjq6(82796797);
                        float f = ov6mvb.whjgU;
                        boolean z5 = ((i12 & 7168) == 2048) | ((i12 & 14) == 4);
                        Object NypfFTf2 = a9wpCYS.NypfFTf();
                        if (z5 || NypfFTf2 == ss1Var) {
                            NypfFTf2 = new Graphics_LOUczobE(dlg4i, 11, ov6mvb);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        Ads_z = false;
                        ezDzCv6(f, (dLG4I) NypfFTf2, a9wpCYS, 0);
                    } else {
                        Ads_z = false;
                        a9wpCYS.rinpGNjq6(78714438);
                    }
                    a9wpCYS.VqSO4Lt(Ads_z);
                    p3kFyK0g42 = p3kFyK0g4;
                    if (p3kFyK0g4 != null) {
                        int i13 = p3kFyK0g42.AAWjF6fH;
                        Integer valueOf = Integer.valueOf(i13);
                        if (i13 <= 0) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            i3 = valueOf.intValue();
                            if (p3kFyK0g42 != null || (i4 = p3kFyK0g42.AAWjF6fH) == p3kFyK0g42.QVd7WzeM) {
                                a9wpCYS.rinpGNjq6(83293293);
                                oV6mVb ov6mvb2 = oV6mVb.ezDzCv6;
                                z2 = true;
                                PoseTrack_SOH0xex.whjgU(clntcv2m.vUB1r(EffectDef_VVuLd.LjzdkTaiR(i3)), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                a9wpCYS.rinpGNjq6(83080695);
                                PKZt48 udFZ2CUi = EffectDef_mkhcLAB.udFZ2CUi();
                                oV6mVb ov6mvb3 = oV6mVb.ezDzCv6;
                                EffectDef_ahYTF0COw.AAWjF6fH(udFZ2CUi, clntcv2m.EKl9N(EffectDef_VVuLd.LjzdkTaiR(i4)), XcKdE5p6S.JDp16, a9wpCYS, 384);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.VqSO4Lt(false);
                                z2 = true;
                            }
                            a9wpCYS2.VqSO4Lt(z2);
                        }
                    }
                    i3 = i;
                    if (p3kFyK0g42 != null) {
                    }
                    a9wpCYS.rinpGNjq6(83293293);
                    oV6mVb ov6mvb22 = oV6mVb.ezDzCv6;
                    z2 = true;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.vUB1r(EffectDef_VVuLd.LjzdkTaiR(i3)), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.VqSO4Lt(z2);
                }
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_p5pMSR(ov6mvb, i, p3kFyK0g42, dlg4i, i2, 11);
        }
    }

    public static void rinpGNjq6(int i, int[] iArr, int[] iArr2, boolean Ads_z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (i - i3) / (iArr.length + 1);
        if (Ads_z) {
            float f = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = Math.round(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f2 = length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f2);
            f2 += i7 + length;
            i2++;
            i6++;
        }
    }

    public static final W6rmK8c rj2oTU(Map map, Map map2, Map map3, xIoW1C xiow1c, ixiNe ixine, List list, List list2, boolean Ads_z, Map map4, long j, long j2, Map map5, wrznDVW wrzndvw, boolean z2) {
        wrznDVW wrzndvw2;
        ngElQn ngelqn;
        wrznDVW wrzndvw3;
        In7KqTJb yzolvGg2;
        if (z2) {
            ngelqn = AAWjF6fH(j, j2, xiow1c, ixine, wrzndvw, list2, map, map2, map4, map5, map3, Ads_z);
            wrzndvw2 = wrzndvw;
        } else {
            wrzndvw2 = wrzndvw;
            ngelqn = null;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
        String str = wrzndvw2.f6rOkeW;
        if (!(bR5hKZl9 instanceof WqvhZ9)) {
            wrznDVW wrzndvw4 = wrzndvw2;
            if (!z2 || (wrzndvw3 = (wrznDVW) map.get(str)) == null) {
                wrzndvw3 = wrzndvw4;
            }
            m9fuUr m9fuur = (m9fuUr) (z2 ? map2.get(str) : map3.get(str));
            if (m9fuur == null) {
                m9fuur = wrzndvw4.l844Z;
            }
            return EffectDef_p54LN8d.ABtCvv(wrzndvw3, m9fuur, xiow1c.f6rOkeW, xiow1c.whjgU, ixine, z2 ? list : list2, ngelqn);
        }
        float[] ETXmI2 = ETXmI(list2, Ads_z, map, map4, j, j2, map5, map3, xiow1c, ixine, str);
        if (ETXmI2 == null || (yzolvGg2 = yzolvGg(j, j2, xiow1c, ixine, wrzndvw2, list2, map2, map, map4, map5, map3, Ads_z)) == null) {
            return null;
        }
        float f = yzolvGg2.ezDzCv6;
        float f2 = yzolvGg2.whjgU;
        long whjgU2 = yzolvGg2.whjgU(ETXmI2[0], ETXmI2[1]);
        if (ngelqn != null) {
            whjgU2 = ngelqn.f6rOkeW(whjgU2);
        }
        GXIrryl0 gXIrryl0 = new GXIrryl0(whjgU2);
        long whjgU3 = yzolvGg2.whjgU(ETXmI2[2], ETXmI2[1]);
        if (ngelqn != null) {
            whjgU3 = ngelqn.f6rOkeW(whjgU3);
        }
        GXIrryl0 gXIrryl02 = new GXIrryl0(whjgU3);
        long whjgU4 = yzolvGg2.whjgU(ETXmI2[2], ETXmI2[3]);
        if (ngelqn != null) {
            whjgU4 = ngelqn.f6rOkeW(whjgU4);
        }
        GXIrryl0 gXIrryl03 = new GXIrryl0(whjgU4);
        long whjgU5 = yzolvGg2.whjgU(ETXmI2[0], ETXmI2[3]);
        if (ngelqn != null) {
            whjgU5 = ngelqn.f6rOkeW(whjgU5);
        }
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(gXIrryl0, gXIrryl02, gXIrryl03, new GXIrryl0(whjgU5));
        long whjgU6 = yzolvGg2.whjgU(f2, f);
        if (ngelqn != null) {
            whjgU6 = ngelqn.f6rOkeW(whjgU6);
        }
        return new W6rmK8c(w1oFEcp8, whjgU6, ETXmI2[2] - ETXmI2[0], ETXmI2[3] - ETXmI2[1], (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
    }

    public static final Object tGbU5au(Object obj) {
        return obj instanceof XVygzJb0X ? UI_s6jImW7A.QVd7WzeM(((XVygzJb0X) obj).f6rOkeW) : obj;
    }

    public static double[] tbvUv(double[] dArr) {
        dArr.getClass();
        return new double[]{dArr[0], dArr[3], dArr[6], dArr[1], dArr[4], dArr[7], dArr[2], dArr[5], dArr[8]};
    }

    public static boolean u7AVZt5(Float f, float f2) {
        return f != null && f.floatValue() == f2;
    }

    public static gmEdy1 udFZ2CUi(umLoksz umloksz, URTwCe9Pt uRTwCe9Pt, Pi26iq7t pi26iq7t, HZG6iE9 hZG6iE9, int i) {
        if ((i & 1) != 0) {
            uRTwCe9Pt = eNIMli.ADIKda;
        }
        if ((i & 2) != 0) {
            pi26iq7t = Pi26iq7t.ADIKda;
        }
        URTwCe9Pt u7AVZt52 = EffectDef_kg2B870dM.u7AVZt5(umloksz, uRTwCe9Pt);
        gmEdy1 apkvdpv = pi26iq7t == Pi26iq7t.AAWjF6fH ? new apkvdpV(u7AVZt52, hZG6iE9) : new gmEdy1(u7AVZt52, true);
        apkvdpv.nATouEU(pi26iq7t, apkvdpv, hZG6iE9);
        return apkvdpv;
    }

    public static final Float ul9uLJUM(String str) {
        Float YjE2wtb22 = HmzFimK.YjE2wtb2(T2AXuk0.vnhhF08tq(str, ',', '.'));
        if (YjE2wtb22 != null) {
            if (Math.abs(YjE2wtb22.floatValue()) > Float.MAX_VALUE) {
                YjE2wtb22 = null;
            }
            if (YjE2wtb22 != null) {
                float floatValue = YjE2wtb22.floatValue();
                oV6mVb ov6mvb = oV6mVb.ezDzCv6;
                return Float.valueOf(EffectDef_VVuLd.IexGxNR(floatValue) / 1000000.0f);
            }
        }
        return null;
    }

    public static final int v1apS(int i, vu2EyTO vu2eyto) {
        int i2 = vu2eyto.QVd7WzeM - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = vu2eyto.ADIKda;
            int i5 = ((zN406eJ0) objArr[i4]).f6rOkeW;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((zN406eJ0) objArr[i3]).f6rOkeW) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static LinkedHashMap vMWSEP5G(String str, List list, Map map) {
        list.getClass();
        str.getClass();
        map.getClass();
        LinkedHashSet JYycKj = JYycKj(str, list);
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = ((wrznDVW) it.next()).f6rOkeW;
            boolean Ads_z = true;
            if (!efpUr(str2, str) && (!JYycKj.contains(str2) || efpUr(map.get(str2), Boolean.FALSE))) {
                Ads_z = false;
            }
            linkedHashMap.put(str2, Boolean.valueOf(Ads_z));
        }
        return linkedHashMap;
    }

    public static double[] vm8bbaTX(double[] dArr, int i, int i2) {
        double[] dArr2 = new double[i2 * i2];
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = i3 * i2;
            for (int i5 = 0; i5 < i2; i5++) {
                double d = dArr[i4 + i5];
                if (d != 0.0d) {
                    for (int i6 = i5; i6 < i2; i6++) {
                        int i7 = (i5 * i2) + i6;
                        dArr2[i7] = (dArr[i4 + i6] * d) + dArr2[i7];
                    }
                }
            }
        }
        for (int Ads_i8 = 0; Ads_i8 < i2; Ads_i8++) {
            for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
                dArr2[(Ads_i8 * i2) + UI_i9] = dArr2[(UI_i9 * i2) + Ads_i8];
            }
        }
        WorkMgr_w0 krCyMP = krCyMP(dArr2, i2);
        int i10 = krCyMP.AAWjF6fH;
        double[] dArr3 = new double[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            dArr3[i11] = ((double[]) krCyMP.ETXmI)[i11 * i10];
        }
        return dArr3;
    }

    public static boolean vnhhF08tq(String str, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (T2AXuk0.HyZdy((String) obj, Je7HgT(str), true)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static double[] w1oFEcp8(double[] dArr) {
        double[] dArr2;
        double acos = Math.acos(EffectDef_p54LN8d.lfEweIeJ((((dArr[0] + dArr[4]) + dArr[8]) - 1.0d) / 2.0d, -1.0d, 1.0d));
        if (acos < 1.0E-9d) {
            return new double[]{(dArr[7] - dArr[5]) / 2.0d, (dArr[2] - dArr[6]) / 2.0d, (dArr[3] - dArr[1]) / 2.0d};
        }
        if (acos <= 3.141591653589793d) {
            double sin = acos / (Math.sin(acos) * 2.0d);
            return new double[]{(dArr[7] - dArr[5]) * sin, (dArr[2] - dArr[6]) * sin, (dArr[3] - dArr[1]) * sin};
        }
        double d = (dArr[0] + 1.0d) / 2.0d;
        if (d < 0.0d) {
            d = 0.0d;
        }
        double sqrt = Math.sqrt(d);
        double d2 = (dArr[4] + 1.0d) / 2.0d;
        if (d2 < 0.0d) {
            d2 = 0.0d;
        }
        double sqrt2 = Math.sqrt(d2);
        double d3 = (dArr[8] + 1.0d) / 2.0d;
        double sqrt3 = Math.sqrt(d3 >= 0.0d ? d3 : 0.0d);
        if (sqrt >= sqrt2 && sqrt >= sqrt3) {
            double d4 = 4.0d * sqrt;
            dArr2 = new double[]{sqrt, (dArr[1] + dArr[3]) / d4, (dArr[2] + dArr[6]) / d4};
        } else if (sqrt2 >= sqrt3) {
            double d5 = 4.0d * sqrt2;
            dArr2 = new double[]{(dArr[1] + dArr[3]) / d5, sqrt2, (dArr[5] + dArr[7]) / d5};
        } else {
            double d6 = 4.0d * sqrt3;
            dArr2 = new double[]{(dArr[2] + dArr[6]) / d6, (dArr[5] + dArr[7]) / d6, sqrt3};
        }
        double[] nRQYckxJL = nRQYckxJL(dArr2);
        return new double[]{nRQYckxJL[0] * acos, nRQYckxJL[1] * acos, nRQYckxJL[2] * acos};
    }

    public static boolean wDcZsq(double[] dArr, int i, double[] dArr2) {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 * i;
            int i4 = i3 + i2;
            double d = dArr[i4];
            for (int i5 = 0; i5 < i2; i5++) {
                double d2 = dArr[i3 + i5];
                d -= d2 * d2;
            }
            if (d <= 0.0d) {
                return false;
            }
            double sqrt = Math.sqrt(d);
            dArr[i4] = sqrt;
            int i6 = i2 + 1;
            for (int i7 = i6; i7 < i; i7++) {
                int Ads_i8 = i7 * i;
                int UI_i9 = Ads_i8 + i2;
                double d3 = dArr[UI_i9];
                for (int i10 = 0; i10 < i2; i10++) {
                    d3 -= dArr[Ads_i8 + i10] * dArr[i3 + i10];
                }
                dArr[UI_i9] = d3 / sqrt;
            }
            i2 = i6;
        }
        for (int i11 = 0; i11 < i; i11++) {
            int i12 = i11 * i;
            double d4 = dArr2[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                d4 -= dArr[i12 + i13] * dArr2[i13];
            }
            dArr2[i11] = d4 / dArr[i12 + i11];
        }
        for (int i14 = i - 1; -1 < i14; i14--) {
            double d5 = dArr2[i14];
            for (int i15 = i14 + 1; i15 < i; i15++) {
                d5 -= dArr[(i15 * i) + i14] * dArr2[i15];
            }
            dArr2[i14] = d5 / dArr[(i14 * i) + i14];
        }
        return true;
    }

    public static xlF9P6c5u wG8XtF(umLoksz umloksz, URTwCe9Pt uRTwCe9Pt, HZG6iE9 hZG6iE9, int i) {
        if ((i & 1) != 0) {
            uRTwCe9Pt = eNIMli.ADIKda;
        }
        xlF9P6c5u xlf9p6c5u = new xlF9P6c5u(EffectDef_kg2B870dM.u7AVZt5(umloksz, uRTwCe9Pt), true);
        xlf9p6c5u.nATouEU(Pi26iq7t.ADIKda, xlf9p6c5u, hZG6iE9);
        return xlf9p6c5u;
    }

    public static final DataModel_ghIqyIBc wZgCypW(long j, long j2, xIoW1C xiow1c, ixiNe ixine, jAL4kp1Rj jal4kp1rj, String str, LinkedHashMap linkedHashMap, List list, List list2, Map map, Map map2, Map map3, boolean Ads_z) {
        Object obj;
        int i = xiow1c.whjgU;
        int i2 = xiow1c.f6rOkeW;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null) {
            return null;
        }
        String str2 = wrzndvw.f6rOkeW;
        if (efpUr(jal4kp1rj.get(str2), Boolean.FALSE) || !pE6DD.wZgCypW(list, wrzndvw, j, j2, null)) {
            return null;
        }
        if (!(wrzndvw.ul9uLJUM instanceof WqvhZ9)) {
            wrznDVW wrzndvw2 = (wrznDVW) map.get(str2);
            if (wrzndvw2 == null) {
                wrzndvw2 = wrzndvw;
            }
            k2Ltq f6rOkeW2 = wrzndvw2.f6rOkeW();
            float whjgU2 = f6rOkeW2.whjgU();
            float f6rOkeW3 = f6rOkeW2.f6rOkeW();
            long floatToRawIntBits = (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW3) & 4294967295L);
            if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) <= TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) <= TimelineKeyframeEngine.ezDzCv6) {
                return null;
            }
            m9fuUr m9fuur = (m9fuUr) map2.get(str2);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            List u7AVZt52 = Graphics_yhKfRoIU.u7AVZt5(wrzndvw2, m9fuur, i2, i, ixine, list2, null);
            yuVIJjIt NypfFTf = EffectDef_gFtJR2g0.NypfFTf(u7AVZt52, null, new gGXc3OEx(floatToRawIntBits));
            ngElQn AAWjF6fH2 = AAWjF6fH(j, j2, xiow1c, ixine, wrzndvw, list, map, map2, jal4kp1rj, map3, linkedHashMap, Ads_z);
            if (NypfFTf == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(u7AVZt52, 10));
            Iterator it2 = u7AVZt52.iterator();
            while (it2.hasNext()) {
                long j3 = ((GXIrryl0) it2.next()).f6rOkeW;
                if (AAWjF6fH2 != null) {
                    j3 = AAWjF6fH2.f6rOkeW(j3);
                }
                arrayList.add(new GXIrryl0(j3));
            }
            yuVIJjIt NypfFTf2 = EffectDef_gFtJR2g0.NypfFTf(arrayList, Float.valueOf(NypfFTf.ezDzCv6), NypfFTf.ul9uLJUM);
            if (NypfFTf2 != null) {
                return new DataModel_ghIqyIBc(wrzndvw, NypfFTf2, new gGXc3OEx(floatToRawIntBits));
            }
            return null;
        }
        float f = i2;
        float f2 = i;
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
        In7KqTJb yzolvGg2 = yzolvGg(j, j2, xiow1c, ixine, wrzndvw, list, map2, map, jal4kp1rj, map3, linkedHashMap, Ads_z);
        if (yzolvGg2 == null) {
            return null;
        }
        float f3 = (-f) / 2.0f;
        float f4 = (-f2) / 2.0f;
        float f5 = f / 2.0f;
        float f6 = f2 / 2.0f;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new GXIrryl0((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32)));
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
        Iterator it3 = w1oFEcp8.iterator();
        while (it3.hasNext()) {
            long j4 = ((GXIrryl0) it3.next()).f6rOkeW;
            arrayList2.add(new GXIrryl0(yzolvGg2.whjgU(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)))));
        }
        yuVIJjIt NypfFTf3 = EffectDef_gFtJR2g0.NypfFTf(arrayList2, null, new gGXc3OEx(floatToRawIntBits2));
        ngElQn AAWjF6fH3 = AAWjF6fH(j, j2, xiow1c, ixine, wrzndvw, list, map, map2, jal4kp1rj, map3, linkedHashMap, Ads_z);
        if (NypfFTf3 == null) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            long j5 = ((GXIrryl0) obj2).f6rOkeW;
            if (AAWjF6fH3 != null) {
                j5 = AAWjF6fH3.f6rOkeW(j5);
            }
            arrayList3.add(new GXIrryl0(j5));
        }
        yuVIJjIt NypfFTf4 = EffectDef_gFtJR2g0.NypfFTf(arrayList3, Float.valueOf(NypfFTf3.ezDzCv6), NypfFTf3.ul9uLJUM);
        if (NypfFTf4 != null) {
            return new DataModel_ghIqyIBc(wrzndvw, NypfFTf4, new gGXc3OEx(floatToRawIntBits2));
        }
        return null;
    }

    public static aUIWPV whjgU(int i, int i2, cLucnww clucnww) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        cLucnww clucnww2 = cLucnww.ADIKda;
        if (i3 != 0) {
            clucnww = clucnww2;
        }
        if (i == -2) {
            if (clucnww != clucnww2) {
                return new u7kpCU(1, clucnww);
            }
            A9rhusi3U.f6rOkeW.getClass();
            return new aUIWPV(BJZW2.whjgU);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? clucnww == clucnww2 ? new aUIWPV(i) : new u7kpCU(i, clucnww) : new aUIWPV(Integer.MAX_VALUE) : clucnww == clucnww2 ? new aUIWPV(0) : new u7kpCU(1, clucnww);
        }
        if (clucnww == clucnww2) {
            return new u7kpCU(1, cLucnww.AAWjF6fH);
        }
        Analytics_hLre3N.wZgCypW("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static String y5Wb1RRUB(String str, ArrayList arrayList) {
        str.getClass();
        String Je7HgT = Je7HgT(str);
        if (Je7HgT.length() == 0) {
            Je7HgT = "Project";
        }
        if (vnhhF08tq(Je7HgT, arrayList)) {
            return Je7HgT;
        }
        for (int i = 2; i < 1000; i++) {
            String QVd7WzeM2 = x81uH1X.QVd7WzeM(Je7HgT, " (", i, ")");
            if (vnhhF08tq(QVd7WzeM2, arrayList)) {
                return QVd7WzeM2;
            }
        }
        return Je7HgT + " " + System.currentTimeMillis();
    }

    public static final In7KqTJb yzolvGg(long j, long j2, xIoW1C xiow1c, ixiNe ixine, wrznDVW wrzndvw, List list, Map map, Map map2, Map map3, Map map4, Map map5, boolean Ads_z) {
        String str = wrzndvw.f6rOkeW;
        float[] ETXmI2 = ETXmI(list, Ads_z, map2, map3, j, j2, map4, map5, xiow1c, ixine, str);
        if (ETXmI2 == null) {
            return null;
        }
        m9fuUr m9fuur = (m9fuUr) map.get(str);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        wrznDVW wrzndvw2 = (wrznDVW) map2.get(str);
        if (wrzndvw2 == null) {
            wrzndvw2 = wrzndvw;
        }
        ixiNe ixine2 = pE6DD.ezDzCv6(wrzndvw, list) ? ixine : ixiNe.ADIKda;
        float AAWjF6fH2 = pE6DD.AAWjF6fH(wrzndvw, ETXmI2, TimelineKeyframeEngine.ezDzCv6);
        float QVd7WzeM2 = pE6DD.QVd7WzeM(wrzndvw, ETXmI2, TimelineKeyframeEngine.ezDzCv6);
        float f = xiow1c.f6rOkeW;
        float f2 = xiow1c.whjgU;
        boolean z2 = true;
        if (!ADIKda(str, map2, Ads_z)) {
            z2 = pE6DD.ETXmI(wrzndvw2, m9fuur, !ixine2.equals(ixiNe.ADIKda));
        } else if (!wrzndvw2.ETXmI || (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6 && ixine2.equals(ixiNe.ADIKda))) {
            z2 = false;
        }
        m9fuur.getClass();
        ixine2.getClass();
        if (z2) {
            return new In7KqTJb(m9fuur, AAWjF6fH2, QVd7WzeM2, new iAFHV(new float[4], new float[4], Graphics_yhKfRoIU.Je7HgT(AAWjF6fH2, QVd7WzeM2, m9fuur, Graphics_yhKfRoIU.vMWSEP5G(f, f2, ixine2)), new In7KqTJb(m9fuur, AAWjF6fH2, QVd7WzeM2, null), f, f2, 0));
        }
        return new In7KqTJb(m9fuur, AAWjF6fH2, QVd7WzeM2, null);
    }
}
