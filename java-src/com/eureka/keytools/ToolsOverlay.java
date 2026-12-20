package com.eureka.keytools;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/** Tools sheet, now a plugin shelf: built-in plugins (Palette Lab, Depth, Cutout) and add-ons (Relight Lite). */
public final class ToolsOverlay {
    private static final int BG = 0xFF101119;
    private static final int SURFACE = 0xFF1B1C28;
    private static final int SURFACE_ALT = 0xFF232536;
    private static final int BORDER = 0xFF30334A;
    private static final int TEXT = 0xFFF4F4FA;
    private static final int MUTED = 0xFFAAB4C3;
    private static final int ACCENT = 0xFF9DAEFF;
    private static final int ON_ACCENT = 0xFF14163A;
    private static final int OK = 0xFF7FE0A8;

    private static WeakReference<Activity> activityRef = new WeakReference<Activity>(null);
    private static Dialog currentDialog;

    private ToolsOverlay() { }

    public static void attach(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            activityRef = new WeakReference<Activity>(activity);
        }
    }

    public static void show() {
        final Activity activity = activityRef.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) return;
        activity.runOnUiThread(new Runnable() {
            @Override public void run() { showOnUiThread(activity); }
        });
    }

    // ---------------------------------------------------------------- actions

    private static void openPaletteLab(Activity a) {
        try {
            dev.palettelab.PaletteDock.show(a);
        } catch (Throwable t) {
            Toast.makeText(a, "Palette Lab is unavailable in this build.", Toast.LENGTH_LONG).show();
        }
    }

    // ---------------------------------------------------------------- UI

    private static void showOnUiThread(final Activity a) {
        if (a.isFinishing()) return;
        if (currentDialog != null && currentDialog.isShowing()) currentDialog.dismiss();

        final Dialog dialog = new Dialog(a);
        currentDialog = dialog;
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(a, 16), dp(a, 16), dp(a, 16), dp(a, 12));
        root.setBackground(panel(BG, dp(a, 22), BORDER, dp(a, 1)));

        // header
        LinearLayout head = new LinearLayout(a);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout titles = new LinearLayout(a);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView kicker = text(a, "PLUGIN SHELF", 10, MUTED, true);
        kicker.setLetterSpacing(0.15f);
        TextView title = text(a, "Tools", 26, TEXT, true);
        titles.addView(kicker);
        titles.addView(title);
        head.addView(titles, new LinearLayout.LayoutParams(0, -2, 1f));

        TextView close = text(a, "\u00d7", 24, TEXT, false);
        close.setGravity(Gravity.CENTER);
        close.setBackground(panel(SURFACE_ALT, dp(a, 12), BORDER, dp(a, 1)));
        close.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { dialog.dismiss(); }
        });
        head.addView(close, new LinearLayout.LayoutParams(dp(a, 40), dp(a, 40)));
        root.addView(head);

        TextView sub = text(a, "Plugins open as panels over your editor.", 12, MUTED, false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = dp(a, 8);
        sp.bottomMargin = dp(a, 10);
        root.addView(sub, sp);

        // list
        ScrollView scroll = new ScrollView(a);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout list = new LinearLayout(a);
        list.setOrientation(LinearLayout.VERTICAL);

        list.addView(sectionLabel(a, "PLUGINS"));
        list.addView(pluginRow(a, "PL", 0xFFFF8A65, "Palette Lab", "COLOUR  \u00b7  DOCKED PANEL",
                "Pick one colour and get ~1,400 matching palettes. Opens as a panel over the editor, and can sample colours straight from your live preview. Export as ASE, HEX, CSS or After Effects.",
                "Open", true, new View.OnClickListener() {
                    @Override public void onClick(View v) { dialog.dismiss(); openPaletteLab(a); }
                }));

        scroll.addView(list);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        View rule = new View(a);
        rule.setBackgroundColor(BORDER);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, dp(a, 1));
        rp.topMargin = dp(a, 10);
        rp.bottomMargin = dp(a, 8);
        root.addView(rule, rp);

        TextView foot = text(a, "Panels float over the editor. Your project and timeline are left unchanged.", 10, MUTED, false);
        foot.setGravity(Gravity.CENTER);
        root.addView(foot);

        dialog.setContentView(root);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override public void onDismiss(DialogInterface d) {
                if (currentDialog == dialog) currentDialog = null;
            }
        });

        Window w = dialog.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(0));
            w.setLayout(-1, -2);
            w.setGravity(Gravity.CENTER);
            WindowManager.LayoutParams lp = w.getAttributes();
            lp.dimAmount = 0.6f;
            w.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            int h = a.getResources().getDisplayMetrics().heightPixels;
            lp.height = (int) (h * 0.82f);
            lp.horizontalMargin = 0f;
            w.setAttributes(lp);
        }
        dialog.show();
    }

    private static View sectionLabel(Activity a, String s) {
        TextView t = text(a, s, 10, MUTED, true);
        t.setLetterSpacing(0.15f);
        t.setPadding(dp(a, 2), dp(a, 8), 0, dp(a, 8));
        return t;
    }

    private static View pluginRow(Activity a, String glyph, int tint, String name, String tag,
                                  String desc, String button, boolean primary, View.OnClickListener click) {
        LinearLayout row = new LinearLayout(a);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(a, 12), dp(a, 12), dp(a, 12), dp(a, 12));
        row.setBackground(panel(SURFACE, dp(a, 16), BORDER, dp(a, 1)));
        row.setOnClickListener(click);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(-1, -2);
        rlp.bottomMargin = dp(a, 10);
        row.setLayoutParams(rlp);

        TextView icon = text(a, glyph, 15, tint, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(panel((tint & 0x00FFFFFF) | 0x26000000, dp(a, 14), (tint & 0x00FFFFFF) | 0x66000000, dp(a, 1)));
        row.addView(icon, new LinearLayout.LayoutParams(dp(a, 46), dp(a, 46)));

        LinearLayout col = new LinearLayout(a);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(dp(a, 12), 0, dp(a, 10), 0);
        TextView n = text(a, name, 16, TEXT, true);
        TextView tg = text(a, tag, 9, ACCENT, true);
        tg.setLetterSpacing(0.1f);
        tg.setPadding(0, dp(a, 2), 0, dp(a, 3));
        TextView d = text(a, desc, 12, MUTED, false);
        col.addView(n);
        col.addView(tg);
        col.addView(d);
        row.addView(col, new LinearLayout.LayoutParams(0, -2, 1f));

        TextView btn = text(a, button, 13, primary ? ON_ACCENT : TEXT, true);
        btn.setGravity(Gravity.CENTER);
        btn.setPadding(dp(a, 14), dp(a, 9), dp(a, 14), dp(a, 9));
        btn.setBackground(primary ? panel(ACCENT, dp(a, 12), ACCENT, 0)
                                  : panel(SURFACE_ALT, dp(a, 12), BORDER, dp(a, 1)));
        btn.setOnClickListener(click);
        row.addView(btn, new LinearLayout.LayoutParams(-2, -2));
        return row;
    }

    private static int dp(Activity a, int v) {
        return Math.round(v * a.getResources().getDisplayMetrics().density);
    }

    private static GradientDrawable panel(int fill, float radius, int stroke, int strokeWidth) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
        g.setCornerRadius(radius);
        if (strokeWidth > 0) g.setStroke(strokeWidth, stroke);
        return g;
    }

    private static TextView text(Activity a, String s, int sp, int color, boolean bold) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setIncludeFontPadding(false);
        return t;
    }
}
