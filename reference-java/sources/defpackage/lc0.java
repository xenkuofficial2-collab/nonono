package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class lc0 implements pr1 {
    public final b10 ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final tr1 l844Z;
    public final tr1 ul9uLJUM;
    public final tr1 whjgU;

    public lc0(or1 or1Var, b10 b10Var, pu puVar, or1 or1Var2) {
        this.whjgU = or1Var;
        this.ezDzCv6 = b10Var;
        this.ul9uLJUM = puVar;
        this.l844Z = or1Var2;
    }

    public xh0 f6rOkeW() {
        return new xh0((cj0) this.whjgU.ul9uLJUM(), this.ezDzCv6.f6rOkeW(), ((pu) this.ul9uLJUM).f6rOkeW(), (eq) this.l844Z.ul9uLJUM(), 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0056, code lost:
    
        if (java.lang.Integer.toString(r5).equals(defpackage.EffectDef_swMCD5Wa.Nz1TwXGk(defpackage.EffectDef_swMCD5Wa.IexGxNR(r2.ul9uLJUM))) != false) goto L10;
     */
    @Override // defpackage.tr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM() {
        h2YQEP whjgU;
        switch (this.f6rOkeW) {
            case 0:
                final UI_c6 c6Var = (UI_c6) this.whjgU.ul9uLJUM();
                final Context f6rOkeW = ((pu) this.ul9uLJUM).f6rOkeW();
                mn0 f6rOkeW2 = this.ezDzCv6.f6rOkeW();
                long longValue = ((Long) this.l844Z.ul9uLJUM()).longValue();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                int intValue = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.y3OWt)).intValue();
                if (intValue != -1) {
                    break;
                }
                h32.YjE2wtb2.QVd7WzeM.getClass();
                if (System.currentTimeMillis() - longValue < ((Integer) UI_r6.ezDzCv6.f6rOkeW(PoseTrack_tc.XhH81k9D)).intValue()) {
                    final int i = 1;
                    whjgU = jqVar.whjgU(new Callable() { // from class: jc0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            int i2 = i;
                            Context context = f6rOkeW;
                            UI_c6 c6Var2 = c6Var;
                            switch (i2) {
                                case 0:
                                    return c6Var2.whjgU.UgSSdblux(context);
                                default:
                                    return c6Var2.whjgU.ul9uLJUM(context);
                            }
                        }
                    });
                    Graphics_ucfY3hUbt.lfEweIeJ(whjgU);
                    return whjgU;
                }
                final int i2 = 0;
                whjgU = jqVar.whjgU(new Callable() { // from class: jc0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i22 = i2;
                        Context context = f6rOkeW;
                        UI_c6 c6Var2 = c6Var;
                        switch (i22) {
                            case 0:
                                return c6Var2.whjgU.UgSSdblux(context);
                            default:
                                return c6Var2.whjgU.ul9uLJUM(context);
                        }
                    }
                });
                Graphics_ucfY3hUbt.lfEweIeJ(whjgU);
                return whjgU;
            default:
                return f6rOkeW();
        }
    }

    public lc0(tr1 tr1Var, tr1 tr1Var2, b10 b10Var, tr1 tr1Var3) {
        this.whjgU = tr1Var;
        this.ul9uLJUM = tr1Var2;
        this.ezDzCv6 = b10Var;
        this.l844Z = tr1Var3;
    }
}
