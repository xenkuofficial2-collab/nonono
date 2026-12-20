package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class i50 implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 l844Z;
    public final tr1 ul9uLJUM;
    public final or1 whjgU;

    public /* synthetic */ i50(or1 or1Var, or1 or1Var2, or1 or1Var3, Object obj, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = (tr1) obj;
    }

    @Override // defpackage.tr1
    public final /* bridge */ /* synthetic */ Object ul9uLJUM() {
        int i = this.f6rOkeW;
        tr1 tr1Var = this.l844Z;
        tr1 tr1Var2 = this.ul9uLJUM;
        or1 or1Var = this.whjgU;
        tr1 tr1Var3 = this.ezDzCv6;
        switch (i) {
            case 0:
                v8 v8Var = (v8) or1Var.ul9uLJUM();
                Executor executor = (Executor) tr1Var3.ul9uLJUM();
                Context context = (Context) tr1Var2.ul9uLJUM();
                return new qx(executor, new lx(context, v8Var), (W5H5um5N) tr1Var.ul9uLJUM());
            default:
                jr1 whjgU = or1.whjgU(or1Var);
                f11 f11Var = (f11) tr1Var3.ul9uLJUM();
                return new q01(whjgU, f11Var, ((zv0) tr1Var.ul9uLJUM()).vm8bbaTX().efpUr());
        }
    }
}
