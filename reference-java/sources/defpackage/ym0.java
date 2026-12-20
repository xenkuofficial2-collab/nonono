package defpackage;

/* loaded from: classes2.dex */
public final class ym0 {
    public final W5H5um5N f6rOkeW;
    public final da0 whjgU;
    public final Object ezDzCv6 = new Object();
    public volatile int l844Z = 1;
    public volatile long ul9uLJUM = 0;

    public ym0(W5H5um5N w5H5um5N, da0 da0Var) {
        this.f6rOkeW = w5H5um5N;
        this.whjgU = da0Var;
    }

    public final void ezDzCv6(int i, int i2) {
        whjgU();
        Object obj = this.ezDzCv6;
        this.f6rOkeW.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.l844Z != i) {
                    return;
                }
                this.l844Z = i2;
                if (this.l844Z == 3) {
                    this.ul9uLJUM = currentTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f6rOkeW(boolean Ads_z) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.I3k2M3)).booleanValue()) {
            Analytics_xm f6rOkeW = this.whjgU.f6rOkeW();
            f6rOkeW.kYyJL6z("action", "mbs_state");
            f6rOkeW.kYyJL6z("mbs_state", true != Ads_z ? "0" : "1");
            f6rOkeW.nccOKIk2y();
        }
        if (Ads_z) {
            ezDzCv6(1, 2);
        } else {
            ezDzCv6(2, 1);
        }
    }

    public final void whjgU() {
        this.f6rOkeW.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.ezDzCv6) {
            try {
                if (this.l844Z == 3) {
                    if (this.ul9uLJUM + ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qbqfZ)).longValue() <= currentTimeMillis) {
                        this.l844Z = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
