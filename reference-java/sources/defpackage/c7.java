package defpackage;

import android.content.Context;
import android.os.IInterface;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class c7 implements Runnable {
    public final /* synthetic */ bn AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ c7(bn bnVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        bn bnVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (((IInterface) bnVar.rj2oTU) != null) {
                    Log.isLoggable("ServiceConnMgrImpl", 4);
                    Context context = (Context) bnVar.QVd7WzeM;
                    ic2VA ic2va = (ic2VA) bnVar.qLct9R1Ik;
                    ic2va.getClass();
                    context.unbindService(ic2va);
                    bnVar.ADIKda = false;
                    bnVar.rj2oTU = null;
                    bnVar.qLct9R1Ik = null;
                    ArrayList arrayList = (ArrayList) bnVar.ETXmI;
                    synchronized (arrayList) {
                        arrayList.clear();
                    }
                    bnVar.rGxYDgGQl();
                    return;
                }
                return;
            default:
                if (((IInterface) bnVar.rj2oTU) != null) {
                    bnVar.rj2oTU = null;
                    bnVar.rGxYDgGQl();
                    return;
                }
                return;
        }
    }
}
