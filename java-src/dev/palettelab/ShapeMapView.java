package dev.palettelab;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;

/** Shows a scan (editor preview or photo) with the detected shapes outlined and numbered. Tap = eyedropper. */
public class ShapeMapView extends View {
    public interface Listener { void onPick(int x, int y, int regionIndex); }
    public interface CropListener { void onCrop(int x0, int y0, int x1, int y1); }

    private Bitmap bmp;
    private Detector.Result res;
    private int selected = -1;
    private float px = -1, py = -1;          // picked point, bitmap pixels
    private int pickColor = 0;
    private Listener listener;
    private final Matrix m = new Matrix();
    private final Matrix inv = new Matrix();
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF dst = new RectF();
    private final float d;
    private boolean showShapes = true;
    private boolean cropMode = false;
    private CropListener cropListener;
    private float cx0, cy0, cx1, cy1;        // crop box in bitmap pixels
    private boolean cropping = false;

    public ShapeMapView(Context c) {
        super(c);
        d = Zen.d(c);
        setBackgroundColor(Zen.SUMI2);
    }

    public void setListener(Listener l) { listener = l; }

    public void setScan(Bitmap b, Detector.Result r) {
        bmp = b; res = r; selected = -1; px = py = -1;
        requestLayout();
        invalidate();
    }

    /** In crop mode a drag draws a box instead of picking a colour; used when the preview can't be located. */
    public void setCropMode(boolean on, CropListener l) {
        cropMode = on; cropListener = l; cropping = false;
        requestLayout();
        invalidate();
    }

    public void setShowShapes(boolean on) { showShapes = on; invalidate(); }
    public void setSelected(int idx) { selected = idx; invalidate(); }
    public void setPicked(int x, int y, int color) { px = x; py = y; pickColor = color; invalidate(); }

    @Override protected void onMeasure(int wSpec, int hSpec) {
        int w = MeasureSpec.getSize(wSpec);
        int max = Math.round((cropMode ? 300 : 190) * d);
        int h = Math.round(120 * d);
        if (bmp != null) h = Math.max(Math.round(90 * d), Math.min(max, Math.round(w * (bmp.getHeight() / (float) bmp.getWidth()))));
        setMeasuredDimension(w, h);
    }

    private void fit() {
        m.reset();
        if (bmp == null) return;
        float w = getWidth(), h = getHeight();
        float s = Math.min(w / bmp.getWidth(), h / bmp.getHeight());
        float dw = bmp.getWidth() * s, dh = bmp.getHeight() * s;
        dst.set((w - dw) / 2f, (h - dh) / 2f, (w + dw) / 2f, (h + dh) / 2f);
        m.setScale(s, s);
        m.postTranslate(dst.left, dst.top);
        m.invert(inv);
    }

