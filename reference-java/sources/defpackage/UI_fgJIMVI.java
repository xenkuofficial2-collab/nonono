package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_fgJIMVI implements Runnable {
    public final /* synthetic */ DisplayMetrics CGCJaHsiIM;
    public final /* synthetic */ TextView GKq38MfC;
    public final /* synthetic */ View GNJJJSAf;
    public final /* synthetic */ LinearLayout IIZXRTC;
    public final /* synthetic */ TextView PQeTSVc;
    public final /* synthetic */ TextView TmbWSdE;
    public final /* synthetic */ boolean UHRdfFZU;
    public final /* synthetic */ float[] VjuiSz15;
    public final /* synthetic */ TextView be1UVu8;
    public final /* synthetic */ int c3kDDFvK3;
    public final /* synthetic */ TextView gF9zmS4;
    public final /* synthetic */ View hwGIq43;
    public final /* synthetic */ TextView sJLpDVHI;
    public final /* synthetic */ FrameLayout[] w0KhwPmH4;

    public /* synthetic */ UI_fgJIMVI(float[] fArr, View view, DisplayMetrics displayMetrics, TextView textView, boolean Ads_z, TextView textView2, int i, TextView textView3, LinearLayout linearLayout, TextView textView4, TextView textView5, View view2, FrameLayout[] frameLayoutArr, TextView textView6) {
        this.VjuiSz15 = fArr;
        this.GNJJJSAf = view;
        this.CGCJaHsiIM = displayMetrics;
        this.gF9zmS4 = textView;
        this.UHRdfFZU = Ads_z;
        this.GKq38MfC = textView2;
        this.c3kDDFvK3 = i;
        this.sJLpDVHI = textView3;
        this.IIZXRTC = linearLayout;
        this.be1UVu8 = textView4;
        this.PQeTSVc = textView5;
        this.hwGIq43 = view2;
        this.w0KhwPmH4 = frameLayoutArr;
        this.TmbWSdE = textView6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr = this.VjuiSz15;
        int HSVToColor = Color.HSVToColor(fArr) | (-16777216);
        boolean DPcYq08IPM = ThemeColorManager.DPcYq08IPM(HSVToColor);
        int GKq38MfC = DPcYq08IPM ? ThemeColorManager.GKq38MfC(HSVToColor, -1, 0.12f) : ThemeColorManager.GKq38MfC(HSVToColor, -16777216, 0.16f);
        int GKq38MfC2 = DPcYq08IPM ? ThemeColorManager.GKq38MfC(HSVToColor, -1, 0.85f) : ThemeColorManager.GKq38MfC(HSVToColor, -1, 0.24f);
        int GKq38MfC3 = DPcYq08IPM ? ThemeColorManager.GKq38MfC(-15987700, -1, 0.08f) : ThemeColorManager.GKq38MfC(-15987700, HSVToColor, 0.18f);
        int sJLpDVHI = ThemeColorManager.sJLpDVHI(HSVToColor);
        int i = DPcYq08IPM ? -1 : -12698050;
        DisplayMetrics displayMetrics = this.CGCJaHsiIM;
        this.GNJJJSAf.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, HSVToColor, i, 9.0f, 1.0f));
        String TmbWSdE = ThemeColorManager.TmbWSdE(HSVToColor);
        TextView textView = this.gF9zmS4;
        textView.setText(TmbWSdE);
        float f = 1.0f;
        textView.setBackground(KeyflawUiKit.sJLpDVHI(displayMetrics, -15461356, -14540254, -12698050, DPcYq08IPM ? -1 : HSVToColor, 9.0f));
        int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(fArr[0]) % 360;
        int DPcYq08IPM3 = SpeIa36AK.DPcYq08IPM(fArr[1] * 100.0f);
        int DPcYq08IPM4 = SpeIa36AK.DPcYq08IPM(fArr[2] * 100.0f);
        int i2 = HSVToColor & 16777215;
        boolean Ads_z = i2 == 16777215;
        boolean z2 = this.UHRdfFZU;
        this.GKq38MfC.setText(String.format(Locale.US, "H %d°  ·  S %d%%  ·  B %d%%%s", Arrays.copyOf(new Object[]{Integer.valueOf(DPcYq08IPM2), Integer.valueOf(DPcYq08IPM3), Integer.valueOf(DPcYq08IPM4), Ads_z ? z2 ? "  ·  Default Putih" : "  ·  Default White" : ""}, 4)));
        int i3 = this.c3kDDFvK3 & 16777215;
        TextView textView2 = this.sJLpDVHI;
        if (i2 == i3) {
            textView2.setText(z2 ? "Aktif" : "Active");
            KeyflawUiKit.IIZXRTC(textView2, displayMetrics, GKq38MfC3, GKq38MfC2);
        } else {
            textView2.setText(z2 ? "Pratinjau" : "Preview");
            KeyflawUiKit.IIZXRTC(textView2, displayMetrics, -14540254, -3487030);
        }
        this.IIZXRTC.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, ThemeColorManager.f7PKgqLlb0(DPcYq08IPM ? -1 : HSVToColor, 90), 12.0f, 1.0f));
        TextView textView3 = this.be1UVu8;
        textView3.setTextColor(sJLpDVHI);
        int i4 = DPcYq08IPM ? -1 : 0;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        textView3.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, HSVToColor, i4, 8.0f, DPcYq08IPM ? 1.0f : 0.0f));
        TextView textView4 = this.PQeTSVc;
        textView4.setTextColor(GKq38MfC2);
        textView4.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, GKq38MfC3, DPcYq08IPM ? -1 : HSVToColor, 8.0f, 1.0f));
        int i5 = DPcYq08IPM ? -1 : 0;
        if (DPcYq08IPM) {
            f2 = 1.0f;
        }
        this.hwGIq43.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, HSVToColor, i5, 99.0f, f2));
        int i6 = 0;
        while (i6 < 12) {
            FrameLayout frameLayout = this.w0KhwPmH4[i6];
            if (frameLayout != null) {
                boolean z3 = (MLInfer_YEM40JkT.VjuiSz15[i6] & 16777215) == i2;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(0);
                int i7 = DPcYq08IPM ? -1 : HSVToColor;
                if (z3) {
                    f = 2.2f;
                }
                int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, f);
                if (!z3) {
                    i7 = -14013910;
                }
                gradientDrawable.setStroke(UHRdfFZU, i7);
                frameLayout.setBackground(gradientDrawable);
            }
            i6++;
            f = 1.0f;
        }
        TextView textView5 = this.TmbWSdE;
        textView5.setTextColor(sJLpDVHI);
        textView5.setBackground(KeyflawUiKit.sJLpDVHI(displayMetrics, HSVToColor, GKq38MfC, DPcYq08IPM ? -1 : GKq38MfC, DPcYq08IPM ? -1 : GKq38MfC2, 12.0f));
    }
}
