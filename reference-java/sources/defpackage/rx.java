package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class rx implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final fz whjgU;

    public /* synthetic */ rx(fz fzVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = fzVar;
    }

    @Override // defpackage.tr1
    public final /* bridge */ /* synthetic */ Object ul9uLJUM() {
        int i = this.f6rOkeW;
        fz fzVar = this.whjgU;
        switch (i) {
            case 0:
                try {
                    return new JSONObject(fzVar.f6rOkeW().nccOKIk2y);
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return new w50(fzVar.f6rOkeW());
        }
    }
}
