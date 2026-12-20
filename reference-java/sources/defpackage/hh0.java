package defpackage;

import android.os.RemoteException;
import android.util.Pair;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class hh0 implements epYvk, p20, y10, j10, q10, HgJy4y4c, h10, i20, o10, c40 {
    public final da0 qLct9R1Ik;
    public final AtomicReference ADIKda = new AtomicReference();
    public final AtomicReference AAWjF6fH = new AtomicReference();
    public final AtomicReference QVd7WzeM = new AtomicReference();
    public final AtomicReference ETXmI = new AtomicReference();
    public final AtomicReference yzolvGg = new AtomicReference();
    public final AtomicBoolean LyrUgTu = new AtomicBoolean(true);
    public final AtomicBoolean wZgCypW = new AtomicBoolean(false);
    public final AtomicBoolean K9OlLG = new AtomicBoolean(false);
    public final AtomicReference VqSO4Lt = new AtomicReference();
    public final ArrayBlockingQueue rj2oTU = new ArrayBlockingQueue(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UAf6bt)).intValue());

    public hh0(da0 da0Var) {
        this.qLct9R1Ik = da0Var;
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
        this.LyrUgTu.set(true);
        this.K9OlLG.set(false);
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
        PoseTrack_hIZMnwM.YjE2wtb2(this.ADIKda, MLInfer_cn.kYyJL6z);
        PoseTrack_hIZMnwM.YjE2wtb2(this.yzolvGg, to.kYyJL6z);
        PoseTrack_hIZMnwM.YjE2wtb2(this.VqSO4Lt, UI_ap.kYyJL6z);
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        AtomicReference atomicReference = this.ADIKda;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((m9) obj).wDcZsq(q90Var);
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((m9) obj2).kYyJL6z(q90Var.ADIKda);
            } catch (RemoteException e2) {
                int i3 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i4 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = this.ETXmI.get();
        if (obj3 != null) {
            try {
                ((yc) obj3).oJkJtN(q90Var);
            } catch (RemoteException e3) {
                int i5 = s90.whjgU;
                s90.ADIKda(e3, "#007 Could not call remote method.");
            } catch (NullPointerException unused3) {
                int i6 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        this.LyrUgTu.set(false);
        this.rj2oTU.clear();
    }

    @Override // defpackage.i20
    public final void UgSSdblux(c32 c32Var) {
        Object obj = this.QVd7WzeM.get();
        if (obj == null) {
            return;
        }
        try {
            ((f50) obj).oqUbWdr(c32Var);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void efpUr() {
        Object obj = this.ADIKda.get();
        if (obj == null) {
            return;
        }
        try {
            ((m9) obj).ETXmI();
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
    }

    @Override // defpackage.c40
    public final void jaf6vzc1U() {
        Object obj;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue() && (obj = this.ADIKda.get()) != null) {
            try {
                ((m9) obj).l844Z();
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = this.yzolvGg.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((yv) obj2).whjgU();
        } catch (RemoteException e2) {
            int i3 = s90.whjgU;
            s90.ADIKda(e2, "#007 Could not call remote method.");
        } catch (NullPointerException unused2) {
            int i4 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.y10
    public final synchronized void l844Z() {
        PoseTrack_hIZMnwM.YjE2wtb2(this.ADIKda, to.LjzdkTaiR);
        PoseTrack_hIZMnwM.YjE2wtb2(this.ETXmI, un.kYyJL6z);
        this.K9OlLG.set(true);
        rGxYDgGQl();
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        PoseTrack_hIZMnwM.YjE2wtb2(this.ADIKda, UI_ap.LjzdkTaiR);
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        Object obj;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue() || (obj = this.ADIKda.get()) == null) {
            return;
        }
        try {
            ((m9) obj).l844Z();
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
        Object obj = this.ADIKda.get();
        if (obj != null) {
            try {
                ((m9) obj).ezDzCv6();
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        AtomicReference atomicReference = this.yzolvGg;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((yv) obj2).wG8XtF();
            } catch (RemoteException e2) {
                int i3 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i4 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((yv) obj3).ETXmI();
        } catch (RemoteException e3) {
            int i5 = s90.whjgU;
            s90.ADIKda(e3, "#007 Could not call remote method.");
        } catch (NullPointerException unused3) {
            int i6 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    public final void rGxYDgGQl() {
        if (this.wZgCypW.get() && this.K9OlLG.get()) {
            ArrayBlockingQueue arrayBlockingQueue = this.rj2oTU;
            Iterator it = arrayBlockingQueue.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = this.AAWjF6fH.get();
                if (obj != null) {
                    try {
                        ((ns) obj).WNWt17i((String) pair.first, (String) pair.second);
                    } catch (RemoteException e) {
                        int i = s90.whjgU;
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    } catch (NullPointerException unused) {
                        int i2 = s90.whjgU;
                        s90.AAWjF6fH(5);
                    }
                }
            }
            arrayBlockingQueue.clear();
            this.LyrUgTu.set(false);
        }
    }

    public final void rj2oTU(ns nsVar) {
        this.AAWjF6fH.set(nsVar);
        this.wZgCypW.set(true);
        rGxYDgGQl();
    }

    @Override // defpackage.o10
    public final void ul9uLJUM(Ads_q90 q90Var) {
        Object obj = this.yzolvGg.get();
        if (obj == null) {
            return;
        }
        try {
            ((yv) obj).f14kZkD(q90Var);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.c40
    public final void vm8bbaTX() {
        Object obj = this.ADIKda.get();
        if (obj == null) {
            return;
        }
        try {
            ((m9) obj).HFMOOd6dn();
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.epYvk
    public final synchronized void wDcZsq(String str, String str2) {
        if (!this.LyrUgTu.get()) {
            Object obj = this.AAWjF6fH.get();
            if (obj != null) {
                try {
                    ((ns) obj).WNWt17i(str, str2);
                } catch (RemoteException e) {
                    int i = s90.whjgU;
                    s90.ADIKda(e, "#007 Could not call remote method.");
                } catch (NullPointerException unused) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                }
            }
            return;
        }
        if (!this.rj2oTU.offer(new Pair(str, str2))) {
            int i3 = s90.whjgU;
            s90.ezDzCv6("The queue for app events Net_is full, dropping the new event.");
            da0 da0Var = this.qLct9R1Ik;
            if (da0Var != null) {
                Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                f6rOkeW.kYyJL6z("action", "dae_action");
                f6rOkeW.kYyJL6z("dae_name", str);
                f6rOkeW.kYyJL6z("dae_data", str2);
                f6rOkeW.nccOKIk2y();
            }
        }
    }

    public final synchronized m9 wZgCypW() {
        return (m9) this.ADIKda.get();
    }

    @Override // defpackage.h10
    public final void whjgU() {
    }
}
