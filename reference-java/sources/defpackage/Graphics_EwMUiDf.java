package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class Graphics_EwMUiDf extends View {
    public final UI_dHa60aAs CGCJaHsiIM;
    public int DPcYq08IPM;
    public float GKq38MfC;
    public final float GNJJJSAf;
    public float IIZXRTC;
    public final jJktXBu KFWzVXZUa;
    public float PQeTSVc;
    public float TmbWSdE;
    public final Paint UHRdfFZU;
    public final float VjuiSz15;
    public float be1UVu8;
    public int c3kDDFvK3;
    public final DisplayMetrics gF9zmS4;
    public long hwGIq43;
    public boolean iAaOLnv;
    public long rebHBOT7M;
    public boolean sJLpDVHI;
    public float w0KhwPmH4;

    public Graphics_EwMUiDf(Context context, float f, UI_dHa60aAs dha60aas) {
        super(context);
        this.VjuiSz15 = f;
        this.GNJJJSAf = 100.0f;
        this.CGCJaHsiIM = dha60aas;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.gF9zmS4 = displayMetrics;
        Paint paint = new Paint(1);
        this.UHRdfFZU = paint;
        this.c3kDDFvK3 = Integer.MIN_VALUE;
        this.KFWzVXZUa = new jJktXBu(0, this);
        paint.setTextSize(TypedValue.applyDimension(2, 9.0f, displayMetrics));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.SANS_SERIF);
    }

    public final void CGCJaHsiIM(boolean Ads_z) {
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

    public final float GNJJJSAf() {
        float max = Math.max(1.0f, getWidth());
        float f = this.GNJJJSAf - this.VjuiSz15;
        DisplayMetrics displayMetrics = this.gF9zmS4;
        return f > 150.0f ? Math.max(KeyflawUiKit.UHRdfFZU(displayMetrics, 2.2f), max / 100.0f) : Math.max(KeyflawUiKit.UHRdfFZU(displayMetrics, 2.8f), max / 72.0f);
    }

    public final void UHRdfFZU(float f) {
        long nanoTime = System.nanoTime();
        float f2 = (nanoTime - this.hwGIq43) / 1.0E9f;
        if (f2 > 0.002f && f2 < 0.08f) {
            this.w0KhwPmH4 = (((f - this.PQeTSVc) / f2) * 0.55f) + (this.w0KhwPmH4 * 0.45f);
        } else if (f2 >= 0.08f) {
            this.w0KhwPmH4 = TimelineKeyframeEngine.ezDzCv6;
        }
        this.PQeTSVc = f;
        this.hwGIq43 = nanoTime;
        float max = Math.max(this.VjuiSz15, Math.min(this.GNJJJSAf, this.be1UVu8 - ((f - this.IIZXRTC) / GNJJJSAf())));
        if (Math.abs(max - this.GKq38MfC) > 0.001f) {
            this.GKq38MfC = max;
            invalidate();
            CGCJaHsiIM(false);
        }
    }

    public final void VjuiSz15(float f) {
        if (this.iAaOLnv) {
            this.iAaOLnv = false;
            this.TmbWSdE = TimelineKeyframeEngine.ezDzCv6;
            this.DPcYq08IPM++;
        }
        this.sJLpDVHI = true;
        this.IIZXRTC = f;
        this.PQeTSVc = f;
        this.hwGIq43 = System.nanoTime();
        this.w0KhwPmH4 = TimelineKeyframeEngine.ezDzCv6;
        this.be1UVu8 = this.GKq38MfC;
        UI_dHa60aAs dha60aas = this.CGCJaHsiIM;
        if (dha60aas != null) {
            ((jpn83nX) dha60aas.VjuiSz15).GNJJJSAf();
        }
    }

    public final void gF9zmS4(boolean Ads_z) {
        this.sJLpDVHI = false;
        long nanoTime = System.nanoTime() - this.hwGIq43;
        if (Ads_z && nanoTime < 90000000) {
            if (Math.abs(this.w0KhwPmH4) > KeyflawUiKit.UHRdfFZU(this.gF9zmS4, 110)) {
                this.TmbWSdE = Math.max(-420.0f, Math.min(420.0f, (-this.w0KhwPmH4) / GNJJJSAf()));
                this.iAaOLnv = true;
                this.DPcYq08IPM++;
                this.rebHBOT7M = System.nanoTime();
                postDelayed(this.KFWzVXZUa, 12L);
                return;
            }
        }
        float max = Math.max(this.VjuiSz15, Math.min(this.GNJJJSAf, SpeIa36AK.DPcYq08IPM(this.GKq38MfC)));
        if (Math.abs(max - this.GKq38MfC) > 0.001f) {
            this.GKq38MfC = max;
            invalidate();
        }
        CGCJaHsiIM(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        float f = width * 0.5f;
        float GNJJJSAf = GNJJJSAf();
        float f2 = 3;
        float UHRdfFZU = height - KeyflawUiKit.UHRdfFZU(this.gF9zmS4, f2);
        int floor = (int) Math.floor(this.VjuiSz15);
        int ceil = (int) Math.ceil(this.GNJJJSAf);
        float f3 = this.GNJJJSAf - this.VjuiSz15;
        int i2 = f3 > 150.0f ? 5 : 2;
        int i3 = f3 > 150.0f ? 25 : 10;
        float f4 = (0.55f * width) / GNJJJSAf;
        float f5 = i2;
        int max = Math.max(floor, ((int) Math.floor((this.GKq38MfC - f4) / f5)) * i2);
        int min = Math.min(ceil, ((int) Math.ceil((this.GKq38MfC + f4) / f5)) * i2);
        while (max <= min) {
            float f6 = ((max - this.GKq38MfC) * GNJJJSAf) + f;
            if (TimelineKeyframeEngine.ezDzCv6 > f6 || f6 > width) {
                i = i2;
            } else {
                boolean Ads_z = max % i3 == 0;
                float UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(this.gF9zmS4, Ads_z ? 8 : 5);
                this.UHRdfFZU.setStrokeWidth(KeyflawUiKit.UHRdfFZU(this.gF9zmS4, Ads_z ? 1.2f : 1.0f));
                this.UHRdfFZU.setColor(Ads_z ? -8683380 : -12697270);
                float UI_f7 = UHRdfFZU - UHRdfFZU2;
                float f8 = UHRdfFZU;
                i = i2;
                canvas.drawLine(f6, UI_f7, f6, f8, this.UHRdfFZU);
                UHRdfFZU = f8;
                if (Ads_z) {
                    this.UHRdfFZU.setColor(-6380884);
                    canvas.drawText(String.valueOf(max), f6, UI_f7 - KeyflawUiKit.UHRdfFZU(this.gF9zmS4, f2), this.UHRdfFZU);
                }
            }
            max += i;
            i2 = i;
        }
        this.UHRdfFZU.setColor(KeyflawUiKit.CGCJaHsiIM);
        float Ads_f9 = 2;
        this.UHRdfFZU.setStrokeWidth(KeyflawUiKit.UHRdfFZU(this.gF9zmS4, Ads_f9));
        canvas.drawLine(f, KeyflawUiKit.UHRdfFZU(this.gF9zmS4, Ads_f9), f, UHRdfFZU, this.UHRdfFZU);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Graphics_YRGtOdXc.GKq38MfC(this, true);
            VjuiSz15(motionEvent.getRawX());
            return true;
        }
        if (actionMasked == 1) {
            Graphics_YRGtOdXc.GKq38MfC(this, false);
            gF9zmS4(true);
            return true;
        }
        if (actionMasked == 2) {
            Graphics_YRGtOdXc.GKq38MfC(this, true);
            UHRdfFZU(motionEvent.getRawX());
            return true;
        }
        if (actionMasked != 3) {
            return super.onTouchEvent(motionEvent);
        }
        Graphics_YRGtOdXc.GKq38MfC(this, false);
        gF9zmS4(false);
        return true;
    }
}
