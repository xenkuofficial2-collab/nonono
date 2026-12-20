package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;

/* loaded from: classes3.dex */
public final class Graphics_F2sCPgf5 extends View {
    public final Object CGCJaHsiIM;
    public final Paint GNJJJSAf;
    public Object UHRdfFZU;
    public final /* synthetic */ int VjuiSz15 = 0;
    public Object gF9zmS4;

    public Graphics_F2sCPgf5(Context context) {
        super(context);
        Paint paint = new Paint(3);
        paint.setAlpha(89);
        this.GNJJJSAf = paint;
        this.CGCJaHsiIM = new Rect();
        this.gF9zmS4 = new RectF();
        this.UHRdfFZU = LandscapeIdlePanel.VjuiSz15(context);
        setClickable(false);
        setFocusable(false);
        setFocusableInTouchMode(false);
        setLongClickable(false);
        setEnabled(false);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Object obj = this.CGCJaHsiIM;
        Paint paint = this.GNJJJSAf;
        switch (this.VjuiSz15) {
            case 0:
                Bitmap bitmap = (Bitmap) this.UHRdfFZU;
                if (bitmap == null) {
                    LandscapeIdlePanel landscapeIdlePanel = LandscapeIdlePanel.VjuiSz15;
                    bitmap = LandscapeIdlePanel.VjuiSz15(getContext());
                    this.UHRdfFZU = bitmap;
                    if (bitmap == null) {
                    }
                }
                if (!bitmap.isRecycled()) {
                    float width = getWidth();
                    float height = getHeight();
                    if (width > 1.0f && height > 1.0f) {
                        float min = Math.min(Math.min(width, height) * 0.78f, getResources().getDisplayMetrics().density * 240.0f);
                        float f = (width - min) * 0.5f;
                        float f2 = (height - min) * 0.5f;
                        Rect rect = (Rect) obj;
                        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        RectF rectF = (RectF) this.gF9zmS4;
                        rectF.set(f, f2, f + min, min + f2);
                        canvas.drawBitmap(bitmap, rect, rectF, paint);
                        break;
                    }
                }
                break;
            default:
                float width2 = getWidth();
                float height2 = getHeight();
                if (width2 > TimelineKeyframeEngine.ezDzCv6 && height2 > TimelineKeyframeEngine.ezDzCv6) {
                    paint.setShader(new LinearGradient(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width2, TimelineKeyframeEngine.ezDzCv6, (int[]) this.UHRdfFZU, (float[]) null, Shader.TileMode.CLAMP));
                    float f3 = 0.25f * height2;
                    canvas.drawRoundRect(new RectF(TimelineKeyframeEngine.ezDzCv6, f3, width2, 0.75f * height2), f3, f3, paint);
                    paint.setShader(null);
                    float f4 = (((float[]) obj)[0] / 360.0f) * width2;
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(-1);
                    canvas.drawCircle(f4, 0.5f * height2, height2 * 0.42f, paint);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.VjuiSz15) {
            case 0:
                return false;
            default:
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 && actionMasked != 2) {
                    return super.onTouchEvent(motionEvent);
                }
                ((float[]) this.CGCJaHsiIM)[0] = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, motionEvent.getX() / Math.max(1.0f, getWidth()))) * 360.0f;
                invalidate();
                Net_hVmNpvfJju hvmnpvfjju = (Net_hVmNpvfJju) this.gF9zmS4;
                if (hvmnpvfjju != null) {
                    hvmnpvfjju.run();
                }
                return true;
        }
    }

    public Graphics_F2sCPgf5(Context context, float[] fArr) {
        super(context);
        this.CGCJaHsiIM = fArr;
        this.GNJJJSAf = new Paint(1);
        this.UHRdfFZU = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
    }
}
