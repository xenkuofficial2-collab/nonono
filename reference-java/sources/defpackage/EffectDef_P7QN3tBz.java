package defpackage;

import android.content.Context;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_P7QN3tBz {
    public static PKZt48 LjzdkTaiR;
    public static PKZt48 O6GpiiET;
    public static PKZt48 kYyJL6z;
    public static PKZt48 nccOKIk2y;
    public static PKZt48 u7AVZt5;
    public static PKZt48 v1apS;
    public static final YWZ9qI f6rOkeW = new YWZ9qI(Float.POSITIVE_INFINITY);
    public static final nHIu5uD whjgU = new nHIu5uD(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final QIhLCxPx ezDzCv6 = new QIhLCxPx(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ACebvxC9 ul9uLJUM = new ACebvxC9(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final YWZ9qI l844Z = new YWZ9qI(Float.NEGATIVE_INFINITY);
    public static final nHIu5uD UgSSdblux = new nHIu5uD(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final QIhLCxPx HFMOOd6dn = new QIhLCxPx(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ACebvxC9 pCMOplmOO = new ACebvxC9(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final Object ADIKda = new Object();
    public static final fwbU16SnD AAWjF6fH = new fwbU16SnD(1);
    public static final BiPF2Kn QVd7WzeM = new BiPF2Kn(1);
    public static final Graphics_gYOzq72AO ETXmI = new Graphics_gYOzq72AO(8);
    public static final int[] yzolvGg = {1, 2, 3, 6};
    public static final int[] LyrUgTu = {48000, 44100, 32000};
    public static final int[] wZgCypW = {24000, 22050, 16000};
    public static final int[] K9OlLG = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] VqSO4Lt = {32, 40, 48, 56, 64, 80, 96, Token.DOT, Token.CATCH, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] qLct9R1Ik = {69, 87, Token.ASSIGN_MOD, Token.WHILE, Token.JSR, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final MLInfer_p40 rj2oTU = new MLInfer_p40(13);
    public static final ak0 rGxYDgGQl = new ak0(19);

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if (r3 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int AAWjF6fH(ArrayList arrayList, int i, float[] fArr, rQxAQQ rqxaqq, float[] fArr2, float[] fArr3, float[] fArr4, float f, float f2) {
        H2ruV QVd7WzeM2;
        H2ruV ETXmI2 = ETXmI(i, fArr2);
        if (fArr3 != null) {
            int i2 = i * 3;
            QVd7WzeM2 = QVd7WzeM(fArr3[i2], fArr3[i2 + 1], fArr3[i2 + 2]);
        }
        int i3 = i * 3;
        QVd7WzeM2 = QVd7WzeM(fArr4[i3], fArr4[i3 + 1], fArr4[i3 + 2]);
        if (QVd7WzeM2 == null) {
            QVd7WzeM2 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        }
        arrayList.add(new bLo1z0(ETXmI2, QVd7WzeM2, null, f, f2, fArr != null ? fArr[i * 4] : 1.0f, fArr != null ? fArr[(i * 4) + 1] : 1.0f, fArr != null ? fArr[(i * 4) + 2] : 1.0f, fArr != null ? fArr[(i * 4) + 3] : 1.0f, null, 15372));
        rQxAQQ.f6rOkeW(arrayList.size(), rqxaqq.ezDzCv6, "vertices");
        return arrayList.size() - 1;
    }

    public static hzOIza ADIKda(lSDO98 lsdo98) {
        int i = lsdo98.f6rOkeW;
        int i2 = lsdo98.whjgU;
        byte[] bArr = lsdo98.ezDzCv6;
        int min = Math.min(48, i);
        boolean Ads_z = true;
        int max = Math.max(1, Math.min(i2, (((i2 * 48) + i) - 1) / i));
        int i3 = min * max;
        int i4 = i3 * 3;
        float[] fArr = new float[i4];
        int i5 = 0;
        while (true) {
            int i6 = 4;
            if (i5 >= max) {
                break;
            }
            boolean z2 = Ads_z;
            int i7 = 0;
            while (i7 < min) {
                int Ads_i8 = (i7 * i) / min;
                int UI_i9 = i7 + 1;
                int max2 = Math.max(Ads_i8 + 1, (UI_i9 * i) / min);
                int i10 = (i5 * i2) / max;
                int max3 = Math.max(i10 + 1, ((i5 + 1) * i2) / max);
                int i11 = i10;
                float f = TimelineKeyframeEngine.ezDzCv6;
                float f2 = TimelineKeyframeEngine.ezDzCv6;
                float f3 = TimelineKeyframeEngine.ezDzCv6;
                while (i11 < max3) {
                    int i12 = max3;
                    int i13 = Ads_i8;
                    while (i13 < max2) {
                        int ul9uLJUM2 = lwH0w.ul9uLJUM(i11, i, i13, i6);
                        f += bArr[ul9uLJUM2] & 255;
                        f2 += bArr[ul9uLJUM2 + 1] & 255;
                        f3 += bArr[ul9uLJUM2 + 2] & 255;
                        i13++;
                        i6 = i6;
                        max2 = max2;
                    }
                    i11++;
                    max3 = i12;
                }
                float f4 = (max3 - i10) * (max2 - Ads_i8);
                int ul9uLJUM3 = lwH0w.ul9uLJUM(i5, min, i7, 3);
                fArr[ul9uLJUM3] = f / f4;
                fArr[ul9uLJUM3 + 1] = f2 / f4;
                fArr[ul9uLJUM3 + 2] = f3 / f4;
                i7 = UI_i9;
            }
            i5++;
            Ads_z = z2;
        }
        int i14 = 0;
        while (true) {
            int i15 = 2;
            int i16 = 3;
            if (i14 >= 3) {
                break;
            }
            float[] copyOf = Arrays.copyOf(fArr, i4);
            int i17 = 0;
            while (i17 < max) {
                int i18 = 0;
                while (i18 < min) {
                    int i19 = 0;
                    while (i19 < i16) {
                        int i20 = i15;
                        float f5 = TimelineKeyframeEngine.ezDzCv6;
                        int DataModel_i21 = -1;
                        while (DataModel_i21 < i20) {
                            int i22 = i14;
                            int i23 = -1;
                            while (i23 < i20) {
                                f5 += copyOf[(((EffectDef_p54LN8d.Nz1TwXGk(i17 + DataModel_i21, 0, max - 1) * min) + EffectDef_p54LN8d.Nz1TwXGk(i18 + i23, 0, min - 1)) * 3) + i19];
                                i23++;
                                i4 = i4;
                                i20 = 2;
                            }
                            DataModel_i21++;
                            i14 = i22;
                            i20 = 2;
                        }
                        fArr[(((i17 * min) + i18) * 3) + i19] = f5 / 9.0f;
                        i19++;
                        i14 = i14;
                        i4 = i4;
                        i16 = 3;
                        i15 = 2;
                    }
                    i18++;
                    i16 = 3;
                    i15 = 2;
                }
                i17++;
                i16 = 3;
                i15 = 2;
            }
            i14++;
        }
        float f6 = TimelineKeyframeEngine.ezDzCv6;
        float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
        float f8 = TimelineKeyframeEngine.ezDzCv6;
        for (int i24 = 0; i24 < i3; i24++) {
            int i25 = i24 * 3;
            f6 += fArr[i25];
            UI_f7 += fArr[i25 + 1];
            f8 += fArr[i25 + 2];
        }
        float Ads_f9 = i3;
        int i26 = i * i2;
        byte[] bArr2 = new byte[i26 * 8];
        vgE25n5N.UhKhm3qDn(0, 0, i26 * 4, bArr, bArr2);
        for (int i27 = 0; i27 < i26; i27++) {
            bArr2[(i27 * 4) + 3] = -1;
        }
        int i28 = 0;
        while (i28 < i2) {
            float f10 = 0.5f;
            int i29 = max - 1;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((((i28 + 0.5f) * max) / i2) - 0.5f, TimelineKeyframeEngine.ezDzCv6, i29);
            int i30 = (int) j8bBm6Bc;
            int min2 = Math.min(i30 + 1, i29);
            float f11 = j8bBm6Bc - i30;
            int i31 = 0;
            while (i31 < i) {
                float f12 = f10;
                int i32 = i28;
                int i33 = min - 1;
                int i34 = i;
                int i35 = i2;
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc((((i31 + f12) * min) / i) - f12, TimelineKeyframeEngine.ezDzCv6, i33);
                int i36 = (int) j8bBm6Bc2;
                int min3 = Math.min(i36 + 1, i33);
                float f13 = j8bBm6Bc2 - i36;
                int i37 = (((i35 + i32) * i34) + i31) * 4;
                int i38 = 0;
                while (i38 < 3) {
                    int i39 = min;
                    int i40 = i30 * i39;
                    float f14 = 1.0f - f13;
                    float f15 = (fArr[x81uH1X.u7AVZt5(i40, min3, 3, i38)] * f13) + (fArr[x81uH1X.u7AVZt5(i40, i36, 3, i38)] * f14);
                    int i41 = min2 * i39;
                    bArr2[i37 + i38] = (byte) EffectDef_p54LN8d.Nz1TwXGk((int) x81uH1X.kYyJL6z((fArr[x81uH1X.u7AVZt5(i41, min3, 3, i38)] * f13) + (fArr[x81uH1X.u7AVZt5(i41, i36, 3, i38)] * f14), f11, (1.0f - f11) * f15, f12), 0, 255);
                    i38++;
                    min = i39;
                    min3 = min3;
                    f12 = 0.5f;
                }
                bArr2[i37 + 3] = -1;
                i31++;
                i28 = i32;
                i = i34;
                i2 = i35;
                min = min;
                f10 = 0.5f;
            }
            i28++;
            i = i;
            min = min;
        }
        return new hzOIza(i, i2 * 2, bArr2, (f6 / Ads_f9) / 255.0f, (UI_f7 / Ads_f9) / 255.0f, (f8 / Ads_f9) / 255.0f);
    }

    public static final Object BeCsUfuE(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static boolean DeqBrqJkz(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        if (guo9vfan.O6GpiiET != null && jFnKp(guo9vfan)) {
            return true;
        }
        if (!EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
            return false;
        }
        Integer num = guo9vfan.qLct9R1Ik.f6rOkeW;
        Object obj = null;
        if (num != null) {
            int intValue = num.intValue();
            Iterator it = guo9vfan.VqSO4Lt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((R7ZJN) next).f6rOkeW == intValue) {
                    obj = next;
                    break;
                }
            }
            obj = (R7ZJN) obj;
        }
        return obj != null || jFnKp(guo9vfan);
    }

    public static final H2ruV ETXmI(int i, float[] fArr) {
        int i2 = i * 3;
        return new H2ruV(fArr[i2], fArr[i2 + 1], fArr[i2 + 2]);
    }

    public static final void HFMOOd6dn(String str, boolean Ads_z, EZ7ef eZ7ef, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        EZ7ef eZ7ef2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        eZ7ef.getClass();
        a9wpCYS2.tGbU5au(-2029997470);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            eZ7ef2 = eZ7ef;
            i2 |= a9wpCYS2.ADIKda(eZ7ef2) ? 256 : Token.CATCH;
        } else {
            eZ7ef2 = eZ7ef;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean z2 = (i2 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (z2 || NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 JDp16 = Timeline_lEaEuxc.JDp16();
            String vc6Poe = clntcv2m.vc6Poe();
            long j = str != null ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl;
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            int i3 = 25;
            if (HFMOOd6dn2 || NypfFTf3 == obj) {
                NypfFTf3 = new Timeline_puc7ir8(bcoboemnl2, bcoboemnl, i3);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            EffectDef_p54LN8d.ezDzCv6(JDp16, vc6Poe, Ads_z, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf3, a9wpCYS2, (i2 << 3) & 896, 16);
            boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf4 == obj) {
                NypfFTf4 = new UeIFbT8(bcoboemnl, i3);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf4, MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, kw71SC.whjgU(10.0f)), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(1356323277, new Graphics_aQLJ5IA(eZ7ef2, bcoboemnl, str, bcoboemnl2, clntcv2m), a9wpCYS2), a9wpCYS, 0, 2040);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new m6YU1MpE(i, 2, str, eZ7ef, Ads_z);
        }
    }

    public static long HyZdy(int i) {
        long j = 1;
        for (int i2 = 0; i2 < i; i2++) {
            j *= 10;
        }
        return j;
    }

    public static URTwCe9Pt IexGxNR(qXZ6b qxz6b, URTwCe9Pt uRTwCe9Pt) {
        uRTwCe9Pt.getClass();
        return uRTwCe9Pt == eNIMli.ADIKda ? qxz6b : (URTwCe9Pt) uRTwCe9Pt.AAWjF6fH(new EffectDef_XjXER(15), qxz6b);
    }

    public static final float[] JDp16(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        fArr3[0] = (f4 * f5) + (f2 * f3) + f;
        float f6 = fArr[1];
        float UI_f7 = fArr2[0];
        float f8 = fArr[4];
        float Ads_f9 = fArr[7];
        float f10 = Ads_f9 * f5;
        fArr3[1] = f10 + (f3 * f8) + (f6 * UI_f7);
        float f11 = fArr[2] * UI_f7;
        float f12 = fArr[5];
        float f13 = (fArr2[1] * f12) + f11;
        float f14 = fArr[8];
        fArr3[2] = (f5 * f14) + f13;
        float f15 = fArr[0];
        float f16 = fArr2[3] * f15;
        float f17 = fArr2[4];
        float f18 = (f2 * f17) + f16;
        float f19 = fArr2[5];
        fArr3[3] = (f4 * f19) + f18;
        float f20 = fArr[1];
        float f21 = fArr2[3];
        float f22 = f8 * f17;
        fArr3[4] = (Ads_f9 * f19) + f22 + (f20 * f21);
        float f23 = fArr[2];
        float f24 = f19 * f14;
        fArr3[5] = f24 + (f12 * fArr2[4]) + (f21 * f23);
        float f25 = f15 * fArr2[6];
        float f26 = fArr[3];
        float f27 = fArr2[7];
        float f28 = (f26 * f27) + f25;
        float f29 = fArr2[8];
        fArr3[6] = (f4 * f29) + f28;
        float f30 = fArr2[6];
        float f31 = Ads_f9 * f29;
        fArr3[7] = f31 + (fArr[4] * f27) + (f20 * f30);
        float f32 = f14 * f29;
        fArr3[8] = f32 + (fArr[5] * fArr2[7]) + (f23 * f30);
        return fArr3;
    }

    public static FUSQDn K9OlLG(String str, String str2) {
        mwBAfJ mwbafj = new mwBAfJ(str, str2);
        GLRender_LGOwEirfL whjgU2 = FUSQDn.whjgU(mwBAfJ.class);
        whjgU2.AAWjF6fH = 1;
        whjgU2.wZgCypW = new yFuKzuWZ(0, mwbafj);
        return whjgU2.ezDzCv6();
    }

    public static qXZ6b LjzdkTaiR(qXZ6b qxz6b, uv2HvE uv2hve) {
        uv2hve.getClass();
        if (EffectDef_kpF3wsvz.efpUr(qxz6b.getKey(), uv2hve)) {
            return qxz6b;
        }
        return null;
    }

    public static final float[] LyrUgTu(float[] fArr, float[] fArr2, float[] fArr3) {
        rDKpR1(fArr, fArr2);
        rDKpR1(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] wG8XtF = wG8XtF(fArr);
        float f = fArr4[0];
        float f2 = fArr[0] * f;
        float f3 = fArr4[1];
        float f4 = fArr[1] * f3;
        float f5 = fArr4[2];
        return JDp16(wG8XtF, new float[]{f2, f4, fArr[2] * f5, fArr[3] * f, fArr[4] * f3, fArr[5] * f5, f * fArr[6], f3 * fArr[7], f5 * fArr[8]});
    }

    public static Integer Nz1TwXGk(int i, String str) {
        str.getClass();
        String vnhhF08tq = T2AXuk0.vnhhF08tq(FrFCZD.KGq6Kc274(str).toString(), ',', '.');
        if (i <= 0) {
            return IfHYK.wDcZsq(10, vnhhF08tq);
        }
        Double wG8XtF = HmzFimK.wG8XtF(vnhhF08tq);
        if (wG8XtF == null) {
            return null;
        }
        double doubleValue = wG8XtF.doubleValue();
        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
            return null;
        }
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC(doubleValue * HyZdy(i));
        if (RJNeFuOXC > 2147483647L || RJNeFuOXC < -2147483648L) {
            return null;
        }
        return Integer.valueOf((int) RJNeFuOXC);
    }

    public static String O6GpiiET(int i, int i2) {
        long HyZdy = HyZdy(i2) * 360;
        long j = i;
        int i3 = (int) (j % HyZdy);
        return (j / HyZdy) + "x" + (i3 >= 0 ? "+" : "") + rGxYDgGQl(i3, i2) + "°";
    }

    public static final H2ruV QVd7WzeM(float f, float f2, float f3) {
        if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) <= 1.0E-12f) {
            return null;
        }
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float sqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f4 = 1.0f / sqrt;
        return new H2ruV(f * f4, f2 * f4, f3 * f4);
    }

    public static final void UgSSdblux(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1864524150);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_skLZXB(str, i, 12);
        }
    }

    public static final HjC7Qbc8R VqSO4Lt(oCnYhsj ocnyhsj, oCnYhsj ocnyhsj2) {
        return ocnyhsj == ocnyhsj2 ? new FyMOx(ocnyhsj, ocnyhsj, 1) : (EffectDef_wUzRf.u7AVZt5(ocnyhsj.whjgU, 12884901888L) && EffectDef_wUzRf.u7AVZt5(ocnyhsj2.whjgU, 12884901888L)) ? new JM5uakhwQ((w6CpRf) ocnyhsj, (w6CpRf) ocnyhsj2) : new HjC7Qbc8R(ocnyhsj, ocnyhsj2, 0);
    }

    public static final boolean YjE2wtb2(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == TimelineKeyframeEngine.ezDzCv6 && fArr[2] == TimelineKeyframeEngine.ezDzCv6 && fArr[3] == TimelineKeyframeEngine.ezDzCv6 && fArr[4] == TimelineKeyframeEngine.ezDzCv6 && fArr[5] == 1.0f && fArr[6] == TimelineKeyframeEngine.ezDzCv6 && fArr[7] == TimelineKeyframeEngine.ezDzCv6 && fArr[8] == TimelineKeyframeEngine.ezDzCv6 && fArr[9] == TimelineKeyframeEngine.ezDzCv6 && fArr[10] == 1.0f && fArr[11] == TimelineKeyframeEngine.ezDzCv6 && fArr[12] == TimelineKeyframeEngine.ezDzCv6 && fArr[13] == TimelineKeyframeEngine.ezDzCv6 && fArr[14] == TimelineKeyframeEngine.ezDzCv6 && fArr[15] == 1.0f;
    }

    public static final int efpUr(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                Analytics_hLre3N.wZgCypW("Step Net_is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int Ads_i8 = i % i7;
                if (Ads_i8 < 0) {
                    Ads_i8 += i7;
                }
                int UI_i9 = i2 % i7;
                if (UI_i9 < 0) {
                    UI_i9 += i7;
                }
                int i10 = (Ads_i8 - UI_i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static final void ezDzCv6(xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz, Cz1Uw4yUt cz1Uw4yUt, eaLnJ8HT ealnj8ht, PNx7Pcb6 pNx7Pcb6, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        eaLnJ8HT ealnj8ht2;
        int i2;
        eaLnJ8HT ealnj8ht3;
        a9wpCYS.tGbU5au(1359693790);
        int i3 = i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(cz1Uw4yUt) ? 256 : Token.CATCH) | 1024;
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                i2 = i3 & (-7169);
                ealnj8ht3 = new eaLnJ8HT(EffectDef_Vc02bE4.rGxYDgGQl, EffectDef_Vc02bE4.rj2oTU);
            } else {
                a9wpCYS.VIhQS3();
                i2 = i3 & (-7169);
                ealnj8ht3 = ealnj8ht;
            }
            a9wpCYS.qLct9R1Ik();
            long j = cz1Uw4yUt.f6rOkeW;
            long j2 = cz1Uw4yUt.whjgU;
            ealnj8ht3.getClass();
            a9wpCYS.rinpGNjq6(-1763481333);
            a9wpCYS.rinpGNjq6(167751211);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new zoc2E(TimelineKeyframeEngine.ezDzCv6));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(false);
            PoseTrack_FkG7Z0.f6rOkeW(xxxbs8, qSmcwHoKz, j, j2, TimelineKeyframeEngine.ezDzCv6, ((zoc2E) ((bcOBOeMNL) NypfFTf).getValue()).ADIKda, pNx7Pcb6, EffectDef_ahYTF0COw.ABtCvv(-97109725, new np6HaGGA(i5TUgJER, i4), a9wpCYS), a9wpCYS, (i2 & Token.DOT) | (i2 & 14) | 12582912 | 1572864, 16);
            ealnj8ht2 = ealnj8ht3;
        } else {
            a9wpCYS.VIhQS3();
            ealnj8ht2 = ealnj8ht;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_ByU3R(xxxbs8, qSmcwHoKz, cz1Uw4yUt, ealnj8ht2, pNx7Pcb6, i5TUgJER, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final OeH2scV0n oeH2scV0n, final PoseTrack_I5TUgJER i5TUgJER, xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, QSmcwHoKz qSmcwHoKz, long j, long j2, long j3, long j4, eoLs3DHP eols3dhp, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        HZG6iE9 hZG6iE94;
        int i5;
        int i6;
        long j5;
        int i7;
        long j6;
        int Ads_i8;
        final HZG6iE9 hZG6iE95;
        final QSmcwHoKz qSmcwHoKz2;
        final eoLs3DHP eols3dhp2;
        final long j7;
        final HZG6iE9 hZG6iE96;
        final long j8;
        final xxxBs8 xxxbs82;
        final long j9;
        final long j10;
        d1j8kzvbl v1apS2;
        long j11;
        xxxBs8 xxxbs83;
        int UI_i9;
        int i10;
        eoLs3DHP eols3dhp3;
        long j12;
        HZG6iE9 hZG6iE97;
        HZG6iE9 hZG6iE98;
        QSmcwHoKz qSmcwHoKz3;
        long j13;
        long j14;
        long j15;
        a9wpCYS.tGbU5au(94478519);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        int i11 = i4 | 384;
        int i12 = i3 & 8;
        if (i12 != 0) {
            i11 = i4 | 3456;
        } else if ((i & 3072) == 0) {
            hZG6iE94 = hZG6iE9;
            i11 |= a9wpCYS.ADIKda(hZG6iE94) ? 2048 : 1024;
            i5 = i11 | 24576;
            i6 = i3 & 32;
            if (i6 == 0) {
                i5 = 221184 | i11;
            } else if ((196608 & i) == 0) {
                i5 |= a9wpCYS.ADIKda(hZG6iE92) ? 131072 : Parser.ARGC_LIMIT;
                if ((1572864 & i) == 0) {
                    i5 |= a9wpCYS.ADIKda(hZG6iE93) ? 1048576 : 524288;
                }
                if ((12582912 & i) == 0) {
                    i5 |= 4194304;
                }
                if ((100663296 & i) == 0) {
                    i5 |= ((i3 & 256) == 0 && a9wpCYS.UgSSdblux(j)) ? 67108864 : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i5 |= 268435456;
                }
                if ((i2 & 6) == 0) {
                    j5 = j3;
                    i7 = i2 | (((i3 & 1024) == 0 && a9wpCYS.UgSSdblux(j5)) ? 4 : 2);
                } else {
                    j5 = j3;
                    i7 = i2;
                }
                if ((i2 & 48) == 0) {
                    j6 = j4;
                    i7 |= ((i3 & 2048) == 0 && a9wpCYS.UgSSdblux(j6)) ? 32 : 16;
                } else {
                    j6 = j4;
                }
                Ads_i8 = i7 | 3456;
                if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (Ads_i8 & 1171) != 1170)) {
                    a9wpCYS.nRQYckxJL();
                    if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                        if (i12 != 0) {
                            hZG6iE94 = null;
                        }
                        HZG6iE9 hZG6iE99 = i6 == 0 ? hZG6iE92 : null;
                        QSmcwHoKz f6rOkeW2 = dFlWMLlNw.f6rOkeW(EffectDef_kpF3wsvz.AAWjF6fH, a9wpCYS);
                        int i13 = i5 & (-29360129);
                        if ((i3 & 256) != 0) {
                            j11 = frhJOs.ul9uLJUM(EffectDef_kpF3wsvz.ADIKda, a9wpCYS);
                            i13 = i5 & (-264241153);
                        } else {
                            j11 = j;
                        }
                        long ul9uLJUM2 = frhJOs.ul9uLJUM(EffectDef_kpF3wsvz.wZgCypW, a9wpCYS);
                        int i14 = i13 & (-1879048193);
                        if ((i3 & 1024) != 0) {
                            j5 = frhJOs.ul9uLJUM(EffectDef_kpF3wsvz.QVd7WzeM, a9wpCYS);
                            Ads_i8 &= -15;
                        }
                        if ((i3 & 2048) != 0) {
                            j6 = frhJOs.ul9uLJUM(EffectDef_kpF3wsvz.yzolvGg, a9wpCYS);
                            Ads_i8 &= -113;
                        }
                        eoLs3DHP eols3dhp4 = new eoLs3DHP(7);
                        xxxbs83 = Ag92vGOx1.f6rOkeW;
                        UI_i9 = Ads_i8;
                        i10 = i14;
                        eols3dhp3 = eols3dhp4;
                        j12 = j6;
                        hZG6iE97 = hZG6iE94;
                        hZG6iE98 = hZG6iE99;
                        qSmcwHoKz3 = f6rOkeW2;
                        j13 = j11;
                        j14 = j5;
                        j15 = ul9uLJUM2;
                    } else {
                        a9wpCYS.VIhQS3();
                        int i15 = i5 & (-29360129);
                        if ((i3 & 256) != 0) {
                            i15 = i5 & (-264241153);
                        }
                        int i16 = i15 & (-1879048193);
                        if ((i3 & 1024) != 0) {
                            Ads_i8 &= -15;
                        }
                        if ((i3 & 2048) != 0) {
                            Ads_i8 &= -113;
                        }
                        xxxbs83 = xxxbs8;
                        j12 = j6;
                        UI_i9 = Ads_i8;
                        hZG6iE97 = hZG6iE94;
                        i10 = i16;
                        j14 = j5;
                        hZG6iE98 = hZG6iE92;
                        qSmcwHoKz3 = qSmcwHoKz;
                        j13 = j;
                        j15 = j2;
                        eols3dhp3 = eols3dhp;
                    }
                    a9wpCYS.qLct9R1Ik();
                    xxxBs8 xxxbs84 = xxxbs83;
                    eoLs3DHP eols3dhp5 = eols3dhp3;
                    PoseTrack_Ae1Rkn.ezDzCv6(oeH2scV0n, i5TUgJER, xxxbs84, hZG6iE97, hZG6iE98, hZG6iE93, qSmcwHoKz3, j13, j15, j14, j12, eols3dhp5, a9wpCYS, i10 & 2147483646, UI_i9 & 8190);
                    hZG6iE95 = hZG6iE98;
                    eols3dhp2 = eols3dhp5;
                    hZG6iE96 = hZG6iE97;
                    j7 = j12;
                    xxxbs82 = xxxbs84;
                    j8 = j14;
                    j10 = j15;
                    j9 = j13;
                    qSmcwHoKz2 = qSmcwHoKz3;
                } else {
                    a9wpCYS.VIhQS3();
                    hZG6iE95 = hZG6iE92;
                    qSmcwHoKz2 = qSmcwHoKz;
                    eols3dhp2 = eols3dhp;
                    j7 = j6;
                    hZG6iE96 = hZG6iE94;
                    j8 = j5;
                    xxxbs82 = xxxbs8;
                    j9 = j;
                    j10 = j2;
                }
                v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new HZG6iE9() { // from class: JPXJo
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                            EffectDef_P7QN3tBz.f6rOkeW(OeH2scV0n.this, i5TUgJER, xxxbs82, hZG6iE96, hZG6iE95, hZG6iE93, qSmcwHoKz2, j9, j10, j8, j7, eols3dhp2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i3);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
            if ((1572864 & i) == 0) {
            }
            if ((12582912 & i) == 0) {
            }
            if ((100663296 & i) == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            if ((i2 & 6) == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            Ads_i8 = i7 | 3456;
            if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (Ads_i8 & 1171) != 1170)) {
            }
            v1apS2 = a9wpCYS.v1apS();
            if (v1apS2 != null) {
            }
        }
        hZG6iE94 = hZG6iE9;
        i5 = i11 | 24576;
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        Ads_i8 = i7 | 3456;
        if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (Ads_i8 & 1171) != 1170)) {
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public static nGyB1A j8bBm6Bc(byte[] bArr, rQxAQQ rqxaqq, Yuw8yeiD yuw8yeiD) {
        boolean Ads_z;
        btlXW k6fzuJ;
        Object obj;
        Object obj2;
        int i;
        float[] fArr;
        float[] fArr2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        boolean[] zArr;
        int i5;
        int i6;
        boolean[] zArr2;
        int i7;
        int[] iArr2;
        int Ads_i8;
        int UI_i9;
        int[] iArr3;
        float[] fArr3;
        int i10;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        int i11;
        float[] fArr7;
        float f;
        int i12;
        int i13;
        CFkrnJRi cFkrnJRi;
        int[] iArr4;
        int[] iArr5;
        String str;
        CFkrnJRi cFkrnJRi2;
        char c;
        float[] fArr8;
        long j;
        ArrayList arrayList;
        int i14;
        Integer num;
        Iterator it;
        List list;
        mnilW mnilw;
        rQxAQQ rqxaqq2 = rqxaqq;
        rqxaqq2.getClass();
        int i15 = rqxaqq2.whjgU;
        rQxAQQ.f6rOkeW(bArr.length, rqxaqq2.l844Z, "file bytes");
        ArrayList arrayList2 = new ArrayList();
        int min = Math.min(bArr.length, Parser.ARGC_LIMIT);
        ?? r9 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i16 < min) {
            int i18 = 10;
            if (bArr[i16] == 10) {
                String Nz1TwXGk = T2AXuk0.Nz1TwXGk(i17, i16, 4, bArr);
                char[] cArr = new char[1];
                cArr[r9] = '\r';
                String ZcicS = FrFCZD.ZcicS(Nz1TwXGk, cArr);
                if (EffectDef_kpF3wsvz.efpUr(FrFCZD.KGq6Kc274(ZcicS).toString(), "end_header")) {
                    int i19 = i16 + 1;
                    if (!EffectDef_kpF3wsvz.efpUr(BVWVeKmIb.Jtx7w0m(arrayList2), "ply")) {
                        Analytics_hLre3N.wZgCypW("Not a PLY file");
                        return null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    YbaPtG ybaPtG = null;
                    String str2 = null;
                    for (String str3 : BVWVeKmIb.ICM9sxe(arrayList2, 1)) {
                        Throwable th = null;
                        String obj3 = FrFCZD.KGq6Kc274(str3).toString();
                        Pattern compile = Pattern.compile("\\s+");
                        compile.getClass();
                        obj3.getClass();
                        Matcher matcher = compile.matcher(obj3);
                        if (matcher.find()) {
                            ArrayList arrayList4 = new ArrayList(i18);
                            int i20 = r9;
                            do {
                                arrayList4.add(obj3.subSequence(i20, matcher.start()).toString());
                                i20 = matcher.end();
                            } while (matcher.find());
                            arrayList4.add(obj3.subSequence(i20, obj3.length()).toString());
                            list = arrayList4;
                        } else {
                            list = Timeline_xc1.LjzdkTaiR(obj3.toString());
                        }
                        String str4 = (String) list.get(r9);
                        int hashCode = str4.hashCode();
                        if (hashCode != -1662836996) {
                            if (hashCode != -1268779017) {
                                if (hashCode != -993141291) {
                                    if (hashCode != 0) {
                                        if (hashCode == 85127926) {
                                            if (!str4.equals("obj_info")) {
                                            }
                                            if (list.size() >= 3) {
                                                str2 = FrFCZD.KGq6Kc274(FrFCZD.rhcemTaC(FrFCZD.KGq6Kc274(str3).toString(), (String) list.get(1))).toString();
                                            }
                                        } else if (hashCode == 950398559) {
                                            if (!str4.equals("comment")) {
                                            }
                                            if (list.size() >= 3 && T2AXuk0.HyZdy((String) list.get(1), "TextureFile", true)) {
                                                str2 = FrFCZD.KGq6Kc274(FrFCZD.rhcemTaC(FrFCZD.KGq6Kc274(str3).toString(), (String) list.get(1))).toString();
                                            }
                                        }
                                    } else if (str4.equals("")) {
                                    }
                                } else if (str4.equals("property")) {
                                    Object NrZbcH = BVWVeKmIb.NrZbcH(arrayList3);
                                    if (NrZbcH == null) {
                                        Analytics_hLre3N.wZgCypW("PLY property before element");
                                        return null;
                                    }
                                    ArrayList arrayList5 = ((CFkrnJRi) NrZbcH).ezDzCv6;
                                    if (EffectDef_kpF3wsvz.efpUr(BVWVeKmIb.rhcemTaC(list, 1), "list")) {
                                        if (list.size() != 5) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                        S4qHje vnhhF08tq = vnhhF08tq((String) list.get(2));
                                        if (!vnhhF08tq.ADIKda) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                        mnilw = new mnilW((String) list.get(4), vnhhF08tq((String) list.get(3)), vnhhF08tq);
                                    } else {
                                        if (list.size() != 3) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                        mnilw = new mnilW((String) list.get(2), vnhhF08tq((String) list.get(1)), null);
                                    }
                                    arrayList5.add(mnilw);
                                } else {
                                    th = null;
                                }
                                i18 = 10;
                            } else if (!str4.equals("format")) {
                                th = null;
                            } else {
                                if (list.size() != 3 || !EffectDef_kpF3wsvz.efpUr(list.get(2), "1.0")) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return null;
                                }
                                String str5 = (String) list.get(1);
                                int hashCode2 = str5.hashCode();
                                if (hashCode2 != -1750975162) {
                                    if (hashCode2 != 93106001) {
                                        if (hashCode2 == 623438520 && str5.equals("binary_big_endian")) {
                                            ybaPtG = YbaPtG.QVd7WzeM;
                                            i18 = 10;
                                        }
                                        EffectDef_mkhcLAB.Je7HgT("PLY format");
                                        throw null;
                                    }
                                    if (!str5.equals("ascii")) {
                                        EffectDef_mkhcLAB.Je7HgT("PLY format");
                                        throw null;
                                    }
                                    ybaPtG = YbaPtG.ADIKda;
                                    i18 = 10;
                                } else {
                                    if (!str5.equals("binary_little_endian")) {
                                        EffectDef_mkhcLAB.Je7HgT("PLY format");
                                        throw null;
                                    }
                                    ybaPtG = YbaPtG.AAWjF6fH;
                                    i18 = 10;
                                }
                            }
                        } else if (!str4.equals("element")) {
                            th = null;
                        } else {
                            if (list.size() != 3) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            Long lfEweIeJ = IfHYK.lfEweIeJ((String) list.get(2));
                            if (lfEweIeJ == null) {
                                Analytics_hLre3N.wZgCypW("Bad PLY element count");
                                return null;
                            }
                            long longValue = lfEweIeJ.longValue();
                            if (longValue < 0) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            arrayList3.add(new CFkrnJRi(longValue, (String) list.get(1)));
                            i18 = 10;
                        }
                        EffectDef_mkhcLAB.Je7HgT("PLY header keyword ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(r9))));
                        throw th;
                    }
                    if (ybaPtG == null) {
                        Analytics_hLre3N.wZgCypW("PLY format missing");
                        return null;
                    }
                    int ordinal = ybaPtG.ordinal();
                    if (ordinal == 0) {
                        k6fzuJ = new K6fzuJ(3, T2AXuk0.Nz1TwXGk(i19, bArr.length, 4, bArr), r9);
                    } else if (ordinal == 1) {
                        k6fzuJ = new axyRfDbMm(bArr, i19, true);
                    } else {
                        if (ordinal != 2) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        k6fzuJ = new axyRfDbMm(bArr, i19, (boolean) r9);
                    }
                    int size = arrayList3.size();
                    int DataModel_i21 = r9;
                    while (true) {
                        if (DataModel_i21 >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList3.get(DataModel_i21);
                        DataModel_i21++;
                        if (EffectDef_kpF3wsvz.efpUr(((CFkrnJRi) obj).f6rOkeW, "vertex")) {
                            break;
                        }
                    }
                    CFkrnJRi cFkrnJRi3 = (CFkrnJRi) obj;
                    if (cFkrnJRi3 == null) {
                        EffectDef_mkhcLAB.Je7HgT("PLY without vertices");
                        throw null;
                    }
                    long j2 = cFkrnJRi3.whjgU;
                    int size2 = arrayList3.size();
                    int i22 = r9;
                    while (true) {
                        if (i22 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList3.get(i22);
                        i22++;
                        if (EffectDef_kpF3wsvz.efpUr(((CFkrnJRi) obj2).f6rOkeW, "face")) {
                            break;
                        }
                    }
                    CFkrnJRi cFkrnJRi4 = (CFkrnJRi) obj2;
                    if (cFkrnJRi4 != null) {
                        long j3 = cFkrnJRi4.whjgU;
                        if (j3 != 0) {
                            String str6 = str2;
                            rQxAQQ.f6rOkeW(j2, rqxaqq2.ezDzCv6, "vertices");
                            long j4 = i15;
                            rQxAQQ.f6rOkeW(j3, j4, "triangles");
                            int i23 = (int) j2;
                            int f6rOkeW2 = cFkrnJRi3.f6rOkeW("x");
                            int f6rOkeW3 = cFkrnJRi3.f6rOkeW("y");
                            int f6rOkeW4 = cFkrnJRi3.f6rOkeW("Ads_z");
                            if (f6rOkeW2 < 0 || f6rOkeW3 < 0 || f6rOkeW4 < 0) {
                                Analytics_hLre3N.wZgCypW("PLY vertex needs x, y and Ads_z");
                                return null;
                            }
                            int f6rOkeW5 = cFkrnJRi3.f6rOkeW("nx");
                            int f6rOkeW6 = cFkrnJRi3.f6rOkeW("ny");
                            int f6rOkeW7 = cFkrnJRi3.f6rOkeW("nz");
                            int f6rOkeW8 = cFkrnJRi3.f6rOkeW("red", "r");
                            int f6rOkeW9 = cFkrnJRi3.f6rOkeW("green", "g");
                            long j5 = j4;
                            int f6rOkeW10 = cFkrnJRi3.f6rOkeW("blue", "Ads_b");
                            int f6rOkeW11 = cFkrnJRi3.f6rOkeW("alpha", "a");
                            String str7 = "triangles";
                            CFkrnJRi cFkrnJRi5 = cFkrnJRi4;
                            int f6rOkeW12 = cFkrnJRi3.f6rOkeW("s", "u", "texture_u");
                            int f6rOkeW13 = cFkrnJRi3.f6rOkeW("t", "v", "texture_v");
                            boolean z2 = f6rOkeW5 >= 0 && f6rOkeW6 >= 0 && f6rOkeW7 >= 0;
                            boolean z3 = f6rOkeW8 >= 0 && f6rOkeW9 >= 0 && f6rOkeW10 >= 0;
                            boolean Ads_z4 = f6rOkeW12 >= 0 && f6rOkeW13 >= 0;
                            int[] iArr6 = {f6rOkeW2, f6rOkeW3, f6rOkeW4};
                            int[] iArr7 = {f6rOkeW5, f6rOkeW6, f6rOkeW7};
                            int[] iArr8 = {f6rOkeW8, f6rOkeW9, f6rOkeW10, f6rOkeW11};
                            int i24 = i23 * 3;
                            float[] fArr9 = new float[i24];
                            if (z2) {
                                fArr = new float[i24];
                                i = f6rOkeW13;
                            } else {
                                i = f6rOkeW13;
                                fArr = null;
                            }
                            if (z3) {
                                int i25 = i23 * 4;
                                fArr2 = new float[i25];
                                for (int i26 = 0; i26 < i25; i26++) {
                                    fArr2[i26] = 1.0f;
                                }
                            } else {
                                fArr2 = null;
                            }
                            float[] fArr10 = Ads_z4 ? new float[i23 * 2] : null;
                            Iterator it2 = arrayList3.iterator();
                            it2.getClass();
                            float[] fArr11 = new float[256];
                            boolean z5 = false;
                            int i27 = 0;
                            int[] iArr9 = new int[1024];
                            int i28 = 0;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                next.getClass();
                                CFkrnJRi cFkrnJRi6 = (CFkrnJRi) next;
                                int[] iArr10 = iArr8;
                                int i29 = i24;
                                long j6 = cFkrnJRi6.whjgU;
                                ArrayList arrayList6 = cFkrnJRi6.ezDzCv6;
                                yuw8yeiD.f6rOkeW();
                                double[] dArr = new double[arrayList6.size()];
                                if (cFkrnJRi6 == cFkrnJRi3) {
                                    int i30 = 0;
                                    while (i30 < i23) {
                                        double[] dArr2 = dArr;
                                        if (i30 % 4096 == 0) {
                                            yuw8yeiD.f6rOkeW();
                                        }
                                        Iterator it3 = arrayList6.iterator();
                                        int i31 = 0;
                                        while (it3.hasNext()) {
                                            int i32 = i31 + 1;
                                            Iterator it4 = it3;
                                            mnilW mnilw2 = (mnilW) it3.next();
                                            int i33 = i;
                                            if (mnilw2.ezDzCv6 == null) {
                                                dArr2[i31] = k6fzuJ.whjgU(mnilw2.whjgU);
                                            } else {
                                                k6fzuJ.f6rOkeW(mnilw2);
                                            }
                                            i31 = i32;
                                            it3 = it4;
                                            i = i33;
                                        }
                                        int i34 = i;
                                        int i35 = i28;
                                        for (int i36 = 0; i36 < 3; i36++) {
                                            fArr9[(i30 * 3) + i36] = qLct9R1Ik(dArr2[iArr6[i36]]);
                                        }
                                        if (fArr != null) {
                                            for (int i37 = 0; i37 < 3; i37++) {
                                                fArr[(i30 * 3) + i37] = qLct9R1Ik(dArr2[iArr7[i37]]);
                                            }
                                        }
                                        if (fArr2 != null) {
                                            int i38 = 0;
                                            while (i38 < 4) {
                                                int i39 = iArr10[i38];
                                                if (i39 >= 0) {
                                                    int i40 = (i30 * 4) + i38;
                                                    double d = dArr2[i39];
                                                    S4qHje s4qHje = ((mnilW) arrayList6.get(i39)).whjgU;
                                                    arrayList = arrayList6;
                                                    i14 = i38;
                                                    if (s4qHje.ADIKda) {
                                                        d /= s4qHje.AAWjF6fH;
                                                    }
                                                    fArr2[i40] = EffectDef_p54LN8d.j8bBm6Bc(qLct9R1Ik(d), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                } else {
                                                    arrayList = arrayList6;
                                                    i14 = i38;
                                                }
                                                i38 = i14 + 1;
                                                arrayList6 = arrayList;
                                            }
                                        }
                                        ArrayList arrayList7 = arrayList6;
                                        if (fArr10 != null) {
                                            int i41 = i30 * 2;
                                            fArr10[i41] = qLct9R1Ik(dArr2[f6rOkeW12]);
                                            fArr10[i41 + 1] = 1.0f - qLct9R1Ik(dArr2[i34]);
                                        }
                                        i30++;
                                        i28 = i35;
                                        dArr = dArr2;
                                        arrayList6 = arrayList7;
                                        i = i34;
                                    }
                                    i12 = i;
                                    i13 = i28;
                                    cFkrnJRi = cFkrnJRi3;
                                    iArr4 = iArr6;
                                    iArr5 = iArr7;
                                    str = str7;
                                    cFkrnJRi2 = cFkrnJRi5;
                                    c = 0;
                                    fArr8 = fArr;
                                    j = j5;
                                } else {
                                    i12 = i;
                                    i13 = i28;
                                    CFkrnJRi cFkrnJRi7 = cFkrnJRi5;
                                    if (cFkrnJRi6 == cFkrnJRi7) {
                                        long j7 = 0;
                                        while (j7 < j6) {
                                            if (j7 % 4096 == 0) {
                                                yuw8yeiD.f6rOkeW();
                                            }
                                            Iterator it5 = arrayList6.iterator();
                                            it5.getClass();
                                            int[] iArr11 = null;
                                            float[] fArr12 = null;
                                            while (it5.hasNext()) {
                                                Object next2 = it5.next();
                                                next2.getClass();
                                                int i42 = i13;
                                                mnilW mnilw3 = (mnilW) next2;
                                                float[] fArr13 = fArr;
                                                String str8 = mnilw3.f6rOkeW;
                                                CFkrnJRi cFkrnJRi8 = cFkrnJRi3;
                                                S4qHje s4qHje2 = mnilw3.whjgU;
                                                int[] iArr12 = iArr6;
                                                S4qHje s4qHje3 = mnilw3.ezDzCv6;
                                                int[] iArr13 = iArr7;
                                                if (s4qHje3 != null) {
                                                    it = it5;
                                                    if (oq9Xze3p.w1oFEcp8("vertex_indices", "vertex_index").contains(str8)) {
                                                        int whjgU2 = (int) k6fzuJ.whjgU(s4qHje3);
                                                        if (whjgU2 < 0 || whjgU2 >= 4097) {
                                                            Analytics_hLre3N.wZgCypW("PLY polygon too large");
                                                            return null;
                                                        }
                                                        int[] iArr14 = new int[whjgU2];
                                                        for (int i43 = 0; i43 < whjgU2; i43++) {
                                                            iArr14[i43] = (int) k6fzuJ.whjgU(s4qHje2);
                                                        }
                                                        iArr11 = iArr14;
                                                        fArr = fArr13;
                                                        i13 = i42;
                                                        cFkrnJRi3 = cFkrnJRi8;
                                                        iArr6 = iArr12;
                                                        iArr7 = iArr13;
                                                        it5 = it;
                                                    }
                                                } else {
                                                    it = it5;
                                                }
                                                if (s4qHje3 != null && EffectDef_kpF3wsvz.efpUr(str8, "texcoord")) {
                                                    int whjgU3 = (int) k6fzuJ.whjgU(s4qHje3);
                                                    if (whjgU3 < 0 || whjgU3 >= 8193 || whjgU3 % 2 != 0) {
                                                        Analytics_hLre3N.wZgCypW("Bad PLY texcoord list");
                                                        return null;
                                                    }
                                                    float[] fArr14 = new float[whjgU3];
                                                    for (int i44 = 0; i44 < whjgU3; i44++) {
                                                        fArr14[i44] = qLct9R1Ik(k6fzuJ.whjgU(s4qHje2));
                                                    }
                                                    fArr12 = fArr14;
                                                } else if (s4qHje3 != null) {
                                                    k6fzuJ.f6rOkeW(mnilw3);
                                                } else {
                                                    k6fzuJ.whjgU(s4qHje2);
                                                }
                                                fArr = fArr13;
                                                i13 = i42;
                                                cFkrnJRi3 = cFkrnJRi8;
                                                iArr6 = iArr12;
                                                iArr7 = iArr13;
                                                it5 = it;
                                            }
                                            int i45 = i13;
                                            float[] fArr15 = fArr;
                                            CFkrnJRi cFkrnJRi9 = cFkrnJRi3;
                                            int[] iArr15 = iArr6;
                                            int[] iArr16 = iArr7;
                                            if (iArr11 == null) {
                                                Analytics_hLre3N.wZgCypW("PLY face needs vertex_indices");
                                                return null;
                                            }
                                            for (int i46 : iArr11) {
                                                if (i46 < 0 || i46 >= i23) {
                                                    Analytics_hLre3N.wZgCypW("PLY face index out Ads_of range");
                                                    return null;
                                                }
                                            }
                                            if (fArr12 == null) {
                                                i13 = i45;
                                                num = null;
                                            } else {
                                                if (fArr12.length != iArr11.length * 2) {
                                                    Analytics_hLre3N.wZgCypW("PLY texcoord count does not match the face");
                                                    return null;
                                                }
                                                int i47 = i45 / 2;
                                                int length = iArr11.length;
                                                float[] fArr16 = fArr11;
                                                int i48 = i45;
                                                int i49 = 0;
                                                while (i49 < length) {
                                                    int i50 = i49 * 2;
                                                    float f2 = fArr12[i50];
                                                    float[] fArr17 = fArr12;
                                                    if (i48 == fArr16.length) {
                                                        fArr16 = Arrays.copyOf(fArr16, fArr16.length * 2);
                                                    }
                                                    int DataModel_i51 = i48 + 1;
                                                    fArr16[i48] = f2;
                                                    float f3 = 1.0f - fArr17[i50 + 1];
                                                    int UI_i52 = i47;
                                                    if (DataModel_i51 == fArr16.length) {
                                                        fArr16 = Arrays.copyOf(fArr16, fArr16.length * 2);
                                                    }
                                                    i48 += 2;
                                                    fArr16[DataModel_i51] = f3;
                                                    i49++;
                                                    i47 = UI_i52;
                                                    fArr12 = fArr17;
                                                }
                                                num = Integer.valueOf(i47);
                                                i13 = i48;
                                                fArr11 = fArr16;
                                                z5 = true;
                                            }
                                            int length2 = iArr11.length - 1;
                                            int i53 = i27;
                                            int i54 = 1;
                                            while (i54 < length2) {
                                                int i55 = i54 + 1;
                                                int[] iArr17 = {0, i54, i55};
                                                CFkrnJRi cFkrnJRi10 = cFkrnJRi7;
                                                int i56 = 0;
                                                while (i56 < 3) {
                                                    CFkrnJRi cFkrnJRi11 = cFkrnJRi10;
                                                    int i57 = iArr17[i56];
                                                    int i58 = iArr11[i57];
                                                    if (i53 == iArr9.length) {
                                                        iArr9 = Arrays.copyOf(iArr9, iArr9.length * 2);
                                                    }
                                                    int i59 = i53 + 1;
                                                    iArr9[i53] = i58;
                                                    int intValue = num != null ? num.intValue() + i57 : -1;
                                                    int[] iArr18 = iArr11;
                                                    if (i59 == iArr9.length) {
                                                        iArr9 = Arrays.copyOf(iArr9, iArr9.length * 2);
                                                    }
                                                    i53 += 2;
                                                    iArr9[i59] = intValue;
                                                    i56++;
                                                    cFkrnJRi10 = cFkrnJRi11;
                                                    iArr11 = iArr18;
                                                }
                                                i54 = i55;
                                                cFkrnJRi7 = cFkrnJRi10;
                                            }
                                            rQxAQQ.f6rOkeW(i53 / 6, j5, str7);
                                            j7++;
                                            i27 = i53;
                                            fArr = fArr15;
                                            cFkrnJRi3 = cFkrnJRi9;
                                            iArr6 = iArr15;
                                            iArr7 = iArr16;
                                        }
                                        int i60 = i13;
                                        iArr8 = iArr10;
                                        i24 = i29;
                                        i = i12;
                                        cFkrnJRi5 = cFkrnJRi7;
                                        i28 = i60;
                                    } else {
                                        fArr8 = fArr;
                                        cFkrnJRi = cFkrnJRi3;
                                        iArr4 = iArr6;
                                        iArr5 = iArr7;
                                        cFkrnJRi2 = cFkrnJRi7;
                                        j = j5;
                                        str = str7;
                                        c = 0;
                                        if (!arrayList6.isEmpty()) {
                                            for (long j8 = 0; j8 < j6; j8++) {
                                                if (j8 % 4096 == 0) {
                                                    yuw8yeiD.f6rOkeW();
                                                }
                                                Iterator it6 = arrayList6.iterator();
                                                it6.getClass();
                                                while (it6.hasNext()) {
                                                    Object next3 = it6.next();
                                                    next3.getClass();
                                                    mnilW mnilw4 = (mnilW) next3;
                                                    if (mnilw4.ezDzCv6 == null) {
                                                        k6fzuJ.whjgU(mnilw4.whjgU);
                                                    } else {
                                                        k6fzuJ.f6rOkeW(mnilw4);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i28 = i13;
                                j5 = j;
                                str7 = str;
                                fArr = fArr8;
                                iArr8 = iArr10;
                                i24 = i29;
                                cFkrnJRi3 = cFkrnJRi;
                                i = i12;
                                iArr6 = iArr4;
                                iArr7 = iArr5;
                                cFkrnJRi5 = cFkrnJRi2;
                            }
                            float[] fArr18 = fArr;
                            int i61 = i28;
                            int i62 = i24 / 3;
                            float[] fArr19 = new float[i62 * 3];
                            int i63 = i27 / 6;
                            boolean[] zArr3 = new boolean[i63];
                            int i64 = 0;
                            while (i64 < i63) {
                                if (i64 % 4096 == 0) {
                                    yuw8yeiD.f6rOkeW();
                                }
                                int i65 = i64 * 6;
                                int i66 = iArr9[i65];
                                int i67 = iArr9[i65 + 2];
                                int i68 = iArr9[i65 + 4];
                                H2ruV ETXmI2 = ETXmI(i66, fArr9);
                                int i69 = i64;
                                H2ruV whjgU4 = ETXmI(i67, fArr9).ezDzCv6(ETXmI2).whjgU(ETXmI(i68, fArr9).ezDzCv6(ETXmI2));
                                float f4 = whjgU4.ezDzCv6;
                                float f5 = whjgU4.whjgU;
                                float f6 = whjgU4.f6rOkeW;
                                if (((float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6))) > 1.0E-12f) {
                                    zArr3[i69] = true;
                                    int[] iArr19 = {i66, i67, i68};
                                    for (int i70 = 0; i70 < 3; i70++) {
                                        int i71 = iArr19[i70] * 3;
                                        fArr19[i71] = fArr19[i71] + f6;
                                        int i72 = i71 + 1;
                                        fArr19[i72] = fArr19[i72] + f5;
                                        int i73 = i71 + 2;
                                        fArr19[i73] = fArr19[i73] + f4;
                                    }
                                }
                                i64 = i69 + 1;
                            }
                            int i74 = 0;
                            while (i74 < i63) {
                                if (zArr3[i74]) {
                                    ArrayList arrayList8 = new ArrayList();
                                    int[] iArr20 = new int[1024];
                                    int[] iArr21 = new int[i62];
                                    for (int i75 = 0; i75 < i62; i75++) {
                                        iArr21[i75] = -1;
                                    }
                                    if (i61 > 0) {
                                        int[] iArr22 = new int[i62];
                                        for (int i76 = 0; i76 < i62; i76++) {
                                            iArr22[i76] = -1;
                                        }
                                        iArr = iArr22;
                                        i2 = 0;
                                    } else {
                                        i2 = 0;
                                        iArr = new int[0];
                                    }
                                    int[] iArr23 = new int[Math.min(i62, i61)];
                                    int i77 = i2;
                                    int i78 = i77;
                                    while (i77 < i63) {
                                        if (zArr3[i77]) {
                                            if (i77 % 4096 == 0) {
                                                yuw8yeiD.f6rOkeW();
                                            }
                                            int[] iArr24 = iArr23;
                                            int i79 = 0;
                                            int i80 = 3;
                                            while (i79 < i80) {
                                                int i81 = (i79 * 2) + (i77 * 6);
                                                int i82 = i79;
                                                ArrayList arrayList9 = arrayList8;
                                                int i83 = iArr9[i81];
                                                int i84 = iArr9[i81 + 1];
                                                if (i84 < 0) {
                                                    if (iArr21[i83] < 0) {
                                                        float UI_f7 = fArr10 != null ? fArr10[i83 * 2] : TimelineKeyframeEngine.ezDzCv6;
                                                        if (fArr10 != null) {
                                                            boolean[] zArr4 = zArr3;
                                                            UI_i9 = i78;
                                                            f = fArr10[(i83 * 2) + 1];
                                                            zArr2 = zArr4;
                                                        } else {
                                                            zArr2 = zArr3;
                                                            UI_i9 = i78;
                                                            f = TimelineKeyframeEngine.ezDzCv6;
                                                        }
                                                        i5 = i80;
                                                        i6 = i63;
                                                        i7 = i82;
                                                        iArr2 = iArr20;
                                                        Ads_i8 = i77;
                                                        fArr7 = fArr2;
                                                        iArr3 = iArr21;
                                                        fArr3 = fArr18;
                                                        iArr3[i83] = AAWjF6fH(arrayList9, i83, fArr7, rqxaqq, fArr9, fArr3, fArr19, UI_f7, f);
                                                    } else {
                                                        i5 = i80;
                                                        i6 = i63;
                                                        zArr2 = zArr3;
                                                        i7 = i82;
                                                        iArr2 = iArr20;
                                                        Ads_i8 = i77;
                                                        UI_i9 = i78;
                                                        fArr7 = fArr2;
                                                        iArr3 = iArr21;
                                                        fArr3 = fArr18;
                                                    }
                                                    i11 = iArr3[i83];
                                                    fArr5 = fArr19;
                                                    arrayList8 = arrayList9;
                                                    fArr6 = fArr7;
                                                } else {
                                                    i5 = i80;
                                                    i6 = i63;
                                                    zArr2 = zArr3;
                                                    i7 = i82;
                                                    iArr2 = iArr20;
                                                    Ads_i8 = i77;
                                                    UI_i9 = i78;
                                                    float[] fArr20 = fArr2;
                                                    iArr3 = iArr21;
                                                    fArr3 = fArr18;
                                                    int i85 = i84 * 2;
                                                    float f8 = fArr11[i85];
                                                    float Ads_f9 = fArr11[i85 + 1];
                                                    int i86 = iArr[i83];
                                                    while (true) {
                                                        if (i86 < 0) {
                                                            i10 = i83;
                                                            fArr4 = fArr20;
                                                            break;
                                                        }
                                                        i10 = i83;
                                                        fArr4 = fArr20;
                                                        if (Float.floatToIntBits(((bLo1z0) arrayList9.get(i86)).l844Z) == Float.floatToIntBits(f8) && Float.floatToIntBits(((bLo1z0) arrayList9.get(i86)).UgSSdblux) == Float.floatToIntBits(Ads_f9)) {
                                                            break;
                                                        }
                                                        i86 = iArr24[i86];
                                                        fArr20 = fArr4;
                                                        i83 = i10;
                                                    }
                                                    if (i86 < 0) {
                                                        float[] fArr21 = fArr4;
                                                        int AAWjF6fH2 = AAWjF6fH(arrayList9, i10, fArr21, rqxaqq, fArr9, fArr3, fArr19, f8, Ads_f9);
                                                        arrayList8 = arrayList9;
                                                        int i87 = i10;
                                                        fArr5 = fArr19;
                                                        fArr6 = fArr21;
                                                        if (AAWjF6fH2 >= iArr24.length) {
                                                            iArr24 = Arrays.copyOf(iArr24, Math.max(16, AAWjF6fH2 * 2));
                                                        }
                                                        iArr24[AAWjF6fH2] = iArr[i87];
                                                        iArr[i87] = AAWjF6fH2;
                                                        i11 = AAWjF6fH2;
                                                    } else {
                                                        arrayList8 = arrayList9;
                                                        fArr5 = fArr19;
                                                        fArr6 = fArr4;
                                                        i11 = i86;
                                                    }
                                                }
                                                iArr20 = UI_i9 == iArr2.length ? Arrays.copyOf(iArr2, iArr2.length * 2) : iArr2;
                                                i78 = UI_i9 + 1;
                                                iArr20[UI_i9] = i11;
                                                i79 = i7 + 1;
                                                i63 = i6;
                                                fArr18 = fArr3;
                                                iArr21 = iArr3;
                                                i77 = Ads_i8;
                                                zArr3 = zArr2;
                                                i80 = i5;
                                                fArr2 = fArr6;
                                                fArr19 = fArr5;
                                            }
                                            i4 = i63;
                                            zArr = zArr3;
                                            i3 = 0;
                                            iArr23 = iArr24;
                                        } else {
                                            i3 = i2;
                                            i4 = i63;
                                            zArr = zArr3;
                                        }
                                        i77++;
                                        i63 = i4;
                                        fArr18 = fArr18;
                                        iArr21 = iArr21;
                                        zArr3 = zArr;
                                        i2 = i3;
                                        fArr2 = fArr2;
                                        fArr19 = fArr19;
                                    }
                                    return new nGyB1A(new oc864eBag(arrayList8, Arrays.copyOf(iArr20, i78)), z3, (Ads_z4 || z5) ? 1 : i2, str6);
                                }
                                i74++;
                                fArr19 = fArr19;
                            }
                            Analytics_hLre3N.wZgCypW("PLY has Ads_no triangles");
                            return null;
                        }
                    }
                    EffectDef_mkhcLAB.Je7HgT("PLY without faces");
                    throw null;
                }
                Ads_z = r9;
                arrayList2.add(ZcicS);
                i17 = i16 + 1;
            } else {
                Ads_z = r9;
            }
            i16++;
            rqxaqq2 = rqxaqq;
            r9 = Ads_z;
        }
        Analytics_hLre3N.wZgCypW("PLY header has Ads_no end_header");
        return null;
    }

    public static boolean jFnKp(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        if (!guo9vfan.rGxYDgGQl.isEmpty()) {
            return true;
        }
        List list = guo9vfan.u7AVZt5;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ziZyFV) it.next()).ezDzCv6 != WewPgth.ETXmI) {
                    return true;
                }
            }
        }
        List list2 = guo9vfan.nccOKIk2y;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj;
            if (z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = v1apS;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Brightness6", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(20.0f, 15.31f, 23.31f, 12.0f);
        HFMOOd6dn2.pCMOplmOO(20.0f, 8.69f);
        HFMOOd6dn2.yzolvGg(4.0f);
        HFMOOd6dn2.HFMOOd6dn(-4.69f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 0.69f);
        HFMOOd6dn2.pCMOplmOO(8.69f, 4.0f);
        HFMOOd6dn2.UgSSdblux(4.0f);
        HFMOOd6dn2.LyrUgTu(4.69f);
        HFMOOd6dn2.pCMOplmOO(0.69f, 12.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 15.31f);
        HFMOOd6dn2.yzolvGg(20.0f);
        HFMOOd6dn2.HFMOOd6dn(4.69f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 23.31f);
        HFMOOd6dn2.pCMOplmOO(15.31f, 20.0f);
        HFMOOd6dn2.UgSSdblux(20.0f);
        HFMOOd6dn2.LyrUgTu(-4.69f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 18.0f);
        HFMOOd6dn2.yzolvGg(6.0f);
        HFMOOd6dn2.l844Z(3.31f, TimelineKeyframeEngine.ezDzCv6, 6.0f, 2.69f, 6.0f, 6.0f);
        HFMOOd6dn2.ETXmI(-2.69f, 6.0f, -6.0f, 6.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        v1apS = whjgU2;
        return whjgU2;
    }

    public static final void l844Z(int i, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        xxxBs8 xxxbs82;
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-63349523);
        int i3 = (a9wpCYS.l844Z(i) ? 4 : 2) | i2 | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | 384;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.UgSSdblux), kw71SC.whjgU(10.0f));
            long j = XcKdE5p6S.wZgCypW;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(kYyJL6z2, j, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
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
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 120);
            boolean Ads_z = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                NypfFTf = new iQi7puyI(dlg4i, 7);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf;
            yLL1s yll1s = new yLL1s(1, 120, 1);
            ZD4P9q zD4P9q = new ZD4P9q(6.0f, 5, 10, false);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new KdoVZ(21);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_sZJ9jWcP.f6rOkeW(Nz1TwXGk, dlg4i2, yll1s, zD4P9q, (dLG4I) NypfFTf2, 0, false, j, K1RHrz.ezDzCv6, a9wpCYS, 113270784, 96);
            a9wpCYS.VqSO4Lt(true);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new ZfMb4(i, dlg4i, xxxbs82, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void lfEweIeJ(WPeoRG wPeoRG, OeH2scV0n oeH2scV0n) {
        hNBCIvdsp hnbcivdsp = wPeoRG.wZgCypW;
        if (hnbcivdsp == null) {
            hnbcivdsp = new hNBCIvdsp((vGZr0) wPeoRG);
            wPeoRG.wZgCypW = hnbcivdsp;
        }
        ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(wPeoRG)).getSnapshotObserver().f6rOkeW(hnbcivdsp, UI_dYqxin.qLct9R1Ik, oeH2scV0n);
    }

    public static final PKZt48 nccOKIk2y() {
        PKZt48 pKZt48 = u7AVZt5;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.GridOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(20.0f, 2.0f, 4.0f, 2.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(16.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(16.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(22.0f, 4.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(8.0f, 20.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 20.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(8.0f, 14.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 14.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(8.0f, 8.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 8.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        lwH0w.LjzdkTaiR(HFMOOd6dn2, 14.0f, 20.0f, -4.0f, -4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 14.0f);
        HFMOOd6dn2.HFMOOd6dn(-4.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 8.0f);
        H6OWkXZ5h.efpUr(HFMOOd6dn2, -4.0f, 10.0f, 4.0f, 4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(20.0f, 20.0f);
        HFMOOd6dn2.HFMOOd6dn(-4.0f);
        HFMOOd6dn2.LyrUgTu(-4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        lwH0w.LjzdkTaiR(HFMOOd6dn2, 20.0f, 14.0f, -4.0f, -4.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(20.0f, 8.0f);
        H6OWkXZ5h.efpUr(HFMOOd6dn2, -4.0f, 16.0f, 4.0f, 4.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        u7AVZt5 = whjgU2;
        return whjgU2;
    }

    public static float nxY6Wnl(PoseTrack_gUo9vfan guo9vfan, Float f) {
        Integer num = guo9vfan.qLct9R1Ik.f6rOkeW;
        Object obj = null;
        if (num != null) {
            int intValue = num.intValue();
            Iterator it = guo9vfan.VqSO4Lt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((R7ZJN) next).f6rOkeW == intValue) {
                    obj = next;
                    break;
                }
            }
            obj = (R7ZJN) obj;
        }
        return (obj == null || f == null) ? guo9vfan.LyrUgTu.whjgU : f.floatValue();
    }

    public static oCnYhsj pCMOplmOO(oCnYhsj ocnyhsj) {
        uWihpkBN uwihpkbn = EffectDef_r20.ul9uLJUM;
        UI_UCRH6ME ucrh6me = UI_UCRH6ME.yzolvGg;
        if (EffectDef_wUzRf.u7AVZt5(ocnyhsj.whjgU, 12884901888L)) {
            w6CpRf w6cprf = (w6CpRf) ocnyhsj;
            uWihpkBN uwihpkbn2 = w6cprf.ul9uLJUM;
            if (!wZgCypW(uwihpkbn2, uwihpkbn)) {
                return new w6CpRf(w6cprf.f6rOkeW, w6cprf.pCMOplmOO, uwihpkbn, JDp16(LyrUgTu((float[]) ucrh6me.AAWjF6fH, uwihpkbn2.f6rOkeW(), uwihpkbn.f6rOkeW()), w6cprf.ADIKda), w6cprf.QVd7WzeM, w6cprf.LyrUgTu, w6cprf.l844Z, w6cprf.UgSSdblux, w6cprf.HFMOOd6dn, -1);
            }
        }
        return ocnyhsj;
    }

    public static float qLct9R1Ik(double d) {
        float f = (float) d;
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return f;
        }
        Analytics_hLre3N.wZgCypW("Nonfinite PLY value");
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static final float[] rDKpR1(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        return fArr2;
    }

    public static String rGxYDgGQl(int i, int i2) {
        if (i2 <= 0) {
            return String.valueOf(i);
        }
        long HyZdy = HyZdy(i2);
        long abs = Math.abs(i);
        return (i < 0 ? "-" : "") + (abs / HyZdy) + "." + FrFCZD.RJNeFuOXC(i2, String.valueOf(abs % HyZdy));
    }

    public static PoseTrack_gUo9vfan rj2oTU(PoseTrack_gUo9vfan guo9vfan, Float f) {
        guo9vfan.getClass();
        if (f == null) {
            Integer num = guo9vfan.qLct9R1Ik.f6rOkeW;
            Object obj = null;
            if (num != null) {
                int intValue = num.intValue();
                Iterator it = guo9vfan.VqSO4Lt.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((R7ZJN) next).f6rOkeW == intValue) {
                        obj = next;
                        break;
                    }
                }
                obj = (R7ZJN) obj;
            }
            if (obj != null) {
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31), null, null, null, null, null, null, null, null, null, 134086655);
            }
        }
        return guo9vfan;
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = kYyJL6z;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Expand", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(4.0f, 20.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(4.0f, 22.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(4.0f, 4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 9.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.ADIKda(-4.0f, -4.0f);
        ol8hshfc.ADIKda(-4.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.pCMOplmOO(8.0f, 15.0f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.ADIKda(4.0f, -4.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        kYyJL6z = whjgU2;
        return whjgU2;
    }

    public static int udFZ2CUi(int i, int i2) {
        int i3;
        if (i < 0 || i >= 3 || i2 < 0 || (i3 = i2 >> 1) >= 19) {
            return -1;
        }
        int i4 = LyrUgTu[i];
        if (i4 == 44100) {
            int i5 = qLct9R1Ik[i3] + (i2 & 1);
            return i5 + i5;
        }
        int i6 = VqSO4Lt[i3];
        return i4 == 32000 ? i6 * 6 : i6 * 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x031f, code lost:
    
        r8.rinpGNjq6(-742793771);
        UI_r6 = r21.Ttgigzj();
        r0 = r8.HFMOOd6dn(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0333, code lost:
    
        if ((r17 & 896) != 256) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0335, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0338, code lost:
    
        r0 = (r0 | r1) | r8.ADIKda(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0340, code lost:
    
        if (r9 != 32) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0342, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0345, code lost:
    
        r0 = r0 | r1;
        r1 = r8.NypfFTf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x034a, code lost:
    
        if (r0 != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x034c, code lost:
    
        if (r1 != r13) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x035f, code lost:
    
        r5 = r8;
        defpackage.Timeline_L4D3H2.f6rOkeW(UI_r6, (defpackage.OeH2scV0n) r1, false, null, false, r5, 0, 28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x036c, code lost:
    
        r5.VqSO4Lt(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0378, code lost:
    
        r5.VqSO4Lt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x037b, code lost:
    
        if (r16 != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x037d, code lost:
    
        r5.rinpGNjq6(-1075480629);
        defpackage.PoseTrack_SOH0xex.whjgU(r21.NLwVxJjvL(), null, defpackage.XcKdE5p6S.nxY6Wnl, defpackage.EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0, null, 0, 0, false, 0, 0, null, null, r29, 24960, 0, 262122);
        r5 = r29;
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03b4, code lost:
    
        r5.VqSO4Lt(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x03b8, code lost:
    
        r5.rinpGNjq6(1015955439);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x034e, code lost:
    
        r0 = new defpackage.UI_l9NrQ9(r28, r10, r27, r12, 13);
        r8.IlzY9q(r0);
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0344, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0337, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0370, code lost:
    
        r5 = r8;
        r5.rinpGNjq6(-1555491597);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02fd, code lost:
    
        r5 = r1;
        r1 = r3;
        r0 = new defpackage.QFeW8(r1, r26, r27, r12, r5, r0);
        r16 = r1;
        r10 = r26;
        r12 = r5;
        r8.IlzY9q(r0);
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02e7, code lost:
    
        r5 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c0, code lost:
    
        if (EffectDef_r20 != null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c2, code lost:
    
        r4 = r21.Q5K9j2MhL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02c7, code lost:
    
        r4 = r21.fInga0ew();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x028d, code lost:
    
        r8 = r5;
        r3 = r16;
        r11 = true;
        r14 = false;
        r8.rinpGNjq6(-838106092);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0264, code lost:
    
        defpackage.v9PYFr2V.rGxYDgGQl(r14, r5, r14, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0249, code lost:
    
        r5.tbvUv();
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a0, code lost:
    
        EffectDef_r20 = r4;
        r8 = r5;
        r3 = r16;
        r11 = true;
        r14 = false;
        r8.rinpGNjq6(-1555491597);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01f5, code lost:
    
        defpackage.v9PYFr2V.rGxYDgGQl(r8, r5, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01f3, code lost:
    
        r17 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01cf, code lost:
    
        r5.tbvUv();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018b, code lost:
    
        defpackage.Timeline_L4D3H2.lfEweIeJ(r21.rU35RGD(), null, r5, 0, 2);
        r7 = defpackage.CLSlJ9DB.f6rOkeW(new defpackage.xCKivj(4.0f, true, new defpackage.EffectDef_bnwYWoiN(3, 0)), defpackage.DepthMeshTextureRenderer.O6GpiiET, r5, 54);
        r8 = java.lang.Long.hashCode(r5.UhKhm3qDn);
        r9 = r5.yzolvGg();
        r10 = defpackage.Ag92vGOx1.f6rOkeW;
        r3 = defpackage.EffectDef_wMIEmhTEE.hnbcH(r5, r10);
        defpackage.msyZfDThs.whjgU.getClass();
        r16 = UI_r6;
        UI_r6 = defpackage.aeKBw8qF.whjgU;
        r5.WfEYtijf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01c9, code lost:
    
        if (r5.w1oFEcp8 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01cb, code lost:
    
        r5.ETXmI(UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d2, code lost:
    
        r11 = defpackage.aeKBw8qF.UgSSdblux;
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r11, r7);
        r7 = defpackage.aeKBw8qF.l844Z;
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r7, r9);
        r9 = defpackage.aeKBw8qF.HFMOOd6dn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01e0, code lost:
    
        if (r5.w1oFEcp8 != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e2, code lost:
    
        r17 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f0, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.NypfFTf(), java.lang.Integer.valueOf(r8)) != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f8, code lost:
    
        r8 = defpackage.aeKBw8qF.ul9uLJUM;
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fd, code lost:
    
        if (r4 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ff, code lost:
    
        r5.rinpGNjq6(-1552562717);
        r3 = defpackage.EffectDef_lr.HyZdy(r4.f6rOkeW, r5);
        r3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(defpackage.EffectDef_dw.kYyJL6z(androidx.compose.foundation.layout.K1RHrz.K9OlLG(r10, 64.0f, 48.0f), defpackage.kw71SC.whjgU(8.0f)), defpackage.XcKdE5p6S.wZgCypW, defpackage.EffectDef_vg0.l844Z);
        r10 = defpackage.wu3fxQOM.ul9uLJUM(defpackage.DepthMeshTextureRenderer.QVd7WzeM, false);
        r14 = java.lang.Long.hashCode(r5.UhKhm3qDn);
        r15 = r5.yzolvGg();
        r3 = defpackage.EffectDef_wMIEmhTEE.hnbcH(r5, r3);
        r5.WfEYtijf();
        EffectDef_r20 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0243, code lost:
    
        if (r5.w1oFEcp8 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0245, code lost:
    
        r5.ETXmI(UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x024c, code lost:
    
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r11, r10);
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r7, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0254, code lost:
    
        if (r5.w1oFEcp8 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0262, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.NypfFTf(), java.lang.Integer.valueOf(r14)) != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0267, code lost:
    
        defpackage.UI_s6jImW7A.qLct9R1Ik(r5, r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x026a, code lost:
    
        if (r3 == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x026c, code lost:
    
        r5.rinpGNjq6(-834964614);
        r8 = r29;
        r3 = r16;
        r11 = true;
        r14 = false;
        defpackage.Timeline_an1.AAWjF6fH(r3, r21.rU35RGD(), androidx.compose.foundation.layout.K1RHrz.ezDzCv6, defpackage.pK9WRK.f6rOkeW, r8, 24960, 232);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0289, code lost:
    
        r8.VqSO4Lt(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0299, code lost:
    
        r8.VqSO4Lt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x029c, code lost:
    
        r8.VqSO4Lt(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02b8, code lost:
    
        if (((java.lang.Boolean) r1.getValue()).booleanValue() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02ba, code lost:
    
        r4 = r21.aTUyazfxp();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02be, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02cc, code lost:
    
        r4 = ((r8.HFMOOd6dn(r1) | r8.HFMOOd6dn(r0)) | r8.pCMOplmOO(r3)) | r8.ADIKda(r26);
        r9 = r17 & org.mozilla.javascript.Token.DOT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02e3, code lost:
    
        if (r9 != 32) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02e5, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e8, code lost:
    
        r4 = (r4 | r5) | r8.ADIKda(r12);
        r5 = r8.NypfFTf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02f2, code lost:
    
        if (r4 != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02f4, code lost:
    
        if (r5 != r13) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02f8, code lost:
    
        r12 = r1;
        r10 = r26;
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x030f, code lost:
    
        defpackage.Timeline_L4D3H2.f6rOkeW(r7, (defpackage.OeH2scV0n) r5, false, null, false, r8, 0, 28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x031d, code lost:
    
        if (EffectDef_r20 == null) goto L140;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(Model3D_eCfmV ecfmv, String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        clnTCv2M clntcv2m;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        Object obj;
        boolean Ads_z;
        Map map;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        String str2 = ecfmv.VqSO4Lt;
        str.getClass();
        a9wpCYS2.tGbU5au(-868157357);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int i3 = i2;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context = (Context) a9wpCYS2.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS2);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS2);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str2);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str2);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf3;
            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(bcoboemnl3) | a9wpCYS2.HFMOOd6dn(bcoboemnl4) | a9wpCYS2.ADIKda(umloksz) | a9wpCYS2.ADIKda(context) | a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(clntcv2m2) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf4 == ss1Var) {
                clntcv2m = clntcv2m2;
                NypfFTf4 = new ddm1RwU(umloksz, bcoboemnl3, bcoboemnl4, context, clntcv2m, nxY6Wnl, nxY6Wnl2, 1);
                bcoboemnl = bcoboemnl3;
                bcoboemnl2 = bcoboemnl4;
                a9wpCYS2.IlzY9q(NypfFTf4);
            } else {
                clntcv2m = clntcv2m2;
                bcoboemnl2 = bcoboemnl4;
                bcoboemnl = bcoboemnl3;
            }
            puAd90CU YjE2wtb2 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) NypfFTf4, a9wpCYS2, 0);
            Iterator it = ecfmv.ul9uLJUM.ADIKda.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj).f6rOkeW, str)) {
                        break;
                    }
                }
            }
            kwxop kwxopVar = (kwxop) obj;
            tvAmOQAiJ tvamoqaij = (kwxopVar == null || (map = kwxopVar.l844Z) == null) ? null : (tvAmOQAiJ) map.get("baseColorTexture");
            int i4 = 0;
            while (true) {
                if (i4 >= 4) {
                    Ads_z = true;
                    break;
                }
                String AAWjF6fH2 = x81uH1X.AAWjF6fH("baseColorFactor.", "rgba".charAt(i4));
                if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':') || FrFCZD.M2b6zB(AAWjF6fH2) || FrFCZD.EdgpIq(AAWjF6fH2, ':')) {
                    break;
                }
                if (!ecfmv.DeqBrqJkz("mat:" + str + ":" + AAWjF6fH2)) {
                    Ads_z = false;
                    break;
                }
                i4++;
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        a9wpCYS2.VIhQS3();
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new t37QmxP(ecfmv, str, dlg4i, i, 4);
        }
    }

    public static FUSQDn v1apS(String str, Analytics_hLre3N hlre3n) {
        GLRender_LGOwEirfL whjgU2 = FUSQDn.whjgU(mwBAfJ.class);
        whjgU2.AAWjF6fH = 1;
        whjgU2.whjgU(CWnn3LT3.whjgU(Context.class));
        whjgU2.wZgCypW = new MLInfer_ZNhSUO(str, 5, hlre3n);
        return whjgU2.ezDzCv6();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r1.equals("short") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        return defpackage.S4qHje.SHORT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r1.equals("int32") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        return defpackage.S4qHje.INT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        if (r1.equals("int16") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r1.equals("float") != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        return defpackage.S4qHje.FLOAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r1.equals("uint") != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        return defpackage.S4qHje.UINT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r1.equals("int8") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        return defpackage.S4qHje.CHAR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        if (r1.equals("char") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
    
        if (r1.equals("int") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
    
        if (r1.equals("float64") != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        return defpackage.S4qHje.DOUBLE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007a, code lost:
    
        if (r1.equals("float32") != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r1.equals("ushort") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        return defpackage.S4qHje.USHORT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
    
        if (r1.equals("uint32") != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0099, code lost:
    
        if (r1.equals("uint16") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1.equals("uint8") != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a4, code lost:
    
        if (r1.equals("double") != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        return defpackage.S4qHje.UCHAR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r1.equals("uchar") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static S4qHje vnhhF08tq(String str) {
        switch (str.hashCode()) {
            case -1325958191:
                break;
            case -844996865:
                break;
            case -844996807:
                break;
            case -835943129:
                break;
            case -766443077:
                break;
            case -766442982:
                break;
            case 104431:
                break;
            case 3052374:
                break;
            case 3237417:
                break;
            case 3589978:
                break;
            case 97526364:
                break;
            case 100359764:
                break;
            case 100359822:
                break;
            case 109413500:
                break;
            case 111104331:
                break;
            case 111289374:
                break;
            default:
                EffectDef_mkhcLAB.Je7HgT("PLY property type ".concat(EffectDef_mkhcLAB.VIhQS3(str)));
                throw null;
        }
    }

    public static URTwCe9Pt wDcZsq(qXZ6b qxz6b, uv2HvE uv2hve) {
        uv2hve.getClass();
        return EffectDef_kpF3wsvz.efpUr(qxz6b.getKey(), uv2hve) ? eNIMli.ADIKda : qxz6b;
    }

    public static final float[] wG8XtF(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float UI_f7 = fArr[2];
        float f8 = fArr[5];
        float Ads_f9 = fArr[8];
        float f10 = (f5 * Ads_f9) - (f6 * f8);
        float f11 = (f6 * UI_f7) - (f4 * Ads_f9);
        float f12 = (f4 * f8) - (f5 * UI_f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = H6OWkXZ5h.YjE2wtb2(f2, Ads_f9, f3 * f8, f13);
        fArr2[4] = H6OWkXZ5h.YjE2wtb2(f3, UI_f7, Ads_f9 * f, f13);
        fArr2[5] = H6OWkXZ5h.YjE2wtb2(f, f8, UI_f7 * f2, f13);
        fArr2[6] = H6OWkXZ5h.YjE2wtb2(f3, f5, f2 * f6, f13);
        fArr2[7] = H6OWkXZ5h.YjE2wtb2(f, f6, f3 * f4, f13);
        fArr2[8] = H6OWkXZ5h.YjE2wtb2(f2, f4, f * f5, f13);
        return fArr2;
    }

    public static final boolean wZgCypW(uWihpkBN uwihpkbn, uWihpkBN uwihpkbn2) {
        if (uwihpkbn == uwihpkbn2) {
            return true;
        }
        return Math.abs(uwihpkbn.f6rOkeW - uwihpkbn2.f6rOkeW) < 0.001f && Math.abs(uwihpkbn.whjgU - uwihpkbn2.whjgU) < 0.001f;
    }

    public static trRDpaY whjgU(float f) {
        return new trRDpaY(Float.valueOf(f), EffectDef_uz.HFMOOd6dn, Float.valueOf(0.01f), 8);
    }

    public static Object yzolvGg(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(EffectDef_P7QN3tBz.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
