package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import android.os.SystemClock;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_lntaN {
    public GLRender_co48WC AAWjF6fH;
    public final UI_uv0 ADIKda;
    public boolean BeCsUfuE;
    public boolean DeqBrqJkz;
    public final DAfRLw ETXmI;
    public final xPgZWIjS HFMOOd6dn;
    public final float HyZdy;
    public final HashMap IexGxNR;
    public GLRender_JUQkkHuCG JDp16;
    public float K9OlLG;
    public final DAfRLw LjzdkTaiR;
    public boolean LyrUgTu;
    public final UI_gvdXcGa4 Nz1TwXGk;
    public HashSet O6GpiiET;
    public GLRender_JSgGb7 QVd7WzeM;
    public final tw5kSC8X UgSSdblux;
    public int VqSO4Lt;
    public GLRender_V420hsL1o YjE2wtb2;
    public int efpUr;
    public final xuhRWx0Hg ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public GLRender_RzDZM j8bBm6Bc;
    public final int jFnKp;
    public final HashMap kYyJL6z;
    public final GLRender_GX4rmNf l844Z;
    public int lfEweIeJ;
    public int nccOKIk2y;
    public final xTCUf4aI nxY6Wnl;
    public final GLRender_Yh9SB1 pCMOplmOO;
    public uJBfz2bD qLct9R1Ik;
    public final HashMap rDKpR1;
    public HashMap rGxYDgGQl;
    public HashMap rj2oTU;
    public final HashMap u7AVZt5;
    public final gRCyGQy ul9uLJUM;
    public int v1apS;
    public final HashMap wDcZsq;
    public int wG8XtF;
    public final float[] wZgCypW;
    public final GLRender_iAknp whjgU;
    public float yzolvGg;
    public static final float[] vnhhF08tq = new float[0];
    public static final float[] udFZ2CUi = {1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
    public static final float[] NypfFTf = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f};

    public GLRender_lntaN(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, gRCyGQy grcygqy, GLRender_GX4rmNf gX4rmNf, tw5kSC8X tw5ksc8x, xPgZWIjS xpgzwijs, GLRender_Yh9SB1 yh9SB1, UI_uv0 uv0Var) {
        iaknp.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = iaknp;
        this.ezDzCv6 = xuhrwx0hg;
        this.ul9uLJUM = grcygqy;
        this.l844Z = gX4rmNf;
        this.UgSSdblux = tw5ksc8x;
        this.HFMOOd6dn = xpgzwijs;
        this.pCMOplmOO = yh9SB1;
        this.ADIKda = uv0Var;
        GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(21, this);
        JLpte67F jLpte67F = JLpte67F.QVd7WzeM;
        this.ETXmI = EffectDef_t4.qLct9R1Ik(jLpte67F, bf9bOH);
        this.wZgCypW = new float[64];
        this.qLct9R1Ik = new uJBfz2bD(201326592L, new Graphics_EvuP78JL3(27, this));
        this.rj2oTU = new HashMap();
        this.rGxYDgGQl = new HashMap();
        this.O6GpiiET = new HashSet();
        this.LjzdkTaiR = EffectDef_t4.qLct9R1Ik(jLpte67F, new oDr12(this));
        this.kYyJL6z = new HashMap();
        this.u7AVZt5 = new HashMap();
        this.wDcZsq = new HashMap();
        this.rDKpR1 = new HashMap();
        this.lfEweIeJ = Integer.MIN_VALUE;
        this.Nz1TwXGk = new UI_gvdXcGa4(2, (byte) 0);
        this.IexGxNR = new HashMap();
        this.jFnKp = 32;
        this.HyZdy = 4.0f;
        this.nxY6Wnl = new xTCUf4aI(new oDr12(29));
    }

    public static final float[] ABtCvv(float[] fArr, V0kqJS v0kqJS, float f, float f2) {
        float f3 = (fArr[9] * f2) + (fArr[6] * f) + fArr[12];
        if (f3 <= 1.0E-6f) {
            return null;
        }
        return new float[]{((((fArr[7] * f2) + (fArr[4] * f)) + fArr[10]) / f3) * v0kqJS.whjgU, ((((fArr[8] * f2) + (fArr[5] * f)) + fArr[11]) / f3) * v0kqJS.ezDzCv6};
    }

    public static void ETXmI(GLRender_lntaN lntan, GLRender_DoSOwRon doSOwRon, int i, float[] fArr, float[] fArr2, FloatBuffer floatBuffer) {
        lntan.l844Z.ezDzCv6(doSOwRon, 3553, i, fArr, fArr2, 1.0f, floatBuffer, null, 0);
    }

    public static final boolean Je7HgT(List list) {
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

    public static final pAIEn9G6 K9OlLG(GLRender_lntaN lntan, ObpsH obpsH, Xke4AdRM xke4AdRM, FvZMtrYmJ fvZMtrYmJ, k2Ltq k2ltq, int i, float[] fArr, int i2, int i3, float f, ixiNe ixine, m9fuUr m9fuur, boolean Ads_z) {
        float[] LjzdkTaiR = lntan.ezDzCv6.LjzdkTaiR(lntan.ezDzCv6.f6rOkeW, ixine);
        Map map = xke4AdRM.whjgU;
        Map map2 = xke4AdRM.ul9uLJUM;
        List list = xke4AdRM.ezDzCv6;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        float[] LjzdkTaiR2 = (Ads_z || fvZMtrYmJ.UgSSdblux <= TimelineKeyframeEngine.ezDzCv6) ? LjzdkTaiR : lntan.ezDzCv6.LjzdkTaiR(lntan.ezDzCv6.f6rOkeW, fvZMtrYmJ.AAWjF6fH);
        float whjgU = Ads_z ? (k2ltq.whjgU() * m9fuur.HFMOOd6dn) + m9fuur.f6rOkeW : fvZMtrYmJ.f6rOkeW;
        float f6rOkeW = Ads_z ? (k2ltq.f6rOkeW() * m9fuur.pCMOplmOO) + m9fuur.whjgU : fvZMtrYmJ.whjgU;
        float f3 = Ads_z ? m9fuur.ADIKda : fvZMtrYmJ.ezDzCv6;
        float f4 = fvZMtrYmJ.HFMOOd6dn;
        float f5 = fvZMtrYmJ.pCMOplmOO;
        float f6 = fvZMtrYmJ.ADIKda;
        float UI_f7 = lntan.ezDzCv6.f6rOkeW.f6rOkeW;
        float f8 = lntan.ezDzCv6.f6rOkeW.whjgU;
        if (!Ads_z) {
            f2 = fvZMtrYmJ.UgSSdblux;
        }
        return new pAIEn9G6(obpsH, map, map2, list, LjzdkTaiR, LjzdkTaiR2, ixine, whjgU, f6rOkeW, f3, f4, f5, f6, UI_f7, f8, f, f2, fvZMtrYmJ.l844Z, i, fArr, i2, i3, m9fuur, k2ltq.whjgU(), k2ltq.f6rOkeW(), Graphics_yhKfRoIU.OR3ZV9Ue(m9fuur, k2ltq.whjgU(), k2ltq.f6rOkeW(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f), new M6ZM7EjC(9, lntan, xke4AdRM, fvZMtrYmJ), new GLRender_o3c3D(lntan, i, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0236, code lost:
    
        if (r8 != null) goto L154;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x083b  */
    /* JADX WARN: Type inference failed for: r30v10 */
    /* JADX WARN: Type inference failed for: r30v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r30v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void LyrUgTu(GLRender_lntaN lntan, GLRender_MQETX mqetx, ObpsH obpsH, Xke4AdRM xke4AdRM, int i, int i2, int i3, int i4, int i5, float[] fArr, int i6, int i7, int Ads_i8, int UI_i9, int i10, float[] fArr2, boolean Ads_z, float[] fArr3, float[] fArr4, float f, List list, String str, int i11, boolean z2, Float f2, ArrayList arrayList, float f3, AssetMgmt_rZXh6A5 rzxh6a5, float[] fArr5, float[] fArr6, float[] fArr7, float[] fArr8, float[] fArr9, float[] fArr10, int i12, float[] fArr11, boolean z3, int i13, int i14) {
        float[] fArr12;
        int i15;
        int i16;
        int i17;
        float[] fArr13;
        GLRender_iAknp iaknp;
        float f4;
        int i18;
        Xke4AdRM xke4AdRM2;
        int i19;
        float[] fArr14;
        int i20;
        kGSD9xLP kgsd9xlp;
        GLRender_iAknp iaknp2;
        float[] fArr15;
        List list2;
        kGSD9xLP kgsd9xlp2;
        char c;
        int DataModel_i21;
        int i22;
        int i23;
        int i24;
        char c2;
        int i25;
        String str2;
        String str3;
        String str4;
        int i26;
        Iterator it;
        int i27;
        int i28;
        float[] fArr16;
        int i29;
        float f5;
        int f6rOkeW;
        Integer valueOf;
        int f6rOkeW2;
        Integer valueOf2;
        int f6rOkeW3;
        Integer valueOf3;
        int f6rOkeW4;
        Integer valueOf4;
        Float vMWSEP5G;
        char c3;
        float[] fArr17;
        float[] fArr18;
        float[] fArr19;
        boolean Ads_z4;
        axyRfDbMm axyrfdbmm;
        Object obj;
        long j;
        int i30 = (i13 & 2048) != 0 ? 0 : Ads_i8;
        int i31 = (i13 & 4096) != 0 ? 0 : UI_i9;
        int i32 = (i13 & 8192) != 0 ? 0 : i10;
        float[] fArr20 = (i13 & 16384) != 0 ? null : fArr2;
        boolean z5 = (i13 & 32768) != 0 ? false : Ads_z;
        float[] fArr21 = (i13 & Parser.ARGC_LIMIT) != 0 ? null : fArr3;
        float[] fArr22 = (i13 & 131072) != 0 ? null : fArr4;
        float f6 = (i13 & 262144) != 0 ? TimelineKeyframeEngine.ezDzCv6 : f;
        List list3 = (i13 & 524288) != 0 ? null : list;
        String str5 = (i13 & 1048576) != 0 ? "" : str;
        int i33 = (i13 & 2097152) != 0 ? 0 : i11;
        boolean z6 = (i13 & 4194304) != 0 ? false : z2;
        ArrayList arrayList2 = (i13 & 16777216) != 0 ? null : arrayList;
        float UI_f7 = (i13 & 33554432) != 0 ? 0.0f : f3;
        AssetMgmt_rZXh6A5 rzxh6a52 = (i13 & 67108864) != 0 ? null : rzxh6a5;
        float[] fArr23 = (i13 & 134217728) != 0 ? null : fArr5;
        float[] fArr24 = (i13 & 268435456) != 0 ? null : fArr6;
        float[] fArr25 = (i13 & 536870912) != 0 ? null : fArr7;
        float[] fArr26 = (i13 & 1073741824) != 0 ? null : fArr8;
        float[] fArr27 = (i13 & Integer.MIN_VALUE) != 0 ? null : fArr9;
        float[] fArr28 = (i14 & 1) != 0 ? null : fArr10;
        int i34 = (i14 & 2) != 0 ? 0 : i12;
        float[] fArr29 = (i14 & 4) != 0 ? null : fArr11;
        boolean z7 = (i14 & 8) != 0 ? false : z3;
        GLRender_iAknp iaknp3 = lntan.whjgU;
        obpsH.getClass();
        fArr.getClass();
        if (lntan.ul9uLJUM.AAWjF6fH) {
            iaknp3.getClass();
            fArr12 = fArr27;
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                lntan.pCMOplmOO.jFnKp(null, "model effect pass framebuffer");
                return;
            }
        } else {
            fArr12 = fArr27;
        }
        int i35 = mqetx.f6rOkeW;
        iaknp3.getClass();
        GLES20.glUseProgram(i35);
        iaknp3.f6rOkeW(0);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(mqetx.ul9uLJUM, 0);
        int f6rOkeW5 = mqetx.f6rOkeW("uEffectBackdrop");
        Integer valueOf5 = Integer.valueOf(f6rOkeW5);
        if (f6rOkeW5 < 0) {
            valueOf5 = null;
        }
        if (valueOf5 != null) {
            int intValue = valueOf5.intValue();
            iaknp3.f6rOkeW(1);
            i15 = i30;
            GLES20.glBindTexture(3553, i33);
            GLES20.glUniform1i(intValue, 1);
            iaknp3.f6rOkeW(0);
        } else {
            i15 = i30;
        }
        int f6rOkeW6 = mqetx.f6rOkeW("uBackdropAvailable");
        Integer valueOf6 = Integer.valueOf(f6rOkeW6);
        if (f6rOkeW6 < 0) {
            valueOf6 = null;
        }
        if (valueOf6 != null) {
            GLES20.glUniform1f(valueOf6.intValue(), i33 != 0 ? 1.0f : 0.0f);
        }
        int f6rOkeW7 = mqetx.f6rOkeW("uEffectBackground");
        Integer valueOf7 = Integer.valueOf(f6rOkeW7);
        if (f6rOkeW7 < 0) {
            valueOf7 = null;
        }
        if (valueOf7 != null) {
            int intValue2 = valueOf7.intValue();
            if (z6) {
                f4 = 1.0f;
                i16 = 1;
                j = lntan.l844Z.ADIKda;
            } else {
                i16 = 1;
                f4 = 1.0f;
                j = 0;
            }
            i18 = 16;
            float f8 = ((j >> 24) & 255) / 255.0f;
            i17 = i31;
            fArr13 = fArr20;
            iaknp = iaknp3;
            GLES20.glUniform4f(intValue2, (((j >> 16) & 255) / 255.0f) * f8, (((j >> 8) & 255) / 255.0f) * f8, ((j & 255) / 255.0f) * f8, f8);
        } else {
            i16 = 1;
            i17 = i31;
            fArr13 = fArr20;
            iaknp = iaknp3;
            f4 = 1.0f;
            i18 = 16;
        }
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                if (obj2 instanceof wZSTQrWb) {
                    arrayList3.add(obj2);
                }
            }
            int size = arrayList3.size();
            int i36 = 0;
            while (true) {
                if (i36 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i36);
                i36++;
                if (!((wZSTQrWb) obj).f6rOkeW.K9OlLG.isEmpty()) {
                    break;
                }
            }
            wZSTQrWb wzstqrwb = (wZSTQrWb) obj;
            if (wzstqrwb != null) {
                xke4AdRM2 = wzstqrwb.whjgU;
            }
        }
        xke4AdRM2 = xke4AdRM;
        GLRender_iAknp iaknp4 = lntan.whjgU;
        int f6rOkeW8 = mqetx.f6rOkeW("uMapOn");
        if (f6rOkeW8 < 0) {
            fArr14 = fArr13;
            iaknp2 = iaknp;
            i19 = 3;
            i20 = 2;
        } else {
            List list4 = EffectDef_X5eGk7w.f6rOkeW;
            i19 = 3;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM2.f6rOkeW);
            if (whjgU == null || (list2 = whjgU.K9OlLG) == null) {
                fArr14 = fArr13;
                i20 = 2;
                kgsd9xlp = null;
            } else {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        fArr14 = fArr13;
                        i20 = 2;
                        kgsd9xlp2 = 0;
                        break;
                    } else {
                        kgsd9xlp2 = it2.next();
                        i20 = 2;
                        fArr14 = fArr13;
                        if (((kGSD9xLP) kgsd9xlp2).ul9uLJUM == k2pIL3F2.VISUAL) {
                            break;
                        } else {
                            fArr13 = fArr14;
                        }
                    }
                }
                kgsd9xlp = kgsd9xlp2;
            }
            String str6 = kgsd9xlp != null ? (String) xke4AdRM2.ul9uLJUM.get(kgsd9xlp.f6rOkeW) : null;
            rFrZ8pfX rfrz8pfx = BVWVeKmIb.IlzY9q(lntan.O6GpiiET, str6) ? (rFrZ8pfX) lntan.rGxYDgGQl.get(str6) : null;
            int f6rOkeW9 = mqetx.f6rOkeW("uMapRequested");
            Integer valueOf8 = Integer.valueOf(f6rOkeW9);
            if (f6rOkeW9 < 0) {
                valueOf8 = null;
            }
            if (valueOf8 != null) {
                int intValue3 = valueOf8.intValue();
                float Ads_f9 = (str6 == null || str6.length() == 0) ? 0.0f : f4;
                iaknp4.getClass();
                GLES20.glUniform1f(intValue3, Ads_f9);
            }
            float f10 = rfrz8pfx == null ? 0.0f : f4;
            iaknp4.getClass();
            GLES20.glUniform1f(f6rOkeW8, f10);
            int f6rOkeW10 = mqetx.f6rOkeW("uMapRect");
            Integer valueOf9 = Integer.valueOf(f6rOkeW10);
            if (f6rOkeW10 < 0) {
                valueOf9 = null;
            }
            if (valueOf9 != null) {
                int intValue4 = valueOf9.intValue();
                if (rfrz8pfx == null || (fArr15 = rfrz8pfx.ul9uLJUM) == null) {
                    fArr15 = xuhRWx0Hg.xBmcM;
                }
                float f11 = fArr15[0];
                float f12 = fArr15[i16];
                float[] fArr30 = fArr15;
                float f13 = fArr30[i20];
                iaknp2 = iaknp;
                float f14 = fArr30[3];
                iaknp4.getClass();
                GLES20.glUniform4f(intValue4, f11, f12, f13, f14);
            } else {
                iaknp2 = iaknp;
            }
            int f6rOkeW11 = mqetx.f6rOkeW("uMap");
            Integer valueOf10 = Integer.valueOf(f6rOkeW11);
            if (f6rOkeW11 < 0) {
                valueOf10 = null;
            }
            if (valueOf10 != null) {
                int intValue5 = valueOf10.intValue();
                iaknp4.f6rOkeW(7);
                int i37 = rfrz8pfx != null ? rfrz8pfx.f6rOkeW : 0;
                iaknp4.getClass();
                GLES20.glBindTexture(3553, i37);
                iaknp4.getClass();
                GLES20.glUniform1i(intValue5, 7);
                iaknp4.f6rOkeW(0);
            }
        }
        int f6rOkeW12 = mqetx.f6rOkeW("uCompSize");
        Integer valueOf11 = Integer.valueOf(f6rOkeW12);
        if (f6rOkeW12 < 0) {
            valueOf11 = null;
        }
        if (valueOf11 != null) {
            GLES20.glUniform2f(valueOf11.intValue(), lntan.ezDzCv6.f6rOkeW.f6rOkeW * (fArr24 != null ? fArr24[0] : f4), lntan.ezDzCv6.f6rOkeW.whjgU * (fArr24 != null ? fArr24[i16] : f4));
        }
        int f6rOkeW13 = mqetx.f6rOkeW("uOverscanRect");
        Integer valueOf12 = Integer.valueOf(f6rOkeW13);
        if (f6rOkeW13 < 0) {
            valueOf12 = null;
        }
        if (valueOf12 != null) {
            int intValue6 = valueOf12.intValue();
            if (fArr25 == null) {
                fArr25 = NypfFTf;
            }
            GLES20.glUniform4f(intValue6, fArr25[0], fArr25[i16], fArr25[i20], fArr25[i19]);
        }
        int f6rOkeW14 = mqetx.f6rOkeW("uPyramidScale");
        Integer valueOf13 = Integer.valueOf(f6rOkeW14);
        if (f6rOkeW14 < 0) {
            valueOf13 = null;
        }
        if (valueOf13 != null) {
            GLES20.glUniform1f(valueOf13.intValue(), UI_f7);
        }
        int f6rOkeW15 = mqetx.f6rOkeW("uLayerBoxPx");
        Integer valueOf14 = Integer.valueOf(f6rOkeW15);
        if (f6rOkeW15 < 0) {
            valueOf14 = null;
        }
        if (valueOf14 != null) {
            int intValue7 = valueOf14.intValue();
            Float vMWSEP5G2 = vgE25n5N.vMWSEP5G(22, fArr);
            float floatValue = vMWSEP5G2 != null ? vMWSEP5G2.floatValue() : lntan.ezDzCv6.f6rOkeW.f6rOkeW;
            Float vMWSEP5G3 = vgE25n5N.vMWSEP5G(23, fArr);
            GLES20.glUniform2f(intValue7, floatValue, vMWSEP5G3 != null ? vMWSEP5G3.floatValue() : lntan.ezDzCv6.f6rOkeW.whjgU);
        }
        int f6rOkeW16 = mqetx.f6rOkeW("uFxInverse");
        Integer valueOf15 = Integer.valueOf(f6rOkeW16);
        if (f6rOkeW16 < 0) {
            valueOf15 = null;
        }
        if (valueOf15 != null) {
            int intValue8 = valueOf15.intValue();
            Map map = xke4AdRM.whjgU;
            Float vMWSEP5G4 = vgE25n5N.vMWSEP5G(22, fArr);
            float floatValue2 = vMWSEP5G4 != null ? vMWSEP5G4.floatValue() : lntan.ezDzCv6.f6rOkeW.f6rOkeW;
            Float vMWSEP5G5 = vgE25n5N.vMWSEP5G(23, fArr);
            float[] YjE2wtb2 = EffectDef_lpDEzQ097.YjE2wtb2(map, floatValue2, vMWSEP5G5 != null ? vMWSEP5G5.floatValue() : lntan.ezDzCv6.f6rOkeW.whjgU, lntan.ezDzCv6.f6rOkeW.f6rOkeW, lntan.ezDzCv6.f6rOkeW.whjgU);
            if (YjE2wtb2 == null) {
                YjE2wtb2 = new float[9];
            }
            c = 0;
            GLES20.glUniformMatrix3fv(intValue8, i16, false, YjE2wtb2, 0);
        } else {
            c = 0;
        }
        int i38 = mqetx.l844Z;
        if (i38 >= 0) {
            GLES20.glUniform2f(i38, fArr23 != null ? fArr23[c] : f4 / i4, fArr23 != null ? fArr23[1] : f4 / i5);
        }
        int i39 = mqetx.UgSSdblux;
        if (i39 >= 0) {
            GLES20.glUniform2f(i39, f4 / i2, f4 / i3);
        }
        int f6rOkeW17 = mqetx.f6rOkeW("uFoldTexelSize");
        Integer valueOf16 = Integer.valueOf(f6rOkeW17);
        if (f6rOkeW17 < 0) {
            valueOf16 = null;
        }
        if (valueOf16 != null) {
            GLES20.glUniform2f(valueOf16.intValue(), f4 / i2, f4 / i3);
        }
        int f6rOkeW18 = mqetx.f6rOkeW("uFoldWideTexelSize");
        Integer valueOf17 = Integer.valueOf(f6rOkeW18);
        if (f6rOkeW18 < 0) {
            valueOf17 = null;
        }
        if (valueOf17 != null) {
            DataModel_i21 = i17;
            GLES20.glUniform2f(valueOf17.intValue(), i17 > 0 ? f4 / DataModel_i21 : 0.0f, i32 > 0 ? f4 / i32 : 0.0f);
        } else {
            DataModel_i21 = i17;
        }
        int i40 = mqetx.HFMOOd6dn;
        if (i40 >= 0) {
            GLES20.glUniform1f(i40, ((int[]) lntan.LjzdkTaiR.getValue()) != null ? f4 : 0.3f);
        }
        int f6rOkeW19 = mqetx.f6rOkeW("uTime");
        Integer valueOf18 = Integer.valueOf(f6rOkeW19);
        if (f6rOkeW19 < 0) {
            valueOf18 = null;
        }
        if (valueOf18 != null) {
            GLES20.glUniform1f(valueOf18.intValue(), lntan.yzolvGg);
        }
        int f6rOkeW20 = mqetx.f6rOkeW("uTwitchPath[0]");
        Integer valueOf19 = Integer.valueOf(f6rOkeW20);
        if (f6rOkeW20 < 0) {
            valueOf19 = null;
        }
        if (valueOf19 != null) {
            int intValue9 = valueOf19.intValue();
            int i41 = jwkh1hh6.f6rOkeW;
            if (jwkh1hh6.ezDzCv6(xke4AdRM.whjgU)) {
                boolean z8 = lntan.LyrUgTu;
                Map map2 = xke4AdRM.whjgU;
                if (z8) {
                    map2 = H6OWkXZ5h.u7AVZt5("slideMotionBlur", Float.valueOf(TimelineKeyframeEngine.ezDzCv6), map2);
                }
                axyrfdbmm = jwkh1hh6.l844Z(map2, lntan.yzolvGg, lntan.ezDzCv6.f6rOkeW.ezDzCv6, i4, i5);
            } else {
                axyrfdbmm = null;
            }
            float[] fArr31 = axyrfdbmm != null ? (float[]) axyrfdbmm.ezDzCv6 : lntan.wZgCypW;
            fArr31.getClass();
            GLES20.glUniform4fv(intValue9, i18, fArr31, 0);
            GLES20.glUniform1f(mqetx.f6rOkeW("uTwitchCount"), axyrfdbmm != null ? axyrfdbmm.f6rOkeW : 0.0f);
            GLES20.glUniform1f(mqetx.f6rOkeW("uTwitchActive"), (axyrfdbmm == null || !axyrfdbmm.whjgU) ? 0.0f : f4);
        }
        int f6rOkeW21 = mqetx.f6rOkeW("uOpAspect");
        Integer valueOf20 = Integer.valueOf(f6rOkeW21);
        if (f6rOkeW21 < 0) {
            valueOf20 = null;
        }
        if (valueOf20 != null) {
            int intValue10 = valueOf20.intValue();
            Float vMWSEP5G6 = vgE25n5N.vMWSEP5G(22, fArr);
            float floatValue3 = vMWSEP5G6 != null ? vMWSEP5G6.floatValue() : i4;
            Float vMWSEP5G7 = vgE25n5N.vMWSEP5G(23, fArr);
            float floatValue4 = vMWSEP5G7 != null ? vMWSEP5G7.floatValue() : i5;
            GLES20.glUniform1f(intValue10, (floatValue3 <= TimelineKeyframeEngine.ezDzCv6 || floatValue4 <= TimelineKeyframeEngine.ezDzCv6) ? i4 / i5 : floatValue3 / floatValue4);
        }
        int f6rOkeW22 = mqetx.f6rOkeW("uOpHeight");
        Integer valueOf21 = Integer.valueOf(f6rOkeW22);
        if (f6rOkeW22 < 0) {
            valueOf21 = null;
        }
        if (valueOf21 != null) {
            int intValue11 = valueOf21.intValue();
            Float vMWSEP5G8 = vgE25n5N.vMWSEP5G(23, fArr);
            float floatValue5 = vMWSEP5G8 != null ? vMWSEP5G8.floatValue() : lntan.ezDzCv6.f6rOkeW.whjgU;
            if (floatValue5 < f4) {
                floatValue5 = f4;
            }
            GLES20.glUniform1f(intValue11, floatValue5);
        }
        int f6rOkeW23 = mqetx.f6rOkeW("uLayerDuration");
        Integer valueOf22 = Integer.valueOf(f6rOkeW23);
        if (f6rOkeW23 < 0) {
            valueOf22 = null;
        }
        if (valueOf22 != null) {
            GLES20.glUniform1f(valueOf22.intValue(), lntan.K9OlLG);
        }
        int i42 = mqetx.pCMOplmOO;
        if (i42 >= 0) {
            GLES20.glUniform4f(i42, fArr[0], fArr[1], fArr[i20], fArr[i19]);
        }
        if (fArr.length >= 22) {
            int f6rOkeW24 = mqetx.f6rOkeW("uLayerToLocal");
            Integer valueOf23 = Integer.valueOf(f6rOkeW24);
            if (f6rOkeW24 < 0) {
                valueOf23 = null;
            }
            if (valueOf23 != null) {
                i22 = 1;
                Ads_z4 = false;
                GLES20.glUniformMatrix3fv(valueOf23.intValue(), 1, false, fArr, 4);
            } else {
                i22 = 1;
                Ads_z4 = false;
            }
            int f6rOkeW25 = mqetx.f6rOkeW("uLocalToUv");
            Integer valueOf24 = Integer.valueOf(f6rOkeW25);
            if (f6rOkeW25 < 0) {
                valueOf24 = null;
            }
            if (valueOf24 != null) {
                GLES20.glUniformMatrix3fv(valueOf24.intValue(), i22, Ads_z4, fArr, 13);
            }
        } else {
            i22 = 1;
        }
        GLRender_iAknp iaknp5 = iaknp2;
        if (mqetx.ADIKda >= 0) {
            iaknp5.f6rOkeW(i22);
            i24 = 3553;
            GLES20.glBindTexture(3553, lntan.ezDzCv6.YjE2wtb2);
            GLES20.glUniform1i(mqetx.ADIKda, i22);
            i23 = 0;
            iaknp5.f6rOkeW(0);
        } else {
            i23 = 0;
            i24 = 3553;
        }
        if (mqetx.AAWjF6fH >= 0) {
            int i43 = i20;
            iaknp5.f6rOkeW(i43);
            GLES20.glBindTexture(i24, i6);
            GLES20.glUniform1i(mqetx.AAWjF6fH, i43);
            iaknp5.f6rOkeW(i23);
        }
        if (mqetx.QVd7WzeM >= 0) {
            int i44 = i19;
            iaknp5.f6rOkeW(i44);
            GLES20.glBindTexture(i24, i7);
            GLES20.glUniform1i(mqetx.QVd7WzeM, i44);
            iaknp5.f6rOkeW(i23);
        }
        int f6rOkeW26 = mqetx.f6rOkeW("uNeighbourFill");
        Integer valueOf25 = Integer.valueOf(f6rOkeW26);
        if (f6rOkeW26 < 0) {
            valueOf25 = null;
        }
        if (valueOf25 != null) {
            GLES20.glUniform1f(valueOf25.intValue(), z5 ? f4 : 0.0f);
        }
        int f6rOkeW27 = mqetx.f6rOkeW("uWideCopy");
        Integer valueOf26 = Integer.valueOf(f6rOkeW27);
        if (f6rOkeW27 < 0) {
            valueOf26 = null;
        }
        if (valueOf26 != null) {
            int intValue12 = valueOf26.intValue();
            boolean z9 = i15 != 0 && DataModel_i21 > 0 && i32 > 0;
            GLES20.glUniform1f(intValue12, z9 ? f4 : 0.0f);
            int f6rOkeW28 = mqetx.f6rOkeW("uWideTexelSize");
            Integer valueOf27 = Integer.valueOf(f6rOkeW28);
            if (f6rOkeW28 < 0) {
                valueOf27 = null;
            }
            if (valueOf27 != null) {
                GLES20.glUniform2f(valueOf27.intValue(), z9 ? f4 / DataModel_i21 : 0.0f, z9 ? f4 / i32 : 0.0f);
            }
            int f6rOkeW29 = mqetx.f6rOkeW("uWideFit");
            Integer valueOf28 = Integer.valueOf(f6rOkeW29);
            if (f6rOkeW29 < 0) {
                valueOf28 = null;
            }
            if (valueOf28 != null) {
                int intValue13 = valueOf28.intValue();
                if (z9 && fArr14 != null) {
                    float[] fArr32 = fArr14;
                    if (fArr32.length >= 4) {
                        fArr19 = fArr32;
                        GLES20.glUniform4f(intValue13, fArr19[0], fArr19[1], fArr19[2], fArr19[3]);
                    }
                }
                fArr19 = udFZ2CUi;
                GLES20.glUniform4f(intValue13, fArr19[0], fArr19[1], fArr19[2], fArr19[3]);
            }
            int f6rOkeW30 = mqetx.f6rOkeW("uWideSource");
            Integer valueOf29 = Integer.valueOf(f6rOkeW30);
            if (f6rOkeW30 < 0) {
                valueOf29 = null;
            }
            if (valueOf29 != null) {
                int intValue14 = valueOf29.intValue();
                iaknp5.f6rOkeW(4);
                GLES20.glBindTexture(3553, i15);
                GLES20.glUniform1i(intValue14, 4);
                iaknp5.f6rOkeW(0);
            }
        }
        int f6rOkeW31 = mqetx.f6rOkeW("uPreMotionOn");
        Integer valueOf30 = Integer.valueOf(f6rOkeW31);
        if (f6rOkeW31 < 0) {
            valueOf30 = null;
        }
        if (valueOf30 != null) {
            int intValue15 = valueOf30.intValue();
            float[] fArr33 = fArr21;
            boolean z10 = fArr33 != null;
            GLES20.glUniform1f(intValue15, z10 ? f4 : 0.0f);
            if (z10) {
                int f6rOkeW32 = mqetx.f6rOkeW("uPreMotion");
                Integer valueOf31 = Integer.valueOf(f6rOkeW32);
                if (f6rOkeW32 < 0) {
                    valueOf31 = null;
                }
                if (valueOf31 != null) {
                    iaknp5.VqSO4Lt(valueOf31.intValue(), 0, fArr33);
                }
            }
        }
        int f6rOkeW33 = mqetx.f6rOkeW("uStabOn");
        Integer valueOf32 = Integer.valueOf(f6rOkeW33);
        if (f6rOkeW33 < 0) {
            valueOf32 = null;
        }
        if (valueOf32 != null) {
            float[] fArr34 = fArr26;
            GLES20.glUniform1f(valueOf32.intValue(), fArr34 != null ? f4 : 0.0f);
            if (fArr34 != null) {
                int f6rOkeW34 = mqetx.f6rOkeW("uStabMap");
                Integer valueOf33 = Integer.valueOf(f6rOkeW34);
                if (f6rOkeW34 < 0) {
                    valueOf33 = null;
                }
                if (valueOf33 != null) {
                    GLES20.glUniformMatrix3fv(valueOf33.intValue(), 1, false, fArr34, 0);
                }
            }
        }
        int f6rOkeW35 = mqetx.f6rOkeW("uTileWindow");
        Integer valueOf34 = Integer.valueOf(f6rOkeW35);
        if (f6rOkeW35 < 0) {
            valueOf34 = null;
        }
        if (valueOf34 != null) {
            int intValue16 = valueOf34.intValue();
            if (fArr12 != null) {
                float[] fArr35 = fArr12;
                if (fArr35.length >= 4) {
                    fArr18 = fArr35;
                    if (fArr18 == null) {
                        GLES20.glUniform4f(intValue16, fArr18[0], fArr18[1], fArr18[2], fArr18[3]);
                    } else {
                        GLES20.glUniform4f(intValue16, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    }
                }
            }
            fArr18 = null;
            if (fArr18 == null) {
            }
        }
        int f6rOkeW36 = mqetx.f6rOkeW("uDepthSource");
        Integer valueOf35 = Integer.valueOf(f6rOkeW36);
        if (f6rOkeW36 < 0) {
            valueOf35 = null;
        }
        if (valueOf35 != null) {
            int intValue17 = valueOf35.intValue();
            float[] fArr36 = fArr28;
            if (fArr36 != null) {
                i28 = 3;
                float[] fArr37 = fArr36.length >= 3 ? fArr36 : null;
                if (fArr37 != null) {
                    fArr16 = fArr37;
                    if (z7) {
                        i29 = i34;
                        f5 = i29 != 0 ? 2.0f : f4;
                    } else {
                        f5 = 3.0f;
                        i29 = i34;
                    }
                    GLES20.glUniform1f(intValue17, f5);
                    f6rOkeW = mqetx.f6rOkeW("uDepthPlane");
                    valueOf = Integer.valueOf(f6rOkeW);
                    if (f6rOkeW < 0) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        GLES20.glUniform3f(valueOf.intValue(), fArr16[0], fArr16[1], fArr16[2]);
                    }
                    f6rOkeW2 = mqetx.f6rOkeW("uDepthRange");
                    valueOf2 = Integer.valueOf(f6rOkeW2);
                    if (f6rOkeW2 < 0) {
                        valueOf2 = null;
                    }
                    if (valueOf2 == null) {
                        int intValue18 = valueOf2.intValue();
                        float[] fArr38 = fArr29;
                        if (fArr38 != null) {
                            fArr17 = fArr38.length >= 2 ? fArr38 : null;
                            if (fArr17 != null) {
                                c2 = 1;
                                c3 = 0;
                                GLES20.glUniform2f(intValue18, fArr17[c3], fArr17[c2]);
                            }
                        }
                        float[] fArr39 = fArr16.length >= 5 ? fArr16 : null;
                        if (fArr39 != null) {
                            c3 = 0;
                            fArr17 = new float[]{fArr39[3], fArr39[4]};
                            c2 = 1;
                        } else {
                            float f15 = fArr16[0];
                            float f16 = fArr16[1] + f15;
                            float f17 = fArr16[2];
                            float f18 = f15 + f17;
                            float f19 = f17 + f16;
                            float max = Math.max(Math.max(f15, f16), Math.max(f18, f19));
                            float min = Math.min(Math.min(f15, f16), Math.min(f18, f19));
                            if (min < 0.01f) {
                                min = 0.01f;
                            }
                            float min2 = Math.min(min, Math.max(max, 0.01f));
                            float max2 = Math.max(max, 0.01f);
                            c3 = 0;
                            c2 = 1;
                            fArr17 = new float[]{min2, max2};
                        }
                        GLES20.glUniform2f(intValue18, fArr17[c3], fArr17[c2]);
                    } else {
                        c2 = 1;
                    }
                    f6rOkeW3 = mqetx.f6rOkeW("uBoxFromAlpha");
                    valueOf3 = Integer.valueOf(f6rOkeW3);
                    if (f6rOkeW3 < 0) {
                        valueOf3 = null;
                    }
                    if (valueOf3 != null) {
                        GLES20.glUniform1f(valueOf3.intValue(), (fArr36 == null || (vMWSEP5G = vgE25n5N.vMWSEP5G(5, fArr36)) == null) ? TimelineKeyframeEngine.ezDzCv6 : vMWSEP5G.floatValue());
                    }
                    f6rOkeW4 = mqetx.f6rOkeW("uDepthTex");
                    valueOf4 = Integer.valueOf(f6rOkeW4);
                    if (f6rOkeW4 < 0) {
                        valueOf4 = null;
                    }
                    if (valueOf4 != null) {
                        int intValue19 = valueOf4.intValue();
                        iaknp5.f6rOkeW(5);
                        GLES20.glBindTexture(3553, i29);
                        GLES20.glUniform1i(intValue19, 5);
                        iaknp5.f6rOkeW(0);
                    }
                }
            } else {
                i28 = 3;
            }
            fArr16 = new float[i28];
            fArr16[0] = f4;
            fArr16[1] = 0.0f;
            fArr16[2] = 0.0f;
            if (z7) {
            }
            GLES20.glUniform1f(intValue17, f5);
            f6rOkeW = mqetx.f6rOkeW("uDepthPlane");
            valueOf = Integer.valueOf(f6rOkeW);
            if (f6rOkeW < 0) {
            }
            if (valueOf != null) {
            }
            f6rOkeW2 = mqetx.f6rOkeW("uDepthRange");
            valueOf2 = Integer.valueOf(f6rOkeW2);
            if (f6rOkeW2 < 0) {
            }
            if (valueOf2 == null) {
            }
            f6rOkeW3 = mqetx.f6rOkeW("uBoxFromAlpha");
            valueOf3 = Integer.valueOf(f6rOkeW3);
            if (f6rOkeW3 < 0) {
            }
            if (valueOf3 != null) {
            }
            f6rOkeW4 = mqetx.f6rOkeW("uDepthTex");
            valueOf4 = Integer.valueOf(f6rOkeW4);
            if (f6rOkeW4 < 0) {
            }
            if (valueOf4 != null) {
            }
        } else {
            c2 = 1;
        }
        int f6rOkeW37 = mqetx.f6rOkeW("uPostMotionOn");
        Integer valueOf36 = Integer.valueOf(f6rOkeW37);
        if (f6rOkeW37 < 0) {
            valueOf36 = null;
        }
        if (valueOf36 != null) {
            int intValue20 = valueOf36.intValue();
            float[] fArr40 = fArr22;
            if (fArr40 == null) {
                c2 = 0;
            }
            iaknp5.K9OlLG(c2 != 0 ? f4 : TimelineKeyframeEngine.ezDzCv6, intValue20);
            if (c2 != 0) {
                int f6rOkeW38 = mqetx.f6rOkeW("uPostMotion");
                Integer valueOf37 = Integer.valueOf(f6rOkeW38);
                if (f6rOkeW38 < 0) {
                    valueOf37 = null;
                }
                if (valueOf37 != null) {
                    iaknp5.VqSO4Lt(valueOf37.intValue(), 0, fArr40);
                }
            }
        }
        int f6rOkeW39 = mqetx.f6rOkeW("uFoldFade");
        Integer valueOf38 = Integer.valueOf(f6rOkeW39);
        if (f6rOkeW39 < 0) {
            valueOf38 = null;
        }
        if (valueOf38 != null) {
            iaknp5.K9OlLG(EffectDef_p54LN8d.j8bBm6Bc(f6, TimelineKeyframeEngine.ezDzCv6, f4), valueOf38.intValue());
        }
        String str7 = "Map";
        String str8 = "_";
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            int i45 = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i46 = i45 + 1;
                if (i45 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                dVdZJMa dvdzjma = (dVdZJMa) next;
                if (dvdzjma instanceof EMCXCea) {
                    int f6rOkeW40 = mqetx.f6rOkeW(("uFold" + i45 + "_").concat("Map"));
                    Integer valueOf39 = Integer.valueOf(f6rOkeW40);
                    if (f6rOkeW40 < 0) {
                        valueOf39 = null;
                    }
                    if (valueOf39 != null) {
                        iaknp5.VqSO4Lt(valueOf39.intValue(), 0, ((EMCXCea) dvdzjma).f6rOkeW);
                    }
                    it = it3;
                } else {
                    if (!(dvdzjma instanceof wZSTQrWb)) {
                        throw new FVZOGnye(3, (byte) 0);
                    }
                    wZSTQrWb wzstqrwb2 = (wZSTQrWb) dvdzjma;
                    EffectDef_kpF3wsvz.YjE2wtb2(lntan.whjgU, wzstqrwb2.f6rOkeW(), wzstqrwb2.whjgU.ezDzCv6(), lntan.yzolvGg, new SLua6ZE(mqetx, 12), lwH0w.ADIKda(i45, "uFold", "_"), 0, false, wzstqrwb2.ezDzCv6, 192);
                    lntan.l844Z(mqetx, f2, lwH0w.ADIKda(i45, "uFold", "_"));
                    List list5 = wzstqrwb2.f6rOkeW().ul9uLJUM;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = list5.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        Iterator it5 = it4;
                        Iterator it6 = it3;
                        if (!wzstqrwb2.f6rOkeW().nccOKIk2y.contains(((uPO8W) next2).ezDzCv6())) {
                            arrayList4.add(next2);
                        }
                        it4 = it5;
                        it3 = it6;
                    }
                    it = it3;
                    int size2 = arrayList4.size();
                    int i47 = 0;
                    while (i47 < size2) {
                        Object obj3 = arrayList4.get(i47);
                        int i48 = i47 + 1;
                        uPO8W upo8w = (uPO8W) obj3;
                        upo8w.getClass();
                        int i49 = size2;
                        ArrayList arrayList5 = arrayList4;
                        int f6rOkeW41 = mqetx.f6rOkeW(("uFold" + i45 + "_").concat(FrFCZD.IlzY9q(upo8w.K9OlLG, "u")));
                        Integer valueOf40 = Integer.valueOf(f6rOkeW41);
                        if (f6rOkeW41 < 0) {
                            valueOf40 = null;
                        }
                        if (valueOf40 != null) {
                            int intValue21 = valueOf40.intValue();
                            i27 = i48;
                            Float f20 = (Float) wzstqrwb2.whjgU.ezDzCv6().get(upo8w.ezDzCv6());
                            iaknp5.K9OlLG(f20 != null ? f20.floatValue() : upo8w.ezDzCv6, intValue21);
                        } else {
                            i27 = i48;
                        }
                        size2 = i49;
                        arrayList4 = arrayList5;
                        i47 = i27;
                    }
                }
                it3 = it;
                i45 = i46;
            }
        }
        ArrayList arrayList6 = arrayList2;
        if (arrayList6 != null) {
            int size3 = arrayList6.size();
            int i50 = 0;
            int DataModel_i51 = 0;
            while (DataModel_i51 < size3) {
                Object obj4 = arrayList6.get(DataModel_i51);
                DataModel_i51++;
                int UI_i52 = i50 + 1;
                if (i50 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                dVdZJMa dvdzjma2 = (dVdZJMa) obj4;
                String ADIKda = lwH0w.ADIKda(i50, "uSource", str8);
                if (dvdzjma2 instanceof EMCXCea) {
                    int f6rOkeW42 = mqetx.f6rOkeW(ADIKda.concat(str7));
                    Integer valueOf41 = Integer.valueOf(f6rOkeW42);
                    if (f6rOkeW42 < 0) {
                        valueOf41 = null;
                    }
                    if (valueOf41 != null) {
                        iaknp5.VqSO4Lt(valueOf41.intValue(), 0, ((EMCXCea) dvdzjma2).f6rOkeW);
                    }
                    i25 = size3;
                    str2 = str7;
                    str3 = str8;
                } else {
                    if (!(dvdzjma2 instanceof wZSTQrWb)) {
                        throw new FVZOGnye(3, (byte) 0);
                    }
                    wZSTQrWb wzstqrwb3 = (wZSTQrWb) dvdzjma2;
                    i25 = size3;
                    EffectDef_kpF3wsvz.YjE2wtb2(lntan.whjgU, wzstqrwb3.f6rOkeW(), wzstqrwb3.whjgU.ezDzCv6(), lntan.yzolvGg, new SLua6ZE(mqetx, 13), ADIKda, 0, false, null, 448);
                    String str9 = ADIKda;
                    lntan.l844Z(mqetx, f2, str9);
                    List list6 = wzstqrwb3.f6rOkeW().ul9uLJUM;
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj5 : list6) {
                        String str10 = str7;
                        String str11 = str8;
                        if (!wzstqrwb3.f6rOkeW().nccOKIk2y.contains(((uPO8W) obj5).ezDzCv6())) {
                            arrayList7.add(obj5);
                        }
                        str7 = str10;
                        str8 = str11;
                    }
                    str2 = str7;
                    str3 = str8;
                    int size4 = arrayList7.size();
                    int i53 = 0;
                    while (i53 < size4) {
                        Object obj6 = arrayList7.get(i53);
                        i53++;
                        uPO8W upo8w2 = (uPO8W) obj6;
                        int f6rOkeW43 = mqetx.f6rOkeW(str9.concat(FrFCZD.IlzY9q(upo8w2.K9OlLG, "u")));
                        Integer valueOf42 = Integer.valueOf(f6rOkeW43);
                        if (f6rOkeW43 < 0) {
                            valueOf42 = null;
                        }
                        if (valueOf42 != null) {
                            int intValue22 = valueOf42.intValue();
                            str4 = str9;
                            i26 = size4;
                            Float f21 = (Float) wzstqrwb3.whjgU.ezDzCv6().get(upo8w2.ezDzCv6());
                            iaknp5.K9OlLG(f21 != null ? f21.floatValue() : upo8w2.ezDzCv6, intValue22);
                        } else {
                            str4 = str9;
                            i26 = size4;
                        }
                        size4 = i26;
                        str9 = str4;
                    }
                }
                size3 = i25;
                str7 = str2;
                str8 = str3;
                i50 = UI_i52;
            }
        }
        EffectDef_kpF3wsvz.YjE2wtb2(lntan.whjgU, obpsH, xke4AdRM.ezDzCv6(), lntan.yzolvGg, new SLua6ZE(mqetx, 14), null, lntan.ezDzCv6.f6rOkeW.whjgU(), lntan.LyrUgTu, rzxh6a52, 32);
        lntan.l844Z(mqetx, f2, "u");
        List list7 = obpsH.ul9uLJUM;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj7 : list7) {
            if (!obpsH.nccOKIk2y.contains(((uPO8W) obj7).ezDzCv6())) {
                arrayList8.add(obj7);
            }
        }
        int size5 = arrayList8.size();
        int i54 = 0;
        while (i54 < size5) {
            Object obj8 = arrayList8.get(i54);
            i54++;
            uPO8W upo8w3 = (uPO8W) obj8;
            int f6rOkeW44 = mqetx.f6rOkeW(upo8w3.K9OlLG);
            if (f6rOkeW44 >= 0) {
                Float f22 = (Float) xke4AdRM.ezDzCv6().get(upo8w3.ezDzCv6());
                float floatValue6 = f22 != null ? f22.floatValue() : upo8w3.ezDzCv6;
                int floatToRawIntBits = Float.floatToRawIntBits(floatValue6);
                HashMap hashMap = mqetx.yzolvGg;
                Integer num = (Integer) hashMap.get(Integer.valueOf(f6rOkeW44));
                if (num == null || num.intValue() != floatToRawIntBits) {
                    mqetx.LyrUgTu.whjgU.getClass();
                    GLES20.glUniform1f(f6rOkeW44, floatValue6);
                    hashMap.put(Integer.valueOf(f6rOkeW44), Integer.valueOf(floatToRawIntBits));
                }
            }
        }
        if (obpsH.wZgCypW != null) {
            lntan.ezDzCv6(mqetx, obpsH, xke4AdRM, str5.length() == 0 ? obpsH.ezDzCv6() : str5);
        }
        if (obpsH.VqSO4Lt != null) {
            if (str5.length() == 0) {
                str5 = obpsH.ezDzCv6();
            }
            lntan.ul9uLJUM(mqetx, obpsH, xke4AdRM, str5);
        }
        iaknp5.QVd7WzeM(mqetx.whjgU);
        GLRender_iAknp.whjgU(lntan.whjgU, mqetx.whjgU, yd76zTXPk.f6rOkeW());
        iaknp5.QVd7WzeM(mqetx.ezDzCv6);
        GLRender_iAknp.whjgU(lntan.whjgU, mqetx.ezDzCv6, yd76zTXPk.whjgU);
        GLES20.glDrawArrays(5, 0, 4);
        iaknp5.ADIKda(mqetx.whjgU);
        iaknp5.ADIKda(mqetx.ezDzCv6);
    }

    public static boolean Nz1TwXGk(wrznDVW wrzndvw) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        return ((bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof CHcog) || EffectDef_kpF3wsvz.efpUr(bR5hKZl9, xnXlp.f6rOkeW) || pE6DD.VqSO4Lt(wrzndvw)) ? false : true;
    }

    public static final void UgSSdblux(HashSet hashSet, Map map, long j, long j2, GLRender_lntaN lntan, Map map2, Map map3, ArrayList arrayList, List list, wrznDVW wrzndvw) {
        String str = wrzndvw.f6rOkeW;
        if (hashSet.add(str)) {
            Map map4 = map;
            if (EffectDef_kpF3wsvz.efpUr(map4.get(str), Boolean.FALSE)) {
                return;
            }
            long j3 = j;
            long j4 = j2;
            if (wrzndvw.K9OlLG(j3, j4)) {
                Map map5 = map2;
                Map map6 = map3;
                if (j8bBm6Bc(wrzndvw, map5, map6)) {
                    if (!(wrzndvw.ul9uLJUM instanceof WqvhZ9)) {
                        if (Nz1TwXGk(wrzndvw)) {
                            arrayList.add(wrzndvw);
                            return;
                        }
                        return;
                    }
                    if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                        arrayList.add(wrzndvw);
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                            arrayList2.add(obj);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        UgSSdblux(hashSet, map4, j3, j4, lntan, map5, map6, arrayList, list, (wrznDVW) arrayList2.get(i));
                        map4 = map;
                        j3 = j;
                        j4 = j2;
                        map5 = map2;
                        map6 = map3;
                    }
                }
            }
        }
    }

    public static final awtYwvbE UhKhm3qDn(float[] fArr, NAQmzX nAQmzX, float f, float f2) {
        float f3 = (fArr[18] * f2) + (fArr[15] * f) + fArr[21];
        if (f3 <= 1.0E-6f) {
            return null;
        }
        return new awtYwvbE(nAQmzX.f6rOkeW((((fArr[16] * f2) + (fArr[13] * f)) + fArr[19]) / f3), nAQmzX.whjgU((((fArr[17] * f2) + (fArr[14] * f)) + fArr[20]) / f3));
    }

    public static boolean j8bBm6Bc(wrznDVW wrzndvw, Map map, Map map2) {
        DSuqhX dSuqhX = (DSuqhX) map2.get(wrzndvw.f6rOkeW);
        if ((dSuqhX != null ? dSuqhX.ul9uLJUM : 0) == 0) {
            m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            if (m9fuur.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f) > 0.002f) {
                return true;
            }
        }
        return false;
    }

    public static final void oi1me3gJ(List list, HashSet hashSet, Map map, Map map2, long j, long j2, GLRender_lntaN lntan, Map map3, Map map4, float[] fArr, DataModel_TXEfk3 tXEfk3, String str) {
        Map map5 = map;
        GLRender_lntaN lntan2 = lntan;
        Map map6 = map3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            String str2 = wrzndvw.AAWjF6fH;
            String str3 = wrzndvw.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(str2, str)) {
                if (hashSet.add(str3)) {
                    DSuqhX dSuqhX = (DSuqhX) map5.get(str3);
                    if ((dSuqhX != null ? dSuqhX.ul9uLJUM : 0) == 0) {
                        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                        if (!(bR5hKZl9 instanceof p1HJVeMJ1) && !(bR5hKZl9 instanceof Qcmk62) && !(bR5hKZl9 instanceof hXQHzPE1) && !(bR5hKZl9 instanceof CHcog)) {
                            if (!EffectDef_kpF3wsvz.efpUr(bR5hKZl9, xnXlp.f6rOkeW)) {
                                if (bR5hKZl9 instanceof WqvhZ9) {
                                    if (!EffectDef_kpF3wsvz.efpUr(map2.get(str3), Boolean.FALSE) && wrzndvw.K9OlLG(j, j2)) {
                                        if (!xuhRWx0Hg.HFMOOd6dn(wrzndvw, map6, map5)) {
                                            if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                                                rinpGNjq6(fArr, tXEfk3, lntan2.QVd7WzeM(wrzndvw, map6));
                                            } else if (pE6DD.l844Z(wrzndvw)) {
                                                oi1me3gJ(list, hashSet, map5, map2, j, j2, lntan2, map6, map4, fArr, tXEfk3, wrzndvw.f6rOkeW);
                                            }
                                        }
                                    }
                                    map5 = map;
                                    map6 = map3;
                                } else {
                                    GLRender_lntaN lntan3 = lntan2;
                                    if (xuhRWx0Hg.AAWjF6fH(wrzndvw, j, j2, map2, map6, map5, map4)) {
                                        rinpGNjq6(fArr, tXEfk3, lntan3.QVd7WzeM(wrzndvw, map6));
                                    }
                                    map5 = map;
                                    lntan2 = lntan3;
                                }
                            }
                        }
                    }
                }
            }
            map5 = map;
        }
    }

    public static final float rGxYDgGQl(Map map, ObpsH obpsH, String str, float f) {
        Float f2 = (Float) map.get(str);
        if (f2 != null) {
            return f2.floatValue();
        }
        uPO8W l844Z = obpsH.l844Z(str);
        Float valueOf = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
        return valueOf != null ? valueOf.floatValue() : f;
    }

    public static final void rinpGNjq6(float[] fArr, DataModel_TXEfk3 tXEfk3, float[] fArr2) {
        if (fArr2 == null || fArr2.length < 2) {
            return;
        }
        float f = fArr2[0];
        if (f < fArr[0]) {
            fArr[0] = f;
        }
        float f2 = fArr2[1];
        if (f2 > fArr[1]) {
            fArr[1] = f2;
        }
        tXEfk3.ADIKda = true;
    }

    public static GLRender_MQETX u7AVZt5(GLRender_lntaN lntan, String str, int i, Rq51cP rq51cP) {
        return lntan.ul9uLJUM.f6rOkeW(str, i, rq51cP, "", new KdoVZ(4));
    }

    public static final WorkMgr_w0 wDcZsq(GLRender_lntaN lntan, wrznDVW wrzndvw, List list, Map map, long j, long j2, Map map2, Map map3, Map map4) {
        float[] CaRhJh1 = lntan.CaRhJh1(wrzndvw, null, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6}, list, map, j, j2, map2, map3, map4);
        return new WorkMgr_w0(0, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, CaRhJh1[0], CaRhJh1[1], TimelineKeyframeEngine.ezDzCv6}, (float[]) null);
    }

    public static final boolean wZgCypW(GLRender_lntaN lntan, XsWV7 xsWV7, ObpsH obpsH, pAIEn9G6 paien9g6) {
        Object qTFpCLH;
        try {
            qTFpCLH = Boolean.valueOf(xsWV7.f6rOkeW(paien9g6));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        return ((Boolean) qTFpCLH).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0103, code lost:
    
        if (r11.ul9uLJUM == 1.0f) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04aa  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A05T2PMh(List list, V0kqJS v0kqJS, float[] fArr, NAQmzX nAQmzX) {
        NAQmzX nAQmzX2;
        char c;
        wrznDVW wrzndvw;
        char c2;
        Iterator it;
        float f;
        float f2;
        HashMap hashMap;
        ArrayList arrayList;
        String str;
        iVS3chowX ivs3chowx;
        HashMap hashMap2;
        float f3;
        float f4;
        float f5;
        float f6;
        String str2;
        NAQmzX nAQmzX3;
        float UI_f7;
        wrznDVW wrzndvw2;
        NAQmzX nAQmzX4;
        float f8;
        int i;
        GLRender_lntaN lntan;
        float Ads_f9;
        awtYwvbE awtywvbe;
        float[] fArr2;
        awtYwvbE awtywvbe2;
        float[] fArr3;
        int i2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float[] fArr4;
        int i3;
        float f15;
        float f16;
        ArrayList krCyMP;
        float f17;
        float f18;
        float f19;
        float[] fArr5;
        awtYwvbE ADIKda;
        int i4;
        float f20;
        float[] fArr6;
        float[] fArr7;
        ArrayList arrayList2;
        GLRender_lntaN lntan2 = this;
        float[] fArr8 = fArr;
        HashMap hashMap3 = new HashMap(list.size());
        char c3 = '\n';
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            if (hashMap3.containsKey(str3)) {
                ivs3chowx = (iVS3chowX) hashMap3.get(str3);
                hashMap = hashMap3;
                arrayList2 = arrayList3;
                c2 = c3;
                it = it2;
            } else {
                if (!EffectDef_kpF3wsvz.efpUr(str3, v0kqJS.f6rOkeW.f6rOkeW)) {
                    rFrZ8pfX rfrz8pfx = lntan2.O6GpiiET.contains(str3) ? (rFrZ8pfX) lntan2.rGxYDgGQl.get(str3) : null;
                    if (rfrz8pfx != null && (nAQmzX2 = rfrz8pfx.l844Z) != null) {
                        float f21 = nAQmzX2.whjgU;
                        float f22 = nAQmzX2.f6rOkeW;
                        float[] fArr9 = rfrz8pfx.ul9uLJUM;
                        char c4 = 22;
                        if (fArr9.length >= 22) {
                            Iterator it3 = v0kqJS.ADIKda.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    c = c4;
                                    wrzndvw = 0;
                                    break;
                                }
                                wrzndvw = it3.next();
                                c = c4;
                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) wrzndvw).f6rOkeW, str3)) {
                                    break;
                                }
                                c4 = c;
                            }
                            wrznDVW wrzndvw3 = wrzndvw;
                            if (wrzndvw3 != null) {
                                m9fuUr m9fuur = wrzndvw3.l844Z;
                                c2 = c3;
                                BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                                boolean Ads_z = bR5hKZl9 instanceof WqvhZ9;
                                it = it2;
                                if (Ads_z) {
                                    f2 = 1.0f;
                                    m9fuUr m9fuur2 = (m9fuUr) v0kqJS.pCMOplmOO.get(str3);
                                    if (m9fuur2 == null) {
                                        m9fuur2 = m9fuur;
                                    }
                                    f = f21;
                                    if (!pE6DD.ETXmI(wrzndvw3, m9fuur2, !lntan2.ezDzCv6.whjgU.equals(ixiNe.ADIKda))) {
                                        if (!pE6DD.UgSSdblux(wrzndvw3)) {
                                            if (m9fuur2.f6rOkeW == TimelineKeyframeEngine.ezDzCv6) {
                                                if (m9fuur2.whjgU == TimelineKeyframeEngine.ezDzCv6) {
                                                    if (m9fuur2.l844Z == TimelineKeyframeEngine.ezDzCv6) {
                                                        if (m9fuur2.ezDzCv6 == 1.0f) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    hashMap = hashMap3;
                                    arrayList = arrayList3;
                                    str = str3;
                                    ivs3chowx = null;
                                    hashMap.put(str, ivs3chowx);
                                    arrayList2 = arrayList;
                                } else {
                                    f = f21;
                                    f2 = 1.0f;
                                }
                                boolean z2 = Ads_z || (bR5hKZl9 instanceof uPkbNEF);
                                if (bR5hKZl9 instanceof uPkbNEF) {
                                    f5 = f22;
                                    f6 = f;
                                } else {
                                    if (z2) {
                                        f3 = nAQmzX2.l844Z;
                                        f4 = nAQmzX2.UgSSdblux;
                                    } else if (fArr9.length >= 24) {
                                        f3 = fArr9[c];
                                        f4 = fArr9[23];
                                    } else {
                                        hashMap2 = hashMap3;
                                        arrayList = arrayList3;
                                        str = str3;
                                        ivs3chowx = null;
                                        hashMap = hashMap2;
                                        hashMap.put(str, ivs3chowx);
                                        arrayList2 = arrayList;
                                    }
                                    f5 = f3;
                                    f6 = f4;
                                }
                                if (f5 <= TimelineKeyframeEngine.ezDzCv6 || f6 <= TimelineKeyframeEngine.ezDzCv6) {
                                    hashMap2 = hashMap3;
                                    arrayList = arrayList3;
                                    str2 = str3;
                                } else {
                                    Map map = v0kqJS.pCMOplmOO;
                                    if (z2) {
                                        i = 0;
                                        awtYwvbE whjgU = whjgU(wrzndvw3, map, v0kqJS.HFMOOd6dn, nAQmzX, v0kqJS.ADIKda);
                                        if (whjgU != null) {
                                            float f23 = whjgU.f6rOkeW;
                                            float f24 = whjgU.whjgU;
                                            nAQmzX3 = nAQmzX;
                                            nAQmzX4 = nAQmzX2;
                                            Ads_f9 = f6;
                                            lntan = this;
                                            UI_f7 = f22;
                                            wrzndvw2 = wrzndvw3;
                                            f8 = f5;
                                            awtywvbe = l2o9aG.AAWjF6fH(fArr9, f8, Ads_f9, nAQmzX4, f23, f24);
                                            if (awtywvbe == null) {
                                                hashMap = hashMap3;
                                                arrayList = arrayList3;
                                                str = str3;
                                                ivs3chowx = null;
                                                hashMap.put(str, ivs3chowx);
                                                arrayList2 = arrayList;
                                            } else {
                                                fArr2 = fArr9;
                                            }
                                        }
                                        hashMap = hashMap3;
                                        arrayList = arrayList3;
                                        str = str3;
                                        ivs3chowx = null;
                                        hashMap.put(str, ivs3chowx);
                                        arrayList2 = arrayList;
                                    } else {
                                        nAQmzX3 = nAQmzX;
                                        UI_f7 = f22;
                                        wrzndvw2 = wrzndvw3;
                                        nAQmzX4 = nAQmzX2;
                                        f8 = f5;
                                        i = 0;
                                        lntan = this;
                                        Ads_f9 = f6;
                                        m9fuUr m9fuur3 = (m9fuUr) map.get(str3);
                                        if (m9fuur3 != null) {
                                            m9fuur = m9fuur3;
                                        }
                                        fArr2 = fArr9;
                                        awtywvbe = new awtYwvbE(m9fuur.HFMOOd6dn * f8, m9fuur.pCMOplmOO * Ads_f9);
                                    }
                                    if (Ads_z) {
                                        f11 = 8.5070587E37f;
                                        f10 = -8.5070587E37f;
                                        awtywvbe2 = awtywvbe;
                                        arrayList = arrayList3;
                                        f13 = -8.5070587E37f;
                                        fArr3 = fArr2;
                                        f12 = 8.5070587E37f;
                                        i2 = 2;
                                    } else if (z2) {
                                        float[] vnhhF08tq2 = lntan.vnhhF08tq(str3, v0kqJS, nAQmzX3);
                                        if (vnhhF08tq2 != null) {
                                            int i5 = i;
                                            float f25 = -3.4028235E38f;
                                            float f26 = -3.4028235E38f;
                                            float f27 = Float.MAX_VALUE;
                                            float f28 = Float.MAX_VALUE;
                                            int i6 = 2;
                                            for (int i7 = 4; i5 < i7; i7 = 4) {
                                                int Ads_i8 = i6;
                                                float[] fArr10 = fArr2;
                                                int UI_i9 = i5;
                                                awtYwvbE awtywvbe3 = awtywvbe;
                                                ArrayList arrayList4 = arrayList3;
                                                awtYwvbE AAWjF6fH = l2o9aG.AAWjF6fH(fArr10, f8, Ads_f9, nAQmzX4, i5 % 2 == 0 ? vnhhF08tq2[i] : vnhhF08tq2[i6], i5 < Ads_i8 ? vnhhF08tq2[1] : vnhhF08tq2[3]);
                                                if (AAWjF6fH != null) {
                                                    float f29 = AAWjF6fH.whjgU;
                                                    float f30 = AAWjF6fH.f6rOkeW;
                                                    f27 = Math.min(f27, f30);
                                                    f25 = Math.max(f25, f30);
                                                    f28 = Math.min(f28, f29);
                                                    f26 = Math.max(f26, f29);
                                                }
                                                int i10 = UI_i9 + 1;
                                                fArr2 = fArr10;
                                                i5 = i10;
                                                awtywvbe = awtywvbe3;
                                                arrayList3 = arrayList4;
                                                i6 = Ads_i8;
                                            }
                                            awtywvbe2 = awtywvbe;
                                            arrayList = arrayList3;
                                            fArr3 = fArr2;
                                            i2 = i6;
                                            f13 = f28;
                                            float f31 = f25;
                                            if (f31 > f27 && f26 > f13) {
                                                f11 = f31;
                                                f10 = f27;
                                                f12 = f26;
                                            }
                                        } else {
                                            awtywvbe2 = awtywvbe;
                                            arrayList = arrayList3;
                                            fArr3 = fArr2;
                                            i2 = 2;
                                        }
                                        f11 = f8;
                                        f12 = Ads_f9;
                                        f13 = 0.0f;
                                        f10 = 0.0f;
                                    } else {
                                        awtywvbe2 = awtywvbe;
                                        arrayList = arrayList3;
                                        fArr3 = fArr2;
                                        i2 = 2;
                                        float VlVBNV4cW = lntan.wG8XtF().VlVBNV4cW(wrzndvw2, (int) f8, (int) Ads_f9);
                                        f10 = -VlVBNV4cW;
                                        f11 = f8 + VlVBNV4cW;
                                        f12 = Ads_f9 + VlVBNV4cW;
                                        f13 = f10;
                                    }
                                    float[] fArr11 = (float[]) lntan.IexGxNR.get(str3);
                                    if (fArr11 != null) {
                                        float f32 = UI_f7 / 2.0f;
                                        float f33 = f / 2.0f;
                                        float f34 = f10;
                                        float f35 = f13;
                                        float f36 = f34;
                                        int i11 = i;
                                        while (true) {
                                            fArr7 = fArr3;
                                            if (i11 >= 4) {
                                                break;
                                            }
                                            float f37 = (i11 % 2 == 0 ? fArr11[i] : fArr11[i2]) + f32;
                                            float f38 = (i11 < i2 ? fArr11[1] : fArr11[3]) + f33;
                                            int i12 = i11;
                                            fArr3 = fArr7;
                                            float[] fArr12 = fArr11;
                                            float f39 = f36;
                                            HashMap hashMap4 = hashMap3;
                                            float f40 = f32;
                                            float f41 = f11;
                                            float f42 = f12;
                                            awtYwvbE AAWjF6fH2 = l2o9aG.AAWjF6fH(fArr3, f8, Ads_f9, nAQmzX4, f37, f38);
                                            if (AAWjF6fH2 == null) {
                                                f12 = f42;
                                                f11 = f41;
                                            } else {
                                                float f43 = AAWjF6fH2.whjgU;
                                                float f44 = AAWjF6fH2.f6rOkeW;
                                                f39 = Math.min(f39, f44);
                                                float max = Math.max(f41, f44);
                                                f35 = Math.min(f35, f43);
                                                f11 = max;
                                                f12 = Math.max(f42, f43);
                                            }
                                            f36 = f39;
                                            i11 = i12 + 1;
                                            fArr11 = fArr12;
                                            f32 = f40;
                                            hashMap3 = hashMap4;
                                            i2 = 2;
                                        }
                                        float f45 = f36;
                                        fArr3 = fArr7;
                                        f13 = f35;
                                        f10 = f45;
                                    }
                                    hashMap2 = hashMap3;
                                    float f46 = f11;
                                    float f47 = f12;
                                    Set set = Zuh1Rq.f6rOkeW;
                                    float[] ezDzCv6 = Zuh1Rq.ezDzCv6(rfrz8pfx.whjgU, rfrz8pfx.ezDzCv6, fArr3);
                                    List list2 = (List) v0kqJS.ETXmI.get(str3);
                                    if (list2 == null) {
                                        list2 = iSrlW8ZYG.ADIKda;
                                    }
                                    float f48 = f8;
                                    float l844Z = l2o9aG.l844Z(l2o9aG.pCMOplmOO(list2), rfrz8pfx.whjgU, rfrz8pfx.ezDzCv6, f48, Ads_f9, ezDzCv6[i], ezDzCv6[1]);
                                    float f49 = f10 - l844Z;
                                    float f50 = f13 - l844Z;
                                    float f51 = f46 + l844Z;
                                    float f52 = f47 + l844Z;
                                    if (!z2 && !list2.isEmpty()) {
                                        Iterator it4 = list2.iterator();
                                        while (it4.hasNext()) {
                                            Xke4AdRM xke4AdRM = (Xke4AdRM) it4.next();
                                            xke4AdRM.getClass();
                                            Iterator it5 = it4;
                                            String str4 = xke4AdRM.f6rOkeW;
                                            str4.getClass();
                                            f14 = Ads_f9;
                                            if ((!str4.equals("camera_shake") && Timeline_an1.jFnKp(str4)) || str4.equals("stretch_axis")) {
                                                if (str4.equals("twitch")) {
                                                    List list3 = rU4Rk7QB.f6rOkeW;
                                                    if (!rU4Rk7QB.f6rOkeW(xke4AdRM.whjgU)) {
                                                    }
                                                }
                                                float[] v1apS = lntan.v1apS(list2, fArr3);
                                                if (v1apS != null) {
                                                    fArr4 = EffectDef_kkE67MZZm.VqSO4Lt(v1apS);
                                                    if (fArr4 != null) {
                                                        float[] fArr13 = new float[8];
                                                        fArr13[i] = f49;
                                                        fArr13[1] = f50;
                                                        fArr13[2] = f51;
                                                        fArr13[3] = f50;
                                                        fArr13[4] = f49;
                                                        fArr13[5] = f52;
                                                        fArr13[6] = f51;
                                                        fArr13[7] = f52;
                                                        i3 = 8;
                                                        int i13 = i;
                                                        for (int i14 = 4; i13 < i14; i14 = 4) {
                                                            int i15 = i13 * 2;
                                                            float f53 = fArr13[i15] / f48;
                                                            float f54 = fArr13[i15 + 1] / f14;
                                                            float f55 = (fArr3[18] * f54) + (fArr3[15] * f53) + fArr3[21];
                                                            if (f55 > 1.0E-6f) {
                                                                float f56 = (((fArr3[16] * f54) + (fArr3[13] * f53)) + fArr3[19]) / f55;
                                                                float f57 = (((fArr3[17] * f54) + (fArr3[14] * f53)) + fArr3[20]) / f55;
                                                                float f58 = (fArr4[5] * f57) + (fArr4[2] * f56) + fArr4[8];
                                                                if (Math.abs(f58) > 1.0E-6f) {
                                                                    float f59 = (((fArr4[3] * f57) + (fArr4[i] * f56)) + fArr4[6]) / f58;
                                                                    float f60 = (((fArr4[4] * f57) + (fArr4[1] * f56)) + fArr4[7]) / f58;
                                                                    float f61 = (fArr3[9] * f60) + (fArr3[6] * f59) + fArr3[12];
                                                                    if (f61 > 1.0E-6f) {
                                                                        float f62 = ((((fArr3[7] * f60) + (fArr3[4] * f59)) + fArr3[c2]) / f61) * f48;
                                                                        float f63 = (((fArr3[8] * f60) + (fArr3[5] * f59)) + fArr3[11]) / f61;
                                                                        fArr6 = fArr3;
                                                                        float f64 = f63 * f14;
                                                                        f49 = Math.min(f49, f62);
                                                                        float max2 = Math.max(f51, f62);
                                                                        f50 = Math.min(f50, f64);
                                                                        f52 = Math.max(f52, f64);
                                                                        f51 = max2;
                                                                        i13++;
                                                                        fArr3 = fArr6;
                                                                    }
                                                                }
                                                            }
                                                            fArr6 = fArr3;
                                                            i13++;
                                                            fArr3 = fArr6;
                                                        }
                                                    } else {
                                                        i3 = 8;
                                                    }
                                                    float[] fArr14 = fArr3;
                                                    float f65 = f52;
                                                    f15 = f50;
                                                    f16 = f14;
                                                    awtYwvbE AAWjF6fH3 = l2o9aG.AAWjF6fH(fArr14, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                                    str2 = str3;
                                                    rFrZ8pfX rfrz8pfx2 = rfrz8pfx;
                                                    float f66 = f2;
                                                    awtYwvbE AAWjF6fH4 = l2o9aG.AAWjF6fH(fArr14, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f2), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                                    awtYwvbE AAWjF6fH5 = l2o9aG.AAWjF6fH(fArr14, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(f66));
                                                    awtYwvbE AAWjF6fH6 = l2o9aG.AAWjF6fH(fArr14, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f66), nAQmzX4.whjgU(f66));
                                                    NAQmzX nAQmzX5 = nAQmzX4;
                                                    krCyMP = vgE25n5N.krCyMP(new awtYwvbE[]{AAWjF6fH3, AAWjF6fH4, AAWjF6fH5, AAWjF6fH6});
                                                    if (krCyMP.size() == 4) {
                                                        Iterator it6 = krCyMP.iterator();
                                                        if (!it6.hasNext()) {
                                                            Analytics_hLre3N.yzolvGg();
                                                            return null;
                                                        }
                                                        float f67 = ((awtYwvbE) it6.next()).f6rOkeW;
                                                        while (it6.hasNext()) {
                                                            f67 = Math.min(f67, ((awtYwvbE) it6.next()).f6rOkeW);
                                                        }
                                                        f49 = Math.max(f49, f67);
                                                        Iterator it7 = krCyMP.iterator();
                                                        if (!it7.hasNext()) {
                                                            Analytics_hLre3N.yzolvGg();
                                                            return null;
                                                        }
                                                        float f68 = ((awtYwvbE) it7.next()).f6rOkeW;
                                                        while (it7.hasNext()) {
                                                            f68 = Math.max(f68, ((awtYwvbE) it7.next()).f6rOkeW);
                                                        }
                                                        float min = Math.min(f51, f68);
                                                        Iterator it8 = krCyMP.iterator();
                                                        if (!it8.hasNext()) {
                                                            Analytics_hLre3N.yzolvGg();
                                                            return null;
                                                        }
                                                        float f69 = ((awtYwvbE) it8.next()).whjgU;
                                                        while (it8.hasNext()) {
                                                            f69 = Math.min(f69, ((awtYwvbE) it8.next()).whjgU);
                                                        }
                                                        f15 = Math.max(f15, f69);
                                                        Iterator it9 = krCyMP.iterator();
                                                        if (!it9.hasNext()) {
                                                            Analytics_hLre3N.yzolvGg();
                                                            return null;
                                                        }
                                                        float f70 = ((awtYwvbE) it9.next()).whjgU;
                                                        while (it9.hasNext()) {
                                                            f70 = Math.max(f70, ((awtYwvbE) it9.next()).whjgU);
                                                        }
                                                        f17 = Math.min(f65, f70);
                                                        f51 = min;
                                                    } else {
                                                        f17 = f65;
                                                    }
                                                    if (f49 >= -4.2535293E37f || f15 < -4.2535293E37f || f51 > 4.2535293E37f || f17 > 4.2535293E37f) {
                                                        f51 = f48;
                                                        f18 = f16;
                                                        f19 = TimelineKeyframeEngine.ezDzCv6;
                                                        f15 = TimelineKeyframeEngine.ezDzCv6;
                                                    } else {
                                                        f18 = f17;
                                                        f19 = f49;
                                                    }
                                                    if (f51 > f19 && f18 > f15) {
                                                        float[] fArr15 = new float[i3];
                                                        float[] fArr16 = new float[12];
                                                        List list4 = l2o9aG.f6rOkeW;
                                                        float f71 = f18;
                                                        float f72 = v0kqJS.whjgU;
                                                        float f73 = v0kqJS.ezDzCv6;
                                                        float f74 = v0kqJS.ul9uLJUM;
                                                        float f75 = v0kqJS.l844Z;
                                                        float[] fArr17 = new float[4];
                                                        fArr17[i] = f19;
                                                        fArr17[1] = f15;
                                                        fArr17[2] = f51;
                                                        fArr17[3] = f71;
                                                        fArr8.getClass();
                                                        if (fArr8.length >= 22) {
                                                            awtYwvbE ADIKda2 = l2o9aG.ADIKda(fArr8, f72, f73, nAQmzX, f74, f75);
                                                            if (ADIKda2 != null && (ADIKda = l2o9aG.ADIKda((fArr5 = fArr14), f48, f16, nAQmzX5, awtywvbe2.f6rOkeW, awtywvbe2.whjgU)) != null) {
                                                                float f76 = ADIKda2.f6rOkeW - ADIKda.f6rOkeW;
                                                                float f77 = ADIKda2.whjgU - ADIKda.whjgU;
                                                                int i16 = i;
                                                                int i17 = 4;
                                                                float f78 = TimelineKeyframeEngine.ezDzCv6;
                                                                while (i16 < i17) {
                                                                    if (i16 % 2 == 0) {
                                                                        f20 = fArr17[i];
                                                                        i4 = 2;
                                                                    } else {
                                                                        i4 = 2;
                                                                        f20 = fArr17[2];
                                                                    }
                                                                    float f79 = f20 / f48;
                                                                    float f80 = (i16 < i4 ? fArr17[1] : fArr17[3]) / f16;
                                                                    float f81 = (fArr5[18] * f80) + (fArr5[15] * f79) + fArr5[21];
                                                                    if (f81 > 1.0E-6f) {
                                                                        float[] fArr18 = fArr5;
                                                                        float f82 = (((fArr5[16] * f80) + (fArr5[13] * f79)) + fArr5[19]) / f81;
                                                                        float f83 = (((fArr18[17] * f80) + (fArr18[14] * f79)) + fArr18[20]) / f81;
                                                                        float l844Z2 = nAQmzX.l844Z(nAQmzX5.f6rOkeW(f82) + f76);
                                                                        float UgSSdblux = nAQmzX.UgSSdblux(nAQmzX5.whjgU(f83) + f77);
                                                                        float f84 = (fArr[9] * UgSSdblux) + (fArr[6] * l844Z2) + fArr[12];
                                                                        if (f84 > 1.0E-6f) {
                                                                            if (i16 == 0) {
                                                                                f78 = f84;
                                                                            }
                                                                            float f85 = ((((fArr[7] * UgSSdblux) + (fArr[4] * l844Z2)) + fArr[c2]) / f84) * f72;
                                                                            float f86 = ((((fArr[8] * UgSSdblux) + (fArr[5] * l844Z2)) + fArr[11]) / f84) * f73;
                                                                            float f87 = f78 / f84;
                                                                            if (Math.abs(f85) <= Float.MAX_VALUE && Math.abs(f86) <= Float.MAX_VALUE && Math.abs(f87) <= Float.MAX_VALUE) {
                                                                                int i18 = i16 * 2;
                                                                                fArr15[i18] = f85;
                                                                                fArr15[i18 + 1] = f86;
                                                                                int i19 = i16 * 3;
                                                                                fArr16[i19] = f82 * f87;
                                                                                fArr16[i19 + 1] = f83 * f87;
                                                                                fArr16[i19 + 2] = f87;
                                                                                i16++;
                                                                                i17 = 4;
                                                                                fArr5 = fArr18;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                ivs3chowx = new iVS3chowX(rfrz8pfx2.f6rOkeW, fArr15, fArr16);
                                                                str = str2;
                                                                hashMap = hashMap2;
                                                                hashMap.put(str, ivs3chowx);
                                                                arrayList2 = arrayList;
                                                            }
                                                            ivs3chowx = null;
                                                            str = str2;
                                                            hashMap = hashMap2;
                                                            hashMap.put(str, ivs3chowx);
                                                            arrayList2 = arrayList;
                                                        }
                                                    }
                                                }
                                                fArr4 = null;
                                                if (fArr4 != null) {
                                                }
                                                float[] fArr142 = fArr3;
                                                float f652 = f52;
                                                f15 = f50;
                                                f16 = f14;
                                                awtYwvbE AAWjF6fH32 = l2o9aG.AAWjF6fH(fArr142, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                                str2 = str3;
                                                rFrZ8pfX rfrz8pfx22 = rfrz8pfx;
                                                float f662 = f2;
                                                awtYwvbE AAWjF6fH42 = l2o9aG.AAWjF6fH(fArr142, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f2), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                                awtYwvbE AAWjF6fH52 = l2o9aG.AAWjF6fH(fArr142, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(f662));
                                                awtYwvbE AAWjF6fH62 = l2o9aG.AAWjF6fH(fArr142, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f662), nAQmzX4.whjgU(f662));
                                                NAQmzX nAQmzX52 = nAQmzX4;
                                                krCyMP = vgE25n5N.krCyMP(new awtYwvbE[]{AAWjF6fH32, AAWjF6fH42, AAWjF6fH52, AAWjF6fH62});
                                                if (krCyMP.size() == 4) {
                                                }
                                                if (f49 >= -4.2535293E37f) {
                                                }
                                                f51 = f48;
                                                f18 = f16;
                                                f19 = TimelineKeyframeEngine.ezDzCv6;
                                                f15 = TimelineKeyframeEngine.ezDzCv6;
                                                if (f51 > f19) {
                                                    float[] fArr152 = new float[i3];
                                                    float[] fArr162 = new float[12];
                                                    List list42 = l2o9aG.f6rOkeW;
                                                    float f712 = f18;
                                                    float f722 = v0kqJS.whjgU;
                                                    float f732 = v0kqJS.ezDzCv6;
                                                    float f742 = v0kqJS.ul9uLJUM;
                                                    float f752 = v0kqJS.l844Z;
                                                    float[] fArr172 = new float[4];
                                                    fArr172[i] = f19;
                                                    fArr172[1] = f15;
                                                    fArr172[2] = f51;
                                                    fArr172[3] = f712;
                                                    fArr8.getClass();
                                                    if (fArr8.length >= 22) {
                                                    }
                                                }
                                            }
                                            it4 = it5;
                                            Ads_f9 = f14;
                                        }
                                    }
                                    f14 = Ads_f9;
                                    fArr4 = null;
                                    if (fArr4 != null) {
                                    }
                                    float[] fArr1422 = fArr3;
                                    float f6522 = f52;
                                    f15 = f50;
                                    f16 = f14;
                                    awtYwvbE AAWjF6fH322 = l2o9aG.AAWjF6fH(fArr1422, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                    str2 = str3;
                                    rFrZ8pfX rfrz8pfx222 = rfrz8pfx;
                                    float f6622 = f2;
                                    awtYwvbE AAWjF6fH422 = l2o9aG.AAWjF6fH(fArr1422, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f2), nAQmzX4.whjgU(TimelineKeyframeEngine.ezDzCv6));
                                    awtYwvbE AAWjF6fH522 = l2o9aG.AAWjF6fH(fArr1422, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), nAQmzX4.whjgU(f6622));
                                    awtYwvbE AAWjF6fH622 = l2o9aG.AAWjF6fH(fArr1422, f48, f16, nAQmzX4, nAQmzX4.f6rOkeW(f6622), nAQmzX4.whjgU(f6622));
                                    NAQmzX nAQmzX522 = nAQmzX4;
                                    krCyMP = vgE25n5N.krCyMP(new awtYwvbE[]{AAWjF6fH322, AAWjF6fH422, AAWjF6fH522, AAWjF6fH622});
                                    if (krCyMP.size() == 4) {
                                    }
                                    if (f49 >= -4.2535293E37f) {
                                    }
                                    f51 = f48;
                                    f18 = f16;
                                    f19 = TimelineKeyframeEngine.ezDzCv6;
                                    f15 = TimelineKeyframeEngine.ezDzCv6;
                                    if (f51 > f19) {
                                    }
                                }
                                ivs3chowx = null;
                                str = str2;
                                hashMap = hashMap2;
                                hashMap.put(str, ivs3chowx);
                                arrayList2 = arrayList;
                            }
                        }
                    }
                }
                hashMap = hashMap3;
                arrayList = arrayList3;
                c2 = c3;
                it = it2;
                str = str3;
                ivs3chowx = null;
                hashMap.put(str, ivs3chowx);
                arrayList2 = arrayList;
            }
            arrayList2.add(ivs3chowx);
            fArr8 = fArr;
            hashMap3 = hashMap;
            arrayList3 = arrayList2;
            c3 = c2;
            it2 = it;
            lntan2 = this;
        }
        return arrayList3;
    }

    public final float[] AAWjF6fH(wrznDVW wrzndvw, Map map) {
        float[] fArr;
        int i = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f = this.ezDzCv6.f6rOkeW.whjgU;
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            H2ruV rDKpR1 = rDKpR1(wrzndvw, upkbnef.f6rOkeW);
            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
            float f2 = guo9vfan.HFMOOd6dn;
            float f3 = guo9vfan.pCMOplmOO;
            ixiNe ixine = this.ezDzCv6.whjgU;
            m9fuur.getClass();
            ixine.getClass();
            H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(rDKpR1, m9fuur, f2, f3);
            fArr = new float[]{Graphics_yhKfRoIU.kYyJL6z(ixine, f, ICM9sxe.f6rOkeW, ICM9sxe.whjgU, -ICM9sxe.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        } else if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
            float f4 = m9fuur.f6rOkeW;
            float f5 = m9fuur.whjgU;
            float f6 = m9fuur.ADIKda;
            ixiNe ixine2 = this.ezDzCv6.whjgU;
            ixine2.getClass();
            fArr = new float[]{Graphics_yhKfRoIU.kYyJL6z(ixine2, f, f4, f5, f6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        } else if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
            fArr = new float[]{(f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        } else if (wrzndvw.ETXmI) {
            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
            float whjgU = f6rOkeW.whjgU();
            float f6rOkeW2 = f6rOkeW.f6rOkeW();
            ixiNe ixine3 = this.ezDzCv6.whjgU;
            m9fuur.getClass();
            ixine3.getClass();
            fArr = EffectDef_rFNUJbAal.j8bBm6Bc(EffectDef_rFNUJbAal.wG8XtF(m9fuur, whjgU, f6rOkeW2), ixine3, f);
        } else {
            fArr = new float[]{(f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        }
        float tan = (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
        Float valueOf = tan > TimelineKeyframeEngine.ezDzCv6 ? Float.valueOf(tan) : null;
        float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
        return new float[]{fArr[0] / floatValue, fArr[1] / floatValue, fArr[2] / floatValue};
    }

    public final float[] ADIKda(wrznDVW wrzndvw, Map map, List list, List list2, long j, long j2, Map map2, Map map3, Map map4) {
        wrzndvw.getClass();
        map.getClass();
        list2.getClass();
        map2.getClass();
        if (!xuhRWx0Hg.l844Z(list)) {
            return null;
        }
        float[] AAWjF6fH = AAWjF6fH(wrzndvw, map);
        float[] CaRhJh1 = CaRhJh1(wrzndvw, QVd7WzeM(wrzndvw, map), AAWjF6fH, list2, map, j, j2, map2, map3, map4);
        return new float[]{AAWjF6fH[0], AAWjF6fH[1], AAWjF6fH[2], CaRhJh1[0], CaRhJh1[1], ((wrzndvw.ul9uLJUM instanceof uPkbNEF) || EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) ? 1.0f : TimelineKeyframeEngine.ezDzCv6};
    }

    public final void BeCsUfuE(float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        z47OdpLL4 z47odpll4 = xuhrwx0hg.WfEYtijf;
        xuhrwx0hg.WfEYtijf = null;
        try {
            jFnKp(fArr, j, j2, list, map, map2, map3, map4);
        } finally {
            xuhrwx0hg.WfEYtijf = z47odpll4;
        }
    }

    public final float[] CaRhJh1(wrznDVW wrzndvw, float[] fArr, float[] fArr2, List list, Map map, long j, long j2, Map map2, Map map3, Map map4) {
        float[] fArr3 = {Float.MAX_VALUE, -3.4028235E38f};
        DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        rinpGNjq6(fArr3, tXEfk3, fArr);
        HashSet hashSet = new HashSet();
        hashSet.add(wrzndvw.f6rOkeW);
        oi1me3gJ(list, hashSet, map3, map2, j, j2, this, map, map4, fArr3, tXEfk3, wrzndvw.AAWjF6fH);
        if (tXEfk3.ADIKda) {
            return fArr3;
        }
        float f = fArr2[0];
        float f2 = fArr2[1] + f;
        float f3 = fArr2[2];
        float f4 = f + f3;
        float f5 = f3 + f2;
        float max = Math.max(Math.max(f, f2), Math.max(f4, f5));
        float min = Math.min(Math.min(f, f2), Math.min(f4, f5));
        if (min < 0.01f) {
            min = 0.01f;
        }
        return new float[]{Math.min(min, Math.max(max, 0.01f)), Math.max(max, 0.01f)};
    }

    public final void DeqBrqJkz() {
        if (!this.rGxYDgGQl.isEmpty()) {
            int size = this.rGxYDgGQl.size();
            Collection values = this.rGxYDgGQl.values();
            values.getClass();
            Collection collection = values;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((rFrZ8pfX) it.next()).f6rOkeW));
            }
            this.l844Z.whjgU(size, BVWVeKmIb.VlVBNV4cW(arrayList));
        }
        this.rGxYDgGQl.clear();
        this.O6GpiiET.clear();
        int i = this.v1apS;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
        }
        this.v1apS = 0;
    }

    public final m9fuUr EdgpIq(int i, long j, String str) {
        m9fuUr m9fuur;
        str.getClass();
        dLG4I dlg4i = this.ezDzCv6.LyrUgTu;
        if (dlg4i == null) {
            return null;
        }
        UI_gvdXcGa4 gvdxcga4 = this.Nz1TwXGk;
        int i2 = this.ezDzCv6.IexGxNR;
        HashSet hashSet = (HashSet) gvdxcga4.l844Z;
        LinkedHashMap linkedHashMap = (LinkedHashMap) gvdxcga4.ul9uLJUM;
        if (i2 != gvdxcga4.whjgU || i != gvdxcga4.ezDzCv6) {
            linkedHashMap.clear();
            gvdxcga4.whjgU = i2;
            gvdxcga4.ezDzCv6 = i;
        }
        hashSet.add(str);
        HashMap hashMap = (HashMap) linkedHashMap.get(Long.valueOf(j));
        if (hashMap != null && (m9fuur = (m9fuUr) hashMap.get(str)) != null) {
            return m9fuur;
        }
        Map map = (Map) dlg4i.invoke(Long.valueOf(l2o9aG.UgSSdblux(i, j)));
        if (map == null) {
            return null;
        }
        Long valueOf = Long.valueOf(j);
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new HashMap(4);
            linkedHashMap.put(valueOf, obj);
        }
        HashMap hashMap2 = (HashMap) obj;
        Iterator it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            String str2 = (String) next;
            m9fuUr m9fuur2 = (m9fuUr) map.get(str2);
            if (m9fuur2 != null) {
                hashMap2.put(str2, m9fuur2);
            }
        }
        while (linkedHashMap.size() > 4096) {
            Iterator it2 = linkedHashMap.keySet().iterator();
            if (!it2.hasNext()) {
                break;
            }
            it2.next();
            it2.remove();
        }
        return (m9fuUr) hashMap2.get(str);
    }

    public final int HFMOOd6dn(int i, int[] iArr) {
        int LjzdkTaiR = LjzdkTaiR(iArr[2], iArr[3], "effect#backdrop", false);
        if (LjzdkTaiR == 0) {
            return 0;
        }
        int[] iArr2 = new int[1];
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glGetIntegerv(36006, iArr2, 0);
        iaknp.getClass();
        GLRender_iAknp.ul9uLJUM(iaknp, i);
        iaknp.f6rOkeW(0);
        GLES20.glBindTexture(3553, LjzdkTaiR);
        iaknp.HFMOOd6dn(iArr[0], iArr[1], iArr[2], iArr[3]);
        GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
        return LjzdkTaiR;
    }

    public final void HyZdy() {
        if (this.rj2oTU.isEmpty()) {
            return;
        }
        int size = this.rj2oTU.size();
        Collection values = this.rj2oTU.values();
        values.getClass();
        Collection collection = values;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((GptDWXF64) it.next()).f6rOkeW));
        }
        this.l844Z.whjgU(size, BVWVeKmIb.VlVBNV4cW(arrayList));
        this.rj2oTU.clear();
    }

    public final float[] IexGxNR(List list, float[] fArr) {
        float[] v1apS;
        list.getClass();
        fArr.getClass();
        if (fArr.length >= 22 && (v1apS = v1apS(list, fArr)) != null) {
            float[] QVd7WzeM = EffectDef_kkE67MZZm.QVd7WzeM(vgE25n5N.oi1me3gJ(4, 13, fArr), EffectDef_kkE67MZZm.QVd7WzeM(v1apS, vgE25n5N.oi1me3gJ(13, 22, fArr)));
            for (int i = 0; i < 9; i++) {
                if (Math.abs(QVd7WzeM[i]) <= Float.MAX_VALUE) {
                }
            }
            return QVd7WzeM;
        }
        return null;
    }

    public final awtYwvbE JDp16(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, float[] fArr, NAQmzX nAQmzX) {
        float[] bZnQgG;
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        if (wrzndvw.ETXmI) {
            bZnQgG = Graphics_yhKfRoIU.krCyMP(this.ezDzCv6.v1apS(this.ezDzCv6.f6rOkeW), m9fuur, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), f, f2, 1.0f, 1.0f);
        } else {
            bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), f, f2, 1.0f, 1.0f);
        }
        float f3 = bZnQgG[15];
        if (f3 <= 1.0E-6f) {
            return null;
        }
        float f6rOkeW2 = nAQmzX.f6rOkeW(((bZnQgG[12] / f3) * 0.5f) + 0.5f);
        float whjgU = nAQmzX.whjgU(((bZnQgG[13] / f3) * 0.5f) + 0.5f);
        if (Math.abs(f6rOkeW2) > Float.MAX_VALUE || Math.abs(whjgU) > Float.MAX_VALUE) {
            return null;
        }
        return new awtYwvbE(f6rOkeW2, whjgU);
    }

    public final int LjzdkTaiR(int i, int i2, String str, boolean Ads_z) {
        GptDWXF64 gptDWXF64 = (GptDWXF64) this.rj2oTU.get(str);
        GLRender_Yh9SB1 yh9SB1 = this.pCMOplmOO;
        gRCyGQy grcygqy = this.ul9uLJUM;
        if (gptDWXF64 != null) {
            int i3 = gptDWXF64.f6rOkeW;
            if (gptDWXF64.whjgU == i && gptDWXF64.ezDzCv6 == i2) {
                if (grcygqy.AAWjF6fH && i3 == 0) {
                    yh9SB1.jFnKp(null, "model effect level");
                }
                return i3;
            }
        }
        GLRender_GX4rmNf gX4rmNf = this.l844Z;
        if (gptDWXF64 != null) {
            gX4rmNf.whjgU(1, new int[]{gptDWXF64.f6rOkeW});
        }
        int pCMOplmOO = gX4rmNf.pCMOplmOO(i, i2, Ads_z ? (int[]) this.LjzdkTaiR.getValue() : null, "fxLevel");
        if (grcygqy.AAWjF6fH && pCMOplmOO == 0) {
            yh9SB1.jFnKp(null, "model effect level");
        }
        this.rj2oTU.put(str, new GptDWXF64(pCMOplmOO, i, i2));
        return pCMOplmOO;
    }

    public final AssetMgmt_rZXh6A5 M2b6zB(Xke4AdRM xke4AdRM, DataModel_yluye yluyeVar, float[] fArr, int i, int i2, Float f) {
        char c = 2;
        float abs = f != null ? Math.abs(fArr[2] - fArr[0]) * i : i;
        char c2 = 3;
        int i3 = 1;
        float abs2 = f != null ? Math.abs(fArr[3] - fArr[1]) * i2 : i2;
        Map map = xke4AdRM.whjgU;
        float f2 = this.yzolvGg;
        float floatValue = f != null ? f.floatValue() : i / i2;
        map.getClass();
        int i4 = 4;
        if (yluyeVar != null) {
            Number number = (Number) yluyeVar.AAWjF6fH;
            Number number2 = (Number) yluyeVar.ADIKda;
            if (number.floatValue() > number2.floatValue()) {
                if (abs < 1.0f) {
                    abs = 1.0f;
                }
                if (abs2 < 1.0f) {
                    abs2 = 1.0f;
                }
                if (floatValue < 0.001f) {
                    floatValue = 0.001f;
                }
                float[] fArr2 = null;
                int i5 = 0;
                float f3 = TimelineKeyframeEngine.ezDzCv6;
                while (i5 < 33) {
                    char c3 = c;
                    PoseTrack_QMgeL5 EdgpIq = EffectDef_dw.EdgpIq((((number.floatValue() - number2.floatValue()) * i5) / 32.0f) + number2.floatValue(), map);
                    char c4 = c2;
                    float f4 = abs;
                    double d = (EdgpIq.ul9uLJUM / 360.0d) * 6.283185307179586d;
                    float[] fArr3 = fArr2;
                    float cos = (float) Math.cos(d);
                    float sin = (float) Math.sin(d);
                    fArr2 = new float[10];
                    int i6 = 0;
                    while (i6 < 5) {
                        int i7 = i3;
                        float f5 = (((i6 == i4 ? 0.5f : i6 % 2) - 0.5f) * floatValue) - EdgpIq.f6rOkeW;
                        float f6 = ((i6 == i4 ? 0.5f : i6 / 2) - 0.5f) - EdgpIq.whjgU;
                        int Ads_i8 = i6 * 2;
                        Number number3 = number2;
                        float UI_f7 = EdgpIq.ezDzCv6;
                        fArr2[Ads_i8] = ((((cos * f5) - (sin * f6)) * UI_f7) / floatValue) * f4;
                        fArr2[Ads_i8 + 1] = ((f6 * cos) + (f5 * sin)) * UI_f7 * abs2;
                        i6++;
                        number2 = number3;
                        i3 = i7;
                        i4 = 4;
                    }
                    Number number4 = number2;
                    int UI_i9 = i3;
                    if (fArr3 != null) {
                        float f8 = TimelineKeyframeEngine.ezDzCv6;
                        for (int i10 = 0; i10 < 5; i10++) {
                            int i11 = i10 * 2;
                            double d2 = fArr2[i11] - fArr3[i11];
                            int i12 = i11 + 1;
                            f8 = Math.max(f8, (float) Math.hypot(d2, fArr2[i12] - fArr3[i12]));
                        }
                        f3 += f8;
                    }
                    i5++;
                    abs = f4;
                    number2 = number4;
                    c2 = c4;
                    c = c3;
                    i3 = UI_i9;
                    i4 = 4;
                }
                Number number5 = number2;
                char c5 = c;
                char UI_c6 = c2;
                int i13 = i3;
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f3 / 2.0f), i13, 16);
                if (Nz1TwXGk == i13) {
                    float[] fArr4 = new float[i13];
                    fArr4[0] = f2;
                    PoseTrack_QMgeL5 EdgpIq2 = EffectDef_dw.EdgpIq(f2, map);
                    float Ads_f9 = EdgpIq2.f6rOkeW;
                    float f10 = EdgpIq2.whjgU;
                    float f11 = EdgpIq2.ezDzCv6;
                    float f12 = EdgpIq2.ul9uLJUM;
                    float[] fArr5 = new float[4];
                    fArr5[0] = Ads_f9;
                    fArr5[i13] = f10;
                    fArr5[c5] = f11;
                    fArr5[UI_c6] = f12;
                    return new AssetMgmt_rZXh6A5(fArr4, fArr5);
                }
                float[] fArr6 = new float[Nz1TwXGk];
                for (int i14 = 0; i14 < Nz1TwXGk; i14++) {
                    fArr6[i14] = (((i14 + 0.5f) * (number.floatValue() - number5.floatValue())) / Nz1TwXGk) + number5.floatValue();
                }
                float[] fArr7 = new float[Nz1TwXGk * 4];
                int i15 = 0;
                int i16 = 0;
                while (i15 < Nz1TwXGk) {
                    PoseTrack_QMgeL5 EdgpIq3 = EffectDef_dw.EdgpIq(fArr6[i15], map);
                    float f13 = EdgpIq3.f6rOkeW;
                    float f14 = EdgpIq3.whjgU;
                    float f15 = EdgpIq3.ezDzCv6;
                    float f16 = EdgpIq3.ul9uLJUM;
                    float[] fArr8 = new float[4];
                    fArr8[0] = f13;
                    fArr8[1] = f14;
                    fArr8[c5] = f15;
                    fArr8[UI_c6] = f16;
                    vgE25n5N.vm8bbaTX(i16 * 4, 12, fArr8, fArr7);
                    i15++;
                    i16++;
                }
                return new AssetMgmt_rZXh6A5(fArr6, fArr7);
            }
        }
        float[] fArr9 = {f2};
        PoseTrack_QMgeL5 EdgpIq4 = EffectDef_dw.EdgpIq(f2, map);
        return new AssetMgmt_rZXh6A5(fArr9, new float[]{EdgpIq4.f6rOkeW, EdgpIq4.whjgU, EdgpIq4.ezDzCv6, EdgpIq4.ul9uLJUM});
    }

    public final NAQmzX NypfFTf() {
        float f = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f2 = this.ezDzCv6.f6rOkeW.whjgU;
        BC2Y2x bC2Y2x = new BC2Y2x(f, f2, this.ezDzCv6.l844Z);
        return new NAQmzX(f, f2, bC2Y2x.whjgU, bC2Y2x.ezDzCv6, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z);
    }

    public final void O6GpiiET(int i, int i2) {
        int[] iArr;
        Object obj;
        if (this.ezDzCv6.wG8XtF == 0) {
            int[] iArr2 = new int[1];
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.ezDzCv6.wG8XtF = iArr2[0];
        }
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        if (xuhrwx0hg.YjE2wtb2 != 0 && xuhrwx0hg.rDKpR1 == i && xuhrwx0hg.lfEweIeJ == i2) {
            return;
        }
        boolean Ads_z = this.pCMOplmOO.wG8XtF && this.ezDzCv6.Nz1TwXGk == 0 && this.VqSO4Lt == 0;
        if (Ads_z) {
            uJBfz2bD ujbfz2bd = this.qLct9R1Ik;
            jIEQ0dm jieq0dm = (jIEQ0dm) ((LinkedHashMap) ujbfz2bd.ETXmI).remove(Long.valueOf((i << 32) | i2));
            if (jieq0dm != null) {
                ujbfz2bd.AAWjF6fH -= jieq0dm.whjgU;
                obj = jieq0dm.f6rOkeW;
            } else {
                obj = null;
            }
            iArr = (int[]) obj;
        } else {
            iArr = null;
        }
        xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
        int i3 = xuhrwx0hg2.YjE2wtb2;
        if (i3 != 0) {
            int[] iArr3 = {i3, xuhrwx0hg2.wDcZsq, xuhrwx0hg2.JDp16};
            if (Ads_z) {
                uJBfz2bD ujbfz2bd2 = this.qLct9R1Ik;
                int i4 = xuhrwx0hg2.rDKpR1;
                int i5 = xuhrwx0hg2.lfEweIeJ;
                ujbfz2bd2.AAWjF6fH(i4, i5, i4 * i5 * 12, iArr3);
            } else {
                this.l844Z.whjgU(3, iArr3);
            }
        }
        this.ezDzCv6.YjE2wtb2 = iArr != null ? iArr[0] : this.l844Z.pCMOplmOO(i, i2, null, "fx");
        this.ezDzCv6.wDcZsq = iArr != null ? iArr[1] : this.l844Z.pCMOplmOO(i, i2, null, "fx");
        int pCMOplmOO = iArr != null ? iArr[2] : this.l844Z.pCMOplmOO(i, i2, null, "fx");
        xuhRWx0Hg xuhrwx0hg3 = this.ezDzCv6;
        xuhrwx0hg3.JDp16 = pCMOplmOO;
        xuhrwx0hg3.rDKpR1 = i;
        xuhrwx0hg3.lfEweIeJ = i2;
        HyZdy();
    }

    public final float[] QVd7WzeM(wrznDVW wrzndvw, Map map) {
        float f = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f2 = this.ezDzCv6.f6rOkeW.whjgU;
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            H2ruV rDKpR1 = rDKpR1(wrzndvw, upkbnef.f6rOkeW);
            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
            H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(rDKpR1, m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
            Float NypfFTf2 = EffectDef_rFNUJbAal.NypfFTf(ICM9sxe.f6rOkeW, ICM9sxe.whjgU, -ICM9sxe.ezDzCv6, this.ezDzCv6.whjgU, f, f2);
            if (NypfFTf2 != null) {
                float floatValue = NypfFTf2.floatValue();
                return new float[]{floatValue, floatValue};
            }
        } else if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
            Float NypfFTf3 = EffectDef_rFNUJbAal.NypfFTf(m9fuur.f6rOkeW, m9fuur.whjgU, m9fuur.ADIKda, this.ezDzCv6.whjgU, f, f2);
            if (NypfFTf3 != null) {
                float floatValue2 = NypfFTf3.floatValue();
                return new float[]{floatValue2, floatValue2};
            }
        } else if (!(wrzndvw.ul9uLJUM instanceof WqvhZ9) && wrzndvw.ETXmI) {
            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
            if (f6rOkeW.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                float whjgU = f6rOkeW.whjgU();
                float f6rOkeW2 = f6rOkeW.f6rOkeW();
                ixiNe ixine = this.ezDzCv6.whjgU;
                m9fuur.getClass();
                ixine.getClass();
                return EffectDef_rFNUJbAal.udFZ2CUi(EffectDef_rFNUJbAal.wG8XtF(m9fuur, whjgU, f6rOkeW2), ixine, f, f2);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x02b7 A[Catch: all -> 0x01a9, TryCatch #1 {all -> 0x01a9, blocks: (B:33:0x0184, B:34:0x018c, B:36:0x0192, B:38:0x019a, B:40:0x01a4, B:42:0x01b1, B:44:0x01b9, B:45:0x01bd, B:49:0x020b, B:53:0x0221, B:55:0x0244, B:57:0x024a, B:60:0x0277, B:62:0x0283, B:66:0x0292, B:69:0x0299, B:70:0x02b1, B:72:0x02b7, B:74:0x02cc, B:76:0x02eb, B:80:0x0312, B:82:0x0297, B:83:0x0258, B:85:0x025e, B:87:0x026a, B:99:0x0356, B:100:0x0359, B:107:0x0365, B:108:0x0368, B:120:0x038e, B:121:0x0391, B:125:0x0396), top: B:32:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int QsFrG(ObpsH obpsH, Xke4AdRM xke4AdRM, int i, int i2, int i3, int i4, float[] fArr) {
        GLRender_DwUssJk5 dwUssJk5;
        GLRender_MQETX mqetx;
        int i5;
        ArrayList arrayList;
        int whjgU;
        int i6;
        int i7;
        int Ads_i8;
        GLRender_co48WC co48wc;
        float f;
        String str;
        String str2;
        String str3;
        GLRender_co48WC co48wc2;
        kcU0z kcu0z;
        int UI_i9;
        GLRender_DwUssJk5 dwUssJk52;
        Xke4AdRM xke4AdRM2;
        int i10;
        ArrayList arrayList2;
        String str4;
        String str5;
        ObpsH obpsH2;
        kcU0z kcu0z2;
        GLRender_MQETX mqetx2;
        int i11;
        GLRender_co48WC co48wc3;
        int i12;
        List list;
        Map map;
        Map map2;
        Iterator it;
        Xke4AdRM xke4AdRM3;
        ObpsH obpsH3 = obpsH;
        Xke4AdRM xke4AdRM4 = xke4AdRM;
        int i13 = i3;
        GLRender_co48WC co48wc4 = this.AAWjF6fH;
        if (co48wc4 == null) {
            EffectDef_kpF3wsvz.IlzY9q("temporal");
            throw null;
        }
        fArr.getClass();
        kcU0z kcu0z3 = co48wc4.whjgU.j8bBm6Bc;
        if (kcu0z3 != null) {
            int i14 = 1;
            if (co48wc4.O6GpiiET.contains(obpsH3.f6rOkeW)) {
                kcU0z kcu0z4 = co48wc4.whjgU.j8bBm6Bc;
                if (kcu0z4 != null) {
                    LX3NpR lX3NpR = xqn5bOAtK.f6rOkeW;
                    String str6 = (String) xke4AdRM4.ul9uLJUM.get("mapLayer");
                    if ((!EffectDef_kpF3wsvz.efpUr(obpsH3.f6rOkeW, "time_displacement") || (str6 != null && str6.length() != 0)) && (str6 == null || str6.length() == 0 || co48wc4.l844Z.O6GpiiET.contains(str6))) {
                        List whjgU2 = xqn5bOAtK.whjgU(obpsH3.f6rOkeW, kcu0z4.f6rOkeW, kcu0z4.whjgU, co48wc4.whjgU.f6rOkeW.ezDzCv6, xke4AdRM4.whjgU);
                        GLRender_MQETX UgSSdblux = GLRender_co48WC.UgSSdblux(co48wc4, obpsH3.f6rOkeW, (Rq51cP) obpsH3.l844Z.get(0));
                        if (UgSSdblux != null) {
                            int[] iArr = {co48wc4.l844Z.LjzdkTaiR(i13, i4, H6OWkXZ5h.qLct9R1Ik("temporal#", obpsH3.f6rOkeW, "#", i, "#a"), false), co48wc4.l844Z.LjzdkTaiR(i13, i4, H6OWkXZ5h.qLct9R1Ik("temporal#", obpsH3.f6rOkeW, "#", i, "#Ads_b"), false)};
                            yLL1s udFZ2CUi2 = oq9Xze3p.udFZ2CUi(whjgU2);
                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi2, 10));
                            Iterator it2 = udFZ2CUi2.iterator();
                            while (true) {
                                if (!((vga4y9f) it2).QVd7WzeM) {
                                    break;
                                }
                                arrayList3.add(Float.valueOf((float) Math.exp(((r9.nextInt() / Math.max(i14, whjgU2.size() - 1)) - 0.5f) * (xqn5bOAtK.l844Z(xke4AdRM4.whjgU, "exposureBias", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f) - 0.5f) * 4.0f)));
                                UgSSdblux = UgSSdblux;
                                iArr = iArr;
                                it2 = it2;
                                i14 = 1;
                            }
                            int[] iArr2 = iArr;
                            GLRender_MQETX mqetx3 = UgSSdblux;
                            float SVzd8 = BVWVeKmIb.SVzd8(arrayList3);
                            if (SVzd8 < 1.0E-5f) {
                                SVzd8 = 1.0E-5f;
                            }
                            boolean efpUr = EffectDef_kpF3wsvz.efpUr(obpsH3.f6rOkeW, "blur_mocurves");
                            if (efpUr) {
                                dwUssJk52 = null;
                                f = SVzd8;
                                co48wc2 = co48wc4;
                                str = "uTemporalFrame";
                                str2 = "uTemporalNorm";
                                str3 = "uTemporalFirst";
                                kcu0z = kcu0z4;
                                UI_i9 = i4;
                            } else {
                                List whjgU3 = xqn5bOAtK.whjgU(obpsH3.f6rOkeW, co48wc4.ADIKda(kcu0z4.f6rOkeW), kcu0z4.whjgU, co48wc4.whjgU.f6rOkeW.ezDzCv6, xke4AdRM4.whjgU);
                                f = SVzd8;
                                str = "uTemporalFrame";
                                str2 = "uTemporalNorm";
                                str3 = "uTemporalFirst";
                                GLRender_DwUssJk5 dwUssJk53 = new GLRender_DwUssJk5(co48wc4, kcu0z4, i, i2, i13, i4, whjgU2, whjgU3);
                                co48wc2 = co48wc4;
                                i13 = i13;
                                kcu0z = kcu0z4;
                                UI_i9 = i4;
                                dwUssJk52 = dwUssJk53;
                            }
                            try {
                                int i15 = i2;
                                int i16 = 0;
                                int i17 = 0;
                                for (Object obj : whjgU2) {
                                    int i18 = i16 + 1;
                                    if (i16 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    String str7 = str3;
                                    long longValue = ((Number) obj).longValue();
                                    int f6rOkeW = dwUssJk52 != null ? dwUssJk52.f6rOkeW(longValue) : i2;
                                    if (f6rOkeW != 0) {
                                        int i19 = iArr2[0];
                                        if (i15 == i19) {
                                            i19 = iArr2[1];
                                        }
                                        int i20 = i15;
                                        GLRender_iAknp.ul9uLJUM(co48wc2.f6rOkeW, co48wc2.whjgU.wG8XtF);
                                        GLRender_iAknp.wZgCypW(co48wc2.f6rOkeW, i19);
                                        co48wc2.f6rOkeW.getClass();
                                        GLES20.glViewport(0, 0, i13, UI_i9);
                                        co48wc2.f6rOkeW.getClass();
                                        GLES20.glDisable(3042);
                                        GLRender_iAknp iaknp = co48wc2.f6rOkeW;
                                        GLRender_MQETX mqetx4 = mqetx3;
                                        int DataModel_i21 = i19;
                                        int i22 = mqetx4.f6rOkeW;
                                        iaknp.getClass();
                                        GLES20.glUseProgram(i22);
                                        co48wc2.f6rOkeW.f6rOkeW(6);
                                        co48wc2.f6rOkeW.getClass();
                                        GLES20.glBindTexture(3553, f6rOkeW);
                                        int f6rOkeW2 = mqetx4.f6rOkeW(str);
                                        Integer valueOf = Integer.valueOf(f6rOkeW2);
                                        if (f6rOkeW2 < 0) {
                                            valueOf = null;
                                        }
                                        if (valueOf != null) {
                                            int intValue = valueOf.intValue();
                                            co48wc2.f6rOkeW.getClass();
                                            GLES20.glUniform1i(intValue, 6);
                                        }
                                        GLRender_co48WC.K9OlLG(mqetx4, co48wc2, str7, i17 == 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                        GLRender_co48WC.K9OlLG(mqetx4, co48wc2, str2, i17);
                                        String str8 = str;
                                        GLRender_co48WC.K9OlLG(mqetx4, co48wc2, "uTemporalPosition", i16 / Math.max(1, whjgU2.size() - 1));
                                        if (efpUr) {
                                            HZG6iE9 hZG6iE9 = co48wc2.whjgU.jFnKp;
                                            if (hZG6iE9 == null || (list = (List) hZG6iE9.invoke(kcu0z.ul9uLJUM, Long.valueOf(longValue))) == null) {
                                                dLG4I dlg4i = co48wc2.whjgU.BeCsUfuE;
                                                list = (dlg4i == null || (map = (Map) dlg4i.invoke(Long.valueOf(longValue))) == null) ? null : (List) map.get(kcu0z.ul9uLJUM);
                                            }
                                            if (list != null && (xke4AdRM3 = (Xke4AdRM) BVWVeKmIb.rhcemTaC(list, i + kcu0z.pCMOplmOO)) != null) {
                                                if (!EffectDef_kpF3wsvz.efpUr(xke4AdRM3.f6rOkeW, obpsH3.f6rOkeW)) {
                                                    xke4AdRM3 = null;
                                                }
                                                if (xke4AdRM3 != null && (map2 = xke4AdRM3.whjgU) != null) {
                                                    it = oq9Xze3p.w1oFEcp8("centerX", "centerY", "zDist", "rotate", "shiftX", "shiftY").iterator();
                                                    while (it.hasNext()) {
                                                        String str9 = (String) it.next();
                                                        Iterator it3 = it;
                                                        uPO8W l844Z = obpsH3.l844Z(str9);
                                                        l844Z.getClass();
                                                        GLRender_co48WC.K9OlLG(mqetx4, co48wc2, "uCurve" + (str9.length() > 0 ? Character.toUpperCase(str9.charAt(0)) + str9.substring(1) : str9), xqn5bOAtK.l844Z(map2, str9, l844Z.ezDzCv6, l844Z.ul9uLJUM, l844Z.l844Z));
                                                        it = it3;
                                                    }
                                                    GLRender_co48WC.K9OlLG(mqetx4, co48wc2, "uCurveWeight", ((Number) arrayList3.get(i16)).floatValue() / f);
                                                }
                                            }
                                            map2 = xke4AdRM4.whjgU;
                                            it = oq9Xze3p.w1oFEcp8("centerX", "centerY", "zDist", "rotate", "shiftX", "shiftY").iterator();
                                            while (it.hasNext()) {
                                            }
                                            GLRender_co48WC.K9OlLG(mqetx4, co48wc2, "uCurveWeight", ((Number) arrayList3.get(i16)).floatValue() / f);
                                        }
                                        try {
                                            co48wc3 = co48wc2;
                                            i12 = i17;
                                            mqetx2 = mqetx4;
                                            arrayList2 = arrayList3;
                                            str4 = str7;
                                            str5 = str8;
                                            kcu0z2 = kcu0z;
                                            i11 = f6rOkeW;
                                        } catch (Throwable th) {
                                            th = th;
                                            i11 = f6rOkeW;
                                        }
                                        try {
                                            GLRender_co48WC.ezDzCv6(co48wc3, mqetx2, obpsH3, xke4AdRM, EffectDef_kpF3wsvz.efpUr(obpsH3.f6rOkeW, "holomatrix") ? f6rOkeW : i20, i3, i4, i3, i4, fArr, i2);
                                            co48wc2 = co48wc3;
                                            obpsH2 = obpsH3;
                                            xke4AdRM2 = xke4AdRM;
                                            if (dwUssJk52 != null) {
                                                dwUssJk52.ezDzCv6(i11);
                                            }
                                            i17 = i12 + 1;
                                            i10 = DataModel_i21;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (dwUssJk52 != null) {
                                                dwUssJk52.ezDzCv6(i11);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        xke4AdRM2 = xke4AdRM4;
                                        i10 = i15;
                                        arrayList2 = arrayList3;
                                        str4 = str7;
                                        str5 = str;
                                        obpsH2 = obpsH3;
                                        kcu0z2 = kcu0z;
                                        mqetx2 = mqetx3;
                                    }
                                    i13 = i3;
                                    UI_i9 = i4;
                                    str3 = str4;
                                    mqetx3 = mqetx2;
                                    obpsH3 = obpsH2;
                                    xke4AdRM4 = xke4AdRM2;
                                    str = str5;
                                    i16 = i18;
                                    i15 = i10;
                                    kcu0z = kcu0z2;
                                    arrayList3 = arrayList2;
                                }
                                int i23 = i15;
                                if (dwUssJk52 != null) {
                                    dwUssJk52.whjgU();
                                }
                                co48wc2.f6rOkeW.getClass();
                                GLES20.glEnable(3042);
                                co48wc2.f6rOkeW.f6rOkeW(0);
                                return i23;
                            } catch (Throwable th3) {
                                co48wc2.f6rOkeW.getClass();
                                GLES20.glEnable(3042);
                                co48wc2.f6rOkeW.f6rOkeW(0);
                                throw th3;
                            }
                        }
                    }
                }
            } else {
                List list2 = OGAqC.f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(obpsH3.f6rOkeW, "posterize_time")) {
                    Float f2 = (Float) xke4AdRM4.whjgU.get("frameRate");
                    float floatValue = f2 != null ? f2.floatValue() : 24.0f;
                    int i24 = co48wc4.whjgU.f6rOkeW.ezDzCv6;
                    long UgSSdblux2 = OGAqC.UgSSdblux(kcu0z3.f6rOkeW, kcu0z3.whjgU, floatValue, i24);
                    String AAWjF6fH = GLRender_co48WC.AAWjF6fH(kcu0z3, i, OGAqC.ezDzCv6(kcu0z3.f6rOkeW, kcu0z3.whjgU, floatValue, i24), i3, i4);
                    if (UgSSdblux2 != kcu0z3.f6rOkeW) {
                        int pCMOplmOO = co48wc4.pCMOplmOO(AAWjF6fH);
                        if (pCMOplmOO != 0) {
                            i6 = i;
                            i7 = i3;
                            Ads_i8 = i4;
                            co48wc = co48wc4;
                            whjgU = pCMOplmOO;
                        } else {
                            whjgU = co48wc4.whjgU(UgSSdblux2, i, i3, i4, true);
                            i6 = i;
                            if (whjgU != 0) {
                                if (AAWjF6fH != null) {
                                    Ads_i8 = i4;
                                    co48wc4.HFMOOd6dn(AAWjF6fH, whjgU, i3, Ads_i8, false);
                                    i7 = i3;
                                } else {
                                    i7 = i3;
                                    Ads_i8 = i4;
                                }
                                co48wc = co48wc4;
                            }
                        }
                        int LjzdkTaiR = co48wc.l844Z.LjzdkTaiR(i7, Ads_i8, lwH0w.pCMOplmOO(i6, "temporal#posterize#"), false);
                        co48wc.l844Z.pCMOplmOO(whjgU, LjzdkTaiR, i7, Ads_i8);
                        if (pCMOplmOO == 0 && AAWjF6fH == null) {
                            co48wc.ul9uLJUM.whjgU(1, new int[]{whjgU});
                        }
                        return LjzdkTaiR;
                    }
                    if (AAWjF6fH != null && !co48wc4.whjgU.LjzdkTaiR && co48wc4.pCMOplmOO(AAWjF6fH) == 0) {
                        co48wc4.HFMOOd6dn(AAWjF6fH, i2, i3, i4, true);
                        return i2;
                    }
                } else {
                    int i25 = i3;
                    GLRender_MQETX UgSSdblux3 = GLRender_co48WC.UgSSdblux(co48wc4, obpsH3.f6rOkeW, (Rq51cP) obpsH3.l844Z.get(0));
                    if (UgSSdblux3 != null) {
                        int[] iArr3 = {co48wc4.l844Z.LjzdkTaiR(i25, i4, lwH0w.ADIKda(i, "temporal#echo#", "#a"), false), co48wc4.l844Z.LjzdkTaiR(i25, i4, lwH0w.ADIKda(i, "temporal#echo#", "#Ads_b"), false)};
                        ArrayList f6rOkeW3 = OGAqC.f6rOkeW(kcu0z3.f6rOkeW, xke4AdRM4.whjgU);
                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(f6rOkeW3, 10));
                        int size = f6rOkeW3.size();
                        int i26 = 0;
                        while (i26 < size) {
                            Object obj2 = f6rOkeW3.get(i26);
                            i26++;
                            arrayList4.add(Long.valueOf(((Number) ((DataModel_yluye) obj2).ADIKda).longValue()));
                            f6rOkeW3 = f6rOkeW3;
                        }
                        ArrayList arrayList5 = f6rOkeW3;
                        ArrayList f6rOkeW4 = OGAqC.f6rOkeW(co48wc4.ADIKda(kcu0z3.f6rOkeW), xke4AdRM4.whjgU);
                        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(f6rOkeW4, 10));
                        int size2 = f6rOkeW4.size();
                        int i27 = 0;
                        while (i27 < size2) {
                            Object obj3 = f6rOkeW4.get(i27);
                            i27++;
                            arrayList6.add(Long.valueOf(((Number) ((DataModel_yluye) obj3).ADIKda).longValue()));
                            f6rOkeW4 = f6rOkeW4;
                        }
                        ArrayList arrayList7 = arrayList5;
                        GLRender_DwUssJk5 dwUssJk54 = new GLRender_DwUssJk5(co48wc4, kcu0z3, i, i2, i25, i4, arrayList4, arrayList6);
                        int i28 = i4;
                        int size3 = arrayList7.size();
                        int i29 = i2;
                        int i30 = 0;
                        int i31 = 0;
                        float f3 = TimelineKeyframeEngine.ezDzCv6;
                        while (i31 < size3) {
                            int[] iArr4 = iArr3;
                            ArrayList arrayList8 = arrayList7;
                            Object obj4 = arrayList8.get(i31);
                            int i32 = i31 + 1;
                            int i33 = i30 + 1;
                            if (i30 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            DataModel_yluye yluyeVar = (DataModel_yluye) obj4;
                            int i34 = size3;
                            long longValue2 = ((Number) yluyeVar.ADIKda).longValue();
                            float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                            int f6rOkeW5 = dwUssJk54.f6rOkeW(longValue2);
                            if (f6rOkeW5 != 0) {
                                int i35 = iArr4[0];
                                if (i29 == i35) {
                                    i35 = iArr4[1];
                                }
                                GLRender_DwUssJk5 dwUssJk55 = dwUssJk54;
                                GLRender_iAknp.ul9uLJUM(co48wc4.f6rOkeW, co48wc4.whjgU.wG8XtF);
                                GLRender_iAknp.wZgCypW(co48wc4.f6rOkeW, i35);
                                co48wc4.f6rOkeW.getClass();
                                GLES20.glViewport(0, 0, i25, i28);
                                co48wc4.f6rOkeW.getClass();
                                GLES20.glDisable(3042);
                                GLRender_iAknp iaknp2 = co48wc4.f6rOkeW;
                                int i36 = UgSSdblux3.f6rOkeW;
                                iaknp2.getClass();
                                GLES20.glUseProgram(i36);
                                co48wc4.f6rOkeW.f6rOkeW(6);
                                co48wc4.f6rOkeW.getClass();
                                GLES20.glBindTexture(3553, f6rOkeW5);
                                int f6rOkeW6 = UgSSdblux3.f6rOkeW("uTemporalFrame");
                                Integer valueOf2 = Integer.valueOf(f6rOkeW6);
                                if (f6rOkeW6 < 0) {
                                    valueOf2 = null;
                                }
                                if (valueOf2 != null) {
                                    int intValue2 = valueOf2.intValue();
                                    co48wc4.f6rOkeW.getClass();
                                    GLES20.glUniform1i(intValue2, 6);
                                }
                                int f6rOkeW7 = UgSSdblux3.f6rOkeW("uTemporalWeight");
                                Integer valueOf3 = Integer.valueOf(f6rOkeW7);
                                if (f6rOkeW7 < 0) {
                                    valueOf3 = null;
                                }
                                if (valueOf3 != null) {
                                    int intValue3 = valueOf3.intValue();
                                    co48wc4.f6rOkeW.getClass();
                                    GLES20.glUniform1f(intValue3, floatValue2);
                                }
                                int f6rOkeW8 = UgSSdblux3.f6rOkeW("uTemporalFirst");
                                Integer valueOf4 = Integer.valueOf(f6rOkeW8);
                                if (f6rOkeW8 < 0) {
                                    valueOf4 = null;
                                }
                                if (valueOf4 != null) {
                                    int intValue4 = valueOf4.intValue();
                                    GLRender_iAknp iaknp3 = co48wc4.f6rOkeW;
                                    float f4 = i30 == 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                                    iaknp3.getClass();
                                    GLES20.glUniform1f(intValue4, f4);
                                }
                                int f6rOkeW9 = UgSSdblux3.f6rOkeW("uTemporalNorm");
                                Integer valueOf5 = Integer.valueOf(f6rOkeW9);
                                if (f6rOkeW9 < 0) {
                                    valueOf5 = null;
                                }
                                if (valueOf5 != null) {
                                    int intValue5 = valueOf5.intValue();
                                    co48wc4.f6rOkeW.getClass();
                                    GLES20.glUniform1f(intValue5, f3);
                                }
                                float f5 = f3;
                                int i37 = i35;
                                arrayList = arrayList8;
                                mqetx = UgSSdblux3;
                                dwUssJk5 = dwUssJk55;
                                i5 = i34;
                                try {
                                    GLRender_co48WC.ezDzCv6(co48wc4, mqetx, obpsH, xke4AdRM, i29, i25, i28, i3, i4, fArr, i2);
                                    dwUssJk5.ezDzCv6(f6rOkeW5);
                                    f3 = f5 + 1.0f;
                                    i29 = i37;
                                } catch (Throwable th4) {
                                    dwUssJk5.ezDzCv6(f6rOkeW5);
                                    throw th4;
                                }
                            } else {
                                GLRender_MQETX mqetx5 = UgSSdblux3;
                                dwUssJk5 = dwUssJk54;
                                mqetx = mqetx5;
                                i5 = i34;
                                arrayList = arrayList8;
                            }
                            GLRender_DwUssJk5 dwUssJk56 = dwUssJk5;
                            UgSSdblux3 = mqetx;
                            dwUssJk54 = dwUssJk56;
                            i25 = i3;
                            i28 = i4;
                            size3 = i5;
                            arrayList7 = arrayList;
                            iArr3 = iArr4;
                            i31 = i32;
                            i30 = i33;
                        }
                        int i38 = i29;
                        dwUssJk54.whjgU();
                        co48wc4.f6rOkeW.getClass();
                        GLES20.glEnable(3042);
                        co48wc4.f6rOkeW.f6rOkeW(0);
                        return i38;
                    }
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:341:0x0bca, code lost:
    
        if (UI_r6 < r7.l844Z) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x06ba, code lost:
    
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:826:0x0210, code lost:
    
        if (r5 != false) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x08bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x09e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x09ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0ae2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0b1d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0b37 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0b4d  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0c50 A[LOOP:9: B:358:0x0c17->B:365:0x0c50, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0c53 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0de5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0dec  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0dfe  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0e1e  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0e29  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0e34  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0e40  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0eb9  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0ec4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0e39  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0e2e  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0e21  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0e13  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0df1  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0f55  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0471  */
    /* JADX WARN: Type inference failed for: r2v37, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v96, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int VIhQS3(List list, float[] fArr, int i, int i2, FvZMtrYmJ fvZMtrYmJ, int i3, int i4, int i5, float[] fArr2, int i6, boolean Ads_z, boolean z2, int i7, Float f, V0kqJS v0kqJS, float[] fArr3, float[] fArr4, int Ads_i8, float[] fArr5, String str) {
        String str2;
        List list2;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        float f2;
        List list3;
        int i13;
        DataModel_EyVXRY eyVXRY;
        String str3;
        int i14;
        int i15;
        String str4;
        String str5;
        int i16;
        String str6;
        int i17;
        ObpsH obpsH;
        int i18;
        float f3;
        int i19;
        int i20;
        Xke4AdRM xke4AdRM;
        int DataModel_i21;
        GLRender_lntaN lntan;
        int i22;
        boolean z3;
        rNQUL1DZ rnqul1dz;
        List list4;
        String str7;
        String str8;
        boolean Ads_z4;
        boolean z5;
        final boolean z6;
        boolean z7;
        ArrayList whjgU;
        boolean z8;
        boolean z9;
        int i23;
        boolean z10;
        int i24;
        boolean z11;
        float[] IexGxNR;
        float[] fArr6;
        boolean z12;
        String str9;
        int i25;
        List list5;
        int i26;
        ?? r2;
        List list6;
        boolean z13;
        String str10;
        int i27;
        List<Xke4AdRM> list7;
        List list8;
        int i28;
        List list9;
        List list10;
        float[] fArr7;
        boolean z14;
        float f4;
        List list11;
        float f5;
        List list12;
        List list13;
        List list14;
        AssetMgmt_rZXh6A5 rzxh6a5;
        int i29;
        int i30;
        AssetMgmt_rZXh6A5 rzxh6a52;
        Xke4AdRM xke4AdRM2;
        int i31;
        hYcqyvGd hycqyvgd;
        int i32;
        DataModel_EyVXRY eyVXRY2;
        int i33;
        int i34;
        final ArrayList arrayList;
        boolean z15;
        boolean z16;
        boolean z17;
        GLRender_MQETX f6rOkeW;
        Rq51cP rq51cP;
        float f6;
        int max;
        int i35;
        int max2;
        int i36;
        int kYyJL6z;
        String str11;
        int i37;
        ObpsH obpsH2;
        DataModel_EyVXRY eyVXRY3;
        String str12;
        boolean z18;
        int i38;
        int i39;
        String str13;
        float[] fArr8;
        float[] fArr9;
        int i40;
        int i41;
        int i42;
        int i43;
        ObpsH obpsH3;
        int i44;
        boolean z19;
        boolean z20;
        float[] fArr10;
        String str14;
        Rq51cP rq51cP2;
        Xke4AdRM xke4AdRM3;
        List list15;
        float UI_f7;
        float floatValue;
        int i45;
        Iterator it;
        float[] v1apS;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int DataModel_i51;
        int UI_i52;
        char c;
        float f8;
        long BeCsUfuE;
        eDyQ1A edyq1a;
        int i53;
        eDyQ1A edyq1a2;
        float[] fArr11;
        int i54;
        String str15;
        int f6rOkeW2;
        List list16;
        int i55;
        String str16;
        ObpsH whjgU2;
        GLRender_lntaN lntan2 = this;
        String str17 = str;
        fArr.getClass();
        String str18 = "stretch_axis";
        String str19 = "twitch";
        String str20 = "camera_shake";
        if (i3 == 0 || z2) {
            str2 = "camera_shake";
            list2 = list;
        } else {
            String str21 = EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW;
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it2.next()).f6rOkeW, str21)) {
                        if (!list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                if (Graphics_lc1.ETXmI((Xke4AdRM) it3.next())) {
                                    ArrayList arrayList2 = new ArrayList(list);
                                    int i56 = 0;
                                    boolean z21 = false;
                                    while (i56 < arrayList2.size()) {
                                        if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) arrayList2.get(i56)).f6rOkeW, str21)) {
                                            int i57 = i56;
                                            while (i57 > 0) {
                                                int i58 = i57 - 1;
                                                if (!Graphics_lc1.ETXmI((Xke4AdRM) arrayList2.get(i58))) {
                                                    Xke4AdRM xke4AdRM4 = (Xke4AdRM) arrayList2.get(i58);
                                                    xke4AdRM4.getClass();
                                                    String str22 = xke4AdRM4.f6rOkeW;
                                                    str22.getClass();
                                                    if ((str22.equals(str20) || !Timeline_an1.jFnKp(str22)) && !str22.equals("stretch_axis")) {
                                                        break;
                                                    }
                                                    if (str22.equals("twitch")) {
                                                        List list17 = rU4Rk7QB.f6rOkeW;
                                                        if (rU4Rk7QB.f6rOkeW(xke4AdRM4.whjgU)) {
                                                            break;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                i57--;
                                            }
                                            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(i57, i56);
                                            String str23 = str21;
                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                                            Iterator it4 = rinpGNjq6.iterator();
                                            while (true) {
                                                vga4y9f vga4y9fVar = (vga4y9f) it4;
                                                if (!vga4y9fVar.QVd7WzeM) {
                                                    break;
                                                }
                                                arrayList3.add((Xke4AdRM) arrayList2.get(vga4y9fVar.nextInt()));
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size = arrayList3.size();
                                            int i59 = 0;
                                            while (i59 < size) {
                                                Object obj = arrayList3.get(i59);
                                                i59++;
                                                if (Graphics_lc1.ETXmI((Xke4AdRM) obj)) {
                                                    arrayList4.add(obj);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                i56++;
                                                str21 = str23;
                                            } else {
                                                while (true) {
                                                    i56++;
                                                    if (i56 >= arrayList2.size()) {
                                                        break;
                                                    }
                                                    String str24 = ((Xke4AdRM) arrayList2.get(i56)).f6rOkeW;
                                                    str24.getClass();
                                                    if ((str24.equals(str20) || !Timeline_an1.jFnKp(str24)) && !str24.equals("stretch_axis") && ((whjgU2 = EffectDef_X5eGk7w.whjgU(str24)) == null || (whjgU2.O6GpiiET == null && whjgU2.v1apS == null))) {
                                                        break;
                                                    }
                                                    if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) arrayList2.get(i56)).f6rOkeW, "twitch")) {
                                                        List list18 = rU4Rk7QB.f6rOkeW;
                                                        if (rU4Rk7QB.f6rOkeW(((Xke4AdRM) arrayList2.get(i56)).whjgU)) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(i57, i56);
                                                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                                                Iterator it5 = rinpGNjq62.iterator();
                                                while (true) {
                                                    vga4y9f vga4y9fVar2 = (vga4y9f) it5;
                                                    if (!vga4y9fVar2.QVd7WzeM) {
                                                        break;
                                                    }
                                                    arrayList5.add((Xke4AdRM) arrayList2.get(vga4y9fVar2.nextInt()));
                                                }
                                                ArrayList arrayList6 = new ArrayList();
                                                int size2 = arrayList5.size();
                                                int i60 = 0;
                                                while (i60 < size2) {
                                                    Object obj2 = arrayList5.get(i60);
                                                    i60++;
                                                    ArrayList arrayList7 = arrayList5;
                                                    Xke4AdRM xke4AdRM5 = (Xke4AdRM) obj2;
                                                    if (arrayList4.isEmpty()) {
                                                        i55 = i57;
                                                        str16 = str20;
                                                    } else {
                                                        i55 = i57;
                                                        int size3 = arrayList4.size();
                                                        str16 = str20;
                                                        int i61 = 0;
                                                        while (i61 < size3) {
                                                            Object obj3 = arrayList4.get(i61);
                                                            i61++;
                                                            int i62 = size3;
                                                            if (((Xke4AdRM) obj3) == xke4AdRM5) {
                                                                break;
                                                            }
                                                            size3 = i62;
                                                        }
                                                    }
                                                    arrayList6.add(obj2);
                                                    arrayList5 = arrayList7;
                                                    i57 = i55;
                                                    str20 = str16;
                                                }
                                                int i63 = i57;
                                                String str25 = str20;
                                                for (int i64 = i63; i64 < i56; i64++) {
                                                    int i65 = i64 - i63;
                                                    arrayList2.set(i64, (Xke4AdRM) (i65 < arrayList6.size() ? arrayList6.get(i65) : arrayList4.get(i65 - arrayList6.size())));
                                                }
                                                str21 = str23;
                                                str20 = str25;
                                                z21 = true;
                                            }
                                        } else {
                                            i56++;
                                        }
                                    }
                                    str2 = str20;
                                    list16 = arrayList2;
                                }
                            }
                        }
                    }
                }
                str2 = "camera_shake";
                list16 = list;
                list2 = list16;
            }
            list16 = list;
            str2 = "camera_shake";
            list2 = list16;
        }
        if (fArr3 != null) {
            Iterator it6 = list2.iterator();
            int i66 = 0;
            while (it6.hasNext()) {
                if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it6.next()).f6rOkeW, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                    UI_i9 = i66;
                    break;
                }
                i66++;
            }
        }
        UI_i9 = -1;
        xuhRWx0Hg xuhrwx0hg = lntan2.ezDzCv6;
        int i67 = xuhrwx0hg.YjE2wtb2;
        int i68 = xuhrwx0hg.wDcZsq;
        DataModel_EyVXRY eyVXRY4 = new DataModel_EyVXRY();
        eyVXRY4.ADIKda = fArr;
        int i69 = xuhrwx0hg.f6rOkeW.f6rOkeW;
        int i70 = lntan2.ezDzCv6.f6rOkeW.whjgU;
        float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
        float sqrt = (i69 <= 0 || i70 <= 0 || i <= 0 || i2 <= 0) ? 0.0f : (float) Math.sqrt((i2 / i70) * (i / i69));
        float ADIKda = EffectDef_kg2B870dM.ADIKda(sqrt);
        float ADIKda2 = (sqrt <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(sqrt) > Float.MAX_VALUE) ? 1.0f : EffectDef_kg2B870dM.ADIKda(sqrt) / sqrt;
        int i71 = i68;
        int i72 = i;
        int i73 = i2;
        int i74 = -1;
        int i75 = 0;
        for (Object obj4 : list2) {
            String str26 = str18;
            int i76 = i75 + 1;
            if (i75 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            Xke4AdRM xke4AdRM6 = (Xke4AdRM) obj4;
            if (i75 < i7 || i75 < i74) {
                i10 = i67;
                i11 = i72;
                i12 = i73;
                f2 = Ads_f9;
                list3 = list2;
                i13 = UI_i9;
                eyVXRY = eyVXRY4;
                str3 = str19;
                i14 = i71;
                i15 = i76;
                str4 = str26;
                str5 = str2;
            } else {
                List list19 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(xke4AdRM6.f6rOkeW);
                if (whjgU3 == null) {
                    i10 = i67;
                    i11 = i72;
                    i12 = i73;
                    list3 = list2;
                    i13 = UI_i9;
                    eyVXRY = eyVXRY4;
                    str3 = str19;
                    i14 = i71;
                    i15 = i76;
                    str4 = str26;
                    str5 = str2;
                    f2 = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    int i77 = i74;
                    if (lntan2.HFMOOd6dn.whjgU(whjgU3.f6rOkeW)) {
                        f2 = TimelineKeyframeEngine.ezDzCv6;
                        lntan2 = this;
                        i10 = i67;
                        i11 = i72;
                        i12 = i73;
                        list3 = list2;
                        i13 = UI_i9;
                        eyVXRY = eyVXRY4;
                        str3 = str19;
                        i14 = i71;
                        i15 = i76;
                        str4 = str26;
                        str5 = str2;
                        i16 = i77;
                    } else {
                        if (EffectDef_kpF3wsvz.efpUr(whjgU3.f6rOkeW, "depth_map")) {
                            ObpsH obpsH4 = rpXZIMGXG.f6rOkeW;
                            if (rpXZIMGXG.whjgU(xke4AdRM6.whjgU)) {
                                Map map = xke4AdRM6.whjgU;
                                map.getClass();
                                int i78 = i67;
                                Float f10 = (Float) map.get("quality");
                                if ((f10 != null ? f10.floatValue() : TimelineKeyframeEngine.ezDzCv6) < 0.5f) {
                                    Object obj5 = yBY4Y.f6rOkeW;
                                    if (!yBY4Y.ADIKda) {
                                        edyq1a = eDyQ1A.ADIKda;
                                        float[] fArr12 = (float[]) eyVXRY4.ADIKda;
                                        if (str17 == null) {
                                            String K9OlLG = H6OWkXZ5h.K9OlLG(str17, "#", i75);
                                            i17 = i75;
                                            fArr11 = fArr12;
                                            i54 = i72;
                                            i53 = i73;
                                            obpsH = whjgU3;
                                            str15 = K9OlLG;
                                            edyq1a2 = edyq1a;
                                        } else {
                                            eDyQ1A edyq1a3 = edyq1a;
                                            int size4 = list2.size();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(i72);
                                            int i79 = i72;
                                            sb.append("x");
                                            sb.append(i73);
                                            sb.append("#");
                                            sb.append(i75);
                                            String wZgCypW = H6OWkXZ5h.wZgCypW("#", size4, sb);
                                            i17 = i75;
                                            i53 = i73;
                                            obpsH = whjgU3;
                                            edyq1a2 = edyq1a3;
                                            fArr11 = fArr12;
                                            i54 = i79;
                                            str15 = wZgCypW;
                                        }
                                        str6 = "#";
                                        i18 = UI_i9;
                                        i16 = i77;
                                        f3 = TimelineKeyframeEngine.ezDzCv6;
                                        lntan2 = this;
                                        f6rOkeW2 = lntan2.f6rOkeW(i78, fArr11, i54, i53, str15, edyq1a2);
                                        i10 = i78;
                                        i11 = i54;
                                        i12 = i53;
                                        if (f6rOkeW2 == 0) {
                                            i19 = f6rOkeW2;
                                            if (EffectDef_kpF3wsvz.efpUr(obpsH.f6rOkeW, str19)) {
                                                List list20 = rU4Rk7QB.f6rOkeW;
                                                if (rU4Rk7QB.f6rOkeW(xke4AdRM6.whjgU) && rU4Rk7QB.AAWjF6fH(xke4AdRM6.whjgU)) {
                                                    xuhRWx0Hg xuhrwx0hg2 = lntan2.ezDzCv6;
                                                    kcU0z kcu0z = xuhrwx0hg2.j8bBm6Bc;
                                                    if (kcu0z != null) {
                                                        Map map2 = xke4AdRM6.whjgU;
                                                        float f11 = lntan2.yzolvGg;
                                                        int i80 = xuhrwx0hg2.f6rOkeW.ezDzCv6;
                                                        map2.getClass();
                                                        lWC9Aq pCMOplmOO = rU4Rk7QB.pCMOplmOO(map2, "time", f11, i80, false);
                                                        Float f12 = (Float) map2.get("timeDirection");
                                                        int JYycKj = ModelVideoImportPipeline.JYycKj(f12 != null ? f12.floatValue() : f3);
                                                        if (JYycKj != 1) {
                                                            c = 2;
                                                            if (JYycKj == 2 || pCMOplmOO.whjgU < f3) {
                                                                f8 = -1.0f;
                                                                float f13 = pCMOplmOO.f6rOkeW * f8;
                                                                Float f14 = (Float) map2.get("amount");
                                                                float floatValue2 = f13 * (f14 == null ? f14.floatValue() : 1.0f);
                                                                Float f15 = (Float) map2.get("timeAmount");
                                                                float floatValue3 = (int) (floatValue2 * (f15 == null ? f15.floatValue() : 50.0f) * (i80 >= 1 ? 1 : i80) * 0.01f);
                                                                if (i80 < 1) {
                                                                    i80 = 1;
                                                                }
                                                                long j = kcu0z.f6rOkeW + ((long) ((floatValue3 / i80) * 1000.0f));
                                                                long j2 = kcu0z.whjgU;
                                                                BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j, j2, Math.max(j2, kcu0z.ezDzCv6 - 1));
                                                                if (BeCsUfuE == kcu0z.f6rOkeW) {
                                                                    GLRender_lntaN lntan3 = lntan2;
                                                                    GLRender_co48WC co48wc = lntan3.AAWjF6fH;
                                                                    if (co48wc == null) {
                                                                        EffectDef_kpF3wsvz.IlzY9q("temporal");
                                                                        throw null;
                                                                    }
                                                                    i20 = i2;
                                                                    xke4AdRM = xke4AdRM6;
                                                                    lntan = lntan3;
                                                                    DataModel_i21 = i17;
                                                                    int whjgU4 = co48wc.whjgU(BeCsUfuE, DataModel_i21, i, i20, true);
                                                                    if (whjgU4 != 0) {
                                                                        UI_i52 = lntan.LjzdkTaiR(i, i20, lwH0w.pCMOplmOO(DataModel_i21, "twitch#time#"), false);
                                                                        lntan.pCMOplmOO(whjgU4, UI_i52, i, i20);
                                                                        GLRender_co48WC co48wc2 = lntan.AAWjF6fH;
                                                                        if (co48wc2 == null) {
                                                                            EffectDef_kpF3wsvz.IlzY9q("temporal");
                                                                            throw null;
                                                                        }
                                                                        co48wc2.QVd7WzeM(whjgU4, i, i20);
                                                                        i11 = i;
                                                                        i12 = i20;
                                                                        z3 = true;
                                                                        i22 = UI_i52;
                                                                        rnqul1dz = obpsH.qLct9R1Ik;
                                                                        if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
                                                                            int QsFrG = lntan.QsFrG(obpsH, xke4AdRM, DataModel_i21, i22, i, i20, (float[]) eyVXRY4.ADIKda);
                                                                            lntan2 = this;
                                                                            i72 = i;
                                                                            i73 = i2;
                                                                            i67 = QsFrG;
                                                                            list3 = list2;
                                                                            i74 = i16;
                                                                            eyVXRY = eyVXRY4;
                                                                            str3 = str19;
                                                                            i15 = i76;
                                                                            str4 = str26;
                                                                            str5 = str2;
                                                                            f2 = f3;
                                                                            i13 = i18;
                                                                        } else {
                                                                            ObpsH obpsH5 = obpsH;
                                                                            if (rnqul1dz != rNQUL1DZ.PARTICLES) {
                                                                                ObpsH obpsH6 = obpsH5;
                                                                                int i81 = i71;
                                                                                if (rnqul1dz == rNQUL1DZ.REPEATER_MODIFIER || rnqul1dz == rNQUL1DZ.SOURCE) {
                                                                                    lntan2 = this;
                                                                                    list3 = list2;
                                                                                    eyVXRY = eyVXRY4;
                                                                                    str3 = str19;
                                                                                    i15 = i76;
                                                                                    str4 = str26;
                                                                                    str5 = str2;
                                                                                    f2 = f3;
                                                                                    i13 = i18;
                                                                                    i14 = i81;
                                                                                    i67 = i22;
                                                                                    i74 = i16;
                                                                                } else if (rnqul1dz == rNQUL1DZ.REPEATER) {
                                                                                    l9Yak HFMOOd6dn = l2o9aG.HFMOOd6dn(list2, DataModel_i21);
                                                                                    int i82 = HFMOOd6dn != null ? HFMOOd6dn.whjgU : i76;
                                                                                    int max3 = Math.max(i16, i82);
                                                                                    if (v0kqJS == null) {
                                                                                        if (!this.BeCsUfuE) {
                                                                                            this.BeCsUfuE = true;
                                                                                        }
                                                                                        i67 = i22;
                                                                                        i71 = i81;
                                                                                        lntan2 = this;
                                                                                        list3 = list2;
                                                                                        eyVXRY = eyVXRY4;
                                                                                        i74 = max3;
                                                                                        str3 = str19;
                                                                                        i15 = i76;
                                                                                        str4 = str26;
                                                                                        str5 = str2;
                                                                                        f2 = f3;
                                                                                        i73 = i12;
                                                                                        i72 = i11;
                                                                                        i13 = i18;
                                                                                    } else {
                                                                                        lntan2 = this;
                                                                                        List list21 = list2;
                                                                                        eyVXRY = eyVXRY4;
                                                                                        String str27 = str19;
                                                                                        String str28 = str2;
                                                                                        i13 = i18;
                                                                                        float[] qLct9R1Ik = lntan2.qLct9R1Ik(list2.subList(DataModel_i21, i82), list2.subList(0, DataModel_i21), v0kqJS, i22, i81, i, i2, fArr, (float[]) eyVXRY4.ADIKda, (z2 && fArr2 == null) ? 0 : i3, fArr2, DataModel_i21);
                                                                                        int i83 = i22;
                                                                                        if (qLct9R1Ik != null) {
                                                                                            i47 = i81 == lntan2.efpUr() ? lntan2.ezDzCv6.JDp16 : lntan2.efpUr();
                                                                                            eyVXRY.ADIKda = qLct9R1Ik;
                                                                                            i48 = i2;
                                                                                            i83 = i81;
                                                                                            i49 = i;
                                                                                        } else {
                                                                                            i47 = i81;
                                                                                            i48 = i12;
                                                                                            i49 = i11;
                                                                                        }
                                                                                        i72 = i49;
                                                                                        i73 = i48;
                                                                                        i67 = i83;
                                                                                        i74 = max3;
                                                                                        str5 = str28;
                                                                                        str3 = str27;
                                                                                        i15 = i76;
                                                                                        str4 = str26;
                                                                                        f2 = f3;
                                                                                        list3 = list21;
                                                                                        i71 = i47;
                                                                                    }
                                                                                } else {
                                                                                    List list22 = list2;
                                                                                    final DataModel_EyVXRY eyVXRY5 = eyVXRY4;
                                                                                    String str29 = str19;
                                                                                    String str30 = str2;
                                                                                    i13 = i18;
                                                                                    int i84 = DataModel_i21;
                                                                                    int i85 = i22;
                                                                                    boolean z22 = obpsH6.wDcZsq || obpsH6.lfEweIeJ;
                                                                                    Iterable rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, i84);
                                                                                    if (!(rinpGNjq63 instanceof Collection) || !((Collection) rinpGNjq63).isEmpty()) {
                                                                                        Iterator it7 = rinpGNjq63.iterator();
                                                                                        while (true) {
                                                                                            vga4y9f vga4y9fVar3 = (vga4y9f) it7;
                                                                                            if (!vga4y9fVar3.hasNext()) {
                                                                                                break;
                                                                                            }
                                                                                            list4 = list22;
                                                                                            Xke4AdRM xke4AdRM7 = (Xke4AdRM) list4.get(vga4y9fVar3.nextInt());
                                                                                            xke4AdRM7.getClass();
                                                                                            String str31 = xke4AdRM7.f6rOkeW;
                                                                                            str31.getClass();
                                                                                            if (str31.equals(str30) || !Timeline_an1.jFnKp(str31)) {
                                                                                                str7 = str26;
                                                                                                if (!str31.equals(str7)) {
                                                                                                    str8 = str29;
                                                                                                    str26 = str7;
                                                                                                    list22 = list4;
                                                                                                    str29 = str8;
                                                                                                }
                                                                                            } else {
                                                                                                str7 = str26;
                                                                                            }
                                                                                            str8 = str29;
                                                                                            if (!EffectDef_kpF3wsvz.efpUr(str31, str8)) {
                                                                                                break;
                                                                                            }
                                                                                            List list23 = rU4Rk7QB.f6rOkeW;
                                                                                            if (!rU4Rk7QB.f6rOkeW(xke4AdRM7.whjgU)) {
                                                                                                break;
                                                                                            }
                                                                                            str26 = str7;
                                                                                            list22 = list4;
                                                                                            str29 = str8;
                                                                                        }
                                                                                    }
                                                                                    str8 = str29;
                                                                                    str7 = str26;
                                                                                    list4 = list22;
                                                                                    boolean z23 = false;
                                                                                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(obpsH6.ezDzCv6(), EffectDef_X5eGk7w.HFMOOd6dn.ezDzCv6());
                                                                                    boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(obpsH6.ezDzCv6(), str30);
                                                                                    List<Xke4AdRM> subList = list4.subList(0, i84);
                                                                                    if (subList == null || !subList.isEmpty()) {
                                                                                        Iterator it8 = subList.iterator();
                                                                                        while (it8.hasNext()) {
                                                                                            Ads_z4 = z3;
                                                                                            if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it8.next()).whjgU(), str30)) {
                                                                                                z5 = true;
                                                                                                break;
                                                                                            }
                                                                                            z3 = Ads_z4;
                                                                                        }
                                                                                    }
                                                                                    Ads_z4 = z3;
                                                                                    z5 = false;
                                                                                    boolean z24 = z5 && tGbU5au() != null;
                                                                                    if ((efpUr || efpUr2) && Graphics_lc1.AAWjF6fH(subList, efpUr) && !z24) {
                                                                                        if (!subList.isEmpty()) {
                                                                                            Iterator it9 = subList.iterator();
                                                                                            while (it9.hasNext()) {
                                                                                                z6 = efpUr;
                                                                                                z7 = z5;
                                                                                                if (!this.HFMOOd6dn.whjgU(((Xke4AdRM) it9.next()).whjgU())) {
                                                                                                    z5 = z7;
                                                                                                    efpUr = z6;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        z6 = efpUr;
                                                                                        z7 = z5;
                                                                                        final int i86 = 0;
                                                                                        whjgU = this.ul9uLJUM.whjgU(Graphics_lc1.QVd7WzeM(subList, new dLG4I(this) { // from class: RqsCBCi49
                                                                                            public final /* synthetic */ GLRender_lntaN AAWjF6fH;

                                                                                            {
                                                                                                this.AAWjF6fH = this;
                                                                                            }

                                                                                            @Override // defpackage.dLG4I
                                                                                            public final Object invoke(Object obj6) {
                                                                                                int i87 = i86;
                                                                                                DataModel_EyVXRY eyVXRY6 = eyVXRY5;
                                                                                                GLRender_lntaN lntan4 = this.AAWjF6fH;
                                                                                                List list24 = (List) obj6;
                                                                                                switch (i87) {
                                                                                                    case 0:
                                                                                                        list24.getClass();
                                                                                                        break;
                                                                                                    default:
                                                                                                        list24.getClass();
                                                                                                        break;
                                                                                                }
                                                                                                return lntan4.v1apS(list24, (float[]) eyVXRY6.ADIKda);
                                                                                            }
                                                                                        }));
                                                                                        if (subList != null || !subList.isEmpty()) {
                                                                                            for (Xke4AdRM xke4AdRM8 : subList) {
                                                                                                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM8.whjgU(), str8)) {
                                                                                                    List list24 = rU4Rk7QB.f6rOkeW;
                                                                                                    if (rU4Rk7QB.f6rOkeW(xke4AdRM8.ezDzCv6())) {
                                                                                                        z8 = true;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        z8 = false;
                                                                                        if (subList != null || !subList.isEmpty()) {
                                                                                            for (Xke4AdRM xke4AdRM9 : subList) {
                                                                                                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                                                                                                if (JmgJQgjg.pCMOplmOO(xke4AdRM9.whjgU())) {
                                                                                                    z9 = true;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        z9 = false;
                                                                                        if (!Ads_z4 && !z8 && !z9 && (!z7 || whjgU != null)) {
                                                                                            if (z2) {
                                                                                                if (z6) {
                                                                                                    if (whjgU == null && (subList == null || !subList.isEmpty())) {
                                                                                                        for (Xke4AdRM xke4AdRM10 : subList) {
                                                                                                            xke4AdRM10.getClass();
                                                                                                            String str32 = xke4AdRM10.f6rOkeW;
                                                                                                            str32.getClass();
                                                                                                            if ((!str32.equals(str30) && Timeline_an1.jFnKp(str32)) || str32.equals(str7)) {
                                                                                                                if (EffectDef_kpF3wsvz.efpUr(str32, str8)) {
                                                                                                                    List list25 = rU4Rk7QB.f6rOkeW;
                                                                                                                    if (!rU4Rk7QB.f6rOkeW(xke4AdRM10.whjgU)) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i23 = i3;
                                                                                            if (i23 != 0) {
                                                                                                Set set = Zuh1Rq.f6rOkeW;
                                                                                                if (Zuh1Rq.whjgU(list4, i84, whjgU != null)) {
                                                                                                    z10 = true;
                                                                                                    if (whjgU != null) {
                                                                                                        i24 = i23;
                                                                                                        z11 = z10;
                                                                                                    } else {
                                                                                                        if (z6 && z23) {
                                                                                                            if (subList == null || !subList.isEmpty()) {
                                                                                                                for (Xke4AdRM xke4AdRM11 : subList) {
                                                                                                                    i24 = i23;
                                                                                                                    xke4AdRM11.getClass();
                                                                                                                    z11 = z10;
                                                                                                                    String str33 = xke4AdRM11.f6rOkeW;
                                                                                                                    str33.getClass();
                                                                                                                    if ((!str33.equals(str30) && Timeline_an1.jFnKp(str33)) || str33.equals(str7)) {
                                                                                                                        if (EffectDef_kpF3wsvz.efpUr(str33, str8)) {
                                                                                                                            List list26 = rU4Rk7QB.f6rOkeW;
                                                                                                                            if (!rU4Rk7QB.f6rOkeW(xke4AdRM11.whjgU)) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        z10 = z11;
                                                                                                                        i23 = i24;
                                                                                                                    }
                                                                                                                    z12 = false;
                                                                                                                }
                                                                                                            }
                                                                                                            i24 = i23;
                                                                                                            z11 = z10;
                                                                                                            z12 = true;
                                                                                                            if (i24 != 0 || z12) {
                                                                                                                IexGxNR = IexGxNR(subList, (float[]) eyVXRY5.ADIKda);
                                                                                                                fArr6 = IexGxNR;
                                                                                                            }
                                                                                                        } else {
                                                                                                            i24 = i23;
                                                                                                            z11 = z10;
                                                                                                            if (z11 && !z6 && i84 > 0) {
                                                                                                                IexGxNR = IexGxNR(subList, (float[]) eyVXRY5.ADIKda);
                                                                                                                fArr6 = IexGxNR;
                                                                                                            }
                                                                                                        }
                                                                                                        if (!z6 && (!z11 || (i84 != 0 && fArr6 == null && whjgU == null))) {
                                                                                                            str9 = str8;
                                                                                                            i25 = 0;
                                                                                                        } else {
                                                                                                            str9 = str8;
                                                                                                            i25 = i24;
                                                                                                        }
                                                                                                        if (z6) {
                                                                                                            ArrayList K9OlLG2 = Graphics_lc1.K9OlLG(list4.subList(i76, list4.size()), (fArr6 == null || !Je7HgT(subList)) ? 1 : 9);
                                                                                                            r2 = new ArrayList();
                                                                                                            i26 = i76;
                                                                                                            int size5 = K9OlLG2.size();
                                                                                                            list5 = subList;
                                                                                                            for (int i87 = 0; i87 < size5; i87 = i46) {
                                                                                                                int i88 = size5;
                                                                                                                Object obj6 = K9OlLG2.get(i87);
                                                                                                                int i89 = i87 + 1;
                                                                                                                Xke4AdRM xke4AdRM12 = (Xke4AdRM) obj6;
                                                                                                                ArrayList arrayList8 = K9OlLG2;
                                                                                                                String whjgU5 = xke4AdRM12.whjgU();
                                                                                                                whjgU5.getClass();
                                                                                                                if ((whjgU5.equals(str30) || !Timeline_an1.jFnKp(whjgU5)) && !whjgU5.equals(str7)) {
                                                                                                                    ObpsH whjgU6 = EffectDef_X5eGk7w.whjgU(whjgU5);
                                                                                                                    if (whjgU6 == null) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    i46 = i89;
                                                                                                                    if (whjgU6.O6GpiiET == null && whjgU6.v1apS == null) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    i46 = i89;
                                                                                                                }
                                                                                                                if (this.HFMOOd6dn.whjgU(xke4AdRM12.whjgU())) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                r2.add(obj6);
                                                                                                                size5 = i88;
                                                                                                                K9OlLG2 = arrayList8;
                                                                                                            }
                                                                                                        } else {
                                                                                                            list5 = subList;
                                                                                                            i26 = i76;
                                                                                                            r2 = iSrlW8ZYG.ADIKda;
                                                                                                        }
                                                                                                        list6 = r2;
                                                                                                        if (!list6.isEmpty()) {
                                                                                                            Iterator it10 = list6.iterator();
                                                                                                            while (it10.hasNext()) {
                                                                                                                String whjgU7 = ((Xke4AdRM) it10.next()).whjgU();
                                                                                                                whjgU7.getClass();
                                                                                                                ObpsH whjgU8 = EffectDef_X5eGk7w.whjgU(whjgU7);
                                                                                                                if (whjgU8 != null && (whjgU8.O6GpiiET != null || whjgU8.v1apS != null)) {
                                                                                                                    z13 = true;
                                                                                                                    break;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        z13 = false;
                                                                                                        if (z13) {
                                                                                                            final int i90 = 1;
                                                                                                            str10 = str7;
                                                                                                            i27 = i26;
                                                                                                            list7 = list5;
                                                                                                            list8 = list6;
                                                                                                            i28 = i81;
                                                                                                            list9 = nATouEU(this.ul9uLJUM.whjgU(Graphics_lc1.QVd7WzeM(list6, new dLG4I(this) { // from class: RqsCBCi49
                                                                                                                public final /* synthetic */ GLRender_lntaN AAWjF6fH;

                                                                                                                {
                                                                                                                    this.AAWjF6fH = this;
                                                                                                                }

                                                                                                                @Override // defpackage.dLG4I
                                                                                                                public final Object invoke(Object obj62) {
                                                                                                                    int i872 = i90;
                                                                                                                    DataModel_EyVXRY eyVXRY6 = eyVXRY5;
                                                                                                                    GLRender_lntaN lntan4 = this.AAWjF6fH;
                                                                                                                    List list242 = (List) obj62;
                                                                                                                    switch (i872) {
                                                                                                                        case 0:
                                                                                                                            list242.getClass();
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            list242.getClass();
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    return lntan4.v1apS(list242, (float[]) eyVXRY6.ADIKda);
                                                                                                                }
                                                                                                            })), (float[]) eyVXRY5.ADIKda, i, i2, f);
                                                                                                        } else {
                                                                                                            str10 = str7;
                                                                                                            i27 = i26;
                                                                                                            list7 = list5;
                                                                                                            list8 = list6;
                                                                                                            i28 = i81;
                                                                                                            list9 = null;
                                                                                                        }
                                                                                                        if (!z13 || list8.isEmpty()) {
                                                                                                            list10 = list8;
                                                                                                            fArr7 = null;
                                                                                                        } else {
                                                                                                            float[] fArr13 = (float[]) eyVXRY5.ADIKda;
                                                                                                            fArr13.getClass();
                                                                                                            if (fArr13.length < 4) {
                                                                                                                list10 = list8;
                                                                                                                v1apS = null;
                                                                                                            } else {
                                                                                                                list10 = list8;
                                                                                                                v1apS = v1apS(list10, fArr13);
                                                                                                            }
                                                                                                            fArr7 = v1apS;
                                                                                                        }
                                                                                                        z14 = fArr7 == null || list9 != null;
                                                                                                        int size6 = z14 ? list10.size() + i27 : i16;
                                                                                                        if (fArr6 == null || whjgU != null) {
                                                                                                            list7.getClass();
                                                                                                            float f16 = 1.0f;
                                                                                                            for (Xke4AdRM xke4AdRM13 : list7) {
                                                                                                                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM13.f6rOkeW, "transform")) {
                                                                                                                    Float f17 = (Float) xke4AdRM13.whjgU.get("opacity");
                                                                                                                    list11 = list9;
                                                                                                                    f16 = EffectDef_p54LN8d.j8bBm6Bc(f17 != null ? f17.floatValue() : 1.0f, f3, 1.0f) * f16;
                                                                                                                } else {
                                                                                                                    list11 = list9;
                                                                                                                }
                                                                                                                list9 = list11;
                                                                                                                f3 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                            }
                                                                                                            f4 = f16;
                                                                                                        } else {
                                                                                                            f4 = 1.0f;
                                                                                                        }
                                                                                                        List list27 = list9;
                                                                                                        if (z14) {
                                                                                                            Iterator it11 = list10.iterator();
                                                                                                            f5 = 1.0f;
                                                                                                            while (it11.hasNext()) {
                                                                                                                Xke4AdRM xke4AdRM14 = (Xke4AdRM) it11.next();
                                                                                                                if (EffectDef_kpF3wsvz.efpUr(xke4AdRM14.f6rOkeW, "transform")) {
                                                                                                                    Float f18 = (Float) xke4AdRM14.whjgU.get("opacity");
                                                                                                                    it = it11;
                                                                                                                    f5 = EffectDef_p54LN8d.j8bBm6Bc(f18 != null ? f18.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * f5;
                                                                                                                } else {
                                                                                                                    it = it11;
                                                                                                                }
                                                                                                                it11 = it;
                                                                                                            }
                                                                                                        } else {
                                                                                                            f5 = 1.0f;
                                                                                                        }
                                                                                                        float f19 = f4 * f5;
                                                                                                        final boolean z25 = (fArr6 == null && Je7HgT(list7)) || (z14 && Je7HgT(list10));
                                                                                                        if (efpUr2) {
                                                                                                            list12 = list10;
                                                                                                            list13 = list4;
                                                                                                            list14 = list27;
                                                                                                            rzxh6a5 = M2b6zB(xke4AdRM, tGbU5au(), (float[]) eyVXRY5.ADIKda, i, i2, f);
                                                                                                        } else {
                                                                                                            list12 = list10;
                                                                                                            list13 = list4;
                                                                                                            list14 = list27;
                                                                                                            rzxh6a5 = null;
                                                                                                        }
                                                                                                        final boolean z26 = rzxh6a5 == null && ((float[]) rzxh6a5.ADIKda).length > 1;
                                                                                                        if (z6) {
                                                                                                            int size7 = z14 ? list12.size() + i27 : i27;
                                                                                                            rzxh6a52 = rzxh6a5;
                                                                                                            List list28 = list13;
                                                                                                            xke4AdRM2 = xke4AdRM;
                                                                                                            i31 = 2;
                                                                                                            lntan2 = this;
                                                                                                            hycqyvgd = lntan2.lfEweIeJ(list28, size7, (float[]) eyVXRY5.ADIKda, i, i2, f);
                                                                                                            list3 = list28;
                                                                                                            i29 = i;
                                                                                                            i30 = i2;
                                                                                                        } else {
                                                                                                            i29 = i;
                                                                                                            i30 = i2;
                                                                                                            rzxh6a52 = rzxh6a5;
                                                                                                            list3 = list13;
                                                                                                            xke4AdRM2 = xke4AdRM;
                                                                                                            i31 = 2;
                                                                                                            lntan2 = this;
                                                                                                            hycqyvgd = null;
                                                                                                        }
                                                                                                        final List Iae6nVod2 = (hycqyvgd != null || list14 == null) ? list14 : BVWVeKmIb.Iae6nVod2(list14, new EMCXCea(((PhzDg1d4w) hycqyvgd.pCMOplmOO).whjgU()));
                                                                                                        if (hycqyvgd != null && list14 == null) {
                                                                                                            if (fArr7 == null) {
                                                                                                                fArr7 = Timeline_vOY1MgJ.l844Z;
                                                                                                            }
                                                                                                            float[] whjgU9 = ((PhzDg1d4w) hycqyvgd.pCMOplmOO).whjgU();
                                                                                                            float[] fArr14 = new float[9];
                                                                                                            i45 = 0;
                                                                                                            while (i45 < 3) {
                                                                                                                float[] fArr15 = whjgU9;
                                                                                                                int i91 = 0;
                                                                                                                while (i91 < 3) {
                                                                                                                    int i92 = i91;
                                                                                                                    float f20 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                                    for (int i93 = 0; i93 < 3; i93++) {
                                                                                                                        f20 = (fArr7[(i93 * 3) + i92] * fArr15[(i45 * 3) + i93]) + f20;
                                                                                                                    }
                                                                                                                    fArr14[(i45 * 3) + i92] = f20;
                                                                                                                    i91 = i92 + 1;
                                                                                                                }
                                                                                                                i45++;
                                                                                                                whjgU9 = fArr15;
                                                                                                            }
                                                                                                            fArr7 = fArr14;
                                                                                                        }
                                                                                                        int i94 = i85;
                                                                                                        int i95 = i28;
                                                                                                        int i96 = 0;
                                                                                                        for (Object obj7 : obpsH6.l844Z) {
                                                                                                            int i97 = i96 + 1;
                                                                                                            if (i96 < 0) {
                                                                                                                oq9Xze3p.Je7HgT();
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Rq51cP rq51cP3 = (Rq51cP) obj7;
                                                                                                            int i98 = i94;
                                                                                                            String str34 = rq51cP3.ul9uLJUM;
                                                                                                            int i99 = i95;
                                                                                                            if (str34 != null) {
                                                                                                                Float f21 = (Float) xke4AdRM2.ezDzCv6().get(str34);
                                                                                                                if (f21 != null) {
                                                                                                                    floatValue = f21.floatValue();
                                                                                                                } else {
                                                                                                                    uPO8W l844Z = obpsH6.l844Z(str34);
                                                                                                                    Float valueOf = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
                                                                                                                    floatValue = valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                                                                                                                }
                                                                                                            }
                                                                                                            if (!rq51cP3.HFMOOd6dn.isEmpty()) {
                                                                                                                List list29 = rq51cP3.HFMOOd6dn;
                                                                                                                if (!list29.isEmpty()) {
                                                                                                                    Iterator it12 = list29.iterator();
                                                                                                                    while (it12.hasNext()) {
                                                                                                                        String str35 = (String) it12.next();
                                                                                                                        Iterator it13 = it12;
                                                                                                                        Float f22 = (Float) xke4AdRM2.ezDzCv6().get(str35);
                                                                                                                        if (f22 == null) {
                                                                                                                            uPO8W l844Z2 = obpsH6.l844Z(str35);
                                                                                                                            f22 = l844Z2 != null ? Float.valueOf(l844Z2.ezDzCv6) : null;
                                                                                                                            if (f22 == null) {
                                                                                                                                UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                                                if (UI_f7 >= rq51cP3.l844Z) {
                                                                                                                                    it12 = it13;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        UI_f7 = f22.floatValue();
                                                                                                                        if (UI_f7 >= rq51cP3.l844Z) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                str11 = str6;
                                                                                                                i37 = i84;
                                                                                                                i43 = i85;
                                                                                                                obpsH2 = obpsH6;
                                                                                                                eyVXRY3 = eyVXRY5;
                                                                                                                str12 = str30;
                                                                                                                z18 = z23;
                                                                                                                i38 = i27;
                                                                                                                i39 = i31;
                                                                                                                str13 = str9;
                                                                                                                fArr8 = fArr7;
                                                                                                                fArr9 = fArr6;
                                                                                                                i40 = i12;
                                                                                                                i41 = i11;
                                                                                                                i42 = i98;
                                                                                                                i95 = i99;
                                                                                                                z15 = z26;
                                                                                                                z16 = z25;
                                                                                                                str14 = str10;
                                                                                                                list15 = list7;
                                                                                                                arrayList = whjgU;
                                                                                                                xke4AdRM3 = xke4AdRM2;
                                                                                                                z17 = z6;
                                                                                                                i11 = i41;
                                                                                                                i12 = i40;
                                                                                                                int i100 = i42;
                                                                                                                i85 = i43;
                                                                                                                i94 = i100;
                                                                                                                i30 = i2;
                                                                                                                obpsH6 = obpsH2;
                                                                                                                fArr6 = fArr9;
                                                                                                                fArr7 = fArr8;
                                                                                                                xke4AdRM2 = xke4AdRM3;
                                                                                                                z6 = z17;
                                                                                                                z25 = z16;
                                                                                                                z26 = z15;
                                                                                                                list7 = list15;
                                                                                                                str9 = str13;
                                                                                                                i27 = i38;
                                                                                                                i31 = i39;
                                                                                                                str10 = str14;
                                                                                                                i84 = i37;
                                                                                                                str6 = str11;
                                                                                                                i96 = i97;
                                                                                                                str30 = str12;
                                                                                                                eyVXRY5 = eyVXRY3;
                                                                                                                i29 = i;
                                                                                                                z23 = z18;
                                                                                                                whjgU = arrayList;
                                                                                                            }
                                                                                                            if (z26 || z25 || Iae6nVod2 != null || whjgU != null) {
                                                                                                                String ezDzCv6 = obpsH6.ezDzCv6();
                                                                                                                int i101 = 6;
                                                                                                                String RB9Whqf = Iae6nVod2 != null ? BVWVeKmIb.RB9Whqf(Iae6nVod2, ",", null, null, new jIrlR(i101), 30) : null;
                                                                                                                if (RB9Whqf == null) {
                                                                                                                    RB9Whqf = "";
                                                                                                                }
                                                                                                                int i102 = i96;
                                                                                                                String concat = whjgU != null ? "|src:".concat(BVWVeKmIb.RB9Whqf(whjgU, ",", null, null, new jIrlR(i101), 30)) : "";
                                                                                                                arrayList = whjgU;
                                                                                                                z15 = z26;
                                                                                                                z16 = z25;
                                                                                                                z17 = z6;
                                                                                                                f6rOkeW = lntan2.ul9uLJUM.f6rOkeW(ezDzCv6, i102, rq51cP3, cJndfciT.VqSO4Lt(RB9Whqf, concat, z25 ? ":bicubic" : "", z26 ? ":shake-mb" : ""), new dLG4I() { // from class: WqBV6o
                                                                                                                    @Override // defpackage.dLG4I
                                                                                                                    public final Object invoke(Object obj8) {
                                                                                                                        String str36 = (String) obj8;
                                                                                                                        str36.getClass();
                                                                                                                        if (z26) {
                                                                                                                            String f6rOkeW3 = PoseTrack_DGmslz.f6rOkeW(PoseTrack_DGmslz.ezDzCv6());
                                                                                                                            String udFZ2CUi2 = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(f6rOkeW3, "vec4 shakeImage(vec2 uv) {", "vec4 shakeImage(vec2 uv, vec4 pose) {"), "vec4 pose = uShakePose;", "");
                                                                                                                            if (!FrFCZD.UhKhm3qDn(str36, f6rOkeW3, false)) {
                                                                                                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                                                                                return null;
                                                                                                                            }
                                                                                                                            str36 = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str36, f6rOkeW3, udFZ2CUi2), "void main() { gl_FragColor = shakeImage(vTex); }", "\n                uniform vec4 uShakePath[16];\n                uniform float uShakeCount;\n                void main() {\n                    vec4 sum = vec4(0.0);\n                    for (int i = 0; i < 16; i++) {\n                        if (float(i) >= uShakeCount) break;\n                        sum += shakeImage(vTex, uShakePath[i]);\n                    }\n                    gl_FragColor = sum / uShakeCount;\n                }\n            ");
                                                                                                                        }
                                                                                                                        List list30 = arrayList;
                                                                                                                        if (list30 != null) {
                                                                                                                            if (list30.isEmpty()) {
                                                                                                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                                                                                return null;
                                                                                                                            }
                                                                                                                            StringBuilder sb2 = new StringBuilder("vec4 sourceRaw(vec2 uv) {\nif(uWideCopy < 0.5) {if(uv.x<0.0||uv.x>1.0||uv.y<0.0||uv.y>1.0) return vec4(0.0);return texture2D(uOriginal,uv);}\nvec3 q=uLayerToLocal*vec3(uv,1.0);if(q.Ads_z<=0.001) return vec4(0.0);vec2 p=q.xy/q.Ads_z;\nvec4 fit=uWideFit.x>0.0?uWideFit:vec4(1.0,1.0,0.0,0.0);vec2 c=vec2(p.x*fit.x+fit.Ads_z,1.0-(p.y*fit.y+fit.w));\nif(c.x<0.0||c.x>1.0||c.y<0.0||c.y>1.0) return vec4(0.0);return texture2D(uWideSource,c);}\n");
                                                                                                                            String str37 = "sourceRaw";
                                                                                                                            int i103 = 0;
                                                                                                                            for (Object obj9 : list30) {
                                                                                                                                int i104 = i103 + 1;
                                                                                                                                if (i103 < 0) {
                                                                                                                                    oq9Xze3p.Je7HgT();
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                dVdZJMa dvdzjma = (dVdZJMa) obj9;
                                                                                                                                String pCMOplmOO2 = lwH0w.pCMOplmOO(i103, "sourceRead");
                                                                                                                                if (dvdzjma instanceof EMCXCea) {
                                                                                                                                    String ADIKda3 = lwH0w.ADIKda(i103, "uSource", "_");
                                                                                                                                    String ADIKda4 = lwH0w.ADIKda(i103, "uSource", "_");
                                                                                                                                    StringBuilder kYyJL6z2 = H6OWkXZ5h.kYyJL6z("uniform mat3 ", ADIKda3, "Map;\nvec4 ", pCMOplmOO2, "(vec2 p) {vec3 q=");
                                                                                                                                    kYyJL6z2.append(ADIKda4);
                                                                                                                                    kYyJL6z2.append("Map*vec3(p,1.0);if(q.Ads_z<=0.001) return vec4(0.0);return ");
                                                                                                                                    kYyJL6z2.append((Object) str37);
                                                                                                                                    kYyJL6z2.append("(q.xy/q.Ads_z);}\n");
                                                                                                                                    sb2.append(kYyJL6z2.toString());
                                                                                                                                } else {
                                                                                                                                    if (!(dvdzjma instanceof wZSTQrWb)) {
                                                                                                                                        Analytics_hLre3N.ADIKda();
                                                                                                                                        return null;
                                                                                                                                    }
                                                                                                                                    String str38 = ((wZSTQrWb) dvdzjma).f6rOkeW.v1apS;
                                                                                                                                    if (str38 == null) {
                                                                                                                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                                                                                        return null;
                                                                                                                                    }
                                                                                                                                    sb2.append(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str38, "%P%", "uSource" + i103 + "_"), "%FN%", pCMOplmOO2), "%READ%", str37));
                                                                                                                                    sb2.append('\n');
                                                                                                                                }
                                                                                                                                i103 = i104;
                                                                                                                                str37 = pCMOplmOO2;
                                                                                                                            }
                                                                                                                            if (z6) {
                                                                                                                                int oi1me3gJ = FrFCZD.oi1me3gJ(str36, "vec4 tapLocal(vec2 local)", 0, false, 6);
                                                                                                                                int oi1me3gJ2 = FrFCZD.oi1me3gJ(str36, "void main()", oi1me3gJ, false, 4);
                                                                                                                                if (oi1me3gJ < 0 || oi1me3gJ2 <= oi1me3gJ) {
                                                                                                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                                                                                    return null;
                                                                                                                                }
                                                                                                                                str36 = str36.substring(0, oi1me3gJ) + ((Object) sb2) + "vec4 tapLocal(vec2 local) {vec3 q=uLocalToUv*vec3(local,1.0);if(q.Ads_z<=0.001) return vec4(0.0);return " + ((Object) str37) + "(q.xy/q.Ads_z);}\n" + str36.substring(oi1me3gJ2);
                                                                                                                            } else {
                                                                                                                                str36 = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str36, "// %SHAKE_PREFIX%", "uniform sampler2D uOriginal;\n" + ((Object) sb2)), "return sampleLayer(p);", "return " + ((Object) str37) + "(p) * (1.0-uFoldFade);"), "return sampleLayer(p) * coverage;", "return " + ((Object) str37) + "(p) * coverage * (1.0-uFoldFade);"), "return sampleLayer(uv);", "return " + ((Object) str37) + "(uv) * (1.0-uFoldFade);");
                                                                                                                            }
                                                                                                                        }
                                                                                                                        List list31 = Iae6nVod2;
                                                                                                                        if (list31 != null) {
                                                                                                                            str36 = Graphics_lc1.u7AVZt5(str36, list31);
                                                                                                                        }
                                                                                                                        return z25 ? Graphics_lc1.UgSSdblux(str36) : str36;
                                                                                                                    }
                                                                                                                });
                                                                                                                i96 = i102;
                                                                                                                rq51cP = rq51cP3;
                                                                                                            } else {
                                                                                                                f6rOkeW = u7AVZt5(lntan2, obpsH6.ezDzCv6(), i96, rq51cP3);
                                                                                                                rq51cP = rq51cP3;
                                                                                                                z15 = z26;
                                                                                                                z16 = z25;
                                                                                                                arrayList = whjgU;
                                                                                                                z17 = z6;
                                                                                                            }
                                                                                                            if (f6rOkeW == null) {
                                                                                                                str11 = str6;
                                                                                                                i37 = i84;
                                                                                                                i43 = i85;
                                                                                                                obpsH2 = obpsH6;
                                                                                                                eyVXRY3 = eyVXRY5;
                                                                                                                str12 = str30;
                                                                                                                z18 = z23;
                                                                                                                i38 = i27;
                                                                                                                i39 = i31;
                                                                                                                str13 = str9;
                                                                                                                fArr8 = fArr7;
                                                                                                                fArr9 = fArr6;
                                                                                                                i40 = i12;
                                                                                                                i41 = i11;
                                                                                                                i42 = i98;
                                                                                                                i95 = i99;
                                                                                                            } else {
                                                                                                                boolean z27 = rq51cP.UgSSdblux;
                                                                                                                GLRender_MQETX mqetx = f6rOkeW;
                                                                                                                float f23 = rq51cP.whjgU;
                                                                                                                if (z27) {
                                                                                                                    f23 *= ADIKda2;
                                                                                                                }
                                                                                                                if (hycqyvgd != null) {
                                                                                                                    max = ((PhzDg1d4w) hycqyvgd.pCMOplmOO).whjgU;
                                                                                                                    f6 = f23;
                                                                                                                } else {
                                                                                                                    f6 = f23;
                                                                                                                    max = Math.max(1, Math.round(i29 * f23));
                                                                                                                }
                                                                                                                if (hycqyvgd != null) {
                                                                                                                    max2 = ((PhzDg1d4w) hycqyvgd.pCMOplmOO).ezDzCv6;
                                                                                                                    i35 = i85;
                                                                                                                } else {
                                                                                                                    int round = Math.round(i30 * f6);
                                                                                                                    i35 = i85;
                                                                                                                    max2 = Math.max(1, round);
                                                                                                                }
                                                                                                                String K9OlLG3 = H6OWkXZ5h.K9OlLG(obpsH6.ezDzCv6(), str6, i84);
                                                                                                                if (hycqyvgd != null) {
                                                                                                                    i36 = i25;
                                                                                                                    kYyJL6z = hycqyvgd.whjgU;
                                                                                                                } else {
                                                                                                                    i36 = i25;
                                                                                                                    kYyJL6z = z22 ? lntan2.kYyJL6z(H6OWkXZ5h.K9OlLG(K9OlLG3, str6, i96), max, max2, rq51cP) : i99;
                                                                                                                }
                                                                                                                if (kYyJL6z != 0) {
                                                                                                                    hYcqyvGd hycqyvgd2 = hycqyvgd;
                                                                                                                    Integer num = rq51cP.ezDzCv6;
                                                                                                                    if (num != null) {
                                                                                                                        Integer num2 = (!z22 || num.intValue() >= i96) ? null : num;
                                                                                                                        if (num2 != null) {
                                                                                                                            obpsH3 = obpsH6;
                                                                                                                            GptDWXF64 gptDWXF64 = (GptDWXF64) lntan2.rj2oTU.get(K9OlLG3 + str6 + num2.intValue());
                                                                                                                            Integer valueOf2 = gptDWXF64 != null ? Integer.valueOf(gptDWXF64.f6rOkeW) : null;
                                                                                                                            if (valueOf2 != null) {
                                                                                                                                i44 = valueOf2.intValue();
                                                                                                                                GLRender_iAknp.wZgCypW(lntan2.whjgU, kYyJL6z);
                                                                                                                                lntan2.whjgU.qLct9R1Ik(0, 0, max, max2);
                                                                                                                                lntan2.whjgU.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                                                                                                lntan2.whjgU.l844Z(16384);
                                                                                                                                lntan2.whjgU.pCMOplmOO(3042);
                                                                                                                                int i103 = i44;
                                                                                                                                if (rq51cP.ADIKda) {
                                                                                                                                    lntan2.whjgU.pCMOplmOO(3024);
                                                                                                                                }
                                                                                                                                Xke4AdRM whjgU10 = hycqyvgd2 != null ? wtAwY0nl.whjgU(xke4AdRM2) : xke4AdRM2;
                                                                                                                                float[] fArr16 = (float[]) eyVXRY5.ADIKda;
                                                                                                                                i38 = i27;
                                                                                                                                float f24 = 1.0f - f19;
                                                                                                                                if (hycqyvgd2 != null) {
                                                                                                                                    fArr10 = new float[i31];
                                                                                                                                    z20 = false;
                                                                                                                                    fArr10[0] = 1.0f / i29;
                                                                                                                                    z19 = true;
                                                                                                                                    fArr10[1] = 1.0f / i30;
                                                                                                                                } else {
                                                                                                                                    z19 = true;
                                                                                                                                    z20 = false;
                                                                                                                                    fArr10 = null;
                                                                                                                                }
                                                                                                                                int i104 = i13;
                                                                                                                                float[] fArr17 = i84 == i104 ? fArr3 : null;
                                                                                                                                float[] fArr18 = fArr10;
                                                                                                                                List list30 = list7;
                                                                                                                                float[] ADIKda3 = z17 ? PoseTrack_qaKvrPKX.ADIKda(xke4AdRM2, list30) : null;
                                                                                                                                List list31 = Iae6nVod2;
                                                                                                                                int i105 = i19 != 0 ? i19 : Ads_i8;
                                                                                                                                i39 = 2;
                                                                                                                                boolean z28 = i19 != 0 ? z19 : z20;
                                                                                                                                str14 = str10;
                                                                                                                                i37 = i84;
                                                                                                                                ObpsH obpsH7 = obpsH3;
                                                                                                                                str11 = str6;
                                                                                                                                i40 = max2;
                                                                                                                                rq51cP2 = rq51cP;
                                                                                                                                int i106 = kYyJL6z;
                                                                                                                                eyVXRY3 = eyVXRY5;
                                                                                                                                z18 = z23;
                                                                                                                                fArr8 = fArr7;
                                                                                                                                fArr9 = fArr6;
                                                                                                                                int i107 = i12;
                                                                                                                                ArrayList arrayList9 = arrayList;
                                                                                                                                i25 = i36;
                                                                                                                                i13 = i104;
                                                                                                                                str12 = str30;
                                                                                                                                str13 = str9;
                                                                                                                                int i108 = i35;
                                                                                                                                float[] fArr19 = ADIKda3;
                                                                                                                                xke4AdRM3 = xke4AdRM2;
                                                                                                                                list15 = list30;
                                                                                                                                lntan2 = this;
                                                                                                                                LyrUgTu(lntan2, mqetx, obpsH7, whjgU10, i98, i11, i107, max, i40, fArr16, i103, i108, i25, i4, i5, fArr2, z18, fArr9, fArr8, f24, list31, K9OlLG3, i6, Ads_z, f, arrayList9, ADIKda, rzxh6a52, fArr18, null, null, fArr17, fArr19, fArr4, i105, fArr5, z28, 805306368, 0);
                                                                                                                                obpsH2 = obpsH7;
                                                                                                                                i43 = i108;
                                                                                                                                Iae6nVod2 = list31;
                                                                                                                                arrayList = arrayList9;
                                                                                                                                lntan2.whjgU.AAWjF6fH(3042);
                                                                                                                                if (rq51cP2.ADIKda) {
                                                                                                                                    lntan2.whjgU.AAWjF6fH(3024);
                                                                                                                                }
                                                                                                                                hycqyvgd = hycqyvgd2;
                                                                                                                                i95 = (z22 && hycqyvgd == null) ? i99 == lntan2.efpUr() ? lntan2.ezDzCv6.JDp16 : lntan2.efpUr() : i99;
                                                                                                                                i11 = max;
                                                                                                                                i42 = i106;
                                                                                                                                i12 = i40;
                                                                                                                                int i1002 = i42;
                                                                                                                                i85 = i43;
                                                                                                                                i94 = i1002;
                                                                                                                                i30 = i2;
                                                                                                                                obpsH6 = obpsH2;
                                                                                                                                fArr6 = fArr9;
                                                                                                                                fArr7 = fArr8;
                                                                                                                                xke4AdRM2 = xke4AdRM3;
                                                                                                                                z6 = z17;
                                                                                                                                z25 = z16;
                                                                                                                                z26 = z15;
                                                                                                                                list7 = list15;
                                                                                                                                str9 = str13;
                                                                                                                                i27 = i38;
                                                                                                                                i31 = i39;
                                                                                                                                str10 = str14;
                                                                                                                                i84 = i37;
                                                                                                                                str6 = str11;
                                                                                                                                i96 = i97;
                                                                                                                                str30 = str12;
                                                                                                                                eyVXRY5 = eyVXRY3;
                                                                                                                                i29 = i;
                                                                                                                                z23 = z18;
                                                                                                                                whjgU = arrayList;
                                                                                                                            }
                                                                                                                            i44 = 0;
                                                                                                                            GLRender_iAknp.wZgCypW(lntan2.whjgU, kYyJL6z);
                                                                                                                            lntan2.whjgU.qLct9R1Ik(0, 0, max, max2);
                                                                                                                            lntan2.whjgU.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                                                                                            lntan2.whjgU.l844Z(16384);
                                                                                                                            lntan2.whjgU.pCMOplmOO(3042);
                                                                                                                            int i1032 = i44;
                                                                                                                            if (rq51cP.ADIKda) {
                                                                                                                            }
                                                                                                                            if (hycqyvgd2 != null) {
                                                                                                                            }
                                                                                                                            float[] fArr162 = (float[]) eyVXRY5.ADIKda;
                                                                                                                            i38 = i27;
                                                                                                                            float f242 = 1.0f - f19;
                                                                                                                            if (hycqyvgd2 != null) {
                                                                                                                            }
                                                                                                                            int i1042 = i13;
                                                                                                                            if (i84 == i1042) {
                                                                                                                            }
                                                                                                                            float[] fArr182 = fArr10;
                                                                                                                            List list302 = list7;
                                                                                                                            if (z17) {
                                                                                                                            }
                                                                                                                            List list312 = Iae6nVod2;
                                                                                                                            if (i19 != 0) {
                                                                                                                            }
                                                                                                                            i39 = 2;
                                                                                                                            if (i19 != 0) {
                                                                                                                            }
                                                                                                                            str14 = str10;
                                                                                                                            i37 = i84;
                                                                                                                            ObpsH obpsH72 = obpsH3;
                                                                                                                            str11 = str6;
                                                                                                                            i40 = max2;
                                                                                                                            rq51cP2 = rq51cP;
                                                                                                                            int i1062 = kYyJL6z;
                                                                                                                            eyVXRY3 = eyVXRY5;
                                                                                                                            z18 = z23;
                                                                                                                            fArr8 = fArr7;
                                                                                                                            fArr9 = fArr6;
                                                                                                                            int i1072 = i12;
                                                                                                                            ArrayList arrayList92 = arrayList;
                                                                                                                            i25 = i36;
                                                                                                                            i13 = i1042;
                                                                                                                            str12 = str30;
                                                                                                                            str13 = str9;
                                                                                                                            int i1082 = i35;
                                                                                                                            float[] fArr192 = ADIKda3;
                                                                                                                            xke4AdRM3 = xke4AdRM2;
                                                                                                                            list15 = list302;
                                                                                                                            lntan2 = this;
                                                                                                                            LyrUgTu(lntan2, mqetx, obpsH72, whjgU10, i98, i11, i1072, max, i40, fArr162, i1032, i1082, i25, i4, i5, fArr2, z18, fArr9, fArr8, f242, list312, K9OlLG3, i6, Ads_z, f, arrayList92, ADIKda, rzxh6a52, fArr182, null, null, fArr17, fArr192, fArr4, i105, fArr5, z28, 805306368, 0);
                                                                                                                            obpsH2 = obpsH72;
                                                                                                                            i43 = i1082;
                                                                                                                            Iae6nVod2 = list312;
                                                                                                                            arrayList = arrayList92;
                                                                                                                            lntan2.whjgU.AAWjF6fH(3042);
                                                                                                                            if (rq51cP2.ADIKda) {
                                                                                                                            }
                                                                                                                            hycqyvgd = hycqyvgd2;
                                                                                                                            if (z22) {
                                                                                                                            }
                                                                                                                            i11 = max;
                                                                                                                            i42 = i1062;
                                                                                                                            i12 = i40;
                                                                                                                            int i10022 = i42;
                                                                                                                            i85 = i43;
                                                                                                                            i94 = i10022;
                                                                                                                            i30 = i2;
                                                                                                                            obpsH6 = obpsH2;
                                                                                                                            fArr6 = fArr9;
                                                                                                                            fArr7 = fArr8;
                                                                                                                            xke4AdRM2 = xke4AdRM3;
                                                                                                                            z6 = z17;
                                                                                                                            z25 = z16;
                                                                                                                            z26 = z15;
                                                                                                                            list7 = list15;
                                                                                                                            str9 = str13;
                                                                                                                            i27 = i38;
                                                                                                                            i31 = i39;
                                                                                                                            str10 = str14;
                                                                                                                            i84 = i37;
                                                                                                                            str6 = str11;
                                                                                                                            i96 = i97;
                                                                                                                            str30 = str12;
                                                                                                                            eyVXRY5 = eyVXRY3;
                                                                                                                            i29 = i;
                                                                                                                            z23 = z18;
                                                                                                                            whjgU = arrayList;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    obpsH3 = obpsH6;
                                                                                                                    i44 = 0;
                                                                                                                    GLRender_iAknp.wZgCypW(lntan2.whjgU, kYyJL6z);
                                                                                                                    lntan2.whjgU.qLct9R1Ik(0, 0, max, max2);
                                                                                                                    lntan2.whjgU.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                                                                                    lntan2.whjgU.l844Z(16384);
                                                                                                                    lntan2.whjgU.pCMOplmOO(3042);
                                                                                                                    int i10322 = i44;
                                                                                                                    if (rq51cP.ADIKda) {
                                                                                                                    }
                                                                                                                    if (hycqyvgd2 != null) {
                                                                                                                    }
                                                                                                                    float[] fArr1622 = (float[]) eyVXRY5.ADIKda;
                                                                                                                    i38 = i27;
                                                                                                                    float f2422 = 1.0f - f19;
                                                                                                                    if (hycqyvgd2 != null) {
                                                                                                                    }
                                                                                                                    int i10422 = i13;
                                                                                                                    if (i84 == i10422) {
                                                                                                                    }
                                                                                                                    float[] fArr1822 = fArr10;
                                                                                                                    List list3022 = list7;
                                                                                                                    if (z17) {
                                                                                                                    }
                                                                                                                    List list3122 = Iae6nVod2;
                                                                                                                    if (i19 != 0) {
                                                                                                                    }
                                                                                                                    i39 = 2;
                                                                                                                    if (i19 != 0) {
                                                                                                                    }
                                                                                                                    str14 = str10;
                                                                                                                    i37 = i84;
                                                                                                                    ObpsH obpsH722 = obpsH3;
                                                                                                                    str11 = str6;
                                                                                                                    i40 = max2;
                                                                                                                    rq51cP2 = rq51cP;
                                                                                                                    int i10622 = kYyJL6z;
                                                                                                                    eyVXRY3 = eyVXRY5;
                                                                                                                    z18 = z23;
                                                                                                                    fArr8 = fArr7;
                                                                                                                    fArr9 = fArr6;
                                                                                                                    int i10722 = i12;
                                                                                                                    ArrayList arrayList922 = arrayList;
                                                                                                                    i25 = i36;
                                                                                                                    i13 = i10422;
                                                                                                                    str12 = str30;
                                                                                                                    str13 = str9;
                                                                                                                    int i10822 = i35;
                                                                                                                    float[] fArr1922 = ADIKda3;
                                                                                                                    xke4AdRM3 = xke4AdRM2;
                                                                                                                    list15 = list3022;
                                                                                                                    lntan2 = this;
                                                                                                                    LyrUgTu(lntan2, mqetx, obpsH722, whjgU10, i98, i11, i10722, max, i40, fArr1622, i10322, i10822, i25, i4, i5, fArr2, z18, fArr9, fArr8, f2422, list3122, K9OlLG3, i6, Ads_z, f, arrayList922, ADIKda, rzxh6a52, fArr1822, null, null, fArr17, fArr1922, fArr4, i105, fArr5, z28, 805306368, 0);
                                                                                                                    obpsH2 = obpsH722;
                                                                                                                    i43 = i10822;
                                                                                                                    Iae6nVod2 = list3122;
                                                                                                                    arrayList = arrayList922;
                                                                                                                    lntan2.whjgU.AAWjF6fH(3042);
                                                                                                                    if (rq51cP2.ADIKda) {
                                                                                                                    }
                                                                                                                    hycqyvgd = hycqyvgd2;
                                                                                                                    if (z22) {
                                                                                                                    }
                                                                                                                    i11 = max;
                                                                                                                    i42 = i10622;
                                                                                                                    i12 = i40;
                                                                                                                    int i100222 = i42;
                                                                                                                    i85 = i43;
                                                                                                                    i94 = i100222;
                                                                                                                    i30 = i2;
                                                                                                                    obpsH6 = obpsH2;
                                                                                                                    fArr6 = fArr9;
                                                                                                                    fArr7 = fArr8;
                                                                                                                    xke4AdRM2 = xke4AdRM3;
                                                                                                                    z6 = z17;
                                                                                                                    z25 = z16;
                                                                                                                    z26 = z15;
                                                                                                                    list7 = list15;
                                                                                                                    str9 = str13;
                                                                                                                    i27 = i38;
                                                                                                                    i31 = i39;
                                                                                                                    str10 = str14;
                                                                                                                    i84 = i37;
                                                                                                                    str6 = str11;
                                                                                                                    i96 = i97;
                                                                                                                    str30 = str12;
                                                                                                                    eyVXRY5 = eyVXRY3;
                                                                                                                    i29 = i;
                                                                                                                    z23 = z18;
                                                                                                                    whjgU = arrayList;
                                                                                                                } else {
                                                                                                                    str11 = str6;
                                                                                                                    i37 = i84;
                                                                                                                    obpsH2 = obpsH6;
                                                                                                                    eyVXRY3 = eyVXRY5;
                                                                                                                    str12 = str30;
                                                                                                                    z18 = z23;
                                                                                                                    i38 = i27;
                                                                                                                    i39 = i31;
                                                                                                                    str13 = str9;
                                                                                                                    fArr8 = fArr7;
                                                                                                                    fArr9 = fArr6;
                                                                                                                    i40 = i12;
                                                                                                                    i41 = i11;
                                                                                                                    i42 = i98;
                                                                                                                    i95 = i99;
                                                                                                                    i43 = i35;
                                                                                                                    i25 = i36;
                                                                                                                }
                                                                                                            }
                                                                                                            str14 = str10;
                                                                                                            list15 = list7;
                                                                                                            xke4AdRM3 = xke4AdRM2;
                                                                                                            i11 = i41;
                                                                                                            i12 = i40;
                                                                                                            int i1002222 = i42;
                                                                                                            i85 = i43;
                                                                                                            i94 = i1002222;
                                                                                                            i30 = i2;
                                                                                                            obpsH6 = obpsH2;
                                                                                                            fArr6 = fArr9;
                                                                                                            fArr7 = fArr8;
                                                                                                            xke4AdRM2 = xke4AdRM3;
                                                                                                            z6 = z17;
                                                                                                            z25 = z16;
                                                                                                            z26 = z15;
                                                                                                            list7 = list15;
                                                                                                            str9 = str13;
                                                                                                            i27 = i38;
                                                                                                            i31 = i39;
                                                                                                            str10 = str14;
                                                                                                            i84 = i37;
                                                                                                            str6 = str11;
                                                                                                            i96 = i97;
                                                                                                            str30 = str12;
                                                                                                            eyVXRY5 = eyVXRY3;
                                                                                                            i29 = i;
                                                                                                            z23 = z18;
                                                                                                            whjgU = arrayList;
                                                                                                        }
                                                                                                        i32 = i94;
                                                                                                        Xke4AdRM xke4AdRM15 = xke4AdRM2;
                                                                                                        eyVXRY2 = eyVXRY5;
                                                                                                        str5 = str30;
                                                                                                        i15 = i27;
                                                                                                        str3 = str9;
                                                                                                        int i109 = i12;
                                                                                                        int i110 = i11;
                                                                                                        str4 = str10;
                                                                                                        f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                        if (hycqyvgd == null && i32 == hycqyvgd.whjgU) {
                                                                                                            eyVXRY = eyVXRY2;
                                                                                                            hYcqyvGd hycqyvgd3 = hycqyvgd;
                                                                                                            lntan2.vm8bbaTX(hycqyvgd3, xke4AdRM15, (float[]) eyVXRY.ADIKda, i, i2, i95, i6, Ads_z, f);
                                                                                                            int efpUr3 = i95 == lntan2.efpUr() ? lntan2.ezDzCv6.JDp16 : lntan2.efpUr();
                                                                                                            size6 = ((ArrayList) hycqyvgd3.l844Z).size() + ((ArrayList) hycqyvgd3.ul9uLJUM).size() + hycqyvgd3.f6rOkeW;
                                                                                                            i33 = i;
                                                                                                            i109 = i2;
                                                                                                            i34 = i95;
                                                                                                            i95 = efpUr3;
                                                                                                        } else {
                                                                                                            eyVXRY = eyVXRY2;
                                                                                                            i33 = i110;
                                                                                                            i34 = i32;
                                                                                                        }
                                                                                                        i67 = i34;
                                                                                                        i71 = i95;
                                                                                                        i72 = i33;
                                                                                                        i73 = i109;
                                                                                                        i74 = size6;
                                                                                                    }
                                                                                                    fArr6 = null;
                                                                                                    if (z6) {
                                                                                                        str9 = str8;
                                                                                                        i25 = 0;
                                                                                                        if (z6) {
                                                                                                        }
                                                                                                        list6 = r2;
                                                                                                        if (!list6.isEmpty()) {
                                                                                                        }
                                                                                                        z13 = false;
                                                                                                        if (z13) {
                                                                                                        }
                                                                                                        if (z13) {
                                                                                                        }
                                                                                                        list10 = list8;
                                                                                                        fArr7 = null;
                                                                                                        if (fArr7 == null) {
                                                                                                        }
                                                                                                        if (z14) {
                                                                                                        }
                                                                                                        if (fArr6 == null) {
                                                                                                        }
                                                                                                        list7.getClass();
                                                                                                        float f162 = 1.0f;
                                                                                                        while (r5.hasNext()) {
                                                                                                        }
                                                                                                        f4 = f162;
                                                                                                        List list272 = list9;
                                                                                                        if (z14) {
                                                                                                        }
                                                                                                        float f192 = f4 * f5;
                                                                                                        if (fArr6 == null) {
                                                                                                        }
                                                                                                        if (efpUr2) {
                                                                                                        }
                                                                                                        if (rzxh6a5 == null) {
                                                                                                        }
                                                                                                        if (z6) {
                                                                                                        }
                                                                                                        if (hycqyvgd != null) {
                                                                                                        }
                                                                                                        if (hycqyvgd != null) {
                                                                                                            if (fArr7 == null) {
                                                                                                            }
                                                                                                            float[] whjgU92 = ((PhzDg1d4w) hycqyvgd.pCMOplmOO).whjgU();
                                                                                                            float[] fArr142 = new float[9];
                                                                                                            i45 = 0;
                                                                                                            while (i45 < 3) {
                                                                                                            }
                                                                                                            fArr7 = fArr142;
                                                                                                        }
                                                                                                        int i942 = i85;
                                                                                                        int i952 = i28;
                                                                                                        int i962 = 0;
                                                                                                        while (r61.hasNext()) {
                                                                                                        }
                                                                                                        i32 = i942;
                                                                                                        Xke4AdRM xke4AdRM152 = xke4AdRM2;
                                                                                                        eyVXRY2 = eyVXRY5;
                                                                                                        str5 = str30;
                                                                                                        i15 = i27;
                                                                                                        str3 = str9;
                                                                                                        int i1092 = i12;
                                                                                                        int i1102 = i11;
                                                                                                        str4 = str10;
                                                                                                        f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                        if (hycqyvgd == null) {
                                                                                                        }
                                                                                                        eyVXRY = eyVXRY2;
                                                                                                        i33 = i1102;
                                                                                                        i34 = i32;
                                                                                                        i67 = i34;
                                                                                                        i71 = i952;
                                                                                                        i72 = i33;
                                                                                                        i73 = i1092;
                                                                                                        i74 = size6;
                                                                                                    }
                                                                                                    str9 = str8;
                                                                                                    i25 = i24;
                                                                                                    if (z6) {
                                                                                                    }
                                                                                                    list6 = r2;
                                                                                                    if (!list6.isEmpty()) {
                                                                                                    }
                                                                                                    z13 = false;
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    list10 = list8;
                                                                                                    fArr7 = null;
                                                                                                    if (fArr7 == null) {
                                                                                                    }
                                                                                                    if (z14) {
                                                                                                    }
                                                                                                    if (fArr6 == null) {
                                                                                                    }
                                                                                                    list7.getClass();
                                                                                                    float f1622 = 1.0f;
                                                                                                    while (r5.hasNext()) {
                                                                                                    }
                                                                                                    f4 = f1622;
                                                                                                    List list2722 = list9;
                                                                                                    if (z14) {
                                                                                                    }
                                                                                                    float f1922 = f4 * f5;
                                                                                                    if (fArr6 == null) {
                                                                                                    }
                                                                                                    if (efpUr2) {
                                                                                                    }
                                                                                                    if (rzxh6a5 == null) {
                                                                                                    }
                                                                                                    if (z6) {
                                                                                                    }
                                                                                                    if (hycqyvgd != null) {
                                                                                                    }
                                                                                                    if (hycqyvgd != null) {
                                                                                                    }
                                                                                                    int i9422 = i85;
                                                                                                    int i9522 = i28;
                                                                                                    int i9622 = 0;
                                                                                                    while (r61.hasNext()) {
                                                                                                    }
                                                                                                    i32 = i9422;
                                                                                                    Xke4AdRM xke4AdRM1522 = xke4AdRM2;
                                                                                                    eyVXRY2 = eyVXRY5;
                                                                                                    str5 = str30;
                                                                                                    i15 = i27;
                                                                                                    str3 = str9;
                                                                                                    int i10922 = i12;
                                                                                                    int i11022 = i11;
                                                                                                    str4 = str10;
                                                                                                    f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                                    if (hycqyvgd == null) {
                                                                                                    }
                                                                                                    eyVXRY = eyVXRY2;
                                                                                                    i33 = i11022;
                                                                                                    i34 = i32;
                                                                                                    i67 = i34;
                                                                                                    i71 = i9522;
                                                                                                    i72 = i33;
                                                                                                    i73 = i10922;
                                                                                                    i74 = size6;
                                                                                                }
                                                                                            }
                                                                                            z10 = false;
                                                                                            if (whjgU != null) {
                                                                                            }
                                                                                            fArr6 = null;
                                                                                            if (z6) {
                                                                                            }
                                                                                            str9 = str8;
                                                                                            i25 = i24;
                                                                                            if (z6) {
                                                                                            }
                                                                                            list6 = r2;
                                                                                            if (!list6.isEmpty()) {
                                                                                            }
                                                                                            z13 = false;
                                                                                            if (z13) {
                                                                                            }
                                                                                            if (z13) {
                                                                                            }
                                                                                            list10 = list8;
                                                                                            fArr7 = null;
                                                                                            if (fArr7 == null) {
                                                                                            }
                                                                                            if (z14) {
                                                                                            }
                                                                                            if (fArr6 == null) {
                                                                                            }
                                                                                            list7.getClass();
                                                                                            float f16222 = 1.0f;
                                                                                            while (r5.hasNext()) {
                                                                                            }
                                                                                            f4 = f16222;
                                                                                            List list27222 = list9;
                                                                                            if (z14) {
                                                                                            }
                                                                                            float f19222 = f4 * f5;
                                                                                            if (fArr6 == null) {
                                                                                            }
                                                                                            if (efpUr2) {
                                                                                            }
                                                                                            if (rzxh6a5 == null) {
                                                                                            }
                                                                                            if (z6) {
                                                                                            }
                                                                                            if (hycqyvgd != null) {
                                                                                            }
                                                                                            if (hycqyvgd != null) {
                                                                                            }
                                                                                            int i94222 = i85;
                                                                                            int i95222 = i28;
                                                                                            int i96222 = 0;
                                                                                            while (r61.hasNext()) {
                                                                                            }
                                                                                            i32 = i94222;
                                                                                            Xke4AdRM xke4AdRM15222 = xke4AdRM2;
                                                                                            eyVXRY2 = eyVXRY5;
                                                                                            str5 = str30;
                                                                                            i15 = i27;
                                                                                            str3 = str9;
                                                                                            int i109222 = i12;
                                                                                            int i110222 = i11;
                                                                                            str4 = str10;
                                                                                            f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                            if (hycqyvgd == null) {
                                                                                            }
                                                                                            eyVXRY = eyVXRY2;
                                                                                            i33 = i110222;
                                                                                            i34 = i32;
                                                                                            i67 = i34;
                                                                                            i71 = i95222;
                                                                                            i72 = i33;
                                                                                            i73 = i109222;
                                                                                            i74 = size6;
                                                                                        }
                                                                                        i23 = 0;
                                                                                        if (i23 != 0) {
                                                                                        }
                                                                                        z10 = false;
                                                                                        if (whjgU != null) {
                                                                                        }
                                                                                        fArr6 = null;
                                                                                        if (z6) {
                                                                                        }
                                                                                        str9 = str8;
                                                                                        i25 = i24;
                                                                                        if (z6) {
                                                                                        }
                                                                                        list6 = r2;
                                                                                        if (!list6.isEmpty()) {
                                                                                        }
                                                                                        z13 = false;
                                                                                        if (z13) {
                                                                                        }
                                                                                        if (z13) {
                                                                                        }
                                                                                        list10 = list8;
                                                                                        fArr7 = null;
                                                                                        if (fArr7 == null) {
                                                                                        }
                                                                                        if (z14) {
                                                                                        }
                                                                                        if (fArr6 == null) {
                                                                                        }
                                                                                        list7.getClass();
                                                                                        float f162222 = 1.0f;
                                                                                        while (r5.hasNext()) {
                                                                                        }
                                                                                        f4 = f162222;
                                                                                        List list272222 = list9;
                                                                                        if (z14) {
                                                                                        }
                                                                                        float f192222 = f4 * f5;
                                                                                        if (fArr6 == null) {
                                                                                        }
                                                                                        if (efpUr2) {
                                                                                        }
                                                                                        if (rzxh6a5 == null) {
                                                                                        }
                                                                                        if (z6) {
                                                                                        }
                                                                                        if (hycqyvgd != null) {
                                                                                        }
                                                                                        if (hycqyvgd != null) {
                                                                                        }
                                                                                        int i942222 = i85;
                                                                                        int i952222 = i28;
                                                                                        int i962222 = 0;
                                                                                        while (r61.hasNext()) {
                                                                                        }
                                                                                        i32 = i942222;
                                                                                        Xke4AdRM xke4AdRM152222 = xke4AdRM2;
                                                                                        eyVXRY2 = eyVXRY5;
                                                                                        str5 = str30;
                                                                                        i15 = i27;
                                                                                        str3 = str9;
                                                                                        int i1092222 = i12;
                                                                                        int i1102222 = i11;
                                                                                        str4 = str10;
                                                                                        f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                        if (hycqyvgd == null) {
                                                                                        }
                                                                                        eyVXRY = eyVXRY2;
                                                                                        i33 = i1102222;
                                                                                        i34 = i32;
                                                                                        i67 = i34;
                                                                                        i71 = i952222;
                                                                                        i72 = i33;
                                                                                        i73 = i1092222;
                                                                                        i74 = size6;
                                                                                    } else {
                                                                                        z6 = efpUr;
                                                                                        z7 = z5;
                                                                                    }
                                                                                    whjgU = null;
                                                                                    if (subList != null) {
                                                                                    }
                                                                                    while (r1.hasNext()) {
                                                                                    }
                                                                                    z8 = false;
                                                                                    if (subList != null) {
                                                                                    }
                                                                                    while (r2.hasNext()) {
                                                                                    }
                                                                                    z9 = false;
                                                                                    if (!Ads_z4) {
                                                                                        if (z2) {
                                                                                        }
                                                                                        i23 = i3;
                                                                                        if (i23 != 0) {
                                                                                        }
                                                                                        z10 = false;
                                                                                        if (whjgU != null) {
                                                                                        }
                                                                                        fArr6 = null;
                                                                                        if (z6) {
                                                                                        }
                                                                                        str9 = str8;
                                                                                        i25 = i24;
                                                                                        if (z6) {
                                                                                        }
                                                                                        list6 = r2;
                                                                                        if (!list6.isEmpty()) {
                                                                                        }
                                                                                        z13 = false;
                                                                                        if (z13) {
                                                                                        }
                                                                                        if (z13) {
                                                                                        }
                                                                                        list10 = list8;
                                                                                        fArr7 = null;
                                                                                        if (fArr7 == null) {
                                                                                        }
                                                                                        if (z14) {
                                                                                        }
                                                                                        if (fArr6 == null) {
                                                                                        }
                                                                                        list7.getClass();
                                                                                        float f1622222 = 1.0f;
                                                                                        while (r5.hasNext()) {
                                                                                        }
                                                                                        f4 = f1622222;
                                                                                        List list2722222 = list9;
                                                                                        if (z14) {
                                                                                        }
                                                                                        float f1922222 = f4 * f5;
                                                                                        if (fArr6 == null) {
                                                                                        }
                                                                                        if (efpUr2) {
                                                                                        }
                                                                                        if (rzxh6a5 == null) {
                                                                                        }
                                                                                        if (z6) {
                                                                                        }
                                                                                        if (hycqyvgd != null) {
                                                                                        }
                                                                                        if (hycqyvgd != null) {
                                                                                        }
                                                                                        int i9422222 = i85;
                                                                                        int i9522222 = i28;
                                                                                        int i9622222 = 0;
                                                                                        while (r61.hasNext()) {
                                                                                        }
                                                                                        i32 = i9422222;
                                                                                        Xke4AdRM xke4AdRM1522222 = xke4AdRM2;
                                                                                        eyVXRY2 = eyVXRY5;
                                                                                        str5 = str30;
                                                                                        i15 = i27;
                                                                                        str3 = str9;
                                                                                        int i10922222 = i12;
                                                                                        int i11022222 = i11;
                                                                                        str4 = str10;
                                                                                        f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                        if (hycqyvgd == null) {
                                                                                        }
                                                                                        eyVXRY = eyVXRY2;
                                                                                        i33 = i11022222;
                                                                                        i34 = i32;
                                                                                        i67 = i34;
                                                                                        i71 = i9522222;
                                                                                        i72 = i33;
                                                                                        i73 = i10922222;
                                                                                        i74 = size6;
                                                                                    }
                                                                                    i23 = 0;
                                                                                    if (i23 != 0) {
                                                                                    }
                                                                                    z10 = false;
                                                                                    if (whjgU != null) {
                                                                                    }
                                                                                    fArr6 = null;
                                                                                    if (z6) {
                                                                                    }
                                                                                    str9 = str8;
                                                                                    i25 = i24;
                                                                                    if (z6) {
                                                                                    }
                                                                                    list6 = r2;
                                                                                    if (!list6.isEmpty()) {
                                                                                    }
                                                                                    z13 = false;
                                                                                    if (z13) {
                                                                                    }
                                                                                    if (z13) {
                                                                                    }
                                                                                    list10 = list8;
                                                                                    fArr7 = null;
                                                                                    if (fArr7 == null) {
                                                                                    }
                                                                                    if (z14) {
                                                                                    }
                                                                                    if (fArr6 == null) {
                                                                                    }
                                                                                    list7.getClass();
                                                                                    float f16222222 = 1.0f;
                                                                                    while (r5.hasNext()) {
                                                                                    }
                                                                                    f4 = f16222222;
                                                                                    List list27222222 = list9;
                                                                                    if (z14) {
                                                                                    }
                                                                                    float f19222222 = f4 * f5;
                                                                                    if (fArr6 == null) {
                                                                                    }
                                                                                    if (efpUr2) {
                                                                                    }
                                                                                    if (rzxh6a5 == null) {
                                                                                    }
                                                                                    if (z6) {
                                                                                    }
                                                                                    if (hycqyvgd != null) {
                                                                                    }
                                                                                    if (hycqyvgd != null) {
                                                                                    }
                                                                                    int i94222222 = i85;
                                                                                    int i95222222 = i28;
                                                                                    int i96222222 = 0;
                                                                                    while (r61.hasNext()) {
                                                                                    }
                                                                                    i32 = i94222222;
                                                                                    Xke4AdRM xke4AdRM15222222 = xke4AdRM2;
                                                                                    eyVXRY2 = eyVXRY5;
                                                                                    str5 = str30;
                                                                                    i15 = i27;
                                                                                    str3 = str9;
                                                                                    int i109222222 = i12;
                                                                                    int i110222222 = i11;
                                                                                    str4 = str10;
                                                                                    f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                                    if (hycqyvgd == null) {
                                                                                    }
                                                                                    eyVXRY = eyVXRY2;
                                                                                    i33 = i110222222;
                                                                                    i34 = i32;
                                                                                    i67 = i34;
                                                                                    i71 = i95222222;
                                                                                    i72 = i33;
                                                                                    i73 = i109222222;
                                                                                    i74 = size6;
                                                                                }
                                                                            } else if (fvZMtrYmJ != null) {
                                                                                int i111 = i71;
                                                                                if (VqSO4Lt(obpsH5, xke4AdRM, fvZMtrYmJ, i22, i111, i, i2, (float[]) eyVXRY4.ADIKda)) {
                                                                                    i50 = i111;
                                                                                    i111 = i111 == efpUr() ? this.ezDzCv6.JDp16 : efpUr();
                                                                                    i11 = i;
                                                                                    DataModel_i51 = i2;
                                                                                } else {
                                                                                    i50 = i22;
                                                                                    DataModel_i51 = i12;
                                                                                }
                                                                                lntan2 = this;
                                                                                list3 = list2;
                                                                                i74 = i16;
                                                                                eyVXRY = eyVXRY4;
                                                                                str3 = str19;
                                                                                i67 = i50;
                                                                                i15 = i76;
                                                                                str4 = str26;
                                                                                str5 = str2;
                                                                                f2 = f3;
                                                                                i72 = i11;
                                                                                i13 = i18;
                                                                                i71 = i111;
                                                                                i73 = DataModel_i51;
                                                                            } else {
                                                                                lntan2 = this;
                                                                                list3 = list2;
                                                                                eyVXRY = eyVXRY4;
                                                                                str3 = str19;
                                                                                i15 = i76;
                                                                                str4 = str26;
                                                                                str5 = str2;
                                                                                f2 = f3;
                                                                                i13 = i18;
                                                                                i14 = i71;
                                                                                i67 = i22;
                                                                                i74 = i16;
                                                                            }
                                                                            i73 = i12;
                                                                            i72 = i11;
                                                                            i71 = i14;
                                                                        }
                                                                        str17 = str;
                                                                        eyVXRY4 = eyVXRY;
                                                                        UI_i9 = i13;
                                                                        str19 = str3;
                                                                        list2 = list3;
                                                                        i75 = i15;
                                                                        str18 = str4;
                                                                        str2 = str5;
                                                                        Ads_f9 = f2;
                                                                    }
                                                                    UI_i52 = i10;
                                                                    z3 = false;
                                                                    i22 = UI_i52;
                                                                    rnqul1dz = obpsH.qLct9R1Ik;
                                                                    if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
                                                                    }
                                                                    str17 = str;
                                                                    eyVXRY4 = eyVXRY;
                                                                    UI_i9 = i13;
                                                                    str19 = str3;
                                                                    list2 = list3;
                                                                    i75 = i15;
                                                                    str18 = str4;
                                                                    str2 = str5;
                                                                    Ads_f9 = f2;
                                                                } else {
                                                                    i20 = i2;
                                                                    xke4AdRM = xke4AdRM6;
                                                                    DataModel_i21 = i17;
                                                                }
                                                            }
                                                        } else {
                                                            c = 2;
                                                        }
                                                        f8 = 1.0f;
                                                        float f132 = pCMOplmOO.f6rOkeW * f8;
                                                        Float f142 = (Float) map2.get("amount");
                                                        float floatValue22 = f132 * (f142 == null ? f142.floatValue() : 1.0f);
                                                        Float f152 = (Float) map2.get("timeAmount");
                                                        float floatValue32 = (int) (floatValue22 * (f152 == null ? f152.floatValue() : 50.0f) * (i80 >= 1 ? 1 : i80) * 0.01f);
                                                        if (i80 < 1) {
                                                        }
                                                        long j3 = kcu0z.f6rOkeW + ((long) ((floatValue32 / i80) * 1000.0f));
                                                        long j22 = kcu0z.whjgU;
                                                        BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j3, j22, Math.max(j22, kcu0z.ezDzCv6 - 1));
                                                        if (BeCsUfuE == kcu0z.f6rOkeW) {
                                                        }
                                                    } else {
                                                        i20 = i2;
                                                        xke4AdRM = xke4AdRM6;
                                                        DataModel_i21 = i17;
                                                    }
                                                    lntan = lntan2;
                                                    UI_i52 = i10;
                                                    z3 = false;
                                                    i22 = UI_i52;
                                                    rnqul1dz = obpsH.qLct9R1Ik;
                                                    if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
                                                    }
                                                    str17 = str;
                                                    eyVXRY4 = eyVXRY;
                                                    UI_i9 = i13;
                                                    str19 = str3;
                                                    list2 = list3;
                                                    i75 = i15;
                                                    str18 = str4;
                                                    str2 = str5;
                                                    Ads_f9 = f2;
                                                }
                                            }
                                            i20 = i2;
                                            xke4AdRM = xke4AdRM6;
                                            DataModel_i21 = i17;
                                            lntan = lntan2;
                                            i22 = i10;
                                            z3 = false;
                                            rnqul1dz = obpsH.qLct9R1Ik;
                                            if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
                                            }
                                            str17 = str;
                                            eyVXRY4 = eyVXRY;
                                            UI_i9 = i13;
                                            str19 = str3;
                                            list2 = list3;
                                            i75 = i15;
                                            str18 = str4;
                                            str2 = str5;
                                            Ads_f9 = f2;
                                        } else {
                                            list3 = list2;
                                            eyVXRY = eyVXRY4;
                                            str3 = str19;
                                            i15 = i76;
                                            str4 = str26;
                                            str5 = str2;
                                            f2 = 0.0f;
                                            i13 = i18;
                                            i14 = i71;
                                        }
                                    }
                                }
                                edyq1a = eDyQ1A.AAWjF6fH;
                                float[] fArr122 = (float[]) eyVXRY4.ADIKda;
                                if (str17 == null) {
                                }
                                str6 = "#";
                                i18 = UI_i9;
                                i16 = i77;
                                f3 = TimelineKeyframeEngine.ezDzCv6;
                                lntan2 = this;
                                f6rOkeW2 = lntan2.f6rOkeW(i78, fArr11, i54, i53, str15, edyq1a2);
                                i10 = i78;
                                i11 = i54;
                                i12 = i53;
                                if (f6rOkeW2 == 0) {
                                }
                            }
                        }
                        lntan2 = this;
                        str6 = "#";
                        i17 = i75;
                        i10 = i67;
                        i11 = i72;
                        i12 = i73;
                        obpsH = whjgU3;
                        i18 = UI_i9;
                        i16 = i77;
                        f3 = TimelineKeyframeEngine.ezDzCv6;
                        i19 = 0;
                        if (EffectDef_kpF3wsvz.efpUr(obpsH.f6rOkeW, str19)) {
                        }
                        i20 = i2;
                        xke4AdRM = xke4AdRM6;
                        DataModel_i21 = i17;
                        lntan = lntan2;
                        i22 = i10;
                        z3 = false;
                        rnqul1dz = obpsH.qLct9R1Ik;
                        if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
                        }
                        str17 = str;
                        eyVXRY4 = eyVXRY;
                        UI_i9 = i13;
                        str19 = str3;
                        list2 = list3;
                        i75 = i15;
                        str18 = str4;
                        str2 = str5;
                        Ads_f9 = f2;
                    }
                    i74 = i16;
                    i67 = i10;
                    i73 = i12;
                    i72 = i11;
                    i71 = i14;
                    str17 = str;
                    eyVXRY4 = eyVXRY;
                    UI_i9 = i13;
                    str19 = str3;
                    list2 = list3;
                    i75 = i15;
                    str18 = str4;
                    str2 = str5;
                    Ads_f9 = f2;
                }
            }
            i16 = i74;
            i74 = i16;
            i67 = i10;
            i73 = i12;
            i72 = i11;
            i71 = i14;
            str17 = str;
            eyVXRY4 = eyVXRY;
            UI_i9 = i13;
            str19 = str3;
            list2 = list3;
            i75 = i15;
            str18 = str4;
            str2 = str5;
            Ads_f9 = f2;
        }
        return i67;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0310, code lost:
    
        if (r3 != null) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean VqSO4Lt(ObpsH obpsH, Xke4AdRM xke4AdRM, FvZMtrYmJ fvZMtrYmJ, int i, int i2, int i3, int i4, float[] fArr) {
        k2Ltq k2ltq;
        int i5;
        int i6;
        boolean Ads_z;
        DataModel_yluye yluyeVar;
        float floatValue;
        float floatValue2;
        GLRender_lntaN lntan = this;
        if (i2 != 0) {
            if (EffectDef_kpF3wsvz.efpUr(obpsH.f6rOkeW, BP6Nf4N4.f6rOkeW.f6rOkeW)) {
                GLRender_V420hsL1o v420hsL1o = lntan.YjE2wtb2;
                if (v420hsL1o == null) {
                    v420hsL1o = new GLRender_V420hsL1o(lntan.f6rOkeW, lntan.UgSSdblux);
                    lntan.YjE2wtb2 = v420hsL1o;
                }
                GLRender_V420hsL1o v420hsL1o2 = v420hsL1o;
                GLRender_iAknp.wZgCypW(lntan.whjgU, i2);
                lntan.whjgU.getClass();
                GLES20.glViewport(0, 0, i3, i4);
                lntan.whjgU.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                lntan.whjgU.getClass();
                GLES20.glClear(16384);
                Float f = (Float) xke4AdRM.whjgU.get("showSource");
                if ((f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) >= 0.5f) {
                    lntan.whjgU.getClass();
                    GLES20.glDisable(3042);
                    GLRender_DoSOwRon doSOwRon = lntan.ul9uLJUM.UgSSdblux;
                    if (doSOwRon != null) {
                        ETXmI(lntan, doSOwRon, i, lntan.ezDzCv6.nccOKIk2y, lntan.l844Z.AAWjF6fH, yd76zTXPk.whjgU);
                    }
                    lntan.whjgU.getClass();
                    GLES20.glEnable(3042);
                }
                Float f2 = (Float) xke4AdRM.whjgU.get("addMode");
                float f3 = 1.0f;
                boolean z2 = (f2 != null ? f2.floatValue() : 1.0f) >= 0.5f;
                if (z2) {
                    lntan.whjgU.getClass();
                    GLES20.glBlendFunc(1, 1);
                }
                float f4 = fvZMtrYmJ.l844Z;
                Map map = xke4AdRM.whjgU;
                if (f4 < 0.999f) {
                    Float f5 = (Float) map.get("opacity");
                    if (f5 == null) {
                        uPO8W l844Z = obpsH.l844Z("opacity");
                        f5 = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
                    }
                    f3 = f5.floatValue();
                    map = H6OWkXZ5h.u7AVZt5("opacity", Float.valueOf(f3 * fvZMtrYmJ.l844Z), xke4AdRM.whjgU);
                }
                Map map2 = map;
                float[] v1apS = lntan.ezDzCv6.v1apS(lntan.ezDzCv6.f6rOkeW);
                xuhRWx0Hg xuhrwx0hg = lntan.ezDzCv6;
                ixiNe ixine = xuhrwx0hg.whjgU;
                float f6 = fvZMtrYmJ.f6rOkeW;
                float UI_f7 = fvZMtrYmJ.whjgU;
                float f8 = fvZMtrYmJ.ezDzCv6;
                float Ads_f9 = xuhrwx0hg.f6rOkeW.f6rOkeW;
                float f10 = lntan.ezDzCv6.f6rOkeW.whjgU;
                float f11 = fvZMtrYmJ.ul9uLJUM;
                float f12 = fvZMtrYmJ.UgSSdblux;
                xIoW1C xiow1c = lntan.ezDzCv6.f6rOkeW;
                boolean f6rOkeW = v420hsL1o2.f6rOkeW(v1apS, ixine, f6, UI_f7, f8, Ads_f9, f10, f11, f12 > TimelineKeyframeEngine.ezDzCv6 ? lntan.ezDzCv6.LjzdkTaiR(xiow1c, fvZMtrYmJ.AAWjF6fH) : lntan.ezDzCv6.v1apS(xiow1c), fvZMtrYmJ.HFMOOd6dn, fvZMtrYmJ.pCMOplmOO, fvZMtrYmJ.ADIKda, fvZMtrYmJ.UgSSdblux, obpsH, map2, lntan.HFMOOd6dn, lntan.WfEYtijf(fvZMtrYmJ.QVd7WzeM, (String) xke4AdRM.ul9uLJUM.get("spriteLayer")), lntan.rj2oTU(fvZMtrYmJ.QVd7WzeM, obpsH, xke4AdRM.whjgU, fvZMtrYmJ.ul9uLJUM));
                if (z2) {
                    lntan.whjgU.getClass();
                    GLES20.glBlendFunc(1, 771);
                }
                return f6rOkeW;
            }
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            HZG6iE9 hZG6iE9 = (HZG6iE9) ggpwETP.f6rOkeW.get(obpsH.f6rOkeW);
            if (hZG6iE9 != null) {
                HashMap hashMap = lntan.wDcZsq;
                String str = obpsH.f6rOkeW;
                Object obj = hashMap.get(str);
                if (obj == null) {
                    XsWV7 xsWV7 = (XsWV7) hZG6iE9.invoke(lntan.f6rOkeW, lntan.UgSSdblux);
                    hashMap.put(str, xsWV7);
                    obj = xsWV7;
                }
                XsWV7 xsWV72 = (XsWV7) obj;
                if (obpsH.VqSO4Lt != null && xke4AdRM.ezDzCv6 == null) {
                    lntan.pCMOplmOO.jFnKp(null, lwH0w.ETXmI("audio series ", obpsH.f6rOkeW));
                    lntan.ezDzCv6.kYyJL6z = true;
                }
                GLRender_iAknp.wZgCypW(lntan.whjgU, i2);
                lntan.whjgU.getClass();
                GLES20.glViewport(0, 0, i3, i4);
                lntan.whjgU.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                lntan.whjgU.getClass();
                GLES20.glClear(16384);
                lntan.whjgU.getClass();
                GLES20.glEnable(3042);
                lntan.whjgU.getClass();
                GLES20.glBlendFunc(1, 771);
                k2Ltq f6rOkeW2 = fvZMtrYmJ.QVd7WzeM.f6rOkeW();
                Set set = z2Hu2tB.f6rOkeW;
                String str2 = obpsH.f6rOkeW;
                str2.getClass();
                if (z2Hu2tB.f6rOkeW.contains(str2)) {
                    float f13 = fvZMtrYmJ.ul9uLJUM;
                    float f14 = fvZMtrYmJ.UgSSdblux;
                    DataModel_yluye yluyeVar2 = lntan.ezDzCv6.O6GpiiET;
                    k2ltq = f6rOkeW2;
                    long j = fvZMtrYmJ.QVd7WzeM.pCMOplmOO;
                    boolean z3 = lntan.pCMOplmOO.wG8XtF || lntan.ezDzCv6.ABtCvv || lntan.ezDzCv6.s58UT5AXy;
                    if (f14 > TimelineKeyframeEngine.ezDzCv6) {
                        if (yluyeVar2 != null) {
                            Object obj2 = yluyeVar2.ADIKda;
                            if (((Number) yluyeVar2.AAWjF6fH).longValue() > ((Number) obj2).longValue()) {
                                yluyeVar = new DataModel_yluye(Float.valueOf((r15.longValue() - j) / 1000.0f), Float.valueOf((r5.longValue() - j) / 1000.0f));
                                floatValue = ((Number) yluyeVar.ADIKda).floatValue();
                                floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                if (floatValue2 > floatValue) {
                                    int i7 = z3 ? 8 : 4;
                                    ArrayList arrayList = new ArrayList(i7);
                                    for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
                                        float f15 = (Ads_i8 + 0.5f) / i7;
                                        float whjgU = v9PYFr2V.whjgU(floatValue2, floatValue, f15, floatValue);
                                        if (whjgU < TimelineKeyframeEngine.ezDzCv6) {
                                            whjgU = TimelineKeyframeEngine.ezDzCv6;
                                        }
                                        arrayList.add(new sh4FyS1D(whjgU, f15));
                                    }
                                    isrlw8zyg = arrayList;
                                }
                            }
                        }
                        yluyeVar = new DataModel_yluye(Float.valueOf(f13 - f14), Float.valueOf(f13 + f14));
                        floatValue = ((Number) yluyeVar.ADIKda).floatValue();
                        floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                        if (floatValue2 > floatValue) {
                        }
                    }
                } else {
                    k2ltq = f6rOkeW2;
                }
                if (isrlw8zyg.isEmpty()) {
                    i5 = 1;
                    Ads_z = wZgCypW(lntan, xsWV72, obpsH, K9OlLG(lntan, obpsH, xke4AdRM, fvZMtrYmJ, k2ltq, i, fArr, i3, i4, fvZMtrYmJ.ul9uLJUM, lntan.ezDzCv6.whjgU, fvZMtrYmJ.ETXmI, false));
                    i6 = 771;
                } else {
                    i5 = 1;
                    xuhRWx0Hg xuhrwx0hg2 = lntan.ezDzCv6;
                    DataModel_yluye yluyeVar3 = xuhrwx0hg2.w1oFEcp8 == 0 ? xuhrwx0hg2.rGxYDgGQl : null;
                    DataModel_yluye yluyeVar4 = (DataModel_yluye) lntan.ezDzCv6.rj2oTU.get(fvZMtrYmJ.QVd7WzeM.f6rOkeW);
                    GLRender_JUQkkHuCG jUQkkHuCG = lntan.JDp16;
                    if (jUQkkHuCG == null) {
                        jUQkkHuCG = new GLRender_JUQkkHuCG(lntan.f6rOkeW, new Graphics_CemLrv(11, lntan));
                        lntan.JDp16 = jUQkkHuCG;
                    }
                    i6 = 771;
                    if (jUQkkHuCG.f6rOkeW(i2, i3, i4, isrlw8zyg.size(), new nBiOh(isrlw8zyg, yluyeVar3, this, yluyeVar4, fvZMtrYmJ, obpsH, xke4AdRM, k2ltq, i, fArr, i3, i4, xsWV72))) {
                        lntan = this;
                    } else {
                        GLRender_iAknp.wZgCypW(this.whjgU, i2);
                        this.whjgU.getClass();
                        GLES20.glViewport(0, 0, i3, i4);
                        this.whjgU.getClass();
                        GLES20.glClear(16384);
                        lntan = this;
                        if (!wZgCypW(lntan, xsWV72, obpsH, K9OlLG(lntan, obpsH, xke4AdRM, fvZMtrYmJ, k2ltq, i, fArr, i3, i4, fvZMtrYmJ.ul9uLJUM, this.ezDzCv6.whjgU, fvZMtrYmJ.ETXmI, false))) {
                            Ads_z = false;
                        }
                    }
                    Ads_z = true;
                }
                lntan.whjgU.getClass();
                GLES20.glEnable(3042);
                lntan.whjgU.getClass();
                GLES20.glBlendFunc(i5, i6);
                lntan.whjgU.f6rOkeW(0);
                lntan.whjgU.getClass();
                GLES20.glBindBuffer(34962, 0);
                return Ads_z;
            }
        }
        return false;
    }

    public final YdMsRNTMb WfEYtijf(wrznDVW wrzndvw, String str) {
        rFrZ8pfX rfrz8pfx;
        float f;
        float f2;
        float j8bBm6Bc;
        float j8bBm6Bc2;
        float j8bBm6Bc3;
        float j8bBm6Bc4;
        float f3;
        float f4;
        Object obj;
        if (str != null && str.length() != 0 && !str.equals(wrzndvw.f6rOkeW) && this.O6GpiiET.contains(str) && (rfrz8pfx = (rFrZ8pfX) this.rGxYDgGQl.get(str)) != null) {
            float[] fArr = rfrz8pfx.ul9uLJUM;
            if (fArr.length >= 4 && rfrz8pfx.whjgU > 0 && rfrz8pfx.ezDzCv6 > 0) {
                if (fArr.length >= 24 && fArr[22] > TimelineKeyframeEngine.ezDzCv6 && fArr[23] > TimelineKeyframeEngine.ezDzCv6) {
                    Iterator it = this.ezDzCv6.K9OlLG.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                            break;
                        }
                    }
                    wrznDVW wrzndvw2 = (wrznDVW) obj;
                    int VlVBNV4cW = wrzndvw2 != null ? wG8XtF().VlVBNV4cW(wrzndvw2, (int) fArr[22], (int) fArr[23]) : 0;
                    if (VlVBNV4cW > 0) {
                        float f5 = VlVBNV4cW;
                        f = ((fArr[2] - fArr[0]) * f5) / fArr[22];
                        f2 = ((fArr[3] - fArr[1]) * f5) / fArr[23];
                        j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(fArr[0] - f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(fArr[2] + f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(fArr[1] - f2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(fArr[3] + f2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        f3 = (j8bBm6Bc2 - j8bBm6Bc) * rfrz8pfx.whjgU;
                        f4 = (j8bBm6Bc4 - j8bBm6Bc3) * rfrz8pfx.ezDzCv6;
                        if (f3 >= 1.0f && f4 >= 1.0f) {
                            return new YdMsRNTMb(rfrz8pfx.f6rOkeW, j8bBm6Bc, j8bBm6Bc4, j8bBm6Bc2, j8bBm6Bc3, f3 / f4);
                        }
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(fArr[0] - f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(fArr[2] + f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(fArr[1] - f2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(fArr[3] + f2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                f3 = (j8bBm6Bc2 - j8bBm6Bc) * rfrz8pfx.whjgU;
                f4 = (j8bBm6Bc4 - j8bBm6Bc3) * rfrz8pfx.ezDzCv6;
                if (f3 >= 1.0f) {
                    return new YdMsRNTMb(rfrz8pfx.f6rOkeW, j8bBm6Bc, j8bBm6Bc4, j8bBm6Bc2, j8bBm6Bc3, f3 / f4);
                }
            }
        }
        return null;
    }

    public final int YjE2wtb2() {
        return ((Number) this.ETXmI.getValue()).intValue();
    }

    public final int efpUr() {
        return this.ezDzCv6.wDcZsq;
    }

    public final void ezDzCv6(GLRender_MQETX mqetx, ObpsH obpsH, Xke4AdRM xke4AdRM, String str) {
        UI_uv0 uv0Var;
        int f6rOkeW = mqetx.f6rOkeW("uLut");
        if (f6rOkeW >= 0 && (uv0Var = obpsH.wZgCypW) != null) {
            GLRender_iAknp iaknp = this.whjgU;
            iaknp.f6rOkeW(5);
            HashMap hashMap = this.kYyJL6z;
            Object obj = hashMap.get(str);
            GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
            if (obj == null) {
                obj = new CjpEe(EffectDef_uz.VqSO4Lt(eif65dcy, 3553, 9729, 9729, 33071, 33071));
                hashMap.put(str, obj);
            }
            CjpEe cjpEe = (CjpEe) obj;
            int i = cjpEe.f6rOkeW;
            Map map = cjpEe.whjgU;
            Map map2 = xke4AdRM.whjgU;
            if (!EffectDef_kpF3wsvz.efpUr(map, map2)) {
                byte[] bArr = (byte[]) ((SLua6ZE) uv0Var.AAWjF6fH).invoke(map2);
                if (bArr.length != 1024) {
                    MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(bArr.length, "a LUT Net_is 1024 bytes, got "));
                    return;
                } else {
                    EffectDef_uz.w1oFEcp8(eif65dcy, i, bArr);
                    cjpEe.whjgU = map2;
                }
            }
            iaknp.getClass();
            GLES20.glBindTexture(3553, i);
            iaknp.getClass();
            GLES20.glUniform1i(f6rOkeW, 5);
            iaknp.f6rOkeW(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x06a8, code lost:
    
        if (defpackage.yBY4Y.whjgU.containsKey(java.lang.Long.valueOf(r13.f6rOkeW)) != false) goto L286;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x067c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f6rOkeW(int i, float[] fArr, int i2, int i3, String str, eDyQ1A edyq1a) {
        int i4;
        int i5;
        char c;
        int[] iArr;
        Object obj;
        Object qTFpCLH;
        Object qTFpCLH2;
        int[] iArr2;
        EQ6FBnnl eQ6FBnnl;
        vZoLCyL9 vzolcyl9;
        Analytics_xm xmVar;
        byte[] bArr;
        LinkedHashMap linkedHashMap;
        vZoLCyL9 vzolcyl92;
        vZoLCyL9 vzolcyl93;
        boolean Ads_z;
        int i6;
        EQ6FBnnl eQ6FBnnl2;
        int i7;
        vZoLCyL9 vzolcyl94;
        vRpOPhWo vrpophwo;
        ByteBuffer[] byteBufferArr;
        int[] iArr3;
        int[] iArr4;
        GLRender_eiF65DCY eif65dcy;
        int[] iArr5;
        boolean z2;
        Analytics_xm xmVar2;
        UI_uv0 uv0Var = this.ADIKda;
        fArr.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) uv0Var.AAWjF6fH;
        EQ6FBnnl eQ6FBnnl3 = edyq1a == eDyQ1A.AAWjF6fH ? EQ6FBnnl.DETAILED : EQ6FBnnl.REALTIME;
        Object obj2 = yBY4Y.f6rOkeW;
        if (yBY4Y.pCMOplmOO || fArr.length < 22) {
            return 0;
        }
        int Ads_i8 = eQ6FBnnl3.AAWjF6fH;
        int UI_i9 = eQ6FBnnl3.QVd7WzeM;
        int[] iArr6 = {0, 0, Ads_i8, UI_i9};
        int i10 = 2;
        if (fArr.length < 22) {
            i5 = 0;
            i4 = 1;
        } else {
            float[] whjgU = GLRender_qcMlACWN.whjgU(fArr, i2, i3, TimelineKeyframeEngine.ezDzCv6, 0.5f);
            i4 = 1;
            float[] whjgU2 = GLRender_qcMlACWN.whjgU(fArr, i2, i3, 1.0f, 0.5f);
            float[] whjgU3 = GLRender_qcMlACWN.whjgU(fArr, i2, i3, 0.5f, TimelineKeyframeEngine.ezDzCv6);
            float[] whjgU4 = GLRender_qcMlACWN.whjgU(fArr, i2, i3, 0.5f, 1.0f);
            i5 = 0;
            float hypot = (float) Math.hypot(whjgU2[0] - whjgU[0], whjgU2[1] - whjgU[1]);
            float hypot2 = (float) Math.hypot(whjgU4[0] - whjgU3[0], whjgU4[1] - whjgU3[1]);
            if (hypot > 1.0f && hypot2 > 1.0f && Math.abs(hypot) <= Float.MAX_VALUE && Math.abs(hypot2) <= Float.MAX_VALUE) {
                float f = hypot / hypot2;
                float f2 = Ads_i8;
                float f3 = UI_i9;
                float f4 = f2 / f3;
                float f5 = eQ6FBnnl3 == EQ6FBnnl.REALTIME ? 2.0f : 1.25f;
                float f6 = f4 / f5;
                if (f <= f5 * f4 && f6 <= f) {
                    iArr = iArr6;
                    c = 16;
                } else if (f < f4) {
                    c = 16;
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Math.round(f3 * f), 16, Ads_i8);
                    iArr = new int[]{(Ads_i8 - Nz1TwXGk) / 2, 0, Nz1TwXGk, UI_i9};
                } else {
                    c = 16;
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(Math.round(f2 / f), 16, UI_i9);
                    iArr = new int[]{0, (UI_i9 - Nz1TwXGk2) / 2, Ads_i8, Nz1TwXGk2};
                }
                HashMap hashMap = qcmlacwn.ICM9sxe;
                obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ylHYmb();
                    hashMap.put(str, obj);
                }
                ylHYmb ylhymb = (ylHYmb) obj;
                String str2 = System.identityHashCode(qcmlacwn) + ":" + str + ":" + eQ6FBnnl3.name();
                boolean z3 = (!qcmlacwn.wZgCypW.wG8XtF || eQ6FBnnl3 == EQ6FBnnl.REALTIME) ? i4 : i5;
                DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                sfPxGdN sfpxgdn = new sfPxGdN(qcmlacwn, ylhymb, eQ6FBnnl3, tXEfk3, str2, z3);
                ByteBuffer[] byteBufferArr2 = qcmlacwn.OR3ZV9Ue;
                int[] iArr7 = qcmlacwn.WfEYtijf;
                GLRender_eiF65DCY eif65dcy2 = qcmlacwn.QVd7WzeM;
                Object valueOf = Integer.valueOf(i5);
                GLRender_iAknp iaknp = qcmlacwn.ETXmI;
                if (qcmlacwn.krCyMP == 0) {
                    try {
                        qTFpCLH = Integer.valueOf(eif65dcy2.whjgU("\nattribute vec2 aPos;\nvarying vec2 vSt;\nvoid main() {\n    vSt = aPos * 0.5 + 0.5;\n    gl_Position = vec4(aPos, 0.0, 1.0);\n}\n", "\nprecision highp float;\nuniform sampler2D uTexture;\nuniform mat3 uLocalToUv;\nuniform vec4 uFit;   // where the picture sits in the canvas (x0, y0, w, h), 0..1\nvarying vec2 vSt;\nvoid main() {\n    // Canvas -> the layer's (s, t); outside the picture's own box, mirrored back into it.\n    vec2 Graphics_st = (vSt - uFit.xy) / uFit.zw;\n    Graphics_st = 1.0 - abs(1.0 - mod(Graphics_st, 2.0));\n    vec3 q = uLocalToUv * vec3(Graphics_st, 1.0);\n    vec2 uv = abs(q.Ads_z) < 1e-6 ? vec2(-1.0) : q.xy / q.Ads_z;\n    bool inside = uv.x >= 0.0 && uv.x <= 1.0 && uv.y >= 0.0 && uv.y <= 1.0;\n    gl_FragColor = inside ? texture2D(uTexture, uv) : vec4(0.0);\n}\n"));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = valueOf;
                    }
                    qcmlacwn.krCyMP = ((Number) qTFpCLH).intValue();
                }
                if (qcmlacwn.IlzY9q == 0) {
                    try {
                        qTFpCLH2 = Integer.valueOf(eif65dcy2.whjgU("\nattribute vec2 aPos;\nvarying vec2 vSt;\nvoid main() {\n    vSt = aPos * 0.5 + 0.5;\n    gl_Position = vec4(aPos, 0.0, 1.0);\n}\n", "\nprecision mediump float;\nuniform sampler2D uTexture;\nuniform vec2 uStep;   // one thumbnail cell, in canvas uv\nvarying vec2 vSt;\nvoid main() {\n    vec4 acc = vec4(0.0);\n    for (int j = 0; j < 6; j++) {\n        for (int i = 0; i < 6; i++) {\n            vec2 o = (vec2(float(i), float(j)) + 0.5) / 6.0 - 0.5;\n            acc += texture2D(uTexture, vSt + o * uStep);\n        }\n    }\n    gl_FragColor = acc / 36.0;\n}\n"));
                    } catch (Throwable th2) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th2);
                    }
                    if (!(qTFpCLH2 instanceof DataModel_QTFpCLH)) {
                        valueOf = qTFpCLH2;
                    }
                    qcmlacwn.IlzY9q = ((Number) valueOf).intValue();
                }
                if (qcmlacwn.krCyMP != 0 || qcmlacwn.IlzY9q == 0) {
                    iArr2 = iArr;
                    eQ6FBnnl = eQ6FBnnl3;
                    vzolcyl9 = null;
                } else {
                    FloatBuffer floatBuffer = qcmlacwn.bZnQgG;
                    if (floatBuffer == null) {
                        floatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                        floatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
                        floatBuffer.position(i5);
                        qcmlacwn.bZnQgG = floatBuffer;
                    }
                    int ordinal = eQ6FBnnl3.ordinal();
                    int i11 = eQ6FBnnl3.AAWjF6fH;
                    int i12 = eQ6FBnnl3.QVd7WzeM;
                    iArr2 = iArr;
                    if (qcmlacwn.M2b6zB == 0) {
                        int i13 = i4;
                        byteBufferArr = byteBufferArr2;
                        int[] iArr8 = new int[i13];
                        eif65dcy2.getClass();
                        iArr3 = iArr7;
                        GLES20.glGenFramebuffers(i13, iArr8, 0);
                        qcmlacwn.M2b6zB = iArr8[0];
                    } else {
                        byteBufferArr = byteBufferArr2;
                        iArr3 = iArr7;
                    }
                    if (iArr3[ordinal] == 0) {
                        iArr4 = null;
                        iArr3[ordinal] = qcmlacwn.VqSO4Lt.pCMOplmOO(i11, i12, null, "depth");
                    } else {
                        iArr4 = null;
                    }
                    if (qcmlacwn.nATouEU == 0) {
                        eif65dcy = eif65dcy2;
                        eQ6FBnnl = eQ6FBnnl3;
                        qcmlacwn.nATouEU = qcmlacwn.VqSO4Lt.pCMOplmOO(32, 24, iArr4, "depth");
                    } else {
                        eif65dcy = eif65dcy2;
                        eQ6FBnnl = eQ6FBnnl3;
                    }
                    int i14 = iArr3[ordinal];
                    if (qcmlacwn.M2b6zB != 0 && i14 != 0 && qcmlacwn.nATouEU != 0) {
                        int[] iArr9 = new int[1];
                        iaknp.getClass();
                        GLES20.glGetIntegerv(36006, iArr9, 0);
                        int[] iArr10 = new int[4];
                        GLES20.glGetIntegerv(2978, iArr10, 0);
                        boolean glIsEnabled = GLES20.glIsEnabled(3042);
                        boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
                        try {
                            iArr5 = iArr9;
                        } catch (Throwable th3) {
                            th = th3;
                            iArr5 = iArr9;
                        }
                        try {
                            GLRender_iAknp.ul9uLJUM(qcmlacwn.ETXmI, qcmlacwn.M2b6zB);
                            GLES20.glDisable(3042);
                            GLES20.glDisable(3089);
                            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            GLRender_iAknp.wZgCypW(qcmlacwn.ETXmI, i14);
                            GLES20.glViewport(0, 0, i11, i12);
                            GLES20.glClear(16384);
                            GLES20.glUseProgram(qcmlacwn.krCyMP);
                            iaknp.f6rOkeW(0);
                            GLES20.glBindTexture(3553, i);
                            int i15 = qcmlacwn.krCyMP;
                            eif65dcy.getClass();
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(i15, "uTexture"), 0);
                            z2 = glIsEnabled;
                            try {
                                GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(qcmlacwn.krCyMP, "uLocalToUv"), 1, false, fArr, 13);
                                GLRender_iAknp iaknp2 = qcmlacwn.ETXmI;
                                float UI_f7 = i11;
                                float f8 = i12;
                                iaknp2.getClass();
                                GLES20.glUniform4f(GLES20.glGetUniformLocation(qcmlacwn.krCyMP, "uFit"), iArr2[0] / UI_f7, iArr2[1] / f8, iArr2[2] / UI_f7, iArr2[3] / f8);
                                qcmlacwn.pCMOplmOO(qcmlacwn.krCyMP, floatBuffer);
                                GLRender_iAknp.wZgCypW(qcmlacwn.ETXmI, qcmlacwn.nATouEU);
                                GLES20.glViewport(0, 0, 32, 24);
                                GLES20.glClear(16384);
                                GLES20.glUseProgram(qcmlacwn.IlzY9q);
                                GLES20.glBindTexture(3553, i14);
                                GLES20.glUniform1i(GLES20.glGetUniformLocation(qcmlacwn.IlzY9q, "uTexture"), 0);
                                GLES20.glUniform2f(GLES20.glGetUniformLocation(qcmlacwn.IlzY9q, "uStep"), 0.03125f, 0.041666668f);
                                qcmlacwn.pCMOplmOO(qcmlacwn.IlzY9q, floatBuffer);
                                ByteBuffer byteBuffer = qcmlacwn.JYycKj;
                                if (byteBuffer == null) {
                                    byteBuffer = ByteBuffer.allocateDirect(3072).order(ByteOrder.nativeOrder());
                                    qcmlacwn.JYycKj = byteBuffer;
                                }
                                ByteBuffer byteBuffer2 = byteBuffer;
                                byteBuffer2.clear();
                                qcmlacwn.ETXmI.getClass();
                                GLES20.glReadPixels(0, 0, 32, 24, 6408, 5121, byteBuffer2);
                                byte[] bArr2 = new byte[3072];
                                byteBuffer2.position(0);
                                byteBuffer2.get(bArr2);
                                if (((Boolean) sfpxgdn.invoke(bArr2)).booleanValue()) {
                                    vzolcyl9 = null;
                                    GLRender_iAknp.wZgCypW(qcmlacwn.ETXmI, i14);
                                    ByteBuffer byteBuffer3 = byteBufferArr[ordinal];
                                    if (byteBuffer3 == null) {
                                        byteBuffer3 = ByteBuffer.allocateDirect(i11 * i12 * 4).order(ByteOrder.nativeOrder());
                                        byteBufferArr[ordinal] = byteBuffer3;
                                    }
                                    ByteBuffer byteBuffer4 = byteBuffer3;
                                    byteBuffer4.clear();
                                    qcmlacwn.ETXmI.getClass();
                                    GLES20.glReadPixels(0, 0, i11, i12, 6408, 5121, byteBuffer4);
                                    byte[][] bArr3 = qcmlacwn.RJNeFuOXC;
                                    byte[] bArr4 = bArr3[ordinal];
                                    if (bArr4 == null) {
                                        bArr4 = new byte[i11 * i12 * 4];
                                        bArr3[ordinal] = bArr4;
                                    }
                                    byteBuffer4.position(0);
                                    byteBuffer4.get(bArr4);
                                    xmVar2 = new Analytics_xm(bArr2, 2, bArr4);
                                    GLRender_iAknp.ul9uLJUM(qcmlacwn.ETXmI, iArr5[0]);
                                    GLES20.glViewport(iArr10[0], iArr10[1], iArr10[2], iArr10[3]);
                                    if (z2) {
                                        GLES20.glEnable(3042);
                                    }
                                    if (glIsEnabled2) {
                                        GLES20.glEnable(3089);
                                    }
                                } else {
                                    vzolcyl9 = null;
                                    Analytics_xm xmVar3 = new Analytics_xm(bArr2, i10, vzolcyl9);
                                    GLRender_iAknp.ul9uLJUM(qcmlacwn.ETXmI, iArr5[0]);
                                    GLES20.glViewport(iArr10[0], iArr10[1], iArr10[2], iArr10[3]);
                                    if (z2) {
                                        GLES20.glEnable(3042);
                                    }
                                    if (glIsEnabled2) {
                                        GLES20.glEnable(3089);
                                    }
                                    xmVar2 = xmVar3;
                                }
                                i5 = 0;
                                xmVar = xmVar2;
                                if (xmVar == 0 || !GLRender_qcMlACWN.RJNeFuOXC((byte[]) xmVar.AAWjF6fH)) {
                                    return i5;
                                }
                                bArr = (byte[]) xmVar.QVd7WzeM;
                                if (bArr == null) {
                                    long j = -3750763034362895579L;
                                    for (int i16 = i5; i16 < bArr.length - 3; i16 += 4) {
                                        j = (j ^ (((((bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8)) | ((bArr[i16 + 2] & 255) << 16)) | ((bArr[i16 + 3] & 255) << 24)) & 4294967295L)) * 1099511628211L;
                                    }
                                    long ordinal2 = j ^ ((eQ6FBnnl.ordinal() + 1) * (-7046029254386353131L));
                                    Object obj3 = yBY4Y.f6rOkeW;
                                    synchronized (obj3) {
                                        linkedHashMap = yBY4Y.whjgU;
                                        vzolcyl92 = (vZoLCyL9) linkedHashMap.get(Long.valueOf(ordinal2));
                                    }
                                    if (vzolcyl92 == null) {
                                        Context context = qcmlacwn.f6rOkeW;
                                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                                        boolean Ads_z4 = qcmlacwn.wZgCypW.wG8XtF;
                                        byte[] copyOf2 = Arrays.copyOf((byte[]) xmVar.AAWjF6fH, 3072);
                                        OeH2scV0n oeH2scV0n = qcmlacwn.whjgU;
                                        if (!yBY4Y.pCMOplmOO) {
                                            synchronized (obj3) {
                                                try {
                                                    if (linkedHashMap.containsKey(Long.valueOf(ordinal2))) {
                                                        Ads_z = true;
                                                        i6 = i5;
                                                        eQ6FBnnl2 = eQ6FBnnl;
                                                        vzolcyl93 = null;
                                                    } else {
                                                        O3OQM o3oqm = yBY4Y.l844Z;
                                                        if (o3oqm == null || o3oqm.f6rOkeW != ordinal2) {
                                                            JAvXTOIr7 jAvXTOIr7 = yBY4Y.ul9uLJUM;
                                                            if (jAvXTOIr7 == null || !jAvXTOIr7.isEmpty()) {
                                                                Iterator it = jAvXTOIr7.iterator();
                                                                while (it.hasNext()) {
                                                                    if (((O3OQM) it.next()).f6rOkeW == ordinal2) {
                                                                    }
                                                                }
                                                            }
                                                            if (!Ads_z4) {
                                                                Iterator<E> it2 = yBY4Y.ul9uLJUM.iterator();
                                                                while (it2.hasNext()) {
                                                                    O3OQM o3oqm2 = (O3OQM) it2.next();
                                                                    if (!o3oqm2.ul9uLJUM && o3oqm2.l844Z.equals(str2)) {
                                                                        it2.remove();
                                                                    }
                                                                }
                                                            }
                                                            JAvXTOIr7 jAvXTOIr72 = yBY4Y.ul9uLJUM;
                                                            eQ6FBnnl2 = eQ6FBnnl;
                                                            vzolcyl93 = null;
                                                            i6 = i5;
                                                            Ads_z = true;
                                                            O3OQM o3oqm3 = new O3OQM(ordinal2, copyOf, iArr2, Ads_z4, str2, copyOf2, eQ6FBnnl2, oeH2scV0n);
                                                            str2 = str2;
                                                            jAvXTOIr72.addLast(o3oqm3);
                                                            if (!Ads_z4) {
                                                                if (jAvXTOIr72.isEmpty()) {
                                                                    i7 = i6;
                                                                } else {
                                                                    Iterator it3 = jAvXTOIr72.iterator();
                                                                    i7 = i6;
                                                                    while (it3.hasNext()) {
                                                                        if (!((O3OQM) it3.next()).ul9uLJUM && (i7 = i7 + 1) < 0) {
                                                                            oq9Xze3p.VIhQS3();
                                                                            throw null;
                                                                        }
                                                                    }
                                                                }
                                                                int i17 = i7 - 3;
                                                                Iterator<E> it4 = yBY4Y.ul9uLJUM.iterator();
                                                                while (i17 > 0 && it4.hasNext()) {
                                                                    if (!((O3OQM) it4.next()).ul9uLJUM) {
                                                                        it4.remove();
                                                                        i17--;
                                                                    }
                                                                }
                                                            }
                                                            if (yBY4Y.UgSSdblux == null) {
                                                                Thread thread = new Thread(new OI9BOFd(context.getApplicationContext(), i6), "ai-depth");
                                                                thread.setDaemon(true);
                                                                thread.start();
                                                                yBY4Y.UgSSdblux = thread;
                                                            }
                                                            yBY4Y.f6rOkeW.notifyAll();
                                                            yBY4Y.whjgU();
                                                        }
                                                        i6 = i5;
                                                        eQ6FBnnl2 = eQ6FBnnl;
                                                        vzolcyl93 = null;
                                                        Ads_z = true;
                                                    }
                                                    break;
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                        }
                                        vzolcyl93 = vzolcyl9;
                                        Ads_z = true;
                                        i6 = i5;
                                        eQ6FBnnl2 = eQ6FBnnl;
                                        if (qcmlacwn.wZgCypW.wG8XtF) {
                                            long uptimeMillis = SystemClock.uptimeMillis() + 180000;
                                            synchronized (yBY4Y.f6rOkeW) {
                                                loop1: while (true) {
                                                    try {
                                                        vZoLCyL9 vzolcyl95 = (vZoLCyL9) yBY4Y.whjgU.get(Long.valueOf(ordinal2));
                                                        if (vzolcyl95 != null) {
                                                            vzolcyl94 = vzolcyl95;
                                                            break;
                                                        }
                                                        if (yBY4Y.pCMOplmOO) {
                                                            break;
                                                        }
                                                        O3OQM o3oqm4 = yBY4Y.l844Z;
                                                        if (o3oqm4 == null || o3oqm4.f6rOkeW != ordinal2) {
                                                            JAvXTOIr7 jAvXTOIr73 = yBY4Y.ul9uLJUM;
                                                            if (jAvXTOIr73 != null && jAvXTOIr73.isEmpty()) {
                                                                break;
                                                            }
                                                            Iterator it5 = jAvXTOIr73.iterator();
                                                            while (it5.hasNext()) {
                                                                if (((O3OQM) it5.next()).f6rOkeW == ordinal2) {
                                                                }
                                                            }
                                                            break loop1;
                                                        }
                                                        long uptimeMillis2 = uptimeMillis - SystemClock.uptimeMillis();
                                                        if (uptimeMillis2 <= 0) {
                                                            break;
                                                        }
                                                        yBY4Y.f6rOkeW.wait(uptimeMillis2);
                                                    } catch (Throwable th5) {
                                                        throw th5;
                                                    }
                                                }
                                                vzolcyl94 = vzolcyl93;
                                            }
                                            vzolcyl92 = vzolcyl94;
                                        }
                                    } else {
                                        vzolcyl93 = vzolcyl9;
                                        Ads_z = true;
                                        i6 = i5;
                                        eQ6FBnnl2 = eQ6FBnnl;
                                    }
                                    if (vzolcyl92 != null) {
                                        qcmlacwn.krCyMP(ylhymb, ordinal2, vzolcyl92, eQ6FBnnl2);
                                        ylhymb.l844Z = Arrays.copyOf((byte[]) xmVar.AAWjF6fH, 3072);
                                        return ylhymb.f6rOkeW;
                                    }
                                } else {
                                    if (!tXEfk3.ADIKda) {
                                        return ylhymb.f6rOkeW;
                                    }
                                    vzolcyl93 = vzolcyl9;
                                    i6 = i5;
                                    eQ6FBnnl2 = eQ6FBnnl;
                                    Ads_z = true;
                                }
                                if (!yBY4Y.pCMOplmOO) {
                                    wrznDVW wrzndvw = vzolcyl93;
                                    qcmlacwn.wZgCypW.jFnKp(wrzndvw, "depth from picture");
                                    GLRender_Yh9SB1 yh9SB1 = qcmlacwn.wZgCypW;
                                    yh9SB1.nATouEU = Ads_z;
                                    if (!yh9SB1.wG8XtF) {
                                        synchronized (yBY4Y.f6rOkeW) {
                                            vrpophwo = (vRpOPhWo) yBY4Y.ezDzCv6.get(str2);
                                            if (vrpophwo != null) {
                                            }
                                            vrpophwo = wrzndvw;
                                        }
                                        if (vrpophwo != null) {
                                            qcmlacwn.krCyMP(ylhymb, vrpophwo.f6rOkeW, vrpophwo.whjgU, eQ6FBnnl2);
                                            ylhymb.l844Z = vrpophwo.ezDzCv6;
                                        }
                                        return ylhymb.f6rOkeW;
                                    }
                                }
                                return i6;
                            } catch (Throwable th6) {
                                th = th6;
                                GLRender_iAknp.ul9uLJUM(qcmlacwn.ETXmI, iArr5[0]);
                                GLES20.glViewport(iArr10[0], iArr10[1], iArr10[2], iArr10[3]);
                                if (z2) {
                                    GLES20.glEnable(3042);
                                }
                                if (glIsEnabled2) {
                                    GLES20.glEnable(3089);
                                }
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z2 = glIsEnabled;
                            GLRender_iAknp.ul9uLJUM(qcmlacwn.ETXmI, iArr5[0]);
                            GLES20.glViewport(iArr10[0], iArr10[1], iArr10[2], iArr10[3]);
                            if (z2) {
                            }
                            if (glIsEnabled2) {
                            }
                            throw th;
                        }
                    }
                    vzolcyl9 = null;
                    i5 = 0;
                }
                xmVar = vzolcyl9;
                if (xmVar == 0) {
                    bArr = (byte[]) xmVar.QVd7WzeM;
                    if (bArr == null) {
                    }
                    if (!yBY4Y.pCMOplmOO) {
                    }
                    return i6;
                }
                return i5;
            }
        }
        c = 16;
        iArr = iArr6;
        HashMap hashMap2 = qcmlacwn.ICM9sxe;
        obj = hashMap2.get(str);
        if (obj == null) {
        }
        ylHYmb ylhymb2 = (ylHYmb) obj;
        String str22 = System.identityHashCode(qcmlacwn) + ":" + str + ":" + eQ6FBnnl3.name();
        if (qcmlacwn.wZgCypW.wG8XtF) {
        }
        DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
        sfPxGdN sfpxgdn2 = new sfPxGdN(qcmlacwn, ylhymb2, eQ6FBnnl3, tXEfk32, str22, z3);
        ByteBuffer[] byteBufferArr22 = qcmlacwn.OR3ZV9Ue;
        int[] iArr72 = qcmlacwn.WfEYtijf;
        GLRender_eiF65DCY eif65dcy22 = qcmlacwn.QVd7WzeM;
        Object valueOf2 = Integer.valueOf(i5);
        GLRender_iAknp iaknp3 = qcmlacwn.ETXmI;
        if (qcmlacwn.krCyMP == 0) {
        }
        if (qcmlacwn.IlzY9q == 0) {
        }
        if (qcmlacwn.krCyMP != 0) {
        }
        iArr2 = iArr;
        eQ6FBnnl = eQ6FBnnl3;
        vzolcyl9 = null;
        xmVar = vzolcyl9;
        if (xmVar == 0) {
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0211 A[Catch: all -> 0x0358, TRY_LEAVE, TryCatch #13 {all -> 0x0358, blocks: (B:82:0x01b6, B:89:0x01df, B:92:0x0211, B:95:0x0236, B:79:0x01b3), top: B:81:0x01b6 }] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void jFnKp(float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        GLRender_GX4rmNf gX4rmNf;
        int[] iArr;
        GLRender_iAknp iaknp;
        int i;
        int i2;
        int i3;
        float f;
        boolean Ads_z;
        int i4;
        int i5;
        int i6;
        GLRender_lntaN lntan;
        int i7;
        xuhRWx0Hg xuhrwx0hg;
        int[] iArr2;
        float f2;
        int Ads_i8;
        GLRender_iAknp iaknp2;
        int UI_i9;
        int i10;
        int i11;
        float f3;
        boolean z2;
        float f4;
        int i12;
        int i13;
        wrznDVW wrzndvw;
        BR5hKZl9 bR5hKZl9;
        int i14;
        float f5;
        boolean z3;
        Iterator it;
        GLRender_GX4rmNf gX4rmNf2;
        float[] ETXmI;
        Object obj;
        wrznDVW wrzndvw2;
        int i15;
        int i16;
        GLRender_JSgGb7 wG8XtF;
        GLRender_GX4rmNf gX4rmNf3;
        String str;
        GLRender_lntaN lntan2 = this;
        lntan2.O6GpiiET.clear();
        List list2 = list;
        List list3 = EffectDef_sZJ9jWcP.pCMOplmOO(list2, map4).f6rOkeW;
        if (list3.isEmpty()) {
            if (lntan2.v1apS == 0 && lntan2.rGxYDgGQl.isEmpty()) {
                return;
            }
            lntan2.DeqBrqJkz();
            return;
        }
        int i17 = 1;
        int[] iArr3 = new int[1];
        int[] iArr4 = new int[4];
        GLRender_iAknp iaknp3 = lntan2.whjgU;
        iaknp3.getClass();
        int i18 = 0;
        GLES20.glGetIntegerv(36006, iArr3, 0);
        iaknp3.getClass();
        GLES20.glGetIntegerv(2978, iArr4, 0);
        int i19 = iArr4[2];
        int i20 = iArr4[3];
        HashMap hashMap = lntan2.rGxYDgGQl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            rFrZ8pfX rfrz8pfx = (rFrZ8pfX) entry.getValue();
            if (!list3.contains(str2) || rfrz8pfx.whjgU != i19 || rfrz8pfx.ezDzCv6 != i20) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = BVWVeKmIb.ChGta(linkedHashMap.keySet()).iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            gX4rmNf = lntan2.l844Z;
            if (!hasNext) {
                break;
            }
            rFrZ8pfX rfrz8pfx2 = (rFrZ8pfX) lntan2.rGxYDgGQl.remove((String) it2.next());
            if (rfrz8pfx2 != null) {
                gX4rmNf.whjgU(1, new int[]{rfrz8pfx2.f6rOkeW});
            }
        }
        if (i19 <= 0 || i20 <= 0) {
            return;
        }
        if (lntan2.v1apS == 0) {
            int[] iArr5 = new int[1];
            GLES20.glGenFramebuffers(1, iArr5, 0);
            lntan2.v1apS = iArr5[0];
        }
        xuhRWx0Hg xuhrwx0hg2 = lntan2.ezDzCv6;
        int DataModel_i21 = xuhrwx0hg2.u7AVZt5;
        float f6 = lntan2.yzolvGg;
        boolean Ads_z4 = lntan2.LyrUgTu;
        int[] iArr6 = iArr3;
        float UI_f7 = lntan2.K9OlLG;
        int i22 = xuhrwx0hg2.UgSSdblux;
        int i23 = xuhrwx0hg2.HFMOOd6dn;
        iaknp3.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        if (glIsEnabled) {
            iaknp3.getClass();
            GLES20.glDisable(3089);
        }
        iaknp3.getClass();
        int i24 = i23;
        try {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                try {
                    String str3 = (String) it3.next();
                    Iterator it4 = list2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            wrzndvw = 0;
                            break;
                        }
                        try {
                            wrzndvw = it4.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) wrzndvw).f6rOkeW, str3)) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            iArr = iArr4;
                            iaknp = iaknp3;
                            i = i19;
                            i3 = DataModel_i21;
                            f = f6;
                            Ads_z = Ads_z4;
                            i5 = i24;
                            i2 = 0;
                            i4 = 1;
                            i6 = 771;
                            lntan = lntan2;
                            i7 = i20;
                            xuhrwx0hg = xuhrwx0hg2;
                            iArr2 = iArr6;
                            f2 = UI_f7;
                            Ads_i8 = i22;
                            xuhrwx0hg.u7AVZt5 = i3;
                            lntan.yzolvGg = f;
                            lntan.LyrUgTu = Ads_z;
                            lntan.K9OlLG = f2;
                            xuhrwx0hg.UgSSdblux = Ads_i8;
                            xuhrwx0hg.HFMOOd6dn = i5;
                            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                            GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                            if (glIsEnabled) {
                            }
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(i4, i6);
                            iaknp.f6rOkeW(i2);
                            throw th;
                        }
                    }
                    wrznDVW wrzndvw3 = wrzndvw;
                    if (wrzndvw3 == null) {
                        it = it3;
                        iArr = iArr4;
                        iaknp2 = iaknp3;
                        UI_i9 = i19;
                        i10 = i20;
                        i11 = DataModel_i21;
                        gX4rmNf2 = gX4rmNf;
                        f3 = f6;
                        z2 = Ads_z4;
                        f4 = UI_f7;
                        i12 = i22;
                        i13 = i24;
                    } else {
                        try {
                            bR5hKZl9 = wrzndvw3.ul9uLJUM;
                            i14 = DataModel_i21;
                            f5 = f6;
                            z3 = Ads_z4;
                        } catch (Throwable th2) {
                            th = th2;
                            i11 = DataModel_i21;
                            f3 = f6;
                            z2 = Ads_z4;
                        }
                        try {
                            if (wrzndvw3.K9OlLG(j, j2)) {
                                it = it3;
                                try {
                                    try {
                                        try {
                                            if (!(bR5hKZl9 instanceof WqvhZ9)) {
                                                try {
                                                    if (!(bR5hKZl9 instanceof CHcog)) {
                                                        iArr = iArr4;
                                                        try {
                                                            ETXmI = xuhrwx0hg2.ETXmI(wrzndvw3, map, fArr);
                                                            float[] fArr2 = ETXmI;
                                                            HashMap hashMap2 = lntan2.rGxYDgGQl;
                                                            obj = hashMap2.get(str3);
                                                            if (obj != null) {
                                                                wrzndvw2 = wrzndvw3;
                                                                rFrZ8pfX rfrz8pfx3 = new rFrZ8pfX(gX4rmNf.pCMOplmOO(i19, i20, null, "visualMap"), i19, i20, fArr2);
                                                                hashMap2.put(str3, rfrz8pfx3);
                                                                obj = rfrz8pfx3;
                                                            } else {
                                                                wrzndvw2 = wrzndvw3;
                                                            }
                                                            rFrZ8pfX rfrz8pfx4 = (rFrZ8pfX) obj;
                                                            int i25 = rfrz8pfx4.f6rOkeW;
                                                            fArr2.getClass();
                                                            rfrz8pfx4.ul9uLJUM = fArr2;
                                                            rfrz8pfx4.l844Z = lntan2.NypfFTf();
                                                            GLRender_iAknp.ul9uLJUM(iaknp3, lntan2.v1apS);
                                                            GLRender_iAknp.wZgCypW(iaknp3, i25);
                                                            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                                                                lntan = lntan2;
                                                                iaknp2 = iaknp3;
                                                                UI_i9 = i19;
                                                                i10 = i20;
                                                                xuhrwx0hg = xuhrwx0hg2;
                                                                gX4rmNf2 = gX4rmNf;
                                                                f4 = UI_f7;
                                                                i12 = i22;
                                                                i13 = i24;
                                                                i11 = i14;
                                                                f3 = f5;
                                                                z2 = z3;
                                                                iArr2 = iArr6;
                                                                list2 = list;
                                                                xuhrwx0hg2 = xuhrwx0hg;
                                                                lntan2 = lntan;
                                                                iArr6 = iArr2;
                                                                gX4rmNf = gX4rmNf2;
                                                                it3 = it;
                                                                iArr4 = iArr;
                                                                i20 = i10;
                                                                DataModel_i21 = i11;
                                                                f6 = f3;
                                                                Ads_z4 = z2;
                                                                iaknp3 = iaknp2;
                                                                i19 = UI_i9;
                                                                UI_f7 = f4;
                                                                i22 = i12;
                                                                i24 = i13;
                                                                i18 = 0;
                                                                i17 = 1;
                                                            } else {
                                                                GLES20.glViewport(0, 0, i19, i20);
                                                                xuhrwx0hg2.UgSSdblux = i19;
                                                                xuhrwx0hg2.HFMOOd6dn = i20;
                                                                xuhrwx0hg2.u7AVZt5 = i25;
                                                                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                                GLES20.glClear(16384);
                                                                GLES20.glEnable(3042);
                                                                GLES20.glBlendFunc(1, 771);
                                                                Map rinpGNjq6 = P70L5.rinpGNjq6(map2, new DataModel_yluye(str3, Boolean.TRUE));
                                                                Map Je7HgT = P70L5.Je7HgT(str3, map3);
                                                                if (bR5hKZl9 instanceof CHcog) {
                                                                    try {
                                                                        wG8XtF = lntan2.wG8XtF();
                                                                        iaknp2 = iaknp3;
                                                                        i = i19;
                                                                        i10 = i20;
                                                                        xuhrwx0hg = xuhrwx0hg2;
                                                                        i15 = 1;
                                                                        i11 = i14;
                                                                        f3 = f5;
                                                                        z2 = z3;
                                                                        i16 = 771;
                                                                        gX4rmNf3 = gX4rmNf;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        iaknp2 = iaknp3;
                                                                        i = i19;
                                                                        i10 = i20;
                                                                        xuhrwx0hg = xuhrwx0hg2;
                                                                        i15 = 1;
                                                                        i11 = i14;
                                                                        f3 = f5;
                                                                        z2 = z3;
                                                                        i16 = 771;
                                                                    }
                                                                    try {
                                                                        wG8XtF.Nz1TwXGk(wrzndvw2, fArr, j, j2, list, map, map2, map3, map4);
                                                                        gX4rmNf2 = gX4rmNf3;
                                                                        str = str3;
                                                                        UI_i9 = i;
                                                                        f4 = UI_f7;
                                                                        i12 = i22;
                                                                        i13 = i24;
                                                                        iArr2 = iArr6;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        lntan = this;
                                                                        f2 = UI_f7;
                                                                        Ads_i8 = i22;
                                                                        i5 = i24;
                                                                        i4 = i15;
                                                                        i6 = i16;
                                                                        i7 = i10;
                                                                        i3 = i11;
                                                                        f = f3;
                                                                        Ads_z = z2;
                                                                        iaknp = iaknp2;
                                                                        i2 = 0;
                                                                        iArr2 = iArr6;
                                                                        xuhrwx0hg.u7AVZt5 = i3;
                                                                        lntan.yzolvGg = f;
                                                                        lntan.LyrUgTu = Ads_z;
                                                                        lntan.K9OlLG = f2;
                                                                        xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                        xuhrwx0hg.HFMOOd6dn = i5;
                                                                        GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                        GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                        if (glIsEnabled) {
                                                                        }
                                                                        GLES20.glEnable(3042);
                                                                        GLES20.glBlendFunc(i4, i6);
                                                                        iaknp.f6rOkeW(i2);
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    iaknp2 = iaknp3;
                                                                    int i26 = i19;
                                                                    i10 = i20;
                                                                    xuhrwx0hg = xuhrwx0hg2;
                                                                    GLRender_GX4rmNf gX4rmNf4 = gX4rmNf;
                                                                    i11 = i14;
                                                                    f3 = f5;
                                                                    z2 = z3;
                                                                    wrznDVW wrzndvw4 = wrzndvw2;
                                                                    try {
                                                                        if (bR5hKZl9 instanceof WqvhZ9) {
                                                                            try {
                                                                                gX4rmNf2 = gX4rmNf4;
                                                                                UI_i9 = i26;
                                                                                str = str3;
                                                                                f4 = UI_f7;
                                                                                i12 = i22;
                                                                                i13 = i24;
                                                                                iArr2 = iArr6;
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                UI_i9 = i26;
                                                                                f4 = UI_f7;
                                                                                i12 = i22;
                                                                                i13 = i24;
                                                                                iArr2 = iArr6;
                                                                                lntan = this;
                                                                                i7 = i10;
                                                                                i3 = i11;
                                                                                f = f3;
                                                                                Ads_z = z2;
                                                                                iaknp = iaknp2;
                                                                                i = UI_i9;
                                                                                f2 = f4;
                                                                                Ads_i8 = i12;
                                                                                i5 = i13;
                                                                                i2 = 0;
                                                                                i4 = 1;
                                                                                i6 = 771;
                                                                                xuhrwx0hg.u7AVZt5 = i3;
                                                                                lntan.yzolvGg = f;
                                                                                lntan.LyrUgTu = Ads_z;
                                                                                lntan.K9OlLG = f2;
                                                                                xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                                xuhrwx0hg.HFMOOd6dn = i5;
                                                                                GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                                GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                                if (glIsEnabled) {
                                                                                }
                                                                                GLES20.glEnable(3042);
                                                                                GLES20.glBlendFunc(i4, i6);
                                                                                iaknp.f6rOkeW(i2);
                                                                                throw th;
                                                                            }
                                                                            try {
                                                                                wG8XtF().IexGxNR(wrzndvw4, 0, fArr, j, j2, list, map, rinpGNjq6, Je7HgT, map4, null);
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                lntan = this;
                                                                                i7 = i10;
                                                                                i3 = i11;
                                                                                f = f3;
                                                                                Ads_z = z2;
                                                                                iaknp = iaknp2;
                                                                                i = UI_i9;
                                                                                f2 = f4;
                                                                                Ads_i8 = i12;
                                                                                i5 = i13;
                                                                                i2 = 0;
                                                                                i4 = 1;
                                                                                i6 = 771;
                                                                                xuhrwx0hg.u7AVZt5 = i3;
                                                                                lntan.yzolvGg = f;
                                                                                lntan.LyrUgTu = Ads_z;
                                                                                lntan.K9OlLG = f2;
                                                                                xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                                xuhrwx0hg.HFMOOd6dn = i5;
                                                                                GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                                GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                                if (glIsEnabled) {
                                                                                }
                                                                                GLES20.glEnable(3042);
                                                                                GLES20.glBlendFunc(i4, i6);
                                                                                iaknp.f6rOkeW(i2);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            gX4rmNf2 = gX4rmNf4;
                                                                            UI_i9 = i26;
                                                                            str = str3;
                                                                            f4 = UI_f7;
                                                                            i12 = i22;
                                                                            i13 = i24;
                                                                            iArr2 = iArr6;
                                                                            try {
                                                                                wG8XtF().nRQYckxJL(wrzndvw4, fArr, j, j2, list, map, rinpGNjq6, Je7HgT, -1L, -1, map4, null, null);
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                lntan = this;
                                                                                i7 = i10;
                                                                                i3 = i11;
                                                                                f = f3;
                                                                                Ads_z = z2;
                                                                                iaknp = iaknp2;
                                                                                i = UI_i9;
                                                                                f2 = f4;
                                                                                Ads_i8 = i12;
                                                                                i5 = i13;
                                                                                i2 = 0;
                                                                                i4 = 1;
                                                                                i6 = 771;
                                                                                xuhrwx0hg.u7AVZt5 = i3;
                                                                                lntan.yzolvGg = f;
                                                                                lntan.LyrUgTu = Ads_z;
                                                                                lntan.K9OlLG = f2;
                                                                                xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                                xuhrwx0hg.HFMOOd6dn = i5;
                                                                                GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                                GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                                if (glIsEnabled) {
                                                                                }
                                                                                GLES20.glEnable(3042);
                                                                                GLES20.glBlendFunc(i4, i6);
                                                                                iaknp.f6rOkeW(i2);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        UI_i9 = i26;
                                                                        f4 = UI_f7;
                                                                        i12 = i22;
                                                                        i13 = i24;
                                                                        lntan = this;
                                                                        iArr2 = iArr6;
                                                                        i7 = i10;
                                                                        i3 = i11;
                                                                        f = f3;
                                                                        Ads_z = z2;
                                                                        iaknp = iaknp2;
                                                                        i = UI_i9;
                                                                        f2 = f4;
                                                                        Ads_i8 = i12;
                                                                        i5 = i13;
                                                                        i2 = 0;
                                                                        i4 = 1;
                                                                        i6 = 771;
                                                                        xuhrwx0hg.u7AVZt5 = i3;
                                                                        lntan.yzolvGg = f;
                                                                        lntan.LyrUgTu = Ads_z;
                                                                        lntan.K9OlLG = f2;
                                                                        xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                        xuhrwx0hg.HFMOOd6dn = i5;
                                                                        GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                        GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                        if (glIsEnabled) {
                                                                        }
                                                                        GLES20.glEnable(3042);
                                                                        GLES20.glBlendFunc(i4, i6);
                                                                        iaknp.f6rOkeW(i2);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (xuhrwx0hg.LjzdkTaiR) {
                                                                    lntan = this;
                                                                } else {
                                                                    lntan = this;
                                                                    try {
                                                                        lntan.O6GpiiET.add(str);
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        i7 = i10;
                                                                        i3 = i11;
                                                                        f = f3;
                                                                        Ads_z = z2;
                                                                        iaknp = iaknp2;
                                                                        i = UI_i9;
                                                                        f2 = f4;
                                                                        Ads_i8 = i12;
                                                                        i5 = i13;
                                                                        i2 = 0;
                                                                        i4 = 1;
                                                                        i6 = 771;
                                                                        xuhrwx0hg.u7AVZt5 = i3;
                                                                        lntan.yzolvGg = f;
                                                                        lntan.LyrUgTu = Ads_z;
                                                                        lntan.K9OlLG = f2;
                                                                        xuhrwx0hg.UgSSdblux = Ads_i8;
                                                                        xuhrwx0hg.HFMOOd6dn = i5;
                                                                        GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                                        GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                                        if (glIsEnabled) {
                                                                            GLES20.glEnable(3089);
                                                                        }
                                                                        GLES20.glEnable(3042);
                                                                        GLES20.glBlendFunc(i4, i6);
                                                                        iaknp.f6rOkeW(i2);
                                                                        throw th;
                                                                    }
                                                                }
                                                                list2 = list;
                                                                xuhrwx0hg2 = xuhrwx0hg;
                                                                lntan2 = lntan;
                                                                iArr6 = iArr2;
                                                                gX4rmNf = gX4rmNf2;
                                                                it3 = it;
                                                                iArr4 = iArr;
                                                                i20 = i10;
                                                                DataModel_i21 = i11;
                                                                f6 = f3;
                                                                Ads_z4 = z2;
                                                                iaknp3 = iaknp2;
                                                                i19 = UI_i9;
                                                                UI_f7 = f4;
                                                                i22 = i12;
                                                                i24 = i13;
                                                                i18 = 0;
                                                                i17 = 1;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            lntan = lntan2;
                                                            iaknp = iaknp3;
                                                            i = i19;
                                                            i7 = i20;
                                                            xuhrwx0hg = xuhrwx0hg2;
                                                            f2 = UI_f7;
                                                            Ads_i8 = i22;
                                                            i5 = i24;
                                                            i3 = i14;
                                                            f = f5;
                                                            Ads_z = z3;
                                                            i2 = 0;
                                                            i4 = 1;
                                                            i6 = 771;
                                                            iArr2 = iArr6;
                                                            xuhrwx0hg.u7AVZt5 = i3;
                                                            lntan.yzolvGg = f;
                                                            lntan.LyrUgTu = Ads_z;
                                                            lntan.K9OlLG = f2;
                                                            xuhrwx0hg.UgSSdblux = Ads_i8;
                                                            xuhrwx0hg.HFMOOd6dn = i5;
                                                            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                                            GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                                            if (glIsEnabled) {
                                                            }
                                                            GLES20.glEnable(3042);
                                                            GLES20.glBlendFunc(i4, i6);
                                                            iaknp.f6rOkeW(i2);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    iArr = iArr4;
                                                }
                                            }
                                            rFrZ8pfX rfrz8pfx42 = (rFrZ8pfX) obj;
                                            int i252 = rfrz8pfx42.f6rOkeW;
                                            fArr2.getClass();
                                            rfrz8pfx42.ul9uLJUM = fArr2;
                                            rfrz8pfx42.l844Z = lntan2.NypfFTf();
                                            GLRender_iAknp.ul9uLJUM(iaknp3, lntan2.v1apS);
                                            GLRender_iAknp.wZgCypW(iaknp3, i252);
                                            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            lntan = lntan2;
                                            iaknp2 = iaknp3;
                                            UI_i9 = i19;
                                            i10 = i20;
                                            xuhrwx0hg = xuhrwx0hg2;
                                            f4 = UI_f7;
                                            i12 = i22;
                                            i13 = i24;
                                            i11 = i14;
                                            f3 = f5;
                                            z2 = z3;
                                        }
                                        HashMap hashMap22 = lntan2.rGxYDgGQl;
                                        obj = hashMap22.get(str3);
                                        if (obj != null) {
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        lntan = lntan2;
                                        iaknp2 = iaknp3;
                                        UI_i9 = i19;
                                        i10 = i20;
                                        xuhrwx0hg = xuhrwx0hg2;
                                        f4 = UI_f7;
                                        i12 = i22;
                                        i13 = i24;
                                        i11 = i14;
                                        f3 = f5;
                                        z2 = z3;
                                    }
                                    iArr = iArr4;
                                    ETXmI = xuhRWx0Hg.xBmcM;
                                    float[] fArr22 = ETXmI;
                                } catch (Throwable th14) {
                                    th = th14;
                                    iArr = iArr4;
                                    iaknp2 = iaknp3;
                                    UI_i9 = i19;
                                    i10 = i20;
                                    f4 = UI_f7;
                                    i12 = i22;
                                    i13 = i24;
                                    i11 = i14;
                                    f3 = f5;
                                    z2 = z3;
                                    lntan = lntan2;
                                    xuhrwx0hg = xuhrwx0hg2;
                                    iArr2 = iArr6;
                                    i7 = i10;
                                    i3 = i11;
                                    f = f3;
                                    Ads_z = z2;
                                    iaknp = iaknp2;
                                    i = UI_i9;
                                    f2 = f4;
                                    Ads_i8 = i12;
                                    i5 = i13;
                                    i2 = 0;
                                    i4 = 1;
                                    i6 = 771;
                                    xuhrwx0hg.u7AVZt5 = i3;
                                    lntan.yzolvGg = f;
                                    lntan.LyrUgTu = Ads_z;
                                    lntan.K9OlLG = f2;
                                    xuhrwx0hg.UgSSdblux = Ads_i8;
                                    xuhrwx0hg.HFMOOd6dn = i5;
                                    GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                                    GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                                    if (glIsEnabled) {
                                    }
                                    GLES20.glEnable(3042);
                                    GLES20.glBlendFunc(i4, i6);
                                    iaknp.f6rOkeW(i2);
                                    throw th;
                                }
                            } else {
                                it = it3;
                                iArr = iArr4;
                                iaknp2 = iaknp3;
                                UI_i9 = i19;
                                i10 = i20;
                                gX4rmNf2 = gX4rmNf;
                                f4 = UI_f7;
                                i12 = i22;
                                i13 = i24;
                                i11 = i14;
                                f3 = f5;
                                z2 = z3;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            i11 = i14;
                            f3 = f5;
                            z2 = z3;
                            iArr = iArr4;
                            iaknp2 = iaknp3;
                            UI_i9 = i19;
                            i10 = i20;
                            f4 = UI_f7;
                            i12 = i22;
                            i13 = i24;
                            lntan = lntan2;
                            xuhrwx0hg = xuhrwx0hg2;
                            iArr2 = iArr6;
                            i7 = i10;
                            i3 = i11;
                            f = f3;
                            Ads_z = z2;
                            iaknp = iaknp2;
                            i = UI_i9;
                            f2 = f4;
                            Ads_i8 = i12;
                            i5 = i13;
                            i2 = 0;
                            i4 = 1;
                            i6 = 771;
                            xuhrwx0hg.u7AVZt5 = i3;
                            lntan.yzolvGg = f;
                            lntan.LyrUgTu = Ads_z;
                            lntan.K9OlLG = f2;
                            xuhrwx0hg.UgSSdblux = Ads_i8;
                            xuhrwx0hg.HFMOOd6dn = i5;
                            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[i2]);
                            GLES20.glViewport(iArr[i2], iArr[i4], i, i7);
                            if (glIsEnabled) {
                            }
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(i4, i6);
                            iaknp.f6rOkeW(i2);
                            throw th;
                        }
                    }
                    lntan = lntan2;
                    xuhrwx0hg = xuhrwx0hg2;
                    iArr2 = iArr6;
                    list2 = list;
                    xuhrwx0hg2 = xuhrwx0hg;
                    lntan2 = lntan;
                    iArr6 = iArr2;
                    gX4rmNf = gX4rmNf2;
                    it3 = it;
                    iArr4 = iArr;
                    i20 = i10;
                    DataModel_i21 = i11;
                    f6 = f3;
                    Ads_z4 = z2;
                    iaknp3 = iaknp2;
                    i19 = UI_i9;
                    UI_f7 = f4;
                    i22 = i12;
                    i24 = i13;
                    i18 = 0;
                    i17 = 1;
                } catch (Throwable th16) {
                    th = th16;
                    iArr = iArr4;
                    iaknp2 = iaknp3;
                    UI_i9 = i19;
                    i10 = i20;
                    i11 = DataModel_i21;
                    f3 = f6;
                    z2 = Ads_z4;
                    f4 = UI_f7;
                    i12 = i22;
                    i13 = i24;
                }
            }
            int[] iArr7 = iArr4;
            GLRender_iAknp iaknp4 = iaknp3;
            GLRender_lntaN lntan3 = lntan2;
            xuhRWx0Hg xuhrwx0hg3 = xuhrwx0hg2;
            xuhrwx0hg3.u7AVZt5 = DataModel_i21;
            lntan3.yzolvGg = f6;
            lntan3.LyrUgTu = Ads_z4;
            lntan3.K9OlLG = UI_f7;
            xuhrwx0hg3.UgSSdblux = i22;
            xuhrwx0hg3.HFMOOd6dn = i24;
            GLRender_iAknp.ul9uLJUM(iaknp4, iArr6[0]);
            GLES20.glViewport(iArr7[0], iArr7[1], i19, i20);
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            }
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            iaknp4.f6rOkeW(0);
        } catch (Throwable th17) {
            th = th17;
            iArr = iArr4;
            iaknp = iaknp3;
            i = i19;
            i2 = i18;
            i3 = DataModel_i21;
            f = f6;
            Ads_z = Ads_z4;
            i4 = i17;
            i5 = i24;
        }
    }

    public final int kYyJL6z(String str, int i, int i2, Rq51cP rq51cP) {
        float f = rq51cP.whjgU;
        boolean Ads_z = rq51cP.ADIKda;
        int LjzdkTaiR = LjzdkTaiR(i, i2, str, (f < 1.0f || rq51cP.pCMOplmOO) && !Ads_z);
        if (Ads_z && LjzdkTaiR != 0) {
            this.whjgU.getClass();
            GLES20.glBindTexture(3553, LjzdkTaiR);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
        }
        return LjzdkTaiR;
    }

    public final void l844Z(GLRender_MQETX mqetx, Float f, String str) {
        int f6rOkeW = mqetx.f6rOkeW(str.concat("ShakeLayerSpace"));
        Integer valueOf = Integer.valueOf(f6rOkeW);
        if (f6rOkeW < 0) {
            valueOf = null;
        }
        GLRender_iAknp iaknp = this.whjgU;
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            float f2 = f != null ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
            iaknp.getClass();
            GLES20.glUniform1f(intValue, f2);
        }
        int f6rOkeW2 = mqetx.f6rOkeW(str.concat("ShakeAspect"));
        Integer valueOf2 = f6rOkeW2 >= 0 ? Integer.valueOf(f6rOkeW2) : null;
        if (valueOf2 != null) {
            int intValue2 = valueOf2.intValue();
            float floatValue = f != null ? f.floatValue() : 1.0f;
            iaknp.getClass();
            GLES20.glUniform1f(intValue2, floatValue);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0198, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hYcqyvGd lfEweIeJ(List list, int i, float[] fArr, int i2, int i3, Float f) {
        boolean Ads_z;
        Analytics_xm xmVar;
        boolean z2;
        float f2;
        float f3;
        int i4;
        int i5;
        int i6;
        float[] fArr2;
        float f4;
        float[] fArr3;
        float[] fArr4;
        PhzDg1d4w phzDg1d4w;
        char c;
        float[] fArr5;
        float pow;
        int i7;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        if (i < list.size() && i2 > 0 && i3 > 0) {
            Rq51cP rq51cP = wtAwY0nl.f6rOkeW;
            List subList = list.subList(i, list.size());
            subList.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = subList.iterator();
            loop0: while (true) {
                Ads_z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Xke4AdRM xke4AdRM = (Xke4AdRM) next;
                xke4AdRM.getClass();
                String str = xke4AdRM.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str);
                if (whjgU != null) {
                    String str2 = whjgU.f6rOkeW;
                    if (!EffectDef_kpF3wsvz.efpUr(str2, "gaussian_blur") && !EffectDef_kpF3wsvz.efpUr(str2, "directional_blur")) {
                        if (!whjgU.whjgU() || whjgU.kYyJL6z != null) {
                            break;
                        }
                        List list2 = whjgU.l844Z;
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (FrFCZD.UhKhm3qDn(((Rq51cP) it2.next()).f6rOkeW, "uOriginal", false)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    if (this.HFMOOd6dn.whjgU(str)) {
                        break;
                    }
                    arrayList.add(next);
                } else {
                    break;
                }
            }
            int Ads_i8 = 1;
            if (!arrayList.isEmpty()) {
                ArrayList K9OlLG = Graphics_lc1.K9OlLG(subList.subList(arrayList.size(), subList.size()), 1);
                ArrayList arrayList2 = new ArrayList();
                int size = K9OlLG.size();
                int UI_i9 = 0;
                while (UI_i9 < size) {
                    Object obj = K9OlLG.get(UI_i9);
                    UI_i9++;
                    String str3 = ((Xke4AdRM) obj).f6rOkeW;
                    str3.getClass();
                    if (this.HFMOOd6dn.whjgU(str3)) {
                        break;
                    }
                    arrayList2.add(obj);
                }
                if (!arrayList2.isEmpty()) {
                    xmVar = new Analytics_xm(arrayList, 12, arrayList2);
                    if (xmVar != null) {
                        List nATouEU = nATouEU(this.ul9uLJUM.whjgU(Graphics_lc1.QVd7WzeM((ArrayList) xmVar.QVd7WzeM, new Graphics_LOUczobE(this, 10, fArr))), fArr, i2, i3, f);
                        if (nATouEU != null) {
                            Rq51cP rq51cP2 = wtAwY0nl.f6rOkeW;
                            Iterator it3 = new lfRFENUDn(nATouEU).iterator();
                            float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                            float f10 = TimelineKeyframeEngine.ezDzCv6;
                            float f11 = 1.0f;
                            float f12 = 1.0f;
                            loop2: while (true) {
                                rjm8YnxOG rjm8ynxog = (rjm8YnxOG) it3;
                                z2 = Ads_z;
                                boolean hasPrevious = ((ListIterator) rjm8ynxog.AAWjF6fH).hasPrevious();
                                f2 = TimelineKeyframeEngine.ezDzCv6;
                                f3 = 1.0f;
                                int i10 = 4;
                                i4 = Ads_i8;
                                if (!hasPrevious) {
                                    i5 = 6;
                                    i6 = 2;
                                    fArr2 = new float[4];
                                    fArr2[z2 ? 1 : 0] = Ads_f9;
                                    fArr2[i4] = f10;
                                    fArr2[2] = f11;
                                    fArr2[3] = f12;
                                    break;
                                }
                                dVdZJMa dvdzjma = (dVdZJMa) ((ListIterator) rjm8ynxog.AAWjF6fH).previous();
                                if (dvdzjma instanceof wZSTQrWb) {
                                    Ads_f9 -= 0.25f;
                                    f10 -= 0.25f;
                                    f11 += 0.25f;
                                    f12 += 0.25f;
                                    Ads_z = z2 ? 1 : 0;
                                    Ads_i8 = i4;
                                } else {
                                    if (!(dvdzjma instanceof EMCXCea)) {
                                        Analytics_hLre3N.ADIKda();
                                        return null;
                                    }
                                    float[] fArr6 = ((EMCXCea) dvdzjma).f6rOkeW;
                                    int i11 = z2 ? 1 : 0;
                                    Iterator it4 = it3;
                                    float f13 = Float.NEGATIVE_INFINITY;
                                    float f14 = Float.NEGATIVE_INFINITY;
                                    float f15 = Float.POSITIVE_INFINITY;
                                    float f16 = Float.POSITIVE_INFINITY;
                                    i5 = 6;
                                    i6 = 2;
                                    while (i11 < i10) {
                                        float f17 = (i11 & 1) == 0 ? Ads_f9 : f11;
                                        float f18 = (i11 & 2) == 0 ? f10 : f12;
                                        float f19 = (fArr6[5] * f18) + (fArr6[2] * f17) + fArr6[8];
                                        if (f19 > 1.0E-6f) {
                                            int i12 = i10;
                                            float f20 = (((fArr6[3] * f18) + (fArr6[z2 ? 1 : 0] * f17)) + fArr6[6]) / f19;
                                            float f21 = (fArr6[i12] * f18) + (fArr6[i4] * f17) + fArr6[7];
                                            int i13 = i11;
                                            float f22 = f21 / f19;
                                            if (Math.abs(f20) > Float.MAX_VALUE || Math.abs(f22) > Float.MAX_VALUE) {
                                                break loop2;
                                            }
                                            f15 = Math.min(f15, f20);
                                            f16 = Math.min(f16, f22);
                                            f14 = Math.max(f14, f20);
                                            f13 = Math.max(f13, f22);
                                            i11 = i13 + 1;
                                            i10 = i12;
                                        } else {
                                            break loop2;
                                        }
                                    }
                                    f12 = f13;
                                    f11 = f14;
                                    Ads_f9 = f15;
                                    f10 = f16;
                                    Ads_i8 = i4;
                                    it3 = it4;
                                    Ads_z = z2 ? 1 : 0;
                                }
                            }
                            Rq51cP rq51cP3 = wtAwY0nl.f6rOkeW;
                            float f23 = i2;
                            float f24 = 0.5f / f23;
                            float f25 = i3;
                            float f26 = 0.5f / f25;
                            if (fArr2 != null && fArr2[z2 ? 1 : 0] >= (-f24) && fArr2[i4] >= (-f26) && fArr2[i6] <= f24 + 1.0f && fArr2[3] <= f26 + 1.0f) {
                                return null;
                            }
                            boolean rj2oTU = Graphics_lc1.rj2oTU((ArrayList) xmVar.QVd7WzeM);
                            GLRender_MQETX f6rOkeW = this.ul9uLJUM.f6rOkeW(EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW, 0, wtAwY0nl.f6rOkeW, H6OWkXZ5h.VqSO4Lt("overscan|", BVWVeKmIb.RB9Whqf(nATouEU, ",", null, null, new jIrlR(i5), 30), rj2oTU ? ":bicubic" : ""), new uMpvMK2yQ(nATouEU, rj2oTU, i4));
                            if (f6rOkeW == null) {
                                return null;
                            }
                            ArrayList arrayList3 = (ArrayList) xmVar.AAWjF6fH;
                            float f27 = this.ezDzCv6.f6rOkeW.f6rOkeW;
                            float f28 = this.ezDzCv6.f6rOkeW.whjgU;
                            if (f27 <= TimelineKeyframeEngine.ezDzCv6 || f28 <= TimelineKeyframeEngine.ezDzCv6) {
                                f4 = f23;
                                fArr3 = fArr2;
                                fArr4 = new float[i6];
                                // fill-array-data instruction
                                fArr4[0] = 0.0f;
                                fArr4[1] = 0.0f;
                            } else {
                                float parseFloat = Float.parseFloat("0.12");
                                int size2 = arrayList3.size();
                                float f29 = 0.0f;
                                float f30 = 0.0f;
                                f4 = f23;
                                int i14 = z2 ? 1 : 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList3.get(i14);
                                    int i15 = i14 + 1;
                                    Xke4AdRM xke4AdRM2 = (Xke4AdRM) obj2;
                                    List list3 = EffectDef_X5eGk7w.f6rOkeW;
                                    float[] fArr7 = fArr2;
                                    f29 += LayerStyleManager.getEffectOverscanX(xke4AdRM2, f27, f28);
                                    f30 += LayerStyleManager.getEffectOverscanY(xke4AdRM2, f27, f28);
                                    String str4 = xke4AdRM2.f6rOkeW;
                                    Map map = xke4AdRM2.whjgU;
                                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str4);
                                    if (whjgU2 == null) {
                                        i7 = size2;
                                    } else {
                                        i7 = size2;
                                        String str5 = whjgU2.f6rOkeW;
                                        if (EffectDef_kpF3wsvz.efpUr(str5, "gaussian_blur")) {
                                            Float f31 = (Float) map.get("radius");
                                            if (f31 == null) {
                                                uPO8W l844Z = whjgU2.l844Z("radius");
                                                f31 = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
                                                if (f31 == null) {
                                                    UI_f7 = f2;
                                                    f8 = UI_f7;
                                                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UI_f7, f8, f3) * parseFloat;
                                                    f30 += j8bBm6Bc;
                                                    f29 = ((j8bBm6Bc * f28) / f27) + f29;
                                                }
                                            }
                                            UI_f7 = f31.floatValue();
                                            f8 = f2;
                                            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(UI_f7, f8, f3) * parseFloat;
                                            f30 += j8bBm6Bc2;
                                            f29 = ((j8bBm6Bc2 * f28) / f27) + f29;
                                        } else if (EffectDef_kpF3wsvz.efpUr(str5, "directional_blur")) {
                                            Float f32 = (Float) map.get("length");
                                            if (f32 == null) {
                                                uPO8W l844Z2 = whjgU2.l844Z("length");
                                                f32 = l844Z2 != null ? Float.valueOf(l844Z2.ezDzCv6) : null;
                                                if (f32 == null) {
                                                    f5 = TimelineKeyframeEngine.ezDzCv6;
                                                    f6 = TimelineKeyframeEngine.ezDzCv6;
                                                    if (f6 < f5) {
                                                        f6 = TimelineKeyframeEngine.ezDzCv6;
                                                    }
                                                    float f33 = 0.5f * f6;
                                                    f29 = (f33 / f27) + f29;
                                                    f30 = (f33 / f28) + f30;
                                                }
                                            }
                                            f6 = f32.floatValue();
                                            f5 = TimelineKeyframeEngine.ezDzCv6;
                                            if (f6 < f5) {
                                            }
                                            float f332 = 0.5f * f6;
                                            f29 = (f332 / f27) + f29;
                                            f30 = (f332 / f28) + f30;
                                        }
                                    }
                                    fArr2 = fArr7;
                                    i14 = i15;
                                    size2 = i7;
                                    f2 = TimelineKeyframeEngine.ezDzCv6;
                                    f3 = 1.0f;
                                }
                                fArr3 = fArr2;
                                fArr4 = new float[i6];
                                fArr4[z2 ? 1 : 0] = f29;
                                fArr4[1] = f30;
                            }
                            Rq51cP rq51cP4 = wtAwY0nl.f6rOkeW;
                            int min = Math.min(YjE2wtb2(), 4096);
                            if (i2 > 0 && i3 > 0 && min > 0) {
                                if (fArr3 == null) {
                                    fArr5 = new float[4];
                                    fArr5[z2 ? 1 : 0] = -3.5f;
                                    fArr5[1] = -3.5f;
                                    c = 2;
                                    fArr5[2] = 4.5f;
                                    fArr5[3] = 4.5f;
                                } else {
                                    c = 2;
                                    fArr5 = fArr3;
                                }
                                float f34 = fArr5[z2 ? 1 : 0];
                                float f35 = fArr4[z2 ? 1 : 0];
                                DataModel_yluye f6rOkeW2 = wtAwY0nl.f6rOkeW(f34 - f35, fArr5[c] + f35, i2);
                                if (f6rOkeW2 != null) {
                                    Object obj3 = f6rOkeW2.ADIKda;
                                    Object obj4 = f6rOkeW2.AAWjF6fH;
                                    float f36 = fArr5[1];
                                    float f37 = fArr4[1];
                                    DataModel_yluye f6rOkeW3 = wtAwY0nl.f6rOkeW(f36 - f37, fArr5[3] + f37, i3);
                                    if (f6rOkeW3 != null) {
                                        Object obj5 = f6rOkeW3.ADIKda;
                                        Object obj6 = f6rOkeW3.AAWjF6fH;
                                        Number number = (Number) obj4;
                                        Number number2 = (Number) obj3;
                                        float floatValue = number.floatValue() - number2.floatValue();
                                        Number number3 = (Number) obj6;
                                        Number number4 = (Number) obj5;
                                        float floatValue2 = number3.floatValue() - number4.floatValue();
                                        if (floatValue * floatValue2 <= 4.0f) {
                                            pow = 1.0f;
                                        } else {
                                            float ceil = (float) Math.ceil(ModelVideoImportPipeline.vm8bbaTX((float) Math.sqrt(4.0f / r10)) * (-2.0f));
                                            if (ceil < TimelineKeyframeEngine.ezDzCv6) {
                                                ceil = 0.0f;
                                            }
                                            pow = (float) Math.pow(2.0d, (-ceil) / 2.0f);
                                        }
                                        float f38 = floatValue * f4;
                                        float f39 = f38 * pow;
                                        float f40 = floatValue2 * f25;
                                        float f41 = f40 * pow;
                                        float max = Math.max(f39, f41);
                                        float f42 = min;
                                        if (max > f42) {
                                            pow *= f42 / max;
                                            f39 = f38 * pow;
                                            f41 = f40 * pow;
                                        }
                                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(pow == 1.0f ? ModelVideoImportPipeline.JYycKj(f39) : (int) Math.ceil(f39), 1, min);
                                        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(pow == 1.0f ? ModelVideoImportPipeline.JYycKj(f41) : (int) Math.ceil(f41), 1, min);
                                        float floatValue3 = number2.floatValue();
                                        float floatValue4 = number4.floatValue();
                                        float floatValue5 = number.floatValue();
                                        float floatValue6 = number3.floatValue();
                                        float[] fArr8 = new float[4];
                                        fArr8[z2 ? 1 : 0] = floatValue3;
                                        fArr8[1] = floatValue4;
                                        fArr8[2] = floatValue5;
                                        fArr8[3] = floatValue6;
                                        phzDg1d4w = new PhzDg1d4w(fArr8, Nz1TwXGk, Nz1TwXGk2);
                                        if (phzDg1d4w != null) {
                                            return null;
                                        }
                                        int LjzdkTaiR = LjzdkTaiR(phzDg1d4w.whjgU, phzDg1d4w.ezDzCv6, "overscan#a", z2);
                                        int LjzdkTaiR2 = LjzdkTaiR(phzDg1d4w.whjgU, phzDg1d4w.ezDzCv6, "overscan#Ads_b", z2);
                                        if (LjzdkTaiR == 0 || LjzdkTaiR2 == 0) {
                                            return null;
                                        }
                                        return new hYcqyvGd(i, (ArrayList) xmVar.AAWjF6fH, (ArrayList) xmVar.QVd7WzeM, nATouEU, f6rOkeW, phzDg1d4w, LjzdkTaiR, LjzdkTaiR2);
                                    }
                                }
                            }
                            phzDg1d4w = null;
                            if (phzDg1d4w != null) {
                            }
                        }
                    }
                }
            }
            xmVar = null;
            if (xmVar != null) {
            }
        }
        return null;
    }

    public final List nATouEU(ArrayList arrayList, float[] fArr, int i, int i2, Float f) {
        if (arrayList == null) {
            return null;
        }
        DataModel_yluye tGbU5au = tGbU5au();
        if (tGbU5au == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            dVdZJMa dvdzjma = (dVdZJMa) arrayList.get(i3);
            if (dvdzjma instanceof wZSTQrWb) {
                wZSTQrWb wzstqrwb = (wZSTQrWb) dvdzjma;
                ObpsH obpsH = wzstqrwb.f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(obpsH.f6rOkeW, "camera_shake")) {
                    Xke4AdRM xke4AdRM = wzstqrwb.whjgU;
                    dvdzjma = new wZSTQrWb(obpsH, xke4AdRM, M2b6zB(xke4AdRM, tGbU5au, fArr, i, i2, f));
                }
            }
            arrayList2.add(dvdzjma);
            i3 = i4;
        }
        return arrayList2;
    }

    public final int nRQYckxJL(int i, int i2, int i3, ynJCihk5 ynjcihk5, int i4) {
        ynjcihk5.getClass();
        GLRender_xEafzJ xeafzj = this.ul9uLJUM.rGxYDgGQl;
        if (xeafzj == null) {
            return i;
        }
        int i5 = xeafzj.whjgU;
        int i6 = xeafzj.ezDzCv6;
        if (i4 == 0 || i4 == i) {
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            int i7 = xuhrwx0hg.wDcZsq;
            i4 = i == i7 ? xuhrwx0hg.JDp16 : i7;
        }
        GLRender_iAknp iaknp = this.whjgU;
        GLRender_iAknp.wZgCypW(iaknp, i4);
        iaknp.getClass();
        GLES20.glViewport(0, 0, i2, i3);
        iaknp.getClass();
        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        iaknp.getClass();
        GLES20.glClear(16384);
        iaknp.getClass();
        GLES20.glDisable(3042);
        int Ads_i8 = xeafzj.f6rOkeW;
        iaknp.getClass();
        GLES20.glUseProgram(Ads_i8);
        iaknp.f6rOkeW(0);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i);
        int UI_i9 = xeafzj.ul9uLJUM;
        iaknp.getClass();
        GLES20.glUniform1i(UI_i9, 0);
        iaknp.VqSO4Lt(xeafzj.l844Z, 0, ynjcihk5.f6rOkeW);
        iaknp.VqSO4Lt(xeafzj.UgSSdblux, 0, ynjcihk5.whjgU);
        iaknp.getClass();
        GLES20.glUniform2f(xeafzj.HFMOOd6dn, i2, i3);
        int i10 = xeafzj.pCMOplmOO;
        float f = ynjcihk5.ul9uLJUM;
        iaknp.getClass();
        GLES20.glUniform1f(i10, f);
        int i11 = xeafzj.ADIKda;
        int i12 = ynjcihk5.ezDzCv6;
        iaknp.getClass();
        GLES20.glUniform1i(i11, i12);
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i5);
        GLRender_iAknp.whjgU(iaknp, i5, yd76zTXPk.f6rOkeW);
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i6);
        GLRender_iAknp.whjgU(iaknp, i6, yd76zTXPk.whjgU);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i5);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i6);
        iaknp.getClass();
        GLES20.glEnable(3042);
        return i4;
    }

    public final float nccOKIk2y(wrznDVW wrzndvw, long j, long j2) {
        wrzndvw.getClass();
        this.LyrUgTu = j2 >= 0;
        if (j2 >= 0) {
            j = j2;
        }
        return (j - wrzndvw.pCMOplmOO) / 1000.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0107, code lost:
    
        if (((java.lang.Boolean) r8.get(r15 - 1)).booleanValue() == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final UOvncf nxY6Wnl(int i, int i2, UI_ktUO5n5xH ktuo5n5xh) {
        GLRender_MQETX u7AVZt5;
        int i3;
        List<wrznDVW> list;
        P5Q6s p5Q6s;
        int i4;
        P5Q6s p5Q6s2;
        P5Q6s p5Q6s3;
        char c;
        float[] AAWjF6fH;
        P5Q6s p5Q6s4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        GLRender_MQETX mqetx;
        int i10;
        int i11;
        char c2;
        int i12;
        int i13;
        int i14;
        int i15;
        float[] QVd7WzeM;
        int i16;
        UI_ktUO5n5xH ktuo5n5xh2 = ktuo5n5xh;
        List list2 = (List) ktuo5n5xh2.AAWjF6fH;
        Map map = (Map) ktuo5n5xh2.QVd7WzeM;
        if (list2.isEmpty() || (u7AVZt5 = u7AVZt5(this, "depth_map#coverage", 0, (Rq51cP) this.nxY6Wnl.getValue())) == null) {
            return null;
        }
        int i17 = u7AVZt5.whjgU;
        int i18 = u7AVZt5.ezDzCv6;
        int LjzdkTaiR = LjzdkTaiR(i, i2, "depth_map#depthTex", false);
        int LjzdkTaiR2 = LjzdkTaiR(i, i2, "depth_map#depthTex2", false);
        int LjzdkTaiR3 = LjzdkTaiR(i, i2, "depth_map#depthScratch", false);
        if (LjzdkTaiR == 0 || LjzdkTaiR2 == 0 || LjzdkTaiR3 == 0) {
            return null;
        }
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3042);
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        GLRender_iAknp.ul9uLJUM(iaknp, xuhrwx0hg.wG8XtF);
        iaknp.getClass();
        GLES20.glViewport(0, 0, i, i2);
        iaknp.getClass();
        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        int[] iArr = {LjzdkTaiR2, LjzdkTaiR};
        float f = 0.0f;
        int i19 = 0;
        while (true) {
            i3 = LjzdkTaiR;
            if (i19 >= 2) {
                break;
            }
            GLRender_iAknp.wZgCypW(iaknp, iArr[i19]);
            iaknp.getClass();
            GLES20.glClear(16384);
            i19++;
            LjzdkTaiR = i3;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            list = list2;
            if (!it.hasNext()) {
                break;
            }
            boolean Ads_z = true;
            wrznDVW wrzndvw = (wrznDVW) it.next();
            Iterator it2 = it;
            if (!wrzndvw.ETXmI && !EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                Ads_z = false;
            }
            arrayList.add(Boolean.valueOf(Ads_z));
            it = it2;
            list2 = list;
        }
        int i20 = 1;
        int lastIndexOf = arrayList.lastIndexOf(Boolean.TRUE);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int DataModel_i21 = -1;
        int i22 = 0;
        while (true) {
            p5Q6s = P5Q6s.AAWjF6fH;
            i4 = i17;
            p5Q6s2 = P5Q6s.ADIKda;
            if (i22 >= size) {
                break;
            }
            boolean booleanValue = ((Boolean) arrayList.get(i22)).booleanValue();
            if (!booleanValue || i22 == 0) {
                i16 = size;
            } else {
                i16 = size;
            }
            DataModel_i21++;
            int i23 = DataModel_i21;
            if (booleanValue) {
                p5Q6s = p5Q6s2;
            } else if (lastIndexOf < 0) {
                p5Q6s = P5Q6s.ETXmI;
            } else if (i22 >= lastIndexOf) {
                p5Q6s = P5Q6s.QVd7WzeM;
            }
            arrayList2.add(new oObUA9j3E(p5Q6s, i23 % 256));
            i22++;
            lastIndexOf = lastIndexOf;
            i17 = i4;
            DataModel_i21 = i23;
            size = i16;
        }
        float[] fArr = {0.01f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        float[] fArr2 = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        int f6rOkeW = u7AVZt5.f6rOkeW("uPrev");
        int f6rOkeW2 = u7AVZt5.f6rOkeW("uLayerToLocal");
        int f6rOkeW3 = u7AVZt5.f6rOkeW("uDepthPlane");
        int f6rOkeW4 = u7AVZt5.f6rOkeW("uRun");
        int f6rOkeW5 = u7AVZt5.f6rOkeW("uKeepNearest");
        int i24 = f6rOkeW3;
        int f6rOkeW6 = u7AVZt5.f6rOkeW("uErase");
        float[] fArr3 = {Float.MAX_VALUE, -3.4028235E38f};
        int i25 = f6rOkeW2;
        int i26 = i3;
        int i27 = LjzdkTaiR2;
        int i28 = 0;
        boolean z2 = false;
        boolean z3 = false;
        for (wrznDVW wrzndvw2 : list) {
            int i29 = i28 + 1;
            int i30 = f6rOkeW;
            oObUA9j3E oobua9j3e = (oObUA9j3E) BVWVeKmIb.rhcemTaC(arrayList2, i28);
            if (oobua9j3e == null) {
                break;
            }
            ArrayList arrayList3 = arrayList2;
            P5Q6s p5Q6s5 = oobua9j3e.f6rOkeW;
            int i31 = p5Q6s5 == p5Q6s2 ? i20 : 0;
            int i32 = p5Q6s5 == p5Q6s ? i20 : 0;
            if (i32 == 0 || z3) {
                int ordinal = p5Q6s5.ordinal();
                if (ordinal != 0) {
                    p5Q6s3 = p5Q6s2;
                    c = 2;
                    AAWjF6fH = ordinal != 2 ? fArr2 : fArr;
                } else {
                    p5Q6s3 = p5Q6s2;
                    c = 2;
                    AAWjF6fH = AAWjF6fH(wrzndvw2, map);
                }
                float[] ETXmI = (AAWjF6fH[i20] == f && AAWjF6fH[c] == f) ? xuhRWx0Hg.xBmcM : xuhrwx0hg.ETXmI(wrzndvw2, map, (float[]) ktuo5n5xh2.ETXmI);
                p5Q6s4 = p5Q6s;
                float[] fArr4 = AAWjF6fH;
                if (ETXmI.length >= 22) {
                    GLRender_iAknp.ul9uLJUM(iaknp, xuhrwx0hg.wG8XtF);
                    GLRender_iAknp.wZgCypW(iaknp, LjzdkTaiR3);
                    iaknp.getClass();
                    GLES20.glViewport(0, 0, i, i2);
                    iaknp.getClass();
                    float f2 = f;
                    GLES20.glClearColor(f2, f2, f2, f2);
                    iaknp.getClass();
                    GLES20.glClear(16384);
                    iaknp.getClass();
                    if (glIsEnabled) {
                        GLES20.glEnable(3042);
                    } else {
                        GLES20.glDisable(3042);
                    }
                    ((dLG4I) ktuo5n5xh2.yzolvGg).invoke(wrzndvw2);
                    GLRender_iAknp.ul9uLJUM(iaknp, xuhrwx0hg.wG8XtF);
                    GLRender_iAknp.wZgCypW(iaknp, i27);
                    iaknp.getClass();
                    GLES20.glViewport(0, 0, i, i2);
                    iaknp.getClass();
                    GLES20.glDisable(3042);
                    int i33 = u7AVZt5.f6rOkeW;
                    iaknp.getClass();
                    GLES20.glUseProgram(i33);
                    int i34 = i20;
                    iaknp.f6rOkeW(i34);
                    iaknp.getClass();
                    GLES20.glBindTexture(3553, i26);
                    if (i30 >= 0) {
                        iaknp.getClass();
                        UI_i9 = i30;
                        GLES20.glUniform1i(UI_i9, i34);
                    } else {
                        UI_i9 = i30;
                    }
                    iaknp.f6rOkeW(0);
                    iaknp.getClass();
                    GLES20.glBindTexture(3553, LjzdkTaiR3);
                    int i35 = u7AVZt5.ul9uLJUM;
                    iaknp.getClass();
                    GLES20.glUniform1i(i35, 0);
                    if (i25 >= 0) {
                        iaknp.getClass();
                        mqetx = u7AVZt5;
                        i10 = i25;
                        i11 = i27;
                        c2 = 1;
                        GLES20.glUniformMatrix3fv(i10, 1, false, ETXmI, 4);
                    } else {
                        mqetx = u7AVZt5;
                        i10 = i25;
                        i11 = i27;
                        c2 = 1;
                    }
                    if (i24 >= 0) {
                        float f3 = fArr4[0];
                        float f4 = fArr4[c2];
                        float f5 = fArr4[2];
                        iaknp.getClass();
                        i12 = i24;
                        GLES20.glUniform3f(i12, f3, f4, f5);
                    } else {
                        i12 = i24;
                    }
                    if (f6rOkeW4 >= 0) {
                        iaknp.getClass();
                        i13 = f6rOkeW4;
                        GLES20.glUniform1f(i13, (oobua9j3e.whjgU & 255) / 255.0f);
                    } else {
                        i13 = f6rOkeW4;
                    }
                    if (f6rOkeW5 >= 0) {
                        float f6 = i31 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                        iaknp.getClass();
                        i14 = f6rOkeW5;
                        GLES20.glUniform1f(i14, f6);
                    } else {
                        i14 = f6rOkeW5;
                    }
                    if (f6rOkeW6 >= 0) {
                        float UI_f7 = i32 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                        iaknp.getClass();
                        i15 = f6rOkeW6;
                        GLES20.glUniform1f(i15, UI_f7);
                    } else {
                        i15 = f6rOkeW6;
                    }
                    iaknp.getClass();
                    GLES20.glEnableVertexAttribArray(i4);
                    int i36 = i10;
                    GLRender_iAknp.whjgU(iaknp, i4, yd76zTXPk.f6rOkeW);
                    iaknp.getClass();
                    GLES20.glEnableVertexAttribArray(i18);
                    GLRender_iAknp.whjgU(iaknp, i18, yd76zTXPk.whjgU);
                    iaknp.getClass();
                    int i37 = i13;
                    GLES20.glDrawArrays(5, 0, 4);
                    iaknp.getClass();
                    GLES20.glDisableVertexAttribArray(i4);
                    iaknp.getClass();
                    GLES20.glDisableVertexAttribArray(i18);
                    iaknp.f6rOkeW(1);
                    iaknp.getClass();
                    GLES20.glBindTexture(3553, 0);
                    iaknp.f6rOkeW(0);
                    iaknp.getClass();
                    GLES20.glBindTexture(3553, 0);
                    if (i31 == 0 || (QVd7WzeM = QVd7WzeM(wrzndvw2, map)) == null) {
                        int i38 = i14;
                        i27 = i26;
                        i26 = i11;
                        i25 = i36;
                        f6rOkeW4 = i37;
                        f6rOkeW5 = i38;
                        ktuo5n5xh2 = ktuo5n5xh;
                        f6rOkeW = UI_i9;
                        i24 = i12;
                        f6rOkeW6 = i15;
                        i28 = i29;
                        arrayList2 = arrayList3;
                        u7AVZt5 = mqetx;
                        p5Q6s2 = p5Q6s3;
                        p5Q6s = p5Q6s4;
                        f = TimelineKeyframeEngine.ezDzCv6;
                    } else {
                        float f8 = QVd7WzeM[0];
                        if (f8 < fArr3[0]) {
                            fArr3[0] = f8;
                        }
                        float Ads_f9 = QVd7WzeM[1];
                        if (Ads_f9 > fArr3[1]) {
                            fArr3[1] = Ads_f9;
                        }
                        int i39 = i14;
                        i27 = i26;
                        i26 = i11;
                        i25 = i36;
                        f6rOkeW4 = i37;
                        f6rOkeW5 = i39;
                        ktuo5n5xh2 = ktuo5n5xh;
                        f6rOkeW = UI_i9;
                        i24 = i12;
                        f6rOkeW6 = i15;
                        i28 = i29;
                        arrayList2 = arrayList3;
                        u7AVZt5 = mqetx;
                        p5Q6s2 = p5Q6s3;
                        p5Q6s = p5Q6s4;
                        f = TimelineKeyframeEngine.ezDzCv6;
                        z2 = true;
                    }
                    z3 = true;
                    i20 = 1;
                } else {
                    int i40 = i25;
                    i5 = i27;
                    i6 = f6rOkeW5;
                    i7 = f6rOkeW4;
                    Ads_i8 = i40;
                }
            } else {
                int i41 = i25;
                i5 = i27;
                i6 = f6rOkeW5;
                i7 = f6rOkeW4;
                Ads_i8 = i41;
                p5Q6s3 = p5Q6s2;
                p5Q6s4 = p5Q6s;
            }
            int i42 = i7;
            f6rOkeW5 = i6;
            i27 = i5;
            i25 = Ads_i8;
            f6rOkeW4 = i42;
            ktuo5n5xh2 = ktuo5n5xh;
            f6rOkeW = i30;
            i24 = i24;
            f6rOkeW6 = f6rOkeW6;
            i28 = i29;
            arrayList2 = arrayList3;
            u7AVZt5 = u7AVZt5;
            p5Q6s2 = p5Q6s3;
            p5Q6s = p5Q6s4;
            f = TimelineKeyframeEngine.ezDzCv6;
            i20 = 1;
        }
        iaknp.getClass();
        if (glIsEnabled) {
            GLES20.glEnable(3042);
        } else {
            GLES20.glDisable(3042);
        }
        GLRender_iAknp.ul9uLJUM(iaknp, xuhrwx0hg.wG8XtF);
        iaknp.getClass();
        GLES20.glViewport(0, 0, i, i2);
        iaknp.f6rOkeW(0);
        float[] fArr5 = z2 ? fArr3 : new float[]{1.0f, 1.0f};
        UOvncf uOvncf = new UOvncf();
        uOvncf.whjgU = i26;
        uOvncf.f6rOkeW = fArr5;
        return uOvncf;
    }

    public final void pCMOplmOO(int i, int i2, int i3, int i4) {
        int i5 = this.ezDzCv6.wG8XtF;
        GLRender_iAknp iaknp = this.whjgU;
        GLRender_iAknp.ul9uLJUM(iaknp, i5);
        GLRender_iAknp.wZgCypW(iaknp, i);
        iaknp.f6rOkeW(0);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i2);
        iaknp.HFMOOd6dn(0, 0, i3, i4);
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" Net_is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x081a A[Catch: all -> 0x080b, TRY_LEAVE, TryCatch #4 {all -> 0x080b, blocks: (B:148:0x07f0, B:153:0x0802, B:155:0x081a), top: B:147:0x07f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] qLct9R1Ik(java.util.List r55, java.util.List r56, defpackage.V0kqJS r57, int r58, int r59, int UI_r60, int r61, float[] r62, float[] r63, int r64, float[] r65, int r66) {
        /*
            Method dump skipped, instructions count: 2256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.GLRender_lntaN.qLct9R1Ik(java.util.List, java.util.List, V0kqJS, int, int, int, int, float[], float[], int, float[], int):float[]");
    }

    public final H2ruV rDKpR1(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan) {
        wrzndvw.getClass();
        guo9vfan.getClass();
        if (guo9vfan.rj2oTU == null) {
            guo9vfan = wG8XtF().pKfbhz1(wrzndvw, guo9vfan);
        }
        return guo9vfan.ul9uLJUM.whjgU();
    }

    public final aqA7R rj2oTU(wrznDVW wrzndvw, ObpsH obpsH, Map map, float f) {
        dLG4I dlg4i;
        boolean[] zArr;
        int i;
        int i2;
        if ((Math.round(rGxYDgGQl(map, obpsH, "emitterMotion", 1.0f)) != 0 && rGxYDgGQl(map, obpsH, "inheritVelocity", TimelineKeyframeEngine.ezDzCv6) <= TimelineKeyframeEngine.ezDzCv6) || (dlg4i = this.ezDzCv6.LyrUgTu) == null) {
            return null;
        }
        ObpsH obpsH2 = BP6Nf4N4.f6rOkeW;
        float j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(rGxYDgGQl(map, obpsH, "lifeRandom", TimelineKeyframeEngine.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, 1.0f) + 1.0f) * (rGxYDgGQl(map, obpsH, "life", 2000.0f) / 1000.0f) * 1.05f;
        if (j8bBm6Bc < 0.001f) {
            j8bBm6Bc = 0.001f;
        }
        float f2 = 0.016666668f;
        while (43.0f * f2 < j8bBm6Bc) {
            f2 *= 2.0f;
        }
        long floor = ((long) Math.floor((f - j8bBm6Bc) / f2)) - 1;
        if (this.lfEweIeJ != this.ezDzCv6.IexGxNR) {
            this.rDKpR1.clear();
            this.lfEweIeJ = this.ezDzCv6.IexGxNR;
        }
        HashMap hashMap = this.rDKpR1;
        String K9OlLG = H6OWkXZ5h.K9OlLG(wrzndvw.f6rOkeW, "#", Float.floatToRawIntBits(f2));
        Object obj = hashMap.get(K9OlLG);
        boolean Ads_z = true;
        Object obj2 = obj;
        if (obj == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(64, 0.75f, true);
            hashMap.put(K9OlLG, linkedHashMap);
            obj2 = linkedHashMap;
        }
        Map map2 = (Map) obj2;
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        float[] fArr = new float[Token.SETELEM_OP];
        boolean[] zArr2 = new boolean[48];
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 48; i4 < i5; i5 = 48) {
            long j = i4 + floor;
            boolean z2 = Ads_z;
            float[] fArr2 = (float[]) map2.get(Long.valueOf(j));
            if (fArr2 == null) {
                i = i3;
                i2 = 0;
                zArr = zArr2;
                long round = Math.round(j * f2 * 1000.0d) + wrzndvw.pCMOplmOO;
                if (round < 0) {
                    round = 0;
                }
                m9fuUr ezDzCv6 = dlg4i instanceof VFieuXckj ? ((VFieuXckj) dlg4i).ezDzCv6(round, wrzndvw.f6rOkeW) : (m9fuUr) ((Map) dlg4i.invoke(Long.valueOf(round))).get(wrzndvw.f6rOkeW);
                if (ezDzCv6 != null) {
                    float[] fArr3 = new float[3];
                    fArr3[0] = (f6rOkeW.whjgU() * ezDzCv6.HFMOOd6dn) + ezDzCv6.f6rOkeW;
                    fArr3[z2 ? 1 : 0] = (f6rOkeW.f6rOkeW() * ezDzCv6.pCMOplmOO) + ezDzCv6.whjgU;
                    fArr3[2] = ezDzCv6.ADIKda;
                    fArr2 = fArr3;
                } else {
                    fArr2 = vnhhF08tq;
                }
                map2.put(Long.valueOf(j), fArr2);
            } else {
                zArr = zArr2;
                i = i3;
                i2 = 0;
            }
            if (fArr2.length >= 3) {
                i3 = i < 0 ? i4 : i;
                zArr[i4] = z2;
                vgE25n5N.A05T2PMh(fArr2, fArr, i4 * 3, i2, 3);
            } else {
                i3 = i;
            }
            i4++;
            Ads_z = z2 ? 1 : 0;
            zArr2 = zArr;
        }
        boolean[] zArr3 = zArr2;
        int i6 = i3;
        if (i6 < 0) {
            return null;
        }
        int i7 = i6;
        for (int Ads_i8 = 0; Ads_i8 < 48; Ads_i8++) {
            if (zArr3[Ads_i8]) {
                i7 = Ads_i8;
            } else {
                int UI_i9 = i7 * 3;
                vgE25n5N.A05T2PMh(fArr, fArr, Ads_i8 * 3, UI_i9, UI_i9 + 3);
            }
        }
        while (map2.size() > 2048) {
            Iterator it = map2.keySet().iterator();
            it.next();
            it.remove();
        }
        return new aqA7R(floor * f2, f2, fArr);
    }

    public final DataModel_yluye tGbU5au() {
        DataModel_yluye yluyeVar;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        kcU0z kcu0z = xuhrwx0hg.j8bBm6Bc;
        if (kcu0z == null || this.LyrUgTu || xuhrwx0hg.Nz1TwXGk != 0 || !xuhrwx0hg.rj2oTU.containsKey(kcu0z.ul9uLJUM) || (yluyeVar = this.ezDzCv6.O6GpiiET) == null) {
            return null;
        }
        return new DataModel_yluye(Float.valueOf((((Number) yluyeVar.ADIKda).longValue() - kcu0z.whjgU) / 1000.0f), Float.valueOf((((Number) yluyeVar.AAWjF6fH).longValue() - kcu0z.whjgU) / 1000.0f));
    }

    public final V0kqJS udFZ2CUi(wrznDVW wrzndvw, List list, Map map, float[] fArr, List list2, long j, long j2, Map map2) {
        wrzndvw.getClass();
        map.getClass();
        fArr.getClass();
        list2.getClass();
        if (!l2o9aG.ul9uLJUM(list)) {
            return null;
        }
        long j3 = j2 >= 0 ? j2 : j;
        if (wrzndvw.ul9uLJUM instanceof uPkbNEF) {
            float f = this.ezDzCv6.f6rOkeW.f6rOkeW;
            float f2 = this.ezDzCv6.f6rOkeW.whjgU;
            awtYwvbE whjgU = whjgU(wrzndvw, map, fArr, NypfFTf(), iSrlW8ZYG.ADIKda);
            if (whjgU == null) {
                whjgU = new awtYwvbE(f / 2.0f, f2 / 2.0f);
            }
            return new V0kqJS(wrzndvw, f, f2, whjgU.f6rOkeW, whjgU.whjgU, TimelineKeyframeEngine.ezDzCv6, fArr, map, list2, j3, false, map2);
        }
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        if (f6rOkeW.whjgU() <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        return new V0kqJS(wrzndvw, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), f6rOkeW.whjgU() * m9fuur.HFMOOd6dn, f6rOkeW.f6rOkeW() * m9fuur.pCMOplmOO, wG8XtF().VlVBNV4cW(wrzndvw, (int) f6rOkeW.whjgU(), (int) f6rOkeW.f6rOkeW()), fArr, map, list2, j3, true, map2);
    }

    public final void ul9uLJUM(GLRender_MQETX mqetx, ObpsH obpsH, Xke4AdRM xke4AdRM, String str) {
        int f6rOkeW = mqetx.f6rOkeW("uSpectrum");
        if (f6rOkeW < 0) {
            return;
        }
        List list = xke4AdRM.ezDzCv6;
        if (list == null) {
            this.pCMOplmOO.jFnKp(null, lwH0w.ETXmI("audio series ", obpsH.f6rOkeW));
            this.ezDzCv6.kYyJL6z = true;
        }
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.f6rOkeW(6);
        HashMap hashMap = this.u7AVZt5;
        Object obj = hashMap.get(str);
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        if (obj == null) {
            obj = new cK7rb51(EffectDef_uz.VqSO4Lt(eif65dcy, 3553, 9728, 9728, 33071, 33071));
            hashMap.put(str, obj);
        }
        cK7rb51 ck7rb51 = (cK7rb51) obj;
        int i = ck7rb51.f6rOkeW;
        if (list == null && (list = ck7rb51.whjgU) == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        if (!EffectDef_kpF3wsvz.efpUr(ck7rb51.whjgU, list)) {
            EffectDef_uz.w1oFEcp8(eif65dcy, i, EffectDef_VVuLd.qLct9R1Ik(list));
            ck7rb51.whjgU = list;
        }
        iaknp.getClass();
        GLES20.glBindTexture(3553, i);
        iaknp.getClass();
        GLES20.glUniform1i(f6rOkeW, 6);
        iaknp.f6rOkeW(0);
    }

    public final float[] v1apS(List list, float[] fArr) {
        List rj2oTU = Timeline_vOY1MgJ.rj2oTU(list);
        if (rj2oTU.isEmpty()) {
            return null;
        }
        float f = this.ezDzCv6.f6rOkeW.f6rOkeW / this.ezDzCv6.f6rOkeW.whjgU;
        if (Math.abs(f) > Float.MAX_VALUE || f <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        float f2 = this.yzolvGg;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        Float vMWSEP5G = vgE25n5N.vMWSEP5G(22, fArr);
        float floatValue = vMWSEP5G != null ? vMWSEP5G.floatValue() : this.ezDzCv6.f6rOkeW.f6rOkeW;
        Float vMWSEP5G2 = vgE25n5N.vMWSEP5G(23, fArr);
        float[] YjE2wtb2 = Timeline_vOY1MgJ.YjE2wtb2(Timeline_vOY1MgJ.UhKhm3qDn(rj2oTU, f2, f, f3, f4, f5, f6, fArr, floatValue, vMWSEP5G2 != null ? vMWSEP5G2.floatValue() : this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.f6rOkeW.ezDzCv6, false), f);
        for (float UI_f7 : YjE2wtb2) {
            if (Math.abs(UI_f7) > Float.MAX_VALUE) {
                return null;
            }
        }
        return YjE2wtb2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x030b, code lost:
    
        if (UI_r6 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01a2, code lost:
    
        if (r9 < r10) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void vm8bbaTX(hYcqyvGd hycqyvgd, Xke4AdRM xke4AdRM, float[] fArr, int i, int i2, int i3, int i4, boolean Ads_z, Float f) {
        char c;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        float[] fArr2;
        Xke4AdRM xke4AdRM2;
        int UI_i9;
        String str;
        int i10;
        GLRender_iAknp iaknp;
        String str2;
        Map map;
        String str3;
        int i11;
        PhzDg1d4w phzDg1d4w;
        int i12;
        List list;
        int i13;
        int i14;
        int i15;
        float[] fArr3;
        ArrayList arrayList;
        int i16;
        int i17;
        int i18;
        GLRender_MQETX mqetx;
        int i19;
        boolean z2;
        int i20;
        Map map2;
        ObpsH obpsH;
        float floatValue;
        float floatValue2;
        GLRender_lntaN lntan = this;
        hYcqyvGd hycqyvgd2 = hycqyvgd;
        PhzDg1d4w phzDg1d4w2 = (PhzDg1d4w) hycqyvgd2.pCMOplmOO;
        float[] fArr4 = phzDg1d4w2.f6rOkeW;
        int DataModel_i21 = hycqyvgd2.ezDzCv6;
        int i22 = hycqyvgd2.whjgU;
        Rq51cP rq51cP = wtAwY0nl.f6rOkeW;
        fArr.getClass();
        int i23 = phzDg1d4w2.ezDzCv6;
        int i24 = phzDg1d4w2.whjgU;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        int length = copyOf.length;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (length < 4) {
            copyOf = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f};
            i5 = 2;
            i6 = 1;
            i7 = 0;
            c = 0;
        } else {
            copyOf[0] = 0.0f;
            copyOf[1] = 0.0f;
            copyOf[2] = 1.0f;
            copyOf[3] = 1.0f;
            c = 0;
            if (fArr.length >= 22) {
                i7 = 0;
                i6 = 1;
                float[] QVd7WzeM = EffectDef_kkE67MZZm.QVd7WzeM(vgE25n5N.oi1me3gJ(4, 13, fArr), phzDg1d4w2.whjgU());
                float f3 = 1.0f / (fArr4[2] - fArr4[0]);
                float f6rOkeW = 1.0f / phzDg1d4w2.f6rOkeW();
                i5 = 2;
                float f4 = fArr4[0];
                float[] QVd7WzeM2 = EffectDef_kkE67MZZm.QVd7WzeM(new float[]{f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW, TimelineKeyframeEngine.ezDzCv6, (-f4) / (fArr4[2] - f4), (-fArr4[1]) / phzDg1d4w2.f6rOkeW(), 1.0f}, vgE25n5N.oi1me3gJ(13, 22, fArr));
                vgE25n5N.vm8bbaTX(4, 12, QVd7WzeM, copyOf);
                vgE25n5N.vm8bbaTX(13, 12, QVd7WzeM2, copyOf);
            } else {
                i5 = 2;
                i6 = 1;
                i7 = 0;
            }
        }
        float f5 = fArr4[i5] - fArr4[i7];
        float f6rOkeW2 = phzDg1d4w2.f6rOkeW();
        float[] fArr5 = new float[i5];
        fArr5[i7] = f5;
        fArr5[i6] = f6rOkeW2;
        ArrayList arrayList2 = (ArrayList) hycqyvgd2.ul9uLJUM;
        int size = arrayList2.size();
        int i25 = DataModel_i21;
        int i26 = i22;
        int i27 = i23;
        int i28 = i24;
        int i29 = i7;
        int i30 = i29;
        while (true) {
            float[] fArr6 = fArr5;
            GLRender_iAknp iaknp2 = lntan.whjgU;
            if (i29 >= size) {
                float[] fArr7 = fArr4;
                int i31 = i26;
                int i32 = i27;
                GLRender_iAknp.wZgCypW(iaknp2, i3);
                iaknp2.getClass();
                GLES20.glViewport(0, 0, i, i2);
                iaknp2.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                iaknp2.getClass();
                GLES20.glClear(16384);
                iaknp2.getClass();
                GLES20.glDisable(3042);
                GLRender_MQETX mqetx2 = (GLRender_MQETX) hycqyvgd.HFMOOd6dn;
                ObpsH obpsH2 = EffectDef_X5eGk7w.HFMOOd6dn;
                ArrayList arrayList3 = (ArrayList) hycqyvgd.l844Z;
                int size2 = arrayList3.size();
                int i33 = 0;
                float f6 = 1.0f;
                while (i33 < size2) {
                    Object obj = arrayList3.get(i33);
                    i33++;
                    Xke4AdRM xke4AdRM3 = (Xke4AdRM) obj;
                    if (EffectDef_kpF3wsvz.efpUr(xke4AdRM3.f6rOkeW, "transform")) {
                        Float UI_f7 = (Float) xke4AdRM3.whjgU.get("opacity");
                        f6 = EffectDef_p54LN8d.j8bBm6Bc(UI_f7 != null ? UI_f7.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * f6;
                    }
                }
                LyrUgTu(this, mqetx2, obpsH2, xke4AdRM, i31, i28, i32, i, i2, fArr, 0, i31, 0, 0, 0, null, false, null, null, 1.0f - f6, (List) hycqyvgd.UgSSdblux, null, 0, false, f, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, fArr7, null, null, null, 0, null, false, -546048000, 15);
                iaknp2.getClass();
                GLES20.glEnable(3042);
                return;
            }
            Object obj2 = arrayList2.get(i29);
            int i34 = i29 + 1;
            int i35 = i30 + 1;
            if (i30 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            Xke4AdRM xke4AdRM4 = (Xke4AdRM) obj2;
            PhzDg1d4w phzDg1d4w3 = phzDg1d4w2;
            int i36 = hycqyvgd2.f6rOkeW + i30;
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            String str4 = xke4AdRM4.f6rOkeW;
            int i37 = i25;
            Map map3 = xke4AdRM4.whjgU;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str4);
            if (whjgU == null) {
                fArr2 = fArr4;
                Ads_i8 = i22;
            } else {
                int i38 = i27;
                String str5 = whjgU.f6rOkeW;
                float[] fArr8 = fArr4;
                List list3 = whjgU.l844Z;
                int i39 = (whjgU.wDcZsq || whjgU.lfEweIeJ) ? i6 : i7;
                int i40 = i26 == i22 ? i37 : i22;
                int i41 = i26;
                String str6 = "#";
                String QVd7WzeM3 = x81uH1X.QVd7WzeM(str5, "#", i36, "#overscan");
                int i42 = i22;
                int i43 = i38;
                int i44 = i28;
                int i45 = i7;
                int i46 = i41;
                for (Object obj3 : list3) {
                    int i47 = i45 + 1;
                    if (i45 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    int i48 = i43;
                    Rq51cP rq51cP2 = (Rq51cP) obj3;
                    float[] fArr9 = copyOf;
                    String str7 = rq51cP2.ul9uLJUM;
                    ArrayList arrayList4 = arrayList2;
                    boolean z3 = rq51cP2.ADIKda;
                    float f8 = rq51cP2.whjgU;
                    List list4 = rq51cP2.HFMOOd6dn;
                    float Ads_f9 = rq51cP2.l844Z;
                    if (str7 != null) {
                        Float f10 = (Float) map3.get(str7);
                        if (f10 != null) {
                            floatValue2 = f10.floatValue();
                        } else {
                            uPO8W l844Z = whjgU.l844Z(str7);
                            Float valueOf = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
                            floatValue2 = valueOf != null ? valueOf.floatValue() : f2;
                        }
                    }
                    if (!list4.isEmpty()) {
                        if (!list4.isEmpty()) {
                            Iterator it = list4.iterator();
                            while (it.hasNext()) {
                                Iterator it2 = it;
                                String str8 = (String) it.next();
                                Float f11 = (Float) map3.get(str8);
                                if (f11 != null) {
                                    floatValue = f11.floatValue();
                                } else {
                                    uPO8W l844Z2 = whjgU.l844Z(str8);
                                    Float valueOf2 = l844Z2 != null ? Float.valueOf(l844Z2.ezDzCv6) : null;
                                    floatValue = valueOf2 != null ? valueOf2.floatValue() : f2;
                                }
                                if (floatValue < Ads_f9) {
                                    it = it2;
                                }
                            }
                        }
                        xke4AdRM2 = xke4AdRM4;
                        UI_i9 = i36;
                        str = QVd7WzeM3;
                        i16 = i23;
                        i17 = i24;
                        i10 = size;
                        iaknp = iaknp2;
                        str2 = str6;
                        map = map3;
                        str3 = str5;
                        i11 = i37;
                        i18 = i6;
                        phzDg1d4w = phzDg1d4w3;
                        i12 = i42;
                        list = list3;
                        i13 = i41;
                        i14 = i46;
                        i15 = i44;
                        copyOf = fArr9;
                        fArr3 = fArr8;
                        i43 = i48;
                        arrayList = arrayList4;
                        obpsH = whjgU;
                        i40 = i40;
                        i46 = i14;
                        i44 = i15;
                        f2 = TimelineKeyframeEngine.ezDzCv6;
                        c = 0;
                        i7 = 0;
                        i42 = i12;
                        whjgU = obpsH;
                        i41 = i13;
                        i45 = i47;
                        list3 = list;
                        map3 = map;
                        str5 = str3;
                        i37 = i11;
                        str6 = str2;
                        i6 = i18;
                        size = i10;
                        QVd7WzeM3 = str;
                        i36 = UI_i9;
                        iaknp2 = iaknp;
                        fArr8 = fArr3;
                        phzDg1d4w3 = phzDg1d4w;
                        arrayList2 = arrayList;
                        i23 = i16;
                        i24 = i17;
                        xke4AdRM4 = xke4AdRM2;
                        lntan = this;
                    }
                    GLRender_MQETX u7AVZt5 = u7AVZt5(lntan, str5, i45, rq51cP2);
                    if (u7AVZt5 != null) {
                        int i49 = i24;
                        int max = Math.max(i6, Math.round(i24 * f8));
                        int i50 = i23;
                        int max2 = Math.max(1, Math.round(i23 * f8));
                        int kYyJL6z = i39 != 0 ? lntan.kYyJL6z(H6OWkXZ5h.K9OlLG(QVd7WzeM3, str6, i45), max, max2, rq51cP2) : i40;
                        if (kYyJL6z != 0) {
                            Integer num = rq51cP2.ezDzCv6;
                            if (num != null) {
                                Integer num2 = (i39 == 0 || num.intValue() >= i45) ? null : num;
                                if (num2 != null) {
                                    mqetx = u7AVZt5;
                                    GptDWXF64 gptDWXF64 = (GptDWXF64) lntan.rj2oTU.get(QVd7WzeM3 + str6 + num2.intValue());
                                    Integer valueOf3 = gptDWXF64 != null ? Integer.valueOf(gptDWXF64.f6rOkeW) : null;
                                    if (valueOf3 != null) {
                                        i19 = valueOf3.intValue();
                                        GLRender_iAknp.wZgCypW(iaknp2, kYyJL6z);
                                        iaknp2.getClass();
                                        int DataModel_i51 = i7;
                                        GLES20.glViewport(DataModel_i51, DataModel_i51, max, max2);
                                        iaknp2.getClass();
                                        float f12 = f2;
                                        GLES20.glClearColor(f12, f12, f12, f12);
                                        iaknp2.getClass();
                                        GLES20.glClear(16384);
                                        iaknp2.getClass();
                                        GLES20.glDisable(3042);
                                        if (z3) {
                                            iaknp2.getClass();
                                            GLES20.glDisable(3024);
                                        }
                                        Rq51cP rq51cP3 = wtAwY0nl.f6rOkeW;
                                        float f6rOkeW3 = phzDg1d4w3.f6rOkeW();
                                        map3.getClass();
                                        if (EffectDef_kpF3wsvz.efpUr(str5, "gaussian_blur")) {
                                            i20 = 1;
                                            z2 = false;
                                            if (i45 != list3.size() - 1 && f6rOkeW3 > TimelineKeyframeEngine.ezDzCv6) {
                                                Float f13 = (Float) map3.get("radius");
                                                if (f13 == null) {
                                                    uPO8W l844Z3 = whjgU.l844Z("radius");
                                                    f13 = l844Z3 != null ? Float.valueOf(l844Z3.ezDzCv6) : null;
                                                }
                                                map2 = H6OWkXZ5h.u7AVZt5("radius", Float.valueOf(f13.floatValue() / f6rOkeW3), map3);
                                                map = map3;
                                                str3 = str5;
                                                i11 = i37;
                                                i18 = i20;
                                                i10 = size;
                                                i13 = i41;
                                                str = QVd7WzeM3;
                                                UI_i9 = i36;
                                                iaknp = iaknp2;
                                                copyOf = fArr9;
                                                fArr3 = fArr8;
                                                phzDg1d4w = phzDg1d4w3;
                                                arrayList = arrayList4;
                                                i16 = i50;
                                                i17 = i49;
                                                xke4AdRM2 = xke4AdRM4;
                                                obpsH = whjgU;
                                                int UI_i52 = kYyJL6z;
                                                int i53 = i42;
                                                int i54 = i40;
                                                str2 = str6;
                                                list = list3;
                                                LyrUgTu(this, mqetx, obpsH, Xke4AdRM.f6rOkeW(xke4AdRM4, map2), i46, i44, i48, max, max2, copyOf, i19, i13, 0, 0, 0, null, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, H6OWkXZ5h.K9OlLG(str5, str6, i36), i4, Ads_z, f, null, TimelineKeyframeEngine.ezDzCv6, null, null, fArr6, null, null, null, null, 0, null, false, -284166144, 15);
                                                iaknp.getClass();
                                                GLES20.glEnable(3042);
                                                if (z3) {
                                                    iaknp.getClass();
                                                    GLES20.glEnable(3024);
                                                }
                                                i12 = i53;
                                                i40 = i39 != 0 ? i54 == i12 ? i11 : i12 : i54;
                                                i44 = max;
                                                i43 = max2;
                                                i46 = UI_i52;
                                                f2 = TimelineKeyframeEngine.ezDzCv6;
                                                c = 0;
                                                i7 = 0;
                                                i42 = i12;
                                                whjgU = obpsH;
                                                i41 = i13;
                                                i45 = i47;
                                                list3 = list;
                                                map3 = map;
                                                str5 = str3;
                                                i37 = i11;
                                                str6 = str2;
                                                i6 = i18;
                                                size = i10;
                                                QVd7WzeM3 = str;
                                                i36 = UI_i9;
                                                iaknp2 = iaknp;
                                                fArr8 = fArr3;
                                                phzDg1d4w3 = phzDg1d4w;
                                                arrayList2 = arrayList;
                                                i23 = i16;
                                                i24 = i17;
                                                xke4AdRM4 = xke4AdRM2;
                                                lntan = this;
                                            }
                                        } else {
                                            z2 = false;
                                            i20 = 1;
                                        }
                                        map2 = map3;
                                        map = map3;
                                        str3 = str5;
                                        i11 = i37;
                                        i18 = i20;
                                        i10 = size;
                                        i13 = i41;
                                        str = QVd7WzeM3;
                                        UI_i9 = i36;
                                        iaknp = iaknp2;
                                        copyOf = fArr9;
                                        fArr3 = fArr8;
                                        phzDg1d4w = phzDg1d4w3;
                                        arrayList = arrayList4;
                                        i16 = i50;
                                        i17 = i49;
                                        xke4AdRM2 = xke4AdRM4;
                                        obpsH = whjgU;
                                        int i522 = kYyJL6z;
                                        int i532 = i42;
                                        int i542 = i40;
                                        str2 = str6;
                                        list = list3;
                                        LyrUgTu(this, mqetx, obpsH, Xke4AdRM.f6rOkeW(xke4AdRM4, map2), i46, i44, i48, max, max2, copyOf, i19, i13, 0, 0, 0, null, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, H6OWkXZ5h.K9OlLG(str5, str6, i36), i4, Ads_z, f, null, TimelineKeyframeEngine.ezDzCv6, null, null, fArr6, null, null, null, null, 0, null, false, -284166144, 15);
                                        iaknp.getClass();
                                        GLES20.glEnable(3042);
                                        if (z3) {
                                        }
                                        i12 = i532;
                                        if (i39 != 0) {
                                        }
                                        i44 = max;
                                        i43 = max2;
                                        i46 = i522;
                                        f2 = TimelineKeyframeEngine.ezDzCv6;
                                        c = 0;
                                        i7 = 0;
                                        i42 = i12;
                                        whjgU = obpsH;
                                        i41 = i13;
                                        i45 = i47;
                                        list3 = list;
                                        map3 = map;
                                        str5 = str3;
                                        i37 = i11;
                                        str6 = str2;
                                        i6 = i18;
                                        size = i10;
                                        QVd7WzeM3 = str;
                                        i36 = UI_i9;
                                        iaknp2 = iaknp;
                                        fArr8 = fArr3;
                                        phzDg1d4w3 = phzDg1d4w;
                                        arrayList2 = arrayList;
                                        i23 = i16;
                                        i24 = i17;
                                        xke4AdRM4 = xke4AdRM2;
                                        lntan = this;
                                    }
                                    i19 = i7;
                                    GLRender_iAknp.wZgCypW(iaknp2, kYyJL6z);
                                    iaknp2.getClass();
                                    int i512 = i7;
                                    GLES20.glViewport(i512, i512, max, max2);
                                    iaknp2.getClass();
                                    float f122 = f2;
                                    GLES20.glClearColor(f122, f122, f122, f122);
                                    iaknp2.getClass();
                                    GLES20.glClear(16384);
                                    iaknp2.getClass();
                                    GLES20.glDisable(3042);
                                    if (z3) {
                                    }
                                    Rq51cP rq51cP32 = wtAwY0nl.f6rOkeW;
                                    float f6rOkeW32 = phzDg1d4w3.f6rOkeW();
                                    map3.getClass();
                                    if (EffectDef_kpF3wsvz.efpUr(str5, "gaussian_blur")) {
                                    }
                                    map2 = map3;
                                    map = map3;
                                    str3 = str5;
                                    i11 = i37;
                                    i18 = i20;
                                    i10 = size;
                                    i13 = i41;
                                    str = QVd7WzeM3;
                                    UI_i9 = i36;
                                    iaknp = iaknp2;
                                    copyOf = fArr9;
                                    fArr3 = fArr8;
                                    phzDg1d4w = phzDg1d4w3;
                                    arrayList = arrayList4;
                                    i16 = i50;
                                    i17 = i49;
                                    xke4AdRM2 = xke4AdRM4;
                                    obpsH = whjgU;
                                    int i5222 = kYyJL6z;
                                    int i5322 = i42;
                                    int i5422 = i40;
                                    str2 = str6;
                                    list = list3;
                                    LyrUgTu(this, mqetx, obpsH, Xke4AdRM.f6rOkeW(xke4AdRM4, map2), i46, i44, i48, max, max2, copyOf, i19, i13, 0, 0, 0, null, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, H6OWkXZ5h.K9OlLG(str5, str6, i36), i4, Ads_z, f, null, TimelineKeyframeEngine.ezDzCv6, null, null, fArr6, null, null, null, null, 0, null, false, -284166144, 15);
                                    iaknp.getClass();
                                    GLES20.glEnable(3042);
                                    if (z3) {
                                    }
                                    i12 = i5322;
                                    if (i39 != 0) {
                                    }
                                    i44 = max;
                                    i43 = max2;
                                    i46 = i5222;
                                    f2 = TimelineKeyframeEngine.ezDzCv6;
                                    c = 0;
                                    i7 = 0;
                                    i42 = i12;
                                    whjgU = obpsH;
                                    i41 = i13;
                                    i45 = i47;
                                    list3 = list;
                                    map3 = map;
                                    str5 = str3;
                                    i37 = i11;
                                    str6 = str2;
                                    i6 = i18;
                                    size = i10;
                                    QVd7WzeM3 = str;
                                    i36 = UI_i9;
                                    iaknp2 = iaknp;
                                    fArr8 = fArr3;
                                    phzDg1d4w3 = phzDg1d4w;
                                    arrayList2 = arrayList;
                                    i23 = i16;
                                    i24 = i17;
                                    xke4AdRM4 = xke4AdRM2;
                                    lntan = this;
                                }
                            }
                            mqetx = u7AVZt5;
                            i19 = i7;
                            GLRender_iAknp.wZgCypW(iaknp2, kYyJL6z);
                            iaknp2.getClass();
                            int i5122 = i7;
                            GLES20.glViewport(i5122, i5122, max, max2);
                            iaknp2.getClass();
                            float f1222 = f2;
                            GLES20.glClearColor(f1222, f1222, f1222, f1222);
                            iaknp2.getClass();
                            GLES20.glClear(16384);
                            iaknp2.getClass();
                            GLES20.glDisable(3042);
                            if (z3) {
                            }
                            Rq51cP rq51cP322 = wtAwY0nl.f6rOkeW;
                            float f6rOkeW322 = phzDg1d4w3.f6rOkeW();
                            map3.getClass();
                            if (EffectDef_kpF3wsvz.efpUr(str5, "gaussian_blur")) {
                            }
                            map2 = map3;
                            map = map3;
                            str3 = str5;
                            i11 = i37;
                            i18 = i20;
                            i10 = size;
                            i13 = i41;
                            str = QVd7WzeM3;
                            UI_i9 = i36;
                            iaknp = iaknp2;
                            copyOf = fArr9;
                            fArr3 = fArr8;
                            phzDg1d4w = phzDg1d4w3;
                            arrayList = arrayList4;
                            i16 = i50;
                            i17 = i49;
                            xke4AdRM2 = xke4AdRM4;
                            obpsH = whjgU;
                            int i52222 = kYyJL6z;
                            int i53222 = i42;
                            int i54222 = i40;
                            str2 = str6;
                            list = list3;
                            LyrUgTu(this, mqetx, obpsH, Xke4AdRM.f6rOkeW(xke4AdRM4, map2), i46, i44, i48, max, max2, copyOf, i19, i13, 0, 0, 0, null, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, H6OWkXZ5h.K9OlLG(str5, str6, i36), i4, Ads_z, f, null, TimelineKeyframeEngine.ezDzCv6, null, null, fArr6, null, null, null, null, 0, null, false, -284166144, 15);
                            iaknp.getClass();
                            GLES20.glEnable(3042);
                            if (z3) {
                            }
                            i12 = i53222;
                            if (i39 != 0) {
                            }
                            i44 = max;
                            i43 = max2;
                            i46 = i52222;
                            f2 = TimelineKeyframeEngine.ezDzCv6;
                            c = 0;
                            i7 = 0;
                            i42 = i12;
                            whjgU = obpsH;
                            i41 = i13;
                            i45 = i47;
                            list3 = list;
                            map3 = map;
                            str5 = str3;
                            i37 = i11;
                            str6 = str2;
                            i6 = i18;
                            size = i10;
                            QVd7WzeM3 = str;
                            i36 = UI_i9;
                            iaknp2 = iaknp;
                            fArr8 = fArr3;
                            phzDg1d4w3 = phzDg1d4w;
                            arrayList2 = arrayList;
                            i23 = i16;
                            i24 = i17;
                            xke4AdRM4 = xke4AdRM2;
                            lntan = this;
                        } else {
                            xke4AdRM2 = xke4AdRM4;
                            UI_i9 = i36;
                            str = QVd7WzeM3;
                            i10 = size;
                            iaknp = iaknp2;
                            str2 = str6;
                            map = map3;
                            str3 = str5;
                            i11 = i37;
                            phzDg1d4w = phzDg1d4w3;
                            i12 = i42;
                            list = list3;
                            i13 = i41;
                            i14 = i46;
                            i15 = i44;
                            copyOf = fArr9;
                            fArr3 = fArr8;
                            i43 = i48;
                            arrayList = arrayList4;
                            i16 = i50;
                            i17 = i49;
                            i18 = 1;
                            obpsH = whjgU;
                            i40 = i40;
                            i46 = i14;
                            i44 = i15;
                            f2 = TimelineKeyframeEngine.ezDzCv6;
                            c = 0;
                            i7 = 0;
                            i42 = i12;
                            whjgU = obpsH;
                            i41 = i13;
                            i45 = i47;
                            list3 = list;
                            map3 = map;
                            str5 = str3;
                            i37 = i11;
                            str6 = str2;
                            i6 = i18;
                            size = i10;
                            QVd7WzeM3 = str;
                            i36 = UI_i9;
                            iaknp2 = iaknp;
                            fArr8 = fArr3;
                            phzDg1d4w3 = phzDg1d4w;
                            arrayList2 = arrayList;
                            i23 = i16;
                            i24 = i17;
                            xke4AdRM4 = xke4AdRM2;
                            lntan = this;
                        }
                    }
                    xke4AdRM2 = xke4AdRM4;
                    UI_i9 = i36;
                    str = QVd7WzeM3;
                    i16 = i23;
                    i17 = i24;
                    i10 = size;
                    iaknp = iaknp2;
                    str2 = str6;
                    map = map3;
                    str3 = str5;
                    i11 = i37;
                    i18 = i6;
                    phzDg1d4w = phzDg1d4w3;
                    i12 = i42;
                    list = list3;
                    i13 = i41;
                    i14 = i46;
                    i15 = i44;
                    copyOf = fArr9;
                    fArr3 = fArr8;
                    i43 = i48;
                    arrayList = arrayList4;
                    obpsH = whjgU;
                    i40 = i40;
                    i46 = i14;
                    i44 = i15;
                    f2 = TimelineKeyframeEngine.ezDzCv6;
                    c = 0;
                    i7 = 0;
                    i42 = i12;
                    whjgU = obpsH;
                    i41 = i13;
                    i45 = i47;
                    list3 = list;
                    map3 = map;
                    str5 = str3;
                    i37 = i11;
                    str6 = str2;
                    i6 = i18;
                    size = i10;
                    QVd7WzeM3 = str;
                    i36 = UI_i9;
                    iaknp2 = iaknp;
                    fArr8 = fArr3;
                    phzDg1d4w3 = phzDg1d4w;
                    arrayList2 = arrayList;
                    i23 = i16;
                    i24 = i17;
                    xke4AdRM4 = xke4AdRM2;
                    lntan = this;
                }
                Ads_i8 = i42;
                i28 = i44;
                fArr2 = fArr8;
                i26 = i46;
                i27 = i43;
            }
            int i55 = i37;
            hycqyvgd2 = hycqyvgd;
            i22 = Ads_i8;
            fArr5 = fArr6;
            i29 = i34;
            i30 = i35;
            i25 = i55;
            i6 = i6;
            size = size;
            fArr4 = fArr2;
            phzDg1d4w2 = phzDg1d4w3;
            arrayList2 = arrayList2;
            i23 = i23;
            i24 = i24;
            f2 = TimelineKeyframeEngine.ezDzCv6;
            c = 0;
            i7 = 0;
            lntan = this;
        }
    }

    public final float[] vnhhF08tq(String str, V0kqJS v0kqJS, NAQmzX nAQmzX) {
        Object obj;
        GLRender_lntaN lntan;
        float[] fArr;
        float[] fArr2;
        float min;
        NAQmzX nAQmzX2 = nAQmzX;
        float f = nAQmzX2.whjgU;
        float f2 = nAQmzX2.f6rOkeW;
        List list = v0kqJS.ADIKda;
        Map map = v0kqJS.pCMOplmOO;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        if (wrzndvw == null) {
            return null;
        }
        m9fuUr m9fuur = wrzndvw.l844Z;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        float f3 = f2 / 2.0f;
        float f4 = f / 2.0f;
        boolean Ads_z = bR5hKZl9 instanceof WqvhZ9;
        if (Ads_z) {
            List list2 = v0kqJS.ADIKda;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).AAWjF6fH, str)) {
                    arrayList.add(obj2);
                }
            }
            fArr2 = wG8XtF().y5Wb1RRUB(new lfRFENUDn(arrayList), v0kqJS.pCMOplmOO, v0kqJS.ADIKda, LQieKsISC.ADIKda, false);
            lntan = this;
            fArr = null;
        } else if (bR5hKZl9 instanceof uPkbNEF) {
            PoseTrack_gUo9vfan pKfbhz1 = wG8XtF().pKfbhz1(wrzndvw, ((uPkbNEF) bR5hKZl9).f6rOkeW);
            m9fuUr m9fuur2 = (m9fuUr) map.get(str);
            if (m9fuur2 == null) {
                m9fuur2 = m9fuur;
            }
            lntan = this;
            fArr = null;
            fArr2 = EffectDef_AzTh91e.ETXmI(pKfbhz1, m9fuur2, f2, f, lntan.ezDzCv6.whjgU);
        } else {
            lntan = this;
            fArr = null;
            fArr2 = null;
        }
        if (fArr2 != null) {
            return new float[]{fArr2[0] + f3, fArr2[1] + f4, fArr2[2] + f3, fArr2[3] + f4};
        }
        if (Ads_z || (bR5hKZl9 instanceof uPkbNEF)) {
            return fArr;
        }
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        float whjgU = f6rOkeW.whjgU();
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (whjgU <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) {
            return fArr;
        }
        m9fuUr m9fuur3 = (m9fuUr) map.get(str);
        if (m9fuur3 != null) {
            m9fuur = m9fuur3;
        }
        float f6 = -3.4028235E38f;
        float UI_f7 = Float.MAX_VALUE;
        float f8 = -3.4028235E38f;
        float Ads_f9 = Float.MAX_VALUE;
        int i = 0;
        boolean z2 = false;
        while (i < 4) {
            float whjgU2 = i % 2 == 0 ? f5 : f6rOkeW.whjgU();
            float f6rOkeW2 = i < 2 ? f5 : f6rOkeW.f6rOkeW();
            int i2 = i;
            GLRender_lntaN lntan2 = lntan;
            float f10 = UI_f7;
            float f11 = Ads_f9;
            wrznDVW wrzndvw2 = wrzndvw;
            awtYwvbE JDp16 = lntan2.JDp16(wrzndvw2, m9fuur, whjgU2, f6rOkeW2, v0kqJS.HFMOOd6dn, nAQmzX2);
            if (JDp16 == null) {
                min = f11;
                UI_f7 = f10;
            } else {
                float f12 = JDp16.whjgU;
                float f13 = JDp16.f6rOkeW;
                float min2 = Math.min(f10, f13);
                f6 = Math.max(f6, f13);
                min = Math.min(f11, f12);
                f8 = Math.max(f8, f12);
                UI_f7 = min2;
                z2 = true;
            }
            wrzndvw = wrzndvw2;
            Ads_f9 = min;
            i = i2 + 1;
            lntan = this;
            nAQmzX2 = nAQmzX;
            f5 = TimelineKeyframeEngine.ezDzCv6;
        }
        return z2 ? new float[]{UI_f7, Ads_f9, f6, f8} : fArr;
    }

    public final UablnT w1oFEcp8(V0kqJS v0kqJS, float[] fArr, NAQmzX nAQmzX) {
        return new UablnT(this.yzolvGg, this.K9OlLG, this.ezDzCv6.f6rOkeW.ezDzCv6, v0kqJS.whjgU, v0kqJS.ezDzCv6, v0kqJS.ul9uLJUM, v0kqJS.l844Z, fArr, nAQmzX, new x51Uo(v0kqJS, this, nAQmzX), new x51Uo(this, v0kqJS, nAQmzX, 1), new UI_vCrHxP(this, v0kqJS, fArr, nAQmzX, 21), new x51Uo(this, v0kqJS, nAQmzX, 2));
    }

    public final GLRender_JSgGb7 wG8XtF() {
        GLRender_JSgGb7 jSgGb7 = this.QVd7WzeM;
        if (jSgGb7 != null) {
            return jSgGb7;
        }
        EffectDef_kpF3wsvz.IlzY9q("layerHost");
        throw null;
    }

    public final awtYwvbE whjgU(wrznDVW wrzndvw, Map map, float[] fArr, NAQmzX nAQmzX, List list) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        String str = wrzndvw.f6rOkeW;
        if (!(bR5hKZl9 instanceof WqvhZ9)) {
            m9fuUr m9fuur = (m9fuUr) map.get(str);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            m9fuUr m9fuur2 = m9fuur;
            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
            return JDp16(wrzndvw, m9fuur2, f6rOkeW.whjgU() * m9fuur2.HFMOOd6dn, f6rOkeW.f6rOkeW() * m9fuur2.pCMOplmOO, fArr, nAQmzX);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                arrayList.add(obj);
            }
        }
        float[] y5Wb1RRUB = wG8XtF().y5Wb1RRUB(new lfRFENUDn(arrayList), map, list, LQieKsISC.ADIKda, false);
        if (y5Wb1RRUB == null) {
            return null;
        }
        return new awtYwvbE((nAQmzX.f6rOkeW / 2.0f) + ((y5Wb1RRUB[0] + y5Wb1RRUB[2]) / 2.0f), (nAQmzX.whjgU / 2.0f) + ((y5Wb1RRUB[1] + y5Wb1RRUB[3]) / 2.0f));
    }

    public final void yzolvGg(wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4, long j3, int i) {
        wrzndvw.getClass();
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        o4BJX o4bjx = xuhrwx0hg.efpUr;
        xuhrwx0hg.efpUr = null;
        try {
            String str = wrzndvw.f6rOkeW;
            m9fuUr m9fuur = (m9fuUr) map.get(str);
            if (m9fuur == null) {
                m9fuur = wrzndvw.l844Z;
            }
            Map rinpGNjq6 = P70L5.rinpGNjq6(map, new DataModel_yluye(str, m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015)));
            if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                wG8XtF().A05T2PMh(j, j2, wrzndvw, list, rinpGNjq6, map2, map3, map4);
            } else {
                wG8XtF().w1oFEcp8(i, j, j3, wrzndvw, null, null, rinpGNjq6, fArr);
            }
            xuhrwx0hg.efpUr = o4bjx;
        } catch (Throwable th) {
            xuhrwx0hg.efpUr = o4bjx;
            throw th;
        }
    }
}
