package defpackage;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class da0 {
    public final HashMap ezDzCv6;
    public final ja0 f6rOkeW;
    public final Executor whjgU;

    public da0(ja0 ja0Var, jq jqVar) {
        this.f6rOkeW = ja0Var;
        ja0Var.getClass();
        this.ezDzCv6 = new HashMap(ja0Var.f6rOkeW);
        this.whjgU = jqVar;
    }

    public final Analytics_xm f6rOkeW() {
        Analytics_xm xmVar = new Analytics_xm(this);
        ((ConcurrentHashMap) xmVar.AAWjF6fH).putAll(this.ezDzCv6);
        return xmVar;
    }

    public final void whjgU() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.V05dejO)).booleanValue()) {
            Analytics_xm f6rOkeW = f6rOkeW();
            f6rOkeW.kYyJL6z("action", "pecr");
            f6rOkeW.nccOKIk2y();
        }
    }
}
