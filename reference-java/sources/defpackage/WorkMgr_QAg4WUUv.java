package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* loaded from: classes.dex */
public final class WorkMgr_QAg4WUUv {
    public final ComponentName f6rOkeW;
    public final PoseTrack_SidGeT8 whjgU;

    static {
        DepthMeshTextureRenderer.A05T2PMh("SystemJobInfoConverter");
    }

    public WorkMgr_QAg4WUUv(Context context, PoseTrack_SidGeT8 sidGeT8) {
        this.whjgU = sidGeT8;
        this.f6rOkeW = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
