package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.ui.MoveStyleManager;
import com.alluka.keyflawx.ui.MoveStyleSettingsCompose;
import com.alluka.keyflawx.ui.ThemeColorManager;

/* loaded from: classes3.dex */
public final class PoseTrack_Je5EFutCP implements OeH2scV0n {
    public final Context VjuiSz15;

    public PoseTrack_Je5EFutCP(Context context) {
        this.VjuiSz15 = context;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i;
        Context context = this.VjuiSz15;
        try {
            Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
            Context context2 = GKq38MfC != null ? GKq38MfC : context;
            float f = context2.getResources().getDisplayMetrics().density;
            try {
                i = ThemeColorManager.iAaOLnv() | (-16777216);
            } catch (Throwable unused) {
                i = -1;
            }
            MoveStyleManager.VjuiSz15.VjuiSz15(context2);
            String str = MoveStyleManager.CGCJaHsiIM;
            Dialog dialog = new Dialog(context2);
            dialog.requestWindowFeature(1);
            LinearLayout linearLayout = new LinearLayout(context2);
            linearLayout.setOrientation(1);
            int i2 = (int) (16 * f);
            linearLayout.setPadding(i2, (int) (10 * f), i2, (int) (22 * f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-15658735);
            float f2 = 18.0f * f;
            gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
            gradientDrawable.setStroke((int) (1.0f * f), -14145496);
            linearLayout.setBackground(gradientDrawable);
            View view = new View(context2);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(-12961222);
            gradientDrawable2.setCornerRadius(2.0f * f);
            view.setBackground(gradientDrawable2);
            int i3 = (int) (4 * f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (36 * f), i3);
            layoutParams.gravity = 1;
            layoutParams.bottomMargin = (int) (14 * f);
            view.setLayoutParams(layoutParams);
            linearLayout.addView(view);
            TextView textView = new TextView(context2);
            textView.setText("Move Style");
            textView.setTextColor(-1);
            textView.setTextSize(16.0f);
            textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            textView.setPadding(i3, 0, i3, (int) (12 * f));
            linearLayout.addView(textView);
            MoveStyleSettingsCompose.VjuiSz15(str, context2, linearLayout, f, i, dialog, "keyflawx", "KeyflawX", "Default KeyflawX slider rows", 8);
            MoveStyleSettingsCompose.VjuiSz15(str, context2, linearLayout, f, i, dialog, "transform", "Transform", "2D touch pad, rotary dial & bounded KeyflawX rulers", 0);
            dialog.setContentView(linearLayout);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-1, -2);
                window.setGravity(80);
                window.setDimAmount(0.55f);
            }
            dialog.show();
        } catch (Throwable unused2) {
        }
        return RHta768t.f6rOkeW;
    }
}
