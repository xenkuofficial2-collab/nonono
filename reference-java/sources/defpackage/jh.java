package defpackage;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class jh implements kh {
    public final /* synthetic */ int f6rOkeW = 1;
    public final pq whjgU;

    public jh(PoseTrack_vg vgVar, pq pqVar) {
        this.whjgU = pqVar;
        Objects.requireNonNull(vgVar);
    }

    @Override // defpackage.kh
    public final void efpUr(String str) {
        int i = this.f6rOkeW;
        pq pqVar = this.whjgU;
        switch (i) {
            case 0:
                pqVar.whjgU(new GWv0u(str, 10));
                break;
            default:
                try {
                    if (str == null) {
                        pqVar.whjgU(new GWv0u(10));
                    } else {
                        pqVar.whjgU(new GWv0u(str, 10));
                    }
                    break;
                } catch (IllegalStateException unused) {
                    return;
                }
        }
    }

    @Override // defpackage.kh
    public final void whjgU(JSONObject jSONObject) {
        int i = this.f6rOkeW;
        pq pqVar = this.whjgU;
        switch (i) {
            case 0:
                pqVar.f6rOkeW(jSONObject);
                break;
            default:
                try {
                    pqVar.f6rOkeW(jSONObject);
                    break;
                } catch (IllegalStateException unused) {
                    return;
                } catch (JSONException e) {
                    pqVar.whjgU(e);
                    return;
                }
        }
    }

    public jh(ij ijVar, pq pqVar) {
        this.whjgU = pqVar;
    }
}
