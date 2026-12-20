package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;

/* loaded from: classes3.dex */
public final class Graphics_uZ2p6y15w extends View {
    public boolean CGCJaHsiIM;
    public long GKq38MfC;
    public final DisplayMetrics GNJJJSAf;
    public float UHRdfFZU;
    public final Paint VjuiSz15;
    public EjG2QWvA c3kDDFvK3;
    public float gF9zmS4;
    public final UI_LNEFTzcq1G sJLpDVHI;

    public Graphics_uZ2p6y15w(Context context) {
        super(context);
        this.VjuiSz15 = new Paint(1);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.GNJJJSAf = displayMetrics;
        this.GKq38MfC = -1L;
        this.sJLpDVHI = new UI_LNEFTzcq1G(2, this);
        setLayoutParams(new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 52), KeyflawUiKit.UHRdfFZU(displayMetrics, 32)));
        setOnClickListener(new UI_qouyht6jQG(1, this));
    }

    public final void VjuiSz15(boolean Ads_z) {
        if (this.CGCJaHsiIM != Ads_z) {
            this.CGCJaHsiIM = Ads_z;
            if (getWidth() <= 0 || getParent() == null) {
                this.gF9zmS4 = Ads_z ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                this.GKq38MfC = -1L;
                invalidate();
            } else {
                this.UHRdfFZU = this.gF9zmS4;
                this.GKq38MfC = System.nanoTime();
                invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00db  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        boolean Ads_z;
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        if (this.GKq38MfC >= 0) {
            long nanoTime = System.nanoTime() - this.GKq38MfC;
            float f = this.CGCJaHsiIM ? 1.0f : 0.0f;
            if (nanoTime < 140000000) {
                float max = 1.0f - Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, nanoTime / 1.4E8f));
                float f2 = this.UHRdfFZU;
                this.gF9zmS4 = ((f - f2) * (1.0f - (max * max))) + f2;
                Ads_z = true;
                float UHRdfFZU = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 2.0f);
                float f3 = UHRdfFZU * 0.5f;
                RectF rectF = new RectF(f3, f3, width - f3, height - f3);
                float height2 = rectF.height() * 0.5f;
                Paint paint = this.VjuiSz15;
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                this.VjuiSz15.setColor(Graphics_YRGtOdXc.GNJJJSAf(-14144975, KeyflawUiKit.VjuiSz15, this.gF9zmS4));
                canvas.drawRoundRect(rectF, height2, height2, this.VjuiSz15);
                if (!ThemeColorManager.wMfnL4Ss()) {
                    int GNJJJSAf = Graphics_YRGtOdXc.GNJJJSAf(-8552307, -1, this.gF9zmS4);
                    float UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 2.0f - this.gF9zmS4);
                    float f4 = UHRdfFZU2 * 0.5f;
                    RectF rectF2 = new RectF(f4, f4, width - f4, height - f4);
                    float height3 = rectF2.height() * 0.5f;
                    this.VjuiSz15.setStyle(Paint.Style.STROKE);
                    this.VjuiSz15.setStrokeWidth(Math.max(1.0f, UHRdfFZU2));
                    this.VjuiSz15.setColor(GNJJJSAf);
                    canvas.drawRoundRect(rectF2, height3, height3, this.VjuiSz15);
                } else if (this.gF9zmS4 < 0.99f) {
                    int GNJJJSAf2 = Graphics_YRGtOdXc.GNJJJSAf(-8552307, ThemeColorManager.f7PKgqLlb0(KeyflawUiKit.VjuiSz15, 0), this.gF9zmS4);
                    this.VjuiSz15.setStyle(Paint.Style.STROKE);
                    this.VjuiSz15.setStrokeWidth(UHRdfFZU);
                    this.VjuiSz15.setColor(GNJJJSAf2);
                    canvas.drawRoundRect(rectF, height2, height2, this.VjuiSz15);
                }
                float UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 8.0f);
                float f5 = this.gF9zmS4;
                float f6 = height * 0.5f;
                this.VjuiSz15.setStyle(style);
                this.VjuiSz15.setColor(Graphics_YRGtOdXc.GNJJJSAf(-7104860, KeyflawUiKit.UHRdfFZU, this.gF9zmS4));
                canvas.drawCircle((((width - f6) - f6) * f5) + f6, f6, ((KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 12.0f) - UHRdfFZU3) * f5) + UHRdfFZU3, this.VjuiSz15);
                if (Ads_z) {
                    return;
                }
                postDelayed(this.sJLpDVHI, 12L);
                return;
            }
            this.gF9zmS4 = f;
            this.GKq38MfC = -1L;
        }
        Ads_z = false;
        float UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 2.0f);
        float f32 = UHRdfFZU4 * 0.5f;
        RectF rectF3 = new RectF(f32, f32, width - f32, height - f32);
        float height22 = rectF3.height() * 0.5f;
        Paint paint2 = this.VjuiSz15;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.VjuiSz15.setColor(Graphics_YRGtOdXc.GNJJJSAf(-14144975, KeyflawUiKit.VjuiSz15, this.gF9zmS4));
        canvas.drawRoundRect(rectF3, height22, height22, this.VjuiSz15);
        if (!ThemeColorManager.wMfnL4Ss()) {
        }
        float UHRdfFZU32 = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 8.0f);
        float f52 = this.gF9zmS4;
        float f62 = height * 0.5f;
        this.VjuiSz15.setStyle(style2);
        this.VjuiSz15.setColor(Graphics_YRGtOdXc.GNJJJSAf(-7104860, KeyflawUiKit.UHRdfFZU, this.gF9zmS4));
        canvas.drawCircle((((width - f62) - f62) * f52) + f62, f62, ((KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, 12.0f) - UHRdfFZU32) * f52) + UHRdfFZU32, this.VjuiSz15);
        if (Ads_z) {
        }
    }
}
