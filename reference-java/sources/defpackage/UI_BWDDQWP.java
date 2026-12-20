package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.style.LayerStyleManager;
import com.alluka.keyflawx.ui.KeyflawUiKit;

/* loaded from: classes3.dex */
public final class UI_BWDDQWP extends LinearLayout {
    public final TextView CGCJaHsiIM;
    public final TextView GNJJJSAf;
    public int UHRdfFZU;
    public final DisplayMetrics VjuiSz15;
    public final TextView gF9zmS4;

    public UI_BWDDQWP(Context context, EjG2QWvA ejG2QWvA) {
        super(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.VjuiSz15 = displayMetrics;
        setOrientation(0);
        setGravity(16);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        textView.setText("Posisi");
        textView.setTextSize(2, 11.5f);
        textView.setTextColor(-7303024);
        textView.setTypeface(Typeface.SANS_SERIF, 0);
        textView.setSingleLine(true);
        addView(textView, new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 62), -2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, 2);
        linearLayout.setPadding(UHRdfFZU, UHRdfFZU, UHRdfFZU, UHRdfFZU);
        linearLayout.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15263716, -13815752, 7.0f, 1.0f));
        TextView VjuiSz15 = VjuiSz15(context, "Dalam", 2, ejG2QWvA);
        this.GNJJJSAf = VjuiSz15;
        TextView VjuiSz152 = VjuiSz15(context, "Tengah", 1, ejG2QWvA);
        this.CGCJaHsiIM = VjuiSz152;
        TextView VjuiSz153 = VjuiSz15(context, "Luar", 0, ejG2QWvA);
        this.gF9zmS4 = VjuiSz153;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 26), 1.0f);
        linearLayout.addView(VjuiSz15, layoutParams);
        linearLayout.addView(VjuiSz152, layoutParams);
        linearLayout.addView(VjuiSz153, layoutParams);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        CGCJaHsiIM();
    }

    public final void CGCJaHsiIM() {
        GNJJJSAf(this.GNJJJSAf, this.UHRdfFZU == 2);
        GNJJJSAf(this.CGCJaHsiIM, this.UHRdfFZU == 1);
        GNJJJSAf(this.gF9zmS4, this.UHRdfFZU == 0);
    }

    public final void GNJJJSAf(TextView textView, boolean Ads_z) {
        textView.setTextColor(Ads_z ? KeyflawUiKit.UHRdfFZU : -7303024);
        textView.setBackground(Ads_z ? KeyflawUiKit.c3kDDFvK3(this.VjuiSz15, KeyflawUiKit.VjuiSz15, 0, 5.5f, TimelineKeyframeEngine.ezDzCv6) : null);
    }

    public final TextView VjuiSz15(Context context, String str, final int i, final EjG2QWvA ejG2QWvA) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, 11.0f);
        textView.setTextColor(-5000269);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setOnClickListener(new View.OnClickListener() { // from class: sJYHZFynh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UI_BWDDQWP bwddqwp = UI_BWDDQWP.this;
                int i2 = bwddqwp.UHRdfFZU;
                int i3 = i;
                if (i2 != i3) {
                    bwddqwp.UHRdfFZU = i3;
                    bwddqwp.CGCJaHsiIM();
                }
                EjG2QWvA ejG2QWvA2 = ejG2QWvA;
                switch (ejG2QWvA2.VjuiSz15) {
                    case 6:
                        UI_F1y8PiV f1y8PiV = ejG2QWvA2.GNJJJSAf;
                        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                        if (wMfnL4Ss != null) {
                            LayerStyleManager.G6qHT2S(wMfnL4Ss, i3, false);
                            f1y8PiV.GNJJJSAf();
                            break;
                        }
                        break;
                    default:
                        UI_F1y8PiV f1y8PiV2 = ejG2QWvA2.GNJJJSAf;
                        String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                        if (wMfnL4Ss2 != null) {
                            LayerStyleManager.G6qHT2S(wMfnL4Ss2, i3, true);
                            f1y8PiV2.GNJJJSAf();
                            break;
                        }
                        break;
                }
            }
        });
        return textView;
    }
}
