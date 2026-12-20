package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.Kbtp3P;
import defpackage.MxOrvpb7;
import defpackage.w6epFAJOX;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        MxOrvpb7.A05T2PMh("ConstrntProxyUpdtRecvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(intent != null ? intent.getAction() : null)) {
            w6epFAJOX.whjgU(context).ul9uLJUM.f6rOkeW(new Kbtp3P(0, intent, context, goAsync()));
        } else {
            MxOrvpb7.wDcZsq().getClass();
        }
    }
}
