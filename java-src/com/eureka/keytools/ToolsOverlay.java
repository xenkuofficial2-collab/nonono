package com.eureka.keytools;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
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
import dev.palettelab.Zen;
import java.lang.ref.WeakReference;

/** Tools sheet: a quiet plugin shelf that opens plugin panels over the editor. */
public final class ToolsOverlay {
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
        final float d = Zen.d(a);

        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(Zen.dp(a, 20), Zen.dp(a, 10), Zen.dp(a, 20), Zen.dp(a, 22));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Zen.SUMI);
        bg.setCornerRadii(new float[]{14 * d, 14 * d, 14 * d, 14 * d, 0, 0, 0, 0});
        bg.setStroke(Math.max(1, (int) d), Zen.LINE);
        root.setBackground(bg);

        // grab handle
        LinearLayout handleRow = new LinearLayout(a);
        handleRow.setGravity(Gravity.CENTER);
        View handle = new View(a);
        handle.setBackground(Zen.box(a, Zen.LINE, 2, 0, 0));
        handleRow.addView(handle, new LinearLayout.LayoutParams(Zen.dp(a, 36), Zen.dp(a, 3)));
        root.addView(handleRow, new LinearLayout.LayoutParams(-1, Zen.dp(a, 12)));

        // header: kanji kicker, serif title, close
        LinearLayout head = new LinearLayout(a);
        head.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout titles = new LinearLayout(a);
        titles.setOrientation(LinearLayout.VERTICAL);
        LinearLayout kick = new LinearLayout(a);
        kick.setGravity(Gravity.CENTER_VERTICAL);
        kick.addView(Zen.text(a, "\u9053\u5177", 13, Zen.SHU, Zen.SERIF_BOLD));
        TextView k2 = Zen.kicker(a, "PLUGIN SHELF", Zen.NEZUMI);
        k2.setPadding(Zen.dp(a, 8), 0, 0, 0);
        kick.addView(k2);
        titles.addView(kick);
        TextView title = Zen.text(a, "Tools", 30, Zen.KINARI, Zen.SERIF);
        title.setPadding(0, Zen.dp(a, 6), 0, 0);
        titles.addView(title);
        head.addView(titles, new LinearLayout.LayoutParams(0, -2, 1f));

        TextView close = Zen.text(a, "\u00d7", 22, Zen.KINARI, Zen.SANS);
        close.setGravity(Gravity.CENTER);
        close.setBackground(Zen.box(a, 0x00000000, 3, Zen.LINE, 1));
        close.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { dialog.dismiss(); }
        });
        head.addView(close, new LinearLayout.LayoutParams(Zen.dp(a, 38), Zen.dp(a, 38)));
        root.addView(head);

        TextView sub = Zen.text(a, "Plugins open as panels over your editor.", 12, Zen.NEZUMI, Zen.SANS);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = Zen.dp(a, 8);
        sp.bottomMargin = Zen.dp(a, 16);
        root.addView(sub, sp);

        // section rule
        LinearLayout sec = new LinearLayout(a);
        sec.setGravity(Gravity.CENTER_VERTICAL);
        TextView sk = Zen.text(a, "\u62E1\u5F35", 12, Zen.SHU, Zen.SERIF_BOLD);
        sec.addView(sk);
        TextView se = Zen.kicker(a, "PLUGINS", Zen.NEZUMI);
        se.setPadding(Zen.dp(a, 8), 0, Zen.dp(a, 10), 0);
        sec.addView(se);
        View rule = new View(a);
        rule.setBackgroundColor(Zen.LINE);
        sec.addView(rule, new LinearLayout.LayoutParams(0, Math.max(1, Zen.dp(a, 1) / 2 + 1), 1f));
        LinearLayout.LayoutParams secp = new LinearLayout.LayoutParams(-1, -2);
        secp.bottomMargin = Zen.dp(a, 12);
        root.addView(sec, secp);

        ScrollView scroll = new ScrollView(a);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout list = new LinearLayout(a);
        list.setOrientation(LinearLayout.VERTICAL);
        list.addView(pluginRow(a, "\u8272", "Palette Lab", "COLOUR  \u00b7  DETECT  \u00b7  PALETTES",
                "Scans your live preview, finds the shapes and colours in it, then builds about 1,400 matching palettes. Export as ASE, HEX, CSS or After Effects.",
                "Open", new View.OnClickListener() {
                    @Override public void onClick(View v) { dialog.dismiss(); openPaletteLab(a); }
                }));
        list.addView(emptySlot(a));
        scroll.addView(list);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, -2));

        TextView foot = Zen.text(a, "Panels float over the editor. Your project and timeline are never touched.", 10, Zen.NEZUMI, Zen.SANS);
        foot.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1, -2);
        fp.topMargin = Zen.dp(a, 14);
        root.addView(foot, fp);

        dialog.setContentView(root);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override public void onDismiss(DialogInterface x) {
                if (currentDialog == dialog) currentDialog = null;
            }
        });

        Window w = dialog.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(0));
            w.setLayout(-1, -2);
            w.setGravity(Gravity.BOTTOM);
            WindowManager.LayoutParams lp = w.getAttributes();
            lp.dimAmount = 0.55f;
            w.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            w.setAttributes(lp);
            w.setWindowAnimations(android.R.style.Animation_InputMethod);
        }
        dialog.show();
    }

    private static View pluginRow(Activity a, String glyph, String name, String tag, String desc,
                                  String button, View.OnClickListener click) {
        LinearLayout row = new LinearLayout(a);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(Zen.dp(a, 14), Zen.dp(a, 14), Zen.dp(a, 14), Zen.dp(a, 14));
        row.setBackground(Zen.box(a, Zen.SUMI2, 4, Zen.LINE, 1));
        row.setOnClickListener(click);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(-1, -2);
        rlp.bottomMargin = Zen.dp(a, 10);
        row.setLayoutParams(rlp);

        TextView seal = Zen.hanko(a, glyph, 44);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(Zen.dp(a, 44), Zen.dp(a, 44));
        ip.gravity = Gravity.TOP;
        row.addView(seal, ip);

        LinearLayout col = new LinearLayout(a);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(Zen.dp(a, 14), 0, Zen.dp(a, 10), 0);
        col.addView(Zen.text(a, name, 18, Zen.KINARI, Zen.SERIF_BOLD));
        TextView tg = Zen.kicker(a, tag, Zen.SHU);
        tg.setTextSize(8);
        tg.setPadding(0, Zen.dp(a, 4), 0, Zen.dp(a, 6));
        col.addView(tg);
        TextView dd = Zen.text(a, desc, 12, Zen.NEZUMI, Zen.SANS);
        dd.setLineSpacing(0, 1.2f);
        col.addView(dd);
        row.addView(col, new LinearLayout.LayoutParams(0, -2, 1f));

        TextView btn = Zen.button(a, button, true);
        btn.setOnClickListener(click);
        row.addView(btn, new LinearLayout.LayoutParams(-2, -2));
        return row;
    }

    /** A dashed, empty slot: room for the next plugin. */
    private static View emptySlot(Activity a) {
        LinearLayout row = new LinearLayout(a);
        row.setGravity(Gravity.CENTER);
        row.setPadding(Zen.dp(a, 14), Zen.dp(a, 16), Zen.dp(a, 14), Zen.dp(a, 16));
        GradientDrawable g = new GradientDrawable();
        g.setColor(0x00000000);
        g.setCornerRadius(4 * Zen.d(a));
        g.setStroke(Math.max(1, Zen.dp(a, 1)), Zen.LINE, 5 * Zen.d(a), 4 * Zen.d(a));
        row.setBackground(g);
        TextView soon = Zen.text(a, "\u8FD1\u65E5", 13, Zen.NEZUMI, Zen.SERIF_BOLD);
        row.addView(soon);
        TextView t = Zen.text(a, "More plugins will rest here", 12, Zen.NEZUMI, Zen.SANS);
        t.setPadding(Zen.dp(a, 10), 0, 0, 0);
        row.addView(t);
        return row;
    }
}
