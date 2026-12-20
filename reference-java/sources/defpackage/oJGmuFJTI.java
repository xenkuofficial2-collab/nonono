package defpackage;

import android.text.TextPaint;

/* loaded from: classes.dex */
public final class oJGmuFJTI extends EffectDef_wUzRf {
    public final TextPaint JDp16;
    public final CharSequence wDcZsq;

    public oJGmuFJTI(CharSequence charSequence, TextPaint textPaint) {
        this.wDcZsq = charSequence;
        this.JDp16 = textPaint;
    }

    @Override // defpackage.EffectDef_wUzRf
    public final int EdgpIq(int i) {
        int textRunCursor;
        CharSequence charSequence = this.wDcZsq;
        textRunCursor = this.JDp16.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        return textRunCursor;
    }

    @Override // defpackage.EffectDef_wUzRf
    public final int NypfFTf(int i) {
        int textRunCursor;
        CharSequence charSequence = this.wDcZsq;
        textRunCursor = this.JDp16.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        return textRunCursor;
    }
}
