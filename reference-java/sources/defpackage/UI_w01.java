package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class UI_w01 implements UI_u01, xw0 {
    public final zv0 ezDzCv6;
    public final Context f6rOkeW;
    public final jq ul9uLJUM;
    public final f11 whjgU;
    public final AtomicBoolean l844Z = new AtomicBoolean(false);
    public h2YQEP UgSSdblux = PoseTrack_fr1.YjE2wtb2("E");

    public UI_w01(Context context, f11 f11Var, zv0 zv0Var, jq jqVar) {
        this.f6rOkeW = context;
        this.whjgU = f11Var;
        this.ezDzCv6 = zv0Var;
        this.ul9uLJUM = jqVar;
    }

    @Override // defpackage.UI_u01
    public final void ezDzCv6(HashMap hashMap) {
        l844Z(hashMap);
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        if (this.l844Z.getAndSet(true)) {
            return c81.AAWjF6fH;
        }
        return this.ul9uLJUM.whjgU(new Ads_xk0(9, this));
    }

    public final void l844Z(HashMap hashMap) {
        synchronized (this) {
            hashMap.put("ai", this.UgSSdblux);
        }
    }

    @Override // defpackage.UI_u01
    public final void ul9uLJUM(HashMap hashMap, Context context, View view) {
        l844Z(hashMap);
    }

    @Override // defpackage.UI_u01
    public final void whjgU(HashMap hashMap) {
        l844Z(hashMap);
    }
}
