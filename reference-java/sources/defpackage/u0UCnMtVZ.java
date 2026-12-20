package defpackage;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public abstract class u0UCnMtVZ {
    public static void f6rOkeW(Context context, String str, EOjDpU eOjDpU, JeXLXLO jeXLXLO) {
        GLRender_Nah0nt.rGxYDgGQl(context, "Context cannot be null.");
        GLRender_Nah0nt.rGxYDgGQl(str, "AdUnitId cannot be null.");
        GLRender_Nah0nt.rGxYDgGQl(eOjDpU, "AdRequest cannot be null.");
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) yd.ADIKda.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new UI_Ym8an(context, str, eOjDpU, jeXLXLO, 2));
                return;
            }
        }
        new Ads_hi(context, str).ezDzCv6(eOjDpU.f6rOkeW, jeXLXLO);
    }

    public abstract void whjgU(Activity activity);
}
