package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class R6KShBp3 {
    public final float AAWjF6fH;
    public final int ADIKda;
    public final boolean ETXmI;
    public final int HFMOOd6dn;
    public final Rect K9OlLG = new Rect();
    public final int LyrUgTu;
    public final float QVd7WzeM;
    public final Layout UgSSdblux;
    public Graphics_VfGLH9F VqSO4Lt;
    public final boolean ezDzCv6;
    public final TextPaint f6rOkeW;
    public UI_gvdXcGa4 l844Z;
    public final int pCMOplmOO;
    public final boolean ul9uLJUM;
    public final gjR2W8YIO[] wZgCypW;
    public final TextUtils.TruncateAt whjgU;
    public final Paint.FontMetricsInt yzolvGg;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0246 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public R6KShBp3(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean Ads_z, int i3, int i4, int i5, int i6, int i7, int Ads_i8, T61qn4Pe t61qn4Pe) {
        int UI_i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout pCMOplmOO;
        char c;
        boolean z2;
        int i10;
        int i11;
        long j;
        gjR2W8YIO[] gjr2w8yioArr;
        long j2;
        int i12;
        Layout layout;
        int i13;
        boolean z3;
        this.f6rOkeW = textPaint;
        this.whjgU = truncateAt;
        this.ezDzCv6 = Ads_z;
        int length = charSequence.length();
        TextDirectionHeuristic f6rOkeW = vy5pP5.f6rOkeW(i2);
        Layout.Alignment alignment = RCkIsS.f6rOkeW;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : RCkIsS.whjgU : RCkIsS.f6rOkeW : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean Ads_z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, tVdvgLlq.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics f6rOkeW2 = t61qn4Pe.f6rOkeW();
            double d = f;
            int ceil = (int) Math.ceil(d);
            if (f6rOkeW2 == null || t61qn4Pe.ezDzCv6() > f || Ads_z4) {
                this.ETXmI = false;
                UI_i9 = i3;
                textDirectionHeuristic = f6rOkeW;
                pCMOplmOO = PoseTrack_qaKvrPKX.pCMOplmOO(charSequence, textPaint, ceil, charSequence.length(), textDirectionHeuristic, alignment2, UI_i9, truncateAt, (int) Math.ceil(d), Ads_i8, Ads_z, i4, i5, i6, i7);
            } else {
                this.ETXmI = true;
                if (ceil < 0) {
                    ZI9iNdU.f6rOkeW("negative width");
                }
                if (ceil < 0) {
                    ZI9iNdU.f6rOkeW("negative ellipsized width");
                }
                pCMOplmOO = Build.VERSION.SDK_INT >= 33 ? UBymM.QVd7WzeM(charSequence, textPaint, ceil, alignment2, f6rOkeW2, Ads_z, truncateAt, ceil) : new BoringLayout(charSequence, textPaint, ceil, alignment2, 1.0f, TimelineKeyframeEngine.ezDzCv6, f6rOkeW2, Ads_z, truncateAt, ceil);
                UI_i9 = i3;
                textDirectionHeuristic = f6rOkeW;
            }
            this.UgSSdblux = pCMOplmOO;
            Trace.endSection();
            int min = Math.min(pCMOplmOO.getLineCount(), UI_i9);
            this.HFMOOd6dn = min;
            int i14 = min - 1;
            this.ul9uLJUM = min >= UI_i9 && (pCMOplmOO.getEllipsisCount(i14) > 0 || pCMOplmOO.getLineEnd(i14) != charSequence.length());
            long j3 = vy5pP5.whjgU;
            long j4 = 4294967295L;
            if (Ads_z) {
                c = ' ';
                z2 = true;
                i10 = 33;
            } else if (this.ETXmI) {
                BoringLayout boringLayout = (BoringLayout) pCMOplmOO;
                i10 = 33;
                if (Build.VERSION.SDK_INT >= 33) {
                    z3 = boringLayout.isFallbackLineSpacingEnabled();
                    if (!z3) {
                        TextPaint paint = pCMOplmOO.getPaint();
                        CharSequence text = pCMOplmOO.getText();
                        i11 = 0;
                        Rect wG8XtF = EffectDef_uz.wG8XtF(paint, text, pCMOplmOO.getLineStart(0), pCMOplmOO.getLineEnd(0));
                        int lineAscent = pCMOplmOO.getLineAscent(0);
                        c = ' ';
                        int i15 = wG8XtF.top;
                        int topPadding = i15 < lineAscent ? lineAscent - i15 : pCMOplmOO.getTopPadding();
                        z2 = true;
                        wG8XtF = min != 1 ? EffectDef_uz.wG8XtF(paint, text, pCMOplmOO.getLineStart(i14), pCMOplmOO.getLineEnd(i14)) : wG8XtF;
                        int lineDescent = pCMOplmOO.getLineDescent(i14);
                        int i16 = wG8XtF.bottom;
                        int bottomPadding = i16 > lineDescent ? i16 - lineDescent : pCMOplmOO.getBottomPadding();
                        if (topPadding != 0 || bottomPadding != 0) {
                            j = (bottomPadding & 4294967295L) | (topPadding << 32);
                            Paint.FontMetricsInt fontMetricsInt = null;
                            if (pCMOplmOO.getText() instanceof Spanned) {
                                CharSequence text2 = pCMOplmOO.getText();
                                text2.getClass();
                                if (EffectDef_sTjtLM2WD.O6GpiiET((Spanned) text2, gjR2W8YIO.class) || pCMOplmOO.getText().length() <= 0) {
                                    CharSequence text3 = pCMOplmOO.getText();
                                    text3.getClass();
                                    gjr2w8yioArr = (gjR2W8YIO[]) ((Spanned) text3).getSpans(i11, pCMOplmOO.getText().length(), gjR2W8YIO.class);
                                    this.wZgCypW = gjr2w8yioArr;
                                    if (gjr2w8yioArr == null) {
                                        int length2 = gjr2w8yioArr.length;
                                        int i17 = i11;
                                        int i18 = i17;
                                        int i19 = i18;
                                        while (i17 < length2) {
                                            boolean z5 = z2;
                                            gjR2W8YIO gjr2w8yio = gjr2w8yioArr[i17];
                                            long j5 = j4;
                                            int i20 = gjr2w8yio.rj2oTU;
                                            i18 = i20 < 0 ? Math.max(i18, Math.abs(i20)) : i18;
                                            int DataModel_i21 = gjr2w8yio.rGxYDgGQl;
                                            if (DataModel_i21 < 0) {
                                                i19 = Math.max(i18, Math.abs(DataModel_i21));
                                            }
                                            i17++;
                                            j4 = j5;
                                            z2 = z5;
                                        }
                                        j2 = j4;
                                        j3 = (i18 == 0 && i19 == 0) ? vy5pP5.whjgU : (i18 << c) | (i19 & j2);
                                    } else {
                                        j2 = 4294967295L;
                                    }
                                    this.pCMOplmOO = Math.max((int) (j >> c), (int) (j3 >> c));
                                    this.ADIKda = Math.max((int) (j & j2), (int) (j3 & j2));
                                    TextPaint textPaint2 = this.f6rOkeW;
                                    gjR2W8YIO[] gjr2w8yioArr2 = this.wZgCypW;
                                    i12 = this.HFMOOd6dn - 1;
                                    layout = this.UgSSdblux;
                                    if (layout.getLineStart(i12) == layout.getLineEnd(i12) || gjr2w8yioArr2 == null || gjr2w8yioArr2.length == 0) {
                                        i13 = i11;
                                    } else {
                                        SpannableString spannableString = new SpannableString("\u200b");
                                        gjR2W8YIO gjr2w8yio2 = (gjR2W8YIO) vgE25n5N.IlzY9q(gjr2w8yioArr2);
                                        spannableString.setSpan(new gjR2W8YIO(gjr2w8yio2.ADIKda, spannableString.length(), (i12 == 0 || !gjr2w8yio2.ETXmI) ? gjr2w8yio2.ETXmI : i11, gjr2w8yio2.ETXmI, gjr2w8yio2.yzolvGg, gjr2w8yio2.LyrUgTu), i11, spannableString.length(), i10);
                                        i13 = i11;
                                        StaticLayout pCMOplmOO2 = PoseTrack_qaKvrPKX.pCMOplmOO(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, vviRymc.f6rOkeW, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.ezDzCv6, 0, 0, 0, 0);
                                        fontMetricsInt = new Paint.FontMetricsInt();
                                        fontMetricsInt.ascent = pCMOplmOO2.getLineAscent(i13);
                                        fontMetricsInt.descent = pCMOplmOO2.getLineDescent(i13);
                                        fontMetricsInt.top = pCMOplmOO2.getLineTop(i13);
                                        fontMetricsInt.bottom = pCMOplmOO2.getLineBottom(i13);
                                    }
                                    this.LyrUgTu = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (l844Z(i14) - HFMOOd6dn(i14))) : i13;
                                    this.yzolvGg = fontMetricsInt;
                                    Layout layout2 = this.UgSSdblux;
                                    this.AAWjF6fH = EffectDef_wUzRf.YjE2wtb2(layout2, i14, layout2.getPaint());
                                    Layout layout3 = this.UgSSdblux;
                                    this.QVd7WzeM = EffectDef_wUzRf.wDcZsq(layout3, i14, layout3.getPaint());
                                }
                            }
                            gjr2w8yioArr = null;
                            this.wZgCypW = gjr2w8yioArr;
                            if (gjr2w8yioArr == null) {
                            }
                            this.pCMOplmOO = Math.max((int) (j >> c), (int) (j3 >> c));
                            this.ADIKda = Math.max((int) (j & j2), (int) (j3 & j2));
                            TextPaint textPaint22 = this.f6rOkeW;
                            gjR2W8YIO[] gjr2w8yioArr22 = this.wZgCypW;
                            i12 = this.HFMOOd6dn - 1;
                            layout = this.UgSSdblux;
                            if (layout.getLineStart(i12) == layout.getLineEnd(i12)) {
                            }
                            i13 = i11;
                            this.LyrUgTu = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (l844Z(i14) - HFMOOd6dn(i14))) : i13;
                            this.yzolvGg = fontMetricsInt;
                            Layout layout22 = this.UgSSdblux;
                            this.AAWjF6fH = EffectDef_wUzRf.YjE2wtb2(layout22, i14, layout22.getPaint());
                            Layout layout32 = this.UgSSdblux;
                            this.QVd7WzeM = EffectDef_wUzRf.wDcZsq(layout32, i14, layout32.getPaint());
                        }
                        j = j3;
                        Paint.FontMetricsInt fontMetricsInt2 = null;
                        if (pCMOplmOO.getText() instanceof Spanned) {
                        }
                        gjr2w8yioArr = null;
                        this.wZgCypW = gjr2w8yioArr;
                        if (gjr2w8yioArr == null) {
                        }
                        this.pCMOplmOO = Math.max((int) (j >> c), (int) (j3 >> c));
                        this.ADIKda = Math.max((int) (j & j2), (int) (j3 & j2));
                        TextPaint textPaint222 = this.f6rOkeW;
                        gjR2W8YIO[] gjr2w8yioArr222 = this.wZgCypW;
                        i12 = this.HFMOOd6dn - 1;
                        layout = this.UgSSdblux;
                        if (layout.getLineStart(i12) == layout.getLineEnd(i12)) {
                        }
                        i13 = i11;
                        this.LyrUgTu = fontMetricsInt2 != null ? fontMetricsInt2.bottom - ((int) (l844Z(i14) - HFMOOd6dn(i14))) : i13;
                        this.yzolvGg = fontMetricsInt2;
                        Layout layout222 = this.UgSSdblux;
                        this.AAWjF6fH = EffectDef_wUzRf.YjE2wtb2(layout222, i14, layout222.getPaint());
                        Layout layout322 = this.UgSSdblux;
                        this.QVd7WzeM = EffectDef_wUzRf.wDcZsq(layout322, i14, layout322.getPaint());
                    }
                    c = ' ';
                    z2 = true;
                }
                z3 = false;
                if (!z3) {
                }
            } else {
                i10 = 33;
                StaticLayout staticLayout = (StaticLayout) pCMOplmOO;
                int i22 = Build.VERSION.SDK_INT;
                if (i22 >= 33) {
                    z3 = staticLayout.isFallbackLineSpacingEnabled();
                } else {
                    if (i22 >= 28) {
                        z3 = true;
                    }
                    z3 = false;
                }
                if (!z3) {
                }
            }
            i11 = 0;
            j = j3;
            Paint.FontMetricsInt fontMetricsInt22 = null;
            if (pCMOplmOO.getText() instanceof Spanned) {
            }
            gjr2w8yioArr = null;
            this.wZgCypW = gjr2w8yioArr;
            if (gjr2w8yioArr == null) {
            }
            this.pCMOplmOO = Math.max((int) (j >> c), (int) (j3 >> c));
            this.ADIKda = Math.max((int) (j & j2), (int) (j3 & j2));
            TextPaint textPaint2222 = this.f6rOkeW;
            gjR2W8YIO[] gjr2w8yioArr2222 = this.wZgCypW;
            i12 = this.HFMOOd6dn - 1;
            layout = this.UgSSdblux;
            if (layout.getLineStart(i12) == layout.getLineEnd(i12)) {
            }
            i13 = i11;
            this.LyrUgTu = fontMetricsInt22 != null ? fontMetricsInt22.bottom - ((int) (l844Z(i14) - HFMOOd6dn(i14))) : i13;
            this.yzolvGg = fontMetricsInt22;
            Layout layout2222 = this.UgSSdblux;
            this.AAWjF6fH = EffectDef_wUzRf.YjE2wtb2(layout2222, i14, layout2222.getPaint());
            Layout layout3222 = this.UgSSdblux;
            this.QVd7WzeM = EffectDef_wUzRf.wDcZsq(layout3222, i14, layout3222.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final UI_gvdXcGa4 AAWjF6fH() {
        UI_gvdXcGa4 gvdxcga4 = this.l844Z;
        if (gvdxcga4 != null) {
            return gvdxcga4;
        }
        Layout layout = this.UgSSdblux;
        UI_gvdXcGa4 gvdxcga42 = new UI_gvdXcGa4(layout.getText(), layout.getText().length(), this.f6rOkeW.getTextLocale());
        this.l844Z = gvdxcga42;
        return gvdxcga42;
    }

    public final float ADIKda(int i, boolean Ads_z) {
        return whjgU(this.UgSSdblux.getLineForOffset(i)) + ezDzCv6().AAWjF6fH(i, false, Ads_z);
    }

    public final float HFMOOd6dn(int i) {
        return this.UgSSdblux.getLineTop(i) + (i == 0 ? 0 : this.pCMOplmOO);
    }

    public final int UgSSdblux(int i) {
        Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
        Layout layout = this.UgSSdblux;
        return (layout.getEllipsisCount(i) <= 0 || this.whjgU != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final Graphics_VfGLH9F ezDzCv6() {
        Graphics_VfGLH9F vfGLH9F = this.VqSO4Lt;
        if (vfGLH9F != null) {
            return vfGLH9F;
        }
        Graphics_VfGLH9F vfGLH9F2 = new Graphics_VfGLH9F(this.UgSSdblux);
        this.VqSO4Lt = vfGLH9F2;
        return vfGLH9F2;
    }

    public final int f6rOkeW() {
        boolean Ads_z = this.ul9uLJUM;
        Layout layout = this.UgSSdblux;
        return (Ads_z ? layout.getLineBottom(this.HFMOOd6dn - 1) : layout.getHeight()) + this.pCMOplmOO + this.ADIKda + this.LyrUgTu;
    }

    public final float l844Z(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.HFMOOd6dn;
        int i3 = i2 - 1;
        Layout layout = this.UgSSdblux;
        if (i != i3 || (fontMetricsInt = this.yzolvGg) == null) {
            return this.pCMOplmOO + layout.getLineBottom(i) + (i == i2 + (-1) ? this.ADIKda : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final float pCMOplmOO(int i, boolean Ads_z) {
        return whjgU(this.UgSSdblux.getLineForOffset(i)) + ezDzCv6().AAWjF6fH(i, true, Ads_z);
    }

    public final float ul9uLJUM(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.pCMOplmOO + ((i != this.HFMOOd6dn + (-1) || (fontMetricsInt = this.yzolvGg) == null) ? this.UgSSdblux.getLineBaseline(i) : HFMOOd6dn(i) - fontMetricsInt.ascent);
    }

    public final float whjgU(int i) {
        return i == this.HFMOOd6dn + (-1) ? this.AAWjF6fH + this.QVd7WzeM : TimelineKeyframeEngine.ezDzCv6;
    }
}
