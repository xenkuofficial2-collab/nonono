package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class Ads_q9 {
    public final t9 f6rOkeW;
    public final r9 whjgU = new r9("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");

    public Ads_q9(t9 t9Var, String str) {
        new AtomicLong();
        this.f6rOkeW = t9Var;
        new AtomicReference(str);
    }

    public static void f6rOkeW(Context context, String str, EOjDpU eOjDpU, ub0 ub0Var) {
        GLRender_Nah0nt.rGxYDgGQl(context, "Context cannot be null.");
        GLRender_Nah0nt.rGxYDgGQl(str, "adUnitId cannot be null.");
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) yd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new UI_Ym8an(context, str, eOjDpU, ub0Var, 3));
                return;
            }
        }
        new Graphics_vIPEtc6(context, str, eOjDpU.f6rOkeW, ub0Var).kYyJL6z();
    }
}
