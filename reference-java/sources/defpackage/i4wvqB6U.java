package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes2.dex */
public final class i4wvqB6U extends BroadcastReceiver {
    public Context f6rOkeW;
    public final Analytics_xm whjgU;

    public i4wvqB6U(Analytics_xm xmVar) {
        this.whjgU = xmVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            Object obj = this.whjgU.QVd7WzeM;
            throw null;
        }
    }
}
