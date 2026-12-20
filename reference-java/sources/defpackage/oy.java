package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class oy implements x8 {
    public final Executor AAWjF6fH;
    public final UI_zs ADIKda;
    public final AtomicReference QVd7WzeM = new AtomicReference();

    public oy(UI_zs zsVar, Executor executor) {
        this.ADIKda = zsVar;
        this.AAWjF6fH = executor;
    }

    @Override // defpackage.x8
    public final synchronized void xBmcM(w8 w8Var) {
        UI_zs zsVar = this.ADIKda;
        if (zsVar != null) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UU8WC0B)).booleanValue()) {
                boolean Ads_z = w8Var.AAWjF6fH;
                AtomicReference atomicReference = this.QVd7WzeM;
                if (Ads_z) {
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.AAWjF6fH.execute(new jt(zsVar, 3));
                    }
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference.getAndSet(bool2))) {
                        this.AAWjF6fH.execute(new jt(zsVar, 2));
                    }
                }
            }
        }
    }
}
