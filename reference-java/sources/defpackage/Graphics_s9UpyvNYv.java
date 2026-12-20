package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.DisplayMetrics;
import android.view.View;
import com.alluka.keyflawx.ui.KeyflawUiKit;

/* loaded from: classes3.dex */
public final class Graphics_s9UpyvNYv extends View {
    public final int[] CGCJaHsiIM;
    public boolean GKq38MfC;
    public final DisplayMetrics GNJJJSAf;
    public float IIZXRTC;
    public int UHRdfFZU;
    public final Paint VjuiSz15;
    public SweepGradient c3kDDFvK3;
    public boolean gF9zmS4;
    public float sJLpDVHI;

    public Graphics_s9UpyvNYv(Context context, gTKrYiORc gtkryiorc) {
        super(context);
        this.VjuiSz15 = new Paint(1);
        this.GNJJJSAf = context.getResources().getDisplayMetrics();
        this.CGCJaHsiIM = new int[]{-50384, -13312, -13318311, -16087809, -5287202, -50384};
        this.UHRdfFZU = -16777216;
        this.sJLpDVHI = -1.0f;
        this.IIZXRTC = -1.0f;
        setOnClickListener(gtkryiorc);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        float f = width * 0.5f;
        float f2 = 0.5f * height;
        float min = Math.min(f, f2);
        DisplayMetrics displayMetrics = this.GNJJJSAf;
        float UHRdfFZU = min - KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
        if (this.c3kDDFvK3 == null || width != this.sJLpDVHI || height != this.IIZXRTC) {
            this.c3kDDFvK3 = new SweepGradient(f, f2, this.CGCJaHsiIM, (float[]) null);
            this.sJLpDVHI = width;
            this.IIZXRTC = height;
        }
        Paint paint = this.VjuiSz15;
        paint.setShader(this.c3kDDFvK3);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAlpha(this.gF9zmS4 ? 255 : 95);
        canvas.drawCircle(f, f2, UHRdfFZU, paint);
        paint.setShader(null);
        paint.setStyle(style);
        paint.setColor(this.gF9zmS4 ? this.UHRdfFZU : -14144976);
        canvas.drawCircle(f, f2, 0.56f * UHRdfFZU, paint);
        if (this.GKq38MfC) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(KeyflawUiKit.UHRdfFZU(displayMetrics, 1.6f));
            paint.setColor(-1);
            canvas.drawCircle(f, f2, UHRdfFZU, paint);
        }
    }
}
