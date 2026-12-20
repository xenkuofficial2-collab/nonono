package defpackage;

import android.os.SystemClock;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class UI_yq implements Runnable {
    public final /* synthetic */ Graphics_cr AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ UI_yq(Graphics_cr crVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = crVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Graphics_cr crVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                crVar.ezDzCv6("surfaceCreated", new String[0]);
                break;
            case 1:
                crVar.ezDzCv6("surfaceDestroyed", new String[0]);
                break;
            case 2:
                crVar.ezDzCv6("firstFrameRendered", new String[0]);
                break;
            default:
                boolean Ads_z = crVar.K9OlLG;
                ImageView imageView = crVar.u7AVZt5;
                if (Ads_z && imageView.getParent() != null) {
                    crVar.AAWjF6fH.removeView(imageView);
                }
                xq xqVar = crVar.wZgCypW;
                if (xqVar != null && crVar.kYyJL6z != null) {
                    h32 h32Var = h32.YjE2wtb2;
                    h32Var.QVd7WzeM.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (xqVar.getBitmap(crVar.kYyJL6z) != null) {
                        crVar.nccOKIk2y = true;
                    }
                    h32Var.QVd7WzeM.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (s90.whjgU()) {
                        StringBuilder sb = new StringBuilder(String.valueOf(elapsedRealtime2).length() + 26);
                        sb.append("Spinner frame grab took ");
                        sb.append(elapsedRealtime2);
                        sb.append("ms");
                        s90.f6rOkeW(sb.toString());
                    }
                    if (elapsedRealtime2 > crVar.LyrUgTu) {
                        s90.HFMOOd6dn("Spinner frame grab crossed jank threshold! Suspending spinner.");
                        crVar.rj2oTU = false;
                        crVar.kYyJL6z = null;
                        bd bdVar = crVar.ETXmI;
                        if (bdVar != null) {
                            bdVar.ezDzCv6("spinner_jank", Long.toString(elapsedRealtime2));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
