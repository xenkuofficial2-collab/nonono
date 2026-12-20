package dev.palettelab;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * Docks Palette Lab over the bottom of the editor. The editor above stays visible and touchable.
 * "Scan" snapshots the live editor window (video / GL included), finds the preview surface and hands
 * just that area to the panel, which detects the shapes and colours in it.
 */
public final class PaletteDock {
    private static Dialog current;
    private PaletteDock() { }

    public static void show(final Activity host) {
        if (host == null || host.isFinishing()) return;
        if (current != null && current.isShowing()) { current.dismiss(); }

        final PaletteLabPanel panel = new PaletteLabPanel(host);
        final Dialog dlg = new Dialog(host) {
            @Override public void onBackPressed() { if (!panel.handleBack()) dismiss(); }
        };
        current = dlg;
        dlg.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dlg.setCanceledOnTouchOutside(false);

        final float d = Zen.d(host);
        final int screenH = host.getResources().getDisplayMetrics().heightPixels;
        final boolean[] expanded = {false};

        LinearLayout root = new LinearLayout(host);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setFitsSystemWindows(true);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Zen.SUMI);
        bg.setCornerRadii(new float[]{12 * d, 12 * d, 12 * d, 12 * d, 0, 0, 0, 0});
        bg.setStroke(Math.max(1, (int) d), Zen.LINE);
        root.setBackground(bg);

        // grab handle (tap = taller / shorter)
        LinearLayout handleRow = new LinearLayout(host);
        handleRow.setGravity(Gravity.CENTER);
        View handle = new View(host);
        handle.setBackground(Zen.box(host, Zen.LINE, 2, 0, 0));
        handleRow.addView(handle, new LinearLayout.LayoutParams((int) (36 * d), (int) (3 * d)));
        root.addView(handleRow, new LinearLayout.LayoutParams(-1, (int) (14 * d)));

        // top bar: seal, title, actions
        LinearLayout bar = new LinearLayout(host);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding((int) (14 * d), 0, (int) (8 * d), (int) (6 * d));
        TextView seal = Zen.hanko(host, "\u8272", 24);
        bar.addView(seal, new LinearLayout.LayoutParams((int) (24 * d), (int) (24 * d)));
        LinearLayout titles = new LinearLayout(host);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding((int) (10 * d), 0, 0, 0);
        titles.addView(Zen.text(host, "Palette Lab", 15, Zen.KINARI, Zen.SERIF_BOLD));
        TextView sub = Zen.kicker(host, "PLUGIN  \u00b7  \u8272\u5F69", Zen.NEZUMI);
        sub.setPadding(0, (int) (2 * d), 0, 0);
        titles.addView(sub);
        bar.addView(titles, new LinearLayout.LayoutParams(0, -2, 1f));
        final TextView scan = chip(host, "\u30B9\u30AD\u30E3\u30F3  Scan", true);
        final TextView size = chip(host, "\u25B2", false);
        TextView close = chip(host, "\u00d7", false);
        bar.addView(scan);
        bar.addView(size);
        bar.addView(close);
        root.addView(bar, new LinearLayout.LayoutParams(-1, (int) (42 * d)));

        View rule = new View(host);
        rule.setBackgroundColor(Zen.LINE);
        root.addView(rule, new LinearLayout.LayoutParams(-1, Math.max(1, (int) d)));
        root.addView(panel.create(), new LinearLayout.LayoutParams(-1, 0, 1f));
        dlg.setContentView(root);

        final Runnable doScan = new Runnable() {
            @Override public void run() {
                panel.scanStarted();
                snapshot(host, panel.savedCrop(), false, new Result() {
                    @Override public void done(Bitmap b, String label, boolean pickArea) {
                        if (pickArea) panel.useFullFrame(b); else panel.useScan(b, label);
                    }
                });
            }
        };
        panel.setScanner(doScan);
        panel.setAreaRequester(new Runnable() {
            @Override public void run() {
                snapshot(host, null, true, new Result() {
                    @Override public void done(Bitmap b, String label, boolean pickArea) { panel.useFullFrame(b); }
                });
            }
        });

