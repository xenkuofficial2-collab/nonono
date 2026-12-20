package defpackage;

/* loaded from: classes2.dex */
public final class f11 {
    public final dx0 f6rOkeW;

    public f11(vv0 vv0Var, dx0 dx0Var) {
        this.f6rOkeW = dx0Var;
    }

    public final void UgSSdblux(int i, Runnable runnable) {
        try {
            f6rOkeW(i).f6rOkeW();
            runnable.run();
        } finally {
        }
    }

    public final void ezDzCv6(int i, String str) {
        this.f6rOkeW.whjgU(i - 1, -1L, null, str);
    }

    public final pfhQSRUnJ f6rOkeW(int i) {
        return new pfhQSRUnJ(i, this.f6rOkeW);
    }

    public final void l844Z(int i, v71 v71Var) {
        pfhQSRUnJ f6rOkeW = f6rOkeW(i);
        f6rOkeW.f6rOkeW();
        v71Var.l844Z(new Ads_z71(v71Var, 0, new l10(this, f6rOkeW)), t71.ADIKda);
    }

    public final void ul9uLJUM(int i, Throwable th) {
        this.f6rOkeW.whjgU(i - 1, -1L, th, null);
    }

    public final void whjgU(int i) {
        this.f6rOkeW.whjgU(i - 1, -1L, null, null);
    }
}
