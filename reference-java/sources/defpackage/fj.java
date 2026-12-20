package defpackage;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class fj implements kh {
    public final /* synthetic */ UI_gj ezDzCv6;
    public final vi f6rOkeW;
    public final pq whjgU;

    public fj(UI_gj gjVar, vi viVar, pq pqVar) {
        Objects.requireNonNull(gjVar);
        this.ezDzCv6 = gjVar;
        this.f6rOkeW = viVar;
        this.whjgU = pqVar;
    }

    @Override // defpackage.kh
    public final void efpUr(String str) {
        vi viVar = this.f6rOkeW;
        pq pqVar = this.whjgU;
        try {
            if (str == null) {
                pqVar.whjgU(new GWv0u(10));
            } else {
                pqVar.whjgU(new GWv0u(str, 10));
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            viVar.VqSO4Lt();
            throw th;
        }
        viVar.VqSO4Lt();
    }

    @Override // defpackage.kh
    public final void whjgU(JSONObject jSONObject) {
        vi viVar = this.f6rOkeW;
        pq pqVar = this.whjgU;
        try {
            try {
                pqVar.f6rOkeW(((cj) this.ezDzCv6.ezDzCv6).whjgU(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e) {
                pqVar.whjgU(e);
            }
        } finally {
            viVar.VqSO4Lt();
        }
    }
}
