package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.MxOrvpb7;
import defpackage.w6epFAJOX;
import java.util.Objects;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        MxOrvpb7.A05T2PMh("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        MxOrvpb7 wDcZsq = MxOrvpb7.wDcZsq();
        Objects.toString(intent);
        wDcZsq.getClass();
        try {
            w6epFAJOX whjgU = w6epFAJOX.whjgU(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (w6epFAJOX.yzolvGg) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = whjgU.ADIKda;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    whjgU.ADIKda = goAsync;
                    if (whjgU.pCMOplmOO) {
                        goAsync.finish();
                        whjgU.ADIKda = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException unused) {
            MxOrvpb7.wDcZsq().getClass();
        }
    }
}
