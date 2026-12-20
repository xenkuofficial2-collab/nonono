package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import java.Ads_io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class UI_ddjPYwV implements Runnable {
    public final int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object ETXmI;
    public final Object QVd7WzeM;

    public /* synthetic */ UI_ddjPYwV(int i, int i2, Object obj, Object obj2, boolean Ads_z) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
        this.ETXmI = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Object obj = this.ETXmI;
        int i2 = this.AAWjF6fH;
        Object obj2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i2);
                break;
            case 1:
                rDW3mB rdw3mb = (rDW3mB) obj;
                Serializable serializable = (Serializable) ((UI_ld9AgrP2i) obj2).AAWjF6fH;
                String str = (String) rdw3mb.f6rOkeW.get(Integer.valueOf(i2));
                if (str != null) {
                    I4gUKVwnF i4gUKVwnF = (I4gUKVwnF) rdw3mb.l844Z.get(str);
                    if (i4gUKVwnF == null) {
                        rdw3mb.HFMOOd6dn.remove(str);
                        rdw3mb.UgSSdblux.put(str, serializable);
                        break;
                    } else {
                        Rkbbp rkbbp = i4gUKVwnF.f6rOkeW;
                        if (rdw3mb.ul9uLJUM.remove(str)) {
                            rkbbp.whjgU(serializable);
                            break;
                        }
                    }
                }
                break;
            case 2:
                ((rDW3mB) obj).f6rOkeW(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                break;
            case 3:
                ((n3M2wu) obj).AAWjF6fH.l844Z(i2, (Bundle) obj2);
                break;
            case 4:
                ((WorkMgr_OgKx9F5m) obj2).f6rOkeW((Intent) obj, i2);
                break;
            case 5:
                ((SystemForegroundService) obj).yzolvGg.notify(i2, (Notification) obj2);
                break;
            case 6:
                try {
                    ((ROaJSeDg) obj2).ADIKda(i2, 4, (String) obj);
                    break;
                } catch (mgRwaxGA e) {
                    ROaJSeDg.pCMOplmOO.l844Z("notifyModuleCompleted failed", e);
                    return;
                }
            case 7:
                Iterator it = ((CopyOnWriteArraySet) obj2).iterator();
                while (it.hasNext()) {
                    ga0 ga0Var = (ga0) obj;
                    cb0 cb0Var = (cb0) it.next();
                    if (!cb0Var.ul9uLJUM) {
                        if (i2 != -1) {
                            cb0Var.whjgU.v1apS(i2);
                        }
                        cb0Var.ezDzCv6 = true;
                        ga0Var.mo305wZgCypW(cb0Var.f6rOkeW);
                    }
                }
                break;
            default:
                ((j71) obj2).rGxYDgGQl(i2, (h2YQEP) obj);
                break;
        }
    }

    public /* synthetic */ UI_ddjPYwV(Object obj, int i, Object obj2, int i2) {
        this.ADIKda = i2;
        this.ETXmI = obj;
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ UI_ddjPYwV(Object obj, Object obj2, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = i;
    }
}
