package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class UI_z01 implements UI_u01, xw0 {
    public final ow0 UgSSdblux;
    public final jq ezDzCv6;
    public final Context f6rOkeW;
    public final zv0 ul9uLJUM;
    public final f11 whjgU;
    public final AtomicBoolean l844Z = new AtomicBoolean(false);
    public h2YQEP HFMOOd6dn = c81.AAWjF6fH;

    public UI_z01(Context context, f11 f11Var, jq jqVar, zv0 zv0Var, ow0 ow0Var) {
        this.f6rOkeW = context;
        this.whjgU = f11Var;
        this.ezDzCv6 = jqVar;
        this.ul9uLJUM = zv0Var;
        this.UgSSdblux = ow0Var;
    }

    @Override // defpackage.UI_u01
    public final void ezDzCv6(HashMap hashMap) {
        hashMap.put("gs", this.HFMOOd6dn);
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        if (!this.l844Z.getAndSet(true) && this.ul9uLJUM.ABtCvv()) {
            l81 l81Var = new l81();
            this.HFMOOd6dn = l81Var;
            this.whjgU.UgSSdblux(53, new UI_qs(this, 28, l81Var));
            return c81.AAWjF6fH;
        }
        return c81.AAWjF6fH;
    }

    @Override // defpackage.UI_u01
    public final void ul9uLJUM(HashMap hashMap, Context context, View view) {
        hashMap.put("gs", this.HFMOOd6dn);
    }

    @Override // defpackage.UI_u01
    public final void whjgU(HashMap hashMap) {
        hashMap.put("gs", this.HFMOOd6dn);
    }
}
