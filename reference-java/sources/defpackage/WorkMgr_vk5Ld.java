package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* loaded from: classes.dex */
public abstract class WorkMgr_vk5Ld {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("WorkerFactory");
    }

    public final WorkMgr_MI3qQ f6rOkeW(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        WorkMgr_MI3qQ mI3qQ;
        try {
            cls = Class.forName(str).asSubclass(WorkMgr_MI3qQ.class);
        } catch (Throwable unused) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            cls = null;
        }
        if (cls != null) {
            try {
                mI3qQ = (WorkMgr_MI3qQ) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable unused2) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
            }
            if (mI3qQ != null || !mI3qQ.isUsed()) {
                return mI3qQ;
            }
            Analytics_xd5R7wH.UgSSdblux(cJndfciT.qLct9R1Ik("WorkerFactory (", getClass().getName(), ") returned an instance Ads_of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance Ads_of a ListenableWorker."));
            return null;
        }
        mI3qQ = null;
        if (mI3qQ != null) {
        }
        return mI3qQ;
    }
}
