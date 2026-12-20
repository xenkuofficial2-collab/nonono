package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.widget.TextView;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_OMGi4GY implements Runnable {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ boolean GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public /* synthetic */ UI_OMGi4GY(iOqvwtUm ioqvwtum, lavxrMEB lavxrmeb, boolean Ads_z) {
        this.VjuiSz15 = 1;
        this.CGCJaHsiIM = ioqvwtum;
        this.gF9zmS4 = lavxrmeb;
        this.GNJJJSAf = Ads_z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        String str;
        switch (this.VjuiSz15) {
            case 0:
                KeyflawPresetEffectsHelper.GNJJJSAf((TextView) this.CGCJaHsiIM, this.GNJJJSAf, (TextView) this.gF9zmS4);
                break;
            case 1:
                ((iOqvwtUm) this.CGCJaHsiIM).VjuiSz15((lavxrMEB) this.gF9zmS4, this.GNJJJSAf);
                break;
            default:
                RVOPG4v9f rVOPG4v9f = (RVOPG4v9f) this.gF9zmS4;
                boolean Ads_z = this.GNJJJSAf;
                StringBuilder sb2 = Ads_z ? new StringBuilder("Menghapus \"") : new StringBuilder("Removing \"");
                sb2.append(rVOPG4v9f.GKq38MfC);
                sb2.append("\"...");
                String sb3 = sb2.toString();
                Activity activity = (Activity) this.CGCJaHsiIM;
                UI_jTFKwsnk9.gF9zmS4(activity, sb3);
                if (Ads_z) {
                    sb = new StringBuilder("Suite \"");
                    sb.append(rVOPG4v9f.GKq38MfC);
                    str = "\" telah dihapus.";
                } else {
                    sb = new StringBuilder("Removed suite \"");
                    sb.append(rVOPG4v9f.GKq38MfC);
                    str = "\".";
                }
                sb.append(str);
                UI_jTFKwsnk9.CGCJaHsiIM(sb.toString(), false);
                new Thread(new UI_HtnQgChI(activity, rVOPG4v9f, 1)).start();
                break;
        }
    }

    public /* synthetic */ UI_OMGi4GY(KeyEvent.Callback callback, boolean Ads_z, Object obj, int i) {
        this.VjuiSz15 = i;
        this.CGCJaHsiIM = callback;
        this.GNJJJSAf = Ads_z;
        this.gF9zmS4 = obj;
    }
}
