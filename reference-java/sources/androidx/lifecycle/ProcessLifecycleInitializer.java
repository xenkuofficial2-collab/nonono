package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.CLv2hWA9;
import defpackage.Q2uPu3dxP;
import defpackage.RT9CvVFh;
import defpackage.WL2GGVY;
import defpackage.iSrlW8ZYG;
import defpackage.qqZO0sEn;
import defpackage.uWFZd8;
import defpackage.un0;
import defpackage.xd5R7wH;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements Q2uPu3dxP {
    @Override // defpackage.Q2uPu3dxP
    public final List f6rOkeW() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.Q2uPu3dxP
    public final Object whjgU(Context context) {
        context.getClass();
        un0 v1apS = un0.v1apS(context);
        v1apS.getClass();
        if (!((HashSet) v1apS.ETXmI).contains(ProcessLifecycleInitializer.class)) {
            xd5R7wH.UgSSdblux("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!CLv2hWA9.f6rOkeW.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new qqZO0sEn());
        }
        RT9CvVFh rT9CvVFh = RT9CvVFh.VqSO4Lt;
        rT9CvVFh.getClass();
        rT9CvVFh.yzolvGg = new Handler();
        rT9CvVFh.LyrUgTu.ul9uLJUM(uWFZd8.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new WL2GGVY(rT9CvVFh));
        return rT9CvVFh;
    }
}
