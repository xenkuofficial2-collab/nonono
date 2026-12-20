package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes2.dex */
public final class wn0 {
    public final jq ezDzCv6;
    public final LinkedBlockingDeque f6rOkeW = new LinkedBlockingDeque();
    public final Callable whjgU;

    public wn0(a80 a80Var, jq jqVar) {
        this.whjgU = a80Var;
        this.ezDzCv6 = jqVar;
    }

    public final synchronized void f6rOkeW(int i) {
        LinkedBlockingDeque linkedBlockingDeque = this.f6rOkeW;
        int size = i - linkedBlockingDeque.size();
        for (int i2 = 0; i2 < size; i2++) {
            linkedBlockingDeque.add(this.ezDzCv6.whjgU(this.whjgU));
        }
    }

    public final synchronized h2YQEP whjgU() {
        f6rOkeW(1);
        return (h2YQEP) this.f6rOkeW.poll();
    }
}
