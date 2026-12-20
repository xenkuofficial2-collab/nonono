package defpackage;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UGM7yn implements oag2jA1E {
    public static final AtomicReference f6rOkeW = new AtomicReference();

    @Override // defpackage.oag2jA1E
    public final void f6rOkeW(boolean Ads_z) {
        Random random = Analytics_viSpF.AAWjF6fH;
        synchronized (Analytics_viSpF.class) {
            Iterator it = Analytics_viSpF.QVd7WzeM.values().iterator();
            while (it.hasNext()) {
                ((Net_oej9VB3) it.next()).l844Z(Ads_z);
            }
        }
    }
}
