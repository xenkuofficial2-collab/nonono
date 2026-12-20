package defpackage;

import java.util.Locale;
import java.util.Optional;

/* loaded from: classes2.dex */
public final class o1 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o1(n1 n1Var, m1 m1Var, long j) {
        super(String.format(r0, a2.f6rOkeW("bk3t6gFTc30="), Long.valueOf(n1Var.ADIKda), Long.valueOf(m1Var.ADIKda), r5));
        Locale locale = Locale.US;
        Long valueOf = Long.valueOf(j);
        Optional.Ads_of(m1Var);
        Optional.Ads_of(valueOf);
    }

    public o1(n1 n1Var, Exception exc) {
        super(String.format(Locale.US, a2.f6rOkeW("bk0="), Long.valueOf(n1Var.ADIKda)), exc);
        Optional.empty();
        Optional.empty();
    }
}
