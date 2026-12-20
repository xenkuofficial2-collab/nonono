package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class wr1 extends BqFEA {
    public final WeakReference whjgU;

    public wr1(gd gdVar) {
        this.whjgU = new WeakReference(gdVar);
    }

    @Override // defpackage.BqFEA
    public final void f6rOkeW(w1fUr94ul w1fur94ul) {
        gd gdVar = (gd) this.whjgU.get();
        if (gdVar != null) {
            gdVar.whjgU = w1fur94ul;
            try {
                ((kZqi2gTL) w1fur94ul.f6rOkeW).ofb4fG();
            } catch (RemoteException unused) {
            }
            UI_ktUO5n5xH ktuo5n5xh = gdVar.ul9uLJUM;
            if (ktuo5n5xh != null) {
                gd gdVar2 = (gd) ktuo5n5xh.AAWjF6fH;
                w1fUr94ul w1fur94ul2 = gdVar2.whjgU;
                if (w1fur94ul2 == null) {
                    gdVar2.f6rOkeW = null;
                } else if (gdVar2.f6rOkeW == null) {
                    gdVar2.f6rOkeW = w1fur94ul2.whjgU(null);
                }
                dFMsijD dfmsijd = new dFMsijD(gdVar2.f6rOkeW);
                UI_d22.u7AVZt5(dfmsijd, (Bundle) ktuo5n5xh.QVd7WzeM);
                WorkMgr_UtE8I3HR0 whjgU = dfmsijd.whjgU();
                Intent intent = (Intent) whjgU.AAWjF6fH;
                Context context = (Context) ktuo5n5xh.ETXmI;
                intent.setPackage(EffectDef_L2rF0s4.Nz1TwXGk(context));
                intent.setData((Uri) ktuo5n5xh.yzolvGg);
                context.startActivity(intent, (Bundle) whjgU.QVd7WzeM);
                Activity activity = (Activity) context;
                wr1 wr1Var = gdVar2.ezDzCv6;
                if (wr1Var == null) {
                    return;
                }
                activity.unbindService(wr1Var);
                gdVar2.whjgU = null;
                gdVar2.f6rOkeW = null;
                gdVar2.ezDzCv6 = null;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gd gdVar = (gd) this.whjgU.get();
        if (gdVar != null) {
            gdVar.whjgU = null;
            gdVar.f6rOkeW = null;
        }
    }
}
