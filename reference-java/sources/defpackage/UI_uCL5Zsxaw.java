package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.alluka.keyflawx.ui.PickWhipManager;

/* loaded from: classes3.dex */
public final class UI_uCL5Zsxaw implements OeH2scV0n {
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Window window;
        View decorView;
        PickWhipManager.wMfnL4Ss(!PickWhipManager.UHRdfFZU);
        Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
        if (GKq38MfC != null && (window = GKq38MfC.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.performHapticFeedback(4);
        }
        return RHta768t.f6rOkeW;
    }
}
