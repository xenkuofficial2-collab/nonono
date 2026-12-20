package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes.dex */
public final class M7UyO extends CharacterStyle {
    public final boolean f6rOkeW;
    public final boolean whjgU;

    public M7UyO(boolean Ads_z, boolean z2) {
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f6rOkeW);
        textPaint.setStrikeThruText(this.whjgU);
    }
}
