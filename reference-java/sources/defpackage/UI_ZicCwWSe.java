package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class UI_ZicCwWSe implements OeH2scV0n {
    public final Context VjuiSz15;

    public UI_ZicCwWSe(Context context) {
        this.VjuiSz15 = context;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Context context = this.VjuiSz15;
        ThemeColorManager themeColorManager = ThemeColorManager.VjuiSz15;
        Activity G6qHT2S = ThemeColorManager.G6qHT2S(context);
        if (G6qHT2S != null && !G6qHT2S.isFinishing() && !G6qHT2S.isDestroyed() && !G6qHT2S.isFinishing() && !G6qHT2S.isDestroyed()) {
            WeakReference weakReference = MLInfer_YEM40JkT.GNJJJSAf;
            Dialog dialog = weakReference != null ? (Dialog) weakReference.get() : null;
            if (dialog != null && dialog.isShowing()) {
                try {
                    dialog.dismiss();
                } catch (Throwable unused) {
                }
            }
            MLInfer_YEM40JkT.GNJJJSAf = null;
            final DisplayMetrics displayMetrics = G6qHT2S.getResources().getDisplayMetrics();
            final boolean GKq38MfC = KeyflawUiKit.GKq38MfC(G6qHT2S);
            ThemeColorManager.VjuiSz15.hwGIq43();
            int i = ThemeColorManager.UHRdfFZU;
            final float[] fArr = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
            Color.colorToHSV((-16777216) | i, fArr);
            final Dialog dialog2 = new Dialog(G6qHT2S, R.style.Theme.Translucent.NoTitleBar);
            dialog2.requestWindowFeature(1);
            dialog2.setCanceledOnTouchOutside(true);
            Window window = dialog2.getWindow();
            if (window != null) {
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(new ColorDrawable(-1728053248));
                window.addFlags(2);
                window.setDimAmount(0.55f);
            }
            FrameLayout frameLayout = new FrameLayout(G6qHT2S);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setOnClickListener(new UI_J2BdU9Gt(dialog2, 3));
            LinearLayout linearLayout = new LinearLayout(G6qHT2S);
            linearLayout.setOrientation(1);
            linearLayout.setBackground(KeyflawUiKit.PQeTSVc(displayMetrics, -15987700, -14013910, 20.0f));
            linearLayout.setClickable(true);
            linearLayout.setFocusable(true);
            linearLayout.setOnClickListener(new UI_rXuU0aTj(0));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
            layoutParams.topMargin = Math.max(KeyflawUiKit.UHRdfFZU(displayMetrics, 36.0f), SpeIa36AK.DPcYq08IPM(displayMetrics.heightPixels * 0.12f));
            linearLayout.setLayoutParams(layoutParams);
            View view = new View(G6qHT2S);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-12698050);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 2.0f, displayMetrics));
            view.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 36.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 4.0f));
            layoutParams2.gravity = 1;
            layoutParams2.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            layoutParams2.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            view.setLayoutParams(layoutParams2);
            linearLayout.addView(view);
            LinearLayout linearLayout2 = new LinearLayout(G6qHT2S);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f));
            LinearLayout linearLayout3 = new LinearLayout(G6qHT2S);
            linearLayout3.setOrientation(1);
            linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView = new TextView(G6qHT2S);
            textView.setText(GKq38MfC ? "Warna Utama" : "Primary Color");
            textView.setTextColor(-1);
            textView.setTextSize(2, 16.5f);
            Typeface typeface = Typeface.SANS_SERIF;
            textView.setTypeface(typeface, 1);
            linearLayout3.addView(textView);
            TextView textView2 = new TextView(G6qHT2S);
            textView2.setText(GKq38MfC ? "Pilih warna aksen aplikasi dengan HSV / HSB" : "Choose the app accent color using HSV / HSB");
            textView2.setTextColor(-7303024);
            textView2.setTextSize(2, 12.0f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
            textView2.setLayoutParams(layoutParams3);
            linearLayout3.addView(textView2);
            linearLayout2.addView(linearLayout3);
            int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, 32.0f);
            int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics, 15.0f);
            FrameLayout frameLayout2 = new FrameLayout(G6qHT2S);
            frameLayout2.setContentDescription(GKq38MfC ? "Tutup" : "Close");
            frameLayout2.setBackground(KeyflawUiKit.VjuiSz15(-15461356, -14540254));
            frameLayout2.addView(new Graphics_iJuSCbeMzi(G6qHT2S, 2, -3487030), new FrameLayout.LayoutParams(UHRdfFZU2, UHRdfFZU2, 17));
            frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU, UHRdfFZU));
            frameLayout2.setOnClickListener(new UI_J2BdU9Gt(dialog2, 6));
            linearLayout2.addView(frameLayout2);
            linearLayout.addView(linearLayout2);
            ScrollView scrollView = new ScrollView(G6qHT2S);
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(1);
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            LinearLayout linearLayout4 = new LinearLayout(G6qHT2S);
            linearLayout4.setOrientation(1);
            linearLayout4.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f));
            LinearLayout linearLayout5 = new LinearLayout(G6qHT2S);
            linearLayout5.setOrientation(1);
            int UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f);
            linearLayout5.setPadding(UHRdfFZU3, UHRdfFZU3, UHRdfFZU3, UHRdfFZU3);
            linearLayout5.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -16250872, -14013910, 14.0f, 1.0f));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f);
            linearLayout5.setLayoutParams(layoutParams4);
            LinearLayout linearLayout6 = new LinearLayout(G6qHT2S);
            linearLayout6.setOrientation(0);
            linearLayout6.setGravity(16);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 178.0f));
            layoutParams5.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            linearLayout6.setLayoutParams(layoutParams5);
            Graphics_zkKLp8FD5O zkklp8fd5o = new Graphics_zkKLp8FD5O(G6qHT2S, fArr);
            zkklp8fd5o.setContentDescription(GKq38MfC ? "Area Saturasi dan Kecerahan" : "Saturation and Brightness picker");
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -1, 1.0f);
            layoutParams6.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            zkklp8fd5o.setLayoutParams(layoutParams6);
            linearLayout6.addView(zkklp8fd5o);
            Graphics_HYThTF0 hYThTF0 = new Graphics_HYThTF0(G6qHT2S, fArr);
            hYThTF0.setContentDescription(GKq38MfC ? "Penggeser Warna Hue" : "Hue slider");
            hYThTF0.setLayoutParams(new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 28.0f), -1));
            linearLayout6.addView(hYThTF0);
            linearLayout5.addView(linearLayout6);
            LinearLayout linearLayout7 = new LinearLayout(G6qHT2S);
            linearLayout7.setOrientation(0);
            linearLayout7.setGravity(16);
            int UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(displayMetrics, 38.0f);
            View view2 = new View(G6qHT2S);
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(UHRdfFZU4, UHRdfFZU4);
            layoutParams7.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            view2.setLayoutParams(layoutParams7);
            linearLayout7.addView(view2);
            TextView textView3 = new TextView(G6qHT2S);
            textView3.setTextSize(2, 13.5f);
            Typeface typeface2 = Typeface.MONOSPACE;
            textView3.setTypeface(typeface2, 1);
            textView3.setTextColor(-1);
            textView3.setGravity(16);
            textView3.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), 0);
            textView3.setClickable(true);
            textView3.setFocusable(true);
            textView3.setContentDescription(GKq38MfC ? "Ketuk untuk masukkan kode HEX" : "Tap to enter HEX color");
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, UHRdfFZU4, 1.0f);
            layoutParams8.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            textView3.setLayoutParams(layoutParams8);
            linearLayout7.addView(textView3);
            TextView textView4 = new TextView(G6qHT2S);
            linearLayout7.addView(textView4);
            linearLayout5.addView(linearLayout7);
            TextView textView5 = new TextView(G6qHT2S);
            textView5.setTextColor(-7303024);
            textView5.setTextSize(2, 11.2f);
            textView5.setTypeface(typeface2, 0);
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams9.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            textView5.setLayoutParams(layoutParams9);
            linearLayout5.addView(textView5);
            linearLayout4.addView(linearLayout5);
            LinearLayout linearLayout8 = new LinearLayout(G6qHT2S);
            linearLayout8.setOrientation(0);
            linearLayout8.setGravity(16);
            linearLayout8.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f));
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams10.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f);
            linearLayout8.setLayoutParams(layoutParams10);
            TextView textView6 = new TextView(G6qHT2S);
            textView6.setText(GKq38MfC ? "Proyek Baru" : "New Project");
            textView6.setTextSize(2, 11.0f);
            textView6.setTypeface(typeface, 1);
            textView6.setGravity(17);
            textView6.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f));
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams11.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            textView6.setLayoutParams(layoutParams11);
            linearLayout8.addView(textView6);
            TextView textView7 = new TextView(G6qHT2S);
            textView7.setText("KeyflawX");
            textView7.setTextSize(2, 11.0f);
            textView7.setTypeface(typeface, 1);
            textView7.setGravity(17);
            textView7.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f));
            LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams12.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            textView7.setLayoutParams(layoutParams12);
            linearLayout8.addView(textView7);
            View view3 = new View(G6qHT2S);
            view3.setLayoutParams(new FrameLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 60.0f), -1));
            FrameLayout frameLayout3 = new FrameLayout(G6qHT2S);
            frameLayout3.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -14540254, 0, 99.0f, TimelineKeyframeEngine.ezDzCv6));
            frameLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f), 1.0f));
            frameLayout3.addView(view3);
            linearLayout8.addView(frameLayout3);
            linearLayout4.addView(linearLayout8);
            String str = GKq38MfC ? "PRESET CEPAT" : "QUICK PRESETS";
            TextView textView8 = new TextView(G6qHT2S);
            textView8.setText(str);
            textView8.setTextColor(-3487030);
            textView8.setTextSize(2, 12.0f);
            textView8.setTypeface(typeface, 1);
            textView8.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f));
            linearLayout4.addView(textView8);
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(G6qHT2S);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams13.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 4.0f);
            horizontalScrollView.setLayoutParams(layoutParams13);
            LinearLayout linearLayout9 = new LinearLayout(G6qHT2S);
            linearLayout9.setOrientation(0);
            linearLayout9.setGravity(16);
            int UHRdfFZU5 = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
            linearLayout9.setPadding(UHRdfFZU5, UHRdfFZU5, UHRdfFZU5, UHRdfFZU5);
            FrameLayout[] frameLayoutArr = new FrameLayout[12];
            TextView gF9zmS4 = KeyflawUiKit.gF9zmS4(G6qHT2S, displayMetrics, "Reset", GKq38MfC ? "Reset ke warna default putih" : "Reset to default white", 44.0f, 12.0f);
            TextView CGCJaHsiIM = KeyflawUiKit.CGCJaHsiIM(G6qHT2S, displayMetrics, GKq38MfC ? "Simpan" : "Save", GKq38MfC ? "Simpan warna utama" : "Save primary color", 44.0f, 12.0f);
            Graphics_HYThTF0 hYThTF02 = hYThTF0;
            final UI_fgJIMVI fgjimvi = new UI_fgJIMVI(fArr, view2, displayMetrics, textView3, GKq38MfC, textView5, i, textView4, linearLayout8, textView6, textView7, view3, frameLayoutArr, CGCJaHsiIM);
            zkklp8fd5o.rebHBOT7M = fgjimvi;
            hYThTF02.hwGIq43 = new Net_hVmNpvfJju(3, zkklp8fd5o, fgjimvi);
            int i2 = 0;
            for (int i3 = 12; i2 < i3; i3 = 12) {
                int i4 = MLInfer_YEM40JkT.VjuiSz15[i2];
                int UHRdfFZU6 = KeyflawUiKit.UHRdfFZU(displayMetrics, 38.0f);
                Graphics_HYThTF0 hYThTF03 = hYThTF02;
                int UHRdfFZU7 = KeyflawUiKit.UHRdfFZU(displayMetrics, 4.0f);
                FrameLayout frameLayout4 = new FrameLayout(G6qHT2S);
                frameLayout4.setPadding(UHRdfFZU7, UHRdfFZU7, UHRdfFZU7, UHRdfFZU7);
                LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(UHRdfFZU6, UHRdfFZU6);
                Graphics_zkKLp8FD5O zkklp8fd5o2 = zkklp8fd5o;
                if (i2 < 11) {
                    layoutParams14.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
                }
                frameLayout4.setLayoutParams(layoutParams14);
                frameLayout4.setClickable(true);
                frameLayout4.setFocusable(true);
                frameLayout4.setContentDescription(ThemeColorManager.TmbWSdE(i4));
                View view4 = new View(G6qHT2S);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(1);
                gradientDrawable2.setColor(i4);
                gradientDrawable2.setStroke(KeyflawUiKit.UHRdfFZU(displayMetrics, 0.8f), 1157627903);
                view4.setBackground(gradientDrawable2);
                frameLayout4.addView(view4, new FrameLayout.LayoutParams(-1, -1));
                frameLayout4.setOnClickListener(new UI_VIhdLyX(i4, fArr, zkklp8fd5o2, hYThTF03, fgjimvi, 0));
                frameLayoutArr[i2] = frameLayout4;
                linearLayout9.addView(frameLayout4);
                i2++;
                zkklp8fd5o = zkklp8fd5o2;
                G6qHT2S = G6qHT2S;
                hYThTF02 = hYThTF03;
            }
            final Graphics_HYThTF0 hYThTF04 = hYThTF02;
            final Graphics_zkKLp8FD5O zkklp8fd5o3 = zkklp8fd5o;
            final Activity activity = G6qHT2S;
            horizontalScrollView.addView(linearLayout9);
            linearLayout4.addView(horizontalScrollView);
            scrollView.addView(linearLayout4);
            linearLayout.addView(scrollView);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: CUinEhNmI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    float[] fArr2 = fArr;
                    int HSVToColor = Color.HSVToColor(fArr2) | (-16777216);
                    final vYYng3je2 vyyng3je2 = new vYYng3je2(fArr2, zkklp8fd5o3, hYThTF04, fgjimvi);
                    final Activity activity2 = activity;
                    final Dialog dialog3 = new Dialog(activity2, R.style.Theme.Translucent.NoTitleBar);
                    dialog3.requestWindowFeature(1);
                    dialog3.setCanceledOnTouchOutside(true);
                    FrameLayout frameLayout5 = new FrameLayout(activity2);
                    frameLayout5.setBackgroundColor(-1728053248);
                    frameLayout5.setOnClickListener(new UI_J2BdU9Gt(dialog3, 4));
                    DisplayMetrics displayMetrics2 = displayMetrics;
                    int min = Math.min(displayMetrics2.widthPixels - KeyflawUiKit.UHRdfFZU(displayMetrics2, 48.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 310.0f));
                    int UHRdfFZU8 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 16.0f);
                    LinearLayout linearLayout10 = new LinearLayout(activity2);
                    linearLayout10.setOrientation(1);
                    linearLayout10.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, -15987700, -12698050, 16.0f, 1.0f));
                    linearLayout10.setPadding(UHRdfFZU8, UHRdfFZU8, UHRdfFZU8, UHRdfFZU8);
                    linearLayout10.setClickable(true);
                    linearLayout10.setLayoutParams(new FrameLayout.LayoutParams(min, -2, 17));
                    TextView textView9 = new TextView(activity2);
                    final boolean Ads_z = GKq38MfC;
                    textView9.setText(Ads_z ? "Masukkan Kode HEX" : "Enter HEX Color");
                    textView9.setTextColor(-1);
                    textView9.setTextSize(2, 15.0f);
                    textView9.setTypeface(Typeface.SANS_SERIF, 1);
                    linearLayout10.addView(textView9);
                    final EditText editText = new EditText(activity2);
                    editText.setText(ThemeColorManager.TmbWSdE(HSVToColor));
                    editText.setSelection(editText.getText().length());
                    editText.setSingleLine(true);
                    editText.setInputType(4097);
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(7)});
                    editText.setTextColor(-1);
                    editText.setHint("#FFFFFF");
                    editText.setHintTextColor(-9276814);
                    editText.setTextSize(2, 16.0f);
                    editText.setTypeface(Typeface.MONOSPACE, 1);
                    editText.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, -16250872, -12698050, 10.0f, 1.0f));
                    editText.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 10.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 10.0f));
                    LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams15.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f);
                    layoutParams15.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 14.0f);
                    editText.setLayoutParams(layoutParams15);
                    linearLayout10.addView(editText);
                    LinearLayout linearLayout11 = new LinearLayout(activity2);
                    linearLayout11.setOrientation(0);
                    View gF9zmS42 = KeyflawUiKit.gF9zmS4(activity2, displayMetrics2, Ads_z ? "Batal" : "Cancel", "Cancel", 40.0f, 10.0f);
                    LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics2, 40.0f), 1.0f);
                    layoutParams16.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 8.0f);
                    gF9zmS42.setLayoutParams(layoutParams16);
                    gF9zmS42.setOnClickListener(new UI_J2BdU9Gt(dialog3, 5));
                    linearLayout11.addView(gF9zmS42);
                    TextView CGCJaHsiIM2 = KeyflawUiKit.CGCJaHsiIM(activity2, displayMetrics2, "OK", "OK", 40.0f, 10.0f);
                    CGCJaHsiIM2.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics2, 40.0f), 1.0f));
                    CGCJaHsiIM2.setOnClickListener(new View.OnClickListener() { // from class: gIZ3nhZfT
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view6) {
                            vYYng3je2 vyyng3je22 = vyyng3je2;
                            Dialog dialog4 = dialog3;
                            String upperCase = DtCPkAhvHS.YlnM712G(editText.getText().toString()).toString().toUpperCase(Locale.US);
                            SpeIa36AK.UHRdfFZU(upperCase, "toUpperCase(...)");
                            if (!DtCPkAhvHS.Zzys6L4(upperCase, "#")) {
                                upperCase = "#".concat(upperCase);
                            }
                            if (upperCase.length() == 7) {
                                try {
                                    vyyng3je22.VjuiSz15(Integer.valueOf(Color.parseColor(upperCase) | (-16777216)));
                                    dialog4.dismiss();
                                    return;
                                } catch (IllegalArgumentException unused2) {
                                }
                            }
                            Toast.makeText(activity2, Ads_z ? "Format HEX harus #RRGGBB" : "Use #RRGGBB format", 0).show();
                        }
                    });
                    linearLayout11.addView(CGCJaHsiIM2);
                    linearLayout10.addView(linearLayout11);
                    frameLayout5.addView(linearLayout10);
                    dialog3.setContentView(frameLayout5);
                    Window window2 = dialog3.getWindow();
                    if (window2 != null) {
                        window2.setLayout(-1, -1);
                        window2.setSoftInputMode(4);
                    }
                    dialog3.show();
                }
            });
            linearLayout.addView(KeyflawUiKit.GNJJJSAf(activity, displayMetrics));
            int UHRdfFZU8 = KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f);
            int UHRdfFZU9 = KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f);
            int UHRdfFZU10 = KeyflawUiKit.UHRdfFZU(displayMetrics, 16.0f);
            LinearLayout linearLayout10 = new LinearLayout(activity);
            linearLayout10.setOrientation(0);
            linearLayout10.setGravity(16);
            linearLayout10.setPadding(UHRdfFZU8, UHRdfFZU9, UHRdfFZU8, UHRdfFZU10);
            LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 44.0f), 1.0f);
            layoutParams15.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            gF9zmS4.setLayoutParams(layoutParams15);
            gF9zmS4.setOnClickListener(new View.OnClickListener() { // from class: cEe4ff6w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    view5.performHapticFeedback(1);
                    float[] fArr2 = fArr;
                    fArr2[0] = 0.0f;
                    fArr2[1] = 0.0f;
                    fArr2[2] = 1.0f;
                    zkklp8fd5o3.invalidate();
                    hYThTF04.invalidate();
                    fgjimvi.run();
                    Toast.makeText(activity, GKq38MfC ? "Direset ke Putih Default (#FFFFFF)" : "Reset to Default White (#FFFFFF)", 0).show();
                }
            });
            linearLayout10.addView(gF9zmS4);
            CGCJaHsiIM.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 44.0f), 1.45f));
            CGCJaHsiIM.setOnClickListener(new View.OnClickListener() { // from class: rnZM1wJCPU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SharedPreferences sharedPreferences;
                    SharedPreferences.Editor edit;
                    SharedPreferences.Editor putInt;
                    float[] fArr2 = fArr;
                    Dialog dialog3 = dialog2;
                    Activity activity2 = activity;
                    boolean Ads_z = GKq38MfC;
                    view5.performHapticFeedback(1);
                    int HSVToColor = Color.HSVToColor(fArr2) | (-16777216);
                    dialog3.dismiss();
                    Toast.makeText(activity2, (Ads_z ? "Warna utama disimpan: " : "Primary color saved: ").concat(ThemeColorManager.TmbWSdE(HSVToColor)), 0).show();
                    ThemeColorManager.UHRdfFZU = HSVToColor;
                    ThemeColorManager themeColorManager2 = ThemeColorManager.VjuiSz15;
                    ThemeColorManager.RgszFzzQd(HSVToColor);
                    ThemeColorManager.GNJJJSAf = true;
                    try {
                        Context b41aE3Xw6x = ThemeColorManager.b41aE3Xw6x(activity2);
                        if (b41aE3Xw6x != null && (sharedPreferences = b41aE3Xw6x.getSharedPreferences("keyflow_settings", 0)) != null && (edit = sharedPreferences.edit()) != null && (putInt = edit.putInt("keyflaw_primary_color_rgb", HSVToColor)) != null) {
                            putInt.commit();
                        }
                    } catch (Throwable unused2) {
                    }
                    ThemeColorManager.VjuiSz15();
                    Activity G6qHT2S2 = ThemeColorManager.G6qHT2S(activity2);
                    if (G6qHT2S2 == null || G6qHT2S2.isFinishing()) {
                        return;
                    }
                    try {
                        G6qHT2S2.recreate();
                        G6qHT2S2.overridePendingTransition(0, 0);
                    } catch (Throwable unused3) {
                    }
                }
            });
            linearLayout10.addView(CGCJaHsiIM);
            linearLayout.addView(linearLayout10);
            frameLayout.setOnApplyWindowInsetsListener(new UI_CSnToLad(linearLayout10, UHRdfFZU8, UHRdfFZU9, UHRdfFZU10, 1));
            fgjimvi.run();
            frameLayout.addView(linearLayout);
            dialog2.setContentView(frameLayout);
            dialog2.setOnKeyListener(new fmLVkaE8t(1));
            MLInfer_YEM40JkT.GNJJJSAf = new WeakReference(dialog2);
            dialog2.show();
            frameLayout.requestApplyInsets();
        }
        return RHta768t.f6rOkeW;
    }
}
