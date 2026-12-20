package defpackage;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class me0 {
    public qx9TyZzY f6rOkeW;
    public final Context whjgU;

    public me0(Context context) {
        this.whjgU = context;
    }

    public final h2YQEP f6rOkeW() {
        try {
            Context context = this.whjgU;
            ATTRWEt aTTRWEt = ATTRWEt.f6rOkeW;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                aTTRWEt.f6rOkeW();
            }
            faEhE faehe = (i >= 30 ? aTTRWEt.f6rOkeW() : 0) >= 5 ? new faEhE(context) : null;
            qx9TyZzY qx9tyzzy = faehe != null ? new qx9TyZzY(faehe) : null;
            this.f6rOkeW = qx9tyzzy;
            return qx9tyzzy == null ? PoseTrack_fr1.j8bBm6Bc(new IllegalStateException("MeasurementManagerFutures Net_is null")) : qx9tyzzy.whjgU();
        } catch (Exception e) {
            return PoseTrack_fr1.j8bBm6Bc(e);
        }
    }
}
