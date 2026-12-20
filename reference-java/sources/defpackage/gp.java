package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class gp implements pr1 {
    public final qr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final or1 whjgU;

    public gp(qr1 qr1Var, or1 or1Var) {
        this.f6rOkeW = 0;
        this.ezDzCv6 = qr1Var;
        this.whjgU = or1Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        int i2 = 0;
        qr1 qr1Var = this.ezDzCv6;
        or1 or1Var = this.whjgU;
        switch (i) {
            case 0:
                return new WorkMgr_kKz4q((W5H5um5N) qr1Var.f6rOkeW, 20, (ep) or1Var.ul9uLJUM());
            case 1:
                return new g90((ja) or1Var.ul9uLJUM(), (jm0) qr1Var.f6rOkeW);
            case 2:
                Context context = (Context) or1Var.ul9uLJUM();
                fv fvVar = (fv) qr1Var.f6rOkeW;
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new UI_ze0(context, fvVar, jqVar, i2);
            case 3:
                return new bf0((Context) or1Var.ul9uLJUM(), (fv) qr1Var.f6rOkeW, 0);
            case 4:
                return new UI_gf0((Context) or1Var.ul9uLJUM(), (hv) qr1Var.f6rOkeW);
            case 5:
                return new bf0((Context) or1Var.ul9uLJUM(), (kv) qr1Var.f6rOkeW, 1);
            default:
                return new bf0((Context) or1Var.ul9uLJUM(), (rv) qr1Var.f6rOkeW, 2);
        }
    }

    public /* synthetic */ gp(or1 or1Var, qr1 qr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
        this.ezDzCv6 = qr1Var;
    }
}
