package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import com.alluka.keyflawx.effects.loader.SuiteRegistrar;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_LNEFTzcq1G implements Runnable {
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_LNEFTzcq1G(int i, Object obj) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        UI_mkTB6dO mktb6do;
        int i;
        switch (this.VjuiSz15) {
            case 0:
                ((nbQfuPv) this.GNJJJSAf).getClass();
                Log.w("KeyflawGateManager", "Auth init note: continuing with offline profile fallback");
                return;
            case 1:
                WeakReference weakReference = KeyflawPresetEffectsHelper.VjuiSz15;
                ((TextView) this.GNJJJSAf).setVisibility(8);
                return;
            case 2:
                Graphics_uZ2p6y15w uz2p6y15w = (Graphics_uZ2p6y15w) this.GNJJJSAf;
                if (uz2p6y15w.GKq38MfC < 0 || uz2p6y15w.getParent() == null) {
                    return;
                }
                uz2p6y15w.invalidate();
                return;
            case 3:
                MainActivity.GNJJJSAf((File) this.GNJJJSAf);
                return;
            case 4:
                WeakReference weakReference2 = UI_f3UpLYpsfx.VjuiSz15;
                MainActivity mainActivity = (MainActivity) this.GNJJJSAf;
                if (mainActivity.isFinishing() || mainActivity.getWindow() == null) {
                    return;
                }
                View findViewById = mainActivity.getWindow().getDecorView().findViewById(R.id.content);
                ViewGroup viewGroup = findViewById instanceof FrameLayout ? (FrameLayout) findViewById : null;
                if (viewGroup == null) {
                    return;
                }
                if (viewGroup.findViewWithTag("KeyflawStudioAssistOverlay") != null) {
                    UI_f3UpLYpsfx.c3kDDFvK3();
                    return;
                }
                DisplayMetrics displayMetrics = mainActivity.getResources().getDisplayMetrics();
                FrameLayout frameLayout = new FrameLayout(mainActivity);
                frameLayout.setTag("KeyflawStudioAssistOverlay");
                frameLayout.setClickable(false);
                frameLayout.setFocusable(false);
                int gF9zmS4 = UI_f3UpLYpsfx.gF9zmS4(6, displayMetrics);
                int gF9zmS42 = UI_f3UpLYpsfx.gF9zmS4(10, displayMetrics);
                int gF9zmS43 = UI_f3UpLYpsfx.gF9zmS4(6, displayMetrics);
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.setPadding(gF9zmS42, gF9zmS4, gF9zmS42, gF9zmS4);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-15987700);
                gradientDrawable.setCornerRadius(UI_f3UpLYpsfx.gF9zmS4(14, displayMetrics));
                gradientDrawable.setStroke(UI_f3UpLYpsfx.gF9zmS4(1, displayMetrics), -14013910);
                linearLayout.setBackground(gradientDrawable);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams.topMargin = UI_f3UpLYpsfx.gF9zmS4(48, displayMetrics);
                linearLayout.setLayoutParams(layoutParams);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(mainActivity);
                textView.setText("JOG");
                textView.setTextColor(ThemeColorManager.iAaOLnv());
                textView.setTextSize(2, 12.0f);
                Typeface typeface = Typeface.SANS_SERIF;
                textView.setTypeface(typeface, 1);
                textView.setPadding(UI_f3UpLYpsfx.gF9zmS4(4, displayMetrics), 0, UI_f3UpLYpsfx.gF9zmS4(8, displayMetrics), 0);
                linearLayout.addView(textView);
                UI_f3UpLYpsfx.CGCJaHsiIM = new WeakReference(textView);
                UI_f3UpLYpsfx.UHRdfFZU(mainActivity, displayMetrics, linearLayout, gF9zmS43, "-5F", "Step back 5 frames", -5, false);
                UI_f3UpLYpsfx.gF9zmS4 = new WeakReference(UI_f3UpLYpsfx.UHRdfFZU(mainActivity, displayMetrics, linearLayout, gF9zmS43, "-1F", "Step back 1 frame", -1, true));
                UI_f3UpLYpsfx.UHRdfFZU = new WeakReference(UI_f3UpLYpsfx.UHRdfFZU(mainActivity, displayMetrics, linearLayout, gF9zmS43, "+1F", "Step forward 1 frame", 1, true));
                UI_f3UpLYpsfx.UHRdfFZU(mainActivity, displayMetrics, linearLayout, gF9zmS43, "+5F", "Step forward 5 frames", 5, false);
                Button GNJJJSAf = UI_f3UpLYpsfx.GNJJJSAf(mainActivity, displayMetrics, "Exit", "Exit frame-by-frame jog mode", false);
                GNJJJSAf.setLayoutParams(new LinearLayout.LayoutParams(-2, UI_f3UpLYpsfx.gF9zmS4(44, displayMetrics)));
                GNJJJSAf.setOnClickListener(new UI_rXuU0aTj(1));
                linearLayout.addView(GNJJJSAf);
                frameLayout.addView(linearLayout);
                UI_f3UpLYpsfx.GNJJJSAf = new WeakReference(linearLayout);
                LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setPadding(gF9zmS42, gF9zmS4, gF9zmS42, gF9zmS4);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-15987700);
                gradientDrawable2.setCornerRadius(UI_f3UpLYpsfx.gF9zmS4(14, displayMetrics));
                gradientDrawable2.setStroke(UI_f3UpLYpsfx.gF9zmS4(1, displayMetrics), -14013910);
                linearLayout2.setBackground(gradientDrawable2);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams2.topMargin = UI_f3UpLYpsfx.gF9zmS4(48, displayMetrics);
                linearLayout2.setLayoutParams(layoutParams2);
                linearLayout2.setVisibility(8);
                TextView textView2 = new TextView(mainActivity);
                textView2.setText("1 font selected");
                textView2.setTextColor(-855310);
                textView2.setTextSize(2, 13.0f);
                textView2.setTypeface(typeface, 1);
                textView2.setPadding(UI_f3UpLYpsfx.gF9zmS4(6, displayMetrics), 0, UI_f3UpLYpsfx.gF9zmS4(12, displayMetrics), 0);
                linearLayout2.addView(textView2);
                UI_f3UpLYpsfx.c3kDDFvK3 = new WeakReference(textView2);
                Button GNJJJSAf2 = UI_f3UpLYpsfx.GNJJJSAf(mainActivity, displayMetrics, "Cancel Selection", "Cancel font selection mode", false);
                GNJJJSAf2.setLayoutParams(new LinearLayout.LayoutParams(-2, UI_f3UpLYpsfx.gF9zmS4(44, displayMetrics)));
                GNJJJSAf2.setOnClickListener(new UI_rXuU0aTj(2));
                linearLayout2.addView(GNJJJSAf2);
                frameLayout.addView(linearLayout2);
                UI_f3UpLYpsfx.GKq38MfC = new WeakReference(linearLayout2);
                viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                UI_f3UpLYpsfx.c3kDDFvK3();
                return;
            case 5:
                Activity activity = (Activity) this.GNJJJSAf;
                if (activity != null) {
                    UI_jTFKwsnk9.GNJJJSAf(activity);
                    return;
                }
                return;
            default:
                Uri uri = (Uri) this.GNJJJSAf;
                if (UI_mkTB6dO.CGCJaHsiIM != null) {
                    try {
                        mktb6do = UI_mkTB6dO.VjuiSz15;
                        file = UI_mkTB6dO.GNJJJSAf(uri);
                    } catch (Throwable th) {
                        th = th;
                        file = null;
                    }
                    try {
                        StringBuilder sb = new StringBuilder();
                        RVOPG4v9f be1UVu8 = SpeIa36AK.be1UVu8(file, UI_mkTB6dO.UHRdfFZU(), sb);
                        file.delete();
                        if (be1UVu8 == null) {
                            String sb2 = sb.length() > 0 ? sb.toString() : "Invalid effect suite package (.kfpack missing suite.json or valid shader.glsl).";
                            UI_jTFKwsnk9.CGCJaHsiIM(sb2, true);
                            UI_mkTB6dO.be1UVu8(sb2);
                        } else {
                            synchronized (mktb6do) {
                                try {
                                    ArrayList arrayList = UI_mkTB6dO.gF9zmS4;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            if (SpeIa36AK.GNJJJSAf(((RVOPG4v9f) obj).UHRdfFZU, be1UVu8.UHRdfFZU)) {
                                                i = i2;
                                            } else {
                                                i2++;
                                            }
                                        } else {
                                            i = -1;
                                        }
                                    }
                                    if (i >= 0) {
                                        ArrayList arrayList2 = UI_mkTB6dO.gF9zmS4;
                                        SuiteRegistrar.CGCJaHsiIM((RVOPG4v9f) arrayList2.get(i));
                                        arrayList2.remove(i);
                                    }
                                    UI_mkTB6dO.gF9zmS4.add(be1UVu8);
                                    SuiteRegistrar.GNJJJSAf(be1UVu8);
                                } finally {
                                }
                            }
                            String str = "Installed \"" + be1UVu8.GKq38MfC + "\" (" + be1UVu8.gF9zmS4.size() + " effects).";
                            UI_jTFKwsnk9.CGCJaHsiIM(str, false);
                            UI_mkTB6dO.be1UVu8(str);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (file != null) {
                            File file2 = file.exists() ? file : null;
                            if (file2 != null) {
                                file2.delete();
                            }
                        }
                        String str2 = (file == null ? "Failed to read package file: " : "Failed to import suite: ") + th.getMessage();
                        UI_jTFKwsnk9.CGCJaHsiIM(str2, true);
                        UI_mkTB6dO.be1UVu8(str2);
                        new Handler(Looper.getMainLooper()).post(new UI_rfDOEE8y6(15));
                        return;
                    }
                }
                new Handler(Looper.getMainLooper()).post(new UI_rfDOEE8y6(15));
                return;
        }
    }

    public /* synthetic */ UI_LNEFTzcq1G(nbQfuPv nbqfupv, Exception exc) {
        this.VjuiSz15 = 0;
        this.GNJJJSAf = nbqfupv;
    }
}
