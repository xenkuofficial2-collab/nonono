package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class ef0 implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final qr1 ul9uLJUM;
    public final or1 whjgU;

    public /* synthetic */ ef0(or1 or1Var, qr1 qr1Var, tr1 tr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
        this.ul9uLJUM = qr1Var;
        this.ezDzCv6 = tr1Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        int i2 = 1;
        qr1 qr1Var = this.ul9uLJUM;
        tr1 tr1Var = this.ezDzCv6;
        or1 or1Var = this.whjgU;
        switch (i) {
            case 0:
                return new UI_ze0((Context) or1Var.ul9uLJUM(), (hv) qr1Var.f6rOkeW, (Executor) tr1Var.ul9uLJUM(), i2);
            case 1:
                Context context = (Context) or1Var.ul9uLJUM();
                vQk05GH f6rOkeW = ((wu) tr1Var).f6rOkeW();
                kv kvVar = (kv) qr1Var.f6rOkeW;
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new UI_gf0(context, f6rOkeW, kvVar, jqVar);
            case 2:
                return new UI_ze0((Context) or1Var.ul9uLJUM(), (bv) qr1Var.f6rOkeW, (Executor) tr1Var.ul9uLJUM(), 2);
            case 3:
                return new UI_gf0((Context) or1Var.ul9uLJUM(), (bv) qr1Var.f6rOkeW, ((wu) tr1Var).f6rOkeW());
            case 4:
                return new gg0((Context) or1Var.ul9uLJUM(), (Executor) tr1Var.ul9uLJUM(), (rv) qr1Var.f6rOkeW, 0);
            default:
                return new gg0((Context) or1Var.ul9uLJUM(), (Executor) tr1Var.ul9uLJUM(), (rv) qr1Var.f6rOkeW, 1);
        }
    }

    public /* synthetic */ ef0(or1 or1Var, tr1 tr1Var, qr1 qr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
        this.ezDzCv6 = tr1Var;
        this.ul9uLJUM = qr1Var;
    }
}
