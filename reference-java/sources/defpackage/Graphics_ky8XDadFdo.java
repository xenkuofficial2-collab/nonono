package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.View;
import com.alluka.keyflawx.ui.KeyflawUiKit;

/* loaded from: classes3.dex */
public final class Graphics_ky8XDadFdo extends View {
    public final DisplayMetrics CGCJaHsiIM;
    public boolean GKq38MfC;
    public final Paint GNJJJSAf;
    public boolean UHRdfFZU;
    public final /* synthetic */ int VjuiSz15 = 1;
    public int gF9zmS4;

    public Graphics_ky8XDadFdo(Context context, EjG2QWvA ejG2QWvA) {
        super(context);
        this.GNJJJSAf = new Paint(1);
        this.CGCJaHsiIM = context.getResources().getDisplayMetrics();
        this.gF9zmS4 = -16777216;
        setOnClickListener(new UI_qouyht6jQG(0, ejG2QWvA));
    }

    public void VjuiSz15(boolean Ads_z, int i, boolean z2) {
        int i2 = i | (-16777216);
        if (this.UHRdfFZU == Ads_z && this.gF9zmS4 == i2 && this.GKq38MfC == z2) {
            return;
        }
        this.UHRdfFZU = Ads_z;
        this.gF9zmS4 = i2;
        this.GKq38MfC = z2;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.VjuiSz15) {
            case 0:
                float width = getWidth();
                float height = getHeight();
                if (width > TimelineKeyframeEngine.ezDzCv6 && height > TimelineKeyframeEngine.ezDzCv6) {
                    float f = 6;
                    DisplayMetrics displayMetrics = this.CGCJaHsiIM;
                    float UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, f);
                    float UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
                    RectF rectF = new RectF(UHRdfFZU2, UHRdfFZU2, width - UHRdfFZU2, height - UHRdfFZU2);
                    Paint paint = this.GNJJJSAf;
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(this.UHRdfFZU ? this.gF9zmS4 : -15066079);
                    canvas.drawRoundRect(rectF, UHRdfFZU, UHRdfFZU, paint);
                    if (!this.UHRdfFZU) {
                        paint.setColor(-4703429);
                        paint.setStrokeWidth(KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f));
                        float UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(displayMetrics, f);
                        canvas.drawLine(width - UHRdfFZU3, UHRdfFZU3, UHRdfFZU3, height - UHRdfFZU3, paint);
                    }
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(KeyflawUiKit.UHRdfFZU(displayMetrics, 1.0f));
                    paint.setColor(-12960443);
                    canvas.drawRoundRect(rectF, UHRdfFZU, UHRdfFZU, paint);
                    break;
                }
                break;
            default:
                float width2 = getWidth();
                float height2 = getHeight();
                if (width2 > TimelineKeyframeEngine.ezDzCv6 && height2 > TimelineKeyframeEngine.ezDzCv6) {
                    float f2 = width2 * 0.5f;
                    float f3 = height2 * 0.5f;
                    float min = Math.min(f2, f3);
                    DisplayMetrics displayMetrics2 = this.CGCJaHsiIM;
                    float UHRdfFZU4 = min - KeyflawUiKit.UHRdfFZU(displayMetrics2, 1.5f);
                    Paint paint2 = this.GNJJJSAf;
                    paint2.setStyle(Paint.Style.FILL);
                    int i = this.gF9zmS4;
                    paint2.setColor(i);
                    paint2.setAlpha(this.UHRdfFZU ? 255 : 95);
                    canvas.drawCircle(f2, f3, this.GKq38MfC ? UHRdfFZU4 * 0.78f : UHRdfFZU4, paint2);
                    if ((i & 16777215) == 1118481) {
                        paint2.setStyle(Paint.Style.STROKE);
                        paint2.setStrokeWidth(KeyflawUiKit.UHRdfFZU(displayMetrics2, 1));
                        paint2.setColor(this.UHRdfFZU ? -11775909 : -13947597);
                        canvas.drawCircle(f2, f3, this.GKq38MfC ? 0.78f * UHRdfFZU4 : UHRdfFZU4, paint2);
                    }
                    if (this.GKq38MfC) {
                        paint2.setStyle(Paint.Style.STROKE);
                        paint2.setStrokeWidth(KeyflawUiKit.UHRdfFZU(displayMetrics2, 1.8f));
                        paint2.setColor(-1);
                        canvas.drawCircle(f2, f3, UHRdfFZU4, paint2);
                        break;
                    }
                }
                break;
        }
    }

    public Graphics_ky8XDadFdo(Context context, int i, cDUMntD6 cdumntd6) {
        super(context);
        this.GNJJJSAf = new Paint(1);
        this.CGCJaHsiIM = context.getResources().getDisplayMetrics();
        this.gF9zmS4 = (-16777216) | i;
        setOnClickListener(cdumntd6);
    }
}
