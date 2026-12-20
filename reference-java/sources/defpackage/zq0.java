package defpackage;

import java.util.Random;

/* loaded from: classes2.dex */
public final class zq0 {
    public final UI_c30 HFMOOd6dn;
    public final W5H5um5N UgSSdblux;
    public final long f6rOkeW;
    public long pCMOplmOO;
    public final long whjgU;
    public long ul9uLJUM = 5;
    public long l844Z = 0;
    public final Random ADIKda = new Random();
    public long ezDzCv6 = 0;

    public zq0(long j, long j2, W5H5um5N w5H5um5N, UI_c30 c30Var) {
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.HFMOOd6dn = c30Var;
        this.UgSSdblux = w5H5um5N;
        f6rOkeW();
    }

    public final synchronized void ezDzCv6() {
        long whjgU = whjgU();
        this.UgSSdblux.getClass();
        this.l844Z = System.currentTimeMillis() + whjgU;
        double d = this.pCMOplmOO;
        long j = this.whjgU;
        this.pCMOplmOO = Math.min((long) (d + d), j);
        this.ezDzCv6++;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HyZdy)).booleanValue()) {
            this.HFMOOd6dn.K9OlLG(System.currentTimeMillis(), this.ezDzCv6, this.pCMOplmOO, this.ul9uLJUM, j);
        }
    }

    public final synchronized void f6rOkeW() {
        this.pCMOplmOO = this.f6rOkeW;
        this.ezDzCv6 = 0L;
        this.l844Z = 0L;
    }

    public final synchronized boolean ul9uLJUM() {
        if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DeqBrqJkz)).intValue() < 0) {
            return false;
        }
        if (this.ezDzCv6 > Math.max(this.ul9uLJUM, ((Integer) r1.ezDzCv6.f6rOkeW(r0)).intValue())) {
            if (this.pCMOplmOO >= this.whjgU) {
                return true;
            }
        }
        return false;
    }

    public final synchronized long whjgU() {
        double d;
        double d2;
        long j;
        d = this.pCMOplmOO;
        d2 = 0.2d * d;
        j = (long) (d + d2);
        return ((long) (d - d2)) + ((long) (this.ADIKda.nextDouble() * ((j - r0) + 1)));
    }
}
