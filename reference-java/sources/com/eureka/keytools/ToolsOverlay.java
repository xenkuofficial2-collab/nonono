package com.eureka.keytools;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class ToolsOverlay {
    private static final int ACCENT = -6443521;
    private static final int BG = -15723751;
    private static final int BORDER = -13616310;
    private static final int MUTED = -5589821;
    private static final String RELIGHT_URL = "https://raw.githubusercontent.com/ummlsjnjans/plugins/main/Relight_Lite_Studio/Relight_Lite_Studio_1.0.0.kfplug";
    private static final int SURFACE = -14999510;
    private static final int SURFACE_ALT = -14670027;
    private static final int TEXT = -788998;
    private static WeakReference<Activity> activityRef = new WeakReference<>(null);
    private static Dialog currentDialog;

    private ToolsOverlay() {
    }

    public static void attach(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            activityRef = new WeakReference<>(activity);
        }
    }

    public static void show() {
        final Activity activity = activityRef.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.eureka.keytools.ToolsOverlay.1
            @Override // java.lang.Runnable
            public void run() {
                ToolsOverlay.showOnUiThread(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showOnUiThread(final Activity activity) {
        if (activity.isFinishing()) {
            return;
        }
        if (currentDialog != null && currentDialog.isShowing()) {
            currentDialog.dismiss();
        }
        final Dialog dialog = new Dialog(activity);
        currentDialog = dialog;
        dialog.requestWindowFeature(1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(activity, 17), dp(activity, 17), dp(activity, 17), dp(activity, 13));
        linearLayout.setBackground(panel(BG, dp(activity, 22), BORDER, dp(activity, 1)));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setGravity(17);
        linearLayout3.setBackground(panel(-14077366, dp(activity, 12), -12036232, dp(activity, 1)));
        TextView text = text(activity, "FX", 13, ACCENT, true);
        text.setGravity(17);
        linearLayout3.addView(text);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(dp(activity, 42), dp(activity, 42)));
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(dp(activity, 11), 0, 0, 0);
        TextView text2 = text(activity, "EDITOR WORKSPACE", 9, MUTED, true);
        text2.setLetterSpacing(0.15f);
        TextView text3 = text(activity, "Tools", 25, TEXT, true);
        text3.setPadding(0, dp(activity, 2), 0, 0);
        linearLayout4.addView(text2);
        linearLayout4.addView(text3);
        linearLayout2.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView text4 = text(activity, "×", 25, TEXT, false);
        text4.setGravity(17);
        text4.setBackground(panel(SURFACE_ALT, dp(activity, 12), BORDER, dp(activity, 1)));
        text4.setOnClickListener(new View.OnClickListener() { // from class: com.eureka.keytools.ToolsOverlay.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        linearLayout2.addView(text4, new LinearLayout.LayoutParams(dp(activity, 40), dp(activity, 40)));
        linearLayout.addView(linearLayout2);
        View text5 = text(activity, "Depth, background removal and lighting workflows.", 12, MUTED, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(activity, 11);
        layoutParams.bottomMargin = dp(activity, 15);
        linearLayout.addView(text5, layoutParams);
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(false);
        scrollView.setClipToPadding(false);
        LinearLayout linearLayout5 = new LinearLayout(activity);
        linearLayout5.setOrientation(1);
        linearLayout5.addView(moduleCard(activity, "01  /  DEPTH", "Depth", "STILL IMAGE  ·  DETAILED", "Depth Anything V2 Small is used for the Detailed model. It is a higher-capacity relative-depth model intended to improve fine structure; it does not measure real-world metres.", "VIDEO PREVIEW  ·  REALTIME", "Keep Realtime selected while editing video. The existing 256 × 256 fast model stays in place, and the editor can reuse depth when nearby frames are almost identical. Detailed depth on every frame can reduce playback speed on Mali-G52.", "Manage effect suites", new View.OnClickListener() { // from class: com.eureka.keytools.ToolsOverlay.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
                ToolsOverlay.openNativeSuiteManager(activity);
            }
        }));
        linearLayout5.addView(moduleCard(activity, "02  /  CUTOUT", "Background Remover", "IMAGE LAYERS", "Use the built-in Interactive Segmenter to tap or mark the subject and create a selection mask. Then use AI Matte Refine to clean its edge.", "VIDEO LAYERS", "Use the native Roto Brush: paint the subject and background, then choose Track whole clip. This is the existing temporal video workflow; it is not an automatic remover for every arbitrary object.", "Open cutout effects", new View.OnClickListener() { // from class: com.eureka.keytools.ToolsOverlay.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
                ToolsOverlay.openNativeSuiteManager(activity);
            }
        }));
        linearLayout5.addView(moduleCard(activity, "03  /  LIGHTING", "Relight Lite", "IMAGE + VIDEO LAYERS  ·  ONE GPU PASS", "13 controls for light direction, height, colour, ambient fill, specular and rim. The fast 2.5D shader derives shape cues from image luminance; it is not true depth-geometry relighting.", "INSTALL", "Get Relight Lite Studio 1.0.0, then open Settings → Plugins → Install from file. After installation, add Relight Lite from the Plugin shelf.", "Get Relight Lite plugin", new View.OnClickListener() { // from class: com.eureka.keytools.ToolsOverlay.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ToolsOverlay.openRelightDownload(activity);
            }
        }));
        scrollView.addView(linearLayout5);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        View view = new View(activity);
        view.setBackgroundColor(BORDER);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dp(activity, 1));
        layoutParams2.topMargin = dp(activity, 13);
        layoutParams2.bottomMargin = dp(activity, 9);
        linearLayout.addView(view, layoutParams2);
        TextView text6 = text(activity, "Your current project and timeline are left unchanged. Rendering starts only after you apply an effect.", 10, MUTED, false);
        text6.setGravity(17);
        text6.setLineSpacing(dp(activity, 2), 1.0f);
        linearLayout.addView(text6);
        dialog.setContentView(linearLayout);
        dialog.setCancelable(true);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.eureka.keytools.ToolsOverlay.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (ToolsOverlay.currentDialog == dialog) {
                    Dialog unused = ToolsOverlay.currentDialog = null;
                }
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.64f;
            window.setAttributes(attributes);
        }
        dialog.show();
        if (window != null) {
            window.setLayout(Math.max(Math.min(activity.getResources().getDisplayMetrics().widthPixels - dp(activity, 24), dp(activity, 540)), dp(activity, 280)), (int) (activity.getResources().getDisplayMetrics().heightPixels * 0.88f));
        }
    }

    private static View moduleCard(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, View.OnClickListener onClickListener) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(activity, 14), dp(activity, 13), dp(activity, 14), dp(activity, 13));
        linearLayout.setBackground(panel(SURFACE, dp(activity, 15), BORDER, dp(activity, 1)));
        TextView text = text(activity, str, 9, ACCENT, true);
        text.setLetterSpacing(0.11f);
        linearLayout.addView(text);
        TextView text2 = text(activity, str2, 18, TEXT, true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(activity, 3);
        linearLayout.addView(text2, layoutParams);
        addInfoBlock(activity, linearLayout, str3, str4, true);
        addInfoBlock(activity, linearLayout, str5, str6, false);
        TextView text3 = text(activity, str7 + "   ›", 12, -15591646, true);
        text3.setGravity(17);
        text3.setPadding(dp(activity, 12), dp(activity, 11), dp(activity, 12), dp(activity, 11));
        text3.setBackground(panel(ACCENT, dp(activity, 10), ACCENT, 0));
        text3.setClickable(true);
        text3.setFocusable(true);
        text3.setOnClickListener(onClickListener);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(activity, 12);
        linearLayout.addView(text3, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = dp(activity, 10);
        linearLayout.setLayoutParams(layoutParams3);
        return linearLayout;
    }

    private static void addInfoBlock(Activity activity, LinearLayout linearLayout, String str, String str2, boolean z) {
        TextView text = text(activity, str, 9, ACCENT, true);
        text.setLetterSpacing(0.08f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(activity, z ? 10 : 9);
        linearLayout.addView(text, layoutParams);
        TextView text2 = text(activity, str2, 11, MUTED, false);
        text2.setLineSpacing(dp(activity, 2), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(activity, 3);
        linearLayout.addView(text2, layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void openNativeSuiteManager(Activity activity) {
        try {
            Class<?> cls = Class.forName("com.alluka.keyflawx.effects.loader.SuiteOnClick");
            cls.getMethod("f6rOkeW", new Class[0]).invoke(cls.getField("INSTANCE").get(null), new Object[0]);
        } catch (Throwable th) {
            Toast.makeText(activity, "Effect Suites is unavailable in this build.", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void openRelightDownload(Activity activity) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(RELIGHT_URL));
            intent.addFlags(268435456);
            activity.startActivity(intent);
            Toast.makeText(activity, "Downloaded file: Relight_Lite_Studio_1.0.0.kfplug. Install it in Settings → Plugins → Install from file.", 1).show();
        } catch (Throwable th) {
            showRelightInstallGuide(activity);
        }
    }

    private static void showRelightInstallGuide(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(activity, 20), dp(activity, 18), dp(activity, 20), dp(activity, 16));
        linearLayout.setBackground(panel(BG, dp(activity, 18), BORDER, dp(activity, 1)));
        linearLayout.addView(text(activity, "Install Relight Lite", 19, TEXT, true));
        TextView text = text(activity, "1. Download Relight_Lite_Studio_1.0.0.kfplug from the project repository.\n\n2. Open Settings → Plugins → Install from file.\n\n3. Select the .kfplug file.\n\n4. Add Relight Lite from the Plugin shelf on an image or video layer.", 12, MUTED, false);
        text.setLineSpacing(dp(activity, 3), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(activity, 10);
        linearLayout.addView(text, layoutParams);
        TextView text2 = text(activity, "Done", 13, -15591646, true);
        text2.setGravity(17);
        text2.setPadding(dp(activity, 12), dp(activity, 10), dp(activity, 12), dp(activity, 10));
        text2.setBackground(panel(ACCENT, dp(activity, 10), ACCENT, 0));
        text2.setOnClickListener(new View.OnClickListener() { // from class: com.eureka.keytools.ToolsOverlay.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(activity, 15);
        linearLayout.addView(text2, layoutParams2);
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        dialog.show();
    }

    private static TextView text(Activity activity, String str, int i, int i2, boolean z) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        textView.setTypeface(Typeface.create("sans-serif", z ? 1 : 0));
        textView.setIncludeFontPadding(true);
        return textView;
    }

    private static GradientDrawable panel(int i, float f, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        if (i3 > 0) {
            gradientDrawable.setStroke(i3, i2);
        }
        return gradientDrawable;
    }

    private static int dp(Activity activity, int i) {
        return (int) ((i * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
