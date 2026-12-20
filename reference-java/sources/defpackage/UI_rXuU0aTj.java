package defpackage;

import android.app.Dialog;
import android.view.View;
import com.alluka.keyflawx.playback.FrameStepManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_rXuU0aTj implements View.OnClickListener {
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_rXuU0aTj(int i) {
        this.VjuiSz15 = i;
    }

    private final void VjuiSz15(View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.VjuiSz15) {
            case 0:
                break;
            case 1:
                if (FrameStepManager.VjuiSz15) {
                    FrameStepManager.GKq38MfC();
                    break;
                }
                break;
            case 2:
                NcQeFSyUU.VjuiSz15.clear();
                UI_f3UpLYpsfx.sJLpDVHI.post(new UI_rfDOEE8y6(8));
                break;
            default:
                Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                break;
        }
    }
}
