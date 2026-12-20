package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.HJNK3PWbq;
import defpackage.jQytd8o;
import defpackage.jWmbC7V0;
import defpackage.lv1;
import defpackage.nq7dCf;
import defpackage.qiHTQ;
import defpackage.uJAF4F;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int f6rOkeW = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        HJNK3PWbq.whjgU(context);
        lv1 f6rOkeW2 = nq7dCf.f6rOkeW();
        f6rOkeW2.Nz1TwXGk(queryParameter);
        f6rOkeW2.ETXmI = qiHTQ.whjgU(intValue);
        if (queryParameter2 != null) {
            f6rOkeW2.QVd7WzeM = Base64.decode(queryParameter2, 0);
        }
        uJAF4F ujaf4f = HJNK3PWbq.f6rOkeW().ul9uLJUM;
        ((Executor) ujaf4f.LyrUgTu).execute(new jQytd8o(ujaf4f, f6rOkeW2.pCMOplmOO(), i, new jWmbC7V0(0)));
    }
}
