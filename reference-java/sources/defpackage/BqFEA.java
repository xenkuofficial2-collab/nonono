package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes2.dex */
public abstract class BqFEA implements ServiceConnection {
    public Context f6rOkeW;

    public abstract void f6rOkeW(w1fUr94ul w1fur94ul);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        chSjDiT chsjdit;
        if (this.f6rOkeW == null) {
            Analytics_xd5R7wH.UgSSdblux("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = FTMKC.ADIKda;
        if (iBinder == null) {
            chsjdit = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(chSjDiT.l844Z);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof chSjDiT)) {
                kZqi2gTL kzqi2gtl = new kZqi2gTL();
                kzqi2gtl.ADIKda = iBinder;
                chsjdit = kzqi2gtl;
            } else {
                chsjdit = (chSjDiT) queryLocalInterface;
            }
        }
        f6rOkeW(new w1fUr94ul(chsjdit, componentName));
    }
}
