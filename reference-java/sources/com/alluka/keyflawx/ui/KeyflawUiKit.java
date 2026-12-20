package com.alluka.keyflawx.ui;

import android.R;
import android.app.Activity;
import android.app.ActivityThread;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.DtCPkAhvHS;
import defpackage.MPkTA3x;
import defpackage.SpeIa36AK;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class KeyflawUiKit {
    public static volatile int CGCJaHsiIM = -1;
    public static volatile int GKq38MfC = 0;
    public static volatile int GNJJJSAf = -2697514;
    public static volatile int UHRdfFZU = -15724526;
    public static volatile int VjuiSz15 = -1;
    public static volatile int gF9zmS4 = -14540254;

    public static final TextView CGCJaHsiIM(Context context, DisplayMetrics displayMetrics, String str, String str2, float f, float f2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setContentDescription(str2);
        textView.setTextColor(UHRdfFZU);
        textView.setTextSize(2, 14.5f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setClickable(true);
        textView.setFocusable(true);
        int UHRdfFZU2 = UHRdfFZU(displayMetrics, f);
        textView.setMinimumHeight(UHRdfFZU2);
        textView.setMinHeight(UHRdfFZU2);
        textView.setPadding(UHRdfFZU(displayMetrics, 16.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 16.0f), UHRdfFZU(displayMetrics, 8.0f));
        textView.setBackground(sJLpDVHI(displayMetrics, VjuiSz15, GNJJJSAf, GNJJJSAf, CGCJaHsiIM, f2));
        return textView;
    }

    public static final boolean GKq38MfC(Context context) {
        if (context == null) {
            try {
                context = ActivityThread.currentApplication();
            } catch (Throwable unused) {
            }
        }
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("keyflow_settings", 0);
            String string = sharedPreferences != null ? sharedPreferences.getString("language", null) : null;
            if (string != null) {
                String lowerCase = DtCPkAhvHS.YlnM712G(string).toString().toLowerCase(Locale.ROOT);
                SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0 && !SpeIa36AK.oS1pctgTVU("system", "auto", "default", "device").contains(lowerCase)) {
                    if (!lowerCase.equals("id") && !lowerCase.equals("in") && !lowerCase.equals("indonesian") && !DtCPkAhvHS.Zzys6L4(lowerCase, "id-") && !DtCPkAhvHS.Zzys6L4(lowerCase, "id_") && !DtCPkAhvHS.Zzys6L4(lowerCase, "in-")) {
                        if (!DtCPkAhvHS.Zzys6L4(lowerCase, "in_")) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        String language = Locale.getDefault().getLanguage();
        return DtCPkAhvHS.G6qHT2S(language, "id") || DtCPkAhvHS.G6qHT2S(language, "in");
    }

    public static final View GNJJJSAf(Activity activity, DisplayMetrics displayMetrics) {
        View view = new View(activity);
        view.setBackgroundColor(-14013910);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, Math.max(1, UHRdfFZU(displayMetrics, 1.0f))));
        return view;
    }

    public static final void IIZXRTC(TextView textView, DisplayMetrics displayMetrics, int i, int i2) {
        textView.setTextColor(i2);
        textView.setTextSize(2, 10.5f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setPadding(UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 3.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 3.0f));
        textView.setBackground(c3kDDFvK3(displayMetrics, i, 0, 99.0f, MPkTA3x.ezDzCv6));
    }

    public static final GradientDrawable PQeTSVc(DisplayMetrics displayMetrics, int i, int i2, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        float applyDimension = TypedValue.applyDimension(1, f, displayMetrics);
        gradientDrawable.setCornerRadii(new float[]{applyDimension, applyDimension, applyDimension, applyDimension, MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6});
        if (i2 != 0) {
            gradientDrawable.setStroke(Math.max(1, UHRdfFZU(displayMetrics, 1.0f)), i2);
        }
        return gradientDrawable;
    }

    public static final int UHRdfFZU(DisplayMetrics displayMetrics, float f) {
        return SpeIa36AK.DPcYq08IPM(TypedValue.applyDimension(1, f, displayMetrics));
    }

    public static final StateListDrawable VjuiSz15(int i, int i2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    public static final void be1UVu8(TextView textView, DisplayMetrics displayMetrics, boolean z) {
        if (z) {
            textView.setTextColor(UHRdfFZU);
            textView.setTypeface(Typeface.SANS_SERIF, 1);
            textView.setBackground(sJLpDVHI(displayMetrics, VjuiSz15, GNJJJSAf, GNJJJSAf, CGCJaHsiIM, 10.0f));
        } else {
            textView.setTextColor(-855310);
            textView.setTypeface(Typeface.SANS_SERIF, 0);
            textView.setBackground(sJLpDVHI(displayMetrics, -14540254, -14013910, -14013910, -9276814, 10.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r8 > defpackage.MPkTA3x.ezDzCv6) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final GradientDrawable c3kDDFvK3(DisplayMetrics displayMetrics, int i, int i2, float f, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f, displayMetrics));
        if (ThemeColorManager.wMfnL4Ss()) {
            if (i == VjuiSz15 && (i2 == 0 || f2 <= MPkTA3x.ezDzCv6 || ThemeColorManager.DPcYq08IPM(i2))) {
                f2 = 1.0f;
            } else if (i2 == VjuiSz15) {
            }
            i2 = -1;
        }
        if (i2 != 0 && f2 > MPkTA3x.ezDzCv6) {
            gradientDrawable.setStroke(Math.max(1, UHRdfFZU(displayMetrics, f2)), i2);
        }
        return gradientDrawable;
    }

    public static final float computeTimelineBottomClearanceDp(float f, int i, float f2, String str, boolean z) {
        if (z || str == null || f2 <= MPkTA3x.ezDzCv6) {
            return f;
        }
        return Math.min(960.0f, Math.max(f, Math.max(i > 0 ? (i / f2) + 16.0f : 0.0f, Math.max(MPkTA3x.ezDzCv6, (GKq38MfC > 0 ? GKq38MfC / f2 : 360.0f) - 24.0f))));
    }

    public static final TextView gF9zmS4(Context context, DisplayMetrics displayMetrics, String str, String str2, float f, float f2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setContentDescription(str2);
        textView.setTextColor(-855310);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setClickable(true);
        textView.setFocusable(true);
        int UHRdfFZU2 = UHRdfFZU(displayMetrics, f);
        textView.setMinimumHeight(UHRdfFZU2);
        textView.setMinHeight(UHRdfFZU2);
        textView.setPadding(UHRdfFZU(displayMetrics, 14.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 14.0f), UHRdfFZU(displayMetrics, 8.0f));
        textView.setBackground(sJLpDVHI(displayMetrics, -15461356, -14540254, -14013910, -9276814, f2));
        return textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if (com.alluka.keyflawx.ui.ThemeColorManager.DPcYq08IPM(r8) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r8 == com.alluka.keyflawx.ui.KeyflawUiKit.VjuiSz15) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final StateListDrawable sJLpDVHI(DisplayMetrics displayMetrics, int i, int i2, int i3, int i4, float f) {
        if (ThemeColorManager.wMfnL4Ss()) {
            if (i == VjuiSz15) {
                if (i3 == 0 || ThemeColorManager.DPcYq08IPM(i3)) {
                    i3 = -1;
                }
                if (i4 != 0) {
                }
                i4 = -1;
            } else if (i3 == VjuiSz15) {
                i3 = -1;
            }
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        float applyDimension = TypedValue.applyDimension(1, f, displayMetrics);
        int max = Math.max(1, UHRdfFZU(displayMetrics, 1.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(applyDimension);
        if (i4 != 0) {
            gradientDrawable.setStroke(max, i4);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(applyDimension);
        gradientDrawable2.setStroke(Math.max(1, UHRdfFZU(displayMetrics, 1.5f)), ThemeColorManager.iAaOLnv());
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i);
        gradientDrawable3.setCornerRadius(applyDimension);
        if (i3 != 0) {
            gradientDrawable3.setStroke(max, i3);
        }
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        return stateListDrawable;
    }

    public static final void setTimelineViewportHeightPx(int i) {
        if (i > 0) {
            GKq38MfC = i;
        }
    }
}
