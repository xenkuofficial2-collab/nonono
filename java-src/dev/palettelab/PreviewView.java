package dev.palettelab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import java.util.List;

/** Shows the current palette applied to a few sample designs. */
public class PreviewView extends View {
    public static final int COUNT = 4;
    public static final String[] NAMES = {"Poster", "App card", "Bar chart", "Gradient"};
    private List<String> cols;
    private int template;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float d;

    public PreviewView(Context c) {
        super(c);
        d = c.getResources().getDisplayMetrics().density;
    }

    public void set(List<String> cols, int template) {
        this.cols = cols;
        this.template = template;
        invalidate();
    }

    private int col(int i) { return Color.parseColor(cols.get(i % cols.size())); }
    private int ink(String hex) { return PaletteCore.inkIsBlack(hex) ? Color.BLACK : Color.WHITE; }

    @Override protected void onDraw(Canvas c) {
        if (cols == null || cols.size() == 0) return;
        float w = getWidth(), h = getHeight();
        int n = cols.size();
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);
        p.setColor(col(0));
        c.drawRoundRect(new RectF(0, 0, w, h), 14 * d, 14 * d, p);
        if (template == 0) {
            // text colour = the other colour with the best contrast on the background
            int[] bg = PaletteCore.h2r(cols.get(0));
            String best = cols.get(Math.min(1, n - 1));
            for (int i = 1; i < n; i++)
                if (PaletteCore.contrast(PaletteCore.h2r(cols.get(i)), bg) > PaletteCore.contrast(PaletteCore.h2r(best), bg)) best = cols.get(i);
            int tx = Color.parseColor(best);
            p.setColor(tx); p.setTypeface(Typeface.DEFAULT_BOLD); p.setTextSize(30 * d);
            c.drawText("Make it loud.", 20 * d, 56 * d, p);
            p.setTypeface(Typeface.DEFAULT); p.setTextSize(15 * d); p.setAlpha(205);
            c.drawText("Poster sample", 20 * d, 84 * d, p);
            p.setAlpha(255);
            for (int i = 1; i < n; i++) {
                float r = (60 - (i - 1) * 6) * d / 2;
                p.setColor(col(i));
                c.drawCircle(w - (10 + (i - 1) * 34) * d - r, h - (12 + (i - 1) * 14) * d - r, r, p);
            }
        } else if (template == 1) {
            float m = 16 * d;
            RectF card = new RectF(m, m, w - m, h - m);
            p.setColor(col(1)); c.drawRoundRect(card, 12 * d, 12 * d, p);
            int t1 = ink(cols.get(1 % n));
            p.setColor(t1); p.setTypeface(Typeface.DEFAULT_BOLD); p.setTextSize(17 * d);
            c.drawText("Weekly report", card.left + 14 * d, card.top + 32 * d, p);
            p.setTypeface(Typeface.DEFAULT); p.setTextSize(13 * d); p.setAlpha(205);
            c.drawText("3 new colors added to your set.", card.left + 14 * d, card.top + 54 * d, p);
            p.setAlpha(255);
            RectF b1 = new RectF(card.left + 14 * d, card.top + 70 * d, card.left + 90 * d, card.top + 106 * d);
            p.setColor(col(2)); c.drawRoundRect(b1, 8 * d, 8 * d, p);
            p.setColor(ink(cols.get(2 % n))); p.setTextSize(14 * d);
            c.drawText("Open", b1.left + 20 * d, b1.top + 23 * d, p);
            RectF b2 = new RectF(card.left + 102 * d, card.top + 76 * d, card.left + 150 * d, card.top + 100 * d);
            p.setColor(col(3)); c.drawRoundRect(b2, 12 * d, 12 * d, p);
            p.setColor(ink(cols.get(3 % n))); p.setTextSize(12 * d);
            c.drawText("New", b2.left + 11 * d, b2.top + 16 * d, p);
        } else if (template == 2) {
            float m = 18 * d, gap = 10 * d;
            float bw = (w - 2 * m - gap * (n - 2)) / Math.max(1, n - 1);
            for (int i = 1; i < n; i++) {
                float bh = (50 + ((i * 37) % 90)) * d * (h / (190 * d));
                float x = m + (i - 1) * (bw + gap);
                p.setColor(col(i));
                c.drawRoundRect(new RectF(x, h - m - bh, x + bw, h - m), 6 * d, 6 * d, p);
            }
        } else {
            int[] cs = new int[n];
            for (int i = 0; i < n; i++) cs[i] = col(i);
            if (n == 1) { cs = new int[]{cs[0], cs[0]}; }
            p.setShader(new LinearGradient(0, 0, w, h, cs, null, Shader.TileMode.CLAMP));
            c.drawRoundRect(new RectF(0, 0, w, h), 14 * d, 14 * d, p);
            p.setShader(null);
        }
    }
}
