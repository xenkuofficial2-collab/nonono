package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Graphics_eneUEb2z9 extends ReplacementSpan {
    public final KiIzc AAWjF6fH;
    public TextPaint yzolvGg;
    public final Paint.FontMetricsInt ADIKda = new Paint.FontMetricsInt();
    public short QVd7WzeM = -1;
    public float ETXmI = 1.0f;

    public Graphics_eneUEb2z9(KiIzc kiIzc) {
        EffectDef_merbN6e.v1apS(kiIzc, "rasterizer cannot be null");
        this.AAWjF6fH = kiIzc;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.yzolvGg;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.yzolvGg = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.QVd7WzeM, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        nJkLoz.f6rOkeW().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        KiIzc kiIzc = this.AAWjF6fH;
        Graphics_hp hpVar = kiIzc.whjgU;
        Typeface typeface = (Typeface) hpVar.yzolvGg;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) hpVar.QVd7WzeM, kiIzc.f6rOkeW * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.ADIKda;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        KiIzc kiIzc = this.AAWjF6fH;
        this.ETXmI = abs / (kiIzc.whjgU().f6rOkeW(14) != 0 ? ((ByteBuffer) r8.ETXmI).getShort(r1 + r8.ADIKda) : (short) 0);
        OIAo3v5bP whjgU = kiIzc.whjgU();
        int f6rOkeW = whjgU.f6rOkeW(14);
        if (f6rOkeW != 0) {
            ((ByteBuffer) whjgU.ETXmI).getShort(f6rOkeW + whjgU.ADIKda);
        }
        short s = (short) ((kiIzc.whjgU().f6rOkeW(12) != 0 ? ((ByteBuffer) r5.ETXmI).getShort(r7 + r5.ADIKda) : (short) 0) * this.ETXmI);
        this.QVd7WzeM = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
