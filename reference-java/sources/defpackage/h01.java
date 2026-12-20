package defpackage;

import java.Ads_io.File;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final /* synthetic */ class h01 implements Callable {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ i01 whjgU;

    public /* synthetic */ h01(i01 i01Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = i01Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f6rOkeW;
        i01 i01Var = this.whjgU;
        switch (i) {
            case 0:
                lz0 lz0Var = i01Var.f6rOkeW;
                hx0 whjgU = lz0Var.whjgU(1);
                if (whjgU == null) {
                    lz0Var.l844Z.whjgU(15315);
                    return null;
                }
                String nccOKIk2y = whjgU.nccOKIk2y().nccOKIk2y();
                File wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam.jar", lz0Var.ezDzCv6());
                wDcZsq.getClass();
                if (!wDcZsq.exists()) {
                    wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam", lz0Var.ezDzCv6());
                    wDcZsq.getClass();
                }
                File wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcopt", lz0Var.ezDzCv6());
                wDcZsq2.getClass();
                File wDcZsq3 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcbc", lz0Var.ezDzCv6());
                wDcZsq3.getClass();
                return new fu0(whjgU.nccOKIk2y(), wDcZsq, wDcZsq3, wDcZsq2);
            default:
                hx0 whjgU2 = i01Var.f6rOkeW.whjgU(1);
                return whjgU2 == null ? hx0.lfEweIeJ() : whjgU2;
        }
    }
}
