package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.alluka.keyflawx.effects.loader.SuiteRegistrar;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class UI_HtnQgChI implements Runnable {
    public static Toast gF9zmS4;
    public final Object CGCJaHsiIM;
    public final Context GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_HtnQgChI(Context context, Object obj, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = context;
        this.CGCJaHsiIM = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        String str;
        Activity activity;
        String str2 = null;
        int i = 0;
        switch (this.VjuiSz15) {
            case 0:
                try {
                    Context context = this.GNJJJSAf;
                    try {
                        Toast toast = gF9zmS4;
                        if (toast != null) {
                            toast.cancel();
                        }
                    } catch (Throwable unused) {
                    }
                    Toast makeText = Toast.makeText(context, (String) this.CGCJaHsiIM, 0);
                    makeText.show();
                    gF9zmS4 = makeText;
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 1:
                RVOPG4v9f rVOPG4v9f = (RVOPG4v9f) this.CGCJaHsiIM;
                UI_mkTB6dO mktb6do = UI_mkTB6dO.VjuiSz15;
                String str3 = rVOPG4v9f.UHRdfFZU;
                if (str3 != null) {
                    synchronized (UI_mkTB6dO.VjuiSz15) {
                        try {
                            ArrayList arrayList = UI_mkTB6dO.gF9zmS4;
                            int size = arrayList.size();
                            while (true) {
                                if (i < size) {
                                    obj = arrayList.get(i);
                                    i++;
                                    if (SpeIa36AK.GNJJJSAf(((RVOPG4v9f) obj).UHRdfFZU, str3)) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            RVOPG4v9f rVOPG4v9f2 = (RVOPG4v9f) obj;
                            if (rVOPG4v9f2 != null) {
                                SuiteRegistrar.CGCJaHsiIM(rVOPG4v9f2);
                                UI_mkTB6dO.gF9zmS4.remove(rVOPG4v9f2);
                                str2 = rVOPG4v9f2.CGCJaHsiIM;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    UI_mkTB6dO mktb6do2 = UI_mkTB6dO.VjuiSz15;
                    UI_mkTB6dO.CGCJaHsiIM(str3, str2);
                    StringBuilder sb = new StringBuilder("Removed ");
                    RVOPG4v9f rVOPG4v9f3 = (RVOPG4v9f) obj;
                    if (rVOPG4v9f3 != null && (str = rVOPG4v9f3.GKq38MfC) != null) {
                        str3 = str;
                    }
                    sb.append(str3);
                    UI_mkTB6dO.be1UVu8(sb.toString());
                }
                String str4 = rVOPG4v9f.CGCJaHsiIM;
                if (str4 != null) {
                    UI_mkTB6dO mktb6do3 = UI_mkTB6dO.VjuiSz15;
                    UI_mkTB6dO.CGCJaHsiIM(rVOPG4v9f.UHRdfFZU, str4);
                }
                new Handler(Looper.getMainLooper()).post(new UI_LNEFTzcq1G(5, (Activity) this.GNJJJSAf));
                return;
            default:
                LinearLayout linearLayout = UI_jTFKwsnk9.GNJJJSAf;
                if (linearLayout == null || (activity = (Activity) this.GNJJJSAf) == null || activity.isFinishing()) {
                    return;
                }
                linearLayout.removeAllViews();
                DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                boolean GKq38MfC = KeyflawUiKit.GKq38MfC(null);
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, 28.0f);
                linearLayout2.setPadding(UHRdfFZU, UHRdfFZU, UHRdfFZU, UHRdfFZU);
                linearLayout2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
                linearLayout2.setLayoutParams(layoutParams);
                int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
                ProgressBar progressBar = new ProgressBar(activity);
                progressBar.setIndeterminate(true);
                progressBar.setIndeterminateTintList(ColorStateList.valueOf(ThemeColorManager.iAaOLnv()));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UHRdfFZU2, UHRdfFZU2);
                layoutParams2.gravity = 1;
                progressBar.setLayoutParams(layoutParams2);
                linearLayout2.addView(progressBar);
                String str5 = GKq38MfC ? "Memproses suite efek..." : "Processing effect suite...";
                TextView textView = new TextView(activity);
                String str6 = (String) this.CGCJaHsiIM;
                if (str6 != null) {
                    str5 = str6;
                }
                textView.setText(str5);
                textView.setTextColor(-855310);
                textView.setTextSize(2, 15.0f);
                Typeface typeface = Typeface.SANS_SERIF;
                textView.setTypeface(typeface, 1);
                textView.setGravity(17);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 14.0f);
                layoutParams3.gravity = 1;
                textView.setLayoutParams(layoutParams3);
                linearLayout2.addView(textView);
                TextView textView2 = new TextView(activity);
                textView2.setText(GKq38MfC ? "Memvalidasi shader GLSL dan mendaftarkan parameter efek." : "Validating GLSL passes and registering effect parameters.");
                textView2.setTextColor(-5000269);
                textView2.setTextSize(2, 13.0f);
                textView2.setTypeface(typeface, 0);
                textView2.setGravity(17);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f);
                layoutParams4.gravity = 1;
                textView2.setLayoutParams(layoutParams4);
                linearLayout2.addView(textView2);
                linearLayout.addView(linearLayout2);
                return;
        }
    }
}
