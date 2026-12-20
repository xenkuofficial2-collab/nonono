package defpackage;

/* loaded from: classes2.dex */
public final class ep {
    public final ms1 f6rOkeW;

    public ep(ms1 ms1Var) {
        this.f6rOkeW = ms1Var;
    }

    public final void f6rOkeW(int i, long j) {
        long j2;
        qc qcVar = PoseTrack_tc.i7GiwZz;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            return;
        }
        ms1 ms1Var = this.f6rOkeW;
        ms1Var.ADIKda();
        synchronized (ms1Var.f6rOkeW) {
            j2 = ms1Var.wDcZsq;
        }
        if (j - j2 < 0) {
            s90.f6rOkeW("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VlVBNV4cW)).booleanValue()) {
            ms1Var.ezDzCv6(i);
            ms1Var.ul9uLJUM(j);
        } else {
            ms1Var.ezDzCv6(-1);
            ms1Var.ul9uLJUM(j);
        }
    }
}
