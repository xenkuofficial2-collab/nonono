package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class qx implements x8 {
    public final Executor AAWjF6fH;
    public UI_zs ADIKda;
    public final W5H5um5N ETXmI;
    public final lx QVd7WzeM;
    public boolean yzolvGg = false;
    public boolean LyrUgTu = false;
    public final nx wZgCypW = new nx();

    public qx(Executor executor, lx lxVar, W5H5um5N w5H5um5N) {
        this.AAWjF6fH = executor;
        this.QVd7WzeM = lxVar;
        this.ETXmI = w5H5um5N;
    }

    public final void whjgU() {
        try {
            JSONObject rGxYDgGQl = this.QVd7WzeM.rGxYDgGQl(this.wZgCypW);
            if (this.ADIKda != null) {
                this.AAWjF6fH.execute(new UI_qs(this, 5, rGxYDgGQl));
            }
        } catch (JSONException unused) {
            s90.whjgU();
        }
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        boolean Ads_z = this.LyrUgTu ? false : w8Var.AAWjF6fH;
        nx nxVar = this.wZgCypW;
        nxVar.f6rOkeW = Ads_z;
        this.ETXmI.getClass();
        nxVar.ezDzCv6 = SystemClock.elapsedRealtime();
        nxVar.l844Z = w8Var;
        if (this.yzolvGg) {
            whjgU();
        }
    }
}
