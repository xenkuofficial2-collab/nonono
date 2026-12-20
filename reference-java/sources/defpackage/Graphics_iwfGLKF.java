package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public final class Graphics_iwfGLKF extends View {
    public UI_XdI7oYmM CGCJaHsiIM;
    public final Paint GNJJJSAf;
    public ComposeShader UHRdfFZU;
    public final float[] VjuiSz15;
    public float gF9zmS4;

    public Graphics_iwfGLKF(Context context, float[] fArr) {
        super(context);
        this.VjuiSz15 = fArr;
        this.GNJJJSAf = new Paint(1);
        this.gF9zmS4 = -1.0f;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        ComposeShader composeShader = this.UHRdfFZU;
        float[] fArr2 = this.VjuiSz15;
        if (composeShader == null || this.gF9zmS4 != fArr2[0]) {
            float f = fArr2[0];
            this.gF9zmS4 = f;
            int HSVToColor = Color.HSVToColor(new float[]{f, 1.0f, 1.0f});
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            fArr = fArr2;
            this.UHRdfFZU = new ComposeShader(new LinearGradient(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width, TimelineKeyframeEngine.ezDzCv6, -1, HSVToColor, tileMode), new LinearGradient(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, height, -1, -16777216, tileMode), PorterDuff.Mode.MULTIPLY);
        } else {
            fArr = fArr2;
        }
        Paint paint = this.GNJJJSAf;
        paint.setShader(this.UHRdfFZU);
        canvas.drawRoundRect(new RectF(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width, height), 14.0f, 14.0f, paint);
        paint.setShader(null);
        float f2 = fArr[1] * width;
        float f3 = (1.0f - fArr[2]) * height;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setColor(-1);
        canvas.drawCircle(f2, f3, 12.0f, paint);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 2) {
            return super.onTouchEvent(motionEvent);
        }
        float max = Math.max(1.0f, getWidth());
        float max2 = Math.max(1.0f, getHeight());
        float max3 = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, motionEvent.getX() / max));
        float[] fArr = this.VjuiSz15;
        fArr[1] = max3;
        fArr[2] = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, 1.0f - (motionEvent.getY() / max2)));
        invalidate();
        UI_XdI7oYmM xdI7oYmM = this.CGCJaHsiIM;
        if (xdI7oYmM != null) {
            xdI7oYmM.run();
        }
        return true;
    }
}