        close.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { dlg.dismiss(); }
        });
        scan.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { doScan.run(); }
        });
        final View.OnClickListener toggle = new View.OnClickListener() {
            @Override public void onClick(View v) {
                expanded[0] = !expanded[0];
                size.setText(expanded[0] ? "\u25BC" : "\u25B2");
                Window w = dlg.getWindow();
                if (w != null) w.setLayout(-1, (int) (screenH * (expanded[0] ? 0.92f : 0.52f)));
            }
        };
        size.setOnClickListener(toggle);
        handleRow.setOnClickListener(toggle);
        dlg.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override public void onDismiss(DialogInterface x) { if (current == dlg) current = null; }
        });

        Window w = dlg.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(0));
            w.setGravity(Gravity.BOTTOM);
            w.setLayout(-1, (int) (screenH * 0.52f));
            w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            w.addFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL);
            w.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
            w.setWindowAnimations(android.R.style.Animation_InputMethod);
        }
        dlg.show();
        // scan straight away so the first thing you see is what is in your editor
        root.postDelayed(doScan, 350);
    }

    // ------------------------------------------------------------ editor snapshot

    interface Result { void done(Bitmap b, String label, boolean pickArea); }

    private interface BmCb { void done(Bitmap b); }

    /**
     * Gets the editor preview, trying the most exact way first:
     * 1) read the preview's own TextureView / SurfaceView (cannot come out blank like a window copy can),
     * 2) copy the whole window and crop to the preview, 3) crop to the area you drew last time,
     * 4) otherwise hand back the full frame so you can drag a box around your canvas.
     */
    private static void snapshot(final Activity a, final float[] savedCrop, final boolean forceArea, final Result cb) {
        final View decor = a.getWindow().getDecorView();
        final int w = decor.getWidth(), h = decor.getHeight();
        if (w <= 0 || h <= 0) { cb.done(null, null, false); return; }
        final View pv = forceArea ? null : findPreviewView(decor, w, h);

        if (pv instanceof TextureView) {
            Bitmap b = null;
            try { b = ((TextureView) pv).getBitmap(); } catch (Throwable t) { b = null; }
            if (b != null && !blank(b)) { cb.done(shrink(b), "Editor preview", false); return; }
        }
        if (pv instanceof SurfaceView && pv.getWidth() > 0 && pv.getHeight() > 0) {
            copySurface((SurfaceView) pv, new BmCb() {
                @Override public void done(Bitmap b) {
                    if (b != null && !blank(b)) cb.done(b, "Editor preview", false);
                    else windowCopy(a, decor, pv, savedCrop, forceArea, cb);
                }
            });
            return;
        }
        windowCopy(a, decor, pv, savedCrop, forceArea, cb);
    }

    private static void windowCopy(final Activity a, final View decor, final View pv, final float[] savedCrop,
                                   final boolean forceArea, final Result cb) {
        final int w = decor.getWidth(), h = decor.getHeight();
        final float s = Math.min(1f, 1280f / Math.max(w, h));
        final int bw = Math.max(1, Math.round(w * s)), bh = Math.max(1, Math.round(h * s));
        final Bitmap bm = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
        final Rect pr = new Rect();
        final boolean havePv = pv != null && pv.getGlobalVisibleRect(pr);

        final BmCb done = new BmCb() {
            @Override public void done(Bitmap full) {
                if (full == null) { cb.done(null, null, false); return; }
                if (forceArea) { cb.done(full, "Editor", true); return; }
                Rect r = null;
                String label = null;
                if (havePv) { r = pr; label = "Editor preview"; }
                else if (savedCrop != null) {
                    r = new Rect((int) (savedCrop[0] * w), (int) (savedCrop[1] * h), (int) (savedCrop[2] * w), (int) (savedCrop[3] * h));
                    label = "Editor (your area)";
                }
                if (r == null) { cb.done(full, "Editor", true); return; }   // nothing located: let the person draw the box
                int x = Math.max(0, Math.round(r.left * s)), y = Math.max(0, Math.round(r.top * s));
                int cw = Math.min(bw - x, Math.round(r.width() * s)), ch = Math.min(bh - y, Math.round(r.height() * s));
                if (cw < 8 || ch < 8) { cb.done(full, "Editor", true); return; }
                Bitmap crop;
                try { crop = Bitmap.createBitmap(full, x, y, cw, ch); } catch (Throwable t) { cb.done(full, "Editor", true); return; }
                if (havePv && blank(crop)) { cb.done(full, "Editor", true); return; }   // video did not capture: draw the box on the frame
                cb.done(crop, label, false);
            }
        };
        try {
            Class<?> pc = Class.forName("android.view.PixelCopy");
            Class<?> li = Class.forName("android.view.PixelCopy$OnPixelCopyFinishedListener");
            Object l = Proxy.newProxyInstance(PaletteDock.class.getClassLoader(), new Class<?>[]{li}, new InvocationHandler() {
                @Override public Object invoke(Object p, Method m, Object[] args) {
                    if ("onPixelCopyFinished".equals(m.getName())) {
                        int code = ((Integer) args[0]).intValue();
                        done.done(code == 0 ? bm : drawFallback(decor, bm, s));
                    }
                    return null;
                }
            });
            pc.getMethod("request", Window.class, Bitmap.class, li, Handler.class)
              .invoke(null, a.getWindow(), bm, l, new Handler(Looper.getMainLooper()));
        } catch (Throwable t) {
            done.done(drawFallback(decor, bm, s));
        }
    }

    /** Reads one SurfaceView (video / GL preview) on its own with PixelCopy. */
    private static void copySurface(SurfaceView sv, final BmCb cb) {
        int sw = sv.getWidth(), sh = sv.getHeight();
        float s = Math.min(1f, 1280f / Math.max(sw, sh));
        final Bitmap bm = Bitmap.createBitmap(Math.max(1, Math.round(sw * s)), Math.max(1, Math.round(sh * s)), Bitmap.Config.ARGB_8888);
        try {
            Class<?> pc = Class.forName("android.view.PixelCopy");
            Class<?> li = Class.forName("android.view.PixelCopy$OnPixelCopyFinishedListener");
            Object l = Proxy.newProxyInstance(PaletteDock.class.getClassLoader(), new Class<?>[]{li}, new InvocationHandler() {
                @Override public Object invoke(Object p, Method m, Object[] args) {
                    if ("onPixelCopyFinished".equals(m.getName())) cb.done(((Integer) args[0]).intValue() == 0 ? bm : null);
                    return null;
                }
            });
            pc.getMethod("request", SurfaceView.class, Bitmap.class, li, Handler.class)
              .invoke(null, sv, bm, l, new Handler(Looper.getMainLooper()));
        } catch (Throwable t) {
            cb.done(null);
        }
    }

    private static Bitmap shrink(Bitmap b) {
        float s = Math.min(1f, 1280f / Math.max(b.getWidth(), b.getHeight()));
        if (s >= 1f) return b;
        try { return Bitmap.createScaledBitmap(b, Math.max(1, Math.round(b.getWidth() * s)), Math.max(1, Math.round(b.getHeight() * s)), true); }
        catch (Throwable t) { return b; }
    }

    /** A capture that is entirely transparent or near-black is treated as failed (video surface not copied). */
    private static boolean blank(Bitmap b) {
        int w = b.getWidth(), h = b.getHeight();
        for (int j = 0; j < 12; j++) for (int i = 0; i < 12; i++) {
            int c = b.getPixel(Math.min(w - 1, (i * w) / 12 + w / 24), Math.min(h - 1, (j * h) / 12 + h / 24));
            if (Color.alpha(c) > 8 && (Color.red(c) > 14 || Color.green(c) > 14 || Color.blue(c) > 14)) return false;
        }
        return true;
    }

    private static Bitmap drawFallback(View decor, Bitmap bm, float scale) {
        try {
            Canvas c = new Canvas(bm);
            c.drawColor(Color.BLACK);
            c.scale(scale, scale);
            decor.draw(c);
            return bm;
        } catch (Throwable t) { return null; }
    }

    /** The editor draws video / shapes into a SurfaceView or TextureView; the biggest visible one is the preview. */
    private static View findPreviewView(View decor, int w, int h) {
        View[] best = new View[1];
        walk(decor, w, h, best);
        return best[0];
    }

    private static void walk(View v, int w, int h, View[] best) {
        if ((v instanceof SurfaceView || v instanceof TextureView) && v.isShown()
                && v.getWidth() >= w * 0.3f && v.getHeight() >= h * 0.1f) {
            if (best[0] == null || (long) v.getWidth() * v.getHeight() > (long) best[0].getWidth() * best[0].getHeight()) best[0] = v;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) walk(g.getChildAt(i), w, h, best);
        }
    }

    // ------------------------------------------------------------ small views

    private static TextView chip(Activity a, String s, boolean primary) {
        float d = Zen.d(a);
        TextView t = Zen.text(a, s, primary ? 12 : 15, primary ? Zen.ON_SHU : Zen.KINARI, Zen.MEDIUM);
        t.setGravity(Gravity.CENTER);
        int padX = (int) ((primary ? 12 : 10) * d);
        t.setPadding(padX, 0, padX, 0);
        t.setBackground(primary ? Zen.box(a, Zen.SHU, 3, 0, 0) : Zen.box(a, 0x00000000, 3, Zen.LINE, 1));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, (int) (32 * d));
        lp.leftMargin = (int) (6 * d);
        t.setLayoutParams(lp);
        t.setMinWidth((int) (32 * d));
        return t;
    }
}
