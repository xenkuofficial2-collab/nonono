package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.view.DragEvent;
import android.view.Surface;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_iPX7E8r;
import androidx.compose.foundation.selection.BJ6if9D7;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import com.alluka.keyflawx.ui.PickWhipManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class ModelVideoImportPipeline {
    public static PKZt48 K9OlLG;
    public static PKZt48 VqSO4Lt;
    public static PKZt48 qLct9R1Ik;
    public static PKZt48 rj2oTU;
    public static final float[][] f6rOkeW = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] whjgU = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] ezDzCv6 = {95.047f, 100.0f, 108.883f};
    public static final float[][] ul9uLJUM = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final float l844Z = 1.0f;
    public static final h7SNN UgSSdblux = h7SNN.ETXmI;
    public static final DH5Fzgk HFMOOd6dn = DH5Fzgk.QVd7WzeM;
    public static final h7SNN pCMOplmOO = h7SNN.AAWjF6fH;
    public static final EgQKZ ADIKda = EgQKZ.AAWjF6fH;
    public static final Object AAWjF6fH = new Object();
    public static final a9 QVd7WzeM = new a9(0);
    public static final MLInfer_p40 ETXmI = new MLInfer_p40(20);
    public static final fc1 yzolvGg = new fc1(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final MediaCodec_khwFzL LyrUgTu = new MediaCodec_khwFzL(new Net_M1A8Hm7(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), 26, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final byte[] wZgCypW = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static int A05T2PMh(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean Ads_z = f4 > 0.008856452f;
        float f5 = Ads_z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!Ads_z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = ezDzCv6;
        return BV1igo.f6rOkeW(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static final void AAWjF6fH(xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(652794240);
        int i2 = i | 6;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                context.getClass();
                Object obj2 = null;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("import_arrangement", null);
                JdZMxY.ADIKda.getClass();
                Iterator it = JdZMxY.yzolvGg.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((JdZMxY) next).name(), string)) {
                        obj2 = next;
                        break;
                    }
                }
                JdZMxY jdZMxY = (JdZMxY) obj2;
                if (jdZMxY == null) {
                    jdZMxY = JdZMxY.AAWjF6fH;
                }
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(jdZMxY);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            String Z4ztLr = clntcv2m.Z4ztLr();
            JdZMxY jdZMxY2 = (JdZMxY) bcoboemnl.getValue();
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj) {
                NypfFTf2 = new ROs9uS2J(28, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            dLG4I dlg4i = (dLG4I) NypfFTf2;
            boolean ADIKda3 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf3 == obj) {
                NypfFTf3 = new ROs9uS2J(29, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj) {
                NypfFTf4 = new Graphics_Gae5Nh5(21);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            GDlMcAC gDlMcAC = (GDlMcAC) NypfFTf4;
            boolean ADIKda4 = a9wpCYS.ADIKda(context);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf5 == obj) {
                NypfFTf5 = new W8FEgu(context, bcoboemnl, 25);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            a9wpCYS2 = a9wpCYS;
            yzolvGg(Z4ztLr, JdZMxY.yzolvGg, jdZMxY2, dlg4i, dlg4i2, gDlMcAC, (dLG4I) NypfFTf5, a9wpCYS2, 12779520);
            xxxbs8 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new zYjMSV(xxxbs8, i, 3);
        }
    }

    public static BR5hKZl9 ABtCvv(BR5hKZl9 bR5hKZl9, long j) {
        R7ZJN r7zjn;
        HsZSY hsZSY;
        Object obj;
        bR5hKZl9.getClass();
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
            guo9vfan.getClass();
            HsZSY hsZSY2 = guo9vfan.qLct9R1Ik;
            Integer num = hsZSY2.f6rOkeW;
            if (num != null) {
                int intValue = num.intValue();
                Iterator it = guo9vfan.VqSO4Lt.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((R7ZJN) obj).f6rOkeW == intValue) {
                        break;
                    }
                }
                r7zjn = (R7ZJN) obj;
            } else {
                r7zjn = null;
            }
            if (r7zjn != null) {
                float f = r7zjn.ezDzCv6;
                hsZSY2.getClass();
                if (j == 0 || f <= TimelineKeyframeEngine.ezDzCv6) {
                    hsZSY = hsZSY2;
                } else {
                    float f2 = ((j / 1000.0f) * hsZSY2.whjgU) + hsZSY2.ul9uLJUM;
                    if (hsZSY2.ezDzCv6) {
                        f2 -= ((float) Math.floor(f2 / f)) * f;
                    }
                    hsZSY = HsZSY.f6rOkeW(hsZSY2, null, TimelineKeyframeEngine.ezDzCv6, false, EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, f), null, 23);
                }
                if (!hsZSY.equals(hsZSY2)) {
                    return uPkbNEF.f6rOkeW(upkbnef, PoseTrack_gUo9vfan.f6rOkeW(upkbnef.f6rOkeW, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, hsZSY, null, null, null, null, null, null, null, null, null, 134086655), null, 2);
                }
            }
        }
        return bR5hKZl9;
    }

    public static final void ADIKda(final OeH2scV0n oeH2scV0n, long j, final int i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        a9wpCYS.tGbU5au(-56046398);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.l844Z(i) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            boolean Ads_z = ((i3 & Token.DOT) == 32) | ((i3 & 896) == 256);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = TimelineKeyframeEngine.rDKpR1(i, j).toString();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final String str = (String) NypfFTf;
            final k9aSAXlAz k9asaxlaz = new k9aSAXlAz(0L, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, "tnum", 0L, 0, EffectDef_swMCD5Wa.kYyJL6z(13), null, 16646077);
            final VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            AudioDecodeAAC_Merged.f6rOkeW(null, null, EffectDef_ahYTF0COw.ABtCvv(1391066264, new GDlMcAC() { // from class: HHr31yo
                /* JADX WARN: Code restructure failed: missing block: B:43:0x0073, code lost:
                
                    if (((int) (defpackage.VflyhM.f6rOkeW(r5, defpackage.v9PYFr2V.ETXmI(r3, " / ", r3), r10, 0, 996).ezDzCv6 >> 32)) <= r1) goto L27;
                 */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    k9aSAXlAz k9asaxlaz2;
                    MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ipx7e8r.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    boolean z2 = false;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        int pCMOplmOO2 = uj7tU9.pCMOplmOO(ipx7e8r.whjgU);
                        String str2 = str;
                        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str2) | a9wpCYS2.l844Z(pCMOplmOO2);
                        Object NypfFTf2 = a9wpCYS2.NypfFTf();
                        k9aSAXlAz k9asaxlaz3 = k9asaxlaz;
                        if (HFMOOd6dn2 || NypfFTf2 == FIgRr.f6rOkeW) {
                            if (pCMOplmOO2 != Integer.MAX_VALUE) {
                                k9asaxlaz2 = k9asaxlaz3;
                            } else {
                                k9asaxlaz2 = k9asaxlaz3;
                            }
                            z2 = true;
                            NypfFTf2 = Boolean.valueOf(z2);
                            a9wpCYS2.IlzY9q(NypfFTf2);
                        } else {
                            k9asaxlaz2 = k9asaxlaz3;
                        }
                        boolean booleanValue = ((Boolean) NypfFTf2).booleanValue();
                        String xmVar = TimelineKeyframeEngine.rDKpR1(i, ((Number) oeH2scV0n.f6rOkeW()).longValue()).toString();
                        bRz34 brz34 = new bRz34();
                        int ul9uLJUM2 = brz34.ul9uLJUM(new lgwbZ1J(XcKdE5p6S.HyZdy, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65534));
                        try {
                            brz34.whjgU(xmVar);
                            brz34.ezDzCv6(ul9uLJUM2);
                            if (booleanValue) {
                                ul9uLJUM2 = brz34.ul9uLJUM(new lgwbZ1J(XcKdE5p6S.udFZ2CUi, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65534));
                                try {
                                    brz34.whjgU(" / " + str2);
                                } finally {
                                }
                            }
                            PoseTrack_SOH0xex.ezDzCv6(brz34.l844Z(), null, 0L, 0L, null, 0L, 0L, 0, false, 1, 0, null, null, k9asaxlaz2, a9wpCYS2, 0, 27648, 237566);
                        } finally {
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 3072, 7);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EMnjO(oeH2scV0n, j, i, i2);
        }
    }

    public static final Integer BeCsUfuE(qilMAlM7 qilmalm7, jzU7eHT jzu7eht, int i, int i2) {
        Integer BeCsUfuE;
        int[] iArr = qilmalm7.whjgU;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (qilmalm7.AAWjF6fH(i) && qilmalm7.ADIKda(i) == 206 && EffectDef_kpF3wsvz.efpUr(qilmalm7.K9OlLG(i, iArr), PoseTrack_ozfQRXd.l844Z)) {
                Object pCMOplmOO2 = qilmalm7.pCMOplmOO(i, 0);
                yuTZcCm yutzccm = pCMOplmOO2 instanceof yuTZcCm ? (yuTZcCm) pCMOplmOO2 : null;
                if (yutzccm != null && yutzccm.ADIKda == jzu7eht) {
                    return Integer.valueOf(i);
                }
            }
            if (qilmalm7.ul9uLJUM(i) && (BeCsUfuE = BeCsUfuE(qilmalm7, jzu7eht, i + 1, i3)) != null) {
                return Integer.valueOf(BeCsUfuE.intValue());
            }
            i = i3;
        }
    }

    public static final long CaRhJh1(int i, int i2, float f, float f2, float f3) {
        float f4 = (((i / 1000.0f) * 0.7f) + 0.15f) * f;
        float f5 = f - f3;
        if (f5 < f3) {
            f5 = f3;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f4, f3, f5);
        float f6 = (((i2 / 1000.0f) * 0.7f) + 0.15f) * f2;
        float UI_f7 = f2 - f3;
        if (UI_f7 < f3) {
            UI_f7 = f3;
        }
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f6, f3, UI_f7);
        return (Float.floatToRawIntBits(j8bBm6Bc2) & 4294967295L) | (Float.floatToRawIntBits(j8bBm6Bc) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object DeqBrqJkz(nioH8zx nioh8zx, ZoQjxgQI zoQjxgQI) {
        LSIOqD lSIOqD;
        int i;
        DataModel_EyVXRY eyVXRY;
        K1RHrz e;
        AVGymAT aVGymAT;
        if (zoQjxgQI instanceof LSIOqD) {
            lSIOqD = (LSIOqD) zoQjxgQI;
            int i2 = lSIOqD.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lSIOqD.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = lSIOqD.QVd7WzeM;
                i = lSIOqD.ETXmI;
                int i3 = 1;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    AVGymAT aVGymAT2 = new AVGymAT(i3, eyVXRY2);
                    try {
                        lSIOqD.ADIKda = eyVXRY2;
                        lSIOqD.AAWjF6fH = aVGymAT2;
                        lSIOqD.ETXmI = 1;
                        Object f6rOkeW2 = nioh8zx.f6rOkeW(aVGymAT2, lSIOqD);
                        Object obj2 = cHVQD.ADIKda;
                        if (f6rOkeW2 == obj2) {
                            return obj2;
                        }
                        eyVXRY = eyVXRY2;
                    } catch (K1RHrz e2) {
                        eyVXRY = eyVXRY2;
                        e = e2;
                        aVGymAT = aVGymAT2;
                        if (e.ADIKda != aVGymAT) {
                        }
                        return eyVXRY.ADIKda;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aVGymAT = lSIOqD.AAWjF6fH;
                    eyVXRY = lSIOqD.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (K1RHrz e3) {
                        e = e3;
                        if (e.ADIKda != aVGymAT) {
                            throw e;
                        }
                        return eyVXRY.ADIKda;
                    }
                }
                return eyVXRY.ADIKda;
            }
        }
        lSIOqD = new LSIOqD(zoQjxgQI);
        Object obj3 = lSIOqD.QVd7WzeM;
        i = lSIOqD.ETXmI;
        int i32 = 1;
        if (i != 0) {
        }
        return eyVXRY.ADIKda;
    }

    public static final void ETXmI(String str, String str2, OeH2scV0n oeH2scV0n, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        dLG4I dlg4i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        OeH2scV0n oeH2scV0n2;
        String str3;
        a9wpCYS.tGbU5au(-1774619646);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            dlg4i2 = dlg4i;
            PoseTrack_hIGoJBnT higojbnt = new PoseTrack_hIGoJBnT(clntcv2m, (bcOBOeMNL) NypfFTf, str2, oeH2scV0n, dlg4i2, 1);
            str3 = str2;
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n2, null, EffectDef_ahYTF0COw.ABtCvv(303334297, higojbnt, a9wpCYS), a9wpCYS2, ((i2 >> 6) & 14) | 384, 2);
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS2 = a9wpCYS;
            oeH2scV0n2 = oeH2scV0n;
            str3 = str2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(str, str3, oeH2scV0n2, dlg4i2, i);
        }
    }

    public static ArrayList EdgpIq(String str) {
        String str2;
        str.getClass();
        SNWLJ2D rinpGNjq6 = rinpGNjq6(str);
        if (rinpGNjq6 == null) {
            return null;
        }
        boolean Ads_z = rinpGNjq6.f6rOkeW;
        String str3 = rinpGNjq6.ezDzCv6;
        if (rinpGNjq6.ADIKda) {
            if (FrFCZD.EdgpIq(str3, '.') || str3.equals("weight")) {
                return null;
            }
            List<String> ul9uLJUM2 = QZ1oqTZB.ul9uLJUM(str3);
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ul9uLJUM2, 10));
            for (String str4 : ul9uLJUM2) {
                H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                arrayList.add(QZ1oqTZB.whjgU(rinpGNjq6.whjgU, str4));
            }
            return arrayList;
        }
        if (rinpGNjq6.pCMOplmOO || rinpGNjq6.AAWjF6fH) {
            return null;
        }
        if (rinpGNjq6.ul9uLJUM && EffectDef_kpF3wsvz.efpUr(str3, "rotation")) {
            str2 = "xyz";
        } else if (Ads_z && EffectDef_kpF3wsvz.efpUr(str3, "baseColorFactor")) {
            str2 = "rgba";
        } else {
            str2 = "rgb";
            if ((!Ads_z || !EffectDef_kpF3wsvz.efpUr(str3, "emissiveFactor")) && (Ads_z || !EffectDef_kpF3wsvz.efpUr(str3, "color"))) {
                return null;
            }
        }
        ArrayList arrayList2 = new ArrayList(str2.length());
        for (int i = 0; i < str2.length(); i++) {
            arrayList2.add(str + "." + str2.charAt(i));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x00a3, code lost:
    
        if (r0.equals("warp_magnify") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0133, code lost:
    
        r8 = defpackage.Timeline_xc1.LjzdkTaiR("center");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x00ad, code lost:
    
        if (r0.equals("blur_mocurves") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x00b7, code lost:
    
        if (r0.equals("kaleidoscope") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x00c1, code lost:
    
        if (r0.equals("cc_lens") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x00cb, code lost:
    
        if (r0.equals("edge_rays") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00fc, code lost:
    
        if (r0.equals("feedback") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0115, code lost:
    
        if (r0.equals("optics_compensation") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x011e, code lost:
    
        if (r0.equals("warp_polar") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0127, code lost:
    
        if (r0.equals("mirror") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0130, code lost:
    
        if (r0.equals("feedback_bubble") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0341, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r7.NypfFTf(), java.lang.Integer.valueOf(r13)) == false) goto L155;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(HyAptSK hyAptSK, List list, final long j, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        d1j8kzvbl v1apS;
        UdtMNj udtMNj;
        Collection<String> collection;
        Collection LjzdkTaiR;
        boolean ADIKda2;
        Object NypfFTf;
        Object whjgU2;
        Object obj;
        HyAptSK hyAptSK2;
        bcOBOeMNL bcoboemnl;
        Object obj2;
        xxxBs8 xxxbs8;
        long j2;
        Object obj3;
        Object obj4;
        Object obj5;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        hyAptSK.getClass();
        String str = hyAptSK.whjgU;
        String str2 = hyAptSK.f6rOkeW;
        list.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(1677488716);
        int i2 = (i & 6) == 0 ? (a9wpCYS2.ADIKda(hyAptSK) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            dlg4i2 = dlg4i;
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 2048 : 1024;
        } else {
            dlg4i2 = dlg4i;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            switch (str.hashCode()) {
                case -1756307046:
                    if (str.equals("mesh_warp")) {
                        yLL1s yll1s = new yLL1s(0, 15, 1);
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                        Iterator it = yll1s.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar = (vga4y9f) it;
                            if (!vga4y9fVar.QVd7WzeM) {
                                collection = arrayList;
                                Object obj6 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                                ADIKda2 = a9wpCYS2.ADIKda(obj6);
                                NypfFTf = a9wpCYS2.NypfFTf();
                                Object obj7 = FIgRr.f6rOkeW;
                                if (!ADIKda2 || NypfFTf == obj7) {
                                    NypfFTf = new SLua6ZE(1, obj6, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 16);
                                    a9wpCYS2.IlzY9q(NypfFTf);
                                }
                                igZqu igzqu = (igZqu) NypfFTf;
                                whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                                if (whjgU2 == null) {
                                    v1apS = a9wpCYS2.v1apS();
                                    if (v1apS != null) {
                                        udtMNj = new UdtMNj(hyAptSK, list, j, dlg4i, i, 1);
                                        v1apS.ul9uLJUM = udtMNj;
                                        break;
                                    }
                                } else {
                                    final ArrayList arrayList2 = new ArrayList();
                                    for (String str3 : collection) {
                                        Iterator it2 = list.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                obj4 = it2.next();
                                                Object key = ((DzgBfVgY) obj4).getKey();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(str3);
                                                obj3 = whjgU2;
                                                sb.append("X");
                                                String sb2 = sb.toString();
                                                str2.getClass();
                                                if (!EffectDef_kpF3wsvz.efpUr(key, "fx:" + str2 + ":" + sb2)) {
                                                    whjgU2 = obj3;
                                                }
                                            } else {
                                                obj3 = whjgU2;
                                                obj4 = null;
                                            }
                                        }
                                        DzgBfVgY dzgBfVgY = (DzgBfVgY) obj4;
                                        Iterator it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                obj5 = it3.next();
                                                Object key2 = ((DzgBfVgY) obj5).getKey();
                                                StringBuilder sb3 = new StringBuilder();
                                                sb3.append(str3);
                                                Iterator it4 = it3;
                                                sb3.append("Y");
                                                String sb4 = sb3.toString();
                                                str2.getClass();
                                                if (!EffectDef_kpF3wsvz.efpUr(key2, "fx:" + str2 + ":" + sb4)) {
                                                    it3 = it4;
                                                }
                                            } else {
                                                obj5 = null;
                                            }
                                        }
                                        DzgBfVgY dzgBfVgY2 = (DzgBfVgY) obj5;
                                        DataModel_yluye yluyeVar = (dzgBfVgY == null || dzgBfVgY2 == null) ? null : new DataModel_yluye(dzgBfVgY, dzgBfVgY2);
                                        if (yluyeVar != null) {
                                            arrayList2.add(yluyeVar);
                                        }
                                        whjgU2 = obj3;
                                    }
                                    Object obj8 = whjgU2;
                                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str2);
                                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn2 || NypfFTf2 == obj7) {
                                        NypfFTf2 = H6OWkXZ5h.yzolvGg(0, a9wpCYS2);
                                    }
                                    final DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf2;
                                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                                    if (NypfFTf3 == obj7) {
                                        NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(new YycEtMW9G(0L));
                                        a9wpCYS2.IlzY9q(NypfFTf3);
                                    }
                                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
                                    bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(arrayList2, a9wpCYS2);
                                    bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(Long.valueOf(j), a9wpCYS2);
                                    Object nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
                                    final long j3 = XcKdE5p6S.nxY6Wnl;
                                    final long j4 = XcKdE5p6S.LjzdkTaiR;
                                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                                    xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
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
                                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                                    if (!a9wpCYS2.w1oFEcp8) {
                                        obj = collection;
                                        break;
                                    } else {
                                        obj = collection;
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                                    xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux3);
                                    a9wpCYS2.WfEYtijf();
                                    if (a9wpCYS2.w1oFEcp8) {
                                        a9wpCYS2.ETXmI(oeH2scV0n);
                                    } else {
                                        a9wpCYS2.tbvUv();
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                                    dLG4I dlg4i3 = (dLG4I) igzqu;
                                    Object obj9 = obj;
                                    PoseTrack_SOH0xex.whjgU((String) dlg4i3.invoke("Drag points to adjust"), null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                                    int i3 = i2 & 896;
                                    boolean ADIKda3 = a9wpCYS.ADIKda(obj9) | a9wpCYS.ADIKda(obj8) | a9wpCYS.ADIKda(list) | a9wpCYS.ADIKda(hyAptSK) | (i3 == 256);
                                    Object NypfFTf4 = a9wpCYS.NypfFTf();
                                    if (ADIKda3 || NypfFTf4 == obj7) {
                                        Object dxfyw = new dXFyw(obj9, obj8, list, j, hyAptSK, 2);
                                        hyAptSK2 = hyAptSK;
                                        a9wpCYS.IlzY9q(dxfyw);
                                        NypfFTf4 = dxfyw;
                                    } else {
                                        hyAptSK2 = hyAptSK;
                                    }
                                    EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf4, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(217103395, new ATyQ5Q(igzqu, 1), a9wpCYS), a9wpCYS, 805306368, 510);
                                    a9wpCYS.VqSO4Lt(true);
                                    xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), arrayList2.size() == 1 ? 100.0f : 210.0f);
                                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                                    if (NypfFTf5 == obj7) {
                                        bcoboemnl = bcoboemnl2;
                                        NypfFTf5 = new vQg7V(bcoboemnl, 28);
                                        a9wpCYS.IlzY9q(NypfFTf5);
                                    } else {
                                        bcoboemnl = bcoboemnl2;
                                    }
                                    xxxBs8 l844Z2 = MediaCodec_X5PRUel.l844Z(pCMOplmOO2, (dLG4I) NypfFTf5);
                                    boolean ADIKda4 = a9wpCYS.ADIKda(obj8);
                                    Object NypfFTf6 = a9wpCYS.NypfFTf();
                                    if (ADIKda4 || NypfFTf6 == obj7) {
                                        NypfFTf6 = new knpFlr2(5, obj8);
                                        a9wpCYS.IlzY9q(NypfFTf6);
                                    }
                                    xxxBs8 f6rOkeW4 = PoseTrack_JJERC.f6rOkeW(l844Z2, false, (dLG4I) NypfFTf6);
                                    boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(rdgezzxe) | a9wpCYS.HFMOOd6dn(nxY6Wnl3);
                                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                                    if (HFMOOd6dn3 || NypfFTf7 == obj7) {
                                        NypfFTf7 = new PoseTrack_ZxLEdimD(nxY6Wnl, nxY6Wnl2, bcoboemnl, rdgezzxe, nxY6Wnl3, 1);
                                        a9wpCYS.IlzY9q(NypfFTf7);
                                    }
                                    xxxBs8 f6rOkeW5 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW4, str2, (PointerInputEventHandler) NypfFTf7);
                                    boolean ADIKda5 = a9wpCYS.ADIKda(arrayList2) | (i3 == 256) | a9wpCYS.ADIKda(hyAptSK2) | a9wpCYS.HFMOOd6dn(rdgezzxe);
                                    Object NypfFTf8 = a9wpCYS.NypfFTf();
                                    if (ADIKda5 || NypfFTf8 == obj7) {
                                        xxxbs8 = f6rOkeW5;
                                        final HyAptSK hyAptSK3 = hyAptSK2;
                                        obj2 = new dLG4I() { // from class: B8iVi
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj10) {
                                                int i4;
                                                int i5;
                                                long j5;
                                                long j6;
                                                int i6;
                                                long j7;
                                                GH189hEdB gH189hEdB = (GH189hEdB) obj10;
                                                gH189hEdB.getClass();
                                                long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.15f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.15f) & 4294967295L);
                                                long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.85f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.85f) & 4294967295L);
                                                int i7 = (int) (floatToRawIntBits2 >> 32);
                                                float intBitsToFloat = Float.intBitsToFloat(i7);
                                                float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
                                                long floatToRawIntBits3 = Float.floatToRawIntBits(intBitsToFloat);
                                                long floatToRawIntBits4 = Float.floatToRawIntBits(intBitsToFloat2);
                                                long j8 = j3;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j8, floatToRawIntBits, (floatToRawIntBits3 << 32) | (floatToRawIntBits4 & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                float intBitsToFloat3 = Float.intBitsToFloat(i7);
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j8, (Float.floatToRawIntBits(Float.intBitsToFloat(r8)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), floatToRawIntBits2, TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                int Ads_i8 = (int) (floatToRawIntBits >> 32);
                                                float intBitsToFloat4 = Float.intBitsToFloat(Ads_i8);
                                                int UI_i9 = (int) (floatToRawIntBits2 & 4294967295L);
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j8, floatToRawIntBits2, (Float.floatToRawIntBits(Float.intBitsToFloat(UI_i9)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat4) << 32), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                float intBitsToFloat5 = Float.intBitsToFloat(Ads_i8);
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j8, (Float.floatToRawIntBits(Float.intBitsToFloat(UI_i9)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat5) << 32), floatToRawIntBits, TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                long j9 = j8;
                                                HyAptSK hyAptSK4 = hyAptSK3;
                                                boolean efpUr = EffectDef_kpF3wsvz.efpUr(hyAptSK4.whjgU, "corner_pin");
                                                ArrayList arrayList3 = arrayList2;
                                                HyAptSK hyAptSK5 = hyAptSK4;
                                                long j10 = j4;
                                                long j11 = j;
                                                int i10 = 4;
                                                if (efpUr && arrayList3.size() == 4) {
                                                    Iterator it5 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(0, 1), new DataModel_yluye(1, 3), new DataModel_yluye(3, 2), new DataModel_yluye(2, 0)).iterator();
                                                    while (it5.hasNext()) {
                                                        DataModel_yluye yluyeVar2 = (DataModel_yluye) it5.next();
                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, j10, ModelVideoImportPipeline.pCMOplmOO(arrayList3, j11, gH189hEdB, ((Number) yluyeVar2.ADIKda).intValue()), ModelVideoImportPipeline.pCMOplmOO(arrayList3, j11, gH189hEdB, ((Number) yluyeVar2.AAWjF6fH).intValue()), gH189hEdB.JYycKj(2.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                        i10 = i10;
                                                        hyAptSK5 = hyAptSK5;
                                                        arrayList3 = arrayList3;
                                                        it5 = it5;
                                                        j11 = j11;
                                                    }
                                                }
                                                ArrayList arrayList4 = arrayList3;
                                                long j12 = j11;
                                                int i11 = i10;
                                                if (EffectDef_kpF3wsvz.efpUr(hyAptSK5.whjgU, "mesh_warp") && arrayList4.size() == 16) {
                                                    int i12 = 0;
                                                    while (i12 < i11) {
                                                        int i13 = 0;
                                                        while (i13 < i11) {
                                                            int i14 = (i12 * 4) + i13;
                                                            int i15 = 3;
                                                            if (i13 < 3) {
                                                                long j13 = j12;
                                                                i4 = i13;
                                                                i5 = i14;
                                                                j5 = j9;
                                                                j6 = j12;
                                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j5, ModelVideoImportPipeline.pCMOplmOO(arrayList4, j13, gH189hEdB, i14), ModelVideoImportPipeline.pCMOplmOO(arrayList4, j13, gH189hEdB, i14 + 1), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                                i15 = 3;
                                                            } else {
                                                                i4 = i13;
                                                                i5 = i14;
                                                                j5 = j9;
                                                                j6 = j12;
                                                            }
                                                            if (i12 < i15) {
                                                                long j14 = j6;
                                                                long pCMOplmOO3 = ModelVideoImportPipeline.pCMOplmOO(arrayList4, j14, gH189hEdB, i5);
                                                                long pCMOplmOO4 = ModelVideoImportPipeline.pCMOplmOO(arrayList4, j14, gH189hEdB, i5 + 4);
                                                                i6 = i12;
                                                                j7 = j14;
                                                                GH189hEdB.rGxYDgGQl(gH189hEdB, j5, pCMOplmOO3, pCMOplmOO4, TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                            } else {
                                                                i6 = i12;
                                                                j7 = j6;
                                                            }
                                                            long j15 = j5;
                                                            i13 = i4 + 1;
                                                            j12 = j7;
                                                            i12 = i6;
                                                            i11 = 4;
                                                            j9 = j15;
                                                        }
                                                        j9 = j9;
                                                        i11 = 4;
                                                        i12++;
                                                    }
                                                }
                                                long j16 = j9;
                                                long j17 = j12;
                                                Iterator it6 = oq9Xze3p.udFZ2CUi(arrayList4).iterator();
                                                while (true) {
                                                    vga4y9f vga4y9fVar2 = (vga4y9f) it6;
                                                    if (!vga4y9fVar2.QVd7WzeM) {
                                                        return RHta768t.f6rOkeW;
                                                    }
                                                    int nextInt = vga4y9fVar2.nextInt();
                                                    GH189hEdB.nRQYckxJL(gH189hEdB, nextInt == rdgezzxe.HFMOOd6dn() ? j10 : j16, gH189hEdB.JYycKj(6.0f), ModelVideoImportPipeline.pCMOplmOO(arrayList4, j17, gH189hEdB, nextInt), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                }
                                            }
                                        };
                                        j2 = j3;
                                        a9wpCYS.IlzY9q(obj2);
                                    } else {
                                        xxxbs8 = f6rOkeW5;
                                        obj2 = NypfFTf8;
                                        j2 = j3;
                                    }
                                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) obj2, a9wpCYS, 0);
                                    PoseTrack_SOH0xex.whjgU((String) dlg4i3.invoke("Point coordinates are percentages Ads_of the layer"), null, j2, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                                    a9wpCYS2 = a9wpCYS;
                                    a9wpCYS2.VqSO4Lt(true);
                                    break;
                                }
                            } else {
                                arrayList.add("point" + vga4y9fVar.nextInt());
                            }
                        }
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        udtMNj = new UdtMNj(hyAptSK, list, j, dlg4i2, i, 0);
                        v1apS.ul9uLJUM = udtMNj;
                    }
                    break;
                case -1522420090:
                    break;
                case -1073910849:
                    break;
                case -879997241:
                    break;
                case -499392269:
                    break;
                case -292311924:
                    if (str.equals("cc_sphere")) {
                        LjzdkTaiR = Timeline_xc1.LjzdkTaiR("offset");
                        collection = LjzdkTaiR;
                        Object obj62 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                        ADIKda2 = a9wpCYS2.ADIKda(obj62);
                        NypfFTf = a9wpCYS2.NypfFTf();
                        Object obj72 = FIgRr.f6rOkeW;
                        if (!ADIKda2) {
                        }
                        NypfFTf = new SLua6ZE(1, obj62, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 16);
                        a9wpCYS2.IlzY9q(NypfFTf);
                        igZqu igzqu2 = (igZqu) NypfFTf;
                        whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                        if (whjgU2 == null) {
                        }
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                    break;
                case -191501435:
                    break;
                case -43386667:
                    if (str.equals("cc_cylinder")) {
                        LjzdkTaiR = Timeline_xc1.LjzdkTaiR("position");
                        collection = LjzdkTaiR;
                        Object obj622 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                        ADIKda2 = a9wpCYS2.ADIKda(obj622);
                        NypfFTf = a9wpCYS2.NypfFTf();
                        Object obj722 = FIgRr.f6rOkeW;
                        if (!ADIKda2) {
                        }
                        NypfFTf = new SLua6ZE(1, obj622, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 16);
                        a9wpCYS2.IlzY9q(NypfFTf);
                        igZqu igzqu22 = (igZqu) NypfFTf;
                        whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                        if (whjgU2 == null) {
                        }
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                    break;
                case -24142795:
                    if (str.equals("cc_spotlight")) {
                        LjzdkTaiR = oq9Xze3p.w1oFEcp8("from", "to");
                        collection = LjzdkTaiR;
                        Object obj6222 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                        ADIKda2 = a9wpCYS2.ADIKda(obj6222);
                        NypfFTf = a9wpCYS2.NypfFTf();
                        Object obj7222 = FIgRr.f6rOkeW;
                        if (!ADIKda2) {
                        }
                        NypfFTf = new SLua6ZE(1, obj6222, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 16);
                        a9wpCYS2.IlzY9q(NypfFTf);
                        igZqu igzqu222 = (igZqu) NypfFTf;
                        whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                        if (whjgU2 == null) {
                        }
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                    break;
                case 224437963:
                    break;
                case 593889661:
                    break;
                case 958076527:
                    break;
                case 1107521118:
                    break;
                case 1658621162:
                    break;
                case 1913856171:
                    if (str.equals("corner_pin")) {
                        LjzdkTaiR = oq9Xze3p.w1oFEcp8("topLeft", "topRight", "bottomLeft", "bottomRight");
                        collection = LjzdkTaiR;
                        Object obj62222 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                        ADIKda2 = a9wpCYS2.ADIKda(obj62222);
                        NypfFTf = a9wpCYS2.NypfFTf();
                        Object obj72222 = FIgRr.f6rOkeW;
                        if (!ADIKda2) {
                        }
                        NypfFTf = new SLua6ZE(1, obj62222, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 16);
                        a9wpCYS2.IlzY9q(NypfFTf);
                        igZqu igzqu2222 = (igZqu) NypfFTf;
                        whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                        if (whjgU2 == null) {
                        }
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                    break;
                default:
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                    }
                    break;
            }
        }
        a9wpCYS2.VIhQS3();
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            udtMNj = new UdtMNj(hyAptSK, list, j, dlg4i, i, 2);
            v1apS.ul9uLJUM = udtMNj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object HyZdy(nioH8zx nioh8zx, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        mZ319E mz319e;
        int i;
        HZG6iE9 hZG6iE92;
        DataModel_EyVXRY eyVXRY;
        K1RHrz e;
        be7B4w be7b4w;
        Object obj;
        ba1 ba1Var = EffectDef_kpF3wsvz.K9OlLG;
        if (zoQjxgQI instanceof mZ319E) {
            mz319e = (mZ319E) zoQjxgQI;
            int i2 = mz319e.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mz319e.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj2 = mz319e.ETXmI;
                i = mz319e.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    eyVXRY2.ADIKda = ba1Var;
                    be7B4w be7b4w2 = new be7B4w(hZG6iE9, 2, eyVXRY2);
                    try {
                        mz319e.ADIKda = (ml5g8EE) hZG6iE9;
                        mz319e.AAWjF6fH = eyVXRY2;
                        mz319e.QVd7WzeM = be7b4w2;
                        mz319e.yzolvGg = 1;
                        Object f6rOkeW2 = nioh8zx.f6rOkeW(be7b4w2, mz319e);
                        Object obj3 = cHVQD.ADIKda;
                        if (f6rOkeW2 == obj3) {
                            return obj3;
                        }
                        hZG6iE92 = hZG6iE9;
                        eyVXRY = eyVXRY2;
                    } catch (K1RHrz e2) {
                        hZG6iE92 = hZG6iE9;
                        eyVXRY = eyVXRY2;
                        e = e2;
                        be7b4w = be7b4w2;
                        if (e.ADIKda != be7b4w) {
                            throw e;
                        }
                        obj = eyVXRY.ADIKda;
                        if (obj == ba1Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    be7b4w = mz319e.QVd7WzeM;
                    eyVXRY = mz319e.AAWjF6fH;
                    hZG6iE92 = (HZG6iE9) mz319e.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                    } catch (K1RHrz e3) {
                        e = e3;
                        if (e.ADIKda != be7b4w) {
                        }
                        obj = eyVXRY.ADIKda;
                        if (obj == ba1Var) {
                        }
                    }
                }
                obj = eyVXRY.ADIKda;
                if (obj == ba1Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element matching the predicate " + hZG6iE92);
            }
        }
        mz319e = new mZ319E(zoQjxgQI);
        Object obj22 = mz319e.ETXmI;
        i = mz319e.yzolvGg;
        if (i != 0) {
        }
        obj = eyVXRY.ADIKda;
        if (obj == ba1Var) {
        }
    }

    public static float ICM9sxe() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static final long IexGxNR(float f, float f2, long j) {
        float intBitsToFloat = (f - Float.intBitsToFloat((int) (j >> 32))) / 2.0f;
        float intBitsToFloat2 = (f2 - Float.intBitsToFloat((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final WOEy44YKY IlzY9q(NkUGF nkUGF, AW1fgN aW1fgN, XnPHA xnPHA, Float f) {
        A9rhusi3U.f6rOkeW.getClass();
        BJZW2 bjzw2 = BJZW2.f6rOkeW;
        v01 v01Var = new v01(nkUGF, 11, eNIMli.ADIKda);
        bW8tfPp l844Z2 = GLRender_Nah0nt.l844Z(f);
        URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) v01Var.QVd7WzeM;
        nioH8zx nioh8zx = (nioH8zx) v01Var.AAWjF6fH;
        Pi26iq7t pi26iq7t = xnPHA.equals(MBId0VMUb.f6rOkeW) ? Pi26iq7t.ADIKda : Pi26iq7t.ETXmI;
        S0zrp61M s0zrp61M = new S0zrp61M(xnPHA, nioh8zx, l844Z2, f, null, 10);
        URTwCe9Pt u7AVZt5 = EffectDef_kg2B870dM.u7AVZt5(aW1fgN, uRTwCe9Pt);
        wSDr76aBL apkvdpv = pi26iq7t == Pi26iq7t.AAWjF6fH ? new apkvdpV(u7AVZt5, s0zrp61M) : new gmEdy1(u7AVZt5, true);
        apkvdpv.nATouEU(pi26iq7t, apkvdpv, s0zrp61M);
        return new WOEy44YKY(l844Z2);
    }

    public static final Object JDp16(nioH8zx nioh8zx, HZG6iE9 hZG6iE9, ml5g8EE ml5g8ee) {
        int i = LLZtAsc.f6rOkeW;
        Object f6rOkeW2 = efpUr(new VYxHGpMK(new NoxK2(hZG6iE9, null, 0), nioh8zx, eNIMli.ADIKda, -2, cLucnww.ADIKda), 0).f6rOkeW(ihc8ZPH.ADIKda, ml5g8ee);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        if (f6rOkeW2 != chvqd) {
            f6rOkeW2 = rHta768t;
        }
        return f6rOkeW2 == chvqd ? f6rOkeW2 : rHta768t;
    }

    public static int JYycKj(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        Analytics_hLre3N.wZgCypW("Cannot round NaN value.");
        return 0;
    }

    public static final String Je7HgT(GQXct gQXct, clnTCv2M clntcv2m) {
        gQXct.getClass();
        clntcv2m.getClass();
        int ordinal = gQXct.ordinal();
        if (ordinal == 0) {
            return clntcv2m.eV98xC0();
        }
        if (ordinal == 1) {
            return clntcv2m.D07Uk();
        }
        if (ordinal == 2) {
            return clntcv2m.W2cV2SiD();
        }
        if (ordinal == 3) {
            return clntcv2m.xBmcM();
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static void Jtx7w0m(MediaCodec_khwFzL khwfzl, Net_M1A8Hm7 m1A8Hm7) {
        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) khwfzl.AAWjF6fH;
        long[] jArr = (long[]) m1A8Hm72.QVd7WzeM;
        long[] jArr2 = (long[]) m1A8Hm7.QVd7WzeM;
        long[] jArr3 = new long[10];
        EffectDef_q6Jrxn.jFnKp(jArr, jArr2);
        long[] jArr4 = (long[]) m1A8Hm72.AAWjF6fH;
        long[] jArr5 = (long[]) m1A8Hm7.ETXmI;
        EffectDef_q6Jrxn.jFnKp(jArr4, jArr5);
        long[] jArr6 = (long[]) khwfzl.QVd7WzeM;
        EffectDef_q6Jrxn.jFnKp(jArr6, (long[]) m1A8Hm7.AAWjF6fH);
        EffectDef_q6Jrxn.lfEweIeJ(jArr6, jArr6, jArr6);
        long[] jArr7 = (long[]) m1A8Hm72.ETXmI;
        EffectDef_q6Jrxn.lfEweIeJ(jArr7, jArr2, jArr5);
        EffectDef_q6Jrxn.jFnKp(jArr3, jArr7);
        EffectDef_q6Jrxn.lfEweIeJ(jArr7, jArr4, jArr);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr4, jArr4, jArr);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr, jArr3, jArr7);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr6, jArr6, jArr4);
    }

    public static void K54fJgGL(MediaCodec_khwFzL khwfzl, WorkMgr_UtE8I3HR0 utE8I3HR0, fc1 fc1Var) {
        Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) utE8I3HR0.AAWjF6fH;
        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) khwfzl.AAWjF6fH;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) m1A8Hm72.QVd7WzeM;
        long[] jArr3 = (long[]) m1A8Hm7.ETXmI;
        long[] jArr4 = (long[]) m1A8Hm7.QVd7WzeM;
        EffectDef_q6Jrxn.lfEweIeJ(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) m1A8Hm72.ETXmI;
        EffectDef_q6Jrxn.j8bBm6Bc(jArr5, jArr3, jArr4);
        EffectDef_q6Jrxn.BeCsUfuE(jArr5, jArr5, fc1Var.whjgU);
        long[] jArr6 = fc1Var.f6rOkeW;
        long[] jArr7 = (long[]) m1A8Hm72.AAWjF6fH;
        EffectDef_q6Jrxn.BeCsUfuE(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) khwfzl.QVd7WzeM;
        EffectDef_q6Jrxn.BeCsUfuE(jArr8, (long[]) utE8I3HR0.QVd7WzeM, fc1Var.ezDzCv6);
        fc1Var.f6rOkeW(jArr2, (long[]) m1A8Hm7.AAWjF6fH);
        EffectDef_q6Jrxn.lfEweIeJ(jArr, jArr2, jArr2);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr2, jArr7, jArr5);
        EffectDef_q6Jrxn.lfEweIeJ(jArr5, jArr7, jArr5);
        EffectDef_q6Jrxn.lfEweIeJ(jArr7, jArr, jArr8);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr8, jArr, jArr8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v46 */
    public static final void K9OlLG(final wrznDVW wrzndvw, final AQxJ86p36 aQxJ86p36, final Ary37 ary37, final long j, final BiWD0 biWD0, final N1fObMQ n1fObMQ, final Timeline_DK9QFO dk9qfo, final boolean Ads_z, final HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE92;
        final Ary37 ary372;
        boolean z2;
        Object obj;
        final bcOBOeMNL bcoboemnl;
        final Ary37 ary373;
        PoseTrack_A9wpCYS a9wpCYS3;
        bcOBOeMNL bcoboemnl2;
        PoseTrack_wD4niY6G wd4niy6g;
        boolean z3;
        ?? UI_r6;
        boolean Ads_z4;
        boolean z5;
        boolean z6;
        boolean z7;
        a9wpCYS.tGbU5au(-1012317789);
        int i2 = i | (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | (a9wpCYS.ADIKda(aQxJ86p36) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(ary37) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(biWD0) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(n1fObMQ) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dk9qfo) ? 1048576 : 524288) | (a9wpCYS.pCMOplmOO(Ads_z) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(hZG6iE9) ? 67108864 : 33554432);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (38347923 & i2) != 38347922)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            PoseTrack_wD4niY6G VIhQS3 = Timeline_t78RT.VIhQS3(WfEYtijf(wrzndvw, biWD0, n1fObMQ), wrzndvw.f6rOkeW, aQxJ86p36, ary37.f6rOkeW, j, dk9qfo);
            if (VIhQS3 == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i3 = 0;
                    hZG6iE92 = new HZG6iE9(wrzndvw, aQxJ86p36, ary37, j, biWD0, n1fObMQ, dk9qfo, Ads_z, hZG6iE9, i, i3) { // from class: PtNqs5RcD
                        public final /* synthetic */ wrznDVW AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ Ary37 ETXmI;
                        public final /* synthetic */ Timeline_DK9QFO K9OlLG;
                        public final /* synthetic */ BiWD0 LyrUgTu;
                        public final /* synthetic */ AQxJ86p36 QVd7WzeM;
                        public final /* synthetic */ boolean VqSO4Lt;
                        public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                        public final /* synthetic */ N1fObMQ wZgCypW;
                        public final /* synthetic */ long yzolvGg;

                        {
                            this.ADIKda = i3;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i4 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i4) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    ModelVideoImportPipeline.K9OlLG(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    ModelVideoImportPipeline.K9OlLG(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE92;
                }
                return;
            }
            LinkedHashSet linkedHashSet = VIhQS3.ezDzCv6;
            PoseTrack_wD4niY6G wd4niy6g2 = VIhQS3;
            final bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new H0hgFJ9(wrzndvw, biWD0, n1fObMQ, j, dk9qfo, Ads_z, hZG6iE9), a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (NypfFTf == ss1Var) {
                umLoksz bZnQgG = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(bZnQgG);
                obj2 = bZnQgG;
            }
            umLoksz umloksz = (umLoksz) obj2;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj3 = NypfFTf2;
            if (NypfFTf2 == ss1Var) {
                DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk);
                obj3 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj3;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj4 = NypfFTf3;
            if (NypfFTf3 == ss1Var) {
                DataModel_V5wTnZ Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk2);
                obj4 = Nz1TwXGk2;
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj4;
            String str = ary37.l844Z;
            Ary37 ary374 = str != null ? (Ary37) aQxJ86p36.whjgU.get(str) : null;
            ArrayList AAWjF6fH2 = Timeline_t78RT.AAWjF6fH(ary37.f6rOkeW);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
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
            ArrayList arrayList = AAWjF6fH2;
            AudioDecodeAAC_Merged.pCMOplmOO(PoseTrack_vkKG5k.UgSSdblux(ary37), new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.wZgCypW, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
            String mYdOu1Q = clntcv2m.mYdOu1Q();
            int i4 = i2 & 896;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.ADIKda(aQxJ86p36) | (i4 == 256);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf4 == ss1Var) {
                ary372 = ary37;
                z2 = false;
                final boolean z8 = false ? 1 : 0;
                OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: WaLCjFX2
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i5 = z8;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        bcOBOeMNL bcoboemnl5 = nxY6Wnl;
                        Ary37 ary375 = ary372;
                        switch (i5) {
                            case 0:
                                ((H0hgFJ9) bcoboemnl5.getValue()).f6rOkeW(aQxJ86p36, new knpFlr2(29, ary375));
                                break;
                            default:
                                H0hgFJ9 h0hgFJ9 = (H0hgFJ9) bcoboemnl5.getValue();
                                h0hgFJ9.getClass();
                                AQxJ86p36 aQxJ86p362 = aQxJ86p36;
                                aQxJ86p362.getClass();
                                wrznDVW wrzndvw2 = h0hgFJ9.f6rOkeW;
                                PoseTrack_Wceabcfl ezDzCv62 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw2, h0hgFJ9.whjgU, h0hgFJ9.ezDzCv6), wrzndvw2.f6rOkeW, aQxJ86p362, h0hgFJ9.ul9uLJUM, h0hgFJ9.UgSSdblux, h0hgFJ9.l844Z).ul9uLJUM(ary375.f6rOkeW).ezDzCv6();
                                if (ezDzCv62.f6rOkeW()) {
                                    h0hgFJ9.HFMOOd6dn.invoke(ezDzCv62.f6rOkeW, ezDzCv62.whjgU);
                                    break;
                                }
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(oeH2scV0n);
                obj = oeH2scV0n;
            } else {
                ary372 = ary37;
                z2 = false;
                obj = NypfFTf4;
            }
            Timeline_L4D3H2.f6rOkeW(mYdOu1Q, (OeH2scV0n) obj, false, null, false, a9wpCYS, 0, 28);
            if (ary374 != null) {
                a9wpCYS.rinpGNjq6(-1561726658);
                String qrcXwAQp = ((Boolean) bcoboemnl3.getValue()).booleanValue() ? clntcv2m.qrcXwAQp() : clntcv2m.qeHVffBS();
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.ADIKda(aQxJ86p36) | (i4 == 256 ? true : z2) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.HFMOOd6dn(ary374);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf5 == ss1Var) {
                    Ary37 ary375 = ary372;
                    SudRigEj sudRigEj = new SudRigEj(aQxJ86p36, ary375, umloksz, bcoboemnl3, nxY6Wnl, bcoboemnl4, ary374);
                    ary373 = ary375;
                    bcoboemnl = nxY6Wnl;
                    bcoboemnl2 = bcoboemnl4;
                    a9wpCYS.IlzY9q(sudRigEj);
                    NypfFTf5 = sudRigEj;
                } else {
                    Ary37 ary376 = ary372;
                    bcoboemnl = nxY6Wnl;
                    ary373 = ary376;
                    bcoboemnl2 = bcoboemnl4;
                }
                a9wpCYS3 = a9wpCYS;
                Timeline_L4D3H2.f6rOkeW(qrcXwAQp, (OeH2scV0n) NypfFTf5, false, null, false, a9wpCYS3, 0, 28);
            } else {
                Ary37 ary377 = ary372;
                bcoboemnl = nxY6Wnl;
                ary373 = ary377;
                a9wpCYS3 = a9wpCYS;
                bcoboemnl2 = bcoboemnl4;
                a9wpCYS3.rinpGNjq6(-1183322437);
            }
            a9wpCYS3.VqSO4Lt(z2);
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                ?? r1 = z2;
                while (r1 < size) {
                    ?? r62 = arrayList;
                    Object obj5 = r62.get(r1);
                    int i5 = r1 + 1;
                    wd4niy6g = wd4niy6g2;
                    if (!wd4niy6g.l844Z.contains((String) obj5)) {
                        z3 = z2;
                        UI_r6 = r62;
                        break;
                    } else {
                        wd4niy6g2 = wd4niy6g;
                        arrayList = r62;
                        r1 = i5;
                    }
                }
            }
            wd4niy6g = wd4niy6g2;
            UI_r6 = arrayList;
            z3 = true;
            if (!UI_r6.isEmpty()) {
                int size2 = UI_r6.size();
                ?? r2 = z2;
                while (r2 < size2) {
                    Object obj6 = UI_r6.get(r2);
                    r2++;
                    if (wd4niy6g.ul9uLJUM.contains((String) obj6)) {
                        Ads_z4 = true;
                        break;
                    }
                }
            }
            Ads_z4 = z2;
            boolean z9 = linkedHashSet.size() == 3 ? true : z2;
            boolean HFMOOd6dn4 = a9wpCYS3.HFMOOd6dn(bcoboemnl) | a9wpCYS3.ADIKda(aQxJ86p36) | (i4 == 256 ? true : z2);
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf6 == ss1Var) {
                z5 = true;
                final boolean z10 = true ? 1 : 0;
                NypfFTf6 = new OeH2scV0n() { // from class: WaLCjFX2
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int UI_i52 = z10;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        bcOBOeMNL bcoboemnl5 = bcoboemnl;
                        Ary37 ary3752 = ary373;
                        switch (UI_i52) {
                            case 0:
                                ((H0hgFJ9) bcoboemnl5.getValue()).f6rOkeW(aQxJ86p36, new knpFlr2(29, ary3752));
                                break;
                            default:
                                H0hgFJ9 h0hgFJ9 = (H0hgFJ9) bcoboemnl5.getValue();
                                h0hgFJ9.getClass();
                                AQxJ86p36 aQxJ86p362 = aQxJ86p36;
                                aQxJ86p362.getClass();
                                wrznDVW wrzndvw2 = h0hgFJ9.f6rOkeW;
                                PoseTrack_Wceabcfl ezDzCv62 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw2, h0hgFJ9.whjgU, h0hgFJ9.ezDzCv6), wrzndvw2.f6rOkeW, aQxJ86p362, h0hgFJ9.ul9uLJUM, h0hgFJ9.UgSSdblux, h0hgFJ9.l844Z).ul9uLJUM(ary3752.f6rOkeW).ezDzCv6();
                                if (ezDzCv62.f6rOkeW()) {
                                    h0hgFJ9.HFMOOd6dn.invoke(ezDzCv62.f6rOkeW, ezDzCv62.whjgU);
                                    break;
                                }
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS3.IlzY9q(NypfFTf6);
            } else {
                z5 = true;
            }
            qLct9R1Ik(z3, Ads_z4, z9, (OeH2scV0n) NypfFTf6, a9wpCYS, 0);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(z5);
            if (linkedHashSet.size() == 3) {
                a9wpCYS2.rinpGNjq6(1288183583);
                a9wpCYS2.VqSO4Lt(z2);
                z6 = z2;
            } else {
                a9wpCYS2.rinpGNjq6(2120273687);
                PoseTrack_SOH0xex.whjgU(clntcv2m.wcOHhm(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                z6 = false;
                a9wpCYS2.VqSO4Lt(false);
            }
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(2120277115);
                PoseTrack_SOH0xex.whjgU(clntcv2m.vm8bbaTX(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                z7 = false;
            } else {
                z7 = z6;
                a9wpCYS2.rinpGNjq6(1288183583);
            }
            a9wpCYS2.VqSO4Lt(z7);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i6 = 1;
            hZG6iE92 = new HZG6iE9(wrzndvw, aQxJ86p36, ary37, j, biWD0, n1fObMQ, dk9qfo, Ads_z, hZG6iE9, i, i6) { // from class: PtNqs5RcD
                public final /* synthetic */ wrznDVW AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ Ary37 ETXmI;
                public final /* synthetic */ Timeline_DK9QFO K9OlLG;
                public final /* synthetic */ BiWD0 LyrUgTu;
                public final /* synthetic */ AQxJ86p36 QVd7WzeM;
                public final /* synthetic */ boolean VqSO4Lt;
                public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                public final /* synthetic */ N1fObMQ wZgCypW;
                public final /* synthetic */ long yzolvGg;

                {
                    this.ADIKda = i6;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj22, Object obj32) {
                    int i42 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i42) {
                        case 0:
                            ((Integer) obj32).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            ModelVideoImportPipeline.K9OlLG(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj22, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj32).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            ModelVideoImportPipeline.K9OlLG(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj22, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE92;
        }
    }

    public static final void LjzdkTaiR(GQXct gQXct, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(15926643);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.l844Z(gQXct.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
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
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new EIp4PDjR(bcoboemnl, i3);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_ts0.ADIKda((OeH2scV0n) NypfFTf2, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(1221530391, new PoseTrack_IBowIUW(clntcv2m, 13, gQXct), a9wpCYS2), a9wpCYS2, 1572870, 62);
            boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new EIp4PDjR(bcoboemnl, 5);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-53759842, new Graphics_aQLJ5IA(gQXct, dlg4i, oeH2scV0n, bcoboemnl, clntcv2m), a9wpCYS2);
            a9wpCYS2 = a9wpCYS;
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf3, whjgU2, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, ABtCvv, a9wpCYS2, 432, 2040);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR((Object) gQXct, (Object) dlg4i, oeH2scV0n, i, 10);
        }
    }

    public static final void LyrUgTu(String str, boolean Ads_z, OeH2scV0n oeH2scV0n, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(2128360831);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            tjvwl whjgU2 = kw71SC.whjgU(12.0f);
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(xxxbs8, whjgU2);
            long j = XcKdE5p6S.K9OlLG;
            xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, EffectDef_vg0.l844Z);
            if (Ads_z) {
                j = XcKdE5p6S.rDKpR1;
            }
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(BJ6if9D7.whjgU(EffectDef_rFNUJbAal.K9OlLG(whjgU3, 2.0f, j, whjgU2), Ads_z, new wiscaxPx(3), oeH2scV0n), 6.0f, 10.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS, 48);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            EffectDef_wUzRf.f6rOkeW(K1RHrz.K9OlLG(ag92vGOx1, 48.0f, 32.0f), dlg4i, a9wpCYS, ((i2 >> 6) & Token.DOT) | 6);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, Ads_z ? ZSYDwg6.LyrUgTu : ZSYDwg6.yzolvGg, null, 0L, new SZcY8lIx(3), 0L, 2, false, 1, 0, null, null, a9wpCYS, (i2 & 14) | 24576, 24960, 240554);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_e1hDne(str, Ads_z, oeH2scV0n, dlg4i, xxxbs8, i, 7);
        }
    }

    public static final ArrayList M2b6zB(ziZyFV zizyfv, OeH2scV0n oeH2scV0n, clnTCv2M clntcv2m) {
        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
        ArrayList HFMOOd6dn2 = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(HFMOOd6dn2, 10));
        int size = HFMOOd6dn2.size();
        int i = 0;
        while (i < size) {
            Object obj = HFMOOd6dn2.get(i);
            i++;
            String str = (String) obj;
            String upperCase = FrFCZD.Jtx7w0m(str, '.', "").toUpperCase(Locale.ROOT);
            upperCase.getClass();
            String concat = clntcv2m.ttsFboFV4(FrFCZD.RB9Whqf(str, '.', str)).concat(upperCase.length() != 0 ? " ".concat(upperCase) : "");
            yLL1s yll1s = str.equals("weight") ? new yLL1s(0, 100, 1) : str.startsWith("stick.") ? new yLL1s(-100, 100, 1) : str.startsWith("rot.") ? new yLL1s(-720, 720, 1) : new yLL1s(-20000, 20000, 1);
            H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
            arrayList.add(new UrnQF9PpA(QZ1oqTZB.whjgU(zizyfv.f6rOkeW, str), concat, v9PYFr2V.ETXmI(zizyfv.whjgU, " · ", concat), yll1s, oeH2scV0n));
        }
        return arrayList;
    }

    public static final long NypfFTf(g6 g6Var) {
        DragEvent dragEvent = (DragEvent) g6Var.AAWjF6fH;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L);
    }

    public static final nioH8zx Nz1TwXGk(nioH8zx nioh8zx) {
        return ((nioh8zx instanceof w53NJuo74) || (nioh8zx instanceof QwgkdO6)) ? nioh8zx : new QwgkdO6(nioh8zx);
    }

    public static final void O6GpiiET(deoSURiQh deosuriqh, int i, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2;
        xxxBs8 ezDzCv62;
        boolean Ads_z;
        deoSURiQh deosuriqh2 = deosuriqh;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(1184976661);
        int i3 = (i2 & 6) == 0 ? (a9wpCYS3.HFMOOd6dn(deosuriqh2) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS3.l844Z(i) ? 32 : 16;
        }
        int i4 = 256;
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS3.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        boolean z2 = false;
        if (a9wpCYS3.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i5 = 0;
            for (Object obj : oq9Xze3p.w1oFEcp8(clntcv2m.UyMHhyIR3(), clntcv2m.iJTsKYpa(), clntcv2m.RXas4Q7Ka())) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str = (String) obj;
                boolean z3 = i == i5 ? true : z2;
                ezDzCv62 = deosuriqh2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                xxxBs8 ezDzCv63 = K1RHrz.ezDzCv6(ezDzCv62, 1.0f);
                boolean l844Z2 = ((i3 & 896) == i4 ? true : z2) | a9wpCYS3.l844Z(i5);
                Object NypfFTf = a9wpCYS3.NypfFTf();
                if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new VZ5KUK(dlg4i, i5, 7);
                    a9wpCYS3.IlzY9q(NypfFTf);
                }
                xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(ezDzCv63, false, null, null, (OeH2scV0n) NypfFTf, 15);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z2);
                int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, HFMOOd6dn2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS3.WfEYtijf();
                if (a9wpCYS3.w1oFEcp8) {
                    a9wpCYS3.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS3.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, ul9uLJUM2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
                uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS3, 48);
                int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                int i7 = i3;
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx1);
                a9wpCYS3.WfEYtijf();
                if (a9wpCYS3.w1oFEcp8) {
                    a9wpCYS3.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS3.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH2);
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                PoseTrack_SOH0xex.whjgU(str, null, z3 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, z3 ? ZSYDwg6.K9OlLG : ZSYDwg6.yzolvGg, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24576, 0, 262058);
                if (z3) {
                    a9wpCYS4.rinpGNjq6(1058384915);
                    xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 24.0f), 2.0f), XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(1.0f));
                    Ads_z = false;
                    wu3fxQOM.f6rOkeW(whjgU2, a9wpCYS4, 0);
                } else {
                    Ads_z = false;
                    a9wpCYS4.rinpGNjq6(-1560393617);
                }
                a9wpCYS4.VqSO4Lt(Ads_z);
                a9wpCYS4.VqSO4Lt(true);
                a9wpCYS4.VqSO4Lt(true);
                deosuriqh2 = deosuriqh;
                z2 = Ads_z;
                i5 = i6;
                i4 = 256;
                i3 = i7;
                a9wpCYS3 = a9wpCYS4;
            }
            a9wpCYS2 = a9wpCYS3;
        } else {
            a9wpCYS2 = a9wpCYS3;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EKo3vQoi(deosuriqh, i, dlg4i, i2, 0);
        }
    }

    public static int OR3ZV9Ue(double d) {
        if (Double.isNaN(d)) {
            Analytics_hLre3N.wZgCypW("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        if (r13 == r12) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(String str, String str2, String str3, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        Object obj;
        a9wpCYS.tGbU5au(1576637910);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str3) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 14;
            boolean Ads_z = i3 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, str2));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean z2 = i3 == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            boolean z3 = i3 == 4;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf3 == obj2) {
                NypfFTf3 = new DataModel_cC6426(0L);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            DataModel_cC6426 cc6426 = (DataModel_cC6426) NypfFTf3;
            fFCP1 ffcp1 = (fFCP1) a9wpCYS.QVd7WzeM(RyRPy.ADIKda);
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(16), ZSYDwg6.K9OlLG, null, null, null, 0L, 0, 0L, null, 16777208);
            TYxuuP tYxuuP = (TYxuuP) bcoboemnl.getValue();
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            int i4 = 0;
            Mh1YfN8t mh1YfN8t = new Mh1YfN8t(0, 7, Token.CASE);
            boolean ADIKda2 = a9wpCYS.ADIKda(ffcp1);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda2) {
                obj = obj2;
            } else {
                obj = obj2;
            }
            NypfFTf4 = new oh2sV(ffcp1, i4);
            a9wpCYS.IlzY9q(NypfFTf4);
            XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf4, null, 62);
            xxxBs8 rGxYDgGQl = K1RHrz.rGxYDgGQl(Ag92vGOx1.f6rOkeW, 40.0f, 220.0f);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(cc6426);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf5 == obj) {
                NypfFTf5 = new XmFRe(bcoboemnl2, bcoboemnl, cc6426);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            xxxBs8 whjgU2 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(rGxYDgGQl, (dLG4I) NypfFTf5);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(cc6426) | ((i2 & 7168) == 2048);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf6 == obj) {
                NypfFTf6 = new f1nT5(25, dlg4i, bcoboemnl, cc6426);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) NypfFTf6, whjgU2, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(-23527021, new EffectDef_yTfyK(5, str3, k9asaxlaz, bcoboemnl), a9wpCYS), a9wpCYS, 102236160, 221184, 15896);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(str, str2, str3, dlg4i, i, 5);
        }
    }

    public static final boolean QsFrG(DataModel_ku1nCC8J ku1ncc8j, dLG4I dlg4i) {
        int i;
        DoXrBk doXrBk;
        Object invoke;
        pXEiAqk QVd7WzeM2;
        boolean nccOKIk2y;
        do {
            synchronized (AAWjF6fH) {
                KkJzWQO kkJzWQO = ku1ncc8j.ADIKda;
                kkJzWQO.getClass();
                KkJzWQO kkJzWQO2 = (KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO);
                i = kkJzWQO2.ul9uLJUM;
                doXrBk = kkJzWQO2.ezDzCv6;
            }
            doXrBk.getClass();
            eO5ub549 yzolvGg2 = doXrBk.yzolvGg();
            invoke = dlg4i.invoke(yzolvGg2);
            DoXrBk pCMOplmOO2 = yzolvGg2.pCMOplmOO();
            if (EffectDef_kpF3wsvz.efpUr(pCMOplmOO2, doXrBk)) {
                break;
            }
            KkJzWQO kkJzWQO3 = ku1ncc8j.ADIKda;
            kkJzWQO3.getClass();
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                nccOKIk2y = nccOKIk2y((KkJzWQO) PoseTrack_ZdhyOTyW9.LjzdkTaiR(kkJzWQO3, ku1ncc8j, QVd7WzeM2), i, pCMOplmOO2, true);
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM2, ku1ncc8j);
        } while (!nccOKIk2y);
        return ((Boolean) invoke).booleanValue();
    }

    public static long RB9Whqf(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | hnbcH(i, bArr);
    }

    public static long RJNeFuOXC(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        Analytics_hLre3N.wZgCypW("Cannot round NaN value.");
        return 0L;
    }

    public static VbBTmg UgSSdblux(File file) {
        ZSYDwg6 zSYDwg6 = ZSYDwg6.yzolvGg;
        hkKMMD5[] hkkmmd5Arr = new hkKMMD5[0];
        WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(3);
        ArrayList arrayList = (ArrayList) oDfsaj.AAWjF6fH;
        int i = zSYDwg6.ADIKda;
        if (1 > i || i >= 1001) {
            ZI9iNdU.f6rOkeW("'wght' value must be in [1, 1000]. Actual: " + i);
        }
        arrayList.add(new ltDHTtb(i));
        arrayList.add(new YGLrEd(TimelineKeyframeEngine.ezDzCv6));
        oDfsaj.pCMOplmOO(hkkmmd5Arr);
        return new VbBTmg(file, zSYDwg6, new VqSDH2((hkKMMD5[]) arrayList.toArray(new hkKMMD5[arrayList.size()])));
    }

    public static final int UhKhm3qDn(DataModel_ku1nCC8J ku1ncc8j) {
        KkJzWQO kkJzWQO = ku1ncc8j.ADIKda;
        kkJzWQO.getClass();
        return ((KkJzWQO) PoseTrack_ZdhyOTyW9.ADIKda(kkJzWQO)).l844Z;
    }

    public static Integer VIhQS3(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        Integer num = (Integer) qTFpCLH;
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VqSO4Lt(final wrznDVW wrzndvw, final AQxJ86p36 aQxJ86p36, final long j, final BiWD0 biWD0, final N1fObMQ n1fObMQ, final Timeline_DK9QFO dk9qfo, final R33OqMyX r33OqMyX, final int i, final long j2, final HZG6iE9 hZG6iE9, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        boolean Ads_z;
        d1j8kzvbl v1apS;
        bcOBOeMNL bcoboemnl;
        Object obj;
        a9wpCYS.tGbU5au(-408003468);
        int i3 = i2 | (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | (a9wpCYS.ADIKda(aQxJ86p36) ? 32 : 16) | (a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(biWD0) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(n1fObMQ) ? 16384 : 8192) | (a9wpCYS.ADIKda(dk9qfo) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(r33OqMyX) ? 1048576 : 524288) | (a9wpCYS.l844Z(i) ? 8388608 : 4194304) | (a9wpCYS.UgSSdblux(j2) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(hZG6iE9) ? 536870912 : 268435456);
        char c = a9wpCYS.ADIKda(dlg4i) ? (char) 4 : (char) 2;
        if ((i3 & 306783379) == 306783378 && (c & 3) == 2) {
            Ads_z = false;
            if (a9wpCYS.EdgpIq(i3 & 1, Ads_z)) {
                a9wpCYS.VIhQS3();
            } else {
                boolean booleanValue = ((Boolean) r33OqMyX.ezDzCv6.getValue()).booleanValue();
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new H0hgFJ9(wrzndvw, biWD0, n1fObMQ, j, dk9qfo, booleanValue, hZG6iE9), a9wpCYS);
                Timeline_CIEeezFy WfEYtijf = WfEYtijf(wrzndvw, biWD0, n1fObMQ);
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(wrzndvw.f6rOkeW) | a9wpCYS.HFMOOd6dn(WfEYtijf) | ((i3 & 896) == 256) | a9wpCYS.pCMOplmOO(booleanValue) | a9wpCYS.HFMOOd6dn(dk9qfo);
                Object NypfFTf = a9wpCYS.NypfFTf();
                Object obj2 = FIgRr.f6rOkeW;
                if (HFMOOd6dn2 || NypfFTf == obj2) {
                    bcoboemnl = nxY6Wnl;
                    Object obj3 = Timeline_t78RT.pCMOplmOO(WfEYtijf, wrzndvw.f6rOkeW, aQxJ86p36, j, booleanValue, dk9qfo).f6rOkeW;
                    a9wpCYS.IlzY9q(obj3);
                    obj = obj3;
                } else {
                    bcoboemnl = nxY6Wnl;
                    obj = NypfFTf;
                }
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                List list = ecfmv.ul9uLJUM.kYyJL6z;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PoseTrack_YF7Lw) it.next()).f6rOkeW);
                }
                int i4 = 3670016 & i3;
                boolean ADIKda2 = a9wpCYS.ADIKda(ecfmv) | (i4 == 1048576);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                dLG4I dlg4i2 = null;
                boolean z2 = false;
                Object obj4 = NypfFTf2;
                if (ADIKda2 || NypfFTf2 == obj2) {
                    Object xh2PCzxk = new Graphics_Xh2PCzxk((Object) ecfmv, (Object) r33OqMyX, (Skjdi) (z2 ? 1 : 0), 19);
                    a9wpCYS.IlzY9q(xh2PCzxk);
                    obj4 = xh2PCzxk;
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) obj4, arrayList);
                PoseTrack_mbfFPq97 mbffpq97 = new PoseTrack_mbfFPq97(i < 1 ? 1 : i, wrzndvw.pCMOplmOO, wrzndvw.ezDzCv6(j2));
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(aQxJ86p36);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                Object obj5 = NypfFTf3;
                if (HFMOOd6dn3 || NypfFTf3 == obj2) {
                    Object nfjpvko = new nFJpvKo(aQxJ86p36, bcoboemnl, 2);
                    a9wpCYS.IlzY9q(nfjpvko);
                    obj5 = nfjpvko;
                }
                dLG4I dlg4i3 = (dLG4I) obj5;
                if (dlg4i == null) {
                    a9wpCYS.rinpGNjq6(-72606365);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(-72606364);
                    boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(dlg4i);
                    Object NypfFTf4 = a9wpCYS.NypfFTf();
                    Object obj6 = NypfFTf4;
                    if (HFMOOd6dn4 || NypfFTf4 == obj2) {
                        Object iqi7puyi = new iQi7puyI(dlg4i, 18);
                        a9wpCYS.IlzY9q(iqi7puyi);
                        obj6 = iqi7puyi;
                    }
                    dlg4i2 = (dLG4I) obj6;
                    a9wpCYS.VqSO4Lt(false);
                }
                String whjgU2 = r33OqMyX.whjgU();
                boolean z3 = i4 == 1048576;
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                Object obj7 = NypfFTf5;
                if (z3 || NypfFTf5 == obj2) {
                    Object ongiya = new oNGiYA(r33OqMyX, 5);
                    a9wpCYS.IlzY9q(ongiya);
                    obj7 = ongiya;
                }
                EffectDef_NDs8Sf.ezDzCv6(ecfmv, aQxJ86p36, mbffpq97, dlg4i3, dlg4i2, whjgU2, (dLG4I) obj7, a9wpCYS, i3 & Token.DOT, 0);
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9(aQxJ86p36, j, biWD0, n1fObMQ, dk9qfo, r33OqMyX, i, j2, hZG6iE9, dlg4i, i2) { // from class: gONIc
                    public final /* synthetic */ AQxJ86p36 AAWjF6fH;
                    public final /* synthetic */ BiWD0 ETXmI;
                    public final /* synthetic */ int K9OlLG;
                    public final /* synthetic */ Timeline_DK9QFO LyrUgTu;
                    public final /* synthetic */ long QVd7WzeM;
                    public final /* synthetic */ long VqSO4Lt;
                    public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                    public final /* synthetic */ dLG4I rj2oTU;
                    public final /* synthetic */ R33OqMyX wZgCypW;
                    public final /* synthetic */ N1fObMQ yzolvGg;

                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj8, Object obj9) {
                        ((Integer) obj9).getClass();
                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                        ModelVideoImportPipeline.VqSO4Lt(wrznDVW.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj8, YjE2wtb2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        Ads_z = true;
        if (a9wpCYS.EdgpIq(i3 & 1, Ads_z)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final Timeline_CIEeezFy WfEYtijf(wrznDVW wrzndvw, BiWD0 biWD0, N1fObMQ n1fObMQ) {
        DataModel_yluye yluyeVar;
        wrzndvw.getClass();
        String str = wrzndvw.f6rOkeW;
        biWD0.getClass();
        n1fObMQ.getClass();
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(biWD0.f6rOkeW.QVd7WzeM);
        ArrayList arrayList = new ArrayList();
        for (Object obj : veVFw0SX) {
            if (tGbU5au((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            DataModel_yluye yluyeVar2 = null;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) obj2;
            List ADIKda2 = biWD0.ADIKda(str, str2);
            if (ADIKda2.isEmpty()) {
                ADIKda2 = null;
            }
            if (ADIKda2 != null) {
                Map singletonMap = Collections.singletonMap(str, ADIKda2);
                singletonMap.getClass();
                yluyeVar2 = new DataModel_yluye(str2, singletonMap);
            }
            if (yluyeVar2 != null) {
                arrayList2.add(yluyeVar2);
            }
        }
        Map M2b6zB = P70L5.M2b6zB(arrayList2);
        LinkedHashMap UgSSdblux2 = n1fObMQ.UgSSdblux();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : UgSSdblux2.entrySet()) {
            if (tGbU5au((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str3 = (String) entry2.getKey();
            z55NQeg z55nqeg = (z55NQeg) ((Map) entry2.getValue()).get(str);
            if (z55nqeg != null) {
                Map singletonMap2 = Collections.singletonMap(str, z55nqeg);
                singletonMap2.getClass();
                yluyeVar = new DataModel_yluye(str3, singletonMap2);
            } else {
                yluyeVar = null;
            }
            if (yluyeVar != null) {
                arrayList3.add(yluyeVar);
            }
        }
        Map M2b6zB2 = P70L5.M2b6zB(arrayList3);
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(wrzndvw);
        Map singletonMap3 = Collections.singletonMap(str, Boolean.TRUE);
        singletonMap3.getClass();
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        return new Timeline_CIEeezFy(LjzdkTaiR, lQieKsISC, lQieKsISC, lQieKsISC, null, null, null, null, lQieKsISC, lQieKsISC, lQieKsISC, lQieKsISC, singletonMap3, null, null, null, null, null, null, M2b6zB, M2b6zB2, null, 218095856);
    }

    public static final Bundle YjE2wtb2(DataModel_yluye... yluyeVarArr) {
        Bundle bundle = new Bundle(yluyeVarArr.length);
        for (DataModel_yluye yluyeVar : yluyeVarArr) {
            String str = (String) yluyeVar.ADIKda;
            Object obj = yluyeVar.AAWjF6fH;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        MLInfer_w0AmcI.ezDzCv6(34, componentType.getCanonicalName(), " for key \"", str, "Illegal value array type ");
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    MLInfer_w0AmcI.ezDzCv6(34, obj.getClass().getCanonicalName(), " for key \"", str, "Illegal value type ");
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [DAKSJc, UI_wm1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static final ArrayList bZnQgG(qilMAlM7 qilmalm7, int i, Integer num) {
        ?? dAKSJc = new DAKSJc(qilmalm7);
        int VqSO4Lt2 = qilmalm7.VqSO4Lt(i);
        mZqYa7MrZ f6rOkeW2 = qilmalm7.f6rOkeW(i);
        while (i >= 0) {
            dAKSJc.xiLTFQbO(qilmalm7.f6rOkeW.LyrUgTu(i), num);
            if (VqSO4Lt2 >= 0) {
                mZqYa7MrZ mzqya7mrz = f6rOkeW2;
                f6rOkeW2 = qilmalm7.f6rOkeW(VqSO4Lt2);
                i = VqSO4Lt2;
                VqSO4Lt2 = qilmalm7.VqSO4Lt(VqSO4Lt2);
                num = mzqya7mrz;
            } else {
                i = VqSO4Lt2;
                num = f6rOkeW2;
            }
        }
        return (ArrayList) dAKSJc.ADIKda;
    }

    public static nioH8zx efpUr(nioH8zx nioh8zx, int i) {
        cLucnww clucnww;
        if (i < 0 && i != -2 && i != -1) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            clucnww = cLucnww.AAWjF6fH;
        } else {
            clucnww = cLucnww.ADIKda;
        }
        boolean Ads_z = nioh8zx instanceof AFxkXTn2;
        eNIMli enimli = eNIMli.ADIKda;
        return Ads_z ? ((AFxkXTn2) nioh8zx).whjgU(enimli, i, clucnww) : new FOYEDBk(nioh8zx, enimli, i, clucnww);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final List list, final Set set, final dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, float f, long j, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        xxxBs8 xxxbs82;
        int i4;
        boolean z2;
        float f2;
        int i5;
        long j2;
        final xxxBs8 xxxbs83;
        final boolean z3;
        final float f3;
        d1j8kzvbl v1apS;
        float f4;
        xxxBs8 xxxbs84;
        float f5;
        byte Ads_b;
        int i6;
        list.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1569964995);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(set) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = Ads_z;
                i3 |= a9wpCYS.pCMOplmOO(z2) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        f2 = f;
                        if (a9wpCYS.ul9uLJUM(f2)) {
                            i6 = 131072;
                            i3 |= i6;
                        }
                    } else {
                        f2 = f;
                    }
                    i6 = Parser.ARGC_LIMIT;
                    i3 |= i6;
                } else {
                    f2 = f;
                }
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((1572864 & i) == 0) {
                    j2 = j;
                    i3 |= a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288;
                    if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) == 599186)) {
                        a9wpCYS.VIhQS3();
                        xxxbs83 = xxxbs82;
                        z3 = z2;
                        f3 = f2;
                    } else {
                        a9wpCYS.nRQYckxJL();
                        if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                            xxxBs8 xxxbs85 = i7 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 32) != 0) {
                                f4 = z2 ? 40.0f : 64.0f;
                                i3 &= -458753;
                            } else {
                                f4 = f2;
                            }
                            if (i5 != 0) {
                                xxxbs84 = xxxbs85;
                                j2 = XcKdE5p6S.wZgCypW;
                            } else {
                                xxxbs84 = xxxbs85;
                            }
                            f5 = f4;
                        } else {
                            a9wpCYS.VIhQS3();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            xxxbs84 = xxxbs82;
                            f5 = f2;
                        }
                        boolean Ads_z4 = z2;
                        a9wpCYS.qLct9R1Ik();
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        ss1 ss1Var = FIgRr.f6rOkeW;
                        Skjdi skjdi = null;
                        if (NypfFTf == ss1Var) {
                            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
                        boolean ADIKda2 = a9wpCYS.ADIKda(set);
                        Object NypfFTf2 = a9wpCYS.NypfFTf();
                        if (ADIKda2 || NypfFTf2 == ss1Var) {
                            Ads_b = 0;
                            NypfFTf2 = new Graphics_Xh2PCzxk(bcoboemnl, set, skjdi, Ads_b);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        } else {
                            Ads_b = 0;
                        }
                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, set);
                        wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
                        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs84);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        float f6 = f5;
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
                        Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, 1657379570, list);
                        int Ads_i8 = 0;
                        while (qLct9R1Ik2.hasNext()) {
                            Object next = qLct9R1Ik2.next();
                            int UI_i9 = Ads_i8 + 1;
                            if (Ads_i8 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            ViP2EXHg viP2EXHg = (ViP2EXHg) next;
                            boolean contains = set.contains(Integer.valueOf(Ads_i8));
                            Integer num = (Integer) bcoboemnl.getValue();
                            boolean z5 = num != null && num.intValue() == Ads_i8;
                            Iterator it = qLct9R1Ik2;
                            boolean ADIKda3 = ((i3 & 896) == 256) | a9wpCYS.ADIKda(set) | a9wpCYS.l844Z(Ads_i8);
                            Object NypfFTf3 = a9wpCYS.NypfFTf();
                            if (ADIKda3 || NypfFTf3 == ss1Var) {
                                NypfFTf3 = new wZ5b4S(set, Ads_i8, dlg4i, bcoboemnl);
                                a9wpCYS.IlzY9q(NypfFTf3);
                            }
                            OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf3;
                            Object NypfFTf4 = a9wpCYS.NypfFTf();
                            if (NypfFTf4 == ss1Var) {
                                NypfFTf4 = new br8pDS(bcoboemnl, 1);
                                a9wpCYS.IlzY9q(NypfFTf4);
                            }
                            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf4;
                            int i10 = i3 << 3;
                            f6rOkeW(viP2EXHg, contains, z5, oeH2scV0n, oeH2scV0n2, Ads_z4, f6, j2, a9wpCYS, (i10 & 29360128) | (i10 & 458752) | 24576 | (i10 & 3670016));
                            i3 = i3;
                            bcoboemnl = bcoboemnl;
                            ss1Var = ss1Var;
                            Ads_i8 = UI_i9;
                            qLct9R1Ik2 = it;
                        }
                        a9wpCYS.VqSO4Lt(false);
                        a9wpCYS.VqSO4Lt(true);
                        z3 = Ads_z4;
                        f3 = f6;
                        xxxbs83 = xxxbs84;
                    }
                    final long j3 = j2;
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: j2xsuv
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                ModelVideoImportPipeline.ezDzCv6(list, set, dlg4i, xxxbs83, z3, f3, j3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                j2 = j;
                if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) == 599186)) {
                }
                final long j32 = j2;
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            z2 = Ads_z;
            if ((196608 & i) == 0) {
            }
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            j2 = j;
            if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) == 599186)) {
            }
            final long j322 = j2;
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z2 = Ads_z;
        if ((196608 & i) == 0) {
        }
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        j2 = j;
        if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) == 599186)) {
        }
        final long j3222 = j2;
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ae, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r15.NypfFTf(), java.lang.Integer.valueOf(r1)) == false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(ViP2EXHg viP2EXHg, final boolean Ads_z, final boolean z2, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final boolean z3, final float f, final long j, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        DhbmbeV dhbmbeV;
        Boolean bool;
        bcOBOeMNL bcoboemnl;
        int i3;
        DhbmbeV dhbmbeV2;
        ss1 ss1Var;
        boolean Ads_z4;
        xxxBs8 xxxbs8;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS3;
        boolean z5;
        PoseTrack_A9wpCYS a9wpCYS4;
        boolean z6;
        PoseTrack_A9wpCYS a9wpCYS5;
        bcOBOeMNL bcoboemnl2;
        Object obj;
        final ViP2EXHg viP2EXHg2 = viP2EXHg;
        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS;
        a9wpCYS6.tGbU5au(1847902899);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS6.ADIKda(viP2EXHg2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS6.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS6.pCMOplmOO(z2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS6.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS6.ADIKda(oeH2scV0n2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS6.pCMOplmOO(z3) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS6.ul9uLJUM(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= a9wpCYS6.UgSSdblux(j) ? 8388608 : 4194304;
        }
        if (a9wpCYS6.EdgpIq(i2 & 1, (4793491 & i2) != 4793490)) {
            U9XepNgT u9XepNgT = (U9XepNgT) a9wpCYS6.QVd7WzeM(RyRPy.K9OlLG);
            Object NypfFTf = a9wpCYS6.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (NypfFTf == ss1Var2) {
                DhbmbeV dhbmbeV3 = new DhbmbeV();
                a9wpCYS6.IlzY9q(dhbmbeV3);
                obj2 = dhbmbeV3;
            }
            DhbmbeV dhbmbeV4 = (DhbmbeV) obj2;
            Object NypfFTf2 = a9wpCYS6.NypfFTf();
            Object obj3 = NypfFTf2;
            if (NypfFTf2 == ss1Var2) {
                DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, ""));
                a9wpCYS6.IlzY9q(Nz1TwXGk);
                obj3 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj3;
            Object NypfFTf3 = a9wpCYS6.NypfFTf();
            Object obj4 = NypfFTf3;
            if (NypfFTf3 == ss1Var2) {
                DataModel_V5wTnZ Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS6.IlzY9q(Nz1TwXGk2);
                obj4 = Nz1TwXGk2;
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj4;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(viP2EXHg2, a9wpCYS6);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS6);
            Boolean valueOf = Boolean.valueOf(z2);
            boolean HFMOOd6dn2 = ((i2 & 896) == 256) | a9wpCYS6.HFMOOd6dn(nxY6Wnl) | a9wpCYS6.HFMOOd6dn(u9XepNgT);
            Object NypfFTf4 = a9wpCYS6.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf4 == ss1Var2) {
                int i5 = i2;
                dhbmbeV = dhbmbeV4;
                bool = valueOf;
                bcoboemnl = nxY6Wnl2;
                i3 = i5;
                NHk3DNyZ3 nHk3DNyZ3 = new NHk3DNyZ3(z2, dhbmbeV, u9XepNgT, nxY6Wnl, bcoboemnl3, bcoboemnl4, (Skjdi) null);
                a9wpCYS6.IlzY9q(nHk3DNyZ3);
                NypfFTf4 = nHk3DNyZ3;
            } else {
                bcoboemnl = nxY6Wnl2;
                bool = valueOf;
                i3 = i2;
                dhbmbeV = dhbmbeV4;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS6, (HZG6iE9) NypfFTf4, bool);
            long j2 = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR;
            float f2 = z3 ? 30.0f : 36.0f;
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.kYyJL6z;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS6, 48);
            int hashCode = Long.hashCode(a9wpCYS6.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS6.yzolvGg();
            long j3 = j2;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS6.WfEYtijf();
            if (a9wpCYS6.w1oFEcp8) {
                a9wpCYS6.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS6.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS6.w1oFEcp8) {
                dhbmbeV2 = dhbmbeV;
            } else {
                dhbmbeV2 = dhbmbeV;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS6, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, hnbcH);
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, f), f2);
            tjvwl whjgU2 = kw71SC.whjgU(5.0f);
            xxxBs8 applyActiveSubChipOutline = ThemeColorManager.applyActiveSubChipOutline(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO2, j, whjgU2), Ads_z, whjgU2);
            if (z2) {
                ss1Var = ss1Var2;
                Ads_z4 = false;
                a9wpCYS6.rinpGNjq6(811250181);
                a9wpCYS6.VqSO4Lt(false);
                xxxbs8 = ag92vGOx1;
            } else {
                a9wpCYS6.rinpGNjq6(811247512);
                boolean HFMOOd6dn3 = a9wpCYS6.HFMOOd6dn(bcoboemnl);
                Object NypfFTf5 = a9wpCYS6.NypfFTf();
                if (HFMOOd6dn3) {
                    ss1Var = ss1Var2;
                } else {
                    ss1Var = ss1Var2;
                    if (NypfFTf5 != ss1Var) {
                        Ads_z4 = false;
                        obj = NypfFTf5;
                        xxxbs8 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, RHta768t.f6rOkeW, (PointerInputEventHandler) obj);
                        a9wpCYS6.VqSO4Lt(Ads_z4);
                    }
                }
                Ads_z4 = false;
                PoseTrack_qV9PEI7 qv9pei7 = new PoseTrack_qV9PEI7(bcoboemnl, false ? 1 : 0);
                a9wpCYS6.IlzY9q(qv9pei7);
                obj = qv9pei7;
                xxxbs8 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, RHta768t.f6rOkeW, (PointerInputEventHandler) obj);
                a9wpCYS6.VqSO4Lt(Ads_z4);
            }
            xxxBs8 l844Z2 = applyActiveSubChipOutline.l844Z(xxxbs8);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, Ads_z4);
            int hashCode2 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS6.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, l844Z2);
            a9wpCYS6.WfEYtijf();
            if (a9wpCYS6.w1oFEcp8) {
                a9wpCYS6.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS6.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS6, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, hnbcH2);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, ncUaWNd, a9wpCYS6, 54);
            int hashCode3 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS6.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, ag92vGOx1);
            a9wpCYS6.WfEYtijf();
            if (a9wpCYS6.w1oFEcp8) {
                a9wpCYS6.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS6.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS6, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, hnbcH3);
            if (z2) {
                a9wpCYS6.rinpGNjq6(-532109129);
                TYxuuP tYxuuP = (TYxuuP) bcoboemnl3.getValue();
                xxxBs8 f6rOkeW4 = androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 2.0f, TimelineKeyframeEngine.ezDzCv6, 2), dhbmbeV2);
                int i6 = i3 & 57344;
                boolean HFMOOd6dn4 = (i6 == 16384) | a9wpCYS6.HFMOOd6dn(nxY6Wnl) | a9wpCYS6.HFMOOd6dn(u9XepNgT);
                Object NypfFTf6 = a9wpCYS6.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf6 == ss1Var) {
                    NypfFTf6 = new vL9ktl9Ct(bcoboemnl4, u9XepNgT, oeH2scV0n2, bcoboemnl3, nxY6Wnl);
                    bcoboemnl4 = bcoboemnl4;
                    a9wpCYS6.IlzY9q(NypfFTf6);
                }
                xxxBs8 whjgU3 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(f6rOkeW4, (dLG4I) NypfFTf6);
                long j4 = XcKdE5p6S.LjzdkTaiR;
                k9aSAXlAz k9asaxlaz = new k9aSAXlAz(j4, z3 ? EffectDef_swMCD5Wa.kYyJL6z(10) : EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.K9OlLG, null, null, null, 0L, 3, z3 ? EffectDef_swMCD5Wa.kYyJL6z(12) : EffectDef_swMCD5Wa.kYyJL6z(16), null, 16613368);
                i4 = 9;
                T6lqm57d t6lqm57d = new T6lqm57d(j4);
                Mh1YfN8t mh1YfN8t = new Mh1YfN8t(3, 7, Token.IMPORT);
                boolean HFMOOd6dn5 = a9wpCYS6.HFMOOd6dn(nxY6Wnl) | a9wpCYS6.HFMOOd6dn(u9XepNgT) | (i6 == 16384);
                Object NypfFTf7 = a9wpCYS6.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf7 == ss1Var) {
                    NypfFTf7 = new vL9ktl9Ct(u9XepNgT, oeH2scV0n2, bcoboemnl3, nxY6Wnl, bcoboemnl4);
                    bcoboemnl2 = bcoboemnl3;
                    a9wpCYS6.IlzY9q(NypfFTf7);
                } else {
                    bcoboemnl2 = bcoboemnl3;
                }
                XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf7, null, 62);
                Object NypfFTf8 = a9wpCYS6.NypfFTf();
                Object obj5 = NypfFTf8;
                if (NypfFTf8 == ss1Var) {
                    QIjc9iU qIjc9iU = new QIjc9iU(bcoboemnl2, 2);
                    a9wpCYS6.IlzY9q(qIjc9iU);
                    obj5 = qIjc9iU;
                }
                ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) obj5, whjgU3, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS6, 102236208, 24576, 48664);
                PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                a9wpCYS7.VqSO4Lt(false);
                viP2EXHg2 = viP2EXHg;
                a9wpCYS3 = a9wpCYS7;
            } else {
                i4 = 9;
                a9wpCYS6.rinpGNjq6(-530594345);
                viP2EXHg2 = viP2EXHg;
                String valueOf2 = String.valueOf(viP2EXHg2.whjgU);
                PoseTrack_SOH0xex.whjgU(valueOf2, null, j3, (!z3 || valueOf2.length() <= 5) ? z3 ? EffectDef_swMCD5Wa.kYyJL6z(10) : EffectDef_swMCD5Wa.kYyJL6z(13) : EffectDef_swMCD5Wa.kYyJL6z(9), null, ZSYDwg6.K9OlLG, null, 0L, null, z3 ? EffectDef_swMCD5Wa.kYyJL6z(12) : EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 1, 0, null, null, a9wpCYS6, 1572864, 27648, 235434);
                PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS6;
                a9wpCYS8.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS8;
            }
            if (z3) {
                a9wpCYS3.rinpGNjq6(-529829854);
                PoseTrack_SOH0xex.whjgU(viP2EXHg2.f6rOkeW, null, Ads_z ? FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.75f) : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(7), null, ZSYDwg6.K9OlLG, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(8), 0, false, 0, 0, null, null, a9wpCYS, 1597440, 48, 260010);
                a9wpCYS4 = a9wpCYS;
                z5 = false;
            } else {
                z5 = false;
                a9wpCYS3.rinpGNjq6(-539681375);
                a9wpCYS4 = a9wpCYS3;
            }
            a9wpCYS4.VqSO4Lt(z5);
            a9wpCYS4.VqSO4Lt(true);
            a9wpCYS4.VqSO4Lt(true);
            if (z3) {
                z6 = false;
                a9wpCYS4.rinpGNjq6(-627948763);
                a9wpCYS5 = a9wpCYS4;
            } else {
                a9wpCYS4.rinpGNjq6(-617489425);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx1, 3.0f));
                PoseTrack_SOH0xex.whjgU(viP2EXHg2.f6rOkeW, null, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(i4), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                a9wpCYS5 = a9wpCYS;
                z6 = false;
            }
            a9wpCYS5.VqSO4Lt(z6);
            a9wpCYS5.VqSO4Lt(true);
            a9wpCYS2 = a9wpCYS5;
        } else {
            a9wpCYS6.VIhQS3();
            a9wpCYS2 = a9wpCYS6;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: Q9wCn9b
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    ModelVideoImportPipeline.f6rOkeW(ViP2EXHg.this, Ads_z, z2, oeH2scV0n, oeH2scV0n2, z3, f, j, (PoseTrack_A9wpCYS) obj6, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static void fOimT(MediaCodec_khwFzL khwfzl, WorkMgr_UtE8I3HR0 utE8I3HR0, fc1 fc1Var) {
        Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) utE8I3HR0.AAWjF6fH;
        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) khwfzl.AAWjF6fH;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) m1A8Hm72.QVd7WzeM;
        long[] jArr3 = (long[]) m1A8Hm7.ETXmI;
        long[] jArr4 = (long[]) m1A8Hm7.QVd7WzeM;
        EffectDef_q6Jrxn.lfEweIeJ(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) m1A8Hm72.ETXmI;
        EffectDef_q6Jrxn.j8bBm6Bc(jArr5, jArr3, jArr4);
        EffectDef_q6Jrxn.BeCsUfuE(jArr5, jArr5, fc1Var.f6rOkeW);
        long[] jArr6 = fc1Var.whjgU;
        long[] jArr7 = (long[]) m1A8Hm72.AAWjF6fH;
        EffectDef_q6Jrxn.BeCsUfuE(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) khwfzl.QVd7WzeM;
        EffectDef_q6Jrxn.BeCsUfuE(jArr8, (long[]) utE8I3HR0.QVd7WzeM, fc1Var.ezDzCv6);
        fc1Var.f6rOkeW(jArr2, (long[]) m1A8Hm7.AAWjF6fH);
        EffectDef_q6Jrxn.lfEweIeJ(jArr, jArr2, jArr2);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr2, jArr7, jArr5);
        EffectDef_q6Jrxn.lfEweIeJ(jArr5, jArr7, jArr5);
        EffectDef_q6Jrxn.j8bBm6Bc(jArr7, jArr, jArr8);
        EffectDef_q6Jrxn.lfEweIeJ(jArr8, jArr, jArr8);
    }

    public static long hnbcH(int i, byte[] bArr) {
        return ((bArr[i + 2] & 255) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static Y09XYd5v j8bBm6Bc(Context context, xIoW1C xiow1c, GrZwg grZwg, int i, oV6mVb ov6mvb) {
        int round;
        Object qTFpCLH;
        context.getClass();
        xiow1c.getClass();
        grZwg.getClass();
        ov6mvb.getClass();
        float f6rOkeW2 = xiow1c.f6rOkeW();
        int i2 = grZwg.AAWjF6fH;
        if (f6rOkeW2 >= 1.0f) {
            i2 = Math.round(i2 * f6rOkeW2);
            round = i2;
        } else {
            round = Math.round(i2 / f6rOkeW2);
        }
        if (i2 % 2 != 0) {
            i2++;
        }
        if (round % 2 != 0) {
            round++;
        }
        try {
            Object systemService = context.getSystemService("activity");
            systemService.getClass();
            qTFpCLH = Boolean.valueOf(((ActivityManager) systemService).isLowRamDevice());
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        JFQRMx jFQRMx = new JFQRMx(((Boolean) qTFpCLH).booleanValue(), ov6mvb);
        return new Y09XYd5v(i2, round, MediaCodec_PuumZWNyP.f6rOkeW(i2, round, i, 2000000, jFQRMx), jFQRMx);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object jFnKp(nioH8zx nioh8zx, ZoQjxgQI zoQjxgQI) {
        Xd0de1 xd0de1;
        int i;
        DataModel_EyVXRY eyVXRY;
        K1RHrz e;
        AVGymAT aVGymAT;
        Object obj;
        ba1 ba1Var = EffectDef_kpF3wsvz.K9OlLG;
        if (zoQjxgQI instanceof Xd0de1) {
            xd0de1 = (Xd0de1) zoQjxgQI;
            int i2 = xd0de1.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xd0de1.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj2 = xd0de1.QVd7WzeM;
                i = xd0de1.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    eyVXRY2.ADIKda = ba1Var;
                    AVGymAT aVGymAT2 = new AVGymAT(0, eyVXRY2);
                    try {
                        xd0de1.ADIKda = eyVXRY2;
                        xd0de1.AAWjF6fH = aVGymAT2;
                        xd0de1.ETXmI = 1;
                        Object f6rOkeW2 = nioh8zx.f6rOkeW(aVGymAT2, xd0de1);
                        Object obj3 = cHVQD.ADIKda;
                        if (f6rOkeW2 == obj3) {
                            return obj3;
                        }
                        eyVXRY = eyVXRY2;
                    } catch (K1RHrz e2) {
                        eyVXRY = eyVXRY2;
                        e = e2;
                        aVGymAT = aVGymAT2;
                        if (e.ADIKda != aVGymAT) {
                            throw e;
                        }
                        obj = eyVXRY.ADIKda;
                        if (obj == ba1Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aVGymAT = xd0de1.AAWjF6fH;
                    eyVXRY = xd0de1.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                    } catch (K1RHrz e3) {
                        e = e3;
                        if (e.ADIKda != aVGymAT) {
                        }
                        obj = eyVXRY.ADIKda;
                        if (obj == ba1Var) {
                        }
                    }
                }
                obj = eyVXRY.ADIKda;
                if (obj == ba1Var) {
                    return obj;
                }
                MLInfer_w0AmcI.rGxYDgGQl("Expected at least one element");
                return null;
            }
        }
        xd0de1 = new Xd0de1(zoQjxgQI);
        Object obj22 = xd0de1.QVd7WzeM;
        i = xd0de1.ETXmI;
        if (i != 0) {
        }
        obj = eyVXRY.ADIKda;
        if (obj == ba1Var) {
        }
    }

    public static final int kYyJL6z(v9ecn1GaI v9ecn1gai, qwnl8a qwnl8aVar) {
        v9ecn1GaI NrZbcH = v9ecn1gai.NrZbcH();
        if (NrZbcH == null) {
            C7CkTP.whjgU("Child Ads_of " + v9ecn1gai + " cannot be null when calculating alignment line");
        }
        if (v9ecn1gai.s58UT5AXy().whjgU().containsKey(qwnl8aVar)) {
            Integer num = (Integer) v9ecn1gai.s58UT5AXy().whjgU().get(qwnl8aVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int vm8bbaTX = NrZbcH.vm8bbaTX(qwnl8aVar);
            if (vm8bbaTX != Integer.MIN_VALUE) {
                NrZbcH.qLct9R1Ik = true;
                v9ecn1gai.rj2oTU = true;
                v9ecn1gai.WAs82OgJ();
                NrZbcH.qLct9R1Ik = false;
                v9ecn1gai.rj2oTU = false;
                return vm8bbaTX + ((int) (qwnl8aVar instanceof tJZwnV ? NrZbcH.UwABhz() & 4294967295L : NrZbcH.UwABhz() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static BR5hKZl9 krCyMP(BR5hKZl9 bR5hKZl9, Map map) {
        vIMA6 vima6;
        String str;
        bR5hKZl9.getClass();
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef == null || (vima6 = upkbnef.f6rOkeW.v1apS) == null || (str = (String) map.get(vima6.pCMOplmOO)) == null) {
            return bR5hKZl9;
        }
        String str2 = str.length() <= 256 ? str : null;
        return str2 == null ? bR5hKZl9 : uPkbNEF.f6rOkeW(upkbnef, PoseTrack_gUo9vfan.f6rOkeW(upkbnef.f6rOkeW, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, vIMA6.f6rOkeW(vima6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, str2, 0L, null, 3583), null, null, null, null, null, 132120575), null, 2);
    }

    public static final boolean l844Z(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static final void lfEweIeJ(DataModel_TXEfk3 tXEfk3, MediaCodec mediaCodec, DataModel_xFIPftT xfipftt, DataModel_xFIPftT xfipftt2) {
        Object qTFpCLH;
        try {
            qTFpCLH = mediaCodec.getOutputFormat();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        MediaFormat mediaFormat = (MediaFormat) qTFpCLH;
        if (mediaFormat == null) {
            return;
        }
        Integer VIhQS3 = VIhQS3(mediaFormat, "sample-rate");
        if (VIhQS3 != null) {
            xfipftt.ADIKda = VIhQS3.intValue();
        }
        Integer VIhQS32 = VIhQS3(mediaFormat, "channel-count");
        if (VIhQS32 != null) {
            xfipftt2.ADIKda = VIhQS32.intValue();
        }
        tXEfk3.ADIKda = true;
    }

    public static byduVZTB nATouEU(PoseTrack_gUo9vfan guo9vfan, String str) {
        Object obj;
        guo9vfan.getClass();
        str.getClass();
        List list = Model3D_mH4x0fxI.f6rOkeW;
        Iterator it = Model3D_mH4x0fxI.l844Z(guo9vfan).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((byduVZTB) obj).f6rOkeW, str)) {
                break;
            }
        }
        return (byduVZTB) obj;
    }

    public static float nRQYckxJL(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final boolean nccOKIk2y(KkJzWQO kkJzWQO, int i, DoXrBk doXrBk, boolean Ads_z) {
        boolean z2;
        synchronized (AAWjF6fH) {
            try {
                int i2 = kkJzWQO.ul9uLJUM;
                if (i2 == i) {
                    kkJzWQO.ezDzCv6 = doXrBk;
                    z2 = true;
                    if (Ads_z) {
                        kkJzWQO.l844Z++;
                    }
                    kkJzWQO.ul9uLJUM = i2 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public static float[] nxY6Wnl(float[] fArr) {
        ?? arrayList;
        fArr.getClass();
        if (fArr.length < 4) {
            return null;
        }
        if (4 >= fArr.length) {
            arrayList = vgE25n5N.Wfzx5PyIL(fArr);
        } else {
            arrayList = new ArrayList(4);
            int i = 0;
            for (float f : fArr) {
                arrayList.add(Float.valueOf(f));
                i++;
                if (i == 4) {
                    break;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (Math.abs(((Number) it.next()).floatValue()) > Float.MAX_VALUE) {
                    return null;
                }
            }
        }
        float f2 = fArr[2];
        float f3 = fArr[0];
        float f4 = f2 - f3;
        float f5 = fArr[3];
        float f6 = fArr[1];
        float UI_f7 = f5 - f6;
        if (f4 <= TimelineKeyframeEngine.ezDzCv6 || UI_f7 <= TimelineKeyframeEngine.ezDzCv6 || f3 < -1.0E-4f || f6 < -1.0E-4f || f2 > 1.0001f || f5 > 1.0001f) {
            return null;
        }
        return new float[]{f4, UI_f7, f3, 1.0f - f5};
    }

    public static final List oi1me3gJ(AQxJ86p36 aQxJ86p36, String str, OeH2scV0n oeH2scV0n, clnTCv2M clntcv2m) {
        Ary37 ary37 = (Ary37) aQxJ86p36.whjgU.get(str);
        if (ary37 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        str.getClass();
        ArrayList arrayList = new ArrayList(3);
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            arrayList.add(EffectDef_ts0.WfEYtijf(str, "xyz".charAt(i2)));
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            String sMTcF = clntcv2m.sMTcF(String.valueOf("xyz".charAt(i)));
            arrayList2.add(new UrnQF9PpA((String) obj, sMTcF, v9PYFr2V.ETXmI(PoseTrack_vkKG5k.UgSSdblux(ary37), " · ", sMTcF), new yLL1s(-720, 720, 1), oeH2scV0n));
            i = i4;
        }
        return arrayList2;
    }

    public static final long pCMOplmOO(ArrayList arrayList, long j, GH189hEdB gH189hEdB, int i) {
        DataModel_yluye yluyeVar = (DataModel_yluye) arrayList.get(i);
        return CaRhJh1(((DzgBfVgY) yluyeVar.ADIKda).ETXmI(j), ((DzgBfVgY) yluyeVar.AAWjF6fH).ETXmI(j), Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)), gH189hEdB.JYycKj(6.0f));
    }

    public static byte[] qKXwb9(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[256];
        for (int i2 = 0; i2 < 256; i2++) {
            bArr2[i2] = (byte) (1 & ((bArr[i2 >> 3] & 255) >> (i2 & 7)));
        }
        for (int i3 = 0; i3 < 256; i3++) {
            if (bArr2[i3] != 0) {
                for (int i4 = 1; i4 <= 6 && (i = i3 + i4) < 256; i4++) {
                    byte Ads_b = bArr2[i];
                    if (Ads_b != 0) {
                        byte b2 = bArr2[i3];
                        int i5 = Ads_b << i4;
                        int i6 = b2 + i5;
                        if (i6 <= 15) {
                            bArr2[i3] = (byte) i6;
                            bArr2[i] = 0;
                        } else {
                            int i7 = b2 - i5;
                            if (i7 >= -15) {
                                bArr2[i3] = (byte) i7;
                                while (true) {
                                    if (i >= 256) {
                                        break;
                                    }
                                    if (bArr2[i] == 0) {
                                        bArr2[i] = 1;
                                        break;
                                    }
                                    bArr2[i] = 0;
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static final void qLct9R1Ik(final boolean Ads_z, final boolean z2, final boolean z3, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        a9wpCYS.tGbU5au(-659193979);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS.pCMOplmOO(z2) ? 32 : 16) | (a9wpCYS.pCMOplmOO(z3) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            String pOZQrrMu5 = ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).pOZQrrMu5();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.wZgCypW(ag92vGOx1, 40.0f), z3, null, null, oeH2scV0n, 14);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(pOZQrrMu5);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new kBLQA7O(pOZQrrMu5, 21);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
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
            Timeline_an1.QVd7WzeM(16.0f, Ads_z, 0L, z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), a9wpCYS, ((i2 << 3) & Token.DOT) | 196614, 20);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(Ads_z, z2, z3, oeH2scV0n, i) { // from class: uYFLZv1
                public final /* synthetic */ boolean AAWjF6fH;
                public final /* synthetic */ boolean ADIKda;
                public final /* synthetic */ OeH2scV0n ETXmI;
                public final /* synthetic */ boolean QVd7WzeM;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    ModelVideoImportPipeline.qLct9R1Ik(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean rDKpR1(String str, WYpAo wYpAo) {
        boolean Ads_z;
        MediaFormat mediaFormat;
        str.getClass();
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(str);
        int trackCount = mediaExtractor.getTrackCount();
        int i = 0;
        while (true) {
            Ads_z = true;
            if (i >= trackCount) {
                mediaFormat = null;
                i = -1;
                break;
            }
            mediaFormat = mediaExtractor.getTrackFormat(i);
            mediaFormat.getClass();
            String string = mediaFormat.getString("mime");
            if (string != null && string.startsWith("audio/")) {
                break;
            }
            i++;
        }
        if (i < 0 || mediaFormat == null) {
            mediaExtractor.release();
            return false;
        }
        mediaExtractor.selectTrack(i);
        String string2 = mediaFormat.getString("mime");
        string2.getClass();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        Integer VIhQS3 = VIhQS3(mediaFormat, "sample-rate");
        xfipftt.ADIKda = VIhQS3 != null ? VIhQS3.intValue() : 44100;
        DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
        Integer VIhQS32 = VIhQS3(mediaFormat, "channel-count");
        int intValue = VIhQS32 != null ? VIhQS32.intValue() : 1;
        if (intValue < 1) {
            intValue = 1;
        }
        xfipftt2.ADIKda = intValue;
        long j = 0;
        if (string2.equals("audio/raw")) {
            ByteBuffer allocate = ByteBuffer.allocate(Parser.ARGC_LIMIT);
            while (true) {
                long sampleTime = mediaExtractor.getSampleTime();
                int readSampleData = mediaExtractor.readSampleData(allocate, 0);
                if (readSampleData < 0 || sampleTime < 0) {
                    break;
                }
                allocate.position(0);
                allocate.limit(readSampleData);
                int i2 = xfipftt.ADIKda;
                int i3 = xfipftt2.ADIKda;
                ShortBuffer asShortBuffer = allocate.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                asShortBuffer.getClass();
                wYpAo.f6rOkeW(i2, i3, sampleTime, asShortBuffer);
                allocate.clear();
                mediaExtractor.advance();
            }
            mediaExtractor.release();
            return true;
        }
        MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
        createDecoderByType.getClass();
        createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        createDecoderByType.start();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        boolean z2 = false;
        int i4 = 0;
        boolean z3 = false;
        while (!z2 && i4 < 2000) {
            boolean Ads_z4 = false;
            boolean z5 = z3;
            int i5 = 0;
            while (!z5) {
                int i6 = i5 + 1;
                if (i5 >= 8) {
                    break;
                }
                try {
                    int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(j);
                    if (dequeueInputBuffer < 0) {
                        break;
                    }
                    if (dequeueInputBuffer >= 0) {
                        ByteBuffer inputBuffer = createDecoderByType.getInputBuffer(dequeueInputBuffer);
                        int readSampleData2 = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, 0) : -1;
                        if (readSampleData2 < 0) {
                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                            Ads_z4 = Ads_z;
                            z5 = Ads_z4;
                        } else {
                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData2, mediaExtractor.getSampleTime(), 0);
                            mediaExtractor.advance();
                            Ads_z4 = Ads_z;
                        }
                    }
                    i5 = i6;
                } catch (Throwable th) {
                    try {
                        createDecoderByType.stop();
                    } catch (Throwable unused) {
                    }
                    try {
                        createDecoderByType.release();
                    } catch (Throwable unused2) {
                    }
                    mediaExtractor.release();
                    throw th;
                }
            }
            int dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo, 5000L);
            if (dequeueOutputBuffer == -2) {
                lfEweIeJ(tXEfk3, createDecoderByType, xfipftt, xfipftt2);
            } else {
                if (dequeueOutputBuffer >= 0) {
                    if (!tXEfk3.ADIKda) {
                        lfEweIeJ(tXEfk3, createDecoderByType, xfipftt, xfipftt2);
                    }
                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                    if (outputBuffer != null && bufferInfo.size > 0) {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        int i7 = xfipftt.ADIKda;
                        int Ads_i8 = xfipftt2.ADIKda;
                        long j2 = bufferInfo.presentationTimeUs;
                        ShortBuffer asShortBuffer2 = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                        asShortBuffer2.getClass();
                        wYpAo.f6rOkeW(i7, Ads_i8, j2, asShortBuffer2);
                    }
                    createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        z2 = true;
                    }
                }
                i4 = !Ads_z4 ? 0 : i4 + 1;
                z3 = z5;
                Ads_z = true;
                j = 0;
            }
            Ads_z4 = true;
            if (!Ads_z4) {
            }
            z3 = z5;
            Ads_z = true;
            j = 0;
        }
        try {
            createDecoderByType.stop();
        } catch (Throwable unused3) {
        }
        try {
            createDecoderByType.release();
        } catch (Throwable unused4) {
        }
        mediaExtractor.release();
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r20v4, types: [DzgBfVgY] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r4v13, types: [bcOBOeMNL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [GDlMcAC] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r51v0, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [int] */
    /* JADX WARN: Type inference failed for: r6v17, types: [int] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [OeH2scV0n] */
    public static final void rGxYDgGQl(final wrznDVW wrzndvw, final long j, final BiWD0 biWD0, final N1fObMQ n1fObMQ, final Timeline_DK9QFO dk9qfo, final R33OqMyX r33OqMyX, final HZG6iE9 hZG6iE9, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, final int i, final long j2, final dLG4I dlg4i, final long j3, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        d1j8kzvbl d1j8kzvblVar;
        HZG6iE9 hZG6iE94;
        PoseTrack_gUo9vfan guo9vfan;
        Skjdi skjdi;
        Object ryQn1YFc;
        wrznDVW wrzndvw2;
        boolean Ads_z;
        boolean z2;
        R33OqMyX r33OqMyX2;
        AQxJ86p36 aQxJ86p36;
        Skjdi skjdi2;
        Object obj;
        Object obj2;
        boolean z3;
        jKCVpB2J jkcvpb2j;
        final AQxJ86p36 aQxJ86p362;
        ?? r4;
        ?? r7;
        OeH2scV0n oeH2scV0n2;
        PoseTrack_gUo9vfan guo9vfan2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str = wrzndvw.f6rOkeW;
        n1fObMQ.getClass();
        r33OqMyX.getClass();
        hZG6iE9.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1515654891);
        int i3 = i2 | (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(biWD0) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(n1fObMQ) ? 2048 : 1024) | (a9wpCYS.ADIKda(dk9qfo) ? 16384 : 8192) | (a9wpCYS.ADIKda(hZG6iE9) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432) | (a9wpCYS.l844Z(i) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (((((24576 | (a9wpCYS.UgSSdblux(j2) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(dlg4i) ? ' ' : (char) 16)) | (a9wpCYS.UgSSdblux(j3) ? 256 : Token.CATCH)) | (a9wpCYS.ADIKda(hZG6iE92) ? (char) 2048 : (char) 1024)) & 9363) == 9362) ? false : true)) {
            jKCVpB2J jkcvpb2j2 = PoseTrack_OiS52pa.f6rOkeW;
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(jkcvpb2j2);
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            if (upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i4 = 0;
                    hZG6iE94 = new HZG6iE9(wrzndvw, j, biWD0, n1fObMQ, dk9qfo, r33OqMyX, hZG6iE9, oeH2scV0n, xxxbs8, i, j2, dlg4i, j3, hZG6iE92, hZG6iE93, i2, i4) { // from class: yWOec5
                        public final /* synthetic */ wrznDVW AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ BiWD0 ETXmI;
                        public final /* synthetic */ HZG6iE9 K9OlLG;
                        public final /* synthetic */ HZG6iE9 LjzdkTaiR;
                        public final /* synthetic */ Timeline_DK9QFO LyrUgTu;
                        public final /* synthetic */ dLG4I O6GpiiET;
                        public final /* synthetic */ long QVd7WzeM;
                        public final /* synthetic */ OeH2scV0n VqSO4Lt;
                        public final /* synthetic */ HZG6iE9 kYyJL6z;
                        public final /* synthetic */ xxxBs8 qLct9R1Ik;
                        public final /* synthetic */ long rGxYDgGQl;
                        public final /* synthetic */ int rj2oTU;
                        public final /* synthetic */ long v1apS;
                        public final /* synthetic */ R33OqMyX wZgCypW;
                        public final /* synthetic */ N1fObMQ yzolvGg;

                        {
                            this.ADIKda = i4;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj6, Object obj7) {
                            int i5 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12779521);
                                    ModelVideoImportPipeline.rGxYDgGQl(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, (PoseTrack_A9wpCYS) obj6, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(12779521);
                                    ModelVideoImportPipeline.rGxYDgGQl(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, (PoseTrack_A9wpCYS) obj6, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    d1j8kzvblVar = v1apS;
                    d1j8kzvblVar.ul9uLJUM = hZG6iE94;
                }
                return;
            }
            DataModel_yluye yluyeVar = new DataModel_yluye(Boolean.TRUE, null);
            String str2 = guo9vfan.f6rOkeW;
            String str3 = guo9vfan.whjgU;
            String str4 = guo9vfan.O6GpiiET;
            boolean ADIKda2 = a9wpCYS.ADIKda(guo9vfan);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj6 = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj6) {
                NypfFTf = new S0zrp61M(guo9vfan, null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            HZG6iE9 hZG6iE95 = (HZG6iE9) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj6) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(yluyeVar);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            boolean ADIKda3 = a9wpCYS.ADIKda(hZG6iE95);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf3 == obj6) {
                skjdi = null;
                NypfFTf3 = new QrfmNVO(hZG6iE95, bcoboemnl, skjdi, 3);
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                skjdi = null;
            }
            EffectDef_wMIEmhTEE.nxY6Wnl(str2, str3, str4, (HZG6iE9) NypfFTf3, a9wpCYS);
            DataModel_yluye yluyeVar2 = (DataModel_yluye) bcoboemnl.getValue();
            final boolean booleanValue = ((Boolean) yluyeVar2.ADIKda).booleanValue();
            AQxJ86p36 aQxJ86p363 = (AQxJ86p36) yluyeVar2.AAWjF6fH;
            boolean ADIKda4 = a9wpCYS.ADIKda(aQxJ86p363) | a9wpCYS.ADIKda(wrzndvw);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf4 == obj6) {
                wrzndvw2 = wrzndvw;
                Skjdi skjdi3 = skjdi;
                Ads_z = true;
                z2 = false;
                r33OqMyX2 = r33OqMyX;
                ryQn1YFc = new Graphics_RyQn1YFc(aQxJ86p363, r33OqMyX2, wrzndvw2, skjdi3, 25);
                aQxJ86p36 = aQxJ86p363;
                skjdi2 = skjdi3;
                a9wpCYS.IlzY9q(ryQn1YFc);
            } else {
                aQxJ86p36 = aQxJ86p363;
                ryQn1YFc = NypfFTf4;
                Ads_z = true;
                z2 = false;
                r33OqMyX2 = r33OqMyX;
                wrzndvw2 = wrzndvw;
                skjdi2 = skjdi;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) ryQn1YFc, aQxJ86p36);
            boolean ADIKda5 = a9wpCYS.ADIKda(wrzndvw2);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            int i5 = 21;
            if (ADIKda5 || NypfFTf5 == obj6) {
                NypfFTf5 = new Graphics_Xh2PCzxk(r33OqMyX2, wrzndvw2, skjdi2, i5);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf5, str);
            final ?? r21 = EffectDef_kpF3wsvz.efpUr((String) r33OqMyX2.f6rOkeW.getValue(), str) ? (String) r33OqMyX2.whjgU.getValue() : skjdi2;
            boolean Ads_z4 = (aQxJ86p36 == null || aQxJ86p36.f6rOkeW.isEmpty()) ? z2 : Ads_z;
            int i6 = 9;
            if (Ads_z4) {
                a9wpCYS.rinpGNjq6(117960133);
                Object ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1662669600, new PoseTrack_YaAnWTbN(i6, r33OqMyX2), a9wpCYS);
                a9wpCYS.VqSO4Lt(z2);
                obj = ABtCvv;
            } else {
                a9wpCYS.rinpGNjq6(118004648);
                a9wpCYS.VqSO4Lt(z2);
                obj = skjdi2;
            }
            if (aQxJ86p36 == null) {
                a9wpCYS.rinpGNjq6(118039554);
                a9wpCYS.VqSO4Lt(z2);
                obj2 = skjdi2;
                z3 = z2;
                jkcvpb2j = jkcvpb2j2;
                aQxJ86p362 = aQxJ86p36;
                r4 = obj2;
            } else {
                a9wpCYS.rinpGNjq6(118039555);
                boolean booleanValue2 = ((Boolean) r33OqMyX2.ezDzCv6.getValue()).booleanValue();
                obj2 = skjdi2;
                AQxJ86p36 aQxJ86p364 = aQxJ86p36;
                z3 = z2;
                jkcvpb2j = jkcvpb2j2;
                aQxJ86p362 = aQxJ86p364;
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new ry1BxVJE6(wrzndvw2, aQxJ86p364, biWD0, n1fObMQ, dk9qfo, j, booleanValue2, hZG6iE9, hZG6iE92, hZG6iE93), a9wpCYS);
                a9wpCYS.VqSO4Lt(z3);
                r4 = nxY6Wnl;
            }
            if (r4 == 0) {
                a9wpCYS.rinpGNjq6(118253516);
                a9wpCYS.VqSO4Lt(z3);
                r7 = obj2;
            } else {
                a9wpCYS.rinpGNjq6(118253517);
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(r4);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf6 == obj6) {
                    NypfFTf6 = new PnLjT(r4, 9);
                    a9wpCYS.IlzY9q(NypfFTf6);
                }
                a9wpCYS.VqSO4Lt(z3);
                r7 = (OeH2scV0n) NypfFTf6;
            }
            if (r7 == 0 || aQxJ86p362 == null) {
                oeH2scV0n2 = r7;
                guo9vfan2 = guo9vfan;
                a9wpCYS.rinpGNjq6(118425256);
            } else {
                a9wpCYS.rinpGNjq6(-550368805);
                a9wpCYS.rinpGNjq6(898373834);
                clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(jkcvpb2j);
                String whjgU2 = r33OqMyX.whjgU();
                if (whjgU2 == null) {
                    a9wpCYS.VqSO4Lt(z3);
                } else {
                    DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(whjgU2);
                    if (vm8bbaTX != null) {
                        String str5 = (String) vm8bbaTX.ADIKda;
                        if (r33OqMyX.ezDzCv6() != 0) {
                            a9wpCYS.VqSO4Lt(z3);
                        } else {
                            Iterator it = oi1me3gJ(aQxJ86p362, str5, r7, clntcv2m2).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj5 = obj2;
                                    break;
                                } else {
                                    obj5 = it.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((UrnQF9PpA) obj5).ADIKda, whjgU2)) {
                                        break;
                                    }
                                }
                            }
                            a9wpCYS.VqSO4Lt(z3);
                            obj2 = (UrnQF9PpA) obj5;
                        }
                    } else {
                        DataModel_yluye pCMOplmOO2 = QZ1oqTZB.pCMOplmOO(whjgU2);
                        if (pCMOplmOO2 != null) {
                            String str6 = (String) pCMOplmOO2.ADIKda;
                            String str7 = (String) pCMOplmOO2.AAWjF6fH;
                            if (r33OqMyX.ezDzCv6() != 2) {
                                a9wpCYS.VqSO4Lt(z3);
                            } else {
                                guo9vfan2 = guo9vfan;
                                Iterator it2 = guo9vfan2.u7AVZt5.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        obj4 = obj2;
                                        break;
                                    } else {
                                        obj4 = it2.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj4).f6rOkeW, str6)) {
                                            break;
                                        }
                                    }
                                }
                                ziZyFV zizyfv = (ziZyFV) obj4;
                                if (zizyfv == null) {
                                    a9wpCYS.VqSO4Lt(z3);
                                } else {
                                    ?? M2b6zB = M2b6zB(zizyfv, r7, clntcv2m2);
                                    int size = M2b6zB.size();
                                    ?? UI_r6 = z3;
                                    while (true) {
                                        if (UI_r6 >= size) {
                                            break;
                                        }
                                        Object obj7 = M2b6zB.get(UI_r6);
                                        UI_r6++;
                                        if (EffectDef_kpF3wsvz.efpUr(((UrnQF9PpA) obj7).ADIKda, QZ1oqTZB.whjgU(str6, str7))) {
                                            obj2 = obj7;
                                            break;
                                        }
                                    }
                                    a9wpCYS.VqSO4Lt(z3);
                                    obj2 = (UrnQF9PpA) obj2;
                                }
                            }
                        } else {
                            guo9vfan2 = guo9vfan;
                            String A05T2PMh = EffectDef_vg0.A05T2PMh(whjgU2);
                            if (A05T2PMh == null) {
                                a9wpCYS.VqSO4Lt(z3);
                            } else if (r33OqMyX.ezDzCv6() != 1) {
                                a9wpCYS.VqSO4Lt(z3);
                            } else {
                                Iterator it3 = guo9vfan2.kYyJL6z.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        obj3 = obj2;
                                        break;
                                    } else {
                                        obj3 = it3.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj3).f6rOkeW, A05T2PMh)) {
                                            break;
                                        }
                                    }
                                }
                                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj3;
                                if (yF7Lw == null) {
                                    a9wpCYS.VqSO4Lt(z3);
                                } else {
                                    oeH2scV0n2 = r7;
                                    String str8 = yF7Lw.whjgU;
                                    Object urnQF9PpA = new UrnQF9PpA(whjgU2, str8, str8, new yLL1s(JYycKj(yF7Lw.ezDzCv6), JYycKj(yF7Lw.ul9uLJUM), 1), oeH2scV0n2);
                                    a9wpCYS.VqSO4Lt(z3);
                                    obj2 = urnQF9PpA;
                                }
                            }
                        }
                        oeH2scV0n2 = r7;
                    }
                }
                oeH2scV0n2 = r7;
                guo9vfan2 = guo9vfan;
            }
            a9wpCYS.VqSO4Lt(z3);
            final PoseTrack_gUo9vfan guo9vfan3 = guo9vfan2;
            final OeH2scV0n oeH2scV0n3 = oeH2scV0n2;
            final boolean z5 = Ads_z4;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-1175864403, new Om5cyfA(1, j, j3, obj2), a9wpCYS), obj, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-778546680, new GDlMcAC() { // from class: RSqVN
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj8, Object obj9, Object obj10) {
                    boolean z6;
                    Skjdi skjdi4;
                    String str9;
                    R33OqMyX r33OqMyX3;
                    boolean z7;
                    boolean z8;
                    Object obj11;
                    wrznDVW wrzndvw3;
                    String str10;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj9;
                    int intValue = ((Integer) obj10).intValue();
                    ((PoseTrack_jmuqr) obj8).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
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
                        a9wpCYS2.rinpGNjq6(-1282434460);
                        AQxJ86p36 aQxJ86p365 = AQxJ86p36.this;
                        clnTCv2M clntcv2m3 = clntcv2m;
                        if (aQxJ86p365 == null || !z5) {
                            a9wpCYS2.rinpGNjq6(-1282512085);
                            String SgbvQYz = clntcv2m3.SgbvQYz();
                            long j4 = XcKdE5p6S.nxY6Wnl;
                            PoseTrack_SOH0xex.whjgU(SgbvQYz, null, j4, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                            PoseTrack_SOH0xex.whjgU(booleanValue ? clntcv2m3.p2h5R() : clntcv2m3.JqvipCe(), null, j4, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                            a9wpCYS2 = a9wpCYS2;
                            a9wpCYS2.VqSO4Lt(false);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1288587248);
                            a9wpCYS2.VqSO4Lt(false);
                            R33OqMyX r33OqMyX4 = r33OqMyX;
                            int ezDzCv62 = r33OqMyX4.ezDzCv6();
                            DataModel_V5wTnZ v5wTnZ = r33OqMyX4.ezDzCv6;
                            OeH2scV0n oeH2scV0n4 = oeH2scV0n3;
                            long j5 = j;
                            long j6 = j3;
                            dLG4I dlg4i2 = dlg4i;
                            if (ezDzCv62 == 2) {
                                a9wpCYS2.rinpGNjq6(-1282186182);
                                ModelVideoImportPipeline.rj2oTU(guo9vfan3, r33OqMyX4, oeH2scV0n4, j5, j6, dlg4i2, a9wpCYS2, 0);
                                a9wpCYS2.VqSO4Lt(false);
                                a9wpCYS2.VqSO4Lt(false);
                                z6 = true;
                            } else {
                                a9wpCYS2.rinpGNjq6(-1288587248);
                                a9wpCYS2.VqSO4Lt(false);
                                int ezDzCv63 = r33OqMyX4.ezDzCv6();
                                wrznDVW wrzndvw4 = wrzndvw;
                                BiWD0 biWD02 = biWD0;
                                N1fObMQ n1fObMQ2 = n1fObMQ;
                                Timeline_DK9QFO dk9qfo2 = dk9qfo;
                                HZG6iE9 hZG6iE96 = hZG6iE9;
                                if (ezDzCv63 == 1) {
                                    a9wpCYS2.rinpGNjq6(-1282025974);
                                    z6 = true;
                                    ModelVideoImportPipeline.VqSO4Lt(wrzndvw4, aQxJ86p365, j5, biWD02, n1fObMQ2, dk9qfo2, r33OqMyX4, i, j2, hZG6iE96, dlg4i2, a9wpCYS2, 0);
                                    a9wpCYS2 = a9wpCYS2;
                                    a9wpCYS2.VqSO4Lt(false);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-1288587248);
                                    a9wpCYS2.VqSO4Lt(false);
                                    boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(wrzndvw4.f6rOkeW);
                                    Object NypfFTf7 = a9wpCYS2.NypfFTf();
                                    Object obj12 = FIgRr.f6rOkeW;
                                    if (HFMOOd6dn3 || NypfFTf7 == obj12) {
                                        NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk("");
                                        a9wpCYS2.IlzY9q(NypfFTf7);
                                    }
                                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf7;
                                    J2DyI f6rOkeW3 = r33OqMyX4.f6rOkeW();
                                    boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(aQxJ86p365) | a9wpCYS2.l844Z(f6rOkeW3 == null ? -1 : f6rOkeW3.ordinal()) | a9wpCYS2.HFMOOd6dn((String) bcoboemnl2.getValue());
                                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn4 || NypfFTf8 == obj12) {
                                        NypfFTf8 = PoseTrack_vkKG5k.HFMOOd6dn(aQxJ86p365, r33OqMyX4.f6rOkeW(), (String) bcoboemnl2.getValue(), u3kuG.ADIKda);
                                        a9wpCYS2.IlzY9q(NypfFTf8);
                                    }
                                    List list = (List) NypfFTf8;
                                    boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(r33OqMyX4) | a9wpCYS2.ADIKda(aQxJ86p365);
                                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                                    Skjdi skjdi5 = null;
                                    if (HFMOOd6dn5 || NypfFTf9 == obj12) {
                                        NypfFTf9 = new Graphics_Xh2PCzxk(r33OqMyX4, aQxJ86p365, skjdi5, 22);
                                        a9wpCYS2.IlzY9q(NypfFTf9);
                                    }
                                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf9, aQxJ86p365);
                                    boolean ADIKda6 = a9wpCYS2.ADIKda(aQxJ86p365);
                                    String str11 = r21;
                                    boolean HFMOOd6dn6 = ADIKda6 | a9wpCYS2.HFMOOd6dn(str11) | a9wpCYS2.HFMOOd6dn(r33OqMyX4);
                                    Object NypfFTf10 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn6 || NypfFTf10 == obj12) {
                                        skjdi4 = null;
                                        NypfFTf10 = new Graphics_RyQn1YFc(aQxJ86p365, str11, r33OqMyX4, skjdi4, 26);
                                        str9 = str11;
                                        r33OqMyX3 = r33OqMyX4;
                                        a9wpCYS2.IlzY9q(NypfFTf10);
                                    } else {
                                        str9 = str11;
                                        skjdi4 = null;
                                        r33OqMyX3 = r33OqMyX4;
                                    }
                                    EffectDef_wMIEmhTEE.DeqBrqJkz(str9, aQxJ86p365, (HZG6iE9) NypfFTf10, a9wpCYS2);
                                    J2DyI f6rOkeW4 = r33OqMyX3.f6rOkeW();
                                    boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(r33OqMyX3);
                                    Object NypfFTf11 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn7 || NypfFTf11 == obj12) {
                                        NypfFTf11 = new oNGiYA(r33OqMyX3, 0);
                                        a9wpCYS2.IlzY9q(NypfFTf11);
                                    }
                                    PoseTrack_vkKG5k.l844Z(f6rOkeW4, (dLG4I) NypfFTf11, a9wpCYS2, 0);
                                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                                    a9wpCYS2.WfEYtijf();
                                    if (a9wpCYS2.w1oFEcp8) {
                                        a9wpCYS2.ETXmI(kJ6awnFR5);
                                    } else {
                                        a9wpCYS2.tbvUv();
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW5);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                                    String str12 = (String) bcoboemnl2.getValue();
                                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, null, 0L, 0, 0L, null, 16777212);
                                    T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
                                    xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(new LayoutWeightElement(1.0f, true), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, 9.0f);
                                    boolean ADIKda7 = a9wpCYS2.ADIKda(clntcv2m3);
                                    Object NypfFTf12 = a9wpCYS2.NypfFTf();
                                    if (ADIKda7 || NypfFTf12 == obj12) {
                                        NypfFTf12 = new cjz9J6(5, clntcv2m3);
                                        a9wpCYS2.IlzY9q(NypfFTf12);
                                    }
                                    xxxBs8 f6rOkeW6 = PoseTrack_JJERC.f6rOkeW(wZgCypW2, false, (dLG4I) NypfFTf12);
                                    boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(bcoboemnl2);
                                    Object NypfFTf13 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn8 || NypfFTf13 == obj12) {
                                        NypfFTf13 = new UI_b87gYzZ(bcoboemnl2, 15);
                                        a9wpCYS2.IlzY9q(NypfFTf13);
                                    }
                                    R33OqMyX r33OqMyX5 = r33OqMyX3;
                                    String str13 = str9;
                                    ZQ9rhrD.whjgU(str12, (dLG4I) NypfFTf13, f6rOkeW6, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(-944153007, new PoseTrack_lAzwWBu5(clntcv2m3, bcoboemnl2, 7), a9wpCYS2), a9wpCYS2, 100859904, 221184, 16088);
                                    boolean booleanValue3 = ((Boolean) v5wTnZ.getValue()).booleanValue();
                                    boolean HFMOOd6dn9 = a9wpCYS2.HFMOOd6dn(r33OqMyX5);
                                    Object NypfFTf14 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn9 || NypfFTf14 == obj12) {
                                        z7 = true;
                                        NypfFTf14 = new oNGiYA(r33OqMyX5, 1);
                                        a9wpCYS2.IlzY9q(NypfFTf14);
                                    } else {
                                        z7 = true;
                                    }
                                    ModelVideoImportPipeline.wZgCypW(booleanValue3, (dLG4I) NypfFTf14, a9wpCYS2, 0);
                                    a9wpCYS2.VqSO4Lt(z7);
                                    if (list.isEmpty()) {
                                        a9wpCYS2.rinpGNjq6(651434567);
                                        z8 = false;
                                        PoseTrack_SOH0xex.whjgU(clntcv2m3.qzAK4(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                                        a9wpCYS2 = a9wpCYS2;
                                        a9wpCYS2.VqSO4Lt(false);
                                        obj11 = obj12;
                                        wrzndvw3 = wrzndvw4;
                                        str10 = str13;
                                    } else {
                                        z8 = false;
                                        a9wpCYS2.rinpGNjq6(651438380);
                                        xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 168.0f);
                                        boolean ADIKda8 = a9wpCYS2.ADIKda(list) | a9wpCYS2.HFMOOd6dn(str13) | a9wpCYS2.HFMOOd6dn(r33OqMyX5) | a9wpCYS2.ADIKda(wrzndvw4);
                                        Object NypfFTf15 = a9wpCYS2.NypfFTf();
                                        obj11 = obj12;
                                        if (ADIKda8 || NypfFTf15 == obj11) {
                                            wrzndvw3 = wrzndvw4;
                                            NypfFTf15 = new GLRender_wD1oe4(list, (Object) str13, (Object) r33OqMyX5, (Object) wrzndvw3, 9);
                                            str10 = str13;
                                            a9wpCYS2.IlzY9q(NypfFTf15);
                                        } else {
                                            wrzndvw3 = wrzndvw4;
                                            str10 = str13;
                                        }
                                        EffectDef_gFtJR2g0.QVd7WzeM(pCMOplmOO3, null, null, null, null, null, false, null, (dLG4I) NypfFTf15, a9wpCYS2, 6, 510);
                                        a9wpCYS2 = a9wpCYS2;
                                        a9wpCYS2.VqSO4Lt(false);
                                    }
                                    Ary37 ary37 = (Ary37) aQxJ86p365.whjgU.get(str10);
                                    if (ary37 == null) {
                                        a9wpCYS2.rinpGNjq6(651463331);
                                        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                                        PoseTrack_SOH0xex.whjgU(clntcv2m3.a7z4hw(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                                        a9wpCYS2 = a9wpCYS3;
                                        a9wpCYS2.VqSO4Lt(z8);
                                    } else {
                                        String str14 = ary37.f6rOkeW;
                                        a9wpCYS2.rinpGNjq6(-1288587248);
                                        a9wpCYS2.QsFrG(651466790, str14);
                                        ModelVideoImportPipeline.K9OlLG(wrzndvw3, aQxJ86p365, ary37, j5, biWD02, n1fObMQ2, dk9qfo2, ((Boolean) v5wTnZ.getValue()).booleanValue(), hZG6iE96, a9wpCYS2, 0);
                                        if (oeH2scV0n4 != null) {
                                            a9wpCYS2.rinpGNjq6(-1279221187);
                                            boolean HFMOOd6dn10 = a9wpCYS2.HFMOOd6dn(r33OqMyX5) | a9wpCYS2.HFMOOd6dn(ary37);
                                            Object NypfFTf16 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn10 || NypfFTf16 == obj11) {
                                                NypfFTf16 = new Graphics_Xh2PCzxk(r33OqMyX5, ary37, (Skjdi) null, 23);
                                                a9wpCYS2.IlzY9q(NypfFTf16);
                                            }
                                            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf16, str14);
                                            List oi1me3gJ = ModelVideoImportPipeline.oi1me3gJ(aQxJ86p365, str14, oeH2scV0n4, clntcv2m3);
                                            String whjgU3 = r33OqMyX5.whjgU();
                                            boolean HFMOOd6dn11 = a9wpCYS2.HFMOOd6dn(r33OqMyX5);
                                            Object NypfFTf17 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn11 || NypfFTf17 == obj11) {
                                                NypfFTf17 = new oNGiYA(r33OqMyX5, 2);
                                                a9wpCYS2.IlzY9q(NypfFTf17);
                                            }
                                            EffectDef_rFNUJbAal.ul9uLJUM(oi1me3gJ, whjgU3, (dLG4I) NypfFTf17, j5, j6, null, 0, null, a9wpCYS2, 0, 224);
                                        } else {
                                            a9wpCYS2.rinpGNjq6(-1288587248);
                                        }
                                        a9wpCYS2.VqSO4Lt(z8);
                                        a9wpCYS2.VqSO4Lt(z8);
                                        a9wpCYS2.VqSO4Lt(z8);
                                    }
                                    a9wpCYS2.VqSO4Lt(z8);
                                }
                            }
                            a9wpCYS2.VqSO4Lt(z6);
                        }
                        z6 = true;
                        a9wpCYS2.VqSO4Lt(z6);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i3 >> 21) & Token.DOT), 228);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final int i7 = 1;
            hZG6iE94 = new HZG6iE9(wrzndvw, j, biWD0, n1fObMQ, dk9qfo, r33OqMyX, hZG6iE9, oeH2scV0n, xxxbs8, i, j2, dlg4i, j3, hZG6iE92, hZG6iE93, i2, i7) { // from class: yWOec5
                public final /* synthetic */ wrznDVW AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ BiWD0 ETXmI;
                public final /* synthetic */ HZG6iE9 K9OlLG;
                public final /* synthetic */ HZG6iE9 LjzdkTaiR;
                public final /* synthetic */ Timeline_DK9QFO LyrUgTu;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ OeH2scV0n VqSO4Lt;
                public final /* synthetic */ HZG6iE9 kYyJL6z;
                public final /* synthetic */ xxxBs8 qLct9R1Ik;
                public final /* synthetic */ long rGxYDgGQl;
                public final /* synthetic */ int rj2oTU;
                public final /* synthetic */ long v1apS;
                public final /* synthetic */ R33OqMyX wZgCypW;
                public final /* synthetic */ N1fObMQ yzolvGg;

                {
                    this.ADIKda = i7;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj62, Object obj72) {
                    int UI_i52 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj72).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12779521);
                            ModelVideoImportPipeline.rGxYDgGQl(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, (PoseTrack_A9wpCYS) obj62, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj72).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(12779521);
                            ModelVideoImportPipeline.rGxYDgGQl(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, (PoseTrack_A9wpCYS) obj62, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            d1j8kzvblVar = v1apS2;
            d1j8kzvblVar.ul9uLJUM = hZG6iE94;
        }
    }

    public static void rhcemTaC(fc1 fc1Var, int i, byte Ads_b) {
        fc1[][] fc1VarArr = ic1.ul9uLJUM;
        int i2 = (Ads_b & 255) >> 7;
        int i3 = (-i2) & Ads_b;
        int i4 = Ads_b - (i3 + i3);
        int i5 = (i4 ^ (-2)) & 255;
        int i6 = i5 & (i5 << 4);
        int i7 = i6 & (i6 << 2);
        fc1Var.whjgU(fc1VarArr[i][0], (i7 & (i7 + i7)) >> 7);
        int Ads_i8 = (i4 ^ (-3)) & 255;
        int UI_i9 = Ads_i8 & (Ads_i8 << 4);
        int i10 = UI_i9 & (UI_i9 << 2);
        fc1Var.whjgU(fc1VarArr[i][1], (i10 & (i10 + i10)) >> 7);
        int i11 = (i4 ^ (-4)) & 255;
        int i12 = i11 & (i11 << 4);
        int i13 = i12 & (i12 << 2);
        fc1Var.whjgU(fc1VarArr[i][2], (i13 & (i13 + i13)) >> 7);
        int i14 = (i4 ^ (-5)) & 255;
        int i15 = i14 & (i14 << 4);
        int i16 = i15 & (i15 << 2);
        fc1Var.whjgU(fc1VarArr[i][3], (i16 & (i16 + i16)) >> 7);
        int i17 = (i4 ^ (-6)) & 255;
        int i18 = i17 & (i17 << 4);
        int i19 = i18 & (i18 << 2);
        fc1Var.whjgU(fc1VarArr[i][4], (i19 & (i19 + i19)) >> 7);
        int i20 = (i4 ^ (-7)) & 255;
        int DataModel_i21 = i20 & (i20 << 4);
        int i22 = DataModel_i21 & (DataModel_i21 << 2);
        fc1Var.whjgU(fc1VarArr[i][5], (i22 & (i22 + i22)) >> 7);
        int i23 = (i4 ^ (-8)) & 255;
        int i24 = i23 & (i23 << 4);
        int i25 = i24 & (i24 << 2);
        fc1Var.whjgU(fc1VarArr[i][6], (i25 & (i25 + i25)) >> 7);
        int i26 = (i4 ^ (-9)) & 255;
        int i27 = i26 & (i26 << 4);
        int i28 = i27 & (i27 << 2);
        fc1Var.whjgU(fc1VarArr[i][7], (i28 & (i28 + i28)) >> 7);
        long[] jArr = fc1Var.whjgU;
        long[] jArr2 = fc1Var.f6rOkeW;
        long[] jArr3 = fc1Var.ezDzCv6;
        long[] copyOf = Arrays.copyOf(jArr, 10);
        long[] copyOf2 = Arrays.copyOf(jArr2, 10);
        long[] copyOf3 = Arrays.copyOf(jArr3, 10);
        for (int i29 = 0; i29 < copyOf3.length; i29++) {
            copyOf3[i29] = -copyOf3[i29];
        }
        PoseTrack_RG1xsfDXV.YjE2wtb2(jArr2, copyOf, i2);
        PoseTrack_RG1xsfDXV.YjE2wtb2(jArr, copyOf2, i2);
        PoseTrack_RG1xsfDXV.YjE2wtb2(jArr3, copyOf3, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d0, code lost:
    
        if (r8.equals("spring:" + r1 + ":weight") != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SNWLJ2D rinpGNjq6(String str) {
        String RB9Whqf;
        str.getClass();
        if (str.equals("text:depth")) {
            return new SNWLJ2D(1000, "text", "depth", false);
        }
        if (str.equals("text:bevel")) {
            return new SNWLJ2D(1000, "text", "bevel", false);
        }
        if (str.equals("shape:depth")) {
            return new SNWLJ2D(952, "shape", "depth", false);
        }
        if (str.equals("shape:bevel")) {
            return new SNWLJ2D(952, "shape", "bevel", false);
        }
        if (str.equals("shape:relief")) {
            return new SNWLJ2D(952, "shape", "relief", false);
        }
        String IlzY9q = FrFCZD.IlzY9q(str, "morph:");
        if (!str.startsWith("morph:") || !EffectDef_gFtJR2g0.M2b6zB(IlzY9q)) {
            IlzY9q = null;
        }
        if (IlzY9q != null) {
            return new SNWLJ2D(984, "morph", IlzY9q, false);
        }
        String A05T2PMh = EffectDef_vg0.A05T2PMh(str);
        if (A05T2PMh != null) {
            return new SNWLJ2D(888, A05T2PMh, ES6Iterator.VALUE_PROPERTY, false);
        }
        DataModel_yluye pCMOplmOO2 = QZ1oqTZB.pCMOplmOO(str);
        if (pCMOplmOO2 != null) {
            return new SNWLJ2D(760, (String) pCMOplmOO2.ADIKda, (String) pCMOplmOO2.AAWjF6fH, false);
        }
        if (str.startsWith("spring:")) {
            RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "");
            if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
            }
        }
        RB9Whqf = null;
        if (RB9Whqf != null) {
            return new SNWLJ2D(504, RB9Whqf, "weight", false);
        }
        List vMWSEP5G = FrFCZD.vMWSEP5G(str, new char[]{':'});
        if (vMWSEP5G.size() == 3 && EffectDef_kpF3wsvz.efpUr(vMWSEP5G.get(0), "bone") && EffectDef_ts0.RJNeFuOXC((String) vMWSEP5G.get(1)) && (EffectDef_kpF3wsvz.efpUr(vMWSEP5G.get(2), "rotation") || EffectDef_ts0.vm8bbaTX(str) != null)) {
            return new SNWLJ2D(1008, (String) vMWSEP5G.get(1), (String) vMWSEP5G.get(2), false);
        }
        if (vMWSEP5G.size() != 3 || !oq9Xze3p.w1oFEcp8("mat", "light").contains(vMWSEP5G.get(0)) || FrFCZD.M2b6zB((CharSequence) vMWSEP5G.get(1)) || FrFCZD.M2b6zB((CharSequence) vMWSEP5G.get(2))) {
            return null;
        }
        return new SNWLJ2D(1016, (String) vMWSEP5G.get(1), (String) vMWSEP5G.get(2), EffectDef_kpF3wsvz.efpUr(vMWSEP5G.get(0), "mat"));
    }

    public static final void rj2oTU(PoseTrack_gUo9vfan guo9vfan, R33OqMyX r33OqMyX, OeH2scV0n oeH2scV0n, long j, long j2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        OeH2scV0n oeH2scV0n2;
        PoseTrack_A9wpCYS a9wpCYS2;
        dLG4I dlg4i2;
        d1j8kzvbl v1apS;
        TrDBis2 trDBis2;
        Skjdi skjdi;
        Object obj;
        boolean Ads_z;
        ziZyFV zizyfv;
        Object obj2;
        xxxBs8 xxxbs8;
        long j3;
        a9wpCYS.tGbU5au(1434890847);
        int i2 = i | (a9wpCYS.ADIKda(guo9vfan) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(r33OqMyX) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j2) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 74899) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            List list = guo9vfan.u7AVZt5;
            if (list.isEmpty()) {
                a9wpCYS.rinpGNjq6(-975945199);
                PoseTrack_SOH0xex.whjgU(clntcv2m.JKtwh(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS.VqSO4Lt(false);
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    trDBis2 = new TrDBis2(guo9vfan, r33OqMyX, oeH2scV0n, j, j2, dlg4i, i, 0);
                    v1apS.ul9uLJUM = trDBis2;
                }
                return;
            }
            R33OqMyX r33OqMyX2 = r33OqMyX;
            a9wpCYS.rinpGNjq6(-1004710781);
            a9wpCYS.VqSO4Lt(false);
            Iterator it = list.iterator();
            while (true) {
                skjdi = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj).f6rOkeW, (String) r33OqMyX2.l844Z.getValue())) {
                        break;
                    }
                }
            }
            ziZyFV zizyfv2 = (ziZyFV) obj;
            if (zizyfv2 == null) {
                zizyfv2 = (ziZyFV) BVWVeKmIb.K54fJgGL(list);
            }
            ziZyFV zizyfv3 = zizyfv2;
            Object obj3 = zizyfv3.f6rOkeW;
            int i3 = i2 & Token.DOT;
            boolean ADIKda2 = a9wpCYS.ADIKda(zizyfv3) | (i3 == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj4) {
                NypfFTf = new Graphics_Xh2PCzxk(r33OqMyX2, zizyfv3, skjdi, 20);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, obj3);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n3);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, -36113899, list);
            while (qLct9R1Ik2.hasNext()) {
                ziZyFV zizyfv4 = (ziZyFV) qLct9R1Ik2.next();
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(zizyfv4.f6rOkeW, obj3);
                clnTCv2M clntcv2m2 = clntcv2m;
                String str = zizyfv4.whjgU;
                long j4 = efpUr ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR;
                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(12);
                xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(ag92vGOx1, kw71SC.whjgU(8.0f));
                if (efpUr) {
                    xxxbs8 = kYyJL6z2;
                    j3 = FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.16f);
                } else {
                    xxxbs8 = kYyJL6z2;
                    j3 = XcKdE5p6S.K9OlLG;
                }
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(xxxbs8, j3, EffectDef_vg0.l844Z);
                boolean ADIKda3 = a9wpCYS.ADIKda(zizyfv4) | (i3 == 32);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf2 == obj4) {
                    NypfFTf2 = new Billing_d7QC5z58(r33OqMyX2, 27, zizyfv4);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                AudioDecodeAAC_Merged.pCMOplmOO(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 12.0f, 9.0f), j4, kYyJL6z, null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3072, 1008);
                r33OqMyX2 = r33OqMyX;
                clntcv2m = clntcv2m2;
                obj3 = obj3;
                i3 = i3;
                ag92vGOx1 = ag92vGOx1;
                obj4 = obj4;
            }
            clnTCv2M clntcv2m3 = clntcv2m;
            Object obj5 = obj3;
            int i4 = i3;
            Object obj6 = obj4;
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n4 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n4);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH2);
            AudioDecodeAAC_Merged.pCMOplmOO(v9PYFr2V.ETXmI(zizyfv3.whjgU, " · ", clntcv2m3.wk4qPw(zizyfv3.ezDzCv6.ordinal())), new LayoutWeightElement(1.0f, true), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
            a9wpCYS2 = a9wpCYS;
            dlg4i2 = dlg4i;
            if (dlg4i2 == null) {
                a9wpCYS2.rinpGNjq6(637395797);
                Ads_z = false;
                a9wpCYS2.VqSO4Lt(false);
                obj2 = obj6;
                zizyfv = zizyfv3;
            } else {
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(637395798);
                String oxMdjwE = clntcv2m3.oxMdjwE();
                zizyfv = zizyfv3;
                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i2) | a9wpCYS2.ADIKda(zizyfv);
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                obj2 = obj6;
                if (HFMOOd6dn2 || NypfFTf3 == obj2) {
                    NypfFTf3 = new Billing_d7QC5z58(dlg4i2, 28, zizyfv);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                }
                Timeline_L4D3H2.f6rOkeW(oxMdjwE, (OeH2scV0n) NypfFTf3, false, null, false, a9wpCYS2, 0, 28);
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
            oeH2scV0n2 = oeH2scV0n;
            if (oeH2scV0n2 != null) {
                a9wpCYS2.rinpGNjq6(-1004710781);
                a9wpCYS2.QsFrG(245664793, obj5);
                ArrayList M2b6zB = M2b6zB(zizyfv, oeH2scV0n2, clntcv2m3);
                String whjgU3 = r33OqMyX.whjgU();
                boolean z2 = i4 == 32 ? true : Ads_z;
                Object NypfFTf4 = a9wpCYS2.NypfFTf();
                if (z2 || NypfFTf4 == obj2) {
                    NypfFTf4 = new oNGiYA(r33OqMyX, 3);
                    a9wpCYS2.IlzY9q(NypfFTf4);
                }
                EffectDef_rFNUJbAal.ul9uLJUM(M2b6zB, whjgU3, (dLG4I) NypfFTf4, j, j2, null, 0, null, a9wpCYS2, i2 & 64512, 224);
                a9wpCYS2.VqSO4Lt(Ads_z);
            } else {
                a9wpCYS2.rinpGNjq6(-1004710781);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            dlg4i2 = dlg4i;
            a9wpCYS2.VIhQS3();
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            trDBis2 = new TrDBis2(guo9vfan, r33OqMyX, oeH2scV0n2, j, j2, dlg4i2, i, 1);
            v1apS.ul9uLJUM = trDBis2;
        }
    }

    public static final boolean tGbU5au(String str) {
        if (EffectDef_ts0.vm8bbaTX(str) != null || EffectDef_vg0.A05T2PMh(str) != null || QZ1oqTZB.pCMOplmOO(str) != null) {
            return true;
        }
        String str2 = null;
        if (str.startsWith("spring:")) {
            String RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "");
            if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                if (str.equals("spring:" + RB9Whqf + ":weight")) {
                    str2 = RB9Whqf;
                }
            }
        }
        return str2 != null;
    }

    public static byte[] tbvUv(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[64];
        int i2 = 0;
        while (true) {
            if (i2 >= 32) {
                break;
            }
            int i3 = i2 + i2;
            bArr2[i3] = (byte) (bArr[i2] & 15);
            bArr2[i3 + 1] = (byte) ((bArr[i2] & 255) >> 4);
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < 63) {
            byte Ads_b = (byte) (bArr2[i4] + i5);
            bArr2[i4] = Ads_b;
            int i6 = (Ads_b + 8) >> 4;
            bArr2[i4] = (byte) (Ads_b - (i6 << 4));
            i4++;
            i5 = i6;
        }
        bArr2[63] = (byte) (bArr2[63] + i5);
        MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(26);
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(28);
        for (i = 1; i < 64; i += 2) {
            fc1 fc1Var = new fc1();
            rhcemTaC(fc1Var, i / 2, bArr2[i]);
            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR0, khwfzl);
            K54fJgGL(khwfzl, utE8I3HR0, fc1Var);
        }
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(22);
        Net_M1A8Hm7.ADIKda(khwfzl, m1A8Hm7);
        Jtx7w0m(khwfzl, m1A8Hm7);
        Net_M1A8Hm7.ADIKda(khwfzl, m1A8Hm7);
        Jtx7w0m(khwfzl, m1A8Hm7);
        Net_M1A8Hm7.ADIKda(khwfzl, m1A8Hm7);
        Jtx7w0m(khwfzl, m1A8Hm7);
        Net_M1A8Hm7.ADIKda(khwfzl, m1A8Hm7);
        Jtx7w0m(khwfzl, m1A8Hm7);
        for (int i7 = 0; i7 < 64; i7 += 2) {
            fc1 fc1Var2 = new fc1();
            rhcemTaC(fc1Var2, i7 / 2, bArr2[i7]);
            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR0, khwfzl);
            K54fJgGL(khwfzl, utE8I3HR0, fc1Var2);
        }
        Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(khwfzl);
        long[] jArr = new long[10];
        EffectDef_q6Jrxn.jFnKp(jArr, (long[]) m1A8Hm72.QVd7WzeM);
        long[] jArr2 = new long[10];
        EffectDef_q6Jrxn.jFnKp(jArr2, (long[]) m1A8Hm72.ETXmI);
        long[] jArr3 = new long[10];
        EffectDef_q6Jrxn.jFnKp(jArr3, (long[]) m1A8Hm72.AAWjF6fH);
        long[] jArr4 = new long[10];
        EffectDef_q6Jrxn.jFnKp(jArr4, jArr3);
        long[] jArr5 = new long[10];
        EffectDef_q6Jrxn.j8bBm6Bc(jArr5, jArr2, jArr);
        EffectDef_q6Jrxn.BeCsUfuE(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        EffectDef_q6Jrxn.BeCsUfuE(jArr6, jArr, jArr2);
        EffectDef_q6Jrxn.BeCsUfuE(jArr6, jArr6, ic1.f6rOkeW);
        EffectDef_q6Jrxn.lfEweIeJ(jArr6, jArr6, jArr4);
        EffectDef_q6Jrxn.Nz1TwXGk(jArr6, jArr6);
        if (MessageDigest.isEqual(EffectDef_q6Jrxn.DeqBrqJkz(jArr5), EffectDef_q6Jrxn.DeqBrqJkz(jArr6))) {
            return m1A8Hm72.rGxYDgGQl();
        }
        Analytics_xd5R7wH.UgSSdblux("arithmetic error in scalar multiplication");
        return null;
    }

    public static final void u7AVZt5(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") Net_is out Ads_of bound Ads_of [0, " + i2 + ')');
        }
    }

    public static final PKZt48 udFZ2CUi() {
        PKZt48 pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.LinkOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(17.0f, 7.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(1.9f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.l844Z(1.71f, TimelineKeyframeEngine.ezDzCv6, 3.1f, 1.39f, 3.1f, 3.1f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.43f, -0.98f, 2.63f, -2.31f, 2.98f);
        ol8hshfc.ADIKda(1.46f, 1.46f);
        ol8hshfc.ul9uLJUM(20.88f, 15.61f, 22.0f, 13.95f, 22.0f, 12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(16.0f, 11.0f);
        ol8hshfc.HFMOOd6dn(-2.19f);
        ol8hshfc.ADIKda(2.0f, 2.0f);
        ol8hshfc.pCMOplmOO(16.0f, 13.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(2.0f, 4.27f);
        ol8hshfc.ADIKda(3.11f, 3.11f);
        ol8hshfc.ul9uLJUM(3.29f, 8.12f, 2.0f, 9.91f, 2.0f, 12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-1.9f);
        ol8hshfc.pCMOplmOO(7.0f, 15.1f);
        ol8hshfc.l844Z(-1.71f, TimelineKeyframeEngine.ezDzCv6, -3.1f, -1.39f, -3.1f, -3.1f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.59f, 1.21f, -2.9f, 2.76f, -3.07f);
        ol8hshfc.pCMOplmOO(8.73f, 11.0f);
        ol8hshfc.pCMOplmOO(8.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.73f);
        ol8hshfc.pCMOplmOO(13.0f, 15.27f);
        ol8hshfc.pCMOplmOO(13.0f, 17.0f);
        ol8hshfc.HFMOOd6dn(1.73f);
        ol8hshfc.ADIKda(4.01f, 4.0f);
        ol8hshfc.pCMOplmOO(20.0f, 19.74f);
        cJndfciT.kYyJL6z(ol8hshfc, 3.27f, 3.0f, 2.0f, 4.27f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rj2oTU = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:421:0x0b72, code lost:
    
        if (r9 == null) goto L766;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x1646  */
    /* JADX WARN: Removed duplicated region for block: B:547:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:637:0x15db  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(final String str, final List list, final Map map, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, String str2, final String str3, final String str4, String str5, dLG4I dlg4i, int i, final List list2, final String str6, dLG4I dlg4i2, boolean Ads_z, boolean z2, boolean z3, OeH2scV0n oeH2scV0n4, boolean Ads_z4, boolean z5, OeH2scV0n oeH2scV0n5, boolean z6, OeH2scV0n oeH2scV0n6, boolean z7, OeH2scV0n oeH2scV0n7, boolean z8, OeH2scV0n oeH2scV0n8, OeH2scV0n oeH2scV0n9, boolean z9, List list3, List list4, dLG4I dlg4i3, List list5, dLG4I dlg4i4, String str7, OeH2scV0n oeH2scV0n10, OeH2scV0n oeH2scV0n11, OeH2scV0n oeH2scV0n12, OeH2scV0n oeH2scV0n13, OeH2scV0n oeH2scV0n14, String str8, boolean z10, long j, dLG4I dlg4i5, boolean z11, OeH2scV0n oeH2scV0n15, boolean z12, OeH2scV0n oeH2scV0n16, GQXct gQXct, dLG4I dlg4i6, OeH2scV0n oeH2scV0n17, OeH2scV0n oeH2scV0n18, long j2, int i2, boolean z13, GDlMcAC gDlMcAC, boolean z14, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i3, final int i4, final int i5, final int i6, final int i7, final int Ads_i8) {
        String str9;
        int UI_i9;
        OeH2scV0n oeH2scV0n19;
        String str10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int DataModel_i51;
        int UI_i52;
        int i53;
        int i54;
        int i55;
        int i56;
        int i57;
        int i58;
        int i59;
        int i60;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        final dLG4I dlg4i7;
        final int i66;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final OeH2scV0n oeH2scV0n20;
        final boolean z18;
        final boolean z19;
        final OeH2scV0n oeH2scV0n21;
        final boolean z20;
        final OeH2scV0n oeH2scV0n22;
        final boolean z21;
        final OeH2scV0n oeH2scV0n23;
        final boolean z22;
        final OeH2scV0n oeH2scV0n24;
        final OeH2scV0n oeH2scV0n25;
        final boolean z23;
        final List list6;
        final List list7;
        final dLG4I dlg4i8;
        final List list8;
        final dLG4I dlg4i9;
        final String str11;
        final OeH2scV0n oeH2scV0n26;
        final OeH2scV0n oeH2scV0n27;
        final OeH2scV0n oeH2scV0n28;
        final OeH2scV0n oeH2scV0n29;
        final OeH2scV0n oeH2scV0n30;
        final String str12;
        final boolean z24;
        final long j3;
        final dLG4I dlg4i10;
        final boolean z25;
        final OeH2scV0n oeH2scV0n31;
        final boolean z26;
        final OeH2scV0n oeH2scV0n32;
        final GQXct gQXct2;
        final dLG4I dlg4i11;
        final OeH2scV0n oeH2scV0n33;
        final OeH2scV0n oeH2scV0n34;
        final long j4;
        final int i67;
        final boolean z27;
        final GDlMcAC gDlMcAC2;
        final boolean z28;
        final xxxBs8 xxxbs82;
        final String str13;
        final OeH2scV0n oeH2scV0n35;
        final String str14;
        final dLG4I dlg4i12;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        d1j8kzvbl d1j8kzvblVar;
        OeH2scV0n oeH2scV0n36;
        dLG4I dlg4i13;
        dLG4I dlg4i14;
        boolean z29;
        OeH2scV0n oeH2scV0n37;
        boolean z30;
        OeH2scV0n oeH2scV0n38;
        boolean z31;
        OeH2scV0n oeH2scV0n39;
        boolean MediaCodec_z32;
        OeH2scV0n oeH2scV0n40;
        final boolean z33;
        dLG4I dlg4i15;
        dLG4I dlg4i16;
        OeH2scV0n oeH2scV0n41;
        OeH2scV0n oeH2scV0n42;
        final OeH2scV0n oeH2scV0n43;
        OeH2scV0n oeH2scV0n44;
        final OeH2scV0n oeH2scV0n45;
        OeH2scV0n oeH2scV0n46;
        final OeH2scV0n oeH2scV0n47;
        OeH2scV0n oeH2scV0n48;
        final OeH2scV0n oeH2scV0n49;
        OeH2scV0n oeH2scV0n50;
        long j5;
        String str15;
        dLG4I dlg4i17;
        final boolean z34;
        OeH2scV0n oeH2scV0n51;
        final OeH2scV0n oeH2scV0n52;
        OeH2scV0n oeH2scV0n53;
        final OeH2scV0n oeH2scV0n54;
        OeH2scV0n oeH2scV0n55;
        final dLG4I dlg4i18;
        OeH2scV0n oeH2scV0n56;
        final OeH2scV0n oeH2scV0n57;
        boolean z35;
        long j6;
        final long j7;
        xxxBs8 UgSSdblux2;
        xxxBs8 whjgU2;
        String str16;
        OeH2scV0n oeH2scV0n58;
        dLG4I dlg4i19;
        OeH2scV0n oeH2scV0n59;
        Ag92vGOx1 ag92vGOx1;
        OeH2scV0n oeH2scV0n60;
        satMbpofb satmbpofb;
        Ag92vGOx1 ag92vGOx12;
        GQXct gQXct3;
        dLG4I dlg4i20;
        final OeH2scV0n oeH2scV0n61;
        final dLG4I dlg4i21;
        final String str17;
        final boolean z36;
        final OeH2scV0n oeH2scV0n62;
        final long j8;
        final int i68;
        final long j9;
        final OeH2scV0n oeH2scV0n63;
        final OeH2scV0n oeH2scV0n64;
        xxxBs8 whjgU3;
        String str18;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        satMbpofb satmbpofb2 = EffectDef_kpF3wsvz.ezDzCv6;
        str.getClass();
        list.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS2.tGbU5au(1472826531);
        if ((i3 & 6) == 0) {
            str9 = str;
            UI_i9 = i3 | (a9wpCYS2.HFMOOd6dn(str9) ? 4 : 2);
        } else {
            str9 = str;
            UI_i9 = i3;
        }
        if ((i3 & 3072) == 0) {
            UI_i9 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            UI_i9 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 16384 : 8192;
        }
        int i69 = i7 & 32;
        int i70 = Parser.ARGC_LIMIT;
        if (i69 != 0) {
            UI_i9 |= 196608;
            oeH2scV0n19 = oeH2scV0n3;
        } else {
            oeH2scV0n19 = oeH2scV0n3;
            if ((i3 & 196608) == 0) {
                UI_i9 |= a9wpCYS2.ADIKda(oeH2scV0n19) ? 131072 : 65536;
            }
        }
        int i71 = i7 & 64;
        if (i71 != 0) {
            i10 = UI_i9 | 1572864;
            str10 = str2;
        } else {
            str10 = str2;
            i10 = UI_i9 | (a9wpCYS2.HFMOOd6dn(str10) ? 1048576 : 524288);
        }
        if ((i3 & 12582912) == 0) {
            i10 |= a9wpCYS2.HFMOOd6dn(str3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i10 |= a9wpCYS2.HFMOOd6dn(str4) ? 67108864 : 33554432;
        }
        int i72 = i7 & 512;
        if (i72 != 0) {
            i12 = i10 | 805306368;
            i11 = i72;
        } else {
            i11 = i72;
            i12 = i10 | (a9wpCYS2.HFMOOd6dn(str5) ? 536870912 : 268435456);
        }
        int i73 = i7 & 1024;
        if (i73 != 0) {
            i14 = i4 | 6;
            i13 = i73;
        } else {
            i13 = i73;
            i14 = i4 | (a9wpCYS2.ADIKda(dlg4i) ? 4 : 2);
        }
        int i74 = i7 & 2048;
        if (i74 != 0) {
            i16 = i14 | 48;
            i15 = 48;
        } else {
            i15 = 48;
            i16 = i14 | (a9wpCYS2.l844Z(i) ? 32 : 16);
        }
        boolean ADIKda2 = a9wpCYS2.ADIKda(list2);
        int i75 = Token.CATCH;
        int i76 = i16 | (ADIKda2 ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i76 |= a9wpCYS2.HFMOOd6dn(str6) ? 2048 : 1024;
        }
        int i77 = i76;
        int i78 = i7 & 16384;
        if (i78 != 0) {
            i17 = i77 | 24576;
        } else {
            i17 = i77 | (a9wpCYS2.ADIKda(dlg4i2) ? 16384 : 8192);
        }
        int i79 = i7 & 32768;
        if (i79 != 0) {
            i18 = i17 | 196608;
        } else {
            i18 = i17 | (a9wpCYS2.pCMOplmOO(Ads_z) ? 131072 : 65536);
        }
        int i80 = i7 & Parser.ARGC_LIMIT;
        if (i80 != 0) {
            i19 = i18 | 1572864;
        } else {
            i19 = i18 | (a9wpCYS2.pCMOplmOO(z2) ? 1048576 : 524288);
        }
        int i81 = i7 & 131072;
        if (i81 != 0) {
            i20 = i19 | 12582912;
        } else {
            i20 = i19 | (a9wpCYS2.pCMOplmOO(z3) ? 8388608 : 4194304);
        }
        int i82 = i7 & 262144;
        if (i82 != 0) {
            DataModel_i21 = i20 | 100663296;
        } else {
            DataModel_i21 = i20 | (a9wpCYS2.ADIKda(oeH2scV0n4) ? 67108864 : 33554432);
        }
        int i83 = i7 & 524288;
        if (i83 != 0) {
            i22 = DataModel_i21 | 805306368;
        } else {
            i22 = DataModel_i21 | (a9wpCYS2.pCMOplmOO(Ads_z4) ? 536870912 : 268435456);
        }
        int i84 = i7 & 1048576;
        char c = i84 != 0 ? (char) 6 : a9wpCYS2.pCMOplmOO(z5) ? (char) 4 : (char) 2;
        int i85 = i7 & 2097152;
        if (i85 != 0) {
            i23 = c | '0';
        } else {
            i23 = c | (a9wpCYS2.ADIKda(oeH2scV0n5) ? ' ' : (char) 16);
        }
        int i86 = i23;
        int i87 = i7 & 4194304;
        if (i87 != 0) {
            i24 = i86 | 384;
        } else {
            i24 = i86 | (a9wpCYS2.pCMOplmOO(z6) ? 256 : 128);
        }
        int i88 = i7 & 8388608;
        if (i88 != 0) {
            i25 = i24 | 3072;
        } else {
            i25 = i24 | (a9wpCYS2.ADIKda(oeH2scV0n6) ? 2048 : 1024);
        }
        int i89 = i7 & 16777216;
        if (i89 != 0) {
            i26 = i25 | 24576;
        } else {
            i26 = i25 | (a9wpCYS2.pCMOplmOO(z7) ? 16384 : 8192);
        }
        int i90 = i7 & 33554432;
        if (i90 != 0) {
            i27 = i26 | 196608;
        } else {
            i27 = i26 | (a9wpCYS2.ADIKda(oeH2scV0n7) ? 131072 : 65536);
        }
        int i91 = i7 & 67108864;
        if (i91 != 0) {
            i28 = i27 | 1572864;
        } else {
            i28 = i27 | (a9wpCYS2.pCMOplmOO(z8) ? 1048576 : 524288);
        }
        int i92 = i7 & 134217728;
        if (i92 != 0) {
            i29 = i28 | 12582912;
        } else {
            i29 = i28 | (a9wpCYS2.ADIKda(oeH2scV0n8) ? 8388608 : 4194304);
        }
        int i93 = i7 & 268435456;
        if (i93 != 0) {
            i30 = i29 | 100663296;
        } else {
            i30 = i29 | (a9wpCYS2.ADIKda(oeH2scV0n9) ? 67108864 : 33554432);
        }
        int i94 = i7 & 536870912;
        if (i94 != 0) {
            i31 = i30 | 805306368;
        } else {
            i31 = i30 | (a9wpCYS2.pCMOplmOO(z9) ? 536870912 : 268435456);
        }
        int i95 = i7 & 1073741824;
        char c2 = i95 != 0 ? (char) 6 : a9wpCYS2.ADIKda(list3) ? (char) 4 : (char) 2;
        int i96 = Ads_i8 & 1;
        if (i96 != 0) {
            i32 = c2 | '0';
        } else {
            i32 = c2 | (a9wpCYS2.ADIKda(list4) ? ' ' : (char) 16);
        }
        int i97 = i32;
        int i98 = Ads_i8 & 2;
        if (i98 != 0) {
            i33 = i97 | 384;
        } else {
            i33 = i97 | (a9wpCYS2.ADIKda(dlg4i3) ? 256 : 128);
        }
        int i99 = Ads_i8 & 4;
        if (i99 != 0) {
            i34 = i33 | 3072;
        } else {
            i34 = i33 | (a9wpCYS2.ADIKda(list5) ? 2048 : 1024);
        }
        int i100 = Ads_i8 & 8;
        if (i100 != 0) {
            i35 = i34 | 24576;
        } else {
            i35 = i34 | (a9wpCYS2.ADIKda(dlg4i4) ? 16384 : 8192);
        }
        int i101 = Ads_i8 & 16;
        if (i101 != 0) {
            i36 = i35 | 196608;
        } else {
            i36 = i35 | (a9wpCYS2.HFMOOd6dn(str7) ? 131072 : 65536);
        }
        int i102 = Ads_i8 & 32;
        if (i102 != 0) {
            i37 = i36 | 1572864;
        } else {
            i37 = i36 | (a9wpCYS2.ADIKda(oeH2scV0n10) ? 1048576 : 524288);
        }
        int i103 = Ads_i8 & 64;
        if (i103 != 0) {
            i38 = i37 | 12582912;
        } else {
            i38 = i37 | (a9wpCYS2.ADIKda(oeH2scV0n11) ? 8388608 : 4194304);
        }
        int i104 = Ads_i8 & Token.CATCH;
        if (i104 != 0) {
            i40 = i38 | 100663296;
            i39 = i104;
        } else {
            i39 = i104;
            i40 = i38 | (a9wpCYS2.ADIKda(oeH2scV0n12) ? 67108864 : 33554432);
        }
        int i105 = Ads_i8 & 256;
        if (i105 != 0) {
            i42 = i40 | 805306368;
            i41 = i105;
        } else {
            i41 = i105;
            i42 = i40 | (a9wpCYS2.ADIKda(oeH2scV0n13) ? 536870912 : 268435456);
        }
        int i106 = Ads_i8 & 512;
        if (i106 != 0) {
            i44 = i5 | 6;
            i43 = i106;
        } else {
            i43 = i106;
            i44 = i5 | (a9wpCYS2.ADIKda(oeH2scV0n14) ? 4 : 2);
        }
        int i107 = Ads_i8 & 1024;
        if (i107 != 0) {
            i46 = i44 | 48;
            i45 = i107;
        } else {
            i45 = i107;
            i46 = i44 | (a9wpCYS2.HFMOOd6dn(str8) ? 32 : 16);
        }
        int i108 = i46;
        int i109 = Ads_i8 & 2048;
        if (i109 != 0) {
            i47 = i108 | 384;
        } else {
            i47 = i108 | (a9wpCYS2.pCMOplmOO(z10) ? 256 : 128);
        }
        int i110 = Ads_i8 & 4096;
        if (i110 != 0) {
            i49 = i47 | 3072;
            i48 = i110;
        } else {
            i48 = i110;
            i49 = i47 | (a9wpCYS2.UgSSdblux(j) ? 2048 : 1024);
        }
        int i111 = Ads_i8 & 8192;
        if (i111 != 0) {
            i50 = i49 | 24576;
        } else {
            i50 = i49 | (a9wpCYS2.ADIKda(dlg4i5) ? 16384 : 8192);
        }
        int i112 = Ads_i8 & 16384;
        if (i112 != 0) {
            UI_i52 = i50 | 196608;
            DataModel_i51 = i112;
        } else {
            DataModel_i51 = i112;
            UI_i52 = i50 | (a9wpCYS2.pCMOplmOO(z11) ? 131072 : 65536);
        }
        int i113 = Ads_i8 & 32768;
        if (i113 != 0) {
            i53 = UI_i52 | 1572864;
        } else {
            i53 = UI_i52 | (a9wpCYS2.ADIKda(oeH2scV0n15) ? 1048576 : 524288);
        }
        int i114 = Ads_i8 & Parser.ARGC_LIMIT;
        if (i114 != 0) {
            i54 = i53 | 12582912;
        } else {
            i54 = i53 | (a9wpCYS2.pCMOplmOO(z12) ? 8388608 : 4194304);
        }
        int i115 = Ads_i8 & 131072;
        if (i115 != 0) {
            i54 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            i54 |= a9wpCYS2.ADIKda(oeH2scV0n16) ? 67108864 : 33554432;
        }
        int i116 = Ads_i8 & 262144;
        if (i116 != 0) {
            i55 = i54 | 805306368;
        } else {
            i55 = i54 | (a9wpCYS2.l844Z(gQXct == null ? -1 : gQXct.ordinal()) ? 536870912 : 268435456);
        }
        int i117 = Ads_i8 & 524288;
        if (i117 != 0) {
            i57 = i6 | 6;
            i56 = i117;
        } else if ((i6 & 6) == 0) {
            i56 = i117;
            i57 = i6 | (a9wpCYS2.ADIKda(dlg4i6) ? 4 : 2);
        } else {
            i56 = i117;
            i57 = i6;
        }
        int i118 = Ads_i8 & 1048576;
        if (i118 != 0) {
            i57 |= 48;
        } else if ((i6 & 48) == 0) {
            i57 |= a9wpCYS2.ADIKda(oeH2scV0n17) ? 32 : 16;
        }
        int i119 = i57;
        int i120 = Ads_i8 & 2097152;
        if (i120 != 0) {
            i58 = i119 | 384;
        } else {
            int i121 = i119;
            if ((i6 & 384) == 0) {
                if (a9wpCYS2.ADIKda(oeH2scV0n18)) {
                    i75 = 256;
                }
                i121 |= i75;
            }
            i58 = i121;
        }
        int i122 = Ads_i8 & 4194304;
        if (i122 != 0) {
            i60 = i58 | 3072;
            i59 = i111;
        } else {
            int i123 = i58;
            i59 = i111;
            if ((i6 & 3072) == 0) {
                i60 = i123 | (a9wpCYS2.UgSSdblux(j2) ? 2048 : 1024);
            } else {
                i60 = i123;
            }
        }
        int i124 = Ads_i8 & 8388608;
        if (i124 != 0) {
            i61 = i60 | 24576;
        } else {
            i61 = i60;
            if ((i6 & 24576) == 0) {
                i61 |= a9wpCYS2.l844Z(i2) ? 16384 : 8192;
                i62 = Ads_i8 & 16777216;
                if (i62 == 0) {
                    i61 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (a9wpCYS2.pCMOplmOO(z13)) {
                        i70 = 131072;
                    }
                    i61 |= i70;
                }
                i63 = Ads_i8 & 33554432;
                if (i63 == 0) {
                    i61 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    i61 |= a9wpCYS2.ADIKda(gDlMcAC) ? 1048576 : 524288;
                }
                i64 = Ads_i8 & 67108864;
                if (i64 == 0) {
                    i61 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    i61 |= a9wpCYS2.pCMOplmOO(z14) ? 8388608 : 4194304;
                }
                i65 = i61 | 100663296;
                int i125 = 0;
                if (!a9wpCYS2.EdgpIq(i12 & 1, ((i12 & 306783235) != 306783234 && (i22 & 306783379) == 306783378 && (i31 & 306783379) == 306783378 && (i42 & 306783379) == 306783378 && (i55 & 306783379) == 306783378 && (i65 & 38347923) == 38347922) ? false : true)) {
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (i69 != 0) {
                        Object NypfFTf = a9wpCYS2.NypfFTf();
                        if (NypfFTf == ss1Var) {
                            NypfFTf = new oDr12(i125);
                            a9wpCYS2.IlzY9q(NypfFTf);
                        }
                        oeH2scV0n36 = (OeH2scV0n) NypfFTf;
                    } else {
                        oeH2scV0n36 = oeH2scV0n19;
                    }
                    if (i71 != 0) {
                        str10 = null;
                    }
                    String str19 = i11 != 0 ? "" : str5;
                    if (i13 != 0) {
                        Object NypfFTf2 = a9wpCYS2.NypfFTf();
                        if (NypfFTf2 == ss1Var) {
                            NypfFTf2 = new tSurZN(29);
                            a9wpCYS2.IlzY9q(NypfFTf2);
                        }
                        dlg4i13 = (dLG4I) NypfFTf2;
                    } else {
                        dlg4i13 = dlg4i;
                    }
                    final int i126 = i74 != 0 ? 0 : i;
                    if (i78 != 0) {
                        Object NypfFTf3 = a9wpCYS2.NypfFTf();
                        if (NypfFTf3 == ss1Var) {
                            NypfFTf3 = new efpfma(0);
                            a9wpCYS2.IlzY9q(NypfFTf3);
                        }
                        dlg4i14 = (dLG4I) NypfFTf3;
                    } else {
                        dlg4i14 = dlg4i2;
                    }
                    boolean z37 = i79 != 0 ? true : Ads_z;
                    boolean z38 = i80 != 0 ? false : z2;
                    boolean z39 = i81 != 0 ? true : z3;
                    final dLG4I dlg4i22 = dlg4i14;
                    if (i82 != 0) {
                        Object NypfFTf4 = a9wpCYS2.NypfFTf();
                        if (NypfFTf4 == ss1Var) {
                            z29 = z37;
                            NypfFTf4 = new oDr12(10);
                            a9wpCYS2.IlzY9q(NypfFTf4);
                        } else {
                            z29 = z37;
                        }
                        oeH2scV0n37 = (OeH2scV0n) NypfFTf4;
                    } else {
                        z29 = z37;
                        oeH2scV0n37 = oeH2scV0n4;
                    }
                    boolean z40 = i83 != 0 ? false : Ads_z4;
                    boolean z41 = i84 != 0 ? true : z5;
                    final OeH2scV0n oeH2scV0n65 = oeH2scV0n37;
                    if (i85 != 0) {
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (NypfFTf5 == ss1Var) {
                            z30 = z40;
                            NypfFTf5 = new oDr12(11);
                            a9wpCYS2.IlzY9q(NypfFTf5);
                        } else {
                            z30 = z40;
                        }
                        oeH2scV0n38 = (OeH2scV0n) NypfFTf5;
                    } else {
                        z30 = z40;
                        oeH2scV0n38 = oeH2scV0n5;
                    }
                    boolean MediaCodec_z42 = i87 != 0 ? false : z6;
                    final OeH2scV0n oeH2scV0n66 = oeH2scV0n38;
                    if (i88 != 0) {
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (NypfFTf6 == ss1Var) {
                            z31 = MediaCodec_z42;
                            NypfFTf6 = new oDr12(12);
                            a9wpCYS2.IlzY9q(NypfFTf6);
                        } else {
                            z31 = MediaCodec_z42;
                        }
                        oeH2scV0n39 = (OeH2scV0n) NypfFTf6;
                    } else {
                        z31 = MediaCodec_z42;
                        oeH2scV0n39 = oeH2scV0n6;
                    }
                    boolean z43 = i89 != 0 ? false : z7;
                    final OeH2scV0n oeH2scV0n67 = oeH2scV0n39;
                    if (i90 != 0) {
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (NypfFTf7 == ss1Var) {
                            MediaCodec_z32 = z43;
                            NypfFTf7 = new oDr12(13);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        } else {
                            MediaCodec_z32 = z43;
                        }
                        oeH2scV0n40 = (OeH2scV0n) NypfFTf7;
                    } else {
                        MediaCodec_z32 = z43;
                        oeH2scV0n40 = oeH2scV0n7;
                    }
                    boolean z44 = i91 != 0 ? false : z8;
                    OeH2scV0n oeH2scV0n68 = i92 != 0 ? null : oeH2scV0n8;
                    OeH2scV0n oeH2scV0n69 = i93 != 0 ? null : oeH2scV0n9;
                    boolean z45 = i94 != 0 ? false : z9;
                    iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                    List list9 = i95 != 0 ? isrlw8zyg : list3;
                    List list10 = i96 != 0 ? isrlw8zyg : list4;
                    final OeH2scV0n oeH2scV0n70 = oeH2scV0n40;
                    if (i98 != 0) {
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (NypfFTf8 == ss1Var) {
                            z33 = z44;
                            NypfFTf8 = new efpfma(1);
                            a9wpCYS2.IlzY9q(NypfFTf8);
                        } else {
                            z33 = z44;
                        }
                        dlg4i15 = (dLG4I) NypfFTf8;
                    } else {
                        z33 = z44;
                        dlg4i15 = dlg4i3;
                    }
                    List list11 = i99 != 0 ? isrlw8zyg : list5;
                    final dLG4I dlg4i23 = dlg4i15;
                    if (i100 != 0) {
                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                        if (NypfFTf9 == ss1Var) {
                            NypfFTf9 = new efpfma(2);
                            a9wpCYS2.IlzY9q(NypfFTf9);
                        }
                        dlg4i16 = (dLG4I) NypfFTf9;
                    } else {
                        dlg4i16 = dlg4i4;
                    }
                    final String str20 = i101 != 0 ? null : str7;
                    if (i102 != 0) {
                        Object NypfFTf10 = a9wpCYS2.NypfFTf();
                        if (NypfFTf10 == ss1Var) {
                            oeH2scV0n41 = oeH2scV0n36;
                            NypfFTf10 = new oDr12(14);
                            a9wpCYS2.IlzY9q(NypfFTf10);
                        } else {
                            oeH2scV0n41 = oeH2scV0n36;
                        }
                        oeH2scV0n42 = (OeH2scV0n) NypfFTf10;
                    } else {
                        oeH2scV0n41 = oeH2scV0n36;
                        oeH2scV0n42 = oeH2scV0n10;
                    }
                    if (i103 != 0) {
                        Object NypfFTf11 = a9wpCYS2.NypfFTf();
                        if (NypfFTf11 == ss1Var) {
                            oeH2scV0n43 = oeH2scV0n42;
                            NypfFTf11 = new oDr12(1);
                            a9wpCYS2.IlzY9q(NypfFTf11);
                        } else {
                            oeH2scV0n43 = oeH2scV0n42;
                        }
                        oeH2scV0n44 = (OeH2scV0n) NypfFTf11;
                    } else {
                        oeH2scV0n43 = oeH2scV0n42;
                        oeH2scV0n44 = oeH2scV0n11;
                    }
                    if (i39 != 0) {
                        Object NypfFTf12 = a9wpCYS2.NypfFTf();
                        if (NypfFTf12 == ss1Var) {
                            oeH2scV0n45 = oeH2scV0n44;
                            NypfFTf12 = new oDr12(2);
                            a9wpCYS2.IlzY9q(NypfFTf12);
                        } else {
                            oeH2scV0n45 = oeH2scV0n44;
                        }
                        oeH2scV0n46 = (OeH2scV0n) NypfFTf12;
                    } else {
                        oeH2scV0n45 = oeH2scV0n44;
                        oeH2scV0n46 = oeH2scV0n12;
                    }
                    if (i41 != 0) {
                        Object NypfFTf13 = a9wpCYS2.NypfFTf();
                        if (NypfFTf13 == ss1Var) {
                            oeH2scV0n47 = oeH2scV0n46;
                            NypfFTf13 = new oDr12(3);
                            a9wpCYS2.IlzY9q(NypfFTf13);
                        } else {
                            oeH2scV0n47 = oeH2scV0n46;
                        }
                        oeH2scV0n48 = (OeH2scV0n) NypfFTf13;
                    } else {
                        oeH2scV0n47 = oeH2scV0n46;
                        oeH2scV0n48 = oeH2scV0n13;
                    }
                    if (i43 != 0) {
                        Object NypfFTf14 = a9wpCYS2.NypfFTf();
                        if (NypfFTf14 == ss1Var) {
                            oeH2scV0n49 = oeH2scV0n48;
                            NypfFTf14 = new oDr12(4);
                            a9wpCYS2.IlzY9q(NypfFTf14);
                        } else {
                            oeH2scV0n49 = oeH2scV0n48;
                        }
                        oeH2scV0n50 = (OeH2scV0n) NypfFTf14;
                    } else {
                        oeH2scV0n49 = oeH2scV0n48;
                        oeH2scV0n50 = oeH2scV0n14;
                    }
                    String str21 = i45 != 0 ? null : str8;
                    boolean z46 = i109 != 0 ? false : z10;
                    if (i48 != 0) {
                        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                        j5 = XcKdE5p6S.rDKpR1;
                    } else {
                        j5 = j;
                    }
                    final OeH2scV0n oeH2scV0n71 = oeH2scV0n50;
                    if (i59 != 0) {
                        Object NypfFTf15 = a9wpCYS2.NypfFTf();
                        if (NypfFTf15 == ss1Var) {
                            str15 = str21;
                            NypfFTf15 = new tSurZN(27);
                            a9wpCYS2.IlzY9q(NypfFTf15);
                        } else {
                            str15 = str21;
                        }
                        dlg4i17 = (dLG4I) NypfFTf15;
                    } else {
                        str15 = str21;
                        dlg4i17 = dlg4i5;
                    }
                    boolean z47 = DataModel_i51 != 0 ? false : z11;
                    final dLG4I dlg4i24 = dlg4i17;
                    if (i113 != 0) {
                        Object NypfFTf16 = a9wpCYS2.NypfFTf();
                        if (NypfFTf16 == ss1Var) {
                            z34 = z47;
                            NypfFTf16 = new oDr12(5);
                            a9wpCYS2.IlzY9q(NypfFTf16);
                        } else {
                            z34 = z47;
                        }
                        oeH2scV0n51 = (OeH2scV0n) NypfFTf16;
                    } else {
                        z34 = z47;
                        oeH2scV0n51 = oeH2scV0n15;
                    }
                    boolean z48 = i114 != 0 ? false : z12;
                    if (i115 != 0) {
                        Object NypfFTf17 = a9wpCYS2.NypfFTf();
                        if (NypfFTf17 == ss1Var) {
                            oeH2scV0n52 = oeH2scV0n51;
                            NypfFTf17 = new oDr12(6);
                            a9wpCYS2.IlzY9q(NypfFTf17);
                        } else {
                            oeH2scV0n52 = oeH2scV0n51;
                        }
                        oeH2scV0n53 = (OeH2scV0n) NypfFTf17;
                    } else {
                        oeH2scV0n52 = oeH2scV0n51;
                        oeH2scV0n53 = oeH2scV0n16;
                    }
                    final GQXct gQXct4 = i116 != 0 ? GQXct.AAWjF6fH : gQXct;
                    if (i56 != 0) {
                        Object NypfFTf18 = a9wpCYS2.NypfFTf();
                        if (NypfFTf18 == ss1Var) {
                            oeH2scV0n54 = oeH2scV0n53;
                            NypfFTf18 = new tSurZN(28);
                            a9wpCYS2.IlzY9q(NypfFTf18);
                        } else {
                            oeH2scV0n54 = oeH2scV0n53;
                        }
                        dLG4I dlg4i25 = (dLG4I) NypfFTf18;
                        oeH2scV0n55 = oeH2scV0n41;
                        dlg4i18 = dlg4i25;
                    } else {
                        oeH2scV0n54 = oeH2scV0n53;
                        oeH2scV0n55 = oeH2scV0n41;
                        dlg4i18 = dlg4i6;
                    }
                    if (i118 != 0) {
                        Object NypfFTf19 = a9wpCYS2.NypfFTf();
                        if (NypfFTf19 == ss1Var) {
                            oeH2scV0n56 = oeH2scV0n55;
                            NypfFTf19 = new oDr12(7);
                            a9wpCYS2.IlzY9q(NypfFTf19);
                        } else {
                            oeH2scV0n56 = oeH2scV0n55;
                        }
                        oeH2scV0n57 = (OeH2scV0n) NypfFTf19;
                    } else {
                        oeH2scV0n56 = oeH2scV0n55;
                        oeH2scV0n57 = oeH2scV0n17;
                    }
                    if (i120 != 0) {
                        Object NypfFTf20 = a9wpCYS2.NypfFTf();
                        if (NypfFTf20 == ss1Var) {
                            NypfFTf20 = new oDr12(8);
                            a9wpCYS2.IlzY9q(NypfFTf20);
                        }
                        boolean z49 = z46;
                        oeH2scV0n34 = (OeH2scV0n) NypfFTf20;
                        z35 = z49;
                    } else {
                        z35 = z46;
                        oeH2scV0n34 = oeH2scV0n18;
                    }
                    if (i122 != 0) {
                        j7 = 0;
                        j6 = j5;
                    } else {
                        j6 = j5;
                        j7 = j2;
                    }
                    final int i127 = i124 != 0 ? 30 : i2;
                    boolean z50 = i62 != 0 ? false : z13;
                    final GDlMcAC gDlMcAC3 = i63 != 0 ? EffectDef_Vc02bE4.f6rOkeW : gDlMcAC;
                    boolean z51 = i64 != 0 ? false : z14;
                    final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.whjgU());
                    final boolean z52 = z35;
                    Object NypfFTf21 = a9wpCYS2.NypfFTf();
                    if (NypfFTf21 == ss1Var) {
                        NypfFTf21 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS2.IlzY9q(NypfFTf21);
                    }
                    final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf21;
                    Object NypfFTf22 = a9wpCYS2.NypfFTf();
                    if (NypfFTf22 == ss1Var) {
                        NypfFTf22 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS2.IlzY9q(NypfFTf22);
                    }
                    final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf22;
                    if (!l844Z(bcoboemnl2) || str3 == null) {
                        a9wpCYS2.rinpGNjq6(-414107521);
                    } else {
                        a9wpCYS2.rinpGNjq6(-1952673054);
                        String str22 = str4 != null ? str4 : "";
                        Object NypfFTf23 = a9wpCYS2.NypfFTf();
                        if (NypfFTf23 == ss1Var) {
                            NypfFTf23 = new EIp4PDjR(bcoboemnl2, 9);
                            a9wpCYS2.IlzY9q(NypfFTf23);
                        }
                        OeH2scV0n oeH2scV0n72 = (OeH2scV0n) NypfFTf23;
                        boolean z53 = (i22 & 14) == 4;
                        Object NypfFTf24 = a9wpCYS2.NypfFTf();
                        if (z53 || NypfFTf24 == ss1Var) {
                            NypfFTf24 = new O3UM30(dlg4i13, bcoboemnl2, 1);
                            a9wpCYS2.IlzY9q(NypfFTf24);
                        }
                        ETXmI(str22, str19, oeH2scV0n72, (dLG4I) NypfFTf24, a9wpCYS2, ((i12 >> 24) & Token.DOT) | 384);
                    }
                    a9wpCYS2.O6GpiiET();
                    final PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-954400104, new PoseTrack_HJB2i4(14, bcoboemnl, list11, dlg4i16), a9wpCYS2);
                    final boolean z54 = MediaCodec_z32;
                    final String str23 = str15;
                    final List list12 = list11;
                    final OeH2scV0n oeH2scV0n73 = oeH2scV0n68;
                    final OeH2scV0n oeH2scV0n74 = oeH2scV0n69;
                    final boolean z55 = z48;
                    final boolean z56 = z50;
                    final boolean z57 = z51;
                    final boolean z58 = z31;
                    final long j10 = j6;
                    GDlMcAC gDlMcAC4 = new GDlMcAC() { // from class: GZcuuyw
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:104:0x044e  */
                        /* JADX WARN: Removed duplicated region for block: B:114:0x04a3  */
                        /* JADX WARN: Removed duplicated region for block: B:127:0x04ec  */
                        /* JADX WARN: Removed duplicated region for block: B:130:0x0497  */
                        /* JADX WARN: Removed duplicated region for block: B:132:0x0420  */
                        /* JADX WARN: Removed duplicated region for block: B:134:0x03e2  */
                        /* JADX WARN: Removed duplicated region for block: B:136:0x03a4  */
                        /* JADX WARN: Removed duplicated region for block: B:138:0x035c  */
                        /* JADX WARN: Removed duplicated region for block: B:141:0x033f  */
                        /* JADX WARN: Removed duplicated region for block: B:145:0x0232  */
                        /* JADX WARN: Removed duplicated region for block: B:155:0x01ce  */
                        /* JADX WARN: Removed duplicated region for block: B:167:0x01b5  */
                        /* JADX WARN: Removed duplicated region for block: B:172:0x00bd  */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x0163  */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x01c2  */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x0224  */
                        /* JADX WARN: Removed duplicated region for block: B:68:0x02f2  */
                        /* JADX WARN: Removed duplicated region for block: B:79:0x0359  */
                        /* JADX WARN: Removed duplicated region for block: B:86:0x03a1  */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x03df  */
                        /* JADX WARN: Removed duplicated region for block: B:98:0x041d  */
                        /* JADX WARN: Type inference failed for: r14v2 */
                        /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r14v7 */
                        @Override // defpackage.GDlMcAC
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object whjgU(Object obj, Object obj2, Object obj3) {
                            boolean z59;
                            clnTCv2M clntcv2m2;
                            ss1 ss1Var2;
                            int i128;
                            final ?? r14;
                            boolean HFMOOd6dn2;
                            ss1 ss1Var3;
                            boolean UI_z60;
                            OeH2scV0n oeH2scV0n75;
                            boolean z61;
                            ss1 ss1Var4;
                            OeH2scV0n oeH2scV0n76;
                            final OeH2scV0n oeH2scV0n77;
                            final OeH2scV0n oeH2scV0n78;
                            Object obj4;
                            OeH2scV0n oeH2scV0n79;
                            final OeH2scV0n oeH2scV0n80;
                            final OeH2scV0n oeH2scV0n81;
                            Object obj5;
                            OeH2scV0n oeH2scV0n82;
                            OeH2scV0n oeH2scV0n83;
                            OeH2scV0n oeH2scV0n84;
                            boolean z62;
                            OeH2scV0n oeH2scV0n85;
                            boolean HFMOOd6dn3;
                            final OeH2scV0n oeH2scV0n86;
                            Object obj6;
                            final OeH2scV0n oeH2scV0n87;
                            boolean HFMOOd6dn4;
                            boolean HFMOOd6dn5;
                            boolean HFMOOd6dn6;
                            boolean z63;
                            boolean z64;
                            OeH2scV0n oeH2scV0n88;
                            Object obj7;
                            final OeH2scV0n oeH2scV0n89;
                            boolean z65;
                            Object obj8;
                            final OeH2scV0n oeH2scV0n90;
                            Object obj9;
                            final OeH2scV0n oeH2scV0n91 = (OeH2scV0n) obj;
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            oeH2scV0n91.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= a9wpCYS3.ADIKda(oeH2scV0n91) ? 4 : 2;
                            }
                            int i129 = intValue;
                            if (a9wpCYS3.EdgpIq(i129 & 1, (i129 & 19) != 18)) {
                                boolean z66 = z56;
                                clnTCv2M clntcv2m3 = clntcv2m;
                                ss1 ss1Var5 = FIgRr.f6rOkeW;
                                if (!z66 && !z57) {
                                    z59 = false;
                                    clntcv2m2 = clntcv2m3;
                                    i128 = 963830424;
                                    ss1Var2 = ss1Var5;
                                } else if (i126 > 1 || str4 == null) {
                                    z59 = false;
                                    clntcv2m2 = clntcv2m3;
                                    ss1Var2 = ss1Var5;
                                    i128 = 963830424;
                                } else {
                                    a9wpCYS3.rinpGNjq6(976778349);
                                    PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-531503713, new PoseTrack_Gn777sNFu(16, clntcv2m3), a9wpCYS3);
                                    boolean z67 = (i129 & 14) == 4;
                                    Object NypfFTf25 = a9wpCYS3.NypfFTf();
                                    Object obj10 = NypfFTf25;
                                    if (z67 || NypfFTf25 == ss1Var5) {
                                        CUr4r cUr4r = new CUr4r(18, oeH2scV0n91, bcoboemnl2);
                                        a9wpCYS3.IlzY9q(cUr4r);
                                        obj10 = cUr4r;
                                    }
                                    clntcv2m2 = clntcv2m3;
                                    ss1Var2 = ss1Var5;
                                    r14 = 0;
                                    bXf5na.whjgU(ABtCvv2, (OeH2scV0n) obj10, null, EffectDef_Vc02bE4.ezDzCv6, null, false, null, null, a9wpCYS3, 3078, 500);
                                    a9wpCYS3.VqSO4Lt(r14);
                                    int i130 = i129 & 14;
                                    boolean z68 = i130 != 4 ? true : r14;
                                    dLG4I dlg4i26 = dlg4i24;
                                    HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(dlg4i26) | z68;
                                    Object NypfFTf26 = a9wpCYS3.NypfFTf();
                                    ss1Var3 = ss1Var2;
                                    Object obj11 = NypfFTf26;
                                    if (!HFMOOd6dn2 || NypfFTf26 == ss1Var3) {
                                        MediaCodec_HyCS97 hyCS97 = new MediaCodec_HyCS97(oeH2scV0n91, 25, dlg4i26);
                                        a9wpCYS3.IlzY9q(hyCS97);
                                        obj11 = hyCS97;
                                    }
                                    Timeline_vOY1MgJ.ul9uLJUM(str23, z52, j10, (dLG4I) obj11, a9wpCYS3, 0);
                                    int i131 = 3;
                                    UI_z60 = z58;
                                    if (UI_z60 || z33) {
                                        oeH2scV0n75 = oeH2scV0n91;
                                        z61 = UI_z60;
                                        ss1Var4 = ss1Var3;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(977923551);
                                        PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(211381896, new PoseTrack_Gn777sNFu(26, clntcv2m2), a9wpCYS3);
                                        boolean z69 = i130 == 4 ? true : r14;
                                        final OeH2scV0n oeH2scV0n92 = oeH2scV0n70;
                                        boolean HFMOOd6dn7 = z69 | a9wpCYS3.HFMOOd6dn(oeH2scV0n92);
                                        Object NypfFTf27 = a9wpCYS3.NypfFTf();
                                        Object obj12 = NypfFTf27;
                                        if (HFMOOd6dn7 || NypfFTf27 == ss1Var3) {
                                            final int i132 = 8;
                                            OeH2scV0n oeH2scV0n93 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i133 = i132;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n94 = oeH2scV0n92;
                                                    OeH2scV0n oeH2scV0n95 = oeH2scV0n91;
                                                    switch (i133) {
                                                        case 0:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n95.f6rOkeW();
                                                            oeH2scV0n94.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n93);
                                            obj12 = oeH2scV0n93;
                                        }
                                        z61 = UI_z60;
                                        oeH2scV0n75 = oeH2scV0n91;
                                        ss1Var4 = ss1Var3;
                                        bXf5na.whjgU(ABtCvv3, (OeH2scV0n) obj12, null, EffectDef_ahYTF0COw.ABtCvv(-1859559067, new PoseTrack_McCPh7(i131, z54), a9wpCYS3), null, false, null, null, a9wpCYS3, 3078, 500);
                                    }
                                    a9wpCYS3.VqSO4Lt(r14);
                                    if (z61) {
                                        oeH2scV0n76 = oeH2scV0n75;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(979181500);
                                        PoseTrack_I5TUgJER ABtCvv4 = EffectDef_ahYTF0COw.ABtCvv(293536231, new PoseTrack_Gn777sNFu(27, clntcv2m2), a9wpCYS3);
                                        boolean z70 = i130 == 4 ? true : r14;
                                        final OeH2scV0n oeH2scV0n94 = oeH2scV0n67;
                                        boolean HFMOOd6dn8 = z70 | a9wpCYS3.HFMOOd6dn(oeH2scV0n94);
                                        Object NypfFTf28 = a9wpCYS3.NypfFTf();
                                        if (HFMOOd6dn8 || NypfFTf28 == ss1Var4) {
                                            final int i133 = 9;
                                            oeH2scV0n90 = oeH2scV0n75;
                                            OeH2scV0n oeH2scV0n95 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = i133;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n94;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n90;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n95);
                                            obj9 = oeH2scV0n95;
                                        } else {
                                            oeH2scV0n90 = oeH2scV0n75;
                                            obj9 = NypfFTf28;
                                        }
                                        oeH2scV0n76 = oeH2scV0n90;
                                        bXf5na.whjgU(ABtCvv4, (OeH2scV0n) obj9, null, EffectDef_Vc02bE4.ul9uLJUM, null, false, null, null, a9wpCYS3, 3078, 500);
                                    }
                                    a9wpCYS3.VqSO4Lt(r14);
                                    oeH2scV0n77 = oeH2scV0n73;
                                    if (oeH2scV0n77 != null) {
                                        a9wpCYS3.rinpGNjq6(980179606);
                                        a9wpCYS3.VqSO4Lt(r14);
                                        oeH2scV0n79 = oeH2scV0n76;
                                    } else {
                                        a9wpCYS3.rinpGNjq6(980179607);
                                        PoseTrack_I5TUgJER ABtCvv5 = EffectDef_ahYTF0COw.ABtCvv(-2110495993, new PoseTrack_Gn777sNFu(28, clntcv2m2), a9wpCYS3);
                                        boolean HFMOOd6dn9 = (i130 == 4 ? true : r14) | a9wpCYS3.HFMOOd6dn(oeH2scV0n77);
                                        Object NypfFTf29 = a9wpCYS3.NypfFTf();
                                        if (HFMOOd6dn9 || NypfFTf29 == ss1Var4) {
                                            final int i134 = 10;
                                            oeH2scV0n78 = oeH2scV0n76;
                                            OeH2scV0n oeH2scV0n96 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = i134;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n77;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n78;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n96);
                                            obj4 = oeH2scV0n96;
                                        } else {
                                            oeH2scV0n78 = oeH2scV0n76;
                                            obj4 = NypfFTf29;
                                        }
                                        oeH2scV0n79 = oeH2scV0n78;
                                        bXf5na.whjgU(ABtCvv5, (OeH2scV0n) obj4, null, EffectDef_Vc02bE4.l844Z, null, false, null, null, a9wpCYS3, 3078, 500);
                                        a9wpCYS3.VqSO4Lt(r14);
                                    }
                                    int i135 = 17;
                                    oeH2scV0n80 = oeH2scV0n74;
                                    if (oeH2scV0n80 != null) {
                                        a9wpCYS3.rinpGNjq6(980854290);
                                        a9wpCYS3.VqSO4Lt(r14);
                                        oeH2scV0n82 = oeH2scV0n80;
                                        oeH2scV0n83 = oeH2scV0n79;
                                    } else {
                                        a9wpCYS3.rinpGNjq6(980854291);
                                        PoseTrack_I5TUgJER ABtCvv6 = EffectDef_ahYTF0COw.ABtCvv(-1076743696, new PoseTrack_Gn777sNFu(i135, clntcv2m2), a9wpCYS3);
                                        boolean HFMOOd6dn10 = (i130 == 4 ? true : r14) | a9wpCYS3.HFMOOd6dn(oeH2scV0n80);
                                        Object NypfFTf30 = a9wpCYS3.NypfFTf();
                                        if (HFMOOd6dn10 || NypfFTf30 == ss1Var4) {
                                            oeH2scV0n81 = oeH2scV0n79;
                                            OeH2scV0n oeH2scV0n97 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = r14;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n80;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n81;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n97);
                                            obj5 = oeH2scV0n97;
                                        } else {
                                            oeH2scV0n81 = oeH2scV0n79;
                                            obj5 = NypfFTf30;
                                        }
                                        oeH2scV0n82 = oeH2scV0n80;
                                        oeH2scV0n83 = oeH2scV0n81;
                                        bXf5na.whjgU(ABtCvv6, (OeH2scV0n) obj5, null, EffectDef_Vc02bE4.UgSSdblux, null, false, null, null, a9wpCYS3, 3078, 500);
                                        a9wpCYS3.VqSO4Lt(r14);
                                    }
                                    if (str20 == null && oeH2scV0n82 == null) {
                                        a9wpCYS3.rinpGNjq6(981577521);
                                        PoseTrack_I5TUgJER ABtCvv7 = EffectDef_ahYTF0COw.ABtCvv(375690566, new PoseTrack_Gn777sNFu(18, clntcv2m2), a9wpCYS3);
                                        boolean Ads_z71 = i130 == 4 ? true : r14;
                                        final OeH2scV0n oeH2scV0n98 = oeH2scV0n43;
                                        boolean HFMOOd6dn11 = Ads_z71 | a9wpCYS3.HFMOOd6dn(oeH2scV0n98);
                                        Object NypfFTf31 = a9wpCYS3.NypfFTf();
                                        if (HFMOOd6dn11 || NypfFTf31 == ss1Var4) {
                                            oeH2scV0n89 = oeH2scV0n83;
                                            z65 = true;
                                            final boolean z72 = true ? 1 : 0;
                                            OeH2scV0n oeH2scV0n99 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = z72;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n98;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n89;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n99);
                                            obj8 = oeH2scV0n99;
                                        } else {
                                            oeH2scV0n89 = oeH2scV0n83;
                                            z65 = true;
                                            obj8 = NypfFTf31;
                                        }
                                        z62 = z65;
                                        oeH2scV0n84 = oeH2scV0n89;
                                        bXf5na.whjgU(ABtCvv7, (OeH2scV0n) obj8, null, EffectDef_Vc02bE4.HFMOOd6dn, null, false, null, null, a9wpCYS3, 3078, 500);
                                    } else {
                                        oeH2scV0n84 = oeH2scV0n83;
                                        z62 = true;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    }
                                    a9wpCYS3.VqSO4Lt(r14);
                                    if (list12.isEmpty()) {
                                        a9wpCYS3.rinpGNjq6(982435446);
                                        PoseTrack_I5TUgJER ABtCvv8 = EffectDef_ahYTF0COw.ABtCvv(457844901, new PoseTrack_Gn777sNFu(19, clntcv2m2), a9wpCYS3);
                                        boolean z73 = i130 == 4 ? z62 : r14;
                                        Object NypfFTf32 = a9wpCYS3.NypfFTf();
                                        if (z73 || NypfFTf32 == ss1Var4) {
                                            oeH2scV0n88 = oeH2scV0n84;
                                            CUr4r cUr4r2 = new CUr4r(17, oeH2scV0n88, bcoboemnl);
                                            a9wpCYS3.IlzY9q(cUr4r2);
                                            obj7 = cUr4r2;
                                        } else {
                                            oeH2scV0n88 = oeH2scV0n84;
                                            obj7 = NypfFTf32;
                                        }
                                        oeH2scV0n85 = oeH2scV0n88;
                                        bXf5na.whjgU(ABtCvv8, (OeH2scV0n) obj7, null, EffectDef_Vc02bE4.pCMOplmOO, null, false, null, null, a9wpCYS3, 3078, 500);
                                    } else {
                                        oeH2scV0n85 = oeH2scV0n84;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    }
                                    a9wpCYS3.VqSO4Lt(r14);
                                    PoseTrack_I5TUgJER ABtCvv9 = EffectDef_ahYTF0COw.ABtCvv(1193656602, new PoseTrack_Gn777sNFu(20, clntcv2m2), a9wpCYS3);
                                    boolean z74 = i130 != 4 ? z62 : r14;
                                    final OeH2scV0n oeH2scV0n100 = oeH2scV0n45;
                                    HFMOOd6dn3 = z74 | a9wpCYS3.HFMOOd6dn(oeH2scV0n100);
                                    Object NypfFTf33 = a9wpCYS3.NypfFTf();
                                    if (!HFMOOd6dn3 || NypfFTf33 == ss1Var4) {
                                        oeH2scV0n86 = oeH2scV0n85;
                                        final int i136 = 2;
                                        OeH2scV0n oeH2scV0n101 = new OeH2scV0n() { // from class: tFxcv1
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i1332 = i136;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                OeH2scV0n oeH2scV0n942 = oeH2scV0n100;
                                                OeH2scV0n oeH2scV0n952 = oeH2scV0n86;
                                                switch (i1332) {
                                                    case 0:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 1:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 2:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 3:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 4:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 5:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 6:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 7:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 8:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 9:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    default:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS3.IlzY9q(oeH2scV0n101);
                                        obj6 = oeH2scV0n101;
                                    } else {
                                        oeH2scV0n86 = oeH2scV0n85;
                                        obj6 = NypfFTf33;
                                    }
                                    oeH2scV0n87 = oeH2scV0n86;
                                    bXf5na.whjgU(ABtCvv9, (OeH2scV0n) obj6, null, EffectDef_Vc02bE4.ADIKda, null, false, null, null, a9wpCYS3, 3078, 500);
                                    PoseTrack_I5TUgJER ABtCvv10 = EffectDef_ahYTF0COw.ABtCvv(233068355, new PoseTrack_Gn777sNFu(21, clntcv2m2), a9wpCYS3);
                                    boolean z75 = i130 != 4 ? z62 : false;
                                    final OeH2scV0n oeH2scV0n102 = oeH2scV0n47;
                                    HFMOOd6dn4 = z75 | a9wpCYS3.HFMOOd6dn(oeH2scV0n102);
                                    Object NypfFTf34 = a9wpCYS3.NypfFTf();
                                    Object obj13 = NypfFTf34;
                                    if (!HFMOOd6dn4 || NypfFTf34 == ss1Var4) {
                                        final int i137 = 3;
                                        OeH2scV0n oeH2scV0n103 = new OeH2scV0n() { // from class: tFxcv1
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i1332 = i137;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                OeH2scV0n oeH2scV0n942 = oeH2scV0n102;
                                                OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                                switch (i1332) {
                                                    case 0:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 1:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 2:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 3:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 4:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 5:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 6:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 7:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 8:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 9:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    default:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS3.IlzY9q(oeH2scV0n103);
                                        obj13 = oeH2scV0n103;
                                    }
                                    bXf5na.whjgU(ABtCvv10, (OeH2scV0n) obj13, null, EffectDef_Vc02bE4.AAWjF6fH, null, false, null, null, a9wpCYS3, 3078, 500);
                                    PoseTrack_I5TUgJER ABtCvv11 = EffectDef_ahYTF0COw.ABtCvv(315222690, new PoseTrack_Gn777sNFu(22, clntcv2m2), a9wpCYS3);
                                    boolean z76 = i130 != 4 ? z62 : false;
                                    final OeH2scV0n oeH2scV0n104 = oeH2scV0n49;
                                    HFMOOd6dn5 = z76 | a9wpCYS3.HFMOOd6dn(oeH2scV0n104);
                                    Object NypfFTf35 = a9wpCYS3.NypfFTf();
                                    Object obj14 = NypfFTf35;
                                    if (!HFMOOd6dn5 || NypfFTf35 == ss1Var4) {
                                        final int i138 = 4;
                                        OeH2scV0n oeH2scV0n105 = new OeH2scV0n() { // from class: tFxcv1
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i1332 = i138;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                OeH2scV0n oeH2scV0n942 = oeH2scV0n104;
                                                OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                                switch (i1332) {
                                                    case 0:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 1:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 2:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 3:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 4:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 5:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 6:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 7:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 8:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 9:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    default:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS3.IlzY9q(oeH2scV0n105);
                                        obj14 = oeH2scV0n105;
                                    }
                                    bXf5na.whjgU(ABtCvv11, (OeH2scV0n) obj14, null, EffectDef_Vc02bE4.QVd7WzeM, null, false, null, null, a9wpCYS3, 3078, 500);
                                    PoseTrack_I5TUgJER ABtCvv12 = EffectDef_ahYTF0COw.ABtCvv(397377025, new PoseTrack_Gn777sNFu(23, clntcv2m2), a9wpCYS3);
                                    boolean z77 = i130 != 4 ? z62 : false;
                                    final OeH2scV0n oeH2scV0n106 = oeH2scV0n71;
                                    HFMOOd6dn6 = z77 | a9wpCYS3.HFMOOd6dn(oeH2scV0n106);
                                    Object NypfFTf36 = a9wpCYS3.NypfFTf();
                                    Object obj15 = NypfFTf36;
                                    if (!HFMOOd6dn6 || NypfFTf36 == ss1Var4) {
                                        final int i139 = 5;
                                        OeH2scV0n oeH2scV0n107 = new OeH2scV0n() { // from class: tFxcv1
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i1332 = i139;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                OeH2scV0n oeH2scV0n942 = oeH2scV0n106;
                                                OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                                switch (i1332) {
                                                    case 0:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 1:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 2:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 3:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 4:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 5:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 6:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 7:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 8:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    case 9:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                    default:
                                                        oeH2scV0n952.f6rOkeW();
                                                        oeH2scV0n942.f6rOkeW();
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS3.IlzY9q(oeH2scV0n107);
                                        obj15 = oeH2scV0n107;
                                    }
                                    bXf5na.whjgU(ABtCvv12, (OeH2scV0n) obj15, null, EffectDef_Vc02bE4.ETXmI, null, false, null, null, a9wpCYS3, 3078, 500);
                                    if (z34) {
                                        z63 = false;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(986478714);
                                        PoseTrack_I5TUgJER ABtCvv13 = EffectDef_ahYTF0COw.ABtCvv(539999236, new PoseTrack_Gn777sNFu(24, clntcv2m2), a9wpCYS3);
                                        boolean z78 = i130 == 4 ? z62 : false;
                                        final OeH2scV0n oeH2scV0n108 = oeH2scV0n52;
                                        boolean HFMOOd6dn12 = z78 | a9wpCYS3.HFMOOd6dn(oeH2scV0n108);
                                        Object NypfFTf37 = a9wpCYS3.NypfFTf();
                                        Object obj16 = NypfFTf37;
                                        if (HFMOOd6dn12 || NypfFTf37 == ss1Var4) {
                                            final int i140 = 6;
                                            OeH2scV0n oeH2scV0n109 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = i140;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n108;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n109);
                                            obj16 = oeH2scV0n109;
                                        }
                                        bXf5na.whjgU(ABtCvv13, (OeH2scV0n) obj16, null, EffectDef_Vc02bE4.yzolvGg, null, false, null, null, a9wpCYS3, 3078, 500);
                                        z63 = false;
                                    }
                                    a9wpCYS3.VqSO4Lt(z63);
                                    if (z55) {
                                        z64 = false;
                                        a9wpCYS3.rinpGNjq6(963830424);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(987429701);
                                        PoseTrack_I5TUgJER ABtCvv14 = EffectDef_ahYTF0COw.ABtCvv(622153571, new PoseTrack_Gn777sNFu(25, clntcv2m2), a9wpCYS3);
                                        boolean z79 = i130 == 4 ? z62 : false;
                                        final OeH2scV0n oeH2scV0n110 = oeH2scV0n54;
                                        boolean HFMOOd6dn13 = a9wpCYS3.HFMOOd6dn(oeH2scV0n110) | z79;
                                        Object NypfFTf38 = a9wpCYS3.NypfFTf();
                                        Object obj17 = NypfFTf38;
                                        if (HFMOOd6dn13 || NypfFTf38 == ss1Var4) {
                                            final int i141 = 7;
                                            OeH2scV0n oeH2scV0n111 = new OeH2scV0n() { // from class: tFxcv1
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i1332 = i141;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    OeH2scV0n oeH2scV0n942 = oeH2scV0n110;
                                                    OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                                    switch (i1332) {
                                                        case 0:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 1:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 2:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 3:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 4:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 5:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 6:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 7:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 8:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        case 9:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                        default:
                                                            oeH2scV0n952.f6rOkeW();
                                                            oeH2scV0n942.f6rOkeW();
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS3.IlzY9q(oeH2scV0n111);
                                            obj17 = oeH2scV0n111;
                                        }
                                        bXf5na.whjgU(ABtCvv14, (OeH2scV0n) obj17, null, EffectDef_Vc02bE4.LyrUgTu, null, false, null, null, a9wpCYS3, 3078, 500);
                                        z64 = false;
                                    }
                                    a9wpCYS3.VqSO4Lt(z64);
                                }
                                a9wpCYS3.rinpGNjq6(i128);
                                r14 = z59;
                                a9wpCYS3.VqSO4Lt(r14);
                                int i1302 = i129 & 14;
                                if (i1302 != 4) {
                                }
                                dLG4I dlg4i262 = dlg4i24;
                                HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(dlg4i262) | z68;
                                Object NypfFTf262 = a9wpCYS3.NypfFTf();
                                ss1Var3 = ss1Var2;
                                Object obj112 = NypfFTf262;
                                if (!HFMOOd6dn2) {
                                }
                                MediaCodec_HyCS97 hyCS972 = new MediaCodec_HyCS97(oeH2scV0n91, 25, dlg4i262);
                                a9wpCYS3.IlzY9q(hyCS972);
                                obj112 = hyCS972;
                                Timeline_vOY1MgJ.ul9uLJUM(str23, z52, j10, (dLG4I) obj112, a9wpCYS3, 0);
                                int i1312 = 3;
                                UI_z60 = z58;
                                if (UI_z60) {
                                }
                                oeH2scV0n75 = oeH2scV0n91;
                                z61 = UI_z60;
                                ss1Var4 = ss1Var3;
                                a9wpCYS3.rinpGNjq6(963830424);
                                a9wpCYS3.VqSO4Lt(r14);
                                if (z61) {
                                }
                                a9wpCYS3.VqSO4Lt(r14);
                                oeH2scV0n77 = oeH2scV0n73;
                                if (oeH2scV0n77 != null) {
                                }
                                int i1352 = 17;
                                oeH2scV0n80 = oeH2scV0n74;
                                if (oeH2scV0n80 != null) {
                                }
                                if (str20 == null) {
                                }
                                oeH2scV0n84 = oeH2scV0n83;
                                z62 = true;
                                a9wpCYS3.rinpGNjq6(963830424);
                                a9wpCYS3.VqSO4Lt(r14);
                                if (list12.isEmpty()) {
                                }
                                a9wpCYS3.VqSO4Lt(r14);
                                PoseTrack_I5TUgJER ABtCvv92 = EffectDef_ahYTF0COw.ABtCvv(1193656602, new PoseTrack_Gn777sNFu(20, clntcv2m2), a9wpCYS3);
                                if (i1302 != 4) {
                                }
                                final OeH2scV0n oeH2scV0n1002 = oeH2scV0n45;
                                HFMOOd6dn3 = z74 | a9wpCYS3.HFMOOd6dn(oeH2scV0n1002);
                                Object NypfFTf332 = a9wpCYS3.NypfFTf();
                                if (HFMOOd6dn3) {
                                }
                                oeH2scV0n86 = oeH2scV0n85;
                                final int i1362 = 2;
                                OeH2scV0n oeH2scV0n1012 = new OeH2scV0n() { // from class: tFxcv1
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        int i1332 = i1362;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        OeH2scV0n oeH2scV0n942 = oeH2scV0n1002;
                                        OeH2scV0n oeH2scV0n952 = oeH2scV0n86;
                                        switch (i1332) {
                                            case 0:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 1:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 2:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 3:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 4:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 5:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 6:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 7:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 8:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 9:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            default:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                };
                                a9wpCYS3.IlzY9q(oeH2scV0n1012);
                                obj6 = oeH2scV0n1012;
                                oeH2scV0n87 = oeH2scV0n86;
                                bXf5na.whjgU(ABtCvv92, (OeH2scV0n) obj6, null, EffectDef_Vc02bE4.ADIKda, null, false, null, null, a9wpCYS3, 3078, 500);
                                PoseTrack_I5TUgJER ABtCvv102 = EffectDef_ahYTF0COw.ABtCvv(233068355, new PoseTrack_Gn777sNFu(21, clntcv2m2), a9wpCYS3);
                                if (i1302 != 4) {
                                }
                                final OeH2scV0n oeH2scV0n1022 = oeH2scV0n47;
                                HFMOOd6dn4 = z75 | a9wpCYS3.HFMOOd6dn(oeH2scV0n1022);
                                Object NypfFTf342 = a9wpCYS3.NypfFTf();
                                Object obj132 = NypfFTf342;
                                if (!HFMOOd6dn4) {
                                }
                                final int i1372 = 3;
                                OeH2scV0n oeH2scV0n1032 = new OeH2scV0n() { // from class: tFxcv1
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        int i1332 = i1372;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        OeH2scV0n oeH2scV0n942 = oeH2scV0n1022;
                                        OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                        switch (i1332) {
                                            case 0:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 1:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 2:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 3:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 4:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 5:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 6:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 7:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 8:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 9:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            default:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                };
                                a9wpCYS3.IlzY9q(oeH2scV0n1032);
                                obj132 = oeH2scV0n1032;
                                bXf5na.whjgU(ABtCvv102, (OeH2scV0n) obj132, null, EffectDef_Vc02bE4.AAWjF6fH, null, false, null, null, a9wpCYS3, 3078, 500);
                                PoseTrack_I5TUgJER ABtCvv112 = EffectDef_ahYTF0COw.ABtCvv(315222690, new PoseTrack_Gn777sNFu(22, clntcv2m2), a9wpCYS3);
                                if (i1302 != 4) {
                                }
                                final OeH2scV0n oeH2scV0n1042 = oeH2scV0n49;
                                HFMOOd6dn5 = z76 | a9wpCYS3.HFMOOd6dn(oeH2scV0n1042);
                                Object NypfFTf352 = a9wpCYS3.NypfFTf();
                                Object obj142 = NypfFTf352;
                                if (!HFMOOd6dn5) {
                                }
                                final int i1382 = 4;
                                OeH2scV0n oeH2scV0n1052 = new OeH2scV0n() { // from class: tFxcv1
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        int i1332 = i1382;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        OeH2scV0n oeH2scV0n942 = oeH2scV0n1042;
                                        OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                        switch (i1332) {
                                            case 0:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 1:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 2:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 3:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 4:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 5:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 6:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 7:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 8:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 9:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            default:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                };
                                a9wpCYS3.IlzY9q(oeH2scV0n1052);
                                obj142 = oeH2scV0n1052;
                                bXf5na.whjgU(ABtCvv112, (OeH2scV0n) obj142, null, EffectDef_Vc02bE4.QVd7WzeM, null, false, null, null, a9wpCYS3, 3078, 500);
                                PoseTrack_I5TUgJER ABtCvv122 = EffectDef_ahYTF0COw.ABtCvv(397377025, new PoseTrack_Gn777sNFu(23, clntcv2m2), a9wpCYS3);
                                if (i1302 != 4) {
                                }
                                final OeH2scV0n oeH2scV0n1062 = oeH2scV0n71;
                                HFMOOd6dn6 = z77 | a9wpCYS3.HFMOOd6dn(oeH2scV0n1062);
                                Object NypfFTf362 = a9wpCYS3.NypfFTf();
                                Object obj152 = NypfFTf362;
                                if (!HFMOOd6dn6) {
                                }
                                final int i1392 = 5;
                                OeH2scV0n oeH2scV0n1072 = new OeH2scV0n() { // from class: tFxcv1
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        int i1332 = i1392;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        OeH2scV0n oeH2scV0n942 = oeH2scV0n1062;
                                        OeH2scV0n oeH2scV0n952 = oeH2scV0n87;
                                        switch (i1332) {
                                            case 0:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 1:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 2:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 3:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 4:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 5:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 6:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 7:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 8:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            case 9:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                            default:
                                                oeH2scV0n952.f6rOkeW();
                                                oeH2scV0n942.f6rOkeW();
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                };
                                a9wpCYS3.IlzY9q(oeH2scV0n1072);
                                obj152 = oeH2scV0n1072;
                                bXf5na.whjgU(ABtCvv122, (OeH2scV0n) obj152, null, EffectDef_Vc02bE4.ETXmI, null, false, null, null, a9wpCYS3, 3078, 500);
                                if (z34) {
                                }
                                a9wpCYS3.VqSO4Lt(z63);
                                if (z55) {
                                }
                                a9wpCYS3.VqSO4Lt(z64);
                            } else {
                                a9wpCYS3.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    i66 = i126;
                    z22 = z33;
                    oeH2scV0n22 = oeH2scV0n67;
                    str11 = str20;
                    list8 = list12;
                    oeH2scV0n27 = oeH2scV0n45;
                    oeH2scV0n29 = oeH2scV0n49;
                    oeH2scV0n30 = oeH2scV0n71;
                    final OeH2scV0n oeH2scV0n75 = oeH2scV0n54;
                    final dLG4I dlg4i26 = dlg4i13;
                    final dLG4I dlg4i27 = dlg4i16;
                    final String str24 = str10;
                    final String str25 = str19;
                    final boolean z59 = z38;
                    final boolean UI_z60 = z39;
                    int i128 = i55;
                    final boolean z61 = z45;
                    int i129 = i22;
                    final List list13 = list9;
                    final List list14 = list10;
                    int i130 = i15;
                    dlg4i10 = dlg4i24;
                    oeH2scV0n24 = oeH2scV0n73;
                    oeH2scV0n25 = oeH2scV0n74;
                    oeH2scV0n26 = oeH2scV0n43;
                    oeH2scV0n28 = oeH2scV0n47;
                    z25 = z34;
                    final OeH2scV0n oeH2scV0n76 = oeH2scV0n52;
                    final PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(1557645034, gDlMcAC4, a9wpCYS2);
                    final boolean z62 = z29;
                    final boolean z63 = z30;
                    final boolean z64 = z41;
                    GDlMcAC gDlMcAC5 = new GDlMcAC() { // from class: h3GbI
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj, Object obj2, Object obj3) {
                            GDlMcAC gDlMcAC6 = (GDlMcAC) obj;
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            gDlMcAC6.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= a9wpCYS3.ADIKda(gDlMcAC6) ? 4 : 2;
                            }
                            if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                if (z64) {
                                    a9wpCYS3.rinpGNjq6(758823243);
                                    gDlMcAC6.whjgU(EffectDef_ahYTF0COw.ABtCvv(1182285919, new IVpXi(oeH2scV0n66, z63), a9wpCYS3), a9wpCYS3, Integer.valueOf(((intValue << 3) & Token.DOT) | 6));
                                } else {
                                    a9wpCYS3.rinpGNjq6(734297283);
                                }
                                a9wpCYS3.VqSO4Lt(false);
                                OeH2scV0n oeH2scV0n77 = oeH2scV0n65;
                                boolean z65 = UI_z60;
                                clnTCv2M clntcv2m2 = clntcv2m;
                                Object ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(-159122684, new VN820(oeH2scV0n77, z65, clntcv2m2, z59), a9wpCYS3);
                                int i131 = ((intValue << 3) & Token.DOT) | 6;
                                gDlMcAC6.whjgU(ABtCvv3, a9wpCYS3, Integer.valueOf(i131));
                                boolean z66 = z61;
                                Object obj4 = FIgRr.f6rOkeW;
                                if (z66) {
                                    a9wpCYS3.rinpGNjq6(759766604);
                                    Object NypfFTf25 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf25 == obj4) {
                                        NypfFTf25 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        a9wpCYS3.IlzY9q(NypfFTf25);
                                    }
                                    gDlMcAC6.whjgU(EffectDef_ahYTF0COw.ABtCvv(-1581082410, new PoseTrack_o4Evb((Object) list13, (Object) list14, dlg4i23, NypfFTf25, (Object) clntcv2m2, 5), a9wpCYS3), a9wpCYS3, Integer.valueOf(i131));
                                } else {
                                    a9wpCYS3.rinpGNjq6(734297283);
                                }
                                a9wpCYS3.VqSO4Lt(false);
                                if (z62) {
                                    a9wpCYS3.rinpGNjq6(760771996);
                                    Object NypfFTf26 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf26 == obj4) {
                                        NypfFTf26 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        a9wpCYS3.IlzY9q(NypfFTf26);
                                    }
                                    gDlMcAC6.whjgU(EffectDef_ahYTF0COw.ABtCvv(-1525565481, new PoseTrack_o4Evb((Object) list2, (Object) str6, dlg4i22, NypfFTf26, (Object) clntcv2m2, 6), a9wpCYS3), a9wpCYS3, Integer.valueOf(i131));
                                } else {
                                    a9wpCYS3.rinpGNjq6(734297283);
                                }
                                a9wpCYS3.VqSO4Lt(false);
                                if (z56) {
                                    a9wpCYS3.rinpGNjq6(734297283);
                                } else {
                                    a9wpCYS3.rinpGNjq6(761836660);
                                    Object NypfFTf27 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf27 == obj4) {
                                        NypfFTf27 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        a9wpCYS3.IlzY9q(NypfFTf27);
                                    }
                                    gDlMcAC6.whjgU(EffectDef_ahYTF0COw.ABtCvv(-1470048552, new Graphics_bERKTYS2P(ABtCvv, (bcOBOeMNL) NypfFTf27, clntcv2m2, ABtCvv2), a9wpCYS3), a9wpCYS3, Integer.valueOf(i131));
                                }
                                a9wpCYS3.VqSO4Lt(false);
                            } else {
                                a9wpCYS3.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    z19 = z64;
                    z23 = z61;
                    z18 = z63;
                    oeH2scV0n20 = oeH2scV0n65;
                    PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(1003304223, gDlMcAC5, a9wpCYS2);
                    final Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
                    if (z57) {
                        a9wpCYS2.rinpGNjq6(-385389431);
                        xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(PoseTrack_fr1.K9OlLG(K1RHrz.l844Z(ag92vGOx13), PoseTrack_fr1.QVd7WzeM(a9wpCYS2)), TimelineKeyframeEngine.ezDzCv6, 6.0f, 1);
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(satmbpofb2, ncUaWNd, a9wpCYS2, 0);
                        int hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                        SLvc5Mh efpUr = a9wpCYS2.efpUr();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
                        KJ6awnFR5 QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                        if (a9wpCYS2.JDp16()) {
                            a9wpCYS2.ETXmI(QVd7WzeM2);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi pCMOplmOO2 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW2, a9wpCYS2, efpUr);
                        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, pCMOplmOO2);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH);
                        if (str4 != null) {
                            str18 = !FrFCZD.M2b6zB(str4) ? str4 : null;
                        }
                        str18 = str25;
                        DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                        long f6rOkeW3 = XcKdE5p6S.f6rOkeW();
                        long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(13);
                        ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
                        PoseTrack_SOH0xex.whjgU(str18, androidx.compose.foundation.layout.MediaCodec_X5PRUel.VqSO4Lt(ag92vGOx13, 12.0f, 4.0f, 12.0f, 6.0f), f6rOkeW3, kYyJL6z, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS2, 1597824, 24960, 241576);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        int hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                        SLvc5Mh efpUr2 = a9wpCYS2.efpUr();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
                        KJ6awnFR5 f6rOkeW4 = aeKBw8qF.f6rOkeW();
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.JDp16()) {
                            a9wpCYS2.ETXmI(f6rOkeW4);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM2, a9wpCYS2, efpUr2);
                        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, ADIKda3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH2);
                        uTZMx f6rOkeW5 = f5wae.f6rOkeW(satmbpofb2, ncUaWNd, a9wpCYS2, 0);
                        int hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                        SLvc5Mh efpUr3 = a9wpCYS2.efpUr();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
                        KJ6awnFR5 f6rOkeW6 = aeKBw8qF.f6rOkeW();
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.JDp16()) {
                            a9wpCYS2.ETXmI(f6rOkeW6);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi pCMOplmOO3 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW5, a9wpCYS2, efpUr3);
                        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, pCMOplmOO3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH3);
                        Object NypfFTf25 = a9wpCYS2.NypfFTf();
                        if (NypfFTf25 == ss1Var) {
                            NypfFTf25 = new oDr12(9);
                            a9wpCYS2.IlzY9q(NypfFTf25);
                        }
                        ABtCvv2.whjgU((OeH2scV0n) NypfFTf25, a9wpCYS2, 54);
                        a9wpCYS2.rGxYDgGQl();
                        ABtCvv.invoke(a9wpCYS2, 6);
                        a9wpCYS2.rGxYDgGQl();
                        a9wpCYS2.rGxYDgGQl();
                        a9wpCYS2.O6GpiiET();
                        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
                        if (v1apS2 == null) {
                            return;
                        }
                        final int i131 = 0;
                        final String str26 = str9;
                        final OeH2scV0n oeH2scV0n77 = oeH2scV0n56;
                        hZG6iE9 = new HZG6iE9() { // from class: MEoX7B
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                int i132 = i131;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i133 = i6;
                                int i134 = i5;
                                int i135 = i4;
                                int i136 = i3;
                                switch (i132) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i136 | 1);
                                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i135);
                                        int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i134);
                                        int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i133);
                                        ModelVideoImportPipeline.ul9uLJUM(str26, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n77, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z59, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n66, z58, oeH2scV0n22, z54, oeH2scV0n70, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i23, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str23, z52, j10, dlg4i10, z25, oeH2scV0n76, z55, oeH2scV0n75, gQXct4, dlg4i18, oeH2scV0n57, oeH2scV0n34, j7, i127, z56, gDlMcAC3, z57, ag92vGOx13, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, YjE2wtb23, YjE2wtb24, i7, Ads_i8);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i136 | 1);
                                        int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i135);
                                        int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i134);
                                        int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i133);
                                        ModelVideoImportPipeline.ul9uLJUM(str26, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n77, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z59, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n66, z58, oeH2scV0n22, z54, oeH2scV0n70, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i23, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str23, z52, j10, dlg4i10, z25, oeH2scV0n76, z55, oeH2scV0n75, gQXct4, dlg4i18, oeH2scV0n57, oeH2scV0n34, j7, i127, z56, gDlMcAC3, z57, ag92vGOx13, (PoseTrack_A9wpCYS) obj, YjE2wtb25, YjE2wtb26, YjE2wtb27, YjE2wtb28, i7, Ads_i8);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i136 | 1);
                                        int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i135);
                                        int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i134);
                                        int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i133);
                                        ModelVideoImportPipeline.ul9uLJUM(str26, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n77, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z59, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n66, z58, oeH2scV0n22, z54, oeH2scV0n70, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i23, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str23, z52, j10, dlg4i10, z25, oeH2scV0n76, z55, oeH2scV0n75, gQXct4, dlg4i18, oeH2scV0n57, oeH2scV0n34, j7, i127, z56, gDlMcAC3, z57, ag92vGOx13, (PoseTrack_A9wpCYS) obj, YjE2wtb29, YjE2wtb210, YjE2wtb211, YjE2wtb212, i7, Ads_i8);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        d1j8kzvblVar = v1apS2;
                    } else {
                        OeH2scV0n oeH2scV0n78 = oeH2scV0n56;
                        int i132 = i12;
                        GQXct gQXct5 = gQXct4;
                        dLG4I dlg4i28 = dlg4i18;
                        z16 = z59;
                        OeH2scV0n oeH2scV0n79 = oeH2scV0n57;
                        long j11 = j7;
                        int i133 = i127;
                        final GDlMcAC gDlMcAC6 = gDlMcAC3;
                        a9wpCYS2.rinpGNjq6(-414107521);
                        a9wpCYS2.O6GpiiET();
                        if (z56) {
                            a9wpCYS2.rinpGNjq6(-384424494);
                            xxxBs8 l844Z2 = K1RHrz.l844Z(ag92vGOx13);
                            NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.kYyJL6z;
                            if (str3 != null) {
                                oeH2scV0n60 = oeH2scV0n70;
                                satmbpofb = satmbpofb2;
                            } else {
                                oeH2scV0n60 = oeH2scV0n70;
                                satmbpofb = EffectDef_kpF3wsvz.UgSSdblux;
                            }
                            uTZMx f6rOkeW7 = f5wae.f6rOkeW(satmbpofb, ncUaWNd2, a9wpCYS2, i130);
                            int hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr4 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
                            KJ6awnFR5 QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                            if (a9wpCYS2.JDp16()) {
                                a9wpCYS2.ETXmI(QVd7WzeM3);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi pCMOplmOO4 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW7, a9wpCYS2, efpUr4);
                            if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, pCMOplmOO4);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH4);
                            PoseTrack_I5TUgJER ABtCvv4 = EffectDef_ahYTF0COw.ABtCvv(2126477213, new Graphics_Gae5Nh5(19), a9wpCYS2);
                            PoseTrack_I5TUgJER ABtCvv5 = EffectDef_ahYTF0COw.ABtCvv(-1902909363, new PoseTrack_HJB2i4(15, oeH2scV0n, clntcv2m, str24), a9wpCYS2);
                            if (str3 != null) {
                                a9wpCYS2.rinpGNjq6(1969489468);
                                ABtCvv4.whjgU(ABtCvv5, a9wpCYS2, 54);
                                ABtCvv3.whjgU(ABtCvv4, a9wpCYS2, 54);
                                ag92vGOx12 = ag92vGOx13;
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx12, 6.0f));
                                gDlMcAC6.whjgU(PoseTrack_jmuqr.f6rOkeW, a9wpCYS2, Integer.valueOf(6 | ((i65 >> 15) & Token.DOT)));
                                LandscapeIdlePanel.renderLeftRailLayerOptionsButton(a9wpCYS2);
                                a9wpCYS2.O6GpiiET();
                                oeH2scV0n61 = oeH2scV0n66;
                                dlg4i21 = dlg4i23;
                                str17 = str23;
                                z36 = z52;
                                oeH2scV0n62 = oeH2scV0n76;
                                j8 = j10;
                                gQXct3 = gQXct5;
                                dlg4i20 = dlg4i28;
                                i68 = i133;
                                j9 = j11;
                                oeH2scV0n63 = oeH2scV0n79;
                                oeH2scV0n64 = oeH2scV0n78;
                            } else {
                                ag92vGOx12 = ag92vGOx13;
                                a9wpCYS2.rinpGNjq6(1969695339);
                                uTZMx f6rOkeW8 = f5wae.f6rOkeW(satmbpofb2, ncUaWNd2, a9wpCYS2, 48);
                                int hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                SLvc5Mh efpUr5 = a9wpCYS2.efpUr();
                                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx12);
                                KJ6awnFR5 f6rOkeW9 = aeKBw8qF.f6rOkeW();
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.JDp16()) {
                                    a9wpCYS2.ETXmI(f6rOkeW9);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                PoseTrack_B4nhmkOZi pCMOplmOO5 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW8, a9wpCYS2, efpUr5);
                                if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, pCMOplmOO5);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH5);
                                ABtCvv5.invoke(a9wpCYS2, 6);
                                int i134 = i65 << 3;
                                int i135 = ((i128 >> 27) & 14) | (i134 & Token.DOT) | (i134 & 896);
                                gQXct3 = gQXct5;
                                dlg4i20 = dlg4i28;
                                LjzdkTaiR(gQXct3, dlg4i20, oeH2scV0n79, a9wpCYS2, i135);
                                PickWhipManager.renderUnselectedTopBarParentButton(clntcv2m, a9wpCYS2);
                                EffectDef_ts0.ADIKda(oeH2scV0n78, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(1895197028, new EffectDef_ZiYWu(0, clntcv2m), a9wpCYS2), a9wpCYS2, ((i132 >> 15) & 14) | 1572864, 62);
                                oeH2scV0n61 = oeH2scV0n66;
                                dlg4i21 = dlg4i23;
                                str17 = str23;
                                z36 = z52;
                                oeH2scV0n62 = oeH2scV0n76;
                                j8 = j10;
                                i68 = i133;
                                j9 = j11;
                                oeH2scV0n63 = oeH2scV0n79;
                                oeH2scV0n64 = oeH2scV0n78;
                                a9wpCYS2.rGxYDgGQl();
                                uTZMx f6rOkeW10 = f5wae.f6rOkeW(satmbpofb2, ncUaWNd2, a9wpCYS2, 48);
                                int hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                SLvc5Mh efpUr6 = a9wpCYS2.efpUr();
                                xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx12);
                                KJ6awnFR5 f6rOkeW11 = aeKBw8qF.f6rOkeW();
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.JDp16()) {
                                    a9wpCYS2.ETXmI(f6rOkeW11);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                PoseTrack_B4nhmkOZi pCMOplmOO6 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW10, a9wpCYS2, efpUr6);
                                if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, pCMOplmOO6);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH6);
                                EffectDef_a21.O6GpiiET(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx12, TimelineKeyframeEngine.ezDzCv6, 2.0f, 1), true, a9wpCYS2, 54, 0);
                                xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx12, 48.0f);
                                dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
                                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                                int hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                SLvc5Mh efpUr7 = a9wpCYS2.efpUr();
                                xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
                                KJ6awnFR5 f6rOkeW12 = aeKBw8qF.f6rOkeW();
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.JDp16()) {
                                    a9wpCYS2.ETXmI(f6rOkeW12);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                PoseTrack_B4nhmkOZi ADIKda4 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM3, a9wpCYS2, efpUr7);
                                if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode7))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, ADIKda4);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH7);
                                xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx12, 40.0f), kw71SC.whjgU(10.0f));
                                DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                                whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z2, XcKdE5p6S.f6rOkeW(), EffectDef_vg0.l844Z);
                                xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, null, oeH2scV0n2, 15);
                                BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                                int hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                SLvc5Mh efpUr8 = a9wpCYS2.efpUr();
                                xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn2);
                                KJ6awnFR5 f6rOkeW13 = aeKBw8qF.f6rOkeW();
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.JDp16()) {
                                    a9wpCYS2.ETXmI(f6rOkeW13);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                PoseTrack_B4nhmkOZi ADIKda5 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM4, a9wpCYS2, efpUr8);
                                if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode8))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, ADIKda5);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH8);
                                PKZt48 EdgpIq = EffectDef_ts0.EdgpIq();
                                String WBG7H = clntcv2m.WBG7H();
                                int i136 = FLGa5.LyrUgTu;
                                PoseTrack_kDhNd.f6rOkeW(EdgpIq, WBG7H, K1RHrz.wZgCypW(ag92vGOx12, 22.0f), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2, 3456, 0);
                                a9wpCYS2.rGxYDgGQl();
                                a9wpCYS2.rGxYDgGQl();
                                a9wpCYS2.rGxYDgGQl();
                                a9wpCYS2.O6GpiiET();
                            }
                            a9wpCYS2.rGxYDgGQl();
                            a9wpCYS2.O6GpiiET();
                            d1j8kzvbl v1apS3 = a9wpCYS2.v1apS();
                            if (v1apS3 == null) {
                                return;
                            }
                            final int i137 = 1;
                            final OeH2scV0n oeH2scV0n80 = oeH2scV0n60;
                            final dLG4I dlg4i29 = dlg4i20;
                            final GQXct gQXct6 = gQXct3;
                            final Ag92vGOx1 ag92vGOx14 = ag92vGOx12;
                            hZG6iE9 = new HZG6iE9() { // from class: MEoX7B
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj, Object obj2) {
                                    int i1322 = i137;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    int i1332 = i6;
                                    int i1342 = i5;
                                    int i1352 = i4;
                                    int i1362 = i3;
                                    switch (i1322) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                            int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                            ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n64, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z16, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n61, z58, oeH2scV0n22, z54, oeH2scV0n80, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i21, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str17, z36, j8, dlg4i10, z25, oeH2scV0n62, z55, oeH2scV0n75, gQXct6, dlg4i29, oeH2scV0n63, oeH2scV0n34, j9, i68, z56, gDlMcAC6, z57, ag92vGOx14, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, YjE2wtb23, YjE2wtb24, i7, Ads_i8);
                                            break;
                                        case 1:
                                            ((Integer) obj2).getClass();
                                            int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                            int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                            int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                            int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                            ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n64, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z16, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n61, z58, oeH2scV0n22, z54, oeH2scV0n80, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i21, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str17, z36, j8, dlg4i10, z25, oeH2scV0n62, z55, oeH2scV0n75, gQXct6, dlg4i29, oeH2scV0n63, oeH2scV0n34, j9, i68, z56, gDlMcAC6, z57, ag92vGOx14, (PoseTrack_A9wpCYS) obj, YjE2wtb25, YjE2wtb26, YjE2wtb27, YjE2wtb28, i7, Ads_i8);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                            int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                            int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                            int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                            ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n64, str24, str3, str4, str25, dlg4i26, i66, list2, str6, dlg4i22, z62, z16, UI_z60, oeH2scV0n20, z18, z19, oeH2scV0n61, z58, oeH2scV0n22, z54, oeH2scV0n80, z22, oeH2scV0n24, oeH2scV0n25, z23, list13, list14, dlg4i21, list8, dlg4i27, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str17, z36, j8, dlg4i10, z25, oeH2scV0n62, z55, oeH2scV0n75, gQXct6, dlg4i29, oeH2scV0n63, oeH2scV0n34, j9, i68, z56, gDlMcAC6, z57, ag92vGOx14, (PoseTrack_A9wpCYS) obj, YjE2wtb29, YjE2wtb210, YjE2wtb211, YjE2wtb212, i7, Ads_i8);
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            d1j8kzvblVar = v1apS3;
                        } else {
                            gDlMcAC2 = gDlMcAC6;
                            z20 = z58;
                            a9wpCYS2.rinpGNjq6(-414107521);
                            a9wpCYS2.O6GpiiET();
                            UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                            xxxBs8 pCMOplmOO7 = K1RHrz.pCMOplmOO(EffectDef_t4HKSl2w.yzolvGg(UgSSdblux2), 56.0f);
                            DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                            whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO7, XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
                            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                            wf0ukyY f6rOkeW14 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, rn7KVJ, a9wpCYS2, 54);
                            int hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr9 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH9 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
                            KJ6awnFR5 QVd7WzeM4 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                            if (a9wpCYS2.JDp16()) {
                                a9wpCYS2.ETXmI(QVd7WzeM4);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi AAWjF6fH2 = H6OWkXZ5h.AAWjF6fH(a9wpCYS2, f6rOkeW14, a9wpCYS2, efpUr9);
                            if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode9))) {
                                v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS2, hashCode9, AAWjF6fH2);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH9);
                            xxxBs8 l844Z3 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx13, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14).l844Z(new LayoutWeightElement(1.0f, false));
                            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
                            wf0ukyY f6rOkeW15 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                            int hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr10 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH10 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z3);
                            KJ6awnFR5 f6rOkeW16 = aeKBw8qF.f6rOkeW();
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.JDp16()) {
                                a9wpCYS2.ETXmI(f6rOkeW16);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi AAWjF6fH3 = H6OWkXZ5h.AAWjF6fH(a9wpCYS2, f6rOkeW15, a9wpCYS2, efpUr10);
                            if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode10))) {
                                v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS2, hashCode10, AAWjF6fH3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH10);
                            EffectDef_ts0.ADIKda(oeH2scV0n, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(1171013257, new wKxem9x9L(clntcv2m, str24, 2), a9wpCYS2), a9wpCYS2, ((i132 >> 9) & 14) | 1572864, 62);
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx13, 4.0f));
                            if (str3 != null && i66 > 1) {
                                a9wpCYS2.rinpGNjq6(-1461013315);
                                String EzB2z = clntcv2m.EzB2z(i66);
                                int i138 = FLGa5.LyrUgTu;
                                long qLct9R1Ik2 = Model3D_ts1.qLct9R1Ik();
                                ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                                PoseTrack_SOH0xex.whjgU(EzB2z, null, qLct9R1Ik2, EffectDef_swMCD5Wa.kYyJL6z(16), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS2, 1597824, 24960, 241578);
                                a9wpCYS2.O6GpiiET();
                                str16 = str25;
                            } else if (str3 == null || str4 == null) {
                                str16 = str25;
                                if (str24 != null) {
                                    a9wpCYS2.rinpGNjq6(-1460212771);
                                    int i139 = FLGa5.LyrUgTu;
                                    PoseTrack_SOH0xex.whjgU(str, null, FLGa5.ezDzCv6(Model3D_ts1.qLct9R1Ik(), 0.45f), EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.yzolvGg, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, (i132 & 14) | 1597824, 0, 262058);
                                    PoseTrack_SOH0xex.whjgU("  /  ", null, FLGa5.ezDzCv6(Model3D_ts1.qLct9R1Ik(), 0.3f), EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                                    PKZt48 lfEweIeJ = EffectDef_dw.lfEweIeJ();
                                    long j12 = XcKdE5p6S.wDcZsq;
                                    PoseTrack_kDhNd.f6rOkeW(lfEweIeJ, null, K1RHrz.wZgCypW(ag92vGOx13, 16.0f), j12, a9wpCYS, 3504, 0);
                                    a9wpCYS2 = a9wpCYS;
                                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx13, 4.0f));
                                    PoseTrack_SOH0xex.whjgU(str24, null, j12, EffectDef_swMCD5Wa.kYyJL6z(15), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, ((i132 >> 18) & 14) | 1597824, 0, 262058);
                                    a9wpCYS2.O6GpiiET();
                                } else {
                                    a9wpCYS2.rinpGNjq6(-1459098538);
                                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx13, 4.0f));
                                    uTZMx f6rOkeW17 = f5wae.f6rOkeW(satmbpofb2, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                                    int hashCode11 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                    SLvc5Mh efpUr11 = a9wpCYS2.efpUr();
                                    xxxBs8 hnbcH11 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
                                    KJ6awnFR5 f6rOkeW18 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS2.WfEYtijf();
                                    if (a9wpCYS2.JDp16()) {
                                        a9wpCYS2.ETXmI(f6rOkeW18);
                                    } else {
                                        a9wpCYS2.tbvUv();
                                    }
                                    PoseTrack_B4nhmkOZi pCMOplmOO8 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW17, a9wpCYS2, efpUr11);
                                    if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode11))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode11, a9wpCYS2, hashCode11, pCMOplmOO8);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH11);
                                    int i140 = FLGa5.LyrUgTu;
                                    long qLct9R1Ik3 = Model3D_ts1.qLct9R1Ik();
                                    ZSYDwg6 zSYDwg63 = ZSYDwg6.AAWjF6fH;
                                    PoseTrack_SOH0xex.whjgU(str, null, qLct9R1Ik3, EffectDef_swMCD5Wa.kYyJL6z(16), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(19), 2, false, 1, 0, null, null, a9wpCYS2, (i132 & 14) | 1597824, 25008, 239530);
                                    ADIKda(oeH2scV0n34, j11, i133, a9wpCYS, (i65 >> 6) & 1022);
                                    a9wpCYS2 = a9wpCYS;
                                    a9wpCYS2.rGxYDgGQl();
                                    a9wpCYS2.O6GpiiET();
                                }
                            } else {
                                a9wpCYS2.rinpGNjq6(-1460568682);
                                QVd7WzeM(str3, str4, str25, dlg4i26, a9wpCYS2, ((i132 >> 21) & 1022) | ((i129 << 9) & 7168));
                                str16 = str25;
                                a9wpCYS2.O6GpiiET();
                            }
                            a9wpCYS2.rGxYDgGQl();
                            xxxBs8 qLct9R1Ik4 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx13, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 11);
                            wf0ukyY f6rOkeW19 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                            int hashCode12 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr12 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH12 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik4);
                            KJ6awnFR5 f6rOkeW20 = aeKBw8qF.f6rOkeW();
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.JDp16()) {
                                a9wpCYS2.ETXmI(f6rOkeW20);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi AAWjF6fH4 = H6OWkXZ5h.AAWjF6fH(a9wpCYS2, f6rOkeW19, a9wpCYS2, efpUr12);
                            if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode12))) {
                                v9PYFr2V.rGxYDgGQl(hashCode12, a9wpCYS2, hashCode12, AAWjF6fH4);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH12);
                            if (str3 != null) {
                                a9wpCYS2.rinpGNjq6(1187521899);
                                ABtCvv3.whjgU(EffectDef_Vc02bE4.wZgCypW, a9wpCYS2, 54);
                                a9wpCYS2.O6GpiiET();
                                oeH2scV0n59 = oeH2scV0n78;
                                ag92vGOx1 = ag92vGOx13;
                                oeH2scV0n58 = oeH2scV0n79;
                                dlg4i19 = dlg4i28;
                            } else {
                                a9wpCYS2.rinpGNjq6(1187656129);
                                int i141 = i65 << 3;
                                int i142 = ((i128 >> 27) & 14) | (i141 & Token.DOT) | (i141 & 896);
                                oeH2scV0n58 = oeH2scV0n79;
                                dlg4i19 = dlg4i28;
                                LjzdkTaiR(gQXct5, dlg4i19, oeH2scV0n58, a9wpCYS2, i142);
                                PickWhipManager.renderUnselectedTopBarParentButton(clntcv2m, a9wpCYS2);
                                EffectDef_ts0.ADIKda(oeH2scV0n78, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1313317724, new EffectDef_ZiYWu(1, clntcv2m), a9wpCYS2), a9wpCYS2, ((i132 >> 15) & 14) | 1572864, 62);
                                oeH2scV0n59 = oeH2scV0n78;
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx13, 8.0f));
                                ag92vGOx1 = ag92vGOx13;
                                EffectDef_a21.O6GpiiET(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx13, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, 11), false, a9wpCYS2, 6, 2);
                                String WBG7H2 = clntcv2m.WBG7H();
                                long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(13);
                                long f6rOkeW21 = XcKdE5p6S.f6rOkeW();
                                long whjgU4 = XcKdE5p6S.whjgU();
                                int i143 = FLGa5.LyrUgTu;
                                EffectDef_dw.QVd7WzeM(oeH2scV0n2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.rj2oTU(ag92vGOx1), WBG7H2, null, f6rOkeW21, whjgU4, ThemeColorManager.getOnAccentComposeColor(), 34.0f, 4.0f, 12.0f, kYyJL6z3, false, false, 12.0f, a9wpCYS2, ((i132 >> 12) & 14) | 920346672, 3126, 4104);
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
                                a9wpCYS2.O6GpiiET();
                            }
                            a9wpCYS2.rGxYDgGQl();
                            a9wpCYS2.rGxYDgGQl();
                            z15 = z62;
                            z17 = UI_z60;
                            oeH2scV0n23 = oeH2scV0n70;
                            oeH2scV0n32 = oeH2scV0n75;
                            z21 = z54;
                            str13 = str24;
                            oeH2scV0n33 = oeH2scV0n58;
                            gQXct2 = gQXct5;
                            oeH2scV0n21 = oeH2scV0n66;
                            dlg4i8 = dlg4i23;
                            str12 = str23;
                            z24 = z52;
                            oeH2scV0n31 = oeH2scV0n76;
                            list6 = list13;
                            j3 = j10;
                            list7 = list14;
                            z26 = z55;
                            z28 = z57;
                            dlg4i7 = dlg4i26;
                            dlg4i9 = dlg4i27;
                            oeH2scV0n35 = oeH2scV0n59;
                            z27 = z56;
                            i67 = i133;
                            j4 = j11;
                            dlg4i11 = dlg4i19;
                            xxxbs82 = ag92vGOx1;
                            str14 = str16;
                            dlg4i12 = dlg4i22;
                        }
                    }
                    d1j8kzvblVar.l844Z(hZG6iE9);
                    return;
                }
                a9wpCYS2.VIhQS3();
                dlg4i7 = dlg4i;
                i66 = i;
                z15 = Ads_z;
                z16 = z2;
                z17 = z3;
                oeH2scV0n20 = oeH2scV0n4;
                z18 = Ads_z4;
                z19 = z5;
                oeH2scV0n21 = oeH2scV0n5;
                z20 = z6;
                oeH2scV0n22 = oeH2scV0n6;
                z21 = z7;
                oeH2scV0n23 = oeH2scV0n7;
                z22 = z8;
                oeH2scV0n24 = oeH2scV0n8;
                oeH2scV0n25 = oeH2scV0n9;
                z23 = z9;
                list6 = list3;
                list7 = list4;
                dlg4i8 = dlg4i3;
                list8 = list5;
                dlg4i9 = dlg4i4;
                str11 = str7;
                oeH2scV0n26 = oeH2scV0n10;
                oeH2scV0n27 = oeH2scV0n11;
                oeH2scV0n28 = oeH2scV0n12;
                oeH2scV0n29 = oeH2scV0n13;
                oeH2scV0n30 = oeH2scV0n14;
                str12 = str8;
                z24 = z10;
                j3 = j;
                dlg4i10 = dlg4i5;
                z25 = z11;
                oeH2scV0n31 = oeH2scV0n15;
                z26 = z12;
                oeH2scV0n32 = oeH2scV0n16;
                gQXct2 = gQXct;
                dlg4i11 = dlg4i6;
                oeH2scV0n33 = oeH2scV0n17;
                oeH2scV0n34 = oeH2scV0n18;
                j4 = j2;
                i67 = i2;
                z27 = z13;
                gDlMcAC2 = gDlMcAC;
                z28 = z14;
                xxxbs82 = xxxbs8;
                str13 = str10;
                oeH2scV0n35 = oeH2scV0n19;
                str14 = str5;
                dlg4i12 = dlg4i2;
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                    final int i144 = 2;
                    hZG6iE9 = new HZG6iE9() { // from class: MEoX7B
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i1322 = i144;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i1332 = i6;
                            int i1342 = i5;
                            int i1352 = i4;
                            int i1362 = i3;
                            switch (i1322) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                    int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                    ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n35, str13, str3, str4, str14, dlg4i7, i66, list2, str6, dlg4i12, z15, z16, z17, oeH2scV0n20, z18, z19, oeH2scV0n21, z20, oeH2scV0n22, z21, oeH2scV0n23, z22, oeH2scV0n24, oeH2scV0n25, z23, list6, list7, dlg4i8, list8, dlg4i9, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str12, z24, j3, dlg4i10, z25, oeH2scV0n31, z26, oeH2scV0n32, gQXct2, dlg4i11, oeH2scV0n33, oeH2scV0n34, j4, i67, z27, gDlMcAC2, z28, xxxbs82, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, YjE2wtb23, YjE2wtb24, i7, Ads_i8);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                    int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                    int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                    int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                    ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n35, str13, str3, str4, str14, dlg4i7, i66, list2, str6, dlg4i12, z15, z16, z17, oeH2scV0n20, z18, z19, oeH2scV0n21, z20, oeH2scV0n22, z21, oeH2scV0n23, z22, oeH2scV0n24, oeH2scV0n25, z23, list6, list7, dlg4i8, list8, dlg4i9, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str12, z24, j3, dlg4i10, z25, oeH2scV0n31, z26, oeH2scV0n32, gQXct2, dlg4i11, oeH2scV0n33, oeH2scV0n34, j4, i67, z27, gDlMcAC2, z28, xxxbs82, (PoseTrack_A9wpCYS) obj, YjE2wtb25, YjE2wtb26, YjE2wtb27, YjE2wtb28, i7, Ads_i8);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1362 | 1);
                                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1352);
                                    int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1342);
                                    int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i1332);
                                    ModelVideoImportPipeline.ul9uLJUM(str, list, map, oeH2scV0n, oeH2scV0n2, oeH2scV0n35, str13, str3, str4, str14, dlg4i7, i66, list2, str6, dlg4i12, z15, z16, z17, oeH2scV0n20, z18, z19, oeH2scV0n21, z20, oeH2scV0n22, z21, oeH2scV0n23, z22, oeH2scV0n24, oeH2scV0n25, z23, list6, list7, dlg4i8, list8, dlg4i9, str11, oeH2scV0n26, oeH2scV0n27, oeH2scV0n28, oeH2scV0n29, oeH2scV0n30, str12, z24, j3, dlg4i10, z25, oeH2scV0n31, z26, oeH2scV0n32, gQXct2, dlg4i11, oeH2scV0n33, oeH2scV0n34, j4, i67, z27, gDlMcAC2, z28, xxxbs82, (PoseTrack_A9wpCYS) obj, YjE2wtb29, YjE2wtb210, YjE2wtb211, YjE2wtb212, i7, Ads_i8);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    d1j8kzvblVar = v1apS;
                    d1j8kzvblVar.l844Z(hZG6iE9);
                    return;
                }
                return;
            }
        }
        i62 = Ads_i8 & 16777216;
        if (i62 == 0) {
        }
        i63 = Ads_i8 & 33554432;
        if (i63 == 0) {
        }
        i64 = Ads_i8 & 67108864;
        if (i64 == 0) {
        }
        i65 = i61 | 100663296;
        int i1252 = 0;
        if (!a9wpCYS2.EdgpIq(i12 & 1, ((i12 & 306783235) != 306783234 && (i22 & 306783379) == 306783378 && (i31 & 306783379) == 306783378 && (i42 & 306783379) == 306783378 && (i55 & 306783379) == 306783378 && (i65 & 38347923) == 38347922) ? false : true)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void v1apS(xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(719109196);
        int i2 = i | 6;
        int i3 = 0;
        int i4 = 2;
        int i5 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                context.getClass();
                Object obj2 = null;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("replace_media_fit", null);
                NwgEerz.ADIKda.getClass();
                Iterator it = NwgEerz.ETXmI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((NwgEerz) next).name(), string)) {
                        obj2 = next;
                        break;
                    }
                }
                NwgEerz nwgEerz = (NwgEerz) obj2;
                if (nwgEerz == null) {
                    nwgEerz = NwgEerz.AAWjF6fH;
                }
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(nwgEerz);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            String Qaj6kQjxm = clntcv2m.Qaj6kQjxm();
            NwgEerz nwgEerz2 = (NwgEerz) bcoboemnl.getValue();
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj) {
                NypfFTf2 = new cjz9J6(i3, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            dLG4I dlg4i = (dLG4I) NypfFTf2;
            boolean ADIKda3 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf3 == obj) {
                NypfFTf3 = new cjz9J6(i5, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj) {
                NypfFTf4 = new Graphics_Gae5Nh5(20);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            GDlMcAC gDlMcAC = (GDlMcAC) NypfFTf4;
            boolean ADIKda4 = a9wpCYS.ADIKda(context);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf5 == obj) {
                NypfFTf5 = new W8FEgu(context, bcoboemnl, 24);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            yzolvGg(Qaj6kQjxm, NwgEerz.ETXmI, nwgEerz2, dlg4i, dlg4i2, gDlMcAC, (dLG4I) NypfFTf5, a9wpCYS, 12779520);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new zYjMSV(xxxbs82, i, i4);
        }
    }

    public static /* synthetic */ boolean vMWSEP5G(long[] jArr) {
        long[] jArr2 = new long[11];
        System.arraycopy(jArr, 0, jArr2, 0, 10);
        EffectDef_q6Jrxn.IexGxNR(jArr2);
        byte[] DeqBrqJkz = EffectDef_q6Jrxn.DeqBrqJkz(jArr2);
        for (int i = 0; i < 32; i++) {
            if (DeqBrqJkz[i] != 0) {
                return true;
            }
        }
        return false;
    }

    public static float vm8bbaTX(float f) {
        return (float) (Math.log(f) / DExLHK.f6rOkeW);
    }

    public static final PKZt48 vnhhF08tq() {
        PKZt48 pKZt48 = qLct9R1Ik;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.InvertColors", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(12.0f, 4.81f, 12.0f, 19.0f);
        HFMOOd6dn2.l844Z(-3.31f, TimelineKeyframeEngine.ezDzCv6, -6.0f, -2.63f, -6.0f, -5.87f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.56f, 0.62f, -3.03f, 1.75f, -4.14f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 4.81f);
        HFMOOd6dn2.AAWjF6fH(6.35f, 7.56f);
        HFMOOd6dn2.pCMOplmOO(6.35f, 7.56f);
        HFMOOd6dn2.ul9uLJUM(4.9f, 8.99f, 4.0f, 10.96f, 4.0f, 13.13f);
        HFMOOd6dn2.ul9uLJUM(4.0f, 17.48f, 7.58f, 21.0f, 12.0f, 21.0f);
        HFMOOd6dn2.l844Z(4.42f, TimelineKeyframeEngine.ezDzCv6, 8.0f, -3.52f, 8.0f, -7.87f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.17f, -0.9f, -4.14f, -2.35f, -5.57f);
        HFMOOd6dn2.ADIKda(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        cJndfciT.kYyJL6z(HFMOOd6dn2, 12.0f, 2.0f, 6.35f, 7.56f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        qLct9R1Ik = whjgU2;
        return whjgU2;
    }

    public static final KkJzWQO w1oFEcp8(DataModel_ku1nCC8J ku1ncc8j) {
        KkJzWQO kkJzWQO = ku1ncc8j.ADIKda;
        kkJzWQO.getClass();
        return (KkJzWQO) PoseTrack_ZdhyOTyW9.rGxYDgGQl(kkJzWQO, ku1ncc8j);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable wDcZsq(nioH8zx nioh8zx, YwNa7r ywNa7r, ZoQjxgQI zoQjxgQI) {
        qYEF0C2cO qyef0c2co;
        int i;
        DataModel_EyVXRY eyVXRY;
        Throwable th;
        lbPc7RGt0 lbpc7rgt0;
        CancellationException ADIKda2;
        if (zoQjxgQI instanceof qYEF0C2cO) {
            qyef0c2co = (qYEF0C2cO) zoQjxgQI;
            int i2 = qyef0c2co.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qyef0c2co.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = qyef0c2co.AAWjF6fH;
                i = qyef0c2co.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    try {
                        YwNa7r pdTPe = new PdTPe(ywNa7r, eyVXRY2);
                        qyef0c2co.ADIKda = eyVXRY2;
                        qyef0c2co.QVd7WzeM = 1;
                        Object f6rOkeW2 = nioh8zx.f6rOkeW(pdTPe, qyef0c2co);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (f6rOkeW2 == chvqd) {
                            return chvqd;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        eyVXRY = eyVXRY2;
                        th = (Throwable) eyVXRY.ADIKda;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = qyef0c2co.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) eyVXRY.ADIKda;
                        if ((th == null && th.equals(th)) || ((lbpc7rgt0 = (lbPc7RGt0) qyef0c2co.getContext().O6GpiiET(Graphics_k91.VqSO4Lt)) != null && lbpc7rgt0.isCancelled() && (ADIKda2 = lbpc7rgt0.ADIKda()) != null && ADIKda2.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            AudioDecodeAAC_Merged.yzolvGg(th, th);
                            throw th;
                        }
                        AudioDecodeAAC_Merged.yzolvGg(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        qyef0c2co = new qYEF0C2cO(zoQjxgQI);
        Object obj2 = qyef0c2co.AAWjF6fH;
        i = qyef0c2co.QVd7WzeM;
        if (i != 0) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [DAKSJc, UI_wm1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [mZqYa7MrZ] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Integer] */
    public static final List wG8XtF(yCstJF ycstjf, Integer num, int i, Integer num2) {
        int i2;
        V4v3QFHZ v4v3QFHZ;
        if (ycstjf.LjzdkTaiR || ycstjf.K9OlLG() == 0) {
            return iSrlW8ZYG.ADIKda;
        }
        ?? dAKSJc = new DAKSJc(ycstjf);
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = ycstjf.v1apS;
            if (i2 < 0) {
                i2 = ycstjf.wDcZsq(i, ycstjf.whjgU);
            }
        }
        if (num == 0) {
            int HyZdy = ycstjf.ADIKda - ycstjf.HyZdy(ycstjf.qLct9R1Ik(i), ycstjf.whjgU);
            Gd97N gd97N = ycstjf.rj2oTU;
            num = Integer.valueOf(HyZdy + ((gd97N == null || (v4v3QFHZ = (V4v3QFHZ) gd97N.whjgU(i)) == null) ? 0 : v4v3QFHZ.whjgU));
        }
        while (i >= 0) {
            dAKSJc.xiLTFQbO(ycstjf.DeqBrqJkz(i), num);
            num = ycstjf.whjgU(i);
            if (i2 >= 0) {
                int i3 = i2;
                i2 = ycstjf.wDcZsq(i2, ycstjf.whjgU);
                i = i3;
            } else {
                i = i2;
            }
        }
        return (ArrayList) dAKSJc.ADIKda;
    }

    public static final void wZgCypW(boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-62263212);
        int i3 = i | (a9wpCYS2.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(ag92vGOx1, 34.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), Ads_z ? FLGa5.ezDzCv6(XcKdE5p6S.efpUr, 0.18f) : XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean z2 = ((i3 & 14) == 4) | ((i3 & Token.DOT) == 32);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new QVZ6rHbb6(8, dlg4i, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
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
            PoseTrack_kDhNd.f6rOkeW(EffectDef_r20.wDcZsq(), null, K1RHrz.wZgCypW(ag92vGOx1, 12.0f), Ads_z ? XcKdE5p6S.efpUr : XcKdE5p6S.nxY6Wnl, a9wpCYS2, 432, 0);
            i2 = 1;
            a9wpCYS2 = a9wpCYS;
            AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.HxfeV(), null, Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 3072, 1010);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new hIGUDEr(Ads_z, dlg4i, i, i2);
        }
    }

    public static final void whjgU(bcOBOeMNL bcoboemnl, U9XepNgT u9XepNgT, OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        Integer JDp16 = IfHYK.JDp16(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH);
        if (JDp16 != null) {
            ((ViP2EXHg) bcoboemnl2.getValue()).ul9uLJUM.invoke(Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(JDp16.intValue(), ((ViP2EXHg) bcoboemnl2.getValue()).ezDzCv6.ADIKda, ((ViP2EXHg) bcoboemnl2.getValue()).ezDzCv6.AAWjF6fH)));
        }
        bcoboemnl3.setValue(Boolean.FALSE);
        if (u9XepNgT != null) {
            ((Lig4Y) u9XepNgT).f6rOkeW();
        }
        oeH2scV0n.f6rOkeW();
    }

    public static byte[] y5Wb1RRUB(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) gl1.l844Z.f6rOkeW.rj2oTU("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] digest = messageDigest.digest();
        digest[0] = (byte) (digest[0] & 248);
        int i = digest[31] & Byte.MAX_VALUE;
        digest[31] = (byte) i;
        digest[31] = (byte) (i | 64);
        return digest;
    }

    public static final void yzolvGg(String str, List list, Object obj, dLG4I dlg4i, dLG4I dlg4i2, GDlMcAC gDlMcAC, dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        dLG4I dlg4i4;
        Object obj2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1292704663);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? a9wpCYS2.HFMOOd6dn(obj) : a9wpCYS2.ADIKda(obj) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS2.ADIKda(gDlMcAC) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i3) ? 1048576 : 524288;
        }
        int i3 = 12582912 & i;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        if (i3 == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(ag92vGOx1) ? 8388608 : 4194304;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (4793491 & i2) != 4793490)) {
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 12.0f, 8.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int i4 = i2;
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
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
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i4 & 14) | 24960, 0, 262122);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 8.0f));
            xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), false, new zlCKpv(22));
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW3);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH2, b4nhmkOZi4, -655497138, list);
            while (qLct9R1Ik2.hasNext()) {
                Object next = qLct9R1Ik2.next();
                String str2 = (String) dlg4i.invoke(next);
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(next, obj);
                boolean ADIKda2 = ((i4 & 3670016) == 1048576) | a9wpCYS.ADIKda(next);
                Object NypfFTf = a9wpCYS.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (ADIKda2 || NypfFTf == ss1Var) {
                    NypfFTf = new gcFEZC(0, dlg4i3, next);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf;
                int i5 = i4;
                boolean ADIKda3 = ((i5 & 896) == 256 || ((i5 & 512) != 0 && a9wpCYS.ADIKda(obj))) | ((i4 & 458752) == 131072) | a9wpCYS.ADIKda(next);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new M6ZM7EjC(17, gDlMcAC, next, obj);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                i4 = i5;
                LyrUgTu(str2, efpUr, oeH2scV0n, (dLG4I) NypfFTf2, new LayoutWeightElement(1.0f, true), a9wpCYS, 0);
            }
            obj2 = obj;
            dlg4i4 = dlg4i3;
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            PoseTrack_SOH0xex.whjgU((String) dlg4i2.invoke(obj2), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            dlg4i4 = dlg4i3;
            obj2 = obj;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_hHIvn(str, list, obj2, dlg4i, dlg4i2, gDlMcAC, dlg4i4, i);
        }
    }
}
