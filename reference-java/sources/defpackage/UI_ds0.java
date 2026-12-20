package defpackage;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class UI_ds0 extends gs0 {
    public static final UI_ds0 ETXmI = new UI_ds0();

    @Override // defpackage.gs0
    public final void ezDzCv6(boolean Ads_z) {
        Iterator it = Collections.unmodifiableCollection(es0.ezDzCv6.f6rOkeW).iterator();
        while (it.hasNext()) {
            os0 os0Var = ((MLInfer_pr0) it.next()).ul9uLJUM;
            if (os0Var.whjgU.get() != 0) {
                Graphics_yhKfRoIU.YjE2wtb2.VyNX2(os0Var.ezDzCv6(), "setState", true != Ads_z ? "backgrounded" : "foregrounded", os0Var.f6rOkeW);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gs0
    public final boolean whjgU() {
        Iterator it = Collections.unmodifiableCollection(es0.ezDzCv6.whjgU).iterator();
        while (it.hasNext()) {
            View view = (View) ((MLInfer_pr0) it.next()).ezDzCv6.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
