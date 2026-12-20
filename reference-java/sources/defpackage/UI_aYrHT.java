package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class UI_aYrHT implements XKOUBzeFB {
    public final /* synthetic */ UI_tFO73nW AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ UI_aYrHT(UI_tFO73nW tfo73nw, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = tfo73nw;
    }

    @Override // defpackage.XKOUBzeFB
    public final void ezDzCv6(fQrfCTWK fqrfctwk, uWFZd8 uwfzd8) {
        switch (this.ADIKda) {
            case 0:
                if (uwfzd8 == uWFZd8.ON_STOP) {
                    Window window = this.AAWjF6fH.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                        break;
                    }
                }
                break;
            case 1:
                if (uwfzd8 == uWFZd8.ON_DESTROY) {
                    this.AAWjF6fH.AAWjF6fH.ADIKda = null;
                    if (!this.AAWjF6fH.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = this.AAWjF6fH.ul9uLJUM().f6rOkeW;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((otdHhCrB) it.next()).f6rOkeW();
                        }
                        linkedHashMap.clear();
                    }
                    UI_wa7yqk wa7yqkVar = this.AAWjF6fH.VqSO4Lt;
                    UI_tFO73nW tfo73nw = wa7yqkVar.ETXmI;
                    tfo73nw.getWindow().getDecorView().removeCallbacks(wa7yqkVar);
                    tfo73nw.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(wa7yqkVar);
                    break;
                }
                break;
            case 2:
                UI_tFO73nW tfo73nw2 = this.AAWjF6fH;
                if (tfo73nw2.LyrUgTu == null) {
                    Xfmgszs xfmgszs = (Xfmgszs) tfo73nw2.getLastNonConfigurationInstance();
                    if (xfmgszs != null) {
                        tfo73nw2.LyrUgTu = xfmgszs.f6rOkeW;
                    }
                    if (tfo73nw2.LyrUgTu == null) {
                        tfo73nw2.LyrUgTu = new aL9tOwuD(0);
                    }
                }
                tfo73nw2.ETXmI.UgSSdblux(this);
                break;
            default:
                if (uwfzd8 == uWFZd8.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    z76AP z76ap = this.AAWjF6fH.K9OlLG;
                    OnBackInvokedDispatcher f6rOkeW = RObBweKdv.f6rOkeW((UI_tFO73nW) fqrfctwk);
                    z76ap.getClass();
                    f6rOkeW.getClass();
                    z76ap.l844Z = f6rOkeW;
                    z76ap.ezDzCv6(z76ap.HFMOOd6dn);
                    break;
                }
                break;
        }
    }
}
