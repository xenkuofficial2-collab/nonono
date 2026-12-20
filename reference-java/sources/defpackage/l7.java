package defpackage;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class l7 extends s7 {
    public final long AAWjF6fH;
    public final long ADIKda;
    public final g6 pCMOplmOO;

    public l7(v6 v6Var, p3 p3Var, int i, g6 g6Var, long j, long j2) {
        super(v6Var, "doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", p3Var, i, 11);
        this.pCMOplmOO = g6Var;
        this.ADIKda = j;
        this.AAWjF6fH = j2;
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        g6 g6Var = this.pCMOplmOO;
        if (g6Var != null) {
            String str = (String) this.l844Z.invoke(null, (NetworkCapabilities) g6Var.AAWjF6fH, Long.valueOf(this.ADIKda), Long.valueOf(this.AAWjF6fH));
            f6 f6Var = new f6();
            HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
            if (v1apS != null) {
                f6Var.UgSSdblux = (Long) v1apS.get(0);
                f6Var.HFMOOd6dn = (Long) v1apS.get(1);
                f6Var.pCMOplmOO = (Long) v1apS.get(2);
            }
            p3 p3Var = this.ul9uLJUM;
            synchronized (p3Var) {
                try {
                    long longValue = f6Var.UgSSdblux.longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).Iae6nVod2(longValue);
                    if (((Long) f6Var.HFMOOd6dn).longValue() >= 0) {
                        long longValue2 = ((Long) f6Var.HFMOOd6dn).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).IlzY9q(longValue2);
                    }
                    if (((Long) f6Var.pCMOplmOO).longValue() >= 0) {
                        long longValue3 = ((Long) f6Var.pCMOplmOO).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).bZnQgG(longValue3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
