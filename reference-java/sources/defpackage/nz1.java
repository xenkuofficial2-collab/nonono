package defpackage;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class nz1 implements o90 {
    public final bn f6rOkeW;
    public final Activity whjgU;

    public nz1(Intent intent, Activity activity) {
        this.whjgU = activity;
        if (mj0.f6rOkeW(activity)) {
            this.f6rOkeW = new bn(activity.getApplicationContext(), "HpoaService", intent, new to(23));
        } else {
            this.f6rOkeW = null;
        }
    }
}
