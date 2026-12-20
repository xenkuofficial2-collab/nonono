package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class vq0 {
    public final UI_c30 HFMOOd6dn;
    public final ScheduledExecutorService UgSSdblux;
    public ScheduledFuture ezDzCv6;
    public final ms1 f6rOkeW;
    public final W5H5um5N pCMOplmOO;
    public final AtomicBoolean whjgU = new AtomicBoolean(false);
    public final LinkedHashMap ul9uLJUM = new LinkedHashMap();
    public final AtomicBoolean l844Z = new AtomicBoolean(false);

    public vq0(ms1 ms1Var, ScheduledExecutorService scheduledExecutorService, UI_c30 c30Var, W5H5um5N w5H5um5N) {
        this.f6rOkeW = ms1Var;
        this.UgSSdblux = scheduledExecutorService;
        this.HFMOOd6dn = c30Var;
        this.pCMOplmOO = w5H5um5N;
    }

    public static String pCMOplmOO(String str, PIWWIs pIWWIs) {
        return str + ":" + pIWWIs;
    }

    public final boolean AAWjF6fH(Ads_yq0 yq0Var) {
        boolean Ads_z;
        PIWWIs VqSO4Lt = yq0Var.VqSO4Lt();
        if (VqSO4Lt == null) {
            return true;
        }
        LinkedHashMap linkedHashMap = this.ul9uLJUM;
        synchronized (linkedHashMap) {
            Ads_z = !linkedHashMap.containsKey(pCMOplmOO(yq0Var.ETXmI, VqSO4Lt));
        }
        return Ads_z;
    }

    public final void ADIKda(Ads_yq0 yq0Var) {
        int i = 0;
        if (yq0Var.rGxYDgGQl() > 0 || yq0Var.yzolvGg.get()) {
            this.UgSSdblux.execute(new sq0(this, yq0Var, i));
        }
        this.whjgU.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.ezDzCv6;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.ezDzCv6 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.l844Z.set(true);
    }

    public final void ETXmI(long j) {
        if (this.l844Z.compareAndSet(false, true)) {
            synchronized (this) {
                ScheduledExecutorService scheduledExecutorService = this.UgSSdblux;
                try {
                    if (j > 0) {
                        this.ezDzCv6 = scheduledExecutorService.schedule(new uq0(this, 1), j, TimeUnit.MILLISECONDS);
                    } else {
                        scheduledExecutorService.execute(new uq0(this, 0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final int HFMOOd6dn() {
        int i;
        ms1 ms1Var = this.f6rOkeW;
        ms1Var.ADIKda();
        synchronized (ms1Var.f6rOkeW) {
            i = ms1Var.rDKpR1;
        }
        qc qcVar = PoseTrack_tc.w1oFEcp8;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && i > 0) {
            return i;
        }
        return ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.rinpGNjq6)).intValue();
    }

    public final void LyrUgTu() {
        int size;
        LinkedHashMap linkedHashMap = this.ul9uLJUM;
        synchronized (linkedHashMap) {
            size = linkedHashMap.size();
        }
        UI_c30 c30Var = this.HFMOOd6dn;
        this.pCMOplmOO.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        int HFMOOd6dn = HFMOOd6dn();
        Analytics_xm f6rOkeW = ((da0) c30Var.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", "acmlr");
        f6rOkeW.kYyJL6z("pat", Long.toString(currentTimeMillis));
        f6rOkeW.kYyJL6z("mpl", Integer.toString(HFMOOd6dn));
        f6rOkeW.kYyJL6z("pas", Integer.toString(size));
        f6rOkeW.nccOKIk2y();
    }

    public final boolean QVd7WzeM() {
        h41 O6GpiiET;
        LinkedHashMap linkedHashMap = this.ul9uLJUM;
        synchronized (linkedHashMap) {
            O6GpiiET = h41.O6GpiiET(linkedHashMap.values());
        }
        int size = O6GpiiET.size();
        for (int i = 0; i < size; i++) {
            Ads_yq0 yq0Var = (Ads_yq0) O6GpiiET.get(i);
            if (yq0Var.rGxYDgGQl() == 0 && yq0Var.O6GpiiET()) {
                return true;
            }
        }
        return false;
    }

    public final int UgSSdblux() {
        h41 O6GpiiET;
        LinkedHashMap linkedHashMap = this.ul9uLJUM;
        synchronized (linkedHashMap) {
            O6GpiiET = h41.O6GpiiET(linkedHashMap.values());
        }
        int size = O6GpiiET.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Ads_yq0 yq0Var = (Ads_yq0) O6GpiiET.get(i2);
            int rGxYDgGQl = yq0Var.rGxYDgGQl();
            int i3 = rGxYDgGQl - 1;
            if (!yq0Var.yzolvGg.get()) {
                rGxYDgGQl = i3;
            }
            i += Math.max(rGxYDgGQl, 0);
        }
        return i;
    }

    public final void ezDzCv6(Ads_yq0 yq0Var, boolean Ads_z) {
        this.pCMOplmOO.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        PIWWIs VqSO4Lt = yq0Var.VqSO4Lt();
        String str = yq0Var.ETXmI;
        String qLct9R1Ik = yq0Var.qLct9R1Ik();
        Analytics_xm f6rOkeW = ((da0) this.HFMOOd6dn.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("poaca_ts", Long.toString(currentTimeMillis));
        f6rOkeW.kYyJL6z("action", true != Ads_z ? "poac" : "poact");
        f6rOkeW.kYyJL6z("ad_unit_id", qLct9R1Ik);
        f6rOkeW.kYyJL6z("pid", str);
        if (VqSO4Lt != null) {
            f6rOkeW.kYyJL6z("ad_format", VqSO4Lt.name().toLowerCase(Locale.ENGLISH));
        }
        f6rOkeW.nccOKIk2y();
        this.whjgU.set(false);
        yzolvGg();
    }

    public final void f6rOkeW(Ads_yq0 yq0Var) {
        int i = 1;
        if (yq0Var.rGxYDgGQl() <= 0 && !yq0Var.yzolvGg.get()) {
            i = 0;
        }
        ul9uLJUM(yq0Var, i);
    }

    public final void l844Z(Ads_yq0 yq0Var) {
        PIWWIs VqSO4Lt = yq0Var.VqSO4Lt();
        if (VqSO4Lt == null) {
            return;
        }
        String pCMOplmOO = pCMOplmOO(yq0Var.ETXmI, VqSO4Lt);
        LinkedHashMap linkedHashMap = this.ul9uLJUM;
        synchronized (linkedHashMap) {
            if (linkedHashMap.containsKey(pCMOplmOO)) {
                linkedHashMap.remove(pCMOplmOO);
                int rGxYDgGQl = yq0Var.rGxYDgGQl();
                int i = rGxYDgGQl - 1;
                if (!yq0Var.yzolvGg.get()) {
                    rGxYDgGQl = i;
                }
                this.UgSSdblux.execute(new tq0(this, Math.max(rGxYDgGQl, 0), yq0Var));
            }
        }
    }

    public final void ul9uLJUM(Ads_yq0 yq0Var, int i) {
        if (AAWjF6fH(yq0Var)) {
            return;
        }
        if (i > 0) {
            this.UgSSdblux.execute(new tq0(this, yq0Var, i));
        }
        if (this.whjgU.get() || yq0Var.rGxYDgGQl() != 0 || !yq0Var.O6GpiiET()) {
            ETXmI(0L);
            return;
        }
        yq0Var.QVd7WzeM();
        ETXmI(((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oi1me3gJ)).longValue());
    }

    public final void wZgCypW(Ads_yq0 yq0Var, int i) {
        this.pCMOplmOO.getClass();
        this.HFMOOd6dn.rj2oTU("acmpr", System.currentTimeMillis(), yq0Var.ETXmI, yq0Var.qLct9R1Ik(), yq0Var.VqSO4Lt(), yq0Var.rj2oTU(), yq0Var.rGxYDgGQl(), i, UgSSdblux(), HFMOOd6dn());
    }

    public final void whjgU(Ads_yq0 yq0Var) {
        if (AAWjF6fH(yq0Var)) {
            return;
        }
        qc qcVar = PoseTrack_tc.Je7HgT;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            ADIKda(yq0Var);
            return;
        }
        long ADIKda = yq0Var.ADIKda();
        if (ADIKda < 0) {
            ADIKda = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EdgpIq)).longValue();
        }
        if (ADIKda <= 0) {
            f6rOkeW(yq0Var);
            return;
        }
        ADIKda(yq0Var);
        synchronized (this) {
            this.ezDzCv6 = this.UgSSdblux.schedule(new uq0(this, 4), ADIKda, TimeUnit.MILLISECONDS);
        }
    }

    public final void yzolvGg() {
        Ads_yq0 yq0Var;
        h41 O6GpiiET;
        if (this.whjgU.get()) {
            return;
        }
        synchronized (this) {
            yq0Var = null;
            this.ezDzCv6 = null;
        }
        int HFMOOd6dn = HFMOOd6dn();
        if (UgSSdblux() < HFMOOd6dn || QVd7WzeM()) {
            LinkedHashMap linkedHashMap = this.ul9uLJUM;
            synchronized (linkedHashMap) {
                O6GpiiET = h41.O6GpiiET(linkedHashMap.values());
            }
            int size = O6GpiiET.size();
            double d = Double.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                Ads_yq0 yq0Var2 = (Ads_yq0) O6GpiiET.get(i);
                if (yq0Var2.O6GpiiET()) {
                    double rGxYDgGQl = yq0Var2.rGxYDgGQl() / yq0Var2.rj2oTU();
                    if (rGxYDgGQl < d) {
                        d = rGxYDgGQl;
                    }
                    if (rGxYDgGQl < d) {
                        yq0Var = yq0Var2;
                    }
                }
            }
            if (yq0Var != null) {
                yq0Var.QVd7WzeM();
                if (yq0Var.rGxYDgGQl() > 0) {
                    UI_c30 c30Var = this.HFMOOd6dn;
                    this.pCMOplmOO.getClass();
                    c30Var.rj2oTU("acmpa", System.currentTimeMillis(), yq0Var.ETXmI, yq0Var.qLct9R1Ik(), yq0Var.VqSO4Lt(), yq0Var.rj2oTU(), yq0Var.rGxYDgGQl(), 0, UgSSdblux(), HFMOOd6dn);
                }
            }
            if (UgSSdblux() >= HFMOOd6dn) {
                LyrUgTu();
            }
            if (UgSSdblux() < HFMOOd6dn || QVd7WzeM()) {
                if (QVd7WzeM()) {
                    this.UgSSdblux.execute(new uq0(this, 2));
                    return;
                }
                synchronized (this) {
                    this.ezDzCv6 = this.UgSSdblux.schedule(new uq0(this, 3), ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tGbU5au)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            LyrUgTu();
        }
        this.l844Z.set(false);
    }
}
