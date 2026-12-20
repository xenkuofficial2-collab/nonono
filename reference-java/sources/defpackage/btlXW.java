package defpackage;

/* loaded from: classes2.dex */
public interface btlXW {
    default void f6rOkeW(mnilW mnilw) {
        S4qHje s4qHje = mnilw.ezDzCv6;
        if (s4qHje == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return;
        }
        long whjgU = (long) whjgU(s4qHje);
        if (whjgU < 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        for (long j = 0; j < whjgU; j++) {
            whjgU(mnilw.whjgU);
        }
    }

    double whjgU(S4qHje s4qHje);
}
