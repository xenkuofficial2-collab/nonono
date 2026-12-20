package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Graphics_aGCuBZvHG {
    public int ezDzCv6;
    public final PdfDocument f6rOkeW;
    public float ul9uLJUM;
    public PdfDocument.Page whjgU;
    public final TextPaint l844Z = pCMOplmOO(this, 10.0f, 14);
    public final TextPaint UgSSdblux = pCMOplmOO(this, 8.5f, 10);
    public final TextPaint HFMOOd6dn = pCMOplmOO(this, 7.5f, 6);
    public final Paint pCMOplmOO = new Paint();

    public Graphics_aGCuBZvHG(PdfDocument pdfDocument) {
        this.f6rOkeW = pdfDocument;
    }

    public static SpannableStringBuilder ADIKda(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList Nz1TwXGk = Timeline_xc1.Nz1TwXGk(str);
        int size = Nz1TwXGk.size();
        int i = 0;
        while (i < size) {
            Object obj = Nz1TwXGk.get(i);
            i++;
            Wwof9 wwof9 = (Wwof9) obj;
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) wwof9.f6rOkeW);
            if (wwof9.whjgU) {
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
            }
            if (wwof9.ezDzCv6) {
                spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new BackgroundColorSpan(-1381654), length, spannableStringBuilder.length(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public static StaticLayout UgSSdblux(CharSequence charSequence, TextPaint textPaint, int i) {
        int length = charSequence.length();
        if (i < 1) {
            i = 1;
        }
        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, length, textPaint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(TimelineKeyframeEngine.ezDzCv6, 1.15f).setIncludePad(false).build();
        build.getClass();
        return build;
    }

    public static TextPaint pCMOplmOO(Graphics_aGCuBZvHG agcubzvhg, float f, int i) {
        int i2 = (i & 2) != 0 ? 0 : 1;
        boolean Ads_z = (i & 4) == 0;
        int i3 = (i & 8) != 0 ? -15066598 : -9737365;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f);
        textPaint.setColor(i3);
        textPaint.setTypeface(Typeface.create(Ads_z ? Typeface.MONOSPACE : Typeface.SANS_SERIF, i2));
        return textPaint;
    }

    public final void HFMOOd6dn() {
        ezDzCv6();
        this.ezDzCv6++;
        this.whjgU = this.f6rOkeW.startPage(new PdfDocument.PageInfo.Builder(595, 842, this.ezDzCv6).create());
        this.ul9uLJUM = 48.0f;
    }

    public final void ezDzCv6() {
        PdfDocument.Page page = this.whjgU;
        if (page != null) {
            page.getCanvas().drawText(lwH0w.pCMOplmOO(this.ezDzCv6, "Keyflow plugin guide · "), 48.0f, 818.0f, this.HFMOOd6dn);
            this.f6rOkeW.finishPage(page);
        }
        this.whjgU = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    public final void f6rOkeW(wSFoeOw wsfoeow, wSFoeOw wsfoeow2) {
        ?? arrayList;
        Paint paint;
        wsfoeow.getClass();
        Throwable th = null;
        float f = 10.0f;
        if (wsfoeow instanceof T0n9RW) {
            T0n9RW t0n9RW = (T0n9RW) wsfoeow;
            int i = t0n9RW.f6rOkeW;
            DataModel_yluye yluyeVar = i != 1 ? i != 2 ? new DataModel_yluye(Float.valueOf(11.5f), Float.valueOf(10.0f)) : new DataModel_yluye(Float.valueOf(14.0f), Float.valueOf(16.0f)) : new DataModel_yluye(Float.valueOf(20.0f), Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
            float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
            float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
            StaticLayout UgSSdblux = UgSSdblux(ADIKda(t0n9RW.whjgU), pCMOplmOO(this, floatValue, 12), 499);
            l844Z(UgSSdblux.getHeight() + floatValue2 + (wsfoeow2 != null ? 40.0f : 0.0f));
            float f2 = this.ul9uLJUM;
            if (f2 > 48.0f) {
                this.ul9uLJUM = f2 + floatValue2;
            }
            ul9uLJUM(UgSSdblux, 48.0f, TimelineKeyframeEngine.ezDzCv6, null);
            this.ul9uLJUM += 6.0f;
            return;
        }
        boolean Ads_z = wsfoeow instanceof Cf3ADRwD3;
        TextPaint textPaint = this.l844Z;
        if (Ads_z) {
            ul9uLJUM(UgSSdblux(ADIKda(((Cf3ADRwD3) wsfoeow).f6rOkeW), textPaint, 499), 48.0f, TimelineKeyframeEngine.ezDzCv6, null);
            this.ul9uLJUM += 7.0f;
            return;
        }
        int i2 = 0;
        if (wsfoeow instanceof KfXd1l) {
            StaticLayout UgSSdblux2 = UgSSdblux(ADIKda(((KfXd1l) wsfoeow).f6rOkeW), textPaint, 487);
            l844Z(UgSSdblux2.getLineBottom(0));
            whjgU().drawText("•", 50.0f, this.ul9uLJUM - textPaint.ascent(), textPaint);
            ul9uLJUM(UgSSdblux2, 60.0f, TimelineKeyframeEngine.ezDzCv6, null);
            this.ul9uLJUM += wsfoeow2 instanceof KfXd1l ? 3.0f : 8.0f;
            return;
        }
        int i3 = -855310;
        if (wsfoeow instanceof B0TCGg) {
            ul9uLJUM(UgSSdblux(((B0TCGg) wsfoeow).f6rOkeW, this.UgSSdblux, 487), 54.0f, 6.0f, -855310);
            this.ul9uLJUM += 9.0f;
            return;
        }
        if (!(wsfoeow instanceof JNnRIy1w)) {
            Analytics_hLre3N.ADIKda();
            return;
        }
        JNnRIy1w jNnRIy1w = (JNnRIy1w) wsfoeow;
        List list = jNnRIy1w.f6rOkeW;
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(list);
        List list2 = jNnRIy1w.whjgU;
        Iterator it = BVWVeKmIb.UwABhz(list2, LjzdkTaiR).iterator();
        if (!it.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return;
        }
        int size = ((List) it.next()).size();
        while (it.hasNext()) {
            int size2 = ((List) it.next()).size();
            if (size < size2) {
                size = size2;
            }
        }
        if (size == 2) {
            arrayList = oq9Xze3p.w1oFEcp8(Float.valueOf(169.66f), Float.valueOf(329.34003f));
        } else {
            arrayList = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(Float.valueOf(499.0f / size));
            }
        }
        TextPaint pCMOplmOO = pCMOplmOO(this, 9.0f, 12);
        TextPaint pCMOplmOO2 = pCMOplmOO(this, 9.0f, 14);
        ArrayList UwABhz = BVWVeKmIb.UwABhz(list2, Timeline_xc1.LjzdkTaiR(list));
        int size3 = UwABhz.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size3) {
            Object obj = UwABhz.get(i6);
            i6++;
            int i7 = i5 + 1;
            if (i5 < 0) {
                Throwable th2 = th;
                oq9Xze3p.Je7HgT();
                throw th2;
            }
            List list3 = (List) obj;
            Throwable th3 = th;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int Ads_i8 = i2;
            for (Object obj2 : arrayList) {
                int UI_i9 = Ads_i8 + 1;
                if (Ads_i8 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw th3;
                }
                float f3 = f;
                arrayList2.add(UgSSdblux(ADIKda((String) ((Ads_i8 < 0 || Ads_i8 >= list3.size()) ? "" : list3.get(Ads_i8))), i5 == 0 ? pCMOplmOO : pCMOplmOO2, (int) (((Number) obj2).floatValue() - 8.0f)));
                Ads_i8 = UI_i9;
                f = f3;
            }
            float f4 = f;
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            int height = ((StaticLayout) it2.next()).getHeight();
            while (it2.hasNext()) {
                int height2 = ((StaticLayout) it2.next()).getHeight();
                if (height < height2) {
                    height = height2;
                }
            }
            float f5 = height + 8.0f;
            l844Z(f5);
            Canvas whjgU = whjgU();
            Paint paint2 = this.pCMOplmOO;
            if (i5 == 0) {
                paint2.setColor(i3);
                float f6 = this.ul9uLJUM;
                whjgU.drawRect(48.0f, f6, 547.0f, f6 + f5, paint2);
                paint = paint2;
            } else {
                paint = paint2;
            }
            int size4 = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            float UI_f7 = 48.0f;
            while (i10 < size4) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                int i12 = i11 + 1;
                if (i11 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw th3;
                }
                whjgU.save();
                whjgU.translate(UI_f7 + 4.0f, this.ul9uLJUM + 4.0f);
                ((StaticLayout) obj3).draw(whjgU);
                whjgU.restore();
                UI_f7 += ((Number) arrayList.get(i11)).floatValue();
                UwABhz = UwABhz;
                i11 = i12;
                size3 = size3;
                pCMOplmOO2 = pCMOplmOO2;
            }
            ArrayList arrayList3 = UwABhz;
            this.ul9uLJUM += f5;
            paint.setColor(-3092272);
            float f8 = this.ul9uLJUM;
            whjgU.drawRect(48.0f, f8 - 0.5f, 547.0f, f8, paint);
            UwABhz = arrayList3;
            i5 = i7;
            th = th3;
            f = f4;
            size3 = size3;
            i3 = -855310;
            i2 = 0;
        }
        this.ul9uLJUM += f;
    }

    public final void l844Z(float f) {
        if (this.whjgU == null || this.ul9uLJUM + f > 794.0f) {
            HFMOOd6dn();
        }
    }

    public final void ul9uLJUM(StaticLayout staticLayout, float f, float f2, Integer num) {
        int i;
        int i2 = 0;
        while (i2 < staticLayout.getLineCount()) {
            int lineTop = staticLayout.getLineTop(i2);
            float f3 = 2.0f * f2;
            l844Z((staticLayout.getLineBottom(i2) - lineTop) + f3);
            while (true) {
                i = i2 + 1;
                if (i >= staticLayout.getLineCount() || this.ul9uLJUM + f3 + (staticLayout.getLineBottom(i) - lineTop) > 794.0f) {
                    break;
                } else {
                    i2 = i;
                }
            }
            float lineBottom = staticLayout.getLineBottom(i2) - lineTop;
            Canvas whjgU = whjgU();
            if (num != null) {
                int intValue = num.intValue();
                Paint paint = this.pCMOplmOO;
                paint.setColor(intValue);
                whjgU.drawRect(f - f2, this.ul9uLJUM, staticLayout.getWidth() + f + f2, this.ul9uLJUM + lineBottom + f3, paint);
            }
            whjgU.save();
            float f4 = lineTop;
            whjgU.translate(f, (this.ul9uLJUM + f2) - f4);
            whjgU.clipRect(TimelineKeyframeEngine.ezDzCv6, f4, staticLayout.getWidth(), f4 + lineBottom);
            staticLayout.draw(whjgU);
            whjgU.restore();
            this.ul9uLJUM = lineBottom + f3 + this.ul9uLJUM;
            i2 = i;
        }
    }

    public final Canvas whjgU() {
        if (this.whjgU == null) {
            HFMOOd6dn();
        }
        PdfDocument.Page page = this.whjgU;
        page.getClass();
        Canvas canvas = page.getCanvas();
        canvas.getClass();
        return canvas;
    }
}
