package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class AUJhBeU7T extends BroadcastReceiver {
    public static final AtomicReference whjgU = new AtomicReference();
    public final Context f6rOkeW;

    public AUJhBeU7T(Context context) {
        this.f6rOkeW = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (Analytics_xAHeaZ.QVd7WzeM) {
            try {
                Iterator it = ((z7o6oS) Analytics_xAHeaZ.ETXmI.values()).iterator();
                while (it.hasNext()) {
                    ((Analytics_xAHeaZ) it.next()).ul9uLJUM();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6rOkeW.unregisterReceiver(this);
    }
}
