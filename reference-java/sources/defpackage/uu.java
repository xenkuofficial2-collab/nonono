package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* loaded from: classes2.dex */
public final class uu implements pr1 {
    public final or1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final pu whjgU;

    public uu(pu puVar, or1 or1Var) {
        this.f6rOkeW = 2;
        this.ezDzCv6 = or1Var;
        this.whjgU = puVar;
    }

    public UI_c30 f6rOkeW() {
        da0 da0Var = (da0) this.ezDzCv6.ul9uLJUM();
        this.whjgU.f6rOkeW();
        return new UI_c30(8, da0Var);
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        or1 or1Var = this.ezDzCv6;
        pu puVar = this.whjgU;
        switch (i) {
            case 0:
                try {
                    return F2hTx.f6rOkeW(puVar.f6rOkeW()).ezDzCv6(0, ((ApplicationInfo) or1Var.ul9uLJUM()).packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            case 1:
                return new Net_w32(puVar.f6rOkeW(), (String) or1Var.ul9uLJUM());
            case 2:
                return f6rOkeW();
            default:
                Context f6rOkeW = puVar.f6rOkeW();
                ja0 ja0Var = (ja0) or1Var.ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new ns1(f6rOkeW, ja0Var, jqVar);
        }
    }

    public /* synthetic */ uu(pu puVar, or1 or1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = puVar;
        this.ezDzCv6 = or1Var;
    }
}
