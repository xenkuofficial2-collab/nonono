package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.ui.KeyflawUiKit;

/* loaded from: classes3.dex */
public final class UI_GkfilAq extends LinearLayout {
    public final TextView CGCJaHsiIM;
    public final Graphics_vCwk7SO8gS GNJJJSAf;
    public final DisplayMetrics VjuiSz15;
    public boolean gF9zmS4;

    public UI_GkfilAq(Context context, boolean Ads_z, String str, gTKrYiORc gtkryiorc) {
        super(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.VjuiSz15 = displayMetrics;
        setOrientation(0);
        setGravity(16);
        float f = 10;
        setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f), 0);
        setOnClickListener(gtkryiorc);
        Graphics_vCwk7SO8gS vcwk7so8gs = new Graphics_vCwk7SO8gS(context, Ads_z);
        this.GNJJJSAf = vcwk7so8gs;
        float f2 = 16;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, f2), KeyflawUiKit.UHRdfFZU(displayMetrics, f2));
        layoutParams.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 6);
        addView(vcwk7so8gs, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-6117713);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setSingleLine(true);
        this.CGCJaHsiIM = textView;
        addView(textView);
        VjuiSz15();
    }

    public final void VjuiSz15() {
        setBackground(KeyflawUiKit.c3kDDFvK3(this.VjuiSz15, this.gF9zmS4 ? KeyflawUiKit.VjuiSz15 : -14473942, 0, 8.0f, TimelineKeyframeEngine.ezDzCv6));
        int i = this.gF9zmS4 ? KeyflawUiKit.UHRdfFZU : -6117713;
        Graphics_vCwk7SO8gS vcwk7so8gs = this.GNJJJSAf;
        if (vcwk7so8gs.gF9zmS4 != i) {
            vcwk7so8gs.gF9zmS4 = i;
            vcwk7so8gs.invalidate();
        }
        this.CGCJaHsiIM.setTextColor(i);
    }
}
