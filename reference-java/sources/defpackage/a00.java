package defpackage;

import android.os.SystemClock;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class a00 implements y10, HgJy4y4c, p20, q10, h10, e30 {
    public final bq AAWjF6fH;
    public final W5H5um5N ADIKda;

    public a00(W5H5um5N w5H5um5N, bq bqVar) {
        this.ADIKda = w5H5um5N;
        this.AAWjF6fH = bqVar;
    }

    @Override // defpackage.e30
    public final void ABtCvv(nb nbVar) {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            gq gqVar = bqVar.whjgU;
            synchronized (gqVar.ADIKda) {
                gqVar.ETXmI.whjgU();
            }
        }
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
        W5H5um5N w5H5um5N = this.ADIKda;
        bq bqVar = this.AAWjF6fH;
        w5H5um5N.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (bqVar.ul9uLJUM) {
            try {
                bqVar.QVd7WzeM = elapsedRealtime;
                if (elapsedRealtime != -1) {
                    bqVar.whjgU.f6rOkeW(bqVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            try {
                if (bqVar.QVd7WzeM != -1) {
                    LinkedList linkedList = bqVar.ezDzCv6;
                    if (!linkedList.isEmpty()) {
                        aq aqVar = (aq) linkedList.getLast();
                        if (aqVar.whjgU == -1) {
                            aqVar.ezDzCv6.f6rOkeW.getClass();
                            aqVar.whjgU = SystemClock.elapsedRealtime();
                            bqVar.whjgU.f6rOkeW(bqVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.e30
    public final void HyZdy(boolean Ads_z) {
    }

    @Override // defpackage.e30
    public final void JDp16() {
    }

    @Override // defpackage.h10
    public final void efpUr() {
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
    }

    @Override // defpackage.e30
    public final void krCyMP(nb nbVar) {
    }

    @Override // defpackage.y10
    public final void l844Z() {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            try {
                if (bqVar.QVd7WzeM != -1) {
                    bqVar.f6rOkeW.getClass();
                    bqVar.pCMOplmOO = SystemClock.elapsedRealtime();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            try {
                if (bqVar.QVd7WzeM != -1 && bqVar.HFMOOd6dn == -1) {
                    bqVar.f6rOkeW.getClass();
                    bqVar.HFMOOd6dn = SystemClock.elapsedRealtime();
                    bqVar.whjgU.f6rOkeW(bqVar);
                }
                gq gqVar = bqVar.whjgU;
                synchronized (gqVar.ADIKda) {
                    fq fqVar = gqVar.ETXmI;
                    synchronized (fqVar.UgSSdblux) {
                        fqVar.QVd7WzeM++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            if (bqVar.QVd7WzeM != -1) {
                aq aqVar = new aq(bqVar);
                aqVar.ezDzCv6.f6rOkeW.getClass();
                aqVar.f6rOkeW = SystemClock.elapsedRealtime();
                bqVar.ezDzCv6.add(aqVar);
                bqVar.ADIKda++;
                gq gqVar = bqVar.whjgU;
                synchronized (gqVar.ADIKda) {
                    fq fqVar = gqVar.ETXmI;
                    synchronized (fqVar.UgSSdblux) {
                        fqVar.AAWjF6fH++;
                    }
                }
                gqVar.f6rOkeW(bqVar);
            }
        }
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
    }

    @Override // defpackage.e30
    public final void ul9uLJUM(nb nbVar) {
        bq bqVar = this.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            gq gqVar = bqVar.whjgU;
            synchronized (gqVar.ADIKda) {
                gqVar.ETXmI.whjgU();
            }
        }
    }

    @Override // defpackage.e30
    public final void vnhhF08tq(boolean Ads_z) {
    }

    @Override // defpackage.h10
    public final void whjgU() {
    }
}
