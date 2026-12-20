package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CcmCZst implements oag2jA1E {
    public static final AtomicReference f6rOkeW = new AtomicReference();

    @Override // defpackage.oag2jA1E
    public final void f6rOkeW(boolean Ads_z) {
        synchronized (Analytics_xAHeaZ.QVd7WzeM) {
            try {
                ArrayList arrayList = new ArrayList(Analytics_xAHeaZ.ETXmI.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Analytics_xAHeaZ xaheaz = (Analytics_xAHeaZ) obj;
                    if (xaheaz.l844Z.get()) {
                        Iterator it = xaheaz.ADIKda.iterator();
                        while (it.hasNext()) {
                            Analytics_xAHeaZ xaheaz2 = ((zkN2R) it.next()).f6rOkeW;
                            if (!Ads_z) {
                                ((zbBakjMk) xaheaz2.pCMOplmOO.get()).whjgU();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
