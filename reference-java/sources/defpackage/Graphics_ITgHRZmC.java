package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes.dex */
public final class Graphics_ITgHRZmC implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean Ads_z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1) {
            return;
        }
        Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float wDcZsq = EffectDef_wUzRf.wDcZsq(layout, lineForOffset, paint) + EffectDef_wUzRf.YjE2wtb2(layout, lineForOffset, paint);
            if (wDcZsq == TimelineKeyframeEngine.ezDzCv6) {
                return;
            }
            canvas.getClass();
            canvas.translate(wDcZsq, TimelineKeyframeEngine.ezDzCv6);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean Ads_z) {
        return 0;
    }
}
