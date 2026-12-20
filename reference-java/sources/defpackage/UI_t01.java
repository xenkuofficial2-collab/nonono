package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class UI_t01 {
    public final Set f6rOkeW;
    public final UI_b11 whjgU;

    public UI_t01(UI_b11 b11Var, Set set) {
        this.f6rOkeW = set;
        this.whjgU = b11Var;
    }

    public final HashMap ezDzCv6() {
        HashMap hashMap = new HashMap();
        Iterator it = this.f6rOkeW.iterator();
        while (it.hasNext()) {
            ((UI_u01) it.next()).whjgU(hashMap);
        }
        return hashMap;
    }

    public final HashMap f6rOkeW() {
        HashMap hashMap = new HashMap();
        Iterator it = this.f6rOkeW.iterator();
        while (it.hasNext()) {
            ((UI_u01) it.next()).ezDzCv6(hashMap);
        }
        return hashMap;
    }

    public final HashMap whjgU(Context context, View view) {
        HashMap hashMap = new HashMap();
        Iterator it = this.f6rOkeW.iterator();
        while (it.hasNext()) {
            ((UI_u01) it.next()).ul9uLJUM(hashMap, context, view);
        }
        return hashMap;
    }
}
