package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import com.alluka.keyflawx.ui.MoveStyleManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_pfq6gPyJW1 implements View.OnClickListener {
    public final /* synthetic */ Context CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public /* synthetic */ UI_pfq6gPyJW1(INj0gv iNj0gv, Context context, Object obj, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = iNj0gv;
        this.CGCJaHsiIM = context;
        this.gF9zmS4 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.VjuiSz15) {
            case 0:
                KeyflawPresetEffectsHelper.sJLpDVHI((INj0gv) this.GNJJJSAf, this.CGCJaHsiIM);
                ((UI_OMGi4GY) this.gF9zmS4).run();
                break;
            case 1:
                if (KeyflawPresetEffectsHelper.Pklcmu2((INj0gv) this.GNJJJSAf, this.CGCJaHsiIM, true)) {
                    ((Dialog) this.gF9zmS4).dismiss();
                    break;
                }
                break;
            default:
                view.performHapticFeedback(4);
                MoveStyleManager.UHRdfFZU(this.CGCJaHsiIM, (String) this.GNJJJSAf);
                ((Dialog) this.gF9zmS4).dismiss();
                break;
        }
    }

    public /* synthetic */ UI_pfq6gPyJW1(Context context, String str, Dialog dialog) {
        this.VjuiSz15 = 2;
        this.CGCJaHsiIM = context;
        this.GNJJJSAf = str;
        this.gF9zmS4 = dialog;
    }
}
