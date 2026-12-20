package defpackage;

import java.lang.ref.WeakReference;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ih implements kh {
    public final /* synthetic */ WeakReference f6rOkeW;
    public final /* synthetic */ String whjgU;

    public ih(PoseTrack_vg vgVar, WeakReference weakReference, String str) {
        this.f6rOkeW = weakReference;
        this.whjgU = str;
        Objects.requireNonNull(vgVar);
    }

    @Override // defpackage.kh
    public final void efpUr(String str) {
        pq pqVar = (pq) this.f6rOkeW.get();
        if (pqVar != null) {
            pqVar.whjgU(new GWv0u(str, 10));
            return;
        }
        da0 da0Var = h32.YjE2wtb2.pCMOplmOO.ADIKda;
        if (da0Var != null) {
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("action", "rl_gc_cleanup");
            f6rOkeW.kYyJL6z("fn", this.whjgU);
            f6rOkeW.rDKpR1();
        }
    }

    @Override // defpackage.kh
    public final void whjgU(JSONObject jSONObject) {
        pq pqVar = (pq) this.f6rOkeW.get();
        if (pqVar != null) {
            pqVar.f6rOkeW(jSONObject);
            return;
        }
        da0 da0Var = h32.YjE2wtb2.pCMOplmOO.ADIKda;
        if (da0Var != null) {
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("action", "rl_gc_cleanup");
            f6rOkeW.kYyJL6z("fn", this.whjgU);
            f6rOkeW.rDKpR1();
        }
    }
}
