package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_cJB1w7ykp implements Runnable {
    public final /* synthetic */ String GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_cJB1w7ykp(String str, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.VjuiSz15) {
            case 0:
                WeakReference weakReference = KeyflawPresetEffectsHelper.VjuiSz15;
                KeyflawPresetEffectsHelper.C2fDXoB(this.GNJJJSAf);
                break;
            default:
                String str = this.GNJJJSAf;
                Context context = UI_mkTB6dO.CGCJaHsiIM;
                if (context != null) {
                    try {
                        Toast toast = UI_mkTB6dO.GKq38MfC;
                        if (toast != null) {
                            toast.cancel();
                        }
                    } catch (Throwable unused) {
                    }
                    Toast makeText = Toast.makeText(context, str, 0);
                    makeText.show();
                    UI_mkTB6dO.GKq38MfC = makeText;
                    break;
                }
                break;
        }
    }
}
