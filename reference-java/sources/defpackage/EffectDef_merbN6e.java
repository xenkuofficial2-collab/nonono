package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.lazy.layout.MediaCodec_X5PRUel;
import androidx.compose.material3.internal.ParentSemanticsNodeElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.eureka.keytools.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_merbN6e {
    public static final float AAWjF6fH;
    public static final h7SNN ADIKda;
    public static final h7SNN BeCsUfuE;
    public static PKZt48 DeqBrqJkz;
    public static final h7SNN ETXmI;
    public static final h7SNN HFMOOd6dn;
    public static final MLInfer_p40 HyZdy;
    public static final float IexGxNR;
    public static final float JDp16;
    public static final h7SNN K9OlLG;
    public static final float LjzdkTaiR;
    public static final h7SNN LyrUgTu;
    public static final h7SNN Nz1TwXGk;
    public static final float O6GpiiET;
    public static final float QVd7WzeM;
    public static final h7SNN UgSSdblux = h7SNN.rGxYDgGQl;
    public static final float VqSO4Lt;
    public static final h7SNN YjE2wtb2;
    public static final float efpUr;
    public static final PoseTrack_I5TUgJER ezDzCv6;
    public static v01 f6rOkeW;
    public static final float j8bBm6Bc;
    public static final a9 jFnKp;
    public static final h7SNN kYyJL6z;
    public static final PoseTrack_I5TUgJER l844Z;
    public static final DH5Fzgk lfEweIeJ;
    public static final DH5Fzgk nccOKIk2y;
    public static PKZt48 nxY6Wnl;
    public static final float pCMOplmOO;
    public static final h7SNN qLct9R1Ik;
    public static final float rDKpR1;
    public static final h7SNN rGxYDgGQl;
    public static final float rj2oTU;
    public static final h7SNN u7AVZt5;
    public static final PoseTrack_I5TUgJER ul9uLJUM;
    public static final h7SNN v1apS;
    public static final float wDcZsq;
    public static final float wG8XtF;
    public static final float wZgCypW;
    public static final PoseTrack_I5TUgJER whjgU;
    public static final int[] yzolvGg;

    static {
        byte Ads_b = 0;
        whjgU = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(9, Ads_b), false, -1522134258);
        ezDzCv6 = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(10, Ads_b), false, 1102703301);
        ul9uLJUM = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(11, Ads_b), false, -1132341498);
        l844Z = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(12, Ads_b), false, 927580999);
        h7SNN h7snn = h7SNN.K9OlLG;
        HFMOOd6dn = h7snn;
        pCMOplmOO = 0.1f;
        ADIKda = h7SNN.VqSO4Lt;
        AAWjF6fH = 0.38f;
        QVd7WzeM = 1.0f;
        ETXmI = h7SNN.yzolvGg;
        yzolvGg = new int[]{1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
        LyrUgTu = h7SNN.kYyJL6z;
        wZgCypW = 1.0f;
        K9OlLG = h7snn;
        VqSO4Lt = 0.38f;
        qLct9R1Ik = h7snn;
        rj2oTU = 0.12f;
        rGxYDgGQl = h7snn;
        O6GpiiET = 0.38f;
        h7SNN h7snn2 = h7SNN.efpUr;
        v1apS = h7snn2;
        LjzdkTaiR = 0.38f;
        kYyJL6z = h7snn2;
        u7AVZt5 = h7snn;
        DH5Fzgk dH5Fzgk = DH5Fzgk.ETXmI;
        nccOKIk2y = dH5Fzgk;
        efpUr = 28.0f;
        wG8XtF = 24.0f;
        YjE2wtb2 = h7SNN.LyrUgTu;
        wDcZsq = 40.0f;
        JDp16 = 32.0f;
        rDKpR1 = 2.0f;
        lfEweIeJ = dH5Fzgk;
        j8bBm6Bc = 52.0f;
        Nz1TwXGk = h7SNN.qLct9R1Ik;
        IexGxNR = 16.0f;
        BeCsUfuE = h7snn2;
        jFnKp = new a9(6);
        HyZdy = new MLInfer_p40(28);
    }

    public static final GXIrryl0 A05T2PMh(yuVIJjIt yuvijjit, long j, long j2, xIoW1C xiow1c, float f, long j3) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        float min = Math.min(Float.intBitsToFloat(i) / xiow1c.f6rOkeW, Float.intBitsToFloat(i2) / xiow1c.whjgU) * f;
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX(j, yuvijjit.f6rOkeW);
        if (vm8bbaTX == null) {
            return null;
        }
        long ADIKda2 = GXIrryl0.ADIKda(vm8bbaTX.f6rOkeW, min);
        float intBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        return new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(ADIKda2, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), j3));
    }

    public static final void AAWjF6fH(final XDTT9UA2s xDTT9UA2s, final boolean Ads_z, final fu4co fu4coVar, final boolean z2, long j, final float f, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        long j2;
        int i3;
        long j3;
        final boolean z3;
        a9wpCYS.tGbU5au(-466280168);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS.HFMOOd6dn(xDTT9UA2s) : a9wpCYS.ADIKda(xDTT9UA2s) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.l844Z(fu4coVar.ordinal()) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 1048576 : 524288;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (533651 & i2) != 533650)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                i3 = i2 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                a9wpCYS.VIhQS3();
                i3 = i2 & (-57345);
                j3 = j;
            }
            a9wpCYS.qLct9R1Ik();
            fu4co fu4coVar2 = fu4co.AAWjF6fH;
            fu4co fu4coVar3 = fu4co.ADIKda;
            if (Ads_z) {
                y2rNGlqb y2rnglqb = fKS6sdcdY.f6rOkeW;
                z3 = (fu4coVar == fu4coVar3 && !z2) || (fu4coVar == fu4coVar2 && z2);
            } else {
                y2rNGlqb y2rnglqb2 = fKS6sdcdY.f6rOkeW;
                z3 = (fu4coVar != fu4coVar3 || z2) && !(fu4coVar == fu4coVar2 && z2);
            }
            DKCE14bk dKCE14bk = z3 ? EffectDef_wUzRf.QVd7WzeM : EffectDef_wUzRf.AAWjF6fH;
            int i4 = i3 & 14;
            boolean pCMOplmOO2 = (i4 == 4 || ((i3 & 8) != 0 && a9wpCYS.ADIKda(xDTT9UA2s))) | ((i3 & Token.DOT) == 32) | a9wpCYS.pCMOplmOO(z3);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (pCMOplmOO2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new dLG4I() { // from class: KPHKxWW
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                        long f6rOkeW2 = XDTT9UA2s.this.f6rOkeW();
                        ve0l8zy8r.ETXmI(fKS6sdcdY.f6rOkeW, new qYf8e88(Ads_z ? FiT8uMoV.AAWjF6fH : FiT8uMoV.QVd7WzeM, f6rOkeW2, z3 ? DBrI6ZYu.ADIKda : DBrI6ZYu.QVd7WzeM, (9223372034707292159L & f6rOkeW2) != 9205357640488583168L));
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(NypfFTf);
            }
            long j4 = j3;
            DKCE14bk dKCE14bk2 = dKCE14bk;
            j2 = j4;
            l844Z(xDTT9UA2s, dKCE14bk2, EffectDef_ahYTF0COw.ABtCvv(1365123137, new ueAW6((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU), j2, z3, PoseTrack_JJERC.f6rOkeW(xxxbs8, false, (dLG4I) NypfFTf), xDTT9UA2s), a9wpCYS), a9wpCYS, i4 | 384);
        } else {
            a9wpCYS.VIhQS3();
            j2 = j;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final long j5 = j2;
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: wHKLqOE
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    EffectDef_merbN6e.AAWjF6fH(XDTT9UA2s.this, Ads_z, fu4coVar, z2, j5, f, xxxbs8, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0343, code lost:
    
        if (r1.equals("lddg") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0364, code lost:
    
        r25 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0358, code lost:
    
        if (r1.equals("Lnrd") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0361, code lost:
    
        if (r1.equals("linearDodge") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x06ee, code lost:
    
        if (r5.equals("Embs") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x06fa, code lost:
    
        r5 = 2.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x06f5, code lost:
    
        if (r5.equals("strokeEmboss") == false) goto L146;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List ABtCvv(DataModel_xFIPftT xfipftt, int i, LinkedHashSet linkedHashSet, DataModel_xFIPftT xfipftt2, LinkedHashMap linkedHashMap, ymziryV ymziryv) {
        GLRender_lv1 lv1Var;
        String str;
        Iterator it;
        float f;
        boolean Ads_z;
        ArrayList arrayList;
        boolean z2;
        Float f2;
        ArrayList arrayList2;
        DataModel_yluye yluyeVar;
        ArrayList arrayList3;
        float f3;
        float f4;
        n3SbmCd n3sbmcd;
        boolean z3;
        HyAptSK Je7HgT;
        String str2;
        if (ymziryv.qLct9R1Ik) {
            xfipftt.ADIKda++;
        }
        blLXY bllxy = ymziryv.VqSO4Lt;
        float f5 = 1.0f;
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        int i2 = 0;
        if (bllxy != null) {
            List list = bllxy.f6rOkeW;
            if (!list.isEmpty()) {
                int i3 = i;
                if (i3 < 1) {
                    i3 = 1;
                }
                float f6 = i3;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    sUn1HSqz sun1hsqz = (sUn1HSqz) it2.next();
                    boolean Ads_z4 = sun1hsqz instanceof xxUv2;
                    float UI_f7 = f5;
                    if (Ads_z4) {
                        Integer valueOf3 = Integer.valueOf(i2);
                        xxUv2 xxuv2 = (xxUv2) sun1hsqz;
                        it = it2;
                        n3SbmCd n3sbmcd2 = xxuv2.f6rOkeW;
                        f = f6;
                        Ads_z = Ads_z4;
                        yluyeVar = new DataModel_yluye(valueOf3, EffectDef_s4.Je7HgT("fill", new DataModel_yluye("colorR", Float.valueOf(n3sbmcd2.f6rOkeW)), new DataModel_yluye("colorG", Float.valueOf(n3sbmcd2.whjgU)), new DataModel_yluye("colorB", Float.valueOf(n3sbmcd2.ezDzCv6)), new DataModel_yluye("opacity", Float.valueOf(xxuv2.whjgU))));
                        f2 = valueOf;
                    } else {
                        it = it2;
                        f = f6;
                        Ads_z = Ads_z4;
                        if (sun1hsqz instanceof aIQup) {
                            aIQup aiqup = (aIQup) sun1hsqz;
                            n3SbmCd n3sbmcd3 = aiqup.f6rOkeW;
                            if (n3sbmcd3 != null && (n3sbmcd = aiqup.whjgU) != null) {
                                String str3 = aiqup.ezDzCv6;
                                if (!str3.equals("Lnr ")) {
                                    z3 = str3.equals("Rdl ");
                                }
                                DataModel_yluye yluyeVar2 = aiqup.UgSSdblux ? new DataModel_yluye(n3sbmcd, n3sbmcd3) : new DataModel_yluye(n3sbmcd3, n3sbmcd);
                                n3SbmCd n3sbmcd4 = (n3SbmCd) yluyeVar2.ADIKda;
                                n3SbmCd n3sbmcd5 = (n3SbmCd) yluyeVar2.AAWjF6fH;
                                float f8 = (aiqup.l844Z * 0.5f) / 100.0f;
                                float Ads_f9 = aiqup.pCMOplmOO;
                                Float valueOf4 = Float.valueOf(Ads_f9);
                                if (Math.abs(Ads_f9) > Float.MAX_VALUE) {
                                    valueOf4 = null;
                                }
                                float floatValue = ((valueOf4 != null ? valueOf4.floatValue() : TimelineKeyframeEngine.ezDzCv6) / 100.0f) + 0.5f;
                                float f10 = aiqup.ADIKda;
                                Float valueOf5 = Float.valueOf(f10);
                                if (Math.abs(f10) > Float.MAX_VALUE) {
                                    valueOf5 = null;
                                }
                                float floatValue2 = ((valueOf5 != null ? valueOf5.floatValue() : TimelineKeyframeEngine.ezDzCv6) / 100.0f) + 0.5f;
                                float f11 = aiqup.ul9uLJUM;
                                Float valueOf6 = Float.valueOf(f11);
                                if (Math.abs(f11) > Float.MAX_VALUE) {
                                    valueOf6 = null;
                                }
                                double floatValue3 = (valueOf6 != null ? valueOf6.floatValue() : 90.0f) * 0.017453292f;
                                float cos = ((float) Math.cos(floatValue3)) * f8;
                                float f12 = (-((float) Math.sin(floatValue3))) * f8;
                                List w1oFEcp8 = z3 ? oq9Xze3p.w1oFEcp8(Float.valueOf(floatValue), Float.valueOf(floatValue2), Float.valueOf(floatValue + f8), Float.valueOf(floatValue2)) : oq9Xze3p.w1oFEcp8(Float.valueOf(floatValue - cos), Float.valueOf(floatValue2 - f12), Float.valueOf(floatValue + cos), Float.valueOf(floatValue2 + f12));
                                Je7HgT = EffectDef_s4.Je7HgT("gradient_ramp", new DataModel_yluye("startX", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) w1oFEcp8.get(0)).floatValue(), -1.0f, 2.0f))), new DataModel_yluye("startY", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) w1oFEcp8.get(1)).floatValue(), -1.0f, 2.0f))), new DataModel_yluye("endX", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) w1oFEcp8.get(2)).floatValue(), -1.0f, 2.0f))), new DataModel_yluye("endY", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) w1oFEcp8.get(3)).floatValue(), -1.0f, 2.0f))), new DataModel_yluye("startR", Float.valueOf(n3sbmcd4.f6rOkeW)), new DataModel_yluye("startG", Float.valueOf(n3sbmcd4.whjgU)), new DataModel_yluye("startB", Float.valueOf(n3sbmcd4.ezDzCv6)), new DataModel_yluye("endR", Float.valueOf(n3sbmcd5.f6rOkeW)), new DataModel_yluye("endG", Float.valueOf(n3sbmcd5.whjgU)), new DataModel_yluye("endB", Float.valueOf(n3sbmcd5.ezDzCv6)), new DataModel_yluye("radial", Float.valueOf(z3 ? UI_f7 : TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("fitAlpha", valueOf), new DataModel_yluye("blendOriginal", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(UI_f7 - aiqup.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, UI_f7))));
                                if (Je7HgT == null) {
                                    f2 = valueOf;
                                    yluyeVar = new DataModel_yluye(1, Je7HgT);
                                } else {
                                    f2 = valueOf;
                                    arrayList = arrayList4;
                                }
                            }
                            Je7HgT = null;
                            if (Je7HgT == null) {
                            }
                        } else {
                            if (sun1hsqz instanceof kGgRRE) {
                                kGgRRE kggrre = (kGgRRE) sun1hsqz;
                                n3SbmCd n3sbmcd6 = kggrre.f6rOkeW;
                                arrayList = arrayList4;
                                DataModel_yluye yluyeVar3 = new DataModel_yluye("size", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(kggrre.ezDzCv6 / f, TimelineKeyframeEngine.ezDzCv6, 0.15f)));
                                DataModel_yluye yluyeVar4 = new DataModel_yluye("opacity", Float.valueOf(kggrre.whjgU));
                                DataModel_yluye yluyeVar5 = new DataModel_yluye("colorR", Float.valueOf(n3sbmcd6.f6rOkeW));
                                DataModel_yluye yluyeVar6 = new DataModel_yluye("colorG", Float.valueOf(n3sbmcd6.whjgU));
                                DataModel_yluye yluyeVar7 = new DataModel_yluye("colorB", Float.valueOf(n3sbmcd6.ezDzCv6));
                                String str4 = kggrre.ul9uLJUM;
                                if (str4 != null) {
                                    switch (str4.hashCode()) {
                                        case -2054137934:
                                            break;
                                        case 2373460:
                                            break;
                                        case 2436739:
                                            if (str4.equals("Nrml")) {
                                                f4 = 2.0f;
                                                break;
                                            }
                                            break;
                                        case 3316731:
                                            break;
                                    }
                                    yluyeVar = new DataModel_yluye(3, EffectDef_s4.Je7HgT("inner_glow", yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, yluyeVar7, new DataModel_yluye("blendMode", Float.valueOf(f4))));
                                }
                                f4 = TimelineKeyframeEngine.ezDzCv6;
                                yluyeVar = new DataModel_yluye(3, EffectDef_s4.Je7HgT("inner_glow", yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, yluyeVar7, new DataModel_yluye("blendMode", Float.valueOf(f4))));
                            } else {
                                arrayList = arrayList4;
                                if (sun1hsqz instanceof ItnTCu) {
                                    ItnTCu itnTCu = (ItnTCu) sun1hsqz;
                                    n3SbmCd n3sbmcd7 = itnTCu.f6rOkeW;
                                    if (n3sbmcd7 != null) {
                                        boolean equals = itnTCu.ul9uLJUM.equals("CtrF");
                                        float f13 = itnTCu.whjgU;
                                        if (equals) {
                                            f13 /= 2.0f;
                                        }
                                        yluyeVar = new DataModel_yluye(6, EffectDef_s4.Je7HgT("border", new DataModel_yluye("colorR", Float.valueOf(n3sbmcd7.f6rOkeW)), new DataModel_yluye("colorG", Float.valueOf(n3sbmcd7.whjgU)), new DataModel_yluye("colorB", Float.valueOf(n3sbmcd7.ezDzCv6)), new DataModel_yluye("width", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f13 / f, TimelineKeyframeEngine.ezDzCv6, 0.1f)))));
                                    } else {
                                        f2 = valueOf;
                                    }
                                } else {
                                    float f14 = 2.0f;
                                    if (sun1hsqz instanceof YbRjcLsw) {
                                        DataModel_yluye yluyeVar8 = new DataModel_yluye("threshold", valueOf2);
                                        YbRjcLsw ybRjcLsw = (YbRjcLsw) sun1hsqz;
                                        n3SbmCd n3sbmcd8 = ybRjcLsw.f6rOkeW;
                                        yluyeVar = new DataModel_yluye(7, EffectDef_s4.Je7HgT("glow", yluyeVar8, new DataModel_yluye("radius", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(ybRjcLsw.ezDzCv6 / (f * 0.25f), TimelineKeyframeEngine.ezDzCv6, 1.0f))), new DataModel_yluye("exposure", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(ybRjcLsw.whjgU * 1.4f, TimelineKeyframeEngine.ezDzCv6, 8.0f))), new DataModel_yluye("tintR", Float.valueOf(n3sbmcd8.f6rOkeW)), new DataModel_yluye("tintG", Float.valueOf(n3sbmcd8.whjgU)), new DataModel_yluye("tintB", Float.valueOf(n3sbmcd8.ezDzCv6)), new DataModel_yluye("tintEnabled", valueOf), new DataModel_yluye("tintAmount", valueOf)));
                                    } else {
                                        if (sun1hsqz instanceof wnVfe0ha) {
                                            wnVfe0ha wnvfe0ha = (wnVfe0ha) sun1hsqz;
                                            n3SbmCd n3sbmcd9 = wnvfe0ha.f6rOkeW;
                                            yluyeVar = new DataModel_yluye(8, EffectDef_s4.Je7HgT("drop_shadow", new DataModel_yluye("shadowR", Float.valueOf(n3sbmcd9.f6rOkeW)), new DataModel_yluye("shadowG", Float.valueOf(n3sbmcd9.whjgU)), new DataModel_yluye("shadowB", Float.valueOf(n3sbmcd9.ezDzCv6)), new DataModel_yluye("opacity", Float.valueOf(wnvfe0ha.whjgU)), new DataModel_yluye("direction", Float.valueOf((((wnvfe0ha.ezDzCv6 + 180.0f) % 360.0f) + 360.0f) % 360.0f)), new DataModel_yluye("distance", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(wnvfe0ha.ul9uLJUM / f, TimelineKeyframeEngine.ezDzCv6, 0.5f))), new DataModel_yluye("softness", Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(wnvfe0ha.l844Z / f, TimelineKeyframeEngine.ezDzCv6, 0.3f)))));
                                            z2 = false;
                                            f2 = valueOf;
                                            arrayList2 = arrayList5;
                                        } else {
                                            z2 = false;
                                            f2 = valueOf;
                                            if (sun1hsqz instanceof ZA65D) {
                                                ZA65D za65d = (ZA65D) sun1hsqz;
                                                n3SbmCd n3sbmcd10 = za65d.f6rOkeW;
                                                arrayList2 = arrayList5;
                                                yluyeVar = new DataModel_yluye(4, EffectDef_s4.Je7HgT("inner_shadow", new DataModel_yluye("blendMode", Float.valueOf(EffectDef_s4.Nz1TwXGk(1, za65d.ezDzCv6))), new DataModel_yluye("colorR", Float.valueOf(n3sbmcd10.f6rOkeW)), new DataModel_yluye("colorG", Float.valueOf(n3sbmcd10.whjgU)), new DataModel_yluye("colorB", Float.valueOf(n3sbmcd10.ezDzCv6)), new DataModel_yluye("opacity", Float.valueOf(za65d.whjgU)), new DataModel_yluye("useGlobalLight", valueOf2), new DataModel_yluye("angle", Float.valueOf(za65d.ul9uLJUM)), new DataModel_yluye("distance", Float.valueOf(za65d.l844Z)), new DataModel_yluye("choke", Float.valueOf(za65d.UgSSdblux)), new DataModel_yluye("size", Float.valueOf(za65d.HFMOOd6dn)), new DataModel_yluye("noise", Float.valueOf(za65d.pCMOplmOO))));
                                            } else {
                                                arrayList2 = arrayList5;
                                                if (sun1hsqz instanceof XRpd5a4RH) {
                                                    XRpd5a4RH xRpd5a4RH = (XRpd5a4RH) sun1hsqz;
                                                    n3SbmCd n3sbmcd11 = xRpd5a4RH.f6rOkeW;
                                                    yluyeVar = new DataModel_yluye(2, EffectDef_s4.Je7HgT("satin", new DataModel_yluye("blendMode", Float.valueOf(EffectDef_s4.Nz1TwXGk(1, xRpd5a4RH.ezDzCv6))), new DataModel_yluye("colorR", Float.valueOf(n3sbmcd11.f6rOkeW)), new DataModel_yluye("colorG", Float.valueOf(n3sbmcd11.whjgU)), new DataModel_yluye("colorB", Float.valueOf(n3sbmcd11.ezDzCv6)), new DataModel_yluye("opacity", Float.valueOf(xRpd5a4RH.whjgU)), new DataModel_yluye("angle", Float.valueOf(xRpd5a4RH.ul9uLJUM)), new DataModel_yluye("distance", Float.valueOf(xRpd5a4RH.l844Z)), new DataModel_yluye("size", Float.valueOf(xRpd5a4RH.UgSSdblux)), new DataModel_yluye("invert", Float.valueOf(xRpd5a4RH.HFMOOd6dn ? 1.0f : 0.0f))));
                                                } else if (sun1hsqz instanceof TC1DdAa) {
                                                    TC1DdAa tC1DdAa = (TC1DdAa) sun1hsqz;
                                                    String str5 = tC1DdAa.f6rOkeW;
                                                    n3SbmCd n3sbmcd12 = tC1DdAa.ETXmI;
                                                    n3SbmCd n3sbmcd13 = tC1DdAa.ADIKda;
                                                    if (str5.equals("strokeEmboss")) {
                                                        arrayList3 = arrayList2;
                                                        arrayList3.add("Stroke Emboss");
                                                    } else {
                                                        arrayList3 = arrayList2;
                                                    }
                                                    switch (str5.hashCode()) {
                                                        case -995193747:
                                                            break;
                                                        case 2163481:
                                                            break;
                                                        case 2468565:
                                                            if (str5.equals("OtrB")) {
                                                                f3 = 0.0f;
                                                                break;
                                                            }
                                                            f3 = 1.0f;
                                                            break;
                                                        case 2489305:
                                                            if (str5.equals("PlEb")) {
                                                                f3 = 3.0f;
                                                                break;
                                                            }
                                                            f3 = 1.0f;
                                                            break;
                                                        default:
                                                            f3 = 1.0f;
                                                            break;
                                                    }
                                                    arrayList2 = arrayList3;
                                                    DataModel_yluye yluyeVar9 = new DataModel_yluye("style", Float.valueOf(f3));
                                                    String str6 = tC1DdAa.whjgU;
                                                    if (str6.equals("PrBL")) {
                                                        f14 = 1.0f;
                                                    } else if (!str6.equals("Slmt")) {
                                                        f14 = 0.0f;
                                                    }
                                                    yluyeVar = new DataModel_yluye(5, EffectDef_s4.Je7HgT("bevel_emboss", yluyeVar9, new DataModel_yluye("technique", Float.valueOf(f14)), new DataModel_yluye("depth", Float.valueOf(tC1DdAa.ezDzCv6 / 100.0f)), new DataModel_yluye("direction", Float.valueOf(tC1DdAa.ul9uLJUM ? 0.0f : 1.0f)), new DataModel_yluye("size", Float.valueOf(tC1DdAa.l844Z)), new DataModel_yluye("soften", Float.valueOf(tC1DdAa.UgSSdblux)), new DataModel_yluye("useGlobalLight", valueOf2), new DataModel_yluye("angle", Float.valueOf(tC1DdAa.HFMOOd6dn)), new DataModel_yluye("altitude", Float.valueOf(tC1DdAa.pCMOplmOO)), new DataModel_yluye("highlightMode", Float.valueOf(EffectDef_s4.Nz1TwXGk(2, tC1DdAa.QVd7WzeM))), new DataModel_yluye("highlightR", Float.valueOf(n3sbmcd13.f6rOkeW)), new DataModel_yluye("highlightG", Float.valueOf(n3sbmcd13.whjgU)), new DataModel_yluye("highlightB", Float.valueOf(n3sbmcd13.ezDzCv6)), new DataModel_yluye("highlightOpacity", Float.valueOf(tC1DdAa.AAWjF6fH)), new DataModel_yluye("shadowMode", Float.valueOf(EffectDef_s4.Nz1TwXGk(1, tC1DdAa.LyrUgTu))), new DataModel_yluye("shadowR", Float.valueOf(n3sbmcd12.f6rOkeW)), new DataModel_yluye("shadowG", Float.valueOf(n3sbmcd12.whjgU)), new DataModel_yluye("shadowB", Float.valueOf(n3sbmcd12.ezDzCv6)), new DataModel_yluye("shadowOpacity", Float.valueOf(tC1DdAa.yzolvGg))));
                                                } else {
                                                    if (!(sun1hsqz instanceof EsMnyXbkx)) {
                                                        Analytics_hLre3N.ADIKda();
                                                        return null;
                                                    }
                                                    yluyeVar = null;
                                                }
                                            }
                                        }
                                        if (yluyeVar == null) {
                                            ArrayList arrayList6 = arrayList;
                                            arrayList6.add(yluyeVar);
                                            arrayList4 = arrayList6;
                                            it2 = it;
                                            f6 = f;
                                            arrayList5 = arrayList2;
                                        } else {
                                            ArrayList arrayList7 = arrayList;
                                            if (sun1hsqz instanceof EsMnyXbkx) {
                                                str2 = "Pattern Overlay";
                                            } else if (sun1hsqz instanceof aIQup) {
                                                str2 = "Gradient Overlay";
                                            } else if (sun1hsqz instanceof ItnTCu) {
                                                str2 = "Stroke";
                                            } else if (Ads_z) {
                                                str2 = "Color Overlay";
                                            } else if (sun1hsqz instanceof kGgRRE) {
                                                str2 = "Inner Glow";
                                            } else if (sun1hsqz instanceof YbRjcLsw) {
                                                str2 = "Outer Glow";
                                            } else if (sun1hsqz instanceof wnVfe0ha) {
                                                str2 = "Drop Shadow";
                                            } else if (sun1hsqz instanceof ZA65D) {
                                                str2 = "Inner Shadow";
                                            } else if (sun1hsqz instanceof XRpd5a4RH) {
                                                str2 = "Satin";
                                            } else {
                                                if (!(sun1hsqz instanceof TC1DdAa)) {
                                                    Analytics_hLre3N.ADIKda();
                                                    return null;
                                                }
                                                str2 = "Bevel and Emboss";
                                            }
                                            ArrayList arrayList8 = arrayList2;
                                            arrayList8.add(str2);
                                            arrayList4 = arrayList7;
                                            arrayList5 = arrayList8;
                                            it2 = it;
                                            f6 = f;
                                        }
                                        valueOf = f2;
                                        f5 = 1.0f;
                                        i2 = 0;
                                    }
                                }
                            }
                            f2 = valueOf;
                            arrayList2 = arrayList5;
                            z2 = false;
                            if (yluyeVar == null) {
                            }
                            valueOf = f2;
                            f5 = 1.0f;
                            i2 = 0;
                        }
                        arrayList2 = arrayList5;
                        yluyeVar = null;
                        z2 = false;
                        if (yluyeVar == null) {
                        }
                        valueOf = f2;
                        f5 = 1.0f;
                        i2 = 0;
                    }
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    z2 = false;
                    if (yluyeVar == null) {
                    }
                    valueOf = f2;
                    f5 = 1.0f;
                    i2 = 0;
                }
                ArrayList arrayList9 = arrayList5;
                List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList4, new sYPHYbc(2));
                ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                Iterator it3 = pKfbhz1.iterator();
                while (it3.hasNext()) {
                    arrayList10.add((HyAptSK) ((DataModel_yluye) it3.next()).AAWjF6fH);
                }
                ArrayList arrayList11 = new ArrayList();
                int size = arrayList10.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList10.get(i4);
                    i4++;
                    Set set = f60d5.f6rOkeW;
                    if (f60d5.f6rOkeW(((HyAptSK) obj).whjgU)) {
                        arrayList11.add(obj);
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList11.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList11.get(i5);
                    i5++;
                    HyAptSK hyAptSK = (HyAptSK) obj2;
                    List list2 = EffectDef_X5eGk7w.f6rOkeW;
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
                    if (whjgU2 == null || (str = whjgU2.whjgU) == null) {
                        str = hyAptSK.whjgU;
                    }
                    linkedHashSet2.add(str);
                }
                lv1Var = new GLRender_lv1(20, arrayList10, arrayList9, linkedHashSet2);
                List list3 = (List) lv1Var.AAWjF6fH;
                for (String str7 : (List) lv1Var.QVd7WzeM) {
                    Integer num = (Integer) linkedHashMap.get(str7);
                    linkedHashMap.put(str7, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
                kD6XDyk.rinpGNjq6((Set) lv1Var.ETXmI, linkedHashSet);
                xfipftt2.ADIKda = list3.size() + xfipftt2.ADIKda;
                return list3;
            }
        }
        int i6 = 20;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        lv1Var = new GLRender_lv1(i6, isrlw8zyg, isrlw8zyg, u3kuG.ADIKda);
        List list32 = (List) lv1Var.AAWjF6fH;
        while (r2.hasNext()) {
        }
        kD6XDyk.rinpGNjq6((Set) lv1Var.ETXmI, linkedHashSet);
        xfipftt2.ADIKda = list32.size() + xfipftt2.ADIKda;
        return list32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0266, code lost:
    
        if (r48.pCMOplmOO(false) != false) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0323  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(xxxBs8 xxxbs8, PoseTrack_SJR6O0 sjr6o0, ZYuSE2 zYuSE2, Avma1e avma1e, dM6j60 dm6j60, boolean Ads_z, UI_VipWXoCM vipWXoCM, satMbpofb satmbpofb, pTHZBN5D pthzbn5d, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        int i4;
        PoseTrack_SJR6O0 sjr6o02;
        boolean z2;
        boolean HFMOOd6dn2;
        Object fiskktnd;
        PoseTrack_SJR6O0 sjr6o03;
        b7eZw150 b7ezw150;
        boolean z3;
        boolean Ads_z4;
        wsZe3 wsze3;
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(708740370);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(sjr6o0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? a9wpCYS.HFMOOd6dn(zYuSE2) : a9wpCYS.ADIKda(zYuSE2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(avma1e) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(true) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(dm6j60) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(vipWXoCM) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(satmbpofb) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS.HFMOOd6dn(pthzbn5d) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            int i5 = i3 >> 3;
            int i6 = i5 & 14;
            int i7 = i6 | (i4 & Token.DOT);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            int Ads_i8 = i3;
            boolean z5 = (((i7 & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(sjr6o0)) || (i7 & 6) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (z5 || NypfFTf == obj) {
                Timeline_t78RT t78rt = Timeline_t78RT.rj2oTU;
                NypfFTf = new J6GPqv(0, 0, de0C1i.class, EffectDef_lpDEzQ097.rGxYDgGQl(new Billing_d7QC5z58(EffectDef_lpDEzQ097.rGxYDgGQl(new UeIFbT8(nxY6Wnl2, 14), t78rt), 8, sjr6o0), t78rt), ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;");
                a9wpCYS.IlzY9q(NypfFTf);
            }
            wsZe3 wsze32 = (wsZe3) NypfFTf;
            int UI_i9 = i6 | ((Ads_i8 >> 9) & Token.DOT);
            boolean z6 = ((((UI_i9 & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(sjr6o0)) || (UI_i9 & 6) == 4) | ((((UI_i9 & Token.DOT) ^ 48) > 32 && a9wpCYS.pCMOplmOO(false)) || (UI_i9 & 48) == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf2 == obj) {
                NypfFTf2 = new b7eZw150(sjr6o0);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            b7eZw150 b7ezw1502 = (b7eZw150) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            umLoksz umloksz = (umLoksz) NypfFTf3;
            Rj2299 rj2299 = (Rj2299) a9wpCYS.QVd7WzeM(RyRPy.HFMOOd6dn);
            Graphics_eUIIUBuip euiiubuip = !((Boolean) a9wpCYS.QVd7WzeM(RyRPy.v1apS)).booleanValue() ? wY8Af.f6rOkeW : null;
            int i10 = (Ads_i8 & 524272) | ((i4 << 18) & 3670016) | ((Ads_i8 >> 6) & 29360128);
            boolean z7 = ((((i10 & 896) ^ 384) > 256 && a9wpCYS.HFMOOd6dn(zYuSE2)) || (i10 & 384) == 256) | ((((i10 & Token.DOT) ^ 48) > 32 && a9wpCYS.HFMOOd6dn(sjr6o0)) || (i10 & 48) == 32) | ((((i10 & 7168) ^ 3072) > 2048 && a9wpCYS.HFMOOd6dn(avma1e)) || (i10 & 3072) == 2048);
            if (((57344 & i10) ^ 24576) <= 16384) {
            }
            if ((i10 & 24576) != 16384) {
                z2 = false;
                HFMOOd6dn2 = ((((i10 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(satmbpofb)) || (i10 & 12582912) == 8388608) | z7 | z2 | ((((458752 & i10) ^ 196608) <= 131072 && a9wpCYS.pCMOplmOO(true)) || (i10 & 196608) == 131072) | ((((i10 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.HFMOOd6dn(pthzbn5d)) || (i10 & 1572864) == 1048576) | a9wpCYS.HFMOOd6dn(rj2299);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (!HFMOOd6dn2 || NypfFTf4 == obj) {
                    sjr6o03 = sjr6o0;
                    b7ezw150 = b7ezw1502;
                    z3 = false;
                    Ads_z4 = true;
                    fiskktnd = new PoseTrack_fiSkkTNd(sjr6o03, avma1e, wsze32, zYuSE2, satmbpofb, pthzbn5d, umloksz, rj2299, euiiubuip);
                    wsze3 = wsze32;
                    a9wpCYS.IlzY9q(fiskktnd);
                } else {
                    fiskktnd = NypfFTf4;
                    b7ezw150 = b7ezw1502;
                    wsze3 = wsze32;
                    z3 = false;
                    Ads_z4 = true;
                    sjr6o03 = sjr6o0;
                }
                qqwvC3 qqwvc3 = (qqwvC3) fiskktnd;
                m2OfPOg7 m2ofpog7 = m2OfPOg7.ADIKda;
                if (Ads_z) {
                    a9wpCYS.rinpGNjq6(27639344);
                    a9wpCYS.VqSO4Lt(z3);
                    xxxbs82 = Ag92vGOx1.f6rOkeW;
                } else {
                    a9wpCYS.rinpGNjq6(27343139);
                    boolean z8 = (((i6 ^ 6) <= 4 || !a9wpCYS.HFMOOd6dn(sjr6o03)) && (i5 & 6) != 4) ? z3 : Ads_z4;
                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                    if (z8 || NypfFTf5 == obj) {
                        NypfFTf5 = new KrNyO(sjr6o03);
                        a9wpCYS.IlzY9q(NypfFTf5);
                    }
                    xxxbs82 = MediaCodec_X5PRUel.f6rOkeW((KrNyO) NypfFTf5, sjr6o03.LyrUgTu, m2ofpog7);
                    a9wpCYS.VqSO4Lt(z3);
                }
                sjr6o02 = sjr6o03;
                EffectDef_r20.ul9uLJUM(wsze3, androidx.compose.foundation.MediaCodec_X5PRUel.yzolvGg(MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(sjr6o03.QVd7WzeM).l844Z(sjr6o03.ETXmI), wsze3, b7ezw150, m2ofpog7, Ads_z).l844Z(xxxbs82).l844Z(sjr6o03.yzolvGg.ADIKda), sjr6o03, m2ofpog7, Ads_z, dm6j60, sjr6o03.UgSSdblux, false, vipWXoCM, null), sjr6o02.wZgCypW, qqwvc3, a9wpCYS, 0);
            }
            z2 = true;
            HFMOOd6dn2 = ((((i10 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(satmbpofb)) || (i10 & 12582912) == 8388608) | z7 | z2 | ((((458752 & i10) ^ 196608) <= 131072 && a9wpCYS.pCMOplmOO(true)) || (i10 & 196608) == 131072) | ((((i10 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.HFMOOd6dn(pthzbn5d)) || (i10 & 1572864) == 1048576) | a9wpCYS.HFMOOd6dn(rj2299);
            Object NypfFTf42 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2) {
            }
            sjr6o03 = sjr6o0;
            b7ezw150 = b7ezw1502;
            z3 = false;
            Ads_z4 = true;
            fiskktnd = new PoseTrack_fiSkkTNd(sjr6o03, avma1e, wsze32, zYuSE2, satmbpofb, pthzbn5d, umloksz, rj2299, euiiubuip);
            wsze3 = wsze32;
            a9wpCYS.IlzY9q(fiskktnd);
            qqwvC3 qqwvc32 = (qqwvC3) fiskktnd;
            m2OfPOg7 m2ofpog72 = m2OfPOg7.ADIKda;
            if (Ads_z) {
            }
            sjr6o02 = sjr6o03;
            EffectDef_r20.ul9uLJUM(wsze3, androidx.compose.foundation.MediaCodec_X5PRUel.yzolvGg(MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(sjr6o03.QVd7WzeM).l844Z(sjr6o03.ETXmI), wsze3, b7ezw150, m2ofpog72, Ads_z).l844Z(xxxbs82).l844Z(sjr6o03.yzolvGg.ADIKda), sjr6o03, m2ofpog72, Ads_z, dm6j60, sjr6o03.UgSSdblux, false, vipWXoCM, null), sjr6o02.wZgCypW, qqwvc32, a9wpCYS, 0);
        } else {
            sjr6o02 = sjr6o0;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new wwykPiQ(xxxbs8, sjr6o02, zYuSE2, avma1e, dm6j60, Ads_z, vipWXoCM, satmbpofb, pthzbn5d, dlg4i, i, i2);
        }
    }

    public static final void BeCsUfuE(Graphics_o35Jb o35jb, String str) {
        o35jb.QVd7WzeM(o35jb.AAWjF6fH - 1, "Trailing comma before the end Ads_of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static int DeqBrqJkz(int i) {
        int i2 = ((i % 360) + 360) % 360;
        if (i2 % 90 == 0) {
            return i2;
        }
        MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "output rotation must be a quarter turn, was "));
        return 0;
    }

    public static final void ETXmI(luC5pdV luc5pdv, Y1pAmPwcu y1pAmPwcu, umLoksz umloksz, boolean Ads_z, bcOBOeMNL bcoboemnl, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        luC5pdV luc5pdv2;
        int i2;
        a9wpCYS.tGbU5au(-1413720282);
        if ((i & 6) == 0) {
            luc5pdv2 = luc5pdv;
            i2 = (a9wpCYS.HFMOOd6dn(luc5pdv2) ? 4 : 2) | i;
        } else {
            luc5pdv2 = luc5pdv;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? a9wpCYS.HFMOOd6dn(y1pAmPwcu) : a9wpCYS.ADIKda(y1pAmPwcu) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(null) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(umloksz) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(bcoboemnl) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
        }
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            String string = ((Resources) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.ezDzCv6)).getString(R.string.tooltip_description);
            boolean ADIKda2 = ((i2 & Token.DOT) == 32 || ((i2 & 64) != 0 && a9wpCYS.ADIKda(y1pAmPwcu))) | ((i2 & 896) == 256) | a9wpCYS.ADIKda(umloksz) | ((458752 & i2) == 131072);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new GLRender_Liogb(i3, y1pAmPwcu, umloksz, bcoboemnl);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_M5fnhTK.f6rOkeW(luc5pdv2, (OeH2scV0n) NypfFTf, new Eq1ja(14, Ads_z), EffectDef_ahYTF0COw.ABtCvv(-1287705660, new PoseTrack_xxMXqPJ(string, i3, i5TUgJER), a9wpCYS), a9wpCYS, (i2 & 14) | 3072, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new mfQtOocA6(luc5pdv, y1pAmPwcu, umloksz, Ads_z, bcoboemnl, i5TUgJER, i, 0);
        }
    }

    public static final boolean EdgpIq(nKB2w2Gz nkb2w2gz) {
        if (nkb2w2gz instanceof T29XdsMg) {
            return true;
        }
        if (!(nkb2w2gz instanceof GbcY63jD)) {
            Analytics_hLre3N.ADIKda();
            return false;
        }
        List list = ((GbcY63jD) nkb2w2gz).whjgU;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (EdgpIq((nKB2w2Gz) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final zkiHvj3k HFMOOd6dn(f84bunf f84bunfVar) {
        return new zkiHvj3k("Value Ads_of type '" + f84bunfVar.f6rOkeW() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind Net_is '" + f84bunfVar.l844Z() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final CharSequence HyZdy(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static String IexGxNR(byte[] bArr) {
        int i;
        int i2;
        long length = bArr.length * 8;
        int i3 = 64;
        int length2 = bArr.length + 1 + ((120 - ((bArr.length + 1) % 64)) % 64);
        int i4 = length2 + 8;
        byte[] bArr2 = new byte[i4];
        int i5 = 0;
        vgE25n5N.QsFrG(bArr, bArr2, 0, 14);
        bArr2[bArr.length] = Byte.MIN_VALUE;
        int i6 = 0;
        while (true) {
            i = 7;
            if (i6 >= 8) {
                break;
            }
            bArr2[(7 + length2) - i6] = (byte) (length >>> (i6 * 8));
            i6++;
        }
        int[] iArr = new int[64];
        int i7 = 1779033703;
        int Ads_i8 = -1150833019;
        int UI_i9 = 1013904242;
        int i10 = 0;
        int i11 = -1521486534;
        int i12 = 1359893119;
        int i13 = -1694144372;
        int i14 = 528734635;
        int i15 = 1541459225;
        while (i10 < i4) {
            int i16 = i5;
            while (true) {
                if (i16 >= 16) {
                    break;
                }
                int i17 = (i16 * 4) + i10;
                iArr[i16] = ((bArr2[i17 + 1] & 255) << 16) | ((bArr2[i17] & 255) << 24) | ((bArr2[i17 + 2] & 255) << 8) | (bArr2[i17 + 3] & 255);
                i16++;
            }
            for (i2 = 16; i2 < i3; i2++) {
                int i18 = i2 - 15;
                int i19 = i2 - 2;
                iArr[i2] = iArr[i2 - 16] + ((iArr[i18] >>> 3) ^ (Integer.rotateRight(iArr[i18], i) ^ Integer.rotateRight(iArr[i18], 18))) + iArr[i2 - 7] + ((iArr[i19] >>> 10) ^ (Integer.rotateRight(iArr[i19], 17) ^ Integer.rotateRight(iArr[i19], 19)));
            }
            int i20 = i5;
            int DataModel_i21 = i7;
            int i22 = Ads_i8;
            int i23 = UI_i9;
            int i24 = i11;
            int i25 = i12;
            int i26 = i13;
            int i27 = i14;
            int i28 = i15;
            while (i20 < i3) {
                int rotateRight = i28 + ((Integer.rotateRight(i25, 6) ^ Integer.rotateRight(i25, 11)) ^ Integer.rotateRight(i25, 25)) + (((~i25) & i27) ^ (i25 & i26)) + yzolvGg[i20] + iArr[i20];
                int i29 = i24 + rotateRight;
                int rotateRight2 = rotateRight + ((Integer.rotateRight(DataModel_i21, 2) ^ Integer.rotateRight(DataModel_i21, 13)) ^ Integer.rotateRight(DataModel_i21, 22)) + (((DataModel_i21 & i22) ^ (DataModel_i21 & i23)) ^ (i22 & i23));
                i20++;
                int i30 = i22;
                i22 = DataModel_i21;
                DataModel_i21 = rotateRight2;
                i28 = i27;
                i27 = i26;
                i26 = i25;
                i25 = i29;
                i24 = i23;
                i23 = i30;
                i3 = 64;
            }
            i7 += DataModel_i21;
            Ads_i8 += i22;
            UI_i9 += i23;
            i11 += i24;
            i12 += i25;
            i13 += i26;
            i14 += i27;
            i15 += i28;
            i10 += 64;
            i3 = 64;
            i = 7;
            i5 = 0;
        }
        byte[] bArr3 = new byte[32];
        int[] iArr2 = {i7, Ads_i8, UI_i9, i11, i12, i13, i14, i15};
        int i31 = 0;
        int i32 = 0;
        while (i31 < 8) {
            int i33 = iArr2[i31];
            int i34 = i32 + 1;
            int i35 = i32 * 4;
            bArr3[i35] = (byte) (i33 >>> 24);
            bArr3[i35 + 1] = (byte) (i33 >>> 16);
            bArr3[i35 + 2] = (byte) (i33 >>> 8);
            bArr3[i35 + 3] = (byte) i33;
            i31++;
            i32 = i34;
        }
        StringBuilder sb = new StringBuilder(64);
        for (int i36 = 0; i36 < 32; i36++) {
            byte Ads_b = bArr3[i36];
            sb.append("0123456789abcdef".charAt((Ads_b & 255) >>> 4));
            sb.append("0123456789abcdef".charAt(Ads_b & 15));
        }
        return sb.toString();
    }

    public static final void Je7HgT(Graphics_o35Jb o35jb, Number number) {
        Graphics_o35Jb.ETXmI(o35jb, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
        throw null;
    }

    public static final xxxBs8 K9OlLG(xxxBs8 xxxbs8) {
        xxxbs8.getClass();
        return PoseTrack_xSvDYbMr.f6rOkeW(xxxbs8, RHta768t.f6rOkeW, PoseTrack_yxnojMprx.whjgU);
    }

    public static final bcOBOeMNL LjzdkTaiR(fz3a4 fz3a4Var, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        int i2 = 0;
        boolean Ads_z = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(fz3a4Var)) || (i & 6) == 4;
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (Ads_z || NypfFTf2 == ss1Var) {
            NypfFTf2 = new ncPadv(fz3a4Var, bcoboemnl, null, i2);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, fz3a4Var);
        return bcoboemnl;
    }

    public static synchronized v01 LyrUgTu(Context context) {
        v01 v01Var;
        synchronized (EffectDef_merbN6e.class) {
            try {
                if (f6rOkeW == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f6rOkeW = new v01(new xPgZWIjS(context, 1));
                }
                v01Var = f6rOkeW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a24 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x04f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x02f4  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UI_un0 NypfFTf(UI_uv0 uv0Var, String str, int i, int i2, AssetMgmt_rZXh6A5 rzxh6a5, qvLrDS qvlrds, ArrayList arrayList) {
        aHauiZ ahauiz;
        XhGVzhp xhGVzhp;
        Hi1J3CnOi hi1J3CnOi;
        XhGVzhp xhGVzhp2;
        XD4qzL8 xD4qzL8;
        String str2;
        List list;
        AssetMgmt_rZXh6A5 rzxh6a52;
        ArrayList arrayList2;
        MWhhDEnt[] mWhhDEntArr;
        XhGVzhp xhGVzhp3;
        MWhhDEnt mWhhDEnt;
        int i3;
        int i4;
        DataModel_xFIPftT xfipftt;
        LinkedHashSet linkedHashSet;
        LinkedHashMap linkedHashMap;
        DataModel_xFIPftT xfipftt2;
        DataModel_xFIPftT xfipftt3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i5;
        Hi1J3CnOi hi1J3CnOi2;
        XhGVzhp xhGVzhp4;
        uJBfz2bD ujbfz2bd;
        aHauiZ ahauiz2;
        MWhhDEnt mWhhDEnt2;
        ArrayList arrayList5;
        int i6;
        Hi1J3CnOi hi1J3CnOi3;
        MWhhDEnt mWhhDEnt3;
        zCQXb zcqxb;
        boolean Ads_z;
        zCQXb zcqxb2;
        K78uV k78uV;
        int i7;
        byte Ads_b;
        int Ads_i8;
        int UI_i9;
        byte[] bArr;
        int i10;
        byte b2;
        int i11;
        List list2;
        ArrayList arrayList6;
        vT1hd vt1hd;
        vT1hd vt1hd2;
        long kYyJL6z2;
        aHauiZ ahauiz3;
        int i12;
        Hi1J3CnOi hi1J3CnOi4;
        Hi1J3CnOi hi1J3CnOi5;
        boolean z2;
        Object qTFpCLH;
        String str3;
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        nS0ea41wi ns0ea41wi = new nS0ea41wi(uv0Var);
        uJBfz2bD ujbfz2bd2 = ns0ea41wi.f6rOkeW;
        boolean equals = ujbfz2bd2.f6rOkeW().equals("8BPS");
        XD4qzL8 xD4qzL82 = XD4qzL8.ADIKda;
        if (!equals) {
            throw new keeKZkM(xD4qzL82, "not a PSD");
        }
        int LjzdkTaiR2 = ujbfz2bd2.LjzdkTaiR();
        int i13 = 2;
        if (LjzdkTaiR2 != 1) {
            if (LjzdkTaiR2 != 2) {
                throw new keeKZkM(xD4qzL82, "unknown version");
            }
            throw new keeKZkM(XD4qzL8.AAWjF6fH, "PSB");
        }
        ujbfz2bd2.qLct9R1Ik(6L);
        int LjzdkTaiR3 = ujbfz2bd2.LjzdkTaiR();
        int ul9uLJUM2 = ujbfz2bd2.ul9uLJUM();
        int ul9uLJUM3 = ujbfz2bd2.ul9uLJUM();
        int LjzdkTaiR4 = ujbfz2bd2.LjzdkTaiR();
        int LjzdkTaiR5 = ujbfz2bd2.LjzdkTaiR();
        XD4qzL8 xD4qzL83 = XD4qzL8.wZgCypW;
        if (1 > LjzdkTaiR3 || LjzdkTaiR3 >= 57) {
            throw new keeKZkM(xD4qzL83, lwH0w.pCMOplmOO(LjzdkTaiR3, "channel count "));
        }
        String str4 = " x ";
        if (1 > ul9uLJUM3 || ul9uLJUM3 >= 30001 || 1 > ul9uLJUM2 || ul9uLJUM2 >= 30001) {
            throw new keeKZkM(xD4qzL83, lwH0w.AAWjF6fH("canvas ", ul9uLJUM3, " x ", ul9uLJUM2));
        }
        if (LjzdkTaiR4 != 8) {
            throw new keeKZkM(XD4qzL8.QVd7WzeM, v9PYFr2V.HFMOOd6dn(LjzdkTaiR4, "-bit"));
        }
        if (LjzdkTaiR5 != 3) {
            throw new keeKZkM(XD4qzL8.ETXmI, lwH0w.pCMOplmOO(LjzdkTaiR5, "colour mode "));
        }
        aHauiZ ahauiz4 = new aHauiZ(LjzdkTaiR3, ul9uLJUM3, ul9uLJUM2, LjzdkTaiR4, LjzdkTaiR5);
        ujbfz2bd2.qLct9R1Ik(ujbfz2bd2.kYyJL6z());
        long kYyJL6z3 = ujbfz2bd2.kYyJL6z();
        ujbfz2bd2.K9OlLG(kYyJL6z3, "image resources");
        long j = ujbfz2bd2.AAWjF6fH + kYyJL6z3;
        float f = 120.0f;
        while (j - ujbfz2bd2.AAWjF6fH >= 12 && ujbfz2bd2.f6rOkeW().equals("8BIM")) {
            int LjzdkTaiR6 = ujbfz2bd2.LjzdkTaiR();
            ujbfz2bd2.ADIKda(i13);
            int i14 = i13;
            long kYyJL6z4 = ujbfz2bd2.kYyJL6z();
            if (kYyJL6z4 > j - ujbfz2bd2.AAWjF6fH) {
                throw new keeKZkM(xD4qzL83, lwH0w.pCMOplmOO(LjzdkTaiR6, "image resource "));
            }
            if (LjzdkTaiR6 != 1037 || kYyJL6z4 < 4) {
                ujbfz2bd2.qLct9R1Ik(kYyJL6z4);
            } else {
                f = ujbfz2bd2.ul9uLJUM();
                ujbfz2bd2.qLct9R1Ik(kYyJL6z4 - 4);
            }
            if (kYyJL6z4 % 2 == 1 && ujbfz2bd2.AAWjF6fH < j) {
                ujbfz2bd2.qLct9R1Ik(1L);
            }
            i13 = i14;
        }
        int i15 = i13;
        ujbfz2bd2.rGxYDgGQl(j);
        ns0ea41wi.HFMOOd6dn = f;
        long j2 = ujbfz2bd2.AAWjF6fH + 4;
        long kYyJL6z5 = ujbfz2bd2.kYyJL6z();
        ujbfz2bd2.K9OlLG(kYyJL6z5, "layer and mask section");
        long j3 = kYyJL6z5 + j2;
        ns0ea41wi.ezDzCv6 = j3;
        long j4 = ujbfz2bd2.AAWjF6fH;
        long j5 = j3 - j4;
        XhGVzhp xhGVzhp5 = XhGVzhp.ETXmI;
        Hi1J3CnOi hi1J3CnOi6 = Hi1J3CnOi.ETXmI;
        XhGVzhp xhGVzhp6 = XhGVzhp.QVd7WzeM;
        XhGVzhp xhGVzhp7 = XhGVzhp.ADIKda;
        List list3 = iSrlW8ZYG.ADIKda;
        if (j5 > 4) {
            long kYyJL6z6 = ujbfz2bd2.kYyJL6z();
            XD4qzL8 xD4qzL84 = xD4qzL83;
            long j6 = ns0ea41wi.ezDzCv6;
            long j7 = ujbfz2bd2.AAWjF6fH;
            if (kYyJL6z6 > j6 - j7) {
                throw new keeKZkM(xD4qzL84, "layer info length");
            }
            ns0ea41wi.whjgU = j7 + kYyJL6z6;
            if (kYyJL6z6 < 2) {
                ahauiz = ahauiz4;
                xhGVzhp = xhGVzhp5;
                hi1J3CnOi = hi1J3CnOi6;
                str2 = " x ";
                xD4qzL8 = xD4qzL84;
                list2 = list3;
                xhGVzhp2 = xhGVzhp6;
            } else {
                int abs = Math.abs((int) ((short) ujbfz2bd2.LjzdkTaiR()));
                if (abs > 8000) {
                    throw new keeKZkM(xD4qzL84, lwH0w.pCMOplmOO(abs, "layer count "));
                }
                long j8 = 0;
                int i16 = 0;
                ArrayList arrayList7 = new ArrayList(abs);
                while (i16 < abs) {
                    int ul9uLJUM4 = ujbfz2bd2.ul9uLJUM();
                    int ul9uLJUM5 = ujbfz2bd2.ul9uLJUM();
                    int i17 = i16;
                    int ul9uLJUM6 = ujbfz2bd2.ul9uLJUM();
                    Hi1J3CnOi hi1J3CnOi7 = hi1J3CnOi6;
                    int ul9uLJUM7 = ujbfz2bd2.ul9uLJUM();
                    if (ul9uLJUM6 < ul9uLJUM4 || ul9uLJUM7 < ul9uLJUM5 || ul9uLJUM6 - ul9uLJUM4 > 120000 || ul9uLJUM7 - ul9uLJUM5 > 120000) {
                        throw new keeKZkM(xD4qzL84, "layer rect");
                    }
                    int LjzdkTaiR7 = ujbfz2bd2.LjzdkTaiR();
                    if (LjzdkTaiR7 > 56) {
                        throw new keeKZkM(xD4qzL84, lwH0w.pCMOplmOO(LjzdkTaiR7, "layer channel count "));
                    }
                    ArrayList arrayList8 = new ArrayList(LjzdkTaiR7);
                    int i18 = 0;
                    while (i18 < LjzdkTaiR7) {
                        arrayList8.add(new SY60JstO((short) ujbfz2bd2.LjzdkTaiR(), ujbfz2bd2.kYyJL6z()));
                        i18++;
                        ul9uLJUM4 = ul9uLJUM4;
                        ul9uLJUM6 = ul9uLJUM6;
                        str4 = str4;
                    }
                    int i19 = ul9uLJUM4;
                    int i20 = ul9uLJUM6;
                    String str5 = str4;
                    if (!ujbfz2bd2.f6rOkeW().equals("8BIM")) {
                        throw new keeKZkM(xD4qzL84, "blend signature");
                    }
                    String f6rOkeW2 = ujbfz2bd2.f6rOkeW();
                    int u7AVZt52 = ujbfz2bd2.u7AVZt5();
                    boolean z3 = ujbfz2bd2.u7AVZt5() != 0;
                    int u7AVZt53 = ujbfz2bd2.u7AVZt5();
                    ujbfz2bd2.u7AVZt5();
                    long kYyJL6z7 = ujbfz2bd2.kYyJL6z();
                    ujbfz2bd2.K9OlLG(kYyJL6z7, "layer extra data");
                    long j9 = ujbfz2bd2.AAWjF6fH + kYyJL6z7;
                    XhGVzhp xhGVzhp8 = xhGVzhp5;
                    long kYyJL6z8 = ujbfz2bd2.kYyJL6z();
                    int DataModel_i21 = abs;
                    ArrayList arrayList9 = arrayList7;
                    long j10 = ujbfz2bd2.AAWjF6fH;
                    if (kYyJL6z8 > j9 - j10) {
                        throw new keeKZkM(xD4qzL84, "mask data");
                    }
                    if (kYyJL6z8 != 0) {
                        long j11 = j10 + kYyJL6z8;
                        if (kYyJL6z8 < 18) {
                            ujbfz2bd2.qLct9R1Ik(kYyJL6z8);
                        } else {
                            int ul9uLJUM8 = ujbfz2bd2.ul9uLJUM();
                            int ul9uLJUM9 = ujbfz2bd2.ul9uLJUM();
                            int ul9uLJUM10 = ujbfz2bd2.ul9uLJUM();
                            int ul9uLJUM11 = ujbfz2bd2.ul9uLJUM();
                            int u7AVZt54 = ujbfz2bd2.u7AVZt5();
                            int u7AVZt55 = ujbfz2bd2.u7AVZt5();
                            vT1hd vt1hd3 = new vT1hd(ul9uLJUM8, ul9uLJUM9, ul9uLJUM10, ul9uLJUM11, u7AVZt54, (u7AVZt55 & 2) != 0, -2);
                            if (!arrayList8.isEmpty()) {
                                int size = arrayList8.size();
                                int i22 = 0;
                                while (i22 < size) {
                                    Object obj = arrayList8.get(i22);
                                    int i23 = i22 + 1;
                                    int i24 = ((SY60JstO) obj).f6rOkeW;
                                    arrayList6 = arrayList8;
                                    if (i24 == -3) {
                                        if (kYyJL6z8 >= 36) {
                                            if ((u7AVZt55 & 16) != 0) {
                                                int u7AVZt56 = ujbfz2bd2.u7AVZt5();
                                                if ((u7AVZt56 & 1) != 0) {
                                                    ujbfz2bd2.qLct9R1Ik(1L);
                                                }
                                                if ((u7AVZt56 & 2) != 0) {
                                                    ujbfz2bd2.qLct9R1Ik(8L);
                                                }
                                                if ((u7AVZt56 & 4) != 0) {
                                                    ujbfz2bd2.qLct9R1Ik(1L);
                                                }
                                                if ((u7AVZt56 & 8) != 0) {
                                                    ujbfz2bd2.qLct9R1Ik(8L);
                                                }
                                            }
                                            if (j11 - ujbfz2bd2.AAWjF6fH >= 18) {
                                                vt1hd = new vT1hd(ujbfz2bd2.ul9uLJUM(), ujbfz2bd2.ul9uLJUM(), ujbfz2bd2.ul9uLJUM(), ujbfz2bd2.ul9uLJUM(), ujbfz2bd2.u7AVZt5(), (ujbfz2bd2.u7AVZt5() & 2) != 0, -3);
                                                ujbfz2bd2.rGxYDgGQl(j11);
                                                if (vt1hd.ezDzCv6 >= vt1hd.f6rOkeW && vt1hd.ul9uLJUM >= vt1hd.whjgU) {
                                                    vt1hd2 = vt1hd;
                                                    kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                                                    if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                                                        throw new keeKZkM(xD4qzL84, "blending ranges");
                                                    }
                                                    ujbfz2bd2.qLct9R1Ik(kYyJL6z2);
                                                    String ADIKda2 = ujbfz2bd2.ADIKda(4);
                                                    Hi1J3CnOi hi1J3CnOi8 = Hi1J3CnOi.ADIKda;
                                                    String str6 = ADIKda2;
                                                    Hi1J3CnOi hi1J3CnOi9 = hi1J3CnOi8;
                                                    XhGVzhp xhGVzhp9 = xhGVzhp7;
                                                    String str7 = null;
                                                    blLXY bllxy = null;
                                                    int i25 = 255;
                                                    boolean Ads_z4 = false;
                                                    boolean z5 = false;
                                                    while (j9 - ujbfz2bd2.AAWjF6fH >= 12) {
                                                        String f6rOkeW3 = ujbfz2bd2.f6rOkeW();
                                                        if (!f6rOkeW3.equals("8BIM") && !f6rOkeW3.equals("8B64")) {
                                                            throw new keeKZkM(xD4qzL84, "additional info signature");
                                                        }
                                                        XD4qzL8 xD4qzL85 = xD4qzL84;
                                                        String f6rOkeW4 = ujbfz2bd2.f6rOkeW();
                                                        long kYyJL6z9 = ujbfz2bd2.kYyJL6z();
                                                        XhGVzhp xhGVzhp10 = xhGVzhp6;
                                                        long j12 = ujbfz2bd2.AAWjF6fH;
                                                        if (kYyJL6z9 > j9 - j12) {
                                                            throw new keeKZkM(xD4qzL85, H6OWkXZ5h.VqSO4Lt("additional info '", f6rOkeW4, "' length"));
                                                        }
                                                        long j13 = j12 + kYyJL6z9;
                                                        if (f6rOkeW4.equals("luni")) {
                                                            try {
                                                                i12 = ul9uLJUM5;
                                                                try {
                                                                    ahauiz3 = ahauiz4;
                                                                    byte b3 = 0;
                                                                    try {
                                                                        To5tjQ to5tjQ = new To5tjQ(ns0ea41wi.f6rOkeW.ETXmI(kYyJL6z9, 1048576L, "unicode name"), b3, b3);
                                                                        hi1J3CnOi4 = hi1J3CnOi8;
                                                                        try {
                                                                            qTFpCLH = new uJBfz2bD(to5tjQ, r0.length).nccOKIk2y();
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            qTFpCLH = new DataModel_QTFpCLH(th);
                                                                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                            }
                                                                            str3 = (String) qTFpCLH;
                                                                            if (str3 != null) {
                                                                                str6 = str3;
                                                                            }
                                                                            ujbfz2bd2.rGxYDgGQl(j13);
                                                                            hi1J3CnOi8 = hi1J3CnOi4;
                                                                            xhGVzhp6 = xhGVzhp10;
                                                                            ul9uLJUM5 = i12;
                                                                            ahauiz4 = ahauiz3;
                                                                            i15 = 2;
                                                                            xD4qzL84 = xD4qzL85;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        hi1J3CnOi4 = hi1J3CnOi8;
                                                                        qTFpCLH = new DataModel_QTFpCLH(th);
                                                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                        }
                                                                        str3 = (String) qTFpCLH;
                                                                        if (str3 != null) {
                                                                        }
                                                                        ujbfz2bd2.rGxYDgGQl(j13);
                                                                        hi1J3CnOi8 = hi1J3CnOi4;
                                                                        xhGVzhp6 = xhGVzhp10;
                                                                        ul9uLJUM5 = i12;
                                                                        ahauiz4 = ahauiz3;
                                                                        i15 = 2;
                                                                        xD4qzL84 = xD4qzL85;
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ahauiz3 = ahauiz4;
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                ahauiz3 = ahauiz4;
                                                                i12 = ul9uLJUM5;
                                                            }
                                                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                qTFpCLH = null;
                                                            }
                                                            str3 = (String) qTFpCLH;
                                                            if (str3 != null && str3.length() > 0) {
                                                                str6 = str3;
                                                            }
                                                        } else {
                                                            ahauiz3 = ahauiz4;
                                                            i12 = ul9uLJUM5;
                                                            hi1J3CnOi4 = hi1J3CnOi8;
                                                            if (f6rOkeW4.equals("lsct") || f6rOkeW4.equals("lsdk")) {
                                                                if (kYyJL6z9 >= 4) {
                                                                    int ul9uLJUM12 = ujbfz2bd2.ul9uLJUM();
                                                                    if (ul9uLJUM12 == 1) {
                                                                        hi1J3CnOi5 = Hi1J3CnOi.AAWjF6fH;
                                                                    } else if (ul9uLJUM12 != i15) {
                                                                        hi1J3CnOi9 = ul9uLJUM12 != 3 ? hi1J3CnOi4 : hi1J3CnOi7;
                                                                        if (kYyJL6z9 >= 12 && ujbfz2bd2.f6rOkeW().equals("8BIM")) {
                                                                            str7 = ujbfz2bd2.f6rOkeW();
                                                                        }
                                                                    } else {
                                                                        hi1J3CnOi5 = Hi1J3CnOi.QVd7WzeM;
                                                                    }
                                                                    hi1J3CnOi9 = hi1J3CnOi5;
                                                                    if (kYyJL6z9 >= 12) {
                                                                        str7 = ujbfz2bd2.f6rOkeW();
                                                                    }
                                                                }
                                                            } else if (f6rOkeW4.equals("iOpa")) {
                                                                if (kYyJL6z9 >= 1) {
                                                                    i25 = ujbfz2bd2.u7AVZt5();
                                                                }
                                                            } else if (f6rOkeW4.equals("lfx2")) {
                                                                try {
                                                                    bllxy = EffectDef_Vc02bE4.nxY6Wnl(ns0ea41wi.f6rOkeW.ETXmI(kYyJL6z9, 4194304L, "layer styles"), ns0ea41wi.HFMOOd6dn);
                                                                    z2 = z5;
                                                                } catch (keeKZkM unused) {
                                                                    bllxy = null;
                                                                    z2 = true;
                                                                }
                                                                z5 = z2;
                                                            } else if (f6rOkeW4.equals("vmsk") || f6rOkeW4.equals("vsms")) {
                                                                Ads_z4 = true;
                                                            } else if (nS0ea41wi.pCMOplmOO.contains(f6rOkeW4)) {
                                                                xhGVzhp9 = XhGVzhp.AAWjF6fH;
                                                            } else if (nS0ea41wi.ADIKda.contains(f6rOkeW4) && xhGVzhp9 == xhGVzhp7) {
                                                                xhGVzhp9 = xhGVzhp10;
                                                            }
                                                        }
                                                        ujbfz2bd2.rGxYDgGQl(j13);
                                                        hi1J3CnOi8 = hi1J3CnOi4;
                                                        xhGVzhp6 = xhGVzhp10;
                                                        ul9uLJUM5 = i12;
                                                        ahauiz4 = ahauiz3;
                                                        i15 = 2;
                                                        xD4qzL84 = xD4qzL85;
                                                    }
                                                    aHauiZ ahauiz5 = ahauiz4;
                                                    int i26 = ul9uLJUM5;
                                                    XD4qzL8 xD4qzL86 = xD4qzL84;
                                                    Hi1J3CnOi hi1J3CnOi10 = hi1J3CnOi8;
                                                    XhGVzhp xhGVzhp11 = xhGVzhp6;
                                                    ujbfz2bd2.rGxYDgGQl(j9);
                                                    ymziryV ymziryv = new ymziryV(i19, i26, i20, ul9uLJUM7, arrayList6, f6rOkeW2, u7AVZt52, z3, (u7AVZt53 & 2) != 0, vt1hd2, str6, hi1J3CnOi9, str7, i25, hi1J3CnOi9 != hi1J3CnOi10 ? xhGVzhp8 : xhGVzhp9, Ads_z4, bllxy, z5);
                                                    ArrayList arrayList10 = arrayList6;
                                                    int size2 = arrayList10.size();
                                                    long j14 = 0;
                                                    int i27 = 0;
                                                    while (i27 < size2) {
                                                        Object obj2 = arrayList10.get(i27);
                                                        i27++;
                                                        j14 += ((SY60JstO) obj2).whjgU;
                                                    }
                                                    j8 += j14;
                                                    arrayList9.add(ymziryv);
                                                    i16 = i17 + 1;
                                                    arrayList7 = arrayList9;
                                                    xhGVzhp6 = xhGVzhp11;
                                                    hi1J3CnOi6 = hi1J3CnOi7;
                                                    str4 = str5;
                                                    abs = DataModel_i21;
                                                    ahauiz4 = ahauiz5;
                                                    i15 = 2;
                                                    xD4qzL84 = xD4qzL86;
                                                    xhGVzhp5 = xhGVzhp8;
                                                }
                                                vt1hd2 = null;
                                                kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                                                if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                                                }
                                            }
                                        }
                                        vt1hd = vt1hd3;
                                        ujbfz2bd2.rGxYDgGQl(j11);
                                        if (vt1hd.ezDzCv6 >= vt1hd.f6rOkeW) {
                                            vt1hd2 = vt1hd;
                                            kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                                            if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                                            }
                                        }
                                        vt1hd2 = null;
                                        kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                                        if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                                        }
                                    } else {
                                        arrayList8 = arrayList6;
                                        i22 = i23;
                                    }
                                }
                            }
                            arrayList6 = arrayList8;
                            vt1hd = vt1hd3;
                            ujbfz2bd2.rGxYDgGQl(j11);
                            if (vt1hd.ezDzCv6 >= vt1hd.f6rOkeW) {
                            }
                            vt1hd2 = null;
                            kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                            if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                            }
                        }
                    }
                    arrayList6 = arrayList8;
                    vt1hd2 = null;
                    kYyJL6z2 = ujbfz2bd2.kYyJL6z();
                    if (kYyJL6z2 <= j9 - ujbfz2bd2.AAWjF6fH) {
                    }
                }
                ArrayList arrayList11 = arrayList7;
                ahauiz = ahauiz4;
                xhGVzhp = xhGVzhp5;
                hi1J3CnOi = hi1J3CnOi6;
                str2 = str4;
                xD4qzL8 = xD4qzL84;
                xhGVzhp2 = xhGVzhp6;
                if (j8 > ns0ea41wi.whjgU - ujbfz2bd2.AAWjF6fH) {
                    throw new keeKZkM(xD4qzL8, "channel data exceeds layer info");
                }
                list2 = arrayList11;
            }
            list = list2;
        } else {
            ahauiz = ahauiz4;
            xhGVzhp = xhGVzhp5;
            hi1J3CnOi = hi1J3CnOi6;
            xhGVzhp2 = xhGVzhp6;
            xD4qzL8 = xD4qzL83;
            str2 = " x ";
            ns0ea41wi.whjgU = j4;
            list = list3;
        }
        aHauiZ ahauiz6 = ahauiz;
        ns0ea41wi.l844Z = new WorkMgr_UtE8I3HR0(ahauiz6, 9, list);
        String NrZbcH = FrFCZD.NrZbcH(str, '.', str);
        if (FrFCZD.M2b6zB(NrZbcH)) {
            NrZbcH = str;
        }
        if (FrFCZD.M2b6zB(NrZbcH)) {
            NrZbcH = "PSD";
        }
        String str8 = NrZbcH;
        MWhhDEnt[] mWhhDEntArr2 = new MWhhDEnt[list.size()];
        if (list.isEmpty()) {
            WorkMgr_UtE8I3HR0 utE8I3HR0 = ns0ea41wi.l844Z;
            if (utE8I3HR0 == null) {
                EffectDef_kpF3wsvz.IlzY9q("structure");
                throw null;
            }
            aHauiZ ahauiz7 = (aHauiZ) utE8I3HR0.AAWjF6fH;
            int i28 = ahauiz7.whjgU;
            int i29 = ahauiz7.ezDzCv6;
            int i30 = ahauiz7.f6rOkeW;
            if (i28 * i29 > 16777216) {
                throw new keeKZkM(XD4qzL8.LyrUgTu, lwH0w.AAWjF6fH("composite ", i28, str2, i29));
            }
            ujbfz2bd2.rGxYDgGQl(ns0ea41wi.ezDzCv6);
            int LjzdkTaiR8 = ujbfz2bd2.LjzdkTaiR();
            int i31 = ahauiz7.whjgU;
            int i32 = ahauiz7.ezDzCv6;
            int min = Math.min(i30, 4);
            byte[][] bArr2 = new byte[min][];
            if (LjzdkTaiR8 == 0) {
                mWhhDEntArr = mWhhDEntArr2;
                xhGVzhp3 = xhGVzhp7;
                for (int i33 = 0; i33 < i30; i33++) {
                    if (i33 < min) {
                        int i34 = i31 * i32;
                        byte[] bArr3 = new byte[i34];
                        ujbfz2bd2.yzolvGg(i34, bArr3);
                        bArr2[i33] = bArr3;
                    } else {
                        ujbfz2bd2.qLct9R1Ik(i31 * i32);
                    }
                }
            } else {
                if (LjzdkTaiR8 != 1) {
                    if (LjzdkTaiR8 == 2 || LjzdkTaiR8 == 3) {
                        throw new keeKZkM(XD4qzL8.yzolvGg, "ZIP composite");
                    }
                    throw new keeKZkM(xD4qzL8, lwH0w.pCMOplmOO(LjzdkTaiR8, "composite compression "));
                }
                int i35 = i30 * i32;
                int[] iArr = new int[i35];
                for (int i36 = 0; i36 < i35; i36++) {
                    iArr[i36] = ujbfz2bd2.LjzdkTaiR();
                }
                int i37 = 0;
                int i38 = 0;
                while (i37 < i30) {
                    byte[] bArr4 = i37 < min ? new byte[i31 * i32] : null;
                    MWhhDEnt[] mWhhDEntArr3 = mWhhDEntArr2;
                    int i39 = 0;
                    while (i39 < i32) {
                        int i40 = i38 + 1;
                        int i41 = iArr[i38];
                        XhGVzhp xhGVzhp12 = xhGVzhp7;
                        if (bArr4 == null) {
                            ujbfz2bd2.qLct9R1Ik(i41);
                        } else {
                            ns0ea41wi.l844Z(i41, i39 * i31, i31, bArr4);
                        }
                        i39++;
                        i38 = i40;
                        xhGVzhp7 = xhGVzhp12;
                    }
                    XhGVzhp xhGVzhp13 = xhGVzhp7;
                    if (i37 < min) {
                        bArr2[i37] = bArr4;
                    }
                    i37++;
                    mWhhDEntArr2 = mWhhDEntArr3;
                    xhGVzhp7 = xhGVzhp13;
                }
                mWhhDEntArr = mWhhDEntArr2;
                xhGVzhp3 = xhGVzhp7;
            }
            int i42 = i31 * i32;
            byte[] bArr5 = (byte[]) vgE25n5N.K54fJgGL(0, bArr2);
            if (bArr5 == null) {
                bArr5 = new byte[i42];
            }
            byte[] bArr6 = bArr5;
            byte[] bArr7 = (byte[]) vgE25n5N.K54fJgGL(1, bArr2);
            if (bArr7 == null) {
                bArr7 = new byte[i42];
            }
            byte[] bArr8 = bArr7;
            byte[] bArr9 = (byte[]) vgE25n5N.K54fJgGL(2, bArr2);
            if (bArr9 == null) {
                bArr9 = new byte[i42];
            }
            rzxh6a52 = rzxh6a5;
            String qLct9R1Ik2 = rzxh6a52.qLct9R1Ik(new zCQXb(0, 0, i31, i32, bArr6, bArr8, bArr9, (byte[]) vgE25n5N.K54fJgGL(3, bArr2)));
            arrayList2 = arrayList;
            arrayList2.add(qLct9R1Ik2);
            mWhhDEnt = new MWhhDEnt(qLct9R1Ik2, new K78uV(0, 0, i31, i32), 1.0f, true);
        } else {
            rzxh6a52 = rzxh6a5;
            arrayList2 = arrayList;
            mWhhDEntArr = mWhhDEntArr2;
            xhGVzhp3 = xhGVzhp7;
            mWhhDEnt = null;
        }
        int size3 = list.size();
        MWhhDEnt mWhhDEnt4 = null;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        int i46 = 0;
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i43 < size3) {
            ymziryV ymziryv2 = (ymziryV) list.get(i43);
            int i50 = i43 + 1;
            ymziryV ymziryv3 = (ymziryV) BVWVeKmIb.rhcemTaC(list, i50);
            boolean z6 = ymziryv3 != null && ymziryv3.pCMOplmOO;
            XhGVzhp xhGVzhp14 = ymziryv2.wZgCypW;
            int DataModel_i51 = ymziryv2.f6rOkeW;
            int UI_i52 = ymziryv2.ezDzCv6;
            int i53 = size3;
            int i54 = ymziryv2.whjgU;
            int i55 = ymziryv2.ul9uLJUM;
            boolean z7 = ymziryv2.pCMOplmOO;
            XhGVzhp xhGVzhp15 = xhGVzhp3;
            int i56 = i43;
            XhGVzhp xhGVzhp16 = xhGVzhp2;
            boolean z8 = xhGVzhp14 == xhGVzhp15 || xhGVzhp14 == xhGVzhp16;
            xhGVzhp2 = xhGVzhp16;
            XhGVzhp xhGVzhp17 = xhGVzhp;
            if (xhGVzhp14 == xhGVzhp17) {
                ns0ea41wi.ezDzCv6(ymziryv2);
                if (z7) {
                    hi1J3CnOi2 = hi1J3CnOi;
                    if (ymziryv2.ETXmI != hi1J3CnOi2) {
                        i49++;
                    }
                } else {
                    hi1J3CnOi2 = hi1J3CnOi;
                }
            } else {
                hi1J3CnOi2 = hi1J3CnOi;
                if (!z8 || i55 - i54 <= 0 || UI_i52 - DataModel_i51 <= 0) {
                    xhGVzhp4 = xhGVzhp15;
                    xhGVzhp = xhGVzhp17;
                    ujbfz2bd = ujbfz2bd2;
                    ahauiz2 = ahauiz6;
                    MWhhDEnt mWhhDEnt5 = mWhhDEnt4;
                    mWhhDEnt2 = mWhhDEnt;
                    arrayList5 = arrayList2;
                    i6 = i50;
                    hi1J3CnOi3 = hi1J3CnOi2;
                    ns0ea41wi.ezDzCv6(ymziryv2);
                    i44++;
                    mWhhDEnt4 = !z7 ? null : mWhhDEnt5;
                } else if (nS0ea41wi.whjgU(ymziryv2)) {
                    ns0ea41wi.ezDzCv6(ymziryv2);
                    i45++;
                    if (z7) {
                        xhGVzhp4 = xhGVzhp15;
                        xhGVzhp = xhGVzhp17;
                        ujbfz2bd = ujbfz2bd2;
                        ahauiz2 = ahauiz6;
                        mWhhDEnt2 = mWhhDEnt;
                        arrayList5 = arrayList2;
                        i6 = i50;
                        hi1J3CnOi3 = hi1J3CnOi2;
                    }
                } else {
                    xhGVzhp = xhGVzhp17;
                    ArrayList arrayList12 = ymziryv2.l844Z;
                    ns0ea41wi.ul9uLJUM(ymziryv2);
                    if (i55 - i54 <= 0 || UI_i52 - DataModel_i51 <= 0 || nS0ea41wi.whjgU(ymziryv2)) {
                        ahauiz2 = ahauiz6;
                        mWhhDEnt3 = mWhhDEnt4;
                    } else {
                        if (arrayList12.isEmpty()) {
                            mWhhDEnt3 = mWhhDEnt4;
                        } else {
                            mWhhDEnt3 = mWhhDEnt4;
                            int size4 = arrayList12.size();
                            int i57 = 0;
                            while (i57 < size4) {
                                Object obj3 = arrayList12.get(i57);
                                int i58 = i57 + 1;
                                int i59 = size4;
                                int i60 = ((SY60JstO) obj3).f6rOkeW;
                                if (i60 < 0 || i60 >= 3) {
                                    mWhhDEnt = mWhhDEnt;
                                    i57 = i58;
                                    size4 = i59;
                                    i50 = i50;
                                    z6 = z6;
                                    hi1J3CnOi2 = hi1J3CnOi2;
                                    ahauiz6 = ahauiz6;
                                } else {
                                    int i61 = i55 - i54;
                                    int i62 = UI_i52 - DataModel_i51;
                                    int i63 = i61 * i62;
                                    vT1hd vt1hd4 = ymziryv2.AAWjF6fH;
                                    i6 = i50;
                                    vT1hd vt1hd5 = (vt1hd4 == null || vt1hd4.UgSSdblux) ? null : vt1hd4;
                                    int size5 = arrayList12.size();
                                    Ads_z = z6;
                                    byte[] bArr10 = null;
                                    byte[] bArr11 = null;
                                    byte[] bArr12 = null;
                                    byte[] bArr13 = null;
                                    byte[] bArr14 = null;
                                    int i64 = 0;
                                    while (i64 < size5) {
                                        Object obj4 = arrayList12.get(i64);
                                        int i65 = i64 + 1;
                                        int i66 = size5;
                                        SY60JstO sY60JstO = (SY60JstO) obj4;
                                        int i67 = sY60JstO.f6rOkeW;
                                        long j15 = sY60JstO.whjgU;
                                        Hi1J3CnOi hi1J3CnOi11 = hi1J3CnOi2;
                                        if (i67 == -1) {
                                            bArr14 = ns0ea41wi.f6rOkeW(j15, i61, i62);
                                        } else if (i67 == 0) {
                                            bArr10 = ns0ea41wi.f6rOkeW(j15, i61, i62);
                                        } else if (i67 != 1) {
                                            MWhhDEnt mWhhDEnt6 = mWhhDEnt;
                                            int i68 = i63;
                                            if (i67 != 2) {
                                                if (vt1hd5 != null && i67 == vt1hd5.HFMOOd6dn) {
                                                    int i69 = vt1hd5.ul9uLJUM;
                                                    int i70 = vt1hd5.whjgU;
                                                    if (i69 - i70 > 0) {
                                                        int i71 = vt1hd5.ezDzCv6;
                                                        int i72 = vt1hd5.f6rOkeW;
                                                        if (i71 - i72 > 0) {
                                                            bArr13 = ns0ea41wi.f6rOkeW(j15, i69 - i70, i71 - i72);
                                                        }
                                                    }
                                                }
                                                ujbfz2bd2.qLct9R1Ik(j15);
                                            } else {
                                                bArr12 = ns0ea41wi.f6rOkeW(j15, i61, i62);
                                            }
                                            i63 = i68;
                                            mWhhDEnt = mWhhDEnt6;
                                            i64 = i65;
                                            size5 = i66;
                                            hi1J3CnOi2 = hi1J3CnOi11;
                                        } else {
                                            bArr11 = ns0ea41wi.f6rOkeW(j15, i61, i62);
                                        }
                                        i64 = i65;
                                        size5 = i66;
                                        hi1J3CnOi2 = hi1J3CnOi11;
                                    }
                                    mWhhDEnt2 = mWhhDEnt;
                                    hi1J3CnOi3 = hi1J3CnOi2;
                                    int i73 = i63;
                                    zCQXb zcqxb3 = new zCQXb(ymziryv2.whjgU, ymziryv2.f6rOkeW, i61, i62, bArr10 == null ? new byte[i73] : bArr10, bArr11 == null ? new byte[i73] : bArr11, bArr12 == null ? new byte[i73] : bArr12, bArr14);
                                    int i74 = i61;
                                    int i75 = i62;
                                    if (bArr13 == null || vt1hd5 == null) {
                                        ahauiz2 = ahauiz6;
                                    } else {
                                        int i76 = vt1hd5.whjgU;
                                        int i77 = vt1hd5.ul9uLJUM;
                                        if (bArr14 == null) {
                                            bArr = new byte[i73];
                                            ahauiz2 = ahauiz6;
                                            Arrays.fill(bArr, 0, i73, (byte) -1);
                                        } else {
                                            ahauiz2 = ahauiz6;
                                            bArr = bArr14;
                                        }
                                        int i78 = vt1hd5.l844Z;
                                        int i79 = vt1hd5.f6rOkeW;
                                        int i80 = i78 & 255;
                                        int i81 = i77 - i76;
                                        int i82 = 0;
                                        while (i82 < i75) {
                                            int i83 = i82;
                                            int i84 = zcqxb3.whjgU + i83;
                                            int i85 = i75;
                                            boolean z9 = i84 >= i79 && i84 < vt1hd5.ezDzCv6;
                                            int i86 = i83 * i74;
                                            int i87 = 0;
                                            while (i87 < i74) {
                                                int i88 = i87;
                                                int i89 = zcqxb3.f6rOkeW + i88;
                                                if (!z9 || i89 < i76 || i89 >= i77) {
                                                    i10 = i74;
                                                    b2 = 255;
                                                    i11 = i80;
                                                } else {
                                                    i10 = i74;
                                                    b2 = 255;
                                                    i11 = bArr13[(i89 - i76) + ((i84 - i79) * i81)] & 255;
                                                }
                                                if (i11 != b2) {
                                                    int i90 = i86 + i88;
                                                    bArr[i90] = (byte) ((((bArr[i90] & b2) * i11) + Token.WITH) / b2);
                                                }
                                                i87 = i88 + 1;
                                                i74 = i10;
                                            }
                                            i82 = i83 + 1;
                                            i75 = i85;
                                        }
                                        zcqxb3.pCMOplmOO = bArr;
                                        zcqxb3.ADIKda = true;
                                    }
                                    zcqxb = zcqxb3;
                                    if (zcqxb != null) {
                                        i44++;
                                        mWhhDEnt4 = !z7 ? null : mWhhDEnt3;
                                        zcqxb2 = null;
                                    } else {
                                        mWhhDEnt4 = mWhhDEnt3;
                                        zcqxb2 = zcqxb;
                                    }
                                    if (zcqxb2 == null) {
                                        int i91 = zcqxb2.whjgU;
                                        int i92 = zcqxb2.f6rOkeW;
                                        if (zcqxb2.ADIKda) {
                                            i46++;
                                        }
                                        if (ymziryv2.K9OlLG && ymziryv2.wZgCypW == xhGVzhp15) {
                                            i47++;
                                        }
                                        float f2 = (ymziryv2.LyrUgTu / 255.0f) * (ymziryv2.HFMOOd6dn / 255.0f);
                                        boolean z10 = ymziryv2.ADIKda;
                                        boolean z11 = !z10;
                                        int i93 = zcqxb2.ezDzCv6;
                                        int i94 = zcqxb2.ul9uLJUM;
                                        K78uV k78uV2 = new K78uV(i92, i91, i93, i94);
                                        if (!z7) {
                                            xhGVzhp4 = xhGVzhp15;
                                            ujbfz2bd = ujbfz2bd2;
                                            mWhhDEnt4 = Ads_z ? new MWhhDEnt(k78uV2, zcqxb2.pCMOplmOO, f2, z11) : null;
                                        } else if (mWhhDEnt4 != null) {
                                            byte[] bArr15 = zcqxb2.pCMOplmOO;
                                            if (bArr15 == null) {
                                                int i95 = i93 * i94;
                                                byte[] bArr16 = new byte[i95];
                                                xhGVzhp4 = xhGVzhp15;
                                                ujbfz2bd = ujbfz2bd2;
                                                Arrays.fill(bArr16, 0, i95, (byte) -1);
                                                bArr15 = bArr16;
                                            } else {
                                                xhGVzhp4 = xhGVzhp15;
                                                ujbfz2bd = ujbfz2bd2;
                                            }
                                            K78uV k78uV3 = mWhhDEnt4.f6rOkeW;
                                            int i96 = 0;
                                            while (i96 < i94) {
                                                int i97 = i96;
                                                int i98 = (i91 + i96) - k78uV3.whjgU;
                                                int i99 = i97 * i93;
                                                int i100 = 0;
                                                while (i100 < i93) {
                                                    int i101 = i100;
                                                    int i102 = (i92 + i100) - k78uV3.f6rOkeW;
                                                    if (i98 >= 0) {
                                                        i7 = i91;
                                                        if (i98 >= k78uV3.ul9uLJUM || i102 < 0 || i102 >= (UI_i9 = k78uV3.ezDzCv6)) {
                                                            k78uV = k78uV3;
                                                        } else {
                                                            k78uV = k78uV3;
                                                            byte[] bArr17 = (byte[]) mWhhDEnt4.ul9uLJUM;
                                                            if (bArr17 != null) {
                                                                byte b4 = bArr17[(UI_i9 * i98) + i102];
                                                                Ads_b = 255;
                                                                Ads_i8 = b4 & 255;
                                                            } else {
                                                                Ads_b = 255;
                                                                Ads_i8 = 255;
                                                            }
                                                            if (Ads_i8 == Ads_b) {
                                                                int i103 = i99 + i101;
                                                                bArr15[i103] = (byte) ((((bArr15[i103] & Ads_b) * Ads_i8) + Token.WITH) / Ads_b);
                                                            }
                                                            i100 = i101 + 1;
                                                            i91 = i7;
                                                            k78uV3 = k78uV;
                                                        }
                                                    } else {
                                                        k78uV = k78uV3;
                                                        i7 = i91;
                                                    }
                                                    Ads_b = 255;
                                                    Ads_i8 = 0;
                                                    if (Ads_i8 == Ads_b) {
                                                    }
                                                    i100 = i101 + 1;
                                                    i91 = i7;
                                                    k78uV3 = k78uV;
                                                }
                                                i96 = i97 + 1;
                                                k78uV3 = k78uV3;
                                            }
                                            zcqxb2.pCMOplmOO = bArr15;
                                            f2 *= mWhhDEnt4.whjgU;
                                            i48++;
                                            z11 = !z10 && mWhhDEnt4.ezDzCv6;
                                        } else {
                                            xhGVzhp4 = xhGVzhp15;
                                            ujbfz2bd = ujbfz2bd2;
                                            i49++;
                                        }
                                        String qLct9R1Ik3 = rzxh6a52.qLct9R1Ik(zcqxb2);
                                        arrayList5 = arrayList;
                                        arrayList5.add(qLct9R1Ik3);
                                        mWhhDEntArr[i56] = new MWhhDEnt(qLct9R1Ik3, k78uV2, f2, z11);
                                    } else {
                                        arrayList5 = arrayList;
                                        xhGVzhp4 = xhGVzhp15;
                                        ujbfz2bd = ujbfz2bd2;
                                    }
                                }
                            }
                        }
                        ahauiz2 = ahauiz6;
                    }
                    mWhhDEnt2 = mWhhDEnt;
                    i6 = i50;
                    Ads_z = z6;
                    hi1J3CnOi3 = hi1J3CnOi2;
                    int size6 = arrayList12.size();
                    int i104 = 0;
                    while (i104 < size6) {
                        Object obj5 = arrayList12.get(i104);
                        i104++;
                        ujbfz2bd2.qLct9R1Ik(((SY60JstO) obj5).whjgU);
                    }
                    zcqxb = null;
                    if (zcqxb != null) {
                    }
                    if (zcqxb2 == null) {
                    }
                }
                arrayList2 = arrayList5;
                size3 = i53;
                mWhhDEnt = mWhhDEnt2;
                xhGVzhp3 = xhGVzhp4;
                ujbfz2bd2 = ujbfz2bd;
                i43 = i6;
                hi1J3CnOi = hi1J3CnOi3;
                ahauiz6 = ahauiz2;
            }
            xhGVzhp4 = xhGVzhp15;
            xhGVzhp = xhGVzhp17;
            ujbfz2bd = ujbfz2bd2;
            ahauiz2 = ahauiz6;
            mWhhDEnt2 = mWhhDEnt;
            arrayList5 = arrayList2;
            i6 = i50;
            hi1J3CnOi3 = hi1J3CnOi2;
            mWhhDEnt4 = null;
            arrayList2 = arrayList5;
            size3 = i53;
            mWhhDEnt = mWhhDEnt2;
            xhGVzhp3 = xhGVzhp4;
            ujbfz2bd2 = ujbfz2bd;
            i43 = i6;
            hi1J3CnOi = hi1J3CnOi3;
            ahauiz6 = ahauiz2;
        }
        aHauiZ ahauiz8 = ahauiz6;
        MWhhDEnt mWhhDEnt7 = mWhhDEnt;
        GbcY63jD gbcY63jD = new GbcY63jD(-1);
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(gbcY63jD);
        int size7 = list.size() - 1;
        if (size7 >= 0) {
            int i105 = 0;
            while (true) {
                int i106 = size7 - 1;
                int ordinal = ((ymziryV) list.get(size7)).ETXmI.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        if (ordinal != 3) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        if (i105 > 0) {
                            i105--;
                        } else if (arrayList13.size() > 1) {
                            arrayList13.remove(arrayList13.size() - 1);
                        }
                    } else if (arrayList13.size() > 32) {
                        i105++;
                    } else {
                        GbcY63jD gbcY63jD2 = new GbcY63jD(size7);
                        ((GbcY63jD) BVWVeKmIb.Kw4VCW3(arrayList13)).whjgU.add(gbcY63jD2);
                        arrayList13.add(gbcY63jD2);
                    }
                } else if (mWhhDEntArr[size7] != null) {
                    ((GbcY63jD) BVWVeKmIb.Kw4VCW3(arrayList13)).whjgU.add(new T29XdsMg(size7));
                }
                if (i106 < 0) {
                    break;
                }
                size7 = i106;
            }
        }
        ArrayList arrayList14 = new ArrayList();
        DataModel_xFIPftT xfipftt4 = new DataModel_xFIPftT();
        DataModel_xFIPftT xfipftt5 = new DataModel_xFIPftT();
        int i107 = 1;
        DataModel_xFIPftT xfipftt6 = new DataModel_xFIPftT();
        DataModel_xFIPftT xfipftt7 = new DataModel_xFIPftT();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String str9 = (String) qvlrds.invoke("group");
        arrayList14.add(vnhhF08tq(str9));
        long j16 = 5000;
        int i108 = ahauiz8.whjgU;
        int i109 = ahauiz8.ezDzCv6;
        if (mWhhDEnt7 != null) {
            String str10 = (String) qvlrds.invoke("img");
            rMiNPd rminpd = rMiNPd.IMAGE;
            String str11 = (String) mWhhDEnt7.ul9uLJUM;
            K78uV k78uV4 = mWhhDEnt7.f6rOkeW;
            wrznDVW wrzndvw = new wrznDVW(str10, str8, rminpd, new bDB2c(str11, k78uV4.ezDzCv6, k78uV4.ul9uLJUM, i107), null, false, null, 0L, j16, str9, null, false, false, false, null, null, null, null, null, false, null, 2096240);
            str9 = str9;
            arrayList14.add(new ksZRuAnGE(wrzndvw, (-i108) / 2.0f, (-i109) / 2.0f, 1.0f, true, null, list3));
            i4 = i109;
            i3 = i108;
            xfipftt = xfipftt4;
            linkedHashSet = linkedHashSet2;
            linkedHashMap = linkedHashMap2;
            arrayList4 = Timeline_xc1.LjzdkTaiR(str10);
            xfipftt2 = xfipftt5;
            xfipftt3 = xfipftt7;
            arrayList3 = arrayList14;
        } else {
            ArrayList UhKhm3qDn = UhKhm3qDn(list, mWhhDEntArr, qvlrds, arrayList14, i108, i109, xfipftt4, xfipftt5, xfipftt7, i2, linkedHashSet2, xfipftt6, linkedHashMap2, gbcY63jD.whjgU, str9);
            i3 = i108;
            i4 = i109;
            xfipftt = xfipftt4;
            linkedHashSet = linkedHashSet2;
            linkedHashMap = linkedHashMap2;
            xfipftt2 = xfipftt5;
            xfipftt3 = xfipftt7;
            arrayList3 = arrayList14;
            arrayList4 = UhKhm3qDn;
        }
        wrznDVW wrzndvw2 = new wrznDVW(str9, str8, rMiNPd.GROUP, new WqvhZ9(arrayList4, valueOf, valueOf, false, null, 24), null, false, null, 0L, j16, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
        String str12 = str9;
        arrayList3.set(0, new ksZRuAnGE(wrzndvw2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, true, null, list3));
        if (arrayList3.isEmpty()) {
            i5 = 0;
        } else {
            int size8 = arrayList3.size();
            int i110 = 0;
            int i111 = 0;
            while (i111 < size8) {
                Object obj6 = arrayList3.get(i111);
                i111++;
                if (((ksZRuAnGE) obj6).f6rOkeW.ezDzCv6 == rMiNPd.IMAGE && (i110 = i110 + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
            i5 = i110;
        }
        return new UI_un0(arrayList3, str12, new EhLcTT(str, i3, i4, i5, xfipftt.ADIKda, i44, i45, i46, i47, i48, i49, xfipftt2.ADIKda, xfipftt6.ADIKda, linkedHashMap, xfipftt3.ADIKda, linkedHashSet, i3 > i || i4 > i2));
    }

    public static final List Nz1TwXGk(KOgPpo kOgPpo, yuVIJjIt yuvijjit, long j, xIoW1C xiow1c, float f, long j2, float f2) {
        float f3;
        long j3;
        char c;
        float f4;
        List<DataModel_yluye> w1oFEcp8;
        String str;
        long floatToRawIntBits;
        KOgPpo kOgPpo2 = kOgPpo;
        float f5 = f2;
        String str2 = "2";
        if (kOgPpo2.l844Z()) {
            f3 = 0.5f;
            w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("light", new GXIrryl0((Float.floatToRawIntBits(kOgPpo2.yzolvGg("lightY") + 0.5f) & 4294967295L) | (Float.floatToRawIntBits(kOgPpo2.yzolvGg("lightX") + 0.5f) << 32))), new DataModel_yluye("center", new GXIrryl0((Float.floatToRawIntBits(kOgPpo2.yzolvGg("centerY") + 0.5f) & 4294967295L) | (Float.floatToRawIntBits(kOgPpo2.yzolvGg("centerX") + 0.5f) << 32))));
            j3 = 4294967295L;
            c = ' ';
            f4 = 0.0f;
        } else {
            f3 = 0.5f;
            if (kOgPpo2.UgSSdblux()) {
                long floatToRawIntBits2 = (Float.floatToRawIntBits(kOgPpo2.yzolvGg("centerY") + 0.5f) & 4294967295L) | (Float.floatToRawIntBits(kOgPpo2.yzolvGg("centerX") + 0.5f) << 32);
                float yzolvGg2 = (kOgPpo2.yzolvGg("aspect") * kOgPpo2.yzolvGg("radius")) / yuvijjit.ezDzCv6;
                j3 = 4294967295L;
                c = ' ';
                f4 = 0.0f;
                w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("center", new GXIrryl0(floatToRawIntBits2)), new DataModel_yluye("right", new GXIrryl0(GXIrryl0.pCMOplmOO(floatToRawIntBits2, (Float.floatToRawIntBits(yzolvGg2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)))), new DataModel_yluye("left", new GXIrryl0(GXIrryl0.HFMOOd6dn(floatToRawIntBits2, (Float.floatToRawIntBits(yzolvGg2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)))), new DataModel_yluye("bottom", new GXIrryl0(GXIrryl0.pCMOplmOO(floatToRawIntBits2, (Float.floatToRawIntBits(r2) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32)))), new DataModel_yluye("top", new GXIrryl0(GXIrryl0.HFMOOd6dn(floatToRawIntBits2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(r2) & 4294967295L)))));
            } else {
                j3 = 4294967295L;
                c = ' ';
                f4 = 0.0f;
                w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("1", new GXIrryl0((Float.floatToRawIntBits(kOgPpo2.yzolvGg("y1") + 0.5f) & 4294967295L) | (Float.floatToRawIntBits(kOgPpo2.yzolvGg("x1") + 0.5f) << 32))), new DataModel_yluye("2", new GXIrryl0((Float.floatToRawIntBits(kOgPpo2.yzolvGg("x2") + 0.5f) << 32) | (Float.floatToRawIntBits(kOgPpo2.yzolvGg("y2") + 0.5f) & 4294967295L))));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (DataModel_yluye yluyeVar : w1oFEcp8) {
            String str3 = (String) yluyeVar.ADIKda;
            long j4 = ((GXIrryl0) yluyeVar.AAWjF6fH).f6rOkeW;
            GXIrryl0 A05T2PMh = A05T2PMh(yuvijjit, j4, j, xiow1c, f, j2);
            DataModel_ghIqyIBc ghiqyibc = A05T2PMh != null ? new DataModel_ghIqyIBc(str3, new GXIrryl0(j4), new GXIrryl0(A05T2PMh.f6rOkeW)) : null;
            if (ghiqyibc != null) {
                arrayList.add(ghiqyibc);
            }
        }
        DataModel_ghIqyIBc ghiqyibc2 = (DataModel_ghIqyIBc) BVWVeKmIb.Jtx7w0m(arrayList);
        if (ghiqyibc2 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        long j5 = ((GXIrryl0) ghiqyibc2.QVd7WzeM).f6rOkeW;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            int i2 = i + 1;
            DataModel_ghIqyIBc ghiqyibc3 = (DataModel_ghIqyIBc) obj;
            String str4 = (String) ghiqyibc3.ADIKda;
            long j6 = ((GXIrryl0) ghiqyibc3.AAWjF6fH).f6rOkeW;
            long j7 = ((GXIrryl0) ghiqyibc3.QVd7WzeM).f6rOkeW;
            ArrayList arrayList3 = arrayList;
            int i3 = size;
            long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j7, j5);
            boolean Ads_z = ((kOgPpo2.UgSSdblux() && !EffectDef_kpF3wsvz.efpUr(str4, "center")) || ((!kOgPpo2.UgSSdblux() && EffectDef_kpF3wsvz.efpUr(str4, str2)) || (kOgPpo2.l844Z() && EffectDef_kpF3wsvz.efpUr(str4, "center")))) && GXIrryl0.l844Z(HFMOOd6dn2) < f5;
            float f6 = f3;
            if (GXIrryl0.l844Z(HFMOOd6dn2) > 0.001f) {
                floatToRawIntBits = GXIrryl0.ezDzCv6(HFMOOd6dn2, GXIrryl0.l844Z(HFMOOd6dn2));
                str = str2;
            } else {
                str = str2;
                floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << c) | (Float.floatToRawIntBits(f4) & j3);
            }
            long pCMOplmOO2 = Ads_z ? GXIrryl0.pCMOplmOO(j5, GXIrryl0.ADIKda(floatToRawIntBits, f5)) : j7;
            float UI_f7 = f5 * f6;
            arrayList2.add(new Q0spTb(j6, str4, j7, (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (pCMOplmOO2 >> c)), UI_f7, Math.max(UI_f7, Float.intBitsToFloat((int) (j >> c)) - UI_f7))) << c) | (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (pCMOplmOO2 & j3)), UI_f7, Math.max(UI_f7, Float.intBitsToFloat((int) (j & j3)) - UI_f7))) & j3)));
            kOgPpo2 = kOgPpo;
            i = i2;
            size = i3;
            f5 = f2;
            arrayList = arrayList3;
            f3 = f6;
            str2 = str;
        }
        return arrayList2;
    }

    public static void O6GpiiET(Object obj, String str) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn(str.concat(" must not be null"));
    }

    public static final void QVd7WzeM(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, boolean Ads_z) {
        int i2;
        a9wpCYS.tGbU5au(2111672474);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16) | (a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            y2rNGlqb y2rnglqb = fKS6sdcdY.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, EffectDef_wMIEmhTEE.JYycKj(K1RHrz.K9OlLG(xxxbs8, 25.0f, 25.0f), new PoseTrack_OVQN85(oeH2scV0n, Ads_z)));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new pc8ZaA(xxxbs8, oeH2scV0n, Ads_z, i);
        }
    }

    public static final zkiHvj3k UgSSdblux(Number number, String str) {
        return new zkiHvj3k("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It Net_is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) HyZdy(str, -1)));
    }

    public static final ArrayList UhKhm3qDn(List list, MWhhDEnt[] mWhhDEntArr, qvLrDS qvlrds, ArrayList arrayList, int i, int i2, DataModel_xFIPftT xfipftt, DataModel_xFIPftT xfipftt2, DataModel_xFIPftT xfipftt3, int i3, LinkedHashSet linkedHashSet, DataModel_xFIPftT xfipftt4, LinkedHashMap linkedHashMap, List list2, String str) {
        List list3 = list;
        qvLrDS qvlrds2 = qvlrds;
        ArrayList arrayList2 = arrayList;
        DataModel_xFIPftT xfipftt5 = xfipftt;
        DataModel_xFIPftT xfipftt6 = xfipftt2;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            nKB2w2Gz nkb2w2gz = (nKB2w2Gz) it.next();
            if (EdgpIq(nkb2w2gz)) {
                long j = 5000;
                int i4 = 1;
                if (nkb2w2gz instanceof T29XdsMg) {
                    int i5 = ((T29XdsMg) nkb2w2gz).f6rOkeW;
                    ymziryV ymziryv = (ymziryV) list3.get(i5);
                    MWhhDEnt mWhhDEnt = mWhhDEntArr[i5];
                    mWhhDEnt.getClass();
                    K78uV k78uV = mWhhDEnt.f6rOkeW;
                    String str2 = (String) qvlrds2.invoke("img");
                    arrayList3.add(str2);
                    String str3 = ymziryv.QVd7WzeM;
                    if (FrFCZD.M2b6zB(str3)) {
                        str3 = lwH0w.pCMOplmOO(i5 + 1, "Layer ");
                    }
                    arrayList2.add(new ksZRuAnGE(new wrznDVW(str2, str3, rMiNPd.IMAGE, new bDB2c((String) mWhhDEnt.ul9uLJUM, k78uV.ezDzCv6, k78uV.ul9uLJUM, i4), null, false, null, 0L, j, str, null, false, false, false, null, null, null, null, null, false, null, 2096240), k78uV.f6rOkeW - (i / 2.0f), k78uV.whjgU - (i2 / 2.0f), mWhhDEnt.whjgU, mWhhDEnt.ezDzCv6, w1oFEcp8(xfipftt6, ymziryv.UgSSdblux), ABtCvv(xfipftt3, i3, linkedHashSet, xfipftt4, linkedHashMap, ymziryv)));
                } else {
                    if (!(nkb2w2gz instanceof GbcY63jD)) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    GbcY63jD gbcY63jD = (GbcY63jD) nkb2w2gz;
                    ymziryV ymziryv2 = (ymziryV) list3.get(gbcY63jD.f6rOkeW);
                    String str4 = (String) qvlrds2.invoke("group");
                    arrayList3.add(str4);
                    xfipftt5.ADIKda++;
                    int size = arrayList2.size();
                    arrayList2.add(vnhhF08tq(str4));
                    ArrayList arrayList4 = arrayList3;
                    ArrayList UhKhm3qDn = UhKhm3qDn(list3, mWhhDEntArr, qvlrds2, arrayList2, i, i2, xfipftt5, xfipftt6, xfipftt3, i3, linkedHashSet, xfipftt4, linkedHashMap, gbcY63jD.whjgU, str4);
                    ArrayList arrayList5 = arrayList2;
                    DataModel_xFIPftT xfipftt7 = xfipftt6;
                    String str5 = ymziryv2.QVd7WzeM;
                    if (FrFCZD.M2b6zB(str5)) {
                        str5 = "Group";
                    }
                    wrznDVW wrzndvw = new wrznDVW(str4, str5, rMiNPd.GROUP, new WqvhZ9(UhKhm3qDn, null, null, false, null, 30), null, false, null, 0L, j, str, null, false, false, false, null, null, null, null, null, false, null, 2096240);
                    float f = ymziryv2.HFMOOd6dn / 255.0f;
                    boolean Ads_z = !ymziryv2.ADIKda;
                    String str6 = ymziryv2.yzolvGg;
                    if (str6 == null) {
                        str6 = ymziryv2.UgSSdblux;
                    }
                    arrayList5.set(size, new ksZRuAnGE(wrzndvw, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, Ads_z, w1oFEcp8(xfipftt7, str6), ABtCvv(xfipftt3, i3, linkedHashSet, xfipftt4, linkedHashMap, ymziryv2)));
                    list3 = list;
                    qvlrds2 = qvlrds;
                    xfipftt5 = xfipftt;
                    arrayList2 = arrayList5;
                    xfipftt6 = xfipftt7;
                    arrayList3 = arrayList4;
                }
            } else {
                list3 = list;
                qvlrds2 = qvlrds;
                xfipftt5 = xfipftt;
            }
        }
        return arrayList3;
    }

    public static final float VqSO4Lt(PoseTrack_A9wpCYS a9wpCYS) {
        RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        int i = PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).ul9uLJUM.l844Z().ul9uLJUM - PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).l844Z.l844Z().ul9uLJUM;
        if (i < 0) {
            i = 0;
        }
        return rIs4oPKOG.UhKhm3qDn(i);
    }

    public static void YjE2wtb2() {
        ixiNe ixine = ixiNe.ADIKda;
    }

    public static final void ezDzCv6(KOgPpo kOgPpo, yuVIJjIt yuvijjit, xIoW1C xiow1c, float f, long j, HZG6iE9 hZG6iE9, dLG4I dlg4i, xxxBs8 xxxbs8, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        float f2;
        long j3;
        xxxBs8 xxxbs82;
        d1j8kzvbl v1apS2;
        UdjJ6wawk udjJ6wawk;
        String str;
        PoseTrack_A9wpCYS a9wpCYS2;
        Ag92vGOx1 ag92vGOx1;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        kOgPpo.getClass();
        String str2 = kOgPpo.ezDzCv6;
        String str3 = kOgPpo.whjgU;
        String str4 = kOgPpo.f6rOkeW;
        yuvijjit.getClass();
        hZG6iE9.getClass();
        dlg4i.getClass();
        a9wpCYS3.tGbU5au(-1827067941);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS3.ADIKda(kOgPpo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS3.ADIKda(yuvijjit) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS3.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            f2 = f;
            i2 |= a9wpCYS3.ul9uLJUM(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS3.UgSSdblux(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS3.ADIKda(hZG6iE9) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS3.ADIKda(dlg4i) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if ((100663296 & i) == 0) {
            j3 = j2;
            i3 |= a9wpCYS3.UgSSdblux(j3) ? 67108864 : 33554432;
        } else {
            j3 = j2;
        }
        if (a9wpCYS3.EdgpIq(i3 & 1, (i3 & 38347923) != 38347922)) {
            boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(str2, "point_control");
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            if (efpUr2 || EffectDef_kpF3wsvz.efpUr(str2, "repeater_proximity")) {
                a9wpCYS3.rinpGNjq6(-59953743);
                int i4 = i3 >> 3;
                int i5 = (i3 & 14) | (i4 & Token.DOT) | (i4 & 896) | (i4 & 7168);
                int i6 = i3 >> 9;
                EffectDef_kg2B870dM.ul9uLJUM(kOgPpo, xiow1c, f, j, ag92vGOx12, j2, a9wpCYS3, i5 | (i6 & 57344) | (i6 & 458752));
                a9wpCYS3.VqSO4Lt(false);
                v1apS2 = a9wpCYS3.v1apS();
                if (v1apS2 == null) {
                    return;
                } else {
                    udjJ6wawk = new UdjJ6wawk(kOgPpo, yuvijjit, xiow1c, f, j, hZG6iE9, dlg4i, ag92vGOx12, j2, i, 0);
                }
            } else {
                a9wpCYS3.rinpGNjq6(-63974009);
                a9wpCYS3.VqSO4Lt(false);
                if (EffectDef_kpF3wsvz.efpUr(str2, "wave_warp")) {
                    a9wpCYS3.rinpGNjq6(-59808043);
                    PoseTrack_HQZUzW.ezDzCv6(kOgPpo, yuvijjit, xiow1c, f2, j, ag92vGOx12, a9wpCYS3, (65534 & i3) | ((i3 >> 6) & 458752));
                    a9wpCYS3.VqSO4Lt(false);
                    d1j8kzvbl v1apS3 = a9wpCYS3.v1apS();
                    if (v1apS3 == null) {
                        return;
                    }
                    long j4 = j3;
                    v1apS2 = v1apS3;
                    udjJ6wawk = new UdjJ6wawk(kOgPpo, yuvijjit, xiow1c, f, j, hZG6iE9, dlg4i, ag92vGOx12, j4, i, 1);
                } else {
                    a9wpCYS3.rinpGNjq6(-63974009);
                    a9wpCYS3.VqSO4Lt(false);
                    if (EffectDef_kpF3wsvz.efpUr(str2, "transform")) {
                        a9wpCYS3.rinpGNjq6(-59663645);
                        gGXc3OEx ggxc3oex = yuvijjit.ul9uLJUM;
                        if (ggxc3oex == null) {
                            a9wpCYS3.rinpGNjq6(-59640272);
                            a9wpCYS3.VqSO4Lt(false);
                            ag92vGOx1 = ag92vGOx12;
                            a9wpCYS2 = a9wpCYS3;
                        } else {
                            a9wpCYS3.rinpGNjq6(-59640271);
                            int i7 = i3 << 3;
                            a9wpCYS2 = a9wpCYS3;
                            PoseTrack_RG1xsfDXV.UgSSdblux(kOgPpo, yuvijjit, ggxc3oex.f6rOkeW, xiow1c, f, j, ag92vGOx12, a9wpCYS2, (57344 & i7) | (i3 & Token.VAR) | (i7 & 7168) | (i7 & 458752) | (3670016 & (i3 >> 3)));
                            ag92vGOx1 = ag92vGOx12;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        v1apS2 = a9wpCYS2.v1apS();
                        if (v1apS2 == null) {
                            return;
                        } else {
                            udjJ6wawk = new UdjJ6wawk(kOgPpo, yuvijjit, xiow1c, f, j, hZG6iE9, dlg4i, ag92vGOx1, j2, i, 2);
                        }
                    } else {
                        a9wpCYS3.rinpGNjq6(-63974009);
                        a9wpCYS3.VqSO4Lt(false);
                        bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(kOgPpo, a9wpCYS3);
                        bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(yuvijjit, a9wpCYS3);
                        bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(xiow1c, a9wpCYS3);
                        bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS3);
                        bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j), a9wpCYS3);
                        bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS3);
                        bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS3);
                        float UgSSdblux2 = ((KDFtU) a9wpCYS3.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
                        VflyhM kYyJL6z2 = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS3);
                        boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(str4) | a9wpCYS3.HFMOOd6dn(str3);
                        Object NypfFTf = a9wpCYS3.NypfFTf();
                        ss1 ss1Var = FIgRr.f6rOkeW;
                        if (HFMOOd6dn2 || NypfFTf == ss1Var) {
                            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                            a9wpCYS3.IlzY9q(NypfFTf);
                        }
                        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
                        int Ads_i8 = i3;
                        FillElement fillElement = K1RHrz.ezDzCv6;
                        boolean ADIKda2 = a9wpCYS3.ADIKda(kOgPpo);
                        Object NypfFTf2 = a9wpCYS3.NypfFTf();
                        if (ADIKda2 || NypfFTf2 == ss1Var) {
                            str = str3;
                            NypfFTf2 = new Graphics_EvuP78JL3(29, kOgPpo);
                            a9wpCYS3.IlzY9q(NypfFTf2);
                        } else {
                            str = str3;
                        }
                        xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(fillElement, false, (dLG4I) NypfFTf2);
                        boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.HFMOOd6dn(nxY6Wnl3) | a9wpCYS3.HFMOOd6dn(nxY6Wnl4) | a9wpCYS3.HFMOOd6dn(nxY6Wnl5) | a9wpCYS3.HFMOOd6dn(nxY6Wnl6) | a9wpCYS3.HFMOOd6dn(bcoboemnl) | a9wpCYS3.HFMOOd6dn(nxY6Wnl7) | a9wpCYS3.HFMOOd6dn(nxY6Wnl8) | a9wpCYS3.ul9uLJUM(UgSSdblux2);
                        Object NypfFTf3 = a9wpCYS3.NypfFTf();
                        if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                            NypfFTf3 = new PoseTrack_cuvNvy(UgSSdblux2, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl6, bcoboemnl, nxY6Wnl7, nxY6Wnl8);
                            a9wpCYS3.IlzY9q(NypfFTf3);
                        }
                        xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW2, str4, str, (PointerInputEventHandler) NypfFTf3);
                        boolean ADIKda3 = a9wpCYS3.ADIKda(kOgPpo) | a9wpCYS3.ADIKda(yuvijjit) | ((Ads_i8 & 896) == 256) | ((Ads_i8 & 7168) == 2048) | ((Ads_i8 & 57344) == 16384) | a9wpCYS3.HFMOOd6dn(bcoboemnl) | a9wpCYS3.HFMOOd6dn(kYyJL6z2);
                        Object NypfFTf4 = a9wpCYS3.NypfFTf();
                        if (ADIKda3 || NypfFTf4 == ss1Var) {
                            Graphics_ybbTND0Z8 ybbtnd0z8 = new Graphics_ybbTND0Z8(kOgPpo, yuvijjit, xiow1c, f, j, kYyJL6z2, bcoboemnl);
                            a9wpCYS3.IlzY9q(ybbtnd0z8);
                            NypfFTf4 = ybbtnd0z8;
                        }
                        EffectDef_wUzRf.f6rOkeW(whjgU2, (dLG4I) NypfFTf4, a9wpCYS3, 0);
                        a9wpCYS3 = a9wpCYS3;
                        xxxbs82 = ag92vGOx12;
                    }
                }
            }
            v1apS2.ul9uLJUM = udjJ6wawk;
        }
        a9wpCYS3.VIhQS3();
        xxxbs82 = xxxbs8;
        v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            udjJ6wawk = new UdjJ6wawk(kOgPpo, yuvijjit, xiow1c, f, j, hZG6iE9, dlg4i, xxxbs82, j2, i, 3);
            v1apS2.ul9uLJUM = udjJ6wawk;
        }
    }

    public static final void f6rOkeW(luC5pdV luc5pdv, PoseTrack_I5TUgJER i5TUgJER, Y1pAmPwcu y1pAmPwcu, PoseTrack_I5TUgJER i5TUgJER2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        luC5pdV luc5pdv2;
        int i2;
        bcOBOeMNL bcoboemnl;
        boolean Ads_z;
        a9wpCYS.tGbU5au(-1221877520);
        if ((i & 6) == 0) {
            luc5pdv2 = luc5pdv;
            i2 = (a9wpCYS.HFMOOd6dn(luc5pdv2) ? 4 : 2) | i;
        } else {
            luc5pdv2 = luc5pdv;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? a9wpCYS.HFMOOd6dn(y1pAmPwcu) : a9wpCYS.ADIKda(y1pAmPwcu) ? 256 : Token.CATCH;
        }
        int i3 = i & 3072;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        if (i3 == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(ag92vGOx1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(false) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(true) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER2) ? 67108864 : 33554432;
        }
        int i4 = i2;
        if (a9wpCYS.EdgpIq(i4 & 1, (38347923 & i4) != 38347922)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int YjE2wtb22 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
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
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb22))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb22, a9wpCYS, YjE2wtb22, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            if (y1pAmPwcu.whjgU()) {
                a9wpCYS.rinpGNjq6(-1891243071);
                bcoboemnl = bcoboemnl2;
                ETXmI(luc5pdv2, y1pAmPwcu, umloksz, false, bcoboemnl, i5TUgJER, a9wpCYS, (i4 & 14) | 196608 | ((i4 >> 3) & Token.DOT) | ((i4 >> 6) & 896) | ((i4 << 15) & 3670016));
                Ads_z = false;
                a9wpCYS.VqSO4Lt(false);
            } else {
                bcoboemnl = bcoboemnl2;
                Ads_z = false;
                a9wpCYS.rinpGNjq6(-1890863476);
                a9wpCYS.VqSO4Lt(false);
            }
            yzolvGg(y1pAmPwcu, bcoboemnl, i5TUgJER2, a9wpCYS, ((i4 >> 18) & 14) | 384 | ((i4 >> 3) & Token.DOT) | ((i4 >> 12) & 7168) | (57344 & (i4 << 3)) | ((i4 >> 9) & 458752));
            a9wpCYS.VqSO4Lt(true);
            boolean z2 = ((i4 & 896) == 256 || ((i4 & 512) != 0 && a9wpCYS.ADIKda(y1pAmPwcu))) ? true : Ads_z;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf3 == obj) {
                NypfFTf3 = new Graphics_EvuP78JL3(5, y1pAmPwcu);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(y1pAmPwcu, (dLG4I) NypfFTf3, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new my2ujXwbl(luc5pdv, i5TUgJER, y1pAmPwcu, i5TUgJER2, i);
        }
    }

    public static ixiNe jFnKp(ixiNe ixine, ixiNe ixine2, float f) {
        rb3uIK rb3uik;
        ixine.getClass();
        ixine2.getClass();
        rb3uIK rb3uik2 = ixine2.pCMOplmOO;
        if (ixine.equals(ixine2)) {
            return ixine;
        }
        float[] ETXmI2 = PoseTrack_fr1.ETXmI(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, ixine2.ul9uLJUM, ixine2.l844Z, ixine2.UgSSdblux, f);
        float f2 = ixine.f6rOkeW;
        float whjgU2 = v9PYFr2V.whjgU(ixine2.f6rOkeW, f2, f, f2);
        float f3 = ixine.whjgU;
        float whjgU3 = v9PYFr2V.whjgU(ixine2.whjgU, f3, f, f3);
        float f4 = ixine.ezDzCv6;
        float whjgU4 = v9PYFr2V.whjgU(ixine2.ezDzCv6, f4, f, f4);
        float f5 = ETXmI2[0];
        float f6 = ETXmI2[1];
        float UI_f7 = ETXmI2[2];
        float f8 = ixine.HFMOOd6dn;
        float whjgU5 = v9PYFr2V.whjgU(ixine2.HFMOOd6dn, f8, f, f8);
        rb3uIK rb3uik3 = ixine.pCMOplmOO;
        if (rb3uik3 == null || rb3uik2 == null) {
            rb3uik = f < 0.5f ? rb3uik3 : rb3uik2;
        } else {
            float Ads_f9 = rb3uik3.f6rOkeW;
            float whjgU6 = v9PYFr2V.whjgU(rb3uik2.f6rOkeW, Ads_f9, f, Ads_f9);
            float f10 = rb3uik3.whjgU;
            float whjgU7 = v9PYFr2V.whjgU(rb3uik2.whjgU, f10, f, f10);
            float f11 = rb3uik3.ezDzCv6;
            float whjgU8 = v9PYFr2V.whjgU(rb3uik2.ezDzCv6, f11, f, f11);
            float f12 = rb3uik3.ul9uLJUM;
            float whjgU9 = v9PYFr2V.whjgU(rb3uik2.ul9uLJUM, f12, f, f12);
            float f13 = rb3uik3.l844Z;
            float whjgU10 = v9PYFr2V.whjgU(rb3uik2.l844Z, f13, f, f13);
            float f14 = rb3uik3.UgSSdblux;
            rb3uik = new rb3uIK(whjgU6, whjgU7, whjgU8, whjgU9, whjgU10, v9PYFr2V.whjgU(rb3uik2.UgSSdblux, f14, f, f14));
        }
        return new ixiNe(whjgU2, whjgU3, whjgU4, f5, f6, UI_f7, whjgU5, rb3uik);
    }

    public static DataModel_yluye kYyJL6z(int i) {
        int DeqBrqJkz2 = DeqBrqJkz(i);
        return DeqBrqJkz2 != 0 ? DeqBrqJkz2 != 90 ? DeqBrqJkz2 != 180 ? new DataModel_yluye(0, -1) : new DataModel_yluye(-1, 0) : new DataModel_yluye(0, 1) : new DataModel_yluye(1, 0);
    }

    public static final void l844Z(XDTT9UA2s xDTT9UA2s, nLLrn971 nllrn971, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS.HFMOOd6dn(xDTT9UA2s) : a9wpCYS.ADIKda(xDTT9UA2s) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(nllrn971) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 256 : Token.CATCH;
        }
        boolean Ads_z = true;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            boolean z2 = (i2 & Token.DOT) == 32;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !a9wpCYS.HFMOOd6dn(xDTT9UA2s))) {
                Ads_z = false;
            }
            boolean z3 = z2 | Ads_z;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new RkamLVVW1(nllrn971, xDTT9UA2s);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_M5fnhTK.f6rOkeW((RkamLVVW1) NypfFTf, null, new Eq1ja(false, gpdIIE.ADIKda, false), i5TUgJER, a9wpCYS, ((i2 << 3) & 7168) | 384, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_p5pMSR(xDTT9UA2s, nllrn971, i5TUgJER, i, 1);
        }
    }

    public static final PKZt48 lfEweIeJ() {
        PKZt48 pKZt48 = nxY6Wnl;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 8.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 10.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 16.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        nxY6Wnl = whjgU2;
        return whjgU2;
    }

    public static final String nRQYckxJL(byte Ads_b) {
        return Ads_b == 1 ? "quotation mark '\"'" : Ads_b == 2 ? "string escape sequence '\\'" : Ads_b == 4 ? "comma ','" : Ads_b == 5 ? "colon ':'" : Ads_b == 6 ? "start Ads_of the object '{'" : Ads_b == 7 ? "end Ads_of the object '}'" : Ads_b == 8 ? "start Ads_of the array '['" : Ads_b == 9 ? "end Ads_of the array ']'" : Ads_b == 10 ? "end Ads_of the input" : Ads_b == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String nccOKIk2y(clnTCv2M clntcv2m, String str) {
        str.getClass();
        clntcv2m.getClass();
        switch (str.hashCode()) {
            case -2050796221:
                if (str.equals("Keying")) {
                    return clntcv2m.EwlRESHx();
                }
                return str;
            case -2004043085:
                if (str.equals("Generator")) {
                    return clntcv2m.ahiS5aTd();
                }
                return str;
            case -1796249559:
                if (str.equals("Stilisasi")) {
                    return clntcv2m.nAaSEL();
                }
                return str;
            case -372137048:
                if (str.equals("Repeater")) {
                    return clntcv2m.Yr1fmu();
                }
                return str;
            case 68691550:
                if (str.equals("Gerak")) {
                    return clntcv2m.La7z4();
                }
                return str;
            case 83349115:
                if (str.equals("Warna")) {
                    return clntcv2m.getColor();
                }
                return str;
            case 353525311:
                if (str.equals("Distorsi")) {
                    return clntcv2m.Baz7OvVG();
                }
                return str;
            case 554919465:
                if (str.equals("Simulasi")) {
                    return clntcv2m.oNHrSKc();
                }
                return str;
            case 1345530103:
                if (str.equals("Transisi")) {
                    return clntcv2m.Bz57Kiw();
                }
                return str;
            case 2027236158:
                if (str.equals("Expression Controls")) {
                    return clntcv2m.XxEPfox();
                }
                return str;
            default:
                return str;
        }
    }

    public static float nxY6Wnl(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return UI_NX6Zba8.ezDzCv6(edgeEffect, f, f2);
        }
        UI_CdD0OFhZb.f6rOkeW(edgeEffect, f, f2);
        return f;
    }

    public static final zkiHvj3k pCMOplmOO(int i, String str, CharSequence charSequence) {
        charSequence.getClass();
        String str2 = str + "\nJSON input: " + ((Object) HyZdy(charSequence, i));
        if (i >= 0) {
            str2 = "Unexpected JSON token at offset " + i + ": " + str2;
        }
        return new zkiHvj3k(str2);
    }

    public static final xxxBs8 qLct9R1Ik(PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        xxxbs8.getClass();
        return androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(EffectDef_wMIEmhTEE.JYycKj(xxxbs8, new PoseTrack_Bzea5(10)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, VqSO4Lt(a9wpCYS), 7);
    }

    public static final PKZt48 rDKpR1() {
        PKZt48 pKZt48 = DeqBrqJkz;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(18.0f, 8.0f);
        ol8hshfc.HFMOOd6dn(-1.0f);
        ol8hshfc.pCMOplmOO(17.0f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        ol8hshfc.QVd7WzeM(7.0f, 3.24f, 7.0f, 6.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(6.0f, 8.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.LyrUgTu(10.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(12.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.pCMOplmOO(20.0f, 10.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 17.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, -0.9f, -2.0f, -2.0f);
        ol8hshfc.ETXmI(0.9f, -2.0f, 2.0f, -2.0f);
        ol8hshfc.ETXmI(2.0f, 0.9f, 2.0f, 2.0f);
        ol8hshfc.ETXmI(-0.9f, 2.0f, -2.0f, 2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.1f, 8.0f);
        ol8hshfc.pCMOplmOO(8.9f, 8.0f);
        ol8hshfc.pCMOplmOO(8.9f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        ol8hshfc.l844Z(1.71f, TimelineKeyframeEngine.ezDzCv6, 3.1f, 1.39f, 3.1f, 3.1f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        DeqBrqJkz = whjgU2;
        return whjgU2;
    }

    public static final byte rGxYDgGQl(char c) {
        if (c < '~') {
            return qkoDG.whjgU[c];
        }
        return (byte) 0;
    }

    public static zsugaHdI rj2oTU(String str, r6tv99dhV r6tv99dhv, BiWD0 biWD0, Qcmk62 qcmk62, dLG4I dlg4i, LinkedHashMap linkedHashMap, HZG6iE9 hZG6iE9, String str2, String str3, float f, yLL1s yll1s, int i, ArrayList arrayList, int i2) {
        return new zsugaHdI(str, r6tv99dhv, biWD0, qcmk62, dlg4i, (sGcy7Ph) P70L5.EdgpIq(str2, linkedHashMap), str3, f, (i2 & 4096) != 0 ? 0 : i, yll1s, (i2 & 8192) != 0 ? null : ZD4P9q.UgSSdblux, (i2 & 16384) != 0 ? xvIt4wS4.ADIKda : xvIt4wS4.QVd7WzeM, (i2 & 32768) != 0 ? iSrlW8ZYG.ADIKda : arrayList, hZG6iE9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= UI_r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Graphics_d1CbL u7AVZt5(l1ghD0sf l1ghd0sf, float f) {
        int ceil = ((int) Math.ceil(f)) * 2;
        Graphics_d1CbL d1cbl = EffectDef_ZbzY8.AAWjF6fH;
        Graphics_YU2hfiI yU2hfiI = EffectDef_ZbzY8.QVd7WzeM;
        IPZeZUvD1 iPZeZUvD1 = EffectDef_ZbzY8.ETXmI;
        if (d1cbl != null && yU2hfiI != null) {
            Bitmap bitmap = d1cbl.f6rOkeW;
            if (ceil <= bitmap.getWidth()) {
            }
        }
        d1cbl = EffectDef_a21.ETXmI(ceil, ceil, 1);
        EffectDef_ZbzY8.AAWjF6fH = d1cbl;
        yU2hfiI = EffectDef_b22.ezDzCv6(d1cbl);
        EffectDef_ZbzY8.QVd7WzeM = yU2hfiI;
        Graphics_d1CbL d1cbl2 = d1cbl;
        Graphics_YU2hfiI yU2hfiI2 = yU2hfiI;
        if (iPZeZUvD1 == null) {
            iPZeZUvD1 = new IPZeZUvD1();
            EffectDef_ZbzY8.ETXmI = iPZeZUvD1;
        }
        IPZeZUvD1 iPZeZUvD12 = iPZeZUvD1;
        pUn1Sv9b pun1sv9b = iPZeZUvD12.ADIKda;
        bf7HG layoutDirection = l1ghd0sf.ADIKda.getLayoutDirection();
        Bitmap bitmap2 = d1cbl2.f6rOkeW;
        float width = bitmap2.getWidth();
        float height = bitmap2.getHeight();
        RIs4oPKOG rIs4oPKOG = pun1sv9b.f6rOkeW;
        bf7HG bf7hg = pun1sv9b.whjgU;
        aj7olK aj7olk = pun1sv9b.ezDzCv6;
        long j = pun1sv9b.ul9uLJUM;
        pun1sv9b.f6rOkeW = l1ghd0sf;
        pun1sv9b.whjgU = layoutDirection;
        pun1sv9b.ezDzCv6 = yU2hfiI2;
        pun1sv9b.ul9uLJUM = (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L);
        yU2hfiI2.HFMOOd6dn();
        GH189hEdB.IexGxNR(iPZeZUvD12, FLGa5.whjgU, 0L, iPZeZUvD12.l844Z(), TimelineKeyframeEngine.ezDzCv6, null, 58);
        GH189hEdB.IexGxNR(iPZeZUvD12, Timeline_an1.ezDzCv6(4278190080L), 0L, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
        GH189hEdB.nRQYckxJL(iPZeZUvD12, Timeline_an1.ezDzCv6(4278190080L), f, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
        yU2hfiI2.VqSO4Lt();
        pun1sv9b.f6rOkeW = rIs4oPKOG;
        pun1sv9b.whjgU = bf7hg;
        pun1sv9b.ezDzCv6 = aj7olk;
        pun1sv9b.ul9uLJUM = j;
        return d1cbl2;
    }

    public static final WorkMgr_ODfsaj udFZ2CUi(Context context, String str) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        sharedPreferences.getClass();
        return new WorkMgr_ODfsaj(16, sharedPreferences);
    }

    public static final OEaAD ul9uLJUM(yuVIJjIt yuvijjit, long j, float f, float f2, GH189hEdB gH189hEdB, xIoW1C xiow1c, float f3, long j2, float f4) {
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        boolean Ads_z = false;
        for (int i = 0; i < 97; i++) {
            double d = ((i * 2.0f) * 3.1415927f) / 96.0f;
            float cos = ((float) Math.cos(d)) * f * f4;
            float sin = ((float) Math.sin(d)) * f2 * f4;
            GXIrryl0 A05T2PMh = A05T2PMh(yuvijjit, GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(cos) << 32) | (Float.floatToRawIntBits(sin) & 4294967295L)), gH189hEdB.l844Z(), xiow1c, f3, j2);
            if (A05T2PMh != null) {
                long j3 = A05T2PMh.f6rOkeW;
                if (Ads_z) {
                    f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
                } else {
                    f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
                    Ads_z = true;
                }
            }
        }
        if (Ads_z) {
            f6rOkeW2.UgSSdblux();
        }
        return f6rOkeW2;
    }

    public static void v1apS(Object obj, String str) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn(str);
    }

    public static final void vm8bbaTX(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            DpV6Uo.f6rOkeW("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        DpV6Uo.f6rOkeW("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ksZRuAnGE vnhhF08tq(String str) {
        List list = null;
        Float f = null;
        Float f2 = null;
        boolean Ads_z = false;
        boolean z2 = false;
        long j = 0;
        long j2 = 0;
        String str2 = null;
        String str3 = null;
        boolean z3 = false;
        boolean Ads_z4 = false;
        boolean z5 = false;
        List list2 = null;
        ib3rYY ib3ryy = null;
        eCD0vO1o ecd0vo1o = null;
        FibivntCh fibivntCh = null;
        sV0X9q sv0x9q = null;
        boolean z6 = false;
        return new ksZRuAnGE(new wrznDVW(str, "", rMiNPd.GROUP, new WqvhZ9(list, f, f2, Ads_z, null, 31), 0 == true ? 1 : 0, z2, 0 == true ? 1 : 0, j, j2, str2, str3, z3, Ads_z4, z5, list2, ib3ryy, ecd0vo1o, fibivntCh, sv0x9q, z6, null, 2097136), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, true, null, iSrlW8ZYG.ADIKda);
    }

    public static final String w1oFEcp8(DataModel_xFIPftT xfipftt, String str) {
        qHHFfY4 qhhffy4;
        Map map = jdWj1fZ.f6rOkeW;
        str.getClass();
        if (str.equals("norm") || str.equals("pass")) {
            qhhffy4 = new qHHFfY4((String) null, true);
        } else {
            String str2 = (String) jdWj1fZ.f6rOkeW.get(str);
            qhhffy4 = str2 != null ? new qHHFfY4(str2, true) : new qHHFfY4((String) null, false);
        }
        if (!qhhffy4.f6rOkeW) {
            xfipftt.ADIKda++;
        }
        return qhhffy4.whjgU;
    }

    public static float wDcZsq(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? UI_NX6Zba8.whjgU(edgeEffect) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static final String wG8XtF(String str, String str2, int i, String str3) {
        String K9OlLG2;
        str.getClass();
        str2.getClass();
        if (str.startsWith("plg:")) {
            K9OlLG2 = str + "#" + i + "#h" + str2.hashCode();
        } else {
            K9OlLG2 = H6OWkXZ5h.K9OlLG(str, "#", i);
        }
        return str3.length() == 0 ? K9OlLG2 : v9PYFr2V.ETXmI(K9OlLG2, "#", str3);
    }

    public static boolean wZgCypW(boolean Ads_z, long j, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, GLRender_zM2YLZv8 zm2ylzv8, Ovbvbxug ovbvbxug, Yb8zKDl yb8zKDl) {
        boolean booleanValue;
        long longValue = ((Number) oeH2scV0n.f6rOkeW()).longValue() + j;
        while (true) {
            oeH2scV0n2.f6rOkeW();
            booleanValue = ((Boolean) zm2ylzv8.f6rOkeW()).booleanValue();
            if (Ads_z) {
                ovbvbxug.f6rOkeW();
            }
            if (booleanValue || ((Number) oeH2scV0n.f6rOkeW()).longValue() >= longValue) {
                break;
            }
            oeH2scV0n2.f6rOkeW();
            yb8zKDl.f6rOkeW();
        }
        if (!Ads_z || booleanValue) {
            return booleanValue;
        }
        throw new j1bB5("3D model render timed out", (Throwable) null);
    }

    public static final void whjgU(long j, xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        hZG6iE9.getClass();
        a9wpCYS.tGbU5au(1598057254);
        int i2 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16) | (a9wpCYS.ADIKda(hZG6iE9) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(xxxbs8, 24.0f);
            boolean Ads_z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new JSv6Iwf(hZG6iE9, j);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(wZgCypW2, (dLG4I) NypfFTf, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new LbIVx0P(j, xxxbs8, hZG6iE9, i);
        }
    }

    public static final void yzolvGg(Y1pAmPwcu y1pAmPwcu, bcOBOeMNL bcoboemnl, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1873232064);
        int i3 = 1;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? a9wpCYS.HFMOOd6dn(y1pAmPwcu) : a9wpCYS.ADIKda(y1pAmPwcu) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(bcoboemnl) ? 256 : Token.CATCH;
        }
        int i4 = 0;
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(false) ? 2048 : 1024;
        }
        int i5 = i & 24576;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        if (i5 == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(ag92vGOx1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            xxxBs8 whjgU2 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(PoseTrack_xSvDYbMr.f6rOkeW(PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, y1pAmPwcu, new PoseTrack_bR0Q07nbX(y1pAmPwcu, i4)), y1pAmPwcu, new PoseTrack_bR0Q07nbX(y1pAmPwcu, i3)).l844Z(new ParentSemanticsNodeElement(new f1nT5(i3, ((Resources) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.ezDzCv6)).getString(R.string.tooltip_label), umloksz, y1pAmPwcu))), new MediaCodec_HyCS97(umloksz, 3, y1pAmPwcu)), new XEMW9VXbz(y1pAmPwcu, i4, bcoboemnl));
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int YjE2wtb22 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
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
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb22))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb22, a9wpCYS, YjE2wtb22, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            lwH0w.O6GpiiET((i2 >> 15) & 14, i5TUgJER, a9wpCYS, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_p5pMSR(y1pAmPwcu, bcoboemnl, i5TUgJER, i);
        }
    }

    public abstract N1Z5V JDp16(int i);

    public abstract int VIhQS3();

    public abstract Object efpUr(N1Z5V n1z5v);

    public abstract Object j8bBm6Bc(int i);
}
