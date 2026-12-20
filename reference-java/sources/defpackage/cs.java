package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class cs {
    public final String AAWjF6fH;
    public final Context ADIKda;
    public final WeakReference QVd7WzeM;

    public cs(UI_zs zsVar) {
        Context context = zsVar.getContext();
        this.ADIKda = context;
        this.AAWjF6fH = h32.YjE2wtb2.ezDzCv6.wDcZsq(context, zsVar.nccOKIk2y().ADIKda);
        this.QVd7WzeM = new WeakReference(zsVar);
    }

    public boolean ADIKda(String str, String[] strArr) {
        return pCMOplmOO(str);
    }

    public void HFMOOd6dn() {
    }

    public void K9OlLG(int i) {
    }

    public void LyrUgTu(int i) {
    }

    public boolean QVd7WzeM(String str, String[] strArr, ur urVar) {
        return pCMOplmOO(str);
    }

    public abstract void VqSO4Lt();

    public abstract boolean pCMOplmOO(String str);

    public final void qLct9R1Ik(String str, String str2, String str3, String str4) {
        pj0.whjgU.post(new UI_b3zS3vS(this, str, str2, str3, str4, 2));
    }

    public final /* synthetic */ void rj2oTU(HashMap hashMap) {
        UI_zs zsVar = (UI_zs) this.QVd7WzeM.get();
        if (zsVar != null) {
            zsVar.ezDzCv6("onPrecacheEvent", hashMap);
        }
    }

    public void wZgCypW(int i) {
    }

    public void yzolvGg(int i) {
    }
}
