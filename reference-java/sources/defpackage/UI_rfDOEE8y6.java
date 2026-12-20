package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Process;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import com.alluka.keyflawx.effects.loader.SuiteRegistrar;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.PickWhipManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_rfDOEE8y6 implements Runnable {
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_rfDOEE8y6(int i) {
        this.VjuiSz15 = i;
    }

    private final void VjuiSz15() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        View findViewWithTag;
        Context context;
        String sb;
        Button button;
        Button button2;
        TextView textView;
        switch (this.VjuiSz15) {
            case 0:
                PoseTrack_sBdI1DoRUZ.gF9zmS4();
                throw null;
            case 1:
                WeakReference weakReference = KeyflawPresetEffectsHelper.bt1LRXd93;
                TextView textView2 = weakReference != null ? (TextView) weakReference.get() : null;
                if (textView2 == null || textView2.getVisibility() != 0) {
                    return;
                }
                try {
                    textView2.animate().alpha(TimelineKeyframeEngine.ezDzCv6).setDuration(160L).withEndAction(new UI_LNEFTzcq1G(1, textView2)).start();
                    return;
                } catch (Throwable unused) {
                    textView2.setVisibility(8);
                    return;
                }
            case 2:
                PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
                if (GKq38MfC == null || GKq38MfC.isFinishing() || GKq38MfC.getWindow() == null) {
                    return;
                }
                View findViewById = GKq38MfC.getWindow().getDecorView().findViewById(R.id.content);
                if ((findViewById instanceof FrameLayout) && (findViewWithTag = (frameLayout = (FrameLayout) findViewById).findViewWithTag("KeyflawPickWhipOverlay")) != null) {
                    frameLayout.removeView(findViewWithTag);
                }
                Handler handler = UI_jKZ8nzRQhB.VjuiSz15;
                SpeIa36AK.TmbWSdE();
                return;
            case 3:
                if (PickWhipManager.CGCJaHsiIM) {
                    PickWhipManager.G6qHT2S(false);
                }
                if (PickWhipManager.UHRdfFZU) {
                    PickWhipManager.wMfnL4Ss(false);
                }
                if (PickWhipManager.c3kDDFvK3) {
                    PickWhipManager.GEi5BTC(false);
                    return;
                }
                return;
            case 4:
                if (PickWhipManager.YlnM712G == 0) {
                    if (PickWhipManager.CGCJaHsiIM) {
                        PickWhipManager.G6qHT2S(false);
                    }
                    if (PickWhipManager.UHRdfFZU) {
                        PickWhipManager.wMfnL4Ss(false);
                    }
                    if (PickWhipManager.c3kDDFvK3) {
                        PickWhipManager.GEi5BTC(false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Graphics_G5cJYzR g5cJYzR = (Graphics_G5cJYzR) UI_jKZ8nzRQhB.CGCJaHsiIM.get();
                if (g5cJYzR != null) {
                    g5cJYzR.CGCJaHsiIM();
                    return;
                }
                return;
            case 6:
                Graphics_G5cJYzR g5cJYzR2 = (Graphics_G5cJYzR) UI_jKZ8nzRQhB.CGCJaHsiIM.get();
                if (g5cJYzR2 != null) {
                    g5cJYzR2.VjuiSz15();
                    return;
                }
                return;
            case 7:
                return;
            case 8:
                UI_f3UpLYpsfx.c3kDDFvK3();
                return;
            case 9:
                Activity GKq38MfC2 = UI_f3UpLYpsfx.GKq38MfC();
                if (GKq38MfC2 == null || GKq38MfC2.isFinishing() || GKq38MfC2.isFinishing() || GKq38MfC2.isDestroyed()) {
                    return;
                }
                WeakReference weakReference2 = MLInfer_YEM40JkT.CGCJaHsiIM;
                if (weakReference2 != null) {
                    Dialog dialog = (Dialog) weakReference2.get();
                    if (dialog != null && dialog.isShowing()) {
                        try {
                            dialog.dismiss();
                        } catch (Throwable unused2) {
                        }
                    }
                    context = null;
                    MLInfer_YEM40JkT.CGCJaHsiIM = null;
                } else {
                    context = null;
                }
                final boolean GKq38MfC3 = KeyflawUiKit.GKq38MfC(context);
                final DisplayMetrics displayMetrics = GKq38MfC2.getResources().getDisplayMetrics();
                Dialog dialog2 = new Dialog(GKq38MfC2, R.style.Theme.Translucent.NoTitleBar);
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setLayout(-1, -1);
                    window.setBackgroundDrawable(new ColorDrawable(1929379840));
                    window.addFlags(2);
                    window.setDimAmount(0.45f);
                }
                FrameLayout frameLayout2 = new FrameLayout(GKq38MfC2);
                frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout2.setOnClickListener(new UI_J2BdU9Gt(dialog2, 0));
                float f = 16;
                int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, f);
                float f2 = 10;
                int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
                int UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(displayMetrics, f);
                LinearLayout linearLayout = new LinearLayout(GKq38MfC2);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                linearLayout.setPadding(UHRdfFZU, UHRdfFZU2, UHRdfFZU, UHRdfFZU3);
                linearLayout.setBackground(KeyflawUiKit.PQeTSVc(displayMetrics, -15987700, 0, 16.0f));
                linearLayout.setClickable(true);
                linearLayout.setFocusable(true);
                frameLayout2.setOnApplyWindowInsetsListener(new UI_CSnToLad(linearLayout, UHRdfFZU, UHRdfFZU2, UHRdfFZU3, 0));
                View view = new View(GKq38MfC2);
                float f3 = 4;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 36), KeyflawUiKit.UHRdfFZU(displayMetrics, f3));
                layoutParams.gravity = 1;
                layoutParams.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
                view.setLayoutParams(layoutParams);
                view.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -12698050, 0, 99.0f, TimelineKeyframeEngine.ezDzCv6));
                linearLayout.addView(view);
                ArrayList DPcYq08IPM = MotionBlurLayerManager.DPcYq08IPM();
                boolean isEmpty = DPcYq08IPM.isEmpty();
                final boolean Ads_z = !isEmpty;
                if (DPcYq08IPM.isEmpty()) {
                    sb = GKq38MfC3 ? "Tidak ada layer terpilih" : "No layer selected";
                } else if (DPcYq08IPM.size() == 1) {
                    sb = MotionBlurLayerManager.rebHBOT7M((String) DPcYq08IPM.get(0));
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(DPcYq08IPM.size());
                    sb2.append(GKq38MfC3 ? " layer terpilih" : " layers selected");
                    sb = sb2.toString();
                }
                final DataModel_dg5ilKKab dg5ilkkab = new DataModel_dg5ilKKab();
                dg5ilkkab.VjuiSz15 = Ads_z;
                LinearLayout linearLayout2 = new LinearLayout(GKq38MfC2);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                LinearLayout linearLayout3 = new LinearLayout(GKq38MfC2);
                linearLayout3.setOrientation(1);
                linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                TextView textView3 = new TextView(GKq38MfC2);
                textView3.setText("Motion Blur");
                textView3.setTextColor(-1);
                textView3.setTextSize(2, 15.0f);
                Typeface typeface = Typeface.DEFAULT_BOLD;
                textView3.setTypeface(typeface);
                linearLayout3.addView(textView3);
                final TextView textView4 = new TextView(GKq38MfC2);
                textView4.setTextColor(-3487030);
                textView4.setTextSize(2, 12.0f);
                linearLayout3.addView(textView4);
                linearLayout2.addView(linearLayout3);
                final TextView textView5 = new TextView(GKq38MfC2);
                textView5.setTextColor(-1);
                textView5.setTextSize(2, 20.0f);
                textView5.setTypeface(typeface);
                linearLayout2.addView(textView5);
                linearLayout.addView(linearLayout2);
                final TextView textView6 = new TextView(GKq38MfC2);
                float f4 = 32;
                textView6.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, f4), 1.0f));
                textView6.setGravity(17);
                textView6.setTextSize(2, 11.5f);
                textView6.setTypeface(typeface);
                textView6.setText(GKq38MfC3 ? "Per Layer" : "Selected Layer");
                textView6.setEnabled(Ads_z);
                textView6.setAlpha(!isEmpty ? 1.0f : 0.45f);
                TextView textView7 = new TextView(GKq38MfC2);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, f4), 1.0f);
                layoutParams2.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f3);
                textView7.setLayoutParams(layoutParams2);
                textView7.setGravity(17);
                textView7.setTextSize(2, 11.5f);
                textView7.setTypeface(typeface);
                textView7.setText(GKq38MfC3 ? "Default Proyek" : "Project Default");
                LinearLayout linearLayout4 = new LinearLayout(GKq38MfC2);
                linearLayout4.setOrientation(0);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
                linearLayout4.setLayoutParams(layoutParams3);
                float f5 = 3;
                linearLayout4.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f5), KeyflawUiKit.UHRdfFZU(displayMetrics, f5), KeyflawUiKit.UHRdfFZU(displayMetrics, f5), KeyflawUiKit.UHRdfFZU(displayMetrics, f5));
                linearLayout4.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -16250872, -14013910, 10.0f, 1.0f));
                linearLayout4.addView(textView6);
                linearLayout4.addView(textView7);
                linearLayout.addView(linearLayout4);
                LinearLayout linearLayout5 = new LinearLayout(GKq38MfC2);
                linearLayout5.setOrientation(0);
                linearLayout5.setGravity(16);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
                linearLayout5.setLayoutParams(layoutParams4);
                float f6 = 8;
                linearLayout5.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f2), KeyflawUiKit.UHRdfFZU(displayMetrics, f6), KeyflawUiKit.UHRdfFZU(displayMetrics, f2), KeyflawUiKit.UHRdfFZU(displayMetrics, f6));
                linearLayout5.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -16250872, -14013910, 10.0f, 1.0f));
                TextView textView8 = new TextView(GKq38MfC2);
                textView8.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                textView8.setText(sb);
                textView8.setTextColor(-7303024);
                textView8.setTextSize(2, 11.5f);
                textView8.setSingleLine(true);
                linearLayout5.addView(textView8);
                TextView textView9 = new TextView(GKq38MfC2);
                float UI_f7 = 26;
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7));
                float f8 = 6;
                layoutParams5.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f8);
                textView9.setLayoutParams(layoutParams5);
                textView9.setGravity(17);
                textView9.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f2), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f2), 0);
                textView9.setTextSize(2, 11.0f);
                textView9.setTypeface(typeface);
                linearLayout5.addView(textView9);
                final TextView textView10 = new TextView(GKq38MfC2);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7));
                layoutParams6.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f8);
                textView10.setLayoutParams(layoutParams6);
                textView10.setGravity(17);
                textView10.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f2), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f2), 0);
                textView10.setTextSize(2, 11.0f);
                textView10.setTypeface(typeface);
                textView10.setText(GKq38MfC3 ? "Default" : "Inherit");
                linearLayout5.addView(textView10);
                linearLayout.addView(linearLayout5);
                final TextView textView11 = new TextView(GKq38MfC2);
                textView11.setTextSize(2, 11.5f);
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams7.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f6);
                layoutParams7.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f6);
                textView11.setLayoutParams(layoutParams7);
                linearLayout.addView(textView11);
                Graphics_gXUuvpNWDN gxuuvpnwdn = new Graphics_gXUuvpNWDN(GKq38MfC2);
                gxuuvpnwdn.VjuiSz15 = Math.max(1, 720);
                int max = Math.max(1, 5);
                gxuuvpnwdn.GNJJJSAf = max;
                int max2 = Math.max(max, 15);
                gxuuvpnwdn.CGCJaHsiIM = max2;
                gxuuvpnwdn.gF9zmS4 = Math.max(max2, 90);
                gxuuvpnwdn.GNJJJSAf(SpeIa36AK.DPcYq08IPM(gxuuvpnwdn.UHRdfFZU));
                gxuuvpnwdn.setContentDescription(GKq38MfC3 ? "Penggeser sudut shutter motion blur" : "Motion blur shutter angle scrubber");
                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 74));
                layoutParams8.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
                gxuuvpnwdn.setLayoutParams(layoutParams8);
                linearLayout.addView(gxuuvpnwdn);
                final int[] iArr = {0, 90, org.mozilla.javascript.Context.VERSION_1_8, 270, 360, 540, 720};
                LinearLayout linearLayout6 = new LinearLayout(GKq38MfC2);
                linearLayout6.setOrientation(0);
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams9.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 12);
                linearLayout6.setLayoutParams(layoutParams9);
                TextView[] textViewArr = new TextView[7];
                int i = 0;
                for (int i2 = 7; i < i2; i2 = 7) {
                    int i3 = iArr[i];
                    LinearLayout linearLayout7 = linearLayout5;
                    TextView textView12 = new TextView(GKq38MfC2);
                    Activity activity = GKq38MfC2;
                    TextView[] textViewArr2 = textViewArr;
                    int i4 = i;
                    TextView textView13 = textView9;
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 30), 1.0f);
                    if (i4 > 0) {
                        layoutParams10.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f3);
                    }
                    textView12.setLayoutParams(layoutParams10);
                    textView12.setGravity(17);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i3);
                    sb3.append((char) 176);
                    textView12.setText(sb3.toString());
                    textView12.setTextSize(2, 10.5f);
                    textView12.setTypeface(Typeface.DEFAULT_BOLD);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(GKq38MfC3 ? "Setel sudut shutter " : "Set shutter angle ");
                    sb4.append(i3);
                    sb4.append(" degrees");
                    textView12.setContentDescription(sb4.toString());
                    linearLayout6.addView(textView12);
                    textViewArr2[i4] = textView12;
                    i = i4 + 1;
                    GKq38MfC2 = activity;
                    linearLayout5 = linearLayout7;
                    textView9 = textView13;
                    textViewArr = textViewArr2;
                }
                final LinearLayout linearLayout8 = linearLayout5;
                Activity activity2 = GKq38MfC2;
                final TextView[] textViewArr3 = textViewArr;
                final TextView textView14 = textView9;
                linearLayout.addView(linearLayout6);
                View CGCJaHsiIM = KeyflawUiKit.CGCJaHsiIM(activity2, displayMetrics, GKq38MfC3 ? "Selesai" : "Done", GKq38MfC3 ? "Tutup pengaturan Motion Blur" : "Close Motion Blur settings", 40.0f, 12.0f);
                CGCJaHsiIM.setOnClickListener(new UI_J2BdU9Gt(dialog2, 1));
                linearLayout.addView(CGCJaHsiIM);
                textView6.setOnClickListener(new UI_f4AK7feEt(Ads_z, dg5ilkkab, textView6, displayMetrics, textView7, linearLayout8, DPcYq08IPM, textView4, GKq38MfC3, textView14, textView10, textView5, gxuuvpnwdn, iArr, textViewArr3, textView11));
                textView7.setOnClickListener(new UI_f4AK7feEt(dg5ilkkab, Ads_z, textView6, displayMetrics, textView7, linearLayout8, DPcYq08IPM, textView4, GKq38MfC3, textView14, textView10, textView5, gxuuvpnwdn, iArr, textViewArr3, textView11));
                textView14.setOnClickListener(new UI_f4AK7feEt(2, gxuuvpnwdn, dg5ilkkab, displayMetrics, linearLayout8, textView6, textView7, textView4, textView14, textView10, textView5, textView11, DPcYq08IPM, Ads_z, GKq38MfC3, iArr, textViewArr3));
                TextView textView15 = textView7;
                ArrayList arrayList = DPcYq08IPM;
                textView10.setOnClickListener(new UI_f4AK7feEt(3, gxuuvpnwdn, dg5ilkkab, displayMetrics, linearLayout8, textView6, textView7, textView4, textView14, textView10, textView5, textView11, DPcYq08IPM, Ads_z, GKq38MfC3, iArr, textViewArr3));
                Graphics_gXUuvpNWDN gxuuvpnwdn2 = gxuuvpnwdn;
                gxuuvpnwdn2.Zzys6L4 = new UI_s8TrKMW(dg5ilkkab, Ads_z, textView6, displayMetrics, textView15, linearLayout8, arrayList, textView4, GKq38MfC3, textView14, textView10, textView5, gxuuvpnwdn, iArr, textViewArr3, textView11);
                int i5 = 0;
                while (i5 < 7) {
                    final int i6 = iArr[i5];
                    TextView textView16 = textViewArr3[i5];
                    final Graphics_gXUuvpNWDN gxuuvpnwdn3 = gxuuvpnwdn2;
                    final ArrayList arrayList2 = arrayList;
                    final TextView textView17 = textView15;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: IVYWVpWON
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DataModel_dg5ilKKab dg5ilkkab2 = dg5ilkkab;
                            ArrayList arrayList3 = arrayList2;
                            TextView textView18 = textView6;
                            TextView textView19 = textView17;
                            LinearLayout linearLayout9 = linearLayout8;
                            TextView textView20 = textView4;
                            TextView textView21 = textView14;
                            TextView textView22 = textView10;
                            TextView textView23 = textView5;
                            Graphics_gXUuvpNWDN gxuuvpnwdn4 = gxuuvpnwdn3;
                            int[] iArr2 = iArr;
                            TextView[] textViewArr4 = textViewArr3;
                            TextView textView24 = textView11;
                            MLInfer_YEM40JkT.oS1pctgTVU(i6, gxuuvpnwdn4, dg5ilkkab2, displayMetrics, linearLayout9, textView18, textView19, textView20, textView21, textView22, textView23, textView24, arrayList3, Ads_z, GKq38MfC3, iArr2, textViewArr4);
                        }
                    };
                    textView15 = textView17;
                    arrayList = arrayList2;
                    textView16.setOnClickListener(onClickListener);
                    i5++;
                    gxuuvpnwdn2 = gxuuvpnwdn3;
                }
                MLInfer_YEM40JkT.OoSFfuaRsz(dg5ilkkab, Ads_z, textView6, displayMetrics, textView15, linearLayout8, arrayList, textView4, GKq38MfC3, textView14, textView10, textView5, gxuuvpnwdn2, iArr, textViewArr3, textView11);
                frameLayout2.addView(linearLayout);
                dialog2.setContentView(frameLayout2);
                if (window != null) {
                    window.setLayout(-1, -1);
                    window.setGravity(80);
                }
                dialog2.setCanceledOnTouchOutside(true);
                dialog2.setOnKeyListener(new fmLVkaE8t(0));
                MLInfer_YEM40JkT.CGCJaHsiIM = new WeakReference(dialog2);
                dialog2.show();
                frameLayout2.requestApplyInsets();
                return;
            case 10:
                Activity GKq38MfC4 = UI_f3UpLYpsfx.GKq38MfC();
                if (GKq38MfC4 == null || GKq38MfC4.isFinishing()) {
                    return;
                }
                DisplayMetrics displayMetrics2 = GKq38MfC4.getResources().getDisplayMetrics();
                int iAaOLnv = ThemeColorManager.iAaOLnv();
                WeakReference weakReference3 = UI_f3UpLYpsfx.CGCJaHsiIM;
                if (weakReference3 != null && (textView = (TextView) weakReference3.get()) != null) {
                    textView.setTextColor(iAaOLnv);
                }
                WeakReference weakReference4 = UI_f3UpLYpsfx.gF9zmS4;
                if (weakReference4 != null && (button2 = (Button) weakReference4.get()) != null) {
                    button2.setBackground(UI_f3UpLYpsfx.CGCJaHsiIM(displayMetrics2, -15461356, -14540254, iAaOLnv));
                }
                WeakReference weakReference5 = UI_f3UpLYpsfx.UHRdfFZU;
                if (weakReference5 == null || (button = (Button) weakReference5.get()) == null) {
                    return;
                }
                button.setBackground(UI_f3UpLYpsfx.CGCJaHsiIM(displayMetrics2, -15461356, -14540254, iAaOLnv));
                return;
            case 11:
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused3) {
                }
                try {
                    synchronized (UI_mkTB6dO.VjuiSz15) {
                        try {
                            ArrayList arrayList3 = UI_mkTB6dO.gF9zmS4;
                            if (arrayList3.isEmpty()) {
                                UI_mkTB6dO.sJLpDVHI();
                            }
                            int size = arrayList3.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayList3.get(i7);
                                i7++;
                                SuiteRegistrar.GNJJJSAf((RVOPG4v9f) obj);
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 12:
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused5) {
                }
                try {
                    UI_mkTB6dO.sJLpDVHI();
                    return;
                } catch (Throwable unused6) {
                    return;
                }
            case 13:
                UI_jTFKwsnk9.UHRdfFZU();
                return;
            case 14:
                final Activity gF9zmS4 = UI_mkTB6dO.gF9zmS4();
                if (gF9zmS4 == null || gF9zmS4.isFinishing()) {
                    return;
                }
                Dialog dialog3 = UI_jTFKwsnk9.VjuiSz15;
                if (dialog3 != null) {
                    if (!dialog3.isShowing()) {
                        dialog3 = null;
                    }
                    if (dialog3 != null) {
                        dialog3.dismiss();
                    }
                }
                final boolean GKq38MfC5 = KeyflawUiKit.GKq38MfC(null);
                Dialog dialog4 = new Dialog(gF9zmS4, R.style.Theme.Translucent.NoTitleBar);
                UI_jTFKwsnk9.VjuiSz15 = dialog4;
                Window window2 = dialog4.getWindow();
                if (window2 != null) {
                    window2.setGravity(81);
                    window2.setLayout(-1, -1);
                    window2.setBackgroundDrawable(new ColorDrawable(-1728053248));
                    window2.setSoftInputMode(18);
                    window2.setWindowAnimations(R.style.Animation.InputMethod);
                }
                final DisplayMetrics displayMetrics3 = gF9zmS4.getResources().getDisplayMetrics();
                final int UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 16.0f);
                final int UHRdfFZU5 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 12.0f);
                int UHRdfFZU6 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 10.0f);
                int UHRdfFZU7 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 8.0f);
                FrameLayout frameLayout3 = new FrameLayout(gF9zmS4);
                frameLayout3.setOnClickListener(new UI_J2BdU9Gt(dialog4, 11));
                int min = Math.min(KeyflawUiKit.UHRdfFZU(displayMetrics3, 560.0f), displayMetrics3.widthPixels);
                LinearLayout linearLayout9 = new LinearLayout(gF9zmS4);
                linearLayout9.setOrientation(1);
                linearLayout9.setBackground(KeyflawUiKit.PQeTSVc(displayMetrics3, -16448251, -14013910, 20.0f));
                linearLayout9.setClickable(true);
                linearLayout9.setOnClickListener(new UI_rXuU0aTj(3));
                LinearLayout linearLayout10 = new LinearLayout(gF9zmS4);
                linearLayout10.setOrientation(1);
                linearLayout10.setBackground(KeyflawUiKit.PQeTSVc(displayMetrics3, -15987700, 0, 20.0f));
                linearLayout10.setPadding(UHRdfFZU4, UHRdfFZU6, UHRdfFZU5, UHRdfFZU5);
                View view2 = new View(gF9zmS4);
                LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics3, 36.0f), KeyflawUiKit.UHRdfFZU(displayMetrics3, 4.0f));
                layoutParams11.gravity = 1;
                layoutParams11.bottomMargin = UHRdfFZU6;
                view2.setLayoutParams(layoutParams11);
                view2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics3, -13092808, 0, 99.0f, TimelineKeyframeEngine.ezDzCv6));
                linearLayout10.addView(view2);
                LinearLayout linearLayout11 = new LinearLayout(gF9zmS4);
                linearLayout11.setOrientation(0);
                linearLayout11.setGravity(16);
                linearLayout11.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                LinearLayout linearLayout12 = new LinearLayout(gF9zmS4);
                linearLayout12.setOrientation(1);
                linearLayout12.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                TextView textView18 = new TextView(gF9zmS4);
                textView18.setText("Effect Suites");
                textView18.setTextColor(-1);
                textView18.setTextSize(2, 17.5f);
                Typeface typeface2 = Typeface.SANS_SERIF;
                textView18.setTypeface(typeface2, 1);
                linearLayout12.addView(textView18);
                TextView textView19 = new TextView(gF9zmS4);
                textView19.setText(GKq38MfC5 ? "Memuat suite..." : "Loading suites...");
                textView19.setTextColor(-7303024);
                textView19.setTextSize(2, 12.0f);
                textView19.setTypeface(typeface2, 0);
                LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams12.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics3, 2.0f);
                textView19.setLayoutParams(layoutParams12);
                UI_jTFKwsnk9.CGCJaHsiIM = textView19;
                linearLayout12.addView(textView19);
                linearLayout11.addView(linearLayout12);
                int UHRdfFZU8 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 38.0f);
                int UHRdfFZU9 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 20.0f);
                FrameLayout frameLayout4 = new FrameLayout(gF9zmS4);
                frameLayout4.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU8, UHRdfFZU8));
                frameLayout4.setContentDescription(GKq38MfC5 ? "Tutup Effect Suites" : "Close Effect Suites");
                frameLayout4.setClickable(true);
                frameLayout4.setFocusable(true);
                frameLayout4.setBackground(KeyflawUiKit.VjuiSz15(0, -14540254));
                frameLayout4.addView(new Graphics_iJuSCbeMzi(gF9zmS4, 2, -5000269), new FrameLayout.LayoutParams(UHRdfFZU9, UHRdfFZU9, 17));
                frameLayout4.setOnClickListener(new UI_J2BdU9Gt(dialog4, 12));
                linearLayout11.addView(frameLayout4);
                linearLayout10.addView(linearLayout11);
                linearLayout9.addView(linearLayout10);
                linearLayout9.addView(KeyflawUiKit.GNJJJSAf(gF9zmS4, displayMetrics3));
                LinearLayout linearLayout13 = new LinearLayout(gF9zmS4);
                linearLayout13.setOrientation(1);
                linearLayout13.setPadding(UHRdfFZU4, UHRdfFZU5, UHRdfFZU4, UHRdfFZU7);
                final LinearLayout linearLayout14 = new LinearLayout(gF9zmS4);
                linearLayout14.setOrientation(0);
                linearLayout14.setGravity(16);
                linearLayout14.setMinimumHeight(KeyflawUiKit.UHRdfFZU(displayMetrics3, 44.0f));
                linearLayout14.setPadding(UHRdfFZU5, 0, UHRdfFZU7, 0);
                linearLayout14.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics3, -15461356, -14013910, 12.0f, 1.0f));
                int UHRdfFZU10 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 18.0f);
                Graphics_iJuSCbeMzi ijuscbemzi = new Graphics_iJuSCbeMzi(gF9zmS4, 7, -9276814);
                LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(UHRdfFZU10, UHRdfFZU10);
                layoutParams13.rightMargin = UHRdfFZU7;
                linearLayout14.addView(ijuscbemzi, layoutParams13);
                int UHRdfFZU11 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 32.0f);
                int UHRdfFZU12 = KeyflawUiKit.UHRdfFZU(displayMetrics3, 16.0f);
                FrameLayout frameLayout5 = new FrameLayout(gF9zmS4);
                frameLayout5.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU11, UHRdfFZU11));
                frameLayout5.setContentDescription(GKq38MfC5 ? "Hapus pencarian" : "Clear search");
                frameLayout5.setClickable(true);
                frameLayout5.setBackground(KeyflawUiKit.VjuiSz15(0, -14540254));
                frameLayout5.addView(new Graphics_iJuSCbeMzi(gF9zmS4, 2, -7303024), new FrameLayout.LayoutParams(UHRdfFZU12, UHRdfFZU12, 17));
                frameLayout5.setVisibility(UI_jTFKwsnk9.GKq38MfC.length() == 0 ? 8 : 0);
                EditText editText = new EditText(gF9zmS4);
                editText.setHint(GKq38MfC5 ? "Cari suite, kategori, atau efek..." : "Search suites, categories, or effects...");
                editText.setHintTextColor(-9276814);
                editText.setTextColor(-855310);
                editText.setTextSize(2, 13.5f);
                editText.setTypeface(typeface2, 0);
                editText.setSingleLine(true);
                editText.setBackground(null);
                editText.setPadding(0, UHRdfFZU7, 0, UHRdfFZU7);
                editText.setText(UI_jTFKwsnk9.GKq38MfC);
                editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: BX1P7Ty
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view3, boolean z2) {
                        linearLayout14.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics3, -15461356, z2 ? KeyflawUiKit.VjuiSz15 : -14013910, 12.0f, 1.0f));
                    }
                });
                editText.addTextChangedListener(new UI_aAdyEH7(frameLayout5, gF9zmS4));
                UI_jTFKwsnk9.UHRdfFZU = editText;
                frameLayout5.setOnClickListener(new UI_YjJqHGCjcE(6, frameLayout5, gF9zmS4));
                linearLayout14.addView(editText);
                linearLayout14.addView(frameLayout5);
                linearLayout13.addView(linearLayout14, new LinearLayout.LayoutParams(-1, -2));
                TextView textView20 = new TextView(gF9zmS4);
                textView20.setTextSize(2, 12.5f);
                textView20.setTypeface(typeface2, 1);
                textView20.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics3), 1.0f);
                textView20.setPadding(UHRdfFZU5, UHRdfFZU6, UHRdfFZU5, UHRdfFZU6);
                LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams14.topMargin = UHRdfFZU6;
                textView20.setLayoutParams(layoutParams14);
                textView20.setVisibility(8);
                UI_jTFKwsnk9.gF9zmS4 = textView20;
                linearLayout13.addView(textView20);
                UI_jTFKwsnk9.UHRdfFZU();
                UI_DY4MNDDiX dY4MNDDiX = new UI_DY4MNDDiX(gF9zmS4, (int) (displayMetrics3.heightPixels * 0.56f), 1);
                dY4MNDDiX.setOverScrollMode(2);
                dY4MNDDiX.setVerticalScrollBarEnabled(false);
                LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams15.topMargin = UHRdfFZU5;
                dY4MNDDiX.setLayoutParams(layoutParams15);
                LinearLayout linearLayout15 = new LinearLayout(gF9zmS4);
                linearLayout15.setOrientation(1);
                linearLayout15.setPadding(0, 0, 0, UHRdfFZU7);
                UI_jTFKwsnk9.GNJJJSAf = linearLayout15;
                dY4MNDDiX.addView(linearLayout15);
                linearLayout13.addView(dY4MNDDiX);
                linearLayout9.addView(linearLayout13);
                linearLayout9.addView(KeyflawUiKit.GNJJJSAf(gF9zmS4, displayMetrics3));
                final LinearLayout linearLayout16 = new LinearLayout(gF9zmS4);
                linearLayout16.setOrientation(0);
                linearLayout16.setGravity(16);
                linearLayout16.setBackgroundColor(-15987700);
                linearLayout16.setPadding(UHRdfFZU4, UHRdfFZU5, UHRdfFZU4, UHRdfFZU4);
                frameLayout3.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: MaFFN6iw
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view3, WindowInsets windowInsets) {
                        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
                        int Ads_i8 = UHRdfFZU4;
                        linearLayout16.setPadding(Ads_i8, UHRdfFZU5, Ads_i8, systemWindowInsetBottom + Ads_i8);
                        return windowInsets;
                    }
                });
                View gF9zmS42 = KeyflawUiKit.gF9zmS4(gF9zmS4, displayMetrics3, GKq38MfC5 ? "Pindai Folder" : "Scan Folder", GKq38MfC5 ? "Pindai folder Unduhan & Telegram untuk file .kfpack" : "Scan Downloads and Telegram folders for .kfpack suites", 46.0f, 14.0f);
                LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics3, 46.0f), 1.0f);
                layoutParams16.rightMargin = UHRdfFZU6;
                gF9zmS42.setLayoutParams(layoutParams16);
                gF9zmS42.setOnClickListener(new View.OnClickListener() { // from class: j2Itpibbdl
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        boolean z2 = GKq38MfC5;
                        String str = z2 ? "Memindai Unduhan & Telegram..." : "Scanning Downloads & Telegram...";
                        Activity activity3 = gF9zmS4;
                        UI_jTFKwsnk9.gF9zmS4(activity3, str);
                        new Thread(new v459UqRFrH(z2, activity3)).start();
                    }
                });
                linearLayout16.addView(gF9zmS42);
                TextView CGCJaHsiIM2 = KeyflawUiKit.CGCJaHsiIM(gF9zmS4, displayMetrics3, GKq38MfC5 ? "Impor .kfpack" : "Import .kfpack", GKq38MfC5 ? "Pilih file .kfpack untuk dipasang" : "Import a .kfpack plugin suite file", 46.0f, 14.0f);
                CGCJaHsiIM2.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics3, 46.0f), 1.15f));
                CGCJaHsiIM2.setOnClickListener(new UI_qouyht6jQG(2, gF9zmS4));
                linearLayout16.addView(CGCJaHsiIM2);
                linearLayout9.addView(linearLayout16);
                UI_jTFKwsnk9.GNJJJSAf(gF9zmS4);
                frameLayout3.addView(linearLayout9, new FrameLayout.LayoutParams(min, -2, 81));
                dialog4.setContentView(frameLayout3);
                dialog4.setCancelable(true);
                dialog4.setCanceledOnTouchOutside(true);
                dialog4.setOnDismissListener(new fSAEw3wX());
                dialog4.setOnKeyListener(new fmLVkaE8t(2));
                dialog4.show();
                frameLayout3.requestApplyInsets();
                return;
            default:
                Activity gF9zmS43 = UI_mkTB6dO.gF9zmS4();
                if (gF9zmS43 != null) {
                    UI_jTFKwsnk9.GNJJJSAf(gF9zmS43);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ UI_rfDOEE8y6(nbQfuPv nbqfupv, lavxrMEB lavxrmeb) {
        this.VjuiSz15 = 7;
    }
}
