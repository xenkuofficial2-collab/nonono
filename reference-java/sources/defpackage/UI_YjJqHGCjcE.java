package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_YjJqHGCjcE implements View.OnClickListener {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_YjJqHGCjcE(int i, Object obj, Object obj2) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
        this.CGCJaHsiIM = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nxVuPiezEV nxvupiezev;
        switch (this.VjuiSz15) {
            case 0:
                TextView textView = (TextView) this.GNJJJSAf;
                Activity activity = (Activity) this.CGCJaHsiIM;
                textView.setEnabled(false);
                textView.setAlpha(0.65f);
                textView.setText("Checking...");
                nxVuPiezEV nxvupiezev2 = nxVuPiezEV.be1UVu8;
                if (nxvupiezev2 == null) {
                    synchronized (nxVuPiezEV.class) {
                        nxvupiezev = nxVuPiezEV.be1UVu8;
                        if (nxvupiezev == null) {
                            nxvupiezev = new nxVuPiezEV(activity);
                            nxVuPiezEV.be1UVu8 = nxvupiezev;
                        }
                    }
                    nxvupiezev2 = nxvupiezev;
                }
                nxvupiezev2.UHRdfFZU.execute(new Net_hVmNpvfJju(5, nxvupiezev2, new UI_dHa60aAs(textView, activity)));
                return;
            case 1:
                KeyflawPresetEffectsHelper.CGCJaHsiIM((Context) this.GNJJJSAf, (UI_OMGi4GY) this.CGCJaHsiIM);
                return;
            case 2:
                KeyflawPresetEffectsHelper.VjuiSz15((Context) this.GNJJJSAf, (Dialog) this.CGCJaHsiIM);
                return;
            case 3:
                ((Dialog) this.GNJJJSAf).dismiss();
                ((UI_OMGi4GY) this.CGCJaHsiIM).run();
                return;
            case 4:
                HashSet hashSet = UI_jTFKwsnk9.IIZXRTC;
                String str = (String) this.GNJJJSAf;
                if (!hashSet.remove(str)) {
                    hashSet.add(str);
                }
                UI_jTFKwsnk9.GNJJJSAf((Activity) this.CGCJaHsiIM);
                return;
            case 5:
                Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                UI_jTFKwsnk9.VjuiSz15((Activity) this.CGCJaHsiIM, (RVOPG4v9f) this.GNJJJSAf);
                return;
            default:
                UI_jTFKwsnk9.GKq38MfC = "";
                EditText editText = UI_jTFKwsnk9.UHRdfFZU;
                if (editText != null) {
                    editText.setText("");
                }
                ((FrameLayout) this.GNJJJSAf).setVisibility(8);
                UI_jTFKwsnk9.GNJJJSAf((Activity) this.CGCJaHsiIM);
                return;
        }
    }

    public /* synthetic */ UI_YjJqHGCjcE(Activity activity, RVOPG4v9f rVOPG4v9f) {
        this.VjuiSz15 = 5;
        this.CGCJaHsiIM = activity;
        this.GNJJJSAf = rVOPG4v9f;
    }
}
