package defpackage;

import android.os.Looper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class kc0 {
    public final boolean ADIKda;
    public final Object HFMOOd6dn;
    public final ArrayDeque UgSSdblux;
    public final qa0 ezDzCv6;
    public final Thread f6rOkeW;
    public final ArrayDeque l844Z;
    public boolean pCMOplmOO;
    public final CopyOnWriteArraySet ul9uLJUM;
    public final rm0 whjgU;

    public kc0(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, Timeline_t78RT t78rt, qa0 qa0Var, boolean Ads_z) {
        this.f6rOkeW = thread;
        this.ul9uLJUM = copyOnWriteArraySet;
        this.ezDzCv6 = qa0Var;
        this.HFMOOd6dn = new Object();
        this.l844Z = new ArrayDeque();
        this.UgSSdblux = new ArrayDeque();
        this.whjgU = (looper == null || t78rt == null || qa0Var == null) ? null : t78rt.nATouEU(looper, new ac0(0, this));
        this.ADIKda = Ads_z;
    }

    public final void ezDzCv6(int i, ga0 ga0Var) {
        if (this.ADIKda) {
            PoseTrack_ATPsxy9L.QsFrG(Thread.currentThread() == this.f6rOkeW);
        }
        this.UgSSdblux.add(new UI_ddjPYwV(i, 7, new CopyOnWriteArraySet(this.ul9uLJUM), ga0Var, false));
    }

    public final void f6rOkeW(Object obj) {
        obj.getClass();
        synchronized (this.HFMOOd6dn) {
            try {
                if (this.pCMOplmOO) {
                    return;
                }
                this.ul9uLJUM.add(new cb0(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l844Z() {
        if (this.ADIKda) {
            PoseTrack_ATPsxy9L.QsFrG(Thread.currentThread() == this.f6rOkeW);
        }
        synchronized (this.HFMOOd6dn) {
            this.pCMOplmOO = true;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.ul9uLJUM;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            cb0 cb0Var = (cb0) it.next();
            qa0 qa0Var = this.ezDzCv6;
            cb0Var.ul9uLJUM = true;
            if (qa0Var != null && cb0Var.ezDzCv6) {
                cb0Var.ezDzCv6 = false;
                qa0Var.f6rOkeW(cb0Var.f6rOkeW, cb0Var.whjgU.u7AVZt5());
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void ul9uLJUM() {
        if (this.ADIKda) {
            PoseTrack_ATPsxy9L.QsFrG(Thread.currentThread() == this.f6rOkeW);
        }
        ArrayDeque arrayDeque = this.UgSSdblux;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.ezDzCv6 != null) {
            rm0 rm0Var = this.whjgU;
            rm0Var.getClass();
            if (!rm0Var.f6rOkeW.hasMessages(1)) {
                rm0Var.ul9uLJUM(rm0Var.whjgU(1));
            }
        }
        ArrayDeque arrayDeque2 = this.l844Z;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void whjgU(Object obj) {
        if (this.ADIKda) {
            PoseTrack_ATPsxy9L.QsFrG(Thread.currentThread() == this.f6rOkeW);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.ul9uLJUM;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            cb0 cb0Var = (cb0) it.next();
            if (cb0Var.f6rOkeW.equals(obj)) {
                cb0Var.ul9uLJUM = true;
                qa0 qa0Var = this.ezDzCv6;
                if (qa0Var != null && cb0Var.ezDzCv6) {
                    cb0Var.ezDzCv6 = false;
                    qa0Var.f6rOkeW(cb0Var.f6rOkeW, cb0Var.whjgU.u7AVZt5());
                }
                copyOnWriteArraySet.remove(cb0Var);
            }
        }
    }

    public kc0(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
