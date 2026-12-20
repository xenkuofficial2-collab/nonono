package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class w implements ServiceConnection {
    public final z30 f6rOkeW;
    public final /* synthetic */ Graphics_o35Jb whjgU;

    public /* synthetic */ w(Graphics_o35Jb o35jb, z30 z30Var) {
        Objects.requireNonNull(o35jb);
        this.whjgU = o35jb;
        this.f6rOkeW = z30Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        r8 p8Var;
        PoseTrack_m6rBuRHqC.rDKpR1();
        int i = q8.ADIKda;
        if (iBinder == null) {
            p8Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            p8Var = queryLocalInterface instanceof r8 ? (r8) queryLocalInterface : new p8(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 4);
        }
        Graphics_o35Jb o35jb = this.whjgU;
        o35jb.yzolvGg = p8Var;
        o35jb.AAWjF6fH = 2;
        this.f6rOkeW.ul9uLJUM(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        PoseTrack_m6rBuRHqC.IexGxNR();
        Graphics_o35Jb o35jb = this.whjgU;
        o35jb.yzolvGg = null;
        o35jb.AAWjF6fH = 0;
    }
}
