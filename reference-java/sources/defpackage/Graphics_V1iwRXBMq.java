package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Graphics_V1iwRXBMq {
    public final List UgSSdblux;
    public final long ezDzCv6;
    public final tfQrfllm9 f6rOkeW;
    public final CharSequence l844Z;
    public final R6KShBp3 ul9uLJUM;
    public final int whjgU;

    /* JADX WARN: Removed duplicated region for block: B:107:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_V1iwRXBMq(tfQrfllm9 tfqrfllm9, int i, int i2, long j) {
        int i3;
        CharSequence charSequence;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        CharSequence charSequence2;
        int i11;
        CharSequence charSequence3;
        int i12;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2;
        int i13;
        char c;
        R6KShBp3 f6rOkeW;
        TextUtils.TruncateAt truncateAt3;
        Graphics_V1iwRXBMq v1iwRXBMq;
        int i14;
        TextUtils.TruncateAt truncateAt4;
        int i15;
        Layout layout;
        LvvU5ceul[] lvvU5ceulArr;
        CharSequence charSequence4;
        List list;
        boolean Ads_z;
        G47j96X g47j96X;
        float pCMOplmOO;
        int i16;
        this.f6rOkeW = tfqrfllm9;
        this.whjgU = i;
        this.ezDzCv6 = j;
        if (uj7tU9.ADIKda(j) != 0 || uj7tU9.AAWjF6fH(j) != 0) {
            ZI9iNdU.f6rOkeW("Setting Constraints.minWidth and Constraints.minHeight Net_is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            ZI9iNdU.f6rOkeW("maxLines should be greater than 0");
        }
        k9aSAXlAz k9asaxlaz = tfqrfllm9.AAWjF6fH;
        CharSequence charSequence5 = tfqrfllm9.K9OlLG;
        if (i2 == 2) {
            i3 = 0;
            if (!zqRE0.f6rOkeW(k9asaxlaz.f6rOkeW.pCMOplmOO, EffectDef_swMCD5Wa.kYyJL6z(0)) && !zqRE0.f6rOkeW(k9asaxlaz.f6rOkeW.pCMOplmOO, zqRE0.ezDzCv6) && (i16 = k9asaxlaz.whjgU.f6rOkeW) != Integer.MIN_VALUE && i16 != 5 && i16 != 4 && charSequence5.length() != 0) {
                Spannable spannable = charSequence5 instanceof Spannable ? (Spannable) charSequence5 : null;
                spannable = spannable == null ? new SpannableString(charSequence5) : spannable;
                if (!EffectDef_sTjtLM2WD.O6GpiiET(spannable, Graphics_ITgHRZmC.class)) {
                    spannable.setSpan(new Graphics_ITgHRZmC(), spannable.length() - 1, spannable.length() - 1, 33);
                }
                charSequence5 = spannable;
            }
        } else {
            i3 = 0;
        }
        this.l844Z = charSequence5;
        DkCIqBJM dkCIqBJM = k9asaxlaz.whjgU;
        int i17 = dkCIqBJM.f6rOkeW;
        if (i17 == 1) {
            charSequence = charSequence5;
            i4 = 3;
        } else if (i17 == 2) {
            charSequence = charSequence5;
            i4 = 4;
        } else if (i17 == 3) {
            charSequence = charSequence5;
            i4 = 2;
        } else if (i17 != 5 && i17 == 6) {
            charSequence = charSequence5;
            i4 = 1;
        } else {
            charSequence = charSequence5;
            i4 = i3;
        }
        int i18 = i17 == 4 ? 1 : i3;
        int i19 = dkCIqBJM.pCMOplmOO == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i20 = dkCIqBJM.HFMOOd6dn;
        int DataModel_i21 = i20 & 255;
        if (DataModel_i21 != 1) {
            if (DataModel_i21 == 2) {
                i5 = i18;
                i6 = 1;
            } else if (DataModel_i21 == 3) {
                i5 = i18;
                i6 = 2;
            }
            i7 = (i20 >> 8) & 255;
            if (i7 != 1) {
                if (i7 == 2) {
                    Ads_i8 = 1;
                } else if (i7 == 3) {
                    Ads_i8 = 2;
                } else if (i7 == 4) {
                    Ads_i8 = 3;
                }
                UI_i9 = (i20 >> 16) & 255;
                if (UI_i9 == 1) {
                    i10 = 2;
                } else {
                    i10 = 2;
                    if (UI_i9 == 2) {
                        charSequence2 = charSequence;
                        i11 = 1;
                        if (i2 == i10) {
                            if (i2 == 5) {
                                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
                            } else if (i2 == 4) {
                                truncateAt2 = TextUtils.TruncateAt.START;
                            } else {
                                charSequence3 = charSequence2;
                                i12 = 1;
                                truncateAt = null;
                            }
                            charSequence3 = charSequence2;
                            i13 = i19;
                            truncateAt = truncateAt2;
                            c = ' ';
                            i12 = 1;
                            f6rOkeW = f6rOkeW(i4, i5, truncateAt, i, i13, i6, Ads_i8, i11, charSequence3);
                            truncateAt3 = truncateAt;
                            CharSequence charSequence6 = charSequence3;
                            Layout layout2 = f6rOkeW.UgSSdblux;
                            if (Build.VERSION.SDK_INT < 35 || tfqrfllm9.wZgCypW.getLetterSpacing() == TimelineKeyframeEngine.ezDzCv6 || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                                v1iwRXBMq = this;
                                i14 = i;
                                truncateAt4 = truncateAt3;
                                i15 = 2;
                            } else {
                                int ellipsisStart = layout2.getEllipsisStart(0);
                                int ellipsisCount = layout2.getEllipsisCount(0) + ellipsisStart;
                                CharSequence subSequence = charSequence6.subSequence(0, ellipsisStart);
                                CharSequence subSequence2 = charSequence6.subSequence(ellipsisCount, charSequence6.length());
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                charSequenceArr[0] = subSequence;
                                charSequenceArr[i12] = "…";
                                i15 = 2;
                                charSequenceArr[2] = subSequence2;
                                CharSequence concat = TextUtils.concat(charSequenceArr);
                                v1iwRXBMq = this;
                                i14 = i;
                                truncateAt4 = truncateAt3;
                                f6rOkeW = v1iwRXBMq.f6rOkeW(i4, i5, truncateAt4, i14, i13, i6, Ads_i8, i11, concat);
                            }
                            int i22 = f6rOkeW.HFMOOd6dn;
                            if (i2 == i15 || f6rOkeW.f6rOkeW() <= uj7tU9.HFMOOd6dn(j) || i14 <= i12) {
                                v1iwRXBMq.ul9uLJUM = f6rOkeW;
                            } else {
                                int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
                                int i23 = 0;
                                while (true) {
                                    if (i23 >= i22) {
                                        break;
                                    }
                                    if (f6rOkeW.l844Z(i23) > HFMOOd6dn) {
                                        i22 = i23;
                                        break;
                                    }
                                    i23++;
                                }
                                if (i22 >= 0 && i22 != v1iwRXBMq.whjgU) {
                                    f6rOkeW = v1iwRXBMq.f6rOkeW(i4, i5, truncateAt4, i22 < 1 ? 1 : i22, i13, i6, Ads_i8, i11, v1iwRXBMq.l844Z);
                                }
                                v1iwRXBMq.ul9uLJUM = f6rOkeW;
                            }
                            v1iwRXBMq.f6rOkeW.wZgCypW.ezDzCv6(k9asaxlaz.f6rOkeW.f6rOkeW.whjgU(), (Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c), k9asaxlaz.whjgU());
                            layout = v1iwRXBMq.ul9uLJUM.UgSSdblux;
                            if (layout.getText() instanceof Spanned) {
                                CharSequence text = layout.getText();
                                text.getClass();
                                Spanned spanned = (Spanned) text;
                                if (spanned.nextSpanTransition(-1, spanned.length(), LvvU5ceul.class) != spanned.length()) {
                                    CharSequence text2 = layout.getText();
                                    text2.getClass();
                                    lvvU5ceulArr = (LvvU5ceul[]) ((Spanned) text2).getSpans(0, layout.getText().length(), LvvU5ceul.class);
                                    if (lvvU5ceulArr != null) {
                                        int i24 = 0;
                                        while (i24 < lvvU5ceulArr.length) {
                                            int i25 = i24 + 1;
                                            try {
                                                lvvU5ceulArr[i24].QVd7WzeM.setValue(new gGXc3OEx((Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c)));
                                                i24 = i25;
                                            } catch (ArrayIndexOutOfBoundsException e) {
                                                MLInfer_w0AmcI.rGxYDgGQl(e.getMessage());
                                                throw null;
                                            }
                                        }
                                    }
                                    charSequence4 = v1iwRXBMq.l844Z;
                                    if (charSequence4 instanceof Spanned) {
                                        list = iSrlW8ZYG.ADIKda;
                                    } else {
                                        Spanned spanned2 = (Spanned) charSequence4;
                                        Object[] spans = spanned2.getSpans(0, charSequence4.length(), Graphics_G6oXg.class);
                                        ArrayList arrayList = new ArrayList(spans.length);
                                        for (Object obj : spans) {
                                            Graphics_G6oXg g6oXg = (Graphics_G6oXg) obj;
                                            int spanStart = spanned2.getSpanStart(g6oXg);
                                            int spanEnd = spanned2.getSpanEnd(g6oXg);
                                            int lineForOffset = v1iwRXBMq.ul9uLJUM.UgSSdblux.getLineForOffset(spanStart);
                                            boolean z2 = lineForOffset >= v1iwRXBMq.whjgU;
                                            if (v1iwRXBMq.ul9uLJUM.UgSSdblux.getEllipsisCount(lineForOffset) > 0) {
                                                if (spanEnd > v1iwRXBMq.ul9uLJUM.UgSSdblux.getEllipsisStart(lineForOffset) + v1iwRXBMq.ul9uLJUM.UgSSdblux.getLineStart(lineForOffset)) {
                                                    Ads_z = true;
                                                    boolean z3 = spanEnd <= v1iwRXBMq.ul9uLJUM.UgSSdblux(lineForOffset);
                                                    if (!Ads_z || z3 || z2) {
                                                        g47j96X = null;
                                                    } else {
                                                        int ordinal = (v1iwRXBMq.ul9uLJUM.UgSSdblux.isRtlCharAt(spanStart) ? fu4co.AAWjF6fH : fu4co.ADIKda).ordinal();
                                                        if (ordinal == 0) {
                                                            pCMOplmOO = v1iwRXBMq.ul9uLJUM.pCMOplmOO(spanStart, false);
                                                        } else {
                                                            if (ordinal != 1) {
                                                                Analytics_hLre3N.ADIKda();
                                                                throw null;
                                                            }
                                                            float pCMOplmOO2 = v1iwRXBMq.ul9uLJUM.pCMOplmOO(spanStart, false);
                                                            if (!g6oXg.ETXmI) {
                                                                ZI9iNdU.whjgU("PlaceholderSpan Net_is not laid out yet.");
                                                            }
                                                            pCMOplmOO = pCMOplmOO2 - g6oXg.AAWjF6fH;
                                                        }
                                                        if (!g6oXg.ETXmI) {
                                                            ZI9iNdU.whjgU("PlaceholderSpan Net_is not laid out yet.");
                                                        }
                                                        float ul9uLJUM = v1iwRXBMq.ul9uLJUM.ul9uLJUM(lineForOffset) - g6oXg.whjgU();
                                                        g47j96X = new G47j96X(pCMOplmOO, ul9uLJUM, g6oXg.AAWjF6fH + pCMOplmOO, g6oXg.whjgU() + ul9uLJUM);
                                                    }
                                                    arrayList.add(g47j96X);
                                                }
                                            }
                                            Ads_z = false;
                                            if (spanEnd <= v1iwRXBMq.ul9uLJUM.UgSSdblux(lineForOffset)) {
                                            }
                                            if (Ads_z) {
                                            }
                                            g47j96X = null;
                                            arrayList.add(g47j96X);
                                        }
                                        list = arrayList;
                                    }
                                    v1iwRXBMq.UgSSdblux = list;
                                }
                            }
                            lvvU5ceulArr = null;
                            if (lvvU5ceulArr != null) {
                            }
                            charSequence4 = v1iwRXBMq.l844Z;
                            if (charSequence4 instanceof Spanned) {
                            }
                            v1iwRXBMq.UgSSdblux = list;
                        }
                        charSequence3 = charSequence2;
                        truncateAt = TextUtils.TruncateAt.END;
                        i12 = 1;
                        i13 = i19;
                        c = ' ';
                        f6rOkeW = f6rOkeW(i4, i5, truncateAt, i, i13, i6, Ads_i8, i11, charSequence3);
                        truncateAt3 = truncateAt;
                        CharSequence charSequence62 = charSequence3;
                        Layout layout22 = f6rOkeW.UgSSdblux;
                        if (Build.VERSION.SDK_INT < 35) {
                        }
                        v1iwRXBMq = this;
                        i14 = i;
                        truncateAt4 = truncateAt3;
                        i15 = 2;
                        int i222 = f6rOkeW.HFMOOd6dn;
                        if (i2 == i15) {
                        }
                        v1iwRXBMq.ul9uLJUM = f6rOkeW;
                        v1iwRXBMq.f6rOkeW.wZgCypW.ezDzCv6(k9asaxlaz.f6rOkeW.f6rOkeW.whjgU(), (Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c), k9asaxlaz.whjgU());
                        layout = v1iwRXBMq.ul9uLJUM.UgSSdblux;
                        if (layout.getText() instanceof Spanned) {
                        }
                        lvvU5ceulArr = null;
                        if (lvvU5ceulArr != null) {
                        }
                        charSequence4 = v1iwRXBMq.l844Z;
                        if (charSequence4 instanceof Spanned) {
                        }
                        v1iwRXBMq.UgSSdblux = list;
                    }
                }
                charSequence2 = charSequence;
                i11 = i3;
                if (i2 == i10) {
                }
                i13 = i19;
                c = ' ';
                f6rOkeW = f6rOkeW(i4, i5, truncateAt, i, i13, i6, Ads_i8, i11, charSequence3);
                truncateAt3 = truncateAt;
                CharSequence charSequence622 = charSequence3;
                Layout layout222 = f6rOkeW.UgSSdblux;
                if (Build.VERSION.SDK_INT < 35) {
                }
                v1iwRXBMq = this;
                i14 = i;
                truncateAt4 = truncateAt3;
                i15 = 2;
                int i2222 = f6rOkeW.HFMOOd6dn;
                if (i2 == i15) {
                }
                v1iwRXBMq.ul9uLJUM = f6rOkeW;
                v1iwRXBMq.f6rOkeW.wZgCypW.ezDzCv6(k9asaxlaz.f6rOkeW.f6rOkeW.whjgU(), (Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c), k9asaxlaz.whjgU());
                layout = v1iwRXBMq.ul9uLJUM.UgSSdblux;
                if (layout.getText() instanceof Spanned) {
                }
                lvvU5ceulArr = null;
                if (lvvU5ceulArr != null) {
                }
                charSequence4 = v1iwRXBMq.l844Z;
                if (charSequence4 instanceof Spanned) {
                }
                v1iwRXBMq.UgSSdblux = list;
            }
            Ads_i8 = i3;
            UI_i9 = (i20 >> 16) & 255;
            if (UI_i9 == 1) {
            }
            charSequence2 = charSequence;
            i11 = i3;
            if (i2 == i10) {
            }
            i13 = i19;
            c = ' ';
            f6rOkeW = f6rOkeW(i4, i5, truncateAt, i, i13, i6, Ads_i8, i11, charSequence3);
            truncateAt3 = truncateAt;
            CharSequence charSequence6222 = charSequence3;
            Layout layout2222 = f6rOkeW.UgSSdblux;
            if (Build.VERSION.SDK_INT < 35) {
            }
            v1iwRXBMq = this;
            i14 = i;
            truncateAt4 = truncateAt3;
            i15 = 2;
            int i22222 = f6rOkeW.HFMOOd6dn;
            if (i2 == i15) {
            }
            v1iwRXBMq.ul9uLJUM = f6rOkeW;
            v1iwRXBMq.f6rOkeW.wZgCypW.ezDzCv6(k9asaxlaz.f6rOkeW.f6rOkeW.whjgU(), (Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c), k9asaxlaz.whjgU());
            layout = v1iwRXBMq.ul9uLJUM.UgSSdblux;
            if (layout.getText() instanceof Spanned) {
            }
            lvvU5ceulArr = null;
            if (lvvU5ceulArr != null) {
            }
            charSequence4 = v1iwRXBMq.l844Z;
            if (charSequence4 instanceof Spanned) {
            }
            v1iwRXBMq.UgSSdblux = list;
        }
        i5 = i18;
        i6 = i3;
        i7 = (i20 >> 8) & 255;
        if (i7 != 1) {
        }
        Ads_i8 = i3;
        UI_i9 = (i20 >> 16) & 255;
        if (UI_i9 == 1) {
        }
        charSequence2 = charSequence;
        i11 = i3;
        if (i2 == i10) {
        }
        i13 = i19;
        c = ' ';
        f6rOkeW = f6rOkeW(i4, i5, truncateAt, i, i13, i6, Ads_i8, i11, charSequence3);
        truncateAt3 = truncateAt;
        CharSequence charSequence62222 = charSequence3;
        Layout layout22222 = f6rOkeW.UgSSdblux;
        if (Build.VERSION.SDK_INT < 35) {
        }
        v1iwRXBMq = this;
        i14 = i;
        truncateAt4 = truncateAt3;
        i15 = 2;
        int i222222 = f6rOkeW.HFMOOd6dn;
        if (i2 == i15) {
        }
        v1iwRXBMq.ul9uLJUM = f6rOkeW;
        v1iwRXBMq.f6rOkeW.wZgCypW.ezDzCv6(k9asaxlaz.f6rOkeW.f6rOkeW.whjgU(), (Float.floatToRawIntBits(v1iwRXBMq.whjgU()) & 4294967295L) | (Float.floatToRawIntBits(v1iwRXBMq.ul9uLJUM()) << c), k9asaxlaz.whjgU());
        layout = v1iwRXBMq.ul9uLJUM.UgSSdblux;
        if (layout.getText() instanceof Spanned) {
        }
        lvvU5ceulArr = null;
        if (lvvU5ceulArr != null) {
        }
        charSequence4 = v1iwRXBMq.l844Z;
        if (charSequence4 instanceof Spanned) {
        }
        v1iwRXBMq.UgSSdblux = list;
    }

    public final void HFMOOd6dn(aj7olK aj7olk, GzURhGOF gzURhGOF, float f, PjpjxCns pjpjxCns, YTBtfvRE4 yTBtfvRE4, AE05qdu aE05qdu, int i) {
        fyXc9 fyxc9 = this.f6rOkeW.wZgCypW;
        int i2 = fyxc9.ezDzCv6;
        float ul9uLJUM = ul9uLJUM();
        float whjgU = whjgU();
        fyxc9.ezDzCv6(gzURhGOF, (Float.floatToRawIntBits(whjgU) & 4294967295L) | (Float.floatToRawIntBits(ul9uLJUM) << 32), f);
        fyxc9.UgSSdblux(pjpjxCns);
        fyxc9.HFMOOd6dn(yTBtfvRE4);
        fyxc9.l844Z(aE05qdu);
        fyxc9.whjgU(i);
        l844Z(aj7olk);
        fyxc9.whjgU(i2);
    }

    public final void UgSSdblux(aj7olK aj7olk, long j, PjpjxCns pjpjxCns, YTBtfvRE4 yTBtfvRE4, AE05qdu aE05qdu, int i) {
        fyXc9 fyxc9 = this.f6rOkeW.wZgCypW;
        int i2 = fyxc9.ezDzCv6;
        fyxc9.ul9uLJUM(j);
        fyxc9.UgSSdblux(pjpjxCns);
        fyxc9.HFMOOd6dn(yTBtfvRE4);
        fyxc9.l844Z(aE05qdu);
        fyxc9.whjgU(i);
        l844Z(aj7olk);
        fyxc9.whjgU(i2);
    }

    /* JADX WARN: Type inference failed for: r12v17, types: [gce1NhEy] */
    public final long ezDzCv6(G47j96X g47j96X, int i, MLInfer_w0AmcI w0amci) {
        JNul2WDn ojgmufjti;
        int i2;
        int[] iArr;
        SegmentFinder wDcZsq;
        RectF wZgCypW = PoseTrack_uoUWWh.wZgCypW(g47j96X);
        int i3 = 0;
        boolean Ads_z = i != 0 && i == 1;
        final Graphics_CemLrv cemLrv = new Graphics_CemLrv(i3, w0amci);
        R6KShBp3 r6KShBp3 = this.ul9uLJUM;
        TextPaint textPaint = r6KShBp3.f6rOkeW;
        Layout layout = r6KShBp3.UgSSdblux;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            if (Ads_z) {
                wDcZsq = Axs8n.wDcZsq(new vStHWZVa(new AssetMgmt_rZXh6A5(layout.getText(), r6KShBp3.AAWjF6fH())));
            } else {
                Axs8n.udFZ2CUi();
                wDcZsq = Axs8n.wDcZsq(Axs8n.YjE2wtb2(layout.getText(), textPaint));
            }
            iArr = layout.getRangeForRect(wZgCypW, wDcZsq, new Layout.TextInclusionStrategy() { // from class: gce1NhEy
                @Override // android.text.Layout.TextInclusionStrategy
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) Graphics_CemLrv.this.invoke(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            Graphics_VfGLH9F ezDzCv6 = r6KShBp3.ezDzCv6();
            if (Ads_z) {
                ojgmufjti = new AssetMgmt_rZXh6A5(layout.getText(), r6KShBp3.AAWjF6fH());
            } else {
                CharSequence text = layout.getText();
                ojgmufjti = i4 >= 29 ? new oJGmuFJTI(text, textPaint) : new zCMLjNjn(text);
            }
            JNul2WDn jNul2WDn = ojgmufjti;
            int lineForVertical = layout.getLineForVertical((int) wZgCypW.top);
            if (wZgCypW.top <= r6KShBp3.l844Z(lineForVertical) || (lineForVertical = lineForVertical + 1) < r6KShBp3.HFMOOd6dn) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) wZgCypW.bottom);
                if (lineForVertical2 != 0 || wZgCypW.bottom >= r6KShBp3.HFMOOd6dn(0)) {
                    int QVd7WzeM = EffectDef_z3JbSK.QVd7WzeM(r6KShBp3, layout, ezDzCv6, i5, wZgCypW, jNul2WDn, cemLrv, true);
                    while (true) {
                        i2 = i5;
                        if (QVd7WzeM != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        QVd7WzeM = EffectDef_z3JbSK.QVd7WzeM(r6KShBp3, layout, ezDzCv6, i5, wZgCypW, jNul2WDn, cemLrv, true);
                    }
                    if (QVd7WzeM != -1) {
                        int i6 = lineForVertical2;
                        int QVd7WzeM2 = EffectDef_z3JbSK.QVd7WzeM(r6KShBp3, layout, ezDzCv6, i6, wZgCypW, jNul2WDn, cemLrv, false);
                        while (QVd7WzeM2 == -1 && i2 < i6) {
                            i6--;
                            QVd7WzeM2 = EffectDef_z3JbSK.QVd7WzeM(r6KShBp3, layout, ezDzCv6, i6, wZgCypW, jNul2WDn, cemLrv, false);
                        }
                        if (QVd7WzeM2 != -1) {
                            iArr = new int[]{jNul2WDn.ul9uLJUM(QVd7WzeM + 1), jNul2WDn.l844Z(QVd7WzeM2 - 1)};
                        }
                    }
                }
            }
            iArr = null;
        }
        return iArr == null ? daAp3zg.whjgU : PoseTrack_ATPsxy9L.HFMOOd6dn(iArr[0], iArr[1]);
    }

    public final R6KShBp3 f6rOkeW(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        BWQl4C bWQl4C;
        float ul9uLJUM = ul9uLJUM();
        tfQrfllm9 tfqrfllm9 = this.f6rOkeW;
        fyXc9 fyxc9 = tfqrfllm9.wZgCypW;
        int Ads_i8 = tfqrfllm9.rGxYDgGQl;
        T61qn4Pe t61qn4Pe = tfqrfllm9.VqSO4Lt;
        k9aSAXlAz k9asaxlaz = tfqrfllm9.AAWjF6fH;
        sNKrJYn5 snkrjyn5 = dI44fOT.f6rOkeW;
        ibdCmCv ibdcmcv = k9asaxlaz.ezDzCv6;
        return new R6KShBp3(charSequence, ul9uLJUM, fyxc9, i, truncateAt, Ads_i8, (ibdcmcv == null || (bWQl4C = ibdcmcv.whjgU) == null) ? false : bWQl4C.f6rOkeW, i3, i5, i6, i7, i4, i2, t61qn4Pe);
    }

    public final void l844Z(aj7olK aj7olk) {
        Canvas f6rOkeW = Graphics_Huh3c.f6rOkeW(aj7olk);
        R6KShBp3 r6KShBp3 = this.ul9uLJUM;
        if (r6KShBp3.ul9uLJUM) {
            f6rOkeW.save();
            f6rOkeW.clipRect(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ul9uLJUM(), whjgU());
        }
        int i = r6KShBp3.pCMOplmOO;
        if (f6rOkeW.getClipBounds(r6KShBp3.K9OlLG)) {
            if (i != 0) {
                f6rOkeW.translate(TimelineKeyframeEngine.ezDzCv6, i);
            }
            Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
            hlFwR.f6rOkeW = f6rOkeW;
            r6KShBp3.UgSSdblux.draw(hlFwR);
            if (i != 0) {
                f6rOkeW.translate(TimelineKeyframeEngine.ezDzCv6, (-1.0f) * i);
            }
        }
        if (r6KShBp3.ul9uLJUM) {
            f6rOkeW.restore();
        }
    }

    public final float ul9uLJUM() {
        return uj7tU9.pCMOplmOO(this.ezDzCv6);
    }

    public final float whjgU() {
        return this.ul9uLJUM.f6rOkeW();
    }
}
