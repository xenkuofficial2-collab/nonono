package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class Graphics_LITJpOdG extends View {
    public final UI_dHa60aAs CGCJaHsiIM;
    public float GKq38MfC;
    public final float GNJJJSAf;
    public final Paint UHRdfFZU;
    public final float VjuiSz15;
    public int c3kDDFvK3;
    public final DisplayMetrics gF9zmS4;
    public boolean sJLpDVHI;

    public Graphics_LITJpOdG(Context context, float f, UI_dHa60aAs dha60aas) {
        super(context);
        this.VjuiSz15 = f;
        this.GNJJJSAf = 100.0f;
        this.CGCJaHsiIM = dha60aas;
        this.gF9zmS4 = context.getResources().getDisplayMetrics();
        this.UHRdfFZU = new Paint(1);
        this.c3kDDFvK3 = Integer.MIN_VALUE;
    }

    public final float GNJJJSAf(float f) {
        float UHRdfFZU = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, 6);
        return Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, (f - UHRdfFZU) / Math.max(1.0f, getWidth() - (2.0f * UHRdfFZU))));
    }

    public final void VjuiSz15(boolean Ads_z) {
        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(Math.max(this.VjuiSz15, Math.min(this.GNJJJSAf, this.GKq38MfC)));
        if (Ads_z || DPcYq08IPM != this.c3kDDFvK3) {
            this.c3kDDFvK3 = DPcYq08IPM;
            UI_dHa60aAs dha60aas = this.CGCJaHsiIM;
            if (dha60aas != null) {
                float f = DPcYq08IPM;
                UI_swEDpL89Om swedpl89om = (UI_swEDpL89Om) dha60aas.GNJJJSAf;
                swedpl89om.GKq38MfC = f;
                swedpl89om.UHRdfFZU.setText(String.format(Locale.US, "%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(SpeIa36AK.DPcYq08IPM(f)), swedpl89om.gF9zmS4}, 2)));
                ((jpn83nX) dha60aas.VjuiSz15).VjuiSz15(f);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        float f = 6;
        float UHRdfFZU = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, f);
        float UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, f);
        float f2 = height * 0.5f;
        float f3 = width - UHRdfFZU;
        float f4 = this.GKq38MfC;
        float f5 = this.VjuiSz15;
        float f6 = f3 - UHRdfFZU;
        float max = (((f4 - f5) / Math.max(1.0f, this.GNJJJSAf - f5)) * f6) + UHRdfFZU;
        Paint paint = this.UHRdfFZU;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.UHRdfFZU.setColor(-13815752);
        float UI_f7 = UHRdfFZU2 * 0.5f;
        float f8 = f2 - UI_f7;
        float Ads_f9 = f2 + UI_f7;
        canvas.drawRoundRect(new RectF(UHRdfFZU, f8, f3, Ads_f9), UI_f7, UI_f7, this.UHRdfFZU);
        float f10 = this.VjuiSz15;
        if (f10 < TimelineKeyframeEngine.ezDzCv6) {
            float f11 = this.GNJJJSAf;
            if (f11 > TimelineKeyframeEngine.ezDzCv6) {
                UHRdfFZU += ((-f10) / (f11 - f10)) * f6;
            }
        }
        float min = Math.min(UHRdfFZU, max);
        float max2 = Math.max(UHRdfFZU, max);
        if (max2 > min + 1.0f) {
            RectF rectF = new RectF(min, f8, max2, Ads_f9);
            this.UHRdfFZU.setColor(KeyflawUiKit.VjuiSz15);
            canvas.drawRoundRect(rectF, UI_f7, UI_f7, this.UHRdfFZU);
            if (ThemeColorManager.wMfnL4Ss()) {
                this.UHRdfFZU.setStyle(Paint.Style.STROKE);
                this.UHRdfFZU.setStrokeWidth(Math.max(1.0f, TypedValue.applyDimension(1, 1.0f, this.gF9zmS4)));
                this.UHRdfFZU.setColor(-1);
                canvas.drawRoundRect(rectF, UI_f7, UI_f7, this.UHRdfFZU);
                this.UHRdfFZU.setStyle(style);
            }
        }
        float UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, 4);
        float UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, 16);
        this.UHRdfFZU.setColor(KeyflawUiKit.CGCJaHsiIM);
        float f12 = UHRdfFZU3 * 0.5f;
        float f13 = UHRdfFZU4 * 0.5f;
        canvas.drawRoundRect(new RectF(max - f12, f2 - f13, max + f12, f2 + f13), f12, f12, this.UHRdfFZU);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = this.GNJJJSAf;
        float f2 = this.VjuiSz15;
        if (actionMasked == 0) {
            this.sJLpDVHI = true;
            Graphics_YRGtOdXc.GKq38MfC(this, true);
            UI_dHa60aAs dha60aas = this.CGCJaHsiIM;
            if (dha60aas != null) {
                ((jpn83nX) dha60aas.VjuiSz15).GNJJJSAf();
            }
            this.GKq38MfC = Math.max(f2, Math.min(f, ((f - f2) * GNJJJSAf(motionEvent.getX())) + f2));
            invalidate();
            VjuiSz15(false);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                Graphics_YRGtOdXc.GKq38MfC(this, true);
                float GNJJJSAf = ((f - f2) * GNJJJSAf(motionEvent.getX())) + f2;
                if (Math.abs(GNJJJSAf - this.GKq38MfC) > 0.001f) {
                    this.GKq38MfC = Math.max(f2, Math.min(f, GNJJJSAf));
                    invalidate();
                    VjuiSz15(false);
                }
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        this.sJLpDVHI = false;
        Graphics_YRGtOdXc.GKq38MfC(this, false);
        float max = Math.max(f2, Math.min(f, SpeIa36AK.DPcYq08IPM(this.GKq38MfC)));
        if (Math.abs(max - this.GKq38MfC) > 0.001f) {
            this.GKq38MfC = max;
            invalidate();
        }
        VjuiSz15(true);
        return true;
    }
}
