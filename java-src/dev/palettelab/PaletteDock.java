package dev.palettelab;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * Docks Palette Lab as a panel over the bottom of the editor. The editor above it stays visible and
 * touchable, and the panel can sample colours straight from the live editor preview.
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

        final float d = host.getResources().getDisplayMetrics().density;
        final int screenH = host.getResources().getDisplayMetrics().heightPixels;
        final boolean[] expanded = {false};

        LinearLayout root = new LinearLayout(host);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setFitsSystemWindows(true);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0xFF101114);
        bg.setCornerRadii(new float[]{22 * d, 22 * d, 22 * d, 22 * d, 0, 0, 0, 0});
        bg.setStroke((int) d, 0xFF30323A);
        root.setBackground(bg);

        LinearLayout bar = new LinearLayout(host);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding((int) (14 * d), (int) (6 * d), (int) (8 * d), (int) (2 * d));
        TextView title = tv(host, "PALETTE LAB", 11, 0xFF9A9CA5, true);
        title.setLetterSpacing(0.15f);
        bar.addView(title, new LinearLayout.LayoutParams(0, -2, 1f));
        final TextView drop = chip(host, "Pick from editor", true);
        final TextView size = chip(host, "\u25B2", false);
        TextView close = chip(host, "\u00d7", false);
        bar.addView(drop);
        bar.addView(size);
        bar.addView(close);
        root.addView(bar, new LinearLayout.LayoutParams(-1, (int) (46 * d)));
        root.addView(panel.create(), new LinearLayout.LayoutParams(-1, 0, 1f));
        dlg.setContentView(root);

        close.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { dlg.dismiss(); }
        });
        size.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                expanded[0] = !expanded[0];
                size.setText(expanded[0] ? "\u25BC" : "\u25B2");
                Window w = dlg.getWindow();
                if (w != null) w.setLayout(-1, (int) (screenH * (expanded[0] ? 0.92f : 0.5f)));
            }
        });
        drop.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                snapshot(host, new Result() {
                    @Override public void done(Bitmap b) {
                        if (b == null) Toast.makeText(host, "Could not read the editor preview.", Toast.LENGTH_SHORT).show();
                        else panel.useBitmap(b);
                    }
                });
            }
        });
        dlg.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override public void onDismiss(DialogInterface x) { if (current == dlg) current = null; }
        });

        Window w = dlg.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(0));
            w.setGravity(Gravity.BOTTOM);
            w.setLayout(-1, (int) (screenH * 0.5f));
            w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            w.addFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL);
            w.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        }
        dlg.show();
    }

    // ------------------------------------------------------------ editor snapshot

    interface Result { void done(Bitmap b); }

    /** Copies the editor window (including GL/video surfaces) with PixelCopy; falls back to a plain draw. */
    private static void snapshot(final Activity a, final Result cb) {
        final View decor = a.getWindow().getDecorView();
        int w = decor.getWidth(), h = decor.getHeight();
        if (w <= 0 || h <= 0) { cb.done(null); return; }
        float s = Math.min(1f, 1200f / Math.max(w, h));
        final int bw = Math.max(1, Math.round(w * s)), bh = Math.max(1, Math.round(h * s));
        final Bitmap bm = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
        final float scale = s;
        try {
            Class<?> pc = Class.forName("android.view.PixelCopy");
            Class<?> li = Class.forName("android.view.PixelCopy$OnPixelCopyFinishedListener");
            Object l = Proxy.newProxyInstance(li.getClassLoader(), new Class<?>[]{li}, new InvocationHandler() {
                @Override public Object invoke(Object p, Method m, Object[] args) {
                    if ("onPixelCopyFinished".equals(m.getName())) {
                        int code = ((Integer) args[0]).intValue();
                        if (code == 0) cb.done(bm); else cb.done(drawFallback(decor, bm, scale));
                    }
                    return null;
                }
            });
            pc.getMethod("request", Window.class, Bitmap.class, li, Handler.class)
              .invoke(null, a.getWindow(), bm, l, new Handler(Looper.getMainLooper()));
        } catch (Throwable t) {
            cb.done(drawFallback(decor, bm, scale));
        }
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

    // ------------------------------------------------------------ small views

    private static TextView tv(Activity a, String s, int sp, int color, boolean bold) {
        TextView t = new TextView(a);
        t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        return t;
    }

    private static TextView chip(Activity a, String s, boolean wide) {
        float d = a.getResources().getDisplayMetrics().density;
        TextView t = tv(a, s, wide ? 12 : 16, 0xFFEDEDED, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding((int) ((wide ? 12 : 10) * d), 0, (int) ((wide ? 12 : 10) * d), 0);
        GradientDrawable g = new GradientDrawable();
        g.setColor(0xFF26272D);
        g.setCornerRadius(14 * d);
        t.setBackground(g);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, (int) (34 * d));
        lp.leftMargin = (int) (6 * d);
        t.setLayoutParams(lp);
        t.setMinWidth((int) (34 * d));
        return t;
    }
}
