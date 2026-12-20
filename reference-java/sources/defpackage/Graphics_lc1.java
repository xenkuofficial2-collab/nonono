package defpackage;

import android.content.res.TypedArray;
import android.graphics.DashPathEffect;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.alluka.keyflawx.style.LayerStyleComposeBridge;
import com.eureka.keytools.R;
import java.Ads_io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Graphics_lc1 implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static final float ADIKda = 0.38f;

    public static boolean AAWjF6fH(List list, boolean Ads_z) {
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                if (JmgJQgjg.HFMOOd6dn(xke4AdRM.f6rOkeW)) {
                    return false;
                }
            }
        }
        if (list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it2.next()).f6rOkeW, "camera_shake")) {
                if (rj2oTU(list)) {
                    return false;
                }
                if (!Ads_z && !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Xke4AdRM xke4AdRM2 = (Xke4AdRM) it3.next();
                        if (EffectDef_kpF3wsvz.efpUr(xke4AdRM2.f6rOkeW, "twitch")) {
                            int i = jwkh1hh6.f6rOkeW;
                            if (jwkh1hh6.ezDzCv6(xke4AdRM2.whjgU)) {
                                return false;
                            }
                        }
                    }
                }
                if (list.isEmpty()) {
                    return true;
                }
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    Xke4AdRM xke4AdRM3 = (Xke4AdRM) it4.next();
                    xke4AdRM3.getClass();
                    String str = xke4AdRM3.f6rOkeW;
                    str.getClass();
                    if ((!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis")) {
                        if (str.equals("twitch")) {
                            List list2 = rU4Rk7QB.f6rOkeW;
                            if (!rU4Rk7QB.f6rOkeW(xke4AdRM3.whjgU)) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                    if (!str.equals("camera_shake")) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean ETXmI(Xke4AdRM xke4AdRM) {
        JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
        if (JmgJQgjg.HFMOOd6dn(xke4AdRM.f6rOkeW)) {
            return false;
        }
        List list = EffectDef_X5eGk7w.f6rOkeW;
        ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
        return whjgU != null && whjgU.whjgU();
    }

    public static List HFMOOd6dn(List list, L5V0TO3 l5v0to3, float f) {
        if (list.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        float f2 = l5v0to3.ul9uLJUM;
        if (f2 < TimelineKeyframeEngine.ezDzCv6) {
            f2 = 0.0f;
        }
        float f3 = f2 * f;
        int i = S1vDL3f8.f6rOkeW[l5v0to3.ezDzCv6.ordinal()];
        if (i == 1) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lZTiP3z lztip3z = (lZTiP3z) it.next();
                float f4 = 0.4f * f3;
                arrayList.add(new G47j96X(lztip3z.f6rOkeW - f3, lztip3z.whjgU - f4, lztip3z.ezDzCv6 + f3, lztip3z.ul9uLJUM + f4));
            }
            return arrayList;
        }
        if (i != 2) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f5 = ((lZTiP3z) it2.next()).f6rOkeW;
        while (it2.hasNext()) {
            f5 = Math.min(f5, ((lZTiP3z) it2.next()).f6rOkeW);
        }
        float f6 = 1.4f * f3;
        float UI_f7 = f5 - f6;
        Iterator it3 = list.iterator();
        if (!it3.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f8 = ((lZTiP3z) it3.next()).whjgU;
        while (it3.hasNext()) {
            f8 = Math.min(f8, ((lZTiP3z) it3.next()).whjgU);
        }
        float Ads_f9 = f8 - f3;
        Iterator it4 = list.iterator();
        if (!it4.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f10 = ((lZTiP3z) it4.next()).ezDzCv6;
        while (it4.hasNext()) {
            f10 = Math.max(f10, ((lZTiP3z) it4.next()).ezDzCv6);
        }
        float f11 = f10 + f6;
        Iterator it5 = list.iterator();
        if (!it5.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f12 = ((lZTiP3z) it5.next()).ul9uLJUM;
        while (it5.hasNext()) {
            f12 = Math.max(f12, ((lZTiP3z) it5.next()).ul9uLJUM);
        }
        return Timeline_xc1.LjzdkTaiR(new G47j96X(UI_f7, Ads_f9, f11, f12 + f3));
    }

    public static long IexGxNR(byte Ads_b, byte b2) {
        int i;
        int i2 = Ads_b & 255;
        int i3 = Ads_b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << UI_r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << UI_r6);
    }

    public static void JDp16(Bundle bundle, String str, String str2, boolean Ads_z) {
        if (!Ads_z || str2 == null) {
            return;
        }
        bundle.putString(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005d, code lost:
    
        if (defpackage.rU4Rk7QB.f6rOkeW(r4) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r2 <= 1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList K9OlLG(List list, int i) {
        boolean Ads_z;
        ObpsH whjgU;
        int i2;
        int i3;
        long j;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (Object obj : list) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) obj;
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            String str = xke4AdRM.f6rOkeW;
            Map map = xke4AdRM.whjgU;
            ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str);
            if (whjgU2 != null) {
                str.getClass();
                if ((!str.equals("camera_shake") && Timeline_an1.jFnKp(str)) || str.equals("stretch_axis") || ((whjgU = EffectDef_X5eGk7w.whjgU(str)) != null && (whjgU.O6GpiiET != null || whjgU.v1apS != null))) {
                    if (str.equals("twitch")) {
                        List list3 = rU4Rk7QB.f6rOkeW;
                    }
                    Ads_z = true;
                    if (str.equals("transform")) {
                        Float f = (Float) map.get("sampling");
                        if ((f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) >= 0.5f) {
                            i2 = 9;
                            long j2 = i;
                            i3 = whjgU2.LjzdkTaiR;
                            if (i3 < 1) {
                                i3 = 1;
                            }
                            j = j2 * i3 * i2;
                            if (j > 129) {
                                j = 129;
                            }
                            i = (int) j;
                            if (!whjgU2.K9OlLG.isEmpty()) {
                                i4++;
                            }
                            if (i <= 128) {
                            }
                        }
                    }
                    i2 = 1;
                    long j22 = i;
                    i3 = whjgU2.LjzdkTaiR;
                    if (i3 < 1) {
                    }
                    j = j22 * i3 * i2;
                    if (j > 129) {
                    }
                    i = (int) j;
                    if (!whjgU2.K9OlLG.isEmpty()) {
                    }
                    if (i <= 128) {
                    }
                }
            }
            Ads_z = false;
            if (!Ads_z) {
                break;
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static OEaAD LjzdkTaiR(List list, L5V0TO3 l5v0to3, float f) {
        if (list.isEmpty()) {
            return null;
        }
        float f2 = l5v0to3.l844Z;
        if (f2 < TimelineKeyframeEngine.ezDzCv6) {
            f2 = 0.0f;
        }
        float f3 = f2 * f;
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        f6rOkeW.LyrUgTu(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            G47j96X g47j96X = (G47j96X) it.next();
            float f4 = g47j96X.ezDzCv6 - g47j96X.f6rOkeW;
            if (f4 > TimelineKeyframeEngine.ezDzCv6) {
                float f5 = g47j96X.ul9uLJUM - g47j96X.whjgU;
                if (f5 > TimelineKeyframeEngine.ezDzCv6) {
                    float min = Math.min(f3, Math.min(f4 / 2.0f, f5 / 2.0f));
                    if (min < TimelineKeyframeEngine.ezDzCv6) {
                        min = 0.0f;
                    }
                    long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(min) & 4294967295L);
                    OEaAD.ul9uLJUM(f6rOkeW, PoseTrack_qaKvrPKX.ul9uLJUM(g47j96X.f6rOkeW, g47j96X.whjgU, g47j96X.ezDzCv6, g47j96X.ul9uLJUM, Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))));
                }
            }
        }
        return f6rOkeW;
    }

    public static String LyrUgTu(int i) {
        return lwH0w.pCMOplmOO(i, "fold");
    }

    public static void Nz1TwXGk(String str, Bundle bundle, String str2) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static /* synthetic */ void O6GpiiET(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            v1apS((ExecutorService) autoCloseable);
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
            return;
        }
        if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
        } else if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
        } else {
            Analytics_hLre3N.whjgU();
        }
    }

    public static ArrayList QVd7WzeM(List list, dLG4I dlg4i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
                List list2 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                if (whjgU == null) {
                    break;
                }
                if (whjgU.O6GpiiET == null && whjgU.v1apS == null) {
                    String str = xke4AdRM.f6rOkeW;
                    str.getClass();
                    if ((str.equals("camera_shake") || !Timeline_an1.jFnKp(str)) && !str.equals("stretch_axis")) {
                        break;
                    }
                    if (str.equals("twitch")) {
                        List list3 = rU4Rk7QB.f6rOkeW;
                        if (rU4Rk7QB.f6rOkeW(xke4AdRM.whjgU)) {
                            break;
                        }
                    }
                    arrayList2.add(xke4AdRM);
                } else {
                    boolean Ads_z = true;
                    if (!arrayList2.isEmpty()) {
                        float[] fArr = (float[]) dlg4i.invoke(arrayList2);
                        if (fArr == null) {
                            Ads_z = false;
                        } else {
                            arrayList.add(new EMCXCea(fArr));
                            arrayList2 = new ArrayList();
                        }
                    }
                    if (!Ads_z) {
                        break;
                    }
                    arrayList.add(new wZSTQrWb(whjgU, xke4AdRM, null));
                }
            } else {
                if (arrayList2.isEmpty()) {
                    return arrayList;
                }
                float[] fArr2 = (float[]) dlg4i.invoke(arrayList2);
                if (fArr2 != null) {
                    arrayList.add(new EMCXCea(fArr2));
                    new ArrayList();
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static String UgSSdblux(String str) {
        String udFZ2CUi = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str, "texture2D(uWideSource,", "foldWideRead(uWideSource,"), "sampleOrNothing(uWideSource,", "foldWideRead(uWideSource,"), "texture2D(uTexture,", "foldScratchRead(uTexture,"), "texture2D(uOriginal,", "foldScratchRead(uOriginal,");
        boolean UhKhm3qDn = FrFCZD.UhKhm3qDn(udFZ2CUi, "vec4 cubicRead(", false);
        String concat = (UhKhm3qDn ? "" : "\n        vec4 cubicTap(sampler2D tex, vec2 uv) {\n            vec2 inside = step(vec2(0.0), uv) * step(uv, vec2(1.0));\n            return texture2D(tex, uv) * (inside.x * inside.y);\n        }\n        // Catmull-Rom: the positive middle pair shares one bilinear fetch; the\n        // negative outer lobes stay separate. Three groups per axis = nine taps.\n        vec4 cubicWeights(float f) {\n            float f2 = f*f;\n            float f3 = f2*f;\n            return vec4(-0.5*f+f2-0.5*f3, 1.0-2.5*f2+1.5*f3,\n                0.5*f+2.0*f2-1.5*f3, -0.5*f2+0.5*f3);\n        }\n        vec4 cubicRead(sampler2D tex, vec2 uv, vec2 texel) {\n            vec2 inUv = step(vec2(0.0), uv) * step(uv, vec2(1.0));\n            vec2 p = uv / texel - 0.5;\n            vec2 Ads_b = floor(p);\n            vec4 Ads_wx = cubicWeights(fract(p.x));\n            vec4 wy = cubicWeights(fract(p.y));\n            vec3 gx = vec3(Ads_wx.x, Ads_wx.y+Ads_wx.Ads_z, Ads_wx.w);\n            vec3 gy = vec3(wy.x, wy.y+wy.Ads_z, wy.w);\n            vec3 xs = vec3(Ads_b.x-0.5, Ads_b.x+0.5+Ads_wx.Ads_z/gx.y, Ads_b.x+2.5)*texel.x;\n            vec3 UI_ys = vec3(Ads_b.y-0.5, Ads_b.y+0.5+wy.Ads_z/gy.y, Ads_b.y+2.5)*texel.y;\n            vec4 c = vec4(0.0);\n            for (int y=0; y<3; y++) {\n                for (int x=0; x<3; x++) {\n                    c += cubicTap(tex, vec2(xs[x], UI_ys[y])) * gx[x]*gy[y];\n                }\n            }\n            c.a = clamp(c.a, 0.0, 1.0);\n            c.rgb = clamp(c.rgb, vec3(0.0), vec3(c.a));\n            return c * (inUv.x * inUv.y);\n        }\n    ").concat("\n            uniform vec2 uFoldTexelSize;\n            uniform vec2 uFoldWideTexelSize;\n            vec4 foldScratchRead(sampler2D tex, vec2 uv) { return cubicRead(tex, uv, uFoldTexelSize); }\n            vec4 foldWideRead(sampler2D tex, vec2 uv) { return cubicRead(tex, uv, uFoldWideTexelSize); }\n        ");
        int oi1me3gJ = FrFCZD.oi1me3gJ(udFZ2CUi, "uniform ", 0, false, 6);
        if (oi1me3gJ < 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (!UhKhm3qDn) {
            return v9PYFr2V.ETXmI(udFZ2CUi.substring(0, oi1me3gJ), concat, udFZ2CUi.substring(oi1me3gJ));
        }
        int oi1me3gJ2 = FrFCZD.oi1me3gJ(udFZ2CUi, "vec4 cubicTap(", 0, false, 6);
        int oi1me3gJ3 = FrFCZD.oi1me3gJ(udFZ2CUi, "vec4 transformReadLocal", oi1me3gJ2, false, 4);
        String substring = udFZ2CUi.substring(oi1me3gJ2, oi1me3gJ3);
        String obj = FrFCZD.bZnQgG(oi1me3gJ2, oi1me3gJ3, udFZ2CUi).toString();
        return cJndfciT.VqSO4Lt(obj.substring(0, oi1me3gJ), substring, concat, obj.substring(oi1me3gJ));
    }

    public static final eXpGV3HnN VqSO4Lt(WorkMgr_JfxwV jfxwV) {
        jfxwV.getClass();
        return new eXpGV3HnN(jfxwV.f6rOkeW, jfxwV.rGxYDgGQl);
    }

    public static void YjE2wtb2(gm1 gm1Var, sl1 sl1Var) {
        dm1 dm1Var = gm1Var.ADIKda;
        if (sl1Var == null || (sl1Var instanceof tl1)) {
            if (gm1Var.VqSO4Lt != null) {
                gm1Var.ezDzCv6();
            }
            gm1Var.HFMOOd6dn();
            dm1Var.write("null");
            return;
        }
        if (sl1Var instanceof wl1) {
            wl1 pCMOplmOO = sl1Var.pCMOplmOO();
            Serializable serializable = pCMOplmOO.ADIKda;
            if (!(serializable instanceof Number)) {
                if (serializable instanceof Boolean) {
                    boolean booleanValue = ((Boolean) serializable).booleanValue();
                    gm1Var.ezDzCv6();
                    gm1Var.HFMOOd6dn();
                    dm1Var.write(true != booleanValue ? "false" : "true");
                    return;
                }
                String l844Z = pCMOplmOO.l844Z();
                if (l844Z != null) {
                    gm1Var.ezDzCv6();
                    gm1Var.HFMOOd6dn();
                    gm1Var.ul9uLJUM(l844Z);
                    return;
                } else {
                    if (gm1Var.VqSO4Lt != null) {
                        gm1Var.ezDzCv6();
                    }
                    gm1Var.HFMOOd6dn();
                    dm1Var.write("null");
                    return;
                }
            }
            Number ETXmI = pCMOplmOO.ETXmI();
            gm1Var.ezDzCv6();
            String obj = ETXmI.toString();
            Class<?> cls = ETXmI.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
                if (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN")) {
                    if (gm1Var.K9OlLG != 1) {
                        Analytics_hLre3N.wZgCypW("Numeric values must be finite, but was ".concat(obj));
                        return;
                    }
                } else if (cls != Float.class && cls != Double.class && !gm1.qLct9R1Ik.matcher(obj).matches()) {
                    String valueOf = String.valueOf(cls);
                    Analytics_hLre3N.wZgCypW(x81uH1X.wZgCypW(new StringBuilder(valueOf.length() + 47 + obj.length()), "String created by ", valueOf, " Net_is not a valid JSON number: ", obj));
                    return;
                }
            }
            gm1Var.HFMOOd6dn();
            dm1Var.append((CharSequence) obj);
            return;
        }
        if (sl1Var instanceof rl1) {
            gm1Var.ezDzCv6();
            gm1Var.HFMOOd6dn();
            int i = gm1Var.QVd7WzeM;
            int[] iArr = gm1Var.AAWjF6fH;
            if (i == iArr.length) {
                gm1Var.AAWjF6fH = Arrays.copyOf(iArr, i + i);
            }
            int[] iArr2 = gm1Var.AAWjF6fH;
            int i2 = gm1Var.QVd7WzeM;
            gm1Var.QVd7WzeM = i2 + 1;
            iArr2[i2] = 1;
            dm1Var.write(91);
            ArrayList arrayList = ((rl1) sl1Var).ADIKda;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                YjE2wtb2(gm1Var, (sl1) obj2);
            }
            gm1Var.f6rOkeW(1, 2, ']');
            return;
        }
        if (!(sl1Var instanceof ul1)) {
            Analytics_hLre3N.wZgCypW("Couldn't write ".concat(String.valueOf(sl1Var.getClass())));
            return;
        }
        gm1Var.ezDzCv6();
        gm1Var.HFMOOd6dn();
        int i4 = gm1Var.QVd7WzeM;
        int[] iArr3 = gm1Var.AAWjF6fH;
        if (i4 == iArr3.length) {
            gm1Var.AAWjF6fH = Arrays.copyOf(iArr3, i4 + i4);
        }
        int[] iArr4 = gm1Var.AAWjF6fH;
        int i5 = gm1Var.QVd7WzeM;
        gm1Var.QVd7WzeM = i5 + 1;
        iArr4[i5] = 3;
        dm1Var.write(Token.FOR);
        Iterator it = ((zl1) sl1Var.UgSSdblux().ADIKda.entrySet()).iterator();
        while (((yl1) it).hasNext()) {
            am1 f6rOkeW = ((yl1) it).f6rOkeW();
            String str = (String) f6rOkeW.getKey();
            Objects.requireNonNull(str, "name == null");
            if (gm1Var.VqSO4Lt != null) {
                Analytics_xd5R7wH.UgSSdblux("Already wrote a name, expecting a value.");
                return;
            }
            int whjgU = gm1Var.whjgU();
            if (whjgU != 3 && whjgU != 5) {
                Analytics_xd5R7wH.UgSSdblux("Please begin an object before writing a name.");
                return;
            } else {
                gm1Var.VqSO4Lt = str;
                YjE2wtb2(gm1Var, (sl1) f6rOkeW.getValue());
            }
        }
        gm1Var.f6rOkeW(3, 5, '}');
    }

    public static ArrayList efpUr(byte[] bArr) {
        long j = ((bArr[11] & 255) << 8) | (bArr[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((j * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0423  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final dqe5KkZ dqe5kkz, ArrayList arrayList, Object obj, dLG4I dlg4i, long j, long j2, final dLG4I dlg4i2, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        bcOBOeMNL bcoboemnl;
        ss1 ss1Var;
        ArrayList arrayList2;
        Object obj2;
        Object obj3;
        Ag92vGOx1 ag92vGOx1;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        long j3;
        bcOBOeMNL bcoboemnl2;
        ss1 ss1Var2;
        int hashCode;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        long j4;
        Object NypfFTf;
        bcOBOeMNL bcoboemnl3;
        int hashCode2;
        Object obj4;
        Object obj5;
        ArrayList arrayList3;
        a9wpCYS.tGbU5au(1315576452);
        int i2 = i | (a9wpCYS.ADIKda(dqe5kkz) ? 4 : 2) | (a9wpCYS.ADIKda(arrayList) ? 32 : 16) | (a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dlg4i2) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 4793491) != 4793490)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            ss1 ss1Var3 = FIgRr.f6rOkeW;
            if (NypfFTf2 == ss1Var3) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf2;
            if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                ArrayList arrayList4 = BF09FfRF7.f6rOkeW;
                String f6rOkeW = BF09FfRF7.f6rOkeW(TjRrM3.WIDTH);
                String f6rOkeW2 = BF09FfRF7.f6rOkeW(TjRrM3.HEIGHT);
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        bcoboemnl = bcoboemnl4;
                        obj4 = null;
                        break;
                    }
                    obj4 = arrayList.get(i3);
                    i3++;
                    bcoboemnl = bcoboemnl4;
                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj4).getKey(), f6rOkeW)) {
                        break;
                    } else {
                        bcoboemnl4 = bcoboemnl;
                    }
                }
                DzgBfVgY dzgBfVgY = (DzgBfVgY) obj4;
                if (dzgBfVgY == null) {
                    ss1Var = ss1Var3;
                } else {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            ss1Var = ss1Var3;
                            obj5 = null;
                            break;
                        }
                        obj5 = arrayList.get(i4);
                        i4++;
                        ss1Var = ss1Var3;
                        if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj5).getKey(), f6rOkeW2)) {
                            break;
                        } else {
                            ss1Var3 = ss1Var;
                        }
                    }
                    DzgBfVgY dzgBfVgY2 = (DzgBfVgY) obj5;
                    if (dzgBfVgY2 != null) {
                        arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj6 = arrayList.get(i5);
                            int i6 = i5 + 1;
                            DzgBfVgY dzgBfVgY3 = (DzgBfVgY) obj6;
                            Object key = dzgBfVgY3.getKey();
                            arrayList3.add(EffectDef_kpF3wsvz.efpUr(key, f6rOkeW) ? new TK4wUYi2(dzgBfVgY, dzgBfVgY2) : EffectDef_kpF3wsvz.efpUr(key, f6rOkeW2) ? new TK4wUYi2(dzgBfVgY2, dzgBfVgY) : dzgBfVgY3);
                            i5 = i6;
                        }
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList;
                arrayList2 = arrayList3;
            } else {
                bcoboemnl = bcoboemnl4;
                ss1Var = ss1Var3;
                arrayList2 = arrayList;
            }
            int size4 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size4) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i7);
                i7++;
                Object key2 = ((DzgBfVgY) obj2).getKey();
                ArrayList arrayList5 = BF09FfRF7.f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(key2, BF09FfRF7.f6rOkeW(TjRrM3.WIDTH))) {
                    break;
                }
            }
            DzgBfVgY dzgBfVgY4 = (DzgBfVgY) obj2;
            int size5 = arrayList.size();
            int Ads_i8 = 0;
            while (true) {
                if (Ads_i8 >= size5) {
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(Ads_i8);
                Ads_i8++;
                Object key3 = ((DzgBfVgY) obj3).getKey();
                ArrayList arrayList6 = BF09FfRF7.f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(key3, BF09FfRF7.f6rOkeW(TjRrM3.HEIGHT))) {
                    break;
                }
            }
            DzgBfVgY dzgBfVgY5 = (DzgBfVgY) obj3;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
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
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            ArrayList arrayList7 = arrayList2;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi5);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH);
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx12, 44.0f), kw71SC.whjgU(8.0f));
            long j5 = XcKdE5p6S.wZgCypW;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(kYyJL6z, j5, tkgrjv);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH2);
            xxxBs8 wZgCypW = K1RHrz.wZgCypW(ag92vGOx12, 44.0f);
            p6aM5 p6am5 = dqe5kkz.yzolvGg;
            yToyNaXI ytoynaxi = dqe5kkz.f6rOkeW;
            if (p6am5 != null) {
                if (!p6am5.f6rOkeW) {
                    p6am5 = null;
                }
                if (p6am5 != null) {
                    ag92vGOx1 = ag92vGOx12;
                    b4nhmkOZi = b4nhmkOZi4;
                    j3 = p6am5.ezDzCv6;
                    bcoboemnl2 = bcoboemnl;
                    ss1Var2 = ss1Var;
                    PoseTrack_rd08e8Krg.f6rOkeW(dqe5kkz, wZgCypW, Timeline_an1.ezDzCv6(j3 | 4278190080L), a9wpCYS, (i2 & 14) | 48);
                    a9wpCYS.VqSO4Lt(true);
                    uTZMx f6rOkeW4 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
                    hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, yzolvGg3);
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
                    PoseTrack_SOH0xex.whjgU(ytoynaxi.f6rOkeW(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                    String ADIKda2 = v9PYFr2V.ADIKda(" × ", dzgBfVgY4 == null ? dzgBfVgY4.ETXmI(j) : ModelVideoImportPipeline.JYycKj(dqe5kkz.l844Z), " px", dzgBfVgY5 == null ? dzgBfVgY5.ETXmI(j) : ModelVideoImportPipeline.JYycKj(dqe5kkz.UgSSdblux));
                    long j6 = XcKdE5p6S.nxY6Wnl;
                    PoseTrack_SOH0xex.whjgU(ADIKda2, null, j6, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS.VqSO4Lt(true);
                    wu3fxQOM.f6rOkeW(new LayoutWeightElement(1.0f, true), a9wpCYS, 0);
                    xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 32.0f), kw71SC.whjgU(8.0f));
                    if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                        b4nhmkOZi2 = b4nhmkOZi3;
                        j4 = XcKdE5p6S.qLct9R1Ik;
                    } else {
                        b4nhmkOZi2 = b4nhmkOZi3;
                        j4 = Timeline_an1.HyZdy(0.3f, XcKdE5p6S.qLct9R1Ik, XcKdE5p6S.LjzdkTaiR);
                    }
                    xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(kYyJL6z2, j4, tkgrjv);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf != ss1Var2) {
                        bcoboemnl3 = bcoboemnl2;
                        NypfFTf = new WLwdfdEN(bcoboemnl3, 21);
                        a9wpCYS.IlzY9q(NypfFTf);
                    } else {
                        bcoboemnl3 = bcoboemnl2;
                    }
                    xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, yzolvGg4);
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH4);
                    PKZt48 JDp16 = !((Boolean) bcoboemnl3.getValue()).booleanValue() ? Timeline_lEaEuxc.JDp16() : ModelVideoImportPipeline.udFZ2CUi();
                    String wIIV3aQIC = clntcv2m.wIIV3aQIC();
                    if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                        j6 = XcKdE5p6S.LjzdkTaiR;
                    }
                    PoseTrack_kDhNd.f6rOkeW(JDp16, wIIV3aQIC, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j6, a9wpCYS, 384, 0);
                    a9wpCYS.VqSO4Lt(true);
                    a9wpCYS.VqSO4Lt(true);
                    Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rGxYDgGQl, a9wpCYS, 384, 3);
                    final boolean Ads_z = ytoynaxi == yToyNaXI.LINE;
                    final boolean z2 = (dqe5kkz.ezDzCv6 >>> 24) == 0;
                    int UI_i9 = i2 >> 3;
                    EffectDef_rFNUJbAal.ul9uLJUM(arrayList7, obj, dlg4i, j, j2, null, 0, EffectDef_ahYTF0COw.ABtCvv(1383640933, new GDlMcAC() { // from class: Rii7yv
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj7, Object obj8, Object obj9) {
                            String str = (String) obj7;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj8;
                            int intValue = ((Integer) obj9).intValue();
                            str.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= a9wpCYS2.HFMOOd6dn(str) ? 4 : 2;
                            }
                            if (!a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                a9wpCYS2.VIhQS3();
                            } else if (str.equals(clnTCv2M.this.NE6sl2Ec()) && Ads_z) {
                                a9wpCYS2.rinpGNjq6(1245977071);
                                dqe5KkZ dqe5kkz2 = dqe5kkz;
                                OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                                boolean z3 = z2;
                                EffectDef_a21.efpUr(str, z3, dlg4i2, EffectDef_ahYTF0COw.ABtCvv(1085396882, new PoseTrack_aDsHfHm5X(dqe5kkz2, oeH2scV0n2, z3, 8), a9wpCYS2), a9wpCYS2, (intValue & 14) | 3072, 0);
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                a9wpCYS2.rinpGNjq6(1246490090);
                                Graphics_lc1.whjgU(str, a9wpCYS2, intValue & 14);
                                a9wpCYS2.VqSO4Lt(false);
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS), a9wpCYS, (UI_i9 & Token.DOT) | 12582912 | (UI_i9 & 896) | (UI_i9 & 7168) | (UI_i9 & 57344), 96);
                    LayerStyleComposeBridge.renderShapeStyleSection(j, a9wpCYS, 0);
                }
            }
            ag92vGOx1 = ag92vGOx12;
            b4nhmkOZi = b4nhmkOZi4;
            j3 = dqe5kkz.whjgU;
            bcoboemnl2 = bcoboemnl;
            ss1Var2 = ss1Var;
            PoseTrack_rd08e8Krg.f6rOkeW(dqe5kkz, wZgCypW, Timeline_an1.ezDzCv6(j3 | 4278190080L), a9wpCYS, (i2 & 14) | 48);
            a9wpCYS.VqSO4Lt(true);
            uTZMx f6rOkeW42 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg32 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW42);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, yzolvGg32);
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH32);
            PoseTrack_B4nhmkOZi b4nhmkOZi72 = b4nhmkOZi;
            PoseTrack_SOH0xex.whjgU(ytoynaxi.f6rOkeW(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            String ADIKda22 = v9PYFr2V.ADIKda(" × ", dzgBfVgY4 == null ? dzgBfVgY4.ETXmI(j) : ModelVideoImportPipeline.JYycKj(dqe5kkz.l844Z), " px", dzgBfVgY5 == null ? dzgBfVgY5.ETXmI(j) : ModelVideoImportPipeline.JYycKj(dqe5kkz.UgSSdblux));
            long j62 = XcKdE5p6S.nxY6Wnl;
            PoseTrack_SOH0xex.whjgU(ADIKda22, null, j62, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS.VqSO4Lt(true);
            wu3fxQOM.f6rOkeW(new LayoutWeightElement(1.0f, true), a9wpCYS, 0);
            xxxBs8 kYyJL6z22 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 32.0f), kw71SC.whjgU(8.0f));
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
            }
            xxxBs8 whjgU22 = MediaCodec_X5PRUel.whjgU(kYyJL6z22, j4, tkgrjv);
            NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf != ss1Var2) {
            }
            xxxBs8 HFMOOd6dn2 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU22, false, null, null, (OeH2scV0n) NypfFTf, 15);
            BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg42 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH42 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, ul9uLJUM22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi72, yzolvGg42);
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH42);
            PKZt48 JDp162 = !((Boolean) bcoboemnl3.getValue()).booleanValue() ? Timeline_lEaEuxc.JDp16() : ModelVideoImportPipeline.udFZ2CUi();
            String wIIV3aQIC2 = clntcv2m.wIIV3aQIC();
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
            }
            PoseTrack_kDhNd.f6rOkeW(JDp162, wIIV3aQIC2, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j62, a9wpCYS, 384, 0);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
            Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rGxYDgGQl, a9wpCYS, 384, 3);
            if (ytoynaxi == yToyNaXI.LINE) {
            }
            if ((dqe5kkz.ezDzCv6 >>> 24) == 0) {
            }
            int i92 = i2 >> 3;
            EffectDef_rFNUJbAal.ul9uLJUM(arrayList7, obj, dlg4i, j, j2, null, 0, EffectDef_ahYTF0COw.ABtCvv(1383640933, new GDlMcAC() { // from class: Rii7yv
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj7, Object obj8, Object obj9) {
                    String str = (String) obj7;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj8;
                    int intValue = ((Integer) obj9).intValue();
                    str.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(str) ? 4 : 2;
                    }
                    if (!a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        a9wpCYS2.VIhQS3();
                    } else if (str.equals(clnTCv2M.this.NE6sl2Ec()) && Ads_z) {
                        a9wpCYS2.rinpGNjq6(1245977071);
                        dqe5KkZ dqe5kkz2 = dqe5kkz;
                        OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                        boolean z3 = z2;
                        EffectDef_a21.efpUr(str, z3, dlg4i2, EffectDef_ahYTF0COw.ABtCvv(1085396882, new PoseTrack_aDsHfHm5X(dqe5kkz2, oeH2scV0n2, z3, 8), a9wpCYS2), a9wpCYS2, (intValue & 14) | 3072, 0);
                        a9wpCYS2.VqSO4Lt(false);
                    } else {
                        a9wpCYS2.rinpGNjq6(1246490090);
                        Graphics_lc1.whjgU(str, a9wpCYS2, intValue & 14);
                        a9wpCYS2.VqSO4Lt(false);
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, (i92 & Token.DOT) | 12582912 | (i92 & 896) | (i92 & 7168) | (i92 & 57344), 96);
            LayerStyleComposeBridge.renderShapeStyleSection(j, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NmmMZ(dqe5kkz, arrayList, obj, dlg4i, j, j2, dlg4i2, oeH2scV0n, i, 2);
        }
    }

    public static void j8bBm6Bc(Bundle bundle, String str, boolean Ads_z, boolean z2) {
        if (z2) {
            bundle.putBoolean(str, Ads_z);
        }
    }

    public static String kYyJL6z(int i) {
        return lwH0w.ADIKda(i, "uFold", "_");
    }

    public static final void l844Z(final dqe5KkZ dqe5kkz, final ArrayList arrayList, final List list, final Object obj, final dLG4I dlg4i, final long j, final long j2, final dLG4I dlg4i2, final dLG4I dlg4i3, final long j3, final List list2, final dLG4I dlg4i4, final dLG4I dlg4i5, final dLG4I dlg4i6, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        d1j8kzvbl d1j8kzvblVar;
        HZG6iE9 hZG6iE9;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        list2.getClass();
        dlg4i4.getClass();
        dlg4i5.getClass();
        dlg4i6.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1845519829);
        int i2 = i | (a9wpCYS.ADIKda(dqe5kkz) ? 4 : 2) | (a9wpCYS.ADIKda(arrayList) ? 32 : 16) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(obj) ? 2048 : 1024);
        boolean UgSSdblux = a9wpCYS.UgSSdblux(j);
        int i3 = Parser.ARGC_LIMIT;
        int i4 = i2 | (UgSSdblux ? 131072 : 65536) | (a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i2) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i3) ? 67108864 : 33554432) | (a9wpCYS.UgSSdblux(j3) ? 536870912 : 268435456);
        int i5 = 24576 | (a9wpCYS.ADIKda(list2) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i4) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i5) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i6) ? 2048 : 1024);
        if (a9wpCYS.HFMOOd6dn(xxxbs8)) {
            i3 = 131072;
        }
        int i6 = i5 | i3;
        if (a9wpCYS.EdgpIq(i4 & 1, ((306783379 & i4) == 306783378 && (i6 & 74899) == 74898) ? false : true)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            final DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj2 = null;
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            ArrayList UwABhz = BVWVeKmIb.UwABhz(list, arrayList);
            int size = UwABhz.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                Object obj3 = UwABhz.get(i7);
                i7++;
                int Ads_i8 = size;
                if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj3).getKey(), obj)) {
                    obj2 = obj3;
                    break;
                }
                size = Ads_i8;
            }
            final DzgBfVgY dzgBfVgY = (DzgBfVgY) obj2;
            String str = (String) bcoboemnl.getValue();
            if (str != null) {
                a9wpCYS.rinpGNjq6(-2556514);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == ss1Var) {
                    NypfFTf3 = new WLwdfdEN(bcoboemnl, 22);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, (OeH2scV0n) NypfFTf3, null, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-446016757, new PoseTrack_UUMcju(str, dqe5kkz, dlg4i3, list2, dlg4i4, dlg4i5, dlg4i6), a9wpCYS), a9wpCYS, 100663686 | ((i6 >> 12) & Token.DOT), 248);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int UI_i9 = 0;
                    hZG6iE9 = new HZG6iE9(dqe5kkz, arrayList, list, obj, dlg4i, j, j2, dlg4i2, dlg4i3, j3, list2, dlg4i4, dlg4i5, dlg4i6, oeH2scV0n, xxxbs8, i, UI_i9) { // from class: q9B7XXfT
                        public final /* synthetic */ dqe5KkZ AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ List ETXmI;
                        public final /* synthetic */ long K9OlLG;
                        public final /* synthetic */ dLG4I LjzdkTaiR;
                        public final /* synthetic */ dLG4I LyrUgTu;
                        public final /* synthetic */ dLG4I O6GpiiET;
                        public final /* synthetic */ ArrayList QVd7WzeM;
                        public final /* synthetic */ dLG4I VqSO4Lt;
                        public final /* synthetic */ OeH2scV0n kYyJL6z;
                        public final /* synthetic */ dLG4I qLct9R1Ik;
                        public final /* synthetic */ List rGxYDgGQl;
                        public final /* synthetic */ long rj2oTU;
                        public final /* synthetic */ xxxBs8 u7AVZt5;
                        public final /* synthetic */ dLG4I v1apS;
                        public final /* synthetic */ long wZgCypW;
                        public final /* synthetic */ Object yzolvGg;

                        {
                            this.ADIKda = UI_i9;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj4, Object obj5) {
                            int i10 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i10) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                    Graphics_lc1.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, (PoseTrack_A9wpCYS) obj4, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                    Graphics_lc1.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, (PoseTrack_A9wpCYS) obj4, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    d1j8kzvblVar = v1apS;
                    d1j8kzvblVar.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(-2556515);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS2 = a9wpCYS;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-1467616621, new GDlMcAC() { // from class: KMApjwIem
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj4, Object obj5, Object obj6) {
                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj4;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    jmuqrVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS3.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                    }
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        if (rdgezzxe.HFMOOd6dn() == 1) {
                            a9wpCYS3.rinpGNjq6(1000359572);
                            EffectDef_rFNUJbAal.l844Z(jmuqrVar, DzgBfVgY.this, j, j2, null, null, null, null, a9wpCYS3, intValue & 14, 120);
                        } else {
                            a9wpCYS3.rinpGNjq6(994194447);
                        }
                        a9wpCYS3.VqSO4Lt(false);
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(1028270508, new PoseTrack_QkIPdbYPU(clntcv2m, rdgezzxe, 0), a9wpCYS), null, null, null, EffectDef_ahYTF0COw.ABtCvv(-621358696, new GDlMcAC() { // from class: dot24
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj4, Object obj5, Object obj6) {
                    Object obj7;
                    Object obj8;
                    String str2;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    ((PoseTrack_jmuqr) obj4).getClass();
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        int HFMOOd6dn = rdgezzxe.HFMOOd6dn();
                        dqe5KkZ dqe5kkz2 = dqe5KkZ.this;
                        if (HFMOOd6dn != 0) {
                            dLG4I dlg4i7 = dlg4i3;
                            if (HFMOOd6dn != 1) {
                                a9wpCYS3.rinpGNjq6(-125206368);
                                Graphics_lc1.ul9uLJUM("fill", dqe5kkz2, dlg4i7, list2, dlg4i4, dlg4i5, dlg4i6, a9wpCYS3, 6);
                                a9wpCYS3.VqSO4Lt(false);
                            } else {
                                a9wpCYS3.rinpGNjq6(412366780);
                                boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(dlg4i7);
                                long j4 = j3;
                                boolean UgSSdblux2 = HFMOOd6dn2 | a9wpCYS3.UgSSdblux(j4);
                                Object NypfFTf4 = a9wpCYS3.NypfFTf();
                                Object obj9 = FIgRr.f6rOkeW;
                                if (UgSSdblux2 || NypfFTf4 == obj9) {
                                    NypfFTf4 = new jT1qQ1E(j4, dlg4i7);
                                    a9wpCYS3.IlzY9q(NypfFTf4);
                                }
                                dLG4I dlg4i8 = (dLG4I) ((igZqu) NypfFTf4);
                                Object NypfFTf5 = a9wpCYS3.NypfFTf();
                                bcOBOeMNL bcoboemnl2 = bcoboemnl;
                                if (NypfFTf5 == obj9) {
                                    NypfFTf5 = new WLwdfdEN(bcoboemnl2, 20);
                                    a9wpCYS3.IlzY9q(NypfFTf5);
                                }
                                ArrayList arrayList2 = arrayList;
                                Object obj10 = obj;
                                dLG4I dlg4i9 = dlg4i;
                                long j5 = j;
                                long j6 = j2;
                                Graphics_lc1.ezDzCv6(dqe5kkz2, arrayList2, obj10, dlg4i9, j5, j6, dlg4i8, (OeH2scV0n) NypfFTf5, a9wpCYS3, 12582912);
                                Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rGxYDgGQl, a9wpCYS3, 384, 3);
                                p6aM5 p6am5 = dqe5kkz2.yzolvGg;
                                long j7 = dqe5kkz2.whjgU;
                                boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(dlg4i7);
                                Object NypfFTf6 = a9wpCYS3.NypfFTf();
                                if (HFMOOd6dn3 || NypfFTf6 == obj9) {
                                    NypfFTf6 = new iQi7puyI(dlg4i7, 21);
                                    a9wpCYS3.IlzY9q(NypfFTf6);
                                }
                                dLG4I dlg4i10 = (dLG4I) NypfFTf6;
                                Object NypfFTf7 = a9wpCYS3.NypfFTf();
                                if (NypfFTf7 == obj9) {
                                    NypfFTf7 = new LuV0X(bcoboemnl2, 23);
                                    a9wpCYS3.IlzY9q(NypfFTf7);
                                }
                                EffectDef_a21.QVd7WzeM(p6am5, j7, list, obj10, dlg4i9, j5, j6, dlg4i10, (dLG4I) NypfFTf7, a9wpCYS3, 100663296);
                                a9wpCYS3.VqSO4Lt(false);
                            }
                        } else {
                            a9wpCYS3.rinpGNjq6(-125251042);
                            List list3 = PoseTrack_rd08e8Krg.whjgU;
                            yToyNaXI ytoynaxi = dqe5kkz2.f6rOkeW;
                            List list4 = PoseTrack_rd08e8Krg.whjgU;
                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                            Iterator it = list4.iterator();
                            while (it.hasNext()) {
                                String str3 = ((LHPC59I) it.next()).f6rOkeW;
                                arrayList3.add(new DataModel_yluye(str3, Graphics_k91.VIhQS3(str3)));
                            }
                            int size2 = arrayList3.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    obj7 = null;
                                    break;
                                }
                                obj7 = arrayList3.get(i10);
                                i10++;
                                x6BCUG x6bcug = (x6BCUG) ((DataModel_yluye) obj7).AAWjF6fH;
                                if (x6bcug.ezDzCv6 == ytoynaxi && x6bcug.ul9uLJUM == dqe5kkz2.pCMOplmOO) {
                                    break;
                                }
                            }
                            DataModel_yluye yluyeVar = (DataModel_yluye) obj7;
                            if (yluyeVar == null || (str2 = (String) yluyeVar.ADIKda) == null) {
                                int size3 = arrayList3.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size3) {
                                        obj8 = null;
                                        break;
                                    }
                                    obj8 = arrayList3.get(i11);
                                    i11++;
                                    if (((x6BCUG) ((DataModel_yluye) obj8).AAWjF6fH).ezDzCv6 == ytoynaxi) {
                                        break;
                                    }
                                }
                                DataModel_yluye yluyeVar2 = (DataModel_yluye) obj8;
                                str2 = yluyeVar2 != null ? (String) yluyeVar2.ADIKda : null;
                            }
                            PoseTrack_rd08e8Krg.ezDzCv6(str2, dlg4i2, null, a9wpCYS3, 0);
                            a9wpCYS3.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS2), a9wpCYS2, 100690950 | ((i6 >> 12) & Token.DOT), 228);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            final int i10 = 1;
            hZG6iE9 = new HZG6iE9(dqe5kkz, arrayList, list, obj, dlg4i, j, j2, dlg4i2, dlg4i3, j3, list2, dlg4i4, dlg4i5, dlg4i6, oeH2scV0n, xxxbs8, i, i10) { // from class: q9B7XXfT
                public final /* synthetic */ dqe5KkZ AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ List ETXmI;
                public final /* synthetic */ long K9OlLG;
                public final /* synthetic */ dLG4I LjzdkTaiR;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ ArrayList QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ OeH2scV0n kYyJL6z;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ List rGxYDgGQl;
                public final /* synthetic */ long rj2oTU;
                public final /* synthetic */ xxxBs8 u7AVZt5;
                public final /* synthetic */ dLG4I v1apS;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ Object yzolvGg;

                {
                    this.ADIKda = i10;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj4, Object obj5) {
                    int i102 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i102) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                            Graphics_lc1.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, (PoseTrack_A9wpCYS) obj4, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                            Graphics_lc1.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, (PoseTrack_A9wpCYS) obj4, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            d1j8kzvblVar = v1apS2;
            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
        }
    }

    public static void lfEweIeJ(Bundle bundle, String str, int i, boolean Ads_z) {
        if (Ads_z) {
            bundle.putInt(str, i);
        }
    }

    public static Bundle nccOKIk2y(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        return bundle2 == null ? new Bundle() : bundle2;
    }

    public static final boolean pCMOplmOO(EXaioM eXaioM, EXaioM eXaioM2) {
        eXaioM.getClass();
        return eXaioM2 != null && EffectDef_kpF3wsvz.efpUr(eXaioM.f6rOkeW, eXaioM2.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(eXaioM.l844Z, eXaioM2.l844Z) && EffectDef_kpF3wsvz.efpUr(eXaioM.ezDzCv6(), eXaioM2.ezDzCv6()) && eXaioM.ezDzCv6 == eXaioM2.ezDzCv6 && eXaioM.ul9uLJUM == eXaioM2.ul9uLJUM && EffectDef_kpF3wsvz.efpUr(eXaioM.whjgU, eXaioM2.whjgU) && EffectDef_kpF3wsvz.efpUr(eXaioM.UgSSdblux, eXaioM2.UgSSdblux);
    }

    public static final ViewParent qLct9R1Ik(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final sl1 rDKpR1(fm1 fm1Var, int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            int i3 = fm1Var.wZgCypW;
            if (i3 == 0) {
                i3 = fm1Var.f6rOkeW();
            }
            if (i3 != 3) {
                throw fm1Var.qLct9R1Ik("BEGIN_ARRAY");
            }
            fm1Var.AAWjF6fH(1);
            fm1Var.O6GpiiET[fm1Var.rj2oTU - 1] = 0;
            fm1Var.wZgCypW = 0;
            return new rl1();
        }
        if (i2 != 2) {
            return null;
        }
        int i4 = fm1Var.wZgCypW;
        if (i4 == 0) {
            i4 = fm1Var.f6rOkeW();
        }
        if (i4 != 1) {
            throw fm1Var.qLct9R1Ik("BEGIN_OBJECT");
        }
        fm1Var.AAWjF6fH(3);
        fm1Var.wZgCypW = 0;
        return new ul1();
    }

    public static List rGxYDgGQl(int i, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, dLG4I dlg4i4, dLG4I dlg4i5) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) dlg4i5.invoke(Integer.valueOf(i2))).booleanValue()) {
                float floatValue = ((Number) dlg4i2.invoke(Integer.valueOf(i2))).floatValue();
                float floatValue2 = ((Number) dlg4i.invoke(Integer.valueOf(i2))).floatValue();
                float floatValue3 = ((Number) dlg4i3.invoke(Integer.valueOf(i2))).floatValue();
                if (floatValue3 > floatValue2) {
                    float[] fArr = (float[]) linkedHashMap.get(Float.valueOf(floatValue));
                    if (fArr == null) {
                        linkedHashMap.put(Float.valueOf(floatValue), new float[]{floatValue2, floatValue, floatValue3, ((Number) dlg4i4.invoke(Integer.valueOf(i2))).floatValue()});
                    } else {
                        fArr[0] = Math.min(fArr[0], floatValue2);
                        fArr[2] = Math.max(fArr[2], floatValue3);
                        fArr[3] = Math.max(fArr[3], ((Number) dlg4i4.invoke(Integer.valueOf(i2))).floatValue());
                    }
                }
            }
        }
        Collection values = linkedHashMap.values();
        values.getClass();
        Collection<float[]> collection = values;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        for (float[] fArr2 : collection) {
            arrayList.add(new lZTiP3z(fArr2[0], fArr2[1], fArr2[2], fArr2[3]));
        }
        return BVWVeKmIb.pKfbhz1(arrayList, new sYPHYbc(20));
    }

    public static boolean rj2oTU(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            if (EffectDef_kpF3wsvz.efpUr(xke4AdRM.f6rOkeW, "transform")) {
                Float f = (Float) xke4AdRM.whjgU.get("sampling");
                if ((f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) >= 0.5f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String u7AVZt5(String str, List list) {
        String str2;
        String str3;
        list.getClass();
        int i = 0;
        if (!FrFCZD.UhKhm3qDn(str, "// %FOLD_DECLS%", false) || !FrFCZD.UhKhm3qDn(str, "// %FOLD_APPLY%", false)) {
            Analytics_hLre3N.wZgCypW("the base shader carries Ads_no fold markers");
            return null;
        }
        int i2 = 1;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dVdZJMa dvdzjma = (dVdZJMa) it.next();
                if ((dvdzjma instanceof wZSTQrWb) && ((wZSTQrWb) dvdzjma).f6rOkeW.v1apS != null) {
                    int oi1me3gJ = FrFCZD.oi1me3gJ(str, "void main()", 0, false, 6);
                    if (oi1me3gJ < 0) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    String udFZ2CUi = T2AXuk0.udFZ2CUi(str.substring(0, oi1me3gJ), "// %FOLD_DECLS%", "");
                    String udFZ2CUi2 = T2AXuk0.udFZ2CUi(str.substring(oi1me3gJ), "// %FOLD_APPLY%", "");
                    int oi1me3gJ2 = FrFCZD.oi1me3gJ(udFZ2CUi2, "vec2 halfOutput", 0, false, 6);
                    int oi1me3gJ3 = FrFCZD.oi1me3gJ(udFZ2CUi2, "// Where this screen pixel", oi1me3gJ2, false, 4);
                    if (oi1me3gJ2 < 0 || oi1me3gJ3 <= oi1me3gJ2) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    String l844Z = new DataModel_eQlr9C("gl_FragColor\\s*=\\s*([^;]+);\\s*(?:return;)?").l844Z(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(FrFCZD.bZnQgG(oi1me3gJ2, oi1me3gJ3, udFZ2CUi2).toString(), "void main()", "vec4 tilePlane(vec2 tileUv)"), "vTex", "tileUv"), new jIrlR(5));
                    StringBuilder sb = new StringBuilder(udFZ2CUi);
                    sb.append("\nuniform vec2 uCompSize; uniform float uTime;\n");
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            dVdZJMa dvdzjma2 = (dVdZJMa) it2.next();
                            if ((dvdzjma2 instanceof wZSTQrWb) && !((wZSTQrWb) dvdzjma2).f6rOkeW.K9OlLG.isEmpty()) {
                                sb.append("uniform sampler2D uMap; uniform float uMapOn,uMapRequested; uniform vec4 uMapRect;\n");
                                break;
                            }
                        }
                    }
                    sb.append(l844Z);
                    sb.append('\n');
                    String str4 = "tilePlane";
                    int i3 = 0;
                    for (Object obj : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        dVdZJMa dvdzjma3 = (dVdZJMa) obj;
                        String pCMOplmOO = lwH0w.pCMOplmOO(i3, "imageFold");
                        if (dvdzjma3 instanceof EMCXCea) {
                            String concat = kYyJL6z(i3).concat("Map");
                            String concat2 = kYyJL6z(i3).concat("Map");
                            StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("uniform mat3 ", concat, ";\nvec4 ", pCMOplmOO, "(vec2 p) {vec3 q=");
                            kYyJL6z.append(concat2);
                            kYyJL6z.append("*vec3(p,1.0); if(abs(q.Ads_z)<1e-6) return vec4(0.0);return ");
                            kYyJL6z.append((Object) str4);
                            kYyJL6z.append("(q.xy/q.Ads_z);}\n");
                            sb.append(kYyJL6z.toString());
                        } else {
                            if (!(dvdzjma3 instanceof wZSTQrWb)) {
                                Analytics_hLre3N.ADIKda();
                                return null;
                            }
                            wZSTQrWb wzstqrwb = (wZSTQrWb) dvdzjma3;
                            ObpsH obpsH = wzstqrwb.f6rOkeW;
                            String str5 = obpsH.v1apS;
                            if (str5 != null) {
                                AssetMgmt_rZXh6A5 rzxh6a5 = wzstqrwb.ezDzCv6;
                                if ((rzxh6a5 != null ? ((float[]) rzxh6a5.ADIKda).length : 0) > i2) {
                                    String str6 = PoseTrack_DGmslz.f6rOkeW;
                                    if (FrFCZD.UhKhm3qDn(str5, "vec4 %FN%(vec2 uv) {", false)) {
                                        str2 = null;
                                        if (FrFCZD.UhKhm3qDn(str5, "vec4 pose = %P%ShakePose;", false)) {
                                            str5 = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str5, "vec4 %FN%(vec2 uv) {", "vec4 %FN%_pose(vec2 uv, vec4 pose) {"), "vec4 pose = %P%ShakePose;", "").concat("\n        uniform vec4 %P%ShakePath[16];\n        uniform float %P%ShakeCount;\n        vec4 %FN%(vec2 uv) {\n            vec4 sum = vec4(0.0);\n            for (int i = 0; i < 16; i++) {\n                if (float(i) >= %P%ShakeCount) break;\n                sum += %FN%_pose(uv, %P%ShakePath[i]);\n            }\n            return sum / max(%P%ShakeCount, 1.0);\n        }\n    ");
                                        }
                                    } else {
                                        str2 = null;
                                    }
                                    Analytics_hLre3N.wZgCypW("not the Camera Shake kernel");
                                    return str2;
                                }
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                sb.append(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str5, "%P%", kYyJL6z(i3)), "%FN%", pCMOplmOO), "%READ%", str4));
                                sb.append('\n');
                            } else {
                                String str7 = obpsH.O6GpiiET;
                                str7.getClass();
                                sb.append(EffectDef_IbZHUkiv.JYycKj(str7, kYyJL6z(i3), LyrUgTu(i3)));
                                sb.append("\nvec4 " + pCMOplmOO + "(vec2 p) {return " + ((Object) str4) + "(" + LyrUgTu(i3) + "(p));}\n");
                            }
                        }
                        i3 = i4;
                        str4 = pCMOplmOO;
                        i2 = 1;
                    }
                    sb.append("void main() {vec2 d=abs(vTex-0.5);if(d.x>uOutputWidth*0.5 || d.y>uOutputHeight*0.5) {gl_FragColor=vec4(0.0);return;}gl_FragColor=" + ((Object) str4) + "(vTex);}\n");
                    return sb.toString();
                }
                i2 = 1;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        if (!list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                dVdZJMa dvdzjma4 = (dVdZJMa) it3.next();
                if ((dvdzjma4 instanceof wZSTQrWb) && (str3 = ((wZSTQrWb) dvdzjma4).f6rOkeW.O6GpiiET) != null) {
                    if (FrFCZD.UhKhm3qDn(str3, "uTime", false)) {
                        sb2.append("uniform float uTime;\n");
                        break;
                    }
                }
            }
        }
        for (Object obj2 : list) {
            int i5 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            dVdZJMa dvdzjma5 = (dVdZJMa) obj2;
            if (dvdzjma5 instanceof EMCXCea) {
                sb2.append("uniform mat3 " + kYyJL6z(i).concat("Map") + ";\n");
            } else {
                if (!(dvdzjma5 instanceof wZSTQrWb)) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                String str8 = ((wZSTQrWb) dvdzjma5).f6rOkeW.O6GpiiET;
                str8.getClass();
                sb2.append(EffectDef_IbZHUkiv.JYycKj(str8, kYyJL6z(i), LyrUgTu(i)));
                sb2.append('\n');
            }
            i = i5;
        }
        sb2.append("bool foldDead = false;\nvec2 foldChain(vec2 uv) {\n");
        yLL1s udFZ2CUi3 = oq9Xze3p.udFZ2CUi(list);
        Iterator it4 = new Aksdoe(udFZ2CUi3.AAWjF6fH, udFZ2CUi3.ADIKda, -udFZ2CUi3.QVd7WzeM).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it4;
            if (!vga4y9fVar.QVd7WzeM) {
                sb2.append("    return uv;\n}\n");
                sb3.append("uv = foldChain(uv);\n                    if (foldDead) { gl_FragColor = vec4(0.0); return; }");
                return T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str, "// %FOLD_DECLS%", sb2.toString()), "// %FOLD_APPLY%", sb3.toString());
            }
            int nextInt = vga4y9fVar.nextInt();
            dVdZJMa dvdzjma6 = (dVdZJMa) list.get(nextInt);
            if (dvdzjma6 instanceof EMCXCea) {
                sb2.append("    { vec3 m = " + kYyJL6z(nextInt).concat("Map") + " * vec3(uv, 1.0); if (abs(m.Ads_z) < 1e-6) { foldDead = true; return uv; } uv = m.xy / m.Ads_z; }\n");
            } else {
                if (!(dvdzjma6 instanceof wZSTQrWb)) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                sb2.append("    uv = " + LyrUgTu(nextInt) + "(uv);\n");
            }
        }
    }

    public static final void ul9uLJUM(String str, dqe5KkZ dqe5kkz, dLG4I dlg4i, List list, dLG4I dlg4i2, dLG4I dlg4i3, dLG4I dlg4i4, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        Long nATouEU;
        long longValue;
        p6aM5 p6am5 = dqe5kkz.yzolvGg;
        a9wpCYS.tGbU5au(1762495894);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | (a9wpCYS.ADIKda(dqe5kkz) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(list) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dlg4i4) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean Ads_z = p6am5 != null && p6am5.f6rOkeW;
            if (str.equals("stroke")) {
                longValue = dqe5kkz.ezDzCv6;
                if ((longValue >>> 24) == 0 && longValue != 0) {
                    longValue |= 4278190080L;
                }
            } else {
                longValue = str.equals("fill") ? dqe5kkz.whjgU : (p6am5 == null || (nATouEU = EffectDef_a21.nATouEU(p6am5, str)) == null) ? 4294967295L : nATouEU.longValue();
            }
            String jFnKp = EffectDef_a21.jFnKp(clntcv2m, str);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new UI_zqwWz(dlg4i, str, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_a21.ezDzCv6(jFnKp, longValue, (dLG4I) NypfFTf, list, dlg4i2, dlg4i3, dlg4i4, str.equals("fill"), (str.equals("fill") && Ads_z) ? clntcv2m.VyNX2() : null, str, a9wpCYS, (4193280 & i3) | ((i3 << 27) & 1879048192), 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_hHIvn(str, dqe5kkz, dlg4i, list, dlg4i2, dlg4i3, dlg4i4, i);
        }
    }

    public static /* synthetic */ void v1apS(ExecutorService executorService) {
        boolean isTerminated;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean Ads_z = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!Ads_z) {
                    executorService.shutdownNow();
                    Ads_z = true;
                }
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
    }

    public static final sl1 wDcZsq(fm1 fm1Var, int i) {
        int i2 = i - 1;
        if (i2 == 5) {
            String whjgU = fm1Var.whjgU();
            if (PoseTrack_WFQv2VwP.wDcZsq(whjgU)) {
                return new wl1(whjgU);
            }
            Analytics_hLre3N.ETXmI("illegal characters in string");
            return null;
        }
        if (i2 == 6) {
            return new wl1(new mc1(fm1Var.whjgU()));
        }
        boolean Ads_z = true;
        if (i2 != 7) {
            if (i2 != 8) {
                Analytics_xd5R7wH.UgSSdblux("Unexpected token: ".concat(PoseTrack_qaKvrPKX.YjE2wtb2(i)));
                return null;
            }
            int i3 = fm1Var.wZgCypW;
            if (i3 == 0) {
                i3 = fm1Var.f6rOkeW();
            }
            if (i3 != 7) {
                throw fm1Var.qLct9R1Ik("null");
            }
            fm1Var.wZgCypW = 0;
            int[] iArr = fm1Var.O6GpiiET;
            int i4 = fm1Var.rj2oTU - 1;
            iArr[i4] = iArr[i4] + 1;
            return tl1.ADIKda;
        }
        int i5 = fm1Var.wZgCypW;
        if (i5 == 0) {
            i5 = fm1Var.f6rOkeW();
        }
        if (i5 == 5) {
            fm1Var.wZgCypW = 0;
            int[] iArr2 = fm1Var.O6GpiiET;
            int i6 = fm1Var.rj2oTU - 1;
            iArr2[i6] = iArr2[i6] + 1;
        } else {
            if (i5 != 6) {
                throw fm1Var.qLct9R1Ik("a boolean");
            }
            fm1Var.wZgCypW = 0;
            int[] iArr3 = fm1Var.O6GpiiET;
            int i7 = fm1Var.rj2oTU - 1;
            iArr3[i7] = iArr3[i7] + 1;
            Ads_z = false;
        }
        return new wl1(Boolean.valueOf(Ads_z));
    }

    public static final sl1 wG8XtF(fm1 fm1Var) {
        String str;
        int ul9uLJUM = fm1Var.ul9uLJUM();
        sl1 rDKpR1 = rDKpR1(fm1Var, ul9uLJUM);
        if (rDKpR1 == null) {
            return wDcZsq(fm1Var, ul9uLJUM);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            int i = fm1Var.wZgCypW;
            if (i == 0) {
                i = fm1Var.f6rOkeW();
            }
            if (i == 2 || i == 4 || i == 17) {
                boolean Ads_z = rDKpR1 instanceof rl1;
                int i2 = fm1Var.wZgCypW;
                if (Ads_z) {
                    if (i2 == 0) {
                        i2 = fm1Var.f6rOkeW();
                    }
                    if (i2 != 4) {
                        throw fm1Var.qLct9R1Ik("END_ARRAY");
                    }
                    int i3 = fm1Var.rj2oTU;
                    fm1Var.rj2oTU = i3 - 1;
                    int[] iArr = fm1Var.O6GpiiET;
                    int i4 = i3 - 2;
                    iArr[i4] = iArr[i4] + 1;
                    fm1Var.wZgCypW = 0;
                } else {
                    if (i2 == 0) {
                        i2 = fm1Var.f6rOkeW();
                    }
                    if (i2 != 2) {
                        throw fm1Var.qLct9R1Ik("END_OBJECT");
                    }
                    int i5 = fm1Var.rj2oTU;
                    int i6 = i5 - 1;
                    fm1Var.rj2oTU = i6;
                    fm1Var.rGxYDgGQl[i6] = null;
                    int[] iArr2 = fm1Var.O6GpiiET;
                    int i7 = i5 - 2;
                    iArr2[i7] = iArr2[i7] + 1;
                    fm1Var.wZgCypW = 0;
                }
                if (arrayDeque.isEmpty()) {
                    return rDKpR1;
                }
                rDKpR1 = (sl1) arrayDeque.removeLast();
            } else {
                if (rDKpR1 instanceof ul1) {
                    int Ads_i8 = fm1Var.wZgCypW;
                    if (Ads_i8 == 0) {
                        Ads_i8 = fm1Var.f6rOkeW();
                    }
                    if (Ads_i8 == 14) {
                        str = fm1Var.ADIKda();
                    } else if (Ads_i8 == 12) {
                        str = fm1Var.HFMOOd6dn('\'');
                    } else {
                        if (Ads_i8 != 13) {
                            throw fm1Var.qLct9R1Ik("a name");
                        }
                        str = fm1Var.HFMOOd6dn('\"');
                    }
                    fm1Var.wZgCypW = 0;
                    fm1Var.rGxYDgGQl[fm1Var.rj2oTU - 1] = str;
                    if (!PoseTrack_WFQv2VwP.wDcZsq(str)) {
                        Analytics_hLre3N.ETXmI("illegal characters in string");
                        return null;
                    }
                } else {
                    str = null;
                }
                int ul9uLJUM2 = fm1Var.ul9uLJUM();
                sl1 rDKpR12 = rDKpR1(fm1Var, ul9uLJUM2);
                sl1 wDcZsq = rDKpR12 == null ? wDcZsq(fm1Var, ul9uLJUM2) : rDKpR12;
                if (rDKpR1 instanceof rl1) {
                    ((rl1) rDKpR1).ADIKda.add(wDcZsq);
                } else {
                    ul1 ul1Var = (ul1) rDKpR1;
                    if (ul1Var.ADIKda.containsKey(str)) {
                        Analytics_hLre3N.ETXmI("duplicate key: ".concat(String.valueOf(str)));
                        return null;
                    }
                    ul1Var.ADIKda.put(str, wDcZsq);
                }
                if (rDKpR12 != null) {
                    arrayDeque.addLast(rDKpR1);
                    if (arrayDeque.size() > 100) {
                        Analytics_hLre3N.ETXmI("too many recursions");
                        return null;
                    }
                    rDKpR1 = wDcZsq;
                } else {
                    continue;
                }
            }
        }
    }

    public static float[] wZgCypW(m9fuUr m9fuur, float f, float f2) {
        m9fuur.getClass();
        m9fuUr u7AVZt5 = PoseTrack_ATPsxy9L.u7AVZt5(m9fuur, f, f2);
        float LyrUgTu = PoseTrack_ATPsxy9L.LyrUgTu(m9fuur);
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(u7AVZt5.AAWjF6fH, u7AVZt5.QVd7WzeM, u7AVZt5.l844Z, u7AVZt5.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(u7AVZt5.AAWjF6fH, u7AVZt5.QVd7WzeM, u7AVZt5.l844Z, TimelineKeyframeEngine.ezDzCv6, u7AVZt5.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc3 = Graphics_yhKfRoIU.OOSfM96gc(u7AVZt5.AAWjF6fH, u7AVZt5.QVd7WzeM, u7AVZt5.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, LyrUgTu);
        return new float[]{OOSfM96gc[0], OOSfM96gc[1], OOSfM96gc[2], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc2[0], OOSfM96gc2[1], OOSfM96gc2[2], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc3[0], OOSfM96gc3[1], OOSfM96gc3[2], TimelineKeyframeEngine.ezDzCv6, u7AVZt5.f6rOkeW, u7AVZt5.whjgU, -u7AVZt5.ADIKda, 1.0f};
    }

    public static final void whjgU(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(808133600);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 262058);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LEpHQLqxd(str, i, 1);
        }
    }

    public static void yzolvGg(GH189hEdB gH189hEdB, List list, float f, float f2) {
        gH189hEdB.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        float f3 = f2 / f;
        boolean Ads_z = true;
        boolean z2 = false;
        if (list.size() <= 256) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                f6rOkeW.AAWjF6fH(Float.intBitsToFloat((int) (((GXIrryl0) list2.get(0)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list2.get(0)).f6rOkeW & 4294967295L)));
                f6rOkeW.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) list2.get(1)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list2.get(1)).f6rOkeW & 4294967295L)));
                f6rOkeW.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) list2.get(2)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list2.get(2)).f6rOkeW & 4294967295L)));
                f6rOkeW.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) list2.get(3)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list2.get(3)).f6rOkeW & 4294967295L)));
                f6rOkeW.UgSSdblux();
                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW, XcKdE5p6S.lfEweIeJ, 0.35f, new rt0wCs(f3 * 1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 48);
            }
        }
        Iterator it2 = list.iterator();
        float f4 = -3.4028235E38f;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        float UI_f7 = -3.4028235E38f;
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                long j = ((GXIrryl0) it3.next()).f6rOkeW;
                boolean z3 = Ads_z;
                boolean Ads_z4 = z2;
                int i = (int) (j >> 32);
                if (Float.intBitsToFloat(i) < f5) {
                    f5 = Float.intBitsToFloat(i);
                }
                if (Float.intBitsToFloat(i) > f4) {
                    f4 = Float.intBitsToFloat(i);
                }
                int i2 = (int) (j & 4294967295L);
                if (Float.intBitsToFloat(i2) < f6) {
                    f6 = Float.intBitsToFloat(i2);
                }
                if (Float.intBitsToFloat(i2) > UI_f7) {
                    UI_f7 = Float.intBitsToFloat(i2);
                }
                Ads_z = z3;
                z2 = Ads_z4;
            }
        }
        boolean z5 = Ads_z;
        boolean z6 = z2;
        if (f4 <= f5 || UI_f7 <= f6) {
            return;
        }
        float[] fArr = new float[2];
        fArr[z6 ? 1 : 0] = 6.0f * f3;
        fArr[z5 ? 1 : 0] = 5.0f * f3;
        Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(fArr, TimelineKeyframeEngine.ezDzCv6));
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        f6rOkeW2.AAWjF6fH(f5, f6);
        f6rOkeW2.ADIKda(f4, f6);
        f6rOkeW2.ADIKda(f4, UI_f7);
        f6rOkeW2.ADIKda(f5, UI_f7);
        f6rOkeW2.UgSSdblux();
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, XcKdE5p6S.AAWjF6fH, 0.6f, new rt0wCs(f3 * 3.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 48);
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, XcKdE5p6S.lfEweIeJ, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f3 * 1.5f, TimelineKeyframeEngine.ezDzCv6, 0, 0, mwicn, 14), 52);
    }
}
