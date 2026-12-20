package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.eureka.keytools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_iiBFhl6 extends UI_d8JNVniWx {
    public static final qBgseOMd udFZ2CUi;
    public final pXUHPp2d AAWjF6fH;
    public final C7jt2PMbR ADIKda;
    public HofVLF BeCsUfuE;
    public final Graphics_lLZOWzJQI DeqBrqJkz;
    public final Handler ETXmI;
    public final AccessibilityManager HFMOOd6dn;
    public final aWTqYk HyZdy;
    public final Gd97N IexGxNR;
    public final aWTqYk JDp16;
    public IpEYJvcJe K9OlLG;
    public int LjzdkTaiR;
    public int LyrUgTu;
    public final UI_un0 Nz1TwXGk;
    public final LfxaUQo O6GpiiET;
    public List QVd7WzeM;
    public final UI_vI1yiK UgSSdblux;
    public IpEYJvcJe VqSO4Lt;
    public Gd97N YjE2wtb2;
    public boolean efpUr;
    public final String j8bBm6Bc;
    public boolean jFnKp;
    public Integer kYyJL6z;
    public int l844Z = Integer.MIN_VALUE;
    public final String lfEweIeJ;
    public final aUIWPV nccOKIk2y;
    public final ArrayList nxY6Wnl;
    public long pCMOplmOO;
    public boolean qLct9R1Ik;
    public final aWTqYk rDKpR1;
    public final Gd97N rGxYDgGQl;
    public final Gd97N rj2oTU;
    public final iCy4id u7AVZt5;
    public final Graphics_x1Yof7A ul9uLJUM;
    public final LfxaUQo v1apS;
    public final UI_vI1yiK vnhhF08tq;
    public final eQ19LYR wDcZsq;
    public I05U2X7 wG8XtF;
    public int wZgCypW;
    public final PoseTrack_FMZ0sF4cE yzolvGg;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        qBgseOMd qbgseomd = kgfsA7SX.f6rOkeW;
        qBgseOMd qbgseomd2 = new qBgseOMd(32);
        int i = qbgseomd2.whjgU;
        if (i < 0) {
            Analytics_xd5R7wH.pCMOplmOO("");
            return;
        }
        int i2 = i + 32;
        qbgseomd2.whjgU(i2);
        int[] iArr2 = qbgseomd2.f6rOkeW;
        int i3 = qbgseomd2.whjgU;
        if (i != i3) {
            vgE25n5N.EdgpIq(i2, i, i3, iArr2, iArr2);
        }
        vgE25n5N.Je7HgT(i, 0, 12, iArr, iArr2);
        qbgseomd2.whjgU += 32;
        udFZ2CUi = qbgseomd2;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [C7jt2PMbR] */
    /* JADX WARN: Type inference failed for: r3v3, types: [pXUHPp2d] */
    public PoseTrack_iiBFhl6(Graphics_x1Yof7A x1yof7a) {
        this.ul9uLJUM = x1yof7a;
        int i = 0;
        this.UgSSdblux = new UI_vI1yiK(this, i);
        Object systemService = x1yof7a.getContext().getSystemService("accessibility");
        systemService.getClass();
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.HFMOOd6dn = accessibilityManager;
        this.pCMOplmOO = 100L;
        this.ADIKda = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: C7jt2PMbR
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean Ads_z) {
                PoseTrack_iiBFhl6 iibfhl6 = PoseTrack_iiBFhl6.this;
                iibfhl6.QVd7WzeM = Ads_z ? iibfhl6.HFMOOd6dn.getEnabledAccessibilityServiceList(-1) : iSrlW8ZYG.ADIKda;
            }
        };
        this.AAWjF6fH = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: pXUHPp2d
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean Ads_z) {
                PoseTrack_iiBFhl6 iibfhl6 = PoseTrack_iiBFhl6.this;
                iibfhl6.QVd7WzeM = iibfhl6.HFMOOd6dn.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.QVd7WzeM = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.ETXmI = new Handler(Looper.getMainLooper());
        this.yzolvGg = new PoseTrack_FMZ0sF4cE(this);
        this.LyrUgTu = Integer.MIN_VALUE;
        this.wZgCypW = Integer.MIN_VALUE;
        this.rj2oTU = new Gd97N();
        this.rGxYDgGQl = new Gd97N();
        this.O6GpiiET = new LfxaUQo(0);
        this.v1apS = new LfxaUQo(0);
        this.LjzdkTaiR = -1;
        this.u7AVZt5 = new iCy4id(0);
        this.nccOKIk2y = EffectDef_kpF3wsvz.whjgU(1, 6, null);
        this.efpUr = true;
        Gd97N gd97N = hr146OA9.f6rOkeW;
        gd97N.getClass();
        this.YjE2wtb2 = gd97N;
        this.wDcZsq = new eQ19LYR();
        this.JDp16 = new aWTqYk();
        this.rDKpR1 = new aWTqYk();
        this.lfEweIeJ = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.j8bBm6Bc = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.Nz1TwXGk = new UI_un0(25);
        this.IexGxNR = new Gd97N();
        this.BeCsUfuE = new HofVLF(x1yof7a.getSemanticsOwner().f6rOkeW(), gd97N);
        int i2 = tDbnjWH74.f6rOkeW;
        this.HyZdy = new aWTqYk();
        x1yof7a.addOnAttachStateChangeListener(new UI_DmxMdT(i, this));
        this.DeqBrqJkz = new Graphics_lLZOWzJQI(2, this);
        this.nxY6Wnl = new ArrayList();
        this.vnhhF08tq = new UI_vI1yiK(this, 1);
    }

    public static CharSequence IexGxNR(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i);
                subSequence.getClass();
                return subSequence;
            }
        }
        return charSequence;
    }

    public static String K9OlLG(fREUByvd freubyvd) {
        Zmx3Uz2p zmx3Uz2p;
        if (freubyvd != null) {
            ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
            J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
            y2rNGlqb y2rnglqb = bY4lO.f6rOkeW;
            if (j0ipPBO.ezDzCv6(y2rnglqb)) {
                return YoWW48r.f6rOkeW((List) ve0l8zy8r.UgSSdblux(y2rnglqb), ",", null, 62);
            }
            y2rNGlqb y2rnglqb2 = bY4lO.JDp16;
            if (j0ipPBO.ezDzCv6(y2rnglqb2)) {
                Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(y2rnglqb2);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = null;
                }
                Zmx3Uz2p zmx3Uz2p2 = (Zmx3Uz2p) HFMOOd6dn;
                if (zmx3Uz2p2 != null) {
                    return zmx3Uz2p2.AAWjF6fH;
                }
            } else {
                Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(bY4lO.efpUr);
                if (HFMOOd6dn2 == null) {
                    HFMOOd6dn2 = null;
                }
                List list = (List) HFMOOd6dn2;
                if (list != null && (zmx3Uz2p = (Zmx3Uz2p) BVWVeKmIb.Jtx7w0m(list)) != null) {
                    return zmx3Uz2p.AAWjF6fH;
                }
            }
        }
        return null;
    }

    public static Region Nz1TwXGk(EffectDef_ZbzY8 zbzY8) {
        if (zbzY8 instanceof esWKYGPM) {
            esWKYGPM eswkygpm = (esWKYGPM) zbzY8;
            G47j96X qLct9R1Ik = eswkygpm.qLct9R1Ik();
            Region region = new Region(new Rect((int) qLct9R1Ik.f6rOkeW, (int) qLct9R1Ik.whjgU, (int) qLct9R1Ik.ezDzCv6, (int) qLct9R1Ik.ul9uLJUM));
            Region region2 = new Region();
            OEaAD oEaAD = eswkygpm.LyrUgTu;
            if (oEaAD instanceof OEaAD) {
                region2.setPath(oEaAD.f6rOkeW, region);
                return region2;
            }
            MLInfer_w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static final boolean O6GpiiET(io5tuv io5tuvVar) {
        OeH2scV0n oeH2scV0n = io5tuvVar.f6rOkeW;
        if (((Number) oeH2scV0n.f6rOkeW()).floatValue() < ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue()) {
            return true;
        }
        ((Number) oeH2scV0n.f6rOkeW()).floatValue();
        return false;
    }

    public static float[] j8bBm6Bc(EffectDef_ZbzY8 zbzY8) {
        if (!(zbzY8 instanceof C1gnnE)) {
            return null;
        }
        BseKmlQs bseKmlQs = ((C1gnnE) zbzY8).LyrUgTu;
        long j = bseKmlQs.pCMOplmOO;
        long j2 = bseKmlQs.HFMOOd6dn;
        long j3 = bseKmlQs.UgSSdblux;
        long j4 = bseKmlQs.l844Z;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Rect lfEweIeJ(EffectDef_ZbzY8 zbzY8) {
        if (!(zbzY8 instanceof f0T4Eu) && !(zbzY8 instanceof C1gnnE)) {
            return null;
        }
        G47j96X qLct9R1Ik = zbzY8.qLct9R1Ik();
        return new Rect((int) qLct9R1Ik.f6rOkeW, (int) qLct9R1Ik.whjgU, (int) qLct9R1Ik.ezDzCv6, (int) qLct9R1Ik.ul9uLJUM);
    }

    public static /* synthetic */ void nccOKIk2y(PoseTrack_iiBFhl6 iibfhl6, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        iibfhl6.u7AVZt5(i, i2, num, null);
    }

    public static final boolean rGxYDgGQl(io5tuv io5tuvVar) {
        OeH2scV0n oeH2scV0n = io5tuvVar.f6rOkeW;
        if (((Number) oeH2scV0n.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
            return true;
        }
        ((Number) oeH2scV0n.f6rOkeW()).floatValue();
        ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue();
        return false;
    }

    public static final boolean rj2oTU(io5tuv io5tuvVar, float f) {
        OeH2scV0n oeH2scV0n = io5tuvVar.f6rOkeW;
        if (f >= TimelineKeyframeEngine.ezDzCv6 || ((Number) oeH2scV0n.f6rOkeW()).floatValue() <= TimelineKeyframeEngine.ezDzCv6) {
            return f > TimelineKeyframeEngine.ezDzCv6 && ((Number) oeH2scV0n.f6rOkeW()).floatValue() < ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue();
        }
        return true;
    }

    public final AccessibilityEvent AAWjF6fH(int i, int i2) {
        AygWxDl aygWxDl;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        Graphics_x1Yof7A x1yof7a = this.ul9uLJUM;
        obtain.setPackageName(x1yof7a.getContext().getPackageName());
        obtain.setSource(x1yof7a, i);
        if (VqSO4Lt() && (aygWxDl = (AygWxDl) wZgCypW().whjgU(i)) != null) {
            fREUByvd freubyvd = aygWxDl.f6rOkeW;
            obtain.setPassword(freubyvd.ul9uLJUM.ADIKda.ezDzCv6(bY4lO.IexGxNR));
            Object HFMOOd6dn = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.LyrUgTu);
            if (HFMOOd6dn == null) {
                HFMOOd6dn = null;
            }
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(HFMOOd6dn, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                J2RMQf.ADIKda(obtain, efpUr);
            }
        }
        return obtain;
    }

    public final void ADIKda() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (VqSO4Lt()) {
                LjzdkTaiR(this.ul9uLJUM.getSemanticsOwner().f6rOkeW(), this.BeCsUfuE);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                YjE2wtb2(wZgCypW());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    BeCsUfuE();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & EffectDef_r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BeCsUfuE() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int i2;
        int i3;
        char c2;
        eQ19LYR eq19lyr = new eQ19LYR();
        eQ19LYR eq19lyr2 = this.wDcZsq;
        int[] iArr = eq19lyr2.whjgU;
        long[] jArr3 = eq19lyr2.f6rOkeW;
        int length = jArr3.length - 2;
        Gd97N gd97N = this.IexGxNR;
        int i4 = 8;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i5];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j5 & 255) < 128) {
                            int Ads_i8 = iArr[(i5 << 3) + i7];
                            c2 = c3;
                            AygWxDl aygWxDl = (AygWxDl) wZgCypW().whjgU(Ads_i8);
                            fREUByvd freubyvd = aygWxDl != null ? aygWxDl.f6rOkeW : null;
                            if (freubyvd != null) {
                                if (freubyvd.ul9uLJUM.ADIKda.ezDzCv6(bY4lO.ul9uLJUM)) {
                                }
                            }
                            eq19lyr.f6rOkeW(Ads_i8);
                            HofVLF hofVLF = (HofVLF) gd97N.whjgU(Ads_i8);
                            if (hofVLF != null) {
                                Object HFMOOd6dn = hofVLF.f6rOkeW.ADIKda.HFMOOd6dn(bY4lO.ul9uLJUM);
                                r23 = HFMOOd6dn != 0 ? HFMOOd6dn : null;
                            }
                            efpUr(Ads_i8, 32, r23);
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i7++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i6 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i5 == length) {
                    break;
                } else {
                    i5++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = eq19lyr.whjgU;
        long[] jArr4 = eq19lyr.f6rOkeW;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int UI_i9 = 0;
            while (true) {
                long j6 = jArr4[UI_i9];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i10 = 8 - ((~(UI_i9 - length2)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j6 & j2) < j) {
                            int i12 = iArr2[(UI_i9 << 3) + i11];
                            int hashCode = Integer.hashCode(i12) * (-862048943);
                            int i13 = hashCode ^ (hashCode << 16);
                            int i14 = i13 & Token.WITH;
                            int i15 = eq19lyr2.ezDzCv6;
                            int i16 = (i13 >>> 7) & i15;
                            i = i4;
                            int i17 = 0;
                            while (true) {
                                long[] jArr5 = eq19lyr2.f6rOkeW;
                                int i18 = i16 >> 3;
                                jArr2 = jArr4;
                                int i19 = (i16 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i18] >>> i19) | ((jArr5[i18 + 1] << (64 - i19)) & ((-i19) >> 63));
                                int i20 = i15;
                                long j8 = (i14 * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (true) {
                                    if (j9 == 0) {
                                        break;
                                    }
                                    i3 = (i16 + (Long.numberOfTrailingZeros(j9) >> 3)) & i20;
                                    int DataModel_i21 = i20;
                                    if (eq19lyr2.whjgU[i3] == i12) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i20 = DataModel_i21;
                                }
                                i17 += 8;
                                i16 = (i16 + i17) & i2;
                                jArr4 = jArr2;
                                i15 = i2;
                                j6 = j4;
                            }
                            int i22 = i3;
                            if (i22 >= 0) {
                                eq19lyr2.UgSSdblux(i22);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i4;
                        }
                        j6 = j4 >> i;
                        i11++;
                        i4 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i10 != i4) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (UI_i9 == length2) {
                    break;
                }
                UI_i9++;
                jArr4 = jArr;
                i4 = 8;
            }
        }
        gd97N.ezDzCv6();
        Jl9j4PdX wZgCypW = wZgCypW();
        int[] iArr3 = wZgCypW.whjgU;
        Object[] objArr = wZgCypW.ezDzCv6;
        long[] jArr6 = wZgCypW.f6rOkeW;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i23 = 0;
            while (true) {
                long j10 = jArr6[i23];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i24 = 8 - ((~(i23 - length3)) >>> 31);
                    for (int i25 = 0; i25 < i24; i25++) {
                        if ((j10 & j2) < j) {
                            int i26 = (i23 << 3) + i25;
                            int i27 = iArr3[i26];
                            fREUByvd freubyvd2 = ((AygWxDl) objArr[i26]).f6rOkeW;
                            ve0l8Zy8R ve0l8zy8r = freubyvd2.ul9uLJUM;
                            y2rNGlqb y2rnglqb = bY4lO.ul9uLJUM;
                            if (ve0l8zy8r.ADIKda.ezDzCv6(y2rnglqb) && eq19lyr2.f6rOkeW(i27)) {
                                efpUr(i27, 16, (String) freubyvd2.ul9uLJUM.UgSSdblux(y2rnglqb));
                            }
                            gd97N.pCMOplmOO(i27, new HofVLF(freubyvd2, wZgCypW()));
                        }
                        j10 >>= 8;
                    }
                    if (i24 != 8) {
                        break;
                    }
                }
                if (i23 == length3) {
                    break;
                } else {
                    i23++;
                }
            }
        }
        this.BeCsUfuE = new HofVLF(this.ul9uLJUM.getSemanticsOwner().f6rOkeW(), wZgCypW());
    }

    public final AccessibilityEvent ETXmI(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent AAWjF6fH = AAWjF6fH(i, 8192);
        if (num != null) {
            AAWjF6fH.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            AAWjF6fH.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            AAWjF6fH.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            AAWjF6fH.getText().add(charSequence);
        }
        return AAWjF6fH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f1, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r4, r2) == r7) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0030, B:15:0x005c, B:21:0x006e, B:23:0x0076, B:25:0x007f, B:27:0x0085, B:29:0x0094, B:31:0x009c, B:53:0x0046, B:55:0x004d), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f1 -> B:14:0x00f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HFMOOd6dn(ZoQjxgQI zoQjxgQI) {
        KxRNR kxRNR;
        int i;
        iCy4id icy4id;
        iCy4id icy4id2;
        eQ19LYR eq19lyr;
        HbTBl hbTBl;
        eQ19LYR eq19lyr2;
        HbTBl hbTBl2;
        int i2;
        long j;
        Object whjgU;
        try {
            if (zoQjxgQI instanceof KxRNR) {
                kxRNR = (KxRNR) zoQjxgQI;
                int i3 = kxRNR.yzolvGg;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    kxRNR.yzolvGg = i3 - Integer.MIN_VALUE;
                    Object obj = kxRNR.QVd7WzeM;
                    i = kxRNR.yzolvGg;
                    icy4id = this.u7AVZt5;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        eq19lyr = new eQ19LYR();
                        aUIWPV auiwpv = this.nccOKIk2y;
                        auiwpv.getClass();
                        hbTBl = new HbTBl(auiwpv);
                        kxRNR.ADIKda = eq19lyr;
                        kxRNR.AAWjF6fH = hbTBl;
                        kxRNR.yzolvGg = 1;
                        whjgU = hbTBl.whjgU(kxRNR);
                        if (whjgU != chvqd) {
                        }
                    } else if (i == 1) {
                        hbTBl2 = kxRNR.AAWjF6fH;
                        eq19lyr2 = kxRNR.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hbTBl2 = kxRNR.AAWjF6fH;
                        eq19lyr2 = kxRNR.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        char c = 2;
                        icy4id2 = icy4id;
                        eq19lyr = eq19lyr2;
                        icy4id = icy4id2;
                        hbTBl = hbTBl2;
                        kxRNR.ADIKda = eq19lyr;
                        kxRNR.AAWjF6fH = hbTBl;
                        kxRNR.yzolvGg = 1;
                        whjgU = hbTBl.whjgU(kxRNR);
                        if (whjgU != chvqd) {
                            return chvqd;
                        }
                        HbTBl hbTBl3 = hbTBl;
                        eq19lyr2 = eq19lyr;
                        obj = whjgU;
                        hbTBl2 = hbTBl3;
                        if (((Boolean) obj).booleanValue()) {
                            icy4id.clear();
                            return RHta768t.f6rOkeW;
                        }
                        hbTBl2.ezDzCv6();
                        if (VqSO4Lt()) {
                            int i4 = icy4id.QVd7WzeM;
                            for (int i5 = 0; i5 < i4; i5++) {
                                MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) icy4id.AAWjF6fH[i5];
                                wDcZsq(mKA2OqNGg, eq19lyr2);
                                JDp16(mKA2OqNGg);
                            }
                            eq19lyr2.ul9uLJUM = 0;
                            long[] jArr = eq19lyr2.f6rOkeW;
                            if (jArr != aJJ4oDESN.f6rOkeW) {
                                try {
                                    vgE25n5N.JYycKj(-9187201950435737472L, jArr);
                                    long[] jArr2 = eq19lyr2.f6rOkeW;
                                    i2 = eq19lyr2.ezDzCv6;
                                    int i6 = i2 >> 3;
                                    jArr2[i6] = ((~j) & jArr2[i6]) | j;
                                } catch (Throwable th) {
                                    th = th;
                                    icy4id2.clear();
                                    throw th;
                                }
                                j = 255 << ((i2 & 7) << 3);
                                icy4id2 = icy4id;
                            } else {
                                icy4id2 = icy4id;
                            }
                            eq19lyr2.l844Z = aJJ4oDESN.f6rOkeW(eq19lyr2.ezDzCv6) - eq19lyr2.ul9uLJUM;
                            if (!this.jFnKp) {
                                this.jFnKp = true;
                                this.ETXmI.post(this.DeqBrqJkz);
                            }
                        } else {
                            icy4id2 = icy4id;
                        }
                        icy4id2.clear();
                        this.rj2oTU.ezDzCv6();
                        this.rGxYDgGQl.ezDzCv6();
                        long j2 = this.pCMOplmOO;
                        kxRNR.ADIKda = eq19lyr2;
                        kxRNR.AAWjF6fH = hbTBl2;
                        c = 2;
                        kxRNR.yzolvGg = 2;
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
            icy4id2 = icy4id;
        }
        kxRNR = new KxRNR(this, zoQjxgQI);
        Object obj2 = kxRNR.QVd7WzeM;
        i = kxRNR.yzolvGg;
        icy4id = this.u7AVZt5;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }

    public final void JDp16(MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.Nz1TwXGk() && !this.ul9uLJUM.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(mKA2OqNGg)) {
            int i = mKA2OqNGg.AAWjF6fH;
            io5tuv io5tuvVar = (io5tuv) this.rj2oTU.whjgU(i);
            io5tuv io5tuvVar2 = (io5tuv) this.rGxYDgGQl.whjgU(i);
            if (io5tuvVar == null && io5tuvVar2 == null) {
                return;
            }
            AccessibilityEvent AAWjF6fH = AAWjF6fH(i, 4096);
            if (io5tuvVar != null) {
                AAWjF6fH.setScrollX((int) ((Number) io5tuvVar.f6rOkeW.f6rOkeW()).floatValue());
                AAWjF6fH.setMaxScrollX((int) ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue());
            }
            if (io5tuvVar2 != null) {
                AAWjF6fH.setScrollY((int) ((Number) io5tuvVar2.f6rOkeW.f6rOkeW()).floatValue());
                AAWjF6fH.setMaxScrollY((int) ((Number) io5tuvVar2.whjgU.f6rOkeW()).floatValue());
            }
            kYyJL6z(AAWjF6fH);
        }
    }

    public final void LjzdkTaiR(fREUByvd freubyvd, HofVLF hofVLF) {
        int[] iArr = LIxaRrq7.f6rOkeW;
        eQ19LYR eq19lyr = new eQ19LYR();
        List AAWjF6fH = fREUByvd.AAWjF6fH(4, freubyvd);
        MKA2OqNGg mKA2OqNGg = freubyvd.ezDzCv6;
        int size = AAWjF6fH.size();
        for (int i = 0; i < size; i++) {
            fREUByvd freubyvd2 = (fREUByvd) AAWjF6fH.get(i);
            Jl9j4PdX wZgCypW = wZgCypW();
            int i2 = freubyvd2.HFMOOd6dn;
            if (wZgCypW.f6rOkeW(i2)) {
                if (!hofVLF.whjgU.whjgU(i2)) {
                    qLct9R1Ik(mKA2OqNGg);
                    return;
                }
                eq19lyr.f6rOkeW(i2);
            }
        }
        eQ19LYR eq19lyr2 = hofVLF.whjgU;
        int[] iArr2 = eq19lyr2.whjgU;
        long[] jArr = eq19lyr2.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !eq19lyr.whjgU(iArr2[(i3 << 3) + i5])) {
                            qLct9R1Ik(mKA2OqNGg);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, freubyvd);
        int size2 = AAWjF6fH2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            fREUByvd freubyvd3 = (fREUByvd) AAWjF6fH2.get(i6);
            HofVLF hofVLF2 = (HofVLF) this.IexGxNR.whjgU(freubyvd3.HFMOOd6dn);
            if (hofVLF2 != null && wZgCypW().f6rOkeW(freubyvd3.HFMOOd6dn)) {
                LjzdkTaiR(freubyvd3, hofVLF2);
            }
        }
    }

    public final int LyrUgTu(fREUByvd freubyvd) {
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        if (!ve0l8zy8r.ADIKda.ezDzCv6(bY4lO.f6rOkeW)) {
            y2rNGlqb y2rnglqb = bY4lO.rDKpR1;
            if (ve0l8zy8r.ADIKda.ezDzCv6(y2rnglqb)) {
                return (int) (((daAp3zg) ve0l8zy8r.UgSSdblux(y2rnglqb)).f6rOkeW >> 32);
            }
        }
        return this.LjzdkTaiR;
    }

    public final EffectDef_ZbzY8 QVd7WzeM(QSmcwHoKz qSmcwHoKz, fREUByvd freubyvd) {
        S5IhT ul9uLJUM = freubyvd.ul9uLJUM();
        return qSmcwHoKz.f6rOkeW(EffectDef_VVuLd.w1oFEcp8(ul9uLJUM != null ? ul9uLJUM.QVd7WzeM : 0L), freubyvd.ezDzCv6.lfEweIeJ, this.ul9uLJUM.getDensity());
    }

    public final Rect UgSSdblux(AygWxDl aygWxDl) {
        ulLZ5hwB ullz5hwb = aygWxDl.whjgU;
        float f = ullz5hwb.f6rOkeW;
        float f2 = ullz5hwb.whjgU;
        long floatToRawIntBits = Float.floatToRawIntBits(f);
        Graphics_x1Yof7A x1yof7a = this.ul9uLJUM;
        long rj2oTU = x1yof7a.rj2oTU((Float.floatToRawIntBits(f2) & 4294967295L) | (floatToRawIntBits << 32));
        float f3 = ullz5hwb.ezDzCv6;
        float f4 = ullz5hwb.ul9uLJUM;
        long rj2oTU2 = x1yof7a.rj2oTU((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L));
        int i = (int) (rj2oTU >> 32);
        int i2 = (int) (rj2oTU2 >> 32);
        int i3 = (int) (rj2oTU & 4294967295L);
        int i4 = (int) (rj2oTU2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    public final boolean VqSO4Lt() {
        return this.HFMOOd6dn.isEnabled() && !this.QVd7WzeM.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x04bb, code lost:
    
        if (r1.isEmpty() == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x04ea, code lost:
    
        if (r12 != null) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x04ef, code lost:
    
        if (r12 == null) goto L221;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void YjE2wtb2(Jl9j4PdX jl9j4PdX) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        Integer num;
        int i;
        int i2;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        Integer num2;
        ve0l8Zy8R ve0l8zy8r;
        fREUByvd freubyvd;
        boolean Ads_z;
        int i5;
        boolean z2;
        boolean z3;
        J0ipPBO j0ipPBO;
        MKA2OqNGg mKA2OqNGg;
        int i6;
        ve0l8Zy8R ve0l8zy8r2;
        ArrayList arrayList3;
        long j;
        int i7;
        int Ads_i8;
        MKA2OqNGg mKA2OqNGg2;
        Integer num3;
        int UI_i9;
        J0ipPBO j0ipPBO2;
        int i10;
        int i11;
        R8tzIvSF r8tzIvSF;
        boolean Ads_z4;
        R8tzIvSF r8tzIvSF2;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        J0ipPBO j0ipPBO3;
        Integer num4;
        AccessibilityEvent ETXmI;
        Integer num5;
        Jl9j4PdX jl9j4PdX2 = jl9j4PdX;
        ArrayList arrayList4 = this.nxY6Wnl;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = jl9j4PdX2.whjgU;
        long[] jArr3 = jl9j4PdX2.f6rOkeW;
        int i16 = 2;
        int length = jArr3.length - 2;
        int i17 = 0;
        Integer num6 = 0;
        if (length < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j2 = jArr3[i18];
            int i19 = i16;
            int i20 = length;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int DataModel_i21 = 8;
                int i22 = 8 - ((~(i18 - i20)) >>> 31);
                long j3 = j2;
                int i23 = i17;
                while (i23 < i22) {
                    if ((j3 & 255) < 128) {
                        int i24 = iArr3[(i18 << 3) + i23];
                        HofVLF hofVLF = (HofVLF) this.IexGxNR.whjgU(i24);
                        if (hofVLF != null) {
                            ve0l8Zy8R ve0l8zy8r3 = hofVLF.f6rOkeW;
                            J0ipPBO j0ipPBO4 = ve0l8zy8r3.ADIKda;
                            AygWxDl aygWxDl = (AygWxDl) jl9j4PdX2.whjgU(i24);
                            int i25 = DataModel_i21;
                            fREUByvd freubyvd2 = aygWxDl != null ? aygWxDl.f6rOkeW : null;
                            if (freubyvd2 == null) {
                                throw v9PYFr2V.l844Z("Ads_no value for specified key");
                            }
                            MKA2OqNGg mKA2OqNGg3 = freubyvd2.ezDzCv6;
                            ve0l8Zy8R ve0l8zy8r4 = freubyvd2.ul9uLJUM;
                            iArr2 = iArr3;
                            int i26 = freubyvd2.HFMOOd6dn;
                            jArr2 = jArr3;
                            J0ipPBO j0ipPBO5 = ve0l8zy8r4.ADIKda;
                            i4 = i18;
                            Object[] objArr = j0ipPBO5.whjgU;
                            Object[] objArr2 = j0ipPBO5.ezDzCv6;
                            long[] jArr4 = j0ipPBO5.f6rOkeW;
                            i2 = i23;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                MKA2OqNGg mKA2OqNGg4 = mKA2OqNGg3;
                                i3 = i22;
                                int i27 = 0;
                                z2 = false;
                                while (true) {
                                    long j4 = jArr4[i27];
                                    freubyvd = freubyvd2;
                                    int i28 = i27;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                        int i30 = 0;
                                        while (i30 < i29) {
                                            if ((j4 & 255) < 128) {
                                                int i31 = (i28 << 3) + i30;
                                                Object obj = objArr[i31];
                                                int i32 = length2;
                                                Object obj2 = objArr2[i31];
                                                ve0l8zy8r2 = ve0l8zy8r3;
                                                y2rNGlqb y2rnglqb = (y2rNGlqb) obj;
                                                j = j4;
                                                y2rNGlqb y2rnglqb2 = bY4lO.rGxYDgGQl;
                                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb2) || EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.O6GpiiET)) {
                                                    int size = arrayList5.size();
                                                    Ads_i8 = i30;
                                                    int i33 = 0;
                                                    while (true) {
                                                        if (i33 >= size) {
                                                            r8tzIvSF = null;
                                                            break;
                                                        }
                                                        int i34 = size;
                                                        if (((R8tzIvSF) arrayList5.get(i33)).ADIKda == i24) {
                                                            r8tzIvSF = (R8tzIvSF) arrayList5.get(i33);
                                                            break;
                                                        } else {
                                                            i33++;
                                                            size = i34;
                                                        }
                                                    }
                                                    if (r8tzIvSF != null) {
                                                        Ads_z4 = false;
                                                    } else {
                                                        r8tzIvSF = new R8tzIvSF(i24, arrayList4);
                                                        Ads_z4 = true;
                                                    }
                                                    arrayList4.add(r8tzIvSF);
                                                } else {
                                                    Ads_i8 = i30;
                                                    Ads_z4 = false;
                                                }
                                                if (!Ads_z4) {
                                                    Object HFMOOd6dn = j0ipPBO4.HFMOOd6dn(y2rnglqb);
                                                    if (HFMOOd6dn == null) {
                                                        HFMOOd6dn = null;
                                                    }
                                                    if (EffectDef_kpF3wsvz.efpUr(obj2, HFMOOd6dn)) {
                                                        UI_i9 = i24;
                                                        arrayList3 = arrayList5;
                                                        i7 = i29;
                                                        i10 = i25;
                                                        mKA2OqNGg2 = mKA2OqNGg4;
                                                        num3 = num6;
                                                        j0ipPBO2 = j0ipPBO4;
                                                        i11 = i32;
                                                    }
                                                }
                                                y2rNGlqb y2rnglqb3 = bY4lO.ul9uLJUM;
                                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb3)) {
                                                    obj2.getClass();
                                                    String str2 = (String) obj2;
                                                    if (j0ipPBO4.ezDzCv6(y2rnglqb3)) {
                                                        efpUr(i24, i25, str2);
                                                    }
                                                    UI_i9 = i24;
                                                    arrayList3 = arrayList5;
                                                    i7 = i29;
                                                    mKA2OqNGg2 = mKA2OqNGg4;
                                                    i10 = 8;
                                                    num3 = num6;
                                                    j0ipPBO2 = j0ipPBO4;
                                                    i11 = i32;
                                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.whjgU) || EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.Nz1TwXGk)) {
                                                    UI_i9 = i24;
                                                    arrayList3 = arrayList5;
                                                    i7 = i29;
                                                    mKA2OqNGg2 = mKA2OqNGg4;
                                                    num3 = num6;
                                                    j0ipPBO2 = j0ipPBO4;
                                                    i11 = i32;
                                                    i10 = 8;
                                                    nccOKIk2y(this, v1apS(UI_i9), 2048, 64, 8);
                                                    nccOKIk2y(this, v1apS(UI_i9), 2048, num3, 8);
                                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.ezDzCv6)) {
                                                    nccOKIk2y(this, v1apS(i24), 2048, 64, 8);
                                                    nccOKIk2y(this, v1apS(i24), 2048, num6, 8);
                                                    UI_i9 = i24;
                                                    arrayList3 = arrayList5;
                                                    i10 = 8;
                                                    i7 = i29;
                                                    mKA2OqNGg2 = mKA2OqNGg4;
                                                    num3 = num6;
                                                    j0ipPBO2 = j0ipPBO4;
                                                    i11 = i32;
                                                } else {
                                                    y2rNGlqb y2rnglqb4 = bY4lO.j8bBm6Bc;
                                                    arrayList3 = arrayList5;
                                                    if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb4)) {
                                                        Object HFMOOd6dn2 = j0ipPBO5.HFMOOd6dn(bY4lO.kYyJL6z);
                                                        if (HFMOOd6dn2 == null) {
                                                            HFMOOd6dn2 = null;
                                                        }
                                                        wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn2;
                                                        if (wiscaxpx != null && wiscaxpx.f6rOkeW == 4) {
                                                            Object HFMOOd6dn3 = j0ipPBO5.HFMOOd6dn(y2rnglqb4);
                                                            if (HFMOOd6dn3 == null) {
                                                                HFMOOd6dn3 = null;
                                                            }
                                                            if (EffectDef_kpF3wsvz.efpUr(HFMOOd6dn3, Boolean.TRUE)) {
                                                                AccessibilityEvent AAWjF6fH = AAWjF6fH(v1apS(i24), 4);
                                                                fREUByvd freubyvd3 = freubyvd;
                                                                mKA2OqNGg2 = mKA2OqNGg4;
                                                                fREUByvd freubyvd4 = new fREUByvd(freubyvd3.f6rOkeW, true, mKA2OqNGg2, ve0l8zy8r4);
                                                                Object HFMOOd6dn4 = freubyvd4.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.f6rOkeW);
                                                                if (HFMOOd6dn4 == null) {
                                                                    HFMOOd6dn4 = null;
                                                                }
                                                                List list = (List) HFMOOd6dn4;
                                                                freubyvd = freubyvd3;
                                                                String f6rOkeW = list != null ? YoWW48r.f6rOkeW(list, ",", null, 62) : null;
                                                                Object HFMOOd6dn5 = freubyvd4.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.efpUr);
                                                                if (HFMOOd6dn5 == null) {
                                                                    HFMOOd6dn5 = null;
                                                                }
                                                                List list2 = (List) HFMOOd6dn5;
                                                                i7 = i29;
                                                                String f6rOkeW2 = list2 != null ? YoWW48r.f6rOkeW(list2, ",", null, 62) : null;
                                                                if (f6rOkeW != null) {
                                                                    AAWjF6fH.setContentDescription(f6rOkeW);
                                                                }
                                                                if (f6rOkeW2 != null) {
                                                                    AAWjF6fH.getText().add(f6rOkeW2);
                                                                }
                                                                kYyJL6z(AAWjF6fH);
                                                            } else {
                                                                i7 = i29;
                                                                mKA2OqNGg2 = mKA2OqNGg4;
                                                                nccOKIk2y(this, v1apS(i24), 2048, num6, 8);
                                                            }
                                                        } else {
                                                            i7 = i29;
                                                            mKA2OqNGg2 = mKA2OqNGg4;
                                                            nccOKIk2y(this, v1apS(i24), 2048, 64, 8);
                                                            nccOKIk2y(this, v1apS(i24), 2048, num6, 8);
                                                        }
                                                    } else {
                                                        i7 = i29;
                                                        mKA2OqNGg2 = mKA2OqNGg4;
                                                        if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.f6rOkeW)) {
                                                            int v1apS = v1apS(i24);
                                                            obj2.getClass();
                                                            u7AVZt5(v1apS, 2048, 4, (List) obj2);
                                                        } else {
                                                            y2rNGlqb y2rnglqb5 = bY4lO.JDp16;
                                                            String str3 = "";
                                                            if (!EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb5)) {
                                                                Integer num7 = num6;
                                                                UI_i9 = i24;
                                                                j0ipPBO2 = j0ipPBO4;
                                                                y2rNGlqb y2rnglqb6 = bY4lO.rDKpR1;
                                                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb6)) {
                                                                    Object HFMOOd6dn6 = j0ipPBO5.HFMOOd6dn(y2rnglqb5);
                                                                    if (HFMOOd6dn6 == null) {
                                                                        HFMOOd6dn6 = null;
                                                                    }
                                                                    Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) HFMOOd6dn6;
                                                                    if (zmx3Uz2p != null && (str = zmx3Uz2p.AAWjF6fH) != null) {
                                                                        str3 = str;
                                                                    }
                                                                    long j5 = ((daAp3zg) ve0l8zy8r4.UgSSdblux(y2rnglqb6)).f6rOkeW;
                                                                    num3 = num7;
                                                                    kYyJL6z(ETXmI(v1apS(UI_i9), Integer.valueOf((int) (j5 >> 32)), Integer.valueOf((int) (j5 & 4294967295L)), Integer.valueOf(str3.length()), IexGxNR(str3)));
                                                                    wG8XtF(i26);
                                                                    i11 = i32;
                                                                    i10 = 8;
                                                                } else {
                                                                    i11 = i32;
                                                                    num3 = num7;
                                                                    if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb2) || EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.O6GpiiET)) {
                                                                        qLct9R1Ik(mKA2OqNGg2);
                                                                        int size2 = arrayList4.size();
                                                                        int i35 = 0;
                                                                        while (true) {
                                                                            if (i35 >= size2) {
                                                                                r8tzIvSF2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((R8tzIvSF) arrayList4.get(i35)).ADIKda == UI_i9) {
                                                                                    r8tzIvSF2 = (R8tzIvSF) arrayList4.get(i35);
                                                                                    break;
                                                                                }
                                                                                i35++;
                                                                            }
                                                                        }
                                                                        r8tzIvSF2.getClass();
                                                                        Object HFMOOd6dn7 = j0ipPBO5.HFMOOd6dn(y2rnglqb2);
                                                                        if (HFMOOd6dn7 == null) {
                                                                            HFMOOd6dn7 = null;
                                                                        }
                                                                        r8tzIvSF2.yzolvGg = (io5tuv) HFMOOd6dn7;
                                                                        Object HFMOOd6dn8 = j0ipPBO5.HFMOOd6dn(bY4lO.O6GpiiET);
                                                                        if (HFMOOd6dn8 == null) {
                                                                            HFMOOd6dn8 = null;
                                                                        }
                                                                        r8tzIvSF2.LyrUgTu = (io5tuv) HFMOOd6dn8;
                                                                        if (r8tzIvSF2.AAWjF6fH.contains(r8tzIvSF2)) {
                                                                            this.ul9uLJUM.getSnapshotObserver().f6rOkeW(r8tzIvSF2, this.vnhhF08tq, new Ws0Rd(r8tzIvSF2, 1, this));
                                                                        }
                                                                        i10 = 8;
                                                                    } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, bY4lO.QVd7WzeM)) {
                                                                        obj2.getClass();
                                                                        if (((Boolean) obj2).booleanValue()) {
                                                                            i12 = 8;
                                                                            kYyJL6z(AAWjF6fH(v1apS(i26), 8));
                                                                        } else {
                                                                            i12 = 8;
                                                                        }
                                                                        nccOKIk2y(this, v1apS(i26), 2048, num3, i12);
                                                                        i10 = i12;
                                                                    } else {
                                                                        y2rNGlqb y2rnglqb7 = cSlMYE7u.LjzdkTaiR;
                                                                        if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb7)) {
                                                                            List list3 = (List) ve0l8zy8r4.UgSSdblux(y2rnglqb7);
                                                                            Object HFMOOd6dn9 = j0ipPBO2.HFMOOd6dn(y2rnglqb7);
                                                                            if (HFMOOd6dn9 == null) {
                                                                                HFMOOd6dn9 = null;
                                                                            }
                                                                            List list4 = (List) HFMOOd6dn9;
                                                                            if (list4 != null) {
                                                                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() > 0) {
                                                                                    list3.get(0).getClass();
                                                                                    Analytics_hLre3N.K9OlLG();
                                                                                    return;
                                                                                }
                                                                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() > 0) {
                                                                                    list4.get(0).getClass();
                                                                                    Analytics_hLre3N.K9OlLG();
                                                                                    return;
                                                                                }
                                                                                z2 = (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) ? false : true;
                                                                            }
                                                                            i10 = 8;
                                                                        } else {
                                                                            if (obj2 instanceof mVN6m5) {
                                                                                mVN6m5 mvn6m5 = (mVN6m5) obj2;
                                                                                Object HFMOOd6dn10 = j0ipPBO2.HFMOOd6dn(y2rnglqb);
                                                                                if (HFMOOd6dn10 == null) {
                                                                                    HFMOOd6dn10 = null;
                                                                                }
                                                                                if (mvn6m5 != HFMOOd6dn10) {
                                                                                    if (HFMOOd6dn10 instanceof mVN6m5) {
                                                                                        String str4 = mvn6m5.f6rOkeW;
                                                                                        mVN6m5 mvn6m52 = (mVN6m5) HFMOOd6dn10;
                                                                                        EevsR eevsR = mvn6m52.whjgU;
                                                                                        if (EffectDef_kpF3wsvz.efpUr(str4, mvn6m52.f6rOkeW)) {
                                                                                            EevsR eevsR2 = mvn6m5.whjgU;
                                                                                            if (eevsR2 == null) {
                                                                                            }
                                                                                            if (eevsR2 != null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z2 = false;
                                                                                i10 = 8;
                                                                            }
                                                                            z2 = true;
                                                                            i10 = 8;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (j0ipPBO5.ezDzCv6(cSlMYE7u.AAWjF6fH)) {
                                                                Object HFMOOd6dn11 = j0ipPBO4.HFMOOd6dn(y2rnglqb5);
                                                                if (HFMOOd6dn11 == null) {
                                                                    HFMOOd6dn11 = null;
                                                                }
                                                                Zmx3Uz2p zmx3Uz2p2 = (Zmx3Uz2p) HFMOOd6dn11;
                                                                if (zmx3Uz2p2 == null) {
                                                                    zmx3Uz2p2 = "";
                                                                }
                                                                Object HFMOOd6dn12 = j0ipPBO5.HFMOOd6dn(y2rnglqb5);
                                                                if (HFMOOd6dn12 == null) {
                                                                    HFMOOd6dn12 = null;
                                                                }
                                                                CharSequence charSequence = (Zmx3Uz2p) HFMOOd6dn12;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                CharSequence IexGxNR = IexGxNR(charSequence);
                                                                int length3 = zmx3Uz2p2.length();
                                                                int length4 = charSequence.length();
                                                                int i36 = length3 > length4 ? length4 : length3;
                                                                Integer num8 = num6;
                                                                int i37 = 0;
                                                                while (true) {
                                                                    i13 = length3;
                                                                    if (i37 >= i36) {
                                                                        i14 = length4;
                                                                        break;
                                                                    }
                                                                    i14 = length4;
                                                                    if (zmx3Uz2p2.charAt(i37) != charSequence.charAt(i37)) {
                                                                        break;
                                                                    }
                                                                    i37++;
                                                                    length3 = i13;
                                                                    length4 = i14;
                                                                }
                                                                int i38 = 0;
                                                                while (true) {
                                                                    if (i38 >= i36 - i37) {
                                                                        i15 = i38;
                                                                        break;
                                                                    }
                                                                    i15 = i38;
                                                                    if (zmx3Uz2p2.charAt((i13 - 1) - i38) != charSequence.charAt((i14 - 1) - i15)) {
                                                                        break;
                                                                    } else {
                                                                        i38 = i15 + 1;
                                                                    }
                                                                }
                                                                int i39 = (i13 - i15) - i37;
                                                                int i40 = (i14 - i15) - i37;
                                                                y2rNGlqb y2rnglqb8 = bY4lO.IexGxNR;
                                                                boolean ezDzCv6 = j0ipPBO4.ezDzCv6(y2rnglqb8);
                                                                boolean ezDzCv62 = j0ipPBO5.ezDzCv6(y2rnglqb8);
                                                                boolean ezDzCv63 = j0ipPBO4.ezDzCv6(bY4lO.JDp16);
                                                                boolean z5 = ezDzCv63 && !ezDzCv6 && ezDzCv62;
                                                                boolean z6 = ezDzCv63 && ezDzCv6 && !ezDzCv62;
                                                                if (z5 || z6) {
                                                                    j0ipPBO3 = j0ipPBO4;
                                                                    UI_i9 = i24;
                                                                    num4 = num8;
                                                                    ETXmI = ETXmI(v1apS(i24), num4, num8, Integer.valueOf(i14), IexGxNR);
                                                                } else {
                                                                    j0ipPBO3 = j0ipPBO4;
                                                                    ETXmI = AAWjF6fH(v1apS(i24), 16);
                                                                    ETXmI.setFromIndex(i37);
                                                                    ETXmI.setRemovedCount(i39);
                                                                    ETXmI.setAddedCount(i40);
                                                                    ETXmI.setBeforeText(zmx3Uz2p2);
                                                                    ETXmI.getText().add(IexGxNR);
                                                                    UI_i9 = i24;
                                                                    num4 = num8;
                                                                }
                                                                ETXmI.setClassName("android.widget.EditText");
                                                                kYyJL6z(ETXmI);
                                                                if (z5 || z6) {
                                                                    long j6 = ((daAp3zg) ve0l8zy8r4.UgSSdblux(bY4lO.rDKpR1)).f6rOkeW;
                                                                    num5 = num4;
                                                                    ETXmI.setFromIndex((int) (j6 >> 32));
                                                                    ETXmI.setToIndex((int) (j6 & 4294967295L));
                                                                    kYyJL6z(ETXmI);
                                                                } else {
                                                                    num5 = num4;
                                                                }
                                                                i11 = i32;
                                                                num3 = num5;
                                                                j0ipPBO2 = j0ipPBO3;
                                                                i10 = 8;
                                                            } else {
                                                                Integer num9 = num6;
                                                                UI_i9 = i24;
                                                                nccOKIk2y(this, v1apS(UI_i9), 2048, Integer.valueOf(i19), 8);
                                                                i10 = 8;
                                                                i11 = i32;
                                                                num3 = num9;
                                                                j0ipPBO2 = j0ipPBO4;
                                                            }
                                                        }
                                                    }
                                                    num3 = num6;
                                                    UI_i9 = i24;
                                                    j0ipPBO2 = j0ipPBO4;
                                                    i11 = i32;
                                                    i10 = 8;
                                                }
                                            } else {
                                                ve0l8zy8r2 = ve0l8zy8r3;
                                                arrayList3 = arrayList5;
                                                j = j4;
                                                i7 = i29;
                                                Ads_i8 = i30;
                                                mKA2OqNGg2 = mKA2OqNGg4;
                                                num3 = num6;
                                                UI_i9 = i24;
                                                j0ipPBO2 = j0ipPBO4;
                                                i10 = i25;
                                                i11 = length2;
                                            }
                                            long j7 = j >> i10;
                                            i25 = i10;
                                            i24 = UI_i9;
                                            mKA2OqNGg4 = mKA2OqNGg2;
                                            i30 = Ads_i8 + 1;
                                            length2 = i11;
                                            j4 = j7;
                                            num6 = num3;
                                            j0ipPBO4 = j0ipPBO2;
                                            i29 = i7;
                                            ve0l8zy8r3 = ve0l8zy8r2;
                                            arrayList5 = arrayList3;
                                        }
                                        i5 = i24;
                                        ve0l8zy8r = ve0l8zy8r3;
                                        arrayList2 = arrayList5;
                                        mKA2OqNGg = mKA2OqNGg4;
                                        Ads_z = true;
                                        num2 = num6;
                                        i6 = length2;
                                        int i41 = i29;
                                        j0ipPBO = j0ipPBO4;
                                        if (i41 != i25) {
                                            break;
                                        }
                                    } else {
                                        i5 = i24;
                                        ve0l8zy8r = ve0l8zy8r3;
                                        j0ipPBO = j0ipPBO4;
                                        arrayList2 = arrayList5;
                                        mKA2OqNGg = mKA2OqNGg4;
                                        Ads_z = true;
                                        num2 = num6;
                                        i6 = length2;
                                    }
                                    if (i28 == i6) {
                                        break;
                                    }
                                    i24 = i5;
                                    j0ipPBO4 = j0ipPBO;
                                    mKA2OqNGg4 = mKA2OqNGg;
                                    freubyvd2 = freubyvd;
                                    ve0l8zy8r3 = ve0l8zy8r;
                                    i25 = 8;
                                    i27 = i28 + 1;
                                    length2 = i6;
                                    num6 = num2;
                                    arrayList5 = arrayList2;
                                }
                            } else {
                                ve0l8zy8r = ve0l8zy8r3;
                                arrayList2 = arrayList5;
                                i3 = i22;
                                freubyvd = freubyvd2;
                                Ads_z = true;
                                num2 = num6;
                                i5 = i24;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = ve0l8zy8r.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    } else {
                                        if (!freubyvd.QVd7WzeM().ADIKda.ezDzCv6((y2rNGlqb) ((Map.Entry) it.next()).getKey())) {
                                            z3 = Ads_z;
                                            break;
                                        }
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                DataModel_i21 = 8;
                                nccOKIk2y(this, v1apS(i5), 2048, num2, 8);
                            } else {
                                DataModel_i21 = 8;
                            }
                            j3 >>= DataModel_i21;
                            i23 = i2 + 1;
                            jl9j4PdX2 = jl9j4PdX;
                            num6 = num2;
                            iArr3 = iArr2;
                            jArr3 = jArr2;
                            i18 = i4;
                            i22 = i3;
                            arrayList5 = arrayList2;
                        }
                    }
                    i2 = i23;
                    arrayList2 = arrayList5;
                    iArr2 = iArr3;
                    jArr2 = jArr3;
                    i3 = i22;
                    i4 = i18;
                    num2 = num6;
                    j3 >>= DataModel_i21;
                    i23 = i2 + 1;
                    jl9j4PdX2 = jl9j4PdX;
                    num6 = num2;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i18 = i4;
                    i22 = i3;
                    arrayList5 = arrayList2;
                }
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i42 = i18;
                num = num6;
                if (i22 != DataModel_i21) {
                    return;
                } else {
                    i = i42;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                num = num6;
                i = i18;
            }
            if (i == i20) {
                return;
            }
            i18 = i + 1;
            jl9j4PdX2 = jl9j4PdX;
            length = i20;
            num6 = num;
            i16 = i19;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
            i17 = 0;
        }
    }

    public final void efpUr(int i, int i2, String str) {
        AccessibilityEvent AAWjF6fH = AAWjF6fH(v1apS(i), 32);
        AAWjF6fH.setContentChangeTypes(i2);
        if (str != null) {
            AAWjF6fH.getText().add(str);
        }
        kYyJL6z(AAWjF6fH);
    }

    @Override // defpackage.UI_d8JNVniWx
    public final GLRender_qv0 f6rOkeW(View view) {
        return this.yzolvGg;
    }

    public final boolean kYyJL6z(AccessibilityEvent accessibilityEvent) {
        if (!VqSO4Lt()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.qLct9R1Ik = true;
        }
        try {
            return ((Boolean) this.UgSSdblux.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.qLct9R1Ik = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l844Z(int i, IpEYJvcJe ipEYJvcJe, String str, Bundle bundle) {
        fREUByvd freubyvd;
        Region Nz1TwXGk;
        float[] j8bBm6Bc;
        Rect lfEweIeJ;
        QM13DLl5f ETXmI;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i2;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo2 = ipEYJvcJe.f6rOkeW;
        AygWxDl aygWxDl = (AygWxDl) wZgCypW().whjgU(i);
        if (aygWxDl == null || (freubyvd = aygWxDl.f6rOkeW) == null) {
            return;
        }
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
        String K9OlLG = K9OlLG(freubyvd);
        if (EffectDef_kpF3wsvz.efpUr(str, this.lfEweIeJ)) {
            int ul9uLJUM = this.JDp16.ul9uLJUM(i);
            if (ul9uLJUM != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, ul9uLJUM);
                return;
            }
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, this.j8bBm6Bc)) {
            int ul9uLJUM2 = this.rDKpR1.ul9uLJUM(i);
            if (ul9uLJUM2 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, ul9uLJUM2);
                return;
            }
            return;
        }
        S5IhT s5IhT = null;
        if (j0ipPBO.ezDzCv6(cSlMYE7u.f6rOkeW) && bundle != null && EffectDef_kpF3wsvz.efpUr(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i4 <= 0 || i3 < 0) {
                return;
            }
            if (i3 < (K9OlLG != null ? K9OlLG.length() : Integer.MAX_VALUE) && (ETXmI = PoseTrack_WFQv2VwP.ETXmI(ve0l8zy8r)) != null) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i3 + i5;
                    if (i6 >= ETXmI.f6rOkeW.f6rOkeW.AAWjF6fH.length()) {
                        arrayList.add(s5IhT);
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        i2 = i4;
                    } else {
                        G47j96X whjgU = ETXmI.whjgU(i6);
                        S5IhT ul9uLJUM3 = freubyvd.ul9uLJUM();
                        long j = 0;
                        if (ul9uLJUM3 != null) {
                            if (!ul9uLJUM3.VlVBNV4cW().v1apS) {
                                ul9uLJUM3 = s5IhT;
                            }
                            if (ul9uLJUM3 != null) {
                                j = ul9uLJUM3.w1oFEcp8(0L);
                            }
                        }
                        G47j96X ADIKda = whjgU.ADIKda(j);
                        G47j96X HFMOOd6dn = freubyvd.HFMOOd6dn();
                        if ((ADIKda.HFMOOd6dn(HFMOOd6dn) ? ADIKda.l844Z(HFMOOd6dn) : s5IhT) != 0) {
                            Graphics_x1Yof7A x1yof7a = this.ul9uLJUM;
                            long rj2oTU = x1yof7a.rj2oTU((Float.floatToRawIntBits(r10.whjgU) & 4294967295L) | (Float.floatToRawIntBits(r10.f6rOkeW) << 32));
                            long rj2oTU2 = x1yof7a.rj2oTU((Float.floatToRawIntBits(r10.ezDzCv6) << 32) | (Float.floatToRawIntBits(r10.ul9uLJUM) & 4294967295L));
                            int i7 = (int) (rj2oTU >> 32);
                            int Ads_i8 = (int) (rj2oTU2 >> 32);
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            i2 = i4;
                            int UI_i9 = (int) (rj2oTU & 4294967295L);
                            int i10 = (int) (rj2oTU2 & 4294967295L);
                            rectF = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(Ads_i8)), Math.min(Float.intBitsToFloat(UI_i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(Ads_i8)), Math.max(Float.intBitsToFloat(UI_i9), Float.intBitsToFloat(i10)));
                        } else {
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            i2 = i4;
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i5++;
                    i4 = i2;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    s5IhT = null;
                }
                accessibilityNodeInfo2.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
            return;
        }
        y2rNGlqb y2rnglqb = bY4lO.u7AVZt5;
        if (j0ipPBO.ezDzCv6(y2rnglqb) && bundle != null && EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.testTag")) {
            Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(y2rnglqb);
            String str2 = (String) (HFMOOd6dn2 == null ? null : HFMOOd6dn2);
            if (str2 != null) {
                accessibilityNodeInfo2.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo2.getExtras().putInt(str, freubyvd.HFMOOd6dn);
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.shapeType")) {
            Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(bY4lO.nxY6Wnl);
            QSmcwHoKz qSmcwHoKz = (QSmcwHoKz) (HFMOOd6dn3 == null ? null : HFMOOd6dn3);
            if (qSmcwHoKz != null) {
                EffectDef_ZbzY8 QVd7WzeM = QVd7WzeM(qSmcwHoKz, freubyvd);
                if (QVd7WzeM instanceof f0T4Eu) {
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", lfEweIeJ(QVd7WzeM));
                    return;
                } else if (QVd7WzeM instanceof C1gnnE) {
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", lfEweIeJ(QVd7WzeM));
                    accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", j8bBm6Bc(QVd7WzeM));
                    return;
                } else if (!(QVd7WzeM instanceof esWKYGPM)) {
                    Analytics_hLre3N.ADIKda();
                    return;
                } else {
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", Nz1TwXGk(QVd7WzeM));
                    return;
                }
            }
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(bY4lO.nxY6Wnl);
            QSmcwHoKz qSmcwHoKz2 = (QSmcwHoKz) (HFMOOd6dn4 == null ? null : HFMOOd6dn4);
            if (qSmcwHoKz2 == null || (lfEweIeJ = lfEweIeJ(QVd7WzeM(qSmcwHoKz2, freubyvd))) == null) {
                return;
            }
            accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", lfEweIeJ);
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object HFMOOd6dn5 = j0ipPBO.HFMOOd6dn(bY4lO.nxY6Wnl);
            QSmcwHoKz qSmcwHoKz3 = (QSmcwHoKz) (HFMOOd6dn5 == null ? null : HFMOOd6dn5);
            if (qSmcwHoKz3 == null || (j8bBm6Bc = j8bBm6Bc(QVd7WzeM(qSmcwHoKz3, freubyvd))) == null) {
                return;
            }
            accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", j8bBm6Bc);
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object HFMOOd6dn6 = j0ipPBO.HFMOOd6dn(bY4lO.nxY6Wnl);
            QSmcwHoKz qSmcwHoKz4 = (QSmcwHoKz) (HFMOOd6dn6 == null ? null : HFMOOd6dn6);
            if (qSmcwHoKz4 == null || (Nz1TwXGk = Nz1TwXGk(QVd7WzeM(qSmcwHoKz4, freubyvd))) == null) {
                return;
            }
            accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", Nz1TwXGk);
        }
    }

    public final boolean pCMOplmOO(long j, int i, boolean Ads_z) {
        y2rNGlqb y2rnglqb;
        int i2;
        if (EffectDef_kpF3wsvz.efpUr(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Jl9j4PdX wZgCypW = wZgCypW();
            if (!GXIrryl0.ul9uLJUM(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (Ads_z) {
                    y2rnglqb = bY4lO.O6GpiiET;
                } else {
                    if (Ads_z) {
                        Analytics_hLre3N.ADIKda();
                        return false;
                    }
                    y2rnglqb = bY4lO.rGxYDgGQl;
                }
                Object[] objArr = wZgCypW.ezDzCv6;
                long[] jArr = wZgCypW.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    AygWxDl aygWxDl = (AygWxDl) objArr[(i3 << 3) + i6];
                                    ulLZ5hwB ullz5hwb = aygWxDl.whjgU;
                                    float f = ullz5hwb.f6rOkeW;
                                    i2 = i4;
                                    float f2 = ullz5hwb.whjgU;
                                    float f3 = ullz5hwb.ezDzCv6;
                                    float f4 = ullz5hwb.ul9uLJUM;
                                    float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((intBitsToFloat2 < f4) & (intBitsToFloat >= f) & (intBitsToFloat < f3) & (intBitsToFloat2 >= f2)) {
                                        Object HFMOOd6dn = aygWxDl.f6rOkeW.ul9uLJUM.ADIKda.HFMOOd6dn(y2rnglqb);
                                        if (HFMOOd6dn == null) {
                                            HFMOOd6dn = null;
                                        }
                                        io5tuv io5tuvVar = (io5tuv) HFMOOd6dn;
                                        if (io5tuvVar != null) {
                                            OeH2scV0n oeH2scV0n = io5tuvVar.f6rOkeW;
                                            if (i < 0) {
                                                if (((Number) oeH2scV0n.f6rOkeW()).floatValue() <= TimelineKeyframeEngine.ezDzCv6) {
                                                }
                                                z2 = true;
                                            } else {
                                                if (((Number) oeH2scV0n.f6rOkeW()).floatValue() >= ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue()) {
                                                }
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void qLct9R1Ik(MKA2OqNGg mKA2OqNGg) {
        if (this.u7AVZt5.add(mKA2OqNGg)) {
            this.nccOKIk2y.qLct9R1Ik(RHta768t.f6rOkeW);
        }
    }

    public final boolean rDKpR1(fREUByvd freubyvd, int i, int i2, boolean Ads_z) {
        String K9OlLG;
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        int i3 = freubyvd.HFMOOd6dn;
        y2rNGlqb y2rnglqb = cSlMYE7u.ADIKda;
        if (ve0l8zy8r.ADIKda.ezDzCv6(y2rnglqb) && EffectDef_VVuLd.ezDzCv6(freubyvd)) {
            GDlMcAC gDlMcAC = (GDlMcAC) ((mVN6m5) freubyvd.ul9uLJUM.UgSSdblux(y2rnglqb)).whjgU;
            if (gDlMcAC != null) {
                return ((Boolean) gDlMcAC.whjgU(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(Ads_z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.LjzdkTaiR) && (K9OlLG = K9OlLG(freubyvd)) != null) {
            if (i < 0 || i != i2 || i2 > K9OlLG.length()) {
                i = -1;
            }
            this.LjzdkTaiR = i;
            boolean z2 = K9OlLG.length() > 0;
            kYyJL6z(ETXmI(v1apS(i3), z2 ? Integer.valueOf(this.LjzdkTaiR) : null, z2 ? Integer.valueOf(this.LjzdkTaiR) : null, z2 ? Integer.valueOf(K9OlLG.length()) : null, K9OlLG));
            wG8XtF(i3);
            return true;
        }
        return false;
    }

    public final boolean u7AVZt5(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !VqSO4Lt()) {
            return false;
        }
        AccessibilityEvent AAWjF6fH = AAWjF6fH(i, i2);
        if (num != null) {
            AAWjF6fH.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            AAWjF6fH.setContentDescription(YoWW48r.f6rOkeW(list, ",", null, 62));
        }
        return kYyJL6z(AAWjF6fH);
    }

    public final int v1apS(int i) {
        if (i == this.ul9uLJUM.getSemanticsOwner().f6rOkeW().HFMOOd6dn) {
            return -1;
        }
        return i;
    }

    public final void wDcZsq(MKA2OqNGg mKA2OqNGg, eQ19LYR eq19lyr) {
        ve0l8Zy8R kYyJL6z;
        if (mKA2OqNGg.Nz1TwXGk() && !this.ul9uLJUM.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(mKA2OqNGg)) {
            MKA2OqNGg mKA2OqNGg2 = null;
            if (!mKA2OqNGg.HyZdy.pCMOplmOO(8)) {
                mKA2OqNGg = mKA2OqNGg.O6GpiiET();
                while (true) {
                    if (mKA2OqNGg == null) {
                        mKA2OqNGg = null;
                        break;
                    } else if (mKA2OqNGg.HyZdy.pCMOplmOO(8)) {
                        break;
                    } else {
                        mKA2OqNGg = mKA2OqNGg.O6GpiiET();
                    }
                }
            }
            if (mKA2OqNGg == null || (kYyJL6z = mKA2OqNGg.kYyJL6z()) == null) {
                return;
            }
            if (!kYyJL6z.QVd7WzeM) {
                MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
                while (true) {
                    if (O6GpiiET != null) {
                        ve0l8Zy8R kYyJL6z2 = O6GpiiET.kYyJL6z();
                        if (kYyJL6z2 != null && kYyJL6z2.QVd7WzeM) {
                            mKA2OqNGg2 = O6GpiiET;
                            break;
                        }
                        O6GpiiET = O6GpiiET.O6GpiiET();
                    } else {
                        break;
                    }
                }
                if (mKA2OqNGg2 != null) {
                    mKA2OqNGg = mKA2OqNGg2;
                }
            }
            int i = mKA2OqNGg.AAWjF6fH;
            if (eq19lyr.f6rOkeW(i)) {
                nccOKIk2y(this, v1apS(i), 2048, 1, 8);
            }
        }
    }

    public final void wG8XtF(int i) {
        I05U2X7 i05u2x7 = this.wG8XtF;
        if (i05u2x7 != null) {
            fREUByvd freubyvd = i05u2x7.f6rOkeW;
            if (i != freubyvd.HFMOOd6dn) {
                return;
            }
            if (SystemClock.uptimeMillis() - i05u2x7.UgSSdblux <= 1000) {
                AccessibilityEvent AAWjF6fH = AAWjF6fH(v1apS(freubyvd.HFMOOd6dn), 131072);
                AAWjF6fH.setFromIndex(i05u2x7.ul9uLJUM);
                AAWjF6fH.setToIndex(i05u2x7.l844Z);
                AAWjF6fH.setAction(i05u2x7.whjgU);
                AAWjF6fH.setMovementGranularity(i05u2x7.ezDzCv6);
                AAWjF6fH.getText().add(K9OlLG(freubyvd));
                kYyJL6z(AAWjF6fH);
            }
        }
        this.wG8XtF = null;
    }

    public final Jl9j4PdX wZgCypW() {
        if (this.efpUr) {
            this.efpUr = false;
            Graphics_x1Yof7A x1yof7a = this.ul9uLJUM;
            this.YjE2wtb2 = AudioDecodeAAC_Merged.kYyJL6z(x1yof7a.getSemanticsOwner());
            if (VqSO4Lt()) {
                Gd97N gd97N = this.YjE2wtb2;
                Resources resources = x1yof7a.getContext().getResources();
                aWTqYk awtqyk = this.JDp16;
                awtqyk.f6rOkeW();
                aWTqYk awtqyk2 = this.rDKpR1;
                awtqyk2.f6rOkeW();
                AygWxDl aygWxDl = (AygWxDl) gd97N.whjgU(-1);
                fREUByvd freubyvd = aygWxDl != null ? aygWxDl.f6rOkeW : null;
                freubyvd.getClass();
                int i = 1;
                ArrayList whjgU = L0nfq.whjgU(freubyvd, new PoseTrack_mJxlXbh(i, gd97N), new PoseTrack_mJxlXbh(2, resources), Timeline_xc1.LjzdkTaiR(freubyvd));
                int size = whjgU.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((fREUByvd) whjgU.get(i - 1)).HFMOOd6dn;
                        int i3 = ((fREUByvd) whjgU.get(i)).HFMOOd6dn;
                        awtqyk.UgSSdblux(i2, i3);
                        awtqyk2.UgSSdblux(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.YjE2wtb2;
    }

    public final int yzolvGg(fREUByvd freubyvd) {
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        if (!ve0l8zy8r.ADIKda.ezDzCv6(bY4lO.f6rOkeW)) {
            y2rNGlqb y2rnglqb = bY4lO.rDKpR1;
            if (ve0l8zy8r.ADIKda.ezDzCv6(y2rnglqb)) {
                return (int) (((daAp3zg) ve0l8zy8r.UgSSdblux(y2rnglqb)).f6rOkeW & 4294967295L);
            }
        }
        return this.LjzdkTaiR;
    }
}
