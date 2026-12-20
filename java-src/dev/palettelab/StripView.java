package dev.palettelab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/** Draws a palette as equal-width colour blocks with rounded outer corners. */
public class StripView extends View {
    private String[] cols = new String[0];
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path clip = new Path();
    private final float radius;

    public StripView(Context c) {
        super(c);
        radius = 10 * c.getResources().getDisplayMetrics().density;
    }

    public void setColors(String[] cols) {
        this.cols = cols == null ? new String[0] : cols;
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
        for (int i = 0; i < n; i++) {
            paint.setColor(android.graphics.Color.parseColor(cols[i]));
            canvas.drawRect(w * i / n, 0, w * (i + 1) / n + 1, h, paint);
        }
        canvas.restore();
    }
}
