package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class PoseTrack_d2cKHXQx {
    public Object AAWjF6fH;
    public Object ADIKda;
    public final Object HFMOOd6dn;
    public Object QVd7WzeM;
    public final Object UgSSdblux;
    public Object ezDzCv6;
    public Object f6rOkeW;
    public Object l844Z;
    public Object pCMOplmOO;
    public final Object ul9uLJUM;
    public Object whjgU;

    public PoseTrack_d2cKHXQx(HRz2F9a hRz2F9a, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        UI_uv0 uv0Var = new UI_uv0(new Handler(Looper.getMainLooper()));
        this.whjgU = new AtomicInteger();
        this.ezDzCv6 = new HashSet();
        this.ul9uLJUM = new PriorityBlockingQueue();
        this.l844Z = new PriorityBlockingQueue();
        this.f6rOkeW = new ArrayList();
        this.AAWjF6fH = new ArrayList();
        this.UgSSdblux = hRz2F9a;
        this.HFMOOd6dn = utE8I3HR0;
        this.pCMOplmOO = new k0[4];
        this.QVd7WzeM = uv0Var;
    }

    public static final boolean UgSSdblux(SAcSWdf sAcSWdf, vu2EyTO vu2eyto) {
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            CunGhg cunGhg = ((SAcSWdf) objArr[i2]).f6rOkeW;
            if (cunGhg instanceof WGSOn) {
                vu2EyTO vu2eyto2 = ((WGSOn) cunGhg).AAWjF6fH;
                if (vu2eyto2.ETXmI(sAcSWdf) || UgSSdblux(sAcSWdf, vu2eyto2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void AAWjF6fH() {
        ArrayList arrayList = (ArrayList) this.AAWjF6fH;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ADIKda(q0 q0Var) {
        q0Var.K9OlLG = this;
        HashSet hashSet = (HashSet) this.ezDzCv6;
        synchronized (hashSet) {
            hashSet.add(q0Var);
        }
        q0Var.wZgCypW = Integer.valueOf(((AtomicInteger) this.whjgU).incrementAndGet());
        q0Var.f6rOkeW("add-to-queue");
        AAWjF6fH();
        ((PriorityBlockingQueue) this.ul9uLJUM).add(q0Var);
    }

    public void HFMOOd6dn(Set set, WIsvMq74b wIsvMq74b) {
        f6rOkeW();
        this.whjgU = set;
        this.ezDzCv6 = wIsvMq74b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void QVd7WzeM(zm0 zm0Var) {
        boolean Ads_z;
        h2YQEP j8bBm6Bc;
        Object[] objArr;
        synchronized (this) {
            Iterator it = zm0Var.f6rOkeW.iterator();
            while (true) {
                Ads_z = false;
                objArr = 0;
                if (!it.hasNext()) {
                    j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(new gc0(3));
                    break;
                }
                oe0 f6rOkeW = ((bz) this.UgSSdblux).f6rOkeW(zm0Var.whjgU, (String) it.next());
                if (f6rOkeW != null && f6rOkeW.f6rOkeW((in0) this.f6rOkeW, zm0Var)) {
                    j8bBm6Bc = PoseTrack_fr1.DeqBrqJkz(f6rOkeW.whjgU((in0) this.f6rOkeW, zm0Var), zm0Var.NypfFTf, TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.l844Z);
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gLyF1RBgU)).booleanValue()) {
                        hp0 pCMOplmOO = hp0.pCMOplmOO((Context) this.whjgU, 12);
                        pCMOplmOO.LyrUgTu(zm0Var.JDp16);
                        pCMOplmOO.f6rOkeW();
                        EffectDef_s4NUsDJA4.jFnKp(j8bBm6Bc, (kp0) this.ezDzCv6, pCMOplmOO, false);
                    }
                }
            }
        }
        ((ag0) this.HFMOOd6dn).whjgU((in0) this.f6rOkeW, zm0Var, j8bBm6Bc, (qq0) this.pCMOplmOO);
        j8bBm6Bc.l844Z(new Ads_z71((Object) j8bBm6Bc, (int) (objArr == true ? 1 : 0), (Object) new v01(this, zm0Var, Ads_z, 24)), (Executor) this.ul9uLJUM);
    }

    public void ezDzCv6() {
        vu2EyTO vu2eyto = (vu2EyTO) this.ul9uLJUM;
        vu2EyTO vu2eyto2 = (vu2EyTO) this.UgSSdblux;
        Set set = (Set) this.whjgU;
        if (set == null) {
            return;
        }
        this.AAWjF6fH = null;
        int i = 10;
        if (vu2eyto2.QVd7WzeM != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) this.ADIKda;
                int i2 = vu2eyto2.QVd7WzeM;
                while (true) {
                    i2--;
                    if (-1 >= i2) {
                        break;
                    }
                    Object obj = vu2eyto2.ADIKda[i2];
                    try {
                        if (obj instanceof SAcSWdf) {
                            CunGhg cunGhg = ((SAcSWdf) obj).f6rOkeW;
                            set.remove(cunGhg);
                            cunGhg.l844Z();
                        }
                        if (obj instanceof bnLQp8dAu) {
                            if (kbp5XgXS7 == null || !kbp5XgXS7.ezDzCv6(obj)) {
                                ((bnLQp8dAu) obj).ezDzCv6();
                            } else {
                                ((bnLQp8dAu) obj).f6rOkeW();
                            }
                        }
                    } catch (Throwable th) {
                        WIsvMq74b wIsvMq74b = (WIsvMq74b) this.ezDzCv6;
                        if (wIsvMq74b != null) {
                            EffectDef_q6Jrxn.wDcZsq(th, new b70gUx(wIsvMq74b, i, obj));
                        }
                        throw th;
                    }
                }
            } finally {
                Trace.endSection();
            }
        }
        if (vu2eyto.QVd7WzeM != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = (Set) this.whjgU;
                if (set2 != null) {
                    Object[] objArr = vu2eyto.ADIKda;
                    int i3 = vu2eyto.QVd7WzeM;
                    for (int i4 = 0; i4 < i3; i4++) {
                        SAcSWdf sAcSWdf = (SAcSWdf) objArr[i4];
                        CunGhg cunGhg2 = sAcSWdf.f6rOkeW;
                        set2.remove(cunGhg2);
                        try {
                            cunGhg2.pCMOplmOO();
                        } catch (Throwable th2) {
                            WIsvMq74b wIsvMq74b2 = (WIsvMq74b) this.ezDzCv6;
                            if (wIsvMq74b2 != null) {
                                EffectDef_q6Jrxn.wDcZsq(th2, new b70gUx(wIsvMq74b2, i, sAcSWdf));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void f6rOkeW() {
        this.whjgU = null;
        this.ezDzCv6 = null;
        vu2EyTO vu2eyto = (vu2EyTO) this.ul9uLJUM;
        vu2eyto.ADIKda();
        ((Kbp5XgXS7) this.pCMOplmOO).whjgU();
        this.l844Z = vu2eyto;
        ((vu2EyTO) this.UgSSdblux).ADIKda();
        ((vu2EyTO) this.HFMOOd6dn).ADIKda();
        this.ADIKda = null;
        this.QVd7WzeM = null;
        this.f6rOkeW = null;
    }

    public void l844Z(SAcSWdf sAcSWdf) {
        vu2EyTO vu2eyto = (vu2EyTO) this.ul9uLJUM;
        if (((Kbp5XgXS7) this.pCMOplmOO).ezDzCv6(sAcSWdf)) {
            ((Kbp5XgXS7) this.pCMOplmOO).ETXmI(sAcSWdf);
            if (!((vu2EyTO) this.l844Z).ETXmI(sAcSWdf) && !vu2eyto.ETXmI(sAcSWdf)) {
                UgSSdblux(sAcSWdf, vu2eyto);
            }
            Set set = (Set) this.whjgU;
            if (set == null) {
                return;
            } else {
                set.add(sAcSWdf.f6rOkeW);
            }
        }
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) this.AAWjF6fH;
        if (kbp5XgXS7 == null || !kbp5XgXS7.ezDzCv6(sAcSWdf)) {
            ((vu2EyTO) this.UgSSdblux).ezDzCv6(sAcSWdf);
        }
    }

    public void pCMOplmOO() {
        g0 g0Var = (g0) this.ADIKda;
        if (g0Var != null) {
            g0Var.ETXmI = true;
            g0Var.interrupt();
        }
        k0[] k0VarArr = (k0[]) this.pCMOplmOO;
        for (int i = 0; i < 4; i++) {
            k0 k0Var = k0VarArr[i];
            if (k0Var != null) {
                k0Var.ETXmI = true;
                k0Var.interrupt();
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = (PriorityBlockingQueue) this.ul9uLJUM;
        PriorityBlockingQueue priorityBlockingQueue2 = (PriorityBlockingQueue) this.l844Z;
        HRz2F9a hRz2F9a = (HRz2F9a) this.UgSSdblux;
        UI_uv0 uv0Var = (UI_uv0) this.QVd7WzeM;
        g0 g0Var2 = new g0(priorityBlockingQueue, priorityBlockingQueue2, hRz2F9a, uv0Var);
        this.ADIKda = g0Var2;
        g0Var2.start();
        for (int i2 = 0; i2 < 4; i2++) {
            k0 k0Var2 = new k0(priorityBlockingQueue2, (WorkMgr_UtE8I3HR0) this.HFMOOd6dn, hRz2F9a, uv0Var);
            k0VarArr[i2] = k0Var2;
            k0Var2.start();
        }
    }

    public void ul9uLJUM() {
        vu2EyTO vu2eyto = (vu2EyTO) this.HFMOOd6dn;
        if (vu2eyto.QVd7WzeM != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = vu2eyto.ADIKda;
                int i = vu2eyto.QVd7WzeM;
                for (int i2 = 0; i2 < i; i2++) {
                    ((OeH2scV0n) objArr[i2]).f6rOkeW();
                }
                vu2eyto.ADIKda();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void whjgU() {
        Set set = (Set) this.whjgU;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                CunGhg cunGhg = (CunGhg) it.next();
                it.remove();
                cunGhg.ul9uLJUM();
            }
        } finally {
            Trace.endSection();
        }
    }

    public PoseTrack_d2cKHXQx(in0 in0Var, zm0 zm0Var, u10 u10Var, x10 x10Var, pl0 pl0Var, Ads_c10 c10Var, u20 u20Var, z10 z10Var, w30 w30Var, q00 q00Var, pa0 pa0Var) {
        this.whjgU = in0Var;
        this.ezDzCv6 = zm0Var;
        this.ul9uLJUM = u10Var;
        this.l844Z = x10Var;
        this.UgSSdblux = pl0Var;
        this.HFMOOd6dn = c10Var;
        this.pCMOplmOO = u20Var;
        this.ADIKda = z10Var;
        this.AAWjF6fH = w30Var;
        this.QVd7WzeM = q00Var;
        this.f6rOkeW = pa0Var;
    }

    public PoseTrack_d2cKHXQx(Context context, kp0 kp0Var, jq jqVar, ScheduledExecutorService scheduledExecutorService, bz bzVar, ag0 ag0Var, qq0 qq0Var) {
        this.ADIKda = new l81();
        this.AAWjF6fH = new AtomicBoolean();
        this.whjgU = context;
        this.ezDzCv6 = kp0Var;
        this.ul9uLJUM = jqVar;
        this.l844Z = scheduledExecutorService;
        this.UgSSdblux = bzVar;
        this.HFMOOd6dn = ag0Var;
        this.pCMOplmOO = qq0Var;
    }

    public PoseTrack_d2cKHXQx() {
        vu2EyTO vu2eyto = new vu2EyTO(new SAcSWdf[16]);
        this.ul9uLJUM = vu2eyto;
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        this.pCMOplmOO = new Kbp5XgXS7();
        this.l844Z = vu2eyto;
        this.UgSSdblux = new vu2EyTO(new Object[16]);
        this.HFMOOd6dn = new vu2EyTO(new OeH2scV0n[16]);
    }
}
