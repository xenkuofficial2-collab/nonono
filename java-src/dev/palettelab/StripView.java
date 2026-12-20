package dev.palettelab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/** Draws a palette as colour blocks (equal width, or sized by share) with softly rounded outer corners. */
public class StripView extends View {
    private String[] cols = new String[0];
    private float[] weights;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path clip = new Path();
    private final float radius;

    public StripView(Context c) {
        super(c);
        radius = 3 * c.getResources().getDisplayMetrics().density;
    }

    public void setColors(String[] cols) { setColors(cols, null); }

    public void setColors(String[] cols, float[] weights) {
        this.cols = cols == null ? new String[0] : cols;
        this.weights = (weights != null && cols != null && weights.length == cols.length) ? weights : null;
        invalidate();
    }

    @Override protected void onDraw(Canvas canvas) {
        int n = cols.length;
        if (n == 0) return;
        float w = getWidth(), h = getHeight();
        clip.reset();
        clip.addRoundRect(new RectF(0, 0, w, h), radius, radius, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(clip);
        float total = 0;
        if (weights != null) for (float f : weights) total += f;
        float x = 0;
        for (int i = 0; i < n; i++) {
            float seg = (weights != null && total > 0) ? w * weights[i] / total : w / n;
            paint.setColor(android.graphics.Color.parseColor(cols[i]));
            canvas.drawRect(x, 0, i == n - 1 ? w : x + seg + 1, h, paint);
            x += seg;
        }
        canvas.restore();
    }
}
