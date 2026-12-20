package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class dzCorlQ5 {
    public final Context f6rOkeW;
    public final ef whjgU;

    public dzCorlQ5(Context context, ef efVar) {
        this.f6rOkeW = context;
        this.whjgU = efVar;
    }

    public final void f6rOkeW(EOjDpU eOjDpU) {
        nc0 nc0Var = eOjDpU.f6rOkeW;
        Context context = this.f6rOkeW;
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) yd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new Ads_z71(this, 11, nc0Var));
                return;
            }
        }
        try {
            this.whjgU.SVzd8(as1.VqSO4Lt(context, nc0Var));
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }
}
