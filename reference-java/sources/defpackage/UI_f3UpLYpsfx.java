package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.playback.FrameStepManager;
import com.alluka.keyflawx.playback.PreviewSyncController;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public abstract class UI_f3UpLYpsfx {
    public static WeakReference CGCJaHsiIM;
    public static WeakReference GKq38MfC;
    public static WeakReference GNJJJSAf;
    public static volatile boolean IIZXRTC;
    public static WeakReference UHRdfFZU;
    public static WeakReference VjuiSz15;
    public static volatile boolean be1UVu8;
    public static WeakReference c3kDDFvK3;
    public static WeakReference gF9zmS4;
    public static final Handler sJLpDVHI = new Handler(Looper.getMainLooper());
    public static final utwUmQi PQeTSVc = new utwUmQi();

    public static StateListDrawable CGCJaHsiIM(DisplayMetrics displayMetrics, int i, int i2, int i3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        float gF9zmS42 = gF9zmS4(10, displayMetrics);
        int gF9zmS43 = gF9zmS4(1, displayMetrics);
        int gF9zmS44 = gF9zmS4(2, displayMetrics);
        int iAaOLnv = ThemeColorManager.iAaOLnv();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(gF9zmS42);
        gradientDrawable.setStroke(gF9zmS44, iAaOLnv);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(gF9zmS42);
        gradientDrawable2.setStroke(gF9zmS44, iAaOLnv);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i);
        gradientDrawable3.setCornerRadius(gF9zmS42);
        gradientDrawable3.setStroke(gF9zmS43, i3);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        return stateListDrawable;
    }

    public static final Activity GKq38MfC() {
        WeakReference weakReference = VjuiSz15;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public static Button GNJJJSAf(Activity activity, DisplayMetrics displayMetrics, String str, String str2, boolean Ads_z) {
        Button button = new Button(activity);
        button.setAllCaps(false);
        button.setText(str);
        button.setContentDescription(str2);
        button.setFocusable(true);
        int gF9zmS42 = gF9zmS4(44, displayMetrics);
        button.setMinimumWidth(gF9zmS42);
        button.setMinWidth(gF9zmS42);
        button.setMinimumHeight(gF9zmS42);
        button.setMinHeight(gF9zmS42);
        button.setPadding(gF9zmS4(10, displayMetrics), gF9zmS4(6, displayMetrics), gF9zmS4(10, displayMetrics), gF9zmS4(6, displayMetrics));
        button.setTextSize(2, 12.5f);
        button.setTypeface(Typeface.SANS_SERIF, 1);
        button.setTextColor(-855310);
        int i = ThemeColorManager.wMfnL4Ss() ? -1 : KeyflawUiKit.VjuiSz15;
        if (!Ads_z) {
            i = -14013910;
        }
        button.setBackground(CGCJaHsiIM(displayMetrics, -15461356, -14540254, i));
        return button;
    }

    public static final Button UHRdfFZU(MainActivity mainActivity, DisplayMetrics displayMetrics, LinearLayout linearLayout, int i, String str, String str2, final int i2, boolean Ads_z) {
        Button GNJJJSAf2 = GNJJJSAf(mainActivity, displayMetrics, str, str2, Ads_z);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, gF9zmS4(44, displayMetrics));
        layoutParams.rightMargin = i;
        GNJJJSAf2.setLayoutParams(layoutParams);
        final GMPBaOUs gMPBaOUs = new GMPBaOUs(i2);
        GNJJJSAf2.setOnClickListener(new View.OnClickListener() { // from class: WlSDo7H8k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FrameStepManager.UHRdfFZU(i2);
            }
        });
        GNJJJSAf2.setOnLongClickListener(new View.OnLongClickListener() { // from class: dGUXo1E
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                Handler handler = UI_f3UpLYpsfx.sJLpDVHI;
                GMPBaOUs gMPBaOUs2 = GMPBaOUs.this;
                handler.removeCallbacks(gMPBaOUs2);
                handler.post(gMPBaOUs2);
                return true;
            }
        });
        GNJJJSAf2.setOnTouchListener(new View.OnTouchListener() { // from class: Myg8ipM
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1 && actionMasked != 3) {
                    return false;
                }
                UI_f3UpLYpsfx.sJLpDVHI.removeCallbacks(GMPBaOUs.this);
                return false;
            }
        });
        linearLayout.addView(GNJJJSAf2);
        return GNJJJSAf2;
    }

    public static final void VjuiSz15(MainActivity mainActivity) {
        if (mainActivity.isFinishing()) {
            return;
        }
        PoseTrack_sBdI1DoRUZ.GKq38MfC(mainActivity);
        IIZXRTC = false;
        VjuiSz15 = new WeakReference(mainActivity);
        Handler handler = sJLpDVHI;
        utwUmQi utwumqi = PQeTSVc;
        handler.removeCallbacks(utwumqi);
        handler.post(utwumqi);
        handler.post(new UI_LNEFTzcq1G(4, mainActivity));
    }

    public static void c3kDDFvK3() {
        LinearLayout linearLayout;
        boolean VjuiSz152 = PreviewSyncController.VjuiSz15();
        boolean Ads_z = true;
        if (!(Graphics_YRGtOdXc.UHRdfFZU != null) && !q24bbNs0.VjuiSz15.get()) {
            Ads_z = false;
        }
        WeakReference weakReference = GNJJJSAf;
        if (weakReference != null && (linearLayout = (LinearLayout) weakReference.get()) != null) {
            int i = (VjuiSz152 && !Ads_z && FrameStepManager.VjuiSz15) ? 0 : 8;
            if (linearLayout.getVisibility() != i) {
                linearLayout.setVisibility(i);
            }
        }
        WeakReference weakReference2 = GKq38MfC;
        LinearLayout linearLayout2 = weakReference2 != null ? (LinearLayout) weakReference2.get() : null;
        WeakReference weakReference3 = c3kDDFvK3;
        if (weakReference3 != null) {
        }
        if (linearLayout2 != null) {
            NcQeFSyUU.VjuiSz15.size();
            if (linearLayout2.getVisibility() != 8) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public static int gF9zmS4(int i, DisplayMetrics displayMetrics) {
        return (int) TypedValue.applyDimension(1, i, displayMetrics);
    }
}
