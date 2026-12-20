package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PoseTrack_wEPXO {
    public rKDzJOU ADIKda;
    public boolean ezDzCv6;
    public final dLG4I f6rOkeW;
    public Net_UkNN4wF pCMOplmOO;
    public final AtomicReference whjgU = new AtomicReference(null);
    public final PoseTrack_QEu4ziTZ ul9uLJUM = new PoseTrack_QEu4ziTZ(2, this);
    public final PoseTrack_XWtVkYo l844Z = new PoseTrack_XWtVkYo(26, this);
    public final vu2EyTO UgSSdblux = new vu2EyTO(new rKDzJOU[16]);
    public final Object HFMOOd6dn = new Object();
    public long AAWjF6fH = -1;

    public PoseTrack_wEPXO(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    public final void ezDzCv6(Object obj, dLG4I dlg4i, OeH2scV0n oeH2scV0n) {
        Object obj2;
        rKDzJOU rkdzjou;
        synchronized (this.HFMOOd6dn) {
            vu2EyTO vu2eyto = this.UgSSdblux;
            Object[] objArr = vu2eyto.ADIKda;
            int i = vu2eyto.QVd7WzeM;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i2];
                if (((rKDzJOU) obj2).f6rOkeW == dlg4i) {
                    break;
                } else {
                    i2++;
                }
            }
            rkdzjou = (rKDzJOU) obj2;
            if (rkdzjou == null) {
                dlg4i.getClass();
                GLRender_Nah0nt.QVd7WzeM(1, dlg4i);
                rkdzjou = new rKDzJOU(dlg4i);
                vu2eyto.ezDzCv6(rkdzjou);
            }
        }
        rKDzJOU rkdzjou2 = this.ADIKda;
        long j = this.AAWjF6fH;
        if (j != -1 && j != PoseTrack_Ws70Ncn.AAWjF6fH()) {
            StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            VqSO4Lt.append(PoseTrack_Ws70Ncn.AAWjF6fH());
            VqSO4Lt.append(", name=");
            VqSO4Lt.append(Thread.currentThread().getName());
            VqSO4Lt.append("}. Note that observation on multiple threads in layout/draw Net_is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) Net_is executed on the same thread.");
            brlA9J.f6rOkeW(VqSO4Lt.toString());
        }
        try {
            this.ADIKda = rkdzjou;
            this.AAWjF6fH = PoseTrack_Ws70Ncn.AAWjF6fH();
            rkdzjou.f6rOkeW(obj, this.l844Z, oeH2scV0n);
        } finally {
            this.ADIKda = rkdzjou2;
            this.AAWjF6fH = j;
        }
    }

    public final void f6rOkeW() {
        synchronized (this.HFMOOd6dn) {
            vu2EyTO vu2eyto = this.UgSSdblux;
            Object[] objArr = vu2eyto.ADIKda;
            int i = vu2eyto.QVd7WzeM;
            for (int i2 = 0; i2 < i; i2++) {
                rKDzJOU rkdzjou = (rKDzJOU) objArr[i2];
                rkdzjou.l844Z.f6rOkeW();
                rkdzjou.UgSSdblux.f6rOkeW();
                rkdzjou.QVd7WzeM.f6rOkeW();
                rkdzjou.ETXmI.clear();
            }
        }
    }

    public final void ul9uLJUM() {
        PoseTrack_QEu4ziTZ qEu4ziTZ = this.ul9uLJUM;
        PoseTrack_ZdhyOTyW9.UgSSdblux(PoseTrack_ZdhyOTyW9.f6rOkeW);
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            PoseTrack_ZdhyOTyW9.pCMOplmOO = BVWVeKmIb.Iae6nVod2(PoseTrack_ZdhyOTyW9.pCMOplmOO, qEu4ziTZ);
        }
        this.pCMOplmOO = new Net_UkNN4wF(12, qEu4ziTZ);
    }

    public final boolean whjgU() {
        boolean Ads_z;
        Set set;
        Set set2;
        synchronized (this.HFMOOd6dn) {
            Ads_z = this.ezDzCv6;
        }
        if (Ads_z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.whjgU;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                r4 = null;
                Object subList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        PoseTrack_ozfQRXd.ul9uLJUM("Unexpected notification");
                        Analytics_xd5R7wH.AAWjF6fH();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        subList = list.get(1);
                    } else if (list.size() > 2) {
                        subList = list.subList(1, list.size());
                    }
                    set2 = set3;
                }
                if (lwH0w.u7AVZt5(atomicReference, obj, subList)) {
                    set = set2;
                    break;
                }
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.HFMOOd6dn) {
                vu2EyTO vu2eyto = this.UgSSdblux;
                Object[] objArr = vu2eyto.ADIKda;
                int i = vu2eyto.QVd7WzeM;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((rKDzJOU) objArr[i2]).whjgU(set) || z2;
                }
            }
        }
    }
}
