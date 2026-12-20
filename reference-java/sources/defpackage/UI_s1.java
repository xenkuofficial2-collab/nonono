package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UI_s1 implements View.OnClickListener {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public UI_s1(Net_M1A8Hm7 m1A8Hm7) {
        this.ADIKda = 0;
        Objects.requireNonNull(m1A8Hm7);
        this.AAWjF6fH = m1A8Hm7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) obj;
                View view2 = (View) m1A8Hm7.ETXmI;
                if (view2 != null) {
                    ((Activity) m1A8Hm7.AAWjF6fH).runOnUiThread(new Graphics_d10(m1A8Hm7, 16, view2));
                    break;
                }
                break;
            case 1:
                ((UI_ll) obj).VqSO4Lt(true);
                break;
            case 2:
                UI_qPOQV9uC qpoqv9uc = (UI_qPOQV9uC) obj;
                qpoqv9uc.rDKpR1 = 2;
                qpoqv9uc.AAWjF6fH.finish();
                break;
            default:
                ((UI_q80) obj).AAWjF6fH.whjgU = true;
                break;
        }
    }

    public /* synthetic */ UI_s1(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_s1(UI_ll llVar) {
        this.ADIKda = 1;
        Objects.requireNonNull(llVar);
        this.AAWjF6fH = llVar;
    }
}
