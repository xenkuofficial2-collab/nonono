package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class fV0l4 implements A62Q2y {
    public final AtomicReference f6rOkeW;

    public fV0l4(m3VyhtPCr m3vyhtpcr) {
        this.f6rOkeW = new AtomicReference(m3vyhtpcr);
    }

    @Override // defpackage.A62Q2y
    public final Iterator iterator() {
        A62Q2y a62Q2y = (A62Q2y) this.f6rOkeW.getAndSet(null);
        if (a62Q2y != null) {
            return a62Q2y.iterator();
        }
        Analytics_xd5R7wH.UgSSdblux("This sequence can be consumed only once.");
        return null;
    }
}
