package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.HJNK3PWbq;
import defpackage.gSRIzyH7;
import defpackage.jQytd8o;
import defpackage.lv1;
import defpackage.nq7dCf;
import defpackage.qiHTQ;
import defpackage.uJAF4F;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        HJNK3PWbq.whjgU(getApplicationContext());
        lv1 f6rOkeW = nq7dCf.f6rOkeW();
        f6rOkeW.Nz1TwXGk(string);
        f6rOkeW.ETXmI = qiHTQ.whjgU(i);
        if (string2 != null) {
            f6rOkeW.QVd7WzeM = Base64.decode(string2, 0);
        }
        uJAF4F ujaf4f = HJNK3PWbq.f6rOkeW().ul9uLJUM;
        ((Executor) ujaf4f.LyrUgTu).execute(new jQytd8o(ujaf4f, f6rOkeW.pCMOplmOO(), i2, new gSRIzyH7(this, 13, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
