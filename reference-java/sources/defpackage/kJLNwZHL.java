package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class kJLNwZHL implements LBGuNyY {
    public volatile Set f6rOkeW;
    public volatile Set whjgU;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
    
        throw r0;
     */
    @Override // defpackage.LBGuNyY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        if (this.whjgU == null) {
            synchronized (this) {
                try {
                    if (this.whjgU == null) {
                        this.whjgU = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            Iterator it = this.f6rOkeW.iterator();
                            while (it.hasNext()) {
                                this.whjgU.add(((LBGuNyY) it.next()).get());
                            }
                            this.f6rOkeW = null;
                        }
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.whjgU);
    }
}
