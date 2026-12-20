package defpackage;

import android.R;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final class PoseTrack_FMZ0sF4cE extends GLRender_qv0 {
    public final /* synthetic */ PoseTrack_iiBFhl6 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_FMZ0sF4cE(PoseTrack_iiBFhl6 iibfhl6) {
        super(2);
        this.yzolvGg = iibfhl6;
    }

    @Override // defpackage.GLRender_qv0
    public final IpEYJvcJe K9OlLG(int i) {
        PoseTrack_iiBFhl6 iibfhl6 = this.yzolvGg;
        if (i != 1) {
            if (i == 2) {
                return yzolvGg(iibfhl6.LyrUgTu);
            }
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Unknown focus type: "));
            return null;
        }
        int i2 = iibfhl6.wZgCypW;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return yzolvGg(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004f, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT >= 34 ? defpackage.J2RMQf.pCMOplmOO(r4) : true) == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x01a7, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x06ed, code lost:
    
        if (r0 != 16) goto L514;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x07a0  */
    @Override // defpackage.GLRender_qv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean VqSO4Lt(int i, int i2, Bundle bundle) {
        fREUByvd freubyvd;
        int i3;
        DRR6J drr6j;
        int i4;
        int i5;
        QM13DLl5f ETXmI;
        OeH2scV0n oeH2scV0n;
        OeH2scV0n oeH2scV0n2;
        OeH2scV0n oeH2scV0n3;
        OeH2scV0n oeH2scV0n4;
        float f;
        float f2;
        Float f3;
        boolean Ads_z;
        mVN6m5 mvn6m5;
        OeH2scV0n oeH2scV0n5;
        float intBitsToFloat;
        mVN6m5 mvn6m52;
        OeH2scV0n oeH2scV0n6;
        dLG4I dlg4i;
        OeH2scV0n oeH2scV0n7;
        OeH2scV0n oeH2scV0n8;
        OeH2scV0n oeH2scV0n9;
        OeH2scV0n oeH2scV0n10;
        OeH2scV0n oeH2scV0n11;
        dLG4I dlg4i2;
        mVN6m5 mvn6m53;
        long j;
        Object HFMOOd6dn;
        float f4;
        float f5;
        HZG6iE9 hZG6iE9;
        dLG4I dlg4i3;
        OeH2scV0n oeH2scV0n12;
        OeH2scV0n oeH2scV0n13;
        OeH2scV0n oeH2scV0n14;
        OeH2scV0n oeH2scV0n15;
        OeH2scV0n oeH2scV0n16;
        PoseTrack_iiBFhl6 iibfhl6 = this.yzolvGg;
        AccessibilityManager accessibilityManager = iibfhl6.HFMOOd6dn;
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        Graphics_x1Yof7A x1yof7a = iibfhl6.ul9uLJUM;
        AygWxDl aygWxDl = (AygWxDl) iibfhl6.wZgCypW().whjgU(i);
        if (aygWxDl != null && (freubyvd = aygWxDl.f6rOkeW) != null) {
            MKA2OqNGg mKA2OqNGg = freubyvd.ezDzCv6;
            int i6 = freubyvd.HFMOOd6dn;
            ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
            J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
            Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(bY4lO.LyrUgTu);
            if (HFMOOd6dn2 == null) {
                HFMOOd6dn2 = null;
            }
            Boolean bool = Boolean.TRUE;
            if (EffectDef_kpF3wsvz.efpUr(HFMOOd6dn2, bool)) {
            }
            if (i2 == 64) {
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = iibfhl6.LyrUgTu) == i) {
                    return false;
                }
                if (i3 != Integer.MIN_VALUE) {
                    PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i3, Parser.ARGC_LIMIT, null, 12);
                }
                iibfhl6.LyrUgTu = i;
                x1yof7a.invalidate();
                PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i, 32768, null, 12);
                return true;
            }
            if (i2 == 128) {
                if (iibfhl6.LyrUgTu != i) {
                    return false;
                }
                iibfhl6.LyrUgTu = Integer.MIN_VALUE;
                iibfhl6.K9OlLG = null;
                x1yof7a.invalidate();
                PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i, Parser.ARGC_LIMIT, null, 12);
                return true;
            }
            if (i2 == 256 || i2 == 512) {
                if (bundle != null) {
                    int i7 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z2 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z3 = i2 == 256;
                    Integer num = iibfhl6.kYyJL6z;
                    if (num == null || i6 != num.intValue()) {
                        iibfhl6.LjzdkTaiR = -1;
                        iibfhl6.kYyJL6z = Integer.valueOf(i6);
                    }
                    String K9OlLG = PoseTrack_iiBFhl6.K9OlLG(freubyvd);
                    if (K9OlLG != null && K9OlLG.length() != 0) {
                        String K9OlLG2 = PoseTrack_iiBFhl6.K9OlLG(freubyvd);
                        if (K9OlLG2 != null && K9OlLG2.length() != 0) {
                            if (i7 == 1) {
                                Locale locale = x1yof7a.getContext().getResources().getConfiguration().locale;
                                if (y8cwm0.UgSSdblux == null) {
                                    y8cwm0 y8cwm0Var = new y8cwm0(0);
                                    y8cwm0Var.l844Z = BreakIterator.getCharacterInstance(locale);
                                    y8cwm0.UgSSdblux = y8cwm0Var;
                                }
                                y8cwm0 y8cwm0Var2 = y8cwm0.UgSSdblux;
                                y8cwm0Var2.getClass();
                                y8cwm0Var2.qLct9R1Ik(K9OlLG2);
                                drr6j = y8cwm0Var2;
                            } else if (i7 != 2) {
                                if (i7 != 4) {
                                    if (i7 == 8) {
                                        if (i1US0BWaU.ul9uLJUM == null) {
                                            i1US0BWaU.ul9uLJUM = new i1US0BWaU(0);
                                        }
                                        i1US0BWaU i1us0bwau = i1US0BWaU.ul9uLJUM;
                                        i1us0bwau.getClass();
                                        i1us0bwau.whjgU = K9OlLG2;
                                        drr6j = i1us0bwau;
                                    }
                                }
                                if (j0ipPBO.ezDzCv6(cSlMYE7u.f6rOkeW) && (ETXmI = PoseTrack_WFQv2VwP.ETXmI(ve0l8zy8r)) != null) {
                                    if (i7 == 4) {
                                        if (y8cwm0.pCMOplmOO == null) {
                                            y8cwm0.pCMOplmOO = new y8cwm0(2);
                                        }
                                        y8cwm0 y8cwm0Var3 = y8cwm0.pCMOplmOO;
                                        y8cwm0Var3.getClass();
                                        y8cwm0Var3.whjgU = K9OlLG2;
                                        y8cwm0Var3.l844Z = ETXmI;
                                        drr6j = y8cwm0Var3;
                                    } else {
                                        if (Uv6uVo.UgSSdblux == null) {
                                            Uv6uVo uv6uVo = new Uv6uVo(0);
                                            new Rect();
                                            Uv6uVo.UgSSdblux = uv6uVo;
                                        }
                                        Uv6uVo uv6uVo2 = Uv6uVo.UgSSdblux;
                                        uv6uVo2.getClass();
                                        uv6uVo2.whjgU = K9OlLG2;
                                        uv6uVo2.ul9uLJUM = ETXmI;
                                        uv6uVo2.l844Z = freubyvd;
                                        drr6j = uv6uVo2;
                                    }
                                }
                            } else {
                                Locale locale2 = x1yof7a.getContext().getResources().getConfiguration().locale;
                                if (y8cwm0.HFMOOd6dn == null) {
                                    y8cwm0 y8cwm0Var4 = new y8cwm0(1);
                                    y8cwm0Var4.l844Z = BreakIterator.getWordInstance(locale2);
                                    y8cwm0.HFMOOd6dn = y8cwm0Var4;
                                }
                                y8cwm0 y8cwm0Var5 = y8cwm0.HFMOOd6dn;
                                y8cwm0Var5.getClass();
                                y8cwm0Var5.qLct9R1Ik(K9OlLG2);
                                drr6j = y8cwm0Var5;
                            }
                            if (drr6j != null) {
                                int yzolvGg = iibfhl6.yzolvGg(freubyvd);
                                if (yzolvGg == -1) {
                                    yzolvGg = z3 ? 0 : K9OlLG.length();
                                }
                                int[] whjgU = z3 ? drr6j.whjgU(yzolvGg) : drr6j.HFMOOd6dn(yzolvGg);
                                if (whjgU != null) {
                                    int Ads_i8 = whjgU[0];
                                    int UI_i9 = whjgU[1];
                                    if (z2 && !j0ipPBO.ezDzCv6(bY4lO.f6rOkeW) && j0ipPBO.ezDzCv6(bY4lO.JDp16)) {
                                        i4 = iibfhl6.LyrUgTu(freubyvd);
                                        if (i4 == -1) {
                                            i4 = z3 ? Ads_i8 : UI_i9;
                                        }
                                        i5 = z3 ? UI_i9 : Ads_i8;
                                    } else {
                                        i4 = z3 ? UI_i9 : Ads_i8;
                                        i5 = i4;
                                    }
                                    iibfhl6.wG8XtF = new I05U2X7(freubyvd, z3 ? 256 : 512, i7, Ads_i8, UI_i9, SystemClock.uptimeMillis());
                                    iibfhl6.rDKpR1(freubyvd, i4, i5, true);
                                    return true;
                                }
                            }
                        }
                        drr6j = null;
                        if (drr6j != null) {
                        }
                    }
                }
            } else if (i2 == 16384) {
                Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(cSlMYE7u.K9OlLG);
                mVN6m5 mvn6m54 = (mVN6m5) (HFMOOd6dn3 == null ? null : HFMOOd6dn3);
                if (mvn6m54 != null && (oeH2scV0n = (OeH2scV0n) mvn6m54.whjgU) != null) {
                    return ((Boolean) oeH2scV0n.f6rOkeW()).booleanValue();
                }
            } else {
                if (i2 == 131072) {
                    boolean rDKpR1 = iibfhl6.rDKpR1(freubyvd, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
                    if (rDKpR1) {
                        PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, iibfhl6.v1apS(i6), 0, null, 12);
                    }
                    return rDKpR1;
                }
                if (EffectDef_VVuLd.ezDzCv6(freubyvd)) {
                    if (i2 == 1) {
                        if (x1yof7a.isInTouchMode()) {
                            x1yof7a.requestFocusFromTouch();
                        }
                        Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(cSlMYE7u.v1apS);
                        mVN6m5 mvn6m55 = (mVN6m5) (HFMOOd6dn4 == null ? null : HFMOOd6dn4);
                        if (mvn6m55 != null && (oeH2scV0n2 = (OeH2scV0n) mvn6m55.whjgU) != null) {
                            return ((Boolean) oeH2scV0n2.f6rOkeW()).booleanValue();
                        }
                    } else if (i2 != 2) {
                        bf7HG bf7hg = bf7HG.AAWjF6fH;
                        switch (i2) {
                            case 16:
                                Object HFMOOd6dn5 = j0ipPBO.HFMOOd6dn(cSlMYE7u.whjgU);
                                if (HFMOOd6dn5 == null) {
                                    HFMOOd6dn5 = null;
                                }
                                mVN6m5 mvn6m56 = (mVN6m5) HFMOOd6dn5;
                                Boolean bool2 = (mvn6m56 == null || (oeH2scV0n3 = (OeH2scV0n) mvn6m56.whjgU) == null) ? null : (Boolean) oeH2scV0n3.f6rOkeW();
                                PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i, 1, null, 12);
                                if (bool2 != null) {
                                    return bool2.booleanValue();
                                }
                                break;
                            case 32:
                                Object HFMOOd6dn6 = j0ipPBO.HFMOOd6dn(cSlMYE7u.ezDzCv6);
                                mVN6m5 mvn6m57 = (mVN6m5) (HFMOOd6dn6 == null ? null : HFMOOd6dn6);
                                if (mvn6m57 != null && (oeH2scV0n4 = (OeH2scV0n) mvn6m57.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n4.f6rOkeW()).booleanValue();
                                }
                                break;
                            case 4096:
                            case 8192:
                                boolean Ads_z4 = i2 == 4096;
                                boolean z5 = i2 == 8192;
                                boolean z6 = i2 == 16908345;
                                boolean z7 = i2 == 16908347;
                                boolean z8 = i2 == 16908344;
                                boolean z9 = i2 == 16908346;
                                boolean z10 = z6 || z7 || Ads_z4 || z5;
                                boolean z11 = z8 || z9 || Ads_z4 || z5;
                                if (Ads_z4 || z5) {
                                    Object HFMOOd6dn7 = j0ipPBO.HFMOOd6dn(bY4lO.ezDzCv6);
                                    if (HFMOOd6dn7 == null) {
                                        HFMOOd6dn7 = null;
                                    }
                                    wmLvcBAm wmlvcbam = (wmLvcBAm) HFMOOd6dn7;
                                    Object HFMOOd6dn8 = j0ipPBO.HFMOOd6dn(cSlMYE7u.pCMOplmOO);
                                    if (HFMOOd6dn8 == null) {
                                        HFMOOd6dn8 = null;
                                    }
                                    mVN6m5 mvn6m58 = (mVN6m5) HFMOOd6dn8;
                                    if (wmlvcbam != null) {
                                        PZx69Wt pZx69Wt = wmlvcbam.whjgU;
                                        if (mvn6m58 != null) {
                                            float f6 = pZx69Wt.AAWjF6fH;
                                            float UI_f7 = pZx69Wt.ADIKda;
                                            float floatValue = Float.valueOf(f6).floatValue();
                                            float floatValue2 = Float.valueOf(UI_f7).floatValue();
                                            if (floatValue < floatValue2) {
                                                floatValue = floatValue2;
                                            }
                                            float floatValue3 = Float.valueOf(UI_f7).floatValue();
                                            float floatValue4 = Float.valueOf(pZx69Wt.AAWjF6fH).floatValue();
                                            if (floatValue3 > floatValue4) {
                                                floatValue3 = floatValue4;
                                            }
                                            int i10 = wmlvcbam.ezDzCv6;
                                            if (i10 > 0) {
                                                f = floatValue - floatValue3;
                                                f2 = i10 + 1;
                                            } else {
                                                f = floatValue - floatValue3;
                                                f2 = 20.0f;
                                            }
                                            float f8 = f / f2;
                                            if (z5) {
                                                f8 = -f8;
                                            }
                                            dLG4I dlg4i4 = (dLG4I) mvn6m58.whjgU;
                                            if (dlg4i4 != null) {
                                                return ((Boolean) dlg4i4.invoke(Float.valueOf(wmlvcbam.f6rOkeW + f8))).booleanValue();
                                            }
                                        }
                                    }
                                }
                                long ezDzCv6 = Timeline_lEaEuxc.VqSO4Lt((EK2o2) mKA2OqNGg.HyZdy.ETXmI).ezDzCv6();
                                ArrayList arrayList = new ArrayList();
                                Object HFMOOd6dn9 = j0ipPBO.HFMOOd6dn(cSlMYE7u.wG8XtF);
                                if (HFMOOd6dn9 == null) {
                                    HFMOOd6dn9 = null;
                                }
                                mVN6m5 mvn6m59 = (mVN6m5) HFMOOd6dn9;
                                Float Ads_f9 = (mvn6m59 == null || (dlg4i = (dLG4I) mvn6m59.whjgU) == null || !((Boolean) dlg4i.invoke(arrayList)).booleanValue()) ? null : (Float) arrayList.get(0);
                                Object HFMOOd6dn10 = j0ipPBO.HFMOOd6dn(cSlMYE7u.ul9uLJUM);
                                if (HFMOOd6dn10 == null) {
                                    HFMOOd6dn10 = null;
                                }
                                mVN6m5 mvn6m510 = (mVN6m5) HFMOOd6dn10;
                                if (mvn6m510 != null) {
                                    EevsR eevsR = mvn6m510.whjgU;
                                    Object HFMOOd6dn11 = j0ipPBO.HFMOOd6dn(bY4lO.rGxYDgGQl);
                                    if (HFMOOd6dn11 == null) {
                                        HFMOOd6dn11 = null;
                                    }
                                    io5tuv io5tuvVar = (io5tuv) HFMOOd6dn11;
                                    if (io5tuvVar == null || !z10) {
                                        f3 = Ads_f9;
                                        Ads_z = z11;
                                    } else {
                                        if (Ads_f9 != null) {
                                            intBitsToFloat = Ads_f9.floatValue();
                                            f3 = Ads_f9;
                                            Ads_z = z11;
                                        } else {
                                            f3 = Ads_f9;
                                            Ads_z = z11;
                                            intBitsToFloat = Float.intBitsToFloat((int) (ezDzCv6 >> 32));
                                        }
                                        if (z6 || z5) {
                                            intBitsToFloat = -intBitsToFloat;
                                        }
                                        if (mKA2OqNGg.lfEweIeJ == bf7hg && (z6 || z7)) {
                                            intBitsToFloat = -intBitsToFloat;
                                        }
                                        if (PoseTrack_iiBFhl6.rj2oTU(io5tuvVar, intBitsToFloat)) {
                                            y2rNGlqb y2rnglqb = cSlMYE7u.u7AVZt5;
                                            if (j0ipPBO.ezDzCv6(y2rnglqb) || j0ipPBO.ezDzCv6(cSlMYE7u.efpUr)) {
                                                if (intBitsToFloat > TimelineKeyframeEngine.ezDzCv6) {
                                                    Object HFMOOd6dn12 = j0ipPBO.HFMOOd6dn(cSlMYE7u.efpUr);
                                                    mvn6m52 = (mVN6m5) (HFMOOd6dn12 == null ? null : HFMOOd6dn12);
                                                } else {
                                                    Object HFMOOd6dn13 = j0ipPBO.HFMOOd6dn(y2rnglqb);
                                                    mvn6m52 = (mVN6m5) (HFMOOd6dn13 == null ? null : HFMOOd6dn13);
                                                }
                                                if (mvn6m52 != null && (oeH2scV0n6 = (OeH2scV0n) mvn6m52.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n6.f6rOkeW()).booleanValue();
                                                }
                                            } else {
                                                HZG6iE9 hZG6iE92 = (HZG6iE9) eevsR;
                                                if (hZG6iE92 != null) {
                                                    return ((Boolean) hZG6iE92.invoke(Float.valueOf(intBitsToFloat), valueOf)).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                    Object HFMOOd6dn14 = j0ipPBO.HFMOOd6dn(bY4lO.O6GpiiET);
                                    if (HFMOOd6dn14 == null) {
                                        HFMOOd6dn14 = null;
                                    }
                                    io5tuv io5tuvVar2 = (io5tuv) HFMOOd6dn14;
                                    if (io5tuvVar2 != null && Ads_z) {
                                        float floatValue5 = f3 != null ? f3.floatValue() : Float.intBitsToFloat((int) (4294967295L & ezDzCv6));
                                        if (z8 || z5) {
                                            floatValue5 = -floatValue5;
                                        }
                                        if (PoseTrack_iiBFhl6.rj2oTU(io5tuvVar2, floatValue5)) {
                                            y2rNGlqb y2rnglqb2 = cSlMYE7u.kYyJL6z;
                                            if (j0ipPBO.ezDzCv6(y2rnglqb2) || j0ipPBO.ezDzCv6(cSlMYE7u.nccOKIk2y)) {
                                                if (floatValue5 > TimelineKeyframeEngine.ezDzCv6) {
                                                    Object HFMOOd6dn15 = j0ipPBO.HFMOOd6dn(cSlMYE7u.nccOKIk2y);
                                                    mvn6m5 = (mVN6m5) (HFMOOd6dn15 == null ? null : HFMOOd6dn15);
                                                } else {
                                                    Object HFMOOd6dn16 = j0ipPBO.HFMOOd6dn(y2rnglqb2);
                                                    mvn6m5 = (mVN6m5) (HFMOOd6dn16 == null ? null : HFMOOd6dn16);
                                                }
                                                if (mvn6m5 != null && (oeH2scV0n5 = (OeH2scV0n) mvn6m5.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n5.f6rOkeW()).booleanValue();
                                                }
                                            } else {
                                                HZG6iE9 hZG6iE93 = (HZG6iE9) eevsR;
                                                if (hZG6iE93 != null) {
                                                    return ((Boolean) hZG6iE93.invoke(valueOf, Float.valueOf(floatValue5))).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 32768:
                                Object HFMOOd6dn17 = j0ipPBO.HFMOOd6dn(cSlMYE7u.qLct9R1Ik);
                                mVN6m5 mvn6m511 = (mVN6m5) (HFMOOd6dn17 == null ? null : HFMOOd6dn17);
                                if (mvn6m511 != null && (oeH2scV0n7 = (OeH2scV0n) mvn6m511.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n7.f6rOkeW()).booleanValue();
                                }
                                break;
                            case Parser.ARGC_LIMIT /* 65536 */:
                                Object HFMOOd6dn18 = j0ipPBO.HFMOOd6dn(cSlMYE7u.VqSO4Lt);
                                mVN6m5 mvn6m512 = (mVN6m5) (HFMOOd6dn18 == null ? null : HFMOOd6dn18);
                                if (mvn6m512 != null && (oeH2scV0n8 = (OeH2scV0n) mvn6m512.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n8.f6rOkeW()).booleanValue();
                                }
                                break;
                            case 262144:
                                Object HFMOOd6dn19 = j0ipPBO.HFMOOd6dn(cSlMYE7u.rj2oTU);
                                mVN6m5 mvn6m513 = (mVN6m5) (HFMOOd6dn19 == null ? null : HFMOOd6dn19);
                                if (mvn6m513 != null && (oeH2scV0n9 = (OeH2scV0n) mvn6m513.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n9.f6rOkeW()).booleanValue();
                                }
                                break;
                            case 524288:
                                Object HFMOOd6dn20 = j0ipPBO.HFMOOd6dn(cSlMYE7u.rGxYDgGQl);
                                mVN6m5 mvn6m514 = (mVN6m5) (HFMOOd6dn20 == null ? null : HFMOOd6dn20);
                                if (mvn6m514 != null && (oeH2scV0n10 = (OeH2scV0n) mvn6m514.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n10.f6rOkeW()).booleanValue();
                                }
                                break;
                            case 1048576:
                                Object HFMOOd6dn21 = j0ipPBO.HFMOOd6dn(cSlMYE7u.O6GpiiET);
                                mVN6m5 mvn6m515 = (mVN6m5) (HFMOOd6dn21 == null ? null : HFMOOd6dn21);
                                if (mvn6m515 != null && (oeH2scV0n11 = (OeH2scV0n) mvn6m515.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n11.f6rOkeW()).booleanValue();
                                }
                                break;
                            case 2097152:
                                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                Object HFMOOd6dn22 = j0ipPBO.HFMOOd6dn(cSlMYE7u.AAWjF6fH);
                                mVN6m5 mvn6m516 = (mVN6m5) (HFMOOd6dn22 == null ? null : HFMOOd6dn22);
                                if (mvn6m516 != null && (dlg4i2 = (dLG4I) mvn6m516.whjgU) != null) {
                                    if (string == null) {
                                        string = "";
                                    }
                                    return ((Boolean) dlg4i2.invoke(new Zmx3Uz2p(string))).booleanValue();
                                }
                                break;
                            case R.id.accessibilityActionShowOnScreen:
                                fREUByvd ETXmI2 = freubyvd.ETXmI();
                                if (ETXmI2 != null) {
                                    Object HFMOOd6dn23 = ETXmI2.ul9uLJUM.ADIKda.HFMOOd6dn(cSlMYE7u.ul9uLJUM);
                                    if (HFMOOd6dn23 == null) {
                                        HFMOOd6dn23 = null;
                                    }
                                    mvn6m53 = (mVN6m5) HFMOOd6dn23;
                                    while (ETXmI2 != null && mvn6m53 == null) {
                                        ETXmI2 = ETXmI2.ETXmI();
                                        if (ETXmI2 != null) {
                                            Object HFMOOd6dn24 = ETXmI2.ul9uLJUM.ADIKda.HFMOOd6dn(cSlMYE7u.ul9uLJUM);
                                            if (HFMOOd6dn24 == null) {
                                                HFMOOd6dn24 = null;
                                            }
                                            mvn6m53 = (mVN6m5) HFMOOd6dn24;
                                        }
                                    }
                                    if (ETXmI2 == null) {
                                        G47j96X HFMOOd6dn25 = freubyvd.HFMOOd6dn();
                                        return x1yof7a.requestRectangleOnScreen(new Rect((int) Math.floor(HFMOOd6dn25.f6rOkeW), (int) Math.floor(HFMOOd6dn25.whjgU), ModelVideoImportPipeline.JYycKj((float) Math.ceil(HFMOOd6dn25.ezDzCv6)), ModelVideoImportPipeline.JYycKj((float) Math.ceil(HFMOOd6dn25.ul9uLJUM))));
                                    }
                                    J0ipPBO j0ipPBO2 = ETXmI2.ul9uLJUM.ADIKda;
                                    MKA2OqNGg mKA2OqNGg2 = ETXmI2.ezDzCv6;
                                    G47j96X VqSO4Lt = Timeline_lEaEuxc.VqSO4Lt((EK2o2) mKA2OqNGg2.HyZdy.ETXmI);
                                    HCC68jVF lfEweIeJ = ((EK2o2) mKA2OqNGg2.HyZdy.ETXmI).lfEweIeJ();
                                    G47j96X ADIKda = VqSO4Lt.ADIKda(lfEweIeJ != null ? ((S5IhT) lfEweIeJ).w1oFEcp8(0L) : 0L);
                                    S5IhT ul9uLJUM = freubyvd.ul9uLJUM();
                                    if (ul9uLJUM != null) {
                                        if (!ul9uLJUM.VlVBNV4cW().v1apS) {
                                            ul9uLJUM = null;
                                        }
                                        if (ul9uLJUM != null) {
                                            j = ul9uLJUM.w1oFEcp8(0L);
                                            S5IhT ul9uLJUM2 = freubyvd.ul9uLJUM();
                                            G47j96X ezDzCv62 = PoseTrack_RG1xsfDXV.ezDzCv6(j, EffectDef_VVuLd.w1oFEcp8(ul9uLJUM2 != null ? ul9uLJUM2.QVd7WzeM : 0L));
                                            HFMOOd6dn = j0ipPBO2.HFMOOd6dn(bY4lO.rGxYDgGQl);
                                            if (HFMOOd6dn == null) {
                                                HFMOOd6dn = null;
                                            }
                                            Object HFMOOd6dn26 = j0ipPBO2.HFMOOd6dn(bY4lO.O6GpiiET);
                                            f4 = ezDzCv62.f6rOkeW - ADIKda.f6rOkeW;
                                            f5 = ezDzCv62.ezDzCv6 - ADIKda.ezDzCv6;
                                            if (Math.signum(f4) == Math.signum(f5)) {
                                                f4 = 0.0f;
                                            } else if (Math.abs(f4) >= Math.abs(f5)) {
                                                f4 = f5;
                                            }
                                            if (mKA2OqNGg.lfEweIeJ == bf7hg) {
                                                f4 = -f4;
                                            }
                                            float f10 = ezDzCv62.whjgU - ADIKda.whjgU;
                                            float f11 = ezDzCv62.ul9uLJUM - ADIKda.ul9uLJUM;
                                            float f12 = Math.signum(f10) != Math.signum(f11) ? Math.abs(f10) < Math.abs(f11) ? f10 : f11 : 0.0f;
                                            if (mvn6m53 == null && (hZG6iE9 = (HZG6iE9) mvn6m53.whjgU) != null && ((Boolean) hZG6iE9.invoke(Float.valueOf(f4), Float.valueOf(f12))).booleanValue()) {
                                                return true;
                                            }
                                        }
                                    }
                                    j = 0;
                                    S5IhT ul9uLJUM22 = freubyvd.ul9uLJUM();
                                    G47j96X ezDzCv622 = PoseTrack_RG1xsfDXV.ezDzCv6(j, EffectDef_VVuLd.w1oFEcp8(ul9uLJUM22 != null ? ul9uLJUM22.QVd7WzeM : 0L));
                                    HFMOOd6dn = j0ipPBO2.HFMOOd6dn(bY4lO.rGxYDgGQl);
                                    if (HFMOOd6dn == null) {
                                    }
                                    Object HFMOOd6dn262 = j0ipPBO2.HFMOOd6dn(bY4lO.O6GpiiET);
                                    f4 = ezDzCv622.f6rOkeW - ADIKda.f6rOkeW;
                                    f5 = ezDzCv622.ezDzCv6 - ADIKda.ezDzCv6;
                                    if (Math.signum(f4) == Math.signum(f5)) {
                                    }
                                    if (mKA2OqNGg.lfEweIeJ == bf7hg) {
                                    }
                                    float f102 = ezDzCv622.whjgU - ADIKda.whjgU;
                                    float f112 = ezDzCv622.ul9uLJUM - ADIKda.ul9uLJUM;
                                    if (Math.signum(f102) != Math.signum(f112)) {
                                    }
                                    if (mvn6m53 == null) {
                                    }
                                }
                                mvn6m53 = null;
                                break;
                            case R.id.accessibilityActionSetProgress:
                                if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                    Object HFMOOd6dn27 = j0ipPBO.HFMOOd6dn(cSlMYE7u.pCMOplmOO);
                                    mVN6m5 mvn6m517 = (mVN6m5) (HFMOOd6dn27 == null ? null : HFMOOd6dn27);
                                    if (mvn6m517 != null && (dlg4i3 = (dLG4I) mvn6m517.whjgU) != null) {
                                        return ((Boolean) dlg4i3.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                    }
                                }
                                break;
                            case R.id.accessibilityActionImeEnter:
                                Object HFMOOd6dn28 = j0ipPBO.HFMOOd6dn(cSlMYE7u.wZgCypW);
                                mVN6m5 mvn6m518 = (mVN6m5) (HFMOOd6dn28 == null ? null : HFMOOd6dn28);
                                if (mvn6m518 != null && (oeH2scV0n12 = (OeH2scV0n) mvn6m518.whjgU) != null) {
                                    return ((Boolean) oeH2scV0n12.f6rOkeW()).booleanValue();
                                }
                                break;
                            default:
                                switch (i2) {
                                    case R.id.accessibilityActionScrollUp:
                                    case R.id.accessibilityActionScrollLeft:
                                    case R.id.accessibilityActionScrollDown:
                                    case R.id.accessibilityActionScrollRight:
                                        break;
                                    default:
                                        switch (i2) {
                                            case R.id.accessibilityActionPageUp:
                                                Object HFMOOd6dn29 = j0ipPBO.HFMOOd6dn(cSlMYE7u.kYyJL6z);
                                                mVN6m5 mvn6m519 = (mVN6m5) (HFMOOd6dn29 == null ? null : HFMOOd6dn29);
                                                if (mvn6m519 != null && (oeH2scV0n13 = (OeH2scV0n) mvn6m519.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n13.f6rOkeW()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageDown:
                                                Object HFMOOd6dn30 = j0ipPBO.HFMOOd6dn(cSlMYE7u.nccOKIk2y);
                                                mVN6m5 mvn6m520 = (mVN6m5) (HFMOOd6dn30 == null ? null : HFMOOd6dn30);
                                                if (mvn6m520 != null && (oeH2scV0n14 = (OeH2scV0n) mvn6m520.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n14.f6rOkeW()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageLeft:
                                                Object HFMOOd6dn31 = j0ipPBO.HFMOOd6dn(cSlMYE7u.u7AVZt5);
                                                mVN6m5 mvn6m521 = (mVN6m5) (HFMOOd6dn31 == null ? null : HFMOOd6dn31);
                                                if (mvn6m521 != null && (oeH2scV0n15 = (OeH2scV0n) mvn6m521.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n15.f6rOkeW()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageRight:
                                                Object HFMOOd6dn32 = j0ipPBO.HFMOOd6dn(cSlMYE7u.efpUr);
                                                mVN6m5 mvn6m522 = (mVN6m5) (HFMOOd6dn32 == null ? null : HFMOOd6dn32);
                                                if (mvn6m522 != null && (oeH2scV0n16 = (OeH2scV0n) mvn6m522.whjgU) != null) {
                                                    return ((Boolean) oeH2scV0n16.f6rOkeW()).booleanValue();
                                                }
                                                break;
                                            default:
                                                LfxaUQo lfxaUQo = (LfxaUQo) iibfhl6.O6GpiiET.whjgU(i);
                                                if (lfxaUQo != null && ((CharSequence) lfxaUQo.whjgU(i2)) != null) {
                                                    Object HFMOOd6dn33 = j0ipPBO.HFMOOd6dn(cSlMYE7u.LjzdkTaiR);
                                                    List list = (List) (HFMOOd6dn33 == null ? null : HFMOOd6dn33);
                                                    if (list != null && list.size() > 0) {
                                                        list.get(0).getClass();
                                                        Analytics_hLre3N.K9OlLG();
                                                        return false;
                                                    }
                                                }
                                                break;
                                        }
                                }
                        }
                    } else {
                        Object HFMOOd6dn34 = j0ipPBO.HFMOOd6dn(bY4lO.QVd7WzeM);
                        if (HFMOOd6dn34 == null) {
                            HFMOOd6dn34 = null;
                        }
                        if (EffectDef_kpF3wsvz.efpUr(HFMOOd6dn34, bool)) {
                            ((PoseTrack_tDRM0D) x1yof7a.getFocusOwner()).ezDzCv6(8, false, true);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.GLRender_qv0
    public final void ul9uLJUM(int i, IpEYJvcJe ipEYJvcJe, String str, Bundle bundle) {
        this.yzolvGg.l844Z(i, ipEYJvcJe, str, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:404:0x0822, code lost:
    
        if (UI_r6 == false) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012f, code lost:
    
        if (defpackage.fREUByvd.AAWjF6fH(4, UI_r6).isEmpty() != false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0ca3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0806 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0a1f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0aa4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0b10  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0b1f  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0c45  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0c80  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0c9c  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x05e6  */
    /* JADX WARN: Type inference failed for: r2v30, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.util.ArrayList] */
    @Override // defpackage.GLRender_qv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IpEYJvcJe yzolvGg(int i) {
        AccessibilityManager accessibilityManager;
        LfxaUQo lfxaUQo;
        PoseTrack_iiBFhl6 iibfhl6;
        Graphics_x1Yof7A x1yof7a;
        aWTqYk awtqyk;
        ve0l8Zy8R ve0l8zy8r;
        fREUByvd freubyvd;
        MKA2OqNGg mKA2OqNGg;
        J0ipPBO j0ipPBO;
        AccessibilityNodeInfo accessibilityNodeInfo;
        IpEYJvcJe ipEYJvcJe;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int i2;
        IpEYJvcJe ipEYJvcJe2;
        int i3;
        Object HFMOOd6dn;
        PoseTrack_iiBFhl6 iibfhl62;
        boolean Ads_z;
        Object HFMOOd6dn2;
        IjUyN5NUo ijUyN5NUo;
        Object HFMOOd6dn3;
        mVN6m5 mvn6m5;
        Object HFMOOd6dn4;
        mVN6m5 mvn6m52;
        Object HFMOOd6dn5;
        mVN6m5 mvn6m53;
        String K9OlLG;
        ArrayList arrayList;
        CharSequence l844Z;
        wmLvcBAm wmlvcbam;
        Object HFMOOd6dn6;
        io5tuv io5tuvVar;
        io5tuv io5tuvVar2;
        int i4;
        int ul9uLJUM;
        Bundle bundle;
        Graphics_x1Yof7A x1yof7a2;
        int ul9uLJUM2;
        String str;
        PoseTrack_NaYVBm qLct9R1Ik;
        Object HFMOOd6dn7;
        Object HFMOOd6dn8;
        MKA2OqNGg mKA2OqNGg2;
        mVN6m5 mvn6m54;
        Object HFMOOd6dn9;
        List list;
        MKA2OqNGg O6GpiiET;
        boolean z2;
        boolean z3;
        ArrayList arrayList2;
        int i5;
        boolean Ads_z4;
        fREUByvd freubyvd2;
        int i6;
        IpEYJvcJe ipEYJvcJe3;
        jS1gP9Y HFMOOd6dn10;
        PoseTrack_iiBFhl6 iibfhl63 = this.yzolvGg;
        AccessibilityManager accessibilityManager2 = iibfhl63.HFMOOd6dn;
        Graphics_x1Yof7A x1yof7a3 = iibfhl63.ul9uLJUM;
        JduPnt viewTreeOwners = x1yof7a3.getViewTreeOwners();
        if (((viewTreeOwners == null || (HFMOOd6dn10 = viewTreeOwners.f6rOkeW.HFMOOd6dn()) == null) ? null : HFMOOd6dn10.ul9uLJUM) == mKzeS6D9.ADIKda) {
            if (!accessibilityManager2.isEnabled()) {
                ipEYJvcJe3 = new IpEYJvcJe(AccessibilityNodeInfo.obtain());
                iibfhl62 = iibfhl63;
                ipEYJvcJe2 = ipEYJvcJe3;
                i3 = i;
                if (iibfhl62.qLct9R1Ik) {
                    if (i3 == iibfhl62.LyrUgTu) {
                        iibfhl62.K9OlLG = ipEYJvcJe2;
                    }
                    if (i3 == iibfhl62.wZgCypW) {
                        iibfhl62.VqSO4Lt = ipEYJvcJe2;
                    }
                }
                return ipEYJvcJe2;
            }
            ipEYJvcJe3 = null;
            iibfhl62 = iibfhl63;
            ipEYJvcJe2 = ipEYJvcJe3;
            i3 = i;
            if (iibfhl62.qLct9R1Ik) {
            }
            return ipEYJvcJe2;
        }
        AygWxDl aygWxDl = (AygWxDl) iibfhl63.wZgCypW().whjgU(i);
        if (aygWxDl == null) {
            if (!accessibilityManager2.isEnabled()) {
                ipEYJvcJe3 = new IpEYJvcJe(AccessibilityNodeInfo.obtain());
                iibfhl62 = iibfhl63;
                ipEYJvcJe2 = ipEYJvcJe3;
                i3 = i;
                if (iibfhl62.qLct9R1Ik) {
                }
                return ipEYJvcJe2;
            }
            ipEYJvcJe3 = null;
            iibfhl62 = iibfhl63;
            ipEYJvcJe2 = ipEYJvcJe3;
            i3 = i;
            if (iibfhl62.qLct9R1Ik) {
            }
            return ipEYJvcJe2;
        }
        fREUByvd freubyvd3 = aygWxDl.f6rOkeW;
        ve0l8Zy8R QVd7WzeM = freubyvd3.QVd7WzeM();
        MKA2OqNGg mKA2OqNGg3 = freubyvd3.ezDzCv6;
        Object HFMOOd6dn11 = QVd7WzeM.ADIKda.HFMOOd6dn(bY4lO.LyrUgTu);
        if (HFMOOd6dn11 == null) {
            HFMOOd6dn11 = null;
        }
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(HFMOOd6dn11, Boolean.TRUE);
        if (efpUr) {
            if (!(Build.VERSION.SDK_INT >= 34 ? J2RMQf.pCMOplmOO(accessibilityManager2) : true)) {
                iibfhl62 = iibfhl63;
                i3 = i;
                ipEYJvcJe2 = null;
                if (iibfhl62.qLct9R1Ik) {
                }
                return ipEYJvcJe2;
            }
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        IpEYJvcJe ipEYJvcJe4 = new IpEYJvcJe(obtain);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            J2RMQf.AAWjF6fH(obtain, efpUr);
        } else {
            ipEYJvcJe4.UgSSdblux(64, efpUr);
        }
        if (i == -1) {
            Object parentForAccessibility = x1yof7a3.getParentForAccessibility();
            View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
            ipEYJvcJe4.whjgU = -1;
            obtain.setParent(view);
        } else {
            fREUByvd ETXmI = freubyvd3.ETXmI();
            Integer valueOf = ETXmI != null ? Integer.valueOf(ETXmI.HFMOOd6dn) : null;
            if (valueOf == null) {
                C7CkTP.ezDzCv6("semanticsNode " + i + " has null parent");
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
            }
            int intValue = valueOf.intValue();
            if (intValue == x1yof7a3.getSemanticsOwner().f6rOkeW().HFMOOd6dn) {
                intValue = -1;
            }
            ipEYJvcJe4.whjgU = intValue;
            obtain.setParent(x1yof7a3, intValue);
        }
        ipEYJvcJe4.ezDzCv6 = i;
        obtain.setSource(x1yof7a3, i);
        obtain.setBoundsInScreen(iibfhl63.UgSSdblux(aygWxDl));
        aWTqYk awtqyk2 = iibfhl63.HyZdy;
        LfxaUQo lfxaUQo2 = iibfhl63.v1apS;
        Resources resources = x1yof7a3.getContext().getResources();
        ipEYJvcJe4.HFMOOd6dn("android.view.View");
        ve0l8Zy8R ve0l8zy8r2 = freubyvd3.ul9uLJUM;
        J0ipPBO j0ipPBO2 = ve0l8zy8r2.ADIKda;
        if (j0ipPBO2.ezDzCv6(bY4lO.JDp16)) {
            ipEYJvcJe4.HFMOOd6dn("android.widget.EditText");
        }
        if (j0ipPBO2.ezDzCv6(bY4lO.efpUr)) {
            ipEYJvcJe4.HFMOOd6dn("android.widget.TextView");
        }
        Object HFMOOd6dn12 = j0ipPBO2.HFMOOd6dn(bY4lO.kYyJL6z);
        if (HFMOOd6dn12 == null) {
            HFMOOd6dn12 = null;
        }
        wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn12;
        if (wiscaxpx != null) {
            int Ads_i8 = wiscaxpx.f6rOkeW;
            accessibilityManager = accessibilityManager2;
            if (freubyvd3.l844Z) {
                i6 = 4;
                lfxaUQo = lfxaUQo2;
            } else {
                i6 = 4;
                lfxaUQo = lfxaUQo2;
            }
            if (Ads_i8 == i6) {
                obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(com.eureka.keytools.R.string.tab));
            } else if (Ads_i8 == 2) {
                obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(com.eureka.keytools.R.string.switch_role));
            } else {
                String u7AVZt5 = PoseTrack_WFQv2VwP.u7AVZt5(Ads_i8);
                if (Ads_i8 != 5 || freubyvd3.LyrUgTu() || ve0l8zy8r2.QVd7WzeM) {
                    ipEYJvcJe4.HFMOOd6dn(u7AVZt5);
                }
            }
        } else {
            accessibilityManager = accessibilityManager2;
            lfxaUQo = lfxaUQo2;
        }
        obtain.setPackageName(x1yof7a3.getContext().getPackageName());
        obtain.setImportantForAccessibility(AudioDecodeAAC_Merged.rDKpR1(freubyvd3));
        boolean pCMOplmOO = i7 >= 34 ? J2RMQf.pCMOplmOO(accessibilityManager) : true;
        List AAWjF6fH = fREUByvd.AAWjF6fH(4, freubyvd3);
        int size = AAWjF6fH.size();
        boolean z5 = pCMOplmOO;
        int UI_i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            int i11 = size;
            fREUByvd freubyvd4 = (fREUByvd) AAWjF6fH.get(i10);
            List list2 = AAWjF6fH;
            Jl9j4PdX wZgCypW = iibfhl63.wZgCypW();
            int i12 = i10;
            int i13 = freubyvd4.HFMOOd6dn;
            if (wZgCypW.f6rOkeW(i13)) {
                PoseTrack_NaYVBm naYVBm = x1yof7a3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(freubyvd4.ezDzCv6);
                if (i13 != -1) {
                    if (naYVBm != null) {
                        obtain.addChild(naYVBm);
                    } else {
                        AygWxDl aygWxDl2 = (AygWxDl) iibfhl63.wZgCypW().whjgU(i13);
                        if (aygWxDl2 == null || (freubyvd2 = aygWxDl2.f6rOkeW) == null) {
                            Ads_z4 = false;
                        } else {
                            Object HFMOOd6dn13 = freubyvd2.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.LyrUgTu);
                            if (HFMOOd6dn13 == null) {
                                HFMOOd6dn13 = null;
                            }
                            Ads_z4 = EffectDef_kpF3wsvz.efpUr(HFMOOd6dn13, Boolean.TRUE);
                        }
                        if (z5 || !Ads_z4) {
                            obtain.addChild(x1yof7a3, i13);
                        }
                    }
                    awtqyk2.UgSSdblux(i13, UI_i9);
                    UI_i9++;
                }
            }
            i10 = i12 + 1;
            AAWjF6fH = list2;
            size = i11;
        }
        int i14 = iibfhl63.LyrUgTu;
        AccessibilityNodeInfo accessibilityNodeInfo4 = ipEYJvcJe4.f6rOkeW;
        if (i == i14) {
            accessibilityNodeInfo4.setAccessibilityFocused(true);
            ipEYJvcJe4.f6rOkeW(wbWUz3ro.l844Z);
        } else {
            accessibilityNodeInfo4.setAccessibilityFocused(false);
            ipEYJvcJe4.f6rOkeW(wbWUz3ro.ul9uLJUM);
        }
        Zmx3Uz2p wG8XtF = EffectDef_VVuLd.wG8XtF(freubyvd3);
        if (wG8XtF != null) {
            x1yof7a3.getFontFamilyResolver();
            RIs4oPKOG density = x1yof7a3.getDensity();
            UI_un0 un0Var = iibfhl63.Nz1TwXGk;
            x1yof7a = x1yof7a3;
            String str2 = wG8XtF.AAWjF6fH;
            mKA2OqNGg = mKA2OqNGg3;
            List list3 = wG8XtF.ADIKda;
            SpannableString spannableString2 = new SpannableString(str2);
            ArrayList arrayList3 = wG8XtF.QVd7WzeM;
            iibfhl6 = iibfhl63;
            if (arrayList3 != null) {
                int size2 = arrayList3.size();
                awtqyk = awtqyk2;
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = size2;
                    EMVySC3 eMVySC3 = (EMVySC3) arrayList3.get(i15);
                    ArrayList arrayList4 = arrayList3;
                    lgwbZ1J lgwbz1j = (lgwbZ1J) eMVySC3.f6rOkeW;
                    int i17 = i15;
                    int i18 = eMVySC3.whjgU;
                    int i19 = eMVySC3.ezDzCv6;
                    ve0l8Zy8R ve0l8zy8r3 = ve0l8zy8r2;
                    fREUByvd freubyvd5 = freubyvd3;
                    long f6rOkeW = lgwbz1j.f6rOkeW.f6rOkeW();
                    AccessibilityNodeInfo accessibilityNodeInfo5 = obtain;
                    IpEYJvcJe ipEYJvcJe5 = ipEYJvcJe4;
                    long j = lgwbz1j.whjgU;
                    ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                    guTeYB guteyb = lgwbz1j.ul9uLJUM;
                    ecOudK ecoudk = lgwbz1j.AAWjF6fH;
                    A92Mc a92Mc = lgwbz1j.QVd7WzeM;
                    AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo4;
                    J0ipPBO j0ipPBO3 = j0ipPBO2;
                    long j2 = lgwbz1j.ETXmI;
                    YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
                    IqrNW8 iqrNW8 = lgwbz1j.f6rOkeW;
                    Zmx3Uz2p zmx3Uz2p = wG8XtF;
                    PoseTrack_WFQv2VwP.rj2oTU(spannableString2, (FLGa5.ul9uLJUM(f6rOkeW, iqrNW8.f6rOkeW()) ? iqrNW8 : f6rOkeW != 16 ? new R0B3ChR4(f6rOkeW) : pqoaRkngP.f6rOkeW).f6rOkeW(), i18, i19);
                    SpannableString spannableString3 = spannableString2;
                    PoseTrack_WFQv2VwP.rGxYDgGQl(spannableString3, j, density, i18, i19);
                    if (zSYDwg6 == null && guteyb == null) {
                        i5 = 33;
                    } else {
                        StyleSpan styleSpan = new StyleSpan(EffectDef_q6Jrxn.rj2oTU(zSYDwg6 == null ? ZSYDwg6.yzolvGg : zSYDwg6, guteyb != null ? guteyb.f6rOkeW : 0));
                        i5 = 33;
                        spannableString3.setSpan(styleSpan, i18, i19, 33);
                    }
                    if (yTBtfvRE4 != null) {
                        int i20 = yTBtfvRE4.f6rOkeW;
                        if ((i20 | 1) == i20) {
                            spannableString3.setSpan(new UnderlineSpan(), i18, i19, i5);
                        }
                        if ((i20 | 2) == i20) {
                            spannableString3.setSpan(new StrikethroughSpan(), i18, i19, i5);
                        }
                    }
                    if (ecoudk != null) {
                        spannableString3.setSpan(new ScaleXSpan(ecoudk.f6rOkeW), i18, i19, i5);
                    }
                    PoseTrack_WFQv2VwP.O6GpiiET(spannableString3, a92Mc, i18, i19);
                    if (j2 != 16) {
                        spannableString3.setSpan(new BackgroundColorSpan(Timeline_an1.nRQYckxJL(j2)), i18, i19, i5);
                    }
                    i15 = i17 + 1;
                    spannableString2 = spannableString3;
                    wG8XtF = zmx3Uz2p;
                    size2 = i16;
                    arrayList3 = arrayList4;
                    freubyvd3 = freubyvd5;
                    ve0l8zy8r2 = ve0l8zy8r3;
                    ipEYJvcJe4 = ipEYJvcJe5;
                    obtain = accessibilityNodeInfo5;
                    j0ipPBO2 = j0ipPBO3;
                    accessibilityNodeInfo4 = accessibilityNodeInfo6;
                }
            } else {
                awtqyk = awtqyk2;
            }
            ve0l8zy8r = ve0l8zy8r2;
            freubyvd = freubyvd3;
            AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo4;
            j0ipPBO = j0ipPBO2;
            accessibilityNodeInfo = obtain;
            ipEYJvcJe = ipEYJvcJe4;
            SpannableString spannableString4 = spannableString2;
            Zmx3Uz2p zmx3Uz2p2 = wG8XtF;
            int length = str2.length();
            ?? r2 = iSrlW8ZYG.ADIKda;
            if (list3 != null) {
                arrayList2 = new ArrayList(list3.size());
                int size3 = list3.size();
                for (int DataModel_i21 = 0; DataModel_i21 < size3; DataModel_i21++) {
                    Object obj = list3.get(DataModel_i21);
                    EMVySC3 eMVySC32 = (EMVySC3) obj;
                    if ((eMVySC32.f6rOkeW instanceof NalRU9SBo) && xzP9E.whjgU(0, length, eMVySC32.whjgU, eMVySC32.ezDzCv6)) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = r2;
            }
            int size4 = arrayList2.size();
            for (int i22 = 0; i22 < size4; i22++) {
                EMVySC3 eMVySC33 = (EMVySC3) arrayList2.get(i22);
                NalRU9SBo nalRU9SBo = (NalRU9SBo) eMVySC33.f6rOkeW;
                int i23 = eMVySC33.whjgU;
                int i24 = eMVySC33.ezDzCv6;
                if (!(nalRU9SBo instanceof NalRU9SBo)) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                spannableString4.setSpan(new TtsSpan.VerbatimBuilder(nalRU9SBo.f6rOkeW).build(), i23, i24, 33);
            }
            int length2 = str2.length();
            if (list3 != null) {
                r2 = new ArrayList(list3.size());
                int size5 = list3.size();
                for (int i25 = 0; i25 < size5; i25++) {
                    Object obj2 = list3.get(i25);
                    EMVySC3 eMVySC34 = (EMVySC3) obj2;
                    if ((eMVySC34.f6rOkeW instanceof jRjEp) && xzP9E.whjgU(0, length2, eMVySC34.whjgU, eMVySC34.ezDzCv6)) {
                        r2.add(obj2);
                    }
                }
            }
            int size6 = r2.size();
            for (int i26 = 0; i26 < size6; i26++) {
                EMVySC3 eMVySC35 = (EMVySC3) r2.get(i26);
                jRjEp jrjep = (jRjEp) eMVySC35.f6rOkeW;
                int i27 = eMVySC35.whjgU;
                int i28 = eMVySC35.ezDzCv6;
                WeakHashMap weakHashMap = (WeakHashMap) un0Var.AAWjF6fH;
                Object obj3 = weakHashMap.get(jrjep);
                if (obj3 == null) {
                    obj3 = new URLSpan(jrjep.f6rOkeW);
                    weakHashMap.put(jrjep, obj3);
                }
                spannableString4.setSpan((URLSpan) obj3, i27, i28, 33);
            }
            List f6rOkeW2 = zmx3Uz2p2.f6rOkeW(str2.length());
            int size7 = f6rOkeW2.size();
            for (int i29 = 0; i29 < size7; i29++) {
                EMVySC3 eMVySC36 = (EMVySC3) f6rOkeW2.get(i29);
                int i30 = eMVySC36.whjgU;
                Object obj4 = eMVySC36.f6rOkeW;
                int i31 = eMVySC36.ezDzCv6;
                if (i30 != i31) {
                    NQEN9 nqen9 = (NQEN9) obj4;
                    if (nqen9 instanceof DtLdCv) {
                        obj4.getClass();
                        DtLdCv dtLdCv = (DtLdCv) obj4;
                        EMVySC3 eMVySC37 = new EMVySC3(dtLdCv, i30, i31);
                        WeakHashMap weakHashMap2 = (WeakHashMap) un0Var.QVd7WzeM;
                        Object obj5 = weakHashMap2.get(eMVySC37);
                        if (obj5 == null) {
                            obj5 = new URLSpan(dtLdCv.f6rOkeW);
                            weakHashMap2.put(eMVySC37, obj5);
                        }
                        spannableString4.setSpan((URLSpan) obj5, i30, i31, 33);
                    } else {
                        WeakHashMap weakHashMap3 = (WeakHashMap) un0Var.ETXmI;
                        Object obj6 = weakHashMap3.get(eMVySC36);
                        if (obj6 == null) {
                            obj6 = new UI_BHUVi9Ep(nqen9);
                            weakHashMap3.put(eMVySC36, obj6);
                        }
                        spannableString4.setSpan((ClickableSpan) obj6, i30, i31, 33);
                    }
                }
            }
            spannableString = (SpannableString) PoseTrack_iiBFhl6.IexGxNR(spannableString4);
            accessibilityNodeInfo2 = accessibilityNodeInfo7;
        } else {
            iibfhl6 = iibfhl63;
            x1yof7a = x1yof7a3;
            awtqyk = awtqyk2;
            ve0l8zy8r = ve0l8zy8r2;
            freubyvd = freubyvd3;
            mKA2OqNGg = mKA2OqNGg3;
            j0ipPBO = j0ipPBO2;
            accessibilityNodeInfo = obtain;
            ipEYJvcJe = ipEYJvcJe4;
            spannableString = null;
            accessibilityNodeInfo2 = accessibilityNodeInfo4;
        }
        accessibilityNodeInfo2.setText(spannableString);
        y2rNGlqb y2rnglqb = bY4lO.BeCsUfuE;
        J0ipPBO j0ipPBO4 = j0ipPBO;
        if (j0ipPBO4.ezDzCv6(y2rnglqb)) {
            accessibilityNodeInfo3 = accessibilityNodeInfo;
            accessibilityNodeInfo3.setContentInvalid(true);
            Object HFMOOd6dn14 = j0ipPBO4.HFMOOd6dn(y2rnglqb);
            if (HFMOOd6dn14 == null) {
                HFMOOd6dn14 = null;
            }
            accessibilityNodeInfo3.setError((CharSequence) HFMOOd6dn14);
        } else {
            accessibilityNodeInfo3 = accessibilityNodeInfo;
        }
        fREUByvd freubyvd6 = freubyvd;
        String efpUr2 = EffectDef_VVuLd.efpUr(freubyvd6, resources);
        if (Build.VERSION.SDK_INT >= 30) {
            UI_uVWYXEyMv.ADIKda(accessibilityNodeInfo2, efpUr2);
        } else {
            accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", efpUr2);
        }
        accessibilityNodeInfo3.setCheckable(EffectDef_VVuLd.nccOKIk2y(freubyvd6));
        Object HFMOOd6dn15 = j0ipPBO4.HFMOOd6dn(bY4lO.Nz1TwXGk);
        if (HFMOOd6dn15 == null) {
            HFMOOd6dn15 = null;
        }
        nu3SKHOkG nu3skhokg = (nu3SKHOkG) HFMOOd6dn15;
        if (nu3skhokg != null) {
            if (nu3skhokg == nu3SKHOkG.ADIKda) {
                accessibilityNodeInfo2.setChecked(true);
            } else if (nu3skhokg == nu3SKHOkG.AAWjF6fH) {
                accessibilityNodeInfo2.setChecked(false);
            }
        }
        Object HFMOOd6dn16 = j0ipPBO4.HFMOOd6dn(bY4lO.j8bBm6Bc);
        if (HFMOOd6dn16 == null) {
            HFMOOd6dn16 = null;
        }
        Boolean bool = (Boolean) HFMOOd6dn16;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (wiscaxpx == null) {
                i2 = 4;
            } else {
                i2 = 4;
                if (wiscaxpx.f6rOkeW == 4) {
                    accessibilityNodeInfo3.setSelected(booleanValue);
                }
            }
            accessibilityNodeInfo2.setChecked(booleanValue);
        } else {
            i2 = 4;
        }
        ve0l8Zy8R ve0l8zy8r4 = ve0l8zy8r;
        if (!ve0l8zy8r4.QVd7WzeM || fREUByvd.AAWjF6fH(i2, freubyvd6).isEmpty()) {
            Object HFMOOd6dn17 = j0ipPBO4.HFMOOd6dn(bY4lO.f6rOkeW);
            if (HFMOOd6dn17 == null) {
                HFMOOd6dn17 = null;
            }
            List list4 = (List) HFMOOd6dn17;
            accessibilityNodeInfo3.setContentDescription(list4 != null ? (String) BVWVeKmIb.Jtx7w0m(list4) : null);
        }
        Object HFMOOd6dn18 = j0ipPBO4.HFMOOd6dn(bY4lO.u7AVZt5);
        if (HFMOOd6dn18 == null) {
            HFMOOd6dn18 = null;
        }
        String str3 = (String) HFMOOd6dn18;
        if (str3 != null) {
            fREUByvd freubyvd7 = freubyvd6;
            while (true) {
                if (freubyvd7 == null) {
                    z3 = false;
                    break;
                }
                ve0l8Zy8R ve0l8zy8r5 = freubyvd7.ul9uLJUM;
                y2rNGlqb y2rnglqb2 = jJLav5.f6rOkeW;
                if (ve0l8zy8r5.ADIKda.ezDzCv6(y2rnglqb2)) {
                    z3 = ((Boolean) ve0l8zy8r5.UgSSdblux(y2rnglqb2)).booleanValue();
                    break;
                }
                freubyvd7 = freubyvd7.ETXmI();
            }
            if (z3) {
                accessibilityNodeInfo3.setViewIdResourceName(str3);
            }
        }
        Object HFMOOd6dn19 = j0ipPBO4.HFMOOd6dn(bY4lO.pCMOplmOO);
        if (HFMOOd6dn19 == null) {
            HFMOOd6dn19 = null;
        }
        if (((RHta768t) HFMOOd6dn19) != null) {
            if (Build.VERSION.SDK_INT < 28) {
                ipEYJvcJe2 = ipEYJvcJe;
                ipEYJvcJe2.UgSSdblux(2, true);
                i3 = i;
                if (i3 != -1) {
                    int ul9uLJUM3 = awtqyk.ul9uLJUM(freubyvd6.HFMOOd6dn);
                    if (ul9uLJUM3 != -1) {
                        accessibilityNodeInfo3.setDrawingOrder(ul9uLJUM3);
                    }
                }
                accessibilityNodeInfo3.setPassword(j0ipPBO4.ezDzCv6(bY4lO.IexGxNR));
                accessibilityNodeInfo3.setEditable(j0ipPBO4.ezDzCv6(bY4lO.HyZdy));
                HFMOOd6dn = j0ipPBO4.HFMOOd6dn(bY4lO.DeqBrqJkz);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = null;
                }
                Integer num = (Integer) HFMOOd6dn;
                accessibilityNodeInfo3.setMaxTextLength(num == null ? num.intValue() : -1);
                accessibilityNodeInfo3.setEnabled(EffectDef_VVuLd.ezDzCv6(freubyvd6));
                y2rNGlqb y2rnglqb3 = bY4lO.QVd7WzeM;
                accessibilityNodeInfo3.setFocusable(j0ipPBO4.ezDzCv6(y2rnglqb3));
                if (accessibilityNodeInfo3.isFocusable()) {
                    iibfhl62 = iibfhl6;
                } else {
                    accessibilityNodeInfo3.setFocused(((Boolean) ve0l8zy8r4.UgSSdblux(y2rnglqb3)).booleanValue());
                    if (!accessibilityNodeInfo3.isFocused()) {
                        iibfhl62 = iibfhl6;
                        Ads_z = true;
                        accessibilityNodeInfo2.addAction(1);
                        accessibilityNodeInfo2.setVisibleToUser(AudioDecodeAAC_Merged.JDp16(freubyvd6) ^ Ads_z);
                        HFMOOd6dn2 = j0ipPBO4.HFMOOd6dn(bY4lO.AAWjF6fH);
                        if (HFMOOd6dn2 == null) {
                            HFMOOd6dn2 = null;
                        }
                        ijUyN5NUo = (IjUyN5NUo) HFMOOd6dn2;
                        if (ijUyN5NUo != null) {
                            int i32 = ijUyN5NUo.f6rOkeW;
                            accessibilityNodeInfo3.setLiveRegion((i32 != 0 && i32 == 1) ? 2 : 1);
                        }
                        accessibilityNodeInfo2.setClickable(false);
                        HFMOOd6dn3 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.whjgU);
                        if (HFMOOd6dn3 == null) {
                            HFMOOd6dn3 = null;
                        }
                        mvn6m5 = (mVN6m5) HFMOOd6dn3;
                        char c = 3;
                        if (mvn6m5 != null) {
                            Object HFMOOd6dn20 = j0ipPBO4.HFMOOd6dn(bY4lO.j8bBm6Bc);
                            if (HFMOOd6dn20 == null) {
                                HFMOOd6dn20 = null;
                            }
                            boolean efpUr3 = EffectDef_kpF3wsvz.efpUr(HFMOOd6dn20, Boolean.TRUE);
                            boolean z6 = (wiscaxpx != null && wiscaxpx.f6rOkeW == 4) || (wiscaxpx != null && wiscaxpx.f6rOkeW == 3);
                            accessibilityNodeInfo2.setClickable(!z6 || (z6 && !efpUr3));
                            if (EffectDef_VVuLd.ezDzCv6(freubyvd6) && accessibilityNodeInfo3.isClickable()) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(16, mvn6m5.f6rOkeW));
                            }
                        }
                        accessibilityNodeInfo2.setLongClickable(false);
                        HFMOOd6dn4 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.ezDzCv6);
                        if (HFMOOd6dn4 == null) {
                            HFMOOd6dn4 = null;
                        }
                        mvn6m52 = (mVN6m5) HFMOOd6dn4;
                        if (mvn6m52 != null) {
                            accessibilityNodeInfo2.setLongClickable(true);
                            if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(32, mvn6m52.f6rOkeW));
                            }
                        }
                        HFMOOd6dn5 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.K9OlLG);
                        if (HFMOOd6dn5 == null) {
                            HFMOOd6dn5 = null;
                        }
                        mvn6m53 = (mVN6m5) HFMOOd6dn5;
                        if (mvn6m53 != null) {
                            ipEYJvcJe2.f6rOkeW(new wbWUz3ro(16384, mvn6m53.f6rOkeW));
                        }
                        if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                            Object HFMOOd6dn21 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.AAWjF6fH);
                            if (HFMOOd6dn21 == null) {
                                HFMOOd6dn21 = null;
                            }
                            mVN6m5 mvn6m55 = (mVN6m5) HFMOOd6dn21;
                            if (mvn6m55 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(2097152, mvn6m55.f6rOkeW));
                            }
                            Object HFMOOd6dn22 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.wZgCypW);
                            if (HFMOOd6dn22 == null) {
                                HFMOOd6dn22 = null;
                            }
                            mVN6m5 mvn6m56 = (mVN6m5) HFMOOd6dn22;
                            if (mvn6m56 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionImeEnter, mvn6m56.f6rOkeW));
                            }
                            Object HFMOOd6dn23 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.VqSO4Lt);
                            if (HFMOOd6dn23 == null) {
                                HFMOOd6dn23 = null;
                            }
                            mVN6m5 mvn6m57 = (mVN6m5) HFMOOd6dn23;
                            if (mvn6m57 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(Parser.ARGC_LIMIT, mvn6m57.f6rOkeW));
                            }
                            Object HFMOOd6dn24 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.qLct9R1Ik);
                            if (HFMOOd6dn24 == null) {
                                HFMOOd6dn24 = null;
                            }
                            mVN6m5 mvn6m58 = (mVN6m5) HFMOOd6dn24;
                            if (mvn6m58 != null && accessibilityNodeInfo3.isFocused()) {
                                ClipDescription primaryClipDescription = x1yof7a.m314getClipboardManager().f6rOkeW.getPrimaryClipDescription();
                                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                    ipEYJvcJe2.f6rOkeW(new wbWUz3ro(32768, mvn6m58.f6rOkeW));
                                }
                            }
                        }
                        K9OlLG = PoseTrack_iiBFhl6.K9OlLG(freubyvd6);
                        if (K9OlLG != null && K9OlLG.length() != 0) {
                            accessibilityNodeInfo3.setTextSelection(iibfhl62.LyrUgTu(freubyvd6), iibfhl62.yzolvGg(freubyvd6));
                            HFMOOd6dn9 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.ADIKda);
                            if (HFMOOd6dn9 == null) {
                                HFMOOd6dn9 = null;
                            }
                            mVN6m5 mvn6m59 = (mVN6m5) HFMOOd6dn9;
                            ipEYJvcJe2.f6rOkeW(new wbWUz3ro(131072, mvn6m59 == null ? mvn6m59.f6rOkeW : null));
                            accessibilityNodeInfo2.addAction(256);
                            accessibilityNodeInfo2.addAction(512);
                            accessibilityNodeInfo2.setMovementGranularities(11);
                            list = (List) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.f6rOkeW);
                            if ((list != null || list.isEmpty()) && j0ipPBO4.ezDzCv6(cSlMYE7u.f6rOkeW) && (!j0ipPBO4.ezDzCv6(bY4lO.JDp16) || EffectDef_kpF3wsvz.efpUr(PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, y2rnglqb3), Boolean.TRUE))) {
                                O6GpiiET = mKA2OqNGg.O6GpiiET();
                                while (true) {
                                    if (O6GpiiET == null) {
                                        O6GpiiET = null;
                                        break;
                                    }
                                    ve0l8Zy8R kYyJL6z = O6GpiiET.kYyJL6z();
                                    if (kYyJL6z != null && kYyJL6z.QVd7WzeM) {
                                        if (kYyJL6z.ADIKda.ezDzCv6(bY4lO.JDp16)) {
                                            break;
                                        }
                                    }
                                    O6GpiiET = O6GpiiET.O6GpiiET();
                                }
                                if (O6GpiiET != null) {
                                    ve0l8Zy8R kYyJL6z2 = O6GpiiET.kYyJL6z();
                                    if (kYyJL6z2 != null) {
                                        Object HFMOOd6dn25 = kYyJL6z2.ADIKda.HFMOOd6dn(y2rnglqb3);
                                        if (HFMOOd6dn25 == null) {
                                            HFMOOd6dn25 = null;
                                        }
                                        z2 = EffectDef_kpF3wsvz.efpUr(HFMOOd6dn25, Boolean.TRUE);
                                    } else {
                                        z2 = false;
                                    }
                                }
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo3.getMovementGranularities() | 20);
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        l844Z = ipEYJvcJe2.l844Z();
                        if (l844Z != null && l844Z.length() != 0 && j0ipPBO4.ezDzCv6(cSlMYE7u.f6rOkeW)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (j0ipPBO4.ezDzCv6(bY4lO.u7AVZt5)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (j0ipPBO4.ezDzCv6(bY4lO.nxY6Wnl)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo3.setAvailableExtraData(arrayList);
                        wmlvcbam = (wmLvcBAm) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ezDzCv6);
                        if (wmlvcbam != null) {
                            float f = wmlvcbam.f6rOkeW;
                            PZx69Wt pZx69Wt = wmlvcbam.whjgU;
                            y2rNGlqb y2rnglqb4 = cSlMYE7u.pCMOplmOO;
                            if (j0ipPBO4.ezDzCv6(y2rnglqb4)) {
                                ipEYJvcJe2.HFMOOd6dn("android.widget.SeekBar");
                            } else {
                                ipEYJvcJe2.HFMOOd6dn("android.widget.ProgressBar");
                            }
                            if (wmlvcbam != wmLvcBAm.ul9uLJUM) {
                                accessibilityNodeInfo3.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) pZx69Wt.UgSSdblux()).floatValue(), ((Number) pZx69Wt.pCMOplmOO()).floatValue(), f));
                            }
                            if (j0ipPBO4.ezDzCv6(y2rnglqb4) && EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                                float floatValue = ((Number) pZx69Wt.pCMOplmOO()).floatValue();
                                float floatValue2 = ((Number) pZx69Wt.UgSSdblux()).floatValue();
                                if (floatValue < floatValue2) {
                                    floatValue = floatValue2;
                                }
                                if (f < floatValue) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.UgSSdblux);
                                }
                                float floatValue3 = ((Number) pZx69Wt.UgSSdblux()).floatValue();
                                float floatValue4 = ((Number) pZx69Wt.pCMOplmOO()).floatValue();
                                if (floatValue3 > floatValue4) {
                                    floatValue3 = floatValue4;
                                }
                                if (f > floatValue3) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.HFMOOd6dn);
                                }
                            }
                        }
                        if (EffectDef_VVuLd.ezDzCv6(freubyvd6) && (mvn6m54 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.pCMOplmOO)) != null) {
                            ipEYJvcJe2.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionSetProgress, mvn6m54.f6rOkeW));
                        }
                        EffectDef_a21.WfEYtijf(ipEYJvcJe2, freubyvd6);
                        HFMOOd6dn6 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.HFMOOd6dn);
                        if (HFMOOd6dn6 == null) {
                            HFMOOd6dn6 = null;
                        }
                        if (HFMOOd6dn6 == null) {
                            fREUByvd ETXmI2 = freubyvd6.ETXmI();
                            if (ETXmI2 != null) {
                                Object HFMOOd6dn26 = ETXmI2.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.l844Z);
                                if (HFMOOd6dn26 == null) {
                                    HFMOOd6dn26 = null;
                                }
                                if (HFMOOd6dn26 != null) {
                                    Object HFMOOd6dn27 = ETXmI2.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
                                    if (HFMOOd6dn27 == null) {
                                        HFMOOd6dn27 = null;
                                    }
                                    K2q3qMlVs k2q3qMlVs = (K2q3qMlVs) HFMOOd6dn27;
                                    if (k2q3qMlVs == null || (k2q3qMlVs.f6rOkeW >= 0 && k2q3qMlVs.whjgU >= 0)) {
                                        if (freubyvd6.QVd7WzeM().ADIKda.ezDzCv6(bY4lO.j8bBm6Bc)) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, ETXmI2);
                                            int size8 = AAWjF6fH2.size();
                                            int i33 = 0;
                                            int i34 = 0;
                                            while (i33 < size8) {
                                                fREUByvd freubyvd8 = (fREUByvd) AAWjF6fH2.get(i33);
                                                char c2 = c;
                                                if (freubyvd8.QVd7WzeM().ADIKda.ezDzCv6(bY4lO.j8bBm6Bc)) {
                                                    arrayList5.add(freubyvd8);
                                                    if (freubyvd8.ezDzCv6.v1apS() < freubyvd6.ezDzCv6.v1apS()) {
                                                        i34++;
                                                    }
                                                }
                                                i33++;
                                                c = c2;
                                            }
                                            if (!arrayList5.isEmpty()) {
                                                boolean BeCsUfuE = EffectDef_a21.BeCsUfuE(arrayList5);
                                                int i35 = BeCsUfuE ? 0 : i34;
                                                int i36 = BeCsUfuE ? i34 : 0;
                                                Object HFMOOd6dn28 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.j8bBm6Bc);
                                                if (HFMOOd6dn28 == null) {
                                                    HFMOOd6dn28 = Boolean.FALSE;
                                                }
                                                accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i35, 1, i36, 1, false, ((Boolean) HFMOOd6dn28).booleanValue()));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Analytics_hLre3N.K9OlLG();
                        }
                        io5tuvVar = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.rGxYDgGQl);
                        mVN6m5 mvn6m510 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.ul9uLJUM);
                        if (io5tuvVar != null && mvn6m510 != null) {
                            HFMOOd6dn8 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
                            if (HFMOOd6dn8 == null) {
                                HFMOOd6dn8 = null;
                            }
                            if (HFMOOd6dn8 == null) {
                                Object HFMOOd6dn29 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.l844Z);
                                if (HFMOOd6dn29 == null) {
                                    HFMOOd6dn29 = null;
                                }
                                if (HFMOOd6dn29 == null) {
                                    ipEYJvcJe2.HFMOOd6dn("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                                boolean O6GpiiET2 = PoseTrack_iiBFhl6.O6GpiiET(io5tuvVar);
                                bf7HG bf7hg = bf7HG.AAWjF6fH;
                                if (O6GpiiET2) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.UgSSdblux);
                                    mKA2OqNGg2 = mKA2OqNGg;
                                    ipEYJvcJe2.f6rOkeW(mKA2OqNGg2.lfEweIeJ == bf7hg ? wbWUz3ro.ADIKda : wbWUz3ro.QVd7WzeM);
                                } else {
                                    mKA2OqNGg2 = mKA2OqNGg;
                                }
                                if (PoseTrack_iiBFhl6.rGxYDgGQl(io5tuvVar)) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.HFMOOd6dn);
                                    ipEYJvcJe2.f6rOkeW(mKA2OqNGg2.lfEweIeJ == bf7hg ? wbWUz3ro.QVd7WzeM : wbWUz3ro.ADIKda);
                                }
                            }
                        }
                        io5tuvVar2 = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.O6GpiiET);
                        if (io5tuvVar2 != null && mvn6m510 != null) {
                            HFMOOd6dn7 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
                            if (HFMOOd6dn7 == null) {
                                HFMOOd6dn7 = null;
                            }
                            if (HFMOOd6dn7 == null) {
                                Object HFMOOd6dn30 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.l844Z);
                                if (HFMOOd6dn30 == null) {
                                    HFMOOd6dn30 = null;
                                }
                                if (HFMOOd6dn30 == null) {
                                    ipEYJvcJe2.HFMOOd6dn("android.widget.ScrollView");
                                }
                            }
                            if (((Number) io5tuvVar2.whjgU.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                                if (PoseTrack_iiBFhl6.O6GpiiET(io5tuvVar2)) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.UgSSdblux);
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.AAWjF6fH);
                                }
                                if (PoseTrack_iiBFhl6.rGxYDgGQl(io5tuvVar2)) {
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.HFMOOd6dn);
                                    ipEYJvcJe2.f6rOkeW(wbWUz3ro.pCMOplmOO);
                                }
                            }
                        }
                        i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 29) {
                            Timeline_vOY1MgJ.pCMOplmOO(ipEYJvcJe2, freubyvd6);
                        }
                        CharSequence charSequence = (CharSequence) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ul9uLJUM);
                        if (i4 >= 28) {
                            accessibilityNodeInfo2.setPaneTitle(charSequence);
                        } else {
                            accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                            mVN6m5 mvn6m511 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.rj2oTU);
                            if (mvn6m511 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(262144, mvn6m511.f6rOkeW));
                            }
                            mVN6m5 mvn6m512 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.rGxYDgGQl);
                            if (mvn6m512 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(524288, mvn6m512.f6rOkeW));
                            }
                            mVN6m5 mvn6m513 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.O6GpiiET);
                            if (mvn6m513 != null) {
                                ipEYJvcJe2.f6rOkeW(new wbWUz3ro(1048576, mvn6m513.f6rOkeW));
                            }
                            y2rNGlqb y2rnglqb5 = cSlMYE7u.LjzdkTaiR;
                            if (j0ipPBO4.ezDzCv6(y2rnglqb5)) {
                                List list5 = (List) ve0l8zy8r4.UgSSdblux(y2rnglqb5);
                                int size9 = list5.size();
                                qBgseOMd qbgseomd = PoseTrack_iiBFhl6.udFZ2CUi;
                                if (size9 >= qbgseomd.whjgU) {
                                    Analytics_xd5R7wH.UgSSdblux(lwH0w.QVd7WzeM(" custom actions for one widget", qbgseomd.whjgU, new StringBuilder("Can't have more than ")));
                                    return null;
                                }
                                LfxaUQo lfxaUQo3 = new LfxaUQo(0);
                                MnV6U717 f6rOkeW3 = rtcsBH.f6rOkeW();
                                LfxaUQo lfxaUQo4 = lfxaUQo;
                                if (EffectDef_AzTh91e.QVd7WzeM(lfxaUQo4.ADIKda, lfxaUQo4.QVd7WzeM, i3) >= 0) {
                                    MnV6U717 mnV6U717 = (MnV6U717) lfxaUQo4.whjgU(i3);
                                    int[] iArr = qbgseomd.f6rOkeW;
                                    int i37 = qbgseomd.whjgU;
                                    int[] iArr2 = new int[16];
                                    int i38 = 0;
                                    int i39 = 0;
                                    while (i38 < i37) {
                                        int i40 = iArr[i38];
                                        int i41 = i37;
                                        int i42 = i39 + 1;
                                        int i43 = i38;
                                        if (iArr2.length < i42) {
                                            iArr2 = Arrays.copyOf(iArr2, Math.max(i42, (iArr2.length * 3) / 2));
                                        }
                                        iArr2[i39] = i40;
                                        i38 = i43 + 1;
                                        i39 = i42;
                                        i37 = i41;
                                    }
                                    ArrayList arrayList6 = new ArrayList();
                                    if (list5.size() > 0) {
                                        lwH0w.kYyJL6z(list5.get(0));
                                        mnV6U717.getClass();
                                        throw null;
                                    }
                                    if (arrayList6.size() > 0) {
                                        lwH0w.kYyJL6z(arrayList6.get(0));
                                        if (i39 <= 0) {
                                            Analytics_xd5R7wH.pCMOplmOO("Index must be between 0 and size");
                                            return null;
                                        }
                                        int i44 = iArr2[0];
                                        throw null;
                                    }
                                } else if (list5.size() > 0) {
                                    lwH0w.kYyJL6z(list5.get(0));
                                    qbgseomd.ezDzCv6(0);
                                    throw null;
                                }
                                iibfhl62.O6GpiiET.ezDzCv6(i3, lfxaUQo3);
                                lfxaUQo4.ezDzCv6(i3, f6rOkeW3);
                            }
                        }
                        boolean ul9uLJUM4 = EffectDef_VVuLd.ul9uLJUM(freubyvd6, resources);
                        if (Build.VERSION.SDK_INT >= 28) {
                            accessibilityNodeInfo2.setScreenReaderFocusable(ul9uLJUM4);
                        } else {
                            ipEYJvcJe2.UgSSdblux(1, ul9uLJUM4);
                        }
                        ul9uLJUM = iibfhl62.JDp16.ul9uLJUM(i3);
                        if (ul9uLJUM != -1) {
                            PoseTrack_NaYVBm qLct9R1Ik2 = PoseTrack_WFQv2VwP.qLct9R1Ik(x1yof7a.getAndroidViewsHandler$ui_release(), ul9uLJUM);
                            if (qLct9R1Ik2 != null) {
                                accessibilityNodeInfo2.setTraversalBefore(qLct9R1Ik2);
                                x1yof7a2 = x1yof7a;
                            } else {
                                x1yof7a2 = x1yof7a;
                                accessibilityNodeInfo2.setTraversalBefore(x1yof7a2, ul9uLJUM);
                            }
                            bundle = null;
                            iibfhl62.l844Z(i3, ipEYJvcJe2, iibfhl62.lfEweIeJ, null);
                        } else {
                            bundle = null;
                            x1yof7a2 = x1yof7a;
                        }
                        ul9uLJUM2 = iibfhl62.rDKpR1.ul9uLJUM(i3);
                        if (ul9uLJUM2 != -1 && (qLct9R1Ik = PoseTrack_WFQv2VwP.qLct9R1Ik(x1yof7a2.getAndroidViewsHandler$ui_release(), ul9uLJUM2)) != null) {
                            accessibilityNodeInfo2.setTraversalAfter(qLct9R1Ik);
                            iibfhl62.l844Z(i3, ipEYJvcJe2, iibfhl62.j8bBm6Bc, bundle);
                        }
                        str = (String) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, jJLav5.whjgU);
                        if (str != null) {
                            ipEYJvcJe2.HFMOOd6dn(str);
                        }
                        if (iibfhl62.qLct9R1Ik) {
                        }
                        return ipEYJvcJe2;
                    }
                    accessibilityNodeInfo2.addAction(2);
                    iibfhl62 = iibfhl6;
                    iibfhl62.wZgCypW = i3;
                }
                Ads_z = true;
                accessibilityNodeInfo2.setVisibleToUser(AudioDecodeAAC_Merged.JDp16(freubyvd6) ^ Ads_z);
                HFMOOd6dn2 = j0ipPBO4.HFMOOd6dn(bY4lO.AAWjF6fH);
                if (HFMOOd6dn2 == null) {
                }
                ijUyN5NUo = (IjUyN5NUo) HFMOOd6dn2;
                if (ijUyN5NUo != null) {
                }
                accessibilityNodeInfo2.setClickable(false);
                HFMOOd6dn3 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.whjgU);
                if (HFMOOd6dn3 == null) {
                }
                mvn6m5 = (mVN6m5) HFMOOd6dn3;
                char c3 = 3;
                if (mvn6m5 != null) {
                }
                accessibilityNodeInfo2.setLongClickable(false);
                HFMOOd6dn4 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.ezDzCv6);
                if (HFMOOd6dn4 == null) {
                }
                mvn6m52 = (mVN6m5) HFMOOd6dn4;
                if (mvn6m52 != null) {
                }
                HFMOOd6dn5 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.K9OlLG);
                if (HFMOOd6dn5 == null) {
                }
                mvn6m53 = (mVN6m5) HFMOOd6dn5;
                if (mvn6m53 != null) {
                }
                if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                }
                K9OlLG = PoseTrack_iiBFhl6.K9OlLG(freubyvd6);
                if (K9OlLG != null) {
                    accessibilityNodeInfo3.setTextSelection(iibfhl62.LyrUgTu(freubyvd6), iibfhl62.yzolvGg(freubyvd6));
                    HFMOOd6dn9 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.ADIKda);
                    if (HFMOOd6dn9 == null) {
                    }
                    mVN6m5 mvn6m592 = (mVN6m5) HFMOOd6dn9;
                    ipEYJvcJe2.f6rOkeW(new wbWUz3ro(131072, mvn6m592 == null ? mvn6m592.f6rOkeW : null));
                    accessibilityNodeInfo2.addAction(256);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    list = (List) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.f6rOkeW);
                    if (list != null) {
                    }
                    O6GpiiET = mKA2OqNGg.O6GpiiET();
                    while (true) {
                        if (O6GpiiET == null) {
                        }
                        O6GpiiET = O6GpiiET.O6GpiiET();
                    }
                    if (O6GpiiET != null) {
                    }
                    accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo3.getMovementGranularities() | 20);
                }
                arrayList = new ArrayList();
                arrayList.add("androidx.compose.ui.semantics.id");
                l844Z = ipEYJvcJe2.l844Z();
                if (l844Z != null) {
                    arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (j0ipPBO4.ezDzCv6(bY4lO.u7AVZt5)) {
                }
                if (j0ipPBO4.ezDzCv6(bY4lO.nxY6Wnl)) {
                }
                accessibilityNodeInfo3.setAvailableExtraData(arrayList);
                wmlvcbam = (wmLvcBAm) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ezDzCv6);
                if (wmlvcbam != null) {
                }
                if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                    ipEYJvcJe2.f6rOkeW(new wbWUz3ro(R.id.accessibilityActionSetProgress, mvn6m54.f6rOkeW));
                }
                EffectDef_a21.WfEYtijf(ipEYJvcJe2, freubyvd6);
                HFMOOd6dn6 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.HFMOOd6dn);
                if (HFMOOd6dn6 == null) {
                }
                if (HFMOOd6dn6 == null) {
                }
                io5tuvVar = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.rGxYDgGQl);
                mVN6m5 mvn6m5102 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.ul9uLJUM);
                if (io5tuvVar != null) {
                    HFMOOd6dn8 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
                    if (HFMOOd6dn8 == null) {
                    }
                    if (HFMOOd6dn8 == null) {
                    }
                    if (((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
                    }
                    if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                    }
                }
                io5tuvVar2 = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.O6GpiiET);
                if (io5tuvVar2 != null) {
                    HFMOOd6dn7 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
                    if (HFMOOd6dn7 == null) {
                    }
                    if (HFMOOd6dn7 == null) {
                    }
                    if (((Number) io5tuvVar2.whjgU.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
                    }
                    if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                    }
                }
                i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                }
                CharSequence charSequence2 = (CharSequence) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ul9uLJUM);
                if (i4 >= 28) {
                }
                if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
                }
                boolean ul9uLJUM42 = EffectDef_VVuLd.ul9uLJUM(freubyvd6, resources);
                if (Build.VERSION.SDK_INT >= 28) {
                }
                ul9uLJUM = iibfhl62.JDp16.ul9uLJUM(i3);
                if (ul9uLJUM != -1) {
                }
                ul9uLJUM2 = iibfhl62.rDKpR1.ul9uLJUM(i3);
                if (ul9uLJUM2 != -1) {
                    accessibilityNodeInfo2.setTraversalAfter(qLct9R1Ik);
                    iibfhl62.l844Z(i3, ipEYJvcJe2, iibfhl62.j8bBm6Bc, bundle);
                }
                str = (String) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, jJLav5.whjgU);
                if (str != null) {
                }
                if (iibfhl62.qLct9R1Ik) {
                }
                return ipEYJvcJe2;
            }
            accessibilityNodeInfo2.setHeading(true);
        }
        ipEYJvcJe2 = ipEYJvcJe;
        i3 = i;
        if (i3 != -1) {
        }
        accessibilityNodeInfo3.setPassword(j0ipPBO4.ezDzCv6(bY4lO.IexGxNR));
        accessibilityNodeInfo3.setEditable(j0ipPBO4.ezDzCv6(bY4lO.HyZdy));
        HFMOOd6dn = j0ipPBO4.HFMOOd6dn(bY4lO.DeqBrqJkz);
        if (HFMOOd6dn == null) {
        }
        Integer num2 = (Integer) HFMOOd6dn;
        accessibilityNodeInfo3.setMaxTextLength(num2 == null ? num2.intValue() : -1);
        accessibilityNodeInfo3.setEnabled(EffectDef_VVuLd.ezDzCv6(freubyvd6));
        y2rNGlqb y2rnglqb32 = bY4lO.QVd7WzeM;
        accessibilityNodeInfo3.setFocusable(j0ipPBO4.ezDzCv6(y2rnglqb32));
        if (accessibilityNodeInfo3.isFocusable()) {
        }
        Ads_z = true;
        accessibilityNodeInfo2.setVisibleToUser(AudioDecodeAAC_Merged.JDp16(freubyvd6) ^ Ads_z);
        HFMOOd6dn2 = j0ipPBO4.HFMOOd6dn(bY4lO.AAWjF6fH);
        if (HFMOOd6dn2 == null) {
        }
        ijUyN5NUo = (IjUyN5NUo) HFMOOd6dn2;
        if (ijUyN5NUo != null) {
        }
        accessibilityNodeInfo2.setClickable(false);
        HFMOOd6dn3 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.whjgU);
        if (HFMOOd6dn3 == null) {
        }
        mvn6m5 = (mVN6m5) HFMOOd6dn3;
        char c32 = 3;
        if (mvn6m5 != null) {
        }
        accessibilityNodeInfo2.setLongClickable(false);
        HFMOOd6dn4 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.ezDzCv6);
        if (HFMOOd6dn4 == null) {
        }
        mvn6m52 = (mVN6m5) HFMOOd6dn4;
        if (mvn6m52 != null) {
        }
        HFMOOd6dn5 = j0ipPBO4.HFMOOd6dn(cSlMYE7u.K9OlLG);
        if (HFMOOd6dn5 == null) {
        }
        mvn6m53 = (mVN6m5) HFMOOd6dn5;
        if (mvn6m53 != null) {
        }
        if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
        }
        K9OlLG = PoseTrack_iiBFhl6.K9OlLG(freubyvd6);
        if (K9OlLG != null) {
        }
        arrayList = new ArrayList();
        arrayList.add("androidx.compose.ui.semantics.id");
        l844Z = ipEYJvcJe2.l844Z();
        if (l844Z != null) {
        }
        if (j0ipPBO4.ezDzCv6(bY4lO.u7AVZt5)) {
        }
        if (j0ipPBO4.ezDzCv6(bY4lO.nxY6Wnl)) {
        }
        accessibilityNodeInfo3.setAvailableExtraData(arrayList);
        wmlvcbam = (wmLvcBAm) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ezDzCv6);
        if (wmlvcbam != null) {
        }
        if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
        }
        EffectDef_a21.WfEYtijf(ipEYJvcJe2, freubyvd6);
        HFMOOd6dn6 = freubyvd6.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.HFMOOd6dn);
        if (HFMOOd6dn6 == null) {
        }
        if (HFMOOd6dn6 == null) {
        }
        io5tuvVar = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.rGxYDgGQl);
        mVN6m5 mvn6m51022 = (mVN6m5) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, cSlMYE7u.ul9uLJUM);
        if (io5tuvVar != null) {
        }
        io5tuvVar2 = (io5tuv) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.O6GpiiET);
        if (io5tuvVar2 != null) {
        }
        i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
        }
        CharSequence charSequence22 = (CharSequence) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, bY4lO.ul9uLJUM);
        if (i4 >= 28) {
        }
        if (EffectDef_VVuLd.ezDzCv6(freubyvd6)) {
        }
        boolean ul9uLJUM422 = EffectDef_VVuLd.ul9uLJUM(freubyvd6, resources);
        if (Build.VERSION.SDK_INT >= 28) {
        }
        ul9uLJUM = iibfhl62.JDp16.ul9uLJUM(i3);
        if (ul9uLJUM != -1) {
        }
        ul9uLJUM2 = iibfhl62.rDKpR1.ul9uLJUM(i3);
        if (ul9uLJUM2 != -1) {
        }
        str = (String) PoseTrack_ATPsxy9L.v1apS(ve0l8zy8r4, jJLav5.whjgU);
        if (str != null) {
        }
        if (iibfhl62.qLct9R1Ik) {
        }
        return ipEYJvcJe2;
    }
}
