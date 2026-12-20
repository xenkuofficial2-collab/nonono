package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class UI_fAumtwso extends FrameLayout {
    public final /* synthetic */ Activity VjuiSz15;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_fAumtwso(Activity activity) {
        super(activity);
        this.VjuiSz15 = activity;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            this.VjuiSz15.finishAffinity();
        }
        return true;
    }
}