    @Override protected void onDraw(Canvas c) {
        if (bmp == null) return;
        fit();
        p.setFilterBitmap(true);
        c.drawBitmap(bmp, m, p);
        if (showShapes && res != null) {
            float W = dst.width(), H = dst.height();
            for (int i = 0; i < res.regions.size(); i++) {
                Detector.Region r = res.regions.get(i);
                boolean sel = i == selected;
                float l = dst.left + r.l * W, t = dst.top + r.t * H, rr = dst.left + r.r * W, b = dst.top + r.b * H;
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth((sel ? 2f : 1f) * d);
                p.setColor(sel ? Zen.SHU : 0xB3EFE9DC);
                if (!sel) p.setPathEffect(new android.graphics.DashPathEffect(new float[]{4 * d, 3 * d}, 0));
                c.drawRect(l, t, rr, b, p);
                p.setPathEffect(null);
                // tiny number tab, like a margin note
                String num = String.valueOf(r.id);
                p.setStyle(Paint.Style.FILL);
                p.setTextSize(9 * d);
                p.setTypeface(Zen.MEDIUM);
                float tw = p.measureText(num) + 8 * d, th = 14 * d;
                p.setColor(sel ? Zen.SHU : 0xCC141413);
                c.drawRect(l, t, l + tw, t + th, p);
                p.setColor(sel ? Zen.ON_SHU : Zen.KINARI);
                c.drawText(num, l + 4 * d, t + th - 4 * d, p);
            }
        }
        if (cropMode && cropping) {
            float[] a = {Math.min(cx0, cx1), Math.min(cy0, cy1), Math.max(cx0, cx1), Math.max(cy0, cy1)};
            m.mapPoints(a);
            p.setStyle(Paint.Style.FILL);
            p.setColor(0x99000000);
            c.drawRect(dst.left, dst.top, dst.right, a[1], p);
            c.drawRect(dst.left, a[3], dst.right, dst.bottom, p);
            c.drawRect(dst.left, a[1], a[0], a[3], p);
            c.drawRect(a[2], a[1], dst.right, a[3], p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2 * d);
            p.setColor(Zen.SHU);
            c.drawRect(a[0], a[1], a[2], a[3], p);
        }
        if (px >= 0) {
            float[] pt = {px, py};
            m.mapPoints(pt);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(3 * d);
            p.setColor(Zen.SUMI);
            c.drawCircle(pt[0], pt[1], 9 * d, p);
            p.setStrokeWidth(1.5f * d);
            p.setColor(Zen.KINARI);
            c.drawCircle(pt[0], pt[1], 9 * d, p);
            p.setStyle(Paint.Style.FILL);
            p.setColor(0xFF000000 | pickColor);
            c.drawCircle(pt[0], pt[1], 5 * d, p);
        }
        p.setStyle(Paint.Style.FILL);
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (bmp == null) return false;
        int a = e.getAction();
        if (cropMode) {
            fit();
            float[] q = {e.getX(), e.getY()};
            inv.mapPoints(q);
            float qx = Math.max(0, Math.min(bmp.getWidth() - 1, q[0])), qy = Math.max(0, Math.min(bmp.getHeight() - 1, q[1]));
            if (a == MotionEvent.ACTION_DOWN) { getParent().requestDisallowInterceptTouchEvent(true); cx0 = cx1 = qx; cy0 = cy1 = qy; cropping = true; }
            else if (a == MotionEvent.ACTION_MOVE) { cx1 = qx; cy1 = qy; }
            else if (a == MotionEvent.ACTION_UP || a == MotionEvent.ACTION_CANCEL) {
                getParent().requestDisallowInterceptTouchEvent(false);
                int x0 = Math.round(Math.min(cx0, cx1)), y0 = Math.round(Math.min(cy0, cy1));
                int x1 = Math.round(Math.max(cx0, cx1)), y1 = Math.round(Math.max(cy0, cy1));
                cropping = false;
                if (a == MotionEvent.ACTION_UP && x1 - x0 >= 24 && y1 - y0 >= 24 && cropListener != null) cropListener.onCrop(x0, y0, x1, y1);
            }
            invalidate();
            return true;
        }
        if (a == MotionEvent.ACTION_DOWN) getParent().requestDisallowInterceptTouchEvent(true);
        if (a == MotionEvent.ACTION_DOWN || a == MotionEvent.ACTION_MOVE) {
            fit();
            float[] pt = {e.getX(), e.getY()};
            inv.mapPoints(pt);
            int x = Math.max(0, Math.min(bmp.getWidth() - 1, Math.round(pt[0])));
            int y = Math.max(0, Math.min(bmp.getHeight() - 1, Math.round(pt[1])));
            int ri = -1;
            if (res != null && res.gw > 0 && res.regionAt != null) {
                int gx = Math.min(res.gw - 1, x * res.gw / bmp.getWidth());
                int gy = Math.min(res.gh - 1, y * res.gh / bmp.getHeight());
                ri = res.regionAt[gy * res.gw + gx];
            }
            if (listener != null) listener.onPick(x, y, ri);
            return true;
        }
        if (a == MotionEvent.ACTION_UP || a == MotionEvent.ACTION_CANCEL) getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }
}
