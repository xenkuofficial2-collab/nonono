package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Window;
import java.Ads_io.File;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes3.dex */
public final /* synthetic */ class v459UqRFrH implements Runnable {
    public final /* synthetic */ Activity CGCJaHsiIM;
    public final /* synthetic */ boolean GNJJJSAf;
    public final /* synthetic */ int VjuiSz15 = 0;

    public /* synthetic */ v459UqRFrH(Activity activity, boolean Ads_z) {
        this.CGCJaHsiIM = activity;
        this.GNJJJSAf = Ads_z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        Window window;
        ArrayList arrayList;
        int size;
        int size2;
        switch (this.VjuiSz15) {
            case 0:
                boolean Ads_z = this.GNJJJSAf;
                Context context = this.CGCJaHsiIM;
                while (true) {
                    try {
                        if (!(context instanceof ContextWrapper)) {
                            activity = null;
                        } else if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } catch (Throwable th) {
                        Log.w("KeyflawExport", "Failed to update keepScreenOn=" + Ads_z, th);
                        return;
                    }
                }
                if (activity == null) {
                    activity = UI_f3UpLYpsfx.GKq38MfC();
                }
                if (activity != null && !activity.isFinishing() && (window = activity.getWindow()) != null) {
                    if (Ads_z) {
                        window.addFlags(Token.CATCH);
                    } else {
                        window.clearFlags(Token.CATCH);
                    }
                    window.getDecorView().setKeepScreenOn(Ads_z);
                    return;
                }
                return;
            default:
                final boolean z2 = this.GNJJJSAf;
                final Activity activity2 = this.CGCJaHsiIM;
                UI_mkTB6dO mktb6do = UI_mkTB6dO.VjuiSz15;
                File UHRdfFZU = UI_mkTB6dO.UHRdfFZU();
                final int i = 0;
                if (UHRdfFZU != null) {
                    if (!UHRdfFZU.exists()) {
                        UHRdfFZU.mkdirs();
                    }
                    synchronized (mktb6do) {
                        arrayList = UI_mkTB6dO.gF9zmS4;
                        size = arrayList.size();
                    }
                    UI_mkTB6dO.sJLpDVHI();
                    synchronized (mktb6do) {
                        size2 = arrayList.size();
                    }
                    i = Math.max(0, size2 - size);
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: O4Payhd
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i2 = i;
                        boolean z3 = z2;
                        if (i2 > 0) {
                            if (z3) {
                                str = i2 + " effect suite baru berhasil dipasang.";
                            } else {
                                str = "Installed " + i2 + " new suite(s) from device storage.";
                            }
                            UI_jTFKwsnk9.CGCJaHsiIM(str, false);
                        } else {
                            UI_jTFKwsnk9.CGCJaHsiIM(z3 ? "Pemindaian selesai. Semua suite .kfpack sudah terpasang." : "Scan complete. All .kfpack suites in storage are already installed.", false);
                        }
                        UI_jTFKwsnk9.GNJJJSAf(activity2);
                    }
                });
                return;
        }
    }

    public /* synthetic */ v459UqRFrH(boolean Ads_z, Activity activity) {
        this.GNJJJSAf = Ads_z;
        this.CGCJaHsiIM = activity;
    }
}
