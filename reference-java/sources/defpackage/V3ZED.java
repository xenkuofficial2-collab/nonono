package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class V3ZED extends kHWqQYCGQ implements l79ozV {
    public final Set u7AVZt5;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V3ZED(Context context, Looper looper, int i, t1 t1Var, wYr1dHXGM wyr1dhxgm, nnNc7duRq nnnc7durq) {
        super(context, looper, r3, r4, i, new WorkMgr_ODfsaj(20, wyr1dhxgm), new g6(17, nnnc7durq), (String) t1Var.ETXmI);
        e02 f6rOkeW = e02.f6rOkeW(context);
        K6RMlE k6RMlE = K6RMlE.ul9uLJUM;
        GLRender_Nah0nt.rj2oTU(wyr1dhxgm);
        GLRender_Nah0nt.rj2oTU(nnnc7durq);
        Set set = (Set) t1Var.AAWjF6fH;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                Analytics_xd5R7wH.UgSSdblux("Expanding scopes Net_is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.u7AVZt5 = set;
    }

    @Override // defpackage.kHWqQYCGQ
    public final Account K9OlLG() {
        return null;
    }

    @Override // defpackage.kHWqQYCGQ
    public final Set rj2oTU() {
        return this.u7AVZt5;
    }

    @Override // defpackage.l79ozV
    public final Set whjgU() {
        return QVd7WzeM() ? this.u7AVZt5 : Collections.EMPTY_SET;
    }
}
