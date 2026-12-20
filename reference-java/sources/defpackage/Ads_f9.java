package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class Ads_f9 implements Application.ActivityLifecycleCallbacks {
    public Application AAWjF6fH;
    public Activity ADIKda;
    public UI_Q0IZm K9OlLG;
    public long qLct9R1Ik;
    public final Object QVd7WzeM = new Object();
    public final AtomicBoolean ETXmI = new AtomicBoolean(true);
    public boolean yzolvGg = false;
    public final ArrayList LyrUgTu = new ArrayList();
    public final ArrayList wZgCypW = new ArrayList();
    public boolean VqSO4Lt = false;

    public final void f6rOkeW(Activity activity) {
        synchronized (this.QVd7WzeM) {
            try {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.ADIKda = activity;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.QVd7WzeM) {
            try {
                Activity activity2 = this.ADIKda;
                if (activity2 == null) {
                    return;
                }
                if (activity2.equals(activity)) {
                    this.ADIKda = null;
                }
                ArrayList arrayList = this.wZgCypW;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    try {
                        ((x80) obj).ul9uLJUM();
                    } catch (Exception e) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AppActivityTracker.ActivityListener.onActivityDestroyed", e);
                        int i2 = s90.whjgU;
                        s90.l844Z();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        f6rOkeW(activity);
        synchronized (this.QVd7WzeM) {
            ArrayList arrayList = this.wZgCypW;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                try {
                    ((x80) obj).ezDzCv6();
                } catch (Exception e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AppActivityTracker.ActivityListener.onActivityPaused", e);
                    int i2 = s90.whjgU;
                    s90.l844Z();
                }
            }
        }
        this.yzolvGg = true;
        UI_Q0IZm q0IZm = this.K9OlLG;
        if (q0IZm != null) {
            UI_d22.ETXmI.removeCallbacks(q0IZm);
        }
        oj0 oj0Var = UI_d22.ETXmI;
        UI_Q0IZm q0IZm2 = new UI_Q0IZm(27, this);
        this.K9OlLG = q0IZm2;
        oj0Var.postDelayed(q0IZm2, this.qLct9R1Ik);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        f6rOkeW(activity);
        int i = 0;
        this.yzolvGg = false;
        boolean andSet = this.ETXmI.getAndSet(true);
        UI_Q0IZm q0IZm = this.K9OlLG;
        if (q0IZm != null) {
            UI_d22.ETXmI.removeCallbacks(q0IZm);
        }
        synchronized (this.QVd7WzeM) {
            ArrayList arrayList = this.wZgCypW;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                try {
                    ((x80) obj).whjgU();
                } catch (Exception e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AppActivityTracker.ActivityListener.onActivityResumed", e);
                    int i3 = s90.whjgU;
                    s90.l844Z();
                }
            }
            if (andSet) {
                int i4 = s90.whjgU;
                s90.ezDzCv6("App Net_is still foreground.");
            } else {
                ArrayList arrayList2 = this.LyrUgTu;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    try {
                        ((g9) obj2).rinpGNjq6(true);
                    } catch (Exception unused) {
                        int i5 = s90.whjgU;
                        s90.l844Z();
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        f6rOkeW(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
