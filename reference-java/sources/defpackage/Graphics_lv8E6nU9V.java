package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes3.dex */
public final class Graphics_lv8E6nU9V extends View {
    public final Paint CGCJaHsiIM;
    public final RectF GKq38MfC;
    public final float GNJJJSAf;
    public final Rect UHRdfFZU;
    public final Bitmap VjuiSz15;
    public final Path gF9zmS4;

    public Graphics_lv8E6nU9V(Activity activity, Bitmap bitmap, float f) {
        super(activity);
        this.VjuiSz15 = bitmap;
        this.GNJJJSAf = f;
        this.CGCJaHsiIM = new Paint(3);
        this.gF9zmS4 = new Path();
        this.UHRdfFZU = new Rect();
        this.GKq38MfC = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.VjuiSz15;
        if (bitmap.isRecycled()) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (width <= 1.0f || height <= 1.0f) {
            return;
        }
        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(bitmap.getWidth() * 0.08f);
        int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(bitmap.getHeight() * 0.08f);
        int width2 = bitmap.getWidth() - DPcYq08IPM;
        int i = DPcYq08IPM + 1;
        if (width2 < i) {
            width2 = i;
        }
        int height2 = bitmap.getHeight() - DPcYq08IPM2;
        int i2 = DPcYq08IPM2 + 1;
        if (height2 < i2) {
            height2 = i2;
        }
        Rect rect = this.UHRdfFZU;
        rect.set(DPcYq08IPM, DPcYq08IPM2, width2, height2);
        RectF rectF = this.GKq38MfC;
        rectF.set(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width, height);
        int save = canvas.save();
        Path path = this.gF9zmS4;
        path.reset();
        float f = this.GNJJJSAf;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, rect, rectF, this.CGCJaHsiIM);
        canvas.restoreToCount(save);
    }
}
