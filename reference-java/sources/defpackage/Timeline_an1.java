package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfDocument;
import android.os.Build;
import android.os.Process;
import android.text.InputFilter;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.draw.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Timeline_an1 {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ETXmI;
    public static PKZt48 LyrUgTu;
    public static PKZt48 QVd7WzeM;
    public static PKZt48 wZgCypW;
    public static PKZt48 yzolvGg;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(8), false, -677388722);
    public static final PoseTrack_I5TUgJER whjgU = new PoseTrack_I5TUgJER(new EffectDef_XjXER(9), false, -1918261141);
    public static final float[] ezDzCv6 = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
    public static final float[] ul9uLJUM = {TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6};
    public static final float[] l844Z = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public static final WorkMgr_kKz4q UgSSdblux = new WorkMgr_kKz4q(new zYXev9(6), 11, new kyv9TVr(28));
    public static final QU1NFV HFMOOd6dn = new QU1NFV(18);
    public static final MLInfer_p40 pCMOplmOO = new MLInfer_p40(2);
    public static final UI_ap ADIKda = new UI_ap(24);

    public static final void A05T2PMh(float f, float f2, float f3, long j, GH189hEdB gH189hEdB) {
        float f4 = -f;
        float f5 = -f2;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), f3, 2, null, TimelineKeyframeEngine.ezDzCv6, 480);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), f3, 2, null, TimelineKeyframeEngine.ezDzCv6, 480);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), f3, 2, null, TimelineKeyframeEngine.ezDzCv6, 480);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), f3, 2, null, TimelineKeyframeEngine.ezDzCv6, 480);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r14 == defpackage.FIgRr.f6rOkeW) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AAWjF6fH(Graphics_d1CbL d1cbl, String str, xxxBs8 xxxbs8, pb3dsSK pb3dssk, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        Object obj;
        if ((i2 & 16) != 0) {
            pb3dssk = pK9WRK.whjgU;
        }
        pb3dsSK pb3dssk2 = pb3dssk;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(d1cbl);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (!HFMOOd6dn2) {
            obj = NypfFTf;
        }
        JCqpS3s1 jCqpS3s1 = new JCqpS3s1(d1cbl, (d1cbl.f6rOkeW.getWidth() << 32) | (d1cbl.f6rOkeW.getHeight() & 4294967295L));
        jCqpS3s1.HFMOOd6dn = 1;
        a9wpCYS.IlzY9q(jCqpS3s1);
        obj = jCqpS3s1;
        ADIKda((JCqpS3s1) obj, str, xxxbs8, pb3dssk2, a9wpCYS, i & 4194288);
    }

    public static final H2ruV ABtCvv(float[] fArr, long j, float f, float f2, H2ruV h2ruV) {
        double[] JDp16;
        fArr.getClass();
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        float[] fArr2 = new float[4];
        for (int i = 0; i < 4; i++) {
            fArr2[i] = (fArr[i + 8] * h2ruV.ezDzCv6) + (fArr[i + 4] * h2ruV.whjgU) + (fArr[i] * h2ruV.f6rOkeW) + fArr[i + 12];
        }
        if (Math.abs(fArr2[3]) < 1.0E-8f || (JDp16 = EffectDef_uz.JDp16(fArr)) == null) {
            return null;
        }
        float intBitsToFloat = ((Float.intBitsToFloat((int) (j >> 32)) * 2.0f) / f) - 1.0f;
        float intBitsToFloat2 = 1.0f - ((Float.intBitsToFloat((int) (j & 4294967295L)) * 2.0f) / f2);
        float f3 = fArr2[2] / fArr2[3];
        double[] dArr = new double[4];
        for (int i2 = 0; i2 < 4; i2++) {
            dArr[i2] = (JDp16[i2 + 8] * f3) + (JDp16[i2 + 4] * intBitsToFloat2) + (JDp16[i2] * intBitsToFloat) + JDp16[i2 + 12];
        }
        if (Math.abs(dArr[3]) < 1.0E-12d) {
            return null;
        }
        double d = dArr[0];
        double d2 = dArr[3];
        return new H2ruV((float) (d / d2), (float) (dArr[1] / d2), (float) (dArr[2] / d2));
    }

    public static final void ADIKda(bMLWfak7N bmlwfak7n, String str, xxxBs8 xxxbs8, pb3dsSK pb3dssk, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
        a9wpCYS.tGbU5au(1142754848);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(bmlwfak7n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(djrprtrj) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(pb3dssk) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ul9uLJUM(1.0f) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(null) ? 1048576 : 524288;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            xxxBs8 xxxbs82 = Ag92vGOx1.f6rOkeW;
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (str != null) {
                a9wpCYS.rinpGNjq6(1899234820);
                boolean Ads_z = (i2 & Token.DOT) == 32;
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (Ads_z || NypfFTf == ss1Var) {
                    NypfFTf = new kBLQA7O(str, 13);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                xxxbs82 = PoseTrack_JJERC.f6rOkeW(xxxbs82, false, (dLG4I) NypfFTf);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(1899393602);
                a9wpCYS.VqSO4Lt(false);
            }
            xxxBs8 ul9uLJUM2 = MediaCodec_X5PRUel.ul9uLJUM(EffectDef_dw.u7AVZt5(xxxbs8.l844Z(xxxbs82)), bmlwfak7n, pb3dssk, null, 2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = PoseTrack_Onhx0.pCMOplmOO;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf2;
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ul9uLJUM2);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(bmlwfak7n, str, xxxbs8, pb3dssk, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        r1 = android.app.Application.getProcessName();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xhH7UL1 BeCsUfuE(Context context) {
        Object obj;
        String JDp16;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList wDcZsq = wDcZsq(context);
        int size = wDcZsq.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = wDcZsq.get(i);
            i++;
            if (((xhH7UL1) obj).whjgU == myPid) {
                break;
            }
        }
        xhH7UL1 xhh7ul1 = (xhH7UL1) obj;
        if (xhh7ul1 != null) {
            return xhh7ul1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            JDp16 = Process.myProcessName();
            JDp16.getClass();
        } else if ((i2 < 28 || JDp16 == null) && (JDp16 = EffectDef_wUzRf.JDp16()) == null) {
            JDp16 = "";
        }
        return new xhH7UL1(myPid, 0, JDp16, false);
    }

    public static final int CaRhJh1(IuXBIv8 iuXBIv8) {
        List list = iuXBIv8.QVd7WzeM;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((PoseTrack_YlTQSAJ) list.get(i2)).yzolvGg;
        }
        return (i / list.size()) + iuXBIv8.VqSO4Lt;
    }

    public static float DeqBrqJkz(HsZSY hsZSY, long j, long j2) {
        hsZSY.getClass();
        return (Math.max(0L, j2 - j) * hsZSY.whjgU) + (hsZSY.ul9uLJUM * 1000.0f);
    }

    public static final void ETXmI(PoseTrack_I5TUgJER i5TUgJER, String str, String str2, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        str.getClass();
        str2.getClass();
        dlg4i.getClass();
        a9wpCYS3.tGbU5au(-1965058995);
        int i2 = i | (a9wpCYS3.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS3.HFMOOd6dn(str2) ? 2048 : 1024) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 16384 : 8192);
        int i3 = 131072;
        if ((i & 196608) == 0) {
            i2 |= a9wpCYS3.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT;
        }
        boolean z2 = true;
        if (a9wpCYS3.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            float f = 1.0f;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 36.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS3, 48);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, qLct9R1Ik);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
            i5TUgJER.invoke(a9wpCYS3, 6);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.rj2oTU(Ag92vGOx1.f6rOkeW, 2.0f));
            a9wpCYS3.rinpGNjq6(-1345203720);
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(Boolean.FALSE, str), new DataModel_yluye(Boolean.TRUE, str2))) {
                boolean booleanValue = ((Boolean) yluyeVar.ADIKda).booleanValue();
                String str3 = (String) yluyeVar.AAWjF6fH;
                boolean z3 = booleanValue == Ads_z ? z2 : false;
                xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(new LayoutWeightElement(f, z2), 32.0f), kw71SC.whjgU(6.0f));
                wiscaxPx wiscaxpx = new wiscaxPx(3);
                boolean pCMOplmOO2 = ((458752 & i2) == i3 ? z2 : false) | a9wpCYS3.pCMOplmOO(booleanValue);
                Object NypfFTf = a9wpCYS3.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (pCMOplmOO2 || NypfFTf == ss1Var) {
                    NypfFTf = new QVZ6rHbb6(7, dlg4i, booleanValue);
                    a9wpCYS3.IlzY9q(NypfFTf);
                }
                xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z, false, null, wiscaxpx, (OeH2scV0n) NypfFTf, 11);
                boolean pCMOplmOO3 = a9wpCYS3.pCMOplmOO(z3);
                Object NypfFTf2 = a9wpCYS3.NypfFTf();
                if (pCMOplmOO3 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new tWZdrgNAJ(14, z3);
                    a9wpCYS3.IlzY9q(NypfFTf2);
                }
                xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf2);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW3);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS3.WfEYtijf();
                if (a9wpCYS3.w1oFEcp8) {
                    a9wpCYS3.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS3.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
                boolean Ads_z4 = z2;
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                AudioDecodeAAC_Merged.pCMOplmOO(str3, null, z3 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), z3 ? ZSYDwg6.K9OlLG : ZSYDwg6.yzolvGg, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS4, 3072, 994);
                a9wpCYS4.VqSO4Lt(Ads_z4);
                z2 = Ads_z4;
                a9wpCYS3 = a9wpCYS4;
                f = 1.0f;
                i3 = 131072;
            }
            a9wpCYS2 = a9wpCYS3;
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(z2);
        } else {
            a9wpCYS2 = a9wpCYS3;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dFDrTw0(i5TUgJER, str, str2, Ads_z, dlg4i, i, 3);
        }
    }

    public static Float EdgpIq(hykPaUvU hykpauvu, String str, long j, HsZSY hsZSY, long j2, Timeline_DK9QFO dk9qfo) {
        str.getClass();
        hsZSY.getClass();
        List UgSSdblux2 = hykpauvu.UgSSdblux(str, "time:remap");
        boolean Ads_z = false;
        if (dk9qfo != null && dk9qfo.f6rOkeW(str, "time:remap")) {
            Ads_z = true;
        }
        Float f = null;
        if (UgSSdblux2.isEmpty() && !Ads_z) {
            return null;
        }
        if (Ads_z && dk9qfo != null) {
            f = dk9qfo.l844Z(hykpauvu, str, "time:remap", j2, new Timeline_OFsoWC1J7(UgSSdblux2, hsZSY, j));
        }
        float floatValue = f != null ? f.floatValue() : DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux2, j2, DeqBrqJkz(hsZSY, j, j2));
        return Math.abs(floatValue) <= Float.MAX_VALUE ? Float.valueOf(floatValue) : Float.valueOf(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux2, j2, DeqBrqJkz(hsZSY, j, j2)));
    }

    public static final void HFMOOd6dn(tVNqZI tvnqzi, PoseTrack_gUo9vfan guo9vfan, Rm7UYhg rm7UYhg, float f, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        tVNqZI tvnqzi2;
        d1j8kzvbl v1apS;
        PoYYKj poYYKj;
        Object x97Gr705l;
        String str;
        guo9vfan.getClass();
        rm7UYhg.getClass();
        dlg4i.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(-2070052531);
        int i2 = i | (a9wpCYS.HFMOOd6dn(tvnqzi) ? 4 : 2) | (a9wpCYS.ADIKda(guo9vfan) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            MLInfer_qojzka l844Z2 = tvnqzi.l844Z();
            if (l844Z2 == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    poYYKj = new PoYYKj(tvnqzi, guo9vfan, rm7UYhg, f, dlg4i, xxxbs8, i, 0);
                    v1apS.ul9uLJUM = poYYKj;
                }
                return;
            }
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(rm7UYhg, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Object obj2 = (umLoksz) NypfFTf;
            String str2 = guo9vfan.f6rOkeW;
            boolean ADIKda2 = ((i2 & 14) == 4) | a9wpCYS.ADIKda(guo9vfan) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | ((i2 & 7168) == 2048) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.ADIKda(obj2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj) {
                str = str2;
                x97Gr705l = new PoseTrack_X97Gr705l(tvnqzi, guo9vfan, f, obj2, nxY6Wnl, nxY6Wnl2, 1);
                tvnqzi2 = tvnqzi;
                a9wpCYS.IlzY9q(x97Gr705l);
            } else {
                tvnqzi2 = tvnqzi;
                x97Gr705l = NypfFTf2;
                str = str2;
            }
            xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(xxxbs8, tvnqzi2, str, (PointerInputEventHandler) x97Gr705l);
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
            AQxJ86p36 whjgU3 = l844Z2.whjgU();
            List<nQ7HfUn> list = l844Z2.f6rOkeW;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
            for (nQ7HfUn nq7hfun : list) {
                linkedHashMap.put(nq7hfun.f6rOkeW, nq7hfun.ul9uLJUM);
            }
            int i3 = i2 << 3;
            EffectDef_b22.l844Z(whjgU3, linkedHashMap, guo9vfan, rm7UYhg, f, tvnqzi2.UgSSdblux(), K1RHrz.ezDzCv6, null, a9wpCYS, (i3 & 896) | 1572864 | (i3 & 7168) | (i3 & 57344), Token.CATCH);
            a9wpCYS.VqSO4Lt(true);
        } else {
            tvnqzi2 = tvnqzi;
            a9wpCYS.VIhQS3();
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            poYYKj = new PoYYKj(tvnqzi2, guo9vfan, rm7UYhg, f, dlg4i, xxxbs8, i, 1);
            v1apS.ul9uLJUM = poYYKj;
        }
    }

    public static final long HyZdy(float f, long j, long j2) {
        km9F04xb km9f04xb = JUCKfGo.kYyJL6z;
        long whjgU2 = FLGa5.whjgU(j, km9f04xb);
        long whjgU3 = FLGa5.whjgU(j2, km9f04xb);
        float l844Z2 = FLGa5.l844Z(whjgU2);
        float ADIKda2 = FLGa5.ADIKda(whjgU2);
        float pCMOplmOO2 = FLGa5.pCMOplmOO(whjgU2);
        float UgSSdblux2 = FLGa5.UgSSdblux(whjgU2);
        float l844Z3 = FLGa5.l844Z(whjgU3);
        float ADIKda3 = FLGa5.ADIKda(whjgU3);
        float pCMOplmOO3 = FLGa5.pCMOplmOO(whjgU3);
        float UgSSdblux3 = FLGa5.UgSSdblux(whjgU3);
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return FLGa5.whjgU(wZgCypW(AudioDecodeAAC_Merged.Nz1TwXGk(ADIKda2, ADIKda3, f), AudioDecodeAAC_Merged.Nz1TwXGk(pCMOplmOO2, pCMOplmOO3, f), AudioDecodeAAC_Merged.Nz1TwXGk(UgSSdblux2, UgSSdblux3, f), AudioDecodeAAC_Merged.Nz1TwXGk(l844Z2, l844Z3, f), km9f04xb), FLGa5.HFMOOd6dn(j2));
    }

    public static final PKZt48 IexGxNR() {
        PKZt48 pKZt48 = wZgCypW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Grain", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(10.0f, 12.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 8.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 16.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 8.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 16.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 12.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 8.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 4.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wZgCypW = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 JDp16() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(11.0f, 21.0f);
        ol8hshfc.HFMOOd6dn(-1.0f);
        ol8hshfc.ADIKda(1.0f, -7.0f);
        ol8hshfc.UgSSdblux(7.5f);
        ol8hshfc.l844Z(-0.58f, TimelineKeyframeEngine.ezDzCv6, -0.57f, -0.32f, -0.38f, -0.66f);
        ol8hshfc.l844Z(0.19f, -0.34f, 0.05f, -0.08f, 0.07f, -0.12f);
        ol8hshfc.ul9uLJUM(8.48f, 10.94f, 10.42f, 7.54f, 13.0f, 3.0f);
        ol8hshfc.HFMOOd6dn(1.0f);
        ol8hshfc.ADIKda(-1.0f, 7.0f);
        ol8hshfc.HFMOOd6dn(3.5f);
        ol8hshfc.l844Z(0.49f, TimelineKeyframeEngine.ezDzCv6, 0.56f, 0.33f, 0.47f, 0.51f);
        ol8hshfc.ADIKda(-0.07f, 0.15f);
        ol8hshfc.ul9uLJUM(12.96f, 17.55f, 11.0f, 21.0f, 11.0f, 21.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static PoseTrack_gUo9vfan K9OlLG(long j, long j2, Timeline_DK9QFO dk9qfo, PoseTrack_gUo9vfan guo9vfan, hykPaUvU hykpauvu, String str) {
        Float EdgpIq;
        guo9vfan.getClass();
        str.getClass();
        if (guo9vfan.O6GpiiET == null) {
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
            if (obj != null && (EdgpIq = EdgpIq(hykpauvu, str, j, guo9vfan.qLct9R1Ik, j2, dk9qfo)) != null) {
                return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, HsZSY.f6rOkeW(guo9vfan.qLct9R1Ik, null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, EdgpIq, 15), null, null, null, null, null, null, null, null, null, 134086655);
            }
        }
        return guo9vfan;
    }

    public static final long LjzdkTaiR(long j, long j2) {
        float f;
        float f2;
        long whjgU2 = FLGa5.whjgU(j, FLGa5.HFMOOd6dn(j2));
        float l844Z2 = FLGa5.l844Z(j2);
        float l844Z3 = FLGa5.l844Z(whjgU2);
        float f3 = 1.0f - l844Z3;
        float f4 = (l844Z2 * f3) + l844Z3;
        float ADIKda2 = FLGa5.ADIKda(whjgU2);
        float ADIKda3 = FLGa5.ADIKda(j2);
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (f4 == TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        } else {
            f = (((ADIKda3 * l844Z2) * f3) + (ADIKda2 * l844Z3)) / f4;
        }
        float pCMOplmOO2 = FLGa5.pCMOplmOO(whjgU2);
        float pCMOplmOO3 = FLGa5.pCMOplmOO(j2);
        if (f4 == TimelineKeyframeEngine.ezDzCv6) {
            f2 = 0.0f;
        } else {
            f2 = (((pCMOplmOO3 * l844Z2) * f3) + (pCMOplmOO2 * l844Z3)) / f4;
        }
        float UgSSdblux2 = FLGa5.UgSSdblux(whjgU2);
        float UgSSdblux3 = FLGa5.UgSSdblux(j2);
        if (f4 != TimelineKeyframeEngine.ezDzCv6) {
            f5 = (((UgSSdblux3 * l844Z2) * f3) + (UgSSdblux2 * l844Z3)) / f4;
        }
        return wZgCypW(f, f2, f5, f4, FLGa5.HFMOOd6dn(j2));
    }

    public static final void LyrUgTu(final String str, final String str2, final ArrayList arrayList, final qR9uKQjPj qr9ukqjpj, final dLG4I dlg4i, final String str3, final dLG4I dlg4i2, final OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        str2.getClass();
        qr9ukqjpj.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(675579499);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.ADIKda(arrayList) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(qr9ukqjpj) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dlg4i2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(oeH2scV0n) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i2 & 1, (38347923 & i2) != 38347922)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            final ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                UkuYJhI ukuYJhI = (UkuYJhI) obj;
                if (ukuYJhI.f6rOkeW() && qr9ukqjpj.f6rOkeW.contains(ukuYJhI.f6rOkeW)) {
                    arrayList2.add(obj);
                }
            }
            final ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (((UkuYJhI) obj2).f6rOkeW()) {
                    arrayList3.add(obj2);
                }
            }
            final boolean Ads_z = !arrayList3.isEmpty() && arrayList2.size() == arrayList3.size();
            PoseTrack_rfFmAGly.f6rOkeW(oeH2scV0n2, null, PoseTrack_rfFmAGly.UgSSdblux(6, 2, a9wpCYS), TimelineKeyframeEngine.ezDzCv6, false, kw71SC.ezDzCv6(16.0f, 16.0f, 12), XcKdE5p6S.LyrUgTu, 0L, 0L, EffectDef_vg0.f6rOkeW, null, null, EffectDef_ahYTF0COw.ABtCvv(1256019785, new GDlMcAC() { // from class: WpugH2dS6
                /* JADX WARN: Code restructure failed: missing block: B:29:0x02b5, code lost:
                
                    if (r12 == r5) goto L40;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v18 */
                /* JADX WARN: Type inference failed for: r1v7 */
                /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    Object obj6;
                    OeH2scV0n oeH2scV0n3;
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    boolean z2;
                    boolean z3;
                    clnTCv2M clntcv2m2;
                    int i5;
                    ArrayList arrayList4;
                    boolean Ads_z4;
                    final qR9uKQjPj qr9ukqjpj2;
                    final dLG4I dlg4i3;
                    Object obj7;
                    int i6;
                    boolean z5;
                    byte Ads_b;
                    Ag92vGOx1 ag92vGOx1;
                    ?? r1;
                    clnTCv2M clntcv2m3;
                    float f;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    qR9uKQjPj qr9ukqjpj3;
                    boolean z6;
                    boolean HFMOOd6dn2;
                    Object tvhot;
                    qR9uKQjPj qr9ukqjpj4;
                    Rn7KVJ rn7KVJ;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
                    dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
                    Rn7KVJ rn7KVJ3 = DepthMeshTextureRenderer.O6GpiiET;
                    ((PoseTrack_jmuqr) obj3).getClass();
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 16.0f, 7);
                        clnTCv2M clntcv2m4 = clnTCv2M.this;
                        boolean ADIKda2 = a9wpCYS3.ADIKda(clntcv2m4);
                        Object NypfFTf = a9wpCYS3.NypfFTf();
                        Object obj8 = FIgRr.f6rOkeW;
                        if (ADIKda2 || NypfFTf == obj8) {
                            NypfFTf = new cjz9J6(3, clntcv2m4);
                            a9wpCYS3.IlzY9q(NypfFTf);
                        }
                        xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(qLct9R1Ik, false, (dLG4I) NypfFTf);
                        gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW3 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS3, 0);
                        int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW2);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n4 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(oeH2scV0n4);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi4);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH);
                        xxxBs8 VqSO4Lt = androidx.compose.foundation.layout.MediaCodec_X5PRUel.VqSO4Lt(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 16.0f, 6.0f, 6.0f, 6.0f);
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ3, a9wpCYS3, 54);
                        int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, VqSO4Lt);
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(oeH2scV0n4);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg3);
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi4);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH2);
                        int i7 = FLGa5.LyrUgTu;
                        long j = FLGa5.l844Z;
                        long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(14);
                        ZSYDwg6 zSYDwg6 = ZSYDwg6.LyrUgTu;
                        PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                        clnTCv2M clntcv2m5 = clntcv2m4;
                        Rn7KVJ rn7KVJ4 = rn7KVJ2;
                        PoseTrack_SOH0xex.whjgU(str, jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, false), j, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS3, 1597824, 24960, 241576);
                        PKZt48 pKZt48 = EffectDef_P7QN3tBz.O6GpiiET;
                        if (pKZt48 == null) {
                            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int Ads_i8 = eYdkT.f6rOkeW;
                            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                            oL8HshFc ol8hshfc = new oL8HshFc();
                            ol8hshfc.AAWjF6fH(12.0f, 4.0f);
                            ol8hshfc.ADIKda(-1.41f, 1.41f);
                            ol8hshfc.pCMOplmOO(16.17f, 11.0f);
                            ol8hshfc.UgSSdblux(4.0f);
                            ol8hshfc.LyrUgTu(2.0f);
                            ol8hshfc.HFMOOd6dn(12.17f);
                            ol8hshfc.ADIKda(-5.58f, 5.59f);
                            ol8hshfc.pCMOplmOO(12.0f, 20.0f);
                            ol8hshfc.ADIKda(8.0f, -8.0f);
                            ol8hshfc.ezDzCv6();
                            d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                            pKZt48 = d5fsfvv1s.whjgU();
                            EffectDef_P7QN3tBz.O6GpiiET = pKZt48;
                        }
                        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                        PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx12, 14.0f), XcKdE5p6S.vnhhF08tq, a9wpCYS3, 3504, 0);
                        PoseTrack_SOH0xex.whjgU(str2, jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true), j, EffectDef_swMCD5Wa.kYyJL6z(14), null, zSYDwg6, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS3, 1597824, 24960, 241576);
                        xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx12, 36.0f), kw71SC.whjgU(18.0f));
                        ArrayList arrayList5 = arrayList3;
                        boolean z7 = !arrayList5.isEmpty();
                        wiscaxPx wiscaxpx = new wiscaxPx(0);
                        qR9uKQjPj qr9ukqjpj5 = qr9ukqjpj;
                        boolean ADIKda3 = a9wpCYS3.ADIKda(qr9ukqjpj5) | a9wpCYS3.ADIKda(arrayList5);
                        dLG4I dlg4i4 = dlg4i;
                        boolean HFMOOd6dn3 = ADIKda3 | a9wpCYS3.HFMOOd6dn(dlg4i4);
                        boolean z8 = Ads_z;
                        boolean pCMOplmOO2 = HFMOOd6dn3 | a9wpCYS3.pCMOplmOO(z8);
                        Object NypfFTf2 = a9wpCYS3.NypfFTf();
                        if (pCMOplmOO2) {
                            obj6 = obj8;
                        } else {
                            obj6 = obj8;
                        }
                        NypfFTf2 = new NndLk2(qr9ukqjpj5, arrayList5, dlg4i4, z8);
                        a9wpCYS3.IlzY9q(NypfFTf2);
                        xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z2, z7, null, wiscaxpx, (OeH2scV0n) NypfFTf2, 10), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                        int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, K9OlLG);
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            oeH2scV0n3 = oeH2scV0n4;
                            a9wpCYS3.ETXmI(oeH2scV0n3);
                        } else {
                            oeH2scV0n3 = oeH2scV0n4;
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg4);
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                            b4nhmkOZi = b4nhmkOZi4;
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi);
                        } else {
                            b4nhmkOZi = b4nhmkOZi4;
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = b4nhmkOZi;
                        OeH2scV0n oeH2scV0n5 = oeH2scV0n3;
                        dLG4I dlg4i5 = dlg4i4;
                        qR9uKQjPj qr9ukqjpj6 = qr9ukqjpj5;
                        Object obj9 = obj6;
                        PoseTrack_SOH0xex.whjgU(z8 ? clntcv2m5.Ah6rduia() : clntcv2m5.xTirdsCZF(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597824, 0, 262058);
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        a9wpCYS4.VqSO4Lt(true);
                        a9wpCYS4.VqSO4Lt(true);
                        float f2 = 12.0f;
                        xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2), TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                        int UI_i9 = 3;
                        final byte b2 = 0;
                        float f3 = 6.0f;
                        int i10 = 6;
                        uTZMx f6rOkeW5 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(UI_i9, b2)), ncUaWNd, a9wpCYS4, 6);
                        int hashCode4 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                        SLvc5Mh yzolvGg5 = a9wpCYS4.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, qLct9R1Ik2);
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.w1oFEcp8) {
                            a9wpCYS4.ETXmI(oeH2scV0n5);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg5);
                        if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, b4nhmkOZi6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH4);
                        a9wpCYS4.rinpGNjq6(1177418304);
                        ArrayList krCyMP = BVWVeKmIb.krCyMP(arrayList, 5);
                        int size3 = krCyMP.size();
                        int i11 = 0;
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                        while (i11 < size3) {
                            int i12 = i11 + 1;
                            List list = (List) krCyMP.get(i11);
                            Rn7KVJ rn7KVJ5 = rn7KVJ4;
                            wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(new xCKivj(f3, true, new EffectDef_bnwYWoiN(UI_i9, b2)), rn7KVJ5, a9wpCYS5, i10);
                            int i13 = size3;
                            int hashCode5 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                            SLvc5Mh yzolvGg6 = a9wpCYS5.yzolvGg();
                            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ag92vGOx12);
                            msyZfDThs.whjgU.getClass();
                            float f4 = f2;
                            OeH2scV0n oeH2scV0n6 = aeKBw8qF.whjgU;
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.w1oFEcp8) {
                                a9wpCYS5.ETXmI(oeH2scV0n6);
                            } else {
                                a9wpCYS5.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW6);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg6);
                            PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode5))) {
                                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS5, hashCode5, b4nhmkOZi7);
                            }
                            Iterator qLct9R1Ik3 = v9PYFr2V.qLct9R1Ik(a9wpCYS5, hnbcH5, aeKBw8qF.ul9uLJUM, 2081509713, list);
                            PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                            while (qLct9R1Ik3.hasNext()) {
                                UkuYJhI ukuYJhI2 = (UkuYJhI) qLct9R1Ik3.next();
                                boolean f6rOkeW7 = ukuYJhI2.f6rOkeW();
                                oppTp4jub opptp4jub = ukuYJhI2.f6rOkeW;
                                if (f6rOkeW7) {
                                    qr9ukqjpj3 = qr9ukqjpj6;
                                    if (qr9ukqjpj3.f6rOkeW.contains(opptp4jub)) {
                                        z6 = true;
                                        clnTCv2M clntcv2m6 = clntcv2m5;
                                        String UhKhm3qDn = Timeline_an1.UhKhm3qDn(opptp4jub, clntcv2m6);
                                        boolean HFMOOd6dn4 = a9wpCYS6.HFMOOd6dn(ukuYJhI2);
                                        Object obj10 = dlg4i2;
                                        dLG4I dlg4i6 = dlg4i5;
                                        HFMOOd6dn2 = HFMOOd6dn4 | a9wpCYS6.HFMOOd6dn(obj10) | a9wpCYS6.HFMOOd6dn(dlg4i6) | a9wpCYS6.ADIKda(qr9ukqjpj3);
                                        Object NypfFTf3 = a9wpCYS6.NypfFTf();
                                        Object obj11 = obj9;
                                        if (!HFMOOd6dn2 || NypfFTf3 == obj11) {
                                            qr9ukqjpj4 = qr9ukqjpj3;
                                            rn7KVJ = rn7KVJ5;
                                            tvhot = new tvhOt(ukuYJhI2, obj10, dlg4i6, qr9ukqjpj4, 1);
                                            a9wpCYS6.IlzY9q(tvhot);
                                        } else {
                                            Rn7KVJ rn7KVJ6 = rn7KVJ5;
                                            tvhot = NypfFTf3;
                                            rn7KVJ = rn7KVJ6;
                                            qr9ukqjpj4 = qr9ukqjpj3;
                                        }
                                        PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                                        Timeline_an1.yzolvGg(ukuYJhI2, z6, UhKhm3qDn, (OeH2scV0n) tvhot, a9wpCYS7, 6);
                                        a9wpCYS6 = a9wpCYS7;
                                        obj9 = obj11;
                                        clntcv2m5 = clntcv2m6;
                                        krCyMP = krCyMP;
                                        list = list;
                                        dlg4i5 = dlg4i6;
                                        qr9ukqjpj6 = qr9ukqjpj4;
                                        rn7KVJ5 = rn7KVJ;
                                    }
                                } else {
                                    qr9ukqjpj3 = qr9ukqjpj6;
                                }
                                z6 = false;
                                clnTCv2M clntcv2m62 = clntcv2m5;
                                String UhKhm3qDn2 = Timeline_an1.UhKhm3qDn(opptp4jub, clntcv2m62);
                                boolean HFMOOd6dn42 = a9wpCYS6.HFMOOd6dn(ukuYJhI2);
                                Object obj102 = dlg4i2;
                                dLG4I dlg4i62 = dlg4i5;
                                HFMOOd6dn2 = HFMOOd6dn42 | a9wpCYS6.HFMOOd6dn(obj102) | a9wpCYS6.HFMOOd6dn(dlg4i62) | a9wpCYS6.ADIKda(qr9ukqjpj3);
                                Object NypfFTf32 = a9wpCYS6.NypfFTf();
                                Object obj112 = obj9;
                                if (HFMOOd6dn2) {
                                }
                                qr9ukqjpj4 = qr9ukqjpj3;
                                rn7KVJ = rn7KVJ5;
                                tvhot = new tvhOt(ukuYJhI2, obj102, dlg4i62, qr9ukqjpj4, 1);
                                a9wpCYS6.IlzY9q(tvhot);
                                PoseTrack_A9wpCYS a9wpCYS72 = a9wpCYS6;
                                Timeline_an1.yzolvGg(ukuYJhI2, z6, UhKhm3qDn2, (OeH2scV0n) tvhot, a9wpCYS72, 6);
                                a9wpCYS6 = a9wpCYS72;
                                obj9 = obj112;
                                clntcv2m5 = clntcv2m62;
                                krCyMP = krCyMP;
                                list = list;
                                dlg4i5 = dlg4i62;
                                qr9ukqjpj6 = qr9ukqjpj4;
                                rn7KVJ5 = rn7KVJ;
                            }
                            ArrayList arrayList6 = krCyMP;
                            Rn7KVJ rn7KVJ7 = rn7KVJ5;
                            clnTCv2M clntcv2m7 = clntcv2m5;
                            qR9uKQjPj qr9ukqjpj7 = qr9ukqjpj6;
                            dLG4I dlg4i7 = dlg4i5;
                            Object obj12 = obj9;
                            a9wpCYS6.VqSO4Lt(false);
                            a9wpCYS6.rinpGNjq6(2081537016);
                            int size4 = 5 - list.size();
                            for (int i14 = 0; i14 < size4; i14++) {
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS6, jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true));
                            }
                            a9wpCYS6.VqSO4Lt(false);
                            a9wpCYS6.VqSO4Lt(true);
                            obj9 = obj12;
                            rn7KVJ4 = rn7KVJ7;
                            clntcv2m5 = clntcv2m7;
                            krCyMP = arrayList6;
                            size3 = i13;
                            dlg4i5 = dlg4i7;
                            qr9ukqjpj6 = qr9ukqjpj7;
                            i11 = i12;
                            f2 = f4;
                            UI_i9 = 3;
                            f3 = 6.0f;
                            i10 = 6;
                            a9wpCYS5 = a9wpCYS6;
                        }
                        float f5 = f2;
                        clnTCv2M clntcv2m8 = clntcv2m5;
                        Rn7KVJ rn7KVJ8 = rn7KVJ4;
                        final qR9uKQjPj qr9ukqjpj8 = qr9ukqjpj6;
                        final dLG4I dlg4i8 = dlg4i5;
                        Object obj13 = obj9;
                        a9wpCYS5.VqSO4Lt(false);
                        a9wpCYS5.VqSO4Lt(true);
                        ArrayList arrayList7 = arrayList2;
                        if (!arrayList7.isEmpty()) {
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj14 = arrayList7.get(i15);
                                i15++;
                                if (((UkuYJhI) obj14).f6rOkeW == oppTp4jub.LyrUgTu) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        z2 = false;
                        if (!arrayList7.isEmpty()) {
                            int size6 = arrayList7.size();
                            int i16 = 0;
                            while (i16 < size6) {
                                Object obj15 = arrayList7.get(i16);
                                i16++;
                                UkuYJhI ukuYJhI3 = (UkuYJhI) obj15;
                                if (ukuYJhI3.ezDzCv6 && ukuYJhI3.f6rOkeW != oppTp4jub.rj2oTU) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                        z3 = false;
                        if (z2 || z3) {
                            a9wpCYS5.rinpGNjq6(-1179448447);
                            clntcv2m2 = clntcv2m8;
                            xxxBs8 qLct9R1Ik4 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), f5, 10.0f, f5, TimelineKeyframeEngine.ezDzCv6, 8);
                            i5 = 3;
                            wf0ukyY f6rOkeW8 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i5, b2)), rn7KVJ8, a9wpCYS5, 6);
                            int hashCode6 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                            SLvc5Mh yzolvGg7 = a9wpCYS5.yzolvGg();
                            xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, qLct9R1Ik4);
                            msyZfDThs.whjgU.getClass();
                            OeH2scV0n oeH2scV0n7 = aeKBw8qF.whjgU;
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.w1oFEcp8) {
                                a9wpCYS5.ETXmI(oeH2scV0n7);
                            } else {
                                a9wpCYS5.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW8);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg7);
                            PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode6))) {
                                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS5, hashCode6, b4nhmkOZi8);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH6);
                            if (z2) {
                                a9wpCYS5.rinpGNjq6(-297691887);
                                PoseTrack_I5TUgJER i5TUgJER = EffectDef_vg0.whjgU;
                                String w2Xonsy = clntcv2m2.w2Xonsy();
                                String QeEe75E3 = clntcv2m2.QeEe75E3();
                                boolean z9 = qr9ukqjpj8.whjgU;
                                boolean HFMOOd6dn5 = a9wpCYS5.HFMOOd6dn(dlg4i8) | a9wpCYS5.ADIKda(qr9ukqjpj8);
                                Object NypfFTf4 = a9wpCYS5.NypfFTf();
                                if (HFMOOd6dn5 || NypfFTf4 == obj13) {
                                    NypfFTf4 = new dLG4I() { // from class: RS8utba9
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj16) {
                                            int i17 = b2;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            qR9uKQjPj qr9ukqjpj9 = qr9ukqjpj8;
                                            dLG4I dlg4i9 = dlg4i8;
                                            boolean booleanValue = ((Boolean) obj16).booleanValue();
                                            switch (i17) {
                                                case 0:
                                                    dlg4i9.invoke(qR9uKQjPj.f6rOkeW(qr9ukqjpj9, null, booleanValue, false, 5));
                                                    break;
                                                default:
                                                    dlg4i9.invoke(qR9uKQjPj.f6rOkeW(qr9ukqjpj9, null, false, !booleanValue, 3));
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    a9wpCYS5.IlzY9q(NypfFTf4);
                                }
                                dLG4I dlg4i9 = (dLG4I) NypfFTf4;
                                Ads_z4 = false;
                                dlg4i3 = dlg4i8;
                                arrayList4 = arrayList7;
                                obj7 = obj13;
                                qr9ukqjpj2 = qr9ukqjpj8;
                                i6 = -1187917585;
                                Timeline_an1.ETXmI(i5TUgJER, w2Xonsy, QeEe75E3, z9, dlg4i9, a9wpCYS5, 54);
                            } else {
                                arrayList4 = arrayList7;
                                Ads_z4 = false;
                                qr9ukqjpj2 = qr9ukqjpj8;
                                dlg4i3 = dlg4i8;
                                obj7 = obj13;
                                i6 = -1187917585;
                                a9wpCYS5.rinpGNjq6(-306377746);
                            }
                            a9wpCYS5.VqSO4Lt(Ads_z4);
                            if (z3) {
                                a9wpCYS5.rinpGNjq6(-297142722);
                                PoseTrack_I5TUgJER i5TUgJER2 = EffectDef_vg0.ezDzCv6;
                                String IhgDfIcZE = clntcv2m2.IhgDfIcZE();
                                String OysJFfwE9 = clntcv2m2.OysJFfwE9();
                                final int i17 = 1;
                                boolean z10 = !qr9ukqjpj2.ezDzCv6;
                                boolean HFMOOd6dn6 = a9wpCYS5.HFMOOd6dn(dlg4i3) | a9wpCYS5.ADIKda(qr9ukqjpj2);
                                Object NypfFTf5 = a9wpCYS5.NypfFTf();
                                if (HFMOOd6dn6 || NypfFTf5 == obj7) {
                                    NypfFTf5 = new dLG4I() { // from class: RS8utba9
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj16) {
                                            int i172 = i17;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            qR9uKQjPj qr9ukqjpj9 = qr9ukqjpj2;
                                            dLG4I dlg4i92 = dlg4i3;
                                            boolean booleanValue = ((Boolean) obj16).booleanValue();
                                            switch (i172) {
                                                case 0:
                                                    dlg4i92.invoke(qR9uKQjPj.f6rOkeW(qr9ukqjpj9, null, booleanValue, false, 5));
                                                    break;
                                                default:
                                                    dlg4i92.invoke(qR9uKQjPj.f6rOkeW(qr9ukqjpj9, null, false, !booleanValue, 3));
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    a9wpCYS5.IlzY9q(NypfFTf5);
                                }
                                Timeline_an1.ETXmI(i5TUgJER2, IhgDfIcZE, OysJFfwE9, z10, (dLG4I) NypfFTf5, a9wpCYS5, 54);
                                a9wpCYS5.VqSO4Lt(Ads_z4);
                                z5 = true;
                            } else {
                                z5 = true;
                                a9wpCYS5.rinpGNjq6(-306377746);
                                a9wpCYS5.VqSO4Lt(Ads_z4);
                            }
                            a9wpCYS5.VqSO4Lt(z5);
                            a9wpCYS5.VqSO4Lt(Ads_z4);
                            Ads_b = Ads_z4;
                        } else {
                            a9wpCYS5.rinpGNjq6(-1187917585);
                            a9wpCYS5.VqSO4Lt(false);
                            arrayList4 = arrayList7;
                            Ads_b = 0;
                            clntcv2m2 = clntcv2m8;
                            i5 = 3;
                            i6 = -1187917585;
                        }
                        String str4 = str3;
                        if (str4 != null) {
                            a9wpCYS5.rinpGNjq6(-1177969282);
                            xxxBs8 qLct9R1Ik5 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 16.0f, 10.0f, 16.0f, TimelineKeyframeEngine.ezDzCv6, 8);
                            wf0ukyY f6rOkeW9 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i5, Ads_b)), rn7KVJ3, a9wpCYS5, 54);
                            int hashCode7 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                            SLvc5Mh yzolvGg8 = a9wpCYS5.yzolvGg();
                            xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, qLct9R1Ik5);
                            msyZfDThs.whjgU.getClass();
                            OeH2scV0n oeH2scV0n8 = aeKBw8qF.whjgU;
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.w1oFEcp8) {
                                a9wpCYS5.ETXmI(oeH2scV0n8);
                            } else {
                                a9wpCYS5.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW9);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg8);
                            PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode7))) {
                                v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS5, hashCode7, b4nhmkOZi9);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH7);
                            PKZt48 wDcZsq = AudioDecodeAAC_Merged.wDcZsq();
                            DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                            long j2 = XcKdE5p6S.vnhhF08tq;
                            PoseTrack_kDhNd.f6rOkeW(wDcZsq, null, K1RHrz.wZgCypW(ag92vGOx12, 14.0f), j2, a9wpCYS5, 3504, 0);
                            PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS5;
                            f = 14.0f;
                            ag92vGOx1 = ag92vGOx12;
                            clntcv2m3 = clntcv2m2;
                            r1 = Ads_b;
                            PoseTrack_SOH0xex.whjgU(str4, null, j2, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS8, 24960, 24960, 241642);
                            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS8;
                            a9wpCYS9.VqSO4Lt(true);
                            a9wpCYS2 = a9wpCYS9;
                        } else {
                            ag92vGOx1 = ag92vGOx12;
                            r1 = Ads_b;
                            clntcv2m3 = clntcv2m2;
                            f = 14.0f;
                            a9wpCYS5.rinpGNjq6(i6);
                            a9wpCYS2 = a9wpCYS5;
                        }
                        a9wpCYS2.VqSO4Lt(r1);
                        int size7 = arrayList4.size();
                        xxxBs8 kYyJL6z3 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, f5, f, f5, TimelineKeyframeEngine.ezDzCv6, 8), 1.0f), 46.0f), kw71SC.whjgU(10.0f));
                        DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                        xxxBs8 HFMOOd6dn7 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z3, size7 > 0 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), size7 > 0 ? true : r1, null, new wiscaxPx(r1), oeH2scV0n, 10);
                        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, r1);
                        int hashCode8 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg9 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn7);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg9);
                        PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode8))) {
                            v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, b4nhmkOZi10);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH8);
                        clnTCv2M clntcv2m9 = clntcv2m3;
                        String Pndr9Bgd = size7 > 0 ? clntcv2m9.Pndr9Bgd(size7) : clntcv2m9.FCVyy1xiG();
                        DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                        PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS2;
                        PoseTrack_SOH0xex.whjgU(Pndr9Bgd, null, size7 > 0 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS10, 1597440, 0, 262058);
                        a9wpCYS10.VqSO4Lt(true);
                        a9wpCYS10.VqSO4Lt(true);
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 1572870, 7066);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new MB9Ba(str, str2, arrayList, qr9ukqjpj, dlg4i, str3, dlg4i2, oeH2scV0n, oeH2scV0n2, i);
        }
    }

    public static final iYjqzWK M2b6zB(float[] fArr, float[] fArr2) {
        return new iYjqzWK(fArr[0], fArr[1], fArr[2], fArr2[0], fArr2[1], fArr2[2]);
    }

    public static final Map NypfFTf(long j, boolean Ads_z) {
        float f = Ads_z ? 0.35f : 1.0f;
        return P70L5.VIhQS3(new DataModel_yluye("baseColorFactor.r", Float.valueOf(udFZ2CUi((j >> 16) & 255) * f)), new DataModel_yluye("baseColorFactor.g", Float.valueOf(udFZ2CUi((j >> 8) & 255) * f)), new DataModel_yluye("baseColorFactor.Ads_b", Float.valueOf(udFZ2CUi(j & 255) * f)), new DataModel_yluye("baseColorFactor.a", Float.valueOf(((j >>> 24) & 255) / 255.0f)), new DataModel_yluye("metallicFactor", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("roughnessFactor", Float.valueOf(Ads_z ? 0.55f : 0.45f)));
    }

    public static oc864eBag O6GpiiET(vIMA6 vima6, OeH2scV0n oeH2scV0n, PoseTrack_aKkBB3WU akkbb3wu) {
        vima6.getClass();
        String str = vima6.UgSSdblux;
        oeH2scV0n.getClass();
        oeH2scV0n.f6rOkeW();
        float f = vima6.ul9uLJUM;
        float f2 = vima6.l844Z;
        Ca20GQFeq ca20GQFeq = new Ca20GQFeq(Math.max(f, 2.0f * f2), new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, vima6.f6rOkeW, vima6.whjgU}, akkbb3wu);
        kqX6QuKU kqx6quku = new kqX6QuKU(14);
        if (f2 > TimelineKeyframeEngine.ezDzCv6) {
            gUgBW1mY gugbw1my = YYuRW.f6rOkeW;
            ca20GQFeq.ezDzCv6(YYuRW.ul9uLJUM(vima6.ul9uLJUM(), f2, str), f2, str, kqx6quku);
        } else {
            ca20GQFeq.whjgU(vima6.ul9uLJUM().f6rOkeW(), kqx6quku);
        }
        oeH2scV0n.f6rOkeW();
        return ca20GQFeq.ADIKda();
    }

    public static xm1 OR3ZV9Ue() {
        ClassLoader classLoader = Timeline_an1.class.getClassLoader();
        if (xm1.class.equals(xm1.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new Timeline_an1[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e2) {
                    Logger.getLogger(UI_wm1.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(xm1.class.getSimpleName()), (Throwable) e2);
                }
            }
            if (arrayList.size() == 1) {
                return (xm1) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (xm1) xm1.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e3) {
                Analytics_BvM6dqV.ADIKda(e3);
                return null;
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(final float f, final boolean Ads_z, long j, long j2, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        final long j3;
        final long j4;
        int i4;
        d1j8kzvbl v1apS;
        a9wpCYS.tGbU5au(-903970828);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            j3 = j;
        } else {
            j3 = j;
            if ((i & 384) == 0) {
                i3 |= a9wpCYS.UgSSdblux(j3) ? 256 : Token.CATCH;
            }
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            j4 = j2;
            i3 |= a9wpCYS.UgSSdblux(j4) ? 2048 : 1024;
            i4 = i3 | 24576;
            if ((i & 196608) == 0) {
                i4 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 131072 : Parser.ARGC_LIMIT;
            }
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 74899) == 74898)) {
                a9wpCYS.VIhQS3();
            } else {
                if (i5 != 0) {
                    j3 = dU0AlgD.f6rOkeW;
                }
                if (i6 != 0) {
                    j4 = dU0AlgD.whjgU;
                }
                boolean z2 = ((i4 & 14) == 4) | ((i4 & Token.DOT) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                    dLG4I dlg4i = new dLG4I() { // from class: IRbhefsEa
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj) {
                            GH189hEdB gH189hEdB = (GH189hEdB) obj;
                            gH189hEdB.getClass();
                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f;
                            Timeline_an1.wG8XtF(gH189hEdB, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), gH189hEdB.JYycKj(f), Ads_z, j3, j4, false, false, false, 448);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS.IlzY9q(dlg4i);
                    NypfFTf = dlg4i;
                }
                EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, (i4 >> 15) & 14);
            }
            final long j5 = j3;
            final long j6 = j4;
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: ivZFcGic
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        Timeline_an1.QVd7WzeM(f, Ads_z, j5, j6, xxxbs8, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        j4 = j2;
        i4 = i3 | 24576;
        if ((i & 196608) == 0) {
        }
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 74899) == 74898)) {
        }
        final long j52 = j3;
        final long j62 = j4;
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static float QsFrG(Xke4AdRM xke4AdRM, float f, float f2, float f3) {
        Map map = xke4AdRM.whjgU;
        Float f4 = (Float) map.get("motionMode");
        if ((f4 != null ? f4.floatValue() : 0.0f) > 0.5f) {
            Float f5 = (Float) map.get("seed");
            float floatValue = (f5 != null ? f5.floatValue() : 0.0f) * 37.0f;
            Float f6 = (Float) map.get("easeIn");
            float floatValue2 = f6 != null ? f6.floatValue() : 0.15f;
            Float UI_f7 = (Float) map.get("easeOut");
            float floatValue3 = UI_f7 != null ? UI_f7.floatValue() : 0.6f;
            float j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(floatValue2, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 0.33f) + 0.02f;
            float j8bBm6Bc2 = (EffectDef_p54LN8d.j8bBm6Bc(floatValue3, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 0.48f) + 0.02f;
            float kYyJL6z = f3 - (((1.0f - j8bBm6Bc) - j8bBm6Bc2) * EffectDef_SzY3wFc.kYyJL6z((floatValue + f2) + 97.0f));
            float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(kYyJL6z / j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            float whjgU2 = x81uH1X.whjgU(j8bBm6Bc3, 2.0f, 3.0f, j8bBm6Bc3 * j8bBm6Bc3);
            float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc((kYyJL6z - j8bBm6Bc) / j8bBm6Bc2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            return ((EffectDef_SzY3wFc.kYyJL6z(f2 + f) * 2.0f) - 1.0f) * (1.0f - ((3.0f - (j8bBm6Bc4 * 2.0f)) * (j8bBm6Bc4 * j8bBm6Bc4))) * whjgU2;
        }
        Float f8 = (Float) map.get("soften");
        float floatValue4 = f8 != null ? f8.floatValue() : 0.0f;
        float Ads_f9 = (f2 + f) * 0.1031f;
        float floor = Ads_f9 - ((float) Math.floor(Ads_f9));
        float f10 = (floor + 33.33f) * floor;
        float f11 = (f10 + f10) * f10;
        float floor2 = f11 - ((float) Math.floor(f11));
        float f12 = (f2 + 1.0f + f) * 0.1031f;
        float floor3 = f12 - ((float) Math.floor(f12));
        float f13 = (33.33f + floor3) * floor3;
        float f14 = (f13 + f13) * f13;
        float floor4 = f14 - ((float) Math.floor(f14));
        float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(f3, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        return ((((floor4 - floor2) * (EffectDef_p54LN8d.j8bBm6Bc(floatValue4, TimelineKeyframeEngine.ezDzCv6, 1.0f) * x81uH1X.whjgU(j8bBm6Bc5, 2.0f, 3.0f, j8bBm6Bc5 * j8bBm6Bc5))) + floor2) * 2.0f) - 1.0f;
    }

    public static final void UgSSdblux(x1tKun x1tkun, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(1752603025);
        int i2 = (a9wpCYS.HFMOOd6dn(x1tkun) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n, null, EffectDef_ahYTF0COw.ABtCvv(1065126234, new PoseTrack_OprCA((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW), x1tkun, oeH2scV0n, oeH2scV0n2, 0), a9wpCYS), a9wpCYS, 390, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4((Object) x1tkun, oeH2scV0n, oeH2scV0n2, i, 4);
        }
    }

    public static final String UhKhm3qDn(oppTp4jub opptp4jub, clnTCv2M clntcv2m) {
        opptp4jub.getClass();
        clntcv2m.getClass();
        switch (opptp4jub.ordinal()) {
            case 0:
                return clntcv2m.RULIFB5Z();
            case 1:
                return clntcv2m.AJsUy();
            case 2:
                return clntcv2m.qRyk3wvH();
            case 3:
                return clntcv2m.PuxKoQsCl();
            case 4:
                return clntcv2m.gNg2ld();
            case 5:
                return clntcv2m.F8QnQ();
            case 6:
                return clntcv2m.Oibdn4l();
            case 7:
                return clntcv2m.ju4Uf6de();
            case 8:
                return clntcv2m.WEXH8();
            case 9:
                return clntcv2m.kpJ6UDC();
            case 10:
                return clntcv2m.JtTOCGAlT();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PoseTrack_gUo9vfan VqSO4Lt(vIMA6 vima6, long j, String str) {
        x2H0KUDb1 qLct9R1Ik = qLct9R1Ik(vima6);
        H2ruV h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float f = vima6.f6rOkeW;
        float f2 = vima6.whjgU;
        String str2 = ((j >>> 24) & 255) < 255 ? "BLEND" : "OPAQUE";
        int i = 84;
        kwxop kwxopVar = new kwxop("front", "Front", (String) null, NypfFTf(j, false), (Map) null, str2, i);
        kwxop kwxopVar2 = new kwxop("side", "Side", (String) null, NypfFTf(j, true), (Map) (0 == true ? 1 : 0), str2, i);
        Map NypfFTf = NypfFTf(j, false);
        Object[] objArr = 0 == true ? 1 : 0;
        return new PoseTrack_gUo9vfan(str, "shape", "shape", qLct9R1Ik, h2ruV, 1.0f, f, f2, oq9Xze3p.w1oFEcp8(kwxopVar, kwxopVar2, new kwxop("back", "Back", (String) (0 == true ? 1 : 0), NypfFTf, (Map) objArr, str2, i)), null, "shape", 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, null, vima6, 132119040);
    }

    public static PoseTrack_gUo9vfan WfEYtijf(PoseTrack_gUo9vfan guo9vfan, vIMA6 vima6) {
        guo9vfan.getClass();
        float f = vima6.whjgU;
        float f2 = vima6.f6rOkeW;
        vIMA6 vima62 = guo9vfan.v1apS;
        if (vima62 == null) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        boolean Ads_z = vima62.f6rOkeW == f2 && vima62.whjgU == f;
        float f3 = f2;
        x2H0KUDb1 qLct9R1Ik = qLct9R1Ik(vima6);
        if (Ads_z) {
            f3 = guo9vfan.HFMOOd6dn;
        }
        if (Ads_z) {
            f = guo9vfan.pCMOplmOO;
        }
        return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, qLct9R1Ik, f3, f, null, null, null, null, null, null, null, null, vima6, null, null, null, null, null, 132120375);
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Adjust", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 2.0f);
        HFMOOd6dn2.ul9uLJUM(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        HFMOOd6dn2.ETXmI(4.49f, 10.0f, 10.0f, 10.0f);
        HFMOOd6dn2.ETXmI(10.0f, -4.49f, 10.0f, -10.0f);
        HFMOOd6dn2.QVd7WzeM(17.51f, 2.0f, 12.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 20.0f);
        HFMOOd6dn2.l844Z(-4.41f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.59f, -8.0f, -8.0f);
        HFMOOd6dn2.ETXmI(3.59f, -8.0f, 8.0f, -8.0f);
        HFMOOd6dn2.ETXmI(8.0f, 3.59f, 8.0f, 8.0f);
        HFMOOd6dn2.ETXmI(-3.59f, 8.0f, -8.0f, 8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(15.0f, 12.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        HFMOOd6dn2.ETXmI(-3.0f, -1.34f, -3.0f, -3.0f);
        HFMOOd6dn2.ETXmI(1.34f, -3.0f, 3.0f, -3.0f);
        HFMOOd6dn2.ETXmI(3.0f, 1.34f, 3.0f, 3.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU2;
        return whjgU2;
    }

    public static final void efpUr(GH189hEdB gH189hEdB, NCJVZmqK nCJVZmqK, LdKEsM ldKEsM, float f) {
        float f2;
        float f3;
        float f4;
        boolean Ads_z;
        boolean z2;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        int i;
        int i2;
        long j;
        float Ads_f9;
        float f10;
        float f11;
        long j2;
        gH189hEdB.getClass();
        nCJVZmqK.getClass();
        boolean z3 = nCJVZmqK.UgSSdblux;
        boolean Ads_z4 = nCJVZmqK.l844Z;
        ldKEsM.getClass();
        float f12 = ldKEsM.pCMOplmOO;
        float f13 = ldKEsM.HFMOOd6dn;
        boolean z5 = nCJVZmqK.f6rOkeW;
        if (z5 || Ads_z4 || z3) {
            float f14 = 1.0f;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(nCJVZmqK.HFMOOd6dn, 0.1f, 1.0f);
            float f15 = ldKEsM.f6rOkeW;
            float f16 = ldKEsM.whjgU;
            float JYycKj = gH189hEdB.JYycKj(1.0f) / (f < 1.0E-6f ? 1.0E-6f : f);
            float f17 = TimelineKeyframeEngine.ezDzCv6;
            if (z5) {
                long ezDzCv62 = ezDzCv6(nCJVZmqK.ezDzCv6 | 4278190080L);
                float f18 = 0.25f * j8bBm6Bc;
                if (f18 > 1.0f) {
                    f18 = 1.0f;
                }
                long ezDzCv63 = FLGa5.ezDzCv6(ezDzCv62, f18);
                float f19 = 0.5f * j8bBm6Bc;
                if (f19 > 1.0f) {
                    f19 = 1.0f;
                }
                long ezDzCv64 = FLGa5.ezDzCv6(ezDzCv62, f19);
                float f20 = nCJVZmqK.ul9uLJUM;
                float JYycKj2 = gH189hEdB.JYycKj(Math.abs(f20) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f20, TimelineKeyframeEngine.ezDzCv6, 4.0f) : 0.0f) / (f >= 1.0E-6f ? f : 1.0E-6f);
                float[] fArr = ldKEsM.ezDzCv6;
                int length = fArr.length;
                int i3 = 0;
                while (i3 < length) {
                    if (fArr[i3] == f17) {
                        Ads_f9 = f13;
                        f10 = f17;
                        f11 = JYycKj2;
                        j2 = ezDzCv64;
                    } else {
                        Ads_f9 = f13;
                        f10 = f17;
                        f11 = JYycKj2;
                        j2 = ezDzCv63;
                    }
                    GH189hEdB.rGxYDgGQl(gH189hEdB, j2, (Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(-f16) & 4294967295L), (Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(f16) & 4294967295L), f11, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                    i3++;
                    JYycKj2 = f11;
                    f15 = f15;
                    f16 = f16;
                    f13 = Ads_f9;
                    f14 = 1.0f;
                    z3 = z3;
                    Ads_z4 = Ads_z4;
                    fArr = fArr;
                    length = length;
                    f17 = f10;
                }
                f2 = f13;
                f3 = f14;
                f4 = f17;
                Ads_z = z3;
                z2 = Ads_z4;
                float f21 = JYycKj2;
                f5 = f15;
                f6 = f16;
                float[] fArr2 = ldKEsM.ul9uLJUM;
                int length2 = fArr2.length;
                int i4 = 0;
                while (i4 < length2) {
                    if (fArr2[i4] == f4) {
                        i = length2;
                        i2 = i4;
                        j = ezDzCv64;
                    } else {
                        i = length2;
                        i2 = i4;
                        j = ezDzCv63;
                    }
                    GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(-f5) << 32) | (Float.floatToRawIntBits(r3) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(r3) & 4294967295L), f21, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                    i4 = i2 + 1;
                    fArr2 = fArr2;
                    length2 = i;
                }
            } else {
                f2 = f13;
                f3 = 1.0f;
                f4 = 0.0f;
                Ads_z = z3;
                z2 = Ads_z4;
                f5 = f15;
                f6 = f16;
            }
            if (z2) {
                long j3 = FLGa5.l844Z;
                float f22 = j8bBm6Bc * 0.8f;
                if (f22 > f3) {
                    f22 = f3;
                }
                long ezDzCv65 = FLGa5.ezDzCv6(j3, f22);
                float f23 = ldKEsM.l844Z;
                float f24 = ldKEsM.UgSSdblux;
                float f25 = -f23;
                float f26 = -f6;
                f8 = JYycKj;
                UI_f7 = f12;
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv65, (Float.floatToRawIntBits(f25) << 32) | (Float.floatToRawIntBits(f26) & 4294967295L), (Float.floatToRawIntBits(f25) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv65, (Float.floatToRawIntBits(f23) << 32) | (Float.floatToRawIntBits(f26) & 4294967295L), (Float.floatToRawIntBits(f23) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                float f27 = -f5;
                float f28 = -f24;
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv65, (Float.floatToRawIntBits(f27) << 32) | (Float.floatToRawIntBits(f28) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f28) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv65, (Float.floatToRawIntBits(f27) << 32) | (Float.floatToRawIntBits(f24) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f24) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            } else {
                UI_f7 = f12;
                f8 = JYycKj;
            }
            if (Ads_z) {
                long j4 = XcKdE5p6S.lfEweIeJ;
                float f29 = j8bBm6Bc * f3;
                if (f29 > f3) {
                    f29 = f3;
                }
                long ezDzCv66 = FLGa5.ezDzCv6(j4, f29);
                A05T2PMh(f5 - f2, f6 - UI_f7, f8, ezDzCv66, gH189hEdB);
                A05T2PMh(f5 - ldKEsM.ADIKda, f6 - ldKEsM.AAWjF6fH, f8, ezDzCv66, gH189hEdB);
                float f30 = -ldKEsM.QVd7WzeM;
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f30) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(r12) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f30) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(r12) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                float f31 = -f6;
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f31) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f31 + UI_f7) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(r5) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                float f32 = -f5;
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f32) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(f32 + f2) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv66, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f8, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            }
        }
    }

    public static final long ezDzCv6(long j) {
        long j2 = j << 32;
        int i = FLGa5.LyrUgTu;
        return j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long f6rOkeW(float f, float f2, float f3, float f4, oCnYhsj ocnyhsj) {
        int i;
        int i2;
        int i3;
        float whjgU2;
        float f6rOkeW2;
        int i4;
        int i5;
        int i6;
        int i7;
        float whjgU3;
        float f6rOkeW3;
        int Ads_i8;
        int UI_i9;
        int i10;
        boolean ezDzCv62 = ocnyhsj.ezDzCv6();
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (ezDzCv62) {
            float f6 = f4 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i11 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float UI_f7 = f < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f;
            if (UI_f7 > 1.0f) {
                UI_f7 = 1.0f;
            }
            int i12 = i11 | (((int) ((UI_f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i13 = i12 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                f5 = f3;
            }
            long j = (i13 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f))) << 32;
            int i14 = FLGa5.LyrUgTu;
            return j;
        }
        if (((int) (ocnyhsj.whjgU >> 32)) != 3) {
            Wk35dzA.f6rOkeW("Color only works with ColorSpaces with 3 components");
        }
        int i15 = ocnyhsj.ezDzCv6;
        if (i15 == -1) {
            Wk35dzA.f6rOkeW("Unknown color space, please use a color space in ColorSpaces");
        }
        float whjgU4 = ocnyhsj.whjgU(0);
        float f6rOkeW4 = ocnyhsj.f6rOkeW(0);
        if (f >= whjgU4) {
            whjgU4 = f;
        }
        if (whjgU4 <= f6rOkeW4) {
            f6rOkeW4 = whjgU4;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(f6rOkeW4);
        int i16 = floatToRawIntBits >>> 31;
        int i17 = (floatToRawIntBits >>> 23) & 255;
        int i18 = floatToRawIntBits & 8388607;
        if (i17 == 255) {
            i2 = i18 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i17 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else if (i > 0) {
                int i19 = i18 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i19) + 1) | (i16 << 15);
                    short s = (short) i3;
                    whjgU2 = ocnyhsj.whjgU(1);
                    f6rOkeW2 = ocnyhsj.f6rOkeW(1);
                    if (f2 >= whjgU2) {
                        whjgU2 = f2;
                    }
                    if (whjgU2 <= f6rOkeW2) {
                        f6rOkeW2 = whjgU2;
                    }
                    int floatToRawIntBits2 = Float.floatToRawIntBits(f6rOkeW2);
                    int i20 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int DataModel_i21 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = DataModel_i21 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i6 = 0;
                            i5 = 49;
                        } else if (i5 > 0) {
                            int i22 = DataModel_i21 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i22) + 1) | (i20 << 15);
                                short s2 = (short) i7;
                                whjgU3 = ocnyhsj.whjgU(2);
                                f6rOkeW3 = ocnyhsj.f6rOkeW(2);
                                if (f3 >= whjgU3) {
                                    whjgU3 = f3;
                                }
                                if (whjgU3 <= f6rOkeW3) {
                                    f6rOkeW3 = whjgU3;
                                }
                                int floatToRawIntBits3 = Float.floatToRawIntBits(f6rOkeW3);
                                int i23 = floatToRawIntBits3 >>> 31;
                                Ads_i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int i24 = 8388607 & floatToRawIntBits3;
                                if (Ads_i8 == 255) {
                                    UI_i9 = i24 != 0 ? 512 : 0;
                                    r7 = 31;
                                } else {
                                    int i25 = Ads_i8 - 112;
                                    if (i25 >= 31) {
                                        UI_i9 = 0;
                                        r7 = 49;
                                    } else if (i25 > 0) {
                                        int i26 = i24 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i10 = (((i25 << 10) | i26) + 1) | (i23 << 15);
                                            short s3 = (short) i10;
                                            if (f4 >= TimelineKeyframeEngine.ezDzCv6) {
                                                f5 = f4;
                                            }
                                            long j2 = (i15 & 63) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((65535 & s3) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                                            int i27 = FLGa5.LyrUgTu;
                                            return j2;
                                        }
                                        UI_i9 = i26;
                                        r7 = i25;
                                    } else if (i25 >= -10) {
                                        int i28 = (i24 | 8388608) >> (1 - i25);
                                        if ((i28 & 4096) != 0) {
                                            i28 += 8192;
                                        }
                                        UI_i9 = i28 >> 13;
                                    } else {
                                        UI_i9 = 0;
                                    }
                                }
                                i10 = UI_i9 | (i23 << 15) | (r7 << 10);
                                short s32 = (short) i10;
                                if (f4 >= TimelineKeyframeEngine.ezDzCv6) {
                                }
                                long j22 = (i15 & 63) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((65535 & s32) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                                int i272 = FLGa5.LyrUgTu;
                                return j22;
                            }
                            i6 = i22;
                        } else if (i5 >= -10) {
                            int i29 = (DataModel_i21 | 8388608) >> (1 - i5);
                            if ((i29 & 4096) != 0) {
                                i29 += 8192;
                            }
                            i6 = i29 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i20 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    whjgU3 = ocnyhsj.whjgU(2);
                    f6rOkeW3 = ocnyhsj.f6rOkeW(2);
                    if (f3 >= whjgU3) {
                    }
                    if (whjgU3 <= f6rOkeW3) {
                    }
                    int floatToRawIntBits32 = Float.floatToRawIntBits(f6rOkeW3);
                    int i232 = floatToRawIntBits32 >>> 31;
                    Ads_i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i242 = 8388607 & floatToRawIntBits32;
                    if (Ads_i8 == 255) {
                    }
                    i10 = UI_i9 | (i232 << 15) | (r7 << 10);
                    short s322 = (short) i10;
                    if (f4 >= TimelineKeyframeEngine.ezDzCv6) {
                    }
                    long j222 = (i15 & 63) | ((s & 65535) << 48) | ((s22 & 65535) << 32) | ((65535 & s322) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                    int i2722 = FLGa5.LyrUgTu;
                    return j222;
                }
                i2 = i19;
            } else if (i >= -10) {
                int i30 = (i18 | 8388608) >> (1 - i);
                if ((i30 & 4096) != 0) {
                    i30 += 8192;
                }
                i2 = i30 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i16 << 15) | (i << 10);
        short EffectDef_s4 = (short) i3;
        whjgU2 = ocnyhsj.whjgU(1);
        f6rOkeW2 = ocnyhsj.f6rOkeW(1);
        if (f2 >= whjgU2) {
        }
        if (whjgU2 <= f6rOkeW2) {
        }
        int floatToRawIntBits22 = Float.floatToRawIntBits(f6rOkeW2);
        int i202 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i212 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i202 << 15) | (i5 << 10);
        short s222 = (short) i7;
        whjgU3 = ocnyhsj.whjgU(2);
        f6rOkeW3 = ocnyhsj.f6rOkeW(2);
        if (f3 >= whjgU3) {
        }
        if (whjgU3 <= f6rOkeW3) {
        }
        int floatToRawIntBits322 = Float.floatToRawIntBits(f6rOkeW3);
        int i2322 = floatToRawIntBits322 >>> 31;
        Ads_i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2422 = 8388607 & floatToRawIntBits322;
        if (Ads_i8 == 255) {
        }
        i10 = UI_i9 | (i2322 << 15) | (r7 << 10);
        short s3222 = (short) i10;
        if (f4 >= TimelineKeyframeEngine.ezDzCv6) {
        }
        long j2222 = (i15 & 63) | ((EffectDef_s4 & 65535) << 48) | ((s222 & 65535) << 32) | ((65535 & s3222) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
        int i27222 = FLGa5.LyrUgTu;
        return j2222;
    }

    public static final PKZt48 j8bBm6Bc() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FilterCenterFocus", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(5.0f, 15.0f);
        ol8hshfc.pCMOplmOO(3.0f, 15.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 19.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(5.0f, 5.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(9.0f, 3.0f);
        ol8hshfc.pCMOplmOO(5.0f, 3.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 5.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 19.0f, 3.0f, -4.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(21.0f, 5.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 19.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 9.0f);
        ol8hshfc.l844Z(-1.66f, TimelineKeyframeEngine.ezDzCv6, -3.0f, 1.34f, -3.0f, 3.0f);
        ol8hshfc.ETXmI(1.34f, 3.0f, 3.0f, 3.0f);
        ol8hshfc.ETXmI(3.0f, -1.34f, 3.0f, -3.0f);
        ol8hshfc.ETXmI(-1.34f, -3.0f, -3.0f, -3.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    public static boolean jFnKp(String str) {
        str.getClass();
        return str.equals("oscillate") || str.equals("twitch") || str.equals("swing") || str.equals("spin") || str.equals("pulse_size") || str.equals("camera_shake") || str.equals("transform");
    }

    public static final float kYyJL6z(Xke4AdRM xke4AdRM, String str, float f) {
        Float f2 = (Float) xke4AdRM.whjgU.get(str);
        return f2 != null ? f2.floatValue() : f;
    }

    public static long l844Z(int i, int i2, int i3) {
        return whjgU(((i & 255) << 16) | (-16777216) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static Drawable lfEweIeJ(Context context, int i) {
        return Graphics_nAxM6B.ezDzCv6().ul9uLJUM(context, i);
    }

    public static void nATouEU(ArrayList arrayList, File file) {
        PdfDocument pdfDocument = new PdfDocument();
        try {
            Graphics_aGCuBZvHG agcubzvhg = new Graphics_aGCuBZvHG(pdfDocument);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                agcubzvhg.f6rOkeW((wSFoeOw) obj, (wSFoeOw) BVWVeKmIb.rhcemTaC(arrayList, i3));
                i = i3;
            }
            agcubzvhg.ezDzCv6();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                pdfDocument.writeTo(fileOutputStream);
                fileOutputStream.close();
                pdfDocument.close();
            } finally {
            }
        } catch (Throwable th) {
            pdfDocument.close();
            throw th;
        }
    }

    public static final int nRQYckxJL(long j) {
        float[] fArr = JUCKfGo.f6rOkeW;
        return (int) (FLGa5.whjgU(j, JUCKfGo.l844Z) >>> 32);
    }

    public static void nccOKIk2y(GH189hEdB gH189hEdB, RBMrQ rBMrQ, ixiNe ixine, float f, float f2, Set set, long j, float f3) {
        gfavR902F gfavr902f;
        gfavR902F gfavr902f2;
        float f4;
        Iterator it;
        float f5;
        HxsXtpw4 hxsXtpw4;
        float f6;
        Dis9b dis9b;
        HxsXtpw4 hxsXtpw42;
        RBMrQ rBMrQ2 = rBMrQ;
        gH189hEdB.getClass();
        rBMrQ2.getClass();
        ixine.getClass();
        Iterator it2 = rBMrQ2.f6rOkeW.iterator();
        HxsXtpw4 hxsXtpw43 = null;
        while (it2.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it2.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            String str = wrzndvw.f6rOkeW;
            p1HJVeMJ1 p1hjvemj1 = bR5hKZl9 instanceof p1HJVeMJ1 ? (p1HJVeMJ1) bR5hKZl9 : null;
            if (p1hjvemj1 != null && (gfavr902f = p1hjvemj1.f6rOkeW) != (gfavr902f2 = gfavR902F.ETXmI)) {
                HashSet hashSet = new HashSet();
                wrznDVW wrzndvw2 = wrzndvw;
                while (true) {
                    String str2 = wrzndvw2.f6rOkeW;
                    if (!hashSet.add(str2) || EffectDef_kpF3wsvz.efpUr(rBMrQ2.l844Z.get(str2), Boolean.FALSE) || !wrzndvw2.K9OlLG(rBMrQ2.ezDzCv6, rBMrQ2.ul9uLJUM)) {
                        break;
                    }
                    String str3 = wrzndvw2.AAWjF6fH;
                    if (str3 == null) {
                        m9fuUr m9fuur = (m9fuUr) rBMrQ2.whjgU.get(str);
                        if (m9fuur == null) {
                            m9fuur = wrzndvw.l844Z;
                        }
                        if (hxsXtpw43 == null) {
                            f4 = f2;
                            hxsXtpw43 = new HxsXtpw4(f, f4, ixine);
                        } else {
                            f4 = f2;
                        }
                        HxsXtpw4 hxsXtpw44 = hxsXtpw43;
                        long ezDzCv62 = set.contains(str) ? j : FLGa5.ezDzCv6(j, FLGa5.l844Z(j) * 0.7f);
                        m9fuur.getClass();
                        float UI_f7 = m9fuur.ADIKda;
                        float f8 = m9fuur.whjgU;
                        float Ads_f9 = m9fuur.f6rOkeW;
                        Float valueOf = Float.valueOf(-1.0f);
                        it = it2;
                        Float valueOf2 = Float.valueOf(1.0f);
                        Float valueOf3 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                        float f10 = 0.0f;
                        float f11 = p1hjvemj1.l844Z;
                        float f12 = p1hjvemj1.HFMOOd6dn;
                        boolean Ads_z = p1hjvemj1.UgSSdblux;
                        if (gfavr902f == gfavr902f2) {
                            dis9b = Dis9b.ezDzCv6;
                            f6 = UI_f7;
                            f5 = Ads_f9;
                            hxsXtpw4 = hxsXtpw44;
                        } else {
                            float hRCPsn = Graphics_yhKfRoIU.hRCPsn(f4);
                            gfavR902F gfavr902f3 = gfavr902f;
                            float[] fArr = {Ads_f9, f8, -UI_f7};
                            float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f);
                            float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            f5 = Ads_f9;
                            float[] OOSfM96gc3 = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6);
                            float f13 = 0.018f * hRCPsn;
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            float[] fArr2 = ezDzCv6;
                            hxsXtpw4 = hxsXtpw44;
                            float[] fArr3 = ul9uLJUM;
                            tGbU5au(arrayList, fArr, fArr2, fArr3, f13);
                            float[] fArr4 = l844Z;
                            tGbU5au(arrayList, fArr, fArr3, fArr4, f13);
                            tGbU5au(arrayList, fArr, fArr4, fArr2, f13);
                            f6 = UI_f7;
                            int ordinal = gfavr902f3.ordinal();
                            if (ordinal == 0) {
                                float f14 = 0.16f * hRCPsn;
                                float[] rinpGNjq6 = rinpGNjq6(f14, fArr, OOSfM96gc);
                                arrayList.add(M2b6zB(rinpGNjq6(f13, fArr, OOSfM96gc), rinpGNjq6));
                                float[] rinpGNjq62 = rinpGNjq6(0.85f * f14, fArr, OOSfM96gc);
                                float f15 = 0.06f * f14;
                                arrayList.add(M2b6zB(rinpGNjq6, oi1me3gJ(rinpGNjq62, OOSfM96gc2, f15, OOSfM96gc3, TimelineKeyframeEngine.ezDzCv6)));
                                float f16 = -f15;
                                arrayList.add(M2b6zB(rinpGNjq6, oi1me3gJ(rinpGNjq62, OOSfM96gc2, f16, OOSfM96gc3, TimelineKeyframeEngine.ezDzCv6)));
                                arrayList.add(M2b6zB(rinpGNjq6, oi1me3gJ(rinpGNjq62, OOSfM96gc2, TimelineKeyframeEngine.ezDzCv6, OOSfM96gc3, f15)));
                                arrayList.add(M2b6zB(rinpGNjq6, oi1me3gJ(rinpGNjq62, OOSfM96gc2, TimelineKeyframeEngine.ezDzCv6, OOSfM96gc3, f16)));
                                float f17 = 2.0f * f13;
                                for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(valueOf2, valueOf3), new DataModel_yluye(valueOf, valueOf3), new DataModel_yluye(valueOf3, valueOf2), new DataModel_yluye(valueOf3, valueOf))) {
                                    float floatValue = ((Number) yluyeVar.ADIKda).floatValue() * f17;
                                    float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue() * f17;
                                    arrayList.add(M2b6zB(oi1me3gJ(rinpGNjq6(1.5f * f13, fArr, OOSfM96gc), OOSfM96gc2, floatValue, OOSfM96gc3, floatValue2), oi1me3gJ(rinpGNjq6(0.6f * f14, fArr, OOSfM96gc), OOSfM96gc2, floatValue, OOSfM96gc3, floatValue2)));
                                }
                            } else if (ordinal == 1) {
                                for (float[] fArr5 : oq9Xze3p.w1oFEcp8(fArr2, fArr3, fArr4)) {
                                    int i = 2;
                                    float[] fArr6 = {1.0f, -1.0f};
                                    int i2 = 0;
                                    while (i2 < i) {
                                        float f18 = fArr6[i2];
                                        float f19 = f10;
                                        arrayList.add(M2b6zB(oi1me3gJ(fArr, fArr5, 1.4f * f13 * f18, fArr5, f19), oi1me3gJ(fArr, fArr5, f18 * 2.4f * f13, fArr5, f19)));
                                        i2++;
                                        i = 2;
                                        f10 = TimelineKeyframeEngine.ezDzCv6;
                                    }
                                    f10 = TimelineKeyframeEngine.ezDzCv6;
                                }
                                if (Ads_z) {
                                    float min = Math.min(f12, hRCPsn * 3.0f);
                                    tGbU5au(arrayList2, fArr, fArr2, fArr3, min);
                                    tGbU5au(arrayList2, fArr, fArr3, fArr4, min);
                                    tGbU5au(arrayList2, fArr, fArr4, fArr2, min);
                                }
                            } else if (ordinal == 2) {
                                float min2 = Ads_z ? Math.min(f12, hRCPsn * 3.0f) : 0.28f * hRCPsn;
                                ArrayList tGbU5au = tGbU5au(arrayList, rinpGNjq6(min2, fArr, OOSfM96gc), OOSfM96gc2, OOSfM96gc3, ((float) Math.tan(Math.toRadians(Math.min(p1hjvemj1.ul9uLJUM / 2.0f, 75.0f)))) * min2);
                                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, 24), 3);
                                int i3 = QsFrG.ADIKda;
                                int i4 = QsFrG.AAWjF6fH;
                                int i5 = QsFrG.QVd7WzeM;
                                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                                    while (true) {
                                        arrayList.add(M2b6zB(fArr, (float[]) tGbU5au.get(i3)));
                                        if (i3 == i4) {
                                            break;
                                        } else {
                                            i3 += i5;
                                        }
                                    }
                                }
                                arrayList.add(M2b6zB(rinpGNjq6(f13, fArr, OOSfM96gc), rinpGNjq6(min2, fArr, OOSfM96gc)));
                                float tan = ((float) Math.tan(Math.toRadians(r1 * (1.0f - f11)))) * min2;
                                if (f11 > TimelineKeyframeEngine.ezDzCv6 && tan > f13) {
                                    tGbU5au(arrayList2, rinpGNjq6(min2, fArr, OOSfM96gc), OOSfM96gc2, OOSfM96gc3, tan);
                                }
                            } else if (ordinal != 3) {
                                Analytics_hLre3N.ADIKda();
                                return;
                            }
                            dis9b = new Dis9b(arrayList, arrayList2);
                        }
                        hxsXtpw42 = hxsXtpw4;
                        hxsXtpw42.whjgU(gH189hEdB, dis9b.f6rOkeW, ezDzCv62, f3);
                        long j2 = ezDzCv62;
                        hxsXtpw42.whjgU(gH189hEdB, dis9b.whjgU, FLGa5.ezDzCv6(j2, FLGa5.l844Z(j2) * 0.45f), f3);
                        float[] fArr7 = {f5, f8, -f6};
                        GXIrryl0 ul9uLJUM2 = hxsXtpw42.ul9uLJUM(fArr7[0], fArr7[1], fArr7[2]);
                        if (ul9uLJUM2 != null) {
                            GH189hEdB.nRQYckxJL(gH189hEdB, j2, f3 * 2.5f, ul9uLJUM2.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        }
                        rBMrQ2 = rBMrQ;
                    } else {
                        it = it2;
                        hxsXtpw42 = hxsXtpw43;
                        gfavR902F gfavr902f4 = gfavr902f;
                        wrzndvw2 = rBMrQ2.ul9uLJUM(str3);
                        if (wrzndvw2 == null) {
                            break;
                        }
                        hxsXtpw43 = hxsXtpw42;
                        gfavr902f = gfavr902f4;
                        it2 = it;
                    }
                }
                hxsXtpw43 = hxsXtpw42;
                it2 = it;
            }
            it = it2;
            hxsXtpw42 = hxsXtpw43;
            hxsXtpw43 = hxsXtpw42;
            it2 = it;
        }
    }

    public static final float nxY6Wnl(long j) {
        oCnYhsj HFMOOd6dn2 = FLGa5.HFMOOd6dn(j);
        if (!EffectDef_wUzRf.u7AVZt5(HFMOOd6dn2.whjgU, 12884901888L)) {
            Wk35dzA.f6rOkeW("The specified color must be encoded in an RGB color space. The supplied color space Net_is " + ((Object) EffectDef_wUzRf.oi1me3gJ(HFMOOd6dn2.whjgU)));
        }
        ZehwG zehwG = ((w6CpRf) HFMOOd6dn2).K9OlLG;
        double l844Z2 = zehwG.l844Z(FLGa5.ADIKda(j));
        float l844Z3 = (float) ((zehwG.l844Z(FLGa5.UgSSdblux(j)) * 0.0722d) + (zehwG.l844Z(FLGa5.pCMOplmOO(j)) * 0.7152d) + (l844Z2 * 0.2126d));
        if (l844Z3 < TimelineKeyframeEngine.ezDzCv6) {
            l844Z3 = 0.0f;
        }
        if (l844Z3 > 1.0f) {
            return 1.0f;
        }
        return l844Z3;
    }

    public static final float[] oi1me3gJ(float[] fArr, float[] fArr2, float f, float[] fArr3, float f2) {
        return new float[]{(fArr3[0] * f2) + (fArr2[0] * f) + fArr[0], (fArr3[1] * f2) + (fArr2[1] * f) + fArr[1], (fArr3[2] * f2) + (fArr2[2] * f) + fArr[2]};
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void pCMOplmOO(defpackage.Model3D_eCfmV r68, defpackage.C1rnDE r69, defpackage.tVNqZI r70, defpackage.dLG4I r71, defpackage.OeH2scV0n r72, defpackage.PoseTrack_A9wpCYS r73, int r74) {
        /*
            Method dump skipped, instructions count: 2478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Timeline_an1.pCMOplmOO(Model3D_eCfmV, C1rnDE, tVNqZI, dLG4I, OeH2scV0n, PoseTrack_A9wpCYS, int):void");
    }

    public static x2H0KUDb1 qLct9R1Ik(vIMA6 vima6) {
        float f;
        float[] fArr = vima6.ul9uLJUM().ul9uLJUM;
        float max = Math.max(vima6.ul9uLJUM, vima6.l844Z * 2.0f) / 2.0f;
        qkDvyY qkdvyy = vima6.wZgCypW;
        if (qkdvyy != null) {
            if (!qkdvyy.whjgU.equals("relief")) {
                qkdvyy = null;
            }
            if (qkdvyy != null) {
                f = qkdvyy.ul9uLJUM;
                return new x2H0KUDb1(new H2ruV(fArr[0], fArr[1], -max), new H2ruV(fArr[2], fArr[3], max + f));
            }
        }
        f = TimelineKeyframeEngine.ezDzCv6;
        return new x2H0KUDb1(new H2ruV(fArr[0], fArr[1], -max), new H2ruV(fArr[2], fArr[3], max + f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0047, code lost:
    
        if (r5.ezDzCv6 == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList rDKpR1(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        uMfOTKENm umfotkenm;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        NqwvX nqwvX = new NqwvX(resources, theme);
        synchronized (PierVUA2.ezDzCv6) {
            try {
                SparseArray sparseArray = (SparseArray) PierVUA2.whjgU.get(nqwvX);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (umfotkenm = (uMfOTKENm) sparseArray.get(i)) != null) {
                    if (umfotkenm.whjgU.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (umfotkenm.ezDzCv6 != 0) {
                            }
                            colorStateList2 = umfotkenm.f6rOkeW;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = PierVUA2.f6rOkeW;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateList = kJmvDcAZS.f6rOkeW(resources, resources.getXml(i), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateList == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (PierVUA2.ezDzCv6) {
            try {
                WeakHashMap weakHashMap = PierVUA2.whjgU;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(nqwvX);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(nqwvX, sparseArray2);
                }
                sparseArray2.append(i, new uMfOTKENm(colorStateList, nqwvX.f6rOkeW.getConfiguration(), theme));
            } finally {
            }
        }
        return colorStateList;
    }

    public static final nrXNytE0o rGxYDgGQl(DataModel_EyVXRY eyVXRY, pWy55fb pwy55fb, double d) {
        double d2;
        int ceil = ((int) Math.ceil(d)) + 3;
        nrXNytE0o nrxnyte0o = (nrXNytE0o) eyVXRY.ADIKda;
        if (nrxnyte0o != null && nrxnyte0o.ezDzCv6 >= ceil) {
            return nrxnyte0o;
        }
        int i = pwy55fb.f6rOkeW;
        int i2 = pwy55fb.whjgU;
        int i3 = ceil * 2;
        int i4 = i + i3;
        int i5 = i3 + i2;
        int i6 = i4 * i5;
        double[] dArr = new double[i6];
        int i7 = 0;
        while (true) {
            d2 = 1.0E20d;
            if (i7 >= i6) {
                break;
            }
            dArr[i7] = 1.0E20d;
            i7++;
        }
        byte[] bArr = pwy55fb.ezDzCv6;
        for (int Ads_i8 = 0; Ads_i8 < i2; Ads_i8++) {
            int UI_i9 = Ads_i8 * i;
            int u7AVZt5 = x81uH1X.u7AVZt5(Ads_i8, ceil, i4, ceil);
            int i10 = 0;
            while (i10 < i) {
                double d3 = d2;
                if ((bArr[UI_i9 + i10] & 255) >= 8) {
                    dArr[u7AVZt5 + i10] = 0.0d;
                }
                i10++;
                d2 = d3;
            }
        }
        double d4 = d2;
        int max = Math.max(i4, i5);
        double[] dArr2 = new double[max];
        double[] dArr3 = new double[max];
        int[] iArr = new int[max];
        double[] dArr4 = new double[max + 1];
        for (int i11 = 0; i11 < i4; i11++) {
            for (int i12 = 0; i12 < i5; i12++) {
                dArr2[i12] = dArr[(i12 * i4) + i11];
            }
            EffectDef_yk.lfEweIeJ(dArr2, i5, dArr3, iArr, dArr4);
            for (int i13 = 0; i13 < i5; i13++) {
                dArr[(i13 * i4) + i11] = dArr3[i13];
            }
        }
        for (int i14 = 0; i14 < i5; i14++) {
            int i15 = i14 * i4;
            for (int i16 = 0; i16 < i4; i16++) {
                dArr2[i16] = dArr[i15 + i16];
            }
            EffectDef_yk.lfEweIeJ(dArr2, i4, dArr3, iArr, dArr4);
            for (int i17 = 0; i17 < i4; i17++) {
                dArr[i15 + i17] = dArr3[i17];
            }
        }
        float[] fArr = new float[i6];
        for (int i18 = 0; i18 < i6; i18++) {
            double d5 = dArr[i18];
            fArr[i18] = (float) (d5 >= d4 ? 1.0E9d : Math.sqrt(d5));
        }
        nrXNytE0o nrxnyte0o2 = new nrXNytE0o(i4, i5, ceil, fArr);
        eyVXRY.ADIKda = nrxnyte0o2;
        return nrxnyte0o2;
    }

    public static final float[] rinpGNjq6(float f, float[] fArr, float[] fArr2) {
        return new float[]{(fArr2[0] * f) + fArr[0], (fArr2[1] * f) + fArr[1], (fArr2[2] * f) + fArr[2]};
    }

    /* JADX WARN: Code restructure failed: missing block: B:284:0x0d1a, code lost:
    
        if ((r0 instanceof defpackage.S33gFAbCZ) == false) goto L544;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0d1c, code lost:
    
        r0 = ((defpackage.S33gFAbCZ) r0).VqSO4Lt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0d24, code lost:
    
        if (r0.whjgU() <= r2) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0d26, code lost:
    
        r7 = r56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0d29, code lost:
    
        if (r7 != 5) goto L541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0d2c, code lost:
    
        r5 = (java.lang.Math.sqrt(r0.whjgU() / r2) * 1.05d) * r5;
        r4 = r54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0d58, code lost:
    
        r11 = r7 + 1;
        r8 = r26;
        r15 = r27;
        r12 = r30;
        r3 = r33;
        r9 = r38;
        r13 = r46;
        r81 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0d49, code lost:
    
        return new defpackage.rpm5hTpn4(r0, r50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0d4a, code lost:
    
        r7 = r56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0d4e, code lost:
    
        if ((r0 instanceof defpackage.yOgy53) == false) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0d50, code lost:
    
        r5 = r5 * 1.25d;
        r4 = ((defpackage.yOgy53) r0).VqSO4Lt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0d6a, code lost:
    
        if (r0 != null) goto L551;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0d73, code lost:
    
        return new defpackage.Ghz9EcXw6(r54);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0d74, code lost:
    
        defpackage.Analytics_hLre3N.ADIKda();
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0d77, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0cf2  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0d18 A[ADDED_TO_REGION, EDGE_INSN: B:307:0x0d18->B:283:0x0d18 BREAK  A[LOOP:2: B:35:0x00a8->B:281:0x0cf7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0b79  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0bb9 A[LOOP:54: B:540:0x0bb7->B:541:0x0bb9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0bc3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0be4 A[LOOP:57: B:558:0x0be2->B:559:0x0be4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0bf8  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0c9e A[LOOP:60: B:587:0x0c9c->B:588:0x0c9e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SvJRskOpH rj2oTU(pWy55fb pwy55fb, Np1Rp64gK np1Rp64gK) {
        int i;
        DataModel_EyVXRY eyVXRY;
        String str;
        double d;
        int i2;
        boolean Ads_z;
        double d2;
        boolean z2;
        double[] copyOf;
        Graphics_o35Jb f6rOkeW2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr2;
        int i14;
        long j;
        int i15;
        int i16;
        int i17;
        String str2;
        int i18;
        int i19;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        double[] dArr;
        double[] dArr2;
        int i24 = np1Rp64gK.ezDzCv6;
        int i25 = pwy55fb.f6rOkeW;
        if (i25 > 0 && (i = pwy55fb.whjgU) > 0) {
            byte[] bArr = pwy55fb.ezDzCv6;
            if (bArr.length >= i25 * i) {
                int length = bArr.length;
                int i26 = 0;
                while (true) {
                    if (i26 >= length) {
                        break;
                    }
                    char c = '\Ads_b';
                    if ((bArr[i26] & 255) >= 8) {
                        double d3 = pwy55fb.UgSSdblux;
                        double d4 = pwy55fb.HFMOOd6dn;
                        if (d3 <= 0.0d || d4 <= 0.0d) {
                            return new Ghz9EcXw6("bad mask scale");
                        }
                        double d5 = d3 + d4;
                        double d6 = 0.5d;
                        double d7 = d5 * 0.5d;
                        double d8 = np1Rp64gK.f6rOkeW;
                        if (d8 < 0.0d) {
                            d8 = 0.0d;
                        }
                        double Ads_d9 = d8 / d7;
                        int i27 = np1Rp64gK.whjgU;
                        if (i27 < 12) {
                            i27 = 12;
                        }
                        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                        double Graphics_d10 = Ads_d9 + 0.5d;
                        double UI_d11 = (0.5d / d7) + Graphics_d10;
                        ArrayList vm8bbaTX = vm8bbaTX(rGxYDgGQl(eyVXRY2, pwy55fb, UI_d11), UI_d11, pwy55fb);
                        if (!vm8bbaTX.isEmpty()) {
                            double l844Z2 = EffectDef_sZJ9jWcP.l844Z(vm8bbaTX);
                            if (l844Z2 > 0.0d) {
                                double d12 = 4.0d;
                                double sqrt = Math.sqrt((l844Z2 * 4.0d) / (i27 * 1.7320508075688772d));
                                if (sqrt <= 0.0d || Math.abs(sqrt) > Double.MAX_VALUE) {
                                    return new Ghz9EcXw6("degenerate area");
                                }
                                double d13 = sqrt;
                                int i28 = 0;
                                int i29 = 0;
                                boolean z3 = false;
                                String str3 = "mesh build failed";
                                loop1: while (i29 < 6) {
                                    char c2 = c;
                                    double d14 = d12;
                                    Object obj = null;
                                    int i30 = i28;
                                    while (true) {
                                        int i31 = 2;
                                        if (i30 >= 2) {
                                            eyVXRY = eyVXRY2;
                                            str = str3;
                                            d = d6;
                                            i2 = i29;
                                            Ads_z = z3;
                                            d2 = Graphics_d10;
                                            z2 = true;
                                            break;
                                        }
                                        int i32 = i30;
                                        int i33 = 1;
                                        double max = i30 == 0 ? Math.max(d6, d13 / d14) : d6;
                                        double d15 = (max / d7) + Graphics_d10;
                                        ArrayList vm8bbaTX2 = vm8bbaTX(rGxYDgGQl(eyVXRY2, pwy55fb, d15), d15, pwy55fb);
                                        if (vm8bbaTX2.isEmpty()) {
                                            break loop1;
                                        }
                                        ArrayList arrayList = new ArrayList(vm8bbaTX2.size());
                                        int size = vm8bbaTX2.size();
                                        d = d6;
                                        int i34 = i28;
                                        while (i34 < size) {
                                            Object obj2 = vm8bbaTX2.get(i34);
                                            i34++;
                                            int i35 = i31;
                                            double[] dArr3 = (double[]) obj2;
                                            dArr3.getClass();
                                            ArrayList arrayList2 = vm8bbaTX2;
                                            int length2 = dArr3.length / 2;
                                            if (length2 > 3) {
                                                int i36 = i28;
                                                double d16 = -1.0d;
                                                int i37 = i36;
                                                while (i36 < length2) {
                                                    int i38 = i36 * 2;
                                                    double d17 = dArr3[i38] - dArr3[i28];
                                                    double d18 = dArr3[i38 + 1] - dArr3[1];
                                                    double d19 = (d18 * d18) + (d17 * d17);
                                                    if (d19 > d16) {
                                                        i37 = i36;
                                                        d16 = d19;
                                                    }
                                                    i36++;
                                                }
                                                if (i37 != 0) {
                                                    boolean[] zArr = new boolean[length2];
                                                    int i39 = i37;
                                                    dArr = dArr3;
                                                    EffectDef_sZJ9jWcP.AAWjF6fH(dArr, 0, i39, max, zArr, length2);
                                                    EffectDef_sZJ9jWcP.AAWjF6fH(dArr, i39, length2, max, zArr, length2);
                                                    int i40 = i28;
                                                    int i41 = i40;
                                                    while (i40 < length2) {
                                                        if (zArr[i40]) {
                                                            i41++;
                                                        }
                                                        i40++;
                                                    }
                                                    if (i41 >= 3) {
                                                        dArr2 = new double[i41 * 2];
                                                        int i42 = i28;
                                                        int i43 = i42;
                                                        while (i42 < length2) {
                                                            if (zArr[i42]) {
                                                                int i44 = i43 * 2;
                                                                int i45 = i42 * 2;
                                                                dArr2[i44] = dArr[i45];
                                                                dArr2[i44 + 1] = dArr[i45 + 1];
                                                                i43++;
                                                            }
                                                            i42++;
                                                        }
                                                        if (dArr2.length >= 6) {
                                                            arrayList.add(dArr2);
                                                        }
                                                        i31 = i35;
                                                        vm8bbaTX2 = arrayList2;
                                                    }
                                                    dArr2 = dArr;
                                                    if (dArr2.length >= 6) {
                                                    }
                                                    i31 = i35;
                                                    vm8bbaTX2 = arrayList2;
                                                }
                                            }
                                            dArr = dArr3;
                                            dArr2 = dArr;
                                            if (dArr2.length >= 6) {
                                            }
                                            i31 = i35;
                                            vm8bbaTX2 = arrayList2;
                                        }
                                        int i46 = i31;
                                        if (arrayList.isEmpty()) {
                                            break loop1;
                                        }
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size2 = arrayList.size();
                                        int i47 = i28;
                                        while (i47 < size2) {
                                            Object obj3 = arrayList.get(i47);
                                            obj3.getClass();
                                            double[] dArr4 = (double[]) obj3;
                                            int length3 = dArr4.length / 2;
                                            DataModel_EyVXRY eyVXRY3 = eyVXRY2;
                                            int length4 = dArr4.length / 2;
                                            int i48 = size2;
                                            int[] iArr3 = new int[length4];
                                            double d20 = Graphics_d10;
                                            int i49 = i28;
                                            int i50 = i49;
                                            while (i49 < length4) {
                                                int DataModel_i51 = i49 == 0 ? length4 - 1 : i49 - 1;
                                                int UI_i52 = i49;
                                                i49 = UI_i52 + 1;
                                                int i53 = i49 == length4 ? i28 : i49;
                                                int i54 = UI_i52 * 2;
                                                double d21 = dArr4[i54];
                                                int i55 = DataModel_i51 * 2;
                                                double UI_d22 = d21 - dArr4[i55];
                                                double d23 = dArr4[i54 + 1];
                                                double d24 = d23 - dArr4[i55 + 1];
                                                int i56 = i53 * 2;
                                                double d25 = dArr4[i56] - d21;
                                                double d26 = dArr4[i56 + 1] - d23;
                                                double sqrt2 = Math.sqrt((d24 * d24) + (UI_d22 * UI_d22));
                                                double sqrt3 = Math.sqrt((d26 * d26) + (d25 * d25));
                                                if (sqrt2 != 0.0d && sqrt3 != 0.0d) {
                                                    if (((d24 * d26) + (UI_d22 * d25)) / (sqrt2 * sqrt3) < 0.8191520442889918d) {
                                                        iArr3[i50] = UI_i52;
                                                        i50++;
                                                    }
                                                }
                                            }
                                            int[] copyOf2 = Arrays.copyOf(iArr3, i50);
                                            int i57 = copyOf2.length == 0 ? i33 : i28;
                                            if (i57 != 0) {
                                                copyOf2 = new int[i33];
                                                copyOf2[i28] = i28;
                                            }
                                            int length5 = copyOf2.length;
                                            int[] iArr4 = new int[length5];
                                            int[] iArr5 = new int[length5];
                                            int[] iArr6 = copyOf2;
                                            int[] iArr7 = new int[length5];
                                            int i58 = i28;
                                            while (i58 < length5) {
                                                int i59 = i58;
                                                int i60 = iArr6[i59];
                                                if (i57 != 0) {
                                                    i20 = i57;
                                                    DataModel_i21 = i60;
                                                } else {
                                                    i20 = i57;
                                                    DataModel_i21 = iArr6[(i59 + 1) % length5];
                                                }
                                                int i61 = i20 != 0 ? length3 + 1 : DataModel_i21 > i60 ? (DataModel_i21 - i60) + 1 : (length3 - i60) + DataModel_i21 + 1;
                                                iArr5[i59] = i60;
                                                iArr7[i59] = i61;
                                                int i62 = i61 - 1;
                                                double d27 = 0.0d;
                                                for (int i63 = i28; i63 < i62; i63++) {
                                                    int i64 = i60 + i63;
                                                    int i65 = i64 % length3;
                                                    int i66 = ((i64 + 1) % length3) * 2;
                                                    int i67 = i65 * 2;
                                                    double d28 = dArr4[i66] - dArr4[i67];
                                                    double d29 = dArr4[i66 + 1] - dArr4[i67 + 1];
                                                    d27 = Math.sqrt((d29 * d29) + (d28 * d28)) + d27;
                                                }
                                                int i68 = ((i62 / 2) + i60) % length3;
                                                int i69 = i68 * 2;
                                                double d30 = dArr4[i69];
                                                double d31 = dArr4[i69 + 1];
                                                int size3 = arrayList.size();
                                                double d32 = Double.MAX_VALUE;
                                                int i70 = i28;
                                                while (i70 < size3) {
                                                    int i71 = size3;
                                                    double[] dArr5 = (double[]) arrayList.get(i70);
                                                    ArrayList arrayList4 = arrayList;
                                                    int length6 = dArr5.length / 2;
                                                    int i72 = i28;
                                                    while (i72 < length6) {
                                                        if (i70 == i47) {
                                                            i22 = i72;
                                                            int abs = Math.abs(i72 - i68);
                                                            i23 = i70;
                                                            int i73 = length6 - abs;
                                                            if (i73 < abs) {
                                                                abs = i73;
                                                            }
                                                            if (abs <= 3) {
                                                                i72 = i22 + 1;
                                                                i70 = i23;
                                                            }
                                                        } else {
                                                            i22 = i72;
                                                            i23 = i70;
                                                        }
                                                        int i74 = i22 + 1;
                                                        if (i74 == length6) {
                                                            i74 = i28;
                                                        }
                                                        int i75 = i22 * 2;
                                                        double d33 = dArr5[i75];
                                                        double d34 = dArr5[i75 + 1];
                                                        int i76 = i74 * 2;
                                                        double d35 = dArr5[i76] - d33;
                                                        double d36 = dArr5[i76 + 1] - d34;
                                                        double d37 = (d36 * d36) + (d35 * d35);
                                                        double d38 = d37 > 0.0d ? (((d31 - d34) * d36) + ((d30 - d33) * d35)) / d37 : 0.0d;
                                                        if (d38 < 0.0d) {
                                                            d38 = 0.0d;
                                                        } else if (d38 > 1.0d) {
                                                            d38 = 1.0d;
                                                        }
                                                        double d39 = ((d35 * d38) + d33) - d30;
                                                        double d40 = ((d38 * d36) + d34) - d31;
                                                        double d41 = (d40 * d40) + (d39 * d39);
                                                        if (d41 < d32) {
                                                            d32 = d41;
                                                        }
                                                        i72 = i22 + 1;
                                                        i70 = i23;
                                                    }
                                                    i70++;
                                                    arrayList = arrayList4;
                                                    size3 = i71;
                                                }
                                                ArrayList arrayList5 = arrayList;
                                                if (d32 != Double.MAX_VALUE) {
                                                    d32 = Math.sqrt(d32);
                                                }
                                                double min = Math.abs(d32) <= Double.MAX_VALUE ? Math.min(d13, d32 * 2.0d) : d13;
                                                double d42 = d13 / d14;
                                                if (min < d42) {
                                                    min = d42;
                                                }
                                                int max2 = Math.max(1, (int) Math.ceil((d27 / min) - 1.0E-9d));
                                                if (i20 != 0) {
                                                    max2 = Math.max(3, max2);
                                                }
                                                iArr4[i59] = max2;
                                                i58 = i59 + 1;
                                                i57 = i20;
                                                arrayList = arrayList5;
                                            }
                                            ArrayList arrayList6 = arrayList;
                                            int i77 = i28;
                                            for (int i78 = i77; i78 < length5; i78++) {
                                                i77 += iArr4[i78];
                                            }
                                            if (i77 < 6) {
                                                int i79 = (length5 + 5) / length5;
                                                for (int i80 = i28; i80 < length5; i80++) {
                                                    if (iArr4[i80] < i79) {
                                                        iArr4[i80] = i79;
                                                    }
                                                }
                                                i77 = i28;
                                                for (int i81 = i77; i81 < length5; i81++) {
                                                    i77 += iArr4[i81];
                                                }
                                            }
                                            double[] dArr6 = new double[i77 * 2];
                                            int i82 = i28;
                                            int i83 = i82;
                                            while (i82 < length5) {
                                                int i84 = iArr5[i82];
                                                int i85 = i82;
                                                int i86 = iArr7[i85];
                                                int i87 = i83;
                                                int i88 = iArr4[i85];
                                                int i89 = i47;
                                                double[] dArr7 = new double[i86];
                                                for (int i90 = 1; i90 < i86; i90++) {
                                                    int i91 = i84 + i90;
                                                    int i92 = (i91 - 1) % length3;
                                                    int i93 = (i91 % length3) * 2;
                                                    int i94 = i92 * 2;
                                                    double d43 = dArr4[i93] - dArr4[i94];
                                                    double d44 = dArr4[i93 + 1] - dArr4[i94 + 1];
                                                    dArr7[i90] = Math.sqrt((d44 * d44) + (d43 * d43)) + dArr7[i90 - 1];
                                                }
                                                double d45 = dArr7[i86 - 1];
                                                int i95 = i28;
                                                int i96 = i87;
                                                int i97 = i95;
                                                while (i95 < i88) {
                                                    int[] iArr8 = iArr4;
                                                    int[] iArr9 = iArr5;
                                                    int i98 = i95;
                                                    int i99 = length5;
                                                    double d46 = (i95 * d45) / i88;
                                                    int i100 = i97;
                                                    while (i100 < i86 - 2) {
                                                        int i101 = i100 + 1;
                                                        if (dArr7[i101] >= d46) {
                                                            break;
                                                        }
                                                        i100 = i101;
                                                    }
                                                    int i102 = i84 + i100;
                                                    int i103 = i102 % length3;
                                                    int i104 = (i102 + 1) % length3;
                                                    double d47 = dArr7[i100 + 1];
                                                    double d48 = dArr7[i100];
                                                    double d49 = d47 - d48;
                                                    double lfEweIeJ = d49 > 0.0d ? EffectDef_p54LN8d.lfEweIeJ((d46 - d48) / d49, 0.0d, 1.0d) : 0.0d;
                                                    int i105 = i96 + 1;
                                                    int i106 = i103 * 2;
                                                    double UI_d50 = dArr4[i106];
                                                    int i107 = i104 * 2;
                                                    dArr6[i96] = x81uH1X.LjzdkTaiR(dArr4[i107], UI_d50, lfEweIeJ, UI_d50);
                                                    i96 += 2;
                                                    double d51 = dArr4[i106 + 1];
                                                    dArr6[i105] = x81uH1X.LjzdkTaiR(dArr4[i107 + 1], d51, lfEweIeJ, d51);
                                                    i97 = i100;
                                                    i95 = i98 + 1;
                                                    iArr4 = iArr8;
                                                    iArr5 = iArr9;
                                                    length5 = i99;
                                                }
                                                i82 = i85 + 1;
                                                i47 = i89;
                                                i83 = i96;
                                            }
                                            arrayList3.add(dArr6);
                                            i47++;
                                            eyVXRY2 = eyVXRY3;
                                            size2 = i48;
                                            Graphics_d10 = d20;
                                            arrayList = arrayList6;
                                            i33 = 1;
                                        }
                                        eyVXRY = eyVXRY2;
                                        d2 = Graphics_d10;
                                        int size4 = arrayList3.size();
                                        int i108 = i28;
                                        double MediaCodec_d52 = Double.MAX_VALUE;
                                        double d53 = Double.MAX_VALUE;
                                        double d54 = -1.7976931348623157E308d;
                                        double d55 = -1.7976931348623157E308d;
                                        while (i108 < size4) {
                                            Object obj4 = arrayList3.get(i108);
                                            i108++;
                                            double[] dArr8 = (double[]) obj4;
                                            int length7 = dArr8.length / 2;
                                            double d56 = d55;
                                            double d57 = d53;
                                            double d58 = d54;
                                            double d59 = MediaCodec_d52;
                                            for (int i109 = i28; i109 < length7; i109++) {
                                                int i110 = i109 * 2;
                                                double UI_d60 = dArr8[i110];
                                                double d61 = dArr8[i110 + 1];
                                                if (UI_d60 < d59) {
                                                    d59 = UI_d60;
                                                }
                                                if (UI_d60 > d58) {
                                                    d58 = UI_d60;
                                                }
                                                if (d61 < d57) {
                                                    d57 = d61;
                                                }
                                                if (d61 > d56) {
                                                    d56 = d61;
                                                }
                                            }
                                            MediaCodec_d52 = d59;
                                            d54 = d58;
                                            d53 = d57;
                                            d55 = d56;
                                        }
                                        if (MediaCodec_d52 > d54) {
                                            copyOf = new double[i28];
                                        } else {
                                            double d62 = (d13 * 1.7320508075688772d) / 2.0d;
                                            double d63 = d * d13;
                                            double[] dArr9 = new double[512];
                                            double d64 = d53;
                                            int i111 = 0;
                                            int i112 = 0;
                                            while (d64 <= d55) {
                                                double d65 = d62;
                                                double d66 = (i112 % 2 == 1 ? d13 / 2.0d : 0.0d) + MediaCodec_d52;
                                                while (d66 <= d54 + 1.0E-9d) {
                                                    double d67 = d64;
                                                    if (EffectDef_sZJ9jWcP.K9OlLG(d66, d64, arrayList3)) {
                                                        int size5 = arrayList3.size();
                                                        double d68 = Double.MAX_VALUE;
                                                        int i113 = 0;
                                                        while (i113 < size5) {
                                                            Object obj5 = arrayList3.get(i113);
                                                            int i114 = i113 + 1;
                                                            int i115 = size5;
                                                            double[] dArr10 = (double[]) obj5;
                                                            int length8 = dArr10.length / 2;
                                                            int i116 = 0;
                                                            while (i116 < length8) {
                                                                int i117 = i116;
                                                                i116 = i117 + 1;
                                                                int i118 = i116 == length8 ? 0 : i116;
                                                                int i119 = i117 * 2;
                                                                double d69 = dArr10[i119];
                                                                double d70 = dArr10[i119 + 1];
                                                                int i120 = i118 * 2;
                                                                double d71 = dArr10[i120] - d69;
                                                                double d72 = dArr10[i120 + 1] - d70;
                                                                double d73 = (d72 * d72) + (d71 * d71);
                                                                double d74 = d73 > 0.0d ? (((d67 - d70) * d72) + ((d66 - d69) * d71)) / d73 : 0.0d;
                                                                if (d74 < 0.0d) {
                                                                    d74 = 0.0d;
                                                                } else if (d74 > 1.0d) {
                                                                    d74 = 1.0d;
                                                                }
                                                                double d75 = ((d71 * d74) + d69) - d66;
                                                                double d76 = ((d74 * d72) + d70) - d67;
                                                                double d77 = (d76 * d76) + (d75 * d75);
                                                                if (d77 < d68) {
                                                                    d68 = d77;
                                                                }
                                                            }
                                                            i113 = i114;
                                                            size5 = i115;
                                                        }
                                                        if (Math.sqrt(d68) >= d63) {
                                                            int i121 = i111 * 2;
                                                            if (i121 + 2 > dArr9.length) {
                                                                dArr9 = Arrays.copyOf(dArr9, dArr9.length * 2);
                                                            }
                                                            dArr9[i121] = d66;
                                                            dArr9[i121 + 1] = d67;
                                                            i111++;
                                                        }
                                                    }
                                                    d66 += d13;
                                                    d64 = d67;
                                                }
                                                int i122 = i112 + 1;
                                                i112 = i122;
                                                d64 = (i122 * d65) + d53;
                                                d62 = d65;
                                            }
                                            copyOf = Arrays.copyOf(dArr9, i111 * 2);
                                        }
                                        int size6 = arrayList3.size();
                                        double d78 = 0.0d;
                                        double d79 = 0.0d;
                                        int i123 = 0;
                                        int i124 = 0;
                                        while (i124 < size6) {
                                            Object obj6 = arrayList3.get(i124);
                                            i124++;
                                            double[] dArr11 = (double[]) obj6;
                                            int length9 = dArr11.length / 2;
                                            double d80 = d79;
                                            double d81 = d78;
                                            int i125 = i123;
                                            for (int i126 = 0; i126 < length9; i126++) {
                                                int i127 = i126 * 2;
                                                d81 += dArr11[i127];
                                                d80 += dArr11[i127 + 1];
                                                i125++;
                                            }
                                            i123 = i125;
                                            d78 = d81;
                                            d79 = d80;
                                        }
                                        int length10 = copyOf.length / 2;
                                        int i128 = i123;
                                        for (int i129 = 0; i129 < length10; i129++) {
                                            int i130 = i129 * 2;
                                            d78 += copyOf[i130];
                                            d79 += copyOf[i130 + 1];
                                            i128++;
                                        }
                                        if (i128 < 3) {
                                            obj = new yOgy53("too few points");
                                        } else {
                                            double d82 = d78;
                                            double d83 = i128;
                                            double d84 = d82 / d83;
                                            double d85 = d79 / d83;
                                            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                            int size7 = arrayList3.size();
                                            int i131 = 0;
                                            while (i131 < size7) {
                                                Object obj7 = arrayList3.get(i131);
                                                i131++;
                                                double[] dArr12 = (double[]) obj7;
                                                int length11 = (dArr12.length / 2) * 2;
                                                ArrayList arrayList8 = arrayList3;
                                                double[] dArr13 = new double[length11];
                                                int i132 = size7;
                                                for (int i133 = 0; i133 < length11; i133++) {
                                                    dArr13[i133] = (i133 % 2 == 0 ? dArr12[i133] - d84 : dArr12[i133] - d85) / d13;
                                                }
                                                arrayList7.add(dArr13);
                                                arrayList3 = arrayList8;
                                                size7 = i132;
                                            }
                                            int length12 = copyOf.length;
                                            double[] dArr14 = new double[length12];
                                            for (int i134 = 0; i134 < length12; i134++) {
                                                dArr14[i134] = (i134 % 2 == 0 ? copyOf[i134] - d84 : copyOf[i134] - d85) / d13;
                                            }
                                            double[] dArr15 = new double[i128];
                                            double[] dArr16 = new double[i128];
                                            int size8 = arrayList7.size();
                                            int i135 = 0;
                                            int i136 = 0;
                                            while (i136 < size8) {
                                                Object obj8 = arrayList7.get(i136);
                                                i136++;
                                                double[] dArr17 = dArr15;
                                                double[] dArr18 = (double[]) obj8;
                                                double[] dArr19 = dArr16;
                                                int length13 = dArr18.length / 2;
                                                int i137 = i135;
                                                for (int i138 = 0; i138 < length13; i138++) {
                                                    int i139 = i138 * 2;
                                                    dArr17[i137] = dArr18[i139];
                                                    dArr19[i137] = dArr18[i139 + 1];
                                                    i137++;
                                                }
                                                dArr16 = dArr19;
                                                dArr15 = dArr17;
                                                i135 = i137;
                                            }
                                            double[] dArr20 = dArr15;
                                            double[] dArr21 = dArr16;
                                            for (int i140 = 0; i140 < length10; i140++) {
                                                int i141 = i140 * 2;
                                                dArr20[i135] = dArr14[i141];
                                                dArr21[i135] = dArr14[i141 + 1];
                                                i135++;
                                            }
                                            Upe8kmUnO upe8kmUnO = new Upe8kmUnO();
                                            upe8kmUnO.ul9uLJUM = new int[192];
                                            upe8kmUnO.l844Z = new int[192];
                                            double d86 = Double.MAX_VALUE;
                                            double d87 = Double.MAX_VALUE;
                                            double d88 = -1.7976931348623157E308d;
                                            double d89 = -1.7976931348623157E308d;
                                            for (int i142 = 0; i142 < i128; i142++) {
                                                double d90 = dArr20[i142];
                                                if (d90 < d86) {
                                                    d86 = d90;
                                                }
                                                if (d90 > d89) {
                                                    d89 = d90;
                                                }
                                                double d91 = dArr21[i142];
                                                if (d91 < d87) {
                                                    d87 = d91;
                                                }
                                                if (d91 > d88) {
                                                    d88 = d91;
                                                }
                                            }
                                            int i143 = i128;
                                            double d92 = d88;
                                            double max3 = Math.max(d89 - d86, d92 - d87);
                                            if (max3 < 1.0E-9d) {
                                                max3 = 1.0E-9d;
                                            }
                                            double d93 = (d86 + d89) / 2.0d;
                                            double d94 = (d87 + d92) / 2.0d;
                                            double d95 = max3 * 50.0d;
                                            int i144 = (i143 * 2) + 8;
                                            double[] dArr22 = new double[i144];
                                            upe8kmUnO.f6rOkeW = dArr22;
                                            double[] dArr23 = new double[i144];
                                            upe8kmUnO.whjgU = dArr23;
                                            dArr22[0] = d93 - d95;
                                            double d96 = d94 - d95;
                                            dArr23[0] = d96;
                                            dArr22[1] = d93 + d95;
                                            dArr23[1] = d96;
                                            dArr22[i46] = d93;
                                            dArr23[i46] = d94 + d95;
                                            upe8kmUnO.ezDzCv6 = 3;
                                            upe8kmUnO.HFMOOd6dn(upe8kmUnO.l844Z(), 0, 1, 2, -1, -1, -1);
                                            upe8kmUnO.HFMOOd6dn = 0;
                                            try {
                                                f6rOkeW2 = upe8kmUnO.f6rOkeW(arrayList7, dArr14);
                                            } catch (IllegalStateException e) {
                                                str = str3;
                                                i2 = i29;
                                                Ads_z = z3;
                                                z2 = true;
                                                obj = new yOgy53(lwH0w.ETXmI("triangulation: ", e.getMessage()));
                                            }
                                            if (f6rOkeW2 == null) {
                                                obj = new yOgy53("boundary not recovered");
                                            } else {
                                                ArrayList arrayList9 = (ArrayList) f6rOkeW2.LyrUgTu;
                                                int i145 = f6rOkeW2.AAWjF6fH;
                                                double[] dArr24 = (double[]) f6rOkeW2.ETXmI;
                                                double[] dArr25 = (double[]) f6rOkeW2.QVd7WzeM;
                                                ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(arrayList9, 10));
                                                int size9 = arrayList9.size();
                                                int i146 = 0;
                                                while (i146 < size9) {
                                                    Object obj9 = arrayList9.get(i146);
                                                    i146++;
                                                    int[] iArr10 = (int[]) obj9;
                                                    double[] dArr26 = dArr24;
                                                    int length14 = iArr10.length * 2;
                                                    double[] dArr27 = new double[length14];
                                                    double[] dArr28 = dArr25;
                                                    for (int i147 = 0; i147 < length14; i147++) {
                                                        dArr27[i147] = i147 % 2 == 0 ? dArr28[iArr10[i147 / 2]] : dArr26[iArr10[i147 / 2]];
                                                    }
                                                    arrayList10.add(dArr27);
                                                    dArr24 = dArr26;
                                                    dArr25 = dArr28;
                                                }
                                                double[] dArr29 = dArr24;
                                                double[] dArr30 = dArr25;
                                                int[] iArr11 = (int[]) f6rOkeW2.yzolvGg;
                                                int length15 = iArr11.length / 3;
                                                int[] iArr12 = new int[length15 * 3];
                                                int i148 = 0;
                                                int i149 = 0;
                                                while (i148 < length15) {
                                                    int i150 = i148 * 3;
                                                    int i151 = iArr11[i150];
                                                    int i152 = iArr11[i150 + 1];
                                                    int i153 = iArr11[i150 + 2];
                                                    double d97 = dArr30[i151];
                                                    double d98 = dArr29[i151];
                                                    double d99 = (((dArr29[i153] - d98) * (dArr30[i152] - d97)) - ((dArr30[i153] - d97) * (dArr29[i152] - d98))) * d;
                                                    if (Math.abs(d99) > 1.0E-9d) {
                                                        i17 = length15;
                                                        str2 = str3;
                                                        i18 = i148;
                                                        i19 = i29;
                                                        if (EffectDef_sZJ9jWcP.K9OlLG(((dArr30[i151] + dArr30[i152]) + dArr30[i153]) / 3.0d, ((dArr29[i151] + dArr29[i152]) + dArr29[i153]) / 3.0d, arrayList10)) {
                                                            if (d99 > 0.0d) {
                                                                int i154 = i149 * 3;
                                                                iArr12[i154] = i151;
                                                                iArr12[i154 + 1] = i152;
                                                                iArr12[i154 + 2] = i153;
                                                            } else {
                                                                int i155 = i149 * 3;
                                                                iArr12[i155] = i151;
                                                                iArr12[i155 + 1] = i153;
                                                                iArr12[i155 + 2] = i152;
                                                            }
                                                            i149++;
                                                        }
                                                    } else {
                                                        i17 = length15;
                                                        str2 = str3;
                                                        i18 = i148;
                                                        i19 = i29;
                                                    }
                                                    i148 = i18 + 1;
                                                    str3 = str2;
                                                    length15 = i17;
                                                    i29 = i19;
                                                }
                                                str = str3;
                                                i2 = i29;
                                                if (i149 != 0) {
                                                    int i156 = i149 * 3;
                                                    int[] copyOf3 = Arrays.copyOf(iArr12, i156);
                                                    double d100 = 0.0d;
                                                    for (int i157 = 0; i157 < i149; i157++) {
                                                        int i158 = i157 * 3;
                                                        int i159 = copyOf3[i158];
                                                        int i160 = copyOf3[i158 + 1];
                                                        int i161 = copyOf3[i158 + 2];
                                                        double d101 = dArr30[i159];
                                                        double d102 = dArr29[i159];
                                                        d100 = ((((dArr29[i161] - d102) * (dArr30[i160] - d101)) - ((dArr30[i161] - d101) * (dArr29[i160] - d102))) * d) + d100;
                                                    }
                                                    double l844Z3 = EffectDef_sZJ9jWcP.l844Z(arrayList10);
                                                    if (l844Z3 <= 0.0d || Math.abs(d100 - l844Z3) > l844Z3 * 0.02d) {
                                                        Ads_z = z3;
                                                        z2 = true;
                                                        obj = new yOgy53("mesh area mismatch");
                                                    } else {
                                                        long[] jArr = new long[i156];
                                                        int i162 = 0;
                                                        while (i162 < i149) {
                                                            int i163 = i162 * 3;
                                                            int i164 = copyOf3[i163];
                                                            int i165 = i163 + 1;
                                                            int i166 = copyOf3[i165];
                                                            int i167 = i163 + 2;
                                                            long[] jArr2 = jArr;
                                                            int i168 = copyOf3[i167];
                                                            jArr2[i163] = Graphics_ucfY3hUbt.rj2oTU(i164, i166);
                                                            jArr2[i165] = Graphics_ucfY3hUbt.rj2oTU(i166, i168);
                                                            jArr2[i167] = Graphics_ucfY3hUbt.rj2oTU(i168, i164);
                                                            i162++;
                                                            jArr = jArr2;
                                                        }
                                                        long[] jArr3 = jArr;
                                                        vgE25n5N.ZcicS(jArr3);
                                                        int size10 = arrayList9.size();
                                                        int i169 = 0;
                                                        while (i169 < size10) {
                                                            Object obj10 = arrayList9.get(i169);
                                                            i169++;
                                                            int[] iArr13 = (int[]) obj10;
                                                            int length16 = iArr13.length;
                                                            int i170 = 0;
                                                            while (i170 < length16) {
                                                                int i171 = iArr13[i170];
                                                                i170++;
                                                                int i172 = iArr13[i170 % iArr13.length];
                                                                if (i171 < i172) {
                                                                    i13 = i169;
                                                                    j = (i171 << 32) | (i172 & 4294967295L);
                                                                    iArr2 = iArr13;
                                                                    i14 = length16;
                                                                } else {
                                                                    i13 = i169;
                                                                    iArr2 = iArr13;
                                                                    i14 = length16;
                                                                    j = (i171 & 4294967295L) | (i172 << 32);
                                                                }
                                                                int i173 = i156 - 1;
                                                                int i174 = 0;
                                                                while (true) {
                                                                    if (i174 > i173) {
                                                                        i15 = -1;
                                                                        break;
                                                                    }
                                                                    i15 = (i174 + i173) >>> 1;
                                                                    long j2 = jArr3[i15];
                                                                    if (j2 >= j) {
                                                                        if (j2 <= j) {
                                                                            break;
                                                                        }
                                                                        i173 = i15 - 1;
                                                                    } else {
                                                                        i174 = i15 + 1;
                                                                    }
                                                                }
                                                                if (i15 < 0) {
                                                                    i16 = 0;
                                                                } else {
                                                                    i16 = 1;
                                                                    for (int i175 = i15 - 1; i175 >= 0 && jArr3[i175] == j; i175--) {
                                                                        i16++;
                                                                    }
                                                                    for (int i176 = i15 + 1; i176 < i156 && jArr3[i176] == j; i176++) {
                                                                        i16++;
                                                                    }
                                                                }
                                                                if (i16 != 1) {
                                                                    obj = new yOgy53("ring edge not on exactly one triangle");
                                                                } else {
                                                                    iArr13 = iArr2;
                                                                    i169 = i13;
                                                                    length16 = i14;
                                                                }
                                                            }
                                                        }
                                                        int[] iArr14 = new int[i145];
                                                        for (int i177 = 0; i177 < i145; i177++) {
                                                            iArr14[i177] = -1;
                                                        }
                                                        for (int i178 : copyOf3) {
                                                            if (iArr14[i178] < 0) {
                                                                iArr14[i178] = 0;
                                                            }
                                                        }
                                                        int i179 = 0;
                                                        for (int i180 = 0; i180 < i145; i180++) {
                                                            if (iArr14[i180] == 0) {
                                                                iArr14[i180] = i179;
                                                                i179++;
                                                            }
                                                        }
                                                        double[] dArr31 = new double[i179 * 2];
                                                        for (int i181 = 0; i181 < i145; i181++) {
                                                            int i182 = iArr14[i181];
                                                            if (i182 >= 0) {
                                                                int i183 = i182 * 2;
                                                                dArr31[i183] = (dArr30[i181] * d13) + d84;
                                                                dArr31[i183 + 1] = (dArr29[i181] * d13) + d85;
                                                            }
                                                        }
                                                        int length17 = copyOf3.length;
                                                        int[] iArr15 = new int[length17];
                                                        for (int i184 = 0; i184 < length17; i184++) {
                                                            iArr15[i184] = iArr14[copyOf3[i184]];
                                                        }
                                                        int i185 = length17 / 3;
                                                        int[] iArr16 = new int[i185];
                                                        for (int i186 = 0; i186 < i185; i186++) {
                                                            iArr16[i186] = i186;
                                                        }
                                                        int i187 = i185 * 3;
                                                        long[] jArr4 = new long[i187];
                                                        int[] iArr17 = new int[i187];
                                                        int[] iArr18 = new int[i187];
                                                        for (int i188 = 0; i188 < i187; i188++) {
                                                            iArr18[i188] = i188;
                                                        }
                                                        int i189 = 0;
                                                        while (i189 < i185) {
                                                            int i190 = i189 * 3;
                                                            int i191 = i189;
                                                            int i192 = iArr15[i190];
                                                            int i193 = i190 + 1;
                                                            int[] iArr19 = iArr16;
                                                            int i194 = iArr15[i193];
                                                            int i195 = i190 + 2;
                                                            long[] jArr5 = jArr4;
                                                            int i196 = iArr15[i195];
                                                            jArr5[i190] = Graphics_ucfY3hUbt.rj2oTU(i192, i194);
                                                            iArr17[i190] = i191;
                                                            jArr5[i193] = Graphics_ucfY3hUbt.rj2oTU(i194, i196);
                                                            iArr17[i193] = i191;
                                                            jArr5[i195] = Graphics_ucfY3hUbt.rj2oTU(i196, i192);
                                                            iArr17[i195] = i191;
                                                            i189 = i191 + 1;
                                                            iArr16 = iArr19;
                                                            jArr4 = jArr5;
                                                        }
                                                        int[] iArr20 = iArr16;
                                                        long[] jArr6 = jArr4;
                                                        if (i187 < i46) {
                                                            Ads_z = z3;
                                                            iArr = iArr17;
                                                        } else {
                                                            int[] iArr21 = new int[i187];
                                                            int[] iArr22 = iArr18;
                                                            int i197 = 1;
                                                            while (i197 < i187) {
                                                                int[] iArr23 = iArr21;
                                                                int i198 = 0;
                                                                while (i198 < i187) {
                                                                    int i199 = i198;
                                                                    int min2 = Math.min(i199 + i197, i187);
                                                                    int i200 = i197;
                                                                    int i201 = (i197 * 2) + i199;
                                                                    int[] iArr24 = iArr17;
                                                                    int min3 = Math.min(i201, i187);
                                                                    boolean Ads_z4 = z3;
                                                                    int i202 = i199;
                                                                    int i203 = min2;
                                                                    while (i202 < min2 && i203 < min3) {
                                                                        int i204 = i203;
                                                                        int i205 = iArr22[i202];
                                                                        long j3 = jArr6[i205];
                                                                        int i206 = i202;
                                                                        int i207 = iArr22[i204];
                                                                        long j4 = jArr6[i207];
                                                                        if (j3 < j4 || (j3 == j4 && i205 <= i207)) {
                                                                            iArr23[i199] = i205;
                                                                            i199++;
                                                                            i203 = i204;
                                                                            i202 = i206 + 1;
                                                                        } else {
                                                                            iArr23[i199] = i207;
                                                                            i199++;
                                                                            i203 = i204 + 1;
                                                                            i202 = i206;
                                                                        }
                                                                    }
                                                                    int i208 = i203;
                                                                    for (int i209 = i202; i209 < min2; i209++) {
                                                                        iArr23[i199] = iArr22[i209];
                                                                        i199++;
                                                                    }
                                                                    for (int i210 = i208; i210 < min3; i210++) {
                                                                        iArr23[i199] = iArr22[i210];
                                                                        i199++;
                                                                    }
                                                                    iArr17 = iArr24;
                                                                    i197 = i200;
                                                                    i198 = i201;
                                                                    z3 = Ads_z4;
                                                                }
                                                                i197 *= 2;
                                                                iArr21 = iArr22;
                                                                iArr22 = iArr23;
                                                            }
                                                            Ads_z = z3;
                                                            iArr = iArr17;
                                                            if (iArr22 != iArr18) {
                                                                i3 = 0;
                                                                vgE25n5N.Je7HgT(0, 0, 14, iArr22, iArr18);
                                                                i4 = i3;
                                                                while (i4 < i187) {
                                                                    int i211 = i4 + 1;
                                                                    while (i211 < i187) {
                                                                        int i212 = iArr18[i211];
                                                                        long j5 = jArr6[i212];
                                                                        int i213 = iArr18[i4];
                                                                        if (j5 == jArr6[i213]) {
                                                                            int i214 = iArr[i213];
                                                                            int i215 = iArr[i212];
                                                                            while (true) {
                                                                                int i216 = iArr20[i214];
                                                                                if (i216 == i214) {
                                                                                    break;
                                                                                }
                                                                                int i217 = iArr20[i216];
                                                                                iArr20[i214] = i217;
                                                                                i214 = i217;
                                                                            }
                                                                            while (true) {
                                                                                int i218 = iArr20[i215];
                                                                                if (i218 == i215) {
                                                                                    break;
                                                                                }
                                                                                int i219 = iArr20[i218];
                                                                                iArr20[i215] = i219;
                                                                                i215 = i219;
                                                                            }
                                                                            if (i214 != i215) {
                                                                                if (i214 < i215) {
                                                                                    iArr20[i215] = i214;
                                                                                } else {
                                                                                    iArr20[i214] = i215;
                                                                                }
                                                                            }
                                                                            i211++;
                                                                        }
                                                                    }
                                                                    i4 = i211;
                                                                }
                                                                int[] iArr25 = new int[i185];
                                                                int[] iArr26 = new int[i185];
                                                                for (i5 = 0; i5 < i185; i5++) {
                                                                    iArr26[i5] = -1;
                                                                }
                                                                int i220 = 0;
                                                                for (i6 = 0; i6 < i185; i6++) {
                                                                    int i221 = i6;
                                                                    while (true) {
                                                                        int i222 = iArr20[i221];
                                                                        if (i222 == i221) {
                                                                            break;
                                                                        }
                                                                        int i223 = iArr20[i222];
                                                                        iArr20[i221] = i223;
                                                                        i221 = i223;
                                                                    }
                                                                    if (iArr26[i221] < 0) {
                                                                        iArr26[i221] = i220;
                                                                        i220++;
                                                                    }
                                                                    iArr25[i6] = iArr26[i221];
                                                                }
                                                                int[] iArr27 = new int[i179];
                                                                for (i7 = 0; i7 < i179; i7++) {
                                                                    iArr27[i7] = -1;
                                                                }
                                                                HashMap hashMap = new HashMap();
                                                                int[] copyOf4 = Arrays.copyOf(iArr15, length17);
                                                                double[] dArr32 = dArr31;
                                                                Ads_i8 = 0;
                                                                int i224 = 0;
                                                                while (Ads_i8 < i185) {
                                                                    int i225 = iArr25[Ads_i8];
                                                                    int i226 = i185;
                                                                    double[] dArr33 = dArr32;
                                                                    int i227 = i224;
                                                                    int i228 = 0;
                                                                    while (i228 < 3) {
                                                                        int i229 = (Ads_i8 * 3) + i228;
                                                                        int i230 = iArr15[i229];
                                                                        if (iArr27[i230] < 0) {
                                                                            iArr27[i230] = i225;
                                                                        }
                                                                        int[] iArr28 = iArr25;
                                                                        if (iArr27[i230] != i225) {
                                                                            i12 = Ads_i8;
                                                                            i11 = i179;
                                                                            long j6 = i225 | (i230 << 32);
                                                                            Integer num = (Integer) hashMap.get(Long.valueOf(j6));
                                                                            if (num == null) {
                                                                                int i231 = i11 + i227;
                                                                                Integer valueOf = Integer.valueOf(i231);
                                                                                i227++;
                                                                                int i232 = (i11 + i227) * 2;
                                                                                if (i232 > dArr33.length) {
                                                                                    dArr33 = Arrays.copyOf(dArr33, Math.max(dArr33.length * 2, i232));
                                                                                }
                                                                                int i233 = i231 * 2;
                                                                                int i234 = i230 * 2;
                                                                                dArr33[i233] = dArr31[i234];
                                                                                dArr33[i233 + 1] = dArr31[i234 + 1];
                                                                                hashMap.put(Long.valueOf(j6), valueOf);
                                                                                num = valueOf;
                                                                            }
                                                                            copyOf4[i229] = num.intValue();
                                                                        } else {
                                                                            i11 = i179;
                                                                            i12 = Ads_i8;
                                                                        }
                                                                        i228++;
                                                                        Ads_i8 = i12;
                                                                        i179 = i11;
                                                                        iArr25 = iArr28;
                                                                    }
                                                                    Ads_i8++;
                                                                    i185 = i226;
                                                                    i224 = i227;
                                                                    dArr32 = dArr33;
                                                                }
                                                                int[] iArr29 = iArr25;
                                                                z2 = true;
                                                                UI_i9 = (i179 + i224) * 2;
                                                                float[] fArr = new float[UI_i9];
                                                                for (i10 = 0; i10 < UI_i9; i10++) {
                                                                    fArr[i10] = (float) dArr32[i10];
                                                                }
                                                                obj = new S33gFAbCZ(new utsFAYc(fArr, copyOf4, iArr29, i220, pwy55fb.ul9uLJUM, pwy55fb.l844Z, pwy55fb.f6rOkeW * pwy55fb.UgSSdblux, pwy55fb.whjgU * pwy55fb.HFMOOd6dn, (float) d13));
                                                            }
                                                        }
                                                        i3 = 0;
                                                        i4 = i3;
                                                        while (i4 < i187) {
                                                        }
                                                        int[] iArr252 = new int[i185];
                                                        int[] iArr262 = new int[i185];
                                                        while (i5 < i185) {
                                                        }
                                                        int i2202 = 0;
                                                        while (i6 < i185) {
                                                        }
                                                        int[] iArr272 = new int[i179];
                                                        while (i7 < i179) {
                                                        }
                                                        HashMap hashMap2 = new HashMap();
                                                        int[] copyOf42 = Arrays.copyOf(iArr15, length17);
                                                        double[] dArr322 = dArr31;
                                                        Ads_i8 = 0;
                                                        int i2242 = 0;
                                                        while (Ads_i8 < i185) {
                                                        }
                                                        int[] iArr292 = iArr252;
                                                        z2 = true;
                                                        UI_i9 = (i179 + i2242) * 2;
                                                        float[] fArr2 = new float[UI_i9];
                                                        while (i10 < UI_i9) {
                                                        }
                                                        obj = new S33gFAbCZ(new utsFAYc(fArr2, copyOf42, iArr292, i2202, pwy55fb.ul9uLJUM, pwy55fb.l844Z, pwy55fb.f6rOkeW * pwy55fb.UgSSdblux, pwy55fb.whjgU * pwy55fb.HFMOOd6dn, (float) d13));
                                                    }
                                                    if ((obj instanceof S33gFAbCZ) || max <= d) {
                                                        break;
                                                        break;
                                                    }
                                                    i30 = i32 + 1;
                                                    eyVXRY2 = eyVXRY;
                                                    d6 = d;
                                                    Graphics_d10 = d2;
                                                    z3 = Ads_z;
                                                    str3 = str;
                                                    i29 = i2;
                                                    i28 = 0;
                                                } else {
                                                    obj = new yOgy53("Ads_no triangles inside");
                                                }
                                                Ads_z = z3;
                                                z2 = true;
                                                if (obj instanceof S33gFAbCZ) {
                                                    break;
                                                }
                                                i30 = i32 + 1;
                                                eyVXRY2 = eyVXRY;
                                                d6 = d;
                                                Graphics_d10 = d2;
                                                z3 = Ads_z;
                                                str3 = str;
                                                i29 = i2;
                                                i28 = 0;
                                            }
                                        }
                                        str = str3;
                                        i2 = i29;
                                        Ads_z = z3;
                                        z2 = true;
                                        if (obj instanceof S33gFAbCZ) {
                                        }
                                    }
                                }
                                return new Ghz9EcXw6(str3);
                            }
                        }
                    } else {
                        i26++;
                    }
                }
                return Y2sczN.f6rOkeW;
            }
        }
        return new Ghz9EcXw6("bad mask");
    }

    public static final ArrayList tGbU5au(ArrayList arrayList, float[] fArr, float[] fArr2, float[] fArr3, float f) {
        ArrayList arrayList2 = new ArrayList(24);
        int i = 0;
        for (int i2 = 0; i2 < 24; i2++) {
            double d = ((i2 * 2.0d) * 3.141592653589793d) / 24.0d;
            double d2 = f;
            arrayList2.add(oi1me3gJ(fArr, fArr2, (float) (Math.cos(d) * d2), fArr3, (float) (Math.sin(d) * d2)));
        }
        while (i < 24) {
            float[] fArr4 = (float[]) arrayList2.get(i);
            i++;
            arrayList.add(M2b6zB(fArr4, (float[]) arrayList2.get(i % 24)));
        }
        return arrayList2;
    }

    public static final OEaAD u7AVZt5(float f, float f2, float f3) {
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        float f4 = f3 / 2.0f;
        f6rOkeW2.AAWjF6fH(f, f2 - f4);
        f6rOkeW2.ADIKda(f + f4, f2);
        f6rOkeW2.ADIKda(f, f2 + f4);
        f6rOkeW2.ADIKda(f - f4, f2);
        f6rOkeW2.UgSSdblux();
        return f6rOkeW2;
    }

    public static final float udFZ2CUi(long j) {
        float f = j / 255.0f;
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static long ul9uLJUM(float f, float f2, float f3, float f4, int i) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        return f6rOkeW(f, f2, f3, f4, JUCKfGo.l844Z);
    }

    public static R7ZJN v1apS(wrznDVW wrzndvw) {
        PoseTrack_gUo9vfan guo9vfan;
        Integer num;
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        Object obj = null;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null || guo9vfan.O6GpiiET != null || (num = guo9vfan.qLct9R1Ik.f6rOkeW) == null) {
            return null;
        }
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
        return (R7ZJN) obj;
    }

    public static ArrayList vm8bbaTX(nrXNytE0o nrxnyte0o, double d, pWy55fb pwy55fb) {
        boolean[] zArr;
        int i;
        int[] iArr;
        int[] iArr2;
        double d2;
        int i2;
        double lfEweIeJ;
        int i3;
        int i4;
        int i5;
        nrXNytE0o nrxnyte0o2 = nrxnyte0o;
        int i6 = nrxnyte0o2.ezDzCv6;
        int i7 = nrxnyte0o2.f6rOkeW;
        int Ads_i8 = nrxnyte0o2.whjgU;
        int UI_i9 = i7 - 1;
        int i10 = UI_i9 * Ads_i8;
        boolean Ads_z = true;
        int i11 = Ads_i8 - 1;
        int i12 = (i7 * i11) + i10;
        int[] iArr3 = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr3[i13] = -1;
        }
        int[] iArr4 = new int[i12];
        for (int i14 = 0; i14 < i12; i14++) {
            iArr4[i14] = -1;
        }
        int i15 = 0;
        while (i15 < i11) {
            int i16 = 0;
            while (i16 < UI_i9) {
                boolean z2 = Ads_z;
                int[] iArr5 = iArr4;
                boolean whjgU2 = nrXNytE0o.whjgU(nrxnyte0o2, i7, d, i16, i15);
                int i17 = i16;
                int i18 = i17 + 1;
                boolean whjgU3 = nrXNytE0o.whjgU(nrxnyte0o, i7, d, i18, i15);
                int i19 = i15;
                int i20 = i19 + 1;
                nrxnyte0o2 = nrxnyte0o;
                int DataModel_i21 = (whjgU2 ? 1 : 0) | (whjgU3 ? (char) 2 : (char) 0) | (nrXNytE0o.whjgU(nrxnyte0o2, i7, d, i18, i20) ? 4 : 0) | (nrXNytE0o.whjgU(nrxnyte0o2, i7, d, i17, i20) ? 8 : 0);
                if (DataModel_i21 != 0 && DataModel_i21 != 15) {
                    int i22 = (UI_i9 * i19) + i17;
                    i3 = i7;
                    int i23 = (UI_i9 * i20) + i17;
                    int i24 = (i19 * i3) + i10;
                    i4 = UI_i9;
                    int i25 = i24 + i17;
                    i5 = i11;
                    int i26 = i24 + i18;
                    switch (DataModel_i21) {
                        case 1:
                        case 14:
                            nrXNytE0o.ezDzCv6(i22, i25, iArr3, iArr5);
                            break;
                        case 2:
                        case 13:
                            nrXNytE0o.ezDzCv6(i22, i26, iArr3, iArr5);
                            break;
                        case 3:
                        case 12:
                            nrXNytE0o.ezDzCv6(i25, i26, iArr3, iArr5);
                            break;
                        case 4:
                        case 11:
                            nrXNytE0o.ezDzCv6(i26, i23, iArr3, iArr5);
                            break;
                        case 5:
                        case 10:
                            boolean z3 = (nrxnyte0o2.f6rOkeW(i17, i20) + (nrxnyte0o2.f6rOkeW(i18, i20) + (nrxnyte0o2.f6rOkeW(i18, i19) + nrxnyte0o2.f6rOkeW(i17, i19)))) * 0.25d < d ? z2 : false;
                            if (DataModel_i21 == 5) {
                                if (z3) {
                                    nrXNytE0o.ezDzCv6(i22, i26, iArr3, iArr5);
                                    nrXNytE0o.ezDzCv6(i23, i25, iArr3, iArr5);
                                    break;
                                } else {
                                    nrXNytE0o.ezDzCv6(i22, i25, iArr3, iArr5);
                                    nrXNytE0o.ezDzCv6(i26, i23, iArr3, iArr5);
                                    break;
                                }
                            } else if (z3) {
                                nrXNytE0o.ezDzCv6(i22, i25, iArr3, iArr5);
                                nrXNytE0o.ezDzCv6(i26, i23, iArr3, iArr5);
                                break;
                            } else {
                                nrXNytE0o.ezDzCv6(i22, i26, iArr3, iArr5);
                                nrXNytE0o.ezDzCv6(i23, i25, iArr3, iArr5);
                                break;
                            }
                        case 6:
                        case 9:
                            nrXNytE0o.ezDzCv6(i22, i23, iArr3, iArr5);
                            break;
                        case 7:
                        case 8:
                            nrXNytE0o.ezDzCv6(i23, i25, iArr3, iArr5);
                            break;
                    }
                } else {
                    i3 = i7;
                    i4 = UI_i9;
                    i5 = i11;
                }
                iArr4 = iArr5;
                i15 = i19;
                i16 = i18;
                Ads_z = z2;
                i7 = i3;
                UI_i9 = i4;
                i11 = i5;
            }
            i15++;
            Ads_z = Ads_z;
        }
        int i27 = i7;
        int i28 = UI_i9;
        boolean Ads_z4 = Ads_z;
        int[] iArr6 = iArr4;
        boolean[] zArr2 = new boolean[i12];
        ArrayList arrayList = new ArrayList();
        double[] dArr = new double[256];
        int i29 = 0;
        while (i29 < i12) {
            if (zArr2[i29] || iArr3[i29] < 0) {
                zArr = zArr2;
                i = i10;
                iArr = iArr3;
            } else {
                int i30 = i29;
                int i31 = 0;
                int i32 = -1;
                while (true) {
                    zArr2[i30] = Ads_z4;
                    int i33 = i31 * 2;
                    if (i33 + 2 > dArr.length) {
                        dArr = Arrays.copyOf(dArr, dArr.length * 2);
                    }
                    if (i30 < i10) {
                        int i34 = i30 / i28;
                        int i35 = i30 % i28;
                        double f6rOkeW2 = nrxnyte0o2.f6rOkeW(i35, i34);
                        zArr = zArr2;
                        double f6rOkeW3 = nrxnyte0o2.f6rOkeW(i35 + 1, i34);
                        iArr2 = iArr3;
                        d2 = i35 + 0.5d + (f6rOkeW3 == f6rOkeW2 ? 0.5d : EffectDef_p54LN8d.lfEweIeJ((d - f6rOkeW2) / (f6rOkeW3 - f6rOkeW2), 0.0d, 1.0d));
                    } else {
                        zArr = zArr2;
                        iArr2 = iArr3;
                        d2 = ((i30 - i10) % i27) + 0.5d;
                    }
                    dArr[i33] = d2 - i6;
                    int i36 = i33 + 1;
                    if (i30 < i10) {
                        i2 = i31;
                        i = i10;
                        lfEweIeJ = ((i30 / i28) + 0.5d) - i6;
                        iArr = iArr2;
                    } else {
                        i2 = i31;
                        i = i10;
                        int i37 = i30 - i;
                        int i38 = i37 / i27;
                        int i39 = i37 % i27;
                        double f6rOkeW4 = nrxnyte0o2.f6rOkeW(i39, i38);
                        iArr = iArr2;
                        double f6rOkeW5 = nrxnyte0o2.f6rOkeW(i39, i38 + 1);
                        lfEweIeJ = ((i38 + 0.5d) + (f6rOkeW5 == f6rOkeW4 ? 0.5d : EffectDef_p54LN8d.lfEweIeJ((d - f6rOkeW4) / (f6rOkeW5 - f6rOkeW4), 0.0d, 1.0d))) - i6;
                    }
                    dArr[i36] = lfEweIeJ;
                    i31 = i2 + 1;
                    int i40 = iArr[i30];
                    int i41 = iArr6[i30];
                    if (i40 == i32 || i40 < 0) {
                        i40 = i41;
                    }
                    if (i40 >= 0 && i40 != i29 && i31 <= i12) {
                        i32 = i30;
                        i10 = i;
                        iArr3 = iArr;
                        i30 = i40;
                        zArr2 = zArr;
                    }
                }
                if (i31 >= 3) {
                    arrayList.add(Arrays.copyOf(dArr, i31 * 2));
                }
            }
            i29++;
            i10 = i;
            zArr2 = zArr;
            iArr3 = iArr;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        double d3 = pwy55fb.UgSSdblux;
        double d4 = pwy55fb.HFMOOd6dn;
        double d5 = pwy55fb.ul9uLJUM;
        double d6 = pwy55fb.l844Z;
        int size = arrayList.size();
        int i42 = 0;
        while (i42 < size) {
            Object obj = arrayList.get(i42);
            i42++;
            double[] dArr2 = (double[]) obj;
            dArr2.getClass();
            int length = dArr2.length / 2;
            double d7 = 0.0d;
            int i43 = 0;
            while (i43 < length) {
                int i44 = i43 + 1;
                int i45 = i43 * 2;
                int i46 = (i44 == length ? 0 : i44) * 2;
                d7 = x81uH1X.nccOKIk2y(dArr2[i46], dArr2[i45 + 1], dArr2[i45] * dArr2[i46 + 1], d7);
                i43 = i44;
            }
            if (Math.abs(d7 * 0.5d) >= 1.0d) {
                int length2 = dArr2.length / 2;
                double[] dArr3 = new double[length2 * 2];
                for (int i47 = 0; i47 < length2; i47++) {
                    int i48 = i47 * 2;
                    dArr3[i48] = (dArr2[i48] * d3) + d5;
                    int i49 = i48 + 1;
                    dArr3[i49] = (dArr2[i49] * d4) + d6;
                }
                arrayList2.add(dArr3);
            }
        }
        return arrayList2;
    }

    public static final String vnhhF08tq(VYOb3qYYf vYOb3qYYf, clnTCv2M clntcv2m) {
        vYOb3qYYf.getClass();
        clntcv2m.getClass();
        int i = M7xAkBJ.f6rOkeW[vYOb3qYYf.ordinal()];
        if (i == 1) {
            return clntcv2m.zhic5();
        }
        if (i == 2) {
            return clntcv2m.Yys6tP();
        }
        if (i == 3) {
            return clntcv2m.XKq2fHm9();
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final PKZt48 w1oFEcp8(oppTp4jub opptp4jub) {
        opptp4jub.getClass();
        switch (opptp4jub.ordinal()) {
            case 0:
                return (PKZt48) BAkae7gX.l844Z.getValue();
            case 1:
                return (PKZt48) BAkae7gX.UgSSdblux.getValue();
            case 2:
                return (PKZt48) BAkae7gX.HFMOOd6dn.getValue();
            case 3:
                return (PKZt48) BAkae7gX.pCMOplmOO.getValue();
            case 4:
                return (PKZt48) BAkae7gX.ADIKda.getValue();
            case 5:
                return (PKZt48) BAkae7gX.AAWjF6fH.getValue();
            case 6:
                return (PKZt48) BAkae7gX.QVd7WzeM.getValue();
            case 7:
                return (PKZt48) BAkae7gX.ETXmI.getValue();
            case 8:
                return (PKZt48) jW6AA4Gg.pCMOplmOO.getValue();
            case 9:
                return (PKZt48) BAkae7gX.yzolvGg.getValue();
            case 10:
                return (PKZt48) BAkae7gX.LyrUgTu.getValue();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static ArrayList wDcZsq(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        ArrayList y5Wb1RRUB = BVWVeKmIb.y5Wb1RRUB(list);
        ArrayList arrayList = new ArrayList();
        int size = y5Wb1RRUB.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = y5Wb1RRUB.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList2.add(new xhH7UL1(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, EffectDef_kpF3wsvz.efpUr(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static void wG8XtF(GH189hEdB gH189hEdB, long j, float f, boolean Ads_z, long j2, long j3, boolean z2, boolean z3, boolean Ads_z4, int i) {
        long j4;
        long j5;
        char c;
        GH189hEdB gH189hEdB2 = gH189hEdB;
        long j6 = (i & 8) != 0 ? dU0AlgD.f6rOkeW : j2;
        long j7 = (i & 16) != 0 ? dU0AlgD.whjgU : j3;
        boolean z5 = (i & 64) != 0 ? false : z3;
        boolean z6 = (i & Token.CATCH) != 0 ? false : Ads_z4;
        boolean z7 = (i & 256) == 0;
        gH189hEdB2.getClass();
        if (!z2 || (!Ads_z && !z6)) {
            j4 = j6;
            j5 = 4294967295L;
            c = ' ';
        } else if (z7) {
            float JYycKj = gH189hEdB2.JYycKj(1.5f) + Float.intBitsToFloat((int) (j & 4294967295L));
            j4 = j6;
            c = ' ';
            int i2 = (int) (j >> 32);
            OEaAD u7AVZt5 = u7AVZt5(Float.intBitsToFloat(i2), JYycKj, gH189hEdB2.JYycKj(4.0f) + f);
            j5 = 4294967295L;
            long j8 = FLGa5.whjgU;
            GH189hEdB.vw9q9qHLp(gH189hEdB2, u7AVZt5, FLGa5.ezDzCv6(j8, 0.08f), TimelineKeyframeEngine.ezDzCv6, null, 60);
            GH189hEdB.vw9q9qHLp(gH189hEdB2, u7AVZt5(Float.intBitsToFloat(i2), JYycKj, gH189hEdB2.JYycKj(2.0f) + f), FLGa5.ezDzCv6(j8, 0.16f), TimelineKeyframeEngine.ezDzCv6, null, 60);
            GH189hEdB.vw9q9qHLp(gH189hEdB, u7AVZt5(Float.intBitsToFloat(i2), JYycKj, f), FLGa5.ezDzCv6(j8, 0.3f), TimelineKeyframeEngine.ezDzCv6, null, 60);
            gH189hEdB2 = gH189hEdB;
        } else {
            j4 = j6;
            j5 = 4294967295L;
            c = ' ';
            GH189hEdB.vw9q9qHLp(gH189hEdB2, u7AVZt5(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), gH189hEdB2.JYycKj(2.0f) + f), FLGa5.ezDzCv6(FLGa5.whjgU, 0.5f), TimelineKeyframeEngine.ezDzCv6, null, 60);
        }
        if (z5) {
            GH189hEdB.vw9q9qHLp(gH189hEdB2, u7AVZt5(Float.intBitsToFloat((int) (j >> c)), Float.intBitsToFloat((int) (j & j5)), gH189hEdB2.JYycKj(5.0f) + f), FLGa5.l844Z, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        }
        if (z6) {
            OEaAD u7AVZt52 = u7AVZt5(Float.intBitsToFloat((int) (j >> c)), Float.intBitsToFloat((int) (j & j5)), f);
            GH189hEdB.vw9q9qHLp(gH189hEdB, u7AVZt52, dU0AlgD.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 60);
            GH189hEdB.vw9q9qHLp(gH189hEdB, u7AVZt52, XcKdE5p6S.IexGxNR, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        } else if (Ads_z) {
            GH189hEdB.vw9q9qHLp(gH189hEdB, u7AVZt5(Float.intBitsToFloat((int) (j >> c)), Float.intBitsToFloat((int) (j & j5)), f), j4, TimelineKeyframeEngine.ezDzCv6, null, 60);
        } else {
            GH189hEdB.vw9q9qHLp(gH189hEdB, u7AVZt5(Float.intBitsToFloat((int) (j >> c)), Float.intBitsToFloat((int) (j & j5)), f), j7, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long wZgCypW(float f, float f2, float f3, float f4, oCnYhsj ocnyhsj) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        if (ocnyhsj.ezDzCv6()) {
            long j = ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f))) << 32;
            int i10 = FLGa5.LyrUgTu;
            return j;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i11 = floatToRawIntBits >>> 31;
        int i12 = (floatToRawIntBits >>> 23) & 255;
        int i13 = floatToRawIntBits & 8388607;
        int i14 = 49;
        int i15 = 0;
        if (i12 == 255) {
            i2 = i13 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i12 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else if (i > 0) {
                int i16 = i13 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i16) + 1) | (i11 << 15);
                    short s = (short) i3;
                    int floatToRawIntBits2 = Float.floatToRawIntBits(f2);
                    int i17 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int i18 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i18 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i5 = 49;
                            i6 = 0;
                        } else if (i5 > 0) {
                            int i19 = i18 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i19) + 1) | (i17 << 15);
                                short s2 = (short) i7;
                                int floatToRawIntBits3 = Float.floatToRawIntBits(f3);
                                int i20 = floatToRawIntBits3 >>> 31;
                                Ads_i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int DataModel_i21 = 8388607 & floatToRawIntBits3;
                                if (Ads_i8 == 255) {
                                    i15 = DataModel_i21 == 0 ? 0 : 512;
                                    i14 = 31;
                                } else {
                                    int i22 = Ads_i8 - 112;
                                    if (i22 < 31) {
                                        if (i22 > 0) {
                                            i15 = DataModel_i21 >> 13;
                                            if ((floatToRawIntBits3 & 4096) != 0) {
                                                UI_i9 = (((i22 << 10) | i15) + 1) | (i20 << 15);
                                                long max = ((((short) UI_i9) & 65535) << 16) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((((int) ((Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (ocnyhsj.ezDzCv6 & 63);
                                                int i23 = FLGa5.LyrUgTu;
                                                return max;
                                            }
                                            i14 = i22;
                                        } else if (i22 >= -10) {
                                            int i24 = (DataModel_i21 | 8388608) >> (1 - i22);
                                            if ((i24 & 4096) != 0) {
                                                i24 += 8192;
                                            }
                                            i14 = 0;
                                            i15 = i24 >> 13;
                                        } else {
                                            i14 = 0;
                                        }
                                    }
                                }
                                UI_i9 = (i20 << 15) | (i14 << 10) | i15;
                                long max2 = ((((short) UI_i9) & 65535) << 16) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((((int) ((Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (ocnyhsj.ezDzCv6 & 63);
                                int i232 = FLGa5.LyrUgTu;
                                return max2;
                            }
                            i6 = i19;
                        } else if (i5 >= -10) {
                            int i25 = (i18 | 8388608) >> (1 - i5);
                            if ((i25 & 4096) != 0) {
                                i25 += 8192;
                            }
                            i6 = i25 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i17 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    int floatToRawIntBits32 = Float.floatToRawIntBits(f3);
                    int i202 = floatToRawIntBits32 >>> 31;
                    Ads_i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i212 = 8388607 & floatToRawIntBits32;
                    if (Ads_i8 == 255) {
                    }
                    UI_i9 = (i202 << 15) | (i14 << 10) | i15;
                    long max22 = ((((short) UI_i9) & 65535) << 16) | ((s & 65535) << 48) | ((s22 & 65535) << 32) | ((((int) ((Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (ocnyhsj.ezDzCv6 & 63);
                    int i2322 = FLGa5.LyrUgTu;
                    return max22;
                }
                i2 = i16;
            } else if (i >= -10) {
                int i26 = (i13 | 8388608) >> (1 - i);
                if ((i26 & 4096) != 0) {
                    i26 += 8192;
                }
                i2 = i26 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i11 << 15) | (i << 10);
        short s3 = (short) i3;
        int floatToRawIntBits22 = Float.floatToRawIntBits(f2);
        int i172 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i182 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i172 << 15) | (i5 << 10);
        short s222 = (short) i7;
        int floatToRawIntBits322 = Float.floatToRawIntBits(f3);
        int i2022 = floatToRawIntBits322 >>> 31;
        Ads_i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2122 = 8388607 & floatToRawIntBits322;
        if (Ads_i8 == 255) {
        }
        UI_i9 = (i2022 << 15) | (i14 << 10) | i15;
        long max222 = ((((short) UI_i9) & 65535) << 16) | ((s3 & 65535) << 48) | ((s222 & 65535) << 32) | ((((int) ((Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (ocnyhsj.ezDzCv6 & 63);
        int i23222 = FLGa5.LyrUgTu;
        return max222;
    }

    public static final long whjgU(int i) {
        long j = i << 32;
        int i2 = FLGa5.LyrUgTu;
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0117, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r8.NypfFTf(), java.lang.Integer.valueOf(r13)) == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void yzolvGg(UkuYJhI ukuYJhI, boolean Ads_z, String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        tkGRjv tkgrjv;
        BJ6if9D7 bJ6if9D7;
        boolean z2;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(1487386174);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(ukuYJhI) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.HFMOOd6dn(str) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            long j = !ukuYJhI.f6rOkeW() ? XcKdE5p6S.NypfFTf : Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 68.0f), kw71SC.whjgU(8.0f));
            long j2 = XcKdE5p6S.K9OlLG;
            tkGRjv tkgrjv2 = EffectDef_vg0.l844Z;
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j2, tkgrjv2), false, null, new wiscaxPx(1), oeH2scV0n, 11);
            boolean Ads_z4 = (i3 & 896) == 256;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (Ads_z4 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tWZdrgNAJ(13, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                i2 = i3;
            } else {
                i2 = i3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.wZgCypW;
            BJ6if9D7 bJ6if9D72 = BJ6if9D7.f6rOkeW;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 f6rOkeW3 = bJ6if9D72.f6rOkeW(ag92vGOx1, djrprtrj2);
            long j3 = j;
            uTZMx f6rOkeW4 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            PoseTrack_kDhNd.f6rOkeW(w1oFEcp8(ukuYJhI.f6rOkeW), null, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), j3, a9wpCYS2, 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i2 >> 9) & 14) | 3072, 1010);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            if (ukuYJhI.ezDzCv6 && ukuYJhI.f6rOkeW()) {
                a9wpCYS2.rinpGNjq6(-1884983046);
                bJ6if9D7 = bJ6if9D72;
                tkgrjv = tkgrjv2;
                z2 = false;
                wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_SzY3wFc.wDcZsq(K1RHrz.wZgCypW(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(ag92vGOx1, djrprtrj), 9.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12), 5.0f)), j3, tkgrjv), a9wpCYS2, 0);
            } else {
                tkgrjv = tkgrjv2;
                bJ6if9D7 = bJ6if9D72;
                z2 = false;
                a9wpCYS2.rinpGNjq6(-1897333942);
            }
            a9wpCYS2.VqSO4Lt(z2);
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(-1884690840);
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.yzolvGg), 5.0f), 14.0f), kw71SC.f6rOkeW), XcKdE5p6S.LjzdkTaiR, tkgrjv);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj2, z2);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg4);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
                z3 = true;
                PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, K1RHrz.wZgCypW(ag92vGOx1, 11.0f), XcKdE5p6S.nccOKIk2y, a9wpCYS2, 3504, 0);
                a9wpCYS2.VqSO4Lt(true);
            } else {
                z3 = true;
                a9wpCYS2.rinpGNjq6(-1897333942);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(z3);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vLDbb7rza(ukuYJhI, Ads_z, str, oeH2scV0n, i);
        }
    }

    public abstract void Je7HgT(boolean Ads_z);

    public abstract InputFilter[] Nz1TwXGk(InputFilter[] inputFilterArr);

    public abstract void VIhQS3(boolean Ads_z);
}
