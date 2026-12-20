package defpackage;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ms0 {
    public static final ms0 ul9uLJUM;
    public boolean ezDzCv6;
    public WeakReference f6rOkeW;
    public boolean whjgU;

    static {
        ms0 ms0Var = new ms0();
        ms0Var.whjgU = false;
        ms0Var.ezDzCv6 = false;
        ul9uLJUM = ms0Var;
    }

    public final void f6rOkeW(boolean Ads_z, boolean z2) {
        if ((z2 || Ads_z) == (this.ezDzCv6 || this.whjgU)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(es0.ezDzCv6.f6rOkeW).iterator();
        while (it.hasNext()) {
            os0 os0Var = ((MLInfer_pr0) it.next()).ul9uLJUM;
            boolean z3 = z2 || Ads_z;
            if (os0Var.whjgU.get() != 0) {
                Graphics_yhKfRoIU.YjE2wtb2.VyNX2(os0Var.ezDzCv6(), "setDeviceLockState", true != z3 ? "unlocked" : "locked");
            }
        }
    }
}
